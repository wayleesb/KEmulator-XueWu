#define WIN32_LEAN_AND_MEAN
#include <windows.h>
#include <shellapi.h>
#include <shlobj.h>
#include <vfw.h>
#include <jni.h>
#include <string>
#include <vector>
#include <cstring>

static const float matrixOne = 1.0f;
#include "matrix_x86.inl"

static bool hasSSE() {
    __try { __asm { xorps xmm0, xmm0 } return true; }
    __except(EXCEPTION_EXECUTE_HANDLER) { return false; }
}

extern "C" JNIEXPORT jboolean JNICALL Java_emulator_graphics3D_G3DUtils_intelSSE_1Invert4x4(
    JNIEnv* env, jclass, jfloatArray matrix, jfloat threshold) {
    float* data = env->GetFloatArrayElements(matrix, nullptr);
    if (!data) return JNI_FALSE;
    bool result = hasSSE() ? invertSSE(data, threshold) : invertScalar(data, threshold);
    env->ReleaseFloatArrayElements(matrix, data, 0);
    return result ? JNI_TRUE : JNI_FALSE;
}

// Original AVI writer: VfW compressor selection, bottom-up 24-bit DIB and keyframes.
static PAVIFILE aviFile;
static PAVISTREAM aviSource, aviCompressed;
static BITMAPINFOHEADER aviBitmap;
static std::vector<unsigned char> aviPixels;
static LONG aviFrame;
static bool aviRunning;

static void closeAVI() {
    if (aviSource) { AVIStreamRelease(aviSource); aviSource = nullptr; }
    if (aviCompressed) { AVIStreamRelease(aviCompressed); aviCompressed = nullptr; }
    if (aviFile) { AVIFileRelease(aviFile); aviFile = nullptr; }
    AVIFileExit();
}

extern "C" JNIEXPORT jboolean JNICALL Java_emulator_media_AVIWriter_startAVI(
    JNIEnv* env, jobject, jstring filename, jint fps, jint width, jint height) {
    const char* path = env->GetStringUTFChars(filename, nullptr);
    if (!path) return JNI_FALSE;
    std::string output(path);
    env->ReleaseStringUTFChars(filename, path);
    ZeroMemory(&aviBitmap, sizeof(aviBitmap));
    aviBitmap.biSize = sizeof(aviBitmap);
    aviBitmap.biWidth = width;
    aviBitmap.biHeight = height;
    aviBitmap.biPlanes = 1;
    aviBitmap.biBitCount = 24;
    aviBitmap.biSizeImage = 4 * height * ((24 * width + 31) / 32);
    aviPixels.resize(aviBitmap.biSizeImage);
    if ((VideoForWindowsVersion() >> 16) < 0x10a) return JNI_FALSE;
    AVIFileInit();
    HRESULT hr = AVIFileOpenA(&aviFile, output.c_str(), OF_WRITE | OF_CREATE, nullptr);
    if (SUCCEEDED(hr)) {
        AVISTREAMINFOA stream = {};
        stream.fccType = streamtypeVIDEO;
        stream.dwScale = 1;
        stream.dwRate = fps;
        stream.dwSuggestedBufferSize = aviBitmap.biSizeImage;
        SetRect(&stream.rcFrame, 0, 0, width, height);
        hr = AVIFileCreateStreamA(aviFile, &aviSource, &stream);
    }
    if (SUCCEEDED(hr)) {
        AVICOMPRESSOPTIONS options = {};
        LPAVICOMPRESSOPTIONS option = &options;
        if (!AVISaveOptions(nullptr, 0, 1, &aviSource, &option)) {
            AVISaveOptionsFree(1, &option);
            hr = E_FAIL;
        } else {
            hr = AVIMakeCompressedStream(&aviCompressed, aviSource, &options, nullptr);
            if (SUCCEEDED(hr)) hr = AVISaveOptionsFree(1, &option);
            if (SUCCEEDED(hr)) hr = AVIStreamSetFormat(aviCompressed, 0, &aviBitmap, sizeof(aviBitmap));
        }
    }
    if (FAILED(hr)) { closeAVI(); aviPixels.clear(); return JNI_FALSE; }
    aviFrame = 0;
    aviRunning = true;
    return JNI_TRUE;
}

extern "C" JNIEXPORT void JNICALL Java_emulator_media_AVIWriter_finishAVI(JNIEnv*, jobject) {
    aviRunning = false;
    closeAVI();
    aviPixels.clear();
}

extern "C" JNIEXPORT void JNICALL Java_emulator_media_AVIWriter_addFrameAVI(JNIEnv* env, jobject, jintArray frame) {
    if (!aviRunning) return;
    jsize length = env->GetArrayLength(frame);
    jint* pixels = env->GetIntArrayElements(frame, nullptr);
    if (!pixels) return;
    int stride = 4 * ((aviBitmap.biWidth * aviBitmap.biBitCount + 31) / 32);
    int column = 0, row = stride * (aviBitmap.biHeight - 1);
    for (jsize i=0;i<length;i++) {
        if (column >= stride) { row -= stride; column = 0; }
        unsigned int pixel = static_cast<unsigned int>(pixels[i]);
        aviPixels[row+column] = static_cast<unsigned char>(pixel);
        aviPixels[row+column+1] = static_cast<unsigned char>(pixel >> 8);
        aviPixels[row+column+2] = static_cast<unsigned char>(pixel >> 16);
        column += 3;
    }
    env->ReleaseIntArrayElements(frame, pixels, 0);
    if (aviRunning) AVIStreamWrite(aviCompressed, aviFrame++, 1, aviPixels.data(), aviBitmap.biSizeImage, AVIIF_KEYFRAME, nullptr, nullptr);
}

// Keep the original UTF-8-to-ANSI Win32 boundary and registry byte counts.
static std::string utf(JNIEnv* env, jstring value) {
    const char* bytes = env->GetStringUTFChars(value, nullptr);
    if (!bytes) return std::string();
    std::string result(bytes);
    env->ReleaseStringUTFChars(value, bytes);
    return result;
}
static HKEY openKey(const std::string& path, REGSAM access, bool create=true) {
    HKEY key = nullptr;
    if (RegOpenKeyExA(HKEY_CLASSES_ROOT, path.c_str(), 0, access, &key) != ERROR_SUCCESS && create) {
        DWORD disposition;
        RegCreateKeyExA(HKEY_CLASSES_ROOT, path.c_str(), 0, const_cast<char*>(""), 0, KEY_READ | KEY_WRITE, nullptr, &key, &disposition);
    }
    return key;
}
static void setValue(HKEY key, const char* name, const std::string& value) {
    RegSetValueExA(key, name, 0, REG_SZ, reinterpret_cast<const BYTE*>(value.data()), static_cast<DWORD>(value.size()));
}
static void setDefault(const std::string& path, const std::string& value) {
    HKEY key = openKey(path, KEY_WRITE);
    if (key) { setValue(key, "", value); RegCloseKey(key); }
}
static void deleteChild(const std::string& parent, const char* child, bool create=false) {
    HKEY key = openKey(parent, create ? KEY_WRITE : (KEY_READ | KEY_WRITE), create);
    if (key) { RegDeleteKeyA(key, child); RegCloseKey(key); }
}
extern "C" JNIEXPORT void JNICALL Java_emulator_Emulator_regRightMenu(JNIEnv* env, jclass, jstring command) {
    setDefault("*\\shell\\Open with KEmulator\\command", utf(env,command));
}
extern "C" JNIEXPORT void JNICALL Java_emulator_Emulator_unregRightMenu(JNIEnv*, jclass) {
    deleteChild("*\\shell\\Open with KEmulator", "command", true);
    deleteChild("*\\shell", "Open with KEmulator", true);
}
extern "C" JNIEXPORT void JNICALL Java_emulator_Emulator_regAssociateJar(JNIEnv* env, jclass, jstring name, jstring icon, jstring command) {
    std::string type = utf(env,name), iconPath = utf(env,icon), cmd = utf(env,command);
    HKEY key = openKey(".jar", KEY_READ | KEY_WRITE);
    if (key) {
        char backup[260] = {};
        DWORD size=256, kind=REG_SZ;
        if (RegQueryValueExA(key,"",nullptr,&kind,reinterpret_cast<BYTE*>(backup),&size)!=ERROR_SUCCESS) ZeroMemory(backup,256);
        setValue(key,"Backup",backup);
        setValue(key,"",type);
        RegCloseKey(key);
    }
    setDefault(type,type);
    setDefault(type+"\\DefaultIcon",iconPath);
    setDefault(type+"\\Shell","Open");
    setDefault(type+"\\Shell\\Open\\Command",cmd);
    SHChangeNotify(SHCNE_ASSOCCHANGED,SHCNF_IDLIST|SHCNF_FLUSH,nullptr,nullptr);
}
extern "C" JNIEXPORT void JNICALL Java_emulator_Emulator_unregAssociateJar(JNIEnv* env, jclass, jstring name) {
    std::string type=utf(env,name);
    deleteChild(type+"\\Shell\\Open","Command");
    deleteChild(type+"\\Shell","Open");
    deleteChild(type,"DefaultIcon");
    deleteChild(type,"Shell");
    deleteChild("",type.c_str());
    HKEY key=openKey(".jar",KEY_READ | KEY_WRITE,false);
    if (key) {
        char backup[260]={}; DWORD size=256,kind=REG_SZ;
        if(RegQueryValueExA(key,"Backup",nullptr,&kind,reinterpret_cast<BYTE*>(backup),&size)!=ERROR_SUCCESS) ZeroMemory(backup,256);
        setValue(key,"",backup);
        RegCloseKey(key);
    }
    SHChangeNotify(SHCNE_ASSOCCHANGED,SHCNF_IDLIST|SHCNF_FLUSH,nullptr,nullptr);
}
