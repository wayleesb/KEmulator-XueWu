package emulator.custom;

import emulator.Emulator;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import org.apache.tools.zip.ZipEntry;
import org.apache.tools.zip.ZipFile;
import org.objectweb.asm.ClassAdapter;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;

public final class Recovered_c8df9f62fad3 extends ClassLoader {
   public Recovered_c8df9f62fad3(ClassLoader var1) {
      super(var1);
   }

   public final synchronized Class loadClass(String var1, boolean var2) throws ClassNotFoundException {
      Class var3;
      if ((var3 = this.findLoadedClass(var1)) != null) {
         return var3;
      } else if (!Emulator.jarClasses.contains(var1)) {
         try {
            return super.loadClass(var1, var2);
         } catch (ClassNotFoundException var6) {
            Class var5;
            if ((var5 = this.__m_a_406e808cae43(var1)) == null) {
               throw var6;
            } else {
               return var5;
            }
         }
      } else {
         var3 = this.findClass(var1);
         if (var2) {
            this.resolveClass(var3);
         }

         return var3;
      }
   }

   private Class __m_a_406e808cae43(String var1) {
      Class var2 = null;

      try {
         for(int var3 = 0; var3 < Emulator.jarLibrarys.size(); ++var3) {
            ZipFile var4;
            ZipEntry var5;
            if ((var5 = (var4 = new ZipFile((String)Emulator.jarLibrarys.get(var3))).getEntry(var1.replace('.', '/') + ".class")) != null) {
               ClassReader var6 = new ClassReader(var4.getInputStream(var5));
               ClassWriter var7 = new ClassWriter(0);
               ClassAdapter var8 = new ClassAdapter(var7);
               var6.accept(var8, 0);
               byte[] var9 = var7.toByteArray();
               var2 = this.defineClass(var1, var9, 0, var9.length);
            }
         }
      } catch (Exception var10) {
         var10.printStackTrace();
      }

      return var2;
   }

   protected final Class findClass(String var1) throws ClassNotFoundException {
      try {
         Object var3;
         if (Emulator.midletJar == null) {
            File var4;
            if ((var4 = Emulator.getFileFromClassPath(var1.replace('.', '/') + ".class")) == null || !var4.exists()) {
               return super.findClass(var1);
            }

            var3 = new FileInputStream(var4);
         } else {
            ZipEntry var5;
            ZipFile var9;
            if ((var5 = (var9 = new ZipFile(Emulator.midletJar)).getEntry(var1.replace('.', '/') + ".class")) == null) {
               return super.findClass(var1);
            }

            var3 = var9.getInputStream(var5);
         }

         ClassReader var10 = new ClassReader((InputStream)var3);
         ClassWriter var11 = new ClassWriter(0);
         Recovered_15064a194e0b var6 = new Recovered_15064a194e0b(var11, var1);
         var10.accept(var6, 0);
         byte[] var7 = var11.toByteArray();
         return this.defineClass(var1, var7, 0, var7.length);
      } catch (Exception var8) {
         Emulator.AntiCrack(var8);
         var8.printStackTrace();
         return super.findClass(var1);
      }
   }

   public final InputStream getResourceAsStream(String var1) {
      return super.getResourceAsStream(var1);
   }
}
