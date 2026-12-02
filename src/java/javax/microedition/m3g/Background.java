package javax.microedition.m3g;

import emulator.graphics3D.G3DUtils;

public class Background extends Object3D {
   public static final int BORDER = 32;
   public static final int REPEAT = 33;
   private boolean __f_a_bbeebd879e1d = true;
   private boolean __f_b_bbeebd879e1d = true;
   private int __f_b_a83dd0ccbffe = 0;
   private Image2D __f_a_06d6c94646ae = null;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private int __f_e_a83dd0ccbffe;
   private int __f_f_a83dd0ccbffe;
   private int __f_g_a83dd0ccbffe;
   private int __f_h_a83dd0ccbffe;

   public Background() {
      this.__f_c_a83dd0ccbffe = this.__f_d_a83dd0ccbffe = 32;
   }

   public void setColorClearEnable(boolean var1) {
      this.__f_a_bbeebd879e1d = var1;
   }

   public boolean isColorClearEnabled() {
      return this.__f_a_bbeebd879e1d;
   }

   public void setDepthClearEnable(boolean var1) {
      this.__f_b_bbeebd879e1d = var1;
   }

   public boolean isDepthClearEnabled() {
      return this.__f_b_bbeebd879e1d;
   }

   public void setColor(int var1) {
      this.__f_b_a83dd0ccbffe = var1;
   }

   public int getColor() {
      return this.__f_b_a83dd0ccbffe;
   }

   public void setImage(Image2D var1) {
      if (var1 != null && var1.getFormat() != 99 && var1.getFormat() != 100) {
         throw new IllegalArgumentException();
      } else {
         this.removeReference(this.__f_a_06d6c94646ae);
         this.__f_a_06d6c94646ae = var1;
         this.addReference(this.__f_a_06d6c94646ae);
         if (var1 != null) {
            this.__f_e_a83dd0ccbffe = 0;
            this.__f_f_a83dd0ccbffe = 0;
            this.__f_g_a83dd0ccbffe = var1.getWidth();
            this.__f_h_a83dd0ccbffe = var1.getHeight();
         }
      }
   }

   public Image2D getImage() {
      return this.__f_a_06d6c94646ae;
   }

   public void setImageMode(int var1, int var2) {
      if (var1 != 32 && var1 != 33) {
         throw new IllegalArgumentException();
      } else if (var2 != 32 && var2 != 33) {
         throw new IllegalArgumentException();
      } else {
         this.__f_c_a83dd0ccbffe = var1;
         this.__f_d_a83dd0ccbffe = var2;
      }
   }

   public int getImageModeX() {
      return this.__f_c_a83dd0ccbffe;
   }

   public int getImageModeY() {
      return this.__f_d_a83dd0ccbffe;
   }

   public void setCrop(int var1, int var2, int var3, int var4) {
      if (var3 >= 0 && var4 >= 0) {
         this.__f_e_a83dd0ccbffe = var1;
         this.__f_f_a83dd0ccbffe = var2;
         this.__f_g_a83dd0ccbffe = var3;
         this.__f_h_a83dd0ccbffe = var4;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public int getCropX() {
      return this.__f_e_a83dd0ccbffe;
   }

   public int getCropY() {
      return this.__f_f_a83dd0ccbffe;
   }

   public int getCropWidth() {
      return this.__f_g_a83dd0ccbffe;
   }

   public int getCropHeight() {
      return this.__f_h_a83dd0ccbffe;
   }

   protected void updateProperty(int var1, float[] var2) {
      switch(var1) {
         case 256:
            this.__f_b_a83dd0ccbffe = this.__f_b_a83dd0ccbffe & 16777215 | G3DUtils.__m_a_24a9e9c85d51(var2) & 0xFF000000;
            return;
         case 257:
         default:
            super.updateProperty(var1, var2);
            break;
         case 258:
            this.__f_b_a83dd0ccbffe = this.__f_b_a83dd0ccbffe & 0xFF000000 | G3DUtils.__m_a_24a9e9c85d51(var2) & 16777215;
            return;
         case 259:
            this.__f_e_a83dd0ccbffe = G3DUtils.__m_a_5c35a9eb1218(var2[0]);
            this.__f_f_a83dd0ccbffe = G3DUtils.__m_a_5c35a9eb1218(var2[1]);
            if (var2.length > 2) {
               this.__f_g_a83dd0ccbffe = Math.max(G3DUtils.__m_a_5c35a9eb1218(var2[2]), 0);
               this.__f_h_a83dd0ccbffe = Math.max(G3DUtils.__m_a_5c35a9eb1218(var2[3]), 0);
               return;
            }
      }
   }
}
