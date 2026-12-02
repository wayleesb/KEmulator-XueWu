package emulator.graphics2D;

public interface IImage {
   IGraphics2D createGraphics();

   IGraphics2D getGraphics();

   int getWidth();

   int getHeight();

   int[] getData();

   void setData(int[] var1);

   int getRGB(int var1, int var2);

   void setAlpha(int var1, int var2, int var3, int var4, int var5);

   void saveToFile(String var1);

   void copyToClipBoard();

   void cloneImage(IImage var1);
}
