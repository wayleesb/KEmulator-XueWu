package com.mascotcapsule.micro3d.v3;

public class Vector3D {
   public int __f_x_a83dd0ccbffe;
   public int __f_y_a83dd0ccbffe;
   public int __f_z_a83dd0ccbffe;

   public Vector3D() {
   }

   public Vector3D(Vector3D var1) {
      this.set(var1);
   }

   public Vector3D(int var1, int var2, int var3) {
      this.__f_x_a83dd0ccbffe = var1;
      this.__f_y_a83dd0ccbffe = var2;
      this.__f_z_a83dd0ccbffe = var3;
   }

   public final int getX() {
      return this.__f_x_a83dd0ccbffe;
   }

   public final int getY() {
      return this.__f_y_a83dd0ccbffe;
   }

   public final int getZ() {
      return this.__f_z_a83dd0ccbffe;
   }

   public final void setX(int var1) {
      this.__f_x_a83dd0ccbffe = var1;
   }

   public final void setY(int var1) {
      this.__f_y_a83dd0ccbffe = var1;
   }

   public final void setZ(int var1) {
      this.__f_z_a83dd0ccbffe = var1;
   }

   public final void set(Vector3D var1) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         this.__f_x_a83dd0ccbffe = var1.__f_x_a83dd0ccbffe;
         this.__f_y_a83dd0ccbffe = var1.__f_y_a83dd0ccbffe;
         this.__f_z_a83dd0ccbffe = var1.__f_z_a83dd0ccbffe;
      }
   }

   public final void set(int var1, int var2, int var3) {
      this.__f_x_a83dd0ccbffe = var1;
      this.__f_y_a83dd0ccbffe = var2;
      this.__f_z_a83dd0ccbffe = var3;
   }

   public final void unit() {
      int var2;
      if ((
            var2 = Util3D.sqrt(
               this.__f_x_a83dd0ccbffe * this.__f_x_a83dd0ccbffe
                  + this.__f_y_a83dd0ccbffe * this.__f_y_a83dd0ccbffe
                  + this.__f_z_a83dd0ccbffe * this.__f_z_a83dd0ccbffe
            )
         )
         == 0) {
         var2 = 1;
      }

      this.__f_x_a83dd0ccbffe = (this.__f_x_a83dd0ccbffe << 12) / var2;
      this.__f_y_a83dd0ccbffe = (this.__f_y_a83dd0ccbffe << 12) / var2;
      this.__f_z_a83dd0ccbffe = (this.__f_z_a83dd0ccbffe << 12) / var2;
   }

   public final int innerProduct(Vector3D var1) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         return this.__f_x_a83dd0ccbffe * var1.__f_x_a83dd0ccbffe
            + this.__f_y_a83dd0ccbffe * var1.__f_y_a83dd0ccbffe
            + this.__f_z_a83dd0ccbffe * var1.__f_z_a83dd0ccbffe;
      }
   }

   public final void outerProduct(Vector3D var1) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         Vector3D var2;
         (var2 = new Vector3D()).__f_x_a83dd0ccbffe = this.__f_y_a83dd0ccbffe * var1.__f_z_a83dd0ccbffe - this.__f_z_a83dd0ccbffe * var1.__f_y_a83dd0ccbffe
            >> 12;
         var2.__f_y_a83dd0ccbffe = this.__f_z_a83dd0ccbffe * var1.__f_x_a83dd0ccbffe - this.__f_x_a83dd0ccbffe * var1.__f_z_a83dd0ccbffe >> 12;
         var2.__f_z_a83dd0ccbffe = this.__f_x_a83dd0ccbffe * var1.__f_y_a83dd0ccbffe - this.__f_y_a83dd0ccbffe * var1.__f_x_a83dd0ccbffe >> 12;
         var1.set(var2);
      }
   }

   public static final int innerProduct(Vector3D var0, Vector3D var1) {
      if (var0 != null && var1 != null) {
         return var0.__f_x_a83dd0ccbffe * var1.__f_x_a83dd0ccbffe
            + var0.__f_y_a83dd0ccbffe * var1.__f_y_a83dd0ccbffe
            + var0.__f_z_a83dd0ccbffe * var1.__f_z_a83dd0ccbffe;
      } else {
         throw Util3D.__f_a_4627b56b722d;
      }
   }

   public static final Vector3D outerProduct(Vector3D var0, Vector3D var1) {
      if (var0 != null && var1 != null) {
         Vector3D var2;
         (var2 = new Vector3D()).__f_x_a83dd0ccbffe = var0.__f_y_a83dd0ccbffe * var1.__f_z_a83dd0ccbffe - var0.__f_z_a83dd0ccbffe * var1.__f_y_a83dd0ccbffe
            >> 12;
         var2.__f_y_a83dd0ccbffe = var0.__f_z_a83dd0ccbffe * var1.__f_x_a83dd0ccbffe - var0.__f_x_a83dd0ccbffe * var1.__f_z_a83dd0ccbffe >> 12;
         var2.__f_z_a83dd0ccbffe = var0.__f_x_a83dd0ccbffe * var1.__f_y_a83dd0ccbffe - var0.__f_y_a83dd0ccbffe * var1.__f_x_a83dd0ccbffe >> 12;
         return var2;
      } else {
         throw Util3D.__f_a_4627b56b722d;
      }
   }
}
