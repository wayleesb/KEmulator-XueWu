package emulator.ui.swt;

import org.eclipse.swt.custom.CLabel;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Shell;

public final class Recovered_4b05ae585081 {
   private Shell __f_a_8df0051b6e74 = null;
   private Display __f_a_7d787484605e;
   private CLabel __f_a_3dc966a7ee27 = null;
   private boolean __f_a_bbeebd879e1d;

   public final void __m_a_819a5dfc021f(Shell var1) {
      this.__f_a_7d787484605e = Display.getCurrent();
      this.__m_b_819a5dfc021f(var1);
      this.__f_a_8df0051b6e74.setLocation(var1.getLocation().__f_x_a83dd0ccbffe + var1.getSize().__f_x_a83dd0ccbffe, var1.getLocation().__f_y_a83dd0ccbffe);
      this.__f_a_8df0051b6e74.open();
      this.__f_a_bbeebd879e1d = true;
      var1.forceActive();

      while(!this.__f_a_8df0051b6e74.isDisposed()) {
         if (!this.__f_a_7d787484605e.readAndDispatch()) {
            this.__f_a_7d787484605e.sleep();
         }
      }

      this.__f_a_bbeebd879e1d = false;
   }

   public final void __m_a_da8c82d5d403() {
      if (this.__f_a_8df0051b6e74 != null && !this.__f_a_8df0051b6e74.isDisposed()) {
         this.__f_a_8df0051b6e74.dispose();
      }
   }

   public final void __m_a_a7421bf54c64(String var1) {
      this.__f_a_3dc966a7ee27.setText(var1);
   }

   public final boolean __m_a_aae029aa0a82() {
      return this.__f_a_bbeebd879e1d;
   }

   public final Shell __m_a_d53209c12465() {
      return this.__f_a_8df0051b6e74;
   }

   private void __m_b_819a5dfc021f(Shell var1) {
      GridData var2;
      (var2 = new GridData()).grabExcessHorizontalSpace = true;
      var2.verticalAlignment = 4;
      var2.grabExcessVerticalSpace = true;
      var2.horizontalAlignment = 4;
      GridLayout var3;
      (var3 = new GridLayout()).numColumns = 1;
      var3.verticalSpacing = 0;
      var3.marginWidth = 1;
      var3.marginHeight = 1;
      var3.horizontalSpacing = 0;
      this.__f_a_8df0051b6e74 = new Shell(var1, 8);
      this.__f_a_8df0051b6e74.setLayout(var3);
      this.__f_a_8df0051b6e74.setSize(new Point(130, 50));
      this.__f_a_8df0051b6e74.setBackground(this.__f_a_7d787484605e.getSystemColor(2));
      this.__f_a_3dc966a7ee27 = new CLabel(this.__f_a_8df0051b6e74, 0);
      this.__f_a_3dc966a7ee27.setText("Pos(0,0)\nColr(0)\nRect(0,0,0,0)");
      this.__f_a_3dc966a7ee27.setLayoutData(var2);
      this.__f_a_3dc966a7ee27.setBackground(this.__f_a_7d787484605e.getSystemColor(13));
   }
}
