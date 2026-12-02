package emulator.ui.swt;

import emulator.Recovered_62252cc3694f;
import emulator.Recovered_92e033991c05;
import org.eclipse.swt.events.ModifyEvent;
import org.eclipse.swt.events.ModifyListener;

final class Recovered_38512ac5303f implements ModifyListener {
   private final Recovered_fe44c87efafa __f_a_182e69881890;

   Recovered_38512ac5303f(Recovered_fe44c87efafa var1) {
      this.__f_a_182e69881890 = var1;
   }

   public final void modifyText(ModifyEvent var1) {
      Recovered_92e033991c05 var2 = Recovered_62252cc3694f.__f_a_ef2eb5a644e8;
      Recovered_62252cc3694f.__f_a_ef2eb5a644e8 = Recovered_62252cc3694f.__m_a_65db1e5f7ae0(
         Recovered_fe44c87efafa.__m_a_2baeb158b630(this.__f_a_182e69881890).getText().trim()
      );
      this.__f_a_182e69881890.updateCustomProperties();
      Recovered_fe44c87efafa.__m_a_18bf950d0bc8(this.__f_a_182e69881890);
      Recovered_62252cc3694f.__f_a_ef2eb5a644e8 = var2;
      this.__f_a_182e69881890.updateCustomProperties();
   }
}
