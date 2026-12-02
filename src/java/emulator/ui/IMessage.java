package emulator.ui;

import java.io.IOException;
import java.io.InterruptedIOException;
import javax.wireless.messaging.Message;

public interface IMessage {
   Message receive(String var1) throws IOException, InterruptedIOException;

   void send(Message var1, String var2) throws IOException, InterruptedIOException;
}
