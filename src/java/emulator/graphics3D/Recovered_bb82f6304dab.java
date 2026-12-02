package emulator.graphics3D;

public final class Recovered_bb82f6304dab {
   public static final Recovered_bb82f6304dab __f_a_44f583e4a9f8 = new Recovered_bb82f6304dab(1.0F, 0.0F, 0.0F, 0.0F);
   public static final Recovered_bb82f6304dab __f_b_44f583e4a9f8 = new Recovered_bb82f6304dab(0.0F, 1.0F, 0.0F, 0.0F);
   public static final Recovered_bb82f6304dab __f_c_44f583e4a9f8 = new Recovered_bb82f6304dab(0.0F, 0.0F, 1.0F, 0.0F);
   public static final Recovered_bb82f6304dab __f_d_44f583e4a9f8 = new Recovered_bb82f6304dab(0.0F, 0.0F, 0.0F, 1.0F);
   public float __f_a_f67ab10ad4e4;
   public float __f_b_f67ab10ad4e4;
   public float __f_c_f67ab10ad4e4;
   public float __f_d_f67ab10ad4e4;

   public Recovered_bb82f6304dab() {
   }

   public Recovered_bb82f6304dab(float var1, float var2, float var3, float var4) {
      this.__f_a_f67ab10ad4e4 = var1;
      this.__f_b_f67ab10ad4e4 = var2;
      this.__f_c_f67ab10ad4e4 = var3;
      this.__f_d_f67ab10ad4e4 = var4;
   }

   public Recovered_bb82f6304dab(Recovered_bb82f6304dab var1) {
      this.__f_a_f67ab10ad4e4 = var1.__f_a_f67ab10ad4e4;
      this.__f_b_f67ab10ad4e4 = var1.__f_b_f67ab10ad4e4;
      this.__f_c_f67ab10ad4e4 = var1.__f_c_f67ab10ad4e4;
      this.__f_d_f67ab10ad4e4 = var1.__f_d_f67ab10ad4e4;
   }

   public final void __m_a_f2b6a9055bcd(float var1, float var2, float var3, float var4) {
      this.__f_a_f67ab10ad4e4 = var1;
      this.__f_b_f67ab10ad4e4 = var2;
      this.__f_c_f67ab10ad4e4 = var3;
      this.__f_d_f67ab10ad4e4 = var4;
   }

   public final void __m_a_84e12e335099(Recovered_bb82f6304dab var1) {
      this.__f_a_f67ab10ad4e4 = var1.__f_a_f67ab10ad4e4;
      this.__f_b_f67ab10ad4e4 = var1.__f_b_f67ab10ad4e4;
      this.__f_c_f67ab10ad4e4 = var1.__f_c_f67ab10ad4e4;
      this.__f_d_f67ab10ad4e4 = var1.__f_d_f67ab10ad4e4;
   }

   public final float __m_a_bc607678b670() {
      return (float)Math.sqrt(
         (double)(
            this.__f_a_f67ab10ad4e4 * this.__f_a_f67ab10ad4e4
               + this.__f_b_f67ab10ad4e4 * this.__f_b_f67ab10ad4e4
               + this.__f_c_f67ab10ad4e4 * this.__f_c_f67ab10ad4e4
         )
      );
   }

   public final void __m_a_24a796ab4c1a(float var1) {
      this.__f_a_f67ab10ad4e4 *= var1;
      this.__f_b_f67ab10ad4e4 *= var1;
      this.__f_c_f67ab10ad4e4 *= var1;
      this.__f_d_f67ab10ad4e4 *= var1;
   }

   public final void __m_b_84e12e335099(Recovered_bb82f6304dab var1) {
      this.__f_a_f67ab10ad4e4 += var1.__f_a_f67ab10ad4e4;
      this.__f_b_f67ab10ad4e4 += var1.__f_b_f67ab10ad4e4;
      this.__f_c_f67ab10ad4e4 += var1.__f_c_f67ab10ad4e4;
      this.__f_d_f67ab10ad4e4 += var1.__f_d_f67ab10ad4e4;
   }

   public final void __m_c_84e12e335099(Recovered_bb82f6304dab var1) {
      this.__f_a_f67ab10ad4e4 -= var1.__f_a_f67ab10ad4e4;
      this.__f_b_f67ab10ad4e4 -= var1.__f_b_f67ab10ad4e4;
      this.__f_c_f67ab10ad4e4 -= var1.__f_c_f67ab10ad4e4;
      this.__f_d_f67ab10ad4e4 -= var1.__f_d_f67ab10ad4e4;
   }

   public final void __m_a_396c2cafe22a(Recovered_bb82f6304dab var1, Recovered_bb82f6304dab var2) {
      this.__f_a_f67ab10ad4e4 = var1.__f_a_f67ab10ad4e4 - var2.__f_a_f67ab10ad4e4;
      this.__f_b_f67ab10ad4e4 = var1.__f_b_f67ab10ad4e4 - var2.__f_b_f67ab10ad4e4;
      this.__f_c_f67ab10ad4e4 = var1.__f_c_f67ab10ad4e4 - var2.__f_c_f67ab10ad4e4;
      this.__f_d_f67ab10ad4e4 = var1.__f_d_f67ab10ad4e4 - var2.__f_d_f67ab10ad4e4;
   }

   public final float __m_a_f5e9f4b20bdd(Recovered_bb82f6304dab var1) {
      return this.__f_a_f67ab10ad4e4 * var1.__f_a_f67ab10ad4e4
         + this.__f_b_f67ab10ad4e4 * var1.__f_b_f67ab10ad4e4
         + this.__f_c_f67ab10ad4e4 * var1.__f_c_f67ab10ad4e4
         + this.__f_d_f67ab10ad4e4 * var1.__f_d_f67ab10ad4e4;
   }

   public final void __m_b_396c2cafe22a(Recovered_bb82f6304dab var1, Recovered_bb82f6304dab var2) {
      this.__f_a_f67ab10ad4e4 = var1.__f_b_f67ab10ad4e4 * var2.__f_c_f67ab10ad4e4 - var1.__f_c_f67ab10ad4e4 * var2.__f_b_f67ab10ad4e4;
      this.__f_b_f67ab10ad4e4 = var1.__f_c_f67ab10ad4e4 * var2.__f_a_f67ab10ad4e4 - var1.__f_a_f67ab10ad4e4 * var2.__f_c_f67ab10ad4e4;
      this.__f_c_f67ab10ad4e4 = var1.__f_a_f67ab10ad4e4 * var2.__f_b_f67ab10ad4e4 - var1.__f_b_f67ab10ad4e4 * var2.__f_a_f67ab10ad4e4;
      this.__f_d_f67ab10ad4e4 = 0.0F;
   }

   public final boolean __m_a_aae029aa0a82() {
      float var1;
      if ((
            var1 = this.__f_a_f67ab10ad4e4 * this.__f_a_f67ab10ad4e4
               + this.__f_b_f67ab10ad4e4 * this.__f_b_f67ab10ad4e4
               + this.__f_c_f67ab10ad4e4 * this.__f_c_f67ab10ad4e4
               + this.__f_d_f67ab10ad4e4 * this.__f_d_f67ab10ad4e4
         )
         < 1.0E-5F) {
         return false;
      } else {
         float var2 = 1.0F / (float)Math.sqrt((double)var1);
         this.__f_a_f67ab10ad4e4 *= var2;
         this.__f_b_f67ab10ad4e4 *= var2;
         this.__f_c_f67ab10ad4e4 *= var2;
         this.__f_d_f67ab10ad4e4 *= var2;
         return true;
      }
   }
}
