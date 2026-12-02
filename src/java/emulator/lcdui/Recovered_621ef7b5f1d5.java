package emulator.lcdui;

public final class Recovered_621ef7b5f1d5 {
   public static boolean __m_a_4831b05f764d(int[] var0, int var1, int var2) {
      return var0[0] <= var1 && var0[0] + var0[2] >= var1 && var0[1] <= var2 && var0[1] + var0[3] >= var2;
   }

   public static boolean __m_a_bbcde9f8470d(int[] var0, int[] var1) {
      return __m_a_4831b05f764d(var0, var1[0], var1[1])
         && __m_a_4831b05f764d(var0, var1[0] + var1[2], var1[1])
         && __m_a_4831b05f764d(var0, var1[0], var1[1] + var1[3])
         && __m_a_4831b05f764d(var0, var1[0] + var1[2], var1[1] + var1[3]);
   }
}
