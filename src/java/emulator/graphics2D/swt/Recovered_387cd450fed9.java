package emulator.graphics2D.swt;

import emulator.graphics2D.IFont;
import emulator.graphics2D.IGraphics2D;
import emulator.graphics2D.IImage;
import emulator.graphics2D.ITransform;
import org.eclipse.swt.graphics.Color;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Recovered_46c488d7f585;
import org.eclipse.swt.graphics.Rectangle;
import org.eclipse.swt.graphics.Transform;

public final class Recovered_387cd450fed9 implements IGraphics2D {
   Recovered_46c488d7f585 __f_a_a70b390d455d;
   Color __f_a_19703077bc99;
   int __f_a_a83dd0ccbffe;
   int __f_b_a83dd0ccbffe;

   public Recovered_387cd450fed9(Image var1) {
      this.__f_a_a70b390d455d = new Recovered_46c488d7f585(var1);
      Transform var2 = new Transform(null);
      this.__f_a_a70b390d455d.getTransform(var2);
      var2.dispose();
      this.__f_a_19703077bc99 = new Color(null, 0, 0, 0);
      this.__f_a_a83dd0ccbffe = var1.getImageData().width;
      this.__f_b_a83dd0ccbffe = var1.getImageData().height;
   }

   public final Recovered_46c488d7f585 __m_a_94c932e06526() {
      return this.__f_a_a70b390d455d;
   }

   public final void finalize() {
      if (!this.__f_a_a70b390d455d.isDisposed()) {
         this.__f_a_a70b390d455d.dispose();
      }

      if (!this.__f_a_19703077bc99.isDisposed()) {
         this.__f_a_19703077bc99.dispose();
      }
   }

   public final void setAlpha(int var1) {
      this.__f_a_a70b390d455d.setAlpha(var1);
   }

   public final void clipRect(int var1, int var2, int var3, int var4) {
      Rectangle var5 = this.__f_a_a70b390d455d.getClipping();
      Rectangle var6 = new Rectangle(var1, var2, var3, var4);
      Rectangle var7 = var5.intersection(var6);
      this.__f_a_a70b390d455d.setClipping(var7.__f_x_a83dd0ccbffe - 1, var7.__f_y_a83dd0ccbffe - 1, var7.width + 1, var7.height + 1);
   }

   public final void drawArc(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__f_a_a70b390d455d.setForeground(this.__f_a_19703077bc99);
      this.__f_a_a70b390d455d.drawArc(var1, var2, var3, var4, var5, var6);
   }

   public final void drawLine(int var1, int var2, int var3, int var4) {
      this.__f_a_a70b390d455d.setForeground(this.__f_a_19703077bc99);
      this.__f_a_a70b390d455d.drawLine(var1, var2, var3, var4);
   }

   public final void drawRect(int var1, int var2, int var3, int var4) {
      this.__f_a_a70b390d455d.setForeground(this.__f_a_19703077bc99);
      this.__f_a_a70b390d455d.drawRectangle(var1, var2, var3, var4);
   }

   public final void drawRoundRect(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__f_a_a70b390d455d.setForeground(this.__f_a_19703077bc99);
      this.__f_a_a70b390d455d.drawRoundRectangle(var1, var2, var3, var4, var5, var6);
   }

   public final void fillArc(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__f_a_a70b390d455d.setBackground(this.__f_a_19703077bc99);
      this.__f_a_a70b390d455d.fillArc(var1, var2, var3, var4, var5, var6);
   }

   public final void fillRect(int var1, int var2, int var3, int var4) {
      this.__f_a_a70b390d455d.setBackground(this.__f_a_19703077bc99);
      this.__f_a_a70b390d455d.fillRectangle(var1, var2, var3, var4);
   }

   public final void fillRoundRect(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__f_a_a70b390d455d.setBackground(this.__f_a_19703077bc99);
      this.__f_a_a70b390d455d.fillRoundRectangle(var1, var2, var3, var4, var5, var6);
   }

   public final void fillPolygon(int[] var1) {
      this.__f_a_a70b390d455d.setBackground(this.__f_a_19703077bc99);
      this.__f_a_a70b390d455d.fillPolygon(var1);
   }

   public final void drawPolygon(int[] var1) {
      this.__f_a_a70b390d455d.setForeground(this.__f_a_19703077bc99);
      this.__f_a_a70b390d455d.drawPolygon(var1);
   }

   public final void drawString(String var1, int var2, int var3) {
      this.__f_a_a70b390d455d.setForeground(this.__f_a_19703077bc99);
      this.__f_a_a70b390d455d.drawString(var1, var2, var3 - this.__f_a_a70b390d455d.getFontMetrics().getAscent(), true);
   }

   public final void drawImage(IImage var1, int var2, int var3) {
      ((Recovered_bf4e13180538)var1).__m_a_21288405a3eb(this.__f_a_a70b390d455d, var2, var3);
   }

   public final void drawImage(IImage var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      ((Recovered_bf4e13180538)var1).__m_a_b26d92951386(this.__f_a_a70b390d455d, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public final void setClip(int var1, int var2, int var3, int var4) {
      this.__f_a_a70b390d455d.setClipping(var1, var2, var3, var4);
   }

   public final void setColor(int var1, boolean var2) {
      int var3 = var1 >> 16 & 0xFF;
      int var4 = var1 >> 8 & 0xFF;
      int var5 = var1 & 0xFF;
      this.__f_a_19703077bc99.dispose();
      this.__f_a_19703077bc99 = new Color(null, var3, var4, var5);
   }

   public final void setColor(int var1, int var2, int var3) {
      this.__f_a_19703077bc99.dispose();
      this.__f_a_19703077bc99 = new Color(null, var1, var2, var3);
   }

   public final void setFont(IFont var1) {
      this.__f_a_a70b390d455d.setFont(((Recovered_7c92f44e8ffa)var1).__m_a_183d909d57ae());
   }

   public final int getClipHeight() {
      return this.__f_a_a70b390d455d.isClipped() ? this.__f_a_a70b390d455d.getClipping().height : this.__f_b_a83dd0ccbffe;
   }

   public final int getClipWidth() {
      return this.__f_a_a70b390d455d.isClipped() ? this.__f_a_a70b390d455d.getClipping().width : this.__f_a_a83dd0ccbffe;
   }

   public final int getClipX() {
      return this.__f_a_a70b390d455d.isClipped() ? this.__f_a_a70b390d455d.getClipping().__f_x_a83dd0ccbffe : 0;
   }

   public final int getClipY() {
      return this.__f_a_a70b390d455d.isClipped() ? this.__f_a_a70b390d455d.getClipping().__f_y_a83dd0ccbffe : 0;
   }

   public final int getColor() {
      return ((this.__f_a_19703077bc99.getRed() & 0xFF) << 16)
         + ((this.__f_a_19703077bc99.getGreen() & 0xFF) << 8)
         + (this.__f_a_19703077bc99.getBlue() & 0xFF);
   }

   public final int getColorRed() {
      return this.__f_a_19703077bc99.getRed();
   }

   public final int getColorGreen() {
      return this.__f_a_19703077bc99.getGreen();
   }

   public final int getColorBlue() {
      return this.__f_a_19703077bc99.getBlue();
   }

   public final float[] RGBtoHSB(int var1, int var2, int var3) {
      float[] var4 = new float[3];
      int var5 = var1 <= var2 ? var2 : var1;
      if (var3 > var5) {
         var5 = var3;
      }

      int var6 = var1 >= var2 ? var2 : var1;
      if (var3 < var6) {
         var6 = var3;
      }

      float var7;
      float var8;
      float var9;
      label38: {
         var7 = (float)var5 / 255.0F;
         float var10000 = var5 != 0 ? (float)(var5 - var6) / (float)var5 : 0.0F;
         var8 = var5 != 0 ? (float)(var5 - var6) / (float)var5 : 0.0F;
         if (var10000 == 0.0F) {
            var10000 = 0.0F;
         } else {
            float var10 = (float)(var5 - var1) / (float)(var5 - var6);
            float var11 = (float)(var5 - var2) / (float)(var5 - var6);
            float var12 = (float)(var5 - var3) / (float)(var5 - var6);
            float var10001;
            if (var1 == var5) {
               var10000 = var12;
               var10001 = var11;
            } else if (var2 == var5) {
               var10000 = 2.0F + var10;
               var10001 = var12;
            } else {
               var10000 = 4.0F + var11;
               var10001 = var10;
            }

            if (!((var9 = (var10000 - var10001) / 6.0F) < 0.0F)) {
               break label38;
            }

            var10000 = var9 + 1.0F;
         }

         var9 = var10000;
      }

      var4[0] = var9;
      var4[1] = var8;
      var4[2] = var7;
      return var4;
   }

   public final ITransform getTransform() {
      Transform var1 = new Transform(null);
      this.__f_a_a70b390d455d.getTransform(var1);
      Recovered_6fc1bbedcaf1 var2 = new Recovered_6fc1bbedcaf1(var1);
      var1.dispose();
      return var2;
   }

   public final void setTransform(ITransform var1) {
      Transform var2 = ((Recovered_6fc1bbedcaf1)var1).__m_a_e0c0efef8c4d();
      this.__f_a_a70b390d455d.setTransform(var2);
      var2.dispose();
   }

   public final void transform(ITransform var1) {
      Transform var2 = new Transform(null);
      this.__f_a_a70b390d455d.getTransform(var2);
      Recovered_6fc1bbedcaf1 var3 = new Recovered_6fc1bbedcaf1(var2);
      var2.dispose();
      var3.transform(var1);
      var2 = var3.__m_a_e0c0efef8c4d();
      this.__f_a_a70b390d455d.setTransform(var2);
      var2.dispose();
   }

   public final void translate(int var1, int var2) {
      Transform var3 = new Transform(null);
      this.__f_a_a70b390d455d.getTransform(var3);
      var3.translate((float)var1, (float)var2);
      this.__f_a_a70b390d455d.setTransform(var3);
      var3.dispose();
   }

   public final void setStrokeStyle(int var1) {
      Recovered_46c488d7f585 var10000;
      byte var10001;
      if (var1 == 0) {
         var10000 = this.__f_a_a70b390d455d;
         var10001 = 1;
      } else {
         if (var1 != 1) {
            return;
         }

         var10000 = this.__f_a_a70b390d455d;
         var10001 = 3;
      }

      var10000.setLineStyle(var10001);
   }

   public final int getStrokeStyle() {
      return this.__f_a_a70b390d455d.getLineStyle() == 1 ? 0 : 1;
   }
}
