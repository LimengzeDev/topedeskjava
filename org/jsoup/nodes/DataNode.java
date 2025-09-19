package org.jsoup.nodes;

import java.io.IOException;

public class DataNode extends LeafNode {
   public DataNode(String var1) {
      this.value = var1;
   }

   public DataNode(String var1, String var2) {
      this(var1);
   }

   public static DataNode createFromEncoded(String var0, String var1) {
      return new DataNode(Entities.unescape(var0));
   }

   public String getWholeData() {
      return this.coreValue();
   }

   public String nodeName() {
      return "#data";
   }

   void outerHtmlHead(Appendable var1, int var2, Document.OutputSettings var3) throws IOException {
      var1.append(this.getWholeData());
   }

   void outerHtmlTail(Appendable var1, int var2, Document.OutputSettings var3) {
   }

   public DataNode setWholeData(String var1) {
      this.coreValue(var1);
      return this;
   }

   public String toString() {
      return this.outerHtml();
   }
}
