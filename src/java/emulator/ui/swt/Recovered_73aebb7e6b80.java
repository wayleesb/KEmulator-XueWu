package emulator.ui.swt;

import emulator.Recovered_b756dad47687;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;

final class Recovered_73aebb7e6b80 extends SelectionAdapter {
   private final Recovered_e56392851117 __f_a_e20e63281326;

   Recovered_73aebb7e6b80(Recovered_e56392851117 var1) {
      this.__f_a_e20e63281326 = var1;
   }

   public final void widgetSelected(SelectionEvent var1) {
      Recovered_9680cf763a83 var2;
      (var2 = new Recovered_9680cf763a83(Recovered_e56392851117.__m_a_544293ddbbc2(this.__f_a_e20e63281326), 0))
         .setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMEAR_FIELD_OF_VIEW", "Field of View"));
      var2.__m_a_24a796ab4c1a(Recovered_e56392851117.__m_c_f8f750c76713(this.__f_a_e20e63281326));
      var2.__m_a_da8c82d5d403();
      if (var2.__f_a_f67ab10ad4e4 > 0.0F) {
         if (Recovered_e56392851117.__m_a_7b607d303244(this.__f_a_e20e63281326) == 0) {
            if (var2.__f_a_f67ab10ad4e4 < 180.0F) {
               Recovered_e56392851117.__m_c_c1dac390f4ea(this.__f_a_e20e63281326, var2.__f_a_f67ab10ad4e4);
            }
         } else {
            Recovered_e56392851117.__m_c_c1dac390f4ea(this.__f_a_e20e63281326, var2.__f_a_f67ab10ad4e4);
         }

         Recovered_e56392851117.__m_c_01bbc6d1c9f4(this.__f_a_e20e63281326);
      }
   }
}
