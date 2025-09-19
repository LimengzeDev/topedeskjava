package kotlin.reflect.jvm.internal;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;

public class ReflectProperties {
   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      Object[] var1 = new Object[]{"initializer", "kotlin/reflect/jvm/internal/ReflectProperties", null};
      if (var0 != 1 && var0 != 2) {
         var1[2] = "lazy";
      } else {
         var1[2] = "lazySoft";
      }

      throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
   }

   public static <T> LazyVal<T> lazy(Function0<T> var0) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      return new LazyVal(var0);
   }

   public static <T> LazySoftVal<T> lazySoft(T var0, Function0<T> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return new LazySoftVal(var0, var1);
   }

   public static <T> LazySoftVal<T> lazySoft(Function0<T> var0) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      return lazySoft((Object)null, var0);
   }

   public static class LazySoftVal<T> extends Val<T> implements Function0<T> {
      private final Function0<T> initializer;
      private volatile SoftReference<Object> value;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
      }

      public LazySoftVal(T var1, Function0<T> var2) {
         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

         super();
         this.value = null;
         this.initializer = var2;
         if (var1 != null) {
            this.value = new SoftReference(this.escape(var1));
         }

      }

      public T invoke() {
         SoftReference var1 = this.value;
         Object var2;
         if (var1 != null) {
            var2 = var1.get();
            if (var2 != null) {
               return this.unescape(var2);
            }
         }

         var2 = this.initializer.invoke();
         this.value = new SoftReference(this.escape(var2));
         return var2;
      }
   }

   public static class LazyVal<T> extends Val<T> {
      private final Function0<T> initializer;
      private volatile Object value;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazyVal", "<init>"));
      }

      public LazyVal(Function0<T> var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         super();
         this.value = null;
         this.initializer = var1;
      }

      public T invoke() {
         Object var1 = this.value;
         if (var1 != null) {
            return this.unescape(var1);
         } else {
            var1 = this.initializer.invoke();
            this.value = this.escape(var1);
            return var1;
         }
      }
   }

   public abstract static class Val<T> {
      private static final Object NULL_VALUE = new Object() {
      };

      protected Object escape(T var1) {
         Object var2 = var1;
         if (var1 == null) {
            var2 = NULL_VALUE;
         }

         return var2;
      }

      public final T getValue(Object var1, Object var2) {
         return this.invoke();
      }

      public abstract T invoke();

      protected T unescape(Object var1) {
         Object var2 = var1;
         if (var1 == NULL_VALUE) {
            var2 = null;
         }

         return var2;
      }
   }
}
