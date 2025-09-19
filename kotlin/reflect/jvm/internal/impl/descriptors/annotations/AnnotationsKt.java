package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.internal.Intrinsics;

public final class AnnotationsKt {
   public static final Annotations composeAnnotations(Annotations var0, Annotations var1) {
      Intrinsics.checkNotNullParameter(var0, "first");
      Intrinsics.checkNotNullParameter(var1, "second");
      if (var0.isEmpty()) {
         var0 = var1;
      } else if (!var1.isEmpty()) {
         var0 = (Annotations)(new CompositeAnnotations(new Annotations[]{var0, var1}));
      }

      return var0;
   }
}
