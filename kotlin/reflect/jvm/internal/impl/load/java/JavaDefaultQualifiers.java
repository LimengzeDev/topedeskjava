package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifier;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.NullabilityQualifierWithMigrationStatus;

public final class JavaDefaultQualifiers {
   private final boolean definitelyNotNull;
   private final NullabilityQualifierWithMigrationStatus nullabilityQualifier;
   private final Collection<AnnotationQualifierApplicabilityType> qualifierApplicabilityTypes;

   public JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus var1, Collection<? extends AnnotationQualifierApplicabilityType> var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "nullabilityQualifier");
      Intrinsics.checkNotNullParameter(var2, "qualifierApplicabilityTypes");
      super();
      this.nullabilityQualifier = var1;
      this.qualifierApplicabilityTypes = var2;
      this.definitelyNotNull = var3;
   }

   // $FF: synthetic method
   public JavaDefaultQualifiers(NullabilityQualifierWithMigrationStatus var1, Collection var2, boolean var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         if (var1.getQualifier() == NullabilityQualifier.NOT_NULL) {
            var3 = true;
         } else {
            var3 = false;
         }
      }

      this(var1, var2, var3);
   }

   // $FF: synthetic method
   public static JavaDefaultQualifiers copy$default(JavaDefaultQualifiers var0, NullabilityQualifierWithMigrationStatus var1, Collection var2, boolean var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.nullabilityQualifier;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.qualifierApplicabilityTypes;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.definitelyNotNull;
      }

      return var0.copy(var1, var2, var3);
   }

   public final JavaDefaultQualifiers copy(NullabilityQualifierWithMigrationStatus var1, Collection<? extends AnnotationQualifierApplicabilityType> var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "nullabilityQualifier");
      Intrinsics.checkNotNullParameter(var2, "qualifierApplicabilityTypes");
      return new JavaDefaultQualifiers(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof JavaDefaultQualifiers)) {
         return false;
      } else {
         JavaDefaultQualifiers var2 = (JavaDefaultQualifiers)var1;
         if (!Intrinsics.areEqual(this.nullabilityQualifier, var2.nullabilityQualifier)) {
            return false;
         } else if (!Intrinsics.areEqual(this.qualifierApplicabilityTypes, var2.qualifierApplicabilityTypes)) {
            return false;
         } else {
            return this.definitelyNotNull == var2.definitelyNotNull;
         }
      }
   }

   public final boolean getDefinitelyNotNull() {
      return this.definitelyNotNull;
   }

   public final NullabilityQualifierWithMigrationStatus getNullabilityQualifier() {
      return this.nullabilityQualifier;
   }

   public final Collection<AnnotationQualifierApplicabilityType> getQualifierApplicabilityTypes() {
      return this.qualifierApplicabilityTypes;
   }

   public int hashCode() {
      int var3 = this.nullabilityQualifier.hashCode();
      int var4 = this.qualifierApplicabilityTypes.hashCode();
      byte var2 = this.definitelyNotNull;
      byte var1 = var2;
      if (var2 != 0) {
         var1 = 1;
      }

      return (var3 * 31 + var4) * 31 + var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("JavaDefaultQualifiers(nullabilityQualifier=");
      var1.append(this.nullabilityQualifier);
      var1.append(", qualifierApplicabilityTypes=");
      var1.append(this.qualifierApplicabilityTypes);
      var1.append(", definitelyNotNull=");
      var1.append(this.definitelyNotNull);
      var1.append(')');
      return var1.toString();
   }
}
