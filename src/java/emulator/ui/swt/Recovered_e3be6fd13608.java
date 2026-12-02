package emulator.ui.swt;

import org.eclipse.swt.events.ShellAdapter;
import org.eclipse.swt.events.ShellEvent;

final class Recovered_e3be6fd13608 extends ShellAdapter {
   private final Recovered_e56392851117 __f_a_e20e63281326;

   Recovered_e3be6fd13608(Recovered_e56392851117 var1) {
      this.__f_a_e20e63281326 = var1;
   }

   public final void shellClosed(ShellEvent var1) {
      var1.doit = false;
      this.__f_a_e20e63281326.__m_b_da8c82d5d403();
   }
}
