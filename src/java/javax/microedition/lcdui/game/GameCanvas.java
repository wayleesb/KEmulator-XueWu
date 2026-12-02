package javax.microedition.lcdui.game;

import emulator.Emulator;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Graphics;

public abstract class GameCanvas extends Canvas {
   public static final int UP_PRESSED = 2;
   public static final int DOWN_PRESSED = 64;
   public static final int LEFT_PRESSED = 4;
   public static final int RIGHT_PRESSED = 32;
   public static final int FIRE_PRESSED = 256;
   public static final int GAME_A_PRESSED = 512;
   public static final int GAME_B_PRESSED = 1024;
   public static final int GAME_C_PRESSED = 2048;
   public static final int GAME_D_PRESSED = 4096;

   protected GameCanvas(boolean var1) {
   }

   protected Graphics getGraphics() {
      return new Graphics(Emulator.getEmulator().getScreen().getBackBufferImage(), Emulator.getEmulator().getScreen().getXRayScreenImage());
   }

   public int getKeyStates() {
      return super.m_keyStates;
   }

   public void paint(Graphics var1) {
      var1.getImpl().drawImage(Emulator.getEmulator().getScreen().getBackBufferImage(), 0, 0);
   }

   public void flushGraphics(int var1, int var2, int var3, int var4) {
      this.__m_a_da8c82d5d403();
   }

   public void flushGraphics() {
      this.__m_a_da8c82d5d403();
   }

   private void __m_a_da8c82d5d403() {
      Displayable.checkForSteps();
      Displayable.fpsLimiter();
      this.paintSoftMenu(this.getGraphics());
      Emulator.getEventQueue().__m_a_d00df7729def(3);
      Emulator.getEventQueue().__m_c_da8c82d5d403();
      Displayable.resetXRayGraphics();
   }
}
