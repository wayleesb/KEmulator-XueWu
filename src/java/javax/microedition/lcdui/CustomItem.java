package javax.microedition.lcdui;

import emulator.Emulator;
import emulator.Recovered_a85676b0b1eb;
import emulator.lcdui.Recovered_201966d28b65;

public abstract class CustomItem extends Item {
   protected static final int TRAVERSE_HORIZONTAL = 1;
   protected static final int TRAVERSE_VERTICAL = 2;
   protected static final int KEY_PRESS = 4;
   protected static final int KEY_RELEASE = 8;
   protected static final int KEY_REPEAT = 16;
   protected static final int POINTER_PRESS = 32;
   protected static final int POINTER_RELEASE = 64;
   protected static final int POINTER_DRAG = 128;
   protected static final int NONE = 0;
   private Image __f_a_53eb68498d4b;
   private Graphics __f_a_50afa7b3ecb3;
   int[] __f_c_28f5b604679c = new int[4];

   protected CustomItem(String var1) {
      super(var1);
      this.__f_a_53eb68498d4b = Image.createImage(Emulator.getEmulator().getScreen().getWidth(), Emulator.getEmulator().getScreen().getHeight());
      this.__f_a_50afa7b3ecb3 = this.__f_a_53eb68498d4b.getGraphics();
   }

   public int getGameAction(int var1) {
      byte var2 = 0;
      byte var10000;
      switch(var1) {
         case 49:
            var10000 = 9;
            break;
         case 50:
         case 52:
         case 53:
         case 54:
         case 56:
         default:
            if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(1)) {
               var10000 = 1;
            } else if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(6)) {
               var10000 = 6;
            } else if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(2)) {
               var10000 = 2;
            } else if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(5)) {
               var10000 = 5;
            } else {
               if (var1 != Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(8)) {
                  return var2;
               }

               var10000 = 8;
            }
            break;
         case 51:
            var10000 = 10;
            break;
         case 55:
            var10000 = 11;
            break;
         case 57:
            var10000 = 12;
      }

      return var10000;
   }

   protected final int getInteractionModes() {
      return 255;
   }

   protected abstract int getMinContentWidth();

   protected abstract int getMinContentHeight();

   protected abstract int getPrefContentWidth(int var1);

   protected abstract int getPrefContentHeight(int var1);

   protected void sizeChanged(int var1, int var2) {
   }

   protected final void invalidate() {
   }

   protected abstract void paint(Graphics var1, int var2, int var3);

   protected final void repaint() {
   }

   protected final void repaint(int var1, int var2, int var3, int var4) {
   }

   protected boolean traverse(int var1, int var2, int var3, int[] var4) {
      return false;
   }

   protected void traverseOut() {
   }

   protected void keyPressed(int var1) {
   }

   protected void keyReleased(int var1) {
   }

   protected void keyRepeated(int var1) {
   }

   protected void pointerPressed(int var1, int var2) {
   }

   protected void pointerReleased(int var1, int var2) {
   }

   protected void pointerDragged(int var1, int var2) {
   }

   protected void showNotify() {
   }

   protected void hideNotify() {
   }

   protected void paint(Graphics var1) {
      this.__f_a_50afa7b3ecb3.setColor(-1);
      this.__f_a_50afa7b3ecb3.fillRect(0, 0, super.__f_a_263b1a4bcb78.__f_h_a83dd0ccbffe, super.__f_a_263b1a4bcb78.__f_i_a83dd0ccbffe);
      this.__f_a_50afa7b3ecb3.setColor(0);
      int var2 = super.__f_a_28f5b604679c[0] + 2;
      int var3 = super.__f_a_28f5b604679c[1] + 2;
      int var4 = this.getPrefContentWidth(super.__f_a_28f5b604679c[2]);
      int var5 = this.getPrefContentHeight(super.__f_a_28f5b604679c[3]);
      this.paint(this.__f_a_50afa7b3ecb3, var4, var5);
      super.paint(var1);
      if (super.__f_a_0447afade992 != null && super.__f_a_0447afade992.length > 0) {
         var1.setFont(Item.__f_a_1fbb70e34db5);

         for(int var6 = 0; var6 < super.__f_a_0447afade992.length; ++var6) {
            var1.drawString(super.__f_a_0447afade992[var6], super.__f_a_28f5b604679c[0] + 4, var3 + 2, 0);
            var3 += Item.__f_a_1fbb70e34db5.getHeight() + 4;
         }
      }

      var1.setClip(var2, var3, var4, var5);
      var1.drawImage(this.__f_a_53eb68498d4b, var2, var3, 0);
      var1.setClip(0, 0, super.__f_a_263b1a4bcb78.__f_h_a83dd0ccbffe, super.__f_a_263b1a4bcb78.__f_i_a83dd0ccbffe);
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

      var1 += this.getPrefContentHeight(super.__f_a_28f5b604679c[3]) + 4;
      super.__f_a_28f5b604679c[3] = Math.min(var1, super.__f_a_263b1a4bcb78.__f_a_28f5b604679c[3]);
   }

   protected boolean callTraverse(int var1) {
      return this.traverse(
         this.getGameAction(var1), super.__f_a_263b1a4bcb78.__f_h_a83dd0ccbffe, super.__f_a_263b1a4bcb78.__f_i_a83dd0ccbffe, this.__f_c_28f5b604679c
      );
   }
}
