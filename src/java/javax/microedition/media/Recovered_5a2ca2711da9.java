package javax.microedition.media;

final class Recovered_5a2ca2711da9 implements TimeBase {
   long __f_a_6da43b944e49 = System.currentTimeMillis();

   public Recovered_5a2ca2711da9() {
   }

   public final long getTime() {
      return (System.currentTimeMillis() - this.__f_a_6da43b944e49) * 1000L;
   }
}
