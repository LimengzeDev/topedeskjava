package com.squareup.kotlinpoet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 !2\u00020\u0001:\u0001!B{\b\u0002\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0001\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0004\u0012\u0018\b\u0002\u0010\r\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0002\u0010\u0011JD\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\b\b\u0002\u0010\u001c\u001a\u00020\t2\u0018\b\u0002\u0010\r\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0004\u0012\u00020\u00100\u000eJ6\u0010\u001b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0016\u0010\r\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0016J\u0015\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001eH\u0010¢\u0006\u0002\b R\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019¨\u0006\""},
   d2 = {"Lcom/squareup/kotlinpoet/LambdaTypeName;", "Lcom/squareup/kotlinpoet/TypeName;", "receiver", "contextReceivers", "", "parameters", "Lcom/squareup/kotlinpoet/ParameterSpec;", "returnType", "nullable", "", "isSuspending", "annotations", "Lcom/squareup/kotlinpoet/AnnotationSpec;", "tags", "", "Lkotlin/reflect/KClass;", "", "(Lcom/squareup/kotlinpoet/TypeName;Ljava/util/List;Ljava/util/List;Lcom/squareup/kotlinpoet/TypeName;ZZLjava/util/List;Ljava/util/Map;)V", "getContextReceivers$annotations", "()V", "getContextReceivers", "()Ljava/util/List;", "()Z", "getParameters", "getReceiver", "()Lcom/squareup/kotlinpoet/TypeName;", "getReturnType", "copy", "suspending", "emit", "Lcom/squareup/kotlinpoet/CodeWriter;", "out", "emit$kotlinpoet", "Companion", "kotlinpoet"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class LambdaTypeName extends TypeName {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final List<TypeName> contextReceivers;
   private final boolean isSuspending;
   private final List<ParameterSpec> parameters;
   private final TypeName receiver;
   private final TypeName returnType;

   private LambdaTypeName(TypeName var1, List<? extends TypeName> var2, List<ParameterSpec> var3, TypeName var4, boolean var5, boolean var6, List<AnnotationSpec> var7, Map<KClass<?>, ? extends Object> var8) {
      super(var5, var7, new TagMap(var8), (DefaultConstructorMarker)null);
      this.receiver = var1;
      this.contextReceivers = var2;
      this.returnType = var4;
      this.isSuspending = var6;
      this.parameters = UtilKt.toImmutableList((Collection)var3);
      Iterator var10 = var3.iterator();

      boolean var9;
      do {
         if (!var10.hasNext()) {
            return;
         }

         ParameterSpec var11 = (ParameterSpec)var10.next();
         if (!var11.getAnnotations().isEmpty()) {
            throw new IllegalArgumentException("Parameters with annotations are not allowed".toString());
         }

         if (!var11.getModifiers().isEmpty()) {
            throw new IllegalArgumentException("Parameters with modifiers are not allowed".toString());
         }

         if (var11.getDefaultValue() == null) {
            var9 = true;
         } else {
            var9 = false;
         }
      } while(var9);

      throw new IllegalArgumentException("Parameters with default values are not allowed".toString());
   }

   // $FF: synthetic method
   LambdaTypeName(TypeName var1, List var2, List var3, TypeName var4, boolean var5, boolean var6, List var7, Map var8, int var9, DefaultConstructorMarker var10) {
      if ((var9 & 1) != 0) {
         var1 = null;
      }

      if ((var9 & 2) != 0) {
         var2 = CollectionsKt.emptyList();
      }

      if ((var9 & 4) != 0) {
         var3 = CollectionsKt.emptyList();
      }

      if ((var9 & 8) != 0) {
         var4 = (TypeName)TypeNames.UNIT;
      }

      boolean var11 = false;
      if ((var9 & 16) != 0) {
         var5 = false;
      }

      if ((var9 & 32) != 0) {
         var6 = var11;
      }

      if ((var9 & 64) != 0) {
         var7 = CollectionsKt.emptyList();
      }

      if ((var9 & 128) != 0) {
         var8 = MapsKt.emptyMap();
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   // $FF: synthetic method
   public static LambdaTypeName copy$default(LambdaTypeName var0, boolean var1, List var2, boolean var3, Map var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.isNullable();
      }

      if ((var5 & 2) != 0) {
         var2 = CollectionsKt.toList((Iterable)var0.getAnnotations());
      }

      if ((var5 & 4) != 0) {
         var3 = var0.isSuspending;
      }

      if ((var5 & 8) != 0) {
         var4 = MapsKt.toMap(var0.getTags());
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @JvmStatic
   public static final LambdaTypeName get(TypeName var0, List<ParameterSpec> var1, TypeName var2) {
      return Companion.get(var0, var1, var2);
   }

   @JvmStatic
   public static final LambdaTypeName get(TypeName var0, List<ParameterSpec> var1, TypeName var2, List<? extends TypeName> var3) {
      return Companion.get(var0, var1, var2, var3);
   }

   @JvmStatic
   public static final LambdaTypeName get(TypeName var0, ParameterSpec[] var1, TypeName var2) {
      return Companion.get(var0, var1, var2);
   }

   @JvmStatic
   public static final LambdaTypeName get(TypeName var0, TypeName[] var1, TypeName var2) {
      return Companion.get(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void getContextReceivers$annotations() {
   }

   public LambdaTypeName copy(boolean var1, List<AnnotationSpec> var2, Map<KClass<?>, ? extends Object> var3) {
      Intrinsics.checkNotNullParameter(var2, "annotations");
      Intrinsics.checkNotNullParameter(var3, "tags");
      return this.copy(var1, var2, this.isSuspending, var3);
   }

   public final LambdaTypeName copy(boolean var1, List<AnnotationSpec> var2, boolean var3, Map<KClass<?>, ? extends Object> var4) {
      Intrinsics.checkNotNullParameter(var2, "annotations");
      Intrinsics.checkNotNullParameter(var4, "tags");
      return new LambdaTypeName(this.receiver, this.contextReceivers, this.parameters, this.returnType, var1, var3, var2, var4);
   }

   public CodeWriter emit$kotlinpoet(CodeWriter var1) {
      Intrinsics.checkNotNullParameter(var1, "out");
      var1.emitContextReceivers(this.contextReceivers, "·");
      if (this.isNullable()) {
         CodeWriter.emit$default(var1, "(", false, 2, (Object)null);
      }

      if (this.isSuspending) {
         CodeWriter.emit$default(var1, "suspend·", false, 2, (Object)null);
      }

      TypeName var2 = this.receiver;
      if (var2 != null) {
         if (var2.isAnnotated()) {
            var1.emitCode("(%T).", var2);
         } else {
            var1.emitCode("%T.", var2);
         }
      }

      ParameterSpecKt.emit$default(this.parameters, var1, false, (Function1)null, 6, (Object)null);
      TypeName var3 = this.returnType;
      String var4;
      if (var3 instanceof LambdaTypeName) {
         var4 = "·->·(%T)";
      } else {
         var4 = "·->·%T";
      }

      var1.emitCode(var4, var3);
      if (this.isNullable()) {
         CodeWriter.emit$default(var1, ")", false, 2, (Object)null);
      }

      return var1;
   }

   public final List<TypeName> getContextReceivers() {
      return this.contextReceivers;
   }

   public final List<ParameterSpec> getParameters() {
      return this.parameters;
   }

   public final TypeName getReceiver() {
      return this.receiver;
   }

   public final TypeName getReturnType() {
      return this.returnType;
   }

   public final boolean isSuspending() {
      return this.isSuspending;
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J7\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b\"\u00020\t2\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\u000bJ7\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0014\b\u0002\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\b\"\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\fJ,\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\n\u001a\u00020\u0006H\u0007J<\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\n\u001a\u00020\u00062\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0007¨\u0006\u000f"},
      d2 = {"Lcom/squareup/kotlinpoet/LambdaTypeName$Companion;", "", "()V", "get", "Lcom/squareup/kotlinpoet/LambdaTypeName;", "receiver", "Lcom/squareup/kotlinpoet/TypeName;", "parameters", "", "Lcom/squareup/kotlinpoet/ParameterSpec;", "returnType", "(Lcom/squareup/kotlinpoet/TypeName;[Lcom/squareup/kotlinpoet/ParameterSpec;Lcom/squareup/kotlinpoet/TypeName;)Lcom/squareup/kotlinpoet/LambdaTypeName;", "(Lcom/squareup/kotlinpoet/TypeName;[Lcom/squareup/kotlinpoet/TypeName;Lcom/squareup/kotlinpoet/TypeName;)Lcom/squareup/kotlinpoet/LambdaTypeName;", "", "contextReceivers", "kotlinpoet"},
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
      public static LambdaTypeName get$default(Companion var0, TypeName var1, List var2, TypeName var3, int var4, Object var5) {
         if ((var4 & 1) != 0) {
            var1 = null;
         }

         if ((var4 & 2) != 0) {
            var2 = CollectionsKt.emptyList();
         }

         return var0.get(var1, var2, var3);
      }

      // $FF: synthetic method
      public static LambdaTypeName get$default(Companion var0, TypeName var1, List var2, TypeName var3, List var4, int var5, Object var6) {
         if ((var5 & 1) != 0) {
            var1 = null;
         }

         if ((var5 & 2) != 0) {
            var2 = CollectionsKt.emptyList();
         }

         if ((var5 & 8) != 0) {
            var4 = CollectionsKt.emptyList();
         }

         return var0.get(var1, var2, var3, var4);
      }

      // $FF: synthetic method
      public static LambdaTypeName get$default(Companion var0, TypeName var1, ParameterSpec[] var2, TypeName var3, int var4, Object var5) {
         if ((var4 & 1) != 0) {
            var1 = null;
         }

         if ((var4 & 2) != 0) {
            var2 = (ParameterSpec[])((Object[])(new ParameterSpec[0]));
         }

         return var0.get(var1, var2, var3);
      }

      // $FF: synthetic method
      public static LambdaTypeName get$default(Companion var0, TypeName var1, TypeName[] var2, TypeName var3, int var4, Object var5) {
         if ((var4 & 1) != 0) {
            var1 = null;
         }

         if ((var4 & 2) != 0) {
            var2 = (TypeName[])((Object[])(new TypeName[0]));
         }

         return var0.get(var1, var2, var3);
      }

      @JvmStatic
      public final LambdaTypeName get(TypeName var1, List<ParameterSpec> var2, TypeName var3) {
         Intrinsics.checkNotNullParameter(var2, "parameters");
         Intrinsics.checkNotNullParameter(var3, "returnType");
         return new LambdaTypeName(var1, CollectionsKt.emptyList(), var2, var3, false, false, (List)null, (Map)null, 240, (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final LambdaTypeName get(TypeName var1, List<ParameterSpec> var2, TypeName var3, List<? extends TypeName> var4) {
         Intrinsics.checkNotNullParameter(var2, "parameters");
         Intrinsics.checkNotNullParameter(var3, "returnType");
         Intrinsics.checkNotNullParameter(var4, "contextReceivers");
         return new LambdaTypeName(var1, var4, var2, var3, false, false, (List)null, (Map)null, 240, (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final LambdaTypeName get(TypeName var1, ParameterSpec[] var2, TypeName var3) {
         Intrinsics.checkNotNullParameter(var2, "parameters");
         Intrinsics.checkNotNullParameter(var3, "returnType");
         return new LambdaTypeName(var1, CollectionsKt.emptyList(), ArraysKt.toList(var2), var3, false, false, (List)null, (Map)null, 240, (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final LambdaTypeName get(TypeName var1, TypeName[] var2, TypeName var3) {
         Intrinsics.checkNotNullParameter(var2, "parameters");
         Intrinsics.checkNotNullParameter(var3, "returnType");
         List var4 = CollectionsKt.emptyList();
         Iterable var5 = (Iterable)ArraysKt.toList(var2);
         Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
         Iterator var8 = var5.iterator();

         while(var8.hasNext()) {
            TypeName var6 = (TypeName)var8.next();
            var7.add(ParameterSpec.Companion.unnamed(var6));
         }

         return new LambdaTypeName(var1, var4, (List)var7, var3, false, false, (List)null, (Map)null, 240, (DefaultConstructorMarker)null);
      }
   }
}
