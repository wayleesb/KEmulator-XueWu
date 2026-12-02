package com.mascotcapsule.micro3d.v3;

public class FigureLayout {
   private AffineTrans[] __f_a_bb00af929bf1;
   private AffineTrans __f_a_c79a56dac375;
   private int __f_a_a83dd0ccbffe;
   private int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private int __f_e_a83dd0ccbffe;
   private int __f_f_a83dd0ccbffe;
   public int mPersNear;
   public int mPersFar;
   public int mPersAngle;
   public int mPersWidth;
   public int mPersHeight;
   public int mLayoutType;

   public FigureLayout() {
      this.setAffineTrans((AffineTrans)null);
      this.__f_a_a83dd0ccbffe = 512;
      this.__f_b_a83dd0ccbffe = 512;
   }

   public FigureLayout(AffineTrans var1, int var2, int var3, int var4, int var5) {
      this.setAffineTrans(var1);
      this.__f_a_a83dd0ccbffe = var2;
      this.__f_b_a83dd0ccbffe = var3;
      this.__f_c_a83dd0ccbffe = var4;
      this.__f_d_a83dd0ccbffe = var5;
   }

   public final AffineTrans getAffineTrans() {
      return this.__f_a_c79a56dac375;
   }

   public final void setAffineTrans(AffineTrans var1) {
      if (var1 == null) {
         (var1 = new AffineTrans()).setIdentity();
      }

      if (this.__f_a_bb00af929bf1 == null) {
         this.__f_a_bb00af929bf1 = new AffineTrans[1];
         this.__f_a_bb00af929bf1[0] = var1;
      }

      this.__f_a_c79a56dac375 = var1;
   }

   /** @deprecated */
   public final void setAffineTransArray(AffineTrans[] var1) {
      this.setAffineTrans(var1);
   }

   public final void setAffineTrans(AffineTrans[] var1) {
      if (var1 != null && var1.length != 0) {
         for(int var2 = 0; var2 < var1.length; ++var2) {
            if (var1[var2] == null) {
               throw Util3D.__f_a_4627b56b722d;
            }
         }

         this.__f_a_bb00af929bf1 = var1;
      } else {
         throw Util3D.__f_a_4627b56b722d;
      }
   }

   public final void selectAffineTrans(int var1) {
      if (this.__f_a_bb00af929bf1 != null && var1 >= 0 && var1 < this.__f_a_bb00af929bf1.length) {
         this.__f_a_c79a56dac375 = this.__f_a_bb00af929bf1[var1];
      } else {
         throw Util3D.__f_a_c5723fe77a7f;
      }
   }

   public final int getScaleX() {
      return this.__f_a_a83dd0ccbffe;
   }

   public final int getScaleY() {
      return this.__f_b_a83dd0ccbffe;
   }

   public final void setScale(int var1, int var2) {
      this.__f_a_a83dd0ccbffe = var1;
      this.__f_b_a83dd0ccbffe = var2;
      this.mLayoutType = 0;
   }

   public final int getParallelWidth() {
      return this.__f_e_a83dd0ccbffe;
   }

   public final int getParallelHeight() {
      return this.__f_f_a83dd0ccbffe;
   }

   public final void setParallelSize(int var1, int var2) {
      if (var1 >= 0 && var2 >= 0) {
         this.__f_e_a83dd0ccbffe = var1;
         this.__f_f_a83dd0ccbffe = var2;
         this.mLayoutType = 1;
      } else {
         throw Util3D.__f_a_1c44aa5e7a9b;
      }
   }

   public final int getCenterX() {
      return this.__f_c_a83dd0ccbffe;
   }

   public final int getCenterY() {
      return this.__f_d_a83dd0ccbffe;
   }

   public final void setCenter(int var1, int var2) {
      this.__f_c_a83dd0ccbffe = var1;
      this.__f_d_a83dd0ccbffe = var2;
   }

   public final void setPerspective(int var1, int var2, int var3) {
      if (var1 < var2 && var1 >= 1 && var1 <= 32766 && var2 >= 2 && var2 <= 32767 && var3 > 0 && var3 < 2048) {
         this.mPersNear = var1;
         this.mPersFar = var2;
         this.mPersAngle = var3;
         this.mLayoutType = 2;
      } else {
         throw Util3D.__f_a_1c44aa5e7a9b;
      }
   }

   public final void setPerspective(int var1, int var2, int var3, int var4) {
      if (var1 < var2 && var1 >= 1 && var1 <= 32766 && var2 >= 2 && var2 <= 32767 && var3 >= 0 && var4 >= 0) {
         this.mPersNear = var1;
         this.mPersFar = var2;
         this.mPersWidth = var3;
         this.mPersHeight = var4;
         this.mLayoutType = 3;
      } else {
         throw Util3D.__f_a_1c44aa5e7a9b;
      }
   }
}
