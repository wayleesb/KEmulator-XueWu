package emulator.ui.swt;

import emulator.Emulator;
import emulator.Recovered_a85676b0b1eb;
import emulator.Recovered_b756dad47687;
import org.eclipse.swt.events.ControlEvent;
import org.eclipse.swt.events.ControlListener;
import org.eclipse.swt.events.DisposeEvent;
import org.eclipse.swt.events.DisposeListener;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Shell;

public final class Recovered_41d5c5bae1f7 implements ControlListener, DisposeListener {
   private Shell __f_a_8df0051b6e74 = null;
   private Button __f_a_d1465aa3761e = null;
   private Button __f_b_d1465aa3761e = null;
   private Button __f_c_d1465aa3761e = null;
   private Button __f_d_d1465aa3761e = null;
   private Button __f_e_d1465aa3761e = null;
   private Button __f_f_d1465aa3761e = null;
   private Button __f_g_d1465aa3761e = null;
   private Button __f_h_d1465aa3761e = null;
   private Button __f_i_d1465aa3761e = null;
   private Button __f_j_d1465aa3761e = null;
   private Button __f_k_d1465aa3761e = null;
   private Button __f_l_d1465aa3761e = null;
   private Button __f_m_d1465aa3761e = null;
   private Button __f_n_d1465aa3761e = null;
   private Button __f_o_d1465aa3761e = null;
   private Button __f_p_d1465aa3761e = null;
   private Button __f_q_d1465aa3761e = null;
   private Button __f_r_d1465aa3761e = null;
   private Button __f_s_d1465aa3761e = null;
   private Button __f_t_d1465aa3761e = null;
   private Button __f_u_d1465aa3761e = null;
   private Button __f_v_d1465aa3761e = null;
   private Button __f_w_d1465aa3761e = null;
   private Button __f_x_d1465aa3761e = null;
   private boolean __f_a_bbeebd879e1d;
   private Shell __f_b_8df0051b6e74;

   private void __m_b_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 2;
      var1.widthHint = 40;
      var1.heightHint = 20;
      var1.verticalAlignment = 2;
      GridData var2;
      (var2 = new GridData()).widthHint = 20;
      var2.heightHint = 40;
      GridData var3;
      (var3 = new GridData()).horizontalAlignment = 3;
      var3.widthHint = 20;
      var3.heightHint = 40;
      var3.verticalAlignment = 2;
      GridData var4;
      (var4 = new GridData()).horizontalAlignment = 2;
      var4.widthHint = 40;
      var4.heightHint = 40;
      var4.verticalAlignment = 2;
      GridData var5;
      (var5 = new GridData()).horizontalAlignment = 2;
      var5.widthHint = 40;
      var5.heightHint = 20;
      var5.verticalAlignment = 2;
      GridData var6;
      (var6 = new GridData()).horizontalAlignment = 3;
      var6.verticalAlignment = 2;
      GridData var7;
      (var7 = new GridData()).horizontalAlignment = 2;
      var7.widthHint = 50;
      var7.verticalAlignment = 2;
      GridLayout var8;
      (var8 = new GridLayout()).numColumns = 3;
      var8.marginHeight = 15;
      var8.horizontalSpacing = 5;
      var8.marginWidth = 5;
      this.__f_a_8df0051b6e74 = new Shell(224);
      this.__f_a_8df0051b6e74.setText(Recovered_b756dad47687.__m_a_392ac51810ab("KEYPAD_FRAME_TITLE", "Keypad"));
      this.__f_a_8df0051b6e74.setImage(new Image(Display.getCurrent(), this.getClass().getResourceAsStream("/res/icon")));
      this.__f_a_8df0051b6e74.setLayout(var8);
      this.__f_a_8df0051b6e74.setSize(new Point(259, 280));
      this.__f_a_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_a_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("KEYPAD_FRAME_LSK", "Left Soft Key"));
      this.__f_a_d1465aa3761e.addMouseListener(new Recovered_f47e858bae6e(this));
      this.__f_v_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_v_d1465aa3761e.setEnabled(false);
      this.__f_v_d1465aa3761e.setVisible(false);
      this.__f_b_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_b_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("KEYPAD_FRAME_RSK", "Right Soft Key"));
      this.__f_b_d1465aa3761e.setLayoutData(var6);
      this.__f_b_d1465aa3761e.addMouseListener(new Recovered_c9551cab4f85(this));
      this.__f_w_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_w_d1465aa3761e.setEnabled(false);
      this.__f_w_d1465aa3761e.setVisible(false);
      this.__f_d_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388612);
      this.__f_d_d1465aa3761e.setText("Up");
      this.__f_d_d1465aa3761e.setLayoutData(var5);
      this.__f_d_d1465aa3761e.addMouseListener(new Recovered_96e2134218a3(this));
      this.__f_x_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_x_d1465aa3761e.setEnabled(false);
      this.__f_x_d1465aa3761e.setVisible(false);
      this.__f_e_d1465aa3761e = new Button(this.__m_a_d53209c12465(), 8404996);
      this.__f_e_d1465aa3761e.setText("Left");
      this.__f_e_d1465aa3761e.setLayoutData(var3);
      this.__f_e_d1465aa3761e.addMouseListener(new Recovered_3b347d1c64b9(this));
      this.__f_c_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_c_d1465aa3761e.setText("Pad");
      this.__f_c_d1465aa3761e.setLayoutData(var4);
      this.__f_c_d1465aa3761e.setFocus();
      this.__f_c_d1465aa3761e.addMouseListener(new Recovered_39edc261ae72(this));
      this.__f_f_d1465aa3761e = new Button(this.__m_a_d53209c12465(), 8519684);
      this.__f_f_d1465aa3761e.setText("Right");
      this.__f_f_d1465aa3761e.setLayoutData(var2);
      this.__f_f_d1465aa3761e.addMouseListener(new Recovered_7ae07e33de12(this));
      this.__f_u_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_u_d1465aa3761e.setEnabled(false);
      this.__f_u_d1465aa3761e.setVisible(false);
      this.__f_g_d1465aa3761e = new Button(this.__m_a_d53209c12465(), 8389636);
      this.__f_g_d1465aa3761e.setText("Down");
      this.__f_g_d1465aa3761e.setLayoutData(var1);
      this.__f_g_d1465aa3761e.addMouseListener(new Recovered_e57bfa7d48c8(this));
      this.__f_t_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_t_d1465aa3761e.setEnabled(false);
      this.__f_t_d1465aa3761e.setVisible(false);
      this.__f_h_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_h_d1465aa3761e.setText("1");
      this.__f_h_d1465aa3761e.setLayoutData(var7);
      this.__f_h_d1465aa3761e.addMouseListener(new Recovered_548a7bd80e08(this));
      this.__f_i_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_i_d1465aa3761e.setText("2 abc");
      this.__f_i_d1465aa3761e.setLayoutData(var7);
      this.__f_i_d1465aa3761e.addMouseListener(new Recovered_837d93e3b5f6(this));
      this.__f_j_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_j_d1465aa3761e.setText("3 def");
      this.__f_j_d1465aa3761e.setLayoutData(var7);
      this.__f_j_d1465aa3761e.addMouseListener(new Recovered_1b0c56892e83(this));
      this.__f_k_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_k_d1465aa3761e.setText("4 ghi");
      this.__f_k_d1465aa3761e.setLayoutData(var7);
      this.__f_k_d1465aa3761e.addMouseListener(new Recovered_e52c087276d4(this));
      this.__f_l_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_l_d1465aa3761e.setText("5 jkl");
      this.__f_l_d1465aa3761e.setLayoutData(var7);
      this.__f_l_d1465aa3761e.addMouseListener(new Recovered_ea27e2d4c55f(this));
      this.__f_m_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_m_d1465aa3761e.setText("6 mno");
      this.__f_m_d1465aa3761e.setLayoutData(var7);
      this.__f_m_d1465aa3761e.addMouseListener(new Recovered_d7dc589bf987(this));
      this.__f_n_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_n_d1465aa3761e.setText("7 pqrs");
      this.__f_n_d1465aa3761e.setLayoutData(var7);
      this.__f_n_d1465aa3761e.addMouseListener(new Recovered_330dbe9b9428(this));
      this.__f_o_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_o_d1465aa3761e.setText("8 tuv");
      this.__f_o_d1465aa3761e.setLayoutData(var7);
      this.__f_o_d1465aa3761e.addMouseListener(new Recovered_6fb4cf2e82cc(this));
      this.__f_p_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_p_d1465aa3761e.setText("9 wxyz");
      this.__f_p_d1465aa3761e.setLayoutData(var7);
      this.__f_p_d1465aa3761e.addMouseListener(new Recovered_de5b35be8373(this));
      this.__f_q_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_q_d1465aa3761e.setText("* .");
      this.__f_q_d1465aa3761e.setLayoutData(var7);
      this.__f_q_d1465aa3761e.addMouseListener(new Recovered_6270690a61bb(this));
      this.__f_r_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_r_d1465aa3761e.setText("0");
      this.__f_r_d1465aa3761e.setLayoutData(var7);
      this.__f_r_d1465aa3761e.addMouseListener(new Recovered_bcda54222137(this));
      this.__f_s_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_s_d1465aa3761e.setText("# -+");
      this.__f_s_d1465aa3761e.setLayoutData(var7);
      this.__f_s_d1465aa3761e.addMouseListener(new Recovered_ae754d1485e2(this));
   }

   private static void __m_a_d00df7729def(int var0) {
      ((Recovered_a484ab02a16b)Emulator.getEmulator())
         .__m_a_23e856c047b1()
         .__m_a_d00df7729def(Integer.parseInt(Recovered_a85676b0b1eb.__f_a_0447afade992[var0]));
   }

   private static void __m_b_d00df7729def(int var0) {
      ((Recovered_a484ab02a16b)Emulator.getEmulator())
         .__m_a_23e856c047b1()
         .__m_b_d00df7729def(Integer.parseInt(Recovered_a85676b0b1eb.__f_a_0447afade992[var0]));
   }

   public final Shell __m_a_d53209c12465() {
      return this.__f_a_8df0051b6e74;
   }

   public final boolean __m_a_aae029aa0a82() {
      return this.__f_a_bbeebd879e1d;
   }

   public final void __m_a_819a5dfc021f(Shell var1) {
      this.__m_b_da8c82d5d403();
      this.__f_a_8df0051b6e74.pack();
      Display var2 = Display.getCurrent();
      this.__f_b_8df0051b6e74 = var1;
      this.__f_a_8df0051b6e74.setLocation(var1.getLocation().__f_x_a83dd0ccbffe + var1.getSize().__f_x_a83dd0ccbffe, var1.getLocation().__f_y_a83dd0ccbffe);
      this.__f_a_bbeebd879e1d = true;
      this.__f_a_8df0051b6e74.open();
      this.__f_a_8df0051b6e74.addControlListener(this);
      this.__f_a_8df0051b6e74.addDisposeListener(this);

      while(!this.__f_a_8df0051b6e74.isDisposed()) {
         if (!var2.readAndDispatch()) {
            var2.sleep();
         }
      }

      this.__f_a_bbeebd879e1d = false;
   }

   public final void __m_a_da8c82d5d403() {
      if (this.__f_a_8df0051b6e74 != null && !this.__f_a_8df0051b6e74.isDisposed()) {
         this.__f_a_8df0051b6e74.dispose();
      }

      this.__f_a_bbeebd879e1d = false;
   }

   public final void controlMoved(ControlEvent var1) {
      if (Math.abs(
               this.__f_b_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe
                  + this.__f_b_8df0051b6e74.getSize().__f_x_a83dd0ccbffe
                  - this.__f_a_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe
            )
            < 10
         && Math.abs(this.__f_b_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe - this.__f_a_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe) < 20) {
         this.__f_a_8df0051b6e74
            .setLocation(
               this.__f_b_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe + this.__f_b_8df0051b6e74.getSize().__f_x_a83dd0ccbffe,
               this.__f_b_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe
            );
      }
   }

   public final void controlResized(ControlEvent var1) {
   }

   public final void widgetDisposed(DisposeEvent var1) {
      this.__m_a_da8c82d5d403();
   }

   static void __m_a_97e62864bebe(Recovered_41d5c5bae1f7 var0, int var1) {
      __m_b_d00df7729def(var1);
   }

   static void __m_b_97e62864bebe(Recovered_41d5c5bae1f7 var0, int var1) {
      __m_a_d00df7729def(var1);
   }
}
