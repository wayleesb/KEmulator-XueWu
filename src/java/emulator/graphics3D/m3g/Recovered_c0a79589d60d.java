package emulator.graphics3D.m3g;

import emulator.Emulator;
import emulator.custom.Recovered_0b90e73295e6;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Vector;
import java.util.zip.Inflater;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;
import javax.microedition.io.InputConnection;
import javax.microedition.lcdui.Image;
import javax.microedition.m3g.AnimationController;
import javax.microedition.m3g.AnimationTrack;
import javax.microedition.m3g.Appearance;
import javax.microedition.m3g.Background;
import javax.microedition.m3g.Camera;
import javax.microedition.m3g.CompositingMode;
import javax.microedition.m3g.Fog;
import javax.microedition.m3g.Group;
import javax.microedition.m3g.Image2D;
import javax.microedition.m3g.IndexBuffer;
import javax.microedition.m3g.KeyframeSequence;
import javax.microedition.m3g.Light;
import javax.microedition.m3g.Material;
import javax.microedition.m3g.Mesh;
import javax.microedition.m3g.MorphingMesh;
import javax.microedition.m3g.Node;
import javax.microedition.m3g.Object3D;
import javax.microedition.m3g.PolygonMode;
import javax.microedition.m3g.SkinnedMesh;
import javax.microedition.m3g.Sprite3D;
import javax.microedition.m3g.Texture2D;
import javax.microedition.m3g.Transform;
import javax.microedition.m3g.Transformable;
import javax.microedition.m3g.TriangleStripArray;
import javax.microedition.m3g.VertexArray;
import javax.microedition.m3g.VertexBuffer;
import javax.microedition.m3g.World;

public final class Recovered_c0a79589d60d {
   static final byte[] __f_a_1be31765b9ea = new byte[]{-85, 74, 83, 82, 49, 56, 52, -69, 13, 10, 26, 10};
   static final byte[] __f_b_1be31765b9ea = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
   private static final Boolean __f_a_6c785b53317a = new Boolean(false);
   private static final Boolean __f_b_6c785b53317a = new Boolean(true);
   private Vector __f_a_9710203407b8 = new Vector();
   private Vector __f_b_9710203407b8 = new Vector();
   private Vector __f_c_9710203407b8 = new Vector();
   private Vector __f_d_9710203407b8 = null;
   private String __f_a_388008bbb2ba;
   private String __f_b_388008bbb2ba;
   private int __f_a_a83dd0ccbffe;
   private boolean __f_a_bbeebd879e1d;
   private boolean __f_b_bbeebd879e1d;

   public static Object3D[] __m_a_065d041a294c(String var0) throws IOException {
      if (var0 == null) {
         throw new NullPointerException();
      } else {
         try {
            return new Recovered_c0a79589d60d().__m_b_065d041a294c(var0);
         } catch (SecurityException var2) {
            throw var2;
         } catch (IOException var3) {
            throw var3;
         } catch (Exception var4) {
            throw new IOException(var4.toString());
         }
      }
   }

   public static Object3D[] __m_a_5d9c49bf50f4(byte[] var0, int var1) throws IOException {
      if (var0 == null) {
         throw new NullPointerException();
      } else {
         try {
            return new Recovered_c0a79589d60d().__m_b_5d9c49bf50f4(var0, var1);
         } catch (SecurityException var3) {
            throw var3;
         } catch (IOException var4) {
            throw var4;
         } catch (Exception var5) {
            throw new IOException(var5.toString());
         }
      }
   }

   private Recovered_c0a79589d60d() {
   }

   private Recovered_c0a79589d60d(Vector var1, String var2) {
      this.__f_b_388008bbb2ba = var2;
      this.__f_c_9710203407b8 = var1;
   }

   private Object3D[] __m_b_065d041a294c(String var1) throws IOException {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (this.__m_a_eef0755b5b4f(var1)) {
         throw new IOException("Reference loop detected.");
      } else {
         this.__f_a_388008bbb2ba = var1;
         this.__f_c_9710203407b8.addElement(var1);
         Recovered_3397e0cf6bcc var2;
         int var3 = __m_f_03647206cc2a(var2 = new Recovered_3397e0cf6bcc(this.__m_b_9131ad99525f(var1), 12));
         var2.__m_a_da8c82d5d403();
         Object3D[] var4 = this.__m_a_440c37950def(var2, var3);
         this.__f_c_9710203407b8.removeElement(var1);
         return var4;
      }
   }

   private Object3D[] __m_b_5d9c49bf50f4(byte[] var1, int var2) throws IOException {
      if (var1 == null) {
         throw new NullPointerException("Resource byte array is null.");
      } else {
         int var3 = __m_a_4e6e478e49d2(var1, var2);
         ByteArrayInputStream var4 = new ByteArrayInputStream(var1, var2, var1.length - var2);
         return this.__m_a_440c37950def(var4, var3);
      }
   }

   private Object3D[] __m_a_440c37950def(InputStream var1, int var2) throws IOException {
      if (var2 == 1) {
         return this.__m_b_30d86f3d05b6(var1);
      } else if (var2 == 2) {
         return __m_a_30d86f3d05b6(var1);
      } else {
         throw new IOException("File not recognized.");
      }
   }

   private static Object3D[] __m_a_30d86f3d05b6(InputStream var0) throws IOException {
      return new Object3D[]{new Image2D(100, Image.createImage(var0))};
   }

   private Object3D[] __m_b_30d86f3d05b6(InputStream var1) throws IOException {
      var1.skip((long)__f_a_1be31765b9ea.length);

      while(this.__m_a_1d3411cf768f(var1)) {
         ++this.__f_a_a83dd0ccbffe;
      }

      return this.__m_a_2921584a4cfd();
   }

   private boolean __m_a_1d3411cf768f(InputStream var1) throws IOException {
      if (this.__f_a_a83dd0ccbffe > 1 && this.__f_b_bbeebd879e1d && !this.__f_a_bbeebd879e1d) {
         throw new IOException("No external sections (" + this.__f_a_388008bbb2ba + ").");
      } else {
         Recovered_d494d5948e44 var2;
         int var3;
         if ((var3 = __m_a_03647206cc2a(var2 = new Recovered_d494d5948e44(var1))) == -1) {
            return false;
         } else if (this.__f_a_a83dd0ccbffe == 0 && var3 != 0) {
            throw new IOException("Compressed header (" + this.__f_a_388008bbb2ba + ").");
         } else {
            long var5 = __m_a_1744464cbcb1(var2);
            long var7 = __m_a_1744464cbcb1(var2);
            Object var9 = null;
            if (var3 == 0) {
               var9 = var2;
               if (var7 != var5 - 13L) {
                  Emulator.getEmulator().getLogStream().println("M3GLoader: Section length mismatch!!!");
                  return false;
               }
            } else {
               if (var3 != 1) {
                  Emulator.getEmulator().getLogStream().println("M3GLoader: Unrecognized compression schemeh(" + var3 + ")!!!");
                  return false;
               }

               byte[] var10 = new byte[(int)var5 - 13];
               var2.read(var10);
               byte[] var11 = new byte[(int)var7];
               __m_a_75efcedb83c6(var10, var11);
               var9 = new Recovered_ef669f1a81a0(new ByteArrayInputStream(var11));
            }

            ((Recovered_ef669f1a81a0)var9).__m_a_da8c82d5d403();

            while((long)((Recovered_ef669f1a81a0)var9).__m_a_8abf5c68719e() < var7) {
               this.__m_a_4ab269978fa2(this.__m_a_7cd33a933196((Recovered_ef669f1a81a0)var9));
            }

            if ((long)((Recovered_ef669f1a81a0)var9).__m_a_8abf5c68719e() != var7) {
               Emulator.getEmulator().getLogStream().println("M3GLoader: Section length mismatch!!!");
               return false;
            } else {
               long var15 = var2.__m_a_f9912cc5c608();
               long var12 = __m_a_1744464cbcb1(var2);
               if (var15 != var12) {
                  throw new IOException("Checksum is wrong (" + this.__f_a_388008bbb2ba + ").");
               } else {
                  return true;
               }
            }
         }
      }
   }

   private Object3D __m_a_7cd33a933196(Recovered_ef669f1a81a0 var1) throws IOException {
      int var2 = __m_a_03647206cc2a(var1);
      long var3 = __m_a_1744464cbcb1(var1);
      long var5 = (long)var1.__m_a_8abf5c68719e() + var3;
      Object var7 = null;
      switch(var2) {
         case 0:
            if (this.__f_a_a83dd0ccbffe != 0) {
               throw new IOException("Header in wrong section (" + this.__f_a_388008bbb2ba + ").");
            }

            this.__m_a_dbfd59a4e611(var1);
            break;
         case 1:
            var7 = this.__m_a_a1a277093947(var1);
            break;
         case 2:
            var7 = this.__m_a_c407117211f3(var1);
            break;
         case 3:
            var7 = this.__m_a_dd2159333664(var1);
            break;
         case 4:
            var7 = this.__m_a_ded2d6566110(var1);
            break;
         case 5:
            var7 = this.__m_a_dbd43ec181b9(var1);
            break;
         case 6:
            var7 = this.__m_a_8c8496ce2cb3(var1);
            break;
         case 7:
            var7 = this.__m_a_3bb08f533723(var1);
            break;
         case 8:
            var7 = this.__m_a_9c3f18883b92(var1);
            break;
         case 9:
            var7 = this.__m_a_957a08ba1e9d(var1);
            break;
         case 10:
            var7 = this.__m_a_1a28080d3d5e(var1);
            break;
         case 11:
            var7 = this.__m_a_04c9c1f27a49(var1);
            break;
         case 12:
            var7 = this.__m_a_a011de50dfd4(var1);
            break;
         case 13:
            var7 = this.__m_a_f5ad53bd213e(var1);
            break;
         case 14:
            var7 = this.__m_a_0583671ef237(var1);
            break;
         case 15:
            var7 = this.__m_a_0d5196ccedca(var1);
            break;
         case 16:
            var7 = this.__m_a_8e7929f7038f(var1);
            break;
         case 17:
            var7 = this.__m_a_b1671bcb02ca(var1);
            break;
         case 18:
            var7 = this.__m_a_fec8bff78421(var1);
            break;
         case 19:
            var7 = this.__m_a_181b0d5aaace(var1);
            break;
         case 20:
            var7 = this.__m_a_1e75a92e1d21(var1);
            break;
         case 21:
            var7 = this.__m_a_2ee750929be4(var1);
            break;
         case 22:
            var7 = this.__m_a_6b52250f79ef(var1);
            break;
         case 255:
            if (this.__f_a_a83dd0ccbffe != 1) {
               throw new IOException("External reference in wrong section (" + this.__f_a_388008bbb2ba + ").");
            }

            if (!this.__f_b_bbeebd879e1d) {
               throw new IOException("External links in self contained file (" + this.__f_a_388008bbb2ba + ").");
            }

            String var8 = __m_a_8e1e5bbcac22(var1);
            this.__f_a_bbeebd879e1d = true;
            var7 = new Recovered_c0a79589d60d(this.__f_c_9710203407b8, this.__f_a_388008bbb2ba).__m_b_065d041a294c(var8)[0];
            break;
         default:
            throw new IOException("Unrecognized object type " + var2 + " (" + this.__f_a_388008bbb2ba + ").");
      }

      if (var5 != (long)var1.__m_a_8abf5c68719e()) {
         throw new IOException("Object length mismatch (" + this.__f_a_388008bbb2ba + ").");
      } else {
         this.__m_b_4ab269978fa2((Object3D)var7);
         return (Object3D)var7;
      }
   }

   private void __m_a_4ab269978fa2(Object3D var1) {
      if (var1 != null) {
         this.__f_a_9710203407b8.addElement(var1);
         this.__f_b_9710203407b8.addElement(__f_a_6c785b53317a);
      }
   }

   private Object3D __m_a_973fe530c3d3(int var1) {
      if (var1 == 0) {
         return null;
      } else if (var1 >= 2 && var1 - 2 < this.__f_a_9710203407b8.size()) {
         this.__f_b_9710203407b8.setElementAt(__f_b_6c785b53317a, var1 - 2);
         return (Object3D)this.__f_a_9710203407b8.elementAt(var1 - 2);
      } else {
         throw new IllegalArgumentException("Invalid reference index (" + this.__f_a_388008bbb2ba + ").");
      }
   }

   private Object3D[] __m_a_2921584a4cfd() {
      Vector var1 = new Vector();

      for(int var2 = 0; var2 < this.__f_a_9710203407b8.size(); ++var2) {
         if (this.__f_b_9710203407b8.elementAt(var2) == __f_a_6c785b53317a) {
            var1.addElement(this.__f_a_9710203407b8.elementAt(var2));
         }
      }

      Object3D[] var4 = new Object3D[var1.size()];

      for(int var3 = 0; var3 < var1.size(); ++var3) {
         var4[var3] = (Object3D)var1.elementAt(var3);
      }

      return var4;
   }

   private void __m_a_dbfd59a4e611(InputStream var1) throws IOException {
      byte[] var2 = new byte[2];
      var1.read(var2);
      this.__f_b_bbeebd879e1d = __m_b_1d3411cf768f(var1);
      __m_a_1744464cbcb1(var1);
      __m_a_1744464cbcb1(var1);
      if (var2[0] == 1 && var2[1] == 0) {
         __m_a_8e1e5bbcac22(var1);
      } else {
         throw new IOException("Invalid file version (" + this.__f_a_388008bbb2ba + ").");
      }
   }

   private void __m_a_7d3e0ed99d56(Object3D var1, InputStream var2) throws IOException {
      var1.setUserID((int)__m_a_1744464cbcb1(var2));
      long var3 = __m_a_1744464cbcb1(var2);
      this.__f_d_9710203407b8 = new Vector();

      while(var3-- > 0L) {
         AnimationTrack var5;
         if ((var5 = (AnimationTrack)this.__m_a_2b3b3a4339c6(var2)) == null) {
            throw new NullPointerException();
         }

         this.__f_d_9710203407b8.addElement(var5);
      }

      Hashtable var10 = new Hashtable();
      long var6 = __m_a_1744464cbcb1(var2);

      while(var6-- > 0L) {
         int var8 = (int)__m_a_1744464cbcb1(var2);
         byte[] var9 = new byte[(int)__m_a_1744464cbcb1(var2)];
         var2.read(var9);
         var10.put(new Integer(var8), var9);
      }

      var1.setUserObject(var10);
   }

   private void __m_a_83e8682fb905(Transformable var1, InputStream var2) throws IOException {
      this.__m_a_7d3e0ed99d56(var1, var2);
      if (__m_b_1d3411cf768f(var2)) {
         var1.setTranslation(__m_a_dd4354cfff50(var2), __m_a_dd4354cfff50(var2), __m_a_dd4354cfff50(var2));
         var1.setScale(__m_a_dd4354cfff50(var2), __m_a_dd4354cfff50(var2), __m_a_dd4354cfff50(var2));
         var1.setOrientation(__m_a_dd4354cfff50(var2), __m_a_dd4354cfff50(var2), __m_a_dd4354cfff50(var2), __m_a_dd4354cfff50(var2));
      }

      if (__m_b_1d3411cf768f(var2)) {
         var1.setTransform(__m_a_1d1b53500a98(var2));
      }
   }

   private void __m_a_04c5a96ccb2d(Node var1, InputStream var2) throws IOException {
      this.__m_a_83e8682fb905(var1, var2);
      var1.setRenderingEnable(__m_b_1d3411cf768f(var2));
      var1.setPickingEnable(__m_b_1d3411cf768f(var2));
      var1.setAlphaFactor((float)__m_a_03647206cc2a(var2) / 255.0F);
      var1.setScope((int)__m_a_1744464cbcb1(var2));
      if (__m_b_1d3411cf768f(var2)) {
         int var3 = __m_a_03647206cc2a(var2);
         int var4 = __m_a_03647206cc2a(var2);
         int var5 = (int)__m_a_1744464cbcb1(var2);
         int var6 = (int)__m_a_1744464cbcb1(var2);
         var1.setAlignment((Node)this.__m_a_973fe530c3d3(var5), var3, (Node)this.__m_a_973fe530c3d3(var6), var4);
      }
   }

   private void __m_a_8f921bc5cb03(Group var1, InputStream var2) throws IOException {
      this.__m_a_04c5a96ccb2d(var1, var2);
      int var3 = (int)__m_a_1744464cbcb1(var2);

      while(var3-- > 0) {
         var1.addChild((Node)this.__m_a_2b3b3a4339c6(var2));
      }
   }

   private void __m_b_4ab269978fa2(Object3D var1) {
      if (this.__f_d_9710203407b8 != null && var1 != null) {
         for(int var2 = 0; var2 < this.__f_d_9710203407b8.size(); ++var2) {
            var1.addAnimationTrack((AnimationTrack)this.__f_d_9710203407b8.elementAt(var2));
         }

         this.__f_d_9710203407b8 = null;
      }
   }

   private AnimationController __m_a_a1a277093947(InputStream var1) throws IOException {
      AnimationController var2 = new AnimationController();
      this.__m_a_7d3e0ed99d56(var2, var1);
      float var3 = __m_a_dd4354cfff50(var1);
      float var4 = __m_a_dd4354cfff50(var1);
      var2.setActiveInterval(__m_c_03647206cc2a(var1), __m_c_03647206cc2a(var1));
      float var5 = __m_a_dd4354cfff50(var1);
      int var6 = __m_c_03647206cc2a(var1);
      var2.setPosition(var5, var6);
      var2.setSpeed(var3, var6);
      var2.setWeight(var4);
      return var2;
   }

   private AnimationTrack __m_a_c407117211f3(InputStream var1) throws IOException {
      AnimationController var2 = new AnimationController();
      this.__m_a_7d3e0ed99d56(var2, var1);
      KeyframeSequence var3 = (KeyframeSequence)this.__m_a_2b3b3a4339c6(var1);
      AnimationController var4 = (AnimationController)this.__m_a_2b3b3a4339c6(var1);
      int var5 = (int)__m_a_1744464cbcb1(var1);
      AnimationTrack var6 = new AnimationTrack(var3, var5);
      __m_a_1bc341ce5b66(var2, var6);
      var6.setController(var4);
      return var6;
   }

   private Appearance __m_a_dd2159333664(InputStream var1) throws IOException {
      Appearance var2 = new Appearance();
      this.__m_a_7d3e0ed99d56(var2, var1);
      var2.setLayer(__m_a_03647206cc2a(var1));
      var2.setCompositingMode((CompositingMode)this.__m_a_2b3b3a4339c6(var1));
      var2.setFog((Fog)this.__m_a_2b3b3a4339c6(var1));
      var2.setPolygonMode((PolygonMode)this.__m_a_2b3b3a4339c6(var1));
      var2.setMaterial((Material)this.__m_a_2b3b3a4339c6(var1));
      int var3 = (int)__m_a_1744464cbcb1(var1);

      for(int var4 = 0; var4 < var3; ++var4) {
         Texture2D var5;
         if ((var5 = (Texture2D)this.__m_a_2b3b3a4339c6(var1)) == null) {
            throw new IOException("Null texture reference");
         }

         var2.setTexture(var4, var5);
      }

      return var2;
   }

   private Background __m_a_ded2d6566110(InputStream var1) throws IOException {
      Background var2 = new Background();
      this.__m_a_7d3e0ed99d56(var2, var1);
      var2.setColor(__m_d_03647206cc2a(var1));
      Image2D var3 = (Image2D)this.__m_a_2b3b3a4339c6(var1);
      var2.setImage(var3);
      var2.setImageMode(__m_a_03647206cc2a(var1), __m_a_03647206cc2a(var1));
      var2.setCrop(__m_c_03647206cc2a(var1), __m_c_03647206cc2a(var1), __m_c_03647206cc2a(var1), __m_c_03647206cc2a(var1));
      var2.setDepthClearEnable(__m_b_1d3411cf768f(var1));
      var2.setColorClearEnable(__m_b_1d3411cf768f(var1));
      return var2;
   }

   private Camera __m_a_dbd43ec181b9(InputStream var1) throws IOException {
      Camera var2 = new Camera();
      this.__m_a_04c5a96ccb2d(var2, var1);
      int var3;
      if ((var3 = __m_a_03647206cc2a(var1)) == 48) {
         var2.setGeneric(__m_a_1d1b53500a98(var1));
      } else if (var3 == 50) {
         var2.setPerspective(__m_a_dd4354cfff50(var1), __m_a_dd4354cfff50(var1), __m_a_dd4354cfff50(var1), __m_a_dd4354cfff50(var1));
      } else {
         if (var3 != 49) {
            throw new IOException("Projection type not recognized: " + var3 + "(" + this.__f_a_388008bbb2ba + ").");
         }

         var2.setParallel(__m_a_dd4354cfff50(var1), __m_a_dd4354cfff50(var1), __m_a_dd4354cfff50(var1), __m_a_dd4354cfff50(var1));
      }

      return var2;
   }

   private CompositingMode __m_a_8c8496ce2cb3(InputStream var1) throws IOException {
      CompositingMode var2 = new CompositingMode();
      this.__m_a_7d3e0ed99d56(var2, var1);
      var2.setDepthTestEnable(__m_b_1d3411cf768f(var1));
      var2.setDepthWriteEnable(__m_b_1d3411cf768f(var1));
      var2.setColorWriteEnable(__m_b_1d3411cf768f(var1));
      var2.setAlphaWriteEnable(__m_b_1d3411cf768f(var1));
      var2.setBlending(__m_a_03647206cc2a(var1));
      var2.setAlphaThreshold((float)__m_a_03647206cc2a(var1) / 255.0F);
      var2.setDepthOffset(__m_a_dd4354cfff50(var1), __m_a_dd4354cfff50(var1));
      return var2;
   }

   private Fog __m_a_3bb08f533723(InputStream var1) throws IOException {
      Fog var2 = new Fog();
      this.__m_a_7d3e0ed99d56(var2, var1);
      var2.setColor(__m_e_03647206cc2a(var1));
      var2.setMode(__m_a_03647206cc2a(var1));
      if (var2.getMode() == 80) {
         var2.setDensity(__m_a_dd4354cfff50(var1));
      } else if (var2.getMode() == 81) {
         var2.setLinear(__m_a_dd4354cfff50(var1), __m_a_dd4354cfff50(var1));
      }

      return var2;
   }

   private Group __m_a_957a08ba1e9d(InputStream var1) throws IOException {
      Group var2 = new Group();
      this.__m_a_8f921bc5cb03(var2, var1);
      return var2;
   }

   private Image2D __m_a_1a28080d3d5e(InputStream var1) throws IOException {
      AnimationController var2 = new AnimationController();
      this.__m_a_7d3e0ed99d56(var2, var1);
      int var3 = __m_a_03647206cc2a(var1);
      boolean var4 = __m_b_1d3411cf768f(var1);
      int var5 = (int)__m_a_1744464cbcb1(var1);
      int var6 = (int)__m_a_1744464cbcb1(var1);
      Image2D var7 = null;
      Image2D var10000;
      if (var4) {
         var10000 = new Image2D(var3, var5, var6);
      } else {
         byte[] var8;
         if ((var8 = new byte[(int)__m_a_1744464cbcb1(var1)]).length > 0) {
            var1.read(var8);
         }

         byte[] var9 = new byte[(int)__m_a_1744464cbcb1(var1)];
         var1.read(var9);
         var10000 = var8.length != 0 ? new Image2D(var3, var5, var6, var9, var8) : new Image2D(var3, var5, var6, var9);
      }

      var7 = var10000;
      __m_a_1bc341ce5b66(var2, var7);
      return var7;
   }

   private KeyframeSequence __m_a_181b0d5aaace(InputStream var1) throws IOException {
      AnimationController var2 = new AnimationController();
      this.__m_a_7d3e0ed99d56(var2, var1);
      int var3 = __m_a_03647206cc2a(var1);
      int var4 = __m_a_03647206cc2a(var1);
      int var5 = __m_a_03647206cc2a(var1);
      int var6 = (int)__m_a_1744464cbcb1(var1);
      int var7 = (int)__m_a_1744464cbcb1(var1);
      int var8 = (int)__m_a_1744464cbcb1(var1);
      int var9 = (int)__m_a_1744464cbcb1(var1);
      int var10 = (int)__m_a_1744464cbcb1(var1);
      KeyframeSequence var11 = new KeyframeSequence(var10, var9, var3);
      __m_a_1bc341ce5b66(var2, var11);
      var11.setRepeatMode(var4);
      var11.setDuration(var6);
      var11.setValidRange(var7, var8);
      float[] var12 = new float[var9];
      if (var5 == 0) {
         for(int var13 = 0; var13 < var10; ++var13) {
            int var14 = __m_c_03647206cc2a(var1);

            for(int var15 = 0; var15 < var9; ++var15) {
               var12[var15] = __m_a_dd4354cfff50(var1);
            }

            var11.setKeyframe(var13, var14, var12);
         }
      } else {
         if (var5 != 1 && var5 != 2) {
            throw new IOException("Encoding not recognized: " + var5 + "(" + this.__f_a_388008bbb2ba + ").");
         }

         float[] var19 = new float[var9];
         float[] var20 = new float[var9];

         for(int var21 = 0; var21 < var9; ++var21) {
            var19[var21] = __m_a_dd4354cfff50(var1);
         }

         for(int var22 = 0; var22 < var9; ++var22) {
            var20[var22] = __m_a_dd4354cfff50(var1);
         }

         for(int var23 = 0; var23 < var10; ++var23) {
            int var16 = __m_c_03647206cc2a(var1);
            if (var5 == 1) {
               for(int var24 = 0; var24 < var9; ++var24) {
                  int var25 = __m_a_03647206cc2a(var1);
                  var12[var24] = var19[var24] + var20[var24] * (float)var25 / 255.0F;
               }
            } else {
               for(int var17 = 0; var17 < var9; ++var17) {
                  int var18 = __m_b_03647206cc2a(var1);
                  var12[var17] = var19[var17] + var20[var17] * (float)var18 / 65535.0F;
               }
            }

            var11.setKeyframe(var23, var16, var12);
         }
      }

      return var11;
   }

   private Light __m_a_a011de50dfd4(InputStream var1) throws IOException {
      Light var2 = new Light();
      this.__m_a_04c5a96ccb2d(var2, var1);
      var2.setAttenuation(__m_a_dd4354cfff50(var1), __m_a_dd4354cfff50(var1), __m_a_dd4354cfff50(var1));
      var2.setColor(__m_e_03647206cc2a(var1));
      var2.setMode(__m_a_03647206cc2a(var1));
      var2.setIntensity(__m_a_dd4354cfff50(var1));
      var2.setSpotAngle(__m_a_dd4354cfff50(var1));
      var2.setSpotExponent(__m_a_dd4354cfff50(var1));
      return var2;
   }

   private Material __m_a_f5ad53bd213e(InputStream var1) throws IOException {
      Material var2 = new Material();
      this.__m_a_7d3e0ed99d56(var2, var1);
      var2.setColor(1024, __m_e_03647206cc2a(var1));
      var2.setColor(2048, __m_d_03647206cc2a(var1));
      var2.setColor(4096, __m_e_03647206cc2a(var1));
      var2.setColor(8192, __m_e_03647206cc2a(var1));
      var2.setShininess(__m_a_dd4354cfff50(var1));
      var2.setVertexColorTrackingEnable(__m_b_1d3411cf768f(var1));
      return var2;
   }

   private Mesh __m_a_0583671ef237(InputStream var1) throws IOException {
      Group var2 = new Group();
      this.__m_a_04c5a96ccb2d(var2, var1);
      VertexBuffer var3 = (VertexBuffer)this.__m_a_2b3b3a4339c6(var1);
      int var4;
      IndexBuffer[] var5 = new IndexBuffer[var4 = (int)__m_a_1744464cbcb1(var1)];
      Appearance[] var6 = new Appearance[var4];

      for(int var7 = 0; var7 < var4; ++var7) {
         var5[var7] = (IndexBuffer)this.__m_a_2b3b3a4339c6(var1);
         var6[var7] = (Appearance)this.__m_a_2b3b3a4339c6(var1);
      }

      Mesh var8 = new Mesh(var3, var5, var6);
      __m_a_21e739b904ef(var2, var8);
      return var8;
   }

   private MorphingMesh __m_a_0d5196ccedca(InputStream var1) throws IOException {
      Mesh var2 = this.__m_a_0583671ef237(var1);
      int var3;
      VertexBuffer[] var4 = new VertexBuffer[var3 = (int)__m_a_1744464cbcb1(var1)];
      float[] var5 = new float[var3];

      for(int var6 = 0; var6 < var3; ++var6) {
         var4[var6] = (VertexBuffer)this.__m_a_2b3b3a4339c6(var1);
         var5[var6] = __m_a_dd4354cfff50(var1);
      }

      int var10;
      IndexBuffer[] var7 = new IndexBuffer[var10 = var2.getSubmeshCount()];
      Appearance[] var8 = new Appearance[var10];

      for(int var9 = 0; var9 < var10; ++var9) {
         var7[var9] = var2.getIndexBuffer(var9);
         var8[var9] = var2.getAppearance(var9);
      }

      MorphingMesh var11 = new MorphingMesh(var2.getVertexBuffer(), var4, var7, var8);
      __m_a_dc6e5d9b3652(var2, var11);
      var11.setWeights(var5);
      return var11;
   }

   private PolygonMode __m_a_9c3f18883b92(InputStream var1) throws IOException {
      PolygonMode var2 = new PolygonMode();
      this.__m_a_7d3e0ed99d56(var2, var1);
      var2.setCulling(__m_a_03647206cc2a(var1));
      var2.setShading(__m_a_03647206cc2a(var1));
      var2.setWinding(__m_a_03647206cc2a(var1));
      var2.setTwoSidedLightingEnable(__m_b_1d3411cf768f(var1));
      var2.setLocalCameraLightingEnable(__m_b_1d3411cf768f(var1));
      var2.setPerspectiveCorrectionEnable(__m_b_1d3411cf768f(var1));
      return var2;
   }

   private SkinnedMesh __m_a_8e7929f7038f(InputStream var1) throws IOException {
      Mesh var2 = this.__m_a_0583671ef237(var1);
      Group var3 = (Group)this.__m_a_2b3b3a4339c6(var1);
      int var4;
      IndexBuffer[] var5 = new IndexBuffer[var4 = var2.getSubmeshCount()];
      Appearance[] var6 = new Appearance[var4];

      for(int var7 = 0; var7 < var4; ++var7) {
         var5[var7] = var2.getIndexBuffer(var7);
         var6[var7] = var2.getAppearance(var7);
      }

      SkinnedMesh var13 = new SkinnedMesh(var2.getVertexBuffer(), var5, var6, var3);
      __m_a_dc6e5d9b3652(var2, var13);
      int var8 = (int)__m_a_1744464cbcb1(var1);

      while(var8-- > 0) {
         Node var9 = (Node)this.__m_a_2b3b3a4339c6(var1);
         int var10 = (int)__m_a_1744464cbcb1(var1);
         int var11 = (int)__m_a_1744464cbcb1(var1);
         int var12 = __m_c_03647206cc2a(var1);
         var13.addTransform(var9, var12, var10, var11);
      }

      return var13;
   }

   private Sprite3D __m_a_fec8bff78421(InputStream var1) throws IOException {
      Group var2 = new Group();
      this.__m_a_04c5a96ccb2d(var2, var1);
      Image2D var3 = (Image2D)this.__m_a_2b3b3a4339c6(var1);
      Appearance var4 = (Appearance)this.__m_a_2b3b3a4339c6(var1);
      boolean var5 = __m_b_1d3411cf768f(var1);
      Sprite3D var6 = new Sprite3D(var5, var3, var4);
      __m_a_21e739b904ef(var2, var6);
      var6.setCrop(__m_c_03647206cc2a(var1), __m_c_03647206cc2a(var1), __m_c_03647206cc2a(var1), __m_c_03647206cc2a(var1));
      return var6;
   }

   private Texture2D __m_a_b1671bcb02ca(InputStream var1) throws IOException {
      Group var2 = new Group();
      this.__m_a_83e8682fb905(var2, var1);
      Texture2D var3 = new Texture2D((Image2D)this.__m_a_2b3b3a4339c6(var1));
      __m_a_0832eb0f6285(var2, var3);
      var3.setBlendColor(__m_e_03647206cc2a(var1));
      var3.setBlending(__m_a_03647206cc2a(var1));
      var3.setWrapping(__m_a_03647206cc2a(var1), __m_a_03647206cc2a(var1));
      var3.setFiltering(__m_a_03647206cc2a(var1), __m_a_03647206cc2a(var1));
      return var3;
   }

   private TriangleStripArray __m_a_04c9c1f27a49(InputStream var1) throws IOException {
      AnimationController var2 = new AnimationController();
      this.__m_a_7d3e0ed99d56(var2, var1);
      int var3 = __m_a_03647206cc2a(var1);
      int var4 = 0;
      int[] var5 = null;
      switch(var3) {
         case 0:
            var4 = (int)__m_a_1744464cbcb1(var1);
            break;
         case 1:
            var4 = __m_a_03647206cc2a(var1);
            break;
         case 2:
            var4 = __m_b_03647206cc2a(var1);
            break;
         case 128:
            var5 = new int[(int)__m_a_1744464cbcb1(var1)];

            for(int var9 = 0; var9 < var5.length; ++var9) {
               var5[var9] = (int)__m_a_1744464cbcb1(var1);
            }
            break;
         case 129:
            var5 = new int[(int)__m_a_1744464cbcb1(var1)];

            for(int var8 = 0; var8 < var5.length; ++var8) {
               var5[var8] = __m_a_03647206cc2a(var1);
            }
            break;
         case 130:
            var5 = new int[(int)__m_a_1744464cbcb1(var1)];

            for(int var6 = 0; var6 < var5.length; ++var6) {
               var5[var6] = __m_b_03647206cc2a(var1);
            }
            break;
         default:
            throw new IllegalArgumentException("Invalid TriangleStripArray encoding (" + this.__f_a_388008bbb2ba + ").");
      }

      int[] var10 = new int[(int)__m_a_1744464cbcb1(var1)];

      for(int var7 = 0; var7 < var10.length; ++var7) {
         var10[var7] = (int)__m_a_1744464cbcb1(var1);
      }

      TriangleStripArray var11 = null;
      var11 = var3 != 0 && var3 != 1 && var3 != 2 ? new TriangleStripArray(var5, var10) : new TriangleStripArray(var4, var10);
      __m_a_1bc341ce5b66(var2, var11);
      return var11;
   }

   private VertexArray __m_a_1e75a92e1d21(InputStream var1) throws IOException {
      AnimationController var2 = new AnimationController();
      this.__m_a_7d3e0ed99d56(var2, var1);
      int var3 = __m_a_03647206cc2a(var1);
      int var4 = __m_a_03647206cc2a(var1);
      int var5 = __m_a_03647206cc2a(var1);
      int var6 = __m_b_03647206cc2a(var1);
      if (var5 != 0 && var5 != 1) {
         throw new IllegalArgumentException("Invalid VertexArray encoding (" + this.__f_a_388008bbb2ba + ").");
      } else {
         VertexArray var7 = new VertexArray(var6, var4, var3);
         int[] var8 = new int[var4];
         if (var3 == 1) {
            byte[] var9 = new byte[var4];
            if (var5 == 0) {
               for(int var10 = 0; var10 < var6; ++var10) {
                  for(int var11 = 0; var11 < var4; ++var11) {
                     var9[var11] = (byte)__m_a_03647206cc2a(var1);
                  }

                  var7.set(var10, 1, var9);
               }
            } else {
               for(int var13 = 0; var13 < var6; ++var13) {
                  for(int var16 = 0; var16 < var4; ++var16) {
                     var8[var16] += (byte)__m_a_03647206cc2a(var1);
                     var9[var16] = (byte)var8[var16];
                  }

                  var7.set(var13, 1, var9);
               }
            }
         } else {
            short[] var12 = new short[var4];
            if (var5 == 0) {
               for(int var14 = 0; var14 < var6; ++var14) {
                  for(int var17 = 0; var17 < var4; ++var17) {
                     var12[var17] = (short)__m_b_03647206cc2a(var1);
                  }

                  var7.set(var14, 1, var12);
               }
            } else {
               for(int var15 = 0; var15 < var6; ++var15) {
                  for(int var18 = 0; var18 < var4; ++var18) {
                     var8[var18] += (short)__m_b_03647206cc2a(var1);
                     var12[var18] = (short)var8[var18];
                  }

                  var7.set(var15, 1, var12);
               }
            }
         }

         __m_a_1bc341ce5b66(var2, var7);
         return var7;
      }
   }

   private VertexBuffer __m_a_2ee750929be4(InputStream var1) throws IOException {
      VertexBuffer var2 = new VertexBuffer();
      this.__m_a_7d3e0ed99d56(var2, var1);
      var2.setDefaultColor(__m_d_03647206cc2a(var1));
      VertexArray var3 = (VertexArray)this.__m_a_2b3b3a4339c6(var1);
      float[] var4 = new float[3];

      for(int var5 = 0; var5 < 3; ++var5) {
         var4[var5] = __m_a_dd4354cfff50(var1);
      }

      float var12 = __m_a_dd4354cfff50(var1);
      if (var3 != null) {
         var2.setPositions(var3, var12, var4);
      }

      VertexArray var6;
      if ((var6 = (VertexArray)this.__m_a_2b3b3a4339c6(var1)) != null) {
         var2.setNormals(var6);
      }

      VertexArray var7;
      if ((var7 = (VertexArray)this.__m_a_2b3b3a4339c6(var1)) != null) {
         var2.setColors(var7);
      }

      int var8 = (int)__m_a_1744464cbcb1(var1);

      for(int var9 = 0; var9 < var8; ++var9) {
         VertexArray var10;
         if ((var10 = (VertexArray)this.__m_a_2b3b3a4339c6(var1)) == null) {
            throw new IOException("Null texture vertex array");
         }

         for(int var11 = 0; var11 < 3; ++var11) {
            var4[var11] = __m_a_dd4354cfff50(var1);
         }

         float var13 = __m_a_dd4354cfff50(var1);
         var2.setTexCoords(var9, var10, var13, var4);
      }

      return var2;
   }

   private World __m_a_6b52250f79ef(InputStream var1) throws IOException {
      World var2 = new World();
      this.__m_a_8f921bc5cb03(var2, var1);
      Camera var3;
      if ((var3 = (Camera)this.__m_a_2b3b3a4339c6(var1)) != null) {
         var2.setActiveCamera(var3);
      }

      var2.setBackground((Background)this.__m_a_2b3b3a4339c6(var1));
      return var2;
   }

   private Object3D __m_a_2b3b3a4339c6(InputStream var1) throws IOException {
      return this.__m_a_973fe530c3d3((int)__m_a_1744464cbcb1(var1));
   }

   private static final Transform __m_a_1d1b53500a98(InputStream var0) throws IOException {
      Transform var1 = new Transform();
      float[] var2 = new float[16];

      for(int var3 = 0; var3 < 16; ++var3) {
         var2[var3] = __m_a_dd4354cfff50(var0);
      }

      var1.set(var2);
      return var1;
   }

   private static final int __m_a_03647206cc2a(InputStream var0) throws IOException {
      return var0.read();
   }

   private static boolean __m_b_1d3411cf768f(InputStream var0) throws IOException {
      int var1;
      if ((var1 = var0.read()) == 0) {
         return false;
      } else if (var1 != 1) {
         throw new IOException("Malformed boolean.");
      } else {
         return true;
      }
   }

   private static int __m_b_03647206cc2a(InputStream var0) throws IOException {
      return var0.read() + (var0.read() << 8);
   }

   private static final int __m_c_03647206cc2a(InputStream var0) throws IOException {
      return var0.read() + (var0.read() << 8) + (var0.read() << 16) + (var0.read() << 24);
   }

   private static final long __m_a_1744464cbcb1(InputStream var0) throws IOException {
      return (long)var0.read() + ((long)var0.read() << 8) + ((long)var0.read() << 16) + ((long)var0.read() << 24);
   }

   private static final float __m_a_dd4354cfff50(InputStream var0) throws IOException {
      int var1;
      if (((var1 = __m_c_03647206cc2a(var0)) & 2139095040) != 2139095040 && var1 != -2147483648 && ((var1 & 8388607) == 0 || (var1 & 2139095040) != 0)) {
         return Float.intBitsToFloat(var1);
      } else {
         throw new IOException("Malformed float.");
      }
   }

   private static int __m_d_03647206cc2a(InputStream var0) throws IOException {
      return (var0.read() << 16) + (var0.read() << 8) + var0.read() + (var0.read() << 24);
   }

   private static int __m_e_03647206cc2a(InputStream var0) throws IOException {
      return (var0.read() << 16) + (var0.read() << 8) + var0.read();
   }

   private static String __m_a_8e1e5bbcac22(InputStream var0) throws IOException {
      StringBuffer var1 = new StringBuffer();

      int var2;
      for(InputStream var10000 = var0; (var2 = var10000.read()) != 0; var10000 = var0) {
         if ((var2 & 128) == 0) {
            var1.append((char)(var2 & 0xFF));
         } else if ((var2 & 224) == 192) {
            int var3;
            if (((var3 = var0.read()) & 192) != 128) {
               throw new IOException("Invalid UTF-8 string.");
            }

            var1.append((char)((var2 & 31) << 6 | var3 & 63));
         } else {
            if ((var2 & 240) != 224) {
               throw new IOException("Invalid UTF-8 string.");
            }

            int var5 = var0.read();
            int var4 = var0.read();
            if ((var5 & 192) != 128 || (var4 & 192) != 128) {
               throw new IOException("Invalid UTF-8 string.");
            }

            var1.append((char)((var2 & 15) << 12 | (var5 & 63) << 6 | var4 & 63));
         }
      }

      return var1.toString();
   }

   private static int __m_a_4e6e478e49d2(byte[] var0, int var1) {
      byte[] var2 = __f_b_1be31765b9ea;
      int var3 = 0;

      int var4;
      for(var4 = 0; var3 < var2.length; ++var3) {
         if (var0[var3 + var1] != var2[var3]) {
            ++var4;
         }
      }

      if (var4 == 0) {
         return 2;
      } else {
         var2 = __f_a_1be31765b9ea;
         var3 = 0;

         for(var4 = 0; var3 < var2.length; ++var3) {
            if (var0[var3 + var1] != var2[var3]) {
               ++var4;
            }
         }

         if (var4 == 0) {
            return 1;
         } else {
            Emulator.getEmulator().getLogStream().println("M3GLoader:Invalid file type, use png instead");
            return 2;
         }
      }
   }

   private static int __m_f_03647206cc2a(InputStream var0) throws IOException {
      byte[] var1 = new byte[12];
      var0.read(var1);
      return __m_a_4e6e478e49d2(var1, 0);
   }

   private boolean __m_a_eef0755b5b4f(String var1) {
      for(int var2 = 0; var2 < this.__f_c_9710203407b8.size(); ++var2) {
         if (((String)this.__f_c_9710203407b8.elementAt(var2)).equals(var1)) {
            return true;
         }
      }

      return false;
   }

   private static InputStream __m_a_9131ad99525f(String var0) throws IOException {
      InputConnection var1;
      HttpConnection var2;
      String var3;
      if ((var1 = (InputConnection)Connector.open(var0)) instanceof HttpConnection
         && (var3 = (var2 = (HttpConnection)var1).getHeaderField("Content-Type")) != null
         && !var3.equals("application/m3g")
         && !var3.equals("image/png")) {
         throw new IOException("Wrong MIME type: " + var3);
      } else {
         return var1.openInputStream();
      }
   }

   private InputStream __m_b_9131ad99525f(String var1) throws IOException {
      if (var1.indexOf(58) != -1) {
         return __m_a_9131ad99525f(var1);
      } else if (var1.charAt(0) == '/') {
         return Recovered_0b90e73295e6.__m_a_9131ad99525f(var1);
      } else if (this.__f_b_388008bbb2ba == null) {
         throw new IOException("Relative URI.");
      } else {
         String var2;
         return (var2 = this.__f_b_388008bbb2ba.substring(0, this.__f_b_388008bbb2ba.lastIndexOf(47) + 1) + var1).charAt(0) == '/'
            ? Recovered_0b90e73295e6.__m_a_9131ad99525f(var2)
            : __m_a_9131ad99525f(var2);
      }
   }

   private static void __m_a_1bc341ce5b66(Object3D var0, Object3D var1) {
      var1.setUserObject(var0.getUserObject());
      var1.setUserID(var0.getUserID());
   }

   private static void __m_a_21e739b904ef(Node var0, Node var1) {
      __m_a_0832eb0f6285(var0, var1);
      var1.setAlphaFactor(var0.getAlphaFactor());
      var1.setScope(var0.getScope());
      var1.setPickingEnable(var0.isPickingEnabled());
      var1.setRenderingEnable(var0.isRenderingEnabled());
   }

   private static void __m_a_0832eb0f6285(Transformable var0, Transformable var1) {
      __m_a_1bc341ce5b66(var0, var1);
      float[] var2 = new float[4];
      Transform var3 = new Transform();
      var0.getTranslation(var2);
      var1.setTranslation(var2[0], var2[1], var2[2]);
      var0.getScale(var2);
      var1.setScale(var2[0], var2[1], var2[2]);
      var0.getOrientation(var2);
      var1.setOrientation(var2[0], var2[1], var2[2], var2[3]);
      var0.getTransform(var3);
      var1.setTransform(var3);
   }

   private static void __m_a_dc6e5d9b3652(Mesh var0, Mesh var1) {
      __m_a_21e739b904ef(var0, var1);
   }

   private static void __m_a_75efcedb83c6(byte[] var0, byte[] var1) {
      try {
         Inflater var2;
         (var2 = new Inflater(false)).setInput(var0);
         var2.inflate(var1);
         var2.end();
      } catch (Exception var3) {
         Emulator.AntiCrack(var3);
         Emulator.getEmulator().getLogStream().println("m3g upzip error");
      }
   }
}
