package emulator.ui.effect;

import java.util.Random;

public final class Recovered_f0e83cb69f8c {
   int __f_a_a83dd0ccbffe;
   int __f_b_a83dd0ccbffe;
   boolean __f_a_bbeebd879e1d;
   int __f_c_a83dd0ccbffe;
   public int __f_d_a83dd0ccbffe;
   public int __f_e_a83dd0ccbffe;
   int[] __f_a_28f5b604679c = null;
   int[] __f_b_28f5b604679c = null;
   int[] __f_c_28f5b604679c;
   Random __f_a_5650d2a3fb10;

   public Recovered_f0e83cb69f8c() {
      this.__f_a_a83dd0ccbffe = 0;
      this.__f_b_a83dd0ccbffe = 0;
      this.__f_a_bbeebd879e1d = true;
      this.__f_c_a83dd0ccbffe = 1;
      this.__f_d_a83dd0ccbffe = 0;
      this.__f_e_a83dd0ccbffe = 5;
      this.__f_a_5650d2a3fb10 = new Random();
   }

   public final void __m_a_df16004b03da(int var1, int var2) {
      if (this.__f_a_28f5b604679c != null) {
         this.__f_a_28f5b604679c = null;
      }

      if (this.__f_b_28f5b604679c != null) {
         this.__f_b_28f5b604679c = null;
      }

      if (this.__f_c_28f5b604679c != null) {
         this.__f_c_28f5b604679c = null;
      }

      this.__f_a_28f5b604679c = new int[var1 * var2];
      this.__f_b_28f5b604679c = new int[var1 * var2];
      this.__f_c_28f5b604679c = new int[var1 * var2];
      this.__f_a_a83dd0ccbffe = var1;
      this.__f_b_a83dd0ccbffe = var2;
      this.__f_d_a83dd0ccbffe = 0;
   }

   public final void __m_a_079a300dfa5d(int[] var1, int[] var2) {
      if (!this.__f_a_bbeebd879e1d) {
         this.__m_b_079a300dfa5d(var1, var2);
      } else {
         this.__m_c_079a300dfa5d(var1, var2);
      }

      this.__m_b_df16004b03da(this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe);
      this.__f_d_a83dd0ccbffe ^= 1;
   }

   private void __m_b_df16004b03da(int var1, int var2) {
      int var4 = this.__f_a_a83dd0ccbffe + 1;
      int[] var5;
      int[] var10000;
      if (var1 == 0) {
         var5 = this.__f_a_28f5b604679c;
         var10000 = this.__f_b_28f5b604679c;
      } else {
         var5 = this.__f_b_28f5b604679c;
         var10000 = this.__f_a_28f5b604679c;
      }

      int[] var6 = var10000;

      for(int var8 = (this.__f_b_a83dd0ccbffe - 1) * this.__f_a_a83dd0ccbffe; var4 < var8; var4 += 2) {
         for(int var7 = var4 + this.__f_a_a83dd0ccbffe - 2; var4 < var7; ++var4) {
            int var3 = (
                  var6[var4 + this.__f_a_a83dd0ccbffe]
                        + var6[var4 - this.__f_a_a83dd0ccbffe]
                        + var6[var4 + 1]
                        + var6[var4 - 1]
                        + var6[var4 - this.__f_a_a83dd0ccbffe - 1]
                        + var6[var4 - this.__f_a_a83dd0ccbffe + 1]
                        + var6[var4 + this.__f_a_a83dd0ccbffe - 1]
                        + var6[var4 + this.__f_a_a83dd0ccbffe + 1]
                     >> 2
               )
               - var5[var4];
            var5[var4] = var3 - (var3 >> var2);
         }
      }
   }

   public final void __m_a_0f4d4a7a6c6c(int var1, int var2, int var3, int var4, int var5) {
      int[] var14 = var5 == 0 ? this.__f_a_28f5b604679c : this.__f_b_28f5b604679c;
      int var6 = var3 * var3;
      if (var1 < 0) {
         var1 = 1 + var3 + this.__f_a_5650d2a3fb10.nextInt() % (this.__f_a_a83dd0ccbffe - 2 * var3 - 1);
      }

      if (var2 < 0) {
         var2 = 1 + var3 + this.__f_a_5650d2a3fb10.nextInt() % (this.__f_b_a83dd0ccbffe - 2 * var3 - 1);
      }

      int var10 = -var3;
      int var12 = var3;
      int var11 = -var3;
      int var13 = var3;
      if (var1 - var3 < 1) {
         var10 -= var1 - var3 - 1;
      }

      if (var2 - var3 < 1) {
         var11 -= var2 - var3 - 1;
      }

      if (var1 + var3 > this.__f_a_a83dd0ccbffe - 1) {
         var12 = var3 - (var1 + var3 - this.__f_a_a83dd0ccbffe + 1);
      }

      if (var2 + var3 > this.__f_b_a83dd0ccbffe - 1) {
         var13 = var3 - (var2 + var3 - this.__f_b_a83dd0ccbffe + 1);
      }

      for(int var8 = var11; var8 < var13; ++var8) {
         int var9 = var8 * var8;

         for(int var7 = var10; var7 < var12; ++var7) {
            if (var7 * var7 + var9 < var6) {
               var14[this.__f_a_a83dd0ccbffe * (var8 + var2) + var7 + var1] += var4;
            }
         }
      }
   }

   private void __m_b_079a300dfa5d(int[] var1, int[] var2) {
      int var8 = this.__f_a_a83dd0ccbffe + 1;
      int[] var9 = this.__f_a_28f5b604679c;

      for(int var6 = (this.__f_b_a83dd0ccbffe - 1) * this.__f_a_a83dd0ccbffe; var8 < var6; var8 += 2) {
         for(int var5 = var8 + this.__f_a_a83dd0ccbffe - 2; var8 < var5; ++var8) {
            int var3 = var9[var8] - var9[var8 + 1];
            int var4 = var9[var8] - var9[var8 + this.__f_a_a83dd0ccbffe];
            int var7 = var1[var8 + this.__f_a_a83dd0ccbffe * (var4 >> 3) + (var3 >> 3)];
            var2[var8] = var7;
            var3 = var9[var8] - var9[var8 + 1];
            var4 = var9[var8] - var9[var8 + this.__f_a_a83dd0ccbffe];
            var7 = var1[var8 + this.__f_a_a83dd0ccbffe * (var4 >> 3) + (var3 >> 3)];
            var2[var8] = var7;
            ++var8;
         }
      }
   }

   private void __m_c_079a300dfa5d(int[] var1, int[] var2) {
      int var8 = this.__f_a_a83dd0ccbffe + 1;
      int var10 = this.__f_a_a83dd0ccbffe * this.__f_b_a83dd0ccbffe;
      int[] var11 = this.__f_a_28f5b604679c;

      for(int var6 = (this.__f_b_a83dd0ccbffe - 1) * this.__f_a_a83dd0ccbffe; var8 < var6; var8 += 2) {
         for(int var5 = var8 + this.__f_a_a83dd0ccbffe - 2; var8 < var5; ++var8) {
            int var3 = var11[var8] - var11[var8 + 1];
            int var4 = var11[var8] - var11[var8 + this.__f_a_a83dd0ccbffe];
            int var9;
            if ((var9 = var8 + this.__f_a_a83dd0ccbffe * (var4 >> 3) + (var3 >> 3)) < var10 && var9 > 0) {
               int var7;
               var7 = __m_a_7cf53c2591e4(var7 = var1[var9], var3);
               var2[var8] = var7;
            }

            ++var8;
            var3 = var11[var8] - var11[var8 + 1];
            var4 = var11[var8] - var11[var8 + this.__f_a_a83dd0ccbffe];
            if ((var9 = var8 + this.__f_a_a83dd0ccbffe * (var4 >> 3) + (var3 >> 3)) < var10 && var9 > 0) {
               int var15;
               var15 = __m_a_7cf53c2591e4(var15 = var1[var9], var3);
               var2[var8] = var15;
            }
         }
      }
   }

   private static int __m_a_7cf53c2591e4(int var0, int var1) {
      int var2 = (var0 >> 16 & 0xFF) - var1;
      int var3 = (var0 >> 8 & 0xFF) - var1;
      int var4 = (var0 & 0xFF) - var1;
      int var5 = var2 < 0 ? 0 : (var2 > 255 ? 255 : var2);
      int var6 = var3 < 0 ? 0 : (var3 > 255 ? 255 : var3);
      int var7 = var4 < 0 ? 0 : (var4 > 255 ? 255 : var4);
      return -16777216 + ((var5 & 0xFF) << 16) + ((var6 & 0xFF) << 8) + (var7 & 0xFF);
   }
}
