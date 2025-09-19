package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class AnnotationUtilKt {
   private static final Name DEPRECATED_LEVEL_NAME;
   private static final Name DEPRECATED_MESSAGE_NAME;
   private static final Name DEPRECATED_REPLACE_WITH_NAME;
   private static final Name REPLACE_WITH_EXPRESSION_NAME;
   private static final Name REPLACE_WITH_IMPORTS_NAME;

   static {
      Name var0 = Name.identifier("message");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"message\")");
      DEPRECATED_MESSAGE_NAME = var0;
      var0 = Name.identifier("replaceWith");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"replaceWith\")");
      DEPRECATED_REPLACE_WITH_NAME = var0;
      var0 = Name.identifier("level");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"level\")");
      DEPRECATED_LEVEL_NAME = var0;
      var0 = Name.identifier("expression");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"expression\")");
      REPLACE_WITH_EXPRESSION_NAME = var0;
      var0 = Name.identifier("imports");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"imports\")");
      REPLACE_WITH_IMPORTS_NAME = var0;
   }

   public static final AnnotationDescriptor createDeprecatedAnnotation(KotlinBuiltIns var0, String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "message");
      Intrinsics.checkNotNullParameter(var2, "replaceWith");
      Intrinsics.checkNotNullParameter(var3, "level");
      BuiltInAnnotationDescriptor var4 = new BuiltInAnnotationDescriptor(var0, StandardNames.FqNames.replaceWith, MapsKt.mapOf(new Pair[]{TuplesKt.to(REPLACE_WITH_EXPRESSION_NAME, new StringValue(var2)), TuplesKt.to(REPLACE_WITH_IMPORTS_NAME, new ArrayValue(CollectionsKt.emptyList(), (Function1)(new Function1<ModuleDescriptor, KotlinType>(var0) {
         final KotlinBuiltIns $this_createDeprecatedAnnotation;

         {
            this.$this_createDeprecatedAnnotation = var1;
         }

         public final KotlinType invoke(ModuleDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "module");
            SimpleType var2 = var1.getBuiltIns().getArrayType(Variance.INVARIANT, (KotlinType)this.$this_createDeprecatedAnnotation.getStringType());
            Intrinsics.checkNotNullExpressionValue(var2, "module.builtIns.getArray…ce.INVARIANT, stringType)");
            return (KotlinType)var2;
         }
      })))}));
      FqName var8 = StandardNames.FqNames.deprecated;
      Pair var7 = TuplesKt.to(DEPRECATED_MESSAGE_NAME, new StringValue(var1));
      Pair var10 = TuplesKt.to(DEPRECATED_REPLACE_WITH_NAME, new AnnotationValue((AnnotationDescriptor)var4));
      Name var6 = DEPRECATED_LEVEL_NAME;
      ClassId var5 = ClassId.topLevel(StandardNames.FqNames.deprecationLevel);
      Intrinsics.checkNotNullExpressionValue(var5, "topLevel(StandardNames.FqNames.deprecationLevel)");
      Name var9 = Name.identifier(var3);
      Intrinsics.checkNotNullExpressionValue(var9, "identifier(level)");
      return (AnnotationDescriptor)(new BuiltInAnnotationDescriptor(var0, var8, MapsKt.mapOf(new Pair[]{var7, var10, TuplesKt.to(var6, new EnumValue(var5, var9))})));
   }

   // $FF: synthetic method
   public static AnnotationDescriptor createDeprecatedAnnotation$default(KotlinBuiltIns var0, String var1, String var2, String var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = "";
      }

      if ((var4 & 4) != 0) {
         var3 = "WARNING";
      }

      return createDeprecatedAnnotation(var0, var1, var2, var3);
   }
}
