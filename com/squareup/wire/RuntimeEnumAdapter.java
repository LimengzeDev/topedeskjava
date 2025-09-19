package com.squareup.wire;

import com.squareup.wire.internal.Internal;
import java.lang.reflect.Method;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u0016*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u0016B\u0015\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006B\u001d\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0096\u0002J\u0017\u0010\u0010\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0014¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u000bH\u0002J\b\u0010\u0015\u001a\u00020\u0012H\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"},
   d2 = {"Lcom/squareup/wire/RuntimeEnumAdapter;", "E", "Lcom/squareup/wire/WireEnum;", "Lcom/squareup/wire/EnumAdapter;", "javaType", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "syntax", "Lcom/squareup/wire/Syntax;", "(Ljava/lang/Class;Lcom/squareup/wire/Syntax;)V", "fromValueMethod", "Ljava/lang/reflect/Method;", "equals", "", "other", "", "fromValue", "value", "", "(I)Lcom/squareup/wire/WireEnum;", "getFromValueMethod", "hashCode", "Companion", "wire-runtime"},
   k = 1,
   mv = {1, 4, 0}
)
public final class RuntimeEnumAdapter<E extends WireEnum> extends EnumAdapter<E> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private Method fromValueMethod;
   private final Class<E> javaType;

   public RuntimeEnumAdapter(Class<E> var1) {
      Intrinsics.checkNotNullParameter(var1, "javaType");
      this(var1, Syntax.PROTO_2);
   }

   public RuntimeEnumAdapter(Class<E> var1, Syntax var2) {
      Intrinsics.checkNotNullParameter(var1, "javaType");
      Intrinsics.checkNotNullParameter(var2, "syntax");
      super(JvmClassMappingKt.getKotlinClass(var1), var2, Internal.getIdentityOrNull(var1));
      this.javaType = var1;
   }

   @JvmStatic
   public static final <E extends WireEnum> RuntimeEnumAdapter<E> create(Class<E> var0) {
      return Companion.create(var0);
   }

   private final Method getFromValueMethod() {
      Method var1 = this.fromValueMethod;
      if (var1 == null) {
         var1 = this.javaType.getMethod("fromValue", Integer.TYPE);
         this.fromValueMethod = var1;
         Intrinsics.checkNotNullExpressionValue(var1, "javaType.getMethod(\"from…romValueMethod = it\n    }");
      }

      return var1;
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof RuntimeEnumAdapter && Intrinsics.areEqual(((RuntimeEnumAdapter)var1).getType(), this.getType())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected E fromValue(int var1) {
      Object var2 = this.getFromValueMethod().invoke((Object)null, var1);
      Objects.requireNonNull(var2, "null cannot be cast to non-null type E");
      return (WireEnum)var2;
   }

   public int hashCode() {
      KClass var2 = this.getType();
      int var1;
      if (var2 != null) {
         var1 = var2.hashCode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\b\b\u0001\u0010\u0005*\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00050\bH\u0007¨\u0006\t"},
      d2 = {"Lcom/squareup/wire/RuntimeEnumAdapter$Companion;", "", "()V", "create", "Lcom/squareup/wire/RuntimeEnumAdapter;", "E", "Lcom/squareup/wire/WireEnum;", "enumType", "Ljava/lang/Class;", "wire-runtime"},
      k = 1,
      mv = {1, 4, 0}
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      @JvmStatic
      public final <E extends WireEnum> RuntimeEnumAdapter<E> create(Class<E> var1) {
         Intrinsics.checkNotNullParameter(var1, "enumType");
         return new RuntimeEnumAdapter(var1, ProtoAdapter.Companion.get(var1).getSyntax());
      }
   }
}
