package javax.microedition.khronos.egl;

import emulator.graphics3D.egl.Recovered_4c62f3a1f32a;
import javax.microedition.khronos.opengles.Recovered_e0d66851dd0e;

public abstract class EGLContext {
   public static synchronized EGL getEGL() {
      return Recovered_4c62f3a1f32a.__m_a_2faae9efc6d3();
   }

   public abstract Recovered_e0d66851dd0e getGL();
}
