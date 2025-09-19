package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptorKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorScopeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public final class KotlinTypeFactory {
   private static final Function1<KotlinTypeRefiner, SimpleType> EMPTY_REFINED_TYPE_FACTORY;
   public static final KotlinTypeFactory INSTANCE = new KotlinTypeFactory();

   static {
      EMPTY_REFINED_TYPE_FACTORY = (Function1)null.INSTANCE;
   }

   private KotlinTypeFactory() {
   }

   @JvmStatic
   public static final SimpleType computeExpandedType(TypeAliasDescriptor var0, List<? extends TypeProjection> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "arguments");
      return (new TypeAliasExpander((TypeAliasExpansionReportStrategy)TypeAliasExpansionReportStrategy.DO_NOTHING.INSTANCE, false)).expand(TypeAliasExpansion.Companion.create((TypeAliasExpansion)null, var0, var1), TypeAttributes.Companion.getEmpty());
   }

   private final MemberScope computeMemberScope(TypeConstructor var1, List<? extends TypeProjection> var2, KotlinTypeRefiner var3) {
      ClassifierDescriptor var5 = var1.getDeclarationDescriptor();
      MemberScope var6;
      if (var5 instanceof TypeParameterDescriptor) {
         var6 = ((TypeParameterDescriptor)var5).getDefaultType().getMemberScope();
      } else if (var5 instanceof ClassDescriptor) {
         KotlinTypeRefiner var4 = var3;
         if (var3 == null) {
            var4 = DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtilsKt.getModule((DeclarationDescriptor)var5));
         }

         if (var2.isEmpty()) {
            var6 = ModuleAwareClassDescriptorKt.getRefinedUnsubstitutedMemberScopeIfPossible((ClassDescriptor)var5, var4);
         } else {
            var6 = ModuleAwareClassDescriptorKt.getRefinedMemberScopeIfPossible((ClassDescriptor)var5, TypeConstructorSubstitution.Companion.create(var1, var2), var4);
         }
      } else {
         if (!(var5 instanceof TypeAliasDescriptor)) {
            if (var1 instanceof IntersectionTypeConstructor) {
               return ((IntersectionTypeConstructor)var1).createScopeForKotlinType();
            }

            StringBuilder var9 = new StringBuilder();
            var9.append("Unsupported classifier: ");
            var9.append(var5);
            var9.append(" for constructor: ");
            var9.append(var1);
            throw new IllegalStateException(var9.toString());
         }

         ErrorScopeKind var7 = ErrorScopeKind.SCOPE_FOR_ABBREVIATION_TYPE;
         String var8 = ((TypeAliasDescriptor)var5).getName().toString();
         Intrinsics.checkNotNullExpressionValue(var8, "descriptor.name.toString()");
         var6 = (MemberScope)ErrorUtils.createErrorScope(var7, true, var8);
      }

      return var6;
   }

   @JvmStatic
   public static final UnwrappedType flexibleType(SimpleType var0, SimpleType var1) {
      Intrinsics.checkNotNullParameter(var0, "lowerBound");
      Intrinsics.checkNotNullParameter(var1, "upperBound");
      return Intrinsics.areEqual(var0, var1) ? (UnwrappedType)var0 : (UnwrappedType)(new FlexibleTypeImpl(var0, var1));
   }

   @JvmStatic
   public static final SimpleType integerLiteralType(TypeAttributes var0, IntegerLiteralTypeConstructor var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "attributes");
      Intrinsics.checkNotNullParameter(var1, "constructor");
      return simpleTypeWithNonTrivialMemberScope(var0, (TypeConstructor)var1, CollectionsKt.emptyList(), var2, (MemberScope)ErrorUtils.createErrorScope(ErrorScopeKind.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
   }

   private final ExpandedTypeOrRefinedConstructor refineConstructor(TypeConstructor var1, KotlinTypeRefiner var2, List<? extends TypeProjection> var3) {
      ClassifierDescriptor var4 = var1.getDeclarationDescriptor();
      if (var4 != null) {
         var4 = var2.refineDescriptor((DeclarationDescriptor)var4);
         if (var4 != null) {
            if (var4 instanceof TypeAliasDescriptor) {
               return new ExpandedTypeOrRefinedConstructor(computeExpandedType((TypeAliasDescriptor)var4, var3), (TypeConstructor)null);
            }

            var1 = var4.getTypeConstructor().refine(var2);
            Intrinsics.checkNotNullExpressionValue(var1, "descriptor.typeConstruct…refine(kotlinTypeRefiner)");
            return new ExpandedTypeOrRefinedConstructor((SimpleType)null, var1);
         }
      }

      return null;
   }

   @JvmStatic
   public static final SimpleType simpleNotNullType(TypeAttributes var0, ClassDescriptor var1, List<? extends TypeProjection> var2) {
      Intrinsics.checkNotNullParameter(var0, "attributes");
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      TypeConstructor var3 = var1.getTypeConstructor();
      Intrinsics.checkNotNullExpressionValue(var3, "descriptor.typeConstructor");
      return simpleType$default(var0, var3, var2, false, (KotlinTypeRefiner)null, 16, (Object)null);
   }

   @JvmStatic
   public static final SimpleType simpleType(SimpleType var0, TypeAttributes var1, TypeConstructor var2, List<? extends TypeProjection> var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var0, "baseType");
      Intrinsics.checkNotNullParameter(var1, "annotations");
      Intrinsics.checkNotNullParameter(var2, "constructor");
      Intrinsics.checkNotNullParameter(var3, "arguments");
      return simpleType$default(var1, var2, var3, var4, (KotlinTypeRefiner)null, 16, (Object)null);
   }

   @JvmStatic
   public static final SimpleType simpleType(TypeAttributes var0, TypeConstructor var1, List<? extends TypeProjection> var2, boolean var3, KotlinTypeRefiner var4) {
      Intrinsics.checkNotNullParameter(var0, "attributes");
      Intrinsics.checkNotNullParameter(var1, "constructor");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      if (var0.isEmpty() && var2.isEmpty() && !var3 && var1.getDeclarationDescriptor() != null) {
         ClassifierDescriptor var5 = var1.getDeclarationDescriptor();
         Intrinsics.checkNotNull(var5);
         SimpleType var6 = var5.getDefaultType();
         Intrinsics.checkNotNullExpressionValue(var6, "constructor.declarationDescriptor!!.defaultType");
         return var6;
      } else {
         return simpleTypeWithNonTrivialMemberScope(var0, var1, var2, var3, INSTANCE.computeMemberScope(var1, var2, var4), (Function1)(new Function1<KotlinTypeRefiner, SimpleType>(var1, var2, var0, var3) {
            final List<TypeProjection> $arguments;
            final TypeAttributes $attributes;
            final TypeConstructor $constructor;
            final boolean $nullable;

            {
               this.$constructor = var1;
               this.$arguments = var2;
               this.$attributes = var3;
               this.$nullable = var4;
            }

            public final SimpleType invoke(KotlinTypeRefiner var1) {
               Intrinsics.checkNotNullParameter(var1, "refiner");
               ExpandedTypeOrRefinedConstructor var2 = KotlinTypeFactory.INSTANCE.refineConstructor(this.$constructor, var1, this.$arguments);
               if (var2 == null) {
                  return null;
               } else {
                  SimpleType var3 = var2.getExpandedType();
                  if (var3 != null) {
                     return var3;
                  } else {
                     TypeAttributes var5 = this.$attributes;
                     TypeConstructor var4 = var2.getRefinedConstructor();
                     Intrinsics.checkNotNull(var4);
                     return KotlinTypeFactory.simpleType(var5, var4, this.$arguments, this.$nullable, var1);
                  }
               }
            }
         }));
      }
   }

   // $FF: synthetic method
   public static SimpleType simpleType$default(SimpleType var0, TypeAttributes var1, TypeConstructor var2, List var3, boolean var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var1 = var0.getAttributes();
      }

      if ((var5 & 4) != 0) {
         var2 = var0.getConstructor();
      }

      if ((var5 & 8) != 0) {
         var3 = var0.getArguments();
      }

      if ((var5 & 16) != 0) {
         var4 = var0.isMarkedNullable();
      }

      return simpleType(var0, var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static SimpleType simpleType$default(TypeAttributes var0, TypeConstructor var1, List var2, boolean var3, KotlinTypeRefiner var4, int var5, Object var6) {
      if ((var5 & 16) != 0) {
         var4 = null;
      }

      return simpleType(var0, var1, var2, var3, var4);
   }

   @JvmStatic
   public static final SimpleType simpleTypeWithNonTrivialMemberScope(TypeAttributes var0, TypeConstructor var1, List<? extends TypeProjection> var2, boolean var3, MemberScope var4) {
      Intrinsics.checkNotNullParameter(var0, "attributes");
      Intrinsics.checkNotNullParameter(var1, "constructor");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      Intrinsics.checkNotNullParameter(var4, "memberScope");
      SimpleTypeImpl var6 = new SimpleTypeImpl(var1, var2, var3, var4, (Function1)(new Function1<KotlinTypeRefiner, SimpleType>(var1, var2, var0, var3, var4) {
         final List<TypeProjection> $arguments;
         final TypeAttributes $attributes;
         final TypeConstructor $constructor;
         final MemberScope $memberScope;
         final boolean $nullable;

         {
            this.$constructor = var1;
            this.$arguments = var2;
            this.$attributes = var3;
            this.$nullable = var4;
            this.$memberScope = var5;
         }

         public final SimpleType invoke(KotlinTypeRefiner var1) {
            Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
            ExpandedTypeOrRefinedConstructor var2 = KotlinTypeFactory.INSTANCE.refineConstructor(this.$constructor, var1, this.$arguments);
            if (var2 == null) {
               return null;
            } else {
               SimpleType var3 = var2.getExpandedType();
               if (var3 != null) {
                  return var3;
               } else {
                  TypeAttributes var4 = this.$attributes;
                  TypeConstructor var5 = var2.getRefinedConstructor();
                  Intrinsics.checkNotNull(var5);
                  return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(var4, var5, this.$arguments, this.$nullable, this.$memberScope);
               }
            }
         }
      }));
      SimpleType var5;
      if (var0.isEmpty()) {
         var5 = (SimpleType)var6;
      } else {
         var5 = (SimpleType)(new SimpleTypeWithAttributes((SimpleType)var6, var0));
      }

      return var5;
   }

   @JvmStatic
   public static final SimpleType simpleTypeWithNonTrivialMemberScope(TypeAttributes var0, TypeConstructor var1, List<? extends TypeProjection> var2, boolean var3, MemberScope var4, Function1<? super KotlinTypeRefiner, ? extends SimpleType> var5) {
      Intrinsics.checkNotNullParameter(var0, "attributes");
      Intrinsics.checkNotNullParameter(var1, "constructor");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      Intrinsics.checkNotNullParameter(var4, "memberScope");
      Intrinsics.checkNotNullParameter(var5, "refinedTypeFactory");
      SimpleTypeImpl var7 = new SimpleTypeImpl(var1, var2, var3, var4, var5);
      SimpleType var6;
      if (var0.isEmpty()) {
         var6 = (SimpleType)var7;
      } else {
         var6 = (SimpleType)(new SimpleTypeWithAttributes((SimpleType)var7, var0));
      }

      return var6;
   }

   private static final class ExpandedTypeOrRefinedConstructor {
      private final SimpleType expandedType;
      private final TypeConstructor refinedConstructor;

      public ExpandedTypeOrRefinedConstructor(SimpleType var1, TypeConstructor var2) {
         this.expandedType = var1;
         this.refinedConstructor = var2;
      }

      public final SimpleType getExpandedType() {
         return this.expandedType;
      }

      public final TypeConstructor getRefinedConstructor() {
         return this.refinedConstructor;
      }
   }
}
