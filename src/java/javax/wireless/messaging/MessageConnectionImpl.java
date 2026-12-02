package javax.wireless.messaging;

import emulator.Emulator;
import java.io.IOException;
import java.io.InterruptedIOException;

public class MessageConnectionImpl implements MessageConnection {
   private final String __f_a_388008bbb2ba;
   private MessageListener __f_a_14534ae5363a;
   private boolean __f_a_bbeebd879e1d;

   public MessageConnectionImpl(String var1) {
      this.__f_a_388008bbb2ba = var1;
      this.__f_a_14534ae5363a = null;
      this.__f_a_bbeebd879e1d = false;
   }

   public Message newMessage(String var1) {
      return this.newMessage(var1, this.__f_a_388008bbb2ba);
   }

   public Message newMessage(String var1, String var2) {
      if (var1 == "text") {
         return new TextMessageImpl(var2, null);
      } else {
         return var1 == "binary" ? new Recovered_3e4dfa9ee6c1(var2, null) : null;
      }
   }

   public void send(Message var1) throws IOException, InterruptedIOException {
      Emulator.getEmulator().getMessage().send(var1, this.__f_a_388008bbb2ba);
   }

   public Message receive() throws IOException, InterruptedIOException {
      Message var1 = null;

      while(var1 == null && !this.__f_a_bbeebd879e1d) {
         try {
            var1 = Emulator.getEmulator().getMessage().receive(this.__f_a_388008bbb2ba);
            Thread.sleep(1L);
         } catch (InterruptedException var3) {
         }
      }

      if (var1 != null) {
         this.__f_a_14534ae5363a.notifyIncomingMessage(this);
      }

      return var1;
   }

   public void setMessageListener(MessageListener var1) throws IOException {
      this.__f_a_14534ae5363a = var1;
   }

   public int numberOfSegments(Message var1) {
      TextMessageImpl var2;
      return var1 instanceof TextMessageImpl ? (var2 = (TextMessageImpl)var1).data.length() / 160 + 1 : 1;
   }

   public void close() throws IOException {
      this.__f_a_bbeebd879e1d = true;
   }
}
