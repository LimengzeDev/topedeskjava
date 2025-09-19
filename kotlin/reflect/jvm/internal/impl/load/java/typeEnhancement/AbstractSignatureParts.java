package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractAnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationQualifierApplicabilityType;
import kotlin.reflect.jvm.internal.impl.load.java.JavaDefaultQualifiers;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeQualifiersByElementType;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.types.model.FlexibleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.RawTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.reflect.jvm.internal.impl.types.model.TypeVariance;

public abstract class AbstractSignatureParts<TAnnotation> {
   private final JavaTypeQualifiersByElementType extractAndMergeDefaultQualifiers(KotlinTypeMarker var1, JavaTypeQualifiersByElementType var2) {
      return this.getAnnotationTypeQualifierResolver().extractAndMergeDefaultQualifiers(var2, this.getAnnotations(var1));
   }

   private final JavaTypeQualifiers extractQualifiers(KotlinTypeMarker var1) {
      NullabilityQualifier var6 = this.getNullabilityQualifier(var1);
      MutabilityQualifier var5 = null;
      NullabilityQualifier var8;
      if (var6 == null) {
         KotlinTypeMarker var4 = this.getEnhancedForWarnings(var1);
         if (var4 != null) {
            var8 = this.getNullabilityQualifier(var4);
         } else {
            var8 = null;
         }
      } else {
         var8 = var6;
      }

      TypeSystemContext var7 = this.getTypeSystem();
      if (JavaToKotlinClassMap.INSTANCE.isReadOnly(this.getFqNameUnsafe((KotlinTypeMarker)var7.lowerBoundIfFlexible(var1)))) {
         var5 = MutabilityQualifier.READ_ONLY;
      } else if (JavaToKotlinClassMap.INSTANCE.isMutable(this.getFqNameUnsafe((KotlinTypeMarker)var7.upperBoundIfFlexible(var1)))) {
         var5 = MutabilityQualifier.MUTABLE;
      }

      boolean var2 = this.getTypeSystem().isDefinitelyNotNullType(var1);
      boolean var3 = false;
      if (!var2 && !this.isNotNullTypeParameterCompat(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (var8 != var6) {
         var3 = true;
      }

      return new JavaTypeQualifiers(var8, var5, var2, var3);
   }

   private final JavaTypeQualifiers extractQualifiersFromAnnotations(TypeAndDefaultQualifiers var1) {
      KotlinTypeMarker var7 = var1.getType();
      Object var11 = null;
      TypeSystemContext var8;
      TypeParameterMarker var17;
      if (var7 == null) {
         var8 = this.getTypeSystem();
         var17 = var1.getTypeParameterForArgument();
         TypeVariance var18;
         if (var17 != null) {
            var18 = var8.getVariance(var17);
         } else {
            var18 = null;
         }

         if (var18 == TypeVariance.IN) {
            return JavaTypeQualifiers.Companion.getNONE();
         }
      }

      var17 = var1.getTypeParameterForArgument();
      boolean var6 = true;
      boolean var5 = true;
      boolean var2;
      if (var17 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Iterable var21;
      label170: {
         var7 = var1.getType();
         if (var7 != null) {
            Iterable var19 = this.getAnnotations(var7);
            var21 = var19;
            if (var19 != null) {
               break label170;
            }
         }

         var21 = (Iterable)CollectionsKt.emptyList();
      }

      KotlinTypeMarker var9;
      TypeParameterMarker var20;
      label165: {
         var8 = this.getTypeSystem();
         var9 = var1.getType();
         if (var9 != null) {
            TypeConstructorMarker var22 = var8.typeConstructor(var9);
            if (var22 != null) {
               var20 = var8.getTypeParameterClassifier(var22);
               break label165;
            }
         }

         var20 = null;
      }

      boolean var3;
      if (this.getContainerApplicabilityType() == AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var2) {
         label158: {
            if (!var3 && this.getEnableImprovementsInStrictMode()) {
               var9 = var1.getType();
               boolean var4;
               if (var9 != null && this.isArrayOrPrimitiveArray(var9)) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (var4) {
                  Iterable var10 = this.getContainerAnnotations();
                  Collection var23 = (Collection)(new ArrayList());
                  Iterator var12 = var10.iterator();

                  while(var12.hasNext()) {
                     Object var26 = var12.next();
                     if (this.getAnnotationTypeQualifierResolver().isTypeUseAnnotation(var26) ^ true) {
                        var23.add(var26);
                     }
                  }

                  var21 = (Iterable)CollectionsKt.plus((Collection)((List)var23), var21);
                  break label158;
               }
            }

            var21 = (Iterable)CollectionsKt.plus(this.getContainerAnnotations(), var21);
         }
      }

      MutabilityQualifier var13 = this.getAnnotationTypeQualifierResolver().extractMutability(var21);
      NullabilityQualifierWithMigrationStatus var29 = this.getAnnotationTypeQualifierResolver().extractNullability(var21, (Function1)(new Function1<TAnnotation, Boolean>(this) {
         final AbstractSignatureParts<TAnnotation> this$0;

         {
            this.this$0 = var1;
         }

         public final Boolean invoke(TAnnotation var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$extractNullability");
            return this.this$0.getForceWarning(var1);
         }
      }));
      NullabilityQualifier var16;
      if (var29 != null) {
         var16 = var29.getQualifier();
         if (var29.getQualifier() != NullabilityQualifier.NOT_NULL || var20 == null) {
            var5 = false;
         }

         return new JavaTypeQualifiers(var16, var13, var5, var29.isForWarningOnly());
      } else {
         AnnotationQualifierApplicabilityType var31;
         if (!var2 && !var3) {
            var31 = AnnotationQualifierApplicabilityType.TYPE_USE;
         } else {
            var31 = this.getContainerApplicabilityType();
         }

         JavaTypeQualifiersByElementType var25 = var1.getDefaultQualifiers();
         JavaDefaultQualifiers var27;
         if (var25 != null) {
            var27 = var25.get(var31);
         } else {
            var27 = null;
         }

         NullabilityQualifierWithMigrationStatus var28;
         if (var20 != null) {
            var28 = this.getBoundsNullability(var20);
         } else {
            var28 = null;
         }

         label134: {
            if (var28 != null) {
               NullabilityQualifierWithMigrationStatus var32 = NullabilityQualifierWithMigrationStatus.copy$default(var28, NullabilityQualifier.NOT_NULL, false, 2, (Object)null);
               var29 = var32;
               if (var32 != null) {
                  break label134;
               }
            }

            if (var27 != null) {
               var29 = var27.getNullabilityQualifier();
            } else {
               var29 = null;
            }
         }

         NullabilityQualifier var30;
         if (var28 != null) {
            var30 = var28.getQualifier();
         } else {
            var30 = null;
         }

         label128: {
            label127: {
               if (var30 != NullabilityQualifier.NOT_NULL) {
                  if (var20 == null) {
                     break label127;
                  }

                  if (var27 != null && var27.getDefinitelyNotNull()) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (!var2) {
                     break label127;
                  }
               }

               var5 = true;
               break label128;
            }

            var5 = false;
         }

         NullabilityQualifierWithMigrationStatus var15;
         label113: {
            TypeParameterMarker var14 = var1.getTypeParameterForArgument();
            if (var14 != null) {
               NullabilityQualifierWithMigrationStatus var24 = this.getBoundsNullability(var14);
               if (var24 != null) {
                  var15 = var24;
                  if (var24.getQualifier() == NullabilityQualifier.NULLABLE) {
                     var15 = NullabilityQualifierWithMigrationStatus.copy$default(var24, NullabilityQualifier.FORCE_FLEXIBILITY, false, 2, (Object)null);
                  }
                  break label113;
               }
            }

            var15 = null;
         }

         var29 = this.mostSpecific(var15, var29);
         var16 = (NullabilityQualifier)var11;
         if (var29 != null) {
            var16 = var29.getQualifier();
         }

         if (var29 == null || !var29.isForWarningOnly()) {
            var6 = false;
         }

         return new JavaTypeQualifiers(var16, var13, var5, var6);
      }
   }

   private final <T> List<T> flattenTree(T var1, Function1<? super T, ? extends Iterable<? extends T>> var2) {
      List var3 = (List)(new ArrayList(1));
      this.flattenTree(var1, var3, var2);
      return var3;
   }

   private final <T> void flattenTree(T var1, List<T> var2, Function1<? super T, ? extends Iterable<? extends T>> var3) {
      var2.add(var1);
      Iterable var4 = (Iterable)var3.invoke(var1);
      if (var4 != null) {
         Iterator var5 = var4.iterator();

         while(var5.hasNext()) {
            this.flattenTree(var5.next(), var2, var3);
         }
      }

   }

   private final NullabilityQualifierWithMigrationStatus getBoundsNullability(TypeParameterMarker var1) {
      TypeSystemContext var5 = this.getTypeSystem();
      if (!this.isFromJava(var1)) {
         return null;
      } else {
         boolean var2;
         boolean var3;
         boolean var4;
         List var6;
         Iterator var7;
         Iterable var9;
         label146: {
            var6 = var5.getUpperBounds(var1);
            var9 = (Iterable)var6;
            var4 = var9 instanceof Collection;
            var3 = false;
            if (!var4 || !((Collection)var9).isEmpty()) {
               var7 = var9.iterator();

               while(var7.hasNext()) {
                  if (!var5.isError((KotlinTypeMarker)var7.next())) {
                     var2 = false;
                     break label146;
                  }
               }
            }

            var2 = true;
         }

         if (var2) {
            return null;
         } else {
            label147: {
               if (!var4 || !((Collection)var9).isEmpty()) {
                  var7 = var9.iterator();

                  while(var7.hasNext()) {
                     if (this.getNullabilityQualifier((KotlinTypeMarker)var7.next()) != null) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     if (var2) {
                        var2 = true;
                        break label147;
                     }
                  }
               }

               var2 = false;
            }

            List var10;
            if (var2) {
               var10 = var6;
            } else {
               label148: {
                  if (!var4 || !((Collection)var9).isEmpty()) {
                     var7 = var9.iterator();

                     while(var7.hasNext()) {
                        if (this.getEnhancedForWarnings((KotlinTypeMarker)var7.next()) != null) {
                           var2 = true;
                        } else {
                           var2 = false;
                        }

                        if (var2) {
                           var2 = true;
                           break label148;
                        }
                     }
                  }

                  var2 = false;
               }

               if (!var2) {
                  return null;
               }

               Collection var13 = (Collection)(new ArrayList());
               Iterator var8 = var9.iterator();

               while(var8.hasNext()) {
                  KotlinTypeMarker var11 = this.getEnhancedForWarnings((KotlinTypeMarker)var8.next());
                  if (var11 != null) {
                     var13.add(var11);
                  }
               }

               var10 = (List)var13;
            }

            label149: {
               Iterable var14 = (Iterable)var10;
               if (!(var14 instanceof Collection) || !((Collection)var14).isEmpty()) {
                  var7 = var14.iterator();

                  while(var7.hasNext()) {
                     if (!var5.isNullableType((KotlinTypeMarker)var7.next())) {
                        var2 = false;
                        break label149;
                     }
                  }
               }

               var2 = true;
            }

            NullabilityQualifier var12;
            if (var2) {
               var12 = NullabilityQualifier.NULLABLE;
            } else {
               var12 = NullabilityQualifier.NOT_NULL;
            }

            if (var10 != var6) {
               var3 = true;
            }

            return new NullabilityQualifierWithMigrationStatus(var12, var3);
         }
      }
   }

   private final NullabilityQualifier getNullabilityQualifier(KotlinTypeMarker var1) {
      TypeSystemContext var2 = this.getTypeSystem();
      NullabilityQualifier var3;
      if (var2.isMarkedNullable(var2.lowerBoundIfFlexible(var1))) {
         var3 = NullabilityQualifier.NULLABLE;
      } else if (!var2.isMarkedNullable(var2.upperBoundIfFlexible(var1))) {
         var3 = NullabilityQualifier.NOT_NULL;
      } else {
         var3 = null;
      }

      return var3;
   }

   private final NullabilityQualifierWithMigrationStatus mostSpecific(NullabilityQualifierWithMigrationStatus var1, NullabilityQualifierWithMigrationStatus var2) {
      if (var1 == null) {
         return var2;
      } else if (var2 == null) {
         return var1;
      } else if (var1.isForWarningOnly() && !var2.isForWarningOnly()) {
         return var2;
      } else if (!var1.isForWarningOnly() && var2.isForWarningOnly()) {
         return var1;
      } else if (var1.getQualifier().compareTo((Enum)var2.getQualifier()) < 0) {
         return var2;
      } else {
         return var1.getQualifier().compareTo((Enum)var2.getQualifier()) > 0 ? var1 : var2;
      }
   }

   private final List<TypeAndDefaultQualifiers> toIndexed(KotlinTypeMarker var1) {
      TypeSystemContext var2 = this.getTypeSystem();
      return this.flattenTree(new TypeAndDefaultQualifiers(var1, this.extractAndMergeDefaultQualifiers(var1, this.getContainerDefaultTypeQualifiers()), (TypeParameterMarker)null), (Function1)(new Function1<TypeAndDefaultQualifiers, Iterable<? extends TypeAndDefaultQualifiers>>(this, var2) {
         final TypeSystemContext $this_with;
         final AbstractSignatureParts<TAnnotation> this$0;

         {
            this.this$0 = var1;
            this.$this_with = var2;
         }

         public final Iterable<TypeAndDefaultQualifiers> invoke(TypeAndDefaultQualifiers var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            boolean var2 = this.this$0.getSkipRawTypeArguments();
            TypeSystemContext var4 = null;
            if (var2) {
               RawTypeMarker var11;
               label41: {
                  KotlinTypeMarker var3 = var1.getType();
                  if (var3 != null) {
                     FlexibleTypeMarker var10 = this.$this_with.asFlexibleType(var3);
                     if (var10 != null) {
                        var11 = this.$this_with.asRawType(var10);
                        break label41;
                     }
                  }

                  var11 = null;
               }

               if (var11 != null) {
                  return null;
               }
            }

            KotlinTypeMarker var5 = var1.getType();
            List var12 = var4;
            if (var5 != null) {
               TypeConstructorMarker var13 = this.$this_with.typeConstructor(var5);
               var12 = var4;
               if (var13 != null) {
                  List var14 = this.$this_with.getParameters(var13);
                  var12 = var4;
                  if (var14 != null) {
                     Iterable var15 = (Iterable)var14;
                     Iterable var8 = (Iterable)this.$this_with.getArguments(var1.getType());
                     var4 = this.$this_with;
                     AbstractSignatureParts var6 = this.this$0;
                     Iterator var7 = var15.iterator();
                     Iterator var16 = var8.iterator();

                     TypeAndDefaultQualifiers var19;
                     ArrayList var20;
                     for(var20 = new ArrayList(Math.min(CollectionsKt.collectionSizeOrDefault(var15, 10), CollectionsKt.collectionSizeOrDefault(var8, 10))); var7.hasNext() && var16.hasNext(); var20.add(var19)) {
                        Object var17 = var7.next();
                        TypeArgumentMarker var9 = (TypeArgumentMarker)var16.next();
                        TypeParameterMarker var18 = (TypeParameterMarker)var17;
                        if (var4.isStarProjection(var9)) {
                           var19 = new TypeAndDefaultQualifiers((KotlinTypeMarker)null, var1.getDefaultQualifiers(), var18);
                        } else {
                           KotlinTypeMarker var21 = var4.getType(var9);
                           var19 = new TypeAndDefaultQualifiers(var21, var6.extractAndMergeDefaultQualifiers(var21, var1.getDefaultQualifiers()), var18);
                        }
                     }

                     var12 = (List)var20;
                  }
               }
            }

            return (Iterable)var12;
         }
      }));
   }

   public final Function1<Integer, JavaTypeQualifiers> computeIndexedQualifiers(KotlinTypeMarker var1, Iterable<? extends KotlinTypeMarker> var2, TypeEnhancementInfo var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "overrides");
      List var9 = this.toIndexed(var1);
      Collection var11 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
      Iterator var10 = var2.iterator();

      while(var10.hasNext()) {
         var11.add(this.toIndexed((KotlinTypeMarker)var10.next()));
      }

      boolean var5;
      List var21;
      label109: {
         var21 = (List)var11;
         if (!this.getForceOnlyHeadTypeConstructor()) {
            label110: {
               if (this.isCovariant()) {
                  label112: {
                     if (!(var2 instanceof Collection) || !((Collection)var2).isEmpty()) {
                        Iterator var16 = var2.iterator();

                        while(var16.hasNext()) {
                           if (this.isEqual(var1, (KotlinTypeMarker)var16.next()) ^ true) {
                              var5 = true;
                              break label112;
                           }
                        }
                     }

                     var5 = false;
                  }

                  if (var5) {
                     break label110;
                  }
               }

               var5 = false;
               break label109;
            }
         }

         var5 = true;
      }

      int var20;
      if (var5) {
         var20 = 1;
      } else {
         var20 = var9.size();
      }

      JavaTypeQualifiers[] var22 = new JavaTypeQualifiers[var20];

      for(int var6 = 0; var6 < var20; ++var6) {
         JavaTypeQualifiers var18 = this.extractQualifiersFromAnnotations((TypeAndDefaultQualifiers)var9.get(var6));
         Iterable var14 = (Iterable)var21;
         Collection var12 = (Collection)(new ArrayList());
         Iterator var13 = var14.iterator();

         while(var13.hasNext()) {
            JavaTypeQualifiers var17;
            label53: {
               TypeAndDefaultQualifiers var15 = (TypeAndDefaultQualifiers)CollectionsKt.getOrNull((List)var13.next(), var6);
               if (var15 != null) {
                  var1 = var15.getType();
                  if (var1 != null) {
                     var17 = this.extractQualifiers(var1);
                     break label53;
                  }
               }

               var17 = null;
            }

            if (var17 != null) {
               var12.add(var17);
            }
         }

         Collection var19 = (Collection)((List)var12);
         boolean var7;
         if (var6 == 0 && this.isCovariant()) {
            var7 = true;
         } else {
            var7 = false;
         }

         boolean var8;
         if (var6 == 0 && this.getContainerIsVarargParameter()) {
            var8 = true;
         } else {
            var8 = false;
         }

         var22[var6] = TypeEnhancementUtilsKt.computeQualifiersForOverride(var18, var19, var7, var8, var4);
      }

      return (Function1)(new Function1<Integer, JavaTypeQualifiers>(var3, var22) {
         final JavaTypeQualifiers[] $computedResult;
         final TypeEnhancementInfo $predefined;

         {
            this.$predefined = var1;
            this.$computedResult = var2;
         }

         public final JavaTypeQualifiers invoke(int var1) {
            TypeEnhancementInfo var2 = this.$predefined;
            JavaTypeQualifiers var5;
            if (var2 != null) {
               Map var4 = var2.getMap();
               if (var4 != null) {
                  JavaTypeQualifiers var3 = (JavaTypeQualifiers)var4.get(var1);
                  var5 = var3;
                  if (var3 != null) {
                     return var5;
                  }
               }
            }

            JavaTypeQualifiers[] var6 = this.$computedResult;
            if (var1 >= 0 && var1 <= ArraysKt.getLastIndex(var6)) {
               var5 = var6[var1];
            } else {
               var5 = JavaTypeQualifiers.Companion.getNONE();
            }

            return var5;
         }
      });
   }

   public abstract AbstractAnnotationTypeQualifierResolver<TAnnotation> getAnnotationTypeQualifierResolver();

   public abstract Iterable<TAnnotation> getAnnotations(KotlinTypeMarker var1);

   public abstract Iterable<TAnnotation> getContainerAnnotations();

   public abstract AnnotationQualifierApplicabilityType getContainerApplicabilityType();

   public abstract JavaTypeQualifiersByElementType getContainerDefaultTypeQualifiers();

   public abstract boolean getContainerIsVarargParameter();

   public abstract boolean getEnableImprovementsInStrictMode();

   public abstract KotlinTypeMarker getEnhancedForWarnings(KotlinTypeMarker var1);

   public boolean getForceOnlyHeadTypeConstructor() {
      return false;
   }

   public abstract boolean getForceWarning(TAnnotation var1);

   public abstract FqNameUnsafe getFqNameUnsafe(KotlinTypeMarker var1);

   public abstract boolean getSkipRawTypeArguments();

   public abstract TypeSystemContext getTypeSystem();

   public abstract boolean isArrayOrPrimitiveArray(KotlinTypeMarker var1);

   public abstract boolean isCovariant();

   public abstract boolean isEqual(KotlinTypeMarker var1, KotlinTypeMarker var2);

   public abstract boolean isFromJava(TypeParameterMarker var1);

   public boolean isNotNullTypeParameterCompat(KotlinTypeMarker var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return false;
   }

   private static final class TypeAndDefaultQualifiers {
      private final JavaTypeQualifiersByElementType defaultQualifiers;
      private final KotlinTypeMarker type;
      private final TypeParameterMarker typeParameterForArgument;

      public TypeAndDefaultQualifiers(KotlinTypeMarker var1, JavaTypeQualifiersByElementType var2, TypeParameterMarker var3) {
         this.type = var1;
         this.defaultQualifiers = var2;
         this.typeParameterForArgument = var3;
      }

      public final JavaTypeQualifiersByElementType getDefaultQualifiers() {
         return this.defaultQualifiers;
      }

      public final KotlinTypeMarker getType() {
         return this.type;
      }

      public final TypeParameterMarker getTypeParameterForArgument() {
         return this.typeParameterForArgument;
      }
   }
}
