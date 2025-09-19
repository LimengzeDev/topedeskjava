package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

public final class IncompatibleVersionErrorData<T> {
   private final T actualVersion;
   private final ClassId classId;
   private final T expectedVersion;
   private final String filePath;

   public IncompatibleVersionErrorData(T var1, T var2, String var3, ClassId var4) {
      Intrinsics.checkNotNullParameter(var3, "filePath");
      Intrinsics.checkNotNullParameter(var4, "classId");
      super();
      this.actualVersion = var1;
      this.expectedVersion = var2;
      this.filePath = var3;
      this.classId = var4;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof IncompatibleVersionErrorData)) {
         return false;
      } else {
         IncompatibleVersionErrorData var2 = (IncompatibleVersionErrorData)var1;
         if (!Intrinsics.areEqual(this.actualVersion, var2.actualVersion)) {
            return false;
         } else if (!Intrinsics.areEqual(this.expectedVersion, var2.expectedVersion)) {
            return false;
         } else if (!Intrinsics.areEqual(this.filePath, var2.filePath)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.classId, var2.classId);
         }
      }
   }

   public int hashCode() {
      Object var3 = this.actualVersion;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      var3 = this.expectedVersion;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return ((var1 * 31 + var2) * 31 + this.filePath.hashCode()) * 31 + this.classId.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("IncompatibleVersionErrorData(actualVersion=");
      var1.append(this.actualVersion);
      var1.append(", expectedVersion=");
      var1.append(this.expectedVersion);
      var1.append(", filePath=");
      var1.append(this.filePath);
      var1.append(", classId=");
      var1.append(this.classId);
      var1.append(')');
      return var1.toString();
   }
}
