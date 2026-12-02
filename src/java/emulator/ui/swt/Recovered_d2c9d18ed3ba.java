package emulator.ui.swt;

import emulator.Emulator;

final class Recovered_d2c9d18ed3ba implements Runnable {
   private final Recovered_968bdf72847d __f_a_e52602bd2a02;

   Recovered_d2c9d18ed3ba(Recovered_968bdf72847d var1) {
      this.__f_a_e52602bd2a02 = var1;
   }

   public final void run() {
      Recovered_968bdf72847d.__m_a_9340a8647b7c(this.__f_a_e52602bd2a02).setVisible(false);
      ((Recovered_c1aea3247ce9)Emulator.getEmulator().getScreen()).__m_b_f633c984d8bb(true);
   }
}
