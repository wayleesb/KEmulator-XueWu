package emulator.graphics3D.egl;

import javax.microedition.khronos.egl.EGL11;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;

public final class Recovered_6b94f174862c extends Recovered_4c62f3a1f32a implements EGL11 {
   public final synchronized boolean eglSurfaceAttrib(EGLDisplay var1, EGLSurface var2, int var3, int var4) {
      if (var1 == null) {
         throw new IllegalArgumentException("display == null");
      } else if (var2 == null) {
         throw new IllegalArgumentException("surface == null (perhaps you meant EGL.EGL_NO_SURFACE)");
      } else {
         return true;
      }
   }

   public final synchronized boolean eglBindTexImage(EGLDisplay var1, EGLSurface var2, int var3) {
      if (var1 == null) {
         throw new IllegalArgumentException("display == null");
      } else if (var2 == null) {
         throw new IllegalArgumentException("surface == null (perhaps you meant EGL.EGL_NO_SURFACE)");
      } else {
         return true;
      }
   }

   public final synchronized boolean eglReleaseTexImage(EGLDisplay var1, EGLSurface var2, int var3) {
      if (var1 == null) {
         throw new IllegalArgumentException("display == null");
      } else if (var2 == null) {
         throw new IllegalArgumentException("surface == null (perhaps you meant EGL.EGL_NO_SURFACE)");
      } else {
         return true;
      }
   }

   public final synchronized boolean eglSwapInterval(EGLDisplay var1, int var2) {
      if (var1 == null) {
         throw new IllegalArgumentException("display == null");
      } else {
         return true;
      }
   }
}
