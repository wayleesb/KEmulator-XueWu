package emulator.media;

import emulator.Emulator;

public final class Recovered_7d797278ee4f {
   Recovered_f1340deaa5c5 __f_a_e6a3afc77608 = new Recovered_f1340deaa5c5();
   int __f_a_a83dd0ccbffe;
   byte[] __f_a_1be31765b9ea;
   static int __f_b_a83dd0ccbffe;
   static int __f_c_a83dd0ccbffe;
   static final int[] __f_a_28f5b604679c = new int[]{
      25, 28, 31, 35, 40, 45, 50, 56, 63, 70, 80, 90, 100, 112, 125, 140, 160, 180, 200, 225, 250, 285, 320, 355, 400, 450, 500, 565, 635, 715, 800, 900
   };

   public Recovered_7d797278ee4f(byte[] var1) {
      this.__f_a_a83dd0ccbffe = var1.length;
      this.__f_a_1be31765b9ea = new byte[this.__f_a_a83dd0ccbffe + 10];
      System.arraycopy(var1, 0, this.__f_a_1be31765b9ea, 0, this.__f_a_a83dd0ccbffe);
      this.__m_a_cb303bd1b10a(this.__f_a_1be31765b9ea);
   }

   public final byte[] __m_a_6d5f119058f7() {
      return this.__f_a_e6a3afc77608.__m_a_6d5f119058f7();
   }

   private static int __m_a_4e6e478e49d2(byte[] var0, int var1) {
      int var3 = ((var0[__f_b_a83dd0ccbffe] & 255) << 8) + (var0[__f_b_a83dd0ccbffe + 1] & 255) >> 16 - (var1 + __f_c_a83dd0ccbffe) & (1 << var1) - 1;
      __f_c_a83dd0ccbffe += var1;
      if (__f_c_a83dd0ccbffe > 7) {
         __f_c_a83dd0ccbffe -= 8;
         ++__f_b_a83dd0ccbffe;
      }

      return var3;
   }

   private static int __m_a_0f7a48eca20d(int var0) {
      return __f_a_28f5b604679c[var0];
   }

   private void __m_a_cb303bd1b10a(byte[] var1) {
      __f_b_a83dd0ccbffe = 0;
      __f_c_a83dd0ccbffe = 0;
      boolean var5 = false;
      __m_a_4e6e478e49d2(var1, 8);
      __m_a_4e6e478e49d2(var1, 8);
      __m_a_4e6e478e49d2(var1, 7);
      int var2;
      if ((var2 = __m_a_4e6e478e49d2(var1, 3)) != 1 && var2 != 2) {
         Emulator.getEmulator().getLogStream().println("Unsupported ringtone type");
      } else {
         var2 = __m_a_4e6e478e49d2(var1, 4);

         for(int var6 = 0; var6 < var2; ++var6) {
            __m_a_4e6e478e49d2(var1, 8);
         }

         for(int var3 = __m_a_4e6e478e49d2(var1, 8); __f_b_a83dd0ccbffe < this.__f_a_a83dd0ccbffe && var3 != 0; --var3) {
            __m_a_4e6e478e49d2(var1, 3);
            __m_a_4e6e478e49d2(var1, 2);
            __m_a_4e6e478e49d2(var1, 4);
            int var4 = __m_a_4e6e478e49d2(var1, 8);

            for(int var8 = 0; var8 < var4 && __f_b_a83dd0ccbffe < this.__f_a_a83dd0ccbffe; ++var8) {
               switch(__m_a_4e6e478e49d2(var1, 3)) {
                  case 0:
                     __m_a_4e6e478e49d2(var1, 2);
                     break;
                  case 1:
                     if (!var5) {
                        this.__f_a_e6a3afc77608.__m_a_da8c82d5d403();
                        var5 = true;
                     }

                     this.__f_a_e6a3afc77608.__f_a_a83dd0ccbffe = __m_a_4e6e478e49d2(var1, 4);
                     this.__f_a_e6a3afc77608.__f_b_a83dd0ccbffe = __m_a_4e6e478e49d2(var1, 3);
                     this.__f_a_e6a3afc77608.__f_c_a83dd0ccbffe = __m_a_4e6e478e49d2(var1, 2);
                     this.__f_a_e6a3afc77608.__m_b_da8c82d5d403();
                     break;
                  case 2:
                     this.__f_a_e6a3afc77608.__f_d_a83dd0ccbffe = __m_a_4e6e478e49d2(var1, 2);
                     if (this.__f_a_e6a3afc77608.__f_d_a83dd0ccbffe > 0) {
                        --this.__f_a_e6a3afc77608.__f_d_a83dd0ccbffe;
                     }
                     break;
                  case 3:
                     __m_a_4e6e478e49d2(var1, 2);
                     break;
                  case 4:
                     this.__f_a_e6a3afc77608.__f_e_a83dd0ccbffe = __m_a_0f7a48eca20d(__m_a_4e6e478e49d2(var1, 5));
                     if (var5) {
                        this.__f_a_e6a3afc77608.__m_c_da8c82d5d403();
                     }
                     break;
                  case 5:
                     this.__f_a_e6a3afc77608.__f_f_a83dd0ccbffe = __m_a_4e6e478e49d2(var1, 4);
               }
            }

            if (__f_b_a83dd0ccbffe >= this.__f_a_a83dd0ccbffe) {
               break;
            }
         }

         this.__f_a_e6a3afc77608.__m_d_da8c82d5d403();
      }
   }
}
