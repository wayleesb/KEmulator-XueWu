package javax.microedition.m3g;

public class AnimationTrack extends Object3D {
   public static final int ALPHA = 256;
   public static final int AMBIENT_COLOR = 257;
   public static final int COLOR = 258;
   public static final int CROP = 259;
   public static final int DENSITY = 260;
   public static final int DIFFUSE_COLOR = 261;
   public static final int EMISSIVE_COLOR = 262;
   public static final int FAR_DISTANCE = 263;
   public static final int FIELD_OF_VIEW = 264;
   public static final int INTENSITY = 265;
   public static final int MORPH_WEIGHTS = 266;
   public static final int NEAR_DISTANCE = 267;
   public static final int ORIENTATION = 268;
   public static final int PICKABILITY = 269;
   public static final int SCALE = 270;
   public static final int SHININESS = 271;
   public static final int SPECULAR_COLOR = 272;
   public static final int SPOT_ANGLE = 273;
   public static final int SPOT_EXPONENT = 274;
   public static final int TRANSLATION = 275;
   public static final int VISIBILITY = 276;
   private KeyframeSequence __f_a_8651d3f0c70f;
   private AnimationController __f_a_8be4be902e13;
   private int __f_b_a83dd0ccbffe;

   public AnimationTrack(KeyframeSequence var1, int var2) {
      if (var1 == null) {
         throw new NullPointerException();
      } else if (!__m_a_9a6ad9dfe596(var2)) {
         throw new IllegalArgumentException();
      } else if (!__m_a_a10325316fb2(var2, var1.getComponentCount())) {
         throw new IllegalArgumentException();
      } else {
         this.__f_a_8651d3f0c70f = var1;
         this.__f_b_a83dd0ccbffe = var2;
         this.__f_a_8be4be902e13 = null;
         this.addReference(this.__f_a_8651d3f0c70f);
      }
   }

   protected boolean checkCompatible(Object3D var1) {
      boolean var2 = false;
      Object3D var10000;
      switch(this.__f_b_a83dd0ccbffe) {
         case 256:
            return var1 instanceof Node || var1 instanceof Background || var1 instanceof Material || var1 instanceof VertexBuffer;
         case 257:
            return var1 instanceof Material;
         case 258:
            return var1 instanceof Light || var1 instanceof Background || var1 instanceof Fog || var1 instanceof Texture2D || var1 instanceof VertexBuffer;
         case 259:
            return var1 instanceof Sprite3D || var1 instanceof Background;
         case 260:
            return var1 instanceof Fog;
         case 261:
            return var1 instanceof Material;
         case 262:
            return var1 instanceof Material;
         case 263:
            return var1 instanceof Camera || var1 instanceof Fog;
         case 264:
            return var1 instanceof Camera;
         case 265:
            return var1 instanceof Light;
         case 266:
            return var1 instanceof MorphingMesh;
         case 267:
            return var1 instanceof Camera || var1 instanceof Fog;
         case 268:
            return var1 instanceof Transformable;
         case 269:
            var10000 = var1;
            break;
         case 270:
            return var1 instanceof Transformable;
         case 271:
            return var1 instanceof Material;
         case 272:
            return var1 instanceof Material;
         case 273:
            return var1 instanceof Light;
         case 274:
            return var1 instanceof Light;
         case 275:
            return var1 instanceof Transformable;
         case 276:
            var10000 = var1;
            break;
         default:
            return var2;
      }

      return var10000 instanceof Node;
   }

   private static boolean __m_a_a10325316fb2(int var0, int var1) {
      boolean var2 = false;
      boolean var10000;
      switch(var0) {
         case 256:
            var2 = var1 == 1;
            return var2;
         case 257:
            var2 = var1 == 3;
            return var2;
         case 258:
            var2 = var1 == 3;
            return var2;
         case 259:
            var2 = var1 == 2 || var1 == 4;
            return var2;
         case 260:
            var2 = var1 == 1;
            return var2;
         case 261:
            var2 = var1 == 3;
            return var2;
         case 262:
            var2 = var1 == 3;
            return var2;
         case 263:
            var2 = var1 == 1;
            return var2;
         case 264:
            var2 = var1 == 1;
            return var2;
         case 265:
            var2 = var1 == 1;
            return var2;
         case 266:
            var10000 = true;
            break;
         case 267:
            var2 = var1 == 1;
            return var2;
         case 268:
            var2 = var1 == 4;
            return var2;
         case 269:
            var2 = var1 == 1;
            return var2;
         case 270:
            var2 = var1 == 1 || var1 == 3;
            return var2;
         case 271:
            var2 = var1 == 1;
            return var2;
         case 272:
            var2 = var1 == 3;
            return var2;
         case 273:
            var2 = var1 == 1;
            return var2;
         case 274:
            var2 = var1 == 1;
            return var2;
         case 275:
            var2 = var1 == 3;
            return var2;
         case 276:
            var10000 = var1 == 1;
            break;
         default:
            return var2;
      }

      return var10000;
   }

   private static boolean __m_a_9a6ad9dfe596(int var0) {
      return var0 >= 256 && var0 <= 276;
   }

   public void setController(AnimationController var1) {
      this.removeReference(this.__f_a_8be4be902e13);
      this.__f_a_8be4be902e13 = var1;
      this.addReference(this.__f_a_8be4be902e13);
   }

   public AnimationController getController() {
      return this.__f_a_8be4be902e13;
   }

   public KeyframeSequence getKeyframeSequence() {
      return this.__f_a_8651d3f0c70f;
   }

   public int getTargetProperty() {
      return this.__f_b_a83dd0ccbffe;
   }

   protected void getContribution(int var1, float[] var2, float[] var3) {
      if (this.__f_a_8be4be902e13 != null && this.__f_a_8be4be902e13.isActive(var1)) {
         float[] var4 = new float[this.__f_a_8651d3f0c70f.getComponentCount()];
         float var5 = this.__f_a_8be4be902e13.getPosition(var1);
         int var6 = this.__f_a_8651d3f0c70f.getSampleFrame(var5, var4);
         var3[1] = (float)Math.min(var6, this.__f_a_8be4be902e13.timeToDeactivation(var1));
         float var7 = this.__f_a_8be4be902e13.getWeight();

         for(int var8 = 0; var8 < var4.length; ++var8) {
            var2[var8] += var4[var8] * var7;
         }

         var3[0] = var7;
      } else {
         var3[0] = 0.0F;
         var3[1] = (float)Math.max(1, this.__f_a_8be4be902e13 == null ? 2147483647 : this.__f_a_8be4be902e13.timeToActivation(var1));
      }
   }
}
