package net.bytebuddy.implementation.auxiliary;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.SyntheticState;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.implementation.MethodAccessorFactory;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface AuxiliaryType {
   ModifierContributor.ForType[] DEFAULT_TYPE_MODIFIER = new ModifierContributor.ForType[]{SyntheticState.SYNTHETIC};

   String getSuffix();

   DynamicType make(String var1, ClassFileVersion var2, MethodAccessorFactory var3);

   public interface NamingStrategy {
      String name(TypeDescription var1, AuxiliaryType var2);

      public static class Enumerating implements NamingStrategy {
         private final String suffix;

         public Enumerating(String var1) {
            this.suffix = var1;
         }

         public String name(TypeDescription var1, AuxiliaryType var2) {
            StringBuilder var3 = new StringBuilder();
            var3.append(var1.getName());
            var3.append("$");
            var3.append(this.suffix);
            var3.append("$");
            var3.append(RandomString.hashOf(var2));
            return var3.toString();
         }
      }

      public static class Suffixing implements NamingStrategy {
         private final String suffix;

         public Suffixing(String var1) {
            this.suffix = var1;
         }

         public String name(TypeDescription var1, AuxiliaryType var2) {
            StringBuilder var3 = new StringBuilder();
            var3.append(var1.getName());
            var3.append("$");
            var3.append(this.suffix);
            var3.append("$");
            var3.append(var2.getSuffix());
            return var3.toString();
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class SuffixingRandom implements NamingStrategy {
         @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
         private final RandomString randomString;
         private final String suffix;

         public SuffixingRandom(String var1) {
            this.suffix = var1;
            this.randomString = new RandomString();
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.suffix.equals(((SuffixingRandom)var1).suffix);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.suffix.hashCode();
         }

         public String name(TypeDescription var1, AuxiliaryType var2) {
            StringBuilder var3 = new StringBuilder();
            var3.append(var1.getName());
            var3.append("$");
            var3.append(this.suffix);
            var3.append("$");
            var3.append(this.randomString.nextString());
            return var3.toString();
         }
      }
   }

   @Retention(RetentionPolicy.CLASS)
   @Target({ElementType.TYPE})
   public @interface SignatureRelevant {
   }
}
