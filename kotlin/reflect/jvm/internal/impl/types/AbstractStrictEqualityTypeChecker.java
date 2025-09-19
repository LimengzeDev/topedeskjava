package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

public final class AbstractStrictEqualityTypeChecker {
   public static final AbstractStrictEqualityTypeChecker INSTANCE = new AbstractStrictEqualityTypeChecker();

   private AbstractStrictEqualityTypeChecker() {
   }

   private final boolean strictEqualSimpleTypes(TypeSystemContext var1, SimpleTypeMarker var2, SimpleTypeMarker var3) {
      KotlinTypeMarker var7 = (KotlinTypeMarker)var2;
      int var4 = var1.argumentsCount(var7);
      KotlinTypeMarker var6 = (KotlinTypeMarker)var3;
      if (var4 == var1.argumentsCount(var6) && var1.isMarkedNullable(var2) == var1.isMarkedNullable(var3)) {
         boolean var10;
         if (var1.asDefinitelyNotNullType(var2) == null) {
            var10 = true;
         } else {
            var10 = false;
         }

         boolean var5;
         if (var1.asDefinitelyNotNullType(var3) == null) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var10 == var5 && var1.areEqualTypeConstructors(var1.typeConstructor(var2), var1.typeConstructor(var3))) {
            if (var1.identicalArguments(var2, var3)) {
               return true;
            }

            int var11 = var1.argumentsCount(var7);

            for(var4 = 0; var4 < var11; ++var4) {
               TypeArgumentMarker var9 = var1.getArgument(var7, var4);
               TypeArgumentMarker var8 = var1.getArgument(var6, var4);
               if (var1.isStarProjection(var9) != var1.isStarProjection(var8)) {
                  return false;
               }

               if (!var1.isStarProjection(var9)) {
                  if (var1.getVariance(var9) != var1.getVariance(var8)) {
                     return false;
                  }

                  if (!this.strictEqualTypesInternal(var1, var1.getType(var9), var1.getType(var8))) {
                     return false;
                  }
               }
            }

            return true;
         }
      }

      return false;
   }

   private final boolean strictEqualTypesInternal(TypeSystemContext var1, KotlinTypeMarker var2, KotlinTypeMarker var3) {
      boolean var4 = true;
      if (var2 == var3) {
         return true;
      } else {
         SimpleTypeMarker var6 = var1.asSimpleType(var2);
         SimpleTypeMarker var5 = var1.asSimpleType(var3);
         if (var6 != null && var5 != null) {
            return this.strictEqualSimpleTypes(var1, var6, var5);
         } else {
            FlexibleTypeMarker var7 = var1.asFlexibleType(var2);
            FlexibleTypeMarker var8 = var1.asFlexibleType(var3);
            if (var7 != null && var8 != null) {
               if (!this.strictEqualSimpleTypes(var1, var1.lowerBound(var7), var1.lowerBound(var8)) || !this.strictEqualSimpleTypes(var1, var1.upperBound(var7), var1.upperBound(var8))) {
                  var4 = false;
               }

               return var4;
            } else {
               return false;
            }
         }
      }
   }

   public final boolean strictEqualTypes(TypeSystemContext var1, KotlinTypeMarker var2, KotlinTypeMarker var3) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "a");
      Intrinsics.checkNotNullParameter(var3, "b");
      return this.strictEqualTypesInternal(var1, var2, var3);
   }
}
