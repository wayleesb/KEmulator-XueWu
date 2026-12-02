package javax.microedition.lcdui;

import emulator.Emulator;

public class TextBox extends Screen {
   private TextField __f_a_262bf21a2c84;

   public TextBox(String var1, String var2, int var3, int var4) {
      super(var1);
      this.__f_a_262bf21a2c84 = new TextField(null, var2, var3, var4);
      super.__f_a_9710203407b8.add(this.__f_a_262bf21a2c84);
      this.__f_a_262bf21a2c84.__f_a_263b1a4bcb78 = this;
      this.__f_a_262bf21a2c84.isTextBox = true;
      this.__f_a_262bf21a2c84.__f_b_bbeebd879e1d = true;
      this.__f_a_262bf21a2c84.__f_a_bbeebd879e1d = true;
      this.__f_a_262bf21a2c84.__f_a_263b1a4bcb78.setItemCommands(this.__f_a_262bf21a2c84);
   }

   protected void foucsCaret() {
      this.__f_a_262bf21a2c84.__f_a_263b1a4bcb78.setItemCommands(this.__f_a_262bf21a2c84);
      Emulator.getEmulator().getScreen().getCaret().foucsItem(this.__f_a_262bf21a2c84, super.__f_a_28f5b604679c[0] + 4, Screen.__f_d_a83dd0ccbffe + 4);
   }

   public String getString() {
      return this.__f_a_262bf21a2c84.getString();
   }

   public void setString(String var1) {
      this.__f_a_262bf21a2c84.setString(var1);
   }

   public int getChars(char[] var1) {
      return this.__f_a_262bf21a2c84.getChars(var1);
   }

   public void setChars(char[] var1, int var2, int var3) {
      this.__f_a_262bf21a2c84.setChars(var1, var2, var3);
   }

   public void insert(String var1, int var2) {
      this.__f_a_262bf21a2c84.insert(var1, var2);
   }

   public void insert(char[] var1, int var2, int var3, int var4) {
      this.__f_a_262bf21a2c84.insert(var1, var2, var3, var4);
   }

   public void delete(int var1, int var2) {
      this.__f_a_262bf21a2c84.delete(var1, var2);
   }

   public int getMaxSize() {
      return this.__f_a_262bf21a2c84.getMaxSize();
   }

   public int setMaxSize(int var1) {
      return this.__f_a_262bf21a2c84.setMaxSize(var1);
   }

   public int size() {
      return this.__f_a_262bf21a2c84.size();
   }

   public int getCaretPosition() {
      return this.__f_a_262bf21a2c84.getCaretPosition();
   }

   public void setConstraints(int var1) {
      this.__f_a_262bf21a2c84.setConstraints(var1);
   }

   public int getConstraints() {
      return this.__f_a_262bf21a2c84.getConstraints();
   }

   public void setInitialInputMode(String var1) {
      this.__f_a_262bf21a2c84.setInitialInputMode(var1);
   }

   public void setTitle(String var1) {
      super.setTitle(var1);
   }

   public void setTicker(Ticker var1) {
      super.setTicker(var1);
   }

   protected void paint(Graphics var1) {
      this.layout();
      this.__f_a_262bf21a2c84.paint(var1);
   }

   protected void layout() {
      this.__f_a_262bf21a2c84.layout();
      this.__f_a_262bf21a2c84.__f_a_28f5b604679c[1] = Screen.__f_d_a83dd0ccbffe;
   }
}
