import java.util.Random;
import java.io.ByteArrayInputStream;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import javax.microedition.midlet.MIDlet;
import javax.microedition.lcdui.*;
import javax.microedition.lcdui.game.*;
import javax.microedition.rms.*;
import javax.microedition.m3g.Transform;
import emulator.graphics3D.G3DUtils;

/** Runs unchanged inside both original and rebuilt emulators. */
public class BehaviorProbe extends MIDlet {
    private int failures;
    private static void output(String name,String value) { System.out.println("PROBE|"+name+"|"+value); }
    private static int hash(int h,int value) { return (h ^ value)*16777619; }
    private static int pixelHash(Image image) {
        int[] rgb=new int[image.getWidth()*image.getHeight()];
        image.getRGB(rgb,0,image.getWidth(),0,0,image.getWidth(),image.getHeight());
        int h=0x811c9dc5;for(int i=0;i<rgb.length;i++)h=hash(h,rgb[i]);return h;
    }
    private void failure(String name,Throwable error) { failures++;output(name,"ERROR:"+error.getClass().getName()+":"+error.getMessage());error.printStackTrace(); }
    protected void startApp() {
        try { images(); } catch(Throwable e){failure("images",e);}
        try { sprites(); } catch(Throwable e){failure("sprites",e);}
        try { widgets(); } catch(Throwable e){failure("widgets",e);}
        try { records(); } catch(Throwable e){failure("records",e);}
        try { transforms(); } catch(Throwable e){failure("transforms",e);}
        try { matrices(); } catch(Throwable e){failure("matrices",e);}
        try { parser(); } catch(Throwable e){failure("parser",e);}
        try { audio(); } catch(Throwable e){failure("audio",e);}
        try { network(); } catch(Throwable e){failure("network",e);}
        try { render3D(); } catch(Throwable e){failure("render3D",e);}
        errors();
        output("complete",Integer.toString(failures));
        notifyDestroyed();
    }
    private void images() {
        Image target=Image.createImage(67,53);Graphics g=target.getGraphics();
        g.setColor(0x253647);g.fillRect(0,0,67,53);g.setColor(0xf47a19);
        g.drawLine(-3,5,75,40);g.drawRect(2,3,30,20);g.fillRoundRect(21,16,22,17,8,6);
        g.setColor(0x36be7c);g.fillTriangle(5,29,31,45,1,50);g.drawArc(36,2,25,22,35,210);
        int[] colors={0xff000000,0x8000ff00,0x00ff0000,0xffffffff,0xff123456,0x40556677};
        Image source=Image.createRGBImage(colors,3,2,true);
        for(int t=0;t<8;t++)g.drawRegion(source,0,0,3,2,t,45+(t%4)*5,30+(t/4)*7,Graphics.TOP|Graphics.LEFT);
        g.setClip(1,1,64,50);g.translate(2,3);g.drawRGB(colors,0,3,4,4,3,2,true);
        output("images",Integer.toHexString(pixelHash(target))+":"+Integer.toHexString(pixelHash(source))+":"+g.getTranslateX()+":"+g.getTranslateY());
        for(int size=0;size<3;size++) {
            int value=size==0?Font.SIZE_SMALL:(size==1?Font.SIZE_MEDIUM:Font.SIZE_LARGE);
            Font font=Font.getFont(Font.FACE_SYSTEM,Font.STYLE_BOLD|Font.STYLE_ITALIC,value);
            output("font"+size,font.getHeight()+":"+font.getBaselinePosition()+":"+font.stringWidth("KEmulator 0123 中文"));
        }
    }
    private void sprites() {
        int[] rgb={0,0xffff0000,0xff00ff00,0,0xff0000ff,0,0xffffffff,0};
        Image image=Image.createRGBImage(rgb,4,2,true);int h=0x811c9dc5;
        Sprite a=new Sprite(image,2,2),b=new Sprite(image,2,2);a.defineReferencePixel(1,1);
        for(int t=0;t<8;t++)for(int x=-2;x<=3;x++) {
            a.setTransform(t);a.setFrame(t%2);a.setRefPixelPosition(6,7);b.setPosition(x+5,6);
            h=hash(h,a.getX());h=hash(h,a.getY());h=hash(h,a.collidesWith(b,true)?1:0);h=hash(h,a.collidesWith(b,false)?1:0);
        }
        TiledLayer layer=new TiledLayer(4,3,image,2,2);layer.fillCells(0,0,4,3,1);layer.setCell(2,1,2);
        int animated=layer.createAnimatedTile(2);layer.setCell(1,1,animated);layer.setAnimatedTile(animated,1);
        Image out=Image.createImage(12,10);layer.paint(out.getGraphics());h=hash(h,pixelHash(out));
        output("sprites",Integer.toHexString(h)+":"+layer.getAnimatedTile(animated));
    }
    private void widgets() {
        TextBox box=new TextBox("title","abc",20,TextField.ANY);box.insert("123",1);box.delete(2,2);
        List list=new List("list",List.EXCLUSIVE,new String[]{"one","two","three"},null);list.setSelectedIndex(2,true);list.delete(0);list.insert(1,"new",null);
        Gauge gauge=new Gauge("g",true,100,35);gauge.setValue(150);
        output("widgets",box.getString()+":"+box.size()+":"+list.size()+":"+list.getSelectedIndex()+":"+gauge.getValue());
    }
    private void records() throws Exception {
        RecordStore store=RecordStore.openRecordStore("RecoveredProbe",true);
        byte[] first={1,2,3,4};int a=store.addRecord(first,1,2);int b=store.addRecord(new byte[]{9,8,7},0,3);
        store.setRecord(a,new byte[]{5,6,7,8,9},0,5);store.deleteRecord(b);
        RecordEnumeration en=store.enumerateRecords(null,null,false);int h=0x811c9dc5;
        while(en.hasNextElement()){int id=en.nextRecordId();h=hash(h,id);byte[] data=store.getRecord(id);for(int i=0;i<data.length;i++)h=hash(h,data[i]);}
        output("records",store.getNumRecords()+":"+store.getNextRecordID()+":"+store.getSize()+":"+Integer.toHexString(h));
        store.closeRecordStore();store=RecordStore.openRecordStore("RecoveredProbe",false);
        output("reopen",store.getNumRecords()+":"+store.getRecord(a).length+":"+store.getNextRecordID());store.closeRecordStore();
    }
    private void transforms() {
        Transform transform=new Transform();transform.postTranslate(2.5f,-3f,7f);transform.postRotate(33f,1f,2f,3f);transform.postScale(2f,3f,4f);
        float[] values=new float[16];transform.get(values);int h=0x811c9dc5;
        for(int i=0;i<16;i++)h=hash(h,Float.floatToIntBits(values[i]));
        transform.invert();transform.get(values);for(int i=0;i<16;i++)h=hash(h,Float.floatToIntBits(values[i]));
        float[] points={1,2,3,1,4,5,6,1};transform.transform(points);
        for(int i=0;i<points.length;i++)h=hash(h,Float.floatToIntBits(points[i]));output("transforms",Integer.toHexString(h));
    }
    private void matrices() {
        Random random=new Random(987654321L);int h=0x811c9dc5,success=0;
        for(int n=0;n<512;n++) {
            float[] matrix=new float[16];for(int i=0;i<16;i++)matrix[i]=(float)(random.nextInt(2001)-1000)/73f;
            if(n==0)for(int i=0;i<16;i++)matrix[i]=0f;
            boolean ok=G3DUtils.intelSSE_Invert4x4(matrix,0.00001f);if(ok)success++;h=hash(h,ok?1:0);
            for(int i=0;i<16;i++)h=hash(h,Float.floatToIntBits(matrix[i]));
        }
        output("matrices",success+":"+Integer.toHexString(h));
    }
    private void parser() throws Exception {
        Class loader=Class.forName("emulator.graphics3D.m3g.j");Method decode=null;
        Method[] methods=loader.getDeclaredMethods();
        for(int i=0;i<methods.length;i++) {
            Class[] args=methods[i].getParameterTypes();
            if(Modifier.isStatic(methods[i].getModifiers())&&methods[i].getReturnType()==String.class&&args.length==1&&args[0]==java.io.InputStream.class)decode=methods[i];
        }
        if(decode==null)throw new Exception("UTF8 parser not found");decode.setAccessible(true);
        byte[] utf8={(byte)'A',(byte)0xc2,(byte)0xa3,(byte)0xe4,(byte)0xb8,(byte)0xad,0};
        String text=(String)decode.invoke(null,new Object[]{new ByteArrayInputStream(utf8)});int h=0;
        for(int i=0;i<text.length();i++)h=h*31+text.charAt(i);output("parser",Integer.toHexString(h));
    }
    private void audio() throws Exception {
        String[] paths={"/tone.wav","/sample.mid"};String[] types={"audio/x-wav","audio/midi"};
        for(int i=0;i<paths.length;i++) {
            javax.microedition.media.Player p=null;
            try {
                p=javax.microedition.media.Manager.createPlayer(getClass().getResourceAsStream(paths[i]),types[i]);
                String states=Integer.toString(p.getState());p.realize();states+=":"+p.getState();p.prefetch();states+=":"+p.getState();
                javax.microedition.media.control.VolumeControl volume=(javax.microedition.media.control.VolumeControl)p.getControl("VolumeControl");
                int level=volume==null?-1:volume.setLevel(0);p.setLoopCount(1);p.start();p.stop();states+=":"+p.getState();
                p.deallocate();states+=":"+p.getState();p.close();states+=":"+p.getState();
                output("audio"+i,states+":"+level);
            } catch(javax.microedition.media.MediaException unavailable) {
                output("audio"+i,"MediaException:"+unavailable.getMessage());if(p!=null)p.close();
            }
        }
    }
    private void network() throws Exception {
        String port=getAppProperty("Probe-Port");
        javax.microedition.io.HttpConnection c=(javax.microedition.io.HttpConnection)javax.microedition.io.Connector.open("http://127.0.0.1:"+port+"/probe");
        c.setRequestMethod(javax.microedition.io.HttpConnection.GET);int status=c.getResponseCode();
        java.io.InputStream input=c.openInputStream();int h=0,value;
        while((value=input.read())!=-1)h=h*31+value;input.close();
        output("http",status+":"+Integer.toHexString(h)+":"+c.getHeaderField("X-Probe"));c.close();
    }
    private void errors() {
        try {Image.createImage(0,1);output("error-image","NO_ERROR");}catch(Throwable e){output("error-image",e.getClass().getName());}
        try {new TextBox("","abcd",2,TextField.ANY);output("error-text","NO_ERROR");}catch(Throwable e){output("error-text",e.getClass().getName());}
        try {RecordStore.openRecordStore("DoesNotExist",false);output("error-rms","NO_ERROR");}catch(Throwable e){output("error-rms",e.getClass().getName());}
    }
    private void render3D() {
        javax.microedition.m3g.Graphics3D context=javax.microedition.m3g.Graphics3D.getInstance();
        Image target=Image.createImage(64,64);context.bindTarget(target.getGraphics(),true,0);
        try {
            javax.microedition.m3g.Background background=new javax.microedition.m3g.Background();background.setColor(0xff123456);context.clear(background);
            javax.microedition.m3g.Camera camera=new javax.microedition.m3g.Camera();camera.setPerspective(60f,1f,1f,10f);context.setCamera(camera,new Transform());
            javax.microedition.m3g.VertexArray positions=new javax.microedition.m3g.VertexArray(3,3,2);
            positions.set(0,3,new short[]{-1,-1,-3,1,-1,-3,0,1,-3});
            javax.microedition.m3g.VertexBuffer vertices=new javax.microedition.m3g.VertexBuffer();vertices.setPositions(positions,1f,null);vertices.setDefaultColor(0xfff07030);
            javax.microedition.m3g.Appearance appearance=new javax.microedition.m3g.Appearance();
            javax.microedition.m3g.PolygonMode polygon=new javax.microedition.m3g.PolygonMode();polygon.setCulling(javax.microedition.m3g.PolygonMode.CULL_NONE);appearance.setPolygonMode(polygon);
            javax.microedition.m3g.TriangleStripArray indices=new javax.microedition.m3g.TriangleStripArray(0,new int[]{3});
            context.render(vertices,indices,appearance,new Transform());
        } finally {context.releaseTarget();}
        output("render3D",Integer.toHexString(pixelHash(target)));
    }
    protected void pauseApp() {}
    protected void destroyApp(boolean unconditional) {}
}
