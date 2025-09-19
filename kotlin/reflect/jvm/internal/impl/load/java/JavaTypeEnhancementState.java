package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.KotlinVersion;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class JavaTypeEnhancementState {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final JavaTypeEnhancementState DEFAULT;
   private final boolean disabledDefaultAnnotations;
   private final Function1<FqName, ReportLevel> getReportLevelForAnnotation;
   private final Jsr305Settings jsr305;

   static {
      DEFAULT = new JavaTypeEnhancementState(JavaNullabilityAnnotationSettingsKt.getDefaultJsr305Settings$default((KotlinVersion)null, 1, (Object)null), (Function1)null.INSTANCE);
   }

   public JavaTypeEnhancementState(Jsr305Settings var1, Function1<? super FqName, ? extends ReportLevel> var2) {
      Intrinsics.checkNotNullParameter(var1, "jsr305");
      Intrinsics.checkNotNullParameter(var2, "getReportLevelForAnnotation");
      super();
      this.jsr305 = var1;
      this.getReportLevelForAnnotation = var2;
      boolean var3;
      if (!var1.isDisabled() && var2.invoke(JavaNullabilityAnnotationSettingsKt.getJSPECIFY_ANNOTATIONS_PACKAGE()) != ReportLevel.IGNORE) {
         var3 = false;
      } else {
         var3 = true;
      }

      this.disabledDefaultAnnotations = var3;
   }

   public final boolean getDisabledDefaultAnnotations() {
      return this.disabledDefaultAnnotations;
   }

   public final Function1<FqName, ReportLevel> getGetReportLevelForAnnotation() {
      return this.getReportLevelForAnnotation;
   }

   public final Jsr305Settings getJsr305() {
      return this.jsr305;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("JavaTypeEnhancementState(jsr305=");
      var1.append(this.jsr305);
      var1.append(", getReportLevelForAnnotation=");
      var1.append(this.getReportLevelForAnnotation);
      var1.append(')');
      return var1.toString();
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final JavaTypeEnhancementState getDEFAULT() {
         return JavaTypeEnhancementState.DEFAULT;
      }
   }
}
