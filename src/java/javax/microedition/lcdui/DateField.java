package javax.microedition.lcdui;

import java.util.Date;
import java.util.TimeZone;

public class DateField extends Item {
   public static final int DATE = 1;
   public static final int TIME = 2;
   public static final int DATE_TIME = 3;
   private int __f_f_a83dd0ccbffe;
   private Date __f_a_6fede28c2306;

   public DateField(String var1, int var2) {
      this(var1, var2, null);
   }

   public DateField(String var1, int var2, TimeZone var3) {
      super(var1);
      this.setInputMode(var2);
   }

   public Date getDate() {
      return this.__f_a_6fede28c2306;
   }

   public void setDate(Date var1) {
      this.__f_a_6fede28c2306 = var1;
   }

   public int getInputMode() {
      return this.__f_f_a83dd0ccbffe;
   }

   public void setInputMode(int var1) {
      if (this.__f_f_a83dd0ccbffe != 1 && this.__f_f_a83dd0ccbffe != 2 && this.__f_f_a83dd0ccbffe != 3) {
         throw new IllegalArgumentException();
      } else {
         this.__f_f_a83dd0ccbffe = var1;
      }
   }

   protected void paint(Graphics var1) {
      super.paint(var1);
   }
}
