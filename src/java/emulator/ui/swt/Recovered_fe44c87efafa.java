package emulator.ui.swt;

import emulator.Emulator;
import emulator.Recovered_62252cc3694f;
import emulator.Recovered_76e5a2c81f30;
import emulator.Recovered_a85676b0b1eb;
import emulator.Recovered_b68981c32a9a;
import emulator.Recovered_b756dad47687;
import emulator.graphics2D.IFont;
import emulator.graphics2D.IGraphics2D;
import emulator.graphics2D.IImage;
import emulator.graphics2D.awt.Recovered_c2c3c06a1c15;
import emulator.graphics2D.swt.Recovered_7c92f44e8ffa;
import emulator.ui.IProperty;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.Authenticator;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Properties;
import java.util.SortedMap;
import org.eclipse.swt.SWT;
import org.eclipse.swt.custom.CLabel;
import org.eclipse.swt.custom.CTabFolder;
import org.eclipse.swt.custom.CTabItem;
import org.eclipse.swt.graphics.FontData;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Rectangle;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Canvas;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Group;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.MessageBox;
import org.eclipse.swt.widgets.Scale;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Spinner;
import org.eclipse.swt.widgets.Table;
import org.eclipse.swt.widgets.TableColumn;
import org.eclipse.swt.widgets.TableItem;
import org.eclipse.swt.widgets.Text;

public final class Recovered_fe44c87efafa implements IProperty {
   private static Display __f_a_7d787484605e;
   private Shell __f_a_8df0051b6e74 = null;
   private Combo __f_a_71a78b07932d = null;
   private CLabel __f_a_3dc966a7ee27 = null;
   private CLabel __f_b_3dc966a7ee27 = null;
   private Combo __f_b_71a78b07932d = null;
   private CLabel __f_c_3dc966a7ee27 = null;
   private Group __f_a_b5b0a2dd913a = null;
   private Text __f_a_1431d97e48ad = null;
   private Button __f_a_d1465aa3761e = null;
   private CLabel __f_d_3dc966a7ee27 = null;
   private Text __f_b_1431d97e48ad = null;
   private CLabel __f_e_3dc966a7ee27 = null;
   private Text __f_c_1431d97e48ad = null;
   private CLabel __f_f_3dc966a7ee27 = null;
   private Text __f_d_1431d97e48ad = null;
   private CLabel __f_g_3dc966a7ee27 = null;
   private Text __f_e_1431d97e48ad = null;
   private CLabel __f_h_3dc966a7ee27 = null;
   private Text __f_f_1431d97e48ad = null;
   private CLabel __f_i_3dc966a7ee27 = null;
   private Text __f_g_1431d97e48ad = null;
   private CLabel __f_j_3dc966a7ee27 = null;
   private Text __f_h_1431d97e48ad = null;
   private CLabel __f_k_3dc966a7ee27 = null;
   private Text __f_i_1431d97e48ad = null;
   private CLabel __f_l_3dc966a7ee27 = null;
   private Text __f_j_1431d97e48ad = null;
   private Composite __f_a_7641f0938bdc = null;
   private Button __f_b_d1465aa3761e = null;
   private Button __f_c_d1465aa3761e = null;
   private Scale __f_a_f3c76cdb1144 = null;
   private CLabel __f_m_3dc966a7ee27 = null;
   private CTabFolder __f_a_9e1a1b1c14f3 = null;
   private Composite __f_b_7641f0938bdc = null;
   private Composite __f_c_7641f0938bdc = null;
   private CLabel __f_n_3dc966a7ee27 = null;
   private Text __f_k_1431d97e48ad = null;
   private CLabel __f_o_3dc966a7ee27 = null;
   private Text __f_l_1431d97e48ad = null;
   private CLabel __f_p_3dc966a7ee27 = null;
   private Text __f_m_1431d97e48ad = null;
   private CLabel __f_q_3dc966a7ee27 = null;
   private Text __f_n_1431d97e48ad = null;
   private CLabel __f_r_3dc966a7ee27 = null;
   private Text __f_o_1431d97e48ad = null;
   private CLabel __f_s_3dc966a7ee27 = null;
   private Text __f_p_1431d97e48ad = null;
   private CLabel __f_t_3dc966a7ee27 = null;
   private Text __f_q_1431d97e48ad = null;
   private CLabel __f_u_3dc966a7ee27 = null;
   private Text __f_r_1431d97e48ad = null;
   private CLabel __f_v_3dc966a7ee27 = null;
   private Text __f_s_1431d97e48ad = null;
   private CLabel __f_w_3dc966a7ee27 = null;
   private Text __f_t_1431d97e48ad = null;
   private CLabel __f_x_3dc966a7ee27 = null;
   private Text __f_u_1431d97e48ad = null;
   private CLabel __f_y_3dc966a7ee27 = null;
   private Text __f_v_1431d97e48ad = null;
   private CLabel __f_z_3dc966a7ee27 = null;
   private Text __f_w_1431d97e48ad = null;
   private CLabel __f_A_3dc966a7ee27 = null;
   private Text __f_x_1431d97e48ad = null;
   private CLabel __f_B_3dc966a7ee27 = null;
   private Text __f_y_1431d97e48ad = null;
   private CLabel __f_C_3dc966a7ee27 = null;
   private Text __f_z_1431d97e48ad = null;
   private CLabel __f_D_3dc966a7ee27 = null;
   private Text __f_A_1431d97e48ad = null;
   private CLabel __f_E_3dc966a7ee27 = null;
   private Text __f_B_1431d97e48ad = null;
   private CLabel __f_F_3dc966a7ee27 = null;
   private Text __f_C_1431d97e48ad = null;
   private Button __f_d_d1465aa3761e = null;
   private Button __f_e_d1465aa3761e = null;
   private Button __f_f_d1465aa3761e = null;
   private Button __f_g_d1465aa3761e = null;
   private Button __f_h_d1465aa3761e = null;
   private Composite __f_d_7641f0938bdc = null;
   private Composite __f_e_7641f0938bdc = null;
   private Group __f_b_b5b0a2dd913a = null;
   private Group __f_c_b5b0a2dd913a = null;
   private Button __f_i_d1465aa3761e = null;
   private Button __f_j_d1465aa3761e = null;
   private Button __f_k_d1465aa3761e = null;
   private Button __f_l_d1465aa3761e = null;
   private Button __f_m_d1465aa3761e = null;
   private Button __f_n_d1465aa3761e = null;
   private Button __f_o_d1465aa3761e = null;
   private Button __f_p_d1465aa3761e = null;
   private Composite __f_f_7641f0938bdc = null;
   private CLabel __f_G_3dc966a7ee27 = null;
   private Combo __f_c_71a78b07932d = null;
   private CLabel __f_H_3dc966a7ee27 = null;
   private Spinner __f_a_b311124cfedf = null;
   private Canvas __f_a_b6c0a81146ab = null;
   private CLabel __f_I_3dc966a7ee27 = null;
   private Spinner __f_b_b311124cfedf = null;
   private Canvas __f_b_b6c0a81146ab = null;
   private CLabel __f_J_3dc966a7ee27 = null;
   private Spinner __f_c_b311124cfedf = null;
   private Canvas __f_c_b6c0a81146ab = null;
   private CLabel __f_K_3dc966a7ee27 = null;
   private Text __f_D_1431d97e48ad = null;
   private String __f_a_388008bbb2ba;
   private String __f_b_388008bbb2ba;
   private String __f_c_388008bbb2ba;
   private String __f_d_388008bbb2ba;
   private String __f_e_388008bbb2ba;
   private String __f_f_388008bbb2ba;
   private String __f_g_388008bbb2ba;
   private String __f_h_388008bbb2ba;
   private String __f_i_388008bbb2ba;
   private String __f_j_388008bbb2ba;
   private String __f_k_388008bbb2ba;
   private String __f_l_388008bbb2ba;
   private int __f_a_a83dd0ccbffe;
   private int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;
   private CLabel __f_L_3dc966a7ee27 = null;
   private Combo __f_d_71a78b07932d = null;
   private Button __f_q_d1465aa3761e = null;
   private static String[] __f_a_0447afade992 = new String[19];
   private IImage __f_a_bcd551e8aabd;
   private IImage __f_b_bcd551e8aabd;
   private IImage __f_c_bcd551e8aabd;
   private Composite __f_g_7641f0938bdc = null;
   private Table __f_a_d52a063246c0 = null;
   private CLabel __f_M_3dc966a7ee27 = null;
   private Button __f_r_d1465aa3761e = null;
   private Button __f_s_d1465aa3761e = null;
   private Composite __f_h_7641f0938bdc = null;
   private Group __f_d_b5b0a2dd913a = null;
   private CLabel __f_N_3dc966a7ee27 = null;
   private Combo __f_e_71a78b07932d = null;
   private CLabel __f_O_3dc966a7ee27 = null;
   private Text __f_E_1431d97e48ad = null;
   private CLabel __f_P_3dc966a7ee27 = null;
   private CLabel __f_Q_3dc966a7ee27 = null;
   private Text __f_F_1431d97e48ad = null;
   private CLabel __f_R_3dc966a7ee27 = null;
   private Text __f_G_1431d97e48ad = null;
   private CLabel __f_S_3dc966a7ee27 = null;
   private Text __f_H_1431d97e48ad = null;
   private CLabel __f_T_3dc966a7ee27 = null;
   private Text __f_I_1431d97e48ad = null;
   private Button __f_t_d1465aa3761e = null;
   private String interfaceLanguage = "default";
   private Combo interfaceLanguageCombo;

   public Recovered_fe44c87efafa() {
      this.loadProperties();
      this.__m_D_da8c82d5d403();
   }

   public final void __m_a_819a5dfc021f(Shell var1) {
      __f_a_7d787484605e = var1.getDisplay();
      this.__m_b_819a5dfc021f(var1);
      this.__f_a_8df0051b6e74.pack();
      this.__f_a_8df0051b6e74.setSize(320, this.__f_a_8df0051b6e74.getSize().__f_y_a83dd0ccbffe);
      this.__f_a_8df0051b6e74
         .setLocation(
            var1.getLocation().__f_x_a83dd0ccbffe + (var1.getSize().__f_x_a83dd0ccbffe - this.__f_a_8df0051b6e74.getSize().__f_x_a83dd0ccbffe >> 1),
            var1.getLocation().__f_y_a83dd0ccbffe + (var1.getSize().__f_y_a83dd0ccbffe - this.__f_a_8df0051b6e74.getSize().__f_y_a83dd0ccbffe >> 1)
         );
      this.__f_a_8df0051b6e74.open();

      while(!this.__f_a_8df0051b6e74.isDisposed()) {
         if (!__f_a_7d787484605e.readAndDispatch()) {
            __f_a_7d787484605e.sleep();
         }
      }

      this.__f_a_bcd551e8aabd = null;
      this.__f_b_bcd551e8aabd = null;
      this.__f_c_bcd551e8aabd = null;
   }

   public final void resetDeviceName() {
      this.__f_a_388008bbb2ba = Emulator.deviceName;
   }

   public final String getDefaultFontName() {
      return this.__f_b_388008bbb2ba;
   }

   public final int getFontSmallSize() {
      return this.__f_a_a83dd0ccbffe;
   }

   public final int getFontMediumSize() {
      return this.__f_b_a83dd0ccbffe;
   }

   public final int getFontLargeSize() {
      return this.__f_c_a83dd0ccbffe;
   }

   public final void setDefaultFontName(String var1) {
      this.__f_b_388008bbb2ba = var1;
   }

   public final void setFontSmallSize(int var1) {
      this.__f_a_a83dd0ccbffe = var1;
   }

   public final void getFontMediumSize(int var1) {
      this.__f_b_a83dd0ccbffe = var1;
   }

   public final void getFontLargeSize(int var1) {
      this.__f_c_a83dd0ccbffe = var1;
   }

   private String __m_a_0e30dfc96608() {
      return this.__f_a_388008bbb2ba + "_" + this.__f_d_388008bbb2ba + "x" + this.__f_e_388008bbb2ba;
   }

   public final String getRmsFolderPath() {
      String var1;
      label32: {
         var1 = this.__f_c_388008bbb2ba;
         StringBuffer var10000;
         String var10001;
         if (this.__f_c_388008bbb2ba.startsWith(".")) {
            var10000 = new StringBuffer().append(Emulator.getAbsolutePath());
            var10001 = var1.substring(1);
         } else {
            if (!var1.startsWith("/") && !var1.startsWith("\\")) {
               break label32;
            }

            var10000 = new StringBuffer().append(Emulator.getAbsolutePath());
            var10001 = var1;
         }

         var1 = var10000.append(var10001).toString();
      }

      File var2;
      if (!(var2 = new File(var1)).exists() || !var2.isDirectory()) {
         var2.mkdirs();
      }

      var1 = var1 + "\\" + this.__m_a_0e30dfc96608();
      if (!(var2 = new File(var1)).exists() || !var2.isDirectory()) {
         var2.mkdirs();
      }

      return var1 + "\\";
   }

   public final void setCustomProperties() {
      if (this.__f_a_388008bbb2ba.equalsIgnoreCase(Emulator.deviceName)) {
         Recovered_62252cc3694f.__m_a_0b9788481fd8("SCREEN_WIDTH", this.__f_d_388008bbb2ba);
         Recovered_62252cc3694f.__m_a_0b9788481fd8("SCREEN_HEIGHT", this.__f_e_388008bbb2ba);
         Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_S1", this.__f_f_388008bbb2ba);
         Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_S2", this.__f_g_388008bbb2ba);
         Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_FIRE", this.__f_h_388008bbb2ba);
         Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_UP", this.__f_i_388008bbb2ba);
         Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_DOWN", this.__f_j_388008bbb2ba);
         Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_LEFT", this.__f_k_388008bbb2ba);
         Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_RIGHT", this.__f_l_388008bbb2ba);
         Recovered_62252cc3694f.__m_a_da8c82d5d403();
      }
   }

   public final void updateCustomProperties() {
      this.__f_d_388008bbb2ba = Recovered_62252cc3694f.__m_a_7b622a9996ce("SCREEN_WIDTH");
      this.__f_e_388008bbb2ba = Recovered_62252cc3694f.__m_a_7b622a9996ce("SCREEN_HEIGHT");
      this.__f_f_388008bbb2ba = Recovered_62252cc3694f.__m_a_7b622a9996ce("KEY_S1");
      this.__f_g_388008bbb2ba = Recovered_62252cc3694f.__m_a_7b622a9996ce("KEY_S2");
      this.__f_h_388008bbb2ba = Recovered_62252cc3694f.__m_a_7b622a9996ce("KEY_FIRE");
      this.__f_i_388008bbb2ba = Recovered_62252cc3694f.__m_a_7b622a9996ce("KEY_UP");
      this.__f_j_388008bbb2ba = Recovered_62252cc3694f.__m_a_7b622a9996ce("KEY_DOWN");
      this.__f_k_388008bbb2ba = Recovered_62252cc3694f.__m_a_7b622a9996ce("KEY_LEFT");
      this.__f_l_388008bbb2ba = Recovered_62252cc3694f.__m_a_7b622a9996ce("KEY_RIGHT");
   }

   public final void loadProperties() {
      try {
         FileInputStream var1 = new FileInputStream(Emulator.getAbsolutePath() + "/property.txt");
         Properties var6;
         (var6 = new Properties()).load(var1);
         this.interfaceLanguage = var6.getProperty("InterfaceLanguage", "default");
         Emulator.deviceName = this.__f_a_388008bbb2ba = var6.getProperty("Device", "SonyEricssonK800");
         this.__f_b_388008bbb2ba = var6.getProperty("DefaultFont", "System");
         this.__f_c_388008bbb2ba = var6.getProperty("RMSFolder", "/rms");
         this.__f_a_a83dd0ccbffe = Integer.parseInt(var6.getProperty("FontSmallSize", String.valueOf(12)));
         this.__f_b_a83dd0ccbffe = Integer.parseInt(var6.getProperty("FontMediumSize", String.valueOf(14)));
         this.__f_c_a83dd0ccbffe = Integer.parseInt(var6.getProperty("FontLargeSize", String.valueOf(16)));
         this.__f_d_388008bbb2ba = var6.getProperty("SCREEN_WIDTH", "240");
         this.__f_e_388008bbb2ba = var6.getProperty("SCREEN_HEIGHT", "320");
         this.__f_f_388008bbb2ba = var6.getProperty("KEY_LSOFT", "-6");
         this.__f_g_388008bbb2ba = var6.getProperty("KEY_RSOFT", "-7");
         this.__f_h_388008bbb2ba = var6.getProperty("KEY_FIRE", "-5");
         this.__f_i_388008bbb2ba = var6.getProperty("KEY_UP", "-1");
         this.__f_j_388008bbb2ba = var6.getProperty("KEY_DOWN", "-2");
         this.__f_k_388008bbb2ba = var6.getProperty("KEY_LEFT", "-3");
         this.__f_l_388008bbb2ba = var6.getProperty("KEY_RIGHT", "-4");
         Recovered_b68981c32a9a.__f_b_a83dd0ccbffe = var6.getProperty("3D_Graphics_Enginge", "LWJ").equalsIgnoreCase("WGL") ? 0 : 1;
         Recovered_b68981c32a9a.__f_a_a83dd0ccbffe = var6.getProperty("2D_Graphics_Enginge", "AWT").equalsIgnoreCase("SWT") ? 0 : 1;
         Recovered_b68981c32a9a.__f_d_bbeebd879e1d = Boolean.valueOf(var6.getProperty("AlwaysOnTop", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_c_a83dd0ccbffe = Integer.parseInt(var6.getProperty("CanvasScale", String.valueOf(100)));
         if (Recovered_b68981c32a9a.__f_c_a83dd0ccbffe < 100 || Recovered_b68981c32a9a.__f_c_a83dd0ccbffe % 50 != 0) {
            Recovered_b68981c32a9a.__f_c_a83dd0ccbffe = 100;
         }

         Recovered_b68981c32a9a.__f_d_a83dd0ccbffe = Integer.parseInt(var6.getProperty("FrameRate", String.valueOf(30)));
         String var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_NUM_0"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(0, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_NUM_1"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(1, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_NUM_2"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(2, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_NUM_3"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(3, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_NUM_4"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(4, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_NUM_5"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(5, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_NUM_6"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(6, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_NUM_7"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(7, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_NUM_8"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(8, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_NUM_9"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(9, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_STAR"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(10, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_POUND"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(11, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_UP"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(12, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_DOWN"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(13, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_LEFT"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(14, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_RIGHT"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(15, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_MIDDLE"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(16, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_LSOFT"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(17, var3);
         var3 = Recovered_a85676b0b1eb.__m_b_7b622a9996ce(var6.getProperty("MAP_KEY_RSOFT"));
         Recovered_a85676b0b1eb.__m_a_47b608bee6b9(18, var3);
         Recovered_b68981c32a9a.__f_e_bbeebd879e1d = Boolean.valueOf(var6.getProperty("EnableKeyCache", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_a_bbeebd879e1d = Boolean.valueOf(var6.getProperty("EnableVibration", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_b_bbeebd879e1d = Boolean.valueOf(var6.getProperty("EnableKeyRepeat", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_c_bbeebd879e1d = Boolean.valueOf(var6.getProperty("IgnoreFullScreenMode", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_f_bbeebd879e1d = Boolean.valueOf(var6.getProperty("AssociateWithJar", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_g_bbeebd879e1d = Boolean.valueOf(var6.getProperty("RightClickMenu", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_k_bbeebd879e1d = Boolean.valueOf(var6.getProperty("XRayOverLapScreen", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_l_bbeebd879e1d = Boolean.valueOf(var6.getProperty("XRayShowClipBorder", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_h_bbeebd879e1d = Boolean.valueOf(var6.getProperty("InfoColorHex", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_i_bbeebd879e1d = Boolean.valueOf(var6.getProperty("RecordReleasedImg", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_m_bbeebd879e1d = Boolean.valueOf(var6.getProperty("AutoGenJad", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_o_bbeebd879e1d = Boolean.valueOf(var6.getProperty("EnableNewTrack", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_n_bbeebd879e1d = Boolean.valueOf(var6.getProperty("EnableMethodTrack", "false")).booleanValue();
         Recovered_b68981c32a9a.__f_p_bbeebd879e1d = Recovered_b68981c32a9a.__f_o_bbeebd879e1d || Recovered_b68981c32a9a.__f_n_bbeebd879e1d;
         Recovered_c1aea3247ce9.__f_a_a83dd0ccbffe = Integer.parseInt(var6.getProperty("LocationX", "-1"));
         Recovered_c1aea3247ce9.__f_b_a83dd0ccbffe = Integer.parseInt(var6.getProperty("LocationY", "-1"));
         Recovered_b68981c32a9a.__f_a_388008bbb2ba = var6.getProperty("FileEncoding", "ISO-8859-1");
         Recovered_b68981c32a9a.__f_r_bbeebd879e1d = Boolean.valueOf(var6.getProperty("RecordKeys", "false")).booleanValue();

         for(int var4 = 0; var4 < 5; ++var4) {
            Recovered_b68981c32a9a.__f_a_0447afade992[var4] = var6.getProperty("MRUList" + var4, "");
         }

         Recovered_b68981c32a9a.__f_g_a83dd0ccbffe = Integer.parseInt(var6.getProperty("ProxyType", "0"));
         if (Recovered_b68981c32a9a.__f_g_a83dd0ccbffe < 0 || Recovered_b68981c32a9a.__f_g_a83dd0ccbffe > 2) {
            Recovered_b68981c32a9a.__f_g_a83dd0ccbffe = 0;
         }

         Recovered_b68981c32a9a.__f_c_388008bbb2ba = var6.getProperty("ProxyHost", "");
         Recovered_b68981c32a9a.__f_d_388008bbb2ba = var6.getProperty("ProxyPort", "");
         Recovered_b68981c32a9a.__f_f_388008bbb2ba = var6.getProperty("ProxyUsername", "");
         Recovered_b68981c32a9a.__f_g_388008bbb2ba = var6.getProperty("ProxyPassword", "");
         Recovered_b68981c32a9a.__f_e_388008bbb2ba = var6.getProperty("ProxyDomain", "");
         var1.close();
      } catch (Exception var5) {
         this.__f_a_388008bbb2ba = "SonyEricssonK800";
         this.__f_b_388008bbb2ba = "System";
         this.__f_c_388008bbb2ba = "/rms";
         this.__f_d_388008bbb2ba = "240";
         this.__f_e_388008bbb2ba = "320";
         this.__f_f_388008bbb2ba = "-6";
         this.__f_g_388008bbb2ba = "-7";
         this.__f_h_388008bbb2ba = "-5";
         this.__f_i_388008bbb2ba = "-1";
         this.__f_j_388008bbb2ba = "-2";
         this.__f_k_388008bbb2ba = "-3";
         this.__f_l_388008bbb2ba = "-4";
         Recovered_c1aea3247ce9.__f_a_a83dd0ccbffe = -1;
         Recovered_c1aea3247ce9.__f_b_a83dd0ccbffe = -1;
         Recovered_b68981c32a9a.__f_a_388008bbb2ba = "ISO-8859-1";
         Recovered_b68981c32a9a.__f_m_bbeebd879e1d = false;
         Recovered_b68981c32a9a.__f_o_bbeebd879e1d = false;
         Recovered_b68981c32a9a.__f_n_bbeebd879e1d = false;
         this.__f_a_a83dd0ccbffe = 12;
         this.__f_b_a83dd0ccbffe = 14;
         this.__f_c_a83dd0ccbffe = 16;

         for(int var2 = 0; var2 < 5; ++var2) {
            Recovered_b68981c32a9a.__f_a_0447afade992[var2] = "";
         }

         Recovered_b68981c32a9a.__f_g_a83dd0ccbffe = 0;
         Recovered_b68981c32a9a.__f_c_388008bbb2ba = "";
         Recovered_b68981c32a9a.__f_d_388008bbb2ba = "";
         Recovered_b68981c32a9a.__f_f_388008bbb2ba = "";
         Recovered_b68981c32a9a.__f_g_388008bbb2ba = "";
         Recovered_b68981c32a9a.__f_e_388008bbb2ba = "";
      }
   }

   public final void saveProperties() {
      try {
         FileOutputStream var1 = new FileOutputStream(Emulator.getAbsolutePath() + "/property.txt");
         Recovered_228d7ea8c83a var2;
         (var2 = new Recovered_228d7ea8c83a(this, null)).setProperty("Device", this.__f_a_388008bbb2ba);
         var2.setProperty("DefaultFont", this.__f_b_388008bbb2ba);
         var2.setProperty("InterfaceLanguage", this.interfaceLanguage);
         var2.setProperty("RMSFolder", this.__f_c_388008bbb2ba);
         var2.setProperty("FontSmallSize", String.valueOf(this.__f_a_a83dd0ccbffe));
         var2.setProperty("FontMediumSize", String.valueOf(this.__f_b_a83dd0ccbffe));
         var2.setProperty("FontLargeSize", String.valueOf(this.__f_c_a83dd0ccbffe));
         var2.setProperty("SCREEN_WIDTH", this.__f_d_388008bbb2ba);
         var2.setProperty("SCREEN_HEIGHT", this.__f_e_388008bbb2ba);
         var2.setProperty("KEY_LSOFT", this.__f_f_388008bbb2ba);
         var2.setProperty("KEY_RSOFT", this.__f_g_388008bbb2ba);
         var2.setProperty("KEY_FIRE", this.__f_h_388008bbb2ba);
         var2.setProperty("KEY_UP", this.__f_i_388008bbb2ba);
         var2.setProperty("KEY_DOWN", this.__f_j_388008bbb2ba);
         var2.setProperty("KEY_LEFT", this.__f_k_388008bbb2ba);
         var2.setProperty("KEY_RIGHT", this.__f_l_388008bbb2ba);
         var2.setProperty("2D_Graphics_Enginge", Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0 ? "SWT" : "AWT");
         var2.setProperty("AlwaysOnTop", String.valueOf(Recovered_b68981c32a9a.__f_d_bbeebd879e1d));
         var2.setProperty("CanvasScale", String.valueOf(Recovered_b68981c32a9a.__f_c_a83dd0ccbffe));
         var2.setProperty("FrameRate", String.valueOf(Recovered_b68981c32a9a.__f_d_a83dd0ccbffe));
         var2.setProperty("3D_Graphics_Enginge", Recovered_b68981c32a9a.__f_b_a83dd0ccbffe == 0 ? "WGL" : "LWJ");
         var2.setProperty("MAP_KEY_NUM_0", Recovered_a85676b0b1eb.__m_a_b52d34d97136(0));
         var2.setProperty("MAP_KEY_NUM_1", Recovered_a85676b0b1eb.__m_a_b52d34d97136(1));
         var2.setProperty("MAP_KEY_NUM_2", Recovered_a85676b0b1eb.__m_a_b52d34d97136(2));
         var2.setProperty("MAP_KEY_NUM_3", Recovered_a85676b0b1eb.__m_a_b52d34d97136(3));
         var2.setProperty("MAP_KEY_NUM_4", Recovered_a85676b0b1eb.__m_a_b52d34d97136(4));
         var2.setProperty("MAP_KEY_NUM_5", Recovered_a85676b0b1eb.__m_a_b52d34d97136(5));
         var2.setProperty("MAP_KEY_NUM_6", Recovered_a85676b0b1eb.__m_a_b52d34d97136(6));
         var2.setProperty("MAP_KEY_NUM_7", Recovered_a85676b0b1eb.__m_a_b52d34d97136(7));
         var2.setProperty("MAP_KEY_NUM_8", Recovered_a85676b0b1eb.__m_a_b52d34d97136(8));
         var2.setProperty("MAP_KEY_NUM_9", Recovered_a85676b0b1eb.__m_a_b52d34d97136(9));
         var2.setProperty("MAP_KEY_STAR", Recovered_a85676b0b1eb.__m_a_b52d34d97136(10));
         var2.setProperty("MAP_KEY_POUND", Recovered_a85676b0b1eb.__m_a_b52d34d97136(11));
         var2.setProperty("MAP_KEY_UP", Recovered_a85676b0b1eb.__m_a_b52d34d97136(12));
         var2.setProperty("MAP_KEY_DOWN", Recovered_a85676b0b1eb.__m_a_b52d34d97136(13));
         var2.setProperty("MAP_KEY_LEFT", Recovered_a85676b0b1eb.__m_a_b52d34d97136(14));
         var2.setProperty("MAP_KEY_RIGHT", Recovered_a85676b0b1eb.__m_a_b52d34d97136(15));
         var2.setProperty("MAP_KEY_MIDDLE", Recovered_a85676b0b1eb.__m_a_b52d34d97136(16));
         var2.setProperty("MAP_KEY_LSOFT", Recovered_a85676b0b1eb.__m_a_b52d34d97136(17));
         var2.setProperty("MAP_KEY_RSOFT", Recovered_a85676b0b1eb.__m_a_b52d34d97136(18));
         var2.setProperty("EnableKeyCache", String.valueOf(Recovered_b68981c32a9a.__f_e_bbeebd879e1d));
         var2.setProperty("EnableVibration", String.valueOf(Recovered_b68981c32a9a.__f_a_bbeebd879e1d));
         var2.setProperty("EnableKeyRepeat", String.valueOf(Recovered_b68981c32a9a.__f_b_bbeebd879e1d));
         var2.setProperty("IgnoreFullScreenMode", String.valueOf(Recovered_b68981c32a9a.__f_c_bbeebd879e1d));
         var2.setProperty("AssociateWithJar", String.valueOf(Recovered_b68981c32a9a.__f_f_bbeebd879e1d));
         var2.setProperty("RightClickMenu", String.valueOf(Recovered_b68981c32a9a.__f_g_bbeebd879e1d));
         var2.setProperty("XRayOverLapScreen", String.valueOf(Recovered_b68981c32a9a.__f_k_bbeebd879e1d));
         var2.setProperty("XRayShowClipBorder", String.valueOf(Recovered_b68981c32a9a.__f_l_bbeebd879e1d));
         var2.setProperty("InfoColorHex", String.valueOf(Recovered_b68981c32a9a.__f_h_bbeebd879e1d));
         var2.setProperty("RecordReleasedImg", String.valueOf(Recovered_b68981c32a9a.__f_i_bbeebd879e1d));
         var2.setProperty("AutoGenJad", String.valueOf(Recovered_b68981c32a9a.__f_m_bbeebd879e1d));
         var2.setProperty("EnableNewTrack", String.valueOf(Recovered_b68981c32a9a.__f_o_bbeebd879e1d));
         var2.setProperty("EnableMethodTrack", String.valueOf(Recovered_b68981c32a9a.__f_n_bbeebd879e1d));
         var2.setProperty("LocationX", String.valueOf(Recovered_c1aea3247ce9.__f_a_a83dd0ccbffe));
         var2.setProperty("LocationY", String.valueOf(Recovered_c1aea3247ce9.__f_b_a83dd0ccbffe));
         var2.setProperty("FileEncoding", Recovered_b68981c32a9a.__f_a_388008bbb2ba);
         var2.setProperty("RecordKeys", String.valueOf(Recovered_b68981c32a9a.__f_r_bbeebd879e1d));

         for(int var3 = 0; var3 < 5; ++var3) {
            var2.setProperty("MRUList" + var3, Recovered_b68981c32a9a.__f_a_0447afade992[var3]);
         }

         var2.setProperty("ProxyType", String.valueOf(Recovered_b68981c32a9a.__f_g_a83dd0ccbffe));
         var2.setProperty("ProxyHost", Recovered_b68981c32a9a.__f_c_388008bbb2ba);
         var2.setProperty("ProxyPort", Recovered_b68981c32a9a.__f_d_388008bbb2ba);
         var2.setProperty("ProxyUsername", Recovered_b68981c32a9a.__f_f_388008bbb2ba);
         var2.setProperty("ProxyPassword", Recovered_b68981c32a9a.__f_g_388008bbb2ba);
         var2.setProperty("ProxyDomain", Recovered_b68981c32a9a.__f_e_388008bbb2ba);
         var2.store(var1, "KEmulator properties");
         var1.close();
      } catch (Exception var4) {
      }
   }

   private void __m_a_da8c82d5d403() {
      String[] languageIds = (String[])this.interfaceLanguageCombo.getData("languageIds");
      this.interfaceLanguage = languageIds[this.interfaceLanguageCombo.getSelectionIndex()];
      Emulator.deviceName = this.__f_a_388008bbb2ba = this.__f_a_71a78b07932d.getText().trim();
      Recovered_62252cc3694f.__f_a_ef2eb5a644e8 = Recovered_62252cc3694f.__m_a_65db1e5f7ae0(Emulator.deviceName);
      this.__f_b_388008bbb2ba = this.__f_c_71a78b07932d.getText().trim();
      this.__f_c_388008bbb2ba = this.__f_a_1431d97e48ad.getText().trim();
      Recovered_b68981c32a9a.__f_a_388008bbb2ba = this.__f_b_71a78b07932d.getText().trim();
      this.__f_a_a83dd0ccbffe = this.__f_c_b311124cfedf.getSelection();
      this.__f_b_a83dd0ccbffe = this.__f_b_b311124cfedf.getSelection();
      this.__f_c_a83dd0ccbffe = this.__f_a_b311124cfedf.getSelection();
      this.__f_d_388008bbb2ba = this.__f_b_1431d97e48ad.getText().trim();
      this.__f_e_388008bbb2ba = this.__f_c_1431d97e48ad.getText().trim();
      this.__f_f_388008bbb2ba = this.__f_d_1431d97e48ad.getText().trim();
      this.__f_g_388008bbb2ba = this.__f_e_1431d97e48ad.getText().trim();
      this.__f_h_388008bbb2ba = this.__f_f_1431d97e48ad.getText().trim();
      this.__f_i_388008bbb2ba = this.__f_g_1431d97e48ad.getText().trim();
      this.__f_j_388008bbb2ba = this.__f_h_1431d97e48ad.getText().trim();
      this.__f_k_388008bbb2ba = this.__f_i_1431d97e48ad.getText().trim();
      this.__f_l_388008bbb2ba = this.__f_j_1431d97e48ad.getText().trim();
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(17, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[17]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(18, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[18]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(14, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[14]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(15, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[15]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(12, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[12]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(13, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[13]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(16, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[16]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(10, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[10]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(11, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[11]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(1, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[1]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(2, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[2]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(3, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[3]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(4, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[4]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(5, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[5]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(6, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[6]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(7, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[7]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(8, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[8]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(9, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[9]));
      Recovered_a85676b0b1eb.__m_a_47b608bee6b9(0, Recovered_a85676b0b1eb.__m_b_7b622a9996ce(__f_a_0447afade992[0]));
      Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_S1", this.__f_f_388008bbb2ba);
      Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_S2", this.__f_g_388008bbb2ba);
      Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_FIRE", this.__f_h_388008bbb2ba);
      Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_UP", this.__f_i_388008bbb2ba);
      Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_DOWN", this.__f_j_388008bbb2ba);
      Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_LEFT", this.__f_k_388008bbb2ba);
      Recovered_62252cc3694f.__m_a_0b9788481fd8("KEY_RIGHT", this.__f_l_388008bbb2ba);
      Recovered_62252cc3694f.__m_a_da8c82d5d403();
      Recovered_a85676b0b1eb.__m_a_da8c82d5d403();
      if (Recovered_b68981c32a9a.__f_e_bbeebd879e1d != this.__f_d_d1465aa3761e.getSelection()) {
         Recovered_a85676b0b1eb.__f_a_9cee2271f508.clear();
         Recovered_b68981c32a9a.__f_e_bbeebd879e1d = this.__f_d_d1465aa3761e.getSelection();
      }

      if (Recovered_b68981c32a9a.__f_a_bbeebd879e1d != this.__f_i_d1465aa3761e.getSelection()) {
         Recovered_b68981c32a9a.__f_a_bbeebd879e1d = this.__f_i_d1465aa3761e.getSelection();
         if (!Recovered_b68981c32a9a.__f_a_bbeebd879e1d) {
            Emulator.getEmulator().getScreen().stopVibra();
         }
      }

      if (Recovered_b68981c32a9a.__f_f_bbeebd879e1d != this.__f_l_d1465aa3761e.getSelection()) {
         Recovered_b68981c32a9a.__f_f_bbeebd879e1d = this.__f_l_d1465aa3761e.getSelection();
         __m_b_f633c984d8bb(Recovered_b68981c32a9a.__f_f_bbeebd879e1d);
      }

      if (Recovered_b68981c32a9a.__f_g_bbeebd879e1d != this.__f_m_d1465aa3761e.getSelection()) {
         Recovered_b68981c32a9a.__f_g_bbeebd879e1d = this.__f_m_d1465aa3761e.getSelection();
         __m_a_f633c984d8bb(Recovered_b68981c32a9a.__f_g_bbeebd879e1d);
      }

      Recovered_b68981c32a9a.__f_b_bbeebd879e1d = this.__f_j_d1465aa3761e.getSelection();
      Recovered_b68981c32a9a.__f_c_bbeebd879e1d = this.__f_k_d1465aa3761e.getSelection();
      Recovered_b68981c32a9a.__f_k_bbeebd879e1d = this.__f_n_d1465aa3761e.getSelection();
      Recovered_b68981c32a9a.__f_l_bbeebd879e1d = this.__f_o_d1465aa3761e.getSelection();
      Recovered_b68981c32a9a.__f_h_bbeebd879e1d = this.__f_p_d1465aa3761e.getSelection();
      Recovered_b68981c32a9a.__f_i_bbeebd879e1d = this.__f_e_d1465aa3761e.getSelection();
      Recovered_b68981c32a9a.__f_m_bbeebd879e1d = this.__f_f_d1465aa3761e.getSelection();
      Recovered_b68981c32a9a.__f_o_bbeebd879e1d = this.__f_g_d1465aa3761e.getSelection();
      Recovered_b68981c32a9a.__f_n_bbeebd879e1d = this.__f_h_d1465aa3761e.getSelection();
      Recovered_b68981c32a9a.__f_g_a83dd0ccbffe = this.__f_e_71a78b07932d.getSelectionIndex();
      Recovered_b68981c32a9a.__f_c_388008bbb2ba = this.__f_E_1431d97e48ad.getText().trim();
      Recovered_b68981c32a9a.__f_d_388008bbb2ba = this.__f_F_1431d97e48ad.getText().trim();
      Recovered_b68981c32a9a.__f_f_388008bbb2ba = this.__f_G_1431d97e48ad.getText().trim();
      Recovered_b68981c32a9a.__f_g_388008bbb2ba = this.__f_H_1431d97e48ad.getText();
      Recovered_b68981c32a9a.__f_e_388008bbb2ba = this.__f_I_1431d97e48ad.getText().trim();
      this.__m_D_da8c82d5d403();
   }

   private static void __m_a_f633c984d8bb(boolean var0) {
      try {
         if (!var0) {
            Emulator.unregRightMenu();
            return;
         }

         String var1 = Emulator.getAbsoluteFile();
         var1 = (var1.substring(0, var1.length() - 3) + "exe").replace('/', '\\');
         Emulator.regRightMenu("\"" + var1 + "\" \"%1\"");
      } catch (UnsatisfiedLinkError var3) {
         Emulator.getEmulator().getLogStream().println("+++ emulator.dll not loaded +++");
         return;
      } catch (Exception var4) {
      }
   }

   private static void __m_b_f633c984d8bb(boolean var0) {
      try {
         if (!var0) {
            Emulator.unregAssociateJar("KEmulator");
            return;
         }

         String var1 = Emulator.getAbsoluteFile();
         var1 = (var1.substring(0, var1.length() - 3) + "exe").replace('/', '\\');
         String var2 = "\"" + var1 + "\" \"%1\"";
         Emulator.regAssociateJar("KEmulator", var1 + ",0", var2);
      } catch (UnsatisfiedLinkError var3) {
         Emulator.getEmulator().getLogStream().println("+++ emulator.dll not loaded +++");
         return;
      } catch (Exception var4) {
      }
   }

   private void __m_b_819a5dfc021f(Shell var1) {
      this.__f_a_8df0051b6e74 = new Shell(var1, 67680);
      this.__f_a_8df0051b6e74.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_FRAME_TITLE", "Options & Properties"));
      this.__f_a_8df0051b6e74.setImage(new Image(Display.getCurrent(), this.getClass().getResourceAsStream("/res/icon")));
      GridLayout var2;
      (var2 = new GridLayout()).numColumns = 2;
      this.__f_a_8df0051b6e74.setLayout(var2);
      this.__m_g_da8c82d5d403();
      this.__m_f_da8c82d5d403();
   }

   private void __m_b_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.horizontalSpan = 2;
      var1.grabExcessHorizontalSpace = true;
      var1.grabExcessVerticalSpace = false;
      var1.verticalSpan = 1;
      var1.verticalAlignment = 2;
      this.__f_a_71a78b07932d = new Combo(this.__f_b_7641f0938bdc, 12);
      this.__f_a_71a78b07932d.setLayoutData(var1);
      Enumeration var2 = Recovered_62252cc3694f.__m_a_0cb1c7cd0396();

      while(var2.hasMoreElements()) {
         String var3 = (String)var2.nextElement();
         this.__f_a_71a78b07932d.add(var3);
         if (this.__f_a_388008bbb2ba.equalsIgnoreCase(var3)) {
            this.__f_a_71a78b07932d.setText(var3);
         }
      }

      this.__f_a_71a78b07932d.addModifyListener(new Recovered_38512ac5303f(this));
   }

   private void __m_c_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.horizontalSpan = 2;
      var1.grabExcessHorizontalSpace = true;
      var1.verticalAlignment = 2;
      this.__f_b_71a78b07932d = new Combo(this.__f_b_7641f0938bdc, 8);
      this.__f_b_71a78b07932d.setLayoutData(var1);
      SortedMap var2 = Charset.availableCharsets();
      ArrayList var3 = new ArrayList();
      Iterator var4 = var2.keySet().iterator();

      while(var4.hasNext()) {
         var3.add(var4.next());
      }

      Collections.sort(var3);
      String var5 = (String)var3.get(0);

      for(int var6 = 0; var6 < var3.size(); ++var6) {
         this.__f_b_71a78b07932d.add((String)var3.get(var6));
         if (Recovered_b68981c32a9a.__f_a_388008bbb2ba.equalsIgnoreCase((String)var3.get(var6))) {
            var5 = (String)var3.get(var6);
         }
      }

      Recovered_b68981c32a9a.__f_a_388008bbb2ba = var5;
      this.__f_b_71a78b07932d.setText(var5);
   }

   private void __m_d_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.grabExcessHorizontalSpace = true;
      var1.verticalAlignment = 2;
      GridData var2;
      (var2 = new GridData()).horizontalAlignment = 4;
      var2.grabExcessHorizontalSpace = true;
      var2.verticalAlignment = 2;
      GridData var3;
      (var3 = new GridData()).horizontalAlignment = 4;
      var3.grabExcessHorizontalSpace = true;
      var3.verticalAlignment = 2;
      GridData var4;
      (var4 = new GridData()).horizontalAlignment = 4;
      var4.grabExcessHorizontalSpace = true;
      var4.verticalAlignment = 2;
      GridData var5;
      (var5 = new GridData()).horizontalAlignment = 4;
      var5.grabExcessHorizontalSpace = true;
      var5.verticalAlignment = 2;
      GridData var6;
      (var6 = new GridData()).horizontalAlignment = 4;
      var6.grabExcessHorizontalSpace = true;
      var6.verticalAlignment = 2;
      GridData var7;
      (var7 = new GridData()).horizontalAlignment = 4;
      var7.grabExcessHorizontalSpace = true;
      var7.verticalAlignment = 2;
      GridData var8;
      (var8 = new GridData()).horizontalAlignment = 1;
      var8.verticalAlignment = 2;
      GridData var9;
      (var9 = new GridData()).horizontalAlignment = 1;
      var9.grabExcessHorizontalSpace = false;
      var9.verticalAlignment = 2;
      GridData var10;
      (var10 = new GridData()).horizontalAlignment = 4;
      var10.grabExcessHorizontalSpace = true;
      var10.verticalAlignment = 2;
      GridData var11;
      (var11 = new GridData()).horizontalAlignment = 4;
      var11.grabExcessHorizontalSpace = true;
      var11.verticalAlignment = 2;
      GridLayout var12;
      (var12 = new GridLayout()).numColumns = 4;
      var12.makeColumnsEqualWidth = false;
      var12.marginHeight = 10;
      var12.horizontalSpacing = 5;
      GridData var13;
      (var13 = new GridData()).horizontalAlignment = 4;
      var13.horizontalSpan = 3;
      var13.grabExcessHorizontalSpace = true;
      var13.grabExcessVerticalSpace = false;
      var13.heightHint = 140;
      var13.verticalAlignment = 4;
      this.__f_a_b5b0a2dd913a = new Group(this.__f_b_7641f0938bdc, 0);
      this.__f_a_b5b0a2dd913a.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_PROPERTIES", "Custom Properties"));
      this.__f_a_b5b0a2dd913a.setLayout(var12);
      this.__f_a_b5b0a2dd913a.setLayoutData(var13);
      this.__f_d_3dc966a7ee27 = new CLabel(this.__f_a_b5b0a2dd913a, 0);
      this.__f_d_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_SCREEN_WIDTH", "Screen Width:"));
      this.__f_d_3dc966a7ee27.setLayoutData(var9);
      this.__f_b_1431d97e48ad = new Text(this.__f_a_b5b0a2dd913a, 2048);
      this.__f_b_1431d97e48ad.setLayoutData(var11);
      this.__f_e_3dc966a7ee27 = new CLabel(this.__f_a_b5b0a2dd913a, 0);
      this.__f_e_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_SCREEN_HEIGHT", "Screen Height:"));
      this.__f_e_3dc966a7ee27.setLayoutData(var8);
      this.__f_c_1431d97e48ad = new Text(this.__f_a_b5b0a2dd913a, 2048);
      this.__f_c_1431d97e48ad.setLayoutData(var10);
      this.__f_f_3dc966a7ee27 = new CLabel(this.__f_a_b5b0a2dd913a, 0);
      this.__f_f_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_KEY_LSK", "Left Soft Key:"));
      this.__f_d_1431d97e48ad = new Text(this.__f_a_b5b0a2dd913a, 2048);
      this.__f_d_1431d97e48ad.setLayoutData(var7);
      this.__f_g_3dc966a7ee27 = new CLabel(this.__f_a_b5b0a2dd913a, 0);
      this.__f_g_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_KEY_RSK", "Right Soft Key:"));
      this.__f_e_1431d97e48ad = new Text(this.__f_a_b5b0a2dd913a, 2048);
      this.__f_e_1431d97e48ad.setLayoutData(var6);
      this.__f_h_3dc966a7ee27 = new CLabel(this.__f_a_b5b0a2dd913a, 0);
      this.__f_h_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_KEY_MIDDLE", "Fire/Middle:"));
      this.__f_f_1431d97e48ad = new Text(this.__f_a_b5b0a2dd913a, 2048);
      this.__f_f_1431d97e48ad.setLayoutData(var5);
      this.__f_i_3dc966a7ee27 = new CLabel(this.__f_a_b5b0a2dd913a, 0);
      this.__f_i_3dc966a7ee27 = new CLabel(this.__f_a_b5b0a2dd913a, 0);
      this.__f_i_3dc966a7ee27 = new CLabel(this.__f_a_b5b0a2dd913a, 0);
      this.__f_i_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_KEY_UP", "Up:"));
      this.__f_g_1431d97e48ad = new Text(this.__f_a_b5b0a2dd913a, 2048);
      this.__f_g_1431d97e48ad.setLayoutData(var4);
      this.__f_j_3dc966a7ee27 = new CLabel(this.__f_a_b5b0a2dd913a, 0);
      this.__f_j_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_KEY_DOWN", "Down:"));
      this.__f_h_1431d97e48ad = new Text(this.__f_a_b5b0a2dd913a, 2048);
      this.__f_h_1431d97e48ad.setLayoutData(var3);
      this.__f_k_3dc966a7ee27 = new CLabel(this.__f_a_b5b0a2dd913a, 0);
      this.__f_k_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_KEY_LEFT", "Left:"));
      this.__f_i_1431d97e48ad = new Text(this.__f_a_b5b0a2dd913a, 2048);
      this.__f_i_1431d97e48ad.setLayoutData(var2);
      this.__f_l_3dc966a7ee27 = new CLabel(this.__f_a_b5b0a2dd913a, 0);
      this.__f_l_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_KEY_RIGHT", "Right:"));
      this.__f_j_1431d97e48ad = new Text(this.__f_a_b5b0a2dd913a, 2048);
      this.__f_j_1431d97e48ad.setLayoutData(var1);
      this.__m_e_da8c82d5d403();
   }

   private void __m_e_da8c82d5d403() {
      this.__f_b_1431d97e48ad.setText(this.__f_d_388008bbb2ba);
      this.__f_c_1431d97e48ad.setText(this.__f_e_388008bbb2ba);
      this.__f_d_1431d97e48ad.setText(this.__f_f_388008bbb2ba);
      this.__f_e_1431d97e48ad.setText(this.__f_g_388008bbb2ba);
      this.__f_f_1431d97e48ad.setText(this.__f_h_388008bbb2ba);
      this.__f_g_1431d97e48ad.setText(this.__f_i_388008bbb2ba);
      this.__f_h_1431d97e48ad.setText(this.__f_j_388008bbb2ba);
      this.__f_i_1431d97e48ad.setText(this.__f_k_388008bbb2ba);
      this.__f_j_1431d97e48ad.setText(this.__f_l_388008bbb2ba);
   }

   private void __m_f_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.horizontalSpan = 2;
      var1.grabExcessHorizontalSpace = true;
      var1.verticalAlignment = 2;
      this.__f_a_7641f0938bdc = new Composite(this.__f_a_8df0051b6e74, 0);
      this.__f_a_7641f0938bdc.setLayoutData(var1);
      this.__f_b_d1465aa3761e = new Button(this.__f_a_7641f0938bdc, 8388616);
      this.__f_b_d1465aa3761e.setBounds(new Rectangle(62, 1, 68, 19));
      this.__f_b_d1465aa3761e.setSelection(false);
      this.__f_b_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("DIALOG_OK", "OK"));
      this.__f_b_d1465aa3761e.addSelectionListener(new Recovered_c7dff883e286(this));
      this.__f_c_d1465aa3761e = new Button(this.__f_a_7641f0938bdc, 8388616);
      this.__f_c_d1465aa3761e.setBounds(new Rectangle(197, 0, 66, 21));
      this.__f_c_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("DIALOG_CANCEL", "Cancel"));
      this.__f_c_d1465aa3761e.addSelectionListener(new Recovered_c0ca7375679f(this));
   }

   private void __m_g_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.horizontalSpan = 2;
      var1.grabExcessHorizontalSpace = true;
      var1.verticalAlignment = 2;
      this.__f_a_9e1a1b1c14f3 = new CTabFolder(this.__f_a_8df0051b6e74, 8390656);
      this.__f_a_9e1a1b1c14f3.setSelectionBackground(Display.getCurrent().getSystemColor(22));
      this.__f_a_9e1a1b1c14f3.setSimple(true);
      this.__f_a_9e1a1b1c14f3.setMRUVisible(false);
      this.__f_a_9e1a1b1c14f3.setUnselectedCloseVisible(false);
      this.__f_a_9e1a1b1c14f3.setUnselectedImageVisible(false);
      this.__f_a_9e1a1b1c14f3.setLayoutData(var1);
      this.__m_h_da8c82d5d403();
      this.__m_i_da8c82d5d403();
      this.__m_n_da8c82d5d403();
      this.__m_o_da8c82d5d403();
      this.__m_r_da8c82d5d403();
      this.__m_w_da8c82d5d403();
      this.__m_y_da8c82d5d403();
      CTabItem var2;
      (var2 = new CTabItem(this.__f_a_9e1a1b1c14f3, 0)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_TAB_CUSTOM", "Custom"));
      var2.setControl(this.__f_b_7641f0938bdc);
      CTabItem var3;
      (var3 = new CTabItem(this.__f_a_9e1a1b1c14f3, 0)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_TAB_KEYMAP", "KeyMap"));
      var3.setControl(this.__f_c_7641f0938bdc);
      CTabItem var4;
      (var4 = new CTabItem(this.__f_a_9e1a1b1c14f3, 0)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_TAB_SYSFONT", "SysFont"));
      var4.setControl(this.__f_f_7641f0938bdc);
      CTabItem var5;
      (var5 = new CTabItem(this.__f_a_9e1a1b1c14f3, 0)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_TAB_SYSTEM", "System"));
      var5.setControl(this.__f_d_7641f0938bdc);
      CTabItem var6;
      (var6 = new CTabItem(this.__f_a_9e1a1b1c14f3, 0)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_TAB_COREAPI", "CoreAPI"));
      var6.setControl(this.__f_e_7641f0938bdc);
      CTabItem var7;
      (var7 = new CTabItem(this.__f_a_9e1a1b1c14f3, 0)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_TAB_RECORDS", "Records"));
      var7.setControl(this.__f_g_7641f0938bdc);
      CTabItem var8;
      (var8 = new CTabItem(this.__f_a_9e1a1b1c14f3, 0)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_TAB_NETWORK", "Network"));
      var8.setControl(this.__f_h_7641f0938bdc);
   }

   private void __m_h_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.verticalAlignment = 4;
      this.__f_b_7641f0938bdc = new Composite(this.__f_a_9e1a1b1c14f3, 0);
      GridData var2;
      (var2 = new GridData()).horizontalAlignment = 4;
      var2.horizontalSpan = 2;
      var2.grabExcessHorizontalSpace = true;
      var2.verticalAlignment = 2;
      GridData var3;
      (var3 = new GridData()).horizontalAlignment = 4;
      var3.verticalAlignment = 2;
      GridData var4;
      (var4 = new GridData()).horizontalAlignment = 4;
      var4.verticalAlignment = 2;
      GridLayout var5;
      (var5 = new GridLayout()).numColumns = 3;
      var5.marginWidth = 5;
      this.__f_b_7641f0938bdc.setLayout(var5);
      this.__f_a_3dc966a7ee27 = new CLabel(this.__f_b_7641f0938bdc, 0);
      this.__f_a_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_DEVICE", "Device Select:"));
      this.__f_a_3dc966a7ee27.setLayoutData(var3);
      this.__m_b_da8c82d5d403();
      this.__f_b_3dc966a7ee27 = new CLabel(this.__f_b_7641f0938bdc, 0);
      this.__f_b_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_ENCODING", "Default Encoding:"));
      this.__f_b_3dc966a7ee27.setLayoutData(var4);
      this.__m_c_da8c82d5d403();
      this.__m_d_da8c82d5d403();
      this.__f_m_3dc966a7ee27 = new CLabel(this.__f_b_7641f0938bdc, 0);
      this.__f_m_3dc966a7ee27
         .setText(
            Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_CUSTOM_MAX_FPS", "Max FPS:")
               + " "
               + (Recovered_b68981c32a9a.__f_d_a83dd0ccbffe > 50 ? "∞" : String.valueOf(Recovered_b68981c32a9a.__f_d_a83dd0ccbffe))
         );
      this.__f_m_3dc966a7ee27.setLayoutData(var1);
      this.__f_a_f3c76cdb1144 = new Scale(this.__f_b_7641f0938bdc, 256);
      this.__f_a_f3c76cdb1144.setIncrement(1);
      this.__f_a_f3c76cdb1144.setMaximum(51);
      this.__f_a_f3c76cdb1144.setPageIncrement(5);
      this.__f_a_f3c76cdb1144.setSelection(Recovered_b68981c32a9a.__f_d_a83dd0ccbffe);
      this.__f_a_f3c76cdb1144.setMinimum(1);
      this.__f_a_f3c76cdb1144.setLayoutData(var2);
      this.__f_a_f3c76cdb1144.addSelectionListener(new Recovered_05890e2d9ac6(this));
   }

   private void __m_i_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.verticalAlignment = 2;
      GridData var2;
      (var2 = new GridData()).grabExcessHorizontalSpace = true;
      var2.verticalAlignment = 2;
      var2.horizontalAlignment = 4;
      GridData var3;
      (var3 = new GridData()).grabExcessHorizontalSpace = true;
      var3.verticalAlignment = 2;
      var3.horizontalAlignment = 4;
      GridData var4;
      (var4 = new GridData()).grabExcessHorizontalSpace = true;
      var4.verticalAlignment = 2;
      var4.horizontalAlignment = 4;
      GridData var5;
      (var5 = new GridData()).grabExcessHorizontalSpace = true;
      var5.verticalAlignment = 2;
      var5.horizontalAlignment = 4;
      GridData var6;
      (var6 = new GridData()).grabExcessHorizontalSpace = true;
      var6.verticalAlignment = 2;
      var6.horizontalAlignment = 4;
      GridData var7;
      (var7 = new GridData()).grabExcessHorizontalSpace = true;
      var7.verticalAlignment = 2;
      var7.horizontalAlignment = 4;
      GridData var8;
      (var8 = new GridData()).grabExcessHorizontalSpace = true;
      var8.verticalAlignment = 2;
      var8.horizontalAlignment = 4;
      GridData var9;
      (var9 = new GridData()).grabExcessHorizontalSpace = true;
      var9.verticalAlignment = 2;
      var9.horizontalAlignment = 4;
      GridData var10;
      (var10 = new GridData()).grabExcessHorizontalSpace = true;
      var10.verticalAlignment = 2;
      var10.horizontalAlignment = 4;
      GridData var11;
      (var11 = new GridData()).grabExcessHorizontalSpace = true;
      var11.verticalAlignment = 2;
      var11.horizontalAlignment = 4;
      GridData var12;
      (var12 = new GridData()).grabExcessHorizontalSpace = true;
      var12.verticalAlignment = 2;
      var12.horizontalAlignment = 4;
      GridData var13;
      (var13 = new GridData()).grabExcessHorizontalSpace = true;
      var13.verticalAlignment = 2;
      var13.horizontalAlignment = 4;
      GridData var14;
      (var14 = new GridData()).grabExcessHorizontalSpace = true;
      var14.verticalAlignment = 2;
      var14.horizontalAlignment = 4;
      GridData var15;
      (var15 = new GridData()).grabExcessHorizontalSpace = true;
      var15.verticalAlignment = 2;
      var15.horizontalAlignment = 4;
      GridData var16;
      (var16 = new GridData()).grabExcessHorizontalSpace = true;
      var16.verticalAlignment = 2;
      var16.horizontalAlignment = 4;
      GridData var17;
      (var17 = new GridData()).grabExcessHorizontalSpace = true;
      var17.verticalAlignment = 2;
      var17.horizontalAlignment = 4;
      GridData var18;
      (var18 = new GridData()).grabExcessHorizontalSpace = true;
      var18.verticalAlignment = 2;
      var18.horizontalAlignment = 4;
      GridData var19;
      (var19 = new GridData()).grabExcessHorizontalSpace = true;
      var19.verticalAlignment = 2;
      var19.horizontalAlignment = 4;
      GridData var20;
      (var20 = new GridData()).grabExcessHorizontalSpace = true;
      var20.verticalAlignment = 2;
      var20.horizontalAlignment = 4;
      GridData var21;
      (var21 = new GridData()).horizontalAlignment = 4;
      var21.verticalAlignment = 2;
      GridData var22;
      (var22 = new GridData()).horizontalAlignment = 4;
      var22.verticalAlignment = 2;
      GridData var23;
      (var23 = new GridData()).horizontalAlignment = 4;
      var23.verticalAlignment = 2;
      GridData var24;
      (var24 = new GridData()).horizontalAlignment = 4;
      var24.verticalAlignment = 2;
      GridData var25;
      (var25 = new GridData()).horizontalAlignment = 4;
      var25.verticalAlignment = 2;
      GridData var26;
      (var26 = new GridData()).horizontalAlignment = 4;
      var26.verticalAlignment = 2;
      GridData var27;
      (var27 = new GridData()).horizontalAlignment = 4;
      var27.verticalAlignment = 2;
      GridData var28;
      (var28 = new GridData()).horizontalSpan = 2;
      var28.verticalAlignment = 2;
      var28.horizontalAlignment = 2;
      GridData var29;
      (var29 = new GridData()).horizontalAlignment = 4;
      var29.verticalAlignment = 2;
      GridData var30;
      (var30 = new GridData()).horizontalAlignment = 4;
      var30.verticalAlignment = 2;
      GridData var31;
      (var31 = new GridData()).horizontalAlignment = 4;
      var31.verticalAlignment = 2;
      GridData var32;
      (var32 = new GridData()).horizontalAlignment = 4;
      var32.verticalAlignment = 2;
      GridData var33;
      (var33 = new GridData()).horizontalAlignment = 4;
      var33.verticalAlignment = 2;
      GridData var34;
      (var34 = new GridData()).horizontalAlignment = 4;
      var34.verticalAlignment = 2;
      GridData var35;
      (var35 = new GridData()).horizontalAlignment = 4;
      var35.verticalAlignment = 2;
      GridData var36;
      (var36 = new GridData()).horizontalAlignment = 4;
      var36.verticalAlignment = 2;
      GridData var37;
      (var37 = new GridData()).horizontalAlignment = 4;
      var37.verticalAlignment = 2;
      GridData var38;
      (var38 = new GridData()).horizontalAlignment = 4;
      var38.verticalAlignment = 2;
      GridData var39;
      (var39 = new GridData()).horizontalAlignment = 4;
      var39.verticalAlignment = 2;
      GridData var40;
      (var40 = new GridData()).horizontalAlignment = 4;
      var40.grabExcessHorizontalSpace = false;
      var40.verticalAlignment = 2;
      this.__f_c_7641f0938bdc = new Composite(this.__f_a_9e1a1b1c14f3, 0);
      GridLayout var41;
      (var41 = new GridLayout()).numColumns = 4;
      this.__f_c_7641f0938bdc.setLayout(var41);
      this.__f_L_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_L_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_CONTROLLER", "Controller:"));
      this.__f_L_3dc966a7ee27.setLayoutData(var1);
      this.__m_j_da8c82d5d403();
      this.__f_n_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_n_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_LSK", "LeftSoftKey:"));
      this.__f_n_3dc966a7ee27.setLayoutData(var38);
      this.__f_k_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_k_1431d97e48ad.setEditable(false);
      this.__f_k_1431d97e48ad.setLayoutData(var20);
      this.__f_k_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(17));
      this.__f_k_1431d97e48ad.addKeyListener(new Recovered_42331e128840(this));
      this.__f_o_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_o_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_RSK", "RightSoftKey:"));
      this.__f_o_3dc966a7ee27.setLayoutData(var37);
      this.__f_l_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_l_1431d97e48ad.setEditable(false);
      this.__f_l_1431d97e48ad.setLayoutData(var2);
      this.__f_l_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(18));
      this.__f_l_1431d97e48ad.addKeyListener(new Recovered_5257bbd544bd(this));
      this.__f_u_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_u_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_NUM_1", "Num_1:"));
      this.__f_u_3dc966a7ee27.setLayoutData(var40);
      this.__f_r_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_r_1431d97e48ad.setEditable(false);
      this.__f_r_1431d97e48ad.setLayoutData(var16);
      this.__f_r_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(1));
      this.__f_r_1431d97e48ad.addKeyListener(new Recovered_43cf6620f9b2(this));
      this.__f_v_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_v_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_NUM_2", "Num_2:"));
      this.__f_v_3dc966a7ee27.setLayoutData(var32);
      this.__f_s_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_s_1431d97e48ad.setEditable(false);
      this.__f_s_1431d97e48ad.setLayoutData(var5);
      this.__f_s_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(2));
      this.__f_s_1431d97e48ad.addKeyListener(new Recovered_f92327de975d(this));
      this.__f_w_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_w_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_NUM_3", "Num_3:"));
      this.__f_w_3dc966a7ee27.setLayoutData(var31);
      this.__f_t_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_t_1431d97e48ad.setEditable(false);
      this.__f_t_1431d97e48ad.setLayoutData(var15);
      this.__f_t_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(3));
      this.__f_t_1431d97e48ad.addKeyListener(new Recovered_0c3e44c8e6b1(this));
      this.__f_x_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_x_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_NUM_4", "Num_4:"));
      this.__f_x_3dc966a7ee27.setLayoutData(var27);
      this.__f_u_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_u_1431d97e48ad.setEditable(false);
      this.__f_u_1431d97e48ad.setLayoutData(var6);
      this.__f_u_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(4));
      this.__f_u_1431d97e48ad.addKeyListener(new Recovered_542c3e6c2336(this));
      this.__f_y_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_y_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_NUM_5", "Num_5:"));
      this.__f_y_3dc966a7ee27.setLayoutData(var25);
      this.__f_v_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_v_1431d97e48ad.setEditable(false);
      this.__f_v_1431d97e48ad.setLayoutData(var14);
      this.__f_v_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(5));
      this.__f_v_1431d97e48ad.addKeyListener(new Recovered_eb3fb8cf925a(this));
      this.__f_z_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_z_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_NUM_6", "Num_6:"));
      this.__f_z_3dc966a7ee27.setLayoutData(var26);
      this.__f_w_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_w_1431d97e48ad.setEditable(false);
      this.__f_w_1431d97e48ad.setLayoutData(var7);
      this.__f_w_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(6));
      this.__f_w_1431d97e48ad.addKeyListener(new Recovered_4a948790fa3e(this));
      this.__f_A_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_A_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_NUM_7", "Num_7:"));
      this.__f_A_3dc966a7ee27.setLayoutData(var24);
      this.__f_x_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_x_1431d97e48ad.setEditable(false);
      this.__f_x_1431d97e48ad.setLayoutData(var13);
      this.__f_x_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(7));
      this.__f_x_1431d97e48ad.addKeyListener(new Recovered_95f8163ec533(this));
      this.__f_B_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_B_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_NUM_8", "Num_8:"));
      this.__f_B_3dc966a7ee27.setLayoutData(var23);
      this.__f_y_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_y_1431d97e48ad.setEditable(false);
      this.__f_y_1431d97e48ad.setLayoutData(var8);
      this.__f_y_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(8));
      this.__f_y_1431d97e48ad.addKeyListener(new Recovered_e5b4c7ee9698(this));
      this.__f_C_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_C_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_NUM_9", "Num_9:"));
      this.__f_C_3dc966a7ee27.setLayoutData(var21);
      this.__f_z_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_z_1431d97e48ad.setEditable(false);
      this.__f_z_1431d97e48ad.setLayoutData(var12);
      this.__f_z_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(9));
      this.__f_z_1431d97e48ad.addKeyListener(new Recovered_96767d9a6f74(this));
      this.__f_D_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_D_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_NUM_0", "Num_0:"));
      this.__f_D_3dc966a7ee27.setLayoutData(var22);
      this.__f_A_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_A_1431d97e48ad.setEditable(false);
      this.__f_A_1431d97e48ad.setLayoutData(var9);
      this.__f_A_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(0));
      this.__f_A_1431d97e48ad.addKeyListener(new Recovered_856d8e78317d(this));
      this.__f_E_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_E_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_KEY_*", "Key *:"));
      this.__f_E_3dc966a7ee27.setLayoutData(var30);
      this.__f_B_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_B_1431d97e48ad.setEditable(false);
      this.__f_B_1431d97e48ad.setLayoutData(var11);
      this.__f_B_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(10));
      this.__f_B_1431d97e48ad.addKeyListener(new Recovered_5ccc30840d5a(this));
      this.__f_F_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_F_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_KEY_#", "Key #:"));
      this.__f_F_3dc966a7ee27.setLayoutData(var29);
      this.__f_C_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_C_1431d97e48ad.setEditable(false);
      this.__f_C_1431d97e48ad.setLayoutData(var10);
      this.__f_C_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(11));
      this.__f_C_1431d97e48ad.addKeyListener(new Recovered_6bc9380206d9(this));
      this.__f_p_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_p_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_PAD_LEFT", "Pad_Left:"));
      this.__f_p_3dc966a7ee27.setLayoutData(var35);
      this.__f_m_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_m_1431d97e48ad.setEditable(false);
      this.__f_m_1431d97e48ad.setLayoutData(var19);
      this.__f_m_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(14));
      this.__f_m_1431d97e48ad.addKeyListener(new Recovered_98803e8cf94c(this));
      this.__f_q_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_q_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_PAD_RIGHT", "Pad_Right:"));
      this.__f_q_3dc966a7ee27.setLayoutData(var36);
      this.__f_n_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_n_1431d97e48ad.setEditable(false);
      this.__f_n_1431d97e48ad.setLayoutData(var3);
      this.__f_n_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(15));
      this.__f_n_1431d97e48ad.addKeyListener(new Recovered_48a8860a6261(this));
      this.__f_r_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_r_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_PAD_UP", "Pad_Up:"));
      this.__f_r_3dc966a7ee27.setLayoutData(var34);
      this.__f_o_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_o_1431d97e48ad.setEditable(false);
      this.__f_o_1431d97e48ad.setLayoutData(var18);
      this.__f_o_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(12));
      this.__f_o_1431d97e48ad.addKeyListener(new Recovered_43e0d5f5728c(this));
      this.__f_s_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_s_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_PAD_DOWN", "Pad_Down:"));
      this.__f_s_3dc966a7ee27.setLayoutData(var33);
      this.__f_p_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_p_1431d97e48ad.setEditable(false);
      this.__f_p_1431d97e48ad.setLayoutData(var4);
      this.__f_p_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(13));
      this.__f_p_1431d97e48ad.addKeyListener(new Recovered_2527c77beb07(this));
      this.__f_t_3dc966a7ee27 = new CLabel(this.__f_c_7641f0938bdc, 0);
      this.__f_t_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_PAD_MIDDLE", "Pad_Middle:"));
      this.__f_t_3dc966a7ee27.setLayoutData(var39);
      this.__f_q_1431d97e48ad = new Text(this.__f_c_7641f0938bdc, 2048);
      this.__f_q_1431d97e48ad.setEditable(false);
      this.__f_q_1431d97e48ad.setLayoutData(var17);
      this.__f_q_1431d97e48ad.setText(Recovered_a85676b0b1eb.__m_a_b52d34d97136(16));
      this.__f_q_1431d97e48ad.addKeyListener(new Recovered_074791849e9e(this));
      this.__f_d_d1465aa3761e = new Button(this.__f_c_7641f0938bdc, 32);
      this.__f_d_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_KEY_CACHE", "Enable Key Cache"));
      this.__f_d_d1465aa3761e.setLayoutData(var28);
      this.__f_d_d1465aa3761e.setSelection(Recovered_b68981c32a9a.__f_e_bbeebd879e1d);
      this.__m_l_da8c82d5d403();
   }

   private void __m_j_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalSpan = 2;
      var1.verticalAlignment = 2;
      var1.grabExcessHorizontalSpace = false;
      var1.horizontalAlignment = 4;
      this.__f_d_71a78b07932d = new Combo(this.__f_c_7641f0938bdc, 8);
      this.__f_d_71a78b07932d.setLayoutData(var1);
      this.__f_d_71a78b07932d.addModifyListener(new Recovered_3d7af4770128(this));
      GridData var2;
      (var2 = new GridData()).horizontalAlignment = 2;
      var2.verticalAlignment = 2;
      this.__f_q_d1465aa3761e = new Button(this.__f_c_7641f0938bdc, 8388616);
      this.__f_q_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_KEYMAP_REFRESH", "Refresh"));
      this.__f_q_d1465aa3761e.setLayoutData(var2);
      this.__f_q_d1465aa3761e.addSelectionListener(new Recovered_b196ae3d004d(this));
      this.__m_k_da8c82d5d403();
   }

   private void __m_k_da8c82d5d403() {
      this.__f_d_71a78b07932d.removeAll();
      this.__f_d_71a78b07932d.add("Keyboard");
      int var1 = Recovered_76e5a2c81f30.__m_a_8abf5c68719e();

      for(int var2 = 0; var2 < var1; ++var2) {
         this.__f_d_71a78b07932d.add(Recovered_76e5a2c81f30.__m_a_a7f338f9a92c(var2).getName());
      }

      this.__f_d_71a78b07932d.setText("Keyboard");
   }

   private void __m_l_da8c82d5d403() {
      __f_a_0447afade992[0] = this.__f_A_1431d97e48ad.getText().trim();
      __f_a_0447afade992[1] = this.__f_r_1431d97e48ad.getText().trim();
      __f_a_0447afade992[2] = this.__f_s_1431d97e48ad.getText().trim();
      __f_a_0447afade992[3] = this.__f_t_1431d97e48ad.getText().trim();
      __f_a_0447afade992[4] = this.__f_u_1431d97e48ad.getText().trim();
      __f_a_0447afade992[5] = this.__f_v_1431d97e48ad.getText().trim();
      __f_a_0447afade992[6] = this.__f_w_1431d97e48ad.getText().trim();
      __f_a_0447afade992[7] = this.__f_x_1431d97e48ad.getText().trim();
      __f_a_0447afade992[8] = this.__f_y_1431d97e48ad.getText().trim();
      __f_a_0447afade992[9] = this.__f_z_1431d97e48ad.getText().trim();
      __f_a_0447afade992[10] = this.__f_B_1431d97e48ad.getText().trim();
      __f_a_0447afade992[11] = this.__f_C_1431d97e48ad.getText().trim();
      __f_a_0447afade992[14] = this.__f_m_1431d97e48ad.getText().trim();
      __f_a_0447afade992[15] = this.__f_n_1431d97e48ad.getText().trim();
      __f_a_0447afade992[12] = this.__f_o_1431d97e48ad.getText().trim();
      __f_a_0447afade992[13] = this.__f_p_1431d97e48ad.getText().trim();
      __f_a_0447afade992[16] = this.__f_q_1431d97e48ad.getText().trim();
      __f_a_0447afade992[17] = this.__f_k_1431d97e48ad.getText().trim();
      __f_a_0447afade992[18] = this.__f_l_1431d97e48ad.getText().trim();
   }

   private void __m_m_da8c82d5d403() {
      int var1;
      if ((var1 = this.__f_d_71a78b07932d.getSelectionIndex()) >= 0 && this.__f_A_1431d97e48ad != null && !this.__f_A_1431d97e48ad.isDisposed()) {
         Text var10000;
         String var10001;
         if (var1 == 0) {
            this.__f_A_1431d97e48ad.setText(__f_a_0447afade992[0]);
            this.__f_r_1431d97e48ad.setText(__f_a_0447afade992[1]);
            this.__f_s_1431d97e48ad.setText(__f_a_0447afade992[2]);
            this.__f_t_1431d97e48ad.setText(__f_a_0447afade992[3]);
            this.__f_u_1431d97e48ad.setText(__f_a_0447afade992[4]);
            this.__f_v_1431d97e48ad.setText(__f_a_0447afade992[5]);
            this.__f_w_1431d97e48ad.setText(__f_a_0447afade992[6]);
            this.__f_x_1431d97e48ad.setText(__f_a_0447afade992[7]);
            this.__f_y_1431d97e48ad.setText(__f_a_0447afade992[8]);
            this.__f_z_1431d97e48ad.setText(__f_a_0447afade992[9]);
            this.__f_B_1431d97e48ad.setText(__f_a_0447afade992[10]);
            this.__f_C_1431d97e48ad.setText(__f_a_0447afade992[11]);
            this.__f_m_1431d97e48ad.setText(__f_a_0447afade992[14]);
            this.__f_n_1431d97e48ad.setText(__f_a_0447afade992[15]);
            this.__f_o_1431d97e48ad.setText(__f_a_0447afade992[12]);
            this.__f_p_1431d97e48ad.setText(__f_a_0447afade992[13]);
            this.__f_q_1431d97e48ad.setText(__f_a_0447afade992[16]);
            this.__f_k_1431d97e48ad.setText(__f_a_0447afade992[17]);
            var10000 = this.__f_l_1431d97e48ad;
            var10001 = __f_a_0447afade992[18];
         } else {
            int var2 = var1 - 1;
            this.__f_A_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 0));
            this.__f_r_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 1));
            this.__f_s_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 2));
            this.__f_t_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 3));
            this.__f_u_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 4));
            this.__f_v_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 5));
            this.__f_w_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 6));
            this.__f_x_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 7));
            this.__f_y_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 8));
            this.__f_z_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 9));
            this.__f_B_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 10));
            this.__f_C_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 11));
            this.__f_m_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 14));
            this.__f_n_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 15));
            this.__f_o_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 12));
            this.__f_p_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 13));
            this.__f_q_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 16));
            this.__f_k_1431d97e48ad.setText(Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 17));
            var10000 = this.__f_l_1431d97e48ad;
            var10001 = Recovered_76e5a2c81f30.__m_a_37a41657635e(var2, 18);
         }

         var10000.setText(var10001);
      }
   }

   public final boolean updateController() {
      if (this.__f_d_71a78b07932d != null && !this.__f_d_71a78b07932d.isDisposed()) {
         Recovered_a484ab02a16b.__m_b_f98697054d83(new Recovered_f88f8e0fea7c(this));
         return true;
      } else {
         return false;
      }
   }

   private void __m_n_da8c82d5d403() {
      this.__f_d_7641f0938bdc = new Composite(this.__f_a_9e1a1b1c14f3, 0);
      this.__f_d_7641f0938bdc.setLayout(new GridLayout());
      Composite languageControls = new Composite(this.__f_d_7641f0938bdc, SWT.NONE);
      languageControls.setLayout(new GridLayout(2, false));
      languageControls.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
      CLabel languageLabel = new CLabel(languageControls, SWT.NONE);
      languageLabel.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_SYSTEM_LANGUAGE", "Interface language:"));
      this.interfaceLanguageCombo = new Combo(languageControls, SWT.DROP_DOWN | SWT.READ_ONLY);
      this.interfaceLanguageCombo.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
      String[] languageIds = new String[]{"default", "chinese", "english", "russian"};
      this.interfaceLanguageCombo.setData("languageIds", languageIds);
      this.interfaceLanguageCombo.setItems(new String[]{
         Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_SYSTEM_LANGUAGE_DEFAULT", "Default language pack"),
         "简体中文", "English", "Русский"
      });
      this.interfaceLanguageCombo.select(0);
      for (int languageIndex = 0; languageIndex < languageIds.length; languageIndex++) {
         if (languageIds[languageIndex].equals(this.interfaceLanguage)) {
            this.interfaceLanguageCombo.select(languageIndex);
         }
      }
      Label languageHint = new Label(languageControls, SWT.WRAP);
      languageHint.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_SYSTEM_LANGUAGE_RESTART", "Restart KEmulator to apply the language."));
      GridData languageHintLayout = new GridData(SWT.FILL, SWT.CENTER, true, false);
      languageHintLayout.horizontalSpan = 2;
      languageHintLayout.widthHint = 250;
      languageHint.setLayoutData(languageHintLayout);
      this.__m_q_da8c82d5d403();
   }

   private void __m_o_da8c82d5d403() {
      this.__f_e_7641f0938bdc = new Composite(this.__f_a_9e1a1b1c14f3, 0);
      this.__f_e_7641f0938bdc.setLayout(new GridLayout());
      this.__m_p_da8c82d5d403();
   }

   private void __m_p_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).grabExcessHorizontalSpace = true;
      var1.verticalAlignment = 2;
      var1.horizontalAlignment = 4;
      GridData var2;
      (var2 = new GridData()).horizontalAlignment = 4;
      var2.grabExcessHorizontalSpace = true;
      var2.grabExcessVerticalSpace = true;
      var2.verticalAlignment = 4;
      this.__f_b_b5b0a2dd913a = new Group(this.__f_e_7641f0938bdc, 0);
      this.__f_b_b5b0a2dd913a.setLayout(new GridLayout());
      this.__f_b_b5b0a2dd913a.setLayoutData(var2);
      this.__f_i_d1465aa3761e = new Button(this.__f_b_b5b0a2dd913a, 32);
      this.__f_i_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_COREAPI_VIBRATION", "Enable Vibration APIs."));
      this.__f_i_d1465aa3761e.setLayoutData(var1);
      this.__f_i_d1465aa3761e.setSelection(Recovered_b68981c32a9a.__f_a_bbeebd879e1d);
      this.__f_j_d1465aa3761e = new Button(this.__f_b_b5b0a2dd913a, 32);
      this.__f_j_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_COREAPI_KEY_REPEAT", "Enable Canvas.keyRepeated(int)."));
      this.__f_j_d1465aa3761e.setLayoutData(var1);
      this.__f_j_d1465aa3761e.setSelection(Recovered_b68981c32a9a.__f_b_bbeebd879e1d);
      this.__f_k_d1465aa3761e = new Button(this.__f_b_b5b0a2dd913a, 32);
      this.__f_k_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_COREAPI_FULLSCREEN", "Ignore Canvas.setFullScreenMode(boolean)."));
      this.__f_k_d1465aa3761e.setLayoutData(var1);
      this.__f_k_d1465aa3761e.setSelection(Recovered_b68981c32a9a.__f_c_bbeebd879e1d);
   }

   private void __m_q_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.grabExcessHorizontalSpace = true;
      var1.grabExcessVerticalSpace = true;
      var1.verticalAlignment = 4;
      this.__f_c_b5b0a2dd913a = new Group(this.__f_d_7641f0938bdc, 0);
      this.__f_c_b5b0a2dd913a.setLayout(new GridLayout());
      this.__f_c_b5b0a2dd913a.setLayoutData(var1);
      this.__f_l_d1465aa3761e = new Button(this.__f_c_b5b0a2dd913a, 32);
      this.__f_l_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_SYSTEM_ASSOCIATE", "Associate with *.jar files."));
      this.__f_l_d1465aa3761e.setSelection(Recovered_b68981c32a9a.__f_f_bbeebd879e1d);
      this.__f_m_d1465aa3761e = new Button(this.__f_c_b5b0a2dd913a, 32);
      this.__f_m_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_SYSTEM_SHORTCUT", "Add shortcut to right-click menu."));
      this.__f_m_d1465aa3761e.setSelection(Recovered_b68981c32a9a.__f_g_bbeebd879e1d);
      this.__f_n_d1465aa3761e = new Button(this.__f_c_b5b0a2dd913a, 32);
      this.__f_n_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_SYSTEM_XRAY_BG", "X-Ray View: OverLap images."));
      this.__f_n_d1465aa3761e.setSelection(Recovered_b68981c32a9a.__f_k_bbeebd879e1d);
      this.__f_o_d1465aa3761e = new Button(this.__f_c_b5b0a2dd913a, 32);
      this.__f_o_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_SYSTEM_XRAY_CLIP", "X-Ray View: Show image clipping region."));
      this.__f_o_d1465aa3761e.setSelection(Recovered_b68981c32a9a.__f_l_bbeebd879e1d);
      this.__f_p_d1465aa3761e = new Button(this.__f_c_b5b0a2dd913a, 32);
      this.__f_p_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_SYSTEM_INFO_COLOR", "Info View: Show color in (R,G,B)."));
      this.__f_p_d1465aa3761e.setSelection(Recovered_b68981c32a9a.__f_h_bbeebd879e1d);
      this.__f_e_d1465aa3761e = new Button(this.__f_c_b5b0a2dd913a, 32);
      this.__f_e_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_SYSTEM_RELEASED_IMG", "Memory View: Record released images."));
      this.__f_e_d1465aa3761e.setSelection(Recovered_b68981c32a9a.__f_i_bbeebd879e1d);
      this.__f_f_d1465aa3761e = new Button(this.__f_c_b5b0a2dd913a, 32);
      this.__f_f_d1465aa3761e
         .setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_SYSTEM_AUTOGEN_JAD", "Auto Generate Jad file with \"KEmu-Platform\"."));
      this.__f_f_d1465aa3761e.setSelection(Recovered_b68981c32a9a.__f_m_bbeebd879e1d);
      this.__f_g_d1465aa3761e = new Button(this.__f_c_b5b0a2dd913a, 32);
      this.__f_g_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_SYSTEM_TRACK_NEW", "Track \"new/new[]...\" operations."));
      this.__f_g_d1465aa3761e.setSelection(Recovered_b68981c32a9a.__f_o_bbeebd879e1d);
      this.__f_h_d1465aa3761e = new Button(this.__f_c_b5b0a2dd913a, 32);
      this.__f_h_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_SYSTEM_TRACK_METHOD", "Track method calls."));
      this.__f_h_d1465aa3761e.setSelection(Recovered_b68981c32a9a.__f_n_bbeebd879e1d);
   }

   private void __m_r_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalSpan = 2;
      var1.horizontalAlignment = 4;
      var1.verticalAlignment = 2;
      var1.grabExcessVerticalSpace = true;
      var1.grabExcessHorizontalSpace = true;
      GridData var2;
      (var2 = new GridData()).horizontalAlignment = 4;
      var2.verticalAlignment = 2;
      GridData var3;
      (var3 = new GridData()).horizontalAlignment = 1;
      var3.verticalAlignment = 2;
      GridLayout var4;
      (var4 = new GridLayout()).numColumns = 3;
      this.__f_f_7641f0938bdc = new Composite(this.__f_a_9e1a1b1c14f3, 0);
      this.__f_f_7641f0938bdc.setLayout(var4);
      this.__f_G_3dc966a7ee27 = new CLabel(this.__f_f_7641f0938bdc, 0);
      this.__f_G_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_FONT_DEFAULT_FONT", "Default Font:"));
      this.__f_G_3dc966a7ee27.setLayoutData(var2);
      this.__m_s_da8c82d5d403();
      this.__f_H_3dc966a7ee27 = new CLabel(this.__f_f_7641f0938bdc, 0);
      this.__f_H_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_FONT_LARGE_SIZE", "Large Size:"));
      this.__f_H_3dc966a7ee27.setLayoutData(var3);
      this.__f_a_b311124cfedf = new Spinner(this.__f_f_7641f0938bdc, 2048);
      this.__f_a_b311124cfedf.setMinimum(1);
      this.__f_a_b311124cfedf.setSelection(this.__f_c_a83dd0ccbffe);
      this.__f_a_b311124cfedf.addModifyListener(new Recovered_16dfe8417554(this));
      this.__m_t_da8c82d5d403();
      this.__f_I_3dc966a7ee27 = new CLabel(this.__f_f_7641f0938bdc, 0);
      this.__f_I_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_FONT_MIDDLE_SIZE", "Medium Size:"));
      this.__f_b_b311124cfedf = new Spinner(this.__f_f_7641f0938bdc, 2048);
      this.__f_b_b311124cfedf.setMinimum(1);
      this.__f_b_b311124cfedf.setSelection(this.__f_b_a83dd0ccbffe);
      this.__f_b_b311124cfedf.addModifyListener(new Recovered_3cbf682bd854(this));
      this.__m_u_da8c82d5d403();
      this.__f_J_3dc966a7ee27 = new CLabel(this.__f_f_7641f0938bdc, 0);
      this.__f_J_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_FONT_SMALL_SIZE", "Small Size:"));
      this.__f_c_b311124cfedf = new Spinner(this.__f_f_7641f0938bdc, 2048);
      this.__f_c_b311124cfedf.setMinimum(1);
      this.__f_c_b311124cfedf.setSelection(this.__f_a_a83dd0ccbffe);
      this.__f_c_b311124cfedf.addModifyListener(new Recovered_fdd48a03a1a2(this));
      this.__m_v_da8c82d5d403();
      this.__f_K_3dc966a7ee27 = new CLabel(this.__f_f_7641f0938bdc, 0);
      this.__f_K_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_FONT_TEST_TEXT", "Test Text:"));
      this.__f_D_1431d97e48ad = new Text(this.__f_f_7641f0938bdc, 2048);
      this.__f_D_1431d97e48ad.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_FONT_TEST_TEXT_TXT", "This is an Example."));
      this.__f_D_1431d97e48ad.setLayoutData(var1);
      this.__f_D_1431d97e48ad.addModifyListener(new Recovered_e803ff0c3ccc(this));
   }

   private void __m_s_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalSpan = 2;
      var1.verticalAlignment = 2;
      var1.grabExcessHorizontalSpace = true;
      var1.horizontalAlignment = 4;
      this.__f_c_71a78b07932d = new Combo(this.__f_f_7641f0938bdc, 8);
      this.__f_c_71a78b07932d.setLayoutData(var1);
      this.__f_c_71a78b07932d.addModifyListener(new Recovered_6b0b24fa9699(this));
      FontData[] var2 = __f_a_7d787484605e.getFontList(null, true);
      ArrayList var3 = new ArrayList();

      for(int var4 = 0; var4 < var2.length; ++var4) {
         if (!var3.contains(var2[var4].getName()) && !var2[var4].getName().startsWith("@")) {
            var3.add(var2[var4].getName());
         }
      }

      var2 = __f_a_7d787484605e.getFontList(null, false);

      for(int var7 = 0; var7 < var2.length; ++var7) {
         if (!var3.contains(var2[var7].getName()) && !var2[var7].getName().startsWith("@")) {
            var3.add(var2[var7].getName());
         }
      }

      Collections.sort(var3);
      String var8 = (String)var3.get(0);

      for(int var5 = 0; var5 < var3.size(); ++var5) {
         this.__f_c_71a78b07932d.add((String)var3.get(var5));
         if (this.__f_b_388008bbb2ba.equalsIgnoreCase((String)var3.get(var5))) {
            var8 = (String)var3.get(var5);
         }
      }

      this.__f_b_388008bbb2ba = var8;
      this.__f_c_71a78b07932d.setText(this.__f_b_388008bbb2ba);
   }

   private void __m_t_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.grabExcessHorizontalSpace = true;
      var1.verticalAlignment = 2;
      this.__f_a_b6c0a81146ab = new Canvas(this.__f_f_7641f0938bdc, 264192);
      this.__f_a_b6c0a81146ab.setLayoutData(var1);
      this.__f_a_b6c0a81146ab.addPaintListener(new Recovered_aaef407126b5(this));
   }

   private void __m_u_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.grabExcessHorizontalSpace = true;
      var1.verticalAlignment = 2;
      this.__f_b_b6c0a81146ab = new Canvas(this.__f_f_7641f0938bdc, 264192);
      this.__f_b_b6c0a81146ab.setLayoutData(var1);
      this.__f_b_b6c0a81146ab.addPaintListener(new Recovered_45b26e7ba9e4(this));
   }

   private void __m_v_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.grabExcessHorizontalSpace = true;
      var1.verticalAlignment = 2;
      this.__f_c_b6c0a81146ab = new Canvas(this.__f_f_7641f0938bdc, 264192);
      this.__f_c_b6c0a81146ab.setLayoutData(var1);
      this.__f_c_b6c0a81146ab.addPaintListener(new Recovered_c48818d3bc62(this));
   }

   private void __m_a_d00df7729def(int var1) {
      if (this.__f_a_8df0051b6e74.isVisible()) {
         Object var3 = null;
         if ((var1 & 1) != 0) {
            label49: {
               Object var10000;
               if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
                  var10000 = new Recovered_7c92f44e8ffa(this.__f_c_71a78b07932d.getText(), this.__f_a_b311124cfedf.getSelection(), 0);
               } else {
                  if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe != 1) {
                     break label49;
                  }

                  var10000 = new Recovered_c2c3c06a1c15(this.__f_c_71a78b07932d.getText(), this.__f_a_b311124cfedf.getSelection(), 0);
               }

               var3 = var10000;
            }

            int var4 = this.__f_a_b6c0a81146ab.getSize().__f_x_a83dd0ccbffe;
            int var5 = this.__f_a_b6c0a81146ab.getSize().__f_y_a83dd0ccbffe;
            this.__f_a_bcd551e8aabd = Emulator.getEmulator().newImage(var4, var5, false, 0);
            IGraphics2D var2;
            (var2 = this.__f_a_bcd551e8aabd.createGraphics()).setColor(65280, false);
            var2.setFont((IFont)var3);
            var2.drawString(this.__f_D_1431d97e48ad.getText(), 1, var5 >> 1);
            this.__f_a_b6c0a81146ab.redraw();
         }

         if ((var1 & 2) != 0) {
            label41: {
               Object var12;
               if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
                  var12 = new Recovered_7c92f44e8ffa(this.__f_c_71a78b07932d.getText(), this.__f_b_b311124cfedf.getSelection(), 0);
               } else {
                  if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe != 1) {
                     break label41;
                  }

                  var12 = new Recovered_c2c3c06a1c15(this.__f_c_71a78b07932d.getText(), this.__f_b_b311124cfedf.getSelection(), 0);
               }

               var3 = var12;
            }

            int var8 = this.__f_b_b6c0a81146ab.getSize().__f_x_a83dd0ccbffe;
            int var10 = this.__f_b_b6c0a81146ab.getSize().__f_y_a83dd0ccbffe;
            this.__f_b_bcd551e8aabd = Emulator.getEmulator().newImage(var8, var10, false, 0);
            IGraphics2D var6;
            (var6 = this.__f_b_bcd551e8aabd.createGraphics()).setColor(65280, false);
            var6.setFont((IFont)var3);
            var6.drawString(this.__f_D_1431d97e48ad.getText(), 1, var10 >> 1);
            this.__f_b_b6c0a81146ab.redraw();
         }

         if ((var1 & 4) != 0) {
            label33: {
               Object var13;
               if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
                  var13 = new Recovered_7c92f44e8ffa(this.__f_c_71a78b07932d.getText(), this.__f_c_b311124cfedf.getSelection(), 0);
               } else {
                  if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe != 1) {
                     break label33;
                  }

                  var13 = new Recovered_c2c3c06a1c15(this.__f_c_71a78b07932d.getText(), this.__f_c_b311124cfedf.getSelection(), 0);
               }

               var3 = var13;
            }

            int var9 = this.__f_c_b6c0a81146ab.getSize().__f_x_a83dd0ccbffe;
            int var11 = this.__f_c_b6c0a81146ab.getSize().__f_y_a83dd0ccbffe;
            this.__f_c_bcd551e8aabd = Emulator.getEmulator().newImage(var9, var11, false, 0);
            IGraphics2D var7;
            (var7 = this.__f_c_bcd551e8aabd.createGraphics()).setColor(65280, false);
            var7.setFont((IFont)var3);
            var7.drawString(this.__f_D_1431d97e48ad.getText(), 1, var11 >> 1);
            this.__f_c_b6c0a81146ab.redraw();
         }
      }
   }

   private void __m_w_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 2;
      var1.verticalAlignment = 2;
      GridData var2;
      (var2 = new GridData()).horizontalSpan = 3;
      var2.verticalAlignment = 2;
      var2.horizontalAlignment = 4;
      GridData var3;
      (var3 = new GridData()).horizontalSpan = 3;
      var3.verticalAlignment = 4;
      var3.grabExcessHorizontalSpace = true;
      var3.grabExcessVerticalSpace = false;
      var3.heightHint = 160;
      var3.horizontalAlignment = 4;
      GridData var4;
      (var4 = new GridData()).horizontalAlignment = 4;
      var4.grabExcessHorizontalSpace = true;
      var4.verticalAlignment = 2;
      GridData var5;
      (var5 = new GridData()).horizontalAlignment = 4;
      var5.verticalAlignment = 2;
      GridLayout var6;
      (var6 = new GridLayout()).numColumns = 3;
      this.__f_g_7641f0938bdc = new Composite(this.__f_a_9e1a1b1c14f3, 0);
      this.__f_g_7641f0938bdc.setLayout(var6);
      this.__f_c_3dc966a7ee27 = new CLabel(this.__f_g_7641f0938bdc, 0);
      this.__f_c_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_RECORDS_RMS_FOLDER", "RMS Folder:"));
      this.__f_c_3dc966a7ee27.setLayoutData(var5);
      this.__f_a_1431d97e48ad = new Text(this.__f_g_7641f0938bdc, 2048);
      this.__f_a_1431d97e48ad.setEditable(true);
      this.__f_a_1431d97e48ad.setEnabled(true);
      this.__f_a_1431d97e48ad.setLayoutData(var4);
      this.__f_a_1431d97e48ad.setText(this.__f_c_388008bbb2ba);
      this.__f_a_d1465aa3761e = new Button(this.__f_g_7641f0938bdc, 8388616);
      this.__f_a_d1465aa3761e.setText("...");
      this.__f_M_3dc966a7ee27 = new CLabel(this.__f_g_7641f0938bdc, 0);
      this.__f_M_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_RECORDS_RMS_TEXT", "All Records in current folder:"));
      this.__f_M_3dc966a7ee27.setLayoutData(var2);
      this.__f_a_d52a063246c0 = new Table(this.__f_g_7641f0938bdc, 2080);
      this.__f_a_d52a063246c0.setHeaderVisible(false);
      this.__f_a_d52a063246c0.setLayoutData(var3);
      this.__f_a_d52a063246c0.setLinesVisible(true);
      this.__f_s_d1465aa3761e = new Button(this.__f_g_7641f0938bdc, 8388608);
      this.__f_s_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_RECORDS_SELECT_ALL", "Select All"));
      this.__f_s_d1465aa3761e.addSelectionListener(new Recovered_12bd51f30db6(this));
      this.__f_r_d1465aa3761e = new Button(this.__f_g_7641f0938bdc, 8388608);
      this.__f_r_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_RECORDS_CLEAR_RECORD", "Clear Selected Records"));
      this.__f_r_d1465aa3761e.setLayoutData(var1);
      this.__f_r_d1465aa3761e.addSelectionListener(new Recovered_1a74b98650e7(this));
      new TableColumn(this.__f_a_d52a063246c0, 0).setWidth(200);
      this.__m_x_da8c82d5d403();
      this.__f_a_d1465aa3761e.addSelectionListener(new Recovered_c593404a325f(this));
   }

   private String __m_b_0e30dfc96608() {
      String var1;
      label32: {
         StringBuffer var10000;
         String var10001;
         if ((var1 = this.__f_a_1431d97e48ad.getText().trim()).startsWith(".")) {
            var10000 = new StringBuffer().append(Emulator.getAbsolutePath());
            var10001 = var1.substring(1);
         } else {
            if (!var1.startsWith("/") && !var1.startsWith("\\")) {
               break label32;
            }

            var10000 = new StringBuffer().append(Emulator.getAbsolutePath());
            var10001 = var1;
         }

         var1 = var10000.append(var10001).toString();
      }

      File var2;
      if (!(var2 = new File(var1)).exists() || !var2.isDirectory()) {
         var2.mkdirs();
      }

      var1 = var1 + "\\" + this.__m_a_0e30dfc96608();
      if (!(var2 = new File(var1)).exists() || !var2.isDirectory()) {
         var2.mkdirs();
      }

      return var1 + "\\";
   }

   private void __m_x_da8c82d5d403() {
      File var1;
      if ((var1 = new File(this.__m_b_0e30dfc96608())).exists() && var1.isDirectory()) {
         File[] var2;
         if ((var2 = var1.listFiles(new Recovered_aa087dfe7a0e(this))).length > this.__f_a_d52a063246c0.getItemCount()) {
            for(int var3 = var2.length - this.__f_a_d52a063246c0.getItemCount(); var3 > 0; --var3) {
               new TableItem(this.__f_a_d52a063246c0, 0);
            }
         } else {
            while(this.__f_a_d52a063246c0.getItemCount() > var2.length) {
               this.__f_a_d52a063246c0.remove(var2.length);
            }
         }

         for(int var5 = 0; var5 < var2.length; ++var5) {
            TableItem var4;
            (var4 = this.__f_a_d52a063246c0.getItem(var5)).setText(0, var2[var5].getName().substring(1));
            var4.setChecked(false);
         }
      }
   }

   private void __m_y_da8c82d5d403() {
      this.__f_h_7641f0938bdc = new Composite(this.__f_a_9e1a1b1c14f3, 0);
      this.__f_h_7641f0938bdc.setLayout(new GridLayout());
      this.__m_z_da8c82d5d403();
   }

   private void __m_z_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalSpan = 2;
      var1.verticalAlignment = 2;
      var1.horizontalAlignment = 2;
      GridData var2;
      (var2 = new GridData()).horizontalAlignment = 4;
      var2.grabExcessHorizontalSpace = true;
      var2.verticalAlignment = 2;
      GridData var3;
      (var3 = new GridData()).horizontalAlignment = 3;
      var3.verticalAlignment = 2;
      GridData var4;
      (var4 = new GridData()).horizontalAlignment = 4;
      var4.grabExcessHorizontalSpace = true;
      var4.verticalAlignment = 2;
      GridData var5;
      (var5 = new GridData()).horizontalAlignment = 3;
      var5.verticalAlignment = 2;
      GridData var6;
      (var6 = new GridData()).horizontalAlignment = 3;
      var6.verticalAlignment = 2;
      GridData var7;
      (var7 = new GridData()).horizontalAlignment = 4;
      var7.widthHint = 40;
      var7.grabExcessHorizontalSpace = true;
      var7.verticalAlignment = 2;
      GridData var8;
      (var8 = new GridData()).horizontalAlignment = 4;
      var8.widthHint = 50;
      var8.grabExcessHorizontalSpace = true;
      var8.verticalAlignment = 2;
      GridLayout var9;
      (var9 = new GridLayout()).numColumns = 4;
      GridData var10;
      (var10 = new GridData()).horizontalAlignment = 4;
      var10.grabExcessHorizontalSpace = true;
      var10.grabExcessVerticalSpace = true;
      var10.verticalAlignment = 1;
      this.__f_d_b5b0a2dd913a = new Group(this.__f_h_7641f0938bdc, 0);
      this.__f_d_b5b0a2dd913a.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_NETWORK_PROXY", "Proxy"));
      this.__f_d_b5b0a2dd913a.setLayout(var9);
      this.__f_d_b5b0a2dd913a.setLayoutData(var10);
      this.__f_N_3dc966a7ee27 = new CLabel(this.__f_d_b5b0a2dd913a, 0);
      this.__f_N_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_NETWORK_PROXY_TYPE", "ProxyType:"));
      this.__m_A_da8c82d5d403();
      this.__f_Q_3dc966a7ee27 = new CLabel(this.__f_d_b5b0a2dd913a, 0);
      this.__f_Q_3dc966a7ee27.setText("");
      this.__f_O_3dc966a7ee27 = new CLabel(this.__f_d_b5b0a2dd913a, 0);
      this.__f_O_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_NETWORK_HOST", "Host:"));
      this.__f_O_3dc966a7ee27.setLayoutData(var6);
      this.__f_E_1431d97e48ad = new Text(this.__f_d_b5b0a2dd913a, 2048);
      this.__f_E_1431d97e48ad.setLayoutData(var8);
      this.__f_E_1431d97e48ad.setText(Recovered_b68981c32a9a.__f_c_388008bbb2ba);
      this.__f_P_3dc966a7ee27 = new CLabel(this.__f_d_b5b0a2dd913a, 0);
      this.__f_P_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_NETWORK_PORT", "Port:"));
      this.__f_F_1431d97e48ad = new Text(this.__f_d_b5b0a2dd913a, 2048);
      this.__f_F_1431d97e48ad.setText(Recovered_b68981c32a9a.__f_d_388008bbb2ba);
      this.__f_F_1431d97e48ad.setLayoutData(var7);
      this.__f_R_3dc966a7ee27 = new CLabel(this.__f_d_b5b0a2dd913a, 0);
      this.__f_R_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_NETWORK_USERNAME", "Username:"));
      this.__f_R_3dc966a7ee27.setLayoutData(var5);
      this.__f_G_1431d97e48ad = new Text(this.__f_d_b5b0a2dd913a, 2048);
      this.__f_G_1431d97e48ad.setLayoutData(var4);
      this.__f_G_1431d97e48ad.setText(Recovered_b68981c32a9a.__f_f_388008bbb2ba);
      this.__f_S_3dc966a7ee27 = new CLabel(this.__f_d_b5b0a2dd913a, 0);
      this.__f_S_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_NETWORK_PASSWORD", "Password:"));
      this.__f_H_1431d97e48ad = new Text(this.__f_d_b5b0a2dd913a, 4196352);
      this.__f_H_1431d97e48ad.setText(Recovered_b68981c32a9a.__f_g_388008bbb2ba);
      this.__f_H_1431d97e48ad.setLayoutData(var7);
      this.__f_T_3dc966a7ee27 = new CLabel(this.__f_d_b5b0a2dd913a, 0);
      this.__f_T_3dc966a7ee27.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_NETWORK_DOMAIN", "Domain:"));
      this.__f_T_3dc966a7ee27.setLayoutData(var3);
      this.__f_I_1431d97e48ad = new Text(this.__f_d_b5b0a2dd913a, 2048);
      this.__f_I_1431d97e48ad.setLayoutData(var2);
      this.__f_I_1431d97e48ad.setText(Recovered_b68981c32a9a.__f_e_388008bbb2ba);
      this.__f_t_d1465aa3761e = new Button(this.__f_d_b5b0a2dd913a, 8388608);
      this.__f_t_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_NETWORK_CONNECT", "Connect"));
      this.__f_t_d1465aa3761e.setLayoutData(var1);
      this.__f_t_d1465aa3761e.addSelectionListener(new Recovered_6c307d0948d3(this));
      this.__f_e_71a78b07932d.addModifyListener(new Recovered_a65d7e13415b(this));
      this.__f_e_71a78b07932d.select(Recovered_b68981c32a9a.__f_g_a83dd0ccbffe);
   }

   private void __m_A_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.grabExcessHorizontalSpace = true;
      var1.horizontalSpan = 2;
      var1.verticalAlignment = 2;
      this.__f_e_71a78b07932d = new Combo(this.__f_d_b5b0a2dd913a, 8);
      this.__f_e_71a78b07932d.setLayoutData(var1);
      this.__f_e_71a78b07932d.add("None Proxy");
      this.__f_e_71a78b07932d.add("HTTP Proxy");
      this.__f_e_71a78b07932d.add("Socks5 Proxy");
   }

   private static void __m_B_da8c82d5d403() {
      System.getProperties().remove("http.proxyHost");
      System.getProperties().remove("http.proxyPort");
      System.getProperties().remove("http.auth.ntlm.domain");
      System.getProperties().remove("socksProxyHost");
      System.getProperties().remove("socksProxyPort");
   }

   private void __m_C_da8c82d5d403() {
      Emulator.getEmulator().getScreen();
      Recovered_c1aea3247ce9.__m_a_da8c82d5d403();
      if (this.__f_E_1431d97e48ad.getText().trim().length() < 1) {
         MessageBox var1;
         (var1 = new MessageBox(this.__f_a_8df0051b6e74)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_NETWORK_PROXY_TEST", "Proxy Test"));
         var1.setMessage(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_NETWORK_PROXY_EMPTY", "Empty proxy host!"));
         var1.open();
      } else {
         MessageBox var2;
         (var2 = new MessageBox(this.__f_a_8df0051b6e74)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_NETWORK_PROXY_TEST", "Proxy Test"));
         var2.setMessage(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_NETWORK_PROXY_UNIMP", "Proxy test is underimplemented!"));
         var2.open();
      }

      ((Recovered_c1aea3247ce9)Emulator.getEmulator().getScreen()).__m_b_da8c82d5d403();
   }

   private void __m_D_da8c82d5d403() {
      __m_B_da8c82d5d403();
      int var1 = Recovered_b68981c32a9a.__f_g_a83dd0ccbffe;
      if (Recovered_b68981c32a9a.__f_g_a83dd0ccbffe != 0) {
         if (var1 == 1) {
            System.setProperty("http.proxyHost", Recovered_b68981c32a9a.__f_c_388008bbb2ba);
            System.setProperty("http.proxyPort", Recovered_b68981c32a9a.__f_d_388008bbb2ba);
            if (Recovered_b68981c32a9a.__f_e_388008bbb2ba.length() > 0) {
               System.setProperty("http.auth.ntlm.domain", Recovered_b68981c32a9a.__f_e_388008bbb2ba);
            }
         } else if (var1 == 2) {
            System.setProperty("socksProxyHost", Recovered_b68981c32a9a.__f_c_388008bbb2ba);
            System.setProperty("socksProxyPort", Recovered_b68981c32a9a.__f_d_388008bbb2ba);
         }

         Authenticator.setDefault(new Recovered_32b7ebf8f9a9(this, Recovered_b68981c32a9a.__f_f_388008bbb2ba, Recovered_b68981c32a9a.__f_g_388008bbb2ba));
      }
   }

   static Combo __m_a_2baeb158b630(Recovered_fe44c87efafa var0) {
      return var0.__f_a_71a78b07932d;
   }

   static void __m_a_18bf950d0bc8(Recovered_fe44c87efafa var0) {
      var0.__m_e_da8c82d5d403();
   }

   static void __m_b_18bf950d0bc8(Recovered_fe44c87efafa var0) {
      var0.__m_a_da8c82d5d403();
   }

   static Shell __m_a_51e747ba0ae4(Recovered_fe44c87efafa var0) {
      return var0.__f_a_8df0051b6e74;
   }

   static Scale __m_a_db23af990ca3(Recovered_fe44c87efafa var0) {
      return var0.__f_a_f3c76cdb1144;
   }

   static CLabel __m_a_8896e5e7a76d(Recovered_fe44c87efafa var0) {
      return var0.__f_m_3dc966a7ee27;
   }

   static Combo __m_b_2baeb158b630(Recovered_fe44c87efafa var0) {
      return var0.__f_d_71a78b07932d;
   }

   static Text __m_a_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_k_1431d97e48ad;
   }

   static String[] __m_a_44c5829186c1() {
      return __f_a_0447afade992;
   }

   static Text __m_b_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_l_1431d97e48ad;
   }

   static Text __m_c_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_r_1431d97e48ad;
   }

   static Text __m_d_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_s_1431d97e48ad;
   }

   static Text __m_e_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_t_1431d97e48ad;
   }

   static Text __m_f_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_u_1431d97e48ad;
   }

   static Text __m_g_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_v_1431d97e48ad;
   }

   static Text __m_h_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_w_1431d97e48ad;
   }

   static Text __m_i_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_x_1431d97e48ad;
   }

   static Text __m_j_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_y_1431d97e48ad;
   }

   static Text __m_k_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_z_1431d97e48ad;
   }

   static Text __m_l_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_A_1431d97e48ad;
   }

   static Text __m_m_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_B_1431d97e48ad;
   }

   static Text __m_n_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_C_1431d97e48ad;
   }

   static Text __m_o_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_m_1431d97e48ad;
   }

   static Text __m_p_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_n_1431d97e48ad;
   }

   static Text __m_q_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_o_1431d97e48ad;
   }

   static Text __m_r_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_p_1431d97e48ad;
   }

   static Text __m_s_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_q_1431d97e48ad;
   }

   static void __m_c_18bf950d0bc8(Recovered_fe44c87efafa var0) {
      var0.__m_m_da8c82d5d403();
   }

   static void __m_d_18bf950d0bc8(Recovered_fe44c87efafa var0) {
      var0.__m_k_da8c82d5d403();
   }

   static void __m_a_3ba560e5955b(Recovered_fe44c87efafa var0, int var1) {
      var0.__m_a_d00df7729def(var1);
   }

   static IImage __m_a_6779356030f3(Recovered_fe44c87efafa var0) {
      return var0.__f_a_bcd551e8aabd;
   }

   static IImage __m_b_6779356030f3(Recovered_fe44c87efafa var0) {
      return var0.__f_b_bcd551e8aabd;
   }

   static IImage __m_c_6779356030f3(Recovered_fe44c87efafa var0) {
      return var0.__f_c_bcd551e8aabd;
   }

   static Table __m_a_b5e918a7c8b6(Recovered_fe44c87efafa var0) {
      return var0.__f_a_d52a063246c0;
   }

   static String __m_a_7a2b225ad697(Recovered_fe44c87efafa var0) {
      return var0.__m_b_0e30dfc96608();
   }

   static void __m_e_18bf950d0bc8(Recovered_fe44c87efafa var0) {
      var0.__m_x_da8c82d5d403();
   }

   static Text __m_t_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_a_1431d97e48ad;
   }

   static void __m_f_18bf950d0bc8(Recovered_fe44c87efafa var0) {
      var0.__m_C_da8c82d5d403();
   }

   static Combo __m_c_2baeb158b630(Recovered_fe44c87efafa var0) {
      return var0.__f_e_71a78b07932d;
   }

   static Text __m_u_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_E_1431d97e48ad;
   }

   static Text __m_v_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_F_1431d97e48ad;
   }

   static Text __m_w_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_G_1431d97e48ad;
   }

   static Text __m_x_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_H_1431d97e48ad;
   }

   static Text __m_y_43a86e857082(Recovered_fe44c87efafa var0) {
      return var0.__f_I_1431d97e48ad;
   }

   static Button __m_a_feef47d7e9ac(Recovered_fe44c87efafa var0) {
      return var0.__f_t_d1465aa3761e;
   }

   static void __m_g_18bf950d0bc8(Recovered_fe44c87efafa var0) {
      __m_B_da8c82d5d403();
   }
}
