package emulator.graphics3D.view;

import emulator.Emulator;
import emulator.graphics3D.G3DUtils;
import emulator.graphics3D.Recovered_bb82f6304dab;
import emulator.graphics3D.m3g.Recovered_95d12f0a6935;
import emulator.graphics3D.m3g.Recovered_a1688de92317;
import emulator.graphics3D.m3g.Recovered_c7a4b23a7e1a;
import emulator.graphics3D.m3g.Recovered_f553c428da6f;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.Vector;
import javax.microedition.m3g.Appearance;
import javax.microedition.m3g.Background;
import javax.microedition.m3g.Camera;
import javax.microedition.m3g.CompositingMode;
import javax.microedition.m3g.Fog;
import javax.microedition.m3g.Graphics3D;
import javax.microedition.m3g.Group;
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
import org.eclipse.swt.internal.opengl.win32.PIXELFORMATDESCRIPTOR;
import org.eclipse.swt.internal.opengl.win32.WGL;
import org.eclipse.swt.internal.win32.Recovered_4f9d5b1bcee1;
import org.eclipse.swt.widgets.Canvas;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GLContext;

public final class Recovered_886b34ffba2f {
   private static Recovered_886b34ffba2f __f_a_7904185c6c9e;
   private boolean __f_a_bbeebd879e1d;
   private int __f_a_a83dd0ccbffe;
   private int __f_b_a83dd0ccbffe;
   private float __f_a_f67ab10ad4e4;
   private float __f_b_f67ab10ad4e4;
   private static int __f_c_a83dd0ccbffe;
   private static int __f_d_a83dd0ccbffe;
   private static PIXELFORMATDESCRIPTOR __f_a_2249ecb52290;
   private static Camera __f_a_23ebd5e86ddb;
   private static Transform __f_a_761b728e6cdc = new Transform();
   private static Vector __f_a_9710203407b8 = new Vector();
   private static Vector __f_b_9710203407b8 = new Vector();

   private Recovered_886b34ffba2f() {
      __f_a_7904185c6c9e = this;
      this.__f_a_f67ab10ad4e4 = 0.0F;
      this.__f_b_f67ab10ad4e4 = 1.0F;
   }

   public static Recovered_886b34ffba2f __m_a_b499dce5be7b() {
      if (__f_a_7904185c6c9e == null) {
         __f_a_7904185c6c9e = new Recovered_886b34ffba2f();
      }

      return __f_a_7904185c6c9e;
   }

   public final void __m_a_f633c984d8bb(boolean var1) {
      this.__f_a_bbeebd879e1d = var1;
   }

   public final void __m_a_df16004b03da(int var1, int var2) {
      this.__f_a_a83dd0ccbffe = var1;
      this.__f_b_a83dd0ccbffe = var2;
   }

   private void __m_f_da8c82d5d403() {
      GL11.glViewport(0, 0, this.__f_a_a83dd0ccbffe, this.__f_b_a83dd0ccbffe);
      GL11.glScissor(0, 0, this.__f_a_a83dd0ccbffe, this.__f_b_a83dd0ccbffe);
   }

   private void __m_g_da8c82d5d403() {
      GL11.glDepthRange((double)this.__f_a_f67ab10ad4e4, (double)this.__f_b_f67ab10ad4e4);
   }

   public final void __m_a_e990ca5718c9(Background var1) {
      this.__m_f_da8c82d5d403();
      this.__m_g_da8c82d5d403();
      GL11.glClearDepth(1.0);
      GL11.glDepthMask(true);
      GL11.glColorMask(true, true, true, true);
      int var10000 = var1 != null && !this.__f_a_bbeebd879e1d ? var1.getColor() : 0;
      int var2 = var10000;
      GL11.glClearColor(
         G3DUtils.__m_a_a9501a711d65(var10000, 16),
         G3DUtils.__m_a_a9501a711d65(var2, 8),
         G3DUtils.__m_a_a9501a711d65(var2, 0),
         G3DUtils.__m_a_a9501a711d65(var2, 24)
      );
      GL11.glClear(16640);
      if (var1 != null && !this.__f_a_bbeebd879e1d) {
         this.__m_b_e990ca5718c9(var1);
      }
   }

   private void __m_b_e990ca5718c9(Background var1) {
      if (var1 != null && var1.getImage() != null && var1.getCropWidth() > 0 && var1.getCropHeight() > 0) {
         GL11.glDisable(2896);
         GL11.glDisable(2912);
         int var2 = var1.getImage().getFormat() == 99 ? 6407 : 6408;
         int var3 = var1.getImage().getWidth();
         int var4 = var1.getImage().getHeight();
         GL11.glMatrixMode(5889);
         GL11.glLoadIdentity();
         GL11.glMatrixMode(5888);
         GL11.glLoadIdentity();
         float var5 = (float)this.__f_a_a83dd0ccbffe;
         float var6 = (float)this.__f_b_a83dd0ccbffe;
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
         ByteBuffer var15 = Recovered_29e4acf1db47.__m_a_2067a6602ded(var1.getImage().getImageData());

         for(int var16 = 0; var16 < var14; ++var16) {
            for(int var17 = 0; var17 < var13; ++var17) {
               GL11.glRasterPos4f(0.0F, 0.0F, 0.0F, 1.0F);
               GL11.glBitmap(0, 0, 0.0F, 0.0F, var11 + (float)var17 * var9, var12 - (float)var16 * var10, var15);
               GL11.glDrawPixels(var3, var4, var2, 5121, var15);
            }
         }

         GL11.glPixelStorei(3314, 0);
      }
   }

   public final void __m_a_2f580d9d9ee0(Node var1, Transform var2) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (!(var1 instanceof Sprite3D) && !(var1 instanceof Mesh) && !(var1 instanceof Group)) {
         throw new IllegalArgumentException();
      } else {
         Recovered_f553c428da6f.__m_b_7e346e95f2e5().__m_a_2f580d9d9ee0(var1, var2 == null ? new Transform() : var2);
         this.__m_h_da8c82d5d403();
      }
   }

   private void __m_h_da8c82d5d403() {
      for(int var1 = 0; var1 < Recovered_f553c428da6f.__m_b_7e346e95f2e5().__m_a_8abf5c68719e(); ++var1) {
         Recovered_a1688de92317 var2;
         if ((var2 = Recovered_f553c428da6f.__m_b_7e346e95f2e5().__m_a_07f819c06857(var1)).__f_a_fc7b74858bab instanceof Mesh) {
            Mesh var3;
            IndexBuffer var4 = (var3 = (Mesh)var2.__f_a_fc7b74858bab).getIndexBuffer(var2.__f_a_a83dd0ccbffe);
            Appearance var5 = var3.getAppearance(var2.__f_a_a83dd0ccbffe);
            if (var4 != null && var5 != null) {
               VertexBuffer var6 = Recovered_95d12f0a6935.__m_b_0f627bd9a055().__m_a_196558f18a0f(var3);
               this.__m_a_b75fa01feabe(var6, var4, var5, var2.__f_a_761b728e6cdc, var3.getScope(), var2.__f_a_f67ab10ad4e4);
            }
         } else {
            this.__m_a_ab6026ac3ed4((Sprite3D)var2.__f_a_fc7b74858bab, var2.__f_a_761b728e6cdc);
         }
      }

      Recovered_f553c428da6f.__m_b_7e346e95f2e5().__m_a_da8c82d5d403();
      Recovered_95d12f0a6935.__m_b_0f627bd9a055().__m_a_da8c82d5d403();
   }

   private void __m_a_b75fa01feabe(VertexBuffer var1, IndexBuffer var2, Appearance var3, Transform var4, int var5, float var6) {
      if ((__f_a_23ebd5e86ddb.getScope() & var5) != 0) {
         this.__m_f_da8c82d5d403();
         this.__m_g_da8c82d5d403();
         __m_i_da8c82d5d403();
         __m_a_81ff0461bacd(__f_a_9710203407b8, __f_b_9710203407b8, var5);
         if (var4 != null) {
            Transform var7;
            (var7 = new Transform()).set(var4);
            var7.transpose();
            GL11.glMultMatrix(Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var7.getImpl().__f_a_06b4556eb205));
         }

         this.__m_a_811218ae2cc0(var3, var6, false);
         this.__m_a_58da8eabf13f(var1, var2, var3, var6);
      }
   }

   private void __m_a_ab6026ac3ed4(Sprite3D var1, Transform var2) {
      Recovered_bb82f6304dab var3 = new Recovered_bb82f6304dab(0.0F, 0.0F, 0.0F, 1.0F);
      Recovered_bb82f6304dab var4 = new Recovered_bb82f6304dab(1.0F, 0.0F, 0.0F, 1.0F);
      Recovered_bb82f6304dab var5 = new Recovered_bb82f6304dab(0.0F, 1.0F, 0.0F, 1.0F);
      Transform var6;
      (var6 = new Transform(__f_a_761b728e6cdc)).postMultiply(var2);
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
      __f_a_23ebd5e86ddb.getProjection(var10);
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
            var15 = var8.__m_a_bc607678b670() * (float)this.__f_a_a83dd0ccbffe * 0.5F;
            var16 = var9.__m_a_bc607678b670() * (float)this.__f_b_a83dd0ccbffe * 0.5F;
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
                     (float)this.__f_a_a83dd0ccbffe / ((float)this.__f_a_a83dd0ccbffe + var19),
                     (float)this.__f_b_a83dd0ccbffe / ((float)this.__f_b_a83dd0ccbffe + var20),
                     1.0F
                  );
               var22.postMultiply(var10);
               var10.set(var22);
               int var23 = (int)(0.0F - var19 / 2.0F);
               int var24 = (int)(0.0F - var20 / 2.0F);
               int var25 = (int)((float)this.__f_a_a83dd0ccbffe + var19);
               int var26 = (int)((float)this.__f_b_a83dd0ccbffe + var20);
               var10.transpose();
               var6.transpose();
               GL11.glViewport(var23, -var24, var25, var26);
               GL11.glMatrixMode(5889);
               GL11.glLoadMatrix(Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var10.getImpl().__f_a_06b4556eb205));
               GL11.glMatrixMode(5888);
               GL11.glLoadMatrix(Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var6.getImpl().__f_a_06b4556eb205));
               GL11.glDisable(2896);
               var27 = Recovered_29e4acf1db47.__m_a_2067a6602ded(var1.getImage().getImageData());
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

   private static PIXELFORMATDESCRIPTOR __m_a_f1bb5d00f14f() {
      if (__f_a_2249ecb52290 == null) {
         __f_a_2249ecb52290 = new PIXELFORMATDESCRIPTOR();
         __f_a_2249ecb52290.nSize = 40;
         __f_a_2249ecb52290.nVersion = 1;
         __f_a_2249ecb52290.dwFlags = 37;
         __f_a_2249ecb52290.iPixelType = 0;
         __f_a_2249ecb52290.cColorBits = (byte)Emulator.getEmulator().getScreenDepth();
         __f_a_2249ecb52290.iLayerType = 0;
         __f_a_2249ecb52290.cDepthBits = 24;
      }

      return __f_a_2249ecb52290;
   }

   public final boolean __m_a_9df804aab8fa(Canvas var1) {
      __f_c_a83dd0ccbffe = var1.handle;
      int var2;
      int var3;
      if ((var3 = WGL.ChoosePixelFormat(var2 = Recovered_4f9d5b1bcee1.GetDC(__f_c_a83dd0ccbffe), __m_a_f1bb5d00f14f())) != 0
         && WGL.SetPixelFormat(var2, var3, __f_a_2249ecb52290)) {
         __f_d_a83dd0ccbffe = WGL.wglCreateContext(var2);
         if (__f_d_a83dd0ccbffe == 0) {
            Recovered_4f9d5b1bcee1.ReleaseDC(__f_c_a83dd0ccbffe, var2);
            Emulator.getEmulator().getLogStream().println("wglCreateContext() error!!");
            return false;
         } else {
            Recovered_4f9d5b1bcee1.ReleaseDC(__f_c_a83dd0ccbffe, var2);
            this.__m_a_da8c82d5d403();

            try {
               GLContext.useContext(var1);
            } catch (Exception var5) {
               Emulator.getEmulator().getLogStream().println("useContext() error!!");
               return false;
            }

            GL11.glEnable(3089);
            GL11.glEnable(2977);
            GL11.glPixelStorei(3317, 1);
            GL11.glEnable(2832);
            GL11.glEnable(2848);
            GL11.glEnable(2881);
            GL11.glEnable(3024);
            return true;
         }
      } else {
         Recovered_4f9d5b1bcee1.ReleaseDC(__f_c_a83dd0ccbffe, var2);
         Emulator.getEmulator().getLogStream().println("SetPixelFormat() error!!");
         return false;
      }
   }

   public final void __m_a_da8c82d5d403() {
      if (!__m_a_aae029aa0a82()) {
         int var1;
         WGL.wglMakeCurrent(var1 = Recovered_4f9d5b1bcee1.GetDC(__f_c_a83dd0ccbffe), __f_d_a83dd0ccbffe);
         Recovered_4f9d5b1bcee1.ReleaseDC(__f_c_a83dd0ccbffe, var1);
      }
   }

   public static boolean __m_a_aae029aa0a82() {
      boolean var0 = false;
      int var1 = Recovered_4f9d5b1bcee1.GetDC(__f_c_a83dd0ccbffe);
      var0 = WGL.wglGetCurrentContext() == var1;
      Recovered_4f9d5b1bcee1.ReleaseDC(__f_c_a83dd0ccbffe, var1);
      return var0;
   }

   public static void __m_b_da8c82d5d403() {
      int var0;
      WGL.SwapBuffers(var0 = Recovered_4f9d5b1bcee1.GetDC(__f_c_a83dd0ccbffe));
      Recovered_4f9d5b1bcee1.ReleaseDC(__f_c_a83dd0ccbffe, var0);
   }

   public static void __m_c_da8c82d5d403() {
      try {
         GLContext.useContext(null);
      } catch (Exception var1) {
      }

      WGL.wglDeleteContext(__f_d_a83dd0ccbffe);
   }

   public static void __m_a_b40c22b005ab(Camera var0, Transform var1) {
      if (var1 != null) {
         __f_a_761b728e6cdc.set(var1);
         __f_a_761b728e6cdc.getImpl().__m_c_da8c82d5d403();
      } else {
         __f_a_761b728e6cdc.setIdentity();
      }

      __f_a_23ebd5e86ddb = var0;
   }

   public static int __m_a_30104f2cc6f5(Light var0, Transform var1) {
      if (var0 == null) {
         throw new NullPointerException();
      } else {
         __f_a_9710203407b8.add(var0);
         if (var1 == null) {
            __f_b_9710203407b8.add(new Transform());
         } else {
            __f_b_9710203407b8.add(new Transform(var1));
         }

         return __f_a_9710203407b8.size();
      }
   }

   public static void __m_d_da8c82d5d403() {
      __f_a_9710203407b8.clear();
      __f_b_9710203407b8.clear();
   }

   public final void __m_a_25a86e60d6e3(World var1) {
      __m_d_da8c82d5d403();
      this.__m_a_3261e90f55c4(var1, var1);
   }

   private void __m_a_3261e90f55c4(World var1, Group var2) {
      Transform var4 = new Transform();

      for(int var5 = 0; var5 < var2.getChildCount(); ++var5) {
         Node var3;
         if ((var3 = var2.getChild(var5)) instanceof Light && var3.getTransformTo(var1, var4)) {
            __f_a_9710203407b8.add(var3);
            __f_b_9710203407b8.add(new Transform(var4));
         } else if (var3 instanceof Group) {
            this.__m_a_3261e90f55c4(var1, (Group)var3);
         }
      }
   }

   private void __m_a_811218ae2cc0(Appearance var1, float var2, boolean var3) {
      if (!var3) {
         this.__m_a_db42344df2c3(var1.getPolygonMode());
      }

      this.__m_a_60ea1445ea58(var1.getCompositingMode());
      if (!var3) {
         __m_a_3d34d7df34f6(var1.getMaterial(), var2);
      }

      this.__m_a_0dfe0861eaa7(var1.getFog());
   }

   private void __m_a_db42344df2c3(PolygonMode var1) {
      if (var1 == null) {
         var1 = new PolygonMode();
      }

      GL11.glPolygonMode(1032, this.__f_a_bbeebd879e1d ? 6913 : 6914);
      int var2;
      if ((var2 = var1.getCulling()) == 162) {
         GL11.glDisable(2884);
      } else {
         GL11.glEnable(2884);
         GL11.glCullFace(var2 == 161 ? 1028 : 1029);
      }

      GL11.glShadeModel(var1.getShading() == 164 ? 7424 : 7425);
      GL11.glFrontFace(var1.getWinding() == 169 ? 2304 : 2305);
      GL11.glLightModelf(2898, var1.isTwoSidedLightingEnabled() ? 1.0F : 0.0F);
      GL11.glLightModelf(2897, var1.isLocalCameraLightingEnabled() ? 1.0F : 0.0F);
      GL11.glHint(3152, var1.isPerspectiveCorrectionEnabled() ? 4354 : 4353);
   }

   private void __m_a_60ea1445ea58(CompositingMode var1) {
      if (var1 == null) {
         var1 = new CompositingMode();
      }

      GL11.glEnable(2929);
      GL11.glDepthMask(var1.isDepthWriteEnabled());
      GL11.glDepthFunc(var1.isDepthTestEnabled() ? 515 : 519);
      GL11.glColorMask(var1.isColorWriteEnabled(), var1.isColorWriteEnabled(), var1.isColorWriteEnabled(), var1.isAlphaWriteEnabled());
      GL11.glAlphaFunc(518, var1.getAlphaThreshold());
      if (var1.getAlphaThreshold() == 0.0F) {
         GL11.glDisable(3008);
      } else {
         GL11.glEnable(3008);
      }

      if (var1.getBlending() == 68) {
         GL11.glDisable(3042);
      } else {
         label47: {
            short var10000;
            short var10001;
            label46: {
               GL11.glEnable(3042);
               switch(var1.getBlending()) {
                  case 64:
                     var10000 = 770;
                     var10001 = 771;
                     break label46;
                  case 65:
                     var10000 = 770;
                     var10001 = 1;
                     break label46;
                  case 66:
                     var10000 = 774;
                     break;
                  case 67:
                     var10000 = 774;
                     var10001 = 768;
                     break label46;
                  case 68:
                     var10000 = 1;
                     break;
                  default:
                     break label47;
               }

               var10001 = 0;
            }

            GL11.glBlendFunc(var10000, var10001);
         }
      }

      GL11.glPolygonOffset(var1.getDepthOffsetFactor(), var1.getDepthOffsetUnits());
      if (var1.getDepthOffsetFactor() == 0.0F && var1.getDepthOffsetUnits() == 0.0F) {
         GL11.glDisable(this.__f_a_bbeebd879e1d ? 10754 : '耷');
      } else {
         GL11.glEnable(this.__f_a_bbeebd879e1d ? 10754 : '耷');
      }
   }

   private static void __m_a_3d34d7df34f6(Material var0, float var1) {
      short var10000;
      if (var0 != null) {
         GL11.glEnable(2896);
         float[] var2;
         G3DUtils.__m_a_2f91e6bebb93(var2 = new float[4], var0.getColor(1024));
         GL11.glMaterial(1032, 4608, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var2));
         G3DUtils.__m_a_2f91e6bebb93(var2, var0.getColor(2048));
         var2[3] *= var1;
         GL11.glMaterial(1032, 4609, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var2));
         G3DUtils.__m_a_2f91e6bebb93(var2, var0.getColor(4096));
         GL11.glMaterial(1032, 5632, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var2));
         G3DUtils.__m_a_2f91e6bebb93(var2, var0.getColor(8192));
         GL11.glMaterial(1032, 4610, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var2));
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

   private void __m_a_0dfe0861eaa7(Fog var1) {
      if (var1 != null && !this.__f_a_bbeebd879e1d) {
         GL11.glEnable(2912);
         GL11.glFogi(2917, var1.getMode() == 81 ? 9729 : 2048);
         float[] var2;
         G3DUtils.__m_a_2f91e6bebb93(var2 = new float[4], var1.getColor());
         var2[3] = 1.0F;
         GL11.glFog(2918, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var2));
         GL11.glFogf(2915, var1.getNearDistance());
         GL11.glFogf(2916, var1.getFarDistance());
         GL11.glFogf(2914, var1.getDensity());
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
         int var10000;
         boolean var10001;
         byte var10002;
         ByteBuffer var10003;
         if (var5.getComponentType() == 1) {
            byte[] var26 = new byte[var5.getComponentCount() * var5.getVertexCount()];
            var5.get(0, var5.getVertexCount(), var26);
            var10000 = var4 == 1.0F ? var5.getComponentCount() : 4;
            var10001 = true;
            var10002 = 0;
            var10003 = Recovered_29e4acf1db47.__m_a_42dd36534487(var26, var4, var5.getVertexCount());
         } else {
            short[] var27 = new short[var5.getComponentCount() * var5.getVertexCount()];
            var5.get(0, var5.getVertexCount(), var27);
            var10000 = var4 == 1.0F ? var5.getComponentCount() : 4;
            var10001 = true;
            var10002 = 0;
            var10003 = Recovered_29e4acf1db47.__m_a_d0251e61fa6a(var27, var4, var5.getVertexCount());
         }

         GL11.glColorPointer(var10000, var10001, var10002, var10003);
      }

      if ((var5 = var1.getNormals()) != null && var3.getMaterial() != null) {
         GL11.glEnableClientState(32885);
         if (var5.getComponentType() == 1) {
            byte[] var28 = new byte[var5.getComponentCount() * var5.getVertexCount()];
            var5.get(0, var5.getVertexCount(), var28);
            GL11.glNormalPointer(0, Recovered_29e4acf1db47.__m_a_2067a6602ded(var28));
         } else {
            short[] var29 = new short[var5.getComponentCount() * var5.getVertexCount()];
            var5.get(0, var5.getVertexCount(), var29);
            GL11.glNormalPointer(0, Recovered_29e4acf1db47.__m_a_4c2be8a1b7b4(var29));
         }
      } else {
         GL11.glDisableClientState(32885);
      }

      float[] var30 = new float[4];
      var5 = var1.getPositions(var30);
      GL11.glEnableClientState(32884);
      int var39;
      int var45;
      IntBuffer var48;
      if (var5.getComponentType() == 1) {
         byte[] var7 = new byte[var5.getComponentCount() * var5.getVertexCount()];
         var5.get(0, var5.getVertexCount(), var7);
         var39 = var5.getComponentCount();
         var45 = 0;
         var48 = Recovered_29e4acf1db47.__m_a_3b55497fc9c6(var7);
      } else {
         short[] var31 = new short[var5.getComponentCount() * var5.getVertexCount()];
         var5.get(0, var5.getVertexCount(), var31);
         var39 = var5.getComponentCount();
         var45 = 0;
         var48 = Recovered_29e4acf1db47.__m_a_b08bf3b67466(var31);
      }

      GL11.glVertexPointer(var39, var45, var48);
      GL11.glMatrixMode(5888);
      GL11.glTranslatef(var30[1], var30[2], var30[3]);
      GL11.glScalef(var30[0], var30[0], var30[0]);
      TriangleStripArray var32;
      int var8 = (var32 = (TriangleStripArray)var2).getStripCount();
      if (var3 != null && !this.__f_a_bbeebd879e1d) {
         int var34 = Graphics3D.NumTextureUnits;
         IntBuffer var11;
         GL11.glGenTextures(var11 = BufferUtils.createIntBuffer(Graphics3D.NumTextureUnits));

         for(int var12 = 0; var12 < var34; ++var12) {
            Texture2D var13 = var3.getTexture(var12);
            var30[3] = 0.0F;
            var5 = var1.getTexCoords(var12, var30);
            if (var13 != null && var5 != null) {
               label129: {
                  GL13.glActiveTexture(33984 + var12);
                  GL13.glClientActiveTexture(33984 + var12);
                  GL11.glEnable(3553);
                  GL11.glBindTexture(3553, var11.get(var12));
                  short var40;
                  short var49;
                  switch(var13.getBlending()) {
                     case 224:
                        var40 = 8960;
                        var45 = 8704;
                        var49 = 260;
                        break;
                     case 225:
                        var40 = 8960;
                        var45 = 8704;
                        var49 = 3042;
                        break;
                     case 226:
                        var40 = 8960;
                        var45 = 8704;
                        var49 = 8449;
                        break;
                     case 227:
                        var40 = 8960;
                        var45 = 8704;
                        var49 = 8448;
                        break;
                     case 228:
                        var40 = 8960;
                        var45 = 8704;
                        var49 = 7681;
                        break;
                     default:
                        break label129;
                  }

                  GL11.glTexEnvi(var40, var45, var49);
               }

               Image2D var16;
               short var17;
               label124: {
                  float[] var15;
                  G3DUtils.__m_a_2f91e6bebb93(var15 = new float[4], var13.getBlendColor());
                  var15[3] = 1.0F;
                  GL11.glTexEnv(8960, 8705, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var15));
                  var16 = var13.getImage();
                  var17 = 6407;
                  short var41;
                  switch(var16.getFormat()) {
                     case 96:
                        var41 = 6406;
                        break;
                     case 97:
                        var41 = 6409;
                        break;
                     case 98:
                        var41 = 6410;
                        break;
                     case 99:
                        var41 = 6407;
                        break;
                     case 100:
                        var41 = 6408;
                        break;
                     default:
                        break label124;
                  }

                  var17 = var41;
               }

               short var21;
               short var43;
               label118: {
                  GL11.glTexImage2D(
                     3553, 0, var17, var16.getWidth(), var16.getHeight(), 0, var17, 5121, Recovered_29e4acf1db47.__m_a_2067a6602ded(var16.getImageData())
                  );
                  GL11.glTexParameterf(3553, 10242, var13.getWrappingS() == 240 ? 33071.0F : 10497.0F);
                  GL11.glTexParameterf(3553, 10243, var13.getWrappingT() == 240 ? 33071.0F : 10497.0F);
                  int var18 = var13.getLevelFilter();
                  int var19 = var13.getImageFilter();
                  short var42;
                  if (var18 == 208) {
                     if (var19 == 210) {
                        var21 = 9728;
                        var43 = 9728;
                        break label118;
                     }

                     var42 = 9729;
                  } else if (var18 == 209) {
                     if (var19 == 210) {
                        var21 = 9985;
                        var43 = 9728;
                        break label118;
                     }

                     var42 = 9987;
                  } else {
                     if (var19 == 210) {
                        var21 = 9984;
                        var43 = 9728;
                        break label118;
                     }

                     var42 = 9986;
                  }

                  var21 = var42;
                  var43 = 9729;
               }

               short var20 = var43;
               GL11.glTexParameteri(3553, 10241, var20);
               GL11.glTexParameteri(3553, 10240, var21);
               GL11.glEnableClientState(32888);
               byte var47;
               FloatBuffer var50;
               if (var5.getComponentType() == 1) {
                  byte[] var22 = new byte[var5.getComponentCount() * var5.getVertexCount()];
                  var5.get(0, var5.getVertexCount(), var22);
                  var39 = var5.getComponentCount();
                  var47 = 0;
                  var50 = Recovered_29e4acf1db47.__m_a_bb9eade42140(var22);
               } else {
                  short[] var37 = new short[var5.getComponentCount() * var5.getVertexCount()];
                  var5.get(0, var5.getVertexCount(), var37);
                  var39 = var5.getComponentCount();
                  var47 = 0;
                  var50 = Recovered_29e4acf1db47.__m_a_201b87c57ffe(var37);
               }

               GL11.glTexCoordPointer(var39, var47, var50);
               Transform var38 = new Transform();
               var13.getCompositeTransform(var38);
               var38.transpose();
               GL11.glMatrixMode(5890);
               GL11.glLoadMatrix(Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var38.getImpl().__f_a_06b4556eb205));
               GL11.glTranslatef(var30[1], var30[2], var30[3]);
               GL11.glScalef(var30[0], var30[0], var30[0]);
            }
         }

         for(int var35 = 0; var35 < var8; ++var35) {
            int[] var33 = var32.getIndexStrip(var35);
            GL11.glDrawElements(5, Recovered_29e4acf1db47.__m_a_eb2a94fed0b3(var33));
         }

         for(int var36 = 0; var36 < var34; ++var36) {
            if (GL11.glIsTexture(var11.get(var36))) {
               GL13.glActiveTexture(33984 + var36);
               GL13.glClientActiveTexture(33984 + var36);
               GL11.glDisableClientState(32888);
               GL11.glDisable(3553);
            }
         }

         GL11.glDeleteTextures(var11);
      } else {
         for(int var10 = 0; var10 < var8; ++var10) {
            int[] var9 = var32.getIndexStrip(var10);
            GL11.glDrawElements(5, Recovered_29e4acf1db47.__m_a_eb2a94fed0b3(var9));
         }
      }
   }

   private static void __m_i_da8c82d5d403() {
      if (__f_a_23ebd5e86ddb != null) {
         Transform var0 = new Transform();
         __f_a_23ebd5e86ddb.getProjection(var0);
         var0.transpose();
         GL11.glMatrixMode(5889);
         GL11.glLoadMatrix(Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var0.getImpl().__f_a_06b4556eb205));
         var0.set(__f_a_761b728e6cdc);
         var0.transpose();
         GL11.glMatrixMode(5888);
         GL11.glLoadMatrix(Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var0.getImpl().__f_a_06b4556eb205));
      }
   }

   private static void __m_a_81ff0461bacd(Vector var0, Vector var1, int var2) {
      Transform var4 = new Transform();
      int var5;
      if ((var5 = var0.size()) > 8) {
         var5 = 8;
      }

      for(int var7 = 0; var7 < 8; ++var7) {
         GL11.glDisable(16384 + var7);
      }

      for(int var16 = 0; var16 < var5; ++var16) {
         Light var3;
         if (((var3 = (Light)var0.get(var16)).getScope() & var2) != 0 && Recovered_f553c428da6f.__m_a_7e346e95f2e5().__m_a_b9bce9c906a7(var3)) {
            Transform var8;
            if ((var8 = (Transform)var1.get(var16)) != null) {
               var4.set(var8);
            } else {
               var4.setIdentity();
            }

            var4.transpose();
            GL11.glPushMatrix();
            GL11.glMatrixMode(5888);
            GL11.glMultMatrix(Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var4.getImpl().__f_a_06b4556eb205));
            float[] var9;
            (var9 = new float[4])[3] = 1.0F;
            GL11.glLight(16384 + var16, 4608, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var9));
            GL11.glLight(16384 + var16, 4609, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var9));
            GL11.glLight(16384 + var16, 4610, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var9));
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

            label39: {
               GL11.glLight(var10000, var10001, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var10002));
               GL11.glLight(16384 + var16, 4612, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(Recovered_c7a4b23a7e1a.__f_c_06b4556eb205));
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
                     GL11.glLight(16384 + var16, 4608, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var9));
                     break label39;
                  case 129:
                     GL11.glLight(16384 + var16, 4609, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var9));
                     GL11.glLight(16384 + var16, 4610, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var9));
                     break label39;
                  case 130:
                     GL11.glLight(16384 + var16, 4609, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var9));
                     GL11.glLight(16384 + var16, 4610, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var9));
                     GL11.glLightf(16384 + var16, 4615, var11);
                     GL11.glLightf(16384 + var16, 4616, var12);
                     var10000 = 16384 + var16;
                     var10001 = 4617;
                     var19 = var13;
                     break;
                  case 131:
                     GL11.glLight(16384 + var16, 4609, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var9));
                     GL11.glLight(16384 + var16, 4610, Recovered_29e4acf1db47.__m_a_c55ecb12f59d(var9));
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
                     break label39;
               }

               GL11.glLightf(var10000, var10001, var19);
            }

            GL11.glEnable(16384 + var16);
            GL11.glPopMatrix();
         }
      }
   }

   public final void __m_a_24a796ab4c1a(float var1) {
      this.__m_f_da8c82d5d403();
      this.__m_g_da8c82d5d403();
      __m_i_da8c82d5d403();
      GL11.glPolygonMode(1032, 6914);
      GL11.glDisable(2884);
      GL11.glShadeModel(7425);
      GL11.glFrontFace(2305);
      GL11.glEnable(2929);
      GL11.glDepthFunc(519);
      GL11.glDisable(3008);
      GL11.glDisable(3042);
      GL11.glDisable(32823);
      GL11.glDisable(2896);
      GL11.glDisable(2912);
      GL11.glColor4ub((byte)70, (byte)121, (byte)-80, (byte)-1);
      GL11.glDisableClientState(32886);
      GL11.glDisableClientState(32885);
      float var2 = var1 * 5.0F;
      boolean var3 = true;
      GL11.glMatrixMode(5888);
      GL11.glBegin(7);
      float var10000 = -var2;

      while(true) {
         float var4 = var10000;
         if (!(var10000 < var2)) {
            GL11.glEnd();
            return;
         }

         var10000 = -var2;

         while(true) {
            float var5 = var10000;
            if (!(var10000 < var2)) {
               var3 = !var3;
               var10000 = var4 + var1;
               break;
            }

            if (var3) {
               GL11.glVertex3f(var4, 0.0F, var5);
               GL11.glVertex3f(var4 + var1, 0.0F, var5);
               GL11.glVertex3f(var4 + var1, 0.0F, var5 + var1);
               GL11.glVertex3f(var4, 0.0F, var5 + var1);
            }

            var3 = !var3;
            var10000 = var5 + var1;
         }
      }
   }

   public final void __m_e_da8c82d5d403() {
      this.__m_f_da8c82d5d403();
      this.__m_g_da8c82d5d403();
      __m_i_da8c82d5d403();
      GL11.glPolygonMode(1032, 6914);
      GL11.glDisable(2884);
      GL11.glShadeModel(7425);
      GL11.glFrontFace(2305);
      GL11.glEnable(2929);
      GL11.glDepthFunc(519);
      GL11.glDisable(3008);
      GL11.glDisable(3042);
      GL11.glDisable(32823);
      GL11.glDisable(2896);
      GL11.glDisable(2912);
      GL11.glDisableClientState(32886);
      GL11.glDisableClientState(32885);
      GL11.glMatrixMode(5888);
      GL11.glColor4ub((byte)-1, (byte)0, (byte)0, (byte)-1);
      GL11.glBegin(1);
      GL11.glVertex3f(0.0F, 0.0F, 0.0F);
      GL11.glVertex3f(1.0F, 0.0F, 0.0F);
      GL11.glEnd();
      GL11.glBegin(6);
      GL11.glVertex3f(1.3F, 0.0F, 0.0F);
      GL11.glVertex3f(1.0F, 0.1F, 0.1F);
      GL11.glVertex3f(1.0F, -0.1F, 0.1F);
      GL11.glVertex3f(1.0F, -0.1F, -0.1F);
      GL11.glVertex3f(1.0F, 0.1F, -0.1F);
      GL11.glVertex3f(1.0F, 0.1F, 0.1F);
      GL11.glEnd();
      GL11.glColor4ub((byte)0, (byte)-1, (byte)0, (byte)-1);
      GL11.glBegin(1);
      GL11.glVertex3f(0.0F, 0.0F, 0.0F);
      GL11.glVertex3f(0.0F, 1.0F, 0.0F);
      GL11.glEnd();
      GL11.glBegin(6);
      GL11.glVertex3f(0.0F, 1.3F, 0.0F);
      GL11.glVertex3f(0.1F, 1.0F, 0.1F);
      GL11.glVertex3f(-0.1F, 1.0F, 0.1F);
      GL11.glVertex3f(-0.1F, 1.0F, -0.1F);
      GL11.glVertex3f(0.1F, 1.0F, -0.1F);
      GL11.glVertex3f(0.1F, 1.0F, 0.1F);
      GL11.glEnd();
      GL11.glColor4ub((byte)0, (byte)0, (byte)-1, (byte)-1);
      GL11.glBegin(1);
      GL11.glVertex3f(0.0F, 0.0F, 0.0F);
      GL11.glVertex3f(0.0F, 0.0F, 1.0F);
      GL11.glEnd();
      GL11.glBegin(6);
      GL11.glVertex3f(0.0F, 0.0F, 1.3F);
      GL11.glVertex3f(0.1F, 0.1F, 1.0F);
      GL11.glVertex3f(-0.1F, 0.1F, 1.0F);
      GL11.glVertex3f(-0.1F, -0.1F, 1.0F);
      GL11.glVertex3f(0.1F, -0.1F, 1.0F);
      GL11.glVertex3f(0.1F, 0.1F, 1.0F);
      GL11.glEnd();
   }
}
