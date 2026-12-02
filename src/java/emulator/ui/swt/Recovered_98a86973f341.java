package emulator.ui.swt;

import org.eclipse.swt.events.MouseAdapter;
import org.eclipse.swt.events.MouseEvent;
import org.eclipse.swt.widgets.MenuItem;

final class Recovered_98a86973f341 extends MouseAdapter {
   private final Recovered_e56392851117 __f_a_e20e63281326;

   Recovered_98a86973f341(Recovered_e56392851117 var1) {
      this.__f_a_e20e63281326 = var1;
   }

   public final void mouseDown(MouseEvent var1) {
      label27:
      if (var1.button == 3) {
         MenuItem var10000;
         label25: {
            Recovered_e56392851117.__m_b_7b607d303244(this.__f_a_e20e63281326);
            Recovered_e56392851117.__m_d_dc1d5ddd277d(this.__f_a_e20e63281326, 4);
            switch(Recovered_e56392851117.__m_c_7b607d303244(this.__f_a_e20e63281326)) {
               case 0:
                  Recovered_e56392851117.__m_e_10587eb89986(this.__f_a_e20e63281326).setSelection(false);
                  var10000 = Recovered_e56392851117.__m_f_10587eb89986(this.__f_a_e20e63281326);
                  break label25;
               case 1:
                  Recovered_e56392851117.__m_f_10587eb89986(this.__f_a_e20e63281326).setSelection(false);
                  var10000 = Recovered_e56392851117.__m_g_10587eb89986(this.__f_a_e20e63281326);
                  break label25;
               case 2:
                  Recovered_e56392851117.__m_g_10587eb89986(this.__f_a_e20e63281326).setSelection(false);
                  if (Recovered_e56392851117.__m_a_7b607d303244(this.__f_a_e20e63281326) == 0) {
                     var10000 = Recovered_e56392851117.__m_a_10587eb89986(this.__f_a_e20e63281326);
                     break label25;
                  }

                  Recovered_e56392851117.__m_b_7b607d303244(this.__f_a_e20e63281326);
                  break;
               case 3:
                  Recovered_e56392851117.__m_a_10587eb89986(this.__f_a_e20e63281326).setSelection(false);
                  break;
               default:
                  break label27;
            }

            var10000 = Recovered_e56392851117.__m_e_10587eb89986(this.__f_a_e20e63281326);
         }

         var10000.setSelection(true);
      } else if (var1.button == 1) {
         Recovered_e56392851117.__m_e_dc1d5ddd277d(this.__f_a_e20e63281326, var1.__f_x_a83dd0ccbffe);
         Recovered_e56392851117.__m_f_dc1d5ddd277d(this.__f_a_e20e63281326, var1.__f_y_a83dd0ccbffe);
      }

      Recovered_e56392851117.__m_a_bc8200973731(this.__f_a_e20e63281326).forceFocus();
   }
}
