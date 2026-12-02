package emulator.graphics3D.swtgl;

import emulator.Emulator;
import emulator.Recovered_b68981c32a9a;
import emulator.graphics2D.Recovered_cbe217e01436;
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
import org.eclipse.opengl.Recovered_15628b75a3d4;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.ImageData;
import org.eclipse.swt.graphics.PaletteData;
import org.eclipse.swt.graphics.Recovered_46c488d7f585;
import org.eclipse.swt.internal.opengl.win32.PIXELFORMATDESCRIPTOR;
import org.eclipse.swt.internal.opengl.win32.WGL;

public final class Recovered_a5dc6331aa43 implements IGraphics3D {
   private static Recovered_a5dc6331aa43 __f_a_3b67358ad938;
   private Object __f_a_7fd512f142a6;
   private int __f_a_a83dd0ccbffe;
   private Image __f_a_4fa13d5e3f62;
   private Recovered_46c488d7f585 __f_a_a70b390d455d;
   private boolean __f_a_bbeebd879e1d;
   private int __f_b_a83dd0ccbffe;
   private static Hashtable __f_a_95b43b6092b0 = new Hashtable();
   private static PIXELFORMATDESCRIPTOR __f_a_2249ecb52290;
   private static final PaletteData __f_a_4e5192441ef9 = new PaletteData(65280, 16711680, -16777216);
   private int __f_c_a83dd0ccbffe;
   private int __f_d_a83dd0ccbffe;
   private int __f_e_a83dd0ccbffe;
   private int __f_f_a83dd0ccbffe;
   private float __f_a_f67ab10ad4e4;
   private float __f_b_f67ab10ad4e4;

   private Recovered_a5dc6331aa43() {
      __f_a_3b67358ad938 = this;
      __f_a_95b43b6092b0.put("supportAntialiasing", Boolean.TRUE);
      __f_a_95b43b6092b0.put("supportTrueColor", Boolean.TRUE);
      __f_a_95b43b6092b0.put("supportDithering", Boolean.TRUE);
      __f_a_95b43b6092b0.put("supportMipmapping", Boolean.TRUE);
      __f_a_95b43b6092b0.put("supportPerspectiveCorrection", Boolean.TRUE);
      __f_a_95b43b6092b0.put("supportLocalCameraLighting", Boolean.TRUE);
      __f_a_95b43b6092b0.put("maxLights", new Integer(8));
      __f_a_95b43b6092b0.put("maxViewportWidth", new Integer(2048));
      __f_a_95b43b6092b0.put("maxViewportHeight", new Integer(2048));
      __f_a_95b43b6092b0.put("maxViewportDimension", new Integer(2048));
      __f_a_95b43b6092b0.put("maxTextureDimension", new Integer(1024));
      __f_a_95b43b6092b0.put("maxSpriteCropDimension", new Integer(1024));
      __f_a_95b43b6092b0.put("maxTransformsPerVertex", new Integer(1000));
      __f_a_95b43b6092b0.put("numTextureUnits", new Integer(2));
      __f_a_95b43b6092b0.put("coreID", "@KEmulator SWT-OpenGL-M3G @liang.wu");
   }

   public static Recovered_a5dc6331aa43 __m_a_3605ad6d3035() {
      if (__f_a_3b67358ad938 == null) {
         __f_a_3b67358ad938 = new Recovered_a5dc6331aa43();
      }

      return __f_a_3b67358ad938;
   }

   public final void enableDepthBuffer(boolean var1) {
      this.__f_a_bbeebd879e1d = var1;
   }

   public final boolean isDepthBufferEnabled() {
      return this.__f_a_bbeebd879e1d;
   }

   public final void setHints(int var1) {
      this.__f_b_a83dd0ccbffe = var1;
      if (this.__f_a_7fd512f142a6 != null) {
         this.__m_a_da8c82d5d403();
      }
   }

   private void __m_a_da8c82d5d403() {
      if ((this.__f_b_a83dd0ccbffe & 2) != 0) {
         Recovered_15628b75a3d4.glEnable(2832);
         Recovered_15628b75a3d4.glEnable(2848);
         Recovered_15628b75a3d4.glEnable(2881);
      } else {
         Recovered_15628b75a3d4.glDisable(2832);
         Recovered_15628b75a3d4.glDisable(2848);
         Recovered_15628b75a3d4.glDisable(2881);
      }

      if ((this.__f_b_a83dd0ccbffe & 4) != 0) {
         Recovered_15628b75a3d4.glEnable(3024);
      } else {
         Recovered_15628b75a3d4.glDisable(3024);
      }
   }

   public final int getHints() {
      return this.__f_b_a83dd0ccbffe;
   }

   private PIXELFORMATDESCRIPTOR __m_a_f1bb5d00f14f() {
      if (__f_a_2249ecb52290 == null) {
         __f_a_2249ecb52290 = new PIXELFORMATDESCRIPTOR();
         __f_a_2249ecb52290.nSize = 40;
         __f_a_2249ecb52290.nVersion = 1;
         __f_a_2249ecb52290.dwFlags = 57;
         __f_a_2249ecb52290.iPixelType = 0;
         __f_a_2249ecb52290.cColorBits = (byte)Emulator.getEmulator().getScreenDepth();
         __f_a_2249ecb52290.iLayerType = 0;
      }

      PIXELFORMATDESCRIPTOR var10000;
      int var10001;
      if (this.__f_a_bbeebd879e1d) {
         var10000 = __f_a_2249ecb52290;
         var10001 = 24;
      } else {
         __f_a_2249ecb52290.dwFlags |= 536870912;
         var10000 = __f_a_2249ecb52290;
         var10001 = 0;
      }

      var10000.cDepthBits = (byte)var10001;
      return __f_a_2249ecb52290;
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

      if (this.__f_a_4fa13d5e3f62 == null || this.__f_a_4fa13d5e3f62.getBounds().width != var2 || this.__f_a_4fa13d5e3f62.getBounds().height != var3) {
         if (this.__f_a_4fa13d5e3f62 != null) {
            this.__f_a_4fa13d5e3f62.dispose();
            this.__f_a_a70b390d455d.dispose();
            WGL.wglDeleteContext(this.__f_a_a83dd0ccbffe);
         }

         ImageData var4 = new ImageData(var2, var3, 32, __f_a_4e5192441ef9);
         this.__f_a_4fa13d5e3f62 = new Image(null, var4);
         this.__f_a_a70b390d455d = new Recovered_46c488d7f585(this.__f_a_4fa13d5e3f62);
         PIXELFORMATDESCRIPTOR var5 = this.__m_a_f1bb5d00f14f();
         int var6;
         if ((var6 = WGL.ChoosePixelFormat(this.__f_a_a70b390d455d.handle, var5)) == 0 || !WGL.SetPixelFormat(this.__f_a_a70b390d455d.handle, var6, var5)) {
            this.__f_a_a70b390d455d.dispose();
            this.__f_a_4fa13d5e3f62.dispose();
            this.__f_a_4fa13d5e3f62 = null;
            this.__f_a_7fd512f142a6 = null;
            throw new IllegalArgumentException();
         }

         this.__f_a_a83dd0ccbffe = WGL.wglCreateContext(this.__f_a_a70b390d455d.handle);
         if (this.__f_a_a83dd0ccbffe == 0) {
            this.__f_a_a70b390d455d.dispose();
            this.__f_a_4fa13d5e3f62.dispose();
            this.__f_a_4fa13d5e3f62 = null;
            this.__f_a_7fd512f142a6 = null;
            throw new IllegalArgumentException();
         }
      }

      this.__m_c_da8c82d5d403();
      Recovered_15628b75a3d4.glEnable(3089);
      Recovered_15628b75a3d4.glEnable(2977);
      Recovered_15628b75a3d4.glPixelStorei(3317, 1);
   }

   public final void releaseTarget() {
      Recovered_15628b75a3d4.glFinish();
      this.__m_b_da8c82d5d403();
      this.__f_a_7fd512f142a6 = null;
      this.__m_d_da8c82d5d403();
   }

   private void __m_b_da8c82d5d403() {
      if (this.__f_a_7fd512f142a6 != null) {
         try {
            WGL.SwapBuffers(this.__f_a_a70b390d455d.handle);
            ImageData var1;
            int var2 = (var1 = this.__f_a_4fa13d5e3f62.getImageData()).width * var1.height;
            if (this.__f_a_7fd512f142a6 instanceof Image2D) {
               byte[] var3 = new byte[var1.width << 2];
               int var4 = 0;
               int var5 = (var2 << 2) - var3.length;

               for(int var6 = var1.height >> 1; var6 > 0; --var6) {
                  System.arraycopy(var1.data, var4, var3, 0, var3.length);
                  System.arraycopy(var1.data, var5 - var4, var1.data, var4, var3.length);
                  System.arraycopy(var3, 0, var1.data, var5 - var4, var3.length);
                  var4 += var3.length;
               }

               Image2D var15;
               if ((var15 = (Image2D)this.__f_a_7fd512f142a6).getFormat() == 100) {
                  byte[] var7 = new byte[var15.getWidth() * var15.getHeight() * 4];
                  var4 = var1.data.length - 1;

                  for(int var8 = var7.length - 1; var8 >= 0; var8 -= 3) {
                     var7[var8--] = var1.data[var4--];
                     var7[var8 - 2] = var1.data[var4--];
                     var7[var8 - 1] = var1.data[var4--];
                     var7[var8] = var1.data[var4--];
                  }

                  var15.set(0, 0, var15.getWidth(), var15.getHeight(), var7);
               } else {
                  byte[] var18 = new byte[var15.getWidth() * var15.getHeight() * 3];
                  var4 = var1.data.length - 1;

                  for(int var20 = var18.length - 1; var20 >= 0; var20 -= 3) {
                     --var4;
                     var18[var20 - 2] = var1.data[var4--];
                     var18[var20 - 1] = var1.data[var4--];
                     var18[var20] = var1.data[var4--];
                  }

                  var15.set(0, 0, var15.getWidth(), var15.getHeight(), var18);
               }
            } else {
               if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe != 0) {
                  if (Recovered_b68981c32a9a.__f_a_a83dd0ccbffe == 1) {
                     ((Recovered_0e674645c0a5)((Graphics)this.__f_a_7fd512f142a6).getImpl())
                        .__m_a_c0d97488bf43()
                        .drawImage(Recovered_cbe217e01436.__m_a_2773201929c0(var1, true), 0, 0, null);
                  }

                  return;
               }

               byte[] var10 = new byte[var1.width << 2];
               int var13 = 0;
               int var14 = (var2 << 2) - var10.length;

               for(int var16 = var1.height >> 1; var16 > 0; --var16) {
                  System.arraycopy(var1.data, var13, var10, 0, var10.length);
                  System.arraycopy(var1.data, var14 - var13, var1.data, var13, var10.length);
                  System.arraycopy(var10, 0, var1.data, var14 - var13, var10.length);
                  var13 += var10.length;
               }

               Image var17 = new Image(null, var1);
               ((Recovered_387cd450fed9)((Graphics)this.__f_a_7fd512f142a6).getImpl()).__m_a_94c932e06526().drawImage(var17, 0, 0);
               var17.dispose();
            }
         } catch (Exception var9) {
         }
      }
   }

   private void __m_c_da8c82d5d403() {
      if (WGL.wglGetCurrentContext() != this.__f_a_4fa13d5e3f62.handle) {
         while(WGL.wglGetCurrentContext() > 0) {
         }

         WGL.wglMakeCurrent(this.__f_a_a70b390d455d.handle, this.__f_a_a83dd0ccbffe);
      }
   }

   private void __m_d_da8c82d5d403() {
      WGL.wglMakeCurrent(this.__f_a_a70b390d455d.handle, -1);
   }

   public final Hashtable getProperties() {
      return __f_a_95b43b6092b0;
   }

   public final void setViewport(int var1, int var2, int var3, int var4) {
      this.__f_c_a83dd0ccbffe = var1;
      this.__f_d_a83dd0ccbffe = var2;
      this.__f_e_a83dd0ccbffe = var3;
      this.__f_f_a83dd0ccbffe = var4;
   }

   private void __m_e_da8c82d5d403() {
      Recovered_15628b75a3d4.glViewport(
         this.__f_c_a83dd0ccbffe,
         this.__f_a_4fa13d5e3f62.getBounds().height - this.__f_d_a83dd0ccbffe - this.__f_f_a83dd0ccbffe,
         this.__f_e_a83dd0ccbffe,
         this.__f_f_a83dd0ccbffe
      );
      Recovered_15628b75a3d4.glScissor(
         this.__f_c_a83dd0ccbffe,
         this.__f_a_4fa13d5e3f62.getBounds().height - this.__f_d_a83dd0ccbffe - this.__f_f_a83dd0ccbffe,
         this.__f_e_a83dd0ccbffe,
         this.__f_f_a83dd0ccbffe
      );
   }

   public final void setDepthRange(float var1, float var2) {
      this.__f_a_f67ab10ad4e4 = var1;
      this.__f_b_f67ab10ad4e4 = var2;
   }

   private void __m_f_da8c82d5d403() {
      Recovered_15628b75a3d4.glDepthRange((double)this.__f_a_f67ab10ad4e4, (double)this.__f_b_f67ab10ad4e4);
   }

   public final void clearBackgound(Object var1) {
      Background var2 = (Background)var1;
      this.__m_e_da8c82d5d403();
      this.__m_f_da8c82d5d403();
      Recovered_15628b75a3d4.glClearDepth(1.0);
      Recovered_15628b75a3d4.glDepthMask(true);
      Recovered_15628b75a3d4.glColorMask(true, true, true, true);
      int var10000 = var2 != null && !Recovered_b68981c32a9a.__f_j_bbeebd879e1d ? var2.getColor() : 0;
      int var3 = var10000;
      Recovered_15628b75a3d4.glClearColor(
         G3DUtils.__m_a_a9501a711d65(var10000, 16),
         G3DUtils.__m_a_a9501a711d65(var3, 8),
         G3DUtils.__m_a_a9501a711d65(var3, 0),
         G3DUtils.__m_a_a9501a711d65(var3, 24)
      );
      if (var2 != null && !Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
         Recovered_15628b75a3d4.glClear((var2.isColorClearEnabled() ? 16384 : 0) | (this.__f_a_bbeebd879e1d && var2.isDepthClearEnabled() ? 256 : 0));
         this.__m_a_e990ca5718c9(var2);
      } else {
         Recovered_15628b75a3d4.glClear(16384 | (this.__f_a_bbeebd879e1d ? 256 : 0));
      }
   }

   private void __m_a_e990ca5718c9(Background var1) {
      if (var1 != null && var1.getImage() != null && var1.getCropWidth() > 0 && var1.getCropHeight() > 0) {
         Recovered_15628b75a3d4.glDisable(2896);
         Recovered_15628b75a3d4.glDisable(2912);
         int var2 = var1.getImage().getFormat() == 99 ? 6407 : 6408;
         int var3 = var1.getImage().getWidth();
         int var4 = var1.getImage().getHeight();
         Recovered_15628b75a3d4.glMatrixMode(5889);
         Recovered_15628b75a3d4.glLoadIdentity();
         Recovered_15628b75a3d4.glMatrixMode(5888);
         Recovered_15628b75a3d4.glLoadIdentity();
         float var5 = (float)this.__f_e_a83dd0ccbffe;
         float var6 = (float)this.__f_f_a83dd0ccbffe;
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

         Recovered_15628b75a3d4.glPixelStorei(3314, var3);
         Recovered_15628b75a3d4.glPixelStorei(3315, 0);
         Recovered_15628b75a3d4.glPixelStorei(3316, 0);
         Recovered_15628b75a3d4.glDepthFunc(519);
         Recovered_15628b75a3d4.glDepthMask(false);
         Recovered_15628b75a3d4.glPixelZoom(var7, -var8);
         byte[] var15;
         byte[] var16;
         int[] var17 = new int[(var16 = new byte[(var15 = var1.getImage().getImageData()).length + 4]).length >> 2];
         System.arraycopy(var15, 0, var16, 0, var15.length);
         int var18 = 0;
         int var19 = 0;

         while(var19 < var15.length) {
            var17[var18++] = (var16[var19++] & 255) + ((var16[var19++] & 255) << 8) + ((var16[var19++] & 255) << 16) + ((var16[var19++] & 255) << 24);
         }

         for(int var26 = 0; var26 < var14; ++var26) {
            for(int var20 = 0; var20 < var13; ++var20) {
               Recovered_15628b75a3d4.glRasterPos4f(0.0F, 0.0F, 0.0F, 1.0F);
               Recovered_15628b75a3d4.glBitmap(0, 0, 0.0F, 0.0F, var11 + (float)var20 * var9, var12 - (float)var26 * var10, var15);
               Recovered_15628b75a3d4.glDrawPixels(var3, var4, var2, 5121, var17);
            }
         }

         Recovered_15628b75a3d4.glPixelStorei(3314, 0);
      }
   }

   private static void __m_g_da8c82d5d403() {
      if (Recovered_d6911c1911d3.__f_a_23ebd5e86ddb != null) {
         Transform var0 = new Transform();
         Recovered_d6911c1911d3.__f_a_23ebd5e86ddb.getProjection(var0);
         var0.transpose();
         Recovered_15628b75a3d4.glMatrixMode(5889);
         Recovered_15628b75a3d4.glLoadIdentity();
         Recovered_15628b75a3d4.glLoadMatrixf(var0.getImpl().__f_a_06b4556eb205);
         var0.set(Recovered_d6911c1911d3.__f_a_761b728e6cdc);
         var0.transpose();
         Recovered_15628b75a3d4.glMatrixMode(5888);
         Recovered_15628b75a3d4.glLoadMatrixf(var0.getImpl().__f_a_06b4556eb205);
      }
   }

   private static void __m_a_81ff0461bacd(Vector var0, Vector var1, int var2) {
      Transform var4 = new Transform();
      int var5 = var0.size();
      int var6 = ((Integer)__f_a_95b43b6092b0.get("maxLights")).intValue();
      if (var5 > var6) {
         var5 = var6;
      }

      for(int var7 = 0; var7 < var6; ++var7) {
         Recovered_15628b75a3d4.glDisable(16384 + var7);
      }

      for(int var17 = 0; var17 < var5; ++var17) {
         Light var3;
         if ((var3 = (Light)var0.get(var17)) != null && (var3.getScope() & var2) != 0 && Recovered_f553c428da6f.__m_a_7e346e95f2e5().__m_a_b9bce9c906a7(var3)) {
            Transform var8;
            if ((var8 = (Transform)var1.get(var17)) != null) {
               var4.set(var8);
            } else {
               var4.setIdentity();
            }

            var4.transpose();
            Recovered_15628b75a3d4.glPushMatrix();
            Recovered_15628b75a3d4.glMatrixMode(5888);
            Recovered_15628b75a3d4.glLoadMatrixf(var4.getImpl().__f_a_06b4556eb205);
            float[] var9 = new float[4];
            float[] var10 = new float[4];
            var9[3] = 1.0F;
            Recovered_15628b75a3d4.glLightfv(16384 + var17, 4608, var9);
            Recovered_15628b75a3d4.glLightfv(16384 + var17, 4609, var9);
            Recovered_15628b75a3d4.glLightfv(16384 + var17, 4610, var9);
            var10[2] = 1.0F;
            Recovered_15628b75a3d4.glLightfv(16384 + var17, 4611, var10);
            var10[2] = -1.0F;
            Recovered_15628b75a3d4.glLightfv(16384 + var17, 4612, var10);
            Recovered_15628b75a3d4.glLightf(16384 + var17, 4615, 1.0F);
            Recovered_15628b75a3d4.glLightf(16384 + var17, 4616, 0.0F);
            Recovered_15628b75a3d4.glLightf(16384 + var17, 4617, 0.0F);
            Recovered_15628b75a3d4.glLightf(16384 + var17, 4614, 180.0F);
            Recovered_15628b75a3d4.glLightf(16384 + var17, 4613, 0.0F);
            float[] var10000;
            int var10001;
            if (var3.getMode() != 129) {
               var10[0] = var10[1] = var10[2] = 0.0F;
               var10000 = var10;
               var10001 = 3;
            } else {
               var10[0] = var10[1] = var10[3] = 0.0F;
               var10000 = var10;
               var10001 = 2;
            }

            label40: {
               var10000[var10001] = 1.0F;
               float var11 = var3.getIntensity();
               G3DUtils.__m_a_2f91e6bebb93(var9, var3.getColor());
               var9[3] = 1.0F;
               var9[0] *= var11;
               var9[1] *= var11;
               var9[2] *= var11;
               float var12 = var3.getConstantAttenuation();
               float var13 = var3.getLinearAttenuation();
               float var14 = var3.getQuadraticAttenuation();
               int var18;
               float var10002;
               switch(var3.getMode()) {
                  case 128:
                     Recovered_15628b75a3d4.glLightfv(16384 + var17, 4608, var9);
                     break label40;
                  case 129:
                     Recovered_15628b75a3d4.glLightfv(16384 + var17, 4609, var9);
                     Recovered_15628b75a3d4.glLightfv(16384 + var17, 4610, var9);
                     var10[3] = 0.0F;
                     Recovered_15628b75a3d4.glLightfv(16384 + var17, 4611, var10);
                     break label40;
                  case 130:
                     Recovered_15628b75a3d4.glLightfv(16384 + var17, 4609, var9);
                     Recovered_15628b75a3d4.glLightfv(16384 + var17, 4610, var9);
                     Recovered_15628b75a3d4.glLightfv(16384 + var17, 4611, var10);
                     Recovered_15628b75a3d4.glLightf(16384 + var17, 4615, var12);
                     Recovered_15628b75a3d4.glLightf(16384 + var17, 4616, var13);
                     var18 = 16384 + var17;
                     var10001 = 4617;
                     var10002 = var14;
                     break;
                  case 131:
                     Recovered_15628b75a3d4.glLightfv(16384 + var17, 4609, var9);
                     Recovered_15628b75a3d4.glLightfv(16384 + var17, 4610, var9);
                     Recovered_15628b75a3d4.glLightfv(16384 + var17, 4611, var10);
                     var10[0] = -var10[0];
                     var10[1] = -var10[1];
                     var10[2] = -var10[2];
                     Recovered_15628b75a3d4.glLightfv(16384 + var17, 4612, var10);
                     Recovered_15628b75a3d4.glLightf(16384 + var17, 4615, var12);
                     Recovered_15628b75a3d4.glLightf(16384 + var17, 4616, var13);
                     Recovered_15628b75a3d4.glLightf(16384 + var17, 4617, var14);
                     float var15 = var3.getSpotAngle();
                     float var16 = var3.getSpotExponent();
                     Recovered_15628b75a3d4.glLightf(16384 + var17, 4614, var15);
                     var18 = 16384 + var17;
                     var10001 = 4613;
                     var10002 = var16;
                     break;
                  default:
                     break label40;
               }

               Recovered_15628b75a3d4.glLightf(var18, var10001, var10002);
            }

            Recovered_15628b75a3d4.glEnable(16384 + var17);
            Recovered_15628b75a3d4.glPopMatrix();
         }
      }
   }

   public final void render(VertexBuffer var1, IndexBuffer var2, Appearance var3, Transform var4, int var5) {
      this.__m_a_b75fa01feabe(var1, var2, var3, var4, var5, 1.0F);
   }

   private void __m_a_b75fa01feabe(VertexBuffer var1, IndexBuffer var2, Appearance var3, Transform var4, int var5, float var6) {
      if ((Recovered_d6911c1911d3.__f_a_23ebd5e86ddb.getScope() & var5) != 0) {
         this.__m_e_da8c82d5d403();
         this.__m_f_da8c82d5d403();
         __m_g_da8c82d5d403();
         __m_a_81ff0461bacd(Recovered_c7a4b23a7e1a.__f_a_9710203407b8, Recovered_c7a4b23a7e1a.__f_b_9710203407b8, var5);
         if (var4 != null) {
            Transform var7;
            (var7 = new Transform()).set(var4);
            var7.transpose();
            Recovered_15628b75a3d4.glMultMatrixf(var7.getImpl().__f_a_06b4556eb205);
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

      Recovered_15628b75a3d4.glPolygonMode(1032, Recovered_b68981c32a9a.__f_j_bbeebd879e1d ? 6913 : 6914);
      int var1;
      if ((var1 = var0.getCulling()) == 162) {
         Recovered_15628b75a3d4.glDisable(2884);
      } else {
         Recovered_15628b75a3d4.glEnable(2884);
         Recovered_15628b75a3d4.glCullFace(var1 == 161 ? 1028 : 1029);
      }

      Recovered_15628b75a3d4.glShadeModel(var0.getShading() == 164 ? 7424 : 7425);
      Recovered_15628b75a3d4.glFrontFace(var0.getWinding() == 169 ? 2304 : 2305);
      Recovered_15628b75a3d4.glLightModelf(2898, var0.isTwoSidedLightingEnabled() ? 1.0F : 0.0F);
      Recovered_15628b75a3d4.glLightModelf(2897, var0.isLocalCameraLightingEnabled() ? 1.0F : 0.0F);
      Recovered_15628b75a3d4.glHint(3152, var0.isPerspectiveCorrectionEnabled() ? 4354 : 4353);
   }

   private void __m_a_60ea1445ea58(CompositingMode var1) {
      if (var1 == null) {
         var1 = new CompositingMode();
      }

      if (this.__f_a_bbeebd879e1d) {
         Recovered_15628b75a3d4.glEnable(2929);
      } else {
         Recovered_15628b75a3d4.glDisable(2929);
      }

      Recovered_15628b75a3d4.glDepthMask(var1.isDepthWriteEnabled());
      Recovered_15628b75a3d4.glDepthFunc(var1.isDepthTestEnabled() ? 515 : 519);
      Recovered_15628b75a3d4.glColorMask(var1.isColorWriteEnabled(), var1.isColorWriteEnabled(), var1.isColorWriteEnabled(), var1.isAlphaWriteEnabled());
      Recovered_15628b75a3d4.glAlphaFunc(518, var1.getAlphaThreshold());
      if (var1.getAlphaThreshold() == 0.0F) {
         Recovered_15628b75a3d4.glDisable(3008);
      } else {
         Recovered_15628b75a3d4.glEnable(3008);
      }

      label50: {
         short var10000;
         short var10001;
         label49: {
            Recovered_15628b75a3d4.glEnable(3042);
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

         Recovered_15628b75a3d4.glBlendFunc(var10000, var10001);
      }

      Recovered_15628b75a3d4.glPolygonOffset(var1.getDepthOffsetFactor(), var1.getDepthOffsetUnits());
      if (var1.getDepthOffsetFactor() == 0.0F && var1.getDepthOffsetUnits() == 0.0F) {
         Recovered_15628b75a3d4.glDisable(Recovered_b68981c32a9a.__f_j_bbeebd879e1d ? 10754 : '耷');
      } else {
         Recovered_15628b75a3d4.glEnable(Recovered_b68981c32a9a.__f_j_bbeebd879e1d ? 10754 : '耷');
      }
   }

   private static void __m_a_3d34d7df34f6(Material var0, float var1) {
      short var10000;
      if (var0 != null) {
         Recovered_15628b75a3d4.glEnable(2896);
         float[] var2;
         G3DUtils.__m_a_2f91e6bebb93(var2 = new float[4], var0.getColor(1024));
         Recovered_15628b75a3d4.glMaterialfv(1032, 4608, var2);
         G3DUtils.__m_a_2f91e6bebb93(var2, var0.getColor(2048));
         var2[3] *= var1;
         Recovered_15628b75a3d4.glMaterialfv(1032, 4609, var2);
         G3DUtils.__m_a_2f91e6bebb93(var2, var0.getColor(4096));
         Recovered_15628b75a3d4.glMaterialfv(1032, 5632, var2);
         G3DUtils.__m_a_2f91e6bebb93(var2, var0.getColor(8192));
         Recovered_15628b75a3d4.glMaterialfv(1032, 4610, var2);
         float var3 = var0.getShininess();
         Recovered_15628b75a3d4.glMaterialf(1032, 5633, var3);
         if (var0.isVertexColorTrackingEnabled()) {
            Recovered_15628b75a3d4.glEnable(2903);
            Recovered_15628b75a3d4.glColorMaterial(1032, 5634);
            return;
         }

         var10000 = 2903;
      } else {
         var10000 = 2896;
      }

      Recovered_15628b75a3d4.glDisable(var10000);
   }

   private static void __m_a_0dfe0861eaa7(Fog var0) {
      if (var0 != null && !Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
         Recovered_15628b75a3d4.glEnable(2912);
         Recovered_15628b75a3d4.glFogi(2917, var0.getMode() == 81 ? 9729 : 2048);
         float[] var1;
         G3DUtils.__m_a_2f91e6bebb93(var1 = new float[4], var0.getColor());
         var1[3] = 1.0F;
         Recovered_15628b75a3d4.glFogfv(2918, var1);
         Recovered_15628b75a3d4.glFogf(2915, var0.getNearDistance());
         Recovered_15628b75a3d4.glFogf(2916, var0.getFarDistance());
         Recovered_15628b75a3d4.glFogf(2914, var0.getDensity());
      } else {
         Recovered_15628b75a3d4.glDisable(2912);
      }
   }

   private void __m_a_58da8eabf13f(VertexBuffer var1, IndexBuffer var2, Appearance var3, float var4) {
      VertexArray var5;
      if ((var5 = var1.getColors()) == null) {
         int var6;
         Recovered_15628b75a3d4.glColor4ub(
            (byte)((var6 = var1.getDefaultColor()) >> 16 & 0xFF),
            (byte)(var6 >> 8 & 0xFF),
            (byte)(var6 & 0xFF),
            (byte)((int)((float)(var6 >> 24 & 0xFF) * var4))
         );
         Recovered_15628b75a3d4.glDisableClientState(32886);
      } else {
         int[] var28 = __m_a_07a9418cfff0(var5, 1);
         Recovered_15628b75a3d4.glEnableClientState(32886);
         Recovered_15628b75a3d4.glColorPointer(var5.getComponentCount(), 5125, 0, var28);
      }

      if ((var5 = var1.getNormals()) != null && var3.getMaterial() != null) {
         int[] var29 = __m_a_07a9418cfff0(var5, 2);
         Recovered_15628b75a3d4.glEnableClientState(32885);
         Recovered_15628b75a3d4.glNormalPointer(var5.getComponentType() == 1 ? 5120 : 5122, 0, var29);
      } else {
         Recovered_15628b75a3d4.glDisableClientState(32885);
      }

      float[] var30 = new float[4];
      int[] var7 = __m_a_07a9418cfff0(var5 = var1.getPositions(var30), 0);
      Recovered_15628b75a3d4.glEnableClientState(32884);
      Recovered_15628b75a3d4.glVertexPointer(var5.getComponentCount(), 5124, 0, var7);
      Recovered_15628b75a3d4.glMatrixMode(5888);
      Recovered_15628b75a3d4.glTranslatef(var30[1], var30[2], var30[3]);
      Recovered_15628b75a3d4.glScalef(var30[0], var30[0], var30[0]);
      TriangleStripArray var8;
      int var9 = (var8 = (TriangleStripArray)var2).getStripCount();
      if (var3 != null && !Recovered_b68981c32a9a.__f_j_bbeebd879e1d) {
         int var32 = Graphics3D.NumTextureUnits;
         int[] var12 = new int[Graphics3D.NumTextureUnits];
         Recovered_15628b75a3d4.glGenTextures(var32, var12);

         for(int var13 = 0; var13 < var32; ++var13) {
            Texture2D var14 = var3.getTexture(0);
            var30[3] = 0.0F;
            var5 = var1.getTexCoords(0, var30);
            if (var14 != null && var5 != null) {
               label107: {
                  Recovered_15628b75a3d4.glEnable(3553);
                  Recovered_15628b75a3d4.glBindTexture(3553, var12[var13]);
                  short var10000;
                  short var10001;
                  short var10002;
                  switch(var14.getBlending()) {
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
                        break label107;
                  }

                  Recovered_15628b75a3d4.glTexEnvi(var10000, var10001, var10002);
               }

               Image2D var17;
               short var18;
               label102: {
                  float[] var16;
                  G3DUtils.__m_a_2f91e6bebb93(var16 = new float[4], var14.getBlendColor());
                  var16[3] = 1.0F;
                  Recovered_15628b75a3d4.glTexEnvfv(8960, 8705, var16);
                  var17 = var14.getImage();
                  var18 = 6407;
                  short var35;
                  switch(var17.getFormat()) {
                     case 96:
                        var35 = 6406;
                        break;
                     case 97:
                        var35 = 6409;
                        break;
                     case 98:
                        var35 = 6410;
                        break;
                     case 99:
                        var35 = 6407;
                        break;
                     case 100:
                        var35 = 6408;
                        break;
                     default:
                        break label102;
                  }

                  var18 = var35;
               }

               short var22;
               short var37;
               label96: {
                  Recovered_15628b75a3d4.glTexImage2D(3553, 0, var18, var17.getWidth(), var17.getHeight(), 0, var18, 5121, var17.getImageData());
                  Recovered_15628b75a3d4.glTexParameterf(3553, 10242, var14.getWrappingS() == 240 ? 10496.0F : 10497.0F);
                  Recovered_15628b75a3d4.glTexParameterf(3553, 10243, var14.getWrappingT() == 240 ? 10496.0F : 10497.0F);
                  int var19 = var14.getLevelFilter();
                  int var20 = var14.getImageFilter();
                  if (var19 == 208) {
                     if (var20 == 210) {
                        var22 = 9728;
                        var37 = 9728;
                        break label96;
                     }

                     var37 = 9729;
                  } else if (var19 == 209) {
                     if (var20 == 210) {
                        var22 = 9985;
                        var37 = 9728;
                        break label96;
                     }

                     var37 = 9987;
                  } else {
                     if (var20 == 210) {
                        var22 = 9984;
                        var37 = 9728;
                        break label96;
                     }

                     var37 = 9986;
                  }

                  var22 = var37;
                  var37 = 9729;
               }

               short var21 = var37;
               Recovered_15628b75a3d4.glTexParameteri(3553, 10241, var21);
               Recovered_15628b75a3d4.glTexParameteri(3553, 10240, var22);
               int[] var23 = __m_a_07a9418cfff0(var5, 0);
               Recovered_15628b75a3d4.glEnableClientState(32888);
               Recovered_15628b75a3d4.glTexCoordPointer(var5.getComponentCount(), 5124, 0, var23);
               Transform var24 = new Transform();
               var14.getCompositeTransform(var24);
               var24.transpose();
               Recovered_15628b75a3d4.glMatrixMode(5890);
               Recovered_15628b75a3d4.glLoadMatrixf(var24.getImpl().__f_a_06b4556eb205);
               Recovered_15628b75a3d4.glTranslatef(var30[1], var30[2], var30[3]);
               Recovered_15628b75a3d4.glScalef(var30[0], var30[0], var30[0]);
               Recovered_15628b75a3d4.glEnable(3553);
            }
         }

         for(int var33 = 0; var33 < var9; ++var33) {
            int[] var31 = var8.getIndexStrip(var33);
            Recovered_15628b75a3d4.glDrawElements(5, var31.length, 5125, var31);
         }

         for(int var34 = 0; var34 < var32; ++var34) {
            if (Recovered_15628b75a3d4.glIsTexture(var12[var34])) {
               Recovered_15628b75a3d4.glDisableClientState(32888);
               Recovered_15628b75a3d4.glDisable(3553);
            }

            Recovered_15628b75a3d4.glDeleteLists(var12[var34], 1);
         }

         Recovered_15628b75a3d4.glDeleteTextures(var32, var12);
      } else {
         for(int var11 = 0; var11 < var9; ++var11) {
            int[] var10 = var8.getIndexStrip(var11);
            Recovered_15628b75a3d4.glDrawElements(5, var10.length, 5125, var10);
         }
      }
   }

   private static int[] __m_a_07a9418cfff0(VertexArray var0, int var1) {
      int[] var2 = new int[var0.getComponentCount() * var0.getVertexCount()];
      if (var0.getComponentType() == 1) {
         byte[] var3 = new byte[var2.length + 4];
         var0.get(0, var0.getVertexCount(), var3);
         if (var1 == 1) {
            for(int var4 = var2.length - 1; var4 >= 0; --var4) {
               var2[var4] = (var3[var4] & 255) * 16843009;
            }
         } else if (var1 == 2) {
            int var7 = 0;
            int var5 = 0;

            while(var5 < var2.length) {
               var2[var7++] = (var3[var5++] & 255) + ((var3[var5++] & 255) << 8) + ((var3[var5++] & 255) << 16) + ((var3[var5++] & 255) << 24);
            }
         } else {
            for(int var8 = var2.length - 1; var8 >= 0; --var8) {
               var2[var8] = var3[var8];
            }
         }
      } else {
         short[] var6 = new short[var2.length + 2];
         var0.get(0, var0.getVertexCount(), var6);
         if (var1 == 1) {
            for(int var9 = var2.length - 1; var9 >= 0; --var9) {
               var2[var9] = (var6[var9] & '\uffff') * 65537;
            }
         } else if (var1 == 2) {
            int var10 = 0;
            int var15 = 0;

            while(var15 < var2.length) {
               var2[var10++] = (var6[var15++] & '\uffff') + ((var6[var15++] & '\uffff') << 16);
            }
         } else {
            for(int var11 = var2.length - 1; var11 >= 0; --var11) {
               var2[var11] = var6[var11];
            }
         }
      }

      return var2;
   }

   public final void render(World var1) {
      Transform var2 = new Transform();
      this.clearBackgound(var1.getBackground());
      var1.getActiveCamera().getTransformTo(var1, var2);
      Recovered_d6911c1911d3.__m_a_b40c22b005ab(var1.getActiveCamera(), var2);
      Recovered_c7a4b23a7e1a.__m_a_25a86e60d6e3(var1);
      Recovered_f553c428da6f.__m_a_7e346e95f2e5().__m_a_2f580d9d9ee0(var1, null);
      this.__m_h_da8c82d5d403();
   }

   public final void render(Node var1, Transform var2) {
      Recovered_f553c428da6f.__m_a_7e346e95f2e5().__m_a_2f580d9d9ee0(var1, var2);
      this.__m_h_da8c82d5d403();
   }

   private void __m_h_da8c82d5d403() {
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
            var15 = var8.__m_a_bc607678b670() * (float)this.__f_e_a83dd0ccbffe * 0.5F;
            var16 = var9.__m_a_bc607678b670() * (float)this.__f_f_a83dd0ccbffe * 0.5F;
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
            label104: {
               float var10000;
               if (!var13) {
                  var10000 = var17 - var15 * (float)(var12[0] - var21[0]);
               } else {
                  if (var12[0] <= 0) {
                     break label104;
                  }

                  var10000 = var17 + var15 * (float)(var12[0] - var21[0]);
               }

               var17 = var10000;
            }

            label98: {
               float var38;
               if (!var14) {
                  var38 = var18 + var16 * (float)(var12[1] - var21[1]);
               } else {
                  if (var12[1] <= 0) {
                     break label98;
                  }

                  var38 = var18 - var16 * (float)(var12[1] - var21[1]);
               }

               var18 = var38;
            }

            Transform var22;
            (var22 = new Transform())
               .postScale(
                  (float)this.__f_e_a83dd0ccbffe / ((float)this.__f_e_a83dd0ccbffe + var19),
                  (float)this.__f_f_a83dd0ccbffe / ((float)this.__f_f_a83dd0ccbffe + var20),
                  1.0F
               );
            var22.postMultiply(var10);
            var10.set(var22);
            int var23 = (int)((float)this.__f_c_a83dd0ccbffe - var19 / 2.0F);
            int var24 = (int)((float)this.__f_d_a83dd0ccbffe - var20 / 2.0F);
            int var25 = (int)((float)this.__f_e_a83dd0ccbffe + var19);
            int var26 = (int)((float)this.__f_f_a83dd0ccbffe + var20);
            var10.transpose();
            var6.transpose();
            Recovered_15628b75a3d4.glViewport(var23, this.__f_a_4fa13d5e3f62.getBounds().height - var24 - var26, var25, var26);
            Recovered_15628b75a3d4.glMatrixMode(5889);
            Recovered_15628b75a3d4.glLoadMatrixf(var10.getImpl().__f_a_06b4556eb205);
            Recovered_15628b75a3d4.glMatrixMode(5888);
            Recovered_15628b75a3d4.glLoadMatrixf(var6.getImpl().__f_a_06b4556eb205);
            Recovered_15628b75a3d4.glDisable(2896);
            byte[] var27;
            byte[] var28;
            int[] var29 = new int[(var28 = new byte[(var27 = var1.getImage().getImageData()).length + 4]).length >> 2];
            System.arraycopy(var27, 0, var28, 0, var27.length);
            int var30 = 0;
            int var31 = 0;

            while(var31 < var27.length) {
               var29[var30++] = (var28[var31++] & 255) + ((var28[var31++] & 255) << 8) + ((var28[var31++] & 255) << 16) + ((var28[var31++] & 255) << 24);
            }

            int var37;
            label86: {
               Recovered_15628b75a3d4.glRasterPos4f(0.0F, 0.0F, 0.0F, 1.0F);
               Recovered_15628b75a3d4.glPixelStorei(3314, var1.getImage().getWidth());
               Recovered_15628b75a3d4.glPixelStorei(3315, var21[1]);
               Recovered_15628b75a3d4.glPixelStorei(3316, var21[0]);
               Recovered_15628b75a3d4.glBitmap(0, 0, 0.0F, 0.0F, var17, var18, var27);
               Recovered_15628b75a3d4.glPixelZoom(var15, -var16);
               var37 = 6407;
               short var39;
               switch(var1.getImage().getFormat()) {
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
                     break label86;
               }

               var37 = var39;
            }

            this.__m_a_811218ae2cc0(var1.getAppearance(), 1.0F, true);
            Recovered_15628b75a3d4.glDrawPixels(var21[2], var21[3], var37, 5121, var29);
            Recovered_15628b75a3d4.glPixelStorei(3314, 0);
            Recovered_15628b75a3d4.glPixelStorei(3315, 0);
            Recovered_15628b75a3d4.glPixelStorei(3316, 0);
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
