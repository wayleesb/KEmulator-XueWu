package emulator.ui.swt;

import org.eclipse.swt.widgets.Event;
import org.eclipse.swt.widgets.Listener;

final class Recovered_f5da4b7cc909 implements Listener {
   private final Recovered_e56392851117 __f_a_e20e63281326;

   Recovered_f5da4b7cc909(Recovered_e56392851117 var1) {
      this.__f_a_e20e63281326 = var1;
   }

   public final void handleEvent(Event var1) {
      switch(var1.type) {
         case 37:
            Recovered_e56392851117.__m_g_c1dac390f4ea(this.__f_a_e20e63281326, (float)var1.count);
            if (Recovered_e56392851117.__m_c_f8f750c76713(this.__f_a_e20e63281326) <= 0.0F) {
               Recovered_e56392851117.__m_h_c1dac390f4ea(this.__f_a_e20e63281326, (float)var1.count);
            } else if (Recovered_e56392851117.__m_c_f8f750c76713(this.__f_a_e20e63281326) >= 180.0F
               && Recovered_e56392851117.__m_a_7b607d303244(this.__f_a_e20e63281326) == 0) {
               Recovered_e56392851117.__m_h_c1dac390f4ea(this.__f_a_e20e63281326, (float)var1.count);
            }

            Recovered_e56392851117.__m_c_01bbc6d1c9f4(this.__f_a_e20e63281326);
      }
   }
}
