package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

final class Java16RecordComponentsLoader {
   public static final Java16RecordComponentsLoader INSTANCE = new Java16RecordComponentsLoader();
   private static Cache _cache;

   private Java16RecordComponentsLoader() {
   }

   private final Cache buildCache(Object var1) {
      Class var2 = var1.getClass();

      Cache var4;
      try {
         var4 = new Cache(var2.getMethod("getType"), var2.getMethod("getAccessor"));
      } catch (NoSuchMethodException var3) {
         var4 = new Cache((Method)null, (Method)null);
      }

      return var4;
   }

   private final Cache initCache(Object var1) {
      Cache var3 = _cache;
      Cache var2 = var3;
      if (var3 == null) {
         var2 = this.buildCache(var1);
         _cache = var2;
      }

      return var2;
   }

   public final Method loadGetAccessor(Object var1) {
      Intrinsics.checkNotNullParameter(var1, "recordComponent");
      Method var2 = this.initCache(var1).getGetAccessor();
      if (var2 == null) {
         return null;
      } else {
         var1 = var2.invoke(var1);
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type java.lang.reflect.Method");
         return (Method)var1;
      }
   }

   public final Class<?> loadGetType(Object var1) {
      Intrinsics.checkNotNullParameter(var1, "recordComponent");
      Method var2 = this.initCache(var1).getGetType();
      if (var2 == null) {
         return null;
      } else {
         var1 = var2.invoke(var1);
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type java.lang.Class<*>");
         return (Class)var1;
      }
   }

   public static final class Cache {
      private final Method getAccessor;
      private final Method getType;

      public Cache(Method var1, Method var2) {
         this.getType = var1;
         this.getAccessor = var2;
      }

      public final Method getGetAccessor() {
         return this.getAccessor;
      }

      public final Method getGetType() {
         return this.getType;
      }
   }
}
