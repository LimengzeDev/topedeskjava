package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class BuiltinSpecialProperties {
   private static final Map<Name, List<Name>> GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP;
   public static final BuiltinSpecialProperties INSTANCE = new BuiltinSpecialProperties();
   private static final Map<FqName, Name> PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP;
   private static final Set<FqName> SPECIAL_FQ_NAMES;
   private static final Set<Name> SPECIAL_SHORT_NAMES;

   static {
      Map var0 = MapsKt.mapOf(new Pair[]{TuplesKt.to(BuiltinSpecialPropertiesKt.access$childSafe(StandardNames.FqNames._enum, "name"), Name.identifier("name")), TuplesKt.to(BuiltinSpecialPropertiesKt.access$childSafe(StandardNames.FqNames._enum, "ordinal"), Name.identifier("ordinal")), TuplesKt.to(BuiltinSpecialPropertiesKt.access$child(StandardNames.FqNames.collection, "size"), Name.identifier("size")), TuplesKt.to(BuiltinSpecialPropertiesKt.access$child(StandardNames.FqNames.map, "size"), Name.identifier("size")), TuplesKt.to(BuiltinSpecialPropertiesKt.access$childSafe(StandardNames.FqNames.charSequence, "length"), Name.identifier("length")), TuplesKt.to(BuiltinSpecialPropertiesKt.access$child(StandardNames.FqNames.map, "keys"), Name.identifier("keySet")), TuplesKt.to(BuiltinSpecialPropertiesKt.access$child(StandardNames.FqNames.map, "values"), Name.identifier("values")), TuplesKt.to(BuiltinSpecialPropertiesKt.access$child(StandardNames.FqNames.map, "entries"), Name.identifier("entrySet"))});
      PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP = var0;
      Iterable var1 = (Iterable)var0.entrySet();
      Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
      Iterator var9 = var1.iterator();

      Map.Entry var2;
      while(var9.hasNext()) {
         var2 = (Map.Entry)var9.next();
         var6.add(new Pair(((FqName)var2.getKey()).shortName(), var2.getValue()));
      }

      Iterable var7 = (Iterable)((List)var6);
      Map var11 = (Map)(new LinkedHashMap());

      Pair var5;
      Object var8;
      for(Iterator var4 = var7.iterator(); var4.hasNext(); ((List)var8).add((Name)var5.getFirst())) {
         var5 = (Pair)var4.next();
         Name var3 = (Name)var5.getSecond();
         Object var10 = var11.get(var3);
         var8 = var10;
         if (var10 == null) {
            var8 = (List)(new ArrayList());
            var11.put(var3, var8);
         }
      }

      var0 = (Map)(new LinkedHashMap(MapsKt.mapCapacity(var11.size())));
      var9 = ((Iterable)var11.entrySet()).iterator();

      while(var9.hasNext()) {
         var2 = (Map.Entry)var9.next();
         var0.put(var2.getKey(), CollectionsKt.distinct((Iterable)var2.getValue()));
      }

      GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP = var0;
      Set var12 = PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP.keySet();
      SPECIAL_FQ_NAMES = var12;
      var1 = (Iterable)var12;
      var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
      var9 = var1.iterator();

      while(var9.hasNext()) {
         var6.add(((FqName)var9.next()).shortName());
      }

      SPECIAL_SHORT_NAMES = CollectionsKt.toSet((Iterable)((List)var6));
   }

   private BuiltinSpecialProperties() {
   }

   public final Map<FqName, Name> getPROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP() {
      return PROPERTY_FQ_NAME_TO_JVM_GETTER_NAME_MAP;
   }

   public final List<Name> getPropertyNameCandidatesBySpecialGetterName(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name1");
      List var2 = (List)GETTER_JVM_NAME_TO_PROPERTIES_SHORT_NAME_MAP.get(var1);
      List var3 = var2;
      if (var2 == null) {
         var3 = CollectionsKt.emptyList();
      }

      return var3;
   }

   public final Set<FqName> getSPECIAL_FQ_NAMES() {
      return SPECIAL_FQ_NAMES;
   }

   public final Set<Name> getSPECIAL_SHORT_NAMES() {
      return SPECIAL_SHORT_NAMES;
   }
}
