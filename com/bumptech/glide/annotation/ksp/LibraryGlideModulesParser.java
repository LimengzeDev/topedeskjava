package com.bumptech.glide.annotation.ksp;

import com.google.devtools.ksp.processing.KSPLogger;
import com.google.devtools.ksp.processing.SymbolProcessorEnvironment;
import com.google.devtools.ksp.processing.KSPLogger.DefaultImpls;
import com.google.devtools.ksp.symbol.KSClassDeclaration;
import com.google.devtools.ksp.symbol.KSName;
import com.google.devtools.ksp.symbol.KSNode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.GroupingKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"},
   d2 = {"Lcom/bumptech/glide/annotation/ksp/LibraryGlideModulesParser;", "", "environment", "Lcom/google/devtools/ksp/processing/SymbolProcessorEnvironment;", "libraryGlideModules", "", "Lcom/google/devtools/ksp/symbol/KSClassDeclaration;", "(Lcom/google/devtools/ksp/processing/SymbolProcessorEnvironment;Ljava/util/List;)V", "parseUnique", "Lcom/bumptech/glide/annotation/ksp/LibraryGlideModuleData;", "javalib"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class LibraryGlideModulesParser {
   private final SymbolProcessorEnvironment environment;
   private final List<KSClassDeclaration> libraryGlideModules;

   public LibraryGlideModulesParser(SymbolProcessorEnvironment var1, List<? extends KSClassDeclaration> var2) {
      Intrinsics.checkNotNullParameter(var1, "environment");
      Intrinsics.checkNotNullParameter(var2, "libraryGlideModules");
      super();
      this.environment = var1;
      this.libraryGlideModules = var2;
      if (!(((Collection)var2).isEmpty() ^ true)) {
         throw new IllegalArgumentException("Failed requirement.".toString());
      }
   }

   public final List<LibraryGlideModuleData> parseUnique() {
      Iterable var4 = (Iterable)this.libraryGlideModules;
      Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
      Iterator var9 = var4.iterator();

      while(var9.hasNext()) {
         KSClassDeclaration var5 = (KSClassDeclaration)var9.next();
         KSName var6 = var5.getQualifiedName();
         Intrinsics.checkNotNull(var6);
         var3.add(new LibraryGlideModuleData(new LibraryGlideModuleData.LibraryModuleName(var6.asString()), var5.getContainingFile()));
      }

      var4 = (Iterable)CollectionsKt.toList((Iterable)((List)var3));
      Map var15 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var4, 10)), 16)));
      Iterator var7 = var4.iterator();

      while(var7.hasNext()) {
         Object var11 = var7.next();
         var15.put(((LibraryGlideModuleData)var11).getName(), var11);
      }

      List var8 = CollectionsKt.toList((Iterable)var15.values());
      if (var8.size() != this.libraryGlideModules.size()) {
         Map var13 = GroupingKt.eachCount((Grouping)(new Grouping<LibraryGlideModuleData, String>(var4) {
            final Iterable $this_groupingBy;

            public {
               this.$this_groupingBy = var1;
            }

            public String keyOf(LibraryGlideModuleData var1) {
               return ((LibraryGlideModuleData)var1).getName().getQualifiedName();
            }

            public Iterator<LibraryGlideModuleData> sourceIterator() {
               return this.$this_groupingBy.iterator();
            }
         }));
         Map var10 = (Map)(new LinkedHashMap());
         Iterator var14 = var13.entrySet().iterator();

         while(true) {
            boolean var2 = var14.hasNext();
            boolean var1 = false;
            if (!var2) {
               List var16 = CollectionsKt.toList((Iterable)var10.keySet());
               KSPLogger var12 = this.environment.getLogger();
               String var17 = String.format("LibraryGlideModules %s are included more than once, keeping only one!", Arrays.copyOf(new Object[]{var16}, 1));
               Intrinsics.checkNotNullExpressionValue(var17, "format(this, *args)");
               DefaultImpls.warn$default(var12, var17, (KSNode)null, 2, (Object)null);
               break;
            }

            Map.Entry var18 = (Map.Entry)var14.next();
            if (((Number)var18.getValue()).intValue() > 1) {
               var1 = true;
            }

            if (var1) {
               var10.put(var18.getKey(), var18.getValue());
            }
         }
      }

      return var8;
   }
}
