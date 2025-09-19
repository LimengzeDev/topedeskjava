package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.name.StandardClassIds;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.StringsKt;

public final class JavaToKotlinClassMap {
   private static final ClassId CLASS_CLASS_ID;
   private static final ClassId FUNCTION_N_CLASS_ID;
   private static final FqName FUNCTION_N_FQ_NAME;
   public static final JavaToKotlinClassMap INSTANCE;
   private static final ClassId K_CLASS_CLASS_ID;
   private static final ClassId K_FUNCTION_CLASS_ID;
   private static final String NUMBERED_FUNCTION_PREFIX;
   private static final String NUMBERED_K_FUNCTION_PREFIX;
   private static final String NUMBERED_K_SUSPEND_FUNCTION_PREFIX;
   private static final String NUMBERED_SUSPEND_FUNCTION_PREFIX;
   private static final HashMap<FqNameUnsafe, ClassId> javaToKotlin;
   private static final HashMap<FqNameUnsafe, ClassId> kotlinToJava;
   private static final List<PlatformMutabilityMapping> mutabilityMappings;
   private static final HashMap<FqNameUnsafe, FqName> mutableToReadOnly;
   private static final HashMap<ClassId, ClassId> mutableToReadOnlyClassId;
   private static final HashMap<FqNameUnsafe, FqName> readOnlyToMutable;
   private static final HashMap<ClassId, ClassId> readOnlyToMutableClassId;

   static {
      JavaToKotlinClassMap var3 = new JavaToKotlinClassMap();
      INSTANCE = var3;
      StringBuilder var4 = new StringBuilder();
      var4.append(FunctionClassKind.Function.getPackageFqName().toString());
      var4.append('.');
      var4.append(FunctionClassKind.Function.getClassNamePrefix());
      NUMBERED_FUNCTION_PREFIX = var4.toString();
      var4 = new StringBuilder();
      var4.append(FunctionClassKind.KFunction.getPackageFqName().toString());
      var4.append('.');
      var4.append(FunctionClassKind.KFunction.getClassNamePrefix());
      NUMBERED_K_FUNCTION_PREFIX = var4.toString();
      var4 = new StringBuilder();
      var4.append(FunctionClassKind.SuspendFunction.getPackageFqName().toString());
      var4.append('.');
      var4.append(FunctionClassKind.SuspendFunction.getClassNamePrefix());
      NUMBERED_SUSPEND_FUNCTION_PREFIX = var4.toString();
      var4 = new StringBuilder();
      var4.append(FunctionClassKind.KSuspendFunction.getPackageFqName().toString());
      var4.append('.');
      var4.append(FunctionClassKind.KSuspendFunction.getClassNamePrefix());
      NUMBERED_K_SUSPEND_FUNCTION_PREFIX = var4.toString();
      ClassId var19 = ClassId.topLevel(new FqName("kotlin.jvm.functions.FunctionN"));
      Intrinsics.checkNotNullExpressionValue(var19, "topLevel(FqName(\"kotlin.jvm.functions.FunctionN\"))");
      FUNCTION_N_CLASS_ID = var19;
      FqName var21 = var19.asSingleFqName();
      Intrinsics.checkNotNullExpressionValue(var21, "FUNCTION_N_CLASS_ID.asSingleFqName()");
      FUNCTION_N_FQ_NAME = var21;
      K_FUNCTION_CLASS_ID = StandardClassIds.INSTANCE.getKFunction();
      K_CLASS_CLASS_ID = StandardClassIds.INSTANCE.getKClass();
      CLASS_CLASS_ID = var3.classId(Class.class);
      javaToKotlin = new HashMap();
      kotlinToJava = new HashMap();
      mutableToReadOnly = new HashMap();
      readOnlyToMutable = new HashMap();
      mutableToReadOnlyClassId = new HashMap();
      readOnlyToMutableClassId = new HashMap();
      var19 = ClassId.topLevel(StandardNames.FqNames.iterable);
      Intrinsics.checkNotNullExpressionValue(var19, "topLevel(FqNames.iterable)");
      FqName var7 = StandardNames.FqNames.mutableIterable;
      FqName var5 = var19.getPackageFqName();
      FqName var6 = var19.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var6, "kotlinReadOnly.packageFqName");
      var6 = FqNamesUtilKt.tail(var7, var6);
      byte var2 = 0;
      ClassId var20 = new ClassId(var5, var6, false);
      PlatformMutabilityMapping var23 = new PlatformMutabilityMapping(var3.classId(Iterable.class), var19, var20);
      var20 = ClassId.topLevel(StandardNames.FqNames.iterator);
      Intrinsics.checkNotNullExpressionValue(var20, "topLevel(FqNames.iterator)");
      FqName var8 = StandardNames.FqNames.mutableIterator;
      var7 = var20.getPackageFqName();
      var6 = var20.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var6, "kotlinReadOnly.packageFqName");
      ClassId var25 = new ClassId(var7, FqNamesUtilKt.tail(var8, var6), false);
      PlatformMutabilityMapping var22 = new PlatformMutabilityMapping(var3.classId(Iterator.class), var20, var25);
      var25 = ClassId.topLevel(StandardNames.FqNames.collection);
      Intrinsics.checkNotNullExpressionValue(var25, "topLevel(FqNames.collection)");
      var8 = StandardNames.FqNames.mutableCollection;
      FqName var9 = var25.getPackageFqName();
      var7 = var25.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var7, "kotlinReadOnly.packageFqName");
      ClassId var29 = new ClassId(var9, FqNamesUtilKt.tail(var8, var7), false);
      PlatformMutabilityMapping var28 = new PlatformMutabilityMapping(var3.classId(Collection.class), var25, var29);
      var29 = ClassId.topLevel(StandardNames.FqNames.list);
      Intrinsics.checkNotNullExpressionValue(var29, "topLevel(FqNames.list)");
      var8 = StandardNames.FqNames.mutableList;
      FqName var10 = var29.getPackageFqName();
      var9 = var29.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var9, "kotlinReadOnly.packageFqName");
      ClassId var33 = new ClassId(var10, FqNamesUtilKt.tail(var8, var9), false);
      PlatformMutabilityMapping var32 = new PlatformMutabilityMapping(var3.classId(List.class), var29, var33);
      var33 = ClassId.topLevel(StandardNames.FqNames.set);
      Intrinsics.checkNotNullExpressionValue(var33, "topLevel(FqNames.set)");
      var9 = StandardNames.FqNames.mutableSet;
      var10 = var33.getPackageFqName();
      FqName var11 = var33.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var11, "kotlinReadOnly.packageFqName");
      ClassId var37 = new ClassId(var10, FqNamesUtilKt.tail(var9, var11), false);
      PlatformMutabilityMapping var36 = new PlatformMutabilityMapping(var3.classId(Set.class), var33, var37);
      var37 = ClassId.topLevel(StandardNames.FqNames.listIterator);
      Intrinsics.checkNotNullExpressionValue(var37, "topLevel(FqNames.listIterator)");
      var10 = StandardNames.FqNames.mutableListIterator;
      var11 = var37.getPackageFqName();
      FqName var12 = var37.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var12, "kotlinReadOnly.packageFqName");
      ClassId var39 = new ClassId(var11, FqNamesUtilKt.tail(var10, var12), false);
      PlatformMutabilityMapping var38 = new PlatformMutabilityMapping(var3.classId(ListIterator.class), var37, var39);
      var39 = ClassId.topLevel(StandardNames.FqNames.map);
      Intrinsics.checkNotNullExpressionValue(var39, "topLevel(FqNames.map)");
      var11 = StandardNames.FqNames.mutableMap;
      FqName var13 = var39.getPackageFqName();
      var12 = var39.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var12, "kotlinReadOnly.packageFqName");
      ClassId var40 = new ClassId(var13, FqNamesUtilKt.tail(var11, var12), false);
      PlatformMutabilityMapping var41 = new PlatformMutabilityMapping(var3.classId(Map.class), var39, var40);
      var39 = ClassId.topLevel(StandardNames.FqNames.map).createNestedClassId(StandardNames.FqNames.mapEntry.shortName());
      Intrinsics.checkNotNullExpressionValue(var39, "topLevel(FqNames.map).cr…mes.mapEntry.shortName())");
      var13 = StandardNames.FqNames.mutableMapEntry;
      FqName var14 = var39.getPackageFqName();
      var12 = var39.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var12, "kotlinReadOnly.packageFqName");
      ClassId var42 = new ClassId(var14, FqNamesUtilKt.tail(var13, var12), false);
      List var24 = CollectionsKt.listOf(new PlatformMutabilityMapping[]{var23, var22, var28, var32, var36, var38, var41, new PlatformMutabilityMapping(var3.classId(Map.Entry.class), var39, var42)});
      mutabilityMappings = var24;
      var3.addTopLevel(Object.class, StandardNames.FqNames.any);
      var3.addTopLevel(String.class, StandardNames.FqNames.string);
      var3.addTopLevel(CharSequence.class, StandardNames.FqNames.charSequence);
      var3.addTopLevel(Throwable.class, StandardNames.FqNames.throwable);
      var3.addTopLevel(Cloneable.class, StandardNames.FqNames.cloneable);
      var3.addTopLevel(Number.class, StandardNames.FqNames.number);
      var3.addTopLevel(Comparable.class, StandardNames.FqNames.comparable);
      var3.addTopLevel(Enum.class, StandardNames.FqNames._enum);
      var3.addTopLevel(Annotation.class, StandardNames.FqNames.annotation);
      Iterator var15 = var24.iterator();

      while(var15.hasNext()) {
         var23 = (PlatformMutabilityMapping)var15.next();
         INSTANCE.addMapping(var23);
      }

      JvmPrimitiveType[] var16 = JvmPrimitiveType.values();
      int var1 = var16.length;

      int var0;
      JavaToKotlinClassMap var26;
      for(var0 = 0; var0 < var1; ++var0) {
         JvmPrimitiveType var30 = var16[var0];
         var26 = INSTANCE;
         var20 = ClassId.topLevel(var30.getWrapperFqName());
         Intrinsics.checkNotNullExpressionValue(var20, "topLevel(jvmType.wrapperFqName)");
         PrimitiveType var31 = var30.getPrimitiveType();
         Intrinsics.checkNotNullExpressionValue(var31, "jvmType.primitiveType");
         var25 = ClassId.topLevel(StandardNames.getPrimitiveFqName(var31));
         Intrinsics.checkNotNullExpressionValue(var25, "topLevel(StandardNames.g…e(jvmType.primitiveType))");
         var26.add(var20, var25);
      }

      var15 = CompanionObjectMapping.INSTANCE.allClassesWithIntrinsicCompanions().iterator();

      while(var15.hasNext()) {
         var20 = (ClassId)var15.next();
         var26 = INSTANCE;
         StringBuilder var34 = new StringBuilder();
         var34.append("kotlin.jvm.internal.");
         var34.append(var20.getShortClassName().asString());
         var34.append("CompanionObject");
         var25 = ClassId.topLevel(new FqName(var34.toString()));
         Intrinsics.checkNotNullExpressionValue(var25, "topLevel(FqName(\"kotlin.…g() + \"CompanionObject\"))");
         var20 = var20.createNestedClassId(SpecialNames.DEFAULT_NAME_FOR_COMPANION_OBJECT);
         Intrinsics.checkNotNullExpressionValue(var20, "classId.createNestedClas…AME_FOR_COMPANION_OBJECT)");
         var26.add(var25, var20);
      }

      var0 = 0;

      while(true) {
         var1 = var2;
         if (var0 >= 23) {
            while(var1 < 22) {
               FunctionClassKind var17 = FunctionClassKind.KSuspendFunction;
               var4 = new StringBuilder();
               var4.append(var17.getPackageFqName().toString());
               var4.append('.');
               var4.append(var17.getClassNamePrefix());
               String var35 = var4.toString();
               JavaToKotlinClassMap var27 = INSTANCE;
               StringBuilder var18 = new StringBuilder();
               var18.append(var35);
               var18.append(var1);
               var27.addKotlinToJava(new FqName(var18.toString()), K_FUNCTION_CLASS_ID);
               ++var1;
            }

            var3 = INSTANCE;
            var21 = StandardNames.FqNames.nothing.toSafe();
            Intrinsics.checkNotNullExpressionValue(var21, "nothing.toSafe()");
            var3.addKotlinToJava(var21, var3.classId(Void.class));
            return;
         }

         var3 = INSTANCE;
         var4 = new StringBuilder();
         var4.append("kotlin.jvm.functions.Function");
         var4.append(var0);
         var19 = ClassId.topLevel(new FqName(var4.toString()));
         Intrinsics.checkNotNullExpressionValue(var19, "topLevel(FqName(\"kotlin.…m.functions.Function$i\"))");
         var3.add(var19, StandardNames.getFunctionClassId(var0));
         var4 = new StringBuilder();
         var4.append(NUMBERED_K_FUNCTION_PREFIX);
         var4.append(var0);
         var3.addKotlinToJava(new FqName(var4.toString()), K_FUNCTION_CLASS_ID);
         ++var0;
      }
   }

   private JavaToKotlinClassMap() {
   }

   private final void add(ClassId var1, ClassId var2) {
      this.addJavaToKotlin(var1, var2);
      FqName var3 = var2.asSingleFqName();
      Intrinsics.checkNotNullExpressionValue(var3, "kotlinClassId.asSingleFqName()");
      this.addKotlinToJava(var3, var1);
   }

   private final void addJavaToKotlin(ClassId var1, ClassId var2) {
      Map var3 = (Map)javaToKotlin;
      FqNameUnsafe var4 = var1.asSingleFqName().toUnsafe();
      Intrinsics.checkNotNullExpressionValue(var4, "javaClassId.asSingleFqName().toUnsafe()");
      var3.put(var4, var2);
   }

   private final void addKotlinToJava(FqName var1, ClassId var2) {
      Map var3 = (Map)kotlinToJava;
      FqNameUnsafe var4 = var1.toUnsafe();
      Intrinsics.checkNotNullExpressionValue(var4, "kotlinFqNameUnsafe.toUnsafe()");
      var3.put(var4, var2);
   }

   private final void addMapping(PlatformMutabilityMapping var1) {
      ClassId var3 = var1.component1();
      ClassId var2 = var1.component2();
      ClassId var5 = var1.component3();
      this.add(var3, var2);
      FqName var4 = var5.asSingleFqName();
      Intrinsics.checkNotNullExpressionValue(var4, "mutableClassId.asSingleFqName()");
      this.addKotlinToJava(var4, var3);
      ((Map)mutableToReadOnlyClassId).put(var5, var2);
      ((Map)readOnlyToMutableClassId).put(var2, var5);
      FqName var9 = var2.asSingleFqName();
      Intrinsics.checkNotNullExpressionValue(var9, "readOnlyClassId.asSingleFqName()");
      FqName var8 = var5.asSingleFqName();
      Intrinsics.checkNotNullExpressionValue(var8, "mutableClassId.asSingleFqName()");
      Map var11 = (Map)mutableToReadOnly;
      FqNameUnsafe var6 = var5.asSingleFqName().toUnsafe();
      Intrinsics.checkNotNullExpressionValue(var6, "mutableClassId.asSingleFqName().toUnsafe()");
      var11.put(var6, var9);
      Map var7 = (Map)readOnlyToMutable;
      FqNameUnsafe var10 = var9.toUnsafe();
      Intrinsics.checkNotNullExpressionValue(var10, "readOnlyFqName.toUnsafe()");
      var7.put(var10, var8);
   }

   private final void addTopLevel(Class<?> var1, FqName var2) {
      ClassId var3 = this.classId(var1);
      ClassId var4 = ClassId.topLevel(var2);
      Intrinsics.checkNotNullExpressionValue(var4, "topLevel(kotlinFqName)");
      this.add(var3, var4);
   }

   private final void addTopLevel(Class<?> var1, FqNameUnsafe var2) {
      FqName var3 = var2.toSafe();
      Intrinsics.checkNotNullExpressionValue(var3, "kotlinFqName.toSafe()");
      this.addTopLevel(var1, var3);
   }

   private final ClassId classId(Class<?> var1) {
      if (!var1.isPrimitive()) {
         var1.isArray();
      }

      Class var2 = var1.getDeclaringClass();
      ClassId var3;
      if (var2 == null) {
         var3 = ClassId.topLevel(new FqName(var1.getCanonicalName()));
         Intrinsics.checkNotNullExpressionValue(var3, "topLevel(FqName(clazz.canonicalName))");
      } else {
         var3 = this.classId(var2).createNestedClassId(Name.identifier(var1.getSimpleName()));
         Intrinsics.checkNotNullExpressionValue(var3, "classId(outer).createNes…tifier(clazz.simpleName))");
      }

      return var3;
   }

   private final boolean isKotlinFunctionWithBigArity(FqNameUnsafe var1, String var2) {
      String var5 = var1.asString();
      Intrinsics.checkNotNullExpressionValue(var5, "kotlinFqName.asString()");
      var5 = StringsKt.substringAfter(var5, var2, "");
      CharSequence var7 = (CharSequence)var5;
      int var3 = var7.length();
      boolean var4 = true;
      boolean var8;
      if (var3 > 0) {
         var8 = true;
      } else {
         var8 = false;
      }

      if (var8 && !StringsKt.startsWith$default(var7, '0', false, 2, (Object)null)) {
         Integer var6 = StringsKt.toIntOrNull(var5);
         if (var6 == null || var6 < 23) {
            var4 = false;
         }

         return var4;
      } else {
         return false;
      }
   }

   public final FqName getFUNCTION_N_FQ_NAME() {
      return FUNCTION_N_FQ_NAME;
   }

   public final List<PlatformMutabilityMapping> getMutabilityMappings() {
      return mutabilityMappings;
   }

   public final boolean isMutable(FqNameUnsafe var1) {
      return ((Map)mutableToReadOnly).containsKey(var1);
   }

   public final boolean isReadOnly(FqNameUnsafe var1) {
      return ((Map)readOnlyToMutable).containsKey(var1);
   }

   public final ClassId mapJavaToKotlin(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      return (ClassId)javaToKotlin.get(var1.toUnsafe());
   }

   public final ClassId mapKotlinToJava(FqNameUnsafe var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinFqName");
      ClassId var2;
      if (this.isKotlinFunctionWithBigArity(var1, NUMBERED_FUNCTION_PREFIX)) {
         var2 = FUNCTION_N_CLASS_ID;
      } else if (this.isKotlinFunctionWithBigArity(var1, NUMBERED_SUSPEND_FUNCTION_PREFIX)) {
         var2 = FUNCTION_N_CLASS_ID;
      } else if (this.isKotlinFunctionWithBigArity(var1, NUMBERED_K_FUNCTION_PREFIX)) {
         var2 = K_FUNCTION_CLASS_ID;
      } else if (this.isKotlinFunctionWithBigArity(var1, NUMBERED_K_SUSPEND_FUNCTION_PREFIX)) {
         var2 = K_FUNCTION_CLASS_ID;
      } else {
         var2 = (ClassId)kotlinToJava.get(var1);
      }

      return var2;
   }

   public final FqName mutableToReadOnly(FqNameUnsafe var1) {
      return (FqName)((Map)mutableToReadOnly).get(var1);
   }

   public final FqName readOnlyToMutable(FqNameUnsafe var1) {
      return (FqName)((Map)readOnlyToMutable).get(var1);
   }

   public static final class PlatformMutabilityMapping {
      private final ClassId javaClass;
      private final ClassId kotlinMutable;
      private final ClassId kotlinReadOnly;

      public PlatformMutabilityMapping(ClassId var1, ClassId var2, ClassId var3) {
         Intrinsics.checkNotNullParameter(var1, "javaClass");
         Intrinsics.checkNotNullParameter(var2, "kotlinReadOnly");
         Intrinsics.checkNotNullParameter(var3, "kotlinMutable");
         super();
         this.javaClass = var1;
         this.kotlinReadOnly = var2;
         this.kotlinMutable = var3;
      }

      public final ClassId component1() {
         return this.javaClass;
      }

      public final ClassId component2() {
         return this.kotlinReadOnly;
      }

      public final ClassId component3() {
         return this.kotlinMutable;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof PlatformMutabilityMapping)) {
            return false;
         } else {
            PlatformMutabilityMapping var2 = (PlatformMutabilityMapping)var1;
            if (!Intrinsics.areEqual(this.javaClass, var2.javaClass)) {
               return false;
            } else if (!Intrinsics.areEqual(this.kotlinReadOnly, var2.kotlinReadOnly)) {
               return false;
            } else {
               return Intrinsics.areEqual(this.kotlinMutable, var2.kotlinMutable);
            }
         }
      }

      public final ClassId getJavaClass() {
         return this.javaClass;
      }

      public int hashCode() {
         return (this.javaClass.hashCode() * 31 + this.kotlinReadOnly.hashCode()) * 31 + this.kotlinMutable.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("PlatformMutabilityMapping(javaClass=");
         var1.append(this.javaClass);
         var1.append(", kotlinReadOnly=");
         var1.append(this.kotlinReadOnly);
         var1.append(", kotlinMutable=");
         var1.append(this.kotlinMutable);
         var1.append(')');
         return var1.toString();
      }
   }
}
