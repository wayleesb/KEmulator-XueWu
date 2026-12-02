package emulator.debug;

import emulator.Emulator;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Vector;

public final class Recovered_94e3d4b62a1a {
   Vector __f_a_9710203407b8 = new Vector();
   String __f_a_388008bbb2ba;
   Class __f_a_aff7202b29a5;
   Object __f_a_7fd512f142a6;

   public Recovered_94e3d4b62a1a(String var1, Object var2) {
      this.__f_a_388008bbb2ba = var1;
      this.__f_a_aff7202b29a5 = __m_a_406e808cae43(var1);
      this.__f_a_7fd512f142a6 = var2;
   }

   public final boolean __m_a_eef0755b5b4f(String var1) {
      this.__f_a_9710203407b8.removeAllElements();
      if (this.__f_a_aff7202b29a5.isArray()) {
         if (this.__f_a_7fd512f142a6 != null) {
            for(int var2 = 0; var2 < Array.getLength(this.__f_a_7fd512f142a6); ++var2) {
               this.__f_a_9710203407b8.add(Integer.toString(var2));
            }
         }
      } else {
         this.__m_a_a54c1d5a8120(this.__f_a_aff7202b29a5, var1);
      }

      return this.__f_a_9710203407b8.size() > 0;
   }

   private void __m_a_a54c1d5a8120(Class var1, String var2) {
      try {
         Field[] var3 = var1.getDeclaredFields();

         for(int var4 = 0; var4 < var3.length; ++var4) {
            if (var3[var4] != null
               && (var2 == null || __m_a_b78e1c4b2d86(var3[var4].getName(), var2))
               && (!Modifier.isFinal(var3[var4].getModifiers()) || !var3[var4].getType().isPrimitive())) {
               this.__f_a_9710203407b8.add(var3[var4]);
               var3[var4].setAccessible(true);
            }
         }

         if (var1.getSuperclass() != null) {
            this.__m_a_a54c1d5a8120(var1.getSuperclass(), var2);
         }
      } catch (Error var5) {
         Emulator.getEmulator().getLogStream().printStackTrace(var5.toString());
      }
   }

   public final Vector __m_a_e485f2e1f163() {
      return this.__f_a_9710203407b8;
   }

   public final Object __m_a_0502b11602e6() {
      return this.__f_a_7fd512f142a6;
   }

   public final String toString() {
      return this.__f_a_388008bbb2ba;
   }

   private static boolean __m_a_b78e1c4b2d86(String var0, String var1) {
      var0 = var0.toLowerCase();
      String var2;
      return (var2 = var1.toLowerCase()).length() > 0 && var0.indexOf(var2) >= 0;
   }

   private static Class __m_a_406e808cae43(String var0) {
      try {
         return Class.forName(var0, false, Emulator.getCustomClassLoader());
      } catch (ClassNotFoundException var3) {
         Emulator.AntiCrack(var3);
         throw new NoClassDefFoundError(var3.getMessage());
      }
   }
}
