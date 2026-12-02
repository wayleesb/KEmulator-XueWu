package javax.microedition.m3g;

import emulator.graphics3D.Recovered_c1153893cdb8;

public abstract class Transformable extends Object3D {
   float[] __f_a_06b4556eb205;
   float[] __f_b_06b4556eb205 = new float[3];
   Recovered_c1153893cdb8 __f_a_0ec23b80e14e;
   Transform __f_a_761b728e6cdc = new Transform();

   Transformable() {
      this.__f_a_0ec23b80e14e = new Recovered_c1153893cdb8(0.0F, 0.0F, 0.0F, 1.0F);
      this.__f_a_06b4556eb205 = new float[3];
      this.__f_a_06b4556eb205[0] = this.__f_a_06b4556eb205[1] = this.__f_a_06b4556eb205[2] = 1.0F;
   }

   public void setOrientation(float var1, float var2, float var3, float var4) {
      if (var1 != 0.0F && var2 == 0.0F && var3 == 0.0F && var4 == 0.0F) {
         throw new IllegalArgumentException();
      } else {
         this.__f_a_0ec23b80e14e.__m_a_f2b6a9055bcd(var1, var2, var3, var4);
      }
   }

   public void getOrientation(float[] var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.length < 4) {
         throw new IllegalArgumentException();
      } else {
         this.__f_a_0ec23b80e14e.__m_b_43a124593b19(var1);
      }
   }

   public void preRotate(float var1, float var2, float var3, float var4) {
      if (var1 != 0.0F && var2 == 0.0F && var3 == 0.0F && var4 == 0.0F) {
         throw new IllegalArgumentException();
      } else {
         Recovered_c1153893cdb8 var5;
         (var5 = new Recovered_c1153893cdb8()).__m_a_f2b6a9055bcd(var1, var2, var3, var4);
         var5.__m_b_d51e56a7566e(this.__f_a_0ec23b80e14e);
         this.__f_a_0ec23b80e14e.__m_a_d51e56a7566e(var5);
      }
   }

   public void postRotate(float var1, float var2, float var3, float var4) {
      if (var1 != 0.0F && var2 == 0.0F && var3 == 0.0F && var4 == 0.0F) {
         throw new IllegalArgumentException();
      } else {
         Recovered_c1153893cdb8 var5;
         (var5 = new Recovered_c1153893cdb8()).__m_a_f2b6a9055bcd(var1, var2, var3, var4);
         this.__f_a_0ec23b80e14e.__m_b_d51e56a7566e(var5);
      }
   }

   public void setScale(float var1, float var2, float var3) {
      this.__f_a_06b4556eb205[0] = var1;
      this.__f_a_06b4556eb205[1] = var2;
      this.__f_a_06b4556eb205[2] = var3;
   }

   public void scale(float var1, float var2, float var3) {
      this.__f_a_06b4556eb205[0] *= var1;
      this.__f_a_06b4556eb205[1] *= var2;
      this.__f_a_06b4556eb205[2] *= var3;
   }

   public void getScale(float[] var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.length < 3) {
         throw new IllegalArgumentException();
      } else {
         System.arraycopy(this.__f_a_06b4556eb205, 0, var1, 0, 3);
      }
   }

   public void setTranslation(float var1, float var2, float var3) {
      this.__f_b_06b4556eb205[0] = var1;
      this.__f_b_06b4556eb205[1] = var2;
      this.__f_b_06b4556eb205[2] = var3;
   }

   public void translate(float var1, float var2, float var3) {
      this.__f_b_06b4556eb205[0] += var1;
      this.__f_b_06b4556eb205[1] += var2;
      this.__f_b_06b4556eb205[2] += var3;
   }

   public void getTranslation(float[] var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.length < 3) {
         throw new IllegalArgumentException();
      } else {
         System.arraycopy(this.__f_b_06b4556eb205, 0, var1, 0, 3);
      }
   }

   public void setTransform(Transform var1) {
      if (var1 == null) {
         this.__f_a_761b728e6cdc.setIdentity();
      } else {
         this.__f_a_761b728e6cdc.set(var1);
      }
   }

   public void getTransform(Transform var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         var1.set(this.__f_a_761b728e6cdc);
      }
   }

   public void getCompositeTransform(Transform var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         var1.setIdentity();
         var1.postTranslate(this.__f_b_06b4556eb205[0], this.__f_b_06b4556eb205[1], this.__f_b_06b4556eb205[2]);
         var1.postRotateQuat(
            this.__f_a_0ec23b80e14e.__f_a_f67ab10ad4e4,
            this.__f_a_0ec23b80e14e.__f_b_f67ab10ad4e4,
            this.__f_a_0ec23b80e14e.__f_c_f67ab10ad4e4,
            this.__f_a_0ec23b80e14e.__f_d_f67ab10ad4e4
         );
         var1.postScale(this.__f_a_06b4556eb205[0], this.__f_a_06b4556eb205[1], this.__f_a_06b4556eb205[2]);
         var1.postMultiply(this.__f_a_761b728e6cdc);
      }
   }

   protected void updateProperty(int var1, float[] var2) {
      switch(var1) {
         case 268:
            this.__f_a_0ec23b80e14e.__m_a_43a124593b19(var2);
            this.__f_a_0ec23b80e14e.__m_a_da8c82d5d403();
            return;
         case 270:
            if (var2.length == 1) {
               this.__f_a_06b4556eb205[0] = this.__f_a_06b4556eb205[1] = this.__f_a_06b4556eb205[2] = var2[0];
               return;
            }

            this.__f_a_06b4556eb205[0] = var2[0];
            this.__f_a_06b4556eb205[1] = var2[1];
            this.__f_a_06b4556eb205[2] = var2[2];
            return;
         case 275:
            this.__f_b_06b4556eb205[0] = var2[0];
            this.__f_b_06b4556eb205[1] = var2[1];
            this.__f_b_06b4556eb205[2] = var2[2];
            return;
         default:
            super.updateProperty(var1, var2);
      }
   }

   protected Object3D duplicateObject() {
      Transformable var1;
      (var1 = (Transformable)super.duplicateObject()).__f_a_0ec23b80e14e = new Recovered_c1153893cdb8(this.__f_a_0ec23b80e14e);
      var1.__f_a_761b728e6cdc = new Transform(this.__f_a_761b728e6cdc);
      var1.__f_b_06b4556eb205 = (float[])this.__f_b_06b4556eb205.clone();
      var1.__f_a_06b4556eb205 = (float[])this.__f_a_06b4556eb205.clone();
      return var1;
   }
}
