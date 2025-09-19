package com.caverock.androidsvg;

import android.graphics.Matrix;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;

public class SVGParser extends DefaultHandler2 {
   private static int[] $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr;
   private static final String CURRENTCOLOR = "currentColor";
   private static final String FEATURE_STRING_PREFIX = "http://www.w3.org/TR/SVG11/feature#";
   private static final String NONE = "none";
   private static final String SVG_NAMESPACE = "http://www.w3.org/2000/svg";
   private static final String TAG = "SVGParser";
   private static final String TAG_A = "a";
   private static final String TAG_CIRCLE = "circle";
   private static final String TAG_CLIPPATH = "clipPath";
   private static final String TAG_DEFS = "defs";
   private static final String TAG_DESC = "desc";
   private static final String TAG_ELLIPSE = "ellipse";
   private static final String TAG_G = "g";
   private static final String TAG_IMAGE = "image";
   private static final String TAG_LINE = "line";
   private static final String TAG_LINEARGRADIENT = "linearGradient";
   private static final String TAG_MARKER = "marker";
   private static final String TAG_MASK = "mask";
   private static final String TAG_PATH = "path";
   private static final String TAG_PATTERN = "pattern";
   private static final String TAG_POLYGON = "polygon";
   private static final String TAG_POLYLINE = "polyline";
   private static final String TAG_RADIALGRADIENT = "radialGradient";
   private static final String TAG_RECT = "rect";
   private static final String TAG_SOLIDCOLOR = "solidColor";
   private static final String TAG_STOP = "stop";
   private static final String TAG_STYLE = "style";
   private static final String TAG_SVG = "svg";
   private static final String TAG_SWITCH = "switch";
   private static final String TAG_SYMBOL = "symbol";
   private static final String TAG_TEXT = "text";
   private static final String TAG_TEXTPATH = "textPath";
   private static final String TAG_TITLE = "title";
   private static final String TAG_TREF = "tref";
   private static final String TAG_TSPAN = "tspan";
   private static final String TAG_USE = "use";
   private static final String TAG_VIEW = "view";
   private static final String VALID_DISPLAY_VALUES = "|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|";
   private static final String VALID_VISIBILITY_VALUES = "|visible|hidden|collapse|";
   private static final String XLINK_NAMESPACE = "http://www.w3.org/1999/xlink";
   private static HashMap<String, PreserveAspectRatio.Alignment> aspectRatioKeywords = new HashMap();
   private static HashMap<String, Integer> colourKeywords = new HashMap();
   private static HashMap<String, SVG.Length> fontSizeKeywords = new HashMap(9);
   private static HashMap<String, SVG.Style.FontStyle> fontStyleKeywords = new HashMap(3);
   private static HashMap<String, Integer> fontWeightKeywords = new HashMap(13);
   protected static HashSet<String> supportedFeatures = new HashSet();
   private SVG.SvgContainer currentElement = null;
   private int ignoreDepth;
   private boolean ignoring = false;
   private boolean inMetadataElement = false;
   private boolean inStyleElement = false;
   private StringBuilder metadataElementContents = null;
   private String metadataTag = null;
   private StringBuilder styleElementContents = null;
   private HashSet<String> supportedFormats = null;
   private SVG svgDocument = null;

   // $FF: synthetic method
   static int[] $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr() {
      int[] var0 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr;
      if (var0 != null) {
         return var0;
      } else {
         var0 = new int[SVGParser.SVGAttr.values().length];

         try {
            var0[SVGParser.SVGAttr.CLASS.ordinal()] = 1;
         } catch (NoSuchFieldError var93) {
         }

         try {
            var0[SVGParser.SVGAttr.UNSUPPORTED.ordinal()] = 92;
         } catch (NoSuchFieldError var92) {
         }

         try {
            var0[SVGParser.SVGAttr.clip.ordinal()] = 2;
         } catch (NoSuchFieldError var91) {
         }

         try {
            var0[SVGParser.SVGAttr.clipPathUnits.ordinal()] = 4;
         } catch (NoSuchFieldError var90) {
         }

         try {
            var0[SVGParser.SVGAttr.clip_path.ordinal()] = 3;
         } catch (NoSuchFieldError var89) {
         }

         try {
            var0[SVGParser.SVGAttr.clip_rule.ordinal()] = 5;
         } catch (NoSuchFieldError var88) {
         }

         try {
            var0[SVGParser.SVGAttr.color.ordinal()] = 6;
         } catch (NoSuchFieldError var87) {
         }

         try {
            var0[SVGParser.SVGAttr.cx.ordinal()] = 7;
         } catch (NoSuchFieldError var86) {
         }

         try {
            var0[SVGParser.SVGAttr.cy.ordinal()] = 8;
         } catch (NoSuchFieldError var85) {
         }

         try {
            var0[SVGParser.SVGAttr.d.ordinal()] = 14;
         } catch (NoSuchFieldError var84) {
         }

         try {
            var0[SVGParser.SVGAttr.direction.ordinal()] = 9;
         } catch (NoSuchFieldError var83) {
         }

         try {
            var0[SVGParser.SVGAttr.display.ordinal()] = 15;
         } catch (NoSuchFieldError var82) {
         }

         try {
            var0[SVGParser.SVGAttr.dx.ordinal()] = 10;
         } catch (NoSuchFieldError var81) {
         }

         try {
            var0[SVGParser.SVGAttr.dy.ordinal()] = 11;
         } catch (NoSuchFieldError var80) {
         }

         try {
            var0[SVGParser.SVGAttr.fill.ordinal()] = 16;
         } catch (NoSuchFieldError var79) {
         }

         try {
            var0[SVGParser.SVGAttr.fill_opacity.ordinal()] = 18;
         } catch (NoSuchFieldError var78) {
         }

         try {
            var0[SVGParser.SVGAttr.fill_rule.ordinal()] = 17;
         } catch (NoSuchFieldError var77) {
         }

         try {
            var0[SVGParser.SVGAttr.font.ordinal()] = 19;
         } catch (NoSuchFieldError var76) {
         }

         try {
            var0[SVGParser.SVGAttr.font_family.ordinal()] = 20;
         } catch (NoSuchFieldError var75) {
         }

         try {
            var0[SVGParser.SVGAttr.font_size.ordinal()] = 21;
         } catch (NoSuchFieldError var74) {
         }

         try {
            var0[SVGParser.SVGAttr.font_style.ordinal()] = 23;
         } catch (NoSuchFieldError var73) {
         }

         try {
            var0[SVGParser.SVGAttr.font_weight.ordinal()] = 22;
         } catch (NoSuchFieldError var72) {
         }

         try {
            var0[SVGParser.SVGAttr.fx.ordinal()] = 12;
         } catch (NoSuchFieldError var71) {
         }

         try {
            var0[SVGParser.SVGAttr.fy.ordinal()] = 13;
         } catch (NoSuchFieldError var70) {
         }

         try {
            var0[SVGParser.SVGAttr.gradientTransform.ordinal()] = 24;
         } catch (NoSuchFieldError var69) {
         }

         try {
            var0[SVGParser.SVGAttr.gradientUnits.ordinal()] = 25;
         } catch (NoSuchFieldError var68) {
         }

         try {
            var0[SVGParser.SVGAttr.height.ordinal()] = 26;
         } catch (NoSuchFieldError var67) {
         }

         try {
            var0[SVGParser.SVGAttr.href.ordinal()] = 27;
         } catch (NoSuchFieldError var66) {
         }

         try {
            var0[SVGParser.SVGAttr.id.ordinal()] = 28;
         } catch (NoSuchFieldError var65) {
         }

         try {
            var0[SVGParser.SVGAttr.marker.ordinal()] = 29;
         } catch (NoSuchFieldError var64) {
         }

         try {
            var0[SVGParser.SVGAttr.markerHeight.ordinal()] = 33;
         } catch (NoSuchFieldError var63) {
         }

         try {
            var0[SVGParser.SVGAttr.markerUnits.ordinal()] = 34;
         } catch (NoSuchFieldError var62) {
         }

         try {
            var0[SVGParser.SVGAttr.markerWidth.ordinal()] = 35;
         } catch (NoSuchFieldError var61) {
         }

         try {
            var0[SVGParser.SVGAttr.marker_end.ordinal()] = 32;
         } catch (NoSuchFieldError var60) {
         }

         try {
            var0[SVGParser.SVGAttr.marker_mid.ordinal()] = 31;
         } catch (NoSuchFieldError var59) {
         }

         try {
            var0[SVGParser.SVGAttr.marker_start.ordinal()] = 30;
         } catch (NoSuchFieldError var58) {
         }

         try {
            var0[SVGParser.SVGAttr.mask.ordinal()] = 36;
         } catch (NoSuchFieldError var57) {
         }

         try {
            var0[SVGParser.SVGAttr.maskContentUnits.ordinal()] = 37;
         } catch (NoSuchFieldError var56) {
         }

         try {
            var0[SVGParser.SVGAttr.maskUnits.ordinal()] = 38;
         } catch (NoSuchFieldError var55) {
         }

         try {
            var0[SVGParser.SVGAttr.media.ordinal()] = 39;
         } catch (NoSuchFieldError var54) {
         }

         try {
            var0[SVGParser.SVGAttr.offset.ordinal()] = 40;
         } catch (NoSuchFieldError var53) {
         }

         try {
            var0[SVGParser.SVGAttr.opacity.ordinal()] = 41;
         } catch (NoSuchFieldError var52) {
         }

         try {
            var0[SVGParser.SVGAttr.orient.ordinal()] = 42;
         } catch (NoSuchFieldError var51) {
         }

         try {
            var0[SVGParser.SVGAttr.overflow.ordinal()] = 43;
         } catch (NoSuchFieldError var50) {
         }

         try {
            var0[SVGParser.SVGAttr.pathLength.ordinal()] = 44;
         } catch (NoSuchFieldError var49) {
         }

         try {
            var0[SVGParser.SVGAttr.patternContentUnits.ordinal()] = 45;
         } catch (NoSuchFieldError var48) {
         }

         try {
            var0[SVGParser.SVGAttr.patternTransform.ordinal()] = 46;
         } catch (NoSuchFieldError var47) {
         }

         try {
            var0[SVGParser.SVGAttr.patternUnits.ordinal()] = 47;
         } catch (NoSuchFieldError var46) {
         }

         try {
            var0[SVGParser.SVGAttr.points.ordinal()] = 48;
         } catch (NoSuchFieldError var45) {
         }

         try {
            var0[SVGParser.SVGAttr.preserveAspectRatio.ordinal()] = 49;
         } catch (NoSuchFieldError var44) {
         }

         try {
            var0[SVGParser.SVGAttr.r.ordinal()] = 50;
         } catch (NoSuchFieldError var43) {
         }

         try {
            var0[SVGParser.SVGAttr.refX.ordinal()] = 51;
         } catch (NoSuchFieldError var42) {
         }

         try {
            var0[SVGParser.SVGAttr.refY.ordinal()] = 52;
         } catch (NoSuchFieldError var41) {
         }

         try {
            var0[SVGParser.SVGAttr.requiredExtensions.ordinal()] = 54;
         } catch (NoSuchFieldError var40) {
         }

         try {
            var0[SVGParser.SVGAttr.requiredFeatures.ordinal()] = 53;
         } catch (NoSuchFieldError var39) {
         }

         try {
            var0[SVGParser.SVGAttr.requiredFonts.ordinal()] = 56;
         } catch (NoSuchFieldError var38) {
         }

         try {
            var0[SVGParser.SVGAttr.requiredFormats.ordinal()] = 55;
         } catch (NoSuchFieldError var37) {
         }

         try {
            var0[SVGParser.SVGAttr.rx.ordinal()] = 57;
         } catch (NoSuchFieldError var36) {
         }

         try {
            var0[SVGParser.SVGAttr.ry.ordinal()] = 58;
         } catch (NoSuchFieldError var35) {
         }

         try {
            var0[SVGParser.SVGAttr.solid_color.ordinal()] = 59;
         } catch (NoSuchFieldError var34) {
         }

         try {
            var0[SVGParser.SVGAttr.solid_opacity.ordinal()] = 60;
         } catch (NoSuchFieldError var33) {
         }

         try {
            var0[SVGParser.SVGAttr.spreadMethod.ordinal()] = 61;
         } catch (NoSuchFieldError var32) {
         }

         try {
            var0[SVGParser.SVGAttr.startOffset.ordinal()] = 62;
         } catch (NoSuchFieldError var31) {
         }

         try {
            var0[SVGParser.SVGAttr.stop_color.ordinal()] = 63;
         } catch (NoSuchFieldError var30) {
         }

         try {
            var0[SVGParser.SVGAttr.stop_opacity.ordinal()] = 64;
         } catch (NoSuchFieldError var29) {
         }

         try {
            var0[SVGParser.SVGAttr.stroke.ordinal()] = 65;
         } catch (NoSuchFieldError var28) {
         }

         try {
            var0[SVGParser.SVGAttr.stroke_dasharray.ordinal()] = 66;
         } catch (NoSuchFieldError var27) {
         }

         try {
            var0[SVGParser.SVGAttr.stroke_dashoffset.ordinal()] = 67;
         } catch (NoSuchFieldError var26) {
         }

         try {
            var0[SVGParser.SVGAttr.stroke_linecap.ordinal()] = 68;
         } catch (NoSuchFieldError var25) {
         }

         try {
            var0[SVGParser.SVGAttr.stroke_linejoin.ordinal()] = 69;
         } catch (NoSuchFieldError var24) {
         }

         try {
            var0[SVGParser.SVGAttr.stroke_miterlimit.ordinal()] = 70;
         } catch (NoSuchFieldError var23) {
         }

         try {
            var0[SVGParser.SVGAttr.stroke_opacity.ordinal()] = 71;
         } catch (NoSuchFieldError var22) {
         }

         try {
            var0[SVGParser.SVGAttr.stroke_width.ordinal()] = 72;
         } catch (NoSuchFieldError var21) {
         }

         try {
            var0[SVGParser.SVGAttr.style.ordinal()] = 73;
         } catch (NoSuchFieldError var20) {
         }

         try {
            var0[SVGParser.SVGAttr.systemLanguage.ordinal()] = 74;
         } catch (NoSuchFieldError var19) {
         }

         try {
            var0[SVGParser.SVGAttr.text_anchor.ordinal()] = 75;
         } catch (NoSuchFieldError var18) {
         }

         try {
            var0[SVGParser.SVGAttr.text_decoration.ordinal()] = 76;
         } catch (NoSuchFieldError var17) {
         }

         try {
            var0[SVGParser.SVGAttr.transform.ordinal()] = 77;
         } catch (NoSuchFieldError var16) {
         }

         try {
            var0[SVGParser.SVGAttr.type.ordinal()] = 78;
         } catch (NoSuchFieldError var15) {
         }

         try {
            var0[SVGParser.SVGAttr.vector_effect.ordinal()] = 79;
         } catch (NoSuchFieldError var14) {
         }

         try {
            var0[SVGParser.SVGAttr.version.ordinal()] = 80;
         } catch (NoSuchFieldError var13) {
         }

         try {
            var0[SVGParser.SVGAttr.viewBox.ordinal()] = 81;
         } catch (NoSuchFieldError var12) {
         }

         try {
            var0[SVGParser.SVGAttr.viewport_fill.ordinal()] = 89;
         } catch (NoSuchFieldError var11) {
         }

         try {
            var0[SVGParser.SVGAttr.viewport_fill_opacity.ordinal()] = 90;
         } catch (NoSuchFieldError var10) {
         }

         try {
            var0[SVGParser.SVGAttr.visibility.ordinal()] = 91;
         } catch (NoSuchFieldError var9) {
         }

         try {
            var0[SVGParser.SVGAttr.width.ordinal()] = 82;
         } catch (NoSuchFieldError var8) {
         }

         try {
            var0[SVGParser.SVGAttr.x.ordinal()] = 83;
         } catch (NoSuchFieldError var7) {
         }

         try {
            var0[SVGParser.SVGAttr.x1.ordinal()] = 85;
         } catch (NoSuchFieldError var6) {
         }

         try {
            var0[SVGParser.SVGAttr.x2.ordinal()] = 87;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[SVGParser.SVGAttr.y.ordinal()] = 84;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[SVGParser.SVGAttr.y1.ordinal()] = 86;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[SVGParser.SVGAttr.y2.ordinal()] = 88;
         } catch (NoSuchFieldError var2) {
         }

         $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr = var0;
         return var0;
      }
   }

   static {
      colourKeywords.put("aliceblue", 15792383);
      colourKeywords.put("antiquewhite", 16444375);
      HashMap var1 = colourKeywords;
      Integer var0 = 65535;
      var1.put("aqua", var0);
      colourKeywords.put("aquamarine", 8388564);
      colourKeywords.put("azure", 15794175);
      colourKeywords.put("beige", 16119260);
      colourKeywords.put("bisque", 16770244);
      colourKeywords.put("black", 0);
      colourKeywords.put("blanchedalmond", 16772045);
      colourKeywords.put("blue", 255);
      colourKeywords.put("blueviolet", 9055202);
      colourKeywords.put("brown", 10824234);
      colourKeywords.put("burlywood", 14596231);
      colourKeywords.put("cadetblue", 6266528);
      colourKeywords.put("chartreuse", 8388352);
      colourKeywords.put("chocolate", 13789470);
      colourKeywords.put("coral", 16744272);
      colourKeywords.put("cornflowerblue", 6591981);
      colourKeywords.put("cornsilk", 16775388);
      colourKeywords.put("crimson", 14423100);
      colourKeywords.put("cyan", var0);
      colourKeywords.put("darkblue", 139);
      colourKeywords.put("darkcyan", 35723);
      colourKeywords.put("darkgoldenrod", 12092939);
      HashMap var3 = colourKeywords;
      Integer var4 = 11119017;
      var3.put("darkgray", var4);
      colourKeywords.put("darkgreen", 25600);
      colourKeywords.put("darkgrey", var4);
      colourKeywords.put("darkkhaki", 12433259);
      colourKeywords.put("darkmagenta", 9109643);
      colourKeywords.put("darkolivegreen", 5597999);
      colourKeywords.put("darkorange", 16747520);
      colourKeywords.put("darkorchid", 10040012);
      colourKeywords.put("darkred", 9109504);
      colourKeywords.put("darksalmon", 15308410);
      colourKeywords.put("darkseagreen", 9419919);
      colourKeywords.put("darkslateblue", 4734347);
      var3 = colourKeywords;
      var4 = 3100495;
      var3.put("darkslategray", var4);
      colourKeywords.put("darkslategrey", var4);
      colourKeywords.put("darkturquoise", 52945);
      colourKeywords.put("darkviolet", 9699539);
      colourKeywords.put("deeppink", 16716947);
      colourKeywords.put("deepskyblue", 49151);
      var1 = colourKeywords;
      var0 = 6908265;
      var1.put("dimgray", var0);
      colourKeywords.put("dimgrey", var0);
      colourKeywords.put("dodgerblue", 2003199);
      colourKeywords.put("firebrick", 11674146);
      colourKeywords.put("floralwhite", 16775920);
      colourKeywords.put("forestgreen", 2263842);
      var1 = colourKeywords;
      var0 = 16711935;
      var1.put("fuchsia", var0);
      colourKeywords.put("gainsboro", 14474460);
      colourKeywords.put("ghostwhite", 16316671);
      colourKeywords.put("gold", 16766720);
      colourKeywords.put("goldenrod", 14329120);
      var1 = colourKeywords;
      Integer var2 = 8421504;
      var1.put("gray", var2);
      colourKeywords.put("green", 32768);
      colourKeywords.put("greenyellow", 11403055);
      colourKeywords.put("grey", var2);
      colourKeywords.put("honeydew", 15794160);
      colourKeywords.put("hotpink", 16738740);
      colourKeywords.put("indianred", 13458524);
      colourKeywords.put("indigo", 4915330);
      colourKeywords.put("ivory", 16777200);
      colourKeywords.put("khaki", 15787660);
      colourKeywords.put("lavender", 15132410);
      colourKeywords.put("lavenderblush", 16773365);
      colourKeywords.put("lawngreen", 8190976);
      colourKeywords.put("lemonchiffon", 16775885);
      colourKeywords.put("lightblue", 11393254);
      colourKeywords.put("lightcoral", 15761536);
      colourKeywords.put("lightcyan", 14745599);
      colourKeywords.put("lightgoldenrodyellow", 16448210);
      HashMap var5 = colourKeywords;
      var4 = 13882323;
      var5.put("lightgray", var4);
      colourKeywords.put("lightgreen", 9498256);
      colourKeywords.put("lightgrey", var4);
      colourKeywords.put("lightpink", 16758465);
      colourKeywords.put("lightsalmon", 16752762);
      colourKeywords.put("lightseagreen", 2142890);
      colourKeywords.put("lightskyblue", 8900346);
      var1 = colourKeywords;
      var2 = 7833753;
      var1.put("lightslategray", var2);
      colourKeywords.put("lightslategrey", var2);
      colourKeywords.put("lightsteelblue", 11584734);
      colourKeywords.put("lightyellow", 16777184);
      colourKeywords.put("lime", 65280);
      colourKeywords.put("limegreen", 3329330);
      colourKeywords.put("linen", 16445670);
      colourKeywords.put("magenta", var0);
      colourKeywords.put("maroon", 8388608);
      colourKeywords.put("mediumaquamarine", 6737322);
      colourKeywords.put("mediumblue", 205);
      colourKeywords.put("mediumorchid", 12211667);
      colourKeywords.put("mediumpurple", 9662683);
      colourKeywords.put("mediumseagreen", 3978097);
      colourKeywords.put("mediumslateblue", 8087790);
      colourKeywords.put("mediumspringgreen", 64154);
      colourKeywords.put("mediumturquoise", 4772300);
      colourKeywords.put("mediumvioletred", 13047173);
      colourKeywords.put("midnightblue", 1644912);
      colourKeywords.put("mintcream", 16121850);
      colourKeywords.put("mistyrose", 16770273);
      colourKeywords.put("moccasin", 16770229);
      colourKeywords.put("navajowhite", 16768685);
      colourKeywords.put("navy", 128);
      colourKeywords.put("oldlace", 16643558);
      colourKeywords.put("olive", 8421376);
      colourKeywords.put("olivedrab", 7048739);
      colourKeywords.put("orange", 16753920);
      colourKeywords.put("orangered", 16729344);
      colourKeywords.put("orchid", 14315734);
      colourKeywords.put("palegoldenrod", 15657130);
      colourKeywords.put("palegreen", 10025880);
      colourKeywords.put("paleturquoise", 11529966);
      colourKeywords.put("palevioletred", 14381203);
      colourKeywords.put("papayawhip", 16773077);
      colourKeywords.put("peachpuff", 16767673);
      colourKeywords.put("peru", 13468991);
      colourKeywords.put("pink", 16761035);
      colourKeywords.put("plum", 14524637);
      colourKeywords.put("powderblue", 11591910);
      colourKeywords.put("purple", 8388736);
      colourKeywords.put("red", 16711680);
      colourKeywords.put("rosybrown", 12357519);
      colourKeywords.put("royalblue", 4286945);
      colourKeywords.put("saddlebrown", 9127187);
      colourKeywords.put("salmon", 16416882);
      colourKeywords.put("sandybrown", 16032864);
      colourKeywords.put("seagreen", 3050327);
      colourKeywords.put("seashell", 16774638);
      colourKeywords.put("sienna", 10506797);
      colourKeywords.put("silver", 12632256);
      colourKeywords.put("skyblue", 8900331);
      colourKeywords.put("slateblue", 6970061);
      var1 = colourKeywords;
      var0 = 7372944;
      var1.put("slategray", var0);
      colourKeywords.put("slategrey", var0);
      colourKeywords.put("snow", 16775930);
      colourKeywords.put("springgreen", 65407);
      colourKeywords.put("steelblue", 4620980);
      colourKeywords.put("tan", 13808780);
      colourKeywords.put("teal", 32896);
      colourKeywords.put("thistle", 14204888);
      colourKeywords.put("tomato", 16737095);
      colourKeywords.put("turquoise", 4251856);
      colourKeywords.put("violet", 15631086);
      colourKeywords.put("wheat", 16113331);
      colourKeywords.put("white", 16777215);
      colourKeywords.put("whitesmoke", 16119285);
      colourKeywords.put("yellow", 16776960);
      colourKeywords.put("yellowgreen", 10145074);
      fontSizeKeywords.put("xx-small", new SVG.Length(0.694F, SVG.Unit.pt));
      fontSizeKeywords.put("x-small", new SVG.Length(0.833F, SVG.Unit.pt));
      fontSizeKeywords.put("small", new SVG.Length(10.0F, SVG.Unit.pt));
      fontSizeKeywords.put("medium", new SVG.Length(12.0F, SVG.Unit.pt));
      fontSizeKeywords.put("large", new SVG.Length(14.4F, SVG.Unit.pt));
      fontSizeKeywords.put("x-large", new SVG.Length(17.3F, SVG.Unit.pt));
      fontSizeKeywords.put("xx-large", new SVG.Length(20.7F, SVG.Unit.pt));
      fontSizeKeywords.put("smaller", new SVG.Length(83.33F, SVG.Unit.percent));
      fontSizeKeywords.put("larger", new SVG.Length(120.0F, SVG.Unit.percent));
      var1 = fontWeightKeywords;
      var0 = 400;
      var1.put("normal", var0);
      var1 = fontWeightKeywords;
      var2 = 700;
      var1.put("bold", var2);
      fontWeightKeywords.put("bolder", 1);
      fontWeightKeywords.put("lighter", -1);
      fontWeightKeywords.put("100", 100);
      fontWeightKeywords.put("200", 200);
      fontWeightKeywords.put("300", 300);
      fontWeightKeywords.put("400", var0);
      fontWeightKeywords.put("500", 500);
      fontWeightKeywords.put("600", 600);
      fontWeightKeywords.put("700", var2);
      fontWeightKeywords.put("800", 800);
      fontWeightKeywords.put("900", 900);
      fontStyleKeywords.put("normal", SVG.Style.FontStyle.Normal);
      fontStyleKeywords.put("italic", SVG.Style.FontStyle.Italic);
      fontStyleKeywords.put("oblique", SVG.Style.FontStyle.Oblique);
      aspectRatioKeywords.put("none", PreserveAspectRatio.Alignment.None);
      aspectRatioKeywords.put("xMinYMin", PreserveAspectRatio.Alignment.XMinYMin);
      aspectRatioKeywords.put("xMidYMin", PreserveAspectRatio.Alignment.XMidYMin);
      aspectRatioKeywords.put("xMaxYMin", PreserveAspectRatio.Alignment.XMaxYMin);
      aspectRatioKeywords.put("xMinYMid", PreserveAspectRatio.Alignment.XMinYMid);
      aspectRatioKeywords.put("xMidYMid", PreserveAspectRatio.Alignment.XMidYMid);
      aspectRatioKeywords.put("xMaxYMid", PreserveAspectRatio.Alignment.XMaxYMid);
      aspectRatioKeywords.put("xMinYMax", PreserveAspectRatio.Alignment.XMinYMax);
      aspectRatioKeywords.put("xMidYMax", PreserveAspectRatio.Alignment.XMidYMax);
      aspectRatioKeywords.put("xMaxYMax", PreserveAspectRatio.Alignment.XMaxYMax);
      supportedFeatures.add("Structure");
      supportedFeatures.add("BasicStructure");
      supportedFeatures.add("ConditionalProcessing");
      supportedFeatures.add("Image");
      supportedFeatures.add("Style");
      supportedFeatures.add("ViewportAttribute");
      supportedFeatures.add("Shape");
      supportedFeatures.add("BasicText");
      supportedFeatures.add("PaintAttribute");
      supportedFeatures.add("BasicPaintAttribute");
      supportedFeatures.add("OpacityAttribute");
      supportedFeatures.add("BasicGraphicsAttribute");
      supportedFeatures.add("Marker");
      supportedFeatures.add("Gradient");
      supportedFeatures.add("Pattern");
      supportedFeatures.add("Clip");
      supportedFeatures.add("BasicClip");
      supportedFeatures.add("Mask");
      supportedFeatures.add("View");
   }

   private void circle(Attributes var1) throws SAXException {
      this.debug("<circle>");
      if (this.currentElement != null) {
         SVG.Circle var2 = new SVG.Circle();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesCircle(var2, var1);
         this.currentElement.addChild(var2);
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void clipPath(Attributes var1) throws SAXException {
      this.debug("<clipPath>");
      if (this.currentElement != null) {
         SVG.ClipPath var2 = new SVG.ClipPath();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesClipPath(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void debug(String var1, Object... var2) {
   }

   private void defs(Attributes var1) throws SAXException {
      this.debug("<defs>");
      if (this.currentElement != null) {
         SVG.Defs var2 = new SVG.Defs();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void dumpNode(SVG.SvgObject var1, String var2) {
      StringBuilder var3 = new StringBuilder(String.valueOf(var2));
      var3.append(var1);
      Log.d("SVGParser", var3.toString());
      if (var1 instanceof SVG.SvgConditionalContainer) {
         StringBuilder var5 = new StringBuilder(String.valueOf(var2));
         var5.append("  ");
         var2 = var5.toString();
         Iterator var4 = ((SVG.SvgConditionalContainer)var1).children.iterator();

         while(var4.hasNext()) {
            this.dumpNode((SVG.SvgObject)var4.next(), var2);
         }
      }

   }

   private void ellipse(Attributes var1) throws SAXException {
      this.debug("<ellipse>");
      if (this.currentElement != null) {
         SVG.Ellipse var2 = new SVG.Ellipse();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesEllipse(var2, var1);
         this.currentElement.addChild(var2);
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void g(Attributes var1) throws SAXException {
      this.debug("<g>");
      if (this.currentElement != null) {
         SVG.Group var2 = new SVG.Group();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void image(Attributes var1) throws SAXException {
      this.debug("<image>");
      if (this.currentElement != null) {
         SVG.Image var2 = new SVG.Image();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesImage(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void line(Attributes var1) throws SAXException {
      this.debug("<line>");
      if (this.currentElement != null) {
         SVG.Line var2 = new SVG.Line();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesLine(var2, var1);
         this.currentElement.addChild(var2);
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void linearGradient(Attributes var1) throws SAXException {
      this.debug("<linearGradiant>");
      if (this.currentElement != null) {
         SVG.SvgLinearGradient var2 = new SVG.SvgLinearGradient();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesGradient(var2, var1);
         this.parseAttributesLinearGradient(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void marker(Attributes var1) throws SAXException {
      this.debug("<marker>");
      if (this.currentElement != null) {
         SVG.Marker var2 = new SVG.Marker();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesViewBox(var2, var1);
         this.parseAttributesMarker(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void mask(Attributes var1) throws SAXException {
      this.debug("<mask>");
      if (this.currentElement != null) {
         SVG.Mask var2 = new SVG.Mask();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesMask(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void parseAttributesCircle(SVG.Circle var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 7) {
            if (var4 != 8) {
               if (var4 == 50) {
                  var1.r = parseLength(var5);
                  if (var1.r.isNegative()) {
                     throw new SAXException("Invalid <circle> element. r cannot be negative");
                  }
               }
            } else {
               var1.cy = parseLength(var5);
            }
         } else {
            var1.cx = parseLength(var5);
         }
      }

   }

   private void parseAttributesClipPath(SVG.ClipPath var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var4 = var2.getValue(var3).trim();
         if ($SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()] == 4) {
            if ("objectBoundingBox".equals(var4)) {
               var1.clipPathUnitsAreUser = false;
            } else {
               if (!"userSpaceOnUse".equals(var4)) {
                  throw new SAXException("Invalid value for attribute clipPathUnits");
               }

               var1.clipPathUnitsAreUser = true;
            }
         }
      }

   }

   private void parseAttributesConditional(SVG.SvgConditional var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 74) {
            switch (var4) {
               case 53:
                  var1.setRequiredFeatures(parseRequiredFeatures(var5));
                  break;
               case 54:
                  var1.setRequiredExtensions(var5);
                  break;
               case 55:
                  var1.setRequiredFormats(parseRequiredFormats(var5));
                  break;
               case 56:
                  List var7 = parseFontFamily(var5);
                  HashSet var6 = new HashSet;
                  if (var7 != null) {
                     var6.<init>(var7);
                  } else {
                     var6.<init>(0);
                  }

                  var1.setRequiredFonts(var6);
            }
         } else {
            var1.setSystemLanguage(parseSystemLanguage(var5));
         }
      }

   }

   private void parseAttributesCore(SVG.SvgElementBase var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var4 = var2.getQName(var3);
         if (var4.equals("id") || var4.equals("xml:id")) {
            var1.id = var2.getValue(var3).trim();
            break;
         }

         if (var4.equals("xml:space")) {
            String var6 = var2.getValue(var3).trim();
            if ("default".equals(var6)) {
               var1.spacePreserve = Boolean.FALSE;
            } else {
               if (!"preserve".equals(var6)) {
                  StringBuilder var5 = new StringBuilder("Invalid value for \"xml:space\" attribute: ");
                  var5.append(var6);
                  throw new SAXException(var5.toString());
               }

               var1.spacePreserve = Boolean.TRUE;
            }
            break;
         }
      }

   }

   private void parseAttributesEllipse(SVG.Ellipse var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 7) {
            if (var4 != 8) {
               if (var4 != 57) {
                  if (var4 == 58) {
                     var1.ry = parseLength(var5);
                     if (var1.ry.isNegative()) {
                        throw new SAXException("Invalid <ellipse> element. ry cannot be negative");
                     }
                  }
               } else {
                  var1.rx = parseLength(var5);
                  if (var1.rx.isNegative()) {
                     throw new SAXException("Invalid <ellipse> element. rx cannot be negative");
                  }
               }
            } else {
               var1.cy = parseLength(var5);
            }
         } else {
            var1.cx = parseLength(var5);
         }
      }

   }

   private void parseAttributesGradient(SVG.GradientElement var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 24) {
            if (var4 != 25) {
               if (var4 != 27) {
                  if (var4 == 61) {
                     try {
                        var1.spreadMethod = SVG.GradientSpread.valueOf(var5);
                     } catch (IllegalArgumentException var6) {
                        StringBuilder var7 = new StringBuilder("Invalid spreadMethod attribute. \"");
                        var7.append(var5);
                        var7.append("\" is not a valid value.");
                        throw new SAXException(var7.toString());
                     }
                  }
               } else if ("http://www.w3.org/1999/xlink".equals(var2.getURI(var3))) {
                  var1.href = var5;
               }
            } else if ("objectBoundingBox".equals(var5)) {
               var1.gradientUnitsAreUser = false;
            } else {
               if (!"userSpaceOnUse".equals(var5)) {
                  throw new SAXException("Invalid value for attribute gradientUnits");
               }

               var1.gradientUnitsAreUser = true;
            }
         } else {
            var1.gradientTransform = this.parseTransformList(var5);
         }
      }

   }

   private void parseAttributesImage(SVG.Image var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 26) {
            if (var4 != 27) {
               if (var4 != 49) {
                  switch (var4) {
                     case 82:
                        var1.width = parseLength(var5);
                        if (var1.width.isNegative()) {
                           throw new SAXException("Invalid <use> element. width cannot be negative");
                        }
                        break;
                     case 83:
                        var1.x = parseLength(var5);
                        break;
                     case 84:
                        var1.y = parseLength(var5);
                  }
               } else {
                  parsePreserveAspectRatio(var1, var5);
               }
            } else if ("http://www.w3.org/1999/xlink".equals(var2.getURI(var3))) {
               var1.href = var5;
            }
         } else {
            var1.height = parseLength(var5);
            if (var1.height.isNegative()) {
               throw new SAXException("Invalid <use> element. height cannot be negative");
            }
         }
      }

   }

   private void parseAttributesLine(SVG.Line var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var4 = var2.getValue(var3).trim();
         switch ($SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()]) {
            case 85:
               var1.x1 = parseLength(var4);
               break;
            case 86:
               var1.y1 = parseLength(var4);
               break;
            case 87:
               var1.x2 = parseLength(var4);
               break;
            case 88:
               var1.y2 = parseLength(var4);
         }
      }

   }

   private void parseAttributesLinearGradient(SVG.SvgLinearGradient var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var4 = var2.getValue(var3).trim();
         switch ($SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()]) {
            case 85:
               var1.x1 = parseLength(var4);
               break;
            case 86:
               var1.y1 = parseLength(var4);
               break;
            case 87:
               var1.x2 = parseLength(var4);
               break;
            case 88:
               var1.y2 = parseLength(var4);
         }
      }

   }

   private void parseAttributesMarker(SVG.Marker var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 42) {
            if (var4 != 51) {
               if (var4 != 52) {
                  switch (var4) {
                     case 33:
                        var1.markerHeight = parseLength(var5);
                        if (var1.markerHeight.isNegative()) {
                           throw new SAXException("Invalid <marker> element. markerHeight cannot be negative");
                        }
                        break;
                     case 34:
                        if ("strokeWidth".equals(var5)) {
                           var1.markerUnitsAreUser = false;
                        } else {
                           if (!"userSpaceOnUse".equals(var5)) {
                              throw new SAXException("Invalid value for attribute markerUnits");
                           }

                           var1.markerUnitsAreUser = true;
                        }
                        break;
                     case 35:
                        var1.markerWidth = parseLength(var5);
                        if (var1.markerWidth.isNegative()) {
                           throw new SAXException("Invalid <marker> element. markerWidth cannot be negative");
                        }
                  }
               } else {
                  var1.refY = parseLength(var5);
               }
            } else {
               var1.refX = parseLength(var5);
            }
         } else if ("auto".equals(var5)) {
            var1.orient = Float.NaN;
         } else {
            var1.orient = parseFloat(var5);
         }
      }

   }

   private void parseAttributesMask(SVG.Mask var1, Attributes var2) throws SAXException {
      int var3 = 0;

      for(Boolean var6 = false; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 26) {
            if (var4 != 37) {
               if (var4 != 38) {
                  switch (var4) {
                     case 82:
                        var1.width = parseLength(var5);
                        if (var1.width.isNegative()) {
                           throw new SAXException("Invalid <mask> element. width cannot be negative");
                        }
                        break;
                     case 83:
                        var1.x = parseLength(var5);
                        break;
                     case 84:
                        var1.y = parseLength(var5);
                  }
               } else if ("objectBoundingBox".equals(var5)) {
                  var1.maskUnitsAreUser = var6;
               } else {
                  if (!"userSpaceOnUse".equals(var5)) {
                     throw new SAXException("Invalid value for attribute maskUnits");
                  }

                  var1.maskUnitsAreUser = true;
               }
            } else if ("objectBoundingBox".equals(var5)) {
               var1.maskContentUnitsAreUser = var6;
            } else {
               if (!"userSpaceOnUse".equals(var5)) {
                  throw new SAXException("Invalid value for attribute maskContentUnits");
               }

               var1.maskContentUnitsAreUser = true;
            }
         } else {
            var1.height = parseLength(var5);
            if (var1.height.isNegative()) {
               throw new SAXException("Invalid <mask> element. height cannot be negative");
            }
         }
      }

   }

   private void parseAttributesPath(SVG.Path var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 14) {
            if (var4 == 44) {
               var1.pathLength = parseFloat(var5);
               if (var1.pathLength < 0.0F) {
                  throw new SAXException("Invalid <path> element. pathLength cannot be negative");
               }
            }
         } else {
            var1.d = parsePath(var5);
         }
      }

   }

   private void parseAttributesPattern(SVG.Pattern var1, Attributes var2) throws SAXException {
      int var3 = 0;

      for(Boolean var5 = false; var3 < var2.getLength(); ++var3) {
         String var6 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 26) {
            if (var4 != 27) {
               switch (var4) {
                  case 45:
                     if ("objectBoundingBox".equals(var6)) {
                        var1.patternContentUnitsAreUser = var5;
                     } else {
                        if (!"userSpaceOnUse".equals(var6)) {
                           throw new SAXException("Invalid value for attribute patternContentUnits");
                        }

                        var1.patternContentUnitsAreUser = true;
                     }
                     break;
                  case 46:
                     var1.patternTransform = this.parseTransformList(var6);
                     break;
                  case 47:
                     if ("objectBoundingBox".equals(var6)) {
                        var1.patternUnitsAreUser = var5;
                     } else {
                        if (!"userSpaceOnUse".equals(var6)) {
                           throw new SAXException("Invalid value for attribute patternUnits");
                        }

                        var1.patternUnitsAreUser = true;
                     }
                     break;
                  default:
                     switch (var4) {
                        case 82:
                           var1.width = parseLength(var6);
                           if (var1.width.isNegative()) {
                              throw new SAXException("Invalid <pattern> element. width cannot be negative");
                           }
                           break;
                        case 83:
                           var1.x = parseLength(var6);
                           break;
                        case 84:
                           var1.y = parseLength(var6);
                     }
               }
            } else if ("http://www.w3.org/1999/xlink".equals(var2.getURI(var3))) {
               var1.href = var6;
            }
         } else {
            var1.height = parseLength(var6);
            if (var1.height.isNegative()) {
               throw new SAXException("Invalid <pattern> element. height cannot be negative");
            }
         }
      }

   }

   private void parseAttributesPolyLine(SVG.PolyLine var1, Attributes var2, String var3) throws SAXException {
      for(int var4 = 0; var4 < var2.getLength(); ++var4) {
         if (SVGParser.SVGAttr.fromString(var2.getLocalName(var4)) == SVGParser.SVGAttr.points) {
            TextScanner var6 = new TextScanner(var2.getValue(var4));
            ArrayList var7 = new ArrayList();
            var6.skipWhitespace();

            while(!var6.empty()) {
               Float var9 = var6.nextFloat();
               StringBuilder var10;
               if (var9 == null) {
                  var10 = new StringBuilder("Invalid <");
                  var10.append(var3);
                  var10.append("> points attribute. Non-coordinate content found in list.");
                  throw new SAXException(var10.toString());
               }

               var6.skipCommaWhitespace();
               Float var8 = var6.nextFloat();
               if (var8 == null) {
                  var10 = new StringBuilder("Invalid <");
                  var10.append(var3);
                  var10.append("> points attribute. There should be an even number of coordinates.");
                  throw new SAXException(var10.toString());
               }

               var6.skipCommaWhitespace();
               var7.add(var9);
               var7.add(var8);
            }

            var1.points = new float[var7.size()];
            Iterator var11 = var7.iterator();

            for(int var5 = 0; var11.hasNext(); ++var5) {
               Float var12 = (Float)var11.next();
               var1.points[var5] = var12;
            }
         }
      }

   }

   private void parseAttributesRadialGradient(SVG.SvgRadialGradient var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 7) {
            if (var4 != 8) {
               if (var4 != 12) {
                  if (var4 != 13) {
                     if (var4 == 50) {
                        var1.r = parseLength(var5);
                        if (var1.r.isNegative()) {
                           throw new SAXException("Invalid <radialGradient> element. r cannot be negative");
                        }
                     }
                  } else {
                     var1.fy = parseLength(var5);
                  }
               } else {
                  var1.fx = parseLength(var5);
               }
            } else {
               var1.cy = parseLength(var5);
            }
         } else {
            var1.cx = parseLength(var5);
         }
      }

   }

   private void parseAttributesRect(SVG.Rect var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 26) {
            if (var4 != 57) {
               if (var4 != 58) {
                  switch (var4) {
                     case 82:
                        var1.width = parseLength(var5);
                        if (var1.width.isNegative()) {
                           throw new SAXException("Invalid <rect> element. width cannot be negative");
                        }
                        break;
                     case 83:
                        var1.x = parseLength(var5);
                        break;
                     case 84:
                        var1.y = parseLength(var5);
                  }
               } else {
                  var1.ry = parseLength(var5);
                  if (var1.ry.isNegative()) {
                     throw new SAXException("Invalid <rect> element. ry cannot be negative");
                  }
               }
            } else {
               var1.rx = parseLength(var5);
               if (var1.rx.isNegative()) {
                  throw new SAXException("Invalid <rect> element. rx cannot be negative");
               }
            }
         } else {
            var1.height = parseLength(var5);
            if (var1.height.isNegative()) {
               throw new SAXException("Invalid <rect> element. height cannot be negative");
            }
         }
      }

   }

   private void parseAttributesSVG(SVG.Svg var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 26) {
            if (var4 != 80) {
               switch (var4) {
                  case 82:
                     var1.width = parseLength(var5);
                     if (var1.width.isNegative()) {
                        throw new SAXException("Invalid <svg> element. width cannot be negative");
                     }
                     break;
                  case 83:
                     var1.x = parseLength(var5);
                     break;
                  case 84:
                     var1.y = parseLength(var5);
               }
            } else {
               var1.version = var5;
            }
         } else {
            var1.height = parseLength(var5);
            if (var1.height.isNegative()) {
               throw new SAXException("Invalid <svg> element. height cannot be negative");
            }
         }
      }

   }

   private void parseAttributesStop(SVG.Stop var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var4 = var2.getValue(var3).trim();
         if ($SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()] == 40) {
            var1.offset = this.parseGradiantOffset(var4);
         }
      }

   }

   private void parseAttributesStyle(SVG.SvgElementBase var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         if (var5.length() != 0) {
            int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
            if (var4 != 1) {
               if (var4 != 73) {
                  if (var1.baseStyle == null) {
                     var1.baseStyle = new SVG.Style();
                  }

                  processStyleProperty(var1.baseStyle, var2.getLocalName(var3), var2.getValue(var3).trim());
               } else {
                  parseStyle(var1, var5);
               }
            } else {
               var1.classNames = CSSParser.parseClassAttribute(var5);
            }
         }
      }

   }

   private void parseAttributesTRef(SVG.TRef var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var4 = var2.getValue(var3).trim();
         if ($SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()] == 27 && "http://www.w3.org/1999/xlink".equals(var2.getURI(var3))) {
            var1.href = var4;
         }
      }

   }

   private void parseAttributesTextPath(SVG.TextPath var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 27) {
            if (var4 == 62) {
               var1.startOffset = parseLength(var5);
            }
         } else if ("http://www.w3.org/1999/xlink".equals(var2.getURI(var3))) {
            var1.href = var5;
         }
      }

   }

   private void parseAttributesTextPosition(SVG.TextPositionedContainer var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 10) {
            if (var4 != 11) {
               if (var4 != 83) {
                  if (var4 == 84) {
                     var1.y = parseLengthList(var5);
                  }
               } else {
                  var1.x = parseLengthList(var5);
               }
            } else {
               var1.dy = parseLengthList(var5);
            }
         } else {
            var1.dx = parseLengthList(var5);
         }
      }

   }

   private void parseAttributesTransform(SVG.HasTransform var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         if (SVGParser.SVGAttr.fromString(var2.getLocalName(var3)) == SVGParser.SVGAttr.transform) {
            var1.setTransform(this.parseTransformList(var2.getValue(var3)));
         }
      }

   }

   private void parseAttributesUse(SVG.Use var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 26) {
            if (var4 != 27) {
               switch (var4) {
                  case 82:
                     var1.width = parseLength(var5);
                     if (var1.width.isNegative()) {
                        throw new SAXException("Invalid <use> element. width cannot be negative");
                     }
                     break;
                  case 83:
                     var1.x = parseLength(var5);
                     break;
                  case 84:
                     var1.y = parseLength(var5);
               }
            } else if ("http://www.w3.org/1999/xlink".equals(var2.getURI(var3))) {
               var1.href = var5;
            }
         } else {
            var1.height = parseLength(var5);
            if (var1.height.isNegative()) {
               throw new SAXException("Invalid <use> element. height cannot be negative");
            }
         }
      }

   }

   private void parseAttributesViewBox(SVG.SvgViewBoxContainer var1, Attributes var2) throws SAXException {
      for(int var3 = 0; var3 < var2.getLength(); ++var3) {
         String var5 = var2.getValue(var3).trim();
         int var4 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var2.getLocalName(var3)).ordinal()];
         if (var4 != 49) {
            if (var4 == 81) {
               var1.viewBox = parseViewBox(var5);
            }
         } else {
            parsePreserveAspectRatio(var1, var5);
         }
      }

   }

   private void parseCSSStyleSheet(String var1) throws SAXException {
      CSSParser var2 = new CSSParser(CSSParser.MediaType.screen);
      this.svgDocument.addCSSRules(var2.parse(var1));
   }

   private static SVG.CSSClipRect parseClip(String var0) throws SAXException {
      if ("auto".equals(var0)) {
         return null;
      } else if (var0.toLowerCase(Locale.US).startsWith("rect(")) {
         TextScanner var1 = new TextScanner(var0.substring(5));
         var1.skipWhitespace();
         SVG.Length var2 = parseLengthOrAuto(var1);
         var1.skipCommaWhitespace();
         SVG.Length var4 = parseLengthOrAuto(var1);
         var1.skipCommaWhitespace();
         SVG.Length var3 = parseLengthOrAuto(var1);
         var1.skipCommaWhitespace();
         SVG.Length var5 = parseLengthOrAuto(var1);
         var1.skipWhitespace();
         if (var1.consume(')')) {
            return new SVG.CSSClipRect(var2, var4, var3, var5);
         } else {
            StringBuilder var6 = new StringBuilder("Bad rect() clip definition: ");
            var6.append(var0);
            throw new SAXException(var6.toString());
         }
      } else {
         throw new SAXException("Invalid clip attribute shape. Only rect() is supported.");
      }
   }

   private static SVG.Colour parseColour(String var0) throws SAXException {
      int var1;
      int var2;
      int var3;
      StringBuilder var10;
      if (var0.charAt(0) == '#') {
         label53: {
            boolean var10001;
            try {
               if (var0.length() == 7) {
                  return new SVG.Colour(Integer.parseInt(var0.substring(1), 16));
               }
            } catch (NumberFormatException var9) {
               var10001 = false;
               break label53;
            }

            label44: {
               try {
                  if (var0.length() == 4) {
                     var3 = Integer.parseInt(var0.substring(1), 16);
                     break label44;
                  }
               } catch (NumberFormatException var8) {
                  var10001 = false;
                  break label53;
               }

               try {
                  StringBuilder var5 = new StringBuilder("Bad hex colour value: ");
                  var5.append(var0);
                  SAXException var11 = new SAXException(var5.toString());
                  throw var11;
               } catch (NumberFormatException var7) {
                  var10001 = false;
                  break label53;
               }
            }

            var1 = var3 & 3840;
            var2 = var3 & 240;
            var3 &= 15;

            try {
               return new SVG.Colour(var3 | var1 << 12 | var1 << 16 | var2 << 8 | var2 << 4 | var3 << 4);
            } catch (NumberFormatException var6) {
               var10001 = false;
            }
         }

         var10 = new StringBuilder("Bad colour value: ");
         var10.append(var0);
         throw new SAXException(var10.toString());
      } else if (var0.toLowerCase(Locale.US).startsWith("rgb(")) {
         TextScanner var4 = new TextScanner(var0.substring(4));
         var4.skipWhitespace();
         var1 = parseColourComponent(var4);
         var4.skipCommaWhitespace();
         var2 = parseColourComponent(var4);
         var4.skipCommaWhitespace();
         var3 = parseColourComponent(var4);
         var4.skipWhitespace();
         if (var4.consume(')')) {
            return new SVG.Colour(var1 << 16 | var2 << 8 | var3);
         } else {
            var10 = new StringBuilder("Bad rgb() colour value: ");
            var10.append(var0);
            throw new SAXException(var10.toString());
         }
      } else {
         return parseColourKeyword(var0);
      }
   }

   private static int parseColourComponent(TextScanner var0) throws SAXException {
      float var2 = var0.nextFloat();
      float var1 = var2;
      if (var0.consume('%')) {
         var1 = var2 * 256.0F / 100.0F;
      }

      int var3;
      if (var1 < 0.0F) {
         var3 = 0;
      } else if (var1 > 255.0F) {
         var3 = 255;
      } else {
         var3 = (int)var1;
      }

      return var3;
   }

   private static SVG.Colour parseColourKeyword(String var0) throws SAXException {
      Integer var1 = (Integer)colourKeywords.get(var0.toLowerCase(Locale.US));
      if (var1 != null) {
         return new SVG.Colour(var1);
      } else {
         StringBuilder var2 = new StringBuilder("Invalid colour keyword: ");
         var2.append(var0);
         throw new SAXException(var2.toString());
      }
   }

   private static SVG.SvgPaint parseColourSpecifer(String var0) throws SAXException {
      if (var0.equals("none")) {
         return null;
      } else {
         return (SVG.SvgPaint)(var0.equals("currentColor") ? SVG.CurrentColor.getInstance() : parseColour(var0));
      }
   }

   private static SVG.Style.FillRule parseFillRule(String var0) throws SAXException {
      if ("nonzero".equals(var0)) {
         return SVG.Style.FillRule.NonZero;
      } else if ("evenodd".equals(var0)) {
         return SVG.Style.FillRule.EvenOdd;
      } else {
         StringBuilder var1 = new StringBuilder("Invalid fill-rule property: ");
         var1.append(var0);
         throw new SAXException(var1.toString());
      }
   }

   private static float parseFloat(String var0) throws SAXException {
      if (var0.length() != 0) {
         try {
            float var1 = Float.parseFloat(var0);
            return var1;
         } catch (NumberFormatException var4) {
            StringBuilder var3 = new StringBuilder("Invalid float value: ");
            var3.append(var0);
            throw new SAXException(var3.toString(), var4);
         }
      } else {
         throw new SAXException("Invalid float value (empty string)");
      }
   }

   private static void parseFont(SVG.Style var0, String var1) throws SAXException {
      StringBuilder var3 = new StringBuilder(String.valueOf('|'));
      var3.append(var1);
      var3.append('|');
      if ("|caption|icon|menu|message-box|small-caption|status-bar|".indexOf(var3.toString()) == -1) {
         TextScanner var8 = new TextScanner(var1);
         Integer var10 = null;
         SVG.Style.FontStyle var9 = null;
         String var5 = null;

         Integer var6;
         String var7;
         SVG.Style.FontStyle var11;
         while(true) {
            var7 = var8.nextToken('/');
            var8.skipWhitespace();
            if (var7 == null) {
               throw new SAXException("Invalid font style attribute: missing font size and family");
            }

            if (var10 != null && var9 != null) {
               var6 = var10;
               break;
            }

            if (!var7.equals("normal")) {
               Integer var4 = var10;
               if (var10 == null) {
                  var10 = (Integer)fontWeightKeywords.get(var7);
                  var4 = var10;
                  if (var10 != null) {
                     continue;
                  }
               }

               var11 = var9;
               if (var9 == null) {
                  var9 = (SVG.Style.FontStyle)fontStyleKeywords.get(var7);
                  var11 = var9;
                  if (var9 != null) {
                     var10 = var4;
                     continue;
                  }
               }

               var9 = var11;
               var6 = var4;
               if (var5 != null) {
                  break;
               }

               var9 = var11;
               var6 = var4;
               if (!var7.equals("small-caps")) {
                  break;
               }

               var5 = var7;
               var9 = var11;
               var10 = var4;
            }
         }

         SVG.Length var13 = parseFontSize(var7);
         if (var8.consume('/')) {
            var8.skipWhitespace();
            String var12 = var8.nextToken();
            if (var12 == null) {
               throw new SAXException("Invalid font style attribute: missing line-height");
            }

            parseLength(var12);
            var8.skipWhitespace();
         }

         var0.fontFamily = parseFontFamily(var8.restOfText());
         var0.fontSize = var13;
         int var2;
         if (var6 == null) {
            var2 = 400;
         } else {
            var2 = var6;
         }

         var0.fontWeight = var2;
         var11 = var9;
         if (var9 == null) {
            var11 = SVG.Style.FontStyle.Normal;
         }

         var0.fontStyle = var11;
         var0.specifiedFlags |= 122880L;
      }
   }

   private static List<String> parseFontFamily(String var0) throws SAXException {
      TextScanner var3 = new TextScanner(var0);
      ArrayList var4 = null;

      while(true) {
         String var1 = var3.nextQuotedString();
         String var2 = var1;
         if (var1 == null) {
            var2 = var3.nextToken(',');
         }

         if (var2 == null) {
            break;
         }

         ArrayList var5 = var4;
         if (var4 == null) {
            var5 = new ArrayList();
         }

         var5.add(var2);
         var3.skipCommaWhitespace();
         var4 = var5;
         if (var3.empty()) {
            var4 = var5;
            break;
         }
      }

      return var4;
   }

   private static SVG.Length parseFontSize(String var0) throws SAXException {
      SVG.Length var2 = (SVG.Length)fontSizeKeywords.get(var0);
      SVG.Length var1 = var2;
      if (var2 == null) {
         var1 = parseLength(var0);
      }

      return var1;
   }

   private static SVG.Style.FontStyle parseFontStyle(String var0) throws SAXException {
      SVG.Style.FontStyle var1 = (SVG.Style.FontStyle)fontStyleKeywords.get(var0);
      if (var1 != null) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder("Invalid font-style property: ");
         var2.append(var0);
         throw new SAXException(var2.toString());
      }
   }

   private static Integer parseFontWeight(String var0) throws SAXException {
      Integer var1 = (Integer)fontWeightKeywords.get(var0);
      if (var1 != null) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder("Invalid font-weight property: ");
         var2.append(var0);
         throw new SAXException(var2.toString());
      }
   }

   private static String parseFunctionalIRI(String var0, String var1) throws SAXException {
      if (var0.equals("none")) {
         return null;
      } else if (var0.startsWith("url(") && var0.endsWith(")")) {
         return var0.substring(4, var0.length() - 1).trim();
      } else {
         StringBuilder var2 = new StringBuilder("Bad ");
         var2.append(var1);
         var2.append(" attribute. Expected \"none\" or \"url()\" format");
         throw new SAXException(var2.toString());
      }
   }

   private Float parseGradiantOffset(String var1) throws SAXException {
      if (var1.length() != 0) {
         int var5 = var1.length();
         int var7 = var1.length();
         boolean var6 = true;
         if (var1.charAt(var7 - 1) == '%') {
            --var5;
         } else {
            var6 = false;
         }

         float var4;
         try {
            var4 = Float.parseFloat(var1.substring(0, var5));
         } catch (NumberFormatException var10) {
            StringBuilder var8 = new StringBuilder("Invalid offset value in <stop>: ");
            var8.append(var1);
            throw new SAXException(var8.toString(), var10);
         }

         float var3 = 100.0F;
         float var2 = var4;
         if (var6) {
            var2 = var4 / 100.0F;
         }

         if (var2 < 0.0F) {
            var2 = 0.0F;
         } else if (var2 > 100.0F) {
            var2 = var3;
         }

         return var2;
      } else {
         throw new SAXException("Invalid offset value in <stop> (empty string)");
      }
   }

   protected static SVG.Length parseLength(String var0) throws SAXException {
      if (var0.length() != 0) {
         int var3 = var0.length();
         SVG.Unit var5 = SVG.Unit.px;
         char var1 = var0.charAt(var3 - 1);
         int var2;
         SVG.Unit var4;
         if (var1 == '%') {
            var2 = var3 - 1;
            var4 = SVG.Unit.percent;
         } else {
            var2 = var3;
            var4 = var5;
            if (var3 > 2) {
               var2 = var3;
               var4 = var5;
               if (Character.isLetter(var1)) {
                  var2 = var3;
                  var4 = var5;
                  if (Character.isLetter(var0.charAt(var3 - 2))) {
                     var2 = var3 - 2;
                     String var9 = var0.substring(var2);

                     try {
                        var4 = SVG.Unit.valueOf(var9.toLowerCase(Locale.US));
                     } catch (IllegalArgumentException var7) {
                        StringBuilder var10 = new StringBuilder("Invalid length unit specifier: ");
                        var10.append(var0);
                        throw new SAXException(var10.toString());
                     }
                  }
               }
            }
         }

         try {
            SVG.Length var11 = new SVG.Length(Float.parseFloat(var0.substring(0, var2)), var4);
            return var11;
         } catch (NumberFormatException var6) {
            StringBuilder var8 = new StringBuilder("Invalid length value: ");
            var8.append(var0);
            throw new SAXException(var8.toString(), var6);
         }
      } else {
         throw new SAXException("Invalid length value (empty string)");
      }
   }

   private static List<SVG.Length> parseLengthList(String var0) throws SAXException {
      if (var0.length() == 0) {
         throw new SAXException("Invalid length list (empty string)");
      } else {
         ArrayList var2 = new ArrayList(1);
         TextScanner var3 = new TextScanner(var0);
         var3.skipWhitespace();

         while(!var3.empty()) {
            Float var4 = var3.nextFloat();
            if (var4 == null) {
               StringBuilder var6 = new StringBuilder("Invalid length list value: ");
               var6.append(var3.ahead());
               throw new SAXException(var6.toString());
            }

            SVG.Unit var1 = var3.nextUnit();
            SVG.Unit var5 = var1;
            if (var1 == null) {
               var5 = SVG.Unit.px;
            }

            var2.add(new SVG.Length(var4, var5));
            var3.skipCommaWhitespace();
         }

         return var2;
      }
   }

   private static SVG.Length parseLengthOrAuto(TextScanner var0) {
      return var0.consume("auto") ? new SVG.Length(0.0F) : var0.nextLength();
   }

   private static float parseOpacity(String var0) throws SAXException {
      float var2 = parseFloat(var0);
      float var1;
      if (var2 < 0.0F) {
         var1 = 0.0F;
      } else {
         var1 = var2;
         if (var2 > 1.0F) {
            var1 = 1.0F;
         }
      }

      return var1;
   }

   private static Boolean parseOverflow(String var0) throws SAXException {
      if (!"visible".equals(var0) && !"auto".equals(var0)) {
         if (!"hidden".equals(var0) && !"scroll".equals(var0)) {
            StringBuilder var1 = new StringBuilder("Invalid toverflow property: ");
            var1.append(var0);
            throw new SAXException(var1.toString());
         } else {
            return Boolean.FALSE;
         }
      } else {
         return Boolean.TRUE;
      }
   }

   private static SVG.SvgPaint parsePaintSpecifier(String var0, String var1) throws SAXException {
      if (var0.startsWith("url(")) {
         int var2 = var0.indexOf(")");
         if (var2 != -1) {
            String var3 = var0.substring(4, var2).trim();
            var1 = null;
            String var4 = var0.substring(var2 + 1).trim();
            SVG.SvgPaint var6 = var1;
            if (var4.length() > 0) {
               var6 = parseColourSpecifer(var4);
            }

            return new SVG.PaintReference(var3, var6);
         } else {
            StringBuilder var5 = new StringBuilder("Bad ");
            var5.append(var1);
            var5.append(" attribute. Unterminated url() reference");
            throw new SAXException(var5.toString());
         }
      } else {
         return parseColourSpecifer(var0);
      }
   }

   private static SVG.PathDefinition parsePath(String var0) throws SAXException {
      TextScanner var21 = new TextScanner(var0);
      SVG.PathDefinition var20 = new SVG.PathDefinition();
      if (var21.empty()) {
         return var20;
      } else {
         int var7 = var21.nextChar();
         if (var7 != 77 && var7 != 109) {
            return var20;
         } else {
            float var1 = 0.0F;
            float var2 = 0.0F;
            float var3 = 0.0F;
            float var4 = 0.0F;
            float var5 = 0.0F;
            float var6 = 0.0F;

            while(true) {
               label130: {
                  var21.skipWhitespace();
                  byte var8 = 108;
                  Float var9;
                  Float var10;
                  Float var11;
                  Float var12;
                  Float var13;
                  Float var14;
                  Float var15;
                  Float var22;
                  StringBuilder var23;
                  switch (var7) {
                     case 65:
                     case 97:
                        var12 = var21.nextFloat();
                        var14 = var21.checkedNextFloat(var12);
                        var13 = var21.checkedNextFloat(var14);
                        Boolean var24 = var21.checkedNextFlag(var13);
                        Boolean var25 = var21.checkedNextFlag(var24);
                        var11 = var21.checkedNextFloat(var25);
                        var10 = var21.checkedNextFloat(var11);
                        if (var10 == null || var12 < 0.0F || var14 < 0.0F) {
                           var23 = new StringBuilder("Bad path coords for ");
                           var23.append((char)var7);
                           var23.append(" path segment");
                           Log.e("SVGParser", var23.toString());
                           return var20;
                        }

                        var9 = var11;
                        var22 = var10;
                        if (var7 == 97) {
                           var9 = var11 + var1;
                           var22 = var10 + var3;
                        }

                        var20.arcTo(var12, var14, var13, var24, var25, var9, var22);
                        var1 = var9;
                        var3 = var22;
                        var2 = var1;
                        var4 = var3;
                        break label130;
                     case 67:
                     case 99:
                        Float var17 = var21.nextFloat();
                        Float var16 = var21.checkedNextFloat(var17);
                        var15 = var21.checkedNextFloat(var16);
                        var14 = var21.checkedNextFloat(var15);
                        Float var19 = var21.checkedNextFloat(var14);
                        Float var18 = var21.checkedNextFloat(var19);
                        if (var18 == null) {
                           var23 = new StringBuilder("Bad path coords for ");
                           var23.append((char)var7);
                           var23.append(" path segment");
                           Log.e("SVGParser", var23.toString());
                           return var20;
                        }

                        var13 = var17;
                        var12 = var16;
                        var11 = var15;
                        var10 = var14;
                        var9 = var19;
                        var22 = var18;
                        if (var7 == 99) {
                           var9 = var19 + var1;
                           var22 = var18 + var3;
                           var13 = var17 + var1;
                           var12 = var16 + var3;
                           var11 = var15 + var1;
                           var10 = var14 + var3;
                        }

                        var20.cubicTo(var13, var12, var11, var10, var9, var22);
                        var2 = var11;
                        var4 = var10;
                        var1 = var9;
                        var3 = var22;
                        break label130;
                     case 72:
                     case 104:
                        var9 = var21.nextFloat();
                        if (var9 == null) {
                           var23 = new StringBuilder("Bad path coords for ");
                           var23.append((char)var7);
                           var23.append(" path segment");
                           Log.e("SVGParser", var23.toString());
                           return var20;
                        }

                        var22 = var9;
                        if (var7 == 104) {
                           var22 = var9 + var1;
                        }

                        var20.lineTo(var22, var3);
                        var1 = var22;
                        var2 = var1;
                        break label130;
                     case 76:
                     case 108:
                        var11 = var21.nextFloat();
                        var10 = var21.checkedNextFloat(var11);
                        if (var10 == null) {
                           var23 = new StringBuilder("Bad path coords for ");
                           var23.append((char)var7);
                           var23.append(" path segment");
                           Log.e("SVGParser", var23.toString());
                           return var20;
                        }

                        var9 = var11;
                        var22 = var10;
                        if (var7 == 108) {
                           var9 = var11 + var1;
                           var22 = var10 + var3;
                        }

                        var20.lineTo(var9, var22);
                        var1 = var9;
                        var3 = var22;
                        var2 = var1;
                        break;
                     case 77:
                     case 109:
                        var11 = var21.nextFloat();
                        var10 = var21.checkedNextFloat(var11);
                        if (var10 == null) {
                           var23 = new StringBuilder("Bad path coords for ");
                           var23.append((char)var7);
                           var23.append(" path segment");
                           Log.e("SVGParser", var23.toString());
                           return var20;
                        }

                        var9 = var11;
                        var22 = var10;
                        if (var7 == 109) {
                           var9 = var11;
                           var22 = var10;
                           if (!var20.isEmpty()) {
                              var9 = var11 + var1;
                              var22 = var10 + var3;
                           }
                        }

                        var20.moveTo(var9, var22);
                        var1 = var9;
                        var3 = var22;
                        if (var7 == 109) {
                           var7 = var8;
                        } else {
                           var7 = 76;
                        }

                        var2 = var1;
                        var5 = var1;
                        var4 = var3;
                        var6 = var3;
                        break label130;
                     case 81:
                     case 113:
                        var13 = var21.nextFloat();
                        var12 = var21.checkedNextFloat(var13);
                        var15 = var21.checkedNextFloat(var12);
                        var14 = var21.checkedNextFloat(var15);
                        if (var14 == null) {
                           var23 = new StringBuilder("Bad path coords for ");
                           var23.append((char)var7);
                           var23.append(" path segment");
                           Log.e("SVGParser", var23.toString());
                           return var20;
                        }

                        var11 = var13;
                        var10 = var12;
                        var9 = var15;
                        var22 = var14;
                        if (var7 == 113) {
                           var9 = var15 + var1;
                           var22 = var14 + var3;
                           var11 = var13 + var1;
                           var10 = var12 + var3;
                        }

                        var20.quadTo(var11, var10, var9, var22);
                        var2 = var11;
                        var4 = var10;
                        var1 = var9;
                        var3 = var22;
                        break label130;
                     case 83:
                     case 115:
                        var13 = var21.nextFloat();
                        var12 = var21.checkedNextFloat(var13);
                        var15 = var21.checkedNextFloat(var12);
                        var14 = var21.checkedNextFloat(var15);
                        if (var14 == null) {
                           var23 = new StringBuilder("Bad path coords for ");
                           var23.append((char)var7);
                           var23.append(" path segment");
                           Log.e("SVGParser", var23.toString());
                           return var20;
                        }

                        var11 = var13;
                        var10 = var12;
                        var9 = var15;
                        var22 = var14;
                        if (var7 == 115) {
                           var9 = var15 + var1;
                           var22 = var14 + var3;
                           var11 = var13 + var1;
                           var10 = var12 + var3;
                        }

                        var20.cubicTo(Float.valueOf(var1 * 2.0F - var2), Float.valueOf(2.0F * var3 - var4), var11, var10, var9, var22);
                        var2 = var11;
                        var4 = var10;
                        var1 = var9;
                        var3 = var22;
                        break label130;
                     case 84:
                     case 116:
                        var13 = var1 * 2.0F - var2;
                        var12 = 2.0F * var3 - var4;
                        var11 = var21.nextFloat();
                        var10 = var21.checkedNextFloat(var11);
                        if (var10 == null) {
                           var23 = new StringBuilder("Bad path coords for ");
                           var23.append((char)var7);
                           var23.append(" path segment");
                           Log.e("SVGParser", var23.toString());
                           return var20;
                        }

                        var9 = var11;
                        var22 = var10;
                        if (var7 == 116) {
                           var9 = var11 + var1;
                           var22 = var10 + var3;
                        }

                        var20.quadTo(var13, var12, var9, var22);
                        var2 = var13;
                        var4 = var12;
                        var1 = var9;
                        var3 = var22;
                        break label130;
                     case 86:
                     case 118:
                        var9 = var21.nextFloat();
                        if (var9 == null) {
                           var23 = new StringBuilder("Bad path coords for ");
                           var23.append((char)var7);
                           var23.append(" path segment");
                           Log.e("SVGParser", var23.toString());
                           return var20;
                        }

                        var22 = var9;
                        if (var7 == 118) {
                           var22 = var9 + var3;
                        }

                        var20.lineTo(var1, var22);
                        var3 = var22;
                        break;
                     case 90:
                     case 122:
                        var20.close();
                        var1 = var5;
                        var2 = var5;
                        var3 = var6;
                        break;
                     default:
                        return var20;
                  }

                  var4 = var3;
               }

               var21.skipCommaWhitespace();
               if (var21.empty()) {
                  return var20;
               }

               if (var21.hasLetter()) {
                  var7 = var21.nextChar();
               }
            }
         }
      }
   }

   private static void parsePreserveAspectRatio(SVG.SvgPreserveAspectRatioContainer var0, String var1) throws SAXException {
      TextScanner var4 = new TextScanner(var1);
      var4.skipWhitespace();
      String var3 = var4.nextToken();
      String var2 = var3;
      if ("defer".equals(var3)) {
         var4.skipWhitespace();
         var2 = var4.nextToken();
      }

      PreserveAspectRatio.Alignment var7 = (PreserveAspectRatio.Alignment)aspectRatioKeywords.get(var2);
      var4.skipWhitespace();
      PreserveAspectRatio.Scale var6;
      if (!var4.empty()) {
         var3 = var4.nextToken();
         if (var3.equals("meet")) {
            var6 = PreserveAspectRatio.Scale.Meet;
         } else {
            if (!var3.equals("slice")) {
               StringBuilder var5 = new StringBuilder("Invalid preserveAspectRatio definition: ");
               var5.append(var1);
               throw new SAXException(var5.toString());
            }

            var6 = PreserveAspectRatio.Scale.Slice;
         }
      } else {
         var6 = null;
      }

      var0.preserveAspectRatio = new PreserveAspectRatio(var7, var6);
   }

   private static Set<String> parseRequiredFeatures(String var0) throws SAXException {
      TextScanner var1 = new TextScanner(var0);

      HashSet var2;
      for(var2 = new HashSet(); !var1.empty(); var1.skipWhitespace()) {
         var0 = var1.nextToken();
         if (var0.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
            var2.add(var0.substring(35));
         } else {
            var2.add("UNSUPPORTED");
         }
      }

      return var2;
   }

   private static Set<String> parseRequiredFormats(String var0) throws SAXException {
      TextScanner var2 = new TextScanner(var0);
      HashSet var1 = new HashSet();

      while(!var2.empty()) {
         var1.add(var2.nextToken());
         var2.skipWhitespace();
      }

      return var1;
   }

   private static SVG.Length[] parseStrokeDashArray(String var0) throws SAXException {
      TextScanner var2 = new TextScanner(var0);
      var2.skipWhitespace();
      if (var2.empty()) {
         return null;
      } else {
         SVG.Length var4 = var2.nextLength();
         if (var4 == null) {
            return null;
         } else {
            StringBuilder var5;
            if (var4.isNegative()) {
               var5 = new StringBuilder("Invalid stroke-dasharray. Dash segemnts cannot be negative: ");
               var5.append(var0);
               throw new SAXException(var5.toString());
            } else {
               float var1 = var4.floatValue();
               ArrayList var3 = new ArrayList();
               var3.add(var4);

               while(!var2.empty()) {
                  var2.skipCommaWhitespace();
                  var4 = var2.nextLength();
                  if (var4 == null) {
                     var5 = new StringBuilder("Invalid stroke-dasharray. Non-Length content found: ");
                     var5.append(var0);
                     throw new SAXException(var5.toString());
                  }

                  if (var4.isNegative()) {
                     var5 = new StringBuilder("Invalid stroke-dasharray. Dash segemnts cannot be negative: ");
                     var5.append(var0);
                     throw new SAXException(var5.toString());
                  }

                  var3.add(var4);
                  var1 += var4.floatValue();
               }

               return var1 == 0.0F ? null : (SVG.Length[])var3.toArray(new SVG.Length[var3.size()]);
            }
         }
      }
   }

   private static SVG.Style.LineCaps parseStrokeLineCap(String var0) throws SAXException {
      if ("butt".equals(var0)) {
         return SVG.Style.LineCaps.Butt;
      } else if ("round".equals(var0)) {
         return SVG.Style.LineCaps.Round;
      } else if ("square".equals(var0)) {
         return SVG.Style.LineCaps.Square;
      } else {
         StringBuilder var1 = new StringBuilder("Invalid stroke-linecap property: ");
         var1.append(var0);
         throw new SAXException(var1.toString());
      }
   }

   private static SVG.Style.LineJoin parseStrokeLineJoin(String var0) throws SAXException {
      if ("miter".equals(var0)) {
         return SVG.Style.LineJoin.Miter;
      } else if ("round".equals(var0)) {
         return SVG.Style.LineJoin.Round;
      } else if ("bevel".equals(var0)) {
         return SVG.Style.LineJoin.Bevel;
      } else {
         StringBuilder var1 = new StringBuilder("Invalid stroke-linejoin property: ");
         var1.append(var0);
         throw new SAXException(var1.toString());
      }
   }

   private static void parseStyle(SVG.SvgElementBase var0, String var1) throws SAXException {
      TextScanner var2 = new TextScanner(var1.replaceAll("/\\*.*?\\*/", ""));

      while(true) {
         String var3 = var2.nextToken(':');
         var2.skipWhitespace();
         if (!var2.consume(':')) {
            break;
         }

         var2.skipWhitespace();
         var1 = var2.nextToken(';');
         if (var1 == null) {
            break;
         }

         var2.skipWhitespace();
         if (var2.empty() || var2.consume(';')) {
            if (var0.style == null) {
               var0.style = new SVG.Style();
            }

            processStyleProperty(var0.style, var3, var1);
            var2.skipWhitespace();
         }
      }

   }

   private static Set<String> parseSystemLanguage(String var0) throws SAXException {
      TextScanner var3 = new TextScanner(var0);
      HashSet var4 = new HashSet();

      while(!var3.empty()) {
         String var2 = var3.nextToken();
         int var1 = var2.indexOf(45);
         var0 = var2;
         if (var1 != -1) {
            var0 = var2.substring(0, var1);
         }

         var4.add((new Locale(var0, "", "")).getLanguage());
         var3.skipWhitespace();
      }

      return var4;
   }

   private static SVG.Style.TextAnchor parseTextAnchor(String var0) throws SAXException {
      if ("start".equals(var0)) {
         return SVG.Style.TextAnchor.Start;
      } else if ("middle".equals(var0)) {
         return SVG.Style.TextAnchor.Middle;
      } else if ("end".equals(var0)) {
         return SVG.Style.TextAnchor.End;
      } else {
         StringBuilder var1 = new StringBuilder("Invalid text-anchor property: ");
         var1.append(var0);
         throw new SAXException(var1.toString());
      }
   }

   private static SVG.Style.TextDecoration parseTextDecoration(String var0) throws SAXException {
      if ("none".equals(var0)) {
         return SVG.Style.TextDecoration.None;
      } else if ("underline".equals(var0)) {
         return SVG.Style.TextDecoration.Underline;
      } else if ("overline".equals(var0)) {
         return SVG.Style.TextDecoration.Overline;
      } else if ("line-through".equals(var0)) {
         return SVG.Style.TextDecoration.LineThrough;
      } else if ("blink".equals(var0)) {
         return SVG.Style.TextDecoration.Blink;
      } else {
         StringBuilder var1 = new StringBuilder("Invalid text-decoration property: ");
         var1.append(var0);
         throw new SAXException(var1.toString());
      }
   }

   private static SVG.Style.TextDirection parseTextDirection(String var0) throws SAXException {
      if ("ltr".equals(var0)) {
         return SVG.Style.TextDirection.LTR;
      } else if ("rtl".equals(var0)) {
         return SVG.Style.TextDirection.RTL;
      } else {
         StringBuilder var1 = new StringBuilder("Invalid direction property: ");
         var1.append(var0);
         throw new SAXException(var1.toString());
      }
   }

   private Matrix parseTransformList(String var1) throws SAXException {
      Matrix var2 = new Matrix();
      TextScanner var3 = new TextScanner(var1);
      var3.skipWhitespace();

      while(true) {
         if (!var3.empty()) {
            String var4 = var3.nextFunction();
            StringBuilder var12;
            if (var4 == null) {
               var12 = new StringBuilder("Bad transform function encountered in transform list: ");
               var12.append(var1);
               throw new SAXException(var12.toString());
            }

            Float var5;
            Float var6;
            if (var4.equals("matrix")) {
               var3.skipWhitespace();
               Float var7 = var3.nextFloat();
               var3.skipCommaWhitespace();
               Float var9 = var3.nextFloat();
               var3.skipCommaWhitespace();
               Float var8 = var3.nextFloat();
               var3.skipCommaWhitespace();
               var5 = var3.nextFloat();
               var3.skipCommaWhitespace();
               var6 = var3.nextFloat();
               var3.skipCommaWhitespace();
               Float var10 = var3.nextFloat();
               var3.skipWhitespace();
               if (var10 == null || !var3.consume(')')) {
                  var12 = new StringBuilder("Invalid transform list: ");
                  var12.append(var1);
                  throw new SAXException(var12.toString());
               }

               Matrix var13 = new Matrix();
               var13.setValues(new float[]{var7, var8, var6, var9, var5, var10, 0.0F, 0.0F, 1.0F});
               var2.preConcat(var13);
            } else {
               Float var14;
               if (var4.equals("translate")) {
                  var3.skipWhitespace();
                  var14 = var3.nextFloat();
                  var5 = var3.possibleNextFloat();
                  var3.skipWhitespace();
                  if (var14 == null || !var3.consume(')')) {
                     var12 = new StringBuilder("Invalid transform list: ");
                     var12.append(var1);
                     throw new SAXException(var12.toString());
                  }

                  if (var5 == null) {
                     var2.preTranslate(var14, 0.0F);
                  } else {
                     var2.preTranslate(var14, var5);
                  }
               } else if (var4.equals("scale")) {
                  var3.skipWhitespace();
                  var5 = var3.nextFloat();
                  var14 = var3.possibleNextFloat();
                  var3.skipWhitespace();
                  if (var5 == null || !var3.consume(')')) {
                     var12 = new StringBuilder("Invalid transform list: ");
                     var12.append(var1);
                     throw new SAXException(var12.toString());
                  }

                  if (var14 == null) {
                     var2.preScale(var5, var5);
                  } else {
                     var2.preScale(var5, var14);
                  }
               } else if (var4.equals("rotate")) {
                  var3.skipWhitespace();
                  var6 = var3.nextFloat();
                  var5 = var3.possibleNextFloat();
                  var14 = var3.possibleNextFloat();
                  var3.skipWhitespace();
                  if (var6 == null || !var3.consume(')')) {
                     var12 = new StringBuilder("Invalid transform list: ");
                     var12.append(var1);
                     throw new SAXException(var12.toString());
                  }

                  if (var5 == null) {
                     var2.preRotate(var6);
                  } else {
                     if (var14 == null) {
                        var12 = new StringBuilder("Invalid transform list: ");
                        var12.append(var1);
                        throw new SAXException(var12.toString());
                     }

                     var2.preRotate(var6, var5, var14);
                  }
               } else if (var4.equals("skewX")) {
                  var3.skipWhitespace();
                  var14 = var3.nextFloat();
                  var3.skipWhitespace();
                  if (var14 == null || !var3.consume(')')) {
                     var12 = new StringBuilder("Invalid transform list: ");
                     var12.append(var1);
                     throw new SAXException(var12.toString());
                  }

                  var2.preSkew((float)Math.tan(Math.toRadians((double)var14)), 0.0F);
               } else if (var4.equals("skewY")) {
                  var3.skipWhitespace();
                  var14 = var3.nextFloat();
                  var3.skipWhitespace();
                  if (var14 == null || !var3.consume(')')) {
                     var12 = new StringBuilder("Invalid transform list: ");
                     var12.append(var1);
                     throw new SAXException(var12.toString());
                  }

                  var2.preSkew(0.0F, (float)Math.tan(Math.toRadians((double)var14)));
               } else if (var4 != null) {
                  StringBuilder var11 = new StringBuilder("Invalid transform list fn: ");
                  var11.append(var4);
                  var11.append(")");
                  throw new SAXException(var11.toString());
               }
            }

            if (!var3.empty()) {
               var3.skipCommaWhitespace();
               continue;
            }
         }

         return var2;
      }
   }

   private static SVG.Style.VectorEffect parseVectorEffect(String var0) throws SAXException {
      if ("none".equals(var0)) {
         return SVG.Style.VectorEffect.None;
      } else if ("non-scaling-stroke".equals(var0)) {
         return SVG.Style.VectorEffect.NonScalingStroke;
      } else {
         StringBuilder var1 = new StringBuilder("Invalid vector-effect property: ");
         var1.append(var0);
         throw new SAXException(var1.toString());
      }
   }

   private static SVG.Box parseViewBox(String var0) throws SAXException {
      TextScanner var3 = new TextScanner(var0);
      var3.skipWhitespace();
      Float var4 = var3.nextFloat();
      var3.skipCommaWhitespace();
      Float var1 = var3.nextFloat();
      var3.skipCommaWhitespace();
      Float var2 = var3.nextFloat();
      var3.skipCommaWhitespace();
      Float var5 = var3.nextFloat();
      if (var4 != null && var1 != null && var2 != null && var5 != null) {
         if (!(var2 < 0.0F)) {
            if (!(var5 < 0.0F)) {
               return new SVG.Box(var4, var1, var2, var5);
            } else {
               throw new SAXException("Invalid viewBox. height cannot be negative");
            }
         } else {
            throw new SAXException("Invalid viewBox. width cannot be negative");
         }
      } else {
         throw new SAXException("Invalid viewBox definition - should have four numbers");
      }
   }

   private void path(Attributes var1) throws SAXException {
      this.debug("<path>");
      if (this.currentElement != null) {
         SVG.Path var2 = new SVG.Path();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesPath(var2, var1);
         this.currentElement.addChild(var2);
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void pattern(Attributes var1) throws SAXException {
      this.debug("<pattern>");
      if (this.currentElement != null) {
         SVG.Pattern var2 = new SVG.Pattern();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesViewBox(var2, var1);
         this.parseAttributesPattern(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void polygon(Attributes var1) throws SAXException {
      this.debug("<polygon>");
      if (this.currentElement != null) {
         SVG.Polygon var2 = new SVG.Polygon();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesPolyLine(var2, var1, "polygon");
         this.currentElement.addChild(var2);
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void polyline(Attributes var1) throws SAXException {
      this.debug("<polyline>");
      if (this.currentElement != null) {
         SVG.PolyLine var2 = new SVG.PolyLine();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesPolyLine(var2, var1, "polyline");
         this.currentElement.addChild(var2);
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   protected static void processStyleProperty(SVG.Style var0, String var1, String var2) throws SAXException {
      if (var2.length() != 0) {
         if (!var2.equals("inherit")) {
            int var3 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var1).ordinal()];
            if (var3 != 2) {
               if (var3 != 3) {
                  if (var3 != 5) {
                     if (var3 != 6) {
                        if (var3 != 9) {
                           if (var3 != 36) {
                              if (var3 != 41) {
                                 if (var3 != 43) {
                                    if (var3 != 79) {
                                       if (var3 != 59) {
                                          if (var3 != 60) {
                                             if (var3 != 75) {
                                                if (var3 != 76) {
                                                   StringBuilder var4;
                                                   StringBuilder var5;
                                                   switch (var3) {
                                                      case 15:
                                                         if (var2.indexOf(124) < 0) {
                                                            var5 = new StringBuilder(String.valueOf('|'));
                                                            var5.append(var2);
                                                            var5.append('|');
                                                            if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".indexOf(var5.toString()) != -1) {
                                                               var0.display = var2.equals("none") ^ true;
                                                               var0.specifiedFlags |= 16777216L;
                                                               break;
                                                            }
                                                         }

                                                         var4 = new StringBuilder("Invalid value for \"display\" attribute: ");
                                                         var4.append(var2);
                                                         throw new SAXException(var4.toString());
                                                      case 16:
                                                         var0.fill = parsePaintSpecifier(var2, "fill");
                                                         var0.specifiedFlags |= 1L;
                                                         break;
                                                      case 17:
                                                         var0.fillRule = parseFillRule(var2);
                                                         var0.specifiedFlags |= 2L;
                                                         break;
                                                      case 18:
                                                         var0.fillOpacity = parseOpacity(var2);
                                                         var0.specifiedFlags |= 4L;
                                                         break;
                                                      case 19:
                                                         parseFont(var0, var2);
                                                         break;
                                                      case 20:
                                                         var0.fontFamily = parseFontFamily(var2);
                                                         var0.specifiedFlags |= 8192L;
                                                         break;
                                                      case 21:
                                                         var0.fontSize = parseFontSize(var2);
                                                         var0.specifiedFlags |= 16384L;
                                                         break;
                                                      case 22:
                                                         var0.fontWeight = parseFontWeight(var2);
                                                         var0.specifiedFlags |= 32768L;
                                                         break;
                                                      case 23:
                                                         var0.fontStyle = parseFontStyle(var2);
                                                         var0.specifiedFlags |= 65536L;
                                                         break;
                                                      default:
                                                         switch (var3) {
                                                            case 29:
                                                               var0.markerStart = parseFunctionalIRI(var2, var1);
                                                               var0.markerMid = var0.markerStart;
                                                               var0.markerEnd = var0.markerStart;
                                                               var0.specifiedFlags |= 14680064L;
                                                               break;
                                                            case 30:
                                                               var0.markerStart = parseFunctionalIRI(var2, var1);
                                                               var0.specifiedFlags |= 2097152L;
                                                               break;
                                                            case 31:
                                                               var0.markerMid = parseFunctionalIRI(var2, var1);
                                                               var0.specifiedFlags |= 4194304L;
                                                               break;
                                                            case 32:
                                                               var0.markerEnd = parseFunctionalIRI(var2, var1);
                                                               var0.specifiedFlags |= 8388608L;
                                                               break;
                                                            default:
                                                               switch (var3) {
                                                                  case 63:
                                                                     if (var2.equals("currentColor")) {
                                                                        var0.stopColor = SVG.CurrentColor.getInstance();
                                                                     } else {
                                                                        var0.stopColor = parseColour(var2);
                                                                     }

                                                                     var0.specifiedFlags |= 67108864L;
                                                                     break;
                                                                  case 64:
                                                                     var0.stopOpacity = parseOpacity(var2);
                                                                     var0.specifiedFlags |= 134217728L;
                                                                     break;
                                                                  case 65:
                                                                     var0.stroke = parsePaintSpecifier(var2, "stroke");
                                                                     var0.specifiedFlags |= 8L;
                                                                     break;
                                                                  case 66:
                                                                     if ("none".equals(var2)) {
                                                                        var0.strokeDashArray = null;
                                                                     } else {
                                                                        var0.strokeDashArray = parseStrokeDashArray(var2);
                                                                     }

                                                                     var0.specifiedFlags |= 512L;
                                                                     break;
                                                                  case 67:
                                                                     var0.strokeDashOffset = parseLength(var2);
                                                                     var0.specifiedFlags |= 1024L;
                                                                     break;
                                                                  case 68:
                                                                     var0.strokeLineCap = parseStrokeLineCap(var2);
                                                                     var0.specifiedFlags |= 64L;
                                                                     break;
                                                                  case 69:
                                                                     var0.strokeLineJoin = parseStrokeLineJoin(var2);
                                                                     var0.specifiedFlags |= 128L;
                                                                     break;
                                                                  case 70:
                                                                     var0.strokeMiterLimit = parseFloat(var2);
                                                                     var0.specifiedFlags |= 256L;
                                                                     break;
                                                                  case 71:
                                                                     var0.strokeOpacity = parseOpacity(var2);
                                                                     var0.specifiedFlags |= 16L;
                                                                     break;
                                                                  case 72:
                                                                     var0.strokeWidth = parseLength(var2);
                                                                     var0.specifiedFlags |= 32L;
                                                                     break;
                                                                  default:
                                                                     switch (var3) {
                                                                        case 89:
                                                                           if (var2.equals("currentColor")) {
                                                                              var0.viewportFill = SVG.CurrentColor.getInstance();
                                                                           } else {
                                                                              var0.viewportFill = parseColour(var2);
                                                                           }

                                                                           var0.specifiedFlags |= 8589934592L;
                                                                           break;
                                                                        case 90:
                                                                           var0.viewportFillOpacity = parseOpacity(var2);
                                                                           var0.specifiedFlags |= 17179869184L;
                                                                           break;
                                                                        case 91:
                                                                           if (var2.indexOf(124) < 0) {
                                                                              var5 = new StringBuilder(String.valueOf('|'));
                                                                              var5.append(var2);
                                                                              var5.append('|');
                                                                              if ("|visible|hidden|collapse|".indexOf(var5.toString()) != -1) {
                                                                                 var0.visibility = var2.equals("visible");
                                                                                 var0.specifiedFlags |= 33554432L;
                                                                                 return;
                                                                              }
                                                                           }

                                                                           var4 = new StringBuilder("Invalid value for \"visibility\" attribute: ");
                                                                           var4.append(var2);
                                                                           throw new SAXException(var4.toString());
                                                                     }
                                                               }
                                                         }
                                                   }
                                                } else {
                                                   var0.textDecoration = parseTextDecoration(var2);
                                                   var0.specifiedFlags |= 131072L;
                                                }
                                             } else {
                                                var0.textAnchor = parseTextAnchor(var2);
                                                var0.specifiedFlags |= 262144L;
                                             }
                                          } else {
                                             var0.solidOpacity = parseOpacity(var2);
                                             var0.specifiedFlags |= 4294967296L;
                                          }
                                       } else {
                                          if (var2.equals("currentColor")) {
                                             var0.solidColor = SVG.CurrentColor.getInstance();
                                          } else {
                                             var0.solidColor = parseColour(var2);
                                          }

                                          var0.specifiedFlags |= 2147483648L;
                                       }
                                    } else {
                                       var0.vectorEffect = parseVectorEffect(var2);
                                       var0.specifiedFlags |= 34359738368L;
                                    }
                                 } else {
                                    var0.overflow = parseOverflow(var2);
                                    var0.specifiedFlags |= 524288L;
                                 }
                              } else {
                                 var0.opacity = parseOpacity(var2);
                                 var0.specifiedFlags |= 2048L;
                              }
                           } else {
                              var0.mask = parseFunctionalIRI(var2, var1);
                              var0.specifiedFlags |= 1073741824L;
                           }
                        } else {
                           var0.direction = parseTextDirection(var2);
                           var0.specifiedFlags |= 68719476736L;
                        }
                     } else {
                        var0.color = parseColour(var2);
                        var0.specifiedFlags |= 4096L;
                     }
                  } else {
                     var0.clipRule = parseFillRule(var2);
                     var0.specifiedFlags |= 536870912L;
                  }
               } else {
                  var0.clipPath = parseFunctionalIRI(var2, var1);
                  var0.specifiedFlags |= 268435456L;
               }
            } else {
               var0.clip = parseClip(var2);
               var0.specifiedFlags |= 1048576L;
            }

         }
      }
   }

   private void radialGradient(Attributes var1) throws SAXException {
      this.debug("<radialGradient>");
      if (this.currentElement != null) {
         SVG.SvgRadialGradient var2 = new SVG.SvgRadialGradient();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesGradient(var2, var1);
         this.parseAttributesRadialGradient(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void rect(Attributes var1) throws SAXException {
      this.debug("<rect>");
      if (this.currentElement != null) {
         SVG.Rect var2 = new SVG.Rect();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesRect(var2, var1);
         this.currentElement.addChild(var2);
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void solidColor(Attributes var1) throws SAXException {
      this.debug("<solidColor>");
      if (this.currentElement != null) {
         SVG.SolidColor var2 = new SVG.SolidColor();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void stop(Attributes var1) throws SAXException {
      this.debug("<stop>");
      SVG.SvgContainer var2 = this.currentElement;
      if (var2 != null) {
         if (var2 instanceof SVG.GradientElement) {
            SVG.Stop var3 = new SVG.Stop();
            var3.document = this.svgDocument;
            var3.parent = this.currentElement;
            this.parseAttributesCore(var3, var1);
            this.parseAttributesStyle(var3, var1);
            this.parseAttributesStop(var3, var1);
            this.currentElement.addChild(var3);
            this.currentElement = var3;
         } else {
            throw new SAXException("Invalid document. <stop> elements are only valid inside <linearGradiant> or <radialGradient> elements.");
         }
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void style(Attributes var1) throws SAXException {
      int var2 = 0;
      this.debug("<style>");
      if (this.currentElement == null) {
         throw new SAXException("Invalid document. Root element must be <svg>");
      } else {
         String var5 = "all";

         boolean var4;
         for(var4 = true; var2 < var1.getLength(); ++var2) {
            String var6 = var1.getValue(var2).trim();
            int var3 = $SWITCH_TABLE$com$caverock$androidsvg$SVGParser$SVGAttr()[SVGParser.SVGAttr.fromString(var1.getLocalName(var2)).ordinal()];
            if (var3 != 39) {
               if (var3 == 78) {
                  var4 = var6.equals("text/css");
               }
            } else {
               var5 = var6;
            }
         }

         if (var4 && CSSParser.mediaMatches(var5, CSSParser.MediaType.screen)) {
            this.inStyleElement = true;
         } else {
            this.ignoring = true;
            this.ignoreDepth = 1;
         }

      }
   }

   private void svg(Attributes var1) throws SAXException {
      this.debug("<svg>");
      SVG.Svg var2 = new SVG.Svg();
      var2.document = this.svgDocument;
      var2.parent = this.currentElement;
      this.parseAttributesCore(var2, var1);
      this.parseAttributesStyle(var2, var1);
      this.parseAttributesConditional(var2, var1);
      this.parseAttributesViewBox(var2, var1);
      this.parseAttributesSVG(var2, var1);
      SVG.SvgContainer var3 = this.currentElement;
      if (var3 == null) {
         this.svgDocument.setRootElement(var2);
      } else {
         var3.addChild(var2);
      }

      this.currentElement = var2;
   }

   private void symbol(Attributes var1) throws SAXException {
      this.debug("<symbol>");
      if (this.currentElement != null) {
         SVG.Symbol var2 = new SVG.Symbol();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesViewBox(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void text(Attributes var1) throws SAXException {
      this.debug("<text>");
      if (this.currentElement != null) {
         SVG.Text var2 = new SVG.Text();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesTextPosition(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void textPath(Attributes var1) throws SAXException {
      this.debug("<textPath>");
      if (this.currentElement != null) {
         SVG.TextPath var2 = new SVG.TextPath();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesTextPath(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
         if (var2.parent instanceof SVG.TextRoot) {
            var2.setTextRoot((SVG.TextRoot)var2.parent);
         } else {
            var2.setTextRoot(((SVG.TextChild)var2.parent).getTextRoot());
         }

      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void tref(Attributes var1) throws SAXException {
      this.debug("<tref>");
      SVG.SvgContainer var2 = this.currentElement;
      if (var2 != null) {
         if (var2 instanceof SVG.TextContainer) {
            SVG.TRef var3 = new SVG.TRef();
            var3.document = this.svgDocument;
            var3.parent = this.currentElement;
            this.parseAttributesCore(var3, var1);
            this.parseAttributesStyle(var3, var1);
            this.parseAttributesConditional(var3, var1);
            this.parseAttributesTRef(var3, var1);
            this.currentElement.addChild(var3);
            if (var3.parent instanceof SVG.TextRoot) {
               var3.setTextRoot((SVG.TextRoot)var3.parent);
            } else {
               var3.setTextRoot(((SVG.TextChild)var3.parent).getTextRoot());
            }

         } else {
            throw new SAXException("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
         }
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void tspan(Attributes var1) throws SAXException {
      this.debug("<tspan>");
      SVG.SvgContainer var2 = this.currentElement;
      if (var2 != null) {
         if (var2 instanceof SVG.TextContainer) {
            SVG.TSpan var3 = new SVG.TSpan();
            var3.document = this.svgDocument;
            var3.parent = this.currentElement;
            this.parseAttributesCore(var3, var1);
            this.parseAttributesStyle(var3, var1);
            this.parseAttributesConditional(var3, var1);
            this.parseAttributesTextPosition(var3, var1);
            this.currentElement.addChild(var3);
            this.currentElement = var3;
            if (var3.parent instanceof SVG.TextRoot) {
               var3.setTextRoot((SVG.TextRoot)var3.parent);
            } else {
               var3.setTextRoot(((SVG.TextChild)var3.parent).getTextRoot());
            }

         } else {
            throw new SAXException("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
         }
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void use(Attributes var1) throws SAXException {
      this.debug("<use>");
      if (this.currentElement != null) {
         SVG.Use var2 = new SVG.Use();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesUse(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void view(Attributes var1) throws SAXException {
      this.debug("<view>");
      if (this.currentElement != null) {
         SVG.View var2 = new SVG.View();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.parseAttributesViewBox(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   private void zwitch(Attributes var1) throws SAXException {
      this.debug("<switch>");
      if (this.currentElement != null) {
         SVG.Switch var2 = new SVG.Switch();
         var2.document = this.svgDocument;
         var2.parent = this.currentElement;
         this.parseAttributesCore(var2, var1);
         this.parseAttributesStyle(var2, var1);
         this.parseAttributesTransform(var2, var1);
         this.parseAttributesConditional(var2, var1);
         this.currentElement.addChild(var2);
         this.currentElement = var2;
      } else {
         throw new SAXException("Invalid document. Root element must be <svg>");
      }
   }

   public void characters(char[] var1, int var2, int var3) throws SAXException {
      if (!this.ignoring) {
         if (this.inMetadataElement) {
            if (this.metadataElementContents == null) {
               this.metadataElementContents = new StringBuilder(var3);
            }

            this.metadataElementContents.append(var1, var2, var3);
         } else if (this.inStyleElement) {
            if (this.styleElementContents == null) {
               this.styleElementContents = new StringBuilder(var3);
            }

            this.styleElementContents.append(var1, var2, var3);
         } else {
            SVG.SvgContainer var5 = this.currentElement;
            if (var5 instanceof SVG.TextContainer) {
               SVG.SvgConditionalContainer var7 = (SVG.SvgConditionalContainer)var5;
               int var4 = var7.children.size();
               SVG.SvgObject var8;
               if (var4 == 0) {
                  var8 = null;
               } else {
                  var8 = (SVG.SvgObject)var7.children.get(var4 - 1);
               }

               if (var8 instanceof SVG.TextSequence) {
                  SVG.TextSequence var6 = (SVG.TextSequence)var8;
                  StringBuilder var9 = new StringBuilder(String.valueOf(var6.text));
                  var9.append(new String(var1, var2, var3));
                  var6.text = var9.toString();
               } else {
                  ((SVG.SvgConditionalContainer)this.currentElement).addChild(new SVG.TextSequence(new String(var1, var2, var3)));
               }
            }

         }
      }
   }

   public void comment(char[] var1, int var2, int var3) throws SAXException {
      if (!this.ignoring) {
         if (this.inStyleElement) {
            if (this.styleElementContents == null) {
               this.styleElementContents = new StringBuilder(var3);
            }

            this.styleElementContents.append(var1, var2, var3);
         }

      }
   }

   public void endDocument() throws SAXException {
      super.endDocument();
   }

   public void endElement(String var1, String var2, String var3) throws SAXException {
      super.endElement(var1, var2, var3);
      if (this.ignoring) {
         int var4 = this.ignoreDepth - 1;
         this.ignoreDepth = var4;
         if (var4 == 0) {
            this.ignoring = false;
            return;
         }
      }

      if ("http://www.w3.org/2000/svg".equals(var1) || "".equals(var1)) {
         if (!var2.equals("title") && !var2.equals("desc")) {
            if (var2.equals("style")) {
               StringBuilder var5 = this.styleElementContents;
               if (var5 != null) {
                  this.inStyleElement = false;
                  this.parseCSSStyleSheet(var5.toString());
                  this.styleElementContents.setLength(0);
                  return;
               }
            }

            if (var2.equals("svg") || var2.equals("defs") || var2.equals("g") || var2.equals("use") || var2.equals("image") || var2.equals("text") || var2.equals("tspan") || var2.equals("switch") || var2.equals("symbol") || var2.equals("marker") || var2.equals("linearGradient") || var2.equals("radialGradient") || var2.equals("stop") || var2.equals("clipPath") || var2.equals("textPath") || var2.equals("pattern") || var2.equals("view") || var2.equals("mask") || var2.equals("solidColor")) {
               this.currentElement = ((SVG.SvgObject)this.currentElement).parent;
            }

         } else {
            this.inMetadataElement = false;
            if (this.metadataTag.equals("title")) {
               this.svgDocument.setTitle(this.metadataElementContents.toString());
            } else if (this.metadataTag.equals("desc")) {
               this.svgDocument.setDesc(this.metadataElementContents.toString());
            }

            this.metadataElementContents.setLength(0);
         }
      }
   }

   protected SVG parse(InputStream var1) throws SVGParseException {
      Object var4 = var1;
      if (!var1.markSupported()) {
         var4 = new BufferedInputStream(var1);
      }

      boolean var10001;
      Object var62;
      label353: {
         label358: {
            int var2;
            int var3;
            try {
               ((InputStream)var4).mark(3);
               var3 = ((InputStream)var4).read();
               var2 = ((InputStream)var4).read();
               ((InputStream)var4).reset();
            } catch (IOException var61) {
               var10001 = false;
               break label358;
            }

            var62 = var4;
            if (var3 + (var2 << 8) != 35615) {
               break label353;
            }

            try {
               var62 = new GZIPInputStream((InputStream)var4);
               break label353;
            } catch (IOException var60) {
               var10001 = false;
            }
         }

         var62 = var4;
      }

      SAXParserFactory var63 = SAXParserFactory.newInstance();

      label359: {
         Throwable var10000;
         label341: {
            SAXException var5;
            label340: {
               ParserConfigurationException var64;
               label339: {
                  IOException var69;
                  try {
                     try {
                        XMLReader var71 = var63.newSAXParser().getXMLReader();
                        var71.setContentHandler(this);
                        var71.setProperty("http://xml.org/sax/properties/lexical-handler", this);
                        InputSource var67 = new InputSource((InputStream)var62);
                        var71.parse(var67);
                        break label359;
                     } catch (IOException var56) {
                        var69 = var56;
                     } catch (ParserConfigurationException var57) {
                        var64 = var57;
                        break label339;
                     } catch (SAXException var58) {
                        var5 = var58;
                        break label340;
                     }
                  } catch (Throwable var59) {
                     var10000 = var59;
                     var10001 = false;
                     break label341;
                  }

                  try {
                     SVGParseException var65 = new SVGParseException("File error", var69);
                     throw var65;
                  } catch (Throwable var55) {
                     var10000 = var55;
                     var10001 = false;
                     break label341;
                  }
               }

               try {
                  SVGParseException var68 = new SVGParseException("XML Parser problem", var64);
                  throw var68;
               } catch (Throwable var54) {
                  var10000 = var54;
                  var10001 = false;
                  break label341;
               }
            }

            label328:
            try {
               StringBuilder var66 = new StringBuilder("SVG parse error: ");
               var66.append(var5.getMessage());
               SVGParseException var6 = new SVGParseException(var66.toString(), var5);
               throw var6;
            } catch (Throwable var53) {
               var10000 = var53;
               var10001 = false;
               break label328;
            }
         }

         Throwable var70 = var10000;

         try {
            ((InputStream)var62).close();
         } catch (IOException var51) {
            Log.e("SVGParser", "Exception thrown closing input stream");
         }

         throw var70;
      }

      try {
         ((InputStream)var62).close();
      } catch (IOException var52) {
         Log.e("SVGParser", "Exception thrown closing input stream");
      }

      return this.svgDocument;
   }

   protected void setSupportedFormats(String[] var1) {
      HashSet var2 = new HashSet(var1.length);
      this.supportedFormats = var2;
      Collections.addAll(var2, var1);
   }

   public void startDocument() throws SAXException {
      super.startDocument();
      this.svgDocument = new SVG();
   }

   public void startElement(String var1, String var2, String var3, Attributes var4) throws SAXException {
      super.startElement(var1, var2, var3, var4);
      if (this.ignoring) {
         ++this.ignoreDepth;
      } else if ("http://www.w3.org/2000/svg".equals(var1) || "".equals(var1)) {
         if (var2.equals("svg")) {
            this.svg(var4);
         } else if (var2.equals("g")) {
            this.g(var4);
         } else if (var2.equals("defs")) {
            this.defs(var4);
         } else if (var2.equals("use")) {
            this.use(var4);
         } else if (var2.equals("path")) {
            this.path(var4);
         } else if (var2.equals("rect")) {
            this.rect(var4);
         } else if (var2.equals("circle")) {
            this.circle(var4);
         } else if (var2.equals("ellipse")) {
            this.ellipse(var4);
         } else if (var2.equals("line")) {
            this.line(var4);
         } else if (var2.equals("polyline")) {
            this.polyline(var4);
         } else if (var2.equals("polygon")) {
            this.polygon(var4);
         } else if (var2.equals("text")) {
            this.text(var4);
         } else if (var2.equals("tspan")) {
            this.tspan(var4);
         } else if (var2.equals("tref")) {
            this.tref(var4);
         } else if (var2.equals("switch")) {
            this.zwitch(var4);
         } else if (var2.equals("symbol")) {
            this.symbol(var4);
         } else if (var2.equals("marker")) {
            this.marker(var4);
         } else if (var2.equals("linearGradient")) {
            this.linearGradient(var4);
         } else if (var2.equals("radialGradient")) {
            this.radialGradient(var4);
         } else if (var2.equals("stop")) {
            this.stop(var4);
         } else if (var2.equals("a")) {
            this.g(var4);
         } else if (!var2.equals("title") && !var2.equals("desc")) {
            if (var2.equals("clipPath")) {
               this.clipPath(var4);
            } else if (var2.equals("textPath")) {
               this.textPath(var4);
            } else if (var2.equals("pattern")) {
               this.pattern(var4);
            } else if (var2.equals("image")) {
               this.image(var4);
            } else if (var2.equals("view")) {
               this.view(var4);
            } else if (var2.equals("mask")) {
               this.mask(var4);
            } else if (var2.equals("style")) {
               this.style(var4);
            } else if (var2.equals("solidColor")) {
               this.solidColor(var4);
            } else {
               this.ignoring = true;
               this.ignoreDepth = 1;
            }
         } else {
            this.inMetadataElement = true;
            this.metadataTag = var2;
         }

      }
   }

   private static enum SVGAttr {
      CLASS;

      private static final SVGAttr[] ENUM$VALUES;
      UNSUPPORTED,
      clip,
      clipPathUnits,
      clip_path,
      clip_rule,
      color,
      cx,
      cy,
      d,
      direction,
      display,
      dx,
      dy,
      fill,
      fill_opacity,
      fill_rule,
      font,
      font_family,
      font_size,
      font_style,
      font_weight,
      fx,
      fy,
      gradientTransform,
      gradientUnits,
      height,
      href,
      id,
      marker,
      markerHeight,
      markerUnits,
      markerWidth,
      marker_end,
      marker_mid,
      marker_start,
      mask,
      maskContentUnits,
      maskUnits,
      media,
      offset,
      opacity,
      orient,
      overflow,
      pathLength,
      patternContentUnits,
      patternTransform,
      patternUnits,
      points,
      preserveAspectRatio,
      r,
      refX,
      refY,
      requiredExtensions,
      requiredFeatures,
      requiredFonts,
      requiredFormats,
      rx,
      ry,
      solid_color,
      solid_opacity,
      spreadMethod,
      startOffset,
      stop_color,
      stop_opacity,
      stroke,
      stroke_dasharray,
      stroke_dashoffset,
      stroke_linecap,
      stroke_linejoin,
      stroke_miterlimit,
      stroke_opacity,
      stroke_width,
      style,
      systemLanguage,
      text_anchor,
      text_decoration,
      transform,
      type,
      vector_effect,
      version,
      viewBox,
      viewport_fill,
      viewport_fill_opacity,
      visibility,
      width,
      x,
      x1,
      x2,
      y,
      y1,
      y2;

      static {
         SVGAttr var85 = new SVGAttr("CLASS", 0);
         CLASS = var85;
         SVGAttr var55 = new SVGAttr("clip", 1);
         clip = var55;
         SVGAttr var41 = new SVGAttr("clip_path", 2);
         clip_path = var41;
         SVGAttr var79 = new SVGAttr("clipPathUnits", 3);
         clipPathUnits = var79;
         SVGAttr var64 = new SVGAttr("clip_rule", 4);
         clip_rule = var64;
         SVGAttr var60 = new SVGAttr("color", 5);
         color = var60;
         SVGAttr var81 = new SVGAttr("cx", 6);
         cx = var81;
         SVGAttr var46 = new SVGAttr("cy", 7);
         cy = var46;
         SVGAttr var7 = new SVGAttr("direction", 8);
         direction = var7;
         SVGAttr var83 = new SVGAttr("dx", 9);
         dx = var83;
         SVGAttr var50 = new SVGAttr("dy", 10);
         dy = var50;
         SVGAttr var2 = new SVGAttr("fx", 11);
         fx = var2;
         SVGAttr var26 = new SVGAttr("fy", 12);
         fy = var26;
         SVGAttr var70 = new SVGAttr("d", 13);
         d = var70;
         SVGAttr var73 = new SVGAttr("display", 14);
         display = var73;
         SVGAttr var28 = new SVGAttr("fill", 15);
         fill = var28;
         SVGAttr var82 = new SVGAttr("fill_rule", 16);
         fill_rule = var82;
         SVGAttr var39 = new SVGAttr("fill_opacity", 17);
         fill_opacity = var39;
         SVGAttr var69 = new SVGAttr("font", 18);
         font = var69;
         SVGAttr var13 = new SVGAttr("font_family", 19);
         font_family = var13;
         SVGAttr var48 = new SVGAttr("font_size", 20);
         font_size = var48;
         SVGAttr var51 = new SVGAttr("font_weight", 21);
         font_weight = var51;
         SVGAttr var37 = new SVGAttr("font_style", 22);
         font_style = var37;
         SVGAttr var1 = new SVGAttr("gradientTransform", 23);
         gradientTransform = var1;
         SVGAttr var16 = new SVGAttr("gradientUnits", 24);
         gradientUnits = var16;
         SVGAttr var3 = new SVGAttr("height", 25);
         height = var3;
         SVGAttr var87 = new SVGAttr("href", 26);
         href = var87;
         SVGAttr var34 = new SVGAttr("id", 27);
         id = var34;
         SVGAttr var74 = new SVGAttr("marker", 28);
         marker = var74;
         SVGAttr var68 = new SVGAttr("marker_start", 29);
         marker_start = var68;
         SVGAttr var8 = new SVGAttr("marker_mid", 30);
         marker_mid = var8;
         SVGAttr var84 = new SVGAttr("marker_end", 31);
         marker_end = var84;
         SVGAttr var56 = new SVGAttr("markerHeight", 32);
         markerHeight = var56;
         SVGAttr var72 = new SVGAttr("markerUnits", 33);
         markerUnits = var72;
         SVGAttr var24 = new SVGAttr("markerWidth", 34);
         markerWidth = var24;
         SVGAttr var40 = new SVGAttr("mask", 35);
         mask = var40;
         SVGAttr var75 = new SVGAttr("maskContentUnits", 36);
         maskContentUnits = var75;
         SVGAttr var76 = new SVGAttr("maskUnits", 37);
         maskUnits = var76;
         SVGAttr var22 = new SVGAttr("media", 38);
         media = var22;
         SVGAttr var11 = new SVGAttr("offset", 39);
         offset = var11;
         SVGAttr var71 = new SVGAttr("opacity", 40);
         opacity = var71;
         SVGAttr var19 = new SVGAttr("orient", 41);
         orient = var19;
         SVGAttr var35 = new SVGAttr("overflow", 42);
         overflow = var35;
         SVGAttr var66 = new SVGAttr("pathLength", 43);
         pathLength = var66;
         SVGAttr var32 = new SVGAttr("patternContentUnits", 44);
         patternContentUnits = var32;
         SVGAttr var52 = new SVGAttr("patternTransform", 45);
         patternTransform = var52;
         SVGAttr var9 = new SVGAttr("patternUnits", 46);
         patternUnits = var9;
         SVGAttr var86 = new SVGAttr("points", 47);
         points = var86;
         SVGAttr var57 = new SVGAttr("preserveAspectRatio", 48);
         preserveAspectRatio = var57;
         SVGAttr var42 = new SVGAttr("r", 49);
         r = var42;
         SVGAttr var58 = new SVGAttr("refX", 50);
         refX = var58;
         SVGAttr var59 = new SVGAttr("refY", 51);
         refY = var59;
         SVGAttr var27 = new SVGAttr("requiredFeatures", 52);
         requiredFeatures = var27;
         SVGAttr var0 = new SVGAttr("requiredExtensions", 53);
         requiredExtensions = var0;
         SVGAttr var25 = new SVGAttr("requiredFormats", 54);
         requiredFormats = var25;
         SVGAttr var4 = new SVGAttr("requiredFonts", 55);
         requiredFonts = var4;
         SVGAttr var20 = new SVGAttr("rx", 56);
         rx = var20;
         SVGAttr var80 = new SVGAttr("ry", 57);
         ry = var80;
         SVGAttr var17 = new SVGAttr("solid_color", 58);
         solid_color = var17;
         SVGAttr var21 = new SVGAttr("solid_opacity", 59);
         solid_opacity = var21;
         SVGAttr var45 = new SVGAttr("spreadMethod", 60);
         spreadMethod = var45;
         SVGAttr var53 = new SVGAttr("startOffset", 61);
         startOffset = var53;
         SVGAttr var47 = new SVGAttr("stop_color", 62);
         stop_color = var47;
         SVGAttr var12 = new SVGAttr("stop_opacity", 63);
         stop_opacity = var12;
         SVGAttr var5 = new SVGAttr("stroke", 64);
         stroke = var5;
         SVGAttr var54 = new SVGAttr("stroke_dasharray", 65);
         stroke_dasharray = var54;
         SVGAttr var49 = new SVGAttr("stroke_dashoffset", 66);
         stroke_dashoffset = var49;
         SVGAttr var10 = new SVGAttr("stroke_linecap", 67);
         stroke_linecap = var10;
         SVGAttr var23 = new SVGAttr("stroke_linejoin", 68);
         stroke_linejoin = var23;
         SVGAttr var6 = new SVGAttr("stroke_miterlimit", 69);
         stroke_miterlimit = var6;
         SVGAttr var31 = new SVGAttr("stroke_opacity", 70);
         stroke_opacity = var31;
         SVGAttr var77 = new SVGAttr("stroke_width", 71);
         stroke_width = var77;
         SVGAttr var88 = new SVGAttr("style", 72);
         style = var88;
         SVGAttr var38 = new SVGAttr("systemLanguage", 73);
         systemLanguage = var38;
         SVGAttr var44 = new SVGAttr("text_anchor", 74);
         text_anchor = var44;
         SVGAttr var14 = new SVGAttr("text_decoration", 75);
         text_decoration = var14;
         SVGAttr var43 = new SVGAttr("transform", 76);
         transform = var43;
         SVGAttr var29 = new SVGAttr("type", 77);
         type = var29;
         SVGAttr var36 = new SVGAttr("vector_effect", 78);
         vector_effect = var36;
         SVGAttr var67 = new SVGAttr("version", 79);
         version = var67;
         SVGAttr var61 = new SVGAttr("viewBox", 80);
         viewBox = var61;
         SVGAttr var90 = new SVGAttr("width", 81);
         width = var90;
         SVGAttr var62 = new SVGAttr("x", 82);
         x = var62;
         SVGAttr var15 = new SVGAttr("y", 83);
         y = var15;
         SVGAttr var89 = new SVGAttr("x1", 84);
         x1 = var89;
         SVGAttr var63 = new SVGAttr("y1", 85);
         y1 = var63;
         SVGAttr var91 = new SVGAttr("x2", 86);
         x2 = var91;
         SVGAttr var18 = new SVGAttr("y2", 87);
         y2 = var18;
         SVGAttr var30 = new SVGAttr("viewport_fill", 88);
         viewport_fill = var30;
         SVGAttr var33 = new SVGAttr("viewport_fill_opacity", 89);
         viewport_fill_opacity = var33;
         SVGAttr var78 = new SVGAttr("visibility", 90);
         visibility = var78;
         SVGAttr var65 = new SVGAttr("UNSUPPORTED", 91);
         UNSUPPORTED = var65;
         ENUM$VALUES = new SVGAttr[]{var85, var55, var41, var79, var64, var60, var81, var46, var7, var83, var50, var2, var26, var70, var73, var28, var82, var39, var69, var13, var48, var51, var37, var1, var16, var3, var87, var34, var74, var68, var8, var84, var56, var72, var24, var40, var75, var76, var22, var11, var71, var19, var35, var66, var32, var52, var9, var86, var57, var42, var58, var59, var27, var0, var25, var4, var20, var80, var17, var21, var45, var53, var47, var12, var5, var54, var49, var10, var23, var6, var31, var77, var88, var38, var44, var14, var43, var29, var36, var67, var61, var90, var62, var15, var89, var63, var91, var18, var30, var33, var78, var65};
      }

      public static SVGAttr fromString(String var0) {
         if (var0.equals("class")) {
            return CLASS;
         } else if (var0.indexOf(95) != -1) {
            return UNSUPPORTED;
         } else {
            try {
               SVGAttr var2 = valueOf(var0.replace('-', '_'));
               return var2;
            } catch (IllegalArgumentException var1) {
               return UNSUPPORTED;
            }
         }
      }
   }

   protected static class TextScanner {
      protected String input;
      protected int position = 0;

      public TextScanner(String var1) {
         this.input = var1.trim();
      }

      private int scanForFloat() {
         if (this.empty()) {
            return this.position;
         } else {
            int var1;
            int var2;
            int var4;
            label67: {
               var4 = this.position;
               var1 = this.input.charAt(var4);
               if (var1 != 45) {
                  var2 = var1;
                  if (var1 != 43) {
                     break label67;
                  }
               }

               var2 = this.advanceChar();
            }

            if (Character.isDigit(var2)) {
               var1 = this.position;
               var2 = this.advanceChar();
               ++var1;

               while(Character.isDigit(var2)) {
                  var1 = this.position + 1;
                  var2 = this.advanceChar();
               }
            } else {
               var1 = var4;
            }

            int var3 = var2;
            if (var2 == 46) {
               var1 = this.position;
               var2 = this.advanceChar();
               ++var1;

               while(Character.isDigit(var2)) {
                  var1 = this.position + 1;
                  var2 = this.advanceChar();
               }

               var3 = var2;
            }

            label72: {
               if (var3 != 101) {
                  var2 = var1;
                  if (var3 != 69) {
                     break label72;
                  }
               }

               label42: {
                  var2 = this.advanceChar();
                  if (var2 != 45) {
                     var3 = var2;
                     if (var2 != 43) {
                        break label42;
                     }
                  }

                  var3 = this.advanceChar();
               }

               var2 = var1;
               if (Character.isDigit(var3)) {
                  var1 = this.position;
                  var2 = this.advanceChar();
                  ++var1;

                  while(Character.isDigit(var2)) {
                     var1 = this.position + 1;
                     var2 = this.advanceChar();
                  }

                  var2 = var1;
               }
            }

            this.position = var4;
            return var2;
         }
      }

      private int scanForInteger() {
         if (this.empty()) {
            return this.position;
         } else {
            int var1;
            int var2;
            int var3;
            label27: {
               var3 = this.position;
               var2 = this.input.charAt(var3);
               if (var2 != 45) {
                  var1 = var2;
                  if (var2 != 43) {
                     break label27;
                  }
               }

               var1 = this.advanceChar();
            }

            if (Character.isDigit(var1)) {
               var1 = this.position + 1;

               for(var2 = this.advanceChar(); Character.isDigit(var2); var2 = this.advanceChar()) {
                  var1 = this.position + 1;
               }
            } else {
               var1 = var3;
            }

            this.position = var3;
            return var1;
         }
      }

      protected int advanceChar() {
         if (this.position == this.input.length()) {
            return -1;
         } else {
            int var1 = this.position + 1;
            this.position = var1;
            return var1 < this.input.length() ? this.input.charAt(this.position) : -1;
         }
      }

      public String ahead() {
         int var1;
         for(var1 = this.position; !this.empty() && !this.isWhitespace(this.input.charAt(this.position)); ++this.position) {
         }

         String var2 = this.input.substring(var1, this.position);
         this.position = var1;
         return var2;
      }

      public Boolean checkedNextFlag(Object var1) {
         if (var1 == null) {
            return null;
         } else {
            this.skipCommaWhitespace();
            return this.nextFlag();
         }
      }

      public Float checkedNextFloat(Object var1) {
         if (var1 == null) {
            return null;
         } else {
            this.skipCommaWhitespace();
            return this.nextFloat();
         }
      }

      public boolean consume(char var1) {
         boolean var2;
         if (this.position < this.input.length() && this.input.charAt(this.position) == var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            ++this.position;
         }

         return var2;
      }

      public boolean consume(String var1) {
         int var3;
         boolean var4;
         label16: {
            var3 = var1.length();
            if (this.position <= this.input.length() - var3) {
               String var5 = this.input;
               int var2 = this.position;
               if (var5.substring(var2, var2 + var3).equals(var1)) {
                  var4 = true;
                  break label16;
               }
            }

            var4 = false;
         }

         if (var4) {
            this.position += var3;
         }

         return var4;
      }

      public boolean empty() {
         return this.position == this.input.length();
      }

      public boolean hasLetter() {
         if (this.position == this.input.length()) {
            return false;
         } else {
            char var1 = this.input.charAt(this.position);
            return var1 >= 'a' && var1 <= 'z' || var1 >= 'A' && var1 <= 'Z';
         }
      }

      protected boolean isEOL(int var1) {
         return var1 == 10 || var1 == 13;
      }

      protected boolean isWhitespace(int var1) {
         return var1 == 32 || var1 == 10 || var1 == 13 || var1 == 9;
      }

      public Integer nextChar() {
         if (this.position == this.input.length()) {
            return null;
         } else {
            String var2 = this.input;
            int var1 = this.position++;
            return Integer.valueOf(var2.charAt(var1));
         }
      }

      public Boolean nextFlag() {
         if (this.position == this.input.length()) {
            return null;
         } else {
            char var2 = this.input.charAt(this.position);
            if (var2 != '0' && var2 != '1') {
               return null;
            } else {
               int var1 = this.position;
               boolean var3 = true;
               this.position = var1 + 1;
               if (var2 != '1') {
                  var3 = false;
               }

               return var3;
            }
         }
      }

      public Float nextFloat() {
         int var3 = this.scanForFloat();
         int var2 = this.position;
         if (var3 == var2) {
            return null;
         } else {
            float var1 = Float.parseFloat(this.input.substring(var2, var3));
            this.position = var3;
            return var1;
         }
      }

      public String nextFunction() {
         if (this.empty()) {
            return null;
         } else {
            int var2 = this.position;

            int var1;
            for(var1 = this.input.charAt(var2); var1 >= 97 && var1 <= 122 || var1 >= 65 && var1 <= 90; var1 = this.advanceChar()) {
            }

            int var3;
            for(var3 = this.position; this.isWhitespace(var1); var1 = this.advanceChar()) {
            }

            if (var1 == 40) {
               ++this.position;
               return this.input.substring(var2, var3);
            } else {
               this.position = var2;
               return null;
            }
         }
      }

      public Integer nextInteger() {
         int var1 = this.scanForInteger();
         int var2 = this.position;
         if (var1 == var2) {
            return null;
         } else {
            var2 = Integer.parseInt(this.input.substring(var2, var1));
            this.position = var1;
            return var2;
         }
      }

      public SVG.Length nextLength() {
         Float var1 = this.nextFloat();
         if (var1 == null) {
            return null;
         } else {
            SVG.Unit var2 = this.nextUnit();
            return var2 == null ? new SVG.Length(var1, SVG.Unit.px) : new SVG.Length(var1, var2);
         }
      }

      public String nextQuotedString() {
         if (this.empty()) {
            return null;
         } else {
            int var2 = this.position;
            char var3 = this.input.charAt(var2);
            if (var3 != '\'' && var3 != '"') {
               return null;
            } else {
               int var1;
               for(var1 = this.advanceChar(); var1 != -1 && var1 != var3; var1 = this.advanceChar()) {
               }

               if (var1 == -1) {
                  this.position = var2;
                  return null;
               } else {
                  var1 = this.position + 1;
                  this.position = var1;
                  return this.input.substring(var2 + 1, var1 - 1);
               }
            }
         }
      }

      public String nextToken() {
         return this.nextToken(' ');
      }

      public String nextToken(char var1) {
         if (this.empty()) {
            return null;
         } else {
            int var2 = this.input.charAt(this.position);
            if (!this.isWhitespace(var2) && var2 != var1) {
               int var3 = this.position;

               for(var2 = this.advanceChar(); var2 != -1 && var2 != var1 && !this.isWhitespace(var2); var2 = this.advanceChar()) {
               }

               return this.input.substring(var3, this.position);
            } else {
               return null;
            }
         }
      }

      public SVG.Unit nextUnit() {
         if (this.empty()) {
            return null;
         } else if (this.input.charAt(this.position) == '%') {
            ++this.position;
            return SVG.Unit.percent;
         } else if (this.position > this.input.length() - 2) {
            return null;
         } else {
            try {
               String var2 = this.input;
               int var1 = this.position;
               SVG.Unit var4 = SVG.Unit.valueOf(var2.substring(var1, var1 + 2).toLowerCase(Locale.US));
               this.position += 2;
               return var4;
            } catch (IllegalArgumentException var3) {
               return null;
            }
         }
      }

      public Float possibleNextFloat() {
         int var1 = this.position;
         this.skipCommaWhitespace();
         Float var2 = this.nextFloat();
         if (var2 != null) {
            return var2;
         } else {
            this.position = var1;
            return null;
         }
      }

      public String restOfText() {
         if (this.empty()) {
            return null;
         } else {
            int var1 = this.position;
            this.position = this.input.length();
            return this.input.substring(var1);
         }
      }

      public boolean skipCommaWhitespace() {
         this.skipWhitespace();
         if (this.position == this.input.length()) {
            return false;
         } else if (this.input.charAt(this.position) != ',') {
            return false;
         } else {
            ++this.position;
            this.skipWhitespace();
            return true;
         }
      }

      public void skipWhitespace() {
         while(this.position < this.input.length() && this.isWhitespace(this.input.charAt(this.position))) {
            ++this.position;
         }

      }
   }
}
