package net.bytebuddy.description.annotation;

import java.util.Arrays;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface AnnotationSource {
   AnnotationList getDeclaredAnnotations();

   public static enum Empty implements AnnotationSource {
      private static final Empty[] $VALUES;
      INSTANCE;

      static {
         Empty var0 = new Empty("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Empty[]{var0};
      }

      public AnnotationList getDeclaredAnnotations() {
         return new AnnotationList.Empty();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Explicit implements AnnotationSource {
      private final List<? extends AnnotationDescription> annotations;

      public Explicit(List<? extends AnnotationDescription> var1) {
         this.annotations = var1;
      }

      public Explicit(AnnotationDescription... var1) {
         this(Arrays.asList(var1));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.annotations.equals(((Explicit)var1).annotations);
         }
      }

      public AnnotationList getDeclaredAnnotations() {
         return new AnnotationList.Explicit(this.annotations);
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.annotations.hashCode();
      }
   }
}
