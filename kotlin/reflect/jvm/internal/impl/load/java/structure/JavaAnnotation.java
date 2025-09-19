package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

public interface JavaAnnotation extends JavaElement {
   Collection<JavaAnnotationArgument> getArguments();

   ClassId getClassId();

   boolean isFreshlySupportedTypeUseAnnotation();

   boolean isIdeExternalAnnotation();

   JavaClass resolve();

   public static final class DefaultImpls {
      public static boolean isFreshlySupportedTypeUseAnnotation(JavaAnnotation var0) {
         return false;
      }

      public static boolean isIdeExternalAnnotation(JavaAnnotation var0) {
         return false;
      }
   }
}
