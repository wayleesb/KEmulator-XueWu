package emulator.ui.swt;

import emulator.Emulator;
import emulator.Recovered_a85676b0b1eb;
import javax.microedition.lcdui.Screen;
import org.eclipse.swt.widgets.Event;
import org.eclipse.swt.widgets.Listener;

final class Recovered_960f16a9a3db implements Listener {
   private final Recovered_c1aea3247ce9 __f_a_61804d157b9a;

   Recovered_960f16a9a3db(Recovered_c1aea3247ce9 var1) {
      this.__f_a_61804d157b9a = var1;
   }

   public final void handleEvent(Event var1) {
      if (Recovered_c1aea3247ce9.__m_a_e8258d19c621(this.__f_a_61804d157b9a) != 0 && Emulator.getCurrentDisplay().getCurrent() != null) {
         if (Emulator.getCurrentDisplay().getCurrent() != Emulator.getCanvas()) {
            switch(var1.type) {
               case 37:
                  Screen var10000;
                  byte var10001;
                  if (var1.count > 0) {
                     var10000 = Emulator.getScreen();
                     var10001 = 1;
                  } else {
                     if (var1.count >= 0) {
                        return;
                     }

                     var10000 = Emulator.getScreen();
                     var10001 = 6;
                  }

                  var10000.invokeKeyPressed(Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(var10001));
            }
         }
      }
   }
}
