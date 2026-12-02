package emulator.ui.swt;

import javax.microedition.m3g.Node;
import org.eclipse.swt.events.MouseAdapter;
import org.eclipse.swt.events.MouseEvent;

final class Recovered_5bd230ba280b extends MouseAdapter {
   private final Recovered_e56392851117 __f_a_e20e63281326;

   Recovered_5bd230ba280b(Recovered_e56392851117 var1) {
      this.__f_a_e20e63281326 = var1;
   }

   public final void mouseDown(MouseEvent var1) {
      if (var1.button == 3) {
         try {
            Node var3;
            if (Recovered_e56392851117.__m_a_7de9bb1a83f9(this.__f_a_e20e63281326).getSelection() != null
               && (var3 = (Node)Recovered_e56392851117.__m_a_7de9bb1a83f9(this.__f_a_e20e63281326).getSelection()[0].getData()) != null) {
               new Recovered_d5479ae594ce(var3).__m_a_819a5dfc021f(null);
            }

            return;
         } catch (Exception var4) {
         }
      }
   }
}
