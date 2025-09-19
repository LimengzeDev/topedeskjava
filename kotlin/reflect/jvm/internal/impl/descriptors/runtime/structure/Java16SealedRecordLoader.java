package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

final class Java16SealedRecordLoader {
   public static final Java16SealedRecordLoader INSTANCE = new Java16SealedRecordLoader();
   private static Cache _cache;

   private Java16SealedRecordLoader() {
   }

   private final Cache buildCache() {
      Class var2 = Class.class;

      Cache var1;
      try {
         var1 = new Cache(var2.getMethod("isSealed"), var2.getMethod("getPermittedSubclasses"), var2.getMethod("isRecord"), var2.getMethod("getRecordComponents"));
      } catch (NoSuchMethodException var3) {
         var1 = new Cache((Method)null, (Method)null, (Method)null, (Method)null);
      }

      return var1;
   }

   private final Cache initCache() {
      Cache var2 = _cache;
      Cache var1 = var2;
      if (var2 == null) {
         var1 = this.buildCache();
         _cache = var1;
      }

      return var1;
   }

   public final Class<?>[] loadGetPermittedSubclasses(Class<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "clazz");
      Method var2 = this.initCache().getGetPermittedSubclasses();
      if (var2 == null) {
         return null;
      } else {
         Object var3 = var2.invoke(var1);
         Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
         return (Class[])var3;
      }
   }

   public final Object[] loadGetRecordComponents(Class<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "clazz");
      Method var2 = this.initCache().getGetRecordComponents();
      return var2 == null ? null : (Object[])var2.invoke(var1);
   }

   public final Boolean loadIsRecord(Class<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "clazz");
      Method var2 = this.initCache().isRecord();
      if (var2 == null) {
         return null;
      } else {
         Object var3 = var2.invoke(var1);
         Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Boolean");
         return (Boolean)var3;
      }
   }

   public final Boolean loadIsSealed(Class<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "clazz");
      Method var2 = this.initCache().isSealed();
      if (var2 == null) {
         return null;
      } else {
         Object var3 = var2.invoke(var1);
         Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Boolean");
         return (Boolean)var3;
      }
   }

   public static final class Cache {
      private final Method getPermittedSubclasses;
      private final Method getRecordComponents;
      private final Method isRecord;
      private final Method isSealed;

      public Cache(Method var1, Method var2, Method var3, Method var4) {
         this.isSealed = var1;
         this.getPermittedSubclasses = var2;
         this.isRecord = var3;
         this.getRecordComponents = var4;
      }

      public final Method getGetPermittedSubclasses() {
         return this.getPermittedSubclasses;
      }

      public final Method getGetRecordComponents() {
         return this.getRecordComponents;
      }

      public final Method isRecord() {
         return this.isRecord;
      }

      public final Method isSealed() {
         return this.isSealed;
      }
   }
}
