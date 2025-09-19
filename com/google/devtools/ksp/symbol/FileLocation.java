package com.google.devtools.ksp.symbol;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"},
   d2 = {"Lcom/google/devtools/ksp/symbol/FileLocation;", "Lcom/google/devtools/ksp/symbol/Location;", "filePath", "", "lineNumber", "", "(Ljava/lang/String;I)V", "getFilePath", "()Ljava/lang/String;", "getLineNumber", "()I", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "api"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class FileLocation extends Location {
   private final String filePath;
   private final int lineNumber;

   public FileLocation(String var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "filePath");
      super((DefaultConstructorMarker)null);
      this.filePath = var1;
      this.lineNumber = var2;
   }

   // $FF: synthetic method
   public static FileLocation copy$default(FileLocation var0, String var1, int var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.filePath;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.lineNumber;
      }

      return var0.copy(var1, var2);
   }

   public final String component1() {
      return this.filePath;
   }

   public final int component2() {
      return this.lineNumber;
   }

   public final FileLocation copy(String var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "filePath");
      return new FileLocation(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof FileLocation)) {
         return false;
      } else {
         FileLocation var2 = (FileLocation)var1;
         if (!Intrinsics.areEqual(this.filePath, var2.filePath)) {
            return false;
         } else {
            return this.lineNumber == var2.lineNumber;
         }
      }
   }

   public final String getFilePath() {
      return this.filePath;
   }

   public final int getLineNumber() {
      return this.lineNumber;
   }

   public int hashCode() {
      return this.filePath.hashCode() * 31 + this.lineNumber;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("FileLocation(filePath=");
      var1.append(this.filePath);
      var1.append(", lineNumber=");
      var1.append(this.lineNumber);
      var1.append(')');
      return var1.toString();
   }
}
