package javax.microedition.lcdui;

import emulator.Emulator;
import emulator.lcdui.Recovered_201966d28b65;

public class TextField extends Item {
   public static final int ANY = 0;
   public static final int EMAILADDR = 1;
   public static final int NUMERIC = 2;
   public static final int PHONENUMBER = 3;
   public static final int URL = 4;
   public static final int DECIMAL = 5;
   public static final int PASSWORD = 65536;
   public static final int UNEDITABLE = 131072;
   public static final int SENSITIVE = 262144;
   public static final int NON_PREDICTIVE = 524288;
   public static final int INITIAL_CAPS_WORD = 1048576;
   public static final int INITIAL_CAPS_SENTENCE = 2097152;
   public static final int CONSTRAINT_MASK = 65535;
   private String __f_b_388008bbb2ba;
   private int __f_f_a83dd0ccbffe;
   private int __f_g_a83dd0ccbffe;
   private String[] __f_b_0447afade992;
   private int __f_h_a83dd0ccbffe;
   private int __f_i_a83dd0ccbffe;
   protected boolean isTextBox;

   public TextField(String var1, String var2, int var3, int var4) {
      super(var1);
      this.__f_b_388008bbb2ba = var2;
      this.__f_f_a83dd0ccbffe = var3;
      this.__f_g_a83dd0ccbffe = var4;
   }

   public String getString() {
      return this.__f_b_388008bbb2ba;
   }

   public void setString(String var1) {
      this.__f_b_388008bbb2ba = var1;
   }

   public int getChars(char[] var1) {
      if (this.__f_b_388008bbb2ba == null) {
         return 0;
      } else {
         char[] var2;
         System.arraycopy(var2 = this.__f_b_388008bbb2ba.toCharArray(), 0, var1, 0, var2.length);
         return var2.length;
      }
   }

   public void setChars(char[] var1, int var2, int var3) {
      char[] var4 = new char[var3];
      System.arraycopy(var1, var2, var4, 0, var3);
      this.setString(new String(var4));
   }

   public void insert(String var1, int var2) {
      String var3 = this.__f_b_388008bbb2ba;
      String var4 = this.__f_b_388008bbb2ba.substring(0, var2);
      String var5 = var3.substring(var2);
      this.setString(var4 + var1 + var5);
   }

   public void insert(char[] var1, int var2, int var3, int var4) {
      char[] var5 = new char[var3];
      System.arraycopy(var1, var2, var5, 0, var3);
      this.insert(new String(var5), var4);
   }

   public void delete(int var1, int var2) {
      String var3 = this.__f_b_388008bbb2ba;
      String var4 = this.__f_b_388008bbb2ba.substring(0, var1);
      String var5 = var3.substring(var1 + var2);
      this.setString(var4 + var5);
   }

   public int getMaxSize() {
      return this.__f_f_a83dd0ccbffe;
   }

   public int setMaxSize(int var1) {
      return this.__f_f_a83dd0ccbffe = var1;
   }

   public int size() {
      return this.__f_b_388008bbb2ba == null ? 0 : this.__f_b_388008bbb2ba.length();
   }

   public int getCaretPosition() {
      return Emulator.getEmulator().getScreen().getCaret().getCaretPosition();
   }

   public void setConstraints(int var1) {
      this.__f_g_a83dd0ccbffe = var1;
   }

   public int getConstraints() {
      return this.__f_g_a83dd0ccbffe;
   }

   public void setInitialInputMode(String var1) {
   }

   protected void focus() {
      super.focus();
      Emulator.getEmulator().getScreen().getCaret().foucsItem(this, this.__f_h_a83dd0ccbffe, this.__f_i_a83dd0ccbffe);
   }

   protected void defocus() {
      super.defocus();
      Emulator.getEmulator().getScreen().getCaret().defoucsItem(this);
   }

   protected void paint(Graphics var1) {
      if (!this.isTextBox) {
         super.paint(var1);
      } else {
         var1.setColor(-16777216);
      }

      int var2 = super.__f_a_28f5b604679c[1];
      int var3 = super.__f_a_28f5b604679c[1];
      if (super.__f_a_0447afade992 != null && super.__f_a_0447afade992.length > 0) {
         var1.setFont(Item.__f_a_1fbb70e34db5);

         for(int var4 = 0; var4 < super.__f_a_0447afade992.length; ++var4) {
            var1.drawString(super.__f_a_0447afade992[var4], super.__f_a_28f5b604679c[0] + 4, var2 + 2, 0);
            var2 += Item.__f_a_1fbb70e34db5.getHeight() + 4;
         }

         var3 = var2 - 2;
      }

      int var6 = super.__f_a_28f5b604679c[3] - var2 + super.__f_a_28f5b604679c[1] - 2;
      if (super.__f_a_bbeebd879e1d) {
         var1.setColor(-8355712);
      }

      var1.drawRect(2, var3, super.__f_a_28f5b604679c[2] - 4, var6);
      var1.setFont(Screen.__f_a_1fbb70e34db5);
      if (super.__f_a_bbeebd879e1d) {
         var1.setColor(8617456);
      }

      this.__f_h_a83dd0ccbffe = super.__f_a_28f5b604679c[0] + 4;
      this.__f_i_a83dd0ccbffe = var2 + 4;

      for(int var5 = 0; var5 < this.__f_b_0447afade992.length; ++var5) {
         var1.drawString(this.__f_b_0447afade992[var5], super.__f_a_28f5b604679c[0] + 4, var2 + 2, 0);
         if ((var2 += Screen.__f_a_1fbb70e34db5.getHeight() + 4) > super.__f_a_263b1a4bcb78.__f_a_28f5b604679c[3]) {
            return;
         }
      }
   }

   protected void layout() {
      super.layout();
      int var1 = 4;
      int var2 = this.getPreferredWidth() - 8;
      if (super.__f_a_388008bbb2ba != null) {
         super.__f_a_0447afade992 = Recovered_201966d28b65.__m_a_5f66dc66f639(super.__f_a_388008bbb2ba, Item.__f_a_1fbb70e34db5, var2, var2);
         int var3 = Item.__f_a_1fbb70e34db5.getHeight() + 4;
         var1 = 4 + var3 * super.__f_a_0447afade992.length;
      } else {
         super.__f_a_0447afade992 = null;
      }

      Font var6 = Screen.__f_a_1fbb70e34db5;
      this.__f_b_0447afade992 = Recovered_201966d28b65.__m_a_5f66dc66f639(this.__f_b_388008bbb2ba == null ? "" : this.__f_b_388008bbb2ba, var6, var2, var2);
      int var4 = var6.getHeight() + 4;
      var1 += var4 * this.__f_b_0447afade992.length;
      super.__f_a_28f5b604679c[3] = Math.min(var1, super.__f_a_263b1a4bcb78.__f_a_28f5b604679c[3]);
   }
}
