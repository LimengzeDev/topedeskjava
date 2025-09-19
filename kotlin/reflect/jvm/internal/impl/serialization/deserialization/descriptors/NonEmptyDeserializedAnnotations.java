package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class NonEmptyDeserializedAnnotations extends DeserializedAnnotations {
   public NonEmptyDeserializedAnnotations(StorageManager var1, Function0<? extends List<? extends AnnotationDescriptor>> var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "compute");
      super(var1, var2);
   }

   public boolean isEmpty() {
      return false;
   }
}
