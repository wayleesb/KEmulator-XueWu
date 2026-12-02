package emulator.media.amr;

public final class Recovered_29e2574d3bfb {
   private int __f_a_a83dd0ccbffe = 0;
   private byte[] __f_a_1be31765b9ea;

   public Recovered_29e2574d3bfb(byte[] var1) {
      this.__f_a_1be31765b9ea = var1;
   }

   public final int __m_a_0f7a48eca20d(int var1) {
      int var2 = this.__m_a_7cf53c2591e4(this.__f_a_a83dd0ccbffe, var1);
      this.__f_a_a83dd0ccbffe += var1;
      return var2;
   }

   private int __m_a_7cf53c2591e4(int var1, int var2) {
      int var3 = var1 / 8;
      int var4 = (var1 + var2) / 8;
      int var5 = 0;
      int var6 = var3;

      do {
         int var7;
         var7 = (var7 = this.__f_a_1be31765b9ea[var6]) >= 0 ? var7 : var7 + 256;
         int var8 = (3 - (var6 - var3)) * 8;
         var7 <<= var8;
         var5 |= var7;
         ++var6;
      } while(var6 <= var4 && var6 < this.__f_a_1be31765b9ea.length);

      int var13 = var1 % 8;
      var5 >>>= 32 - (var13 + var2);
      int var14 = (int)Math.pow(2.0, (double)var2) - 1;
      int var9;
      return var9 = var5 & var14;
   }
}
