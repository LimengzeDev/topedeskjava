package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.KotlinVersion;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class JavaNullabilityAnnotationsStatus {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final JavaNullabilityAnnotationsStatus DEFAULT;
   private final ReportLevel reportLevelAfter;
   private final ReportLevel reportLevelBefore;
   private final KotlinVersion sinceVersion;

   static {
      DEFAULT = new JavaNullabilityAnnotationsStatus(ReportLevel.STRICT, (KotlinVersion)null, (ReportLevel)null, 6, (DefaultConstructorMarker)null);
   }

   public JavaNullabilityAnnotationsStatus(ReportLevel var1, KotlinVersion var2, ReportLevel var3) {
      Intrinsics.checkNotNullParameter(var1, "reportLevelBefore");
      Intrinsics.checkNotNullParameter(var3, "reportLevelAfter");
      super();
      this.reportLevelBefore = var1;
      this.sinceVersion = var2;
      this.reportLevelAfter = var3;
   }

   // $FF: synthetic method
   public JavaNullabilityAnnotationsStatus(ReportLevel var1, KotlinVersion var2, ReportLevel var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = new KotlinVersion(1, 0);
      }

      if ((var4 & 4) != 0) {
         var3 = var1;
      }

      this(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof JavaNullabilityAnnotationsStatus)) {
         return false;
      } else {
         JavaNullabilityAnnotationsStatus var2 = (JavaNullabilityAnnotationsStatus)var1;
         if (this.reportLevelBefore != var2.reportLevelBefore) {
            return false;
         } else if (!Intrinsics.areEqual(this.sinceVersion, var2.sinceVersion)) {
            return false;
         } else {
            return this.reportLevelAfter == var2.reportLevelAfter;
         }
      }
   }

   public final ReportLevel getReportLevelAfter() {
      return this.reportLevelAfter;
   }

   public final ReportLevel getReportLevelBefore() {
      return this.reportLevelBefore;
   }

   public final KotlinVersion getSinceVersion() {
      return this.sinceVersion;
   }

   public int hashCode() {
      int var2 = this.reportLevelBefore.hashCode();
      KotlinVersion var3 = this.sinceVersion;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      return (var2 * 31 + var1) * 31 + this.reportLevelAfter.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("JavaNullabilityAnnotationsStatus(reportLevelBefore=");
      var1.append(this.reportLevelBefore);
      var1.append(", sinceVersion=");
      var1.append(this.sinceVersion);
      var1.append(", reportLevelAfter=");
      var1.append(this.reportLevelAfter);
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

      public final JavaNullabilityAnnotationsStatus getDEFAULT() {
         return JavaNullabilityAnnotationsStatus.DEFAULT;
      }
   }
}
