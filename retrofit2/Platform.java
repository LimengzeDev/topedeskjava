package retrofit2;

import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

class Platform {
   private static final Platform PLATFORM = findPlatform();

   private static Platform findPlatform() {
      try {
         Class.forName("android.os.Build");
         if (VERSION.SDK_INT != 0) {
            Android var3 = new Android();
            return var3;
         }
      } catch (ClassNotFoundException var2) {
      }

      try {
         Class.forName("java.util.Optional");
         Java8 var0 = new Java8();
         return var0;
      } catch (ClassNotFoundException var1) {
         return new Platform();
      }
   }

   static Platform get() {
      return PLATFORM;
   }

   List<? extends CallAdapter.Factory> defaultCallAdapterFactories(@Nullable Executor var1) {
      return Collections.singletonList(new DefaultCallAdapterFactory(var1));
   }

   int defaultCallAdapterFactoriesSize() {
      return 1;
   }

   @Nullable
   Executor defaultCallbackExecutor() {
      return null;
   }

   List<? extends Converter.Factory> defaultConverterFactories() {
      return Collections.emptyList();
   }

   int defaultConverterFactoriesSize() {
      return 0;
   }

   @Nullable
   Object invokeDefaultMethod(Method var1, Class<?> var2, Object var3, @Nullable Object... var4) throws Throwable {
      throw new UnsupportedOperationException();
   }

   boolean isDefaultMethod(Method var1) {
      return false;
   }

   static class Android extends Platform {
      List<? extends CallAdapter.Factory> defaultCallAdapterFactories(@Nullable Executor var1) {
         if (var1 != null) {
            DefaultCallAdapterFactory var2 = new DefaultCallAdapterFactory(var1);
            List var3;
            if (VERSION.SDK_INT >= 24) {
               var3 = Arrays.asList(CompletableFutureCallAdapterFactory.INSTANCE, var2);
            } else {
               var3 = Collections.singletonList(var2);
            }

            return var3;
         } else {
            throw new AssertionError();
         }
      }

      int defaultCallAdapterFactoriesSize() {
         byte var1;
         if (VERSION.SDK_INT >= 24) {
            var1 = 2;
         } else {
            var1 = 1;
         }

         return var1;
      }

      public Executor defaultCallbackExecutor() {
         return new MainThreadExecutor();
      }

      List<? extends Converter.Factory> defaultConverterFactories() {
         List var1;
         if (VERSION.SDK_INT >= 24) {
            var1 = Collections.singletonList(OptionalConverterFactory.INSTANCE);
         } else {
            var1 = Collections.emptyList();
         }

         return var1;
      }

      int defaultConverterFactoriesSize() {
         byte var1;
         if (VERSION.SDK_INT >= 24) {
            var1 = 1;
         } else {
            var1 = 0;
         }

         return var1;
      }

      boolean isDefaultMethod(Method var1) {
         return VERSION.SDK_INT < 24 ? false : var1.isDefault();
      }

      static class MainThreadExecutor implements Executor {
         private final Handler handler = new Handler(Looper.getMainLooper());

         public void execute(Runnable var1) {
            this.handler.post(var1);
         }
      }
   }

   static class Java8 extends Platform {
      List<? extends CallAdapter.Factory> defaultCallAdapterFactories(@Nullable Executor var1) {
         ArrayList var2 = new ArrayList(2);
         var2.add(CompletableFutureCallAdapterFactory.INSTANCE);
         var2.add(new DefaultCallAdapterFactory(var1));
         return Collections.unmodifiableList(var2);
      }

      int defaultCallAdapterFactoriesSize() {
         return 2;
      }

      List<? extends Converter.Factory> defaultConverterFactories() {
         return Collections.singletonList(OptionalConverterFactory.INSTANCE);
      }

      int defaultConverterFactoriesSize() {
         return 1;
      }

      Object invokeDefaultMethod(Method var1, Class<?> var2, Object var3, @Nullable Object... var4) throws Throwable {
         Constructor var5 = MethodHandles.Lookup.class.getDeclaredConstructor(Class.class, Integer.TYPE);
         var5.setAccessible(true);
         return ((MethodHandles.Lookup)var5.newInstance(var2, -1)).unreflectSpecial(var1, var2).bindTo(var3).invokeWithArguments(var4);
      }

      boolean isDefaultMethod(Method var1) {
         return var1.isDefault();
      }
   }
}
