package javax.microedition.m3g;

import emulator.graphics3D.G3DUtils;

public class Light extends Node {
   public static final int AMBIENT = 128;
   public static final int DIRECTIONAL = 129;
   public static final int OMNI = 130;
   public static final int SPOT = 131;
   private int __f_b_a83dd0ccbffe = 129;
   private int __f_c_a83dd0ccbffe = 16777215;
   private float __f_a_f67ab10ad4e4 = 1.0F;
   private float __f_b_f67ab10ad4e4 = 1.0F;
   private float __f_c_f67ab10ad4e4 = 0.0F;
   private float __f_d_f67ab10ad4e4 = 0.0F;
   private float __f_e_f67ab10ad4e4 = 45.0F;
   private float __f_f_f67ab10ad4e4 = 0.0F;

   public void setMode(int var1) {
      if (var1 >= 128 && var1 <= 131) {
         this.__f_b_a83dd0ccbffe = var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public int getMode() {
      return this.__f_b_a83dd0ccbffe;
   }

   public void setIntensity(float var1) {
      this.__f_a_f67ab10ad4e4 = var1;
   }

   public float getIntensity() {
      return this.__f_a_f67ab10ad4e4;
   }

   public void setColor(int var1) {
      this.__f_c_a83dd0ccbffe = var1;
   }

   public int getColor() {
      return this.__f_c_a83dd0ccbffe;
   }

   public void setSpotAngle(float var1) {
      if (!(var1 < 0.0F) && !(var1 > 90.0F)) {
         this.__f_e_f67ab10ad4e4 = var1;
      } else {
         throw new IllegalArgumentException("angle is not in [0, 90]");
      }
   }

   public float getSpotAngle() {
      return this.__f_e_f67ab10ad4e4;
   }

   public void setSpotExponent(float var1) {
      if (!(var1 < 0.0F) && !(var1 > 128.0F)) {
         this.__f_f_f67ab10ad4e4 = var1;
      } else {
         throw new IllegalArgumentException("exponent is not in [0, 128]");
      }
   }

   public float getSpotExponent() {
      return this.__f_f_f67ab10ad4e4;
   }

   public void setAttenuation(float var1, float var2, float var3) {
      if (var1 < 0.0F || var2 < 0.0F || var3 < 0.0F) {
         throw new IllegalArgumentException("any of the parameter values are negative");
      } else if (var1 == 0.0F && var2 == 0.0F && var3 == 0.0F) {
         throw new IllegalArgumentException("all of the parameter values are zero");
      } else {
         this.__f_b_f67ab10ad4e4 = var1;
         this.__f_c_f67ab10ad4e4 = var2;
         this.__f_d_f67ab10ad4e4 = var3;
      }
   }

   public float getConstantAttenuation() {
      return this.__f_b_f67ab10ad4e4;
   }

   public float getLinearAttenuation() {
      return this.__f_c_f67ab10ad4e4;
   }

   public float getQuadraticAttenuation() {
      return this.__f_d_f67ab10ad4e4;
   }

   protected void updateProperty(int var1, float[] var2) {
      switch(var1) {
         case 258:
            this.__f_c_a83dd0ccbffe = G3DUtils.__m_a_24a9e9c85d51(var2);
            return;
         case 265:
            this.__f_a_f67ab10ad4e4 = var2[0];
            return;
         case 273:
            this.__f_e_f67ab10ad4e4 = G3DUtils.__m_a_ef9a6720f72a(var2[0], 0.0F, 90.0F);
            return;
         case 274:
            this.__f_f_f67ab10ad4e4 = G3DUtils.__m_a_ef9a6720f72a(var2[0], 0.0F, 128.0F);
            return;
         default:
            super.updateProperty(var1, var2);
      }
   }

   protected boolean rayIntersect(int var1, float[] var2, RayIntersection var3, Transform var4) {
      return false;
   }
}
