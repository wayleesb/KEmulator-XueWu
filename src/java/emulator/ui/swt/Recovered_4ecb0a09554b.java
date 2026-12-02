package emulator.ui.swt;

import emulator.Emulator;
import org.eclipse.swt.events.MouseAdapter;
import org.eclipse.swt.events.MouseEvent;

final class Recovered_4ecb0a09554b extends MouseAdapter {
   private final Recovered_c1aea3247ce9 __f_a_61804d157b9a;

   Recovered_4ecb0a09554b(Recovered_c1aea3247ce9 var1) {
      this.__f_a_61804d157b9a = var1;
   }

   public final void mouseDown(MouseEvent var1) {
      if (Recovered_c1aea3247ce9.__m_a_e8258d19c621(this.__f_a_61804d157b9a) != 0 && Emulator.getCurrentDisplay().getCurrent() != null) {
         new Thread(new Recovered_8ec828bd6464(this)).start();
      }
   }
}
