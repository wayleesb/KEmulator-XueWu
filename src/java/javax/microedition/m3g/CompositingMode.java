package javax.microedition.m3g;

public class CompositingMode extends Object3D {
   public static final int ALPHA = 64;
   public static final int ALPHA_ADD = 65;
   public static final int MODULATE = 66;
   public static final int MODULATE_X2 = 67;
   public static final int REPLACE = 68;
   private int __f_b_a83dd0ccbffe = 68;
   private float __f_a_f67ab10ad4e4 = 0.0F;
   private float __f_b_f67ab10ad4e4 = 0.0F;
   private float __f_c_f67ab10ad4e4 = 0.0F;
   private boolean __f_a_bbeebd879e1d = true;
   private boolean __f_b_bbeebd879e1d = true;
   private boolean __f_c_bbeebd879e1d = true;
   private boolean __f_d_bbeebd879e1d = true;

   public void setBlending(int var1) {
      if (var1 >= 64 && var1 <= 68) {
         this.__f_b_a83dd0ccbffe = var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public int getBlending() {
      return this.__f_b_a83dd0ccbffe;
   }

   public void setAlphaThreshold(float var1) {
      if (!(var1 < 0.0F) && !(var1 > 1.0F)) {
         this.__f_a_f67ab10ad4e4 = var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public float getAlphaThreshold() {
      return this.__f_a_f67ab10ad4e4;
   }

   public void setAlphaWriteEnable(boolean var1) {
      this.__f_d_bbeebd879e1d = var1;
   }

   public boolean isAlphaWriteEnabled() {
      return this.__f_d_bbeebd879e1d;
   }

   public void setColorWriteEnable(boolean var1) {
      this.__f_c_bbeebd879e1d = var1;
   }

   public boolean isColorWriteEnabled() {
      return this.__f_c_bbeebd879e1d;
   }

   public void setDepthWriteEnable(boolean var1) {
      this.__f_b_bbeebd879e1d = var1;
   }

   public boolean isDepthWriteEnabled() {
      return this.__f_b_bbeebd879e1d;
   }

   public void setDepthTestEnable(boolean var1) {
      this.__f_a_bbeebd879e1d = var1;
   }

   public boolean isDepthTestEnabled() {
      return this.__f_a_bbeebd879e1d;
   }

   public void setDepthOffset(float var1, float var2) {
      this.__f_b_f67ab10ad4e4 = var1;
      this.__f_c_f67ab10ad4e4 = var2;
   }

   public float getDepthOffsetFactor() {
      return this.__f_b_f67ab10ad4e4;
   }

   public float getDepthOffsetUnits() {
      return this.__f_c_f67ab10ad4e4;
   }
}
