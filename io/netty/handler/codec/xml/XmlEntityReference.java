package io.netty.handler.codec.xml;

public class XmlEntityReference {
   private final String name;
   private final String text;

   public XmlEntityReference(String var1, String var2) {
      this.name = var1;
      this.text = var2;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         XmlEntityReference var3 = (XmlEntityReference)var1;
         String var2 = this.name;
         if (var2 != null) {
            if (!var2.equals(var3.name)) {
               return false;
            }
         } else if (var3.name != null) {
            return false;
         }

         var2 = this.text;
         String var4 = var3.text;
         if (var2 != null) {
            if (var2.equals(var4)) {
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
      String var3 = this.name;
      int var2 = 0;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      var3 = this.text;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 * 31 + var2;
   }

   public String name() {
      return this.name;
   }

   public String text() {
      return this.text;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("XmlEntityReference{name='");
      var1.append(this.name);
      var1.append('\'');
      var1.append(", text='");
      var1.append(this.text);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
