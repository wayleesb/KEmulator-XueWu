"""离线构建入口；任何编译错误都会终止构建，不回退到参考核心字节码。"""
from pathlib import Path
import argparse, hashlib, json, os, shutil, stat, subprocess, sys, zipfile
ROOT = Path(__file__).resolve().parents[1]

def run(args, log=None):
    if log:
        with (ROOT/log).open('w', encoding='utf-8') as out:
            r = subprocess.run([str(a) for a in args], cwd=ROOT, stdout=out, stderr=subprocess.STDOUT, encoding='utf-8', errors='replace')
        if r.returncode:
            lines=(ROOT/log).read_text(encoding='utf-8', errors='replace').splitlines()
            print('\n'.join(lines[:65]+['...']+lines[-4:]))
            raise SystemExit(r.returncode)
    else:
        subprocess.run([str(a) for a in args], cwd=ROOT, check=True)

def tool_classpath():
    return os.pathsep.join(str(p) for p in sorted((ROOT/'vendor/tools').glob('asm*.jar')))

def compile_tools():
    (ROOT/'build/tools').mkdir(parents=True, exist_ok=True)
    run(['javac','-encoding','UTF-8','-cp',tool_classpath(),'-d','build/tools','tools/src/RecoverSymbols.java'])

def compile_java():
    src=sorted((ROOT/'src/java').rglob('*.java'))
    (ROOT/'build/java-sources.txt').write_text('\n'.join('"'+str(p)+'"' for p in src),encoding='utf-8')
    output=ROOT/'build/classes'
    if output.exists():
        assert output.resolve().is_relative_to((ROOT/'build').resolve())
        shutil.rmtree(output)
    output.mkdir(parents=True)
    run(['java','-Dfile.encoding=UTF-8','-jar','vendor/tools/ecj-4.6.1.jar','-encoding','UTF-8',
         '-source','1.4','-target','1.4','-g:none','-nowarn','-proc:none','-maxProblems','10000',
         '-bootclasspath','vendor/runtime/jre/lib/rt.jar',
         '-classpath',os.pathsep.join(['build/deps-normalized.jar','vendor/libs/jsr75.jar','vendor/libs/jsr82.jar','vendor/libs/third-party.jar']),
         '-d','build/classes','@build/java-sources.txt'],'build/compile-java.log')
    run(['java','-cp','build/tools'+os.pathsep+tool_classpath(),'RecoverSymbols','restore','docs/analysis/symbols.tsv','build/classes','build/core-built.jar'])
    print('Java compiled and original symbols restored.')

def compile_native():
    candidates=[Path(r'C:\Program Files\Microsoft Visual Studio\18\Community\Common7\IDE\CommonExtensions\Microsoft\CMake\CMake\bin\cmake.exe')]
    cmake=next((str(p) for p in candidates if p.exists()),shutil.which('cmake'))
    javac=Path(shutil.which('javac')).resolve()
    include=javac.parents[1]/'include'
    run([cmake,'-S','src/native','-B','build/native','-G','Visual Studio 18 2026','-A','Win32','-DJAVA_INCLUDE_DIR='+include.as_posix()], 'build/configure-native.log')
    run([cmake,'--build','build/native','--config','Release'],'build/compile-native.log')

def package():
    out=ROOT/'dist/KEmulator.Lite.v0.9.8.Portable'
    out.mkdir(parents=True,exist_ok=True)
    def copy_changed(source,target):
        source,target=Path(source),Path(target)
        if target.exists() and source.read_bytes()==target.read_bytes():return str(target)
        if target.exists():target.chmod(target.stat().st_mode|stat.S_IWRITE)
        return shutil.copy2(source,target)
    shutil.copytree(ROOT/'vendor/runtime',out,dirs_exist_ok=True,copy_function=copy_changed)
    shutil.copytree(ROOT/'resources/language',out/'language',dirs_exist_ok=True,copy_function=copy_changed)
    (out/'libs').mkdir(exist_ok=True)
    for name in ('jsr75.jar','jsr82.jar','third-party.jar'):
        copy_changed(ROOT/'vendor/libs'/name,out/'libs'/name)
    if not (out/'property.txt').exists():shutil.copy2(ROOT/'resources/property.txt',out/'property.txt')
    for name in ('KEmulator.exe','emulator.dll'):
        shutil.copy2(ROOT/'build/native/bin'/name,out/name)
    for name in ('rms','capture','records','file'):(out/name).mkdir(exist_ok=True)
    entries={}
    for jar in ('build/core-built.jar','vendor/libs/embedded-dependencies.jar'):
        with zipfile.ZipFile(ROOT/jar) as src:
            for n in src.namelist():
                if n in entries:raise RuntimeError('duplicate JAR entry '+n)
                entries[n]=src.read(n)
    for p in (ROOT/'resources/jar').rglob('*'):
        if p.is_file():entries[p.relative_to(ROOT/'resources/jar').as_posix()]=p.read_bytes()
    # Stable zip timestamps and entry order make repeated builds reviewable.
    with zipfile.ZipFile(out/'KEmulator.jar','w',zipfile.ZIP_DEFLATED) as z:
        for name,data in sorted(entries.items()):
            entry=zipfile.ZipInfo(name,(2008,12,5,0,0,0));entry.compress_type=zipfile.ZIP_DEFLATED;z.writestr(entry,data)
    manifest={name:hashlib.sha256((out/name).read_bytes()).hexdigest() for name in ('KEmulator.exe','emulator.dll','KEmulator.jar')}
    (ROOT/'docs/validation/build-manifest.json').write_text(json.dumps(manifest,indent=2),encoding='utf-8')
    print('Portable package: '+str(out))

def main():
    parser=argparse.ArgumentParser();parser.add_argument('--java-only',action='store_true');parser.add_argument('--prepare',action='store_true')
    args=parser.parse_args()
    compile_tools()
    if args.prepare:
        run(['java','-cp','build/tools'+os.pathsep+tool_classpath(),'RecoverSymbols','normalize','reference/KEmulator.jar','build/core-normalized.jar','build/deps-normalized.jar','docs/analysis/symbols.tsv'])
        return
    run(['java','-cp','build/tools'+os.pathsep+tool_classpath(),'RecoverSymbols','dependencies','docs/analysis/symbols.tsv','vendor/libs/embedded-dependencies.jar','build/deps-normalized.jar'])
    compile_java()
    run([sys.executable,'tools/verify_artifacts.py'],'build/verify-structure.log')
    if not args.java_only:
        compile_native()
        package()

if __name__=='__main__': main()
