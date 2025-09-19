package io.netty.handler.codec.xml;

public abstract class XmlContent {
   private final String data;

   protected XmlContent(String var1) {
      this.data = var1;
   }

   public String data() {
      return this.data;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         XmlContent var2 = (XmlContent)var1;
         String var3 = this.data;
         String var4 = var2.data;
         if (var3 != null) {
            if (!var3.equals(var4)) {
               return false;
            }
         } else if (var4 != null) {
            return false;
         }

         return true;
      } else {
         return false;
      }
   }

   public int hashCode() {
      String var2 = this.data;
      int var1;
      if (var2 != null) {
         var1 = var2.hashCode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("XmlContent{data='");
      var1.append(this.data);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
