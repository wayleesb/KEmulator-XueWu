package emulator.ui.swt;

import emulator.Emulator;
import emulator.Recovered_b756dad47687;
import emulator.ui.IMessage;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Vector;
import javax.wireless.messaging.BinaryMessage;
import javax.wireless.messaging.Message;
import javax.wireless.messaging.TextMessage;
import javax.wireless.messaging.TextMessageImpl;
import org.eclipse.swt.custom.StyledText;
import org.eclipse.swt.events.ControlEvent;
import org.eclipse.swt.events.ControlListener;
import org.eclipse.swt.events.DisposeEvent;
import org.eclipse.swt.events.DisposeListener;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.graphics.Point;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Group;
import org.eclipse.swt.widgets.Shell;

public final class Recovered_973dbc4da3d3 implements IMessage, ControlListener, DisposeListener {
   private Shell __f_a_8df0051b6e74 = null;
   private boolean __f_a_bbeebd879e1d;
   private Vector __f_a_9710203407b8;
   static String __f_a_388008bbb2ba;
   private boolean __f_b_bbeebd879e1d;
   private Group __f_a_b5b0a2dd913a = null;
   private Group __f_b_b5b0a2dd913a = null;
   private Button __f_a_d1465aa3761e = null;
   private StyledText __f_a_b1bc1e07d544 = null;
   private StyledText __f_b_b1bc1e07d544 = null;
   private Button __f_b_d1465aa3761e = null;
   private Button __f_c_d1465aa3761e = null;
   private Shell __f_b_8df0051b6e74;
   private boolean __f_c_bbeebd879e1d;

   public Recovered_973dbc4da3d3() {
      this.__f_a_bbeebd879e1d = false;
      this.__f_a_9710203407b8 = new Vector();
   }

   public final Message receive(String var1) throws IOException, InterruptedIOException {
      if (this.__f_a_9710203407b8.size() > 0) {
         String var2 = (String)this.__f_a_9710203407b8.firstElement();
         this.__f_a_9710203407b8.removeElementAt(0);
         return new TextMessageImpl(var1, var2);
      } else {
         return null;
      }
   }

   public final void send(Message var1, String var2) throws IOException, InterruptedIOException {
      if (this.__f_a_bbeebd879e1d) {
         throw new InterruptedIOException();
      } else {
         label17: {
            StringBuffer var10000;
            String var10001;
            if (var1 instanceof TextMessage) {
               TextMessage var3 = (TextMessage)var1;
               var10000 = new StringBuffer().append("Message From ").append(var3.getAddress()).append("\n");
               var10001 = var3.getPayloadText();
            } else {
               if (!(var1 instanceof BinaryMessage)) {
                  break label17;
               }

               BinaryMessage var4 = (BinaryMessage)var1;
               var10000 = new StringBuffer().append("Message From ").append(var4.getAddress());
               var10001 = "\n [Binary data]";
            }

            __f_a_388008bbb2ba = var10000.append(var10001).toString();
         }

         Emulator.getEmulator().getLogStream().println(__f_a_388008bbb2ba);
         Recovered_a484ab02a16b.__m_a_f98697054d83(new Recovered_7525bf7e40d5(this, null));
      }
   }

   public final boolean __m_a_aae029aa0a82() {
      return this.__f_b_bbeebd879e1d;
   }

   public final Shell __m_a_d53209c12465() {
      return this.__f_a_8df0051b6e74;
   }

   public final void __m_a_819a5dfc021f(Shell var1) {
      this.__m_b_da8c82d5d403();
      Display var2 = Display.getCurrent();
      this.__f_b_8df0051b6e74 = var1;
      this.__f_a_8df0051b6e74.setLocation(var1.getLocation().__f_x_a83dd0ccbffe - var1.getSize().__f_x_a83dd0ccbffe, var1.getLocation().__f_y_a83dd0ccbffe);
      this.__f_a_8df0051b6e74.setSize(var1.getSize());
      this.__f_b_bbeebd879e1d = true;
      this.__f_c_bbeebd879e1d = true;
      this.__f_a_8df0051b6e74.open();
      this.__f_a_8df0051b6e74.addControlListener(this);
      this.__f_a_8df0051b6e74.addDisposeListener(this);

      while(!this.__f_a_8df0051b6e74.isDisposed()) {
         if (!var2.readAndDispatch()) {
            var2.sleep();
         }
      }

      this.__f_b_bbeebd879e1d = false;
   }

   public final void __m_a_da8c82d5d403() {
      if (this.__f_a_8df0051b6e74 != null && !this.__f_a_8df0051b6e74.isDisposed()) {
         this.__f_a_8df0051b6e74.dispose();
      }

      this.__f_b_bbeebd879e1d = false;
   }

   private void __m_b_da8c82d5d403() {
      this.__f_a_8df0051b6e74 = new Shell();
      this.__f_a_8df0051b6e74.setText(Recovered_b756dad47687.__m_a_392ac51810ab("SMS_CONSOLE_TITLE", "SMS Console"));
      this.__f_a_8df0051b6e74.setImage(new Image(Display.getCurrent(), this.getClass().getResourceAsStream("/res/icon")));
      this.__f_a_8df0051b6e74.setLayout(new GridLayout());
      this.__f_a_8df0051b6e74.setSize(new Point(100, 200));
      this.__m_c_da8c82d5d403();
      this.__m_d_da8c82d5d403();
   }

   private void __m_c_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 2;
      var1.grabExcessHorizontalSpace = true;
      var1.verticalAlignment = 2;
      var1.heightHint = 20;
      var1.widthHint = 60;
      GridData var2;
      (var2 = new GridData()).horizontalAlignment = 4;
      var2.grabExcessHorizontalSpace = true;
      var2.grabExcessVerticalSpace = true;
      var2.verticalAlignment = 4;
      GridData var3;
      (var3 = new GridData()).horizontalAlignment = 4;
      var3.grabExcessHorizontalSpace = true;
      var3.grabExcessVerticalSpace = true;
      var3.verticalAlignment = 4;
      var3.horizontalSpan = 2;
      GridLayout var4;
      (var4 = new GridLayout()).numColumns = 2;
      this.__f_a_b5b0a2dd913a = new Group(this.__f_a_8df0051b6e74, 0);
      this.__f_a_b5b0a2dd913a.setLayout(var4);
      this.__f_a_b5b0a2dd913a.setText(Recovered_b756dad47687.__m_a_392ac51810ab("SMS_CONSOLE_SEND_TO", "Send to midlet"));
      this.__f_a_b5b0a2dd913a.setLayoutData(var2);
      this.__f_a_b1bc1e07d544 = new StyledText(this.__f_a_b5b0a2dd913a, 2624);
      this.__f_a_b1bc1e07d544.setLayoutData(var3);
      this.__f_b_d1465aa3761e = new Button(this.__f_a_b5b0a2dd913a, 8388616);
      this.__f_b_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("SMS_CONSOLE_CLEAR", "Clear"));
      this.__f_b_d1465aa3761e.setLayoutData(var1);
      this.__f_b_d1465aa3761e.addSelectionListener(new Recovered_075ea78cf73e(this));
      this.__f_c_d1465aa3761e = new Button(this.__f_a_b5b0a2dd913a, 8388616);
      this.__f_c_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("SMS_CONSOLE_SEND", "Send"));
      this.__f_c_d1465aa3761e.setLayoutData(var1);
      this.__f_c_d1465aa3761e.addSelectionListener(new Recovered_fadeed7971eb(this));
   }

   private void __m_d_da8c82d5d403() {
      GridData var1;
      (var1 = new GridData()).horizontalAlignment = 4;
      var1.grabExcessHorizontalSpace = true;
      var1.grabExcessVerticalSpace = true;
      var1.verticalAlignment = 4;
      this.__f_b_b5b0a2dd913a = new Group(this.__f_a_8df0051b6e74, 0);
      this.__f_b_b5b0a2dd913a.setLayout(new GridLayout());
      this.__f_b_b5b0a2dd913a.setText(Recovered_b756dad47687.__m_a_392ac51810ab("SMS_CONSOLE_RECEIVE", "Receive from midlet"));
      this.__f_b_b5b0a2dd913a.setLayoutData(var1);
      this.__f_a_d1465aa3761e = new Button(this.__f_b_b5b0a2dd913a, 32);
      this.__f_a_d1465aa3761e.setText(Recovered_b756dad47687.__m_a_392ac51810ab("SMS_CONSOLE_BLOCK", "Block the received message"));
      this.__f_a_d1465aa3761e.setSelection(this.__f_a_bbeebd879e1d);
      this.__f_a_d1465aa3761e.addSelectionListener(new Recovered_0a8c424b8282(this));
      this.__f_b_b1bc1e07d544 = new StyledText(this.__f_b_b5b0a2dd913a, 2624);
      this.__f_b_b1bc1e07d544.setLayoutData(var1);
   }

   public final boolean __m_b_aae029aa0a82() {
      return this.__f_c_bbeebd879e1d;
   }

   public final void controlMoved(ControlEvent var1) {
      Recovered_973dbc4da3d3 var10000;
      boolean var10001;
      if (Math.abs(
               this.__f_b_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe
                  - this.__f_a_8df0051b6e74.getSize().__f_x_a83dd0ccbffe
                  - this.__f_a_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe
            )
            < 10
         && Math.abs(this.__f_b_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe - this.__f_a_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe) < 20) {
         this.__f_a_8df0051b6e74
            .setLocation(
               this.__f_b_8df0051b6e74.getLocation().__f_x_a83dd0ccbffe - this.__f_a_8df0051b6e74.getSize().__f_x_a83dd0ccbffe,
               this.__f_b_8df0051b6e74.getLocation().__f_y_a83dd0ccbffe
            );
         var10000 = this;
         var10001 = true;
      } else {
         var10000 = this;
         var10001 = false;
      }

      var10000.__f_c_bbeebd879e1d = var10001;
   }

   public final void controlResized(ControlEvent var1) {
   }

   public final void widgetDisposed(DisposeEvent var1) {
      this.__m_a_da8c82d5d403();
   }

   static StyledText __m_a_b7ef7ba055bd(Recovered_973dbc4da3d3 var0) {
      return var0.__f_b_b1bc1e07d544;
   }

   static StyledText __m_b_b7ef7ba055bd(Recovered_973dbc4da3d3 var0) {
      return var0.__f_a_b1bc1e07d544;
   }

   static Vector __m_a_c7098f885a31(Recovered_973dbc4da3d3 var0) {
      return var0.__f_a_9710203407b8;
   }

   static boolean __m_a_01371c42b2a1(Recovered_973dbc4da3d3 var0, boolean var1) {
      return var0.__f_a_bbeebd879e1d = var1;
   }

   static Button __m_a_5e7158412c59(Recovered_973dbc4da3d3 var0) {
      return var0.__f_a_d1465aa3761e;
   }
}
