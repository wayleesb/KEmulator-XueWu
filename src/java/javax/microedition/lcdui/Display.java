package javax.microedition.lcdui;

import emulator.Emulator;
import emulator.Recovered_30e6e8cf1c5b;
import java.util.Hashtable;
import javax.microedition.midlet.MIDlet;

public class Display {
   public static final int LIST_ELEMENT = 1;
   public static final int CHOICE_GROUP_ELEMENT = 2;
   public static final int ALERT = 3;
   public static final int COLOR_BACKGROUND = 0;
   public static final int COLOR_FOREGROUND = 1;
   public static final int COLOR_HIGHLIGHTED_BACKGROUND = 2;
   public static final int COLOR_HIGHLIGHTED_FOREGROUND = 3;
   public static final int COLOR_BORDER = 4;
   public static final int COLOR_HIGHLIGHTED_BORDER = 5;
   static Displayable __f_a_1e14aca721b6;
   static Hashtable __f_a_95b43b6092b0 = new Hashtable();

   public boolean isColor() {
      return true;
   }

   public int numColors() {
      return 65536;
   }

   public int numAlphaLevels() {
      return 256;
   }

   public Displayable getCurrent() {
      return __f_a_1e14aca721b6;
   }

   public void setCurrent(Displayable var1) {
      if (var1 != __f_a_1e14aca721b6) {
         if (__f_a_1e14aca721b6 != null) {
            __f_a_1e14aca721b6.defocus();
         }

         __f_a_1e14aca721b6 = var1;
         if (var1 != null) {
            if (var1 instanceof Canvas) {
               Emulator.setCanvas((Canvas)var1);
               Emulator.getEventQueue().__m_a_d00df7729def(15);
               Emulator.getEventQueue().__m_a_d00df7729def(1);
               Emulator.getEventQueue().__m_b_da8c82d5d403();
            } else if (var1 instanceof Screen) {
               Emulator.setScreen((Screen)var1);
               Emulator.getEventQueue().__m_a_d00df7729def(4);
               if (var1 instanceof TextBox) {
                  ((TextBox)var1).foucsCaret();
               }
            }

            var1.updateCommands();
         }
      }
   }

   public static Display getDisplay(MIDlet var0) {
      if (__f_a_95b43b6092b0.get(var0) == null) {
         __f_a_95b43b6092b0.put(var0, new Display());
      }

      return (Display)__f_a_95b43b6092b0.get(var0);
   }

   public void callSerially(Runnable var1) {
      Recovered_30e6e8cf1c5b.__f_a_3382daff2388 = var1;
      Emulator.getEventQueue().__m_a_d00df7729def(2);
   }

   public boolean flashBacklight(int var1) {
      return false;
   }

   public boolean vibrate(int var1) {
      Emulator.getEmulator().getScreen().startVibra((long)var1);
      return true;
   }

   public int getBestImageWidth(int var1) {
      return 0;
   }

   public int getBestImageHeight(int var1) {
      return 0;
   }

   public int getBorderStyle(boolean var1) {
      return 0;
   }

   public int getColor(int var1) {
      return 0;
   }

   public void setCurrent(Alert var1, Displayable var2) {
      if (var1 == null || var2 == null) {
         throw new NullPointerException();
      } else if (var2 instanceof Alert) {
         throw new IllegalArgumentException();
      } else {
         if (__f_a_1e14aca721b6 != null) {
            __f_a_1e14aca721b6.defocus();
         }

         __f_a_1e14aca721b6 = var1;
         var1.__f_a_1e14aca721b6 = var2;
         Emulator.setScreen(var1);
         Emulator.getEventQueue().__m_a_d00df7729def(4);
         var1.updateCommands();
      }
   }

   public void setCurrentItem(Item var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.__f_a_263b1a4bcb78 != null && !(var1.__f_a_263b1a4bcb78 instanceof Alert)) {
         this.setCurrent(var1.__f_a_263b1a4bcb78);
      } else {
         throw new IllegalArgumentException();
      }
   }
}
