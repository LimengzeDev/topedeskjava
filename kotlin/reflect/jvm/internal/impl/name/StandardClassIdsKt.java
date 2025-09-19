package kotlin.reflect.jvm.internal.impl.name;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class StandardClassIdsKt {
   private static final FqName JAVA_LANG_ANNOTATION_PACKAGE;
   private static final FqName JAVA_LANG_PACKAGE;

   static {
      FqName var0 = new FqName("java.lang");
      JAVA_LANG_PACKAGE = var0;
      var0 = var0.child(Name.identifier("annotation"));
      Intrinsics.checkNotNullExpressionValue(var0, "JAVA_LANG_PACKAGE.child(…identifier(\"annotation\"))");
      JAVA_LANG_ANNOTATION_PACKAGE = var0;
   }

   // $FF: synthetic method
   public static final ClassId access$annotationId(String var0) {
      return annotationId(var0);
   }

   // $FF: synthetic method
   public static final ClassId access$baseId(String var0) {
      return baseId(var0);
   }

   // $FF: synthetic method
   public static final ClassId access$collectionsId(String var0) {
      return collectionsId(var0);
   }

   // $FF: synthetic method
   public static final ClassId access$coroutinesId(String var0) {
      return coroutinesId(var0);
   }

   // $FF: synthetic method
   public static final Map access$inverseMap(Map var0) {
      return inverseMap(var0);
   }

   // $FF: synthetic method
   public static final ClassId access$primitiveArrayId(Name var0) {
      return primitiveArrayId(var0);
   }

   // $FF: synthetic method
   public static final ClassId access$rangesId(String var0) {
      return rangesId(var0);
   }

   // $FF: synthetic method
   public static final ClassId access$reflectId(String var0) {
      return reflectId(var0);
   }

   // $FF: synthetic method
   public static final ClassId access$unsignedId(ClassId var0) {
      return unsignedId(var0);
   }

   private static final ClassId annotationId(String var0) {
      return new ClassId(StandardClassIds.INSTANCE.getBASE_ANNOTATION_PACKAGE(), Name.identifier(var0));
   }

   private static final ClassId baseId(String var0) {
      return new ClassId(StandardClassIds.INSTANCE.getBASE_KOTLIN_PACKAGE(), Name.identifier(var0));
   }

   private static final ClassId collectionsId(String var0) {
      return new ClassId(StandardClassIds.INSTANCE.getBASE_COLLECTIONS_PACKAGE(), Name.identifier(var0));
   }

   private static final ClassId coroutinesId(String var0) {
      return new ClassId(StandardClassIds.INSTANCE.getBASE_COROUTINES_PACKAGE(), Name.identifier(var0));
   }

   private static final <K, V> Map<V, K> inverseMap(Map<K, ? extends V> var0) {
      Iterable var1 = (Iterable)var0.entrySet();
      var0 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var1, 10)), 16)));
      Iterator var4 = var1.iterator();

      while(var4.hasNext()) {
         Map.Entry var2 = (Map.Entry)var4.next();
         Object var3 = var2.getKey();
         Pair var5 = TuplesKt.to(var2.getValue(), var3);
         var0.put(var5.getFirst(), var5.getSecond());
      }

      return var0;
   }

   private static final ClassId primitiveArrayId(Name var0) {
      FqName var1 = StandardClassIds.INSTANCE.getArray().getPackageFqName();
      StringBuilder var2 = new StringBuilder();
      var2.append(var0.getIdentifier());
      var2.append(StandardClassIds.INSTANCE.getArray().getShortClassName().getIdentifier());
      return new ClassId(var1, Name.identifier(var2.toString()));
   }

   private static final ClassId rangesId(String var0) {
      return new ClassId(StandardClassIds.INSTANCE.getBASE_RANGES_PACKAGE(), Name.identifier(var0));
   }

   private static final ClassId reflectId(String var0) {
      return new ClassId(StandardClassIds.INSTANCE.getBASE_REFLECT_PACKAGE(), Name.identifier(var0));
   }

   private static final ClassId unsignedId(ClassId var0) {
      FqName var2 = StandardClassIds.INSTANCE.getBASE_KOTLIN_PACKAGE();
      StringBuilder var1 = new StringBuilder();
      var1.append('U');
      var1.append(var0.getShortClassName().getIdentifier());
      return new ClassId(var2, Name.identifier(var1.toString()));
   }
}
