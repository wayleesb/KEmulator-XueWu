package javax.wireless.messaging;

import java.util.Date;

final class Recovered_3e4dfa9ee6c1 implements BinaryMessage {
   protected String __f_a_388008bbb2ba;
   protected byte[] __f_a_1be31765b9ea;
   protected long __f_a_6da43b944e49;

   protected Recovered_3e4dfa9ee6c1(String var1, byte[] var2) {
      this.__f_a_1be31765b9ea = var2;
      this.__f_a_388008bbb2ba = var1;
      this.__f_a_6da43b944e49 = System.currentTimeMillis();
   }

   public final byte[] getPayloadData() {
      return this.__f_a_1be31765b9ea;
   }

   public final void setPayloadData(byte[] var1) {
      this.__f_a_1be31765b9ea = var1;
   }

   public final String getAddress() {
      return this.__f_a_388008bbb2ba;
   }

   public final void setAddress(String var1) {
      this.__f_a_388008bbb2ba = var1;
   }

   public final Date getTimestamp() {
      return new Date(this.__f_a_6da43b944e49);
   }
}
