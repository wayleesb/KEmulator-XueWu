package javax.microedition.rms;

import emulator.Emulator;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Vector;

public class RecordStore {
   public static final int AUTHMODE_PRIVATE = 0;
   public static final int AUTHMODE_ANY = 1;
   static String __f_a_388008bbb2ba = Emulator.getEmulator().getProperty().getRmsFolderPath();
   String __f_b_388008bbb2ba;
   Vector __f_a_9710203407b8 = new Vector();
   Vector __f_b_9710203407b8 = new Vector(3);
   int __f_a_a83dd0ccbffe;

   RecordStore(String var1, boolean var2) throws RecordStoreException, RecordStoreNotFoundException, RecordStoreFullException {
      this.__f_b_388008bbb2ba = var1;

      try {
         File var3;
         if (!(var3 = new File(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608())).exists() || !var3.isDirectory()) {
            var3.mkdir();
         }

         if (!var2) {
            this.__f_a_a83dd0ccbffe = 1;
         } else {
            DataInputStream var4 = new DataInputStream(new FileInputStream(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608() + this.__f_b_388008bbb2ba + ".idx"));
            this.__f_a_a83dd0ccbffe = var4.readInt();
            int var5 = var4.readInt();

            for(int var6 = 0; var6 < var5; ++var6) {
               int var7 = var4.readInt();
               this.__f_a_9710203407b8.add(new Integer(var7));
            }

            var4.close();
         }
      } catch (Exception var8) {
         throw new RecordStoreNotFoundException(this.__f_b_388008bbb2ba);
      }
   }

   public void setMode(int var1, boolean var2) throws RecordStoreException {
   }

   public long getLastModified() throws RecordStoreNotOpenException {
      return 0L;
   }

   public int getVersion() throws RecordStoreNotOpenException {
      return 0;
   }

   public String getName() throws RecordStoreNotOpenException {
      return this.__f_b_388008bbb2ba;
   }

   private String __m_a_0e30dfc96608() {
      return "." + this.__f_b_388008bbb2ba + "/";
   }

   public int getNextRecordID() throws RecordStoreNotOpenException, RecordStoreException {
      return this.__f_a_a83dd0ccbffe;
   }

   public int getRecordSize(int var1) throws RecordStoreNotOpenException, InvalidRecordIDException, RecordStoreException {
      if (!this.__m_a_9a6ad9dfe596(var1)) {
         throw new InvalidRecordIDException();
      } else {
         try {
            return (int)new File(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608() + this.__f_b_388008bbb2ba + "_" + var1 + ".rms").length();
         } catch (Exception var3) {
            throw new RecordStoreException();
         }
      }
   }

   public int getSize() throws RecordStoreNotOpenException {
      int var1 = 0;

      try {
         for(int var2 = 0; var2 < this.__f_a_9710203407b8.size(); ++var2) {
            var1 += this.getRecordSize(((Integer)this.__f_a_9710203407b8.get(var2)).intValue());
         }

         return var1;
      } catch (Exception var3) {
         throw new RecordStoreNotOpenException();
      }
   }

   public int getSizeAvailable() throws RecordStoreNotOpenException {
      return 10000000;
   }

   public RecordEnumeration enumerateRecords(RecordFilter var1, RecordComparator var2, boolean var3) {
      Emulator.getEmulator().getLogStream().println("enumerateRecords " + this.__f_b_388008bbb2ba);
      return new Recovered_aade25ab78d0(this, var3);
   }

   public static RecordStore openRecordStore(String var0, boolean var1) throws RecordStoreException, RecordStoreFullException, RecordStoreNotFoundException {
      return openRecordStore(var0, var1, 0, true);
   }

   public static RecordStore openRecordStore(String var0, boolean var1, int var2, boolean var3) throws RecordStoreException, RecordStoreFullException, RecordStoreNotFoundException {
      if (var0.startsWith("/")) {
         var0 = var0.substring(1);
      }

      Emulator.getEmulator().getLogStream().println("openRecordStore " + var0);
      boolean var4 = false;
      File var5;
      if ((var5 = new File(__f_a_388008bbb2ba + "." + var0)).exists() && var5.isDirectory()) {
         var4 = new File(__f_a_388008bbb2ba + "." + var0 + "/" + var0 + ".idx").exists();
      }

      if (!var4 && !var1) {
         throw new RecordStoreNotFoundException(var0);
      } else {
         return new RecordStore(var0, var4);
      }
   }

   public static RecordStore openRecordStore(String var0, String var1, String var2) throws RecordStoreException, RecordStoreFullException, RecordStoreNotFoundException {
      return openRecordStore(var0, false);
   }

   public static void deleteRecordStore(String var0) throws RecordStoreException, RecordStoreNotFoundException {
      if (var0.startsWith("/")) {
         var0 = var0.substring(1);
      }

      new RecordStore(var0, true).__m_a_da8c82d5d403();
   }

   private void __m_a_da8c82d5d403() throws RecordStoreException, RecordStoreNotFoundException {
      Emulator.getEmulator().getLogStream().println("deleteRecordStore " + this.__f_b_388008bbb2ba);

      for(int var1 = this.__f_a_9710203407b8.size() - 1; var1 >= 0; --var1) {
         int var2 = ((Integer)this.__f_a_9710203407b8.get(var1)).intValue();
         this.deleteRecord(var2);
      }

      try {
         if (new File(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608()).exists()) {
            new File(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608() + this.__f_b_388008bbb2ba + ".idx").delete();
         }

         new File(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608()).delete();
      } catch (Exception var3) {
         throw new RecordStoreNotFoundException(this.__f_b_388008bbb2ba);
      }
   }

   public static String[] listRecordStores() {
      Emulator.getEmulator().getLogStream().println("listRecordStores");
      String[] var1;
      if ((var1 = new File(__f_a_388008bbb2ba).list(new Recovered_e4c27177cf93())) != null) {
         for(int var2 = var1.length - 1; var2 >= 0; --var2) {
            var1[var2] = var1[var2].substring(1);
         }
      }

      return var1;
   }

   public void deleteRecord(int var1) throws RecordStoreNotOpenException, InvalidRecordIDException, RecordStoreException {
      Emulator.getEmulator().getLogStream().print("deleteRecord " + this.__f_b_388008bbb2ba + "_" + var1 + ": ");
      int var2 = this.__f_a_9710203407b8.size() - 1;

      try {
         while(var2 >= 0) {
            if (((Integer)this.__f_a_9710203407b8.get(var2)).intValue() == var1) {
               this.__f_a_9710203407b8.remove(var2);
               if (new File(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608()).exists()) {
                  new File(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608() + this.__f_b_388008bbb2ba + "_" + var1 + ".rms").delete();
               }

               this.__m_b_da8c82d5d403();
               Emulator.getEmulator().getLogStream().println("OK");
               this.__m_c_d00df7729def(var1);
               return;
            }

            --var2;
         }
      } catch (Exception var4) {
         throw new RecordStoreException("recordId=" + var1);
      }

      Emulator.getEmulator().getLogStream().println("FAIL");
   }

   public int getRecord(int var1, byte[] var2, int var3) throws RecordStoreNotOpenException, InvalidRecordIDException, RecordStoreException {
      Emulator.getEmulator().getLogStream().println("getRecord " + this.__f_b_388008bbb2ba + "_" + var1);
      if (!this.__m_a_9a6ad9dfe596(var1)) {
         throw new InvalidRecordIDException("recordId=" + var1);
      } else {
         try {
            File var5 = new File(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608() + this.__f_b_388008bbb2ba + "_" + var1 + ".rms");
            DataInputStream var6 = new DataInputStream(new FileInputStream(var5));
            int var4 = (int)var5.length();
            var6.readFully(var2, var3, var4);
            return var4;
         } catch (Exception var7) {
            throw new RecordStoreException("recordId=" + var1);
         }
      }
   }

   public byte[] getRecord(int var1) throws RecordStoreNotOpenException, InvalidRecordIDException, RecordStoreException {
      Emulator.getEmulator().getLogStream().println("getRecord " + this.__f_b_388008bbb2ba + "_" + var1);
      if (!this.__m_a_9a6ad9dfe596(var1)) {
         throw new InvalidRecordIDException("recordId=" + var1);
      } else {
         try {
            File var2;
            if ((var2 = new File(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608() + this.__f_b_388008bbb2ba + "_" + var1 + ".rms")).length() > 0L) {
               byte[] var3 = new byte[(int)var2.length()];
               new DataInputStream(new FileInputStream(var2)).readFully(var3);
               return var3;
            } else {
               return null;
            }
         } catch (Exception var5) {
            throw new RecordStoreException("recordId=" + var1);
         }
      }
   }

   public int getNumRecords() throws RecordStoreNotOpenException {
      return this.__f_a_9710203407b8.size();
   }

   private boolean __m_a_9a6ad9dfe596(int var1) {
      boolean var2 = false;

      for(int var3 = 0; var3 < this.__f_a_9710203407b8.size(); ++var3) {
         if (((Integer)this.__f_a_9710203407b8.get(var3)).intValue() == var1) {
            var2 = true;
         }
      }

      return var2;
   }

   public int addRecord(byte[] var1, int var2, int var3) throws RecordStoreNotOpenException, RecordStoreException, RecordStoreFullException {
      Emulator.getEmulator().getLogStream().println("addRecord " + this.__f_b_388008bbb2ba + "_" + this.__f_a_a83dd0ccbffe);
      this.__f_a_9710203407b8.add(new Integer(this.__f_a_a83dd0ccbffe));

      try {
         File var4;
         if (!(var4 = new File(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608())).exists() && !var4.isDirectory()) {
            var4.mkdir();
         }

         FileOutputStream var5 = new FileOutputStream(
            __f_a_388008bbb2ba + this.__m_a_0e30dfc96608() + this.__f_b_388008bbb2ba + "_" + this.__f_a_a83dd0ccbffe + ".rms"
         );
         if (var1 != null) {
            var5.write(var1, var2, var3);
         }

         var5.close();
         this.__m_b_da8c82d5d403();
      } catch (Exception var6) {
         throw new RecordStoreException();
      }

      this.__m_b_d00df7729def(this.__f_a_a83dd0ccbffe);
      return this.__f_a_a83dd0ccbffe++;
   }

   public void setRecord(int var1, byte[] var2, int var3, int var4) throws RecordStoreNotOpenException, RecordStoreException, RecordStoreFullException {
      if (!this.__m_a_9a6ad9dfe596(var1)) {
         throw new InvalidRecordIDException("recordId=" + var1);
      } else {
         try {
            File var5;
            if (!(var5 = new File(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608())).exists() && !var5.isDirectory()) {
               var5.mkdir();
            }

            FileOutputStream var6 = new FileOutputStream(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608() + this.__f_b_388008bbb2ba + "_" + var1 + ".rms");
            if (var2 != null) {
               var6.write(var2, var3, var4);
            }

            var6.close();
            this.__m_b_da8c82d5d403();
         } catch (Exception var7) {
            throw new RecordStoreException("recordId=" + var1);
         }

         this.__m_a_d00df7729def(var1);
      }
   }

   public void closeRecordStore() throws RecordStoreNotOpenException, RecordStoreException {
      if (!this.__f_b_9710203407b8.isEmpty()) {
         this.__f_b_9710203407b8.removeAllElements();
      }

      this.__m_b_da8c82d5d403();
   }

   private void __m_b_da8c82d5d403() throws RecordStoreException {
      try {
         File var1;
         if (!(var1 = new File(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608())).exists() && !var1.isDirectory()) {
            var1.mkdir();
         }

         DataOutputStream var2;
         (var2 = new DataOutputStream(new FileOutputStream(__f_a_388008bbb2ba + this.__m_a_0e30dfc96608() + this.__f_b_388008bbb2ba + ".idx")))
            .writeInt(this.__f_a_a83dd0ccbffe);
         var2.writeInt(this.__f_a_9710203407b8.size());

         for(int var3 = 0; var3 < this.__f_a_9710203407b8.size(); ++var3) {
            Integer var4 = (Integer)this.__f_a_9710203407b8.get(var3);
            var2.writeInt(var4.intValue());
         }

         var2.close();
      } catch (Exception var5) {
         throw new RecordStoreException(this.__f_b_388008bbb2ba);
      }
   }

   public void addRecordListener(RecordListener var1) {
      if (!this.__f_b_9710203407b8.contains(var1)) {
         this.__f_b_9710203407b8.addElement(var1);
      }
   }

   public void removeRecordListener(RecordListener var1) {
      this.__f_b_9710203407b8.removeElement(var1);
   }

   private void __m_a_d00df7729def(int var1) {
      for(int var2 = 0; var2 < this.__f_b_9710203407b8.size(); ++var2) {
         ((RecordListener)this.__f_b_9710203407b8.elementAt(var2)).recordChanged(this, var1);
      }
   }

   private void __m_b_d00df7729def(int var1) {
      for(int var2 = 0; var2 < this.__f_b_9710203407b8.size(); ++var2) {
         ((RecordListener)this.__f_b_9710203407b8.elementAt(var2)).recordAdded(this, var1);
      }
   }

   private void __m_c_d00df7729def(int var1) {
      for(int var2 = 0; var2 < this.__f_b_9710203407b8.size(); ++var2) {
         ((RecordListener)this.__f_b_9710203407b8.elementAt(var2)).recordDeleted(this, var1);
      }
   }
}
