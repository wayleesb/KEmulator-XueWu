// 0x10001000 sub_10001000
void __thiscall sub_10001000(int this, const void *a2)
{
  qmemcpy((void *)(this + 8), a2, 40);
}

// 0x10001020 sub_10001020
void __thiscall sub_10001020(int this)
{
  if ( *(_DWORD *)(this + 60) != 0 )
  {
    AVIStreamRelease(pavi: *(PAVISTREAM *)(this + 60));
    *(_DWORD *)(this + 60) = 0;
  }
  if ( *(_DWORD *)(this + 64) != 0 )
  {
    AVIStreamRelease(pavi: *(PAVISTREAM *)(this + 64));
    *(_DWORD *)(this + 64) = 0;
  }
  if ( *(_DWORD *)(this + 56) != 0 )
  {
    AVIFileRelease(pfile: *(PAVIFILE *)(this + 56));
    *(_DWORD *)(this + 56) = 0;
  }
  AVIFileExit();
}

// 0x10001070 sub_10001070
HRESULT __thiscall sub_10001070(int this, LPVOID lpBuffer)
{
  HRESULT result; // eax

  result = AVIStreamWrite(
             pavi: *(PAVISTREAM *)(this + 64),
             lStart: *(_DWORD *)(this + 52),
             lSamples: 1,
             lpBuffer,
             cbBuffer: *(_DWORD *)(this + 28),
             dwFlags: 0x10u,
             plSampWritten: nullptr,
             plBytesWritten: nullptr);
  ++*(_DWORD *)(this + 52);
  return result;
}

// 0x100010a0 sub_100010A0
_DWORD *__thiscall sub_100010A0(_DWORD *this, LPCSTR lpString)
{
  _DWORD *v3; // esi

  v3 = operator new(a1: 0xCu);
  if ( v3 != nullptr )
  {
    v3[1] = 0;
    v3[2] = 1;
    *v3 = sub_100036E0(lpString);
  }
  else
  {
    v3 = nullptr;
  }
  *this = v3;
  if ( v3 == nullptr )
    sub_100039A0(a1: -2147024882);
  return this;
}

// 0x10001130 sub_10001130
BSTR *__thiscall sub_10001130(BSTR *this, BSTR **a2, OLECHAR ***a3)
{
  OLECHAR *v5; // eax
  UINT v6; // ebp
  BSTR v7; // eax
  BSTR *v8; // ecx
  const void **v9; // eax
  UINT v11; // [esp+14h] [ebp+4h]

  *(this + 1) = nullptr;
  *(this + 2) = (BSTR)1;
  if ( *a2 != nullptr && **a2 != nullptr )
    v11 = SysStringLen(pbstr: **a2);
  else
    v11 = 0;
  if ( *a3 != nullptr && (v5 = **a3) != nullptr )
    v6 = SysStringLen(pbstr: v5);
  else
    v6 = 0;
  v7 = SysAllocStringByteLen(psz: nullptr, len: 2 * (v11 + v6));
  *this = v7;
  if ( v7 == nullptr )
    sub_100039A0(a1: -2147024882);
  v8 = *a2;
  if ( *a2 != nullptr && *v8 != nullptr )
    qmemcpy(v7, *v8, 2 * v11 + 2);
  v9 = (const void **)*a3;
  if ( *a3 != nullptr && *v9 != nullptr )
    qmemcpy(&(*this)[v11], *v9, 2 * v6 + 2);
  return this;
}

// 0x10001210 sub_10001210
int __thiscall sub_10001210(char *Block)
{
  char *v2; // edi

  v2 = Block + 8;
  if ( InterlockedDecrement(lpAddend: (volatile LONG *)Block + 2) != 0 )
    return *(_DWORD *)v2;
  if ( Block != nullptr )
  {
    if ( *(_DWORD *)Block != 0 )
      SysFreeString(bstrString: *(BSTR *)Block);
    if ( *((_DWORD *)Block + 1) != 0 )
      j__free(Block: *((void **)Block + 1));
    j__free(Block);
  }
  return 0;
}

// 0x10001260 sub_10001260
int __thiscall sub_10001260(char **this)
{
  char *v2; // ecx
  int result; // eax

  v2 = *this;
  if ( v2 != nullptr )
  {
    result = sub_10001210(Block: v2);
    *this = nullptr;
  }
  return result;
}

// 0x10001280 sub_10001280
char **__thiscall sub_10001280(char **this, LPCSTR lpString)
{
  char *v3; // ecx
  char *v4; // esi

  v3 = *this;
  if ( v3 != nullptr )
  {
    sub_10001210(Block: v3);
    *this = nullptr;
  }
  v4 = (char *)operator new(a1: 0xCu);
  if ( v4 != nullptr )
  {
    *((_DWORD *)v4 + 1) = 0;
    *((_DWORD *)v4 + 2) = 1;
    *(_DWORD *)v4 = sub_100036E0(lpString);
  }
  else
  {
    v4 = nullptr;
  }
  *this = v4;
  if ( v4 == nullptr )
    sub_100039A0(a1: -2147024882);
  return this;
}

// 0x10001320 sub_10001320
BSTR **__thiscall sub_10001320(BSTR **this, OLECHAR ***a2)
{
  BSTR *v3; // eax
  BSTR *v4; // edi

  v3 = (BSTR *)operator new(a1: 0xCu);
  if ( v3 != nullptr )
    v4 = sub_10001130(this: v3, a2: this, a3: a2);
  else
    v4 = nullptr;
  if ( v4 == nullptr )
    sub_100039A0(a1: -2147024882);
  if ( *this != nullptr )
  {
    sub_10001210(Block: (char *)*this);
    *this = nullptr;
  }
  *this = v4;
  return this;
}

// 0x100013c0 sub_100013C0
_DWORD *__thiscall sub_100013C0(_DWORD *this)
{
  sub_100010A0(this, lpString: "Untitled.avi");
  *(this + 1) = 30;
  *(this + 12) = 0;
  *(this + 14) = 0;
  *(this + 15) = 0;
  *(this + 16) = 0;
  *(this + 2) = 0;
  *(this + 3) = 0;
  *(this + 4) = 0;
  *(this + 5) = 0;
  *(this + 6) = 0;
  *(this + 7) = 0;
  *(this + 8) = 0;
  *(this + 9) = 0;
  *(this + 10) = 0;
  *(this + 11) = 0;
  return this;
}

// 0x10001440 sub_10001440
int __thiscall sub_10001440(_DWORD *this)
{
  char **v2; // ebx
  char *v4; // edi
  const CHAR *v5; // edi
  HRESULT v6; // edi
  DWORD v7; // edx
  DWORD v8; // ecx
  BSTR **v9; // esi
  HRESULT v10; // ebx
  BSTR **v11; // esi
  HRESULT v12; // ebx
  HRESULT v13; // edi
  int v14; // [esp-8h] [ebp-4F0h]
  int v15; // [esp-4h] [ebp-4ECh]
  void *Block; // [esp+Ch] [ebp-4DCh] BYREF
  LPAVICOMPRESSOPTIONS plpOptions; // [esp+10h] [ebp-4D8h] BYREF
  AVICOMPRESSOPTIONS Options; // [esp+14h] [ebp-4D4h] BYREF
  AVISTREAMINFOA psi; // [esp+40h] [ebp-4A8h] BYREF
  char Format[1028]; // [esp+D0h] [ebp-418h] BYREF
  int v21; // [esp+4E4h] [ebp-4h]

  v2 = (char **)(this + 12);
  plpOptions = &Options;
  Block = this + 12;
  sub_10001280(this: (char **)this + 12, lpString: "Ok");
  if ( VideoForWindowsVersion() >> 16 < 0x10A )
  {
    sub_10001280(this: v2, lpString: "Version of Video for Windows too old. Come on, join the 21th century!");
    return 1;
  }
  AVIFileInit();
  v4 = (char *)*this;
  if ( *this != 0 )
  {
    if ( *((_DWORD *)v4 + 1) == 0 )
      *((_DWORD *)v4 + 1) = sub_10003840(lpWideCharStr: *(LPCWCH *)v4);
    v5 = *((const CHAR **)v4 + 1);
  }
  else
  {
    v5 = nullptr;
  }
  v6 = AVIFileOpenA(ppfile: (PAVIFILE *)this + 14, szFile: v5, uMode: 0x1001u, lpHandler: nullptr);
  if ( v6 != 0 )
  {
    printf(Format, "AVI Engine failed to initialize. Check filename %s.", *this);
    sub_10001280(this: v2, lpString: Format);
    if ( v6 > -2147205017 )
    {
      if ( v6 != -2147205011 )
      {
        if ( v6 == -2147205009 )
        {
          sub_100010A0(this: &Block, lpString: "A disk error occurred while opening the file.");
          v21 = 3;
          goto LABEL_19;
        }
        return v6;
      }
      sub_100010A0(this: &Block, lpString: "A disk error occurred while reading the file.");
      v21 = 2;
      sub_10001320(this: (BSTR **)v2, a2: (OLECHAR ***)&Block);
    }
    else
    {
      switch ( v6 )
      {
        case -2147221164:
          sub_100010A0(
            this: &Block,
            lpString: "According to the registry, the type of file specified in AVIFileOpen does not have a handler to process it");
          v21 = 4;
          sub_10001320(this: (BSTR **)v2, a2: (OLECHAR ***)&Block);
          sub_10001260(this: (char **)&Block);
          return -2147221164;
        case -2147205018:
          sub_100010A0(
            this: &Block,
            lpString: "The file couldn't be read, indicating a corrupt file or an unrecognized format.");
          v21 = 0;
LABEL_19:
          sub_10001320(this: (BSTR **)v2, a2: (OLECHAR ***)&Block);
          sub_10001260(this: (char **)&Block);
          return v6;
        case -2147205017:
          sub_100010A0(this: &Block, lpString: "The file could not be opened because of insufficient memory.");
          v21 = 1;
          sub_10001320(this: (BSTR **)v2, a2: (OLECHAR ***)&Block);
          break;
        default:
          return v6;
      }
    }
    goto LABEL_24;
  }
  v7 = *(this + 7);
  memset(&psi, 0, sizeof(psi));
  v8 = *(this + 1);
  psi.fccHandler = 0;
  v15 = *(this + 4);
  psi.dwRate = v8;
  v14 = *(this + 3);
  psi.dwSuggestedBufferSize = v7;
  psi.fccType = 1935960438;
  psi.dwScale = 1;
  SetRect(lprc: &psi.rcFrame, xLeft: 0, yTop: 0, xRight: v14, yBottom: v15);
  v6 = AVIFileCreateStreamA(pfile: (PAVIFILE)*(this + 14), ppavi: (PAVISTREAM *)this + 15, &psi);
  if ( v6 != 0 )
  {
    v9 = (BSTR **)Block;
    sub_10001280(this: (char **)Block, lpString: "AVI Stream creation failed. Check Bitmap info.");
    if ( v6 != -2147205006 )
      return v6;
    sub_100010A0(this: &Block, lpString: " Read only file.");
    v21 = 5;
    sub_10001320(this: v9, a2: (OLECHAR ***)&Block);
LABEL_24:
    if ( Block != nullptr )
      sub_10001210((char *)Block);
    return v6;
  }
  memset(&Options, 0, sizeof(Options));
  if ( AVISaveOptions(hwnd: nullptr, uiFlags: 0, nStreams: 1, ppavi: (PAVISTREAM *)this + 15, &plpOptions) == 0 )
  {
    AVISaveOptionsFree(nStreams: 1, &plpOptions);
    return 1;
  }
  v10 = AVIMakeCompressedStream(
          ppsCompressed: (PAVISTREAM *)this + 16,
          ppsSource: (PAVISTREAM)*(this + 15),
          lpOptions: &Options,
          pclsidHandler: nullptr);
  if ( v10 != 0 )
  {
    v11 = (BSTR **)Block;
    sub_10001280(this: (char **)Block, lpString: "AVI Compressed Stream creation failed.");
    switch ( v10 )
    {
      case -2147205019:
        sub_100010A0(
          this: &Block,
          lpString: "Compression is not supported for this type of data. This error might be returned if you try to compress data t"
          "hat is not audio or video.");
        v21 = 8;
        sub_10001320(this: v11, a2: (OLECHAR ***)&Block);
        break;
      case -2147205017:
        sub_100010A0(this: &Block, lpString: " There is not enough memory to complete the operation.");
        v21 = 7;
        sub_10001320(this: v11, a2: (OLECHAR ***)&Block);
        break;
      case -2147205007:
        sub_100010A0(this: &Block, lpString: " A suitable compressor cannot be found.");
        v21 = 6;
        sub_10001320(this: v11, a2: (OLECHAR ***)&Block);
        break;
      default:
        return v10;
    }
    sub_10001260(this: (char **)&Block);
    return v10;
  }
  v12 = AVISaveOptionsFree(nStreams: 1, &plpOptions);
  if ( v12 != 0 )
  {
    sub_10001280(this: (char **)Block, lpString: "Error releasing memory");
    return v12;
  }
  else
  {
    v13 = AVIStreamSetFormat(
            pavi: (PAVISTREAM)*(this + 16),
            lPos: 0,
            lpFormat: this + 2,
            cbFormat: *(this + 2) + 4 * *(this + 10));
    if ( v13 != 0 )
    {
      sub_10001280(this: (char **)Block, lpString: "AVI Compressed Stream format setting failed.");
      return v13;
    }
    else
    {
      *(this + 13) = 0;
      return 0;
    }
  }
}

// 0x10001840 sub_10001840
void *__thiscall sub_10001840(BSTR **this)
{
  BSTR *v2; // esi
  const unsigned __int8 *v3; // esi
  void *result; // eax
  void *Block[4]; // [esp+8h] [ebp-10h] BYREF

  v2 = *this;
  if ( *this != nullptr )
  {
    if ( v2[1] == nullptr )
      v2[1] = (BSTR)sub_10003840(lpWideCharStr: *v2);
    v3 = (const unsigned __int8 *)v2[1];
  }
  else
  {
    v3 = nullptr;
  }
  result = _mbsstr(Str: v3, Substr: "avi");
  if ( result == nullptr )
  {
    sub_100010A0(this: Block, lpString: ".avi");
    Block[3] = nullptr;
    result = sub_10001320(this, a2: (OLECHAR ***)Block);
    if ( Block[0] != nullptr )
      return (void *)sub_10001210(Block: (char *)Block[0]);
  }
  return result;
}

// 0x100018d0 _DllMain@12
BOOL __stdcall DllMain(HINSTANCE hinstDLL, DWORD fdwReason, LPVOID lpvReserved)
{
  return true;
}

// 0x100018e0 _Java_emulator_media_AVIWriter_finishAVI@8
void __stdcall Java_emulator_media_AVIWriter_finishAVI(int a1, int a2)
{
  dword_10010FEC = 0;
  sub_10001020(this: (int)&unk_10010FF0);
  j_j__free(Block: lpBuffer);
}

// 0x10001910 _Java_emulator_media_AVIWriter_addFrameAVI@12
HRESULT __userpurge Java_emulator_media_AVIWriter_addFrameAVI@<eax>(
        int a1@<ebx>,
        int a2@<ebp>,
        int a3@<edi>,
        int a4@<esi>,
        int a5,
        int a6,
        int a7,
        int a8,
        int a9,
        int a10,
        int a11)
{
  HRESULT result; // eax
  int v12; // ebx
  _BYTE *v13; // esi
  int v14; // edi
  int v15; // ecx
  int v16; // edx
  int v17; // eax
  int v18; // [esp+24h] [ebp+8h]
  _BYTE *v19; // [esp+28h] [ebp+Ch]
  int v20; // [esp+30h] [ebp+14h]

  result = dword_10010FEC;
  if ( dword_10010FEC != 0 )
  {
    v12 = (*(int (__stdcall **)(int, int, int, int, int, int))(*(_DWORD *)a5 + 684))(
            a1: a5,
            a2: a7,
            a3,
            a4,
            a5: a2,
            a6: a1);
    v13 = (_BYTE *)(*(int (__stdcall **)(int, int, _DWORD))(*(_DWORD *)a5 + 748))(a1: a5, a2: a7, a3: 0);
    v14 = 4 * ((dword_10010FC8 * HIWORD(dword_10010FD0) + 31) / 32);
    v15 = 0;
    v19 = v13;
    if ( v12 > 0 )
    {
      v16 = v14 * (dword_10010FCC - 1);
      v17 = -4 * ((dword_10010FC8 * HIWORD(dword_10010FD0) + 31) / 32);
      v18 = v17;
      v20 = v12;
      while ( 1 )
      {
        if ( v15 >= v14 )
        {
          v16 += v17;
          v15 = 0;
        }
        *((_BYTE *)lpBuffer + v16 + v15 + 2) = v13[2];
        *(_WORD *)((char *)lpBuffer + v16 + v15) = __PAIR16__(BYTE1(*(_DWORD *)v13), *v13);
        v13 += 4;
        v15 += 3;
        if ( --v20 == 0 )
          break;
        v17 = v18;
      }
      v13 = v19;
    }
    (*(void (__cdecl **)(int, int, _BYTE *, _DWORD))(*(_DWORD *)a5 + 780))(a1: a5, a2: a11, a3: v13, a4: 0);
    result = dword_10010FEC;
    if ( dword_10010FEC != 0 )
      return sub_10001070(this: (int)&unk_10010FF0, lpBuffer: lpBuffer);
  }
  return result;
}

// 0x10001a10 sub_10001A10
// positive sp value has been detected, the output may be wrong!
char sub_10001A10()
{
  return 1;
}

// 0x10001a80 sub_10001A80
char __cdecl sub_10001A80(int a1, float a2)
{
  __m128 v2; // xmm2
  __m128 v3; // xmm1
  __m128 v4; // xmm0
  __m128 v5; // xmm1
  __m128 v6; // xmm4
  __m128 v7; // xmm2
  __m128 v8; // xmm3
  __m128 v9; // xmm2
  __m128 v10; // xmm4
  __m128 v11; // xmm4
  __m128 v12; // xmm6
  __m128 v13; // xmm4
  __m128 v14; // xmm5
  __m128 v15; // xmm4
  __m128 v16; // xmm4
  __m128 v17; // xmm6
  __m128 v18; // xmm4
  __m128 v19; // xmm4
  __m128 v20; // xmm4
  __m128 v21; // xmm3
  __m128 v22; // xmm5
  __m128 v23; // xmm4
  __m128 v24; // xmm4
  __m128 v25; // xmm6
  __m128 v26; // xmm4
  __m128 v27; // xmm4
  __m128 v28; // xmm4
  __m128 v29; // xmm4
  __m128 v30; // xmm7
  __m128 v31; // xmm4
  __m128 v32; // xmm3
  __m128 v33; // xmm4
  __m128 v34; // xmm7
  __m128 v35; // xmm3
  __m128 v36; // xmm0
  __m128 v37; // xmm1
  __m128 v38; // xmm3
  __m128 v39; // xmm0
  float v41; // xmm3_4
  __m128 v42; // xmm0
  __m128 v43; // xmm0
  __m128 v44; // xmm2
  __m128 v45; // xmm2
  __m128 v46; // xmm2
  __m128 v47; // xmm0
  __m128 v48; // [esp+14h] [ebp-C0h]
  __m128 v49; // [esp+14h] [ebp-C0h]
  __m128 v50; // [esp+24h] [ebp-B0h]
  __m128 v51; // [esp+24h] [ebp-B0h]
  __m128 v52; // [esp+34h] [ebp-A0h]
  __m128 v53; // [esp+34h] [ebp-A0h]
  __m128 v54; // [esp+44h] [ebp-90h]
  __m128 v55; // [esp+54h] [ebp-80h]
  __m128 v56; // [esp+64h] [ebp-70h]
  __m128 v57; // [esp+64h] [ebp-70h]
  __m128 v58; // [esp+74h] [ebp-60h]
  __m128 v59; // [esp+84h] [ebp-50h]
  __m128 v60; // [esp+94h] [ebp-40h]
  __m128 v61; // [esp+A4h] [ebp-30h]
  __m128 v62; // [esp+B4h] [ebp-20h]
  __m128 v63; // [esp+C4h] [ebp-10h]

  v2 = _mm_loadh_ps((const double *)(a1 + 16));
  v3 = _mm_loadh_ps((const double *)(a1 + 48));
  v4 = _mm_shuffle_ps(v2, v3, 136);
  v5 = _mm_shuffle_ps(v3, v2, 221);
  v6 = _mm_loadh_ps((const double *)(a1 + 24));
  v7 = _mm_loadh_ps((const double *)(a1 + 56));
  v8 = _mm_shuffle_ps(v6, v7, 136);
  v9 = _mm_shuffle_ps(v7, v6, 221);
  v10 = _mm_mul_ps(v8, v9);
  v11 = _mm_shuffle_ps(v10, v10, 177);
  v50 = _mm_mul_ps(v5, v11);
  v12 = _mm_mul_ps(v4, v11);
  v13 = _mm_shuffle_ps(v11, v11, 78);
  v14 = _mm_mul_ps(v5, v13);
  v59 = _mm_sub_ps(_mm_mul_ps(v4, v13), v12);
  v15 = _mm_mul_ps(v5, v8);
  v16 = _mm_shuffle_ps(v15, v15, 177);
  v56 = _mm_mul_ps(v4, v16);
  v17 = _mm_mul_ps(v9, v16);
  v18 = _mm_shuffle_ps(v16, v16, 78);
  v52 = _mm_mul_ps(v9, v18);
  v57 = _mm_sub_ps(_mm_mul_ps(v4, v18), v56);
  v19 = _mm_mul_ps(_mm_shuffle_ps(v5, v5, 78), v9);
  v20 = _mm_shuffle_ps(v19, v19, 177);
  v21 = _mm_shuffle_ps(v8, v8, 78);
  v48 = _mm_shuffle_ps(v20, v20, 78);
  v22 = _mm_sub_ps(
          _mm_add_ps(_mm_mul_ps(v21, v20), _mm_sub_ps(_mm_add_ps(v17, _mm_sub_ps(v14, v50)), v52)),
          _mm_mul_ps(v21, v48));
  v58 = _mm_sub_ps(_mm_mul_ps(v4, v48), _mm_mul_ps(v4, v20));
  v23 = _mm_mul_ps(v4, v5);
  v24 = _mm_shuffle_ps(v23, v23, 177);
  v61 = _mm_mul_ps(v21, v24);
  v25 = _mm_mul_ps(v9, v24);
  v26 = _mm_shuffle_ps(v24, v24, 78);
  v63 = _mm_mul_ps(v9, v26);
  v54 = _mm_mul_ps(v21, v26);
  v27 = _mm_mul_ps(v4, v9);
  v28 = _mm_shuffle_ps(v27, v27, 177);
  v55 = _mm_mul_ps(v21, v28);
  v62 = _mm_mul_ps(v5, v28);
  v29 = _mm_shuffle_ps(v28, v28, 78);
  v53 = _mm_mul_ps(v21, v29);
  v30 = _mm_mul_ps(v5, v29);
  v31 = _mm_mul_ps(v4, v21);
  v32 = _mm_shuffle_ps(v31, v31, 177);
  v60 = v30;
  v33 = _mm_mul_ps(v9, v32);
  v34 = _mm_mul_ps(v5, v32);
  v35 = _mm_shuffle_ps(v32, v32, 78);
  v36 = _mm_mul_ps(v4, v22);
  v51 = _mm_mul_ps(v9, v35);
  v37 = _mm_mul_ps(v5, v35);
  v38 = _mm_add_ps(_mm_shuffle_ps(v36, v36, 78), v36);
  v39 = _mm_shuffle_ps(v38, v38, 177);
  v39.m128_f32[0] = v39.m128_f32[0] + v38.m128_f32[0];
  if ( fabs(v39.m128_f32[0]) < a2 )
    return 0;
  v49 = v39;
  v49.m128_f32[0] = 1.0 / v39.m128_f32[0];
  v41 = v39.m128_f32[0] * (float)((float)(1.0 / v39.m128_f32[0]) * (float)(1.0 / v39.m128_f32[0]));
  v42 = v49;
  v42.m128_f32[0] = (float)(v42.m128_f32[0] + v42.m128_f32[0]) - v41;
  v43 = _mm_shuffle_ps(v42, v42, 0);
  v44 = _mm_mul_ps(v43, v22);
  _mm_storel_ps((double *)a1, v44);
  _mm_storeh_ps((double *)(a1 + 8), v44);
  v45 = _mm_mul_ps(
          v43,
          _mm_sub_ps(_mm_add_ps(v33, _mm_add_ps(v53, _mm_sub_ps(_mm_shuffle_ps(v59, v59, 78), v55))), v51));
  _mm_storel_ps((double *)(a1 + 16), v45);
  _mm_storeh_ps((double *)(a1 + 24), v45);
  v46 = _mm_mul_ps(
          v43,
          _mm_sub_ps(_mm_add_ps(v62, _mm_sub_ps(v63, _mm_add_ps(v25, _mm_shuffle_ps(v58, v58, 78)))), v60));
  _mm_storel_ps((double *)(a1 + 32), v46);
  _mm_storeh_ps((double *)(a1 + 40), v46);
  v47 = _mm_mul_ps(
          v43,
          _mm_add_ps(v37, _mm_sub_ps(_mm_sub_ps(_mm_sub_ps(v61, _mm_shuffle_ps(v57, v57, 78)), v54), v34)));
  _mm_storel_ps((double *)(a1 + 48), v47);
  _mm_storeh_ps((double *)(a1 + 56), v47);
  return 1;
}

// 0x10001db0 sub_10001DB0
char __cdecl sub_10001DB0(float *a1, float a2)
{
  double v2; // st7
  double v3; // st6
  double v4; // st5
  double v5; // st4
  double v6; // st3
  long double v7; // st7
  long double v9; // st7
  float *v10; // eax
  int v11; // ecx
  float v12; // [esp+0h] [ebp-70h]
  float v13; // [esp+0h] [ebp-70h]
  float v14; // [esp+4h] [ebp-6Ch]
  float v15; // [esp+4h] [ebp-6Ch]
  float v16; // [esp+8h] [ebp-68h]
  float v17; // [esp+8h] [ebp-68h]
  float v18; // [esp+Ch] [ebp-64h]
  float v19; // [esp+Ch] [ebp-64h]
  float v20; // [esp+10h] [ebp-60h]
  float v21; // [esp+10h] [ebp-60h]
  float v22; // [esp+14h] [ebp-5Ch]
  float v23; // [esp+14h] [ebp-5Ch]
  float v24; // [esp+18h] [ebp-58h]
  float v25; // [esp+18h] [ebp-58h]
  float v26; // [esp+1Ch] [ebp-54h]
  float v27; // [esp+1Ch] [ebp-54h]
  float v28; // [esp+20h] [ebp-50h]
  float v29; // [esp+20h] [ebp-50h]
  float v30; // [esp+24h] [ebp-4Ch]
  float v31; // [esp+24h] [ebp-4Ch]
  float v32; // [esp+28h] [ebp-48h]
  float v33; // [esp+28h] [ebp-48h]
  float v34; // [esp+2Ch] [ebp-44h]
  float v35; // [esp+2Ch] [ebp-44h]
  float v36; // [esp+34h] [ebp-3Ch]
  float v37; // [esp+38h] [ebp-38h]
  float v38; // [esp+3Ch] [ebp-34h]
  float v39; // [esp+48h] [ebp-28h]
  float v40; // [esp+4Ch] [ebp-24h]
  float v41; // [esp+54h] [ebp-1Ch]
  float v42; // [esp+58h] [ebp-18h]
  float v43; // [esp+5Ch] [ebp-14h]
  float v44; // [esp+64h] [ebp-Ch]
  float v45; // [esp+68h] [ebp-8h]
  float v46; // [esp+6Ch] [ebp-4h]

  v2 = *a1;
  v36 = a1[4];
  v3 = a1[1];
  v4 = a1[2];
  v41 = a1[6];
  v5 = a1[3];
  v6 = a1[5];
  v44 = a1[7];
  v37 = a1[8];
  v39 = a1[9];
  v42 = a1[10];
  v45 = a1[11];
  v38 = a1[12];
  v40 = a1[13];
  v43 = a1[14];
  v46 = a1[15];
  v12 = v46 * v42;
  v14 = v45 * v43;
  v16 = v41 * v46;
  v18 = v44 * v43;
  v20 = v41 * v45;
  v22 = v44 * v42;
  v24 = v4 * v46;
  v26 = v5 * v43;
  v28 = v4 * v45;
  v30 = v5 * v42;
  v32 = v4 * v44;
  v34 = v5 * v41;
  *a1 = (double)v40 * v20 + (double)v39 * v18 + v6 * v12 - ((double)v40 * v22 + (double)v39 * v16 + v6 * v14);
  a1[1] = (double)v40 * v30 + (double)v39 * v24 + v3 * v14 - ((double)v40 * v28 + (double)v39 * v26 + v3 * v12);
  a1[2] = (double)v40 * v32 + v6 * v26 + v3 * v16 - ((double)v40 * v34 + v6 * v24 + v3 * v18);
  a1[3] = (double)v39 * v34 + v6 * v28 + v3 * v22 - ((double)v39 * v32 + v6 * v30 + v3 * v20);
  a1[4] = (double)v38 * v22
        + (double)v37 * v16
        + (double)v36 * v14
        - ((double)v38 * v20
         + (double)v37 * v18
         + (double)v36 * v12);
  a1[5] = (double)v38 * v28 + v2 * v12 + (double)v37 * v26 - ((double)v38 * v30 + v2 * v14 + (double)v37 * v24);
  a1[6] = (double)v38 * v34 + v2 * v18 + (double)v36 * v24 - ((double)v38 * v32 + v2 * v16 + (double)v36 * v26);
  a1[7] = v2 * v20 + (double)v37 * v32 + (double)v36 * v30 - (v2 * v22 + (double)v37 * v34 + (double)v36 * v28);
  v13 = v37 * v40;
  v15 = v38 * v39;
  v17 = v36 * v40;
  v19 = v38 * v6;
  v21 = v36 * v39;
  v23 = v37 * v6;
  v25 = v2 * v40;
  v27 = v38 * v3;
  v29 = v2 * v39;
  v31 = v37 * v3;
  v33 = v2 * v6;
  v35 = v36 * v3;
  a1[8] = (double)v19 * v45
        + (double)v44 * v13
        + (double)v21 * v46
        - ((double)v44 * v15
         + (double)v17 * v45
         + (double)v23 * v46);
  a1[9] = v15 * v5 + (double)v25 * v45 + (double)v31 * v46 - ((double)v27 * v45 + v5 * v13 + (double)v29 * v46);
  a1[10] = (double)v27 * v44 + v5 * v17 + (double)v33 * v46 - (v5 * v19 + (double)v25 * v44 + (double)v35 * v46);
  a1[11] = v23 * v5 + (double)v29 * v44 + (double)v35 * v45 - (v5 * v21 + (double)v31 * v44 + (double)v33 * v45);
  a1[12] = (double)v23 * v43
         + (double)v41 * v15
         + (double)v17 * v42
         - ((double)v21 * v43
          + (double)v41 * v13
          + (double)v19 * v42);
  a1[13] = (double)v29 * v43 + v4 * v13 + (double)v27 * v42 - ((double)v31 * v43 + v4 * v15 + (double)v25 * v42);
  a1[14] = v19 * v4 + (double)v25 * v41 + (double)v35 * v43 - ((double)v27 * v41 + v4 * v17 + (double)v33 * v43);
  a1[15] = v21 * v4 + (double)v31 * v41 + (double)v33 * v42 - (v4 * v23 + (double)v29 * v41 + (double)v35 * v42);
  v7 = (double)v37 * a1[2] + v2 * *a1 + (double)v38 * a1[3] + (double)v36 * a1[1];
  if ( fabs(v7) < a2 )
    return 0;
  v9 = 1.0 / v7;
  v10 = a1 + 2;
  v11 = 2;
  do
  {
    v10 += 8;
    --v11;
    *(v10 - 10) = v9 * *(v10 - 10);
    *(v10 - 9) = v9 * *(v10 - 9);
    *(v10 - 8) = v9 * *(v10 - 8);
    *(v10 - 7) = v9 * *(v10 - 7);
    *(v10 - 6) = v9 * *(v10 - 6);
    *(v10 - 5) = v9 * *(v10 - 5);
    *(v10 - 4) = v9 * *(v10 - 4);
    *(v10 - 3) = v9 * *(v10 - 3);
  }
  while ( v11 != 0 );
  return 1;
}

// 0x10002340 _Java_emulator_graphics3D_G3DUtils_intelSSE_1Invert4x4@16
BOOL __stdcall Java_emulator_graphics3D_G3DUtils_intelSSE_1Invert4x4(int a1, int a2, int a3, float a4)
{
  int v4; // edi
  char v5; // al
  char v6; // bl

  v4 = (*(int (__stdcall **)(int, int, _DWORD))(*(_DWORD *)a1 + 756))(a1, a2: a3, a3: 0);
  if ( (unsigned __int8)sub_10001A10() != 0 )
    v5 = sub_10001A80(a1: v4, a2: a4);
  else
    v5 = sub_10001DB0(a1: v4, a2: a4);
  v6 = v5;
  (*(void (__stdcall **)(int, int, int, _DWORD))(*(_DWORD *)a1 + 788))(a1, a2: a3, a3: v4, a4: 0);
  return v6 != 0;
}

// 0x100023a0 sub_100023A0
int __thiscall sub_100023A0(_DWORD *this, int a2)
{
  bool v2; // cf
  int result; // eax

  v2 = *(this + 6) < 0x10u;
  result = a2;
  *(this + 5) = a2;
  if ( v2 )
    *((_BYTE *)this + a2 + 4) = 0;
  else
    *(_BYTE *)(*(this + 1) + a2) = 0;
  return result;
}

// 0x100023c0 sub_100023C0
void __thiscall sub_100023C0(_DWORD *this, char a2, unsigned int a3)
{
  void *v4; // eax

  if ( a2 != 0 && *(this + 6) >= 0x10u )
  {
    v4 = (void *)*(this + 1);
    if ( a3 != 0 )
      qmemcpy(this + 1, v4, a3);
    j__free(Block: v4);
  }
  *(this + 5) = a3;
  *(this + 6) = 15;
  *((_BYTE *)this + a3 + 4) = 0;
}

// 0x10002420 sub_10002420
_DWORD *__thiscall sub_10002420(_DWORD *this, unsigned int a2, unsigned int a3)
{
  unsigned int v4; // edi
  unsigned int v5; // eax
  unsigned int v6; // ecx
  _DWORD *v7; // ebx
  _DWORD *v8; // edx
  _DWORD *v9; // ecx
  unsigned int v10; // ecx
  unsigned int v11; // eax

  if ( *(this + 5) < a2 )
    std::_String_base::_Xran((std::_String_base *)this);
  v4 = a3;
  v5 = *(this + 5) - a2;
  if ( v5 < a3 )
    v4 = *(this + 5) - a2;
  if ( v4 != 0 )
  {
    v6 = *(this + 6);
    v7 = this + 1;
    if ( v6 < 0x10 )
      v8 = this + 1;
    else
      v8 = (_DWORD *)*v7;
    if ( v6 < 0x10 )
      v9 = this + 1;
    else
      v9 = (_DWORD *)*v7;
    memcpy(a1: (char *)v9 + a2, Src: (char *)v8 + a2 + v4, Size: v5 - v4);
    v10 = *(this + 6);
    v11 = *(this + 5) - v4;
    *(this + 5) = v11;
    if ( v10 >= 0x10 )
      v7 = (_DWORD *)*v7;
    *((_BYTE *)v7 + v11) = 0;
  }
  return this;
}

// 0x100024a0 sub_100024A0
_BYTE *__thiscall sub_100024A0(unsigned int *this, unsigned int a2, unsigned int a3)
{
  unsigned int v3; // ebx
  unsigned int *v4; // esi
  unsigned int v5; // edi
  unsigned int v6; // ecx
  void *v7; // edx
  unsigned int v8; // ecx
  const void *v9; // esi
  _BYTE *result; // eax
  int v11; // [esp+0h] [ebp-24h] BYREF
  unsigned int *v12; // [esp+10h] [ebp-14h]
  int *v13; // [esp+14h] [ebp-10h]
  int v14; // [esp+20h] [ebp-4h]
  void *v15; // [esp+2Ch] [ebp+8h]

  v3 = a2 | 0xF;
  v4 = this;
  v13 = &v11;
  v12 = this;
  if ( (a2 | 0xF) == 0xFFFFFFFF )
  {
    v3 = a2;
  }
  else
  {
    v5 = *(this + 6);
    v6 = v5 >> 1;
    if ( v3 / 3 < v5 >> 1 && v5 <= -2 - v6 )
      v3 = v6 + v5;
  }
  v14 = 0;
  v7 = operator new(a1: v3 + 1);
  v15 = v7;
  v8 = a3;
  if ( a3 != 0 )
  {
    if ( v4[6] < 0x10 )
      v9 = v4 + 1;
    else
      v9 = (const void *)v4[1];
    qmemcpy(v7, v9, a3);
    v4 = v12;
    v8 = a3;
  }
  if ( v4[6] >= 0x10 )
  {
    j__free(Block: (void *)v4[1]);
    v7 = v15;
    v8 = a3;
  }
  result = v4 + 1;
  *((_BYTE *)v4 + 4) = 0;
  v4[1] = (unsigned int)v7;
  v4[6] = v3;
  v4[5] = v8;
  if ( v3 >= 0x10 )
    result = v7;
  result[v8] = 0;
  return result;
}

// 0x10002610 sub_10002610
std::_String_base *__thiscall sub_10002610(std::_String_base *this, _DWORD *a2, unsigned int a3, unsigned int a4)
{
  unsigned int v5; // esi
  unsigned int v6; // ebp
  unsigned int v7; // eax
  bool v8; // zf
  _DWORD *v9; // edi
  char *v11; // edx
  char *v12; // eax
  bool v13; // cf

  if ( a2[5] < a3 )
    std::_String_base::_Xran(this);
  v5 = a4;
  if ( a2[5] - a3 < a4 )
    v5 = a2[5] - a3;
  if ( -1 - *((_DWORD *)this + 5) <= v5 )
    std::_String_base::_Xlen(this);
  if ( v5 == 0 )
    return this;
  v6 = v5 + *((_DWORD *)this + 5);
  if ( v6 == -1 )
    std::_String_base::_Xlen(this);
  v7 = *((_DWORD *)this + 6);
  if ( v7 < v6 )
  {
    sub_100024A0((unsigned int *)this, a2: v6, a3: *((_DWORD *)this + 5));
    v8 = v6 == 0;
    goto LABEL_12;
  }
  v8 = v6 == 0;
  if ( v6 != 0 )
  {
LABEL_12:
    if ( !v8 )
    {
      if ( a2[6] < 0x10u )
        v9 = a2 + 1;
      else
        v9 = (_DWORD *)a2[1];
      v11 = (char *)this + 4;
      if ( *((_DWORD *)this + 6) < 0x10u )
        v12 = (char *)this + 4;
      else
        v12 = *(char **)v11;
      qmemcpy(&v12[*((_DWORD *)this + 5)], (char *)v9 + a3, v5);
      v13 = *((_DWORD *)this + 6) < 0x10u;
      *((_DWORD *)this + 5) = v6;
      if ( !v13 )
        v11 = *(char **)v11;
      v11[v6] = 0;
    }
    return this;
  }
  *((_DWORD *)this + 5) = 0;
  if ( v7 < 0x10 )
    *((_BYTE *)this + 4) = 0;
  else
    **((_BYTE **)this + 1) = 0;
  return this;
}

// 0x10002700 sub_10002700
std::_String_base *__thiscall sub_10002700(
        std::_String_base *this,
        std::_String_base *a2,
        unsigned int a3,
        unsigned int a4)
{
  unsigned int v5; // ebp
  unsigned int v7; // eax
  bool v8; // zf
  _DWORD *v9; // edx
  char **v10; // eax
  char **v11; // edi
  bool v12; // cf

  if ( *((_DWORD *)a2 + 5) < a3 )
    std::_String_base::_Xran(this);
  v5 = *((_DWORD *)a2 + 5) - a3;
  if ( a4 < v5 )
    v5 = a4;
  if ( this == a2 )
  {
    sub_10002420(this, a2: a3 + v5, a3: 0xFFFFFFFF);
    sub_10002420(this, a2: 0, a3);
    return this;
  }
  if ( v5 == -1 )
    std::_String_base::_Xlen(this);
  v7 = *((_DWORD *)this + 6);
  if ( v7 >= v5 )
  {
    v8 = v5 == 0;
    if ( v5 == 0 )
    {
      *((_DWORD *)this + 5) = 0;
      if ( v7 < 0x10 )
        *((_BYTE *)this + 4) = 0;
      else
        **((_BYTE **)this + 1) = 0;
      return this;
    }
  }
  else
  {
    sub_100024A0((unsigned int *)this, a2: v5, a3: *((_DWORD *)this + 5));
    v8 = v5 == 0;
  }
  if ( !v8 )
  {
    if ( *((_DWORD *)a2 + 6) < 0x10u )
      v9 = (_DWORD *)((char *)a2 + 4);
    else
      v9 = *((_DWORD **)a2 + 1);
    v10 = (char **)((char *)this + 4);
    if ( *((_DWORD *)this + 6) < 0x10u )
      v11 = (char **)((char *)this + 4);
    else
      v11 = (char **)*v10;
    qmemcpy(v11, (char *)v9 + a3, v5);
    v12 = *((_DWORD *)this + 6) < 0x10u;
    *((_DWORD *)this + 5) = v5;
    if ( !v12 )
      v10 = (char **)*v10;
    *((_BYTE *)v10 + v5) = 0;
  }
  return this;
}

// 0x100027f0 sub_100027F0
std::_String_base *__fastcall sub_100027F0(std::_String_base *this, int a2, char *a3, unsigned int a4)
{
  unsigned int v5; // edx
  char *v6; // eax
  char *v7; // eax
  std::_String_base *v8; // ecx
  unsigned int v10; // ebp
  unsigned int v11; // eax
  bool v12; // zf
  char *v13; // eax
  bool v14; // cf

  v5 = *((_DWORD *)this + 6);
  if ( v5 < 0x10 )
    v6 = (char *)this + 4;
  else
    v6 = *((char **)this + 1);
  if ( a3 >= v6 )
  {
    v7 = (char *)this + 4;
    v8 = v5 < 0x10 ? (std::_String_base *)((char *)this + 4) : *(std::_String_base **)v7;
    if ( (char *)v8 + *((_DWORD *)this + 5) > a3 )
    {
      if ( v5 >= 0x10 )
        v7 = *(char **)v7;
      return sub_10002610(this, a2: this, a3: a3 - v7, a4);
    }
  }
  if ( -1 - *((_DWORD *)this + 5) <= a4 )
    std::_String_base::_Xlen(this);
  if ( a4 == 0 )
    return this;
  v10 = a4 + *((_DWORD *)this + 5);
  if ( v10 == -1 )
    std::_String_base::_Xlen(this);
  v11 = *((_DWORD *)this + 6);
  if ( v11 < v10 )
  {
    sub_100024A0((unsigned int *)this, a2: v10, a3: *((_DWORD *)this + 5));
    v12 = v10 == 0;
    goto LABEL_19;
  }
  v12 = v10 == 0;
  if ( v10 != 0 )
  {
LABEL_19:
    if ( !v12 )
    {
      if ( *((_DWORD *)this + 6) < 0x10u )
        v13 = (char *)this + 4;
      else
        v13 = *((char **)this + 1);
      qmemcpy(&v13[*((_DWORD *)this + 5)], a3, a4);
      v14 = *((_DWORD *)this + 6) < 0x10u;
      *((_DWORD *)this + 5) = v10;
      if ( !v14 )
      {
        *(_BYTE *)(*((_DWORD *)this + 1) + v10) = 0;
        return this;
      }
      *((_BYTE *)this + v10 + 4) = 0;
    }
    return this;
  }
  *((_DWORD *)this + 5) = 0;
  if ( v11 < 0x10 )
    *((_BYTE *)this + 4) = 0;
  else
    **((_BYTE **)this + 1) = 0;
  return this;
}

// 0x10002900 sub_10002900
std::_String_base *__fastcall sub_10002900(std::_String_base *this, int a2, char *a3, unsigned int a4)
{
  unsigned int v5; // edx
  char *v6; // eax
  char *v7; // eax
  std::_String_base *v8; // ecx
  unsigned int v10; // eax
  bool v11; // zf
  char *v12; // edi
  bool v13; // cf

  v5 = *((_DWORD *)this + 6);
  if ( v5 < 0x10 )
    v6 = (char *)this + 4;
  else
    v6 = *((char **)this + 1);
  if ( a3 >= v6 )
  {
    v7 = (char *)this + 4;
    v8 = v5 < 0x10 ? (std::_String_base *)((char *)this + 4) : *(std::_String_base **)v7;
    if ( (char *)v8 + *((_DWORD *)this + 5) > a3 )
    {
      if ( v5 >= 0x10 )
        v7 = *(char **)v7;
      return sub_10002700(this, a2: this, a3: a3 - v7, a4);
    }
  }
  if ( a4 == -1 )
    std::_String_base::_Xlen(this);
  v10 = *((_DWORD *)this + 6);
  if ( v10 >= a4 )
  {
    v11 = a4 == 0;
    if ( a4 == 0 )
    {
      *((_DWORD *)this + 5) = 0;
      if ( v10 < 0x10 )
        *((_BYTE *)this + 4) = 0;
      else
        **((_BYTE **)this + 1) = 0;
      return this;
    }
  }
  else
  {
    sub_100024A0((unsigned int *)this, a2: a4, a3: *((_DWORD *)this + 5));
    v11 = a4 == 0;
  }
  if ( !v11 )
  {
    if ( *((_DWORD *)this + 6) < 0x10u )
      v12 = (char *)this + 4;
    else
      v12 = *((char **)this + 1);
    qmemcpy(v12, a3, a4);
    v13 = *((_DWORD *)this + 6) < 0x10u;
    *((_DWORD *)this + 5) = a4;
    if ( !v13 )
    {
      *(_BYTE *)(*((_DWORD *)this + 1) + a4) = 0;
      return this;
    }
    *((_BYTE *)this + a4 + 4) = 0;
  }
  return this;
}

// 0x100029f0 _Java_emulator_media_AVIWriter_startAVI@24
char __stdcall Java_emulator_media_AVIWriter_startAVI(int a1, int a2, int a3, int a4, int a5, int a6)
{
  const CHAR *v6; // eax

  dword_10010FF4 = a4;
  v6 = (const CHAR *)(*(int (__stdcall **)(int, int, _DWORD))(*(_DWORD *)a1 + 676))(a1, a2: a3, a3: 0);
  sub_10001280(lpString: v6);
  sub_10001840(a1: &unk_10010FF0);
  dword_10010FDC = 0;
  dword_10010FE0 = 0;
  dword_10010FE4 = 0;
  dword_10010FE8 = 0;
  dword_10010FC8 = a5;
  dword_10010FCC = a6;
  dword_10010FC4 = 40;
  dword_10010FD0 = 1572865;
  dword_10010FD8 = 4 * a6 * ((24 * a5 + 31) / 32);
  dword_10010FD4 = 0;
  sub_10001000(a1: &dword_10010FC4);
  lpBuffer = operator new(a1: dword_10010FD8);
  if ( sub_10001440(a1: &unk_10010FF0) != 0 )
  {
    sub_10001020(a1: &unk_10010FF0);
    j_j__free(Block: lpBuffer);
    return 0;
  }
  else
  {
    dword_10010FEC = 1;
    return 1;
  }
}

// 0x10002b10 sub_10002B10
int __thiscall sub_10002B10(int this, char *a2)
{
  *(_DWORD *)(this + 24) = 15;
  *(_DWORD *)(this + 20) = 0;
  *(_BYTE *)(this + 4) = 0;
  sub_10002900((std::_String_base *)this, (int)a2, a3: a2, a4: strlen(a2));
  return this;
}

// 0x10002b50 _Java_emulator_Emulator_regRightMenu@12
void __stdcall Java_emulator_Emulator_regRightMenu(DWORD dwDisposition, int a2, int a3)
{
  __int64 v3; // rax
  char *v4; // esi
  const CHAR *v5; // eax
  const CHAR *v6; // eax
  HKEY phkResult; // [esp+Ch] [ebp-40h] BYREF
  _BYTE v8[4]; // [esp+10h] [ebp-3Ch] BYREF
  void *Block; // [esp+14h] [ebp-38h]
  DWORD cbData; // [esp+24h] [ebp-28h]
  unsigned int v11; // [esp+28h] [ebp-24h]
  _BYTE v12[4]; // [esp+2Ch] [ebp-20h] BYREF
  LPCSTR lpSubKey[5]; // [esp+30h] [ebp-1Ch] BYREF
  unsigned int v14; // [esp+44h] [ebp-8h]

  v3 = ((__int64 (__stdcall *)(DWORD, int, _DWORD))*(_DWORD *)(*(_DWORD *)dwDisposition + 676))(
         a1: dwDisposition,
         a2: a3,
         a3: 0);
  v4 = (char *)v3;
  v14 = 15;
  lpSubKey[4] = nullptr;
  LOBYTE(lpSubKey[0]) = 0;
  sub_10002900(
    this: (std::_String_base *)v12,
    a2: SHIDWORD(v3),
    a3: "*\\shell\\Open with KEmulator\\command",
    a4: 0x23u);
  v5 = lpSubKey[0];
  if ( v14 < 0x10 )
    v5 = (const CHAR *)lpSubKey;
  if ( RegOpenKeyExA(hKey: HKEY_CLASSES_ROOT, lpSubKey: v5, ulOptions: 0, samDesired: 0x20006u, &phkResult) == 0 )
    goto LABEL_7;
  v6 = lpSubKey[0];
  if ( v14 < 0x10 )
    v6 = (const CHAR *)lpSubKey;
  if ( RegCreateKeyExA(
         hKey: HKEY_CLASSES_ROOT,
         lpSubKey: v6,
         Reserved: 0,
         lpClass: (LPSTR)ValueName,
         dwOptions: 0,
         samDesired: 0x2001Fu,
         lpSecurityAttributes: nullptr,
         &phkResult,
         lpdwDisposition: &dwDisposition) == 0 )
  {
LABEL_7:
    v11 = 15;
    cbData = 0;
    LOBYTE(Block) = 0;
    sub_10002900(this: (std::_String_base *)v8, a2: (int)(v4 + 1), a3: v4, a4: strlen(v4));
    RegSetValueExA(hKey: phkResult, lpValueName: ValueName, Reserved: 0, dwType: 1u, lpData: (const BYTE *)v4, cbData);
    if ( v11 >= 0x10 )
      j__free(Block);
    RegCloseKey(hKey: phkResult);
  }
  if ( v14 >= 0x10 )
    j__free(Block: (void *)lpSubKey[0]);
}

// 0x10002c90 _Java_emulator_Emulator_unregRightMenu@8
void __fastcall Java_emulator_Emulator_unregRightMenu(int a1, int a2, int a3, int a4)
{
  const CHAR *v4; // eax
  const CHAR *v5; // eax
  int v6; // edx
  const CHAR *v7; // eax
  const CHAR *v8; // eax
  HKEY phkResult; // [esp+0h] [ebp-28h] BYREF
  DWORD dwDisposition; // [esp+4h] [ebp-24h] BYREF
  _BYTE v11[4]; // [esp+8h] [ebp-20h] BYREF
  LPCSTR lpSubKey[5]; // [esp+Ch] [ebp-1Ch] BYREF
  unsigned int v13; // [esp+20h] [ebp-8h]

  v13 = 15;
  lpSubKey[4] = nullptr;
  LOBYTE(lpSubKey[0]) = 0;
  sub_10002900(this: (std::_String_base *)v11, a2, a3: "*\\shell\\Open with KEmulator", a4: 0x1Bu);
  v4 = lpSubKey[0];
  if ( v13 < 0x10 )
    v4 = (const CHAR *)lpSubKey;
  if ( RegOpenKeyExA(hKey: HKEY_CLASSES_ROOT, lpSubKey: v4, ulOptions: 0, samDesired: 0x20006u, &phkResult) == 0 )
    goto LABEL_7;
  v5 = lpSubKey[0];
  if ( v13 < 0x10 )
    v5 = (const CHAR *)lpSubKey;
  if ( RegCreateKeyExA(
         hKey: HKEY_CLASSES_ROOT,
         lpSubKey: v5,
         Reserved: 0,
         lpClass: (LPSTR)ValueName,
         dwOptions: 0,
         samDesired: 0x2001Fu,
         lpSecurityAttributes: nullptr,
         &phkResult,
         lpdwDisposition: &dwDisposition) == 0 )
  {
LABEL_7:
    RegDeleteKeyA(hKey: phkResult, lpSubKey: "command");
    RegCloseKey(hKey: phkResult);
  }
  sub_10002900(this: (std::_String_base *)v11, a2: v6, a3: "*\\shell", a4: 7u);
  v7 = lpSubKey[0];
  if ( v13 < 0x10 )
    v7 = (const CHAR *)lpSubKey;
  if ( RegOpenKeyExA(hKey: HKEY_CLASSES_ROOT, lpSubKey: v7, ulOptions: 0, samDesired: 0x20006u, &phkResult) == 0 )
    goto LABEL_14;
  v8 = lpSubKey[0];
  if ( v13 < 0x10 )
    v8 = (const CHAR *)lpSubKey;
  if ( RegCreateKeyExA(
         hKey: HKEY_CLASSES_ROOT,
         lpSubKey: v8,
         Reserved: 0,
         lpClass: (LPSTR)ValueName,
         dwOptions: 0,
         samDesired: 0x2001Fu,
         lpSecurityAttributes: nullptr,
         &phkResult,
         lpdwDisposition: &dwDisposition) == 0 )
  {
LABEL_14:
    RegDeleteKeyA(hKey: phkResult, lpSubKey: "Open with KEmulator");
    RegCloseKey(hKey: phkResult);
  }
  if ( v13 >= 0x10 )
    j__free(Block: (void *)lpSubKey[0]);
}

// 0x10002e00 _Java_emulator_Emulator_regAssociateJar@20
void __stdcall Java_emulator_Emulator_regAssociateJar(int *a1, int a2, int a3, int a4, int a5)
{
  int v5; // eax
  char *v6; // ebp
  int v7; // eax
  int v8; // ecx
  char *v9; // edi
  LSTATUS v10; // eax
  int v11; // edx
  const CHAR *v12; // eax
  const CHAR *v13; // eax
  int v14; // edx
  const CHAR *v15; // eax
  int v16; // edx
  const CHAR *v17; // eax
  int v18; // edx
  const CHAR *v19; // eax
  const CHAR *v20; // eax
  BYTE *v21; // ebp
  HKEY phkResult; // [esp+24h] [ebp-154h] BYREF
  _BYTE v23[4]; // [esp+28h] [ebp-150h] BYREF
  void *Block; // [esp+2Ch] [ebp-14Ch]
  DWORD v25; // [esp+3Ch] [ebp-13Ch]
  unsigned int v26; // [esp+40h] [ebp-138h]
  DWORD dwDisposition; // [esp+44h] [ebp-134h] BYREF
  char *v28; // [esp+48h] [ebp-130h]
  DWORD Type; // [esp+4Ch] [ebp-12Ch] BYREF
  DWORD cbData; // [esp+50h] [ebp-128h] BYREF
  BYTE *lpData; // [esp+54h] [ebp-124h]
  _BYTE v32[4]; // [esp+58h] [ebp-120h] BYREF
  LPCSTR lpSubKey[5]; // [esp+5Ch] [ebp-11Ch] BYREF
  unsigned int v34; // [esp+70h] [ebp-108h]
  BYTE Data[256]; // [esp+74h] [ebp-104h] BYREF

  v5 = *a1;
  Type = 1;
  cbData = 256;
  v6 = (char *)(*(int (__stdcall **)(int *, int, _DWORD))(v5 + 676))(a1, a2: a3, a3: 0);
  v7 = (*(int (__stdcall **)(int *, int, _DWORD))(*a1 + 676))(a1, a2: a4, a3: 0);
  v8 = *a1;
  v9 = (char *)v7;
  v28 = (char *)v7;
  lpData = (BYTE *)(*(int (__stdcall **)(int *, int, _DWORD))(v8 + 676))(a1, a2: a5, a3: 0);
  v34 = 15;
  lpSubKey[4] = nullptr;
  LOBYTE(lpSubKey[0]) = 0;
  if ( RegOpenKeyExA(hKey: HKEY_CLASSES_ROOT, lpSubKey: ".jar", ulOptions: 0, samDesired: 0x2001Fu, &phkResult) == 0
    || RegCreateKeyExA(
         hKey: HKEY_CLASSES_ROOT,
         lpSubKey: ".jar",
         Reserved: 0,
         lpClass: (LPSTR)ValueName,
         dwOptions: 0,
         samDesired: 0x2001Fu,
         lpSecurityAttributes: nullptr,
         &phkResult,
         lpdwDisposition: &dwDisposition) == 0 )
  {
    v10 = RegQueryValueExA(
            hKey: phkResult,
            lpValueName: ValueName,
            lpReserved: nullptr,
            lpType: &Type,
            lpData: Data,
            lpcbData: &cbData);
    LOBYTE(Block) = 0;
    v25 = 0;
    v26 = 15;
    if ( v10 != 0 )
    {
      memset(Data, 0, sizeof(Data));
      sub_10002900(this: (std::_String_base *)v23, a2: (int)&Data[1], a3: (char *)Data, a4: strlen((const char *)Data));
      RegSetValueExA(hKey: phkResult, lpValueName: "Backup", Reserved: 0, dwType: 1u, lpData: Data, cbData: v25);
      if ( v26 >= 0x10 )
        j__free(Block);
      v9 = v28;
    }
    else
    {
      sub_10002900(this: (std::_String_base *)v23, a2: (int)&Data[1], a3: (char *)Data, a4: strlen((const char *)Data));
      RegSetValueExA(hKey: phkResult, lpValueName: "Backup", Reserved: 0, dwType: 1u, lpData: Data, cbData: v25);
      if ( v26 >= 0x10 )
        j__free(Block);
    }
    v26 = 15;
    v25 = 0;
    LOBYTE(Block) = 0;
    sub_10002900(this: (std::_String_base *)v23, a2: (int)(v6 + 1), a3: v6, a4: strlen(v6));
    RegSetValueExA(
      hKey: phkResult,
      lpValueName: ValueName,
      Reserved: 0,
      dwType: 1u,
      lpData: (const BYTE *)v6,
      cbData: v25);
    if ( v26 >= 0x10 )
      j__free(Block);
    RegCloseKey(hKey: phkResult);
  }
  if ( RegOpenKeyExA(hKey: HKEY_CLASSES_ROOT, lpSubKey: v6, ulOptions: 0, samDesired: 0x20006u, &phkResult) == 0
    || RegCreateKeyExA(
         hKey: HKEY_CLASSES_ROOT,
         lpSubKey: v6,
         Reserved: 0,
         lpClass: (LPSTR)ValueName,
         dwOptions: 0,
         samDesired: 0x2001Fu,
         lpSecurityAttributes: nullptr,
         &phkResult,
         lpdwDisposition: &dwDisposition) == 0 )
  {
    v26 = 15;
    v25 = 0;
    LOBYTE(Block) = 0;
    sub_10002900(this: (std::_String_base *)v23, a2: (int)(v6 + 1), a3: v6, a4: strlen(v6));
    RegSetValueExA(
      hKey: phkResult,
      lpValueName: ValueName,
      Reserved: 0,
      dwType: 1u,
      lpData: (const BYTE *)v6,
      cbData: v25);
    if ( v26 >= 0x10 )
      j__free(Block);
    RegCloseKey(hKey: phkResult);
  }
  sub_10002900(this: (std::_String_base *)v32, a2: (int)(v6 + 1), a3: v6, a4: strlen(v6));
  sub_100027F0(this: (std::_String_base *)v32, a2: v11, a3: "\\DefaultIcon", a4: 0xCu);
  v12 = lpSubKey[0];
  if ( v34 < 0x10 )
    v12 = (const CHAR *)lpSubKey;
  if ( RegOpenKeyExA(hKey: HKEY_CLASSES_ROOT, lpSubKey: v12, ulOptions: 0, samDesired: 0x20006u, &phkResult) == 0 )
    goto LABEL_21;
  v13 = lpSubKey[0];
  if ( v34 < 0x10 )
    v13 = (const CHAR *)lpSubKey;
  if ( RegCreateKeyExA(
         hKey: HKEY_CLASSES_ROOT,
         lpSubKey: v13,
         Reserved: 0,
         lpClass: (LPSTR)ValueName,
         dwOptions: 0,
         samDesired: 0x2001Fu,
         lpSecurityAttributes: nullptr,
         &phkResult,
         lpdwDisposition: &dwDisposition) == 0 )
  {
LABEL_21:
    v26 = 15;
    v25 = 0;
    LOBYTE(Block) = 0;
    sub_10002900(this: (std::_String_base *)v23, a2: (int)(v9 + 1), a3: v9, a4: strlen(v9));
    RegSetValueExA(
      hKey: phkResult,
      lpValueName: ValueName,
      Reserved: 0,
      dwType: 1u,
      lpData: (const BYTE *)v9,
      cbData: v25);
    if ( v26 >= 0x10 )
      j__free(Block);
    RegCloseKey(hKey: phkResult);
  }
  sub_10002900(this: (std::_String_base *)v32, a2: (int)(v6 + 1), a3: v6, a4: strlen(v6));
  sub_100027F0(this: (std::_String_base *)v32, a2: v14, a3: "\\Shell", a4: 6u);
  v15 = lpSubKey[0];
  if ( v34 < 0x10 )
    v15 = (const CHAR *)lpSubKey;
  if ( RegOpenKeyExA(hKey: HKEY_CLASSES_ROOT, lpSubKey: v15, ulOptions: 0, samDesired: 0x20006u, &phkResult) == 0 )
    goto LABEL_30;
  v17 = lpSubKey[0];
  if ( v34 < 0x10 )
    v17 = (const CHAR *)lpSubKey;
  if ( RegCreateKeyExA(
         hKey: HKEY_CLASSES_ROOT,
         lpSubKey: v17,
         Reserved: 0,
         lpClass: (LPSTR)ValueName,
         dwOptions: 0,
         samDesired: 0x2001Fu,
         lpSecurityAttributes: nullptr,
         &phkResult,
         lpdwDisposition: &dwDisposition) == 0 )
  {
LABEL_30:
    v26 = 15;
    v25 = 0;
    LOBYTE(Block) = 0;
    sub_10002900(this: (std::_String_base *)v23, a2: v16, a3: "Open", a4: 4u);
    RegSetValueExA(hKey: phkResult, lpValueName: ValueName, Reserved: 0, dwType: 1u, lpData: "Open", cbData: v25);
    if ( v26 >= 0x10 )
      j__free(Block);
    RegCloseKey(hKey: phkResult);
  }
  sub_10002900(this: (std::_String_base *)v32, a2: (int)(v6 + 1), a3: v6, a4: strlen(v6));
  sub_100027F0(this: (std::_String_base *)v32, a2: v18, a3: "\\Shell\\Open\\Command", a4: 0x13u);
  v19 = lpSubKey[0];
  if ( v34 < 0x10 )
    v19 = (const CHAR *)lpSubKey;
  if ( RegOpenKeyExA(hKey: HKEY_CLASSES_ROOT, lpSubKey: v19, ulOptions: 0, samDesired: 0x20006u, &phkResult) == 0 )
    goto LABEL_39;
  v20 = lpSubKey[0];
  if ( v34 < 0x10 )
    v20 = (const CHAR *)lpSubKey;
  if ( RegCreateKeyExA(
         hKey: HKEY_CLASSES_ROOT,
         lpSubKey: v20,
         Reserved: 0,
         lpClass: (LPSTR)ValueName,
         dwOptions: 0,
         samDesired: 0x2001Fu,
         lpSecurityAttributes: nullptr,
         &phkResult,
         lpdwDisposition: &dwDisposition) == 0 )
  {
LABEL_39:
    v21 = lpData;
    v26 = 15;
    v25 = 0;
    LOBYTE(Block) = 0;
    sub_10002900(
      this: (std::_String_base *)v23,
      a2: (int)(lpData + 1),
      a3: (char *)lpData,
      a4: strlen((const char *)lpData));
    RegSetValueExA(hKey: phkResult, lpValueName: ValueName, Reserved: 0, dwType: 1u, lpData: v21, cbData: v25);
    if ( v26 >= 0x10 )
      j__free(Block);
    RegCloseKey(hKey: phkResult);
  }
  SHChangeNotify(wEventId: 0x8000000, uFlags: 0x2000u, dwItem1: nullptr, dwItem2: nullptr);
  if ( v34 >= 0x10 )
    j__free(Block: (void *)lpSubKey[0]);
}

// 0x100033d0 _Java_emulator_Emulator_unregAssociateJar@12
void __stdcall Java_emulator_Emulator_unregAssociateJar(int *a1, int a2, int a3)
{
  int v3; // ecx
  char *v4; // esi
  int v5; // edx
  const CHAR *v6; // eax
  int v7; // edx
  const CHAR *v8; // eax
  const CHAR *v9; // eax
  LSTATUS v10; // eax
  HKEY phkResult; // [esp+Ch] [ebp-14Ch] BYREF
  DWORD Type; // [esp+10h] [ebp-148h] BYREF
  _BYTE v13[4]; // [esp+14h] [ebp-144h] BYREF
  void *Block; // [esp+18h] [ebp-140h]
  DWORD v15; // [esp+28h] [ebp-130h]
  unsigned int v16; // [esp+2Ch] [ebp-12Ch]
  DWORD cbData; // [esp+30h] [ebp-128h] BYREF
  _BYTE v18[4]; // [esp+34h] [ebp-124h] BYREF
  LPCSTR lpSubKey[5]; // [esp+38h] [ebp-120h] BYREF
  unsigned int v20; // [esp+4Ch] [ebp-10Ch]
  BYTE Data[260]; // [esp+50h] [ebp-108h] BYREF

  v3 = *a1;
  Type = 1;
  cbData = 256;
  v20 = 15;
  lpSubKey[4] = nullptr;
  LOBYTE(lpSubKey[0]) = 0;
  v4 = (char *)(*(int (__stdcall **)(int *, int, _DWORD))(v3 + 676))(a1, a2: a3, a3: 0);
  sub_10002900(this: (std::_String_base *)v18, a2: (int)(v4 + 1), a3: v4, a4: strlen(v4));
  sub_100027F0(this: (std::_String_base *)v18, a2: v5, a3: "\\Shell\\Open", a4: 0xBu);
  v6 = lpSubKey[0];
  if ( v20 < 0x10 )
    v6 = (const CHAR *)lpSubKey;
  if ( RegOpenKeyExA(hKey: HKEY_CLASSES_ROOT, lpSubKey: v6, ulOptions: 0, samDesired: 0x2001Fu, &phkResult) == 0 )
  {
    RegDeleteKeyA(hKey: phkResult, lpSubKey: "Command");
    RegCloseKey(hKey: phkResult);
  }
  sub_10002900(this: (std::_String_base *)v18, a2: (int)(v4 + 1), a3: v4, a4: strlen(v4));
  sub_100027F0(this: (std::_String_base *)v18, a2: v7, a3: "\\Shell", a4: 6u);
  v8 = lpSubKey[0];
  if ( v20 < 0x10 )
    v8 = (const CHAR *)lpSubKey;
  if ( RegOpenKeyExA(hKey: HKEY_CLASSES_ROOT, lpSubKey: v8, ulOptions: 0, samDesired: 0x2001Fu, &phkResult) == 0 )
  {
    RegDeleteKeyA(hKey: phkResult, lpSubKey: (LPCSTR)"Open");
    RegCloseKey(hKey: phkResult);
  }
  sub_10002900(this: (std::_String_base *)v18, a2: (int)(v4 + 1), a3: v4, a4: strlen(v4));
  v9 = lpSubKey[0];
  if ( v20 < 0x10 )
    v9 = (const CHAR *)lpSubKey;
  if ( RegOpenKeyExA(hKey: HKEY_CLASSES_ROOT, lpSubKey: v9, ulOptions: 0, samDesired: 0x2001Fu, &phkResult) == 0 )
  {
    RegDeleteKeyA(hKey: phkResult, lpSubKey: "DefaultIcon");
    RegDeleteKeyA(hKey: phkResult, lpSubKey: "Shell");
    RegCloseKey(hKey: phkResult);
  }
  if ( RegOpenKeyExA(hKey: HKEY_CLASSES_ROOT, lpSubKey: ValueName, ulOptions: 0, samDesired: 0x2001Fu, &phkResult) == 0 )
  {
    RegDeleteKeyA(hKey: phkResult, lpSubKey: v4);
    RegCloseKey(hKey: phkResult);
  }
  if ( RegOpenKeyExA(hKey: HKEY_CLASSES_ROOT, lpSubKey: ".jar", ulOptions: 0, samDesired: 0x2001Fu, &phkResult) == 0 )
  {
    v10 = RegQueryValueExA(
            hKey: phkResult,
            lpValueName: "Backup",
            lpReserved: nullptr,
            lpType: &Type,
            lpData: Data,
            lpcbData: &cbData);
    LOBYTE(Block) = 0;
    v15 = 0;
    v16 = 15;
    if ( v10 != 0 )
    {
      memset(Data, 0, 0x100u);
      sub_10002900(this: (std::_String_base *)v13, a2: (int)&Data[1], a3: (char *)Data, a4: strlen((const char *)Data));
      RegSetValueExA(hKey: phkResult, lpValueName: ValueName, Reserved: 0, dwType: 1u, lpData: Data, cbData: v15);
      if ( v16 >= 0x10 )
LABEL_20:
        j__free(Block);
    }
    else
    {
      sub_10002900(this: (std::_String_base *)v13, a2: (int)&Data[1], a3: (char *)Data, a4: strlen((const char *)Data));
      RegSetValueExA(hKey: phkResult, lpValueName: ValueName, Reserved: 0, dwType: 1u, lpData: Data, cbData: v15);
      if ( v16 >= 0x10 )
        goto LABEL_20;
    }
    RegCloseKey(hKey: phkResult);
  }
  SHChangeNotify(wEventId: 0x8000000, uFlags: 0x2000u, dwItem1: nullptr, dwItem2: nullptr);
  if ( v20 >= 0x10 )
    j__free(Block: (void *)lpSubKey[0]);
}