package com.bumptech.glide.annotation.ksp;

import com.bumptech.glide.annotation.Excludes;
import com.google.devtools.ksp.UtilsKt;
import com.google.devtools.ksp.processing.KSPLogger;
import com.google.devtools.ksp.processing.Resolver;
import com.google.devtools.ksp.processing.SymbolProcessorEnvironment;
import com.google.devtools.ksp.processing.KSPLogger.DefaultImpls;
import com.google.devtools.ksp.symbol.KSAnnotation;
import com.google.devtools.ksp.symbol.KSClassDeclaration;
import com.google.devtools.ksp.symbol.KSDeclaration;
import com.google.devtools.ksp.symbol.KSFunctionDeclaration;
import com.google.devtools.ksp.symbol.KSName;
import com.google.devtools.ksp.symbol.KSNode;
import com.google.devtools.ksp.symbol.KSType;
import com.google.devtools.ksp.symbol.KSValueArgument;
import com.google.devtools.ksp.symbol.KSValueParameter;
import com.squareup.kotlinpoet.ClassName;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u000223B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0002J0\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0011\u001a\u00020\u000b2\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\u0013H\u0002J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\nH\u0002J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\nH\u0002J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00172\u0006\u0010\u001f\u001a\u00020 H\u0002J!\u0010!\u001a\n\u0012\u0004\u0012\u0002H\"\u0018\u00010\n\"\u0006\b\u0000\u0010\"\u0018\u0001*\u0006\u0012\u0002\b\u00030\nH\u0082\bJ\u0018\u0010#\u001a\u0004\u0018\u00010 *\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u000bH\u0002J\u001e\u0010#\u001a\u0004\u0018\u00010 *\u00020\r2\u000e\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020'0&H\u0002J\u000e\u0010(\u001a\u0004\u0018\u00010 *\u00020\rH\u0002J\u000e\u0010)\u001a\u0004\u0018\u00010 *\u00020\rH\u0002J\u000e\u0010*\u001a\u0004\u0018\u00010 *\u00020\rH\u0002J\f\u0010+\u001a\u00020,*\u00020-H\u0002J\u0012\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\u00020 H\u0002J\f\u0010/\u001a\u00020,*\u000200H\u0002J\u001d\u00101\u001a\n\u0012\u0004\u0012\u0002H\"\u0018\u00010\n\"\u0006\b\u0000\u0010\"\u0018\u0001*\u00020 H\u0082\bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"},
   d2 = {"Lcom/bumptech/glide/annotation/ksp/AppGlideModuleParser;", "", "environment", "Lcom/google/devtools/ksp/processing/SymbolProcessorEnvironment;", "resolver", "Lcom/google/devtools/ksp/processing/Resolver;", "appGlideModuleClass", "Lcom/google/devtools/ksp/symbol/KSClassDeclaration;", "(Lcom/google/devtools/ksp/processing/SymbolProcessorEnvironment;Lcom/google/devtools/ksp/processing/Resolver;Lcom/google/devtools/ksp/symbol/KSClassDeclaration;)V", "extractGlideModulesFromJavaIndexAnnotation", "", "", "index", "Lcom/google/devtools/ksp/symbol/KSDeclaration;", "extractGlideModulesFromKspIndexAnnotation", "getAllLibraryNamesFromIndexes", "Lcom/bumptech/glide/annotation/ksp/AppGlideModuleParser$IndexAndLibraryModuleNames;", "packageName", "extractLibraryModuleNamesFromIndex", "Lkotlin/Function1;", "getAllLibraryNamesFromJavaIndexes", "getAllLibraryNamesFromKspIndexes", "getExcludedGlideModuleClassNames", "", "getIndexesAndLibraryGlideModuleNames", "Lcom/bumptech/glide/annotation/ksp/AppGlideModuleParser$IndexFilesAndLibraryModuleNames;", "parseAppGlideModule", "Lcom/bumptech/glide/annotation/ksp/AppGlideModuleData;", "parseAppGlideModuleConstructorOrThrow", "Lcom/bumptech/glide/annotation/ksp/AppGlideModuleData$Constructor;", "parseExcludesAnnotationArgumentsOrNull", "excludesAnnotation", "Lcom/google/devtools/ksp/symbol/KSAnnotation;", "asListGivenTypeOfOrNull", "T", "atMostOneAnnotation", "annotationQualifiedName", "annotation", "Lkotlin/reflect/KClass;", "", "atMostOneExcludesAnnotation", "atMostOneJavaIndexAnnotation", "atMostOneKspIndexAnnotation", "extendsLibraryGlideModule", "", "Lcom/google/devtools/ksp/symbol/KSType;", "getModuleArgumentValues", "hasSingleContextParameter", "Lcom/google/devtools/ksp/symbol/KSFunctionDeclaration;", "valueArgumentList", "IndexAndLibraryModuleNames", "IndexFilesAndLibraryModuleNames", "javalib"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AppGlideModuleParser {
   private final KSClassDeclaration appGlideModuleClass;
   private final SymbolProcessorEnvironment environment;
   private final Resolver resolver;

   public AppGlideModuleParser(SymbolProcessorEnvironment var1, Resolver var2, KSClassDeclaration var3) {
      Intrinsics.checkNotNullParameter(var1, "environment");
      Intrinsics.checkNotNullParameter(var2, "resolver");
      Intrinsics.checkNotNullParameter(var3, "appGlideModuleClass");
      super();
      this.environment = var1;
      this.resolver = var2;
      this.appGlideModuleClass = var3;
   }

   // $FF: synthetic method
   private final <T> List<T> asListGivenTypeOfOrNull(List<?> var1) {
      Iterable var5 = (Iterable)var1;
      Intrinsics.reifiedOperationMarker(4, "T");
      Class var3 = Object.class;
      Class var4 = (Class)var3;
      List var6 = CollectionsKt.filterIsInstance(var5, var3);
      List var7 = (List)var6;
      boolean var2;
      if (var6.size() == var1.size()) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var1 = var6;
      } else {
         var1 = null;
      }

      var6 = (List)var1;
      return var1;
   }

   private final KSAnnotation atMostOneAnnotation(KSDeclaration var1, String var2) {
      List var3 = SequencesKt.toList(SequencesKt.filter(var1.getAnnotations(), (Function1)(new Function1<KSAnnotation, Boolean>(var2) {
         final String $annotationQualifiedName;

         {
            this.$annotationQualifiedName = var1;
         }

         public final Boolean invoke(KSAnnotation var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            String var3 = this.$annotationQualifiedName;
            boolean var2;
            if (var3 != null) {
               KSName var4 = var1.getAnnotationType().resolve().getDeclaration().getQualifiedName();
               String var5;
               if (var4 != null) {
                  var5 = var4.asString();
               } else {
                  var5 = null;
               }

               var2 = var3.equals(var5);
            } else {
               var2 = false;
            }

            return var2;
         }
      })));
      if (var3.size() <= 1) {
         return (KSAnnotation)CollectionsKt.singleOrNull(var3);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Expected 0 or 1 ");
         var4.append(var2);
         var4.append(" annotations on ");
         var4.append(var1.getQualifiedName());
         var4.append(", but found: \n          ");
         var4.append(var3.size());
         throw new InvalidGlideSourceException(var4.toString());
      }
   }

   private final KSAnnotation atMostOneAnnotation(KSDeclaration var1, KClass<? extends Annotation> var2) {
      return this.atMostOneAnnotation(var1, var2.getQualifiedName());
   }

   private final KSAnnotation atMostOneExcludesAnnotation(KSDeclaration var1) {
      return this.atMostOneAnnotation(var1, Reflection.getOrCreateKotlinClass(Excludes.class));
   }

   private final KSAnnotation atMostOneJavaIndexAnnotation(KSDeclaration var1) {
      return this.atMostOneAnnotation(var1, "com.bumptech.glide.annotation.compiler.Index");
   }

   private final KSAnnotation atMostOneKspIndexAnnotation(KSDeclaration var1) {
      return this.atMostOneAnnotation(var1, Reflection.getOrCreateKotlinClass(Index.class));
   }

   private final boolean extendsLibraryGlideModule(KSType var1) {
      int var2 = ModuleParser.INSTANCE.extractGlideModules$javalib(CollectionsKt.listOf(var1.getDeclaration())).getLibraryModules().size();
      boolean var3 = true;
      if (var2 != 1) {
         var3 = false;
      }

      return var3;
   }

   private final List<String> extractGlideModulesFromJavaIndexAnnotation(KSDeclaration var1) {
      KSAnnotation var2 = this.atMostOneJavaIndexAnnotation(var1);
      return var2 == null ? CollectionsKt.emptyList() : CollectionsKt.toList((Iterable)this.getModuleArgumentValues(var2));
   }

   private final List<String> extractGlideModulesFromKspIndexAnnotation(KSDeclaration var1) {
      KSAnnotation var2 = this.atMostOneKspIndexAnnotation(var1);
      return var2 == null ? CollectionsKt.emptyList() : CollectionsKt.toList((Iterable)this.getModuleArgumentValues(var2));
   }

   private final List<IndexAndLibraryModuleNames> getAllLibraryNamesFromIndexes(String var1, Function1<? super KSDeclaration, ? extends List<String>> var2) {
      List var3 = CollectionsKt.createListBuilder();
      Iterator var6 = this.resolver.getDeclarationsFromPackage(var1).iterator();

      while(var6.hasNext()) {
         KSDeclaration var8 = (KSDeclaration)var6.next();
         List var4 = (List)var2.invoke(var8);
         if (((Collection)var4).isEmpty() ^ true) {
            KSPLogger var7 = this.environment.getLogger();
            StringBuilder var5 = new StringBuilder();
            var5.append("Found index annotation: ");
            var5.append(var8);
            var5.append(" with modules: ");
            var5.append(var4);
            DefaultImpls.info$default(var7, var5.toString(), (KSNode)null, 2, (Object)null);
            var3.add(new IndexAndLibraryModuleNames(var8, var4));
         }
      }

      return CollectionsKt.build(var3);
   }

   private final List<IndexAndLibraryModuleNames> getAllLibraryNamesFromJavaIndexes() {
      return this.getAllLibraryNamesFromIndexes(GlideSymbolProcessorConstants.INSTANCE.getJAVA_ANNOTATION_PACKAGE_NAME(), (Function1)(new Function1<KSDeclaration, List<? extends String>>(this) {
         final AppGlideModuleParser this$0;

         {
            this.this$0 = var1;
         }

         public final List<String> invoke(KSDeclaration var1) {
            Intrinsics.checkNotNullParameter(var1, "index");
            return this.this$0.extractGlideModulesFromJavaIndexAnnotation(var1);
         }
      }));
   }

   private final List<IndexAndLibraryModuleNames> getAllLibraryNamesFromKspIndexes() {
      return this.getAllLibraryNamesFromIndexes(GlideSymbolProcessorConstants.INSTANCE.getPACKAGE_NAME(), (Function1)(new Function1<KSDeclaration, List<? extends String>>(this) {
         final AppGlideModuleParser this$0;

         {
            this.this$0 = var1;
         }

         public final List<String> invoke(KSDeclaration var1) {
            Intrinsics.checkNotNullParameter(var1, "index");
            return this.this$0.extractGlideModulesFromKspIndexAnnotation(var1);
         }
      }));
   }

   private final Set<String> getExcludedGlideModuleClassNames() {
      KSAnnotation var2 = this.atMostOneExcludesAnnotation((KSDeclaration)this.appGlideModuleClass);
      if (var2 == null) {
         return SetsKt.emptySet();
      } else {
         KSPLogger var3 = this.environment.getLogger();
         StringBuilder var1 = new StringBuilder();
         var1.append("Found excludes annotation arguments: ");
         var1.append(var2.getArguments());
         String var4 = var1.toString();
         String var5 = null;
         DefaultImpls.logging$default(var3, var4, (KSNode)null, 2, (Object)null);
         Set var6 = this.parseExcludesAnnotationArgumentsOrNull(var2);
         if (var6 == null) {
            KSName var7 = this.appGlideModuleClass.getQualifiedName();
            if (var7 != null) {
               var5 = var7.asString();
            }

            var5 = String.format("\n     @Excludes on %s is invalid. The value argument of your @Excludes annotation must be set to \n     either a single LibraryGlideModule class or a non-empty list of LibraryGlideModule classes. \n     Remove the annotation if you do not wish to exclude any LibraryGlideModules. Include each \n     LibraryGlideModule you do wish to exclude exactly once. Do not put types other than \n     LibraryGlideModules in the argument list", Arrays.copyOf(new Object[]{var5}, 1));
            Intrinsics.checkNotNullExpressionValue(var5, "format(this, *args)");
            throw new InvalidGlideSourceException(var5);
         } else {
            return var6;
         }
      }
   }

   private final IndexFilesAndLibraryModuleNames getIndexesAndLibraryGlideModuleNames() {
      List var3 = (List)(new ArrayList());
      List var4 = (List)(new ArrayList());
      Iterator var2 = CollectionsKt.plus((Collection)this.getAllLibraryNamesFromJavaIndexes(), (Iterable)this.getAllLibraryNamesFromKspIndexes()).iterator();

      while(var2.hasNext()) {
         IndexAndLibraryModuleNames var5 = (IndexAndLibraryModuleNames)var2.next();
         KSDeclaration var1 = var5.component1();
         List var6 = var5.component2();
         var3.add(var1);
         var4.addAll((Collection)var6);
      }

      return new IndexFilesAndLibraryModuleNames(var3, var4);
   }

   private final List<String> getModuleArgumentValues(KSAnnotation var1) {
      Iterator var7 = ((Iterable)var1.getArguments()).iterator();

      boolean var2;
      Object var4;
      Iterable var5;
      while(true) {
         boolean var3 = var7.hasNext();
         var2 = false;
         var5 = null;
         if (var3) {
            Object var6 = var7.next();
            KSName var8 = ((KSValueArgument)var6).getName();
            String var9;
            if (var8 != null) {
               var9 = var8.getShortName();
            } else {
               var9 = null;
            }

            if (!StringsKt.equals$default(var9, "modules", false, 2, (Object)null)) {
               continue;
            }

            var4 = var6;
            break;
         }

         var4 = null;
         break;
      }

      KSValueArgument var11 = (KSValueArgument)var4;
      var4 = var5;
      if (var11 != null) {
         var4 = var11.getValue();
      }

      if (var4 instanceof List) {
         label56: {
            var5 = (Iterable)var4;
            if (!(var5 instanceof Collection) || !((Collection)var5).isEmpty()) {
               Iterator var10 = var5.iterator();

               while(var10.hasNext()) {
                  if (!(var10.next() instanceof String)) {
                     break label56;
                  }
               }
            }

            var2 = true;
         }

         if (var2) {
            return (List)var4;
         }
      }

      StringBuilder var12 = new StringBuilder();
      var12.append("Found an invalid internal Glide index: ");
      var12.append(var1);
      throw new InvalidGlideSourceException(var12.toString());
   }

   private final boolean hasSingleContextParameter(KSFunctionDeclaration var1) {
      int var2 = var1.getParameters().size();
      boolean var3 = true;
      if (var2 == 1) {
         KSName var4 = ((KSValueParameter)CollectionsKt.single(var1.getParameters())).getType().resolve().getDeclaration().getQualifiedName();
         String var5;
         if (var4 != null) {
            var5 = var4.asString();
         } else {
            var5 = null;
         }

         if (Intrinsics.areEqual("android.content.Context", var5)) {
            return var3;
         }
      }

      var3 = false;
      return var3;
   }

   private final AppGlideModuleData.Constructor parseAppGlideModuleConstructorOrThrow() {
      Iterator var4 = UtilsKt.getConstructors(this.appGlideModuleClass).iterator();

      boolean var1;
      boolean var2;
      while(true) {
         boolean var3 = var4.hasNext();
         var2 = true;
         if (var3) {
            if (!((KSFunctionDeclaration)var4.next()).getParameters().isEmpty()) {
               continue;
            }

            var1 = true;
            break;
         }

         var1 = false;
         break;
      }

      var4 = UtilsKt.getConstructors(this.appGlideModuleClass).iterator();

      do {
         if (!var4.hasNext()) {
            var2 = false;
            break;
         }
      } while(!this.hasSingleContextParameter((KSFunctionDeclaration)var4.next()));

      if (!var1 && !var2) {
         throw new InvalidGlideSourceException("Your AppGlideModule must have at least one constructor that has either no parameters or accepts only a Context.");
      } else {
         return new AppGlideModuleData.Constructor(var2);
      }
   }

   private final Set<String> parseExcludesAnnotationArgumentsOrNull(KSAnnotation var1) {
      Object var5;
      KSValueArgument var8;
      String var10;
      label92: {
         var5 = CollectionsKt.singleOrNull(var1.getArguments());
         var8 = (KSValueArgument)var5;
         if (var8 != null) {
            KSName var9 = var8.getName();
            if (var9 != null) {
               var10 = var9.asString();
               break label92;
            }
         }

         var10 = null;
      }

      Object var11;
      if (Intrinsics.areEqual(var10, "value")) {
         var11 = var5;
      } else {
         var11 = null;
      }

      var8 = (KSValueArgument)var11;
      if (var8 != null) {
         var11 = var8.getValue();
      } else {
         var11 = null;
      }

      boolean var2;
      boolean var3;
      List var12;
      List var13;
      label86: {
         boolean var4 = var11 instanceof List;
         var3 = true;
         if (var4) {
            var12 = (List)var11;
            var13 = CollectionsKt.filterIsInstance((Iterable)var12, KSType.class);
            if (var13.size() == var12.size()) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2) {
               break label86;
            }
         } else if (var11 instanceof KSType) {
            var13 = CollectionsKt.listOf(var11);
            break label86;
         }

         var13 = null;
      }

      if (var13 != null && !var13.isEmpty()) {
         Iterable var14;
         label101: {
            var14 = (Iterable)var13;
            if (!(var14 instanceof Collection) || !((Collection)var14).isEmpty()) {
               Iterator var6 = var14.iterator();

               while(var6.hasNext()) {
                  if (this.extendsLibraryGlideModule((KSType)var6.next()) ^ true) {
                     var2 = var3;
                     break label101;
                  }
               }
            }

            var2 = false;
         }

         if (var2) {
            return null;
         } else {
            Collection var16 = (Collection)(new ArrayList());
            Iterator var7 = var14.iterator();

            while(var7.hasNext()) {
               KSName var15 = ((KSType)var7.next()).getDeclaration().getQualifiedName();
               String var17;
               if (var15 != null) {
                  var17 = var15.asString();
               } else {
                  var17 = null;
               }

               if (var17 != null) {
                  var16.add(var17);
               }
            }

            var12 = (List)var16;
            if (var12.size() != var13.size()) {
               return null;
            } else {
               Set var18 = CollectionsKt.toSet((Iterable)var12);
               if (var18.size() != var13.size()) {
                  return null;
               } else {
                  return var18;
               }
            }
         }
      } else {
         return null;
      }
   }

   // $FF: synthetic method
   private final <T> List<T> valueArgumentList(KSAnnotation var1) {
      Object var3;
      Object var4;
      Class var5;
      KSValueArgument var7;
      String var9;
      label38: {
         var3 = CollectionsKt.singleOrNull(var1.getArguments());
         var7 = (KSValueArgument)var3;
         var5 = null;
         var4 = null;
         if (var7 != null) {
            KSName var8 = var7.getName();
            if (var8 != null) {
               var9 = var8.asString();
               break label38;
            }
         }

         var9 = null;
      }

      Object var10;
      if (Intrinsics.areEqual(var9, "value")) {
         var10 = var3;
      } else {
         var10 = null;
      }

      var7 = (KSValueArgument)var10;
      if (var7 != null) {
         var3 = var7.getValue();
      } else {
         var3 = null;
      }

      List var11;
      if (var3 instanceof List) {
         var11 = (List)var3;
         Iterable var12 = (Iterable)var11;
         Intrinsics.reifiedOperationMarker(4, "T");
         var5 = Object.class;
         Class var6 = (Class)var5;
         List var13 = CollectionsKt.filterIsInstance(var12, var5);
         List var14 = (List)var13;
         boolean var2;
         if (var13.size() == var11.size()) {
            var2 = true;
         } else {
            var2 = false;
         }

         var11 = (List)var4;
         if (var2) {
            var11 = var13;
         }

         var13 = (List)var11;
         var13 = (List)var11;
      } else {
         Intrinsics.reifiedOperationMarker(3, "T");
         var11 = var5;
         if (var3 instanceof Object) {
            var11 = CollectionsKt.listOf(var3);
         }
      }

      return var11;
   }

   public final AppGlideModuleData parseAppGlideModule() {
      AppGlideModuleData.Constructor var1 = this.parseAppGlideModuleConstructorOrThrow();
      ClassName.Companion var3 = ClassName.Companion;
      KSName var2 = this.appGlideModuleClass.getQualifiedName();
      Intrinsics.checkNotNull(var2);
      ClassName var9 = var3.bestGuess(var2.asString());
      IndexFilesAndLibraryModuleNames var4 = this.getIndexesAndLibraryGlideModuleNames();
      List var8 = var4.component1();
      List var5 = var4.component2();
      Set var10 = this.getExcludedGlideModuleClassNames();
      Iterable var6 = (Iterable)var5;
      Collection var11 = (Collection)(new ArrayList());
      Iterator var12 = var6.iterator();

      while(var12.hasNext()) {
         Object var7 = var12.next();
         if (!var10.contains((String)var7)) {
            var11.add(var7);
         }
      }

      return new AppGlideModuleData(var9, var1, (List)var11, var8);
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"},
      d2 = {"Lcom/bumptech/glide/annotation/ksp/AppGlideModuleParser$IndexAndLibraryModuleNames;", "", "index", "Lcom/google/devtools/ksp/symbol/KSDeclaration;", "libraryModuleNames", "", "", "(Lcom/google/devtools/ksp/symbol/KSDeclaration;Ljava/util/List;)V", "getIndex", "()Lcom/google/devtools/ksp/symbol/KSDeclaration;", "getLibraryModuleNames", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "javalib"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class IndexAndLibraryModuleNames {
      private final KSDeclaration index;
      private final List<String> libraryModuleNames;

      public IndexAndLibraryModuleNames(KSDeclaration var1, List<String> var2) {
         Intrinsics.checkNotNullParameter(var1, "index");
         Intrinsics.checkNotNullParameter(var2, "libraryModuleNames");
         super();
         this.index = var1;
         this.libraryModuleNames = var2;
      }

      // $FF: synthetic method
      public static IndexAndLibraryModuleNames copy$default(IndexAndLibraryModuleNames var0, KSDeclaration var1, List var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.index;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.libraryModuleNames;
         }

         return var0.copy(var1, var2);
      }

      public final KSDeclaration component1() {
         return this.index;
      }

      public final List<String> component2() {
         return this.libraryModuleNames;
      }

      public final IndexAndLibraryModuleNames copy(KSDeclaration var1, List<String> var2) {
         Intrinsics.checkNotNullParameter(var1, "index");
         Intrinsics.checkNotNullParameter(var2, "libraryModuleNames");
         return new IndexAndLibraryModuleNames(var1, var2);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof IndexAndLibraryModuleNames)) {
            return false;
         } else {
            IndexAndLibraryModuleNames var2 = (IndexAndLibraryModuleNames)var1;
            if (!Intrinsics.areEqual(this.index, var2.index)) {
               return false;
            } else {
               return Intrinsics.areEqual(this.libraryModuleNames, var2.libraryModuleNames);
            }
         }
      }

      public final KSDeclaration getIndex() {
         return this.index;
      }

      public final List<String> getLibraryModuleNames() {
         return this.libraryModuleNames;
      }

      public int hashCode() {
         return this.index.hashCode() * 31 + this.libraryModuleNames.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("IndexAndLibraryModuleNames(index=");
         var1.append(this.index);
         var1.append(", libraryModuleNames=");
         var1.append(this.libraryModuleNames);
         var1.append(')');
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0002\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0014"},
      d2 = {"Lcom/bumptech/glide/annotation/ksp/AppGlideModuleParser$IndexFilesAndLibraryModuleNames;", "", "indexFiles", "", "Lcom/google/devtools/ksp/symbol/KSDeclaration;", "libraryModuleNames", "", "(Ljava/util/List;Ljava/util/List;)V", "getIndexFiles", "()Ljava/util/List;", "getLibraryModuleNames", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "javalib"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class IndexFilesAndLibraryModuleNames {
      private final List<KSDeclaration> indexFiles;
      private final List<String> libraryModuleNames;

      public IndexFilesAndLibraryModuleNames(List<? extends KSDeclaration> var1, List<String> var2) {
         Intrinsics.checkNotNullParameter(var1, "indexFiles");
         Intrinsics.checkNotNullParameter(var2, "libraryModuleNames");
         super();
         this.indexFiles = var1;
         this.libraryModuleNames = var2;
      }

      // $FF: synthetic method
      public static IndexFilesAndLibraryModuleNames copy$default(IndexFilesAndLibraryModuleNames var0, List var1, List var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var1 = var0.indexFiles;
         }

         if ((var3 & 2) != 0) {
            var2 = var0.libraryModuleNames;
         }

         return var0.copy(var1, var2);
      }

      public final List<KSDeclaration> component1() {
         return this.indexFiles;
      }

      public final List<String> component2() {
         return this.libraryModuleNames;
      }

      public final IndexFilesAndLibraryModuleNames copy(List<? extends KSDeclaration> var1, List<String> var2) {
         Intrinsics.checkNotNullParameter(var1, "indexFiles");
         Intrinsics.checkNotNullParameter(var2, "libraryModuleNames");
         return new IndexFilesAndLibraryModuleNames(var1, var2);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof IndexFilesAndLibraryModuleNames)) {
            return false;
         } else {
            IndexFilesAndLibraryModuleNames var2 = (IndexFilesAndLibraryModuleNames)var1;
            if (!Intrinsics.areEqual(this.indexFiles, var2.indexFiles)) {
               return false;
            } else {
               return Intrinsics.areEqual(this.libraryModuleNames, var2.libraryModuleNames);
            }
         }
      }

      public final List<KSDeclaration> getIndexFiles() {
         return this.indexFiles;
      }

      public final List<String> getLibraryModuleNames() {
         return this.libraryModuleNames;
      }

      public int hashCode() {
         return this.indexFiles.hashCode() * 31 + this.libraryModuleNames.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("IndexFilesAndLibraryModuleNames(indexFiles=");
         var1.append(this.indexFiles);
         var1.append(", libraryModuleNames=");
         var1.append(this.libraryModuleNames);
         var1.append(')');
         return var1.toString();
      }
   }
}
