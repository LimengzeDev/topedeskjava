package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public final class TypeTable {
   private final List<ProtoBuf.Type> types;

   public TypeTable(ProtoBuf.TypeTable var1) {
      Intrinsics.checkNotNullParameter(var1, "typeTable");
      super();
      TypeTable var4 = (TypeTable)this;
      List var11 = var1.getTypeList();
      if (var1.hasFirstNullable()) {
         int var3 = var1.getFirstNullable();
         List var7 = var1.getTypeList();
         Intrinsics.checkNotNullExpressionValue(var7, "typeTable.typeList");
         Iterable var8 = (Iterable)var7;
         Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10)));
         int var2 = 0;

         for(Iterator var6 = var8.iterator(); var6.hasNext(); ++var2) {
            Object var9 = var6.next();
            if (var2 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            ProtoBuf.Type var12 = (ProtoBuf.Type)var9;
            ProtoBuf.Type var10 = var12;
            if (var2 >= var3) {
               var10 = var12.toBuilder().setNullable(true).build();
            }

            var5.add(var10);
         }

         var11 = (List)var5;
      }

      Intrinsics.checkNotNullExpressionValue(var11, "run {\n        val origin… else originalTypes\n    }");
      this.types = var11;
   }

   public final ProtoBuf.Type get(int var1) {
      return (ProtoBuf.Type)this.types.get(var1);
   }
}
