package emulator;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public final class Recovered_62252cc3694f {
   public static Recovered_92e033991c05 __f_a_ef2eb5a644e8;
   private static Hashtable __f_a_95b43b6092b0 = new Hashtable();
   private static ArrayList __f_a_c1edc18eec77 = new ArrayList();
   private static Properties __f_a_ba5b2b11f641 = new Properties();
   private static final String[] __f_a_0447afade992 = new String[]{"api", "family", "device"};

   public static void __m_a_a7421bf54c64(String var0) {
      try {
         DocumentBuilder var2 = DocumentBuilderFactory.newInstance().newDocumentBuilder();

         Object var3;
         try {
            var3 = "".getClass().getResourceAsStream(var0);
         } catch (Exception var10) {
            var3 = new FileInputStream(var0);
         }

         if (var3 == null) {
            throw new Exception("device file could not be found: " + var0);
         } else {
            Document var4 = var2.parse((InputStream)var3);

            for(int var5 = 0; var5 < __f_a_0447afade992.length; ++var5) {
               NodeList var6 = var4.getElementsByTagName(__f_a_0447afade992[var5]);

               for(int var7 = 0; var7 < var6.getLength(); ++var7) {
                  Element var8 = (Element)var6.item(var7);
                  Recovered_92e033991c05 var9 = new Recovered_92e033991c05(var8);
                  __f_a_95b43b6092b0.put(var9.__f_a_388008bbb2ba.toLowerCase(), var9);
                  if (var5 > 0) {
                     __f_a_c1edc18eec77.add(var9.__f_a_388008bbb2ba);
                  }
               }
            }

            Collections.sort(__f_a_c1edc18eec77);
         }
      } catch (Exception var11) {
         Emulator.getEmulator().getLogStream().println("Failed to load XML file.");
      }
   }

   public static boolean __m_a_eef0755b5b4f(String var0) {
      Recovered_92e033991c05 var1;
      if ((var1 = (Recovered_92e033991c05)__f_a_95b43b6092b0.get(var0.toLowerCase())) != null) {
         __f_a_ef2eb5a644e8 = var1;
         return true;
      } else {
         Emulator.getEmulator().getLogStream().println("Not found platform: " + var0);
         return false;
      }
   }

   public static Recovered_92e033991c05 __m_a_65db1e5f7ae0(String var0) {
      return (Recovered_92e033991c05)__f_a_95b43b6092b0.get(var0.toLowerCase());
   }

   public static String __m_a_7b622a9996ce(String var0) {
      return __f_a_ef2eb5a644e8.__m_a_7b622a9996ce(var0);
   }

   public static int __m_a_2f485d5ba3ab(String var0) {
      return __f_a_ef2eb5a644e8 == null ? 0 : __f_a_ef2eb5a644e8.__m_a_2f485d5ba3ab(var0);
   }

   public static void __m_a_0b9788481fd8(String var0, String var1) {
      __f_a_ba5b2b11f641.setProperty(var0.toUpperCase(), var1);
   }

   public static void __m_a_da8c82d5d403() {
      Enumeration var1 = __f_a_ba5b2b11f641.propertyNames();

      while(var1.hasMoreElements()) {
         String var0 = (String)var1.nextElement();
         __f_a_ef2eb5a644e8.__f_a_ba5b2b11f641.setProperty(var0, (String)__f_a_ba5b2b11f641.get(var0));
      }
   }

   public static Enumeration __m_a_0cb1c7cd0396() {
      return Collections.enumeration(__f_a_c1edc18eec77);
   }
}
