package emulator.graphics3D;

public final class Recovered_67407f034e9c {
   public float[] __f_a_06b4556eb205;
   private static final float[] __f_b_06b4556eb205 = new float[]{
      1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F
   };
   private float[] __f_c_06b4556eb205 = new float[4];

   public Recovered_67407f034e9c() {
      this.__f_a_06b4556eb205 = new float[16];
      this.__m_a_da8c82d5d403();
   }

   public final void __m_a_da8c82d5d403() {
      System.arraycopy(__f_b_06b4556eb205, 0, this.__f_a_06b4556eb205, 0, 16);
   }

   public final void __m_a_43a124593b19(float[] var1) {
      System.arraycopy(this.__f_a_06b4556eb205, 0, var1, 0, 16);
   }

   public final void __m_b_43a124593b19(float[] var1) {
      System.arraycopy(var1, 0, this.__f_a_06b4556eb205, 0, 16);
   }

   public final void __m_a_dafe0db3b079(Recovered_67407f034e9c var1) {
      System.arraycopy(var1.__f_a_06b4556eb205, 0, this.__f_a_06b4556eb205, 0, 16);
   }

   public final void __m_b_da8c82d5d403() {
      if (!G3DUtils.intelSSE_Invert4x4(this.__f_a_06b4556eb205, 1.0E-10F)) {
         throw new ArithmeticException();
      }
   }

   public final void __m_c_da8c82d5d403() {
      G3DUtils.intelSSE_Invert4x4(this.__f_a_06b4556eb205, 0.0F);
   }

   public final void __m_d_da8c82d5d403() {
      this.__m_a_df16004b03da(1, 4);
      this.__m_a_df16004b03da(2, 8);
      this.__m_a_df16004b03da(3, 12);
      this.__m_a_df16004b03da(7, 13);
      this.__m_a_df16004b03da(11, 14);
      this.__m_a_df16004b03da(6, 9);
   }

   private void __m_a_df16004b03da(int var1, int var2) {
      float var3 = this.__f_a_06b4556eb205[var1];
      this.__f_a_06b4556eb205[var1] = this.__f_a_06b4556eb205[var2];
      this.__f_a_06b4556eb205[var2] = var3;
   }

   public final void __m_a_ebdeab7cb1cf(Recovered_67407f034e9c var1, boolean var2) {
      float[] var3 = new float[16];
      float[] var4 = (var2 ? this : var1).__f_a_06b4556eb205;
      float[] var5 = (var2 ? var1 : this).__f_a_06b4556eb205;

      for(int var6 = 0; var6 < 4; ++var6) {
         for(int var7 = 0; var7 < 4; ++var7) {
            int var8 = var7 << 2;
            var3[var8 + var6] += var4[0 + var6] * var5[var8 + 0];
            var3[var8 + var6] += var4[4 + var6] * var5[var8 + 1];
            var3[var8 + var6] += var4[8 + var6] * var5[var8 + 2];
            var3[var8 + var6] += var4[12 + var6] * var5[var8 + 3];
         }
      }

      System.arraycopy(var3, 0, this.__f_a_06b4556eb205, 0, 16);
   }

   public final void __m_a_f2b6a9055bcd(float var1, float var2, float var3, float var4) {
      Recovered_c1153893cdb8 var5;
      (var5 = new Recovered_c1153893cdb8()).__m_a_f2b6a9055bcd(var1, var2, var3, var4);
      this.__m_b_f2b6a9055bcd(var5.__f_a_f67ab10ad4e4, var5.__f_b_f67ab10ad4e4, var5.__f_c_f67ab10ad4e4, var5.__f_d_f67ab10ad4e4);
   }

   public final void __m_b_f2b6a9055bcd(float var1, float var2, float var3, float var4) {
      Recovered_c1153893cdb8 var5;
      (var5 = new Recovered_c1153893cdb8(var1, var2, var3, var4)).__m_a_da8c82d5d403();
      Recovered_67407f034e9c var6;
      float[] var7 = (var6 = new Recovered_67407f034e9c()).__f_a_06b4556eb205;
      float var8 = var5.__f_a_f67ab10ad4e4 * var5.__f_a_f67ab10ad4e4;
      float var9 = var5.__f_a_f67ab10ad4e4 * var5.__f_b_f67ab10ad4e4;
      float var10 = var5.__f_a_f67ab10ad4e4 * var5.__f_c_f67ab10ad4e4;
      float var11 = var5.__f_a_f67ab10ad4e4 * var5.__f_d_f67ab10ad4e4;
      float var12 = var5.__f_b_f67ab10ad4e4 * var5.__f_b_f67ab10ad4e4;
      float var13 = var5.__f_b_f67ab10ad4e4 * var5.__f_c_f67ab10ad4e4;
      float var14 = var5.__f_b_f67ab10ad4e4 * var5.__f_d_f67ab10ad4e4;
      float var15 = var5.__f_c_f67ab10ad4e4 * var5.__f_c_f67ab10ad4e4;
      float var16 = var5.__f_c_f67ab10ad4e4 * var5.__f_d_f67ab10ad4e4;
      var7[0] = 1.0F - 2.0F * (var12 + var15);
      var7[1] = 2.0F * (var9 - var16);
      var7[2] = 2.0F * (var10 + var14);
      var7[4] = 2.0F * (var9 + var16);
      var7[5] = 1.0F - 2.0F * (var8 + var15);
      var7[6] = 2.0F * (var13 - var11);
      var7[8] = 2.0F * (var10 - var14);
      var7[9] = 2.0F * (var13 + var11);
      var7[10] = 1.0F - 2.0F * (var8 + var12);
      this.__m_a_ebdeab7cb1cf(var6, false);
   }

   public final void __m_a_c151fe78a0b3(float var1, float var2, float var3) {
      this.__f_a_06b4556eb205[0] *= var1;
      this.__f_a_06b4556eb205[1] *= var2;
      this.__f_a_06b4556eb205[2] *= var3;
      this.__f_a_06b4556eb205[4] *= var1;
      this.__f_a_06b4556eb205[5] *= var2;
      this.__f_a_06b4556eb205[6] *= var3;
      this.__f_a_06b4556eb205[8] *= var1;
      this.__f_a_06b4556eb205[9] *= var2;
      this.__f_a_06b4556eb205[10] *= var3;
      this.__f_a_06b4556eb205[12] *= var1;
      this.__f_a_06b4556eb205[13] *= var2;
      this.__f_a_06b4556eb205[14] *= var3;
   }

   public final void __m_b_c151fe78a0b3(float var1, float var2, float var3) {
      this.__f_a_06b4556eb205[3] += this.__f_a_06b4556eb205[0] * var1 + this.__f_a_06b4556eb205[1] * var2 + this.__f_a_06b4556eb205[2] * var3;
      this.__f_a_06b4556eb205[7] += this.__f_a_06b4556eb205[4] * var1 + this.__f_a_06b4556eb205[5] * var2 + this.__f_a_06b4556eb205[6] * var3;
      this.__f_a_06b4556eb205[11] += this.__f_a_06b4556eb205[8] * var1 + this.__f_a_06b4556eb205[9] * var2 + this.__f_a_06b4556eb205[10] * var3;
      this.__f_a_06b4556eb205[15] += this.__f_a_06b4556eb205[12] * var1 + this.__f_a_06b4556eb205[13] * var2 + this.__f_a_06b4556eb205[14] * var3;
   }

   private void __m_a_2f91e6bebb93(float[] var1, int var2) {
      int var3 = 0;

      for(int var4 = 0; var4 < 4; ++var4) {
         float var5;
         var5 = (var5 = 0.0F + this.__f_a_06b4556eb205[var3 + 0] * var1[var2 + 0])
            + this.__f_a_06b4556eb205[var3 + 1] * var1[var2 + 1]
            + this.__f_a_06b4556eb205[var3 + 2] * var1[var2 + 2]
            + this.__f_a_06b4556eb205[var3 + 3] * var1[var2 + 3];
         this.__f_c_06b4556eb205[var4] = var5;
         var3 += 4;
      }

      System.arraycopy(this.__f_c_06b4556eb205, 0, var1, var2, 4);
   }

   public final void __m_c_43a124593b19(float[] var1) {
      for(int var2 = 0; var2 + 4 <= var1.length; var2 += 4) {
         this.__m_a_2f91e6bebb93(var1, var2);
      }
   }

   public final void __m_a_84e12e335099(Recovered_bb82f6304dab var1) {
      float var2 = this.__f_a_06b4556eb205[0] * var1.__f_a_f67ab10ad4e4
         + this.__f_a_06b4556eb205[1] * var1.__f_b_f67ab10ad4e4
         + this.__f_a_06b4556eb205[2] * var1.__f_c_f67ab10ad4e4
         + this.__f_a_06b4556eb205[3] * var1.__f_d_f67ab10ad4e4;
      float var3 = this.__f_a_06b4556eb205[4] * var1.__f_a_f67ab10ad4e4
         + this.__f_a_06b4556eb205[5] * var1.__f_b_f67ab10ad4e4
         + this.__f_a_06b4556eb205[6] * var1.__f_c_f67ab10ad4e4
         + this.__f_a_06b4556eb205[7] * var1.__f_d_f67ab10ad4e4;
      float var4 = this.__f_a_06b4556eb205[8] * var1.__f_a_f67ab10ad4e4
         + this.__f_a_06b4556eb205[9] * var1.__f_b_f67ab10ad4e4
         + this.__f_a_06b4556eb205[10] * var1.__f_c_f67ab10ad4e4
         + this.__f_a_06b4556eb205[11] * var1.__f_d_f67ab10ad4e4;
      float var5 = this.__f_a_06b4556eb205[12] * var1.__f_a_f67ab10ad4e4
         + this.__f_a_06b4556eb205[13] * var1.__f_b_f67ab10ad4e4
         + this.__f_a_06b4556eb205[14] * var1.__f_c_f67ab10ad4e4
         + this.__f_a_06b4556eb205[15] * var1.__f_d_f67ab10ad4e4;
      var1.__f_a_f67ab10ad4e4 = var2;
      var1.__f_b_f67ab10ad4e4 = var3;
      var1.__f_c_f67ab10ad4e4 = var4;
      var1.__f_d_f67ab10ad4e4 = var5;
   }
}
