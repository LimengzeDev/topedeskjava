package kotlin.reflect.jvm.internal.impl.utils;

public class WrappedValues {
   private static final Object NULL_VALUE = new Object() {
      public String toString() {
         return "NULL_VALUE";
      }
   };
   public static volatile boolean throwWrappedProcessCanceledException = false;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 1 && var0 != 2) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 1 && var0 != 2) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      if (var0 != 1 && var0 != 2) {
         if (var0 != 3) {
            var3[0] = "value";
         } else {
            var3[0] = "throwable";
         }
      } else {
         var3[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
      }

      if (var0 != 1 && var0 != 2) {
         var3[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
      } else {
         var3[1] = "escapeNull";
      }

      if (var0 != 1 && var0 != 2) {
         if (var0 != 3) {
            if (var0 != 4) {
               var3[2] = "unescapeNull";
            } else {
               var3[2] = "unescapeExceptionOrNull";
            }
         } else {
            var3[2] = "escapeThrowable";
         }
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 1 && var0 != 2) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   public static <V> Object escapeNull(V var0) {
      if (var0 == null) {
         var0 = NULL_VALUE;
         if (var0 == null) {
            $$$reportNull$$$0(1);
         }

         return var0;
      } else {
         if (var0 == null) {
            $$$reportNull$$$0(2);
         }

         return var0;
      }
   }

   public static Object escapeThrowable(Throwable var0) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      return new ThrowableWrapper(var0);
   }

   public static <V> V unescapeExceptionOrNull(Object var0) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      return unescapeNull(unescapeThrowable(var0));
   }

   public static <V> V unescapeNull(Object var0) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      Object var1 = var0;
      if (var0 == NULL_VALUE) {
         var1 = null;
      }

      return var1;
   }

   public static <V> V unescapeThrowable(Object var0) {
      if (var0 instanceof ThrowableWrapper) {
         Throwable var1 = ((ThrowableWrapper)var0).getThrowable();
         if (throwWrappedProcessCanceledException && ExceptionUtilsKt.isProcessCanceledException(var1)) {
            throw new WrappedProcessCanceledException(var1);
         } else {
            throw ExceptionUtilsKt.rethrow(var1);
         }
      } else {
         return var0;
      }
   }

   private static final class ThrowableWrapper {
      private final Throwable throwable;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         if (var0 != 1) {
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         } else {
            var2 = "@NotNull method %s.%s must not return null";
         }

         byte var1;
         if (var0 != 1) {
            var1 = 3;
         } else {
            var1 = 2;
         }

         Object[] var3 = new Object[var1];
         if (var0 != 1) {
            var3[0] = "throwable";
         } else {
            var3[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
         }

         if (var0 != 1) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
         } else {
            var3[1] = "getThrowable";
         }

         if (var0 != 1) {
            var3[2] = "<init>";
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 1) {
            var4 = new IllegalArgumentException(var2);
         } else {
            var4 = new IllegalStateException(var2);
         }

         throw var4;
      }

      private ThrowableWrapper(Throwable var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         super();
         this.throwable = var1;
      }

      // $FF: synthetic method
      ThrowableWrapper(Throwable var1, Object var2) {
         this(var1);
      }

      public Throwable getThrowable() {
         Throwable var1 = this.throwable;
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         return var1;
      }

      public String toString() {
         return this.throwable.toString();
      }
   }

   public static class WrappedProcessCanceledException extends RuntimeException {
      public WrappedProcessCanceledException(Throwable var1) {
         super("Rethrow stored exception", var1);
      }
   }
}
