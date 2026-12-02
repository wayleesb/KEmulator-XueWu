package emulator.ui.swt;

import emulator.Emulator;
import emulator.Recovered_b68981c32a9a;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;

final class Recovered_ad97c029f29b extends SelectionAdapter {
   private final int __f_a_a83dd0ccbffe;

   Recovered_ad97c029f29b(Recovered_c1aea3247ce9 var1, int var2) {
      this.__f_a_a83dd0ccbffe = var2;
   }

   public final void widgetSelected(SelectionEvent var1) {
      Recovered_b68981c32a9a.__f_b_388008bbb2ba = null;
      Emulator.loadGame(
         Recovered_b68981c32a9a.__f_a_0447afade992[this.__f_a_a83dd0ccbffe],
         Recovered_b68981c32a9a.__f_a_a83dd0ccbffe,
         Recovered_b68981c32a9a.__f_b_a83dd0ccbffe,
         false
      );
   }
}
