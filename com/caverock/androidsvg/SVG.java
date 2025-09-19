package com.caverock.androidsvg;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.xml.sax.SAXException;

public class SVG {
   private static final int DEFAULT_PICTURE_HEIGHT = 512;
   private static final int DEFAULT_PICTURE_WIDTH = 512;
   private static final List<SvgObject> EMPTY_CHILD_LIST = new ArrayList(0);
   protected static final long SPECIFIED_ALL = -1L;
   protected static final long SPECIFIED_CLIP = 1048576L;
   protected static final long SPECIFIED_CLIP_PATH = 268435456L;
   protected static final long SPECIFIED_CLIP_RULE = 536870912L;
   protected static final long SPECIFIED_COLOR = 4096L;
   protected static final long SPECIFIED_DIRECTION = 68719476736L;
   protected static final long SPECIFIED_DISPLAY = 16777216L;
   protected static final long SPECIFIED_FILL = 1L;
   protected static final long SPECIFIED_FILL_OPACITY = 4L;
   protected static final long SPECIFIED_FILL_RULE = 2L;
   protected static final long SPECIFIED_FONT_FAMILY = 8192L;
   protected static final long SPECIFIED_FONT_SIZE = 16384L;
   protected static final long SPECIFIED_FONT_STYLE = 65536L;
   protected static final long SPECIFIED_FONT_WEIGHT = 32768L;
   protected static final long SPECIFIED_MARKER_END = 8388608L;
   protected static final long SPECIFIED_MARKER_MID = 4194304L;
   protected static final long SPECIFIED_MARKER_START = 2097152L;
   protected static final long SPECIFIED_MASK = 1073741824L;
   protected static final long SPECIFIED_NON_INHERITING = 68133849088L;
   protected static final long SPECIFIED_OPACITY = 2048L;
   protected static final long SPECIFIED_OVERFLOW = 524288L;
   protected static final long SPECIFIED_SOLID_COLOR = 2147483648L;
   protected static final long SPECIFIED_SOLID_OPACITY = 4294967296L;
   protected static final long SPECIFIED_STOP_COLOR = 67108864L;
   protected static final long SPECIFIED_STOP_OPACITY = 134217728L;
   protected static final long SPECIFIED_STROKE = 8L;
   protected static final long SPECIFIED_STROKE_DASHARRAY = 512L;
   protected static final long SPECIFIED_STROKE_DASHOFFSET = 1024L;
   protected static final long SPECIFIED_STROKE_LINECAP = 64L;
   protected static final long SPECIFIED_STROKE_LINEJOIN = 128L;
   protected static final long SPECIFIED_STROKE_MITERLIMIT = 256L;
   protected static final long SPECIFIED_STROKE_OPACITY = 16L;
   protected static final long SPECIFIED_STROKE_WIDTH = 32L;
   protected static final long SPECIFIED_TEXT_ANCHOR = 262144L;
   protected static final long SPECIFIED_TEXT_DECORATION = 131072L;
   protected static final long SPECIFIED_VECTOR_EFFECT = 34359738368L;
   protected static final long SPECIFIED_VIEWPORT_FILL = 8589934592L;
   protected static final long SPECIFIED_VIEWPORT_FILL_OPACITY = 17179869184L;
   protected static final long SPECIFIED_VISIBILITY = 33554432L;
   private static final double SQRT2 = 1.414213562373095;
   protected static final String SUPPORTED_SVG_VERSION = "1.2";
   private static final String TAG = "AndroidSVG";
   private static final String VERSION = "1.2.1";
   private CSSParser.Ruleset cssRules = new CSSParser.Ruleset();
   private String desc = "";
   private SVGExternalFileResolver fileResolver = null;
   private float renderDPI = 96.0F;
   private Svg rootElement = null;
   private String title = "";

   protected SVG() {
   }

   private Box getDocumentDimensions(float var1) {
      Length var4 = this.rootElement.width;
      Length var3 = this.rootElement.height;
      if (var4 != null && !var4.isZero() && var4.unit != SVG.Unit.percent && var4.unit != SVG.Unit.em && var4.unit != SVG.Unit.ex) {
         float var2 = var4.floatValue(var1);
         if (var3 != null) {
            if (var3.isZero() || var3.unit == SVG.Unit.percent || var3.unit == SVG.Unit.em || var3.unit == SVG.Unit.ex) {
               return new Box(-1.0F, -1.0F, -1.0F, -1.0F);
            }

            var1 = var3.floatValue(var1);
         } else if (this.rootElement.viewBox != null) {
            var1 = this.rootElement.viewBox.height * var2 / this.rootElement.viewBox.width;
         } else {
            var1 = var2;
         }

         return new Box(0.0F, 0.0F, var2, var1);
      } else {
         return new Box(-1.0F, -1.0F, -1.0F, -1.0F);
      }
   }

   private SvgElementBase getElementById(SvgContainer var1, String var2) {
      SvgElementBase var3 = (SvgElementBase)var1;
      if (var2.equals(var3.id)) {
         return var3;
      } else {
         Iterator var5 = var1.getChildren().iterator();

         while(var5.hasNext()) {
            SvgObject var6 = (SvgObject)var5.next();
            if (var6 instanceof SvgElementBase) {
               SvgElementBase var4 = (SvgElementBase)var6;
               if (var2.equals(var4.id)) {
                  return var4;
               }

               if (var6 instanceof SvgContainer) {
                  var3 = this.getElementById((SvgContainer)var6, var2);
                  if (var3 != null) {
                     return var3;
                  }
               }
            }
         }

         return null;
      }
   }

   private List<SvgObject> getElementsByTagName(SvgContainer var1, Class var2) {
      ArrayList var3 = new ArrayList();
      if (var1.getClass() == var2) {
         var3.add((SvgObject)var1);
      }

      Iterator var5 = var1.getChildren().iterator();

      while(var5.hasNext()) {
         SvgObject var4 = (SvgObject)var5.next();
         if (var4.getClass() == var2) {
            var3.add(var4);
         }

         if (var4 instanceof SvgContainer) {
            this.getElementsByTagName((SvgContainer)var4, var2);
         }
      }

      return var3;
   }

   public static SVG getFromAsset(AssetManager var0, String var1) throws SVGParseException, IOException {
      SVGParser var2 = new SVGParser();
      InputStream var3 = var0.open(var1);
      SVG var4 = var2.parse(var3);
      var3.close();
      return var4;
   }

   public static SVG getFromInputStream(InputStream var0) throws SVGParseException {
      return (new SVGParser()).parse(var0);
   }

   public static SVG getFromResource(Context var0, int var1) throws SVGParseException {
      return getFromResource(var0.getResources(), var1);
   }

   public static SVG getFromResource(Resources var0, int var1) throws SVGParseException {
      return (new SVGParser()).parse(var0.openRawResource(var1));
   }

   public static SVG getFromString(String var0) throws SVGParseException {
      return (new SVGParser()).parse(new ByteArrayInputStream(var0.getBytes()));
   }

   public static String getVersion() {
      return "1.2.1";
   }

   protected void addCSSRules(CSSParser.Ruleset var1) {
      this.cssRules.addAll(var1);
   }

   protected List<CSSParser.Rule> getCSSRules() {
      return this.cssRules.getRules();
   }

   public float getDocumentAspectRatio() {
      Svg var3 = this.rootElement;
      if (var3 == null) {
         throw new IllegalArgumentException("SVG document is empty");
      } else {
         Length var4 = var3.width;
         Length var5 = this.rootElement.height;
         float var1;
         float var2;
         if (var4 != null && var5 != null && var4.unit != SVG.Unit.percent && var5.unit != SVG.Unit.percent) {
            if (var4.isZero() || var5.isZero()) {
               return -1.0F;
            }

            var1 = var4.floatValue(this.renderDPI);
            var2 = var5.floatValue(this.renderDPI);
         } else {
            if (this.rootElement.viewBox == null || this.rootElement.viewBox.width == 0.0F || this.rootElement.viewBox.height == 0.0F) {
               return -1.0F;
            }

            var1 = this.rootElement.viewBox.width;
            var2 = this.rootElement.viewBox.height;
         }

         return var1 / var2;
      }
   }

   public String getDocumentDescription() {
      if (this.rootElement != null) {
         return this.desc;
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   public float getDocumentHeight() {
      if (this.rootElement != null) {
         return this.getDocumentDimensions(this.renderDPI).height;
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   public PreserveAspectRatio getDocumentPreserveAspectRatio() {
      Svg var1 = this.rootElement;
      if (var1 != null) {
         return var1.preserveAspectRatio == null ? null : this.rootElement.preserveAspectRatio;
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   public String getDocumentSVGVersion() {
      Svg var1 = this.rootElement;
      if (var1 != null) {
         return var1.version;
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   public String getDocumentTitle() {
      if (this.rootElement != null) {
         return this.title;
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   public RectF getDocumentViewBox() {
      Svg var1 = this.rootElement;
      if (var1 != null) {
         return var1.viewBox == null ? null : this.rootElement.viewBox.toRectF();
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   public float getDocumentWidth() {
      if (this.rootElement != null) {
         return this.getDocumentDimensions(this.renderDPI).width;
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   protected SvgObject getElementById(String var1) {
      return (SvgObject)(var1.equals(this.rootElement.id) ? this.rootElement : this.getElementById(this.rootElement, var1));
   }

   protected List<SvgObject> getElementsByTagName(Class var1) {
      return this.getElementsByTagName(this.rootElement, var1);
   }

   protected SVGExternalFileResolver getFileResolver() {
      return this.fileResolver;
   }

   public float getRenderDPI() {
      return this.renderDPI;
   }

   protected Svg getRootElement() {
      return this.rootElement;
   }

   public Set<String> getViewList() {
      if (this.rootElement != null) {
         List var2 = this.getElementsByTagName(View.class);
         HashSet var1 = new HashSet(var2.size());
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            View var4 = (View)((SvgObject)var3.next());
            if (var4.id != null) {
               var1.add(var4.id);
            } else {
               Log.w("AndroidSVG", "getViewList(): found a <view> without an id attribute");
            }
         }

         return var1;
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   protected boolean hasCSSRules() {
      return this.cssRules.isEmpty() ^ true;
   }

   public void registerExternalFileResolver(SVGExternalFileResolver var1) {
      this.fileResolver = var1;
   }

   public void renderToCanvas(Canvas var1) {
      this.renderToCanvas(var1, (RectF)null);
   }

   public void renderToCanvas(Canvas var1, RectF var2) {
      Box var3;
      if (var2 != null) {
         var3 = SVG.Box.fromLimits(var2.left, var2.top, var2.right, var2.bottom);
      } else {
         var3 = new Box(0.0F, 0.0F, (float)var1.getWidth(), (float)var1.getHeight());
      }

      (new SVGAndroidRenderer(var1, var3, this.renderDPI)).renderDocument(this, (Box)null, (PreserveAspectRatio)null, true);
   }

   public Picture renderToPicture() {
      Length var3 = this.rootElement.width;
      if (var3 != null) {
         float var2 = var3.floatValue(this.renderDPI);
         Box var4 = this.rootElement.viewBox;
         float var1;
         if (var4 != null) {
            var1 = var4.height * var2 / var4.width;
         } else {
            var3 = this.rootElement.height;
            if (var3 != null) {
               var1 = var3.floatValue(this.renderDPI);
            } else {
               var1 = var2;
            }
         }

         return this.renderToPicture((int)Math.ceil((double)var2), (int)Math.ceil((double)var1));
      } else {
         return this.renderToPicture(512, 512);
      }
   }

   public Picture renderToPicture(int var1, int var2) {
      Picture var3 = new Picture();
      (new SVGAndroidRenderer(var3.beginRecording(var1, var2), new Box(0.0F, 0.0F, (float)var1, (float)var2), this.renderDPI)).renderDocument(this, (Box)null, (PreserveAspectRatio)null, false);
      var3.endRecording();
      return var3;
   }

   public void renderViewToCanvas(String var1, Canvas var2) {
      this.renderViewToCanvas(var1, var2, (RectF)null);
   }

   public void renderViewToCanvas(String var1, Canvas var2, RectF var3) {
      SvgObject var5 = this.getElementById(var1);
      if (var5 != null) {
         if (var5 instanceof View) {
            View var4 = (View)var5;
            if (var4.viewBox == null) {
               Log.w("AndroidSVG", "View element is missing a viewBox attribute.");
            } else {
               Box var6;
               if (var3 != null) {
                  var6 = SVG.Box.fromLimits(var3.left, var3.top, var3.right, var3.bottom);
               } else {
                  var6 = new Box(0.0F, 0.0F, (float)var2.getWidth(), (float)var2.getHeight());
               }

               (new SVGAndroidRenderer(var2, var6, this.renderDPI)).renderDocument(this, var4.viewBox, var4.preserveAspectRatio, true);
            }
         }
      }
   }

   public Picture renderViewToPicture(String var1, int var2, int var3) {
      SvgObject var5 = this.getElementById(var1);
      if (var5 == null) {
         return null;
      } else if (!(var5 instanceof View)) {
         return null;
      } else {
         View var4 = (View)var5;
         if (var4.viewBox == null) {
            Log.w("AndroidSVG", "View element is missing a viewBox attribute.");
            return null;
         } else {
            Picture var6 = new Picture();
            (new SVGAndroidRenderer(var6.beginRecording(var2, var3), new Box(0.0F, 0.0F, (float)var2, (float)var3), this.renderDPI)).renderDocument(this, var4.viewBox, var4.preserveAspectRatio, false);
            var6.endRecording();
            return var6;
         }
      }
   }

   protected SvgObject resolveIRI(String var1) {
      if (var1 == null) {
         return null;
      } else {
         return var1.length() > 1 && var1.startsWith("#") ? this.getElementById(var1.substring(1)) : null;
      }
   }

   protected void setDesc(String var1) {
      this.desc = var1;
   }

   public void setDocumentHeight(float var1) {
      Svg var2 = this.rootElement;
      if (var2 != null) {
         var2.height = new Length(var1);
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   public void setDocumentHeight(String var1) throws SVGParseException {
      Svg var2 = this.rootElement;
      if (var2 != null) {
         try {
            var2.height = SVGParser.parseLength(var1);
         } catch (SAXException var3) {
            throw new SVGParseException(var3.getMessage());
         }
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   public void setDocumentPreserveAspectRatio(PreserveAspectRatio var1) {
      Svg var2 = this.rootElement;
      if (var2 != null) {
         var2.preserveAspectRatio = var1;
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   public void setDocumentViewBox(float var1, float var2, float var3, float var4) {
      Svg var5 = this.rootElement;
      if (var5 != null) {
         var5.viewBox = new Box(var1, var2, var3, var4);
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   public void setDocumentWidth(float var1) {
      Svg var2 = this.rootElement;
      if (var2 != null) {
         var2.width = new Length(var1);
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   public void setDocumentWidth(String var1) throws SVGParseException {
      Svg var2 = this.rootElement;
      if (var2 != null) {
         try {
            var2.width = SVGParser.parseLength(var1);
         } catch (SAXException var3) {
            throw new SVGParseException(var3.getMessage());
         }
      } else {
         throw new IllegalArgumentException("SVG document is empty");
      }
   }

   public void setRenderDPI(float var1) {
      this.renderDPI = var1;
   }

   protected void setRootElement(Svg var1) {
      this.rootElement = var1;
   }

   protected void setTitle(String var1) {
      this.title = var1;
   }

   protected static class Box implements Cloneable {
      public float height;
      public float minX;
      public float minY;
      public float width;

      public Box(float var1, float var2, float var3, float var4) {
         this.minX = var1;
         this.minY = var2;
         this.width = var3;
         this.height = var4;
      }

      public static Box fromLimits(float var0, float var1, float var2, float var3) {
         return new Box(var0, var1, var2 - var0, var3 - var1);
      }

      public float maxX() {
         return this.minX + this.width;
      }

      public float maxY() {
         return this.minY + this.height;
      }

      public RectF toRectF() {
         return new RectF(this.minX, this.minY, this.maxX(), this.maxY());
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder("[");
         var1.append(this.minX);
         var1.append(" ");
         var1.append(this.minY);
         var1.append(" ");
         var1.append(this.width);
         var1.append(" ");
         var1.append(this.height);
         var1.append("]");
         return var1.toString();
      }

      public void union(Box var1) {
         float var2 = var1.minX;
         if (var2 < this.minX) {
            this.minX = var2;
         }

         var2 = var1.minY;
         if (var2 < this.minY) {
            this.minY = var2;
         }

         if (var1.maxX() > this.maxX()) {
            this.width = var1.maxX() - this.minX;
         }

         if (var1.maxY() > this.maxY()) {
            this.height = var1.maxY() - this.minY;
         }

      }
   }

   protected static class CSSClipRect {
      public Length bottom;
      public Length left;
      public Length right;
      public Length top;

      public CSSClipRect(Length var1, Length var2, Length var3, Length var4) {
         this.top = var1;
         this.right = var2;
         this.bottom = var3;
         this.left = var4;
      }
   }

   protected static class Circle extends GraphicsElement {
      public Length cx;
      public Length cy;
      public Length r;
   }

   protected static class ClipPath extends Group implements NotDirectlyRendered {
      public Boolean clipPathUnitsAreUser;
   }

   protected static class Colour extends SvgPaint {
      public static final Colour BLACK = new Colour(0);
      public int colour;

      public Colour(int var1) {
         this.colour = var1;
      }

      public String toString() {
         return String.format("#%06x", this.colour);
      }
   }

   protected static class CurrentColor extends SvgPaint {
      private static CurrentColor instance = new CurrentColor();

      private CurrentColor() {
      }

      public static CurrentColor getInstance() {
         return instance;
      }
   }

   protected static class Defs extends Group implements NotDirectlyRendered {
   }

   protected static class Ellipse extends GraphicsElement {
      public Length cx;
      public Length cy;
      public Length rx;
      public Length ry;
   }

   protected static class GradientElement extends SvgElementBase implements SvgContainer {
      public List<SvgObject> children = new ArrayList();
      public Matrix gradientTransform;
      public Boolean gradientUnitsAreUser;
      public String href;
      public GradientSpread spreadMethod;

      public void addChild(SvgObject var1) throws SAXException {
         if (var1 instanceof Stop) {
            this.children.add(var1);
         } else {
            StringBuilder var2 = new StringBuilder("Gradient elements cannot contain ");
            var2.append(var1);
            var2.append(" elements.");
            throw new SAXException(var2.toString());
         }
      }

      public List<SvgObject> getChildren() {
         return this.children;
      }
   }

   protected static enum GradientSpread {
      private static final GradientSpread[] ENUM$VALUES;
      pad,
      reflect,
      repeat;

      static {
         GradientSpread var1 = new GradientSpread("pad", 0);
         pad = var1;
         GradientSpread var0 = new GradientSpread("reflect", 1);
         reflect = var0;
         GradientSpread var2 = new GradientSpread("repeat", 2);
         repeat = var2;
         ENUM$VALUES = new GradientSpread[]{var1, var0, var2};
      }
   }

   protected abstract static class GraphicsElement extends SvgConditionalElement implements HasTransform {
      public Matrix transform;

      public void setTransform(Matrix var1) {
         this.transform = var1;
      }
   }

   protected static class Group extends SvgConditionalContainer implements HasTransform {
      public Matrix transform;

      public void setTransform(Matrix var1) {
         this.transform = var1;
      }
   }

   protected interface HasTransform {
      void setTransform(Matrix var1);
   }

   protected static class Image extends SvgPreserveAspectRatioContainer implements HasTransform {
      public Length height;
      public String href;
      public Matrix transform;
      public Length width;
      public Length x;
      public Length y;

      public void setTransform(Matrix var1) {
         this.transform = var1;
      }
   }

   protected static class Length implements Cloneable {
      private static int[] $SWITCH_TABLE$com$caverock$androidsvg$SVG$Unit;
      Unit unit;
      float value = 0.0F;

      // $FF: synthetic method
      static int[] $SWITCH_TABLE$com$caverock$androidsvg$SVG$Unit() {
         int[] var0 = $SWITCH_TABLE$com$caverock$androidsvg$SVG$Unit;
         if (var0 != null) {
            return var0;
         } else {
            var0 = new int[SVG.Unit.values().length];

            try {
               var0[SVG.Unit.cm.ordinal()] = 5;
            } catch (NoSuchFieldError var10) {
            }

            try {
               var0[SVG.Unit.em.ordinal()] = 2;
            } catch (NoSuchFieldError var9) {
            }

            try {
               var0[SVG.Unit.ex.ordinal()] = 3;
            } catch (NoSuchFieldError var8) {
            }

            try {
               var0[SVG.Unit.in.ordinal()] = 4;
            } catch (NoSuchFieldError var7) {
            }

            try {
               var0[SVG.Unit.mm.ordinal()] = 6;
            } catch (NoSuchFieldError var6) {
            }

            try {
               var0[SVG.Unit.pc.ordinal()] = 8;
            } catch (NoSuchFieldError var5) {
            }

            try {
               var0[SVG.Unit.percent.ordinal()] = 9;
            } catch (NoSuchFieldError var4) {
            }

            try {
               var0[SVG.Unit.pt.ordinal()] = 7;
            } catch (NoSuchFieldError var3) {
            }

            try {
               var0[SVG.Unit.px.ordinal()] = 1;
            } catch (NoSuchFieldError var2) {
            }

            $SWITCH_TABLE$com$caverock$androidsvg$SVG$Unit = var0;
            return var0;
         }
      }

      public Length(float var1) {
         this.unit = SVG.Unit.px;
         this.value = var1;
         this.unit = SVG.Unit.px;
      }

      public Length(float var1, Unit var2) {
         this.unit = SVG.Unit.px;
         this.value = var1;
         this.unit = var2;
      }

      public float floatValue() {
         return this.value;
      }

      public float floatValue(float var1) {
         int var2 = $SWITCH_TABLE$com$caverock$androidsvg$SVG$Unit()[this.unit.ordinal()];
         if (var2 != 1) {
            switch (var2) {
               case 4:
                  return this.value * var1;
               case 5:
                  return this.value * var1 / 2.54F;
               case 6:
                  return this.value * var1 / 25.4F;
               case 7:
                  return this.value * var1 / 72.0F;
               case 8:
                  return this.value * var1 / 6.0F;
               default:
                  return this.value;
            }
         } else {
            return this.value;
         }
      }

      public float floatValue(SVGAndroidRenderer var1) {
         if (this.unit == SVG.Unit.percent) {
            Box var4 = var1.getCurrentViewPortInUserUnits();
            if (var4 == null) {
               return this.value;
            } else {
               float var3 = var4.width;
               float var2 = var4.height;
               if (var3 == var2) {
                  return this.value * var3 / 100.0F;
               } else {
                  var2 = (float)(Math.sqrt((double)(var3 * var3 + var2 * var2)) / 1.414213562373095);
                  return this.value * var2 / 100.0F;
               }
            }
         } else {
            return this.floatValueX(var1);
         }
      }

      public float floatValue(SVGAndroidRenderer var1, float var2) {
         return this.unit == SVG.Unit.percent ? this.value * var2 / 100.0F : this.floatValueX(var1);
      }

      public float floatValueX(SVGAndroidRenderer var1) {
         switch ($SWITCH_TABLE$com$caverock$androidsvg$SVG$Unit()[this.unit.ordinal()]) {
            case 1:
               return this.value;
            case 2:
               return this.value * var1.getCurrentFontSize();
            case 3:
               return this.value * var1.getCurrentFontXHeight();
            case 4:
               return this.value * var1.getDPI();
            case 5:
               return this.value * var1.getDPI() / 2.54F;
            case 6:
               return this.value * var1.getDPI() / 25.4F;
            case 7:
               return this.value * var1.getDPI() / 72.0F;
            case 8:
               return this.value * var1.getDPI() / 6.0F;
            case 9:
               Box var2 = var1.getCurrentViewPortInUserUnits();
               if (var2 == null) {
                  return this.value;
               }

               return this.value * var2.width / 100.0F;
            default:
               return this.value;
         }
      }

      public float floatValueY(SVGAndroidRenderer var1) {
         if (this.unit == SVG.Unit.percent) {
            Box var2 = var1.getCurrentViewPortInUserUnits();
            return var2 == null ? this.value : this.value * var2.height / 100.0F;
         } else {
            return this.floatValueX(var1);
         }
      }

      public boolean isNegative() {
         return this.value < 0.0F;
      }

      public boolean isZero() {
         return this.value == 0.0F;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder(String.valueOf(String.valueOf(this.value)));
         var1.append(this.unit);
         return var1.toString();
      }
   }

   protected static class Line extends GraphicsElement {
      public Length x1;
      public Length x2;
      public Length y1;
      public Length y2;
   }

   protected static class Marker extends SvgViewBoxContainer implements NotDirectlyRendered {
      public Length markerHeight;
      public boolean markerUnitsAreUser;
      public Length markerWidth;
      public Float orient;
      public Length refX;
      public Length refY;
   }

   protected static class Mask extends SvgConditionalContainer implements NotDirectlyRendered {
      public Length height;
      public Boolean maskContentUnitsAreUser;
      public Boolean maskUnitsAreUser;
      public Length width;
      public Length x;
      public Length y;
   }

   protected interface NotDirectlyRendered {
   }

   protected static class PaintReference extends SvgPaint {
      public SvgPaint fallback;
      public String href;

      public PaintReference(String var1, SvgPaint var2) {
         this.href = var1;
         this.fallback = var2;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder(String.valueOf(this.href));
         var1.append(" ");
         var1.append(this.fallback);
         return var1.toString();
      }
   }

   protected static class Path extends GraphicsElement {
      public PathDefinition d;
      public Float pathLength;
   }

   protected static class PathDefinition implements PathInterface {
      private static final byte ARCTO = 4;
      private static final byte CLOSE = 8;
      private static final byte CUBICTO = 2;
      private static final byte LINETO = 1;
      private static final byte MOVETO = 0;
      private static final byte QUADTO = 3;
      private List<Byte> commands = null;
      private List<Float> coords = null;

      public PathDefinition() {
         this.commands = new ArrayList();
         this.coords = new ArrayList();
      }

      public void arcTo(float var1, float var2, float var3, boolean var4, boolean var5, float var6, float var7) {
         byte var8;
         if (var4) {
            var8 = 2;
         } else {
            var8 = 0;
         }

         this.commands.add((byte)(var8 | 4 | var5));
         this.coords.add(var1);
         this.coords.add(var2);
         this.coords.add(var3);
         this.coords.add(var6);
         this.coords.add(var7);
      }

      public void close() {
         this.commands.add((byte)8);
      }

      public void cubicTo(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.commands.add((byte)2);
         this.coords.add(var1);
         this.coords.add(var2);
         this.coords.add(var3);
         this.coords.add(var4);
         this.coords.add(var5);
         this.coords.add(var6);
      }

      public void enumeratePath(PathInterface var1) {
         Iterator var6 = this.coords.iterator();
         Iterator var5 = this.commands.iterator();

         while(var5.hasNext()) {
            byte var2 = (Byte)var5.next();
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     if (var2 != 3) {
                        if (var2 != 8) {
                           boolean var3;
                           if ((var2 & 2) != 0) {
                              var3 = true;
                           } else {
                              var3 = false;
                           }

                           boolean var4;
                           if ((var2 & 1) != 0) {
                              var4 = true;
                           } else {
                              var4 = false;
                           }

                           var1.arcTo((Float)var6.next(), (Float)var6.next(), (Float)var6.next(), var3, var4, (Float)var6.next(), (Float)var6.next());
                        } else {
                           var1.close();
                        }
                     } else {
                        var1.quadTo((Float)var6.next(), (Float)var6.next(), (Float)var6.next(), (Float)var6.next());
                     }
                  } else {
                     var1.cubicTo((Float)var6.next(), (Float)var6.next(), (Float)var6.next(), (Float)var6.next(), (Float)var6.next(), (Float)var6.next());
                  }
               } else {
                  var1.lineTo((Float)var6.next(), (Float)var6.next());
               }
            } else {
               var1.moveTo((Float)var6.next(), (Float)var6.next());
            }
         }

      }

      public boolean isEmpty() {
         return this.commands.isEmpty();
      }

      public void lineTo(float var1, float var2) {
         this.commands.add((byte)1);
         this.coords.add(var1);
         this.coords.add(var2);
      }

      public void moveTo(float var1, float var2) {
         this.commands.add((byte)0);
         this.coords.add(var1);
         this.coords.add(var2);
      }

      public void quadTo(float var1, float var2, float var3, float var4) {
         this.commands.add((byte)3);
         this.coords.add(var1);
         this.coords.add(var2);
         this.coords.add(var3);
         this.coords.add(var4);
      }
   }

   protected interface PathInterface {
      void arcTo(float var1, float var2, float var3, boolean var4, boolean var5, float var6, float var7);

      void close();

      void cubicTo(float var1, float var2, float var3, float var4, float var5, float var6);

      void lineTo(float var1, float var2);

      void moveTo(float var1, float var2);

      void quadTo(float var1, float var2, float var3, float var4);
   }

   protected static class Pattern extends SvgViewBoxContainer implements NotDirectlyRendered {
      public Length height;
      public String href;
      public Boolean patternContentUnitsAreUser;
      public Matrix patternTransform;
      public Boolean patternUnitsAreUser;
      public Length width;
      public Length x;
      public Length y;
   }

   protected static class PolyLine extends GraphicsElement {
      public float[] points;
   }

   protected static class Polygon extends PolyLine {
   }

   protected static class Rect extends GraphicsElement {
      public Length height;
      public Length rx;
      public Length ry;
      public Length width;
      public Length x;
      public Length y;
   }

   protected static class SolidColor extends SvgElementBase implements SvgContainer {
      public Length solidColor;
      public Length solidOpacity;

      public void addChild(SvgObject var1) throws SAXException {
      }

      public List<SvgObject> getChildren() {
         return SVG.EMPTY_CHILD_LIST;
      }
   }

   protected static class Stop extends SvgElementBase implements SvgContainer {
      public Float offset;

      public void addChild(SvgObject var1) throws SAXException {
      }

      public List<SvgObject> getChildren() {
         return SVG.EMPTY_CHILD_LIST;
      }
   }

   protected static class Style implements Cloneable {
      public static final int FONT_WEIGHT_BOLD = 700;
      public static final int FONT_WEIGHT_BOLDER = 1;
      public static final int FONT_WEIGHT_LIGHTER = -1;
      public static final int FONT_WEIGHT_NORMAL = 400;
      public CSSClipRect clip;
      public String clipPath;
      public FillRule clipRule;
      public Colour color;
      public TextDirection direction;
      public Boolean display;
      public SvgPaint fill;
      public Float fillOpacity;
      public FillRule fillRule;
      public List<String> fontFamily;
      public Length fontSize;
      public FontStyle fontStyle;
      public Integer fontWeight;
      public String markerEnd;
      public String markerMid;
      public String markerStart;
      public String mask;
      public Float opacity;
      public Boolean overflow;
      public SvgPaint solidColor;
      public Float solidOpacity;
      public long specifiedFlags = 0L;
      public SvgPaint stopColor;
      public Float stopOpacity;
      public SvgPaint stroke;
      public Length[] strokeDashArray;
      public Length strokeDashOffset;
      public LineCaps strokeLineCap;
      public LineJoin strokeLineJoin;
      public Float strokeMiterLimit;
      public Float strokeOpacity;
      public Length strokeWidth;
      public TextAnchor textAnchor;
      public TextDecoration textDecoration;
      public VectorEffect vectorEffect;
      public SvgPaint viewportFill;
      public Float viewportFillOpacity;
      public Boolean visibility;

      public static Style getDefaultStyle() {
         Style var1 = new Style();
         var1.specifiedFlags = -1L;
         var1.fill = SVG.Colour.BLACK;
         var1.fillRule = SVG.Style.FillRule.NonZero;
         Float var0 = 1.0F;
         var1.fillOpacity = var0;
         var1.stroke = null;
         var1.strokeOpacity = var0;
         var1.strokeWidth = new Length(1.0F);
         var1.strokeLineCap = SVG.Style.LineCaps.Butt;
         var1.strokeLineJoin = SVG.Style.LineJoin.Miter;
         var1.strokeMiterLimit = 4.0F;
         var1.strokeDashArray = null;
         var1.strokeDashOffset = new Length(0.0F);
         var1.opacity = var0;
         var1.color = SVG.Colour.BLACK;
         var1.fontFamily = null;
         var1.fontSize = new Length(12.0F, SVG.Unit.pt);
         var1.fontWeight = 400;
         var1.fontStyle = SVG.Style.FontStyle.Normal;
         var1.textDecoration = SVG.Style.TextDecoration.None;
         var1.direction = SVG.Style.TextDirection.LTR;
         var1.textAnchor = SVG.Style.TextAnchor.Start;
         var1.overflow = true;
         var1.clip = null;
         var1.markerStart = null;
         var1.markerMid = null;
         var1.markerEnd = null;
         var1.display = Boolean.TRUE;
         var1.visibility = Boolean.TRUE;
         var1.stopColor = SVG.Colour.BLACK;
         var1.stopOpacity = var0;
         var1.clipPath = null;
         var1.clipRule = SVG.Style.FillRule.NonZero;
         var1.mask = null;
         var1.solidColor = null;
         var1.solidOpacity = var0;
         var1.viewportFill = null;
         var1.viewportFillOpacity = var0;
         var1.vectorEffect = SVG.Style.VectorEffect.None;
         return var1;
      }

      protected Object clone() {
         // $FF: Couldn't be decompiled
      }

      public void resetNonInheritingProperties() {
         this.resetNonInheritingProperties(false);
      }

      public void resetNonInheritingProperties(boolean var1) {
         this.display = Boolean.TRUE;
         Boolean var2;
         if (var1) {
            var2 = Boolean.TRUE;
         } else {
            var2 = Boolean.FALSE;
         }

         this.overflow = var2;
         this.clip = null;
         this.clipPath = null;
         this.opacity = 1.0F;
         this.stopColor = SVG.Colour.BLACK;
         this.stopOpacity = 1.0F;
         this.mask = null;
         this.solidColor = null;
         this.solidOpacity = 1.0F;
         this.viewportFill = null;
         this.viewportFillOpacity = 1.0F;
         this.vectorEffect = SVG.Style.VectorEffect.None;
      }

      public static enum FillRule {
         private static final FillRule[] ENUM$VALUES;
         EvenOdd,
         NonZero;

         static {
            FillRule var1 = new FillRule("NonZero", 0);
            NonZero = var1;
            FillRule var0 = new FillRule("EvenOdd", 1);
            EvenOdd = var0;
            ENUM$VALUES = new FillRule[]{var1, var0};
         }
      }

      public static enum FontStyle {
         private static final FontStyle[] ENUM$VALUES;
         Italic,
         Normal,
         Oblique;

         static {
            FontStyle var1 = new FontStyle("Normal", 0);
            Normal = var1;
            FontStyle var0 = new FontStyle("Italic", 1);
            Italic = var0;
            FontStyle var2 = new FontStyle("Oblique", 2);
            Oblique = var2;
            ENUM$VALUES = new FontStyle[]{var1, var0, var2};
         }
      }

      public static enum LineCaps {
         Butt;

         private static final LineCaps[] ENUM$VALUES;
         Round,
         Square;

         static {
            LineCaps var2 = new LineCaps("Butt", 0);
            Butt = var2;
            LineCaps var0 = new LineCaps("Round", 1);
            Round = var0;
            LineCaps var1 = new LineCaps("Square", 2);
            Square = var1;
            ENUM$VALUES = new LineCaps[]{var2, var0, var1};
         }
      }

      public static enum LineJoin {
         Bevel;

         private static final LineJoin[] ENUM$VALUES;
         Miter,
         Round;

         static {
            LineJoin var0 = new LineJoin("Miter", 0);
            Miter = var0;
            LineJoin var2 = new LineJoin("Round", 1);
            Round = var2;
            LineJoin var1 = new LineJoin("Bevel", 2);
            Bevel = var1;
            ENUM$VALUES = new LineJoin[]{var0, var2, var1};
         }
      }

      public static enum TextAnchor {
         private static final TextAnchor[] ENUM$VALUES;
         End,
         Middle,
         Start;

         static {
            TextAnchor var1 = new TextAnchor("Start", 0);
            Start = var1;
            TextAnchor var2 = new TextAnchor("Middle", 1);
            Middle = var2;
            TextAnchor var0 = new TextAnchor("End", 2);
            End = var0;
            ENUM$VALUES = new TextAnchor[]{var1, var2, var0};
         }
      }

      public static enum TextDecoration {
         Blink;

         private static final TextDecoration[] ENUM$VALUES;
         LineThrough,
         None,
         Overline,
         Underline;

         static {
            TextDecoration var1 = new TextDecoration("None", 0);
            None = var1;
            TextDecoration var2 = new TextDecoration("Underline", 1);
            Underline = var2;
            TextDecoration var0 = new TextDecoration("Overline", 2);
            Overline = var0;
            TextDecoration var3 = new TextDecoration("LineThrough", 3);
            LineThrough = var3;
            TextDecoration var4 = new TextDecoration("Blink", 4);
            Blink = var4;
            ENUM$VALUES = new TextDecoration[]{var1, var2, var0, var3, var4};
         }
      }

      public static enum TextDirection {
         private static final TextDirection[] ENUM$VALUES;
         LTR,
         RTL;

         static {
            TextDirection var1 = new TextDirection("LTR", 0);
            LTR = var1;
            TextDirection var0 = new TextDirection("RTL", 1);
            RTL = var0;
            ENUM$VALUES = new TextDirection[]{var1, var0};
         }
      }

      public static enum VectorEffect {
         private static final VectorEffect[] ENUM$VALUES;
         NonScalingStroke,
         None;

         static {
            VectorEffect var0 = new VectorEffect("None", 0);
            None = var0;
            VectorEffect var1 = new VectorEffect("NonScalingStroke", 1);
            NonScalingStroke = var1;
            ENUM$VALUES = new VectorEffect[]{var0, var1};
         }
      }
   }

   protected static class Svg extends SvgViewBoxContainer {
      public Length height;
      public String version;
      public Length width;
      public Length x;
      public Length y;
   }

   protected interface SvgConditional {
      String getRequiredExtensions();

      Set<String> getRequiredFeatures();

      Set<String> getRequiredFonts();

      Set<String> getRequiredFormats();

      Set<String> getSystemLanguage();

      void setRequiredExtensions(String var1);

      void setRequiredFeatures(Set<String> var1);

      void setRequiredFonts(Set<String> var1);

      void setRequiredFormats(Set<String> var1);

      void setSystemLanguage(Set<String> var1);
   }

   protected static class SvgConditionalContainer extends SvgElement implements SvgContainer, SvgConditional {
      public List<SvgObject> children = new ArrayList();
      public String requiredExtensions = null;
      public Set<String> requiredFeatures = null;
      public Set<String> requiredFonts = null;
      public Set<String> requiredFormats = null;
      public Set<String> systemLanguage = null;

      public void addChild(SvgObject var1) throws SAXException {
         this.children.add(var1);
      }

      public List<SvgObject> getChildren() {
         return this.children;
      }

      public String getRequiredExtensions() {
         return this.requiredExtensions;
      }

      public Set<String> getRequiredFeatures() {
         return this.requiredFeatures;
      }

      public Set<String> getRequiredFonts() {
         return this.requiredFonts;
      }

      public Set<String> getRequiredFormats() {
         return this.requiredFormats;
      }

      public Set<String> getSystemLanguage() {
         return null;
      }

      public void setRequiredExtensions(String var1) {
         this.requiredExtensions = var1;
      }

      public void setRequiredFeatures(Set<String> var1) {
         this.requiredFeatures = var1;
      }

      public void setRequiredFonts(Set<String> var1) {
         this.requiredFonts = var1;
      }

      public void setRequiredFormats(Set<String> var1) {
         this.requiredFormats = var1;
      }

      public void setSystemLanguage(Set<String> var1) {
         this.systemLanguage = var1;
      }
   }

   protected static class SvgConditionalElement extends SvgElement implements SvgConditional {
      public String requiredExtensions = null;
      public Set<String> requiredFeatures = null;
      public Set<String> requiredFonts = null;
      public Set<String> requiredFormats = null;
      public Set<String> systemLanguage = null;

      public String getRequiredExtensions() {
         return this.requiredExtensions;
      }

      public Set<String> getRequiredFeatures() {
         return this.requiredFeatures;
      }

      public Set<String> getRequiredFonts() {
         return this.requiredFonts;
      }

      public Set<String> getRequiredFormats() {
         return this.requiredFormats;
      }

      public Set<String> getSystemLanguage() {
         return this.systemLanguage;
      }

      public void setRequiredExtensions(String var1) {
         this.requiredExtensions = var1;
      }

      public void setRequiredFeatures(Set<String> var1) {
         this.requiredFeatures = var1;
      }

      public void setRequiredFonts(Set<String> var1) {
         this.requiredFonts = var1;
      }

      public void setRequiredFormats(Set<String> var1) {
         this.requiredFormats = var1;
      }

      public void setSystemLanguage(Set<String> var1) {
         this.systemLanguage = var1;
      }
   }

   protected interface SvgContainer {
      void addChild(SvgObject var1) throws SAXException;

      List<SvgObject> getChildren();
   }

   protected static class SvgElement extends SvgElementBase {
      public Box boundingBox = null;
   }

   protected static class SvgElementBase extends SvgObject {
      public Style baseStyle = null;
      public List<String> classNames = null;
      public String id = null;
      public Boolean spacePreserve = null;
      public Style style = null;
   }

   protected static class SvgLinearGradient extends GradientElement {
      public Length x1;
      public Length x2;
      public Length y1;
      public Length y2;
   }

   protected static class SvgObject {
      public SVG document;
      public SvgContainer parent;

      public String toString() {
         return this.getClass().getSimpleName();
      }
   }

   protected abstract static class SvgPaint implements Cloneable {
   }

   protected static class SvgPreserveAspectRatioContainer extends SvgConditionalContainer {
      public PreserveAspectRatio preserveAspectRatio = null;
   }

   protected static class SvgRadialGradient extends GradientElement {
      public Length cx;
      public Length cy;
      public Length fx;
      public Length fy;
      public Length r;
   }

   protected static class SvgViewBoxContainer extends SvgPreserveAspectRatioContainer {
      public Box viewBox;
   }

   protected static class Switch extends Group {
   }

   protected static class Symbol extends SvgViewBoxContainer implements NotDirectlyRendered {
   }

   protected static class TRef extends TextContainer implements TextChild {
      public String href;
      private TextRoot textRoot;

      public TextRoot getTextRoot() {
         return this.textRoot;
      }

      public void setTextRoot(TextRoot var1) {
         this.textRoot = var1;
      }
   }

   protected static class TSpan extends TextPositionedContainer implements TextChild {
      private TextRoot textRoot;

      public TextRoot getTextRoot() {
         return this.textRoot;
      }

      public void setTextRoot(TextRoot var1) {
         this.textRoot = var1;
      }
   }

   protected static class Text extends TextPositionedContainer implements TextRoot, HasTransform {
      public Matrix transform;

      public void setTransform(Matrix var1) {
         this.transform = var1;
      }
   }

   protected interface TextChild {
      TextRoot getTextRoot();

      void setTextRoot(TextRoot var1);
   }

   protected static class TextContainer extends SvgConditionalContainer {
      public void addChild(SvgObject var1) throws SAXException {
         if (var1 instanceof TextChild) {
            this.children.add(var1);
         } else {
            StringBuilder var2 = new StringBuilder("Text content elements cannot contain ");
            var2.append(var1);
            var2.append(" elements.");
            throw new SAXException(var2.toString());
         }
      }
   }

   protected static class TextPath extends TextContainer implements TextChild {
      public String href;
      public Length startOffset;
      private TextRoot textRoot;

      public TextRoot getTextRoot() {
         return this.textRoot;
      }

      public void setTextRoot(TextRoot var1) {
         this.textRoot = var1;
      }
   }

   protected static class TextPositionedContainer extends TextContainer {
      public List<Length> dx;
      public List<Length> dy;
      public List<Length> x;
      public List<Length> y;
   }

   protected interface TextRoot {
   }

   protected static class TextSequence extends SvgObject implements TextChild {
      public String text;
      private TextRoot textRoot;

      public TextSequence(String var1) {
         this.text = var1;
      }

      public TextRoot getTextRoot() {
         return this.textRoot;
      }

      public void setTextRoot(TextRoot var1) {
         this.textRoot = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder(String.valueOf(this.getClass().getSimpleName()));
         var1.append(" '");
         var1.append(this.text);
         var1.append("'");
         return var1.toString();
      }
   }

   protected static enum Unit {
      private static final Unit[] ENUM$VALUES;
      cm,
      em,
      ex,
      in,
      mm,
      pc,
      percent,
      pt,
      px;

      static {
         Unit var4 = new Unit("px", 0);
         px = var4;
         Unit var0 = new Unit("em", 1);
         em = var0;
         Unit var7 = new Unit("ex", 2);
         ex = var7;
         Unit var2 = new Unit("in", 3);
         in = var2;
         Unit var6 = new Unit("cm", 4);
         cm = var6;
         Unit var5 = new Unit("mm", 5);
         mm = var5;
         Unit var1 = new Unit("pt", 6);
         pt = var1;
         Unit var8 = new Unit("pc", 7);
         pc = var8;
         Unit var3 = new Unit("percent", 8);
         percent = var3;
         ENUM$VALUES = new Unit[]{var4, var0, var7, var2, var6, var5, var1, var8, var3};
      }
   }

   protected static class Use extends Group {
      public Length height;
      public String href;
      public Length width;
      public Length x;
      public Length y;
   }

   protected static class View extends SvgViewBoxContainer implements NotDirectlyRendered {
   }
}
