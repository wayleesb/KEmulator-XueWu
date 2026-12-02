package javax.microedition.io;

import java.io.IOException;

public class PushRegistry {
   private PushRegistry() {
   }

   public static synchronized void registerConnection(String var0, String var1, String var2) throws ClassNotFoundException, IOException {
   }

   public static synchronized boolean unregisterConnection(String var0) {
      return false;
   }

   public static synchronized String[] listConnections(boolean var0) {
      return null;
   }

   public static synchronized String getMIDlet(String var0) {
      return null;
   }

   public static synchronized String getFilter(String var0) {
      return null;
   }

   public static synchronized long registerAlarm(String var0, long var1) throws ClassNotFoundException, ConnectionNotFoundException {
      return 0L;
   }
}
