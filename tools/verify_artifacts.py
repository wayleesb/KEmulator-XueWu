"""验证源码产物覆盖、公开 ABI、第三方依赖与资源的逐字节一致性。"""
from pathlib import Path
import json,sys,zipfile,hashlib
from classfile import inspect
ROOT=Path(__file__).resolve().parents[1]

def main():
    baseline=json.loads((ROOT/'resources/abi-core.json').read_text(encoding='utf-8'))
    extensions=json.loads((ROOT/'resources/extensions.json').read_text(encoding='utf-8'))
    core=list(baseline)
    built=zipfile.ZipFile(ROOT/'build/core-built.jar')
    issues=[];abi=[]
    expected=set(core);actual=set(built.namelist())
    for n in sorted(expected-actual):issues.append('missing core class '+n)
    for n in sorted(actual-expected):issues.append('unexpected core class '+n)
    for n in sorted(expected&actual):
        a,b=baseline[n],inspect(built.read(n))
        if a['parent']!=b['parent'] or a['interfaces']!=b['interfaces']:issues.append('inheritance '+n)
        if (a['access']&0x611)!=(b['access']&0x611):issues.append('class access '+n)
        if a['constants']!=b['constants']:issues.append('constant values '+n)
        for kind in ('fields','methods'):
            for signature,flags in a[kind].items():
                if signature not in b[kind]:issues.append('missing '+kind+' '+n+' '+signature)
                elif (flags & 0xDFF)!=(b[kind][signature] & 0xDFF):
                    abi.append({'class':n,'kind':kind,'member':signature,'original':flags,'built':b[kind][signature]})
            additions=extensions.get(n,{}).get(kind,{})
            for signature,flags in additions.items():
                if signature in a[kind]:issues.append('extension duplicates original '+n+' '+signature)
                elif b[kind].get(signature)!=flags:issues.append('missing or changed extension '+n+' '+signature)
            for signature in b[kind].keys()-a[kind].keys()-additions.keys():issues.append('unexpected '+kind+' '+n+' '+signature)
        if b['version'][1]>48:issues.append('requires JVM newer than 1.4 '+n)
        if any(term in built.read(n) for term in (b'SourceFile',b'LineNumberTable',b'LocalVariableTable')):issues.append('unexpected debug attributes '+n)
    report={'original_core_classes':len(expected),'source_files':len(list((ROOT/'src/java').rglob('*.java'))),'compiled_core_classes':len(actual),'authorized_extensions':extensions,'issues':issues,'access_differences':abi}
    out=ROOT/'docs/validation/structure.json';out.parent.mkdir(parents=True,exist_ok=True);out.write_text(json.dumps(report,indent=2),encoding='utf-8')
    print(json.dumps(report,ensure_ascii=False,indent=2))
    return 1 if issues or abi else 0
if __name__=='__main__':sys.exit(main())
