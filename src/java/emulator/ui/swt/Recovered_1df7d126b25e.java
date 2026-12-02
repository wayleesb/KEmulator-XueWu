package emulator.ui.swt;

import emulator.Recovered_b756dad47687;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;

final class Recovered_1df7d126b25e extends SelectionAdapter {
   private final Recovered_e56392851117 __f_a_e20e63281326;

   Recovered_1df7d126b25e(Recovered_e56392851117 var1) {
      this.__f_a_e20e63281326 = var1;
   }

   public final void widgetSelected(SelectionEvent var1) {
      Recovered_9680cf763a83 var2;
      (var2 = new Recovered_9680cf763a83(Recovered_e56392851117.__m_a_544293ddbbc2(this.__f_a_e20e63281326), 2))
         .setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMEAR_POSITION", "Camera Position"));
      var2.__m_a_c151fe78a0b3(
         Recovered_e56392851117.__m_d_f8f750c76713(this.__f_a_e20e63281326),
         Recovered_e56392851117.__m_e_f8f750c76713(this.__f_a_e20e63281326),
         Recovered_e56392851117.__m_f_f8f750c76713(this.__f_a_e20e63281326)
      );
      var2.__m_a_da8c82d5d403();
      Recovered_e56392851117.__m_d_c1dac390f4ea(this.__f_a_e20e63281326, var2.__f_d_f67ab10ad4e4);
      Recovered_e56392851117.__m_e_c1dac390f4ea(this.__f_a_e20e63281326, var2.__f_e_f67ab10ad4e4);
      Recovered_e56392851117.__m_f_c1dac390f4ea(this.__f_a_e20e63281326, var2.__f_f_f67ab10ad4e4);
   }
}
