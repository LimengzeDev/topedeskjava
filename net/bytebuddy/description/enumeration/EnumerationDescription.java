package net.bytebuddy.description.enumeration;

import java.util.ArrayList;
import java.util.List;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.description.NamedElement;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface EnumerationDescription extends NamedElement {
   TypeDescription getEnumerationType();

   String getValue();

   <T extends Enum<T>> T load(Class<T> var1);

   public abstract static class AbstractBase implements EnumerationDescription {
      private transient int hashCode;

      public boolean equals(@MaybeNull Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof EnumerationDescription)) {
            return false;
         } else {
            EnumerationDescription var3 = (EnumerationDescription)var1;
            if (!this.getEnumerationType().equals(var3.getEnumerationType()) || !this.getValue().equals(var3.getValue())) {
               var2 = false;
            }

            return var2;
         }
      }

      public String getActualName() {
         return this.getValue();
      }

      @CachedReturnPlugin.Enhance("hashCode")
      public int hashCode() {
         int var1;
         if (this.hashCode != 0) {
            var1 = 0;
         } else {
            var1 = this.getValue().hashCode() + this.getEnumerationType().hashCode() * 31;
         }

         if (var1 == 0) {
            var1 = this.hashCode;
         } else {
            this.hashCode = var1;
         }

         return var1;
      }

      public String toString() {
         return this.getValue();
      }
   }

   public static class ForLoadedEnumeration extends AbstractBase {
      private final Enum<?> value;

      public ForLoadedEnumeration(Enum<?> var1) {
         this.value = var1;
      }

      public static List<EnumerationDescription> asList(Enum<?>[] var0) {
         ArrayList var3 = new ArrayList(var0.length);
         int var2 = var0.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.add(new ForLoadedEnumeration(var0[var1]));
         }

         return var3;
      }

      public TypeDescription getEnumerationType() {
         return TypeDescription.ForLoadedType.of(this.value.getDeclaringClass());
      }

      public String getValue() {
         return this.value.name();
      }

      public <T extends Enum<T>> T load(Class<T> var1) {
         Enum var2;
         if (this.value.getDeclaringClass() == var1) {
            var2 = this.value;
         } else {
            var2 = Enum.valueOf(var1, this.value.name());
         }

         return var2;
      }
   }

   public static class Latent extends AbstractBase {
      private final TypeDescription enumerationType;
      private final String value;

      public Latent(TypeDescription var1, String var2) {
         this.enumerationType = var1;
         this.value = var2;
      }

      public TypeDescription getEnumerationType() {
         return this.enumerationType;
      }

      public String getValue() {
         return this.value;
      }

      public <T extends Enum<T>> T load(Class<T> var1) {
         if (this.enumerationType.represents(var1)) {
            return Enum.valueOf(var1, this.value);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append(var1);
            var2.append(" does not represent ");
            var2.append(this.enumerationType);
            throw new IllegalArgumentException(var2.toString());
         }
      }
   }
}
