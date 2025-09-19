package io.netty.handler.codec.xml;

import java.util.LinkedList;
import java.util.List;

public abstract class XmlElement {
   private final String name;
   private final String namespace;
   private final List<XmlNamespace> namespaces = new LinkedList();
   private final String prefix;

   protected XmlElement(String var1, String var2, String var3) {
      this.name = var1;
      this.namespace = var2;
      this.prefix = var3;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         XmlElement var3 = (XmlElement)var1;
         if (!this.name.equals(var3.name)) {
            return false;
         } else {
            String var2;
            label49: {
               var2 = this.namespace;
               if (var2 != null) {
                  if (var2.equals(var3.namespace)) {
                     break label49;
                  }
               } else if (var3.namespace == null) {
                  break label49;
               }

               return false;
            }

            List var5 = this.namespaces;
            if (var5 != null) {
               if (!var5.equals(var3.namespaces)) {
                  return false;
               }
            } else if (var3.namespaces != null) {
               return false;
            }

            var2 = this.prefix;
            String var4 = var3.prefix;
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
      int var4 = this.name.hashCode();
      String var5 = this.namespace;
      int var3 = 0;
      int var1;
      if (var5 != null) {
         var1 = var5.hashCode();
      } else {
         var1 = 0;
      }

      var5 = this.prefix;
      int var2;
      if (var5 != null) {
         var2 = var5.hashCode();
      } else {
         var2 = 0;
      }

      List var6 = this.namespaces;
      if (var6 != null) {
         var3 = var6.hashCode();
      }

      return ((var4 * 31 + var1) * 31 + var2) * 31 + var3;
   }

   public String name() {
      return this.name;
   }

   public String namespace() {
      return this.namespace;
   }

   public List<XmlNamespace> namespaces() {
      return this.namespaces;
   }

   public String prefix() {
      return this.prefix;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(", name='");
      var1.append(this.name);
      var1.append('\'');
      var1.append(", namespace='");
      var1.append(this.namespace);
      var1.append('\'');
      var1.append(", prefix='");
      var1.append(this.prefix);
      var1.append('\'');
      var1.append(", namespaces=");
      var1.append(this.namespaces);
      return var1.toString();
   }
}
