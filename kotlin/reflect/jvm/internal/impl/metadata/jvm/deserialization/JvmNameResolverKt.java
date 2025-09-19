package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;

public final class JvmNameResolverKt {
   public static final List<JvmProtoBuf.StringTableTypes.Record> toExpandedRecordsList(List<JvmProtoBuf.StringTableTypes.Record> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ArrayList var3 = new ArrayList();
      var3.ensureCapacity(var0.size());
      Iterator var4 = var0.iterator();

      while(var4.hasNext()) {
         JvmProtoBuf.StringTableTypes.Record var5 = (JvmProtoBuf.StringTableTypes.Record)var4.next();
         int var2 = var5.getRange();

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.add(var5);
         }
      }

      var3.trimToSize();
      return (List)var3;
   }
}
