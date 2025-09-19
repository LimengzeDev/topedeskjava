package net.bytebuddy.dynamic.scaffold.inline;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface MethodNameTransformer {
   String transform(MethodDescription var1);

   @HashCodeAndEqualsPlugin.Enhance
   public static class Prefixing implements MethodNameTransformer {
      private static final String DEFAULT_PREFIX = "original";
      private final String prefix;

      public Prefixing() {
         this("original");
      }

      public Prefixing(String var1) {
         this.prefix = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.prefix.equals(((Prefixing)var1).prefix);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.prefix.hashCode();
      }

      public String transform(MethodDescription var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.prefix);
         var2.append(var1.getInternalName());
         return var2.toString();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Suffixing implements MethodNameTransformer {
      private static final String DEFAULT_SUFFIX = "original$";
      private final String suffix;

      public Suffixing(String var1) {
         this.suffix = var1;
      }

      public static MethodNameTransformer withRandomSuffix() {
         StringBuilder var0 = new StringBuilder();
         var0.append("original$");
         var0.append(RandomString.make());
         return new Suffixing(var0.toString());
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.suffix.equals(((Suffixing)var1).suffix);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.suffix.hashCode();
      }

      public String transform(MethodDescription var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1.getInternalName());
         var2.append("$");
         var2.append(this.suffix);
         return var2.toString();
      }
   }
}
