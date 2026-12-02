package emulator.ui;

import emulator.graphics2D.IFont;
import emulator.graphics2D.IImage;
import emulator.graphics3D.IGraphics3D;

public interface IEmulator {
   IMessage getMessage();

   ILogStream getLogStream();

   IProperty getProperty();

   IScreen getScreen();

   int getScreenDepth();

   void pushPlugin(IPlugin var1);

   IFont newFont(int var1, int var2);

   IImage newImage(int var1, int var2, boolean var3);

   IImage newImage(int var1, int var2, boolean var3, int var4);

   IImage newImage(byte[] var1);

   IGraphics3D getGraphics3D();

   void syncValues();

   String getAppProperty(String var1);
}
