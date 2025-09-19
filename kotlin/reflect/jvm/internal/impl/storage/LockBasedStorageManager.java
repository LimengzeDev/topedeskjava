package kotlin.reflect.jvm.internal.impl.storage;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.WrappedValues;
import kotlin.text.StringsKt;

public class LockBasedStorageManager implements StorageManager {
   static final boolean $assertionsDisabled = false;
   public static final StorageManager NO_LOCKS;
   private static final String PACKAGE_NAME = StringsKt.substringBeforeLast(LockBasedStorageManager.class.getCanonicalName(), ".", "");
   private final String debugText;
   private final ExceptionHandlingStrategy exceptionHandlingStrategy;
   protected final SimpleLock lock;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 10 && var0 != 13 && var0 != 20 && var0 != 37) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 10 && var0 != 13 && var0 != 20 && var0 != 37) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3;
      label89: {
         var3 = new Object[var1];
         if (var0 != 1 && var0 != 3 && var0 != 5) {
            if (var0 == 6) {
               var3[0] = "lock";
               break label89;
            }

            switch (var0) {
               case 8:
                  break;
               case 9:
               case 11:
               case 14:
               case 16:
               case 19:
               case 21:
                  var3[0] = "compute";
                  break label89;
               case 10:
               case 13:
               case 20:
               case 37:
                  var3[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                  break label89;
               case 12:
               case 17:
               case 25:
               case 27:
                  var3[0] = "onRecursiveCall";
                  break label89;
               case 15:
               case 18:
               case 22:
                  var3[0] = "map";
                  break label89;
               case 23:
               case 24:
               case 26:
               case 28:
               case 30:
               case 31:
               case 32:
               case 34:
                  var3[0] = "computable";
                  break label89;
               case 29:
               case 33:
                  var3[0] = "postCompute";
                  break label89;
               case 35:
                  var3[0] = "source";
                  break label89;
               case 36:
                  var3[0] = "throwable";
                  break label89;
               default:
                  var3[0] = "debugText";
                  break label89;
            }
         }

         var3[0] = "exceptionHandlingStrategy";
      }

      if (var0 != 10 && var0 != 13) {
         if (var0 != 20) {
            if (var0 != 37) {
               var3[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
            } else {
               var3[1] = "sanitizeStackTrace";
            }
         } else {
            var3[1] = "createMemoizedFunctionWithNullableValues";
         }
      } else {
         var3[1] = "createMemoizedFunction";
      }

      switch (var0) {
         case 4:
         case 5:
         case 6:
            var3[2] = "<init>";
            break;
         case 7:
         case 8:
            var3[2] = "replaceExceptionHandling";
            break;
         case 9:
         case 11:
         case 12:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
            var3[2] = "createMemoizedFunction";
         case 10:
         case 13:
         case 20:
         case 37:
            break;
         case 19:
         case 21:
         case 22:
            var3[2] = "createMemoizedFunctionWithNullableValues";
            break;
         case 23:
         case 24:
         case 25:
            var3[2] = "createLazyValue";
            break;
         case 26:
         case 27:
            var3[2] = "createRecursionTolerantLazyValue";
            break;
         case 28:
         case 29:
            var3[2] = "createLazyValueWithPostCompute";
            break;
         case 30:
            var3[2] = "createNullableLazyValue";
            break;
         case 31:
            var3[2] = "createRecursionTolerantNullableLazyValue";
            break;
         case 32:
         case 33:
            var3[2] = "createNullableLazyValueWithPostCompute";
            break;
         case 34:
            var3[2] = "compute";
            break;
         case 35:
            var3[2] = "recursionDetectedDefault";
            break;
         case 36:
            var3[2] = "sanitizeStackTrace";
            break;
         default:
            var3[2] = "createWithExceptionHandling";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 10 && var0 != 13 && var0 != 20 && var0 != 37) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   static {
      NO_LOCKS = new LockBasedStorageManager("NO_LOCKS", LockBasedStorageManager.ExceptionHandlingStrategy.THROW, EmptySimpleLock.INSTANCE) {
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
               var3[0] = "source";
            } else {
               var3[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            }

            if (var0 != 1) {
               var3[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            } else {
               var3[1] = "recursionDetectedDefault";
            }

            if (var0 != 1) {
               var3[2] = "recursionDetectedDefault";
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

         protected <K, V> RecursionDetectedResult<V> recursionDetectedDefault(String var1, K var2) {
            if (var1 == null) {
               $$$reportNull$$$0(0);
            }

            RecursionDetectedResult var3 = LockBasedStorageManager.RecursionDetectedResult.fallThrough();
            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            return var3;
         }
      };
   }

   public LockBasedStorageManager(String var1) {
      Runnable var2 = (Runnable)null;
      this(var1, (Runnable)null, (Function1)null);
   }

   public LockBasedStorageManager(String var1, Runnable var2, Function1<InterruptedException, Unit> var3) {
      this(var1, (ExceptionHandlingStrategy)LockBasedStorageManager.ExceptionHandlingStrategy.THROW, (SimpleLock)SimpleLock.Companion.simpleLock(var2, var3));
   }

   private LockBasedStorageManager(String var1, ExceptionHandlingStrategy var2, SimpleLock var3) {
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      if (var2 == null) {
         $$$reportNull$$$0(5);
      }

      if (var3 == null) {
         $$$reportNull$$$0(6);
      }

      super();
      this.lock = var3;
      this.exceptionHandlingStrategy = var2;
      this.debugText = var1;
   }

   // $FF: synthetic method
   LockBasedStorageManager(String var1, ExceptionHandlingStrategy var2, SimpleLock var3, Object var4) {
      this(var1, var2, var3);
   }

   private static <K> ConcurrentMap<K, Object> createConcurrentHashMap() {
      return new ConcurrentHashMap(3, 1.0F, 2);
   }

   private static <T extends Throwable> T sanitizeStackTrace(T var0) {
      if (var0 == null) {
         $$$reportNull$$$0(36);
      }

      StackTraceElement[] var5 = var0.getStackTrace();
      int var4 = var5.length;
      byte var3 = -1;
      int var1 = 0;

      int var2;
      while(true) {
         var2 = var3;
         if (var1 >= var4) {
            break;
         }

         if (!var5[var1].getClassName().startsWith(PACKAGE_NAME)) {
            var2 = var1;
            break;
         }

         ++var1;
      }

      List var6 = Arrays.asList(var5).subList(var2, var4);
      var0.setStackTrace((StackTraceElement[])var6.toArray(new StackTraceElement[var6.size()]));
      if (var0 == null) {
         $$$reportNull$$$0(37);
      }

      return var0;
   }

   public <T> T compute(Function0<? extends T> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(34);
      }

      this.lock.lock();

      Object var9;
      try {
         var9 = var1.invoke();
      } catch (Throwable var7) {
         Throwable var8 = var7;

         try {
            throw this.exceptionHandlingStrategy.handleException(var8);
         } finally {
            this.lock.unlock();
         }
      }

      this.lock.unlock();
      return var9;
   }

   public <K, V> CacheWithNotNullValues<K, V> createCacheWithNotNullValues() {
      return new CacheWithNotNullValuesBasedOnMemoizedFunction(this, createConcurrentHashMap());
   }

   public <K, V> CacheWithNullableValues<K, V> createCacheWithNullableValues() {
      return new CacheWithNullableValuesBasedOnMemoizedFunction(this, createConcurrentHashMap());
   }

   public <T> NotNullLazyValue<T> createLazyValue(Function0<? extends T> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(23);
      }

      return new LockBasedNotNullLazyValue(this, var1);
   }

   public <T> NotNullLazyValue<T> createLazyValueWithPostCompute(Function0<? extends T> var1, Function1<? super Boolean, ? extends T> var2, Function1<? super T, Unit> var3) {
      if (var1 == null) {
         $$$reportNull$$$0(28);
      }

      if (var3 == null) {
         $$$reportNull$$$0(29);
      }

      return new LockBasedNotNullLazyValueWithPostCompute<T>(this, this, var1, var2, var3) {
         final LockBasedStorageManager this$0;
         final Function1 val$onRecursiveCall;
         final Function1 val$postCompute;

         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            String var2;
            if (var0 != 2) {
               var2 = "@NotNull method %s.%s must not return null";
            } else {
               var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            }

            byte var1;
            if (var0 != 2) {
               var1 = 2;
            } else {
               var1 = 3;
            }

            Object[] var3 = new Object[var1];
            if (var0 != 2) {
               var3[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            } else {
               var3[0] = "value";
            }

            if (var0 != 2) {
               var3[1] = "recursionDetected";
            } else {
               var3[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            }

            if (var0 == 2) {
               var3[2] = "doPostCompute";
            }

            var2 = String.format(var2, var3);
            Object var4;
            if (var0 != 2) {
               var4 = new IllegalStateException(var2);
            } else {
               var4 = new IllegalArgumentException(var2);
            }

            throw var4;
         }

         {
            this.this$0 = var1;
            this.val$onRecursiveCall = var4;
            this.val$postCompute = var5;
         }

         protected void doPostCompute(T var1) {
            if (var1 == null) {
               $$$reportNull$$$0(2);
            }

            this.val$postCompute.invoke(var1);
         }

         protected RecursionDetectedResult<T> recursionDetected(boolean var1) {
            Function1 var2 = this.val$onRecursiveCall;
            RecursionDetectedResult var3;
            if (var2 == null) {
               var3 = super.recursionDetected(var1);
               if (var3 == null) {
                  $$$reportNull$$$0(0);
               }

               return var3;
            } else {
               var3 = LockBasedStorageManager.RecursionDetectedResult.value(var2.invoke(var1));
               if (var3 == null) {
                  $$$reportNull$$$0(1);
               }

               return var3;
            }
         }
      };
   }

   public <K, V> MemoizedFunctionToNotNull<K, V> createMemoizedFunction(Function1<? super K, ? extends V> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      MemoizedFunctionToNotNull var2 = this.createMemoizedFunction(var1, createConcurrentHashMap());
      if (var2 == null) {
         $$$reportNull$$$0(10);
      }

      return var2;
   }

   public <K, V> MemoizedFunctionToNotNull<K, V> createMemoizedFunction(Function1<? super K, ? extends V> var1, ConcurrentMap<K, Object> var2) {
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      if (var2 == null) {
         $$$reportNull$$$0(15);
      }

      return new MapBasedMemoizedFunctionToNotNull(this, var2, var1);
   }

   public <K, V> MemoizedFunctionToNullable<K, V> createMemoizedFunctionWithNullableValues(Function1<? super K, ? extends V> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      MemoizedFunctionToNullable var2 = this.createMemoizedFunctionWithNullableValues(var1, createConcurrentHashMap());
      if (var2 == null) {
         $$$reportNull$$$0(20);
      }

      return var2;
   }

   public <K, V> MemoizedFunctionToNullable<K, V> createMemoizedFunctionWithNullableValues(Function1<? super K, ? extends V> var1, ConcurrentMap<K, Object> var2) {
      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      if (var2 == null) {
         $$$reportNull$$$0(22);
      }

      return new MapBasedMemoizedFunction(this, var2, var1);
   }

   public <T> NullableLazyValue<T> createNullableLazyValue(Function0<? extends T> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(30);
      }

      return new LockBasedLazyValue(this, var1);
   }

   public <T> NotNullLazyValue<T> createRecursionTolerantLazyValue(Function0<? extends T> var1, T var2) {
      if (var1 == null) {
         $$$reportNull$$$0(26);
      }

      if (var2 == null) {
         $$$reportNull$$$0(27);
      }

      return new LockBasedNotNullLazyValue<T>(this, this, var1, var2) {
         final LockBasedStorageManager this$0;
         final Object val$onRecursiveCall;

         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"));
         }

         {
            this.this$0 = var1;
            this.val$onRecursiveCall = var4;
         }

         protected RecursionDetectedResult<T> recursionDetected(boolean var1) {
            RecursionDetectedResult var2 = LockBasedStorageManager.RecursionDetectedResult.value(this.val$onRecursiveCall);
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            return var2;
         }
      };
   }

   protected <K, V> RecursionDetectedResult<V> recursionDetectedDefault(String var1, K var2) {
      if (var1 == null) {
         $$$reportNull$$$0(35);
      }

      StringBuilder var3 = new StringBuilder();
      var3.append("Recursion detected ");
      var3.append(var1);
      if (var2 == null) {
         var1 = "";
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("on input: ");
         var4.append(var2);
         var1 = var4.toString();
      }

      var3.append(var1);
      var3.append(" under ");
      var3.append(this);
      throw (AssertionError)sanitizeStackTrace(new AssertionError(var3.toString()));
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getSimpleName());
      var1.append("@");
      var1.append(Integer.toHexString(this.hashCode()));
      var1.append(" (");
      var1.append(this.debugText);
      var1.append(")");
      return var1.toString();
   }

   private static class CacheWithNotNullValuesBasedOnMemoizedFunction<K, V> extends CacheWithNullableValuesBasedOnMemoizedFunction<K, V> implements CacheWithNotNullValues<K, V> {
      static final boolean $assertionsDisabled = false;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         if (var0 != 3) {
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         } else {
            var2 = "@NotNull method %s.%s must not return null";
         }

         byte var1;
         if (var0 != 3) {
            var1 = 3;
         } else {
            var1 = 2;
         }

         Object[] var3 = new Object[var1];
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  var3[0] = "storageManager";
               } else {
                  var3[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
               }
            } else {
               var3[0] = "computation";
            }
         } else {
            var3[0] = "map";
         }

         if (var0 != 3) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
         } else {
            var3[1] = "computeIfAbsent";
         }

         if (var0 != 2) {
            if (var0 != 3) {
               var3[2] = "<init>";
            }
         } else {
            var3[2] = "computeIfAbsent";
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 3) {
            var4 = new IllegalArgumentException(var2);
         } else {
            var4 = new IllegalStateException(var2);
         }

         throw var4;
      }

      private CacheWithNotNullValuesBasedOnMemoizedFunction(LockBasedStorageManager var1, ConcurrentMap<KeyWithComputation<K, V>, Object> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super(var1, var2, null);
      }

      // $FF: synthetic method
      CacheWithNotNullValuesBasedOnMemoizedFunction(LockBasedStorageManager var1, ConcurrentMap var2, Object var3) {
         this(var1, var2);
      }

      public V computeIfAbsent(K var1, Function0<? extends V> var2) {
         if (var2 == null) {
            $$$reportNull$$$0(2);
         }

         var1 = super.computeIfAbsent(var1, var2);
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         return var1;
      }
   }

   private static class CacheWithNullableValuesBasedOnMemoizedFunction<K, V> extends MapBasedMemoizedFunction<KeyWithComputation<K, V>, V> implements CacheWithNullableValues<K, V> {
      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         Object[] var1 = new Object[3];
         if (var0 != 1) {
            if (var0 != 2) {
               var1[0] = "storageManager";
            } else {
               var1[0] = "computation";
            }
         } else {
            var1[0] = "map";
         }

         var1[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
         if (var0 != 2) {
            var1[2] = "<init>";
         } else {
            var1[2] = "computeIfAbsent";
         }

         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
      }

      private CacheWithNullableValuesBasedOnMemoizedFunction(LockBasedStorageManager var1, ConcurrentMap<KeyWithComputation<K, V>, Object> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super(var1, var2, new Function1<KeyWithComputation<K, V>, V>() {
            public V invoke(KeyWithComputation<K, V> var1) {
               return var1.computation.invoke();
            }
         });
      }

      // $FF: synthetic method
      CacheWithNullableValuesBasedOnMemoizedFunction(LockBasedStorageManager var1, ConcurrentMap var2, Object var3) {
         this(var1, var2);
      }

      public V computeIfAbsent(K var1, Function0<? extends V> var2) {
         if (var2 == null) {
            $$$reportNull$$$0(2);
         }

         return this.invoke(new KeyWithComputation(var1, var2));
      }
   }

   public interface ExceptionHandlingStrategy {
      ExceptionHandlingStrategy THROW = new ExceptionHandlingStrategy() {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
         }

         public RuntimeException handleException(Throwable var1) {
            if (var1 == null) {
               $$$reportNull$$$0(0);
            }

            throw ExceptionUtilsKt.rethrow(var1);
         }
      };

      RuntimeException handleException(Throwable var1);
   }

   private static class KeyWithComputation<K, V> {
      private final Function0<? extends V> computation;
      private final K key;

      public KeyWithComputation(K var1, Function0<? extends V> var2) {
         this.key = var1;
         this.computation = var2;
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            KeyWithComputation var2 = (KeyWithComputation)var1;
            return this.key.equals(var2.key);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.key.hashCode();
      }
   }

   private static class LockBasedLazyValue<T> implements NullableLazyValue<T> {
      private final Function0<? extends T> computable;
      private final LockBasedStorageManager storageManager;
      private volatile Object value;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         if (var0 != 2 && var0 != 3) {
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         } else {
            var2 = "@NotNull method %s.%s must not return null";
         }

         byte var1;
         if (var0 != 2 && var0 != 3) {
            var1 = 3;
         } else {
            var1 = 2;
         }

         Object[] var3 = new Object[var1];
         if (var0 != 1) {
            if (var0 != 2 && var0 != 3) {
               var3[0] = "storageManager";
            } else {
               var3[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            }
         } else {
            var3[0] = "computable";
         }

         if (var0 != 2) {
            if (var0 != 3) {
               var3[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
               var3[1] = "renderDebugInformation";
            }
         } else {
            var3[1] = "recursionDetected";
         }

         if (var0 != 2 && var0 != 3) {
            var3[2] = "<init>";
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 2 && var0 != 3) {
            var4 = new IllegalArgumentException(var2);
         } else {
            var4 = new IllegalStateException(var2);
         }

         throw var4;
      }

      public LockBasedLazyValue(LockBasedStorageManager var1, Function0<? extends T> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super();
         this.value = LockBasedStorageManager.NotValue.NOT_COMPUTED;
         this.storageManager = var1;
         this.computable = var2;
      }

      public T invoke() {
         Object var1 = this.value;
         if (!(var1 instanceof NotValue)) {
            return WrappedValues.unescapeThrowable(var1);
         } else {
            this.storageManager.lock.lock();

            label716: {
               Throwable var76;
               Throwable var10000;
               label722: {
                  boolean var10001;
                  try {
                     var1 = this.value;
                     if (!(var1 instanceof NotValue)) {
                        var1 = WrappedValues.unescapeThrowable(var1);
                        break label716;
                     }
                  } catch (Throwable var74) {
                     var10000 = var74;
                     var10001 = false;
                     break label722;
                  }

                  try {
                     if (var1 == LockBasedStorageManager.NotValue.COMPUTING) {
                        this.value = LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED;
                        RecursionDetectedResult var2 = this.recursionDetected(true);
                        if (!var2.isFallThrough()) {
                           var1 = var2.getValue();
                           break label716;
                        }
                     }
                  } catch (Throwable var73) {
                     var10000 = var73;
                     var10001 = false;
                     break label722;
                  }

                  try {
                     if (var1 == LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED) {
                        RecursionDetectedResult var75 = this.recursionDetected(false);
                        if (!var75.isFallThrough()) {
                           var1 = var75.getValue();
                           break label716;
                        }
                     }
                  } catch (Throwable var72) {
                     var10000 = var72;
                     var10001 = false;
                     break label722;
                  }

                  try {
                     this.value = LockBasedStorageManager.NotValue.COMPUTING;
                  } catch (Throwable var71) {
                     var10000 = var71;
                     var10001 = false;
                     break label722;
                  }

                  try {
                     var1 = this.computable.invoke();
                     this.postCompute(var1);
                     this.value = var1;
                     break label716;
                  } catch (Throwable var70) {
                     label723: {
                        var76 = var70;

                        label696: {
                           try {
                              if (ExceptionUtilsKt.isProcessCanceledException(var76)) {
                                 break label696;
                              }

                              if (this.value == LockBasedStorageManager.NotValue.COMPUTING) {
                                 this.value = WrappedValues.escapeThrowable(var76);
                              }
                           } catch (Throwable var69) {
                              var10000 = var69;
                              var10001 = false;
                              break label723;
                           }

                           try {
                              throw this.storageManager.exceptionHandlingStrategy.handleException(var76);
                           } catch (Throwable var68) {
                              var10000 = var68;
                              var10001 = false;
                              break label723;
                           }
                        }

                        label688:
                        try {
                           this.value = LockBasedStorageManager.NotValue.NOT_COMPUTED;
                           throw (RuntimeException)var76;
                        } catch (Throwable var67) {
                           var10000 = var67;
                           var10001 = false;
                           break label688;
                        }
                     }
                  }
               }

               var76 = var10000;
               this.storageManager.lock.unlock();
               throw var76;
            }

            this.storageManager.lock.unlock();
            return var1;
         }
      }

      public boolean isComputed() {
         boolean var1;
         if (this.value != LockBasedStorageManager.NotValue.NOT_COMPUTED && this.value != LockBasedStorageManager.NotValue.COMPUTING) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      protected void postCompute(T var1) {
      }

      protected RecursionDetectedResult<T> recursionDetected(boolean var1) {
         RecursionDetectedResult var2 = this.storageManager.recursionDetectedDefault("in a lazy value", (Object)null);
         if (var2 == null) {
            $$$reportNull$$$0(2);
         }

         return var2;
      }
   }

   private abstract static class LockBasedLazyValueWithPostCompute<T> extends LockBasedLazyValue<T> {
      private volatile SingleThreadValue<T> valuePostCompute;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         Object[] var1 = new Object[3];
         if (var0 != 1) {
            var1[0] = "storageManager";
         } else {
            var1[0] = "computable";
         }

         var1[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
         var1[2] = "<init>";
         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
      }

      public LockBasedLazyValueWithPostCompute(LockBasedStorageManager var1, Function0<? extends T> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super(var1, var2);
         this.valuePostCompute = null;
      }

      protected abstract void doPostCompute(T var1);

      public T invoke() {
         SingleThreadValue var1 = this.valuePostCompute;
         return var1 != null && var1.hasValue() ? var1.getValue() : super.invoke();
      }

      protected final void postCompute(T var1) {
         this.valuePostCompute = new SingleThreadValue(var1);

         try {
            this.doPostCompute(var1);
         } finally {
            this.valuePostCompute = null;
         }

      }
   }

   private static class LockBasedNotNullLazyValue<T> extends LockBasedLazyValue<T> implements NotNullLazyValue<T> {
      static final boolean $assertionsDisabled = false;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         if (var0 != 2) {
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         } else {
            var2 = "@NotNull method %s.%s must not return null";
         }

         byte var1;
         if (var0 != 2) {
            var1 = 3;
         } else {
            var1 = 2;
         }

         Object[] var3 = new Object[var1];
         if (var0 != 1) {
            if (var0 != 2) {
               var3[0] = "storageManager";
            } else {
               var3[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
         } else {
            var3[0] = "computable";
         }

         if (var0 != 2) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
         } else {
            var3[1] = "invoke";
         }

         if (var0 != 2) {
            var3[2] = "<init>";
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 2) {
            var4 = new IllegalArgumentException(var2);
         } else {
            var4 = new IllegalStateException(var2);
         }

         throw var4;
      }

      public LockBasedNotNullLazyValue(LockBasedStorageManager var1, Function0<? extends T> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super(var1, var2);
      }

      public T invoke() {
         Object var1 = super.invoke();
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         return var1;
      }
   }

   private abstract static class LockBasedNotNullLazyValueWithPostCompute<T> extends LockBasedLazyValueWithPostCompute<T> implements NotNullLazyValue<T> {
      static final boolean $assertionsDisabled = false;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         if (var0 != 2) {
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         } else {
            var2 = "@NotNull method %s.%s must not return null";
         }

         byte var1;
         if (var0 != 2) {
            var1 = 3;
         } else {
            var1 = 2;
         }

         Object[] var3 = new Object[var1];
         if (var0 != 1) {
            if (var0 != 2) {
               var3[0] = "storageManager";
            } else {
               var3[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
         } else {
            var3[0] = "computable";
         }

         if (var0 != 2) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
         } else {
            var3[1] = "invoke";
         }

         if (var0 != 2) {
            var3[2] = "<init>";
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 2) {
            var4 = new IllegalArgumentException(var2);
         } else {
            var4 = new IllegalStateException(var2);
         }

         throw var4;
      }

      public LockBasedNotNullLazyValueWithPostCompute(LockBasedStorageManager var1, Function0<? extends T> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super(var1, var2);
      }

      public T invoke() {
         Object var1 = super.invoke();
         if (var1 == null) {
            $$$reportNull$$$0(2);
         }

         return var1;
      }
   }

   private static class MapBasedMemoizedFunction<K, V> implements MemoizedFunctionToNullable<K, V> {
      private final ConcurrentMap<K, Object> cache;
      private final Function1<? super K, ? extends V> compute;
      private final LockBasedStorageManager storageManager;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         if (var0 != 3 && var0 != 4) {
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         } else {
            var2 = "@NotNull method %s.%s must not return null";
         }

         byte var1;
         if (var0 != 3 && var0 != 4) {
            var1 = 3;
         } else {
            var1 = 2;
         }

         Object[] var3 = new Object[var1];
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3 && var0 != 4) {
                  var3[0] = "storageManager";
               } else {
                  var3[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
               }
            } else {
               var3[0] = "compute";
            }
         } else {
            var3[0] = "map";
         }

         if (var0 != 3) {
            if (var0 != 4) {
               var3[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
               var3[1] = "raceCondition";
            }
         } else {
            var3[1] = "recursionDetected";
         }

         if (var0 != 3 && var0 != 4) {
            var3[2] = "<init>";
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 3 && var0 != 4) {
            var4 = new IllegalArgumentException(var2);
         } else {
            var4 = new IllegalStateException(var2);
         }

         throw var4;
      }

      public MapBasedMemoizedFunction(LockBasedStorageManager var1, ConcurrentMap<K, Object> var2, Function1<? super K, ? extends V> var3) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         if (var3 == null) {
            $$$reportNull$$$0(2);
         }

         super();
         this.storageManager = var1;
         this.cache = var2;
         this.compute = var3;
      }

      private AssertionError raceCondition(K var1, Object var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Race condition detected on input ");
         var3.append(var1);
         var3.append(". Old value is ");
         var3.append(var2);
         var3.append(" under ");
         var3.append(this.storageManager);
         AssertionError var4 = (AssertionError)LockBasedStorageManager.sanitizeStackTrace(new AssertionError(var3.toString()));
         if (var4 == null) {
            $$$reportNull$$$0(4);
         }

         return var4;
      }

      protected LockBasedStorageManager getStorageManager() {
         return this.storageManager;
      }

      public V invoke(K var1) {
         Object var2 = this.cache.get(var1);
         if (var2 != null && var2 != LockBasedStorageManager.NotValue.COMPUTING) {
            return WrappedValues.unescapeExceptionOrNull(var2);
         } else {
            this.storageManager.lock.lock();

            label2333: {
               Throwable var10000;
               label2339: {
                  Object var3;
                  boolean var10001;
                  try {
                     var3 = this.cache.get(var1);
                  } catch (Throwable var270) {
                     var10000 = var270;
                     var10001 = false;
                     break label2339;
                  }

                  var2 = var3;

                  RecursionDetectedResult var280;
                  label2330: {
                     try {
                        if (var3 != LockBasedStorageManager.NotValue.COMPUTING) {
                           break label2330;
                        }

                        var2 = LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED;
                        var280 = this.recursionDetected(var1, true);
                     } catch (Throwable var278) {
                        var10000 = var278;
                        var10001 = false;
                        break label2339;
                     }

                     try {
                        if (!var280.isFallThrough()) {
                           var1 = var280.getValue();
                           break label2333;
                        }
                     } catch (Throwable var269) {
                        var10000 = var269;
                        var10001 = false;
                        break label2339;
                     }
                  }

                  try {
                     if (var2 == LockBasedStorageManager.NotValue.RECURSION_WAS_DETECTED) {
                        var280 = this.recursionDetected(var1, false);
                        if (!var280.isFallThrough()) {
                           var1 = var280.getValue();
                           break label2333;
                        }
                     }
                  } catch (Throwable var268) {
                     var10000 = var268;
                     var10001 = false;
                     break label2339;
                  }

                  if (var2 != null) {
                     label2279:
                     try {
                        var1 = WrappedValues.unescapeExceptionOrNull(var2);
                        break label2333;
                     } catch (Throwable var267) {
                        var10000 = var267;
                        var10001 = false;
                        break label2279;
                     }
                  } else {
                     label2341: {
                        var3 = null;
                        AssertionError var281 = (AssertionError)var3;

                        label2340: {
                           try {
                              this.cache.put(var1, LockBasedStorageManager.NotValue.COMPUTING);
                           } catch (Throwable var277) {
                              var10000 = var277;
                              var10001 = false;
                              break label2340;
                           }

                           var281 = (AssertionError)var3;

                           Object var5;
                           try {
                              var5 = this.compute.invoke(var1);
                           } catch (Throwable var276) {
                              var10000 = var276;
                              var10001 = false;
                              break label2340;
                           }

                           var281 = (AssertionError)var3;

                           Object var4;
                           try {
                              var4 = this.cache.put(var1, WrappedValues.escapeNull(var5));
                           } catch (Throwable var275) {
                              var10000 = var275;
                              var10001 = false;
                              break label2340;
                           }

                           var281 = (AssertionError)var3;

                           NotValue var6;
                           try {
                              var6 = LockBasedStorageManager.NotValue.COMPUTING;
                           } catch (Throwable var274) {
                              var10000 = var274;
                              var10001 = false;
                              break label2340;
                           }

                           if (var4 == var6) {
                              this.storageManager.lock.unlock();
                              return var5;
                           }

                           var281 = (AssertionError)var3;

                           AssertionError var282;
                           try {
                              var282 = this.raceCondition(var1, var4);
                           } catch (Throwable var273) {
                              var10000 = var273;
                              var10001 = false;
                              break label2340;
                           }

                           var281 = var282;

                           label2272:
                           try {
                              throw var282;
                           } catch (Throwable var266) {
                              var10000 = var266;
                              var10001 = false;
                              break label2272;
                           }
                        }

                        Throwable var283 = var10000;

                        label2297: {
                           try {
                              if (!ExceptionUtilsKt.isProcessCanceledException(var283)) {
                                 break label2297;
                              }
                           } catch (Throwable var272) {
                              var10000 = var272;
                              var10001 = false;
                              break label2341;
                           }

                           try {
                              this.cache.remove(var1);
                              throw (RuntimeException)var283;
                           } catch (Throwable var265) {
                              var10000 = var265;
                              var10001 = false;
                              break label2341;
                           }
                        }

                        if (var283 == var281) {
                           label2268:
                           try {
                              throw this.storageManager.exceptionHandlingStrategy.handleException(var283);
                           } catch (Throwable var264) {
                              var10000 = var264;
                              var10001 = false;
                              break label2268;
                           }
                        } else {
                           label2342: {
                              try {
                                 var2 = this.cache.put(var1, WrappedValues.escapeThrowable(var283));
                                 if (var2 != LockBasedStorageManager.NotValue.COMPUTING) {
                                    throw this.raceCondition(var1, var2);
                                 }
                              } catch (Throwable var271) {
                                 var10000 = var271;
                                 var10001 = false;
                                 break label2342;
                              }

                              label2266:
                              try {
                                 throw this.storageManager.exceptionHandlingStrategy.handleException(var283);
                              } catch (Throwable var263) {
                                 var10000 = var263;
                                 var10001 = false;
                                 break label2266;
                              }
                           }
                        }
                     }
                  }
               }

               Throwable var279 = var10000;
               this.storageManager.lock.unlock();
               throw var279;
            }

            this.storageManager.lock.unlock();
            return var1;
         }
      }

      public boolean isComputed(K var1) {
         var1 = this.cache.get(var1);
         boolean var2;
         if (var1 != null && var1 != LockBasedStorageManager.NotValue.COMPUTING) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      protected RecursionDetectedResult<V> recursionDetected(K var1, boolean var2) {
         RecursionDetectedResult var3 = this.storageManager.recursionDetectedDefault("", var1);
         if (var3 == null) {
            $$$reportNull$$$0(3);
         }

         return var3;
      }
   }

   private static class MapBasedMemoizedFunctionToNotNull<K, V> extends MapBasedMemoizedFunction<K, V> implements MemoizedFunctionToNotNull<K, V> {
      static final boolean $assertionsDisabled = false;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         if (var0 != 3) {
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         } else {
            var2 = "@NotNull method %s.%s must not return null";
         }

         byte var1;
         if (var0 != 3) {
            var1 = 3;
         } else {
            var1 = 2;
         }

         Object[] var3 = new Object[var1];
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  var3[0] = "storageManager";
               } else {
                  var3[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
               }
            } else {
               var3[0] = "compute";
            }
         } else {
            var3[0] = "map";
         }

         if (var0 != 3) {
            var3[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
         } else {
            var3[1] = "invoke";
         }

         if (var0 != 3) {
            var3[2] = "<init>";
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 3) {
            var4 = new IllegalArgumentException(var2);
         } else {
            var4 = new IllegalStateException(var2);
         }

         throw var4;
      }

      public MapBasedMemoizedFunctionToNotNull(LockBasedStorageManager var1, ConcurrentMap<K, Object> var2, Function1<? super K, ? extends V> var3) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         if (var3 == null) {
            $$$reportNull$$$0(2);
         }

         super(var1, var2, var3);
      }

      public V invoke(K var1) {
         var1 = super.invoke(var1);
         if (var1 == null) {
            $$$reportNull$$$0(3);
         }

         return var1;
      }
   }

   private static enum NotValue {
      private static final NotValue[] $VALUES;
      COMPUTING,
      NOT_COMPUTED,
      RECURSION_WAS_DETECTED;

      static {
         NotValue var0 = new NotValue("NOT_COMPUTED", 0);
         NOT_COMPUTED = var0;
         NotValue var2 = new NotValue("COMPUTING", 1);
         COMPUTING = var2;
         NotValue var1 = new NotValue("RECURSION_WAS_DETECTED", 2);
         RECURSION_WAS_DETECTED = var1;
         $VALUES = new NotValue[]{var0, var2, var1};
      }
   }

   private static class RecursionDetectedResult<T> {
      static final boolean $assertionsDisabled = false;
      private final boolean fallThrough;
      private final T value;

      private RecursionDetectedResult(T var1, boolean var2) {
         this.value = var1;
         this.fallThrough = var2;
      }

      public static <T> RecursionDetectedResult<T> fallThrough() {
         return new RecursionDetectedResult((Object)null, true);
      }

      public static <T> RecursionDetectedResult<T> value(T var0) {
         return new RecursionDetectedResult(var0, false);
      }

      public T getValue() {
         return this.value;
      }

      public boolean isFallThrough() {
         return this.fallThrough;
      }

      public String toString() {
         String var1;
         if (this.isFallThrough()) {
            var1 = "FALL_THROUGH";
         } else {
            var1 = String.valueOf(this.value);
         }

         return var1;
      }
   }
}
