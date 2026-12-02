package emulator.graphics2D.swt;

import emulator.graphics2D.ITransform;
import org.eclipse.swt.graphics.Transform;

public final class Recovered_6fc1bbedcaf1 implements ITransform {
   float[] __f_a_06b4556eb205;

   public Recovered_6fc1bbedcaf1() {
      Transform var1 = new Transform(null);
      this.__f_a_06b4556eb205 = new float[6];
      var1.getElements(this.__f_a_06b4556eb205);
      var1.dispose();
   }

   public Recovered_6fc1bbedcaf1(Transform var1) {
      this.__f_a_06b4556eb205 = new float[6];
      var1.getElements(this.__f_a_06b4556eb205);
   }

   public final Transform __m_a_e0c0efef8c4d() {
      return new Transform(null, this.__f_a_06b4556eb205);
   }

   public final void transform(float[] var1, int var2, float[] var3, int var4, int var5) {
      System.arraycopy(var1, var2, var3, var4, var5 << 1);
      Transform var6;
      (var6 = new Transform(null, this.__f_a_06b4556eb205)).transform(var3);
      var6.dispose();
   }

   public final void transform(ITransform var1) {
      Transform var2 = new Transform(null, this.__f_a_06b4556eb205);
      Transform var3 = ((Recovered_6fc1bbedcaf1)var1).__m_a_e0c0efef8c4d();
      float[] var4 = new float[6];
      var3.getElements(var4);
      float var5 = (float)Math.asin((double)var4[1]);
      float var6 = (float)((double)var4[0] / Math.cos((double)var5));
      float var7 = (float)((double)var4[3] / Math.cos((double)var5));
      var2.translate(var4[4], var4[5]);
      var2.scale(var6, var7);
      var2.rotate(var5);
      var2.getElements(this.__f_a_06b4556eb205);
      var2.dispose();
      var3.dispose();
   }

   public final ITransform newTransform(int var1, int var2, int var3, int var4, int var5, int var6) {
      var4 += __m_a_7f61ff130576(var1, var2, var3, var6);
      var5 += __m_b_7f61ff130576(var1, var2, var3, var6);
      Transform var7;
      (var7 = new Transform(null)).translate((float)var4, (float)var5);
      if (var3 == 6) {
         var7.translate(0.0F, (float)var1);
         var7.rotate(270.0F);
      } else {
         label30: {
            Transform var10000;
            float var10001;
            float var10002;
            if (var3 == 4) {
               var7.rotate(270.0F);
               var10000 = var7;
               var10001 = -1.0F;
               var10002 = 1.0F;
            } else {
               if (var3 == 5) {
                  var7.translate((float)var2, 0.0F);
                  var7.rotate(90.0F);
                  break label30;
               }

               if (var3 == 7) {
                  var7.translate((float)var2, (float)var1);
                  var7.rotate(90.0F);
                  var10000 = var7;
                  var10001 = -1.0F;
                  var10002 = 1.0F;
               } else {
                  if (var3 == 3) {
                     var7.translate((float)var1, (float)var2);
                     var7.rotate(180.0F);
                     break label30;
                  }

                  if (var3 == 2) {
                     var7.translate((float)var1, 0.0F);
                     var10000 = var7;
                     var10001 = -1.0F;
                     var10002 = 1.0F;
                  } else {
                     if (var3 != 1) {
                        break label30;
                     }

                     var7.translate(0.0F, (float)var2);
                     var10000 = var7;
                     var10001 = 1.0F;
                     var10002 = -1.0F;
                  }
               }
            }

            var10000.scale(var10001, var10002);
         }
      }

      Recovered_6fc1bbedcaf1 var8 = new Recovered_6fc1bbedcaf1(var7);
      var7.dispose();
      return var8;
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
