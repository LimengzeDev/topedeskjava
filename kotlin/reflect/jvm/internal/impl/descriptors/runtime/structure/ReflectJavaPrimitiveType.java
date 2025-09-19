package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

public final class ReflectJavaPrimitiveType extends ReflectJavaType implements JavaPrimitiveType {
   private final Collection<JavaAnnotation> annotations;
   private final boolean isDeprecatedInJavaDoc;
   private final Class<?> reflectType;

   public ReflectJavaPrimitiveType(Class<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "reflectType");
      super();
      this.reflectType = var1;
      this.annotations = (Collection)CollectionsKt.emptyList();
   }

   public Collection<JavaAnnotation> getAnnotations() {
      return this.annotations;
   }

   protected Class<?> getReflectType() {
      return this.reflectType;
   }

   public PrimitiveType getType() {
      PrimitiveType var1;
      if (Intrinsics.areEqual(this.getReflectType(), Void.TYPE)) {
         var1 = null;
      } else {
         var1 = JvmPrimitiveType.get(this.getReflectType().getName()).getPrimitiveType();
      }

      return var1;
   }

   public boolean isDeprecatedInJavaDoc() {
      return this.isDeprecatedInJavaDoc;
   }
}
