package emulator.ui.swt;

import org.eclipse.swt.events.MouseAdapter;
import org.eclipse.swt.events.MouseEvent;

final class Recovered_1db422bdd7db extends MouseAdapter {
   private final Recovered_d5479ae594ce __f_a_5de2d1396c46;

   Recovered_1db422bdd7db(Recovered_d5479ae594ce var1) {
      this.__f_a_5de2d1396c46 = var1;
   }

   public final void mouseDown(MouseEvent var1) {
      if (var1.button == 3) {
         this.__f_a_5de2d1396c46.__m_a_628a157f651b(Recovered_d5479ae594ce.__m_a_9082623c13f3(this.__f_a_5de2d1396c46).getSelection());
      }
   }

   public final void mouseDoubleClick(MouseEvent var1) {
      Recovered_d5479ae594ce.__m_a_6ba9519fe174(this.__f_a_5de2d1396c46, Recovered_d5479ae594ce.__m_a_9082623c13f3(this.__f_a_5de2d1396c46).getSelection());
   }
}
