package javax.microedition.media.control;

import java.io.OutputStream;
import javax.microedition.media.Control;

public interface RecordControl extends Control {
   void commit();

   String getContentType();

   void reset();

   void setRecordLocation(String var1);

   int setRecordSizeLimit(int var1);

   void setRecordStream(OutputStream var1);

   void startRecord();

   void stopRecord();
}
