from pathlib import Path
import difflib,json,re,subprocess,sys
ROOT=Path(__file__).resolve().parents[1]
def main():
    reports={}
    for name,dll in [('original','reference/emulator.dll'),('rebuilt','build/native/bin/emulator.dll')]:
        r=subprocess.run([str(ROOT/'build/native/bin/NativeContract.exe'),str(ROOT/dll)],capture_output=True,timeout=25)
        raw=r.stdout.decode(errors='replace').splitlines()
        trace=[m.group(0) for line in raw if (m:=re.search(r'(?:REG|AVI)\|.*',line))]
        reports[name]={'exit_code':r.returncode,'trace':trace,'raw_trace':raw,'stderr':r.stderr.decode(errors='replace')}
    equal=reports['original']['exit_code']==reports['rebuilt']['exit_code']==0 and reports['original']['trace']==reports['rebuilt']['trace']
    reports['contract_equal']=equal
    reports['note']='The original DLL may print an uninitialized diagnostic prefix on AVI open failure. Raw output is retained; structured API calls and results are compared.'
    p=ROOT/'docs/validation/native-contract.json';p.parent.mkdir(parents=True,exist_ok=True);p.write_text(json.dumps(reports,indent=2),encoding='utf-8')
    print('Native JNI contract: '+('MATCH' if equal else 'DIFFERENT'))
    if not equal:print('\n'.join(difflib.unified_diff(reports['original']['trace'],reports['rebuilt']['trace'])))
    return 0 if equal else 1
if __name__=='__main__':sys.exit(main())
