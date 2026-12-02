package emulator.graphics3D.egl;

import java.util.Hashtable;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.lcdui.Graphics;

public final class Recovered_d896019fbe77 extends EGLSurface {
   static final Hashtable __f_a_95b43b6092b0 = new Hashtable();
   private int __f_a_a83dd0ccbffe;
   private Graphics __f_a_50afa7b3ecb3;

   private Recovered_d896019fbe77(int var1, int var2, int var3) {
      synchronized(__f_a_95b43b6092b0) {
         this.__f_a_a83dd0ccbffe = var1;
         __f_a_95b43b6092b0.put(new Integer(var1), this);
      }
   }

   public static Recovered_d896019fbe77 __m_a_b36a99833794(int var0, int var1, int var2) {
      synchronized(__f_a_95b43b6092b0) {
         Object var4;
         return (var4 = __f_a_95b43b6092b0.get(new Integer(var0))) == null ? new Recovered_d896019fbe77(var0, var1, var2) : (Recovered_d896019fbe77)var4;
      }
   }

   public static Recovered_d896019fbe77 __m_a_ea14973c4ef8(int var0) {
      return __m_a_b36a99833794(var0, -1, -1);
   }

   public final String toString() {
      return "EGLSurfaceImpl[" + this.__f_a_a83dd0ccbffe + "]";
   }

   public final void __m_a_785f49132a38(Graphics var1) {
      this.__f_a_50afa7b3ecb3 = var1;
   }

   public final Graphics __m_a_585a2af66f04() {
      return this.__f_a_50afa7b3ecb3;
   }
}
