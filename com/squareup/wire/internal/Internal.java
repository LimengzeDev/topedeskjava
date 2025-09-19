package com.squareup.wire.internal;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"com/squareup/wire/internal/Internal__InternalJvmKt", "com/squareup/wire/internal/Internal__InternalKt"},
   k = 4,
   mv = {1, 4, 0}
)
public final class Internal {
   public static final <T> List<T> _redactElements/* $FF was: -redactElements*/(List<? extends T> var0, ProtoAdapter<T> var1) {
      return Internal__InternalKt.-redactElements(var0, var1);
   }

   public static final <K, V> Map<K, V> _redactElements/* $FF was: -redactElements*/(Map<K, ? extends V> var0, ProtoAdapter<V> var1) {
      return Internal__InternalKt.-redactElements(var0, var1);
   }

   public static final void checkElementsNotNull(List<?> var0) {
      Internal__InternalKt.checkElementsNotNull(var0);
   }

   public static final void checkElementsNotNull(Map<?, ?> var0) {
      Internal__InternalKt.checkElementsNotNull(var0);
   }

   @Deprecated(
      message = "Please regenerate code using wire-compiler version 3.0.0 or higher.",
      replaceWith = @ReplaceWith(
   expression = "com.squareup.internal.Internal.copyOf(list)",
   imports = {}
)
   )
   public static final <T> List<T> copyOf(String var0, List<? extends T> var1) {
      return Internal__InternalKt.copyOf(var0, var1);
   }

   public static final <T> List<T> copyOf(List<? extends T> var0) {
      return Internal__InternalKt.copyOf(var0);
   }

   @Deprecated(
      message = "Please regenerate code using wire-compiler version 3.0.0 or higher.",
      replaceWith = @ReplaceWith(
   expression = "com.squareup.internal.Internal.copyOf(map)",
   imports = {}
)
   )
   public static final <K, V> Map<K, V> copyOf(String var0, Map<K, ? extends V> var1) {
      return Internal__InternalKt.copyOf(var0, var1);
   }

   public static final <K, V> Map<K, V> copyOf(Map<K, ? extends V> var0) {
      return Internal__InternalKt.copyOf(var0);
   }

   public static final int countNonNull(Object var0, Object var1) {
      return Internal__InternalKt.countNonNull(var0, var1);
   }

   public static final int countNonNull(Object var0, Object var1, Object var2) {
      return Internal__InternalKt.countNonNull(var0, var1, var2);
   }

   public static final int countNonNull(Object var0, Object var1, Object var2, Object var3, Object... var4) {
      return Internal__InternalKt.countNonNull(var0, var1, var2, var3, var4);
   }

   public static final boolean equals(Object var0, Object var1) {
      return Internal__InternalKt.equals(var0, var1);
   }

   public static final <E extends WireEnum> E getIdentityOrNull(Class<E> var0) {
      return Internal__InternalJvmKt.getIdentityOrNull(var0);
   }

   public static final <T> List<T> immutableCopyOf(String var0, List<? extends T> var1) {
      return Internal__InternalKt.immutableCopyOf(var0, var1);
   }

   public static final <K, V> Map<K, V> immutableCopyOf(String var0, Map<K, ? extends V> var1) {
      return Internal__InternalKt.immutableCopyOf(var0, var1);
   }

   public static final <K, V> Map<K, V> immutableCopyOfMapWithStructValues(String var0, Map<K, ? extends V> var1) {
      return Internal__InternalKt.immutableCopyOfMapWithStructValues(var0, var1);
   }

   public static final <T> T immutableCopyOfStruct(String var0, T var1) {
      return Internal__InternalKt.immutableCopyOfStruct(var0, var1);
   }

   public static final IllegalStateException missingRequiredFields(Object... var0) {
      return Internal__InternalKt.missingRequiredFields(var0);
   }

   public static final <T> List<T> newMutableList() {
      return Internal__InternalKt.newMutableList();
   }

   public static final <K, V> Map<K, V> newMutableMap() {
      return Internal__InternalKt.newMutableMap();
   }

   public static final <T> void redactElements(List<T> var0, ProtoAdapter<T> var1) {
      Internal__InternalJvmKt.redactElements(var0, var1);
   }

   public static final <T> void redactElements(Map<?, T> var0, ProtoAdapter<T> var1) {
      Internal__InternalJvmKt.redactElements(var0, var1);
   }

   public static final String sanitize(String var0) {
      return Internal__InternalKt.sanitize(var0);
   }

   public static final String sanitize(List<String> var0) {
      return Internal__InternalKt.sanitize(var0);
   }
}
