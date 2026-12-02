package javax.microedition.io;

import com.sun.cdc.io.ConnectionBaseInterface;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.file.FileConnectionImpl;
import javax.wireless.messaging.MessageConnectionImpl;

public class Connector {
   public static final int READ = 1;
   public static final int WRITE = 2;
   public static final int READ_WRITE = 3;

   private Connector() {
   }

   public static Connection open(String var0) throws IOException {
      return open(var0, 3);
   }

   public static Connection open(String var0, int var1) throws IOException {
      return open(var0, var1, false);
   }

   public static Connection open(String var0, int var1, boolean var2) throws IOException {
      if (var0.startsWith("http://")) {
         return new Recovered_6f42d5486c5b(var0);
      } else if (var0.startsWith("socket://")) {
         return new Recovered_99298381110c(var0);
      } else if (var0.startsWith("resource://")) {
         return new Recovered_55216a36e3fa(var0);
      } else if (var0.startsWith("sms://")) {
         return new MessageConnectionImpl(var0);
      } else if (var0.startsWith("file://")) {
         return new FileConnectionImpl(var0);
      } else {
         Connection var3 = null;

         try {
            var3 = ((ConnectionBaseInterface)Class.forName("com.sun.cdc.io.j2me." + var0.substring(0, var0.indexOf(58)) + ".Protocol").newInstance())
               .openPrim(var0.substring(var0.indexOf(58) + 1), var1, var2);
         } catch (Exception var7) {
         }

         return var3;
      }
   }

   public static DataInputStream openDataInputStream(String var0) throws IOException {
      InputConnection var1 = (InputConnection)open(var0, 1);

      DataInputStream var2;
      try {
         var2 = var1.openDataInputStream();
      } finally {
         var1.close();
      }

      return var2;
   }

   public static DataOutputStream openDataOutputStream(String var0) throws IOException {
      OutputConnection var1 = (OutputConnection)open(var0, 2);

      DataOutputStream var2;
      try {
         var2 = var1.openDataOutputStream();
      } finally {
         var1.close();
      }

      return var2;
   }

   public static InputStream openInputStream(String var0) throws IOException {
      return openDataInputStream(var0);
   }

   public static OutputStream openOutputStream(String var0) throws IOException {
      return openDataOutputStream(var0);
   }
}
