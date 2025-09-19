package io.netty.handler.codec.xml;

public class XmlDocumentStart {
   private final String encoding;
   private final String encodingScheme;
   private final boolean standalone;
   private final String version;

   public XmlDocumentStart(String var1, String var2, boolean var3, String var4) {
      this.encoding = var1;
      this.version = var2;
      this.standalone = var3;
      this.encodingScheme = var4;
   }

   public String encoding() {
      return this.encoding;
   }

   public String encodingScheme() {
      return this.encodingScheme;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         XmlDocumentStart var3 = (XmlDocumentStart)var1;
         if (this.standalone != var3.standalone) {
            return false;
         } else {
            String var2;
            label49: {
               var2 = this.encoding;
               if (var2 != null) {
                  if (var2.equals(var3.encoding)) {
                     break label49;
                  }
               } else if (var3.encoding == null) {
                  break label49;
               }

               return false;
            }

            var2 = this.encodingScheme;
            if (var2 != null) {
               if (!var2.equals(var3.encodingScheme)) {
                  return false;
               }
            } else if (var3.encodingScheme != null) {
               return false;
            }

            var2 = this.version;
            String var4 = var3.version;
            if (var2 != null) {
               if (!var2.equals(var4)) {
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
      String var5 = this.encoding;
      int var3 = 0;
      int var1;
      if (var5 != null) {
         var1 = var5.hashCode();
      } else {
         var1 = 0;
      }

      var5 = this.version;
      int var2;
      if (var5 != null) {
         var2 = var5.hashCode();
      } else {
         var2 = 0;
      }

      byte var4 = this.standalone;
      var5 = this.encodingScheme;
      if (var5 != null) {
         var3 = var5.hashCode();
      }

      return ((var1 * 31 + var2) * 31 + var4) * 31 + var3;
   }

   public boolean standalone() {
      return this.standalone;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("XmlDocumentStart{encoding='");
      var1.append(this.encoding);
      var1.append('\'');
      var1.append(", version='");
      var1.append(this.version);
      var1.append('\'');
      var1.append(", standalone=");
      var1.append(this.standalone);
      var1.append(", encodingScheme='");
      var1.append(this.encodingScheme);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }

   public String version() {
      return this.version;
   }
}
