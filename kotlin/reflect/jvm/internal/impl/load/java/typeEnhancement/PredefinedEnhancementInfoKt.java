package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.kotlin.SignatureBuildingComponents;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

public final class PredefinedEnhancementInfoKt {
   private static final JavaTypeQualifiers NOT_NULLABLE;
   private static final JavaTypeQualifiers NOT_PLATFORM;
   private static final JavaTypeQualifiers NULLABLE;
   private static final Map<String, PredefinedFunctionEnhancementInfo> PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE;

   static {
      NULLABLE = new JavaTypeQualifiers(NullabilityQualifier.NULLABLE, (MutabilityQualifier)null, false, false, 8, (DefaultConstructorMarker)null);
      NOT_PLATFORM = new JavaTypeQualifiers(NullabilityQualifier.NOT_NULL, (MutabilityQualifier)null, false, false, 8, (DefaultConstructorMarker)null);
      NOT_NULLABLE = new JavaTypeQualifiers(NullabilityQualifier.NOT_NULL, (MutabilityQualifier)null, true, false, 8, (DefaultConstructorMarker)null);
      SignatureBuildingComponents var2 = SignatureBuildingComponents.INSTANCE;
      String var1 = var2.javaLang("Object");
      String var6 = var2.javaFunction("Predicate");
      String var8 = var2.javaFunction("Function");
      String var7 = var2.javaFunction("Consumer");
      String var5 = var2.javaFunction("BiFunction");
      String var3 = var2.javaFunction("BiConsumer");
      String var11 = var2.javaFunction("UnaryOperator");
      String var9 = var2.javaUtil("stream/Stream");
      String var4 = var2.javaUtil("Optional");
      SignatureEnhancementBuilder var0 = new SignatureEnhancementBuilder();
      (var0.new ClassEnhancementBuilder(var2.javaUtil("Iterator"))).function("forEachRemaining", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var7) {
         final String $JFConsumer;

         {
            this.$JFConsumer = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JFConsumer, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
         }
      }));
      (var0.new ClassEnhancementBuilder(var2.javaLang("Iterable"))).function("spliterator", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var2) {
         final SignatureBuildingComponents $this_signatures;

         {
            this.$this_signatures = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.returns(this.$this_signatures.javaUtil("Spliterator"), PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
         }
      }));
      SignatureEnhancementBuilder.ClassEnhancementBuilder var10 = var0.new ClassEnhancementBuilder(var2.javaUtil("Collection"));
      var10.function("removeIf", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var6) {
         final String $JFPredicate;

         {
            this.$JFPredicate = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JFPredicate, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.returns(JvmPrimitiveType.BOOLEAN);
         }
      }));
      var10.function("stream", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var9) {
         final String $JUStream;

         {
            this.$JUStream = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.returns(this.$JUStream, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
         }
      }));
      var10.function("parallelStream", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var9) {
         final String $JUStream;

         {
            this.$JUStream = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.returns(this.$JUStream, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
         }
      }));
      (var0.new ClassEnhancementBuilder(var2.javaUtil("List"))).function("replaceAll", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var11) {
         final String $JFUnaryOperator;

         {
            this.$JFUnaryOperator = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JFUnaryOperator, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
         }
      }));
      SignatureEnhancementBuilder.ClassEnhancementBuilder var12 = var0.new ClassEnhancementBuilder(var2.javaUtil("Map"));
      var12.function("forEach", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var3) {
         final String $JFBiConsumer;

         {
            this.$JFBiConsumer = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JFBiConsumer, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
         }
      }));
      var12.function("putIfAbsent", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1) {
         final String $JLObject;

         {
            this.$JLObject = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
         }
      }));
      var12.function("replace", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1) {
         final String $JLObject;

         {
            this.$JLObject = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
         }
      }));
      var12.function("replace", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1) {
         final String $JLObject;

         {
            this.$JLObject = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.returns(JvmPrimitiveType.BOOLEAN);
         }
      }));
      var12.function("replaceAll", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var5) {
         final String $JFBiFunction;

         {
            this.$JFBiFunction = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JFBiFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
         }
      }));
      var12.function("compute", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1, var5) {
         final String $JFBiFunction;
         final String $JLObject;

         {
            this.$JLObject = var1;
            this.$JFBiFunction = var2;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.parameter(this.$JFBiFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NULLABLE, PredefinedEnhancementInfoKt.NULLABLE);
            var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
         }
      }));
      var12.function("computeIfAbsent", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1, var8) {
         final String $JFFunction;
         final String $JLObject;

         {
            this.$JLObject = var1;
            this.$JFFunction = var2;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.parameter(this.$JFFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
         }
      }));
      var12.function("computeIfPresent", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1, var5) {
         final String $JFBiFunction;
         final String $JLObject;

         {
            this.$JLObject = var1;
            this.$JFBiFunction = var2;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.parameter(this.$JFBiFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE, PredefinedEnhancementInfoKt.NULLABLE);
            var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
         }
      }));
      var12.function("merge", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1, var5) {
         final String $JFBiFunction;
         final String $JLObject;

         {
            this.$JLObject = var1;
            this.$JFBiFunction = var2;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_NULLABLE);
            var1.parameter(this.$JFBiFunction, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE, PredefinedEnhancementInfoKt.NOT_NULLABLE, PredefinedEnhancementInfoKt.NULLABLE);
            var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
         }
      }));
      var12 = var0.new ClassEnhancementBuilder(var4);
      var12.function("empty", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var4) {
         final String $JUOptional;

         {
            this.$JUOptional = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.returns(this.$JUOptional, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
         }
      }));
      var12.function("of", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1, var4) {
         final String $JLObject;
         final String $JUOptional;

         {
            this.$JLObject = var1;
            this.$JUOptional = var2;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_NULLABLE);
            var1.returns(this.$JUOptional, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
         }
      }));
      var12.function("ofNullable", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1, var4) {
         final String $JLObject;
         final String $JUOptional;

         {
            this.$JLObject = var1;
            this.$JUOptional = var2;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
            var1.returns(this.$JUOptional, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
         }
      }));
      var12.function("get", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1) {
         final String $JLObject;

         {
            this.$JLObject = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NOT_NULLABLE);
         }
      }));
      var12.function("ifPresent", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var7) {
         final String $JFConsumer;

         {
            this.$JFConsumer = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JFConsumer, PredefinedEnhancementInfoKt.NOT_PLATFORM, PredefinedEnhancementInfoKt.NOT_NULLABLE);
         }
      }));
      (var0.new ClassEnhancementBuilder(var2.javaLang("ref/Reference"))).function("get", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1) {
         final String $JLObject;

         {
            this.$JLObject = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NULLABLE);
         }
      }));
      (var0.new ClassEnhancementBuilder(var6)).function("test", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1) {
         final String $JLObject;

         {
            this.$JLObject = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.returns(JvmPrimitiveType.BOOLEAN);
         }
      }));
      (var0.new ClassEnhancementBuilder(var2.javaFunction("BiPredicate"))).function("test", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1) {
         final String $JLObject;

         {
            this.$JLObject = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.returns(JvmPrimitiveType.BOOLEAN);
         }
      }));
      (var0.new ClassEnhancementBuilder(var7)).function("accept", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1) {
         final String $JLObject;

         {
            this.$JLObject = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
         }
      }));
      (var0.new ClassEnhancementBuilder(var3)).function("accept", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1) {
         final String $JLObject;

         {
            this.$JLObject = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
         }
      }));
      (var0.new ClassEnhancementBuilder(var8)).function("apply", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1) {
         final String $JLObject;

         {
            this.$JLObject = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
         }
      }));
      (var0.new ClassEnhancementBuilder(var5)).function("apply", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1) {
         final String $JLObject;

         {
            this.$JLObject = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.parameter(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
            var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
         }
      }));
      (var0.new ClassEnhancementBuilder(var2.javaFunction("Supplier"))).function("get", (Function1)(new Function1<SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder, Unit>(var1) {
         final String $JLObject;

         {
            this.$JLObject = var1;
         }

         public final void invoke(SignatureEnhancementBuilder.ClassEnhancementBuilder.FunctionEnhancementBuilder var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$function");
            var1.returns(this.$JLObject, PredefinedEnhancementInfoKt.NOT_PLATFORM);
         }
      }));
      PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE = var0.build();
   }

   public static final Map<String, PredefinedFunctionEnhancementInfo> getPREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE() {
      return PREDEFINED_FUNCTION_ENHANCEMENT_INFO_BY_SIGNATURE;
   }
}
