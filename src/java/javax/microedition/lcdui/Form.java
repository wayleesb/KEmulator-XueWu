package javax.microedition.lcdui;

import emulator.lcdui.Recovered_621ef7b5f1d5;

public class Form extends Screen {
   ItemStateListener __f_a_9e7cff8bd8f4;

   public Form(String var1) {
      this(var1, null);
   }

   public Form(String var1, Item[] var2) {
      super(var1);
      if (var2 != null) {
         for(int var3 = 0; var3 < var2.length; ++var3) {
            if (var2[var3] == null) {
               throw new NullPointerException();
            }

            if (var2[var3].__f_a_263b1a4bcb78 != null) {
               throw new IllegalStateException();
            }

            super.__f_a_9710203407b8.add(var2[var3]);
            var2[var3].__f_a_263b1a4bcb78 = this;
         }
      }
   }

   public int append(Item var1) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (var1.__f_a_263b1a4bcb78 != null) {
         throw new IllegalStateException();
      } else {
         super.__f_a_9710203407b8.add(var1);
         var1.__f_a_263b1a4bcb78 = this;
         return super.__f_a_9710203407b8.size() - 1;
      }
   }

   public int append(String var1) {
      StringItem var2 = new StringItem(null, var1);
      super.__f_a_9710203407b8.add(var2);
      var2.__f_a_263b1a4bcb78 = this;
      return super.__f_a_9710203407b8.size() - 1;
   }

   public int append(Image var1) {
      ImageItem var2 = new ImageItem(null, var1, 0, null);
      super.__f_a_9710203407b8.add(var2);
      var2.__f_a_263b1a4bcb78 = this;
      return super.__f_a_9710203407b8.size() - 1;
   }

   public void insert(int var1, Item var2) {
      if (var2 == null) {
         throw new NullPointerException();
      } else if (var2.__f_a_263b1a4bcb78 != null) {
         throw new IllegalStateException();
      } else {
         super.__f_a_9710203407b8.insertElementAt(var2, var1);
         var2.__f_a_263b1a4bcb78 = this;
      }
   }

   public void delete(int var1) {
      if (var1 >= 0 && var1 < super.__f_a_9710203407b8.size()) {
         ((Item)super.__f_a_9710203407b8.get(var1)).__f_a_263b1a4bcb78 = null;
         super.__f_a_9710203407b8.remove(var1);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void deleteAll() {
      for(int var1 = 0; var1 < super.__f_a_9710203407b8.size(); ++var1) {
         ((Item)super.__f_a_9710203407b8.get(var1)).__f_a_263b1a4bcb78 = null;
      }

      super.__f_a_9710203407b8.removeAllElements();
   }

   public void set(int var1, Item var2) {
      if (var1 < 0 || var1 >= super.__f_a_9710203407b8.size()) {
         throw new IndexOutOfBoundsException();
      } else if (var2 == null) {
         throw new NullPointerException();
      } else if (var2.__f_a_263b1a4bcb78 != null) {
         throw new IllegalStateException();
      } else {
         ((Item)super.__f_a_9710203407b8.get(var1)).__f_a_263b1a4bcb78 = null;
         super.__f_a_9710203407b8.set(var1, var2);
         var2.__f_a_263b1a4bcb78 = null;
      }
   }

   public Item get(int var1) {
      if (var1 >= 0 && var1 < super.__f_a_9710203407b8.size()) {
         return (Item)super.__f_a_9710203407b8.get(var1);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public void setItemStateListener(ItemStateListener var1) {
      this.__f_a_9e7cff8bd8f4 = var1;
   }

   public int size() {
      return super.__f_a_9710203407b8.size();
   }

   public int getWidth() {
      return super.getWidth();
   }

   public int getHeight() {
      return super.getHeight();
   }

   protected void paint(Graphics var1) {
      this.layout();

      for(int var2 = 0; var2 < super.__f_a_9710203407b8.size(); ++var2) {
         Item var3;
         if ((var3 = (Item)super.__f_a_9710203407b8.get(var2)).__f_b_bbeebd879e1d) {
            var3.paint(var1);
         }
      }
   }

   protected void layout() {
      if (super.__f_e_a83dd0ccbffe != -1) {
         int var1 = Screen.__f_d_a83dd0ccbffe;

         for(int var2 = 0; var2 < super.__f_a_9710203407b8.size(); ++var2) {
            Item var3 = (Item)super.__f_a_9710203407b8.get(var2);
            Item var10000;
            boolean var10001;
            if (var2 < super.__f_e_a83dd0ccbffe) {
               var10000 = var3;
               var10001 = false;
            } else {
               var3.layout();
               var3.__f_a_28f5b604679c[1] = var1;
               var1 += var3.__f_a_28f5b604679c[3];
               var10000 = var3;
               var10001 = Recovered_621ef7b5f1d5.__m_a_bbcde9f8470d(super.__f_a_28f5b604679c, var3.__f_a_28f5b604679c);
            }

            var10000.__f_b_bbeebd879e1d = var10001;
         }
      } else {
         int var4 = Screen.__f_d_a83dd0ccbffe + super.__f_a_28f5b604679c[3];

         for(int var6 = super.__f_a_9710203407b8.size() - 1; var6 >= 0; --var6) {
            Item var8 = (Item)super.__f_a_9710203407b8.get(var6);
            Item var10;
            boolean var11;
            if (var6 > super.__f_f_a83dd0ccbffe) {
               var10 = var8;
               var11 = true;
            } else {
               var8.layout();
               var8.__f_a_28f5b604679c[1] = var4 - var8.__f_a_28f5b604679c[3];
               var4 -= var8.__f_a_28f5b604679c[3];
               var10 = var8;
               var11 = Recovered_621ef7b5f1d5.__m_a_bbcde9f8470d(super.__f_a_28f5b604679c, var8.__f_a_28f5b604679c);
            }

            var10.__f_b_bbeebd879e1d = var11;
         }

         var4 = Screen.__f_d_a83dd0ccbffe;

         for(int var7 = 0; var7 < super.__f_a_9710203407b8.size(); ++var7) {
            Item var9;
            if ((var9 = (Item)super.__f_a_9710203407b8.get(var7)).__f_b_bbeebd879e1d) {
               var9.layout();
               var9.__f_a_28f5b604679c[1] = var4;
               var4 += var9.__f_a_28f5b604679c[3];
               var9.__f_b_bbeebd879e1d = Recovered_621ef7b5f1d5.__m_a_bbcde9f8470d(super.__f_a_28f5b604679c, var9.__f_a_28f5b604679c);
            }
         }
      }
   }
}
