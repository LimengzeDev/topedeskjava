package org.jsoup.nodes;

import java.io.IOException;
import java.util.Iterator;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;

public class XmlDeclaration extends LeafNode {
   private final boolean isProcessingInstruction;

   public XmlDeclaration(String var1, String var2, boolean var3) {
      this(var1, var3);
   }

   public XmlDeclaration(String var1, boolean var2) {
      Validate.notNull(var1);
      this.value = var1;
      this.isProcessingInstruction = var2;
   }

   private void getWholeDeclaration(Appendable var1, Document.OutputSettings var2) throws IOException {
      Iterator var3 = this.attributes().iterator();

      while(var3.hasNext()) {
         Attribute var4 = (Attribute)var3.next();
         if (!var4.getKey().equals(this.nodeName())) {
            var1.append(' ');
            var4.html(var1, var2);
         }
      }

   }

   public String getWholeDeclaration() {
      StringBuilder var1 = new StringBuilder();

      try {
         Document.OutputSettings var2 = new Document.OutputSettings();
         this.getWholeDeclaration(var1, var2);
      } catch (IOException var3) {
         throw new SerializationException(var3);
      }

      return var1.toString().trim();
   }

   public String name() {
      return this.coreValue();
   }

   public String nodeName() {
      return "#declaration";
   }

   void outerHtmlHead(Appendable var1, int var2, Document.OutputSettings var3) throws IOException {
      Appendable var7 = var1.append("<");
      boolean var4 = this.isProcessingInstruction;
      String var6 = "!";
      String var5;
      if (var4) {
         var5 = "!";
      } else {
         var5 = "?";
      }

      var7.append(var5).append(this.coreValue());
      this.getWholeDeclaration(var1, var3);
      String var8;
      if (this.isProcessingInstruction) {
         var8 = var6;
      } else {
         var8 = "?";
      }

      var1.append(var8).append(">");
   }

   void outerHtmlTail(Appendable var1, int var2, Document.OutputSettings var3) {
   }

   public String toString() {
      return this.outerHtml();
   }
}
