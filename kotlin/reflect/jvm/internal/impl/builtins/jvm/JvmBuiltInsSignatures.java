package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

public final class JvmBuiltInsSignatures {
   private static final Set<String> DROP_LIST_METHOD_SIGNATURES;
   private static final Set<String> HIDDEN_CONSTRUCTOR_SIGNATURES;
   private static final Set<String> HIDDEN_METHOD_SIGNATURES;
   public static final JvmBuiltInsSignatures INSTANCE;
   private static final Set<String> MUTABLE_METHOD_SIGNATURES;
   private static final Set<String> VISIBLE_CONSTRUCTOR_SIGNATURES;
   private static final Set<String> VISIBLE_METHOD_SIGNATURES;

   static {
      JvmBuiltInsSignatures var1 = new JvmBuiltInsSignatures();
      INSTANCE = var1;
      DROP_LIST_METHOD_SIGNATURES = SetsKt.plus(SignatureBuildingComponents.INSTANCE.inJavaUtil("Collection", "toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
      SignatureBuildingComponents var0 = SignatureBuildingComponents.INSTANCE;
      HIDDEN_METHOD_SIGNATURES = SetsKt.plus(SetsKt.plus(SetsKt.plus(SetsKt.plus(SetsKt.plus(SetsKt.plus(var1.buildPrimitiveValueMethodsSet(), (Iterable)var0.inJavaUtil("List", "sort(Ljava/util/Comparator;)V")), (Iterable)var0.inJavaLang("String", "codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;")), (Iterable)var0.inJavaLang("Double", "isInfinite()Z", "isNaN()Z")), (Iterable)var0.inJavaLang("Float", "isInfinite()Z", "isNaN()Z")), (Iterable)var0.inJavaLang("Enum", "getDeclaringClass()Ljava/lang/Class;", "finalize()V")), (Iterable)var0.inJavaLang("CharSequence", "isEmpty()Z"));
      var0 = SignatureBuildingComponents.INSTANCE;
      VISIBLE_METHOD_SIGNATURES = SetsKt.plus(SetsKt.plus(SetsKt.plus(SetsKt.plus(SetsKt.plus(SetsKt.plus(var0.inJavaLang("CharSequence", "codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"), (Iterable)var0.inJavaUtil("Iterator", "forEachRemaining(Ljava/util/function/Consumer;)V")), (Iterable)var0.inJavaLang("Iterable", "forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;")), (Iterable)var0.inJavaLang("Throwable", "setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V")), (Iterable)var0.inJavaUtil("Collection", "spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z")), (Iterable)var0.inJavaUtil("List", "replaceAll(Ljava/util/function/UnaryOperator;)V")), (Iterable)var0.inJavaUtil("Map", "getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"));
      var0 = SignatureBuildingComponents.INSTANCE;
      MUTABLE_METHOD_SIGNATURES = SetsKt.plus(SetsKt.plus(var0.inJavaUtil("Collection", "removeIf(Ljava/util/function/Predicate;)Z"), (Iterable)var0.inJavaUtil("List", "replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V")), (Iterable)var0.inJavaUtil("Map", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"));
      var0 = SignatureBuildingComponents.INSTANCE;
      Set var3 = var1.buildPrimitiveStringConstructorsSet();
      String[] var2 = var0.constructors("D");
      Set var7 = SetsKt.plus(var3, (Iterable)var0.inJavaLang("Float", (String[])Arrays.copyOf(var2, var2.length)));
      String[] var5 = var0.constructors("[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;");
      HIDDEN_CONSTRUCTOR_SIGNATURES = SetsKt.plus(var7, (Iterable)var0.inJavaLang("String", (String[])Arrays.copyOf(var5, var5.length)));
      SignatureBuildingComponents var6 = SignatureBuildingComponents.INSTANCE;
      String[] var4 = var6.constructors("Ljava/lang/String;Ljava/lang/Throwable;ZZ");
      VISIBLE_CONSTRUCTOR_SIGNATURES = var6.inJavaLang("Throwable", (String[])Arrays.copyOf(var4, var4.length));
   }

   private JvmBuiltInsSignatures() {
   }

   private final Set<String> buildPrimitiveStringConstructorsSet() {
      SignatureBuildingComponents var1 = SignatureBuildingComponents.INSTANCE;
      Iterable var3 = (Iterable)CollectionsKt.listOf(new JvmPrimitiveType[]{JvmPrimitiveType.BOOLEAN, JvmPrimitiveType.BYTE, JvmPrimitiveType.DOUBLE, JvmPrimitiveType.FLOAT, JvmPrimitiveType.BYTE, JvmPrimitiveType.INT, JvmPrimitiveType.LONG, JvmPrimitiveType.SHORT});
      Collection var2 = (Collection)(new LinkedHashSet());
      Iterator var5 = var3.iterator();

      while(var5.hasNext()) {
         String var4 = ((JvmPrimitiveType)var5.next()).getWrapperFqName().shortName().asString();
         Intrinsics.checkNotNullExpressionValue(var4, "it.wrapperFqName.shortName().asString()");
         String[] var6 = var1.constructors("Ljava/lang/String;");
         CollectionsKt.addAll(var2, (Iterable)var1.inJavaLang(var4, (String[])Arrays.copyOf(var6, var6.length)));
      }

      return (Set)((LinkedHashSet)var2);
   }

   private final Set<String> buildPrimitiveValueMethodsSet() {
      SignatureBuildingComponents var2 = SignatureBuildingComponents.INSTANCE;
      Iterable var3 = (Iterable)CollectionsKt.listOf(new JvmPrimitiveType[]{JvmPrimitiveType.BOOLEAN, JvmPrimitiveType.CHAR});
      Collection var1 = (Collection)(new LinkedHashSet());
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         JvmPrimitiveType var7 = (JvmPrimitiveType)var4.next();
         String var6 = var7.getWrapperFqName().shortName().asString();
         Intrinsics.checkNotNullExpressionValue(var6, "it.wrapperFqName.shortName().asString()");
         StringBuilder var5 = new StringBuilder();
         var5.append(var7.getJavaKeywordName());
         var5.append("Value()");
         var5.append(var7.getDesc());
         CollectionsKt.addAll(var1, (Iterable)var2.inJavaLang(var6, var5.toString()));
      }

      return (Set)((LinkedHashSet)var1);
   }

   public final Set<String> getDROP_LIST_METHOD_SIGNATURES() {
      return DROP_LIST_METHOD_SIGNATURES;
   }

   public final Set<String> getHIDDEN_CONSTRUCTOR_SIGNATURES() {
      return HIDDEN_CONSTRUCTOR_SIGNATURES;
   }

   public final Set<String> getHIDDEN_METHOD_SIGNATURES() {
      return HIDDEN_METHOD_SIGNATURES;
   }

   public final Set<String> getMUTABLE_METHOD_SIGNATURES() {
      return MUTABLE_METHOD_SIGNATURES;
   }

   public final Set<String> getVISIBLE_CONSTRUCTOR_SIGNATURES() {
      return VISIBLE_CONSTRUCTOR_SIGNATURES;
   }

   public final Set<String> getVISIBLE_METHOD_SIGNATURES() {
      return VISIBLE_METHOD_SIGNATURES;
   }

   public final boolean isArrayOrPrimitiveArray(FqNameUnsafe var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      boolean var2;
      if (!Intrinsics.areEqual(var1, StandardNames.FqNames.array) && !StandardNames.isPrimitiveArray(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public final boolean isSerializableInJava(FqNameUnsafe var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      if (this.isArrayOrPrimitiveArray(var1)) {
         return true;
      } else {
         ClassId var3 = JavaToKotlinClassMap.INSTANCE.mapKotlinToJava(var1);
         if (var3 == null) {
            return false;
         } else {
            Class var4;
            try {
               var4 = Class.forName(var3.asSingleFqName().asString());
            } catch (ClassNotFoundException var2) {
               return false;
            }

            return Serializable.class.isAssignableFrom(var4);
         }
      }
   }
}
