package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;

public final class JvmNameResolver extends JvmNameResolverBase {
   private final JvmProtoBuf.StringTableTypes types;

   public JvmNameResolver(JvmProtoBuf.StringTableTypes var1, String[] var2) {
      Intrinsics.checkNotNullParameter(var1, "types");
      Intrinsics.checkNotNullParameter(var2, "strings");
      List var3 = var1.getLocalNameList();
      Set var5;
      if (var3.isEmpty()) {
         var5 = SetsKt.emptySet();
      } else {
         Intrinsics.checkNotNullExpressionValue(var3, "");
         var5 = CollectionsKt.toSet((Iterable)var3);
      }

      List var4 = var1.getRecordList();
      Intrinsics.checkNotNullExpressionValue(var4, "types.recordList");
      super(var2, var5, JvmNameResolverKt.toExpandedRecordsList(var4));
      this.types = var1;
   }
}
