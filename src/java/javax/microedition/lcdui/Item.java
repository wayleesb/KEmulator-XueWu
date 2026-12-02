package javax.microedition.lcdui;

import emulator.Emulator;
import emulator.lcdui.Recovered_e3fb830b131a;
import java.util.Vector;

public abstract class Item {
   public static final int LAYOUT_DEFAULT = 0;
   public static final int LAYOUT_LEFT = 1;
   public static final int LAYOUT_RIGHT = 2;
   public static final int LAYOUT_CENTER = 3;
   public static final int LAYOUT_TOP = 16;
   public static final int LAYOUT_BOTTOM = 32;
   public static final int LAYOUT_VCENTER = 48;
   public static final int LAYOUT_NEWLINE_BEFORE = 256;
   public static final int LAYOUT_NEWLINE_AFTER = 512;
   public static final int LAYOUT_SHRINK = 1024;
   public static final int LAYOUT_EXPAND = 2048;
   public static final int LAYOUT_VSHRINK = 4096;
   public static final int LAYOUT_VEXPAND = 8192;
   public static final int LAYOUT_2 = 16384;
   public static final int PLAIN = 0;
   public static final int HYPERLINK = 1;
   public static final int BUTTON = 2;
   static final int __f_a_a83dd0ccbffe;
   static {
      // The original assigns this field in <clinit>, without ConstantValue.
      __f_a_a83dd0ccbffe = 32563;
   }
   static final Font __f_a_1fbb70e34db5 = Font.getFont(0, 1, 8);
   int[] __f_a_28f5b604679c;
   boolean __f_a_bbeebd879e1d;
   boolean __f_b_bbeebd879e1d;
   Command __f_a_88addbe28c8a;
   public ItemCommandListener itemCommandListener;
   public Vector itemCommands;
   String __f_a_388008bbb2ba;
   String[] __f_a_0447afade992;
   Screen __f_a_263b1a4bcb78;
   int __f_b_a83dd0ccbffe;
   int __f_c_a83dd0ccbffe = -1;
   int __f_d_a83dd0ccbffe = -1;
   int[] __f_b_28f5b604679c;
   int __f_e_a83dd0ccbffe;

   Item(String var1) {
      this.__f_a_388008bbb2ba = var1;
      this.__f_a_263b1a4bcb78 = null;
      this.itemCommands = new Vector();
      this.__f_a_28f5b604679c = new int[4];
   }

   public void setLabel(String var1) {
      this.__f_a_388008bbb2ba = var1;
   }

   public String getLabel() {
      return this.__f_a_388008bbb2ba;
   }

   public int getLayout() {
      return this.__f_b_a83dd0ccbffe;
   }

   public void setLayout(int var1) {
      if ((var1 & ~__f_a_a83dd0ccbffe) != 0) {
         throw new IllegalArgumentException();
      } else {
         this.__f_b_a83dd0ccbffe = var1;
      }
   }

   public void addCommand(Command var1) {
      if (this.__f_a_263b1a4bcb78 instanceof Alert) {
         throw new IllegalStateException();
      } else if (var1 == null) {
         throw new NullPointerException();
      } else if (!this.itemCommands.contains(var1)) {
         int var2;
         for(var2 = 0; var2 < this.itemCommands.size(); ++var2) {
            Command var3 = (Command)this.itemCommands.get(var2);
            if (var1.getCommandType() > var3.getCommandType() || var1.getCommandType() == var3.getCommandType() && var1.getPriority() <= var3.getPriority()) {
               break;
            }
         }

         this.itemCommands.add(var2, var1);
         if (this.__f_a_263b1a4bcb78 != null && Emulator.getCurrentDisplay().getCurrent() == this.__f_a_263b1a4bcb78) {
            this.__f_a_263b1a4bcb78.updateCommands();
         }
      }
   }

   public void removeCommand(Command var1) {
      if (this.itemCommands.contains(var1)) {
         if (var1 == this.__f_a_88addbe28c8a) {
            this.__f_a_88addbe28c8a = null;
         }

         this.itemCommands.remove(var1);
         if (this.__f_a_263b1a4bcb78 != null && Emulator.getCurrentDisplay().getCurrent() == this.__f_a_263b1a4bcb78) {
            this.__f_a_263b1a4bcb78.updateCommands();
         }
      }
   }

   public void setItemCommandListener(ItemCommandListener var1) {
      if (this.__f_a_263b1a4bcb78 instanceof Alert) {
         throw new IllegalStateException();
      } else {
         this.itemCommandListener = var1;
      }
   }

   protected void itemApplyCommand() {
      if (this.itemCommandListener != null && this.__f_a_88addbe28c8a != null) {
         this.itemCommandListener.commandAction(this.__f_a_88addbe28c8a, this);
      }
   }

   public int getPreferredWidth() {
      return this.__f_c_a83dd0ccbffe != -1 ? this.__f_c_a83dd0ccbffe : this.__f_a_28f5b604679c[2];
   }

   public int getPreferredHeight() {
      return this.__f_d_a83dd0ccbffe != -1 ? this.__f_d_a83dd0ccbffe : this.__f_a_28f5b604679c[3];
   }

   public void setPreferredSize(int var1, int var2) {
      if (this.__f_a_263b1a4bcb78 instanceof Alert) {
         throw new IllegalStateException();
      } else {
         this.__f_c_a83dd0ccbffe = var1;
         this.__f_d_a83dd0ccbffe = var2;
      }
   }

   public int getMinimumWidth() {
      return 0;
   }

   public int getMinimumHeight() {
      return 0;
   }

   public void setDefaultCommand(Command var1) {
      if (this.__f_a_263b1a4bcb78 instanceof Alert) {
         throw new IllegalStateException();
      } else {
         this.__f_a_88addbe28c8a = var1;
         if (var1 != null) {
            this.addCommand(var1);
         }
      }
   }

   public void notifyStateChanged() {
      if (!(this.__f_a_263b1a4bcb78 instanceof Form)) {
         throw new IllegalStateException();
      } else {
         ((Form)this.__f_a_263b1a4bcb78).__f_a_9e7cff8bd8f4.itemStateChanged(this);
      }
   }

   protected void focus() {
      this.__f_a_bbeebd879e1d = true;
      if (this.__f_a_263b1a4bcb78 != null) {
         this.__f_a_263b1a4bcb78.setItemCommands(this);
      }
   }

   protected void defocus() {
      this.__f_a_bbeebd879e1d = false;
      if (this.__f_a_263b1a4bcb78 != null) {
         this.__f_a_263b1a4bcb78.removeItemCommands(this);
      }
   }

   protected void paint(Graphics var1) {
      var1.setColor(-16777216);
      if (this.__f_a_bbeebd879e1d) {
         Recovered_e3fb830b131a.__m_a_2dd115ef9eb8(
            var1, this.__f_a_28f5b604679c[0], this.__f_a_28f5b604679c[1], this.__f_a_28f5b604679c[2], this.__f_a_28f5b604679c[3]
         );
      }
   }

   protected void layout() {
      this.__f_a_28f5b604679c[0] = 0;
      this.__f_a_28f5b604679c[1] = 0;
      this.__f_a_28f5b604679c[2] = this.__f_a_263b1a4bcb78.__f_a_28f5b604679c[2];
      this.__f_a_28f5b604679c[3] = Screen.__f_d_a83dd0ccbffe;
   }

   protected int getcurPage() {
      return this.__f_b_28f5b604679c != null && this.__f_b_28f5b604679c.length > 0 ? this.__f_b_28f5b604679c[this.__f_e_a83dd0ccbffe] : 0;
   }

   protected boolean scrollUp() {
      if (this.__f_b_28f5b604679c != null && this.__f_b_28f5b604679c.length > 0 && this.__f_e_a83dd0ccbffe > 0) {
         --this.__f_e_a83dd0ccbffe;
         return false;
      } else {
         return true;
      }
   }

   protected boolean scrollDown() {
      if (this.__f_b_28f5b604679c != null && this.__f_b_28f5b604679c.length > 0 && this.__f_e_a83dd0ccbffe < this.__f_b_28f5b604679c.length - 1) {
         ++this.__f_e_a83dd0ccbffe;
         return false;
      } else {
         return true;
      }
   }

   protected void pointerPressed(int var1, int var2) {
   }
}
