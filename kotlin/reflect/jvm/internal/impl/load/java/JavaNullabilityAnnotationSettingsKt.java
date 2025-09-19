package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import kotlin.KotlinVersion;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class JavaNullabilityAnnotationSettingsKt {
   private static final FqName CHECKER_FRAMEWORK_COMPATQUAL_ANNOTATIONS_PACKAGE;
   private static final FqName JSPECIFY_ANNOTATIONS_PACKAGE;
   private static final JavaNullabilityAnnotationsStatus JSR_305_DEFAULT_SETTINGS;
   private static final NullabilityAnnotationStates<JavaNullabilityAnnotationsStatus> NULLABILITY_ANNOTATION_SETTINGS;

   static {
      FqName var0 = new FqName("org.jspecify.nullness");
      JSPECIFY_ANNOTATIONS_PACKAGE = var0;
      FqName var1 = new FqName("org.checkerframework.checker.nullness.compatqual");
      CHECKER_FRAMEWORK_COMPATQUAL_ANNOTATIONS_PACKAGE = var1;
      NULLABILITY_ANNOTATION_SETTINGS = (NullabilityAnnotationStates)(new NullabilityAnnotationStatesImpl(MapsKt.mapOf(new Pair[]{TuplesKt.to(new FqName("org.jetbrains.annotations"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("androidx.annotation"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("android.support.annotation"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("android.annotation"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("com.android.annotations"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("org.eclipse.jdt.annotation"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("org.checkerframework.checker.nullness.qual"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(var1, JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("javax.annotation"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("edu.umd.cs.findbugs.annotations"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("io.reactivex.annotations"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(new FqName("androidx.annotation.RecentlyNullable"), new JavaNullabilityAnnotationsStatus(ReportLevel.WARN, (KotlinVersion)null, (ReportLevel)null, 4, (DefaultConstructorMarker)null)), TuplesKt.to(new FqName("androidx.annotation.RecentlyNonNull"), new JavaNullabilityAnnotationsStatus(ReportLevel.WARN, (KotlinVersion)null, (ReportLevel)null, 4, (DefaultConstructorMarker)null)), TuplesKt.to(new FqName("lombok"), JavaNullabilityAnnotationsStatus.Companion.getDEFAULT()), TuplesKt.to(var0, new JavaNullabilityAnnotationsStatus(ReportLevel.WARN, new KotlinVersion(1, 8), ReportLevel.STRICT)), TuplesKt.to(new FqName("io.reactivex.rxjava3.annotations"), new JavaNullabilityAnnotationsStatus(ReportLevel.WARN, new KotlinVersion(1, 8), ReportLevel.STRICT))})));
      JSR_305_DEFAULT_SETTINGS = new JavaNullabilityAnnotationsStatus(ReportLevel.WARN, (KotlinVersion)null, (ReportLevel)null, 4, (DefaultConstructorMarker)null);
   }

   public static final Jsr305Settings getDefaultJsr305Settings(KotlinVersion var0) {
      Intrinsics.checkNotNullParameter(var0, "configuredKotlinVersion");
      JavaNullabilityAnnotationsStatus var1 = JSR_305_DEFAULT_SETTINGS;
      ReportLevel var2;
      if (var1.getSinceVersion() != null && var1.getSinceVersion().compareTo(var0) <= 0) {
         var2 = var1.getReportLevelAfter();
      } else {
         var2 = var1.getReportLevelBefore();
      }

      return new Jsr305Settings(var2, getDefaultMigrationJsr305ReportLevelForGivenGlobal(var2), (Map)null, 4, (DefaultConstructorMarker)null);
   }

   // $FF: synthetic method
   public static Jsr305Settings getDefaultJsr305Settings$default(KotlinVersion var0, int var1, Object var2) {
      if ((var1 & 1) != 0) {
         var0 = KotlinVersion.CURRENT;
      }

      return getDefaultJsr305Settings(var0);
   }

   public static final ReportLevel getDefaultMigrationJsr305ReportLevelForGivenGlobal(ReportLevel var0) {
      Intrinsics.checkNotNullParameter(var0, "globalReportLevel");
      ReportLevel var1 = var0;
      if (var0 == ReportLevel.WARN) {
         var1 = null;
      }

      return var1;
   }

   public static final ReportLevel getDefaultReportLevelForAnnotation(FqName var0) {
      Intrinsics.checkNotNullParameter(var0, "annotationFqName");
      return getReportLevelForAnnotation$default(var0, NullabilityAnnotationStates.Companion.getEMPTY(), (KotlinVersion)null, 4, (Object)null);
   }

   public static final FqName getJSPECIFY_ANNOTATIONS_PACKAGE() {
      return JSPECIFY_ANNOTATIONS_PACKAGE;
   }

   public static final ReportLevel getReportLevelForAnnotation(FqName var0, NullabilityAnnotationStates<? extends ReportLevel> var1, KotlinVersion var2) {
      Intrinsics.checkNotNullParameter(var0, "annotation");
      Intrinsics.checkNotNullParameter(var1, "configuredReportLevels");
      Intrinsics.checkNotNullParameter(var2, "configuredKotlinVersion");
      ReportLevel var5 = (ReportLevel)var1.get(var0);
      if (var5 != null) {
         return var5;
      } else {
         JavaNullabilityAnnotationsStatus var3 = (JavaNullabilityAnnotationsStatus)NULLABILITY_ANNOTATION_SETTINGS.get(var0);
         if (var3 == null) {
            return ReportLevel.IGNORE;
         } else {
            ReportLevel var4;
            if (var3.getSinceVersion() != null && var3.getSinceVersion().compareTo(var2) <= 0) {
               var4 = var3.getReportLevelAfter();
            } else {
               var4 = var3.getReportLevelBefore();
            }

            return var4;
         }
      }
   }

   // $FF: synthetic method
   public static ReportLevel getReportLevelForAnnotation$default(FqName var0, NullabilityAnnotationStates var1, KotlinVersion var2, int var3, Object var4) {
      if ((var3 & 4) != 0) {
         var2 = new KotlinVersion(1, 7, 0);
      }

      return getReportLevelForAnnotation(var0, var1, var2);
   }
}
