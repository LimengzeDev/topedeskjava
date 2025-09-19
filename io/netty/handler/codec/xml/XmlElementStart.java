package io.netty.handler.codec.xml;

import java.util.LinkedList;
import java.util.List;

public class XmlElementStart extends XmlElement {
   private final List<XmlAttribute> attributes = new LinkedList();

   public XmlElementStart(String var1, String var2, String var3) {
      super(var1, var2, var3);
   }

   public List<XmlAttribute> attributes() {
      return this.attributes;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         if (!super.equals(var1)) {
            return false;
         } else {
            XmlElementStart var2 = (XmlElementStart)var1;
            List var3 = this.attributes;
            List var4 = var2.attributes;
            if (var3 != null) {
               if (!var3.equals(var4)) {
                  return false;
               }
            } else if (var4 != null) {
               return false;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public int hashCode() {
      int var2 = super.hashCode();
      List var3 = this.attributes;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      return var2 * 31 + var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("XmlElementStart{attributes=");
      var1.append(this.attributes);
      var1.append(super.toString());
      var1.append("} ");
      return var1.toString();
   }
}
