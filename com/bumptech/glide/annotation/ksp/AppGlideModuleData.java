package com.bumptech.glide.annotation.ksp;

import com.google.devtools.ksp.symbol.KSDeclaration;
import com.squareup.kotlinpoet.ClassName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0080\b\u0018\u00002\u00020\u0001:\u0001\u001eB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0002\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\bHÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001f"},
   d2 = {"Lcom/bumptech/glide/annotation/ksp/AppGlideModuleData;", "", "name", "Lcom/squareup/kotlinpoet/ClassName;", "constructor", "Lcom/bumptech/glide/annotation/ksp/AppGlideModuleData$Constructor;", "allowedLibraryGlideModuleNames", "", "", "sources", "Lcom/google/devtools/ksp/symbol/KSDeclaration;", "(Lcom/squareup/kotlinpoet/ClassName;Lcom/bumptech/glide/annotation/ksp/AppGlideModuleData$Constructor;Ljava/util/List;Ljava/util/List;)V", "getAllowedLibraryGlideModuleNames", "()Ljava/util/List;", "getConstructor", "()Lcom/bumptech/glide/annotation/ksp/AppGlideModuleData$Constructor;", "getName", "()Lcom/squareup/kotlinpoet/ClassName;", "getSources", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Constructor", "javalib"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AppGlideModuleData {
   private final List<String> allowedLibraryGlideModuleNames;
   private final Constructor constructor;
   private final ClassName name;
   private final List<KSDeclaration> sources;

   public AppGlideModuleData(ClassName var1, Constructor var2, List<String> var3, List<? extends KSDeclaration> var4) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "constructor");
      Intrinsics.checkNotNullParameter(var3, "allowedLibraryGlideModuleNames");
      Intrinsics.checkNotNullParameter(var4, "sources");
      super();
      this.name = var1;
      this.constructor = var2;
      this.allowedLibraryGlideModuleNames = var3;
      this.sources = var4;
   }

   // $FF: synthetic method
   public static AppGlideModuleData copy$default(AppGlideModuleData var0, ClassName var1, Constructor var2, List var3, List var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.name;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.constructor;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.allowedLibraryGlideModuleNames;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.sources;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final ClassName component1() {
      return this.name;
   }

   public final Constructor component2() {
      return this.constructor;
   }

   public final List<String> component3() {
      return this.allowedLibraryGlideModuleNames;
   }

   public final List<KSDeclaration> component4() {
      return this.sources;
   }

   public final AppGlideModuleData copy(ClassName var1, Constructor var2, List<String> var3, List<? extends KSDeclaration> var4) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "constructor");
      Intrinsics.checkNotNullParameter(var3, "allowedLibraryGlideModuleNames");
      Intrinsics.checkNotNullParameter(var4, "sources");
      return new AppGlideModuleData(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AppGlideModuleData)) {
         return false;
      } else {
         AppGlideModuleData var2 = (AppGlideModuleData)var1;
         if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.constructor, var2.constructor)) {
            return false;
         } else if (!Intrinsics.areEqual(this.allowedLibraryGlideModuleNames, var2.allowedLibraryGlideModuleNames)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.sources, var2.sources);
         }
      }
   }

   public final List<String> getAllowedLibraryGlideModuleNames() {
      return this.allowedLibraryGlideModuleNames;
   }

   public final Constructor getConstructor() {
      return this.constructor;
   }

   public final ClassName getName() {
      return this.name;
   }

   public final List<KSDeclaration> getSources() {
      return this.sources;
   }

   public int hashCode() {
      return ((this.name.hashCode() * 31 + this.constructor.hashCode()) * 31 + this.allowedLibraryGlideModuleNames.hashCode()) * 31 + this.sources.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("AppGlideModuleData(name=");
      var1.append(this.name);
      var1.append(", constructor=");
      var1.append(this.constructor);
      var1.append(", allowedLibraryGlideModuleNames=");
      var1.append(this.allowedLibraryGlideModuleNames);
      var1.append(", sources=");
      var1.append(this.sources);
      var1.append(')');
      return var1.toString();
   }

   @Metadata(
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"},
      d2 = {"Lcom/bumptech/glide/annotation/ksp/AppGlideModuleData$Constructor;", "", "hasContext", "", "(Z)V", "getHasContext", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "javalib"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Constructor {
      private final boolean hasContext;

      public Constructor(boolean var1) {
         this.hasContext = var1;
      }

      // $FF: synthetic method
      public static Constructor copy$default(Constructor var0, boolean var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.hasContext;
         }

         return var0.copy(var1);
      }

      public final boolean component1() {
         return this.hasContext;
      }

      public final Constructor copy(boolean var1) {
         return new Constructor(var1);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Constructor)) {
            return false;
         } else {
            Constructor var2 = (Constructor)var1;
            return this.hasContext == var2.hasContext;
         }
      }

      public final boolean getHasContext() {
         return this.hasContext;
      }

      public int hashCode() {
         byte var2 = this.hasContext;
         byte var1 = var2;
         if (var2 != 0) {
            var1 = 1;
         }

         return var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Constructor(hasContext=");
         var1.append(this.hasContext);
         var1.append(')');
         return var1.toString();
      }
   }
}
