package javax.microedition.lcdui;

import emulator.Recovered_a85676b0b1eb;
import emulator.lcdui.Recovered_621ef7b5f1d5;
import emulator.lcdui.Recovered_e3fb830b131a;
import java.util.Vector;

public abstract class Screen extends Displayable {
   static final Font __f_a_1fbb70e34db5 = Font.getDefaultFont();
   static final int __f_c_a83dd0ccbffe = __f_a_1fbb70e34db5.getHeight();
   static final int __f_d_a83dd0ccbffe = __f_c_a83dd0ccbffe + 4;
   Vector __f_a_9710203407b8;
   int __f_e_a83dd0ccbffe;
   int __f_f_a83dd0ccbffe;
   private long __f_a_6da43b944e49;

   Screen() {
      this("");
   }

   Screen(String var1) {
      super.__f_b_388008bbb2ba = var1 == null ? "" : var1;
      this.__f_a_9710203407b8 = new Vector();
      this.__f_e_a83dd0ccbffe = 0;
      this.__f_f_a83dd0ccbffe = -1;
   }

   public void invokeKeyPressed(int var1) {
      long var2;
      if ((var2 = System.currentTimeMillis()) - this.__f_a_6da43b944e49 >= 100L) {
         this.__f_a_6da43b944e49 = var2;
         if (super.__f_a_bbeebd879e1d) {
            label120: {
               int var6;
               if (var1 >= 49 && var1 <= 57) {
                  if ((var6 = var1 - 49 + 1) >= super.__f_b_9710203407b8.size()) {
                     break label120;
                  }
               } else {
                  if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(1)) {
                     if (super.__f_g_a83dd0ccbffe > 0) {
                        --super.__f_g_a83dd0ccbffe;
                     }
                     break label120;
                  }

                  if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(6)) {
                     if (super.__f_g_a83dd0ccbffe < super.__f_b_9710203407b8.size() - 2) {
                        ++super.__f_g_a83dd0ccbffe;
                     }
                     break label120;
                  }

                  if (var1 != Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(8) || (var6 = super.__f_g_a83dd0ccbffe + 1) >= super.__f_b_9710203407b8.size()) {
                     break label120;
                  }
               }

               super.__f_a_a9dbf6a5764d.commandAction((Command)super.__f_b_9710203407b8.get(var6), this);
               super.__f_a_bbeebd879e1d = false;
            }

            this.refreshSoftMenu();
         } else if (super.__f_a_59fae146d14a == null
            || !(super.__f_a_59fae146d14a instanceof CustomItem)
            || !((CustomItem)super.__f_a_59fae146d14a).callTraverse(var1)) {
            if (super.__f_a_59fae146d14a != null && var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(8)) {
               super.__f_a_59fae146d14a.itemApplyCommand();
            } else {
               Screen var7;
               int var9;
               if (var1 == Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(1)) {
                  if (this.__f_a_9710203407b8.size() <= 0) {
                     return;
                  }

                  int var4 = this.__f_a_9710203407b8.indexOf(super.__f_a_59fae146d14a);
                  if (super.__f_a_59fae146d14a != null) {
                     if (!super.__f_a_59fae146d14a.scrollUp()) {
                        return;
                     }

                     super.__f_a_59fae146d14a.defocus();
                  }

                  Vector var10001;
                  int var10002;
                  if (var4 == -1) {
                     var7 = this;
                     var10001 = this.__f_a_9710203407b8;
                     var10002 = this.__f_a_9710203407b8.size() - 1;
                  } else if (var4 > 0) {
                     var7 = this;
                     var10001 = this.__f_a_9710203407b8;
                     var10002 = var4 - 1;
                  } else {
                     var7 = this;
                     var10001 = this.__f_a_9710203407b8;
                     var10002 = 0;
                  }

                  var7.__f_a_59fae146d14a = (Item)var10001.get(var10002);
                  super.__f_a_59fae146d14a.focus();
                  if (super.__f_a_59fae146d14a.__f_b_bbeebd879e1d) {
                     return;
                  }

                  this.__f_e_a83dd0ccbffe = this.__f_a_9710203407b8.indexOf(super.__f_a_59fae146d14a);
                  var7 = this;
                  var9 = -1;
               } else {
                  if (var1 != Recovered_a85676b0b1eb.__m_a_0f7a48eca20d(6) || this.__f_a_9710203407b8.size() <= 0) {
                     return;
                  }

                  int var5 = this.__f_a_9710203407b8.indexOf(super.__f_a_59fae146d14a);
                  if (super.__f_a_59fae146d14a != null) {
                     if (!super.__f_a_59fae146d14a.scrollDown()) {
                        return;
                     }

                     super.__f_a_59fae146d14a.defocus();
                  }

                  Vector var10;
                  int var11;
                  if (var5 == -1) {
                     var7 = this;
                     var10 = this.__f_a_9710203407b8;
                     var11 = 0;
                  } else if (var5 < this.__f_a_9710203407b8.size() - 1) {
                     var7 = this;
                     var10 = this.__f_a_9710203407b8;
                     var11 = var5 + 1;
                  } else {
                     var7 = this;
                     var10 = this.__f_a_9710203407b8;
                     var11 = this.__f_a_9710203407b8.size() - 1;
                  }

                  var7.__f_a_59fae146d14a = (Item)var10.get(var11);
                  super.__f_a_59fae146d14a.focus();
                  if (super.__f_a_59fae146d14a.__f_b_bbeebd879e1d) {
                     return;
                  }

                  this.__f_e_a83dd0ccbffe = -1;
                  var7 = this;
                  var9 = this.__f_a_9710203407b8.indexOf(super.__f_a_59fae146d14a);
               }

               var7.__f_f_a83dd0ccbffe = var9;
            }
         }
      }
   }

   public void invokeKeyReleased(int var1) {
   }

   public void invokePointerPressed(int var1, int var2) {
      if (super.__f_a_bbeebd879e1d) {
         int var12 = super.__f_h_a83dd0ccbffe >> 1;
         int var13 = __f_d_a83dd0ccbffe;
         int var5;
         int var6 = (var5 = super.__f_b_9710203407b8.size() - 1) * var13;
         int var7 = var12 - 1;
         int var8 = super.__f_i_a83dd0ccbffe - var6 - 1;
         int[] var9;
         if (Recovered_621ef7b5f1d5.__m_a_4831b05f764d(var9 = new int[]{var7, var8, var12, var6}, var1, var2)) {
            var9[0] = var7;
            var9[1] = var8;
            var9[2] = var12;
            var9[3] = var13;

            for(int var10 = 0; var10 < var5; var9[1] += var13) {
               if (Recovered_621ef7b5f1d5.__m_a_4831b05f764d(var9, var1, var2)) {
                  super.__f_a_a9dbf6a5764d.commandAction((Command)super.__f_b_9710203407b8.get(var10 + 1), this);
                  super.__f_a_bbeebd879e1d = false;
                  return;
               }

               ++var10;
            }
         }
      } else {
         ChoiceGroup var3;
         if (super.__f_a_59fae146d14a != null
            && super.__f_a_59fae146d14a instanceof ChoiceGroup
            && (var3 = (ChoiceGroup)super.__f_a_59fae146d14a).__f_d_bbeebd879e1d) {
            super.__f_a_59fae146d14a.pointerPressed(var1, var2);
         } else {
            if (this.__f_a_9710203407b8.size() > 0) {
               for(int var11 = 0; var11 < this.__f_a_9710203407b8.size(); ++var11) {
                  Item var4;
                  if ((var4 = (Item)this.__f_a_9710203407b8.get(var11)).__f_b_bbeebd879e1d
                     && Recovered_621ef7b5f1d5.__m_a_4831b05f764d(var4.__f_a_28f5b604679c, var1, var2)) {
                     if (var4 == super.__f_a_59fae146d14a) {
                        super.__f_a_59fae146d14a.pointerPressed(var1, var2);
                        return;
                     }

                     if (super.__f_a_59fae146d14a != null) {
                        super.__f_a_59fae146d14a.defocus();
                     }

                     super.__f_a_59fae146d14a = var4;
                     super.__f_a_59fae146d14a.focus();
                     return;
                  }
               }
            }
         }
      }
   }

   public void invokePointerReleased(int var1, int var2) {
   }

   public void invokePointerDragged(int var1, int var2) {
   }

   protected abstract void paint(Graphics var1);

   public void invokePaint(Graphics var1) {
      Displayable.resetXRayGraphics();
      int var2 = var1.getColor();
      int var3 = var1.getStrokeStyle();
      Font var4 = var1.getFont();
      var1.setFont(__f_a_1fbb70e34db5);
      var1.setStrokeStyle(0);
      Recovered_e3fb830b131a.__m_a_d39c3fa751d7(var1, 0, 0, super.__f_h_a83dd0ccbffe, super.__f_i_a83dd0ccbffe, false);
      this.drawTitleBar(var1);
      this.paint(var1);
      this.drawScrollBar(var1);
      this.paintTicker(var1);
      this.paintSoftMenu(var1);
      var1.setColor(var2);
      var1.setFont(var4);
      var1.setStrokeStyle(var3);
   }

   protected void drawTitleBar(Graphics var1) {
      String var3 = String.valueOf(
         super.__f_a_59fae146d14a != null ? this.__f_a_9710203407b8.indexOf(super.__f_a_59fae146d14a) + 1 : this.__f_a_9710203407b8.size()
      );
      int var4 = (__f_d_a83dd0ccbffe >> 1) - 1;
      int var5 = __f_a_1fbb70e34db5.stringWidth(super.__f_b_388008bbb2ba);
      int var6 = __f_a_1fbb70e34db5.stringWidth(var3);
      int var7 = (super.__f_h_a83dd0ccbffe - var5 >> 1) + 2;
      int var8 = super.__f_h_a83dd0ccbffe - var6 - 2;
      var1.setColor(8617456);
      var1.fillRect(2, var4, (super.__f_h_a83dd0ccbffe - var5 >> 1) - 2, 2);
      var1.fillRect(var7 + var5 + 2, var4, var8 - var7 - var5 - 4, 2);
      var1.setColor(-16777216);
      var1.setFont(__f_a_1fbb70e34db5);
      var1.drawString(super.__f_b_388008bbb2ba, var7, 1, 0);
      var1.drawString(var3, var8, 1, 0);
   }

   protected void drawScrollBar(Graphics var1) {
      int var2 = super.__f_a_28f5b604679c[2] + 1;
      int var3 = __f_d_a83dd0ccbffe - 1;
      int var5 = super.__f_a_28f5b604679c[3] - 2;
      int var6 = super.__f_a_59fae146d14a != null ? this.__f_a_9710203407b8.indexOf(super.__f_a_59fae146d14a) : -1;
      Recovered_e3fb830b131a.__m_a_ceddb4d1e2b9(var1, var2, var3, 2, var5, this.__f_a_9710203407b8.size(), var6);
   }
}
