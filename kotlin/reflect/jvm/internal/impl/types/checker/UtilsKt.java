package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;

public final class UtilsKt {
   private static final KotlinType approximate(KotlinType var0) {
      return (KotlinType)CapturedTypeApproximationKt.approximateCapturedTypes(var0).getUpper();
   }

   private static final String debugInfo(TypeConstructor var0) {
      StringBuilder var1 = new StringBuilder();
      StringBuilder var2 = new StringBuilder();
      var2.append("type: ");
      var2.append(var0);
      debugInfo$lambda-1$unaryPlus(var2.toString(), var1);
      var2 = new StringBuilder();
      var2.append("hashCode: ");
      var2.append(var0.hashCode());
      debugInfo$lambda-1$unaryPlus(var2.toString(), var1);
      var2 = new StringBuilder();
      var2.append("javaClass: ");
      var2.append(var0.getClass().getCanonicalName());
      debugInfo$lambda-1$unaryPlus(var2.toString(), var1);

      for(DeclarationDescriptor var3 = (DeclarationDescriptor)var0.getDeclarationDescriptor(); var3 != null; var3 = var3.getContainingDeclaration()) {
         var2 = new StringBuilder();
         var2.append("fqName: ");
         var2.append(DescriptorRenderer.FQ_NAMES_IN_TYPES.render(var3));
         debugInfo$lambda-1$unaryPlus(var2.toString(), var1);
         var2 = new StringBuilder();
         var2.append("javaClass: ");
         var2.append(var3.getClass().getCanonicalName());
         debugInfo$lambda-1$unaryPlus(var2.toString(), var1);
      }

      String var4 = var1.toString();
      Intrinsics.checkNotNullExpressionValue(var4, "StringBuilder().apply(builderAction).toString()");
      return var4;
   }

   private static final StringBuilder debugInfo$lambda_1$unaryPlus/* $FF was: debugInfo$lambda-1$unaryPlus*/(String var0, StringBuilder var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var1.append(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "append(value)");
      var1.append('\n');
      Intrinsics.checkNotNullExpressionValue(var1, "append('\\n')");
      return var1;
   }

   public static final KotlinType findCorrespondingSupertype(KotlinType var0, KotlinType var1, TypeCheckingProcedureCallbacks var2) {
      Intrinsics.checkNotNullParameter(var0, "subtype");
      Intrinsics.checkNotNullParameter(var1, "supertype");
      Intrinsics.checkNotNullParameter(var2, "typeCheckingProcedureCallbacks");
      ArrayDeque var6 = new ArrayDeque();
      var6.add(new SubtypePathNode(var0, (SubtypePathNode)null));
      TypeConstructor var5 = var1.getConstructor();

      while(!var6.isEmpty()) {
         SubtypePathNode var8 = (SubtypePathNode)var6.poll();
         var0 = var8.getType();
         TypeConstructor var7 = var0.getConstructor();
         Iterator var12;
         if (var2.assertEqualTypeConstructors(var7, var5)) {
            boolean var4 = var0.isMarkedNullable();

            for(var8 = var8.getPrevious(); var8 != null; var8 = var8.getPrevious()) {
               boolean var3;
               KotlinType var11;
               label80: {
                  var11 = var8.getType();
                  Iterable var13 = (Iterable)var11.getArguments();
                  if (!(var13 instanceof Collection) || !((Collection)var13).isEmpty()) {
                     var12 = var13.iterator();

                     while(var12.hasNext()) {
                        if (((TypeProjection)var12.next()).getProjectionKind() != Variance.INVARIANT) {
                           var3 = true;
                        } else {
                           var3 = false;
                        }

                        if (var3) {
                           var3 = true;
                           break label80;
                        }
                     }
                  }

                  var3 = false;
               }

               if (var3) {
                  var0 = CapturedTypeConstructorKt.wrapWithCapturingSubstitution$default(TypeConstructorSubstitution.Companion.create(var11), false, 1, (Object)null).buildSubstitutor().safeSubstitute(var0, Variance.INVARIANT);
                  Intrinsics.checkNotNullExpressionValue(var0, "TypeConstructorSubstitut…uted, Variance.INVARIANT)");
                  var0 = approximate(var0);
               } else {
                  var0 = TypeConstructorSubstitution.Companion.create(var11).buildSubstitutor().safeSubstitute(var0, Variance.INVARIANT);
                  Intrinsics.checkNotNullExpressionValue(var0, "{\n                    Ty…ARIANT)\n                }");
               }

               if (!var4 && !var11.isMarkedNullable()) {
                  var4 = false;
               } else {
                  var4 = true;
               }
            }

            TypeConstructor var10 = var0.getConstructor();
            if (var2.assertEqualTypeConstructors(var10, var5)) {
               return TypeUtils.makeNullableAsSpecified(var0, var4);
            }

            StringBuilder var9 = new StringBuilder();
            var9.append("Type constructors should be equals!\nsubstitutedSuperType: ");
            var9.append(debugInfo(var10));
            var9.append(", \n\nsupertype: ");
            var9.append(debugInfo(var5));
            var9.append(" \n");
            var9.append(var2.assertEqualTypeConstructors(var10, var5));
            throw new AssertionError(var9.toString());
         }

         var12 = var7.getSupertypes().iterator();

         while(var12.hasNext()) {
            var0 = (KotlinType)var12.next();
            Intrinsics.checkNotNullExpressionValue(var0, "immediateSupertype");
            var6.add(new SubtypePathNode(var0, var8));
         }
      }

      return null;
   }
}
