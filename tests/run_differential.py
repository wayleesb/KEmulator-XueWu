"""在隔离便携目录运行同一个 MIDlet，比较原版与源码构建结果。"""
from pathlib import Path
import json,shutil,subprocess,sys,zipfile,hashlib,threading,http.server,io,wave,stat
ROOT=Path(__file__).resolve().parents[1]
BASE=ROOT/'build/differential'
SOURCE=Path(r'C:\Users\Administrator\Desktop\KEmulator.Lite.v0.9.8.Portable')

def compile_probe(port):
    dest=ROOT/'build/probes';dest.mkdir(parents=True,exist_ok=True)
    command=['java','-Dfile.encoding=UTF-8','-jar',str(ROOT/'vendor/tools/ecj-4.6.1.jar'),'-encoding','UTF-8','-source','1.4','-target','1.4','-nowarn','-proc:none',
             '-bootclasspath',str(ROOT/'vendor/runtime/jre/lib/rt.jar'),'-classpath',str(ROOT/'dist/KEmulator.Lite.v0.9.8.Portable/KEmulator.jar'),'-d',str(dest),str(ROOT/'tests/BehaviorProbe.java')]
    subprocess.run(command,check=True)
    jar=dest/'BehaviorProbe.jar'
    manifest='Manifest-Version: 1.0\r\nMIDlet-1: Recovered Probe, , BehaviorProbe\r\nMIDlet-Name: RecoveredProbe\r\nMIDlet-Vendor: Recovery\r\nMIDlet-Version: 1.0\r\nMicroEdition-Configuration: CLDC-1.1\r\nMicroEdition-Profile: MIDP-2.0\r\nProbe-Port: '+str(port)+'\r\n\r\n'
    with zipfile.ZipFile(jar,'w',zipfile.ZIP_DEFLATED) as z:
        z.writestr('META-INF/MANIFEST.MF',manifest)
        for p in dest.glob('*.class'):z.write(p,p.name)
        stream=io.BytesIO()
        with wave.open(stream,'wb') as w:w.setnchannels(1);w.setsampwidth(1);w.setframerate(8000);w.writeframes(bytes([128])*1600)
        z.writestr('tone.wav',stream.getvalue())
        with zipfile.ZipFile(r'C:\Users\Administrator\Desktop\PhantomSpider-128.jar') as game:z.writestr('sample.mid',game.read('sound/instruction.mid'))
    return jar

def prepare(name,source):
    runtime=BASE/name
    if runtime.exists():
        assert runtime.resolve().is_relative_to((ROOT/'build').resolve())
        def remove_readonly(function,path,exc_info):
            target=Path(path).resolve()
            assert target.is_relative_to(runtime.resolve())
            target.chmod(target.stat().st_mode|stat.S_IWRITE)
            function(path)
        shutil.rmtree(runtime,onerror=remove_readonly)
    shutil.copytree(source,runtime,ignore=shutil.ignore_patterns('rms','capture','records','file','log.txt','*.i64'))
    for directory in ('rms','capture','records','file'):(runtime/directory).mkdir()
    return runtime

def run_one(runtime,jar,engine,three):
    cmd=[str(runtime/'jre/bin/java.exe'),'-jar',str(runtime/'KEmulator.jar'),'-jar',str(jar),'-'+engine,'-'+three]
    try:
        result=subprocess.run(cmd,cwd=runtime,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,timeout=60)
        text=result.stdout.decode('utf-8',errors='replace')
    except subprocess.TimeoutExpired as e:
        text=(e.stdout or b'').decode('utf-8',errors='replace')+'\nTIMEOUT'
        (runtime/'probe-output.txt').write_text(text,encoding='utf-8');raise
    (runtime/'probe-output.txt').write_text(text,encoding='utf-8')
    lines=[line.strip() for line in text.splitlines() if line.startswith('PROBE|')]
    if not lines or lines[-1]!='PROBE|complete|0':
        print(text);raise RuntimeError('probe did not complete successfully: '+str(runtime))
    rms={p.relative_to(runtime/'rms').as_posix():hashlib.sha256(p.read_bytes()).hexdigest() for p in (runtime/'rms').rglob('*') if p.is_file()}
    return {'exit_code':result.returncode,'results':lines,'rms':rms}

def main():
    class Fixture(http.server.BaseHTTPRequestHandler):
        def do_GET(self):
            data=b'KEmulator deterministic HTTP fixture';self.send_response(200);self.send_header('Content-Length',str(len(data)));self.send_header('X-Probe','fixed');self.end_headers();self.wfile.write(data)
        def log_message(self,*args):pass
    server=http.server.ThreadingHTTPServer(('127.0.0.1',0),Fixture);threading.Thread(target=server.serve_forever,daemon=True).start()
    BASE.mkdir(parents=True,exist_ok=True);jar=compile_probe(server.server_address[1]);report={};passed=True
    for engine,three in (('awt','lwj'),('swt','lwj'),('awt','wgl'),('swt','wgl')):
        name=engine+'-'+three
        a=run_one(prepare('original-'+name,SOURCE),jar,engine,three)
        b=run_one(prepare('rebuilt-'+name,ROOT/'dist/KEmulator.Lite.v0.9.8.Portable'),jar,engine,three)
        equal=a==b;report[name]={'original':a,'rebuilt':b,'equal':equal};passed &=equal
        print(name+': '+('MATCH' if equal else 'DIFFERENT'),flush=True)
        for line in a['results']:print('  '+line)
        if not equal:print(json.dumps(b,ensure_ascii=False,indent=2))
    p=ROOT/'docs/validation/differential.json';p.parent.mkdir(parents=True,exist_ok=True);p.write_text(json.dumps(report,ensure_ascii=False,indent=2),encoding='utf-8')
    return 0 if passed else 1
if __name__=='__main__':sys.exit(main())
