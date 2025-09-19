package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.FilteredAnnotations;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class TypeSubstitutionKt {
   public static final SimpleType asSimpleType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var1 = var0.unwrap();
      SimpleType var2;
      if (var1 instanceof SimpleType) {
         var2 = (SimpleType)var1;
      } else {
         var2 = null;
      }

      if (var2 != null) {
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("This is should be simple type: ");
         var3.append(var0);
         throw new IllegalStateException(var3.toString().toString());
      }
   }

   public static final KotlinType replace(KotlinType var0, List<? extends TypeProjection> var1, Annotations var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "newArguments");
      Intrinsics.checkNotNullParameter(var2, "newAnnotations");
      return replace$default(var0, var1, var2, (List)null, 4, (Object)null);
   }

   public static final KotlinType replace(KotlinType var0, List<? extends TypeProjection> var1, Annotations var2, List<? extends TypeProjection> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "newArguments");
      Intrinsics.checkNotNullParameter(var2, "newAnnotations");
      Intrinsics.checkNotNullParameter(var3, "newArgumentsForUpperBound");
      if ((var1.isEmpty() || var1 == var0.getArguments()) && var2 == var0.getAnnotations()) {
         return var0;
      } else {
         TypeAttributes var5 = var0.getAttributes();
         Annotations var4 = var2;
         if (var2 instanceof FilteredAnnotations) {
            var4 = var2;
            if (var2.isEmpty()) {
               var4 = Annotations.Companion.getEMPTY();
            }
         }

         TypeAttributes var8 = TypeAttributesKt.replaceAnnotations(var5, var4);
         UnwrappedType var6 = var0.unwrap();
         if (var6 instanceof FlexibleType) {
            FlexibleType var7 = (FlexibleType)var6;
            var0 = (KotlinType)KotlinTypeFactory.flexibleType(replace(var7.getLowerBound(), var1, var8), replace(var7.getUpperBound(), var3, var8));
         } else {
            if (!(var6 instanceof SimpleType)) {
               throw new NoWhenBranchMatchedException();
            }

            var0 = (KotlinType)replace((SimpleType)var6, var1, var8);
         }

         return var0;
      }
   }

   public static final SimpleType replace(SimpleType var0, List<? extends TypeProjection> var1, TypeAttributes var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "newArguments");
      Intrinsics.checkNotNullParameter(var2, "newAttributes");
      if (var1.isEmpty() && var2 == var0.getAttributes()) {
         return var0;
      } else {
         return var1.isEmpty() ? var0.replaceAttributes(var2) : KotlinTypeFactory.simpleType$default(var2, var0.getConstructor(), var1, var0.isMarkedNullable(), (KotlinTypeRefiner)null, 16, (Object)null);
      }
   }

   // $FF: synthetic method
   public static KotlinType replace$default(KotlinType var0, List var1, Annotations var2, List var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.getArguments();
      }

      if ((var4 & 2) != 0) {
         var2 = var0.getAnnotations();
      }

      if ((var4 & 4) != 0) {
         var3 = var1;
      }

      return replace(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static SimpleType replace$default(SimpleType var0, List var1, TypeAttributes var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.getArguments();
      }

      if ((var3 & 2) != 0) {
         var2 = var0.getAttributes();
      }

      return replace(var0, var1, var2);
   }
}
