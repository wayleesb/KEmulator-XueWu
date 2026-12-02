package emulator.ui.swt;

import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;

final class Recovered_fadeed7971eb extends SelectionAdapter {
   private final Recovered_973dbc4da3d3 __f_a_c71877305c99;

   Recovered_fadeed7971eb(Recovered_973dbc4da3d3 var1) {
      this.__f_a_c71877305c99 = var1;
   }

   public final void widgetSelected(SelectionEvent var1) {
      String var2;
      if ((var2 = Recovered_973dbc4da3d3.__m_b_b7ef7ba055bd(this.__f_a_c71877305c99).getText()) != null && var2.length() > 0) {
         Recovered_973dbc4da3d3.__m_a_c7098f885a31(this.__f_a_c71877305c99).addElement(var2);
      }
   }
}
