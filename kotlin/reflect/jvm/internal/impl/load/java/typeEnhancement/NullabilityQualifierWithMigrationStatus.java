package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class NullabilityQualifierWithMigrationStatus {
   private final boolean isForWarningOnly;
   private final NullabilityQualifier qualifier;

   public NullabilityQualifierWithMigrationStatus(NullabilityQualifier var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "qualifier");
      super();
      this.qualifier = var1;
      this.isForWarningOnly = var2;
   }

   // $FF: synthetic method
   public NullabilityQualifierWithMigrationStatus(NullabilityQualifier var1, boolean var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      this(var1, var2);
   }

   // $FF: synthetic method
   public static NullabilityQualifierWithMigrationStatus copy$default(NullabilityQualifierWithMigrationStatus var0, NullabilityQualifier var1, boolean var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.qualifier;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.isForWarningOnly;
      }

      return var0.copy(var1, var2);
   }

   public final NullabilityQualifierWithMigrationStatus copy(NullabilityQualifier var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "qualifier");
      return new NullabilityQualifierWithMigrationStatus(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof NullabilityQualifierWithMigrationStatus)) {
         return false;
      } else {
         NullabilityQualifierWithMigrationStatus var2 = (NullabilityQualifierWithMigrationStatus)var1;
         if (this.qualifier != var2.qualifier) {
            return false;
         } else {
            return this.isForWarningOnly == var2.isForWarningOnly;
         }
      }
   }

   public final NullabilityQualifier getQualifier() {
      return this.qualifier;
   }

   public int hashCode() {
      int var3 = this.qualifier.hashCode();
      byte var2 = this.isForWarningOnly;
      byte var1 = var2;
      if (var2 != 0) {
         var1 = 1;
      }

      return var3 * 31 + var1;
   }

   public final boolean isForWarningOnly() {
      return this.isForWarningOnly;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("NullabilityQualifierWithMigrationStatus(qualifier=");
      var1.append(this.qualifier);
      var1.append(", isForWarningOnly=");
      var1.append(this.isForWarningOnly);
      var1.append(')');
      return var1.toString();
   }
}
