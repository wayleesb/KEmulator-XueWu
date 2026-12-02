package emulator.graphics3D;

public class G3DUtils {
   public static native boolean intelSSE_Invert4x4(float[] var0, float var1);

   public static float __m_a_a9501a711d65(int var0, int var1) {
      return (float)(var0 >> var1 & 0xFF) / 255.0F;
   }

   public static void __m_a_2f91e6bebb93(float[] var0, int var1) {
      var0[0] = (float)(var1 >> 16 & 0xFF) / 255.0F;
      var0[1] = (float)(var1 >> 8 & 0xFF) / 255.0F;
      var0[2] = (float)(var1 & 0xFF) / 255.0F;
      var0[3] = (float)(var1 >> 24 & 0xFF) / 255.0F;
   }

   public static int __m_a_24a9e9c85d51(float[] var0) {
      int var1;
      int var2;
      int var3;
      float[] var10000;
      byte var10001;
      if (var0.length == 1) {
         var3 = 255;
         var2 = 255;
         var1 = 255;
         var10000 = var0;
         var10001 = 0;
      } else {
         var1 = (int)(__m_b_f6c4892e3938(var0[0]) * 255.0F + 0.5F);
         var2 = (int)(__m_b_f6c4892e3938(var0[1]) * 255.0F + 0.5F);
         var3 = (int)(__m_b_f6c4892e3938(var0[2]) * 255.0F + 0.5F);
         if (var0.length != 4) {
            return (255 << 24) + (var1 << 16) + (var2 << 8) + var3;
         }

         var10000 = var0;
         var10001 = 3;
      }

      return ((int)(__m_b_f6c4892e3938(var10000[var10001]) * 255.0F + 0.5F) << 24) + (var1 << 16) + (var2 << 8) + var3;
   }

   public static float __m_a_f6c4892e3938(float var0) {
      return var0 >= 0.0F ? var0 : 0.0F;
   }

   public static float __m_b_f6c4892e3938(float var0) {
      if (var0 >= 0.0F) {
         return var0 <= 1.0F ? var0 : 1.0F;
      } else {
         return 0.0F;
      }
   }

   public static float __m_a_ef9a6720f72a(float var0, float var1, float var2) {
      if (var0 >= var1) {
         return var0 <= var2 ? var0 : var2;
      } else {
         return var1;
      }
   }

   public static int __m_a_cabccf1c645f(int var0, int var1, int var2) {
      if (var0 >= var1) {
         return var0 <= var2 ? var0 : var2;
      } else {
         return var1;
      }
   }

   public static int __m_a_5c35a9eb1218(float var0) {
      return var0 >= 0.0F ? (int)(var0 + 0.5F) : (int)(var0 - 0.5F);
   }

   public static final boolean __m_a_9b3eba20dff8(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int[] var8) {
      int var9 = var0 < var4 ? var4 : var0;
      int var10000;
      int var10001;
      if (var0 + var2 > var4 + var6) {
         var10000 = var4;
         var10001 = var6;
      } else {
         var10000 = var0;
         var10001 = var2;
      }

      int var10;
      if ((var10 = var10000 + var10001) - var9 < 0) {
         return false;
      } else {
         var8[0] = var9;
         var8[2] = var10 - var9;
         var9 = var1 < var5 ? var5 : var1;
         if (var1 + var3 > var5 + var7) {
            var10000 = var5;
            var10001 = var7;
         } else {
            var10000 = var1;
            var10001 = var3;
         }

         if ((var10 = var10000 + var10001) - var9 < 0) {
            return false;
         } else {
            var8[1] = var9;
            var8[3] = var10 - var9;
            return true;
         }
      }
   }

   public static final boolean __m_a_d3ba7e7d02de(
      Recovered_bb82f6304dab var0,
      Recovered_bb82f6304dab var1,
      Recovered_bb82f6304dab var2,
      Recovered_bb82f6304dab var3,
      Recovered_bb82f6304dab var4,
      Recovered_bb82f6304dab var5,
      int var6
   ) {
      Recovered_bb82f6304dab var7 = new Recovered_bb82f6304dab();
      Recovered_bb82f6304dab var8 = new Recovered_bb82f6304dab();
      Recovered_bb82f6304dab var9 = new Recovered_bb82f6304dab();
      Recovered_bb82f6304dab var10 = new Recovered_bb82f6304dab();
      Recovered_bb82f6304dab var11 = new Recovered_bb82f6304dab();
      var7.__m_a_396c2cafe22a(var3, var2);
      var8.__m_a_396c2cafe22a(var4, var2);
      var10.__m_b_396c2cafe22a(var1, var8);
      float var12 = var7.__m_a_f5e9f4b20bdd(var10);
      if (var6 == 0 && var12 <= 0.0F) {
         return false;
      } else if (var6 == 1 && var12 >= 0.0F) {
         return false;
      } else if (var12 > -1.0E-5F && var12 < 1.0E-5F) {
         return false;
      } else {
         float var13 = 1.0F / var12;
         var9.__m_a_396c2cafe22a(var0, var2);
         var5.__f_b_f67ab10ad4e4 = var9.__m_a_f5e9f4b20bdd(var10) * var13;
         if (!(var5.__f_b_f67ab10ad4e4 < 0.0F) && !(var5.__f_b_f67ab10ad4e4 > 1.0F)) {
            var11.__m_b_396c2cafe22a(var9, var7);
            var5.__f_c_f67ab10ad4e4 = var1.__m_a_f5e9f4b20bdd(var11) * var13;
            if (!(var5.__f_c_f67ab10ad4e4 < 0.0F) && !(var5.__f_b_f67ab10ad4e4 + var5.__f_c_f67ab10ad4e4 > 1.0F)) {
               var5.__f_a_f67ab10ad4e4 = var8.__m_a_f5e9f4b20bdd(var11) * var13;
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }
}
