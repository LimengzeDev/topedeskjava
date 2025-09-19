package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.NullabilityChecker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;

public final class DefinitelyNotNullType extends DelegatingSimpleType implements CustomTypeParameter, DefinitelyNotNullTypeMarker {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final SimpleType original;
   private final boolean useCorrectedNullabilityForTypeParameters;

   private DefinitelyNotNullType(SimpleType var1, boolean var2) {
      this.original = var1;
      this.useCorrectedNullabilityForTypeParameters = var2;
   }

   // $FF: synthetic method
   public DefinitelyNotNullType(SimpleType var1, boolean var2, DefaultConstructorMarker var3) {
      this(var1, var2);
   }

   protected SimpleType getDelegate() {
      return this.original;
   }

   public final SimpleType getOriginal() {
      return this.original;
   }

   public boolean isMarkedNullable() {
      return false;
   }

   public boolean isTypeParameter() {
      boolean var1;
      if (!(this.getDelegate().getConstructor() instanceof NewTypeVariableConstructor) && !(this.getDelegate().getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public SimpleType makeNullableAsSpecified(boolean var1) {
      SimpleType var2;
      if (var1) {
         var2 = this.getDelegate().makeNullableAsSpecified(var1);
      } else {
         var2 = (SimpleType)this;
      }

      return var2;
   }

   public SimpleType replaceAttributes(TypeAttributes var1) {
      Intrinsics.checkNotNullParameter(var1, "newAttributes");
      return (SimpleType)(new DefinitelyNotNullType(this.getDelegate().replaceAttributes(var1), this.useCorrectedNullabilityForTypeParameters));
   }

   public DefinitelyNotNullType replaceDelegate(SimpleType var1) {
      Intrinsics.checkNotNullParameter(var1, "delegate");
      return new DefinitelyNotNullType(var1, this.useCorrectedNullabilityForTypeParameters);
   }

   public KotlinType substitutionResult(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "replacement");
      return (KotlinType)SpecialTypesKt.makeDefinitelyNotNullOrNotNull(var1.unwrap(), this.useCorrectedNullabilityForTypeParameters);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getDelegate());
      var1.append(" & Any");
      return var1.toString();
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final boolean canHaveUndefinedNullability(UnwrappedType var1) {
         boolean var2;
         if (!(var1.getConstructor() instanceof NewTypeVariableConstructor) && !(var1.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor) && !(var1 instanceof NewCapturedType) && !(var1 instanceof StubTypeForBuilderInference)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      // $FF: synthetic method
      public static DefinitelyNotNullType makeDefinitelyNotNull$default(Companion var0, UnwrappedType var1, boolean var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         return var0.makeDefinitelyNotNull(var1, var2);
      }

      private final boolean makesSenseToBeDefinitelyNotNull(UnwrappedType var1, boolean var2) {
         boolean var5 = this.canHaveUndefinedNullability(var1);
         boolean var4 = false;
         if (!var5) {
            return false;
         } else if (var1 instanceof StubTypeForBuilderInference) {
            return TypeUtils.isNullableType((KotlinType)var1);
         } else {
            ClassifierDescriptor var6 = var1.getConstructor().getDeclarationDescriptor();
            TypeParameterDescriptorImpl var7;
            if (var6 instanceof TypeParameterDescriptorImpl) {
               var7 = (TypeParameterDescriptorImpl)var6;
            } else {
               var7 = null;
            }

            boolean var3 = var4;
            if (var7 != null) {
               var3 = var4;
               if (!var7.isInitialized()) {
                  var3 = true;
               }
            }

            if (var3) {
               return true;
            } else {
               return var2 && var1.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor ? TypeUtils.isNullableType((KotlinType)var1) : NullabilityChecker.INSTANCE.isSubtypeOfAny(var1) ^ true;
            }
         }
      }

      public final DefinitelyNotNullType makeDefinitelyNotNull(UnwrappedType var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "type");
         boolean var3 = var1 instanceof DefinitelyNotNullType;
         DefinitelyNotNullType var4 = null;
         if (var3) {
            var4 = (DefinitelyNotNullType)var1;
         } else if (this.makesSenseToBeDefinitelyNotNull(var1, var2)) {
            if (var1 instanceof FlexibleType) {
               FlexibleType var5 = (FlexibleType)var1;
               Intrinsics.areEqual(var5.getLowerBound().getConstructor(), var5.getUpperBound().getConstructor());
            }

            var4 = new DefinitelyNotNullType(FlexibleTypesKt.lowerIfFlexible((KotlinType)var1).makeNullableAsSpecified(false), var2, (DefaultConstructorMarker)null);
         }

         return var4;
      }
   }
}
