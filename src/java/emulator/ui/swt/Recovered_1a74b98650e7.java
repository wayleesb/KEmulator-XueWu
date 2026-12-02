package emulator.ui.swt;

import java.io.File;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;

final class Recovered_1a74b98650e7 extends SelectionAdapter {
   private final Recovered_fe44c87efafa __f_a_182e69881890;

   Recovered_1a74b98650e7(Recovered_fe44c87efafa var1) {
      this.__f_a_182e69881890 = var1;
   }

   public final void widgetSelected(SelectionEvent var1) {
      String var2 = Recovered_fe44c87efafa.__m_a_7a2b225ad697(this.__f_a_182e69881890) + ".";

      for(int var3 = 0; var3 < Recovered_fe44c87efafa.__m_a_b5e918a7c8b6(this.__f_a_182e69881890).getItemCount(); ++var3) {
         File var4;
         if (Recovered_fe44c87efafa.__m_a_b5e918a7c8b6(this.__f_a_182e69881890).getItem(var3).getChecked()
            && (var4 = new File(var2 + Recovered_fe44c87efafa.__m_a_b5e918a7c8b6(this.__f_a_182e69881890).getItem(var3).getText().trim())).exists()) {
            File[] var5 = var4.listFiles();

            for(int var6 = 0; var6 < var5.length; ++var6) {
               var5[var6].delete();
            }

            var4.delete();
         }
      }

      Recovered_fe44c87efafa.__m_e_18bf950d0bc8(this.__f_a_182e69881890);
   }
}
