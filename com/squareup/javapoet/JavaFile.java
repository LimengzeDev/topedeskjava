package com.squareup.javapoet;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import javax.annotation.processing.Filer;
import javax.lang.model.element.Element;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.JavaFileObject.Kind;

public final class JavaFile {
   private static final Appendable NULL_APPENDABLE = new Appendable() {
      public Appendable append(char var1) {
         return this;
      }

      public Appendable append(CharSequence var1) {
         return this;
      }

      public Appendable append(CharSequence var1, int var2, int var3) {
         return this;
      }
   };
   public final CodeBlock fileComment;
   private final String indent;
   public final String packageName;
   public final boolean skipJavaLangImports;
   private final Set<String> staticImports;
   public final TypeSpec typeSpec;

   private JavaFile(Builder var1) {
      this.fileComment = var1.fileComment.build();
      this.packageName = var1.packageName;
      this.typeSpec = var1.typeSpec;
      this.skipJavaLangImports = var1.skipJavaLangImports;
      this.staticImports = Util.immutableSet(var1.staticImports);
      this.indent = var1.indent;
   }

   // $FF: synthetic method
   JavaFile(Builder var1, Object var2) {
      this(var1);
   }

   public static Builder builder(String var0, TypeSpec var1) {
      Util.checkNotNull(var0, "packageName == null");
      Util.checkNotNull(var1, "typeSpec == null");
      return new Builder(var0, var1);
   }

   private void emit(CodeWriter var1) throws IOException {
      var1.pushPackage(this.packageName);
      if (!this.fileComment.isEmpty()) {
         var1.emitComment(this.fileComment);
      }

      if (!this.packageName.isEmpty()) {
         var1.emit("package $L;\n", this.packageName);
         var1.emit("\n");
      }

      if (!this.staticImports.isEmpty()) {
         Iterator var3 = this.staticImports.iterator();

         while(var3.hasNext()) {
            var1.emit("import static $L;\n", (String)var3.next());
         }

         var1.emit("\n");
      }

      Iterator var4 = (new TreeSet(var1.importedTypes().values())).iterator();
      int var2 = 0;

      while(true) {
         ClassName var5;
         do {
            if (!var4.hasNext()) {
               if (var2 > 0) {
                  var1.emit("\n");
               }

               this.typeSpec.emit(var1, (String)null, Collections.emptySet());
               var1.popPackage();
               return;
            }

            var5 = (ClassName)var4.next();
         } while(this.skipJavaLangImports && var5.packageName().equals("java.lang"));

         var1.emit("import $L;\n", var5);
         ++var2;
      }
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return this.getClass() != var1.getClass() ? false : this.toString().equals(var1.toString());
      }
   }

   public int hashCode() {
      return this.toString().hashCode();
   }

   public Builder toBuilder() {
      Builder var1 = new Builder(this.packageName, this.typeSpec);
      var1.fileComment.add(this.fileComment);
      var1.skipJavaLangImports = this.skipJavaLangImports;
      var1.indent = this.indent;
      return var1;
   }

   public JavaFileObject toJavaFileObject() {
      StringBuilder var2 = new StringBuilder();
      String var1;
      if (this.packageName.isEmpty()) {
         var1 = this.typeSpec.name;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.packageName.replace('.', '/'));
         var3.append('/');
         var3.append(this.typeSpec.name);
         var1 = var3.toString();
      }

      var2.append(var1);
      var2.append(Kind.SOURCE.extension);
      return new SimpleJavaFileObject(this, URI.create(var2.toString()), Kind.SOURCE) {
         private final long lastModified;
         final JavaFile this$0;

         {
            this.this$0 = var1;
            this.lastModified = System.currentTimeMillis();
         }

         public String getCharContent(boolean var1) {
            return this.this$0.toString();
         }

         public long getLastModified() {
            return this.lastModified;
         }

         public InputStream openInputStream() throws IOException {
            return new ByteArrayInputStream(this.getCharContent(true).getBytes(StandardCharsets.UTF_8));
         }
      };
   }

   public String toString() {
      try {
         StringBuilder var1 = new StringBuilder();
         this.writeTo((Appendable)var1);
         String var3 = var1.toString();
         return var3;
      } catch (IOException var2) {
         throw new AssertionError();
      }
   }

   public void writeTo(File var1) throws IOException {
      this.writeTo(var1.toPath());
   }

   public void writeTo(Appendable var1) throws IOException {
      CodeWriter var2 = new CodeWriter(NULL_APPENDABLE, this.indent, this.staticImports);
      this.emit(var2);
      Map var3 = var2.suggestedImports();
      this.emit(new CodeWriter(var1, this.indent, var3, this.staticImports));
   }

   public void writeTo(Path var1) throws IOException {
      boolean var4;
      if (!Files.notExists(var1, new LinkOption[0]) && !Files.isDirectory(var1, new LinkOption[0])) {
         var4 = false;
      } else {
         var4 = true;
      }

      Util.checkArgument(var4, "path %s exists but is not a directory.", var1);
      Path var5 = var1;
      if (!this.packageName.isEmpty()) {
         String[] var21 = this.packageName.split("\\.");
         int var3 = var21.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var1 = var1.resolve(var21[var2]);
         }

         Files.createDirectories(var1);
         var5 = var1;
      }

      StringBuilder var19 = new StringBuilder();
      var19.append(this.typeSpec.name);
      var19.append(".java");
      OutputStreamWriter var6 = new OutputStreamWriter(Files.newOutputStream(var5.resolve(var19.toString())), StandardCharsets.UTF_8);

      try {
         this.writeTo((Appendable)var6);
      } catch (Throwable var18) {
         Throwable var20 = var18;

         try {
            throw var20;
         } finally {
            label167:
            try {
               var6.close();
            } catch (Throwable var16) {
               var18.addSuppressed(var16);
               break label167;
            }

         }
      }

      var6.close();
   }

   public void writeTo(Filer var1) throws IOException {
      String var2;
      if (this.packageName.isEmpty()) {
         var2 = this.typeSpec.name;
      } else {
         StringBuilder var38 = new StringBuilder();
         var38.append(this.packageName);
         var38.append(".");
         var38.append(this.typeSpec.name);
         var2 = var38.toString();
      }

      List var3 = this.typeSpec.originatingElements;
      JavaFileObject var37 = var1.createSourceFile(var2, (Element[])var3.toArray(new Element[var3.size()]));

      Exception var10000;
      label254: {
         Writer var4;
         boolean var10001;
         try {
            var4 = var37.openWriter();
         } catch (Exception var36) {
            var10000 = var36;
            var10001 = false;
            break label254;
         }

         try {
            this.writeTo((Appendable)var4);
         } catch (Throwable var35) {
            Throwable var40 = var35;

            try {
               throw var40;
            } finally {
               if (var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var32) {
                     Throwable var41 = var32;

                     label231:
                     try {
                        var40.addSuppressed(var41);
                        break label231;
                     } catch (Exception var31) {
                        var10000 = var31;
                        var10001 = false;
                        break label254;
                     }
                  }
               }

               try {
                  ;
               } catch (Exception var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label254;
               }
            }
         }

         if (var4 == null) {
            return;
         }

         try {
            var4.close();
            return;
         } catch (Exception var34) {
            var10000 = var34;
            var10001 = false;
         }
      }

      Exception var39 = var10000;

      try {
         var37.delete();
      } catch (Exception var29) {
      }

      throw var39;
   }

   public static final class Builder {
      private final CodeBlock.Builder fileComment;
      private String indent;
      private final String packageName;
      private boolean skipJavaLangImports;
      private final Set<String> staticImports;
      private final TypeSpec typeSpec;

      private Builder(String var1, TypeSpec var2) {
         this.fileComment = CodeBlock.builder();
         this.staticImports = new TreeSet();
         this.indent = "  ";
         this.packageName = var1;
         this.typeSpec = var2;
      }

      // $FF: synthetic method
      Builder(String var1, TypeSpec var2, Object var3) {
         this(var1, var2);
      }

      public Builder addFileComment(String var1, Object... var2) {
         this.fileComment.add(var1, var2);
         return this;
      }

      public Builder addStaticImport(ClassName var1, String... var2) {
         boolean var5;
         if (var1 != null) {
            var5 = true;
         } else {
            var5 = false;
         }

         Util.checkArgument(var5, "className == null");
         if (var2 != null) {
            var5 = true;
         } else {
            var5 = false;
         }

         Util.checkArgument(var5, "names == null");
         if (var2.length > 0) {
            var5 = true;
         } else {
            var5 = false;
         }

         Util.checkArgument(var5, "names array is empty");
         int var4 = var2.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            String var8 = var2[var3];
            if (var8 != null) {
               var5 = true;
            } else {
               var5 = false;
            }

            Util.checkArgument(var5, "null entry in names array: %s", Arrays.toString(var2));
            Set var7 = this.staticImports;
            StringBuilder var6 = new StringBuilder();
            var6.append(var1.canonicalName);
            var6.append(".");
            var6.append(var8);
            var7.add(var6.toString());
         }

         return this;
      }

      public Builder addStaticImport(Class<?> var1, String... var2) {
         return this.addStaticImport(ClassName.get(var1), var2);
      }

      public Builder addStaticImport(Enum<?> var1) {
         return this.addStaticImport(ClassName.get(var1.getDeclaringClass()), var1.name());
      }

      public JavaFile build() {
         return new JavaFile(this);
      }

      public Builder indent(String var1) {
         this.indent = var1;
         return this;
      }

      public Builder skipJavaLangImports(boolean var1) {
         this.skipJavaLangImports = var1;
         return this;
      }
   }
}
