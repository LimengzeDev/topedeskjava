package kotlin.reflect.jvm.internal.impl.types;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;

public final class ExpandedTypeUtilsKt {
   public static final KotlinTypeMarker computeExpandedTypeForInlineClass(TypeSystemCommonBackendContext var0, KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "inlineClassType");
      return computeExpandedTypeInner(var0, var1, new HashSet());
   }

   private static final KotlinTypeMarker computeExpandedTypeInner(TypeSystemCommonBackendContext var0, KotlinTypeMarker var1, HashSet<TypeConstructorMarker> var2) {
      TypeConstructorMarker var5 = var0.typeConstructor(var1);
      if (!var2.add(var5)) {
         return null;
      } else {
         KotlinTypeMarker var6;
         KotlinTypeMarker var8;
         label101: {
            TypeParameterMarker var4 = var0.getTypeParameterClassifier(var5);
            KotlinTypeMarker var7;
            if (var4 != null) {
               KotlinTypeMarker var9 = var0.getRepresentativeUpperBound(var4);
               var8 = computeExpandedTypeInner(var0, var9, var2);
               if (var8 == null) {
                  var8 = null;
                  return var8;
               }

               boolean var3;
               if (var0.isInlineClass(var0.typeConstructor(var9)) || var9 instanceof SimpleTypeMarker && var0.isPrimitiveType((SimpleTypeMarker)var9)) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var8 instanceof SimpleTypeMarker && var0.isPrimitiveType((SimpleTypeMarker)var8) && var0.isNullableType(var1) && var3) {
                  var6 = var0.makeNullable(var9);
                  break label101;
               }

               var7 = var8;
               if (!var0.isNullableType(var8)) {
                  if (var0.isMarkedNullable(var1)) {
                     var6 = var0.makeNullable(var8);
                     break label101;
                  }

                  var7 = var8;
               }
            } else {
               var8 = var1;
               if (!var0.isInlineClass(var5)) {
                  return var8;
               }

               var8 = var0.getUnsubstitutedUnderlyingType(var1);
               if (var8 == null) {
                  return null;
               }

               var7 = computeExpandedTypeInner(var0, var8, var2);
               if (var7 == null) {
                  return null;
               }

               if (var0.isNullableType(var1)) {
                  if (var0.isNullableType(var7)) {
                     var8 = var1;
                     return var8;
                  } else {
                     if (var7 instanceof SimpleTypeMarker && var0.isPrimitiveType((SimpleTypeMarker)var7)) {
                        var8 = var1;
                     } else {
                        var8 = var0.makeNullable(var7);
                     }

                     return var8;
                  }
               }
            }

            var8 = var7;
            return var8;
         }

         var8 = var6;
         return var8;
      }
   }
}
