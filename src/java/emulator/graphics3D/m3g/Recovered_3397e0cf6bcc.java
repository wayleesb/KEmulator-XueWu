package emulator.graphics3D.m3g;

import java.io.IOException;
import java.io.InputStream;

public final class Recovered_3397e0cf6bcc extends InputStream {
   private int[] __f_a_28f5b604679c;
   private InputStream __f_a_5c929562d03f;
   private int __f_a_a83dd0ccbffe;
   private int __f_b_a83dd0ccbffe;

   public final int read() throws IOException {
      if (this.__f_b_a83dd0ccbffe < this.__f_a_a83dd0ccbffe) {
         return this.__f_a_28f5b604679c[this.__f_b_a83dd0ccbffe++];
      } else {
         int var1 = this.__f_a_5c929562d03f.read();
         if (this.__f_a_a83dd0ccbffe < this.__f_a_28f5b604679c.length) {
            this.__f_a_28f5b604679c[this.__f_a_a83dd0ccbffe] = var1;
            ++this.__f_a_a83dd0ccbffe;
         }

         ++this.__f_b_a83dd0ccbffe;
         return var1;
      }
   }

   public final int available() throws IOException {
      return this.__f_b_a83dd0ccbffe < this.__f_a_a83dd0ccbffe
         ? this.__f_a_a83dd0ccbffe - this.__f_b_a83dd0ccbffe + this.__f_a_5c929562d03f.available()
         : this.__f_a_5c929562d03f.available();
   }

   public final void close() throws IOException {
      this.__f_a_5c929562d03f.close();
   }

   public final void __m_a_da8c82d5d403() throws IOException {
      if (this.__f_b_a83dd0ccbffe > this.__f_a_a83dd0ccbffe) {
         throw new IOException("Peek buffer overrun.");
      } else {
         this.__f_b_a83dd0ccbffe = 0;
      }
   }

   public Recovered_3397e0cf6bcc(InputStream var1, int var2) {
      this.__f_a_5c929562d03f = var1;
      this.__f_a_28f5b604679c = new int[var2];
   }
}
