package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Type;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassObjectAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ReflectJavaClassObjectAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaClassObjectAnnotationArgument {
   private final Class<?> klass;

   public ReflectJavaClassObjectAnnotationArgument(Name var1, Class<?> var2) {
      Intrinsics.checkNotNullParameter(var2, "klass");
      super(var1, (DefaultConstructorMarker)null);
      this.klass = var2;
   }

   public JavaType getReferencedType() {
      return (JavaType)ReflectJavaType.Factory.create((Type)this.klass);
   }
}
