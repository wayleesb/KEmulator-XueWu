"""Read-only release audit using only the Python standard library."""
from pathlib import Path
import hashlib,json,struct,sys,zipfile
ROOT=Path(__file__).resolve().parents[1]
def sha(data):return hashlib.sha256(data).hexdigest()
def pe(path):
    data=path.read_bytes();u16=lambda o:struct.unpack_from('<H',data,o)[0];u32=lambda o:struct.unpack_from('<I',data,o)[0]
    start=u32(0x3c);optional=start+24;section=start+24+u16(start+20);directory=optional+(96 if u16(optional)==0x10b else 112)
    sections=[]
    for i in range(u16(start+6)):
        p=section+40*i;sections.append((u32(p+12),max(u32(p+8),u32(p+16)),u32(p+20)))
    def offset(rva):
        for address,size,file in sections:
            if address<=rva<address+size:return file+rva-address
        raise ValueError(('invalid RVA',rva))
    exports=[];rva=u32(directory)
    if rva:
        e=offset(rva);names=offset(u32(e+32))
        for i in range(u32(e+24)):
            p=offset(u32(names+4*i));exports.append(data[p:data.index(b'\0',p)].decode('ascii'))
    resources={};rva=u32(directory+16)
    if rva:
        base=offset(rva)
        def walk(relative,path):
            p=base+relative
            for i in range(u16(p+12)+u16(p+14)):
                name,entry=u32(p+16+8*i),u32(p+20+8*i)
                if name&0x80000000:
                    q=base+(name&0x7fffffff);name=data[q+2:q+2+u16(q)*2].decode('utf-16-le')
                current=path+[name]
                if entry&0x80000000:walk(entry&0x7fffffff,current)
                else:
                    q=base+entry;file=offset(u32(q));resources[':'.join(map(str,current))]=sha(data[file:file+u32(q+4)])
        walk(0,[])
    return {'machine':u16(start+4),'exports':exports,'resources':resources}
def main():
    out=ROOT/'dist/KEmulator.Lite.v0.9.8.Portable'
    core=set(json.loads((ROOT/'resources/abi-core.json').read_text(encoding='utf-8')))
    with zipfile.ZipFile(ROOT/'reference/KEmulator.jar') as reference,zipfile.ZipFile(out/'KEmulator.jar') as release:
        classes=[n for n in reference.namelist() if n.endswith('.class')]
        dependencies=[n for n in classes if n not in core]
        resources=[n for n in reference.namelist() if not n.endswith(('.class','/'))]
        report={'core_classes':len(core),'third_party_classes':len(dependencies),'jar_resources':len(resources),
                'jar_entries_match':set(n for n in reference.namelist() if not n.endswith('/'))==set(release.namelist()),
                'dependency_bytes_match':all(reference.read(n)==release.read(n) for n in dependencies),
                'resource_bytes_match':all(reference.read(n)==release.read(n) for n in resources)}
    original=pe(ROOT/'reference/KEmulator.exe');rebuilt=pe(out/'KEmulator.exe')
    report['launcher_resource_count']=len(original['resources']);report['launcher_resources_match']=original['resources']==rebuilt['resources']
    original_dll=pe(ROOT/'reference/emulator.dll');rebuilt_dll=pe(out/'emulator.dll')
    report['jni_export_count']=len(original_dll['exports']);report['jni_exports_match']=original_dll['exports']==rebuilt_dll['exports']
    report['native_win32']=rebuilt['machine']==rebuilt_dll['machine']==0x14c
    clean=json.loads((ROOT/'docs/validation/clean-build.json').read_text(encoding='utf-8'))
    report['clean_build_independent']=clean['exit_code']==0 and not clean['reference_directory_present']
    report['clean_jar_reproducible']=clean['jar_sha256']==sha((out/'KEmulator.jar').read_bytes())
    baseline=json.loads((ROOT/'reference/manifest.json').read_text(encoding='utf-8'))
    source=Path(r'C:\Users\Administrator\Desktop\KEmulator.Lite.v0.9.8.Portable')
    report['reference_core_files_unchanged']=all(sha((source/name).read_bytes())==baseline[name]['sha256'] for name in ('KEmulator.jar','KEmulator.exe','emulator.dll'))
    report['passed']=all(value for value in report.values() if isinstance(value,bool))
    (ROOT/'docs/validation/final-audit.json').write_text(json.dumps(report,indent=2),encoding='utf-8');print(json.dumps(report,indent=2))
    return 0 if report['passed'] else 1
if __name__=='__main__':sys.exit(main())
