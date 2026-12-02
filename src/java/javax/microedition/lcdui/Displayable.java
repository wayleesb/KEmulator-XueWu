package javax.microedition.lcdui;

import emulator.Emulator;
import emulator.Recovered_30e6e8cf1c5b;
import emulator.Recovered_a85676b0b1eb;
import emulator.Recovered_b68981c32a9a;
import emulator.debug.Profiler;
import emulator.lcdui.Recovered_e3fb830b131a;
import java.util.Vector;

public class Displayable {
   String __f_b_388008bbb2ba;
   Vector __f_b_9710203407b8;
   boolean __f_a_bbeebd879e1d;
   int __f_g_a83dd0ccbffe;
   CommandListener __f_a_a9dbf6a5764d;
   Item __f_a_59fae146d14a = null;
   int __f_h_a83dd0ccbffe;
   int __f_i_a83dd0ccbffe;
   int[] __f_a_28f5b604679c;
   Ticker __f_a_d4971e8b75ef;
   int __f_j_a83dd0ccbffe;
   private static long __f_a_6da43b944e49 = System.currentTimeMillis();
   private static long __f_b_6da43b944e49 = __f_a_6da43b944e49;
   private static int __f_a_a83dd0ccbffe = 0;

   public Displayable() {
      this.__f_a_a9dbf6a5764d = null;
      this.__f_b_9710203407b8 = new Vector();
      this.__f_h_a83dd0ccbffe = Emulator.getEmulator().getScreen().getWidth();
      this.__f_i_a83dd0ccbffe = Emulator.getEmulator().getScreen().getHeight();
      this.__f_a_28f5b604679c = new int[]{0, Screen.__f_d_a83dd0ccbffe, this.__f_h_a83dd0ccbffe - 4, this.__f_i_a83dd0ccbffe - Screen.__f_d_a83dd0ccbffe};
   }

   public int getWidth() {
      return this.__f_h_a83dd0ccbffe;
   }

   public int getHeight() {
      return this.__f_i_a83dd0ccbffe;
   }

   public String getTitle() {
      return this.__f_b_388008bbb2ba;
   }

   public boolean isShown() {
      return Display.__f_a_1e14aca721b6 == this;
   }

   protected void defocus() {
      if (this.__f_a_59fae146d14a != null) {
         this.__f_a_59fae146d14a.defocus();
         this.__f_a_59fae146d14a = null;
      }
   }

   protected void setItemCommands(Item var1) {
      this.__f_a_59fae146d14a = var1;
      if (var1.itemCommands.size() > 0) {
         for(int var2 = 0; var2 < var1.itemCommands.size(); ++var2) {
            this.addCommand((Command)var1.itemCommands.get(var2));
         }
      }
   }

   protected void removeItemCommands(Item var1) {
      if (var1 != null) {
         if (var1.itemCommands.size() > 0) {
            for(int var2 = 0; var2 < var1.itemCommands.size(); ++var2) {
               this.removeCommand((Command)var1.itemCommands.get(var2));
            }
         }

         this.__f_a_59fae146d14a = null;
      }
   }

   protected void updateCommands() {
      String var1 = this.__f_b_9710203407b8.size() > 0 ? this.getLeftSoftCommand().getLongLabel() : "";
      String var2 = this.__f_b_9710203407b8.size() > 2 ? "Menu" : (this.__f_b_9710203407b8.size() < 2 ? "" : this.getRightSoftCommand().getLongLabel());
      Emulator.getEmulator().getScreen().setCommandLeft(var1);
      Emulator.getEmulator().getScreen().setCommandRight(var2);
   }

   protected boolean isCommandsEmpty() {
      return this.__f_b_9710203407b8.isEmpty();
   }

   public void addCommand(Command var1) {
      if (var1 != null && !this.__f_b_9710203407b8.contains(var1)) {
         int var2 = 0;

         Command var3;
         while(
            var2 < this.__f_b_9710203407b8.size()
               && var1.getCommandType() != 7
               && (
                  (var3 = (Command)this.__f_b_9710203407b8.get(var2)).getCommandType() == 7
                     || var1.getCommandType() <= var3.getCommandType()
                        && (var1.getCommandType() != var3.getCommandType() || var1.getPriority() >= var3.getPriority())
               )
         ) {
            ++var2;
         }

         this.__f_b_9710203407b8.add(var2, var1);
         if (Emulator.getCurrentDisplay().getCurrent() == this) {
            this.updateCommands();
         }
      }
   }

   public void removeCommand(Command var1) {
      if (this.__f_b_9710203407b8.contains(var1)) {
         this.__f_b_9710203407b8.remove(var1);
         if (Emulator.getCurrentDisplay().getCurrent() == this) {
            this.updateCommands();
         }
      }
   }

   protected Command getLeftSoftCommand() {
      return this.__f_b_9710203407b8.size() > 0 ? (Command)this.__f_b_9710203407b8.get(0) : null;
   }

   protected Command getRightSoftCommand() {
      return this.__f_b_9710203407b8.size() > 1 ? (Command)this.__f_b_9710203407b8.get(1) : null;
   }

   public boolean handleSoftKeyAction(int var1, boolean var2) {
      if (this.__f_a_a9dbf6a5764d == null && this instanceof Canvas) {
         return false;
      } else if (Recovered_a85676b0b1eb.__m_a_9a6ad9dfe596(var1)) {
         Command var4 = this.getLeftSoftCommand();
         if (var2 && var4 != null) {
            Emulator.getEmulator().getLogStream().println("Left command: " + var4);
            if (this instanceof Alert && var4 == Alert.DISMISS_COMMAND) {
               ((Alert)this).close();
            } else if (this.__f_a_59fae146d14a != null && this.__f_a_59fae146d14a.itemCommands.contains(var4)) {
               this.__f_a_59fae146d14a.itemCommandListener.commandAction(var4, this.__f_a_59fae146d14a);
            } else if (this.__f_a_a9dbf6a5764d != null) {
               this.__f_a_a9dbf6a5764d.commandAction(var4, this);
            }
         }

         return true;
      } else if (!Recovered_a85676b0b1eb.__m_b_9a6ad9dfe596(var1)) {
         return false;
      } else {
         if (this.__f_b_9710203407b8.size() > 2) {
            if (var2 && this.__f_a_bbeebd879e1d) {
               this.__f_a_bbeebd879e1d = false;
               this.refreshSoftMenu();
            } else if (var2) {
               this.__f_a_bbeebd879e1d = true;
               this.__f_g_a83dd0ccbffe = 0;
               this.refreshSoftMenu();
            }
         } else {
            Command var3 = this.getRightSoftCommand();
            if (var2 && var3 != null) {
               Emulator.getEmulator().getLogStream().println("Right command: " + var3);
               if (this instanceof Alert && var3 == Alert.DISMISS_COMMAND) {
                  ((Alert)this).close();
               } else if (this.__f_a_59fae146d14a != null && this.__f_a_59fae146d14a.itemCommands.contains(var3)) {
                  this.__f_a_59fae146d14a.itemCommandListener.commandAction(var3, this.__f_a_59fae146d14a);
               } else if (this.__f_a_a9dbf6a5764d != null) {
                  this.__f_a_a9dbf6a5764d.commandAction(var3, this);
               }
            }
         }

         return true;
      }
   }

   public void setCommandListener(CommandListener var1) {
      this.__f_a_a9dbf6a5764d = var1;
   }

   public void setTitle(String var1) {
      this.__f_b_388008bbb2ba = var1;
   }

   protected void sizeChanged(int var1, int var2) {
   }

   public Ticker getTicker() {
      return this.__f_a_d4971e8b75ef;
   }

   public void setTicker(Ticker var1) {
      this.__f_a_d4971e8b75ef = var1;
      int[] var10000 = this.__f_a_28f5b604679c;
      int var10002;
      int var10003;
      if (this.__f_a_d4971e8b75ef == null) {
         var10002 = this.__f_i_a83dd0ccbffe;
         var10003 = Screen.__f_d_a83dd0ccbffe;
      } else {
         var10002 = this.__f_i_a83dd0ccbffe;
         var10003 = Screen.__f_d_a83dd0ccbffe * 2;
      }

      var10000[3] = var10002 - var10003;
      this.__f_j_a83dd0ccbffe = this.__f_h_a83dd0ccbffe;
   }

   protected void paintTicker(Graphics var1) {
      if (this.__f_a_d4971e8b75ef != null) {
         Recovered_e3fb830b131a.__m_b_2dd115ef9eb8(
            var1, 0, Screen.__f_d_a83dd0ccbffe + this.__f_a_28f5b604679c[3] - 1, this.__f_h_a83dd0ccbffe, Screen.__f_d_a83dd0ccbffe
         );
         var1.setFont(Screen.__f_a_1fbb70e34db5);
         var1.drawString(this.__f_a_d4971e8b75ef.getString(), this.__f_j_a83dd0ccbffe, Screen.__f_d_a83dd0ccbffe + this.__f_a_28f5b604679c[3] - 1 + 2, 0);
         this.__f_j_a83dd0ccbffe -= 5;
         if (this.__f_j_a83dd0ccbffe < -Screen.__f_a_1fbb70e34db5.stringWidth(this.__f_a_d4971e8b75ef.getString())) {
            this.__f_j_a83dd0ccbffe = this.__f_h_a83dd0ccbffe;
         }
      }
   }

   protected void refreshSoftMenu() {
      Recovered_30e6e8cf1c5b var10000;
      byte var10001;
      if (this instanceof Canvas) {
         var10000 = Emulator.getEventQueue();
         var10001 = 1;
      } else {
         if (!(this instanceof Screen)) {
            return;
         }

         var10000 = Emulator.getEventQueue();
         var10001 = 4;
      }

      var10000.__m_a_d00df7729def(var10001);
   }

   protected void paintSoftMenu(Graphics var1) {
      if (this.__f_a_bbeebd879e1d) {
         int var2 = var1.getTranslateX();
         int var3 = var1.getTranslateY();
         int var4 = var1.getClipX();
         int var5 = var1.getClipY();
         int var6 = var1.getClipWidth();
         int var7 = var1.getClipHeight();
         var1.translate(-var2, -var3);
         var1.setClip(0, 0, this.__f_h_a83dd0ccbffe, this.__f_i_a83dd0ccbffe);
         int var8 = this.__f_h_a83dd0ccbffe >> 1;
         int var9 = Screen.__f_d_a83dd0ccbffe;
         int var10;
         int var11 = (var10 = this.__f_b_9710203407b8.size() - 1) * var9;
         int var12 = var8 - 1;
         int var13 = this.__f_i_a83dd0ccbffe - var11 - 1;
         Recovered_e3fb830b131a.__m_a_d39c3fa751d7(var1, var12, var13, var8, var11, true);

         for(int var14 = 0; var14 < var10; var13 += var9) {
            var1.setColor(-16777216);
            if (var14 == this.__f_g_a83dd0ccbffe) {
               Recovered_e3fb830b131a.__m_a_2dd115ef9eb8(var1, var12, var13, var8, var9);
            }

            var1.drawString(var14 + 1 + "." + ((Command)this.__f_b_9710203407b8.get(var14 + 1)).getLongLabel(), var12 + 4, var13 + 2, 0);
            ++var14;
         }

         var1.translate(var2, var3);
         var1.setClip(var4, var5, var6, var7);
      }
   }

   protected static void fpsLimiter() {
      if (Recovered_b68981c32a9a.__f_f_a83dd0ccbffe == 1 && Recovered_b68981c32a9a.__f_d_a83dd0ccbffe <= 50) {
         long var0 = System.currentTimeMillis() - __f_a_6da43b944e49;
         long var2 = (long)(1000 / Recovered_b68981c32a9a.__f_d_a83dd0ccbffe);

         try {
            Thread.sleep(var2 - var0);
         } catch (Exception var5) {
         }
      }

      __f_a_6da43b944e49 = System.currentTimeMillis();
      ++__f_a_a83dd0ccbffe;
      if (__f_a_6da43b944e49 - __f_b_6da43b944e49 > 2000L) {
         Profiler.FPS = (int)((long)(__f_a_a83dd0ccbffe * 1000 + 500) / (__f_a_6da43b944e49 - __f_b_6da43b944e49));
         __f_b_6da43b944e49 = __f_a_6da43b944e49;
         __f_a_a83dd0ccbffe = 0;
      }
   }

   protected static void checkForSteps() {
      if (Recovered_b68981c32a9a.__f_e_a83dd0ccbffe >= 0) {
         if (Recovered_b68981c32a9a.__f_e_a83dd0ccbffe == 0) {
            long var0 = System.currentTimeMillis();

            try {
               while(Recovered_b68981c32a9a.__f_e_a83dd0ccbffe == 0) {
                  Thread.sleep(250L);
               }
            } catch (Exception var3) {
            }

            Recovered_b68981c32a9a.__f_a_6da43b944e49 += System.currentTimeMillis() - var0;
         }

         --Recovered_b68981c32a9a.__f_e_a83dd0ccbffe;
      }
   }

   protected static void resetXRayGraphics() {
      Graphics.resetXRayCache();
   }
}
