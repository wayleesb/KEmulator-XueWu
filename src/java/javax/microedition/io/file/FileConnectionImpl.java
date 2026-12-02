package javax.microedition.io.file;

import emulator.Emulator;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;

public class FileConnectionImpl implements FileConnection {
   private String __f_a_388008bbb2ba;
   private String __f_b_388008bbb2ba;
   private File __f_a_f0e5dd922689;
   private boolean __f_a_bbeebd879e1d;
   private static String __f_c_388008bbb2ba = Emulator.getAbsolutePath() + "/file/" + "root/";
   private boolean __f_b_bbeebd879e1d;
   private String __f_d_388008bbb2ba;

   public FileConnectionImpl(String var1) {
      this.__f_a_388008bbb2ba = var1;
      this.__f_a_bbeebd879e1d = false;
      File var2;
      if (!(var2 = new File(__f_c_388008bbb2ba)).exists() || var2.isFile()) {
         var2.mkdirs();
      }

      var1 = var1.replaceFirst("localhost", "");
      this.__f_b_388008bbb2ba = Emulator.getAbsolutePath() + "/file/" + var1.substring("file://".length());
      this.__f_a_f0e5dd922689 = new File(this.__f_b_388008bbb2ba);
   }

   public long availableSize() {
      return 100000000L;
   }

   public boolean canRead() {
      return true;
   }

   public boolean canWrite() {
      return true;
   }

   public void create() throws IOException {
      if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else if (!this.__f_a_f0e5dd922689.exists() && !this.__f_a_f0e5dd922689.isDirectory()) {
         this.__f_a_f0e5dd922689.createNewFile();
      } else {
         throw new IOException();
      }
   }

   public void delete() throws IOException {
      if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else if (this.__f_a_f0e5dd922689.exists() && !this.__f_a_f0e5dd922689.isDirectory()) {
         this.__f_a_f0e5dd922689.delete();
      } else {
         throw new IOException();
      }
   }

   public long directorySize(boolean var1) throws IOException {
      if (this.__f_a_f0e5dd922689.isFile()) {
         throw new IOException();
      } else if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else {
         return (long)this.__m_a_2fd32dc12093(var1);
      }
   }

   private int __m_a_2fd32dc12093(boolean var1) {
      int var2 = 0;
      if (this.__f_a_f0e5dd922689.isDirectory()) {
         File[] var3 = this.__f_a_f0e5dd922689.listFiles();

         for(int var4 = 0; var4 < var3.length; ++var4) {
            int var10000;
            if (var3[var4].isFile()) {
               var10000 = (int)((long)var2 + var3[var4].length());
            } else {
               if (!var1) {
                  continue;
               }

               var10000 = var2 + this.__m_a_2fd32dc12093(true);
            }

            var2 = var10000;
         }
      }

      return var2;
   }

   public boolean exists() {
      if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else {
         return this.__f_a_f0e5dd922689.exists();
      }
   }

   public long fileSize() throws IOException {
      if (this.__f_a_f0e5dd922689.isDirectory()) {
         throw new IOException();
      } else if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else {
         return this.__f_a_f0e5dd922689.length();
      }
   }

   public String getName() {
      return this.__f_a_f0e5dd922689.getName();
   }

   public String getPath() {
      return this.__f_a_388008bbb2ba.replaceFirst("localhost", "").substring("file://".length());
   }

   public String getURL() {
      return this.__f_a_388008bbb2ba;
   }

   public boolean isDirectory() {
      if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else {
         return this.__f_a_f0e5dd922689.isDirectory();
      }
   }

   public boolean isHidden() {
      if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else {
         return this.__f_a_f0e5dd922689.isHidden();
      }
   }

   public boolean isOpen() {
      return !this.__f_a_bbeebd879e1d;
   }

   public long lastModified() {
      if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else {
         return this.__f_a_f0e5dd922689.lastModified();
      }
   }

   public Enumeration list() throws IOException {
      if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else if (this.__f_a_f0e5dd922689.exists() && !this.__f_a_f0e5dd922689.isFile()) {
         File[] var1;
         return (var1 = this.__f_a_f0e5dd922689.listFiles()) != null ? new Recovered_bbc010ddd490(this, var1) : null;
      } else {
         throw new IOException();
      }
   }

   public Enumeration list(String var1, boolean var2) throws IOException {
      if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else if (this.__f_a_f0e5dd922689.exists() && !this.__f_a_f0e5dd922689.isFile()) {
         File[] var3;
         return (var3 = this.__f_a_f0e5dd922689.listFiles(new Recovered_9c0b06457b92(this))) != null ? new Recovered_770a38dfbdc7(this, var3) : null;
      } else {
         throw new IOException();
      }
   }

   public void mkdir() throws IOException {
      if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else if (!this.__f_a_f0e5dd922689.exists() && !this.__f_a_f0e5dd922689.isFile()) {
         this.__f_a_f0e5dd922689.mkdir();
      } else {
         throw new IOException();
      }
   }

   public DataInputStream openDataInputStream() throws IOException {
      if (this.__f_a_f0e5dd922689.exists() && !this.__f_a_f0e5dd922689.isDirectory()) {
         return new DataInputStream(new FileInputStream(this.__f_a_f0e5dd922689));
      } else {
         throw new IOException();
      }
   }

   public DataOutputStream openDataOutputStream() throws IOException {
      if (this.__f_a_f0e5dd922689.exists() && !this.__f_a_f0e5dd922689.isDirectory()) {
         return new DataOutputStream(new FileOutputStream(this.__f_a_f0e5dd922689));
      } else {
         throw new IOException();
      }
   }

   public InputStream openInputStream() throws IOException {
      if (this.__f_a_f0e5dd922689.exists() && !this.__f_a_f0e5dd922689.isDirectory()) {
         return new FileInputStream(this.__f_a_f0e5dd922689);
      } else {
         throw new IOException();
      }
   }

   public OutputStream openOutputStream() throws IOException {
      if (this.__f_a_f0e5dd922689.exists() && !this.__f_a_f0e5dd922689.isDirectory()) {
         return new FileOutputStream(this.__f_a_f0e5dd922689);
      } else {
         throw new IOException();
      }
   }

   public OutputStream openOutputStream(long var1) throws IOException {
      if (this.__f_a_f0e5dd922689.exists() && !this.__f_a_f0e5dd922689.isDirectory()) {
         FileInputStream var3 = new FileInputStream(this.__f_a_f0e5dd922689);
         byte[] var4 = new byte[(int)Math.min(var1, (long)var3.available())];
         var3.read(var4);
         FileOutputStream var5;
         (var5 = new FileOutputStream(this.__f_a_f0e5dd922689)).write(var4);
         var5.flush();
         return var5;
      } else {
         throw new IOException();
      }
   }

   public void rename(String var1) throws IOException {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else {
         File var2 = new File(this.__f_a_f0e5dd922689.getParent() + "//" + var1);
         this.__f_a_f0e5dd922689.renameTo(var2);
      }
   }

   public void setFileConnection(String var1) throws IOException {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else {
         File var2;
         if (!(var2 = new File(this.__f_a_f0e5dd922689.getParent() + "//" + var1)).exists()) {
            throw new IllegalArgumentException();
         } else {
            this.__f_a_388008bbb2ba = "file://" + var2.getAbsolutePath().substring(__f_c_388008bbb2ba.length());
            this.__f_a_bbeebd879e1d = false;
            this.__f_b_388008bbb2ba = var2.getAbsolutePath();
            this.__f_a_f0e5dd922689 = new File(this.__f_b_388008bbb2ba);
         }
      }
   }

   public void setHidden(boolean var1) throws IOException {
      if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else if (!this.__f_a_f0e5dd922689.exists()) {
         throw new IOException();
      }
   }

   public void setReadable(boolean var1) throws IOException {
   }

   public void setWritable(boolean var1) throws IOException {
   }

   public long totalSize() {
      return 100000000L;
   }

   public void truncate(long var1) throws IOException {
      if (this.__f_a_bbeebd879e1d) {
         throw new ConnectionClosedException();
      } else if (this.__f_a_f0e5dd922689.exists() && !this.__f_a_f0e5dd922689.isDirectory()) {
         FileInputStream var3 = new FileInputStream(this.__f_a_f0e5dd922689);
         byte[] var4 = new byte[(int)Math.min(var1, (long)var3.available())];
         var3.read(var4);
         var3.close();
         FileOutputStream var5;
         (var5 = new FileOutputStream(this.__f_a_f0e5dd922689)).write(var4);
         var5.flush();
         var5.close();
      } else {
         throw new IOException();
      }
   }

   public long usedSize() {
      return 1000000L;
   }

   public void close() throws IOException {
      this.__f_a_bbeebd879e1d = true;
   }

   static boolean __m_a_2226d6604364(FileConnectionImpl var0) {
      return var0.__f_b_bbeebd879e1d;
   }

   static String __m_a_41a1bad347e8(FileConnectionImpl var0) {
      return var0.__f_d_388008bbb2ba;
   }
}
