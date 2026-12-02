package javax.bluetooth;

public class UUID {
   String __f_a_388008bbb2ba;

   public UUID(long var1) {
      this.__f_a_388008bbb2ba = Long.toString(var1);
   }

   public UUID(String var1, boolean var2) {
      this.__f_a_388008bbb2ba = var1;
   }

   public String toString() {
      return this.__f_a_388008bbb2ba;
   }

   public boolean equals(Object var1) {
      return this.__f_a_388008bbb2ba.equals(var1);
   }

   public int hashCode() {
      return this.__f_a_388008bbb2ba.hashCode();
   }
}
