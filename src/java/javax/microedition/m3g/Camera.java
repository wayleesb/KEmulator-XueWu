package javax.microedition.m3g;

import emulator.graphics3D.G3DUtils;

public class Camera extends Node {
   public static final int GENERIC = 48;
   public static final int PARALLEL = 49;
   public static final int PERSPECTIVE = 50;
   private int __f_b_a83dd0ccbffe = 48;
   private Transform __f_b_761b728e6cdc = new Transform();
   private float[] __f_c_06b4556eb205 = new float[4];

   protected Object3D duplicateObject() {
      Camera var1;
      (var1 = (Camera)super.duplicateObject()).__f_b_761b728e6cdc = new Transform(this.__f_b_761b728e6cdc);
      var1.__f_c_06b4556eb205 = (float[])this.__f_c_06b4556eb205.clone();
      return var1;
   }

   public Camera() {
      this.__f_c_06b4556eb205[0] = 2.0F;
      this.__f_c_06b4556eb205[1] = 1.0F;
      this.__f_c_06b4556eb205[2] = -1.0F;
      this.__f_c_06b4556eb205[3] = 1.0F;
   }

   public void setParallel(float var1, float var2, float var3, float var4) {
      if (!(var1 <= 0.0F) && !(var2 <= 0.0F)) {
         this.__f_c_06b4556eb205[0] = var1;
         this.__f_c_06b4556eb205[1] = var2;
         this.__f_c_06b4556eb205[2] = var3;
         this.__f_c_06b4556eb205[3] = var4;
         this.__f_b_a83dd0ccbffe = 49;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void setPerspective(float var1, float var2, float var3, float var4) {
      if (!(var1 <= 0.0F) && !(var1 >= 180.0F) && !(var2 <= 0.0F) && !(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         this.__f_c_06b4556eb205[0] = var1;
         this.__f_c_06b4556eb205[1] = var2;
         this.__f_c_06b4556eb205[2] = var3;
         this.__f_c_06b4556eb205[3] = var4;
         this.__f_b_a83dd0ccbffe = 50;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void setGeneric(Transform var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         this.__f_b_761b728e6cdc.set(var1);
      }
   }

   public int getProjection(Transform var1) {
      if (var1 != null) {
         if (this.__f_b_a83dd0ccbffe == 49) {
            float var2 = this.__f_c_06b4556eb205[0];
            float var3 = this.__f_c_06b4556eb205[1] * var2;
            float var4;
            if ((var4 = this.__f_c_06b4556eb205[3] - this.__f_c_06b4556eb205[2]) == 0.0F) {
               throw new ArithmeticException("near == far");
            }

            float[] var5;
            (var5 = new float[16])[0] = 2.0F / var3;
            var5[5] = 2.0F / var2;
            var5[10] = -2.0F / var4;
            var5[11] = -(this.__f_c_06b4556eb205[2] + this.__f_c_06b4556eb205[3]) / var4;
            var5[15] = 1.0F;
            var1.set(var5);
         } else if (this.__f_b_a83dd0ccbffe == 50) {
            float var6 = (float)Math.tan(Math.toRadians((double)(this.__f_c_06b4556eb205[0] / 2.0F)));
            float var7 = this.__f_c_06b4556eb205[1] * var6;
            float var8;
            if ((var8 = this.__f_c_06b4556eb205[3] - this.__f_c_06b4556eb205[2]) == 0.0F) {
               throw new ArithmeticException("near == far");
            }

            float[] var9;
            (var9 = new float[16])[0] = 1.0F / var7;
            var9[5] = 1.0F / var6;
            var9[10] = -(this.__f_c_06b4556eb205[2] + this.__f_c_06b4556eb205[3]) / var8;
            var9[11] = -2.0F * this.__f_c_06b4556eb205[2] * this.__f_c_06b4556eb205[3] / var8;
            var9[14] = -1.0F;
            var1.set(var9);
         } else {
            var1.set(this.__f_b_761b728e6cdc);
         }
      }

      return this.__f_b_a83dd0ccbffe;
   }

   public int getProjection(float[] var1) {
      if (var1 != null && var1.length < 4) {
         throw new IllegalArgumentException();
      } else {
         if (var1 != null && this.__f_b_a83dd0ccbffe != 48) {
            System.arraycopy(this.__f_c_06b4556eb205, 0, var1, 0, 4);
         }

         return this.__f_b_a83dd0ccbffe;
      }
   }

   protected void updateProperty(int var1, float[] var2) {
      if (this.__f_b_a83dd0ccbffe != 48) {
         switch(var1) {
            case 263:
               this.__f_c_06b4556eb205[3] = this.__f_b_a83dd0ccbffe != 50 ? var2[0] : G3DUtils.__m_a_f6c4892e3938(var2[0]);
               return;
            case 264:
               this.__f_c_06b4556eb205[0] = this.__f_b_a83dd0ccbffe != 50
                  ? G3DUtils.__m_a_f6c4892e3938(var2[0])
                  : G3DUtils.__m_a_ef9a6720f72a(var2[0], 0.0F, 180.0F);
               return;
            case 265:
            case 266:
            default:
               break;
            case 267:
               this.__f_c_06b4556eb205[2] = this.__f_b_a83dd0ccbffe != 50 ? var2[0] : G3DUtils.__m_a_f6c4892e3938(var2[0]);
               return;
         }
      }

      super.updateProperty(var1, var2);
   }

   protected boolean rayIntersect(int var1, float[] var2, RayIntersection var3, Transform var4) {
      return false;
   }
}
