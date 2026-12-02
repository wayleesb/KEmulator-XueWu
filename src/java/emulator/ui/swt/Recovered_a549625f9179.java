package emulator.ui.swt;

import emulator.Emulator;
import emulator.Recovered_b756dad47687;
import emulator.ui.ILogStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.PrintStream;
import org.eclipse.swt.custom.StyledText;
import org.eclipse.swt.events.ControlEvent;
import org.eclipse.swt.events.ControlListener;
import org.eclipse.swt.events.DisposeEvent;
import org.eclipse.swt.events.DisposeListener;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.layout.FillLayout;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Shell;

public final class Recovered_a549625f9179 implements ILogStream, ControlListener, DisposeListener {
   private Shell __f_a_8df0051b6e74 = null;
   PrintStream __f_a_d3cc50451d4c;
   Recovered_ce9f7b0b4e88 __f_a_63189667c255;
   Recovered_a549625f9179 __f_a_faff144c16ff;
   static String __f_a_388008bbb2ba;
   private boolean __f_a_bbeebd879e1d;
   private StyledText __f_a_b1bc1e07d544 = null;
   private Shell __f_b_8df0051b6e74;
   private boolean __f_b_bbeebd879e1d;

   public Recovered_a549625f9179() {
      try {
         this.__f_a_63189667c255 = new Recovered_ce9f7b0b4e88(this);
         File var1;
         if (!(var1 = new File(Emulator.getAbsolutePath() + "/log.txt")).exists()) {
            var1.createNewFile();
         }

         this.__f_a_d3cc50451d4c = new PrintStream(new FileOutputStream(var1));
         this.__f_a_faff144c16ff = this;
      } catch (Exception var2) {
      }
   }

   public final void print(String var1) {
      this.__f_a_d3cc50451d4c.print(var1);
      if (this.__f_a_bbeebd879e1d) {
         this.__m_a_a7421bf54c64(var1);
      }
   }

   public final void println(String var1) {
      this.__f_a_d3cc50451d4c.println(var1);
      if (this.__f_a_bbeebd879e1d) {
         this.__m_a_a7421bf54c64(var1 + "\n");
      }
   }

   public final void println() {
      this.__f_a_d3cc50451d4c.println();
      if (this.__f_a_bbeebd879e1d) {
         this.__m_a_a7421bf54c64("\n");
      }
   }

   public final void stdout(String var1) {
      this.__f_a_d3cc50451d4c.println(var1);
      this.__f_a_63189667c255.__m_a_a7421bf54c64(var1);
      if (this.__f_a_bbeebd879e1d) {
         this.__m_a_a7421bf54c64(var1 + "\n");
      }
   }

   public final void printStackTrace(String var1) {
      this.println("==StackTrace==" + var1 + "==StackTrace==");
   }

   private void __m_a_a7421bf54c64(String var1) {
      __f_a_388008bbb2ba = var1;
      Recovered_a484ab02a16b.__m_a_f98697054d83(new Recovered_804f5fe1184f(this, null));
   }

   private void __m_b_da8c82d5d403() {
      try {
         BufferedReader var1 = new BufferedReader(new FileReader(Emulator.getAbsolutePath() + "/log.txt"));

         String var2;
         while((var2 = var1.readLine()) != null) {
            this.__f_a_b1bc1e07d544.append(var2 + "\n");
         }

         var1.close();
         this.__f_a_b1bc1e07d544.setTopIndex(this.__f_a_b1bc1e07d544.getLineCount());
      } catch (Exception var3) {
      }
   }

   public final boolean __m_a_aae029aa0a82() {
      return this.__f_a_bbeebd879e1d;
   }

   public final Shell __m_a_d53209c12465() {
      return this.__f_a_8df0051b6e74;
   }

   public final void __m_a_819a5dfc021f(Shell var1) {
      this.__m_c_da8c82d5d403();
      this.__m_b_da8c82d5d403();
      Display var2 = Display.getCurrent();
      this.__f_b_8df0051b6e74 = var1;
      this.__f_a_8df0051b6e74.setLocation(var1.getLocation().__f_x_a83dd0ccbffe + var1.getSize().__f_x_a83dd0ccbffe, var1.getLocation().__f_y_a83dd0ccbffe);
      this.__f_a_8df0051b6e74.setSize(var1.getSize());
      this.__f_a_bbeebd879e1d = true;
      this.__f_b_bbeebd879e1d = true;
      this.__f_a_8df0051b6e74.open();
      this.__f_a_8df0051b6e74.addControlListener(this);
      this.__f_a_8df0051b6e74.addDisposeListener(this);

      while(!this.__f_a_8df0051b6e74.isDisposed()) {
         if (!var2.readAndDispatch()) {
            var2.sleep();
         }
      }

      this.__f_a_bbeebd879e1d = false;
   }

   public final void __m_a_da8c82d5d403() {
      if (this.__f_a_8df0051b6e74 != null && !this.__f_a_8df0051b6e74.isDisposed()) {
         this.__f_a_8df0051b6e74.dispose();
      }

      this.__f_a_bbeebd879e1d = false;
   }

   private void __m_c_da8c82d5d403() {
      FillLayout var1;
      (var1 = new FillLayout()).spacing = 0;
      var1.marginWidth = 1;
      var1.marginHeight = 1;
      this.__f_a_8df0051b6e74 = new Shell();
      this.__f_a_8df0051b6e74.setText(Recovered_b756dad47687.__m_a_392ac51810ab("LOG_FRAME_TITLE", "LogFrame"));
      this.__f_a_8df0051b6e74.setImage(new Image(Display.getCurrent(), this.getClass().getResourceAsStream("/res/icon")));
      this.__f_a_8df0051b6e74.setLayout(var1);
      this.__f_a_8df0051b6e74.setSize(new Point(310, 254));
      this.__f_a_b1bc1e07d544 = new StyledText(this.__f_a_8df0051b6e74, 2816);
   }

   public final boolean __m_b_aae029aa0a82() {
      return this.__f_b_bbeebd879e1d;
   }

   public final void controlMoved(ControlEvent var1) {
      Recovered_a549625f9179 var10000;
      boolean var10001;
      if (Math.abs(
               this.__f_b_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe
                  + this.__f_b_8df0051b6e74.getSize().__f_x_a83dd0ccbffe
                  - this.__f_a_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe
            )
            < 10
         && Math.abs(this.__f_b_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe - this.__f_a_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe) < 20) {
         this.__f_a_8df0051b6e74
            .setLocation(
               this.__f_b_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe + this.__f_b_8df0051b6e74.getSize().__f_x_a83dd0ccbffe,
               this.__f_b_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe
            );
         var10000 = this;
         var10001 = true;
      } else {
         var10000 = this;
         var10001 = false;
      }

      var10000.__f_b_bbeebd879e1d = var10001;
   }

   public final void controlResized(ControlEvent var1) {
   }

   public final void widgetDisposed(DisposeEvent var1) {
      this.__m_a_da8c82d5d403();
   }

   static StyledText __m_a_4c1af04ddbc7(Recovered_a549625f9179 var0) {
      return var0.__f_a_b1bc1e07d544;
   }
}
