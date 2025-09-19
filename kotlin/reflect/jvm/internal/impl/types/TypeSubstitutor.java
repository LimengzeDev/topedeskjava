package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.FilteredAnnotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;

public class TypeSubstitutor {
   static final boolean $assertionsDisabled = false;
   public static final TypeSubstitutor EMPTY;
   private final TypeSubstitution substitution;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      label161: {
         if (var0 != 1 && var0 != 2 && var0 != 8 && var0 != 34 && var0 != 37) {
            switch (var0) {
               case 11:
               case 12:
               case 13:
                  break;
               default:
                  switch (var0) {
                     case 19:
                     case 20:
                     case 21:
                     case 22:
                     case 23:
                     case 24:
                     case 25:
                        break;
                     default:
                        switch (var0) {
                           case 29:
                           case 30:
                           case 31:
                           case 32:
                              break;
                           default:
                              switch (var0) {
                                 case 40:
                                 case 41:
                                 case 42:
                                    break;
                                 default:
                                    var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                    break label161;
                              }
                        }
                  }
            }
         }

         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      label141: {
         if (var0 != 1 && var0 != 2 && var0 != 8 && var0 != 34 && var0 != 37) {
            switch (var0) {
               case 11:
               case 12:
               case 13:
                  break;
               default:
                  switch (var0) {
                     case 19:
                     case 20:
                     case 21:
                     case 22:
                     case 23:
                     case 24:
                     case 25:
                        break;
                     default:
                        switch (var0) {
                           case 29:
                           case 30:
                           case 31:
                           case 32:
                              break;
                           default:
                              switch (var0) {
                                 case 40:
                                 case 41:
                                 case 42:
                                    break;
                                 default:
                                    var1 = 3;
                                    break label141;
                              }
                        }
                  }
            }
         }

         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 2:
         case 8:
         case 11:
         case 12:
         case 13:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 29:
         case 30:
         case 31:
         case 32:
         case 34:
         case 37:
         case 40:
         case 41:
         case 42:
            var3[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
            break;
         case 3:
            var3[0] = "first";
            break;
         case 4:
            var3[0] = "second";
            break;
         case 5:
            var3[0] = "substitutionContext";
            break;
         case 6:
            var3[0] = "context";
            break;
         case 7:
         default:
            var3[0] = "substitution";
            break;
         case 9:
         case 14:
            var3[0] = "type";
            break;
         case 10:
         case 15:
            var3[0] = "howThisTypeIsUsed";
            break;
         case 16:
         case 17:
         case 36:
            var3[0] = "typeProjection";
            break;
         case 18:
         case 28:
            var3[0] = "originalProjection";
            break;
         case 26:
            var3[0] = "originalType";
            break;
         case 27:
            var3[0] = "substituted";
            break;
         case 33:
            var3[0] = "annotations";
            break;
         case 35:
         case 38:
            var3[0] = "typeParameterVariance";
            break;
         case 39:
            var3[0] = "projectionKind";
      }

      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 8) {
               if (var0 != 34) {
                  label116: {
                     if (var0 != 37) {
                        switch (var0) {
                           case 11:
                           case 12:
                           case 13:
                              var3[1] = "safeSubstitute";
                              break label116;
                           default:
                              switch (var0) {
                                 case 19:
                                 case 20:
                                 case 21:
                                 case 22:
                                 case 23:
                                 case 24:
                                 case 25:
                                    var3[1] = "unsafeSubstitute";
                                    break label116;
                                 default:
                                    switch (var0) {
                                       case 29:
                                       case 30:
                                       case 31:
                                       case 32:
                                          var3[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                          break label116;
                                       default:
                                          switch (var0) {
                                             case 40:
                                             case 41:
                                             case 42:
                                                break;
                                             default:
                                                var3[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                                break label116;
                                          }
                                    }
                              }
                        }
                     }

                     var3[1] = "combine";
                  }
               } else {
                  var3[1] = "filterOutUnsafeVariance";
               }
            } else {
               var3[1] = "getSubstitution";
            }
         } else {
            var3[1] = "replaceWithContravariantApproximatingSubstitution";
         }
      } else {
         var3[1] = "replaceWithNonApproximatingSubstitution";
      }

      switch (var0) {
         case 1:
         case 2:
         case 8:
         case 11:
         case 12:
         case 13:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 29:
         case 30:
         case 31:
         case 32:
         case 34:
         case 37:
         case 40:
         case 41:
         case 42:
            break;
         case 3:
         case 4:
            var3[2] = "createChainedSubstitutor";
            break;
         case 5:
         case 6:
         default:
            var3[2] = "create";
            break;
         case 7:
            var3[2] = "<init>";
            break;
         case 9:
         case 10:
            var3[2] = "safeSubstitute";
            break;
         case 14:
         case 15:
         case 16:
            var3[2] = "substitute";
            break;
         case 17:
            var3[2] = "substituteWithoutApproximation";
            break;
         case 18:
            var3[2] = "unsafeSubstitute";
            break;
         case 26:
         case 27:
         case 28:
            var3[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
            break;
         case 33:
            var3[2] = "filterOutUnsafeVariance";
            break;
         case 35:
         case 36:
         case 38:
         case 39:
            var3[2] = "combine";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 1 && var0 != 2 && var0 != 8 && var0 != 34 && var0 != 37) {
         switch (var0) {
            case 11:
            case 12:
            case 13:
               break;
            default:
               switch (var0) {
                  case 19:
                  case 20:
                  case 21:
                  case 22:
                  case 23:
                  case 24:
                  case 25:
                     break;
                  default:
                     switch (var0) {
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                           break;
                        default:
                           switch (var0) {
                              case 40:
                              case 41:
                              case 42:
                                 break;
                              default:
                                 var4 = new IllegalArgumentException(var2);
                                 throw var4;
                           }
                     }
               }
         }
      }

      var4 = new IllegalStateException(var2);
      throw var4;
   }

   static {
      EMPTY = create(TypeSubstitution.EMPTY);
   }

   protected TypeSubstitutor(TypeSubstitution var1) {
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      super();
      this.substitution = var1;
   }

   private static void assertRecursionDepth(int var0, TypeProjection var1, TypeSubstitution var2) {
      if (var0 > 100) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Recursion too deep. Most likely infinite loop while substituting ");
         var3.append(safeToString(var1));
         var3.append("; substitution: ");
         var3.append(safeToString(var2));
         throw new IllegalStateException(var3.toString());
      }
   }

   public static Variance combine(Variance var0, TypeProjection var1) {
      if (var0 == null) {
         $$$reportNull$$$0(35);
      }

      if (var1 == null) {
         $$$reportNull$$$0(36);
      }

      if (var1.isStarProjection()) {
         var0 = Variance.OUT_VARIANCE;
         if (var0 == null) {
            $$$reportNull$$$0(37);
         }

         return var0;
      } else {
         return combine(var0, var1.getProjectionKind());
      }
   }

   public static Variance combine(Variance var0, Variance var1) {
      if (var0 == null) {
         $$$reportNull$$$0(38);
      }

      if (var1 == null) {
         $$$reportNull$$$0(39);
      }

      if (var0 == Variance.INVARIANT) {
         if (var1 == null) {
            $$$reportNull$$$0(40);
         }

         return var1;
      } else if (var1 == Variance.INVARIANT) {
         if (var0 == null) {
            $$$reportNull$$$0(41);
         }

         return var0;
      } else if (var0 == var1) {
         if (var1 == null) {
            $$$reportNull$$$0(42);
         }

         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Variance conflict: type parameter variance '");
         var2.append(var0);
         var2.append("' and ");
         var2.append("projection kind '");
         var2.append(var1);
         var2.append("' cannot be combined");
         throw new AssertionError(var2.toString());
      }
   }

   private static VarianceConflictType conflictType(Variance var0, Variance var1) {
      if (var0 == Variance.IN_VARIANCE && var1 == Variance.OUT_VARIANCE) {
         return TypeSubstitutor.VarianceConflictType.OUT_IN_IN_POSITION;
      } else {
         return var0 == Variance.OUT_VARIANCE && var1 == Variance.IN_VARIANCE ? TypeSubstitutor.VarianceConflictType.IN_IN_OUT_POSITION : TypeSubstitutor.VarianceConflictType.NO_CONFLICT;
      }
   }

   public static TypeSubstitutor create(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(6);
      }

      return create(TypeConstructorSubstitution.create(var0.getConstructor(), var0.getArguments()));
   }

   public static TypeSubstitutor create(TypeSubstitution var0) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      return new TypeSubstitutor(var0);
   }

   public static TypeSubstitutor createChainedSubstitutor(TypeSubstitution var0, TypeSubstitution var1) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return create(DisjointKeysUnionTypeSubstitution.create(var0, var1));
   }

   private static Annotations filterOutUnsafeVariance(Annotations var0) {
      if (var0 == null) {
         $$$reportNull$$$0(33);
      }

      if (!var0.hasAnnotation(StandardNames.FqNames.unsafeVariance)) {
         if (var0 == null) {
            $$$reportNull$$$0(34);
         }

         return var0;
      } else {
         return new FilteredAnnotations(var0, new Function1<FqName, Boolean>() {
            // $FF: synthetic method
            private static void $$$reportNull$$$0(int var0) {
               throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "name", "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
            }

            public Boolean invoke(FqName var1) {
               if (var1 == null) {
                  $$$reportNull$$$0(0);
               }

               return var1.equals(StandardNames.FqNames.unsafeVariance) ^ true;
            }
         });
      }
   }

   private static TypeProjection projectedTypeForConflictedTypeWithUnsafeVariance(KotlinType var0, TypeProjection var1, TypeParameterDescriptor var2, TypeProjection var3) {
      if (var0 == null) {
         $$$reportNull$$$0(26);
      }

      if (var1 == null) {
         $$$reportNull$$$0(27);
      }

      if (var3 == null) {
         $$$reportNull$$$0(28);
      }

      if (!var0.getAnnotations().hasAnnotation(StandardNames.FqNames.unsafeVariance)) {
         if (var1 == null) {
            $$$reportNull$$$0(29);
         }

         return var1;
      } else {
         TypeConstructor var5 = var1.getType().getConstructor();
         if (!(var5 instanceof NewCapturedTypeConstructor)) {
            if (var1 == null) {
               $$$reportNull$$$0(30);
            }

            return var1;
         } else {
            TypeProjection var6 = ((NewCapturedTypeConstructor)var5).getProjection();
            Variance var4 = var6.getProjectionKind();
            if (conflictType(var3.getProjectionKind(), var4) == TypeSubstitutor.VarianceConflictType.OUT_IN_IN_POSITION) {
               return new TypeProjectionImpl(var6.getType());
            } else if (var2 == null) {
               if (var1 == null) {
                  $$$reportNull$$$0(31);
               }

               return var1;
            } else if (conflictType(var2.getVariance(), var4) == TypeSubstitutor.VarianceConflictType.OUT_IN_IN_POSITION) {
               return new TypeProjectionImpl(var6.getType());
            } else {
               if (var1 == null) {
                  $$$reportNull$$$0(32);
               }

               return var1;
            }
         }
      }
   }

   private static String safeToString(Object var0) {
      try {
         String var5 = var0.toString();
         return var5;
      } catch (Throwable var3) {
         if (!ExceptionUtilsKt.isProcessCanceledException(var3)) {
            StringBuilder var4 = new StringBuilder();
            var4.append("[Exception while computing toString(): ");
            var4.append(var3);
            var4.append("]");
            return var4.toString();
         } else {
            throw (RuntimeException)var3;
         }
      }
   }

   private TypeProjection substituteCompoundType(TypeProjection var1, int var2) throws SubstitutionException {
      KotlinType var3 = var1.getType();
      Variance var5 = var1.getProjectionKind();
      if (var3.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor) {
         return var1;
      } else {
         KotlinType var6 = null;
         SimpleType var4 = SpecialTypesKt.getAbbreviation(var3);
         if (var4 != null) {
            var6 = this.replaceWithNonApproximatingSubstitution().substitute(var4, Variance.INVARIANT);
         }

         KotlinType var8 = TypeSubstitutionKt.replace(var3, this.substituteTypeArguments(var3.getConstructor().getParameters(), var3.getArguments(), var2), this.substitution.filterAnnotations(var3.getAnnotations()));
         Object var7 = var8;
         if (var8 instanceof SimpleType) {
            var7 = var8;
            if (var6 instanceof SimpleType) {
               var7 = SpecialTypesKt.withAbbreviation((SimpleType)var8, (SimpleType)var6);
            }
         }

         return new TypeProjectionImpl(var5, (KotlinType)var7);
      }
   }

   private List<TypeProjection> substituteTypeArguments(List<TypeParameterDescriptor> var1, List<TypeProjection> var2, int var3) throws SubstitutionException {
      ArrayList var9 = new ArrayList(var1.size());
      int var4 = 0;

      boolean var5;
      for(var5 = false; var4 < var1.size(); ++var4) {
         TypeParameterDescriptor var11 = (TypeParameterDescriptor)var1.get(var4);
         TypeProjection var10 = (TypeProjection)var2.get(var4);
         TypeProjection var8 = this.unsafeSubstitute(var10, var11, var3 + 1);
         int var6 = null.$SwitchMap$org$jetbrains$kotlin$types$TypeSubstitutor$VarianceConflictType[conflictType(var11.getVariance(), var8.getProjectionKind()).ordinal()];
         Object var7;
         if (var6 != 1 && var6 != 2) {
            if (var6 != 3) {
               var7 = var8;
            } else {
               var7 = var8;
               if (var11.getVariance() != Variance.INVARIANT) {
                  var7 = var8;
                  if (!var8.isStarProjection()) {
                     var7 = new TypeProjectionImpl(Variance.INVARIANT, var8.getType());
                  }
               }
            }
         } else {
            var7 = TypeUtils.makeStarProjection(var11);
         }

         if (var7 != var10) {
            var5 = true;
         }

         var9.add(var7);
      }

      if (!var5) {
         return var2;
      } else {
         return var9;
      }
   }

   private TypeProjection unsafeSubstitute(TypeProjection var1, TypeParameterDescriptor var2, int var3) throws SubstitutionException {
      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      assertRecursionDepth(var3, var1, this.substitution);
      if (var1.isStarProjection()) {
         if (var1 == null) {
            $$$reportNull$$$0(19);
         }

         return var1;
      } else {
         KotlinType var6 = var1.getType();
         KotlinType var9;
         if (var6 instanceof TypeWithEnhancement) {
            TypeWithEnhancement var18 = (TypeWithEnhancement)var6;
            UnwrappedType var19 = var18.getOrigin();
            KotlinType var20 = var18.getEnhancement();
            TypeProjection var14 = this.unsafeSubstitute(new TypeProjectionImpl(var1.getProjectionKind(), var19), var2, var3 + 1);
            if (var14.isStarProjection()) {
               if (var14 == null) {
                  $$$reportNull$$$0(20);
               }

               return var14;
            } else {
               var9 = this.substitute(var20, var1.getProjectionKind());
               UnwrappedType var15 = TypeWithEnhancementKt.wrapEnhancement(var14.getType().unwrap(), var9);
               return new TypeProjectionImpl(var14.getProjectionKind(), var15);
            }
         } else if (!DynamicTypesKt.isDynamic(var6) && !(var6.unwrap() instanceof RawType)) {
            TypeProjection var4 = this.substitution.get(var6);
            if (var4 != null) {
               var4 = projectedTypeForConflictedTypeWithUnsafeVariance(var6, var4, var2, var1);
            } else {
               var4 = null;
            }

            Variance var5 = var1.getProjectionKind();
            if (var4 == null && FlexibleTypesKt.isFlexible(var6) && !TypeCapabilitiesKt.isCustomTypeParameter(var6)) {
               FlexibleType var16 = FlexibleTypesKt.asFlexibleType(var6);
               TypeProjectionImpl var21 = new TypeProjectionImpl(var5, var16.getLowerBound());
               ++var3;
               TypeProjection var22 = this.unsafeSubstitute(var21, var2, var3);
               TypeProjection var17 = this.unsafeSubstitute(new TypeProjectionImpl(var5, var16.getUpperBound()), var2, var3);
               Variance var13 = var22.getProjectionKind();
               if (var22.getType() == var16.getLowerBound() && var17.getType() == var16.getUpperBound()) {
                  if (var1 == null) {
                     $$$reportNull$$$0(22);
                  }

                  return var1;
               } else {
                  return new TypeProjectionImpl(var13, KotlinTypeFactory.flexibleType(TypeSubstitutionKt.asSimpleType(var22.getType()), TypeSubstitutionKt.asSimpleType(var17.getType())));
               }
            } else if (!KotlinBuiltIns.isNothing(var6) && !KotlinTypeKt.isError(var6)) {
               if (var4 != null) {
                  VarianceConflictType var7 = conflictType(var5, var4.getProjectionKind());
                  if (!CapturedTypeConstructorKt.isCaptured(var6)) {
                     var3 = null.$SwitchMap$org$jetbrains$kotlin$types$TypeSubstitutor$VarianceConflictType[var7.ordinal()];
                     if (var3 == 1) {
                        throw new SubstitutionException("Out-projection in in-position");
                     }

                     if (var3 == 2) {
                        return new TypeProjectionImpl(Variance.OUT_VARIANCE, var6.getConstructor().getBuiltIns().getNullableAnyType());
                     }
                  }

                  CustomTypeParameter var8 = TypeCapabilitiesKt.getCustomTypeParameter(var6);
                  if (var4.isStarProjection()) {
                     if (var4 == null) {
                        $$$reportNull$$$0(24);
                     }

                     return var4;
                  } else {
                     if (var8 != null) {
                        var9 = var8.substitutionResult(var4.getType());
                     } else {
                        var9 = TypeUtils.makeNullableIfNeeded(var4.getType(), var6.isMarkedNullable());
                     }

                     KotlinType var10 = var9;
                     if (!var6.getAnnotations().isEmpty()) {
                        Annotations var11 = filterOutUnsafeVariance(this.substitution.filterAnnotations(var6.getAnnotations()));
                        var10 = TypeUtilsKt.replaceAnnotations(var9, new CompositeAnnotations(new Annotations[]{var9.getAnnotations(), var11}));
                     }

                     Variance var12 = var5;
                     if (var7 == TypeSubstitutor.VarianceConflictType.NO_CONFLICT) {
                        var12 = combine(var5, var4.getProjectionKind());
                     }

                     return new TypeProjectionImpl(var12, var10);
                  }
               } else {
                  var1 = this.substituteCompoundType(var1, var3);
                  if (var1 == null) {
                     $$$reportNull$$$0(25);
                  }

                  return var1;
               }
            } else {
               if (var1 == null) {
                  $$$reportNull$$$0(23);
               }

               return var1;
            }
         } else {
            if (var1 == null) {
               $$$reportNull$$$0(21);
            }

            return var1;
         }
      }
   }

   public TypeSubstitution getSubstitution() {
      TypeSubstitution var1 = this.substitution;
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return var1;
   }

   public boolean isEmpty() {
      return this.substitution.isEmpty();
   }

   public TypeSubstitutor replaceWithNonApproximatingSubstitution() {
      TypeSubstitution var1 = this.substitution;
      return var1 instanceof IndexedParametersSubstitution && var1.approximateContravariantCapturedTypes() ? new TypeSubstitutor(new IndexedParametersSubstitution(((IndexedParametersSubstitution)this.substitution).getParameters(), ((IndexedParametersSubstitution)this.substitution).getArguments(), false)) : this;
   }

   public KotlinType safeSubstitute(KotlinType var1, Variance var2) {
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      if (var2 == null) {
         $$$reportNull$$$0(10);
      }

      if (this.isEmpty()) {
         if (var1 == null) {
            $$$reportNull$$$0(11);
         }

         return var1;
      } else {
         try {
            TypeProjectionImpl var3 = new TypeProjectionImpl(var2, var1);
            var1 = this.unsafeSubstitute(var3, (TypeParameterDescriptor)null, 0).getType();
         } catch (SubstitutionException var4) {
            ErrorType var5 = ErrorUtils.createErrorType(ErrorTypeKind.UNABLE_TO_SUBSTITUTE_TYPE, var4.getMessage());
            if (var5 == null) {
               $$$reportNull$$$0(13);
            }

            return var5;
         }

         if (var1 == null) {
            $$$reportNull$$$0(12);
         }

         return var1;
      }
   }

   public KotlinType substitute(KotlinType var1, Variance var2) {
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      if (var2 == null) {
         $$$reportNull$$$0(15);
      }

      TypeProjection var3 = this.substitute(new TypeProjectionImpl(var2, this.getSubstitution().prepareTopLevelType(var1, var2)));
      if (var3 == null) {
         var1 = null;
      } else {
         var1 = var3.getType();
      }

      return var1;
   }

   public TypeProjection substitute(TypeProjection var1) {
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      var1 = this.substituteWithoutApproximation(var1);
      return !this.substitution.approximateCapturedTypes() && !this.substitution.approximateContravariantCapturedTypes() ? var1 : CapturedTypeApproximationKt.approximateCapturedTypesIfNecessary(var1, this.substitution.approximateContravariantCapturedTypes());
   }

   public TypeProjection substituteWithoutApproximation(TypeProjection var1) {
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      if (this.isEmpty()) {
         return var1;
      } else {
         try {
            var1 = this.unsafeSubstitute(var1, (TypeParameterDescriptor)null, 0);
            return var1;
         } catch (SubstitutionException var2) {
            return null;
         }
      }
   }

   private static final class SubstitutionException extends Exception {
      public SubstitutionException(String var1) {
         super(var1);
      }
   }

   private static enum VarianceConflictType {
      private static final VarianceConflictType[] $VALUES;
      IN_IN_OUT_POSITION,
      NO_CONFLICT,
      OUT_IN_IN_POSITION;

      static {
         VarianceConflictType var2 = new VarianceConflictType("NO_CONFLICT", 0);
         NO_CONFLICT = var2;
         VarianceConflictType var0 = new VarianceConflictType("IN_IN_OUT_POSITION", 1);
         IN_IN_OUT_POSITION = var0;
         VarianceConflictType var1 = new VarianceConflictType("OUT_IN_IN_POSITION", 2);
         OUT_IN_IN_POSITION = var1;
         $VALUES = new VarianceConflictType[]{var2, var0, var1};
      }
   }
}
