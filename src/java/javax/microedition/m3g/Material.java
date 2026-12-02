package javax.microedition.m3g;

import emulator.graphics3D.G3DUtils;

public class Material extends Object3D {
   public static final int AMBIENT = 1024;
   public static final int DIFFUSE = 2048;
   public static final int EMISSIVE = 4096;
   public static final int SPECULAR = 8192;
   private boolean __f_a_bbeebd879e1d = false;
   private int __f_b_a83dd0ccbffe = 3355443;
   private int __f_c_a83dd0ccbffe = -3355444;
   private int __f_d_a83dd0ccbffe = 0;
   private int __f_e_a83dd0ccbffe = 0;
   private float __f_a_f67ab10ad4e4 = 0.0F;

   public void setColor(int var1, int var2) {
      if ((var1 & 1024) == 0 && (var1 & 2048) == 0 && (var1 & 4096) == 0 && (var1 & 8192) == 0) {
         throw new IllegalArgumentException();
      } else {
         if ((var1 & 1024) != 0) {
            this.__f_b_a83dd0ccbffe = var2;
         }

         if ((var1 & 2048) != 0) {
            this.__f_c_a83dd0ccbffe = var2;
         }

         if ((var1 & 4096) != 0) {
            this.__f_d_a83dd0ccbffe = var2;
         }

         if ((var1 & 8192) != 0) {
            this.__f_e_a83dd0ccbffe = var2;
         }
      }
   }

   public int getColor(int var1) {
      if (var1 != 1024 && var1 != 2048 && var1 != 4096 && var1 != 8192) {
         throw new IllegalArgumentException();
      } else if (var1 == 1024) {
         return this.__f_b_a83dd0ccbffe;
      } else if (var1 == 2048) {
         return this.__f_c_a83dd0ccbffe;
      } else if (var1 == 4096) {
         return this.__f_d_a83dd0ccbffe;
      } else {
         return var1 == 8192 ? this.__f_e_a83dd0ccbffe : 0;
      }
   }

   public void setShininess(float var1) {
      if (!(var1 < 0.0F) && !(var1 > 128.0F)) {
         this.__f_a_f67ab10ad4e4 = var1;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public float getShininess() {
      return this.__f_a_f67ab10ad4e4;
   }

   public void setVertexColorTrackingEnable(boolean var1) {
      this.__f_a_bbeebd879e1d = var1;
   }

   public boolean isVertexColorTrackingEnabled() {
      return this.__f_a_bbeebd879e1d;
   }

   protected void updateProperty(int var1, float[] var2) {
      switch(var1) {
         case 256:
            this.__f_c_a83dd0ccbffe = this.__f_c_a83dd0ccbffe & 16777215 | G3DUtils.__m_a_24a9e9c85d51(var2) & 0xFF000000;
            return;
         case 257:
            this.__f_b_a83dd0ccbffe = G3DUtils.__m_a_24a9e9c85d51(var2);
            return;
         case 258:
         case 259:
         case 260:
         case 263:
         case 264:
         case 265:
         case 266:
         case 267:
         case 268:
         case 269:
         case 270:
         default:
            super.updateProperty(var1, var2);
            return;
         case 261:
            this.__f_c_a83dd0ccbffe = this.__f_c_a83dd0ccbffe & 0xFF000000 | G3DUtils.__m_a_24a9e9c85d51(var2) & 16777215;
            return;
         case 262:
            this.__f_d_a83dd0ccbffe = G3DUtils.__m_a_24a9e9c85d51(var2);
            return;
         case 271:
            this.__f_a_f67ab10ad4e4 = G3DUtils.__m_a_ef9a6720f72a(var2[0], 0.0F, 128.0F);
            return;
         case 272:
            this.__f_e_a83dd0ccbffe = G3DUtils.__m_a_24a9e9c85d51(var2);
      }
   }
}
