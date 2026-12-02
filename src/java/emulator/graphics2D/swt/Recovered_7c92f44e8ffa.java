package emulator.graphics2D.swt;

import emulator.graphics2D.IFont;
import org.eclipse.swt.graphics.Font;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Recovered_46c488d7f585;

public final class Recovered_7c92f44e8ffa implements IFont {
   private Font __f_a_ec17311a463c;
   private Recovered_46c488d7f585 __f_a_a70b390d455d;

   public Recovered_7c92f44e8ffa(String var1, int var2, int var3) {
      this.__f_a_ec17311a463c = new Font(null, var1, var2, var3);
      this.__f_a_a70b390d455d = new Recovered_46c488d7f585(new Image(null, 1, 1));
      this.__f_a_a70b390d455d.setFont(this.__f_a_ec17311a463c);
   }

   public final void finalize() {
      if (this.__f_a_ec17311a463c != null && !this.__f_a_ec17311a463c.isDisposed()) {
         this.__f_a_ec17311a463c.dispose();
      }

      if (this.__f_a_a70b390d455d != null && !this.__f_a_a70b390d455d.isDisposed()) {
         this.__f_a_a70b390d455d.dispose();
      }
   }

   public final Font __m_a_183d909d57ae() {
      return this.__f_a_ec17311a463c;
   }

   public final int charWidth(char var1) {
      return this.__f_a_a70b390d455d.getCharWidth(var1);
   }

   public final int stringWidth(String var1) {
      return this.__f_a_a70b390d455d.stringExtent(var1).__f_x_a83dd0ccbffe;
   }

   public final int getHeight() {
      return this.__f_a_a70b390d455d.getFontMetrics().getHeight();
   }

   public final int getAscent() {
      return this.__f_a_a70b390d455d.getFontMetrics().getAscent();
   }
}
