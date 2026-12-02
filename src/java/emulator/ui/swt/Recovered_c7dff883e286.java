package emulator.ui.swt;

import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.events.SelectionListener;

final class Recovered_c7dff883e286 implements SelectionListener {
   private final Recovered_fe44c87efafa __f_a_182e69881890;

   Recovered_c7dff883e286(Recovered_fe44c87efafa var1) {
      this.__f_a_182e69881890 = var1;
   }

   public final void widgetSelected(SelectionEvent var1) {
      Recovered_fe44c87efafa.__m_b_18bf950d0bc8(this.__f_a_182e69881890);
      this.__f_a_182e69881890.saveProperties();
      Recovered_fe44c87efafa.__m_a_51e747ba0ae4(this.__f_a_182e69881890).dispose();
   }

   public final void widgetDefaultSelected(SelectionEvent var1) {
   }
}
