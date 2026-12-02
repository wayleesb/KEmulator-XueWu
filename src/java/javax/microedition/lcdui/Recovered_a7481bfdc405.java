package javax.microedition.lcdui;

import emulator.lcdui.Recovered_201966d28b65;
import emulator.lcdui.Recovered_e3fb830b131a;

final class Recovered_a7481bfdc405 {
   boolean __f_a_bbeebd879e1d;
   boolean __f_b_bbeebd879e1d;
   String __f_a_388008bbb2ba;
   Image __f_a_53eb68498d4b;
   Font __f_a_1fbb70e34db5;
   int[] __f_a_28f5b604679c;
   ChoiceGroup __f_a_436747414c0a;
   String[] __f_a_0447afade992;

   Recovered_a7481bfdc405(String var1, Image var2, Font var3, ChoiceGroup var4) {
      this.__f_a_388008bbb2ba = var1;
      this.__f_a_53eb68498d4b = var2;
      this.__f_a_1fbb70e34db5 = var3;
      this.__f_a_436747414c0a = var4;
      this.__f_a_28f5b604679c = new int[4];
      this.__f_b_bbeebd879e1d = true;
   }

   protected final void __m_a_76357cb74624(Graphics var1, boolean var2) {
      boolean var3;
      boolean var4;
      int var10000;
      int var10001;
      label59: {
         var1.setColor(-16777216);
         var3 = this.__f_a_436747414c0a.__f_f_a83dd0ccbffe == 4;
         var4 = this.__f_a_436747414c0a.__f_d_bbeebd879e1d && this.__f_a_436747414c0a.__f_b_28f5b604679c != null;
         if (var3) {
            if (!var4) {
               var10000 = this.__f_a_436747414c0a.__f_a_28f5b604679c[1];
               var10001 = this.__f_a_436747414c0a.__f_g_a83dd0ccbffe;
               break label59;
            }

            var10000 = this.__f_a_436747414c0a.__f_g_a83dd0ccbffe;
         } else {
            var10000 = this.__f_a_436747414c0a.__f_a_28f5b604679c[1];
         }

         var10001 = this.__f_a_28f5b604679c[1];
      }

      int var5 = var10000 + var10001;
      int var6 = this.__f_a_28f5b604679c[0] + 4;
      if (var2) {
         Recovered_e3fb830b131a.__m_a_2dd115ef9eb8(var1, this.__f_a_28f5b604679c[0] + 1, var5 - 2, this.__f_a_28f5b604679c[2] - 2, this.__f_a_28f5b604679c[3]);
      }

      if (!var3 || !var4) {
         Recovered_e3fb830b131a.__m_a_27c2fd7d917f(var1, var6, var5 + 3, this.__f_a_bbeebd879e1d, this.__f_a_436747414c0a.__f_f_a83dd0ccbffe);
      }

      Font var7 = this.__f_a_1fbb70e34db5 != null ? this.__f_a_1fbb70e34db5 : Screen.__f_a_1fbb70e34db5;
      var1.setFont(var7);

      for(int var8 = 0; var8 < this.__f_a_0447afade992.length; ++var8) {
         var1.drawString(
            this.__f_a_0447afade992[var8], (var8 == 0 && this.__f_a_436747414c0a.__f_f_a83dd0ccbffe != 3 && !var4 ? var6 + 10 : var6) + 4, var5, 0
         );
         var5 += var7.getHeight() + 4;
      }
   }

   protected final void __m_a_da8c82d5d403() {
      this.__f_a_28f5b604679c[0] = 0;
      this.__f_a_28f5b604679c[1] = 0;
      this.__f_a_28f5b604679c[2] = this.__f_a_436747414c0a.__f_a_28f5b604679c[2];
      int var1;
      int var2 = (var1 = this.__f_a_436747414c0a.getPreferredWidth() - 8) - 12;
      Font var3 = this.__f_a_1fbb70e34db5 != null ? this.__f_a_1fbb70e34db5 : Screen.__f_a_1fbb70e34db5;
      this.__f_a_0447afade992 = Recovered_201966d28b65.__m_a_5f66dc66f639(this.__f_a_388008bbb2ba, var3, var2, var1);
      int var4 = var3.getHeight() + 4;
      this.__f_a_28f5b604679c[3] = var4 * this.__f_a_0447afade992.length;
   }
}
