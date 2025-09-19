package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder;

public final class JavaClassDataFinder implements ClassDataFinder {
   private final DeserializedDescriptorResolver deserializedDescriptorResolver;
   private final KotlinClassFinder kotlinClassFinder;

   public JavaClassDataFinder(KotlinClassFinder var1, DeserializedDescriptorResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "kotlinClassFinder");
      Intrinsics.checkNotNullParameter(var2, "deserializedDescriptorResolver");
      super();
      this.kotlinClassFinder = var1;
      this.deserializedDescriptorResolver = var2;
   }

   public ClassData findClassData(ClassId var1) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      KotlinJvmBinaryClass var2 = KotlinClassFinderKt.findKotlinClass(this.kotlinClassFinder, var1);
      if (var2 == null) {
         return null;
      } else {
         Intrinsics.areEqual(var2.getClassId(), var1);
         return this.deserializedDescriptorResolver.readClassData$descriptors_jvm(var2);
      }
   }
}
