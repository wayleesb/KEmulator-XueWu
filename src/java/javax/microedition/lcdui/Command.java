package javax.microedition.lcdui;

public class Command {
   public static final int SCREEN = 1;
   public static final int BACK = 2;
   public static final int CANCEL = 3;
   public static final int __f_OK_a83dd0ccbffe = 4;
   public static final int HELP = 5;
   public static final int STOP = 6;
   public static final int EXIT = 7;
   public static final int ITEM = 8;
   private int __f_a_a83dd0ccbffe;
   private int __f_b_a83dd0ccbffe;
   private String __f_a_388008bbb2ba;
   private String __f_b_388008bbb2ba;

   public Command(String var1, int var2, int var3) {
      this(var1, var1, var2, var3);
   }

   public Command(String var1, String var2, int var3, int var4) {
      this.__f_a_a83dd0ccbffe = var3;
      this.__f_b_a83dd0ccbffe = var4;
      this.__f_a_388008bbb2ba = var1;
      this.__f_b_388008bbb2ba = var2;
   }

   public int getCommandType() {
      return this.__f_a_a83dd0ccbffe;
   }

   public String getLabel() {
      return this.__f_a_388008bbb2ba;
   }

   public String getLongLabel() {
      return this.__f_b_388008bbb2ba;
   }

   public int getPriority() {
      return this.__f_b_a83dd0ccbffe;
   }

   public String toString() {
      return this.__f_b_388008bbb2ba;
   }
}
