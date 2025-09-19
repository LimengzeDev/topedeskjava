package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.StandardClassIds;

public final class FakePureImplementationsProvider {
   public static final FakePureImplementationsProvider INSTANCE;
   private static final Map<ClassId, ClassId> pureImplementationsClassIds;
   private static final Map<FqName, FqName> pureImplementationsFqNames;

   static {
      FakePureImplementationsProvider var0 = new FakePureImplementationsProvider();
      INSTANCE = var0;
      Map var1 = (Map)(new LinkedHashMap());
      pureImplementationsClassIds = var1;
      var0.implementedWith(StandardClassIds.INSTANCE.getMutableList(), var0.fqNameListOf("java.util.ArrayList", "java.util.LinkedList"));
      var0.implementedWith(StandardClassIds.INSTANCE.getMutableSet(), var0.fqNameListOf("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
      var0.implementedWith(StandardClassIds.INSTANCE.getMutableMap(), var0.fqNameListOf("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
      ClassId var2 = ClassId.topLevel(new FqName("java.util.function.Function"));
      Intrinsics.checkNotNullExpressionValue(var2, "topLevel(FqName(\"java.util.function.Function\"))");
      var0.implementedWith(var2, var0.fqNameListOf("java.util.function.UnaryOperator"));
      var2 = ClassId.topLevel(new FqName("java.util.function.BiFunction"));
      Intrinsics.checkNotNullExpressionValue(var2, "topLevel(FqName(\"java.util.function.BiFunction\"))");
      var0.implementedWith(var2, var0.fqNameListOf("java.util.function.BinaryOperator"));
      Collection var4 = (Collection)(new ArrayList(var1.size()));
      Iterator var6 = var1.entrySet().iterator();

      while(var6.hasNext()) {
         Map.Entry var3 = (Map.Entry)var6.next();
         ClassId var5 = (ClassId)var3.getKey();
         ClassId var7 = (ClassId)var3.getValue();
         var4.add(TuplesKt.to(var5.asSingleFqName(), var7.asSingleFqName()));
      }

      pureImplementationsFqNames = MapsKt.toMap((Iterable)((List)var4));
   }

   private FakePureImplementationsProvider() {
   }

   private final List<ClassId> fqNameListOf(String... var1) {
      Collection var4 = (Collection)(new ArrayList(var1.length));
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(ClassId.topLevel(new FqName(var1[var2])));
      }

      return (List)var4;
   }

   private final void implementedWith(ClassId var1, List<ClassId> var2) {
      Iterable var3 = (Iterable)var2;
      Map var6 = pureImplementationsClassIds;
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         Object var5 = var4.next();
         ClassId var7 = (ClassId)var5;
         var6.put(var5, var1);
      }

   }

   public final FqName getPurelyImplementedInterface(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "classFqName");
      return (FqName)pureImplementationsFqNames.get(var1);
   }
}
