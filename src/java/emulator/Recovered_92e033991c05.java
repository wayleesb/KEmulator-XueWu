package emulator;

import java.util.Enumeration;
import java.util.Properties;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public final class Recovered_92e033991c05 {
   String __f_a_388008bbb2ba;
   Properties __f_a_ba5b2b11f641 = new Properties();
   Recovered_92e033991c05 __f_a_ef2eb5a644e8;

   public Recovered_92e033991c05(Element var1) {
      this.__f_a_388008bbb2ba = var1.getAttribute("name");
      this.__m_a_2fa90e765d22(var1);
   }

   private void __m_a_2fa90e765d22(Element var1) {
      NodeList var2 = var1.getChildNodes();

      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         Node var4;
         Element var5;
         if ((var4 = var2.item(var3)).getNodeType() == 1 && (var5 = (Element)var4).getNodeName().toLowerCase() == "define") {
            this.__m_b_2fa90e765d22(var5);
         }
      }

      this.__f_a_ef2eb5a644e8 = Recovered_62252cc3694f.__m_a_65db1e5f7ae0(var1.getAttribute("parent").toLowerCase());

      Recovered_92e033991c05 var7;
      for(Recovered_92e033991c05 var10000 = this; (var7 = var10000.__f_a_ef2eb5a644e8) != null; var10000 = var7) {
         Enumeration var8 = var7.__f_a_ba5b2b11f641.keys();

         while(var8.hasMoreElements()) {
            String var9 = (String)var8.nextElement();
            String var6 = (String)var7.__f_a_ba5b2b11f641.get(var9);
            if (!this.__f_a_ba5b2b11f641.containsKey(var9)) {
               this.__f_a_ba5b2b11f641.put(var9, var6);
            }
         }
      }
   }

   private void __m_b_2fa90e765d22(Element var1) {
      String var2 = var1.getAttribute("name");
      String var3 = var1.getAttribute("value");
      if (!this.__f_a_ba5b2b11f641.containsKey(var2)) {
         this.__f_a_ba5b2b11f641.put(var2, var3);
      }
   }

   public final int __m_a_2f485d5ba3ab(String var1) {
      int var2 = 0;

      try {
         var2 = Integer.parseInt(this.__m_a_7b622a9996ce(var1));
      } catch (Exception var4) {
      }

      return var2;
   }

   public final String __m_a_7b622a9996ce(String var1) {
      String var2;
      if ((var2 = (String)this.__f_a_ba5b2b11f641.get(var1)) == null) {
         var2 = "";
      }

      return var2;
   }

   public final boolean __m_a_aae029aa0a82() {
      return this.__m_a_2f485d5ba3ab("NOKIA_UI") == 1;
   }
}
