package io.netty.handler.codec.xml;

public class XmlDTD {
   private final String text;

   public XmlDTD(String var1) {
      this.text = var1;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         XmlDTD var2 = (XmlDTD)var1;
         String var3 = this.text;
         String var4 = var2.text;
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
      String var2 = this.text;
      int var1;
      if (var2 != null) {
         var1 = var2.hashCode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public String text() {
      return this.text;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("XmlDTD{text='");
      var1.append(this.text);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
