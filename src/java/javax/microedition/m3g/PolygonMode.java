package javax.microedition.m3g;

public class PolygonMode extends Object3D {
   public static final int CULL_BACK = 160;
   public static final int CULL_FRONT = 161;
   public static final int CULL_NONE = 162;
   public static final int SHADE_FLAT = 164;
   public static final int SHADE_SMOOTH = 165;
   public static final int WINDING_CCW = 168;
   public static final int WINDING_CW = 169;
   private int __f_b_a83dd0ccbffe = 160;
   private int __f_c_a83dd0ccbffe = 165;
   private int __f_d_a83dd0ccbffe = 168;
   private boolean __f_a_bbeebd879e1d = false;
   private boolean __f_b_bbeebd879e1d = false;
   private boolean __f_c_bbeebd879e1d = false;

   public void setCulling(int var1) {
      if (var1 >= 160 && var1 <= 162) {
         this.__f_b_a83dd0ccbffe = var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public int getCulling() {
      return this.__f_b_a83dd0ccbffe;
   }

   public void setWinding(int var1) {
      if (var1 != 169 && var1 != 168) {
         throw new IllegalArgumentException();
      } else {
         this.__f_d_a83dd0ccbffe = var1;
      }
   }

   public int getWinding() {
      return this.__f_d_a83dd0ccbffe;
   }

   public void setShading(int var1) {
      if (var1 != 164 && var1 != 165) {
         throw new IllegalArgumentException();
      } else {
         this.__f_c_a83dd0ccbffe = var1;
      }
   }

   public int getShading() {
      return this.__f_c_a83dd0ccbffe;
   }

   public void setTwoSidedLightingEnable(boolean var1) {
      this.__f_a_bbeebd879e1d = var1;
   }

   public boolean isTwoSidedLightingEnabled() {
      return this.__f_a_bbeebd879e1d;
   }

   public void setLocalCameraLightingEnable(boolean var1) {
      this.__f_b_bbeebd879e1d = var1;
   }

   public boolean isLocalCameraLightingEnabled() {
      return this.__f_b_bbeebd879e1d;
   }

   public void setPerspectiveCorrectionEnable(boolean var1) {
      this.__f_c_bbeebd879e1d = var1;
   }

   public boolean isPerspectiveCorrectionEnabled() {
      return this.__f_c_bbeebd879e1d;
   }
}
