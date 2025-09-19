package net.bytebuddy.description.type;

import net.bytebuddy.description.NamedElement;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationSource;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface PackageDescription extends NamedElement.WithRuntimeName, AnnotationSource {
   PackageDescription DEFAULT = new Simple("");
   String PACKAGE_CLASS_NAME = "package-info";
   int PACKAGE_MODIFIERS = 5632;
   @AlwaysNull
   PackageDescription UNDEFINED = null;

   boolean contains(TypeDescription var1);

   boolean isDefault();

   public abstract static class AbstractBase implements PackageDescription {
      public boolean contains(TypeDescription var1) {
         return this.equals(var1.getPackage());
      }

      public boolean equals(@MaybeNull Object var1) {
         boolean var2;
         if (this == var1 || var1 instanceof PackageDescription && this.getName().equals(((PackageDescription)var1).getName())) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public String getActualName() {
         return this.getName();
      }

      public String getInternalName() {
         return this.getName().replace('.', '/');
      }

      public int hashCode() {
         return this.getName().hashCode();
      }

      public boolean isDefault() {
         return this.getName().equals("");
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("package ");
         var1.append(this.getName());
         return var1.toString();
      }
   }

   public static class ForLoadedPackage extends AbstractBase {
      private final Package aPackage;

      public ForLoadedPackage(Package var1) {
         this.aPackage = var1;
      }

      public AnnotationList getDeclaredAnnotations() {
         return new AnnotationList.ForLoadedAnnotations(this.aPackage.getDeclaredAnnotations());
      }

      public String getName() {
         return this.aPackage.getName();
      }
   }

   public static class Simple extends AbstractBase {
      private final String name;

      public Simple(String var1) {
         this.name = var1;
      }

      public AnnotationList getDeclaredAnnotations() {
         return new AnnotationList.Empty();
      }

      public String getName() {
         return this.name;
      }
   }
}
