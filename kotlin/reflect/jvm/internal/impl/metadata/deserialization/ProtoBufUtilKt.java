package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

public final class ProtoBufUtilKt {
   public static final <M extends GeneratedMessageLite.ExtendableMessage<M>, T> T getExtensionOrNull(GeneratedMessageLite.ExtendableMessage<M> var0, GeneratedMessageLite.GeneratedExtension<M, T> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "extension");
      Object var2;
      if (var0.hasExtension(var1)) {
         var2 = var0.getExtension(var1);
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final <M extends GeneratedMessageLite.ExtendableMessage<M>, T> T getExtensionOrNull(GeneratedMessageLite.ExtendableMessage<M> var0, GeneratedMessageLite.GeneratedExtension<M, List<T>> var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "extension");
      Object var3;
      if (var2 < var0.getExtensionCount(var1)) {
         var3 = var0.getExtension(var1, var2);
      } else {
         var3 = null;
      }

      return var3;
   }
}
