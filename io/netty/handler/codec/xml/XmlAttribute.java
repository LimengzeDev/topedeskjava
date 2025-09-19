package io.netty.handler.codec.xml;

public class XmlAttribute {
   private final String name;
   private final String namespace;
   private final String prefix;
   private final String type;
   private final String value;

   public XmlAttribute(String var1, String var2, String var3, String var4, String var5) {
      this.type = var1;
      this.name = var2;
      this.prefix = var3;
      this.namespace = var4;
      this.value = var5;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         XmlAttribute var3 = (XmlAttribute)var1;
         if (!this.name.equals(var3.name)) {
            return false;
         } else {
            String var2;
            label61: {
               var2 = this.namespace;
               if (var2 != null) {
                  if (var2.equals(var3.namespace)) {
                     break label61;
                  }
               } else if (var3.namespace == null) {
                  break label61;
               }

               return false;
            }

            label54: {
               var2 = this.prefix;
               if (var2 != null) {
                  if (var2.equals(var3.prefix)) {
                     break label54;
                  }
               } else if (var3.prefix == null) {
                  break label54;
               }

               return false;
            }

            var2 = this.type;
            if (var2 != null) {
               if (!var2.equals(var3.type)) {
                  return false;
               }
            } else if (var3.type != null) {
               return false;
            }

            var2 = this.value;
            String var4 = var3.value;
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
      String var6 = this.type;
      int var4 = 0;
      int var1;
      if (var6 != null) {
         var1 = var6.hashCode();
      } else {
         var1 = 0;
      }

      int var5 = this.name.hashCode();
      var6 = this.prefix;
      int var2;
      if (var6 != null) {
         var2 = var6.hashCode();
      } else {
         var2 = 0;
      }

      var6 = this.namespace;
      int var3;
      if (var6 != null) {
         var3 = var6.hashCode();
      } else {
         var3 = 0;
      }

      var6 = this.value;
      if (var6 != null) {
         var4 = var6.hashCode();
      }

      return (((var1 * 31 + var5) * 31 + var2) * 31 + var3) * 31 + var4;
   }

   public String name() {
      return this.name;
   }

   public String namespace() {
      return this.namespace;
   }

   public String prefix() {
      return this.prefix;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("XmlAttribute{type='");
      var1.append(this.type);
      var1.append('\'');
      var1.append(", name='");
      var1.append(this.name);
      var1.append('\'');
      var1.append(", prefix='");
      var1.append(this.prefix);
      var1.append('\'');
      var1.append(", namespace='");
      var1.append(this.namespace);
      var1.append('\'');
      var1.append(", value='");
      var1.append(this.value);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }

   public String type() {
      return this.type;
   }

   public String value() {
      return this.value;
   }
}
