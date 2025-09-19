package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class FlexibleTypeImpl extends FlexibleType implements CustomTypeParameter {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static boolean RUN_SLOW_ASSERTIONS;
   private boolean assertionsDone;

   public FlexibleTypeImpl(SimpleType var1, SimpleType var2) {
      Intrinsics.checkNotNullParameter(var1, "lowerBound");
      Intrinsics.checkNotNullParameter(var2, "upperBound");
      super(var1, var2);
   }

   private final void runAssertions() {
      if (RUN_SLOW_ASSERTIONS && !this.assertionsDone) {
         this.assertionsDone = true;
         FlexibleTypesKt.isFlexible((KotlinType)this.getLowerBound());
         FlexibleTypesKt.isFlexible((KotlinType)this.getUpperBound());
         Intrinsics.areEqual(this.getLowerBound(), this.getUpperBound());
         KotlinTypeChecker.DEFAULT.isSubtypeOf((KotlinType)this.getLowerBound(), (KotlinType)this.getUpperBound());
      }

   }

   public SimpleType getDelegate() {
      this.runAssertions();
      return this.getLowerBound();
   }

   public boolean isTypeParameter() {
      boolean var1;
      if (this.getLowerBound().getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor && Intrinsics.areEqual(this.getLowerBound().getConstructor(), this.getUpperBound().getConstructor())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public UnwrappedType makeNullableAsSpecified(boolean var1) {
      return KotlinTypeFactory.flexibleType(this.getLowerBound().makeNullableAsSpecified(var1), this.getUpperBound().makeNullableAsSpecified(var1));
   }

   public FlexibleType refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      KotlinType var2 = var1.refineType((KotlinTypeMarker)this.getLowerBound());
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
      SimpleType var4 = (SimpleType)var2;
      KotlinType var3 = var1.refineType((KotlinTypeMarker)this.getUpperBound());
      Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
      return (FlexibleType)(new FlexibleTypeImpl(var4, (SimpleType)var3));
   }

   public String render(DescriptorRenderer var1, DescriptorRendererOptions var2) {
      Intrinsics.checkNotNullParameter(var1, "renderer");
      Intrinsics.checkNotNullParameter(var2, "options");
      if (var2.getDebugMode()) {
         StringBuilder var3 = new StringBuilder();
         var3.append('(');
         var3.append(var1.renderType((KotlinType)this.getLowerBound()));
         var3.append("..");
         var3.append(var1.renderType((KotlinType)this.getUpperBound()));
         var3.append(')');
         return var3.toString();
      } else {
         return var1.renderFlexibleType(var1.renderType((KotlinType)this.getLowerBound()), var1.renderType((KotlinType)this.getUpperBound()), TypeUtilsKt.getBuiltIns((KotlinType)this));
      }
   }

   public UnwrappedType replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      return KotlinTypeFactory.flexibleType(this.getLowerBound().replaceAttributes(var1), this.getUpperBound().replaceAttributes(var1));
   }

   public KotlinType substitutionResult(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "replacement");
      UnwrappedType var2 = var1.unwrap();
      UnwrappedType var3;
      if (var2 instanceof FlexibleType) {
         var3 = var2;
      } else {
         if (!(var2 instanceof SimpleType)) {
            throw new NoWhenBranchMatchedException();
         }

         SimpleType var4 = (SimpleType)var2;
         var3 = KotlinTypeFactory.flexibleType(var4, var4.makeNullableAsSpecified(true));
      }

      return (KotlinType)TypeWithEnhancementKt.inheritEnhancement(var3, (KotlinType)var2);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append('(');
      var1.append(this.getLowerBound());
      var1.append("..");
      var1.append(this.getUpperBound());
      var1.append(')');
      return var1.toString();
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
