package com.bumptech.glide.integration.okhttp3.dns;

import android.app.Application;
import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

public class GlideContextHelper {
   public static Application application = getApplicationBySelf();

   public static void doSomething(Runnable var0) {
      var0.run();
   }

   private static Application getApplicationBySelf() {
      if (application == null) {
         Object var0;
         try {
            Class var1 = Class.forName("android.app.ActivityThread");
            Field var9 = var1.getDeclaredField("mInitialApplication");
            Object var8 = var1.getMethod("currentActivityThread").invoke((Object)null);
            var9.setAccessible(true);
            application = (Application)var9.get(var8);
            return application;
         } catch (ClassNotFoundException var2) {
            var0 = var2;
         } catch (NoSuchFieldException var3) {
            var0 = var3;
         } catch (IllegalAccessException var4) {
            var0 = var4;
         } catch (IllegalArgumentException var5) {
            var0 = var5;
         } catch (NoSuchMethodException var6) {
            var0 = var6;
         } catch (InvocationTargetException var7) {
            var0 = var7;
         }

         ((Exception)var0).printStackTrace();
      }

      return application;
   }

   public static <T> T notnullTo(CharSequence var0, Supplier<T> var1) {
      if (!TextUtils.isEmpty(var0)) {
         return var1.get();
      } else {
         throw new IllegalArgumentException("CharSequence is null or empty");
      }
   }

   public static <T> T nullTo(T var0, Supplier<T> var1) {
      Object var2 = var0;
      if (var0 == null) {
         var2 = var1.get();
      }

      return var2;
   }

   public static <T> T todo(T var0, Supplier<T> var1, Supplier<T> var2) {
      return var0 == null ? var1.get() : var2.get();
   }

   public interface Supplier<T> {
      T get();
   }
}
