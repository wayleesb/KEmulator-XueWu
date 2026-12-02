package emulator.custom;

import emulator.Emulator;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.io.Connector;
import javax.microedition.io.InputConnection;
import org.apache.tools.zip.ZipEntry;
import org.apache.tools.zip.ZipFile;

public final class Recovered_0b90e73295e6 {
   public static InputStream __m_a_9131ad99525f(String var0) {
      try {
         if (Emulator.midletJar != null) {
            String var7 = var0;
            if (var0.length() > 0 && var0.startsWith("/")) {
               var7 = var0.substring(1);
            }

            ZipEntry var3;
            ZipFile var8;
            if ((var3 = (var8 = new ZipFile(Emulator.midletJar)).getEntry(var7)) == null) {
               Emulator.getEmulator().getLogStream().println("Custom.jar.getResourceStream: " + var0 + " (null)");
               throw new IOException();
            } else {
               byte[] var4 = new byte[(int)var3.getSize()];
               Emulator.getEmulator().getLogStream().println("Custom.jar.getResourceStream: " + var0 + " (" + var4.length + ")");
               new DataInputStream(var8.getInputStream(var3)).readFully(var4);
               return new ByteArrayInputStream(var4);
            }
         } else {
            File var1;
            if ((var1 = Emulator.getFileFromClassPath(var0)) != null && var1.exists()) {
               byte[] var2 = new byte[(int)var1.length()];
               Emulator.getEmulator().getLogStream().println("Custom.path.getResourceStream: " + var0 + " (" + var1.length() + ")");
               new DataInputStream(new FileInputStream(var1)).readFully(var2);
               return new ByteArrayInputStream(var2);
            } else {
               Emulator.getEmulator().getLogStream().println("Custom.path.getResourceStream: " + var0 + " (null)");
               throw new IOException();
            }
         }
      } catch (Exception var6) {
         Emulator.AntiCrack(var6);
         return "".getClass().getResourceAsStream(var0);
      }
   }

   public static InputStream __m_a_e9667d5e7741(Object var0, String var1) {
      String var10000;
      if (var1.length() > 0 && var1.charAt(0) == '/') {
         var10000 = var1.substring(1);
      } else {
         if (var1.length() > 1 && var1.charAt(0) == '.' && var1.charAt(1) == '/') {
            var1 = var1.substring(2);
         }

         String var2;
         int var3;
         if ((var3 = (var2 = ((Class)var0).getName()).lastIndexOf(46)) < 0) {
            return __m_a_9131ad99525f(var1);
         }

         var10000 = "/" + var2.substring(0, var3 + 1).replace('.', '/') + var1;
      }

      var1 = var10000;
      return __m_a_9131ad99525f(var1);
   }

   public static byte[] __m_a_cadef1a5bcfc(String var0) throws IOException {
      Object var1 = null;
      return __m_a_26473517d71c(var0.indexOf(58) != -1 ? ((InputConnection)Connector.open(var0)).openInputStream() : __m_a_9131ad99525f(var0));
   }

   public static byte[] __m_a_26473517d71c(InputStream var0) throws IOException {
      if (var0 == null) {
         return null;
      } else {
         int var1;
         if ((var1 = var0.available()) <= 0) {
            var1 = 128;
         }

         ByteArrayOutputStream var2 = new ByteArrayOutputStream(var1);
         byte[] var3 = new byte[var1];
         int var4 = 0;

         while((var4 = var0.read(var3)) > 0) {
            var2.write(var3, 0, var4);
         }

         var3 = var2.toByteArray();
         var2.close();
         var0.close();
         return var3;
      }
   }
}
