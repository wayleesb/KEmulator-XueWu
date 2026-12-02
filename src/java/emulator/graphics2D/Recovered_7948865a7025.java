package emulator.graphics2D;

import emulator.Emulator;
import emulator.Recovered_b68981c32a9a;

public final class Recovered_7948865a7025 {
   private static IImage __f_a_bcd551e8aabd;
   private static int[] __f_a_28f5b604679c;

   private static void __m_a_df16004b03da(int var0, int var1) {
      if (__f_a_bcd551e8aabd == null || var0 > __f_a_bcd551e8aabd.getWidth() || var1 > __f_a_bcd551e8aabd.getHeight()) {
         var0 = Math.max(var0, Emulator.getEmulator().getScreen().getWidth());
         var1 = Math.max(var1, Emulator.getEmulator().getScreen().getHeight());
         __f_a_bcd551e8aabd = Emulator.getEmulator().newImage(var0, var1, true);
         if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
            __f_a_28f5b604679c = new int[var0 * var1];
         }
      }
   }

   public static void __m_a_069c97a005de(IImage var0, int[] var1, boolean var2, int var3, int var4, int var5, int var6) {
      int[] var7;
      label33: {
         var7 = null;
         int[] var10000;
         if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
            var10000 = new int[var0.getWidth() * var0.getHeight()];
         } else {
            if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe != 1) {
               break label33;
            }

            var10000 = var0.getData();
         }

         var7 = var10000;
      }

      int var8 = 0;

      for(int var9 = 0; var9 < var6; ++var9) {
         System.arraycopy(var1, var3, var7, var8, var5);
         if (!var2) {
            for(int var10 = 0; var10 < var5; ++var10) {
               var7[var8 + var10] |= -16777216;
            }
         }

         var8 += var0.getWidth();
         var3 += var4;
      }

      var0.setData(var7);
   }

   public static IImage __m_a_06df83f75fd0(int[] var0, boolean var1, int var2, int var3, int var4, int var5) {
      int[] var6;
      label33: {
         __m_a_df16004b03da(var4, var5);
         var6 = null;
         int[] var10000;
         if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
            var10000 = __f_a_28f5b604679c;
         } else {
            if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe != 1) {
               break label33;
            }

            var10000 = __f_a_bcd551e8aabd.getData();
         }

         var6 = var10000;
      }

      int var7 = 0;

      for(int var8 = 0; var8 < var5; ++var8) {
         System.arraycopy(var0, var2, var6, var7, var4);
         if (!var1) {
            for(int var9 = 0; var9 < var4; ++var9) {
               var6[var7 + var9] |= -16777216;
            }
         }

         var7 += __f_a_bcd551e8aabd.getWidth();
         var2 += var3;
      }

      __f_a_bcd551e8aabd.setData(var6);
      return __f_a_bcd551e8aabd;
   }

   public static IImage __m_a_60a11e03ccd8(short[] var0, boolean var1, int var2, int var3, int var4, int var5) {
      int[] var6;
      label35: {
         __m_a_df16004b03da(var4, var5);
         var6 = null;
         int[] var10000;
         if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
            var10000 = __f_a_28f5b604679c;
         } else {
            if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe != 1) {
               break label35;
            }

            var10000 = __f_a_bcd551e8aabd.getData();
         }

         var6 = var10000;
      }

      int var7 = 0;
      int var8 = 0;

      for(int var9 = 0; var9 < var5; ++var9) {
         int var10 = var2;
         int var11 = var8;

         for(int var12 = 0; var12 < var4; ++var12) {
            var7 = var0[var10] & '\uf000';
            int var13 = (var1 ? (var7 << 16) + (var7 << 12) : -16777216) | (var0[var10] & 3840) << 12 | (var0[var10] & 240) << 8 | (var0[var10] & 15) << 4;
            ++var10;
            var6[var11++] = var13;
         }

         var2 += var3;
         var8 += __f_a_bcd551e8aabd.getWidth();
      }

      __f_a_bcd551e8aabd.setData(var6);
      return __f_a_bcd551e8aabd;
   }

   public static void __m_a_d2bb7f491ed8(IImage var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int[] var8 = var0.getData();
      int var9 = var5 * var0.getWidth() + var4;

      for(int var10 = 0; var10 < var7; ++var10) {
         System.arraycopy(var8, var9, var1, var2, var6);
         var9 += var0.getWidth();
         var2 += var3;
      }
   }

   public static void __m_a_4543543844fb(IImage var0, short[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      for(int var8 = 0; var8 < var7; ++var8) {
         int var9 = var2;

         for(int var10 = 0; var10 < var6; ++var10) {
            int var11 = var0.getRGB(var4 + var10, var5 + var8);
            var1[var9++] = (short)((var11 >> 24 & 240) << 8 | (var11 >> 16 & 240) << 4 | (var11 >> 8 & 240) << 0 | (var11 & 240) >> 4);
         }

         var2 += var3;
      }
   }
}
