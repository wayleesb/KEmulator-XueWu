package javax.microedition.m3g;

public class RayIntersection {
   float[] __f_a_06b4556eb205 = new float[6];
   float[] __f_b_06b4556eb205;
   Node __f_a_fc7b74858bab;
   int __f_a_a83dd0ccbffe;
   float __f_a_f67ab10ad4e4;
   float[] __f_c_06b4556eb205;
   float[] __f_d_06b4556eb205;
   private float __f_b_f67ab10ad4e4;
   private Node __f_b_fc7b74858bab;
   private float __f_c_f67ab10ad4e4;
   private float __f_d_f67ab10ad4e4;
   private Camera __f_a_23ebd5e86ddb;

   public RayIntersection() {
      this.__f_a_06b4556eb205[5] = 1.0F;
      this.__f_a_fc7b74858bab = null;
      this.__f_a_a83dd0ccbffe = 0;
      this.__f_a_f67ab10ad4e4 = 0.0F;
      this.__f_b_06b4556eb205 = new float[3];
      this.__f_b_06b4556eb205[2] = 1.0F;
      this.__f_c_06b4556eb205 = new float[Graphics3D.NumTextureUnits];
      this.__f_d_06b4556eb205 = new float[Graphics3D.NumTextureUnits];
   }

   public Node getIntersected() {
      return this.__f_a_fc7b74858bab;
   }

   public void getRay(float[] var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.length < 6) {
         throw new IllegalArgumentException();
      } else {
         var1[0] = this.__f_a_06b4556eb205[0];
         var1[1] = this.__f_a_06b4556eb205[1];
         var1[2] = this.__f_a_06b4556eb205[2];
         var1[3] = this.__f_a_06b4556eb205[3] - this.__f_a_06b4556eb205[0];
         var1[4] = this.__f_a_06b4556eb205[4] - this.__f_a_06b4556eb205[1];
         var1[5] = this.__f_a_06b4556eb205[5] - this.__f_a_06b4556eb205[2];
      }
   }

   public float getDistance() {
      return this.__f_a_f67ab10ad4e4;
   }

   public int getSubmeshIndex() {
      return this.__f_a_a83dd0ccbffe;
   }

   public float getTextureS(int var1) {
      if (var1 >= 0 && var1 < Graphics3D.NumTextureUnits) {
         return this.__f_c_06b4556eb205[var1];
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public float getTextureT(int var1) {
      if (var1 >= 0 && var1 < Graphics3D.NumTextureUnits) {
         return this.__f_d_06b4556eb205[var1];
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public float getNormalX() {
      return this.__f_b_06b4556eb205[0];
   }

   public float getNormalY() {
      return this.__f_b_06b4556eb205[1];
   }

   public float getNormalZ() {
      return this.__f_b_06b4556eb205[2];
   }

   protected Node getRoot() {
      return this.__f_b_fc7b74858bab;
   }

   protected Camera getCamera() {
      return this.__f_a_23ebd5e86ddb;
   }

   protected float getPickX() {
      return this.__f_c_f67ab10ad4e4;
   }

   protected float getPickY() {
      return this.__f_d_f67ab10ad4e4;
   }

   protected void startPick(Node var1, float[] var2, float var3, float var4, Camera var5) {
      this.__f_b_fc7b74858bab = var1;
      this.__f_a_06b4556eb205 = var2;
      this.__f_c_f67ab10ad4e4 = var3;
      this.__f_d_f67ab10ad4e4 = var4;
      this.__f_a_23ebd5e86ddb = var5;
      this.__f_b_f67ab10ad4e4 = 3.4028235E38F;
   }

   protected boolean testDistance(float var1) {
      return var1 > 0.0F && var1 < this.__f_b_f67ab10ad4e4;
   }

   protected boolean endPick(float var1, float[] var2, float[] var3, int var4, Node var5, float var6, float[] var7) {
      if (var1 > 0.0F && var1 < this.__f_b_f67ab10ad4e4) {
         if (var2 != null && var3 != null) {
            for(int var9 = 0; var9 < var2.length; ++var9) {
               this.__f_c_06b4556eb205[var9] = var2[var9];
               this.__f_d_06b4556eb205[var9] = var3[var9];
            }
         } else {
            for(int var8 = 0; var8 < this.__f_c_06b4556eb205.length; ++var8) {
               this.__f_c_06b4556eb205[var8] = 0.0F;
               this.__f_d_06b4556eb205[var8] = 0.0F;
            }
         }

         float[] var11;
         byte var10001;
         float var10002;
         label26: {
            this.__f_a_a83dd0ccbffe = var4;
            this.__f_a_f67ab10ad4e4 = var6;
            this.__f_a_fc7b74858bab = var5;
            RayIntersection var10000;
            if (var7 != null) {
               this.__f_b_06b4556eb205[0] = var7[0];
               this.__f_b_06b4556eb205[1] = var7[1];
               this.__f_b_06b4556eb205[2] = var7[2];
               float var10;
               if ((var10 = (float)Math.sqrt((double)(var7[0] * var7[0] + var7[1] * var7[1] + var7[2] * var7[2]))) > 1.0E-5F) {
                  this.__f_b_06b4556eb205[0] /= var10;
                  this.__f_b_06b4556eb205[1] /= var10;
                  var11 = this.__f_b_06b4556eb205;
                  var10001 = 2;
                  var10002 = this.__f_b_06b4556eb205[2] / var10;
                  break label26;
               }

               var10000 = this;
            } else {
               var10000 = this;
            }

            var10000.__f_b_06b4556eb205[0] = 0.0F;
            this.__f_b_06b4556eb205[1] = 0.0F;
            var11 = this.__f_b_06b4556eb205;
            var10001 = 2;
            var10002 = 1.0F;
         }

         var11[var10001] = var10002;
         this.__f_b_f67ab10ad4e4 = var1;
         return true;
      } else {
         return false;
      }
   }
}
