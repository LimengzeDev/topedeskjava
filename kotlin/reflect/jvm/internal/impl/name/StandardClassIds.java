package kotlin.reflect.jvm.internal.impl.name;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class StandardClassIds {
   private static final ClassId Annotation;
   private static final ClassId AnnotationRetention;
   private static final ClassId AnnotationTarget;
   private static final ClassId Any;
   private static final ClassId Array;
   private static final FqName BASE_ANNOTATION_PACKAGE;
   private static final FqName BASE_COLLECTIONS_PACKAGE;
   private static final FqName BASE_COROUTINES_PACKAGE;
   private static final FqName BASE_INTERNAL_IR_PACKAGE;
   private static final FqName BASE_INTERNAL_PACKAGE;
   private static final FqName BASE_JVM_INTERNAL_PACKAGE;
   private static final FqName BASE_JVM_PACKAGE;
   private static final FqName BASE_KOTLIN_PACKAGE;
   private static final FqName BASE_RANGES_PACKAGE;
   private static final FqName BASE_REFLECT_PACKAGE;
   private static final ClassId Boolean;
   private static final ClassId Byte;
   private static final ClassId Char;
   private static final ClassId CharRange;
   private static final ClassId Cloneable;
   private static final ClassId Collection;
   private static final ClassId Comparable;
   private static final ClassId Continuation;
   private static final ClassId Double;
   private static final ClassId Enum;
   private static final ClassId Float;
   private static final ClassId Function;
   public static final StandardClassIds INSTANCE = new StandardClassIds();
   private static final ClassId Int;
   private static final ClassId IntRange;
   private static final ClassId Iterable;
   private static final ClassId Iterator;
   private static final ClassId KCallable;
   private static final ClassId KClass;
   private static final ClassId KFunction;
   private static final ClassId KMutableProperty;
   private static final ClassId KMutableProperty0;
   private static final ClassId KMutableProperty1;
   private static final ClassId KMutableProperty2;
   private static final ClassId KProperty;
   private static final ClassId KProperty0;
   private static final ClassId KProperty1;
   private static final ClassId KProperty2;
   private static final ClassId List;
   private static final ClassId ListIterator;
   private static final ClassId Long;
   private static final ClassId LongRange;
   private static final ClassId Map;
   private static final ClassId MapEntry;
   private static final ClassId MutableCollection;
   private static final ClassId MutableIterable;
   private static final ClassId MutableIterator;
   private static final ClassId MutableList;
   private static final ClassId MutableListIterator;
   private static final ClassId MutableMap;
   private static final ClassId MutableMapEntry;
   private static final ClassId MutableSet;
   private static final ClassId Nothing;
   private static final ClassId Number;
   private static final ClassId Result;
   private static final ClassId Set;
   private static final ClassId Short;
   private static final ClassId String;
   private static final ClassId Throwable;
   private static final ClassId UByte;
   private static final ClassId UInt;
   private static final ClassId ULong;
   private static final ClassId UShort;
   private static final ClassId Unit;
   private static final Set<FqName> builtInsPackages;
   private static final Set<ClassId> constantAllowedTypes;
   private static final Map<ClassId, ClassId> elementTypeByPrimitiveArrayType;
   private static final Map<ClassId, ClassId> elementTypeByUnsignedArrayType;
   private static final Map<ClassId, ClassId> primitiveArrayTypeByElementType;
   private static final Set<ClassId> primitiveTypes;
   private static final Map<ClassId, ClassId> unsignedArrayTypeByElementType;
   private static final Set<ClassId> unsignedTypes;

   static {
      FqName var1 = new FqName("kotlin");
      BASE_KOTLIN_PACKAGE = var1;
      FqName var2 = var1.child(Name.identifier("reflect"));
      Intrinsics.checkNotNullExpressionValue(var2, "BASE_KOTLIN_PACKAGE.chil…me.identifier(\"reflect\"))");
      BASE_REFLECT_PACKAGE = var2;
      FqName var3 = var1.child(Name.identifier("collections"));
      Intrinsics.checkNotNullExpressionValue(var3, "BASE_KOTLIN_PACKAGE.chil…dentifier(\"collections\"))");
      BASE_COLLECTIONS_PACKAGE = var3;
      FqName var0 = var1.child(Name.identifier("ranges"));
      Intrinsics.checkNotNullExpressionValue(var0, "BASE_KOTLIN_PACKAGE.chil…ame.identifier(\"ranges\"))");
      BASE_RANGES_PACKAGE = var0;
      FqName var4 = var1.child(Name.identifier("jvm"));
      Intrinsics.checkNotNullExpressionValue(var4, "BASE_KOTLIN_PACKAGE.child(Name.identifier(\"jvm\"))");
      BASE_JVM_PACKAGE = var4;
      var4 = var4.child(Name.identifier("internal"));
      Intrinsics.checkNotNullExpressionValue(var4, "BASE_JVM_PACKAGE.child(N…e.identifier(\"internal\"))");
      BASE_JVM_INTERNAL_PACKAGE = var4;
      var4 = var1.child(Name.identifier("annotation"));
      Intrinsics.checkNotNullExpressionValue(var4, "BASE_KOTLIN_PACKAGE.chil…identifier(\"annotation\"))");
      BASE_ANNOTATION_PACKAGE = var4;
      FqName var5 = var1.child(Name.identifier("internal"));
      Intrinsics.checkNotNullExpressionValue(var5, "BASE_KOTLIN_PACKAGE.chil…e.identifier(\"internal\"))");
      BASE_INTERNAL_PACKAGE = var5;
      FqName var6 = var5.child(Name.identifier("ir"));
      Intrinsics.checkNotNullExpressionValue(var6, "BASE_INTERNAL_PACKAGE.child(Name.identifier(\"ir\"))");
      BASE_INTERNAL_IR_PACKAGE = var6;
      var6 = var1.child(Name.identifier("coroutines"));
      Intrinsics.checkNotNullExpressionValue(var6, "BASE_KOTLIN_PACKAGE.chil…identifier(\"coroutines\"))");
      BASE_COROUTINES_PACKAGE = var6;
      builtInsPackages = SetsKt.setOf(new FqName[]{var1, var3, var0, var4, var2, var5, var6});
      Nothing = StandardClassIdsKt.access$baseId("Nothing");
      Unit = StandardClassIdsKt.access$baseId("Unit");
      Any = StandardClassIdsKt.access$baseId("Any");
      Enum = StandardClassIdsKt.access$baseId("Enum");
      Annotation = StandardClassIdsKt.access$baseId("Annotation");
      Array = StandardClassIdsKt.access$baseId("Array");
      ClassId var26 = StandardClassIdsKt.access$baseId("Boolean");
      Boolean = var26;
      ClassId var11 = StandardClassIdsKt.access$baseId("Char");
      Char = var11;
      ClassId var7 = StandardClassIdsKt.access$baseId("Byte");
      Byte = var7;
      ClassId var19 = StandardClassIdsKt.access$baseId("Short");
      Short = var19;
      ClassId var8 = StandardClassIdsKt.access$baseId("Int");
      Int = var8;
      ClassId var15 = StandardClassIdsKt.access$baseId("Long");
      Long = var15;
      ClassId var23 = StandardClassIdsKt.access$baseId("Float");
      Float = var23;
      ClassId var22 = StandardClassIdsKt.access$baseId("Double");
      Double = var22;
      UByte = StandardClassIdsKt.access$unsignedId(var7);
      UShort = StandardClassIdsKt.access$unsignedId(var19);
      UInt = StandardClassIdsKt.access$unsignedId(var8);
      ULong = StandardClassIdsKt.access$unsignedId(var15);
      String = StandardClassIdsKt.access$baseId("String");
      Throwable = StandardClassIdsKt.access$baseId("Throwable");
      Cloneable = StandardClassIdsKt.access$baseId("Cloneable");
      KProperty = StandardClassIdsKt.access$reflectId("KProperty");
      KMutableProperty = StandardClassIdsKt.access$reflectId("KMutableProperty");
      KProperty0 = StandardClassIdsKt.access$reflectId("KProperty0");
      KMutableProperty0 = StandardClassIdsKt.access$reflectId("KMutableProperty0");
      KProperty1 = StandardClassIdsKt.access$reflectId("KProperty1");
      KMutableProperty1 = StandardClassIdsKt.access$reflectId("KMutableProperty1");
      KProperty2 = StandardClassIdsKt.access$reflectId("KProperty2");
      KMutableProperty2 = StandardClassIdsKt.access$reflectId("KMutableProperty2");
      KFunction = StandardClassIdsKt.access$reflectId("KFunction");
      KClass = StandardClassIdsKt.access$reflectId("KClass");
      KCallable = StandardClassIdsKt.access$reflectId("KCallable");
      Comparable = StandardClassIdsKt.access$baseId("Comparable");
      Number = StandardClassIdsKt.access$baseId("Number");
      Function = StandardClassIdsKt.access$baseId("Function");
      Set var9 = SetsKt.setOf(new ClassId[]{var26, var11, var7, var19, var8, var15, var23, var22});
      primitiveTypes = var9;
      Iterable var13 = (Iterable)var9;
      LinkedHashMap var10 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var13, 10)), 16));
      Iterator var14 = var13.iterator();

      while(var14.hasNext()) {
         Object var20 = var14.next();
         Map var16 = (Map)var10;
         Name var24 = ((ClassId)var20).getShortClassName();
         Intrinsics.checkNotNullExpressionValue(var24, "id.shortClassName");
         var16.put(var20, StandardClassIdsKt.access$primitiveArrayId(var24));
      }

      Map var12 = (Map)var10;
      primitiveArrayTypeByElementType = var12;
      elementTypeByPrimitiveArrayType = StandardClassIdsKt.access$inverseMap(var12);
      var9 = SetsKt.setOf(new ClassId[]{UByte, UShort, UInt, ULong});
      unsignedTypes = var9;
      var13 = (Iterable)var9;
      var10 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var13, 10)), 16));
      Iterator var25 = var13.iterator();

      while(var25.hasNext()) {
         Object var17 = var25.next();
         Map var21 = (Map)var10;
         Name var18 = ((ClassId)var17).getShortClassName();
         Intrinsics.checkNotNullExpressionValue(var18, "id.shortClassName");
         var21.put(var17, StandardClassIdsKt.access$primitiveArrayId(var18));
      }

      var12 = (Map)var10;
      unsignedArrayTypeByElementType = var12;
      elementTypeByUnsignedArrayType = StandardClassIdsKt.access$inverseMap(var12);
      constantAllowedTypes = SetsKt.plus(SetsKt.plus(primitiveTypes, (Iterable)unsignedTypes), String);
      Continuation = StandardClassIdsKt.access$coroutinesId("Continuation");
      Iterator = StandardClassIdsKt.access$collectionsId("Iterator");
      Iterable = StandardClassIdsKt.access$collectionsId("Iterable");
      Collection = StandardClassIdsKt.access$collectionsId("Collection");
      List = StandardClassIdsKt.access$collectionsId("List");
      ListIterator = StandardClassIdsKt.access$collectionsId("ListIterator");
      Set = StandardClassIdsKt.access$collectionsId("Set");
      var11 = StandardClassIdsKt.access$collectionsId("Map");
      Map = var11;
      MutableIterator = StandardClassIdsKt.access$collectionsId("MutableIterator");
      MutableIterable = StandardClassIdsKt.access$collectionsId("MutableIterable");
      MutableCollection = StandardClassIdsKt.access$collectionsId("MutableCollection");
      MutableList = StandardClassIdsKt.access$collectionsId("MutableList");
      MutableListIterator = StandardClassIdsKt.access$collectionsId("MutableListIterator");
      MutableSet = StandardClassIdsKt.access$collectionsId("MutableSet");
      var8 = StandardClassIdsKt.access$collectionsId("MutableMap");
      MutableMap = var8;
      var11 = var11.createNestedClassId(Name.identifier("Entry"));
      Intrinsics.checkNotNullExpressionValue(var11, "Map.createNestedClassId(Name.identifier(\"Entry\"))");
      MapEntry = var11;
      var8 = var8.createNestedClassId(Name.identifier("MutableEntry"));
      Intrinsics.checkNotNullExpressionValue(var8, "MutableMap.createNestedC…entifier(\"MutableEntry\"))");
      MutableMapEntry = var8;
      Result = StandardClassIdsKt.access$baseId("Result");
      IntRange = StandardClassIdsKt.access$rangesId("IntRange");
      LongRange = StandardClassIdsKt.access$rangesId("LongRange");
      CharRange = StandardClassIdsKt.access$rangesId("CharRange");
      AnnotationRetention = StandardClassIdsKt.access$annotationId("AnnotationRetention");
      AnnotationTarget = StandardClassIdsKt.access$annotationId("AnnotationTarget");
   }

   private StandardClassIds() {
   }

   public final ClassId getArray() {
      return Array;
   }

   public final FqName getBASE_ANNOTATION_PACKAGE() {
      return BASE_ANNOTATION_PACKAGE;
   }

   public final FqName getBASE_COLLECTIONS_PACKAGE() {
      return BASE_COLLECTIONS_PACKAGE;
   }

   public final FqName getBASE_COROUTINES_PACKAGE() {
      return BASE_COROUTINES_PACKAGE;
   }

   public final FqName getBASE_KOTLIN_PACKAGE() {
      return BASE_KOTLIN_PACKAGE;
   }

   public final FqName getBASE_RANGES_PACKAGE() {
      return BASE_RANGES_PACKAGE;
   }

   public final FqName getBASE_REFLECT_PACKAGE() {
      return BASE_REFLECT_PACKAGE;
   }

   public final ClassId getKClass() {
      return KClass;
   }

   public final ClassId getKFunction() {
      return KFunction;
   }

   public final ClassId getMutableList() {
      return MutableList;
   }

   public final ClassId getMutableMap() {
      return MutableMap;
   }

   public final ClassId getMutableSet() {
      return MutableSet;
   }
}
