package javax.microedition.lcdui;

import emulator.Emulator;
import emulator.Recovered_62252cc3694f;
import emulator.custom.Recovered_0b90e73295e6;
import emulator.debug.Profiler;
import emulator.graphics2D.IImage;
import emulator.graphics2D.Recovered_7948865a7025;
import java.io.IOException;
import java.io.InputStream;

public class Image {
   private boolean __f_a_bbeebd879e1d;
   private IImage __f_a_bcd551e8aabd;
   private IImage __f_b_bcd551e8aabd;
   private IImage __f_c_bcd551e8aabd;
   int __f_a_a83dd0ccbffe;

   public Image(IImage var1) {
      this.__f_a_bcd551e8aabd = var1;
      this.__f_c_bcd551e8aabd = Emulator.getEmulator().newImage(this.__f_a_bcd551e8aabd.getWidth(), this.__f_a_bcd551e8aabd.getHeight(), true);
      this.resetUsedRegion();
      Profiler.totalImagePixelCount += this.getWidth() * this.getHeight();
      ++Profiler.totalImageInstances;
   }

   public void finalize() {
      Profiler.totalImagePixelCount -= this.getWidth() * this.getHeight();
      --Profiler.totalImageInstances;
   }

   public IImage getImpl() {
      return this.__f_a_bcd551e8aabd;
   }

   protected IImage getXRayBuffer() {
      return this.__f_b_bcd551e8aabd;
   }

   public IImage getUsedRegion() {
      return this.__f_c_bcd551e8aabd;
   }

   public void resetUsedRegion() {
      this.__f_c_bcd551e8aabd.setAlpha(0, 0, this.getWidth(), this.getHeight(), 128);
      this.__f_a_a83dd0ccbffe = 0;
   }

   public int getUsedCount() {
      return this.__f_a_a83dd0ccbffe;
   }

   public Graphics getGraphics() {
      if (!this.__f_a_bbeebd879e1d && !Recovered_62252cc3694f.__f_a_ef2eb5a644e8.__m_a_aae029aa0a82()) {
         throw new IllegalStateException("the image is immutable.");
      } else {
         if (this.__f_b_bcd551e8aabd == null) {
            this.__f_b_bcd551e8aabd = Emulator.getEmulator().newImage(this.getWidth(), this.getHeight(), true);
         }

         return new Graphics(this.__f_a_bcd551e8aabd, this.__f_b_bcd551e8aabd);
      }
   }

   public int getWidth() {
      return this.__f_a_bcd551e8aabd.getWidth();
   }

   public int getHeight() {
      return this.__f_a_bcd551e8aabd.getHeight();
   }

   public boolean isMutable() {
      return this.__f_a_bbeebd879e1d;
   }

   private static Image __m_a_17c236c4f8ea(byte[] var0) throws IllegalArgumentException {
      try {
         IImage var1 = Emulator.getEmulator().newImage(var0);
         return new Image(var1);
      } catch (Exception var2) {
         Emulator.getEmulator().getLogStream().println("*** createImage error!! check it ***");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public static Image createImage(byte[] var0, int var1, int var2) {
      byte[] var3 = new byte[var2];
      System.arraycopy(var0, var1, var3, 0, var2);
      return __m_a_17c236c4f8ea(var3);
   }

   public static Image createImage(InputStream var0) throws IOException {
      if (var0 == null) {
         throw new NullPointerException();
      } else {
         try {
            return __m_a_17c236c4f8ea(Recovered_0b90e73295e6.__m_a_26473517d71c(var0));
         } catch (Exception var2) {
            throw new IOException();
         }
      }
   }

   public static Image createImage(int var0, int var1) {
      Image var2;
      (var2 = new Image(Emulator.getEmulator().newImage(var0, var1, false))).__f_a_bbeebd879e1d = true;
      var2.__f_b_bcd551e8aabd = Emulator.getEmulator().newImage(var0, var1, true);
      return var2;
   }

   public static Image createImage(Image var0) {
      return createImage(var0, 0, 0, var0.getWidth(), var0.getHeight(), 0);
   }

   public static Image createImage(Image var0, int var1, int var2, int var3, int var4, int var5) {
      boolean var6;
      int var7 = (var6 = var5 != 4 && var5 != 5 && var5 != 6 && var5 != 7) ? var3 : var4;
      int var8 = var6 ? var4 : var3;
      Image var9;
      (var9 = new Image(Emulator.getEmulator().newImage(var7, var8, true, 0))).__f_a_bbeebd879e1d = true;
      var9.__f_b_bcd551e8aabd = Emulator.getEmulator().newImage(var7, var8, true, 0);
      var9.getGraphics().drawRegion(var0, var1, var2, var3, var4, var5, 0, 0, 20);
      var9.__f_a_bbeebd879e1d = false;
      return var9;
   }

   public static Image createImage(String var0) throws IOException {
      if (var0 == null) {
         throw new NullPointerException();
      } else {
         if (!var0.startsWith("/")) {
            var0 = '/' + var0;
         }

         try {
            return createImage(Recovered_0b90e73295e6.__m_a_9131ad99525f(var0));
         } catch (Exception var2) {
            throw new IOException(var0);
         }
      }
   }

   public static Image createRGBImage(int[] var0, int var1, int var2, boolean var3) {
      Image var4;
      Recovered_7948865a7025.__m_a_069c97a005de(
         (var4 = new Image(Emulator.getEmulator().newImage(var1, var2, var3))).__f_a_bcd551e8aabd, var0, var3, 0, var1, var1, var2
      );
      return var4;
   }

   public void getRGB(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      Recovered_7948865a7025.__m_a_d2bb7f491ed8(this.__f_a_bcd551e8aabd, var1, var2, var3, var4, var5, var6, var7);
   }
}
