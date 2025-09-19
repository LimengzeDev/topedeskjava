package com.squareup.kotlinpoet;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u00002\u00020\u0001Bg\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\b\u0010)\u001a\u00020*H\u0016J\u0018\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u00062\b\b\u0002\u0010-\u001a\u00020\u0012J\u001c\u0010.\u001a\u00020*2\f\u0010/\u001a\b\u0012\u0004\u0012\u000201002\u0006\u00102\u001a\u00020\u0012J\"\u00103\u001a\u00020\u00002\u0006\u00104\u001a\u0002052\b\b\u0002\u00106\u001a\u00020\u00122\b\b\u0002\u00107\u001a\u00020\u0012J\u000e\u00103\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0006J+\u00103\u001a\u00020\u00002\u0006\u00108\u001a\u00020\u00062\u0016\u00109\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010;0:\"\u0004\u0018\u00010;¢\u0006\u0002\u0010<J\u000e\u0010=\u001a\u00020*2\u0006\u00104\u001a\u000205J\u001e\u0010>\u001a\u00020*2\f\u0010?\u001a\b\u0012\u0004\u0012\u00020@002\b\b\u0002\u0010A\u001a\u00020\u0006J\b\u0010B\u001a\u00020*H\u0002J1\u0010C\u001a\u00020*2\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\u0017\u0010D\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020*0E¢\u0006\u0002\bFH\u0086\bø\u0001\u0000J\u000e\u0010G\u001a\u00020*2\u0006\u0010H\u001a\u000205J\u001a\u0010I\u001a\u00020*2\b\u0010J\u001a\u0004\u0018\u00010;2\u0006\u00106\u001a\u00020\u0012H\u0002J$\u0010K\u001a\u00020*2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020N0M2\u000e\b\u0002\u0010O\u001a\b\u0012\u0004\u0012\u00020N0MJ\u0018\u0010P\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u0006H\u0002J\u0014\u0010S\u001a\u00020*2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020U00J\u0014\u0010V\u001a\u00020*2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020U00J\u0010\u0010W\u001a\u00020*2\u0006\u0010X\u001a\u00020\rH\u0002J\u0010\u0010Y\u001a\u00020*2\u0006\u0010Z\u001a\u00020\u000bH\u0002J\u0010\u0010\u0005\u001a\u00020\u00002\b\b\u0002\u0010[\u001a\u00020\u000fJ\u0010\u0010\\\u001a\u00020\u00122\u0006\u0010]\u001a\u00020\u0006H\u0002J\u000e\u0010^\u001a\u00020\u00062\u0006\u0010Z\u001a\u00020\u000bJ\u000e\u0010^\u001a\u00020\u00062\u0006\u0010X\u001a\u00020\rJ\u0006\u0010_\u001a\u00020\u0000J\u0006\u0010`\u001a\u00020\u0000J\u000e\u0010a\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0006J\u000e\u0010b\u001a\u00020\u00002\u0006\u0010c\u001a\u00020(J\u0012\u0010d\u001a\u0004\u0018\u00010\u000b2\u0006\u0010]\u001a\u00020\u0006H\u0002J$\u0010e\u001a\u00020\u00122\f\u0010L\u001a\b\u0012\u0004\u0012\u00020N0M2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020N0MH\u0002J\u0018\u0010f\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020\u000f2\u0006\u0010]\u001a\u00020\u0006H\u0002J\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\bJ\u0012\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\bJ\u0010\u0010j\u001a\u00020\u00002\b\b\u0002\u0010[\u001a\u00020\u000fR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010 \u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006k"},
   d2 = {"Lcom/squareup/kotlinpoet/CodeWriter;", "Ljava/io/Closeable;", "out", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "indent", "", "memberImports", "", "Lcom/squareup/kotlinpoet/Import;", "importedTypes", "Lcom/squareup/kotlinpoet/ClassName;", "importedMembers", "Lcom/squareup/kotlinpoet/MemberName;", "columnLimit", "", "(Ljava/lang/Appendable;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;I)V", "comment", "", "importableMembers", "", "importableTypes", "getImportedMembers", "()Ljava/util/Map;", "getImportedTypes", "indentLevel", "kdoc", "memberImportNames", "", "Lcom/squareup/kotlinpoet/LineWrapper;", "packageName", "referencedNames", "statementLine", "getStatementLine", "()I", "setStatementLine", "(I)V", "trailingNewline", "typeSpecStack", "", "Lcom/squareup/kotlinpoet/TypeSpec;", "close", "", "emit", "s", "nonWrapping", "emitAnnotations", "annotations", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "inline", "emitCode", "codeBlock", "Lcom/squareup/kotlinpoet/CodeBlock;", "isConstantContext", "ensureTrailingNewline", "format", "args", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)Lcom/squareup/kotlinpoet/CodeWriter;", "emitComment", "emitContextReceivers", "contextReceivers", "Lcom/squareup/kotlinpoet/TypeName;", "suffix", "emitIndentation", "emitInto", "action", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "emitKdoc", "kdocCodeBlock", "emitLiteral", "o", "emitModifiers", "modifiers", "", "Lcom/squareup/kotlinpoet/KModifier;", "implicitModifiers", "emitStaticImportMember", "canonical", "part", "emitTypeVariables", "typeVariables", "Lcom/squareup/kotlinpoet/TypeVariableName;", "emitWhereBlock", "importableMember", "memberName", "importableType", "className", "levels", "isMethodNameUsedInCurrentContext", "simpleName", "lookupName", "popPackage", "popType", "pushPackage", "pushType", "type", "resolve", "shouldEmitPublicModifier", "stackClassName", "stackDepth", "suggestedMemberImports", "suggestedTypeImports", "unindent", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class CodeWriter implements Closeable {
   private boolean comment;
   private final Map<String, MemberName> importableMembers;
   private final Map<String, ClassName> importableTypes;
   private final Map<String, MemberName> importedMembers;
   private final Map<String, ClassName> importedTypes;
   private final String indent;
   private int indentLevel;
   private boolean kdoc;
   private final Set<String> memberImportNames;
   private final Map<String, Import> memberImports;
   private LineWrapper out;
   private String packageName;
   private final Set<String> referencedNames;
   private int statementLine;
   private boolean trailingNewline;
   private final List<TypeSpec> typeSpecStack;

   public CodeWriter(Appendable var1, String var2, Map<String, Import> var3, Map<String, ClassName> var4, Map<String, MemberName> var5, int var6) {
      Intrinsics.checkNotNullParameter(var1, "out");
      Intrinsics.checkNotNullParameter(var2, "indent");
      Intrinsics.checkNotNullParameter(var3, "memberImports");
      Intrinsics.checkNotNullParameter(var4, "importedTypes");
      Intrinsics.checkNotNullParameter(var5, "importedMembers");
      super();
      this.indent = var2;
      this.memberImports = var3;
      this.importedTypes = var4;
      this.importedMembers = var5;
      this.out = new LineWrapper(var1, var2, var6);
      this.packageName = CodeWriterKt.access$getNO_PACKAGE$p();
      this.typeSpecStack = (List)(new ArrayList());
      this.memberImportNames = (Set)(new LinkedHashSet());
      this.importableTypes = (Map)(new LinkedHashMap());
      this.importableMembers = (Map)(new LinkedHashMap());
      this.referencedNames = (Set)(new LinkedHashSet());
      this.statementLine = -1;
      Iterator var7 = var3.entrySet().iterator();

      while(var7.hasNext()) {
         String var9 = (String)((Map.Entry)var7.next()).getKey();
         var6 = StringsKt.lastIndexOf$default((CharSequence)var9, '.', 0, false, 6, (Object)null);
         if (var6 >= 0) {
            Set var8 = this.memberImportNames;
            var9 = var9.substring(0, var6);
            Intrinsics.checkNotNullExpressionValue(var9, "this as java.lang.String…ing(startIndex, endIndex)");
            var8.add(var9);
         }
      }

   }

   // $FF: synthetic method
   public CodeWriter(Appendable var1, String var2, Map var3, Map var4, Map var5, int var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 2) != 0) {
         var2 = "  ";
      }

      if ((var7 & 4) != 0) {
         var3 = MapsKt.emptyMap();
      }

      if ((var7 & 8) != 0) {
         var4 = MapsKt.emptyMap();
      }

      if ((var7 & 16) != 0) {
         var5 = MapsKt.emptyMap();
      }

      if ((var7 & 32) != 0) {
         var6 = 100;
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   // $FF: synthetic method
   public static final LineWrapper access$getOut$p(CodeWriter var0) {
      return var0.out;
   }

   // $FF: synthetic method
   public static final void access$setOut$p(CodeWriter var0, LineWrapper var1) {
      var0.out = var1;
   }

   // $FF: synthetic method
   public static CodeWriter emit$default(CodeWriter var0, String var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      return var0.emit(var1, var2);
   }

   // $FF: synthetic method
   public static CodeWriter emitCode$default(CodeWriter var0, CodeBlock var1, boolean var2, boolean var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = false;
      }

      if ((var4 & 4) != 0) {
         var3 = false;
      }

      return var0.emitCode(var1, var2, var3);
   }

   // $FF: synthetic method
   public static void emitContextReceivers$default(CodeWriter var0, List var1, String var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = "";
      }

      var0.emitContextReceivers(var1, var2);
   }

   private final void emitIndentation() {
      int var2 = this.indentLevel;

      for(int var1 = 0; var1 < var2; ++var1) {
         this.out.appendNonWrapping(this.indent);
      }

   }

   private final void emitLiteral(Object var1, boolean var2) {
      if (var1 instanceof TypeSpec) {
         TypeSpec.emit$kotlinpoet$default((TypeSpec)var1, this, (String)null, (Set)null, false, 12, (Object)null);
      } else if (var1 instanceof AnnotationSpec) {
         ((AnnotationSpec)var1).emit$kotlinpoet(this, true, var2);
      } else if (var1 instanceof PropertySpec) {
         PropertySpec.emit$kotlinpoet$default((PropertySpec)var1, this, SetsKt.emptySet(), false, false, false, false, 60, (Object)null);
      } else if (var1 instanceof FunSpec) {
         ((FunSpec)var1).emit$kotlinpoet(this, (String)null, SetsKt.setOf(KModifier.PUBLIC), true);
      } else if (var1 instanceof TypeAliasSpec) {
         ((TypeAliasSpec)var1).emit$kotlinpoet(this);
      } else if (var1 instanceof CodeBlock) {
         emitCode$default(this, (CodeBlock)var1, var2, false, 4, (Object)null);
      } else {
         emit$default(this, String.valueOf(var1), false, 2, (Object)null);
      }

   }

   // $FF: synthetic method
   public static void emitModifiers$default(CodeWriter var0, Set var1, Set var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = SetsKt.emptySet();
      }

      var0.emitModifiers(var1, var2);
   }

   private final boolean emitStaticImportMember(String var1, String var2) {
      var2 = var2.substring(1);
      Intrinsics.checkNotNullExpressionValue(var2, "this as java.lang.String).substring(startIndex)");
      boolean var3;
      if (((CharSequence)var2).length() == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         return false;
      } else if (!Character.isJavaIdentifierStart(var2.charAt(0))) {
         return false;
      } else {
         Map var4 = this.memberImports;
         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append('.');
         var5.append(CodeWriterKt.access$extractMemberName(var2));
         Import var6 = (Import)var4.get(var5.toString());
         if (var6 != null) {
            if (var6.getAlias() != null) {
               emit$default(this, StringsKt.replaceFirst$default(var2, CodeWriterKt.access$extractMemberName(var2), var6.getAlias(), false, 4, (Object)null), false, 2, (Object)null);
            } else {
               emit$default(this, var2, false, 2, (Object)null);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   private final void importableMember(MemberName var1) {
      boolean var2;
      if (((CharSequence)var1.getPackageName()).length() > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         String var5;
         label23: {
            Import var3 = (Import)this.memberImports.get(var1.getCanonicalName());
            if (var3 != null) {
               String var4 = var3.getAlias();
               var5 = var4;
               if (var4 != null) {
                  break label23;
               }
            }

            var5 = var1.getSimpleName();
         }

         if (!this.importableTypes.containsKey(var5) && (MemberName)this.importableMembers.putIfAbsent(var5, var1) != null && var1.getEnclosingClassName() != null) {
            this.importableType(var1.getEnclosingClassName());
         }
      }

   }

   private final void importableType(ClassName var1) {
      ClassName var3;
      String var5;
      label15: {
         var3 = var1.topLevelClassName();
         Import var4 = (Import)this.memberImports.get(var1.getCanonicalName());
         if (var4 != null) {
            String var2 = var4.getAlias();
            var5 = var2;
            if (var2 != null) {
               break label15;
            }
         }

         var5 = var3.getSimpleName();
      }

      if (!this.importableMembers.containsKey(var5)) {
         this.importableTypes.putIfAbsent(var5, var3);
      }

   }

   // $FF: synthetic method
   public static CodeWriter indent$default(CodeWriter var0, int var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = 1;
      }

      return var0.indent(var1);
   }

   private final boolean isMethodNameUsedInCurrentContext(String var1) {
      Iterator var3 = CollectionsKt.reversed((Iterable)this.typeSpecStack).iterator();

      while(var3.hasNext()) {
         boolean var2;
         TypeSpec var4;
         label43: {
            var4 = (TypeSpec)var3.next();
            Iterable var5 = (Iterable)var4.getFunSpecs();
            if (!(var5 instanceof Collection) || !((Collection)var5).isEmpty()) {
               Iterator var6 = var5.iterator();

               while(var6.hasNext()) {
                  if (Intrinsics.areEqual(((FunSpec)var6.next()).getName(), var1)) {
                     var2 = true;
                     break label43;
                  }
               }
            }

            var2 = false;
         }

         if (var2) {
            return true;
         }

         if (!var4.getModifiers().contains(KModifier.INNER)) {
            break;
         }
      }

      return false;
   }

   private final ClassName resolve(String var1) {
      int var2 = this.typeSpecStack.size() - 1;
      if (var2 >= 0) {
         while(true) {
            int var3 = var2 - 1;
            if (((TypeSpec)this.typeSpecStack.get(var2)).getNestedTypesSimpleNames$kotlinpoet().contains(var1)) {
               return this.stackClassName(var2, var1);
            }

            if (var3 < 0) {
               break;
            }

            var2 = var3;
         }
      }

      if (this.typeSpecStack.size() > 0) {
         TypeSpec var5 = (TypeSpec)this.typeSpecStack.get(0);
         if (Intrinsics.areEqual(var5.getName(), var1)) {
            return new ClassName(this.packageName, new String[]{var1});
         }

         if (var5.isEnum() && var5.getEnumConstants().keySet().contains(var1)) {
            String var4 = this.packageName;
            String var7 = var5.getName();
            Intrinsics.checkNotNull(var7);
            return (new ClassName(var4, new String[]{var7})).nestedClass(var1);
         }
      }

      ClassName var6 = (ClassName)this.importedTypes.get(var1);
      return var6 != null ? var6 : null;
   }

   private final boolean shouldEmitPublicModifier(Set<? extends KModifier> var1, Set<? extends KModifier> var2) {
      if (var1.contains(KModifier.PUBLIC)) {
         return true;
      } else {
         return !var2.contains(KModifier.PUBLIC) ? false : UtilKt.containsAnyOf((Collection)var1, KModifier.PRIVATE, KModifier.INTERNAL, KModifier.PROTECTED) ^ true;
      }
   }

   private final ClassName stackClassName(int var1, String var2) {
      String var4 = this.packageName;
      int var3 = 1;
      String var5 = ((TypeSpec)this.typeSpecStack.get(0)).getName();
      Intrinsics.checkNotNull(var5);
      ClassName var7 = new ClassName(var4, new String[]{var5});
      ClassName var6 = var7;
      if (1 <= var1) {
         while(true) {
            var4 = ((TypeSpec)this.typeSpecStack.get(var3)).getName();
            Intrinsics.checkNotNull(var4);
            var7 = var7.nestedClass(var4);
            var6 = var7;
            if (var3 == var1) {
               break;
            }

            ++var3;
         }
      }

      return var6.nestedClass(var2);
   }

   // $FF: synthetic method
   public static CodeWriter unindent$default(CodeWriter var0, int var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = 1;
      }

      return var0.unindent(var1);
   }

   public void close() {
      this.out.close();
   }

   public final CodeWriter emit(String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "s");
      CodeWriter var5 = (CodeWriter)this;
      Iterator var6 = StringsKt.split$default((CharSequence)var1, new char[]{'\n'}, false, 0, 6, (Object)null).iterator();

      for(boolean var3 = true; var6.hasNext(); var3 = false) {
         String var9 = (String)var6.next();
         LineWrapper var7;
         int var8;
         if (!var3) {
            if ((this.kdoc || this.comment) && this.trailingNewline) {
               this.emitIndentation();
               var7 = this.out;
               if (this.kdoc) {
                  var1 = " *";
               } else {
                  var1 = "//";
               }

               var7.appendNonWrapping(var1);
            }

            this.out.newline();
            this.trailingNewline = true;
            var8 = this.statementLine;
            if (var8 != -1) {
               if (var8 == 0) {
                  this.indent(2);
               }

               ++this.statementLine;
            }
         }

         if (((CharSequence)var9).length() == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            boolean var4 = this.trailingNewline;
            var1 = " * ";
            if (var4) {
               this.emitIndentation();
               if (this.kdoc) {
                  this.out.appendNonWrapping(" * ");
               } else if (this.comment) {
                  this.out.appendNonWrapping("// ");
               }
            }

            if (var2) {
               this.out.appendNonWrapping(var9);
            } else {
               var7 = this.out;
               var4 = this.kdoc;
               if (var4) {
                  var8 = this.indentLevel;
               } else {
                  var8 = 2 + this.indentLevel;
               }

               if (!var4) {
                  var1 = "";
               }

               var7.append(var9, var8, var1);
            }

            this.trailingNewline = false;
         }
      }

      return this;
   }

   public final void emitAnnotations(List<AnnotationSpec> var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "annotations");

      String var4;
      for(Iterator var3 = var1.iterator(); var3.hasNext(); emit$default(this, var4, false, 2, (Object)null)) {
         AnnotationSpec.emit$kotlinpoet$default((AnnotationSpec)var3.next(), this, var2, false, 4, (Object)null);
         if (var2) {
            var4 = " ";
         } else {
            var4 = "\n";
         }
      }

   }

   public final CodeWriter emitCode(CodeBlock var1, boolean var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "codeBlock");
      CodeWriter var8 = (CodeWriter)this;
      ListIterator var11 = var1.getFormatParts$kotlinpoet().listIterator();
      ClassName var15 = null;
      int var5 = 0;

      while(true) {
         while(var11.hasNext()) {
            int var13;
            label195: {
               String var12 = (String)var11.next();
               int var7 = var12.hashCode();
               boolean var4 = true;
               boolean var6 = true;
               Iterable var22;
               Iterator var24;
               if (var7 != 171) {
                  if (var7 != 187) {
                     if (var7 != 1184) {
                        String var10 = "null";
                        List var9;
                        Object var17;
                        String var25;
                        if (var7 != 1227) {
                           if (var7 != 1230) {
                              if (var7 != 1231) {
                                 if (var7 != 8676) {
                                    if (var7 != 8677) {
                                       switch (var7) {
                                          case 1223:
                                             if (var12.equals("%L")) {
                                                var9 = var1.getArgs$kotlinpoet();
                                                var13 = var5 + 1;
                                                this.emitLiteral(var9.get(var5), var2);
                                                break label195;
                                             }
                                             break;
                                          case 1224:
                                             if (var12.equals("%M")) {
                                                var9 = var1.getArgs$kotlinpoet();
                                                var13 = var5 + 1;
                                                var17 = var9.get(var5);
                                                Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type com.squareup.kotlinpoet.MemberName");
                                                ((MemberName)var17).emit$kotlinpoet(this);
                                                break label195;
                                             }
                                             break;
                                          case 1225:
                                             if (var12.equals("%N")) {
                                                var9 = var1.getArgs$kotlinpoet();
                                                var13 = var5 + 1;
                                                var17 = var9.get(var5);
                                                Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type kotlin.String");
                                                emit$default(this, (String)var17, false, 2, (Object)null);
                                                break label195;
                                             }
                                       }
                                    } else if (var12.equals("⇥")) {
                                       indent$default(this, 0, 1, (Object)null);
                                       continue;
                                    }
                                 } else if (var12.equals("⇤")) {
                                    unindent$default(this, 0, 1, (Object)null);
                                    continue;
                                 }
                              } else if (var12.equals("%T")) {
                                 var9 = var1.getArgs$kotlinpoet();
                                 var7 = var5 + 1;
                                 var17 = var9.get(var5);
                                 Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type com.squareup.kotlinpoet.TypeName");
                                 TypeName var18 = (TypeName)var17;
                                 TypeName var21 = var18;
                                 if (var18.isAnnotated()) {
                                    var18.emitAnnotations$kotlinpoet(this);
                                    var21 = TypeName.copy$default(var18, false, CollectionsKt.emptyList(), 1, (Object)null);
                                 }

                                 label158: {
                                    if (var21 instanceof ClassName && var11.hasNext() && !StringsKt.startsWith$default((String)var1.getFormatParts$kotlinpoet().get(var11.nextIndex()), "%", false, 2, (Object)null)) {
                                       Set var23 = this.memberImportNames;
                                       ClassName var20 = (ClassName)var21;
                                       if (var23.contains(var20.getCanonicalName())) {
                                          if (var15 == null) {
                                             var4 = true;
                                          } else {
                                             var4 = false;
                                          }

                                          if (!var4) {
                                             throw new IllegalStateException("pending type for static import?!".toString());
                                          }

                                          var15 = var20;
                                          var4 = var6;
                                          break label158;
                                       }
                                    }

                                    var4 = false;
                                 }

                                 if (!var4) {
                                    var21.emit$kotlinpoet(this);
                                 }

                                 var21.emitNullable$kotlinpoet(this);
                                 var13 = var7;
                                 break label195;
                              }
                           } else if (var12.equals("%S")) {
                              var9 = var1.getArgs$kotlinpoet();
                              var13 = var5 + 1;
                              var25 = (String)var9.get(var5);
                              if (var25 != null) {
                                 var10 = UtilKt.stringLiteralWithQuotes(var25, true, var2);
                              }

                              this.emit(var10, true);
                              break label195;
                           }
                        } else if (var12.equals("%P")) {
                           var9 = var1.getArgs$kotlinpoet();
                           var13 = var5 + 1;
                           var17 = var9.get(var5);
                           if (var17 != null) {
                              if (var17 instanceof CodeBlock) {
                                 var25 = ((CodeBlock)var17).toString$kotlinpoet(this);
                              } else {
                                 var25 = (String)var17;
                              }
                           } else {
                              var25 = null;
                           }

                           if (var25 != null) {
                              var10 = UtilKt.stringLiteralWithQuotes(var25, false, var2);
                           }

                           this.emit(var10, true);
                           break label195;
                        }
                     } else if (var12.equals("%%")) {
                        emit$default(this, "%", false, 2, (Object)null);
                        continue;
                     }
                  } else if (var12.equals("»")) {
                     int var14 = this.statementLine;
                     if (var14 != -1) {
                        var4 = true;
                     } else {
                        var4 = false;
                     }

                     if (!var4) {
                        StringBuilder var26 = new StringBuilder();
                        var26.append("\n            |Can't close a statement that hasn't been opened (closing » is not preceded by an\n            |opening «).\n            |Current code block:\n            |- Format parts: ");
                        var22 = (Iterable)var1.getFormatParts$kotlinpoet();
                        Collection var16 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var22, 10)));
                        var24 = var22.iterator();

                        while(var24.hasNext()) {
                           var16.add(UtilKt.escapeCharacterLiterals((String)var24.next()));
                        }

                        var26.append((List)var16);
                        var26.append("\n            |- Arguments: ");
                        var26.append(var1.getArgs$kotlinpoet());
                        var26.append("\n            |\n            ");
                        throw new IllegalStateException(StringsKt.trimMargin$default(var26.toString(), (String)null, 1, (Object)null).toString());
                     }

                     if (var14 > 0) {
                        this.unindent(2);
                     }

                     this.statementLine = -1;
                     continue;
                  }
               } else if (var12.equals("«")) {
                  if (this.statementLine == -1) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  if (!var4) {
                     StringBuilder var19 = new StringBuilder();
                     var19.append("\n            |Can't open a new statement until the current statement is closed (opening « followed\n            |by another « without a closing »).\n            |Current code block:\n            |- Format parts: ");
                     var22 = (Iterable)var1.getFormatParts$kotlinpoet();
                     Collection var28 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var22, 10)));
                     var24 = var22.iterator();

                     while(var24.hasNext()) {
                        var28.add(UtilKt.escapeCharacterLiterals((String)var24.next()));
                     }

                     var19.append((List)var28);
                     var19.append("\n            |- Arguments: ");
                     var19.append(var1.getArgs$kotlinpoet());
                     var19.append("\n            |\n            ");
                     throw new IllegalStateException(StringsKt.trimMargin$default(var19.toString(), (String)null, 1, (Object)null).toString());
                  }

                  this.statementLine = 0;
                  continue;
               }

               ClassName var27;
               if (var15 != null) {
                  if (StringsKt.startsWith$default(var12, ".", false, 2, (Object)null) && this.emitStaticImportMember(var15.getCanonicalName(), var12)) {
                     var15 = null;
                  } else {
                     var4 = false;
                  }

                  var27 = var15;
                  var6 = var4;
                  if (!var4) {
                     Intrinsics.checkNotNull(var15);
                     var15.emit$kotlinpoet(this);
                     var27 = null;
                     var6 = var4;
                  }
               } else {
                  var6 = false;
                  var27 = var15;
               }

               var15 = var27;
               if (!var6) {
                  emit$default(this, var12, false, 2, (Object)null);
                  var15 = var27;
               }
               continue;
            }

            var5 = var13;
         }

         if (var3 && this.out.getHasPendingSegments()) {
            emit$default(this, "\n", false, 2, (Object)null);
         }

         return this;
      }
   }

   public final CodeWriter emitCode(String var1) {
      Intrinsics.checkNotNullParameter(var1, "s");
      return emitCode$default(this, CodeBlock.Companion.of(var1), false, false, 6, (Object)null);
   }

   public final CodeWriter emitCode(String var1, Object... var2) {
      Intrinsics.checkNotNullParameter(var1, "format");
      Intrinsics.checkNotNullParameter(var2, "args");
      return emitCode$default(this, CodeBlock.Companion.of(var1, Arrays.copyOf(var2, var2.length)), false, false, 6, (Object)null);
   }

   public final void emitComment(CodeBlock var1) {
      Intrinsics.checkNotNullParameter(var1, "codeBlock");
      this.trailingNewline = true;
      this.comment = true;

      try {
         emitCode$default(this, var1, false, false, 6, (Object)null);
         emit$default(this, "\n", false, 2, (Object)null);
      } finally {
         this.comment = false;
      }

   }

   public final void emitContextReceivers(List<? extends TypeName> var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "contextReceivers");
      Intrinsics.checkNotNullParameter(var2, "suffix");
      if (((Collection)var1).isEmpty() ^ true) {
         Iterable var3 = (Iterable)var1;
         Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
         Iterator var4 = var3.iterator();

         while(var4.hasNext()) {
            TypeName var6 = (TypeName)var4.next();
            var5.add(CodeBlock.Companion.of("%T", var6));
         }

         emitCode$default(this, CodeBlocks.joinToCode$default((Collection)((List)var5), (CharSequence)null, (CharSequence)"context(", (CharSequence)")", 1, (Object)null), false, false, 6, (Object)null);
         emit$default(this, var2, false, 2, (Object)null);
      }

   }

   public final void emitInto(Appendable var1, Function1<? super CodeWriter, Unit> var2) {
      Intrinsics.checkNotNullParameter(var1, "out");
      Intrinsics.checkNotNullParameter(var2, "action");
      Closeable var11 = (Closeable)(new LineWrapper(var1, "  ", Integer.MAX_VALUE));

      try {
         LineWrapper var4 = (LineWrapper)var11;
         LineWrapper var13 = access$getOut$p(this);
         access$setOut$p(this, var4);
         var2.invoke(this);
         access$setOut$p(this, var13);
         Unit var12 = Unit.INSTANCE;
      } catch (Throwable var10) {
         Throwable var3 = var10;

         try {
            throw var3;
         } finally {
            InlineMarker.finallyStart(1);
            CloseableKt.closeFinally(var11, var10);
            InlineMarker.finallyEnd(1);
         }
      }

      InlineMarker.finallyStart(1);
      CloseableKt.closeFinally(var11, (Throwable)null);
      InlineMarker.finallyEnd(1);
   }

   public final void emitKdoc(CodeBlock var1) {
      Intrinsics.checkNotNullParameter(var1, "kdocCodeBlock");
      if (!var1.isEmpty()) {
         emit$default(this, "/**\n", false, 2, (Object)null);
         this.kdoc = true;

         try {
            emitCode$default(this, var1, false, true, 2, (Object)null);
         } finally {
            this.kdoc = false;
         }

         emit$default(this, " */\n", false, 2, (Object)null);
      }
   }

   public final void emitModifiers(Set<? extends KModifier> var1, Set<? extends KModifier> var2) {
      Intrinsics.checkNotNullParameter(var1, "modifiers");
      Intrinsics.checkNotNullParameter(var2, "implicitModifiers");
      if (this.shouldEmitPublicModifier(var1, var2)) {
         emit$default(this, KModifier.PUBLIC.getKeyword$kotlinpoet(), false, 2, (Object)null);
         emit$default(this, " ", false, 2, (Object)null);
      }

      Collection var7 = (Collection)var1;
      KModifier[] var5 = KModifier.values();
      Collection var8 = (Collection)((Set)(new LinkedHashSet()));
      int var4 = var5.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         KModifier var6 = var5[var3];
         if (var7.contains((Enum)var6)) {
            var8.add(var6);
         }
      }

      Iterator var10 = ((Set)var8).iterator();

      while(var10.hasNext()) {
         KModifier var9 = (KModifier)var10.next();
         if (!var2.contains(var9)) {
            emit$default(this, var9.getKeyword$kotlinpoet(), false, 2, (Object)null);
            emit$default(this, " ", false, 2, (Object)null);
         }
      }

   }

   public final void emitTypeVariables(List<TypeVariableName> var1) {
      Intrinsics.checkNotNullParameter(var1, "typeVariables");
      if (!var1.isEmpty()) {
         emit$default(this, "<", false, 2, (Object)null);
         Iterator var5 = ((Iterable)var1).iterator();

         for(int var2 = 0; var5.hasNext(); ++var2) {
            Object var3 = var5.next();
            if (var2 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            TypeVariableName var6 = (TypeVariableName)var3;
            if (var2 > 0) {
               emit$default(this, ", ", false, 2, (Object)null);
            }

            if (var6.getVariance() != null) {
               StringBuilder var4 = new StringBuilder();
               var4.append(var6.getVariance().getKeyword$kotlinpoet());
               var4.append(' ');
               emit$default(this, var4.toString(), false, 2, (Object)null);
            }

            if (var6.isReified()) {
               emit$default(this, "reified ", false, 2, (Object)null);
            }

            this.emitCode("%L", var6.getName());
            if (var6.getBounds().size() == 1 && !Intrinsics.areEqual(var6.getBounds().get(0), CodeWriterKt.getNULLABLE_ANY())) {
               this.emitCode(" : %T", var6.getBounds().get(0));
            }
         }

         emit$default(this, ">", false, 2, (Object)null);
      }
   }

   public final void emitWhereBlock(List<TypeVariableName> var1) {
      Intrinsics.checkNotNullParameter(var1, "typeVariables");
      if (!var1.isEmpty()) {
         Iterator var5 = var1.iterator();
         boolean var3 = true;

         while(true) {
            TypeVariableName var7;
            do {
               if (!var5.hasNext()) {
                  return;
               }

               var7 = (TypeVariableName)var5.next();
            } while(var7.getBounds().size() <= 1);

            Iterator var4 = var7.getBounds().iterator();
            boolean var2 = var3;

            while(true) {
               var3 = var2;
               if (!var4.hasNext()) {
                  break;
               }

               TypeName var6 = (TypeName)var4.next();
               String var8;
               if (!var2) {
                  var8 = ", ";
               } else {
                  var8 = " where ";
               }

               this.emitCode(var8);
               this.emitCode("%L : %T", var7.getName(), var6);
               var2 = false;
            }
         }
      }
   }

   public final Map<String, MemberName> getImportedMembers() {
      return this.importedMembers;
   }

   public final Map<String, ClassName> getImportedTypes() {
      return this.importedTypes;
   }

   public final int getStatementLine() {
      return this.statementLine;
   }

   public final CodeWriter indent(int var1) {
      CodeWriter var2 = (CodeWriter)this;
      this.indentLevel += var1;
      return this;
   }

   public final String lookupName(ClassName var1) {
      Intrinsics.checkNotNullParameter(var1, "className");
      ClassName var4 = var1;

      boolean var2;
      for(var2 = false; var4 != null; var4 = var4.enclosingClassName()) {
         Import var3 = (Import)this.memberImports.get(var4.getCanonicalName());
         String var7;
         if (var3 != null) {
            var7 = var3.getAlias();
         } else {
            var7 = null;
         }

         String var5;
         if (var7 == null) {
            var5 = var4.getSimpleName();
         } else {
            var5 = var7;
         }

         ClassName var8 = this.resolve(var5);
         if (var8 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (Intrinsics.areEqual(var8, var4.copy(false, CollectionsKt.emptyList()))) {
            if (var7 != null) {
               return var7;
            }

            int var6 = var4.getSimpleNames().size();
            this.referencedNames.add(var1.topLevelClassName().getSimpleName());
            return CollectionsKt.joinToString$default((Iterable)var1.getSimpleNames().subList(var6 - 1, var1.getSimpleNames().size()), (CharSequence)".", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
         }
      }

      if (var2) {
         return var1.getCanonicalName();
      } else if (Intrinsics.areEqual(this.packageName, var1.getPackageName())) {
         this.referencedNames.add(var1.topLevelClassName().getSimpleName());
         return CollectionsKt.joinToString$default((Iterable)var1.getSimpleNames(), (CharSequence)".", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
      } else {
         if (!this.kdoc) {
            this.importableType(var1);
         }

         return var1.getCanonicalName();
      }
   }

   public final String lookupName(MemberName var1) {
      String var5;
      label37: {
         Intrinsics.checkNotNullParameter(var1, "memberName");
         Import var2 = (Import)this.memberImports.get(var1.getCanonicalName());
         if (var2 != null) {
            String var3 = var2.getAlias();
            var5 = var3;
            if (var3 != null) {
               break label37;
            }
         }

         var5 = var1.getSimpleName();
      }

      MemberName var6 = (MemberName)this.importedMembers.get(var5);
      if (Intrinsics.areEqual(var6, var1)) {
         return var5;
      } else if (var6 != null && var1.getEnclosingClassName() != null) {
         String var4 = this.lookupName(var1.getEnclosingClassName());
         StringBuilder var7 = new StringBuilder();
         var7.append(var4);
         var7.append('.');
         var7.append(var5);
         return var7.toString();
      } else if (Intrinsics.areEqual(this.packageName, var1.getPackageName()) && var1.getEnclosingClassName() == null) {
         this.referencedNames.add(var1.getSimpleName());
         return var1.getSimpleName();
      } else {
         if (!this.kdoc && (var1.isExtension() || !this.isMethodNameUsedInCurrentContext(var1.getSimpleName()))) {
            this.importableMember(var1);
         }

         return var1.getCanonicalName();
      }
   }

   public final CodeWriter popPackage() {
      CodeWriter var2 = (CodeWriter)this;
      boolean var1;
      if (this.packageName != CodeWriterKt.access$getNO_PACKAGE$p()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         this.packageName = CodeWriterKt.access$getNO_PACKAGE$p();
         return this;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("package already set: ");
         var3.append(this.packageName);
         throw new IllegalStateException(var3.toString().toString());
      }
   }

   public final CodeWriter popType() {
      CodeWriter var1 = (CodeWriter)this;
      List var2 = this.typeSpecStack;
      var2.remove(var2.size() - 1);
      return this;
   }

   public final CodeWriter pushPackage(String var1) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      CodeWriter var3 = (CodeWriter)this;
      boolean var2;
      if (this.packageName == CodeWriterKt.access$getNO_PACKAGE$p()) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         this.packageName = var1;
         return this;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("package already set: ");
         var4.append(this.packageName);
         throw new IllegalStateException(var4.toString().toString());
      }
   }

   public final CodeWriter pushType(TypeSpec var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      CodeWriter var2 = (CodeWriter)this;
      this.typeSpecStack.add(var1);
      return this;
   }

   public final void setStatementLine(int var1) {
      this.statementLine = var1;
   }

   public final Map<String, MemberName> suggestedMemberImports() {
      Map var2 = this.importableMembers;
      LinkedHashMap var1 = new LinkedHashMap();
      Iterator var3 = var2.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var4 = (Map.Entry)var3.next();
         String var5 = (String)var4.getKey();
         if (this.referencedNames.contains(var5) ^ true) {
            var1.put(var4.getKey(), var4.getValue());
         }
      }

      return (Map)var1;
   }

   public final Map<String, ClassName> suggestedTypeImports() {
      Map var2 = this.importableTypes;
      LinkedHashMap var1 = new LinkedHashMap();
      Iterator var5 = var2.entrySet().iterator();

      while(var5.hasNext()) {
         Map.Entry var4 = (Map.Entry)var5.next();
         String var3 = (String)var4.getKey();
         if (this.referencedNames.contains(var3) ^ true) {
            var1.put(var4.getKey(), var4.getValue());
         }
      }

      return (Map)var1;
   }

   public final CodeWriter unindent(int var1) {
      CodeWriter var4 = (CodeWriter)this;
      int var3 = this.indentLevel;
      boolean var2;
      if (var3 - var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         this.indentLevel = var3 - var1;
         return this;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("cannot unindent ");
         var5.append(var1);
         var5.append(" from ");
         var5.append(this.indentLevel);
         throw new IllegalArgumentException(var5.toString().toString());
      }
   }
}
