package io.netty.handler.codec.xml;

public class XmlNamespace {
   private final String prefix;
   private final String uri;

   public XmlNamespace(String var1, String var2) {
      this.prefix = var1;
      this.uri = var2;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         XmlNamespace var2 = (XmlNamespace)var1;
         String var3 = this.prefix;
         if (var3 != null) {
            if (!var3.equals(var2.prefix)) {
               return false;
            }
         } else if (var2.prefix != null) {
            return false;
         }

         var3 = this.uri;
         String var4 = var2.uri;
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
      String var3 = this.prefix;
      int var2 = 0;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      var3 = this.uri;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 * 31 + var2;
   }

   public String prefix() {
      return this.prefix;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("XmlNamespace{prefix='");
      var1.append(this.prefix);
      var1.append('\'');
      var1.append(", uri='");
      var1.append(this.uri);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }

   public String uri() {
      return this.uri;
   }
}
