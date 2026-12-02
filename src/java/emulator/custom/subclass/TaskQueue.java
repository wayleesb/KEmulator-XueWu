package emulator.custom.subclass;

class TaskQueue {
   private SubTimerTask[] queue = new SubTimerTask[4];
   private int size = 0;
   boolean newTasksMayBeScheduled = true;

   void add(SubTimerTask var1) {
      if (++this.size == this.queue.length) {
         SubTimerTask[] var2 = new SubTimerTask[2 * this.queue.length];
         System.arraycopy(this.queue, 0, var2, 0, this.size);
         this.queue = var2;
      }

      this.queue[this.size] = var1;
      this.fixUp(this.size);
   }

   SubTimerTask getMin() {
      return this.queue[1];
   }

   void removeMin() {
      this.queue[1] = this.queue[this.size];
      this.queue[this.size--] = null;
      this.fixDown(1);
   }

   void rescheduleMin(long var1) {
      this.queue[1].nextExecutionTime = var1;
      this.fixDown(1);
   }

   boolean isEmpty() {
      return this.size == 0;
   }

   void clear() {
      for(int var1 = 1; var1 <= this.size; ++var1) {
         this.queue[var1] = null;
      }

      this.size = 0;
   }

   private void fixUp(int var1) {
      while(var1 > 1) {
         int var2 = var1 >> 1;
         if (this.queue[var2].nextExecutionTime <= this.queue[var1].nextExecutionTime) {
            return;
         }

         SubTimerTask var3 = this.queue[var2];
         this.queue[var2] = this.queue[var1];
         this.queue[var1] = var3;
         var1 = var2;
      }
   }

   private void fixDown(int var1) {
      int var2;
      while((var2 = var1 << 1) <= this.size) {
         if (var2 < this.size && this.queue[var2].nextExecutionTime > this.queue[var2 + 1].nextExecutionTime) {
            ++var2;
         }

         if (this.queue[var1].nextExecutionTime <= this.queue[var2].nextExecutionTime) {
            return;
         }

         SubTimerTask var3 = this.queue[var2];
         this.queue[var2] = this.queue[var1];
         this.queue[var1] = var3;
         var1 = var2;
      }
   }
}
