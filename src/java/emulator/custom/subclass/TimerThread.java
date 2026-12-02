package emulator.custom.subclass;

class TimerThread extends Thread {
   private TaskQueue queue;
   private static final long THREAD_TIMEOUT = 30000L;

   TimerThread(TaskQueue var1) {
      this.queue = var1;
   }

   public void run() {
      try {
         this.mainLoop();
      } catch (Throwable var5) {
         synchronized(this.queue) {
            this.queue.newTasksMayBeScheduled = false;
            this.queue.clear();
         }
      }
   }

   private void mainLoop() {
      while(true) {
         try {
            SubTimerTask var1;
            boolean var2;
            synchronized(this.queue) {
               while(this.queue.isEmpty() && this.queue.newTasksMayBeScheduled) {
                  this.queue.wait(30000L);
                  if (this.queue.isEmpty()) {
                     break;
                  }
               }

               if (this.queue.isEmpty()) {
                  return;
               }

               long var4;
               long var6;
               synchronized((var1 = this.queue.getMin()).lock) {
                  if (var1.state == 3) {
                     this.queue.removeMin();
                     continue;
                  }

                  var4 = System.currentTimeMillis();
                  var6 = var1.nextExecutionTime;
                  if (var2 = var1.nextExecutionTime <= var4) {
                     if (var1.period == 0L) {
                        this.queue.removeMin();
                        var1.state = 2;
                     } else {
                        this.queue.rescheduleMin(var1.period < 0L ? var4 - var1.period : var6 + var1.period);
                     }
                  }
               }

               if (!var2) {
                  this.queue.wait(var6 - var4);
               }
            }

            if (var2) {
               try {
                  var1.run();
               } catch (Exception var11) {
                  var1.cancel();
               }
            }
         } catch (InterruptedException var14) {
         }
      }
   }
}
