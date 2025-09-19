package com.squareup.kotlinpoet;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.type.TypeMirror;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016BW\b\u0002\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0018\b\u0002\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0002\u0010\rJ6\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\u0016\u0010\t\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0012\u0004\u0012\u00020\f0\nH\u0016J\u0015\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0010¢\u0006\u0002\b\u0015R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u0017"},
   d2 = {"Lcom/squareup/kotlinpoet/WildcardTypeName;", "Lcom/squareup/kotlinpoet/TypeName;", "outTypes", "", "inTypes", "nullable", "", "annotations", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "tags", "", "Lkotlin/reflect/KClass;", "", "(Ljava/util/List;Ljava/util/List;ZLjava/util/List;Ljava/util/Map;)V", "getInTypes", "()Ljava/util/List;", "getOutTypes", "copy", "emit", "Lcom/squareup/kotlinpoet/CodeWriter;", "out", "emit$kotlinpoet", "Companion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class WildcardTypeName extends TypeName {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final List<TypeName> inTypes;
   private final List<TypeName> outTypes;

   private WildcardTypeName(List<? extends TypeName> var1, List<? extends TypeName> var2, boolean var3, List<AnnotationSpec> var4, Map<KClass<?>, ? extends Object> var5) {
      super(var3, var4, new TagMap(var5), (DefaultConstructorMarker)null);
      var4 = UtilKt.toImmutableList((Collection)var1);
      this.outTypes = var4;
      this.inTypes = UtilKt.toImmutableList((Collection)var2);
      int var7 = var4.size();
      boolean var6 = true;
      if (var7 != 1) {
         var6 = false;
      }

      if (!var6) {
         StringBuilder var8 = new StringBuilder();
         var8.append("unexpected out types: ");
         var8.append(var1);
         throw new IllegalArgumentException(var8.toString().toString());
      }
   }

   // $FF: synthetic method
   WildcardTypeName(List var1, List var2, boolean var3, List var4, Map var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 4) != 0) {
         var3 = false;
      }

      if ((var6 & 8) != 0) {
         var4 = CollectionsKt.emptyList();
      }

      if ((var6 & 16) != 0) {
         var5 = MapsKt.emptyMap();
      }

      this(var1, var2, var3, var4, var5);
   }

   @JvmStatic
   public static final WildcardTypeName consumerOf(TypeName var0) {
      return Companion.consumerOf(var0);
   }

   @JvmStatic
   public static final WildcardTypeName consumerOf(Type var0) {
      return Companion.consumerOf(var0);
   }

   @JvmStatic
   public static final WildcardTypeName consumerOf(KClass<?> var0) {
      return Companion.consumerOf(var0);
   }

   @JvmStatic
   public static final WildcardTypeName producerOf(TypeName var0) {
      return Companion.producerOf(var0);
   }

   @JvmStatic
   public static final WildcardTypeName producerOf(Type var0) {
      return Companion.producerOf(var0);
   }

   @JvmStatic
   public static final WildcardTypeName producerOf(KClass<?> var0) {
      return Companion.producerOf(var0);
   }

   public WildcardTypeName copy(boolean var1, List<AnnotationSpec> var2, Map<KClass<?>, ? extends Object> var3) {
      Intrinsics.checkNotNullParameter(var2, "annotations");
      Intrinsics.checkNotNullParameter(var3, "tags");
      return new WildcardTypeName(this.outTypes, this.inTypes, var1, var2, var3);
   }

   public CodeWriter emit$kotlinpoet(CodeWriter var1) {
      Intrinsics.checkNotNullParameter(var1, "out");
      if (this.inTypes.size() == 1) {
         var1 = var1.emitCode("in·%T", this.inTypes.get(0));
      } else if (Intrinsics.areEqual(this.outTypes, TypeNames.STAR.outTypes)) {
         var1 = CodeWriter.emit$default(var1, "*", false, 2, (Object)null);
      } else {
         var1 = var1.emitCode("out·%T", this.outTypes.get(0));
      }

      return var1;
   }

   public final List<TypeName> getInTypes() {
      return this.inTypes;
   }

   public final List<TypeName> getOutTypes() {
      return this.outTypes;
   }

   @Metadata(
      d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007H\u0007J\u0014\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\bH\u0007J)\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e0\rH\u0000¢\u0006\u0002\b\u000fJ)\u0010\t\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000e0\u0013H\u0000¢\u0006\u0002\b\u000fJ\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0006H\u0007J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0007H\u0007J\u0014\u0010\u0015\u001a\u00020\u00042\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\bH\u0007¨\u0006\u0017"},
      d2 = {"Lcom/squareup/kotlinpoet/WildcardTypeName$Companion;", "", "()V", "consumerOf", "Lcom/squareup/kotlinpoet/WildcardTypeName;", "inType", "Lcom/squareup/kotlinpoet/TypeName;", "Ljava/lang/reflect/Type;", "Lkotlin/reflect/KClass;", "get", "wildcardName", "Ljava/lang/reflect/WildcardType;", "map", "", "Lcom/squareup/kotlinpoet/TypeVariableName;", "get$kotlinpoet", "mirror", "Ljavax/lang/model/type/WildcardType;", "typeVariables", "", "Ljavax/lang/model/element/TypeParameterElement;", "producerOf", "outType", "kotlinpoet"},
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
      public final WildcardTypeName consumerOf(TypeName var1) {
         Intrinsics.checkNotNullParameter(var1, "inType");
         return new WildcardTypeName(CollectionsKt.listOf(TypeNames.ANY), CollectionsKt.listOf(var1), false, (List)null, (Map)null, 28, (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final WildcardTypeName consumerOf(Type var1) {
         Intrinsics.checkNotNullParameter(var1, "inType");
         return this.consumerOf(TypeNames.get(var1));
      }

      @JvmStatic
      public final WildcardTypeName consumerOf(KClass<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "inType");
         return this.consumerOf((TypeName)TypeNames.get(var1));
      }

      public final TypeName get$kotlinpoet(WildcardType var1, Map<Type, TypeVariableName> var2) {
         Intrinsics.checkNotNullParameter(var1, "wildcardName");
         Intrinsics.checkNotNullParameter(var2, "map");
         Type[] var6 = var1.getUpperBounds();
         Intrinsics.checkNotNullExpressionValue(var6, "wildcardName.upperBounds");
         Object[] var12 = (Object[])var6;
         Collection var8 = (Collection)(new ArrayList(var12.length));
         int var5 = var12.length;
         byte var4 = 0;

         int var3;
         Type var9;
         for(var3 = 0; var3 < var5; ++var3) {
            var9 = (Type)var12[var3];
            TypeName.Companion var7 = TypeName.Companion;
            Intrinsics.checkNotNullExpressionValue(var9, "it");
            var8.add(var7.get$kotlinpoet(var9, var2));
         }

         List var13 = (List)var8;
         Type[] var10 = var1.getLowerBounds();
         Intrinsics.checkNotNullExpressionValue(var10, "wildcardName.lowerBounds");
         Object[] var14 = (Object[])var10;
         Collection var11 = (Collection)(new ArrayList(var14.length));
         var5 = var14.length;

         for(var3 = var4; var3 < var5; ++var3) {
            var9 = (Type)var14[var3];
            TypeName.Companion var15 = TypeName.Companion;
            Intrinsics.checkNotNullExpressionValue(var9, "it");
            var11.add(var15.get$kotlinpoet(var9, var2));
         }

         return (TypeName)(new WildcardTypeName(var13, (List)var11, false, (List)null, (Map)null, 28, (DefaultConstructorMarker)null));
      }

      public final TypeName get$kotlinpoet(javax.lang.model.type.WildcardType var1, Map<TypeParameterElement, TypeVariableName> var2) {
         Intrinsics.checkNotNullParameter(var1, "mirror");
         Intrinsics.checkNotNullParameter(var2, "typeVariables");
         TypeMirror var3 = var1.getExtendsBound();
         TypeName var6;
         if (var3 == null) {
            TypeMirror var4 = var1.getSuperBound();
            WildcardTypeName var5;
            if (var4 == null) {
               var5 = TypeNames.STAR;
            } else {
               var5 = this.consumerOf(TypeName.Companion.get$kotlinpoet(var4, var2));
            }

            var6 = (TypeName)var5;
         } else {
            var6 = (TypeName)this.producerOf(TypeName.Companion.get$kotlinpoet(var3, var2));
         }

         return var6;
      }

      @JvmStatic
      public final WildcardTypeName producerOf(TypeName var1) {
         Intrinsics.checkNotNullParameter(var1, "outType");
         return new WildcardTypeName(CollectionsKt.listOf(var1), CollectionsKt.emptyList(), false, (List)null, (Map)null, 28, (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final WildcardTypeName producerOf(Type var1) {
         Intrinsics.checkNotNullParameter(var1, "outType");
         return this.producerOf(TypeNames.get(var1));
      }

      @JvmStatic
      public final WildcardTypeName producerOf(KClass<?> var1) {
         Intrinsics.checkNotNullParameter(var1, "outType");
         return this.producerOf((TypeName)TypeNames.get(var1));
      }
   }
}
