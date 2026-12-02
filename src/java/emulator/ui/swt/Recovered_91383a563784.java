package emulator.ui.swt;

import org.eclipse.swt.events.FocusAdapter;
import org.eclipse.swt.events.FocusEvent;
import org.eclipse.swt.widgets.Text;
import org.eclipse.swt.widgets.TreeItem;

final class Recovered_91383a563784 extends FocusAdapter {
   private final TreeItem __f_a_24bb568bcb24;
   private final Text __f_a_1431d97e48ad;
   private final Recovered_d5479ae594ce __f_a_5de2d1396c46;

   Recovered_91383a563784(Recovered_d5479ae594ce var1, TreeItem var2, Text var3) {
      this.__f_a_5de2d1396c46 = var1;
      this.__f_a_24bb568bcb24 = var2;
      this.__f_a_1431d97e48ad = var3;
   }

   public final void focusLost(FocusEvent var1) {
      this.__f_a_24bb568bcb24.setText(1, this.__f_a_1431d97e48ad.getText());
      Recovered_d5479ae594ce.__m_a_a1084b032c93(this.__f_a_5de2d1396c46, this.__f_a_24bb568bcb24, this.__f_a_1431d97e48ad.getText());
      this.__f_a_1431d97e48ad.dispose();
   }
}
