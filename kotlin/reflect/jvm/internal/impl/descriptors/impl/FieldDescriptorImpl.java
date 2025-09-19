package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;

public final class FieldDescriptorImpl extends AnnotatedImpl implements FieldDescriptor {
   private final PropertyDescriptor correspondingProperty;

   public FieldDescriptorImpl(Annotations var1, PropertyDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "annotations");
      Intrinsics.checkNotNullParameter(var2, "correspondingProperty");
      super(var1);
      this.correspondingProperty = var2;
   }
}
