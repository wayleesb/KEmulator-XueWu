package emulator.graphics2D.awt;

import emulator.graphics2D.IFont;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.image.BufferedImage;

public final class Recovered_c2c3c06a1c15 implements IFont {
   private Font __f_a_a682c5d5f0ba;
   private FontMetrics __f_a_feacb1cb2719;

   public Recovered_c2c3c06a1c15(String var1, int var2, int var3) {
      this.__f_a_a682c5d5f0ba = new Font(var1, var3, var2);
      this.__f_a_feacb1cb2719 = new BufferedImage(1, 1, 1).getGraphics().getFontMetrics(this.__f_a_a682c5d5f0ba);
   }

   public final Font __m_a_798d11d54cd0() {
      return this.__f_a_a682c5d5f0ba;
   }

   public final int charWidth(char var1) {
      return this.__f_a_feacb1cb2719.charWidth(var1);
   }

   public final int stringWidth(String var1) {
      return this.__f_a_feacb1cb2719.stringWidth(var1);
   }

   public final int getHeight() {
      return this.__f_a_feacb1cb2719.getHeight();
   }

   public final int getAscent() {
      return this.__f_a_feacb1cb2719.getAscent();
   }
}
