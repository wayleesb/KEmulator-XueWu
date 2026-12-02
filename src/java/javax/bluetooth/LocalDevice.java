package javax.bluetooth;

import javax.microedition.io.Connection;

public class LocalDevice {
   public static LocalDevice getLocalDevice() throws BluetoothStateException {
      return null;
   }

   public DiscoveryAgent getDiscoveryAgent() {
      return null;
   }

   public String getFriendlyName() {
      return "";
   }

   public DeviceClass getDeviceClass() {
      return null;
   }

   public boolean setDiscoverable(int var1) throws BluetoothStateException {
      return false;
   }

   public static String getProperty(String var0) {
      return null;
   }

   public int getDiscoverable() {
      return 0;
   }

   public String getBluetoothAddress() {
      return "";
   }

   public ServiceRecord getRecord(Connection var1) {
      return null;
   }

   public void updateRecord(ServiceRecord var1) throws ServiceRegistrationException {
   }
}
