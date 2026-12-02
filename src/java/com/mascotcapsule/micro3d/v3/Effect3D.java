package com.mascotcapsule.micro3d.v3;

public class Effect3D {
   public static final int NORMAL_SHADING = 0;
   public static final int TOON_SHADING = 1;
   private Light __f_a_c849646094c1;
   private int __f_a_a83dd0ccbffe;
   private boolean __f_a_bbeebd879e1d;
   private Texture __f_a_0018c25d9340;
   private int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;

   public Effect3D() {
   }

   public Effect3D(Light var1, int var2, boolean var3, Texture var4) {
      if (var2 != 0 && var2 != 1) {
         throw Util3D.__f_a_1c44aa5e7a9b;
      } else if (var4 != null && var4.__f_a_bbeebd879e1d) {
         throw Util3D.__f_a_1c44aa5e7a9b;
      } else {
         this.__f_a_c849646094c1 = var1;
         this.__f_a_a83dd0ccbffe = var2;
         this.__f_a_bbeebd879e1d = var3;
         this.__f_a_0018c25d9340 = var4;
      }
   }

   public final Light getLight() {
      return this.__f_a_c849646094c1;
   }

   public final void setLight(Light var1) {
      this.__f_a_c849646094c1 = var1;
   }

   /** @deprecated */
   public final int getShading() {
      return this.getShadingType();
   }

   public final int getShadingType() {
      return this.__f_a_a83dd0ccbffe;
   }

   /** @deprecated */
   public final void setShading(int var1) {
      this.setShadingType(var1);
   }

   public final void setShadingType(int var1) {
      if (var1 != 0 && var1 != 1) {
         throw Util3D.__f_a_1c44aa5e7a9b;
      } else {
         this.__f_a_a83dd0ccbffe = var1;
      }
   }

   /** @deprecated */
   public final int getThreshold() {
      return this.getToonThreshold();
   }

   public final int getToonThreshold() {
      return this.__f_b_a83dd0ccbffe;
   }

   /** @deprecated */
   public final int getThresholdHigh() {
      return this.getToonHigh();
   }

   public final int getToonHigh() {
      return this.__f_c_a83dd0ccbffe;
   }

   /** @deprecated */
   public final int getThresholdLow() {
      return this.getToonLow();
   }

   public final int getToonLow() {
      return this.__f_d_a83dd0ccbffe;
   }

   /** @deprecated */
   public final void setThreshold(int var1, int var2, int var3) {
      this.setToonParams(var1, var2, var3);
   }

   public final void setToonParams(int var1, int var2, int var3) {
      if (var1 < 0 || var1 > 255) {
         throw Util3D.__f_a_1c44aa5e7a9b;
      } else if (var2 < 0 || var2 > 255) {
         throw Util3D.__f_a_1c44aa5e7a9b;
      } else if (var3 >= 0 && var3 <= 255) {
         this.__f_b_a83dd0ccbffe = var1;
         this.__f_c_a83dd0ccbffe = var2;
         this.__f_d_a83dd0ccbffe = var3;
      } else {
         throw Util3D.__f_a_1c44aa5e7a9b;
      }
   }

   /** @deprecated */
   public final boolean isSemiTransparentEnabled() {
      return this.isTransparency();
   }

   public final boolean isTransparency() {
      return this.__f_a_bbeebd879e1d;
   }

   /** @deprecated */
   public final void setSemiTransparentEnabled(boolean var1) {
      this.setTransparency(var1);
   }

   public final void setTransparency(boolean var1) {
      this.__f_a_bbeebd879e1d = var1;
   }

   /** @deprecated */
   public final Texture getSphereMap() {
      return this.getSphereTexture();
   }

   public final Texture getSphereTexture() {
      return this.__f_a_0018c25d9340;
   }

   /** @deprecated */
   public final void setSphereMap(Texture var1) {
      this.setSphereTexture(var1);
   }

   public final void setSphereTexture(Texture var1) {
      if (var1 != null && var1.__f_a_bbeebd879e1d) {
         throw Util3D.__f_a_1c44aa5e7a9b;
      } else {
         this.__f_a_0018c25d9340 = var1;
      }
   }
}
