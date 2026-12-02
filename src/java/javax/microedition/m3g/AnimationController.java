package javax.microedition.m3g;

public class AnimationController extends Object3D {
   private int __f_b_a83dd0ccbffe = 0;
   private int __f_c_a83dd0ccbffe = 0;
   private int __f_d_a83dd0ccbffe;
   private float __f_a_f67ab10ad4e4;
   private float __f_b_f67ab10ad4e4 = 1.0F;
   private float __f_c_f67ab10ad4e4 = 1.0F;

   public AnimationController() {
      this.__f_d_a83dd0ccbffe = 0;
      this.__f_a_f67ab10ad4e4 = 0.0F;
   }

   public void setActiveInterval(int var1, int var2) {
      if (var1 > var2) {
         throw new IllegalArgumentException();
      } else {
         this.__f_b_a83dd0ccbffe = var1;
         this.__f_c_a83dd0ccbffe = var2;
      }
   }

   public int getActiveIntervalStart() {
      return this.__f_b_a83dd0ccbffe;
   }

   public int getActiveIntervalEnd() {
      return this.__f_c_a83dd0ccbffe;
   }

   public void setSpeed(float var1, int var2) {
      this.__f_a_f67ab10ad4e4 = this.getPosition(var2);
      this.__f_d_a83dd0ccbffe = var2;
      this.__f_c_f67ab10ad4e4 = var1;
   }

   public float getSpeed() {
      return this.__f_c_f67ab10ad4e4;
   }

   public void setPosition(float var1, int var2) {
      this.__f_a_f67ab10ad4e4 = var1;
      this.__f_d_a83dd0ccbffe = var2;
   }

   public float getPosition(int var1) {
      return this.__f_a_f67ab10ad4e4 + this.__f_c_f67ab10ad4e4 * (float)(var1 - this.__f_d_a83dd0ccbffe);
   }

   public int getRefWorldTime() {
      return this.__f_d_a83dd0ccbffe;
   }

   public void setWeight(float var1) {
      if (var1 < 0.0F) {
         throw new IllegalArgumentException();
      } else {
         this.__f_b_f67ab10ad4e4 = var1;
      }
   }

   public float getWeight() {
      return this.__f_b_f67ab10ad4e4;
   }

   protected boolean isActive(int var1) {
      if (this.__f_b_a83dd0ccbffe == this.__f_c_a83dd0ccbffe) {
         return true;
      } else {
         return var1 >= this.__f_b_a83dd0ccbffe && var1 < this.__f_c_a83dd0ccbffe;
      }
   }

   protected int timeToActivation(int var1) {
      if (var1 < this.__f_b_a83dd0ccbffe) {
         return this.__f_b_a83dd0ccbffe - var1;
      } else {
         return var1 >= this.__f_c_a83dd0ccbffe ? 2147483647 : 0;
      }
   }

   protected int timeToDeactivation(int var1) {
      return var1 < this.__f_c_a83dd0ccbffe ? this.__f_c_a83dd0ccbffe - var1 : 2147483647;
   }
}
