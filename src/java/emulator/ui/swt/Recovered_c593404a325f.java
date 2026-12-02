package emulator.ui.swt;

import emulator.Emulator;
import emulator.Recovered_b756dad47687;
import org.eclipse.swt.events.SelectionAdapter;
import org.eclipse.swt.events.SelectionEvent;
import org.eclipse.swt.widgets.DirectoryDialog;

final class Recovered_c593404a325f extends SelectionAdapter {
   private final Recovered_fe44c87efafa __f_a_182e69881890;

   Recovered_c593404a325f(Recovered_fe44c87efafa var1) {
      this.__f_a_182e69881890 = var1;
   }

   public final void widgetSelected(SelectionEvent var1) {
      Emulator.getEmulator().getScreen();
      Recovered_c1aea3247ce9.__m_a_da8c82d5d403();
      DirectoryDialog var2;
      (var2 = new DirectoryDialog(Recovered_fe44c87efafa.__m_a_51e747ba0ae4(this.__f_a_182e69881890)))
         .setText(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_RECORDS_OPEN_DIRECTORY", "Select a directory for rms"));
      var2.setMessage(Recovered_b756dad47687.__m_a_392ac51810ab("OPTION_RECORDS_CHOOSE_DIR", "Choose a directory"));
      var2.setFilterPath(System.getProperty("user.dir"));
      String var3;
      if ((var3 = var2.open()) != null) {
         Recovered_fe44c87efafa.__m_t_43a86e857082(this.__f_a_182e69881890).setText(var3);
         Recovered_fe44c87efafa.__m_e_18bf950d0bc8(this.__f_a_182e69881890);
      }

      ((Recovered_c1aea3247ce9)Emulator.getEmulator().getScreen()).__m_b_da8c82d5d403();
   }
}
