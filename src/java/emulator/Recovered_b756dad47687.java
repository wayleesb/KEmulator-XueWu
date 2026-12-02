package emulator;

import java.io.FileInputStream;
import java.util.Properties;
import java.util.PropertyResourceBundle;

public final class Recovered_b756dad47687 {
   static PropertyResourceBundle __f_a_67d3cb131c4b;
   static String __f_a_388008bbb2ba;

   public static void __m_a_da8c82d5d403() {
      String language = "default";
      try {
         FileInputStream settings = new FileInputStream(Emulator.getAbsolutePath() + "/property.txt");
         Properties properties = new Properties();
         try {
            properties.load(settings);
            String selected = properties.getProperty("InterfaceLanguage", "default");
            if (selected.equals("chinese") || selected.equals("english") || selected.equals("russian")) {
               language = selected;
            }
         } finally {
            settings.close();
         }
      } catch (Exception ignored) {
      }
      try {
         FileInputStream var0;
         try {
            var0 = new FileInputStream(Emulator.getAbsolutePath() + "/language/" + language + ".txt");
         } catch (Exception missingLanguage) {
            var0 = new FileInputStream(Emulator.getAbsolutePath() + "/language/default.txt");
         }
         try {
            __f_a_67d3cb131c4b = new PropertyResourceBundle(var0);
         } finally {
            var0.close();
         }
         __f_a_388008bbb2ba = __f_a_67d3cb131c4b.getString("LOCAL_ENCODEING");
      } catch (Exception var1) {
         __f_a_67d3cb131c4b = null;
      }
   }

   public static String __m_a_392ac51810ab(String var0, String var1) {
      if (__f_a_67d3cb131c4b != null) {
         try {
            return new String(__f_a_67d3cb131c4b.getString(var0).getBytes("ISO-8859-1"), __f_a_388008bbb2ba);
         } catch (Exception var3) {
            return var1;
         }
      } else {
         return var1;
      }
   }
}
