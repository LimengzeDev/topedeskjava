package com.squareup.kotlinpoet;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.lang.model.element.Element;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.type.TypeMirror;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Metadata(
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  2\u00020\u0001:\u0001 Bg\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005\u0012\u0018\b\u0002\u0010\r\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\u0010\u0011JT\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u001a\u001a\u00020\t2\u0018\b\u0002\u0010\r\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0004\u0012\u00020\u00100\u000eJ6\u0010\u0019\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0016\u0010\r\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0016J\u0015\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0010¢\u0006\u0002\b\u001eJ\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005*\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0002R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006!"},
   d2 = {"Lcom/squareup/kotlinpoet/TypeVariableName;", "Lcom/squareup/kotlinpoet/TypeName;", "name", "", "bounds", "", "variance", "Lcom/squareup/kotlinpoet/KModifier;", "isReified", "", "nullable", "annotations", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "tags", "", "Lkotlin/reflect/KClass;", "", "(Ljava/lang/String;Ljava/util/List;Lcom/squareup/kotlinpoet/KModifier;ZZLjava/util/List;Ljava/util/Map;)V", "getBounds", "()Ljava/util/List;", "()Z", "getName", "()Ljava/lang/String;", "getVariance", "()Lcom/squareup/kotlinpoet/KModifier;", "copy", "reified", "emit", "Lcom/squareup/kotlinpoet/CodeWriter;", "out", "emit$kotlinpoet", "withoutImplicitBound", "Companion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class TypeVariableName extends TypeName {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final ClassName JAVA_OBJECT = new ClassName("java.lang", new String[]{"Object"});
   private static final List<TypeName> NULLABLE_ANY_LIST = CollectionsKt.listOf(CodeWriterKt.getNULLABLE_ANY());
   private final List<TypeName> bounds;
   private final boolean isReified;
   private final String name;
   private final KModifier variance;

   private TypeVariableName(String var1, List<? extends TypeName> var2, KModifier var3, boolean var4, boolean var5, List<AnnotationSpec> var6, Map<KClass<?>, ? extends Object> var7) {
      super(var5, var6, new TagMap(var7), (DefaultConstructorMarker)null);
      this.name = var1;
      this.bounds = var2;
      this.variance = var3;
      this.isReified = var4;
   }

   // $FF: synthetic method
   TypeVariableName(String var1, List var2, KModifier var3, boolean var4, boolean var5, List var6, Map var7, int var8, DefaultConstructorMarker var9) {
      if ((var8 & 4) != 0) {
         var3 = null;
      }

      if ((var8 & 8) != 0) {
         var4 = false;
      }

      if ((var8 & 16) != 0) {
         var5 = false;
      }

      if ((var8 & 32) != 0) {
         var6 = CollectionsKt.emptyList();
      }

      if ((var8 & 64) != 0) {
         var7 = MapsKt.emptyMap();
      }

      this(var1, var2, var3, var4, var5, var6, var7);
   }

   // $FF: synthetic method
   public static TypeVariableName copy$default(TypeVariableName var0, boolean var1, List var2, List var3, boolean var4, Map var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.isNullable();
      }

      if ((var6 & 2) != 0) {
         var2 = CollectionsKt.toList((Iterable)var0.getAnnotations());
      }

      if ((var6 & 4) != 0) {
         var3 = CollectionsKt.toList((Iterable)var0.bounds);
      }

      if ((var6 & 8) != 0) {
         var4 = var0.isReified;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.getTagMap$kotlinpoet().getTags();
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @JvmStatic
   public static final TypeVariableName get(String var0) {
      return Companion.get(var0);
   }

   @JvmStatic
   public static final TypeVariableName get(String var0, KModifier var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final TypeVariableName get(String var0, List<? extends TypeName> var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final TypeVariableName get(String var0, List<? extends TypeName> var1, KModifier var2) {
      return Companion.get(var0, var1, var2);
   }

   @JvmStatic
   public static final TypeVariableName get(String var0, TypeName... var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final TypeVariableName get(String var0, TypeName[] var1, KModifier var2) {
      return Companion.get(var0, var1, var2);
   }

   @JvmStatic
   public static final TypeVariableName get(String var0, Type... var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final TypeVariableName get(String var0, Type[] var1, KModifier var2) {
      return Companion.get(var0, var1, var2);
   }

   @JvmStatic
   public static final TypeVariableName get(String var0, KClass<?>... var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final TypeVariableName get(String var0, KClass<?>[] var1, KModifier var2) {
      return Companion.get(var0, var1, var2);
   }

   @JvmStatic
   public static final TypeVariableName getWithClasses(String var0, Iterable<? extends KClass<?>> var1) {
      return Companion.getWithClasses(var0, var1);
   }

   @JvmStatic
   public static final TypeVariableName getWithClasses(String var0, Iterable<? extends KClass<?>> var1, KModifier var2) {
      return Companion.getWithClasses(var0, var1, var2);
   }

   @JvmStatic
   public static final TypeVariableName getWithTypes(String var0, Iterable<? extends Type> var1) {
      return Companion.getWithTypes(var0, var1);
   }

   @JvmStatic
   public static final TypeVariableName getWithTypes(String var0, Iterable<? extends Type> var1, KModifier var2) {
      return Companion.getWithTypes(var0, var1, var2);
   }

   private final List<TypeName> withoutImplicitBound(List<? extends TypeName> var1) {
      if (var1.size() != 1) {
         Iterable var2 = (Iterable)var1;
         Collection var4 = (Collection)(new ArrayList());
         Iterator var5 = var2.iterator();

         while(var5.hasNext()) {
            Object var3 = var5.next();
            if (!Intrinsics.areEqual((TypeName)var3, CodeWriterKt.getNULLABLE_ANY())) {
               var4.add(var3);
            }
         }

         var1 = (List)var4;
      }

      return var1;
   }

   public final TypeVariableName copy(boolean var1, List<AnnotationSpec> var2, List<? extends TypeName> var3, boolean var4, Map<KClass<?>, ? extends Object> var5) {
      Intrinsics.checkNotNullParameter(var2, "annotations");
      Intrinsics.checkNotNullParameter(var3, "bounds");
      Intrinsics.checkNotNullParameter(var5, "tags");
      return new TypeVariableName(this.name, this.withoutImplicitBound(var3), this.variance, var4, var1, var2, var5);
   }

   public TypeVariableName copy(boolean var1, List<AnnotationSpec> var2, Map<KClass<?>, ? extends Object> var3) {
      Intrinsics.checkNotNullParameter(var2, "annotations");
      Intrinsics.checkNotNullParameter(var3, "tags");
      return this.copy(var1, var2, this.bounds, this.isReified, var3);
   }

   public CodeWriter emit$kotlinpoet(CodeWriter var1) {
      Intrinsics.checkNotNullParameter(var1, "out");
      return CodeWriter.emit$default(var1, this.name, false, 2, (Object)null);
   }

   public final List<TypeName> getBounds() {
      return this.bounds;
   }

   public final String getName() {
      return this.name;
   }

   public final KModifier getVariance() {
      return this.variance;
   }

   public final boolean isReified() {
      return this.isReified;
   }

   @Metadata(
      d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J/\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\u000fH\u0000¢\u0006\u0002\b\u0011J)\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\u000fH\u0000¢\u0006\u0002\b\u0011J\"\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0087\u0002¢\u0006\u0002\b\nJ8\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u001c\"\u00020\u00072\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0087\u0002¢\u0006\u0004\b\n\u0010\u001dJ8\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u001c\"\u00020\u00102\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0087\u0002¢\u0006\u0004\b\n\u0010\u001eJ@\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u001a\u0010\u001b\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u001f0\u001c\"\u0006\u0012\u0002\b\u00030\u001f2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0087\u0002¢\u0006\u0004\b\n\u0010 J0\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100!2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0087\u0002¢\u0006\u0002\b\"J4\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\u0010\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001f0!2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0087\u0002¢\u0006\u0002\b#J0\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0087\u0002¢\u0006\u0002\b\nJ-\u0010$\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0002\b%R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006&"},
      d2 = {"Lcom/squareup/kotlinpoet/TypeVariableName$Companion;", "", "()V", "JAVA_OBJECT", "Lcom/squareup/kotlinpoet/ClassName;", "NULLABLE_ANY_LIST", "", "Lcom/squareup/kotlinpoet/TypeName;", "getNULLABLE_ANY_LIST$kotlinpoet", "()Ljava/util/List;", "get", "Lcom/squareup/kotlinpoet/TypeVariableName;", "type", "Ljava/lang/reflect/TypeVariable;", "map", "", "Ljava/lang/reflect/Type;", "get$kotlinpoet", "mirror", "Ljavax/lang/model/type/TypeVariable;", "typeVariables", "Ljavax/lang/model/element/TypeParameterElement;", "invoke", "name", "", "variance", "Lcom/squareup/kotlinpoet/KModifier;", "bounds", "", "(Ljava/lang/String;[Lcom/squareup/kotlinpoet/TypeName;Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/TypeVariableName;", "(Ljava/lang/String;[Ljava/lang/reflect/Type;Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/TypeVariableName;", "Lkotlin/reflect/KClass;", "(Ljava/lang/String;[Lkotlin/reflect/KClass;Lcom/squareup/kotlinpoet/KModifier;)Lcom/squareup/kotlinpoet/TypeVariableName;", "", "getWithTypes", "getWithClasses", "of", "of$kotlinpoet", "kotlinpoet"},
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
      public static TypeVariableName get$default(Companion var0, String var1, KModifier var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = null;
         }

         return var0.get(var1, var2);
      }

      // $FF: synthetic method
      public static TypeVariableName get$default(Companion var0, String var1, List var2, KModifier var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         return var0.get(var1, var2, var3);
      }

      // $FF: synthetic method
      public static TypeVariableName get$default(Companion var0, String var1, TypeName[] var2, KModifier var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         return var0.get(var1, var2, var3);
      }

      // $FF: synthetic method
      public static TypeVariableName get$default(Companion var0, String var1, Type[] var2, KModifier var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         return var0.get(var1, var2, var3);
      }

      // $FF: synthetic method
      public static TypeVariableName get$default(Companion var0, String var1, KClass[] var2, KModifier var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         return var0.get(var1, var2, var3);
      }

      // $FF: synthetic method
      public static TypeVariableName get$kotlinpoet$default(Companion var0, TypeVariable var1, Map var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = (Map)(new LinkedHashMap());
         }

         return var0.get$kotlinpoet(var1, var2);
      }

      // $FF: synthetic method
      public static TypeVariableName getWithClasses$default(Companion var0, String var1, Iterable var2, KModifier var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         return var0.getWithClasses(var1, var2, var3);
      }

      // $FF: synthetic method
      public static TypeVariableName getWithTypes$default(Companion var0, String var1, Iterable var2, KModifier var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         return var0.getWithTypes(var1, var2, var3);
      }

      @JvmStatic
      public final TypeVariableName get(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return get$default(this, var1, (KModifier)null, 2, (Object)null);
      }

      @JvmStatic
      public final TypeVariableName get(String var1, KModifier var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         return this.of$kotlinpoet(var1, this.getNULLABLE_ANY_LIST$kotlinpoet(), var2);
      }

      @JvmStatic
      public final TypeVariableName get(String var1, List<? extends TypeName> var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "bounds");
         return get$default(this, var1, (List)var2, (KModifier)null, 4, (Object)null);
      }

      @JvmStatic
      public final TypeVariableName get(String var1, List<? extends TypeName> var2, KModifier var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "bounds");
         Collection var4 = (Collection)var2;
         Object var5 = var4;
         if (var4.isEmpty()) {
            var5 = this.getNULLABLE_ANY_LIST$kotlinpoet();
         }

         return this.of$kotlinpoet(var1, (List)var5, var3);
      }

      @JvmStatic
      public final TypeVariableName get(String var1, TypeName... var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "bounds");
         return get$default(this, var1, (TypeName[])var2, (KModifier)null, 4, (Object)null);
      }

      @JvmStatic
      public final TypeVariableName get(String var1, TypeName[] var2, KModifier var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "bounds");
         Collection var4 = (Collection)ArraysKt.toList(var2);
         Object var5 = var4;
         if (var4.isEmpty()) {
            var5 = this.getNULLABLE_ANY_LIST$kotlinpoet();
         }

         return this.of$kotlinpoet(var1, (List)var5, var3);
      }

      @JvmStatic
      public final TypeVariableName get(String var1, Type... var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "bounds");
         return get$default(this, var1, (Type[])var2, (KModifier)null, 4, (Object)null);
      }

      @JvmStatic
      public final TypeVariableName get(String var1, Type[] var2, KModifier var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "bounds");
         Collection var6 = (Collection)(new ArrayList(var2.length));
         int var5 = var2.length;

         for(int var4 = 0; var4 < var5; ++var4) {
            var6.add(TypeNames.get(var2[var4]));
         }

         var6 = (Collection)((List)var6);
         Object var7 = var6;
         if (var6.isEmpty()) {
            var7 = this.getNULLABLE_ANY_LIST$kotlinpoet();
         }

         return this.of$kotlinpoet(var1, (List)var7, var3);
      }

      @JvmStatic
      public final TypeVariableName get(String var1, KClass<?>... var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "bounds");
         return get$default(this, var1, (KClass[])var2, (KModifier)null, 4, (Object)null);
      }

      @JvmStatic
      public final TypeVariableName get(String var1, KClass<?>[] var2, KModifier var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "bounds");
         Collection var6 = (Collection)(new ArrayList(var2.length));
         int var5 = var2.length;

         for(int var4 = 0; var4 < var5; ++var4) {
            var6.add(TypeNames.get(var2[var4]));
         }

         var6 = (Collection)((List)var6);
         Object var7 = var6;
         if (var6.isEmpty()) {
            var7 = this.getNULLABLE_ANY_LIST$kotlinpoet();
         }

         return this.of$kotlinpoet(var1, (List)var7, var3);
      }

      public final TypeVariableName get$kotlinpoet(TypeVariable<?> var1, Map<Type, TypeVariableName> var2) {
         Intrinsics.checkNotNullParameter(var1, "type");
         Intrinsics.checkNotNullParameter(var2, "map");
         TypeVariableName var6 = (TypeVariableName)var2.get(var1);
         TypeVariableName var5 = var6;
         if (var6 == null) {
            List var12 = (List)(new ArrayList());
            List var11 = Collections.unmodifiableList(var12);
            String var7 = var1.getName();
            Intrinsics.checkNotNullExpressionValue(var7, "type.name");
            Intrinsics.checkNotNullExpressionValue(var11, "visibleBounds");
            var5 = new TypeVariableName(var7, var11, (KModifier)null, false, false, (List)null, (Map)null, 124, (DefaultConstructorMarker)null);
            var2.put(var1, var5);
            Type[] var8 = var1.getBounds();
            Intrinsics.checkNotNullExpressionValue(var8, "type.bounds");
            int var3 = 0;

            for(int var4 = var8.length; var3 < var4; ++var3) {
               Type var10 = var8[var3];
               Collection var13 = (Collection)var12;
               TypeName.Companion var9 = TypeName.Companion;
               Intrinsics.checkNotNullExpressionValue(var10, "bound");
               var13.add(var9.get$kotlinpoet(var10, var2));
            }

            var12.remove(TypeNames.ANY);
            var12.remove(TypeVariableName.JAVA_OBJECT);
            if (var12.isEmpty()) {
               var12.add(CodeWriterKt.getNULLABLE_ANY());
            }
         }

         return var5;
      }

      public final TypeVariableName get$kotlinpoet(javax.lang.model.type.TypeVariable var1, Map<TypeParameterElement, TypeVariableName> var2) {
         Intrinsics.checkNotNullParameter(var1, "mirror");
         Intrinsics.checkNotNullParameter(var2, "typeVariables");
         Element var8 = var1.asElement();
         Intrinsics.checkNotNull(var8, "null cannot be cast to non-null type javax.lang.model.element.TypeParameterElement");
         TypeParameterElement var4 = (TypeParameterElement)var8;
         TypeVariableName var3 = (TypeVariableName)var2.get(var4);
         TypeVariableName var9 = var3;
         if (var3 == null) {
            List var11 = (List)(new ArrayList());
            List var10 = Collections.unmodifiableList(var11);
            String var5 = var4.getSimpleName().toString();
            Intrinsics.checkNotNullExpressionValue(var10, "visibleBounds");
            var9 = new TypeVariableName(var5, var10, (KModifier)null, false, false, (List)null, (Map)null, 124, (DefaultConstructorMarker)null);
            var2.put(var4, var9);
            Iterator var7 = var4.getBounds().iterator();

            while(var7.hasNext()) {
               TypeMirror var12 = (TypeMirror)var7.next();
               Collection var13 = (Collection)var11;
               TypeName.Companion var6 = TypeName.Companion;
               Intrinsics.checkNotNullExpressionValue(var12, "typeMirror");
               var13.add(var6.get$kotlinpoet(var12, var2));
            }

            var11.remove(TypeNames.ANY);
            var11.remove(TypeVariableName.JAVA_OBJECT);
            if (var11.isEmpty()) {
               var11.add(CodeWriterKt.getNULLABLE_ANY());
            }
         }

         return var9;
      }

      public final List<TypeName> getNULLABLE_ANY_LIST$kotlinpoet() {
         return TypeVariableName.NULLABLE_ANY_LIST;
      }

      @JvmStatic
      public final TypeVariableName getWithClasses(String var1, Iterable<? extends KClass<?>> var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "bounds");
         return getWithClasses$default(this, var1, var2, (KModifier)null, 4, (Object)null);
      }

      @JvmStatic
      public final TypeVariableName getWithClasses(String var1, Iterable<? extends KClass<?>> var2, KModifier var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "bounds");
         Collection var4 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
         Iterator var5 = var2.iterator();

         while(var5.hasNext()) {
            var4.add(TypeNames.get((KClass)var5.next()));
         }

         var4 = (Collection)((List)var4);
         Object var6 = var4;
         if (var4.isEmpty()) {
            var6 = this.getNULLABLE_ANY_LIST$kotlinpoet();
         }

         return this.of$kotlinpoet(var1, (List)var6, var3);
      }

      @JvmStatic
      public final TypeVariableName getWithTypes(String var1, Iterable<? extends Type> var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "bounds");
         return getWithTypes$default(this, var1, var2, (KModifier)null, 4, (Object)null);
      }

      @JvmStatic
      public final TypeVariableName getWithTypes(String var1, Iterable<? extends Type> var2, KModifier var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "bounds");
         Collection var4 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
         Iterator var5 = var2.iterator();

         while(var5.hasNext()) {
            var4.add(TypeNames.get((Type)var5.next()));
         }

         var4 = (Collection)((List)var4);
         Object var6 = var4;
         if (var4.isEmpty()) {
            var6 = this.getNULLABLE_ANY_LIST$kotlinpoet();
         }

         return this.of$kotlinpoet(var1, (List)var6, var3);
      }

      public final TypeVariableName of$kotlinpoet(String var1, List<? extends TypeName> var2, KModifier var3) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "bounds");
         boolean var4;
         if (var3 != null && !UtilKt.isOneOf$default(var3, KModifier.IN, KModifier.OUT, (Object)null, (Object)null, (Object)null, (Object)null, 60, (Object)null)) {
            var4 = false;
         } else {
            var4 = true;
         }

         if (var4) {
            if (true ^ ((Collection)var2).isEmpty()) {
               return new TypeVariableName(var1, var2, var3, false, false, (List)null, (Map)null, 120, (DefaultConstructorMarker)null);
            } else {
               StringBuilder var6 = new StringBuilder();
               var6.append(var1);
               var6.append(" has no bounds");
               throw new IllegalArgumentException(var6.toString().toString());
            }
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append(var3);
            var5.append(" is an invalid variance modifier, the only allowed values are in and out!");
            throw new IllegalArgumentException(var5.toString().toString());
         }
      }
   }
}
