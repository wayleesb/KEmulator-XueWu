package emulator.graphics2D;

import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.awt.image.DirectColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.WritableRaster;
import org.eclipse.swt.graphics.ImageData;
import org.eclipse.swt.graphics.PaletteData;
import org.eclipse.swt.graphics.RGB;

public final class Recovered_cbe217e01436 {
   private static final PaletteData __f_a_4e5192441ef9 = new PaletteData(65280, 16711680, -16777216);
   private static BufferedImage __f_a_238d330cfaae;
   private static int[] __f_a_28f5b604679c;

   public static BufferedImage __m_a_d0b21ffebcdd(ImageData var0) {
      Object var1 = null;
      PaletteData var2 = var0.palette;
      if (var0.palette.isDirect) {
         DirectColorModel var14 = new DirectColorModel(var0.depth, var2.redMask, var2.greenMask, var2.blueMask);
         BufferedImage var15;
         WritableRaster var16 = (var15 = new BufferedImage(var14, var14.createCompatibleWritableRaster(var0.width, var0.height), false, null)).getRaster();
         int[] var17 = new int[3];

         for(int var18 = 0; var18 < var0.height; ++var18) {
            for(int var20 = 0; var20 < var0.width; ++var20) {
               int var22 = var0.getPixel(var20, var18);
               RGB var23 = var2.getRGB(var22);
               var17[0] = var23.red;
               var17[1] = var23.green;
               var17[2] = var23.blue;
               var16.setPixels(var20, var18, 1, 1, var17);
            }
         }

         return var15;
      } else {
         RGB[] var3;
         byte[] var4 = new byte[(var3 = var2.getRGBs()).length];
         byte[] var5 = new byte[var3.length];
         byte[] var6 = new byte[var3.length];

         for(int var7 = 0; var7 < var3.length; ++var7) {
            RGB var8 = var3[var7];
            var4[var7] = (byte)var8.red;
            var5[var7] = (byte)var8.green;
            var6[var7] = (byte)var8.blue;
         }

         IndexColorModel var13 = var0.transparentPixel != -1
            ? new IndexColorModel(var0.depth, var3.length, var4, var5, var6, var0.transparentPixel)
            : new IndexColorModel(var0.depth, var3.length, var4, var5, var6);
         BufferedImage var19;
         WritableRaster var21 = (var19 = new BufferedImage(var13, var13.createCompatibleWritableRaster(var0.width, var0.height), false, null)).getRaster();
         int[] var9 = new int[1];

         for(int var10 = 0; var10 < var0.height; ++var10) {
            for(int var11 = 0; var11 < var0.width; ++var11) {
               int var12 = var0.getPixel(var11, var10);
               var9[0] = var12;
               var21.setPixel(var11, var10, var9);
            }
         }

         return var19;
      }
   }

   private static ImageData __m_b_b0efa64bb4e8(BufferedImage var0) {
      if (var0.getColorModel() instanceof DirectColorModel) {
         DirectColorModel var13 = (DirectColorModel)var0.getColorModel();
         PaletteData var14 = new PaletteData(var13.getRedMask(), var13.getGreenMask(), var13.getBlueMask());
         ImageData var15 = new ImageData(var0.getWidth(), var0.getHeight(), var13.getPixelSize(), var14);
         WritableRaster var16 = var0.getRaster();
         int[] var17 = new int[4];

         for(int var18 = 0; var18 < var15.height; ++var18) {
            for(int var20 = 0; var20 < var15.width; ++var20) {
               var16.getPixel(var20, var18, var17);
               int var21 = var14.getPixel(new RGB(var17[0], var17[1], var17[2]));
               var15.setPixel(var20, var18, var21);
               if (var13.hasAlpha()) {
                  var15.setAlpha(var20, var18, var17[3]);
               }
            }
         }

         return var15;
      } else if (!(var0.getColorModel() instanceof IndexColorModel)) {
         return null;
      } else {
         IndexColorModel var1;
         int var2;
         byte[] var3 = new byte[var2 = (var1 = (IndexColorModel)var0.getColorModel()).getMapSize()];
         byte[] var4 = new byte[var2];
         byte[] var5 = new byte[var2];
         var1.getReds(var3);
         var1.getGreens(var4);
         var1.getBlues(var5);
         RGB[] var6 = new RGB[var2];

         for(int var7 = 0; var7 < var6.length; ++var7) {
            var6[var7] = new RGB(var3[var7] & 255, var4[var7] & 255, var5[var7] & 255);
         }

         PaletteData var19 = new PaletteData(var6);
         ImageData var8;
         (var8 = new ImageData(var0.getWidth(), var0.getHeight(), var1.getPixelSize(), var19)).transparentPixel = var1.getTransparentPixel();
         WritableRaster var9 = var0.getRaster();
         int[] var10 = new int[1];

         for(int var11 = 0; var11 < var8.height; ++var11) {
            for(int var12 = 0; var12 < var8.width; ++var12) {
               var9.getPixel(var12, var11, var10);
               var8.setPixel(var12, var11, var10[0]);
            }
         }

         return var8;
      }
   }

   public static BufferedImage __m_b_d0b21ffebcdd(ImageData var0) {
      BufferedImage var1;
      int[] var2 = ((DataBufferInt)(var1 = new BufferedImage(var0.width, var0.height, 2)).getRaster().getDataBuffer()).getData();
      int var3 = var0.width * var0.height;
      var0.getPixels(0, 0, var3, var2, 0);
      if (var0.alphaData != null) {
         for(int var4 = var3 - 1; var4 >= 0; --var4) {
            RGB var5 = var0.palette.getRGB(var2[var4]);
            var2[var4] = (var0.alphaData[var4] << 24) + ((var5.red & 0xFF) << 16) + ((var5.green & 0xFF) << 8) + (var5.blue & 0xFF);
         }
      } else if (var0.transparentPixel != -1 && !var0.palette.isDirect) {
         RGB[] var9 = var0.palette.colors;

         for(int var12 = var3 - 1; var12 >= 0; --var12) {
            int[] var10000;
            int var10001;
            int var10002;
            if (var2[var12] == var0.transparentPixel) {
               var10000 = var2;
               var10001 = var12;
               var10002 = 0;
            } else {
               RGB var13 = var9[var2[var12] % var9.length];
               var10000 = var2;
               var10001 = var12;
               var10002 = -16777216 + ((var13.red & 0xFF) << 16) + ((var13.green & 0xFF) << 8) + (var13.blue & 0xFF);
            }

            var10000[var10001] = var10002;
         }
      } else if (!var0.palette.isDirect) {
         RGB[] var7 = var0.palette.colors;

         for(int var10 = var3 - 1; var10 >= 0; --var10) {
            RGB var6 = var0.palette.getRGB(var2[var10] % var7.length);
            var2[var10] = -16777216 + ((var6.red & 0xFF) << 16) + ((var6.green & 0xFF) << 8) + (var6.blue & 0xFF);
         }
      } else {
         for(int var8 = var3 - 1; var8 >= 0; --var8) {
            RGB var11 = var0.palette.getRGB(var2[var8]);
            var2[var8] = -16777216 + ((var11.red & 0xFF) << 16) + ((var11.green & 0xFF) << 8) + (var11.blue & 0xFF);
         }
      }

      return var1;
   }

   public static ImageData __m_a_b0efa64bb4e8(BufferedImage var0) {
      if (var0.getType() != 1) {
         return __m_b_b0efa64bb4e8(var0);
      } else {
         ImageData var1 = new ImageData(var0.getWidth(), var0.getHeight(), 32, __f_a_4e5192441ef9);
         int[] var2 = ((DataBufferInt)var0.getRaster().getDataBuffer()).getData();
         int var3 = var1.data.length - 1;

         for(int var4 = var2.length - 1; var4 >= 0; --var4) {
            var1.data[var3--] = (byte)(var2[var4] >> 24 & 0xFF);
            var1.data[var3--] = (byte)(var2[var4] >> 16 & 0xFF);
            var1.data[var3--] = (byte)(var2[var4] >> 8 & 0xFF);
            var1.data[var3--] = (byte)(var2[var4] & 0xFF);
         }

         return var1;
      }
   }

   public static BufferedImage __m_a_2773201929c0(ImageData var0, boolean var1) {
      if (__f_a_238d330cfaae == null || __f_a_238d330cfaae.getWidth() != var0.width || __f_a_238d330cfaae.getHeight() != var0.height) {
         __f_a_238d330cfaae = new BufferedImage(var0.width, var0.height, 1);
         __f_a_28f5b604679c = ((DataBufferInt)__f_a_238d330cfaae.getRaster().getDataBuffer()).getData();
      }

      int var2;
      int var3 = (var2 = var0.width * var0.height) * 4 - 1;

      for(int var4 = var2 - 1; var4 >= 0; --var4) {
         __f_a_28f5b604679c[var4] = ((var0.data[var3--] & 255) << 24)
            + ((var0.data[var3--] & 255) << 16)
            + ((var0.data[var3--] & 255) << 8)
            + (var0.data[var3--] & 255);
      }

      if (var1) {
         int[] var11 = new int[var0.width];
         var3 = 0;
         int var5 = var2 - var11.length;

         for(int var6 = var0.height >> 1; var6 > 0; --var6) {
            System.arraycopy(__f_a_28f5b604679c, var3, var11, 0, var11.length);
            System.arraycopy(__f_a_28f5b604679c, var5 - var3, __f_a_28f5b604679c, var3, var11.length);
            System.arraycopy(var11, 0, __f_a_28f5b604679c, var5 - var3, var11.length);
            var3 += var11.length;
         }
      }

      return __f_a_238d330cfaae;
   }

   public static void __m_a_7c8d80fc6377(BufferedImage var0) {
      Toolkit.getDefaultToolkit().getSystemClipboard().setContents(new Recovered_5befc8521543(var0), null);
   }
}
