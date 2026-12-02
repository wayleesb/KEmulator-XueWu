package emulator.ui;

import emulator.graphics2D.IImage;

public interface IScreen {
   IImage getScreenImage();

   IImage getBackBufferImage();

   IImage getXRayScreenImage();

   void repaint();

   int getWidth();

   int getHeight();

   void setCommandLeft(String var1);

   void setCommandRight(String var1);

   void startVibra(long var1);

   void stopVibra();

   ICaret getCaret();
}
