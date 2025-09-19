package com.squareup.kotlinpoet;

import java.io.Closeable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.lang.model.element.Element;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.ExecutableType;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.type.TypeVariable;
import javax.lang.model.util.Types;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.Strictfp;
import kotlin.jvm.Synchronized;
import kotlin.jvm.Throws;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 c2\u00020\u00012\u00020\u0002:\u0002bcB#\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0002\u0010\bJ\u0016\u0010D\u001a\u00020\u001e2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002J\u0016\u0010F\u001a\u00020\u001e2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002J7\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010\u00182\f\u0010E\u001a\b\u0012\u0004\u0012\u00020'0&2\b\b\u0002\u0010L\u001a\u00020\u001eH\u0000¢\u0006\u0002\bMJ\u001a\u0010N\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\b\u0010K\u001a\u0004\u0018\u00010\u0018H\u0002J\b\u0010O\u001a\u00020\u001eH\u0002J\u0013\u0010P\u001a\u00020\u001e2\b\u0010Q\u001a\u0004\u0018\u00010>H\u0096\u0002J\b\u0010R\u001a\u00020SH\u0016J\b\u0010T\u001a\u00020\u000fH\u0002J\u0017\u0010U\u001a\u0004\u0018\u0001002\u0006\u0010*\u001a\u00020\u0018H\u0000¢\u0006\u0002\bVJ\u0016\u0010W\u001a\u00020\u001e2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002J(\u0010X\u001a\u0004\u0018\u0001HY\"\b\b\u0000\u0010Y*\u00020>2\f\u0010Z\u001a\b\u0012\u0004\u0012\u0002HY0[H\u0096\u0001¢\u0006\u0002\u0010\\J(\u0010X\u001a\u0004\u0018\u0001HY\"\b\b\u0000\u0010Y*\u00020>2\f\u0010Z\u001a\b\u0012\u0004\u0012\u0002HY0=H\u0096\u0001¢\u0006\u0002\u0010]J\u0012\u0010^\u001a\u00020\u00042\b\b\u0002\u0010*\u001a\u00020\u0018H\u0007J\b\u0010_\u001a\u00020\u0018H\u0016J\u000e\u0010`\u001a\u0004\u0018\u00010\u000f*\u00020\u000fH\u0002J\f\u0010a\u001a\u00020\u000f*\u00020\u000fH\u0002R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\rR\u000e\u0010\u0007\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001fR\u0011\u0010 \u001a\u00020\u001e8F¢\u0006\u0006\u001a\u0004\b \u0010\u001fR\u000e\u0010!\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010#\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0011R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001aR\u0018\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\nX\u0096\u0005¢\u0006\u0006\u001a\u0004\b.\u0010\rR\u0017\u0010/\u001a\b\u0012\u0004\u0012\u0002000\n¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\rR\u0011\u00102\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0011R\u0013\u00104\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R\u0011\u00107\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0011R\u0013\u00109\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b:\u00106R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010;\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030=\u0012\u0004\u0012\u00020>0<8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020B0\n¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\r¨\u0006d"},
   d2 = {"Lcom/squareup/kotlinpoet/FunSpec;", "Lcom/squareup/kotlinpoet/Taggable;", "Lcom/squareup/kotlinpoet/OriginatingElementsHolder;", "builder", "Lcom/squareup/kotlinpoet/FunSpec$Builder;", "tagMap", "Lcom/squareup/kotlinpoet/TagMap;", "delegateOriginatingElementsHolder", "(Lcom/squareup/kotlinpoet/FunSpec$Builder;Lcom/squareup/kotlinpoet/TagMap;Lcom/squareup/kotlinpoet/OriginatingElementsHolder;)V", "annotations", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "getAnnotations", "()Ljava/util/List;", "body", "Lcom/squareup/kotlinpoet/CodeBlock;", "getBody", "()Lcom/squareup/kotlinpoet/CodeBlock;", "contextReceiverTypes", "Lcom/squareup/kotlinpoet/TypeName;", "getContextReceiverTypes$annotations", "()V", "getContextReceiverTypes", "delegateConstructor", "", "getDelegateConstructor", "()Ljava/lang/String;", "delegateConstructorArguments", "getDelegateConstructorArguments", "isAccessor", "", "()Z", "isConstructor", "isEmptySetter", "isExternalGetter", "kdoc", "getKdoc", "modifiers", "", "Lcom/squareup/kotlinpoet/KModifier;", "getModifiers", "()Ljava/util/Set;", "name", "getName", "originatingElements", "Ljavax/lang/model/element/Element;", "getOriginatingElements", "parameters", "Lcom/squareup/kotlinpoet/ParameterSpec;", "getParameters", "receiverKdoc", "getReceiverKdoc", "receiverType", "getReceiverType", "()Lcom/squareup/kotlinpoet/TypeName;", "returnKdoc", "getReturnKdoc", "returnType", "getReturnType", "tags", "", "Lkotlin/reflect/KClass;", "", "getTags", "()Ljava/util/Map;", "typeVariables", "Lcom/squareup/kotlinpoet/TypeVariableName;", "getTypeVariables", "canBodyBeOmitted", "implicitModifiers", "canNotHaveBody", "emit", "", "codeWriter", "Lcom/squareup/kotlinpoet/CodeWriter;", "enclosingName", "includeKdocTags", "emit$kotlinpoet", "emitSignature", "emitUnitReturnType", "equals", "other", "hashCode", "", "kdocWithTags", "parameter", "parameter$kotlinpoet", "shouldOmitBody", "tag", "T", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "toBuilder", "toString", "asExpressionBody", "returnsWithoutLinebreak", "Builder", "Companion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class FunSpec implements Taggable, OriginatingElementsHolder {
   private static final String CONSTRUCTOR = "constructor()";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String GETTER = "get()";
   private static final CodeBlock RETURN_EXPRESSION_BODY_PREFIX_NBSP;
   private static final CodeBlock RETURN_EXPRESSION_BODY_PREFIX_SPACE;
   public static final String SETTER = "set()";
   private static final CodeBlock THROW_EXPRESSION_BODY_PREFIX_NBSP;
   private static final CodeBlock THROW_EXPRESSION_BODY_PREFIX_SPACE;
   private final List<AnnotationSpec> annotations;
   private final CodeBlock body;
   private final List<TypeName> contextReceiverTypes;
   private final String delegateConstructor;
   private final List<CodeBlock> delegateConstructorArguments;
   private final OriginatingElementsHolder delegateOriginatingElementsHolder;
   private final boolean isEmptySetter;
   private final boolean isExternalGetter;
   private final CodeBlock kdoc;
   private final Set<KModifier> modifiers;
   private final String name;
   private final List<ParameterSpec> parameters;
   private final CodeBlock receiverKdoc;
   private final TypeName receiverType;
   private final CodeBlock returnKdoc;
   private final TypeName returnType;
   private final TagMap tagMap;
   private final List<TypeVariableName> typeVariables;

   static {
      RETURN_EXPRESSION_BODY_PREFIX_SPACE = CodeBlock.Companion.of("return ");
      RETURN_EXPRESSION_BODY_PREFIX_NBSP = CodeBlock.Companion.of("return·");
      THROW_EXPRESSION_BODY_PREFIX_SPACE = CodeBlock.Companion.of("throw ");
      THROW_EXPRESSION_BODY_PREFIX_NBSP = CodeBlock.Companion.of("throw·");
   }

   private FunSpec(Builder var1, TagMap var2, OriginatingElementsHolder var3) {
      this.tagMap = var2;
      this.delegateOriginatingElementsHolder = var3;
      String var14 = var1.getName$kotlinpoet();
      this.name = var14;
      this.kdoc = var1.getKdoc$kotlinpoet().build();
      this.returnKdoc = var1.getReturnKdoc$kotlinpoet();
      this.receiverKdoc = var1.getReceiverKdoc$kotlinpoet();
      this.annotations = UtilKt.toImmutableList((Collection)var1.getAnnotations());
      Set var9 = UtilKt.toImmutableSet((Collection)var1.getModifiers());
      this.modifiers = var9;
      List var10 = UtilKt.toImmutableList((Collection)var1.getTypeVariables());
      this.typeVariables = var10;
      this.receiverType = var1.getReceiverType$kotlinpoet();
      this.contextReceiverTypes = UtilKt.toImmutableList((Collection)var1.getContextReceiverTypes$kotlinpoet());
      this.returnType = var1.getReturnType$kotlinpoet();
      List var8 = UtilKt.toImmutableList((Collection)var1.getParameters());
      this.parameters = var8;
      this.delegateConstructor = var1.getDelegateConstructor$kotlinpoet();
      this.delegateConstructorArguments = UtilKt.toImmutableList((Collection)var1.getDelegateConstructorArguments$kotlinpoet());
      CodeBlock var16 = var1.getBody$kotlinpoet().build();
      this.body = var16;
      boolean var6 = Intrinsics.areEqual(var14, "get()");
      boolean var5 = false;
      if (var6 && var1.getModifiers().contains(KModifier.EXTERNAL)) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.isExternalGetter = var6;
      boolean var7;
      if (Intrinsics.areEqual(var14, "set()") && var8.isEmpty()) {
         var7 = true;
      } else {
         var7 = false;
      }

      this.isEmptySetter = var7;
      boolean var4;
      if (!var16.isEmpty() && UtilKt.containsAnyOf((Collection)var1.getModifiers(), KModifier.ABSTRACT, KModifier.EXPECT)) {
         var4 = false;
      } else {
         var4 = true;
      }

      if (!var4) {
         StringBuilder var15 = new StringBuilder();
         var15.append("abstract or expect function ");
         var15.append(var1.getName$kotlinpoet());
         var15.append(" cannot have code");
         throw new IllegalArgumentException(var15.toString().toString());
      } else {
         if (Intrinsics.areEqual(var14, "get()")) {
            if (var6 && !var16.isEmpty()) {
               var4 = false;
            } else {
               var4 = true;
            }

            if (!var4) {
               throw new IllegalArgumentException("external getter cannot have code".toString());
            }
         } else if (Intrinsics.areEqual(var14, "set()")) {
            if (var8.size() <= 1) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (!var4) {
               StringBuilder var13 = new StringBuilder();
               var13.append(var14);
               var13.append(" can have at most one parameter");
               throw new IllegalArgumentException(var13.toString().toString());
            }

            if (!(((Collection)var8).isEmpty() ^ true) && !var16.isEmpty()) {
               var4 = false;
            } else {
               var4 = true;
            }

            if (!var4) {
               throw new IllegalArgumentException("parameterless setter cannot have code".toString());
            }
         }

         label79: {
            if (!var9.contains(KModifier.INLINE)) {
               label119: {
                  Iterable var11 = (Iterable)var10;
                  if (!(var11 instanceof Collection) || !((Collection)var11).isEmpty()) {
                     Iterator var12 = var11.iterator();

                     while(var12.hasNext()) {
                        if (((TypeVariableName)var12.next()).isReified()) {
                           var4 = false;
                           break label119;
                        }
                     }
                  }

                  var4 = true;
               }

               if (!var4) {
                  break label79;
               }
            }

            var5 = true;
         }

         if (!var5) {
            throw new IllegalArgumentException("only type parameters of inline functions can be reified!".toString());
         }
      }
   }

   // $FF: synthetic method
   FunSpec(Builder var1, TagMap var2, OriginatingElementsHolder var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 2) != 0) {
         var2 = TaggableKt.buildTagMap((Taggable.Builder)var1);
      }

      if ((var4 & 4) != 0) {
         var3 = (OriginatingElementsHolder)OriginatingElementsHolderKt.buildOriginatingElements((OriginatingElementsHolder.Builder)var1);
      }

      this(var1, var2, var3);
   }

   private final CodeBlock asExpressionBody(CodeBlock var1) {
      CodeBlock var2 = var1.trim$kotlinpoet();
      CodeBlock var3 = var2.withoutPrefix$kotlinpoet(RETURN_EXPRESSION_BODY_PREFIX_SPACE);
      var1 = var3;
      if (var3 == null) {
         var1 = var2.withoutPrefix$kotlinpoet(RETURN_EXPRESSION_BODY_PREFIX_NBSP);
      }

      if (var1 != null) {
         return var1;
      } else {
         var1 = var2;
         if (var2.withoutPrefix$kotlinpoet(THROW_EXPRESSION_BODY_PREFIX_SPACE) == null) {
            if (var2.withoutPrefix$kotlinpoet(THROW_EXPRESSION_BODY_PREFIX_NBSP) != null) {
               var1 = var2;
            } else {
               var1 = null;
            }
         }

         return var1;
      }
   }

   @JvmStatic
   public static final Builder builder(String var0) {
      return Companion.builder(var0);
   }

   private final boolean canBodyBeOmitted(Set<? extends KModifier> var1) {
      boolean var2;
      if (!this.isConstructor() && !SetsKt.plus(this.modifiers, (Iterable)var1).contains(KModifier.EXTERNAL) && !this.modifiers.contains(KModifier.ABSTRACT)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private final boolean canNotHaveBody(Set<? extends KModifier> var1) {
      boolean var2;
      if (!this.modifiers.contains(KModifier.ABSTRACT) && !SetsKt.plus(this.modifiers, (Iterable)var1).contains(KModifier.EXPECT)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   @JvmStatic
   public static final Builder constructorBuilder() {
      return Companion.constructorBuilder();
   }

   // $FF: synthetic method
   public static void emit$kotlinpoet$default(FunSpec var0, CodeWriter var1, String var2, Set var3, boolean var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = false;
      }

      var0.emit$kotlinpoet(var1, var2, var3, var4);
   }

   private final void emitSignature(CodeWriter var1, String var2) {
      TypeName var4;
      if (this.isConstructor()) {
         var1.emitCode("constructor", var2);
      } else if (Intrinsics.areEqual(this.name, "get()")) {
         var1.emitCode("get");
      } else if (Intrinsics.areEqual(this.name, "set()")) {
         var1.emitCode("set");
      } else {
         var4 = this.receiverType;
         if (var4 != null) {
            if (var4 instanceof LambdaTypeName) {
               var1.emitCode("(%T).", var4);
            } else {
               var1.emitCode("%T.", var4);
            }
         }

         var1.emitCode("%N", this);
      }

      if (!this.isEmptySetter && !this.isExternalGetter) {
         ParameterSpecKt.emit$default(this.parameters, var1, false, (Function1)(new Function1<ParameterSpec, Unit>(var1, this) {
            final CodeWriter $codeWriter;
            final FunSpec this$0;

            {
               this.$codeWriter = var1;
               this.this$0 = var2;
            }

            public final void invoke(ParameterSpec var1) {
               Intrinsics.checkNotNullParameter(var1, "param");
               ParameterSpec.emit$kotlinpoet$default(var1, this.$codeWriter, Intrinsics.areEqual(this.this$0.getName(), "set()") ^ true, false, false, 12, (Object)null);
            }
         }), 2, (Object)null);
      }

      var4 = this.returnType;
      if (var4 != null) {
         var1.emitCode(": %T", var4);
      } else if (this.emitUnitReturnType()) {
         var1.emitCode(": %T", TypeNames.UNIT);
      }

      if (this.delegateConstructor != null) {
         Collection var5 = (Collection)this.delegateConstructorArguments;
         StringBuilder var3 = new StringBuilder();
         var3.append(" : ");
         var3.append(this.delegateConstructor);
         var3.append('(');
         CodeWriter.emitCode$default(var1, CodeBlocks.joinToCode$default(var5, (CharSequence)null, (CharSequence)var3.toString(), (CharSequence)")", 1, (Object)null), false, false, 6, (Object)null);
      }

   }

   private final boolean emitUnitReturnType() {
      boolean var1 = this.isConstructor();
      boolean var2 = false;
      if (var1) {
         return false;
      } else {
         var1 = var2;
         if (!Intrinsics.areEqual(this.name, "get()")) {
            if (Intrinsics.areEqual(this.name, "set()")) {
               var1 = var2;
            } else {
               var1 = var2;
               if (this.asExpressionBody(this.body) == null) {
                  var1 = true;
               }
            }
         }

         return var1;
      }
   }

   // $FF: synthetic method
   public static void getContextReceiverTypes$annotations() {
   }

   @JvmStatic
   public static final Builder getterBuilder() {
      return Companion.getterBuilder();
   }

   private final CodeBlock kdocWithTags() {
      CodeBlock.Builder var5 = UtilKt.ensureEndsWithNewLine(this.kdoc).toBuilder();
      boolean var4 = var5.isNotEmpty();
      boolean var1;
      if (this.receiverKdoc.isNotEmpty()) {
         if (var4) {
            var5.add("\n");
            var1 = true;
         } else {
            var1 = false;
         }

         var5.add("@receiver %L", UtilKt.ensureEndsWithNewLine(this.receiverKdoc));
      } else {
         var1 = false;
      }

      Iterator var6 = ((Iterable)this.parameters).iterator();

      boolean var2;
      for(int var3 = 0; var6.hasNext(); var1 = var2) {
         Object var7 = var6.next();
         if (var3 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         ParameterSpec var8 = (ParameterSpec)var7;
         var2 = var1;
         if (var8.getKdoc().isNotEmpty()) {
            var2 = var1;
            if (!var1) {
               var2 = var1;
               if (var3 == 0) {
                  var2 = var1;
                  if (var4) {
                     var5.add("\n");
                     var2 = true;
                  }
               }
            }

            var5.add("@param %L %L", var8.getName(), UtilKt.ensureEndsWithNewLine(var8.getKdoc()));
         }

         ++var3;
      }

      if (this.returnKdoc.isNotEmpty()) {
         if (!var1 && var4) {
            var5.add("\n");
         }

         var5.add("@return %L", UtilKt.ensureEndsWithNewLine(this.returnKdoc));
      }

      return var5.build();
   }

   @JvmStatic
   public static final Builder overriding(ExecutableElement var0) {
      return Companion.overriding(var0);
   }

   @Deprecated(
      level = DeprecationLevel.WARNING,
      message = "Element APIs don't give complete information on Kotlin types. Consider using the kotlinpoet-metadata APIs instead."
   )
   @JvmStatic
   public static final Builder overriding(ExecutableElement var0, DeclaredType var1, Types var2) {
      return Companion.overriding(var0, var1, var2);
   }

   private final CodeBlock returnsWithoutLinebreak(CodeBlock var1) {
      String var6 = (String)RETURN_EXPRESSION_BODY_PREFIX_SPACE.getFormatParts$kotlinpoet().get(0);
      String var7 = (String)RETURN_EXPRESSION_BODY_PREFIX_NBSP.getFormatParts$kotlinpoet().get(0);
      Iterator var8 = var1.getFormatParts$kotlinpoet().iterator();
      CodeBlock.Builder var4 = null;
      int var2 = 0;

      while(var8.hasNext()) {
         int var3 = var2 + 1;
         String var9 = (String)var8.next();
         if (StringsKt.startsWith$default(var9, var6, false, 2, (Object)null)) {
            CodeBlock.Builder var5 = var4;
            if (var4 == null) {
               var5 = var1.toBuilder();
            }

            var5.getFormatParts$kotlinpoet().set(var2, StringsKt.replaceFirst$default(var9, var6, var7, false, 4, (Object)null));
            var2 = var3;
            var4 = var5;
         } else {
            var2 = var3;
         }
      }

      CodeBlock var10;
      if (var4 != null) {
         CodeBlock var11 = var4.build();
         var10 = var11;
         if (var11 != null) {
            return var10;
         }
      }

      var10 = var1;
      return var10;
   }

   @JvmStatic
   public static final Builder setterBuilder() {
      return Companion.setterBuilder();
   }

   private final boolean shouldOmitBody(Set<? extends KModifier> var1) {
      boolean var3 = this.canNotHaveBody(var1);
      boolean var2 = true;
      if (var3) {
         if (this.body.isEmpty()) {
            return true;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("function ");
            var4.append(this.name);
            var4.append(" cannot have code");
            throw new IllegalStateException(var4.toString().toString());
         }
      } else {
         if (!this.canBodyBeOmitted(var1) || !this.body.isEmpty()) {
            var2 = false;
         }

         return var2;
      }
   }

   // $FF: synthetic method
   public static Builder toBuilder$default(FunSpec var0, String var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = var0.name;
      }

      return var0.toBuilder(var1);
   }

   public final void emit$kotlinpoet(CodeWriter var1, String var2, Set<? extends KModifier> var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "codeWriter");
      Intrinsics.checkNotNullParameter(var3, "implicitModifiers");
      if (var4) {
         var1.emitKdoc(this.kdocWithTags());
      } else {
         var1.emitKdoc(UtilKt.ensureEndsWithNewLine(this.kdoc));
      }

      var1.emitContextReceivers(this.contextReceiverTypes, "\n");
      var1.emitAnnotations(this.annotations, false);
      var1.emitModifiers(this.modifiers, var3);
      if (!this.isConstructor() && !Companion.isAccessor$kotlinpoet(this.name)) {
         var1.emitCode("fun·");
      }

      if (((Collection)this.typeVariables).isEmpty() ^ true) {
         var1.emitTypeVariables(this.typeVariables);
         CodeWriter.emit$default(var1, " ", false, 2, (Object)null);
      }

      this.emitSignature(var1, var2);
      var1.emitWhereBlock(this.typeVariables);
      if (this.shouldOmitBody(var3)) {
         CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
      } else {
         CodeBlock var5 = this.asExpressionBody(this.body);
         if (var5 != null) {
            CodeWriter.emitCode$default(var1, CodeBlock.Companion.of(" = %L", var5), false, true, 2, (Object)null);
         } else if (!this.isEmptySetter) {
            var1.emitCode("·{\n");
            CodeWriter.indent$default(var1, 0, 1, (Object)null);
            CodeWriter.emitCode$default(var1, this.returnsWithoutLinebreak(this.body), false, true, 2, (Object)null);
            CodeWriter.unindent$default(var1, 0, 1, (Object)null);
            CodeWriter.emit$default(var1, "}\n", false, 2, (Object)null);
         } else {
            CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
         }

      }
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

   public final List<AnnotationSpec> getAnnotations() {
      return this.annotations;
   }

   public final CodeBlock getBody() {
      return this.body;
   }

   public final List<TypeName> getContextReceiverTypes() {
      return this.contextReceiverTypes;
   }

   public final String getDelegateConstructor() {
      return this.delegateConstructor;
   }

   public final List<CodeBlock> getDelegateConstructorArguments() {
      return this.delegateConstructorArguments;
   }

   public final CodeBlock getKdoc() {
      return this.kdoc;
   }

   public final Set<KModifier> getModifiers() {
      return this.modifiers;
   }

   public final String getName() {
      return this.name;
   }

   public List<Element> getOriginatingElements() {
      return this.delegateOriginatingElementsHolder.getOriginatingElements();
   }

   public final List<ParameterSpec> getParameters() {
      return this.parameters;
   }

   public final CodeBlock getReceiverKdoc() {
      return this.receiverKdoc;
   }

   public final TypeName getReceiverType() {
      return this.receiverType;
   }

   public final CodeBlock getReturnKdoc() {
      return this.returnKdoc;
   }

   public final TypeName getReturnType() {
      return this.returnType;
   }

   public Map<KClass<?>, Object> getTags() {
      return this.tagMap.getTags();
   }

   public final List<TypeVariableName> getTypeVariables() {
      return this.typeVariables;
   }

   public int hashCode() {
      return this.toString().hashCode();
   }

   public final boolean isAccessor() {
      return Companion.isAccessor$kotlinpoet(this.name);
   }

   public final boolean isConstructor() {
      return Companion.isConstructor$kotlinpoet(this.name);
   }

   public final ParameterSpec parameter$kotlinpoet(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Iterator var3 = ((Iterable)this.parameters).iterator();

      Object var4;
      while(true) {
         if (var3.hasNext()) {
            Object var2 = var3.next();
            if (!Intrinsics.areEqual(((ParameterSpec)var2).getName(), var1)) {
               continue;
            }

            var4 = var2;
            break;
         }

         var4 = null;
         break;
      }

      return (ParameterSpec)var4;
   }

   public <T> T tag(Class<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return this.tagMap.tag(var1);
   }

   public <T> T tag(KClass<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return this.tagMap.tag(var1);
   }

   public final Builder toBuilder() {
      return toBuilder$default(this, (String)null, 1, (Object)null);
   }

   public final Builder toBuilder(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Builder var2 = new Builder(var1);
      var2.getKdoc$kotlinpoet().add(this.kdoc);
      var2.setReturnKdoc$kotlinpoet(this.returnKdoc);
      var2.setReceiverKdoc$kotlinpoet(this.receiverKdoc);
      CollectionsKt.addAll((Collection)var2.getAnnotations(), (Iterable)this.annotations);
      CollectionsKt.addAll((Collection)var2.getModifiers(), (Iterable)this.modifiers);
      CollectionsKt.addAll((Collection)var2.getTypeVariables(), (Iterable)this.typeVariables);
      var2.setReturnType$kotlinpoet(this.returnType);
      CollectionsKt.addAll((Collection)var2.getParameters(), (Iterable)this.parameters);
      var2.setDelegateConstructor$kotlinpoet(this.delegateConstructor);
      var2.setDelegateConstructorArguments$kotlinpoet(CollectionsKt.plus((Collection)var2.getDelegateConstructorArguments$kotlinpoet(), (Iterable)this.delegateConstructorArguments));
      var2.getBody$kotlinpoet().add(this.body);
      var2.setReceiverType$kotlinpoet(this.receiverType);
      var2.getTags().putAll(this.tagMap.getTags());
      CollectionsKt.addAll((Collection)var2.getOriginatingElements(), (Iterable)this.getOriginatingElements());
      return var2;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      Closeable var1 = (Closeable)(new CodeWriter((Appendable)var2, (String)null, (Map)null, (Map)null, (Map)null, Integer.MAX_VALUE, 30, (DefaultConstructorMarker)null));

      try {
         this.emit$kotlinpoet((CodeWriter)var1, "Constructor", TypeSpec.Kind.implicitFunctionModifiers$kotlinpoet$default(TypeSpec.Kind.CLASS, (Set)null, 1, (Object)null), true);
         Unit var11 = Unit.INSTANCE;
      } catch (Throwable var9) {
         Throwable var3 = var9;

         try {
            throw var3;
         } finally {
            CloseableKt.closeFinally(var1, var9);
         }
      }

      CloseableKt.closeFinally(var1, (Throwable)null);
      String var10 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var10, "stringBuilder.toString()");
      return var10;
   }

   @Metadata(
      d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020\bJ\u000e\u0010A\u001a\u00020\u00002\u0006\u0010C\u001a\u00020DJ\u0012\u0010A\u001a\u00020\u00002\n\u0010C\u001a\u0006\u0012\u0002\b\u00030EJ\u0012\u0010A\u001a\u00020\u00002\n\u0010C\u001a\u0006\u0012\u0002\b\u00030:J\u0014\u0010F\u001a\u00020\u00002\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\b0HJ\u000e\u0010I\u001a\u00020\u00002\u0006\u0010J\u001a\u00020\u0018J+\u0010I\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u00042\u0016\u0010L\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010;0M\"\u0004\u0018\u00010;¢\u0006\u0002\u0010NJ'\u0010O\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u00042\u0012\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0M\"\u00020;¢\u0006\u0002\u0010NJ\u000e\u0010P\u001a\u00020\u00002\u0006\u0010Q\u001a\u00020\u0018J'\u0010P\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u00042\u0012\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0M\"\u00020;¢\u0006\u0002\u0010NJ\u001f\u0010R\u001a\u00020\u00002\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0M\"\u00020\u001f¢\u0006\u0002\u0010SJ\u0014\u0010R\u001a\u00020\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0HJ \u0010T\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u00042\u0010\u0010L\u001a\f\u0012\u0004\u0012\u00020\u0004\u0012\u0002\b\u00030UJ\u000e\u0010V\u001a\u00020\u00002\u0006\u0010W\u001a\u00020&J/\u0010V\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\u00102\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0M\"\u00020\u001f¢\u0006\u0002\u0010YJ$\u0010V\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0HJ/\u0010V\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010X\u001a\u00020Z2\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0M\"\u00020\u001f¢\u0006\u0002\u0010[J$\u0010V\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010X\u001a\u00020Z2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0HJ3\u0010V\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\n\u0010X\u001a\u0006\u0012\u0002\b\u00030:2\u0012\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0M\"\u00020\u001f¢\u0006\u0002\u0010\\J(\u0010V\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\n\u0010X\u001a\u0006\u0012\u0002\b\u00030:2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0HJ\u0014\u0010]\u001a\u00020\u00002\f\u0010^\u001a\b\u0012\u0004\u0012\u00020&0HJ'\u0010_\u001a\u00020\u00002\u0006\u0010K\u001a\u00020\u00042\u0012\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0M\"\u00020;¢\u0006\u0002\u0010NJ\u000e\u0010`\u001a\u00020\u00002\u0006\u0010a\u001a\u00020?J\u0014\u0010b\u001a\u00020\u00002\f\u0010>\u001a\b\u0012\u0004\u0012\u00020?0HJ'\u0010c\u001a\u00020\u00002\u0006\u0010d\u001a\u00020\u00042\u0012\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0M\"\u00020;¢\u0006\u0002\u0010NJ\u0006\u0010e\u001a\u00020fJ\u001e\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020\u00042\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002J!\u0010j\u001a\u00020\u00002\u0014\b\u0002\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180M\"\u00020\u0018¢\u0006\u0002\u0010kJ\u001f\u0010j\u001a\u00020\u00002\u0012\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040M\"\u00020\u0004¢\u0006\u0002\u0010lJ\u0014\u0010j\u001a\u00020\u00002\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00180HJ\u0014\u0010j\u001a\u00020\u00002\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J!\u0010m\u001a\u00020\u00002\u0014\b\u0002\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00180M\"\u00020\u0018¢\u0006\u0002\u0010kJ\u001f\u0010m\u001a\u00020\u00002\u0012\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040M\"\u00020\u0004¢\u0006\u0002\u0010lJ\u0014\u0010m\u001a\u00020\u00002\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00180HJ\u0014\u0010m\u001a\u00020\u00002\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u0006\u0010n\u001a\u00020\u0000J!\u0010o\u001a\u00020\u00002\u0012\u0010-\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100M\"\u00020\u0010H\u0007¢\u0006\u0002\u0010pJ\u0016\u0010o\u001a\u00020\u00002\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00100HH\u0007J\u0006\u0010r\u001a\u00020\u0000J\u0014\u0010s\u001a\u00020h2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020t0HJ'\u0010u\u001a\u00020\u00002\u0006\u0010d\u001a\u00020\u00042\u0012\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0M\"\u00020;¢\u0006\u0002\u0010NJ\u001a\u0010v\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u0018H\u0007J\u001a\u0010v\u001a\u00020\u00002\u0006\u0010-\u001a\u00020Z2\b\b\u0002\u0010\u001c\u001a\u00020\u0018H\u0007J/\u0010v\u001a\u00020\u00002\u0006\u0010-\u001a\u00020Z2\u0006\u0010\u001c\u001a\u00020\u00042\u0012\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0M\"\u00020;¢\u0006\u0002\u0010wJ\u001e\u0010v\u001a\u00020\u00002\n\u0010-\u001a\u0006\u0012\u0002\b\u00030:2\b\b\u0002\u0010\u001c\u001a\u00020\u0018H\u0007J3\u0010v\u001a\u00020\u00002\n\u0010-\u001a\u0006\u0012\u0002\b\u00030:2\u0006\u0010\u001c\u001a\u00020\u00042\u0012\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0M\"\u00020;¢\u0006\u0002\u0010xJ\u001a\u0010y\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u00102\b\b\u0002\u0010\u001c\u001a\u00020\u0018H\u0007J\u001a\u0010y\u001a\u00020\u00002\u0006\u00105\u001a\u00020Z2\b\b\u0002\u0010\u001c\u001a\u00020\u0018H\u0007J/\u0010y\u001a\u00020\u00002\u0006\u00105\u001a\u00020Z2\u0006\u0010\u001c\u001a\u00020\u00042\u0012\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0M\"\u00020;¢\u0006\u0002\u0010wJ\u001e\u0010y\u001a\u00020\u00002\n\u00105\u001a\u0006\u0012\u0002\b\u00030:2\b\b\u0002\u0010\u001c\u001a\u00020\u0018H\u0007J3\u0010y\u001a\u00020\u00002\n\u00105\u001a\u0006\u0012\u0002\b\u00030:2\u0006\u0010\u001c\u001a\u00020\u00042\u0012\u0010L\u001a\n\u0012\u0006\b\u0001\u0012\u00020;0M\"\u00020;¢\u0006\u0002\u0010xR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\nR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0005R \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\nR\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\nR\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\nR\u001a\u0010(\u001a\u00020\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010\u0010X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u00020\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010*\"\u0004\b4\u0010,R\u001c\u00105\u001a\u0004\u0018\u00010\u0010X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R$\u00108\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030:\u0012\u0004\u0012\u00020;09X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u0007¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\n¨\u0006z"},
      d2 = {"Lcom/squareup/kotlinpoet/FunSpec$Builder;", "Lcom/squareup/kotlinpoet/Taggable$Builder;", "Lcom/squareup/kotlinpoet/OriginatingElementsHolder$Builder;", "name", "", "(Ljava/lang/String;)V", "annotations", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "getAnnotations", "()Ljava/util/List;", "body", "Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "getBody$kotlinpoet", "()Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "contextReceiverTypes", "Lcom/squareup/kotlinpoet/TypeName;", "getContextReceiverTypes$kotlinpoet", "delegateConstructor", "getDelegateConstructor$kotlinpoet", "()Ljava/lang/String;", "setDelegateConstructor$kotlinpoet", "delegateConstructorArguments", "", "Lcom/squareup/kotlinpoet/CodeBlock;", "getDelegateConstructorArguments$kotlinpoet", "setDelegateConstructorArguments$kotlinpoet", "(Ljava/util/List;)V", "kdoc", "getKdoc$kotlinpoet", "modifiers", "Lcom/squareup/kotlinpoet/KModifier;", "getModifiers", "getName$kotlinpoet", "originatingElements", "Ljavax/lang/model/element/Element;", "getOriginatingElements", "parameters", "Lcom/squareup/kotlinpoet/ParameterSpec;", "getParameters", "receiverKdoc", "getReceiverKdoc$kotlinpoet", "()Lcom/squareup/kotlinpoet/CodeBlock;", "setReceiverKdoc$kotlinpoet", "(Lcom/squareup/kotlinpoet/CodeBlock;)V", "receiverType", "getReceiverType$kotlinpoet", "()Lcom/squareup/kotlinpoet/TypeName;", "setReceiverType$kotlinpoet", "(Lcom/squareup/kotlinpoet/TypeName;)V", "returnKdoc", "getReturnKdoc$kotlinpoet", "setReturnKdoc$kotlinpoet", "returnType", "getReturnType$kotlinpoet", "setReturnType$kotlinpoet", "tags", "", "Lkotlin/reflect/KClass;", "", "getTags", "()Ljava/util/Map;", "typeVariables", "Lcom/squareup/kotlinpoet/TypeVariableName;", "getTypeVariables", "addAnnotation", "annotationSpec", "annotation", "Lcom/squareup/kotlinpoet/ClassName;", "Ljava/lang/Class;", "addAnnotations", "annotationSpecs", "", "addCode", "codeBlock", "format", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "addComment", "addKdoc", "block", "addModifiers", "([Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "addNamedCode", "", "addParameter", "parameterSpec", "type", "(Ljava/lang/String;Lcom/squareup/kotlinpoet/TypeName;[Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;[Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "addParameters", "parameterSpecs", "addStatement", "addTypeVariable", "typeVariable", "addTypeVariables", "beginControlFlow", "controlFlow", "build", "Lcom/squareup/kotlinpoet/FunSpec;", "callConstructor", "", "constructor", "callSuperConstructor", "([Lcom/squareup/kotlinpoet/CodeBlock;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "([Ljava/lang/String;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "callThisConstructor", "clearBody", "contextReceivers", "([Lcom/squareup/kotlinpoet/TypeName;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "receiverTypes", "endControlFlow", "jvmModifiers", "Ljavax/lang/model/element/Modifier;", "nextControlFlow", "receiver", "(Ljava/lang/reflect/Type;Ljava/lang/String;[Ljava/lang/Object;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "(Lkotlin/reflect/KClass;Ljava/lang/String;[Ljava/lang/Object;)Lcom/squareup/kotlinpoet/FunSpec$Builder;", "returns", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Builder implements Taggable.Builder<Builder>, OriginatingElementsHolder.Builder<Builder> {
      private final List<AnnotationSpec> annotations;
      private final CodeBlock.Builder body;
      private final List<TypeName> contextReceiverTypes;
      private String delegateConstructor;
      private List<CodeBlock> delegateConstructorArguments;
      private final CodeBlock.Builder kdoc;
      private final List<KModifier> modifiers;
      private final String name;
      private final List<Element> originatingElements;
      private final List<ParameterSpec> parameters;
      private CodeBlock receiverKdoc;
      private TypeName receiverType;
      private CodeBlock returnKdoc;
      private TypeName returnType;
      private final Map<KClass<?>, Object> tags;
      private final List<TypeVariableName> typeVariables;

      public Builder(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         super();
         this.name = var1;
         this.kdoc = CodeBlock.Companion.builder();
         this.returnKdoc = CodeBlock.Companion.getEMPTY$kotlinpoet();
         this.receiverKdoc = CodeBlock.Companion.getEMPTY$kotlinpoet();
         this.contextReceiverTypes = (List)(new ArrayList());
         this.delegateConstructorArguments = CollectionsKt.emptyList();
         this.body = CodeBlock.Companion.builder();
         this.annotations = (List)(new ArrayList());
         this.modifiers = (List)(new ArrayList());
         this.typeVariables = (List)(new ArrayList());
         this.parameters = (List)(new ArrayList());
         this.tags = (Map)(new LinkedHashMap());
         this.originatingElements = (List)(new ArrayList());
      }

      private final void callConstructor(String var1, List<CodeBlock> var2) {
         if (FunSpec.Companion.isConstructor$kotlinpoet(this.name)) {
            this.delegateConstructor = var1;
            this.delegateConstructorArguments = var2;
         } else {
            throw new IllegalStateException("only constructors can delegate to other constructors!".toString());
         }
      }

      // $FF: synthetic method
      public static Builder callSuperConstructor$default(Builder var0, CodeBlock[] var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = (CodeBlock[])((Object[])(new CodeBlock[0]));
         }

         return var0.callSuperConstructor(var1);
      }

      // $FF: synthetic method
      public static Builder callThisConstructor$default(Builder var0, CodeBlock[] var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = (CodeBlock[])((Object[])(new CodeBlock[0]));
         }

         return var0.callThisConstructor(var1);
      }

      // $FF: synthetic method
      public static Builder receiver$default(Builder var0, TypeName var1, CodeBlock var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = CodeBlock.Companion.getEMPTY$kotlinpoet();
         }

         return var0.receiver(var1, var2);
      }

      // $FF: synthetic method
      public static Builder receiver$default(Builder var0, Type var1, CodeBlock var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = CodeBlock.Companion.getEMPTY$kotlinpoet();
         }

         return var0.receiver(var1, var2);
      }

      // $FF: synthetic method
      public static Builder receiver$default(Builder var0, KClass var1, CodeBlock var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = CodeBlock.Companion.getEMPTY$kotlinpoet();
         }

         return var0.receiver(var1, var2);
      }

      // $FF: synthetic method
      public static Builder returns$default(Builder var0, TypeName var1, CodeBlock var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = CodeBlock.Companion.getEMPTY$kotlinpoet();
         }

         return var0.returns(var1, var2);
      }

      // $FF: synthetic method
      public static Builder returns$default(Builder var0, Type var1, CodeBlock var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = CodeBlock.Companion.getEMPTY$kotlinpoet();
         }

         return var0.returns(var1, var2);
      }

      // $FF: synthetic method
      public static Builder returns$default(Builder var0, KClass var1, CodeBlock var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = CodeBlock.Companion.getEMPTY$kotlinpoet();
         }

         return var0.returns(var1, var2);
      }

      public final Builder addAnnotation(AnnotationSpec var1) {
         Intrinsics.checkNotNullParameter(var1, "annotationSpec");
         Builder var2 = (Builder)this;
         ((Collection)this.annotations).add(var1);
         return this;
      }

      public final Builder addAnnotation(ClassName var1) {
         Intrinsics.checkNotNullParameter(var1, "annotation");
         Builder var2 = (Builder)this;
         ((Collection)this.annotations).add(AnnotationSpec.Companion.builder(var1).build());
         return this;
      }

      public final Builder addAnnotation(Class<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "annotation");
         return this.addAnnotation(ClassNames.get(var1));
      }

      public final Builder addAnnotation(KClass<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "annotation");
         return this.addAnnotation(ClassNames.get(var1));
      }

      public final Builder addAnnotations(Iterable<AnnotationSpec> var1) {
         Intrinsics.checkNotNullParameter(var1, "annotationSpecs");
         Builder var2 = (Builder)this;
         CollectionsKt.addAll((Collection)this.annotations, var1);
         return this;
      }

      public final Builder addCode(CodeBlock var1) {
         Intrinsics.checkNotNullParameter(var1, "codeBlock");
         Builder var2 = (Builder)this;
         this.body.add(var1);
         return this;
      }

      public final Builder addCode(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         this.body.add(var1, Arrays.copyOf(var2, var2.length));
         return this;
      }

      public final Builder addComment(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         CodeBlock.Builder var5 = this.body;
         StringBuilder var4 = new StringBuilder();
         var4.append("//·");
         var4.append(StringsKt.replace$default(var1, ' ', '·', false, 4, (Object)null));
         var4.append('\n');
         var5.add(var4.toString(), Arrays.copyOf(var2, var2.length));
         return this;
      }

      public final Builder addKdoc(CodeBlock var1) {
         Intrinsics.checkNotNullParameter(var1, "block");
         Builder var2 = (Builder)this;
         this.kdoc.add(var1);
         return this;
      }

      public final Builder addKdoc(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         this.kdoc.add(var1, Arrays.copyOf(var2, var2.length));
         return this;
      }

      public final Builder addModifiers(Iterable<? extends KModifier> var1) {
         Intrinsics.checkNotNullParameter(var1, "modifiers");
         Builder var2 = (Builder)this;
         CollectionsKt.addAll((Collection)this.modifiers, var1);
         return this;
      }

      public final Builder addModifiers(KModifier... var1) {
         Intrinsics.checkNotNullParameter(var1, "modifiers");
         Builder var2 = (Builder)this;
         CollectionsKt.addAll((Collection)this.modifiers, var1);
         return this;
      }

      public final Builder addNamedCode(String var1, Map<String, ?> var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         this.body.addNamed(var1, var2);
         return this;
      }

      public Builder addOriginatingElement(Element var1) {
         return (Builder)OriginatingElementsHolder.Builder.DefaultImpls.addOriginatingElement(this, var1);
      }

      public final Builder addParameter(ParameterSpec var1) {
         Intrinsics.checkNotNullParameter(var1, "parameterSpec");
         Builder var2 = (Builder)this;
         ((Collection)this.parameters).add(var1);
         return this;
      }

      public final Builder addParameter(String var1, TypeName var2, Iterable<? extends KModifier> var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.addParameter(ParameterSpec.Companion.builder(var1, var2, var3).build());
      }

      public final Builder addParameter(String var1, TypeName var2, KModifier... var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.addParameter(ParameterSpec.Companion.builder(var1, var2, (KModifier[])Arrays.copyOf(var3, var3.length)).build());
      }

      public final Builder addParameter(String var1, Type var2, Iterable<? extends KModifier> var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.addParameter(var1, TypeNames.get(var2), var3);
      }

      public final Builder addParameter(String var1, Type var2, KModifier... var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.addParameter(var1, TypeNames.get(var2), (KModifier[])Arrays.copyOf(var3, var3.length));
      }

      public final Builder addParameter(String var1, KClass<?> var2, Iterable<? extends KModifier> var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.addParameter(var1, (TypeName)TypeNames.get(var2), var3);
      }

      public final Builder addParameter(String var1, KClass<?> var2, KModifier... var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.addParameter(var1, (TypeName)TypeNames.get(var2), (KModifier[])Arrays.copyOf(var3, var3.length));
      }

      public final Builder addParameters(Iterable<ParameterSpec> var1) {
         Intrinsics.checkNotNullParameter(var1, "parameterSpecs");
         Builder var2 = (Builder)this;
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            this.addParameter((ParameterSpec)var3.next());
         }

         return this;
      }

      public final Builder addStatement(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         this.body.addStatement(var1, Arrays.copyOf(var2, var2.length));
         return this;
      }

      public final Builder addTypeVariable(TypeVariableName var1) {
         Intrinsics.checkNotNullParameter(var1, "typeVariable");
         Builder var2 = (Builder)this;
         ((Collection)this.typeVariables).add(var1);
         return this;
      }

      public final Builder addTypeVariables(Iterable<TypeVariableName> var1) {
         Intrinsics.checkNotNullParameter(var1, "typeVariables");
         Builder var2 = (Builder)this;
         CollectionsKt.addAll((Collection)this.typeVariables, var1);
         return this;
      }

      public final Builder beginControlFlow(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "controlFlow");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         this.body.beginControlFlow(var1, Arrays.copyOf(var2, var2.length));
         return this;
      }

      public final FunSpec build() {
         boolean var3 = this.typeVariables.isEmpty();
         boolean var2 = false;
         boolean var1;
         if (!var3 && FunSpec.Companion.isAccessor$kotlinpoet(this.name)) {
            var1 = false;
         } else {
            var1 = true;
         }

         StringBuilder var4;
         if (!var1) {
            var4 = new StringBuilder();
            var4.append(this.name);
            var4.append(" cannot have type variables");
            throw new IllegalStateException(var4.toString().toString());
         } else {
            if (Intrinsics.areEqual(this.name, "get()") && ((Collection)this.parameters).isEmpty() ^ true) {
               var1 = false;
            } else {
               var1 = true;
            }

            if (!var1) {
               var4 = new StringBuilder();
               var4.append(this.name);
               var4.append(" cannot have parameters");
               throw new IllegalStateException(var4.toString().toString());
            } else {
               label31: {
                  if (Intrinsics.areEqual(this.name, "set()")) {
                     var1 = var2;
                     if (this.parameters.size() > 1) {
                        break label31;
                     }
                  }

                  var1 = true;
               }

               if (var1) {
                  return new FunSpec(this, (TagMap)null, (OriginatingElementsHolder)null, 6, (DefaultConstructorMarker)null);
               } else {
                  var4 = new StringBuilder();
                  var4.append(this.name);
                  var4.append(" can have at most one parameter");
                  throw new IllegalStateException(var4.toString().toString());
               }
            }
         }
      }

      public final Builder callSuperConstructor(Iterable<CodeBlock> var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         Builder var2 = (Builder)this;
         this.callConstructor("super", CollectionsKt.toList(var1));
         return this;
      }

      public final Builder callSuperConstructor(List<CodeBlock> var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         Builder var2 = (Builder)this;
         this.callConstructor("super", var1);
         return this;
      }

      public final Builder callSuperConstructor(CodeBlock... var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         Builder var2 = (Builder)this;
         this.callConstructor("super", ArraysKt.toList(var1));
         return this;
      }

      public final Builder callSuperConstructor(String... var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         Builder var4 = (Builder)this;
         Collection var6 = (Collection)(new ArrayList(var1.length));
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            String var5 = var1[var2];
            var6.add(CodeBlock.Companion.of(var5));
         }

         this.callConstructor("super", (List)var6);
         return this;
      }

      public final Builder callThisConstructor(Iterable<CodeBlock> var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         Builder var2 = (Builder)this;
         this.callConstructor("this", CollectionsKt.toList(var1));
         return this;
      }

      public final Builder callThisConstructor(List<CodeBlock> var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         Builder var2 = (Builder)this;
         this.callConstructor("this", var1);
         return this;
      }

      public final Builder callThisConstructor(CodeBlock... var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         Builder var2 = (Builder)this;
         this.callConstructor("this", ArraysKt.toList(var1));
         return this;
      }

      public final Builder callThisConstructor(String... var1) {
         Intrinsics.checkNotNullParameter(var1, "args");
         Builder var4 = (Builder)this;
         Collection var6 = (Collection)(new ArrayList(var1.length));
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            String var5 = var1[var2];
            var6.add(CodeBlock.Companion.of(var5));
         }

         this.callConstructor("this", (List)var6);
         return this;
      }

      public final Builder clearBody() {
         Builder var1 = (Builder)this;
         this.body.clear();
         return this;
      }

      public final Builder contextReceivers(Iterable<? extends TypeName> var1) {
         Intrinsics.checkNotNullParameter(var1, "receiverTypes");
         Builder var2 = (Builder)this;
         if (FunSpec.Companion.isConstructor$kotlinpoet(this.name) ^ true) {
            if (FunSpec.Companion.isAccessor$kotlinpoet(this.name) ^ true) {
               CollectionsKt.addAll((Collection)this.contextReceiverTypes, var1);
               return this;
            } else {
               StringBuilder var3 = new StringBuilder();
               var3.append(this.name);
               var3.append(" cannot have context receivers");
               throw new IllegalStateException(var3.toString().toString());
            }
         } else {
            throw new IllegalStateException("constructors cannot have context receivers".toString());
         }
      }

      public final Builder contextReceivers(TypeName... var1) {
         Intrinsics.checkNotNullParameter(var1, "receiverType");
         return this.contextReceivers((Iterable)ArraysKt.toList(var1));
      }

      public final Builder endControlFlow() {
         Builder var1 = (Builder)this;
         this.body.endControlFlow();
         return this;
      }

      public final List<AnnotationSpec> getAnnotations() {
         return this.annotations;
      }

      public final CodeBlock.Builder getBody$kotlinpoet() {
         return this.body;
      }

      public final List<TypeName> getContextReceiverTypes$kotlinpoet() {
         return this.contextReceiverTypes;
      }

      public final String getDelegateConstructor$kotlinpoet() {
         return this.delegateConstructor;
      }

      public final List<CodeBlock> getDelegateConstructorArguments$kotlinpoet() {
         return this.delegateConstructorArguments;
      }

      public final CodeBlock.Builder getKdoc$kotlinpoet() {
         return this.kdoc;
      }

      public final List<KModifier> getModifiers() {
         return this.modifiers;
      }

      public final String getName$kotlinpoet() {
         return this.name;
      }

      public List<Element> getOriginatingElements() {
         return this.originatingElements;
      }

      public final List<ParameterSpec> getParameters() {
         return this.parameters;
      }

      public final CodeBlock getReceiverKdoc$kotlinpoet() {
         return this.receiverKdoc;
      }

      public final TypeName getReceiverType$kotlinpoet() {
         return this.receiverType;
      }

      public final CodeBlock getReturnKdoc$kotlinpoet() {
         return this.returnKdoc;
      }

      public final TypeName getReturnType$kotlinpoet() {
         return this.returnType;
      }

      public Map<KClass<?>, Object> getTags() {
         return this.tags;
      }

      public final List<TypeVariableName> getTypeVariables() {
         return this.typeVariables;
      }

      public final void jvmModifiers(Iterable<? extends Modifier> var1) {
         Intrinsics.checkNotNullParameter(var1, "modifiers");
         KModifier var2 = KModifier.INTERNAL;
         Iterator var3 = var1.iterator();
         KModifier var4 = var2;

         while(var3.hasNext()) {
            Modifier var5 = (Modifier)var3.next();
            switch (FunSpec.Builder.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()]) {
               case 1:
                  var4 = KModifier.PUBLIC;
                  break;
               case 2:
                  var4 = KModifier.PROTECTED;
                  break;
               case 3:
                  var4 = KModifier.PRIVATE;
                  break;
               case 4:
                  ((Collection)this.modifiers).add(KModifier.ABSTRACT);
                  break;
               case 5:
                  ((Collection)this.modifiers).add(KModifier.FINAL);
                  break;
               case 6:
                  ((Collection)this.modifiers).add(KModifier.EXTERNAL);
               case 7:
                  break;
               case 8:
                  this.addAnnotation(Reflection.getOrCreateKotlinClass(JvmStatic.class));
                  break;
               case 9:
                  this.addAnnotation(Reflection.getOrCreateKotlinClass(Synchronized.class));
                  break;
               case 10:
                  this.addAnnotation(Reflection.getOrCreateKotlinClass(Strictfp.class));
                  break;
               default:
                  StringBuilder var6 = new StringBuilder();
                  var6.append("unexpected fun modifier ");
                  var6.append(var5);
                  throw new IllegalArgumentException(var6.toString());
            }
         }

         ((Collection)this.modifiers).add(var4);
      }

      public final Builder nextControlFlow(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "controlFlow");
         Intrinsics.checkNotNullParameter(var2, "args");
         Builder var3 = (Builder)this;
         this.body.nextControlFlow(var1, Arrays.copyOf(var2, var2.length));
         return this;
      }

      public final Builder receiver(TypeName var1) {
         Intrinsics.checkNotNullParameter(var1, "receiverType");
         return receiver$default(this, (TypeName)var1, (CodeBlock)null, 2, (Object)null);
      }

      public final Builder receiver(TypeName var1, CodeBlock var2) {
         Intrinsics.checkNotNullParameter(var1, "receiverType");
         Intrinsics.checkNotNullParameter(var2, "kdoc");
         Builder var3 = (Builder)this;
         if (FunSpec.Companion.isConstructor$kotlinpoet(this.name) ^ true) {
            this.receiverType = var1;
            this.receiverKdoc = var2;
            return this;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append(this.name);
            var4.append(" cannot have receiver type");
            throw new IllegalStateException(var4.toString().toString());
         }
      }

      public final Builder receiver(Type var1) {
         Intrinsics.checkNotNullParameter(var1, "receiverType");
         return receiver$default(this, (Type)var1, (CodeBlock)null, 2, (Object)null);
      }

      public final Builder receiver(Type var1, CodeBlock var2) {
         Intrinsics.checkNotNullParameter(var1, "receiverType");
         Intrinsics.checkNotNullParameter(var2, "kdoc");
         return this.receiver(TypeNames.get(var1), var2);
      }

      public final Builder receiver(Type var1, String var2, Object... var3) {
         Intrinsics.checkNotNullParameter(var1, "receiverType");
         Intrinsics.checkNotNullParameter(var2, "kdoc");
         Intrinsics.checkNotNullParameter(var3, "args");
         return this.receiver(var1, CodeBlock.Companion.of(var2, (Object)var3));
      }

      public final Builder receiver(KClass<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "receiverType");
         return receiver$default(this, (KClass)var1, (CodeBlock)null, 2, (Object)null);
      }

      public final Builder receiver(KClass<?> var1, CodeBlock var2) {
         Intrinsics.checkNotNullParameter(var1, "receiverType");
         Intrinsics.checkNotNullParameter(var2, "kdoc");
         return this.receiver((TypeName)TypeNames.get(var1), var2);
      }

      public final Builder receiver(KClass<?> var1, String var2, Object... var3) {
         Intrinsics.checkNotNullParameter(var1, "receiverType");
         Intrinsics.checkNotNullParameter(var2, "kdoc");
         Intrinsics.checkNotNullParameter(var3, "args");
         return this.receiver(var1, CodeBlock.Companion.of(var2, (Object)var3));
      }

      public final Builder returns(TypeName var1) {
         Intrinsics.checkNotNullParameter(var1, "returnType");
         return returns$default(this, (TypeName)var1, (CodeBlock)null, 2, (Object)null);
      }

      public final Builder returns(TypeName var1, CodeBlock var2) {
         Intrinsics.checkNotNullParameter(var1, "returnType");
         Intrinsics.checkNotNullParameter(var2, "kdoc");
         Builder var4 = (Builder)this;
         boolean var3;
         if (!FunSpec.Companion.isConstructor$kotlinpoet(this.name) && !FunSpec.Companion.isAccessor$kotlinpoet(this.name)) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            this.returnType = var1;
            this.returnKdoc = var2;
            return this;
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append(this.name);
            var5.append(" cannot have a return type");
            throw new IllegalStateException(var5.toString().toString());
         }
      }

      public final Builder returns(Type var1) {
         Intrinsics.checkNotNullParameter(var1, "returnType");
         return returns$default(this, (Type)var1, (CodeBlock)null, 2, (Object)null);
      }

      public final Builder returns(Type var1, CodeBlock var2) {
         Intrinsics.checkNotNullParameter(var1, "returnType");
         Intrinsics.checkNotNullParameter(var2, "kdoc");
         return this.returns(TypeNames.get(var1), var2);
      }

      public final Builder returns(Type var1, String var2, Object... var3) {
         Intrinsics.checkNotNullParameter(var1, "returnType");
         Intrinsics.checkNotNullParameter(var2, "kdoc");
         Intrinsics.checkNotNullParameter(var3, "args");
         return this.returns(TypeNames.get(var1), CodeBlock.Companion.of(var2, (Object)var3));
      }

      public final Builder returns(KClass<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "returnType");
         return returns$default(this, (KClass)var1, (CodeBlock)null, 2, (Object)null);
      }

      public final Builder returns(KClass<?> var1, CodeBlock var2) {
         Intrinsics.checkNotNullParameter(var1, "returnType");
         Intrinsics.checkNotNullParameter(var2, "kdoc");
         return this.returns((TypeName)TypeNames.get(var1), var2);
      }

      public final Builder returns(KClass<?> var1, String var2, Object... var3) {
         Intrinsics.checkNotNullParameter(var1, "returnType");
         Intrinsics.checkNotNullParameter(var2, "kdoc");
         Intrinsics.checkNotNullParameter(var3, "args");
         return this.returns((TypeName)TypeNames.get(var1), CodeBlock.Companion.of(var2, (Object)var3));
      }

      public final void setDelegateConstructor$kotlinpoet(String var1) {
         this.delegateConstructor = var1;
      }

      public final void setDelegateConstructorArguments$kotlinpoet(List<CodeBlock> var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.delegateConstructorArguments = var1;
      }

      public final void setReceiverKdoc$kotlinpoet(CodeBlock var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.receiverKdoc = var1;
      }

      public final void setReceiverType$kotlinpoet(TypeName var1) {
         this.receiverType = var1;
      }

      public final void setReturnKdoc$kotlinpoet(CodeBlock var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.returnKdoc = var1;
      }

      public final void setReturnType$kotlinpoet(TypeName var1) {
         this.returnType = var1;
      }

      public Builder tag(Class<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (Class)var1, var2);
      }

      public Builder tag(KClass<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (KClass)var1, var2);
      }

      // $FF: synthetic class
      @Metadata(
         k = 3,
         mv = {1, 7, 1},
         xi = 48
      )
      public final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] var0 = new int[Modifier.values().length];
            var0[Modifier.PUBLIC.ordinal()] = 1;
            var0[Modifier.PROTECTED.ordinal()] = 2;
            var0[Modifier.PRIVATE.ordinal()] = 3;
            var0[Modifier.ABSTRACT.ordinal()] = 4;
            var0[Modifier.FINAL.ordinal()] = 5;
            var0[Modifier.NATIVE.ordinal()] = 6;
            var0[Modifier.DEFAULT.ordinal()] = 7;
            var0[Modifier.STATIC.ordinal()] = 8;
            var0[Modifier.SYNCHRONIZED.ordinal()] = 9;
            var0[Modifier.STRICTFP.ordinal()] = 10;
            $EnumSwitchMapping$0 = var0;
         }
      }
   }

   @Metadata(
      d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0004H\u0007J\b\u0010\u0015\u001a\u00020\u0013H\u0007J\b\u0010\u0016\u001a\u00020\u0013H\u0007J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J \u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\b\u0010\u001e\u001a\u00020\u0013H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\f\u001a\u00020\r*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\r*\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000f¨\u0006\u001f"},
      d2 = {"Lcom/squareup/kotlinpoet/FunSpec$Companion;", "", "()V", "CONSTRUCTOR", "", "GETTER", "RETURN_EXPRESSION_BODY_PREFIX_NBSP", "Lcom/squareup/kotlinpoet/CodeBlock;", "RETURN_EXPRESSION_BODY_PREFIX_SPACE", "SETTER", "THROW_EXPRESSION_BODY_PREFIX_NBSP", "THROW_EXPRESSION_BODY_PREFIX_SPACE", "isAccessor", "", "isAccessor$kotlinpoet", "(Ljava/lang/String;)Z", "isConstructor", "isConstructor$kotlinpoet", "builder", "Lcom/squareup/kotlinpoet/FunSpec$Builder;", "name", "constructorBuilder", "getterBuilder", "overriding", "method", "Ljavax/lang/model/element/ExecutableElement;", "enclosing", "Ljavax/lang/model/type/DeclaredType;", "types", "Ljavax/lang/model/util/Types;", "setterBuilder", "kotlinpoet"},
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
      public final Builder builder(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return new Builder(var1);
      }

      @JvmStatic
      public final Builder constructorBuilder() {
         return new Builder("constructor()");
      }

      @JvmStatic
      public final Builder getterBuilder() {
         return new Builder("get()");
      }

      public final boolean isAccessor$kotlinpoet(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         return UtilKt.isOneOf$default(var1, "get()", "set()", (Object)null, (Object)null, (Object)null, (Object)null, 60, (Object)null);
      }

      public final boolean isConstructor$kotlinpoet(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         return Intrinsics.areEqual(var1, "constructor()");
      }

      @JvmStatic
      public final Builder overriding(ExecutableElement var1) {
         Intrinsics.checkNotNullParameter(var1, "method");
         Set var4 = var1.getModifiers();
         Intrinsics.checkNotNullExpressionValue(var4, "method.modifiers");
         boolean var2;
         if (!var4.contains(Modifier.PRIVATE) && !var4.contains(Modifier.FINAL) && !var4.contains(Modifier.STATIC)) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            StringBuilder var10 = new StringBuilder();
            var10.append("cannot override method with modifiers: ");
            var10.append(var4);
            throw new IllegalArgumentException(var10.toString().toString());
         } else {
            Builder var3 = this.builder(var1.getSimpleName().toString());
            var3.addModifiers(KModifier.OVERRIDE);
            var4 = CollectionsKt.toMutableSet((Iterable)var4);
            var4.remove(Modifier.ABSTRACT);
            var3.jvmModifiers((Iterable)var4);
            List var11 = var1.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(var11, "method.typeParameters");
            Iterable var5 = (Iterable)var11;
            Collection var12 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
            Iterator var13 = var5.iterator();

            while(var13.hasNext()) {
               TypeMirror var6 = ((TypeParameterElement)var13.next()).asType();
               Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type javax.lang.model.type.TypeVariable");
               var12.add((TypeVariable)var6);
            }

            var5 = (Iterable)((List)var12);
            var12 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
            var13 = var5.iterator();

            while(var13.hasNext()) {
               var12.add(TypeVariableNames.get((TypeVariable)var13.next()));
            }

            Iterator var14 = ((Iterable)((List)var12)).iterator();

            while(var14.hasNext()) {
               var3.addTypeVariable((TypeVariableName)var14.next());
            }

            TypeMirror var15 = var1.getReturnType();
            Intrinsics.checkNotNullExpressionValue(var15, "method.returnType");
            FunSpec.Builder.returns$default(var3, (TypeName)TypeNames.get(var15), (CodeBlock)null, 2, (Object)null);
            var3.addParameters((Iterable)ParameterSpec.Companion.parametersOf(var1));
            if (var1.isVarArgs()) {
               var3.getParameters().set(CollectionsKt.getLastIndex(var3.getParameters()), ParameterSpec.toBuilder$default((ParameterSpec)CollectionsKt.last(var3.getParameters()), (String)null, (TypeName)null, 3, (Object)null).addModifiers(KModifier.VARARG).build());
            }

            var11 = var1.getThrownTypes();
            Intrinsics.checkNotNullExpressionValue(var11, "method.thrownTypes");
            if (((Collection)var11).isEmpty() ^ true) {
               var11 = var1.getThrownTypes();
               Intrinsics.checkNotNullExpressionValue(var11, "method.thrownTypes");
               String var17 = CollectionsKt.joinToString$default((Iterable)var11, (CharSequence)null, (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null.INSTANCE, 31, (Object)null);
               AnnotationSpec.Builder var16 = AnnotationSpec.Companion.builder(Reflection.getOrCreateKotlinClass(Throws.class));
               List var7 = var1.getThrownTypes();
               Intrinsics.checkNotNullExpressionValue(var7, "method.thrownTypes");
               Object[] var8 = ((Collection)var7).toArray(new TypeMirror[0]);
               Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
               TypeMirror[] var9 = (TypeMirror[])var8;
               var3.addAnnotation(var16.addMember(var17, Arrays.copyOf(var9, var9.length)).build());
            }

            return var3;
         }
      }

      @Deprecated(
         level = DeprecationLevel.WARNING,
         message = "Element APIs don't give complete information on Kotlin types. Consider using the kotlinpoet-metadata APIs instead."
      )
      @JvmStatic
      public final Builder overriding(ExecutableElement var1, DeclaredType var2, Types var3) {
         Intrinsics.checkNotNullParameter(var1, "method");
         Intrinsics.checkNotNullParameter(var2, "enclosing");
         Intrinsics.checkNotNullParameter(var3, "types");
         TypeMirror var8 = var3.asMemberOf(var2, (Element)var1);
         Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type javax.lang.model.type.ExecutableType");
         ExecutableType var10 = (ExecutableType)var8;
         List var9 = var10.getParameterTypes();
         TypeMirror var11 = var10.getReturnType();
         Builder var7 = this.overriding(var1);
         Intrinsics.checkNotNullExpressionValue(var11, "resolvedReturnType");
         FunSpec.Builder.returns$default(var7, (TypeName)TypeNames.get(var11), (CodeBlock)null, 2, (Object)null);
         int var5 = var7.getParameters().size();

         for(int var4 = 0; var4 < var5; ++var4) {
            ParameterSpec var12 = (ParameterSpec)var7.getParameters().get(var4);
            Object var6 = var9.get(var4);
            Intrinsics.checkNotNullExpressionValue(var6, "resolvedParameterTypes[i]");
            TypeName var13 = TypeNames.get((TypeMirror)var6);
            var7.getParameters().set(var4, var12.toBuilder(var12.getName(), var13).build());
         }

         return var7;
      }

      @JvmStatic
      public final Builder setterBuilder() {
         return new Builder("set()");
      }
   }
}
