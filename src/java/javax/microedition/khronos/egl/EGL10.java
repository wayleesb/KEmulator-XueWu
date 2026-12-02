package javax.microedition.khronos.egl;

import emulator.graphics3D.egl.Recovered_a1efd8deaf89;
import emulator.graphics3D.egl.Recovered_c96d6b7daca4;
import emulator.graphics3D.egl.Recovered_d896019fbe77;

public interface EGL10 extends EGL {
   Object EGL_DEFAULT_DISPLAY = new Object();
   EGLContext EGL_NO_CONTEXT = Recovered_c96d6b7daca4.__m_a_50f16ce2be4f(0);
   EGLDisplay EGL_NO_DISPLAY = Recovered_a1efd8deaf89.__m_a_cf2c76ecd71e(0);
   EGLSurface EGL_NO_SURFACE = Recovered_d896019fbe77.__m_a_ea14973c4ef8(0);
   int EGL_FALSE = 0;
   int EGL_TRUE = 1;
   int EGL_SUCCESS = 12288;
   int EGL_NOT_INITIALIZED = 12289;
   int EGL_BAD_ACCESS = 12290;
   int EGL_BAD_ALLOC = 12291;
   int EGL_BAD_ATTRIBUTE = 12292;
   int EGL_BAD_CONFIG = 12293;
   int EGL_BAD_CONTEXT = 12294;
   int EGL_BAD_CURRENT_SURFACE = 12295;
   int EGL_BAD_DISPLAY = 12296;
   int EGL_BAD_MATCH = 12297;
   int EGL_BAD_NATIVE_PIXMAP = 12298;
   int EGL_BAD_NATIVE_WINDOW = 12299;
   int EGL_BAD_PARAMETER = 12300;
   int EGL_BAD_SURFACE = 12301;
   int EGL_BUFFER_SIZE = 12320;
   int EGL_ALPHA_SIZE = 12321;
   int EGL_BLUE_SIZE = 12322;
   int EGL_GREEN_SIZE = 12323;
   int EGL_RED_SIZE = 12324;
   int EGL_DEPTH_SIZE = 12325;
   int EGL_STENCIL_SIZE = 12326;
   int EGL_CONFIG_CAVEAT = 12327;
   int EGL_CONFIG_ID = 12328;
   int EGL_LEVEL = 12329;
   int EGL_MAX_PBUFFER_HEIGHT = 12330;
   int EGL_MAX_PBUFFER_PIXELS = 12331;
   int EGL_MAX_PBUFFER_WIDTH = 12332;
   int EGL_NATIVE_RENDERABLE = 12333;
   int EGL_NATIVE_VISUAL_ID = 12334;
   int EGL_NATIVE_VISUAL_TYPE = 12335;
   int EGL_PRESERVED_RESOURCES = 12336;
   int EGL_SAMPLES = 12337;
   int EGL_SAMPLE_BUFFERS = 12338;
   int EGL_SURFACE_TYPE = 12339;
   int EGL_TRANSPARENT_TYPE = 12340;
   int EGL_TRANSPARENT_BLUE_VALUE = 12341;
   int EGL_TRANSPARENT_GREEN_VALUE = 12342;
   int EGL_TRANSPARENT_RED_VALUE = 12343;
   int EGL_NONE = 12344;
   int EGL_DONT_CARE = -1;
   int EGL_PBUFFER_BIT = 1;
   int EGL_PIXMAP_BIT = 2;
   int EGL_WINDOW_BIT = 4;
   int EGL_SLOW_CONFIG = 12368;
   int EGL_NON_CONFORMANT_CONFIG = 12369;
   int EGL_TRANSPARENT_RGB = 12370;
   int EGL_VENDOR = 12371;
   int EGL_VERSION = 12372;
   int EGL_EXTENSIONS = 12373;
   int EGL_HEIGHT = 12374;
   int EGL_WIDTH = 12375;
   int EGL_LARGEST_PBUFFER = 12376;
   int EGL_DRAW = 12377;
   int EGL_READ = 12378;
   int EGL_CORE_NATIVE_ENGINE = 12379;

   int eglGetError();

   EGLDisplay eglGetDisplay(Object var1);

   boolean eglInitialize(EGLDisplay var1, int[] var2);

   boolean eglTerminate(EGLDisplay var1);

   String eglQueryString(EGLDisplay var1, int var2);

   boolean eglGetConfigs(EGLDisplay var1, EGLConfig[] var2, int var3, int[] var4);

   boolean eglChooseConfig(EGLDisplay var1, int[] var2, EGLConfig[] var3, int var4, int[] var5);

   boolean eglGetConfigAttrib(EGLDisplay var1, EGLConfig var2, int var3, int[] var4);

   EGLSurface eglCreateWindowSurface(EGLDisplay var1, EGLConfig var2, Object var3, int[] var4);

   EGLSurface eglCreatePixmapSurface(EGLDisplay var1, EGLConfig var2, Object var3, int[] var4);

   EGLSurface eglCreatePbufferSurface(EGLDisplay var1, EGLConfig var2, int[] var3);

   boolean eglDestroySurface(EGLDisplay var1, EGLSurface var2);

   boolean eglQuerySurface(EGLDisplay var1, EGLSurface var2, int var3, int[] var4);

   EGLContext eglCreateContext(EGLDisplay var1, EGLConfig var2, EGLContext var3, int[] var4);

   boolean eglDestroyContext(EGLDisplay var1, EGLContext var2);

   boolean eglMakeCurrent(EGLDisplay var1, EGLSurface var2, EGLSurface var3, EGLContext var4);

   EGLContext eglGetCurrentContext();

   EGLSurface eglGetCurrentSurface(int var1);

   EGLDisplay eglGetCurrentDisplay();

   boolean eglQueryContext(EGLDisplay var1, EGLContext var2, int var3, int[] var4);

   boolean eglWaitGL();

   boolean eglWaitNative(int var1, Object var2);

   boolean eglSwapBuffers(EGLDisplay var1, EGLSurface var2);

   boolean eglCopyBuffers(EGLDisplay var1, EGLSurface var2, Object var3);
}
