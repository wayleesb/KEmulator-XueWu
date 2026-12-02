package javax.microedition.lcdui;

import emulator.Emulator;
import emulator.Recovered_a85676b0b1eb;
import emulator.Recovered_b68981c32a9a;
import emulator.lcdui.Recovered_621ef7b5f1d5;

public abstract class Canvas extends Displayable {
   public static final int __f_UP_a83dd0ccbffe = 1;
   public static final int DOWN = 6;
   public static final int LEFT = 2;
   public static final int RIGHT = 5;
   public static final int FIRE = 8;
   public static final int GAME_A = 9;
   public static final int GAME_B = 10;
   public static final int GAME_C = 11;
   public static final int GAME_D = 12;
   public static final int KEY_NUM0 = 48;
   public static final int KEY_NUM1 = 49;
   public static final int KEY_NUM2 = 50;
   public static final int KEY_NUM3 = 51;
   public static final int KEY_NUM4 = 52;
   public static final int KEY_NUM5 = 53;
   public static final int KEY_NUM6 = 54;
   public static final int KEY_NUM7 = 55;
   public static final int KEY_NUM8 = 56;
   public static final int KEY_NUM9 = 57;
   public static final int KEY_STAR = 42;
   public static final int KEY_POUND = 35;
   protected int m_keyStates;

   protected Canvas() {
      this.setFullScreenMode(false);
   }

   public void invokePaint(Graphics var1) {
      this.paint(var1);
      this.paintTicker(var1);
      this.paintSoftMenu(var1);
   }

   public void invokeKeyReleased(int var1) {
      this.m_keyStates &= ~(1 << this.getGameAction(var1));
      this.keyReleased(var1);
   }

   public void invokeKeyPressed(int var1) {
      if (!super.__f_a_bbeebd879e1d) {
         this.m_keyStates |= 1 << this.getGameAction(var1);
         this.keyPressed(var1);
      } else {
         label43: {
            int var2;
            if (var1 >= 49 && var1 <= 57) {
               if ((var2 = var1 - 49 + 1) >= super.__f_b_9710203407b8.size()) {
                  break label43;
               }
            } else {
               if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(1)) {
                  if (super.__f_g_a83dd0ccbffe > 0) {
                     --super.__f_g_a83dd0ccbffe;
                  }
                  break label43;
               }

               if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(6)) {
                  if (super.__f_g_a83dd0ccbffe < super.__f_b_9710203407b8.size() - 2) {
                     ++super.__f_g_a83dd0ccbffe;
                  }
                  break label43;
               }

               if (var1 != Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(8) || (var2 = super.__f_g_a83dd0ccbffe + 1) >= super.__f_b_9710203407b8.size()) {
                  break label43;
               }
            }

            super.__f_a_a9dbf6a5764d.commandAction((Command)super.__f_b_9710203407b8.get(var2), this);
            super.__f_a_bbeebd879e1d = false;
         }

         this.refreshSoftMenu();
      }
   }

   public void invokeKeyRepeated(int var1) {
      this.keyRepeated(var1);
   }

   public void invokeHideNotify() {
      this.hideNotify();
   }

   public void invokeShowNotify() {
      this.showNotify();
   }

   public void invokeSizeChanged(int var1, int var2) {
      this.sizeChanged(var1, var2);
   }

   protected abstract void paint(Graphics var1);

   protected void keyReleased(int var1) {
   }

   protected void keyPressed(int var1) {
   }

   protected void keyRepeated(int var1) {
   }

   public void repaint() {
      if (this == Emulator.getCurrentDisplay().getCurrent()) {
         Displayable.checkForSteps();
         Displayable.fpsLimiter();
         Displayable.resetXRayGraphics();
         Emulator.getEventQueue().__m_a_d00df7729def(1);
      }
   }

   public void repaint(int var1, int var2, int var3, int var4) {
      this.repaint();
   }

   public void serviceRepaints() {
      if (this == Emulator.getCurrentDisplay().getCurrent()) {
         Emulator.getEventQueue().__m_b_da8c82d5d403();
      }
   }

   protected void hideNotify() {
   }

   protected void showNotify() {
   }

   public void setFullScreenMode(boolean var1) {
      if (!Recovered_b68981c32a9a.__f_c_bbeebd879e1d) {
         super.__f_i_a83dd0ccbffe = Emulator.getEmulator().getScreen().getHeight();
         if (var1) {
            this.setTicker(null);
            return;
         }

         this.setTicker(new Ticker("setFullScreenMode(true) to remove me"));
         super.__f_i_a83dd0ccbffe -= Screen.__f_d_a83dd0ccbffe;
      }
   }

   protected void sizeChanged(int var1, int var2) {
   }

   protected void pointerPressed(int var1, int var2) {
   }

   protected void pointerReleased(int var1, int var2) {
   }

   protected void pointerDragged(int var1, int var2) {
   }

   public void invokePointerPressed(int var1, int var2) {
      if (!super.__f_a_bbeebd879e1d) {
         this.pointerPressed(var1, var2);
      } else {
         int var3 = super.__f_h_a83dd0ccbffe >> 1;
         int var4 = Screen.__f_d_a83dd0ccbffe;
         int var5;
         int var6 = (var5 = super.__f_b_9710203407b8.size() - 1) * var4;
         int var7 = var3 - 1;
         int var8 = super.__f_i_a83dd0ccbffe - var6 - 1;
         int[] var9;
         if (Recovered_621ef7b5f1d5.__m_a_4831b05f764d(var9 = new int[]{var7, var8, var3, var6}, var1, var2)) {
            var9[0] = var7;
            var9[1] = var8;
            var9[2] = var3;
            var9[3] = var4;

            for(int var10 = 0; var10 < var5; var9[1] += var4) {
               if (Recovered_621ef7b5f1d5.__m_a_4831b05f764d(var9, var1, var2)) {
                  super.__f_a_a9dbf6a5764d.commandAction((Command)super.__f_b_9710203407b8.get(var10 + 1), this);
                  super.__f_a_bbeebd879e1d = false;
                  return;
               }

               ++var10;
            }
         }
      }
   }

   public void invokePointerReleased(int var1, int var2) {
      this.pointerReleased(var1, var2);
   }

   public void invokePointerDragged(int var1, int var2) {
      this.pointerDragged(var1, var2);
   }

   public int getGameAction(int var1) {
      byte var2 = 0;
      byte var10000;
      switch(var1) {
         case 49:
            var10000 = 9;
            break;
         case 50:
         case 52:
         case 53:
         case 54:
         case 56:
         default:
            if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(1) || var1 == 50) {
               var10000 = 1;
            } else if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(6) || var1 == 56) {
               var10000 = 6;
            } else if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(2) || var1 == 52) {
               var10000 = 2;
            } else if (var1 != Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(5) && var1 != 54) {
               if (var1 != Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(8) && var1 != 53) {
                  return var2;
               }

               var10000 = 8;
            } else {
               var10000 = 5;
            }
            break;
         case 51:
            var10000 = 10;
            break;
         case 55:
            var10000 = 11;
            break;
         case 57:
            var10000 = 12;
      }

      return var10000;
   }

   public int getKeyCode(int var1) {
      byte var2 = 0;
      int var10000;
      switch(var1) {
         case 1:
            var10000 = Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(1);
            break;
         case 2:
            var10000 = Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(2);
            break;
         case 3:
         case 4:
         case 7:
         default:
            return var2;
         case 5:
            var10000 = Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(5);
            break;
         case 6:
            var10000 = Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(6);
            break;
         case 8:
            var10000 = Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(8);
            break;
         case 9:
            var10000 = 49;
            break;
         case 10:
            var10000 = 51;
            break;
         case 11:
            var10000 = 55;
            break;
         case 12:
            var10000 = 57;
      }

      return var10000;
   }

   public String getKeyName(int var1) {
      String var2 = "";
      String var10000;
      switch(var1) {
         case 35:
            var10000 = "#";
            break;
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         default:
            if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(1)) {
               var10000 = "Up";
            } else if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(6)) {
               var10000 = "Down";
            } else if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(2)) {
               var10000 = "Left";
            } else if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(5)) {
               var10000 = "Right";
            } else {
               if (var1 != Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(8)) {
                  return var2;
               }

               var10000 = "Select";
            }
            break;
         case 42:
            var10000 = "*";
            break;
         case 48:
            var10000 = "0";
            break;
         case 49:
            var10000 = "1";
            break;
         case 50:
            var10000 = "2";
            break;
         case 51:
            var10000 = "3";
            break;
         case 52:
            var10000 = "4";
            break;
         case 53:
            var10000 = "5";
            break;
         case 54:
            var10000 = "6";
            break;
         case 55:
            var10000 = "7";
            break;
         case 56:
            var10000 = "8";
            break;
         case 57:
            var10000 = "9";
      }

      return var10000;
   }

   public boolean hasPointerEvents() {
      return true;
   }

   public boolean hasPointerMotionEvents() {
      return true;
   }

   public boolean hasRepeatEvents() {
      return Recovered_b68981c32a9a.__f_b_bbeebd879e1d;
   }

   public boolean isDoubleBuffered() {
      return true;
   }
}
