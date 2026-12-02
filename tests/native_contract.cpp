#define WIN32_LEAN_AND_MEAN
#include <windows.h>
#include <vfw.h>
#include <jni.h>
#include <cstdio>
#include <string>
#include <vector>
#include <cstring>

// This process redirects HKCR to a temporary HKCU key, and captures only this
// process's imported VfW calls. It cannot change the user's .jar association.
static std::vector<jint> pixels;
static int failureStage;
static const char* JNICALL fakeString(JNIEnv*,jstring s,jboolean*) { return reinterpret_cast<const char*>(s); }
static void JNICALL fakeReleaseString(JNIEnv*,jstring,const char*) {}
static jsize JNICALL fakeLength(JNIEnv*,jarray) { return static_cast<jsize>(pixels.size()); }
static jint* JNICALL fakePixels(JNIEnv*,jintArray,jboolean*) { return pixels.data(); }
static void JNICALL fakeReleasePixels(JNIEnv*,jintArray,jint*,jint) {}
static void WINAPI fakeInit(){std::puts("AVI|init");}
static void WINAPI fakeExit(){std::puts("AVI|exit");}
static DWORD WINAPI fakeVersion(){return 0x010a0000;}
static HRESULT WINAPI fakeOpen(PAVIFILE* out,LPCSTR path,UINT mode,LPCLSID){*out=reinterpret_cast<PAVIFILE>(1);std::printf("AVI|open|%s|%u\n",path,mode);return failureStage==1?E_FAIL:0;}
static HRESULT WINAPI fakeCreate(PAVIFILE,PAVISTREAM* out,AVISTREAMINFOA* info){*out=reinterpret_cast<PAVISTREAM>(2);std::printf("AVI|stream|%lu|%lu|%lu|%ld|%ld\n",info->dwScale,info->dwRate,info->dwSuggestedBufferSize,info->rcFrame.right,info->rcFrame.bottom);return failureStage==2?E_FAIL:0;}
static BOOL WINAPI fakeOptions(HWND,UINT,int,PAVISTREAM*,LPAVICOMPRESSOPTIONS*){std::puts("AVI|options");return failureStage==3?FALSE:TRUE;}
static HRESULT WINAPI fakeOptionsFree(int,LPAVICOMPRESSOPTIONS*){std::puts("AVI|free-options");return 0;}
static HRESULT WINAPI fakeCompress(PAVISTREAM* out,PAVISTREAM,AVICOMPRESSOPTIONS*,CLSID*){*out=reinterpret_cast<PAVISTREAM>(3);std::puts("AVI|compress");return failureStage==4?E_FAIL:0;}
static HRESULT WINAPI fakeFormat(PAVISTREAM,LONG pos,LPVOID bytes,LONG size){BITMAPINFOHEADER* b=static_cast<BITMAPINFOHEADER*>(bytes);std::printf("AVI|format|%ld|%ld|%ld|%ld|%u|%lu\n",pos,size,b->biWidth,b->biHeight,b->biBitCount,b->biSizeImage);return failureStage==5?E_FAIL:0;}
static HRESULT WINAPI fakeWrite(PAVISTREAM,LONG pos,LONG count,LPVOID data,LONG size,DWORD flags,LONG*,LONG*){unsigned hash=2166136261u;for(int i=0;i<size;i++)hash=(hash^static_cast<unsigned char*>(data)[i])*16777619u;std::printf("AVI|write|%ld|%ld|%ld|%lu|%08x\n",pos,count,size,flags,hash);return 0;}
static ULONG WINAPI fakeStreamRelease(PAVISTREAM s){std::printf("AVI|release-stream|%u\n",reinterpret_cast<unsigned>(s));return 0;}
static ULONG WINAPI fakeFileRelease(PAVIFILE){std::puts("AVI|release-file");return 0;}
static void WINAPI fakeNotify(LONG,UINT,LPCVOID,LPCVOID){}

struct Hook {const char* name;void* function;};
static void hook(HMODULE module) {
    Hook hooks[]={
        {"AVIFileInit",reinterpret_cast<void*>(fakeInit)},{"AVIFileExit",reinterpret_cast<void*>(fakeExit)},
        {"VideoForWindowsVersion",reinterpret_cast<void*>(fakeVersion)},{"AVIFileOpenA",reinterpret_cast<void*>(fakeOpen)},
        {"AVIFileCreateStreamA",reinterpret_cast<void*>(fakeCreate)},{"AVISaveOptions",reinterpret_cast<void*>(fakeOptions)},
        {"AVISaveOptionsFree",reinterpret_cast<void*>(fakeOptionsFree)},{"AVIMakeCompressedStream",reinterpret_cast<void*>(fakeCompress)},
        {"AVIStreamSetFormat",reinterpret_cast<void*>(fakeFormat)},{"AVIStreamWrite",reinterpret_cast<void*>(fakeWrite)},
        {"AVIStreamRelease",reinterpret_cast<void*>(fakeStreamRelease)},{"AVIFileRelease",reinterpret_cast<void*>(fakeFileRelease)},
        {"SHChangeNotify",reinterpret_cast<void*>(fakeNotify)}};
    BYTE* base=reinterpret_cast<BYTE*>(module);IMAGE_DOS_HEADER* dos=reinterpret_cast<IMAGE_DOS_HEADER*>(base);
    IMAGE_NT_HEADERS* nt=reinterpret_cast<IMAGE_NT_HEADERS*>(base+dos->e_lfanew);
    IMAGE_IMPORT_DESCRIPTOR* desc=reinterpret_cast<IMAGE_IMPORT_DESCRIPTOR*>(base+nt->OptionalHeader.DataDirectory[IMAGE_DIRECTORY_ENTRY_IMPORT].VirtualAddress);
    for(;desc->Name;desc++) {
        IMAGE_THUNK_DATA* names=reinterpret_cast<IMAGE_THUNK_DATA*>(base+desc->OriginalFirstThunk);
        IMAGE_THUNK_DATA* slots=reinterpret_cast<IMAGE_THUNK_DATA*>(base+desc->FirstThunk);
        for(;names->u1.AddressOfData;names++,slots++) {
            if(IMAGE_SNAP_BY_ORDINAL(names->u1.Ordinal))continue;
            const char* name=reinterpret_cast<IMAGE_IMPORT_BY_NAME*>(base+names->u1.AddressOfData)->Name;
            for(auto& h:hooks)if(!std::strcmp(name,h.name)) {
                DWORD old;VirtualProtect(&slots->u1.Function,sizeof(void*),PAGE_READWRITE,&old);
                slots->u1.Function=reinterpret_cast<ULONG_PTR>(h.function);DWORD ignored;VirtualProtect(&slots->u1.Function,sizeof(void*),old,&ignored);
            }
        }
    }
}
static void dump(HKEY parent,const std::string& path) {
    HKEY key;if(RegOpenKeyExA(parent,path.c_str(),0,KEY_READ,&key)!=0)return;
    char name[1024];BYTE bytes[4096];DWORD count=0,nameSize,dataSize,type;
    for(;;count++) {
        nameSize=sizeof(name);dataSize=sizeof(bytes);
        if(RegEnumValueA(key,count,name,&nameSize,nullptr,&type,bytes,&dataSize)!=0)break;
        std::printf("REG|%s|%s|%lu|",path.c_str(),name,type);
        for(DWORD i=0;i<dataSize;i++)std::printf("%02x",bytes[i]);std::puts("");
    }
    count=0;
    for(;;count++) {nameSize=sizeof(name);if(RegEnumKeyExA(key,count,name,&nameSize,nullptr,nullptr,nullptr,nullptr)!=0)break;dump(parent,path.empty()?name:path+"\\"+name);}
    RegCloseKey(key);
}
template<class T> static T symbol(HMODULE module,const char* name){T f=reinterpret_cast<T>(GetProcAddress(module,name));if(!f){std::fprintf(stderr,"missing export %s\n",name);ExitProcess(3);}return f;}
int main(int argc,char** argv) {
    if(argc!=2)return 2;
    HMODULE dll=LoadLibraryA(argv[1]);if(!dll)return 3;hook(dll);
    JNINativeInterface_ functions={};functions.GetStringUTFChars=fakeString;functions.ReleaseStringUTFChars=fakeReleaseString;
    functions.GetArrayLength=fakeLength;functions.GetIntArrayElements=fakePixels;functions.ReleaseIntArrayElements=fakeReleasePixels;
    JNIEnv_ env={&functions};
    typedef void (JNICALL* Reg3)(JNIEnv*,jclass,jstring,jstring,jstring);
    typedef void (JNICALL* Reg1)(JNIEnv*,jclass,jstring);
    typedef void (JNICALL* Reg0)(JNIEnv*,jclass);
    std::string path="Software\\KEmulatorRecoveryValidation\\Process"+std::to_string(GetCurrentProcessId());
    HKEY sandbox;DWORD created;if(RegCreateKeyExA(HKEY_CURRENT_USER,path.c_str(),0,nullptr,0,KEY_ALL_ACCESS,nullptr,&sandbox,&created)!=0)return 4;
    if(RegOverridePredefKey(HKEY_CLASSES_ROOT,sandbox)!=0)return 4;
    auto reg=symbol<Reg3>(dll,"_Java_emulator_Emulator_regAssociateJar@20");
    auto unreg=symbol<Reg1>(dll,"_Java_emulator_Emulator_unregAssociateJar@12");
    auto menu=symbol<Reg1>(dll,"_Java_emulator_Emulator_regRightMenu@12");
    auto unmenu=symbol<Reg0>(dll,"_Java_emulator_Emulator_unregRightMenu@8");
    HKEY ext;RegCreateKeyExA(HKEY_CLASSES_ROOT,".jar",0,nullptr,0,KEY_ALL_ACCESS,nullptr,&ext,&created);
    const char* backup="Previous.Jar.Handler";RegSetValueExA(ext,"",0,REG_SZ,reinterpret_cast<const BYTE*>(backup),static_cast<DWORD>(std::strlen(backup)));RegCloseKey(ext);
    reg(&env,nullptr,reinterpret_cast<jstring>(const_cast<char*>("KEmulator.Jar")),reinterpret_cast<jstring>(const_cast<char*>("KEmulator.exe,0")),reinterpret_cast<jstring>(const_cast<char*>("KEmulator.exe \"%1\"")));
    menu(&env,nullptr,reinterpret_cast<jstring>(const_cast<char*>("KEmulator.exe \"%1\"")));std::puts("REG|registered");dump(sandbox,"");
    unmenu(&env,nullptr);unreg(&env,nullptr,reinterpret_cast<jstring>(const_cast<char*>("KEmulator.Jar")));std::puts("REG|unregistered");dump(sandbox,"");
    RegOverridePredefKey(HKEY_CLASSES_ROOT,nullptr);RegCloseKey(sandbox);RegDeleteTreeA(HKEY_CURRENT_USER,path.c_str());
    typedef jboolean(JNICALL* Start)(JNIEnv*,jobject,jstring,jint,jint,jint);
    typedef void(JNICALL* Finish)(JNIEnv*,jobject);
    typedef void(JNICALL* Frame)(JNIEnv*,jobject,jintArray);
    auto start=symbol<Start>(dll,"_Java_emulator_media_AVIWriter_startAVI@24");auto finish=symbol<Finish>(dll,"_Java_emulator_media_AVIWriter_finishAVI@8");auto frame=symbol<Frame>(dll,"_Java_emulator_media_AVIWriter_addFrameAVI@12");
    pixels.resize(16);for(unsigned i=0;i<pixels.size();i++)pixels[i]=0xff000000u|(i*0x0a1723u);
    std::printf("AVI|result|%u\n",start(&env,nullptr,reinterpret_cast<jstring>(const_cast<char*>("probe.avi")),25,4,4));
    frame(&env,nullptr,reinterpret_cast<jintArray>(1));frame(&env,nullptr,reinterpret_cast<jintArray>(1));finish(&env,nullptr);
    for(failureStage=1;failureStage<=5;failureStage++) {
        std::printf("AVI|failure-stage|%d\n",failureStage);
        std::printf("AVI|failed-result|%u\n",start(&env,nullptr,reinterpret_cast<jstring>(const_cast<char*>("failed.avi")),30,4,4));
    }
    FreeLibrary(dll);return 0;
}
