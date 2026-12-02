package emulator.ui.swt;

import emulator.Emulator;
import emulator.Recovered_b756dad47687;
import emulator.graphics2D.swt.Recovered_bf4e13180538;
import emulator.ui.effect.Recovered_f0e83cb69f8c;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Timer;
import org.eclipse.swt.custom.CLabel;
import org.eclipse.swt.custom.StyleRange;
import org.eclipse.swt.custom.StyledText;
import org.eclipse.swt.events.MouseEvent;
import org.eclipse.swt.events.MouseListener;
import org.eclipse.swt.events.MouseMoveListener;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.graphics.Recovered_46c488d7f585;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Canvas;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Link;
import org.eclipse.swt.widgets.Shell;

public final class Recovered_fa7c4ef403b9 implements MouseListener, MouseMoveListener {
   private Shell __f_a_8df0051b6e74 = null;
   private CLabel __f_a_3dc966a7ee27 = null;
   private Link __f_a_3b29cc41e1d1 = null;
   private Link __f_b_3b29cc41e1d1 = null;
   private Link __f_c_3b29cc41e1d1 = null;
   private StyledText __f_a_b1bc1e07d544 = null;
   private Button __f_a_d1465aa3761e = null;
   private Canvas __f_a_b6c0a81146ab = null;
   private Recovered_f0e83cb69f8c __f_a_9cdf7fe78b36;
   private Recovered_bf4e13180538 __f_a_2fa884e3035f;
   private Recovered_bf4e13180538 __f_b_2fa884e3035f;
   private Timer __f_a_a8439f109c97;
   Recovered_46c488d7f585 __f_a_a70b390d455d;
   int[] __f_a_28f5b604679c;
   int[] __f_b_28f5b604679c;
   private Button __f_b_d1465aa3761e = null;

   private void __m_b_819a5dfc021f(Shell var1) {
      GridData var2;
      (var2 = new GridData()).horizontalIndent = 2;
      var2.horizontalSpan = 2;
      var2.horizontalAlignment = 4;
      var2.verticalAlignment = 2;
      var2.grabExcessHorizontalSpace = true;
      GridData var3;
      (var3 = new GridData()).heightHint = 20;
      var3.widthHint = 90;
      GridData var4;
      (var4 = new GridData()).horizontalAlignment = 4;
      var4.grabExcessHorizontalSpace = true;
      var4.verticalAlignment = 2;
      GridData var5;
      (var5 = new GridData()).horizontalAlignment = 3;
      var5.grabExcessHorizontalSpace = false;
      var5.verticalAlignment = 2;
      GridData var6;
      (var6 = new GridData()).horizontalAlignment = 4;
      var6.grabExcessHorizontalSpace = true;
      var6.grabExcessVerticalSpace = true;
      var6.horizontalSpan = 2;
      var6.verticalAlignment = 4;
      GridData var7;
      (var7 = new GridData()).horizontalAlignment = 4;
      var7.grabExcessHorizontalSpace = true;
      var7.grabExcessVerticalSpace = false;
      var7.verticalAlignment = 4;
      var7.verticalSpan = 3;
      GridData var8;
      (var8 = new GridData()).horizontalIndent = 5;
      var8.horizontalAlignment = 4;
      var8.grabExcessHorizontalSpace = false;
      var8.grabExcessVerticalSpace = false;
      var8.verticalAlignment = 4;
      GridLayout var9;
      (var9 = new GridLayout()).numColumns = 2;
      this.__f_a_8df0051b6e74 = new Shell(var1, 67680);
      this.__f_a_8df0051b6e74.setText(Recovered_b756dad47687.__m_a_392ac51810ab("ABOUT_FRAME_TITLE", "About & Help"));
      this.__f_a_8df0051b6e74.setImage(new Image(Display.getCurrent(), this.getClass().getResourceAsStream("/res/icon")));
      this.__f_a_8df0051b6e74.setLayout(var9);
      this.__f_a_8df0051b6e74.setSize(new Point(355, 440));
      this.__f_a_3dc966a7ee27 = new CLabel(this.__f_a_8df0051b6e74, 0);
      this.__f_a_3dc966a7ee27.setLayoutData(var7);
      this.__f_a_3dc966a7ee27.setText(Emulator.getInfoString());
      this.__m_b_da8c82d5d403();
      this.__f_b_3b29cc41e1d1 = new Link(this.__f_a_8df0051b6e74, 0);
      this.__f_b_3b29cc41e1d1.setText("<a>" + Recovered_b756dad47687.__m_a_392ac51810ab("ABOUT_CHACK_NEW_VER", "Check new version") + "</a>");
      this.__f_b_3b29cc41e1d1.setLayoutData(var8);
      this.__f_b_3b29cc41e1d1.addSelectionListener(new Recovered_748e92975e98(this));
      this.__f_c_3b29cc41e1d1 = new Link(this.__f_a_8df0051b6e74, 0);
      this.__f_c_3b29cc41e1d1.setText("<a>" + Recovered_b756dad47687.__m_a_392ac51810ab("ABOUT_SUGGESTION", "Suggestions") + "</a>");
      this.__f_c_3b29cc41e1d1.setLayoutData(var8);
      this.__f_c_3b29cc41e1d1.addSelectionListener(new Recovered_7eef7b47e08c(this));
      this.__f_a_3b29cc41e1d1 = new Link(this.__f_a_8df0051b6e74, 0);
      this.__f_a_3b29cc41e1d1.setText(Recovered_b756dad47687.__m_a_392ac51810ab("ABOUT_AUTHOR", "Author") + ": <a>Wu.Liang</a>  (c) 2006,2008");
      this.__f_a_3b29cc41e1d1.setLayoutData(var2);
      this.__f_a_3b29cc41e1d1.addSelectionListener(new Recovered_b647ba49f053(this));
      this.__f_a_b1bc1e07d544 = new StyledText(this.__f_a_8df0051b6e74, 2562);
      this.__f_a_b1bc1e07d544.setLayoutData(var6);
      this.__f_a_b1bc1e07d544.setFocus();
      this.__f_a_b1bc1e07d544.setEditable(false);
      this.__f_a_b1bc1e07d544.setIndent(5);
      this.__f_b_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388608);
      this.__f_b_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("ABOUT_ONLINE_MANUAL", "Online Manual"));
      this.__f_b_d1465aa3761e.setLayoutData(var3);
      this.__f_b_d1465aa3761e.addSelectionListener(new Recovered_261626553dee(this));
      this.__f_a_d1465aa3761e = new Button(this.__f_a_8df0051b6e74, 8388616);
      this.__f_a_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("DIALOG_OK", "OK"));
      this.__f_a_d1465aa3761e.setLayoutData(var5);
      var5.heightHint = 20;
      var5.widthHint = 70;
      this.__f_a_d1465aa3761e.addSelectionListener(new Recovered_5c09cad74fa8(this));
      this.__m_a_da8c82d5d403();
   }

   private void __m_a_da8c82d5d403() {
      try {
         BufferedReader var1 = new BufferedReader(new InputStreamReader(this.getClass().getResourceAsStream("/res/help")));

         String var2;
         while((var2 = var1.readLine()) != null) {
            int var3 = this.__f_a_b1bc1e07d544.getCharCount();
            if (var2.startsWith("$")) {
               this.__f_a_b1bc1e07d544.append(var2.substring(1) + "\n");
               this.__f_a_b1bc1e07d544.setStyleRange(new StyleRange(var3, var2.length(), Display.getCurrent().getSystemColor(9), null));
            } else {
               this.__f_a_b1bc1e07d544.append(var2 + "\n");
            }
         }

         var1.close();
      } catch (Exception var4) {
      }
   }

   public final void __m_a_819a5dfc021f(Shell var1) {
      this.__m_b_819a5dfc021f(var1);
      Display var2 = var1.getDisplay();
      this.__f_a_8df0051b6e74
         .setLocation(
            var1.getLocation().__f_x_a83dd0ccbffe + (var1.getSize().__f_x_a83dd0ccbffe - this.__f_a_8df0051b6e74.getSize().__f_x_a83dd0ccbffe >> 1),
            var1.getLocation().__f_y_a83dd0ccbffe + (var1.getSize().__f_y_a83dd0ccbffe - this.__f_a_8df0051b6e74.getSize().__f_y_a83dd0ccbffe >> 1)
         );
      this.__f_a_8df0051b6e74.open();

      while(!this.__f_a_8df0051b6e74.isDisposed()) {
         if (!var2.readAndDispatch()) {
            var2.sleep();
         }
      }
   }

   private void __m_b_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.verticalAlignment = 4;
      var1.heightHint = 146;
      var1.widthHint = 156;
      this.__f_a_b6c0a81146ab = new Canvas(this.__f_a_8df0051b6e74, 537133056);
      this.__f_a_b6c0a81146ab.setLayoutData(var1);
      this.__f_a_b6c0a81146ab.addMouseListener(this);
      this.__f_a_b6c0a81146ab.addMouseMoveListener(this);
      this.__f_a_a70b390d455d = new Recovered_46c488d7f585(this.__f_a_b6c0a81146ab);
      this.__m_a_dbfd59a4e611("".getClass().getResourceAsStream("/res/sign"));
   }

   private void __m_a_dbfd59a4e611(InputStream var1) {
      try {
         this.__f_a_2fa884e3035f = new Recovered_bf4e13180538(var1);
         this.__f_b_2fa884e3035f = new Recovered_bf4e13180538(this.__f_a_2fa884e3035f.getWidth(), this.__f_a_2fa884e3035f.getHeight(), false, 6393563);
         this.__f_a_28f5b604679c = this.__f_a_2fa884e3035f.getData();
         this.__f_b_28f5b604679c = this.__f_b_2fa884e3035f.getData();
         this.__f_a_9cdf7fe78b36 = new Recovered_f0e83cb69f8c();
         this.__f_a_9cdf7fe78b36.__m_a_df16004b03da(this.__f_a_2fa884e3035f.getWidth(), this.__f_a_2fa884e3035f.getHeight());
         this.__f_a_9cdf7fe78b36
            .__m_a_0f4d4a7a6c6c(
               this.__f_a_2fa884e3035f.getWidth() >> 1, this.__f_a_2fa884e3035f.getHeight() >> 1, 10, 500, this.__f_a_9cdf7fe78b36.__f_d_a83dd0ccbffe
            );
         this.__f_a_a8439f109c97 = new Timer();
         this.__f_a_a8439f109c97.schedule(new Recovered_3b33e380c0ef(this, null), 0L, 30L);
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public final void mouseDoubleClick(MouseEvent var1) {
   }

   public final void mouseDown(MouseEvent var1) {
      this.__f_a_9cdf7fe78b36.__m_a_0f4d4a7a6c6c(var1.__f_x_a83dd0ccbffe, var1.__f_y_a83dd0ccbffe, 5, 500, this.__f_a_9cdf7fe78b36.__f_d_a83dd0ccbffe);
   }

   public final void mouseUp(MouseEvent var1) {
   }

   public final void mouseMove(MouseEvent var1) {
      this.__f_a_9cdf7fe78b36.__m_a_0f4d4a7a6c6c(var1.__f_x_a83dd0ccbffe, var1.__f_y_a83dd0ccbffe, 5, 50, this.__f_a_9cdf7fe78b36.__f_d_a83dd0ccbffe);
   }

   static Shell __m_a_c9df66722484(Recovered_fa7c4ef403b9 var0) {
      return var0.__f_a_8df0051b6e74;
   }

   static Recovered_f0e83cb69f8c __m_a_9d78c2344384(Recovered_fa7c4ef403b9 var0) {
      return var0.__f_a_9cdf7fe78b36;
   }

   static Canvas __m_a_9214e4dfe377(Recovered_fa7c4ef403b9 var0) {
      return var0.__f_a_b6c0a81146ab;
   }

   static Timer __m_a_f7a150d87f0d(Recovered_fa7c4ef403b9 var0) {
      return var0.__f_a_a8439f109c97;
   }

   static Recovered_f0e83cb69f8c __m_a_1510ab484686(Recovered_fa7c4ef403b9 var0, Recovered_f0e83cb69f8c var1) {
      return var0.__f_a_9cdf7fe78b36 = var1;
   }

   static Recovered_bf4e13180538 __m_a_5ea6241fc0eb(Recovered_fa7c4ef403b9 var0) {
      return var0.__f_b_2fa884e3035f;
   }
}
