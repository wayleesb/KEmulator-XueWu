package javax.microedition.lcdui;

import emulator.Emulator;
import emulator.lcdui.Recovered_201966d28b65;

public class Alert extends Screen {
   public static final Command DISMISS_COMMAND = new Command("OK", 4, 0);
   public static final int FOREVER = -2;
   int __f_a_a83dd0ccbffe;
   int __f_b_a83dd0ccbffe;
   String __f_a_388008bbb2ba;
   private String[] __f_a_0447afade992;
   Displayable __f_a_1e14aca721b6;

   public Alert(String var1) {
      this(var1, null, null, null);
   }

   public Alert(String var1, String var2, Image var3, AlertType var4) {
      super(var1);
      this.__f_a_388008bbb2ba = var2;
      this.__f_a_a83dd0ccbffe = this.__f_b_a83dd0ccbffe = 1000;
      this.__f_a_1e14aca721b6 = Display.__f_a_1e14aca721b6;
      super.addCommand(DISMISS_COMMAND);
   }

   public void addCommand(Command var1) {
      if (var1 != DISMISS_COMMAND) {
         super.removeCommand(DISMISS_COMMAND);
         super.addCommand(var1);
      }
   }

   public void removeCommand(Command var1) {
      super.removeCommand(var1);
      if (this.isCommandsEmpty()) {
         super.addCommand(DISMISS_COMMAND);
      }
   }

   public int getDefaultTimeout() {
      return 1000;
   }

   public int getTimeout() {
      return this.__f_a_a83dd0ccbffe;
   }

   public void setTimeout(int var1) {
      if (var1 < 0 && var1 != -2) {
         throw new IllegalArgumentException("time should be positive");
      } else {
         this.__f_b_a83dd0ccbffe = this.__f_a_a83dd0ccbffe = var1;
      }
   }

   public Image getImage() {
      return null;
   }

   public void setImage(Image var1) {
   }

   public Gauge getIndicator() {
      return null;
   }

   public void setIndicator(Gauge var1) {
   }

   public String getString() {
      return this.__f_a_388008bbb2ba;
   }

   public void setString(String var1) {
      this.__f_a_388008bbb2ba = var1;
   }

   public void setType(AlertType var1) {
   }

   protected void close() {
      Emulator.getCurrentDisplay().setCurrent(this.__f_a_1e14aca721b6);
   }

   protected void paint(Graphics var1) {
      int var2 = super.__f_a_28f5b604679c[2] - 8;
      this.__f_a_0447afade992 = Recovered_201966d28b65.__m_a_5f66dc66f639(this.__f_a_388008bbb2ba, Screen.__f_a_1fbb70e34db5, var2, var2);
      var1.setColor(-16777216);
      int var3 = Screen.__f_d_a83dd0ccbffe;

      for(int var4 = 0; var4 < this.__f_a_0447afade992.length; ++var4) {
         var1.drawString(this.__f_a_0447afade992[var4], 4, var3 + 2, 0);
         var3 += Screen.__f_a_1fbb70e34db5.getHeight() + 4;
      }

      if (this.__f_b_a83dd0ccbffe > 0) {
         this.__f_b_a83dd0ccbffe -= 100;
      } else {
         if (this.__f_a_a83dd0ccbffe != -2) {
            this.close();
         }
      }
   }
}
