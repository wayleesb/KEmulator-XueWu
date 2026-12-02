package emulator.ui.swt;

import java.net.Authenticator;
import java.net.PasswordAuthentication;

final class Recovered_32b7ebf8f9a9 extends Authenticator {
   private String __f_a_388008bbb2ba;
   private String __f_b_388008bbb2ba;

   Recovered_32b7ebf8f9a9(Recovered_fe44c87efafa var1, String var2, String var3) {
      this.__f_a_388008bbb2ba = var2;
      this.__f_b_388008bbb2ba = var3;
   }

   public final PasswordAuthentication getPasswordAuthentication() {
      return new PasswordAuthentication(this.__f_a_388008bbb2ba, this.__f_b_388008bbb2ba.toCharArray());
   }
}
