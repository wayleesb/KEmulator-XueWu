package javax.microedition.rms;

final class Recovered_aade25ab78d0 implements RecordEnumeration, RecordListener {
   int __f_a_a83dd0ccbffe;
   private RecordStore __f_a_7a13a4263cf5;
   private boolean __f_a_bbeebd879e1d;

   public Recovered_aade25ab78d0(RecordStore var1, boolean var2) {
      this.__f_a_7a13a4263cf5 = var1;
      this.keepUpdated(var2);
      this.reset();
   }

   public final int numRecords() {
      return this.__f_a_7a13a4263cf5.__f_a_9710203407b8.size();
   }

   public final byte[] nextRecord() throws InvalidRecordIDException, RecordStoreNotOpenException, RecordStoreException {
      if (this.__f_a_a83dd0ccbffe >= this.numRecords()) {
         throw new InvalidRecordIDException("" + this.__f_a_a83dd0ccbffe);
      } else {
         byte[] var1 = this.__f_a_7a13a4263cf5.getRecord(this.__m_a_8abf5c68719e());
         this.nextRecordId();
         return var1;
      }
   }

   public final int nextRecordId() throws InvalidRecordIDException {
      int var1 = this.__m_a_8abf5c68719e();
      ++this.__f_a_a83dd0ccbffe;
      return var1;
   }

   public final byte[] previousRecord() throws InvalidRecordIDException, RecordStoreNotOpenException, RecordStoreException {
      if (this.__f_a_a83dd0ccbffe < 0) {
         throw new InvalidRecordIDException("" + this.__f_a_a83dd0ccbffe);
      } else {
         byte[] var1 = this.__f_a_7a13a4263cf5.getRecord(this.__m_a_8abf5c68719e());
         this.previousRecordId();
         return var1;
      }
   }

   private int __m_a_8abf5c68719e() throws InvalidRecordIDException {
      if (this.__f_a_a83dd0ccbffe >= 0 && this.__f_a_a83dd0ccbffe < this.__f_a_7a13a4263cf5.__f_a_9710203407b8.size()) {
         return ((Integer)this.__f_a_7a13a4263cf5.__f_a_9710203407b8.get(this.__f_a_a83dd0ccbffe)).intValue();
      } else {
         throw new InvalidRecordIDException("" + this.__f_a_a83dd0ccbffe);
      }
   }

   public final int previousRecordId() throws InvalidRecordIDException {
      int var1 = this.__m_a_8abf5c68719e();
      --this.__f_a_a83dd0ccbffe;
      return var1;
   }

   public final boolean hasNextElement() {
      return this.__f_a_a83dd0ccbffe < this.numRecords();
   }

   public final boolean hasPreviousElement() {
      return this.__f_a_a83dd0ccbffe > 0;
   }

   public final void reset() {
      this.__f_a_a83dd0ccbffe = 0;
   }

   public final void rebuild() {
   }

   public final void keepUpdated(boolean var1) {
      if (var1 != this.__f_a_bbeebd879e1d) {
         this.__f_a_bbeebd879e1d = var1;
         if (var1) {
            this.__f_a_7a13a4263cf5.addRecordListener(this);
            this.rebuild();
            return;
         }

         this.__f_a_7a13a4263cf5.removeRecordListener(this);
      }
   }

   public final boolean isKeptUpdated() {
      return this.__f_a_bbeebd879e1d;
   }

   public final void destroy() {
      if (this.__f_a_bbeebd879e1d) {
         this.__f_a_7a13a4263cf5.removeRecordListener(this);
      }

      this.__f_a_7a13a4263cf5 = null;
   }

   public final synchronized void recordAdded(RecordStore var1, int var2) {
   }

   public final synchronized void recordChanged(RecordStore var1, int var2) {
   }

   public final synchronized void recordDeleted(RecordStore var1, int var2) {
   }
}
