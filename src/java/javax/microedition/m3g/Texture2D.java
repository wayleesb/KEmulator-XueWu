package javax.microedition.m3g;

import emulator.graphics3D.G3DUtils;

public class Texture2D extends Transformable {
   public static final int FILTER_BASE_LEVEL = 208;
   public static final int FILTER_LINEAR = 209;
   public static final int FILTER_NEAREST = 210;
   public static final int FUNC_ADD = 224;
   public static final int FUNC_BLEND = 225;
   public static final int FUNC_DECAL = 226;
   public static final int FUNC_MODULATE = 227;
   public static final int FUNC_REPLACE = 228;
   public static final int WRAP_CLAMP = 240;
   public static final int WRAP_REPEAT = 241;
   private Image2D __f_a_06d6c94646ae;
   private int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private int __f_e_a83dd0ccbffe;
   private int __f_f_a83dd0ccbffe;
   private int __f_g_a83dd0ccbffe;

   public Texture2D(Image2D var1) {
      this.setImage(var1);
      this.__f_b_a83dd0ccbffe = 241;
      this.__f_c_a83dd0ccbffe = 241;
      this.__f_d_a83dd0ccbffe = 208;
      this.__f_e_a83dd0ccbffe = 210;
      this.__f_f_a83dd0ccbffe = 227;
      this.__f_g_a83dd0ccbffe = 0;
   }

   private static boolean __m_a_9a6ad9dfe596(int var0) {
      return (var0 & var0 - 1) == 0;
   }

   public void setImage(Image2D var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         int var2 = var1.getWidth();
         int var3 = var1.getHeight();
         if (!__m_a_9a6ad9dfe596(var2) || !__m_a_9a6ad9dfe596(var3)) {
            throw new IllegalArgumentException("the width or height of image is not a positive power of two");
         } else if (var2 <= Graphics3D.MaxTextureDimension && var3 <= Graphics3D.MaxTextureDimension) {
            this.removeReference(this.__f_a_06d6c94646ae);
            this.__f_a_06d6c94646ae = var1;
            this.addReference(this.__f_a_06d6c94646ae);
         } else {
            throw new IllegalArgumentException("the width or height of image exceeds the MaxTextureDimension :" + Graphics3D.MaxTextureDimension);
         }
      }
   }

   public Image2D getImage() {
      return this.__f_a_06d6c94646ae;
   }

   public void setFiltering(int var1, int var2) {
      if (var1 != 208 && var1 != 209 && var1 != 210) {
         throw new IllegalArgumentException();
      } else if (var2 != 209 && var2 != 210) {
         throw new IllegalArgumentException();
      } else {
         this.__f_d_a83dd0ccbffe = var1;
         this.__f_e_a83dd0ccbffe = var2;
      }
   }

   public int getLevelFilter() {
      return this.__f_d_a83dd0ccbffe;
   }

   public int getImageFilter() {
      return this.__f_e_a83dd0ccbffe;
   }

   public void setWrapping(int var1, int var2) {
      if (var1 != 240 && var1 != 241) {
         throw new IllegalArgumentException();
      } else if (var2 != 240 && var2 != 241) {
         throw new IllegalArgumentException();
      } else {
         this.__f_b_a83dd0ccbffe = var1;
         this.__f_c_a83dd0ccbffe = var2;
      }
   }

   public int getWrappingS() {
      return this.__f_b_a83dd0ccbffe;
   }

   public int getWrappingT() {
      return this.__f_c_a83dd0ccbffe;
   }

   public void setBlending(int var1) {
      if (var1 >= 224 && var1 <= 228) {
         this.__f_f_a83dd0ccbffe = var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public int getBlending() {
      return this.__f_f_a83dd0ccbffe;
   }

   public void setBlendColor(int var1) {
      this.__f_g_a83dd0ccbffe = var1;
   }

   public int getBlendColor() {
      return this.__f_g_a83dd0ccbffe;
   }

   protected void updateProperty(int var1, float[] var2) {
      switch(var1) {
         case 258:
            this.__f_g_a83dd0ccbffe = G3DUtils.__m_a_24a9e9c85d51(var2);
            return;
         default:
            super.updateProperty(var1, var2);
      }
   }
}
