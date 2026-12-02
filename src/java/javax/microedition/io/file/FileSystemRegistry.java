package javax.microedition.io.file;

import java.util.Enumeration;
import java.util.Vector;

public class FileSystemRegistry {
   static Vector __f_a_9710203407b8;

   public static boolean addFileSystemListener(FileSystemListener var0) {
      if (var0 == null) {
         throw new NullPointerException();
      } else {
         __f_a_9710203407b8.add(var0);
         return true;
      }
   }

   public static boolean removeFileSystemListener(FileSystemListener var0) {
      if (var0 == null) {
         throw new NullPointerException();
      } else {
         __f_a_9710203407b8.remove(var0);
         return true;
      }
   }

   public static Enumeration listRoots() {
      return new Recovered_5c8f7c93b250();
   }
}
