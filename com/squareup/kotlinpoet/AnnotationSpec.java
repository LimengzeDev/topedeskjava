package com.squareup.kotlinpoet;

import java.io.Closeable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.AnnotationValue;
import javax.lang.model.element.AnnotationValueVisitor;
import javax.lang.model.element.Element;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.SimpleAnnotationValueVisitor7;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

@Metadata(
   d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 62\u00020\u0001:\u00045678B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J'\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020%H\u0000¢\u0006\u0002\b'J\u0013\u0010(\u001a\u00020%2\b\u0010)\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010*\u001a\u00020+H\u0016J(\u0010,\u001a\u0004\u0018\u0001H-\"\b\b\u0000\u0010-*\u00020\u00152\f\u0010.\u001a\b\u0012\u0004\u0012\u0002H-0/H\u0096\u0001¢\u0006\u0002\u00100J(\u0010,\u001a\u0004\u0018\u0001H-\"\b\b\u0000\u0010-*\u00020\u00152\f\u0010.\u001a\b\u0012\u0004\u0012\u0002H-0\u0014H\u0096\u0001¢\u0006\u0002\u00101J\u0006\u00102\u001a\u00020\u0003J\b\u00103\u001a\u000204H\u0016R\u001a\u0010\u0007\u001a\u00020\b8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0012\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0014\u0012\u0004\u0012\u00020\u00150\u00138VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00069"},
   d2 = {"Lcom/squareup/kotlinpoet/AnnotationSpec;", "Lcom/squareup/kotlinpoet/Taggable;", "builder", "Lcom/squareup/kotlinpoet/AnnotationSpec$Builder;", "tagMap", "Lcom/squareup/kotlinpoet/TagMap;", "(Lcom/squareup/kotlinpoet/AnnotationSpec$Builder;Lcom/squareup/kotlinpoet/TagMap;)V", "className", "Lcom/squareup/kotlinpoet/ClassName;", "getClassName$annotations", "()V", "getClassName", "()Lcom/squareup/kotlinpoet/ClassName;", "members", "", "Lcom/squareup/kotlinpoet/CodeBlock;", "getMembers", "()Ljava/util/List;", "tags", "", "Lkotlin/reflect/KClass;", "", "getTags", "()Ljava/util/Map;", "typeName", "Lcom/squareup/kotlinpoet/TypeName;", "getTypeName", "()Lcom/squareup/kotlinpoet/TypeName;", "useSiteTarget", "Lcom/squareup/kotlinpoet/AnnotationSpec$UseSiteTarget;", "getUseSiteTarget", "()Lcom/squareup/kotlinpoet/AnnotationSpec$UseSiteTarget;", "emit", "", "codeWriter", "Lcom/squareup/kotlinpoet/CodeWriter;", "inline", "", "asParameter", "emit$kotlinpoet", "equals", "other", "hashCode", "", "tag", "T", "type", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "toBuilder", "toString", "", "Builder", "Companion", "UseSiteTarget", "Visitor", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AnnotationSpec implements Taggable {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final List<CodeBlock> members;
   private final TagMap tagMap;
   private final TypeName typeName;
   private final UseSiteTarget useSiteTarget;

   private AnnotationSpec(Builder var1, TagMap var2) {
      this.tagMap = var2;
      this.typeName = var1.getTypeName$kotlinpoet();
      this.members = UtilKt.toImmutableList((Collection)var1.getMembers());
      this.useSiteTarget = var1.getUseSiteTarget$kotlinpoet();
   }

   // $FF: synthetic method
   AnnotationSpec(Builder var1, TagMap var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = TaggableKt.buildTagMap((Taggable.Builder)var1);
      }

      this(var1, var2);
   }

   @JvmStatic
   public static final Builder builder(ClassName var0) {
      return Companion.builder(var0);
   }

   @JvmStatic
   public static final Builder builder(ParameterizedTypeName var0) {
      return Companion.builder(var0);
   }

   @JvmStatic
   public static final Builder builder(Class<? extends Annotation> var0) {
      return Companion.builder(var0);
   }

   @JvmStatic
   public static final Builder builder(KClass<? extends Annotation> var0) {
      return Companion.builder(var0);
   }

   // $FF: synthetic method
   public static void emit$kotlinpoet$default(AnnotationSpec var0, CodeWriter var1, boolean var2, boolean var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = false;
      }

      var0.emit$kotlinpoet(var1, var2, var3);
   }

   @JvmStatic
   public static final AnnotationSpec get(Annotation var0) {
      return Companion.get(var0);
   }

   @JvmStatic
   public static final AnnotationSpec get(Annotation var0, boolean var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final AnnotationSpec get(AnnotationMirror var0) {
      return Companion.get(var0);
   }

   // $FF: synthetic method
   @Deprecated(
      message = "Use typeName instead. This property will be removed in KotlinPoet 2.0.",
      replaceWith = @ReplaceWith(
   expression = "typeName",
   imports = {}
)
   )
   public static void getClassName$annotations() {
   }

   public final void emit$kotlinpoet(CodeWriter var1, boolean var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "codeWriter");
      if (!var3) {
         CodeWriter.emit$default(var1, "@", false, 2, (Object)null);
      }

      if (this.useSiteTarget != null) {
         StringBuilder var4 = new StringBuilder();
         var4.append(this.useSiteTarget.getKeyword$kotlinpoet());
         var4.append(':');
         CodeWriter.emit$default(var1, var4.toString(), false, 2, (Object)null);
      }

      var1.emitCode("%T", this.typeName);
      if (!this.members.isEmpty() || var3) {
         String var11;
         if (var2) {
            var11 = "";
         } else {
            var11 = "\n";
         }

         String var5;
         if (var2) {
            var5 = ", ";
         } else {
            var5 = ",\n";
         }

         String var6;
         if (!var2 && this.members.size() > 1) {
            var6 = ",";
         } else {
            var6 = "";
         }

         CodeWriter.emit$default(var1, "(", false, 2, (Object)null);
         if (this.members.size() > 1) {
            CodeWriter.emit$default(var1, var11, false, 2, (Object)null).indent(1);
         }

         Iterable var7 = (Iterable)this.members;
         Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));

         CodeBlock var12;
         for(Iterator var10 = var7.iterator(); var10.hasNext(); var9.add(var12)) {
            CodeBlock var8 = (CodeBlock)var10.next();
            var12 = var8;
            if (var2) {
               var12 = var8.replaceAll$kotlinpoet("[⇥|⇤]", "");
            }
         }

         CodeWriter.emitCode$default(var1, CodeBlocks.joinToCode$default((Collection)((List)var9), (CharSequence)var5, (CharSequence)null, (CharSequence)var6, 2, (Object)null), true, false, 4, (Object)null);
         if (this.members.size() > 1) {
            CodeWriter.emit$default(var1.unindent(1), var11, false, 2, (Object)null);
         }

         CodeWriter.emit$default(var1, ")", false, 2, (Object)null);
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

   public final ClassName getClassName() {
      TypeName var1 = this.typeName;
      ClassName var2;
      if (var1 instanceof ClassName) {
         var2 = (ClassName)var1;
      } else {
         var2 = null;
      }

      if (var2 != null) {
         return var2;
      } else {
         throw new IllegalStateException("ClassName is not available. Call typeName instead.".toString());
      }
   }

   public final List<CodeBlock> getMembers() {
      return this.members;
   }

   public Map<KClass<?>, Object> getTags() {
      return this.tagMap.getTags();
   }

   public final TypeName getTypeName() {
      return this.typeName;
   }

   public final UseSiteTarget getUseSiteTarget() {
      return this.useSiteTarget;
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
      Builder var1 = new Builder(this.typeName);
      CollectionsKt.addAll((Collection)var1.getMembers(), (Iterable)this.members);
      var1.setUseSiteTarget$kotlinpoet(this.useSiteTarget);
      var1.getTags().putAll(this.tagMap.getTags());
      return var1;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      Closeable var1 = (Closeable)(new CodeWriter((Appendable)var2, (String)null, (Map)null, (Map)null, (Map)null, Integer.MAX_VALUE, 30, (DefaultConstructorMarker)null));

      try {
         this.emit$kotlinpoet((CodeWriter)var1, true, false);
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
      d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001!B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0007J'\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\u001d\"\u00020\r¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020 J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR$\u0010\n\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\f\u0012\u0004\u0012\u00020\r0\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\""},
      d2 = {"Lcom/squareup/kotlinpoet/AnnotationSpec$Builder;", "Lcom/squareup/kotlinpoet/Taggable$Builder;", "typeName", "Lcom/squareup/kotlinpoet/TypeName;", "(Lcom/squareup/kotlinpoet/TypeName;)V", "members", "", "Lcom/squareup/kotlinpoet/CodeBlock;", "getMembers", "()Ljava/util/List;", "tags", "", "Lkotlin/reflect/KClass;", "", "getTags", "()Ljava/util/Map;", "getTypeName$kotlinpoet", "()Lcom/squareup/kotlinpoet/TypeName;", "useSiteTarget", "Lcom/squareup/kotlinpoet/AnnotationSpec$UseSiteTarget;", "getUseSiteTarget$kotlinpoet", "()Lcom/squareup/kotlinpoet/AnnotationSpec$UseSiteTarget;", "setUseSiteTarget$kotlinpoet", "(Lcom/squareup/kotlinpoet/AnnotationSpec$UseSiteTarget;)V", "addMember", "codeBlock", "format", "", "args", "", "(Ljava/lang/String;[Ljava/lang/Object;)Lcom/squareup/kotlinpoet/AnnotationSpec$Builder;", "build", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "Companion", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Builder implements Taggable.Builder<Builder> {
      public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
      private final List<CodeBlock> members;
      private final Map<KClass<?>, Object> tags;
      private final TypeName typeName;
      private UseSiteTarget useSiteTarget;

      public Builder(TypeName var1) {
         Intrinsics.checkNotNullParameter(var1, "typeName");
         super();
         this.typeName = var1;
         this.members = (List)(new ArrayList());
         this.tags = (Map)(new LinkedHashMap());
      }

      public final Builder addMember(CodeBlock var1) {
         Intrinsics.checkNotNullParameter(var1, "codeBlock");
         Builder var2 = (Builder)this;
         ((Collection)this.members).add(var1);
         return this;
      }

      public final Builder addMember(String var1, Object... var2) {
         Intrinsics.checkNotNullParameter(var1, "format");
         Intrinsics.checkNotNullParameter(var2, "args");
         return this.addMember(CodeBlock.Companion.of(var1, Arrays.copyOf(var2, var2.length)));
      }

      public final AnnotationSpec build() {
         return new AnnotationSpec(this, (TagMap)null, 2, (DefaultConstructorMarker)null);
      }

      public final List<CodeBlock> getMembers() {
         return this.members;
      }

      public Map<KClass<?>, Object> getTags() {
         return this.tags;
      }

      public final TypeName getTypeName$kotlinpoet() {
         return this.typeName;
      }

      public final UseSiteTarget getUseSiteTarget$kotlinpoet() {
         return this.useSiteTarget;
      }

      public final void setUseSiteTarget$kotlinpoet(UseSiteTarget var1) {
         this.useSiteTarget = var1;
      }

      public Builder tag(Class<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (Class)var1, var2);
      }

      public Builder tag(KClass<?> var1, Object var2) {
         return (Builder)Taggable.Builder.DefaultImpls.tag(this, (KClass)var1, var2);
      }

      public final Builder useSiteTarget(UseSiteTarget var1) {
         Builder var2 = (Builder)this;
         this.useSiteTarget = var1;
         return this;
      }

      @Metadata(
         d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0001H\u0000¢\u0006\u0002\b\u0006¨\u0006\u0007"},
         d2 = {"Lcom/squareup/kotlinpoet/AnnotationSpec$Builder$Companion;", "", "()V", "memberForValue", "Lcom/squareup/kotlinpoet/CodeBlock;", "value", "memberForValue$kotlinpoet", "kotlinpoet"},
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

         public final CodeBlock memberForValue$kotlinpoet(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "value");
            CodeBlock var2;
            if (var1 instanceof Class) {
               var2 = CodeBlock.Companion.of("%T::class", var1);
            } else if (var1 instanceof Enum) {
               var2 = CodeBlock.Companion.of("%T.%L", var1.getClass(), ((Enum)var1).name());
            } else if (var1 instanceof String) {
               var2 = CodeBlock.Companion.of("%S", var1);
            } else if (var1 instanceof Float) {
               var2 = CodeBlock.Companion.of("%Lf", var1);
            } else if (var1 instanceof Character) {
               var2 = CodeBlock.Companion.of("'%L'", UtilKt.characterLiteralWithoutSingleQuotes((Character)var1));
            } else {
               var2 = CodeBlock.Companion.of("%L", var1);
            }

            return var2;
         }
      }
   }

   @Metadata(
      d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007H\u0007J\u0018\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\bH\u0007J\u0018\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007¨\u0006\u0011"},
      d2 = {"Lcom/squareup/kotlinpoet/AnnotationSpec$Companion;", "", "()V", "builder", "Lcom/squareup/kotlinpoet/AnnotationSpec$Builder;", "type", "Lcom/squareup/kotlinpoet/ClassName;", "Lcom/squareup/kotlinpoet/ParameterizedTypeName;", "Ljava/lang/Class;", "", "Lkotlin/reflect/KClass;", "get", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "annotation", "Ljavax/lang/model/element/AnnotationMirror;", "includeDefaultValues", "", "kotlinpoet"},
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

      // $FF: synthetic method
      public static AnnotationSpec get$default(Companion var0, Annotation var1, boolean var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         return var0.get(var1, var2);
      }

      @JvmStatic
      public final Builder builder(ClassName var1) {
         Intrinsics.checkNotNullParameter(var1, "type");
         return new Builder((TypeName)var1);
      }

      @JvmStatic
      public final Builder builder(ParameterizedTypeName var1) {
         Intrinsics.checkNotNullParameter(var1, "type");
         return new Builder((TypeName)var1);
      }

      @JvmStatic
      public final Builder builder(Class<? extends Annotation> var1) {
         Intrinsics.checkNotNullParameter(var1, "type");
         return this.builder(ClassNames.get(var1));
      }

      @JvmStatic
      public final Builder builder(KClass<? extends Annotation> var1) {
         Intrinsics.checkNotNullParameter(var1, "type");
         return this.builder(ClassNames.get(var1));
      }

      @JvmStatic
      public final AnnotationSpec get(Annotation var1) {
         Intrinsics.checkNotNullParameter(var1, "annotation");
         return get$default(this, var1, false, 2, (Object)null);
      }

      @JvmStatic
      public final AnnotationSpec get(Annotation var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "annotation");

         Exception var10000;
         label106: {
            Iterator var9;
            boolean var10001;
            Builder var23;
            try {
               Class var6 = var1.annotationType();
               Intrinsics.checkNotNullExpressionValue(var6, "javaAnnotation.annotationType()");
               var23 = (Builder)this.builder(var6).tag((KClass)Reflection.getOrCreateKotlinClass(Object.class), var1);
               Method[] var7 = var1.annotationType().getDeclaredMethods();
               Intrinsics.checkNotNullExpressionValue(var7, "annotation.annotationType().declaredMethods");
               Object[] var26 = (Object[])var7;
               Comparator var8 = new Comparator() {
                  public final int compare(T var1, T var2) {
                     return ComparisonsKt.compareValues((Comparable)((Method)var1).getName(), (Comparable)((Method)var2).getName());
                  }
               };
               var9 = ArraysKt.sortedWith(var26, (Comparator)var8).iterator();
            } catch (Exception var19) {
               var10000 = var19;
               var10001 = false;
               break label106;
            }

            while(true) {
               Method var10;
               Object var27;
               try {
                  if (!var9.hasNext()) {
                     break;
                  }

                  var10 = (Method)var9.next();
                  var27 = var10.invoke(var1);
               } catch (Exception var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label106;
               }

               if (!var2) {
                  label90:
                  try {
                     if (!Objects.deepEquals(var27, var10.getDefaultValue())) {
                        break label90;
                     }
                     continue;
                  } catch (Exception var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label106;
                  }
               }

               int var4;
               CodeBlock.Builder var29;
               label109: {
                  try {
                     var29 = CodeBlock.Companion.builder();
                     var29.add("%L = ", var10.getName());
                     if (var27.getClass().isArray()) {
                        var29.add("arrayOf(⇥⇥");
                        var4 = Array.getLength(var27);
                        break label109;
                     }
                  } catch (Exception var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label106;
                  }

                  boolean var5;
                  try {
                     var5 = var27 instanceof Annotation;
                  } catch (Exception var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label106;
                  }

                  if (var5) {
                     try {
                        var29.add("%L", get$default(this, (Annotation)var27, false, 2, (Object)null));
                        var23.addMember(var29.build());
                        continue;
                     } catch (Exception var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label106;
                     }
                  } else {
                     try {
                        Builder.Companion var30 = AnnotationSpec.Builder.Companion;
                        Intrinsics.checkNotNullExpressionValue(var27, "value");
                        var29.add("%L", var30.memberForValue$kotlinpoet(var27));
                        var23.addMember(var29.build());
                        continue;
                     } catch (Exception var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label106;
                     }
                  }
               }

               for(int var3 = 0; var3 < var4; ++var3) {
                  if (var3 > 0) {
                     try {
                        var29.add(", ");
                     } catch (Exception var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label106;
                     }
                  }

                  try {
                     Builder.Companion var11 = AnnotationSpec.Builder.Companion;
                     Object var31 = Array.get(var27, var3);
                     Intrinsics.checkNotNullExpressionValue(var31, "get(value, i)");
                     var29.add(var11.memberForValue$kotlinpoet(var31));
                  } catch (Exception var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label106;
                  }
               }

               try {
                  var29.add("⇤⇤)");
                  var23.addMember(var29.build());
               } catch (Exception var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label106;
               }
            }

            try {
               AnnotationSpec var25 = var23.build();
               return var25;
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
            }
         }

         Exception var24 = var10000;
         StringBuilder var28 = new StringBuilder();
         var28.append("Reflecting ");
         var28.append(var1);
         var28.append(" failed!");
         throw new RuntimeException(var28.toString(), (Throwable)var24);
      }

      @JvmStatic
      public final AnnotationSpec get(AnnotationMirror var1) {
         Intrinsics.checkNotNullParameter(var1, "annotation");
         Element var2 = var1.getAnnotationType().asElement();
         Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type javax.lang.model.element.TypeElement");
         Builder var9 = (Builder)this.builder(ClassNames.get((TypeElement)var2)).tag((KClass)Reflection.getOrCreateKotlinClass(AnnotationMirror.class), var1);
         Iterator var3 = var1.getElementValues().keySet().iterator();

         while(var3.hasNext()) {
            ExecutableElement var8 = (ExecutableElement)var3.next();
            CodeBlock.Builder var5 = CodeBlock.Companion.builder();
            Visitor var6 = new Visitor(var5);
            String var4 = var8.getSimpleName().toString();
            var5.add("%L = ", var4);
            Map var7 = var1.getElementValues();
            Intrinsics.checkNotNullExpressionValue(var7, "annotation.elementValues");
            Object var10 = var7.get(var8);
            Intrinsics.checkNotNull(var10);
            ((AnnotationValue)var10).accept((AnnotationValueVisitor)var6, var4);
            var9.addMember(var5.build());
         }

         return var9.build();
      }
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"},
      d2 = {"Lcom/squareup/kotlinpoet/AnnotationSpec$UseSiteTarget;", "", "keyword", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getKeyword$kotlinpoet", "()Ljava/lang/String;", "FILE", "PROPERTY", "FIELD", "GET", "SET", "RECEIVER", "PARAM", "SETPARAM", "DELEGATE", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static enum UseSiteTarget {
      private static final UseSiteTarget[] $VALUES = $values();
      DELEGATE("delegate"),
      FIELD("field"),
      FILE("file"),
      GET("get"),
      PARAM("param"),
      PROPERTY("property"),
      RECEIVER("receiver"),
      SET("set"),
      SETPARAM("setparam");

      private final String keyword;

      // $FF: synthetic method
      private static final UseSiteTarget[] $values() {
         return new UseSiteTarget[]{FILE, PROPERTY, FIELD, GET, SET, RECEIVER, PARAM, SETPARAM, DELEGATE};
      }

      private UseSiteTarget(String var3) {
         this.keyword = var3;
      }

      public final String getKeyword$kotlinpoet() {
         return this.keyword;
      }
   }

   @Metadata(
      d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0002\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0003H\u0014J\u0018\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u001e\u0010\u000f\u001a\u00020\u00022\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J\u0018\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0004\u001a\u00020\u0002¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"},
      d2 = {"Lcom/squareup/kotlinpoet/AnnotationSpec$Visitor;", "Ljavax/lang/model/util/SimpleAnnotationValueVisitor7;", "Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "", "builder", "(Lcom/squareup/kotlinpoet/CodeBlock$Builder;)V", "getBuilder", "()Lcom/squareup/kotlinpoet/CodeBlock$Builder;", "defaultAction", "o", "", "name", "visitAnnotation", "a", "Ljavax/lang/model/element/AnnotationMirror;", "visitArray", "values", "", "Ljavax/lang/model/element/AnnotationValue;", "visitEnumConstant", "c", "Ljavax/lang/model/element/VariableElement;", "visitType", "t", "Ljavax/lang/model/type/TypeMirror;", "kotlinpoet"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   private static final class Visitor extends SimpleAnnotationValueVisitor7<CodeBlock.Builder, String> {
      private final CodeBlock.Builder builder;

      public Visitor(CodeBlock.Builder var1) {
         Intrinsics.checkNotNullParameter(var1, "builder");
         super(var1);
         this.builder = var1;
      }

      protected CodeBlock.Builder defaultAction(Object var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "o");
         Intrinsics.checkNotNullParameter(var2, "name");
         return this.builder.add(AnnotationSpec.Builder.Companion.memberForValue$kotlinpoet(var1));
      }

      public final CodeBlock.Builder getBuilder() {
         return this.builder;
      }

      public CodeBlock.Builder visitAnnotation(AnnotationMirror var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "a");
         Intrinsics.checkNotNullParameter(var2, "name");
         return this.builder.add("%L", AnnotationSpec.Companion.get(var1));
      }

      public CodeBlock.Builder visitArray(List<? extends AnnotationValue> var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "values");
         Intrinsics.checkNotNullParameter(var2, "name");
         this.builder.add("arrayOf(⇥⇥");
         Iterator var5 = ((Iterable)var1).iterator();

         for(int var3 = 0; var5.hasNext(); ++var3) {
            Object var4 = var5.next();
            if (var3 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            AnnotationValue var6 = (AnnotationValue)var4;
            if (var3 > 0) {
               this.builder.add(", ");
            }

            var6.accept((AnnotationValueVisitor)this, var2);
         }

         this.builder.add("⇤⇤)");
         return this.builder;
      }

      public CodeBlock.Builder visitEnumConstant(VariableElement var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "c");
         Intrinsics.checkNotNullParameter(var2, "name");
         CodeBlock.Builder var4 = this.builder;
         TypeMirror var3 = var1.asType();
         Intrinsics.checkNotNullExpressionValue(var3, "c.asType()");
         return var4.add("%T.%L", TypeNames.get(var3), var1.getSimpleName());
      }

      public CodeBlock.Builder visitType(TypeMirror var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "t");
         Intrinsics.checkNotNullParameter(var2, "name");
         return this.builder.add("%T::class", TypeNames.get(var1));
      }
   }
}
