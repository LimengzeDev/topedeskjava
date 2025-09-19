package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class StandardNames {
   public static final FqName ANNOTATION_PACKAGE_FQ_NAME;
   public static final Name BACKING_FIELD;
   public static final FqName BUILT_INS_PACKAGE_FQ_NAME;
   public static final Set<FqName> BUILT_INS_PACKAGE_FQ_NAMES;
   public static final Name BUILT_INS_PACKAGE_NAME;
   public static final Name CHAR_CODE;
   public static final FqName COLLECTIONS_PACKAGE_FQ_NAME;
   public static final Name CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME;
   public static final FqName CONTINUATION_INTERFACE_FQ_NAME;
   public static final FqName COROUTINES_INTRINSICS_PACKAGE_FQ_NAME;
   public static final FqName COROUTINES_JVM_INTERNAL_PACKAGE_FQ_NAME;
   public static final FqName COROUTINES_PACKAGE_FQ_NAME;
   public static final Name DATA_CLASS_COPY;
   public static final Name DEFAULT_VALUE_PARAMETER;
   public static final Name ENUM_VALUES;
   public static final Name ENUM_VALUE_OF;
   public static final Name HASHCODE_NAME;
   public static final StandardNames INSTANCE = new StandardNames();
   private static final FqName KOTLIN_INTERNAL_FQ_NAME;
   public static final FqName KOTLIN_REFLECT_FQ_NAME;
   public static final List<String> PREFIXES;
   public static final FqName RANGES_PACKAGE_FQ_NAME;
   public static final FqName RESULT_FQ_NAME;
   public static final FqName TEXT_PACKAGE_FQ_NAME;

   static {
      Name var0 = Name.identifier("field");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"field\")");
      BACKING_FIELD = var0;
      var0 = Name.identifier("value");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"value\")");
      DEFAULT_VALUE_PARAMETER = var0;
      var0 = Name.identifier("values");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"values\")");
      ENUM_VALUES = var0;
      var0 = Name.identifier("valueOf");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"valueOf\")");
      ENUM_VALUE_OF = var0;
      var0 = Name.identifier("copy");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"copy\")");
      DATA_CLASS_COPY = var0;
      var0 = Name.identifier("hashCode");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"hashCode\")");
      HASHCODE_NAME = var0;
      var0 = Name.identifier("code");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"code\")");
      CHAR_CODE = var0;
      var0 = Name.identifier("count");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"count\")");
      CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME = var0;
      FqName var8 = new FqName("kotlin.coroutines");
      COROUTINES_PACKAGE_FQ_NAME = var8;
      COROUTINES_JVM_INTERNAL_PACKAGE_FQ_NAME = new FqName("kotlin.coroutines.jvm.internal");
      COROUTINES_INTRINSICS_PACKAGE_FQ_NAME = new FqName("kotlin.coroutines.intrinsics");
      FqName var1 = var8.child(Name.identifier("Continuation"));
      Intrinsics.checkNotNullExpressionValue(var1, "COROUTINES_PACKAGE_FQ_NA…entifier(\"Continuation\"))");
      CONTINUATION_INTERFACE_FQ_NAME = var1;
      RESULT_FQ_NAME = new FqName("kotlin.Result");
      var1 = new FqName("kotlin.reflect");
      KOTLIN_REFLECT_FQ_NAME = var1;
      PREFIXES = CollectionsKt.listOf(new String[]{"KProperty", "KMutableProperty", "KFunction", "KSuspendFunction"});
      Name var2 = Name.identifier("kotlin");
      Intrinsics.checkNotNullExpressionValue(var2, "identifier(\"kotlin\")");
      BUILT_INS_PACKAGE_NAME = var2;
      FqName var7 = FqName.topLevel(var2);
      Intrinsics.checkNotNullExpressionValue(var7, "topLevel(BUILT_INS_PACKAGE_NAME)");
      BUILT_INS_PACKAGE_FQ_NAME = var7;
      FqName var4 = var7.child(Name.identifier("annotation"));
      Intrinsics.checkNotNullExpressionValue(var4, "BUILT_INS_PACKAGE_FQ_NAM…identifier(\"annotation\"))");
      ANNOTATION_PACKAGE_FQ_NAME = var4;
      FqName var3 = var7.child(Name.identifier("collections"));
      Intrinsics.checkNotNullExpressionValue(var3, "BUILT_INS_PACKAGE_FQ_NAM…dentifier(\"collections\"))");
      COLLECTIONS_PACKAGE_FQ_NAME = var3;
      FqName var5 = var7.child(Name.identifier("ranges"));
      Intrinsics.checkNotNullExpressionValue(var5, "BUILT_INS_PACKAGE_FQ_NAM…ame.identifier(\"ranges\"))");
      RANGES_PACKAGE_FQ_NAME = var5;
      FqName var6 = var7.child(Name.identifier("text"));
      Intrinsics.checkNotNullExpressionValue(var6, "BUILT_INS_PACKAGE_FQ_NAM…(Name.identifier(\"text\"))");
      TEXT_PACKAGE_FQ_NAME = var6;
      var6 = var7.child(Name.identifier("internal"));
      Intrinsics.checkNotNullExpressionValue(var6, "BUILT_INS_PACKAGE_FQ_NAM…e.identifier(\"internal\"))");
      KOTLIN_INTERNAL_FQ_NAME = var6;
      BUILT_INS_PACKAGE_FQ_NAMES = SetsKt.setOf(new FqName[]{var7, var3, var5, var4, var1, var6, var8});
   }

   private StandardNames() {
   }

   @JvmStatic
   public static final ClassId getFunctionClassId(int var0) {
      return new ClassId(BUILT_INS_PACKAGE_FQ_NAME, Name.identifier(getFunctionName(var0)));
   }

   @JvmStatic
   public static final String getFunctionName(int var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("Function");
      var1.append(var0);
      return var1.toString();
   }

   @JvmStatic
   public static final FqName getPrimitiveFqName(PrimitiveType var0) {
      Intrinsics.checkNotNullParameter(var0, "primitiveType");
      FqName var1 = BUILT_INS_PACKAGE_FQ_NAME.child(var0.getTypeName());
      Intrinsics.checkNotNullExpressionValue(var1, "BUILT_INS_PACKAGE_FQ_NAM…d(primitiveType.typeName)");
      return var1;
   }

   @JvmStatic
   public static final String getSuspendFunctionName(int var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(FunctionClassKind.SuspendFunction.getClassNamePrefix());
      var1.append(var0);
      return var1.toString();
   }

   @JvmStatic
   public static final boolean isPrimitiveArray(FqNameUnsafe var0) {
      Intrinsics.checkNotNullParameter(var0, "arrayFqName");
      boolean var1;
      if (StandardNames.FqNames.arrayClassFqNameToPrimitiveType.get(var0) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final class FqNames {
      public static final FqNames INSTANCE;
      public static final FqNameUnsafe _boolean;
      public static final FqNameUnsafe _byte;
      public static final FqNameUnsafe _char;
      public static final FqNameUnsafe _double;
      public static final FqNameUnsafe _enum;
      public static final FqNameUnsafe _float;
      public static final FqNameUnsafe _int;
      public static final FqNameUnsafe _long;
      public static final FqNameUnsafe _short;
      public static final FqName annotation;
      public static final FqName annotationRetention;
      public static final FqName annotationTarget;
      public static final FqNameUnsafe any;
      public static final FqNameUnsafe array;
      public static final Map<FqNameUnsafe, PrimitiveType> arrayClassFqNameToPrimitiveType;
      public static final FqNameUnsafe charSequence;
      public static final FqNameUnsafe cloneable;
      public static final FqName collection;
      public static final FqName comparable;
      public static final FqName contextFunctionTypeParams;
      public static final FqName deprecated;
      public static final FqName deprecatedSinceKotlin;
      public static final FqName deprecationLevel;
      public static final FqName extensionFunctionType;
      public static final Map<FqNameUnsafe, PrimitiveType> fqNameToPrimitiveType;
      public static final FqNameUnsafe functionSupertype;
      public static final FqNameUnsafe intRange;
      public static final FqName iterable;
      public static final FqName iterator;
      public static final FqNameUnsafe kCallable;
      public static final FqNameUnsafe kClass;
      public static final FqNameUnsafe kDeclarationContainer;
      public static final FqNameUnsafe kMutableProperty0;
      public static final FqNameUnsafe kMutableProperty1;
      public static final FqNameUnsafe kMutableProperty2;
      public static final FqNameUnsafe kMutablePropertyFqName;
      public static final ClassId kProperty;
      public static final FqNameUnsafe kProperty0;
      public static final FqNameUnsafe kProperty1;
      public static final FqNameUnsafe kProperty2;
      public static final FqNameUnsafe kPropertyFqName;
      public static final FqName list;
      public static final FqName listIterator;
      public static final FqNameUnsafe longRange;
      public static final FqName map;
      public static final FqName mapEntry;
      public static final FqName mustBeDocumented;
      public static final FqName mutableCollection;
      public static final FqName mutableIterable;
      public static final FqName mutableIterator;
      public static final FqName mutableList;
      public static final FqName mutableListIterator;
      public static final FqName mutableMap;
      public static final FqName mutableMapEntry;
      public static final FqName mutableSet;
      public static final FqNameUnsafe nothing;
      public static final FqNameUnsafe number;
      public static final FqName parameterName;
      public static final ClassId parameterNameClassId;
      public static final Set<Name> primitiveArrayTypeShortNames;
      public static final Set<Name> primitiveTypeShortNames;
      public static final FqName publishedApi;
      public static final FqName repeatable;
      public static final ClassId repeatableClassId;
      public static final FqName replaceWith;
      public static final FqName retention;
      public static final ClassId retentionClassId;
      public static final FqName set;
      public static final FqNameUnsafe string;
      public static final FqName suppress;
      public static final FqName target;
      public static final ClassId targetClassId;
      public static final FqName throwable;
      public static final ClassId uByte;
      public static final FqName uByteArrayFqName;
      public static final FqName uByteFqName;
      public static final ClassId uInt;
      public static final FqName uIntArrayFqName;
      public static final FqName uIntFqName;
      public static final ClassId uLong;
      public static final FqName uLongArrayFqName;
      public static final FqName uLongFqName;
      public static final ClassId uShort;
      public static final FqName uShortArrayFqName;
      public static final FqName uShortFqName;
      public static final FqNameUnsafe unit;
      public static final FqName unsafeVariance;

      static {
         FqNames var3 = new FqNames();
         INSTANCE = var3;
         any = var3.fqNameUnsafe("Any");
         nothing = var3.fqNameUnsafe("Nothing");
         cloneable = var3.fqNameUnsafe("Cloneable");
         suppress = var3.fqName("Suppress");
         unit = var3.fqNameUnsafe("Unit");
         charSequence = var3.fqNameUnsafe("CharSequence");
         string = var3.fqNameUnsafe("String");
         array = var3.fqNameUnsafe("Array");
         _boolean = var3.fqNameUnsafe("Boolean");
         _char = var3.fqNameUnsafe("Char");
         _byte = var3.fqNameUnsafe("Byte");
         _short = var3.fqNameUnsafe("Short");
         _int = var3.fqNameUnsafe("Int");
         _long = var3.fqNameUnsafe("Long");
         _float = var3.fqNameUnsafe("Float");
         _double = var3.fqNameUnsafe("Double");
         number = var3.fqNameUnsafe("Number");
         _enum = var3.fqNameUnsafe("Enum");
         functionSupertype = var3.fqNameUnsafe("Function");
         throwable = var3.fqName("Throwable");
         comparable = var3.fqName("Comparable");
         intRange = var3.rangesFqName("IntRange");
         longRange = var3.rangesFqName("LongRange");
         deprecated = var3.fqName("Deprecated");
         deprecatedSinceKotlin = var3.fqName("DeprecatedSinceKotlin");
         deprecationLevel = var3.fqName("DeprecationLevel");
         replaceWith = var3.fqName("ReplaceWith");
         extensionFunctionType = var3.fqName("ExtensionFunctionType");
         contextFunctionTypeParams = var3.fqName("ContextFunctionTypeParams");
         FqName var4 = var3.fqName("ParameterName");
         parameterName = var4;
         ClassId var11 = ClassId.topLevel(var4);
         Intrinsics.checkNotNullExpressionValue(var11, "topLevel(parameterName)");
         parameterNameClassId = var11;
         annotation = var3.fqName("Annotation");
         var4 = var3.annotationName("Target");
         target = var4;
         var11 = ClassId.topLevel(var4);
         Intrinsics.checkNotNullExpressionValue(var11, "topLevel(target)");
         targetClassId = var11;
         annotationTarget = var3.annotationName("AnnotationTarget");
         annotationRetention = var3.annotationName("AnnotationRetention");
         var4 = var3.annotationName("Retention");
         retention = var4;
         var11 = ClassId.topLevel(var4);
         Intrinsics.checkNotNullExpressionValue(var11, "topLevel(retention)");
         retentionClassId = var11;
         var4 = var3.annotationName("Repeatable");
         repeatable = var4;
         var11 = ClassId.topLevel(var4);
         Intrinsics.checkNotNullExpressionValue(var11, "topLevel(repeatable)");
         repeatableClassId = var11;
         mustBeDocumented = var3.annotationName("MustBeDocumented");
         unsafeVariance = var3.fqName("UnsafeVariance");
         publishedApi = var3.fqName("PublishedApi");
         iterator = var3.collectionsFqName("Iterator");
         iterable = var3.collectionsFqName("Iterable");
         collection = var3.collectionsFqName("Collection");
         list = var3.collectionsFqName("List");
         listIterator = var3.collectionsFqName("ListIterator");
         set = var3.collectionsFqName("Set");
         var4 = var3.collectionsFqName("Map");
         map = var4;
         var4 = var4.child(Name.identifier("Entry"));
         Intrinsics.checkNotNullExpressionValue(var4, "map.child(Name.identifier(\"Entry\"))");
         mapEntry = var4;
         mutableIterator = var3.collectionsFqName("MutableIterator");
         mutableIterable = var3.collectionsFqName("MutableIterable");
         mutableCollection = var3.collectionsFqName("MutableCollection");
         mutableList = var3.collectionsFqName("MutableList");
         mutableListIterator = var3.collectionsFqName("MutableListIterator");
         mutableSet = var3.collectionsFqName("MutableSet");
         var4 = var3.collectionsFqName("MutableMap");
         mutableMap = var4;
         var4 = var4.child(Name.identifier("MutableEntry"));
         Intrinsics.checkNotNullExpressionValue(var4, "mutableMap.child(Name.identifier(\"MutableEntry\"))");
         mutableMapEntry = var4;
         kClass = reflect("KClass");
         kCallable = reflect("KCallable");
         kProperty0 = reflect("KProperty0");
         kProperty1 = reflect("KProperty1");
         kProperty2 = reflect("KProperty2");
         kMutableProperty0 = reflect("KMutableProperty0");
         kMutableProperty1 = reflect("KMutableProperty1");
         kMutableProperty2 = reflect("KMutableProperty2");
         FqNameUnsafe var21 = reflect("KProperty");
         kPropertyFqName = var21;
         kMutablePropertyFqName = reflect("KMutableProperty");
         var11 = ClassId.topLevel(var21.toSafe());
         Intrinsics.checkNotNullExpressionValue(var11, "topLevel(kPropertyFqName.toSafe())");
         kProperty = var11;
         kDeclarationContainer = reflect("KDeclarationContainer");
         FqName var7 = var3.fqName("UByte");
         uByteFqName = var7;
         FqName var6 = var3.fqName("UShort");
         uShortFqName = var6;
         FqName var5 = var3.fqName("UInt");
         uIntFqName = var5;
         var4 = var3.fqName("ULong");
         uLongFqName = var4;
         ClassId var19 = ClassId.topLevel(var7);
         Intrinsics.checkNotNullExpressionValue(var19, "topLevel(uByteFqName)");
         uByte = var19;
         ClassId var15 = ClassId.topLevel(var6);
         Intrinsics.checkNotNullExpressionValue(var15, "topLevel(uShortFqName)");
         uShort = var15;
         ClassId var13 = ClassId.topLevel(var5);
         Intrinsics.checkNotNullExpressionValue(var13, "topLevel(uIntFqName)");
         uInt = var13;
         var11 = ClassId.topLevel(var4);
         Intrinsics.checkNotNullExpressionValue(var11, "topLevel(uLongFqName)");
         uLong = var11;
         uByteArrayFqName = var3.fqName("UByteArray");
         uShortArrayFqName = var3.fqName("UShortArray");
         uIntArrayFqName = var3.fqName("UIntArray");
         uLongArrayFqName = var3.fqName("ULongArray");
         HashSet var9 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.newHashSetWithExpectedSize(PrimitiveType.values().length);
         PrimitiveType[] var22 = PrimitiveType.values();
         int var2 = var22.length;
         byte var1 = 0;

         int var0;
         PrimitiveType var14;
         for(var0 = 0; var0 < var2; ++var0) {
            var14 = var22[var0];
            ((Collection)var9).add(var14.getTypeName());
         }

         Collection var23 = (Collection)var9;
         primitiveTypeShortNames = (Set)var9;
         var9 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.newHashSetWithExpectedSize(PrimitiveType.values().length);
         var22 = PrimitiveType.values();
         var2 = var22.length;

         for(var0 = 0; var0 < var2; ++var0) {
            var14 = var22[var0];
            ((Collection)var9).add(var14.getArrayTypeName());
         }

         var23 = (Collection)var9;
         primitiveArrayTypeShortNames = (Set)var9;
         HashMap var10 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.newHashMapWithExpectedSize(PrimitiveType.values().length);
         PrimitiveType[] var20 = PrimitiveType.values();
         var2 = var20.length;

         Map var8;
         for(var0 = 0; var0 < var2; ++var0) {
            var14 = var20[var0];
            var8 = (Map)var10;
            FqNames var17 = INSTANCE;
            String var24 = var14.getTypeName().asString();
            Intrinsics.checkNotNullExpressionValue(var24, "primitiveType.typeName.asString()");
            var8.put(var17.fqNameUnsafe(var24), var14);
         }

         fqNameToPrimitiveType = (Map)var10;
         HashMap var16 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.newHashMapWithExpectedSize(PrimitiveType.values().length);
         var20 = PrimitiveType.values();
         var2 = var20.length;

         for(var0 = var1; var0 < var2; ++var0) {
            PrimitiveType var12 = var20[var0];
            var8 = (Map)var16;
            FqNames var25 = INSTANCE;
            String var18 = var12.getArrayTypeName().asString();
            Intrinsics.checkNotNullExpressionValue(var18, "primitiveType.arrayTypeName.asString()");
            var8.put(var25.fqNameUnsafe(var18), var12);
         }

         arrayClassFqNameToPrimitiveType = (Map)var16;
      }

      private FqNames() {
      }

      private final FqName annotationName(String var1) {
         FqName var2 = StandardNames.ANNOTATION_PACKAGE_FQ_NAME.child(Name.identifier(var1));
         Intrinsics.checkNotNullExpressionValue(var2, "ANNOTATION_PACKAGE_FQ_NA…e.identifier(simpleName))");
         return var2;
      }

      private final FqName collectionsFqName(String var1) {
         FqName var2 = StandardNames.COLLECTIONS_PACKAGE_FQ_NAME.child(Name.identifier(var1));
         Intrinsics.checkNotNullExpressionValue(var2, "COLLECTIONS_PACKAGE_FQ_N…e.identifier(simpleName))");
         return var2;
      }

      private final FqName fqName(String var1) {
         FqName var2 = StandardNames.BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier(var1));
         Intrinsics.checkNotNullExpressionValue(var2, "BUILT_INS_PACKAGE_FQ_NAM…e.identifier(simpleName))");
         return var2;
      }

      private final FqNameUnsafe fqNameUnsafe(String var1) {
         FqNameUnsafe var2 = this.fqName(var1).toUnsafe();
         Intrinsics.checkNotNullExpressionValue(var2, "fqName(simpleName).toUnsafe()");
         return var2;
      }

      private final FqNameUnsafe rangesFqName(String var1) {
         FqNameUnsafe var2 = StandardNames.RANGES_PACKAGE_FQ_NAME.child(Name.identifier(var1)).toUnsafe();
         Intrinsics.checkNotNullExpressionValue(var2, "RANGES_PACKAGE_FQ_NAME.c…r(simpleName)).toUnsafe()");
         return var2;
      }

      @JvmStatic
      public static final FqNameUnsafe reflect(String var0) {
         Intrinsics.checkNotNullParameter(var0, "simpleName");
         FqNameUnsafe var1 = StandardNames.KOTLIN_REFLECT_FQ_NAME.child(Name.identifier(var0)).toUnsafe();
         Intrinsics.checkNotNullExpressionValue(var1, "KOTLIN_REFLECT_FQ_NAME.c…r(simpleName)).toUnsafe()");
         return var1;
      }
   }
}
