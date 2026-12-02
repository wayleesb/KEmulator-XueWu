package javax.microedition.media.control;

import javax.microedition.media.Player;
import javax.microedition.media.PlayerImpl;

public class VolumeControlImpl implements VolumeControl {
   Player __f_a_2f4f68a3dd99;
   int __f_a_a83dd0ccbffe;
   boolean __f_a_bbeebd879e1d;

   public VolumeControlImpl(Object var1) {
      this.__f_a_2f4f68a3dd99 = (Player)var1;
      this.__f_a_a83dd0ccbffe = 100;
   }

   public int getLevel() {
      return this.__f_a_a83dd0ccbffe;
   }

   public boolean isMuted() {
      return this.__f_a_bbeebd879e1d;
   }

   public int setLevel(int var1) {
      if (var1 >= 0 && var1 <= 100) {
         this.__f_a_a83dd0ccbffe = var1;
         if (this.__f_a_2f4f68a3dd99 instanceof PlayerImpl) {
            ((PlayerImpl)this.__f_a_2f4f68a3dd99).setLevel(this.__f_a_a83dd0ccbffe);
         }
      }

      return this.__f_a_a83dd0ccbffe;
   }

   public void setMute(boolean var1) {
      this.__f_a_bbeebd879e1d = var1;
      PlayerImpl var10000;
      int var10001;
      if (this.__f_a_bbeebd879e1d) {
         if (!(this.__f_a_2f4f68a3dd99 instanceof PlayerImpl)) {
            return;
         }

         var10000 = (PlayerImpl)this.__f_a_2f4f68a3dd99;
         var10001 = 0;
      } else {
         if (!(this.__f_a_2f4f68a3dd99 instanceof PlayerImpl)) {
            return;
         }

         var10000 = (PlayerImpl)this.__f_a_2f4f68a3dd99;
         var10001 = this.__f_a_a83dd0ccbffe;
      }

      var10000.setLevel(var10001);
   }
}
