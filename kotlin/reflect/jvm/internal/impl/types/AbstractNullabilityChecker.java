package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.model.CapturedTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;

public final class AbstractNullabilityChecker {
   public static final AbstractNullabilityChecker INSTANCE = new AbstractNullabilityChecker();

   private AbstractNullabilityChecker() {
   }

   private final boolean isApplicableAsEndNode(TypeCheckerState var1, SimpleTypeMarker var2, TypeConstructorMarker var3) {
      TypeSystemContext var4 = var1.getTypeSystemContext();
      if (var4.isNothing((KotlinTypeMarker)var2)) {
         return true;
      } else if (var4.isMarkedNullable(var2)) {
         return false;
      } else {
         return var1.isStubTypeEqualsToAnything() && var4.isStubType(var2) ? true : var4.areEqualTypeConstructors(var4.typeConstructor(var2), var3);
      }
   }

   private final boolean runIsPossibleSubtype(TypeCheckerState var1, SimpleTypeMarker var2, SimpleTypeMarker var3) {
      TypeSystemContext var4 = var1.getTypeSystemContext();
      if (AbstractTypeChecker.RUN_SLOW_ASSERTIONS) {
         if (!var4.isSingleClassifierType(var2) && !var4.isIntersection(var4.typeConstructor(var2))) {
            var1.isAllowedTypeVariable((KotlinTypeMarker)var2);
         }

         if (!var4.isSingleClassifierType(var3)) {
            var1.isAllowedTypeVariable((KotlinTypeMarker)var3);
         }
      }

      if (var4.isMarkedNullable(var3)) {
         return true;
      } else {
         KotlinTypeMarker var5 = (KotlinTypeMarker)var2;
         if (!var4.isDefinitelyNotNullType(var5) && !var4.isNotNullTypeParameter(var5)) {
            if (var2 instanceof CapturedTypeMarker && var4.isProjectionNotNull((CapturedTypeMarker)var2)) {
               return true;
            } else {
               AbstractNullabilityChecker var6 = INSTANCE;
               if (var6.hasNotNullSupertype(var1, var2, (TypeCheckerState.SupertypesPolicy)TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE)) {
                  return true;
               } else if (var4.isDefinitelyNotNullType((KotlinTypeMarker)var3)) {
                  return false;
               } else if (var6.hasNotNullSupertype(var1, var3, (TypeCheckerState.SupertypesPolicy)TypeCheckerState.SupertypesPolicy.UpperIfFlexible.INSTANCE)) {
                  return false;
               } else {
                  return var4.isClassType(var2) ? false : var6.hasPathByNotMarkedNullableNodes(var1, var2, var4.typeConstructor(var3));
               }
            }
         } else {
            return true;
         }
      }
   }

   public final boolean hasNotNullSupertype(TypeCheckerState var1, SimpleTypeMarker var2, TypeCheckerState.SupertypesPolicy var3) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "type");
      Intrinsics.checkNotNullParameter(var3, "supertypesPolicy");
      TypeSystemContext var9 = var1.getTypeSystemContext();
      boolean var6 = var9.isClassType(var2);
      boolean var5 = false;
      boolean var4;
      if ((!var6 || var9.isMarkedNullable(var2)) && !var9.isDefinitelyNotNullType((KotlinTypeMarker)var2)) {
         var4 = false;
      } else {
         var4 = true;
      }

      if (!var4) {
         label96: {
            var1.initialize();
            ArrayDeque var10 = var1.getSupertypesDeque();
            Intrinsics.checkNotNull(var10);
            Set var8 = var1.getSupertypesSet();
            Intrinsics.checkNotNull(var8);
            var10.push(var2);

            while(((Collection)var10).isEmpty() ^ true) {
               if (var8.size() > 1000) {
                  StringBuilder var13 = new StringBuilder();
                  var13.append("Too many supertypes for type: ");
                  var13.append(var2);
                  var13.append(". Supertypes = ");
                  var13.append(CollectionsKt.joinToString$default((Iterable)var8, (CharSequence)null, (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 63, (Object)null));
                  throw new IllegalStateException(var13.toString().toString());
               }

               SimpleTypeMarker var11 = (SimpleTypeMarker)var10.pop();
               Intrinsics.checkNotNullExpressionValue(var11, "current");
               if (var8.add(var11)) {
                  TypeCheckerState.SupertypesPolicy var7;
                  if (var9.isMarkedNullable(var11)) {
                     var7 = (TypeCheckerState.SupertypesPolicy)TypeCheckerState.SupertypesPolicy.None.INSTANCE;
                  } else {
                     var7 = var3;
                  }

                  if (!(Intrinsics.areEqual(var7, TypeCheckerState.SupertypesPolicy.None.INSTANCE) ^ true)) {
                     var7 = null;
                  }

                  if (var7 != null) {
                     TypeSystemContext var12 = var1.getTypeSystemContext();
                     Iterator var14 = var12.supertypes(var12.typeConstructor(var11)).iterator();

                     while(var14.hasNext()) {
                        var11 = var7.transformType(var1, (KotlinTypeMarker)var14.next());
                        if ((!var9.isClassType(var11) || var9.isMarkedNullable(var11)) && !var9.isDefinitelyNotNullType((KotlinTypeMarker)var11)) {
                           var4 = false;
                        } else {
                           var4 = true;
                        }

                        if (var4) {
                           var1.clear();
                           break label96;
                        }

                        var10.add(var11);
                     }
                  }
               }
            }

            var1.clear();
            return var5;
         }
      }

      var5 = true;
      return var5;
   }

   public final boolean hasPathByNotMarkedNullableNodes(TypeCheckerState var1, SimpleTypeMarker var2, TypeConstructorMarker var3) {
      Intrinsics.checkNotNullParameter(var1, "state");
      Intrinsics.checkNotNullParameter(var2, "start");
      Intrinsics.checkNotNullParameter(var3, "end");
      TypeSystemContext var9 = var1.getTypeSystemContext();
      boolean var5 = INSTANCE.isApplicableAsEndNode(var1, var2, var3);
      boolean var4 = true;
      if (!var5) {
         var1.initialize();
         ArrayDeque var8 = var1.getSupertypesDeque();
         Intrinsics.checkNotNull(var8);
         Set var7 = var1.getSupertypesSet();
         Intrinsics.checkNotNull(var7);
         var8.push(var2);

         while(((Collection)var8).isEmpty() ^ true) {
            if (var7.size() > 1000) {
               StringBuilder var12 = new StringBuilder();
               var12.append("Too many supertypes for type: ");
               var12.append(var2);
               var12.append(". Supertypes = ");
               var12.append(CollectionsKt.joinToString$default((Iterable)var7, (CharSequence)null, (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 63, (Object)null));
               throw new IllegalStateException(var12.toString().toString());
            }

            SimpleTypeMarker var10 = (SimpleTypeMarker)var8.pop();
            Intrinsics.checkNotNullExpressionValue(var10, "current");
            if (var7.add(var10)) {
               Object var6;
               if (var9.isMarkedNullable(var10)) {
                  var6 = TypeCheckerState.SupertypesPolicy.None.INSTANCE;
               } else {
                  var6 = TypeCheckerState.SupertypesPolicy.LowerIfFlexible.INSTANCE;
               }

               TypeCheckerState.SupertypesPolicy var13 = (TypeCheckerState.SupertypesPolicy)var6;
               if (!(Intrinsics.areEqual(var13, TypeCheckerState.SupertypesPolicy.None.INSTANCE) ^ true)) {
                  var13 = null;
               }

               if (var13 != null) {
                  TypeSystemContext var11 = var1.getTypeSystemContext();
                  Iterator var14 = var11.supertypes(var11.typeConstructor(var10)).iterator();

                  while(var14.hasNext()) {
                     var10 = var13.transformType(var1, (KotlinTypeMarker)var14.next());
                     if (INSTANCE.isApplicableAsEndNode(var1, var10, var3)) {
                        var1.clear();
                        return var4;
                     }

                     var8.add(var10);
                  }
               }
            }
         }

         var1.clear();
         var4 = false;
      }

      return var4;
   }

   public final boolean isPossibleSubtype(TypeCheckerState var1, SimpleTypeMarker var2, SimpleTypeMarker var3) {
      Intrinsics.checkNotNullParameter(var1, "state");
      Intrinsics.checkNotNullParameter(var2, "subType");
      Intrinsics.checkNotNullParameter(var3, "superType");
      return this.runIsPossibleSubtype(var1, var2, var3);
   }
}
