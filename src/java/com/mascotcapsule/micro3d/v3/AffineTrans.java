package com.mascotcapsule.micro3d.v3;

public class AffineTrans {
   public int m00;
   public int m01;
   public int m02;
   public int m03;
   public int m10;
   public int m11;
   public int m12;
   public int m13;
   public int m20;
   public int m21;
   public int m22;
   public int m23;

   public AffineTrans() {
   }

   public AffineTrans(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11, int var12) {
      this.set(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public AffineTrans(AffineTrans var1) {
      this.set(var1);
   }

   public AffineTrans(int[][] var1) {
      this.set(var1);
   }

   public AffineTrans(int[] var1) {
      this.set(var1);
   }

   public AffineTrans(int[] var1, int var2) {
      this.set(var1, var2);
   }

   public final void setIdentity() {
      this.m00 = 4096;
      this.m10 = 0;
      this.m20 = 0;
      this.m01 = 0;
      this.m11 = 4096;
      this.m21 = 0;
      this.m02 = 0;
      this.m12 = 0;
      this.m22 = 4096;
      this.m03 = 0;
      this.m13 = 0;
      this.m23 = 0;
   }

   public final void get(int[] var1) {
      this.get(var1, 0);
   }

   public final void get(int[] var1, int var2) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else if (var2 >= 0 && var1.length - var2 >= 12) {
         var1[var2++] = this.m00;
         var1[var2++] = this.m01;
         var1[var2++] = this.m02;
         var1[var2++] = this.m03;
         var1[var2++] = this.m10;
         var1[var2++] = this.m11;
         var1[var2++] = this.m12;
         var1[var2++] = this.m13;
         var1[var2++] = this.m20;
         var1[var2++] = this.m21;
         var1[var2++] = this.m22;
         var1[var2] = this.m23;
      } else {
         throw Util3D.__f_a_1c44aa5e7a9b;
      }
   }

   public final void set(int[] var1, int var2) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else if (var2 >= 0 && var1.length - var2 >= 12) {
         this.m00 = var1[var2++];
         this.m01 = var1[var2++];
         this.m02 = var1[var2++];
         this.m03 = var1[var2++];
         this.m10 = var1[var2++];
         this.m11 = var1[var2++];
         this.m12 = var1[var2++];
         this.m13 = var1[var2++];
         this.m20 = var1[var2++];
         this.m21 = var1[var2++];
         this.m22 = var1[var2++];
         this.m23 = var1[var2];
      } else {
         throw Util3D.__f_a_1c44aa5e7a9b;
      }
   }

   public final void set(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11, int var12) {
      this.m00 = var1;
      this.m01 = var2;
      this.m02 = var3;
      this.m03 = var4;
      this.m10 = var5;
      this.m11 = var6;
      this.m12 = var7;
      this.m13 = var8;
      this.m20 = var9;
      this.m21 = var10;
      this.m22 = var11;
      this.m23 = var12;
   }

   public final void set(AffineTrans var1) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         this.m00 = var1.m00;
         this.m01 = var1.m01;
         this.m02 = var1.m02;
         this.m03 = var1.m03;
         this.m10 = var1.m10;
         this.m11 = var1.m11;
         this.m12 = var1.m12;
         this.m13 = var1.m13;
         this.m20 = var1.m20;
         this.m21 = var1.m21;
         this.m22 = var1.m22;
         this.m23 = var1.m23;
      }
   }

   public final void set(int[][] var1) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else if (var1.length < 3) {
         throw Util3D.__f_a_1c44aa5e7a9b;
      } else if (var1[0].length >= 4 && var1[1].length >= 4 && var1[2].length >= 4) {
         this.m00 = var1[0][0];
         this.m01 = var1[0][1];
         this.m02 = var1[0][2];
         this.m03 = var1[0][3];
         this.m10 = var1[1][0];
         this.m11 = var1[1][1];
         this.m12 = var1[1][2];
         this.m13 = var1[1][3];
         this.m20 = var1[2][0];
         this.m21 = var1[2][1];
         this.m22 = var1[2][2];
         this.m23 = var1[2][3];
      } else {
         throw Util3D.__f_a_1c44aa5e7a9b;
      }
   }

   public final void set(int[] var1) {
      this.set(var1, 0);
   }

   public final Vector3D transPoint(Vector3D var1) {
      return this.transform(var1);
   }

   public final Vector3D transform(Vector3D var1) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         Vector3D var2;
         (var2 = new Vector3D()).__f_x_a83dd0ccbffe = (
               var1.__f_x_a83dd0ccbffe * this.m00 + var1.__f_y_a83dd0ccbffe * this.m01 + var1.__f_z_a83dd0ccbffe * this.m02 >> 12
            )
            + this.m03;
         var2.__f_y_a83dd0ccbffe = (var1.__f_x_a83dd0ccbffe * this.m10 + var1.__f_y_a83dd0ccbffe * this.m11 + var1.__f_z_a83dd0ccbffe * this.m12 >> 12)
            + this.m13;
         var2.__f_z_a83dd0ccbffe = (var1.__f_x_a83dd0ccbffe * this.m20 + var1.__f_y_a83dd0ccbffe * this.m21 + var1.__f_z_a83dd0ccbffe * this.m22 >> 12)
            + this.m23;
         return var2;
      }
   }

   public final void setRotationX(int var1) {
      int var2 = Util3D.__m_a_0f7a48eca20d(var1);
      int var3 = Util3D.__m_b_0f7a48eca20d(var1);
      this.m00 = 4096;
      this.m10 = 0;
      this.m20 = 0;
      this.m01 = 0;
      this.m11 = var3;
      this.m21 = var2;
      this.m02 = 0;
      this.m12 = -var2;
      this.m22 = var3;
      this.m03 = 0;
      this.m13 = 0;
      this.m23 = 0;
   }

   public final void setRotationY(int var1) {
      int var2 = Util3D.__m_a_0f7a48eca20d(var1);
      int var3 = Util3D.__m_b_0f7a48eca20d(var1);
      this.m00 = var3;
      this.m10 = 0;
      this.m20 = -var2;
      this.m01 = 0;
      this.m11 = 4096;
      this.m21 = 0;
      this.m02 = var2;
      this.m12 = 0;
      this.m22 = var3;
      this.m03 = 0;
      this.m13 = 0;
      this.m23 = 0;
   }

   public final void setRotationZ(int var1) {
      int var2 = Util3D.__m_a_0f7a48eca20d(var1);
      int var3 = Util3D.__m_b_0f7a48eca20d(var1);
      this.m00 = var3;
      this.m10 = var2;
      this.m20 = 0;
      this.m01 = -var2;
      this.m11 = var3;
      this.m21 = 0;
      this.m02 = 0;
      this.m12 = 0;
      this.m22 = 4096;
      this.m03 = 0;
      this.m13 = 0;
      this.m23 = 0;
   }

   public final void rotationX(int var1) {
      this.setRotationX(var1);
   }

   public final void rotationY(int var1) {
      this.setRotationY(var1);
   }

   public final void rotationZ(int var1) {
      this.setRotationZ(var1);
   }

   public final void multiply(AffineTrans var1) {
      this.mul(var1);
   }

   public final void mul(AffineTrans var1) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         int var2 = var1.m00;
         int var3 = var1.m10;
         int var4 = var1.m20;
         int var5 = var1.m01;
         int var6 = var1.m11;
         int var7 = var1.m21;
         int var8 = var1.m02;
         int var9 = var1.m12;
         int var10 = var1.m22;
         int var11 = var1.m03;
         int var12 = var1.m13;
         int var13 = var1.m23;
         int var14 = this.m00;
         int var15 = this.m01;
         int var16 = this.m02;
         this.m00 = var14 * var2 + var15 * var3 + var16 * var4 >> 12;
         this.m01 = var14 * var5 + var15 * var6 + var16 * var7 >> 12;
         this.m02 = var14 * var8 + var15 * var9 + var16 * var10 >> 12;
         this.m03 += var14 * var11 + var15 * var12 + var16 * var13 >> 12;
         var14 = this.m10;
         var15 = this.m11;
         var16 = this.m12;
         this.m10 = var14 * var2 + var15 * var3 + var16 * var4 >> 12;
         this.m11 = var14 * var5 + var15 * var6 + var16 * var7 >> 12;
         this.m12 = var14 * var8 + var15 * var9 + var16 * var10 >> 12;
         this.m13 += var14 * var11 + var15 * var12 + var16 * var13 >> 12;
         var14 = this.m20;
         var15 = this.m21;
         var16 = this.m22;
         this.m20 = var14 * var2 + var15 * var3 + var16 * var4 >> 12;
         this.m21 = var14 * var5 + var15 * var6 + var16 * var7 >> 12;
         this.m22 = var14 * var8 + var15 * var9 + var16 * var10 >> 12;
         this.m23 += var14 * var11 + var15 * var12 + var16 * var13 >> 12;
      }
   }

   public final void multiply(AffineTrans var1, AffineTrans var2) {
      this.mul(var1, var2);
   }

   public final void mul(AffineTrans var1, AffineTrans var2) {
      if (var1 != null && var2 != null) {
         int var3 = var2.m00;
         int var4 = var2.m10;
         int var5 = var2.m20;
         int var6 = var2.m01;
         int var7 = var2.m11;
         int var8 = var2.m21;
         int var9 = var2.m02;
         int var10 = var2.m12;
         int var11 = var2.m22;
         int var12 = var2.m03;
         int var13 = var2.m13;
         int var14 = var2.m23;
         int var15 = var1.m00;
         int var16 = var1.m01;
         int var17 = var1.m02;
         this.m00 = var15 * var3 + var16 * var4 + var17 * var5 >> 12;
         this.m01 = var15 * var6 + var16 * var7 + var17 * var8 >> 12;
         this.m02 = var15 * var9 + var16 * var10 + var17 * var11 >> 12;
         this.m03 = (var15 * var12 + var16 * var13 + var17 * var14 >> 12) + var1.m03;
         var15 = var1.m10;
         var16 = var1.m11;
         var17 = var1.m12;
         this.m10 = var15 * var3 + var16 * var4 + var17 * var5 >> 12;
         this.m11 = var15 * var6 + var16 * var7 + var17 * var8 >> 12;
         this.m12 = var15 * var9 + var16 * var10 + var17 * var11 >> 12;
         this.m13 = (var15 * var12 + var16 * var13 + var17 * var14 >> 12) + var1.m13;
         var15 = var1.m20;
         var16 = var1.m21;
         var17 = var1.m22;
         this.m20 = var15 * var3 + var16 * var4 + var17 * var5 >> 12;
         this.m21 = var15 * var6 + var16 * var7 + var17 * var8 >> 12;
         this.m22 = var15 * var9 + var16 * var10 + var17 * var11 >> 12;
         this.m23 = (var15 * var12 + var16 * var13 + var17 * var14 >> 12) + var1.m23;
      } else {
         throw Util3D.__f_a_4627b56b722d;
      }
   }

   public final void rotationV(Vector3D var1, int var2) {
      this.setRotation(var1, var2);
   }

   public final void setRotation(Vector3D var1, int var2) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         int var3 = Util3D.__m_a_0f7a48eca20d(var2);
         int var4 = Util3D.__m_b_0f7a48eca20d(var2);
         int var5 = 4096 - var4;
         int var6 = var1.__f_x_a83dd0ccbffe;
         int var7 = var1.__f_y_a83dd0ccbffe;
         int var8 = var1.__f_z_a83dd0ccbffe;
         int var9 = var5 * var6 >> 12;
         int var10 = var5 * var7 >> 12;
         int var11 = var5 * var8 >> 12;
         this.m00 = var9 * var6 + (var4 << 12);
         this.m10 = var9 * var7 + var3 * var8;
         this.m20 = var9 * var8 - var3 * var7;
         this.m01 = var9 * var7 - var3 * var8;
         this.m11 = var10 * var7 + (var4 << 12);
         this.m21 = var10 * var8 + var3 * var6;
         this.m02 = var9 * var7 + var3 * var7;
         this.m12 = var10 * var8 - var3 * var6;
         this.m22 = var11 * var8 + (var4 << 12);
         this.m03 = 0;
         this.m13 = 0;
         this.m23 = 0;
         this.m00 >>= 12;
         this.m10 >>= 12;
         this.m20 >>= 12;
         this.m01 >>= 12;
         this.m11 >>= 12;
         this.m21 >>= 12;
         this.m02 >>= 12;
         this.m12 >>= 12;
         this.m22 >>= 12;
      }
   }

   public final void setViewTrans(Vector3D var1, Vector3D var2, Vector3D var3) {
      this.lookAt(var1, var2, var3);
   }

   public final void lookAt(Vector3D var1, Vector3D var2, Vector3D var3) {
      if (var1 != null && var2 != null && var3 != null) {
         Vector3D var4;
         (var4 = Vector3D.outerProduct(var2, var3)).unit();
         var3 = Vector3D.outerProduct(var4, var2);
         this.m00 = var4.__f_x_a83dd0ccbffe;
         this.m01 = var3.__f_x_a83dd0ccbffe;
         this.m02 = -var2.__f_x_a83dd0ccbffe;
         this.m03 = var1.__f_x_a83dd0ccbffe;
         this.m10 = var4.__f_y_a83dd0ccbffe;
         this.m11 = var3.__f_y_a83dd0ccbffe;
         this.m12 = -var2.__f_y_a83dd0ccbffe;
         this.m13 = var1.__f_y_a83dd0ccbffe;
         this.m20 = var4.__f_z_a83dd0ccbffe;
         this.m21 = var3.__f_z_a83dd0ccbffe;
         this.m22 = -var2.__f_z_a83dd0ccbffe;
         this.m23 = var1.__f_z_a83dd0ccbffe;
      } else {
         throw Util3D.__f_a_4627b56b722d;
      }
   }
}
