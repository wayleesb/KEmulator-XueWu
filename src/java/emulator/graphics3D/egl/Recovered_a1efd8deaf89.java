package emulator.graphics3D.egl;

import java.util.Hashtable;
import javax.microedition.khronos.egl.EGLDisplay;

public final class Recovered_a1efd8deaf89 extends EGLDisplay {
   private static Hashtable __f_a_95b43b6092b0 = new Hashtable();
   int __f_a_a83dd0ccbffe;

   private Recovered_a1efd8deaf89(int var1) {
      synchronized(__f_a_95b43b6092b0) {
         this.__f_a_a83dd0ccbffe = var1;
         __f_a_95b43b6092b0.put(new Integer(var1), this);
      }
   }

   public static Recovered_a1efd8deaf89 __m_a_cf2c76ecd71e(int var0) {
      synchronized(__f_a_95b43b6092b0) {
         Object var2;
         return (var2 = __f_a_95b43b6092b0.get(new Integer(var0))) == null ? new Recovered_a1efd8deaf89(var0) : (Recovered_a1efd8deaf89)var2;
      }
   }

   public final String toString() {
      return "EGLDisplayImpl[" + this.__f_a_a83dd0ccbffe + "]";
   }
}
