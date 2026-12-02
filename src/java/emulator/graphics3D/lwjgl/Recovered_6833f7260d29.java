package emulator.graphics3D.lwjgl;

import emulator.Emulator;
import emulator.Recovered_b68981c32a9a;
import emulator.graphics2D.awt.Recovered_0e674645c0a5;
import emulator.graphics2D.swt.Recovered_387cd450fed9;
import emulator.graphics3D.G3DUtils;
import emulator.graphics3D.IGraphics3D;
import emulator.graphics3D.Recovered_bb82f6304dab;
import emulator.graphics3D.m3g.Recovered_95d12f0a6935;
import emulator.graphics3D.m3g.Recovered_a1688de92317;
import emulator.graphics3D.m3g.Recovered_c7a4b23a7e1a;
import emulator.graphics3D.m3g.Recovered_d6911c1911d3;
import emulator.graphics3D.m3g.Recovered_f553c428da6f;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Hashtable;
import java.util.Vector;
import javax.microedition.lcdui.Graphics;
import javax.microedition.m3g.Appearance;
import javax.microedition.m3g.Background;
import javax.microedition.m3g.CompositingMode;
import javax.microedition.m3g.Fog;
import javax.microedition.m3g.Graphics3D;
import javax.microedition.m3g.Image2D;
import javax.microedition.m3g.IndexBuffer;
import javax.microedition.m3g.Light;
import javax.microedition.m3g.Material;
import javax.microedition.m3g.Mesh;
import javax.microedition.m3g.Node;
import javax.microedition.m3g.PolygonMode;
import javax.microedition.m3g.Sprite3D;
import javax.microedition.m3g.Texture2D;
import javax.microedition.m3g.Transform;
import javax.microedition.m3g.TriangleStripArray;
import javax.microedition.m3g.VertexArray;
import javax.microedition.m3g.VertexBuffer;
import javax.microedition.m3g.World;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.ImageData;
import org.eclipse.swt.graphics.PaletteData;
import org.eclipse.swt.graphics.Recovered_46c488d7f585;
import org.eclipse.swt.internal.opengl.win32.PIXELFORMATDESCRIPTOR;
import org.eclipse.swt.internal.opengl.win32.WGL;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.opengl.Pbuffer;
import org.lwjgl.opengl.PixelFormat;

public final class Recovered_6833f7260d29 implements IGraphics3D {
   private static Recovered_6833f7260d29 __f_a_e2a1a5b3e657;
   private Object __f_a_7fd512f142a6;
   private boolean __f_a_bbeebd879e1d;
   private int __f_a_a83dd0ccbffe;
   private static Hashtable __f_a_95b43b6092b0 = new Hashtable();
   private static int __f_b_a83dd0ccbffe;
   private static int __f_c_a83dd0ccbffe;
   private static Pbuffer __f_a_fef77464eee8;
   private static ByteBuffer __f_a_f6f83258b655;
   private static BufferedImage __f_a_238d330cfaae;
   private static ImageData __f_a_2fb34cae92f6;
   private static final PaletteData __f_a_4e5192441ef9 = new PaletteData(-16777216, 16711680, 65280);
   private static Hashtable __f_b_95b43b6092b0 = new Hashtable();
   private static PixelFormat __f_a_5b407e285858;
   private int __f_d_a83dd0ccbffe;
   private Image __f_a_4fa13d5e3f62;
   private Recovered_46c488d7f585 __f_a_a70b390d455d;
   private float __f_a_f67ab10ad4e4;
   private float __f_b_f67ab10ad4e4;
   private int __f_e_a83dd0ccbffe;
   private int __f_f_a83dd0ccbffe;
   private int __f_g_a83dd0ccbffe;
   private int __f_h_a83dd0ccbffe;

   private Recovered_6833f7260d29() {
      __f_a_e2a1a5b3e657 = this;
      __f_b_95b43b6092b0.put("supportAntialiasing", Boolean.TRUE);
      __f_b_95b43b6092b0.put("supportTrueColor", Boolean.TRUE);
      __f_b_95b43b6092b0.put("supportDithering", Boolean.TRUE);
      __f_b_95b43b6092b0.put("supportMipmapping", Boolean.TRUE);
      __f_b_95b43b6092b0.put("supportPerspectiveCorrection", Boolean.TRUE);
      __f_b_95b43b6092b0.put("supportLocalCameraLighting", Boolean.TRUE);
      __f_b_95b43b6092b0.put("maxLights", new Integer(8));
      __f_b_95b43b6092b0.put("maxViewportWidth", new Integer(2048));
      __f_b_95b43b6092b0.put("maxViewportHeight", new Integer(2048));
      __f_b_95b43b6092b0.put("maxViewportDimension", new Integer(2048));
      __f_b_95b43b6092b0.put("maxTextureDimension", new Integer(1024));
      __f_b_95b43b6092b0.put("maxSpriteCropDimension", new Integer(1024));
      __f_b_95b43b6092b0.put("maxTransformsPerVertex", new Integer(1000));
      __f_b_95b43b6092b0.put("numTextureUnits", new Integer(10));
      __f_b_95b43b6092b0.put("coreID", "@KEmulator LWJ-OpenGL-M3G @liang.wu");
   }

   public static Recovered_6833f7260d29 __m_a_32dfcb721af5() {
      if (__f_a_e2a1a5b3e657 == null) {
         __f_a_e2a1a5b3e657 = new Recovered_6833f7260d29();
      }

      return __f_a_e2a1a5b3e657;
   }

   private static PixelFormat __m_a_13bf40c35877() {
      if (__f_a_5b407e285858 == null) {
         int var0 = 4;
         int var1 = Emulator.getEmulator().getScreenDepth();

         while(true) {
            try {
               __f_a_5b407e285858 = new PixelFormat(var1, 0, 24, 0, var0);
               new Pbuffer(1, 1, __f_a_5b407e285858, null, null).destroy();
               break;
            } catch (Exception var3) {
               if ((var0 >>= 1) == 0) {
                  __f_a_5b407e285858 = new PixelFormat(var1, 0, 24, 0, 0);
                  break;
               }
            }
         }
      }

      return __f_a_5b407e285858;
   }

   public final void bindTarget(Object var1) {
      int var2;
      int var3;
      if (var1 instanceof Graphics) {
         this.__f_a_7fd512f142a6 = var1;
         var2 = ((Graphics)this.__f_a_7fd512f142a6).getImage().getWidth();
         var3 = ((Graphics)this.__f_a_7fd512f142a6).getImage().getHeight();
      } else {
         if (!(var1 instanceof Image2D)) {
            throw new IllegalArgumentException();
         }

         this.__f_a_7fd512f142a6 = var1;
         var2 = ((Image2D)this.__f_a_7fd512f142a6).getWidth();
         var3 = ((Image2D)this.__f_a_7fd512f142a6).getHeight();
      }

      try {
         try {
            String var4 = var2 + "x" + var3;
            __f_a_fef77464eee8 = (Pbuffer)__f_a_95b43b6092b0.get(var4);
            if (__f_a_fef77464eee8 == null) {
               __f_a_fef77464eee8 = new Pbuffer(var2, var3, __m_a_13bf40c35877(), null, null);
               __f_a_95b43b6092b0.put(var4, __f_a_fef77464eee8);
            }

            __f_a_fef77464eee8.makeCurrent();
         } catch (Exception var5) {
            this.__m_a_df16004b03da(var2, var3);
         }

         if (__f_b_a83dd0ccbffe != var2 || __f_c_a83dd0ccbffe != var3) {
            if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1) {
               __f_a_238d330cfaae = new BufferedImage(var2, var3, 4);
            } else {
               __f_a_2fb34cae92f6 = new ImageData(var2, var3, 32, __f_a_4e5192441ef9);
            }

            __f_a_f6f83258b655 = BufferUtils.createByteBuffer(var2 * var3 * 4);
            __f_b_a83dd0ccbffe = var2;
            __f_c_a83dd0ccbffe = var3;
         }

         GL11.glEnable(3089);
         GL11.glEnable(2977);
         GL11.glPixelStorei(3317, 1);
      } catch (Exception var6) {
         this.__f_a_7fd512f142a6 = null;
         throw new IllegalArgumentException();
      }
   }

   public final void releaseTarget() {
      GL11.glFinish();
      this.__m_a_da8c82d5d403();
      this.__f_a_7fd512f142a6 = null;
      if (__f_a_fef77464eee8 != null) {
         __f_a_fef77464eee8.release();
      } else {
         this.__m_b_da8c82d5d403();
      }
   }

   private static boolean __m_a_aae029aa0a82() {
      return __f_a_fef77464eee8 == null;
   }

   private void __m_a_df16004b03da(int var1, int var2) {
      if (this.__f_a_4fa13d5e3f62 == null || this.__f_a_4fa13d5e3f62.getBounds().width != var1 || this.__f_a_4fa13d5e3f62.getBounds().height != var2) {
         if (this.__f_a_4fa13d5e3f62 != null) {
            this.__f_a_4fa13d5e3f62.dispose();
            this.__f_a_a70b390d455d.dispose();
            WGL.wglDeleteContext(this.__f_d_a83dd0ccbffe);
         }

         ImageData var3 = new ImageData(var1, var2, 32, __f_a_4e5192441ef9);
         this.__f_a_4fa13d5e3f62 = new Image(null, var3);
         this.__f_a_a70b390d455d = new Recovered_46c488d7f585(this.__f_a_4fa13d5e3f62);
         PIXELFORMATDESCRIPTOR var4;
         (var4 = new PIXELFORMATDESCRIPTOR()).nSize = 40;
         var4.nVersion = 1;
         var4.dwFlags = 57;
         var4.iPixelType = 0;
         var4.cColorBits = (byte)Emulator.getEmulator().getScreenDepth();
         var4.iLayerType = 0;
         int var5;
         if ((var5 = WGL.ChoosePixelFormat(this.__f_a_a70b390d455d.handle, var4)) == 0 || !WGL.SetPixelFormat(this.__f_a_a70b390d455d.handle, var5, var4)) {
            this.__f_a_a70b390d455d.dispose();
            this.__f_a_4fa13d5e3f62.dispose();
            throw new IllegalArgumentException();
         }

         this.__f_d_a83dd0ccbffe = WGL.wglCreateContext(this.__f_a_a70b390d455d.handle);
         if (this.__f_d_a83dd0ccbffe == 0) {
            this.__f_a_a70b390d455d.dispose();
            this.__f_a_4fa13d5e3f62.dispose();
            throw new IllegalArgumentException();
         }
      }

      if (WGL.wglGetCurrentContext() != this.__f_a_4fa13d5e3f62.handle) {
         while(WGL.wglGetCurrentContext() > 0) {
         }

         WGL.wglMakeCurrent(this.__f_a_a70b390d455d.handle, this.__f_d_a83dd0ccbffe);

         try {
            GLContext.useContext(this.__f_a_4fa13d5e3f62);
         } catch (Exception var6) {
            throw new IllegalArgumentException();
         }
      }
   }

   private void __m_b_da8c82d5d403() {
      WGL.wglMakeCurrent(this.__f_a_a70b390d455d.handle, -1);

      try {
         GLContext.useContext(null);
      } catch (Exception var2) {
      }
   }

   public final void __m_a_da8c82d5d403() {
      if (this.__f_a_7fd512f142a6 != null) {
         if (this.__f_a_7fd512f142a6 instanceof Image2D) {
            Image2D var9 = (Image2D)this.__f_a_7fd512f142a6;
            ((Buffer)__f_a_f6f83258b655).rewind();
            GL11.glReadPixels(0, 0, __f_b_a83dd0ccbffe, __f_c_a83dd0ccbffe, 6408, 5121, __f_a_f6f83258b655);
            byte[] var11 = new byte[__f_b_a83dd0ccbffe * __f_c_a83dd0ccbffe * 4];
            int var14 = __f_b_a83dd0ccbffe << 2;
            int var15 = var11.length - var14;

            for(int var16 = __f_c_a83dd0ccbffe; var16 > 0; --var16) {
               __f_a_f6f83258b655.get(var11, var15, var14);
               var15 -= var14;
            }

            if (var9.getFormat() == 100) {
               var9.set(0, 0, var9.getWidth(), var9.getHeight(), var11);
            } else {
               byte[] var17 = new byte[var9.getWidth() * var9.getHeight() * 3];
               int var6 = var11.length - 1;

               for(int var7 = var17.length - 1; var7 >= 0; var17[var7--] = var11[var6--]) {
                  --var6;
                  var17[var7--] = var11[var6--];
                  var17[var7--] = var11[var6--];
               }

               var9.set(0, 0, var9.getWidth(), var9.getHeight(), var17);
            }
         } else if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 0) {
            ((Buffer)__f_a_f6f83258b655).rewind();
            GL11.glReadPixels(0, 0, __f_b_a83dd0ccbffe, __f_c_a83dd0ccbffe, 6408, 5121, __f_a_f6f83258b655);
            int var8 = __f_a_2fb34cae92f6.width << 2;
            int var10 = __f_a_2fb34cae92f6.data.length - var8;

            for(int var12 = __f_a_2fb34cae92f6.height; var12 > 0; --var12) {
               __f_a_f6f83258b655.get(__f_a_2fb34cae92f6.data, var10, var8);
               var10 -= var8;
            }

            Image var13 = new Image(null, __f_a_2fb34cae92f6);
            ((Recovered_387cd450fed9)((Graphics)this.__f_a_7fd512f142a6).getImpl()).__m_a_94c932e06526().drawImage(var13, 0, 0);
            var13.dispose();
         } else {
            ((Buffer)__f_a_f6f83258b655).rewind();
            GL11.glReadPixels(0, 0, __f_b_a83dd0ccbffe, __f_c_a83dd0ccbffe, 6408, 5121, __f_a_f6f83258b655);
            int[] var1 = ((DataBufferInt)__f_a_238d330cfaae.getRaster().getDataBuffer()).getData();
            IntBuffer var2 = __f_a_f6f83258b655.asIntBuffer();
            int var3 = __f_b_a83dd0ccbffe;
            int var4 = var1.length - var3;

            for(int var5 = __f_c_a83dd0ccbffe; var5 > 0; --var5) {
               var2.get(var1, var4, var3);
               var4 -= var3;
            }

            ((Recovered_0e674645c0a5)((Graphics)this.__f_a_7fd512f142a6).getImpl()).__m_a_c0d97488bf43().drawImage(__f_a_238d330cfaae, 0, 0, null);
         }
      }
   }

   public final void enableDepthBuffer(boolean var1) {
      this.__f_a_bbeebd879e1d = var1;
   }

   public final boolean isDepthBufferEnabled() {
      return this.__f_a_bbeebd879e1d;
   }

   public final void setHints(int var1) {
      this.__f_a_a83dd0ccbffe = var1;
      if (this.__f_a_7fd512f142a6 != null) {
         this.__m_c_da8c82d5d403();
      }
   }

   private void __m_c_da8c82d5d403() {
      if ((this.__f_a_a83dd0ccbffe & 2) != 0) {
         GL11.glEnable(2832);
         GL11.glEnable(2848);
         GL11.glEnable(2881);
      } else {
         GL11.glDisable(2832);
         GL11.glDisable(2848);
         GL11.glDisable(2881);
      }

      if ((this.__f_a_a83dd0ccbffe & 4) != 0) {
         GL11.glEnable(3024);
      } else {
         GL11.glDisable(3024);
      }
   }

   public final int getHints() {
      return this.__f_a_a83dd0ccbffe;
   }

   public final Hashtable getProperties() {
      return __f_b_95b43b6092b0;
   }

   public final void setDepthRange(float var1, float var2) {
      this.__f_a_f67ab10ad4e4 = var1;
      this.__f_b_f67ab10ad4e4 = var2;
   }

   private void __m_d_da8c82d5d403() {
      GL11.glDepthRange((double)this.__f_a_f67ab10ad4e4, (double)this.__f_b_f67ab10ad4e4);
   }

   public final void setViewport(int var1, int var2, int var3, int var4) {
      this.__f_e_a83dd0ccbffe = var1;
      this.__f_f_a83dd0ccbffe = var2;
      this.__f_g_a83dd0ccbffe = var3;
      this.__f_h_a83dd0ccbffe = var4;
   }

   private void __m_e_da8c82d5d403() {
      GL11.glViewport(
         this.__f_e_a83dd0ccbffe, __f_c_a83dd0ccbffe - this.__f_f_a83dd0ccbffe - this.__f_h_a83dd0ccbffe, this.__f_g_a83dd0ccbffe, this.__f_h_a83dd0ccbffe
      );
      GL11.glScissor(
         this.__f_e_a83dd0ccbffe, __f_c_a83dd0ccbffe - this.__f_f_a83dd0ccbffe - this.__f_h_a83dd0ccbffe, this.__f_g_a83dd0ccbffe, this.__f_h_a83dd0ccbffe
      );
   }

   public final void clearBackgound(Object var1) {
      Background var2 = (Background)var1;
      this.__m_e_da8c82d5d403();
      this.__m_d_da8c82d5d403();
      GL11.glClearDepth(1.0);
      GL11.glDepthMask(true);
      GL11.glColorMask(true, true, true, true);
      int var10000 = var2 != null && !Recovered_b68981c32a9a.__f_j_bbeebd879e1d ? var2.getColor() : 0;
      int var3 = var10000;
      GL11.glClearColor(
         G3DUtils.__m_a_a9501a711d65(var10000, 16),
         G3DUtils.__m_a_a9501a711d65(var3, 8),
         G3DUtils.__m_a_a9501a711d65(var3, 0),
         G3DUtils.__m_a_a9501a711d65(var3, 24)
      );
      if (var2 != null && !Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
         GL11.glClear((var2.isColorClearEnabled() ? 16384 : 0) | (this.__f_a_bbeebd879e1d && var2.isDepthClearEnabled() ? 256 : 0));
         this.__m_a_e990ca5718c9(var2);
      } else {
         GL11.glClear(16384 | (this.__f_a_bbeebd879e1d ? 256 : 0));
      }
   }

   private void __m_a_e990ca5718c9(Background var1) {
      if (var1 != null && var1.getImage() != null && var1.getCropWidth() > 0 && var1.getCropHeight() > 0) {
         GL11.glDisable(2896);
         GL11.glDisable(2912);
         int var2 = var1.getImage().getFormat() == 99 ? 6407 : 6408;
         int var3 = var1.getImage().getWidth();
         int var4 = var1.getImage().getHeight();
         GL11.glMatrixMode(5889);
         GL11.glPushMatrix();
         GL11.glLoadIdentity();
         GL11.glMatrixMode(5888);
         GL11.glPushMatrix();
         GL11.glLoadIdentity();
         float var5 = (float)this.__f_g_a83dd0ccbffe;
         float var6 = (float)this.__f_h_a83dd0ccbffe;
         float var7 = var5 / (float)var1.getCropWidth();
         float var8 = var6 / (float)var1.getCropHeight();
         float var9 = var7 * (float)var3;
         float var10 = var8 * (float)var4;
         float var11 = -var5 * (float)var1.getCropX() / (float)var1.getCropWidth() - var5 / 2.0F;
         float var12 = var6 * (float)var1.getCropY() / (float)var1.getCropHeight() + var6 / 2.0F;
         int var13 = 1;
         int var14 = 1;
         if (var1.getImageModeX() == 33) {
            if ((var11 = var11 % var9) > 0.0F) {
               var11 -= var9;
            }

            var13 = (int)(2.5F + var5 / var9);
            var11 -= (float)(var13 / 2) * var9;
         }

         if (var1.getImageModeY() == 33) {
            var12 %= var10;
            var14 = (int)(2.5F + var6 / var10);
            var12 += (float)(var14 / 2) * var10;
         }

         GL11.glPixelStorei(3314, var3);
         GL11.glPixelStorei(3315, 0);
         GL11.glPixelStorei(3316, 0);
         GL11.glDepthFunc(519);
         GL11.glDepthMask(false);
         GL11.glPixelZoom(var7, -var8);
         ByteBuffer var15 = Recovered_1b194ec778f9.__m_a_2067a6602ded(var1.getImage().getImageData());

         for(int var16 = 0; var16 < var14; ++var16) {
            for(int var17 = 0; var17 < var13; ++var17) {
               GL11.glRasterPos4f(0.0F, 0.0F, 0.0F, 1.0F);
               GL11.glBitmap(0, 0, 0.0F, 0.0F, var11 + (float)var17 * var9, var12 - (float)var16 * var10, var15);
               GL11.glDrawPixels(var3, var4, var2, 5121, var15);
            }
         }

         GL11.glPixelStorei(3314, 0);
         GL11.glPopMatrix();
         GL11.glMatrixMode(5889);
         GL11.glPopMatrix();
      }
   }

   private static void __m_f_da8c82d5d403() {
      if (Recovered_d6911c1911d3.__f_a_23ebd5e86ddb != null) {
         Transform var0 = new Transform();
         Recovered_d6911c1911d3.__f_a_23ebd5e86ddb.getProjection(var0);
         var0.transpose();
         GL11.glMatrixMode(5889);
         GL11.glLoadMatrix(Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var0.getImpl().__f_a_06b4556eb205));
         var0.set(Recovered_d6911c1911d3.__f_a_761b728e6cdc);
         var0.transpose();
         GL11.glMatrixMode(5888);
         GL11.glLoadMatrix(Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var0.getImpl().__f_a_06b4556eb205));
      }
   }

   private static void __m_a_81ff0461bacd(Vector var0, Vector var1, int var2) {
      Transform var4 = new Transform();
      int var5 = var0.size();
      int var6 = ((Integer)__f_b_95b43b6092b0.get("maxLights")).intValue();
      if (var5 > var6) {
         var5 = var6;
      }

      for(int var7 = 0; var7 < var6; ++var7) {
         GL11.glDisable(16384 + var7);
      }

      for(int var16 = 0; var16 < var5; ++var16) {
         Light var3;
         if ((var3 = (Light)var0.get(var16)) != null && (var3.getScope() & var2) != 0 && Recovered_f553c428da6f.__m_a_7e346e95f2e5().__m_a_b9bce9c906a7(var3)) {
            Transform var8;
            if ((var8 = (Transform)var1.get(var16)) != null) {
               var4.set(var8);
            } else {
               var4.setIdentity();
            }

            var4.transpose();
            GL11.glPushMatrix();
            GL11.glMatrixMode(5888);
            GL11.glMultMatrix(Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var4.getImpl().__f_a_06b4556eb205));
            float[] var9;
            (var9 = new float[4])[3] = 1.0F;
            GL11.glLight(16384 + var16, 4608, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var9));
            GL11.glLight(16384 + var16, 4609, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var9));
            GL11.glLight(16384 + var16, 4610, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var9));
            GL11.glLightf(16384 + var16, 4615, 1.0F);
            GL11.glLightf(16384 + var16, 4616, 0.0F);
            GL11.glLightf(16384 + var16, 4617, 0.0F);
            GL11.glLightf(16384 + var16, 4614, 180.0F);
            GL11.glLightf(16384 + var16, 4613, 0.0F);
            int var10000;
            short var10001;
            float[] var10002;
            if (var3.getMode() != 129) {
               var10000 = 16384 + var16;
               var10001 = 4611;
               var10002 = Recovered_c7a4b23a7e1a.__f_a_06b4556eb205;
            } else {
               var10000 = 16384 + var16;
               var10001 = 4611;
               var10002 = Recovered_c7a4b23a7e1a.__f_b_06b4556eb205;
            }

            label40: {
               GL11.glLight(var10000, var10001, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var10002));
               GL11.glLight(16384 + var16, 4612, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(Recovered_c7a4b23a7e1a.__f_c_06b4556eb205));
               float var10 = var3.getIntensity();
               G3DUtils.__m_a_2f91e6bebb93(var9, var3.getColor());
               var9[3] = 1.0F;
               var9[0] *= var10;
               var9[1] *= var10;
               var9[2] *= var10;
               float var11 = var3.getConstantAttenuation();
               float var12 = var3.getLinearAttenuation();
               float var13 = var3.getQuadraticAttenuation();
               float var19;
               switch(var3.getMode()) {
                  case 128:
                     GL11.glLight(16384 + var16, 4608, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var9));
                     break label40;
                  case 129:
                     GL11.glLight(16384 + var16, 4609, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var9));
                     GL11.glLight(16384 + var16, 4610, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var9));
                     break label40;
                  case 130:
                     GL11.glLight(16384 + var16, 4609, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var9));
                     GL11.glLight(16384 + var16, 4610, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var9));
                     GL11.glLightf(16384 + var16, 4615, var11);
                     GL11.glLightf(16384 + var16, 4616, var12);
                     var10000 = 16384 + var16;
                     var10001 = 4617;
                     var19 = var13;
                     break;
                  case 131:
                     GL11.glLight(16384 + var16, 4609, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var9));
                     GL11.glLight(16384 + var16, 4610, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var9));
                     GL11.glLightf(16384 + var16, 4615, var11);
                     GL11.glLightf(16384 + var16, 4616, var12);
                     GL11.glLightf(16384 + var16, 4617, var13);
                     float var14 = var3.getSpotAngle();
                     float var15 = var3.getSpotExponent();
                     GL11.glLightf(16384 + var16, 4614, var14);
                     var10000 = 16384 + var16;
                     var10001 = 4613;
                     var19 = var15;
                     break;
                  default:
                     break label40;
               }

               GL11.glLightf(var10000, var10001, var19);
            }

            GL11.glEnable(16384 + var16);
            GL11.glPopMatrix();
         }
      }
   }

   public final void render(VertexBuffer var1, IndexBuffer var2, Appearance var3, Transform var4, int var5) {
      this.__m_a_b75fa01feabe(var1, var2, var3, var4, var5, 1.0F);
   }

   private void __m_a_b75fa01feabe(VertexBuffer var1, IndexBuffer var2, Appearance var3, Transform var4, int var5, float var6) {
      if ((Recovered_d6911c1911d3.__f_a_23ebd5e86ddb.getScope() & var5) != 0) {
         this.__m_e_da8c82d5d403();
         this.__m_d_da8c82d5d403();
         __m_f_da8c82d5d403();
         __m_a_81ff0461bacd(Recovered_c7a4b23a7e1a.__f_a_9710203407b8, Recovered_c7a4b23a7e1a.__f_b_9710203407b8, var5);
         if (var4 != null) {
            Transform var7;
            (var7 = new Transform()).set(var4);
            var7.transpose();
            GL11.glMultMatrix(Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var7.getImpl().__f_a_06b4556eb205));
         }

         this.__m_a_811218ae2cc0(var3, var6, false);
         this.__m_a_58da8eabf13f(var1, var2, var3, var6);
      }
   }

   private void __m_a_811218ae2cc0(Appearance var1, float var2, boolean var3) {
      if (!var3) {
         __m_a_db42344df2c3(var1.getPolygonMode());
      }

      this.__m_a_60ea1445ea58(var1.getCompositingMode());
      if (!var3) {
         __m_a_3d34d7df34f6(var1.getMaterial(), var2);
      }

      __m_a_0dfe0861eaa7(var1.getFog());
   }

   private static void __m_a_db42344df2c3(PolygonMode var0) {
      if (var0 == null) {
         var0 = new PolygonMode();
      }

      GL11.glPolygonMode(1032, Recovered_b68981c32a9a.__f_j_bbeebd879e1d ? 6913 : 6914);
      int var1;
      if ((var1 = var0.getCulling()) == 162) {
         GL11.glDisable(2884);
      } else {
         GL11.glEnable(2884);
         GL11.glCullFace(var1 == 161 ? 1028 : 1029);
      }

      GL11.glShadeModel(var0.getShading() == 164 ? 7424 : 7425);
      GL11.glFrontFace(var0.getWinding() == 169 ? 2304 : 2305);
      GL11.glLightModelf(2898, var0.isTwoSidedLightingEnabled() ? 1.0F : 0.0F);
      GL11.glLightModelf(2897, var0.isLocalCameraLightingEnabled() ? 1.0F : 0.0F);
      GL11.glHint(3152, var0.isPerspectiveCorrectionEnabled() ? 4354 : 4353);
   }

   private void __m_a_60ea1445ea58(CompositingMode var1) {
      if (var1 == null) {
         var1 = new CompositingMode();
      }

      if (this.__f_a_bbeebd879e1d) {
         GL11.glEnable(2929);
      } else {
         GL11.glDisable(2929);
      }

      GL11.glDepthMask(var1.isDepthWriteEnabled());
      GL11.glDepthFunc(var1.isDepthTestEnabled() ? 515 : 519);
      GL11.glColorMask(var1.isColorWriteEnabled(), var1.isColorWriteEnabled(), var1.isColorWriteEnabled(), var1.isAlphaWriteEnabled());
      GL11.glAlphaFunc(518, var1.getAlphaThreshold());
      if (var1.getAlphaThreshold() == 0.0F) {
         GL11.glDisable(3008);
      } else {
         GL11.glEnable(3008);
      }

      label50: {
         short var10000;
         short var10001;
         label49: {
            GL11.glEnable(3042);
            switch(var1.getBlending()) {
               case 64:
                  var10000 = 770;
                  var10001 = 771;
                  break label49;
               case 65:
                  var10000 = 770;
                  var10001 = 1;
                  break label49;
               case 66:
                  var10000 = 774;
                  break;
               case 67:
                  var10000 = 774;
                  var10001 = 768;
                  break label49;
               case 68:
                  var10000 = 1;
                  break;
               default:
                  break label50;
            }

            var10001 = 0;
         }

         GL11.glBlendFunc(var10000, var10001);
      }

      GL11.glPolygonOffset(var1.getDepthOffsetFactor(), var1.getDepthOffsetUnits());
      if (var1.getDepthOffsetFactor() == 0.0F && var1.getDepthOffsetUnits() == 0.0F) {
         GL11.glDisable(Recovered_b68981c32a9a.__f_j_bbeebd879e1d ? 10754 : '耷');
      } else {
         GL11.glEnable(Recovered_b68981c32a9a.__f_j_bbeebd879e1d ? 10754 : '耷');
      }
   }

   private static void __m_a_3d34d7df34f6(Material var0, float var1) {
      short var10000;
      if (var0 != null) {
         GL11.glEnable(2896);
         float[] var2;
         G3DUtils.__m_a_2f91e6bebb93(var2 = new float[4], var0.getColor(1024));
         GL11.glMaterial(1032, 4608, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var2));
         G3DUtils.__m_a_2f91e6bebb93(var2, var0.getColor(2048));
         var2[3] *= var1;
         GL11.glMaterial(1032, 4609, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var2));
         G3DUtils.__m_a_2f91e6bebb93(var2, var0.getColor(4096));
         GL11.glMaterial(1032, 5632, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var2));
         G3DUtils.__m_a_2f91e6bebb93(var2, var0.getColor(8192));
         GL11.glMaterial(1032, 4610, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var2));
         float var3 = var0.getShininess();
         GL11.glMaterialf(1032, 5633, var3);
         if (var0.isVertexColorTrackingEnabled()) {
            GL11.glEnable(2903);
            GL11.glColorMaterial(1032, 5634);
            return;
         }

         var10000 = 2903;
      } else {
         var10000 = 2896;
      }

      GL11.glDisable(var10000);
   }

   private static void __m_a_0dfe0861eaa7(Fog var0) {
      if (var0 != null && !Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
         GL11.glEnable(2912);
         GL11.glFogi(2917, var0.getMode() == 81 ? 9729 : 2048);
         float[] var1;
         G3DUtils.__m_a_2f91e6bebb93(var1 = new float[4], var0.getColor());
         var1[3] = 1.0F;
         GL11.glFog(2918, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var1));
         GL11.glFogf(2915, var0.getNearDistance());
         GL11.glFogf(2916, var0.getFarDistance());
         GL11.glFogf(2914, var0.getDensity());
      } else {
         GL11.glDisable(2912);
      }
   }

   private void __m_a_58da8eabf13f(VertexBuffer var1, IndexBuffer var2, Appearance var3, float var4) {
      VertexArray var5;
      if ((var5 = var1.getColors()) == null) {
         int var6;
         GL11.glColor4ub(
            (byte)((var6 = var1.getDefaultColor()) >> 16 & 0xFF),
            (byte)(var6 >> 8 & 0xFF),
            (byte)(var6 & 0xFF),
            (byte)((int)((float)(var6 >> 24 & 0xFF) * var4))
         );
         GL11.glDisableClientState(32886);
      } else {
         GL11.glEnableClientState(32886);
         if (var5.getComponentType() == 1) {
            byte[] var26 = new byte[var5.getComponentCount() * var5.getVertexCount()];
            var5.get(0, var5.getVertexCount(), var26);
            GL11.glColorPointer(
               var4 == 1.0F ? var5.getComponentCount() : 4, true, 0, Recovered_1b194ec778f9.__m_a_42dd36534487(var26, var4, var5.getVertexCount())
            );
         } else {
            short[] var27 = new short[var5.getComponentCount() * var5.getVertexCount()];
            var5.get(0, var5.getVertexCount(), var27);
            GL11.glColorPointer(
               var4 == 1.0F ? var5.getComponentCount() : 4, true, 0, Recovered_1b194ec778f9.__m_a_1daf6a333f09(var27, var4, var5.getVertexCount())
            );
         }
      }

      if ((var5 = var1.getNormals()) != null && var3.getMaterial() != null) {
         GL11.glEnableClientState(32885);
         if (var5.getComponentType() == 1) {
            byte[] var28 = new byte[var5.getComponentCount() * var5.getVertexCount()];
            var5.get(0, var5.getVertexCount(), var28);
            GL11.glNormalPointer(0, Recovered_1b194ec778f9.__m_a_2067a6602ded(var28));
         } else {
            short[] var29 = new short[var5.getComponentCount() * var5.getVertexCount()];
            var5.get(0, var5.getVertexCount(), var29);
            GL11.glNormalPointer(0, Recovered_1b194ec778f9.__m_a_1bf96e332a9c(var29));
         }
      } else {
         GL11.glDisableClientState(32885);
      }

      float[] var30 = new float[4];
      var5 = var1.getPositions(var30);
      GL11.glEnableClientState(32884);
      if (var5.getComponentType() == 1) {
         byte[] var7 = new byte[var5.getComponentCount() * var5.getVertexCount()];
         var5.get(0, var5.getVertexCount(), var7);
         GL11.glVertexPointer(var5.getComponentCount(), 0, Recovered_1b194ec778f9.__m_b_3b55497fc9c6(var7));
      } else {
         short[] var31 = new short[var5.getComponentCount() * var5.getVertexCount()];
         var5.get(0, var5.getVertexCount(), var31);
         GL11.glVertexPointer(var5.getComponentCount(), 0, Recovered_1b194ec778f9.__m_b_1bf96e332a9c(var31));
      }

      GL11.glMatrixMode(5888);
      GL11.glTranslatef(var30[1], var30[2], var30[3]);
      GL11.glScalef(var30[0], var30[0], var30[0]);
      TriangleStripArray var32;
      int var8 = (var32 = (TriangleStripArray)var2).getStripCount();
      if (var3 != null && !Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
         int var34 = Graphics3D.NumTextureUnits;
         IntBuffer var11;
         GL11.glGenTextures(var11 = BufferUtils.createIntBuffer(Graphics3D.NumTextureUnits));

         for(int var12 = 0; var12 < var34; ++var12) {
            Texture2D var13 = var3.getTexture(var12);
            var30[3] = 0.0F;
            var5 = var1.getTexCoords(var12, var30);
            if (var13 != null && var5 != null) {
               if (!__m_a_aae029aa0a82()) {
                  GL13.glActiveTexture(33984 + var12);
                  GL13.glClientActiveTexture(33984 + var12);
               }

               label134: {
                  GL11.glEnable(3553);
                  GL11.glBindTexture(3553, var11.get(var12));
                  short var10000;
                  short var10001;
                  short var10002;
                  switch(var13.getBlending()) {
                     case 224:
                        var10000 = 8960;
                        var10001 = 8704;
                        var10002 = 260;
                        break;
                     case 225:
                        var10000 = 8960;
                        var10001 = 8704;
                        var10002 = 3042;
                        break;
                     case 226:
                        var10000 = 8960;
                        var10001 = 8704;
                        var10002 = 8449;
                        break;
                     case 227:
                        var10000 = 8960;
                        var10001 = 8704;
                        var10002 = 8448;
                        break;
                     case 228:
                        var10000 = 8960;
                        var10001 = 8704;
                        var10002 = 7681;
                        break;
                     default:
                        break label134;
                  }

                  GL11.glTexEnvi(var10000, var10001, var10002);
               }

               Image2D var16;
               short var17;
               label129: {
                  float[] var15;
                  G3DUtils.__m_a_2f91e6bebb93(var15 = new float[4], var13.getBlendColor());
                  var15[3] = 1.0F;
                  GL11.glTexEnv(8960, 8705, Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var15));
                  var16 = var13.getImage();
                  var17 = 6407;
                  short var39;
                  switch(var16.getFormat()) {
                     case 96:
                        var39 = 6406;
                        break;
                     case 97:
                        var39 = 6409;
                        break;
                     case 98:
                        var39 = 6410;
                        break;
                     case 99:
                        var39 = 6407;
                        break;
                     case 100:
                        var39 = 6408;
                        break;
                     default:
                        break label129;
                  }

                  var17 = var39;
               }

                int var21;
               int var41;
               label123: {
                  GL11.glTexImage2D(
                     3553, 0, var17, var16.getWidth(), var16.getHeight(), 0, var17, 5121, Recovered_1b194ec778f9.__m_b_2067a6602ded(var16.getImageData())
                  );
                  GL11.glTexParameterf(3553, 10242, var13.getWrappingS() == 240 ? 33071.0F : 10497.0F);
                  GL11.glTexParameterf(3553, 10243, var13.getWrappingT() == 240 ? 33071.0F : 10497.0F);
                  int var18 = var13.getLevelFilter();
                  int var19 = var13.getImageFilter();
                  if (var18 == 208) {
                     if (var19 == 210) {
                        var21 = 9728;
                        var41 = 9728;
                        break label123;
                     }

                     var41 = (short)9729;
                  } else if (var18 == 209) {
                     if (var19 == 210) {
                        var21 = 9985;
                        var41 = 9728;
                        break label123;
                     }

                     var41 = (short)9987;
                  } else {
                     if (var19 == 210) {
                        var21 = 9984;
                        var41 = 9728;
                        break label123;
                     }

                     var41 = (short)9986;
                  }

                  var21 = var41;
                  var41 = 9729;
               }

               short var20 = (short)var41;
               GL11.glTexParameteri(3553, 10241, var20);
               GL11.glTexParameteri(3553, 10240, var21);
               GL11.glEnableClientState(32888);
               byte var43;
               IntBuffer var44;
               if (var5.getComponentType() == 1) {
                  byte[] var22 = new byte[var5.getComponentCount() * var5.getVertexCount()];
                  var5.get(0, var5.getVertexCount(), var22);
                  var41 = var5.getComponentCount();
                  var43 = 0;
                  var44 = Recovered_1b194ec778f9.__m_a_3b55497fc9c6(var22);
               } else {
                  short[] var37 = new short[var5.getComponentCount() * var5.getVertexCount()];
                  var5.get(0, var5.getVertexCount(), var37);
                  var41 = var5.getComponentCount();
                  var43 = 0;
                  var44 = Recovered_1b194ec778f9.__m_a_b08bf3b67466(var37);
               }

               GL11.glTexCoordPointer(var41, var43, var44);
               Transform var38 = new Transform();
               var13.getCompositeTransform(var38);
               var38.transpose();
               GL11.glMatrixMode(5890);
               GL11.glLoadMatrix(Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var38.getImpl().__f_a_06b4556eb205));
               GL11.glTranslatef(var30[1], var30[2], var30[3]);
               GL11.glScalef(var30[0], var30[0], var30[0]);
            }
         }

         for(int var35 = 0; var35 < var8; ++var35) {
            int[] var33 = var32.getIndexStrip(var35);
            GL11.glDrawElements(5, Recovered_1b194ec778f9.__m_a_eb2a94fed0b3(var33));
         }

         for(int var36 = 0; var36 < var34; ++var36) {
            if (GL11.glIsTexture(var11.get(var36))) {
               if (!__m_a_aae029aa0a82()) {
                  GL13.glActiveTexture(33984 + var36);
                  GL13.glClientActiveTexture(33984 + var36);
               }

               GL11.glDisableClientState(32888);
               GL11.glDisable(3553);
            }
         }

         GL11.glDeleteTextures(var11);
      } else {
         for(int var10 = 0; var10 < var8; ++var10) {
            int[] var9 = var32.getIndexStrip(var10);
            GL11.glDrawElements(5, Recovered_1b194ec778f9.__m_a_eb2a94fed0b3(var9));
         }
      }
   }

   public final void render(World var1) {
      Transform var2 = new Transform();
      this.clearBackgound(var1.getBackground());
      var1.getActiveCamera().getTransformTo(var1, var2);
      Recovered_d6911c1911d3.__m_a_b40c22b005ab(var1.getActiveCamera(), var2);
      Recovered_c7a4b23a7e1a.__m_a_25a86e60d6e3(var1);
      Recovered_f553c428da6f.__m_a_7e346e95f2e5().__m_a_2f580d9d9ee0(var1, null);
      this.__m_g_da8c82d5d403();
   }

   public final void render(Node var1, Transform var2) {
      Recovered_f553c428da6f.__m_a_7e346e95f2e5().__m_a_2f580d9d9ee0(var1, var2);
      this.__m_g_da8c82d5d403();
   }

   private void __m_g_da8c82d5d403() {
      for(int var1 = 0; var1 < Recovered_f553c428da6f.__m_a_7e346e95f2e5().__m_a_8abf5c68719e(); ++var1) {
         Recovered_a1688de92317 var2;
         if ((var2 = Recovered_f553c428da6f.__m_a_7e346e95f2e5().__m_a_07f819c06857(var1)).__f_a_fc7b74858bab instanceof Mesh) {
            Mesh var3;
            IndexBuffer var4 = (var3 = (Mesh)var2.__f_a_fc7b74858bab).getIndexBuffer(var2.__f_a_a83dd0ccbffe);
            Appearance var5 = var3.getAppearance(var2.__f_a_a83dd0ccbffe);
            if (var4 != null && var5 != null) {
               VertexBuffer var6 = Recovered_95d12f0a6935.__m_a_0f627bd9a055().__m_a_196558f18a0f(var3);
               this.__m_a_b75fa01feabe(var6, var4, var5, var2.__f_a_761b728e6cdc, var3.getScope(), var2.__f_a_f67ab10ad4e4);
            }
         } else {
            this.__m_a_ab6026ac3ed4((Sprite3D)var2.__f_a_fc7b74858bab, var2.__f_a_761b728e6cdc);
         }
      }

      Recovered_f553c428da6f.__m_a_7e346e95f2e5().__m_a_da8c82d5d403();
      Recovered_95d12f0a6935.__m_a_0f627bd9a055().__m_a_da8c82d5d403();
   }

   private void __m_a_ab6026ac3ed4(Sprite3D var1, Transform var2) {
      Recovered_bb82f6304dab var3 = new Recovered_bb82f6304dab(0.0F, 0.0F, 0.0F, 1.0F);
      Recovered_bb82f6304dab var4 = new Recovered_bb82f6304dab(1.0F, 0.0F, 0.0F, 1.0F);
      Recovered_bb82f6304dab var5 = new Recovered_bb82f6304dab(0.0F, 1.0F, 0.0F, 1.0F);
      Transform var6;
      (var6 = new Transform(Recovered_d6911c1911d3.__f_a_761b728e6cdc)).postMultiply(var2);
      var6.getImpl().__m_a_84e12e335099(var3);
      var6.getImpl().__m_a_84e12e335099(var4);
      var6.getImpl().__m_a_84e12e335099(var5);
      Recovered_bb82f6304dab var7 = new Recovered_bb82f6304dab(var3);
      var3.__m_a_24a796ab4c1a(1.0F / var3.__f_d_f67ab10ad4e4);
      var4.__m_a_24a796ab4c1a(1.0F / var4.__f_d_f67ab10ad4e4);
      var5.__m_a_24a796ab4c1a(1.0F / var5.__f_d_f67ab10ad4e4);
      var4.__m_c_84e12e335099(var3);
      var5.__m_c_84e12e335099(var3);
      Recovered_bb82f6304dab var8 = new Recovered_bb82f6304dab(var4.__m_a_bc607678b670(), 0.0F, 0.0F, 0.0F);
      Recovered_bb82f6304dab var9 = new Recovered_bb82f6304dab(0.0F, var5.__m_a_bc607678b670(), 0.0F, 0.0F);
      var8.__m_b_84e12e335099(var7);
      var9.__m_b_84e12e335099(var7);
      Transform var10 = new Transform();
      Recovered_d6911c1911d3.__f_a_23ebd5e86ddb.getProjection(var10);
      var10.getImpl().__m_a_84e12e335099(var7);
      var10.getImpl().__m_a_84e12e335099(var8);
      var10.getImpl().__m_a_84e12e335099(var9);
      if (!(var7.__f_d_f67ab10ad4e4 <= 0.0F) && !(-var7.__f_d_f67ab10ad4e4 >= var7.__f_c_f67ab10ad4e4) && !(var7.__f_c_f67ab10ad4e4 > var7.__f_d_f67ab10ad4e4)
         )
       {
         var7.__m_a_24a796ab4c1a(1.0F / var7.__f_d_f67ab10ad4e4);
         var8.__m_a_24a796ab4c1a(1.0F / var8.__f_d_f67ab10ad4e4);
         var9.__m_a_24a796ab4c1a(1.0F / var9.__f_d_f67ab10ad4e4);
         var8.__m_c_84e12e335099(var7);
         var9.__m_c_84e12e335099(var7);
         boolean var11 = var1.isScaled();
         int[] var12;
         boolean var13 = (var12 = new int[]{var1.getCropX(), var1.getCropY(), var1.getCropWidth(), var1.getCropHeight()})[2] < 0;
         boolean var14 = var12[3] < 0;
         var12[2] = Math.abs(var12[2]);
         var12[3] = Math.abs(var12[3]);
         float var15 = 1.0F;
         float var16 = 1.0F;
         float var17 = (float)((var13 ? var12[2] : -var12[2]) / 2);
         float var18 = (float)((var14 ? -var12[3] : var12[3]) / 2);
         float var19;
         float var20;
         if (!var11) {
            if (var13) {
               var15 = -1.0F;
            }

            if (var14) {
               var16 = -1.0F;
            }

            var19 = (float)var12[2];
            var20 = (float)var12[3];
         } else {
            var15 = var8.__m_a_bc607678b670() * (float)this.__f_g_a83dd0ccbffe * 0.5F;
            var16 = var9.__m_a_bc607678b670() * (float)this.__f_h_a83dd0ccbffe * 0.5F;
            var19 = var15;
            var20 = var16;
            var17 = -var15 / 2.0F;
            var18 = var16 / 2.0F;
            if (var13) {
               var17 += var15;
            }

            if (var14) {
               var18 -= var16;
            }

            var15 /= var13 ? -((float)var12[2]) : (float)var12[2];
            var16 /= var14 ? -((float)var12[3]) : (float)var12[3];
         }

         int[] var21 = new int[4];
         if (G3DUtils.__m_a_9b3eba20dff8(var12[0], var12[1], var12[2], var12[3], 0, 0, var1.getImage().getWidth(), var1.getImage().getHeight(), var21)) {
            label95: {
               float var10000;
               if (!var13) {
                  var10000 = var17 - var15 * (float)(var12[0] - var21[0]);
               } else {
                  if (var12[0] <= 0) {
                     break label95;
                  }

                  var10000 = var17 + var15 * (float)(var12[0] - var21[0]);
               }

               var17 = var10000;
            }

            label89: {
               float var31;
               if (!var14) {
                  var31 = var18 + var16 * (float)(var12[1] - var21[1]);
               } else {
                  if (var12[1] <= 0) {
                     break label89;
                  }

                  var31 = var18 - var16 * (float)(var12[1] - var21[1]);
               }

               var18 = var31;
            }

            ByteBuffer var27;
            short var28;
            label83: {
               Transform var22;
               (var22 = new Transform())
                  .postScale(
                     (float)this.__f_g_a83dd0ccbffe / ((float)this.__f_g_a83dd0ccbffe + var19),
                     (float)this.__f_h_a83dd0ccbffe / ((float)this.__f_h_a83dd0ccbffe + var20),
                     1.0F
                  );
               var22.postMultiply(var10);
               var10.set(var22);
               int var23 = (int)((float)this.__f_e_a83dd0ccbffe - var19 / 2.0F);
               int var24 = (int)((float)this.__f_f_a83dd0ccbffe - var20 / 2.0F);
               int var25 = (int)((float)this.__f_g_a83dd0ccbffe + var19);
               int var26 = (int)((float)this.__f_h_a83dd0ccbffe + var20);
               var10.transpose();
               var6.transpose();
               GL11.glViewport(var23, __f_c_a83dd0ccbffe - var24 - var26, var25, var26);
               GL11.glMatrixMode(5889);
               GL11.glLoadMatrix(Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var10.getImpl().__f_a_06b4556eb205));
               GL11.glMatrixMode(5888);
               GL11.glLoadMatrix(Recovered_1b194ec778f9.__m_a_c55ecb12f59d(var6.getImpl().__f_a_06b4556eb205));
               GL11.glDisable(2896);
               var27 = Recovered_1b194ec778f9.__m_a_2067a6602ded(var1.getImage().getImageData());
               GL11.glRasterPos4f(0.0F, 0.0F, 0.0F, 1.0F);
               GL11.glPixelStorei(3314, var1.getImage().getWidth());
               GL11.glPixelStorei(3315, var21[1]);
               GL11.glPixelStorei(3316, var21[0]);
               GL11.glBitmap(0, 0, 0.0F, 0.0F, var17, var18, var27);
               GL11.glPixelZoom(var15, -var16);
               var28 = 6407;
               short var32;
               switch(var1.getImage().getFormat()) {
                  case 96:
                     var32 = 6406;
                     break;
                  case 97:
                     var32 = 6409;
                     break;
                  case 98:
                     var32 = 6410;
                     break;
                  case 99:
                     var32 = 6407;
                     break;
                  case 100:
                     var32 = 6408;
                     break;
                  default:
                     break label83;
               }

               var28 = var32;
            }

            this.__m_a_811218ae2cc0(var1.getAppearance(), 1.0F, true);
            GL11.glDrawPixels(var21[2], var21[3], var28, 5121, var27);
            GL11.glPixelStorei(3314, 0);
            GL11.glPixelStorei(3315, 0);
            GL11.glPixelStorei(3316, 0);
         }
      }
   }

   public final void v3bind(Graphics var1) {
   }

   public final void v3release(Graphics var1) {
   }

   public final void v3flush() {
   }
}
