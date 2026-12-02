package emulator.ui.swt;

import emulator.Emulator;

final class Recovered_c74f8e7d93c4 implements Runnable {
   private final Recovered_968bdf72847d __f_a_e52602bd2a02;

   Recovered_c74f8e7d93c4(Recovered_968bdf72847d var1) {
      this.__f_a_e52602bd2a02 = var1;
   }

   public final void run() {
      this.__f_a_e52602bd2a02
         .__m_a_df16004b03da(
            Recovered_968bdf72847d.__m_a_4257f20220b4(this.__f_a_e52602bd2a02), Recovered_968bdf72847d.__m_b_4257f20220b4(this.__f_a_e52602bd2a02)
         );
      Recovered_968bdf72847d.__m_a_9340a8647b7c(this.__f_a_e52602bd2a02).setVisible(true);
      this.__f_a_e52602bd2a02.__m_a_24a796ab4c1a(Recovered_968bdf72847d.__m_a_6834b33bbed9(this.__f_a_e52602bd2a02));
      ((Recovered_c1aea3247ce9)Emulator.getEmulator().getScreen()).__m_b_f633c984d8bb(false);
   }
}
