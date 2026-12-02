package emulator.ui.swt;

import java.io.File;
import java.io.FileFilter;

final class Recovered_aa087dfe7a0e implements FileFilter {
   Recovered_aa087dfe7a0e(Recovered_fe44c87efafa var1) {
   }

   public final boolean accept(File var1) {
      return var1.isDirectory() && var1.getName().startsWith(".");
   }
}
