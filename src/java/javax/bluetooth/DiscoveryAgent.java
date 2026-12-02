package javax.bluetooth;

public class DiscoveryAgent {
   public static final int NOT_DISCOVERABLE = 0;
   public static final int GIAC = 10390323;
   public static final int LIAC = 10390272;
   public static final int CACHED = 0;
   public static final int PREKNOWN = 1;

   public RemoteDevice[] retrieveDevices(int var1) {
      return null;
   }

   public boolean startInquiry(int var1, DiscoveryListener var2) throws BluetoothStateException {
      return false;
   }

   public boolean cancelInquiry(DiscoveryListener var1) {
      return false;
   }

   public int searchServices(int[] var1, UUID[] var2, RemoteDevice var3, DiscoveryListener var4) throws BluetoothStateException {
      return 0;
   }

   public boolean cancelServiceSearch(int var1) {
      return false;
   }

   public String selectService(UUID var1, int var2, boolean var3) throws BluetoothStateException {
      return null;
   }
}
