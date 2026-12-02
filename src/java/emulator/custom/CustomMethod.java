package emulator.custom;

import emulator.Emulator;
import emulator.Recovered_b68981c32a9a;
import emulator.debug.Profiler;
import java.io.InputStream;
import java.util.Hashtable;

public class CustomMethod {
   private static long __f_a_6da43b944e49;
   private static long __f_b_6da43b944e49;
   private static Hashtable __f_a_95b43b6092b0 = new Hashtable();
   private static Thread __f_a_cba35d81efca;
   static StringBuffer __f_a_16cbdaff4d4f = new StringBuffer();

   public static void __m_gc_da8c82d5d403() {
      ++Profiler.gcCallCount;
   }

   public static void yield() throws InterruptedException {
      Thread.sleep(1L);
   }

   public static String getProperty(String var0) {
      Emulator.getEmulator().getLogStream().println("System.getProperty#" + var0 + "=" + System.getProperty(var0));
      return System.getProperty(var0);
   }

   public static long currentTimeMillis() {
      ++Profiler.currentTimeMillisCallCount;
      long var0 = System.currentTimeMillis();
      if (Recovered_b68981c32a9a.__f_a_6da43b944e49 > 0L) {
         __f_a_6da43b944e49 += (long)Recovered_b68981c32a9a.__f_f_a83dd0ccbffe * (var0 - __f_b_6da43b944e49 - Recovered_b68981c32a9a.__f_a_6da43b944e49);
         __f_b_6da43b944e49 = var0;
         Recovered_b68981c32a9a.__f_a_6da43b944e49 = 0L;
      } else {
         __f_a_6da43b944e49 += (long)Recovered_b68981c32a9a.__f_f_a83dd0ccbffe * (var0 - __f_b_6da43b944e49);
         __f_b_6da43b944e49 = var0;
      }

      return __f_a_6da43b944e49;
   }

   public static InputStream getResourceAsStream(Object var0, String var1) {
      return Recovered_0b90e73295e6.__m_a_e9667d5e7741(var0, var1);
   }

   public static void showTrackInfo(String var0) {
      if (Recovered_b68981c32a9a.__f_p_bbeebd879e1d) {
         System.out.print(var0);
      }
   }

   private static int __m_a_8abf5c68719e() {
      Thread var0 = Thread.currentThread();
      int var1;
      if (__f_a_cba35d81efca != null && __f_a_cba35d81efca != var0) {
         var1 = 0;
         __f_a_16cbdaff4d4f.setLength(0);
         __f_a_16cbdaff4d4f.append("=====" + var0.toString() + "=====\n");
         showTrackInfo(__f_a_16cbdaff4d4f.toString());
      } else {
         Object var2;
         var1 = (var2 = __f_a_95b43b6092b0.get(var0)) == null ? 0 : ((Integer)var2).intValue();
      }

      __f_a_95b43b6092b0.put(var0, new Integer(var1 + 1));
      __f_a_cba35d81efca = var0;
      return var1;
   }

   private static void __m_a_da8c82d5d403() {
      Thread var0 = Thread.currentThread();
      Object var1;
      if ((var1 = __f_a_95b43b6092b0.get(var0)) != null) {
         int var2 = Math.max(((Integer)var1).intValue() - 1, 0);
         __f_a_95b43b6092b0.put(var0, new Integer(var2));
      }
   }

   public static void beginMethod(String var0) {
      if (Recovered_ca1ea9ae7e72.__f_a_95b43b6092b0 == null) {
         Recovered_ca1ea9ae7e72.__f_a_95b43b6092b0 = new Hashtable();
         Recovered_ca1ea9ae7e72.__m_a_da8c82d5d403();
      }

      Recovered_18ddb85a4726 var1;
      if ((var1 = (Recovered_18ddb85a4726)Recovered_ca1ea9ae7e72.__f_a_95b43b6092b0.get(var0)) != null) {
         int var2 = __m_a_8abf5c68719e();
         ++var1.__f_b_a83dd0ccbffe;
         __f_a_16cbdaff4d4f.setLength(0);

         for(int var3 = 0; var3 < var2; ++var3) {
            __f_a_16cbdaff4d4f.append("  ");
         }

         __f_a_16cbdaff4d4f.append(var0);
         __f_a_16cbdaff4d4f.append("\n");
         showTrackInfo(__f_a_16cbdaff4d4f.toString());
         var1.__f_a_6da43b944e49 = System.currentTimeMillis();
      }
   }

   public static void endMethod(String var0) {
      Recovered_18ddb85a4726 var1;
      if ((var1 = (Recovered_18ddb85a4726)Recovered_ca1ea9ae7e72.__f_a_95b43b6092b0.get(var0)) != null) {
         if (var1.__f_b_a83dd0ccbffe > 0) {
            var1.__f_b_6da43b944e49 += System.currentTimeMillis() - var1.__f_a_6da43b944e49;
         }

         __m_a_da8c82d5d403();
      }
   }
}
