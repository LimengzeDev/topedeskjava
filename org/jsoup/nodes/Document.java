package org.jsoup.nodes;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import org.jsoup.helper.StringUtil;
import org.jsoup.helper.Validate;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Tag;
import org.jsoup.select.Elements;

public class Document extends Element {
   private String location;
   private OutputSettings outputSettings = new OutputSettings();
   private QuirksMode quirksMode;
   private boolean updateMetaCharset;

   public Document(String var1) {
      super(Tag.valueOf("#root", ParseSettings.htmlDefault), var1);
      this.quirksMode = Document.QuirksMode.noQuirks;
      this.updateMetaCharset = false;
      this.location = var1;
   }

   public static Document createShell(String var0) {
      Validate.notNull(var0);
      Document var1 = new Document(var0);
      Element var2 = var1.appendElement("html");
      var2.appendElement("head");
      var2.appendElement("body");
      return var1;
   }

   private void ensureMetaCharsetElement() {
      if (this.updateMetaCharset) {
         OutputSettings.Syntax var1 = this.outputSettings().syntax();
         if (var1 == Document.OutputSettings.Syntax.html) {
            Element var2 = this.select("meta[charset]").first();
            if (var2 != null) {
               var2.attr("charset", this.charset().displayName());
            } else {
               var2 = this.head();
               if (var2 != null) {
                  var2.appendElement("meta").attr("charset", this.charset().displayName());
               }
            }

            this.select("meta[name=charset]").remove();
         } else if (var1 == Document.OutputSettings.Syntax.xml) {
            Node var3 = (Node)this.childNodes().get(0);
            XmlDeclaration var4;
            if (var3 instanceof XmlDeclaration) {
               var4 = (XmlDeclaration)var3;
               if (var4.name().equals("xml")) {
                  var4.attr("encoding", this.charset().displayName());
                  if (var4.attr("version") != null) {
                     var4.attr("version", "1.0");
                  }
               } else {
                  var4 = new XmlDeclaration("xml", false);
                  var4.attr("version", "1.0");
                  var4.attr("encoding", this.charset().displayName());
                  this.prependChild(var4);
               }
            } else {
               var4 = new XmlDeclaration("xml", false);
               var4.attr("version", "1.0");
               var4.attr("encoding", this.charset().displayName());
               this.prependChild(var4);
            }
         }
      }

   }

   private Element findFirstElementByTagName(String var1, Node var2) {
      if (var2.nodeName().equals(var1)) {
         return (Element)var2;
      } else {
         int var4 = var2.childNodeSize();

         for(int var3 = 0; var3 < var4; ++var3) {
            Element var5 = this.findFirstElementByTagName(var1, var2.childNode(var3));
            if (var5 != null) {
               return var5;
            }
         }

         return null;
      }
   }

   private void normaliseStructure(String var1, Element var2) {
      Elements var7 = this.getElementsByTag(var1);
      Element var8 = var7.first();
      int var4 = var7.size();
      int var3 = 1;
      if (var4 > 1) {
         ArrayList var6;
         for(var6 = new ArrayList(); var3 < var7.size(); ++var3) {
            Node var5 = (Node)var7.get(var3);
            var6.addAll(var5.ensureChildNodes());
            var5.remove();
         }

         Iterator var9 = var6.iterator();

         while(var9.hasNext()) {
            var8.appendChild((Node)var9.next());
         }
      }

      if (!var8.parent().equals(var2)) {
         var2.appendChild(var8);
      }

   }

   private void normaliseTextNodes(Element var1) {
      ArrayList var3 = new ArrayList();
      Iterator var4 = var1.childNodes.iterator();

      while(var4.hasNext()) {
         Node var5 = (Node)var4.next();
         if (var5 instanceof TextNode) {
            TextNode var7 = (TextNode)var5;
            if (!var7.isBlank()) {
               var3.add(var7);
            }
         }
      }

      for(int var2 = var3.size() - 1; var2 >= 0; --var2) {
         Node var6 = (Node)var3.get(var2);
         var1.removeChild(var6);
         this.body().prependChild(new TextNode(" "));
         this.body().prependChild(var6);
      }

   }

   public Element body() {
      return this.findFirstElementByTagName("body", this);
   }

   public Charset charset() {
      return this.outputSettings.charset();
   }

   public void charset(Charset var1) {
      this.updateMetaCharsetElement(true);
      this.outputSettings.charset(var1);
      this.ensureMetaCharsetElement();
   }

   public Document clone() {
      Document var1 = (Document)super.clone();
      var1.outputSettings = this.outputSettings.clone();
      return var1;
   }

   public Element createElement(String var1) {
      return new Element(Tag.valueOf(var1, ParseSettings.preserveCase), this.baseUri());
   }

   public Element head() {
      return this.findFirstElementByTagName("head", this);
   }

   public String location() {
      return this.location;
   }

   public String nodeName() {
      return "#document";
   }

   public Document normalise() {
      Element var2 = this.findFirstElementByTagName("html", this);
      Element var1 = var2;
      if (var2 == null) {
         var1 = this.appendElement("html");
      }

      if (this.head() == null) {
         var1.prependElement("head");
      }

      if (this.body() == null) {
         var1.appendElement("body");
      }

      this.normaliseTextNodes(this.head());
      this.normaliseTextNodes(var1);
      this.normaliseTextNodes(this);
      this.normaliseStructure("head", var1);
      this.normaliseStructure("body", var1);
      this.ensureMetaCharsetElement();
      return this;
   }

   public String outerHtml() {
      return super.html();
   }

   public OutputSettings outputSettings() {
      return this.outputSettings;
   }

   public Document outputSettings(OutputSettings var1) {
      Validate.notNull(var1);
      this.outputSettings = var1;
      return this;
   }

   public QuirksMode quirksMode() {
      return this.quirksMode;
   }

   public Document quirksMode(QuirksMode var1) {
      this.quirksMode = var1;
      return this;
   }

   public Element text(String var1) {
      this.body().text(var1);
      return this;
   }

   public String title() {
      Element var1 = this.getElementsByTag("title").first();
      String var2;
      if (var1 != null) {
         var2 = StringUtil.normaliseWhitespace(var1.text()).trim();
      } else {
         var2 = "";
      }

      return var2;
   }

   public void title(String var1) {
      Validate.notNull(var1);
      Element var2 = this.getElementsByTag("title").first();
      if (var2 == null) {
         this.head().appendElement("title").text(var1);
      } else {
         var2.text(var1);
      }

   }

   public void updateMetaCharsetElement(boolean var1) {
      this.updateMetaCharset = var1;
   }

   public boolean updateMetaCharsetElement() {
      return this.updateMetaCharset;
   }

   public static class OutputSettings implements Cloneable {
      private Charset charset;
      Entities.CoreCharset coreCharset;
      private ThreadLocal<CharsetEncoder> encoderThreadLocal;
      private Entities.EscapeMode escapeMode;
      private int indentAmount;
      private boolean outline;
      private boolean prettyPrint;
      private Syntax syntax;

      public OutputSettings() {
         this.escapeMode = Entities.EscapeMode.base;
         this.encoderThreadLocal = new ThreadLocal();
         this.prettyPrint = true;
         this.outline = false;
         this.indentAmount = 1;
         this.syntax = Document.OutputSettings.Syntax.html;
         this.charset(Charset.forName("UTF8"));
      }

      public Charset charset() {
         return this.charset;
      }

      public OutputSettings charset(String var1) {
         this.charset(Charset.forName(var1));
         return this;
      }

      public OutputSettings charset(Charset var1) {
         this.charset = var1;
         return this;
      }

      public OutputSettings clone() {
         OutputSettings var1;
         try {
            var1 = (OutputSettings)super.clone();
         } catch (CloneNotSupportedException var2) {
            throw new RuntimeException(var2);
         }

         var1.charset(this.charset.name());
         var1.escapeMode = Entities.EscapeMode.valueOf(this.escapeMode.name());
         return var1;
      }

      CharsetEncoder encoder() {
         CharsetEncoder var1 = (CharsetEncoder)this.encoderThreadLocal.get();
         if (var1 == null) {
            var1 = this.prepareEncoder();
         }

         return var1;
      }

      public OutputSettings escapeMode(Entities.EscapeMode var1) {
         this.escapeMode = var1;
         return this;
      }

      public Entities.EscapeMode escapeMode() {
         return this.escapeMode;
      }

      public int indentAmount() {
         return this.indentAmount;
      }

      public OutputSettings indentAmount(int var1) {
         boolean var2;
         if (var1 >= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Validate.isTrue(var2);
         this.indentAmount = var1;
         return this;
      }

      public OutputSettings outline(boolean var1) {
         this.outline = var1;
         return this;
      }

      public boolean outline() {
         return this.outline;
      }

      CharsetEncoder prepareEncoder() {
         CharsetEncoder var1 = this.charset.newEncoder();
         this.encoderThreadLocal.set(var1);
         this.coreCharset = Entities.CoreCharset.byName(var1.charset().name());
         return var1;
      }

      public OutputSettings prettyPrint(boolean var1) {
         this.prettyPrint = var1;
         return this;
      }

      public boolean prettyPrint() {
         return this.prettyPrint;
      }

      public Syntax syntax() {
         return this.syntax;
      }

      public OutputSettings syntax(Syntax var1) {
         this.syntax = var1;
         return this;
      }

      public static enum Syntax {
         private static final Syntax[] $VALUES;
         html,
         xml;

         static {
            Syntax var0 = new Syntax("html", 0);
            html = var0;
            Syntax var1 = new Syntax("xml", 1);
            xml = var1;
            $VALUES = new Syntax[]{var0, var1};
         }
      }
   }

   public static enum QuirksMode {
      private static final QuirksMode[] $VALUES;
      limitedQuirks,
      noQuirks,
      quirks;

      static {
         QuirksMode var1 = new QuirksMode("noQuirks", 0);
         noQuirks = var1;
         QuirksMode var2 = new QuirksMode("quirks", 1);
         quirks = var2;
         QuirksMode var0 = new QuirksMode("limitedQuirks", 2);
         limitedQuirks = var0;
         $VALUES = new QuirksMode[]{var1, var2, var0};
      }
   }
}
