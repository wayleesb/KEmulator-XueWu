package emulator.ui.swt;

import org.eclipse.swt.graphics.Recovered_46c488d7f585;
import org.eclipse.swt.graphics.Rectangle;
import org.eclipse.swt.widgets.Display;

final class Recovered_8b67614d847b implements Runnable {
   private final Recovered_3a440a6bd77f __f_a_19e9fc4f1927;

   Recovered_8b67614d847b(Recovered_3a440a6bd77f var1) {
      this.__f_a_19e9fc4f1927 = var1;
   }

   public final void run() {
      try {
         if (Recovered_e56392851117.__m_a_a9bbb128eddb(Recovered_3a440a6bd77f.__m_a_14a4f237b404(this.__f_a_19e9fc4f1927))) {
            if (!Recovered_e56392851117.__m_b_a9bbb128eddb(Recovered_3a440a6bd77f.__m_a_14a4f237b404(this.__f_a_19e9fc4f1927))) {
               Recovered_e56392851117.__m_a_01bbc6d1c9f4(Recovered_3a440a6bd77f.__m_a_14a4f237b404(this.__f_a_19e9fc4f1927));
               Recovered_e56392851117.__m_a_b0bb745770d7(Recovered_3a440a6bd77f.__m_a_14a4f237b404(this.__f_a_19e9fc4f1927), true);
               return;
            }
         } else {
            Rectangle var1 = Recovered_e56392851117.__m_a_bc8200973731(Recovered_3a440a6bd77f.__m_a_14a4f237b404(this.__f_a_19e9fc4f1927)).getClientArea();
            Recovered_46c488d7f585 var2;
            (var2 = new Recovered_46c488d7f585(Recovered_e56392851117.__m_a_bc8200973731(Recovered_3a440a6bd77f.__m_a_14a4f237b404(this.__f_a_19e9fc4f1927))))
               .setBackground(Display.getCurrent().getSystemColor(2));
            var2.fillRectangle(var1);
            var2.setForeground(Display.getCurrent().getSystemColor(3));
            var2.drawString("M3GView init .....", var1.width >> 2, var1.height >> 2, true);
            var2.dispose();
         }
      } catch (Exception var3) {
      }
   }
}
