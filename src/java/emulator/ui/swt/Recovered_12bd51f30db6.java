package emulator.ui.swt;

import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;

final class Recovered_12bd51f30db6 extends SelectionAdapter {
   private final Recovered_fe44c87efafa __f_a_182e69881890;

   Recovered_12bd51f30db6(Recovered_fe44c87efafa var1) {
      this.__f_a_182e69881890 = var1;
   }

   public final void widgetSelected(SelectionEvent var1) {
      for(int var2 = 0; var2 < Recovered_fe44c87efafa.__m_a_b5e918a7c8b6(this.__f_a_182e69881890).getItemCount(); ++var2) {
         Recovered_fe44c87efafa.__m_a_b5e918a7c8b6(this.__f_a_182e69881890).getItem(var2).setChecked(true);
      }
   }
}
