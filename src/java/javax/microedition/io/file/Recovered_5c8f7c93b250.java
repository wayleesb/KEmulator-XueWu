package javax.microedition.io.file;

import java.util.Enumeration;
import java.util.NoSuchElementException;

final class Recovered_5c8f7c93b250 implements Enumeration {
   int __f_a_a83dd0ccbffe = 0;

   public final boolean hasMoreElements() {
      return this.__f_a_a83dd0ccbffe < 1;
   }

   public final Object nextElement() {
      if (this.__f_a_a83dd0ccbffe++ < 1) {
         return "root/";
      } else {
         throw new NoSuchElementException("FileSystemRegistry Enumeration");
      }
   }
}
