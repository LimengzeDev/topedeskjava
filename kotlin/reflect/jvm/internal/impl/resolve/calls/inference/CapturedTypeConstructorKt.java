package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.DelegatedTypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.IndexedParametersSubstitution;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.LazyWrappedType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class CapturedTypeConstructorKt {
   private static final TypeProjection createCapturedIfNeeded(TypeProjection var0, TypeParameterDescriptor var1) {
      if (var1 != null && var0.getProjectionKind() != Variance.INVARIANT) {
         if (var1.getVariance() == var0.getProjectionKind()) {
            if (var0.isStarProjection()) {
               StorageManager var2 = LockBasedStorageManager.NO_LOCKS;
               Intrinsics.checkNotNullExpressionValue(var2, "NO_LOCKS");
               var0 = (TypeProjection)(new TypeProjectionImpl((KotlinType)(new LazyWrappedType(var2, (Function0)(new Function0<KotlinType>(var0) {
                  final TypeProjection $this_createCapturedIfNeeded;

                  {
                     this.$this_createCapturedIfNeeded = var1;
                  }

                  public final KotlinType invoke() {
                     KotlinType var1 = this.$this_createCapturedIfNeeded.getType();
                     Intrinsics.checkNotNullExpressionValue(var1, "this@createCapturedIfNeeded.type");
                     return var1;
                  }
               })))));
            } else {
               var0 = (TypeProjection)(new TypeProjectionImpl(var0.getType()));
            }

            return var0;
         } else {
            return (TypeProjection)(new TypeProjectionImpl(createCapturedType(var0)));
         }
      } else {
         return var0;
      }
   }

   public static final KotlinType createCapturedType(TypeProjection var0) {
      Intrinsics.checkNotNullParameter(var0, "typeProjection");
      return (KotlinType)(new CapturedType(var0, (CapturedTypeConstructor)null, false, (TypeAttributes)null, 14, (DefaultConstructorMarker)null));
   }

   public static final boolean isCaptured(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getConstructor() instanceof CapturedTypeConstructor;
   }

   public static final TypeSubstitution wrapWithCapturingSubstitution(TypeSubstitution var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0 instanceof IndexedParametersSubstitution) {
         IndexedParametersSubstitution var2 = (IndexedParametersSubstitution)var0;
         TypeParameterDescriptor[] var5 = var2.getParameters();
         Iterable var3 = (Iterable)ArraysKt.zip(var2.getArguments(), var2.getParameters());
         Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
         Iterator var8 = var3.iterator();

         while(var8.hasNext()) {
            Pair var4 = (Pair)var8.next();
            var6.add(createCapturedIfNeeded((TypeProjection)var4.getFirst(), (TypeParameterDescriptor)var4.getSecond()));
         }

         Object[] var7 = ((Collection)((List)var6)).toArray(new TypeProjection[0]);
         Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         var0 = (TypeSubstitution)(new IndexedParametersSubstitution(var5, (TypeProjection[])var7, var1));
      } else {
         var0 = (TypeSubstitution)(new DelegatedTypeSubstitution(var0, var1) {
            final boolean $needApproximation;

            {
               this.$needApproximation = var2;
            }

            public boolean approximateContravariantCapturedTypes() {
               return this.$needApproximation;
            }

            public TypeProjection get(KotlinType var1) {
               Intrinsics.checkNotNullParameter(var1, "key");
               TypeProjection var4 = super.get(var1);
               TypeProjection var2 = null;
               Object var3 = null;
               if (var4 != null) {
                  ClassifierDescriptor var6 = var1.getConstructor().getDeclarationDescriptor();
                  TypeParameterDescriptor var5 = (TypeParameterDescriptor)var3;
                  if (var6 instanceof TypeParameterDescriptor) {
                     var5 = (TypeParameterDescriptor)var6;
                  }

                  var2 = CapturedTypeConstructorKt.createCapturedIfNeeded(var4, var5);
               }

               return var2;
            }
         });
      }

      return var0;
   }

   // $FF: synthetic method
   public static TypeSubstitution wrapWithCapturingSubstitution$default(TypeSubstitution var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      return wrapWithCapturingSubstitution(var0, var1);
   }
}
