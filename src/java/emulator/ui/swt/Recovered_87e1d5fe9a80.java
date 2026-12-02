package emulator.ui.swt;

import emulator.Recovered_b756dad47687;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;

final class Recovered_87e1d5fe9a80 extends SelectionAdapter {
   private final Recovered_e56392851117 __f_a_e20e63281326;

   Recovered_87e1d5fe9a80(Recovered_e56392851117 var1) {
      this.__f_a_e20e63281326 = var1;
   }

   public final void widgetSelected(SelectionEvent var1) {
      Recovered_9680cf763a83 var2;
      (var2 = new Recovered_9680cf763a83(Recovered_e56392851117.__m_a_544293ddbbc2(this.__f_a_e20e63281326), 1))
         .setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMERA_CLIP_PLANES", "Clipping Planes"));
      var2.__m_a_dd322a622a12(
         Recovered_e56392851117.__m_a_f8f750c76713(this.__f_a_e20e63281326), Recovered_e56392851117.__m_b_f8f750c76713(this.__f_a_e20e63281326)
      );
      var2.__m_a_da8c82d5d403();
      if (Recovered_e56392851117.__m_a_7b607d303244(this.__f_a_e20e63281326) == 0) {
         if (var2.__f_b_f67ab10ad4e4 > 0.0F) {
            Recovered_e56392851117.__m_a_c1dac390f4ea(this.__f_a_e20e63281326, var2.__f_b_f67ab10ad4e4);
         }

         if (var2.__f_c_f67ab10ad4e4 > 0.0F) {
            Recovered_e56392851117.__m_b_c1dac390f4ea(this.__f_a_e20e63281326, var2.__f_c_f67ab10ad4e4);
         }
      } else {
         Recovered_e56392851117.__m_a_c1dac390f4ea(this.__f_a_e20e63281326, var2.__f_b_f67ab10ad4e4);
         Recovered_e56392851117.__m_b_c1dac390f4ea(this.__f_a_e20e63281326, var2.__f_c_f67ab10ad4e4);
      }

      Recovered_e56392851117.__m_c_01bbc6d1c9f4(this.__f_a_e20e63281326);
   }
}
