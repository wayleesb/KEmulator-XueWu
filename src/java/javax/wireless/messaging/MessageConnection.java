package javax.wireless.messaging;

import java.io.IOException;
import java.io.InterruptedIOException;
import javax.microedition.io.Connection;

public interface MessageConnection extends Connection {
   String TEXT_MESSAGE = "text";
   String BINARY_MESSAGE = "binary";
   String MULTIPART_MESSAGE = "multipart";

   Message newMessage(String var1);

   Message newMessage(String var1, String var2);

   void send(Message var1) throws IOException, InterruptedIOException;

   Message receive() throws IOException, InterruptedIOException;

   void setMessageListener(MessageListener var1) throws IOException;

   int numberOfSegments(Message var1);
}
