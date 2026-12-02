package emulator.custom;

import emulator.Emulator;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Iterator;
import org.apache.tools.zip.ZipEntry;
import org.apache.tools.zip.ZipFile;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodNode;

public final class Recovered_ca1ea9ae7e72 {
   public static Hashtable __f_a_95b43b6092b0;

   public static void __m_a_da8c82d5d403() {
      try {
         for(int var0 = 0; var0 < Emulator.jarClasses.size(); ++var0) {
            InputStream var1 = __m_a_9131ad99525f((String)Emulator.jarClasses.get(var0));
            ClassReader var2 = new ClassReader(var1);
            ClassNode var3 = new ClassNode();
            var2.accept(var3, 0);
            var1.close();
            Iterator var5 = var3.methods.iterator();

            while(var5.hasNext()) {
               Recovered_18ddb85a4726 var4 = new Recovered_18ddb85a4726(var3, (MethodNode)var5.next());
               __f_a_95b43b6092b0.put(var4.__m_a_0e30dfc96608(), var4);
            }
         }

         for(int var7 = 0; var7 < Emulator.jarClasses.size(); ++var7) {
            InputStream var8 = __m_a_9131ad99525f((String)Emulator.jarClasses.get(var7));
            ClassReader var9 = new ClassReader(var8);
            ClassWriter var10 = new ClassWriter(0);
            Recovered_8f946cd83d51 var11 = new Recovered_8f946cd83d51(var10);
            var9.accept(var11, 0);
            var8.close();
         }
      } catch (Exception var6) {
         Emulator.AntiCrack(var6);
         var6.printStackTrace();
      }
   }

   private static InputStream __m_a_9131ad99525f(String var0) throws IOException {
      if (Emulator.midletJar == null) {
         File var3;
         return (var3 = Emulator.getFileFromClassPath(var0.replace('.', '/') + ".class")) != null && var3.exists() ? new FileInputStream(var3) : null;
      } else {
         ZipFile var1;
         ZipEntry var2;
         return (var2 = (var1 = new ZipFile(Emulator.midletJar)).getEntry(var0.replace('.', '/') + ".class")) == null ? null : var1.getInputStream(var2);
      }
   }
}
