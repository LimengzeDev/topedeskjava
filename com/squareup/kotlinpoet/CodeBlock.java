package com.squareup.kotlinpoet;

import java.io.Closeable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.lang.model.element.Element;
import javax.lang.model.type.TypeMirror;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 #2\u00020\u0001:\u0002\"#B%\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\r\u0010\r\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0006\u0010\u0011\u001a\u00020\u000bJ\u0006\u0010\u0012\u001a\u00020\u000bJ\u001d\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u0016J\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0004H\u0016J\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ\r\u0010\u001d\u001a\u00020\u0000H\u0000¢\u0006\u0002\b\u001eJ\u0017\u0010\u001f\u001a\u0004\u0018\u00010\u00002\u0006\u0010 \u001a\u00020\u0000H\u0000¢\u0006\u0002\b!R\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006$"},
   d2 = {"Lcom/squareup/kotlinpoet/CodeBlock;", "", "formatParts", "", "", "args", "(Ljava/util/List;Ljava/util/List;)V", "getArgs$kotlinpoet", "()Ljava/util/List;", "getFormatParts$kotlinpoet", "equals", "", "other", "hasStatements", "hasStatements$kotlinpoet", "hashCode", "", "isEmpty", "isNotEmpty", "replaceAll", "oldValue", "newValue", "replaceAll$kotlinpoet", "toBuilder", "Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "toString", "codeWriter", "Lcom/squareup/kotlinpoet/CodeWriter;", "toString$kotlinpoet", "trim", "trim$kotlinpoet", "withoutPrefix", "prefix", "withoutPrefix$kotlinpoet", "Builder", "Companion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class CodeBlock {
   private static final int ARG_NAME = 1;
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final CodeBlock EMPTY = new CodeBlock(CollectionsKt.emptyList(), CollectionsKt.emptyList());
   private static final Regex LOWERCASE = new Regex("[a-z]+[\\w_]*");
   private static final Regex NAMED_ARGUMENT = new Regex("%([\\w_]+):([\\w]).*");
   private static final Set<String> NO_ARG_PLACEHOLDERS = SetsKt.setOf(new String[]{"⇥", "⇤", "«", "»"});
   private static final int TYPE_NAME = 2;
   private final List<Object> args;
   private final List<String> formatParts;

   private CodeBlock(List<String> var1, List<? extends Object> var2) {
      this.formatParts = var1;
      this.args = var2;
   }

   // $FF: synthetic method
   public CodeBlock(List var1, List var2, DefaultConstructorMarker var3) {
      this(var1, var2);
   }

   @JvmStatic
   public static final Builder builder() {
      return Companion.builder();
   }

   @JvmStatic
   public static final CodeBlock of(String var0, Object... var1) {
      return Companion.of(var0, var1);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.getClass(), var1.getClass()) ? false : Intrinsics.areEqual(this.toString(), var1.toString());
      }
   }

   public final List<Object> getArgs$kotlinpoet() {
      return this.args;
   }

   public final List<String> getFormatParts$kotlinpoet() {
      return this.formatParts;
   }

   public final boolean hasStatements$kotlinpoet() {
      Iterable var3 = (Iterable)this.formatParts;
      boolean var1 = var3 instanceof Collection;
      boolean var2 = false;
      if (var1 && ((Collection)var3).isEmpty()) {
         var1 = var2;
      } else {
         Iterator var4 = var3.iterator();

         while(true) {
            var1 = var2;
            if (!var4.hasNext()) {
               break;
            }

            if (StringsKt.contains$default((CharSequence)((String)var4.next()), (CharSequence)"«", false, 2, (Object)null)) {
               var1 = true;
               break;
            }
         }
      }

      return var1;
   }

   public int hashCode() {
      return this.toString().hashCode();
   }

   public final boolean isEmpty() {
      return this.formatParts.isEmpty();
   }

   public final boolean isNotEmpty() {
      return this.isEmpty() ^ true;
   }

   public final CodeBlock replaceAll$kotlinpoet(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "oldValue");
      Intrinsics.checkNotNullParameter(var2, "newValue");
      Iterable var4 = (Iterable)this.formatParts;
      Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
      Iterator var5 = var4.iterator();

      while(var5.hasNext()) {
         var3.add(StringsKt.replace$default((String)var5.next(), var1, var2, false, 4, (Object)null));
      }

      return new CodeBlock((List)var3, this.args);
   }

   public final Builder toBuilder() {
      Builder var1 = new Builder();
      CollectionsKt.addAll((Collection)var1.getFormatParts$kotlinpoet(), (Iterable)this.formatParts);
      var1.getArgs$kotlinpoet().addAll((Collection)this.args);
      return var1;
   }

   public String toString() {
      StringBuilder var3 = new StringBuilder();
      Closeable var1 = (Closeable)(new CodeWriter((Appendable)var3, (String)null, (Map)null, (Map)null, (Map)null, Integer.MAX_VALUE, 30, (DefaultConstructorMarker)null));

      try {
         CodeWriter.emitCode$default((CodeWriter)var1, this, false, false, 6, (Object)null);
         Unit var2 = Unit.INSTANCE;
      } catch (Throwable var9) {
         Throwable var11 = var9;

         try {
            throw var11;
         } finally {
            CloseableKt.closeFinally(var1, var9);
         }
      }

      CloseableKt.closeFinally(var1, (Throwable)null);
      String var10 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var10, "stringBuilder.toString()");
      return var10;
   }

   public final String toString$kotlinpoet(CodeWriter var1) {
      Intrinsics.checkNotNullParameter(var1, "codeWriter");
      return CodeWriterKt.buildCodeString(var1, (Function1)(new Function1<CodeWriter, Unit>(this) {
         final CodeBlock this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(CodeWriter var1) {
            Intrinsics.checkNotNullParameter(var1, "$this$buildCodeString");
            CodeWriter.emitCode$default(var1, this.this$0, false, false, 6, (Object)null);
         }
      }));
   }

   public final CodeBlock trim$kotlinpoet() {
      int var3 = this.formatParts.size();
      int var1 = 0;

      int var2;
      while(true) {
         var2 = var3;
         if (var1 >= var3) {
            break;
         }

         var2 = var3;
         if (!NO_ARG_PLACEHOLDERS.contains(this.formatParts.get(var1))) {
            break;
         }

         ++var1;
      }

      while(var1 < var2 && NO_ARG_PLACEHOLDERS.contains(this.formatParts.get(var2 - 1))) {
         --var2;
      }

      CodeBlock var4;
      if (var1 <= 0 && var2 >= this.formatParts.size()) {
         var4 = this;
      } else {
         var4 = new CodeBlock(this.formatParts.subList(var1, var2), this.args);
      }

      return var4;
   }

   public final CodeBlock withoutPrefix$kotlinpoet(CodeBlock var1) {
      Intrinsics.checkNotNullParameter(var1, "prefix");
      if (this.formatParts.size() < var1.formatParts.size()) {
         return null;
      } else if (this.args.size() < var1.args.size()) {
         return null;
      } else {
         Iterator var6 = ((Iterable)var1.formatParts).iterator();
         String var5 = null;
         int var2 = 0;

         int var3;
         for(int var4 = 0; var6.hasNext(); var4 = var3) {
            Object var7 = var6.next();
            if (var2 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            String var10 = (String)var7;
            if (!Intrinsics.areEqual(this.formatParts.get(var2), var10)) {
               if (var2 != var1.formatParts.size() - 1 || !StringsKt.startsWith$default((String)this.formatParts.get(var2), var10, false, 2, (Object)null)) {
                  return null;
               }

               var5 = ((String)this.formatParts.get(var2)).substring(var10.length());
               Intrinsics.checkNotNullExpressionValue(var5, "this as java.lang.String).substring(startIndex)");
            }

            var3 = var4;
            if (StringsKt.startsWith$default(var10, "%", false, 2, (Object)null)) {
               var3 = var4;
               if (!Companion.isMultiCharNoArgPlaceholder$kotlinpoet(var10.charAt(1))) {
                  if (!Intrinsics.areEqual(this.args.get(var4), var1.args.get(var4))) {
                     return null;
                  }

                  var3 = var4 + 1;
               }
            }

            ++var2;
         }

         ArrayList var9 = new ArrayList();
         if (var5 != null) {
            var9.add(var5);
         }

         var2 = var1.formatParts.size();

         for(var3 = this.formatParts.size(); var2 < var3; ++var2) {
            var9.add(this.formatParts.get(var2));
         }

         ArrayList var8 = new ArrayList();
         var2 = var1.args.size();

         for(var3 = this.args.size(); var2 < var3; ++var2) {
            var8.add(this.args.get(var2));
         }

         return new CodeBlock((List)var9, (List)var8);
      }
   }

   @Metadata(
      d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ+\u0010\n\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\b2\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000e\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u000fJ\"\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0002J \u0010\u0015\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\b2\u0010\u0010\u0016\u001a\f\u0012\u0004\u0012\u00020\b\u0012\u0002\b\u00030\u0017J+\u0010\u0018\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\b2\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000e\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u00012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0002J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0002J+\u0010\u001f\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\b2\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000e\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u000fJ\u0006\u0010!\u001a\u00020\fJ\u0006\u0010\"\u001a\u00020\u0000J\u0006\u0010#\u001a\u00020\u0000J\u0006\u0010$\u001a\u00020\u0000J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020&J\u0010\u0010(\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0001H\u0002J+\u0010)\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\b2\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u000e\"\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u000fJ\u0006\u0010*\u001a\u00020\u0000J\f\u0010+\u001a\u00020\b*\u00020\bH\u0002R\u001c\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0006¨\u0006,"},
      d2 = {"Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "", "()V", "args", "", "getArgs$kotlinpoet", "()Ljava/util/List;", "formatParts", "", "getFormatParts$kotlinpoet", "add", "codeBlock", "Lcom/squareup/kotlinpoet/CodeBlock;", "format", "", "(Ljava/lang/String;[Ljava/lang/Object;)Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "addArgument", "", "c", "", "arg", "addNamed", "arguments", "", "addStatement", "argToLiteral", "o", "argToName", "argToString", "argToType", "Lcom/squareup/kotlinpoet/TypeName;", "beginControlFlow", "controlFlow", "build", "clear", "endControlFlow", "indent", "isEmpty", "", "isNotEmpty", "logDeprecationWarning", "nextControlFlow", "unindent", "withOpeningBrace", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Builder {
      private final List<Object> args = (List)(new ArrayList());
      private final List<String> formatParts = (List)(new ArrayList());

      private final void addArgument(String var1, char var2, Object var3) {
         if (var2 == 'N') {
            ((Collection)this.args).add(UtilKt.escapeIfNecessary$default(this.argToName(var3), false, 1, (Object)null));
         } else if (var2 == 'L') {
            ((Collection)this.args).add(this.argToLiteral(var3));
         } else if (var2 == 'S') {
            ((Collection)this.args).add(this.argToString(var3));
         } else if (var2 == 'P') {
            Collection var4 = (Collection)this.args;
            if (!(var3 instanceof CodeBlock)) {
               var3 = this.argToString(var3);
            }

            var4.add(var3);
         } else if (var2 == 'T') {
            ((Collection)this.args).add(this.argToType(var3));
         } else {
            if (var2 != 'M') {
               StringCompanionObject var5 = StringCompanionObject.INSTANCE;
               var1 = String.format("invalid format string: '%s'", Arrays.copyOf(new Object[]{var1}, 1));
               Intrinsics.checkNotNullExpressionValue(var1, "format(format, *args)");
               throw new IllegalArgumentException(var1);
            }

            ((Collection)this.args).add(var3);
         }

      }

      private final Object argToLiteral(Object var1) {
         return var1;
      }

      private final String argToName(Object var1) {
         String var3;
         if (var1 instanceof CharSequence) {
            var3 = var1.toString();
         } else if (var1 instanceof ParameterSpec) {
            var3 = ((ParameterSpec)var1).getName();
         } else if (var1 instanceof PropertySpec) {
            var3 = ((PropertySpec)var1).getName();
         } else if (var1 instanceof FunSpec) {
            var3 = ((FunSpec)var1).getName();
         } else if (var1 instanceof TypeSpec) {
            var3 = ((TypeSpec)var1).getName();
            Intrinsics.checkNotNull(var3);
         } else {
            if (!(var1 instanceof MemberName)) {
               StringBuilder var2 = new StringBuilder();
               var2.append("expected name but was ");
               var2.append(var1);
               throw new IllegalArgumentException(var2.toString());
            }

            var3 = ((MemberName)var1).getSimpleName();
         }

         return var3;
      }

      private final String argToString(Object var1) {
         String var2;
         if (var1 != null) {
            var2 = var1.toString();
         } else {
            var2 = null;
         }

         return var2;
      }

      private final TypeName argToType(Object var1) {
         TypeName var3;
         if (var1 instanceof TypeName) {
            var3 = (TypeName)var1;
         } else if (var1 instanceof TypeMirror) {
            this.logDeprecationWarning(var1);
            var3 = TypeNames.get((TypeMirror)var1);
         } else if (var1 instanceof Element) {
            this.logDeprecationWarning(var1);
            TypeMirror var4 = ((Element)var1).asType();
            Intrinsics.checkNotNullExpressionValue(var4, "o.asType()");
            var3 = TypeNames.get(var4);
         } else if (var1 instanceof Type) {
            var3 = TypeNames.get((Type)var1);
         } else {
            if (!(var1 instanceof KClass)) {
               StringBuilder var2 = new StringBuilder();
               var2.append("expected type but was ");
               var2.append(var1);
               throw new IllegalArgumentException(var2.toString());
            }

            var3 = (TypeName)TypeNames.get((KClass)var1);
         }

         return var3;
      }

      private final void logDeprecationWarning(Object var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Deprecation warning: converting ");
         var2.append(var1);
         var2.append(" to TypeName. Conversion of TypeMirror and TypeElement is deprecated in KotlinPoet, use kotlin-metadata APIs instead.");
         String var3 = var2.toString();
         System.out.println(var3);
      }

      private final String withOpeningBrace(String var1) {
         StringBuilder var3;
         for(int var2 = var1.length() - 1; -1 < var2; --var2) {
            if (var1.charAt(var2) == '{') {
               var3 = new StringBuilder();
               var3.append(var1);
               var3.append('\n');
               return var3.toString();
            }

            if (var1.charAt(var2) == '}') {
               break;
            }
         }

         var3 = new StringBuilder();
         var3.append(var1);
         var3.append("·{\n");
         return var3.toString();
      }

      public final Builder add(CodeBlock var1) {
         Intrinsics.checkNotNullParameter(var1, "codeBlock");
         Builder var2 = (Builder)this;
         CollectionsKt.addAll((Collection)this.formatParts, (Iterable)var1.getFormatParts$kotlinpoet());
         this.args.addAll((Collection)var1.getArgs$kotlinpoet());
         return this;
      }

      public final Builder add(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var13 = (Builder)this;
         int[] var23 = new int[var2.length];
         int var4 = 0;
         boolean var8 = false;
         int var5 = 0;
         boolean var6 = false;

         while(true) {
            while(true) {
               int var7 = var1.length();
               boolean var10 = true;
               boolean var9 = true;
               StringBuilder var17;
               boolean var19;
               if (var4 >= var7) {
                  StringBuilder var16;
                  if (var8) {
                     if (var5 >= var2.length) {
                        var19 = true;
                     } else {
                        var19 = false;
                     }

                     if (!var19) {
                        var16 = new StringBuilder();
                        var16.append("unused arguments: expected ");
                        var16.append(var5);
                        var16.append(", received ");
                        var16.append(var2.length);
                        throw new IllegalArgumentException(var16.toString().toString());
                     }
                  }

                  if (var6) {
                     List var26 = (List)(new ArrayList());
                     var5 = var2.length;

                     for(var4 = 0; var4 < var5; ++var4) {
                        if (var23[var4] == 0) {
                           Collection var18 = (Collection)var26;
                           var16 = new StringBuilder();
                           var16.append('%');
                           var16.append(var4 + 1);
                           var18.add(var16.toString());
                        }
                     }

                     if (var26.size() == 1) {
                        var1 = "";
                     } else {
                        var1 = "s";
                     }

                     if (!var26.isEmpty()) {
                        var17 = new StringBuilder();
                        var17.append("unused argument");
                        var17.append(var1);
                        var17.append(": ");
                        var17.append(CollectionsKt.joinToString$default((Iterable)var26, (CharSequence)", ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null));
                        throw new IllegalArgumentException(var17.toString().toString());
                     }
                  }

                  return this;
               }

               if (CodeBlock.Companion.isSingleCharNoArgPlaceholder$kotlinpoet(var1.charAt(var4))) {
                  ((Collection)this.formatParts).add(String.valueOf(var1.charAt(var4)));
                  ++var4;
               } else {
                  int var22;
                  Collection var25;
                  if (var1.charAt(var4) != '%') {
                     var22 = CodeBlock.Companion.nextPotentialPlaceholderPosition$kotlinpoet(var1, var4 + 1);
                     var7 = var22;
                     if (var22 == -1) {
                        var7 = var1.length();
                     }

                     var25 = (Collection)this.formatParts;
                     String var27 = var1.substring(var4, var7);
                     Intrinsics.checkNotNullExpressionValue(var27, "this as java.lang.String…ing(startIndex, endIndex)");
                     var25.add(var27);
                     var4 = var7;
                  } else {
                     int var11 = var4 + 1;
                     var7 = var11;

                     while(true) {
                        if (var7 < var1.length()) {
                           var19 = true;
                        } else {
                           var19 = false;
                        }

                        if (!var19) {
                           var17 = new StringBuilder();
                           var17.append("dangling format characters in '");
                           var17.append(var1);
                           var17.append('\'');
                           throw new IllegalArgumentException(var17.toString().toString());
                        }

                        var4 = var7 + 1;
                        char var3 = var1.charAt(var7);
                        boolean var21;
                        if ('0' <= var3 && var3 < ':') {
                           var21 = true;
                        } else {
                           var21 = false;
                        }

                        if (!var21) {
                           int var12 = var4 - 1;
                           StringBuilder var15;
                           if (CodeBlock.Companion.isMultiCharNoArgPlaceholder$kotlinpoet(var3)) {
                              if (var11 == var12) {
                                 var21 = var9;
                              } else {
                                 var21 = false;
                              }

                              if (!var21) {
                                 throw new IllegalArgumentException("%% may not have an index".toString());
                              }

                              var25 = (Collection)this.formatParts;
                              var15 = new StringBuilder();
                              var15.append('%');
                              var15.append(var3);
                              var25.add(var15.toString());
                              break;
                           }

                           if (var11 < var12) {
                              String var14 = var1.substring(var11, var12);
                              Intrinsics.checkNotNullExpressionValue(var14, "this as java.lang.String…ing(startIndex, endIndex)");
                              var22 = Integer.parseInt(var14) - 1;
                              if (var2.length == 0) {
                                 var6 = true;
                              } else {
                                 var6 = false;
                              }

                              if (var6 ^ true) {
                                 int var20 = var22 % var2.length;
                                 int var10002 = var23[var20]++;
                              }

                              var6 = true;
                              var7 = var5;
                              var5 = var22;
                           } else {
                              var7 = var5 + 1;
                              var8 = true;
                           }

                           if (var5 >= 0 && var5 < var2.length) {
                              var9 = true;
                           } else {
                              var9 = false;
                           }

                           if (!var9) {
                              StringBuilder var24 = new StringBuilder();
                              var24.append("index ");
                              var24.append(var5 + 1);
                              var24.append(" for '");
                              var1 = var1.substring(var11 - 1, var12 + 1);
                              Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String…ing(startIndex, endIndex)");
                              var24.append(var1);
                              var24.append("' not in range (received ");
                              var24.append(var2.length);
                              var24.append(" arguments)");
                              throw new IllegalArgumentException(var24.toString().toString());
                           }

                           var9 = var10;
                           if (var6) {
                              if (!var8) {
                                 var9 = var10;
                              } else {
                                 var9 = false;
                              }
                           }

                           if (!var9) {
                              throw new IllegalArgumentException("cannot mix indexed and positional parameters".toString());
                           }

                           this.addArgument(var1, var3, var2[var5]);
                           var25 = (Collection)this.formatParts;
                           var15 = new StringBuilder();
                           var15.append('%');
                           var15.append(var3);
                           var25.add(var15.toString());
                           var5 = var7;
                           break;
                        }

                        var7 = var4;
                     }
                  }
               }
            }
         }
      }

      public final Builder addNamed(String var1, Map<String, ?> var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "arguments");
         Builder var7 = (Builder)this;
         Iterator var8 = var2.keySet().iterator();

         StringBuilder var10;
         String var14;
         while(var8.hasNext()) {
            var14 = (String)var8.next();
            if (!CodeBlock.LOWERCASE.matches((CharSequence)var14)) {
               var10 = new StringBuilder();
               var10.append("argument '");
               var10.append(var14);
               var10.append("' must start with a lowercase character");
               throw new IllegalArgumentException(var10.toString().toString());
            }
         }

         int var4 = 0;

         while(var4 < var1.length()) {
            int var6 = CodeBlock.Companion.nextPotentialPlaceholderPosition$kotlinpoet(var1, var4);
            if (var6 == -1) {
               Collection var12 = (Collection)this.formatParts;
               var1 = var1.substring(var4, var1.length());
               Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String…ing(startIndex, endIndex)");
               var12.add(var1);
               break;
            }

            int var5 = var4;
            Collection var16;
            if (var4 != var6) {
               var16 = (Collection)this.formatParts;
               var14 = var1.substring(var4, var6);
               Intrinsics.checkNotNullExpressionValue(var14, "this as java.lang.String…ing(startIndex, endIndex)");
               var16.add(var14);
               var5 = var6;
            }

            MatchResult var15 = null;
            var4 = StringsKt.indexOf$default((CharSequence)var1, ':', var5, false, 4, (Object)null);
            if (var4 != -1) {
               var4 = RangesKt.coerceAtMost(var4 + 2, var1.length());
               Regex var17 = CodeBlock.NAMED_ARGUMENT;
               var14 = var1.substring(var5, var4);
               Intrinsics.checkNotNullExpressionValue(var14, "this as java.lang.String…ing(startIndex, endIndex)");
               var15 = var17.matchEntire((CharSequence)var14);
            }

            boolean var13 = true;
            if (var15 != null) {
               String var18 = (String)var15.getGroupValues().get(1);
               if (!var2.containsKey(var18)) {
                  var10 = new StringBuilder();
                  var10.append("Missing named argument for %");
                  var10.append(var18);
                  throw new IllegalArgumentException(var10.toString().toString());
               }

               char var3 = StringsKt.first((CharSequence)var15.getGroupValues().get(2));
               this.addArgument(var1, var3, var2.get(var18));
               Collection var9 = (Collection)this.formatParts;
               StringBuilder var19 = new StringBuilder();
               var19.append('%');
               var19.append(var3);
               var9.add(var19.toString());
               var4 = var5 + var15.getRange().getLast() + 1;
            } else if (CodeBlock.Companion.isSingleCharNoArgPlaceholder$kotlinpoet(var1.charAt(var5))) {
               var16 = (Collection)this.formatParts;
               var4 = var5 + 1;
               var14 = var1.substring(var5, var4);
               Intrinsics.checkNotNullExpressionValue(var14, "this as java.lang.String…ing(startIndex, endIndex)");
               var16.add(var14);
            } else {
               if (var5 >= var1.length() - 1) {
                  var13 = false;
               }

               if (!var13) {
                  throw new IllegalArgumentException("dangling % at end".toString());
               }

               Companion var20 = CodeBlock.Companion;
               var4 = var5 + 1;
               if (!var20.isMultiCharNoArgPlaceholder$kotlinpoet(var1.charAt(var4))) {
                  StringBuilder var11 = new StringBuilder();
                  var11.append("unknown format %");
                  var11.append(var1.charAt(var4));
                  var11.append(" at ");
                  var11.append(var4);
                  var11.append(" in '");
                  var11.append(var1);
                  var11.append('\'');
                  throw new IllegalArgumentException(var11.toString().toString());
               }

               var16 = (Collection)this.formatParts;
               var4 = var5 + 2;
               var14 = var1.substring(var5, var4);
               Intrinsics.checkNotNullExpressionValue(var14, "this as java.lang.String…ing(startIndex, endIndex)");
               var16.add(var14);
            }
         }

         return this;
      }

      public final Builder addStatement(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         this.add("«");
         this.add(var1, Arrays.copyOf(var2, var2.length));
         this.add("\n»");
         return this;
      }

      public final Builder beginControlFlow(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "controlFlow");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         this.add(this.withOpeningBrace(var1), Arrays.copyOf(var2, var2.length));
         this.indent();
         return this;
      }

      public final CodeBlock build() {
         return new CodeBlock(UtilKt.toImmutableList((Collection)this.formatParts), UtilKt.toImmutableList((Collection)this.args), (DefaultConstructorMarker)null);
      }

      public final Builder clear() {
         Builder var1 = (Builder)this;
         this.formatParts.clear();
         this.args.clear();
         return this;
      }

      public final Builder endControlFlow() {
         Builder var1 = (Builder)this;
         this.unindent();
         this.add("}\n");
         return this;
      }

      public final List<Object> getArgs$kotlinpoet() {
         return this.args;
      }

      public final List<String> getFormatParts$kotlinpoet() {
         return this.formatParts;
      }

      public final Builder indent() {
         Builder var1 = (Builder)this;
         ((Collection)this.formatParts).add("⇥");
         return this;
      }

      public final boolean isEmpty() {
         return this.formatParts.isEmpty();
      }

      public final boolean isNotEmpty() {
         return this.isEmpty() ^ true;
      }

      public final Builder nextControlFlow(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "controlFlow");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         this.unindent();
         StringBuilder var4 = new StringBuilder();
         var4.append("}·");
         var4.append(var1);
         var4.append("·{\n");
         this.add(var4.toString(), Arrays.copyOf(var2, var2.length));
         this.indent();
         return this;
      }

      public final Builder unindent() {
         Builder var1 = (Builder)this;
         ((Collection)this.formatParts).add("⇤");
         return this;
      }
   }

   @Metadata(
      d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010\f\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0007J-\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u000e2\u0016\u0010\u001e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u001f\"\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010 J\u0019\u0010!\u001a\u00020\u0004*\u00020\u000e2\u0006\u0010\"\u001a\u00020\u0004H\u0000¢\u0006\u0002\b#R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\u0010\u001a\u00020\u0011*\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u00020\u0011*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u00020\u0011*\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0014¨\u0006$"},
      d2 = {"Lcom/squareup/kotlinpoet/CodeBlock$Companion;", "", "()V", "ARG_NAME", "", "EMPTY", "Lcom/squareup/kotlinpoet/CodeBlock;", "getEMPTY$kotlinpoet", "()Lcom/squareup/kotlinpoet/CodeBlock;", "LOWERCASE", "Lkotlin/text/Regex;", "NAMED_ARGUMENT", "NO_ARG_PLACEHOLDERS", "", "", "TYPE_NAME", "isMultiCharNoArgPlaceholder", "", "", "isMultiCharNoArgPlaceholder$kotlinpoet", "(C)Z", "isPlaceholder", "isPlaceholder$kotlinpoet", "(Ljava/lang/String;)Z", "isSingleCharNoArgPlaceholder", "isSingleCharNoArgPlaceholder$kotlinpoet", "builder", "Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "of", "format", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Lcom/squareup/kotlinpoet/CodeBlock;", "nextPotentialPlaceholderPosition", "startIndex", "nextPotentialPlaceholderPosition$kotlinpoet", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      @JvmStatic
      public final Builder builder() {
         return new Builder();
      }

      public final CodeBlock getEMPTY$kotlinpoet() {
         return CodeBlock.EMPTY;
      }

      public final boolean isMultiCharNoArgPlaceholder$kotlinpoet(char var1) {
         boolean var2;
         if (var1 == '%') {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public final boolean isPlaceholder$kotlinpoet(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         int var2 = var1.length();
         boolean var4 = true;
         boolean var3;
         if (var2 == 1) {
            var3 = var4;
            if (this.isSingleCharNoArgPlaceholder$kotlinpoet(StringsKt.first((CharSequence)var1))) {
               return var3;
            }
         }

         if (var1.length() == 2 && this.isMultiCharNoArgPlaceholder$kotlinpoet(StringsKt.first((CharSequence)var1))) {
            var3 = var4;
         } else {
            var3 = false;
         }

         return var3;
      }

      public final boolean isSingleCharNoArgPlaceholder$kotlinpoet(char var1) {
         return UtilKt.isOneOf$default(var1, '⇥', '⇤', '«', '»', (Object)null, (Object)null, 48, (Object)null);
      }

      public final int nextPotentialPlaceholderPosition$kotlinpoet(String var1, int var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         return StringsKt.indexOfAny$default((CharSequence)var1, new char[]{'%', '«', '»', '⇥', '⇤'}, var2, false, 4, (Object)null);
      }

      @JvmStatic
      public final CodeBlock of(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         return (new Builder()).add(var1, Arrays.copyOf(var2, var2.length)).build();
      }
   }
}
