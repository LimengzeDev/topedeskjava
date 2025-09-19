package io.netty.handler.codec.xml;

public class XmlProcessingInstruction {
   private final String data;
   private final String target;

   public XmlProcessingInstruction(String var1, String var2) {
      this.data = var1;
      this.target = var2;
   }

   public String data() {
      return this.data;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         XmlProcessingInstruction var2 = (XmlProcessingInstruction)var1;
         String var3 = this.data;
         if (var3 != null) {
            if (!var3.equals(var2.data)) {
               return false;
            }
         } else if (var2.data != null) {
            return false;
         }

         var3 = this.target;
         String var4 = var2.target;
         if (var3 != null) {
            if (var3.equals(var4)) {
               return true;
            }
         } else if (var4 == null) {
            return true;
         }

         return false;
      } else {
         return false;
      }
   }

   public int hashCode() {
      String var3 = this.data;
      int var2 = 0;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      var3 = this.target;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 * 31 + var2;
   }

   public String target() {
      return this.target;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("XmlProcessingInstruction{data='");
      var1.append(this.data);
      var1.append('\'');
      var1.append(", target='");
      var1.append(this.target);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
