package emulator.graphics3D.egl;

import java.util.Hashtable;
import javax.microedition.khronos.egl.EGLConfig;

public final class Recovered_b86b15191792 extends EGLConfig {
   private static Hashtable __f_a_95b43b6092b0 = new Hashtable();
   int __f_a_a83dd0ccbffe;

   private Recovered_b86b15191792(int var1) {
      synchronized(__f_a_95b43b6092b0) {
         this.__f_a_a83dd0ccbffe = var1;
         __f_a_95b43b6092b0.put(new Integer(var1), this);
      }
   }

   public static Recovered_b86b15191792 __m_a_ed72944e01ce(int var0) {
      synchronized(__f_a_95b43b6092b0) {
         Object var2;
         return (var2 = __f_a_95b43b6092b0.get(new Integer(var0))) == null ? new Recovered_b86b15191792(var0) : (Recovered_b86b15191792)var2;
      }
   }

   public static int __m_a_ac1b0cbee7eb(EGLConfig[] var0) {
      if (var0 != null) {
         __f_a_95b43b6092b0.values().toArray(var0);
      }

      return __f_a_95b43b6092b0.values().size();
   }

   public final String toString() {
      return "EGLConfigImpl[" + this.__f_a_a83dd0ccbffe + "]";
   }
}
