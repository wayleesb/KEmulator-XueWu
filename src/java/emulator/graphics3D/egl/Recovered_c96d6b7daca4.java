package emulator.graphics3D.egl;

import java.util.Hashtable;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.opengles.Recovered_e0d66851dd0e;

public final class Recovered_c96d6b7daca4 extends EGLContext {
   private static Hashtable __f_a_95b43b6092b0 = new Hashtable();
   private Recovered_e0d66851dd0e __f_a_a371dd6ceecf = null;
   private Recovered_a1efd8deaf89 __f_a_a1e6c5b19b97 = null;
   private Recovered_d896019fbe77 __f_a_158be63df3f9 = null;
   private Recovered_d896019fbe77 __f_b_158be63df3f9 = null;
   private boolean __f_a_bbeebd879e1d = false;

   private Recovered_c96d6b7daca4(int var1) {
      synchronized(__f_a_95b43b6092b0) {
         __f_a_95b43b6092b0.put(new Integer(var1), this);
      }
   }

   public final Recovered_a1efd8deaf89 __m_a_e49fd1b2178f() {
      return this.__f_a_a1e6c5b19b97;
   }

   public final void __m_a_2cf96a66be98(Recovered_a1efd8deaf89 var1) {
      this.__f_a_a1e6c5b19b97 = var1;
   }

   public final Recovered_d896019fbe77 __m_a_f05c69f9b7ec() {
      return this.__f_a_158be63df3f9;
   }

   public final void __m_a_7fe62f057286(Recovered_d896019fbe77 var1) {
      this.__f_a_158be63df3f9 = var1;
   }

   public final Recovered_d896019fbe77 __m_b_f05c69f9b7ec() {
      return this.__f_b_158be63df3f9;
   }

   public final void __m_b_7fe62f057286(Recovered_d896019fbe77 var1) {
      this.__f_b_158be63df3f9 = var1;
   }

   public final boolean __m_a_aae029aa0a82() {
      return this.__f_a_bbeebd879e1d;
   }

   public static Recovered_c96d6b7daca4 __m_a_50f16ce2be4f(int var0) {
      synchronized(__f_a_95b43b6092b0) {
         Object var2;
         return (var2 = __f_a_95b43b6092b0.get(new Integer(var0))) == null ? new Recovered_c96d6b7daca4(var0) : (Recovered_c96d6b7daca4)var2;
      }
   }

   public final Recovered_e0d66851dd0e getGL() {
      synchronized(this) {
         if (this.__f_a_a371dd6ceecf == null) {
            this.__f_a_a371dd6ceecf = new Recovered_c84ada9a0e44(this);
         }

         return this.__f_a_a371dd6ceecf;
      }
   }
}
