package com.google.android.gms.common.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;

public final class Preconditions {
   private Preconditions() {
      throw new AssertionError("Uninstantiable");
   }

   public static void checkArgument(boolean var0) {
      if (!var0) {
         throw new IllegalArgumentException();
      }
   }

   public static void checkArgument(boolean var0, Object var1) {
      if (!var0) {
         throw new IllegalArgumentException(String.valueOf(var1));
      }
   }

   public static void checkArgument(boolean var0, String var1, Object... var2) {
      if (!var0) {
         throw new IllegalArgumentException(String.format(var1, var2));
      }
   }

   public static void checkHandlerThread(Handler var0) {
      checkHandlerThread(var0, "Must be called on the handler thread");
   }

   public static void checkHandlerThread(Handler var0, String var1) {
      if (Looper.myLooper() != var0.getLooper()) {
         throw new IllegalStateException(var1);
      }
   }

   public static void checkMainThread(String var0) {
      if (!com.google.android.gms.common.util.zzc.isMainThread()) {
         throw new IllegalStateException(var0);
      }
   }

   public static String checkNotEmpty(String var0) {
      if (!TextUtils.isEmpty(var0)) {
         return var0;
      } else {
         throw new IllegalArgumentException("Given String is empty or null");
      }
   }

   public static String checkNotEmpty(String var0, Object var1) {
      if (!TextUtils.isEmpty(var0)) {
         return var0;
      } else {
         throw new IllegalArgumentException(String.valueOf(var1));
      }
   }

   public static void checkNotMainThread() {
      checkNotMainThread("Must not be called on the main application thread");
   }

   public static void checkNotMainThread(String var0) {
      if (com.google.android.gms.common.util.zzc.isMainThread()) {
         throw new IllegalStateException(var0);
      }
   }

   public static <T> T checkNotNull(T var0) {
      java.util.Objects.requireNonNull(var0, "null reference");
      return var0;
   }

   public static <T> T checkNotNull(T var0, Object var1) {
      if (var0 != null) {
         return var0;
      } else {
         throw new NullPointerException(String.valueOf(var1));
      }
   }

   public static int checkNotZero(int var0) {
      if (var0 != 0) {
         return var0;
      } else {
         throw new IllegalArgumentException("Given Integer is zero");
      }
   }

   public static int checkNotZero(int var0, Object var1) {
      if (var0 != 0) {
         return var0;
      } else {
         throw new IllegalArgumentException(String.valueOf(var1));
      }
   }

   public static long checkNotZero(long var0) {
      if (var0 != 0L) {
         return var0;
      } else {
         throw new IllegalArgumentException("Given Long is zero");
      }
   }

   public static long checkNotZero(long var0, Object var2) {
      if (var0 != 0L) {
         return var0;
      } else {
         throw new IllegalArgumentException(String.valueOf(var2));
      }
   }

   public static void checkState(boolean var0) {
      if (!var0) {
         throw new IllegalStateException();
      }
   }

   public static void checkState(boolean var0, Object var1) {
      if (!var0) {
         throw new IllegalStateException(String.valueOf(var1));
      }
   }

   public static void checkState(boolean var0, String var1, Object... var2) {
      if (!var0) {
         throw new IllegalStateException(String.format(var1, var2));
      }
   }
}
