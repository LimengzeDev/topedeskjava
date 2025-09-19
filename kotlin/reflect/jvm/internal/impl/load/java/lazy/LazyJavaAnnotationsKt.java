package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;

public final class LazyJavaAnnotationsKt {
   public static final Annotations resolveAnnotations(LazyJavaResolverContext var0, JavaAnnotationOwner var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "annotationsOwner");
      return (Annotations)(new LazyJavaAnnotations(var0, var1, false, 4, (DefaultConstructorMarker)null));
   }
}
