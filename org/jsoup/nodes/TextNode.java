package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.helper.StringUtil;
import org.jsoup.helper.Validate;

public class TextNode extends LeafNode {
   public TextNode(String var1) {
      this.value = var1;
   }

   public TextNode(String var1, String var2) {
      this(var1);
   }

   public static TextNode createFromEncoded(String var0) {
      return new TextNode(Entities.unescape(var0));
   }

   public static TextNode createFromEncoded(String var0, String var1) {
      return new TextNode(Entities.unescape(var0));
   }

   static boolean lastCharIsWhitespace(StringBuilder var0) {
      int var1 = var0.length();
      boolean var2 = true;
      if (var1 == 0 || var0.charAt(var0.length() - 1) != ' ') {
         var2 = false;
      }

      return var2;
   }

   static String normaliseWhitespace(String var0) {
      return StringUtil.normaliseWhitespace(var0);
   }

   static String stripLeadingWhitespace(String var0) {
      return var0.replaceFirst("^\\s+", "");
   }

   public String getWholeText() {
      return this.coreValue();
   }

   public boolean isBlank() {
      return StringUtil.isBlank(this.coreValue());
   }

   public String nodeName() {
      return "#text";
   }

   void outerHtmlHead(Appendable var1, int var2, Document.OutputSettings var3) throws IOException {
      if (var3.prettyPrint() && (this.siblingIndex() == 0 && this.parentNode instanceof Element && ((Element)this.parentNode).tag().formatAsBlock() && !this.isBlank() || var3.outline() && this.siblingNodes().size() > 0 && !this.isBlank())) {
         this.indent(var1, var2, var3);
      }

      boolean var4;
      if (var3.prettyPrint() && this.parent() instanceof Element && !Element.preserveWhitespace(this.parent())) {
         var4 = true;
      } else {
         var4 = false;
      }

      Entities.escape(var1, this.coreValue(), var3, false, var4, false);
   }

   void outerHtmlTail(Appendable var1, int var2, Document.OutputSettings var3) {
   }

   public TextNode splitText(int var1) {
      String var4 = this.coreValue();
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Validate.isTrue(var2, "Split offset must be not be negative");
      if (var1 < var4.length()) {
         var2 = true;
      } else {
         var2 = false;
      }

      Validate.isTrue(var2, "Split offset must not be greater than current text length");
      String var3 = var4.substring(0, var1);
      var4 = var4.substring(var1);
      this.text(var3);
      TextNode var5 = new TextNode(var4);
      if (this.parent() != null) {
         this.parent().addChildren(this.siblingIndex() + 1, var5);
      }

      return var5;
   }

   public String text() {
      return StringUtil.normaliseWhitespace(this.getWholeText());
   }

   public TextNode text(String var1) {
      this.coreValue(var1);
      return this;
   }

   public String toString() {
      return this.outerHtml();
   }
}
