package emulator.ui.swt;

import emulator.Recovered_b756dad47687;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Dialog;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Group;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;

public final class Recovered_9680cf763a83 extends Dialog {
   float __f_a_f67ab10ad4e4;
   float __f_b_f67ab10ad4e4;
   float __f_c_f67ab10ad4e4;
   float __f_d_f67ab10ad4e4;
   float __f_e_f67ab10ad4e4;
   float __f_f_f67ab10ad4e4;
   private int __f_a_a83dd0ccbffe;
   private Text __f_a_1431d97e48ad;
   private Text __f_b_1431d97e48ad;
   private Text __f_c_1431d97e48ad;
   private Text __f_d_1431d97e48ad;
   private Text __f_e_1431d97e48ad;
   private Text __f_f_1431d97e48ad;

   public Recovered_9680cf763a83(Shell var1, int var2) {
      super(var1, 67680);
      this.__f_a_a83dd0ccbffe = var2;
      this.__f_b_f67ab10ad4e4 = 1.0F;
      this.__f_c_f67ab10ad4e4 = 10000.0F;
      this.__f_a_f67ab10ad4e4 = 50.0F;
   }

   public final void __m_a_24a796ab4c1a(float var1) {
      this.__f_a_f67ab10ad4e4 = var1;
   }

   public final void __m_a_dd322a622a12(float var1, float var2) {
      this.__f_b_f67ab10ad4e4 = var1;
      this.__f_c_f67ab10ad4e4 = var2;
   }

   public final void __m_a_c151fe78a0b3(float var1, float var2, float var3) {
      this.__f_d_f67ab10ad4e4 = var1;
      this.__f_e_f67ab10ad4e4 = var2;
      this.__f_f_f67ab10ad4e4 = var3;
   }

   public final void __m_a_da8c82d5d403() {
      Shell var1;
      (var1 = new Shell(this.getParent(), this.getStyle())).setText(this.getText());
      this.__m_a_819a5dfc021f(var1);
      var1.setLocation(
         this.getParent().getBounds().__f_x_a83dd0ccbffe + (this.getParent().getBounds().width - var1.getSize().__f_x_a83dd0ccbffe) / 2,
         this.getParent().getBounds().__f_y_a83dd0ccbffe + (this.getParent().getBounds().height - var1.getSize().__f_y_a83dd0ccbffe) / 2
      );
      var1.open();
      Display var2 = this.getParent().getDisplay();

      while(!var1.isDisposed()) {
         if (!var2.readAndDispatch()) {
            var2.sleep();
         }
      }
   }

   private void __m_a_819a5dfc021f(Shell var1) {
      var1.setLayout(new GridLayout(2, true));
      GridData var2 = new GridData(768);
      Text var10000;
      float var10001;
      if (this.__f_a_a83dd0ccbffe == 0) {
         Group var3;
         (var3 = new Group(var1, 0)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_DIALOG_FOVY", "Fovy"));
         var2.horizontalSpan = 2;
         var3.setLayoutData(var2);
         var3.setLayout(new GridLayout(1, true));
         this.__f_a_1431d97e48ad = new Text(var3, 133120);
         var2 = new GridData(768);
         this.__f_a_1431d97e48ad.setLayoutData(var2);
         var10000 = this.__f_a_1431d97e48ad;
         var10001 = this.__f_a_f67ab10ad4e4;
      } else if (this.__f_a_a83dd0ccbffe == 1) {
         Group var11;
         (var11 = new Group(var1, 0)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_DIALOG_NEAR", "Near"));
         var11.setLayoutData(var2);
         var11.setLayout(new GridLayout(1, true));
         this.__f_b_1431d97e48ad = new Text(var11, 133120);
         this.__f_b_1431d97e48ad.setLayoutData(var2);
         this.__f_b_1431d97e48ad.setText(String.valueOf(this.__f_b_f67ab10ad4e4));
         Group var4;
         (var4 = new Group(var1, 0)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("M3G_VIEW_DIALOG_FAR", "Far"));
         var4.setLayoutData(var2);
         var4.setLayout(new GridLayout(1, true));
         this.__f_c_1431d97e48ad = new Text(var4, 133120);
         this.__f_c_1431d97e48ad.setLayoutData(var2);
         var10000 = this.__f_c_1431d97e48ad;
         var10001 = this.__f_c_f67ab10ad4e4;
      } else {
         Group var12;
         (var12 = new Group(var1, 0)).setText("X");
         var12.setLayoutData(var2);
         var12.setLayout(new GridLayout(1, true));
         this.__f_d_1431d97e48ad = new Text(var12, 133120);
         this.__f_d_1431d97e48ad.setLayoutData(var2);
         this.__f_d_1431d97e48ad.setText(String.valueOf(this.__f_d_f67ab10ad4e4));
         Group var14;
         (var14 = new Group(var1, 0)).setText("Y");
         var14.setLayoutData(var2);
         var14.setLayout(new GridLayout(1, true));
         this.__f_e_1431d97e48ad = new Text(var14, 133120);
         this.__f_e_1431d97e48ad.setLayoutData(var2);
         this.__f_e_1431d97e48ad.setText(String.valueOf(this.__f_e_f67ab10ad4e4));
         Group var5;
         (var5 = new Group(var1, 0)).setText("Z");
         (var2 = new GridData(768)).horizontalSpan = 2;
         var5.setLayoutData(var2);
         var5.setLayout(new GridLayout(1, true));
         this.__f_f_1431d97e48ad = new Text(var5, 133120);
         var2 = new GridData(768);
         this.__f_f_1431d97e48ad.setLayoutData(var2);
         var10000 = this.__f_f_1431d97e48ad;
         var10001 = this.__f_f_f67ab10ad4e4;
      }

      var10000.setText(String.valueOf(var10001));
      Button var13;
      (var13 = new Button(var1, 8388616)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("DIALOG_OK", "OK"));
      (var2 = new GridData(768)).widthHint = 80;
      var13.setLayoutData(var2);
      var13.addSelectionListener(new Recovered_edcee57fd626(this, var1));
      Button var15;
      (var15 = new Button(var1, 8388616)).setText(Recovered_b756dad47687.__m_a_392ac51810ab("DIALOG_CANCEL", "Cancel"));
      (var2 = new GridData(768)).widthHint = 80;
      var15.setLayoutData(var2);
      var15.addSelectionListener(new Recovered_913bb447a652(this, var1));
      var1.pack();
   }

   static int __m_a_f96d1e3e37b5(Recovered_9680cf763a83 var0) {
      return var0.__f_a_a83dd0ccbffe;
   }

   static Text __m_a_b87b2e9cbb19(Recovered_9680cf763a83 var0) {
      return var0.__f_a_1431d97e48ad;
   }

   static Text __m_b_b87b2e9cbb19(Recovered_9680cf763a83 var0) {
      return var0.__f_b_1431d97e48ad;
   }

   static Text __m_c_b87b2e9cbb19(Recovered_9680cf763a83 var0) {
      return var0.__f_c_1431d97e48ad;
   }

   static Text __m_d_b87b2e9cbb19(Recovered_9680cf763a83 var0) {
      return var0.__f_d_1431d97e48ad;
   }

   static Text __m_e_b87b2e9cbb19(Recovered_9680cf763a83 var0) {
      return var0.__f_e_1431d97e48ad;
   }

   static Text __m_f_b87b2e9cbb19(Recovered_9680cf763a83 var0) {
      return var0.__f_f_1431d97e48ad;
   }
}
