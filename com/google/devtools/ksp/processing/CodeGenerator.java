package com.google.devtools.ksp.processing;

import com.google.devtools.ksp.symbol.KSClassDeclaration;
import com.google.devtools.ksp.symbol.KSFile;
import java.io.File;
import java.io.OutputStream;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J0\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rH&J0\u0010\u0010\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rH&J*\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\rH&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017"},
   d2 = {"Lcom/google/devtools/ksp/processing/CodeGenerator;", "", "generatedFile", "", "Ljava/io/File;", "getGeneratedFile", "()Ljava/util/Collection;", "associate", "", "sources", "", "Lcom/google/devtools/ksp/symbol/KSFile;", "packageName", "", "fileName", "extensionName", "associateWithClasses", "classes", "Lcom/google/devtools/ksp/symbol/KSClassDeclaration;", "createNewFile", "Ljava/io/OutputStream;", "dependencies", "Lcom/google/devtools/ksp/processing/Dependencies;", "api"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface CodeGenerator {
   void associate(List<? extends KSFile> var1, String var2, String var3, String var4);

   void associateWithClasses(List<? extends KSClassDeclaration> var1, String var2, String var3, String var4);

   OutputStream createNewFile(Dependencies var1, String var2, String var3, String var4);

   Collection<File> getGeneratedFile();

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      public static void associate$default(CodeGenerator var0, List var1, String var2, String var3, String var4, int var5, Object var6) {
         if (var6 == null) {
            if ((var5 & 8) != 0) {
               var4 = "kt";
            }

            var0.associate(var1, var2, var3, var4);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: associate");
         }
      }

      // $FF: synthetic method
      public static void associateWithClasses$default(CodeGenerator var0, List var1, String var2, String var3, String var4, int var5, Object var6) {
         if (var6 == null) {
            if ((var5 & 8) != 0) {
               var4 = "kt";
            }

            var0.associateWithClasses(var1, var2, var3, var4);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: associateWithClasses");
         }
      }

      // $FF: synthetic method
      public static OutputStream createNewFile$default(CodeGenerator var0, Dependencies var1, String var2, String var3, String var4, int var5, Object var6) {
         if (var6 == null) {
            if ((var5 & 8) != 0) {
               var4 = "kt";
            }

            return var0.createNewFile(var1, var2, var3, var4);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createNewFile");
         }
      }
   }
}
