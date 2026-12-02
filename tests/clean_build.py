"""Prove the project builds without reference binaries or previous build output."""
from pathlib import Path
import hashlib,json,shutil,subprocess,sys,tempfile,zipfile
ROOT=Path(__file__).resolve().parents[1]
def main():
    clone=Path(tempfile.mkdtemp(prefix='clean-source-build-',dir=ROOT/'build')).resolve()
    assert clone.is_relative_to((ROOT/'build').resolve())
    for name in ('src','resources','vendor','tools','tests'):
        shutil.copytree(ROOT/name,clone/name,ignore=shutil.ignore_patterns('__pycache__','*.pyc'))
    (clone/'docs/analysis').mkdir(parents=True)
    shutil.copy2(ROOT/'docs/analysis/symbols.tsv',clone/'docs/analysis/symbols.tsv')
    assert not (clone/'reference').exists() and not (clone/'build').exists()
    out=ROOT/'docs/validation/clean-build.log'
    with out.open('w',encoding='utf-8') as log:
        result=subprocess.run([sys.executable,str(clone/'tools/build.py')],cwd=clone,stdout=log,stderr=subprocess.STDOUT)
    report={'workspace':str(clone),'reference_directory_present':(clone/'reference').exists(),'exit_code':result.returncode}
    jar=clone/'dist/KEmulator.Lite.v0.9.8.Portable/KEmulator.jar'
    if jar.exists():
        with zipfile.ZipFile(jar) as z:
            report['jar_class_count']=sum(n.endswith('.class') for n in z.namelist())
        report['jar_sha256']=hashlib.sha256(jar.read_bytes()).hexdigest()
    (ROOT/'docs/validation/clean-build.json').write_text(json.dumps(report,indent=2),encoding='utf-8')
    print(json.dumps(report,indent=2))
    if result.returncode:print(out.read_text(encoding='utf-8')[-6000:])
    return result.returncode
if __name__=='__main__':sys.exit(main())
