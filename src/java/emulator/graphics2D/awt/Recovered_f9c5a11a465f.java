package emulator.graphics2D.awt;

import emulator.graphics2D.ITransform;
import java.awt.geom.AffineTransform;

public final class Recovered_f9c5a11a465f implements ITransform {
   private AffineTransform __f_a_31f02add2373;

   public Recovered_f9c5a11a465f() {
      this.__f_a_31f02add2373 = new AffineTransform();
   }

   public Recovered_f9c5a11a465f(AffineTransform var1) {
      this.__f_a_31f02add2373 = var1;
   }

   public final AffineTransform __m_a_86c17a0025d3() {
      return this.__f_a_31f02add2373;
   }

   public final void transform(ITransform var1) {
   }

   public final void transform(float[] var1, int var2, float[] var3, int var4, int var5) {
      this.__f_a_31f02add2373.transform(var1, var2, var3, var4, var5);
   }

   public final ITransform newTransform(int var1, int var2, int var3, int var4, int var5, int var6) {
      var4 += __m_a_7f61ff130576(var1, var2, var3, var6);
      var5 += __m_b_7f61ff130576(var1, var2, var3, var6);
      AffineTransform var7;
      (var7 = new AffineTransform()).translate((double)var4, (double)var5);
      if (var3 == 6) {
         var7.translate(0.0, (double)var1);
         var7.rotate(-1.5707963267948966);
      } else {
         AffineTransform var10000;
         double var10001;
         double var10002;
         if (var3 == 4) {
            var7.rotate(-1.5707963267948966);
            var10000 = var7;
            var10001 = -1.0;
            var10002 = 1.0;
         } else {
            if (var3 == 5) {
               var7.translate((double)var2, 0.0);
               var7.rotate(1.5707963267948966);
               return new Recovered_f9c5a11a465f(var7);
            }

            if (var3 == 7) {
               var7.translate((double)var2, (double)var1);
               var7.rotate(1.5707963267948966);
               var10000 = var7;
               var10001 = -1.0;
               var10002 = 1.0;
            } else {
               if (var3 == 3) {
                  var7.translate((double)var1, (double)var2);
                  var7.rotate(3.141592653589793);
                  return new Recovered_f9c5a11a465f(var7);
               }

               if (var3 == 2) {
                  var7.translate((double)var1, 0.0);
                  var10000 = var7;
                  var10001 = -1.0;
                  var10002 = 1.0;
               } else {
                  if (var3 != 1) {
                     return new Recovered_f9c5a11a465f(var7);
                  }

                  var7.translate(0.0, (double)var2);
                  var10000 = var7;
                  var10001 = 1.0;
                  var10002 = -1.0;
               }
            }
         }

         var10000.scale(var10001, var10002);
      }

      return new Recovered_f9c5a11a465f(var7);
   }

   private static int __m_a_7f61ff130576(int var0, int var1, int var2, int var3) {
      if (var2 <= 3) {
         if ((var3 & 1) != 0) {
            return -(var0 >> 1);
         }

         if ((var3 & 8) != 0) {
            return -var0;
         }
      } else {
         if ((var3 & 1) != 0) {
            return -(var1 >> 1);
         }

         if ((var3 & 8) != 0) {
            return -var1;
         }
      }

      return 0;
   }

   private static int __m_b_7f61ff130576(int var0, int var1, int var2, int var3) {
      if (var2 <= 3) {
         if ((var3 & 2) != 0) {
            return -(var1 >> 1);
         }

         if ((var3 & 32) != 0) {
            return -var1;
         }
      } else {
         if ((var3 & 2) != 0) {
            return -(var0 >> 1);
         }

         if ((var3 & 32) != 0) {
            return -var0;
         }
      }

      return 0;
   }
}
