package javax.wireless.messaging;

import java.util.Date;

public class TextMessageImpl implements TextMessage {
   protected String url;
   protected String data;
   protected long timeStamp;

   public TextMessageImpl(String var1, String var2) {
      this.data = var2;
      this.url = var1;
      this.timeStamp = System.currentTimeMillis();
   }

   public String getPayloadText() {
      return this.data;
   }

   public void setPayloadText(String var1) {
      this.data = var1;
   }

   public String getAddress() {
      return this.url;
   }

   public void setAddress(String var1) {
      this.url = var1;
   }

   public Date getTimestamp() {
      return new Date(this.timeStamp);
   }
}
