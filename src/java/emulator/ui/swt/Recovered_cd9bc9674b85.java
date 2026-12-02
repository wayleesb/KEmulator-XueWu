package emulator.ui.swt;

import emulator.graphics3D.view.Recovered_886b34ffba2f;
import org.eclipse.swt.widgets.Event;
import org.eclipse.swt.widgets.Listener;

final class Recovered_cd9bc9674b85 implements Listener {
   private final Recovered_e56392851117 __f_a_e20e63281326;

   Recovered_cd9bc9674b85(Recovered_e56392851117 var1) {
      this.__f_a_e20e63281326 = var1;
   }

   public final void handleEvent(Event var1) {
      switch(var1.type) {
         case 12:
            Recovered_e56392851117.__m_b_b0bb745770d7(this.__f_a_e20e63281326, false);
            Recovered_886b34ffba2f.__m_c_da8c82d5d403();
      }
   }
}
