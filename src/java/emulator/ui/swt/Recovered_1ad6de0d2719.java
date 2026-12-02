package emulator.ui.swt;

import org.eclipse.swt.events.ShellAdapter;
import org.eclipse.swt.events.ShellEvent;

final class Recovered_1ad6de0d2719 extends ShellAdapter {
   private final Recovered_c1aea3247ce9 __f_a_61804d157b9a;

   Recovered_1ad6de0d2719(Recovered_c1aea3247ce9 var1) {
      this.__f_a_61804d157b9a = var1;
   }

   public final void shellDeactivated(ShellEvent var1) {
      for(int var2 = Recovered_c1aea3247ce9.__m_a_a6c24dd87667(this.__f_a_61804d157b9a).length - 1; var2 >= 0; --var2) {
         if (Recovered_c1aea3247ce9.__m_a_a6c24dd87667(this.__f_a_61804d157b9a)[var2]) {
            this.__f_a_61804d157b9a.__m_b_d00df7729def(var2);
         }
      }
   }
}
