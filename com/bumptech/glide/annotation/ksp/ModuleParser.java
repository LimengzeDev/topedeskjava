package com.bumptech.glide.annotation.ksp;

import com.google.devtools.ksp.symbol.KSClassDeclaration;
import com.google.devtools.ksp.symbol.KSNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0000¢\u0006\u0002\b\u000bJ\u0014\u0010\f\u001a\u00020\r*\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"},
   d2 = {"Lcom/bumptech/glide/annotation/ksp/ModuleParser;", "", "()V", "APP_MODULE_QUALIFIED_NAME", "", "LIBRARY_MODULE_QUALIFIED_NAME", "extractGlideModules", "Lcom/bumptech/glide/annotation/ksp/ModuleParser$GlideModules;", "annotatedModules", "", "Lcom/google/devtools/ksp/symbol/KSNode;", "extractGlideModules$javalib", "hasSuperType", "", "Lcom/google/devtools/ksp/symbol/KSClassDeclaration;", "superTypeQualifiedName", "GlideModules", "javalib"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ModuleParser {
   private static final String APP_MODULE_QUALIFIED_NAME = "com.bumptech.glide.module.AppGlideModule";
   public static final ModuleParser INSTANCE = new ModuleParser();
   private static final String LIBRARY_MODULE_QUALIFIED_NAME = "com.bumptech.glide.module.LibraryGlideModule";

   private ModuleParser() {
   }

   private final boolean hasSuperType(KSClassDeclaration var1, String var2) {
      Sequence var6 = SequencesKt.map(var1.getSuperTypes(), (Function1)null.INSTANCE);
      boolean var4 = SequencesKt.contains(SequencesKt.map(var6, (Function1)null.INSTANCE), var2);
      boolean var3 = true;
      if (!var4) {
         Iterator var5 = SequencesKt.filterIsInstance(var6, KSClassDeclaration.class).iterator();

         do {
            if (!var5.hasNext()) {
               var3 = false;
               break;
            }

            var1 = (KSClassDeclaration)var5.next();
         } while(!INSTANCE.hasSuperType(var1, var2));
      }

      return var3;
   }

   public final GlideModules extractGlideModules$javalib(List<? extends KSNode> var1) {
      Intrinsics.checkNotNullParameter(var1, "annotatedModules");
      List var4 = CollectionsKt.listOf(new String[]{"com.bumptech.glide.module.AppGlideModule", "com.bumptech.glide.module.LibraryGlideModule"});
      Iterable var2 = (Iterable)var1;
      Collection var9 = (Collection)(new ArrayList());
      Iterator var12 = var2.iterator();

      while(var12.hasNext()) {
         Object var3 = var12.next();
         if (var3 instanceof KSClassDeclaration) {
            var9.add(var3);
         }
      }

      Iterable var10 = (Iterable)((List)var9);
      Map var15 = (Map)(new LinkedHashMap());

      Object var5;
      Object var11;
      for(Iterator var6 = var10.iterator(); var6.hasNext(); ((List)var11).add(var5)) {
         var5 = var6.next();
         KSClassDeclaration var8 = (KSClassDeclaration)var5;
         Iterator var7 = ((Iterable)var4).iterator();

         String var13;
         do {
            if (!var7.hasNext()) {
               var11 = null;
               break;
            }

            var11 = var7.next();
            var13 = (String)var11;
         } while(!INSTANCE.hasSuperType(var8, var13));

         String var19 = (String)var11;
         Object var14 = var15.get(var19);
         var11 = var14;
         if (var14 == null) {
            var11 = (List)(new ArrayList());
            var15.put(var19, var11);
         }
      }

      var10 = (Iterable)var4;
      Collection var17 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var10, 10)));

      for(Iterator var18 = var10.iterator(); var18.hasNext(); var17.add(var1)) {
         List var16 = (List)var15.get((String)var18.next());
         var1 = var16;
         if (var16 == null) {
            var1 = CollectionsKt.emptyList();
         }
      }

      var1 = (List)var17;
      return new GlideModules((List)var1.get(0), (List)var1.get(1));
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0006J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J)\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"},
      d2 = {"Lcom/bumptech/glide/annotation/ksp/ModuleParser$GlideModules;", "", "appModules", "", "Lcom/google/devtools/ksp/symbol/KSClassDeclaration;", "libraryModules", "(Ljava/util/List;Ljava/util/List;)V", "getAppModules", "()Ljava/util/List;", "getLibraryModules", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "javalib"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class GlideModules {
      private final List<KSClassDeclaration> appModules;
      private final List<KSClassDeclaration> libraryModules;

      public GlideModules(List<? extends KSClassDeclaration> var1, List<? extends KSClassDeclaration> var2) {
         Intrinsics.checkNotNullParameter(var1, "appModules");
         Intrinsics.checkNotNullParameter(var2, "libraryModules");
         super();
         this.appModules = var1;
         this.libraryModules = var2;
      }

      // $FF: synthetic method
      public static GlideModules copy$default(GlideModules var0, List var1, List var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.appModules;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.libraryModules;
         }

         return var0.copy(var1, var2);
      }

      public final List<KSClassDeclaration> component1() {
         return this.appModules;
      }

      public final List<KSClassDeclaration> component2() {
         return this.libraryModules;
      }

      public final GlideModules copy(List<? extends KSClassDeclaration> var1, List<? extends KSClassDeclaration> var2) {
         Intrinsics.checkNotNullParameter(var1, "appModules");
         Intrinsics.checkNotNullParameter(var2, "libraryModules");
         return new GlideModules(var1, var2);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof GlideModules)) {
            return false;
         } else {
            GlideModules var2 = (GlideModules)var1;
            if (!Intrinsics.areEqual(this.appModules, var2.appModules)) {
               return false;
            } else {
               return Intrinsics.areEqual(this.libraryModules, var2.libraryModules);
            }
         }
      }

      public final List<KSClassDeclaration> getAppModules() {
         return this.appModules;
      }

      public final List<KSClassDeclaration> getLibraryModules() {
         return this.libraryModules;
      }

      public int hashCode() {
         return this.appModules.hashCode() * 31 + this.libraryModules.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("GlideModules(appModules=");
         var1.append(this.appModules);
         var1.append(", libraryModules=");
         var1.append(this.libraryModules);
         var1.append(')');
         return var1.toString();
      }
   }
}
