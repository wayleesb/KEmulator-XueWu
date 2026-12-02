// Restored from IDA MCP disassembly; instruction order retained for floating-point parity.

__declspec(naked) static bool __cdecl invertSSE(float*, float) {
    __asm {
        L10001A80: push    ebp
        L10001A81: mov     ebp, esp
        L10001A83: and     esp, 0FFFFFFF0h
        L10001A86: sub     esp, 0D4h
        L10001A8C: mov     ecx, [ebp+8]
        L10001A8F: movaps  xmm2, [esp+014h]
        L10001A94: movlps  xmm2, qword ptr [ecx]
        L10001A97: movhps  xmm2, qword ptr [ecx+10h]
        L10001A9B: movaps  xmm1, [esp+044h]
        L10001AA0: movlps  xmm1, qword ptr [ecx+20h]
        L10001AA4: movhps  xmm1, qword ptr [ecx+30h]
        L10001AA8: push    ebx
        L10001AA9: push    esi
        L10001AAA: movaps  xmm0, xmm2
        L10001AAD: push    edi
        L10001AAE: shufps  xmm0, xmm1, 88h
        L10001AB2: shufps  xmm1, xmm2, 0DDh
        L10001AB6: movlps  xmm2, qword ptr [ecx+8]
        L10001ABA: lea     edx, [ecx+10h]
        L10001ABD: lea     edi, [ecx+20h]
        L10001AC0: lea     esi, [ecx+30h]
        L10001AC3: lea     eax, [ecx+8]
        L10001AC6: mov     [esp+014h], eax
        L10001ACA: movaps  xmm4, xmm2
        L10001ACD: movhps  xmm4, qword ptr [ecx+18h]
        L10001AD1: movaps  xmm2, [esp+050h]
        L10001AD6: movlps  xmm2, qword ptr [ecx+28h]
        L10001ADA: movaps  xmm3, xmm4
        L10001ADD: lea     eax, [ecx+38h]
        L10001AE0: mov     [esp+010h], eax
        L10001AE4: lea     eax, [ecx+28h]
        L10001AE7: lea     ebx, [ecx+18h]
        L10001AEA: mov     [esp+018h], eax
        L10001AEE: mov     eax, [esp+010h]
        L10001AF2: movhps  xmm2, qword ptr [eax]
        L10001AF5: shufps  xmm3, xmm2, 88h
        L10001AF9: shufps  xmm2, xmm4, 0DDh
        L10001AFD: movaps  xmm4, xmm3
        L10001B00: mulps   xmm4, xmm2
        L10001B03: shufps  xmm4, xmm4, 0B1h
        L10001B07: movaps  xmm5, xmm1
        L10001B0A: mulps   xmm5, xmm4
        L10001B0D: movaps  [esp+030h], xmm5
        L10001B12: movaps  xmm6, xmm0
        L10001B15: mulps   xmm6, xmm4
        L10001B18: shufps  xmm4, xmm4, 4Eh
        L10001B1C: movaps  xmm5, xmm1
        L10001B1F: mulps   xmm5, xmm4
        L10001B22: movaps  xmm7, xmm0
        L10001B25: mulps   xmm7, xmm4
        L10001B28: movaps  xmm4, xmm7
        L10001B2B: subps   xmm4, xmm6
        L10001B2E: movaps  [esp+090h], xmm4
        L10001B36: movaps  xmm4, xmm1
        L10001B39: mulps   xmm4, xmm3
        L10001B3C: shufps  xmm4, xmm4, 0B1h
        L10001B40: movaps  xmm7, xmm0
        L10001B43: mulps   xmm7, xmm4
        L10001B46: movaps  [esp+070h], xmm7
        L10001B4B: movaps  xmm6, xmm2
        L10001B4E: mulps   xmm6, xmm4
        L10001B51: shufps  xmm4, xmm4, 4Eh
        L10001B55: movaps  xmm7, xmm2
        L10001B58: mulps   xmm7, xmm4
        L10001B5B: movaps  [esp+040h], xmm7
        L10001B60: movaps  xmm7, xmm0
        L10001B63: mulps   xmm7, xmm4
        L10001B66: movaps  xmm4, xmm7
        L10001B69: subps   xmm4, [esp+070h]
        L10001B6E: movaps  [esp+070h], xmm4
        L10001B73: movaps  xmm4, xmm1
        L10001B76: shufps  xmm4, xmm1, 4Eh
        L10001B7A: mulps   xmm4, xmm2
        L10001B7D: shufps  xmm4, xmm4, 0B1h
        L10001B81: shufps  xmm3, xmm3, 4Eh
        L10001B85: movaps  xmm7, xmm3
        L10001B88: mulps   xmm7, xmm4
        L10001B8B: movaps  [esp+060h], xmm7
        L10001B90: movaps  xmm7, xmm0
        L10001B93: mulps   xmm7, xmm4
        L10001B96: movaps  [esp+080h], xmm7
        L10001B9E: movaps  xmm7, xmm4
        L10001BA1: shufps  xmm7, xmm4, 4Eh
        L10001BA5: movaps  [esp+020h], xmm7
        L10001BAA: movaps  xmm4, xmm3
        L10001BAD: subps   xmm5, [esp+030h]
        L10001BB2: mulps   xmm4, xmm7
        L10001BB5: addps   xmm6, xmm5
        L10001BB8: subps   xmm6, [esp+040h]
        L10001BBD: movaps  xmm5, [esp+060h]
        L10001BC2: addps   xmm5, xmm6
        L10001BC5: subps   xmm5, xmm4
        L10001BC8: movaps  xmm4, xmm0
        L10001BCB: mulps   xmm4, [esp+020h]
        L10001BD0: subps   xmm4, [esp+080h]
        L10001BD8: movaps  [esp+080h], xmm4
        L10001BE0: movaps  xmm4, xmm0
        L10001BE3: mulps   xmm4, xmm1
        L10001BE6: shufps  xmm4, xmm4, 0B1h
        L10001BEA: movaps  xmm7, xmm3
        L10001BED: mulps   xmm7, xmm4
        L10001BF0: movaps  [esp+0B0h], xmm7
        L10001BF8: movaps  xmm6, xmm2
        L10001BFB: mulps   xmm6, xmm4
        L10001BFE: shufps  xmm4, xmm4, 4Eh
        L10001C02: movaps  xmm7, xmm2
        L10001C05: mulps   xmm7, xmm4
        L10001C08: movaps  [esp+0D0h], xmm7
        L10001C10: movaps  xmm7, xmm3
        L10001C13: mulps   xmm7, xmm4
        L10001C16: movaps  [esp+050h], xmm7
        L10001C1B: movaps  xmm4, xmm0
        L10001C1E: mulps   xmm4, xmm2
        L10001C21: shufps  xmm4, xmm4, 0B1h
        L10001C25: movaps  xmm7, xmm3
        L10001C28: mulps   xmm7, xmm4
        L10001C2B: movaps  [esp+060h], xmm7
        L10001C30: movaps  xmm7, xmm1
        L10001C33: mulps   xmm7, xmm4
        L10001C36: movaps  [esp+0C0h], xmm7
        L10001C3E: shufps  xmm4, xmm4, 4Eh
        L10001C42: movaps  xmm7, xmm3
        L10001C45: mulps   xmm7, xmm4
        L10001C48: movaps  [esp+040h], xmm7
        L10001C4D: movaps  xmm7, xmm1
        L10001C50: mulps   xmm7, xmm4
        L10001C53: movaps  xmm4, xmm0
        L10001C56: mulps   xmm4, xmm3
        L10001C59: movaps  xmm3, xmm4
        L10001C5C: shufps  xmm3, xmm4, 0B1h
        L10001C60: movaps  xmm4, xmm2
        L10001C63: movaps  [esp+0A0h], xmm7
        L10001C6B: mulps   xmm4, xmm3
        L10001C6E: movaps  xmm7, xmm1
        L10001C71: mulps   xmm7, xmm3
        L10001C74: shufps  xmm3, xmm3, 4Eh
        L10001C78: mulps   xmm2, xmm3
        L10001C7B: mulps   xmm0, xmm5
        L10001C7E: movaps  [esp+030h], xmm2
        L10001C83: movaps  xmm2, xmm0
        L10001C86: shufps  xmm2, xmm0, 4Eh
        L10001C8A: mulps   xmm1, xmm3
        L10001C8D: movaps  xmm3, xmm2
        L10001C90: addps   xmm3, xmm0
        L10001C93: movaps  xmm0, xmm3
        L10001C96: lea     eax, [esp+01Ch]
        L10001C9A: shufps  xmm0, xmm3, 0B1h
        L10001C9E: addss   xmm0, xmm3
        L10001CA2: movss   dword ptr [eax], xmm0
        L10001CA6: fld     [esp+01Ch]
        L10001CAA: fabs
        L10001CAC: fcomp   [ebp+12]
        L10001CAF: fnstsw  ax
        L10001CB1: test    ah, 5
        L10001CB4: jp      short L10001CBF
        L10001CB6: xor     al, al
        L10001CB8: pop     edi
        L10001CB9: pop     esi
        L10001CBA: pop     ebx
        L10001CBB: mov     esp, ebp
        L10001CBD: pop     ebp
        L10001CBE: retn
        L10001CBF: movaps  [esp+020h], xmm0
        L10001CC4: rcpss   xmm2, xmm0
        L10001CC8: movss   dword ptr [esp+020h], xmm2
        L10001CCE: movaps  xmm2, [esp+020h]
        L10001CD3: movaps  xmm3, xmm2
        L10001CD6: mulss   xmm3, xmm2
        L10001CDA: mulss   xmm0, xmm3
        L10001CDE: movaps  xmm3, xmm0
        L10001CE1: movaps  xmm0, xmm2
        L10001CE4: addss   xmm0, xmm2
        L10001CE8: subss   xmm0, xmm3
        L10001CEC: shufps  xmm0, xmm0, 0
        L10001CF0: movaps  xmm2, xmm0
        L10001CF3: mulps   xmm2, xmm5
        L10001CF6: movlps  qword ptr [ecx], xmm2
        L10001CF9: mov     ecx, [esp+014h]
        L10001CFD: movhps  qword ptr [ecx], xmm2
        L10001D00: movaps  xmm2, [esp+090h]
        L10001D08: movaps  xmm3, xmm2
        L10001D0B: shufps  xmm3, xmm2, 4Eh
        L10001D0F: subps   xmm3, [esp+060h]
        L10001D14: movaps  xmm2, [esp+040h]
        L10001D19: addps   xmm2, xmm3
        L10001D1C: addps   xmm4, xmm2
        L10001D1F: subps   xmm4, [esp+030h]
        L10001D24: mov     eax, [esp+010h]
        L10001D28: movaps  xmm2, xmm0
        L10001D2B: mulps   xmm2, xmm4
        L10001D2E: movlps  qword ptr [edx], xmm2
        L10001D31: mov     edx, [esp+018h]
        L10001D35: movhps  qword ptr [ebx], xmm2
        L10001D38: movaps  xmm2, [esp+080h]
        L10001D40: movaps  xmm3, xmm2
        L10001D43: shufps  xmm3, xmm2, 4Eh
        L10001D47: movaps  xmm2, [esp+0D0h]
        L10001D4F: addps   xmm6, xmm3
        L10001D52: subps   xmm2, xmm6
        L10001D55: movaps  xmm3, xmm2
        L10001D58: movaps  xmm2, [esp+0C0h]
        L10001D60: addps   xmm2, xmm3
        L10001D63: subps   xmm2, [esp+0A0h]
        L10001D6B: movaps  xmm3, xmm2
        L10001D6E: movaps  xmm2, xmm0
        L10001D71: mulps   xmm2, xmm3
        L10001D74: movlps  qword ptr [edi], xmm2
        L10001D77: movhps  qword ptr [edx], xmm2
        L10001D7A: movaps  xmm2, [esp+070h]
        L10001D7F: movaps  xmm3, xmm2
        L10001D82: shufps  xmm3, xmm2, 4Eh
        L10001D86: movaps  xmm2, [esp+0B0h]
        L10001D8E: subps   xmm2, xmm3
        L10001D91: subps   xmm2, [esp+050h]
        L10001D96: subps   xmm2, xmm7
        L10001D99: addps   xmm1, xmm2
        L10001D9C: mulps   xmm0, xmm1
        L10001D9F: pop     edi
        L10001DA0: movlps  qword ptr [esi], xmm0
        L10001DA3: pop     esi
        L10001DA4: movhps  qword ptr [eax], xmm0
        L10001DA7: mov     al, 1
        L10001DA9: pop     ebx
        L10001DAA: mov     esp, ebp
        L10001DAC: pop     ebp
        L10001DAD: retn
    }
}

__declspec(naked) static bool __cdecl invertScalar(float*, float) {
    __asm {
        L10001DB0: sub     esp, 70h
        L10001DB3: mov     eax, [esp+74h]
        L10001DB7: mov     edx, [eax+10h]
        L10001DBA: fld     dword ptr [eax]
        L10001DBC: mov     [esp+034h], edx
        L10001DC0: fld     dword ptr [eax+4]
        L10001DC3: mov     edx, [eax+18h]
        L10001DC6: fld     dword ptr [eax+8]
        L10001DC9: mov     [esp+054h], edx
        L10001DCD: fld     dword ptr [eax+0Ch]
        L10001DD0: mov     edx, [eax+1Ch]
        L10001DD3: fld     dword ptr [eax+14h]
        L10001DD6: mov     [esp+064h], edx
        L10001DDA: mov     edx, [eax+20h]
        L10001DDD: mov     [esp+038h], edx
        L10001DE1: mov     edx, [eax+24h]
        L10001DE4: mov     [esp+048h], edx
        L10001DE8: mov     edx, [eax+28h]
        L10001DEB: mov     [esp+058h], edx
        L10001DEF: mov     edx, [eax+2Ch]
        L10001DF2: mov     [esp+068h], edx
        L10001DF6: mov     edx, [eax+30h]
        L10001DF9: mov     [esp+03Ch], edx
        L10001DFD: mov     edx, [eax+34h]
        L10001E00: mov     [esp+04Ch], edx
        L10001E04: mov     edx, [eax+38h]
        L10001E07: mov     [esp+05Ch], edx
        L10001E0B: mov     edx, [eax+3Ch]
        L10001E0E: lea     ecx, [eax+8]
        L10001E11: mov     [esp+06Ch], edx
        L10001E15: fld     [esp+06Ch]
        L10001E19: fmul    [esp+058h]
        L10001E1D: fstp    [esp+00h]
        L10001E20: fld     [esp+068h]
        L10001E24: fmul    [esp+05Ch]
        L10001E28: fstp    [esp+04h]
        L10001E2C: fld     [esp+054h]
        L10001E30: fmul    [esp+06Ch]
        L10001E34: fstp    [esp+08h]
        L10001E38: fld     [esp+064h]
        L10001E3C: fmul    [esp+05Ch]
        L10001E40: fstp    [esp+0Ch]
        L10001E44: fld     [esp+054h]
        L10001E48: fmul    [esp+068h]
        L10001E4C: fstp    [esp+010h]
        L10001E50: fld     [esp+064h]
        L10001E54: fmul    [esp+058h]
        L10001E58: fstp    [esp+014h]
        L10001E5C: fld     st(2)
        L10001E5E: fmul    [esp+06Ch]
        L10001E62: fstp    [esp+018h]
        L10001E66: fld     st(1)
        L10001E68: fmul    [esp+05Ch]
        L10001E6C: fstp    [esp+01Ch]
        L10001E70: fld     st(2)
        L10001E72: fmul    [esp+068h]
        L10001E76: fstp    [esp+020h]
        L10001E7A: fld     st(1)
        L10001E7C: fmul    [esp+058h]
        L10001E80: fstp    [esp+024h]
        L10001E84: fld     st(2)
        L10001E86: fmul    [esp+064h]
        L10001E8A: fstp    [esp+028h]
        L10001E8E: fld     st(1)
        L10001E90: fmul    [esp+054h]
        L10001E94: fstp    [esp+02Ch]
        L10001E98: fld     [esp+04Ch]
        L10001E9C: fmul    [esp+010h]
        L10001EA0: fld     [esp+048h]
        L10001EA4: fmul    [esp+0Ch]
        L10001EA8: faddp   st(1), st
        L10001EAA: fld     st(1)
        L10001EAC: fmul    [esp+00h]
        L10001EAF: faddp   st(1), st
        L10001EB1: fld     [esp+04Ch]
        L10001EB5: fmul    [esp+014h]
        L10001EB9: fld     [esp+048h]
        L10001EBD: fmul    [esp+08h]
        L10001EC1: faddp   st(1), st
        L10001EC3: fld     st(2)
        L10001EC5: fmul    [esp+04h]
        L10001EC9: faddp   st(1), st
        L10001ECB: fsubp   st(1), st
        L10001ECD: fstp    dword ptr [eax]
        L10001ECF: fld     [esp+04Ch]
        L10001ED3: fmul    [esp+024h]
        L10001ED7: fld     [esp+048h]
        L10001EDB: fmul    [esp+018h]
        L10001EDF: faddp   st(1), st
        L10001EE1: fld     st(4)
        L10001EE3: fmul    [esp+04h]
        L10001EE7: faddp   st(1), st
        L10001EE9: fld     [esp+04Ch]
        L10001EED: fmul    [esp+020h]
        L10001EF1: fld     [esp+048h]
        L10001EF5: fmul    [esp+01Ch]
        L10001EF9: faddp   st(1), st
        L10001EFB: fld     st(5)
        L10001EFD: fmul    [esp+00h]
        L10001F00: faddp   st(1), st
        L10001F02: fsubp   st(1), st
        L10001F04: fstp    dword ptr [eax+4]
        L10001F07: fld     [esp+04Ch]
        L10001F0B: fmul    [esp+028h]
        L10001F0F: fld     st(1)
        L10001F11: fmul    [esp+01Ch]
        L10001F15: faddp   st(1), st
        L10001F17: fld     st(4)
        L10001F19: fmul    [esp+08h]
        L10001F1D: faddp   st(1), st
        L10001F1F: fld     [esp+04Ch]
        L10001F23: fmul    [esp+02Ch]
        L10001F27: fld     st(2)
        L10001F29: fmul    [esp+018h]
        L10001F2D: faddp   st(1), st
        L10001F2F: fld     st(5)
        L10001F31: fmul    [esp+0Ch]
        L10001F35: faddp   st(1), st
        L10001F37: fsubp   st(1), st
        L10001F39: fstp    dword ptr [ecx]
        L10001F3B: fld     [esp+048h]
        L10001F3F: fmul    [esp+02Ch]
        L10001F43: fld     st(1)
        L10001F45: fmul    [esp+020h]
        L10001F49: faddp   st(1), st
        L10001F4B: fld     st(4)
        L10001F4D: fmul    [esp+014h]
        L10001F51: faddp   st(1), st
        L10001F53: fld     [esp+048h]
        L10001F57: fmul    [esp+028h]
        L10001F5B: fld     st(2)
        L10001F5D: fmul    [esp+024h]
        L10001F61: faddp   st(1), st
        L10001F63: fld     st(5)
        L10001F65: fmul    [esp+010h]
        L10001F69: faddp   st(1), st
        L10001F6B: fsubp   st(1), st
        L10001F6D: fstp    dword ptr [eax+0Ch]
        L10001F70: fld     [esp+03Ch]
        L10001F74: fmul    [esp+014h]
        L10001F78: fld     [esp+038h]
        L10001F7C: fmul    [esp+08h]
        L10001F80: faddp   st(1), st
        L10001F82: fld     [esp+034h]
        L10001F86: fmul    [esp+04h]
        L10001F8A: faddp   st(1), st
        L10001F8C: fld     [esp+03Ch]
        L10001F90: fmul    [esp+010h]
        L10001F94: fld     [esp+038h]
        L10001F98: fmul    [esp+0Ch]
        L10001F9C: faddp   st(1), st
        L10001F9E: fld     [esp+034h]
        L10001FA2: fmul    [esp+00h]
        L10001FA5: faddp   st(1), st
        L10001FA7: fsubp   st(1), st
        L10001FA9: fstp    dword ptr [eax+10h]
        L10001FAC: fld     [esp+03Ch]
        L10001FB0: fmul    [esp+020h]
        L10001FB4: fld     st(5)
        L10001FB6: fmul    [esp+00h]
        L10001FB9: faddp   st(1), st
        L10001FBB: fld     [esp+038h]
        L10001FBF: fmul    [esp+01Ch]
        L10001FC3: faddp   st(1), st
        L10001FC5: fld     [esp+03Ch]
        L10001FC9: fmul    [esp+024h]
        L10001FCD: fld     st(6)
        L10001FCF: fmul    [esp+04h]
        L10001FD3: faddp   st(1), st
        L10001FD5: fld     [esp+038h]
        L10001FD9: fmul    [esp+018h]
        L10001FDD: faddp   st(1), st
        L10001FDF: fsubp   st(1), st
        L10001FE1: fstp    dword ptr [eax+14h]
        L10001FE4: fld     [esp+03Ch]
        L10001FE8: fmul    [esp+02Ch]
        L10001FEC: fld     st(5)
        L10001FEE: fmul    [esp+0Ch]
        L10001FF2: faddp   st(1), st
        L10001FF4: fld     [esp+034h]
        L10001FF8: fmul    [esp+018h]
        L10001FFC: faddp   st(1), st
        L10001FFE: fld     [esp+03Ch]
        L10002002: fmul    [esp+028h]
        L10002006: fld     st(6)
        L10002008: fmul    [esp+08h]
        L1000200C: faddp   st(1), st
        L1000200E: fld     [esp+034h]
        L10002012: fmul    [esp+01Ch]
        L10002016: faddp   st(1), st
        L10002018: fsubp   st(1), st
        L1000201A: fstp    dword ptr [eax+18h]
        L1000201D: fld     st(4)
        L1000201F: fmul    [esp+010h]
        L10002023: fld     [esp+038h]
        L10002027: fmul    [esp+028h]
        L1000202B: faddp   st(1), st
        L1000202D: fld     [esp+034h]
        L10002031: fmul    [esp+024h]
        L10002035: faddp   st(1), st
        L10002037: fld     st(5)
        L10002039: fmul    [esp+014h]
        L1000203D: fld     [esp+038h]
        L10002041: fmul    [esp+02Ch]
        L10002045: faddp   st(1), st
        L10002047: fld     [esp+034h]
        L1000204B: fmul    [esp+020h]
        L1000204F: faddp   st(1), st
        L10002051: fsubp   st(1), st
        L10002053: fstp    dword ptr [eax+1Ch]
        L10002056: fld     [esp+038h]
        L1000205A: fmul    [esp+04Ch]
        L1000205E: fstp    [esp+00h]
        L10002061: fld     [esp+03Ch]
        L10002065: fmul    [esp+048h]
        L10002069: fstp    [esp+04h]
        L1000206D: fld     [esp+034h]
        L10002071: fmul    [esp+04Ch]
        L10002075: fstp    [esp+08h]
        L10002079: fld     [esp+03Ch]
        L1000207D: fmul    st, st(1)
        L1000207F: fstp    [esp+0Ch]
        L10002083: fld     [esp+034h]
        L10002087: fmul    [esp+048h]
        L1000208B: fstp    [esp+010h]
        L1000208F: fld     [esp+038h]
        L10002093: fmul    st, st(1)
        L10002095: fstp    [esp+014h]
        L10002099: fld     st(4)
        L1000209B: fmul    [esp+04Ch]
        L1000209F: fstp    [esp+018h]
        L100020A3: fld     [esp+03Ch]
        L100020A7: fmul    st, st(4)
        L100020A9: fstp    [esp+01Ch]
        L100020AD: fld     st(4)
        L100020AF: fmul    [esp+048h]
        L100020B3: fstp    [esp+020h]
        L100020B7: fld     [esp+038h]
        L100020BB: fmul    st, st(4)
        L100020BD: fstp    [esp+024h]
        L100020C1: fld     st(4)
        L100020C3: fmul    st, st(1)
        L100020C5: fstp    [esp+028h]
        L100020C9: fstp    st
        L100020CB: fld     [esp+034h]
        L100020CF: fmul    st, st(3)
        L100020D1: fstp    [esp+02Ch]
        L100020D5: fld     [esp+0Ch]
        L100020D9: fmul    [esp+068h]
        L100020DD: fld     [esp+064h]
        L100020E1: fmul    [esp+00h]
        L100020E4: faddp   st(1), st
        L100020E6: fld     [esp+010h]
        L100020EA: fmul    [esp+06Ch]
        L100020EE: faddp   st(1), st
        L100020F0: fld     [esp+064h]
        L100020F4: fmul    [esp+04h]
        L100020F8: fld     [esp+08h]
        L100020FC: fmul    [esp+068h]
        L10002100: faddp   st(1), st
        L10002102: fld     [esp+014h]
        L10002106: fmul    [esp+06Ch]
        L1000210A: faddp   st(1), st
        L1000210C: fsubp   st(1), st
        L1000210E: fstp    dword ptr [eax+20h]
        L10002111: fld     [esp+04h]
        L10002115: fmul    st, st(1)
        L10002117: fld     [esp+018h]
        L1000211B: fmul    [esp+068h]
        L1000211F: faddp   st(1), st
        L10002121: fld     [esp+024h]
        L10002125: fmul    [esp+06Ch]
        L10002129: faddp   st(1), st
        L1000212B: fld     [esp+01Ch]
        L1000212F: fmul    [esp+068h]
        L10002133: fld     st(2)
        L10002135: fmul    [esp+00h]
        L10002138: faddp   st(1), st
        L1000213A: fld     [esp+020h]
        L1000213E: fmul    [esp+06Ch]
        L10002142: faddp   st(1), st
        L10002144: fsubp   st(1), st
        L10002146: fstp    dword ptr [eax+24h]
        L10002149: fld     [esp+01Ch]
        L1000214D: fmul    [esp+064h]
        L10002151: fld     st(1)
        L10002153: fmul    [esp+08h]
        L10002157: faddp   st(1), st
        L10002159: fld     [esp+028h]
        L1000215D: fmul    [esp+06Ch]
        L10002161: faddp   st(1), st
        L10002163: fld     st(1)
        L10002165: fmul    [esp+0Ch]
        L10002169: fld     [esp+018h]
        L1000216D: fmul    [esp+064h]
        L10002171: faddp   st(1), st
        L10002173: fld     [esp+02Ch]
        L10002177: fmul    [esp+06Ch]
        L1000217B: faddp   st(1), st
        L1000217D: fsubp   st(1), st
        L1000217F: fstp    dword ptr [eax+28h]
        L10002182: fld     [esp+014h]
        L10002186: fmul    st, st(1)
        L10002188: fld     [esp+020h]
        L1000218C: fmul    [esp+064h]
        L10002190: faddp   st(1), st
        L10002192: fld     [esp+02Ch]
        L10002196: fmul    [esp+068h]
        L1000219A: faddp   st(1), st
        L1000219C: fxch    st(1)
        L1000219E: fmul    [esp+010h]
        L100021A2: fld     [esp+024h]
        L100021A6: fmul    [esp+064h]
        L100021AA: faddp   st(1), st
        L100021AC: fld     [esp+028h]
        L100021B0: fmul    [esp+068h]
        L100021B4: faddp   st(1), st
        L100021B6: fsubp   st(1), st
        L100021B8: fstp    dword ptr [eax+2Ch]
        L100021BB: fld     [esp+014h]
        L100021BF: fmul    [esp+05Ch]
        L100021C3: fld     [esp+054h]
        L100021C7: fmul    [esp+04h]
        L100021CB: faddp   st(1), st
        L100021CD: fld     [esp+08h]
        L100021D1: fmul    [esp+058h]
        L100021D5: faddp   st(1), st
        L100021D7: fld     [esp+010h]
        L100021DB: fmul    [esp+05Ch]
        L100021DF: fld     [esp+054h]
        L100021E3: fmul    [esp+00h]
        L100021E6: faddp   st(1), st
        L100021E8: fld     [esp+0Ch]
        L100021EC: fmul    [esp+058h]
        L100021F0: faddp   st(1), st
        L100021F2: fsubp   st(1), st
        L100021F4: fstp    dword ptr [eax+30h]
        L100021F7: fld     [esp+020h]
        L100021FB: fmul    [esp+05Ch]
        L100021FF: fld     st(1)
        L10002201: fmul    [esp+00h]
        L10002204: faddp   st(1), st
        L10002206: fld     [esp+01Ch]
        L1000220A: fmul    [esp+058h]
        L1000220E: faddp   st(1), st
        L10002210: fld     [esp+024h]
        L10002214: fmul    [esp+05Ch]
        L10002218: fld     st(2)
        L1000221A: fmul    [esp+04h]
        L1000221E: faddp   st(1), st
        L10002220: fld     [esp+018h]
        L10002224: fmul    [esp+058h]
        L10002228: faddp   st(1), st
        L1000222A: fsubp   st(1), st
        L1000222C: fstp    dword ptr [eax+34h]
        L1000222F: fld     [esp+0Ch]
        L10002233: fmul    st, st(1)
        L10002235: fld     [esp+018h]
        L10002239: fmul    [esp+054h]
        L1000223D: faddp   st(1), st
        L1000223F: fld     [esp+02Ch]
        L10002243: fmul    [esp+05Ch]
        L10002247: faddp   st(1), st
        L10002249: fld     [esp+01Ch]
        L1000224D: fmul    [esp+054h]
        L10002251: fld     st(2)
        L10002253: fmul    [esp+08h]
        L10002257: faddp   st(1), st
        L10002259: fld     [esp+028h]
        L1000225D: fmul    [esp+05Ch]
        L10002261: faddp   st(1), st
        L10002263: fsubp   st(1), st
        L10002265: fstp    dword ptr [eax+38h]
        L10002268: fld     [esp+010h]
        L1000226C: fmul    st, st(1)
        L1000226E: fld     [esp+024h]
        L10002272: fmul    [esp+054h]
        L10002276: faddp   st(1), st
        L10002278: fld     [esp+028h]
        L1000227C: fmul    [esp+058h]
        L10002280: faddp   st(1), st
        L10002282: fxch    st(1)
        L10002284: fmul    [esp+014h]
        L10002288: fld     [esp+020h]
        L1000228C: fmul    [esp+054h]
        L10002290: faddp   st(1), st
        L10002292: fld     [esp+02Ch]
        L10002296: fmul    [esp+058h]
        L1000229A: faddp   st(1), st
        L1000229C: fsubp   st(1), st
        L1000229E: fstp    dword ptr [eax+3Ch]
        L100022A1: fstp    st
        L100022A3: fld     [esp+038h]
        L100022A7: fmul    dword ptr [ecx]
        L100022A9: fxch    st(1)
        L100022AB: fmul    dword ptr [eax]
        L100022AD: faddp   st(1), st
        L100022AF: fld     [esp+03Ch]
        L100022B3: fmul    dword ptr [eax+0Ch]
        L100022B6: faddp   st(1), st
        L100022B8: fld     [esp+034h]
        L100022BC: fmul    dword ptr [eax+4]
        L100022BF: faddp   st(1), st
        L100022C1: fld     st
        L100022C3: fabs
        L100022C5: fcomp   [esp+78h]
        L100022C9: fnstsw  ax
        L100022CB: test    ah, 5
        L100022CE: jp      short L100022D8
        L100022D0: xor     al, al
        L100022D2: fstp    st
        L100022D4: add     esp, 70h
        L100022D7: retn
        L100022D8: fdivr   matrixOne
        L100022DE: mov     eax, ecx
        L100022E0: mov     ecx, 2
        L100022E5: fld     st
        L100022E7: add     eax, 20h
        L100022EA: dec     ecx
        L100022EB: fmul    dword ptr [eax-28h]
        L100022EE: fstp    dword ptr [eax-28h]
        L100022F1: fld     st
        L100022F3: fmul    dword ptr [eax-24h]
        L100022F6: fstp    dword ptr [eax-24h]
        L100022F9: fld     st
        L100022FB: fmul    dword ptr [eax-20h]
        L100022FE: fstp    dword ptr [eax-20h]
        L10002301: fld     st
        L10002303: fmul    dword ptr [eax-1Ch]
        L10002306: fstp    dword ptr [eax-1Ch]
        L10002309: fld     st
        L1000230B: fmul    dword ptr [eax-18h]
        L1000230E: fstp    dword ptr [eax-18h]
        L10002311: fld     st
        L10002313: fmul    dword ptr [eax-14h]
        L10002316: fstp    dword ptr [eax-14h]
        L10002319: fld     st
        L1000231B: fmul    dword ptr [eax-10h]
        L1000231E: fstp    dword ptr [eax-10h]
        L10002321: fld     st
        L10002323: fmul    dword ptr [eax-0Ch]
        L10002326: fstp    dword ptr [eax-0Ch]
        L10002329: jnz     short L100022E5
        L1000232B: mov     al, 1
        L1000232D: fstp    st
        L1000232F: add     esp, 70h
        L10002332: retn
    }
}
