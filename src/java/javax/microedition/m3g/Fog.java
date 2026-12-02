package javax.microedition.m3g;

import emulator.graphics3D.G3DUtils;

public class Fog extends Object3D {
   public static final int EXPONENTIAL = 80;
   public static final int LINEAR = 81;
   private int __f_b_a83dd0ccbffe = 81;
   private float __f_a_f67ab10ad4e4 = 1.0F;
   private float __f_b_f67ab10ad4e4 = 0.0F;
   private float __f_c_f67ab10ad4e4 = 1.0F;
   private int __f_c_a83dd0ccbffe = 0;

   public void setMode(int var1) {
      if (var1 != 80 && var1 != 81) {
         throw new IllegalArgumentException();
      } else {
         this.__f_b_a83dd0ccbffe = var1;
      }
   }

   public int getMode() {
      return this.__f_b_a83dd0ccbffe;
   }

   public void setLinear(float var1, float var2) {
      this.__f_b_f67ab10ad4e4 = var1;
      this.__f_c_f67ab10ad4e4 = var2;
   }

   public float getNearDistance() {
      return this.__f_b_f67ab10ad4e4;
   }

   public float getFarDistance() {
      return this.__f_c_f67ab10ad4e4;
   }

   public void setDensity(float var1) {
      if (var1 < 0.0F) {
         throw new IllegalArgumentException();
      } else {
         this.__f_a_f67ab10ad4e4 = var1;
      }
   }

   public float getDensity() {
      return this.__f_a_f67ab10ad4e4;
   }

   public void setColor(int var1) {
      this.__f_c_a83dd0ccbffe = var1;
   }

   public int getColor() {
      return this.__f_c_a83dd0ccbffe;
   }

   protected void updateProperty(int var1, float[] var2) {
      switch(var1) {
         case 258:
            this.__f_c_a83dd0ccbffe = G3DUtils.__m_a_24a9e9c85d51(var2);
            return;
         case 259:
         case 261:
         case 262:
         case 264:
         case 265:
         case 266:
         default:
            super.updateProperty(var1, var2);
            return;
         case 260:
            this.__f_a_f67ab10ad4e4 = G3DUtils.__m_a_f6c4892e3938(var2[0]);
            return;
         case 263:
            this.__f_c_f67ab10ad4e4 = var2[0];
            return;
         case 267:
            this.__f_b_f67ab10ad4e4 = var2[0];
      }
   }
}
