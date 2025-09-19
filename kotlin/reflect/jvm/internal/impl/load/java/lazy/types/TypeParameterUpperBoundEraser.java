package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class TypeParameterUpperBoundEraser {
   private final Lazy erroneousErasedBound$delegate;
   private final MemoizedFunctionToNotNull<DataToEraseUpperBound, KotlinType> getErasedUpperBound;
   private final RawSubstitution rawSubstitution;
   private final LockBasedStorageManager storage;

   public TypeParameterUpperBoundEraser() {
      this((RawSubstitution)null, 1, (DefaultConstructorMarker)null);
   }

   public TypeParameterUpperBoundEraser(RawSubstitution var1) {
      LockBasedStorageManager var3 = new LockBasedStorageManager("Type parameter upper bound erasion results");
      this.storage = var3;
      this.erroneousErasedBound$delegate = LazyKt.lazy((Function0)(new Function0<ErrorType>(this) {
         final TypeParameterUpperBoundEraser this$0;

         {
            this.this$0 = var1;
         }

         public final ErrorType invoke() {
            return ErrorUtils.createErrorType(ErrorTypeKind.CANNOT_COMPUTE_ERASED_BOUND, this.this$0.toString());
         }
      }));
      RawSubstitution var2 = var1;
      if (var1 == null) {
         var2 = new RawSubstitution(this);
      }

      this.rawSubstitution = var2;
      MemoizedFunctionToNotNull var4 = var3.createMemoizedFunction((Function1)(new Function1<DataToEraseUpperBound, KotlinType>(this) {
         final TypeParameterUpperBoundEraser this$0;

         {
            this.this$0 = var1;
         }

         public final KotlinType invoke(DataToEraseUpperBound var1) {
            return this.this$0.getErasedUpperBoundInternal(var1.getTypeParameter(), var1.isRaw(), var1.getTypeAttr());
         }
      }));
      Intrinsics.checkNotNullExpressionValue(var4, "storage.createMemoizedFu… isRaw, typeAttr) }\n    }");
      this.getErasedUpperBound = var4;
   }

   // $FF: synthetic method
   public TypeParameterUpperBoundEraser(RawSubstitution var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   private final KotlinType getDefaultType(JavaTypeAttributes var1) {
      SimpleType var3 = var1.getDefaultType();
      KotlinType var4;
      if (var3 != null) {
         KotlinType var2 = TypeUtilsKt.replaceArgumentsWithStarProjections((KotlinType)var3);
         var4 = var2;
         if (var2 != null) {
            return var4;
         }
      }

      var4 = (KotlinType)this.getErroneousErasedBound();
      return var4;
   }

   private final KotlinType getErasedUpperBoundInternal(TypeParameterDescriptor var1, boolean var2, JavaTypeAttributes var3) {
      Set var6 = var3.getVisitedTypeParameters();
      if (var6 != null && var6.contains(var1.getOriginal())) {
         return this.getDefaultType(var3);
      } else {
         SimpleType var4 = var1.getDefaultType();
         Intrinsics.checkNotNullExpressionValue(var4, "typeParameter.defaultType");
         Iterable var13 = (Iterable)TypeUtilsKt.extractTypeParametersFromUpperBounds((KotlinType)var4, var6);
         Map var5 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var13, 10)), 16)));
         Iterator var7 = var13.iterator();

         while(var7.hasNext()) {
            TypeParameterDescriptor var8 = (TypeParameterDescriptor)var7.next();
            TypeProjection var15;
            if (var6 != null && var6.contains(var8)) {
               var15 = JavaTypeResolverKt.makeStarProjection(var8, var3);
            } else {
               RawSubstitution var9 = this.rawSubstitution;
               JavaTypeAttributes var14;
               if (var2) {
                  var14 = var3;
               } else {
                  var14 = var3.withFlexibility(JavaTypeFlexibility.INFLEXIBLE);
               }

               KotlinType var10 = this.getErasedUpperBound$descriptors_jvm(var8, var2, var3.withNewVisitedTypeParameter(var1));
               Intrinsics.checkNotNullExpressionValue(var10, "getErasedUpperBound(it, …Parameter(typeParameter))");
               var15 = var9.computeProjection(var8, var14, var10);
            }

            Pair var17 = TuplesKt.to(var8.getTypeConstructor(), var15);
            var5.put(var17.getFirst(), var17.getSecond());
         }

         TypeSubstitutor var16 = TypeSubstitutor.create((TypeSubstitution)TypeConstructorSubstitution.Companion.createByConstructorsMap$default(TypeConstructorSubstitution.Companion, var5, false, 2, (Object)null));
         Intrinsics.checkNotNullExpressionValue(var16, "create(TypeConstructorSu…rsMap(erasedUpperBounds))");
         List var11 = var1.getUpperBounds();
         Intrinsics.checkNotNullExpressionValue(var11, "typeParameter.upperBounds");
         KotlinType var19 = (KotlinType)CollectionsKt.first(var11);
         if (var19.getConstructor().getDeclarationDescriptor() instanceof ClassDescriptor) {
            Intrinsics.checkNotNullExpressionValue(var19, "firstUpperBound");
            return TypeUtilsKt.replaceArgumentsWithStarProjectionOrMapped(var19, var16, var5, Variance.OUT_VARIANCE, var3.getVisitedTypeParameters());
         } else {
            Set var18 = var3.getVisitedTypeParameters();
            Set var12 = var18;
            if (var18 == null) {
               var12 = SetsKt.setOf(this);
            }

            ClassifierDescriptor var20 = var19.getConstructor().getDeclarationDescriptor();
            Intrinsics.checkNotNull(var20, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");

            for(TypeParameterDescriptor var21 = (TypeParameterDescriptor)var20; !var12.contains(var21); var21 = (TypeParameterDescriptor)var20) {
               List var22 = var21.getUpperBounds();
               Intrinsics.checkNotNullExpressionValue(var22, "current.upperBounds");
               KotlinType var23 = (KotlinType)CollectionsKt.first(var22);
               if (var23.getConstructor().getDeclarationDescriptor() instanceof ClassDescriptor) {
                  Intrinsics.checkNotNullExpressionValue(var23, "nextUpperBound");
                  return TypeUtilsKt.replaceArgumentsWithStarProjectionOrMapped(var23, var16, var5, Variance.OUT_VARIANCE, var3.getVisitedTypeParameters());
               }

               var20 = var23.getConstructor().getDeclarationDescriptor();
               Intrinsics.checkNotNull(var20, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
            }

            return this.getDefaultType(var3);
         }
      }
   }

   private final ErrorType getErroneousErasedBound() {
      return (ErrorType)this.erroneousErasedBound$delegate.getValue();
   }

   public final KotlinType getErasedUpperBound$descriptors_jvm(TypeParameterDescriptor var1, boolean var2, JavaTypeAttributes var3) {
      Intrinsics.checkNotNullParameter(var1, "typeParameter");
      Intrinsics.checkNotNullParameter(var3, "typeAttr");
      return (KotlinType)this.getErasedUpperBound.invoke(new DataToEraseUpperBound(var1, var2, var3));
   }

   private static final class DataToEraseUpperBound {
      private final boolean isRaw;
      private final JavaTypeAttributes typeAttr;
      private final TypeParameterDescriptor typeParameter;

      public DataToEraseUpperBound(TypeParameterDescriptor var1, boolean var2, JavaTypeAttributes var3) {
         Intrinsics.checkNotNullParameter(var1, "typeParameter");
         Intrinsics.checkNotNullParameter(var3, "typeAttr");
         super();
         this.typeParameter = var1;
         this.isRaw = var2;
         this.typeAttr = var3;
      }

      public boolean equals(Object var1) {
         boolean var2 = var1 instanceof DataToEraseUpperBound;
         boolean var3 = false;
         if (!var2) {
            return false;
         } else {
            DataToEraseUpperBound var4 = (DataToEraseUpperBound)var1;
            var2 = var3;
            if (Intrinsics.areEqual(var4.typeParameter, this.typeParameter)) {
               var2 = var3;
               if (var4.isRaw == this.isRaw) {
                  var2 = var3;
                  if (var4.typeAttr.getFlexibility() == this.typeAttr.getFlexibility()) {
                     var2 = var3;
                     if (var4.typeAttr.getHowThisTypeIsUsed() == this.typeAttr.getHowThisTypeIsUsed()) {
                        var2 = var3;
                        if (var4.typeAttr.isForAnnotationParameter() == this.typeAttr.isForAnnotationParameter()) {
                           var2 = var3;
                           if (Intrinsics.areEqual(var4.typeAttr.getDefaultType(), this.typeAttr.getDefaultType())) {
                              var2 = true;
                           }
                        }
                     }
                  }
               }
            }

            return var2;
         }
      }

      public final JavaTypeAttributes getTypeAttr() {
         return this.typeAttr;
      }

      public final TypeParameterDescriptor getTypeParameter() {
         return this.typeParameter;
      }

      public int hashCode() {
         int var1 = this.typeParameter.hashCode();
         var1 += var1 * 31 + this.isRaw;
         var1 += var1 * 31 + this.typeAttr.getFlexibility().hashCode();
         var1 += var1 * 31 + this.typeAttr.getHowThisTypeIsUsed().hashCode();
         int var2 = var1 + var1 * 31 + this.typeAttr.isForAnnotationParameter();
         SimpleType var3 = this.typeAttr.getDefaultType();
         if (var3 != null) {
            var1 = var3.hashCode();
         } else {
            var1 = 0;
         }

         return var2 + var2 * 31 + var1;
      }

      public final boolean isRaw() {
         return this.isRaw;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("DataToEraseUpperBound(typeParameter=");
         var1.append(this.typeParameter);
         var1.append(", isRaw=");
         var1.append(this.isRaw);
         var1.append(", typeAttr=");
         var1.append(this.typeAttr);
         var1.append(')');
         return var1.toString();
      }
   }
}
