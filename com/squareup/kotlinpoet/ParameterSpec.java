package com.squareup.kotlinpoet;

import java.io.Closeable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.TypeMirror;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Metadata(
   d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 @2\u00020\u0001:\u0002?@B+\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\"\u00020\b¢\u0006\u0002\u0010\tB%\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0002\u0010\u000bB\u0019\b\u0002\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J3\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020.H\u0000¢\u0006\u0002\b1J\u0015\u00102\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0000¢\u0006\u0002\b3J\u0013\u00104\u001a\u00020.2\b\u00105\u001a\u0004\u0018\u00010$H\u0096\u0002J\b\u00106\u001a\u000207H\u0016J(\u00108\u001a\u0004\u0018\u0001H9\"\b\b\u0000\u00109*\u00020$2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H90:H\u0096\u0001¢\u0006\u0002\u0010;J(\u00108\u001a\u0004\u0018\u0001H9\"\b\b\u0000\u00109*\u00020$2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H90#H\u0096\u0001¢\u0006\u0002\u0010<J\u001a\u0010=\u001a\u00020\r2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005J\b\u0010>\u001a\u00020\u0003H\u0016R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010!\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030#\u0012\u0004\u0012\u00020$0\"8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006A"},
   d2 = {"Lcom/squareup/kotlinpoet/ParameterSpec;", "Lcom/squareup/kotlinpoet/Taggable;", "name", "", "type", "Lcom/squareup/kotlinpoet/TypeName;", "modifiers", "", "Lcom/squareup/kotlinpoet/KModifier;", "(Ljava/lang/String;Lcom/squareup/kotlinpoet/TypeName;[Lcom/squareup/kotlinpoet/KModifier;)V", "", "(Ljava/lang/String;Lcom/squareup/kotlinpoet/TypeName;Ljava/lang/Iterable;)V", "builder", "Lcom/squareup/kotlinpoet/ParameterSpec$Builder;", "tagMap", "Lcom/squareup/kotlinpoet/TagMap;", "(Lcom/squareup/kotlinpoet/ParameterSpec$Builder;Lcom/squareup/kotlinpoet/TagMap;)V", "annotations", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "getAnnotations", "()Ljava/util/List;", "defaultValue", "Lcom/squareup/kotlinpoet/CodeBlock;", "getDefaultValue", "()Lcom/squareup/kotlinpoet/CodeBlock;", "kdoc", "getKdoc", "", "getModifiers", "()Ljava/util/Set;", "getName", "()Ljava/lang/String;", "tags", "", "Lkotlin/reflect/KClass;", "", "getTags", "()Ljava/util/Map;", "getType", "()Lcom/squareup/kotlinpoet/TypeName;", "emit", "", "codeWriter", "Lcom/squareup/kotlinpoet/CodeWriter;", "includeType", "", "emitKdoc", "inlineAnnotations", "emit$kotlinpoet", "emitDefaultValue", "emitDefaultValue$kotlinpoet", "equals", "other", "hashCode", "", "tag", "T", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "toBuilder", "toString", "Builder", "Companion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ParameterSpec implements Taggable {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final List<AnnotationSpec> annotations;
   private final CodeBlock defaultValue;
   private final CodeBlock kdoc;
   private final Set<KModifier> modifiers;
   private final String name;
   private final TagMap tagMap;
   private final TypeName type;

   private ParameterSpec(Builder var1, TagMap var2) {
      this.tagMap = var2;
      this.name = var1.getName$kotlinpoet();
      this.kdoc = var1.getKdoc().build();
      this.annotations = UtilKt.toImmutableList((Collection)var1.getAnnotations());
      Collection var3 = (Collection)var1.getModifiers();
      LinkedHashSet var5 = new LinkedHashSet(var3);
      var5.removeAll((Collection)ParameterSpecKt.access$getALLOWED_PARAMETER_MODIFIERS$p());
      if (var5.isEmpty()) {
         this.modifiers = UtilKt.toImmutableSet(var3);
         this.type = var1.getType$kotlinpoet();
         this.defaultValue = var1.getDefaultValue$kotlinpoet();
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Modifiers ");
         var4.append(var5);
         var4.append(" are not allowed on Kotlin parameters. Allowed modifiers: ");
         var4.append(ParameterSpecKt.access$getALLOWED_PARAMETER_MODIFIERS$p());
         throw new IllegalArgumentException(var4.toString());
      }
   }

   // $FF: synthetic method
   ParameterSpec(Builder var1, TagMap var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = TaggableKt.buildTagMap((Taggable.Builder)var1);
      }

      this(var1, var2);
   }

   public ParameterSpec(String var1, TypeName var2, Iterable<? extends KModifier> var3) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "type");
      Intrinsics.checkNotNullParameter(var3, "modifiers");
      this(Companion.builder(var1, var2, var3), (TagMap)null, 2, (DefaultConstructorMarker)null);
   }

   public ParameterSpec(String var1, TypeName var2, KModifier... var3) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "type");
      Intrinsics.checkNotNullParameter(var3, "modifiers");
      this(Companion.builder(var1, var2, (KModifier[])Arrays.copyOf(var3, var3.length)), (TagMap)null, 2, (DefaultConstructorMarker)null);
   }

   @JvmStatic
   public static final Builder builder(String var0, TypeName var1, Iterable<? extends KModifier> var2) {
      return Companion.builder(var0, var1, var2);
   }

   @JvmStatic
   public static final Builder builder(String var0, TypeName var1, KModifier... var2) {
      return Companion.builder(var0, var1, var2);
   }

   @JvmStatic
   public static final Builder builder(String var0, Type var1, Iterable<? extends KModifier> var2) {
      return Companion.builder(var0, var1, var2);
   }

   @JvmStatic
   public static final Builder builder(String var0, Type var1, KModifier... var2) {
      return Companion.builder(var0, var1, var2);
   }

   @JvmStatic
   public static final Builder builder(String var0, KClass<?> var1, Iterable<? extends KModifier> var2) {
      return Companion.builder(var0, var1, var2);
   }

   @JvmStatic
   public static final Builder builder(String var0, KClass<?> var1, KModifier... var2) {
      return Companion.builder(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void emit$kotlinpoet$default(ParameterSpec var0, CodeWriter var1, boolean var2, boolean var3, boolean var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var2 = true;
      }

      if ((var5 & 4) != 0) {
         var3 = false;
      }

      if ((var5 & 8) != 0) {
         var4 = true;
      }

      var0.emit$kotlinpoet(var1, var2, var3, var4);
   }

   @JvmStatic
   public static final ParameterSpec get(VariableElement var0) {
      return Companion.get(var0);
   }

   @JvmStatic
   public static final List<ParameterSpec> parametersOf(ExecutableElement var0) {
      return Companion.parametersOf(var0);
   }

   // $FF: synthetic method
   public static Builder toBuilder$default(ParameterSpec var0, String var1, TypeName var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.name;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.type;
      }

      return var0.toBuilder(var1, var2);
   }

   @JvmStatic
   public static final ParameterSpec unnamed(TypeName var0) {
      return Companion.unnamed(var0);
   }

   @JvmStatic
   public static final ParameterSpec unnamed(Type var0) {
      return Companion.unnamed(var0);
   }

   @JvmStatic
   public static final ParameterSpec unnamed(KClass<?> var0) {
      return Companion.unnamed(var0);
   }

   public final void emit$kotlinpoet(CodeWriter var1, boolean var2, boolean var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "codeWriter");
      if (var3) {
         var1.emitKdoc(UtilKt.ensureEndsWithNewLine(this.kdoc));
      }

      var1.emitAnnotations(this.annotations, var4);
      CodeWriter.emitModifiers$default(var1, this.modifiers, (Set)null, 2, (Object)null);
      boolean var5;
      if (((CharSequence)this.name).length() > 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5) {
         var1.emitCode("%N", this);
      }

      if (((CharSequence)this.name).length() > 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5 && var2) {
         var1.emitCode(":·");
      }

      if (var2) {
         var1.emitCode("%T", this.type);
      }

      this.emitDefaultValue$kotlinpoet(var1);
   }

   public final void emitDefaultValue$kotlinpoet(CodeWriter var1) {
      Intrinsics.checkNotNullParameter(var1, "codeWriter");
      CodeBlock var2 = this.defaultValue;
      if (var2 != null) {
         String var3;
         if (var2.hasStatements$kotlinpoet()) {
            var3 = " = %L";
         } else {
            var3 = " = «%L»";
         }

         var1.emitCode(var3, this.defaultValue);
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

   public final CodeBlock getDefaultValue() {
      return this.defaultValue;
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

   public Map<KClass<?>, Object> getTags() {
      return this.tagMap.getTags();
   }

   public final TypeName getType() {
      return this.type;
   }

   public int hashCode() {
      return this.toString().hashCode();
   }

   public <T> T tag(Class<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return this.tagMap.tag(var1);
   }

   public <T> T tag(KClass<T> var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return this.tagMap.tag(var1);
   }

   public final Builder toBuilder(String var1, TypeName var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "type");
      Builder var3 = new Builder(var1, var2);
      var3.getKdoc().add(this.kdoc);
      CollectionsKt.addAll((Collection)var3.getAnnotations(), (Iterable)this.annotations);
      CollectionsKt.addAll((Collection)var3.getModifiers(), (Iterable)this.modifiers);
      var3.setDefaultValue$kotlinpoet(this.defaultValue);
      var3.getTags().putAll(this.tagMap.getTags());
      return var3;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      Closeable var1 = (Closeable)(new CodeWriter((Appendable)var2, (String)null, (Map)null, (Map)null, (Map)null, Integer.MAX_VALUE, 30, (DefaultConstructorMarker)null));

      try {
         emit$kotlinpoet$default(this, (CodeWriter)var1, false, false, false, 14, (Object)null);
         Unit var3 = Unit.INSTANCE;
      } catch (Throwable var9) {
         Throwable var11 = var9;

         try {
            throw var11;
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
      d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\tJ\u000e\u0010#\u001a\u00020\u00002\u0006\u0010%\u001a\u00020&J\u0012\u0010#\u001a\u00020\u00002\n\u0010%\u001a\u0006\u0012\u0002\b\u00030'J\u0012\u0010#\u001a\u00020\u00002\n\u0010%\u001a\u0006\u0012\u0002\b\u00030\u001dJ\u0014\u0010(\u001a\u00020\u00002\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0*J\u000e\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\rJ'\u0010+\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00032\u0012\u0010.\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001e0/\"\u00020\u001e¢\u0006\u0002\u00100J\u001f\u00101\u001a\u00020\u00002\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170/\"\u00020\u0017¢\u0006\u0002\u00102J\u0014\u00101\u001a\u00020\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170*J\u0006\u00103\u001a\u000204J\u0010\u0010\f\u001a\u00020\u00002\b\u00105\u001a\u0004\u0018\u00010\rJ+\u0010\f\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00032\u0016\u0010.\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001e0/\"\u0004\u0018\u00010\u001e¢\u0006\u0002\u00100J\u0016\u00106\u001a\u00020\u00002\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002070*H\u0007R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001d\u0012\u0004\u0012\u00020\u001e0\u001cX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00068"},
      d2 = {"Lcom/squareup/kotlinpoet/ParameterSpec$Builder;", "Lcom/squareup/kotlinpoet/Taggable$Builder;", "name", "", "type", "Lcom/squareup/kotlinpoet/TypeName;", "(Ljava/lang/String;Lcom/squareup/kotlinpoet/TypeName;)V", "annotations", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "getAnnotations", "()Ljava/util/List;", "defaultValue", "Lcom/squareup/kotlinpoet/CodeBlock;", "getDefaultValue$kotlinpoet", "()Lcom/squareup/kotlinpoet/CodeBlock;", "setDefaultValue$kotlinpoet", "(Lcom/squareup/kotlinpoet/CodeBlock;)V", "kdoc", "Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "getKdoc", "()Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "modifiers", "Lcom/squareup/kotlinpoet/KModifier;", "getModifiers", "getName$kotlinpoet", "()Ljava/lang/String;", "tags", "", "Lkotlin/reflect/KClass;", "", "getTags", "()Ljava/util/Map;", "getType$kotlinpoet", "()Lcom/squareup/kotlinpoet/TypeName;", "addAnnotation", "annotationSpec", "annotation", "Lcom/squareup/kotlinpoet/ClassName;", "Ljava/lang/Class;", "addAnnotations", "annotationSpecs", "", "addKdoc", "block", "format", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Lcom/squareup/kotlinpoet/ParameterSpec$Builder;", "addModifiers", "([Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/ParameterSpec$Builder;", "build", "Lcom/squareup/kotlinpoet/ParameterSpec;", "codeBlock", "jvmModifiers", "Ljavax/lang/model/element/Modifier;", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Builder implements Taggable.Builder<Builder> {
      private final List<AnnotationSpec> annotations;
      private CodeBlock defaultValue;
      private final CodeBlock.Builder kdoc;
      private final List<KModifier> modifiers;
      private final String name;
      private final Map<KClass<?>, Object> tags;
      private final TypeName type;

      public Builder(String var1, TypeName var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         super();
         this.name = var1;
         this.type = var2;
         this.kdoc = CodeBlock.Companion.builder();
         this.annotations = (List)(new ArrayList());
         this.modifiers = (List)(new ArrayList());
         this.tags = (Map)(new LinkedHashMap());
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

      public final ParameterSpec build() {
         return new ParameterSpec(this, (TagMap)null, 2, (DefaultConstructorMarker)null);
      }

      public final Builder defaultValue(CodeBlock var1) {
         Builder var2 = (Builder)this;
         this.defaultValue = var1;
         return this;
      }

      public final Builder defaultValue(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         return this.defaultValue(CodeBlock.Companion.of(var1, Arrays.copyOf(var2, var2.length)));
      }

      public final List<AnnotationSpec> getAnnotations() {
         return this.annotations;
      }

      public final CodeBlock getDefaultValue$kotlinpoet() {
         return this.defaultValue;
      }

      public final CodeBlock.Builder getKdoc() {
         return this.kdoc;
      }

      public final List<KModifier> getModifiers() {
         return this.modifiers;
      }

      public final String getName$kotlinpoet() {
         return this.name;
      }

      public Map<KClass<?>, Object> getTags() {
         return this.tags;
      }

      public final TypeName getType$kotlinpoet() {
         return this.type;
      }

      @Deprecated(
         level = DeprecationLevel.ERROR,
         message = "There are no jvm modifiers applicable to parameters in Kotlin",
         replaceWith = @ReplaceWith(
   expression = "",
   imports = {}
)
      )
      public final Builder jvmModifiers(Iterable<? extends Modifier> var1) {
         Intrinsics.checkNotNullParameter(var1, "modifiers");
         Builder var2 = (Builder)this;
         throw new IllegalArgumentException("JVM modifiers are not permitted on parameters in Kotlin");
      }

      public final void setDefaultValue$kotlinpoet(CodeBlock var1) {
         this.defaultValue = var1;
      }

      public Builder tag(Class<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (Class)var1, var2);
      }

      public Builder tag(KClass<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (KClass)var1, var2);
      }
   }

   @Metadata(
      d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J1\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0007¢\u0006\u0002\u0010\fJ&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0007J1\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000e2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0007¢\u0006\u0002\u0010\u000fJ&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0007J5\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00102\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000bH\u0007¢\u0006\u0002\u0010\u0011J*\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00102\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0007J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u000eH\u0007J\u0014\u0010\u001a\u001a\u00020\u00132\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0007¨\u0006\u001b"},
      d2 = {"Lcom/squareup/kotlinpoet/ParameterSpec$Companion;", "", "()V", "builder", "Lcom/squareup/kotlinpoet/ParameterSpec$Builder;", "name", "", "type", "Lcom/squareup/kotlinpoet/TypeName;", "modifiers", "", "Lcom/squareup/kotlinpoet/KModifier;", "(Ljava/lang/String;Lcom/squareup/kotlinpoet/TypeName;[Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/ParameterSpec$Builder;", "", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;[Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/ParameterSpec$Builder;", "Lkotlin/reflect/KClass;", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/ParameterSpec$Builder;", "get", "Lcom/squareup/kotlinpoet/ParameterSpec;", "element", "Ljavax/lang/model/element/VariableElement;", "parametersOf", "", "method", "Ljavax/lang/model/element/ExecutableElement;", "unnamed", "kotlinpoet"},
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
      public final Builder builder(String var1, TypeName var2, Iterable<? extends KModifier> var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return (new Builder(var1, var2)).addModifiers(var3);
      }

      @JvmStatic
      public final Builder builder(String var1, TypeName var2, KModifier... var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return (new Builder(var1, var2)).addModifiers((KModifier[])Arrays.copyOf(var3, var3.length));
      }

      @JvmStatic
      public final Builder builder(String var1, Type var2, Iterable<? extends KModifier> var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.builder(var1, TypeNames.get(var2), var3);
      }

      @JvmStatic
      public final Builder builder(String var1, Type var2, KModifier... var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.builder(var1, TypeNames.get(var2), (KModifier[])Arrays.copyOf(var3, var3.length));
      }

      @JvmStatic
      public final Builder builder(String var1, KClass<?> var2, Iterable<? extends KModifier> var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.builder(var1, (TypeName)TypeNames.get(var2), var3);
      }

      @JvmStatic
      public final Builder builder(String var1, KClass<?> var2, KModifier... var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         Intrinsics.checkNotNullParameter(var3, "modifiers");
         return this.builder(var1, (TypeName)TypeNames.get(var2), (KModifier[])Arrays.copyOf(var3, var3.length));
      }

      @JvmStatic
      public final ParameterSpec get(VariableElement var1) {
         Intrinsics.checkNotNullParameter(var1, "element");
         String var2 = var1.getSimpleName().toString();
         TypeMirror var3 = var1.asType();
         Intrinsics.checkNotNullExpressionValue(var3, "element.asType()");
         return this.builder(var2, TypeNames.get(var3)).build();
      }

      @JvmStatic
      public final List<ParameterSpec> parametersOf(ExecutableElement var1) {
         Intrinsics.checkNotNullParameter(var1, "method");
         List var3 = var1.getParameters();
         Intrinsics.checkNotNullExpressionValue(var3, "method.parameters");
         Iterable var2 = (Iterable)var3;
         Collection var4 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
         Iterator var5 = var2.iterator();

         while(var5.hasNext()) {
            var4.add(this.get((VariableElement)var5.next()));
         }

         return (List)var4;
      }

      @JvmStatic
      public final ParameterSpec unnamed(TypeName var1) {
         Intrinsics.checkNotNullParameter(var1, "type");
         return (new Builder("", var1)).build();
      }

      @JvmStatic
      public final ParameterSpec unnamed(Type var1) {
         Intrinsics.checkNotNullParameter(var1, "type");
         return this.unnamed(TypeNames.get(var1));
      }

      @JvmStatic
      public final ParameterSpec unnamed(KClass<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "type");
         return this.unnamed((TypeName)TypeNames.get(var1));
      }
   }
}
