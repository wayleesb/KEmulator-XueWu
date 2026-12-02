package emulator.ui;

import javax.microedition.lcdui.TextField;

public interface ICaret {
   void foucsItem(TextField var1, int var2, int var3);

   void defoucsItem(TextField var1);

   int getCaretPosition();
}
