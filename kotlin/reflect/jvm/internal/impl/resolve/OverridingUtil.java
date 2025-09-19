package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyAccessorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypePreparator;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public class OverridingUtil {
   static final boolean $assertionsDisabled = false;
   public static final OverridingUtil DEFAULT;
   private static final KotlinTypeChecker.TypeConstructorEquality DEFAULT_TYPE_CONSTRUCTOR_EQUALITY;
   private static final List<ExternalOverridabilityCondition> EXTERNAL_CONDITIONS = CollectionsKt.toList(ServiceLoader.load(ExternalOverridabilityCondition.class, ExternalOverridabilityCondition.class.getClassLoader()));
   private final Function2<KotlinType, KotlinType, Boolean> customSubtype;
   private final KotlinTypeChecker.TypeConstructorEquality equalityAxioms;
   private final KotlinTypePreparator kotlinTypePreparator;
   private final KotlinTypeRefiner kotlinTypeRefiner;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      label258: {
         if (var0 != 11 && var0 != 12 && var0 != 16 && var0 != 21 && var0 != 95 && var0 != 98 && var0 != 103 && var0 != 44 && var0 != 45) {
            switch (var0) {
               case 24:
               case 25:
               case 26:
               case 27:
               case 28:
               case 29:
                  break;
               default:
                  switch (var0) {
                     case 32:
                     case 33:
                     case 34:
                     case 35:
                     case 36:
                     case 37:
                     case 38:
                     case 39:
                        break;
                     default:
                        switch (var0) {
                           case 80:
                           case 81:
                           case 82:
                           case 83:
                           case 84:
                              break;
                           default:
                              switch (var0) {
                                 case 90:
                                 case 91:
                                 case 92:
                                    break;
                                 default:
                                    var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                    break label258;
                              }
                        }
                  }
            }
         }

         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      label234: {
         if (var0 != 11 && var0 != 12 && var0 != 16 && var0 != 21 && var0 != 95 && var0 != 98 && var0 != 103 && var0 != 44 && var0 != 45) {
            switch (var0) {
               case 24:
               case 25:
               case 26:
               case 27:
               case 28:
               case 29:
                  break;
               default:
                  switch (var0) {
                     case 32:
                     case 33:
                     case 34:
                     case 35:
                     case 36:
                     case 37:
                     case 38:
                     case 39:
                        break;
                     default:
                        switch (var0) {
                           case 80:
                           case 81:
                           case 82:
                           case 83:
                           case 84:
                              break;
                           default:
                              switch (var0) {
                                 case 90:
                                 case 91:
                                 case 92:
                                    break;
                                 default:
                                    var1 = 3;
                                    break label234;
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
         case 7:
            var3[0] = "kotlinTypePreparator";
            break;
         case 2:
            var3[0] = "customSubtype";
            break;
         case 3:
         case 6:
         default:
            var3[0] = "kotlinTypeRefiner";
            break;
         case 4:
            var3[0] = "equalityAxioms";
            break;
         case 5:
            var3[0] = "axioms";
            break;
         case 8:
         case 9:
            var3[0] = "candidateSet";
            break;
         case 10:
            var3[0] = "transformFirst";
            break;
         case 11:
         case 12:
         case 16:
         case 21:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 44:
         case 45:
         case 80:
         case 81:
         case 82:
         case 83:
         case 84:
         case 90:
         case 91:
         case 92:
         case 95:
         case 98:
         case 103:
            var3[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
            break;
         case 13:
            var3[0] = "f";
            break;
         case 14:
            var3[0] = "g";
            break;
         case 15:
         case 17:
            var3[0] = "descriptor";
            break;
         case 18:
            var3[0] = "result";
            break;
         case 19:
         case 22:
         case 30:
         case 40:
            var3[0] = "superDescriptor";
            break;
         case 20:
         case 23:
         case 31:
         case 41:
            var3[0] = "subDescriptor";
            break;
         case 42:
            var3[0] = "firstParameters";
            break;
         case 43:
            var3[0] = "secondParameters";
            break;
         case 46:
            var3[0] = "typeInSuper";
            break;
         case 47:
            var3[0] = "typeInSub";
            break;
         case 48:
         case 51:
         case 77:
            var3[0] = "typeCheckerState";
            break;
         case 49:
            var3[0] = "superTypeParameter";
            break;
         case 50:
            var3[0] = "subTypeParameter";
            break;
         case 52:
            var3[0] = "name";
            break;
         case 53:
            var3[0] = "membersFromSupertypes";
            break;
         case 54:
            var3[0] = "membersFromCurrent";
            break;
         case 55:
         case 61:
         case 64:
         case 86:
         case 89:
         case 96:
            var3[0] = "current";
            break;
         case 56:
         case 62:
         case 66:
         case 87:
         case 106:
            var3[0] = "strategy";
            break;
         case 57:
            var3[0] = "overriding";
            break;
         case 58:
            var3[0] = "fromSuper";
            break;
         case 59:
            var3[0] = "fromCurrent";
            break;
         case 60:
            var3[0] = "descriptorsFromSuper";
            break;
         case 63:
         case 65:
            var3[0] = "notOverridden";
            break;
         case 67:
         case 69:
         case 73:
            var3[0] = "a";
            break;
         case 68:
         case 70:
         case 75:
            var3[0] = "b";
            break;
         case 71:
            var3[0] = "candidate";
            break;
         case 72:
         case 88:
         case 93:
         case 109:
            var3[0] = "descriptors";
            break;
         case 74:
            var3[0] = "aReturnType";
            break;
         case 76:
            var3[0] = "bReturnType";
            break;
         case 78:
         case 85:
            var3[0] = "overridables";
            break;
         case 79:
         case 101:
            var3[0] = "descriptorByHandle";
            break;
         case 94:
            var3[0] = "classModality";
            break;
         case 97:
            var3[0] = "toFilter";
            break;
         case 99:
         case 104:
            var3[0] = "overrider";
            break;
         case 100:
         case 105:
            var3[0] = "extractFrom";
            break;
         case 102:
            var3[0] = "onConflict";
            break;
         case 107:
         case 108:
            var3[0] = "memberDescriptor";
      }

      if (var0 != 11 && var0 != 12) {
         if (var0 != 16) {
            label266: {
               if (var0 != 21) {
                  if (var0 == 95) {
                     var3[1] = "getMinimalModality";
                     break label266;
                  }

                  if (var0 == 98) {
                     var3[1] = "filterVisibleFakeOverrides";
                     break label266;
                  }

                  if (var0 == 103) {
                     var3[1] = "extractMembersOverridableInBothWays";
                     break label266;
                  }

                  if (var0 == 44 || var0 == 45) {
                     var3[1] = "createTypeCheckerState";
                     break label266;
                  }

                  switch (var0) {
                     case 24:
                     case 25:
                     case 26:
                     case 27:
                     case 28:
                     case 29:
                        break;
                     default:
                        switch (var0) {
                           case 32:
                           case 33:
                           case 34:
                           case 35:
                           case 36:
                           case 37:
                           case 38:
                           case 39:
                              var3[1] = "isOverridableByWithoutExternalConditions";
                              break label266;
                           default:
                              switch (var0) {
                                 case 80:
                                 case 81:
                                 case 82:
                                 case 83:
                                 case 84:
                                    var3[1] = "selectMostSpecificMember";
                                    break label266;
                                 default:
                                    switch (var0) {
                                       case 90:
                                       case 91:
                                       case 92:
                                          var3[1] = "determineModalityForFakeOverride";
                                          break label266;
                                       default:
                                          var3[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                          break label266;
                                    }
                              }
                        }
                  }
               }

               var3[1] = "isOverridableBy";
            }
         } else {
            var3[1] = "getOverriddenDeclarations";
         }
      } else {
         var3[1] = "filterOverrides";
      }

      switch (var0) {
         case 1:
         case 2:
            var3[2] = "createWithTypePreparatorAndCustomSubtype";
            break;
         case 3:
         case 4:
            var3[2] = "create";
            break;
         case 5:
         case 6:
         case 7:
            var3[2] = "<init>";
            break;
         case 8:
            var3[2] = "filterOutOverridden";
            break;
         case 9:
         case 10:
            var3[2] = "filterOverrides";
         case 11:
         case 12:
         case 16:
         case 21:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 44:
         case 45:
         case 80:
         case 81:
         case 82:
         case 83:
         case 84:
         case 90:
         case 91:
         case 92:
         case 95:
         case 98:
         case 103:
            break;
         case 13:
         case 14:
            var3[2] = "overrides";
            break;
         case 15:
            var3[2] = "getOverriddenDeclarations";
            break;
         case 17:
         case 18:
            var3[2] = "collectOverriddenDeclarations";
            break;
         case 19:
         case 20:
         case 22:
         case 23:
            var3[2] = "isOverridableBy";
            break;
         case 30:
         case 31:
            var3[2] = "isOverridableByWithoutExternalConditions";
            break;
         case 40:
         case 41:
            var3[2] = "getBasicOverridabilityProblem";
            break;
         case 42:
         case 43:
            var3[2] = "createTypeCheckerState";
            break;
         case 46:
         case 47:
         case 48:
            var3[2] = "areTypesEquivalent";
            break;
         case 49:
         case 50:
         case 51:
            var3[2] = "areTypeParametersEquivalent";
            break;
         case 52:
         case 53:
         case 54:
         case 55:
         case 56:
            var3[2] = "generateOverridesInFunctionGroup";
            break;
         case 57:
         case 58:
            var3[2] = "isVisibleForOverride";
            break;
         case 59:
         case 60:
         case 61:
         case 62:
            var3[2] = "extractAndBindOverridesForMember";
            break;
         case 63:
            var3[2] = "allHasSameContainingDeclaration";
            break;
         case 64:
         case 65:
         case 66:
            var3[2] = "createAndBindFakeOverrides";
            break;
         case 67:
         case 68:
            var3[2] = "isMoreSpecific";
            break;
         case 69:
         case 70:
            var3[2] = "isVisibilityMoreSpecific";
            break;
         case 71:
         case 72:
            var3[2] = "isMoreSpecificThenAllOf";
            break;
         case 73:
         case 74:
         case 75:
         case 76:
         case 77:
            var3[2] = "isReturnTypeMoreSpecific";
            break;
         case 78:
         case 79:
            var3[2] = "selectMostSpecificMember";
            break;
         case 85:
         case 86:
         case 87:
            var3[2] = "createAndBindFakeOverride";
            break;
         case 88:
         case 89:
            var3[2] = "determineModalityForFakeOverride";
            break;
         case 93:
         case 94:
            var3[2] = "getMinimalModality";
            break;
         case 96:
         case 97:
            var3[2] = "filterVisibleFakeOverrides";
            break;
         case 99:
         case 100:
         case 101:
         case 102:
         case 104:
         case 105:
         case 106:
            var3[2] = "extractMembersOverridableInBothWays";
            break;
         case 107:
            var3[2] = "resolveUnknownVisibilityForMember";
            break;
         case 108:
            var3[2] = "computeVisibilityToInherit";
            break;
         case 109:
            var3[2] = "findMaxVisibility";
            break;
         default:
            var3[2] = "createWithTypeRefiner";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 11 && var0 != 12 && var0 != 16 && var0 != 21 && var0 != 95 && var0 != 98 && var0 != 103 && var0 != 44 && var0 != 45) {
         switch (var0) {
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
               break;
            default:
               switch (var0) {
                  case 32:
                  case 33:
                  case 34:
                  case 35:
                  case 36:
                  case 37:
                  case 38:
                  case 39:
                     break;
                  default:
                     switch (var0) {
                        case 80:
                        case 81:
                        case 82:
                        case 83:
                        case 84:
                           break;
                        default:
                           switch (var0) {
                              case 90:
                              case 91:
                              case 92:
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
      KotlinTypeChecker.TypeConstructorEquality var0 = new KotlinTypeChecker.TypeConstructorEquality() {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               var1[0] = "a";
            } else {
               var1[0] = "b";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            var1[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         public boolean equals(TypeConstructor var1, TypeConstructor var2) {
            if (var1 == null) {
               $$$reportNull$$$0(0);
            }

            if (var2 == null) {
               $$$reportNull$$$0(1);
            }

            return var1.equals(var2);
         }
      };
      DEFAULT_TYPE_CONSTRUCTOR_EQUALITY = var0;
      DEFAULT = new OverridingUtil(var0, KotlinTypeRefiner.Default.INSTANCE, KotlinTypePreparator.Default.INSTANCE, (Function2)null);
   }

   private OverridingUtil(KotlinTypeChecker.TypeConstructorEquality var1, KotlinTypeRefiner var2, KotlinTypePreparator var3, Function2<KotlinType, KotlinType, Boolean> var4) {
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      if (var2 == null) {
         $$$reportNull$$$0(6);
      }

      if (var3 == null) {
         $$$reportNull$$$0(7);
      }

      super();
      this.equalityAxioms = var1;
      this.kotlinTypeRefiner = var2;
      this.kotlinTypePreparator = var3;
      this.customSubtype = var4;
   }

   private static boolean allHasSameContainingDeclaration(Collection<CallableMemberDescriptor> var0) {
      if (var0 == null) {
         $$$reportNull$$$0(63);
      }

      return var0.size() < 2 ? true : CollectionsKt.all(var0, new Function1<CallableMemberDescriptor, Boolean>(((CallableMemberDescriptor)var0.iterator().next()).getContainingDeclaration()) {
         final DeclarationDescriptor val$containingDeclaration;

         {
            this.val$containingDeclaration = var1;
         }

         public Boolean invoke(CallableMemberDescriptor var1) {
            boolean var2;
            if (var1.getContainingDeclaration() == this.val$containingDeclaration) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }
      });
   }

   private static boolean areTypeParametersEquivalent(TypeParameterDescriptor var0, TypeParameterDescriptor var1, TypeCheckerState var2) {
      if (var0 == null) {
         $$$reportNull$$$0(49);
      }

      if (var1 == null) {
         $$$reportNull$$$0(50);
      }

      if (var2 == null) {
         $$$reportNull$$$0(51);
      }

      List var3 = var0.getUpperBounds();
      ArrayList var5 = new ArrayList(var1.getUpperBounds());
      if (var3.size() != var5.size()) {
         return false;
      } else {
         Iterator var7 = var3.iterator();

         while(var7.hasNext()) {
            KotlinType var4 = (KotlinType)var7.next();
            ListIterator var6 = var5.listIterator();

            do {
               if (!var6.hasNext()) {
                  return false;
               }
            } while(!areTypesEquivalent(var4, (KotlinType)var6.next(), var2));

            var6.remove();
         }

         return true;
      }
   }

   private static boolean areTypesEquivalent(KotlinType var0, KotlinType var1, TypeCheckerState var2) {
      if (var0 == null) {
         $$$reportNull$$$0(46);
      }

      if (var1 == null) {
         $$$reportNull$$$0(47);
      }

      if (var2 == null) {
         $$$reportNull$$$0(48);
      }

      boolean var3;
      if (KotlinTypeKt.isError(var0) && KotlinTypeKt.isError(var1)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3 ? true : AbstractTypeChecker.INSTANCE.equalTypes(var2, var0.unwrap(), var1.unwrap());
   }

   private static OverrideCompatibilityInfo checkReceiverAndParameterCount(CallableDescriptor var0, CallableDescriptor var1) {
      ReceiverParameterDescriptor var4 = var0.getExtensionReceiverParameter();
      boolean var3 = true;
      boolean var2;
      if (var4 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var1.getExtensionReceiverParameter() != null) {
         var3 = false;
      }

      if (var2 != var3) {
         return OverridingUtil.OverrideCompatibilityInfo.incompatible("Receiver presence mismatch");
      } else {
         return var0.getValueParameters().size() != var1.getValueParameters().size() ? OverridingUtil.OverrideCompatibilityInfo.incompatible("Value parameter number mismatch") : null;
      }
   }

   private static void collectOverriddenDeclarations(CallableMemberDescriptor var0, Set<CallableMemberDescriptor> var1) {
      if (var0 == null) {
         $$$reportNull$$$0(17);
      }

      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      if (var0.getKind().isReal()) {
         var1.add(var0);
      } else {
         if (var0.getOverriddenDescriptors().isEmpty()) {
            StringBuilder var3 = new StringBuilder();
            var3.append("No overridden descriptors found for (fake override) ");
            var3.append(var0);
            throw new IllegalStateException(var3.toString());
         }

         Iterator var2 = var0.getOverriddenDescriptors().iterator();

         while(var2.hasNext()) {
            collectOverriddenDeclarations((CallableMemberDescriptor)var2.next(), var1);
         }
      }

   }

   private static List<KotlinType> compiledValueParameters(CallableDescriptor var0) {
      ReceiverParameterDescriptor var2 = var0.getExtensionReceiverParameter();
      ArrayList var1 = new ArrayList();
      if (var2 != null) {
         var1.add(var2.getType());
      }

      Iterator var3 = var0.getValueParameters().iterator();

      while(var3.hasNext()) {
         var1.add(((ValueParameterDescriptor)var3.next()).getType());
      }

      return var1;
   }

   private static DescriptorVisibility computeVisibilityToInherit(CallableMemberDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(108);
      }

      Collection var2 = var0.getOverriddenDescriptors();
      DescriptorVisibility var1 = findMaxVisibility(var2);
      if (var1 == null) {
         return null;
      } else if (var0.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
         Iterator var3 = var2.iterator();

         do {
            if (!var3.hasNext()) {
               return var1;
            }

            var0 = (CallableMemberDescriptor)var3.next();
         } while(var0.getModality() == Modality.ABSTRACT || var0.getVisibility().equals(var1));

         return null;
      } else {
         return var1.normalize();
      }
   }

   public static OverridingUtil create(KotlinTypeRefiner var0, KotlinTypeChecker.TypeConstructorEquality var1) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return new OverridingUtil(var1, var0, KotlinTypePreparator.Default.INSTANCE, (Function2)null);
   }

   private static void createAndBindFakeOverride(Collection<CallableMemberDescriptor> var0, ClassDescriptor var1, OverridingStrategy var2) {
      if (var0 == null) {
         $$$reportNull$$$0(85);
      }

      if (var1 == null) {
         $$$reportNull$$$0(86);
      }

      if (var2 == null) {
         $$$reportNull$$$0(87);
      }

      Collection var4 = filterVisibleFakeOverrides(var1, var0);
      boolean var3 = var4.isEmpty();
      if (!var3) {
         var0 = var4;
      }

      Modality var5 = determineModalityForFakeOverride(var0, var1);
      DescriptorVisibility var7;
      if (var3) {
         var7 = DescriptorVisibilities.INVISIBLE_FAKE;
      } else {
         var7 = DescriptorVisibilities.INHERITED;
      }

      CallableMemberDescriptor var6 = ((CallableMemberDescriptor)selectMostSpecificMember(var0, new Function1<CallableMemberDescriptor, CallableDescriptor>() {
         public CallableMemberDescriptor invoke(CallableMemberDescriptor var1) {
            return var1;
         }
      })).copy(var1, var5, var7, CallableMemberDescriptor.Kind.FAKE_OVERRIDE, false);
      var2.setOverriddenDescriptors(var6, var0);
      var2.addFakeOverride(var6);
   }

   private static void createAndBindFakeOverrides(ClassDescriptor var0, Collection<CallableMemberDescriptor> var1, OverridingStrategy var2) {
      if (var0 == null) {
         $$$reportNull$$$0(64);
      }

      if (var1 == null) {
         $$$reportNull$$$0(65);
      }

      if (var2 == null) {
         $$$reportNull$$$0(66);
      }

      if (allHasSameContainingDeclaration(var1)) {
         Iterator var4 = var1.iterator();

         while(var4.hasNext()) {
            createAndBindFakeOverride(Collections.singleton((CallableMemberDescriptor)var4.next()), var0, var2);
         }

      } else {
         LinkedList var3 = new LinkedList(var1);

         while(!var3.isEmpty()) {
            createAndBindFakeOverride(extractMembersOverridableInBothWays(VisibilityUtilKt.findMemberWithMaxVisibility(var3), var3, var2), var0, var2);
         }

      }
   }

   private TypeCheckerState createTypeCheckerState(List<TypeParameterDescriptor> var1, List<TypeParameterDescriptor> var2) {
      if (var1 == null) {
         $$$reportNull$$$0(42);
      }

      if (var2 == null) {
         $$$reportNull$$$0(43);
      }

      TypeCheckerState var5;
      if (var1.isEmpty()) {
         var5 = (new OverridingUtilTypeSystemContext((Map)null, this.equalityAxioms, this.kotlinTypeRefiner, this.kotlinTypePreparator, this.customSubtype)).newTypeCheckerState(true, true);
         if (var5 == null) {
            $$$reportNull$$$0(44);
         }

         return var5;
      } else {
         HashMap var4 = new HashMap();

         for(int var3 = 0; var3 < var1.size(); ++var3) {
            var4.put(((TypeParameterDescriptor)var1.get(var3)).getTypeConstructor(), ((TypeParameterDescriptor)var2.get(var3)).getTypeConstructor());
         }

         var5 = (new OverridingUtilTypeSystemContext(var4, this.equalityAxioms, this.kotlinTypeRefiner, this.kotlinTypePreparator, this.customSubtype)).newTypeCheckerState(true, true);
         if (var5 == null) {
            $$$reportNull$$$0(45);
         }

         return var5;
      }
   }

   public static OverridingUtil createWithTypeRefiner(KotlinTypeRefiner var0) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      return new OverridingUtil(DEFAULT_TYPE_CONSTRUCTOR_EQUALITY, var0, KotlinTypePreparator.Default.INSTANCE, (Function2)null);
   }

   private static Modality determineModalityForFakeOverride(Collection<CallableMemberDescriptor> var0, ClassDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(88);
      }

      if (var1 == null) {
         $$$reportNull$$$0(89);
      }

      Iterator var8 = var0.iterator();
      boolean var6 = false;
      boolean var3 = false;
      boolean var2 = false;

      Modality var10;
      while(var8.hasNext()) {
         CallableMemberDescriptor var7 = (CallableMemberDescriptor)var8.next();
         int var4 = null.$SwitchMap$org$jetbrains$kotlin$descriptors$Modality[var7.getModality().ordinal()];
         if (var4 == 1) {
            var10 = Modality.FINAL;
            if (var10 == null) {
               $$$reportNull$$$0(90);
            }

            return var10;
         }

         if (var4 == 2) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Member cannot have SEALED modality: ");
            var9.append(var7);
            throw new IllegalStateException(var9.toString());
         }

         if (var4 != 3) {
            if (var4 == 4) {
               var2 = true;
            }
         } else {
            var3 = true;
         }
      }

      boolean var5 = var6;
      if (var1.isExpect()) {
         var5 = var6;
         if (var1.getModality() != Modality.ABSTRACT) {
            var5 = var6;
            if (var1.getModality() != Modality.SEALED) {
               var5 = true;
            }
         }
      }

      if (var3 && !var2) {
         var10 = Modality.OPEN;
         if (var10 == null) {
            $$$reportNull$$$0(91);
         }

         return var10;
      } else if (!var3 && var2) {
         if (var5) {
            var10 = var1.getModality();
         } else {
            var10 = Modality.ABSTRACT;
         }

         if (var10 == null) {
            $$$reportNull$$$0(92);
         }

         return var10;
      } else {
         HashSet var12 = new HashSet();
         Iterator var11 = var0.iterator();

         while(var11.hasNext()) {
            var12.addAll(getOverriddenDeclarations((CallableMemberDescriptor)var11.next()));
         }

         return getMinimalModality(filterOutOverridden(var12), var5, var1.getModality());
      }
   }

   private Collection<CallableMemberDescriptor> extractAndBindOverridesForMember(CallableMemberDescriptor var1, Collection<? extends CallableMemberDescriptor> var2, ClassDescriptor var3, OverridingStrategy var4) {
      if (var1 == null) {
         $$$reportNull$$$0(59);
      }

      if (var2 == null) {
         $$$reportNull$$$0(60);
      }

      if (var3 == null) {
         $$$reportNull$$$0(61);
      }

      if (var4 == null) {
         $$$reportNull$$$0(62);
      }

      ArrayList var7 = new ArrayList(var2.size());
      SmartSet var8 = SmartSet.create();
      Iterator var9 = var2.iterator();

      while(var9.hasNext()) {
         CallableMemberDescriptor var11 = (CallableMemberDescriptor)var9.next();
         OverrideCompatibilityInfo.Result var10 = this.isOverridableBy(var11, var1, var3).getResult();
         boolean var6 = isVisibleForOverride(var1, var11, false);
         int var5 = null.$SwitchMap$org$jetbrains$kotlin$resolve$OverridingUtil$OverrideCompatibilityInfo$Result[var10.ordinal()];
         if (var5 != 1) {
            if (var5 == 2) {
               if (var6) {
                  var4.overrideConflict(var11, var1);
               }

               var7.add(var11);
            }
         } else {
            if (var6) {
               var8.add(var11);
            }

            var7.add(var11);
         }
      }

      var4.setOverriddenDescriptors(var1, var8);
      return var7;
   }

   public static <H> Collection<H> extractMembersOverridableInBothWays(H var0, Collection<H> var1, Function1<H, CallableDescriptor> var2, Function1<H, Unit> var3) {
      if (var0 == null) {
         $$$reportNull$$$0(99);
      }

      if (var1 == null) {
         $$$reportNull$$$0(100);
      }

      if (var2 == null) {
         $$$reportNull$$$0(101);
      }

      if (var3 == null) {
         $$$reportNull$$$0(102);
      }

      ArrayList var4 = new ArrayList();
      var4.add(var0);
      CallableDescriptor var5 = (CallableDescriptor)var2.invoke(var0);
      Iterator var6 = var1.iterator();

      while(var6.hasNext()) {
         Object var8 = var6.next();
         CallableDescriptor var7 = (CallableDescriptor)var2.invoke(var8);
         if (var0 == var8) {
            var6.remove();
         } else {
            OverrideCompatibilityInfo.Result var9 = getBothWaysOverridability(var5, var7);
            if (var9 == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
               var4.add(var8);
               var6.remove();
            } else if (var9 == OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT) {
               var3.invoke(var8);
               var6.remove();
            }
         }
      }

      return var4;
   }

   private static Collection<CallableMemberDescriptor> extractMembersOverridableInBothWays(CallableMemberDescriptor var0, Queue<CallableMemberDescriptor> var1, OverridingStrategy var2) {
      if (var0 == null) {
         $$$reportNull$$$0(104);
      }

      if (var1 == null) {
         $$$reportNull$$$0(105);
      }

      if (var2 == null) {
         $$$reportNull$$$0(106);
      }

      return extractMembersOverridableInBothWays(var0, var1, new Function1<CallableMemberDescriptor, CallableDescriptor>() {
         public CallableDescriptor invoke(CallableMemberDescriptor var1) {
            return var1;
         }
      }, new Function1<CallableMemberDescriptor, Unit>(var2, var0) {
         final CallableMemberDescriptor val$overrider;
         final OverridingStrategy val$strategy;

         {
            this.val$strategy = var1;
            this.val$overrider = var2;
         }

         public Unit invoke(CallableMemberDescriptor var1) {
            this.val$strategy.inheritanceConflict(this.val$overrider, var1);
            return Unit.INSTANCE;
         }
      });
   }

   public static <D extends CallableDescriptor> Set<D> filterOutOverridden(Set<D> var0) {
      if (var0 == null) {
         $$$reportNull$$$0(8);
      }

      boolean var1;
      if (!var0.isEmpty() && DescriptorUtilsKt.isTypeRefinementEnabled(DescriptorUtilsKt.getModule((DeclarationDescriptor)var0.iterator().next()))) {
         var1 = true;
      } else {
         var1 = false;
      }

      return filterOverrides(var0, var1, (Function0)null, new Function2<D, D, Pair<CallableDescriptor, CallableDescriptor>>() {
         public Pair<CallableDescriptor, CallableDescriptor> invoke(D var1, D var2) {
            return new Pair(var1, var2);
         }
      });
   }

   public static <D> Set<D> filterOverrides(Set<D> var0, boolean var1, Function0<?> var2, Function2<? super D, ? super D, Pair<CallableDescriptor, CallableDescriptor>> var3) {
      if (var0 == null) {
         $$$reportNull$$$0(9);
      }

      if (var3 == null) {
         $$$reportNull$$$0(10);
      }

      if (var0.size() <= 1) {
         if (var0 == null) {
            $$$reportNull$$$0(11);
         }

         return var0;
      } else {
         LinkedHashSet var4 = new LinkedHashSet();
         Iterator var6 = var0.iterator();

         while(true) {
            label43:
            while(var6.hasNext()) {
               Object var5 = var6.next();
               if (var2 != null) {
                  var2.invoke();
               }

               Iterator var9 = var4.iterator();

               while(var9.hasNext()) {
                  Pair var8 = (Pair)var3.invoke(var5, var9.next());
                  CallableDescriptor var7 = (CallableDescriptor)var8.component1();
                  CallableDescriptor var10 = (CallableDescriptor)var8.component2();
                  if (overrides(var7, var10, var1, true)) {
                     var9.remove();
                  } else if (overrides(var10, var7, var1, true)) {
                     continue label43;
                  }
               }

               var4.add(var5);
            }

            return var4;
         }
      }
   }

   private static Collection<CallableMemberDescriptor> filterVisibleFakeOverrides(ClassDescriptor var0, Collection<CallableMemberDescriptor> var1) {
      if (var0 == null) {
         $$$reportNull$$$0(96);
      }

      if (var1 == null) {
         $$$reportNull$$$0(97);
      }

      List var2 = CollectionsKt.filter(var1, new Function1<CallableMemberDescriptor, Boolean>(var0) {
         final ClassDescriptor val$current;

         {
            this.val$current = var1;
         }

         public Boolean invoke(CallableMemberDescriptor var1) {
            boolean var4 = DescriptorVisibilities.isPrivate(var1.getVisibility());
            boolean var3 = false;
            boolean var2 = var3;
            if (!var4) {
               var2 = var3;
               if (DescriptorVisibilities.isVisibleIgnoringReceiver(var1, this.val$current, false)) {
                  var2 = true;
               }
            }

            return var2;
         }
      });
      if (var2 == null) {
         $$$reportNull$$$0(98);
      }

      return var2;
   }

   public static DescriptorVisibility findMaxVisibility(Collection<? extends CallableMemberDescriptor> var0) {
      if (var0 == null) {
         $$$reportNull$$$0(109);
      }

      if (var0.isEmpty()) {
         return DescriptorVisibilities.DEFAULT_VISIBILITY;
      } else {
         Iterator var3 = var0.iterator();

         label53:
         while(true) {
            DescriptorVisibility var1 = null;

            while(true) {
               DescriptorVisibility var2;
               Integer var4;
               do {
                  if (!var3.hasNext()) {
                     if (var1 == null) {
                        return null;
                     }

                     Iterator var6 = var0.iterator();

                     Integer var5;
                     do {
                        if (!var6.hasNext()) {
                           return var1;
                        }

                        var5 = DescriptorVisibilities.compare(var1, ((CallableMemberDescriptor)var6.next()).getVisibility());
                     } while(var5 != null && var5 >= 0);

                     return null;
                  }

                  var2 = ((CallableMemberDescriptor)var3.next()).getVisibility();
                  if (var1 == null) {
                     break;
                  }

                  var4 = DescriptorVisibilities.compare(var2, var1);
                  if (var4 == null) {
                     continue label53;
                  }
               } while(var4 <= 0);

               var1 = var2;
            }
         }
      }
   }

   public static OverrideCompatibilityInfo getBasicOverridabilityProblem(CallableDescriptor var0, CallableDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(40);
      }

      if (var1 == null) {
         $$$reportNull$$$0(41);
      }

      boolean var3 = var0 instanceof FunctionDescriptor;
      if (!var3 || var1 instanceof FunctionDescriptor) {
         boolean var2 = var0 instanceof PropertyDescriptor;
         if (!var2 || var1 instanceof PropertyDescriptor) {
            if (!var3 && !var2) {
               StringBuilder var5 = new StringBuilder();
               var5.append("This type of CallableDescriptor cannot be checked for overridability: ");
               var5.append(var0);
               throw new IllegalArgumentException(var5.toString());
            }

            if (!var0.getName().equals(var1.getName())) {
               return OverridingUtil.OverrideCompatibilityInfo.incompatible("Name mismatch");
            }

            OverrideCompatibilityInfo var4 = checkReceiverAndParameterCount(var0, var1);
            if (var4 != null) {
               return var4;
            }

            return null;
         }
      }

      return OverridingUtil.OverrideCompatibilityInfo.incompatible("Member kind mismatch");
   }

   public static OverrideCompatibilityInfo.Result getBothWaysOverridability(CallableDescriptor var0, CallableDescriptor var1) {
      OverridingUtil var3 = DEFAULT;
      OverrideCompatibilityInfo.Result var2 = var3.isOverridableBy(var1, var0, (ClassDescriptor)null).getResult();
      OverrideCompatibilityInfo.Result var4 = var3.isOverridableBy(var0, var1, (ClassDescriptor)null).getResult();
      if (var2 == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && var4 == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
         var4 = OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
      } else if (var2 != OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT && var4 != OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT) {
         var4 = OverridingUtil.OverrideCompatibilityInfo.Result.INCOMPATIBLE;
      } else {
         var4 = OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT;
      }

      return var4;
   }

   private static Modality getMinimalModality(Collection<CallableMemberDescriptor> var0, boolean var1, Modality var2) {
      if (var0 == null) {
         $$$reportNull$$$0(93);
      }

      if (var2 == null) {
         $$$reportNull$$$0(94);
      }

      Modality var3 = Modality.ABSTRACT;
      Iterator var4 = var0.iterator();

      while(var4.hasNext()) {
         CallableMemberDescriptor var5 = (CallableMemberDescriptor)var4.next();
         Modality var6;
         if (var1 && var5.getModality() == Modality.ABSTRACT) {
            var6 = var2;
         } else {
            var6 = var5.getModality();
         }

         if (var6.compareTo(var3) < 0) {
            var3 = var6;
         }
      }

      if (var3 == null) {
         $$$reportNull$$$0(95);
      }

      return var3;
   }

   public static Set<CallableMemberDescriptor> getOverriddenDeclarations(CallableMemberDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(15);
      }

      LinkedHashSet var1 = new LinkedHashSet();
      collectOverriddenDeclarations(var0, var1);
      return var1;
   }

   private static boolean isAccessorMoreSpecific(PropertyAccessorDescriptor var0, PropertyAccessorDescriptor var1) {
      return var0 != null && var1 != null ? isVisibilityMoreSpecific(var0, var1) : true;
   }

   public static boolean isMoreSpecific(CallableDescriptor var0, CallableDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(67);
      }

      if (var1 == null) {
         $$$reportNull$$$0(68);
      }

      KotlinType var7 = var0.getReturnType();
      KotlinType var8 = var1.getReturnType();
      boolean var2 = isVisibilityMoreSpecific(var0, var1);
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         TypeCheckerState var5 = DEFAULT.createTypeCheckerState(var0.getTypeParameters(), var1.getTypeParameters());
         if (var0 instanceof FunctionDescriptor) {
            return isReturnTypeMoreSpecific(var0, var7, var1, var8, var5);
         } else if (!(var0 instanceof PropertyDescriptor)) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Unexpected callable: ");
            var9.append(var0.getClass());
            throw new IllegalArgumentException(var9.toString());
         } else {
            PropertyDescriptor var6 = (PropertyDescriptor)var0;
            PropertyDescriptor var4 = (PropertyDescriptor)var1;
            if (!isAccessorMoreSpecific(var6.getSetter(), var4.getSetter())) {
               return false;
            } else if (var6.isVar() && var4.isVar()) {
               return AbstractTypeChecker.INSTANCE.equalTypes(var5, var7.unwrap(), var8.unwrap());
            } else {
               if (!var6.isVar()) {
                  var2 = var3;
                  if (var4.isVar()) {
                     return var2;
                  }
               }

               var2 = var3;
               if (isReturnTypeMoreSpecific(var0, var7, var1, var8, var5)) {
                  var2 = true;
               }

               return var2;
            }
         }
      }
   }

   private static boolean isMoreSpecificThenAllOf(CallableDescriptor var0, Collection<CallableDescriptor> var1) {
      if (var0 == null) {
         $$$reportNull$$$0(71);
      }

      if (var1 == null) {
         $$$reportNull$$$0(72);
      }

      Iterator var2 = var1.iterator();

      do {
         if (!var2.hasNext()) {
            return true;
         }
      } while(isMoreSpecific(var0, (CallableDescriptor)var2.next()));

      return false;
   }

   private static boolean isReturnTypeMoreSpecific(CallableDescriptor var0, KotlinType var1, CallableDescriptor var2, KotlinType var3, TypeCheckerState var4) {
      if (var0 == null) {
         $$$reportNull$$$0(73);
      }

      if (var1 == null) {
         $$$reportNull$$$0(74);
      }

      if (var2 == null) {
         $$$reportNull$$$0(75);
      }

      if (var3 == null) {
         $$$reportNull$$$0(76);
      }

      if (var4 == null) {
         $$$reportNull$$$0(77);
      }

      return AbstractTypeChecker.INSTANCE.isSubtypeOf(var4, var1.unwrap(), var3.unwrap());
   }

   private static boolean isVisibilityMoreSpecific(DeclarationDescriptorWithVisibility var0, DeclarationDescriptorWithVisibility var1) {
      if (var0 == null) {
         $$$reportNull$$$0(69);
      }

      if (var1 == null) {
         $$$reportNull$$$0(70);
      }

      Integer var3 = DescriptorVisibilities.compare(var0.getVisibility(), var1.getVisibility());
      boolean var2;
      if (var3 != null && var3 < 0) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public static boolean isVisibleForOverride(MemberDescriptor var0, MemberDescriptor var1, boolean var2) {
      if (var0 == null) {
         $$$reportNull$$$0(57);
      }

      if (var1 == null) {
         $$$reportNull$$$0(58);
      }

      if (!DescriptorVisibilities.isPrivate(var1.getVisibility()) && DescriptorVisibilities.isVisibleIgnoringReceiver(var1, var0, var2)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static <D extends CallableDescriptor> boolean overrides(D var0, D var1, boolean var2, boolean var3) {
      if (var0 == null) {
         $$$reportNull$$$0(13);
      }

      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      if (!var0.equals(var1) && DescriptorEquivalenceForOverrides.INSTANCE.areEquivalent(var0.getOriginal(), var1.getOriginal(), var2, var3)) {
         return true;
      } else {
         var1 = var1.getOriginal();
         Iterator var5 = DescriptorUtils.getAllOverriddenDescriptors(var0).iterator();

         CallableDescriptor var4;
         do {
            if (!var5.hasNext()) {
               return false;
            }

            var4 = (CallableDescriptor)var5.next();
         } while(!DescriptorEquivalenceForOverrides.INSTANCE.areEquivalent(var1, var4, var2, var3));

         return true;
      }
   }

   public static void resolveUnknownVisibilityForMember(CallableMemberDescriptor var0, Function1<CallableMemberDescriptor, Unit> var1) {
      if (var0 == null) {
         $$$reportNull$$$0(107);
      }

      Iterator var2 = var0.getOverriddenDescriptors().iterator();

      while(var2.hasNext()) {
         CallableMemberDescriptor var3 = (CallableMemberDescriptor)var2.next();
         if (var3.getVisibility() == DescriptorVisibilities.INHERITED) {
            resolveUnknownVisibilityForMember(var3, var1);
         }
      }

      if (var0.getVisibility() == DescriptorVisibilities.INHERITED) {
         DescriptorVisibility var8 = computeVisibilityToInherit(var0);
         DescriptorVisibility var7;
         if (var8 == null) {
            if (var1 != null) {
               var1.invoke(var0);
            }

            var7 = DescriptorVisibilities.PUBLIC;
         } else {
            var7 = var8;
         }

         if (var0 instanceof PropertyDescriptorImpl) {
            ((PropertyDescriptorImpl)var0).setVisibility(var7);

            Function1 var5;
            PropertyAccessorDescriptor var9;
            for(Iterator var4 = ((PropertyDescriptor)var0).getAccessors().iterator(); var4.hasNext(); resolveUnknownVisibilityForMember(var9, var5)) {
               var9 = (PropertyAccessorDescriptor)var4.next();
               if (var8 == null) {
                  var5 = null;
               } else {
                  var5 = var1;
               }
            }
         } else if (var0 instanceof FunctionDescriptorImpl) {
            ((FunctionDescriptorImpl)var0).setVisibility(var7);
         } else {
            PropertyAccessorDescriptorImpl var6 = (PropertyAccessorDescriptorImpl)var0;
            var6.setVisibility(var7);
            if (var7 != var6.getCorrespondingProperty().getVisibility()) {
               var6.setDefault(false);
            }
         }

      }
   }

   public static <H> H selectMostSpecificMember(Collection<H> var0, Function1<H, CallableDescriptor> var1) {
      if (var0 == null) {
         $$$reportNull$$$0(78);
      }

      if (var1 == null) {
         $$$reportNull$$$0(79);
      }

      Object var8;
      if (var0.size() == 1) {
         var8 = CollectionsKt.first(var0);
         if (var8 == null) {
            $$$reportNull$$$0(80);
         }

         return var8;
      } else {
         ArrayList var3 = new ArrayList(2);
         List var5 = CollectionsKt.map(var0, var1);
         Object var2 = CollectionsKt.first(var0);
         CallableDescriptor var4 = (CallableDescriptor)var1.invoke(var2);
         Iterator var6 = var0.iterator();
         var8 = var2;

         while(var6.hasNext()) {
            var2 = var6.next();
            CallableDescriptor var7 = (CallableDescriptor)var1.invoke(var2);
            if (isMoreSpecificThenAllOf(var7, var5)) {
               var3.add(var2);
            }

            if (isMoreSpecific(var7, var4) && !isMoreSpecific(var4, var7)) {
               var8 = var2;
            }
         }

         if (var3.isEmpty()) {
            if (var8 == null) {
               $$$reportNull$$$0(81);
            }

            return var8;
         } else if (var3.size() == 1) {
            var8 = CollectionsKt.first(var3);
            if (var8 == null) {
               $$$reportNull$$$0(82);
            }

            return var8;
         } else {
            var2 = null;
            Iterator var9 = var3.iterator();

            do {
               var8 = var2;
               if (!var9.hasNext()) {
                  break;
               }

               var8 = var9.next();
            } while(FlexibleTypesKt.isFlexible(((CallableDescriptor)var1.invoke(var8)).getReturnType()));

            if (var8 != null) {
               if (var8 == null) {
                  $$$reportNull$$$0(83);
               }

               return var8;
            } else {
               var8 = CollectionsKt.first(var3);
               if (var8 == null) {
                  $$$reportNull$$$0(84);
               }

               return var8;
            }
         }
      }
   }

   public void generateOverridesInFunctionGroup(Name var1, Collection<? extends CallableMemberDescriptor> var2, Collection<? extends CallableMemberDescriptor> var3, ClassDescriptor var4, OverridingStrategy var5) {
      if (var1 == null) {
         $$$reportNull$$$0(52);
      }

      if (var2 == null) {
         $$$reportNull$$$0(53);
      }

      if (var3 == null) {
         $$$reportNull$$$0(54);
      }

      if (var4 == null) {
         $$$reportNull$$$0(55);
      }

      if (var5 == null) {
         $$$reportNull$$$0(56);
      }

      LinkedHashSet var6 = new LinkedHashSet(var2);
      Iterator var7 = var3.iterator();

      while(var7.hasNext()) {
         var6.removeAll(this.extractAndBindOverridesForMember((CallableMemberDescriptor)var7.next(), var2, var4, var5));
      }

      createAndBindFakeOverrides(var4, var6, var5);
   }

   public OverrideCompatibilityInfo isOverridableBy(CallableDescriptor var1, CallableDescriptor var2, ClassDescriptor var3) {
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      if (var2 == null) {
         $$$reportNull$$$0(20);
      }

      OverrideCompatibilityInfo var4 = this.isOverridableBy(var1, var2, var3, false);
      if (var4 == null) {
         $$$reportNull$$$0(21);
      }

      return var4;
   }

   public OverrideCompatibilityInfo isOverridableBy(CallableDescriptor var1, CallableDescriptor var2, ClassDescriptor var3, boolean var4) {
      if (var1 == null) {
         $$$reportNull$$$0(22);
      }

      if (var2 == null) {
         $$$reportNull$$$0(23);
      }

      OverrideCompatibilityInfo var8 = this.isOverridableByWithoutExternalConditions(var1, var2, var4);
      boolean var5;
      if (var8.getResult() == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
         var5 = true;
      } else {
         var5 = false;
      }

      Iterator var7 = EXTERNAL_CONDITIONS.iterator();

      while(true) {
         ExternalOverridabilityCondition var9;
         OverrideCompatibilityInfo var10;
         do {
            do {
               if (!var7.hasNext()) {
                  if (!var5) {
                     if (var8 == null) {
                        $$$reportNull$$$0(26);
                     }

                     return var8;
                  }

                  Iterator var16 = EXTERNAL_CONDITIONS.iterator();

                  while(var16.hasNext()) {
                     ExternalOverridabilityCondition var13 = (ExternalOverridabilityCondition)var16.next();
                     if (var13.getContract() == ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY) {
                        ExternalOverridabilityCondition.Result var14 = var13.isOverridable(var1, var2, var3);
                        int var12 = null.$SwitchMap$org$jetbrains$kotlin$resolve$ExternalOverridabilityCondition$Result[var14.ordinal()];
                        if (var12 == 1) {
                           StringBuilder var11 = new StringBuilder();
                           var11.append("Contract violation in ");
                           var11.append(var13.getClass().getName());
                           var11.append(" condition. It's not supposed to end with success");
                           throw new IllegalStateException(var11.toString());
                        }

                        if (var12 == 2) {
                           var10 = OverridingUtil.OverrideCompatibilityInfo.conflict("External condition failed");
                           if (var10 == null) {
                              $$$reportNull$$$0(27);
                           }

                           return var10;
                        }

                        if (var12 == 3) {
                           var10 = OverridingUtil.OverrideCompatibilityInfo.incompatible("External condition");
                           if (var10 == null) {
                              $$$reportNull$$$0(28);
                           }

                           return var10;
                        }
                     }
                  }

                  var10 = OverridingUtil.OverrideCompatibilityInfo.success();
                  if (var10 == null) {
                     $$$reportNull$$$0(29);
                  }

                  return var10;
               }

               var9 = (ExternalOverridabilityCondition)var7.next();
            } while(var9.getContract() == ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY);
         } while(var5 && var9.getContract() == ExternalOverridabilityCondition.Contract.SUCCESS_ONLY);

         ExternalOverridabilityCondition.Result var15 = var9.isOverridable(var1, var2, var3);
         int var6 = null.$SwitchMap$org$jetbrains$kotlin$resolve$ExternalOverridabilityCondition$Result[var15.ordinal()];
         if (var6 != 1) {
            if (var6 == 2) {
               var10 = OverridingUtil.OverrideCompatibilityInfo.conflict("External condition failed");
               if (var10 == null) {
                  $$$reportNull$$$0(24);
               }

               return var10;
            }

            if (var6 == 3) {
               var10 = OverridingUtil.OverrideCompatibilityInfo.incompatible("External condition");
               if (var10 == null) {
                  $$$reportNull$$$0(25);
               }

               return var10;
            }
         } else {
            var5 = true;
         }
      }
   }

   public OverrideCompatibilityInfo isOverridableByWithoutExternalConditions(CallableDescriptor var1, CallableDescriptor var2, boolean var3) {
      if (var1 == null) {
         $$$reportNull$$$0(30);
      }

      if (var2 == null) {
         $$$reportNull$$$0(31);
      }

      OverrideCompatibilityInfo var8 = getBasicOverridabilityProblem(var1, var2);
      if (var8 != null) {
         if (var8 == null) {
            $$$reportNull$$$0(32);
         }

         return var8;
      } else {
         List var11 = compiledValueParameters(var1);
         List var12 = compiledValueParameters(var2);
         List var9 = var1.getTypeParameters();
         List var10 = var2.getTypeParameters();
         int var7 = var9.size();
         int var6 = var10.size();
         boolean var5 = false;
         int var4 = 0;
         OverrideCompatibilityInfo var13;
         if (var7 != var6) {
            while(var4 < var11.size()) {
               if (!KotlinTypeChecker.DEFAULT.equalTypes((KotlinType)var11.get(var4), (KotlinType)var12.get(var4))) {
                  var13 = OverridingUtil.OverrideCompatibilityInfo.incompatible("Type parameter number mismatch");
                  if (var13 == null) {
                     $$$reportNull$$$0(33);
                  }

                  return var13;
               }

               ++var4;
            }

            var13 = OverridingUtil.OverrideCompatibilityInfo.conflict("Type parameter number mismatch");
            if (var13 == null) {
               $$$reportNull$$$0(34);
            }

            return var13;
         } else {
            TypeCheckerState var17 = this.createTypeCheckerState(var9, var10);

            for(var4 = 0; var4 < var9.size(); ++var4) {
               if (!areTypeParametersEquivalent((TypeParameterDescriptor)var9.get(var4), (TypeParameterDescriptor)var10.get(var4), var17)) {
                  var13 = OverridingUtil.OverrideCompatibilityInfo.incompatible("Type parameter bounds mismatch");
                  if (var13 == null) {
                     $$$reportNull$$$0(35);
                  }

                  return var13;
               }
            }

            for(var4 = 0; var4 < var11.size(); ++var4) {
               if (!areTypesEquivalent((KotlinType)var11.get(var4), (KotlinType)var12.get(var4), var17)) {
                  var13 = OverridingUtil.OverrideCompatibilityInfo.incompatible("Value parameter type mismatch");
                  if (var13 == null) {
                     $$$reportNull$$$0(36);
                  }

                  return var13;
               }
            }

            if (var1 instanceof FunctionDescriptor && var2 instanceof FunctionDescriptor && ((FunctionDescriptor)var1).isSuspend() != ((FunctionDescriptor)var2).isSuspend()) {
               var13 = OverridingUtil.OverrideCompatibilityInfo.conflict("Incompatible suspendability");
               if (var13 == null) {
                  $$$reportNull$$$0(37);
               }

               return var13;
            } else {
               if (var3) {
                  KotlinType var14 = var1.getReturnType();
                  KotlinType var15 = var2.getReturnType();
                  if (var14 != null && var15 != null) {
                     boolean var16 = var5;
                     if (KotlinTypeKt.isError(var15)) {
                        var16 = var5;
                        if (KotlinTypeKt.isError(var14)) {
                           var16 = true;
                        }
                     }

                     if (!var16 && !AbstractTypeChecker.INSTANCE.isSubtypeOf(var17, var15.unwrap(), var14.unwrap())) {
                        var13 = OverridingUtil.OverrideCompatibilityInfo.conflict("Return type mismatch");
                        if (var13 == null) {
                           $$$reportNull$$$0(38);
                        }

                        return var13;
                     }
                  }
               }

               var13 = OverridingUtil.OverrideCompatibilityInfo.success();
               if (var13 == null) {
                  $$$reportNull$$$0(39);
               }

               return var13;
            }
         }
      }
   }

   public static class OverrideCompatibilityInfo {
      private static final OverrideCompatibilityInfo SUCCESS;
      private final String debugMessage;
      private final Result overridable;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         if (var0 != 1 && var0 != 2 && var0 != 3 && var0 != 4) {
            var2 = "@NotNull method %s.%s must not return null";
         } else {
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         }

         byte var1;
         if (var0 != 1 && var0 != 2 && var0 != 3 && var0 != 4) {
            var1 = 2;
         } else {
            var1 = 3;
         }

         Object[] var3;
         label65: {
            var3 = new Object[var1];
            if (var0 != 1 && var0 != 2) {
               if (var0 == 3) {
                  var3[0] = "success";
                  break label65;
               }

               if (var0 != 4) {
                  var3[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                  break label65;
               }
            }

            var3[0] = "debugMessage";
         }

         switch (var0) {
            case 1:
            case 2:
            case 3:
            case 4:
               var3[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
               break;
            case 5:
               var3[1] = "getResult";
               break;
            case 6:
               var3[1] = "getDebugMessage";
               break;
            default:
               var3[1] = "success";
         }

         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 == 3 || var0 == 4) {
                  var3[2] = "<init>";
               }
            } else {
               var3[2] = "conflict";
            }
         } else {
            var3[2] = "incompatible";
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 1 && var0 != 2 && var0 != 3 && var0 != 4) {
            var4 = new IllegalStateException(var2);
         } else {
            var4 = new IllegalArgumentException(var2);
         }

         throw var4;
      }

      static {
         SUCCESS = new OverrideCompatibilityInfo(OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE, "SUCCESS");
      }

      public OverrideCompatibilityInfo(Result var1, String var2) {
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         if (var2 == null) {
            $$$reportNull$$$0(4);
         }

         super();
         this.overridable = var1;
         this.debugMessage = var2;
      }

      public static OverrideCompatibilityInfo conflict(String var0) {
         if (var0 == null) {
            $$$reportNull$$$0(2);
         }

         return new OverrideCompatibilityInfo(OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT, var0);
      }

      public static OverrideCompatibilityInfo incompatible(String var0) {
         if (var0 == null) {
            $$$reportNull$$$0(1);
         }

         return new OverrideCompatibilityInfo(OverridingUtil.OverrideCompatibilityInfo.Result.INCOMPATIBLE, var0);
      }

      public static OverrideCompatibilityInfo success() {
         OverrideCompatibilityInfo var0 = SUCCESS;
         if (var0 == null) {
            $$$reportNull$$$0(0);
         }

         return var0;
      }

      public Result getResult() {
         Result var1 = this.overridable;
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         return var1;
      }

      public static enum Result {
         private static final Result[] $VALUES;
         CONFLICT,
         INCOMPATIBLE,
         OVERRIDABLE;

         static {
            Result var1 = new Result("OVERRIDABLE", 0);
            OVERRIDABLE = var1;
            Result var2 = new Result("INCOMPATIBLE", 1);
            INCOMPATIBLE = var2;
            Result var0 = new Result("CONFLICT", 2);
            CONFLICT = var0;
            $VALUES = new Result[]{var1, var2, var0};
         }
      }
   }
}
