package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public final class IntersectionTypeKt {
   public static final UnwrappedType intersectTypes(List<? extends UnwrappedType> var0) {
      Intrinsics.checkNotNullParameter(var0, "types");
      int var1 = var0.size();
      if (var1 == 0) {
         throw new IllegalStateException("Expected some types".toString());
      } else if (var1 == 1) {
         return (UnwrappedType)CollectionsKt.single(var0);
      } else {
         Iterable var4 = (Iterable)var0;
         Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
         Iterator var5 = var4.iterator();
         boolean var8 = false;

         boolean var2;
         SimpleType var9;
         for(var2 = false; var5.hasNext(); var6.add(var9)) {
            UnwrappedType var3 = (UnwrappedType)var5.next();
            if (!var8 && !KotlinTypeKt.isError((KotlinType)var3)) {
               var8 = false;
            } else {
               var8 = true;
            }

            if (var3 instanceof SimpleType) {
               var9 = (SimpleType)var3;
            } else {
               if (!(var3 instanceof FlexibleType)) {
                  throw new NoWhenBranchMatchedException();
               }

               if (DynamicTypesKt.isDynamic((KotlinType)var3)) {
                  return var3;
               }

               var9 = ((FlexibleType)var3).getLowerBound();
               var2 = true;
            }
         }

         List var10 = (List)var6;
         if (var8) {
            return (UnwrappedType)ErrorUtils.createErrorType(ErrorTypeKind.INTERSECTION_OF_ERROR_TYPES, var0.toString());
         } else if (!var2) {
            return (UnwrappedType)TypeIntersector.INSTANCE.intersectTypes$descriptors(var10);
         } else {
            Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
            Iterator var11 = var4.iterator();

            while(var11.hasNext()) {
               var7.add(FlexibleTypesKt.upperIfFlexible((KotlinType)((UnwrappedType)var11.next())));
            }

            var0 = (List)var7;
            return KotlinTypeFactory.flexibleType(TypeIntersector.INSTANCE.intersectTypes$descriptors(var10), TypeIntersector.INSTANCE.intersectTypes$descriptors(var0));
         }
      }
   }
}
