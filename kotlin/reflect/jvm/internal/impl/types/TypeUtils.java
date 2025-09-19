package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.checker.NewTypeVariableConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public class TypeUtils {
   static final boolean $assertionsDisabled = false;
   public static final SimpleType CANNOT_INFER_FUNCTION_PARAM_TYPE;
   public static final SimpleType DONT_CARE;
   public static final SimpleType NO_EXPECTED_TYPE;
   public static final SimpleType UNIT_EXPECTED_TYPE;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      label216: {
         if (var0 != 4 && var0 != 9 && var0 != 11 && var0 != 15 && var0 != 17 && var0 != 19 && var0 != 26 && var0 != 35 && var0 != 47 && var0 != 52 && var0 != 6 && var0 != 7) {
            switch (var0) {
               case 55:
               case 56:
               case 57:
               case 58:
                  break;
               default:
                  var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                  break label216;
            }
         }

         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      label198: {
         if (var0 != 4 && var0 != 9 && var0 != 11 && var0 != 15 && var0 != 17 && var0 != 19 && var0 != 26 && var0 != 35 && var0 != 47 && var0 != 52 && var0 != 6 && var0 != 7) {
            switch (var0) {
               case 55:
               case 56:
               case 57:
               case 58:
                  break;
               default:
                  var1 = 3;
                  break label198;
            }
         }

         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 4:
         case 6:
         case 7:
         case 9:
         case 11:
         case 15:
         case 17:
         case 19:
         case 26:
         case 35:
         case 47:
         case 52:
         case 55:
         case 56:
         case 57:
         case 58:
            var3[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
            break;
         case 5:
         case 8:
         case 10:
         case 18:
         case 23:
         case 25:
         case 27:
         case 28:
         case 29:
         case 30:
         case 38:
         case 40:
         default:
            var3[0] = "type";
            break;
         case 12:
            var3[0] = "typeConstructor";
            break;
         case 13:
            var3[0] = "unsubstitutedMemberScope";
            break;
         case 14:
            var3[0] = "refinedTypeFactory";
            break;
         case 16:
            var3[0] = "parameters";
            break;
         case 20:
            var3[0] = "subType";
            break;
         case 21:
            var3[0] = "superType";
            break;
         case 22:
            var3[0] = "substitutor";
            break;
         case 24:
            var3[0] = "result";
            break;
         case 31:
         case 33:
            var3[0] = "clazz";
            break;
         case 32:
            var3[0] = "typeArguments";
            break;
         case 34:
            var3[0] = "projections";
            break;
         case 36:
            var3[0] = "a";
            break;
         case 37:
            var3[0] = "b";
            break;
         case 39:
            var3[0] = "typeParameters";
            break;
         case 41:
            var3[0] = "typeParameterConstructors";
            break;
         case 42:
            var3[0] = "specialType";
            break;
         case 43:
         case 44:
            var3[0] = "isSpecialType";
            break;
         case 45:
            var3[0] = "parameterDescriptor";
            break;
         case 46:
         case 50:
            var3[0] = "numberValueTypeConstructor";
            break;
         case 48:
         case 49:
            var3[0] = "supertypes";
            break;
         case 51:
         case 54:
            var3[0] = "expectedType";
            break;
         case 53:
            var3[0] = "literalTypeConstructor";
      }

      if (var0 != 4) {
         label178: {
            label177: {
               if (var0 != 9) {
                  if (var0 == 11 || var0 == 15) {
                     var3[1] = "makeUnsubstitutedType";
                     break label178;
                  }

                  if (var0 == 17) {
                     var3[1] = "getDefaultTypeProjections";
                     break label178;
                  }

                  if (var0 == 19) {
                     var3[1] = "getImmediateSupertypes";
                     break label178;
                  }

                  if (var0 == 26) {
                     var3[1] = "getAllSupertypes";
                     break label178;
                  }

                  if (var0 == 35) {
                     var3[1] = "substituteProjectionsForParameters";
                     break label178;
                  }

                  if (var0 == 47) {
                     var3[1] = "getDefaultPrimitiveNumberType";
                     break label178;
                  }

                  if (var0 == 52) {
                     break label177;
                  }

                  if (var0 != 6 && var0 != 7) {
                     switch (var0) {
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                           break label177;
                        default:
                           var3[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                           break label178;
                     }
                  }
               }

               var3[1] = "makeNullableIfNeeded";
               break label178;
            }

            var3[1] = "getPrimitiveNumberType";
         }
      } else {
         var3[1] = "makeNullableAsSpecified";
      }

      switch (var0) {
         case 1:
            var3[2] = "makeNullable";
            break;
         case 2:
            var3[2] = "makeNotNullable";
            break;
         case 3:
            var3[2] = "makeNullableAsSpecified";
         case 4:
         case 6:
         case 7:
         case 9:
         case 11:
         case 15:
         case 17:
         case 19:
         case 26:
         case 35:
         case 47:
         case 52:
         case 55:
         case 56:
         case 57:
         case 58:
            break;
         case 5:
         case 8:
            var3[2] = "makeNullableIfNeeded";
            break;
         case 10:
            var3[2] = "canHaveSubtypes";
            break;
         case 12:
         case 13:
         case 14:
            var3[2] = "makeUnsubstitutedType";
            break;
         case 16:
            var3[2] = "getDefaultTypeProjections";
            break;
         case 18:
            var3[2] = "getImmediateSupertypes";
            break;
         case 20:
         case 21:
         case 22:
            var3[2] = "createSubstitutedSupertype";
            break;
         case 23:
         case 24:
            var3[2] = "collectAllSupertypes";
            break;
         case 25:
            var3[2] = "getAllSupertypes";
            break;
         case 27:
            var3[2] = "isNullableType";
            break;
         case 28:
            var3[2] = "acceptsNullable";
            break;
         case 29:
            var3[2] = "hasNullableSuperType";
            break;
         case 30:
            var3[2] = "getClassDescriptor";
            break;
         case 31:
         case 32:
            var3[2] = "substituteParameters";
            break;
         case 33:
         case 34:
            var3[2] = "substituteProjectionsForParameters";
            break;
         case 36:
         case 37:
            var3[2] = "equalTypes";
            break;
         case 38:
         case 39:
            var3[2] = "dependsOnTypeParameters";
            break;
         case 40:
         case 41:
            var3[2] = "dependsOnTypeConstructors";
            break;
         case 42:
         case 43:
         case 44:
            var3[2] = "contains";
            break;
         case 45:
            var3[2] = "makeStarProjection";
            break;
         case 46:
         case 48:
            var3[2] = "getDefaultPrimitiveNumberType";
            break;
         case 49:
            var3[2] = "findByFqName";
            break;
         case 50:
         case 51:
         case 53:
         case 54:
            var3[2] = "getPrimitiveNumberType";
            break;
         case 59:
            var3[2] = "isTypeParameter";
            break;
         case 60:
            var3[2] = "isReifiedTypeParameter";
            break;
         case 61:
            var3[2] = "isNonReifiedTypeParameter";
            break;
         case 62:
            var3[2] = "getTypeParameterDescriptorOrNull";
            break;
         default:
            var3[2] = "noExpectedType";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 4 && var0 != 9 && var0 != 11 && var0 != 15 && var0 != 17 && var0 != 19 && var0 != 26 && var0 != 35 && var0 != 47 && var0 != 52 && var0 != 6 && var0 != 7) {
         switch (var0) {
            case 55:
            case 56:
            case 57:
            case 58:
               break;
            default:
               var4 = new IllegalArgumentException(var2);
               throw var4;
         }
      }

      var4 = new IllegalStateException(var2);
      throw var4;
   }

   static {
      DONT_CARE = ErrorUtils.createErrorType(ErrorTypeKind.DONT_CARE);
      CANNOT_INFER_FUNCTION_PARAM_TYPE = ErrorUtils.createErrorType(ErrorTypeKind.UNINFERRED_LAMBDA_PARAMETER_TYPE);
      NO_EXPECTED_TYPE = new SpecialType("NO_EXPECTED_TYPE");
      UNIT_EXPECTED_TYPE = new SpecialType("UNIT_EXPECTED_TYPE");
   }

   public static boolean acceptsNullable(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(28);
      }

      if (var0.isMarkedNullable()) {
         return true;
      } else {
         return FlexibleTypesKt.isFlexible(var0) && acceptsNullable(FlexibleTypesKt.asFlexibleType(var0).getUpperBound());
      }
   }

   public static boolean contains(KotlinType var0, Function1<UnwrappedType, Boolean> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(43);
      }

      return contains(var0, var1, (SmartSet)null);
   }

   private static boolean contains(KotlinType var0, Function1<UnwrappedType, Boolean> var1, SmartSet<KotlinType> var2) {
      if (var1 == null) {
         $$$reportNull$$$0(44);
      }

      if (var0 == null) {
         return false;
      } else {
         UnwrappedType var5 = var0.unwrap();
         if (noExpectedType(var0)) {
            return (Boolean)var1.invoke(var5);
         } else if (var2 != null && var2.contains(var0)) {
            return false;
         } else if ((Boolean)var1.invoke(var5)) {
            return true;
         } else {
            SmartSet var4 = var2;
            if (var2 == null) {
               var4 = SmartSet.create();
            }

            var4.add(var0);
            FlexibleType var9;
            if (var5 instanceof FlexibleType) {
               var9 = (FlexibleType)var5;
            } else {
               var9 = null;
            }

            if (var9 == null || !contains(var9.getLowerBound(), var1, var4) && !contains(var9.getUpperBound(), var1, var4)) {
               if (var5 instanceof DefinitelyNotNullType && contains(((DefinitelyNotNullType)var5).getOriginal(), var1, var4)) {
                  return true;
               } else {
                  TypeConstructor var10 = var0.getConstructor();
                  Iterator var8;
                  if (var10 instanceof IntersectionTypeConstructor) {
                     var8 = ((IntersectionTypeConstructor)var10).getSupertypes().iterator();

                     do {
                        if (!var8.hasNext()) {
                           return false;
                        }
                     } while(!contains((KotlinType)var8.next(), var1, var4));

                     return true;
                  } else {
                     var8 = var0.getArguments().iterator();

                     while(var8.hasNext()) {
                        TypeProjection var11 = (TypeProjection)var8.next();
                        if (!var11.isStarProjection()) {
                           KotlinType var12 = var11.getType();

                           boolean var3;
                           try {
                              var3 = contains(var12, var1, var4);
                           } finally {
                              ;
                           }

                           if (var3) {
                              return true;
                           }
                        }
                     }

                     return false;
                  }
               }
            } else {
               return true;
            }
         }
      }
   }

   public static KotlinType createSubstitutedSupertype(KotlinType var0, KotlinType var1, TypeSubstitutor var2) {
      if (var0 == null) {
         $$$reportNull$$$0(20);
      }

      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      if (var2 == null) {
         $$$reportNull$$$0(22);
      }

      var1 = var2.substitute(var1, Variance.INVARIANT);
      return var1 != null ? makeNullableIfNeeded(var1, var0.isMarkedNullable()) : null;
   }

   public static ClassDescriptor getClassDescriptor(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(30);
      }

      ClassifierDescriptor var1 = var0.getConstructor().getDeclarationDescriptor();
      return var1 instanceof ClassDescriptor ? (ClassDescriptor)var1 : null;
   }

   public static List<TypeProjection> getDefaultTypeProjections(List<TypeParameterDescriptor> var0) {
      if (var0 == null) {
         $$$reportNull$$$0(16);
      }

      ArrayList var1 = new ArrayList(var0.size());
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         var1.add(new TypeProjectionImpl(((TypeParameterDescriptor)var2.next()).getDefaultType()));
      }

      var0 = CollectionsKt.toList(var1);
      if (var0 == null) {
         $$$reportNull$$$0(17);
      }

      return var0;
   }

   public static List<KotlinType> getImmediateSupertypes(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(18);
      }

      TypeSubstitutor var1 = TypeSubstitutor.create(var0);
      Collection var3 = var0.getConstructor().getSupertypes();
      ArrayList var2 = new ArrayList(var3.size());
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         KotlinType var5 = createSubstitutedSupertype(var0, (KotlinType)var4.next(), var1);
         if (var5 != null) {
            var2.add(var5);
         }
      }

      return var2;
   }

   public static TypeParameterDescriptor getTypeParameterDescriptorOrNull(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(62);
      }

      return var0.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor ? (TypeParameterDescriptor)var0.getConstructor().getDeclarationDescriptor() : null;
   }

   public static boolean hasNullableSuperType(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(29);
      }

      if (var0.getConstructor().getDeclarationDescriptor() instanceof ClassDescriptor) {
         return false;
      } else {
         Iterator var1 = getImmediateSupertypes(var0).iterator();

         do {
            if (!var1.hasNext()) {
               return false;
            }
         } while(!isNullableType((KotlinType)var1.next()));

         return true;
      }
   }

   public static boolean isDontCarePlaceholder(KotlinType var0) {
      boolean var1;
      if (var0 != null && var0.getConstructor() == DONT_CARE.getConstructor()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isNullableType(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(27);
      }

      boolean var1 = var0.isMarkedNullable();
      boolean var2 = true;
      if (var1) {
         return true;
      } else if (FlexibleTypesKt.isFlexible(var0) && isNullableType(FlexibleTypesKt.asFlexibleType(var0).getUpperBound())) {
         return true;
      } else if (SpecialTypesKt.isDefinitelyNotNullType(var0)) {
         return false;
      } else if (isTypeParameter(var0)) {
         return hasNullableSuperType(var0);
      } else if (var0 instanceof AbstractStubType) {
         TypeParameterDescriptor var5 = ((AbstractStubType)var0).getOriginalTypeVariable().getOriginalTypeParameter();
         var1 = var2;
         if (var5 != null) {
            if (hasNullableSuperType(var5.getDefaultType())) {
               var1 = var2;
            } else {
               var1 = false;
            }
         }

         return var1;
      } else {
         TypeConstructor var3 = var0.getConstructor();
         if (var3 instanceof IntersectionTypeConstructor) {
            Iterator var4 = var3.getSupertypes().iterator();

            while(var4.hasNext()) {
               if (isNullableType((KotlinType)var4.next())) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public static boolean isTypeParameter(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(59);
      }

      boolean var1;
      if (getTypeParameterDescriptorOrNull(var0) == null && !(var0.getConstructor() instanceof NewTypeVariableConstructor)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static KotlinType makeNotNullable(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      return makeNullableAsSpecified(var0, false);
   }

   public static KotlinType makeNullable(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(1);
      }

      return makeNullableAsSpecified(var0, true);
   }

   public static KotlinType makeNullableAsSpecified(KotlinType var0, boolean var1) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      UnwrappedType var2 = var0.unwrap().makeNullableAsSpecified(var1);
      if (var2 == null) {
         $$$reportNull$$$0(4);
      }

      return var2;
   }

   public static KotlinType makeNullableIfNeeded(KotlinType var0, boolean var1) {
      if (var0 == null) {
         $$$reportNull$$$0(8);
      }

      if (var1) {
         return makeNullable(var0);
      } else {
         if (var0 == null) {
            $$$reportNull$$$0(9);
         }

         return var0;
      }
   }

   public static SimpleType makeNullableIfNeeded(SimpleType var0, boolean var1) {
      if (var0 == null) {
         $$$reportNull$$$0(5);
      }

      if (var1) {
         var0 = var0.makeNullableAsSpecified(true);
         if (var0 == null) {
            $$$reportNull$$$0(6);
         }

         return var0;
      } else {
         if (var0 == null) {
            $$$reportNull$$$0(7);
         }

         return var0;
      }
   }

   public static TypeProjection makeStarProjection(TypeParameterDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(45);
      }

      return new StarProjectionImpl(var0);
   }

   public static SimpleType makeUnsubstitutedType(ClassifierDescriptor var0, MemberScope var1, Function1<KotlinTypeRefiner, SimpleType> var2) {
      if (ErrorUtils.isError(var0)) {
         ErrorType var3 = ErrorUtils.createErrorType(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, var0.toString());
         if (var3 == null) {
            $$$reportNull$$$0(11);
         }

         return var3;
      } else {
         return makeUnsubstitutedType(var0.getTypeConstructor(), var1, var2);
      }
   }

   public static SimpleType makeUnsubstitutedType(TypeConstructor var0, MemberScope var1, Function1<KotlinTypeRefiner, SimpleType> var2) {
      if (var0 == null) {
         $$$reportNull$$$0(12);
      }

      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      if (var2 == null) {
         $$$reportNull$$$0(14);
      }

      List var3 = getDefaultTypeProjections(var0.getParameters());
      SimpleType var4 = KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(TypeAttributes.Companion.getEmpty(), var0, var3, false, var1, var2);
      if (var4 == null) {
         $$$reportNull$$$0(15);
      }

      return var4;
   }

   public static boolean noExpectedType(KotlinType var0) {
      boolean var1 = false;
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var0 == NO_EXPECTED_TYPE || var0 == UNIT_EXPECTED_TYPE) {
         var1 = true;
      }

      return var1;
   }

   public static class SpecialType extends DelegatingSimpleType {
      private final String name;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         if (var0 != 1 && var0 != 4) {
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         } else {
            var2 = "@NotNull method %s.%s must not return null";
         }

         byte var1;
         if (var0 != 1 && var0 != 4) {
            var1 = 3;
         } else {
            var1 = 2;
         }

         Object[] var3;
         label57: {
            var3 = new Object[var1];
            if (var0 != 1) {
               if (var0 == 2) {
                  var3[0] = "delegate";
                  break label57;
               }

               if (var0 == 3) {
                  var3[0] = "kotlinTypeRefiner";
                  break label57;
               }

               if (var0 != 4) {
                  var3[0] = "newAttributes";
                  break label57;
               }
            }

            var3[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
         }

         if (var0 != 1) {
            if (var0 != 4) {
               var3[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else {
               var3[1] = "refine";
            }
         } else {
            var3[1] = "toString";
         }

         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  if (var0 != 4) {
                     var3[2] = "replaceAttributes";
                  }
               } else {
                  var3[2] = "refine";
               }
            } else {
               var3[2] = "replaceDelegate";
            }
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 1 && var0 != 4) {
            var4 = new IllegalArgumentException(var2);
         } else {
            var4 = new IllegalStateException(var2);
         }

         throw var4;
      }

      public SpecialType(String var1) {
         this.name = var1;
      }

      protected SimpleType getDelegate() {
         throw new IllegalStateException(this.name);
      }

      public SimpleType makeNullableAsSpecified(boolean var1) {
         throw new IllegalStateException(this.name);
      }

      public SpecialType refine(KotlinTypeRefiner var1) {
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         return this;
      }

      public SimpleType replaceAttributes(TypeAttributes var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         throw new IllegalStateException(this.name);
      }

      public DelegatingSimpleType replaceDelegate(SimpleType var1) {
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         throw new IllegalStateException(this.name);
      }

      public String toString() {
         String var1 = this.name;
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         return var1;
      }
   }
}
