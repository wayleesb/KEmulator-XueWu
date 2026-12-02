package emulator.ui.swt;

import emulator.Recovered_b756dad47687;
import emulator.debug.Recovered_c9400f346de9;
import emulator.graphics3D.Recovered_bb82f6304dab;
import emulator.graphics3D.Recovered_c1153893cdb8;
import emulator.graphics3D.view.Recovered_886b34ffba2f;
import javax.microedition.m3g.Background;
import javax.microedition.m3g.Camera;
import javax.microedition.m3g.Group;
import javax.microedition.m3g.Light;
import javax.microedition.m3g.Mesh;
import javax.microedition.m3g.Node;
import javax.microedition.m3g.Sprite3D;
import javax.microedition.m3g.Transform;
import javax.microedition.m3g.World;
import org.eclipse.swt.custom.SashForm;
import org.eclipse.swt.events.DisposeEvent;
import org.eclipse.swt.events.DisposeListener;
import org.eclipse.swt.events.MouseEvent;
import org.eclipse.swt.events.MouseMoveListener;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.graphics.Rectangle;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Canvas;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Menu;
import org.eclipse.swt.widgets.MenuItem;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Tree;
import org.eclipse.swt.widgets.TreeItem;

public final class Recovered_e56392851117 implements MouseMoveListener, DisposeListener {
   private Shell __f_a_8df0051b6e74 = null;
   private SashForm __f_a_de8cc1de3ad9 = null;
   private Composite __f_a_7641f0938bdc = null;
   private Menu __f_a_2fc499865879 = null;
   private Composite __f_b_7641f0938bdc = null;
   private Tree __f_a_98733ca8f266 = null;
   private Canvas __f_a_b6c0a81146ab = null;
   private Recovered_c9400f346de9 __f_a_27e70c58bc89;
   private Recovered_886b34ffba2f __f_a_7904185c6c9e;
   private Camera __f_a_23ebd5e86ddb = new Camera();
   private Transform __f_a_761b728e6cdc = new Transform();
   private Menu __f_b_2fc499865879 = null;
   private Menu __f_c_2fc499865879 = null;
   private Menu __f_d_2fc499865879 = null;
   private Menu __f_e_2fc499865879 = null;
   private boolean __f_a_bbeebd879e1d;
   private boolean __f_b_bbeebd879e1d;
   private boolean __f_c_bbeebd879e1d;
   private boolean __f_d_bbeebd879e1d;
   private int __f_a_a83dd0ccbffe;
   private int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;
   private float __f_a_f67ab10ad4e4;
   private float __f_b_f67ab10ad4e4;
   private float __f_c_f67ab10ad4e4;
   private float __f_d_f67ab10ad4e4;
   private float __f_e_f67ab10ad4e4;
   private float __f_f_f67ab10ad4e4;
   private Recovered_c1153893cdb8 __f_a_0ec23b80e14e = new Recovered_c1153893cdb8();
   private Background __f_a_d0200a815cd7 = null;
   private Node __f_a_fc7b74858bab = null;
   private Rectangle __f_a_ce18fec2d5c1;
   private MenuItem __f_a_19d3f5156a98;
   private MenuItem __f_b_19d3f5156a98;
   private MenuItem __f_c_19d3f5156a98;
   private MenuItem __f_d_19d3f5156a98;
   private MenuItem __f_e_19d3f5156a98;
   private MenuItem __f_f_19d3f5156a98;
   private MenuItem __f_g_19d3f5156a98;
   private MenuItem __f_h_19d3f5156a98;
   private MenuItem __f_i_19d3f5156a98;
   private MenuItem __f_j_19d3f5156a98;
   private MenuItem __f_k_19d3f5156a98;
   private MenuItem __f_l_19d3f5156a98;
   private MenuItem __f_m_19d3f5156a98;
   private MenuItem __f_n_19d3f5156a98;
   private MenuItem __f_o_19d3f5156a98;
   private MenuItem __f_p_19d3f5156a98;
   private MenuItem __f_q_19d3f5156a98;
   private int __f_d_a83dd0ccbffe;
   private int __f_e_a83dd0ccbffe;

   public Recovered_e56392851117() {
      this.__f_a_27e70c58bc89 = new Recovered_c9400f346de9();
      this.__f_a_7904185c6c9e = Recovered_886b34ffba2f.__m_a_b499dce5be7b();
   }

   private void __m_c_da8c82d5d403() {
      this.__f_c_bbeebd879e1d = true;
      this.__f_d_bbeebd879e1d = true;
      this.__f_a_a83dd0ccbffe = 0;
      this.__f_a_19d3f5156a98.setSelection(this.__f_c_bbeebd879e1d);
      this.__f_b_19d3f5156a98.setSelection(this.__f_d_bbeebd879e1d);
      this.__f_o_19d3f5156a98.setSelection(true);
      this.__f_q_19d3f5156a98.setEnabled(false);
      this.__f_b_a83dd0ccbffe = 0;
      this.__f_c_a83dd0ccbffe = 0;
      this.__f_e_19d3f5156a98.setSelection(true);
      this.__f_i_19d3f5156a98.setSelection(true);
      this.__m_d_da8c82d5d403();
   }

   private void __m_d_da8c82d5d403() {
      this.__f_a_f67ab10ad4e4 = 1.0F;
      this.__f_b_f67ab10ad4e4 = 100000.0F;
      this.__f_c_f67ab10ad4e4 = 50.0F;
      this.__m_e_da8c82d5d403();
      this.__f_d_f67ab10ad4e4 = 0.0F;
      this.__f_e_f67ab10ad4e4 = 0.0F;
      this.__f_f_f67ab10ad4e4 = 20.0F;
      this.__f_a_0ec23b80e14e.__m_a_f2b6a9055bcd(-10.0F, 1.0F, 0.0F, 0.0F);
      this.__f_a_761b728e6cdc.setIdentity();
      this.__f_a_761b728e6cdc
         .postRotateQuat(
            this.__f_a_0ec23b80e14e.__f_a_f67ab10ad4e4,
            this.__f_a_0ec23b80e14e.__f_b_f67ab10ad4e4,
            this.__f_a_0ec23b80e14e.__f_c_f67ab10ad4e4,
            this.__f_a_0ec23b80e14e.__f_d_f67ab10ad4e4
         );
      this.__f_a_761b728e6cdc.postTranslate(this.__f_d_f67ab10ad4e4, this.__f_e_f67ab10ad4e4, this.__f_f_f67ab10ad4e4);
   }

   private void __m_e_da8c82d5d403() {
      Rectangle var1;
      if ((var1 = this.__f_a_b6c0a81146ab.getClientArea()).width != 0 && var1.height != 0) {
         if (this.__f_c_a83dd0ccbffe == 0) {
            if (this.__f_c_f67ab10ad4e4 < 0.0F) {
               this.__f_c_f67ab10ad4e4 = 0.0F;
            }

            if (this.__f_c_f67ab10ad4e4 >= 180.0F) {
               this.__f_c_f67ab10ad4e4 = 179.99F;
            }

            this.__f_a_23ebd5e86ddb
               .setPerspective(this.__f_c_f67ab10ad4e4, (float)var1.width / (float)var1.height, this.__f_a_f67ab10ad4e4, this.__f_b_f67ab10ad4e4);
         } else {
            this.__f_a_23ebd5e86ddb
               .setParallel(this.__f_c_f67ab10ad4e4, (float)var1.width / (float)var1.height, this.__f_a_f67ab10ad4e4, this.__f_b_f67ab10ad4e4);
         }
      }
   }

   public final void __m_a_da8c82d5d403() {
      this.__m_i_da8c82d5d403();
      Display var1 = Display.getCurrent();
      this.__f_a_8df0051b6e74
         .setLocation(
            var1.getClientArea().width - this.__f_a_8df0051b6e74.getSize().__f_x_a83dd0ccbffe >> 1,
            var1.getClientArea().height - this.__f_a_8df0051b6e74.getSize().__f_y_a83dd0ccbffe >> 1
         );
      this.__f_a_8df0051b6e74.open();
      this.__f_a_8df0051b6e74.addDisposeListener(this);
      this.__m_c_da8c82d5d403();
      this.__m_f_da8c82d5d403();
      new Thread(new Recovered_3a440a6bd77f(this, null)).start();
      new Thread(new Recovered_bd9fe29698db(this, null)).start();

      while(!this.__f_a_8df0051b6e74.isDisposed()) {
         if (!var1.readAndDispatch()) {
            var1.sleep();
         }
      }
   }

   public final void __m_b_da8c82d5d403() {
      if (this.__f_a_8df0051b6e74 != null && !this.__f_a_8df0051b6e74.isDisposed()) {
         this.__f_a_8df0051b6e74.dispose();
      }
   }

   public final boolean __m_a_aae029aa0a82() {
      return this.__f_a_8df0051b6e74 != null && !this.__f_a_8df0051b6e74.isDisposed();
   }

   private void __m_f_da8c82d5d403() {
      this.__f_a_27e70c58bc89.__m_a_da8c82d5d403();
      this.__f_a_98733ca8f266.removeAll();

      for(int var1 = 0; var1 < this.__f_a_27e70c58bc89.__f_e_9710203407b8.size(); ++var1) {
         Node var2;
         String var3;
         var3 = (var3 = (var2 = (Node)this.__f_a_27e70c58bc89.__f_e_9710203407b8.get(var1)).getClass().getName()).substring(var3.lastIndexOf(".") + 1);
         TreeItem var4;
         (var4 = new TreeItem(this.__f_a_98733ca8f266, 0)).setText(var3 + "_" + var2.getUserID());
         var4.setData(var2);
         if (var2 instanceof Group) {
            new TreeItem(var4, 0);
         }
      }
   }

   private void __m_g_da8c82d5d403() {
      label32: {
         this.__f_a_d0200a815cd7 = null;
         this.__f_a_fc7b74858bab = null;
         Recovered_e56392851117 var10000;
         Node var10001;
         if (this.__f_a_98733ca8f266.getSelectionCount() > 0) {
            this.__f_a_fc7b74858bab = (Node)this.__f_a_98733ca8f266.getSelection()[0].getData();
            if (this.__f_a_fc7b74858bab instanceof Sprite3D || this.__f_a_fc7b74858bab instanceof Mesh || this.__f_a_fc7b74858bab instanceof Group) {
               break label32;
            }

            var10000 = this;
            var10001 = null;
         } else {
            if (this.__f_a_27e70c58bc89.__f_e_9710203407b8.size() <= 0) {
               break label32;
            }

            var10000 = this;
            var10001 = (Node)this.__f_a_27e70c58bc89.__f_e_9710203407b8.get(0);
         }

         var10000.__f_a_fc7b74858bab = var10001;
      }

      if (this.__f_a_fc7b74858bab != null) {
         if (this.__f_a_fc7b74858bab instanceof World) {
            World var1 = (World)this.__f_a_fc7b74858bab;
            this.__f_a_d0200a815cd7 = var1.getBackground();
            if (this.__f_a_a83dd0ccbffe == 0) {
               this.__f_a_7904185c6c9e.__m_a_25a86e60d6e3(var1);
            }
         } else {
            Light var2;
            (var2 = new Light()).setMode(128);
            Recovered_886b34ffba2f.__m_d_da8c82d5d403();
            Recovered_886b34ffba2f.__m_a_30104f2cc6f5(var2, null);
         }
      }

      this.__f_a_ce18fec2d5c1 = this.__f_a_b6c0a81146ab.getClientArea();
   }

   private void __m_h_da8c82d5d403() {
      if (!Recovered_886b34ffba2f.__m_a_aae029aa0a82()) {
         this.__f_a_7904185c6c9e.__m_a_da8c82d5d403();
      }

      this.__f_a_761b728e6cdc.setIdentity();
      this.__f_a_761b728e6cdc
         .postRotateQuat(
            this.__f_a_0ec23b80e14e.__f_a_f67ab10ad4e4,
            this.__f_a_0ec23b80e14e.__f_b_f67ab10ad4e4,
            this.__f_a_0ec23b80e14e.__f_c_f67ab10ad4e4,
            this.__f_a_0ec23b80e14e.__f_d_f67ab10ad4e4
         );
      this.__f_a_761b728e6cdc.postTranslate(this.__f_d_f67ab10ad4e4, this.__f_e_f67ab10ad4e4, this.__f_f_f67ab10ad4e4);
      Recovered_886b34ffba2f.__m_a_b40c22b005ab(this.__f_a_23ebd5e86ddb, this.__f_a_761b728e6cdc);
      this.__f_a_7904185c6c9e.__m_a_e990ca5718c9(this.__f_a_d0200a815cd7);
      if (this.__f_d_bbeebd879e1d) {
         this.__f_a_7904185c6c9e.__m_a_24a796ab4c1a(1.0F);
      }

      if (this.__f_a_fc7b74858bab != null) {
         try {
            this.__f_a_7904185c6c9e.__m_a_2f580d9d9ee0(this.__f_a_fc7b74858bab, null);
         } catch (Exception var3) {
         }
      }

      if (this.__f_c_bbeebd879e1d) {
         this.__f_a_7904185c6c9e.__m_a_df16004b03da(this.__f_a_ce18fec2d5c1.width >> 1, this.__f_a_ce18fec2d5c1.height >> 1);
         Camera var1;
         (var1 = new Camera())
            .setPerspective(50.0F, (float)(this.__f_a_ce18fec2d5c1.width >> 1) / (float)(this.__f_a_ce18fec2d5c1.height >> 1), 1.0F, 1000.0F);
         Transform var2;
         (var2 = new Transform())
            .postRotateQuat(
               this.__f_a_0ec23b80e14e.__f_a_f67ab10ad4e4,
               this.__f_a_0ec23b80e14e.__f_b_f67ab10ad4e4,
               this.__f_a_0ec23b80e14e.__f_c_f67ab10ad4e4,
               this.__f_a_0ec23b80e14e.__f_d_f67ab10ad4e4
            );
         var2.postTranslate(0.0F, 0.0F, 6.0F);
         Recovered_886b34ffba2f.__m_a_b40c22b005ab(var1, var2);
         this.__f_a_7904185c6c9e.__m_e_da8c82d5d403();
         this.__f_a_7904185c6c9e.__m_a_df16004b03da(this.__f_a_ce18fec2d5c1.width, this.__f_a_ce18fec2d5c1.height);
      }

      Recovered_886b34ffba2f.__m_b_da8c82d5d403();
   }

   private void __m_i_da8c82d5d403() {
      GridLayout var1;
      (var1 = new GridLayout()).numColumns = 1;
      var1.marginHeight = 2;
      var1.marginWidth = 2;
      this.__f_a_8df0051b6e74 = new Shell();
      this.__f_a_8df0051b6e74.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_TITLE", "M3G View"));
      this.__f_a_8df0051b6e74.setImage(new Image(Display.getCurrent(), this.getClass().getResourceAsStream("/res/icon")));
      this.__m_j_da8c82d5d403();
      this.__f_a_8df0051b6e74.setLayout(var1);
      this.__f_a_8df0051b6e74.setSize(new Point(600, 400));
      this.__f_a_2fc499865879 = new Menu(this.__f_a_8df0051b6e74, 2);
      MenuItem var2 = new MenuItem(this.__f_a_2fc499865879, 64);
      MenuItem var3;
      (var3 = new MenuItem(this.__f_a_2fc499865879, 64)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMERA", "Camera"));
      MenuItem var4;
      (var4 = new MenuItem(this.__f_a_2fc499865879, 64)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_LIGHT", "Light"));
      this.__f_d_2fc499865879 = new Menu(var4);
      this.__f_o_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 16);
      this.__f_o_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_LIGHT_SCENE", "Scene Graphics"));
      this.__f_o_19d3f5156a98.addSelectionListener(new Recovered_65ee20db8501(this));
      this.__f_p_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 16);
      this.__f_p_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_LIGHT_VIEW", "Viewer Light"));
      this.__f_p_19d3f5156a98.addSelectionListener(new Recovered_2c3a5def529e(this));
      new MenuItem(this.__f_d_2fc499865879, 2);
      this.__f_q_19d3f5156a98 = new MenuItem(this.__f_d_2fc499865879, 8);
      this.__f_q_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_LIGHT_SETTING", "Light Setting"));
      var4.setMenu(this.__f_d_2fc499865879);
      this.__f_c_2fc499865879 = new Menu(var3);
      this.__f_e_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 16);
      this.__f_e_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMERA_ORBIT", "Orbit") + "\t(1)");
      this.__f_e_19d3f5156a98.setAccelerator(49);
      this.__f_e_19d3f5156a98.addSelectionListener(new Recovered_d5834998f88e(this));
      this.__f_f_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 16);
      this.__f_f_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMERA_PAN", "Pan") + "\t(2)");
      this.__f_f_19d3f5156a98.setAccelerator(50);
      this.__f_f_19d3f5156a98.addSelectionListener(new Recovered_4e811493a756(this));
      this.__f_g_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 16);
      this.__f_g_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMERA_DOLLY", "Dolly") + "\t(3)");
      this.__f_g_19d3f5156a98.setAccelerator(51);
      this.__f_g_19d3f5156a98.addSelectionListener(new Recovered_fd87539d1633(this));
      this.__f_h_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 16);
      this.__f_h_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMERA_ZOOM", "Zoom") + "\t(4)");
      this.__f_h_19d3f5156a98.setAccelerator(52);
      this.__f_h_19d3f5156a98.addSelectionListener(new Recovered_74d8d2e30a57(this));
      new MenuItem(this.__f_c_2fc499865879, 2);
      MenuItem var5;
      (var5 = new MenuItem(this.__f_c_2fc499865879, 64)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMERA_PROJECTION", "Projection Mode"));
      this.__f_e_2fc499865879 = new Menu(var5);
      this.__f_i_19d3f5156a98 = new MenuItem(this.__f_e_2fc499865879, 16);
      this.__f_i_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMERA_PERSPECTIVE", "Perspective Projection"));
      this.__f_i_19d3f5156a98.addSelectionListener(new Recovered_f93b8d71849b(this));
      this.__f_j_19d3f5156a98 = new MenuItem(this.__f_e_2fc499865879, 16);
      this.__f_j_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMERA_PARALLEL", "Parallel Projection"));
      this.__f_j_19d3f5156a98.addSelectionListener(new Recovered_3e161f46cc2d(this));
      var5.setMenu(this.__f_e_2fc499865879);
      new MenuItem(this.__f_c_2fc499865879, 2);
      this.__f_k_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_k_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMERA_CLIP_PLANES", "Clipping Planes") + "\tC");
      this.__f_k_19d3f5156a98.setAccelerator(67);
      this.__f_k_19d3f5156a98.addSelectionListener(new Recovered_87e1d5fe9a80(this));
      this.__f_l_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_l_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMEAR_FIELD_OF_VIEW", "Field of View") + "\tF");
      this.__f_l_19d3f5156a98.setAccelerator(70);
      this.__f_l_19d3f5156a98.addSelectionListener(new Recovered_73aebb7e6b80(this));
      this.__f_m_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_m_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMEAR_POSITION", "Camera Position") + "\tP");
      this.__f_m_19d3f5156a98.setAccelerator(80);
      this.__f_m_19d3f5156a98.addSelectionListener(new Recovered_1df7d126b25e(this));
      new MenuItem(this.__f_c_2fc499865879, 2);
      this.__f_n_19d3f5156a98 = new MenuItem(this.__f_c_2fc499865879, 8);
      this.__f_n_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_CAMEAR_RESET", "Reset Camera") + "\tR");
      this.__f_n_19d3f5156a98.setAccelerator(82);
      this.__f_n_19d3f5156a98.addSelectionListener(new Recovered_d286bf36f786(this));
      var3.setMenu(this.__f_c_2fc499865879);
      this.__f_b_2fc499865879 = new Menu(var2);
      this.__f_a_19d3f5156a98 = new MenuItem(this.__f_b_2fc499865879, 32);
      this.__f_a_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_DISPLAY_COORDINATE", "Coordinate Axis"));
      this.__f_a_19d3f5156a98.addSelectionListener(new Recovered_23015f4bd6ce(this));
      this.__f_b_19d3f5156a98 = new MenuItem(this.__f_b_2fc499865879, 32);
      this.__f_b_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_DISPLAY_SHOW_GRID", "Show Grid"));
      this.__f_b_19d3f5156a98.addSelectionListener(new Recovered_90a2fd600458(this));
      this.__f_c_19d3f5156a98 = new MenuItem(this.__f_b_2fc499865879, 32);
      this.__f_c_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_DISPLAY_SHOW_XRAY", "Show Xray") + "\tX");
      this.__f_c_19d3f5156a98.setAccelerator(88);
      this.__f_c_19d3f5156a98.addSelectionListener(new Recovered_55d861800d60(this));
      new MenuItem(this.__f_b_2fc499865879, 2);
      this.__f_d_19d3f5156a98 = new MenuItem(this.__f_b_2fc499865879, 8);
      this.__f_d_19d3f5156a98.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_DISPLAY_UPDATE_WORLD", "Update World") + "\tF5");
      this.__f_d_19d3f5156a98.setAccelerator(16777230);
      this.__f_d_19d3f5156a98.addSelectionListener(new Recovered_566b0e7307bb(this));
      var2.setMenu(this.__f_b_2fc499865879);
      var2.setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_DISPLAY", "Display"));
      this.__f_a_8df0051b6e74.setMenuBar(this.__f_a_2fc499865879);
      this.__f_a_8df0051b6e74.addShellListener(new Recovered_e3be6fd13608(this));
   }

   private void __m_j_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.grabExcessVerticalSpace = true;
      var1.grabExcessHorizontalSpace = true;
      var1.verticalAlignment = 4;
      this.__f_a_de8cc1de3ad9 = new SashForm(this.__f_a_8df0051b6e74, 0);
      this.__f_a_de8cc1de3ad9.setLayoutData(var1);
      this.__m_k_da8c82d5d403();
      this.__m_l_da8c82d5d403();
      this.__f_a_de8cc1de3ad9.setWeights(new int[]{3, 7});
   }

   private void __m_k_da8c82d5d403() {
      GridLayout var1;
      (var1 = new GridLayout()).numColumns = 1;
      var1.marginHeight = 0;
      var1.marginWidth = 0;
      GridData var2;
      (var2 = new GridData()).horizontalAlignment = 4;
      var2.grabExcessHorizontalSpace = true;
      var2.grabExcessVerticalSpace = true;
      var2.verticalAlignment = 4;
      this.__f_a_7641f0938bdc = new Composite(this.__f_a_de8cc1de3ad9, 0);
      this.__f_a_7641f0938bdc.setLayout(var1);
      this.__f_a_98733ca8f266 = new Tree(this.__f_a_7641f0938bdc, 2048);
      this.__f_a_98733ca8f266.setHeaderVisible(false);
      this.__f_a_98733ca8f266.setLayoutData(var2);
      this.__f_a_98733ca8f266.setLinesVisible(false);
      this.__f_a_98733ca8f266.addListener(17, new Recovered_fca4666ea7cb(this));
      this.__f_a_98733ca8f266.addMouseListener(new Recovered_5bd230ba280b(this));
   }

   private void __m_l_da8c82d5d403() {
      GridLayout var1;
      (var1 = new GridLayout()).marginWidth = 0;
      var1.marginHeight = 0;
      this.__f_b_7641f0938bdc = new Composite(this.__f_a_de8cc1de3ad9, 0);
      this.__m_m_da8c82d5d403();
      this.__f_b_7641f0938bdc.setLayout(var1);
   }

   private void __m_m_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.grabExcessHorizontalSpace = true;
      var1.grabExcessVerticalSpace = true;
      var1.verticalAlignment = 4;
      this.__f_a_b6c0a81146ab = new Canvas(this.__f_b_7641f0938bdc, 264192);
      this.__f_a_b6c0a81146ab.setLayoutData(var1);
      this.__f_a_b6c0a81146ab.addMouseMoveListener(this);
      this.__f_a_b6c0a81146ab.addMouseListener(new Recovered_98a86973f341(this));
      this.__f_a_b6c0a81146ab.addControlListener(new Recovered_268469694590(this));
      this.__f_a_b6c0a81146ab.addListener(12, new Recovered_cd9bc9674b85(this));
      this.__f_a_b6c0a81146ab.addListener(37, new Recovered_f5da4b7cc909(this));
   }

   public final void mouseMove(MouseEvent var1) {
      if (this.__f_a_bbeebd879e1d) {
         if ((var1.stateMask & 524288) != 0) {
            int var2 = this.__f_d_a83dd0ccbffe - var1.__f_x_a83dd0ccbffe;
            int var3 = this.__f_e_a83dd0ccbffe - var1.__f_y_a83dd0ccbffe;
            this.__m_a_df16004b03da(var2, var3);
            this.__f_d_a83dd0ccbffe = var1.__f_x_a83dd0ccbffe;
            this.__f_e_a83dd0ccbffe = var1.__f_y_a83dd0ccbffe;
         }
      }
   }

   private void __m_a_df16004b03da(int var1, int var2) {
      Recovered_c1153893cdb8 var3 = new Recovered_c1153893cdb8();
      switch(this.__f_b_a83dd0ccbffe) {
         case 0:
            if (Math.abs(var1) > Math.abs(var2)) {
               var3.__m_a_f2b6a9055bcd((float)var1 / 2.0F, 0.0F, 1.0F, 0.0F);
               var3.__m_b_d51e56a7566e(this.__f_a_0ec23b80e14e);
               this.__f_a_0ec23b80e14e.__m_a_d51e56a7566e(var3);
               return;
            }

            if (var2 != 0) {
               Recovered_bb82f6304dab var4 = this.__m_a_d2237f520f6c(this.__f_a_0ec23b80e14e);
               var3.__m_a_f2b6a9055bcd(-((float)var2) / 2.0F, var4.__f_a_f67ab10ad4e4, var4.__f_b_f67ab10ad4e4, var4.__f_c_f67ab10ad4e4);
               var3.__m_b_d51e56a7566e(this.__f_a_0ec23b80e14e);
               if (this.__m_a_d2237f520f6c(var3).__m_a_aae029aa0a82()) {
                  this.__f_a_0ec23b80e14e.__m_a_d51e56a7566e(var3);
                  return;
               }
            }
            break;
         case 1:
            this.__f_d_f67ab10ad4e4 += (float)var1 / 10.0F;
            this.__f_e_f67ab10ad4e4 -= (float)var2 / 10.0F;
            return;
         case 2:
            if (this.__f_c_a83dd0ccbffe == 0) {
               this.__f_f_f67ab10ad4e4 -= (float)var1 / 10.0F;
               return;
            }
            break;
         case 3:
            this.__f_c_f67ab10ad4e4 -= (float)var1 / 10.0F;
            if (this.__f_c_f67ab10ad4e4 <= 0.0F || this.__f_c_f67ab10ad4e4 >= 180.0F && this.__f_c_a83dd0ccbffe == 0) {
               this.__f_c_f67ab10ad4e4 += (float)var1 / 10.0F;
            }

            this.__m_e_da8c82d5d403();
      }
   }

   private Recovered_bb82f6304dab __m_a_d2237f520f6c(Recovered_c1153893cdb8 var1) {
      Recovered_bb82f6304dab var2 = new Recovered_bb82f6304dab(this.__f_d_f67ab10ad4e4, this.__f_e_f67ab10ad4e4, this.__f_f_f67ab10ad4e4, 1.0F);
      Recovered_bb82f6304dab var3 = new Recovered_bb82f6304dab();
      Transform var4;
      (var4 = new Transform()).postRotateQuat(var1.__f_a_f67ab10ad4e4, var1.__f_b_f67ab10ad4e4, var1.__f_c_f67ab10ad4e4, var1.__f_d_f67ab10ad4e4);
      var4.postTranslate(this.__f_d_f67ab10ad4e4, this.__f_e_f67ab10ad4e4, this.__f_f_f67ab10ad4e4);
      var4.getImpl().__m_a_84e12e335099(var2);
      var3.__m_b_396c2cafe22a(var2, Recovered_bb82f6304dab.__f_b_44f583e4a9f8);
      return var3;
   }

   public final void widgetDisposed(DisposeEvent var1) {
      this.__m_b_da8c82d5d403();
   }

   static Canvas __m_a_bc8200973731(Recovered_e56392851117 var0) {
      return var0.__f_a_b6c0a81146ab;
   }

   static boolean __m_a_a9bbb128eddb(Recovered_e56392851117 var0) {
      return var0.__f_a_bbeebd879e1d;
   }

   static boolean __m_b_a9bbb128eddb(Recovered_e56392851117 var0) {
      return var0.__f_b_bbeebd879e1d;
   }

   static void __m_a_01bbc6d1c9f4(Recovered_e56392851117 var0) {
      var0.__m_g_da8c82d5d403();
   }

   static boolean __m_a_b0bb745770d7(Recovered_e56392851117 var0, boolean var1) {
      return var0.__f_b_bbeebd879e1d = var1;
   }

   static boolean __m_b_b0bb745770d7(Recovered_e56392851117 var0, boolean var1) {
      return var0.__f_a_bbeebd879e1d = var1;
   }

   static Recovered_886b34ffba2f __m_a_49d903da252f(Recovered_e56392851117 var0) {
      return var0.__f_a_7904185c6c9e;
   }

   static void __m_b_01bbc6d1c9f4(Recovered_e56392851117 var0) {
      var0.__m_h_da8c82d5d403();
   }

   static int __m_a_dc1d5ddd277d(Recovered_e56392851117 var0, int var1) {
      return var0.__f_a_a83dd0ccbffe = var1;
   }

   static int __m_b_dc1d5ddd277d(Recovered_e56392851117 var0, int var1) {
      return var0.__f_b_a83dd0ccbffe = var1;
   }

   static int __m_c_dc1d5ddd277d(Recovered_e56392851117 var0, int var1) {
      return var0.__f_c_a83dd0ccbffe = var1;
   }

   static MenuItem __m_a_10587eb89986(Recovered_e56392851117 var0) {
      return var0.__f_g_19d3f5156a98;
   }

   static void __m_c_01bbc6d1c9f4(Recovered_e56392851117 var0) {
      var0.__m_e_da8c82d5d403();
   }

   static Shell __m_a_544293ddbbc2(Recovered_e56392851117 var0) {
      return var0.__f_a_8df0051b6e74;
   }

   static float __m_a_f8f750c76713(Recovered_e56392851117 var0) {
      return var0.__f_a_f67ab10ad4e4;
   }

   static float __m_b_f8f750c76713(Recovered_e56392851117 var0) {
      return var0.__f_b_f67ab10ad4e4;
   }

   static int __m_a_7b607d303244(Recovered_e56392851117 var0) {
      return var0.__f_c_a83dd0ccbffe;
   }

   static float __m_a_c1dac390f4ea(Recovered_e56392851117 var0, float var1) {
      return var0.__f_a_f67ab10ad4e4 = var1;
   }

   static float __m_b_c1dac390f4ea(Recovered_e56392851117 var0, float var1) {
      return var0.__f_b_f67ab10ad4e4 = var1;
   }

   static float __m_c_f8f750c76713(Recovered_e56392851117 var0) {
      return var0.__f_c_f67ab10ad4e4;
   }

   static float __m_c_c1dac390f4ea(Recovered_e56392851117 var0, float var1) {
      return var0.__f_c_f67ab10ad4e4 = var1;
   }

   static float __m_d_f8f750c76713(Recovered_e56392851117 var0) {
      return var0.__f_d_f67ab10ad4e4;
   }

   static float __m_e_f8f750c76713(Recovered_e56392851117 var0) {
      return var0.__f_e_f67ab10ad4e4;
   }

   static float __m_f_f8f750c76713(Recovered_e56392851117 var0) {
      return var0.__f_f_f67ab10ad4e4;
   }

   static float __m_d_c1dac390f4ea(Recovered_e56392851117 var0, float var1) {
      return var0.__f_d_f67ab10ad4e4 = var1;
   }

   static float __m_e_c1dac390f4ea(Recovered_e56392851117 var0, float var1) {
      return var0.__f_e_f67ab10ad4e4 = var1;
   }

   static float __m_f_c1dac390f4ea(Recovered_e56392851117 var0, float var1) {
      return var0.__f_f_f67ab10ad4e4 = var1;
   }

   static void __m_d_01bbc6d1c9f4(Recovered_e56392851117 var0) {
      var0.__m_d_da8c82d5d403();
   }

   static boolean __m_c_b0bb745770d7(Recovered_e56392851117 var0, boolean var1) {
      return var0.__f_c_bbeebd879e1d = var1;
   }

   static MenuItem __m_b_10587eb89986(Recovered_e56392851117 var0) {
      return var0.__f_a_19d3f5156a98;
   }

   static boolean __m_d_b0bb745770d7(Recovered_e56392851117 var0, boolean var1) {
      return var0.__f_d_bbeebd879e1d = var1;
   }

   static MenuItem __m_c_10587eb89986(Recovered_e56392851117 var0) {
      return var0.__f_b_19d3f5156a98;
   }

   static MenuItem __m_d_10587eb89986(Recovered_e56392851117 var0) {
      return var0.__f_c_19d3f5156a98;
   }

   static void __m_e_01bbc6d1c9f4(Recovered_e56392851117 var0) {
      var0.__m_f_da8c82d5d403();
   }

   static Tree __m_a_7de9bb1a83f9(Recovered_e56392851117 var0) {
      return var0.__f_a_98733ca8f266;
   }

   static int __m_b_7b607d303244(Recovered_e56392851117 var0) {
      return var0.__f_b_a83dd0ccbffe++;
   }

   static int __m_d_dc1d5ddd277d(Recovered_e56392851117 var0, int var1) {
      return var0.__f_b_a83dd0ccbffe %= var1;
   }

   static int __m_c_7b607d303244(Recovered_e56392851117 var0) {
      return var0.__f_b_a83dd0ccbffe;
   }

   static MenuItem __m_e_10587eb89986(Recovered_e56392851117 var0) {
      return var0.__f_h_19d3f5156a98;
   }

   static MenuItem __m_f_10587eb89986(Recovered_e56392851117 var0) {
      return var0.__f_e_19d3f5156a98;
   }

   static MenuItem __m_g_10587eb89986(Recovered_e56392851117 var0) {
      return var0.__f_f_19d3f5156a98;
   }

   static int __m_e_dc1d5ddd277d(Recovered_e56392851117 var0, int var1) {
      return var0.__f_d_a83dd0ccbffe = var1;
   }

   static int __m_f_dc1d5ddd277d(Recovered_e56392851117 var0, int var1) {
      return var0.__f_e_a83dd0ccbffe = var1;
   }

   static float __m_g_c1dac390f4ea(Recovered_e56392851117 var0, float var1) {
      return var0.__f_c_f67ab10ad4e4 += var1;
   }

   static float __m_h_c1dac390f4ea(Recovered_e56392851117 var0, float var1) {
      return var0.__f_c_f67ab10ad4e4 -= var1;
   }
}
