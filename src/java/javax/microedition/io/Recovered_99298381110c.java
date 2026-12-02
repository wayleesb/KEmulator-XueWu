package javax.microedition.io;

import emulator.Emulator;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

final class Recovered_99298381110c implements SocketConnection {
   Socket __f_a_fc4e927ad99d;

   public Recovered_99298381110c(String var1) throws IOException {
      Emulator.getEmulator().getLogStream().println("SocketConnection: " + var1);
      int var2 = var1.indexOf("://") + 3;
      int var3 = var1.lastIndexOf(":") + 1;
      String var4 = var1.substring(var2, var3 - 1);
      int var5 = Integer.parseInt(var1.substring(var3));
      Emulator.getEmulator().getLogStream().println("host:" + var4);
      Emulator.getEmulator().getLogStream().println("port:" + var5);
      this.__f_a_fc4e927ad99d = new Socket(var4, var5);
   }

   public final String getAddress() throws IOException {
      return this.__f_a_fc4e927ad99d.getInetAddress().getHostAddress();
   }

   public final String getLocalAddress() throws IOException {
      return this.__f_a_fc4e927ad99d.getLocalAddress().getHostAddress();
   }

   public final int getLocalPort() throws IOException {
      return this.__f_a_fc4e927ad99d.getLocalPort();
   }

   public final int getPort() throws IOException {
      return this.__f_a_fc4e927ad99d.getPort();
   }

   public final int getSocketOption(byte var1) throws IllegalArgumentException, IOException {
      switch(var1) {
         case 0:
            if (this.__f_a_fc4e927ad99d.getTcpNoDelay()) {
               return 1;
            }

            return 0;
         case 1:
            return this.__f_a_fc4e927ad99d.getSoLinger();
         case 2:
            if (this.__f_a_fc4e927ad99d.getKeepAlive()) {
               return 1;
            }

            return 0;
         case 3:
            return this.__f_a_fc4e927ad99d.getReceiveBufferSize();
         case 4:
            return this.__f_a_fc4e927ad99d.getSendBufferSize();
         default:
            throw new IllegalArgumentException();
      }
   }

   public final void setSocketOption(byte var1, int var2) throws IllegalArgumentException, IOException {
      switch(var1) {
         case 0:
            this.__f_a_fc4e927ad99d.setTcpNoDelay(var2 != 0);
            return;
         case 1:
            this.__f_a_fc4e927ad99d.setSoLinger(var2 != 0, var2);
            return;
         case 2:
            this.__f_a_fc4e927ad99d.setKeepAlive(var2 != 0);
            return;
         case 3:
            this.__f_a_fc4e927ad99d.setReceiveBufferSize(var2);
            return;
         case 4:
            this.__f_a_fc4e927ad99d.setSendBufferSize(var2);
            return;
         default:
            throw new IllegalArgumentException();
      }
   }

   public final void close() throws IOException {
      this.__f_a_fc4e927ad99d.close();
   }

   public final DataInputStream openDataInputStream() throws IOException {
      return new DataInputStream(this.openInputStream());
   }

   public final InputStream openInputStream() throws IOException {
      return this.__f_a_fc4e927ad99d.getInputStream();
   }

   public final DataOutputStream openDataOutputStream() throws IOException {
      return new DataOutputStream(this.openOutputStream());
   }

   public final OutputStream openOutputStream() throws IOException {
      return this.__f_a_fc4e927ad99d.getOutputStream();
   }
}
