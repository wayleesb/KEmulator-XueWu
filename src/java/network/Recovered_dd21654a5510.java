package network;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;

final class Recovered_dd21654a5510 extends Thread {
   private DatagramPacket __f_a_7676a8132ca4;
   private final Recovered_4338c261df6f __f_a_735cb569fdb4;

   public Recovered_dd21654a5510(Recovered_4338c261df6f var1, DatagramPacket var2) {
      this.__f_a_735cb569fdb4 = var1;
      this.__f_a_7676a8132ca4 = var2;
   }

   public final void run() {
      try {
         byte[] var1 = this.__f_a_7676a8132ca4.getData();
         int var2 = 0;
         int var3 = 0;
         int var4 = 0;
         int var5 = 0;
         var2 = Recovered_4338c261df6f.__m_b_4e6e478e49d2(var1, 1);
         var3 = Recovered_4338c261df6f.__m_a_4e6e478e49d2(var1, 2);
         var4 = Recovered_4338c261df6f.__m_a_4e6e478e49d2(var1, 6) & 0xFF;
         var5 = Recovered_4338c261df6f.__m_a_4e6e478e49d2(var1, 10);
         if (!InetAddress.getLocalHost().getHostAddress().equals(this.__f_a_7676a8132ca4.getAddress().getHostAddress())
            || var3 != this.__f_a_735cb569fdb4.__f_a_a83dd0ccbffe) {
            switch(var4) {
               case 1:
                  if (!Recovered_4338c261df6f.__m_a_2d5c656171b9(this.__f_a_735cb569fdb4)) {
                     this.__f_a_735cb569fdb4.__m_a_da8c82d5d403();
                     this.__f_a_735cb569fdb4.__m_a_aae029aa0a82();
                  }
                  break;
               case 16:
                  if (this.__f_a_735cb569fdb4.__f_b_a83dd0ccbffe == var2) {
                     Recovered_4338c261df6f.__m_a_d00df7729def(var5);
                  }

                  if (Recovered_4338c261df6f.__m_a_2d5c656171b9(this.__f_a_735cb569fdb4)) {
                     Recovered_4338c261df6f.__m_a_ae4ef717e542(this.__f_a_735cb569fdb4, var1);
                     return;
                  }
            }
         }
      } catch (IOException var9) {
      } finally {
         ;
      }
   }
}
