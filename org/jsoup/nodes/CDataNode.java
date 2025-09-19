package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.UncheckedIOException;

public class CDataNode extends TextNode {
   public CDataNode(String var1) {
      super(var1);
   }

   public String nodeName() {
      return "#cdata";
   }

   void outerHtmlHead(Appendable var1, int var2, Document.OutputSettings var3) throws IOException {
      var1.append("<![CDATA[").append(this.getWholeText());
   }

   void outerHtmlTail(Appendable var1, int var2, Document.OutputSettings var3) {
      try {
         var1.append("]]>");
      } catch (IOException var4) {
         throw new UncheckedIOException(var4);
      }
   }

   public String text() {
      return this.getWholeText();
   }
}
