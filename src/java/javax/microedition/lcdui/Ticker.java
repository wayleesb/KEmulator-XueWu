package javax.microedition.lcdui;

public class Ticker {
   private String __f_a_388008bbb2ba;

   public Ticker(String var1) {
      this.setString(var1);
   }

   public void setString(String var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         this.__f_a_388008bbb2ba = var1;
      }
   }

   public String getString() {
      return this.__f_a_388008bbb2ba;
   }
}
