package emulator.debug;

import emulator.Emulator;
import emulator.graphics2D.IImage;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Image2D;

public final class Recovered_8760c541b2b3 extends Image {
   public Recovered_8760c541b2b3(IImage var1) {
      super(var1);
   }

   public static IImage __m_a_5e9af4fcfdd2(Image2D var0) {
      if (var0.getFormat() != 99 && var0.getFormat() != 100) {
         return null;
      } else {
         IImage var1 = Emulator.getEmulator().newImage(var0.getWidth(), var0.getHeight(), var0.getFormat() == 100);
         int[] var2 = var1.getData();
         int var3 = var2.length;
         byte[] var4 = var0.getImageData();

         try {
            if (var0.getFormat() == 100) {
               for(int var5 = var3 - 1; var5 >= 0; --var5) {
                  var2[var5] = ((var4[var5 * 4] & 255) << 16)
                     + ((var4[var5 * 4 + 1] & 255) << 8)
                     + (var4[var5 * 4 + 2] & 255)
                     + ((var4[var5 * 4 + 3] & 255) << 24);
               }
            } else {
               for(int var7 = var3 - 1; var7 >= 0; --var7) {
                  var2[var7] = ((var4[var7 * 3] & 255) << 16) + ((var4[var7 * 3 + 1] & 255) << 8) + (var4[var7 * 3 + 2] & 255) + -16777216;
               }
            }
         } catch (Exception var6) {
         }

         var1.setData(var2);
         return var1;
      }
   }
}
