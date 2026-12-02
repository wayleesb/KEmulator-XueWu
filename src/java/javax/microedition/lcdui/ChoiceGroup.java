package javax.microedition.lcdui;

import emulator.lcdui.Recovered_201966d28b65;
import emulator.lcdui.Recovered_621ef7b5f1d5;
import emulator.lcdui.Recovered_e3fb830b131a;
import java.util.Vector;

public class ChoiceGroup extends Item implements Choice {
   boolean __f_c_bbeebd879e1d;
   int __f_f_a83dd0ccbffe;
   private int __f_i_a83dd0ccbffe;
   private Vector __f_a_9710203407b8;
   boolean __f_d_bbeebd879e1d;
   int __f_g_a83dd0ccbffe;
   int __f_h_a83dd0ccbffe;
   Command __f_b_88addbe28c8a;

   public ChoiceGroup(String var1, int var2) {
      this(var1, var2, new String[0], null);
   }

   public ChoiceGroup(String var1, int var2, String[] var3, Image[] var4) {
      this(var1, var2, var3, var4, false);
   }

   ChoiceGroup(String var1, int var2, String[] var3, Image[] var4, boolean var5) {
      super(var1);
      if (var2 != 2 && var2 != 1 && (var2 != 3 || !var5) && var2 != 4) {
         throw new IllegalArgumentException();
      } else {
         for(int var6 = 0; var6 < var3.length; ++var6) {
            if (var3[var6] == null) {
               throw new NullPointerException();
            }
         }

         if (var4 != null && var3.length != var4.length) {
            throw new IllegalArgumentException();
         } else {
            this.__f_f_a83dd0ccbffe = var2;
            this.__f_i_a83dd0ccbffe = 0;
            this.__f_a_9710203407b8 = new Vector();

            for(int var7 = 0; var7 < var3.length; ++var7) {
               this.__f_a_9710203407b8.add(new Recovered_a7481bfdc405(var3[var7], var4 == null ? null : var4[var7], null, this));
            }

            if (this.__f_a_9710203407b8.size() > 0) {
               ((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(0)).__f_a_bbeebd879e1d = true;
            }
         }
      }
   }

   public int append(String var1, Image var2) {
      if (var1 == null) {
         throw new NullPointerException();
      } else {
         this.__f_a_9710203407b8.add(new Recovered_a7481bfdc405(var1, var2, null, this));
         return this.__f_a_9710203407b8.size() - 1;
      }
   }

   public void delete(int var1) {
      if (var1 >= 0 && var1 < this.__f_a_9710203407b8.size()) {
         this.__f_a_9710203407b8.remove(var1);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void deleteAll() {
      this.__f_a_9710203407b8.removeAllElements();
   }

   public void setFitPolicy(int var1) {
      this.__f_i_a83dd0ccbffe = var1;
   }

   public int getFitPolicy() {
      return this.__f_i_a83dd0ccbffe;
   }

   public void setFont(int var1, Font var2) {
      if (var1 >= 0 && var1 < this.__f_a_9710203407b8.size()) {
         ((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var1)).__f_a_1fbb70e34db5 = var2;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public Font getFont(int var1) {
      return ((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var1)).__f_a_1fbb70e34db5;
   }

   public Image getImage(int var1) {
      return ((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var1)).__f_a_53eb68498d4b;
   }

   public String getString(int var1) {
      return ((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var1)).__f_a_388008bbb2ba;
   }

   public void insert(int var1, String var2, Image var3) {
      if (var2 == null) {
         throw new NullPointerException();
      } else {
         this.__f_a_9710203407b8.insertElementAt(new Recovered_a7481bfdc405(var2, var3, null, this), var1);
      }
   }

   public void set(int var1, String var2, Image var3) {
      if (var2 == null) {
         throw new NullPointerException();
      } else {
         this.__f_a_9710203407b8.set(var1, new Recovered_a7481bfdc405(var2, var3, null, this));
      }
   }

   public void setSelectedFlags(boolean[] var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.length < this.__f_a_9710203407b8.size()) {
         throw new IllegalArgumentException();
      } else {
         if (this.__f_f_a83dd0ccbffe != 2) {
            boolean var2 = false;

            for(int var3 = 0; var3 < this.__f_a_9710203407b8.size(); ++var3) {
               if (!var2 && var1[var3]) {
                  ((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var3)).__f_a_bbeebd879e1d = true;
                  var2 = true;
               } else {
                  ((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var3)).__f_a_bbeebd879e1d = false;
               }
            }

            if (!var2 && this.__f_a_9710203407b8.size() > 0) {
               ((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(0)).__f_a_bbeebd879e1d = true;
               return;
            }
         } else {
            for(int var4 = 0; var4 < this.__f_a_9710203407b8.size(); ++var4) {
               ((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var4)).__f_a_bbeebd879e1d = var1[var4];
            }
         }
      }
   }

   public int getSelectedFlags(boolean[] var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.length < this.__f_a_9710203407b8.size()) {
         throw new IllegalArgumentException();
      } else {
         int var2 = 0;

         for(int var3 = 0; var3 < this.__f_a_9710203407b8.size(); ++var3) {
            var1[var3] = ((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var3)).__f_a_bbeebd879e1d;
            if (var1[var3]) {
               ++var2;
            }
         }

         return var2;
      }
   }

   public int getSelectedIndex() {
      if (this.__f_f_a83dd0ccbffe != 2) {
         for(int var1 = 0; var1 < this.__f_a_9710203407b8.size(); ++var1) {
            if (((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var1)).__f_a_bbeebd879e1d) {
               return var1;
            }
         }
      }

      return 0;
   }

   public boolean isSelected(int var1) {
      return ((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var1)).__f_a_bbeebd879e1d;
   }

   public void setSelectedIndex(int var1, boolean var2) {
      if (var1 >= 0 && var1 < this.__f_a_9710203407b8.size()) {
         if (this.__f_f_a83dd0ccbffe != 2) {
            for(int var3 = 0; var3 < this.__f_a_9710203407b8.size(); ++var3) {
               Recovered_a7481bfdc405 var10000;
               boolean var10001;
               if (var3 == var1) {
                  var10000 = (Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var3);
                  var10001 = true;
               } else {
                  var10000 = (Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var3);
                  var10001 = false;
               }

               var10000.__f_a_bbeebd879e1d = var10001;
            }
         } else {
            ((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var1)).__f_a_bbeebd879e1d = var2;
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int size() {
      return this.__f_a_9710203407b8.size();
   }

   protected void itemApplyCommand() {
      super.itemApplyCommand();
      if (this.__f_c_bbeebd879e1d && this.__f_b_88addbe28c8a != null) {
         super.__f_a_263b1a4bcb78.__f_a_a9dbf6a5764d.commandAction(this.__f_b_88addbe28c8a, super.__f_a_263b1a4bcb78);
      }

      if (this.__f_f_a83dd0ccbffe == 1) {
         this.setSelectedIndex(super.__f_e_a83dd0ccbffe, true);
      } else if (this.__f_f_a83dd0ccbffe == 2) {
         this.setSelectedIndex(super.__f_e_a83dd0ccbffe, !this.isSelected(super.__f_e_a83dd0ccbffe));
      } else {
         if (this.__f_f_a83dd0ccbffe == 4) {
            if (this.__f_d_bbeebd879e1d) {
               this.setSelectedIndex(super.__f_e_a83dd0ccbffe, true);
            }

            this.__f_d_bbeebd879e1d = !this.__f_d_bbeebd879e1d;
         }
      }
   }

   protected void paint(Graphics var1) {
      if (!this.__f_c_bbeebd879e1d) {
         super.paint(var1);
      } else {
         var1.setColor(-16777216);
      }

      int var2 = super.__f_a_28f5b604679c[1];
      if (super.__f_a_0447afade992 != null && super.__f_a_0447afade992.length > 0) {
         var1.setFont(Item.__f_a_1fbb70e34db5);

         for(int var3 = 0; var3 < super.__f_a_0447afade992.length; ++var3) {
            var1.drawString(super.__f_a_0447afade992[var3], super.__f_a_28f5b604679c[0] + 4, var2 + 2, 0);
            var2 += Item.__f_a_1fbb70e34db5.getHeight() + 4;
         }
      }

      if (this.__f_a_9710203407b8.size() > 0) {
         switch(this.__f_f_a83dd0ccbffe) {
            case 1:
            case 2:
            case 3:
               for(int var7 = 0; var7 < this.__f_a_9710203407b8.size(); ++var7) {
                  Recovered_a7481bfdc405 var8;
                  if ((var8 = (Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var7)).__f_b_bbeebd879e1d) {
                     var8.__m_a_76357cb74624(var1, super.__f_a_bbeebd879e1d && var7 == super.__f_e_a83dd0ccbffe);
                  }
               }
               break;
            case 4:
               if (this.__f_d_bbeebd879e1d && super.__f_b_28f5b604679c != null) {
                  this.__f_g_a83dd0ccbffe = Math.max(super.__f_a_28f5b604679c[1] - this.__f_h_a83dd0ccbffe / 2 - 4, 0);
                  Recovered_a7481bfdc405 var5 = (Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(0);
                  Recovered_e3fb830b131a.__m_a_2dd115ef9eb8(
                     var1, var5.__f_a_28f5b604679c[0], this.__f_g_a83dd0ccbffe - 2, var5.__f_a_28f5b604679c[2], this.__f_h_a83dd0ccbffe + 2
                  );

                  for(int var4 = 0; var4 < this.__f_a_9710203407b8.size(); ++var4) {
                     if ((var5 = (Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var4)).__f_b_bbeebd879e1d) {
                        var5.__m_a_76357cb74624(var1, var4 == super.__f_e_a83dd0ccbffe);
                     }
                  }
               } else {
                  ((Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(super.__f_e_a83dd0ccbffe)).__m_a_76357cb74624(var1, super.__f_a_bbeebd879e1d);
               }
         }
      }
   }

   protected void layout() {
      super.layout();
      int var1 = 0;
      if (super.__f_a_388008bbb2ba != null) {
         int var2 = this.getPreferredWidth() - 8;
         super.__f_a_0447afade992 = Recovered_201966d28b65.__m_a_5f66dc66f639(super.__f_a_388008bbb2ba, Item.__f_a_1fbb70e34db5, var2, var2);
         var1 = (Item.__f_a_1fbb70e34db5.getHeight() + 4) * super.__f_a_0447afade992.length;
      } else {
         super.__f_a_0447afade992 = null;
      }

      switch(this.__f_f_a83dd0ccbffe) {
         case 1:
         case 2:
         case 3:
            super.__f_b_28f5b604679c = new int[this.__f_a_9710203407b8.size()];

            for(int var8 = 0; var8 < this.__f_a_9710203407b8.size(); ++var8) {
               Recovered_a7481bfdc405 var10;
               (var10 = (Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var8)).__m_a_da8c82d5d403();
               var10.__f_a_28f5b604679c[1] = var1;
               var1 += var10.__f_a_28f5b604679c[3];
               super.__f_b_28f5b604679c[var8] = var8;
               if (this.__f_f_a83dd0ccbffe == 3 && var8 == super.__f_e_a83dd0ccbffe) {
                  this.setSelectedIndex(var8, true);
               }
            }
            break;
         case 4:
            Recovered_a7481bfdc405 var5;
            (var5 = (Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(this.getSelectedIndex())).__m_a_da8c82d5d403();
            var1 += var5.__f_a_28f5b604679c[3];
            if (this.__f_d_bbeebd879e1d) {
               super.__f_b_28f5b604679c = new int[this.__f_a_9710203407b8.size()];
               this.__f_h_a83dd0ccbffe = 0;

               for(int var3 = 0; var3 < this.__f_a_9710203407b8.size(); ++var3) {
                  var5 = (Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var3);
                  this.__f_h_a83dd0ccbffe += var5.__f_a_28f5b604679c[3];
               }

               int var9 = 0;

               for(int var4 = 0; var4 < this.__f_a_9710203407b8.size(); super.__f_b_28f5b604679c[var4] = var4++) {
                  (var5 = (Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var4)).__m_a_da8c82d5d403();
                  var5.__f_a_28f5b604679c[1] = var9;
                  var9 += var5.__f_a_28f5b604679c[3];
                  var5.__f_a_28f5b604679c[0] = super.__f_a_263b1a4bcb78.__f_a_28f5b604679c[2] / 4;
                  var5.__f_a_28f5b604679c[2] = super.__f_a_263b1a4bcb78.__f_a_28f5b604679c[2] / 2;
               }
            } else {
               super.__f_b_28f5b604679c = null;
               this.__f_h_a83dd0ccbffe = -1;
               this.__f_g_a83dd0ccbffe = var1 - var5.__f_a_28f5b604679c[3];
            }
      }

      super.__f_a_28f5b604679c[3] = Math.min(var1, super.__f_a_263b1a4bcb78.__f_a_28f5b604679c[3]);
   }

   protected boolean scrollUp() {
      if (this.__f_f_a83dd0ccbffe == 4 && this.__f_d_bbeebd879e1d) {
         if (super.scrollUp()) {
            super.__f_e_a83dd0ccbffe = super.__f_b_28f5b604679c.length - 1;
         }

         return false;
      } else {
         return super.scrollUp();
      }
   }

   protected boolean scrollDown() {
      if (this.__f_f_a83dd0ccbffe == 4 && this.__f_d_bbeebd879e1d) {
         if (super.scrollDown()) {
            super.__f_e_a83dd0ccbffe = 0;
         }

         return false;
      } else {
         return super.scrollDown();
      }
   }

   protected void pointerPressed(int var1, int var2) {
      int[] var3 = new int[4];

      for(int var4 = 0; var4 < this.__f_a_9710203407b8.size(); ++var4) {
         Recovered_a7481bfdc405 var5;
         System.arraycopy((var5 = (Recovered_a7481bfdc405)this.__f_a_9710203407b8.get(var4)).__f_a_28f5b604679c, 0, var3, 0, 4);
         var3[1] += this.__f_d_bbeebd879e1d ? this.__f_g_a83dd0ccbffe : super.__f_a_28f5b604679c[1];
         if (var5.__f_b_bbeebd879e1d && Recovered_621ef7b5f1d5.__m_a_4831b05f764d(var3, var1, var2)) {
            super.__f_e_a83dd0ccbffe = var4;
         }
      }
   }
}
