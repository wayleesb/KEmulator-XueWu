package emulator.graphics2D.awt;

import emulator.graphics2D.IGraphics2D;
import emulator.graphics2D.IImage;
import emulator.graphics2D.Recovered_cbe217e01436;
import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.io.ByteArrayInputStream;
import java.io.File;
import javax.imageio.ImageIO;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.ImageData;
import org.eclipse.swt.graphics.Recovered_46c488d7f585;

public final class Recovered_fc2c0d43b9dc implements IImage {
   private BufferedImage __f_a_238d330cfaae;
   private Recovered_0e674645c0a5 __f_a_769ce04f8711;

   public Recovered_fc2c0d43b9dc(byte[] var1) {
      ImageData var2 = new ImageData(new ByteArrayInputStream(var1));
      this.__f_a_238d330cfaae = Recovered_cbe217e01436.__m_b_d0b21ffebcdd(var2);
   }

   public Recovered_fc2c0d43b9dc(int var1, int var2, boolean var3, int var4) {
      this.__f_a_238d330cfaae = new BufferedImage(var1, var2, var3 ? 2 : 1);
      Graphics2D var5;
      (var5 = this.__f_a_238d330cfaae.createGraphics()).setColor(new Color(var4, var3));
      var5.fillRect(0, 0, var1, var2);
   }

   public final BufferedImage __m_a_a37822cae0a1() {
      return this.__f_a_238d330cfaae;
   }

   public final void __m_a_21288405a3eb(Recovered_46c488d7f585 var1, int var2, int var3) {
      this.__m_a_b26d92951386(var1, 0, 0, this.getWidth(), this.getHeight(), var2, var3, this.getWidth(), this.getHeight());
   }

   public final void __m_a_b26d92951386(Recovered_46c488d7f585 var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      Image var10 = new Image(null, Recovered_cbe217e01436.__m_a_b0efa64bb4e8(this.__f_a_238d330cfaae));
      var1.drawImage(var10, var2, var3, var4, var5, var6, var7, var8, var9);
      var10.dispose();
   }

   public final IGraphics2D createGraphics() {
      this.__f_a_769ce04f8711 = new Recovered_0e674645c0a5(this.__f_a_238d330cfaae);
      return this.__f_a_769ce04f8711;
   }

   public final IGraphics2D getGraphics() {
      return this.__f_a_769ce04f8711;
   }

   public final int getWidth() {
      return this.__f_a_238d330cfaae.getWidth();
   }

   public final int getHeight() {
      return this.__f_a_238d330cfaae.getHeight();
   }

   public final int[] getData() {
      int[] var2 = ((DataBufferInt)this.__f_a_238d330cfaae.getRaster().getDataBuffer()).getData();
      if (!this.__f_a_238d330cfaae.getColorModel().hasAlpha()) {
         for(int var3 = var2.length - 1; var3 >= 0; --var3) {
            var2[var3] |= -16777216;
         }
      }

      return var2;
   }

   public final void setData(int[] var1) {
   }

   public final void setAlpha(int var1, int var2, int var3, int var4, int var5) {
      if (var5 == 0) {
         Graphics2D var6;
         (var6 = this.__f_a_238d330cfaae.createGraphics()).setComposite(AlphaComposite.getInstance(1, 0.0F));
         var6.fillRect(var1, var2, var3, var4);
      } else {
         int[] var7 = ((DataBufferInt)this.__f_a_238d330cfaae.getRaster().getDataBuffer()).getData();
         int[] var8 = new int[var3];

         for(int var9 = 0; var9 < var3; ++var9) {
            var8[var9] = var5 << 24;
         }

         for(int var10 = var2; var10 < var2 + var4; ++var10) {
            System.arraycopy(var8, 0, var7, var1 + var10 * this.getWidth(), var8.length);
         }
      }
   }

   public final int getRGB(int var1, int var2) {
      return this.__f_a_238d330cfaae.getRGB(var1, var2);
   }

   public final void saveToFile(String var1) {
      try {
         ImageIO.write(this.__f_a_238d330cfaae, "png", new File(var1));
      } catch (Exception var3) {
      }
   }

   public final void copyToClipBoard() {
      Recovered_cbe217e01436.__m_a_7c8d80fc6377(this.__f_a_238d330cfaae);
   }

   public final void cloneImage(IImage var1) {
      int[] var2 = ((DataBufferInt)this.__f_a_238d330cfaae.getRaster().getDataBuffer()).getData();
      int[] var3 = ((DataBufferInt)((Recovered_fc2c0d43b9dc)var1).__m_a_a37822cae0a1().getRaster().getDataBuffer()).getData();
      System.arraycopy(var2, 0, var3, 0, var2.length);
   }
}
