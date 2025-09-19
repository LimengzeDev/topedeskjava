package kotlin.reflect.full;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.KClassifierImpl;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionBase;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

@Metadata(
   d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001b\n\u0000\u001a.\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002\u001a6\u0010\u0012\u001a\u00020\u0001*\u00020\u00022\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u000eH\u0007\"\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"},
   d2 = {"starProjectedType", "Lkotlin/reflect/KType;", "Lkotlin/reflect/KClassifier;", "getStarProjectedType$annotations", "(Lkotlin/reflect/KClassifier;)V", "getStarProjectedType", "(Lkotlin/reflect/KClassifier;)Lkotlin/reflect/KType;", "createKotlinType", "Lkotlin/reflect/jvm/internal/impl/types/SimpleType;", "attributes", "Lkotlin/reflect/jvm/internal/impl/types/TypeAttributes;", "typeConstructor", "Lkotlin/reflect/jvm/internal/impl/types/TypeConstructor;", "arguments", "", "Lkotlin/reflect/KTypeProjection;", "nullable", "", "createType", "annotations", "", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class KClassifiers {
   private static final SimpleType createKotlinType(TypeAttributes var0, TypeConstructor var1, List<KTypeProjection> var2, boolean var3) {
      List var6 = var1.getParameters();
      Intrinsics.checkNotNullExpressionValue(var6, "typeConstructor.parameters");
      Iterable var10 = (Iterable)var2;
      Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var10, 10)));
      Iterator var8 = var10.iterator();

      for(int var4 = 0; var8.hasNext(); ++var4) {
         Object var11 = var8.next();
         if (var4 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         KTypeProjection var9 = (KTypeProjection)var11;
         KTypeImpl var12 = (KTypeImpl)var9.getType();
         KotlinType var13;
         if (var12 != null) {
            var13 = var12.getType();
         } else {
            var13 = null;
         }

         KVariance var15 = var9.getVariance();
         int var5;
         if (var15 == null) {
            var5 = -1;
         } else {
            var5 = KClassifiers.WhenMappings.$EnumSwitchMapping$0[var15.ordinal()];
         }

         TypeProjectionBase var14;
         if (var5 != -1) {
            Variance var16;
            if (var5 != 1) {
               if (var5 != 2) {
                  if (var5 != 3) {
                     throw new NoWhenBranchMatchedException();
                  }

                  var16 = Variance.OUT_VARIANCE;
                  Intrinsics.checkNotNull(var13);
                  var14 = (TypeProjectionBase)(new TypeProjectionImpl(var16, var13));
               } else {
                  var16 = Variance.IN_VARIANCE;
                  Intrinsics.checkNotNull(var13);
                  var14 = (TypeProjectionBase)(new TypeProjectionImpl(var16, var13));
               }
            } else {
               var16 = Variance.INVARIANT;
               Intrinsics.checkNotNull(var13);
               var14 = (TypeProjectionBase)(new TypeProjectionImpl(var16, var13));
            }
         } else {
            var11 = var6.get(var4);
            Intrinsics.checkNotNullExpressionValue(var11, "parameters[index]");
            var14 = (TypeProjectionBase)(new StarProjectionImpl((TypeParameterDescriptor)var11));
         }

         var7.add(var14);
      }

      return KotlinTypeFactory.simpleType$default(var0, var1, (List)var7, var3, (KotlinTypeRefiner)null, 16, (Object)null);
   }

   public static final KType createType(KClassifier var0, List<KTypeProjection> var1, boolean var2, List<? extends Annotation> var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "arguments");
      Intrinsics.checkNotNullParameter(var3, "annotations");
      KClassifierImpl var4;
      if (var0 instanceof KClassifierImpl) {
         var4 = (KClassifierImpl)var0;
      } else {
         var4 = null;
      }

      if (var4 != null) {
         ClassifierDescriptor var9 = var4.getDescriptor();
         if (var9 != null) {
            TypeConstructor var10 = var9.getTypeConstructor();
            Intrinsics.checkNotNullExpressionValue(var10, "descriptor.typeConstructor");
            List var5 = var10.getParameters();
            Intrinsics.checkNotNullExpressionValue(var5, "typeConstructor.parameters");
            if (var5.size() == var1.size()) {
               TypeAttributes var6;
               if (var3.isEmpty()) {
                  var6 = TypeAttributes.Companion.getEmpty();
               } else {
                  var6 = TypeAttributes.Companion.getEmpty();
               }

               return (KType)(new KTypeImpl((KotlinType)createKotlinType(var6, var10, var1, var2), (Function0)null, 2, (DefaultConstructorMarker)null));
            }

            StringBuilder var8 = new StringBuilder();
            var8.append("Class declares ");
            var8.append(var5.size());
            var8.append(" type parameters, but ");
            var8.append(var1.size());
            var8.append(" were provided.");
            throw new IllegalArgumentException(var8.toString());
         }
      }

      StringBuilder var7 = new StringBuilder();
      var7.append("Cannot create type for an unsupported classifier: ");
      var7.append(var0);
      var7.append(" (");
      var7.append(var0.getClass());
      var7.append(')');
      throw new KotlinReflectionInternalError(var7.toString());
   }

   // $FF: synthetic method
   public static KType createType$default(KClassifier var0, List var1, boolean var2, List var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = CollectionsKt.emptyList();
      }

      if ((var4 & 2) != 0) {
         var2 = false;
      }

      if ((var4 & 4) != 0) {
         var3 = CollectionsKt.emptyList();
      }

      return createType(var0, var1, var2, var3);
   }

   public static final KType getStarProjectedType(KClassifier var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      KClassifierImpl var1;
      if (var0 instanceof KClassifierImpl) {
         var1 = (KClassifierImpl)var0;
      } else {
         var1 = null;
      }

      if (var1 != null) {
         ClassifierDescriptor var4 = var1.getDescriptor();
         if (var4 != null) {
            List var5 = var4.getTypeConstructor().getParameters();
            Intrinsics.checkNotNullExpressionValue(var5, "descriptor.typeConstructor.parameters");
            if (var5.isEmpty()) {
               return createType$default(var0, (List)null, false, (List)null, 7, (Object)null);
            }

            Iterable var2 = (Iterable)var5;
            Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
            Iterator var6 = var2.iterator();

            while(var6.hasNext()) {
               TypeParameterDescriptor var3 = (TypeParameterDescriptor)var6.next();
               var7.add(KTypeProjection.Companion.getSTAR());
            }

            return createType$default(var0, (List)var7, false, (List)null, 6, (Object)null);
         }
      }

      return createType$default(var0, (List)null, false, (List)null, 7, (Object)null);
   }

   // $FF: synthetic method
   public static void getStarProjectedType$annotations(KClassifier var0) {
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[KVariance.values().length];
         var0[KVariance.INVARIANT.ordinal()] = 1;
         var0[KVariance.IN.ordinal()] = 2;
         var0[KVariance.OUT.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
