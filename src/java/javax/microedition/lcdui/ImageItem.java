package javax.microedition.lcdui;

import emulator.lcdui.Recovered_201966d28b65;

public class ImageItem extends Item {
   public static final int LAYOUT_DEFAULT = 0;
   public static final int LAYOUT_LEFT = 1;
   public static final int LAYOUT_RIGHT = 2;
   public static final int LAYOUT_CENTER = 3;
   public static final int LAYOUT_NEWLINE_BEFORE = 256;
   public static final int LAYOUT_NEWLINE_AFTER = 512;
   private Image __f_a_53eb68498d4b;
   private String __f_b_388008bbb2ba;
   private int __f_f_a83dd0ccbffe;

   public ImageItem(String var1, Image var2, int var3, String var4) {
      this(var1, var2, var3, var4, 0);
   }

   public ImageItem(String var1, Image var2, int var3, String var4, int var5) {
      super(var1);
      if (var5 >= 0 && var5 <= 2) {
         this.__f_a_53eb68498d4b = var2;
         super.__f_b_a83dd0ccbffe = var3;
         this.__f_b_388008bbb2ba = var4;
         this.__f_f_a83dd0ccbffe = var5;
      } else {
         throw new IllegalArgumentException();
      }
   }

   public Image getImage() {
      return this.__f_a_53eb68498d4b;
   }

   public void setImage(Image var1) {
      this.__f_a_53eb68498d4b = var1;
   }

   public String getAltText() {
      return this.__f_b_388008bbb2ba;
   }

   public void setAltText(String var1) {
      this.__f_b_388008bbb2ba = var1;
   }

   public int getLayout() {
      return super.getLayout();
   }

   public void setLayout(int var1) {
      super.setLayout(var1);
   }

   public int getAppearanceMode() {
      return this.__f_f_a83dd0ccbffe;
   }

   protected void paint(Graphics var1) {
      super.paint(var1);
      int var2 = super.__f_a_28f5b604679c[0] + 2;
      int var3 = super.__f_a_28f5b604679c[1] + 2;
      if (super.__f_a_0447afade992 != null && super.__f_a_0447afade992.length > 0) {
         var1.setFont(Item.__f_a_1fbb70e34db5);

         for(int var4 = 0; var4 < super.__f_a_0447afade992.length; ++var4) {
            var1.drawString(super.__f_a_0447afade992[var4], super.__f_a_28f5b604679c[0] + 4, var3 + 2, 0);
            var3 += Item.__f_a_1fbb70e34db5.getHeight() + 4;
         }
      }

      var1.drawImage(this.__f_a_53eb68498d4b, var2, var3, 0);
   }

   protected void layout() {
      super.layout();
      int var1 = 0;
      int var2 = this.getPreferredWidth() - 8;
      if (super.__f_a_388008bbb2ba != null) {
         super.__f_a_0447afade992 = Recovered_201966d28b65.__m_a_5f66dc66f639(super.__f_a_388008bbb2ba, Item.__f_a_1fbb70e34db5, var2, var2);
         int var3 = Item.__f_a_1fbb70e34db5.getHeight() + 4;
         var1 = 0 + var3 * super.__f_a_0447afade992.length;
      } else {
         super.__f_a_0447afade992 = null;
      }

      if (this.__f_a_53eb68498d4b != null) {
         var1 += this.__f_a_53eb68498d4b.getHeight() + 4;
      }

      super.__f_a_28f5b604679c[3] = Math.min(var1, super.__f_a_263b1a4bcb78.__f_a_28f5b604679c[3]);
   }
}
