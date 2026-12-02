package emulator.graphics3D.egl;

import emulator.graphics3D.lwjgl.Recovered_6833f7260d29;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.Background;
import javax.microedition.m3g.Image2D;
import org.lwjgl.opengl.GL11;

public class Recovered_4c62f3a1f32a implements EGL10 {
   static Recovered_4c62f3a1f32a __f_a_6af24f343698;
   static Recovered_6833f7260d29 __f_a_e2a1a5b3e657;

   public static Recovered_4c62f3a1f32a __m_a_2faae9efc6d3() {
      if (__f_a_6af24f343698 == null) {
         __f_a_6af24f343698 = new Recovered_6b94f174862c();
         __f_a_e2a1a5b3e657 = Recovered_6833f7260d29.__m_a_32dfcb721af5();
      }

      return __f_a_6af24f343698;
   }

   public boolean eglChooseConfig(EGLDisplay var1, int[] var2, EGLConfig[] var3, int var4, int[] var5) {
      if (var1 == null) {
         throw new IllegalArgumentException("display == null");
      } else if (var3 != null && var3.length < var4) {
         throw new IllegalArgumentException("configs != null && configs.length < config_size");
      } else if (!__m_a_dd1a836a9e49(var2)) {
         throw new IllegalArgumentException("attrib_list not terminated with EGL.EGL_NONE");
      } else if (var5 != null && var5.length < 1) {
         throw new IllegalArgumentException("num_config != null && num_config.length < 1");
      } else {
         var5[0] = Recovered_b86b15191792.__m_a_ac1b0cbee7eb(var3);
         return true;
      }
   }

   public boolean eglCopyBuffers(EGLDisplay var1, EGLSurface var2, Object var3) {
      return false;
   }

   public EGLContext eglCreateContext(EGLDisplay var1, EGLConfig var2, EGLContext var3, int[] var4) {
      if (var1 == null) {
         throw new IllegalArgumentException("display == null");
      } else if (var2 == null) {
         throw new IllegalArgumentException("config == null");
      } else if (var3 == null) {
         throw new IllegalArgumentException("share_context == null");
      } else if (!__m_a_dd1a836a9e49(var4)) {
         throw new IllegalArgumentException("attrib_list not terminated with EGL.EGL_NONE");
      } else {
         return Recovered_c96d6b7daca4.__m_a_50f16ce2be4f(1);
      }
   }

   public EGLSurface eglCreatePbufferSurface(EGLDisplay var1, EGLConfig var2, int[] var3) {
      if (var1 == null) {
         throw new IllegalArgumentException("display == null");
      } else if (var2 == null) {
         throw new IllegalArgumentException("config == null");
      } else if (!__m_a_dd1a836a9e49(var3)) {
         throw new IllegalArgumentException("attrib_list not terminated with EGL.EGL_NONE");
      } else {
         int var4 = 0;
         int var5 = 0;
         if (var3 != null) {
            for(int var6 = 0; var6 < var3.length; var6 += 2) {
               if (var3[var6] == 12375) {
                  var4 = var3[var6 + 1];
               } else if (var3[var6] == 12374) {
                  var5 = var3[var6 + 1];
               }
            }
         }

         Recovered_d896019fbe77 var8 = Recovered_d896019fbe77.__m_a_b36a99833794(3, var4, var5);
         Image var7 = Image.createImage(var4, var5);
         var8.__m_a_785f49132a38(var7.getGraphics());
         return var8;
      }
   }

   public EGLSurface eglCreatePixmapSurface(EGLDisplay var1, EGLConfig var2, Object var3, int[] var4) {
      if (var1 == null) {
         throw new IllegalArgumentException("display == null");
      } else if (var2 == null) {
         throw new IllegalArgumentException("config == null");
      } else if (!__m_a_dd1a836a9e49(var4)) {
         throw new IllegalArgumentException("attrib_list not terminated with EGL.EGL_NONE");
      } else if (var3 == null) {
         throw new IllegalArgumentException("pixmap == null");
      } else if (!(var3 instanceof Graphics)) {
         throw new IllegalArgumentException("pixmap is not a Graphics instance");
      } else {
         Graphics var5;
         int var6 = (var5 = (Graphics)var3).getImage().getWidth();
         int var7 = var5.getImage().getHeight();
         Recovered_d896019fbe77 var8;
         (var8 = Recovered_d896019fbe77.__m_a_b36a99833794(2, var6, var7)).__m_a_785f49132a38(var5);
         return var8;
      }
   }

   public EGLSurface eglCreateWindowSurface(EGLDisplay var1, EGLConfig var2, Object var3, int[] var4) {
      if (var1 == null) {
         throw new IllegalArgumentException("display == null");
      } else if (var2 == null) {
         throw new IllegalArgumentException("config == null");
      } else if (!__m_a_dd1a836a9e49(var4)) {
         throw new IllegalArgumentException("attrib_list not terminated with EGL.EGL_NONE");
      } else if (!(var3 instanceof Graphics)) {
         throw new IllegalArgumentException("win is not a Canvas, GameCanvas, EGLCanvas, or Graphics");
      } else {
         Graphics var5;
         int var6 = (var5 = (Graphics)var3).getImage().getWidth();
         int var7 = var5.getImage().getHeight();
         Recovered_d896019fbe77 var8;
         (var8 = Recovered_d896019fbe77.__m_a_b36a99833794(1, var6, var7)).__m_a_785f49132a38(var5);
         return var8;
      }
   }

   public boolean eglDestroyContext(EGLDisplay var1, EGLContext var2) {
      return false;
   }

   public boolean eglDestroySurface(EGLDisplay var1, EGLSurface var2) {
      return false;
   }

   public boolean eglGetConfigAttrib(EGLDisplay var1, EGLConfig var2, int var3, int[] var4) {
      return false;
   }

   public boolean eglGetConfigs(EGLDisplay var1, EGLConfig[] var2, int var3, int[] var4) {
      if (var1 == null) {
         throw new IllegalArgumentException("display == null");
      } else if (var2 != null && var2.length < var3) {
         throw new IllegalArgumentException("configs != null && configs.length < config_size");
      } else if (var4 != null && var4.length < 1) {
         throw new IllegalArgumentException("num_config != null && num_config.length < 1");
      } else {
         var4[0] = Recovered_b86b15191792.__m_a_ac1b0cbee7eb(var2);
         return true;
      }
   }

   public EGLContext eglGetCurrentContext() {
      Thread var1 = Thread.currentThread();
      Object var2;
      return (var2 = Recovered_d01ba488d486.__f_a_95b43b6092b0.get(var1)) == null ? EGL10.EGL_NO_CONTEXT : (EGLContext)var2;
   }

   public EGLDisplay eglGetCurrentDisplay() {
      Recovered_c96d6b7daca4 var1;
      return (EGLDisplay)((var1 = (Recovered_c96d6b7daca4)this.eglGetCurrentContext()) != EGL10.EGL_NO_CONTEXT
         ? var1.__m_a_e49fd1b2178f()
         : EGL10.EGL_NO_DISPLAY);
   }

   public EGLSurface eglGetCurrentSurface(int var1) {
      if (var1 != 12378 && var1 != 12377) {
         throw new IllegalArgumentException("readdraw not one of EGL.EGL_READ or EGL.EGL_DRAW");
      } else {
         Recovered_c96d6b7daca4 var2;
         if ((var2 = (Recovered_c96d6b7daca4)this.eglGetCurrentContext()) != EGL10.EGL_NO_CONTEXT) {
            return var1 == 12378 ? var2.__m_b_f05c69f9b7ec() : var2.__m_a_f05c69f9b7ec();
         } else {
            return EGL10.EGL_NO_SURFACE;
         }
      }
   }

   public EGLDisplay eglGetDisplay(Object var1) {
      if (var1 == EGL10.EGL_DEFAULT_DISPLAY) {
         return Recovered_a1efd8deaf89.__m_a_cf2c76ecd71e(1);
      } else {
         throw new IllegalArgumentException("display != EGL.EGL_DEFAULT_DISPLAY");
      }
   }

   public int eglGetError() {
      return 0;
   }

   public boolean eglInitialize(EGLDisplay var1, int[] var2) {
      if (var1 == null) {
         throw new IllegalArgumentException("display == null");
      } else if (var2 != null && var2.length < 2) {
         throw new IllegalArgumentException("major_minor != null && major_minor.length < 2");
      } else {
         Recovered_b86b15191792.__m_a_ed72944e01ce(1);
         Recovered_b86b15191792.__m_a_ed72944e01ce(2);
         Recovered_b86b15191792.__m_a_ed72944e01ce(3);
         if (var2 != null) {
            var2[0] = 1;
            var2[1] = 1;
         }

         return true;
      }
   }

   public boolean eglMakeCurrent(EGLDisplay var1, EGLSurface var2, EGLSurface var3, EGLContext var4) {
      if (var1 == null) {
         throw new IllegalArgumentException("display == null");
      } else if (var2 == null) {
         throw new IllegalArgumentException("draw == null (perhaps you meant EGL.EGL_NO_SURFACE)");
      } else if (var3 == null) {
         throw new IllegalArgumentException("read == null (perhaps you meant EGL.EGL_NO_SURFACE)");
      } else if (var4 == null) {
         throw new IllegalArgumentException("context == null (perhaps you meant EGL.EGL_NO_CONTEXT)");
      } else {
         Thread var5 = Thread.currentThread();
         if (var4 == EGL10.EGL_NO_CONTEXT) {
            Object var6;
            if ((var6 = Recovered_d01ba488d486.__f_a_95b43b6092b0.get(var5)) != null) {
               Recovered_c96d6b7daca4 var7;
               if ((var7 = (Recovered_c96d6b7daca4)var6).__m_a_aae029aa0a82()) {
                  this.eglDestroyContext(var7.__m_a_e49fd1b2178f(), var7);
               }

               var7.__m_a_2cf96a66be98(null);
               var7.__m_a_7fe62f057286(null);
               var7.__m_b_7fe62f057286(null);
               Recovered_d01ba488d486.__f_b_95b43b6092b0.remove(var7);
               Recovered_d01ba488d486.__f_c_95b43b6092b0.remove(var7);
               Recovered_d01ba488d486.__f_e_95b43b6092b0.remove(var7);
               Recovered_d01ba488d486.__f_d_95b43b6092b0.remove(var7);
               Recovered_d01ba488d486.__f_a_95b43b6092b0.remove(var5);
               __f_a_e2a1a5b3e657.releaseTarget();
            }
         } else {
            Recovered_c96d6b7daca4 var8;
            (var8 = (Recovered_c96d6b7daca4)var4).__m_a_2cf96a66be98((Recovered_a1efd8deaf89)var1);
            var8.__m_a_7fe62f057286((Recovered_d896019fbe77)var2);
            var8.__m_b_7fe62f057286((Recovered_d896019fbe77)var3);
            Recovered_d01ba488d486.__f_b_95b43b6092b0.put(var8, var5);
            Recovered_d01ba488d486.__f_c_95b43b6092b0.put(var8, var1);
            Recovered_d01ba488d486.__f_e_95b43b6092b0.put(var8, var2);
            Recovered_d01ba488d486.__f_d_95b43b6092b0.put(var8, var3);
            Recovered_d01ba488d486.__f_a_95b43b6092b0.put(var5, var4);
            __f_a_e2a1a5b3e657.bindTarget(var8.__m_a_f05c69f9b7ec().__m_a_585a2af66f04());
            GL11.glEnable(2884);
         }

         return true;
      }
   }

   public boolean eglQueryContext(EGLDisplay var1, EGLContext var2, int var3, int[] var4) {
      return true;
   }

   public String eglQueryString(EGLDisplay var1, int var2) {
      return null;
   }

   public boolean eglQuerySurface(EGLDisplay var1, EGLSurface var2, int var3, int[] var4) {
      return true;
   }

   public boolean eglSwapBuffers(EGLDisplay var1, EGLSurface var2) {
      try {
         __f_a_e2a1a5b3e657.__m_a_da8c82d5d403();
         return true;
      } catch (Exception var4) {
         return false;
      }
   }

   public boolean eglTerminate(EGLDisplay var1) {
      return true;
   }

   public boolean eglWaitGL() {
      try {
         __f_a_e2a1a5b3e657.__m_a_da8c82d5d403();
         return true;
      } catch (Exception var2) {
         return false;
      }
   }

   public boolean eglWaitNative(int var1, Object var2) {
      try {
         Graphics var3 = (Graphics)var2;
         __f_a_e2a1a5b3e657.setViewport(var3.getClipX(), var3.getClipY(), var3.getClipWidth(), var3.getClipHeight());
         Background var4;
         (var4 = new Background()).setColor(Recovered_d01ba488d486.__f_b_a83dd0ccbffe);
         Image2D var5 = new Image2D(99, new Image(var3.getImage()));
         var4.setImage(var5);
         var4.setCrop(var3.getClipX(), var3.getClipY(), var3.getClipWidth(), var3.getClipHeight());
         __f_a_e2a1a5b3e657.clearBackgound(var4);
         if (Recovered_d01ba488d486.__f_a_bbeebd879e1d) {
            GL11.glEnable(2896);
         } else {
            GL11.glDisable(2896);
         }

         if (Recovered_d01ba488d486.__f_b_bbeebd879e1d) {
            GL11.glEnable(2912);
         } else {
            GL11.glDisable(2912);
         }

         GL11.glMatrixMode(Recovered_d01ba488d486.__f_a_a83dd0ccbffe);
         return true;
      } catch (Exception var6) {
         return false;
      }
   }

   static boolean __m_a_dd1a836a9e49(int[] var0) {
      if (var0 == null) {
         return true;
      } else {
         for(int var1 = 0; var1 < var0.length; var1 += 2) {
            if (var0[var1] == 12344) {
               return true;
            }
         }

         return false;
      }
   }
}
