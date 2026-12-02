package emulator.graphics3D;

public final class Recovered_c1153893cdb8 {
   public float __f_a_f67ab10ad4e4;
   public float __f_b_f67ab10ad4e4;
   public float __f_c_f67ab10ad4e4;
   public float __f_d_f67ab10ad4e4;

   public Recovered_c1153893cdb8() {
   }

   public Recovered_c1153893cdb8(float var1, float var2, float var3, float var4) {
      this.__f_a_f67ab10ad4e4 = var1;
      this.__f_b_f67ab10ad4e4 = var2;
      this.__f_c_f67ab10ad4e4 = var3;
      this.__f_d_f67ab10ad4e4 = var4;
   }

   public Recovered_c1153893cdb8(float[] var1) {
      this.__m_a_43a124593b19(var1);
   }

   public Recovered_c1153893cdb8(Recovered_c1153893cdb8 var1) {
      this.__m_a_d51e56a7566e(var1);
   }

   public final void __m_a_43a124593b19(float[] var1) {
      if (var1.length != 4) {
         throw new Error("Invalid number of components for quaternion");
      } else {
         this.__f_a_f67ab10ad4e4 = var1[0];
         this.__f_b_f67ab10ad4e4 = var1[1];
         this.__f_c_f67ab10ad4e4 = var1[2];
         this.__f_d_f67ab10ad4e4 = var1[3];
      }
   }

   public final void __m_a_d51e56a7566e(Recovered_c1153893cdb8 var1) {
      this.__f_a_f67ab10ad4e4 = var1.__f_a_f67ab10ad4e4;
      this.__f_b_f67ab10ad4e4 = var1.__f_b_f67ab10ad4e4;
      this.__f_c_f67ab10ad4e4 = var1.__f_c_f67ab10ad4e4;
      this.__f_d_f67ab10ad4e4 = var1.__f_d_f67ab10ad4e4;
   }

   private void __m_b_da8c82d5d403() {
      this.__f_a_f67ab10ad4e4 = this.__f_b_f67ab10ad4e4 = this.__f_c_f67ab10ad4e4 = 0.0F;
      this.__f_d_f67ab10ad4e4 = 1.0F;
   }

   public final void __m_a_da8c82d5d403() {
      float var1;
      Recovered_c1153893cdb8 var10000;
      float var10001;
      if ((
            var1 = this.__f_a_f67ab10ad4e4 * this.__f_a_f67ab10ad4e4
               + this.__f_b_f67ab10ad4e4 * this.__f_b_f67ab10ad4e4
               + this.__f_c_f67ab10ad4e4 * this.__f_c_f67ab10ad4e4
               + this.__f_d_f67ab10ad4e4 * this.__f_d_f67ab10ad4e4
         )
         > 1.0E-5F) {
         float var2 = 1.0F / (float)Math.sqrt((double)var1);
         this.__f_a_f67ab10ad4e4 *= var2;
         this.__f_b_f67ab10ad4e4 *= var2;
         this.__f_c_f67ab10ad4e4 *= var2;
         var10000 = this;
         var10001 = this.__f_d_f67ab10ad4e4 * var2;
      } else {
         this.__f_a_f67ab10ad4e4 = this.__f_b_f67ab10ad4e4 = this.__f_c_f67ab10ad4e4 = 0.0F;
         var10000 = this;
         var10001 = 1.0F;
      }

      var10000.__f_d_f67ab10ad4e4 = var10001;
   }

   public final void __m_a_f2b6a9055bcd(float var1, float var2, float var3, float var4) {
      Recovered_bb82f6304dab var5;
      if ((var5 = new Recovered_bb82f6304dab(var2, var3, var4, 0.0F)).__m_a_aae029aa0a82()) {
         float var6;
         float var7 = (float)Math.sin((double)(var6 = (float)Math.toRadians((double)(0.5F * var1))));
         this.__f_a_f67ab10ad4e4 = var7 * var5.__f_a_f67ab10ad4e4;
         this.__f_b_f67ab10ad4e4 = var7 * var5.__f_b_f67ab10ad4e4;
         this.__f_c_f67ab10ad4e4 = var7 * var5.__f_c_f67ab10ad4e4;
         this.__f_d_f67ab10ad4e4 = (float)Math.cos((double)var6);
      } else {
         this.__m_b_da8c82d5d403();
      }
   }

   public final void __m_b_43a124593b19(float[] var1) {
      this.__m_a_da8c82d5d403();
      float var2;
      float[] var10000;
      byte var10001;
      float var10002;
      if ((var2 = 1.0F - this.__f_d_f67ab10ad4e4 * this.__f_d_f67ab10ad4e4) > 1.0E-5F) {
         float var3 = (float)Math.sqrt((double)var2);
         var1[1] = this.__f_a_f67ab10ad4e4 / var3;
         var1[2] = this.__f_b_f67ab10ad4e4 / var3;
         var10000 = var1;
         var10001 = 3;
         var10002 = this.__f_c_f67ab10ad4e4 / var3;
      } else {
         var1[1] = var1[2] = 0.0F;
         var10000 = var1;
         var10001 = 3;
         var10002 = 1.0F;
      }

      var10000[var10001] = var10002;
      var1[0] = (float)Math.toDegrees(Math.acos((double)this.__f_d_f67ab10ad4e4) * 2.0);
   }

   public final void __m_b_d51e56a7566e(Recovered_c1153893cdb8 var1) {
      Recovered_c1153893cdb8 var2 = new Recovered_c1153893cdb8(this);
      this.__f_d_f67ab10ad4e4 = var2.__f_d_f67ab10ad4e4 * var1.__f_d_f67ab10ad4e4
         - var2.__f_a_f67ab10ad4e4 * var1.__f_a_f67ab10ad4e4
         - var2.__f_b_f67ab10ad4e4 * var1.__f_b_f67ab10ad4e4
         - var2.__f_c_f67ab10ad4e4 * var1.__f_c_f67ab10ad4e4;
      this.__f_a_f67ab10ad4e4 = var2.__f_d_f67ab10ad4e4 * var1.__f_a_f67ab10ad4e4
         + var2.__f_a_f67ab10ad4e4 * var1.__f_d_f67ab10ad4e4
         + var2.__f_b_f67ab10ad4e4 * var1.__f_c_f67ab10ad4e4
         - var2.__f_c_f67ab10ad4e4 * var1.__f_b_f67ab10ad4e4;
      this.__f_b_f67ab10ad4e4 = var2.__f_d_f67ab10ad4e4 * var1.__f_b_f67ab10ad4e4
         - var2.__f_a_f67ab10ad4e4 * var1.__f_c_f67ab10ad4e4
         + var2.__f_b_f67ab10ad4e4 * var1.__f_d_f67ab10ad4e4
         + var2.__f_c_f67ab10ad4e4 * var1.__f_a_f67ab10ad4e4;
      this.__f_c_f67ab10ad4e4 = var2.__f_d_f67ab10ad4e4 * var1.__f_c_f67ab10ad4e4
         + var2.__f_a_f67ab10ad4e4 * var1.__f_b_f67ab10ad4e4
         - var2.__f_b_f67ab10ad4e4 * var1.__f_a_f67ab10ad4e4
         + var2.__f_c_f67ab10ad4e4 * var1.__f_d_f67ab10ad4e4;
   }

   public final void __m_a_24a796ab4c1a(float var1) {
      this.__f_a_f67ab10ad4e4 *= var1;
      this.__f_b_f67ab10ad4e4 *= var1;
      this.__f_c_f67ab10ad4e4 *= var1;
      this.__f_d_f67ab10ad4e4 *= var1;
   }

   public final void __m_c_d51e56a7566e(Recovered_c1153893cdb8 var1) {
      this.__f_a_f67ab10ad4e4 += var1.__f_a_f67ab10ad4e4;
      this.__f_b_f67ab10ad4e4 += var1.__f_b_f67ab10ad4e4;
      this.__f_c_f67ab10ad4e4 += var1.__f_c_f67ab10ad4e4;
      this.__f_d_f67ab10ad4e4 += var1.__f_d_f67ab10ad4e4;
   }

   public final void __m_d_d51e56a7566e(Recovered_c1153893cdb8 var1) {
      this.__f_a_f67ab10ad4e4 -= var1.__f_a_f67ab10ad4e4;
      this.__f_b_f67ab10ad4e4 -= var1.__f_b_f67ab10ad4e4;
      this.__f_c_f67ab10ad4e4 -= var1.__f_c_f67ab10ad4e4;
      this.__f_d_f67ab10ad4e4 -= var1.__f_d_f67ab10ad4e4;
   }

   private void __m_f_d51e56a7566e(Recovered_c1153893cdb8 var1) {
      this.__f_a_f67ab10ad4e4 = -var1.__f_a_f67ab10ad4e4;
      this.__f_b_f67ab10ad4e4 = -var1.__f_b_f67ab10ad4e4;
      this.__f_c_f67ab10ad4e4 = -var1.__f_c_f67ab10ad4e4;
      this.__f_d_f67ab10ad4e4 = var1.__f_d_f67ab10ad4e4;
   }

   private float __m_a_0d0b1e4e6add(Recovered_c1153893cdb8 var1) {
      return this.__f_a_f67ab10ad4e4 * var1.__f_a_f67ab10ad4e4
         + this.__f_b_f67ab10ad4e4 * var1.__f_b_f67ab10ad4e4
         + this.__f_c_f67ab10ad4e4 * var1.__f_c_f67ab10ad4e4
         + this.__f_d_f67ab10ad4e4 * var1.__f_d_f67ab10ad4e4;
   }

   private void __m_g_d51e56a7566e(Recovered_c1153893cdb8 var1) {
      float var2;
      if ((
            var2 = (float)Math.sqrt(
               (double)(
                  var1.__f_a_f67ab10ad4e4 * var1.__f_a_f67ab10ad4e4
                     + var1.__f_b_f67ab10ad4e4 * var1.__f_b_f67ab10ad4e4
                     + var1.__f_c_f67ab10ad4e4 * var1.__f_c_f67ab10ad4e4
               )
            )
         )
         > 1.0E-5F) {
         float var3 = (float)(Math.atan2((double)var2, (double)this.__f_d_f67ab10ad4e4) / (double)var2);
         this.__f_a_f67ab10ad4e4 = var3 * var1.__f_a_f67ab10ad4e4;
         this.__f_b_f67ab10ad4e4 = var3 * var1.__f_b_f67ab10ad4e4;
         this.__f_c_f67ab10ad4e4 = var3 * var1.__f_c_f67ab10ad4e4;
      } else {
         this.__f_a_f67ab10ad4e4 = this.__f_b_f67ab10ad4e4 = this.__f_c_f67ab10ad4e4 = 0.0F;
      }

      this.__f_d_f67ab10ad4e4 = 0.0F;
   }

   public final void __m_e_d51e56a7566e(Recovered_c1153893cdb8 var1) {
      float var2;
      Recovered_c1153893cdb8 var10000;
      float var10001;
      if ((
            var2 = (float)Math.sqrt(
               (double)(
                  var1.__f_a_f67ab10ad4e4 * var1.__f_a_f67ab10ad4e4
                     + var1.__f_b_f67ab10ad4e4 * var1.__f_b_f67ab10ad4e4
                     + var1.__f_c_f67ab10ad4e4 * var1.__f_c_f67ab10ad4e4
               )
            )
         )
         > 1.0E-5F) {
         float var3 = (float)Math.sin((double)var2) / var2;
         this.__f_a_f67ab10ad4e4 = var3 * var1.__f_a_f67ab10ad4e4;
         this.__f_b_f67ab10ad4e4 = var3 * var1.__f_b_f67ab10ad4e4;
         this.__f_c_f67ab10ad4e4 = var3 * var1.__f_c_f67ab10ad4e4;
         var10000 = this;
         var10001 = (float)Math.cos((double)var2);
      } else {
         this.__f_a_f67ab10ad4e4 = this.__f_b_f67ab10ad4e4 = this.__f_c_f67ab10ad4e4 = 0.0F;
         var10000 = this;
         var10001 = 1.0F;
      }

      var10000.__f_d_f67ab10ad4e4 = var10001;
   }

   public final void __m_a_5599bd241ae7(Recovered_c1153893cdb8 var1, Recovered_c1153893cdb8 var2) {
      this.__m_a_d51e56a7566e(var1);
      this.__m_f_d51e56a7566e(this);
      this.__m_b_d51e56a7566e(var2);
      this.__m_g_d51e56a7566e(this);
   }

   public final void __m_a_5c395ae9ce82(float var1, Recovered_c1153893cdb8 var2, Recovered_c1153893cdb8 var3) {
      float var4;
      if ((var4 = var2.__m_a_0d0b1e4e6add(var3)) + 1.0F > 1.0E-5F) {
         float var9;
         float var10000;
         if (1.0F - var4 > 1.0E-5F) {
            float var7;
            float var8 = (float)Math.sin((double)(var7 = (float)Math.acos((double)var4)));
            var9 = (float)Math.sin((double)((1.0F - var1) * var7)) / var8;
            var10000 = (float)Math.sin((double)(var1 * var7)) / var8;
         } else {
            var9 = 1.0F - var1;
            var10000 = var1;
         }

         float var10 = var10000;
         this.__f_a_f67ab10ad4e4 = var9 * var2.__f_a_f67ab10ad4e4 + var10 * var3.__f_a_f67ab10ad4e4;
         this.__f_b_f67ab10ad4e4 = var9 * var2.__f_b_f67ab10ad4e4 + var10 * var3.__f_b_f67ab10ad4e4;
         this.__f_c_f67ab10ad4e4 = var9 * var2.__f_c_f67ab10ad4e4 + var10 * var3.__f_c_f67ab10ad4e4;
         this.__f_d_f67ab10ad4e4 = var9 * var2.__f_d_f67ab10ad4e4 + var10 * var3.__f_d_f67ab10ad4e4;
      } else {
         this.__f_a_f67ab10ad4e4 = -var2.__f_b_f67ab10ad4e4;
         this.__f_b_f67ab10ad4e4 = var2.__f_a_f67ab10ad4e4;
         this.__f_c_f67ab10ad4e4 = -var2.__f_d_f67ab10ad4e4;
         this.__f_d_f67ab10ad4e4 = var2.__f_c_f67ab10ad4e4;
         float var5 = (float)Math.sin((double)(1.0F - var1) * 3.141592653589793 / 2.0);
         float var6 = (float)Math.sin((double)var1 * 3.141592653589793 / 2.0);
         this.__f_a_f67ab10ad4e4 = var5 * var2.__f_a_f67ab10ad4e4 + var6 * this.__f_a_f67ab10ad4e4;
         this.__f_b_f67ab10ad4e4 = var5 * var2.__f_b_f67ab10ad4e4 + var6 * this.__f_b_f67ab10ad4e4;
         this.__f_c_f67ab10ad4e4 = var5 * var2.__f_c_f67ab10ad4e4 + var6 * this.__f_c_f67ab10ad4e4;
      }
   }

   public final void __m_a_66b67ce08dca(
      float var1, Recovered_c1153893cdb8 var2, Recovered_c1153893cdb8 var3, Recovered_c1153893cdb8 var4, Recovered_c1153893cdb8 var5
   ) {
      Recovered_c1153893cdb8 var6 = new Recovered_c1153893cdb8();
      Recovered_c1153893cdb8 var7 = new Recovered_c1153893cdb8();
      var6.__m_a_5c395ae9ce82(var1, var2, var5);
      var7.__m_a_5c395ae9ce82(var1, var3, var4);
      this.__m_a_5c395ae9ce82(2.0F * var1 * (1.0F - var1), var6, var7);
   }

   public final void __m_a_afd28e0fa8f7(Recovered_bb82f6304dab var1, Recovered_bb82f6304dab var2, Recovered_bb82f6304dab var3) {
      if (var1.__f_d_f67ab10ad4e4 == 0.0F && var2.__f_d_f67ab10ad4e4 == 0.0F) {
         Recovered_bb82f6304dab var4 = new Recovered_bb82f6304dab(var1);
         Recovered_bb82f6304dab var5 = new Recovered_bb82f6304dab(var2);
         if (var3 != null) {
            Recovered_bb82f6304dab var6;
            (var6 = new Recovered_bb82f6304dab(var3)).__m_a_aae029aa0a82();
            var4.__m_a_aae029aa0a82();
            float var7 = var4.__m_a_f5e9f4b20bdd(var6);
            var6.__m_a_24a796ab4c1a(var7);
            var4.__m_c_84e12e335099(var6);
            var6.__m_a_84e12e335099(var3);
            var6.__m_a_aae029aa0a82();
            var5.__m_a_aae029aa0a82();
            var7 = var5.__m_a_f5e9f4b20bdd(var6);
            var6.__m_a_24a796ab4c1a(var7);
            var5.__m_c_84e12e335099(var6);
         }

         if (var4.__m_a_aae029aa0a82() && var5.__m_a_aae029aa0a82()) {
            float var11;
            if ((var11 = var4.__m_a_f5e9f4b20bdd(var5)) > 0.99999F) {
               this.__m_b_da8c82d5d403();
            } else {
               Recovered_c1153893cdb8 var14;
               float var15;
               if (var11 < -0.99999F) {
                  if (var3 == null) {
                     var3 = new Recovered_bb82f6304dab();
                     float var13 = Math.abs(var4.__f_a_f67ab10ad4e4);
                     float var8 = Math.abs(var4.__f_b_f67ab10ad4e4);
                     float var9 = Math.abs(var4.__f_c_f67ab10ad4e4);
                     Recovered_bb82f6304dab var10000;
                     float var10002;
                     float var10003;
                     if (var13 <= var8 && var13 <= var9) {
                        var10000 = var3;
                        var15 = 1.0F;
                        var10002 = 0.0F;
                        var10003 = 0.0F;
                     } else if (var8 <= var13 && var8 <= var9) {
                        var10000 = var3;
                        var15 = 0.0F;
                        var10002 = 1.0F;
                        var10003 = 0.0F;
                     } else {
                        var10000 = var3;
                        var15 = 0.0F;
                        var10002 = 0.0F;
                        var10003 = 1.0F;
                     }

                     var10000.__m_a_f2b6a9055bcd(var15, var10002, var10003, 0.0F);
                     float var10 = var3.__m_a_f5e9f4b20bdd(var4);
                     var4.__m_a_24a796ab4c1a(var10);
                     var3.__m_c_84e12e335099(var4);
                  }

                  var14 = this;
                  var15 = 180.0F;
               } else {
                  (var3 = new Recovered_bb82f6304dab()).__m_b_396c2cafe22a(var4, var5);
                  var14 = this;
                  var15 = (float)Math.toDegrees(Math.acos((double)var11));
               }

               var14.__m_a_f2b6a9055bcd(var15, var3.__f_a_f67ab10ad4e4, var3.__f_b_f67ab10ad4e4, var3.__f_c_f67ab10ad4e4);
            }
         } else {
            this.__m_b_da8c82d5d403();
         }
      } else {
         throw new Error();
      }
   }
}
