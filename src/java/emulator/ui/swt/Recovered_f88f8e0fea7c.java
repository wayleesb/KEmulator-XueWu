package emulator.ui.swt;

import emulator.Recovered_76e5a2c81f30;
import org.eclipse.swt.widgets.Text;

final class Recovered_f88f8e0fea7c implements Runnable {
   private final Recovered_fe44c87efafa __f_a_182e69881890;

   Recovered_f88f8e0fea7c(Recovered_fe44c87efafa var1) {
      this.__f_a_182e69881890 = var1;
   }

   public final void run() {
      int var1;
      if ((var1 = Recovered_fe44c87efafa.__m_b_2baeb158b630(this.__f_a_182e69881890).getSelectionIndex()) != 0) {
         String var2;
         String var3;
         if (!(var3 = var2 = Recovered_76e5a2c81f30.__m_a_0e30dfc96608()).equalsIgnoreCase("LEFT")
            && !var3.equalsIgnoreCase("RIGHT")
            && !var3.equalsIgnoreCase("UP")
            && !var3.equalsIgnoreCase("DOWN")) {
            var3 = "B_" + var3;
         }

         --var1;
         Text var10000;
         if (Recovered_fe44c87efafa.__m_l_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 0, var2);
            var10000 = Recovered_fe44c87efafa.__m_l_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_c_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 1, var2);
            var10000 = Recovered_fe44c87efafa.__m_c_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_d_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 2, var2);
            var10000 = Recovered_fe44c87efafa.__m_d_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_e_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 3, var2);
            var10000 = Recovered_fe44c87efafa.__m_e_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_f_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 4, var2);
            var10000 = Recovered_fe44c87efafa.__m_f_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_g_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 5, var2);
            var10000 = Recovered_fe44c87efafa.__m_g_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_h_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 6, var2);
            var10000 = Recovered_fe44c87efafa.__m_h_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_i_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 7, var2);
            var10000 = Recovered_fe44c87efafa.__m_i_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_j_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 8, var2);
            var10000 = Recovered_fe44c87efafa.__m_j_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_k_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 9, var2);
            var10000 = Recovered_fe44c87efafa.__m_k_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_m_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 10, var2);
            var10000 = Recovered_fe44c87efafa.__m_m_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_n_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 11, var2);
            var10000 = Recovered_fe44c87efafa.__m_n_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_o_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 14, var2);
            var10000 = Recovered_fe44c87efafa.__m_o_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_p_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 15, var2);
            var10000 = Recovered_fe44c87efafa.__m_p_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_q_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 12, var2);
            var10000 = Recovered_fe44c87efafa.__m_q_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_r_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 13, var2);
            var10000 = Recovered_fe44c87efafa.__m_r_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_s_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 16, var2);
            var10000 = Recovered_fe44c87efafa.__m_s_43a86e857082(this.__f_a_182e69881890);
         } else if (Recovered_fe44c87efafa.__m_a_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 17, var2);
            var10000 = Recovered_fe44c87efafa.__m_a_43a86e857082(this.__f_a_182e69881890);
         } else {
            if (!Recovered_fe44c87efafa.__m_b_43a86e857082(this.__f_a_182e69881890).isFocusControl()) {
               return;
            }

            Recovered_76e5a2c81f30.__m_a_df33d5f3f3c6(var1, 18, var2);
            var10000 = Recovered_fe44c87efafa.__m_b_43a86e857082(this.__f_a_182e69881890);
         }

         var10000.setText(var3);
      }
   }
}
