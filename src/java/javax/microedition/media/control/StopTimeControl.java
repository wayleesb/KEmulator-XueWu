package javax.microedition.media.control;

import javax.microedition.media.Control;

public interface StopTimeControl extends Control {
   long RESET = 9223372036854775807L;

   long getStopTime();

   void setStopTime(long var1);
}
