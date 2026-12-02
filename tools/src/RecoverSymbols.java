import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.zip.*;

/** 可逆恢复 JVM 合法、Java 源码不合法的混淆名称。运行时恢复原始 ABI。 */
public final class RecoverSymbols {
    static final Map<String, ClassNode> classes = new TreeMap<>();
    static final Map<String, String> classMap = new TreeMap<>();
    static final Map<String, String> reverseClassMap = new HashMap<>();
    static final Map<String, String> reverseMembers = new HashMap<>();
    static boolean core(String name) {
        return name.startsWith("emulator/") || name.startsWith("javax/") || name.startsWith("com/") || name.startsWith("network/");
    }
    static String hash(String text) {
        try {
            byte[] b = MessageDigest.getInstance("SHA-256").digest(text.getBytes(StandardCharsets.UTF_8));
            StringBuilder s = new StringBuilder();
            for (int i=0;i<6;i++) s.append(String.format("%02x",b[i]&255));
            return s.toString();
        } catch (Exception e) { throw new IllegalStateException(e); }
    }
    static boolean shortName(String s) { return s.matches("[a-zA-Z]{1,2}"); }
    static String member(boolean method,String name,String desc) {
        return shortName(name) ? (method?"__m_":"__f_")+name+"_"+hash(desc) : name;
    }
    static void load(Path jar) throws IOException {
        try (ZipFile z=new ZipFile(jar.toFile())) {
            for (Enumeration<? extends ZipEntry> e=z.entries();e.hasMoreElements();) {
                ZipEntry entry=e.nextElement();
                if (!entry.getName().endsWith(".class")) continue;
                ClassNode node=new ClassNode();
                new ClassReader(z.getInputStream(entry)).accept(node,0);
                classes.put(node.name,node);
            }
        }
        for (String name:classes.keySet()) {
            String simple=name.substring(name.lastIndexOf('/')+1);
            String mapped=shortName(simple) ? name.substring(0,name.lastIndexOf('/')+1)+"Recovered_"+hash(name) : name;
            classMap.put(name,mapped); reverseClassMap.put(mapped,name);
        }
        for (ClassNode n:classes.values()) {
            for (FieldNode f:n.fields) reverseMembers.put(member(false,f.name,f.desc),f.name);
            for (MethodNode m:n.methods) reverseMembers.put(member(true,m.name,m.desc),m.name);
        }
    }
    static void loadMapping(Path path) throws IOException {
        for(String line:Files.readAllLines(path,StandardCharsets.UTF_8)) {
            String[] p=line.split("\t");
            if(p[0].equals("CLASS")) {
                ClassNode node=new ClassNode();node.name=p[1];classes.put(p[1],node);
                classMap.put(p[1],p[2]);reverseClassMap.put(p[2],p[1]);
            } else if(p[0].equals("FIELD")) {
                classes.get(p[1]).fields.add(new FieldNode(0,p[2],p[3],null,null));reverseMembers.put(p[4],p[2]);
            } else if(p[0].equals("METHOD")) {
                classes.get(p[1]).methods.add(new MethodNode(0,p[2],p[3],null,null));reverseMembers.put(p[4],p[2]);
            }
        }
    }
    static Remapper remapper(final boolean inverse) {
        return new Remapper() {
            public String map(String name) { return (inverse?reverseClassMap:classMap).getOrDefault(name,name); }
            public String mapFieldName(String owner,String name,String descriptor) {
                return inverse ? (reverseClassMap.containsKey(owner)?reverseMembers.getOrDefault(name,name):name)
                    : (classes.containsKey(owner)?member(false,name,descriptor):name);
            }
            public String mapMethodName(String owner,String name,String descriptor) {
                return inverse ? (reverseClassMap.containsKey(owner)?reverseMembers.getOrDefault(name,name):name)
                    : (classes.containsKey(owner)?member(true,name,descriptor):name);
            }
        };
    }
    static void writeClass(ZipOutputStream out,byte[] bytes,Remapper remap,Set<String> names) throws IOException {
        ClassReader reader=new ClassReader(bytes);
        ClassWriter writer=new ClassWriter(0);
        // A JVM class may have no constructors. javac/ecj must create a default
        // constructor for its Java source representation; omit that artifact.
        String originalName=reverseClassMap.get(reader.getClassName());
        ClassNode original=originalName==null ? null : classes.get(originalName);
        boolean noOriginalConstructor=original!=null && original.methods.stream().noneMatch(m->m.name.equals("<init>"));
        ClassVisitor filtered=new ClassVisitor(Opcodes.ASM9,writer) {
            public MethodVisitor visitMethod(int access,String name,String desc,String signature,String[] exceptions) {
                if(noOriginalConstructor && name.equals("<init>") && desc.equals("()V"))return null;
                return super.visitMethod(access,name,desc,signature,exceptions);
            }
        };
        reader.accept(new ClassRemapper(filtered,remap),0);
        String target=remap.mapType(reader.getClassName())+".class";
        if(!names.add(target))throw new IOException("Duplicate entry: "+target);
        ZipEntry e=new ZipEntry(target);e.setTime(0);out.putNextEntry(e);out.write(writer.toByteArray());out.closeEntry();
    }
    public static void main(String[] args) throws Exception {
        // normalize reference.jar core-normalized.jar deps-normalized.jar mapping.tsv
        // restore symbols.tsv compiled-directory output.jar (no original code)
        if(args[0].equals("normalize"))load(Paths.get(args[1]));else loadMapping(Paths.get(args[1]));
        if(args[0].equals("normalize")) {
            try (ZipFile original=new ZipFile(args[1]);
                 ZipOutputStream own=new ZipOutputStream(Files.newOutputStream(Paths.get(args[2])));
                 ZipOutputStream deps=new ZipOutputStream(Files.newOutputStream(Paths.get(args[3])));
                 PrintWriter mapping=new PrintWriter(args[4],"UTF-8")) {
                Set<String> names=new HashSet<>();
                for (ClassNode n:classes.values()) {
                    writeClass(core(n.name)?own:deps, original.getInputStream(original.getEntry(n.name+".class")).readAllBytes(),remapper(false),names);
                    mapping.println("CLASS\t"+n.name+"\t"+classMap.get(n.name));
                    for(FieldNode f:n.fields)mapping.println("FIELD\t"+n.name+"\t"+f.name+"\t"+f.desc+"\t"+member(false,f.name,f.desc));
                    for(MethodNode m:n.methods)mapping.println("METHOD\t"+n.name+"\t"+m.name+"\t"+m.desc+"\t"+member(true,m.name,m.desc));
                }
            }
        } else if(args[0].equals("dependencies")) {
            try(ZipFile input=new ZipFile(args[2]);ZipOutputStream out=new ZipOutputStream(Files.newOutputStream(Paths.get(args[3])))) {
                Set<String> names=new HashSet<>();
                for(Enumeration<? extends ZipEntry> es=input.entries();es.hasMoreElements();) {
                    ZipEntry entry=es.nextElement();
                    if(entry.getName().endsWith(".class"))writeClass(out,input.getInputStream(entry).readAllBytes(),remapper(false),names);
                }
            }
        } else if(args[0].equals("restore")) {
            Path dir=Paths.get(args[2]);
            try (ZipOutputStream out=new ZipOutputStream(Files.newOutputStream(Paths.get(args[3])))) {
                Set<String> names=new HashSet<>();
                List<Path> paths=new ArrayList<>();
                try(var walk=Files.walk(dir)){walk.filter(p->p.toString().endsWith(".class")).forEach(paths::add);}
                Collections.sort(paths);
                for(Path p:paths)writeClass(out,Files.readAllBytes(p),remapper(true),names);
            }
        } else throw new IllegalArgumentException(args[0]);
    }
}
