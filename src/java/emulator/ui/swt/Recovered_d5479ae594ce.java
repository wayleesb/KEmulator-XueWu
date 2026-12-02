package emulator.ui.swt;

import emulator.Recovered_b756dad47687;
import emulator.debug.Recovered_00c4f6dde685;
import emulator.debug.Recovered_94e3d4b62a1a;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Stack;
import java.util.Vector;
import org.eclipse.swt.custom.CLabel;
import org.eclipse.swt.custom.TreeEditor;
import org.eclipse.swt.events.DisposeEvent;
import org.eclipse.swt.events.DisposeListener;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;
import org.eclipse.swt.widgets.Tree;
import org.eclipse.swt.widgets.TreeColumn;
import org.eclipse.swt.widgets.TreeItem;

public final class Recovered_d5479ae594ce implements Runnable, DisposeListener {
   private Shell __f_a_8df0051b6e74;
   private Shell __f_b_8df0051b6e74 = null;
   private Combo __f_a_71a78b07932d = null;
   private Text __f_a_1431d97e48ad = null;
   private CLabel __f_a_3dc966a7ee27 = null;
   private Button __f_a_d1465aa3761e = null;
   private Button __f_b_d1465aa3761e = null;
   private Display __f_a_7d787484605e;
   private boolean __f_c_bbeebd879e1d;
   private Hashtable __f_a_95b43b6092b0;
   private int __f_a_a83dd0ccbffe;
   private Tree __f_a_98733ca8f266 = null;
   private TreeEditor __f_a_9b957f69ed5a = null;
   private Recovered_d5479ae594ce __f_a_5de2d1396c46;
   private String __f_a_388008bbb2ba;
   public static Vector __f_a_9710203407b8 = new Vector();
   private boolean __f_d_bbeebd879e1d;
   boolean __f_a_bbeebd879e1d;
   boolean __f_b_bbeebd879e1d;

   public Recovered_d5479ae594ce(Object var1) {
      if (var1 != null) {
         this.__f_a_7d787484605e = Recovered_a484ab02a16b.__m_a_25214301954c();
         this.__f_a_a83dd0ccbffe = 0;
         this.__f_a_95b43b6092b0 = new Hashtable();
         Recovered_94e3d4b62a1a var2;
         (var2 = new Recovered_94e3d4b62a1a(var1.getClass().getName(), var1)).__m_a_eef0755b5b4f(null);
         this.__f_a_95b43b6092b0.put(var1.toString(), var2);
         this.__f_a_5de2d1396c46 = this;
      }
   }

   private void __m_b_da8c82d5d403() {
      this.__f_a_388008bbb2ba = this.__f_a_71a78b07932d.getText();
      Recovered_94e3d4b62a1a var1;
      (var1 = (Recovered_94e3d4b62a1a)this.__f_a_95b43b6092b0.get(this.__f_a_388008bbb2ba))
         .__m_a_eef0755b5b4f(this.__f_a_d1465aa3761e.getSelection() ? this.__f_a_1431d97e48ad.getText() : null);
      this.__f_a_98733ca8f266.removeAll();

      for(int var3 = 0; var3 < var1.__m_a_e485f2e1f163().size(); ++var3) {
         Object var4;
         TreeItem var10000;
         byte var10001;
         String var10002;
         if ((var4 = var1.__m_a_e485f2e1f163().get(var3)) instanceof Field) {
            Field var2 = (Field)var1.__m_a_e485f2e1f163().get(var3);
            TreeItem var5;
            (var5 = new TreeItem(this.__f_a_98733ca8f266, 0)).setText(0, var2.getName());
            if (this.__f_a_a83dd0ccbffe != 0) {
               continue;
            }

            this.__f_a_98733ca8f266.getItem(var3).setText(2, Recovered_00c4f6dde685.__m_a_514a84142616(var2.getType()));
            if (!var2.getType().isArray()) {
               continue;
            }

            var10000 = new TreeItem(var5, 0);
            var10001 = 0;
            var10002 = "";
         } else {
            new TreeItem(this.__f_a_98733ca8f266, 0).setText(0, var4.getClass().getName());
            if (this.__f_a_a83dd0ccbffe != 0) {
               continue;
            }

            var10000 = this.__f_a_98733ca8f266.getItem(var3);
            var10001 = 2;
            var10002 = var4.getClass().getName();
         }

         var10000.setText(var10001, var10002);
      }
   }

   private void __m_a_7e594db26d6a(Recovered_94e3d4b62a1a var1, Field var2, TreeItem var3) {
      String var5 = Recovered_00c4f6dde685.__m_a_514a84142616(var2.getType());
      if (var2.getType().isArray()) {
         Object var4 = Recovered_00c4f6dde685.__m_a_69050020ec7c(var1.__m_a_0502b11602e6(), var2);
         var5 = var5.substring(0, var5.length() - 2);
         var5 = __m_a_ccce4b836c60(var4, var5);
         __m_a_4fc22fefb60d(var4, var5, var3);
      }
   }

   private static String __m_a_ccce4b836c60(Object var0, String var1) {
      if (var1.equalsIgnoreCase("java.lang.Object")) {
         try {
            String var2;
            int var3;
            if (Array.getLength(var0) > 0 && (var3 = (var2 = Array.get(var0, 0).toString()).indexOf(64)) != -1) {
               var1 = Recovered_00c4f6dde685.__m_a_7b622a9996ce(var2.substring(0, var3));
            }
         } catch (Exception var4) {
         }
      }

      return var1;
   }

   private static void __m_a_4fc22fefb60d(Object var0, String var1, TreeItem var2) {
      var2.removeAll();
      if (var0 != null) {
         int var3 = Array.getLength(var0);

         for(int var4 = 0; var4 < var3; ++var4) {
            TreeItem var5;
            (var5 = new TreeItem(var2, 0)).setText(0, Integer.toString(var4));
            var5.setText(2, var1);
            if (var1.charAt(var1.length() - 1) == ']') {
               new TreeItem(var5, 0).setText(0, "");
            }
         }
      } else {
         new TreeItem(var2, 0).setText(0, "");
      }
   }

   private void __m_a_39cd751fa0e1(TreeItem var1) {
      Recovered_94e3d4b62a1a var2 = (Recovered_94e3d4b62a1a)this.__f_a_95b43b6092b0.get(this.__f_a_388008bbb2ba);
      if (var1.getParentItem() == null) {
         int var10 = var1.getParent().indexOf(var1);
         Field var11 = (Field)var2.__m_a_e485f2e1f163().get(var10);
         this.__m_a_7e594db26d6a(var2, var11, var1);
      } else {
         TreeItem var3 = var1;

         Stack var5;
         for(var5 = new Stack(); var3.getParentItem() != null; var3 = var3.getParentItem()) {
            var5.push(var3);
         }

         int var6 = var3.getParent().indexOf(var3);
         Field var7 = (Field)var2.__m_a_e485f2e1f163().get(var6);
         Object var4 = Recovered_00c4f6dde685.__m_a_69050020ec7c(var2.__m_a_0502b11602e6(), var7);
         String var8;
         var8 = (var8 = Recovered_00c4f6dde685.__m_a_514a84142616(var7.getType())).substring(0, var8.length() - 2);
         String var10000 = __m_a_ccce4b836c60(var4, var8);

         while(true) {
            var8 = var10000;
            if (var5.isEmpty()) {
               __m_a_4fc22fefb60d(var4, var8, var1);
               return;
            }

            var6 = (var3 = (TreeItem)var5.pop()).getParentItem().indexOf(var3);
            var4 = Array.get(var4, var6);
            var10000 = var8.substring(0, var8.length() - 2);
         }
      }
   }

   public final void __m_a_628a157f651b(TreeItem[] var1) {
      if (var1 != null && var1.length != 0) {
         Recovered_94e3d4b62a1a var2 = (Recovered_94e3d4b62a1a)this.__f_a_95b43b6092b0.get(this.__f_a_388008bbb2ba);
         Object var3 = null;
         Class var4;
         if (var1[0].getParentItem() == null) {
            int var5 = var1[0].getParent().indexOf(var1[0]);
            Field var6 = (Field)var2.__m_a_e485f2e1f163().get(var5);
            var3 = Recovered_00c4f6dde685.__m_a_69050020ec7c(var2.__m_a_0502b11602e6(), var6);
            var4 = var6.getType();
         } else {
            TreeItem var10 = var1[0];

            Stack var12;
            for(var12 = new Stack(); var10.getParentItem() != null; var10 = var10.getParentItem()) {
               var12.push(var10);
            }

            int var7 = var10.getParent().indexOf(var10);
            Field var8 = (Field)var2.__m_a_e485f2e1f163().get(var7);

            for(var4 = (var3 = Recovered_00c4f6dde685.__m_a_69050020ec7c(var2.__m_a_0502b11602e6(), var8)).getClass().getComponentType();
               !var12.isEmpty();
               var3 = Array.get(var3, var7)
            ) {
               var7 = (var10 = (TreeItem)var12.pop()).getParentItem().indexOf(var10);
               var4 = var3.getClass().getComponentType();
            }
         }

         if (var3 != null && Recovered_00c4f6dde685.__m_a_53171c618a26(var4)) {
            new Recovered_d5479ae594ce(var3).__m_a_819a5dfc021f(this.__f_a_8df0051b6e74);
         }
      }
   }

   private void __m_b_628a157f651b(TreeItem[] var1) {
      if (var1 != null && var1.length != 0) {
         TreeItem var2 = var1[0];
         Text var3;
         (var3 = new Text(this.__f_a_98733ca8f266, 0)).setText(var2.getText(1));
         var3.selectAll();
         var3.setFocus();
         var3.addFocusListener(new Recovered_91383a563784(this, var2, var3));
         var3.addKeyListener(new Recovered_c9b36575467d(this, var2, var3));
         this.__f_a_9b957f69ed5a.setEditor(var3, var2, 1);
      }
   }

   private void __m_a_c93fd78948ec(TreeItem var1, String var2) {
      Recovered_94e3d4b62a1a var3 = (Recovered_94e3d4b62a1a)this.__f_a_95b43b6092b0.get(this.__f_a_388008bbb2ba);
      Object var4 = null;
      this.__f_a_bbeebd879e1d = true;
      if (var1.getParentItem() == null) {
         int var5 = var1.getParent().indexOf(var1);
         Field var6 = (Field)var3.__m_a_e485f2e1f163().get(var5);
         Recovered_00c4f6dde685.__m_a_a04afd9744d5(var3.__m_a_0502b11602e6(), var6, var2);
      } else {
         TreeItem var10 = var1;

         Stack var12;
         for(var12 = new Stack(); var10.getParentItem() != null; var10 = var10.getParentItem()) {
            var12.push(var10);
         }

         int var7 = var10.getParent().indexOf(var10);
         Field var8 = (Field)var3.__m_a_e485f2e1f163().get(var7);
         Object var10000 = Recovered_00c4f6dde685.__m_a_69050020ec7c(var3.__m_a_0502b11602e6(), var8);

         label26:
         while(true) {
            var4 = var10000;

            do {
               if (var12.isEmpty()) {
                  if (var4 != null) {
                     Recovered_00c4f6dde685.__m_a_4f04a5aa0cc9(var4, var7, var2);
                  }
                  break label26;
               }

               var7 = (var10 = (TreeItem)var12.pop()).getParentItem().indexOf(var10);
            } while(var12.isEmpty());

            var10000 = Array.get(var4, var7);
         }
      }

      this.__f_a_bbeebd879e1d = false;
   }

   public final void __m_a_819a5dfc021f(Shell var1) {
      label27: {
         Shell var10000;
         int var10001;
         int var10002;
         label26: {
            this.__m_d_da8c82d5d403();
            this.__m_c_da8c82d5d403();
            switch(this.__f_a_a83dd0ccbffe) {
               case 0:
                  this.__f_b_8df0051b6e74.setText(Recovered_b756dad47687.__m_a_392ac51810ab("WATCHES_FRAME_TITLE", "Class Watcher"));
                  if (var1 == null) {
                     var10000 = this.__f_b_8df0051b6e74;
                     var10001 = this.__f_a_7d787484605e.getClientArea().width - this.__f_b_8df0051b6e74.getSize().__f_x_a83dd0ccbffe >> 1;
                     var10002 = this.__f_a_7d787484605e.getClientArea().height - this.__f_b_8df0051b6e74.getSize().__f_y_a83dd0ccbffe >> 1;
                     break label26;
                  }
                  break;
               case 1:
                  this.__f_b_8df0051b6e74.setText(Recovered_b756dad47687.__m_a_392ac51810ab("WATCHES_FRAME_PROFILER", "Profiler Monitor"));
                  break;
               default:
                  break label27;
            }

            this.__f_b_8df0051b6e74.setSize(var1.getSize());
            var10000 = this.__f_b_8df0051b6e74;
            var10001 = var1.getLocation().__f_x_a83dd0ccbffe - this.__f_b_8df0051b6e74.getSize().__f_x_a83dd0ccbffe;
            var10002 = var1.getLocation().__f_y_a83dd0ccbffe;
         }

         var10000.setLocation(var10001, var10002);
      }

      this.__f_a_8df0051b6e74 = var1;
      this.__f_b_8df0051b6e74.open();
      this.__f_b_8df0051b6e74.addDisposeListener(this);
      this.__f_d_bbeebd879e1d = false;
      this.__f_c_bbeebd879e1d = true;
      Recovered_a484ab02a16b.__m_b_f98697054d83(this.__f_a_5de2d1396c46);
      __f_a_9710203407b8.addElement(this);

      while(!this.__f_b_8df0051b6e74.isDisposed()) {
         if (!this.__f_a_7d787484605e.readAndDispatch()) {
            this.__f_a_7d787484605e.sleep();
         }
      }

      this.__f_c_bbeebd879e1d = false;
   }

   public final void __m_a_da8c82d5d403() {
      this.__f_d_bbeebd879e1d = true;
      __f_a_9710203407b8.removeElement(this);
      if (this.__f_b_8df0051b6e74 != null && !this.__f_b_8df0051b6e74.isDisposed()) {
         this.__f_b_8df0051b6e74.dispose();
      }

      this.__f_c_bbeebd879e1d = false;
   }

   private void __m_c_da8c82d5d403() {
      ArrayList var1;
      Collections.sort(var1 = Collections.list(this.__f_a_95b43b6092b0.keys()));
      Enumeration var2 = Collections.enumeration(var1);

      while(var2.hasMoreElements()) {
         this.__f_a_71a78b07932d.add(var2.nextElement().toString());
      }

      Recovered_d5479ae594ce var10000;
      String var10001;
      if (this.__f_a_95b43b6092b0.size() > 0) {
         var10000 = this;
         var10001 = this.__f_a_71a78b07932d.getItem(0);
      } else {
         var10000 = this;
         var10001 = "";
      }

      var10000.__f_a_388008bbb2ba = var10001;
      this.__f_a_71a78b07932d.setText(this.__f_a_388008bbb2ba);
      this.__m_b_da8c82d5d403();
   }

   public final void run() {
      if (this.__f_a_95b43b6092b0.size() != 0 && this.__f_c_bbeebd879e1d && !this.__f_b_bbeebd879e1d && !this.__f_d_bbeebd879e1d) {
         this.__f_b_bbeebd879e1d = true;
         Recovered_94e3d4b62a1a var1 = (Recovered_94e3d4b62a1a)this.__f_a_95b43b6092b0.get(this.__f_a_388008bbb2ba);
         int var2 = 0;

         try {
            for(int var6 = 0; var6 < var1.__m_a_e485f2e1f163().size(); ++var6) {
               Field var4 = (Field)var1.__m_a_e485f2e1f163().get(var6);
               if (this.__f_d_bbeebd879e1d) {
                  this.__f_b_bbeebd879e1d = false;
                  return;
               }

               String var3 = !Modifier.isStatic(var4.getModifiers()) && var1.__m_a_0502b11602e6() == null
                  ? ""
                  : Recovered_00c4f6dde685.__m_a_1d05f64fc2d8(var1.__m_a_0502b11602e6(), var4, this.__f_b_d1465aa3761e.getSelection());
               if (this.__f_a_bbeebd879e1d) {
                  this.__f_b_bbeebd879e1d = false;
                  return;
               }

               TreeItem var5;
               (var5 = this.__f_a_98733ca8f266.getItem(var2++)).setText(1, var3);
               if (this.__f_a_bbeebd879e1d) {
                  this.__f_b_bbeebd879e1d = false;
                  return;
               }

               this.__m_a_ee9b57365bb9(Recovered_00c4f6dde685.__m_a_69050020ec7c(var1.__m_a_0502b11602e6(), var4), var5);
            }
         } catch (Exception var7) {
         }

         this.__f_b_bbeebd879e1d = false;
      }
   }

   private void __m_a_ee9b57365bb9(Object var1, TreeItem var2) {
      if (var1 != null) {
         if (var2.getExpanded()) {
            for(int var6 = var2.getItemCount() - 1; var6 >= 0; --var6) {
               String var4 = Recovered_00c4f6dde685.__m_a_2493f782c357(var1, var6, this.__f_b_d1465aa3761e.getSelection());
               Object var3 = Array.get(var1, var6);
               TreeItem var5;
               (var5 = var2.getItem(var6)).setText(1, var4);
               this.__m_a_ee9b57365bb9(var3, var5);
            }
         }
      }
   }

   private void __m_d_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.horizontalSpan = 5;
      var1.grabExcessHorizontalSpace = true;
      var1.grabExcessVerticalSpace = true;
      var1.verticalAlignment = 4;
      GridData var2;
      (var2 = new GridData()).horizontalAlignment = 4;
      var2.grabExcessHorizontalSpace = true;
      var2.verticalAlignment = 2;
      GridLayout var3;
      (var3 = new GridLayout()).numColumns = 5;
      this.__f_b_8df0051b6e74 = new Shell();
      this.__f_b_8df0051b6e74.setText(Recovered_b756dad47687.__m_a_392ac51810ab("WATCHES_FRAME_TITLE", "Watches"));
      this.__f_b_8df0051b6e74.setImage(new Image(Display.getCurrent(), this.getClass().getResourceAsStream("/res/icon")));
      this.__f_b_8df0051b6e74.setLayout(var3);
      this.__f_a_3dc966a7ee27 = new CLabel(this.__f_b_8df0051b6e74, 0);
      this.__f_a_3dc966a7ee27.setText("Classes:");
      this.__m_e_da8c82d5d403();
      this.__f_b_8df0051b6e74.setSize(new Point(351, 286));
      this.__f_a_d1465aa3761e = new Button(this.__f_b_8df0051b6e74, 32);
      this.__f_a_d1465aa3761e.setText("Filter:");
      this.__f_a_d1465aa3761e.addSelectionListener(new Recovered_7637f9d096dc(this));
      this.__f_a_1431d97e48ad = new Text(this.__f_b_8df0051b6e74, 2048);
      this.__f_a_1431d97e48ad.setLayoutData(var2);
      this.__f_a_1431d97e48ad.addModifyListener(new Recovered_d554e4aaeae2(this));
      this.__f_b_d1465aa3761e = new Button(this.__f_b_8df0051b6e74, 32);
      this.__f_b_d1465aa3761e.setText("HEX");
      this.__f_b_d1465aa3761e.addSelectionListener(new Recovered_c0b8ac16aec8(this));
      this.__f_a_98733ca8f266 = new Tree(this.__f_b_8df0051b6e74, 67584);
      this.__f_a_98733ca8f266.setHeaderVisible(true);
      this.__f_a_98733ca8f266.setLinesVisible(true);
      this.__f_a_98733ca8f266.setLayoutData(var1);
      this.__f_a_98733ca8f266.setToolTipText("Rigth click to open a Object Watcher");
      this.__f_a_98733ca8f266.addTreeListener(new Recovered_1db6af3e00fd(this));
      this.__f_a_98733ca8f266.addMouseListener(new Recovered_1db422bdd7db(this));
      TreeColumn var4;
      (var4 = new TreeColumn(this.__f_a_98733ca8f266, 16384)).setWidth(150);
      var4.setText("Variable");
      var4.setMoveable(true);
      TreeColumn var5;
      (var5 = new TreeColumn(this.__f_a_98733ca8f266, 16384)).setWidth(150);
      var5.setText("Value");
      var5.setMoveable(true);
      this.__f_a_9b957f69ed5a = new TreeEditor(this.__f_a_98733ca8f266);
      this.__f_a_9b957f69ed5a.horizontalAlignment = 16384;
      this.__f_a_9b957f69ed5a.grabHorizontal = true;
      if (this.__f_a_a83dd0ccbffe == 0) {
         TreeColumn var6;
         (var6 = new TreeColumn(this.__f_a_98733ca8f266, 16384)).setWidth(150);
         var6.setText("Type");
         var6.setMoveable(true);
      }
   }

   private void __m_e_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.grabExcessHorizontalSpace = true;
      var1.verticalAlignment = 2;
      this.__f_a_71a78b07932d = new Combo(this.__f_b_8df0051b6e74, 8);
      this.__f_a_71a78b07932d.setLayoutData(var1);
      this.__f_a_71a78b07932d.addModifyListener(new Recovered_b63d1497bbfe(this));
   }

   public final void widgetDisposed(DisposeEvent var1) {
      this.__m_a_da8c82d5d403();
   }

   static void __m_a_a1084b032c93(Recovered_d5479ae594ce var0, TreeItem var1, String var2) {
      var0.__m_a_c93fd78948ec(var1, var2);
   }

   static void __m_a_fa0ecb4cbc42(Recovered_d5479ae594ce var0) {
      var0.__m_b_da8c82d5d403();
   }

   static Recovered_d5479ae594ce __m_a_6e73022b5a81(Recovered_d5479ae594ce var0) {
      return var0.__f_a_5de2d1396c46;
   }

   static Button __m_a_79ab121ba76f(Recovered_d5479ae594ce var0) {
      return var0.__f_a_d1465aa3761e;
   }

   static void __m_a_307e95df955a(Recovered_d5479ae594ce var0, TreeItem var1) {
      var0.__m_a_39cd751fa0e1(var1);
   }

   static Tree __m_a_9082623c13f3(Recovered_d5479ae594ce var0) {
      return var0.__f_a_98733ca8f266;
   }

   static void __m_a_6ba9519fe174(Recovered_d5479ae594ce var0, TreeItem[] var1) {
      var0.__m_b_628a157f651b(var1);
   }
}
