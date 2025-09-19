package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StubTypeForBuilderInference;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

public final class TypeIntersector {
   public static final TypeIntersector INSTANCE = new TypeIntersector();

   private TypeIntersector() {
   }

   private final Collection<SimpleType> filterTypes(Collection<? extends SimpleType> var1, Function2<? super SimpleType, ? super SimpleType, Boolean> var2) {
      ArrayList var6 = new ArrayList(var1);
      Iterator var10 = var6.iterator();
      Intrinsics.checkNotNullExpressionValue(var10, "filteredTypes.iterator()");

      while(var10.hasNext()) {
         boolean var3;
         label47: {
            SimpleType var7 = (SimpleType)var10.next();
            Iterable var8 = (Iterable)var6;
            boolean var5 = var8 instanceof Collection;
            boolean var4 = true;
            if (!var5 || !((Collection)var8).isEmpty()) {
               Iterator var11 = var8.iterator();

               while(var11.hasNext()) {
                  label29: {
                     SimpleType var9 = (SimpleType)var11.next();
                     if (var9 != var7) {
                        Intrinsics.checkNotNullExpressionValue(var9, "lower");
                        Intrinsics.checkNotNullExpressionValue(var7, "upper");
                        if ((Boolean)var2.invoke(var9, var7)) {
                           var3 = true;
                           break label29;
                        }
                     }

                     var3 = false;
                  }

                  if (var3) {
                     var3 = var4;
                     break label47;
                  }
               }
            }

            var3 = false;
         }

         if (var3) {
            var10.remove();
         }
      }

      return (Collection)var6;
   }

   private final SimpleType intersectTypesWithoutIntersectionType(Set<? extends SimpleType> var1) {
      if (var1.size() == 1) {
         return (SimpleType)CollectionsKt.single((Iterable)var1);
      } else {
         Function0 var2 = (Function0)(new Function0<String>(var1) {
            final Set<SimpleType> $inputTypes;

            {
               this.$inputTypes = var1;
            }

            public final String invoke() {
               StringBuilder var1 = new StringBuilder();
               var1.append("This collections cannot be empty! input types: ");
               var1.append(CollectionsKt.joinToString$default((Iterable)this.$inputTypes, (CharSequence)null, (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 63, (Object)null));
               return var1.toString();
            }
         });
         Collection var4 = (Collection)var1;
         Collection var5 = this.filterTypes(var4, (Function2)(new Function2<KotlinType, KotlinType, Boolean>(this) {
            public final String getName() {
               return "isStrictSupertype";
            }

            public final KDeclarationContainer getOwner() {
               return (KDeclarationContainer)Reflection.getOrCreateKotlinClass(TypeIntersector.class);
            }

            public final String getSignature() {
               return "isStrictSupertype(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
            }

            public final Boolean invoke(KotlinType var1, KotlinType var2) {
               Intrinsics.checkNotNullParameter(var1, "p0");
               Intrinsics.checkNotNullParameter(var2, "p1");
               return ((TypeIntersector)this.receiver).isStrictSupertype(var1, var2);
            }
         }));
         var5.isEmpty();
         SimpleType var3 = IntegerLiteralTypeConstructor.Companion.findIntersectionType(var5);
         if (var3 != null) {
            return var3;
         } else {
            var5 = this.filterTypes(var5, (Function2)(new Function2<KotlinType, KotlinType, Boolean>(NewKotlinTypeChecker.Companion.getDefault()) {
               public final String getName() {
                  return "equalTypes";
               }

               public final KDeclarationContainer getOwner() {
                  return (KDeclarationContainer)Reflection.getOrCreateKotlinClass(NewKotlinTypeCheckerImpl.class);
               }

               public final String getSignature() {
                  return "equalTypes(Lorg/jetbrains/kotlin/types/KotlinType;Lorg/jetbrains/kotlin/types/KotlinType;)Z";
               }

               public final Boolean invoke(KotlinType var1, KotlinType var2) {
                  Intrinsics.checkNotNullParameter(var1, "p0");
                  Intrinsics.checkNotNullParameter(var2, "p1");
                  return ((NewKotlinTypeCheckerImpl)this.receiver).equalTypes(var1, var2);
               }
            }));
            var5.isEmpty();
            return var5.size() < 2 ? (SimpleType)CollectionsKt.single((Iterable)var5) : (new IntersectionTypeConstructor(var4)).createType();
         }
      }
   }

   private final boolean isStrictSupertype(KotlinType var1, KotlinType var2) {
      NewKotlinTypeCheckerImpl var4 = NewKotlinTypeChecker.Companion.getDefault();
      boolean var3;
      if (var4.isSubtypeOf(var1, var2) && !var4.isSubtypeOf(var2, var1)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public final SimpleType intersectTypes$descriptors(List<? extends SimpleType> var1) {
      Intrinsics.checkNotNullParameter(var1, "types");
      var1.size();
      ArrayList var6 = new ArrayList();
      Iterator var5 = var1.iterator();

      while(true) {
         SimpleType var3;
         SimpleType var4;
         while(var5.hasNext()) {
            var4 = (SimpleType)var5.next();
            if (var4.getConstructor() instanceof IntersectionTypeConstructor) {
               Collection var2 = var4.getConstructor().getSupertypes();
               Intrinsics.checkNotNullExpressionValue(var2, "type.constructor.supertypes");
               Iterable var11 = (Iterable)var2;
               Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));

               SimpleType var14;
               for(Iterator var8 = var11.iterator(); var8.hasNext(); var7.add(var14)) {
                  KotlinType var13 = (KotlinType)var8.next();
                  Intrinsics.checkNotNullExpressionValue(var13, "it");
                  var3 = FlexibleTypesKt.upperIfFlexible(var13);
                  var14 = var3;
                  if (var4.isMarkedNullable()) {
                     var14 = var3.makeNullableAsSpecified(true);
                  }
               }

               var6.addAll((Collection)((List)var7));
            } else {
               var6.add(var4);
            }
         }

         Iterable var15 = (Iterable)var6;
         ResultNullability var16 = TypeIntersector.ResultNullability.START;

         for(Iterator var17 = var15.iterator(); var17.hasNext(); var16 = var16.combine((UnwrappedType)var17.next())) {
         }

         Collection var20 = (Collection)(new LinkedHashSet());

         for(Iterator var21 = var15.iterator(); var21.hasNext(); var20.add(var4)) {
            var3 = (SimpleType)var21.next();
            var4 = var3;
            if (var16 == TypeIntersector.ResultNullability.NOT_NULL) {
               var4 = var3;
               if (var3 instanceof NewCapturedType) {
                  var4 = (SimpleType)SpecialTypesKt.withNotNullProjection((NewCapturedType)var3);
               }

               var4 = SpecialTypesKt.makeSimpleTypeDefinitelyNotNullOrNotNull$default(var4, false, 1, (Object)null);
            }
         }

         LinkedHashSet var19 = (LinkedHashSet)var20;
         var15 = (Iterable)var1;
         Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var15, 10)));
         Iterator var18 = var15.iterator();

         while(var18.hasNext()) {
            var9.add(((SimpleType)var18.next()).getAttributes());
         }

         var18 = ((Iterable)((List)var9)).iterator();
         if (!var18.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
         }

         Object var10;
         TypeAttributes var22;
         for(var10 = var18.next(); var18.hasNext(); var10 = ((TypeAttributes)var10).intersect(var22)) {
            var22 = (TypeAttributes)var18.next();
         }

         TypeAttributes var12 = (TypeAttributes)var10;
         return this.intersectTypesWithoutIntersectionType((Set)var19).replaceAttributes(var12);
      }
   }

   private static enum ResultNullability {
      private static final ResultNullability[] $VALUES = $values();
      ACCEPT_NULL,
      NOT_NULL,
      START,
      UNKNOWN;

      // $FF: synthetic method
      private static final ResultNullability[] $values() {
         return new ResultNullability[]{START, ACCEPT_NULL, UNKNOWN, NOT_NULL};
      }

      private ResultNullability() {
      }

      // $FF: synthetic method
      public ResultNullability(DefaultConstructorMarker var3) {
         this();
      }

      public abstract ResultNullability combine(UnwrappedType var1);

      protected final ResultNullability getResultNullability(UnwrappedType var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         ResultNullability var2;
         if (var1.isMarkedNullable()) {
            var2 = ACCEPT_NULL;
         } else if (var1 instanceof DefinitelyNotNullType && ((DefinitelyNotNullType)var1).getOriginal() instanceof StubTypeForBuilderInference) {
            var2 = NOT_NULL;
         } else if (var1 instanceof StubTypeForBuilderInference) {
            var2 = UNKNOWN;
         } else if (NullabilityChecker.INSTANCE.isSubtypeOfAny(var1)) {
            var2 = NOT_NULL;
         } else {
            var2 = UNKNOWN;
         }

         return var2;
      }

      static final class ACCEPT_NULL extends ResultNullability {
         ACCEPT_NULL(String var1, int var2) {
            super((DefaultConstructorMarker)null);
         }

         public ResultNullability combine(UnwrappedType var1) {
            Intrinsics.checkNotNullParameter(var1, "nextType");
            return this.getResultNullability(var1);
         }
      }

      static final class NOT_NULL extends ResultNullability {
         NOT_NULL(String var1, int var2) {
            super((DefaultConstructorMarker)null);
         }

         public NOT_NULL combine(UnwrappedType var1) {
            Intrinsics.checkNotNullParameter(var1, "nextType");
            return this;
         }
      }

      static final class START extends ResultNullability {
         START(String var1, int var2) {
            super((DefaultConstructorMarker)null);
         }

         public ResultNullability combine(UnwrappedType var1) {
            Intrinsics.checkNotNullParameter(var1, "nextType");
            return this.getResultNullability(var1);
         }
      }

      static final class UNKNOWN extends ResultNullability {
         UNKNOWN(String var1, int var2) {
            super((DefaultConstructorMarker)null);
         }

         public ResultNullability combine(UnwrappedType var1) {
            Intrinsics.checkNotNullParameter(var1, "nextType");
            ResultNullability var2 = this.getResultNullability(var1);
            ResultNullability var3 = var2;
            if (var2 == TypeIntersector.ResultNullability.ACCEPT_NULL) {
               var3 = (ResultNullability)this;
            }

            return var3;
         }
      }
   }
}
