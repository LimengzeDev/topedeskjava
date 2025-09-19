package com.caverock.androidsvg;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.xml.sax.SAXException;

public class CSSParser {
   private static final String CLASS = "class";
   private static final String ID = "id";
   private static final String TAG = "AndroidSVG CSSParser";
   private boolean inMediaRule = false;
   private MediaType rendererMediaType = null;

   public CSSParser(MediaType var1) {
      this.rendererMediaType = var1;
   }

   private static int getChildPosition(List<SVG.SvgContainer> var0, int var1, SVG.SvgElementBase var2) {
      if (var1 < 0) {
         return -1;
      } else if (var0.get(var1) != var2.parent) {
         return -1;
      } else {
         var1 = 0;

         for(Iterator var3 = var2.parent.getChildren().iterator(); var3.hasNext(); ++var1) {
            if ((SVG.SvgObject)var3.next() == var2) {
               return var1;
            }
         }

         return -1;
      }
   }

   public static boolean mediaMatches(String var0, MediaType var1) throws SAXException {
      CSSTextScanner var2 = new CSSTextScanner(var0);
      var2.skipWhitespace();
      List var3 = parseMediaList(var2);
      if (var2.empty()) {
         return mediaMatches(var3, var1);
      } else {
         throw new SAXException("Invalid @media type list");
      }
   }

   private static boolean mediaMatches(List<MediaType> var0, MediaType var1) {
      Iterator var2 = var0.iterator();

      MediaType var3;
      do {
         if (!var2.hasNext()) {
            return false;
         }

         var3 = (MediaType)var2.next();
      } while(var3 != CSSParser.MediaType.all && var3 != var1);

      return true;
   }

   private void parseAtRule(Ruleset var1, CSSTextScanner var2) throws SAXException {
      String var3 = var2.nextIdentifier();
      var2.skipWhitespace();
      if (var3 == null) {
         throw new SAXException("Invalid '@' rule in <style> element");
      } else {
         if (!this.inMediaRule && var3.equals("media")) {
            List var4 = parseMediaList(var2);
            if (!var2.consume('{')) {
               throw new SAXException("Invalid @media rule: missing rule set");
            }

            var2.skipWhitespace();
            if (mediaMatches(var4, this.rendererMediaType)) {
               this.inMediaRule = true;
               var1.addAll(this.parseRuleset(var2));
               this.inMediaRule = false;
            } else {
               this.parseRuleset(var2);
            }

            if (!var2.consume('}')) {
               throw new SAXException("Invalid @media rule: expected '}' at end of rule set");
            }
         } else {
            warn("Ignoring @%s rule", var3);
            this.skipAtRule(var2);
         }

         var2.skipWhitespace();
      }
   }

   protected static List<String> parseClassAttribute(String var0) throws SAXException {
      CSSTextScanner var3 = new CSSTextScanner(var0);

      ArrayList var1;
      ArrayList var2;
      for(var2 = null; !var3.empty(); var2 = var1) {
         String var4 = var3.nextIdentifier();
         if (var4 == null) {
            StringBuilder var5 = new StringBuilder("Invalid value for \"class\" attribute: ");
            var5.append(var0);
            throw new SAXException(var5.toString());
         }

         var1 = var2;
         if (var2 == null) {
            var1 = new ArrayList();
         }

         var1.add(var4);
         var3.skipWhitespace();
      }

      return var2;
   }

   private SVG.Style parseDeclarations(CSSTextScanner var1) throws SAXException {
      SVG.Style var4 = new SVG.Style();

      do {
         String var2 = var1.nextIdentifier();
         var1.skipWhitespace();
         if (!var1.consume(':')) {
            break;
         }

         var1.skipWhitespace();
         String var3 = var1.nextPropertyValue();
         if (var3 == null) {
            break;
         }

         var1.skipWhitespace();
         if (var1.consume('!')) {
            var1.skipWhitespace();
            if (!var1.consume("important")) {
               throw new SAXException("Malformed rule set in <style> element: found unexpected '!'");
            }

            var1.skipWhitespace();
         }

         var1.consume(';');
         SVGParser.processStyleProperty(var4, var2, var3);
         var1.skipWhitespace();
         if (var1.consume('}')) {
            return var4;
         }
      } while(!var1.empty());

      throw new SAXException("Malformed rule set in <style> element");
   }

   private static List<MediaType> parseMediaList(CSSTextScanner var0) throws SAXException {
      ArrayList var1 = new ArrayList();

      while(!var0.empty()) {
         String var2 = var0.nextToken(',');

         try {
            var1.add(CSSParser.MediaType.valueOf(var2));
         } catch (IllegalArgumentException var3) {
            throw new SAXException("Invalid @media type list");
         }

         if (!var0.skipCommaWhitespace()) {
            break;
         }
      }

      return var1;
   }

   private boolean parseRule(Ruleset var1, CSSTextScanner var2) throws SAXException {
      List var4 = this.parseSelectorGroup(var2);
      if (var4 != null && !var4.isEmpty()) {
         if (!var2.consume('{')) {
            throw new SAXException("Malformed rule block in <style> element: missing '{'");
         } else {
            var2.skipWhitespace();
            SVG.Style var3 = this.parseDeclarations(var2);
            var2.skipWhitespace();
            Iterator var5 = var4.iterator();

            while(var5.hasNext()) {
               var1.add(new Rule((Selector)var5.next(), var3));
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private Ruleset parseRuleset(CSSTextScanner var1) throws SAXException {
      Ruleset var2 = new Ruleset();

      while(!var1.empty()) {
         if (!var1.consume("<!--") && !var1.consume("-->")) {
            if (var1.consume('@')) {
               this.parseAtRule(var2, var1);
            } else {
               if (this.parseRule(var2, var1)) {
                  continue;
               }
               break;
            }
         }
      }

      return var2;
   }

   private List<Selector> parseSelectorGroup(CSSTextScanner var1) throws SAXException {
      if (var1.empty()) {
         return null;
      } else {
         ArrayList var3 = new ArrayList(1);
         Selector var2 = new Selector();

         while(!var1.empty() && var1.nextSimpleSelector(var2)) {
            if (var1.skipCommaWhitespace()) {
               var3.add(var2);
               var2 = new Selector();
            }
         }

         if (!var2.isEmpty()) {
            var3.add(var2);
         }

         return var3;
      }
   }

   private static boolean ruleMatch(Selector var0, int var1, List<SVG.SvgContainer> var2, int var3, SVG.SvgElementBase var4) {
      SimpleSelector var6 = var0.get(var1);
      if (!selectorMatch(var6, var2, var3, var4)) {
         return false;
      } else if (var6.combinator != CSSParser.Combinator.DESCENDANT) {
         if (var6.combinator == CSSParser.Combinator.CHILD) {
            return ruleMatchOnAncestors(var0, var1 - 1, var2, var3);
         } else {
            int var5 = getChildPosition(var2, var3, var4);
            return var5 <= 0 ? false : ruleMatch(var0, var1 - 1, var2, var3, (SVG.SvgElementBase)var4.parent.getChildren().get(var5 - 1));
         }
      } else if (var1 == 0) {
         return true;
      } else {
         while(var3 >= 0) {
            if (ruleMatchOnAncestors(var0, var1 - 1, var2, var3)) {
               return true;
            }

            --var3;
         }

         return false;
      }
   }

   protected static boolean ruleMatch(Selector var0, SVG.SvgElementBase var1) {
      ArrayList var4 = new ArrayList();

      for(SVG.SvgContainer var3 = var1.parent; var3 != null; var3 = ((SVG.SvgObject)var3).parent) {
         var4.add(0, var3);
      }

      int var2 = var4.size() - 1;
      return var0.size() == 1 ? selectorMatch(var0.get(0), var4, var2, var1) : ruleMatch(var0, var0.size() - 1, var4, var2, var1);
   }

   private static boolean ruleMatchOnAncestors(Selector var0, int var1, List<SVG.SvgContainer> var2, int var3) {
      SimpleSelector var6 = var0.get(var1);
      SVG.SvgElementBase var5 = (SVG.SvgElementBase)var2.get(var3);
      if (!selectorMatch(var6, var2, var3, var5)) {
         return false;
      } else {
         int var4;
         if (var6.combinator != CSSParser.Combinator.DESCENDANT) {
            if (var6.combinator == CSSParser.Combinator.CHILD) {
               return ruleMatchOnAncestors(var0, var1 - 1, var2, var3 - 1);
            } else {
               var4 = getChildPosition(var2, var3, var5);
               return var4 <= 0 ? false : ruleMatch(var0, var1 - 1, var2, var3, (SVG.SvgElementBase)var5.parent.getChildren().get(var4 - 1));
            }
         } else if (var1 == 0) {
            return true;
         } else {
            while(var3 > 0) {
               var4 = var3 - 1;
               var3 = var4;
               if (ruleMatchOnAncestors(var0, var1 - 1, var2, var4)) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   private static boolean selectorMatch(SimpleSelector var0, List<SVG.SvgContainer> var1, int var2, SVG.SvgElementBase var3) {
      if (var0.tag != null) {
         if (var0.tag.equalsIgnoreCase("G")) {
            if (!(var3 instanceof SVG.Group)) {
               return false;
            }
         } else if (!var0.tag.equals(var3.getClass().getSimpleName().toLowerCase(Locale.US))) {
            return false;
         }
      }

      if (var0.attribs != null) {
         label77: {
            Iterator var4 = var0.attribs.iterator();

            Attrib var5;
            label66:
            do {
               do {
                  if (!var4.hasNext()) {
                     break label77;
                  }

                  var5 = (Attrib)var4.next();
                  if (var5.name != "id") {
                     if (var5.name != "class") {
                        return false;
                     }

                     if (var3.classNames == null) {
                        return false;
                     }
                     continue label66;
                  }
               } while(var5.value.equals(var3.id));

               return false;
            } while(var3.classNames.contains(var5.value));

            return false;
         }
      }

      if (var0.pseudos != null) {
         Iterator var6 = var0.pseudos.iterator();

         while(var6.hasNext()) {
            if (!((String)var6.next()).equals("first-child") || getChildPosition(var1, var2, var3) != 0) {
               return false;
            }
         }
      }

      return true;
   }

   private void skipAtRule(CSSTextScanner var1) {
      int var2 = 0;

      while(!var1.empty()) {
         int var3 = var1.nextChar();
         if (var3 == 59 && var2 == 0) {
            return;
         }

         if (var3 == 123) {
            ++var2;
         } else if (var3 == 125 && var2 > 0) {
            var3 = var2 - 1;
            var2 = var3;
            if (var3 == 0) {
               return;
            }
         }
      }

   }

   private static void warn(String var0, Object... var1) {
      Log.w("AndroidSVG CSSParser", String.format(var0, var1));
   }

   public Ruleset parse(String var1) throws SAXException {
      CSSTextScanner var2 = new CSSTextScanner(var1);
      var2.skipWhitespace();
      return this.parseRuleset(var2);
   }

   public static class Attrib {
      public String name = null;
      public AttribOp operation;
      public String value = null;

      public Attrib(String var1, AttribOp var2, String var3) {
         this.name = var1;
         this.operation = var2;
         this.value = var3;
      }
   }

   private static enum AttribOp {
      DASHMATCH;

      private static final AttribOp[] ENUM$VALUES;
      EQUALS,
      EXISTS,
      INCLUDES;

      static {
         AttribOp var0 = new AttribOp("EXISTS", 0);
         EXISTS = var0;
         AttribOp var1 = new AttribOp("EQUALS", 1);
         EQUALS = var1;
         AttribOp var3 = new AttribOp("INCLUDES", 2);
         INCLUDES = var3;
         AttribOp var2 = new AttribOp("DASHMATCH", 3);
         DASHMATCH = var2;
         ENUM$VALUES = new AttribOp[]{var0, var1, var3, var2};
      }
   }

   private static class CSSTextScanner extends SVGParser.TextScanner {
      public CSSTextScanner(String var1) {
         super(var1.replaceAll("(?s)/\\*.*?\\*/", ""));
      }

      private String nextAttribValue() {
         if (this.empty()) {
            return null;
         } else {
            String var1 = this.nextQuotedString();
            return var1 != null ? var1 : this.nextIdentifier();
         }
      }

      private int scanForIdentifier() {
         if (this.empty()) {
            return this.position;
         } else {
            int var4 = this.position;
            int var2 = this.position;
            char var3 = this.input.charAt(this.position);
            int var1 = var3;
            if (var3 == '-') {
               var1 = this.advanceChar();
            }

            if (var1 >= 65 && var1 <= 90 || var1 >= 97 && var1 <= 122 || var1 == 95) {
               for(var1 = this.advanceChar(); var1 >= 65 && var1 <= 90 || var1 >= 97 && var1 <= 122 || var1 >= 48 && var1 <= 57 || var1 == 45 || var1 == 95; var1 = this.advanceChar()) {
               }

               var2 = this.position;
            }

            this.position = var4;
            return var2;
         }
      }

      public String nextIdentifier() {
         int var1 = this.scanForIdentifier();
         if (var1 == this.position) {
            return null;
         } else {
            String var2 = this.input.substring(this.position, var1);
            this.position = var1;
            return var2;
         }
      }

      public String nextPropertyValue() {
         if (this.empty()) {
            return null;
         } else {
            int var3 = this.position;
            int var2 = this.position;

            for(int var1 = this.input.charAt(this.position); var1 != -1 && var1 != 59 && var1 != 125 && var1 != 33 && !this.isEOL(var1); var1 = this.advanceChar()) {
               if (!this.isWhitespace(var1)) {
                  var2 = this.position + 1;
               }
            }

            if (this.position > var3) {
               return this.input.substring(var3, var2);
            } else {
               this.position = var3;
               return null;
            }
         }
      }

      public boolean nextSimpleSelector(Selector var1) throws SAXException {
         if (this.empty()) {
            return false;
         } else {
            int var2;
            Combinator var5;
            label116: {
               var2 = this.position;
               if (!var1.isEmpty()) {
                  if (this.consume('>')) {
                     var5 = CSSParser.Combinator.CHILD;
                     this.skipWhitespace();
                     break label116;
                  }

                  if (this.consume('+')) {
                     var5 = CSSParser.Combinator.FOLLOWS;
                     this.skipWhitespace();
                     break label116;
                  }
               }

               var5 = null;
            }

            SimpleSelector var4;
            String var10;
            if (this.consume('*')) {
               var4 = new SimpleSelector(var5, (String)null);
            } else {
               var10 = this.nextIdentifier();
               if (var10 != null) {
                  var4 = new SimpleSelector(var5, var10);
                  var1.addedElement();
               } else {
                  var4 = null;
               }
            }

            while(!this.empty()) {
               SimpleSelector var6;
               if (this.consume('.')) {
                  var6 = var4;
                  if (var4 == null) {
                     var6 = new SimpleSelector(var5, (String)null);
                  }

                  var10 = this.nextIdentifier();
                  if (var10 == null) {
                     throw new SAXException("Invalid \".class\" selector in <style> element");
                  }

                  var6.addAttrib("class", CSSParser.AttribOp.EQUALS, var10);
                  var1.addedAttributeOrPseudo();
                  var4 = var6;
               } else {
                  var6 = var4;
                  if (this.consume('#')) {
                     var6 = var4;
                     if (var4 == null) {
                        var6 = new SimpleSelector(var5, (String)null);
                     }

                     var10 = this.nextIdentifier();
                     if (var10 == null) {
                        throw new SAXException("Invalid \"#id\" selector in <style> element");
                     }

                     var6.addAttrib("id", CSSParser.AttribOp.EQUALS, var10);
                     var1.addedIdAttribute();
                  }

                  if (var6 == null) {
                     var4 = var6;
                     break;
                  }

                  if (!this.consume('[')) {
                     var4 = var6;
                     if (this.consume(':')) {
                        int var3 = this.position;
                        var4 = var6;
                        if (this.nextIdentifier() != null) {
                           if (this.consume('(')) {
                              this.skipWhitespace();
                              if (this.nextIdentifier() != null) {
                                 this.skipWhitespace();
                                 if (!this.consume(')')) {
                                    this.position = var3 - 1;
                                    var4 = var6;
                                    break;
                                 }
                              }
                           }

                           var6.addPseudo(this.input.substring(var3, this.position));
                           var1.addedAttributeOrPseudo();
                           var4 = var6;
                        }
                     }
                     break;
                  }

                  this.skipWhitespace();
                  String var9 = this.nextIdentifier();
                  if (var9 == null) {
                     throw new SAXException("Invalid attribute selector in <style> element");
                  }

                  this.skipWhitespace();
                  AttribOp var11;
                  if (this.consume('=')) {
                     var11 = CSSParser.AttribOp.EQUALS;
                  } else if (this.consume("~=")) {
                     var11 = CSSParser.AttribOp.INCLUDES;
                  } else if (this.consume("|=")) {
                     var11 = CSSParser.AttribOp.DASHMATCH;
                  } else {
                     var11 = null;
                  }

                  String var7;
                  if (var11 != null) {
                     this.skipWhitespace();
                     var7 = this.nextAttribValue();
                     if (var7 == null) {
                        throw new SAXException("Invalid attribute selector in <style> element");
                     }

                     this.skipWhitespace();
                  } else {
                     var7 = null;
                  }

                  if (!this.consume(']')) {
                     throw new SAXException("Invalid attribute selector in <style> element");
                  }

                  AttribOp var8 = var11;
                  if (var11 == null) {
                     var8 = CSSParser.AttribOp.EXISTS;
                  }

                  var6.addAttrib(var9, var8, var7);
                  var1.addedAttributeOrPseudo();
                  var4 = var6;
               }
            }

            if (var4 != null) {
               var1.add(var4);
               return true;
            } else {
               this.position = var2;
               return false;
            }
         }
      }
   }

   private static enum Combinator {
      CHILD,
      DESCENDANT;

      private static final Combinator[] ENUM$VALUES;
      FOLLOWS;

      static {
         Combinator var2 = new Combinator("DESCENDANT", 0);
         DESCENDANT = var2;
         Combinator var0 = new Combinator("CHILD", 1);
         CHILD = var0;
         Combinator var1 = new Combinator("FOLLOWS", 2);
         FOLLOWS = var1;
         ENUM$VALUES = new Combinator[]{var2, var0, var1};
      }
   }

   public static enum MediaType {
      private static final MediaType[] ENUM$VALUES;
      all,
      aural,
      braille,
      embossed,
      handheld,
      print,
      projection,
      screen,
      tty,
      tv;

      static {
         MediaType var3 = new MediaType("all", 0);
         all = var3;
         MediaType var5 = new MediaType("aural", 1);
         aural = var5;
         MediaType var7 = new MediaType("braille", 2);
         braille = var7;
         MediaType var2 = new MediaType("embossed", 3);
         embossed = var2;
         MediaType var8 = new MediaType("handheld", 4);
         handheld = var8;
         MediaType var4 = new MediaType("print", 5);
         print = var4;
         MediaType var0 = new MediaType("projection", 6);
         projection = var0;
         MediaType var6 = new MediaType("screen", 7);
         screen = var6;
         MediaType var1 = new MediaType("tty", 8);
         tty = var1;
         MediaType var9 = new MediaType("tv", 9);
         tv = var9;
         ENUM$VALUES = new MediaType[]{var3, var5, var7, var2, var8, var4, var0, var6, var1, var9};
      }
   }

   public static class Rule {
      public Selector selector = null;
      public SVG.Style style = null;

      public Rule(Selector var1, SVG.Style var2) {
         this.selector = var1;
         this.style = var2;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.selector);
         var1.append(" {}");
         return var1.toString();
      }
   }

   public static class Ruleset {
      private List<Rule> rules = null;

      public void add(Rule var1) {
         if (this.rules == null) {
            this.rules = new ArrayList();
         }

         for(int var2 = 0; var2 < this.rules.size(); ++var2) {
            if (((Rule)this.rules.get(var2)).selector.specificity > var1.selector.specificity) {
               this.rules.add(var2, var1);
               return;
            }
         }

         this.rules.add(var1);
      }

      public void addAll(Ruleset var1) {
         if (var1.rules != null) {
            if (this.rules == null) {
               this.rules = new ArrayList(var1.rules.size());
            }

            Iterator var2 = var1.rules.iterator();

            while(var2.hasNext()) {
               Rule var3 = (Rule)var2.next();
               this.rules.add(var3);
            }

         }
      }

      public List<Rule> getRules() {
         return this.rules;
      }

      public boolean isEmpty() {
         List var1 = this.rules;
         return var1 == null || var1.isEmpty();
      }

      public String toString() {
         if (this.rules == null) {
            return "";
         } else {
            StringBuilder var1 = new StringBuilder();
            Iterator var2 = this.rules.iterator();

            while(var2.hasNext()) {
               var1.append(((Rule)var2.next()).toString());
               var1.append('\n');
            }

            return var1.toString();
         }
      }
   }

   public static class Selector {
      public List<SimpleSelector> selector = null;
      public int specificity = 0;

      public void add(SimpleSelector var1) {
         if (this.selector == null) {
            this.selector = new ArrayList();
         }

         this.selector.add(var1);
      }

      public void addedAttributeOrPseudo() {
         this.specificity += 100;
      }

      public void addedElement() {
         ++this.specificity;
      }

      public void addedIdAttribute() {
         this.specificity += 10000;
      }

      public SimpleSelector get(int var1) {
         return (SimpleSelector)this.selector.get(var1);
      }

      public boolean isEmpty() {
         List var2 = this.selector;
         boolean var1;
         if (var2 == null) {
            var1 = true;
         } else {
            var1 = var2.isEmpty();
         }

         return var1;
      }

      public int size() {
         List var2 = this.selector;
         int var1;
         if (var2 == null) {
            var1 = 0;
         } else {
            var1 = var2.size();
         }

         return var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         Iterator var2 = this.selector.iterator();

         while(var2.hasNext()) {
            var1.append((SimpleSelector)var2.next());
            var1.append(' ');
         }

         var1.append('(');
         var1.append(this.specificity);
         var1.append(')');
         return var1.toString();
      }
   }

   private static class SimpleSelector {
      private static int[] $SWITCH_TABLE$com$caverock$androidsvg$CSSParser$AttribOp;
      public List<Attrib> attribs = null;
      public Combinator combinator = null;
      public List<String> pseudos = null;
      public String tag = null;

      // $FF: synthetic method
      static int[] $SWITCH_TABLE$com$caverock$androidsvg$CSSParser$AttribOp() {
         int[] var0 = $SWITCH_TABLE$com$caverock$androidsvg$CSSParser$AttribOp;
         if (var0 != null) {
            return var0;
         } else {
            var0 = new int[CSSParser.AttribOp.values().length];

            try {
               var0[CSSParser.AttribOp.DASHMATCH.ordinal()] = 4;
            } catch (NoSuchFieldError var5) {
            }

            try {
               var0[CSSParser.AttribOp.EQUALS.ordinal()] = 2;
            } catch (NoSuchFieldError var4) {
            }

            try {
               var0[CSSParser.AttribOp.EXISTS.ordinal()] = 1;
            } catch (NoSuchFieldError var3) {
            }

            try {
               var0[CSSParser.AttribOp.INCLUDES.ordinal()] = 3;
            } catch (NoSuchFieldError var2) {
            }

            $SWITCH_TABLE$com$caverock$androidsvg$CSSParser$AttribOp = var0;
            return var0;
         }
      }

      public SimpleSelector(Combinator var1, String var2) {
         if (var1 == null) {
            var1 = CSSParser.Combinator.DESCENDANT;
         }

         this.combinator = var1;
         this.tag = var2;
      }

      public void addAttrib(String var1, AttribOp var2, String var3) {
         if (this.attribs == null) {
            this.attribs = new ArrayList();
         }

         this.attribs.add(new Attrib(var1, var2, var3));
      }

      public void addPseudo(String var1) {
         if (this.pseudos == null) {
            this.pseudos = new ArrayList();
         }

         this.pseudos.add(var1);
      }

      public String toString() {
         StringBuilder var4 = new StringBuilder();
         if (this.combinator == CSSParser.Combinator.CHILD) {
            var4.append("> ");
         } else if (this.combinator == CSSParser.Combinator.FOLLOWS) {
            var4.append("+ ");
         }

         String var3 = this.tag;
         String var2 = var3;
         if (var3 == null) {
            var2 = "*";
         }

         var4.append(var2);
         List var5 = this.attribs;
         if (var5 != null) {
            for(Iterator var6 = var5.iterator(); var6.hasNext(); var4.append(']')) {
               Attrib var7 = (Attrib)var6.next();
               var4.append('[');
               var4.append(var7.name);
               int var1 = $SWITCH_TABLE$com$caverock$androidsvg$CSSParser$AttribOp()[var7.operation.ordinal()];
               if (var1 != 2) {
                  if (var1 != 3) {
                     if (var1 == 4) {
                        var4.append("|=");
                        var4.append(var7.value);
                     }
                  } else {
                     var4.append("~=");
                     var4.append(var7.value);
                  }
               } else {
                  var4.append('=');
                  var4.append(var7.value);
               }
            }
         }

         var5 = this.pseudos;
         if (var5 != null) {
            Iterator var8 = var5.iterator();

            while(var8.hasNext()) {
               var3 = (String)var8.next();
               var4.append(':');
               var4.append(var3);
            }
         }

         return var4.toString();
      }
   }
}
