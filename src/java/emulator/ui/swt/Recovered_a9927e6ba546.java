package emulator.ui.swt;

import java.util.Random;

final class Recovered_a9927e6ba546 implements Runnable {
   int __f_a_a83dd0ccbffe;
   boolean __f_a_bbeebd879e1d;
   Random __f_a_5650d2a3fb10;
   int __f_b_a83dd0ccbffe;
   int __f_c_a83dd0ccbffe;
   private final Recovered_c1aea3247ce9 __f_a_61804d157b9a;

   Recovered_a9927e6ba546(Recovered_c1aea3247ce9 var1) {
      this.__f_a_61804d157b9a = var1;
      Recovered_c1aea3247ce9.__m_a_2fd290e33727(var1, System.currentTimeMillis());
      this.__f_a_bbeebd879e1d = false;
      this.__f_a_5650d2a3fb10 = new Random();
   }

   public final void run() {
      this.__f_a_a83dd0ccbffe = 10;
      Recovered_c17e9da0c28e var1 = new Recovered_c17e9da0c28e(this.__f_a_61804d157b9a, 0, 0, true);

      while(
         System.currentTimeMillis() - Recovered_c1aea3247ce9.__m_a_b9ac71838126(this.__f_a_61804d157b9a)
               < Recovered_c1aea3247ce9.__m_b_b9ac71838126(this.__f_a_61804d157b9a)
            && !this.__f_a_bbeebd879e1d
      ) {
         if (Recovered_c1aea3247ce9.__m_a_e8258d19c621(this.__f_a_61804d157b9a) != 2) {
            Recovered_a484ab02a16b.__m_a_f98697054d83(var1);
            this.__f_b_a83dd0ccbffe = var1.__f_a_a83dd0ccbffe;
            this.__f_c_a83dd0ccbffe = var1.__f_b_a83dd0ccbffe;
            if (this.__f_a_a83dd0ccbffe++ > 10) {
               Recovered_a484ab02a16b.__m_b_f98697054d83(
                  new Recovered_c17e9da0c28e(
                     this.__f_a_61804d157b9a,
                     this.__f_b_a83dd0ccbffe + this.__f_a_5650d2a3fb10.nextInt() % 5,
                     this.__f_c_a83dd0ccbffe + this.__f_a_5650d2a3fb10.nextInt() % 5,
                     false
                  )
               );
               this.__f_a_a83dd0ccbffe = 0;
            }

            Recovered_a484ab02a16b.__m_b_f98697054d83(
               new Recovered_c17e9da0c28e(this.__f_a_61804d157b9a, this.__f_b_a83dd0ccbffe, this.__f_c_a83dd0ccbffe, false)
            );
         }

         try {
            Thread.sleep(1L);
         } catch (InterruptedException var3) {
         }
      }

      Recovered_c1aea3247ce9.__m_a_646015f0d6e7(this.__f_a_61804d157b9a, null);
   }
}
