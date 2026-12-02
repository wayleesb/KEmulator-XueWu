package javax.microedition.lcdui;

public class Spacer extends Item {
   private int __f_f_a83dd0ccbffe;
   private int __f_g_a83dd0ccbffe;

   public Spacer(int var1, int var2) {
      super(null);
      this.setMinimumSize(var1, var2);
   }

   public void setMinimumSize(int var1, int var2) {
      this.__f_f_a83dd0ccbffe = var1;
      this.__f_g_a83dd0ccbffe = var2;
   }

   public void addCommand(Command var1) {
      throw new IllegalStateException();
   }

   public void setDefaultCommand(Command var1) {
      throw new IllegalStateException();
   }

   public void setLabel(String var1) {
      throw new IllegalStateException();
   }

   protected void paint(Graphics var1) {
      super.paint(var1);
   }

   protected void layout() {
      super.layout();
      super.__f_a_28f5b604679c[2] = Math.min(this.__f_f_a83dd0ccbffe + 4, super.__f_a_263b1a4bcb78.__f_a_28f5b604679c[2]);
      super.__f_a_28f5b604679c[3] = Math.min(this.__f_g_a83dd0ccbffe + 4, super.__f_a_263b1a4bcb78.__f_a_28f5b604679c[3]);
   }
}
