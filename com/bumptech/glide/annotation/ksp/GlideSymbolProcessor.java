package com.bumptech.glide.annotation.ksp;

import com.google.devtools.ksp.UtilsKt;
import com.google.devtools.ksp.processing.CodeGenerator;
import com.google.devtools.ksp.processing.Dependencies;
import com.google.devtools.ksp.processing.KSPLogger;
import com.google.devtools.ksp.processing.Resolver;
import com.google.devtools.ksp.processing.SymbolProcessor;
import com.google.devtools.ksp.processing.SymbolProcessorEnvironment;
import com.google.devtools.ksp.processing.KSPLogger.DefaultImpls;
import com.google.devtools.ksp.symbol.KSAnnotated;
import com.google.devtools.ksp.symbol.KSClassDeclaration;
import com.google.devtools.ksp.symbol.KSDeclaration;
import com.google.devtools.ksp.symbol.KSFile;
import com.google.devtools.ksp.symbol.KSNode;
import com.squareup.kotlinpoet.FileSpec;
import java.io.Closeable;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;

@Metadata(
   d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010\r\u001a\u00020\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0002J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\t\u001a\u00020\nH\u0016J@\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u000f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u000fH\u0002J\u001e\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"},
   d2 = {"Lcom/bumptech/glide/annotation/ksp/GlideSymbolProcessor;", "Lcom/google/devtools/ksp/processing/SymbolProcessor;", "environment", "Lcom/google/devtools/ksp/processing/SymbolProcessorEnvironment;", "(Lcom/google/devtools/ksp/processing/SymbolProcessorEnvironment;)V", "isAppGlideModuleGenerated", "", "parseAppGlideModuleAndIndexesAndWriteGeneratedAppGlideModule", "", "resolver", "Lcom/google/devtools/ksp/processing/Resolver;", "appGlideModule", "Lcom/google/devtools/ksp/symbol/KSClassDeclaration;", "parseLibraryModulesAndWriteIndex", "libraryGlideModuleClassDeclarations", "", "process", "Lcom/google/devtools/ksp/symbol/KSAnnotated;", "processChecked", "symbols", "Lkotlin/sequences/Sequence;", "validSymbols", "invalidSymbols", "writeFile", "file", "Lcom/squareup/kotlinpoet/FileSpec;", "sources", "Lcom/google/devtools/ksp/symbol/KSFile;", "javalib"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class GlideSymbolProcessor implements SymbolProcessor {
   private final SymbolProcessorEnvironment environment;
   private boolean isAppGlideModuleGenerated;

   public GlideSymbolProcessor(SymbolProcessorEnvironment var1) {
      Intrinsics.checkNotNullParameter(var1, "environment");
      super();
      this.environment = var1;
   }

   private final void parseAppGlideModuleAndIndexesAndWriteGeneratedAppGlideModule(Resolver var1, KSClassDeclaration var2) {
      AppGlideModuleData var3 = (new AppGlideModuleParser(this.environment, var1, var2)).parseAppGlideModule();
      FileSpec var6 = (new AppGlideModuleGenerator(var3)).generateAppGlideModule();
      Iterable var4 = (Iterable)var3.getSources();
      Collection var8 = (Collection)(new ArrayList());
      Iterator var5 = var4.iterator();

      while(var5.hasNext()) {
         KSFile var10 = ((KSDeclaration)var5.next()).getContainingFile();
         if (var10 != null) {
            var8.add(var10);
         }
      }

      List var9 = CollectionsKt.toMutableList((Collection)((List)var8));
      if (var2.getContainingFile() != null) {
         KSFile var7 = var2.getContainingFile();
         Intrinsics.checkNotNull(var7);
         var9.add(var7);
      }

      this.writeFile(var6, var9);
   }

   private final void parseLibraryModulesAndWriteIndex(List<? extends KSClassDeclaration> var1) {
      var1 = (new LibraryGlideModulesParser(this.environment, var1)).parseUnique();
      IndexGenerator var2 = IndexGenerator.INSTANCE;
      Iterable var5 = (Iterable)var1;
      Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
      Iterator var4 = var5.iterator();

      while(var4.hasNext()) {
         var3.add(((LibraryGlideModuleData)var4.next()).getName());
      }

      FileSpec var7 = var2.generate((List)var3);
      var3 = (Collection)(new ArrayList());
      Iterator var6 = var5.iterator();

      while(var6.hasNext()) {
         KSFile var8 = ((LibraryGlideModuleData)var6.next()).getContainingFile();
         if (var8 != null) {
            var3.add(var8);
         }
      }

      this.writeFile(var7, (List)var3);
   }

   private final List<KSAnnotated> processChecked(Resolver var1, Sequence<? extends KSAnnotated> var2, List<? extends KSAnnotated> var3, List<? extends KSAnnotated> var4) {
      KSPLogger var6 = this.environment.getLogger();
      StringBuilder var5 = new StringBuilder();
      var5.append("Found symbols, valid: ");
      var5.append(var3);
      var5.append(", invalid: ");
      var5.append(var4);
      DefaultImpls.logging$default(var6, var5.toString(), (KSNode)null, 2, (Object)null);
      ModuleParser.GlideModules var11 = ModuleParser.INSTANCE.extractGlideModules$javalib(var3);
      List var13 = var11.component1();
      List var12 = var11.component2();
      String var7;
      if (var12.size() + var13.size() == ((Collection)var3).size()) {
         if (var13.size() <= 1) {
            KSPLogger var9 = this.environment.getLogger();
            StringBuilder var10 = new StringBuilder();
            var10.append("Found AppGlideModules: ");
            var10.append(var13);
            var10.append(", LibraryGlideModules: ");
            var10.append(var12);
            DefaultImpls.logging$default(var9, var10.toString(), (KSNode)null, 2, (Object)null);
            if (((Collection)var12).isEmpty() ^ true) {
               if (!this.isAppGlideModuleGenerated) {
                  this.parseLibraryModulesAndWriteIndex(var12);
                  return CollectionsKt.plus((Collection)var4, (Iterable)var13);
               } else {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("Found ");
                  var8.append(var12);
                  var8.append(" LibraryGlideModules after processing the AppGlideModule.\n            If you generated these LibraryGlideModules via another annotation processing, either\n            don't or also generate the AppGlideModule and do so in the same round as the \n            LibraryGlideModules or in a subsequent round");
                  throw new InvalidGlideSourceException(var8.toString());
               }
            } else {
               if (((Collection)var13).isEmpty() ^ true) {
                  this.parseAppGlideModuleAndIndexesAndWriteGeneratedAppGlideModule(var1, (KSClassDeclaration)CollectionsKt.single(var13));
               }

               return var4;
            }
         } else {
            var7 = String.format("You can have at most one AppGlideModule, but found: %s", Arrays.copyOf(new Object[]{var13}, 1));
            Intrinsics.checkNotNullExpressionValue(var7, "format(this, *args)");
            throw new InvalidGlideSourceException(var7);
         }
      } else {
         var7 = String.format("@GlideModule annotated classes must implement AppGlideModule or LibraryGlideModule: %s", Arrays.copyOf(new Object[]{SequencesKt.toList(SequencesKt.map(SequencesKt.filter(var2, (Function1)(new Function1<KSAnnotated, Boolean>(var12, var13) {
            final List<KSClassDeclaration> $appGlideModules;
            final List<KSClassDeclaration> $libraryGlideModules;

            {
               this.$libraryGlideModules = var1;
               this.$appGlideModules = var2;
            }

            public final Boolean invoke(KSAnnotated var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               boolean var2;
               if (!CollectionsKt.contains((Iterable)this.$libraryGlideModules, var1) && !CollectionsKt.contains((Iterable)this.$appGlideModules, var1)) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               return var2;
            }
         })), (Function1)null.INSTANCE))}, 1));
         Intrinsics.checkNotNullExpressionValue(var7, "format(this, *args)");
         throw new InvalidGlideSourceException(var7);
      }
   }

   private final void writeFile(FileSpec var1, List<? extends KSFile> var2) {
      CodeGenerator var3 = this.environment.getCodeGenerator();
      Object[] var11 = ((Collection)var2).toArray(new KSFile[0]);
      Intrinsics.checkNotNull(var11, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      KSFile[] var12 = (KSFile[])var11;
      Closeable var13 = (Closeable)(new OutputStreamWriter(com.google.devtools.ksp.processing.CodeGenerator.DefaultImpls.createNewFile$default(var3, new Dependencies(false, (KSFile[])Arrays.copyOf(var12, var12.length)), var1.getPackageName(), var1.getName(), (String)null, 8, (Object)null), Charsets.UTF_8));

      try {
         var1.writeTo((Appendable)((OutputStreamWriter)var13));
         Unit var14 = Unit.INSTANCE;
      } catch (Throwable var9) {
         Throwable var10 = var9;

         try {
            throw var10;
         } finally {
            CloseableKt.closeFinally(var13, var9);
         }
      }

      CloseableKt.closeFinally(var13, (Throwable)null);
      KSPLogger var16 = this.environment.getLogger();
      StringBuilder var15 = new StringBuilder();
      var15.append("Wrote file: ");
      var15.append(var1);
      DefaultImpls.logging$default(var16, var15.toString(), (KSNode)null, 2, (Object)null);
   }

   public void finish() {
      com.google.devtools.ksp.processing.SymbolProcessor.DefaultImpls.finish(this);
   }

   public void onError() {
      com.google.devtools.ksp.processing.SymbolProcessor.DefaultImpls.onError(this);
   }

   public List<KSAnnotated> process(Resolver var1) {
      Intrinsics.checkNotNullParameter(var1, "resolver");
      Sequence var3 = com.google.devtools.ksp.processing.Resolver.DefaultImpls.getSymbolsWithAnnotation$default(var1, "com.bumptech.glide.annotation.GlideModule", false, 2, (Object)null);
      ArrayList var2 = new ArrayList();
      ArrayList var4 = new ArrayList();
      Iterator var5 = var3.iterator();

      while(var5.hasNext()) {
         Object var6 = var5.next();
         if (UtilsKt.validate$default((KSNode)((KSAnnotated)var6), (Function2)null, 1, (Object)null)) {
            var2.add(var6);
         } else {
            var4.add(var6);
         }
      }

      List var9 = TuplesKt.toList(new Pair(var2, var4));
      List var10 = (List)var9.get(0);
      var9 = (List)var9.get(1);

      List var8;
      try {
         var8 = this.processChecked(var1, var3, var10, var9);
      } catch (InvalidGlideSourceException var7) {
         DefaultImpls.error$default(this.environment.getLogger(), var7.getUserMessage(), (KSNode)null, 2, (Object)null);
         var8 = var9;
      }

      return var8;
   }
}
