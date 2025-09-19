package net.bytebuddy.jar.asm.commons;

import java.util.Collections;
import java.util.Map;

public class SimpleRemapper extends Remapper {
   private final Map<String, String> mapping;

   public SimpleRemapper(String var1, String var2) {
      this.mapping = Collections.singletonMap(var1, var2);
   }

   public SimpleRemapper(Map<String, String> var1) {
      this.mapping = var1;
   }

   public String map(String var1) {
      return (String)this.mapping.get(var1);
   }

   public String mapAnnotationAttributeName(String var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append('.');
      var3.append(var2);
      var1 = this.map(var3.toString());
      if (var1 == null) {
         var1 = var2;
      }

      return var1;
   }

   public String mapFieldName(String var1, String var2, String var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append(var1);
      var4.append('.');
      var4.append(var2);
      var1 = this.map(var4.toString());
      if (var1 == null) {
         var1 = var2;
      }

      return var1;
   }

   public String mapInvokeDynamicMethodName(String var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append('.');
      var3.append(var1);
      var3.append(var2);
      var2 = this.map(var3.toString());
      if (var2 != null) {
         var1 = var2;
      }

      return var1;
   }

   public String mapMethodName(String var1, String var2, String var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append(var1);
      var4.append('.');
      var4.append(var2);
      var4.append(var3);
      var1 = this.map(var4.toString());
      if (var1 != null) {
         var2 = var1;
      }

      return var2;
   }
}
