package javax.microedition.media.control;

import javax.microedition.media.Control;

public interface FramePositioningControl extends Control {
   long mapFrameToTime(int var1);

   int mapTimeToFrame(long var1);

   int seek(int var1);

   int skip(int var1);
}
