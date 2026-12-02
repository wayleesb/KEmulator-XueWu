package com.mascotcapsule.micro3d.v3;

public class Light {
   private Vector3D __f_a_4098984c7822;
   private int __f_a_a83dd0ccbffe;
   private int __f_b_a83dd0ccbffe;

   public Light() {
      this.__f_a_4098984c7822 = new Vector3D(0, 0, 4096);
      this.__f_a_a83dd0ccbffe = 4096;
      this.__f_b_a83dd0ccbffe = 0;
   }

   public Light(Vector3D var1, int var2, int var3) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         this.__f_a_4098984c7822 = var1;
         this.__f_a_a83dd0ccbffe = var2;
         this.__f_b_a83dd0ccbffe = var3;
      }
   }

   /** @deprecated */
   public final int getDirIntensity() {
      return this.getParallelLightIntensity();
   }

   public final int getParallelLightIntensity() {
      return this.__f_a_a83dd0ccbffe;
   }

   /** @deprecated */
   public final void setDirIntensity(int var1) {
      this.setParallelLightIntensity(var1);
   }

   public final void setParallelLightIntensity(int var1) {
      this.__f_a_a83dd0ccbffe = var1;
   }

   /** @deprecated */
   public final int getAmbIntensity() {
      return this.getAmbientIntensity();
   }

   public final int getAmbientIntensity() {
      return this.__f_b_a83dd0ccbffe;
   }

   /** @deprecated */
   public final void setAmbIntensity(int var1) {
      this.setAmbientIntensity(var1);
   }

   public final void setAmbientIntensity(int var1) {
      this.__f_b_a83dd0ccbffe = var1;
   }

   /** @deprecated */
   public final Vector3D getDirection() {
      return this.getParallelLightDirection();
   }

   public final Vector3D getParallelLightDirection() {
      return this.__f_a_4098984c7822;
   }

   /** @deprecated */
   public final void setDirection(Vector3D var1) {
      this.setParallelLightDirection(var1);
   }

   public final void setParallelLightDirection(Vector3D var1) {
      if (var1 == null) {
         throw Util3D.__f_a_4627b56b722d;
      } else {
         this.__f_a_4098984c7822 = var1;
      }
   }
}
