from pathlib import Path
import json,shutil,subprocess,sys,time
ROOT=Path(__file__).resolve().parents[1]
def main():
    report={};passed=True
    for bundled in (False,True):
        for number,args in enumerate(([],['example.jar'],['a game.jar','-device','SonyEricssonW900i'],['中文 游戏.jar'])):
            results={}
            for version,exe in [('original','reference/KEmulator.exe'),('rebuilt','build/native/bin/KEmulator.exe')]:
                base=ROOT/'build/launcher-check'/f'{version}-{int(bundled)}-{number}'
                base.mkdir(parents=True,exist_ok=True);shutil.copy2(ROOT/exe,base/'KEmulator.exe')
                stub=base/'jre/bin/javaw.exe' if bundled else base/'javaw.exe';stub.parent.mkdir(parents=True,exist_ok=True);shutil.copy2(ROOT/'build/native/bin/FakeJavaw.exe',stub)
                trace=base/'child-trace.bin'
                if trace.exists():trace.unlink()
                process=subprocess.run([str(base/'KEmulator.exe')]+args,cwd=base,timeout=5)
                deadline=time.monotonic()+5
                while not trace.exists() and time.monotonic()<deadline:time.sleep(0.02)
                if not trace.exists():raise RuntimeError('launcher did not start child: '+str(base))
                raw=trace.read_bytes().decode('mbcs');results[version]={'exit_code':process.returncode,'child_trace':raw.replace(str(base),'{ROOT}')}
            same=results['original']==results['rebuilt'];passed &=same
            report[f'bundled={bundled},arguments={number}']={'equal':same,**results}
    out=ROOT/'docs/validation/launcher.json';out.write_text(json.dumps(report,ensure_ascii=False,indent=2),encoding='utf-8')
    print('Launcher: '+str(sum(x['equal'] for x in report.values()))+'/'+str(len(report))+' matched')
    return 0 if passed else 1
if __name__=='__main__':sys.exit(main())
