package com.google.devtools.ksp.processing;

import com.google.devtools.ksp.symbol.KSAnnotated;
import com.google.devtools.ksp.symbol.KSClassDeclaration;
import com.google.devtools.ksp.symbol.KSDeclaration;
import com.google.devtools.ksp.symbol.KSDeclarationContainer;
import com.google.devtools.ksp.symbol.KSFile;
import com.google.devtools.ksp.symbol.KSFunctionDeclaration;
import com.google.devtools.ksp.symbol.KSName;
import com.google.devtools.ksp.symbol.KSPropertyAccessor;
import com.google.devtools.ksp.symbol.KSPropertyDeclaration;
import com.google.devtools.ksp.symbol.KSType;
import com.google.devtools.ksp.symbol.KSTypeArgument;
import com.google.devtools.ksp.symbol.KSTypeReference;
import com.google.devtools.ksp.symbol.Modifier;
import com.google.devtools.ksp.symbol.Variance;
import java.util.Set;
import kotlin.Metadata;
import kotlin.sequences.Sequence;

@Metadata(
   d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH'J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u0006\u0010\u0017\u001a\u00020\u0018H'J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00102\u0006\u0010\u001a\u001a\u00020\u001bH'J \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H'J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010#\u001a\u00020\u001dH'J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\u00102\u0006\u0010$\u001a\u00020%H'J\u0012\u0010&\u001a\u0004\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\u001dH'J\u0012\u0010&\u001a\u0004\u0018\u00010\u00182\u0006\u0010$\u001a\u00020%H'J\u0010\u0010'\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0018H&J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&J\u0012\u0010)\u001a\u0004\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\u001dH'J\u0012\u0010)\u001a\u0004\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020*H'J\u001c\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u001e\u001a\u00020\u001fH&J \u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00102\u0006\u0010.\u001a\u00020\u00182\b\b\u0002\u0010/\u001a\u00020\u001fH&J\u0018\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u000204H&J\u0010\u00105\u001a\u00020\u001f2\u0006\u0010\b\u001a\u00020\tH'J\u0012\u00106\u001a\u0004\u0018\u00010\u00152\u0006\u00107\u001a\u00020\u0015H'J\u0012\u00108\u001a\u0004\u0018\u00010\u00152\u0006\u00109\u001a\u00020\u0015H'J\u0012\u0010:\u001a\u0004\u0018\u00010\u00182\u0006\u0010\r\u001a\u00020\u000eH'J\u0018\u0010;\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020\u000eH&J \u0010;\u001a\u00020\u001f2\u0006\u0010<\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020\u0013H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006?"},
   d2 = {"Lcom/google/devtools/ksp/processing/Resolver;", "", "builtIns", "Lcom/google/devtools/ksp/processing/KSBuiltIns;", "getBuiltIns", "()Lcom/google/devtools/ksp/processing/KSBuiltIns;", "createKSTypeReferenceFromKSType", "Lcom/google/devtools/ksp/symbol/KSTypeReference;", "type", "Lcom/google/devtools/ksp/symbol/KSType;", "effectiveJavaModifiers", "", "Lcom/google/devtools/ksp/symbol/Modifier;", "declaration", "Lcom/google/devtools/ksp/symbol/KSDeclaration;", "getAllFiles", "Lkotlin/sequences/Sequence;", "Lcom/google/devtools/ksp/symbol/KSFile;", "getClassDeclarationByName", "Lcom/google/devtools/ksp/symbol/KSClassDeclaration;", "name", "Lcom/google/devtools/ksp/symbol/KSName;", "getDeclarationsFromPackage", "packageName", "", "getDeclarationsInSourceOrder", "container", "Lcom/google/devtools/ksp/symbol/KSDeclarationContainer;", "getFunctionDeclarationsByName", "Lcom/google/devtools/ksp/symbol/KSFunctionDeclaration;", "includeTopLevel", "", "getJavaWildcard", "reference", "getJvmCheckedException", "function", "accessor", "Lcom/google/devtools/ksp/symbol/KSPropertyAccessor;", "getJvmName", "getKSNameFromString", "getNewFiles", "getOwnerJvmClassName", "Lcom/google/devtools/ksp/symbol/KSPropertyDeclaration;", "getPropertyDeclarationByName", "getSymbolsWithAnnotation", "Lcom/google/devtools/ksp/symbol/KSAnnotated;", "annotationName", "inDepth", "getTypeArgument", "Lcom/google/devtools/ksp/symbol/KSTypeArgument;", "typeRef", "variance", "Lcom/google/devtools/ksp/symbol/Variance;", "isJavaRawType", "mapJavaNameToKotlin", "javaName", "mapKotlinNameToJava", "kotlinName", "mapToJvmSignature", "overrides", "overrider", "overridee", "containingClass", "api"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface Resolver {
   KSTypeReference createKSTypeReferenceFromKSType(KSType var1);

   Set<Modifier> effectiveJavaModifiers(KSDeclaration var1);

   Sequence<KSFile> getAllFiles();

   KSBuiltIns getBuiltIns();

   KSClassDeclaration getClassDeclarationByName(KSName var1);

   Sequence<KSDeclaration> getDeclarationsFromPackage(String var1);

   Sequence<KSDeclaration> getDeclarationsInSourceOrder(KSDeclarationContainer var1);

   Sequence<KSFunctionDeclaration> getFunctionDeclarationsByName(KSName var1, boolean var2);

   KSTypeReference getJavaWildcard(KSTypeReference var1);

   Sequence<KSType> getJvmCheckedException(KSFunctionDeclaration var1);

   Sequence<KSType> getJvmCheckedException(KSPropertyAccessor var1);

   String getJvmName(KSFunctionDeclaration var1);

   String getJvmName(KSPropertyAccessor var1);

   KSName getKSNameFromString(String var1);

   Sequence<KSFile> getNewFiles();

   String getOwnerJvmClassName(KSFunctionDeclaration var1);

   String getOwnerJvmClassName(KSPropertyDeclaration var1);

   KSPropertyDeclaration getPropertyDeclarationByName(KSName var1, boolean var2);

   Sequence<KSAnnotated> getSymbolsWithAnnotation(String var1, boolean var2);

   KSTypeArgument getTypeArgument(KSTypeReference var1, Variance var2);

   boolean isJavaRawType(KSType var1);

   KSName mapJavaNameToKotlin(KSName var1);

   KSName mapKotlinNameToJava(KSName var1);

   String mapToJvmSignature(KSDeclaration var1);

   boolean overrides(KSDeclaration var1, KSDeclaration var2);

   boolean overrides(KSDeclaration var1, KSDeclaration var2, KSClassDeclaration var3);

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      public static Sequence getFunctionDeclarationsByName$default(Resolver var0, KSName var1, boolean var2, int var3, Object var4) {
         if (var4 == null) {
            if ((var3 & 2) != 0) {
               var2 = false;
            }

            return var0.getFunctionDeclarationsByName(var1, var2);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFunctionDeclarationsByName");
         }
      }

      // $FF: synthetic method
      public static KSPropertyDeclaration getPropertyDeclarationByName$default(Resolver var0, KSName var1, boolean var2, int var3, Object var4) {
         if (var4 == null) {
            if ((var3 & 2) != 0) {
               var2 = false;
            }

            return var0.getPropertyDeclarationByName(var1, var2);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPropertyDeclarationByName");
         }
      }

      // $FF: synthetic method
      public static Sequence getSymbolsWithAnnotation$default(Resolver var0, String var1, boolean var2, int var3, Object var4) {
         if (var4 == null) {
            if ((var3 & 2) != 0) {
               var2 = false;
            }

            return var0.getSymbolsWithAnnotation(var1, var2);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSymbolsWithAnnotation");
         }
      }
   }
}
