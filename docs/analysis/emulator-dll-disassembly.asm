// 0x10001000 sub_10001000
push    esi
mov     esi, [esp+4+arg_0]
push    edi
lea     edi, [ecx+8]
mov     ecx, 0Ah
rep movsd
pop     edi
pop     esi
retn    4

// 0x10001020 sub_10001020
push    esi
mov     esi, ecx
mov     eax, [esi+3Ch]
test    eax, eax
jz      short loc_10001037
push    eax; pavi
call    AVIStreamRelease
mov     dword ptr [esi+3Ch], 0
mov     eax, [esi+40h]
test    eax, eax
jz      short loc_1000104B
push    eax; pavi
call    AVIStreamRelease
mov     dword ptr [esi+40h], 0
mov     eax, [esi+38h]
test    eax, eax
jz      short loc_1000105F
push    eax; pfile
call    AVIFileRelease
mov     dword ptr [esi+38h], 0
pop     esi
jmp     AVIFileExit

// 0x10001070 sub_10001070
push    esi
push    0; plBytesWritten
push    0; plSampWritten
mov     esi, ecx
mov     eax, [esi+1Ch]
mov     ecx, [esp+0Ch+lpBuffer]
mov     edx, [esi+34h]
push    10h; dwFlags
push    eax; cbBuffer
mov     eax, [esi+40h]
push    ecx; lpBuffer
push    1; lSamples
push    edx; lStart
push    eax; pavi
call    AVIStreamWrite
inc     dword ptr [esi+34h]
pop     esi
retn    4

// 0x100010a0 sub_100010A0
push    0FFFFFFFFh
push    offset SEH_10001280
mov     eax, large fs:0
push    eax
mov     large fs:0, esp
push    ecx
push    esi
push    edi
push    0Ch; unsigned int
mov     edi, ecx
call    operator new(uint)
mov     esi, eax
add     esp, 4
mov     [esp+18h+var_10], esi
test    esi, esi
mov     [esp+18h+var_4], 0
jz      short loc_100010F2
mov     eax, [esp+18h+lpString]
push    eax; lpString
mov     dword ptr [esi+4], 0
mov     dword ptr [esi+8], 1
call    sub_100036E0
mov     [esi], eax
jmp     short loc_100010F4
xor     esi, esi
test    esi, esi
mov     [esp+18h+var_4], 0FFFFFFFFh
mov     [edi], esi
jnz     short loc_1000110C
push    8007000Eh
call    sub_100039A0
mov     ecx, [esp+18h+var_C]
mov     eax, edi
pop     edi
pop     esi
mov     large fs:0, ecx
add     esp, 10h
retn    4

// 0x10001130 sub_10001130
push    ebx
push    ebp
mov     ebp, ds:SysStringLen
push    esi
mov     esi, [esp+0Ch+arg_0]
push    edi
mov     ebx, ecx
xor     edi, edi
mov     [ebx+4], edi
mov     dword ptr [ebx+8], 1
mov     eax, [esi]
cmp     eax, edi
jz      short loc_10001161
mov     eax, [eax]
cmp     eax, edi
jz      short loc_10001161
push    eax; pbstr
call    ebp ; SysStringLen
mov     [esp+10h+arg_0], eax
jmp     short loc_10001165
mov     [esp+10h+arg_0], edi
mov     eax, [esp+10h+arg_4]
mov     eax, [eax]
cmp     eax, edi
jz      short loc_1000117C
mov     eax, [eax]
cmp     eax, edi
jz      short loc_1000117C
push    eax; pbstr
call    ebp ; SysStringLen
mov     ebp, eax
jmp     short loc_1000117E
xor     ebp, ebp
mov     ecx, [esp+10h+arg_0]
lea     edx, [ecx+ebp]
shl     edx, 1
push    edx; len
push    edi; psz
call    ds:SysAllocStringByteLen
cmp     eax, edi
mov     [ebx], eax
jnz     short loc_100011A8
push    8007000Eh
call    sub_100039A0
pop     edi
pop     esi
pop     ebp
mov     eax, ebx
pop     ebx
retn    8
mov     ecx, [esi]
cmp     ecx, edi
jz      short loc_100011CE
mov     esi, [ecx]
cmp     esi, edi
jz      short loc_100011CE
mov     ecx, [esp+10h+arg_0]
lea     ecx, [ecx+ecx+2]
mov     edi, eax
mov     eax, ecx
shr     ecx, 2
rep movsd
mov     ecx, eax
and     ecx, 3
rep movsb
xor     edi, edi
mov     ecx, [esp+10h+arg_4]
mov     eax, [ecx]
cmp     eax, edi
jz      short loc_100011F9
mov     esi, [eax]
cmp     esi, edi
jz      short loc_100011F9
mov     edx, [ebx]
mov     eax, [esp+10h+arg_0]
lea     ecx, [ebp+ebp+2]
lea     edi, [edx+eax*2]
mov     edx, ecx
shr     ecx, 2
rep movsd
mov     ecx, edx
and     ecx, 3
rep movsb
pop     edi
pop     esi
pop     ebp
mov     eax, ebx
pop     ebx
retn    8

// 0x10001210 sub_10001210
push    esi
push    edi
mov     esi, ecx
lea     edi, [esi+8]
push    edi; lpAddend
call    ds:InterlockedDecrement; KERNEL32
test    eax, eax
jnz     short loc_10001251
test    esi, esi
jz      short loc_1000124C
mov     eax, [esi]
test    eax, eax
jz      short loc_10001233
push    eax; bstrString
call    ds:SysFreeString
mov     eax, [esi+4]
test    eax, eax
jz      short loc_10001243
push    eax; Block
call    j__free
add     esp, 4
push    esi; Block
call    j__free
add     esp, 4
pop     edi
xor     eax, eax
pop     esi
retn
mov     eax, [edi]
pop     edi
pop     esi
retn

// 0x10001260 sub_10001260
push    esi
mov     esi, ecx
mov     ecx, [esi]; Block
test    ecx, ecx
jz      short loc_10001274
call    sub_10001210
mov     dword ptr [esi], 0
pop     esi
retn

// 0x10001280 sub_10001280
push    0FFFFFFFFh
push    offset SEH_10001280
mov     eax, large fs:0
push    eax
mov     large fs:0, esp
push    ecx
push    edi
mov     edi, ecx
mov     ecx, [edi]; Block
test    ecx, ecx
jz      short loc_100012AA
call    sub_10001210
mov     dword ptr [edi], 0
push    esi
push    0Ch; unsigned int
call    operator new(uint)
mov     esi, eax
add     esp, 4
mov     [esp+18h+var_10], esi
test    esi, esi
mov     [esp+18h+var_4], 0
jz      short loc_100012E3
mov     eax, [esp+18h+lpString]
push    eax; lpString
mov     dword ptr [esi+4], 0
mov     dword ptr [esi+8], 1
call    sub_100036E0
mov     [esi], eax
jmp     short loc_100012E5
xor     esi, esi
mov     [edi], esi
test    esi, esi
mov     [esp+18h+var_4], 0FFFFFFFFh
pop     esi
jnz     short loc_100012FE
push    8007000Eh
call    sub_100039A0
mov     ecx, [esp+14h+var_C]
mov     eax, edi
pop     edi
mov     large fs:0, ecx
add     esp, 10h
retn    4

// 0x10001320 sub_10001320
push    0FFFFFFFFh
push    offset SEH_10001280
mov     eax, large fs:0
push    eax
mov     large fs:0, esp
push    ecx
push    esi
push    edi
push    0Ch; unsigned int
mov     esi, ecx
call    operator new(uint)
add     esp, 4
mov     [esp+18h+var_10], eax
test    eax, eax
mov     [esp+18h+var_4], 0
jz      short loc_10001365
mov     ecx, [esp+18h+arg_0]
push    ecx
push    esi
mov     ecx, eax
call    sub_10001130
mov     edi, eax
jmp     short loc_10001367
xor     edi, edi
test    edi, edi
mov     [esp+18h+var_4], 0FFFFFFFFh
jnz     short loc_10001392
push    8007000Eh
call    sub_100039A0
pop     edi
mov     eax, esi
pop     esi
mov     ecx, [esp+10h+var_C]
mov     large fs:0, ecx
add     esp, 10h
retn    4
mov     ecx, [esi]; Block
test    ecx, ecx
jz      short loc_100013A3
call    sub_10001210
mov     dword ptr [esi], 0
mov     ecx, [esp+18h+var_C]
mov     [esi], edi
pop     edi
mov     eax, esi
pop     esi
mov     large fs:0, ecx
add     esp, 10h
retn    4

// 0x100013c0 sub_100013C0
push    esi
push    offset String; "Untitled.avi"
mov     esi, ecx
call    sub_100010A0
xor     eax, eax
mov     dword ptr [esi+4], 1Eh
mov     [esi+30h], eax
mov     [esi+38h], eax
mov     [esi+3Ch], eax
mov     [esi+40h], eax
lea     ecx, [esi+8]
mov     [ecx], eax
mov     [ecx+4], eax
mov     [ecx+8], eax
mov     [ecx+0Ch], eax
mov     [ecx+10h], eax
mov     [ecx+14h], eax
mov     [ecx+18h], eax
mov     [ecx+1Ch], eax
mov     [ecx+20h], eax
mov     [ecx+24h], eax
mov     eax, esi
pop     esi
retn

// 0x10001440 sub_10001440
push    ebp
mov     ebp, esp
and     esp, 0FFFFFFF8h
push    0FFFFFFFFh
push    offset SEH_10001440
mov     eax, large fs:0
push    eax
mov     large fs:0, esp
sub     esp, 4D0h
mov     eax, ___security_cookie
push    ebx
push    esi
mov     esi, ecx
mov     [esp+4E4h+StackCookie], eax
push    edi
lea     ebx, [esi+30h]
lea     eax, [esp+4E8h+Options]
push    offset aOk; "Ok"
mov     ecx, ebx
mov     [esp+4ECh+plpOptions], eax
mov     [esp+4ECh+Block], ebx
call    sub_10001280
call    VideoForWindowsVersion
shr     eax, 10h
cmp     eax, 10Ah
jnb     short loc_100014B2
push    offset aVersionOfVideo; "Version of Video for Windows too old. C"...
mov     ecx, ebx
call    sub_10001280
mov     eax, 1
jmp     loc_1000181E
call    AVIFileInit
mov     edi, [esi]
test    edi, edi
jz      short loc_100014D4
mov     eax, [edi+4]
test    eax, eax
jnz     short loc_100014CF
mov     ecx, [edi]
push    ecx; lpWideCharStr
call    sub_10003840
mov     [edi+4], eax
mov     edi, [edi+4]
jmp     short loc_100014D6
xor     edi, edi
push    0; lpHandler
push    1001h; uMode
lea     eax, [esi+38h]
push    edi; szFile
push    eax; ppfile
call    AVIFileOpenA
mov     edi, eax
test    edi, edi
jz      loc_10001620
mov     edx, [esi]
push    edx
lea     eax, [esp+4ECh+Format]
push    offset aAviEngineFaile; "AVI Engine failed to initialize. Check "...
push    eax; Format
call    _printf
add     esp, 0Ch
lea     ecx, [esp+4E8h+Format]
push    ecx; lpString
mov     ecx, ebx
call    sub_10001280
cmp     edi, 80044067h
jg      loc_100015B2
jz      short loc_1000158D
cmp     edi, 80040154h
jz      short loc_10001558
cmp     edi, 80044066h
jnz     loc_100016CB
push    offset aTheFileCouldnT; "The file couldn't be read, indicating a"...
lea     ecx, [esp+4ECh+Block]
call    sub_100010A0
mov     [esp+4E8h+var_4], 0
jmp     loc_100015DF
push    offset aAccordingToThe; "According to the registry, the type of "...
lea     ecx, [esp+4ECh+Block]
call    sub_100010A0
lea     eax, [esp+4E8h+Block]
push    eax
mov     ecx, ebx
mov     [esp+4ECh+var_4], 4
call    sub_10001320
lea     ecx, [esp+4E8h+Block]
call    sub_10001260
mov     eax, edi
jmp     loc_1000181E
push    offset aTheFileCouldNo; "The file could not be opened because of"...
lea     ecx, [esp+4ECh+Block]
call    sub_100010A0
lea     ecx, [esp+4E8h+Block]
push    ecx
mov     [esp+4ECh+var_4], 1
mov     ecx, ebx
jmp     loc_100016B9
cmp     edi, 8004406Dh
jz      short loc_100015FB
cmp     edi, 8004406Fh
jnz     loc_100016CB
push    offset aADiskErrorOccu; "A disk error occurred while opening the"...
lea     ecx, [esp+4ECh+Block]
call    sub_100010A0
mov     [esp+4E8h+var_4], 3
lea     edx, [esp+4E8h+Block]
push    edx
mov     ecx, ebx
call    sub_10001320
lea     ecx, [esp+4E8h+Block]
call    sub_10001260
mov     eax, edi
jmp     loc_1000181E
push    offset aADiskErrorOccu_0; "A disk error occurred while reading the"...
lea     ecx, [esp+4ECh+Block]
call    sub_100010A0
lea     eax, [esp+4E8h+Block]
mov     [esp+4E8h+var_4], 2
push    eax
mov     ecx, ebx
jmp     loc_100016B9
mov     edx, [esi+1Ch]
xor     eax, eax
mov     ecx, 23h ; '#'
lea     edi, [esp+4E8h+psi]
rep stosd
mov     ecx, [esi+4]
mov     [esp+4E8h+psi.fccHandler], eax
mov     eax, [esi+10h]
push    eax; yBottom
mov     [esp+4ECh+psi.dwRate], ecx
mov     ecx, [esi+0Ch]
push    ecx; xRight
push    0; yTop
mov     [esp+4F4h+psi.dwSuggestedBufferSize], edx
push    0; xLeft
lea     edx, [esp+4F8h+psi.rcFrame]
push    edx; lprc
mov     [esp+4FCh+psi.fccType], 73646976h
mov     [esp+4FCh+psi.dwScale], 1
call    ds:SetRect; USER32
mov     ecx, [esi+38h]
lea     eax, [esp+4E8h+psi]
push    eax; psi
lea     ebx, [esi+3Ch]
push    ebx; ppavi
push    ecx; pfile
call    AVIFileCreateStreamA
mov     edi, eax
test    edi, edi
jz      short loc_100016D2
mov     esi, [esp+4E8h+Block]
push    offset aAviStreamCreat; "AVI Stream creation failed. Check Bitma"...
mov     ecx, esi
call    sub_10001280
cmp     edi, 80044072h
jnz     short loc_100016CB
push    offset aReadOnlyFile; " Read only file."
lea     ecx, [esp+4ECh+Block]
call    sub_100010A0
lea     edx, [esp+4E8h+Block]
mov     [esp+4E8h+var_4], 5
push    edx
mov     ecx, esi
call    sub_10001320
mov     ecx, [esp+4E8h+Block]; Block
test    ecx, ecx
jz      short loc_100016CB
call    sub_10001210
mov     eax, edi
jmp     loc_1000181E
xor     eax, eax
mov     ecx, 0Bh
lea     edi, [esp+4E8h+Options]
rep stosd
lea     eax, [esp+4E8h+plpOptions]
push    eax; plpOptions
push    ebx; ppavi
push    1; nStreams
push    0; uiFlags
push    0; hwnd
call    AVISaveOptions
test    eax, eax
jnz     short loc_1000170A
lea     ecx, [esp+4E8h+plpOptions]
push    ecx; plpOptions
push    1; nStreams
call    AVISaveOptionsFree
mov     eax, 1
jmp     loc_1000181E
mov     eax, [ebx]
push    0; pclsidHandler
lea     edx, [esp+4ECh+Options]
push    edx; lpOptions
push    eax; ppsSource
lea     edi, [esi+40h]
push    edi; ppsCompressed
call    AVIMakeCompressedStream
mov     ebx, eax
test    ebx, ebx
jz      loc_100017C1
mov     esi, [esp+4E8h+Block]
push    offset aAviCompressedS; "AVI Compressed Stream creation failed."
mov     ecx, esi
call    sub_10001280
cmp     ebx, 80044065h
jz      short loc_1000178F
cmp     ebx, 80044067h
jz      short loc_1000176F
cmp     ebx, 80044071h
jnz     short loc_100017BD
push    offset aASuitableCompr; " A suitable compressor cannot be found."
lea     ecx, [esp+4ECh+Block]
call    sub_100010A0
lea     ecx, [esp+4E8h+Block]
mov     [esp+4E8h+var_4], 6
push    ecx
jmp     short loc_100017AD
push    offset aThereIsNotEnou; " There is not enough memory to complete"...
lea     ecx, [esp+4ECh+Block]
call    sub_100010A0
lea     edx, [esp+4E8h+Block]
mov     [esp+4E8h+var_4], 7
push    edx
jmp     short loc_100017AD
push    offset aCompressionIsN; "Compression is not supported for this t"...
lea     ecx, [esp+4ECh+Block]
call    sub_100010A0
lea     eax, [esp+4E8h+Block]
mov     [esp+4E8h+var_4], 8
push    eax
mov     ecx, esi
call    sub_10001320
lea     ecx, [esp+4E8h+Block]
call    sub_10001260
mov     eax, ebx
jmp     short loc_1000181E
lea     ecx, [esp+4E8h+plpOptions]
push    ecx; plpOptions
push    1; nStreams
call    AVISaveOptionsFree
mov     ebx, eax
test    ebx, ebx
jz      short loc_100017E5
mov     ecx, [esp+4E8h+Block]
push    offset aErrorReleasing; "Error releasing memory"
call    sub_10001280
mov     eax, ebx
jmp     short loc_1000181E
mov     ecx, [esi+8]
mov     edx, [esi+28h]
lea     eax, [esi+8]
lea     edx, [ecx+edx*4]
push    edx; cbFormat
push    eax; lpFormat
mov     eax, [edi]
push    0; lPos
push    eax; pavi
call    AVIStreamSetFormat
mov     edi, eax
test    edi, edi
jz      short loc_10001815
mov     ecx, [esp+4E8h+Block]
push    offset aAviCompressedS_0; "AVI Compressed Stream format setting fa"...
call    sub_10001280
mov     eax, edi
jmp     short loc_1000181E
mov     dword ptr [esi+34h], 0
xor     eax, eax
mov     ecx, [esp+4E8h+var_C]
mov     large fs:0, ecx
mov     ecx, [esp+4E8h+StackCookie]; StackCookie
call    __security_check_cookie(x)
pop     edi
pop     esi
pop     ebx
mov     esp, ebp
pop     ebp
retn

// 0x10001840 sub_10001840
push    0FFFFFFFFh
push    offset SEH_10001840
mov     eax, large fs:0
push    eax
mov     large fs:0, esp
push    ecx
push    esi
push    edi
mov     edi, ecx
mov     esi, [edi]
test    esi, esi
jz      short loc_10001877
mov     eax, [esi+4]
test    eax, eax
jnz     short loc_10001872
mov     eax, [esi]
push    eax; lpWideCharStr
call    sub_10003840
mov     [esi+4], eax
mov     esi, [esi+4]
jmp     short loc_10001879
xor     esi, esi
push    offset Substr; "avi"
push    esi; Str
call    __mbsstr
add     esp, 8
test    eax, eax
jnz     short loc_100018BA
push    offset aAvi; ".avi"
lea     ecx, [esp+1Ch+Block]
call    sub_100010A0
lea     ecx, [esp+18h+Block]
push    ecx
mov     ecx, edi
mov     [esp+1Ch+var_4], 0
call    sub_10001320
mov     ecx, [esp+18h+Block]; Block
test    ecx, ecx
jz      short loc_100018BA
call    sub_10001210
mov     ecx, [esp+18h+var_C]
pop     edi
pop     esi
mov     large fs:0, ecx
add     esp, 10h
retn

// 0x100018d0 _DllMain@12
mov     eax, 1
retn    0Ch

// 0x100018e0 _Java_emulator_media_AVIWriter_finishAVI@8
mov     ecx, offset unk_10010FF0
mov     dword_10010FEC, 0
call    sub_10001020
mov     eax, lpBuffer
push    eax; Block
call    j_j__free
pop     ecx
retn    8

// 0x10001910 _Java_emulator_media_AVIWriter_addFrameAVI@12
mov     eax, dword_10010FEC
sub     esp, 8
test    eax, eax
jz      loc_10001A07
push    ebx
push    ebp
mov     ebp, [esp+10h+arg_0]
mov     eax, [ebp+0]
push    esi
mov     esi, [esp+14h+arg_8]
push    edi
push    esi
push    ebp
call    dword ptr [eax+2ACh]
mov     ecx, [ebp+0]
push    0
push    esi
push    ebp
mov     ebx, eax
call    dword ptr [ecx+2ECh]
mov     esi, eax
movzx   eax, word ptr dword_10010FD0+2
imul    eax, dword_10010FC8
add     eax, 1Fh
cdq
and     edx, 1Fh
add     eax, edx
mov     edx, dword_10010FCC
mov     edi, eax
sar     edi, 5
shl     edi, 2
xor     ecx, ecx
dec     edx
test    ebx, ebx
mov     [esp+8+arg_8], esi
jle     short loc_100019D8
mov     eax, edi
imul    edx, edi
neg     eax
mov     [esp+8+arg_4], eax
mov     [esp+8+arg_10], ebx
jmp     short loc_10001990
mov     eax, [esp+8+arg_4]
lea     ecx, [ecx+0]
cmp     ecx, edi
jl      short loc_10001998
add     edx, eax
xor     ecx, ecx
mov     eax, lpBuffer
mov     bl, [esi+2]
add     eax, edx
mov     [eax+ecx+2], bl
mov     eax, [esi]
mov     ebx, lpBuffer
sar     eax, 8
add     ebx, edx
mov     [ebx+ecx+1], al
mov     eax, lpBuffer
mov     bl, [esi]
add     eax, edx
mov     [eax+ecx], bl
mov     eax, [esp+8+arg_10]
add     esi, 4
add     ecx, 3
dec     eax
mov     [esp+8+arg_10], eax
jnz     short loc_10001989
mov     esi, [esp+8+arg_8]
mov     edx, [esp+8+arg_18]
mov     ecx, [ebp+0]
push    0
push    esi
push    edx
push    ebp
call    dword ptr [ecx+30Ch]
mov     eax, dword_10010FEC
test    eax, eax
pop     edi
pop     esi
pop     ebp
pop     ebx
jz      short loc_10001A07
mov     eax, lpBuffer
push    eax; lpBuffer
mov     ecx, offset unk_10010FF0
call    sub_10001070
add     esp, 8
retn    0Ch

// 0x10001a10 sub_10001A10
push    ebp
mov     ebp, esp
push    0FFFFFFFFh
push    offset stru_1000D560
push    offset __except_handler3
mov     eax, large fs:0
push    eax
mov     large fs:0, esp
sub     esp, 8
push    ebx
push    esi
push    edi
mov     [ebp+ms_exc.old_esp], esp
mov     [ebp+ms_exc.registration.TryLevel], 0
xorps   xmm0, xmm0
mov     [ebp+ms_exc.registration.TryLevel], 0FFFFFFFFh
mov     al, 1
mov     ecx, [ebp+ms_exc.registration.Next]
mov     large fs:0, ecx
pop     edi
pop     esi
pop     ebx
mov     esp, ebp
pop     ebp
retn
mov     eax, 1
retn
mov     esp, [ebp+ms_exc.old_esp]
mov     [ebp+ms_exc.registration.TryLevel], 0FFFFFFFFh
xor     al, al
mov     ecx, [ebp+ms_exc.registration.Next]
mov     large fs:0, ecx
pop     edi
pop     esi
pop     ebx
mov     esp, ebp
pop     ebp
retn

// 0x10001a80 sub_10001A80
push    ebp
mov     ebp, esp
and     esp, 0FFFFFFF0h
sub     esp, 0D4h
mov     ecx, [ebp+arg_0]
movaps  xmm2, [esp+0D4h+var_C0]
movlps  xmm2, qword ptr [ecx]
movhps  xmm2, qword ptr [ecx+10h]
movaps  xmm1, [esp+0D4h+var_90]
movlps  xmm1, qword ptr [ecx+20h]
movhps  xmm1, qword ptr [ecx+30h]
push    ebx
push    esi
movaps  xmm0, xmm2
push    edi
shufps  xmm0, xmm1, 88h
shufps  xmm1, xmm2, 0DDh
movlps  xmm2, qword ptr [ecx+8]
lea     edx, [ecx+10h]
lea     edi, [ecx+20h]
lea     esi, [ecx+30h]
lea     eax, [ecx+8]
mov     [esp+0E0h+var_CC], eax
movaps  xmm4, xmm2
movhps  xmm4, qword ptr [ecx+18h]
movaps  xmm2, [esp+0E0h+var_90]
movlps  xmm2, qword ptr [ecx+28h]
movaps  xmm3, xmm4
lea     eax, [ecx+38h]
mov     [esp+0E0h+var_D0], eax
lea     eax, [ecx+28h]
lea     ebx, [ecx+18h]
mov     [esp+0E0h+var_C8], eax
mov     eax, [esp+0E0h+var_D0]
movhps  xmm2, qword ptr [eax]
shufps  xmm3, xmm2, 88h
shufps  xmm2, xmm4, 0DDh
movaps  xmm4, xmm3
mulps   xmm4, xmm2
shufps  xmm4, xmm4, 0B1h
movaps  xmm5, xmm1
mulps   xmm5, xmm4
movaps  [esp+0E0h+var_B0], xmm5
movaps  xmm6, xmm0
mulps   xmm6, xmm4
shufps  xmm4, xmm4, 4Eh ; 'N'
movaps  xmm5, xmm1
mulps   xmm5, xmm4
movaps  xmm7, xmm0
mulps   xmm7, xmm4
movaps  xmm4, xmm7
subps   xmm4, xmm6
movaps  [esp+0E0h+var_50], xmm4
movaps  xmm4, xmm1
mulps   xmm4, xmm3
shufps  xmm4, xmm4, 0B1h
movaps  xmm7, xmm0
mulps   xmm7, xmm4
movaps  [esp+0E0h+var_70], xmm7
movaps  xmm6, xmm2
mulps   xmm6, xmm4
shufps  xmm4, xmm4, 4Eh ; 'N'
movaps  xmm7, xmm2
mulps   xmm7, xmm4
movaps  [esp+0E0h+var_A0], xmm7
movaps  xmm7, xmm0
mulps   xmm7, xmm4
movaps  xmm4, xmm7
subps   xmm4, [esp+0E0h+var_70]
movaps  [esp+0E0h+var_70], xmm4
movaps  xmm4, xmm1
shufps  xmm4, xmm1, 4Eh ; 'N'
mulps   xmm4, xmm2
shufps  xmm4, xmm4, 0B1h
shufps  xmm3, xmm3, 4Eh ; 'N'
movaps  xmm7, xmm3
mulps   xmm7, xmm4
movaps  [esp+0E0h+var_80], xmm7
movaps  xmm7, xmm0
mulps   xmm7, xmm4
movaps  [esp+0E0h+var_60], xmm7
movaps  xmm7, xmm4
shufps  xmm7, xmm4, 4Eh ; 'N'
movaps  [esp+0E0h+var_C0], xmm7
movaps  xmm4, xmm3
subps   xmm5, [esp+0E0h+var_B0]
mulps   xmm4, xmm7
addps   xmm6, xmm5
subps   xmm6, [esp+0E0h+var_A0]
movaps  xmm5, [esp+0E0h+var_80]
addps   xmm5, xmm6
subps   xmm5, xmm4
movaps  xmm4, xmm0
mulps   xmm4, [esp+0E0h+var_C0]
subps   xmm4, [esp+0E0h+var_60]
movaps  [esp+0E0h+var_60], xmm4
movaps  xmm4, xmm0
mulps   xmm4, xmm1
shufps  xmm4, xmm4, 0B1h
movaps  xmm7, xmm3
mulps   xmm7, xmm4
movaps  [esp+0E0h+var_30], xmm7
movaps  xmm6, xmm2
mulps   xmm6, xmm4
shufps  xmm4, xmm4, 4Eh ; 'N'
movaps  xmm7, xmm2
mulps   xmm7, xmm4
movaps  [esp+0E0h+var_10], xmm7
movaps  xmm7, xmm3
mulps   xmm7, xmm4
movaps  [esp+0E0h+var_90], xmm7
movaps  xmm4, xmm0
mulps   xmm4, xmm2
shufps  xmm4, xmm4, 0B1h
movaps  xmm7, xmm3
mulps   xmm7, xmm4
movaps  [esp+0E0h+var_80], xmm7
movaps  xmm7, xmm1
mulps   xmm7, xmm4
movaps  [esp+0E0h+var_20], xmm7
shufps  xmm4, xmm4, 4Eh ; 'N'
movaps  xmm7, xmm3
mulps   xmm7, xmm4
movaps  [esp+0E0h+var_A0], xmm7
movaps  xmm7, xmm1
mulps   xmm7, xmm4
movaps  xmm4, xmm0
mulps   xmm4, xmm3
movaps  xmm3, xmm4
shufps  xmm3, xmm4, 0B1h
movaps  xmm4, xmm2
movaps  [esp+0E0h+var_40], xmm7
mulps   xmm4, xmm3
movaps  xmm7, xmm1
mulps   xmm7, xmm3
shufps  xmm3, xmm3, 4Eh ; 'N'
mulps   xmm2, xmm3
mulps   xmm0, xmm5
movaps  [esp+0E0h+var_B0], xmm2
movaps  xmm2, xmm0
shufps  xmm2, xmm0, 4Eh ; 'N'
mulps   xmm1, xmm3
movaps  xmm3, xmm2
addps   xmm3, xmm0
movaps  xmm0, xmm3
lea     eax, [esp+0E0h+var_C4]
shufps  xmm0, xmm3, 0B1h
addss   xmm0, xmm3
movss   dword ptr [eax], xmm0
fld     [esp+0E0h+var_C4]
fabs
fcomp   [ebp+arg_4]
fnstsw  ax
test    ah, 5
jp      short loc_10001CBF
xor     al, al
pop     edi
pop     esi
pop     ebx
mov     esp, ebp
pop     ebp
retn
movaps  [esp+0E0h+var_C0], xmm0
rcpss   xmm2, xmm0
movss   dword ptr [esp+0E0h+var_C0], xmm2
movaps  xmm2, [esp+0E0h+var_C0]
movaps  xmm3, xmm2
mulss   xmm3, xmm2
mulss   xmm0, xmm3
movaps  xmm3, xmm0
movaps  xmm0, xmm2
addss   xmm0, xmm2
subss   xmm0, xmm3
shufps  xmm0, xmm0, 0
movaps  xmm2, xmm0
mulps   xmm2, xmm5
movlps  qword ptr [ecx], xmm2
mov     ecx, [esp+0E0h+var_CC]
movhps  qword ptr [ecx], xmm2
movaps  xmm2, [esp+0E0h+var_50]
movaps  xmm3, xmm2
shufps  xmm3, xmm2, 4Eh ; 'N'
subps   xmm3, [esp+0E0h+var_80]
movaps  xmm2, [esp+0E0h+var_A0]
addps   xmm2, xmm3
addps   xmm4, xmm2
subps   xmm4, [esp+0E0h+var_B0]
mov     eax, [esp+0E0h+var_D0]
movaps  xmm2, xmm0
mulps   xmm2, xmm4
movlps  qword ptr [edx], xmm2
mov     edx, [esp+0E0h+var_C8]
movhps  qword ptr [ebx], xmm2
movaps  xmm2, [esp+0E0h+var_60]
movaps  xmm3, xmm2
shufps  xmm3, xmm2, 4Eh ; 'N'
movaps  xmm2, [esp+0E0h+var_10]
addps   xmm6, xmm3
subps   xmm2, xmm6
movaps  xmm3, xmm2
movaps  xmm2, [esp+0E0h+var_20]
addps   xmm2, xmm3
subps   xmm2, [esp+0E0h+var_40]
movaps  xmm3, xmm2
movaps  xmm2, xmm0
mulps   xmm2, xmm3
movlps  qword ptr [edi], xmm2
movhps  qword ptr [edx], xmm2
movaps  xmm2, [esp+0E0h+var_70]
movaps  xmm3, xmm2
shufps  xmm3, xmm2, 4Eh ; 'N'
movaps  xmm2, [esp+0E0h+var_30]
subps   xmm2, xmm3
subps   xmm2, [esp+0E0h+var_90]
subps   xmm2, xmm7
addps   xmm1, xmm2
mulps   xmm0, xmm1
pop     edi
movlps  qword ptr [esi], xmm0
pop     esi
movhps  qword ptr [eax], xmm0
mov     al, 1
pop     ebx
mov     esp, ebp
pop     ebp
retn

// 0x10001db0 sub_10001DB0
sub     esp, 70h
mov     eax, [esp+70h+arg_0]
mov     edx, [eax+10h]
fld     dword ptr [eax]
mov     [esp+70h+var_3C], edx
fld     dword ptr [eax+4]
mov     edx, [eax+18h]
fld     dword ptr [eax+8]
mov     [esp+70h+var_1C], edx
fld     dword ptr [eax+0Ch]
mov     edx, [eax+1Ch]
fld     dword ptr [eax+14h]
mov     [esp+70h+var_C], edx
mov     edx, [eax+20h]
mov     [esp+70h+var_38], edx
mov     edx, [eax+24h]
mov     [esp+70h+var_28], edx
mov     edx, [eax+28h]
mov     [esp+70h+var_18], edx
mov     edx, [eax+2Ch]
mov     [esp+70h+var_8], edx
mov     edx, [eax+30h]
mov     [esp+70h+var_34], edx
mov     edx, [eax+34h]
mov     [esp+70h+var_24], edx
mov     edx, [eax+38h]
mov     [esp+70h+var_14], edx
mov     edx, [eax+3Ch]
lea     ecx, [eax+8]
mov     [esp+70h+var_4], edx
fld     [esp+70h+var_4]
fmul    [esp+70h+var_18]
fstp    [esp+70h+var_70]
fld     [esp+70h+var_8]
fmul    [esp+70h+var_14]
fstp    [esp+70h+var_6C]
fld     [esp+70h+var_1C]
fmul    [esp+70h+var_4]
fstp    [esp+70h+var_68]
fld     [esp+70h+var_C]
fmul    [esp+70h+var_14]
fstp    [esp+70h+var_64]
fld     [esp+70h+var_1C]
fmul    [esp+70h+var_8]
fstp    [esp+70h+var_60]
fld     [esp+70h+var_C]
fmul    [esp+70h+var_18]
fstp    [esp+70h+var_5C]
fld     st(2)
fmul    [esp+70h+var_4]
fstp    [esp+70h+var_58]
fld     st(1)
fmul    [esp+70h+var_14]
fstp    [esp+70h+var_54]
fld     st(2)
fmul    [esp+70h+var_8]
fstp    [esp+70h+var_50]
fld     st(1)
fmul    [esp+70h+var_18]
fstp    [esp+70h+var_4C]
fld     st(2)
fmul    [esp+70h+var_C]
fstp    [esp+70h+var_48]
fld     st(1)
fmul    [esp+70h+var_1C]
fstp    [esp+70h+var_44]
fld     [esp+70h+var_24]
fmul    [esp+70h+var_60]
fld     [esp+70h+var_28]
fmul    [esp+70h+var_64]
faddp   st(1), st
fld     st(1)
fmul    [esp+70h+var_70]
faddp   st(1), st
fld     [esp+70h+var_24]
fmul    [esp+70h+var_5C]
fld     [esp+70h+var_28]
fmul    [esp+70h+var_68]
faddp   st(1), st
fld     st(2)
fmul    [esp+70h+var_6C]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax]
fld     [esp+70h+var_24]
fmul    [esp+70h+var_4C]
fld     [esp+70h+var_28]
fmul    [esp+70h+var_58]
faddp   st(1), st
fld     st(4)
fmul    [esp+70h+var_6C]
faddp   st(1), st
fld     [esp+70h+var_24]
fmul    [esp+70h+var_50]
fld     [esp+70h+var_28]
fmul    [esp+70h+var_54]
faddp   st(1), st
fld     st(5)
fmul    [esp+70h+var_70]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+4]
fld     [esp+70h+var_24]
fmul    [esp+70h+var_48]
fld     st(1)
fmul    [esp+70h+var_54]
faddp   st(1), st
fld     st(4)
fmul    [esp+70h+var_68]
faddp   st(1), st
fld     [esp+70h+var_24]
fmul    [esp+70h+var_44]
fld     st(2)
fmul    [esp+70h+var_58]
faddp   st(1), st
fld     st(5)
fmul    [esp+70h+var_64]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [ecx]
fld     [esp+70h+var_28]
fmul    [esp+70h+var_44]
fld     st(1)
fmul    [esp+70h+var_50]
faddp   st(1), st
fld     st(4)
fmul    [esp+70h+var_5C]
faddp   st(1), st
fld     [esp+70h+var_28]
fmul    [esp+70h+var_48]
fld     st(2)
fmul    [esp+70h+var_4C]
faddp   st(1), st
fld     st(5)
fmul    [esp+70h+var_60]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+0Ch]
fld     [esp+70h+var_34]
fmul    [esp+70h+var_5C]
fld     [esp+70h+var_38]
fmul    [esp+70h+var_68]
faddp   st(1), st
fld     [esp+70h+var_3C]
fmul    [esp+70h+var_6C]
faddp   st(1), st
fld     [esp+70h+var_34]
fmul    [esp+70h+var_60]
fld     [esp+70h+var_38]
fmul    [esp+70h+var_64]
faddp   st(1), st
fld     [esp+70h+var_3C]
fmul    [esp+70h+var_70]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+10h]
fld     [esp+70h+var_34]
fmul    [esp+70h+var_50]
fld     st(5)
fmul    [esp+70h+var_70]
faddp   st(1), st
fld     [esp+70h+var_38]
fmul    [esp+70h+var_54]
faddp   st(1), st
fld     [esp+70h+var_34]
fmul    [esp+70h+var_4C]
fld     st(6)
fmul    [esp+70h+var_6C]
faddp   st(1), st
fld     [esp+70h+var_38]
fmul    [esp+70h+var_58]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+14h]
fld     [esp+70h+var_34]
fmul    [esp+70h+var_44]
fld     st(5)
fmul    [esp+70h+var_64]
faddp   st(1), st
fld     [esp+70h+var_3C]
fmul    [esp+70h+var_58]
faddp   st(1), st
fld     [esp+70h+var_34]
fmul    [esp+70h+var_48]
fld     st(6)
fmul    [esp+70h+var_68]
faddp   st(1), st
fld     [esp+70h+var_3C]
fmul    [esp+70h+var_54]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+18h]
fld     st(4)
fmul    [esp+70h+var_60]
fld     [esp+70h+var_38]
fmul    [esp+70h+var_48]
faddp   st(1), st
fld     [esp+70h+var_3C]
fmul    [esp+70h+var_4C]
faddp   st(1), st
fld     st(5)
fmul    [esp+70h+var_5C]
fld     [esp+70h+var_38]
fmul    [esp+70h+var_44]
faddp   st(1), st
fld     [esp+70h+var_3C]
fmul    [esp+70h+var_50]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+1Ch]
fld     [esp+70h+var_38]
fmul    [esp+70h+var_24]
fstp    [esp+70h+var_70]
fld     [esp+70h+var_34]
fmul    [esp+70h+var_28]
fstp    [esp+70h+var_6C]
fld     [esp+70h+var_3C]
fmul    [esp+70h+var_24]
fstp    [esp+70h+var_68]
fld     [esp+70h+var_34]
fmul    st, st(1)
fstp    [esp+70h+var_64]
fld     [esp+70h+var_3C]
fmul    [esp+70h+var_28]
fstp    [esp+70h+var_60]
fld     [esp+70h+var_38]
fmul    st, st(1)
fstp    [esp+70h+var_5C]
fld     st(4)
fmul    [esp+70h+var_24]
fstp    [esp+70h+var_58]
fld     [esp+70h+var_34]
fmul    st, st(4)
fstp    [esp+70h+var_54]
fld     st(4)
fmul    [esp+70h+var_28]
fstp    [esp+70h+var_50]
fld     [esp+70h+var_38]
fmul    st, st(4)
fstp    [esp+70h+var_4C]
fld     st(4)
fmul    st, st(1)
fstp    [esp+70h+var_48]
fstp    st
fld     [esp+70h+var_3C]
fmul    st, st(3)
fstp    [esp+70h+var_44]
fld     [esp+70h+var_64]
fmul    [esp+70h+var_8]
fld     [esp+70h+var_C]
fmul    [esp+70h+var_70]
faddp   st(1), st
fld     [esp+70h+var_60]
fmul    [esp+70h+var_4]
faddp   st(1), st
fld     [esp+70h+var_C]
fmul    [esp+70h+var_6C]
fld     [esp+70h+var_68]
fmul    [esp+70h+var_8]
faddp   st(1), st
fld     [esp+70h+var_5C]
fmul    [esp+70h+var_4]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+20h]
fld     [esp+70h+var_6C]
fmul    st, st(1)
fld     [esp+70h+var_58]
fmul    [esp+70h+var_8]
faddp   st(1), st
fld     [esp+70h+var_4C]
fmul    [esp+70h+var_4]
faddp   st(1), st
fld     [esp+70h+var_54]
fmul    [esp+70h+var_8]
fld     st(2)
fmul    [esp+70h+var_70]
faddp   st(1), st
fld     [esp+70h+var_50]
fmul    [esp+70h+var_4]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+24h]
fld     [esp+70h+var_54]
fmul    [esp+70h+var_C]
fld     st(1)
fmul    [esp+70h+var_68]
faddp   st(1), st
fld     [esp+70h+var_48]
fmul    [esp+70h+var_4]
faddp   st(1), st
fld     st(1)
fmul    [esp+70h+var_64]
fld     [esp+70h+var_58]
fmul    [esp+70h+var_C]
faddp   st(1), st
fld     [esp+70h+var_44]
fmul    [esp+70h+var_4]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+28h]
fld     [esp+70h+var_5C]
fmul    st, st(1)
fld     [esp+70h+var_50]
fmul    [esp+70h+var_C]
faddp   st(1), st
fld     [esp+70h+var_44]
fmul    [esp+70h+var_8]
faddp   st(1), st
fxch    st(1)
fmul    [esp+70h+var_60]
fld     [esp+70h+var_4C]
fmul    [esp+70h+var_C]
faddp   st(1), st
fld     [esp+70h+var_48]
fmul    [esp+70h+var_8]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+2Ch]
fld     [esp+70h+var_5C]
fmul    [esp+70h+var_14]
fld     [esp+70h+var_1C]
fmul    [esp+70h+var_6C]
faddp   st(1), st
fld     [esp+70h+var_68]
fmul    [esp+70h+var_18]
faddp   st(1), st
fld     [esp+70h+var_60]
fmul    [esp+70h+var_14]
fld     [esp+70h+var_1C]
fmul    [esp+70h+var_70]
faddp   st(1), st
fld     [esp+70h+var_64]
fmul    [esp+70h+var_18]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+30h]
fld     [esp+70h+var_50]
fmul    [esp+70h+var_14]
fld     st(1)
fmul    [esp+70h+var_70]
faddp   st(1), st
fld     [esp+70h+var_54]
fmul    [esp+70h+var_18]
faddp   st(1), st
fld     [esp+70h+var_4C]
fmul    [esp+70h+var_14]
fld     st(2)
fmul    [esp+70h+var_6C]
faddp   st(1), st
fld     [esp+70h+var_58]
fmul    [esp+70h+var_18]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+34h]
fld     [esp+70h+var_64]
fmul    st, st(1)
fld     [esp+70h+var_58]
fmul    [esp+70h+var_1C]
faddp   st(1), st
fld     [esp+70h+var_44]
fmul    [esp+70h+var_14]
faddp   st(1), st
fld     [esp+70h+var_54]
fmul    [esp+70h+var_1C]
fld     st(2)
fmul    [esp+70h+var_68]
faddp   st(1), st
fld     [esp+70h+var_48]
fmul    [esp+70h+var_14]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+38h]
fld     [esp+70h+var_60]
fmul    st, st(1)
fld     [esp+70h+var_4C]
fmul    [esp+70h+var_1C]
faddp   st(1), st
fld     [esp+70h+var_48]
fmul    [esp+70h+var_18]
faddp   st(1), st
fxch    st(1)
fmul    [esp+70h+var_5C]
fld     [esp+70h+var_50]
fmul    [esp+70h+var_1C]
faddp   st(1), st
fld     [esp+70h+var_44]
fmul    [esp+70h+var_18]
faddp   st(1), st
fsubp   st(1), st
fstp    dword ptr [eax+3Ch]
fstp    st
fld     [esp+70h+var_38]
fmul    dword ptr [ecx]
fxch    st(1)
fmul    dword ptr [eax]
faddp   st(1), st
fld     [esp+70h+var_34]
fmul    dword ptr [eax+0Ch]
faddp   st(1), st
fld     [esp+70h+var_3C]
fmul    dword ptr [eax+4]
faddp   st(1), st
fld     st
fabs
fcomp   [esp+70h+arg_4]
fnstsw  ax
test    ah, 5
jp      short loc_100022D8
xor     al, al
fstp    st
add     esp, 70h
retn
fdivr   ds:flt_1000D56C
mov     eax, ecx
mov     ecx, 2
fld     st
add     eax, 20h ; ' '
dec     ecx
fmul    dword ptr [eax-28h]
fstp    dword ptr [eax-28h]
fld     st
fmul    dword ptr [eax-24h]
fstp    dword ptr [eax-24h]
fld     st
fmul    dword ptr [eax-20h]
fstp    dword ptr [eax-20h]
fld     st
fmul    dword ptr [eax-1Ch]
fstp    dword ptr [eax-1Ch]
fld     st
fmul    dword ptr [eax-18h]
fstp    dword ptr [eax-18h]
fld     st
fmul    dword ptr [eax-14h]
fstp    dword ptr [eax-14h]
fld     st
fmul    dword ptr [eax-10h]
fstp    dword ptr [eax-10h]
fld     st
fmul    dword ptr [eax-0Ch]
fstp    dword ptr [eax-0Ch]
jnz     short loc_100022E5
mov     al, 1
fstp    st
add     esp, 70h
retn

// 0x10002340 _Java_emulator_graphics3D_G3DUtils_intelSSE_1Invert4x4@16
push    ebx
push    ebp
mov     ebp, [esp+8+arg_8]
push    esi
mov     esi, [esp+0Ch+arg_0]
mov     eax, [esi]
push    edi
push    0
push    ebp
push    esi
call    dword ptr [eax+2F4h]
mov     edi, eax
call    sub_10001A10
test    al, al
jz      short loc_10002370
mov     ecx, [esp+10h+arg_C]
push    ecx; float
push    edi; int
call    sub_10001A80
jmp     short loc_1000237B
mov     edx, [esp+10h+arg_C]
push    edx; float
push    edi; int
call    sub_10001DB0
add     esp, 8
push    0
push    edi
push    ebp
mov     bl, al
mov     eax, [esi]
push    esi
call    dword ptr [eax+314h]
pop     edi
pop     esi
xor     eax, eax
test    bl, bl
pop     ebp
setnz   al
pop     ebx
retn    10h

// 0x100023a0 sub_100023A0
cmp     dword ptr [ecx+18h], 10h
mov     eax, [esp+arg_0]
mov     [ecx+14h], eax
jb      short loc_100023B7
mov     ecx, [ecx+4]
mov     byte ptr [ecx+eax], 0
retn    4
mov     byte ptr [ecx+eax+4], 0
retn    4

// 0x100023c0 sub_100023C0
mov     al, [esp+arg_0]
test    al, al
push    ebx
push    ebp
mov     ebp, [esp+8+arg_4]
mov     ebx, ecx
jz      short loc_100023FF
cmp     dword ptr [ebx+18h], 10h
jb      short loc_100023FF
test    ebp, ebp
mov     eax, [ebx+4]
push    edi
lea     edi, [ebx+4]
jbe     short loc_100023F5
push    esi
mov     ecx, ebp
mov     edx, ecx
shr     ecx, 2
mov     esi, eax
rep movsd
mov     ecx, edx
and     ecx, 3
rep movsb
pop     esi
push    eax; Block
call    j__free
add     esp, 4
pop     edi
mov     [ebx+14h], ebp
mov     dword ptr [ebx+18h], 0Fh
mov     byte ptr [ebx+ebp+4], 0
pop     ebp
pop     ebx
retn    8

// 0x10002420 sub_10002420
push    ebp
mov     ebp, [esp+4+arg_0]
push    esi
mov     esi, ecx
cmp     [esi+14h], ebp
push    edi
jnb     short loc_10002433
call    std::_String_base::_Xran(void)
mov     eax, [esi+14h]
mov     edi, [esp+0Ch+arg_4]
sub     eax, ebp
cmp     eax, edi
jnb     short loc_10002442
mov     edi, eax
test    edi, edi
jbe     short loc_1000248D
mov     ecx, [esi+18h]
cmp     ecx, 10h
push    ebx
lea     ebx, [esi+4]
jb      short loc_10002456
mov     edx, [ebx]
jmp     short loc_10002458
mov     edx, ebx
cmp     ecx, 10h
jb      short loc_10002461
mov     ecx, [ebx]
jmp     short loc_10002463
mov     ecx, ebx
sub     eax, edi
add     edx, ebp
push    eax; Size
add     edx, edi
push    edx; Src
add     ecx, ebp
push    ecx; void *
call    _memcpy
mov     eax, [esi+14h]
mov     ecx, [esi+18h]
sub     eax, edi
add     esp, 0Ch
cmp     ecx, 10h
mov     [esi+14h], eax
jb      short loc_10002488
mov     ebx, [ebx]
mov     byte ptr [ebx+eax], 0
pop     ebx
pop     edi
mov     eax, esi
pop     esi
pop     ebp
retn    8

// 0x100024a0 sub_100024A0
push    ebp
mov     ebp, esp
push    0FFFFFFFFh
push    offset SEH_100024A0
mov     eax, large fs:0
push    eax
mov     large fs:0, esp
sub     esp, 0Ch
mov     eax, [ebp+arg_0]
push    ebx
push    esi
mov     ebx, eax
or      ebx, 0Fh
cmp     ebx, 0FFFFFFFEh
push    edi
mov     esi, ecx
mov     [ebp+var_10], esp
mov     [ebp+var_14], esi
jbe     short loc_100024D7
mov     ebx, eax
jmp     short loc_100024F9
mov     edi, [esi+18h]
mov     eax, 0AAAAAAABh
mul     ebx
mov     ecx, edi
shr     ecx, 1
shr     edx, 1
cmp     edx, ecx
jnb     short loc_100024F9
mov     eax, 0FFFFFFFEh
sub     eax, ecx
cmp     edi, eax
ja      short loc_100024F9
lea     ebx, [ecx+edi]
lea     ecx, [ebx+1]
push    ecx; unsigned int
mov     [ebp+var_4], 0
call    operator new(uint)
mov     edx, eax
add     esp, 4
mov     [ebp+arg_0], edx
jmp     short loc_1000253C
mov     eax, [ebp+arg_0]
mov     [ebp+var_18], eax
inc     eax
mov     [ebp+var_10], esp
push    eax; unsigned int
mov     byte ptr [ebp+var_4], 2
call    operator new(uint)
mov     [ebp+arg_0], eax
add     esp, 4
mov     eax, offset loc_10002533
retn
mov     ebx, [ebp+var_18]
mov     esi, [ebp+var_14]
mov     edx, [ebp+arg_0]
mov     ecx, [ebp+arg_4]
test    ecx, ecx
jbe     short loc_10002567
cmp     dword ptr [esi+18h], 10h
jb      short loc_1000254E
mov     esi, [esi+4]
jmp     short loc_10002551
add     esi, 4
mov     eax, ecx
shr     ecx, 2
mov     edi, edx
rep movsd
mov     ecx, eax
and     ecx, 3
rep movsb
mov     esi, [ebp+var_14]
mov     ecx, [ebp+arg_4]
cmp     dword ptr [esi+18h], 10h
jb      short loc_1000257F
mov     ecx, [esi+4]
push    ecx; Block
call    j__free
mov     edx, [ebp+arg_0]
mov     ecx, [ebp+arg_4]
add     esp, 4
cmp     ebx, 10h
lea     eax, [esi+4]
mov     byte ptr [eax], 0
mov     [eax], edx
mov     [esi+18h], ebx
mov     [esi+14h], ecx
jb      short loc_10002594
mov     eax, edx
pop     edi
mov     byte ptr [eax+ecx], 0
mov     ecx, [ebp+var_C]
pop     esi
mov     large fs:0, ecx
pop     ebx
mov     esp, ebp
pop     ebp
retn    8
mov     esi, [ebp+var_14]
cmp     dword ptr [esi+18h], 10h
jb      short loc_100025C0
mov     edx, [esi+4]
push    edx; Block
call    j__free
add     esp, 4
push    0; pThrowInfo
mov     dword ptr [esi+18h], 0Fh
mov     dword ptr [esi+14h], 0
push    0; pExceptionObject
mov     byte ptr [esi+4], 0
call    _CxxThrowException(x,x)

// 0x10002610 sub_10002610
push    ebx
push    esi
mov     esi, [esp+8+arg_4]
push    edi
mov     edi, [esp+0Ch+arg_0]
cmp     [edi+14h], esi
mov     ebx, ecx
jnb     short loc_10002627
call    std::_String_base::_Xran(void)
mov     eax, [edi+14h]
sub     eax, esi
mov     esi, [esp+0Ch+arg_8]
cmp     eax, esi
jnb     short loc_10002636
mov     esi, eax
mov     edx, [ebx+14h]
or      eax, 0FFFFFFFFh
sub     eax, edx
cmp     eax, esi
ja      short loc_10002649
mov     ecx, ebx; this
call    std::_String_base::_Xlen(void)
test    esi, esi
jbe     loc_100026F1
push    ebp
mov     ebp, [ebx+14h]
add     ebp, esi
cmp     ebp, 0FFFFFFFEh
jbe     short loc_10002663
mov     ecx, ebx; this
call    std::_String_base::_Xlen(void)
mov     eax, [ebx+18h]
cmp     eax, ebp
jnb     short loc_1000268B
mov     ecx, [ebx+14h]
push    ecx
push    ebp
mov     ecx, ebx
call    sub_100024A0
test    ebp, ebp
jbe     short loc_100026F0
mov     ecx, [edi+18h]
mov     eax, 10h
cmp     ecx, eax
jb      short loc_100026B5
mov     edi, [edi+4]
jmp     short loc_100026B8
test    ebp, ebp
jnz     short loc_10002678
cmp     eax, 10h
mov     [ebx+14h], ebp
jb      short loc_100026A6
mov     eax, [ebx+4]
pop     ebp
pop     edi
mov     byte ptr [eax], 0
pop     esi
mov     eax, ebx
pop     ebx
retn    0Ch
pop     ebp
lea     eax, [ebx+4]
pop     edi
mov     byte ptr [eax], 0
pop     esi
mov     eax, ebx
pop     ebx
retn    0Ch
add     edi, 4
cmp     [ebx+18h], eax
lea     edx, [ebx+4]
jb      short loc_100026C4
mov     eax, [edx]
jmp     short loc_100026C6
mov     eax, edx
mov     ecx, esi
mov     esi, [esp+10h+arg_4]
add     esi, edi
mov     edi, [ebx+14h]
add     edi, eax
mov     eax, ecx
shr     ecx, 2
rep movsd
mov     ecx, eax
and     ecx, 3
rep movsb
cmp     dword ptr [ebx+18h], 10h
mov     [ebx+14h], ebp
jb      short loc_100026EC
mov     edx, [edx]
mov     byte ptr [edx+ebp], 0
pop     ebp
pop     edi
pop     esi
mov     eax, ebx
pop     ebx
retn    0Ch

// 0x10002700 sub_10002700
push    ebx
push    ebp
push    esi
mov     esi, [esp+0Ch+arg_4]
push    edi
mov     edi, [esp+10h+arg_0]
cmp     [edi+14h], esi
mov     ebx, ecx
jnb     short loc_10002718
call    std::_String_base::_Xran(void)
mov     ebp, [edi+14h]
mov     eax, [esp+10h+arg_8]
sub     ebp, esi
cmp     eax, ebp
jnb     short loc_10002727
mov     ebp, eax
cmp     ebx, edi
jnz     short loc_1000274A
push    0FFFFFFFFh
add     ebp, esi
push    ebp
mov     ecx, ebx
call    sub_10002420
push    esi
push    0
mov     ecx, ebx
call    sub_10002420
pop     edi
pop     esi
pop     ebp
mov     eax, ebx
pop     ebx
retn    0Ch
cmp     ebp, 0FFFFFFFEh
jbe     short loc_10002756
mov     ecx, ebx; this
call    std::_String_base::_Xlen(void)
mov     eax, [ebx+18h]
cmp     eax, ebp
jnb     short loc_1000277E
mov     eax, [ebx+14h]
push    eax
push    ebp
mov     ecx, ebx
call    sub_100024A0
test    ebp, ebp
jbe     short loc_100027DA
mov     ecx, [edi+18h]
mov     eax, 10h
cmp     ecx, eax
jb      short loc_100027A8
mov     edx, [edi+4]
jmp     short loc_100027AB
test    ebp, ebp
jnz     short loc_1000276B
cmp     eax, 10h
mov     [ebx+14h], ebp
jb      short loc_10002799
mov     eax, [ebx+4]
pop     edi
pop     esi
mov     byte ptr [eax], 0
pop     ebp
mov     eax, ebx
pop     ebx
retn    0Ch
pop     edi
lea     eax, [ebx+4]
pop     esi
mov     byte ptr [eax], 0
pop     ebp
mov     eax, ebx
pop     ebx
retn    0Ch
lea     edx, [edi+4]
cmp     [ebx+18h], eax
lea     eax, [ebx+4]
jb      short loc_100027B7
mov     edi, [eax]
jmp     short loc_100027B9
mov     edi, eax
add     esi, edx
mov     ecx, ebp
mov     edx, ecx
shr     ecx, 2
rep movsd
mov     ecx, edx
and     ecx, 3
rep movsb
cmp     dword ptr [ebx+18h], 10h
mov     [ebx+14h], ebp
jb      short loc_100027D6
mov     eax, [eax]
mov     byte ptr [eax+ebp], 0
pop     edi
pop     esi
pop     ebp
mov     eax, ebx
pop     ebx
retn    0Ch

// 0x100027f0 sub_100027F0
push    ebx
mov     ebx, ecx
mov     edx, [ebx+18h]
cmp     edx, 10h
push    esi
push    edi
jb      short loc_10002802
mov     eax, [ebx+4]
jmp     short loc_10002805
lea     eax, [ebx+4]
mov     esi, [esp+0Ch+arg_0]
cmp     esi, eax
jb      short loc_10002841
cmp     edx, 10h
lea     eax, [ebx+4]
jb      short loc_10002819
mov     ecx, [eax]
jmp     short loc_1000281B
mov     ecx, eax
mov     edi, [ebx+14h]
add     edi, ecx
cmp     edi, esi
jbe     short loc_10002841
cmp     edx, 10h
jb      short loc_1000282B
mov     eax, [eax]
mov     ecx, [esp+0Ch+arg_4]
push    ecx
sub     esi, eax
push    esi
push    ebx
mov     ecx, ebx
call    sub_10002610
pop     edi
pop     esi
pop     ebx
retn    8
mov     ecx, [ebx+14h]
mov     edi, [esp+0Ch+arg_4]
or      edx, 0FFFFFFFFh
sub     edx, ecx
cmp     edx, edi
ja      short loc_10002858
mov     ecx, ebx; this
call    std::_String_base::_Xlen(void)
test    edi, edi
jbe     loc_100028F7
push    ebp
mov     ebp, [ebx+14h]
add     ebp, edi
cmp     ebp, 0FFFFFFFEh
jbe     short loc_10002872
mov     ecx, ebx; this
call    std::_String_base::_Xlen(void)
mov     eax, [ebx+18h]
cmp     eax, ebp
jnb     short loc_10002894
mov     eax, [ebx+14h]
push    eax
push    ebp
mov     ecx, ebx
call    sub_100024A0
test    ebp, ebp
jbe     short loc_100028F6
cmp     dword ptr [ebx+18h], 10h
jb      short loc_100028BE
mov     eax, [ebx+4]
jmp     short loc_100028C1
test    ebp, ebp
jnz     short loc_10002887
cmp     eax, 10h
mov     [ebx+14h], ebp
jb      short loc_100028AF
mov     eax, [ebx+4]
pop     ebp
pop     edi
mov     byte ptr [eax], 0
pop     esi
mov     eax, ebx
pop     ebx
retn    8
pop     ebp
lea     eax, [ebx+4]
pop     edi
mov     byte ptr [eax], 0
pop     esi
mov     eax, ebx
pop     ebx
retn    8
lea     eax, [ebx+4]
mov     ecx, edi
mov     edi, [ebx+14h]
mov     edx, ecx
shr     ecx, 2
add     edi, eax
rep movsd
mov     ecx, edx
and     ecx, 3
rep movsb
cmp     dword ptr [ebx+18h], 10h
mov     [ebx+14h], ebp
jb      short loc_100028EF
mov     eax, [ebx+4]
mov     byte ptr [eax+ebp], 0
pop     ebp
pop     edi
pop     esi
mov     eax, ebx
pop     ebx
retn    8
lea     eax, [ebx+4]
mov     byte ptr [eax+ebp], 0
pop     ebp
pop     edi
pop     esi
mov     eax, ebx
pop     ebx
retn    8

// 0x10002900 sub_10002900
push    ebx
mov     ebx, ecx
mov     edx, [ebx+18h]
cmp     edx, 10h
push    esi
push    edi
jb      short loc_10002912
mov     eax, [ebx+4]
jmp     short loc_10002915
lea     eax, [ebx+4]
mov     esi, [esp+0Ch+arg_0]
cmp     esi, eax
jb      short loc_10002951
cmp     edx, 10h
lea     eax, [ebx+4]
jb      short loc_10002929
mov     ecx, [eax]
jmp     short loc_1000292B
mov     ecx, eax
mov     edi, [ebx+14h]
add     edi, ecx
cmp     edi, esi
jbe     short loc_10002951
cmp     edx, 10h
jb      short loc_1000293B
mov     eax, [eax]
mov     ecx, [esp+0Ch+arg_4]
push    ecx
sub     esi, eax
push    esi
push    ebx
mov     ecx, ebx
call    sub_10002700
pop     edi
pop     esi
pop     ebx
retn    8
push    ebp
mov     ebp, [esp+10h+arg_4]
cmp     ebp, 0FFFFFFFEh
jbe     short loc_10002962
mov     ecx, ebx; this
call    std::_String_base::_Xlen(void)
mov     eax, [ebx+18h]
cmp     eax, ebp
jnb     short loc_10002984
mov     edx, [ebx+14h]
push    edx
push    ebp
mov     ecx, ebx
call    sub_100024A0
test    ebp, ebp
jbe     short loc_100029E1
cmp     dword ptr [ebx+18h], 10h
jb      short loc_100029AE
mov     edi, [ebx+4]
jmp     short loc_100029B1
test    ebp, ebp
jnz     short loc_10002977
cmp     eax, 10h
mov     [ebx+14h], ebp
jb      short loc_1000299F
mov     eax, [ebx+4]
pop     ebp
pop     edi
mov     byte ptr [eax], 0
pop     esi
mov     eax, ebx
pop     ebx
retn    8
pop     ebp
lea     eax, [ebx+4]
pop     edi
mov     byte ptr [eax], 0
pop     esi
mov     eax, ebx
pop     ebx
retn    8
lea     edi, [ebx+4]
mov     ecx, ebp
mov     eax, ecx
shr     ecx, 2
rep movsd
mov     ecx, eax
and     ecx, 3
rep movsb
cmp     dword ptr [ebx+18h], 10h
mov     [ebx+14h], ebp
jb      short loc_100029DA
mov     eax, [ebx+4]
mov     byte ptr [eax+ebp], 0
pop     ebp
pop     edi
pop     esi
mov     eax, ebx
pop     ebx
retn    8
lea     eax, [ebx+4]
mov     byte ptr [eax+ebp], 0
pop     ebp
pop     edi
pop     esi
mov     eax, ebx
pop     ebx
retn    8

// 0x100029f0 _Java_emulator_media_AVIWriter_startAVI@24
mov     eax, [esp+arg_C]
mov     edx, [esp+arg_8]
push    0
mov     dword_10010FF4, eax
mov     eax, [esp+4+arg_0]
mov     ecx, [eax]
push    edx
push    eax
call    dword ptr [ecx+2A4h]
push    eax; lpString
mov     ecx, offset unk_10010FF0
call    sub_10001280
mov     ecx, offset unk_10010FF0
call    sub_10001840
xor     eax, eax
mov     dword_10010FC4, eax
mov     dword_10010FC8, eax
mov     dword_10010FCC, eax
mov     dword_10010FD0, eax
mov     dword_10010FD4, eax
mov     dword_10010FD8, eax
mov     ecx, [esp+arg_14]
mov     dword_10010FDC, eax
mov     dword_10010FE0, eax
mov     dword_10010FE4, eax
mov     dword_10010FE8, eax
mov     eax, [esp+arg_10]
mov     dword_10010FC8, eax
lea     eax, [eax+eax*2]
lea     eax, ds:1Fh[eax*8]
cdq
and     edx, 1Fh
add     eax, edx
sar     eax, 5
imul    eax, ecx
mov     dword_10010FCC, ecx
shl     eax, 2
push    offset dword_10010FC4
mov     ecx, offset unk_10010FF0
mov     dword_10010FC4, 28h ; '('
mov     word ptr dword_10010FD0, 1
mov     word ptr dword_10010FD0+2, 18h
mov     dword_10010FD8, eax
mov     dword_10010FD4, 0
call    sub_10001000
mov     ecx, dword_10010FD8
push    ecx; unsigned int
call    operator new(uint)
add     esp, 4
mov     ecx, offset unk_10010FF0
mov     lpBuffer, eax
call    sub_10001440
test    eax, eax
jz      short loc_10002AFC
mov     ecx, offset unk_10010FF0
call    sub_10001020
mov     edx, lpBuffer
push    edx; Block
call    j_j__free
add     esp, 4
xor     al, al
retn    18h
mov     dword_10010FEC, 1
mov     al, 1
retn    18h

// 0x10002b10 sub_10002B10
mov     edx, [esp+arg_0]
push    esi
mov     esi, ecx
mov     eax, edx
push    edi
mov     dword ptr [esi+18h], 0Fh
mov     dword ptr [esi+14h], 0
mov     byte ptr [esi+4], 0
lea     edi, [eax+1]
nop
mov     cl, [eax]
inc     eax
test    cl, cl
jnz     short loc_10002B30
sub     eax, edi
push    eax
push    edx
mov     ecx, esi
call    sub_10002900
pop     edi
mov     eax, esi
pop     esi
retn    4

// 0x10002b50 _Java_emulator_Emulator_regRightMenu@12
sub     esp, 40h
mov     eax, ___security_cookie
mov     edx, [esp+40h+arg_8]
push    ebx
push    ebp
push    esi
xor     ebx, ebx
push    ebx
mov     [esp+50h+StackCookie], eax
mov     eax, [esp+50h+dwDisposition]
mov     ecx, [eax]
push    edx
push    eax
call    dword ptr [ecx+2A4h]
push    23h ; '#'
push    offset aShellOpenWithK; "*\\shell\\Open with KEmulator\\command"
lea     ecx, [esp+54h+var_20]
mov     esi, eax
mov     [esp+54h+var_8], 0Fh
mov     [esp+54h+var_C], ebx
mov     byte ptr [esp+54h+lpSubKey], bl
call    sub_10002900
mov     eax, [esp+4Ch+var_8]
mov     ebp, 10h
cmp     eax, ebp
mov     eax, [esp+4Ch+lpSubKey]
jnb     short loc_10002BAB
lea     eax, [esp+4Ch+lpSubKey]
lea     ecx, [esp+4Ch+phkResult]
push    ecx; phkResult
push    20006h; samDesired
push    ebx; ulOptions
push    eax; lpSubKey
push    80000000h; hKey
call    ds:RegOpenKeyExA; ADVAPI32
test    eax, eax
jz      short loc_10002BFB
cmp     [esp+4Ch+var_8], ebp
mov     eax, [esp+4Ch+lpSubKey]
jnb     short loc_10002BD4
lea     eax, [esp+4Ch+lpSubKey]
lea     edx, [esp+4Ch+dwDisposition]
push    edx; lpdwDisposition
lea     ecx, [esp+50h+phkResult]
push    ecx; phkResult
push    ebx; lpSecurityAttributes
push    2001Fh; samDesired
push    ebx; dwOptions
push    offset ValueName; lpClass
push    ebx; Reserved
push    eax; lpSubKey
push    80000000h; hKey
call    ds:RegCreateKeyExA; ADVAPI32
test    eax, eax
jnz     short loc_10002C5B
mov     eax, esi
mov     [esp+4Ch+var_24], 0Fh
mov     [esp+4Ch+cbData], ebx
mov     byte ptr [esp+4Ch+Block], bl
lea     edx, [eax+1]
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_10002C10
sub     eax, edx
push    eax
push    esi
lea     ecx, [esp+54h+var_3C]
call    sub_10002900
mov     edx, [esp+4Ch+cbData]
mov     eax, [esp+4Ch+phkResult]
push    edx; cbData
push    esi; lpData
push    1; dwType
push    ebx; Reserved
push    offset ValueName; lpValueName
push    eax; hKey
call    ds:RegSetValueExA; ADVAPI32
cmp     [esp+4Ch+var_24], ebp
jb      short loc_10002C50
mov     ecx, [esp+4Ch+Block]
push    ecx; Block
call    j__free
add     esp, 4
mov     edx, [esp+4Ch+phkResult]
push    edx; hKey
call    ds:RegCloseKey; ADVAPI32
mov     eax, [esp+4Ch+var_8]
pop     esi
cmp     eax, ebp
pop     ebp
pop     ebx
jb      short loc_10002C73
mov     eax, [esp+40h+lpSubKey]
push    eax; Block
call    j__free
add     esp, 4
mov     ecx, [esp+40h+StackCookie]; StackCookie
call    __security_check_cookie(x)
add     esp, 40h
retn    0Ch

// 0x10002c90 _Java_emulator_Emulator_unregRightMenu@8
sub     esp, 28h
mov     eax, ___security_cookie
push    1Bh
push    offset aShellOpenWithK_0; "*\\shell\\Open with KEmulator"
lea     ecx, [esp+30h+var_20]
mov     [esp+30h+StackCookie], eax
mov     [esp+30h+var_8], 0Fh
mov     [esp+30h+var_C], 0
mov     byte ptr [esp+30h+lpSubKey], 0
call    sub_10002900
cmp     [esp+28h+var_8], 10h
mov     eax, [esp+28h+lpSubKey]
jnb     short loc_10002CD0
lea     eax, [esp+28h+lpSubKey]
push    ebp
push    esi
mov     esi, ds:RegOpenKeyExA; ADVAPI32
push    edi
lea     ecx, [esp+34h+phkResult]
push    ecx; phkResult
push    20006h; samDesired
push    0; ulOptions
push    eax; lpSubKey
push    80000000h; hKey
call    esi ; RegOpenKeyExA; ADVAPI32
test    eax, eax
mov     ebp, ds:RegDeleteKeyA; ADVAPI32
mov     edi, ds:RegCreateKeyExA; ADVAPI32
jz      short loc_10002D32
cmp     [esp+34h+var_8], 10h
mov     eax, [esp+34h+lpSubKey]
jnb     short loc_10002D0C
lea     eax, [esp+34h+lpSubKey]
lea     edx, [esp+34h+dwDisposition]
push    edx; lpdwDisposition
lea     ecx, [esp+38h+phkResult]
push    ecx; phkResult
push    0; lpSecurityAttributes
push    2001Fh; samDesired
push    0; dwOptions
push    offset ValueName; lpClass
push    0; Reserved
push    eax; lpSubKey
push    80000000h; hKey
call    edi ; RegCreateKeyExA; ADVAPI32
test    eax, eax
jnz     short loc_10002D49
mov     edx, [esp+34h+phkResult]
push    offset SubKey; "command"
push    edx; hKey
call    ebp ; RegDeleteKeyA; ADVAPI32
mov     eax, [esp+34h+phkResult]
push    eax; hKey
call    ds:RegCloseKey; ADVAPI32
push    7
push    offset aShell; "*\\shell"
lea     ecx, [esp+3Ch+var_20]
call    sub_10002900
cmp     [esp+34h+var_8], 10h
mov     eax, [esp+34h+lpSubKey]
jnb     short loc_10002D68
lea     eax, [esp+34h+lpSubKey]
lea     ecx, [esp+34h+phkResult]
push    ecx; phkResult
push    20006h; samDesired
push    0; ulOptions
push    eax; lpSubKey
push    80000000h; hKey
call    esi ; RegOpenKeyExA; ADVAPI32
test    eax, eax
jz      short loc_10002DB5
cmp     [esp+34h+var_8], 10h
mov     eax, [esp+34h+lpSubKey]
jnb     short loc_10002D8F
lea     eax, [esp+34h+lpSubKey]
lea     edx, [esp+34h+dwDisposition]
push    edx; lpdwDisposition
lea     ecx, [esp+38h+phkResult]
push    ecx; phkResult
push    0; lpSecurityAttributes
push    2001Fh; samDesired
push    0; dwOptions
push    offset ValueName; lpClass
push    0; Reserved
push    eax; lpSubKey
push    80000000h; hKey
call    edi ; RegCreateKeyExA; ADVAPI32
test    eax, eax
jnz     short loc_10002DCC
mov     edx, [esp+34h+phkResult]
push    offset aOpenWithKemula; "Open with KEmulator"
push    edx; hKey
call    ebp ; RegDeleteKeyA; ADVAPI32
mov     eax, [esp+34h+phkResult]
push    eax; hKey
call    ds:RegCloseKey; ADVAPI32
cmp     [esp+34h+var_8], 10h
pop     edi
pop     esi
pop     ebp
jb      short loc_10002DE3
mov     ecx, [esp+28h+lpSubKey]
push    ecx; Block
call    j__free
add     esp, 4
mov     ecx, [esp+28h+StackCookie]; StackCookie
call    __security_check_cookie(x)
add     esp, 28h
retn    8

// 0x10002e00 _Java_emulator_Emulator_regAssociateJar@20
sub     esp, 154h
mov     eax, ___security_cookie
mov     ecx, [esp+154h+arg_8]
push    ebx
push    ebp
push    esi
mov     esi, [esp+160h+arg_0]
push    edi
xor     ebx, ebx
push    ebx
push    ecx
mov     [esp+16Ch+StackCookie], eax
mov     eax, [esi]
push    esi
mov     [esp+170h+Type], 1
mov     [esp+170h+cbData], 100h
call    dword ptr [eax+2A4h]
mov     edx, [esi]
mov     ebp, eax
mov     eax, [esp+164h+arg_C]
push    ebx
push    eax
push    esi
call    dword ptr [edx+2A4h]
mov     edx, [esp+164h+arg_10]
mov     ecx, [esi]
push    ebx
push    edx
mov     edi, eax
push    esi
mov     [esp+170h+var_130], edi
call    dword ptr [ecx+2A4h]
mov     [esp+164h+lpData], eax
lea     eax, [esp+164h+phkResult]
push    eax; phkResult
push    2001Fh; samDesired
push    ebx; ulOptions
push    offset aJar; ".jar"
push    80000000h; hKey
mov     [esp+178h+var_108], 0Fh
mov     [esp+178h+var_10C], ebx
mov     byte ptr [esp+178h+lpSubKey], bl
call    ds:RegOpenKeyExA; ADVAPI32
test    eax, eax
mov     esi, ds:RegSetValueExA; ADVAPI32
jz      short loc_10002ED5
lea     ecx, [esp+164h+dwDisposition]
push    ecx; lpdwDisposition
lea     edx, [esp+168h+phkResult]
push    edx; phkResult
push    ebx; lpSecurityAttributes
push    2001Fh; samDesired
push    ebx; dwOptions
push    offset ValueName; lpClass
push    ebx; Reserved
push    offset aJar; ".jar"
push    80000000h; hKey
call    ds:RegCreateKeyExA; ADVAPI32
test    eax, eax
jnz     loc_10002FC8
lea     eax, [esp+164h+cbData]
push    eax; lpcbData
mov     eax, [esp+168h+phkResult]
lea     ecx, [esp+168h+Data]
push    ecx; lpData
lea     edx, [esp+16Ch+Type]
push    edx; lpType
push    ebx; lpReserved
push    offset ValueName; lpValueName
push    eax; hKey
call    ds:RegQueryValueExA; ADVAPI32
test    eax, eax
mov     byte ptr [esp+164h+Block], bl
mov     [esp+164h+var_13C], ebx
mov     [esp+164h+var_138], 0Fh
jz      loc_1000336E
xor     eax, eax
mov     ecx, 40h ; '@'
lea     edi, [esp+164h+Data]
rep stosd
lea     eax, [esp+164h+Data]
lea     edx, [eax+1]
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_10002F21
sub     eax, edx
push    eax
lea     ecx, [esp+168h+Data]
push    ecx
lea     ecx, [esp+16Ch+var_150]
call    sub_10002900
mov     edx, [esp+164h+var_13C]
mov     ecx, [esp+164h+phkResult]
push    edx; cbData
lea     eax, [esp+168h+Data]
push    eax; lpData
push    1; dwType
push    ebx; Reserved
push    offset aBackup; "Backup"
push    ecx; hKey
call    esi ; RegSetValueExA; ADVAPI32
cmp     [esp+164h+var_138], 10h
jb      short loc_10002F66
mov     edx, [esp+164h+Block]
push    edx; Block
call    j__free
add     esp, 4
mov     edi, [esp+164h+var_130]
mov     eax, ebp
mov     [esp+164h+var_138], 0Fh
mov     [esp+164h+var_13C], ebx
mov     byte ptr [esp+164h+Block], bl
lea     edx, [eax+1]
nop
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_10002F80
sub     eax, edx
push    eax
push    ebp
lea     ecx, [esp+16Ch+var_150]
call    sub_10002900
mov     edx, [esp+164h+var_13C]
mov     eax, [esp+164h+phkResult]
push    edx; cbData
push    ebp; lpData
push    1; dwType
push    ebx; Reserved
push    offset ValueName; lpValueName
push    eax; hKey
call    esi ; RegSetValueExA; ADVAPI32
cmp     [esp+164h+var_138], 10h
jb      short loc_10002FBD
mov     ecx, [esp+164h+Block]
push    ecx; Block
call    j__free
add     esp, 4
mov     edx, [esp+164h+phkResult]
push    edx; hKey
call    ds:RegCloseKey; ADVAPI32
lea     eax, [esp+164h+phkResult]
push    eax; phkResult
push    20006h; samDesired
push    ebx; ulOptions
push    ebp; lpSubKey
push    80000000h; hKey
call    ds:RegOpenKeyExA; ADVAPI32
test    eax, eax
jz      short loc_1000300A
lea     ecx, [esp+164h+dwDisposition]
push    ecx; lpdwDisposition
lea     edx, [esp+168h+phkResult]
push    edx; phkResult
push    ebx; lpSecurityAttributes
push    2001Fh; samDesired
push    ebx; dwOptions
push    offset ValueName; lpClass
push    ebx; Reserved
push    ebp; lpSubKey
push    80000000h; hKey
call    ds:RegCreateKeyExA; ADVAPI32
test    eax, eax
jnz     short loc_10003068
mov     eax, ebp
mov     [esp+164h+var_138], 0Fh
mov     [esp+164h+var_13C], ebx
mov     byte ptr [esp+164h+Block], bl
lea     edx, [eax+1]
nop
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_10003020
sub     eax, edx
push    eax
push    ebp
lea     ecx, [esp+16Ch+var_150]
call    sub_10002900
mov     eax, [esp+164h+var_13C]
mov     ecx, [esp+164h+phkResult]
push    eax; cbData
push    ebp; lpData
push    1; dwType
push    ebx; Reserved
push    offset ValueName; lpValueName
push    ecx; hKey
call    esi ; RegSetValueExA; ADVAPI32
cmp     [esp+164h+var_138], 10h
jb      short loc_1000305D
mov     edx, [esp+164h+Block]
push    edx; Block
call    j__free
add     esp, 4
mov     eax, [esp+164h+phkResult]
push    eax; hKey
call    ds:RegCloseKey; ADVAPI32
mov     eax, ebp
lea     edx, [eax+1]
lea     ecx, [ecx+0]
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_10003070
sub     eax, edx
push    eax
push    ebp
lea     ecx, [esp+16Ch+var_120]
call    sub_10002900
push    0Ch
push    offset aDefaulticon; "\\DefaultIcon"
lea     ecx, [esp+16Ch+var_120]
call    sub_100027F0
cmp     [esp+164h+var_108], 10h
mov     eax, [esp+164h+lpSubKey]
jnb     short loc_100030A3
lea     eax, [esp+164h+lpSubKey]
lea     ecx, [esp+164h+phkResult]
push    ecx; phkResult
push    20006h; samDesired
push    ebx; ulOptions
push    eax; lpSubKey
push    80000000h; hKey
call    ds:RegOpenKeyExA; ADVAPI32
test    eax, eax
jz      short loc_100030F4
cmp     [esp+164h+var_108], 10h
mov     eax, [esp+164h+lpSubKey]
jnb     short loc_100030CD
lea     eax, [esp+164h+lpSubKey]
lea     edx, [esp+164h+dwDisposition]
push    edx; lpdwDisposition
lea     ecx, [esp+168h+phkResult]
push    ecx; phkResult
push    ebx; lpSecurityAttributes
push    2001Fh; samDesired
push    ebx; dwOptions
push    offset ValueName; lpClass
push    ebx; Reserved
push    eax; lpSubKey
push    80000000h; hKey
call    ds:RegCreateKeyExA; ADVAPI32
test    eax, eax
jnz     short loc_10003158
mov     eax, edi
mov     [esp+164h+var_138], 0Fh
mov     [esp+164h+var_13C], ebx
mov     byte ptr [esp+164h+Block], bl
lea     edx, [eax+1]
lea     esp, [esp+0]
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_10003110
sub     eax, edx
push    eax
push    edi
lea     ecx, [esp+16Ch+var_150]
call    sub_10002900
mov     edx, [esp+164h+var_13C]
mov     eax, [esp+164h+phkResult]
push    edx; cbData
push    edi; lpData
push    1; dwType
push    ebx; Reserved
push    offset ValueName; lpValueName
push    eax; hKey
call    esi ; RegSetValueExA; ADVAPI32
cmp     [esp+164h+var_138], 10h
jb      short loc_1000314D
mov     ecx, [esp+164h+Block]
push    ecx; Block
call    j__free
add     esp, 4
mov     edx, [esp+164h+phkResult]
push    edx; hKey
call    ds:RegCloseKey; ADVAPI32
mov     eax, ebp
lea     edx, [eax+1]
lea     ecx, [ecx+0]
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_10003160
sub     eax, edx
push    eax
push    ebp
lea     ecx, [esp+16Ch+var_120]
call    sub_10002900
push    6
push    offset aShell_0; "\\Shell"
lea     ecx, [esp+16Ch+var_120]
call    sub_100027F0
cmp     [esp+164h+var_108], 10h
mov     eax, [esp+164h+lpSubKey]
jnb     short loc_10003193
lea     eax, [esp+164h+lpSubKey]
mov     edi, ds:RegOpenKeyExA; ADVAPI32
lea     ecx, [esp+164h+phkResult]
push    ecx; phkResult
push    20006h; samDesired
push    ebx; ulOptions
push    eax; lpSubKey
push    80000000h; hKey
call    edi ; RegOpenKeyExA; ADVAPI32
test    eax, eax
jz      short loc_100031E6
cmp     [esp+164h+var_108], 10h
mov     eax, [esp+164h+lpSubKey]
jnb     short loc_100031BF
lea     eax, [esp+164h+lpSubKey]
lea     edx, [esp+164h+dwDisposition]
push    edx; lpdwDisposition
lea     ecx, [esp+168h+phkResult]
push    ecx; phkResult
push    ebx; lpSecurityAttributes
push    2001Fh; samDesired
push    ebx; dwOptions
push    offset ValueName; lpClass
push    ebx; Reserved
push    eax; lpSubKey
push    80000000h; hKey
call    ds:RegCreateKeyExA; ADVAPI32
test    eax, eax
jnz     short loc_1000323E
push    4
push    offset Data; "Open"
lea     ecx, [esp+16Ch+var_150]
mov     [esp+16Ch+var_138], 0Fh
mov     [esp+16Ch+var_13C], ebx
mov     byte ptr [esp+16Ch+Block], bl
call    sub_10002900
mov     edx, [esp+164h+var_13C]
mov     eax, [esp+164h+phkResult]
push    edx; cbData
push    offset Data; "Open"
push    1; dwType
push    ebx; Reserved
push    offset ValueName; lpValueName
push    eax; hKey
call    esi ; RegSetValueExA; ADVAPI32
cmp     [esp+164h+var_138], 10h
jb      short loc_10003233
mov     ecx, [esp+164h+Block]
push    ecx; Block
call    j__free
add     esp, 4
mov     edx, [esp+164h+phkResult]
push    edx; hKey
call    ds:RegCloseKey; ADVAPI32
mov     eax, ebp
lea     edx, [eax+1]
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_10003243
sub     eax, edx
push    eax
push    ebp
lea     ecx, [esp+16Ch+var_120]
call    sub_10002900
push    13h
push    offset aShellOpenComma; "\\Shell\\Open\\Command"
lea     ecx, [esp+16Ch+var_120]
call    sub_100027F0
mov     eax, [esp+164h+var_108]
mov     ebp, 10h
cmp     eax, ebp
mov     eax, [esp+164h+lpSubKey]
jnb     short loc_1000327C
lea     eax, [esp+164h+lpSubKey]
lea     ecx, [esp+164h+phkResult]
push    ecx; phkResult
push    20006h; samDesired
push    ebx; ulOptions
push    eax; lpSubKey
push    80000000h; hKey
call    edi ; RegOpenKeyExA; ADVAPI32
test    eax, eax
jz      short loc_100032C8
cmp     [esp+164h+var_108], ebp
mov     eax, [esp+164h+lpSubKey]
jnb     short loc_100032A1
lea     eax, [esp+164h+lpSubKey]
lea     edx, [esp+164h+dwDisposition]
push    edx; lpdwDisposition
lea     ecx, [esp+168h+phkResult]
push    ecx; phkResult
push    ebx; lpSecurityAttributes
push    2001Fh; samDesired
push    ebx; dwOptions
push    offset ValueName; lpClass
push    ebx; Reserved
push    eax; lpSubKey
push    80000000h; hKey
call    ds:RegCreateKeyExA; ADVAPI32
test    eax, eax
jnz     short loc_1000332E
mov     ebp, [esp+164h+lpData]
mov     eax, ebp
mov     [esp+164h+var_138], 0Fh
mov     [esp+164h+var_13C], ebx
mov     byte ptr [esp+164h+Block], bl
lea     edx, [eax+1]
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_100032E1
sub     eax, edx
push    eax
push    ebp
lea     ecx, [esp+16Ch+var_150]
call    sub_10002900
mov     edx, [esp+164h+var_13C]
mov     eax, [esp+164h+phkResult]
push    edx; cbData
push    ebp; lpData
push    1; dwType
push    ebx; Reserved
push    offset ValueName; lpValueName
push    eax; hKey
call    esi ; RegSetValueExA; ADVAPI32
cmp     [esp+164h+var_138], 10h
jb      short loc_1000331E
mov     ecx, [esp+164h+Block]
push    ecx; Block
call    j__free
add     esp, 4
mov     edx, [esp+164h+phkResult]
push    edx; hKey
call    ds:RegCloseKey; ADVAPI32
mov     ebp, 10h
push    ebx; dwItem2
push    ebx; dwItem1
push    2000h; uFlags
push    8000000h; wEventId
call    ds:SHChangeNotify; SHELL32
mov     eax, [esp+164h+var_108]
pop     edi
pop     esi
cmp     eax, ebp
pop     ebp
pop     ebx
jb      short loc_10003359
mov     eax, [esp+154h+lpSubKey]
push    eax; Block
call    j__free
add     esp, 4
mov     ecx, [esp+154h+StackCookie]; StackCookie
call    __security_check_cookie(x)
add     esp, 154h
retn    14h
lea     eax, [esp+164h+Data]
lea     edx, [eax+1]
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_10003375
sub     eax, edx
push    eax
lea     eax, [esp+168h+Data]
push    eax
lea     ecx, [esp+16Ch+var_150]
call    sub_10002900
mov     ecx, [esp+164h+var_13C]
mov     eax, [esp+164h+phkResult]
push    ecx; cbData
lea     edx, [esp+168h+Data]
push    edx; lpData
push    1; dwType
push    ebx; Reserved
push    offset aBackup; "Backup"
push    eax; hKey
call    esi ; RegSetValueExA; ADVAPI32
cmp     [esp+164h+var_138], 10h
jb      loc_10002F6A
mov     ecx, [esp+164h+Block]
push    ecx; Block
call    j__free
add     esp, 4
jmp     loc_10002F6A

// 0x100033d0 _Java_emulator_Emulator_unregAssociateJar@12
push    ebp
mov     ebp, esp
and     esp, 0FFFFFFF8h
sub     esp, 14Ch
mov     eax, ___security_cookie
mov     edx, [ebp+arg_8]
push    ebx
push    esi
push    edi
xor     ebx, ebx
push    ebx
mov     [esp+15Ch+StackCookie], eax
mov     eax, [ebp+arg_0]
mov     ecx, [eax]
push    edx
push    eax
mov     [esp+164h+Type], 1
mov     [esp+164h+cbData], 100h
mov     [esp+164h+var_10C], 0Fh
mov     [esp+164h+var_110], ebx
mov     byte ptr [esp+164h+lpSubKey], bl
call    dword ptr [ecx+2A4h]
mov     esi, eax
lea     edx, [eax+1]
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_10003423
sub     eax, edx
push    eax
push    esi
lea     ecx, [esp+160h+var_124]
call    sub_10002900
push    0Bh
push    offset aShellOpen; "\\Shell\\Open"
lea     ecx, [esp+160h+var_124]
call    sub_100027F0
cmp     [esp+158h+var_10C], 10h
mov     eax, [esp+158h+lpSubKey]
jnb     short loc_10003456
lea     eax, [esp+158h+lpSubKey]
mov     edi, ds:RegOpenKeyExA; ADVAPI32
lea     ecx, [esp+158h+phkResult]
push    ecx; phkResult
push    2001Fh; samDesired
push    ebx; ulOptions
push    eax; lpSubKey
push    80000000h; hKey
call    edi ; RegOpenKeyExA; ADVAPI32
test    eax, eax
jnz     short loc_1000348E
mov     edx, [esp+158h+phkResult]
push    offset aCommand_0; "Command"
push    edx; hKey
call    ds:RegDeleteKeyA; ADVAPI32
mov     eax, [esp+158h+phkResult]
push    eax; hKey
call    ds:RegCloseKey; ADVAPI32
mov     eax, esi
lea     edx, [eax+1]
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_10003493
sub     eax, edx
push    eax
push    esi
lea     ecx, [esp+160h+var_124]
call    sub_10002900
push    6
push    offset aShell_0; "\\Shell"
lea     ecx, [esp+160h+var_124]
call    sub_100027F0
cmp     [esp+158h+var_10C], 10h
mov     eax, [esp+158h+lpSubKey]
jnb     short loc_100034C6
lea     eax, [esp+158h+lpSubKey]
lea     ecx, [esp+158h+phkResult]
push    ecx; phkResult
push    2001Fh; samDesired
push    ebx; ulOptions
push    eax; lpSubKey
push    80000000h; hKey
call    edi ; RegOpenKeyExA; ADVAPI32
test    eax, eax
jnz     short loc_100034F8
mov     edx, [esp+158h+phkResult]
push    offset Data; "Open"
push    edx; hKey
call    ds:RegDeleteKeyA; ADVAPI32
mov     eax, [esp+158h+phkResult]
push    eax; hKey
call    ds:RegCloseKey; ADVAPI32
mov     eax, esi
lea     edx, [eax+1]
lea     ecx, [ecx+0]
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_10003500
sub     eax, edx
push    eax
push    esi
lea     ecx, [esp+160h+var_124]
call    sub_10002900
cmp     [esp+158h+var_10C], 10h
mov     eax, [esp+158h+lpSubKey]
jnb     short loc_10003523
lea     eax, [esp+158h+lpSubKey]
lea     ecx, [esp+158h+phkResult]
push    ecx; phkResult
push    2001Fh; samDesired
push    ebx; ulOptions
push    eax; lpSubKey
push    80000000h; hKey
call    edi ; RegOpenKeyExA; ADVAPI32
test    eax, eax
jnz     short loc_10003565
mov     edx, [esp+158h+phkResult]
push    offset aDefaulticon_0; "DefaultIcon"
push    edx; hKey
call    ds:RegDeleteKeyA; ADVAPI32
mov     eax, [esp+158h+phkResult]
push    offset aShell_1; "Shell"
push    eax; hKey
call    ds:RegDeleteKeyA; ADVAPI32
mov     ecx, [esp+158h+phkResult]
push    ecx; hKey
call    ds:RegCloseKey; ADVAPI32
lea     edx, [esp+158h+phkResult]
push    edx; phkResult
push    2001Fh; samDesired
push    ebx; ulOptions
push    offset ValueName; lpSubKey
push    80000000h; hKey
call    edi ; RegOpenKeyExA; ADVAPI32
test    eax, eax
jnz     short loc_10003597
mov     eax, [esp+158h+phkResult]
push    esi; lpSubKey
push    eax; hKey
call    ds:RegDeleteKeyA; ADVAPI32
mov     ecx, [esp+158h+phkResult]
push    ecx; hKey
call    ds:RegCloseKey; ADVAPI32
lea     edx, [esp+158h+phkResult]
push    edx; phkResult
push    2001Fh; samDesired
push    ebx; ulOptions
push    offset aJar; ".jar"
push    80000000h; hKey
call    edi ; RegOpenKeyExA; ADVAPI32
test    eax, eax
jnz     loc_1000369C
lea     eax, [esp+158h+cbData]
push    eax; lpcbData
mov     eax, [esp+15Ch+phkResult]
lea     ecx, [esp+15Ch+Data]
push    ecx; lpData
lea     edx, [esp+160h+Type]
push    edx; lpType
push    ebx; lpReserved
push    offset aBackup; "Backup"
push    eax; hKey
call    ds:RegQueryValueExA; ADVAPI32
test    eax, eax
mov     byte ptr [esp+158h+Block], bl
mov     [esp+158h+var_130], ebx
mov     [esp+158h+var_12C], 0Fh
jnz     short loc_10003634
lea     eax, [esp+158h+Data]
lea     edx, [eax+1]
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_100035F1
sub     eax, edx
push    eax
lea     ecx, [esp+15Ch+Data]
push    ecx
lea     ecx, [esp+160h+var_144]
call    sub_10002900
mov     edx, [esp+158h+var_130]
mov     ecx, [esp+158h+phkResult]
push    edx; cbData
lea     eax, [esp+15Ch+Data]
push    eax; lpData
push    1; dwType
push    ebx; Reserved
push    offset ValueName; lpValueName
push    ecx; hKey
call    ds:RegSetValueExA; ADVAPI32
cmp     [esp+158h+var_12C], 10h
jb      short loc_10003691
mov     edx, [esp+158h+Block]
push    edx
jmp     short loc_10003689
xor     eax, eax
mov     ecx, 40h ; '@'
lea     edi, [esp+158h+Data]
rep stosd
lea     eax, [esp+158h+Data]
lea     edx, [eax+1]
mov     cl, [eax]
inc     eax
cmp     cl, bl
jnz     short loc_10003648
sub     eax, edx
push    eax
lea     eax, [esp+15Ch+Data]
push    eax
lea     ecx, [esp+160h+var_144]
call    sub_10002900
mov     ecx, [esp+158h+var_130]
mov     eax, [esp+158h+phkResult]
push    ecx; cbData
lea     edx, [esp+15Ch+Data]
push    edx; lpData
push    1; dwType
push    ebx; Reserved
push    offset ValueName; lpValueName
push    eax; hKey
call    ds:RegSetValueExA; ADVAPI32
cmp     [esp+158h+var_12C], 10h
jb      short loc_10003691
mov     ecx, [esp+158h+Block]
push    ecx; Block
call    j__free
add     esp, 4
mov     edx, [esp+158h+phkResult]
push    edx; hKey
call    ds:RegCloseKey; ADVAPI32
push    ebx; dwItem2
push    ebx; dwItem1
push    2000h; uFlags
push    8000000h; wEventId
call    ds:SHChangeNotify; SHELL32
cmp     [esp+158h+var_10C], 10h
jb      short loc_100036C2
mov     eax, [esp+158h+lpSubKey]
push    eax; Block
call    j__free
add     esp, 4
mov     ecx, [esp+158h+StackCookie]; StackCookie
call    __security_check_cookie(x)
pop     edi
pop     esi
pop     ebx
mov     esp, ebp
pop     ebp
retn    0Ch