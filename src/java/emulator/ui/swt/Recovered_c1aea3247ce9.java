package emulator.ui.swt;

import emulator.Emulator;
import emulator.Recovered_79621c8c6aea;
import emulator.Recovered_a85676b0b1eb;
import emulator.Recovered_b68981c32a9a;
import emulator.Recovered_b756dad47687;
import emulator.debug.Profiler;
import emulator.graphics2D.IImage;
import emulator.graphics2D.awt.Recovered_fc2c0d43b9dc;
import emulator.graphics2D.swt.Recovered_bf4e13180538;
import emulator.media.AVIWriter;
import emulator.ui.ICaret;
import emulator.ui.IScreen;
import java.io.File;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import org.eclipse.swt.SWT;
import org.eclipse.swt.custom.CLabel;
import org.eclipse.swt.dnd.DropTarget;
import org.eclipse.swt.dnd.FileTransfer;
import org.eclipse.swt.dnd.Transfer;
import org.eclipse.swt.events.ControlEvent;
import org.eclipse.swt.events.ControlListener;
import org.eclipse.swt.events.DisposeEvent;
import org.eclipse.swt.events.DisposeListener;
import org.eclipse.swt.events.KeyEvent;
import org.eclipse.swt.events.KeyListener;
import org.eclipse.swt.events.MouseEvent;
import org.eclipse.swt.events.MouseListener;
import org.eclipse.swt.events.MouseMoveListener;
import org.eclipse.swt.events.PaintEvent;
import org.eclipse.swt.events.PaintListener;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.events.SelectionListener;
import org.eclipse.swt.graphics.Cursor;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Recovered_46c488d7f585;
import org.eclipse.swt.graphics.Transform;
import org.eclipse.swt.internal.win32.Recovered_4f9d5b1bcee1;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Canvas;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.FileDialog;
import org.eclipse.swt.widgets.Menu;
import org.eclipse.swt.widgets.MenuItem;
import org.eclipse.swt.widgets.MessageBox;
import org.eclipse.swt.widgets.Shell;

public final class Recovered_c1aea3247ce9
   implements IScreen,
   Runnable,
   PaintListener,
   DisposeListener,
   ControlListener,
   KeyListener,
   MouseListener,
   MouseMoveListener,
   SelectionListener {
   private static Display __f_a_7d787484605e;
   private Shell __f_a_8df0051b6e74 = null;
   private Canvas __f_a_b6c0a81146ab = null;
   private CLabel __f_a_3dc966a7ee27 = null;
   private CLabel __f_b_3dc966a7ee27 = null;
   private CLabel __f_c_3dc966a7ee27 = null;
   private Menu __f_a_2fc499865879 = null;
   private Menu __f_b_2fc499865879 = null;
   private Menu __f_c_2fc499865879 = null;
   private Menu __f_d_2fc499865879 = null;
   private Menu __f_e_2fc499865879 = null;
   private Menu __f_f_2fc499865879 = null;
   private Menu __f_g_2fc499865879 = null;
   private Menu __f_h_2fc499865879;
   public static int __f_a_a83dd0ccbffe;
   public static int __f_b_a83dd0ccbffe;
   private Transform __f_a_d40d936d42e8;
   private Transform __f_b_d40d936d42e8;
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private int __f_e_a83dd0ccbffe;
   private float __f_a_f67ab10ad4e4;
   private int __f_f_a83dd0ccbffe;
   private int __f_g_a83dd0ccbffe;
   private Image __f_a_4fa13d5e3f62;
   private Recovered_bf4e13180538 __f_a_2fa884e3035f;
   private Recovered_bf4e13180538 __f_b_2fa884e3035f;
   private Recovered_bf4e13180538 __f_c_2fa884e3035f;
   private Recovered_bf4e13180538 __f_d_2fa884e3035f;
   private Recovered_fc2c0d43b9dc __f_a_930410b19595;
   private Recovered_fc2c0d43b9dc __f_b_930410b19595;
   private Recovered_fc2c0d43b9dc __f_c_930410b19595;
   private Recovered_fc2c0d43b9dc __f_d_930410b19595;
   private static long __f_a_6da43b944e49;
   private String __f_a_388008bbb2ba;
   private String __f_b_388008bbb2ba;
   MenuItem __f_a_19d3f5156a98;
   MenuItem __f_b_19d3f5156a98;
   MenuItem __f_c_19d3f5156a98;
   MenuItem __f_d_19d3f5156a98;
   MenuItem __f_e_19d3f5156a98;
   MenuItem __f_f_19d3f5156a98;
   MenuItem __f_g_19d3f5156a98;
   MenuItem __f_h_19d3f5156a98;
   MenuItem __f_i_19d3f5156a98;
   MenuItem __f_j_19d3f5156a98;
   MenuItem __f_k_19d3f5156a98;
   MenuItem __f_l_19d3f5156a98;
   MenuItem __f_m_19d3f5156a98;
   MenuItem __f_n_19d3f5156a98;
   MenuItem __f_o_19d3f5156a98;
   MenuItem __f_p_19d3f5156a98;
   MenuItem __f_q_19d3f5156a98;
   MenuItem __f_r_19d3f5156a98;
   MenuItem __f_s_19d3f5156a98;
   MenuItem __f_t_19d3f5156a98;
   MenuItem __f_u_19d3f5156a98;
   MenuItem __f_v_19d3f5156a98;
   MenuItem __f_w_19d3f5156a98;
   MenuItem __f_x_19d3f5156a98;
   MenuItem __f_y_19d3f5156a98;
   MenuItem __f_z_19d3f5156a98;
   MenuItem __f_A_19d3f5156a98;
   MenuItem __f_B_19d3f5156a98;
   MenuItem __f_C_19d3f5156a98;
   MenuItem __f_D_19d3f5156a98;
   MenuItem __f_E_19d3f5156a98;
   MenuItem __f_F_19d3f5156a98;
   MenuItem __f_G_19d3f5156a98;
   MenuItem __f_H_19d3f5156a98;
   MenuItem __f_I_19d3f5156a98;
   MenuItem __f_J_19d3f5156a98;
   MenuItem __f_K_19d3f5156a98;
   MenuItem __f_L_19d3f5156a98;
   MenuItem __f_M_19d3f5156a98;
   MenuItem __f_N_19d3f5156a98;
   MenuItem __f_O_19d3f5156a98;
   MenuItem __f_P_19d3f5156a98;
   MenuItem __f_Q_19d3f5156a98;
   MenuItem __f_R_19d3f5156a98;
   MenuItem __f_S_19d3f5156a98;
   MenuItem __f_T_19d3f5156a98;
   MenuItem __f_U_19d3f5156a98;
   MenuItem __f_V_19d3f5156a98;
   private static AVIWriter __f_a_2be2d9957737;
   private static int __f_h_a83dd0ccbffe = 1;
   private static String __f_c_388008bbb2ba = new SimpleDateFormat("yyyy.MM.dd_HH.mm.ss", Locale.ENGLISH).format(Calendar.getInstance().getTime()) + "_";
   private static long __f_b_6da43b944e49 = 0L;
   private static long __f_c_6da43b944e49 = 0L;
   private static long __f_d_6da43b944e49 = 0L;
   private static boolean __f_a_bbeebd879e1d = true;
   private static boolean __f_b_bbeebd879e1d = true;
   private int __f_i_a83dd0ccbffe;
   private final String[] __f_a_0447afade992 = new String[]{
      Recovered_b756dad47687.__m_a_392ac51810ab("MAIN_INFO_BAR_UNLOADED", "UNLOADED"),
      Recovered_b756dad47687.__m_a_392ac51810ab("MAIN_INFO_BAR_RUNNING", "RUNNING"),
      Recovered_b756dad47687.__m_a_392ac51810ab("MAIN_INFO_BAR_PAUSED", "PAUSED")
   };
   private boolean __f_c_bbeebd879e1d;
   private String __f_d_388008bbb2ba;
   private Recovered_968bdf72847d __f_a_e52602bd2a02;
   private int __f_j_a83dd0ccbffe;
   private boolean[] __f_a_e14809761c78;
   private int __f_k_a83dd0ccbffe;
   private int __f_l_a83dd0ccbffe;
   private int __f_m_a83dd0ccbffe;
   private int __f_n_a83dd0ccbffe;
   private boolean __f_d_bbeebd879e1d;
   private Recovered_a9927e6ba546 __f_a_dc9c66832b28;
   private long __f_e_6da43b944e49;
   private long __f_f_6da43b944e49;

   public Recovered_c1aea3247ce9(int var1, int var2) {
      __f_a_7d787484605e = Recovered_a484ab02a16b.__m_a_25214301954c();
      this.__m_i_da8c82d5d403();
      if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
         this.__f_a_2fa884e3035f = new Recovered_bf4e13180538(var1, var2, false, 9934483);
         this.__f_b_2fa884e3035f = new Recovered_bf4e13180538(var1, var2, false, 9934483);
         this.__f_c_2fa884e3035f = new Recovered_bf4e13180538(var1, var2, false, 9934483);
         this.__f_d_2fa884e3035f = new Recovered_bf4e13180538(var1, var2, true, 9934483);
      } else if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1) {
         this.__f_a_930410b19595 = new Recovered_fc2c0d43b9dc(var1, var2, false, 9934483);
         this.__f_b_930410b19595 = new Recovered_fc2c0d43b9dc(var1, var2, false, 9934483);
         this.__f_c_930410b19595 = new Recovered_fc2c0d43b9dc(var1, var2, false, 9934483);
         this.__f_d_930410b19595 = new Recovered_fc2c0d43b9dc(var1, var2, true, -16777216);
      }

      this.__m_k_da8c82d5d403();
   }

   public final void __m_a_dbfd59a4e611(InputStream var1) {
      if (var1 != null) {
         try {
            this.__f_a_8df0051b6e74.setImage(new Image(null, var1));
         } catch (Exception var3) {
         }
      }
   }

   public final void __m_a_a7421bf54c64(String var1) {
      __m_a_f0a4aeb8bdff(this.__f_a_8df0051b6e74.handle, true);
      MessageBox var2;
      (var2 = new MessageBox(this.__f_a_8df0051b6e74)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("MESSAGE_BOX_TITLE", "KEmulator Alert"));
      var2.setMessage(var1);
      var2.open();
   }

   private void __m_c_da8c82d5d403() {
      __f_a_a83dd0ccbffe = this.__f_a_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe;
      __f_b_a83dd0ccbffe = this.__f_a_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe;
   }

   public final void __m_a_f633c984d8bb(boolean var1) {
      try {
         this.__m_a_24a796ab4c1a((float)Recovered_b68981c32a9a.__f_c_a83dd0ccbffe / 100.0F);
      } catch (Exception var3) {
         var3.printStackTrace();
         this.__m_a_a7421bf54c64(
            Recovered_b756dad47687.__m_a_392ac51810ab("LOAD_GDIPLUS_ERROR", "Can't load \" gdiplus.dll \" !!! Plz download & copy to %system32% path.")
         );
         return;
      }

      this.__f_i_a83dd0ccbffe = var1 ? 1 : 0;
      this.__m_k_da8c82d5d403();
      if (__f_a_a83dd0ccbffe < 0) {
         __f_a_a83dd0ccbffe = __f_a_7d787484605e.getClientArea().width - this.__f_a_8df0051b6e74.getSize().__f_x_a83dd0ccbffe >> 1;
      }

      if (__f_b_a83dd0ccbffe < 0) {
         __f_b_a83dd0ccbffe = __f_a_7d787484605e.getClientArea().height - this.__f_a_8df0051b6e74.getSize().__f_y_a83dd0ccbffe >> 1;
      }

      this.__f_a_8df0051b6e74.setLocation(__f_a_a83dd0ccbffe, __f_b_a83dd0ccbffe);
      this.__f_a_8df0051b6e74.open();
      this.__f_a_8df0051b6e74.addDisposeListener(this);
      this.__f_a_8df0051b6e74.addControlListener(this);

      while(!this.__f_a_8df0051b6e74.isDisposed()) {
         if (!__f_a_7d787484605e.readAndDispatch()) {
            __f_a_7d787484605e.sleep();
         }
      }

      this.__f_i_a83dd0ccbffe = 0;
   }

   private void __m_c_f633c984d8bb(boolean var1) {
      if (this.__f_a_d40d936d42e8 == null) {
         this.__f_a_d40d936d42e8 = new Transform(null);
      }

      if (this.__f_b_d40d936d42e8 == null) {
         this.__f_b_d40d936d42e8 = new Transform(null);
      }

      if (!var1) {
         ++this.__f_c_a83dd0ccbffe;
         this.__f_c_a83dd0ccbffe %= 4;
      }

      this.__f_a_d40d936d42e8.setElements(1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F);
      this.__f_b_d40d936d42e8.setElements(1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F);
      int var2 = this.getWidth();
      int var3 = this.getHeight();
      switch(this.__f_c_a83dd0ccbffe) {
         case 0:
            this.__f_d_a83dd0ccbffe = var2;
            this.__f_e_a83dd0ccbffe = var3;
            break;
         case 1:
            this.__f_a_d40d936d42e8.translate((float)var3 * this.__f_a_f67ab10ad4e4, 0.0F);
            this.__f_a_d40d936d42e8.rotate(90.0F);
            this.__f_d_a83dd0ccbffe = var3;
            this.__f_e_a83dd0ccbffe = var2;
            this.__f_b_d40d936d42e8.translate((float)var3 * this.__f_a_f67ab10ad4e4, 0.0F);
            this.__f_b_d40d936d42e8.rotate(90.0F);
            break;
         case 2:
            this.__f_a_d40d936d42e8.translate((float)var2 * this.__f_a_f67ab10ad4e4, (float)var3 * this.__f_a_f67ab10ad4e4);
            this.__f_a_d40d936d42e8.rotate(180.0F);
            this.__f_d_a83dd0ccbffe = var2;
            this.__f_e_a83dd0ccbffe = var3;
            this.__f_b_d40d936d42e8.translate((float)var2 * this.__f_a_f67ab10ad4e4, (float)var3 * this.__f_a_f67ab10ad4e4);
            this.__f_b_d40d936d42e8.rotate(180.0F);
            break;
         case 3:
            this.__f_a_d40d936d42e8.translate(0.0F, (float)var2 * this.__f_a_f67ab10ad4e4);
            this.__f_a_d40d936d42e8.rotate(270.0F);
            this.__f_d_a83dd0ccbffe = var3;
            this.__f_e_a83dd0ccbffe = var2;
            this.__f_b_d40d936d42e8.translate(0.0F, (float)var2 * this.__f_a_f67ab10ad4e4);
            this.__f_b_d40d936d42e8.rotate(270.0F);
      }

      try {
         this.__f_b_d40d936d42e8.invert();
      } catch (Exception var5) {
      }

      this.__f_a_e52602bd2a02.__m_a_2be79a64576c(this.__f_a_d40d936d42e8, this.__f_c_a83dd0ccbffe);
      if (!var1) {
         this.__m_d_da8c82d5d403();
      }
   }

   private void __m_a_24a796ab4c1a(float var1) {
      this.__f_a_f67ab10ad4e4 = var1;
      this.__f_f_a83dd0ccbffe = (int)((float)this.getWidth() * this.__f_a_f67ab10ad4e4);
      this.__f_g_a83dd0ccbffe = (int)((float)this.getHeight() * this.__f_a_f67ab10ad4e4);
      Recovered_b68981c32a9a.__f_c_a83dd0ccbffe = (int)(this.__f_a_f67ab10ad4e4 * 100.0F);
      this.__m_c_f633c984d8bb(true);
      this.__f_a_e52602bd2a02.__m_a_24a796ab4c1a(this.__f_a_f67ab10ad4e4);
      this.__m_d_da8c82d5d403();
      this.__m_h_da8c82d5d403();
   }

   private void __m_d_da8c82d5d403() {
      int var1 = this.__f_a_8df0051b6e74.getSize().__f_x_a83dd0ccbffe - this.__f_a_b6c0a81146ab.getSize().__f_x_a83dd0ccbffe;
      int var2 = this.__f_a_8df0051b6e74.getSize().__f_y_a83dd0ccbffe - this.__f_a_b6c0a81146ab.getSize().__f_y_a83dd0ccbffe;
      this.__f_a_b6c0a81146ab
         .setSize(
            (int)((float)this.__f_d_a83dd0ccbffe * this.__f_a_f67ab10ad4e4) + this.__f_a_b6c0a81146ab.getBorderWidth() * 2,
            (int)((float)this.__f_e_a83dd0ccbffe * this.__f_a_f67ab10ad4e4) + this.__f_a_b6c0a81146ab.getBorderWidth() * 2
         );
      this.__f_a_8df0051b6e74
         .setSize(this.__f_a_b6c0a81146ab.getSize().__f_x_a83dd0ccbffe + var1, this.__f_a_b6c0a81146ab.getSize().__f_y_a83dd0ccbffe + var2);
      this.__f_a_b6c0a81146ab.redraw();
   }

   private void __m_e_da8c82d5d403() {
      if ((double)this.__f_a_f67ab10ad4e4 < 5.0) {
         this.__m_a_24a796ab4c1a(this.__f_a_f67ab10ad4e4 + 0.5F);
      }
   }

   private void __m_f_da8c82d5d403() {
      if (this.__f_a_f67ab10ad4e4 > 1.0F) {
         this.__m_a_24a796ab4c1a(this.__f_a_f67ab10ad4e4 - 0.5F);
      }
   }

   private void __m_g_da8c82d5d403() {
      if (this.__f_a_4fa13d5e3f62 != null && !this.__f_a_4fa13d5e3f62.isDisposed()) {
         this.__f_a_4fa13d5e3f62.dispose();
      }

      this.__f_a_4fa13d5e3f62 = new Image(null, this.getWidth(), this.getHeight());
      Recovered_46c488d7f585 var1 = new Recovered_46c488d7f585(this.__f_a_4fa13d5e3f62);
      if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
         this.__f_b_2fa884e3035f.__m_a_b26d92951386(var1, 0, 0, this.getWidth(), this.getHeight(), 0, 0, this.getWidth(), this.getHeight());
      } else if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1) {
         this.__f_b_930410b19595.__m_a_b26d92951386(var1, 0, 0, this.getWidth(), this.getHeight(), 0, 0, this.getWidth(), this.getHeight());
      }

      if (this.__f_i_a83dd0ccbffe == 2) {
         var1.setAlpha(100);
         var1.setBackground(__f_a_7d787484605e.getSystemColor(15));
         var1.fillRectangle(0, 0, this.getWidth(), this.getHeight());
      }

      var1.dispose();
   }

   public final IImage getScreenImage() {
      if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
         return this.__f_b_2fa884e3035f;
      } else {
         return Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1 ? this.__f_b_930410b19595 : null;
      }
   }

   public final IImage getBackBufferImage() {
      if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
         return this.__f_c_2fa884e3035f;
      } else {
         return Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1 ? this.__f_c_930410b19595 : null;
      }
   }

   public final IImage getXRayScreenImage() {
      if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
         return this.__f_d_2fa884e3035f;
      } else {
         return Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1 ? this.__f_d_930410b19595 : null;
      }
   }

   public final void repaint() {
      if (Emulator.getCurrentDisplay().getCurrent() != null && this.__f_i_a83dd0ccbffe != 0) {
         String var1;
         if (Recovered_b68981c32a9a.__f_q_bbeebd879e1d) {
            for(Recovered_79621c8c6aea var10000 = Emulator.getRobot();
               (var1 = var10000.__m_a_5f9dc630722a(__f_a_6da43b944e49)) != null && var1.length() > 1;
               var10000 = Emulator.getRobot()
            ) {
               char var2 = var1.charAt(0);
               var1 = var1.substring(1);
               if (var2 == '0') {
                  __m_c_d00df7729def(Integer.parseInt(var1));
               } else if (var2 == '1') {
                  __m_d_d00df7729def(Integer.parseInt(var1));
               }
            }
         } else if (Recovered_b68981c32a9a.__f_e_bbeebd879e1d && !Recovered_a85676b0b1eb.__f_a_9cee2271f508.empty()) {
            var1 = (String)Recovered_a85676b0b1eb.__f_a_9cee2271f508.pop();
            if (Recovered_b68981c32a9a.__f_r_bbeebd879e1d && !Recovered_b68981c32a9a.__f_q_bbeebd879e1d) {
               Emulator.getRobot().__m_a_a7421bf54c64(__f_a_6da43b944e49 + ":" + var1);
            }

            char var6 = var1.charAt(0);
            var1 = var1.substring(1);
            if (var6 == '0') {
               __m_c_d00df7729def(Integer.parseInt(var1));
            } else if (var6 == '1') {
               __m_d_d00df7729def(Integer.parseInt(var1));
            }
         }

         Recovered_a484ab02a16b.__m_a_f98697054d83(this);
         ++__f_a_6da43b944e49;
         Emulator.getEmulator().syncValues();
         Profiler.reset();
      }
   }

   public final int getWidth() {
      return this.getScreenImage().getWidth();
   }

   public final int getHeight() {
      return this.getScreenImage().getHeight();
   }

   public final void setCommandLeft(String var1) {
      this.__f_a_388008bbb2ba = var1;
      Recovered_a484ab02a16b.__m_a_f98697054d83(new Recovered_4ebc01c96816(this));
   }

   public final void setCommandRight(String var1) {
      this.__f_b_388008bbb2ba = var1;
      Recovered_a484ab02a16b.__m_a_f98697054d83(new Recovered_2147942557e9(this));
   }

   private void __m_h_da8c82d5d403() {
      long var1 = 0L;
      long var5;
      long var3 = (var5 = ((__f_a_bbeebd879e1d ? __f_d_6da43b944e49 : System.currentTimeMillis()) - __f_c_6da43b944e49) / 1000L) / 60L;
      var5 %= 60L;
      String var7 = var3 < 10L ? 0 + String.valueOf(var3) : String.valueOf(var3);
      var7 = var7 + ":" + (var5 < 10L ? 0 + String.valueOf(var5) : String.valueOf(var5));
      String var8 = this.__f_a_f67ab10ad4e4 == 1.0F ? " " : "  ";
      StringBuffer var9;
      (var9 = new StringBuffer()).append((int)(this.__f_a_f67ab10ad4e4 * 100.0F));
      var9.append("%");
      var9.append(var8);
      if (this.__f_i_a83dd0ccbffe != 0 && Emulator.getNetMonitor().__m_b_aae029aa0a82()) {
         var9.append(Recovered_b756dad47687.__m_a_392ac51810ab("MAIN_INFO_BAR_NET", "NET"));
         var9.append("(");
         var9.append(Emulator.getNetMonitor().__m_a_8abf5c68719e());
         var9.append(")");
      } else {
         var9.append(this.__f_a_0447afade992[this.__f_i_a83dd0ccbffe]);
      }

      var9.append(var8);
      var9.append(var7);
      var9.append(var8);
      var9.append("x");
      var9.append(Recovered_b68981c32a9a.__f_f_a83dd0ccbffe);
      this.__f_c_3dc966a7ee27.setText(var9.toString());
   }

   private void __m_i_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.grabExcessHorizontalSpace = true;
      var1.grabExcessVerticalSpace = false;
      var1.verticalAlignment = 2;
      GridData var2;
      (var2 = new GridData()).horizontalAlignment = 3;
      var2.verticalSpan = 1;
      var2.grabExcessHorizontalSpace = false;
      var2.verticalAlignment = 2;
      GridData var3;
      (var3 = new GridData()).horizontalAlignment = 1;
      var3.verticalSpan = 1;
      var3.grabExcessHorizontalSpace = false;
      var3.verticalAlignment = 2;
      GridLayout var4;
      (var4 = new GridLayout()).numColumns = 3;
      var4.horizontalSpacing = 5;
      var4.marginWidth = 0;
      var4.marginHeight = 0;
      var4.verticalSpacing = 0;
      var4.makeColumnsEqualWidth = false;
      this.__f_a_8df0051b6e74 = new Shell(224);
      this.__f_a_8df0051b6e74.setText(Emulator.getVersionString());
      this.__f_a_8df0051b6e74.setLayout(var4);
      this.__m_l_da8c82d5d403();
      this.__f_a_3dc966a7ee27 = new CLabel(this.__f_a_8df0051b6e74, 0);
      this.__f_a_3dc966a7ee27.setText("\t");
      this.__f_a_3dc966a7ee27.setLayoutData(var3);
      this.__f_a_3dc966a7ee27.addMouseListener(new Recovered_1c70bf9a0e16(this));
      this.__f_c_3dc966a7ee27 = new CLabel(this.__f_a_8df0051b6e74, 16777216);
      this.__f_c_3dc966a7ee27.setText("");
      this.__f_c_3dc966a7ee27.setLayoutData(var1);
      this.__f_b_3dc966a7ee27 = new CLabel(this.__f_a_8df0051b6e74, 131072);
      this.__f_b_3dc966a7ee27.setText("\t");
      this.__f_b_3dc966a7ee27.setLayoutData(var2);
      this.__f_b_3dc966a7ee27.addMouseListener(new Recovered_4ecb0a09554b(this));
      this.__m_j_da8c82d5d403();
      this.__f_a_8df0051b6e74.setImage(new Image(Display.getCurrent(), this.getClass().getResourceAsStream("/res/icon")));
      this.__f_a_8df0051b6e74.addShellListener(new Recovered_1ad6de0d2719(this));
   }

   private void __m_j_da8c82d5d403() {
      this.__f_a_2fc499865879 = new Menu(this.__f_a_8df0051b6e74, 2);
      MenuItem var1;
      (var1 = new MenuItem(this.__f_a_2fc499865879, 64)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_MIDLET", "Midlet"));
      MenuItem var2;
      (var2 = new MenuItem(this.__f_a_2fc499865879, 64)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL", "Tool"));
      MenuItem var3;
      (var3 = new MenuItem(this.__f_a_2fc499865879, 64)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW", "View"));
      this.__f_d_2fc499865879 = new Menu(var3);
      this.__f_K_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 32);
      this.__f_K_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_INFO", "Infos") + "\tI");
      this.__f_K_19d3f5156a98.addSelectionListener(this);
      this.__f_J_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 32);
      this.__f_J_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_XRAY", "X-Ray View") + "\tX");
      this.__f_J_19d3f5156a98.addSelectionListener(this);
      this.__f_L_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 32);
      this.__f_L_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_TOP", "Always On Top") + "\tO");
      this.__f_L_19d3f5156a98.addSelectionListener(this);
      this.__f_L_19d3f5156a98.setSelection(Recovered_b68981c32a9a.__f_d_bbeebd879e1d);
      this.__f_M_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 8);
      this.__f_M_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_ROTATE", "Rotate 90°") + "\tY");
      this.__f_M_19d3f5156a98.addSelectionListener(this);
      this.__f_N_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 8);
      this.__f_N_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_FORCE_PAINT", "Force Paint") + "\tF");
      this.__f_N_19d3f5156a98.addSelectionListener(this);
      __m_a_f0a4aeb8bdff(this.__f_a_8df0051b6e74.handle, Recovered_b68981c32a9a.__f_d_bbeebd879e1d);
      new MenuItem(this.__f_d_2fc499865879, 2);
      this.__f_O_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 8);
      this.__f_O_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_KEYPAD", "Keypad"));
      this.__f_O_19d3f5156a98.addSelectionListener(this);
      this.__f_Q_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 8);
      this.__f_Q_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_WATCHES", "Watches"));
      this.__f_Q_19d3f5156a98.addSelectionListener(this);
      this.__f_R_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 8);
      this.__f_R_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_PROFILER", "Profiler"));
      this.__f_R_19d3f5156a98.addSelectionListener(this);
      this.__f_S_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 8);
      this.__f_S_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_METHODS", "Methods"));
      this.__f_S_19d3f5156a98.addSelectionListener(this);
      this.__f_T_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 8);
      this.__f_T_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_MEMORY", "Memory View"));
      this.__f_T_19d3f5156a98.addSelectionListener(this);
      this.__f_U_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 8);
      this.__f_U_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_M3GVIEW", "M3G View"));
      this.__f_U_19d3f5156a98.addSelectionListener(this);
      this.__f_V_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 8);
      this.__f_V_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_SMS", "SMS Console"));
      this.__f_V_19d3f5156a98.addSelectionListener(this);
      this.__f_P_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 8);
      this.__f_P_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_LOG", "Log"));
      this.__f_P_19d3f5156a98.addSelectionListener(this);
      new MenuItem(this.__f_d_2fc499865879, 2);
      this.__f_I_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 8);
      this.__f_I_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_OPTIONS", "Options..."));
      this.__f_I_19d3f5156a98.addSelectionListener(this);
      this.__f_H_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 8);
      this.__f_H_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_VIEW_HELP", "Help"));
      this.__f_H_19d3f5156a98.addSelectionListener(this);
      var3.setMenu(this.__f_d_2fc499865879);
      this.__f_c_2fc499865879 = new Menu(var2);
      this.__f_n_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_n_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_ZOOMIN", "Zoom In") + "\tPad +");
      this.__f_n_19d3f5156a98.addSelectionListener(this);
      this.__f_o_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_o_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_ZOOMOUT", "Zoom Out") + "\tPad -");
      this.__f_o_19d3f5156a98.addSelectionListener(this);
      MenuItem var4;
      (var4 = new MenuItem(this.__f_c_2fc499865879, 64)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_INTERPOSE", "Interpolation"));
      this.__f_h_2fc499865879 = new Menu(this.__f_a_8df0051b6e74, 4194308);
      this.__f_p_19d3f5156a98 = new MenuItem(this.__f_h_2fc499865879, 16);
      this.__f_p_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_INTER_NEAREST", "NearestNeighbor"));
      this.__f_p_19d3f5156a98.setSelection(true);
      this.__f_p_19d3f5156a98.addSelectionListener(new Recovered_829bc2cb1555(this));
      this.__f_q_19d3f5156a98 = new MenuItem(this.__f_h_2fc499865879, 16);
      this.__f_q_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_INTER_LOW", "LowQuality"));
      this.__f_q_19d3f5156a98.addSelectionListener(new Recovered_d2bcb48afb54(this));
      this.__f_r_19d3f5156a98 = new MenuItem(this.__f_h_2fc499865879, 16);
      this.__f_r_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_INTER_HIGH", "HighQuality"));
      this.__f_r_19d3f5156a98.addSelectionListener(new Recovered_ed89c3acbd13(this));
      var4.setMenu(this.__f_h_2fc499865879);
      new MenuItem(this.__f_c_2fc499865879, 2);
      this.__f_s_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_s_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_SPPEDUP", "Speed Up") + "\t>");
      this.__f_s_19d3f5156a98.addSelectionListener(this);
      this.__f_t_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_t_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_SPPEDDONW", "Slow Down") + "\t<");
      this.__f_t_19d3f5156a98.addSelectionListener(this);
      new MenuItem(this.__f_c_2fc499865879, 2);
      this.__f_u_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_u_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_TICKSTART", "Start/Pause Tick") + "\tK");
      this.__f_u_19d3f5156a98.addSelectionListener(this);
      this.__f_v_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_v_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_TICKRESET", "Reset Tick") + "\tL");
      this.__f_v_19d3f5156a98.addSelectionListener(this);
      new MenuItem(this.__f_c_2fc499865879, 2);
      this.__f_w_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 32);
      this.__f_w_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_RECORD_KEY", "Record Keys"));
      this.__f_w_19d3f5156a98.addSelectionListener(this);
      this.__f_w_19d3f5156a98.setSelection(Recovered_b68981c32a9a.__f_r_bbeebd879e1d);
      this.__f_w_19d3f5156a98.setEnabled(!Recovered_b68981c32a9a.__f_q_bbeebd879e1d);
      this.__f_x_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 32);
      this.__f_x_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_AUTO_PLAY", "Enable Autoplay"));
      this.__f_x_19d3f5156a98.addSelectionListener(this);
      this.__f_x_19d3f5156a98.setSelection(Recovered_b68981c32a9a.__f_q_bbeebd879e1d);
      this.__f_x_19d3f5156a98.setEnabled(Recovered_b68981c32a9a.__f_q_bbeebd879e1d);
      new MenuItem(this.__f_c_2fc499865879, 2);
      this.__f_y_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_y_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_CAPTURE_FILE", "Capture to File") + "\tC");
      this.__f_y_19d3f5156a98.addSelectionListener(this);
      this.__f_z_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_z_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_CAPTURE_CLIP", "Capture to ClipBoard") + "\tAlt+C");
      this.__f_z_19d3f5156a98.setAccelerator(65603);
      this.__f_z_19d3f5156a98.addSelectionListener(this);
      new MenuItem(this.__f_c_2fc499865879, 2);
      this.__f_A_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_A_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_START_RECORD_AVI", "Start Record AVI") + "\tV");
      this.__f_A_19d3f5156a98.addSelectionListener(this);
      this.__f_B_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_B_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_STOP_RECORD_AVI", "Stop Record AVI") + "\tB");
      this.__f_B_19d3f5156a98.addSelectionListener(this);
      new MenuItem(this.__f_c_2fc499865879, 2);
      this.__f_C_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_C_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_CONN_NETWORK", "Connect to Network"));
      this.__f_C_19d3f5156a98.addSelectionListener(this);
      this.__f_D_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_D_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_DISCONN_NETWORK", "Disconnect to Network"));
      this.__f_D_19d3f5156a98.addSelectionListener(this);
      this.__f_E_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_E_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_CHANNEL_UP", "Channel up") + "\tCtrl+>");
      this.__f_E_19d3f5156a98.addSelectionListener(this);
      this.__f_E_19d3f5156a98.setAccelerator(262206);
      this.__f_F_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_F_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_CHANNEL_DOWN", "Channel down") + "\tCtrl+<");
      this.__f_F_19d3f5156a98.addSelectionListener(this);
      this.__f_F_19d3f5156a98.setAccelerator(262204);
      new MenuItem(this.__f_c_2fc499865879, 2);
      this.__f_G_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 32);
      this.__f_G_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_TOOL_SHOW_TRACK_INFO", "Show Track Info") + "\tF3");
      this.__f_G_19d3f5156a98.setSelection(Recovered_b68981c32a9a.__f_p_bbeebd879e1d);
      this.__f_G_19d3f5156a98.addSelectionListener(this);
      this.__f_G_19d3f5156a98.setAccelerator(16777228);
      var2.setMenu(this.__f_c_2fc499865879);
      this.__f_b_2fc499865879 = new Menu(var1);
      this.__f_e_19d3f5156a98 = new MenuItem(this.__f_b_2fc499865879, 8);
      this.__f_e_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_MIDLET_LOAD_JAR", "Load jar ..."));
      this.__f_e_19d3f5156a98.addSelectionListener(this);
      this.__f_f_19d3f5156a98 = new MenuItem(this.__f_b_2fc499865879, 8);
      this.__f_f_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_MIDLET_LOAD_WITH_CONSOLE", "Load with console"));
      this.__f_f_19d3f5156a98.addSelectionListener(this);
      this.__f_g_19d3f5156a98 = new MenuItem(this.__f_b_2fc499865879, 8);
      this.__f_g_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_MIDLET_LOAD_AUTO_PLAY", "Load auto-play record"));
      this.__f_g_19d3f5156a98.addSelectionListener(this);
      MenuItem var5;
      (var5 = new MenuItem(this.__f_b_2fc499865879, 64)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_MIDLET_RECENTLY", "Recently jarfiles"));
      this.__f_g_2fc499865879 = new Menu(this.__f_a_8df0051b6e74, 4194308);

      for(int var6 = 1; var6 < 5 && !Recovered_b68981c32a9a.__f_a_0447afade992[var6].equals(""); ++var6) {
         String var7;
         String var10000;
         String var10001;
         byte var10002;
         if ((var7 = Recovered_b68981c32a9a.__f_a_0447afade992[var6]).lastIndexOf(92) > 0) {
            var10000 = var7;
            var10001 = var7;
            var10002 = 92;
         } else {
            var10000 = var7;
            var10001 = var7;
            var10002 = 47;
         }

         String var8 = var10000.substring(var10001.lastIndexOf(var10002) + 1).trim();
         StringBuffer var14;
         if (var7.length() > 10) {
            var14 = new StringBuffer().append("[").append(var7.substring(0, 10));
            var10001 = "...]";
         } else {
            var14 = new StringBuffer().append("[").append(var7.substring(0, var7.length()));
            var10001 = "]";
         }

         String var9 = var14.append(var10001).toString();
         MenuItem var11;
         (var11 = new MenuItem(this.__f_g_2fc499865879, 8)).setText("&" + var6 + " " + var8 + " " + var9);
         var11.setAccelerator(SWT.MOD1 + 49 + var6 - 1);
         var11.addSelectionListener(new Recovered_ad97c029f29b(this, var6));
      }

      var5.setMenu(this.__f_g_2fc499865879);
      new MenuItem(this.__f_b_2fc499865879, 2);
      MenuItem var12;
      (var12 = new MenuItem(this.__f_b_2fc499865879, 64)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_MIDLET_2DENGINE", "2D Graphics Engine"));
      this.__f_e_2fc499865879 = new Menu(this.__f_a_8df0051b6e74, 4194308);
      this.__f_a_19d3f5156a98 = new MenuItem(this.__f_e_2fc499865879, 16);
      this.__f_a_19d3f5156a98.setText("AWT-Graphics");
      this.__f_a_19d3f5156a98.setSelection(Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1);
      this.__f_a_19d3f5156a98.addSelectionListener(this);
      this.__f_b_19d3f5156a98 = new MenuItem(this.__f_e_2fc499865879, 16);
      this.__f_b_19d3f5156a98.setText("SWT-GDI+");
      this.__f_b_19d3f5156a98.setSelection(Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0);
      this.__f_b_19d3f5156a98.addSelectionListener(this);
      var12.setMenu(this.__f_e_2fc499865879);
      MenuItem var13;
      (var13 = new MenuItem(this.__f_b_2fc499865879, 64)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_MDILET_3DENGINE", "3D Graphics Engine"));
      this.__f_f_2fc499865879 = new Menu(this.__f_a_8df0051b6e74, 4194308);
      var13.setMenu(this.__f_f_2fc499865879);
      this.__f_d_19d3f5156a98 = new MenuItem(this.__f_f_2fc499865879, 16);
      this.__f_d_19d3f5156a98.setText("LWJ-OpenGL");
      this.__f_d_19d3f5156a98.setSelection(Recovered_b68981c32a9a.__f_b_a83dd0ccbffe == 1);
      this.__f_d_19d3f5156a98.addSelectionListener(this);
      this.__f_c_19d3f5156a98 = new MenuItem(this.__f_f_2fc499865879, 16);
      this.__f_c_19d3f5156a98.setText("SWT-OpenGL");
      this.__f_c_19d3f5156a98.setSelection(Recovered_b68981c32a9a.__f_b_a83dd0ccbffe == 0);
      this.__f_c_19d3f5156a98.addSelectionListener(this);
      var13.setMenu(this.__f_f_2fc499865879);
      new MenuItem(this.__f_b_2fc499865879, 2);
      this.__f_h_19d3f5156a98 = new MenuItem(this.__f_b_2fc499865879, 8);
      this.__f_h_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_MIDLET_SUSPEND", "Suspend") + "\tS");
      this.__f_h_19d3f5156a98.addSelectionListener(this);
      this.__f_i_19d3f5156a98 = new MenuItem(this.__f_b_2fc499865879, 8);
      this.__f_i_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_MIDLET_RESUME", "Resume") + "\tE");
      this.__f_i_19d3f5156a98.addSelectionListener(this);
      new MenuItem(this.__f_b_2fc499865879, 2);
      this.__f_j_19d3f5156a98 = new MenuItem(this.__f_b_2fc499865879, 8);
      this.__f_j_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_MIDLET_PAUSE_STEP", "Pause/Step") + "\tT");
      this.__f_j_19d3f5156a98.addSelectionListener(this);
      this.__f_k_19d3f5156a98 = new MenuItem(this.__f_b_2fc499865879, 8);
      this.__f_k_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_MIDLET_PLAY_RESUME", "Play/Resume") + "\tR");
      this.__f_k_19d3f5156a98.addSelectionListener(this);
      new MenuItem(this.__f_b_2fc499865879, 2);
      this.__f_l_19d3f5156a98 = new MenuItem(this.__f_b_2fc499865879, 8);
      this.__f_l_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_MIDLET_RESTART", "Restart") + "\tAlt+R");
      this.__f_l_19d3f5156a98.setAccelerator(65618);
      this.__f_l_19d3f5156a98.addSelectionListener(this);
      this.__f_m_19d3f5156a98 = new MenuItem(this.__f_b_2fc499865879, 8);
      this.__f_m_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("MENU_MIDLET_EXIT", "Exit") + "\tESC");
      this.__f_m_19d3f5156a98.setAccelerator(27);
      this.__f_m_19d3f5156a98.addSelectionListener(this);
      var1.setMenu(this.__f_b_2fc499865879);
      this.__m_b_f633c984d8bb(true);
      this.__f_a_8df0051b6e74.setMenuBar(this.__f_a_2fc499865879);
   }

   protected final void __m_b_f633c984d8bb(boolean var1) {
      MenuItem var10000;
      byte var10001;
      if (var1) {
         this.__f_K_19d3f5156a98.setAccelerator(73);
         this.__f_J_19d3f5156a98.setAccelerator(88);
         this.__f_L_19d3f5156a98.setAccelerator(79);
         this.__f_M_19d3f5156a98.setAccelerator(89);
         this.__f_N_19d3f5156a98.setAccelerator(70);
         this.__f_s_19d3f5156a98.setAccelerator(46);
         this.__f_t_19d3f5156a98.setAccelerator(44);
         this.__f_u_19d3f5156a98.setAccelerator(75);
         this.__f_v_19d3f5156a98.setAccelerator(76);
         this.__f_y_19d3f5156a98.setAccelerator(67);
         this.__f_A_19d3f5156a98.setAccelerator(86);
         this.__f_B_19d3f5156a98.setAccelerator(66);
         this.__f_h_19d3f5156a98.setAccelerator(83);
         this.__f_i_19d3f5156a98.setAccelerator(69);
         this.__f_j_19d3f5156a98.setAccelerator(84);
         var10000 = this.__f_k_19d3f5156a98;
         var10001 = 82;
      } else {
         this.__f_K_19d3f5156a98.setAccelerator(0);
         this.__f_J_19d3f5156a98.setAccelerator(0);
         this.__f_L_19d3f5156a98.setAccelerator(0);
         this.__f_M_19d3f5156a98.setAccelerator(0);
         this.__f_N_19d3f5156a98.setAccelerator(0);
         this.__f_s_19d3f5156a98.setAccelerator(0);
         this.__f_t_19d3f5156a98.setAccelerator(0);
         this.__f_u_19d3f5156a98.setAccelerator(0);
         this.__f_v_19d3f5156a98.setAccelerator(0);
         this.__f_y_19d3f5156a98.setAccelerator(0);
         this.__f_A_19d3f5156a98.setAccelerator(0);
         this.__f_B_19d3f5156a98.setAccelerator(0);
         this.__f_h_19d3f5156a98.setAccelerator(0);
         this.__f_i_19d3f5156a98.setAccelerator(0);
         this.__f_j_19d3f5156a98.setAccelerator(0);
         var10000 = this.__f_k_19d3f5156a98;
         var10001 = 0;
      }

      var10000.setAccelerator(var10001);
   }

   protected static void __m_a_da8c82d5d403() {
      Recovered_b68981c32a9a.__f_e_a83dd0ccbffe = 1;
      if (!__f_b_bbeebd879e1d && __f_b_6da43b944e49 == 0L) {
         __f_b_6da43b944e49 = System.currentTimeMillis();
      }
   }

   protected final void __m_b_da8c82d5d403() {
      Recovered_b68981c32a9a.__f_e_a83dd0ccbffe = -1;
      if (this.__f_a_4fa13d5e3f62 != null && !this.__f_a_4fa13d5e3f62.isDisposed()) {
         this.__f_a_4fa13d5e3f62.dispose();
      }

      if (!__f_b_bbeebd879e1d && this.__f_i_a83dd0ccbffe == 1 && __f_b_6da43b944e49 != 0L) {
         __f_c_6da43b944e49 += System.currentTimeMillis() - __f_b_6da43b944e49;
         __f_b_6da43b944e49 = 0L;
      }
   }

   public final void widgetSelected(SelectionEvent var1) {
      MenuItem var2;
      Menu var3;
      if ((var3 = (var2 = (MenuItem)var1.widget).getParent()).equals(this.__f_c_2fc499865879)) {
         if (var2.equals(this.__f_y_19d3f5156a98)) {
            if (this.__f_i_a83dd0ccbffe != 0) {
               String var4 = Emulator.getAbsolutePath() + "/capture/";
               File var5;
               if (!(var5 = new File(var4)).exists() || !var5.isDirectory()) {
                  var5.mkdir();
               }

               if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
                  this.__f_a_2fa884e3035f.saveToFile(var4 + __f_c_388008bbb2ba + __f_h_a83dd0ccbffe + ".png");
               } else if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1) {
                  this.__f_a_930410b19595.saveToFile(var4 + __f_c_388008bbb2ba + __f_h_a83dd0ccbffe + ".png");
               }

               ++__f_h_a83dd0ccbffe;
               return;
            }
         } else if (var2.equals(this.__f_z_19d3f5156a98)) {
            if (this.__f_i_a83dd0ccbffe != 0) {
               if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
                  this.__f_a_2fa884e3035f.copyToClipBoard();
                  return;
               }

               if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1) {
                  this.__f_a_930410b19595.copyToClipBoard();
                  return;
               }
            }
         } else {
            if (var2.equals(this.__f_A_19d3f5156a98)) {
               __m_a_da8c82d5d403();
               String var9 = Emulator.getAbsolutePath() + "/capture/";
               File var11;
               if (!(var11 = new File(var9)).exists() || !var11.isDirectory()) {
                  var11.mkdir();
               }

               FileDialog var6;
               (var6 = new FileDialog(this.__f_a_8df0051b6e74, 8192)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("SAVE_TO_FILE", "Save to file"));
               var6.setFilterPath(var9);
               var6.setFilterExtensions(new String[]{"*.avi", "*.*"});
               var6.setFileName(__f_c_388008bbb2ba + __f_h_a83dd0ccbffe + ".avi");
               String var7;
               if ((var7 = var6.open()) != null) {
                  __f_a_2be2d9957737 = new AVIWriter();
                  if (!__f_a_2be2d9957737.__m_a_08c580b33943(var7, Profiler.FPS, this.getWidth(), this.getHeight())) {
                     __f_a_2be2d9957737.__m_a_aae029aa0a82();
                     __f_a_2be2d9957737 = null;
                  }

                  ++__f_h_a83dd0ccbffe;
                  this.__m_k_da8c82d5d403();
               }

               this.__m_b_da8c82d5d403();
               return;
            }

            if (var2.equals(this.__f_B_19d3f5156a98)) {
               if (__f_a_2be2d9957737 != null) {
                  __f_a_2be2d9957737.__m_a_aae029aa0a82();
                  __f_a_2be2d9957737 = null;
               }

               this.__m_k_da8c82d5d403();
               return;
            }

            if (var2.equals(this.__f_C_19d3f5156a98)) {
               boolean var8 = Emulator.getNetMonitor().__m_a_aae029aa0a82();
               Emulator.getEmulator().getLogStream().println("!!!Emulator connect to network " + (var8 ? "Successful!" : "failed!"));
               this.__m_k_da8c82d5d403();
               return;
            }

            if (var2.equals(this.__f_D_19d3f5156a98)) {
               Emulator.getNetMonitor().__m_a_da8c82d5d403();
               Emulator.getEmulator().getLogStream().println("!!!Emulator disconnect to network!");
               this.__m_k_da8c82d5d403();
               return;
            }

            if (var2.equals(this.__f_E_19d3f5156a98)) {
               Emulator.getNetMonitor().__m_a_f633c984d8bb(true);
               this.__m_k_da8c82d5d403();
               return;
            }

            if (var2.equals(this.__f_F_19d3f5156a98)) {
               Emulator.getNetMonitor().__m_a_f633c984d8bb(false);
               this.__m_k_da8c82d5d403();
               return;
            }

            if (var2.equals(this.__f_G_19d3f5156a98)) {
               Recovered_b68981c32a9a.__f_p_bbeebd879e1d = !Recovered_b68981c32a9a.__f_p_bbeebd879e1d;
               return;
            }

            if (var2.equals(this.__f_n_19d3f5156a98)) {
               this.__m_e_da8c82d5d403();
               return;
            }

            if (var2.equals(this.__f_o_19d3f5156a98)) {
               this.__m_f_da8c82d5d403();
               return;
            }

            if (var2.equals(this.__f_u_19d3f5156a98)) {
               __f_a_bbeebd879e1d = !__f_a_bbeebd879e1d;
               if (__f_a_bbeebd879e1d) {
                  __f_d_6da43b944e49 = System.currentTimeMillis();
               }

               if (__f_b_bbeebd879e1d) {
                  __f_c_6da43b944e49 = System.currentTimeMillis();
                  __f_b_bbeebd879e1d = false;
               }

               this.__m_h_da8c82d5d403();
               return;
            }

            if (var2.equals(this.__f_v_19d3f5156a98)) {
               __f_d_6da43b944e49 = System.currentTimeMillis();
               __f_b_6da43b944e49 = 0L;
               __f_a_bbeebd879e1d = true;
               __f_b_bbeebd879e1d = true;
               this.__m_h_da8c82d5d403();
               return;
            }

            if (var2.equals(this.__f_s_19d3f5156a98)) {
               if (Recovered_b68981c32a9a.__f_f_a83dd0ccbffe < 100) {
                  ++Recovered_b68981c32a9a.__f_f_a83dd0ccbffe;
                  this.__m_h_da8c82d5d403();
                  return;
               }
            } else if (var2.equals(this.__f_t_19d3f5156a98)) {
               if (Recovered_b68981c32a9a.__f_f_a83dd0ccbffe > 1) {
                  --Recovered_b68981c32a9a.__f_f_a83dd0ccbffe;
                  this.__m_h_da8c82d5d403();
                  return;
               }
            } else {
               if (var2.equals(this.__f_w_19d3f5156a98)) {
                  Recovered_b68981c32a9a.__f_r_bbeebd879e1d = !Recovered_b68981c32a9a.__f_r_bbeebd879e1d;
                  return;
               }

               if (var2.equals(this.__f_x_19d3f5156a98)) {
                  Recovered_b68981c32a9a.__f_q_bbeebd879e1d = !Recovered_b68981c32a9a.__f_q_bbeebd879e1d;
                  return;
               }
            }
         }
      } else {
         if (var3.equals(this.__f_b_2fc499865879)) {
            boolean var10 = false;
            if (var2.equals(this.__f_m_19d3f5156a98)) {
               this.__f_a_8df0051b6e74.dispose();
               return;
            }

            if (var2.equals(this.__f_l_19d3f5156a98)) {
               Emulator.loadGame(null, Recovered_b68981c32a9a.__f_a_a83dd0ccbffe, Recovered_b68981c32a9a.__f_b_a83dd0ccbffe, false);
            } else {
               label375: {
                  Recovered_c1aea3247ce9 var10000;
                  if (var2.equals(this.__f_e_19d3f5156a98) || (var10 = var2.equals(this.__f_f_19d3f5156a98))) {
                     __m_a_da8c82d5d403();
                     FileDialog var13;
                     (var13 = new FileDialog(this.__f_a_8df0051b6e74, 4096))
                        .setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPEN_JAR_FILE", "Open a jar file"));
                     var13.setFilterExtensions(new String[]{"*.jar", "*.*"});
                     String var15;
                     if ((var15 = var13.open()) != null) {
                        Recovered_b68981c32a9a.__f_b_388008bbb2ba = null;
                        Emulator.loadGame(var15, Recovered_b68981c32a9a.__f_a_a83dd0ccbffe, Recovered_b68981c32a9a.__f_b_a83dd0ccbffe, var10);
                     }

                     var10000 = this;
                  } else if (var2.equals(this.__f_g_19d3f5156a98)) {
                     __m_a_da8c82d5d403();
                     FileDialog var12;
                     (var12 = new FileDialog(this.__f_a_8df0051b6e74, 4096))
                        .setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPEN_REC_FILE", "Open a record file"));
                     var12.setFilterPath(Emulator.getAbsolutePath());
                     var12.setFilterExtensions(new String[]{"*.rec", "*.*"});
                     String var14;
                     label333:
                     if ((var14 = var12.open()) != null) {
                        Emulator.getRobot();
                        String var16;
                        if ((var16 = Recovered_79621c8c6aea.__m_a_7b622a9996ce(var14)) == null || !new File(var16).exists()) {
                           var12.setText(Recovered_b756dad47687.__m_a_392ac51810ab("LINK_JAR_FILE", "Specify a jar file"));
                           var12.setFileName("");
                           var12.setFilterExtensions(new String[]{"*.jar", "*.*"});
                           if ((var16 = var12.open()) == null) {
                              break label333;
                           }
                        }

                        Recovered_b68981c32a9a.__f_b_388008bbb2ba = var14;
                        Emulator.loadGame(var16, Recovered_b68981c32a9a.__f_a_a83dd0ccbffe, Recovered_b68981c32a9a.__f_b_a83dd0ccbffe, false);
                     }

                     var10000 = this;
                  } else {
                     if (var2.equals(this.__f_h_19d3f5156a98)) {
                        if (Emulator.getCurrentDisplay().getCurrent() != Emulator.getCanvas()) {
                           return;
                        }

                        this.__f_i_a83dd0ccbffe = 2;
                        Emulator.getEventQueue().__m_a_d00df7729def(16);
                        this.__m_g_da8c82d5d403();
                        this.__f_a_b6c0a81146ab.redraw();
                        if (!__f_b_bbeebd879e1d && __f_b_6da43b944e49 == 0L) {
                           __f_b_6da43b944e49 = System.currentTimeMillis();
                        }
                        break label375;
                     }

                     if (var2.equals(this.__f_i_19d3f5156a98)) {
                        if (Emulator.getCurrentDisplay().getCurrent() != Emulator.getCanvas()) {
                           return;
                        }

                        this.__f_i_a83dd0ccbffe = 1;
                        Emulator.getEventQueue().__m_a_d00df7729def(15);
                        this.__f_a_4fa13d5e3f62.dispose();
                        if (Recovered_b68981c32a9a.__f_e_a83dd0ccbffe == 0) {
                           this.__m_g_da8c82d5d403();
                           this.__f_a_b6c0a81146ab.redraw();
                        } else {
                           Emulator.getCanvas().repaint();
                        }

                        if (!__f_b_bbeebd879e1d && Recovered_b68981c32a9a.__f_e_a83dd0ccbffe == -1 && __f_b_6da43b944e49 != 0L) {
                           __f_c_6da43b944e49 += System.currentTimeMillis() - __f_b_6da43b944e49;
                           __f_b_6da43b944e49 = 0L;
                        }
                        break label375;
                     }

                     if (var2.equals(this.__f_j_19d3f5156a98)) {
                        __m_a_da8c82d5d403();
                        break label375;
                     }

                     if (!var2.equals(this.__f_k_19d3f5156a98)) {
                        break label375;
                     }

                     var10000 = this;
                  }

                  var10000.__m_b_da8c82d5d403();
               }
            }

            this.__m_k_da8c82d5d403();
            return;
         }

         if (var3.equals(this.__f_e_2fc499865879)) {
            if (var2.equals(this.__f_a_19d3f5156a98)) {
               if (this.__f_i_a83dd0ccbffe != 0 && Recovered_b68981c32a9a.__f_a_a83dd0ccbffe != 1) {
                  Emulator.loadGame(null, 1, Recovered_b68981c32a9a.__f_b_a83dd0ccbffe, false);
                  return;
               }

               Recovered_b68981c32a9a.__f_a_a83dd0ccbffe = 1;
               this.__f_b_19d3f5156a98.setSelection(false);
               this.__f_a_19d3f5156a98.setSelection(true);
               return;
            }

            if (var2.equals(this.__f_b_19d3f5156a98)) {
               if (this.__f_i_a83dd0ccbffe != 0 && Recovered_b68981c32a9a.__f_a_a83dd0ccbffe != 0) {
                  Emulator.loadGame(null, 0, Recovered_b68981c32a9a.__f_b_a83dd0ccbffe, false);
                  return;
               }

               Recovered_b68981c32a9a.__f_a_a83dd0ccbffe = 0;
               this.__f_a_19d3f5156a98.setSelection(false);
               this.__f_b_19d3f5156a98.setSelection(true);
               return;
            }
         } else if (var3.equals(this.__f_f_2fc499865879)) {
            if (var2.equals(this.__f_c_19d3f5156a98)) {
               if (this.__f_i_a83dd0ccbffe != 0 && Recovered_b68981c32a9a.__f_b_a83dd0ccbffe != 0) {
                  Emulator.loadGame(null, Recovered_b68981c32a9a.__f_a_a83dd0ccbffe, 0, false);
                  return;
               }

               Recovered_b68981c32a9a.__f_b_a83dd0ccbffe = 0;
               this.__f_d_19d3f5156a98.setSelection(false);
               this.__f_c_19d3f5156a98.setSelection(true);
               return;
            }

            if (var2.equals(this.__f_d_19d3f5156a98)) {
               if (this.__f_i_a83dd0ccbffe != 0 && Recovered_b68981c32a9a.__f_b_a83dd0ccbffe != 1) {
                  Emulator.loadGame(null, Recovered_b68981c32a9a.__f_a_a83dd0ccbffe, 1, false);
                  return;
               }

               Recovered_b68981c32a9a.__f_b_a83dd0ccbffe = 1;
               this.__f_c_19d3f5156a98.setSelection(false);
               this.__f_d_19d3f5156a98.setSelection(true);
               return;
            }
         } else if (var3.equals(this.__f_d_2fc499865879)) {
            if (var2.equals(this.__f_H_19d3f5156a98)) {
               new Recovered_fa7c4ef403b9().__m_a_819a5dfc021f(this.__f_a_8df0051b6e74);
               return;
            }

            if (var2.equals(this.__f_I_19d3f5156a98)) {
               ((Recovered_fe44c87efafa)Emulator.getEmulator().getProperty()).__m_a_819a5dfc021f(this.__f_a_8df0051b6e74);
               return;
            }

            if (var2.equals(this.__f_L_19d3f5156a98)) {
               Recovered_b68981c32a9a.__f_d_bbeebd879e1d = this.__f_L_19d3f5156a98.getSelection();
               __m_a_f0a4aeb8bdff(this.__f_a_8df0051b6e74.handle, Recovered_b68981c32a9a.__f_d_bbeebd879e1d);
               return;
            }

            if (var2.equals(this.__f_P_19d3f5156a98)) {
               if (((Recovered_a549625f9179)Emulator.getEmulator().getLogStream()).__m_a_aae029aa0a82()) {
                  ((Recovered_a549625f9179)Emulator.getEmulator().getLogStream()).__m_a_da8c82d5d403();
                  return;
               }

               ((Recovered_a549625f9179)Emulator.getEmulator().getLogStream()).__m_a_819a5dfc021f(this.__f_a_8df0051b6e74);
               return;
            }

            if (var2.equals(this.__f_O_19d3f5156a98)) {
               if (((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_a_1f3c2260e7c6().__m_a_aae029aa0a82()) {
                  ((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_a_1f3c2260e7c6().__m_a_da8c82d5d403();
                  return;
               }

               ((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_a_1f3c2260e7c6().__m_a_819a5dfc021f(this.__f_a_8df0051b6e74);
               return;
            }

            if (var2.equals(this.__f_V_19d3f5156a98)) {
               if (((Recovered_973dbc4da3d3)Emulator.getEmulator().getMessage()).__m_a_aae029aa0a82()) {
                  ((Recovered_973dbc4da3d3)Emulator.getEmulator().getMessage()).__m_a_da8c82d5d403();
                  return;
               }

               ((Recovered_973dbc4da3d3)Emulator.getEmulator().getMessage()).__m_a_819a5dfc021f(this.__f_a_8df0051b6e74);
               return;
            }

            if (var2.equals(this.__f_K_19d3f5156a98)) {
               this.__f_c_bbeebd879e1d = this.__f_K_19d3f5156a98.getSelection();
               if (this.__f_c_bbeebd879e1d) {
                  this.__f_a_b6c0a81146ab.setCursor(new Cursor(__f_a_7d787484605e, 2));
                  ((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_a_5dbdf132d746().__m_a_819a5dfc021f(this.__f_a_8df0051b6e74);
                  return;
               }

               this.__f_a_b6c0a81146ab.setCursor(new Cursor(__f_a_7d787484605e, 0));
               this.__f_a_b6c0a81146ab.redraw();
               ((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_a_5dbdf132d746().__m_a_da8c82d5d403();
               return;
            }

            if (var2.equals(this.__f_U_19d3f5156a98)) {
               if (((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_a_6231e527e28f().__m_a_aae029aa0a82()) {
                  ((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_a_6231e527e28f().__m_b_da8c82d5d403();
                  return;
               }

               ((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_a_6231e527e28f().__m_a_da8c82d5d403();
               return;
            }

            if (var2.equals(this.__f_M_19d3f5156a98)) {
               this.__m_c_f633c984d8bb(false);
               return;
            }

            if (var2.equals(this.__f_N_19d3f5156a98)) {
               if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
                  if (Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
                     this.__f_d_2fa884e3035f.cloneImage(this.__f_a_2fa884e3035f);
                  } else {
                     this.__f_c_2fa884e3035f.cloneImage(this.__f_a_2fa884e3035f);
                  }
               } else if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1) {
                  (Recovered_b68981c32a9a.__f_j_bbeebd879e1d ? this.__f_d_930410b19595 : this.__f_c_930410b19595).cloneImage(this.__f_a_930410b19595);
               }

               this.__f_a_b6c0a81146ab.redraw();
            }
         }
      }
   }

   private static void __m_a_f0a4aeb8bdff(int var0, boolean var1) {
      Recovered_4f9d5b1bcee1.SetWindowPos(var0, var1 ? -1 : -2, 0, 0, 0, 0, 19);
   }

   private void __m_k_da8c82d5d403() {
      this.__f_h_19d3f5156a98.setEnabled(this.__f_i_a83dd0ccbffe == 1);
      this.__f_i_19d3f5156a98.setEnabled(this.__f_i_a83dd0ccbffe == 2);
      this.__f_l_19d3f5156a98.setEnabled(this.__f_i_a83dd0ccbffe != 0);
      this.__f_J_19d3f5156a98.setSelection(Recovered_b68981c32a9a.__f_j_bbeebd879e1d);
      this.__f_N_19d3f5156a98.setEnabled(this.__f_i_a83dd0ccbffe != 0);
      this.__f_j_19d3f5156a98.setEnabled(this.__f_i_a83dd0ccbffe != 0);
      this.__f_k_19d3f5156a98.setEnabled(Recovered_b68981c32a9a.__f_e_a83dd0ccbffe >= 0 && this.__f_i_a83dd0ccbffe != 0);
      this.__f_U_19d3f5156a98.setEnabled(this.__f_i_a83dd0ccbffe != 0);
      this.__f_Q_19d3f5156a98.setEnabled(false);
      this.__f_R_19d3f5156a98.setEnabled(false);
      this.__f_T_19d3f5156a98.setEnabled(false);
      this.__f_S_19d3f5156a98.setEnabled(false);
      this.__f_J_19d3f5156a98.setEnabled(false);
      this.__f_A_19d3f5156a98.setEnabled(this.__f_i_a83dd0ccbffe != 0 && __f_a_2be2d9957737 == null);
      this.__f_B_19d3f5156a98.setEnabled(this.__f_i_a83dd0ccbffe != 0 && __f_a_2be2d9957737 != null);
      this.__f_C_19d3f5156a98.setEnabled(this.__f_i_a83dd0ccbffe != 0 && !Emulator.getNetMonitor().__m_b_aae029aa0a82());
      this.__f_D_19d3f5156a98.setEnabled(this.__f_i_a83dd0ccbffe != 0 && Emulator.getNetMonitor().__m_b_aae029aa0a82());
      this.__f_E_19d3f5156a98.setEnabled(this.__f_i_a83dd0ccbffe != 0 && Emulator.getNetMonitor().__m_b_aae029aa0a82());
      this.__f_F_19d3f5156a98.setEnabled(this.__f_i_a83dd0ccbffe != 0 && Emulator.getNetMonitor().__m_b_aae029aa0a82());
      this.__m_h_da8c82d5d403();
   }

   public final void widgetDefaultSelected(SelectionEvent var1) {
   }

   private void __m_a_df16004b03da(int var1, int var2) {
      float[] var3;
      (var3 = new float[4])[0] = (float)var1;
      var3[1] = (float)var2;
      this.__f_b_d40d936d42e8.transform(var3);
      int var4 = (int)(var3[0] / this.__f_a_f67ab10ad4e4);
      int var5 = (int)(var3[1] / this.__f_a_f67ab10ad4e4);
      if (var4 >= 0 && var5 >= 0 && var4 <= this.getWidth() - 1 && var5 <= this.getHeight() - 1) {
         int var6;
         int var7 = (var6 = this.getScreenImage().getRGB(var4, var5)) >> 16 & 0xFF;
         int var8 = var6 >> 8 & 0xFF;
         int var9 = var6 & 0xFF;
         this.__f_d_388008bbb2ba = Recovered_b756dad47687.__m_a_392ac51810ab("INFO_FRAME_POS", "Pos")
            + "("
            + var4
            + ","
            + var5
            + ")\n"
            + Recovered_b756dad47687.__m_a_392ac51810ab("INFO_FRAME_COLOR", "Color")
            + "(";
         StringBuffer var10;
         Recovered_c1aea3247ce9 var10000;
         if (Recovered_b68981c32a9a.__f_h_bbeebd879e1d) {
            var10 = new StringBuffer();
            var10000 = this;
            var10 = var10.append(this.__f_d_388008bbb2ba).append(var7).append(",").append(var8).append(",").append(var9);
         } else {
            var10 = new StringBuffer();
            var10000 = this;
            var10 = var10.append(this.__f_d_388008bbb2ba).append("0x").append(Integer.toHexString(var6).toUpperCase());
         }

         var10000.__f_d_388008bbb2ba = var10.toString();
         var3[0] = (float)this.__f_k_a83dd0ccbffe;
         var3[1] = (float)this.__f_m_a83dd0ccbffe;
         var3[2] = (float)this.__f_l_a83dd0ccbffe;
         var3[3] = (float)this.__f_n_a83dd0ccbffe;
         this.__f_b_d40d936d42e8.transform(var3);
         this.__f_d_388008bbb2ba = this.__f_d_388008bbb2ba
            + ")\n"
            + Recovered_b756dad47687.__m_a_392ac51810ab("INFO_FRAME_RECT", "R")
            + "("
            + (int)(var3[0] / this.__f_a_f67ab10ad4e4)
            + ","
            + (int)(var3[1] / this.__f_a_f67ab10ad4e4)
            + ","
            + (int)((var3[2] - var3[0]) / this.__f_a_f67ab10ad4e4)
            + ","
            + (int)((var3[3] - var3[1]) / this.__f_a_f67ab10ad4e4)
            + ")";
         ((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_a_5dbdf132d746().__m_a_a7421bf54c64(this.__f_d_388008bbb2ba);
      }
   }

   private void __m_l_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalSpan = 3;
      var1.verticalAlignment = 4;
      var1.verticalSpan = 1;
      var1.grabExcessHorizontalSpace = true;
      var1.grabExcessVerticalSpace = true;
      var1.horizontalAlignment = 4;
      this.__f_a_b6c0a81146ab = new Canvas(this.__f_a_8df0051b6e74, 537135104);
      this.__f_a_b6c0a81146ab.setLayoutData(var1);
      this.__f_a_b6c0a81146ab.addKeyListener(this);
      this.__f_a_b6c0a81146ab.addMouseListener(this);
      this.__f_a_b6c0a81146ab.addMouseMoveListener(this);
      this.__f_a_b6c0a81146ab.addPaintListener(this);
      this.__f_a_b6c0a81146ab.addListener(37, new Recovered_960f16a9a3db(this));
      this.__f_a_e14809761c78 = new boolean[256];
      this.__m_m_da8c82d5d403();
      this.__f_a_e52602bd2a02 = new Recovered_968bdf72847d(this.__f_a_b6c0a81146ab);
   }

   public final void paintControl(PaintEvent var1) {
      Recovered_46c488d7f585 var2 = var1.__f_gc_a70b390d455d;
      var1.__f_gc_a70b390d455d.setTransform(this.__f_a_d40d936d42e8);
      var2.setInterpolation(this.__f_j_a83dd0ccbffe);

      try {
         if (this.__f_a_4fa13d5e3f62 != null && !this.__f_a_4fa13d5e3f62.isDisposed()) {
            var2.drawImage(this.__f_a_4fa13d5e3f62, 0, 0, this.getWidth(), this.getHeight(), 0, 0, this.__f_f_a83dd0ccbffe, this.__f_g_a83dd0ccbffe);
         } else if (this.__f_i_a83dd0ccbffe == 0) {
            var2.setBackground(__f_a_7d787484605e.getSystemColor(22));
            var2.fillRectangle(0, 0, this.__f_f_a83dd0ccbffe, this.__f_g_a83dd0ccbffe);
            var2.setForeground(__f_a_7d787484605e.getSystemColor(21));
            var2.drawText(Emulator.getInfoString(), this.__f_f_a83dd0ccbffe >> 3, this.__f_g_a83dd0ccbffe >> 3, true);
         } else if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
            this.__f_a_2fa884e3035f.__m_a_b26d92951386(var2, 0, 0, this.getWidth(), this.getHeight(), 0, 0, this.__f_f_a83dd0ccbffe, this.__f_g_a83dd0ccbffe);
         } else if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1) {
            this.__f_a_930410b19595.__m_a_b26d92951386(var2, 0, 0, this.getWidth(), this.getHeight(), 0, 0, this.__f_f_a83dd0ccbffe, this.__f_g_a83dd0ccbffe);
         }
      } catch (Exception var4) {
      }

      var2.setAdvanced(false);
      this.__m_a_710be0fd151d(var2);
   }

   private void __m_a_710be0fd151d(Recovered_46c488d7f585 var1) {
      if (this.__f_c_bbeebd879e1d && (this.__f_k_a83dd0ccbffe != this.__f_l_a83dd0ccbffe || this.__f_m_a83dd0ccbffe != this.__f_n_a83dd0ccbffe)) {
         Recovered_4f9d5b1bcee1.SetROP2(var1.handle, 7);
         var1.setForeground(__f_a_7d787484605e.getSystemColor(1));
         var1.drawRectangle(
            this.__f_k_a83dd0ccbffe,
            this.__f_m_a83dd0ccbffe,
            this.__f_l_a83dd0ccbffe - this.__f_k_a83dd0ccbffe,
            this.__f_n_a83dd0ccbffe - this.__f_m_a83dd0ccbffe
         );
         Recovered_4f9d5b1bcee1.SetROP2(var1.handle, 13);
      }
   }

   public final void run() {
      if (this.__f_i_a83dd0ccbffe == 1) {
         if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
            this.__f_b_2fa884e3035f.cloneImage(this.__f_a_2fa884e3035f);
         } else if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1) {
            this.__f_b_930410b19595.cloneImage(this.__f_a_930410b19595);
         }

         if (__f_a_2be2d9957737 != null) {
            __f_a_2be2d9957737.__m_a_2022b4f670cc(this.__f_a_930410b19595.getData());
         }

         this.__f_a_b6c0a81146ab.redraw();
         if (!__f_a_bbeebd879e1d && !__f_b_bbeebd879e1d) {
            this.__m_h_da8c82d5d403();
         }
      }
   }

   private static void __m_c_d00df7729def(int var0) {
      if (Emulator.getCurrentDisplay().getCurrent() != null) {
         if (!Emulator.getCurrentDisplay().getCurrent().handleSoftKeyAction(var0, true)) {
            if (Emulator.getCurrentDisplay().getCurrent() == Emulator.getCanvas()) {
               Emulator.getCanvas().invokeKeyPressed(var0);
               return;
            }

            Emulator.getScreen().invokeKeyPressed(var0);
         }
      }
   }

   private static void __m_d_d00df7729def(int var0) {
      if (Emulator.getCurrentDisplay().getCurrent() != null) {
         if (!Emulator.getCurrentDisplay().getCurrent().handleSoftKeyAction(var0, false)) {
            if (Emulator.getCurrentDisplay().getCurrent() == Emulator.getCanvas()) {
               Emulator.getCanvas().invokeKeyReleased(var0);
               return;
            }

            Emulator.getScreen().invokeKeyReleased(var0);
         }
      }
   }

   public final void keyPressed(KeyEvent var1) {
      if (var1.keyCode == 16777261) {
         this.__m_f_da8c82d5d403();
      } else if (var1.keyCode == 16777259) {
         this.__m_e_da8c82d5d403();
      } else {
         this.__f_a_e52602bd2a02.__m_a_8c1bf19e7f4a(var1);
         this.__m_a_d00df7729def(var1.keyCode & -16777217);
      }
   }

   public final void keyReleased(KeyEvent var1) {
      this.__m_b_d00df7729def(var1.keyCode & -16777217);
   }

   protected final void __m_a_d00df7729def(int var1) {
      if (this.__f_i_a83dd0ccbffe != 0 && !Recovered_b68981c32a9a.__f_q_bbeebd879e1d) {
         if (var1 >= 0 && var1 < this.__f_a_e14809761c78.length) {
            String var2;
            if ((var2 = Recovered_a85676b0b1eb.__m_b_b52d34d97136(var1)) != null) {
               if (this.__f_a_e14809761c78[var1]) {
                  if (Recovered_b68981c32a9a.__f_b_bbeebd879e1d) {
                     Emulator.getEventQueue().__m_a_df16004b03da(33554432, Integer.parseInt(var2));
                  }
               } else {
                  this.__f_a_e14809761c78[var1] = true;
                  if (Recovered_b68981c32a9a.__f_e_bbeebd879e1d) {
                     Recovered_a85676b0b1eb.__f_a_9cee2271f508.push('0' + var2);
                  } else {
                     if (Recovered_b68981c32a9a.__f_r_bbeebd879e1d && !Recovered_b68981c32a9a.__f_q_bbeebd879e1d) {
                        Emulator.getRobot().__m_a_a7421bf54c64(__f_a_6da43b944e49 + ":" + '0' + var2);
                     }

                     Emulator.getEventQueue().__m_a_df16004b03da(67108864, Integer.parseInt(var2));
                  }
               }
            }
         }
      }
   }

   protected final void __m_b_d00df7729def(int var1) {
      if (this.__f_i_a83dd0ccbffe != 0 && !Recovered_b68981c32a9a.__f_q_bbeebd879e1d) {
         if (var1 >= 0 && var1 < this.__f_a_e14809761c78.length) {
            String var2;
            if ((var2 = Recovered_a85676b0b1eb.__m_b_b52d34d97136(var1)) != null) {
               if (this.__f_a_e14809761c78[var1]) {
                  this.__f_a_e14809761c78[var1] = false;
                  if (Recovered_b68981c32a9a.__f_e_bbeebd879e1d) {
                     Recovered_a85676b0b1eb.__f_a_9cee2271f508.push('1' + var2);
                  } else {
                     if (Recovered_b68981c32a9a.__f_r_bbeebd879e1d && !Recovered_b68981c32a9a.__f_q_bbeebd879e1d) {
                        Emulator.getRobot().__m_a_a7421bf54c64(__f_a_6da43b944e49 + ":" + '1' + var2);
                     }

                     Emulator.getEventQueue().__m_a_df16004b03da(134217728, Integer.parseInt(var2));
                  }
               }
            }
         }
      }
   }

   public final void mouseDoubleClick(MouseEvent var1) {
      if (this.__f_i_a83dd0ccbffe != 0 && Emulator.getCurrentDisplay().getCurrent() != null) {
         if (var1.button == 1 && Emulator.getCurrentDisplay().getCurrent() != Emulator.getCanvas()) {
            Emulator.getScreen().invokeKeyPressed(Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(8));
         }
      }
   }

   public final void mouseDown(MouseEvent var1) {
      if (this.__f_c_bbeebd879e1d && !this.__f_d_bbeebd879e1d) {
         this.__f_k_a83dd0ccbffe = var1.__f_x_a83dd0ccbffe;
         this.__f_m_a83dd0ccbffe = var1.__f_y_a83dd0ccbffe;
         this.__f_l_a83dd0ccbffe = var1.__f_x_a83dd0ccbffe;
         this.__f_n_a83dd0ccbffe = var1.__f_y_a83dd0ccbffe;
         this.__f_d_bbeebd879e1d = true;
      }

      if (this.__f_i_a83dd0ccbffe != 0) {
         if (Emulator.getCurrentDisplay().getCurrent() != null) {
            float[] var2;
            (var2 = new float[2])[0] = (float)var1.__f_x_a83dd0ccbffe;
            var2[1] = (float)var1.__f_y_a83dd0ccbffe;
            this.__f_b_d40d936d42e8.transform(var2);
            int var3 = (int)(var2[0] / this.__f_a_f67ab10ad4e4);
            int var4 = (int)(var2[1] / this.__f_a_f67ab10ad4e4);
            Emulator.getEventQueue().__m_a_23922dd44493(268435456, var3, var4);
            if (Emulator.getCurrentDisplay().getCurrent() == Emulator.getScreen()) {
               this.__f_a_e52602bd2a02.__m_b_df16004b03da(var3, var4);
            }
         }
      }
   }

   public final void mouseUp(MouseEvent var1) {
      this.__f_d_bbeebd879e1d = false;
      if (this.__f_i_a83dd0ccbffe != 0) {
         if (Emulator.getCurrentDisplay().getCurrent() != null) {
            float[] var2;
            (var2 = new float[2])[0] = (float)var1.__f_x_a83dd0ccbffe;
            var2[1] = (float)var1.__f_y_a83dd0ccbffe;
            this.__f_b_d40d936d42e8.transform(var2);
            Emulator.getEventQueue().__m_a_23922dd44493(536870912, (int)(var2[0] / this.__f_a_f67ab10ad4e4), (int)(var2[1] / this.__f_a_f67ab10ad4e4));
         }
      }
   }

   public final void mouseMove(MouseEvent var1) {
      if (this.__f_c_bbeebd879e1d) {
         if (this.__f_d_bbeebd879e1d) {
            this.__f_l_a83dd0ccbffe = var1.__f_x_a83dd0ccbffe;
            this.__f_n_a83dd0ccbffe = var1.__f_y_a83dd0ccbffe;
            this.__f_a_b6c0a81146ab.redraw();
         }

         this.__m_a_df16004b03da(var1.__f_x_a83dd0ccbffe, var1.__f_y_a83dd0ccbffe);
      } else if (this.__f_i_a83dd0ccbffe != 0) {
         if ((var1.stateMask & 524288) != 0 && Emulator.getCurrentDisplay().getCurrent() != null) {
            float[] var2;
            (var2 = new float[2])[0] = (float)var1.__f_x_a83dd0ccbffe;
            var2[1] = (float)var1.__f_y_a83dd0ccbffe;
            this.__f_b_d40d936d42e8.transform(var2);
            Emulator.getEventQueue().__m_a_23922dd44493(1073741824, (int)(var2[0] / this.__f_a_f67ab10ad4e4), (int)(var2[1] / this.__f_a_f67ab10ad4e4));
         }
      }
   }

   public final void widgetDisposed(DisposeEvent var1) {
      if (__f_a_2be2d9957737 != null) {
         __f_a_2be2d9957737.__m_a_aae029aa0a82();
         __f_a_2be2d9957737 = null;
      }

      ((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_b_da8c82d5d403();
      Emulator.notifyDestroyed();
      if (this.__f_i_a83dd0ccbffe != 0) {
         Emulator.getEventQueue().__m_a_d00df7729def(11);
      }
   }

   public final void controlMoved(ControlEvent var1) {
      this.__m_c_da8c82d5d403();
      Shell var2;
      if (((Recovered_a549625f9179)Emulator.getEmulator().getLogStream()).__m_a_aae029aa0a82()) {
         var2 = ((Recovered_a549625f9179)Emulator.getEmulator().getLogStream()).__m_a_d53209c12465();
         if (((Recovered_a549625f9179)Emulator.getEmulator().getLogStream()).__m_b_aae029aa0a82() && !var2.isDisposed()) {
            var2.setLocation(
               this.__f_a_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe + this.__f_a_8df0051b6e74.getSize().__f_x_a83dd0ccbffe,
               this.__f_a_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe
            );
         }
      }

      if (((Recovered_973dbc4da3d3)Emulator.getEmulator().getMessage()).__m_a_aae029aa0a82()) {
         var2 = ((Recovered_973dbc4da3d3)Emulator.getEmulator().getMessage()).__m_a_d53209c12465();
         if (((Recovered_973dbc4da3d3)Emulator.getEmulator().getMessage()).__m_b_aae029aa0a82() && !var2.isDisposed()) {
            var2.setLocation(
               this.__f_a_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe - var2.getSize().__f_x_a83dd0ccbffe,
               this.__f_a_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe
            );
         }
      }

      if (((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_a_5dbdf132d746().__m_a_aae029aa0a82()
         && !(var2 = ((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_a_5dbdf132d746().__m_a_d53209c12465()).isDisposed()) {
         var2.setLocation(
            this.__f_a_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe + this.__f_a_8df0051b6e74.getSize().__f_x_a83dd0ccbffe,
            this.__f_a_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe
         );
      }

      if (((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_a_1f3c2260e7c6().__m_a_aae029aa0a82()
         && !(var2 = ((Recovered_a484ab02a16b)Emulator.getEmulator()).__m_a_1f3c2260e7c6().__m_a_d53209c12465()).isDisposed()) {
         var2.setLocation(
            this.__f_a_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe + this.__f_a_8df0051b6e74.getSize().__f_x_a83dd0ccbffe,
            this.__f_a_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe
         );
      }
   }

   public final void controlResized(ControlEvent var1) {
      this.controlMoved(var1);
   }

   public final void startVibra(long var1) {
      if (Recovered_b68981c32a9a.__f_a_bbeebd879e1d) {
         this.__f_e_6da43b944e49 = var1;
         if (this.__f_e_6da43b944e49 == 0L) {
            this.stopVibra();
         } else if (this.__f_a_dc9c66832b28 == null) {
            this.__f_a_dc9c66832b28 = new Recovered_a9927e6ba546(this);
            new Thread(this.__f_a_dc9c66832b28).start();
         } else {
            this.__f_f_6da43b944e49 = System.currentTimeMillis();
         }
      }
   }

   public final void stopVibra() {
      if (this.__f_a_dc9c66832b28 != null) {
         this.__f_a_dc9c66832b28.__f_a_bbeebd879e1d = true;
      }
   }

   private void __m_m_da8c82d5d403() {
      Transfer[] var1 = new Transfer[]{FileTransfer.getInstance()};
      DropTarget var2;
      (var2 = new DropTarget(this.__f_a_b6c0a81146ab, 19)).setTransfer(var1);
      var2.addDropListener(new Recovered_41b793e49fc6(this));
   }

   public final ICaret getCaret() {
      return this.__f_a_e52602bd2a02;
   }

   static String __m_a_54986d824443(Recovered_c1aea3247ce9 var0) {
      return var0.__f_a_388008bbb2ba;
   }

   static CLabel __m_a_4423563e4fa9(Recovered_c1aea3247ce9 var0) {
      return var0.__f_a_3dc966a7ee27;
   }

   static String __m_b_54986d824443(Recovered_c1aea3247ce9 var0) {
      return var0.__f_b_388008bbb2ba;
   }

   static CLabel __m_b_4423563e4fa9(Recovered_c1aea3247ce9 var0) {
      return var0.__f_b_3dc966a7ee27;
   }

   static int __m_a_e8258d19c621(Recovered_c1aea3247ce9 var0) {
      return var0.__f_i_a83dd0ccbffe;
   }

   static boolean[] __m_a_a6c24dd87667(Recovered_c1aea3247ce9 var0) {
      return var0.__f_a_e14809761c78;
   }

   static int __m_a_3620c6518a3b(Recovered_c1aea3247ce9 var0, int var1) {
      return var0.__f_j_a83dd0ccbffe = var1;
   }

   static long __m_a_2fd290e33727(Recovered_c1aea3247ce9 var0, long var1) {
      return var0.__f_f_6da43b944e49 = var1;
   }

   static long __m_a_b9ac71838126(Recovered_c1aea3247ce9 var0) {
      return var0.__f_f_6da43b944e49;
   }

   static long __m_b_b9ac71838126(Recovered_c1aea3247ce9 var0) {
      return var0.__f_e_6da43b944e49;
   }

   static Recovered_a9927e6ba546 __m_a_646015f0d6e7(Recovered_c1aea3247ce9 var0, Recovered_a9927e6ba546 var1) {
      return var0.__f_a_dc9c66832b28 = var1;
   }

   static Shell __m_a_2bdb887f4c94(Recovered_c1aea3247ce9 var0) {
      return var0.__f_a_8df0051b6e74;
   }
}
