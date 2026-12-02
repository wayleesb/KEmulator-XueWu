package emulator.ui.swt;

import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.widgets.Shell;

final class Recovered_edcee57fd626 extends SelectionAdapter {
   private final Shell __f_a_8df0051b6e74;
   private final Recovered_9680cf763a83 __f_a_4576f16f9f4b;

   Recovered_edcee57fd626(Recovered_9680cf763a83 var1, Shell var2) {
      this.__f_a_4576f16f9f4b = var1;
      this.__f_a_8df0051b6e74 = var2;
   }

   public final void widgetSelected(SelectionEvent var1) {
      if (Recovered_9680cf763a83.__m_a_f96d1e3e37b5(this.__f_a_4576f16f9f4b) == 0) {
         this.__f_a_4576f16f9f4b.__f_a_f67ab10ad4e4 = Float.parseFloat(Recovered_9680cf763a83.__m_a_b87b2e9cbb19(this.__f_a_4576f16f9f4b).getText());
      } else if (Recovered_9680cf763a83.__m_a_f96d1e3e37b5(this.__f_a_4576f16f9f4b) == 1) {
         this.__f_a_4576f16f9f4b.__f_b_f67ab10ad4e4 = Float.parseFloat(Recovered_9680cf763a83.__m_b_b87b2e9cbb19(this.__f_a_4576f16f9f4b).getText());
         this.__f_a_4576f16f9f4b.__f_c_f67ab10ad4e4 = Float.parseFloat(Recovered_9680cf763a83.__m_c_b87b2e9cbb19(this.__f_a_4576f16f9f4b).getText());
      } else {
         this.__f_a_4576f16f9f4b.__f_d_f67ab10ad4e4 = Float.parseFloat(Recovered_9680cf763a83.__m_d_b87b2e9cbb19(this.__f_a_4576f16f9f4b).getText());
         this.__f_a_4576f16f9f4b.__f_e_f67ab10ad4e4 = Float.parseFloat(Recovered_9680cf763a83.__m_e_b87b2e9cbb19(this.__f_a_4576f16f9f4b).getText());
         this.__f_a_4576f16f9f4b.__f_f_f67ab10ad4e4 = Float.parseFloat(Recovered_9680cf763a83.__m_f_b87b2e9cbb19(this.__f_a_4576f16f9f4b).getText());
      }

      this.__f_a_8df0051b6e74.close();
   }
}
