package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class CompanionObjectMapping {
   public static final CompanionObjectMapping INSTANCE = new CompanionObjectMapping();
   private static final Set<ClassId> classIds;

   static {
      Iterable var1 = (Iterable)PrimitiveType.NUMBER_TYPES;
      Collection var0 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         var0.add(StandardNames.getPrimitiveFqName((PrimitiveType)var3.next()));
      }

      Collection var4 = (Collection)((List)var0);
      FqName var2 = StandardNames.FqNames.string.toSafe();
      Intrinsics.checkNotNullExpressionValue(var2, "string.toSafe()");
      var4 = (Collection)CollectionsKt.plus(var4, var2);
      var2 = StandardNames.FqNames._boolean.toSafe();
      Intrinsics.checkNotNullExpressionValue(var2, "_boolean.toSafe()");
      var0 = (Collection)CollectionsKt.plus(var4, var2);
      FqName var5 = StandardNames.FqNames._enum.toSafe();
      Intrinsics.checkNotNullExpressionValue(var5, "_enum.toSafe()");
      var1 = (Iterable)CollectionsKt.plus(var0, var5);
      var0 = (Collection)(new LinkedHashSet());
      var3 = var1.iterator();

      while(var3.hasNext()) {
         var0.add(ClassId.topLevel((FqName)var3.next()));
      }

      classIds = (Set)var0;
   }

   private CompanionObjectMapping() {
   }

   public final Set<ClassId> allClassesWithIntrinsicCompanions() {
      return classIds;
   }

   public final Set<ClassId> getClassIds() {
      return classIds;
   }
}
