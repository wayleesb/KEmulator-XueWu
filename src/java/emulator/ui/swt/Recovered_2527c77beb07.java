package emulator.ui.swt;

import emulator.Recovered_a85676b0b1eb;
import org.eclipse.swt.events.KeyAdapter;
import org.eclipse.swt.events.KeyEvent;

final class Recovered_2527c77beb07 extends KeyAdapter {
   private final Recovered_fe44c87efafa __f_a_182e69881890;

   Recovered_2527c77beb07(Recovered_fe44c87efafa var1) {
      this.__f_a_182e69881890 = var1;
   }

   public final void keyPressed(KeyEvent var1) {
      var1.keyCode &= -16777217;
      if (Recovered_fe44c87efafa.__m_b_2baeb158b630(this.__f_a_182e69881890).getSelectionIndex() == 0
         && Recovered_a85676b0b1eb.__m_a_7b622a9996ce(String.valueOf(var1.keyCode)) != null) {
         Recovered_fe44c87efafa.__m_r_43a86e857082(this.__f_a_182e69881890).setText(Recovered_a85676b0b1eb.__m_a_7b622a9996ce(String.valueOf(var1.keyCode)));
         Recovered_fe44c87efafa.__m_a_44c5829186c1()[13] = Recovered_fe44c87efafa.__m_r_43a86e857082(this.__f_a_182e69881890).getText().trim();
      }
   }
}
