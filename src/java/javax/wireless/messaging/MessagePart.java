package javax.wireless.messaging;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class MessagePart {
   static int __f_a_a83dd0ccbffe = 30720;
   byte[] __f_a_1be31765b9ea;
   String __f_a_388008bbb2ba;
   String __f_b_388008bbb2ba;
   String __f_c_388008bbb2ba;
   String __f_d_388008bbb2ba;

   final void __m_a_90c69103dbe5(byte[] var1, int var2, int var3, String var4, String var5, String var6, String var7) throws SizeExceededException {
      if (var3 > __f_a_a83dd0ccbffe) {
         throw new SizeExceededException("InputStream data exceeds " + __f_a_a83dd0ccbffe + " byte MessagePart size limit");
      } else if (var4 == null) {
         throw new IllegalArgumentException("mimeType must be specified");
      } else {
         __m_a_a7421bf54c64(var5);
         __m_b_a7421bf54c64(var6);
         if (var3 < 0) {
            throw new IllegalArgumentException("length must be >= 0");
         } else if (var1 != null && var2 + var3 > var1.length) {
            throw new IllegalArgumentException("offset + length exceeds contents length");
         } else if (var2 < 0) {
            throw new IllegalArgumentException("offset must be >= 0");
         } else {
            if (var1 != null) {
               this.__f_a_1be31765b9ea = new byte[var3];
               System.arraycopy(var1, var2, this.__f_a_1be31765b9ea, 0, var3);
            }

            this.__f_d_388008bbb2ba = var4;
            this.__f_a_388008bbb2ba = var5;
            this.__f_b_388008bbb2ba = var6;
            this.__f_c_388008bbb2ba = var7;
         }
      }
   }

   public MessagePart(byte[] var1, int var2, int var3, String var4, String var5, String var6, String var7) throws SizeExceededException {
      this.__m_a_90c69103dbe5(var1, var2, var3, var4, var5, var6, var7);
   }

   public MessagePart(byte[] var1, String var2, String var3, String var4, String var5) throws SizeExceededException {
      this.__m_a_90c69103dbe5(var1, 0, var1 == null ? 0 : var1.length, var2, var3, var4, var5);
   }

   public MessagePart(InputStream var1, String var2, String var3, String var4, String var5) throws IOException, SizeExceededException {
      byte[] var6 = new byte[0];
      if (var1 != null) {
         ByteArrayOutputStream var7 = new ByteArrayOutputStream();
         byte[] var8 = new byte[2048];
         int var9 = 0;

         while((var9 = var1.read(var8)) != -1) {
            var7.write(var8, 0, var9);
         }

         var6 = var7.toByteArray();
      }

      this.__m_a_90c69103dbe5(var6, 0, var6.length, var2, var3, var4, var5);
   }

   public byte[] getContent() {
      if (this.__f_a_1be31765b9ea == null) {
         return null;
      } else {
         byte[] var1 = new byte[this.__f_a_1be31765b9ea.length];
         System.arraycopy(this.__f_a_1be31765b9ea, 0, var1, 0, this.__f_a_1be31765b9ea.length);
         return var1;
      }
   }

   public InputStream getContentAsStream() {
      return this.__f_a_1be31765b9ea == null ? new ByteArrayInputStream(new byte[0]) : new ByteArrayInputStream(this.__f_a_1be31765b9ea);
   }

   public String getContentID() {
      return this.__f_a_388008bbb2ba;
   }

   public String getContentLocation() {
      return this.__f_b_388008bbb2ba;
   }

   public String getEncoding() {
      return this.__f_c_388008bbb2ba;
   }

   public int getLength() {
      return this.__f_a_1be31765b9ea == null ? 0 : this.__f_a_1be31765b9ea.length;
   }

   public String getMIMEType() {
      return this.__f_d_388008bbb2ba;
   }

   static void __m_a_a7421bf54c64(String var0) throws IllegalArgumentException {
      if (var0 == null) {
         throw new IllegalArgumentException("contentId must be specified");
      } else if (var0.length() > 100) {
         throw new IllegalArgumentException("contentId exceeds 100 char limit");
      } else if (__m_a_eef0755b5b4f(var0)) {
         throw new IllegalArgumentException("contentId must not contain non-US-ASCII characters");
      }
   }

   static void __m_b_a7421bf54c64(String var0) throws IllegalArgumentException {
      if (var0 != null) {
         if (__m_a_eef0755b5b4f(var0)) {
            throw new IllegalArgumentException("contentLocation must not contain non-US-ASCII characters");
         }

         if (var0.length() > 100) {
            throw new IllegalArgumentException("contentLocation exceeds 100 char limit");
         }
      }
   }

   static boolean __m_a_eef0755b5b4f(String var0) {
      int var1 = var0.length();

      for(int var2 = 0; var2 < var1; ++var2) {
         char var3;
         if ((var3 = var0.charAt(var2)) < ' ' || var3 != (var3 & 127)) {
            return true;
         }
      }

      return false;
   }
}
