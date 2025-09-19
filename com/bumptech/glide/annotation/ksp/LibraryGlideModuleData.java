package com.bumptech.glide.annotation.ksp;

import com.google.devtools.ksp.symbol.KSFile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"},
   d2 = {"Lcom/bumptech/glide/annotation/ksp/LibraryGlideModuleData;", "", "name", "Lcom/bumptech/glide/annotation/ksp/LibraryGlideModuleData$LibraryModuleName;", "containingFile", "Lcom/google/devtools/ksp/symbol/KSFile;", "(Lcom/bumptech/glide/annotation/ksp/LibraryGlideModuleData$LibraryModuleName;Lcom/google/devtools/ksp/symbol/KSFile;)V", "getContainingFile", "()Lcom/google/devtools/ksp/symbol/KSFile;", "getName", "()Lcom/bumptech/glide/annotation/ksp/LibraryGlideModuleData$LibraryModuleName;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "LibraryModuleName", "javalib"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class LibraryGlideModuleData {
   private final KSFile containingFile;
   private final LibraryModuleName name;

   public LibraryGlideModuleData(LibraryModuleName var1, KSFile var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      super();
      this.name = var1;
      this.containingFile = var2;
   }

   // $FF: synthetic method
   public static LibraryGlideModuleData copy$default(LibraryGlideModuleData var0, LibraryModuleName var1, KSFile var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.name;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.containingFile;
      }

      return var0.copy(var1, var2);
   }

   public final LibraryModuleName component1() {
      return this.name;
   }

   public final KSFile component2() {
      return this.containingFile;
   }

   public final LibraryGlideModuleData copy(LibraryModuleName var1, KSFile var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return new LibraryGlideModuleData(var1, var2);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof LibraryGlideModuleData)) {
         return false;
      } else {
         LibraryGlideModuleData var2 = (LibraryGlideModuleData)var1;
         if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.containingFile, var2.containingFile);
         }
      }
   }

   public final KSFile getContainingFile() {
      return this.containingFile;
   }

   public final LibraryModuleName getName() {
      return this.name;
   }

   public int hashCode() {
      int var2 = this.name.hashCode();
      KSFile var3 = this.containingFile;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      return var2 * 31 + var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("LibraryGlideModuleData(name=");
      var1.append(this.name);
      var1.append(", containingFile=");
      var1.append(this.containingFile);
      var1.append(')');
      return var1.toString();
   }

   @Metadata(
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"},
      d2 = {"Lcom/bumptech/glide/annotation/ksp/LibraryGlideModuleData$LibraryModuleName;", "", "qualifiedName", "", "(Ljava/lang/String;)V", "getQualifiedName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "javalib"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class LibraryModuleName {
      private final String qualifiedName;

      public LibraryModuleName(String var1) {
         Intrinsics.checkNotNullParameter(var1, "qualifiedName");
         super();
         this.qualifiedName = var1;
      }

      // $FF: synthetic method
      public static LibraryModuleName copy$default(LibraryModuleName var0, String var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.qualifiedName;
         }

         return var0.copy(var1);
      }

      public final String component1() {
         return this.qualifiedName;
      }

      public final LibraryModuleName copy(String var1) {
         Intrinsics.checkNotNullParameter(var1, "qualifiedName");
         return new LibraryModuleName(var1);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof LibraryModuleName)) {
            return false;
         } else {
            LibraryModuleName var2 = (LibraryModuleName)var1;
            return Intrinsics.areEqual(this.qualifiedName, var2.qualifiedName);
         }
      }

      public final String getQualifiedName() {
         return this.qualifiedName;
      }

      public int hashCode() {
         return this.qualifiedName.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("LibraryModuleName(qualifiedName=");
         var1.append(this.qualifiedName);
         var1.append(')');
         return var1.toString();
      }
   }
}
