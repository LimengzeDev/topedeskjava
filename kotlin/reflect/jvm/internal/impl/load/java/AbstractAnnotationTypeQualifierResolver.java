package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.MutabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public abstract class AbstractAnnotationTypeQualifierResolver<TAnnotation> {
   private static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   @Deprecated
   private static final Map<String, AnnotationQualifierApplicabilityType> JAVA_APPLICABILITY_TYPES;
   private final JavaTypeEnhancementState javaTypeEnhancementState;
   private final ConcurrentHashMap<Object, TAnnotation> resolvedNicknames;

   static {
      Map var4 = (Map)(new LinkedHashMap());
      AnnotationQualifierApplicabilityType[] var5 = AnnotationQualifierApplicabilityType.values();
      int var1 = var5.length;

      for(int var0 = 0; var0 < var1; ++var0) {
         AnnotationQualifierApplicabilityType var2 = var5[var0];
         String var3 = var2.getJavaTarget();
         if (var4.get(var3) == null) {
            var4.put(var3, var2);
         }
      }

      JAVA_APPLICABILITY_TYPES = var4;
   }

   public AbstractAnnotationTypeQualifierResolver(JavaTypeEnhancementState var1) {
      Intrinsics.checkNotNullParameter(var1, "javaTypeEnhancementState");
      super();
      this.javaTypeEnhancementState = var1;
      this.resolvedNicknames = new ConcurrentHashMap();
   }

   private final Set<AnnotationQualifierApplicabilityType> allIfTypeUse(Set<? extends AnnotationQualifierApplicabilityType> var1) {
      Set var2 = var1;
      if (var1.contains(AnnotationQualifierApplicabilityType.TYPE_USE)) {
         var2 = SetsKt.plus(SetsKt.minus(ArraysKt.toSet(AnnotationQualifierApplicabilityType.values()), AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS), (Iterable)var1);
      }

      return var2;
   }

   private final JavaDefaultQualifiers extractDefaultQualifiers(TAnnotation var1) {
      JavaDefaultQualifiers var2 = this.resolveQualifierBuiltInDefaultAnnotation(var1);
      if (var2 != null) {
         return var2;
      } else {
         Pair var6 = this.resolveTypeQualifierDefaultAnnotation(var1);
         if (var6 == null) {
            return null;
         } else {
            Object var3 = var6.component1();
            Set var4 = (Set)var6.component2();
            ReportLevel var7 = this.resolveJsr305CustomState(var1);
            ReportLevel var5 = var7;
            if (var7 == null) {
               var5 = this.resolveJsr305AnnotationState(var3);
            }

            if (var5.isIgnore()) {
               return null;
            } else {
               NullabilityQualifierWithMigrationStatus var8 = this.extractNullability(var3, (Function1)null.INSTANCE);
               return var8 == null ? null : new JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus.copy$default(var8, (NullabilityQualifier)null, var5.isWarning(), 1, (Object)null), (Collection)var4, false, 4, (DefaultConstructorMarker)null);
            }
         }
      }
   }

   private final NullabilityQualifierWithMigrationStatus extractNullability(TAnnotation var1, Function1<? super TAnnotation, Boolean> var2) {
      NullabilityQualifierWithMigrationStatus var3 = this.knownNullability(var1, (Boolean)var2.invoke(var1));
      if (var3 != null) {
         return var3;
      } else {
         Object var5 = this.resolveTypeQualifierAnnotation(var1);
         var3 = null;
         if (var5 == null) {
            return null;
         } else {
            ReportLevel var4 = this.resolveJsr305AnnotationState(var1);
            if (var4.isIgnore()) {
               return null;
            } else {
               NullabilityQualifierWithMigrationStatus var7 = this.knownNullability(var5, (Boolean)var2.invoke(var5));
               NullabilityQualifierWithMigrationStatus var6 = var3;
               if (var7 != null) {
                  var6 = NullabilityQualifierWithMigrationStatus.copy$default(var7, (NullabilityQualifier)null, var4.isWarning(), 1, (Object)null);
               }

               return var6;
            }
         }
      }
   }

   private final TAnnotation findAnnotation(TAnnotation var1, FqName var2) {
      Iterator var3 = this.getMetaAnnotations(var1).iterator();

      do {
         if (!var3.hasNext()) {
            var1 = null;
            break;
         }

         var1 = var3.next();
      } while(!Intrinsics.areEqual(this.getFqName(var1), var2));

      return var1;
   }

   private final boolean hasAnnotation(TAnnotation var1, FqName var2) {
      Iterable var5 = this.getMetaAnnotations(var1);
      boolean var3 = var5 instanceof Collection;
      boolean var4 = false;
      if (var3 && ((Collection)var5).isEmpty()) {
         var3 = var4;
      } else {
         Iterator var6 = var5.iterator();

         while(true) {
            var3 = var4;
            if (!var6.hasNext()) {
               break;
            }

            if (Intrinsics.areEqual(this.getFqName(var6.next()), var2)) {
               var3 = true;
               break;
            }
         }
      }

      return var3;
   }

   private final NullabilityQualifierWithMigrationStatus knownNullability(TAnnotation var1, boolean var2) {
      FqName var6 = this.getFqName(var1);
      if (var6 == null) {
         return null;
      } else {
         ReportLevel var5 = (ReportLevel)this.javaTypeEnhancementState.getGetReportLevelForAnnotation().invoke(var6);
         if (var5.isIgnore()) {
            return null;
         } else {
            boolean var4 = JvmAnnotationNamesKt.getNULLABLE_ANNOTATIONS().contains(var6);
            boolean var3 = false;
            NullabilityQualifier var8;
            if (var4) {
               var8 = NullabilityQualifier.NULLABLE;
            } else if (JvmAnnotationNamesKt.getNOT_NULL_ANNOTATIONS().contains(var6)) {
               var8 = NullabilityQualifier.NOT_NULL;
            } else if (Intrinsics.areEqual(var6, JvmAnnotationNamesKt.getJSPECIFY_NULLABLE())) {
               var8 = NullabilityQualifier.NULLABLE;
            } else if (Intrinsics.areEqual(var6, JvmAnnotationNamesKt.getJSPECIFY_NULLNESS_UNKNOWN())) {
               var8 = NullabilityQualifier.FORCE_FLEXIBILITY;
            } else if (!Intrinsics.areEqual(var6, JvmAnnotationNamesKt.getJAVAX_NONNULL_ANNOTATION())) {
               if (Intrinsics.areEqual(var6, JvmAnnotationNamesKt.getCOMPATQUAL_NULLABLE_ANNOTATION())) {
                  var8 = NullabilityQualifier.NULLABLE;
               } else if (Intrinsics.areEqual(var6, JvmAnnotationNamesKt.getCOMPATQUAL_NONNULL_ANNOTATION())) {
                  var8 = NullabilityQualifier.NOT_NULL;
               } else if (Intrinsics.areEqual(var6, JvmAnnotationNamesKt.getANDROIDX_RECENTLY_NON_NULL_ANNOTATION())) {
                  var8 = NullabilityQualifier.NOT_NULL;
               } else {
                  if (!Intrinsics.areEqual(var6, JvmAnnotationNamesKt.getANDROIDX_RECENTLY_NULLABLE_ANNOTATION())) {
                     return null;
                  }

                  var8 = NullabilityQualifier.NULLABLE;
               }
            } else {
               label94: {
                  label111: {
                     String var7 = (String)CollectionsKt.firstOrNull(this.enumArguments(var1, false));
                     if (var7 != null) {
                        switch (var7.hashCode()) {
                           case 73135176:
                              if (var7.equals("MAYBE")) {
                                 break label111;
                              }

                              return null;
                           case 74175084:
                              if (var7.equals("NEVER")) {
                                 break label111;
                              }

                              return null;
                           case 433141802:
                              if (var7.equals("UNKNOWN")) {
                                 var8 = NullabilityQualifier.FORCE_FLEXIBILITY;
                                 break label94;
                              }

                              return null;
                           case 1933739535:
                              if (!var7.equals("ALWAYS")) {
                                 return null;
                              }
                              break;
                           default:
                              return null;
                        }
                     }

                     var8 = NullabilityQualifier.NOT_NULL;
                     break label94;
                  }

                  var8 = NullabilityQualifier.NULLABLE;
               }
            }

            if (var5.isWarning() || var2) {
               var3 = true;
            }

            return new NullabilityQualifierWithMigrationStatus(var8, var3);
         }
      }
   }

   private final ReportLevel resolveDefaultAnnotationState(TAnnotation var1) {
      FqName var2 = this.getFqName(var1);
      return var2 != null && AnnotationQualifiersFqNamesKt.getJSPECIFY_DEFAULT_ANNOTATIONS().containsKey(var2) ? (ReportLevel)this.javaTypeEnhancementState.getGetReportLevelForAnnotation().invoke(var2) : this.resolveJsr305AnnotationState(var1);
   }

   private final ReportLevel resolveJsr305AnnotationState(TAnnotation var1) {
      ReportLevel var2 = this.resolveJsr305CustomState(var1);
      return var2 != null ? var2 : this.javaTypeEnhancementState.getJsr305().getGlobalLevel();
   }

   private final ReportLevel resolveJsr305CustomState(TAnnotation var1) {
      ReportLevel var3 = (ReportLevel)this.javaTypeEnhancementState.getJsr305().getUserDefinedLevelForSpecificAnnotation().get(this.getFqName(var1));
      if (var3 != null) {
         return var3;
      } else {
         Object var4 = this.findAnnotation(var1, AnnotationQualifiersFqNamesKt.getMIGRATION_ANNOTATION_FQNAME());
         var3 = null;
         ReportLevel var5 = var3;
         if (var4 != null) {
            Iterable var6 = this.enumArguments(var4, false);
            var5 = var3;
            if (var6 != null) {
               String var7 = (String)CollectionsKt.firstOrNull(var6);
               if (var7 == null) {
                  var5 = var3;
               } else {
                  var5 = this.javaTypeEnhancementState.getJsr305().getMigrationLevel();
                  if (var5 == null) {
                     int var2 = var7.hashCode();
                     if (var2 != -2137067054) {
                        if (var2 != -1838656823) {
                           if (var2 != 2656902) {
                              var5 = var3;
                           } else if (!var7.equals("WARN")) {
                              var5 = var3;
                           } else {
                              var5 = ReportLevel.WARN;
                           }
                        } else if (!var7.equals("STRICT")) {
                           var5 = var3;
                        } else {
                           var5 = ReportLevel.STRICT;
                        }
                     } else if (!var7.equals("IGNORE")) {
                        var5 = var3;
                     } else {
                        var5 = ReportLevel.IGNORE;
                     }
                  }
               }
            }
         }

         return var5;
      }
   }

   private final JavaDefaultQualifiers resolveQualifierBuiltInDefaultAnnotation(TAnnotation var1) {
      boolean var3 = this.javaTypeEnhancementState.getDisabledDefaultAnnotations();
      JavaDefaultQualifiers var4 = null;
      if (var3) {
         return null;
      } else {
         JavaDefaultQualifiers var5 = (JavaDefaultQualifiers)AnnotationQualifiersFqNamesKt.getBUILT_IN_TYPE_QUALIFIER_DEFAULT_ANNOTATIONS().get(this.getFqName(var1));
         if (var5 != null) {
            ReportLevel var6 = this.resolveDefaultAnnotationState(var1);
            boolean var2;
            if (var6 != ReportLevel.IGNORE) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (!var2) {
               var6 = null;
            }

            if (var6 == null) {
               return null;
            }

            var4 = JavaDefaultQualifiers.copy$default(var5, NullabilityQualifierWithMigrationStatus.copy$default(var5.getNullabilityQualifier(), (NullabilityQualifier)null, var6.isWarning(), 1, (Object)null), (Collection)null, false, 6, (Object)null);
         }

         return var4;
      }
   }

   private final Pair<TAnnotation, Set<AnnotationQualifierApplicabilityType>> resolveTypeQualifierDefaultAnnotation(TAnnotation var1) {
      if (this.javaTypeEnhancementState.getJsr305().isDisabled()) {
         return null;
      } else {
         Object var3 = this.findAnnotation(var1, AnnotationQualifiersFqNamesKt.getTYPE_QUALIFIER_DEFAULT_FQNAME());
         if (var3 == null) {
            return null;
         } else {
            Iterator var4 = this.getMetaAnnotations(var1).iterator();

            boolean var2;
            do {
               if (!var4.hasNext()) {
                  var1 = null;
                  break;
               }

               var1 = var4.next();
               if (this.resolveTypeQualifierAnnotation(var1) != null) {
                  var2 = true;
               } else {
                  var2 = false;
               }
            } while(!var2);

            if (var1 == null) {
               return null;
            } else {
               Iterable var7 = this.enumArguments(var3, true);
               Collection var6 = (Collection)((Set)(new LinkedHashSet()));
               var4 = var7.iterator();

               while(var4.hasNext()) {
                  String var5 = (String)var4.next();
                  AnnotationQualifierApplicabilityType var8 = (AnnotationQualifierApplicabilityType)JAVA_APPLICABILITY_TYPES.get(var5);
                  if (var8 != null) {
                     var6.add(var8);
                  }
               }

               return new Pair(var1, this.allIfTypeUse((Set)var6));
            }
         }
      }
   }

   protected abstract Iterable<String> enumArguments(TAnnotation var1, boolean var2);

   public final JavaTypeQualifiersByElementType extractAndMergeDefaultQualifiers(JavaTypeQualifiersByElementType var1, Iterable<? extends TAnnotation> var2) {
      Intrinsics.checkNotNullParameter(var2, "annotations");
      if (this.javaTypeEnhancementState.getDisabledDefaultAnnotations()) {
         return var1;
      } else {
         Collection var4 = (Collection)(new ArrayList());
         Iterator var8 = var2.iterator();

         while(var8.hasNext()) {
            JavaDefaultQualifiers var5 = this.extractDefaultQualifiers(var8.next());
            if (var5 != null) {
               var4.add(var5);
            }
         }

         List var10 = (List)var4;
         if (var10.isEmpty()) {
            return var1;
         } else {
            EnumMap var9;
            label43: {
               if (var1 != null) {
                  var9 = var1.getDefaultQualifiers();
                  if (var9 != null) {
                     var9 = new EnumMap(var9);
                     break label43;
                  }
               }

               var9 = new EnumMap(AnnotationQualifierApplicabilityType.class);
            }

            boolean var3 = false;
            Iterator var12 = var10.iterator();

            while(var12.hasNext()) {
               JavaDefaultQualifiers var6 = (JavaDefaultQualifiers)var12.next();

               for(Iterator var11 = var6.getQualifierApplicabilityTypes().iterator(); var11.hasNext(); var3 = true) {
                  AnnotationQualifierApplicabilityType var7 = (AnnotationQualifierApplicabilityType)var11.next();
                  ((Map)var9).put(var7, var6);
               }
            }

            if (var3) {
               var1 = new JavaTypeQualifiersByElementType(var9);
            }

            return var1;
         }
      }
   }

   public final MutabilityQualifier extractMutability(Iterable<? extends TAnnotation> var1) {
      Intrinsics.checkNotNullParameter(var1, "annotations");
      MutabilityQualifier var2 = (MutabilityQualifier)null;
      Iterator var3 = var1.iterator();
      var2 = null;

      while(true) {
         MutabilityQualifier var5;
         while(true) {
            if (!var3.hasNext()) {
               return var2;
            }

            FqName var4 = this.getFqName(var3.next());
            if (JvmAnnotationNamesKt.getREAD_ONLY_ANNOTATIONS().contains(var4)) {
               var5 = MutabilityQualifier.READ_ONLY;
               break;
            }

            if (JvmAnnotationNamesKt.getMUTABLE_ANNOTATIONS().contains(var4)) {
               var5 = MutabilityQualifier.MUTABLE;
               break;
            }
         }

         if (var2 != null && var2 != var5) {
            return null;
         }

         var2 = var5;
      }
   }

   public final NullabilityQualifierWithMigrationStatus extractNullability(Iterable<? extends TAnnotation> var1, Function1<? super TAnnotation, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "annotations");
      Intrinsics.checkNotNullParameter(var2, "forceWarning");
      NullabilityQualifierWithMigrationStatus var3 = (NullabilityQualifierWithMigrationStatus)null;
      Iterator var4 = var1.iterator();
      NullabilityQualifierWithMigrationStatus var5 = null;

      while(var4.hasNext()) {
         var3 = this.extractNullability(var4.next(), var2);
         if (var5 != null) {
            if (var3 == null || Intrinsics.areEqual(var3, var5) || var3.isForWarningOnly() && !var5.isForWarningOnly()) {
               continue;
            }

            if (var3.isForWarningOnly() || !var5.isForWarningOnly()) {
               return null;
            }
         }

         var5 = var3;
      }

      return var5;
   }

   protected abstract FqName getFqName(TAnnotation var1);

   protected abstract Object getKey(TAnnotation var1);

   protected abstract Iterable<TAnnotation> getMetaAnnotations(TAnnotation var1);

   public final boolean isTypeUseAnnotation(TAnnotation var1) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      var1 = this.findAnnotation(var1, StandardNames.FqNames.target);
      boolean var3 = false;
      if (var1 == null) {
         return false;
      } else {
         Iterable var4 = this.enumArguments(var1, false);
         boolean var2;
         if (var4 instanceof Collection && ((Collection)var4).isEmpty()) {
            var2 = var3;
         } else {
            Iterator var5 = var4.iterator();

            while(true) {
               var2 = var3;
               if (!var5.hasNext()) {
                  break;
               }

               if (Intrinsics.areEqual((String)var5.next(), KotlinTarget.TYPE.name())) {
                  var2 = true;
                  break;
               }
            }
         }

         return var2;
      }
   }

   public final TAnnotation resolveTypeQualifierAnnotation(TAnnotation var1) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      if (this.javaTypeEnhancementState.getJsr305().isDisabled()) {
         return null;
      } else if (!CollectionsKt.contains((Iterable)AnnotationQualifiersFqNamesKt.getBUILT_IN_TYPE_QUALIFIER_FQ_NAMES(), this.getFqName(var1)) && !this.hasAnnotation(var1, AnnotationQualifiersFqNamesKt.getTYPE_QUALIFIER_FQNAME())) {
         if (!this.hasAnnotation(var1, AnnotationQualifiersFqNamesKt.getTYPE_QUALIFIER_NICKNAME_FQNAME())) {
            return null;
         } else {
            ConcurrentMap var5 = (ConcurrentMap)this.resolvedNicknames;
            Object var4 = this.getKey(var1);
            Object var3 = var5.get(var4);
            Object var2 = var3;
            if (var3 == null) {
               Iterator var6 = this.getMetaAnnotations(var1).iterator();

               do {
                  if (!var6.hasNext()) {
                     var2 = null;
                     break;
                  }

                  var2 = this.resolveTypeQualifierAnnotation(var6.next());
               } while(var2 == null);

               if (var2 == null) {
                  return null;
               }

               var1 = var5.putIfAbsent(var4, var2);
               if (var1 != null) {
                  var2 = var1;
               }
            }

            return var2;
         }
      } else {
         return var1;
      }
   }

   private static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
