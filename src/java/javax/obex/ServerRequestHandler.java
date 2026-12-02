package javax.obex;

public class ServerRequestHandler {
   private long __f_a_6da43b944e49;

   protected ServerRequestHandler() {
   }

   public final HeaderSet createHeaderSet() {
      return null;
   }

   public void setConnectionID(long var1) {
      this.__f_a_6da43b944e49 = var1;
   }

   public long getConnectionID() {
      return this.__f_a_6da43b944e49;
   }

   public int onConnect(HeaderSet var1, HeaderSet var2) {
      return 0;
   }

   public void onDisconnect(HeaderSet var1, HeaderSet var2) {
   }

   public int onSetPath(HeaderSet var1, HeaderSet var2, boolean var3, boolean var4) {
      return 0;
   }

   public int onDelete(HeaderSet var1, HeaderSet var2) {
      return 0;
   }

   public int onPut(Operation var1) {
      return 0;
   }

   public int onGet(Operation var1) {
      return 0;
   }

   public void onAuthenticationFailure(byte[] var1) {
   }
}
