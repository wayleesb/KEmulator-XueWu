package javax.microedition.io;

import emulator.Emulator;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

final class Recovered_6f42d5486c5b implements HttpConnection {
   HttpURLConnection __f_a_e7889f0ac9b0;
   private boolean __f_a_bbeebd879e1d;
   private String __f_a_388008bbb2ba;

   private void __m_a_a7421bf54c64(String var1) {
      if (this.__f_a_388008bbb2ba.startsWith("http://10.0.0.172")) {
         try {
            String var2 = this.__f_a_388008bbb2ba.substring("http://10.0.0.172".length());
            String var3 = "http://" + var1 + "/";
            int var4;
            if ((var4 = var2.indexOf(47)) != -1) {
               var3 = var3 + var2.substring(var4 + 1);
            }

            Emulator.getEmulator().getLogStream().println("update Connect to: " + var3);
            this.__f_a_e7889f0ac9b0 = (HttpURLConnection)new URL(var3).openConnection();
            this.__f_a_e7889f0ac9b0.setDoInput(true);
            this.__f_a_e7889f0ac9b0.setDoOutput(true);
            return;
         } catch (IOException var5) {
         }
      }
   }

   public Recovered_6f42d5486c5b(String var1) throws IOException {
      this.__f_a_388008bbb2ba = var1;
      this.__f_a_bbeebd879e1d = false;
      Emulator.getEmulator().getLogStream().println("Connect to: " + var1);
      this.__f_a_e7889f0ac9b0 = (HttpURLConnection)new URL(var1).openConnection();
      this.__f_a_e7889f0ac9b0.setDoInput(true);
      this.__f_a_e7889f0ac9b0.setDoOutput(true);
   }

   public final String getURL() {
      return this.__f_a_e7889f0ac9b0.getURL().toString();
   }

   public final String getProtocol() {
      return this.__f_a_e7889f0ac9b0.getURL().getProtocol();
   }

   public final String getHost() {
      return this.__f_a_e7889f0ac9b0.getURL().getHost();
   }

   public final String getFile() {
      return this.__f_a_e7889f0ac9b0.getURL().getFile();
   }

   public final String getRef() {
      return this.__f_a_e7889f0ac9b0.getURL().getRef();
   }

   public final String getQuery() {
      return this.__f_a_e7889f0ac9b0.getURL().getQuery();
   }

   public final int getPort() {
      return this.__f_a_e7889f0ac9b0.getURL().getPort();
   }

   public final String getRequestMethod() {
      return this.__f_a_e7889f0ac9b0 == null ? "GET" : this.__f_a_e7889f0ac9b0.getRequestMethod();
   }

   public final void setRequestMethod(String var1) throws IOException {
      if (this.__f_a_e7889f0ac9b0 != null) {
         this.__f_a_e7889f0ac9b0.setRequestMethod(var1);
      }
   }

   public final String getRequestProperty(String var1) {
      return this.__f_a_e7889f0ac9b0.getRequestProperty(var1);
   }

   public final void setRequestProperty(String var1, String var2) throws IOException {
      if (var1.equalsIgnoreCase("X-Online-Host")) {
         this.__m_a_a7421bf54c64(var2);
      }

      this.__f_a_e7889f0ac9b0.setRequestProperty(var1, var2);
   }

   public final int getResponseCode() throws IOException {
      return this.__f_a_e7889f0ac9b0 == null ? 200 : this.__f_a_e7889f0ac9b0.getResponseCode();
   }

   public final String getResponseMessage() throws IOException {
      return this.__f_a_e7889f0ac9b0 == null ? "OK" : this.__f_a_e7889f0ac9b0.getResponseMessage();
   }

   public final long getExpiration() throws IOException {
      return this.__f_a_e7889f0ac9b0.getExpiration();
   }

   public final long getDate() throws IOException {
      return this.__f_a_e7889f0ac9b0.getDate();
   }

   public final long getLastModified() throws IOException {
      return this.__f_a_e7889f0ac9b0.getLastModified();
   }

   public final String getHeaderField(String var1) throws IOException {
      return this.__f_a_e7889f0ac9b0.getHeaderField(var1);
   }

   public final int getHeaderFieldInt(String var1, int var2) throws IOException {
      return this.__f_a_e7889f0ac9b0.getHeaderFieldInt(var1, var2);
   }

   public final long getHeaderFieldDate(String var1, long var2) throws IOException {
      return this.__f_a_e7889f0ac9b0.getHeaderFieldDate(var1, var2);
   }

   public final String getHeaderField(int var1) throws IOException {
      return this.__f_a_e7889f0ac9b0.getHeaderField(var1);
   }

   public final String getHeaderFieldKey(int var1) throws IOException {
      return this.__f_a_e7889f0ac9b0.getHeaderFieldKey(var1);
   }

   public final void close() throws IOException {
      this.__f_a_bbeebd879e1d = true;
   }

   public final String getType() {
      return this.__f_a_e7889f0ac9b0.getContentType();
   }

   public final String getEncoding() {
      return this.__f_a_e7889f0ac9b0.getContentEncoding();
   }

   public final long getLength() {
      return (long)this.__f_a_e7889f0ac9b0.getContentLength();
   }

   public final DataInputStream openDataInputStream() throws IOException {
      return new DataInputStream(this.openInputStream());
   }

   public final InputStream openInputStream() throws IOException {
      if (this.__f_a_bbeebd879e1d) {
         throw new IOException();
      } else {
         return this.__f_a_e7889f0ac9b0.getInputStream();
      }
   }

   public final DataOutputStream openDataOutputStream() throws IOException {
      return new DataOutputStream(this.openOutputStream());
   }

   public final OutputStream openOutputStream() throws IOException {
      if (this.__f_a_bbeebd879e1d) {
         throw new IOException();
      } else {
         try {
            return this.__f_a_e7889f0ac9b0.getOutputStream();
         } catch (Exception var2) {
            throw new IOException(var2.toString());
         }
      }
   }
}
