package javax.microedition.io.file;

import java.io.File;
import java.util.Enumeration;
import java.util.NoSuchElementException;

final class Recovered_bbc010ddd490 implements Enumeration {
   int __f_a_a83dd0ccbffe;
   private final File[] __f_a_28041666682f;

   Recovered_bbc010ddd490(FileConnectionImpl var1, File[] var2) {
      this.__f_a_28041666682f = var2;
      this.__f_a_a83dd0ccbffe = 0;
   }

   public final boolean hasMoreElements() {
      return this.__f_a_a83dd0ccbffe < this.__f_a_28041666682f.length;
   }

   public final Object nextElement() {
      if (this.__f_a_a83dd0ccbffe < this.__f_a_28041666682f.length) {
         return this.__f_a_28041666682f[this.__f_a_a83dd0ccbffe].getName() + (this.__f_a_28041666682f[this.__f_a_a83dd0ccbffe++].isDirectory() ? "/" : "");
      } else {
         throw new NoSuchElementException("FileConection.list Enumeration");
      }
   }
}
