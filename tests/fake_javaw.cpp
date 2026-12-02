#define WIN32_LEAN_AND_MEAN
#include <windows.h>
#include <cstdio>
#include <cstring>
// A child-process fixture: records exactly what the native launcher passed.
int WINAPI WinMain(HINSTANCE,HINSTANCE,LPSTR,int) {
    char cwd[32768];GetCurrentDirectoryA(sizeof(cwd),cwd);
    FILE* f=nullptr;fopen_s(&f,"child-trace.bin","wb");
    if(!f)return 2;
    const char* command=GetCommandLineA();std::fwrite(command,1,std::strlen(command),f);std::fputc('\n',f);
    std::fwrite(cwd,1,std::strlen(cwd),f);std::fclose(f);return 0;
}
