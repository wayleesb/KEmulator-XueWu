package javax.microedition.lcdui;

import emulator.lcdui.Recovered_201966d28b65;

public class StringItem extends Item {
   private String __f_b_388008bbb2ba;
   private int __f_f_a83dd0ccbffe;
   private Font __f_b_1fbb70e34db5;
   private String[] __f_b_0447afade992;

   public StringItem(String var1, String var2) {
      this(var1, var2, 0);
   }

   public StringItem(String var1, String var2, int var3) {
      super(var1);
      if (var3 >= 0 && var3 <= 2) {
         this.__f_b_388008bbb2ba = var2;
         this.__f_f_a83dd0ccbffe = var3;
         this.__f_b_1fbb70e34db5 = null;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public String getText() {
      return this.__f_b_388008bbb2ba;
   }

   public void setText(String var1) {
      this.__f_b_388008bbb2ba = var1;
   }

   public int getAppearanceMode() {
      return this.__f_f_a83dd0ccbffe;
   }

   public void setFont(Font var1) {
      this.__f_b_1fbb70e34db5 = var1;
   }

   public Font getFont() {
      return this.__f_b_1fbb70e34db5;
   }

   public void setPreferredSize(int var1, int var2) {
      super.setPreferredSize(var1, var2);
   }

   protected void paint(Graphics var1) {
      super.paint(var1);
      Font var2 = this.__f_b_1fbb70e34db5 != null ? this.__f_b_1fbb70e34db5 : Screen.__f_a_1fbb70e34db5;
      int var3 = super.__f_a_28f5b604679c[1];
      var1.setFont(var2);

      for(int var4 = this.getcurPage(); var4 < this.__f_b_0447afade992.length; ++var4) {
         var1.drawString(this.__f_b_0447afade992[var4], super.__f_a_28f5b604679c[0] + 4, var3 + 2, 0);
         if ((var3 += var2.getHeight() + 4) > super.__f_a_263b1a4bcb78.__f_a_28f5b604679c[3]) {
            return;
         }
      }
   }

   protected void layout() {
      super.layout();
      Font var1 = this.__f_b_1fbb70e34db5 != null ? this.__f_b_1fbb70e34db5 : Screen.__f_a_1fbb70e34db5;
      int var2 = this.getPreferredWidth() - 8;
      String var3 = super.__f_a_388008bbb2ba != null ? super.__f_a_388008bbb2ba + " " + this.__f_b_388008bbb2ba : this.__f_b_388008bbb2ba;
      this.__f_b_0447afade992 = Recovered_201966d28b65.__m_a_5f66dc66f639(var3, var1, var2, var2);
      int var4;
      int var5 = (var4 = var1.getHeight() + 4) * this.__f_b_0447afade992.length;
      super.__f_b_28f5b604679c = null;
      int var6 = super.__f_a_263b1a4bcb78.__f_a_28f5b604679c[3] / var4 * var4;
      if (var5 > super.__f_a_263b1a4bcb78.__f_a_28f5b604679c[3] && var6 > 0) {
         int var7 = var5 / var6;
         if (var5 % var6 != 0) {
            ++var7;
         }

         super.__f_b_28f5b604679c = new int[var7];

         for(int var8 = 0; var8 < var7; ++var8) {
            super.__f_b_28f5b604679c[var8] = var8 * var6 / var4;
         }

         if (super.__f_e_a83dd0ccbffe >= super.__f_b_28f5b604679c.length) {
            super.__f_e_a83dd0ccbffe = 0;
         }

         var5 = (this.__f_b_0447afade992.length - super.__f_b_28f5b604679c[super.__f_e_a83dd0ccbffe]) * var4;
      }

      super.__f_a_28f5b604679c[3] = Math.min(var5, super.__f_a_263b1a4bcb78.__f_a_28f5b604679c[3]);
   }
}
