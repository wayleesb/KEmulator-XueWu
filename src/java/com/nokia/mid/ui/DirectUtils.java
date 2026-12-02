package com.nokia.mid.ui;

import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public class DirectUtils {
   public static Image createImage(byte[] var0, int var1, int var2) {
      return Image.createImage(var0, var1, var2);
   }

   public static Image createImage(int var0, int var1, int var2) {
      return Image.createImage(var0, var1);
   }

   public static DirectGraphics getDirectGraphics(Graphics var0) {
      return new Recovered_fdde356fb7da(var0);
   }
}
