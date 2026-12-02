package javax.microedition.media.control;

public interface VideoControl extends GUIControl {
   int USE_DIRECT_VIDEO = 1;

   int getDisplayHeight();

   int getDisplayWidth();

   int getDisplayX();

   int getDisplayY();

   byte[] getSnapshot(String var1);

   int getSourceHeight();

   int getSourceWidth();

   Object initDisplayMode(int var1, Object var2);

   void setDisplayFullScreen(boolean var1);

   void setDisplayLocation(int var1, int var2);

   void setDisplaySize(int var1, int var2);

   void setVisible(boolean var1);
}
