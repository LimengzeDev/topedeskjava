package io.netty.handler.codec.xml;

public class XmlElementEnd extends XmlElement {
   public XmlElementEnd(String var1, String var2, String var3) {
      super(var1, var2, var3);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("XmlElementStart{");
      var1.append(super.toString());
      var1.append("} ");
      return var1.toString();
   }
}
