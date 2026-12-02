package javax.bluetooth;

import java.io.IOException;
import javax.microedition.io.Connection;

public class RemoteDevice {
   protected RemoteDevice(String var1) {
   }

   public boolean isTrustedDevice() {
      return false;
   }

   public String getFriendlyName(boolean var1) throws IOException {
      return null;
   }

   public final String getBluetoothAddress() {
      return "";
   }

   public boolean equals(Object var1) {
      return false;
   }

   public int hashCode() {
      return 0;
   }

   public static RemoteDevice getRemoteDevice(Connection var0) throws IOException {
      return null;
   }

   public boolean authenticate() throws IOException {
      return false;
   }

   public boolean authorize(Connection var1) throws IOException {
      return false;
   }

   public boolean encrypt(Connection var1, boolean var2) throws IOException {
      return false;
   }

   public boolean isAuthenticated() {
      return false;
   }

   public boolean isAuthorized(Connection var1) throws IOException {
      return false;
   }

   public boolean isEncrypted() {
      return false;
   }
}
