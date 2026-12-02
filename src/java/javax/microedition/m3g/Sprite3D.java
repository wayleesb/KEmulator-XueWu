package javax.microedition.m3g;

import emulator.graphics3D.G3DUtils;
import emulator.graphics3D.Recovered_bb82f6304dab;

public class Sprite3D extends Node {
   private boolean __f_a_bbeebd879e1d;
   private Image2D __f_a_06d6c94646ae;
   private Appearance __f_a_e62f2c4d933f;
   private int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private int __f_e_a83dd0ccbffe;

   public Sprite3D(boolean var1, Image2D var2, Appearance var3) {
      this.__f_a_bbeebd879e1d = var1;
      this.setImage(var2);
      this.setAppearance(var3);
   }

   public void setImage(Image2D var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         this.removeReference(this.__f_a_06d6c94646ae);
         this.__f_a_06d6c94646ae = var1;
         this.addReference(this.__f_a_06d6c94646ae);
         this.__f_b_a83dd0ccbffe = this.__f_c_a83dd0ccbffe = 0;
         this.__f_d_a83dd0ccbffe = Math.min(var1.getWidth(), Graphics3D.MaxSpriteCropDimension);
         this.__f_e_a83dd0ccbffe = Math.min(var1.getHeight(), Graphics3D.MaxSpriteCropDimension);
      }
   }

   public Image2D getImage() {
      return this.__f_a_06d6c94646ae;
   }

   public boolean isScaled() {
      return this.__f_a_bbeebd879e1d;
   }

   public void setAppearance(Appearance var1) {
      this.removeReference(this.__f_a_e62f2c4d933f);
      this.__f_a_e62f2c4d933f = var1;
      this.addReference(this.__f_a_e62f2c4d933f);
   }

   public Appearance getAppearance() {
      return this.__f_a_e62f2c4d933f;
   }

   public void setCrop(int var1, int var2, int var3, int var4) {
      if (Math.abs(var3) <= Graphics3D.MaxSpriteCropDimension && Math.abs(var4) <= Graphics3D.MaxSpriteCropDimension) {
         this.__f_b_a83dd0ccbffe = var1;
         this.__f_c_a83dd0ccbffe = var2;
         this.__f_d_a83dd0ccbffe = var3;
         this.__f_e_a83dd0ccbffe = var4;
      } else {
         throw new IllegalArgumentException("width or height exceeds the MaxSpriteCropDimension:" + Graphics3D.MaxSpriteCropDimension);
      }
   }

   public int getCropX() {
      return this.__f_b_a83dd0ccbffe;
   }

   public int getCropY() {
      return this.__f_c_a83dd0ccbffe;
   }

   public int getCropWidth() {
      return this.__f_d_a83dd0ccbffe;
   }

   public int getCropHeight() {
      return this.__f_e_a83dd0ccbffe;
   }

   protected void updateProperty(int var1, float[] var2) {
      switch(var1) {
         case 259:
            this.__f_b_a83dd0ccbffe = G3DUtils.__m_a_5c35a9eb1218(var2[0]);
            this.__f_c_a83dd0ccbffe = G3DUtils.__m_a_5c35a9eb1218(var2[1]);
            if (var2.length > 2) {
               this.__f_d_a83dd0ccbffe = G3DUtils.__m_a_cabccf1c645f(
                  G3DUtils.__m_a_5c35a9eb1218(var2[2]), -Graphics3D.MaxSpriteCropDimension, Graphics3D.MaxSpriteCropDimension
               );
               this.__f_e_a83dd0ccbffe = G3DUtils.__m_a_cabccf1c645f(
                  G3DUtils.__m_a_5c35a9eb1218(var2[3]), -Graphics3D.MaxSpriteCropDimension, Graphics3D.MaxSpriteCropDimension
               );
               return;
            }
            break;
         default:
            super.updateProperty(var1, var2);
      }
   }

   protected boolean rayIntersect(int var1, float[] var2, RayIntersection var3, Transform var4) {
      if (this.__f_a_e62f2c4d933f != null
         && this.__f_a_06d6c94646ae != null
         && this.__f_a_bbeebd879e1d
         && this.__f_d_a83dd0ccbffe != 0
         && this.__f_e_a83dd0ccbffe != 0) {
         Camera var5;
         if ((var5 = var3.getCamera()) != null && this.__f_a_06d6c94646ae != null) {
            int[] var6;
            boolean var7 = (var6 = new int[]{this.__f_b_a83dd0ccbffe, this.__f_c_a83dd0ccbffe, this.__f_d_a83dd0ccbffe, this.__f_e_a83dd0ccbffe})[2] < 0;
            boolean var8 = var6[3] < 0;
            var6[2] = Math.abs(var6[2]);
            var6[3] = Math.abs(var6[3]);
            int[] var9 = new int[4];
            if (!G3DUtils.__m_a_9b3eba20dff8(
               var6[0], var6[1], var6[2], var6[3], 0, 0, this.__f_a_06d6c94646ae.getWidth(), this.__f_a_06d6c94646ae.getHeight(), var9
            )) {
               return false;
            } else {
               Recovered_bb82f6304dab var10 = new Recovered_bb82f6304dab(0.0F, 0.0F, 0.0F, 1.0F);
               Recovered_bb82f6304dab var11 = new Recovered_bb82f6304dab(0.5F, 0.0F, 0.0F, 1.0F);
               Recovered_bb82f6304dab var12 = new Recovered_bb82f6304dab(0.0F, 0.5F, 0.0F, 1.0F);
               Transform var13 = new Transform();
               this.getTransformTo(var5, var13);
               var13.getImpl().__m_a_84e12e335099(var10);
               var13.getImpl().__m_a_84e12e335099(var11);
               var13.getImpl().__m_a_84e12e335099(var12);
               Recovered_bb82f6304dab var14 = new Recovered_bb82f6304dab(var10);
               var10.__m_a_24a796ab4c1a(1.0F / var10.__f_d_f67ab10ad4e4);
               var11.__m_a_24a796ab4c1a(1.0F / var11.__f_d_f67ab10ad4e4);
               var12.__m_a_24a796ab4c1a(1.0F / var12.__f_d_f67ab10ad4e4);
               float var15 = (var10.__f_c_f67ab10ad4e4 - var2[6]) / (var2[7] - var2[6]);
               var11.__m_c_84e12e335099(var10);
               var12.__m_c_84e12e335099(var10);
               Recovered_bb82f6304dab var16 = new Recovered_bb82f6304dab(var11.__m_a_bc607678b670(), 0.0F, 0.0F, 0.0F);
               Recovered_bb82f6304dab var17 = new Recovered_bb82f6304dab(0.0F, var12.__m_a_bc607678b670(), 0.0F, 0.0F);
               var16.__m_b_84e12e335099(var14);
               var17.__m_b_84e12e335099(var14);
               var5.getProjection(var13);
               var13.getImpl().__m_a_84e12e335099(var14);
               var13.getImpl().__m_a_84e12e335099(var16);
               var13.getImpl().__m_a_84e12e335099(var17);
               if (!(var14.__f_d_f67ab10ad4e4 <= 0.0F)
                  && !(-var14.__f_d_f67ab10ad4e4 >= var14.__f_c_f67ab10ad4e4)
                  && !(var14.__f_c_f67ab10ad4e4 > var14.__f_d_f67ab10ad4e4)) {
                  var14.__m_a_24a796ab4c1a(1.0F / var14.__f_d_f67ab10ad4e4);
                  var16.__m_a_24a796ab4c1a(1.0F / var16.__f_d_f67ab10ad4e4);
                  var17.__m_a_24a796ab4c1a(1.0F / var17.__f_d_f67ab10ad4e4);
                  var16.__m_c_84e12e335099(var14);
                  var17.__m_c_84e12e335099(var14);
                  var16.__f_a_f67ab10ad4e4 = var16.__m_a_bc607678b670() / (float)var6[2];
                  var17.__f_b_f67ab10ad4e4 = var17.__m_a_bc607678b670() / (float)var6[3];
                  var14.__f_a_f67ab10ad4e4 -= (float)(2 * var6[0] + var6[2] - 2 * var9[0] - var9[2]) * var16.__f_a_f67ab10ad4e4;
                  var14.__f_b_f67ab10ad4e4 += (float)(2 * var6[1] + var6[3] - 2 * var9[1] - var9[3]) * var17.__f_b_f67ab10ad4e4;
                  var16.__f_a_f67ab10ad4e4 *= (float)var9[2];
                  var17.__f_b_f67ab10ad4e4 *= (float)var9[3];
                  float[] var18 = new float[12];
                  int[] var19 = new int[8];
                  var18[0] = var14.__f_a_f67ab10ad4e4 - var16.__f_a_f67ab10ad4e4;
                  var18[1] = var14.__f_b_f67ab10ad4e4 + var17.__f_b_f67ab10ad4e4;
                  var18[2] = var14.__f_c_f67ab10ad4e4;
                  var18[3] = var18[0];
                  var18[4] = var14.__f_b_f67ab10ad4e4 - var17.__f_b_f67ab10ad4e4;
                  var18[5] = var18[2];
                  var18[6] = var14.__f_a_f67ab10ad4e4 + var16.__f_a_f67ab10ad4e4;
                  var18[7] = var18[1];
                  var18[8] = var18[2];
                  var18[9] = var18[6];
                  var18[10] = var18[4];
                  var18[11] = var18[2];
                  int[] var10000;
                  int var10001;
                  int var10002;
                  if (!var7) {
                     var19[0] = var9[0];
                     var19[2] = var9[0];
                     var19[4] = var9[0] + var9[2];
                     var10000 = var19;
                     var10001 = 6;
                     var10002 = var9[0] + var9[2];
                  } else {
                     var19[0] = var9[0] + var9[2];
                     var19[2] = var9[0] + var9[2];
                     var19[4] = var9[0];
                     var10000 = var19;
                     var10001 = 6;
                     var10002 = var9[0];
                  }

                  var10000[var10001] = var10002;
                  if (!var8) {
                     var19[1] = var9[1];
                     var19[3] = var9[1] + var9[3];
                     var19[5] = var9[1];
                     var10000 = var19;
                     var10001 = (byte)7;
                     var10002 = var9[1] + var9[3];
                  } else {
                     var19[1] = var9[1] + var9[3];
                     var19[3] = var9[1];
                     var19[5] = var9[1] + var9[3];
                     var10000 = var19;
                     var10001 = (byte)7;
                     var10002 = var9[1];
                  }

                  var10000[var10001] = var10002;
                  float var20 = 2.0F * var3.getPickX() - 1.0F;
                  float var21 = 1.0F - 2.0F * var3.getPickY();
                  if (var20 >= var18[0] && var20 <= var18[6] && var21 <= var18[1] && var21 >= var18[4]) {
                     if (!var3.testDistance(var15)) {
                        return false;
                     }

                     var20 -= var18[0];
                     var21 = var18[1] - var21;
                     float[] var22 = new float[]{0.0F};
                     float[] var23 = new float[]{0.0F};
                     float[] var32;
                     float var40;
                     if (!var7) {
                        var32 = var22;
                        var10001 = (byte)0;
                        var40 = (float)var19[0] + (float)(var19[4] - var19[0]) * var20 / (var18[6] - var18[0]);
                     } else {
                        var32 = var22;
                        var10001 = (byte)0;
                        var40 = (float)var19[0] - (float)(var19[0] - var19[4]) * var20 / (var18[6] - var18[0]);
                     }

                     var32[var10001] = var40;
                     float[] var33;
                     float var41;
                     if (!var8) {
                        var33 = var23;
                        var10001 = (byte)0;
                        var41 = (float)var19[1] + (float)(var19[3] - var19[1]) * var21 / (var18[1] - var18[4]);
                     } else {
                        var33 = var23;
                        var10001 = (byte)0;
                        var41 = (float)var19[1] - (float)(var19[1] - var19[3]) * var21 / (var18[1] - var18[4]);
                     }

                     var33[var10001] = var41;
                     int var24 = G3DUtils.__m_a_cabccf1c645f(G3DUtils.__m_a_5c35a9eb1218(var22[0]), 0, this.__f_a_06d6c94646ae.getWidth() - 1);
                     int var25 = G3DUtils.__m_a_cabccf1c645f(G3DUtils.__m_a_5c35a9eb1218(var23[0]), 0, this.__f_a_06d6c94646ae.getWidth() - 1);
                     var22[0] = G3DUtils.__m_a_ef9a6720f72a(var22[0], 0.0F, (float)this.__f_a_06d6c94646ae.getWidth());
                     var23[0] = G3DUtils.__m_a_ef9a6720f72a(var23[0], 0.0F, (float)this.__f_a_06d6c94646ae.getHeight());
                     int var26 = 0;
                     byte var27 = -1;
                     if (this.__f_a_e62f2c4d933f.getCompositingMode() != null) {
                        var26 = (int)(this.__f_a_e62f2c4d933f.getCompositingMode().getAlphaThreshold() * 256.0F);
                     }

                     label70: {
                        byte[] var28 = this.__f_a_06d6c94646ae.getImageData();
                        byte[] var34;
                        byte var42;
                        switch(this.__f_a_06d6c94646ae.getFormat()) {
                           case 96:
                              var34 = var28;
                              var10001 = var25 * this.__f_a_06d6c94646ae.getWidth() * 1 + var24 * 1;
                              var42 = 0;
                              break;
                           case 97:
                           case 99:
                           default:
                              break label70;
                           case 98:
                              var34 = var28;
                              var10001 = var25 * this.__f_a_06d6c94646ae.getWidth() * 2 + var24 * 2;
                              var42 = 1;
                              break;
                           case 100:
                              var34 = var28;
                              var10001 = var25 * this.__f_a_06d6c94646ae.getWidth() * 4 + var24 * 4;
                              var42 = 3;
                        }

                        var27 = var34[var10001 + var42];
                     }

                     var22[0] /= (float)this.__f_a_06d6c94646ae.getWidth();
                     var23[0] /= (float)this.__f_a_06d6c94646ae.getHeight();
                     if ((var27 & 255) >= var26) {
                        return var3.endPick(var15, var22, var23, 0, this, var15, null);
                     }
                  }

                  return false;
               } else {
                  return false;
               }
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }
}
