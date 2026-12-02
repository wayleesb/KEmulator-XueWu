package javax.microedition.lcdui;

public class List extends Screen implements Choice {
   public static final Command SELECT_COMMAND = new Command("Select", 1, 0);
   private ChoiceGroup __f_a_436747414c0a;

   public List(String var1, int var2) {
      this(var1, var2, new String[0], new Image[0]);
   }

   public List(String var1, int var2, String[] var3, Image[] var4) {
      super(var1);
      if (var2 != 2 && var2 != 1 && var2 != 3) {
         throw new IllegalArgumentException();
      } else {
         this.__f_a_436747414c0a = new ChoiceGroup(null, var2, var3, var4, true);
         super.__f_a_9710203407b8.add(this.__f_a_436747414c0a);
         this.__f_a_436747414c0a.__f_a_263b1a4bcb78 = this;
         this.__f_a_436747414c0a.__f_c_bbeebd879e1d = true;
         this.__f_a_436747414c0a.__f_b_bbeebd879e1d = true;
         this.__f_a_436747414c0a.focus();
         this.__f_a_436747414c0a.__f_b_88addbe28c8a = SELECT_COMMAND;
         super.addCommand(SELECT_COMMAND);
      }
   }

   public void setSelectCommand(Command var1) {
      if (this.__f_a_436747414c0a.__f_f_a83dd0ccbffe == 3) {
         super.removeCommand(this.__f_a_436747414c0a.__f_b_88addbe28c8a);
         this.__f_a_436747414c0a.__f_b_88addbe28c8a = var1;
         super.addCommand(var1);
      }
   }

   public int append(String var1, Image var2) {
      return this.__f_a_436747414c0a.append(var1, var2);
   }

   public void delete(int var1) {
      this.__f_a_436747414c0a.delete(var1);
   }

   public void deleteAll() {
      this.__f_a_436747414c0a.deleteAll();
   }

   public int getFitPolicy() {
      return this.__f_a_436747414c0a.getFitPolicy();
   }

   public Font getFont(int var1) {
      return this.__f_a_436747414c0a.getFont(var1);
   }

   public Image getImage(int var1) {
      return this.__f_a_436747414c0a.getImage(var1);
   }

   public int getSelectedFlags(boolean[] var1) {
      return this.__f_a_436747414c0a.getSelectedFlags(var1);
   }

   public int getSelectedIndex() {
      return this.__f_a_436747414c0a.getSelectedIndex();
   }

   public String getString(int var1) {
      return this.__f_a_436747414c0a.getString(var1);
   }

   public void insert(int var1, String var2, Image var3) {
      this.__f_a_436747414c0a.insert(var1, var2, var3);
   }

   public boolean isSelected(int var1) {
      return this.__f_a_436747414c0a.isSelected(var1);
   }

   public void set(int var1, String var2, Image var3) {
      this.__f_a_436747414c0a.set(var1, var2, var3);
   }

   public void setFitPolicy(int var1) {
      this.__f_a_436747414c0a.setFitPolicy(var1);
   }

   public void setFont(int var1, Font var2) {
      this.__f_a_436747414c0a.setFont(var1, var2);
   }

   public void setSelectedFlags(boolean[] var1) {
      this.__f_a_436747414c0a.setSelectedFlags(var1);
   }

   public void setSelectedIndex(int var1, boolean var2) {
      this.__f_a_436747414c0a.setSelectedIndex(var1, var2);
   }

   public int size() {
      return this.__f_a_436747414c0a.size();
   }

   protected void paint(Graphics var1) {
      this.layout();
      this.__f_a_436747414c0a.paint(var1);
   }

   protected void layout() {
      this.__f_a_436747414c0a.layout();
      this.__f_a_436747414c0a.__f_a_28f5b604679c[1] = Screen.__f_d_a83dd0ccbffe;
   }
}
