package emulator.graphics3D.m3g;

import java.util.Vector;
import javax.microedition.m3g.Group;
import javax.microedition.m3g.Light;
import javax.microedition.m3g.Node;
import javax.microedition.m3g.Transform;
import javax.microedition.m3g.World;

public final class Recovered_c7a4b23a7e1a {
   public static final float[] __f_a_06b4556eb205 = new float[]{0.0F, 0.0F, 0.0F, 1.0F};
   public static final float[] __f_b_06b4556eb205 = new float[]{0.0F, 0.0F, 1.0F, 0.0F};
   public static final float[] __f_c_06b4556eb205 = new float[]{0.0F, 0.0F, -1.0F, 0.0F};
   public static Vector __f_a_9710203407b8 = new Vector();
   public static Vector __f_b_9710203407b8 = new Vector();

   public static void __m_a_25a86e60d6e3(World var0) {
      __m_a_da8c82d5d403();
      __m_a_3261e90f55c4(var0, var0);
   }

   private static void __m_a_3261e90f55c4(World var0, Group var1) {
      Transform var3 = new Transform();

      for(int var4 = 0; var4 < var1.getChildCount(); ++var4) {
         Node var2;
         if ((var2 = var1.getChild(var4)) instanceof Light && var2.getTransformTo(var0, var3)) {
            __f_a_9710203407b8.add(var2);
            __f_b_9710203407b8.add(new Transform(var3));
         } else if (var2 instanceof Group) {
            __m_a_3261e90f55c4(var0, (Group)var2);
         }
      }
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

   public static void __m_a_859b70eb5eeb(int var0, Light var1, Transform var2) {
      if (var0 >= 0 && var0 < __m_a_8abf5c68719e()) {
         __f_a_9710203407b8.set(var0, var1);
         if (var2 == null) {
            __f_b_9710203407b8.set(var0, new Transform());
         } else {
            __f_b_9710203407b8.set(var0, new Transform(var2));
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public static void __m_a_da8c82d5d403() {
      __f_a_9710203407b8.clear();
      __f_b_9710203407b8.clear();
   }

   public static int __m_a_8abf5c68719e() {
      return __f_a_9710203407b8.size();
   }

   public static Light __m_a_648528ec73ee(int var0, Transform var1) {
      if (var0 >= 0 && var0 < __m_a_8abf5c68719e()) {
         if (var1 != null) {
            if (__f_b_9710203407b8.get(var0) == null) {
               var1.setIdentity();
            } else {
               var1.set((Transform)__f_b_9710203407b8.get(var0));
            }
         }

         return (Light)__f_a_9710203407b8.get(var0);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }
}
