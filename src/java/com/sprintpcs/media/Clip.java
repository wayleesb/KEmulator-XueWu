package com.sprintpcs.media;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.microedition.io.Connector;
import javax.microedition.io.InputConnection;
import javax.microedition.media.Manager;
import javax.microedition.media.PlayerImpl;

public class Clip {
   protected int priority;
   protected int vibration;
   private String __f_a_388008bbb2ba = null;
   private String __f_b_388008bbb2ba = null;
   private byte[] __f_a_1be31765b9ea = null;

   public Clip(String var1, String var2, int var3, int var4) throws IOException {
      this.__f_a_388008bbb2ba = var1;
      this.__f_b_388008bbb2ba = var2;
      this.priority = var3;
      this.vibration = var4;
   }

   public Clip(byte[] var1, String var2, int var3, int var4) throws IOException {
      this.__f_a_1be31765b9ea = var1;
      this.__f_b_388008bbb2ba = var2;
      this.priority = var3;
      this.vibration = var4;
   }

   public String getContentType() {
      return this.__f_b_388008bbb2ba;
   }

   final javax.microedition.media.Player __m_a_39541ae4dce9() {
      ByteArrayInputStream var1 = null;
      javax.microedition.media.Player var2 = null;

      try {
         label33: {
            javax.microedition.media.Player var5;
            java.io.InputStream input;
            label32: {
               if (this.__f_a_388008bbb2ba != null) {
                  if (this.__f_a_388008bbb2ba.indexOf(58) == -1) {
                     var5 = Manager.createPlayer(this.__f_a_388008bbb2ba);
                     break label32;
                  }

                  input = ((InputConnection)Connector.open(this.__f_a_388008bbb2ba)).openInputStream();
               } else {
                  if (this.__f_a_1be31765b9ea == null) {
                     break label33;
                  }

                  input = var1 = new ByteArrayInputStream(this.__f_a_1be31765b9ea);
               }

               var5 = Manager.createPlayer(input, this.__f_b_388008bbb2ba);
            }

            var2 = var5;
         }

         if (var2 != null) {
            var2.prefetch();
         }

         if (var1 != null) {
            var1.close();
         }
      } catch (Exception var4) {
         var4.printStackTrace();
      }

      return var2;
   }

   public String getStateString() {
      String var1;
      javax.microedition.media.Player var2;
      label20: {
         var1 = "Inactive";
         var2 = null;
         javax.microedition.media.Player var10000;
         if (Player.__f_a_230306e22a1b == this) {
            var1 = "Active Clip: ";
            var10000 = Player.__f_a_2f4f68a3dd99;
         } else {
            if (Player.__f_b_230306e22a1b != this) {
               break label20;
            }

            var1 = "Background Clip: ";
            var10000 = Player.__f_b_2f4f68a3dd99;
         }

         var2 = var10000;
      }

      if (var2 != null && var2 instanceof PlayerImpl) {
         var1 = var1 + ((PlayerImpl)var2).getState();
      }

      return var1;
   }
}
