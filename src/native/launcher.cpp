#define WIN32_LEAN_AND_MEAN
#include <windows.h>
#include <mbstring.h>
#include <string>

// IDA MCP: KEmulator.exe, WinMain 0x401720.
int WINAPI WinMain(HINSTANCE, HINSTANCE, LPSTR arguments, int) {
    STARTUPINFOA startup;
    PROCESS_INFORMATION process;
    char filename[MAX_PATH];
    GetStartupInfoA(&startup);
    GetModuleFileNameA(nullptr, filename, MAX_PATH);
    unsigned char* slash = _mbsrchr(reinterpret_cast<unsigned char*>(filename), '\\');
    if (slash) slash[1] = 0;
    std::string command = GetFileAttributesA("jre\\bin\\javaw.exe") == INVALID_FILE_ATTRIBUTES
        ? "javaw.exe" : "jre\\bin\\javaw.exe";
    command += " -jar \"";
    command += filename;
    command += "KEmulator.jar\" -jar ";
    command += arguments;
    if (CreateProcessA(nullptr, &command[0], nullptr, nullptr, TRUE, 0, nullptr, nullptr, &startup, &process)) {
        CloseHandle(process.hThread);
    }
    PostQuitMessage(0);
    return 0;
}
