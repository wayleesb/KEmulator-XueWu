package javax.microedition.m3g;

import emulator.graphics3D.Recovered_c1153893cdb8;

public class KeyframeSequence extends Object3D {
   public static final int CONSTANT = 192;
   public static final int LOOP = 193;
   public static final int LINEAR = 176;
   public static final int SLERP = 177;
   public static final int SPLINE = 178;
   public static final int SQUAD = 179;
   public static final int STEP = 180;
   private int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private float[][] __f_a_e4177a12c11d;
   private int[] __f_a_28f5b604679c;
   private int __f_e_a83dd0ccbffe;
   private int __f_f_a83dd0ccbffe;
   private int __f_g_a83dd0ccbffe;
   private int __f_h_a83dd0ccbffe;
   private boolean __f_a_bbeebd879e1d;
   private float[][] __f_b_e4177a12c11d;
   private float[][] __f_c_e4177a12c11d;
   private Recovered_c1153893cdb8[] __f_a_87398b2535e4;
   private Recovered_c1153893cdb8[] __f_b_87398b2535e4;

   protected Object3D duplicateObject() {
      KeyframeSequence var1;
      (var1 = (KeyframeSequence)super.duplicateObject()).__f_a_28f5b604679c = (int[])this.__f_a_28f5b604679c.clone();
      var1.__f_a_e4177a12c11d = new float[this.__f_b_a83dd0ccbffe][this.__f_c_a83dd0ccbffe];
      if (this.__f_d_a83dd0ccbffe == 179) {
         for(int var2 = 0; var2 < this.__f_a_87398b2535e4.length; ++var2) {
            var1.__f_a_87398b2535e4[var2] = new Recovered_c1153893cdb8(this.__f_a_87398b2535e4[var2]);
            var1.__f_b_87398b2535e4[var2] = new Recovered_c1153893cdb8(this.__f_b_87398b2535e4[var2]);
         }

         for(int var3 = 0; var3 < this.__f_b_a83dd0ccbffe; ++var3) {
            var1.__f_a_e4177a12c11d[var3] = (float[])this.__f_a_e4177a12c11d[var3].clone();
         }
      } else if (this.__f_d_a83dd0ccbffe == 178) {
         var1.__f_b_e4177a12c11d = new float[this.__f_b_a83dd0ccbffe][this.__f_c_a83dd0ccbffe];
         var1.__f_c_e4177a12c11d = new float[this.__f_b_a83dd0ccbffe][this.__f_c_a83dd0ccbffe];

         for(int var4 = 0; var4 < this.__f_b_a83dd0ccbffe; ++var4) {
            var1.__f_b_e4177a12c11d[var4] = (float[])this.__f_b_e4177a12c11d[var4].clone();
            var1.__f_c_e4177a12c11d[var4] = (float[])this.__f_c_e4177a12c11d[var4].clone();
            var1.__f_a_e4177a12c11d[var4] = (float[])this.__f_a_e4177a12c11d[var4].clone();
         }
      }

      return var1;
   }

   public KeyframeSequence(int var1, int var2, int var3) {
      if (var1 >= 1 && var2 >= 1 && __m_a_9a6ad9dfe596(var3)) {
         if ((var3 == 177 || var3 == 179) && var2 != 4) {
            throw new IllegalArgumentException();
         } else {
            this.__f_b_a83dd0ccbffe = var1;
            this.__f_c_a83dd0ccbffe = var2;
            this.__f_d_a83dd0ccbffe = var3;
            this.__f_a_e4177a12c11d = new float[var1][var2];
            this.__f_a_28f5b604679c = new int[var1];
            this.__f_h_a83dd0ccbffe = 192;
            this.__f_e_a83dd0ccbffe = 0;
            this.__f_f_a83dd0ccbffe = this.__f_b_a83dd0ccbffe - 1;
            this.__f_g_a83dd0ccbffe = 0;
            this.__f_a_bbeebd879e1d = false;
            if (this.__f_d_a83dd0ccbffe == 178) {
               this.__f_b_e4177a12c11d = new float[var1][var2];
               this.__f_c_e4177a12c11d = new float[var1][var2];
            } else {
               if (this.__f_d_a83dd0ccbffe == 179) {
                  this.__f_a_87398b2535e4 = new Recovered_c1153893cdb8[var1];
                  this.__f_b_87398b2535e4 = new Recovered_c1153893cdb8[var1];

                  for(int var4 = 0; var4 < var1; ++var4) {
                     this.__f_a_87398b2535e4[var4] = new Recovered_c1153893cdb8();
                     this.__f_b_87398b2535e4[var4] = new Recovered_c1153893cdb8();
                  }
               }
            }
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static boolean __m_a_9a6ad9dfe596(int var0) {
      return var0 >= 176 && var0 <= 180;
   }

   public int getComponentCount() {
      return this.__f_c_a83dd0ccbffe;
   }

   public int getKeyframeCount() {
      return this.__f_b_a83dd0ccbffe;
   }

   public int getInterpolationType() {
      return this.__f_d_a83dd0ccbffe;
   }

   public void setKeyframe(int var1, int var2, float[] var3) {
      if (var3 == null) {
         throw new NullPointerException();
      } else if (var1 >= 0 && var1 < this.__f_b_a83dd0ccbffe) {
         if (var2 >= 0 && var3.length >= this.__f_c_a83dd0ccbffe) {
            this.__f_a_28f5b604679c[var1] = var2;
            float[] var4 = this.__f_a_e4177a12c11d[var1];
            if (this.__f_d_a83dd0ccbffe != 177 && this.__f_d_a83dd0ccbffe != 179) {
               System.arraycopy(var3, 0, var4, 0, var4.length);
            } else {
               Recovered_c1153893cdb8 var5;
               (var5 = new Recovered_c1153893cdb8(var3[0], var3[1], var3[2], var3[3])).__m_a_da8c82d5d403();
               var4[0] = var5.__f_a_f67ab10ad4e4;
               var4[1] = var5.__f_b_f67ab10ad4e4;
               var4[2] = var5.__f_c_f67ab10ad4e4;
               var4[3] = var5.__f_d_f67ab10ad4e4;
            }

            this.__f_a_bbeebd879e1d = false;
         } else {
            throw new IllegalArgumentException();
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int getKeyframe(int var1, float[] var2) {
      if (var1 >= 0 && var1 < this.__f_b_a83dd0ccbffe) {
         if (var2 != null && var2.length < this.__f_c_a83dd0ccbffe) {
            throw new IllegalArgumentException();
         } else {
            if (var2 != null) {
               System.arraycopy(this.__f_a_e4177a12c11d[var1], 0, var2, 0, this.__f_c_a83dd0ccbffe);
            }

            return this.__f_a_28f5b604679c[var1];
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void setValidRange(int var1, int var2) {
      if (var1 >= 0 && var1 < this.__f_b_a83dd0ccbffe && var2 >= 0 && var2 < this.__f_b_a83dd0ccbffe) {
         this.__f_e_a83dd0ccbffe = var1;
         this.__f_f_a83dd0ccbffe = var2;
         this.__f_a_bbeebd879e1d = false;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int getValidRangeFirst() {
      return this.__f_e_a83dd0ccbffe;
   }

   public int getValidRangeLast() {
      return this.__f_f_a83dd0ccbffe;
   }

   public void setDuration(int var1) {
      this.__f_g_a83dd0ccbffe = var1;
   }

   public int getDuration() {
      return this.__f_g_a83dd0ccbffe;
   }

   public void setRepeatMode(int var1) {
      if (var1 != 192 && var1 != 193) {
         throw new IllegalArgumentException();
      } else {
         this.__f_h_a83dd0ccbffe = var1;
         if (this.__f_a_bbeebd879e1d) {
            this.__m_d_da8c82d5d403();
         }
      }
   }

   public int getRepeatMode() {
      return this.__f_h_a83dd0ccbffe;
   }

   protected int getSampleFrame(float var1, float[] var2) {
      if (!this.__f_a_bbeebd879e1d) {
         this.__m_a_da8c82d5d403();
      }

      if (this.__f_h_a83dd0ccbffe == 193) {
         if ((var1 = var1 < 0.0F ? var1 % (float)this.__f_g_a83dd0ccbffe + (float)this.__f_g_a83dd0ccbffe : var1 % (float)this.__f_g_a83dd0ccbffe)
            < (float)this.__f_a_28f5b604679c[this.__f_e_a83dd0ccbffe]) {
            var1 += (float)this.__f_g_a83dd0ccbffe;
         }
      } else {
         if (var1 < (float)this.__f_a_28f5b604679c[this.__f_e_a83dd0ccbffe]) {
            float[] var7;
            System.arraycopy(var7 = this.__f_a_e4177a12c11d[this.__f_e_a83dd0ccbffe], 0, var2, 0, var7.length);
            float var8;
            if ((var8 = (float)this.__f_a_28f5b604679c[this.__f_e_a83dd0ccbffe] - var1) <= 2.1474836E9F) {
               return (int)var8;
            }

            return 2147483647;
         }

         if (var1 >= (float)this.__f_a_28f5b604679c[this.__f_f_a83dd0ccbffe]) {
            float[] var6;
            System.arraycopy(var6 = this.__f_a_e4177a12c11d[this.__f_f_a83dd0ccbffe], 0, var2, 0, var6.length);
            return 2147483647;
         }
      }

      int var10000 = this.__f_e_a83dd0ccbffe;

      while(true) {
         int var3 = var10000;
         if (var10000 == this.__f_f_a83dd0ccbffe || !((float)this.__f_a_28f5b604679c[this.__m_a_0f7a48eca20d(var3)] <= var1)) {
            if (!(var1 - (float)this.__f_a_28f5b604679c[var3] < 1.0E-5F) && this.__f_d_a83dd0ccbffe != 180) {
               float var4 = (var1 - (float)this.__f_a_28f5b604679c[var3]) / (float)this.__m_c_0f7a48eca20d(var3);
               int var5 = this.__m_a_0f7a48eca20d(var3);
               switch(this.__f_d_a83dd0ccbffe) {
                  case 176:
                     this.__m_a_128b090d336f(var2, var4, var3, var5);
                     break;
                  case 177:
                     this.__m_c_128b090d336f(var2, var4, var3, var5);
                     break;
                  case 178:
                     this.__m_b_128b090d336f(var2, var4, var3, var5);
                     break;
                  case 179:
                     this.__m_d_128b090d336f(var2, var4, var3, var5);
                     break;
                  default:
                     throw new Error("Invalid type for interpolation!");
               }

               return 1;
            } else {
               System.arraycopy(this.__f_a_e4177a12c11d[var3], 0, var2, 0, this.__f_c_a83dd0ccbffe);
               return this.__f_d_a83dd0ccbffe != 180 ? 1 : (int)((float)this.__m_c_0f7a48eca20d(var3) - (var1 - (float)this.__f_a_28f5b604679c[var3]));
            }
         }

         var10000 = this.__m_a_0f7a48eca20d(var3);
      }
   }

   private void __m_a_da8c82d5d403() {
      if (this.__f_g_a83dd0ccbffe <= 0) {
         throw new IllegalStateException();
      } else {
         int var10000 = this.__f_e_a83dd0ccbffe;

         while(true) {
            int var2 = var10000;
            if (var10000 == this.__f_f_a83dd0ccbffe) {
               this.__f_a_bbeebd879e1d = true;
               this.__m_d_da8c82d5d403();
               return;
            }

            int var1 = var2 >= this.__f_a_28f5b604679c.length - 1 ? 0 : var2 + 1;
            if (this.__f_a_28f5b604679c[var1] < this.__f_a_28f5b604679c[var2] || this.__f_a_28f5b604679c[var1] > this.__f_g_a83dd0ccbffe) {
               throw new IllegalStateException();
            }

            var10000 = var1;
         }
      }
   }

   private final void __m_a_128b090d336f(float[] var1, float var2, int var3, int var4) {
      float[] var5 = this.__f_a_e4177a12c11d[var3];
      float[] var6 = this.__f_a_e4177a12c11d[var4];

      for(int var7 = 0; var7 < var1.length; ++var7) {
         var1[var7] = var5[var7] + var2 * (var6[var7] - var5[var7]);
      }
   }

   private final void __m_b_128b090d336f(float[] var1, float var2, int var3, int var4) {
      float[] var5 = this.__f_a_e4177a12c11d[var3];
      float[] var6 = this.__f_a_e4177a12c11d[var4];

      for(int var7 = 0; var7 < var1.length; ++var7) {
         float var8 = this.__f_c_e4177a12c11d[var3][var7];
         float var9 = this.__f_b_e4177a12c11d[var4][var7];
         var1[var7] = __m_a_3f3340f9cfe6(var2, var5[var7], var6[var7], var8, var9);
      }
   }

   private final void __m_b_da8c82d5d403() {
      int var1 = this.__f_e_a83dd0ccbffe;

      do {
         float[] var2 = this.__f_a_e4177a12c11d[this.__m_b_0f7a48eca20d(var1)];
         float[] var3 = this.__f_a_e4177a12c11d[this.__m_a_0f7a48eca20d(var1)];
         float var4 = this.__m_a_d4116ae16359(var1);
         float var5 = this.__m_b_d4116ae16359(var1);

         for(int var6 = 0; var6 < this.__f_c_a83dd0ccbffe; ++var6) {
            this.__f_b_e4177a12c11d[var1][var6] = 0.5F * (var3[var6] - var2[var6]) * var4;
            this.__f_c_e4177a12c11d[var1][var6] = 0.5F * (var3[var6] - var2[var6]) * var5;
         }
      } while((var1 = this.__m_a_0f7a48eca20d(var1)) != this.__f_e_a83dd0ccbffe);
   }

   private final void __m_c_128b090d336f(float[] var1, float var2, int var3, int var4) {
      if (var1.length != 4) {
         throw new Error("Invalid keyframe type");
      } else {
         Recovered_c1153893cdb8 var5 = new Recovered_c1153893cdb8(this.__f_a_e4177a12c11d[var3]);
         Recovered_c1153893cdb8 var6 = new Recovered_c1153893cdb8(this.__f_a_e4177a12c11d[var4]);
         Recovered_c1153893cdb8 var7;
         (var7 = new Recovered_c1153893cdb8()).__m_a_5c395ae9ce82(var2, var5, var6);
         var1[0] = var7.__f_a_f67ab10ad4e4;
         var1[1] = var7.__f_b_f67ab10ad4e4;
         var1[2] = var7.__f_c_f67ab10ad4e4;
         var1[3] = var7.__f_d_f67ab10ad4e4;
      }
   }

   private final void __m_d_128b090d336f(float[] var1, float var2, int var3, int var4) {
      if (var1.length != 4) {
         throw new Error("Invalid keyframe type");
      } else {
         Recovered_c1153893cdb8 var5 = new Recovered_c1153893cdb8(this.__f_a_e4177a12c11d[var3]);
         Recovered_c1153893cdb8 var6 = new Recovered_c1153893cdb8(this.__f_a_e4177a12c11d[var4]);
         Recovered_c1153893cdb8 var7;
         (var7 = new Recovered_c1153893cdb8()).__m_a_66b67ce08dca(var2, var5, this.__f_a_87398b2535e4[var3], this.__f_b_87398b2535e4[var4], var6);
         var1[0] = var7.__f_a_f67ab10ad4e4;
         var1[1] = var7.__f_b_f67ab10ad4e4;
         var1[2] = var7.__f_c_f67ab10ad4e4;
         var1[3] = var7.__f_d_f67ab10ad4e4;
      }
   }

   private final void __m_c_da8c82d5d403() {
      Recovered_c1153893cdb8 var1 = new Recovered_c1153893cdb8();
      Recovered_c1153893cdb8 var2 = new Recovered_c1153893cdb8();
      Recovered_c1153893cdb8 var3 = new Recovered_c1153893cdb8();
      Recovered_c1153893cdb8 var4 = new Recovered_c1153893cdb8();
      Recovered_c1153893cdb8 var5 = new Recovered_c1153893cdb8();
      Recovered_c1153893cdb8 var6 = new Recovered_c1153893cdb8();
      Recovered_c1153893cdb8 var7 = new Recovered_c1153893cdb8();
      int var8 = this.__f_e_a83dd0ccbffe;

      do {
         var3.__m_a_43a124593b19(this.__f_a_e4177a12c11d[this.__m_b_0f7a48eca20d(var8)]);
         var1.__m_a_43a124593b19(this.__f_a_e4177a12c11d[var8]);
         var2.__m_a_43a124593b19(this.__f_a_e4177a12c11d[this.__m_a_0f7a48eca20d(var8)]);
         var4.__m_a_43a124593b19(this.__f_a_e4177a12c11d[this.__m_a_0f7a48eca20d(this.__m_a_0f7a48eca20d(var8))]);
         var7.__m_a_5599bd241ae7(var1, var2);
         var6.__m_a_5599bd241ae7(var3, var1);
         var7.__m_c_d51e56a7566e(var6);
         var7.__m_a_24a796ab4c1a(0.5F);
         var5.__m_a_d51e56a7566e(var7);
         var5.__m_a_24a796ab4c1a(this.__m_b_d4116ae16359(var8));
         var6.__m_a_5599bd241ae7(var1, var2);
         var5.__m_d_d51e56a7566e(var6);
         var5.__m_a_24a796ab4c1a(0.5F);
         var6.__m_e_d51e56a7566e(var5);
         this.__f_a_87398b2535e4[var8].__m_a_d51e56a7566e(var1);
         this.__f_a_87398b2535e4[var8].__m_b_d51e56a7566e(var6);
         var5.__m_a_d51e56a7566e(var7);
         var5.__m_a_24a796ab4c1a(this.__m_a_d4116ae16359(var8));
         var6.__m_a_5599bd241ae7(var3, var1);
         var6.__m_d_d51e56a7566e(var5);
         var6.__m_a_24a796ab4c1a(0.5F);
         var6.__m_e_d51e56a7566e(var6);
         this.__f_b_87398b2535e4[var8].__m_a_d51e56a7566e(var1);
         this.__f_b_87398b2535e4[var8].__m_b_d51e56a7566e(var6);
      } while((var8 = this.__m_a_0f7a48eca20d(var8)) != this.__f_e_a83dd0ccbffe);
   }

   private static float __m_a_3f3340f9cfe6(float var0, float var1, float var2, float var3, float var4) {
      float var5;
      float var6 = (var5 = var0 * var0) * var0;
      return (2.0F * var6 - 3.0F * var5 + 1.0F) * var1 + (-2.0F * var6 + 3.0F * var5) * var2 + (var6 - 2.0F * var5 + var0) * var3 + (var6 - var5) * var4;
   }

   private float __m_a_d4116ae16359(int var1) {
      if (this.__f_h_a83dd0ccbffe != 192 || var1 != this.__f_e_a83dd0ccbffe && var1 != this.__f_f_a83dd0ccbffe) {
         int var2 = this.__m_b_0f7a48eca20d(var1);
         return 2.0F * (float)this.__m_c_0f7a48eca20d(var2) / (float)(this.__m_c_0f7a48eca20d(var1) + this.__m_c_0f7a48eca20d(var2));
      } else {
         return 0.0F;
      }
   }

   private float __m_b_d4116ae16359(int var1) {
      if (this.__f_h_a83dd0ccbffe != 192 || var1 != this.__f_e_a83dd0ccbffe && var1 != this.__f_f_a83dd0ccbffe) {
         int var2 = this.__m_b_0f7a48eca20d(var1);
         return 2.0F * (float)this.__m_c_0f7a48eca20d(var1) / (float)(this.__m_c_0f7a48eca20d(var2) + this.__m_c_0f7a48eca20d(var1));
      } else {
         return 0.0F;
      }
   }

   private void __m_d_da8c82d5d403() {
      if (!this.__f_a_bbeebd879e1d) {
         throw new Error();
      } else if (this.__f_d_a83dd0ccbffe == 178) {
         this.__m_b_da8c82d5d403();
      } else {
         if (this.__f_d_a83dd0ccbffe == 179) {
            this.__m_c_da8c82d5d403();
         }
      }
   }

   private int __m_a_0f7a48eca20d(int var1) {
      if (var1 == this.__f_f_a83dd0ccbffe) {
         return this.__f_e_a83dd0ccbffe;
      } else {
         return var1 == this.__f_a_28f5b604679c.length - 1 ? 0 : var1 + 1;
      }
   }

   private int __m_b_0f7a48eca20d(int var1) {
      if (var1 == this.__f_e_a83dd0ccbffe) {
         return this.__f_f_a83dd0ccbffe;
      } else {
         return var1 == 0 ? this.__f_a_28f5b604679c.length - 1 : var1 - 1;
      }
   }

   private int __m_c_0f7a48eca20d(int var1) {
      return var1 == this.__f_f_a83dd0ccbffe
         ? this.__f_g_a83dd0ccbffe - this.__f_a_28f5b604679c[this.__f_f_a83dd0ccbffe] + this.__f_a_28f5b604679c[this.__f_e_a83dd0ccbffe]
         : this.__f_a_28f5b604679c[this.__m_a_0f7a48eca20d(var1)] - this.__f_a_28f5b604679c[var1];
   }
}
