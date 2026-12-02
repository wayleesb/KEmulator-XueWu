package emulator.graphics2D;

public interface IGraphics2D {
   void setAlpha(int var1);

   void clipRect(int var1, int var2, int var3, int var4);

   void drawArc(int var1, int var2, int var3, int var4, int var5, int var6);

   void drawLine(int var1, int var2, int var3, int var4);

   void drawRect(int var1, int var2, int var3, int var4);

   void drawRoundRect(int var1, int var2, int var3, int var4, int var5, int var6);

   void fillArc(int var1, int var2, int var3, int var4, int var5, int var6);

   void fillRect(int var1, int var2, int var3, int var4);

   void fillRoundRect(int var1, int var2, int var3, int var4, int var5, int var6);

   void fillPolygon(int[] var1);

   void drawPolygon(int[] var1);

   void drawString(String var1, int var2, int var3);

   void drawImage(IImage var1, int var2, int var3);

   void drawImage(IImage var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9);

   void setClip(int var1, int var2, int var3, int var4);

   void setColor(int var1, boolean var2);

   void setColor(int var1, int var2, int var3);

   void setFont(IFont var1);

   void setStrokeStyle(int var1);

   int getStrokeStyle();

   int getClipHeight();

   int getClipWidth();

   int getClipX();

   int getClipY();

   int getColor();

   int getColorRed();

   int getColorGreen();

   int getColorBlue();

   float[] RGBtoHSB(int var1, int var2, int var3);

   ITransform getTransform();

   void setTransform(ITransform var1);

   void transform(ITransform var1);

   void translate(int var1, int var2);
}
