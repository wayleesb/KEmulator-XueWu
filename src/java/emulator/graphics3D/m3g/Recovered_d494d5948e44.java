package emulator.graphics3D.m3g;

import java.io.IOException;
import java.io.InputStream;

public final class Recovered_d494d5948e44 extends Recovered_ef669f1a81a0 {
   private int __f_a_a83dd0ccbffe = 1;
   private int __f_b_a83dd0ccbffe = 0;

   public final int read() throws IOException {
      int var1;
      int var2;
      if ((var2 = var1 = super.read()) < 0) {
         var2 += 256;
      }

      this.__f_a_a83dd0ccbffe = (this.__f_a_a83dd0ccbffe + var2) % 65521;
      this.__f_b_a83dd0ccbffe = (this.__f_b_a83dd0ccbffe + this.__f_a_a83dd0ccbffe) % 65521;
      return var1;
   }

   public final long __m_a_f9912cc5c608() {
      return ((long)this.__f_b_a83dd0ccbffe << 16) + (long)this.__f_a_a83dd0ccbffe;
   }

   public Recovered_d494d5948e44(InputStream var1) {
      super(var1);
   }
}
