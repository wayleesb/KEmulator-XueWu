package com.nokia.mid.ui;

import emulator.Emulator;
import emulator.debug.Profiler;
import emulator.graphics2D.IGraphics2D;
import emulator.graphics2D.IImage;
import emulator.graphics2D.ITransform;
import emulator.graphics2D.Recovered_7948865a7025;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

final class Recovered_fdde356fb7da implements DirectGraphics {
   Graphics __f_a_50afa7b3ecb3;
   IGraphics2D __f_a_57eaa7d7bf01;
   static final int[][] __f_a_6d20a29d0b44 = new int[][]{
      {0, 24756}, {16384, 8372}, {8192, 16564}, {180, 24576}, {16474, 8462}, {270, 24666}, {90, 24846}, {8282, 16654}
   };

   public Recovered_fdde356fb7da(Graphics var1) {
      this.__f_a_50afa7b3ecb3 = var1;
      this.__f_a_57eaa7d7bf01 = var1.getImpl();
   }

   private static int __m_a_0f7a48eca20d(int var0) {
      for(int var1 = 0; var1 < __f_a_6d20a29d0b44.length; ++var1) {
         for(int var2 = 0; var2 < __f_a_6d20a29d0b44[var1].length; ++var2) {
            if (__f_a_6d20a29d0b44[var1][var2] == var0) {
               return var1;
            }
         }
      }

      Emulator.getEmulator().getLogStream().println("*** nokiaManip2MIDP2Manip: Invalid Nokia Manipulation: " + var0);
      return 0;
   }

   public final void drawImage(Image var1, int var2, int var3, int var4, int var5) {
      IImage var6;
      int var7 = (var6 = var1.getImpl()).getWidth();
      int var8 = var6.getHeight();
      int var9 = __m_a_0f7a48eca20d(var5);
      this.__f_a_50afa7b3ecb3.drawRegion(var1, 0, 0, var7, var8, var9, var2, var3, var4);
      ++Profiler.nokiaDrawImageCallCount;
      Profiler.nokiaDrawImagePixelCount += var7 * var8;
      --Profiler.drawRegionCallCount;
      Profiler.drawRegionPixelCount -= var7 * var8;
   }

   public final void drawPixels(short[] var1, boolean var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      IImage var11 = Recovered_7948865a7025.__m_a_60a11e03ccd8(var1, var2, var3, var4, var7, var8);
      ITransform var12 = this.__f_a_57eaa7d7bf01.getTransform().newTransform(var7, var8, __m_a_0f7a48eca20d(var9), var5, var6, 0);
      this.__f_a_50afa7b3ecb3.drawRegion(var11, 0, 0, var7, var8, var12, 65280);
      ++Profiler.nokiaDrawPixelCallCount;
      Profiler.nokiaDrawPixelPixelCount += var7 * var8;
   }

   public final void drawPixels(byte[] var1, byte[] var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      Emulator.getEmulator().getLogStream().println("***com.nokia.mid.ui.drawPixels(byte[]) not implemented yet");
   }

   public final void drawPixels(int[] var1, boolean var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      IImage var11 = Recovered_7948865a7025.__m_a_06df83f75fd0(var1, var2, var3, var4, var7, var8);
      ITransform var12 = this.__f_a_57eaa7d7bf01.getTransform().newTransform(var7, var8, __m_a_0f7a48eca20d(var9), var5, var6, 0);
      this.__f_a_50afa7b3ecb3.drawRegion(var11, 0, 0, var7, var8, var12, 65280);
      ++Profiler.nokiaDrawPixelCallCount;
      Profiler.nokiaDrawPixelPixelCount += var7 * var8;
   }

   public final void drawPolygon(int[] var1, int var2, int[] var3, int var4, int var5, int var6) {
      int[] var7 = new int[var5];
      int[] var8 = new int[var5];
      System.arraycopy(var1, var2, var7, 0, var5);
      System.arraycopy(var3, var4, var8, 0, var5);
      int[] var9 = new int[var5 << 1];

      for(int var10 = 0; var10 < var5; ++var10) {
         var9[var10 << 1] = var7[var10];
         var9[(var10 << 1) + 1] = var8[var10];
      }

      int var11 = this.__f_a_57eaa7d7bf01.getColor();
      this.__f_a_57eaa7d7bf01.setColor(var6, true);
      this.__f_a_57eaa7d7bf01.drawPolygon(var9);
      this.__f_a_57eaa7d7bf01.setColor(var11, true);
   }

   public final void drawTriangle(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      this.drawPolygon(new int[]{var1, var3, var5}, 0, new int[]{var2, var4, var6}, 0, 3, var7);
   }

   public final void fillPolygon(int[] var1, int var2, int[] var3, int var4, int var5, int var6) {
      int[] var7 = new int[var5];
      int[] var8 = new int[var5];
      System.arraycopy(var1, var2, var7, 0, var5);
      System.arraycopy(var3, var4, var8, 0, var5);
      int[] var9 = new int[var5 << 1];

      for(int var10 = 0; var10 < var5; ++var10) {
         var9[var10 << 1] = var7[var10];
         var9[(var10 << 1) + 1] = var8[var10];
      }

      int var11 = this.__f_a_57eaa7d7bf01.getColor();
      this.__f_a_57eaa7d7bf01.setColor(var6, true);
      this.__f_a_57eaa7d7bf01.fillPolygon(var9);
      this.__f_a_57eaa7d7bf01.setColor(var11, true);
   }

   public final void fillTriangle(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      this.fillPolygon(new int[]{var1, var3, var5}, 0, new int[]{var2, var4, var6}, 0, 3, var7);
   }

   public final int getAlphaComponent() {
      return this.__f_a_57eaa7d7bf01.getColor() >> 24 & 0xFF;
   }

   public final int getNativePixelFormat() {
      return 4444;
   }

   public final void getPixels(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      Recovered_7948865a7025.__m_a_d2bb7f491ed8(this.__f_a_50afa7b3ecb3.getImage(), var1, var2, var3, var4, var5, var6, var7);
   }

   public final void getPixels(short[] var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
      Recovered_7948865a7025.__m_a_4543543844fb(this.__f_a_50afa7b3ecb3.getImage(), var1, var2, var3, var4, var5, var6, var7);
   }

   public final void getPixels(byte[] var1, byte[] var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      Emulator.getEmulator().getLogStream().println("***com.nokia.mid.ui.getPixels(byte[]) not implemented yet");
   }

   public final void setARGBColor(int var1) {
      this.__f_a_57eaa7d7bf01.setColor(var1, true);
   }
}
