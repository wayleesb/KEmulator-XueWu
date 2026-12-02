package emulator;

import emulator.custom.Recovered_0b90e73295e6;
import emulator.custom.Recovered_c8df9f62fad3;
import emulator.media.MMFPlayer;
import emulator.ui.IEmulator;
import emulator.ui.swt.Recovered_a484ab02a16b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Enumeration;
import java.util.Properties;
import java.util.Vector;
import java.util.Map.Entry;
import java.util.jar.Attributes;
import java.util.jar.Attributes.Name;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Screen;
import javax.microedition.midlet.MIDlet;
import network.Recovered_4338c261df6f;
import org.apache.tools.zip.ZipEntry;
import org.apache.tools.zip.ZipFile;

public class Emulator {
   private static Recovered_a484ab02a16b __f_a_df8294b5ff61;
   private static MIDlet __f_a_e4d3c3d1d12d;
   private static Canvas __f_a_ad53001170ae;
   private static Screen __f_a_263b1a4bcb78;
   private static Recovered_4338c261df6f __f_a_735cb569fdb4;
   private static Recovered_30e6e8cf1c5b __f_a_7557227f1f4e;
   private static Recovered_c8df9f62fad3 __f_a_d1b75fb08b01 = new Recovered_c8df9f62fad3(ClassLoader.getSystemClassLoader());
   private static Recovered_79621c8c6aea __f_a_76e14d637ef4;
   public static Vector jarLibrarys = new Vector();
   public static Vector jarClasses = new Vector();
   public static String midletJar;
   public static String midletClassName;
   public static String classPath;
   public static String jadPath;
   public static String deviceName = "SonyEricssonK800";
   public static String deviceFile = "/res/plat";
   public static String[] commandLineArguments;

   public static IEmulator getEmulator() {
      return __f_a_df8294b5ff61;
   }

   public static Recovered_79621c8c6aea getRobot() {
      return __f_a_76e14d637ef4;
   }

   public static Canvas getCanvas() {
      return __f_a_ad53001170ae;
   }

   public static void setCanvas(Canvas var0) {
      __f_a_ad53001170ae = var0;
   }

   public static Screen getScreen() {
      return __f_a_263b1a4bcb78;
   }

   public static void setScreen(Screen var0) {
      __f_a_263b1a4bcb78 = var0;
   }

   public static MIDlet getMIDlet() {
      return __f_a_e4d3c3d1d12d;
   }

   public static void setMIDlet(MIDlet var0) {
      __f_a_e4d3c3d1d12d = var0;
   }

   public static Display getCurrentDisplay() {
      return Display.getDisplay(__f_a_e4d3c3d1d12d);
   }

   public static Recovered_4338c261df6f getNetMonitor() {
      return __f_a_735cb569fdb4;
   }

   public static Recovered_30e6e8cf1c5b getEventQueue() {
      return __f_a_7557227f1f4e;
   }

   public static Recovered_c8df9f62fad3 getCustomClassLoader() {
      return __f_a_d1b75fb08b01;
   }

   public static void notifyDestroyed() {
      MMFPlayer.__m_a_da8c82d5d403();
      __f_a_df8294b5ff61.getProperty().saveProperties();
      if (Recovered_b68981c32a9a.__f_m_bbeebd879e1d) {
         __m_a_da8c82d5d403();
      } else {
         __m_b_da8c82d5d403();
      }
   }

   private static void __m_a_da8c82d5d403() {
      if (midletJar != null) {
         try {
            OutputStreamWriter var0 = new OutputStreamWriter(new FileOutputStream(midletJar.substring(0, midletJar.length() - 3) + "jad"), "UTF-8");
            Enumeration var1 = __f_a_df8294b5ff61.__f_a_ba5b2b11f641.keys();

            while(var1.hasMoreElements()) {
               String var2;
               if (!(var2 = (String)var1.nextElement()).equalsIgnoreCase("KEmu-Platform")) {
                  var0.write(var2 + ": " + __f_a_df8294b5ff61.__f_a_ba5b2b11f641.getProperty(var2) + "\r\n");
               }
            }

            if (__f_a_df8294b5ff61.__f_a_ba5b2b11f641.getProperty("MIDlet-Jar-URL") == null) {
               File var3 = new File(midletJar);
               var0.write("MIDlet-Jar-URL: " + var3.getName() + "\r\n");
            }

            if (__f_a_df8294b5ff61.__f_a_ba5b2b11f641.getProperty("MIDlet-Jar-Size") == null) {
               File var5 = new File(midletJar);
               var0.write("MIDlet-Jar-Size: " + var5.length() + "\r\n");
            }

            var0.write("KEmu-Platform: " + deviceName + "\r\n");
            var0.flush();
            var0.close();
         } catch (Exception var4) {
         }
      }
   }

   private static void __m_b_da8c82d5d403() {
      if (midletJar != null) {
         try {
            String var10000;
            String var10001;
            if (midletJar.lastIndexOf("\\") != -1) {
               var10000 = midletJar;
               var10001 = "\\";
            } else {
               var10000 = midletJar;
               var10001 = "/";
            }

            int var0 = var10000.lastIndexOf(var10001);
            String var1 = midletJar.substring(0, var0) + "/kemulator.cfg";
            String var2 = midletJar.substring(var0 + 1, midletJar.lastIndexOf("."));
            Properties var3 = new Properties();
            if (new File(var1).exists()) {
               FileInputStream var5 = new FileInputStream(var1);
               var3.load(var5);
               var5.close();
            }

            var3.setProperty(var2, deviceName);
            FileOutputStream var7 = new FileOutputStream(var1);
            var3.store(var7, "KEmulator platforms");
            var7.close();
         } catch (Exception var6) {
         }
      }
   }

   private static void __m_c_da8c82d5d403() {
      String var0;
      if ((var0 = __f_a_df8294b5ff61.__f_a_ba5b2b11f641.getProperty("KEmu-Platform")) != null) {
         __m_a_a7421bf54c64(var0);
      } else if (midletJar != null) {
         String var10000;
         String var10001;
         if (midletJar.lastIndexOf("\\") != -1) {
            var10000 = midletJar;
            var10001 = "\\";
         } else {
            var10000 = midletJar;
            var10001 = "/";
         }

         int var1 = var10000.lastIndexOf(var10001);
         String var2 = midletJar.substring(0, var1) + "/kemulator.cfg";
         String var3 = midletJar.substring(var1 + 1, midletJar.lastIndexOf("."));

         try {
            FileInputStream var4 = new FileInputStream(var2);
            Properties var5;
            (var5 = new Properties()).load(var4);
            var4.close();
            if ((var0 = var5.getProperty(var3, null)) != null) {
               __m_a_a7421bf54c64(var0);
            }
         } catch (Exception var6) {
         }
      }
   }

   public static String getVersionString() {
      return "KEmulator Lite v0.9.8";
   }

   public static String getInfoString() {
      return getVersionString()
         + "\n© 雪舞复刻\n784055837@qq.com"
         + "\n\n\t"
         + Recovered_b756dad47687.__m_a_392ac51810ab("ABOUT_INFO_EMULATOR", "Mobile Game Emulator")
         + "\n\n"
         + Recovered_b756dad47687.__m_a_392ac51810ab("ABOUT_INFO_APIS", "Support APIs")
         + ":\n\n\t"
         + "MIDP 2.0(JSR118)\n\tNokiaUI 1.1\n\tSamsung 1.0\n\tSprint 1.0\n\tWMA 1.0(JSR120)\n\tM3G 1.1(JSR184)\n\tOpenGL ES(JSR239)\n\t";
   }

   public static void getLibrarys() {
      File var0;
      if ((var0 = new File(getAbsolutePath() + "/libs")).exists() && var0.isDirectory()) {
         File[] var1 = var0.listFiles();

         for(int var2 = 0; var2 < var1.length; ++var2) {
            String var3;
            if ((var3 = var1[var2].getAbsolutePath()).endsWith(".jar")) {
               jarLibrarys.add(var3);
            }
         }
      }
   }

   public static boolean getJarClasses() {
      try {
         if (midletClassName == null) {
            Properties var0 = null;
            File var1;
            if ((var1 = new File(midletJar.substring(0, midletJar.length() - 3) + "jad")).exists()) {
               (var0 = new Properties()).load(new FileInputStream(var1));
               Enumeration var2 = var0.keys();

               while(var2.hasMoreElements()) {
                  String var3 = (String)var2.nextElement();
                  String var4 = var0.getProperty(var3);
                  var4 = new String(var4.getBytes("ISO-8859-1"), "UTF-8");
                  var0.put(var3, var4);
               }
            }

            __f_a_df8294b5ff61.getLogStream().println("Get classes from " + midletJar);
            ZipFile var15;
            Enumeration var17 = (var15 = new ZipFile(midletJar)).getEntries();

            while(var17.hasMoreElements()) {
               ZipEntry var20;
               if ((var20 = (ZipEntry)var17.nextElement()).getName().endsWith(".class")) {
                  String var5 = var20.getName().substring(0, var20.getName().length() - 6).replace('/', '.');
                  jarClasses.add(var5);
                  __f_a_df8294b5ff61.getLogStream().println("Get class " + var5);
               }
            }

            if (var0 == null) {
               try {
                  Attributes var21 = var15.getManifest().getMainAttributes();
                  var0 = new Properties();

                  for(java.util.Iterator entries = var21.entrySet().iterator(); entries.hasNext();) {
                     Entry var27 = (Entry)entries.next();
                     var0.put(((Name)var27.getKey()).toString(), var27.getValue());
                  }
               } catch (Exception var10) {
                  ZipEntry var23 = var15.getEntry("META-INF/MANIFEST.MF");
                  InputStream var6;
                  (var6 = var15.getInputStream(var23)).skip(3L);
                  (var0 = new Properties()).load(var6);
                  var6.close();
                  Enumeration var7 = var0.keys();

                  while(var7.hasMoreElements()) {
                     String var8 = (String)var7.nextElement();
                     String var9 = var0.getProperty(var8);
                     var9 = new String(var9.getBytes("ISO-8859-1"), "UTF-8");
                     var0.put(var8, var9);
                  }
               }
            }

            __f_a_df8294b5ff61.__f_a_ba5b2b11f641 = var0;
            midletClassName = var0.getProperty("MIDlet-1");
            if (midletClassName != null) {
               midletClassName = midletClassName.substring(midletClassName.lastIndexOf(",") + 1).trim();
            }
         } else {
            if (classPath == null) {
               return false;
            }

            String[] var12 = classPath.split(";");

            for(int var13 = 0; var13 < var12.length; ++var13) {
               __f_a_df8294b5ff61.getLogStream().println("Get classes from " + var12[var13]);
               __m_a_1a9c2677fddf(new File(var12[var13]), null);
            }

            Properties var14 = null;
            File var16;
            if (jadPath != null && (var16 = new File(jadPath)).exists()) {
               (var14 = new Properties()).load(new FileInputStream(var16));
               Enumeration var18 = var14.keys();

               while(var18.hasMoreElements()) {
                  String var22 = (String)var18.nextElement();
                  String var25 = var14.getProperty(var22);
                  var25 = new String(var25.getBytes("ISO-8859-1"), "UTF-8");
                  var14.put(var22, var25);
               }
            }

            if (var14 == null) {
               var14 = new Properties();
            }

            __f_a_df8294b5ff61.__f_a_ba5b2b11f641 = var14;
         }
      } catch (Exception var11) {
         __f_a_df8294b5ff61.getLogStream().println(var11.toString());
         return false;
      }

      __m_c_da8c82d5d403();
      return true;
   }

   private static void __m_a_1a9c2677fddf(File var0, String var1) {
      var1 = var1 != null ? var1 + "." : "";
      File[] var2 = var0.listFiles();

      for(int var3 = 0; var3 < var2.length; ++var3) {
         String var4 = var1 + var2[var3].getName();
         if (var2[var3].isDirectory()) {
            __m_a_1a9c2677fddf(var2[var3], var4);
         } else if (var4.endsWith(".class")) {
            jarClasses.add(var4.substring(0, var4.length() - 6));
            __f_a_df8294b5ff61.getLogStream().println("Get class " + var4.substring(0, var4.length() - 6));
         }
      }
   }

   public static File getFileFromClassPath(String var0) {
      if (classPath == null) {
         return null;
      } else {
         String[] var1 = classPath.split(";");

         for(int var2 = 0; var2 < var1.length; ++var2) {
            File var3;
            if ((var3 = new File(var1[var2] + "/" + var0)).exists()) {
               return var3;
            }
         }

         return null;
      }
   }

   public static void setupMRUList() {
      if (midletJar != null || !Recovered_b68981c32a9a.__f_a_0447afade992[0].trim().equalsIgnoreCase("")) {
         if (Recovered_b68981c32a9a.__f_a_0447afade992[0].trim().equalsIgnoreCase("")) {
            Recovered_b68981c32a9a.__f_a_0447afade992[0] = midletJar;
         } else {
            if (midletJar != null) {
               for(int var0 = 4; var0 > 0; --var0) {
                  if (Recovered_b68981c32a9a.__f_a_0447afade992[var0].equalsIgnoreCase(Recovered_b68981c32a9a.__f_a_0447afade992[0])) {
                     Recovered_b68981c32a9a.__f_a_0447afade992[var0] = Recovered_b68981c32a9a.__f_a_0447afade992[1];
                     Recovered_b68981c32a9a.__f_a_0447afade992[1] = Recovered_b68981c32a9a.__f_a_0447afade992[0];
                     if (!Recovered_b68981c32a9a.__f_a_0447afade992[0].equalsIgnoreCase(midletJar)) {
                        Recovered_b68981c32a9a.__f_a_0447afade992[0] = midletJar;
                     }

                     return;
                  }
               }
            }

            int var1;
            for(var1 = 4; var1 > 0; --var1) {
               if (Recovered_b68981c32a9a.__f_a_0447afade992[var1].equalsIgnoreCase(Recovered_b68981c32a9a.__f_a_0447afade992[0])) {
                  Recovered_b68981c32a9a.__f_a_0447afade992[var1] = Recovered_b68981c32a9a.__f_a_0447afade992[1];
                  Recovered_b68981c32a9a.__f_a_0447afade992[1] = Recovered_b68981c32a9a.__f_a_0447afade992[0];
                  break;
               }
            }

            if (var1 == 0) {
               for(int var2 = 4; var2 > 0; --var2) {
                  Recovered_b68981c32a9a.__f_a_0447afade992[var2] = Recovered_b68981c32a9a.__f_a_0447afade992[var2 - 1];
               }
            }

            String[] var10000;
            byte var10001;
            String var10002;
            if (midletJar == null) {
               var10000 = Recovered_b68981c32a9a.__f_a_0447afade992;
               var10001 = 0;
               var10002 = "";
            } else {
               var10000 = Recovered_b68981c32a9a.__f_a_0447afade992;
               var10001 = 0;
               var10002 = midletJar;
            }

            var10000[var10001] = var10002;
         }
      }
   }

   private static void __m_d_da8c82d5d403() {
      System.setProperty("microedition.configuration", "CDLC1.1");
      System.setProperty("microedition.profiles", "MIDP2.0");
      System.setProperty("microedition.m3g.version", "1.1");
      System.setProperty("microedition.encoding", Recovered_b68981c32a9a.__f_a_388008bbb2ba);
      if (System.getProperty("microedition.locale") == null) {
         System.setProperty("microedition.locale", "en_US");
      }

      if (System.getProperty("microedition.platform") == null) {
         System.setProperty("microedition.platform", deviceName);
      }

      System.setProperty("microedition.media.version", "1.0");
      System.setProperty("supports.mixing", "true");
      System.setProperty("supports.audio.capture", "false");
      System.setProperty("supports.video.capture", "false");
      System.setProperty("supports.recording", "false");
      System.setProperty("microedition.io.file.FileConnection.version", "1.0");
      System.setProperty("microedition.pim.version", "1.0");
      System.setProperty("bluetooth.api.version", "1.0");
      if (System.getProperty("wireless.messaging.sms.smsc") == null) {
         System.setProperty("wireless.messaging.sms.smsc", "+8613800010000");
      }

      if (System.getProperty("wireless.messaging.mms.mmsc") == null) {
         System.setProperty("wireless.messaging.mms.mmsc", "http://mms.kemulator.com");
      }
   }

   public static void main(String[] var0) {
      commandLineArguments = var0;
      Recovered_b756dad47687.__m_a_da8c82d5d403();
      __f_a_df8294b5ff61 = new Recovered_a484ab02a16b();
      Recovered_4295a515b8bd.__m_a_a7421bf54c64("emulator");
      Recovered_76e5a2c81f30.__m_a_f633c984d8bb(true);
      __f_a_df8294b5ff61.getLogStream().stdout(getVersionString() + " Running...");
      __m_a_f4e5dcbcf09c(var0);
      Recovered_62252cc3694f.__m_a_a7421bf54c64(deviceFile);
      __m_a_a7421bf54c64(deviceName);
      setupMRUList();
      if (midletClassName == null && midletJar == null) {
         __f_a_df8294b5ff61.__m_a_23e856c047b1().__m_a_f633c984d8bb(false);
         Recovered_a484ab02a16b.__m_a_da8c82d5d403();
      } else {
         __f_a_76e14d637ef4 = new Recovered_79621c8c6aea();
         getLibrarys();
         if (!getJarClasses()) {
            __f_a_df8294b5ff61.__m_a_23e856c047b1()
               .__m_a_a7421bf54c64(
                  Recovered_b756dad47687.__m_a_392ac51810ab("LOAD_CLASSES_ERROR", "Get Classes Failed!! Plz check the input jar or classpath.")
               );
         } else {
            InputStream var1 = null;
            String var2;
            if ((var2 = __f_a_df8294b5ff61.getAppProperty("MIDlet-Icon")) != null) {
               var1 = Recovered_0b90e73295e6.__m_a_9131ad99525f(var2);
            } else if ((var2 = __f_a_df8294b5ff61.getAppProperty("MIDlet-1")) != null) {
               try {
                  var1 = Recovered_0b90e73295e6.__m_a_9131ad99525f(var2.split(",")[1].trim());
               } catch (Exception var9) {
               }
            }

            __f_a_df8294b5ff61.__m_a_23e856c047b1().__m_a_dbfd59a4e611(var1);
            __m_d_da8c82d5d403();
            if (midletClassName == null) {
               __f_a_df8294b5ff61.__m_a_23e856c047b1()
                  .__m_a_a7421bf54c64(
                     Recovered_b756dad47687.__m_a_392ac51810ab("LOAD_MIDLET_ERROR", "Can not find MIDlet class. Plz check jad or use -midlet param.")
                  );
            } else {
               getEmulator().getLogStream().stdout("Launch MIDlet class: " + midletClassName);

               Class var3;
               try {
                  var3 = Class.forName(midletClassName, true, __f_a_d1b75fb08b01);
               } catch (Exception var7) {
                  var7.printStackTrace();
                  __f_a_df8294b5ff61.__m_a_23e856c047b1()
                     .__m_a_a7421bf54c64(
                        Recovered_b756dad47687.__m_a_392ac51810ab("FAIL_LAUNCH_MIDLET", "Fail to launch the MIDlet class:") + " " + midletClassName
                     );
                  return;
               } catch (Error var8) {
                  var8.printStackTrace();
                  __f_a_df8294b5ff61.__m_a_23e856c047b1()
                     .__m_a_a7421bf54c64(
                        Recovered_b756dad47687.__m_a_392ac51810ab("FAIL_LAUNCH_MIDLET", "Fail to launch the MIDlet class:") + " " + midletClassName
                     );
                  return;
               }

               __f_a_7557227f1f4e = new Recovered_30e6e8cf1c5b();
               __f_a_735cb569fdb4 = new Recovered_4338c261df6f();

               try {
                  var3.newInstance();
               } catch (Exception var5) {
                  var5.printStackTrace();
                  __f_a_7557227f1f4e.__m_a_da8c82d5d403();
                  __f_a_df8294b5ff61.__m_a_23e856c047b1()
                     .__m_a_a7421bf54c64(
                        Recovered_b756dad47687.__m_a_392ac51810ab("FAIL_LAUNCH_MIDLET", "Fail to launch the MIDlet class:") + " " + midletClassName
                     );
                  return;
               } catch (Error var6) {
                  var6.printStackTrace();
                  __f_a_7557227f1f4e.__m_a_da8c82d5d403();
                  __f_a_df8294b5ff61.__m_a_23e856c047b1()
                     .__m_a_a7421bf54c64(
                        Recovered_b756dad47687.__m_a_392ac51810ab("FAIL_LAUNCH_MIDLET", "Fail to launch the MIDlet class:") + " " + midletClassName
                     );
                  return;
               }

               __f_a_7557227f1f4e.__m_a_d00df7729def(10);
               __f_a_df8294b5ff61.__m_a_23e856c047b1().__m_a_f633c984d8bb(true);
               Recovered_a484ab02a16b.__m_a_da8c82d5d403();
            }
         }
      }
   }

   private static void __m_a_a7421bf54c64(String var0) {
      deviceName = var0;
      if (!Recovered_62252cc3694f.__m_a_eef0755b5b4f(deviceName)) {
         deviceName = "SonyEricssonK800";
         Recovered_62252cc3694f.__m_a_eef0755b5b4f(deviceName);
      }

      __f_a_df8294b5ff61.getProperty().setCustomProperties();
      __f_a_df8294b5ff61.getProperty().updateCustomProperties();
      __f_a_df8294b5ff61.getProperty().resetDeviceName();
      Recovered_a85676b0b1eb.__m_a_da8c82d5d403();
   }

   static boolean __m_a_f4e5dcbcf09c(String[] var0) {
      String var1 = "";
      if (var0.length < 1) {
         return false;
      } else {
         for(int var2 = 0; var2 < var0.length; ++var2) {
            String var3;
            if ((var3 = var0[var2].trim()).startsWith("-")) {
               if ((var1 = var3.substring(1).toLowerCase()).equals("awt")) {
                  Recovered_b68981c32a9a.__f_a_a83dd0ccbffe = 1;
                  commandLineArguments[var2] = "";
               } else if (var1.equals("swt")) {
                  Recovered_b68981c32a9a.__f_a_a83dd0ccbffe = 0;
                  commandLineArguments[var2] = "";
               } else if (var1.equals("wgl")) {
                  Recovered_b68981c32a9a.__f_b_a83dd0ccbffe = 0;
               } else if (var1.equals("lwj")) {
                  Recovered_b68981c32a9a.__f_b_a83dd0ccbffe = 1;
               }
            } else if (var1.equalsIgnoreCase("jar")) {
               midletJar = var3;
            } else if (var1.equalsIgnoreCase("midlet")) {
               midletClassName = var0[var2];
            } else if (var1.equalsIgnoreCase("cp")) {
               classPath = var3;
            } else if (var1.equalsIgnoreCase("jad")) {
               jadPath = var3;
            } else if (var1.equalsIgnoreCase("rec")) {
               if (new File(var3).exists()) {
                  Recovered_b68981c32a9a.__f_b_388008bbb2ba = var3;
                  Recovered_b68981c32a9a.__f_q_bbeebd879e1d = true;
               } else {
                  Recovered_b68981c32a9a.__f_b_388008bbb2ba = null;
                  Recovered_b68981c32a9a.__f_q_bbeebd879e1d = false;
               }
            } else if (var1.equalsIgnoreCase("device")) {
               deviceName = var3;
            } else if (var1.equalsIgnoreCase("devicefile")) {
               deviceFile = var3;
            } else if (var1.equalsIgnoreCase("fontname")) {
               getEmulator().getProperty().setDefaultFontName(var3);
            } else if (var1.equalsIgnoreCase("fontsmall")) {
               getEmulator().getProperty().setFontSmallSize(Integer.parseInt(var3));
            } else if (var1.equalsIgnoreCase("fontmedium")) {
               getEmulator().getProperty().getFontMediumSize(Integer.parseInt(var3));
            } else if (var1.equalsIgnoreCase("fontlarge")) {
               getEmulator().getProperty().getFontLargeSize(Integer.parseInt(var3));
            }
         }

         return true;
      }
   }

   public static String getAbsoluteFile() {
      String var0 = new Emulator().getClass().getProtectionDomain().getCodeSource().getLocation().getFile().substring(1);

      try {
         return URLDecoder.decode(var0, "UTF-8");
      } catch (UnsupportedEncodingException var2) {
         return var0;
      }
   }

   public static String getAbsolutePath() {
      String var0;
      return (var0 = getAbsoluteFile()).substring(0, var0.lastIndexOf(47));
   }

   public static void loadGame(String var0, int var1, int var2, boolean var3) {
      String var4;
      String var10000;
      if ((var4 = System.getProperty("java.home")) != null && var4.length() >= 1) {
         var4 = var4 + "\\bin\\java.exe";
         File var5;
         var10000 = (var5 = new File(var4)).exists() && var5.isFile() ? "\"" + var4 + "\"" : "java";
      } else {
         var10000 = "java";
      }

      var4 = var10000;
      String var13 = " -cp \"" + System.getProperty("java.class.path") + "\"";
      String var6 = " emulator.Emulator";
      StringBuffer var7 = new StringBuffer(100);
      if (var0 == null) {
         for(int var8 = 0; var8 < commandLineArguments.length; ++var8) {
            var7.append(" " + commandLineArguments[var8]);
         }

         __m_a_ff729885af40(var7, "-jar");
         __m_a_ff729885af40(var7, "-cp");
         __m_a_ff729885af40(var7, "-jad");
      } else {
         var7.append(" -jar \"" + var0 + "\"");
      }

      if (Recovered_b68981c32a9a.__f_b_388008bbb2ba != null) {
         var7.append(" -rec \"" + Recovered_b68981c32a9a.__f_b_388008bbb2ba + "\"");
      }

      if (var1 == 1) {
         var7.append(" -awt");
      } else if (var1 == 0) {
         var7.append(" -swt");
      }

      if (var2 == 1) {
         var7.append(" -lwj");
      } else if (var2 == 0) {
         var7.append(" -wgl");
      }

      String[] var14;
      (var14 = new String[2])[0] = "cmd.exe";
      var14[1] = var4 + var13 + var6 + var7;
      String[] var15;
      byte var10001;
      StringBuffer var10002;
      String var10003;
      if (var3) {
         var15 = var14;
         var10001 = 1;
         var10002 = new StringBuffer().append("/c start cmd.exe /c \"").append(var14[1]);
         var10003 = " && pause \"";
      } else {
         var15 = var14;
         var10001 = 1;
         var10002 = new StringBuffer().append("/c \"").append(var14[1]);
         var10003 = "\"";
      }

      var15[var10001] = var10002.append(var10003).toString();
      getEmulator().getLogStream().print(var14[0] + " " + var14[1]);
      notifyDestroyed();

      try {
         Runtime.getRuntime().exec(var14);
      } catch (Exception var10) {
         AntiCrack(var10);
      }

      System.exit(0);
   }

   private static void __m_a_ff729885af40(StringBuffer var0, String var1) {
      int var2;
      if ((var2 = var0.indexOf(var1)) != -1) {
         var2 += var1.length() + 1;
         var0.insert(var2, "\"");
         if ((var2 = var0.indexOf("-", var2)) != -1) {
            var0.insert(var2 - 1, "\"");
            return;
         }

         var0.append("\"");
      }
   }

   public static void AntiCrack(Exception var0) {
      var0.toString();
   }

   public static native void regAssociateJar(String var0, String var1, String var2);

   public static native void unregAssociateJar(String var0);

   public static native void regRightMenu(String var0);

   public static native void unregRightMenu();
}
