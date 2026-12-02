package emulator.ui.swt;

import org.eclipse.swt.events.ModifyEvent;
import org.eclipse.swt.events.ModifyListener;

final class Recovered_a65d7e13415b implements ModifyListener {
   private final Recovered_fe44c87efafa __f_a_182e69881890;

   Recovered_a65d7e13415b(Recovered_fe44c87efafa var1) {
      this.__f_a_182e69881890 = var1;
   }

   public final void modifyText(ModifyEvent var1) {
      boolean var2 = Recovered_fe44c87efafa.__m_c_2baeb158b630(this.__f_a_182e69881890).getSelectionIndex() != 0;
      Recovered_fe44c87efafa.__m_u_43a86e857082(this.__f_a_182e69881890).setEnabled(var2);
      Recovered_fe44c87efafa.__m_v_43a86e857082(this.__f_a_182e69881890).setEnabled(var2);
      Recovered_fe44c87efafa.__m_w_43a86e857082(this.__f_a_182e69881890).setEnabled(var2);
      Recovered_fe44c87efafa.__m_x_43a86e857082(this.__f_a_182e69881890).setEnabled(var2);
      Recovered_fe44c87efafa.__m_y_43a86e857082(this.__f_a_182e69881890).setEnabled(var2);
      Recovered_fe44c87efafa.__m_a_feef47d7e9ac(this.__f_a_182e69881890).setEnabled(var2);
      Recovered_fe44c87efafa.__m_g_18bf950d0bc8(this.__f_a_182e69881890);
   }
}
