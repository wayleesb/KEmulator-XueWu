package javax.microedition.khronos.egl;

public interface EGL11 extends EGL10 {
   int EGL_CONTEXT_LOST = 12302;
   int EGL_BIND_TO_TEXTURE_RGB = 12345;
   int EGL_BIND_TO_TEXTURE_RGBA = 12346;
   int EGL_MIN_SWAP_INTERVAL = 12347;
   int EGL_MAX_SWAP_INTERVAL = 12348;
   int EGL_NO_TEXTURE = 12380;
   int EGL_TEXTURE_RGB = 12381;
   int EGL_TEXTURE_RGBA = 12382;
   int EGL_TEXTURE_2D = 12383;
   int EGL_TEXTURE_FORMAT = 12416;
   int EGL_TEXTURE_TARGET = 12417;
   int EGL_MIPMAP_TEXTURE = 12418;
   int EGL_MIPMAP_LEVEL = 12419;
   int EGL_BACK_BUFFER = 12420;

   boolean eglSurfaceAttrib(EGLDisplay var1, EGLSurface var2, int var3, int var4);

   boolean eglBindTexImage(EGLDisplay var1, EGLSurface var2, int var3);

   boolean eglReleaseTexImage(EGLDisplay var1, EGLSurface var2, int var3);

   boolean eglSwapInterval(EGLDisplay var1, int var2);
}
