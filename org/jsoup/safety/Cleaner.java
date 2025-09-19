package org.jsoup.safety;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.parser.ParseErrorList;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Tag;
import org.jsoup.select.NodeTraversor;
import org.jsoup.select.NodeVisitor;

public class Cleaner {
   private Whitelist whitelist;

   public Cleaner(Whitelist var1) {
      Validate.notNull(var1);
      this.whitelist = var1;
   }

   private int copySafeNodes(Element var1, Element var2) {
      CleaningVisitor var3 = new CleaningVisitor(this, var1, var2);
      NodeTraversor.traverse(var3, (Node)var1);
      return var3.numDiscarded;
   }

   private ElementMeta createSafeElement(Element var1) {
      String var4 = var1.tagName();
      Attributes var7 = new Attributes();
      Element var6 = new Element(Tag.valueOf(var4), var1.baseUri(), var7);
      Iterator var5 = var1.attributes().iterator();
      int var2 = 0;

      while(var5.hasNext()) {
         Attribute var3 = (Attribute)var5.next();
         if (this.whitelist.isSafeAttribute(var4, var1, var3)) {
            var7.put(var3);
         } else {
            ++var2;
         }
      }

      var7.addAll(this.whitelist.getEnforcedAttributes(var4));
      return new ElementMeta(var6, var2);
   }

   public Document clean(Document var1) {
      Validate.notNull(var1);
      Document var2 = Document.createShell(var1.baseUri());
      if (var1.body() != null) {
         this.copySafeNodes(var1.body(), var2.body());
      }

      return var2;
   }

   public boolean isValid(Document var1) {
      Validate.notNull(var1);
      Document var3 = Document.createShell(var1.baseUri());
      boolean var2;
      if (this.copySafeNodes(var1.body(), var3.body()) == 0 && var1.head().childNodes().size() == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isValidBodyHtml(String var1) {
      Document var5 = Document.createShell("");
      Document var3 = Document.createShell("");
      boolean var2 = true;
      ParseErrorList var4 = ParseErrorList.tracking(1);
      List var6 = Parser.parseFragment(var1, var3.body(), "", var4);
      var3.body().insertChildren(0, (Collection)var6);
      if (this.copySafeNodes(var3.body(), var5.body()) != 0 || var4.size() != 0) {
         var2 = false;
      }

      return var2;
   }

   private final class CleaningVisitor implements NodeVisitor {
      private Element destination;
      private int numDiscarded;
      private final Element root;
      final Cleaner this$0;

      private CleaningVisitor(Cleaner var1, Element var2, Element var3) {
         this.this$0 = var1;
         this.numDiscarded = 0;
         this.root = var2;
         this.destination = var3;
      }

      // $FF: synthetic method
      CleaningVisitor(Cleaner var1, Element var2, Element var3, Object var4) {
         this(var1, var2, var3);
      }

      public void head(Node var1, int var2) {
         if (var1 instanceof Element) {
            Element var3 = (Element)var1;
            if (this.this$0.whitelist.isSafeTag(var3.tagName())) {
               ElementMeta var7 = this.this$0.createSafeElement(var3);
               Element var4 = var7.el;
               this.destination.appendChild(var4);
               this.numDiscarded += var7.numAttribsDiscarded;
               this.destination = var4;
            } else if (var1 != this.root) {
               ++this.numDiscarded;
            }
         } else if (var1 instanceof TextNode) {
            TextNode var5 = new TextNode(((TextNode)var1).getWholeText());
            this.destination.appendChild(var5);
         } else if (var1 instanceof DataNode && this.this$0.whitelist.isSafeTag(var1.parent().nodeName())) {
            DataNode var6 = new DataNode(((DataNode)var1).getWholeData());
            this.destination.appendChild(var6);
         } else {
            ++this.numDiscarded;
         }

      }

      public void tail(Node var1, int var2) {
         if (var1 instanceof Element && this.this$0.whitelist.isSafeTag(var1.nodeName())) {
            this.destination = this.destination.parent();
         }

      }
   }

   private static class ElementMeta {
      Element el;
      int numAttribsDiscarded;

      ElementMeta(Element var1, int var2) {
         this.el = var1;
         this.numAttribsDiscarded = var2;
      }
   }
}
