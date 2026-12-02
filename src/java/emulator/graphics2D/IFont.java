package emulator.graphics2D;

public interface IFont {
   int charWidth(char var1);

   int stringWidth(String var1);

   int getHeight();

   int getAscent();
}
