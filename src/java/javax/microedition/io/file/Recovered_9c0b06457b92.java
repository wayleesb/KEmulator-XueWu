package javax.microedition.io.file;

import java.io.File;
import java.io.FileFilter;

final class Recovered_9c0b06457b92 implements FileFilter {
   private final FileConnectionImpl __f_a_a6187fedc135;

   Recovered_9c0b06457b92(FileConnectionImpl var1) {
      this.__f_a_a6187fedc135 = var1;
   }

   public final boolean accept(File var1) {
      if (!FileConnectionImpl.__m_a_2226d6604364(this.__f_a_a6187fedc135) && var1.isHidden()) {
         return false;
      } else {
         return var1.getName().matches(FileConnectionImpl.__m_a_41a1bad347e8(this.__f_a_a6187fedc135));
      }
   }
}
