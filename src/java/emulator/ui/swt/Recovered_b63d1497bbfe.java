package emulator.ui.swt;

import org.eclipse.swt.events.ModifyEvent;
import org.eclipse.swt.events.ModifyListener;

final class Recovered_b63d1497bbfe implements ModifyListener {
   private final Recovered_d5479ae594ce __f_a_5de2d1396c46;

   Recovered_b63d1497bbfe(Recovered_d5479ae594ce var1) {
      this.__f_a_5de2d1396c46 = var1;
   }

   public final void modifyText(ModifyEvent var1) {
      this.__f_a_5de2d1396c46.__f_a_bbeebd879e1d = true;
      Recovered_d5479ae594ce.__m_a_fa0ecb4cbc42(this.__f_a_5de2d1396c46);
      this.__f_a_5de2d1396c46.__f_a_bbeebd879e1d = false;
      this.__f_a_5de2d1396c46.run();
   }
}
