package javax.microedition.media;

import javax.microedition.media.control.ToneControlImpl;
import javax.microedition.media.control.VolumeControlImpl;

public class ToneImpl implements Player {
   Control __f_a_29b4b7c27ac4 = new ToneControlImpl();
   Control __f_b_29b4b7c27ac4 = new VolumeControlImpl(this);
   Control[] __f_a_39229868e0ea = new Control[]{this.__f_a_29b4b7c27ac4, this.__f_b_29b4b7c27ac4};

   public void addPlayerListener(PlayerListener var1) throws IllegalStateException {
   }

   public void close() {
   }

   public void deallocate() throws IllegalStateException {
   }

   public String getContentType() {
      return null;
   }

   public long getDuration() {
      return 0L;
   }

   public long getMediaTime() {
      return 0L;
   }

   public int getState() {
      return 0;
   }

   public void prefetch() throws IllegalStateException, MediaException {
   }

   public void realize() throws IllegalStateException, MediaException {
   }

   public void removePlayerListener(PlayerListener var1) throws IllegalStateException {
   }

   public void setLoopCount(int var1) {
   }

   public long setMediaTime(long var1) {
      return 0L;
   }

   public void start() throws IllegalStateException, MediaException {
   }

   public void stop() throws IllegalStateException, MediaException {
   }

   public Control getControl(String var1) {
      if (var1 == "VolumeControl") {
         return this.__f_b_29b4b7c27ac4;
      } else {
         return var1 == "ToneControl" ? this.__f_a_29b4b7c27ac4 : null;
      }
   }

   public Control[] getControls() {
      return this.__f_a_39229868e0ea;
   }

   public TimeBase getTimeBase() {
      return null;
   }

   public void setTimeBase(TimeBase var1) throws MediaException {
   }
}
