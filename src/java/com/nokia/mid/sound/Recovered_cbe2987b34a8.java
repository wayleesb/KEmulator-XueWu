package com.nokia.mid.sound;

import javax.microedition.media.Player;
import javax.microedition.media.PlayerListener;

final class Recovered_cbe2987b34a8 implements PlayerListener {
   private final Sound __f_a_1b6e0146746c;

   Recovered_cbe2987b34a8(Sound var1) {
      this.__f_a_1b6e0146746c = var1;
   }

   public final void playerUpdate(Player var1, String var2, Object var3) {
      if (var2.equals("stopped")) {
         Sound.__m_a_f4b2e7e90873(this.__f_a_1b6e0146746c, 1);
         if (Sound.__m_a_5ae21d0acc49(this.__f_a_1b6e0146746c) != null) {
            Sound.__m_a_5ae21d0acc49(this.__f_a_1b6e0146746c).soundStateChanged(Sound.__m_a_7d8cb5cb9973(this.__f_a_1b6e0146746c), 1);
         }
      }
   }
}
