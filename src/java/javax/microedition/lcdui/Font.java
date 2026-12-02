package javax.microedition.lcdui;

import emulator.Emulator;
import emulator.graphics2D.IFont;

public class Font {
   IFont __f_a_27cb8737b03e;
   int __f_a_a83dd0ccbffe;
   int __f_b_a83dd0ccbffe;
   int __f_c_a83dd0ccbffe;
   public static final int STYLE_PLAIN = 0;
   public static final int STYLE_BOLD = 1;
   public static final int STYLE_ITALIC = 2;
   public static final int STYLE_UNDERLINED = 4;
   public static final int SIZE_SMALL = 8;
   public static final int SIZE_MEDIUM = 0;
   public static final int SIZE_LARGE = 16;
   public static final int FACE_SYSTEM = 0;
   public static final int FACE_MONOSPACE = 32;
   public static final int FACE_PROPORTIONAL = 64;
   static Font __f_a_1fbb70e34db5 = null;
   public static final int FONT_STATIC_TEXT = 0;
   public static final int FONT_INPUT_TEXT = 1;

   public Font(int var1, int var2, int var3) {
      this.__f_a_a83dd0ccbffe = var1;
      this.__f_b_a83dd0ccbffe = var3;
      this.__f_c_a83dd0ccbffe = var2;
      int var10000;
      switch(this.__f_b_a83dd0ccbffe) {
         case 0:
            var10000 = Emulator.getEmulator().getProperty().getFontMediumSize();
            break;
         case 8:
         default:
            var10000 = Emulator.getEmulator().getProperty().getFontSmallSize();
            break;
         case 16:
            var10000 = Emulator.getEmulator().getProperty().getFontLargeSize();
      }

      int var4 = var10000;
      int var5 = this.__f_c_a83dd0ccbffe;
      if ((this.__f_c_a83dd0ccbffe & 4) != 0) {
         var5 &= -5;
         Emulator.getEmulator().getLogStream().println("** Font STYLE_UNDERLINED not implemented.");
      }

      this.__f_a_27cb8737b03e = Emulator.getEmulator().newFont(var4, var5);
   }

   public IFont getImpl() {
      return this.__f_a_27cb8737b03e;
   }

   public static Font getFont(int var0, int var1, int var2) {
      return new Font(var0, var1, var2);
   }

   public static Font getDefaultFont() {
      if (__f_a_1fbb70e34db5 == null) {
         __f_a_1fbb70e34db5 = getFont(0, 0, 8);
      }

      return __f_a_1fbb70e34db5;
   }

   public int charWidth(char var1) {
      return this.__f_a_27cb8737b03e.charWidth(var1);
   }

   public int charsWidth(char[] var1, int var2, int var3) {
      String var4 = new String(var1, var2, var3);
      return this.__f_a_27cb8737b03e.stringWidth(var4);
   }

   public int substringWidth(String var1, int var2, int var3) {
      return this.__f_a_27cb8737b03e.stringWidth(var1.substring(var2, var2 + var3));
   }

   public int stringWidth(String var1) {
      return this.__f_a_27cb8737b03e.stringWidth(var1);
   }

   public int getHeight() {
      return this.__f_a_27cb8737b03e.getHeight();
   }

   public int getStyle() {
      return this.__f_c_a83dd0ccbffe;
   }

   public int getSize() {
      return this.__f_b_a83dd0ccbffe;
   }

   public int getFace() {
      return this.__f_a_a83dd0ccbffe;
   }

   public boolean isPlain() {
      return this.__f_c_a83dd0ccbffe == 0;
   }

   public boolean isBold() {
      return this.__f_c_a83dd0ccbffe == 1;
   }

   public boolean isItalic() {
      return this.__f_c_a83dd0ccbffe == 2;
   }

   public boolean isUnderlined() {
      return this.__f_c_a83dd0ccbffe == 4;
   }

   public int getBaselinePosition() {
      return this.__f_a_27cb8737b03e.getAscent();
   }

   public static Font getFont(int var0) {
      return getDefaultFont();
   }
}
