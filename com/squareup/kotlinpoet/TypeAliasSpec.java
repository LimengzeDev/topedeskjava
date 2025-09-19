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
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Metadata(
   d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 82\u00020\u0001:\u000278B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0015\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0000¢\u0006\u0002\b*J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u001cH\u0096\u0002J\b\u0010.\u001a\u00020/H\u0016J(\u00100\u001a\u0004\u0018\u0001H1\"\b\b\u0000\u00101*\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H102H\u0096\u0001¢\u0006\u0002\u00103J(\u00100\u001a\u0004\u0018\u0001H1\"\b\b\u0000\u00101*\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H10\u001bH\u0096\u0001¢\u0006\u0002\u00104J\u001c\u00105\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u001f\u001a\u00020 H\u0007J\b\u00106\u001a\u00020\u0016H\u0016R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0019\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b\u0012\u0004\u0012\u00020\u001c0\u001a8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000b¨\u00069"},
   d2 = {"Lcom/squareup/kotlinpoet/TypeAliasSpec;", "Lcom/squareup/kotlinpoet/Taggable;", "builder", "Lcom/squareup/kotlinpoet/TypeAliasSpec$Builder;", "tagMap", "Lcom/squareup/kotlinpoet/TagMap;", "(Lcom/squareup/kotlinpoet/TypeAliasSpec$Builder;Lcom/squareup/kotlinpoet/TagMap;)V", "annotations", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "getAnnotations", "()Ljava/util/List;", "kdoc", "Lcom/squareup/kotlinpoet/CodeBlock;", "getKdoc", "()Lcom/squareup/kotlinpoet/CodeBlock;", "modifiers", "", "Lcom/squareup/kotlinpoet/KModifier;", "getModifiers", "()Ljava/util/Set;", "name", "", "getName", "()Ljava/lang/String;", "tags", "", "Lkotlin/reflect/KClass;", "", "getTags", "()Ljava/util/Map;", "type", "Lcom/squareup/kotlinpoet/TypeName;", "getType", "()Lcom/squareup/kotlinpoet/TypeName;", "typeVariables", "Lcom/squareup/kotlinpoet/TypeVariableName;", "getTypeVariables", "emit", "", "codeWriter", "Lcom/squareup/kotlinpoet/CodeWriter;", "emit$kotlinpoet", "equals", "", "other", "hashCode", "", "tag", "T", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "toBuilder", "toString", "Builder", "Companion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class TypeAliasSpec implements Taggable {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final List<AnnotationSpec> annotations;
   private final CodeBlock kdoc;
   private final Set<KModifier> modifiers;
   private final String name;
   private final TagMap tagMap;
   private final TypeName type;
   private final List<TypeVariableName> typeVariables;

   private TypeAliasSpec(Builder var1, TagMap var2) {
      this.tagMap = var2;
      this.name = var1.getName$kotlinpoet();
      this.type = var1.getType$kotlinpoet();
      this.modifiers = UtilKt.toImmutableSet((Collection)var1.getModifiers());
      this.typeVariables = UtilKt.toImmutableList((Collection)var1.getTypeVariables());
      this.kdoc = var1.getKdoc$kotlinpoet().build();
      this.annotations = UtilKt.toImmutableList((Collection)var1.getAnnotations());
   }

   // $FF: synthetic method
   TypeAliasSpec(Builder var1, TagMap var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = TaggableKt.buildTagMap((Taggable.Builder)var1);
      }

      this(var1, var2);
   }

   @JvmStatic
   public static final Builder builder(String var0, TypeName var1) {
      return Companion.builder(var0, var1);
   }

   @JvmStatic
   public static final Builder builder(String var0, Type var1) {
      return Companion.builder(var0, var1);
   }

   @JvmStatic
   public static final Builder builder(String var0, KClass<?> var1) {
      return Companion.builder(var0, var1);
   }

   // $FF: synthetic method
   public static Builder toBuilder$default(TypeAliasSpec var0, String var1, TypeName var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.name;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.type;
      }

      return var0.toBuilder(var1, var2);
   }

   public final void emit$kotlinpoet(CodeWriter var1) {
      Intrinsics.checkNotNullParameter(var1, "codeWriter");
      var1.emitKdoc(UtilKt.ensureEndsWithNewLine(this.kdoc));
      var1.emitAnnotations(this.annotations, false);
      var1.emitModifiers(this.modifiers, SetsKt.setOf(KModifier.PUBLIC));
      var1.emitCode("typealias %N", this.name);
      var1.emitTypeVariables(this.typeVariables);
      var1.emitCode(" = %T", this.type);
      CodeWriter.emit$default(var1, "\n", false, 2, (Object)null);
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

   public final List<TypeVariableName> getTypeVariables() {
      return this.typeVariables;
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

   public final Builder toBuilder() {
      return toBuilder$default(this, (String)null, (TypeName)null, 3, (Object)null);
   }

   public final Builder toBuilder(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return toBuilder$default(this, var1, (TypeName)null, 2, (Object)null);
   }

   public final Builder toBuilder(String var1, TypeName var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "type");
      Builder var3 = new Builder(var1, var2);
      CollectionsKt.addAll((Collection)var3.getModifiers(), (Iterable)this.modifiers);
      CollectionsKt.addAll((Collection)var3.getTypeVariables(), (Iterable)this.typeVariables);
      var3.getKdoc$kotlinpoet().add(this.kdoc);
      CollectionsKt.addAll((Collection)var3.getAnnotations(), (Iterable)this.annotations);
      var3.getTags().putAll(this.tagMap.getTags());
      return var3;
   }

   public String toString() {
      StringBuilder var3 = new StringBuilder();
      Closeable var1 = (Closeable)(new CodeWriter((Appendable)var3, (String)null, (Map)null, (Map)null, (Map)null, Integer.MAX_VALUE, 30, (DefaultConstructorMarker)null));

      try {
         this.emit$kotlinpoet((CodeWriter)var1);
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

   @Metadata(
      d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001;B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\tJ\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%J\u0014\u0010\"\u001a\u00020\u00002\n\u0010$\u001a\u0006\u0012\u0002\b\u00030&H\u0007J\u0012\u0010\"\u001a\u00020\u00002\n\u0010$\u001a\u0006\u0012\u0002\b\u00030\u0019J\u0014\u0010'\u001a\u00020\u00002\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0)J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,J'\u0010*\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u00032\u0012\u0010.\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0/\"\u00020\u001a¢\u0006\u0002\u00100J\u0010\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\u0012H\u0002J\u001f\u00104\u001a\u00020\u00002\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00120/\"\u00020\u0012¢\u0006\u0002\u00105J\u0014\u00104\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120)J\u000e\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u00020 J\u0014\u00108\u001a\u00020\u00002\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0)J\u0006\u00109\u001a\u00020:R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u0004\u0012\u00020\u001a0\u0018X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u0006<"},
      d2 = {"Lcom/squareup/kotlinpoet/TypeAliasSpec$Builder;", "Lcom/squareup/kotlinpoet/Taggable$Builder;", "name", "", "type", "Lcom/squareup/kotlinpoet/TypeName;", "(Ljava/lang/String;Lcom/squareup/kotlinpoet/TypeName;)V", "annotations", "", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "getAnnotations", "()Ljava/util/List;", "kdoc", "Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "getKdoc$kotlinpoet", "()Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "modifiers", "", "Lcom/squareup/kotlinpoet/KModifier;", "getModifiers", "()Ljava/util/Set;", "getName$kotlinpoet", "()Ljava/lang/String;", "tags", "", "Lkotlin/reflect/KClass;", "", "getTags", "()Ljava/util/Map;", "getType$kotlinpoet", "()Lcom/squareup/kotlinpoet/TypeName;", "typeVariables", "Lcom/squareup/kotlinpoet/TypeVariableName;", "getTypeVariables", "addAnnotation", "annotationSpec", "annotation", "Lcom/squareup/kotlinpoet/ClassName;", "Ljava/lang/Class;", "addAnnotations", "annotationSpecs", "", "addKdoc", "block", "Lcom/squareup/kotlinpoet/CodeBlock;", "format", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Lcom/squareup/kotlinpoet/TypeAliasSpec$Builder;", "addModifier", "", "modifier", "addModifiers", "([Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/TypeAliasSpec$Builder;", "addTypeVariable", "typeVariable", "addTypeVariables", "build", "Lcom/squareup/kotlinpoet/TypeAliasSpec;", "Companion", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Builder implements Taggable.Builder<Builder> {
      @Deprecated
      private static final Set<KModifier> ALLOWABLE_MODIFIERS;
      private static final Companion Companion = new Companion((DefaultConstructorMarker)null);
      private final List<AnnotationSpec> annotations;
      private final CodeBlock.Builder kdoc;
      private final Set<KModifier> modifiers;
      private final String name;
      private final Map<KClass<?>, Object> tags;
      private final TypeName type;
      private final Set<TypeVariableName> typeVariables;

      static {
         ALLOWABLE_MODIFIERS = SetsKt.setOf(new KModifier[]{KModifier.PUBLIC, KModifier.INTERNAL, KModifier.PRIVATE, KModifier.ACTUAL});
      }

      public Builder(String var1, TypeName var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         super();
         this.name = var1;
         this.type = var2;
         this.kdoc = CodeBlock.Companion.builder();
         this.modifiers = (Set)(new LinkedHashSet());
         this.typeVariables = (Set)(new LinkedHashSet());
         this.annotations = (List)(new ArrayList());
         this.tags = (Map)(new LinkedHashMap());
      }

      private final void addModifier(KModifier var1) {
         this.modifiers.add(var1);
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
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            this.addModifier((KModifier)var3.next());
         }

         return this;
      }

      public final Builder addModifiers(KModifier... var1) {
         Intrinsics.checkNotNullParameter(var1, "modifiers");
         Builder var4 = (Builder)this;
         int var3 = var1.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            this.addModifier(var1[var2]);
         }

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

      public final TypeAliasSpec build() {
         Iterator var2 = this.modifiers.iterator();

         KModifier var1;
         do {
            if (!var2.hasNext()) {
               return new TypeAliasSpec(this, (TagMap)null, 2, (DefaultConstructorMarker)null);
            }

            var1 = (KModifier)var2.next();
         } while(ALLOWABLE_MODIFIERS.contains(var1));

         StringBuilder var3 = new StringBuilder();
         var3.append("unexpected typealias modifier ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString().toString());
      }

      public final List<AnnotationSpec> getAnnotations() {
         return this.annotations;
      }

      public final CodeBlock.Builder getKdoc$kotlinpoet() {
         return this.kdoc;
      }

      public final Set<KModifier> getModifiers() {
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

      public final Set<TypeVariableName> getTypeVariables() {
         return this.typeVariables;
      }

      public Builder tag(Class<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (Class)var1, var2);
      }

      public Builder tag(KClass<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (KClass)var1, var2);
      }

      @Metadata(
         d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"},
         d2 = {"Lcom/squareup/kotlinpoet/TypeAliasSpec$Builder$Companion;", "", "()V", "ALLOWABLE_MODIFIERS", "", "Lcom/squareup/kotlinpoet/KModifier;", "kotlinpoet"},
         k = 1,
         mv = {1, 7, 1},
         xi = 48
      )
      private static final class Companion {
         private Companion() {
         }

         // $FF: synthetic method
         public Companion(DefaultConstructorMarker var1) {
            this();
         }
      }
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\tH\u0007J\u001c\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\nH\u0007¨\u0006\u000b"},
      d2 = {"Lcom/squareup/kotlinpoet/TypeAliasSpec$Companion;", "", "()V", "builder", "Lcom/squareup/kotlinpoet/TypeAliasSpec$Builder;", "name", "", "type", "Lcom/squareup/kotlinpoet/TypeName;", "Ljava/lang/reflect/Type;", "Lkotlin/reflect/KClass;", "kotlinpoet"},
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
      public final Builder builder(String var1, TypeName var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         return new Builder(var1, var2);
      }

      @JvmStatic
      public final Builder builder(String var1, Type var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         return this.builder(var1, TypeNames.get(var2));
      }

      @JvmStatic
      public final Builder builder(String var1, KClass<?> var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "type");
         return this.builder(var1, (TypeName)TypeNames.get(var2));
      }
   }
}
