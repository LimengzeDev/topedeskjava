package com.squareup.javapoet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.Modifier;

final class CodeWriter {
   private static final String NO_PACKAGE = new String();
   private boolean comment;
   private final Map<String, ClassName> importableTypes;
   private final Map<String, ClassName> importedTypes;
   private final String indent;
   private int indentLevel;
   private boolean javadoc;
   private final LineWrapper out;
   private String packageName;
   private final Set<String> referencedNames;
   int statementLine;
   private final Set<String> staticImportClassNames;
   private final Set<String> staticImports;
   private boolean trailingNewline;
   private final List<TypeSpec> typeSpecStack;

   CodeWriter(Appendable var1) {
      this(var1, "  ", Collections.emptySet());
   }

   CodeWriter(Appendable var1, String var2, Map<String, ClassName> var3, Set<String> var4) {
      this.javadoc = false;
      this.comment = false;
      this.packageName = NO_PACKAGE;
      this.typeSpecStack = new ArrayList();
      this.importableTypes = new LinkedHashMap();
      this.referencedNames = new LinkedHashSet();
      this.statementLine = -1;
      this.out = new LineWrapper(var1, var2, 100);
      this.indent = (String)Util.checkNotNull(var2, "indent == null");
      this.importedTypes = (Map)Util.checkNotNull(var3, "importedTypes == null");
      this.staticImports = (Set)Util.checkNotNull(var4, "staticImports == null");
      this.staticImportClassNames = new LinkedHashSet();
      Iterator var5 = var4.iterator();

      while(var5.hasNext()) {
         var2 = (String)var5.next();
         this.staticImportClassNames.add(var2.substring(0, var2.lastIndexOf(46)));
      }

   }

   CodeWriter(Appendable var1, String var2, Set<String> var3) {
      this(var1, var2, Collections.emptyMap(), var3);
   }

   private void emitIndentation() throws IOException {
      for(int var1 = 0; var1 < this.indentLevel; ++var1) {
         this.out.append(this.indent);
      }

   }

   private void emitLiteral(Object var1) throws IOException {
      if (var1 instanceof TypeSpec) {
         ((TypeSpec)var1).emit(this, (String)null, Collections.emptySet());
      } else if (var1 instanceof AnnotationSpec) {
         ((AnnotationSpec)var1).emit(this, true);
      } else if (var1 instanceof CodeBlock) {
         this.emit((CodeBlock)var1);
      } else {
         this.emitAndIndent(String.valueOf(var1));
      }

   }

   private boolean emitStaticImportMember(String var1, String var2) throws IOException {
      var2 = var2.substring(1);
      if (var2.isEmpty()) {
         return false;
      } else if (!Character.isJavaIdentifierStart(var2.charAt(0))) {
         return false;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append(".");
         var3.append(extractMemberName(var2));
         String var5 = var3.toString();
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append(".*");
         var1 = var4.toString();
         if (!this.staticImports.contains(var5) && !this.staticImports.contains(var1)) {
            return false;
         } else {
            this.emitAndIndent(var2);
            return true;
         }
      }
   }

   private static String extractMemberName(String var0) {
      Util.checkArgument(Character.isJavaIdentifierStart(var0.charAt(0)), "not an identifier: %s", var0);

      for(int var1 = 1; var1 <= var0.length(); ++var1) {
         if (!SourceVersion.isIdentifier(var0.substring(0, var1))) {
            return var0.substring(0, var1 - 1);
         }
      }

      return var0;
   }

   private void importableType(ClassName var1) {
      if (!var1.packageName().isEmpty()) {
         ClassName var2 = var1.topLevelClassName();
         String var3 = var2.simpleName();
         var2 = (ClassName)this.importableTypes.put(var3, var2);
         if (var2 != null) {
            this.importableTypes.put(var3, var2);
         }

      }
   }

   private ClassName resolve(String var1) {
      for(int var2 = this.typeSpecStack.size() - 1; var2 >= 0; --var2) {
         Iterator var3 = ((TypeSpec)this.typeSpecStack.get(var2)).typeSpecs.iterator();

         while(var3.hasNext()) {
            if (Objects.equals(((TypeSpec)var3.next()).name, var1)) {
               return this.stackClassName(var2, var1);
            }
         }
      }

      if (this.typeSpecStack.size() > 0 && Objects.equals(((TypeSpec)this.typeSpecStack.get(0)).name, var1)) {
         return ClassName.get(this.packageName, var1);
      } else {
         ClassName var4 = (ClassName)this.importedTypes.get(var1);
         if (var4 != null) {
            return var4;
         } else {
            return null;
         }
      }
   }

   private ClassName stackClassName(int var1, String var2) {
      ClassName var4 = ClassName.get(this.packageName, ((TypeSpec)this.typeSpecStack.get(0)).name);

      for(int var3 = 1; var3 <= var1; ++var3) {
         var4 = var4.nestedClass(((TypeSpec)this.typeSpecStack.get(var3)).name);
      }

      return var4.nestedClass(var2);
   }

   public CodeWriter emit(CodeBlock var1) throws IOException {
      ListIterator var10 = var1.formatParts.listIterator();
      ClassName var7 = null;
      int var3 = 0;

      while(true) {
         while(var10.hasNext()) {
            int var2;
            boolean var4;
            boolean var5;
            boolean var6;
            String var9;
            byte var11;
            label104: {
               var9 = (String)var10.next();
               var9.hashCode();
               var2 = var9.hashCode();
               var4 = true;
               var6 = true;
               var5 = true;
               switch (var2) {
                  case 1152:
                     if (var9.equals("$$")) {
                        var11 = 0;
                        break label104;
                     }
                     break;
                  case 1176:
                     if (var9.equals("$<")) {
                        var11 = 1;
                        break label104;
                     }
                     break;
                  case 1178:
                     if (var9.equals("$>")) {
                        var11 = 2;
                        break label104;
                     }
                     break;
                  case 1192:
                     if (var9.equals("$L")) {
                        var11 = 3;
                        break label104;
                     }
                     break;
                  case 1194:
                     if (var9.equals("$N")) {
                        var11 = 4;
                        break label104;
                     }
                     break;
                  case 1199:
                     if (var9.equals("$S")) {
                        var11 = 5;
                        break label104;
                     }
                     break;
                  case 1200:
                     if (var9.equals("$T")) {
                        var11 = 6;
                        break label104;
                     }
                     break;
                  case 1203:
                     if (var9.equals("$W")) {
                        var11 = 7;
                        break label104;
                     }
                     break;
                  case 1207:
                     if (var9.equals("$[")) {
                        var11 = 8;
                        break label104;
                     }
                     break;
                  case 1209:
                     if (var9.equals("$]")) {
                        var11 = 9;
                        break label104;
                     }
               }

               var11 = -1;
            }

            List var8;
            switch (var11) {
               case 0:
                  this.emitAndIndent("$");
                  continue;
               case 1:
                  this.unindent();
                  continue;
               case 2:
                  this.indent();
                  continue;
               case 3:
                  var8 = var1.args;
                  var2 = var3 + 1;
                  this.emitLiteral(var8.get(var3));
                  break;
               case 4:
                  var8 = var1.args;
                  var2 = var3 + 1;
                  this.emitAndIndent((String)var8.get(var3));
                  break;
               case 5:
                  var8 = var1.args;
                  var2 = var3 + 1;
                  String var14 = (String)var8.get(var3);
                  if (var14 != null) {
                     var14 = Util.stringLiteralWithDoubleQuotes(var14, this.indent);
                  } else {
                     var14 = "null";
                  }

                  this.emitAndIndent(var14);
                  break;
               case 6:
                  var8 = var1.args;
                  var2 = var3 + 1;
                  TypeName var13 = (TypeName)var8.get(var3);
                  TypeName var12 = var13;
                  if (var13.isAnnotated()) {
                     var13.emitAnnotations(this);
                     var12 = var13.withoutAnnotations();
                  }

                  if (var12 instanceof ClassName && var10.hasNext() && !((String)var1.formatParts.get(var10.nextIndex())).startsWith("$")) {
                     ClassName var15 = (ClassName)var12;
                     if (this.staticImportClassNames.contains(var15.canonicalName)) {
                        if (var7 == null) {
                           var4 = var6;
                        } else {
                           var4 = false;
                        }

                        Util.checkState(var4, "pending type for static import?!");
                        var7 = var15;
                        break;
                     }
                  }

                  var12.emit(this);
                  break;
               case 7:
                  this.out.wrappingSpace(this.indentLevel + 2);
                  continue;
               case 8:
                  if (this.statementLine != -1) {
                     var4 = false;
                  }

                  Util.checkState(var4, "statement enter $[ followed by statement enter $[");
                  this.statementLine = 0;
                  continue;
               case 9:
                  if (this.statementLine != -1) {
                     var4 = var5;
                  } else {
                     var4 = false;
                  }

                  Util.checkState(var4, "statement exit $] has no matching statement enter $[");
                  if (this.statementLine > 0) {
                     this.unindent(2);
                  }

                  this.statementLine = -1;
                  continue;
               default:
                  ClassName var16 = var7;
                  if (var7 != null) {
                     if (var9.startsWith(".") && this.emitStaticImportMember(var7.canonicalName, var9)) {
                        var7 = null;
                        continue;
                     }

                     var7.emit(this);
                     var16 = null;
                  }

                  this.emitAndIndent(var9);
                  var7 = var16;
                  continue;
            }

            var3 = var2;
         }

         return this;
      }
   }

   public CodeWriter emit(String var1) throws IOException {
      return this.emitAndIndent(var1);
   }

   public CodeWriter emit(String var1, Object... var2) throws IOException {
      return this.emit(CodeBlock.of(var1, var2));
   }

   CodeWriter emitAndIndent(String var1) throws IOException {
      String[] var6 = var1.split("\n", -1);
      int var4 = var6.length;
      int var2 = 0;

      for(boolean var3 = true; var2 < var4; var3 = false) {
         String var5 = var6[var2];
         if (!var3) {
            if ((this.javadoc || this.comment) && this.trailingNewline) {
               this.emitIndentation();
               LineWrapper var7 = this.out;
               if (this.javadoc) {
                  var1 = " *";
               } else {
                  var1 = "//";
               }

               var7.append(var1);
            }

            this.out.append("\n");
            this.trailingNewline = true;
            int var8 = this.statementLine;
            if (var8 != -1) {
               if (var8 == 0) {
                  this.indent(2);
               }

               ++this.statementLine;
            }
         }

         if (!var5.isEmpty()) {
            if (this.trailingNewline) {
               this.emitIndentation();
               if (this.javadoc) {
                  this.out.append(" * ");
               } else if (this.comment) {
                  this.out.append("// ");
               }
            }

            this.out.append(var5);
            this.trailingNewline = false;
         }

         ++var2;
      }

      return this;
   }

   public void emitAnnotations(List<AnnotationSpec> var1, boolean var2) throws IOException {
      String var4;
      for(Iterator var3 = var1.iterator(); var3.hasNext(); this.emit(var4)) {
         ((AnnotationSpec)var3.next()).emit(this, var2);
         if (var2) {
            var4 = " ";
         } else {
            var4 = "\n";
         }
      }

   }

   public void emitComment(CodeBlock var1) throws IOException {
      this.trailingNewline = true;
      this.comment = true;

      try {
         this.emit(var1);
         this.emit("\n");
      } finally {
         this.comment = false;
      }

   }

   public void emitJavadoc(CodeBlock var1) throws IOException {
      if (!var1.isEmpty()) {
         this.emit("/**\n");
         this.javadoc = true;

         try {
            this.emit(var1);
         } finally {
            this.javadoc = false;
         }

         this.emit(" */\n");
      }
   }

   public void emitModifiers(Set<Modifier> var1) throws IOException {
      this.emitModifiers(var1, Collections.emptySet());
   }

   public void emitModifiers(Set<Modifier> var1, Set<Modifier> var2) throws IOException {
      if (!var1.isEmpty()) {
         Iterator var4 = EnumSet.copyOf(var1).iterator();

         while(var4.hasNext()) {
            Modifier var3 = (Modifier)var4.next();
            if (!var2.contains(var3)) {
               this.emitAndIndent(var3.name().toLowerCase(Locale.US));
               this.emitAndIndent(" ");
            }
         }

      }
   }

   public void emitTypeVariables(List<TypeVariableName> var1) throws IOException {
      if (!var1.isEmpty()) {
         this.emit("<");
         Iterator var3 = var1.iterator();

         for(boolean var2 = true; var3.hasNext(); var2 = false) {
            TypeVariableName var6 = (TypeVariableName)var3.next();
            if (!var2) {
               this.emit(", ");
            }

            this.emit("$L", var6.name);
            Iterator var4 = var6.bounds.iterator();

            for(var2 = true; var4.hasNext(); var2 = false) {
               TypeName var5 = (TypeName)var4.next();
               String var7;
               if (var2) {
                  var7 = " extends $T";
               } else {
                  var7 = " & $T";
               }

               this.emit(var7, var5);
            }
         }

         this.emit(">");
      }
   }

   public CodeWriter emitWrappingSpace() throws IOException {
      this.out.wrappingSpace(this.indentLevel + 2);
      return this;
   }

   public Map<String, ClassName> importedTypes() {
      return this.importedTypes;
   }

   public CodeWriter indent() {
      return this.indent(1);
   }

   public CodeWriter indent(int var1) {
      this.indentLevel += var1;
      return this;
   }

   String lookupName(ClassName var1) {
      ClassName var3 = var1;

      boolean var2;
      for(var2 = false; var3 != null; var3 = var3.enclosingClassName()) {
         ClassName var4 = this.resolve(var3.simpleName());
         if (var4 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (Objects.equals(var4, var3)) {
            int var5 = var3.simpleNames().size();
            return Util.join(".", var1.simpleNames().subList(var5 - 1, var1.simpleNames().size()));
         }
      }

      if (var2) {
         return var1.canonicalName;
      } else if (Objects.equals(this.packageName, var1.packageName())) {
         this.referencedNames.add(var1.topLevelClassName().simpleName());
         return Util.join(".", var1.simpleNames());
      } else {
         if (!this.javadoc) {
            this.importableType(var1);
         }

         return var1.canonicalName;
      }
   }

   public CodeWriter popPackage() {
      String var3 = this.packageName;
      String var2 = NO_PACKAGE;
      boolean var1;
      if (var3 != var2) {
         var1 = true;
      } else {
         var1 = false;
      }

      Util.checkState(var1, "package already set: %s", var3);
      this.packageName = var2;
      return this;
   }

   public CodeWriter popType() {
      List var1 = this.typeSpecStack;
      var1.remove(var1.size() - 1);
      return this;
   }

   public CodeWriter pushPackage(String var1) {
      String var3 = this.packageName;
      boolean var2;
      if (var3 == NO_PACKAGE) {
         var2 = true;
      } else {
         var2 = false;
      }

      Util.checkState(var2, "package already set: %s", var3);
      this.packageName = (String)Util.checkNotNull(var1, "packageName == null");
      return this;
   }

   public CodeWriter pushType(TypeSpec var1) {
      this.typeSpecStack.add(var1);
      return this;
   }

   Map<String, ClassName> suggestedImports() {
      LinkedHashMap var1 = new LinkedHashMap(this.importableTypes);
      var1.keySet().removeAll(this.referencedNames);
      return var1;
   }

   public CodeWriter unindent() {
      return this.unindent(1);
   }

   public CodeWriter unindent(int var1) {
      boolean var2;
      if (this.indentLevel - var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Util.checkArgument(var2, "cannot unindent %s from %s", var1, this.indentLevel);
      this.indentLevel -= var1;
      return this;
   }
}
