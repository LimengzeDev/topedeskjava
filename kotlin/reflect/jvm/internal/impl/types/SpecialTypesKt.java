package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;

public final class SpecialTypesKt {
   public static final AbbreviatedType getAbbreviatedType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var1 = var0.unwrap();
      AbbreviatedType var2;
      if (var1 instanceof AbbreviatedType) {
         var2 = (AbbreviatedType)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final SimpleType getAbbreviation(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      AbbreviatedType var1 = getAbbreviatedType(var0);
      SimpleType var2;
      if (var1 != null) {
         var2 = var1.getAbbreviation();
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final boolean isDefinitelyNotNullType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.unwrap() instanceof DefinitelyNotNullType;
   }

   private static final IntersectionTypeConstructor makeDefinitelyNotNullOrNotNull(IntersectionTypeConstructor var0) {
      Iterable var3 = (Iterable)var0.getSupertypes();
      Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
      Iterator var6 = var3.iterator();
      boolean var1 = false;

      while(true) {
         boolean var2 = var6.hasNext();
         KotlinType var4 = null;
         var3 = null;
         if (!var2) {
            List var9 = (List)var5;
            if (!var1) {
               var0 = var4;
            } else {
               var4 = var0.getAlternativeType();
               KotlinType var7 = var3;
               if (var4 != null) {
                  var7 = var4;
                  if (TypeUtils.isNullableType(var4)) {
                     var7 = (KotlinType)makeDefinitelyNotNullOrNotNull$default(var4.unwrap(), false, 1, (Object)null);
                  }
               }

               var0 = (new IntersectionTypeConstructor((Collection)var9)).setAlternative(var7);
            }

            return var0;
         }

         var4 = (KotlinType)var6.next();
         KotlinType var8 = var4;
         if (TypeUtils.isNullableType(var4)) {
            var8 = (KotlinType)makeDefinitelyNotNullOrNotNull$default(var4.unwrap(), false, 1, (Object)null);
            var1 = true;
         }

         var5.add(var8);
      }
   }

   public static final UnwrappedType makeDefinitelyNotNullOrNotNull(UnwrappedType var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      DefinitelyNotNullType var2 = DefinitelyNotNullType.Companion.makeDefinitelyNotNull(var0, var1);
      Object var3;
      if (var2 != null) {
         var3 = var2;
      } else {
         SimpleType var4 = makeIntersectionTypeDefinitelyNotNullOrNotNull((KotlinType)var0);
         if (var4 == null) {
            var0 = var0.makeNullableAsSpecified(false);
            return var0;
         }

         var3 = var4;
      }

      var0 = (UnwrappedType)var3;
      return var0;
   }

   // $FF: synthetic method
   public static UnwrappedType makeDefinitelyNotNullOrNotNull$default(UnwrappedType var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = false;
      }

      return makeDefinitelyNotNullOrNotNull(var0, var1);
   }

   private static final SimpleType makeIntersectionTypeDefinitelyNotNullOrNotNull(KotlinType var0) {
      TypeConstructor var1 = var0.getConstructor();
      IntersectionTypeConstructor var2;
      if (var1 instanceof IntersectionTypeConstructor) {
         var2 = (IntersectionTypeConstructor)var1;
      } else {
         var2 = null;
      }

      if (var2 == null) {
         return null;
      } else {
         var2 = makeDefinitelyNotNullOrNotNull(var2);
         return var2 == null ? null : var2.createType();
      }
   }

   public static final SimpleType makeSimpleTypeDefinitelyNotNullOrNotNull(SimpleType var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      DefinitelyNotNullType var2 = DefinitelyNotNullType.Companion.makeDefinitelyNotNull((UnwrappedType)var0, var1);
      SimpleType var4;
      if (var2 != null) {
         var4 = (SimpleType)var2;
      } else {
         SimpleType var3 = makeIntersectionTypeDefinitelyNotNullOrNotNull((KotlinType)var0);
         var4 = var3;
         if (var3 == null) {
            var4 = var0.makeNullableAsSpecified(false);
         }
      }

      return var4;
   }

   // $FF: synthetic method
   public static SimpleType makeSimpleTypeDefinitelyNotNullOrNotNull$default(SimpleType var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = false;
      }

      return makeSimpleTypeDefinitelyNotNullOrNotNull(var0, var1);
   }

   public static final SimpleType withAbbreviation(SimpleType var0, SimpleType var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "abbreviatedType");
      return KotlinTypeKt.isError((KotlinType)var0) ? var0 : (SimpleType)(new AbbreviatedType(var0, var1));
   }

   public static final NewCapturedType withNotNullProjection(NewCapturedType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return new NewCapturedType(var0.getCaptureStatus(), var0.getConstructor(), var0.getLowerType(), var0.getAttributes(), var0.isMarkedNullable(), true);
   }
}
