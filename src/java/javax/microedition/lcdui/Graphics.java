package javax.microedition.lcdui;

import emulator.Emulator;
import emulator.Recovered_b68981c32a9a;
import emulator.debug.Profiler;
import emulator.graphics2D.IGraphics2D;
import emulator.graphics2D.IImage;
import emulator.graphics2D.ITransform;
import emulator.graphics2D.Recovered_7948865a7025;
import java.util.Vector;

public class Graphics {
   IGraphics2D __f_a_57eaa7d7bf01;
   IImage __f_a_bcd551e8aabd;
   IImage __f_b_bcd551e8aabd;
   IGraphics2D __f_b_57eaa7d7bf01;
   IImage __f_c_bcd551e8aabd;
   static Vector __f_a_9710203407b8 = new Vector();
   int __f_a_a83dd0ccbffe = 0;
   int __f_b_a83dd0ccbffe = 0;
   Font __f_a_1fbb70e34db5;
   int[] __f_a_28f5b604679c = new int[6];
   public static final int HCENTER = 1;
   public static final int VCENTER = 2;
   public static final int LEFT = 4;
   public static final int RIGHT = 8;
   public static final int TOP = 16;
   public static final int BOTTOM = 32;
   public static final int BASELINE = 64;
   public static final int SOLID = 0;
   public static final int DOTTED = 1;

   public Graphics(IImage var1, IImage var2) {
      this.__f_a_bcd551e8aabd = var1;
      this.__f_a_57eaa7d7bf01 = var1.createGraphics();
      this.__f_b_bcd551e8aabd = Emulator.getEmulator().newImage(this.__f_a_bcd551e8aabd.getWidth(), this.__f_a_bcd551e8aabd.getHeight(), false);
      this.__f_c_bcd551e8aabd = var2;
      this.__f_b_57eaa7d7bf01 = var2.createGraphics();
      this.__f_b_57eaa7d7bf01.setAlpha(60);
      this.setFont(Font.getDefaultFont());
   }

   public IGraphics2D getImpl() {
      return Recovered_b68981c32a9a.__f_j_bbeebd879e1d ? this.__f_b_57eaa7d7bf01 : this.__f_a_57eaa7d7bf01;
   }

   public IImage getImage() {
      return this.__f_a_bcd551e8aabd;
   }

   public void copyArea(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      ITransform var8 = this.__f_a_57eaa7d7bf01.getTransform().newTransform(var3, var4, 0, var5, var6, var7);
      this.__f_a_bcd551e8aabd.cloneImage(this.__f_b_bcd551e8aabd);
      this.drawRegion(this.__f_b_bcd551e8aabd, var1, var2, var3, var4, var8, 16777215);
   }

   public void clipRect(int var1, int var2, int var3, int var4) {
      this.__f_a_57eaa7d7bf01.clipRect(var1, var2, var3, var4);
      this.__f_b_57eaa7d7bf01.clipRect(var1, var2, var3, var4);
   }

   public void drawArc(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__f_a_57eaa7d7bf01.drawArc(var1, var2, var3 + 1, var4 + 1, var5, var6);
      this.__m_b_2f87e17fce39(var1, var2, var3 + 1, var4 + 1, var5, var6);
   }

   public void drawLine(int var1, int var2, int var3, int var4) {
      this.__f_a_57eaa7d7bf01.drawLine(var1, var2, var3, var4);
      this.__m_b_42cf81224877(var1, var2, var3, var4);
   }

   public void drawRect(int var1, int var2, int var3, int var4) {
      this.__f_a_57eaa7d7bf01.drawRect(var1, var2, var3, var4);
      this.__m_a_42cf81224877(var1, var2, var3, var4);
   }

   public void drawRoundRect(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__f_a_57eaa7d7bf01.drawRoundRect(var1, var2, var3, var4, var5, var6);
      this.__m_a_42cf81224877(var1, var2, var3, var4);
   }

   public void drawImage(Image var1, int var2, int var3, int var4) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (!__m_a_a10325316fb2(var4, 64)) {
         throw new IllegalArgumentException();
      } else {
         label30: {
            int var10000;
            int var10001;
            if ((var4 & 8) != 0) {
               var10000 = var2;
               var10001 = var1.getWidth();
            } else {
               if ((var4 & 1) == 0) {
                  break label30;
               }

               var10000 = var2;
               var10001 = var1.getWidth() / 2;
            }

            var2 = var10000 - var10001;
         }

         label24: {
            int var5;
            int var6;
            if ((var4 & 32) != 0) {
               var5 = var3;
               var6 = var1.getHeight();
            } else {
               if ((var4 & 2) == 0) {
                  break label24;
               }

               var5 = var3;
               var6 = var1.getHeight() / 2;
            }

            var3 = var5 - var6;
         }

         this.__f_a_57eaa7d7bf01.drawImage(var1.getImpl(), var2, var3);
         this.__m_a_6e9894b4517b(var1, 0, 0, var2, var3, var1.getWidth(), var1.getHeight());
         ++var1.__f_a_a83dd0ccbffe;
         ++Profiler.drawImageCallCount;
         Profiler.drawImagePixelCount += var1.getWidth() * var1.getHeight();
      }
   }

   public void drawRegion(IImage var1, int var2, int var3, int var4, int var5, ITransform var6, int var7) {
      ITransform var8 = this.__f_a_57eaa7d7bf01.getTransform();
      this.__f_a_57eaa7d7bf01.transform(var6);
      this.__f_a_57eaa7d7bf01.drawImage(var1, var2, var3, var4, var5, 0, 0, var4, var5);
      this.__f_a_57eaa7d7bf01.setTransform(var8);
      if (var7 >= 0 && Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
         this.__f_b_57eaa7d7bf01.transform(var6);
         if (Recovered_b68981c32a9a.__f_k_bbeebd879e1d) {
            this.__f_b_57eaa7d7bf01.drawImage(var1, var2, var3, var4, var5, 0, 0, var4, var5);
         }

         this.__m_a_0f4d4a7a6c6c(0, 0, var4, var5, var7);
         this.__f_b_57eaa7d7bf01.setTransform(var8);
      }
   }

   public void drawRegion(Image var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var2 < 0 || var2 + var4 > var1.getWidth() || var3 < 0 || var3 + var5 > var1.getHeight()) {
         throw new IllegalArgumentException("region exceeds the bounds of the source image");
      } else if (var1.getImpl() == this.__f_a_bcd551e8aabd) {
         throw new IllegalArgumentException("src is the same image as the destination of this Graphics object");
      } else if (!__m_a_a10325316fb2(var9, 64)) {
         throw new IllegalArgumentException();
      } else {
         ITransform var10 = this.__f_a_57eaa7d7bf01.getTransform().newTransform(var4, var5, var6, var7, var8, var9);
         ITransform var11 = this.__f_a_57eaa7d7bf01.getTransform();
         this.__f_a_57eaa7d7bf01.transform(var10);
         this.__f_a_57eaa7d7bf01.drawImage(var1.getImpl(), var2, var3, var4, var5, 0, 0, var4, var5);
         this.__f_a_57eaa7d7bf01.setTransform(var11);
         this.__f_b_57eaa7d7bf01.transform(var10);
         this.__m_a_6e9894b4517b(var1, var2, var3, 0, 0, var4, var5);
         this.__f_b_57eaa7d7bf01.setTransform(var11);
         ++var1.__f_a_a83dd0ccbffe;
         ++Profiler.drawRegionCallCount;
         Profiler.drawRegionPixelCount += Math.abs(var4 * var5);
      }
   }

   public void drawRGB(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         ITransform var9 = this.__f_a_57eaa7d7bf01.getTransform().newTransform(var6, var7, 0, var4, var5, 0);
         IImage var10 = Recovered_7948865a7025.__m_a_06df83f75fd0(var1, var8, var2, var3, var6, var7);
         this.drawRegion(var10, 0, 0, var6, var7, var9, 16711680);
         ++Profiler.drawRGBCallCount;
         Profiler.drawRGBPixelCount += Math.abs(var6 * var7);
      }
   }

   public void drawChar(char var1, int var2, int var3, int var4) {
      this.drawString(new String(new char[]{var1}), var2, var3, var4);
   }

   public void drawChars(char[] var1, int var2, int var3, int var4, int var5, int var6) {
      this.drawString(new String(var1, var2, var3), var4, var5, var6);
   }

   public void drawSubstring(String var1, int var2, int var3, int var4, int var5, int var6) {
      this.drawString(var1.substring(var2, var2 + var3), var4, var5, var6);
   }

   public void drawString(String var1, int var2, int var3, int var4) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (!__m_a_a10325316fb2(var4, 2)) {
         throw new IllegalArgumentException();
      } else {
         Font var5;
         int var6;
         int var7;
         label33: {
            var6 = (var5 = this.getFont()).stringWidth(var1);
            var7 = var5.getHeight();
            int var10000;
            int var10001;
            if ((var4 & 8) != 0) {
               var10000 = var2;
               var10001 = var6;
            } else {
               if ((var4 & 1) == 0) {
                  break label33;
               }

               var10000 = var2;
               var10001 = var6 / 2;
            }

            var2 = var10000 - var10001;
         }

         label27: {
            int var8;
            int var9;
            if ((var4 & 32) != 0) {
               var8 = var3;
               var9 = var7;
            } else if ((var4 & 2) != 0) {
               var8 = var3;
               var9 = var7 / 2;
            } else {
               if ((var4 & 64) == 0) {
                  break label27;
               }

               var8 = var3;
               var9 = var5.getBaselinePosition();
            }

            var3 = var8 - var9;
         }

         this.__f_a_57eaa7d7bf01.drawString(var1, var2, var3 + var5.getBaselinePosition());
         this.__m_a_0f4d4a7a6c6c(var2, var3, var6, var7, 255);
      }
   }

   public void fillArc(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__f_a_57eaa7d7bf01.fillArc(var1, var2, var3, var4, var5, var6);
      this.__m_a_2f87e17fce39(var1, var2, var3, var4, var5, var6);
   }

   public void fillRect(int var1, int var2, int var3, int var4) {
      this.__f_a_57eaa7d7bf01.fillRect(var1, var2, var3, var4);
      this.__m_a_0f4d4a7a6c6c(var1, var2, var3, var4, 16777215);
   }

   public void fillRoundRect(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__f_a_57eaa7d7bf01.fillRoundRect(var1, var2, var3, var4, var5, var6);
      this.__m_a_0f4d4a7a6c6c(var1, var2, var3, var4, 16777215);
   }

   public void fillTriangle(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.__f_a_28f5b604679c[0] = var1;
      this.__f_a_28f5b604679c[1] = var2;
      this.__f_a_28f5b604679c[2] = var3;
      this.__f_a_28f5b604679c[3] = var4;
      this.__f_a_28f5b604679c[4] = var5;
      this.__f_a_28f5b604679c[5] = var6;
      this.__f_a_57eaa7d7bf01.fillPolygon(this.__f_a_28f5b604679c);
   }

   private void __m_a_6e9894b4517b(Image var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = var4;
      int var9 = var5;
      int var10 = var4 + var6;
      int var11 = var5 + var7;
      if (var4 < this.getClipX()) {
         var8 = this.getClipX();
      }

      if (var10 < this.getClipX()) {
         var10 = this.getClipX();
      }

      if (var5 < this.getClipY()) {
         var9 = this.getClipY();
      }

      if (var11 < this.getClipY()) {
         var11 = this.getClipY();
      }

      if (var8 > this.getClipX() + this.getClipWidth()) {
         var8 = this.getClipX() + this.getClipWidth();
      }

      if (var10 > this.getClipX() + this.getClipWidth()) {
         var10 = this.getClipX() + this.getClipWidth();
      }

      if (var9 > this.getClipY() + this.getClipHeight()) {
         var9 = this.getClipY() + this.getClipHeight();
      }

      if (var11 > this.getClipY() + this.getClipHeight()) {
         var11 = this.getClipY() + this.getClipHeight();
      }

      var10 -= var8;
      var11 -= var9;
      var8 -= var4 - var2;
      var9 -= var5 - var3;
      var1.getUsedRegion().setAlpha(var8, var9, var10, var11, 0);
      if (Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
         if (Recovered_b68981c32a9a.__f_k_bbeebd879e1d) {
            this.__f_b_57eaa7d7bf01.drawImage(var1.getImpl(), var2, var3, var6, var7, var4, var5, var6, var7);
         }

         if (var1.isMutable()) {
            this.__f_b_57eaa7d7bf01.drawImage(var1.getXRayBuffer(), var4, var5);
         }

         this.__m_a_0f4d4a7a6c6c(var4, var5, var6, var7, 16777215);
         if (Recovered_b68981c32a9a.__f_l_bbeebd879e1d) {
            this.__f_b_57eaa7d7bf01.setColor(255, false);
            this.__f_b_57eaa7d7bf01.drawRect(var8 + var4 - var2, var9 + var5 - var3, var10 - 1, var11 - 1);
            this.__f_b_57eaa7d7bf01.setColor(0, false);
            this.__f_b_57eaa7d7bf01.fillRect(var8 - 1 + var4 - var2, var9 - 1 + var5 - var3, 3, 3);
         }
      }
   }

   private void __m_a_2f87e17fce39(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
         this.__f_b_57eaa7d7bf01.setColor(16777215, false);
         this.__f_b_57eaa7d7bf01.fillArc(var1, var2, var3, var4, var5, var6);
         this.__m_a_da8c82d5d403();
      }
   }

   private void __m_b_2f87e17fce39(int var1, int var2, int var3, int var4, int var5, int var6) {
      if (Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
         this.__f_b_57eaa7d7bf01.setColor(16777215, false);
         this.__f_b_57eaa7d7bf01.drawArc(var1, var2, var3, var4, var5, var6);
         this.__m_a_da8c82d5d403();
      }
   }

   private void __m_a_0f4d4a7a6c6c(int var1, int var2, int var3, int var4, int var5) {
      if (Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
         this.__f_b_57eaa7d7bf01.setColor(var5, false);
         this.__f_b_57eaa7d7bf01.fillRect(var1, var2, var3, var4);
         this.__m_a_da8c82d5d403();
      }
   }

   private void __m_a_42cf81224877(int var1, int var2, int var3, int var4) {
      if (Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
         this.__f_b_57eaa7d7bf01.setColor(16777215, false);
         this.__f_b_57eaa7d7bf01.drawRect(var1, var2, var3, var4);
         this.__m_a_da8c82d5d403();
      }
   }

   private void __m_b_42cf81224877(int var1, int var2, int var3, int var4) {
      if (Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
         this.__f_b_57eaa7d7bf01.setColor(16777215, false);
         this.__f_b_57eaa7d7bf01.drawLine(var1, var2, var3, var4);
         this.__m_a_da8c82d5d403();
      }
   }

   private void __m_a_da8c82d5d403() {
      if (!__f_a_9710203407b8.contains(this.__f_c_bcd551e8aabd)) {
         __f_a_9710203407b8.add(this.__f_c_bcd551e8aabd);
      }
   }

   protected static void resetXRayCache() {
      for(int var0 = __f_a_9710203407b8.size() - 1; var0 >= 0; --var0) {
         IImage var1;
         IGraphics2D var2;
         (var2 = (var1 = (IImage)__f_a_9710203407b8.get(var0)).getGraphics()).setColor(0, false);
         var2.setAlpha(255);
         var2.setClip(0, 0, var1.getWidth(), var1.getHeight());
         var2.fillRect(0, 0, var1.getWidth(), var1.getHeight());
         var2.setAlpha(60);
      }

      __f_a_9710203407b8.clear();
   }

   public int getClipHeight() {
      return this.__f_a_57eaa7d7bf01.getClipHeight();
   }

   public int getClipWidth() {
      return this.__f_a_57eaa7d7bf01.getClipWidth();
   }

   public int getClipX() {
      return this.__f_a_57eaa7d7bf01.getClipX();
   }

   public int getClipY() {
      return this.__f_a_57eaa7d7bf01.getClipY();
   }

   public int getColor() {
      return this.__f_a_57eaa7d7bf01.getColor();
   }

   public Font getFont() {
      return this.__f_a_1fbb70e34db5;
   }

   public int getGreenComponent() {
      return this.__f_a_57eaa7d7bf01.getColorGreen();
   }

   public int getRedComponent() {
      return this.__f_a_57eaa7d7bf01.getColorRed();
   }

   public int getBlueComponent() {
      return this.__f_a_57eaa7d7bf01.getColorBlue();
   }

   public int getTranslateX() {
      return this.__f_a_a83dd0ccbffe;
   }

   public int getTranslateY() {
      return this.__f_b_a83dd0ccbffe;
   }

   public void setClip(int var1, int var2, int var3, int var4) {
      this.__f_a_57eaa7d7bf01.setClip(var1, var2, var3, var4);
      this.__f_b_57eaa7d7bf01.setClip(var1, var2, var3, var4);
   }

   public void setColor(int var1) {
      this.__f_a_57eaa7d7bf01.setColor(var1, false);
   }

   public void setColor(int var1, int var2, int var3) {
      this.__f_a_57eaa7d7bf01.setColor(var1, var2, var3);
   }

   public void setFont(Font var1) {
      this.__f_a_1fbb70e34db5 = var1 == null ? Font.getDefaultFont() : var1;
      this.__f_a_57eaa7d7bf01.setFont(this.__f_a_1fbb70e34db5.getImpl());
   }

   public int getGrayScale() {
      int var1 = this.getRedComponent();
      int var2 = this.getGreenComponent();
      int var3 = this.getBlueComponent();
      return (int)(255.0F * this.__f_a_57eaa7d7bf01.RGBtoHSB(var1, var2, var3)[2]);
   }

   public void setGrayScale(int var1) {
      if ((var1 & -256) > 0) {
         throw new IllegalArgumentException();
      } else {
         this.setColor(var1, var1, var1);
      }
   }

   public void translate(int var1, int var2) {
      this.__f_a_a83dd0ccbffe += var1;
      this.__f_b_a83dd0ccbffe += var2;
      this.__f_a_57eaa7d7bf01.translate(var1, var2);
      this.__f_b_57eaa7d7bf01.translate(var1, var2);
   }

   public int getDisplayColor(int var1) {
      return var1;
   }

   public void setStrokeStyle(int var1) {
      this.__f_a_57eaa7d7bf01.setStrokeStyle(var1);
   }

   public int getStrokeStyle() {
      return this.__f_a_57eaa7d7bf01.getStrokeStyle();
   }

   private static boolean __m_a_a10325316fb2(int var0, int var1) {
      if (var0 == 0) {
         return true;
      } else {
         boolean var2;
         if (var2 = var0 > 0 && var0 < 128 && (var0 & var1) == 0) {
            int var3;
            var2 = (var3 = var0 & 114) != 0 && (var3 & var3 - 1) == 0;
         }

         if (var2) {
            int var4;
            var2 = (var4 = var0 & 13) != 0 && (var4 & var4 - 1) == 0;
         }

         return var2;
      }
   }
}
