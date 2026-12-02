package emulator.ui.swt;

import org.eclipse.swt.events.TreeAdapter;
import org.eclipse.swt.events.TreeEvent;
import org.eclipse.swt.widgets.TreeItem;

final class Recovered_1db6af3e00fd extends TreeAdapter {
   private final Recovered_d5479ae594ce __f_a_5de2d1396c46;

   Recovered_1db6af3e00fd(Recovered_d5479ae594ce var1) {
      this.__f_a_5de2d1396c46 = var1;
   }

   public final void treeExpanded(TreeEvent var1) {
      if (!((TreeItem)var1.item).getExpanded()) {
         Recovered_d5479ae594ce.__m_a_307e95df955a(this.__f_a_5de2d1396c46, (TreeItem)var1.item);
         Recovered_a484ab02a16b.__m_b_f98697054d83(Recovered_d5479ae594ce.__m_a_6e73022b5a81(this.__f_a_5de2d1396c46));
      }
   }
}
