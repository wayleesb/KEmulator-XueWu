package emulator.graphics2D.awt;

import emulator.graphics2D.IFont;
import emulator.graphics2D.IGraphics2D;
import emulator.graphics2D.IImage;
import emulator.graphics2D.ITransform;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public final class Recovered_0e674645c0a5 implements IGraphics2D {
   Graphics2D __f_a_28724f10bcbd;
   int __f_a_a83dd0ccbffe;
   int __f_b_a83dd0ccbffe;
   private int __f_c_a83dd0ccbffe;

   public Recovered_0e674645c0a5(BufferedImage var1) {
      this.__f_a_28724f10bcbd = var1.createGraphics();
      this.__f_a_28724f10bcbd.setColor(new Color(0, 0, 0));
      this.__f_a_a83dd0ccbffe = var1.getWidth();
      this.__f_b_a83dd0ccbffe = var1.getHeight();
   }

   public final Graphics2D __m_a_c0d97488bf43() {
      return this.__f_a_28724f10bcbd;
   }

   public final void setAlpha(int var1) {
      this.__f_a_28724f10bcbd.setComposite(AlphaComposite.getInstance(3, (float)var1 / 255.0F));
   }

   public final void clipRect(int var1, int var2, int var3, int var4) {
      this.__f_a_28724f10bcbd.clipRect(var1, var2, var3, var4);
   }

   public final void drawArc(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__f_a_28724f10bcbd.drawArc(var1, var2, var3 + 1, var4 + 1, var5, var6);
   }

   public final void drawLine(int var1, int var2, int var3, int var4) {
      this.__f_a_28724f10bcbd.drawLine(var1, var2, var3, var4);
   }

   public final void drawRect(int var1, int var2, int var3, int var4) {
      this.__f_a_28724f10bcbd.drawRect(var1, var2, var3, var4);
   }

   public final void drawRoundRect(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__f_a_28724f10bcbd.drawRoundRect(var1, var2, var3, var4, var5, var6);
   }

   public final void fillArc(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__f_a_28724f10bcbd.fillArc(var1, var2, var3, var4, var5, var6);
   }

   public final void fillRect(int var1, int var2, int var3, int var4) {
      this.__f_a_28724f10bcbd.fillRect(var1, var2, var3, var4);
   }

   public final void fillRoundRect(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__f_a_28724f10bcbd.fillRoundRect(var1, var2, var3, var4, var5, var6);
   }

   public final void fillPolygon(int[] var1) {
      int var2;
      int[] var3 = new int[var2 = var1.length >> 1];
      int[] var4 = new int[var2];

      for(int var5 = 0; var5 < var2; ++var5) {
         var3[var5] = var1[var5 << 1];
         var4[var5] = var1[(var5 << 1) + 1];
      }

      this.__f_a_28724f10bcbd.fillPolygon(var3, var4, var2);
   }

   public final void drawPolygon(int[] var1) {
      int var2;
      int[] var3 = new int[var2 = var1.length >> 1];
      int[] var4 = new int[var2];

      for(int var5 = 0; var5 < var2; ++var5) {
         var3[var5] = var1[var5 << 1];
         var4[var5] = var1[(var5 << 1) + 1];
      }

      this.__f_a_28724f10bcbd.drawPolygon(var3, var4, var2);
   }

   public final void drawString(String var1, int var2, int var3) {
      this.__f_a_28724f10bcbd.drawString(var1, var2, var3);
   }

   public final void drawImage(IImage var1, int var2, int var3) {
      this.__f_a_28724f10bcbd.drawImage(((Recovered_fc2c0d43b9dc)var1).__m_a_a37822cae0a1(), var2, var3, null);
   }

   public final void drawImage(IImage var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      this.__f_a_28724f10bcbd
         .drawImage(((Recovered_fc2c0d43b9dc)var1).__m_a_a37822cae0a1(), var6, var7, var6 + var8, var7 + var9, var2, var3, var2 + var4, var3 + var5, null);
   }

   public final void setClip(int var1, int var2, int var3, int var4) {
      this.__f_a_28724f10bcbd.setClip(var1, var2, var3, var4);
   }

   public final void setColor(int var1, boolean var2) {
      this.__f_a_28724f10bcbd.setColor(new Color(var1, var2));
   }

   public final void setColor(int var1, int var2, int var3) {
      this.__f_a_28724f10bcbd.setColor(new Color(var1, var2, var3));
   }

   public final void setFont(IFont var1) {
      this.__f_a_28724f10bcbd.setFont(((Recovered_c2c3c06a1c15)var1).__m_a_798d11d54cd0());
   }

   public final void setStrokeStyle(int var1) {
      label14: {
         Graphics2D var10000;
         BasicStroke var10001;
         if (var1 == 0) {
            var10000 = this.__f_a_28724f10bcbd;
            var10001 = new BasicStroke(1.0F);
         } else {
            if (var1 != 1) {
               break label14;
            }

            float[] var2 = new float[]{3.0F, 3.0F};
            BasicStroke var3 = new BasicStroke(1.0F, 0, 0, 10.0F, var2, 0.0F);
            var10000 = this.__f_a_28724f10bcbd;
            var10001 = var3;
         }

         var10000.setStroke(var10001);
      }

      this.__f_c_a83dd0ccbffe = var1;
   }

   public final int getStrokeStyle() {
      return this.__f_c_a83dd0ccbffe;
   }

   public final int getClipHeight() {
      return this.__f_a_28724f10bcbd.getClipBounds() == null ? this.__f_b_a83dd0ccbffe : this.__f_a_28724f10bcbd.getClipBounds().height;
   }

   public final int getClipWidth() {
      return this.__f_a_28724f10bcbd.getClipBounds() == null ? this.__f_a_a83dd0ccbffe : this.__f_a_28724f10bcbd.getClipBounds().width;
   }

   public final int getClipX() {
      return this.__f_a_28724f10bcbd.getClipBounds() == null ? 0 : this.__f_a_28724f10bcbd.getClipBounds().x;
   }

   public final int getClipY() {
      return this.__f_a_28724f10bcbd.getClipBounds() == null ? 0 : this.__f_a_28724f10bcbd.getClipBounds().y;
   }

   public final int getColor() {
      return this.__f_a_28724f10bcbd.getColor().getRGB();
   }

   public final int getColorRed() {
      return this.__f_a_28724f10bcbd.getColor().getRed();
   }

   public final int getColorGreen() {
      return this.__f_a_28724f10bcbd.getColor().getGreen();
   }

   public final int getColorBlue() {
      return this.__f_a_28724f10bcbd.getColor().getBlue();
   }

   public final float[] RGBtoHSB(int var1, int var2, int var3) {
      return Color.RGBtoHSB(var1, var2, var3, null);
   }

   public final ITransform getTransform() {
      return new Recovered_f9c5a11a465f(this.__f_a_28724f10bcbd.getTransform());
   }

   public final void setTransform(ITransform var1) {
      this.__f_a_28724f10bcbd.setTransform(((Recovered_f9c5a11a465f)var1).__m_a_86c17a0025d3());
   }

   public final void transform(ITransform var1) {
      this.__f_a_28724f10bcbd.transform(((Recovered_f9c5a11a465f)var1).__m_a_86c17a0025d3());
   }

   public final void translate(int var1, int var2) {
      this.__f_a_28724f10bcbd.translate(var1, var2);
   }
}
