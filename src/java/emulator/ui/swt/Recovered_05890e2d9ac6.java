package emulator.ui.swt;

import emulator.Recovered_b68981c32a9a;
import emulator.Recovered_b756dad47687;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;

final class Recovered_05890e2d9ac6 extends SelectionAdapter {
   private final Recovered_fe44c87efafa __f_a_182e69881890;

   Recovered_05890e2d9ac6(Recovered_fe44c87efafa var1) {
      this.__f_a_182e69881890 = var1;
   }

   public final void widgetSelected(SelectionEvent var1) {
      Recovered_b68981c32a9a.__f_d_a83dd0ccbffe = Recovered_fe44c87efafa.__m_a_db23af990ca3(this.__f_a_182e69881890).getSelection();
      Recovered_fe44c87efafa.__m_a_8896e5e7a76d(this.__f_a_182e69881890)
         .setText(
            Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_MAX_FPS", "Max FPS:")
               + " "
               + (Recovered_b68981c32a9a.__f_d_a83dd0ccbffe > 50 ? "∞" : String.valueOf(Recovered_b68981c32a9a.__f_d_a83dd0ccbffe))
         );
   }
}
