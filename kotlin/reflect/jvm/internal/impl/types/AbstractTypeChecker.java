package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.ArgumentList;
import kotlin.reflect.jvm.internal.impl.types.model.CaptureStatus;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.DefinitelyNotNullTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariableTypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public final class AbstractTypeChecker {
   public static final AbstractTypeChecker INSTANCE = new AbstractTypeChecker();
   public static boolean RUN_SLOW_ASSERTIONS;

   private AbstractTypeChecker() {
   }

   private final Boolean checkSubtypeForIntegerLiteralType(TypeCheckerState var1, SimpleTypeMarker var2, SimpleTypeMarker var3) {
      TypeSystemContext var4 = var1.getTypeSystemContext();
      if (!var4.isIntegerLiteralType(var2) && !var4.isIntegerLiteralType(var3)) {
         return null;
      } else if (checkSubtypeForIntegerLiteralType$lambda-7$isIntegerLiteralTypeOrCapturedOne(var4, var2) && checkSubtypeForIntegerLiteralType$lambda-7$isIntegerLiteralTypeOrCapturedOne(var4, var3)) {
         return true;
      } else {
         if (var4.isIntegerLiteralType(var2)) {
            if (checkSubtypeForIntegerLiteralType$lambda-7$isTypeInIntegerLiteralType(var4, var1, var2, var3, false)) {
               return true;
            }
         } else if (var4.isIntegerLiteralType(var3) && (checkSubtypeForIntegerLiteralType$lambda-7$isIntegerLiteralTypeInIntersectionComponents(var4, var2) || checkSubtypeForIntegerLiteralType$lambda-7$isTypeInIntegerLiteralType(var4, var1, var3, var2, true))) {
            return true;
         }

         return null;
      }
   }

   private static final boolean checkSubtypeForIntegerLiteralType$lambda_7$isCapturedIntegerLiteralType/* $FF was: checkSubtypeForIntegerLiteralType$lambda-7$isCapturedIntegerLiteralType*/(TypeSystemContext var0, SimpleTypeMarker var1) {
      boolean var2 = var1 instanceof CapturedTypeMarker;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         TypeArgumentMarker var4 = var0.projection(var0.typeConstructor((CapturedTypeMarker)var1));
         var2 = var3;
         if (!var0.isStarProjection(var4)) {
            var2 = var3;
            if (var0.isIntegerLiteralType(var0.upperBoundIfFlexible(var0.getType(var4)))) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   private static final boolean checkSubtypeForIntegerLiteralType$lambda_7$isIntegerLiteralTypeInIntersectionComponents/* $FF was: checkSubtypeForIntegerLiteralType$lambda-7$isIntegerLiteralTypeInIntersectionComponents*/(TypeSystemContext var0, SimpleTypeMarker var1) {
      TypeConstructorMarker var6 = var0.typeConstructor(var1);
      boolean var4 = var6 instanceof IntersectionTypeConstructorMarker;
      boolean var3 = true;
      if (var4) {
         boolean var2;
         label46: {
            Iterable var7 = (Iterable)var0.supertypes(var6);
            if (!(var7 instanceof Collection) || !((Collection)var7).isEmpty()) {
               Iterator var8 = var7.iterator();

               while(var8.hasNext()) {
                  SimpleTypeMarker var5 = var0.asSimpleType((KotlinTypeMarker)var8.next());
                  if (var5 != null && var0.isIntegerLiteralType(var5)) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (var2) {
                     var2 = true;
                     break label46;
                  }
               }
            }

            var2 = false;
         }

         if (var2) {
            return var3;
         }
      }

      var3 = false;
      return var3;
   }

   private static final boolean checkSubtypeForIntegerLiteralType$lambda_7$isIntegerLiteralTypeOrCapturedOne/* $FF was: checkSubtypeForIntegerLiteralType$lambda-7$isIntegerLiteralTypeOrCapturedOne*/(TypeSystemContext var0, SimpleTypeMarker var1) {
      boolean var2;
      if (!var0.isIntegerLiteralType(var1) && !checkSubtypeForIntegerLiteralType$lambda-7$isCapturedIntegerLiteralType(var0, var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private static final boolean checkSubtypeForIntegerLiteralType$lambda_7$isTypeInIntegerLiteralType/* $FF was: checkSubtypeForIntegerLiteralType$lambda-7$isTypeInIntegerLiteralType*/(TypeSystemContext var0, TypeCheckerState var1, SimpleTypeMarker var2, SimpleTypeMarker var3, boolean var4) {
      Iterable var9 = (Iterable)var0.possibleIntegerTypes(var2);
      boolean var7 = var9 instanceof Collection;
      boolean var6 = true;
      if (!var7 || !((Collection)var9).isEmpty()) {
         Iterator var8 = var9.iterator();

         while(var8.hasNext()) {
            KotlinTypeMarker var10 = (KotlinTypeMarker)var8.next();
            boolean var5;
            if (Intrinsics.areEqual(var0.typeConstructor(var10), var0.typeConstructor(var3)) || var4 && isSubtypeOf$default(INSTANCE, var1, (KotlinTypeMarker)var3, var10, false, 8, (Object)null)) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (var5) {
               var4 = var6;
               return var4;
            }
         }
      }

      var4 = false;
      return var4;
   }

   private final Boolean checkSubtypeForSpecialCases(TypeCheckerState var1, SimpleTypeMarker var2, SimpleTypeMarker var3) {
      TypeSystemContext var13 = var1.getTypeSystemContext();
      KotlinTypeMarker var11 = (KotlinTypeMarker)var2;
      boolean var8 = var13.isError(var11);
      boolean var7 = false;
      boolean var4 = false;
      boolean var6 = false;
      Boolean var12 = true;
      if (!var8) {
         KotlinTypeMarker var14 = (KotlinTypeMarker)var3;
         if (!var13.isError(var14)) {
            if (var13.isStubTypeForBuilderInference(var2) && var13.isStubTypeForBuilderInference(var3)) {
               if (INSTANCE.isStubTypeSubtypeOfAnother(var13, var2, var3) || var1.isStubTypeEqualsToAnything()) {
                  var6 = true;
               }

               return var6;
            }

            if (!var13.isStubType(var2) && !var13.isStubType(var3)) {
               SimpleTypeMarker var21;
               label128: {
                  DefinitelyNotNullTypeMarker var9 = var13.asDefinitelyNotNullType(var3);
                  if (var9 != null) {
                     SimpleTypeMarker var10 = var13.original(var9);
                     var21 = var10;
                     if (var10 != null) {
                        break label128;
                     }
                  }

                  var21 = var3;
               }

               CapturedTypeMarker var15 = var13.asCapturedType(var21);
               KotlinTypeMarker var22;
               if (var15 != null) {
                  var22 = var13.lowerType(var15);
               } else {
                  var22 = null;
               }

               if (var15 != null && var22 != null) {
                  KotlinTypeMarker var23;
                  if (var13.isMarkedNullable(var3)) {
                     var23 = var13.withNullability(var22, true);
                  } else {
                     var23 = var22;
                     if (var13.isDefinitelyNotNullType(var14)) {
                        var23 = var13.makeDefinitelyNotNullOrNotNull(var22);
                     }
                  }

                  TypeCheckerState.LowerCapturedTypePolicy var24 = var1.getLowerCapturedTypePolicy(var2, var15);
                  int var5 = AbstractTypeChecker.WhenMappings.$EnumSwitchMapping$1[var24.ordinal()];
                  if (var5 == 1) {
                     return isSubtypeOf$default(INSTANCE, var1, var11, var23, false, 8, (Object)null);
                  }

                  if (var5 == 2 && isSubtypeOf$default(INSTANCE, var1, var11, var23, false, 8, (Object)null)) {
                     return var12;
                  }
               }

               TypeConstructorMarker var25 = var13.typeConstructor(var3);
               Iterable var17;
               if (var13.isIntersection(var25)) {
                  var13.isMarkedNullable(var3);
                  var17 = (Iterable)var13.supertypes(var25);
                  if (!(var17 instanceof Collection) || !((Collection)var17).isEmpty()) {
                     Iterator var19 = var17.iterator();

                     while(var19.hasNext()) {
                        KotlinTypeMarker var20 = (KotlinTypeMarker)var19.next();
                        if (!isSubtypeOf$default(INSTANCE, var1, var11, var20, false, 8, (Object)null)) {
                           var6 = var7;
                           return var6;
                        }
                     }
                  }

                  var6 = true;
                  return var6;
               }

               var25 = var13.typeConstructor(var2);
               if (!(var2 instanceof CapturedTypeMarker)) {
                  if (!var13.isIntersection(var25)) {
                     return null;
                  }

                  label149: {
                     var17 = (Iterable)var13.supertypes(var25);
                     if (!(var17 instanceof Collection) || !((Collection)var17).isEmpty()) {
                        Iterator var18 = var17.iterator();

                        while(var18.hasNext()) {
                           if (!((KotlinTypeMarker)var18.next() instanceof CapturedTypeMarker)) {
                              break label149;
                           }
                        }
                     }

                     var4 = true;
                  }

                  if (!var4) {
                     return null;
                  }
               }

               TypeParameterMarker var16 = INSTANCE.getTypeParameterForArgumentInBaseIfItEqualToTarget(var1.getTypeSystemContext(), var14, var11);
               if (var16 != null && var13.hasRecursiveBounds(var16, var13.typeConstructor(var3))) {
                  return var12;
               }

               return null;
            }

            return var1.isStubTypeEqualsToAnything();
         }
      }

      if (var1.isErrorTypeEqualsToAnything()) {
         return var12;
      } else {
         return var13.isMarkedNullable(var2) && !var13.isMarkedNullable(var3) ? false : AbstractStrictEqualityTypeChecker.INSTANCE.strictEqualTypes(var13, (KotlinTypeMarker)var13.withNullability(var2, false), (KotlinTypeMarker)var13.withNullability(var3, false));
      }
   }

   private final List<SimpleTypeMarker> collectAllSupertypesWithGivenTypeConstructor(TypeCheckerState var1, SimpleTypeMarker var2, TypeConstructorMarker var3) {
      SimpleTypeMarker var4 = var2;
      TypeSystemContext var7 = var1.getTypeSystemContext();
      List var13 = var7.fastCorrespondingSupertypes(var2, var3);
      if (var13 != null) {
         return var13;
      } else if (!var7.isClassTypeConstructor(var3) && var7.isClassType(var4)) {
         return CollectionsKt.emptyList();
      } else if (var7.isCommonFinalClassConstructor(var3)) {
         List var14;
         if (var7.areEqualTypeConstructors(var7.typeConstructor(var4), var3)) {
            SimpleTypeMarker var12 = var7.captureFromArguments(var4, CaptureStatus.FOR_SUBTYPING);
            if (var12 == null) {
               var12 = var4;
            }

            var14 = CollectionsKt.listOf(var12);
         } else {
            var14 = CollectionsKt.emptyList();
         }

         return var14;
      } else {
         List var9 = (List)(new SmartList());
         var1.initialize();
         ArrayDeque var10 = var1.getSupertypesDeque();
         Intrinsics.checkNotNull(var10);
         Set var8 = var1.getSupertypesSet();
         Intrinsics.checkNotNull(var8);
         var10.push(var4);

         while(true) {
            SimpleTypeMarker var5;
            TypeCheckerState.SupertypesPolicy var15;
            do {
               do {
                  if (!(((Collection)var10).isEmpty() ^ true)) {
                     var1.clear();
                     return var9;
                  }

                  if (var8.size() > 1000) {
                     StringBuilder var11 = new StringBuilder();
                     var11.append("Too many supertypes for type: ");
                     var11.append(var4);
                     var11.append(". Supertypes = ");
                     var11.append(CollectionsKt.joinToString$default((Iterable)var8, (CharSequence)null, (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 63, (Object)null));
                     throw new IllegalStateException(var11.toString().toString());
                  }

                  var5 = (SimpleTypeMarker)var10.pop();
                  Intrinsics.checkNotNullExpressionValue(var5, "current");
               } while(!var8.add(var5));

               SimpleTypeMarker var6 = var7.captureFromArguments(var5, CaptureStatus.FOR_SUBTYPING);
               var2 = var6;
               if (var6 == null) {
                  var2 = var5;
               }

               if (var7.areEqualTypeConstructors(var7.typeConstructor(var2), var3)) {
                  var9.add(var2);
                  var15 = (TypeCheckerState.SupertypesPolicy)TypeCheckerState.SupertypesPolicy.None.INSTANCE;
               } else if (var7.argumentsCount((KotlinTypeMarker)var2) == 0) {
                  var15 = (TypeCheckerState.SupertypesPolicy)TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
               } else {
                  var15 = var1.getTypeSystemContext().substitutionSupertypePolicy(var2);
               }

               if (!(Intrinsics.areEqual(var15, TypeCheckerState.SupertypesPolicy.None.INSTANCE) ^ true)) {
                  var15 = null;
               }
            } while(var15 == null);

            TypeSystemContext var17 = var1.getTypeSystemContext();
            Iterator var16 = var17.supertypes(var17.typeConstructor(var5)).iterator();

            while(var16.hasNext()) {
               var10.add(var15.transformType(var1, (KotlinTypeMarker)var16.next()));
            }
         }
      }
   }

   private final List<SimpleTypeMarker> collectAndFilter(TypeCheckerState var1, SimpleTypeMarker var2, TypeConstructorMarker var3) {
      return this.selectOnlyPureKotlinSupertypes(var1, this.collectAllSupertypesWithGivenTypeConstructor(var1, var2, var3));
   }

   private final boolean completeIsSubTypeOf(TypeCheckerState var1, KotlinTypeMarker var2, KotlinTypeMarker var3, boolean var4) {
      TypeSystemContext var6 = var1.getTypeSystemContext();
      var2 = var1.prepareType(var1.refineType(var2));
      KotlinTypeMarker var7 = var1.prepareType(var1.refineType(var3));
      AbstractTypeChecker var9 = INSTANCE;
      Boolean var8 = var9.checkSubtypeForSpecialCases(var1, var6.lowerBoundIfFlexible(var2), var6.upperBoundIfFlexible(var7));
      if (var8 != null) {
         boolean var5 = var8;
         var1.addSubtypeConstraint(var2, var7, var4);
         return var5;
      } else {
         var8 = var1.addSubtypeConstraint(var2, var7, var4);
         return var8 != null ? var8 : var9.isSubtypeOfForSingleClassifierType(var1, var6.lowerBoundIfFlexible(var2), var6.upperBoundIfFlexible(var7));
      }
   }

   private final TypeParameterMarker getTypeParameterForArgumentInBaseIfItEqualToTarget(TypeSystemContext var1, KotlinTypeMarker var2, KotlinTypeMarker var3) {
      int var6 = var1.argumentsCount(var2);
      int var4 = 0;

      while(true) {
         TypeArgumentMarker var8 = null;
         if (var4 >= var6) {
            return null;
         }

         TypeArgumentMarker var9 = var1.getArgument(var2, var4);
         boolean var7 = var1.isStarProjection(var9);
         boolean var5 = true;
         if (var7 ^ true) {
            var8 = var9;
         }

         if (var8 != null) {
            KotlinTypeMarker var10 = var1.getType(var8);
            if (var10 != null) {
               if (!var1.isCapturedType((KotlinTypeMarker)var1.lowerBoundIfFlexible(var10)) || !var1.isCapturedType((KotlinTypeMarker)var1.lowerBoundIfFlexible(var3))) {
                  var5 = false;
               }

               if (Intrinsics.areEqual(var10, var3) || var5 && Intrinsics.areEqual(var1.typeConstructor(var10), var1.typeConstructor(var3))) {
                  return var1.getParameter(var1.typeConstructor(var2), var4);
               }

               TypeParameterMarker var11 = this.getTypeParameterForArgumentInBaseIfItEqualToTarget(var1, var10, var3);
               if (var11 != null) {
                  return var11;
               }
            }
         }

         ++var4;
      }
   }

   private final boolean hasNothingSupertype(TypeCheckerState var1, SimpleTypeMarker var2) {
      TypeSystemContext var6 = var1.getTypeSystemContext();
      TypeConstructorMarker var5 = var6.typeConstructor(var2);
      if (var6.isClassTypeConstructor(var5)) {
         return var6.isNothingConstructor(var5);
      } else {
         boolean var4 = var6.isNothingConstructor(var6.typeConstructor(var2));
         boolean var3 = true;
         if (!var4) {
            var1.initialize();
            ArrayDeque var8 = var1.getSupertypesDeque();
            Intrinsics.checkNotNull(var8);
            Set var7 = var1.getSupertypesSet();
            Intrinsics.checkNotNull(var7);
            var8.push(var2);

            while(((Collection)var8).isEmpty() ^ true) {
               if (var7.size() > 1000) {
                  StringBuilder var11 = new StringBuilder();
                  var11.append("Too many supertypes for type: ");
                  var11.append(var2);
                  var11.append(". Supertypes = ");
                  var11.append(CollectionsKt.joinToString$default((Iterable)var7, (CharSequence)null, (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 63, (Object)null));
                  throw new IllegalStateException(var11.toString().toString());
               }

               SimpleTypeMarker var9 = (SimpleTypeMarker)var8.pop();
               Intrinsics.checkNotNullExpressionValue(var9, "current");
               if (var7.add(var9)) {
                  TypeCheckerState.SupertypesPolicy var12;
                  if (var6.isClassType(var9)) {
                     var12 = (TypeCheckerState.SupertypesPolicy)TypeCheckerState.SupertypesPolicy.None.INSTANCE;
                  } else {
                     var12 = (TypeCheckerState.SupertypesPolicy)TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
                  }

                  if (!(Intrinsics.areEqual(var12, TypeCheckerState.SupertypesPolicy.None.INSTANCE) ^ true)) {
                     var12 = null;
                  }

                  if (var12 != null) {
                     TypeSystemContext var10 = var1.getTypeSystemContext();
                     Iterator var13 = var10.supertypes(var10.typeConstructor(var9)).iterator();

                     while(var13.hasNext()) {
                        var9 = var12.transformType(var1, (KotlinTypeMarker)var13.next());
                        if (var6.isNothingConstructor(var6.typeConstructor(var9))) {
                           var1.clear();
                           return var3;
                        }

                        var8.add(var9);
                     }
                  }
               }
            }

            var1.clear();
            var3 = false;
         }

         return var3;
      }
   }

   private final boolean isCommonDenotableType(TypeSystemContext var1, KotlinTypeMarker var2) {
      boolean var3;
      if (var1.isDenotable(var1.typeConstructor(var2)) && !var1.isDynamic(var2) && !var1.isDefinitelyNotNullType(var2) && !var1.isNotNullTypeParameter(var2) && Intrinsics.areEqual(var1.typeConstructor(var1.lowerBoundIfFlexible(var2)), var1.typeConstructor(var1.upperBoundIfFlexible(var2)))) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private final boolean isStubTypeSubtypeOfAnother(TypeSystemContext var1, SimpleTypeMarker var2, SimpleTypeMarker var3) {
      SimpleTypeMarker var5;
      SimpleTypeMarker var7;
      label35: {
         DefinitelyNotNullTypeMarker var4 = var1.asDefinitelyNotNullType(var2);
         if (var4 != null) {
            var5 = var1.original(var4);
            var7 = var5;
            if (var5 != null) {
               break label35;
            }
         }

         var7 = var2;
      }

      label30: {
         DefinitelyNotNullTypeMarker var8 = var1.asDefinitelyNotNullType(var3);
         if (var8 != null) {
            SimpleTypeMarker var6 = var1.original(var8);
            var5 = var6;
            if (var6 != null) {
               break label30;
            }
         }

         var5 = var3;
      }

      if (var1.typeConstructor(var7) != var1.typeConstructor(var5)) {
         return false;
      } else if (!var1.isDefinitelyNotNullType((KotlinTypeMarker)var2) && var1.isDefinitelyNotNullType((KotlinTypeMarker)var3)) {
         return false;
      } else {
         return !var1.isMarkedNullable(var2) || var1.isMarkedNullable(var3);
      }
   }

   // $FF: synthetic method
   public static boolean isSubtypeOf$default(AbstractTypeChecker var0, TypeCheckerState var1, KotlinTypeMarker var2, KotlinTypeMarker var3, boolean var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = false;
      }

      return var0.isSubtypeOf(var1, var2, var3, var4);
   }

   private final boolean isSubtypeOfForSingleClassifierType(TypeCheckerState var1, SimpleTypeMarker var2, SimpleTypeMarker var3) {
      TypeSystemContext var11 = var1.getTypeSystemContext();
      if (RUN_SLOW_ASSERTIONS) {
         if (!var11.isSingleClassifierType(var2) && !var11.isIntersection(var11.typeConstructor(var2))) {
            var1.isAllowedTypeVariable((KotlinTypeMarker)var2);
         }

         if (!var11.isSingleClassifierType(var3)) {
            var1.isAllowedTypeVariable((KotlinTypeMarker)var3);
         }
      }

      if (!AbstractNullabilityChecker.INSTANCE.isPossibleSubtype(var1, var2, var3)) {
         return false;
      } else {
         AbstractTypeChecker var9 = INSTANCE;
         KotlinTypeMarker var12 = (KotlinTypeMarker)var2;
         SimpleTypeMarker var13 = var11.lowerBoundIfFlexible(var12);
         KotlinTypeMarker var10 = (KotlinTypeMarker)var3;
         Boolean var26 = var9.checkSubtypeForIntegerLiteralType(var1, var13, var11.upperBoundIfFlexible(var10));
         if (var26 != null) {
            boolean var8 = var26;
            TypeCheckerState.addSubtypeConstraint$default(var1, var12, var10, false, 4, (Object)null);
            return var8;
         } else {
            TypeConstructorMarker var25 = var11.typeConstructor(var3);
            if (var11.areEqualTypeConstructors(var11.typeConstructor(var2), var25) && var11.parametersCount(var25) == 0) {
               return true;
            } else if (var11.isAnyConstructor(var11.typeConstructor(var3))) {
               return true;
            } else {
               Iterable var19 = (Iterable)var9.findCorrespondingSupertypes(var1, var2, var25);
               Collection var27 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var19, 10)));

               SimpleTypeMarker var20;
               for(Iterator var14 = var19.iterator(); var14.hasNext(); var27.add(var20)) {
                  var20 = (SimpleTypeMarker)var14.next();
                  SimpleTypeMarker var21 = var11.asSimpleType(var1.prepareType((KotlinTypeMarker)var20));
                  if (var21 != null) {
                     var20 = var21;
                  }
               }

               List var22 = (List)var27;
               int var4 = var22.size();
               if (var4 == 0) {
                  return INSTANCE.hasNothingSupertype(var1, var2);
               } else if (var4 == 1) {
                  return INSTANCE.isSubtypeForSameConstructor(var1, var11.asArgumentList((SimpleTypeMarker)CollectionsKt.first(var22)), var3);
               } else {
                  ArgumentList var15 = new ArgumentList(var11.parametersCount(var25));
                  int var7 = var11.parametersCount(var25);
                  int var5 = 0;
                  boolean var18 = false;

                  label106:
                  while(true) {
                     if (var5 >= var7) {
                        if (!var18 && INSTANCE.isSubtypeForSameConstructor(var1, (TypeArgumentListMarker)var15, var3)) {
                           return true;
                        }

                        return var1.runForkingPoint((Function1)(new Function1<TypeCheckerState.ForkPointContext, Unit>(var22, var1, var11, var3) {
                           final TypeCheckerState $state;
                           final SimpleTypeMarker $superType;
                           final List<SimpleTypeMarker> $supertypesWithSameConstructor;
                           final TypeSystemContext $this_with;

                           {
                              this.$supertypesWithSameConstructor = var1;
                              this.$state = var2;
                              this.$this_with = var3;
                              this.$superType = var4;
                           }

                           public final void invoke(TypeCheckerState.ForkPointContext var1) {
                              Intrinsics.checkNotNullParameter(var1, "$this$runForkingPoint");
                              Iterator var2 = this.$supertypesWithSameConstructor.iterator();

                              while(var2.hasNext()) {
                                 SimpleTypeMarker var3 = (SimpleTypeMarker)var2.next();
                                 var1.fork((Function0)(new Function0<Boolean>(this.$state, this.$this_with, var3, this.$superType) {
                                    final TypeCheckerState $state;
                                    final SimpleTypeMarker $subTypeArguments;
                                    final SimpleTypeMarker $superType;
                                    final TypeSystemContext $this_with;

                                    {
                                       this.$state = var1;
                                       this.$this_with = var2;
                                       this.$subTypeArguments = var3;
                                       this.$superType = var4;
                                    }

                                    public final Boolean invoke() {
                                       return AbstractTypeChecker.INSTANCE.isSubtypeForSameConstructor(this.$state, this.$this_with.asArgumentList(this.$subTypeArguments), this.$superType);
                                    }
                                 }));
                              }

                           }
                        }));
                     }

                     if (!var18 && var11.getVariance(var11.getParameter(var25, var5)) == TypeVariance.OUT) {
                        var18 = false;
                     } else {
                        var18 = true;
                     }

                     if (!var18) {
                        var19 = (Iterable)var22;
                        Collection var28 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var19, 10)));
                        Iterator var16 = var19.iterator();

                        while(var16.hasNext()) {
                           var13 = (SimpleTypeMarker)var16.next();
                           TypeArgumentMarker var23 = var11.getArgumentOrNull(var13, var5);
                           if (var23 == null) {
                              break label106;
                           }

                           boolean var6;
                           if (var11.getVariance(var23) == TypeVariance.INV) {
                              var6 = true;
                           } else {
                              var6 = false;
                           }

                           if (!var6) {
                              var23 = null;
                           }

                           if (var23 == null) {
                              break label106;
                           }

                           KotlinTypeMarker var24 = var11.getType(var23);
                           if (var24 == null) {
                              break label106;
                           }

                           var28.add(var24);
                        }

                        var15.add(var11.asTypeArgument(var11.intersectTypes((List)var28)));
                     }

                     ++var5;
                  }

                  StringBuilder var17 = new StringBuilder();
                  var17.append("Incorrect type: ");
                  var17.append(var13);
                  var17.append(", subType: ");
                  var17.append(var2);
                  var17.append(", superType: ");
                  var17.append(var3);
                  throw new IllegalStateException(var17.toString().toString());
               }
            }
         }
      }
   }

   private final boolean isTypeVariableAgainstStarProjectionForSelfType(TypeSystemContext var1, KotlinTypeMarker var2, KotlinTypeMarker var3, TypeConstructorMarker var4) {
      SimpleTypeMarker var8 = var1.asSimpleType(var2);
      boolean var7 = var8 instanceof CapturedTypeMarker;
      boolean var6 = false;
      boolean var5 = var6;
      if (var7) {
         CapturedTypeMarker var9 = (CapturedTypeMarker)var8;
         var5 = var6;
         if (!var1.isOldCapturedType(var9)) {
            if (!var1.isStarProjection(var1.projection(var1.typeConstructor(var9)))) {
               var5 = var6;
            } else {
               if (var1.captureStatus(var9) != CaptureStatus.FOR_SUBTYPING) {
                  return false;
               }

               TypeConstructorMarker var10 = var1.typeConstructor(var3);
               TypeVariableTypeConstructorMarker var11;
               if (var10 instanceof TypeVariableTypeConstructorMarker) {
                  var11 = (TypeVariableTypeConstructorMarker)var10;
               } else {
                  var11 = null;
               }

               if (var11 == null) {
                  return false;
               }

               TypeParameterMarker var12 = var1.getTypeParameter(var11);
               var5 = var6;
               if (var12 != null) {
                  var5 = var6;
                  if (var1.hasRecursiveBounds(var12, var4)) {
                     var5 = true;
                  }
               }
            }
         }
      }

      return var5;
   }

   private final List<SimpleTypeMarker> selectOnlyPureKotlinSupertypes(TypeCheckerState var1, List<? extends SimpleTypeMarker> var2) {
      TypeSystemContext var12 = var1.getTypeSystemContext();
      if (var2.size() < 2) {
         return var2;
      } else {
         Iterable var9 = (Iterable)var2;
         Collection var8 = (Collection)(new ArrayList());
         Iterator var11 = var9.iterator();

         while(true) {
            boolean var7 = var11.hasNext();
            boolean var5 = true;
            if (!var7) {
               List var13 = (List)var8;
               if (((Collection)var13).isEmpty() ^ true) {
                  var2 = var13;
               }

               return var2;
            }

            Object var10 = var11.next();
            TypeArgumentListMarker var14 = var12.asArgumentList((SimpleTypeMarker)var10);
            int var6 = var12.size(var14);
            int var3 = 0;

            boolean var4;
            while(true) {
               var4 = var5;
               if (var3 >= var6) {
                  break;
               }

               if (var12.asFlexibleType(var12.getType(var12.get(var14, var3))) == null) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (!var4) {
                  var4 = false;
                  break;
               }

               ++var3;
            }

            if (var4) {
               var8.add(var10);
            }
         }
      }
   }

   public final TypeVariance effectiveVariance(TypeVariance var1, TypeVariance var2) {
      Intrinsics.checkNotNullParameter(var1, "declared");
      Intrinsics.checkNotNullParameter(var2, "useSite");
      if (var1 == TypeVariance.INV) {
         return var2;
      } else if (var2 == TypeVariance.INV) {
         return var1;
      } else {
         return var1 == var2 ? var1 : null;
      }
   }

   public final boolean equalTypes(TypeCheckerState var1, KotlinTypeMarker var2, KotlinTypeMarker var3) {
      Intrinsics.checkNotNullParameter(var1, "state");
      Intrinsics.checkNotNullParameter(var2, "a");
      Intrinsics.checkNotNullParameter(var3, "b");
      TypeSystemContext var6 = var1.getTypeSystemContext();
      boolean var4 = true;
      boolean var5 = true;
      if (var2 == var3) {
         return true;
      } else {
         AbstractTypeChecker var8 = INSTANCE;
         if (var8.isCommonDenotableType(var6, var2) && var8.isCommonDenotableType(var6, var3)) {
            KotlinTypeMarker var7 = var1.prepareType(var1.refineType(var2));
            KotlinTypeMarker var10 = var1.prepareType(var1.refineType(var3));
            SimpleTypeMarker var9 = var6.lowerBoundIfFlexible(var7);
            if (!var6.areEqualTypeConstructors(var6.typeConstructor(var7), var6.typeConstructor(var10))) {
               return false;
            }

            if (var6.argumentsCount((KotlinTypeMarker)var9) == 0) {
               var4 = var5;
               if (!var6.hasFlexibleNullability(var7)) {
                  if (var6.hasFlexibleNullability(var10)) {
                     var4 = var5;
                  } else if (var6.isMarkedNullable(var9) == var6.isMarkedNullable(var6.lowerBoundIfFlexible(var10))) {
                     var4 = var5;
                  } else {
                     var4 = false;
                  }
               }

               return var4;
            }
         }

         if (!isSubtypeOf$default(var8, var1, var2, var3, false, 8, (Object)null) || !isSubtypeOf$default(var8, var1, var3, var2, false, 8, (Object)null)) {
            var4 = false;
         }

         return var4;
      }
   }

   public final List<SimpleTypeMarker> findCorrespondingSupertypes(TypeCheckerState var1, SimpleTypeMarker var2, TypeConstructorMarker var3) {
      Intrinsics.checkNotNullParameter(var1, "state");
      Intrinsics.checkNotNullParameter(var2, "subType");
      Intrinsics.checkNotNullParameter(var3, "superConstructor");
      TypeSystemContext var7 = var1.getTypeSystemContext();
      if (var7.isClassType(var2)) {
         return INSTANCE.collectAndFilter(var1, var2, var3);
      } else if (!var7.isClassTypeConstructor(var3) && !var7.isIntegerLiteralTypeConstructor(var3)) {
         return INSTANCE.collectAllSupertypesWithGivenTypeConstructor(var1, var2, var3);
      } else {
         SmartList var8 = new SmartList();
         var1.initialize();
         ArrayDeque var6 = var1.getSupertypesDeque();
         Intrinsics.checkNotNull(var6);
         Set var5 = var1.getSupertypesSet();
         Intrinsics.checkNotNull(var5);
         var6.push(var2);

         while(((Collection)var6).isEmpty() ^ true) {
            if (var5.size() > 1000) {
               StringBuilder var11 = new StringBuilder();
               var11.append("Too many supertypes for type: ");
               var11.append(var2);
               var11.append(". Supertypes = ");
               var11.append(CollectionsKt.joinToString$default((Iterable)var5, (CharSequence)null, (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 63, (Object)null));
               throw new IllegalStateException(var11.toString().toString());
            }

            SimpleTypeMarker var9 = (SimpleTypeMarker)var6.pop();
            Intrinsics.checkNotNullExpressionValue(var9, "current");
            if (var5.add(var9)) {
               TypeCheckerState.SupertypesPolicy var4;
               if (var7.isClassType(var9)) {
                  var8.add(var9);
                  var4 = (TypeCheckerState.SupertypesPolicy)TypeCheckerState.SupertypesPolicy.None.INSTANCE;
               } else {
                  var4 = (TypeCheckerState.SupertypesPolicy)TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
               }

               if (!(Intrinsics.areEqual(var4, TypeCheckerState.SupertypesPolicy.None.INSTANCE) ^ true)) {
                  var4 = null;
               }

               if (var4 != null) {
                  TypeSystemContext var10 = var1.getTypeSystemContext();
                  Iterator var17 = var10.supertypes(var10.typeConstructor(var9)).iterator();

                  while(var17.hasNext()) {
                     var6.add(var4.transformType(var1, (KotlinTypeMarker)var17.next()));
                  }
               }
            }
         }

         var1.clear();
         Iterable var14 = (Iterable)var8;
         Collection var12 = (Collection)(new ArrayList());
         Iterator var13 = var14.iterator();

         while(var13.hasNext()) {
            SimpleTypeMarker var15 = (SimpleTypeMarker)var13.next();
            AbstractTypeChecker var16 = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(var15, "it");
            CollectionsKt.addAll(var12, (Iterable)var16.collectAndFilter(var1, var15, var3));
         }

         return (List)var12;
      }
   }

   public final boolean isSubtypeForSameConstructor(TypeCheckerState var1, TypeArgumentListMarker var2, SimpleTypeMarker var3) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "capturedSubArguments");
      Intrinsics.checkNotNullParameter(var3, "superType");
      TypeSystemContext var9 = var1.getTypeSystemContext();
      TypeConstructorMarker var8 = var9.typeConstructor(var3);
      int var4 = var9.size(var2);
      int var6 = var9.parametersCount(var8);
      if (var4 == var6) {
         KotlinTypeMarker var10 = (KotlinTypeMarker)var3;
         if (var4 == var9.argumentsCount(var10)) {
            for(var4 = 0; var4 < var6; ++var4) {
               TypeArgumentMarker var12 = var9.getArgument(var10, var4);
               if (!var9.isStarProjection(var12)) {
                  KotlinTypeMarker var15 = var9.getType(var12);
                  TypeArgumentMarker var13 = var9.get(var2, var4);
                  var9.getVariance(var13);
                  TypeVariance var11 = TypeVariance.INV;
                  KotlinTypeMarker var17 = var9.getType(var13);
                  AbstractTypeChecker var19 = INSTANCE;
                  TypeVariance var18 = var19.effectiveVariance(var9.getVariance(var9.getParameter(var8, var4)), var9.getVariance(var12));
                  if (var18 == null) {
                     return var1.isErrorTypeEqualsToAnything();
                  }

                  boolean var5;
                  if (var18 != TypeVariance.INV || !var19.isTypeVariableAgainstStarProjectionForSelfType(var9, var17, var15, var8) && !var19.isTypeVariableAgainstStarProjectionForSelfType(var9, var15, var17, var8)) {
                     var5 = false;
                  } else {
                     var5 = true;
                  }

                  if (!var5) {
                     if (TypeCheckerState.access$getArgumentsDepth(var1) > 100) {
                        StringBuilder var14 = new StringBuilder();
                        var14.append("Arguments depth is too high. Some related argument: ");
                        var14.append(var17);
                        throw new IllegalStateException(var14.toString().toString());
                     }

                     TypeCheckerState.access$setArgumentsDepth(var1, TypeCheckerState.access$getArgumentsDepth(var1) + 1);
                     int var16 = AbstractTypeChecker.WhenMappings.$EnumSwitchMapping$0[var18.ordinal()];
                     boolean var7;
                     if (var16 != 1) {
                        if (var16 != 2) {
                           if (var16 != 3) {
                              throw new NoWhenBranchMatchedException();
                           }

                           var7 = isSubtypeOf$default(var19, var1, var15, var17, false, 8, (Object)null);
                        } else {
                           var7 = isSubtypeOf$default(var19, var1, var17, var15, false, 8, (Object)null);
                        }
                     } else {
                        var7 = var19.equalTypes(var1, var17, var15);
                     }

                     TypeCheckerState.access$setArgumentsDepth(var1, TypeCheckerState.access$getArgumentsDepth(var1) - 1);
                     if (!var7) {
                        return false;
                     }
                  }
               }
            }

            return true;
         }
      }

      return false;
   }

   public final boolean isSubtypeOf(TypeCheckerState var1, KotlinTypeMarker var2, KotlinTypeMarker var3) {
      Intrinsics.checkNotNullParameter(var1, "state");
      Intrinsics.checkNotNullParameter(var2, "subType");
      Intrinsics.checkNotNullParameter(var3, "superType");
      return isSubtypeOf$default(this, var1, var2, var3, false, 8, (Object)null);
   }

   public final boolean isSubtypeOf(TypeCheckerState var1, KotlinTypeMarker var2, KotlinTypeMarker var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "state");
      Intrinsics.checkNotNullParameter(var2, "subType");
      Intrinsics.checkNotNullParameter(var3, "superType");
      if (var2 == var3) {
         return true;
      } else {
         return !var1.customIsSubtypeOf(var2, var3) ? false : this.completeIsSubTypeOf(var1, var2, var3, var4);
      }
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;

      static {
         int[] var0 = new int[TypeVariance.values().length];
         var0[TypeVariance.INV.ordinal()] = 1;
         var0[TypeVariance.OUT.ordinal()] = 2;
         var0[TypeVariance.IN.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
         var0 = new int[TypeCheckerState.LowerCapturedTypePolicy.values().length];
         var0[TypeCheckerState.LowerCapturedTypePolicy.CHECK_ONLY_LOWER.ordinal()] = 1;
         var0[TypeCheckerState.LowerCapturedTypePolicy.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
         var0[TypeCheckerState.LowerCapturedTypePolicy.SKIP_LOWER.ordinal()] = 3;
         $EnumSwitchMapping$1 = var0;
      }
   }
}
