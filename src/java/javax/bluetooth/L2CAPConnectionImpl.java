package javax.bluetooth;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import javax.microedition.io.Connection;

public class L2CAPConnectionImpl implements L2CAPConnection {
   Socket __f_a_fc4e927ad99d;
   InputStream __f_a_5c929562d03f;
   OutputStream __f_a_a900f94fb5e5;

   protected L2CAPConnectionImpl(Socket var1) throws IOException {
      this.__f_a_fc4e927ad99d = var1;
      this.__f_a_5c929562d03f = var1.getInputStream();
      this.__f_a_a900f94fb5e5 = var1.getOutputStream();
      var1.setReceiveBufferSize(672);
      var1.setSendBufferSize(672);
   }

   public int getTransmitMTU() throws IOException {
      return this.__f_a_fc4e927ad99d.getSendBufferSize();
   }

   public int getReceiveMTU() throws IOException {
      return this.__f_a_fc4e927ad99d.getReceiveBufferSize();
   }

   public void send(byte[] var1) throws IOException {
      this.__f_a_a900f94fb5e5.write(var1, 0, Math.min(672, var1.length));
   }

   public int receive(byte[] var1) throws IOException {
      return this.__f_a_5c929562d03f.read(var1, 0, Math.min(672, var1.length));
   }

   public boolean ready() throws IOException {
      return this.__f_a_5c929562d03f.available() > 0;
   }

   public void close() throws IOException {
      this.__f_a_fc4e927ad99d.close();
   }

   public static Connection open(String var0) throws IOException {
      int var1 = var0.indexOf("://") + 3;
      String var2 = var0.substring(var1, var0.indexOf(":", var1));
      int var3 = var0.indexOf(";");
      String var4 = var0.substring(var0.indexOf(":", var1) + 1, var3 < 0 ? var0.length() : var3);
      return new L2CAPConnectionImpl(new Socket(var2, Integer.parseInt(var4)));
   }
}
