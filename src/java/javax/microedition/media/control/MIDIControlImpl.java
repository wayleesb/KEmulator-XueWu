package javax.microedition.media.control;

import javax.microedition.media.MediaException;

public class MIDIControlImpl implements MIDIControl {
   public boolean isBankQuerySupported() {
      return false;
   }

   public int[] getProgram(int var1) throws MediaException {
      return null;
   }

   public int getChannelVolume(int var1) {
      return -1;
   }

   public void setProgram(int var1, int var2, int var3) {
   }

   public void setChannelVolume(int var1, int var2) {
   }

   public int[] getBankList(boolean var1) throws MediaException {
      return null;
   }

   public int[] getProgramList(int var1) throws MediaException {
      return null;
   }

   public String getProgramName(int var1, int var2) throws MediaException {
      return null;
   }

   public String getKeyName(int var1, int var2, int var3) throws MediaException {
      return null;
   }

   public void shortMidiEvent(int var1, int var2, int var3) {
   }

   public int longMidiEvent(byte[] var1, int var2, int var3) {
      return -1;
   }
}
