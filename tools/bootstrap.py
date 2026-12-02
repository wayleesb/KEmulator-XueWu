"""固定参考包、第三方依赖和离线构建工具；不会改写参考目录。"""
from pathlib import Path
import hashlib, json, shutil, urllib.request, zipfile
from classfile import inspect

ROOT = Path(__file__).resolve().parents[1]
SOURCE = Path(r'C:\Users\Administrator\Desktop\KEmulator.Lite.v0.9.8.Portable')
CACHE = Path(r'C:\Users\Administrator\AppData\Local\Temp\KEmulator-analysis-u1lr1lyp')

def digest(p):
    return hashlib.sha256(p.read_bytes()).hexdigest()

def main():
    for name in ('reference', 'vendor/tools', 'vendor/runtime', 'vendor/libs', 'resources', 'docs/analysis', 'build', 'src/java', 'src/native', 'tests'):
        (ROOT/name).mkdir(parents=True, exist_ok=True)
    baseline = {}
    for p in SOURCE.rglob('*'):
        if p.is_file():
            baseline[p.relative_to(SOURCE).as_posix()] = {'size': p.stat().st_size, 'sha256': digest(p)}
    (ROOT/'reference/manifest.json').write_text(json.dumps(baseline, ensure_ascii=False, indent=2), encoding='utf-8')
    for name in ('KEmulator.jar', 'KEmulator.exe', 'emulator.dll', 'property.txt'):
        shutil.copy2(SOURCE/name, ROOT/'reference'/name)
    shutil.copytree(SOURCE/'jre', ROOT/'vendor/runtime/jre', dirs_exist_ok=True)
    shutil.copytree(SOURCE/'libs', ROOT/'vendor/libs', dirs_exist_ok=True)
    shutil.copytree(SOURCE/'language', ROOT/'resources/language', dirs_exist_ok=True)
    shutil.copy2(SOURCE/'property.txt', ROOT/'resources/property.txt')
    for p in SOURCE.glob('*.dll'):
        if p.name != 'emulator.dll':
            shutil.copy2(p, ROOT/'vendor/runtime'/p.name)
    with zipfile.ZipFile(SOURCE/'KEmulator.jar') as z:
        core = [n for n in z.namelist() if n.endswith('.class') and n.startswith(('emulator/', 'javax/', 'com/', 'network/'))]
        deps = [n for n in z.namelist() if n.endswith('.class') and n not in core]
        with zipfile.ZipFile(ROOT/'vendor/libs/embedded-dependencies.jar', 'w', zipfile.ZIP_DEFLATED) as out:
            for n in deps:
                out.writestr(n, z.read(n))
        for n in z.namelist():
            if n.endswith('/') or n.endswith('.class'):
                continue
            p = ROOT/'resources/jar'/n
            p.parent.mkdir(parents=True, exist_ok=True)
            p.write_bytes(z.read(n))
        (ROOT/'reference/core-classes.json').write_text(json.dumps(core, indent=2), encoding='utf-8')
        (ROOT/'resources/abi-core.json').write_text(json.dumps({n:inspect(z.read(n)) for n in core},indent=2),encoding='utf-8')
    urls = {
        'cfr-0.152.jar': 'https://www.benf.org/other/cfr/cfr-0.152.jar',
        'ecj-4.6.1.jar': 'https://archive.eclipse.org/eclipse/downloads/drops4/R-4.6.1-201609071200/ecj-4.6.1.jar',
        'asm-9.7.1.jar': 'https://repo.maven.apache.org/maven2/org/ow2/asm/asm/9.7.1/asm-9.7.1.jar',
        'asm-tree-9.7.1.jar': 'https://repo.maven.apache.org/maven2/org/ow2/asm/asm-tree/9.7.1/asm-tree-9.7.1.jar',
        'asm-commons-9.7.1.jar': 'https://repo.maven.apache.org/maven2/org/ow2/asm/asm-commons/9.7.1/asm-commons-9.7.1.jar',
    }
    lock = {}
    for name, url in urls.items():
        p = ROOT/'vendor/tools'/name
        if not p.exists():
            if (CACHE/name).exists():
                shutil.copy2(CACHE/name, p)
            else:
                urllib.request.urlretrieve(url, p)
        lock[name] = {'url': url, 'sha256': digest(p)}
    (ROOT/'vendor/tools/lock.json').write_text(json.dumps(lock, indent=2), encoding='utf-8')
    print(json.dumps({'core_classes': len(core), 'dependency_classes': len(deps), 'root': str(ROOT)}))

if __name__ == '__main__':
    main()
