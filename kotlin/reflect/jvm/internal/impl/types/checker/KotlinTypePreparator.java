package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerValueTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public abstract class KotlinTypePreparator extends AbstractTypePreparator {
   private final SimpleType transformToNewType(SimpleType var1) {
      TypeConstructor var5 = var1.getConstructor();
      boolean var4 = var5 instanceof CapturedTypeConstructorImpl;
      boolean var3 = true;
      boolean var2 = false;
      Iterable var6 = null;
      KotlinType var8 = null;
      Iterable var7 = null;
      if (var4) {
         CapturedTypeConstructorImpl var23 = (CapturedTypeConstructorImpl)var5;
         TypeProjection var17 = var23.getProjection();
         if (var17.getProjectionKind() == Variance.IN_VARIANCE) {
            var2 = var3;
         } else {
            var2 = false;
         }

         if (!var2) {
            var17 = null;
         }

         UnwrappedType var15 = var7;
         if (var17 != null) {
            KotlinType var19 = var17.getType();
            var15 = var7;
            if (var19 != null) {
               var15 = var19.unwrap();
            }
         }

         if (var23.getNewTypeConstructor() == null) {
            TypeProjection var24 = var23.getProjection();
            Iterable var9 = (Iterable)var23.getSupertypes();
            Collection var22 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10)));
            Iterator var27 = var9.iterator();

            while(var27.hasNext()) {
               var22.add(((KotlinType)var27.next()).unwrap());
            }

            var23.setNewTypeConstructor(new NewCapturedTypeConstructor(var24, (List)var22, (NewCapturedTypeConstructor)null, 4, (DefaultConstructorMarker)null));
         }

         CaptureStatus var25 = CaptureStatus.FOR_SUBTYPING;
         NewCapturedTypeConstructor var26 = var23.getNewTypeConstructor();
         Intrinsics.checkNotNull(var26);
         return (SimpleType)(new NewCapturedType(var25, var26, var15, var1.getAttributes(), var1.isMarkedNullable(), false, 32, (DefaultConstructorMarker)null));
      } else {
         IntersectionTypeConstructor var13;
         if (var5 instanceof IntegerValueTypeConstructor) {
            var6 = (Iterable)((IntegerValueTypeConstructor)var5).getSupertypes();
            Collection var14 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));
            Iterator var16 = var6.iterator();

            while(var16.hasNext()) {
               KotlinType var21 = TypeUtils.makeNullableAsSpecified((KotlinType)var16.next(), var1.isMarkedNullable());
               Intrinsics.checkNotNullExpressionValue(var21, "makeNullableAsSpecified(it, type.isMarkedNullable)");
               var14.add(var21);
            }

            var13 = new IntersectionTypeConstructor((Collection)((List)var14));
            return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(var1.getAttributes(), (TypeConstructor)var13, CollectionsKt.emptyList(), false, var1.getMemberScope());
         } else if (var5 instanceof IntersectionTypeConstructor && var1.isMarkedNullable()) {
            var13 = (IntersectionTypeConstructor)var5;
            var7 = (Iterable)var13.getSupertypes();
            Collection var10 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));

            for(Iterator var18 = var7.iterator(); var18.hasNext(); var2 = true) {
               var10.add(TypeUtilsKt.makeNullable((KotlinType)var18.next()));
            }

            List var20 = (List)var10;
            IntersectionTypeConstructor var11;
            if (!var2) {
               var11 = var8;
            } else {
               var8 = var13.getAlternativeType();
               KotlinType var12 = var6;
               if (var8 != null) {
                  var12 = TypeUtilsKt.makeNullable(var8);
               }

               var11 = (new IntersectionTypeConstructor((Collection)var20)).setAlternative(var12);
            }

            if (var11 == null) {
               var11 = var13;
            }

            return var11.createType();
         } else {
            return var1;
         }
      }
   }

   public UnwrappedType prepareType(KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      if (!(var1 instanceof KotlinType)) {
         throw new IllegalArgumentException("Failed requirement.".toString());
      } else {
         UnwrappedType var2 = ((KotlinType)var1).unwrap();
         UnwrappedType var5;
         if (var2 instanceof SimpleType) {
            var5 = (UnwrappedType)this.transformToNewType((SimpleType)var2);
         } else {
            if (!(var2 instanceof FlexibleType)) {
               throw new NoWhenBranchMatchedException();
            }

            FlexibleType var3 = (FlexibleType)var2;
            SimpleType var6 = this.transformToNewType(var3.getLowerBound());
            SimpleType var4 = this.transformToNewType(var3.getUpperBound());
            if (var6 == var3.getLowerBound() && var4 == var3.getUpperBound()) {
               var5 = var2;
            } else {
               var5 = KotlinTypeFactory.flexibleType(var6, var4);
            }
         }

         return TypeWithEnhancementKt.inheritEnhancement(var5, (KotlinType)var2, (Function1)(new Function1<KotlinTypeMarker, UnwrappedType>(this) {
            public final String getName() {
               return "prepareType";
            }

            public final KDeclarationContainer getOwner() {
               return (KDeclarationContainer)Reflection.getOrCreateKotlinClass(KotlinTypePreparator.class);
            }

            public final String getSignature() {
               return "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;";
            }

            public final UnwrappedType invoke(KotlinTypeMarker var1) {
               Intrinsics.checkNotNullParameter(var1, "p0");
               return ((KotlinTypePreparator)this.receiver).prepareType(var1);
            }
         }));
      }
   }

   public static final class Default extends KotlinTypePreparator {
      public static final Default INSTANCE = new Default();

      private Default() {
      }
   }
}
