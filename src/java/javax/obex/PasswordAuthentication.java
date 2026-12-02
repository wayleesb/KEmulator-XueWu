package javax.obex;

public class PasswordAuthentication {
   private byte[] __f_a_1be31765b9ea;
   private byte[] __f_b_1be31765b9ea;

   public PasswordAuthentication(byte[] var1, byte[] var2) {
      this.__f_a_1be31765b9ea = var1;
      this.__f_b_1be31765b9ea = var2;
   }

   public byte[] getUserName() {
      return this.__f_a_1be31765b9ea;
   }

   public byte[] getPassword() {
      return this.__f_b_1be31765b9ea;
   }
}
