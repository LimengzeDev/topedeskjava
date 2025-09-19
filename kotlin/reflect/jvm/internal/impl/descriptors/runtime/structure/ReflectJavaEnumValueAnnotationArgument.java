package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ReflectJavaEnumValueAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaEnumValueAnnotationArgument {
   private final Enum<?> value;

   public ReflectJavaEnumValueAnnotationArgument(Name var1, Enum<?> var2) {
      Intrinsics.checkNotNullParameter(var2, "value");
      super(var1, (DefaultConstructorMarker)null);
      this.value = var2;
   }

   public Name getEntryName() {
      return Name.identifier(this.value.name());
   }

   public ClassId getEnumClassId() {
      Class var1 = this.value.getClass();
      if (!var1.isEnum()) {
         var1 = var1.getEnclosingClass();
      }

      Intrinsics.checkNotNullExpressionValue(var1, "enumClass");
      return ReflectClassUtilKt.getClassId(var1);
   }
}
