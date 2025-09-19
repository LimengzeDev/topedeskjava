package com.squareup.kotlinpoet;

import java.lang.annotation.Annotation;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;

@Metadata(
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB[\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0006\u0012\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\u0010\u000fJ6\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0016\u0010\u000b\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016JJ\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u000e0\f2\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006J\u0015\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016H\u0010¢\u0006\u0002\b\u0018J\u001c\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006J\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0001J\u0012\u0010\u001c\u001a\u00020\u00002\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001eJ\u0012\u0010\u001c\u001a\u00020\u00002\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\rR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006 "},
   d2 = {"Lcom/squareup/kotlinpoet/ParameterizedTypeName;", "Lcom/squareup/kotlinpoet/TypeName;", "enclosingType", "rawType", "Lcom/squareup/kotlinpoet/ClassName;", "typeArguments", "", "nullable", "", "annotations", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "tags", "", "Lkotlin/reflect/KClass;", "", "(Lcom/squareup/kotlinpoet/TypeName;Lcom/squareup/kotlinpoet/ClassName;Ljava/util/List;ZLjava/util/List;Ljava/util/Map;)V", "getRawType", "()Lcom/squareup/kotlinpoet/ClassName;", "getTypeArguments", "()Ljava/util/List;", "copy", "emit", "Lcom/squareup/kotlinpoet/CodeWriter;", "out", "emit$kotlinpoet", "nestedClass", "name", "", "plusParameter", "typeArgument", "Ljava/lang/Class;", "Companion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ParameterizedTypeName extends TypeName {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final TypeName enclosingType;
   private final ClassName rawType;
   private final List<TypeName> typeArguments;

   public ParameterizedTypeName(TypeName var1, ClassName var2, List<? extends TypeName> var3, boolean var4, List<AnnotationSpec> var5, Map<KClass<?>, ? extends Object> var6) {
      Intrinsics.checkNotNullParameter(var2, "rawType");
      Intrinsics.checkNotNullParameter(var3, "typeArguments");
      Intrinsics.checkNotNullParameter(var5, "annotations");
      Intrinsics.checkNotNullParameter(var6, "tags");
      super(var4, var5, new TagMap(var6), (DefaultConstructorMarker)null);
      this.enclosingType = var1;
      this.rawType = var2;
      Collection var10 = (Collection)var3;
      this.typeArguments = UtilKt.toImmutableList(var10);
      var4 = var10.isEmpty();
      boolean var8 = true;
      boolean var7 = var8;
      if (!(var4 ^ true)) {
         if (var1 != null) {
            var7 = var8;
         } else {
            var7 = false;
         }
      }

      if (!var7) {
         StringBuilder var9 = new StringBuilder();
         var9.append("no type arguments: ");
         var9.append(var2);
         throw new IllegalArgumentException(var9.toString().toString());
      }
   }

   // $FF: synthetic method
   public ParameterizedTypeName(TypeName var1, ClassName var2, List var3, boolean var4, List var5, Map var6, int var7, DefaultConstructorMarker var8) {
      if ((var7 & 8) != 0) {
         var4 = false;
      }

      if ((var7 & 16) != 0) {
         var5 = CollectionsKt.emptyList();
      }

      if ((var7 & 32) != 0) {
         var6 = MapsKt.emptyMap();
      }

      this(var1, var2, var3, var4, var5, var6);
   }

   // $FF: synthetic method
   public static ParameterizedTypeName copy$default(ParameterizedTypeName var0, boolean var1, List var2, Map var3, List var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.isNullable();
      }

      if ((var5 & 2) != 0) {
         var2 = var0.getAnnotations();
      }

      if ((var5 & 4) != 0) {
         var3 = var0.getTags();
      }

      if ((var5 & 8) != 0) {
         var4 = var0.typeArguments;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @JvmStatic
   public static final ParameterizedTypeName get(ClassName var0, TypeName var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final ParameterizedTypeName get(ClassName var0, List<? extends TypeName> var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final ParameterizedTypeName get(ClassName var0, TypeName... var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final ParameterizedTypeName get(Class<?> var0, Class<?> var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final ParameterizedTypeName get(Class<?> var0, Iterable<? extends Type> var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final ParameterizedTypeName get(Class<?> var0, Type... var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final ParameterizedTypeName get(KClass<?> var0, Iterable<? extends KClass<?>> var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final ParameterizedTypeName get(KClass<?> var0, KClass<?> var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final ParameterizedTypeName get(KClass<?> var0, KClass<?>... var1) {
      return Companion.get(var0, var1);
   }

   public ParameterizedTypeName copy(boolean var1, List<AnnotationSpec> var2, Map<KClass<?>, ? extends Object> var3) {
      Intrinsics.checkNotNullParameter(var2, "annotations");
      Intrinsics.checkNotNullParameter(var3, "tags");
      return new ParameterizedTypeName(this.enclosingType, this.rawType, this.typeArguments, var1, var2, var3);
   }

   public final ParameterizedTypeName copy(boolean var1, List<AnnotationSpec> var2, Map<KClass<?>, ? extends Object> var3, List<? extends TypeName> var4) {
      Intrinsics.checkNotNullParameter(var2, "annotations");
      Intrinsics.checkNotNullParameter(var3, "tags");
      Intrinsics.checkNotNullParameter(var4, "typeArguments");
      return new ParameterizedTypeName(this.enclosingType, this.rawType, var4, var1, var2, var3);
   }

   public CodeWriter emit$kotlinpoet(CodeWriter var1) {
      Intrinsics.checkNotNullParameter(var1, "out");
      TypeName var3 = this.enclosingType;
      if (var3 != null) {
         var3.emitAnnotations$kotlinpoet(var1);
         this.enclosingType.emit$kotlinpoet(var1);
         StringBuilder var5 = new StringBuilder();
         var5.append('.');
         var5.append(this.rawType.getSimpleName());
         CodeWriter.emit$default(var1, var5.toString(), false, 2, (Object)null);
      } else {
         this.rawType.emitAnnotations$kotlinpoet(var1);
         this.rawType.emit$kotlinpoet(var1);
      }

      if (((Collection)this.typeArguments).isEmpty() ^ true) {
         CodeWriter.emit$default(var1, "<", false, 2, (Object)null);
         Iterator var6 = ((Iterable)this.typeArguments).iterator();

         for(int var2 = 0; var6.hasNext(); ++var2) {
            Object var4 = var6.next();
            if (var2 < 0) {
               CollectionsKt.throwIndexOverflow();
            }

            TypeName var7 = (TypeName)var4;
            if (var2 > 0) {
               CodeWriter.emit$default(var1, ",·", false, 2, (Object)null);
            }

            var7.emitAnnotations$kotlinpoet(var1);
            var7.emit$kotlinpoet(var1);
            var7.emitNullable$kotlinpoet(var1);
         }

         CodeWriter.emit$default(var1, ">", false, 2, (Object)null);
      }

      return var1;
   }

   public final ClassName getRawType() {
      return this.rawType;
   }

   public final List<TypeName> getTypeArguments() {
      return this.typeArguments;
   }

   public final ParameterizedTypeName nestedClass(String var1, List<? extends TypeName> var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "typeArguments");
      return new ParameterizedTypeName((TypeName)this, this.rawType.nestedClass(var1), var2, false, (List)null, (Map)null, 56, (DefaultConstructorMarker)null);
   }

   public final ParameterizedTypeName plusParameter(TypeName var1) {
      Intrinsics.checkNotNullParameter(var1, "typeArgument");
      return new ParameterizedTypeName(this.enclosingType, this.rawType, CollectionsKt.plus((Collection)this.typeArguments, var1), this.isNullable(), this.getAnnotations(), (Map)null, 32, (DefaultConstructorMarker)null);
   }

   public final ParameterizedTypeName plusParameter(Class<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "typeArgument");
      return this.plusParameter((TypeName)ClassNames.get(var1));
   }

   public final ParameterizedTypeName plusParameter(KClass<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "typeArgument");
      return this.plusParameter((TypeName)ClassNames.get(var1));
   }

   @Metadata(
      d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0000¢\u0006\u0002\b\u000bJ/\u0010\u0003\u001a\u00020\f2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0000¢\u0006\u0002\b\u000bJ'\u0010\u0013\u001a\u00020\u0004*\u00020\u00142\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u0015\"\u00020\fH\u0007¢\u0006\u0004\b\u0003\u0010\u0016J\u001f\u0010\u0013\u001a\u00020\u0004*\u00020\u00142\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u0011H\u0007¢\u0006\u0002\b\u0003J+\u0010\u0013\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00172\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0015\"\u00020\tH\u0007¢\u0006\u0004\b\u0003\u0010\u0018J#\u0010\u0013\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00172\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u0019H\u0007¢\u0006\u0002\b\u0003J3\u0010\u0013\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\r2\u001a\u0010\u0010\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\r0\u0015\"\u0006\u0012\u0002\b\u00030\rH\u0007¢\u0006\u0004\b\u0003\u0010\u001aJ'\u0010\u0013\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\r2\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u0019H\u0007¢\u0006\u0002\b\u0003J\u0019\u0010\u001b\u001a\u00020\u0004*\u00020\u00142\u0006\u0010\u001c\u001a\u00020\fH\u0007¢\u0006\u0002\b\u0003J!\u0010\u001b\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00172\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u0017H\u0007¢\u0006\u0002\b\u0003J!\u0010\u001b\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\r2\n\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\rH\u0007¢\u0006\u0002\b\u0003¨\u0006\u001d"},
      d2 = {"Lcom/squareup/kotlinpoet/ParameterizedTypeName$Companion;", "", "()V", "get", "Lcom/squareup/kotlinpoet/ParameterizedTypeName;", "type", "Ljava/lang/reflect/ParameterizedType;", "map", "", "Ljava/lang/reflect/Type;", "Lcom/squareup/kotlinpoet/TypeVariableName;", "get$kotlinpoet", "Lcom/squareup/kotlinpoet/TypeName;", "Lkotlin/reflect/KClass;", "nullable", "", "typeArguments", "", "Lkotlin/reflect/KTypeProjection;", "parameterizedBy", "Lcom/squareup/kotlinpoet/ClassName;", "", "(Lcom/squareup/kotlinpoet/ClassName;[Lcom/squareup/kotlinpoet/TypeName;)Lcom/squareup/kotlinpoet/ParameterizedTypeName;", "Ljava/lang/Class;", "(Ljava/lang/Class;[Ljava/lang/reflect/Type;)Lcom/squareup/kotlinpoet/ParameterizedTypeName;", "", "(Lkotlin/reflect/KClass;[Lkotlin/reflect/KClass;)Lcom/squareup/kotlinpoet/ParameterizedTypeName;", "plusParameter", "typeArgument", "kotlinpoet"},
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
      public final ParameterizedTypeName get(ClassName var1, TypeName var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "typeArgument");
         return this.get(var1, var2);
      }

      @JvmStatic
      public final ParameterizedTypeName get(ClassName var1, List<? extends TypeName> var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "typeArguments");
         return new ParameterizedTypeName((TypeName)null, var1, var2, false, (List)null, (Map)null, 56, (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final ParameterizedTypeName get(ClassName var1, TypeName... var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "typeArguments");
         return new ParameterizedTypeName((TypeName)null, var1, ArraysKt.toList(var2), false, (List)null, (Map)null, 56, (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final ParameterizedTypeName get(Class<?> var1, Class<?> var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "typeArgument");
         return this.get(var1, (Type)var2);
      }

      @JvmStatic
      public final ParameterizedTypeName get(Class<?> var1, Iterable<? extends Type> var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "typeArguments");
         ClassName var3 = ClassNames.get(var1);
         Collection var4 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
         Iterator var5 = var2.iterator();

         while(var5.hasNext()) {
            var4.add(TypeNames.get((Type)var5.next()));
         }

         return new ParameterizedTypeName((TypeName)null, var3, (List)var4, false, (List)null, (Map)null, 56, (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final ParameterizedTypeName get(Class<?> var1, Type... var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "typeArguments");
         ClassName var5 = ClassNames.get(var1);
         Collection var6 = (Collection)(new ArrayList(var2.length));
         int var4 = var2.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            var6.add(TypeNames.get(var2[var3]));
         }

         return new ParameterizedTypeName((TypeName)null, var5, (List)var6, false, (List)null, (Map)null, 56, (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final ParameterizedTypeName get(KClass<?> var1, Iterable<? extends KClass<?>> var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "typeArguments");
         ClassName var4 = ClassNames.get(var1);
         Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
         Iterator var5 = var2.iterator();

         while(var5.hasNext()) {
            var3.add(TypeNames.get((KClass)var5.next()));
         }

         return new ParameterizedTypeName((TypeName)null, var4, (List)var3, false, (List)null, (Map)null, 56, (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final ParameterizedTypeName get(KClass<?> var1, KClass<?> var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "typeArgument");
         return this.get(var1, var2);
      }

      @JvmStatic
      public final ParameterizedTypeName get(KClass<?> var1, KClass<?>... var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "typeArguments");
         ClassName var5 = ClassNames.get(var1);
         Collection var6 = (Collection)(new ArrayList(var2.length));
         int var4 = var2.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            var6.add(TypeNames.get(var2[var3]));
         }

         return new ParameterizedTypeName((TypeName)null, var5, (List)var6, false, (List)null, (Map)null, 56, (DefaultConstructorMarker)null);
      }

      public final ParameterizedTypeName get$kotlinpoet(ParameterizedType var1, Map<Type, TypeVariableName> var2) {
         ClassName var6;
         ParameterizedType var14;
         label26: {
            Intrinsics.checkNotNullParameter(var1, "type");
            Intrinsics.checkNotNullParameter(var2, "map");
            Type var5 = var1.getRawType();
            Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type java.lang.Class<*>");
            var6 = ClassNames.get((Class)var5);
            if (var1.getOwnerType() instanceof ParameterizedType) {
               var5 = var1.getRawType();
               Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type java.lang.Class<*>");
               if (!Modifier.isStatic(((Class)var5).getModifiers())) {
                  var5 = var1.getOwnerType();
                  Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type java.lang.reflect.ParameterizedType");
                  var14 = (ParameterizedType)var5;
                  break label26;
               }
            }

            var14 = null;
         }

         Type[] var10 = var1.getActualTypeArguments();
         Intrinsics.checkNotNullExpressionValue(var10, "type.actualTypeArguments");
         Object[] var9 = (Object[])var10;
         Collection var8 = (Collection)(new ArrayList(var9.length));
         int var3 = 0;

         for(int var4 = var9.length; var3 < var4; ++var3) {
            Type var11 = (Type)var9[var3];
            TypeName.Companion var7 = TypeName.Companion;
            Intrinsics.checkNotNullExpressionValue(var11, "it");
            var8.add(var7.get$kotlinpoet(var11, var2));
         }

         List var12 = (List)var8;
         ParameterizedTypeName var13;
         if (var14 != null) {
            var13 = this.get$kotlinpoet(var14, var2).nestedClass(var6.getSimpleName(), var12);
         } else {
            var13 = new ParameterizedTypeName((TypeName)null, var6, var12, false, (List)null, (Map)null, 56, (DefaultConstructorMarker)null);
         }

         return var13;
      }

      public final TypeName get$kotlinpoet(KClass<?> var1, boolean var2, List<KTypeProjection> var3) {
         Intrinsics.checkNotNullParameter(var1, "type");
         Intrinsics.checkNotNullParameter(var3, "typeArguments");
         TypeName var14;
         TypeName var16;
         if (var3.isEmpty()) {
            var16 = (TypeName)TypeNames.get(var1);
            var14 = var16;
            if (var2) {
               var14 = TypeName.copy$default(var16, true, (List)null, 2, (Object)null);
            }

            return var14;
         } else {
            KClass var5;
            if (JvmClassMappingKt.getJavaClass(var1).isArray()) {
               var5 = Reflection.getOrCreateKotlinClass(Unit[].class);
            } else {
               var5 = var1;
            }

            Class var10 = JvmClassMappingKt.getJavaClass(var1).getEnclosingClass();
            if (var10 != null) {
               var1 = JvmClassMappingKt.getKotlinClass(var10);
            } else {
               var1 = null;
            }

            TypeName var6;
            if (var1 != null) {
               var6 = ParameterizedTypeName.Companion.get$kotlinpoet(var1, false, CollectionsKt.drop((Iterable)var3, var5.getTypeParameters().size()));
            } else {
               var6 = null;
            }

            ClassName var7 = TypeNames.get(var5);
            Iterable var11 = (Iterable)CollectionsKt.take((Iterable)var3, var5.getTypeParameters().size());
            Collection var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var11, 10)));

            for(Iterator var9 = var11.iterator(); var9.hasNext(); var8.add(var14)) {
               KTypeProjection var13 = (KTypeProjection)var9.next();
               KVariance var12 = var13.component1();
               KType var15 = var13.component2();
               if (var15 != null) {
                  var16 = ParameterizedTypeNames.asTypeName(var15);
                  if (var16 != null) {
                     int var4;
                     if (var12 == null) {
                        var4 = -1;
                     } else {
                        var4 = ParameterizedTypeName.Companion.WhenMappings.$EnumSwitchMapping$0[var12.ordinal()];
                     }

                     if (var4 != -1) {
                        var14 = var16;
                        if (var4 != 1) {
                           if (var4 != 2) {
                              if (var4 != 3) {
                                 throw new NoWhenBranchMatchedException();
                              }

                              var14 = (TypeName)WildcardTypeName.Companion.producerOf(var16);
                           } else {
                              var14 = (TypeName)WildcardTypeName.Companion.consumerOf(var16);
                           }
                        }
                     } else {
                        var14 = (TypeName)TypeNames.STAR;
                     }
                     continue;
                  }
               }

               var14 = (TypeName)TypeNames.STAR;
            }

            List var18 = (List)var8;
            Iterable var19 = (Iterable)var5.getAnnotations();
            Collection var17 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var19, 10)));
            Iterator var20 = var19.iterator();

            while(var20.hasNext()) {
               Annotation var21 = (Annotation)var20.next();
               var17.add(AnnotationSpec.Companion.get$default(AnnotationSpec.Companion, var21, false, 2, (Object)null));
            }

            return (TypeName)(new ParameterizedTypeName(var6, var7, var18, var2, (List)var17, (Map)null, 32, (DefaultConstructorMarker)null));
         }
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
            int[] var0 = new int[KVariance.values().length];
            var0[KVariance.INVARIANT.ordinal()] = 1;
            var0[KVariance.IN.ordinal()] = 2;
            var0[KVariance.OUT.ordinal()] = 3;
            $EnumSwitchMapping$0 = var0;
         }
      }
   }
}
