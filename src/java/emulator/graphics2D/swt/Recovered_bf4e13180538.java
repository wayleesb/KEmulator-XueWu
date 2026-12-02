package emulator.graphics2D.swt;

import emulator.graphics2D.IGraphics2D;
import emulator.graphics2D.IImage;
import emulator.graphics2D.Recovered_cbe217e01436;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import javax.imageio.ImageIO;
import org.eclipse.swt.graphics.Color;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.ImageData;
import org.eclipse.swt.graphics.PaletteData;
import org.eclipse.swt.graphics.RGB;
import org.eclipse.swt.graphics.Recovered_46c488d7f585;

public final class Recovered_bf4e13180538 implements IImage {
   Image __f_a_4fa13d5e3f62;
   ImageData __f_a_2fb34cae92f6;
   Recovered_387cd450fed9 __f_a_d419489b1cdf;
   int[] __f_a_28f5b604679c;
   int __f_a_a83dd0ccbffe;
   boolean __f_a_bbeebd879e1d;
   boolean __f_b_bbeebd879e1d;
   private static final PaletteData __f_a_4e5192441ef9 = new PaletteData(65280, 16711680, -16777216);

   public Recovered_bf4e13180538(byte[] var1) {
      this(new ByteArrayInputStream(var1));
   }

   public Recovered_bf4e13180538(InputStream var1) {
      this.__f_a_2fb34cae92f6 = new ImageData(var1);
      this.__f_a_bbeebd879e1d = this.__f_a_2fb34cae92f6.getTransparencyType() != 0;
      this.__f_b_bbeebd879e1d = false;
      this.__f_a_a83dd0ccbffe = this.__f_a_2fb34cae92f6.width * this.__f_a_2fb34cae92f6.height;
      this.__f_a_28f5b604679c = new int[this.__f_a_a83dd0ccbffe];
      if (this.__f_a_bbeebd879e1d && !this.__f_a_2fb34cae92f6.palette.isDirect && this.__f_a_2fb34cae92f6.transparentPixel != -1) {
         RGB var2 = this.__f_a_2fb34cae92f6.palette.colors[this.__f_a_2fb34cae92f6.transparentPixel];

         for(int var3 = this.__f_a_2fb34cae92f6.palette.colors.length - 1; var3 >= 0; --var3) {
            if (var3 != this.__f_a_2fb34cae92f6.transparentPixel && var2.equals(this.__f_a_2fb34cae92f6.palette.colors[var3])) {
               RGB var10000;
               int var10001;
               if (this.__f_a_2fb34cae92f6.palette.colors[var3].red == 255) {
                  var10000 = this.__f_a_2fb34cae92f6.palette.colors[var3];
                  var10001 = 254;
               } else {
                  var10000 = this.__f_a_2fb34cae92f6.palette.colors[var3];
                  var10001 = this.__f_a_2fb34cae92f6.palette.colors[var3].red + 1;
               }

               var10000.red = var10001;
            }
         }
      }
   }

   public Recovered_bf4e13180538(int var1, int var2, boolean var3, int var4) {
      this.__f_a_4fa13d5e3f62 = new Image(null, var1, var2);
      Recovered_46c488d7f585 var5 = new Recovered_46c488d7f585(this.__f_a_4fa13d5e3f62);
      Color var6 = new Color(null, var4 >> 16 & 0xFF, var4 >> 8 & 0xFF, var4 & 0xFF);
      var5.setBackground(var6);
      var5.fillRectangle(0, 0, var1, var2);
      var5.dispose();
      var6.dispose();
      this.__f_a_2fb34cae92f6 = this.__f_a_4fa13d5e3f62.getImageData();
      this.__f_a_4fa13d5e3f62.dispose();
      this.__f_b_bbeebd879e1d = false;
      this.__f_a_bbeebd879e1d = var3;
      this.__f_a_a83dd0ccbffe = var1 * var2;
      this.__f_a_28f5b604679c = new int[this.__f_a_a83dd0ccbffe];
   }

   public final void finalize() {
      if (this.__f_a_4fa13d5e3f62 != null && !this.__f_a_4fa13d5e3f62.isDisposed()) {
         this.__f_a_4fa13d5e3f62.dispose();
      }

      if (this.__f_a_d419489b1cdf != null) {
         this.__f_a_d419489b1cdf.finalize();
         this.__f_a_d419489b1cdf = null;
      }

      this.__f_b_bbeebd879e1d = false;
   }

   public final IGraphics2D createGraphics() {
      if (this.__f_b_bbeebd879e1d) {
         if (this.__f_a_d419489b1cdf == null) {
            this.__f_a_d419489b1cdf = new Recovered_387cd450fed9(this.__f_a_4fa13d5e3f62);
         } else {
            this.__f_a_d419489b1cdf.setTransform(new Recovered_6fc1bbedcaf1());
         }
      } else {
         this.__f_a_4fa13d5e3f62 = new Image(null, this.__f_a_2fb34cae92f6.width, this.__f_a_2fb34cae92f6.height);
         Recovered_46c488d7f585 var1 = new Recovered_46c488d7f585(this.__f_a_4fa13d5e3f62);
         Image var2 = new Image(null, this.__f_a_2fb34cae92f6);
         var1.drawImage(var2, 0, 0);
         var1.dispose();
         var2.dispose();
         if (this.__f_a_d419489b1cdf != null) {
            this.__f_a_d419489b1cdf.finalize();
            this.__f_a_d419489b1cdf = null;
         }

         this.__f_a_d419489b1cdf = new Recovered_387cd450fed9(this.__f_a_4fa13d5e3f62);
         this.__f_b_bbeebd879e1d = true;
      }

      return this.__f_a_d419489b1cdf;
   }

   public final IGraphics2D getGraphics() {
      return this.__f_a_d419489b1cdf;
   }

   public final void __m_a_21288405a3eb(Recovered_46c488d7f585 var1, int var2, int var3) {
      if (this.__f_b_bbeebd879e1d) {
         var1.drawImage(this.__f_a_4fa13d5e3f62, var2, var3);
      } else {
         this.__f_a_4fa13d5e3f62 = new Image(null, this.__f_a_2fb34cae92f6);
         var1.drawImage(this.__f_a_4fa13d5e3f62, var2, var3);
         this.__f_a_4fa13d5e3f62.dispose();
      }
   }

   public final void __m_a_b26d92951386(Recovered_46c488d7f585 var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (this.__f_b_bbeebd879e1d) {
         var1.drawImage(this.__f_a_4fa13d5e3f62, var2, var3, var4, var5, var6, var7, var8, var9);
      } else {
         this.__f_a_4fa13d5e3f62 = new Image(null, this.__f_a_2fb34cae92f6);
         var1.drawImage(this.__f_a_4fa13d5e3f62, var2, var3, var4, var5, var6, var7, var8, var9);
         this.__f_a_4fa13d5e3f62.dispose();
      }
   }

   public final int getWidth() {
      return this.__f_a_2fb34cae92f6.width;
   }

   public final int getHeight() {
      return this.__f_a_2fb34cae92f6.height;
   }

   public final int[] getData() {
      if (this.__f_b_bbeebd879e1d) {
         this.__f_a_2fb34cae92f6 = this.__f_a_4fa13d5e3f62.getImageData();
      }

      this.__f_a_2fb34cae92f6.getPixels(0, 0, this.__f_a_a83dd0ccbffe, this.__f_a_28f5b604679c, 0);
      if (this.__f_a_2fb34cae92f6.alphaData != null) {
         for(int var1 = this.__f_a_a83dd0ccbffe - 1; var1 >= 0; --var1) {
            RGB var2 = this.__f_a_2fb34cae92f6.palette.getRGB(this.__f_a_28f5b604679c[var1]);
            this.__f_a_28f5b604679c[var1] = (this.__f_a_2fb34cae92f6.alphaData[var1] << 24)
               + ((var2.red & 0xFF) << 16)
               + ((var2.green & 0xFF) << 8)
               + (var2.blue & 0xFF);
         }
      } else if (this.__f_a_2fb34cae92f6.transparentPixel != -1 && !this.__f_a_2fb34cae92f6.palette.isDirect) {
         for(int var4 = this.__f_a_a83dd0ccbffe - 1; var4 >= 0; --var4) {
            int[] var10000;
            int var10001;
            int var10002;
            if (this.__f_a_28f5b604679c[var4] == this.__f_a_2fb34cae92f6.transparentPixel) {
               var10000 = this.__f_a_28f5b604679c;
               var10001 = var4;
               var10002 = 0;
            } else {
               RGB var6 = this.__f_a_2fb34cae92f6.palette.getRGB(this.__f_a_28f5b604679c[var4]);
               var10000 = this.__f_a_28f5b604679c;
               var10001 = var4;
               var10002 = -16777216 + ((var6.red & 0xFF) << 16) + ((var6.green & 0xFF) << 8) + (var6.blue & 0xFF);
            }

            var10000[var10001] = var10002;
         }
      } else {
         for(int var3 = this.__f_a_a83dd0ccbffe - 1; var3 >= 0; --var3) {
            RGB var5 = this.__f_a_2fb34cae92f6.palette.getRGB(this.__f_a_28f5b604679c[var3]);
            this.__f_a_28f5b604679c[var3] = -16777216 + ((var5.red & 0xFF) << 16) + ((var5.green & 0xFF) << 8) + (var5.blue & 0xFF);
         }
      }

      return this.__f_a_28f5b604679c;
   }

   public final void setAlpha(int var1, int var2, int var3, int var4, int var5) {
      if (var1 < this.__f_a_2fb34cae92f6.width && var2 < this.__f_a_2fb34cae92f6.height) {
         if (var1 < 0) {
            var1 = 0;
         }

         if (var2 < 0) {
            var2 = 0;
         }

         if (var1 + var3 > this.__f_a_2fb34cae92f6.width) {
            var3 = this.__f_a_2fb34cae92f6.width - var1;
         }

         if (var2 + var4 > this.__f_a_2fb34cae92f6.height) {
            var4 = this.__f_a_2fb34cae92f6.height - var2;
         }

         byte[] var6 = new byte[var3];

         for(int var7 = 0; var7 < var3; ++var7) {
            var6[var7] = (byte)var5;
         }

         if (this.__f_a_2fb34cae92f6.alphaData == null) {
            this.__f_a_2fb34cae92f6.alphaData = new byte[this.__f_a_2fb34cae92f6.width * this.__f_a_2fb34cae92f6.height];
         }

         for(int var8 = var2; var8 < var2 + var4; ++var8) {
            System.arraycopy(var6, 0, this.__f_a_2fb34cae92f6.alphaData, var8 * this.__f_a_2fb34cae92f6.width + var1, var3);
         }

         if (this.__f_b_bbeebd879e1d) {
            this.__f_b_bbeebd879e1d = false;
            if (this.__f_a_4fa13d5e3f62 != null && !this.__f_a_4fa13d5e3f62.isDisposed()) {
               this.__f_a_4fa13d5e3f62.dispose();
            }

            if (this.__f_a_d419489b1cdf != null) {
               this.__f_a_d419489b1cdf.finalize();
               this.__f_a_d419489b1cdf = null;
            }
         }
      }
   }

   public final void setData(int[] var1) {
      this.__f_a_2fb34cae92f6 = new ImageData(this.__f_a_2fb34cae92f6.width, this.__f_a_2fb34cae92f6.height, 32, __f_a_4e5192441ef9);
      int var2 = this.__f_a_a83dd0ccbffe * 4 - 1;
      if (this.__f_a_bbeebd879e1d) {
         if (this.__f_a_2fb34cae92f6.alphaData == null) {
            this.__f_a_2fb34cae92f6.alphaData = new byte[this.__f_a_2fb34cae92f6.width * this.__f_a_2fb34cae92f6.height];
         }

         for(int var3 = this.__f_a_a83dd0ccbffe - 1; var3 >= 0; --var3) {
            this.__f_a_2fb34cae92f6.alphaData[var3] = (byte)(var1[var3] >> 24 & 0xFF);
            this.__f_a_2fb34cae92f6.data[var2--] = (byte)(var1[var3] >> 24 & 0xFF);
            this.__f_a_2fb34cae92f6.data[var2--] = (byte)(var1[var3] >> 16 & 0xFF);
            this.__f_a_2fb34cae92f6.data[var2--] = (byte)(var1[var3] >> 8 & 0xFF);
            this.__f_a_2fb34cae92f6.data[var2--] = (byte)(var1[var3] & 0xFF);
         }
      } else {
         for(int var10 = this.__f_a_a83dd0ccbffe - 1; var10 >= 0; --var10) {
            this.__f_a_2fb34cae92f6.data[var2--] = (byte)(var1[var10] >> 24 & 0xFF);
            this.__f_a_2fb34cae92f6.data[var2--] = (byte)(var1[var10] >> 16 & 0xFF);
            this.__f_a_2fb34cae92f6.data[var2--] = (byte)(var1[var10] >> 8 & 0xFF);
            this.__f_a_2fb34cae92f6.data[var2--] = (byte)(var1[var10] & 0xFF);
         }
      }

      if (this.__f_b_bbeebd879e1d) {
         this.__f_b_bbeebd879e1d = false;
         if (this.__f_a_4fa13d5e3f62 != null && !this.__f_a_4fa13d5e3f62.isDisposed()) {
            this.__f_a_4fa13d5e3f62.dispose();
         }

         if (this.__f_a_d419489b1cdf != null) {
            this.__f_a_d419489b1cdf.finalize();
            this.__f_a_d419489b1cdf = null;
         }
      }
   }

   public final int getRGB(int var1, int var2) {
      if (this.__f_b_bbeebd879e1d) {
         try {
            return this.__m_a_0f7a48eca20d(this.__f_a_4fa13d5e3f62.getImageData().getPixel(var1, var2));
         } catch (Exception var4) {
            return this.__m_a_0f7a48eca20d(this.__f_a_2fb34cae92f6.getPixel(var1, var2));
         }
      } else {
         return this.__m_a_0f7a48eca20d(this.__f_a_2fb34cae92f6.getPixel(var1, var2));
      }
   }

   private int __m_a_0f7a48eca20d(int var1) {
      RGB var2 = this.__f_a_2fb34cae92f6.palette.getRGB(var1);
      return -16777216 + ((var2.red & 0xFF) << 16) + ((var2.green & 0xFF) << 8) + (var2.blue & 0xFF);
   }

   public final void saveToFile(String var1) {
      if (this.__f_b_bbeebd879e1d) {
         try {
            this.__f_a_2fb34cae92f6 = this.__f_a_4fa13d5e3f62.getImageData();
         } catch (Exception var4) {
         }
      }

      try {
         ImageIO.write(Recovered_cbe217e01436.__m_a_d0b21ffebcdd(this.__f_a_2fb34cae92f6), "png", new File(var1));
      } catch (Exception var3) {
      }
   }

   public final void copyToClipBoard() {
      if (this.__f_b_bbeebd879e1d) {
         this.__f_a_2fb34cae92f6 = this.__f_a_4fa13d5e3f62.getImageData();
      }

      Recovered_cbe217e01436.__m_a_7c8d80fc6377(Recovered_cbe217e01436.__m_a_d0b21ffebcdd(this.__f_a_2fb34cae92f6));
   }

   public final void cloneImage(IImage var1) {
      ((Recovered_bf4e13180538)var1).setData(this.getData());
   }
}
