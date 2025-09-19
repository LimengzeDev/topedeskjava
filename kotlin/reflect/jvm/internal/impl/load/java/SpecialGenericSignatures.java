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
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

public class SpecialGenericSignatures {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final List<String> ERASED_COLLECTION_PARAMETER_NAMES;
   private static final List<Companion.NameAndSignature> ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES;
   private static final List<String> ERASED_COLLECTION_PARAMETER_SIGNATURES;
   private static final Set<Name> ERASED_VALUE_PARAMETERS_SHORT_NAMES;
   private static final Set<String> ERASED_VALUE_PARAMETERS_SIGNATURES;
   private static final Map<Companion.NameAndSignature, TypeSafeBarrierDescription> GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP;
   private static final Map<Name, Name> JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP;
   private static final Map<Companion.NameAndSignature, Name> NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP;
   private static final List<Name> ORIGINAL_SHORT_NAMES;
   private static final Companion.NameAndSignature REMOVE_AT_NAME_AND_SIGNATURE;
   private static final Map<String, TypeSafeBarrierDescription> SIGNATURE_TO_DEFAULT_VALUES_MAP;
   private static final Map<String, Name> SIGNATURE_TO_JVM_REPRESENTATION_NAME;

   static {
      Iterable var1 = (Iterable)SetsKt.setOf(new String[]{"containsAll", "removeAll", "retainAll"});
      Collection var0 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
      Iterator var2 = var1.iterator();

      String var3;
      String var4;
      while(var2.hasNext()) {
         var3 = (String)var2.next();
         Companion var13 = Companion;
         var4 = JvmPrimitiveType.BOOLEAN.getDesc();
         Intrinsics.checkNotNullExpressionValue(var4, "BOOLEAN.desc");
         var0.add(var13.method("java/util/Collection", var3, "Ljava/util/Collection;", var4));
      }

      List var12 = (List)var0;
      ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES = var12;
      var1 = (Iterable)var12;
      var0 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
      Iterator var16 = var1.iterator();

      while(var16.hasNext()) {
         var0.add(((Companion.NameAndSignature)var16.next()).getSignature());
      }

      ERASED_COLLECTION_PARAMETER_SIGNATURES = (List)var0;
      var1 = (Iterable)ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES;
      var0 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
      var16 = var1.iterator();

      while(var16.hasNext()) {
         var0.add(((Companion.NameAndSignature)var16.next()).getName().asString());
      }

      ERASED_COLLECTION_PARAMETER_NAMES = (List)var0;
      SignatureBuildingComponents var18 = SignatureBuildingComponents.INSTANCE;
      Companion var14 = Companion;
      var3 = var18.javaUtil("Collection");
      String var21 = JvmPrimitiveType.BOOLEAN.getDesc();
      Intrinsics.checkNotNullExpressionValue(var21, "BOOLEAN.desc");
      Pair var22 = TuplesKt.to(var14.method(var3, "contains", "Ljava/lang/Object;", var21), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
      var4 = var18.javaUtil("Collection");
      var3 = JvmPrimitiveType.BOOLEAN.getDesc();
      Intrinsics.checkNotNullExpressionValue(var3, "BOOLEAN.desc");
      Pair var24 = TuplesKt.to(var14.method(var4, "remove", "Ljava/lang/Object;", var3), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
      var4 = var18.javaUtil("Map");
      String var5 = JvmPrimitiveType.BOOLEAN.getDesc();
      Intrinsics.checkNotNullExpressionValue(var5, "BOOLEAN.desc");
      Pair var28 = TuplesKt.to(var14.method(var4, "containsKey", "Ljava/lang/Object;", var5), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
      String var6 = var18.javaUtil("Map");
      var5 = JvmPrimitiveType.BOOLEAN.getDesc();
      Intrinsics.checkNotNullExpressionValue(var5, "BOOLEAN.desc");
      Pair var30 = TuplesKt.to(var14.method(var6, "containsValue", "Ljava/lang/Object;", var5), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
      String var7 = var18.javaUtil("Map");
      var6 = JvmPrimitiveType.BOOLEAN.getDesc();
      Intrinsics.checkNotNullExpressionValue(var6, "BOOLEAN.desc");
      Pair var8 = TuplesKt.to(var14.method(var7, "remove", "Ljava/lang/Object;Ljava/lang/Object;", var6), SpecialGenericSignatures.TypeSafeBarrierDescription.FALSE);
      Pair var9 = TuplesKt.to(var14.method(var18.javaUtil("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), SpecialGenericSignatures.TypeSafeBarrierDescription.MAP_GET_OR_DEFAULT);
      Pair var32 = TuplesKt.to(var14.method(var18.javaUtil("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;"), SpecialGenericSignatures.TypeSafeBarrierDescription.NULL);
      Pair var31 = TuplesKt.to(var14.method(var18.javaUtil("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), SpecialGenericSignatures.TypeSafeBarrierDescription.NULL);
      String var10 = var18.javaUtil("List");
      String var11 = JvmPrimitiveType.INT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var11, "INT.desc");
      Pair var35 = TuplesKt.to(var14.method(var10, "indexOf", "Ljava/lang/Object;", var11), SpecialGenericSignatures.TypeSafeBarrierDescription.INDEX);
      String var20 = var18.javaUtil("List");
      var11 = JvmPrimitiveType.INT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var11, "INT.desc");
      Map var23 = MapsKt.mapOf(new Pair[]{var22, var24, var28, var30, var8, var9, var32, var31, var35, TuplesKt.to(var14.method(var20, "lastIndexOf", "Ljava/lang/Object;", var11), SpecialGenericSignatures.TypeSafeBarrierDescription.INDEX)});
      GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP = var23;
      Map var15 = (Map)(new LinkedHashMap(MapsKt.mapCapacity(var23.size())));
      var2 = ((Iterable)var23.entrySet()).iterator();

      Map.Entry var25;
      while(var2.hasNext()) {
         var25 = (Map.Entry)var2.next();
         var15.put(((Companion.NameAndSignature)var25.getKey()).getSignature(), var25.getValue());
      }

      SIGNATURE_TO_DEFAULT_VALUES_MAP = var15;
      Iterable var17 = (Iterable)SetsKt.plus(GENERIC_PARAMETERS_METHODS_TO_DEFAULT_VALUES_MAP.keySet(), (Iterable)ERASED_COLLECTION_PARAMETER_NAME_AND_SIGNATURES);
      Collection var26 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var17, 10)));
      var2 = var17.iterator();

      while(var2.hasNext()) {
         var26.add(((Companion.NameAndSignature)var2.next()).getName());
      }

      ERASED_VALUE_PARAMETERS_SHORT_NAMES = CollectionsKt.toSet((Iterable)((List)var26));
      var26 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var17, 10)));
      Iterator var19 = var17.iterator();

      while(var19.hasNext()) {
         var26.add(((Companion.NameAndSignature)var19.next()).getSignature());
      }

      ERASED_VALUE_PARAMETERS_SIGNATURES = CollectionsKt.toSet((Iterable)((List)var26));
      var14 = Companion;
      var21 = JvmPrimitiveType.INT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var21, "INT.desc");
      Companion.NameAndSignature var29 = var14.method("java/util/List", "removeAt", var21, "Ljava/lang/Object;");
      REMOVE_AT_NAME_AND_SIGNATURE = var29;
      var18 = SignatureBuildingComponents.INSTANCE;
      var3 = var18.javaLang("Number");
      var21 = JvmPrimitiveType.BYTE.getDesc();
      Intrinsics.checkNotNullExpressionValue(var21, "BYTE.desc");
      var22 = TuplesKt.to(var14.method(var3, "toByte", "", var21), Name.identifier("byteValue"));
      var5 = var18.javaLang("Number");
      var3 = JvmPrimitiveType.SHORT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var3, "SHORT.desc");
      var24 = TuplesKt.to(var14.method(var5, "toShort", "", var3), Name.identifier("shortValue"));
      var6 = var18.javaLang("Number");
      var5 = JvmPrimitiveType.INT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var5, "INT.desc");
      var30 = TuplesKt.to(var14.method(var6, "toInt", "", var5), Name.identifier("intValue"));
      var7 = var18.javaLang("Number");
      var6 = JvmPrimitiveType.LONG.getDesc();
      Intrinsics.checkNotNullExpressionValue(var6, "LONG.desc");
      var31 = TuplesKt.to(var14.method(var7, "toLong", "", var6), Name.identifier("longValue"));
      String var33 = var18.javaLang("Number");
      var7 = JvmPrimitiveType.FLOAT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var7, "FLOAT.desc");
      var32 = TuplesKt.to(var14.method(var33, "toFloat", "", var7), Name.identifier("floatValue"));
      var33 = var18.javaLang("Number");
      String var34 = JvmPrimitiveType.DOUBLE.getDesc();
      Intrinsics.checkNotNullExpressionValue(var34, "DOUBLE.desc");
      var8 = TuplesKt.to(var14.method(var33, "toDouble", "", var34), Name.identifier("doubleValue"));
      var28 = TuplesKt.to(var29, Name.identifier("remove"));
      var20 = var18.javaLang("CharSequence");
      var34 = JvmPrimitiveType.INT.getDesc();
      Intrinsics.checkNotNullExpressionValue(var34, "INT.desc");
      var10 = JvmPrimitiveType.CHAR.getDesc();
      Intrinsics.checkNotNullExpressionValue(var10, "CHAR.desc");
      var23 = MapsKt.mapOf(new Pair[]{var22, var24, var30, var31, var32, var8, var28, TuplesKt.to(var14.method(var20, "get", var34, var10), Name.identifier("charAt"))});
      NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP = var23;
      var15 = (Map)(new LinkedHashMap(MapsKt.mapCapacity(var23.size())));
      var16 = ((Iterable)var23.entrySet()).iterator();

      while(var16.hasNext()) {
         Map.Entry var27 = (Map.Entry)var16.next();
         var15.put(((Companion.NameAndSignature)var27.getKey()).getSignature(), var27.getValue());
      }

      SIGNATURE_TO_JVM_REPRESENTATION_NAME = var15;
      var1 = (Iterable)NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP.keySet();
      var0 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
      var16 = var1.iterator();

      while(var16.hasNext()) {
         var0.add(((Companion.NameAndSignature)var16.next()).getName());
      }

      ORIGINAL_SHORT_NAMES = (List)var0;
      var1 = (Iterable)NAME_AND_SIGNATURE_TO_JVM_REPRESENTATION_NAME_MAP.entrySet();
      var0 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
      var2 = var1.iterator();

      while(var2.hasNext()) {
         var25 = (Map.Entry)var2.next();
         var0.add(new Pair(((Companion.NameAndSignature)var25.getKey()).getName(), var25.getValue()));
      }

      var1 = (Iterable)((List)var0);
      var15 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var1, 10)), 16)));
      var2 = var1.iterator();

      while(var2.hasNext()) {
         var22 = (Pair)var2.next();
         var15.put((Name)var22.getSecond(), (Name)var22.getFirst());
      }

      JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP = var15;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final NameAndSignature method(String var1, String var2, String var3, String var4) {
         Name var7 = Name.identifier(var2);
         Intrinsics.checkNotNullExpressionValue(var7, "identifier(name)");
         SignatureBuildingComponents var5 = SignatureBuildingComponents.INSTANCE;
         StringBuilder var6 = new StringBuilder();
         var6.append(var2);
         var6.append('(');
         var6.append(var3);
         var6.append(')');
         var6.append(var4);
         return new NameAndSignature(var7, var5.signature(var1, var6.toString()));
      }

      public final Name getBuiltinFunctionNamesByJvmName(Name var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return (Name)this.getJVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP().get(var1);
      }

      public final List<String> getERASED_COLLECTION_PARAMETER_SIGNATURES() {
         return SpecialGenericSignatures.ERASED_COLLECTION_PARAMETER_SIGNATURES;
      }

      public final Set<Name> getERASED_VALUE_PARAMETERS_SHORT_NAMES() {
         return SpecialGenericSignatures.ERASED_VALUE_PARAMETERS_SHORT_NAMES;
      }

      public final Set<String> getERASED_VALUE_PARAMETERS_SIGNATURES() {
         return SpecialGenericSignatures.ERASED_VALUE_PARAMETERS_SIGNATURES;
      }

      public final Map<Name, Name> getJVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP() {
         return SpecialGenericSignatures.JVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP;
      }

      public final List<Name> getORIGINAL_SHORT_NAMES() {
         return SpecialGenericSignatures.ORIGINAL_SHORT_NAMES;
      }

      public final NameAndSignature getREMOVE_AT_NAME_AND_SIGNATURE() {
         return SpecialGenericSignatures.REMOVE_AT_NAME_AND_SIGNATURE;
      }

      public final Map<String, TypeSafeBarrierDescription> getSIGNATURE_TO_DEFAULT_VALUES_MAP() {
         return SpecialGenericSignatures.SIGNATURE_TO_DEFAULT_VALUES_MAP;
      }

      public final Map<String, Name> getSIGNATURE_TO_JVM_REPRESENTATION_NAME() {
         return SpecialGenericSignatures.SIGNATURE_TO_JVM_REPRESENTATION_NAME;
      }

      public final boolean getSameAsRenamedInJvmBuiltin(Name var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         return this.getORIGINAL_SHORT_NAMES().contains(var1);
      }

      public final SpecialSignatureInfo getSpecialSignatureInfo(String var1) {
         Intrinsics.checkNotNullParameter(var1, "builtinSignature");
         if (this.getERASED_COLLECTION_PARAMETER_SIGNATURES().contains(var1)) {
            return SpecialGenericSignatures.SpecialSignatureInfo.ONE_COLLECTION_PARAMETER;
         } else {
            SpecialSignatureInfo var2;
            if ((TypeSafeBarrierDescription)MapsKt.getValue(this.getSIGNATURE_TO_DEFAULT_VALUES_MAP(), var1) == SpecialGenericSignatures.TypeSafeBarrierDescription.NULL) {
               var2 = SpecialGenericSignatures.SpecialSignatureInfo.OBJECT_PARAMETER_GENERIC;
            } else {
               var2 = SpecialGenericSignatures.SpecialSignatureInfo.OBJECT_PARAMETER_NON_GENERIC;
            }

            return var2;
         }
      }

      public static final class NameAndSignature {
         private final Name name;
         private final String signature;

         public NameAndSignature(Name var1, String var2) {
            Intrinsics.checkNotNullParameter(var1, "name");
            Intrinsics.checkNotNullParameter(var2, "signature");
            super();
            this.name = var1;
            this.signature = var2;
         }

         public boolean equals(Object var1) {
            if (this == var1) {
               return true;
            } else if (!(var1 instanceof NameAndSignature)) {
               return false;
            } else {
               NameAndSignature var2 = (NameAndSignature)var1;
               if (!Intrinsics.areEqual(this.name, var2.name)) {
                  return false;
               } else {
                  return Intrinsics.areEqual(this.signature, var2.signature);
               }
            }
         }

         public final Name getName() {
            return this.name;
         }

         public final String getSignature() {
            return this.signature;
         }

         public int hashCode() {
            return this.name.hashCode() * 31 + this.signature.hashCode();
         }

         public String toString() {
            StringBuilder var1 = new StringBuilder();
            var1.append("NameAndSignature(name=");
            var1.append(this.name);
            var1.append(", signature=");
            var1.append(this.signature);
            var1.append(')');
            return var1.toString();
         }
      }
   }

   public static enum SpecialSignatureInfo {
      private static final SpecialSignatureInfo[] $VALUES = $values();
      OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true),
      OBJECT_PARAMETER_NON_GENERIC((String)null, true),
      ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false);

      private final boolean isObjectReplacedWithTypeParameter;
      private final String valueParametersSignature;

      // $FF: synthetic method
      private static final SpecialSignatureInfo[] $values() {
         return new SpecialSignatureInfo[]{ONE_COLLECTION_PARAMETER, OBJECT_PARAMETER_NON_GENERIC, OBJECT_PARAMETER_GENERIC};
      }

      private SpecialSignatureInfo(String var3, boolean var4) {
         this.valueParametersSignature = var3;
         this.isObjectReplacedWithTypeParameter = var4;
      }
   }

   public static enum TypeSafeBarrierDescription {
      private static final TypeSafeBarrierDescription[] $VALUES = $values();
      FALSE(false),
      INDEX(-1),
      MAP_GET_OR_DEFAULT,
      NULL((Object)null);

      private final Object defaultValue;

      // $FF: synthetic method
      private static final TypeSafeBarrierDescription[] $values() {
         return new TypeSafeBarrierDescription[]{NULL, INDEX, FALSE, MAP_GET_OR_DEFAULT};
      }

      private TypeSafeBarrierDescription(Object var3) {
         this.defaultValue = var3;
      }

      // $FF: synthetic method
      public TypeSafeBarrierDescription(Object var3, DefaultConstructorMarker var4) {
         this(var3);
      }

      static final class MAP_GET_OR_DEFAULT extends TypeSafeBarrierDescription {
         MAP_GET_OR_DEFAULT(String var1, int var2) {
            super((Object)null, (DefaultConstructorMarker)null);
         }
      }
   }
}
