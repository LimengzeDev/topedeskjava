package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public final class RawSubstitution extends TypeSubstitution {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final JavaTypeAttributes lowerTypeAttr;
   private static final JavaTypeAttributes upperTypeAttr;
   private final TypeParameterUpperBoundEraser typeParameterUpperBoundEraser;

   static {
      lowerTypeAttr = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, (TypeParameterDescriptor)null, 3, (Object)null).withFlexibility(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
      upperTypeAttr = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, (TypeParameterDescriptor)null, 3, (Object)null).withFlexibility(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);
   }

   public RawSubstitution() {
      this((TypeParameterUpperBoundEraser)null, 1, (DefaultConstructorMarker)null);
   }

   public RawSubstitution(TypeParameterUpperBoundEraser var1) {
      TypeParameterUpperBoundEraser var2 = var1;
      if (var1 == null) {
         var2 = new TypeParameterUpperBoundEraser(this);
      }

      this.typeParameterUpperBoundEraser = var2;
   }

   // $FF: synthetic method
   public RawSubstitution(TypeParameterUpperBoundEraser var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   // $FF: synthetic method
   public static TypeProjection computeProjection$default(RawSubstitution var0, TypeParameterDescriptor var1, JavaTypeAttributes var2, KotlinType var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = var0.typeParameterUpperBoundEraser.getErasedUpperBound$descriptors_jvm(var1, true, var2);
         Intrinsics.checkNotNullExpressionValue(var3, "typeParameterUpperBoundE…eter, isRaw = true, attr)");
      }

      return var0.computeProjection(var1, var2, var3);
   }

   private final Pair<SimpleType, Boolean> eraseInflexibleBasedOnClassDescriptor(SimpleType var1, ClassDescriptor var2, JavaTypeAttributes var3) {
      boolean var4 = var1.getConstructor().getParameters().isEmpty();
      Boolean var5 = false;
      if (var4) {
         return TuplesKt.to(var1, var5);
      } else {
         KotlinType var6 = (KotlinType)var1;
         if (KotlinBuiltIns.isArray(var6)) {
            TypeProjection var15 = (TypeProjection)var1.getArguments().get(0);
            Variance var11 = var15.getProjectionKind();
            var6 = var15.getType();
            Intrinsics.checkNotNullExpressionValue(var6, "componentTypeProjection.type");
            List var12 = CollectionsKt.listOf(new TypeProjectionImpl(var11, this.eraseType(var6, var3)));
            return TuplesKt.to(KotlinTypeFactory.simpleType$default(var1.getAttributes(), var1.getConstructor(), var12, var1.isMarkedNullable(), (KotlinTypeRefiner)null, 16, (Object)null), var5);
         } else if (KotlinTypeKt.isError(var6)) {
            return TuplesKt.to(ErrorUtils.createErrorType(ErrorTypeKind.ERROR_RAW_TYPE, var1.getConstructor().toString()), var5);
         } else {
            MemberScope var14 = var2.getMemberScope((TypeSubstitution)this);
            Intrinsics.checkNotNullExpressionValue(var14, "declaration.getMemberScope(this)");
            TypeAttributes var13 = var1.getAttributes();
            TypeConstructor var7 = var2.getTypeConstructor();
            Intrinsics.checkNotNullExpressionValue(var7, "declaration.typeConstructor");
            List var8 = var2.getTypeConstructor().getParameters();
            Intrinsics.checkNotNullExpressionValue(var8, "declaration.typeConstructor.parameters");
            Iterable var9 = (Iterable)var8;
            Collection var16 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10)));
            Iterator var17 = var9.iterator();

            while(var17.hasNext()) {
               TypeParameterDescriptor var10 = (TypeParameterDescriptor)var17.next();
               Intrinsics.checkNotNullExpressionValue(var10, "parameter");
               var16.add(computeProjection$default(this, var10, var3, (KotlinType)null, 4, (Object)null));
            }

            return TuplesKt.to(KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(var13, var7, (List)var16, var1.isMarkedNullable(), var14, (Function1)(new Function1<KotlinTypeRefiner, SimpleType>(var2, this, var1, var3) {
               final JavaTypeAttributes $attr;
               final ClassDescriptor $declaration;
               final SimpleType $type;
               final RawSubstitution this$0;

               {
                  this.$declaration = var1;
                  this.this$0 = var2;
                  this.$type = var3;
                  this.$attr = var4;
               }

               public final SimpleType invoke(KotlinTypeRefiner var1) {
                  Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
                  ClassDescriptor var2 = this.$declaration;
                  if (!(var2 instanceof ClassDescriptor)) {
                     var2 = null;
                  }

                  if (var2 != null) {
                     ClassId var4 = DescriptorUtilsKt.getClassId((ClassifierDescriptor)var2);
                     if (var4 != null) {
                        ClassDescriptor var3 = var1.findClassAcrossModuleDependencies(var4);
                        if (var3 == null) {
                           return null;
                        }

                        if (Intrinsics.areEqual(var3, this.$declaration)) {
                           return null;
                        }

                        return (SimpleType)this.this$0.eraseInflexibleBasedOnClassDescriptor(this.$type, var3, this.$attr).getFirst();
                     }
                  }

                  return null;
               }
            })), true);
         }
      }
   }

   private final KotlinType eraseType(KotlinType var1, JavaTypeAttributes var2) {
      ClassifierDescriptor var5 = var1.getConstructor().getDeclarationDescriptor();
      if (var5 instanceof TypeParameterDescriptor) {
         var1 = this.typeParameterUpperBoundEraser.getErasedUpperBound$descriptors_jvm((TypeParameterDescriptor)var5, true, var2);
         Intrinsics.checkNotNullExpressionValue(var1, "typeParameterUpperBoundE…tion, isRaw = true, attr)");
         var1 = this.eraseType(var1, var2);
      } else {
         StringBuilder var11;
         if (!(var5 instanceof ClassDescriptor)) {
            var11 = new StringBuilder();
            var11.append("Unexpected declaration kind: ");
            var11.append(var5);
            throw new IllegalStateException(var11.toString().toString());
         }

         ClassifierDescriptor var8 = FlexibleTypesKt.upperIfFlexible(var1).getConstructor().getDeclarationDescriptor();
         if (!(var8 instanceof ClassDescriptor)) {
            var11 = new StringBuilder();
            var11.append("For some reason declaration for upper bound is not a class but \"");
            var11.append(var8);
            var11.append("\" while for lower it's \"");
            var11.append(var5);
            var11.append('"');
            throw new IllegalStateException(var11.toString().toString());
         }

         Pair var6 = this.eraseInflexibleBasedOnClassDescriptor(FlexibleTypesKt.lowerIfFlexible(var1), (ClassDescriptor)var5, lowerTypeAttr);
         SimpleType var12 = (SimpleType)var6.component1();
         boolean var4 = (Boolean)var6.component2();
         Pair var10 = this.eraseInflexibleBasedOnClassDescriptor(FlexibleTypesKt.upperIfFlexible(var1), (ClassDescriptor)var8, upperTypeAttr);
         SimpleType var7 = (SimpleType)var10.component1();
         boolean var3 = (Boolean)var10.component2();
         UnwrappedType var9;
         if (!var4 && !var3) {
            var9 = KotlinTypeFactory.flexibleType(var12, var7);
         } else {
            var9 = (UnwrappedType)(new RawTypeImpl(var12, var7));
         }

         var1 = (KotlinType)var9;
      }

      return var1;
   }

   // $FF: synthetic method
   static KotlinType eraseType$default(RawSubstitution var0, KotlinType var1, JavaTypeAttributes var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = new JavaTypeAttributes(TypeUsage.COMMON, (JavaTypeFlexibility)null, false, (Set)null, (SimpleType)null, 30, (DefaultConstructorMarker)null);
      }

      return var0.eraseType(var1, var2);
   }

   public final TypeProjection computeProjection(TypeParameterDescriptor var1, JavaTypeAttributes var2, KotlinType var3) {
      Intrinsics.checkNotNullParameter(var1, "parameter");
      Intrinsics.checkNotNullParameter(var2, "attr");
      Intrinsics.checkNotNullParameter(var3, "erasedUpperBound");
      JavaTypeFlexibility var5 = var2.getFlexibility();
      int var4 = RawSubstitution.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()];
      TypeProjection var6;
      if (var4 != 1) {
         if (var4 != 2 && var4 != 3) {
            throw new NoWhenBranchMatchedException();
         }

         if (!var1.getVariance().getAllowsOutPosition()) {
            var6 = (TypeProjection)(new TypeProjectionImpl(Variance.INVARIANT, (KotlinType)DescriptorUtilsKt.getBuiltIns((DeclarationDescriptor)var1).getNothingType()));
         } else {
            List var7 = var3.getConstructor().getParameters();
            Intrinsics.checkNotNullExpressionValue(var7, "erasedUpperBound.constructor.parameters");
            if (((Collection)var7).isEmpty() ^ true) {
               var6 = (TypeProjection)(new TypeProjectionImpl(Variance.OUT_VARIANCE, var3));
            } else {
               var6 = JavaTypeResolverKt.makeStarProjection(var1, var2);
            }
         }
      } else {
         var6 = (TypeProjection)(new TypeProjectionImpl(Variance.INVARIANT, var3));
      }

      return var6;
   }

   public TypeProjectionImpl get(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      return new TypeProjectionImpl(eraseType$default(this, var1, (JavaTypeAttributes)null, 2, (Object)null));
   }

   public boolean isEmpty() {
      return false;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[JavaTypeFlexibility.values().length];
         var0[JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
         var0[JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
         var0[JavaTypeFlexibility.INFLEXIBLE.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
