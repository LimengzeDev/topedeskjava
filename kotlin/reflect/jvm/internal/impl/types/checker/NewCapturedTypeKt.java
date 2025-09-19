package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class NewCapturedTypeKt {
   private static final List<TypeProjection> captureArguments(UnwrappedType var0, CaptureStatus var1) {
      if (var0.getArguments().size() != var0.getConstructor().getParameters().size()) {
         return null;
      } else {
         List var8 = var0.getArguments();
         Iterable var6 = (Iterable)var8;
         boolean var5 = var6 instanceof Collection;
         byte var3 = 0;
         boolean var4 = true;
         boolean var2;
         if (var5 && ((Collection)var6).isEmpty()) {
            var2 = var4;
         } else {
            Iterator var7 = var6.iterator();

            while(true) {
               var2 = var4;
               if (!var7.hasNext()) {
                  break;
               }

               if (((TypeProjection)var7.next()).getProjectionKind() == Variance.INVARIANT) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (!var2) {
                  var2 = false;
                  break;
               }
            }
         }

         if (var2) {
            return null;
         } else {
            List var18 = var0.getConstructor().getParameters();
            Intrinsics.checkNotNullExpressionValue(var18, "type.constructor.parameters");
            var6 = (Iterable)CollectionsKt.zip(var6, (Iterable)var18);
            Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));

            TypeProjection var19;
            TypeProjection var20;
            for(Iterator var10 = var6.iterator(); var10.hasNext(); var9.add(var20)) {
               Pair var16 = (Pair)var10.next();
               var19 = (TypeProjection)var16.component1();
               TypeParameterDescriptor var11 = (TypeParameterDescriptor)var16.component2();
               if (var19.getProjectionKind() == Variance.INVARIANT) {
                  var20 = var19;
               } else {
                  UnwrappedType var17;
                  if (!var19.isStarProjection() && var19.getProjectionKind() == Variance.IN_VARIANCE) {
                     var17 = var19.getType().unwrap();
                  } else {
                     var17 = (UnwrappedType)null;
                     var17 = null;
                  }

                  Intrinsics.checkNotNullExpressionValue(var11, "parameter");
                  var20 = TypeUtilsKt.asTypeProjection((KotlinType)(new NewCapturedType(var1, var17, var19, var11)));
               }
            }

            List var13 = (List)var9;
            TypeSubstitutor var22 = TypeConstructorSubstitution.Companion.create(var0.getConstructor(), var13).buildSubstitutor();
            int var14 = var8.size();

            for(int var15 = var3; var15 < var14; ++var15) {
               var19 = (TypeProjection)var8.get(var15);
               TypeProjection var23 = (TypeProjection)var13.get(var15);
               if (var19.getProjectionKind() != Variance.INVARIANT) {
                  List var24 = ((TypeParameterDescriptor)var0.getConstructor().getParameters().get(var15)).getUpperBounds();
                  Intrinsics.checkNotNullExpressionValue(var24, "type.constructor.parameters[index].upperBounds");
                  Iterable var26 = (Iterable)var24;
                  Collection var25 = (Collection)((List)(new ArrayList()));
                  Iterator var27 = var26.iterator();

                  while(var27.hasNext()) {
                     KotlinType var12 = (KotlinType)var27.next();
                     var25.add(KotlinTypePreparator.Default.INSTANCE.prepareType((KotlinTypeMarker)var22.safeSubstitute(var12, Variance.INVARIANT).unwrap()));
                  }

                  var24 = (List)var25;
                  if (!var19.isStarProjection() && var19.getProjectionKind() == Variance.OUT_VARIANCE) {
                     ((Collection)var24).add(KotlinTypePreparator.Default.INSTANCE.prepareType((KotlinTypeMarker)var19.getType().unwrap()));
                  }

                  KotlinType var21 = var23.getType();
                  Intrinsics.checkNotNull(var21, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                  ((NewCapturedType)var21).getConstructor().initializeSupertypes(var24);
               }
            }

            return var13;
         }
      }
   }

   public static final SimpleType captureFromArguments(SimpleType var0, CaptureStatus var1) {
      Intrinsics.checkNotNullParameter(var0, "type");
      Intrinsics.checkNotNullParameter(var1, "status");
      UnwrappedType var2 = (UnwrappedType)var0;
      List var3 = captureArguments(var2, var1);
      if (var3 != null) {
         var0 = replaceArguments(var2, var3);
      } else {
         var0 = null;
      }

      return var0;
   }

   private static final SimpleType replaceArguments(UnwrappedType var0, List<? extends TypeProjection> var1) {
      return KotlinTypeFactory.simpleType$default(var0.getAttributes(), var0.getConstructor(), var1, var0.isMarkedNullable(), (KotlinTypeRefiner)null, 16, (Object)null);
   }
}
