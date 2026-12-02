package emulator.ui.swt;

import emulator.Recovered_b68981c32a9a;
import emulator.graphics2D.awt.Recovered_fc2c0d43b9dc;
import emulator.graphics2D.swt.Recovered_bf4e13180538;
import org.eclipse.swt.events.PaintEvent;
import org.eclipse.swt.events.PaintListener;

final class Recovered_aaef407126b5 implements PaintListener {
   private final Recovered_fe44c87efafa __f_a_182e69881890;

   Recovered_aaef407126b5(Recovered_fe44c87efafa var1) {
      this.__f_a_182e69881890 = var1;
   }

   public final void paintControl(PaintEvent var1) {
      if (Recovered_fe44c87efafa.__m_a_6779356030f3(this.__f_a_182e69881890) == null) {
         Recovered_fe44c87efafa.__m_a_3ba560e5955b(this.__f_a_182e69881890, 1);
      }

      if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
         ((Recovered_bf4e13180538)Recovered_fe44c87efafa.__m_a_6779356030f3(this.__f_a_182e69881890)).__m_a_21288405a3eb(var1.__f_gc_a70b390d455d, 0, 0);
      } else {
         if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1) {
            ((Recovered_fc2c0d43b9dc)Recovered_fe44c87efafa.__m_a_6779356030f3(this.__f_a_182e69881890)).__m_a_21288405a3eb(var1.__f_gc_a70b390d455d, 0, 0);
         }
      }
   }
}
