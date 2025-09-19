package com.squareup.wire.internal;

import com.squareup.wire.ProtoAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

// $FF: synthetic class
@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n\u001a\u0016\u0010\u0007\u001a\u00020\b2\u000e\u0010\u000b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\f\u001a,\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u000e\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0010\u001a\u00020\u00012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u0002H\u000f\u0018\u00010\nH\u0007\u001a>\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u0011\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u00132\u0006\u0010\u0010\u001a\u00020\u00012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u0013\u0018\u00010\fH\u0007\u001a \u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u000e\"\u0004\b\u0000\u0010\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000f0\n\u001a2\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u0011\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u00132\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\f\u001a\u001a\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u001a$\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u001aK\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0016\u0010\u001a\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u001b\"\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u001c\u001a\u001a\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u001a(\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u000f0\n\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0010\u001a\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000f0\n\u001a:\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\f\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u00132\u0006\u0010\u0010\u001a\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\f\u001a:\u0010 \u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\f\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u00132\u0006\u0010\u0010\u001a\u00020\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\f\u001a!\u0010!\u001a\u0002H\u000f\"\u0004\b\u0000\u0010\u000f2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\"\u001a\u0002H\u000f¢\u0006\u0002\u0010#\u001a'\u0010$\u001a\u00060%j\u0002`&2\u0016\u0010'\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00040\u001b\"\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010(\u001a\u0012\u0010)\u001a\b\u0012\u0004\u0012\u0002H\u000f0\u000e\"\u0004\b\u0000\u0010\u000f\u001a\u001e\u0010*\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\u0011\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u0013\u001a\u000e\u0010+\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u0001\u001a\u0014\u0010+\u001a\u00020\u00012\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00010\n\u001a1\u0010-\u001a\b\u0012\u0004\u0012\u0002H\u000f0\n\"\u0004\b\u0000\u0010\u000f*\b\u0012\u0004\u0012\u0002H\u000f0\n2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002H\u000f0/H\u0007¢\u0006\u0002\b0\u001aC\u0010-\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\f\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u0013*\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u00130\f2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002H\u00130/H\u0007¢\u0006\u0002\b0\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\" \u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003*\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u00061"},
   d2 = {"ESCAPED_CHARS", "", "typeName", "Lkotlin/reflect/KClass;", "", "getTypeName$Internal__InternalKt", "(Ljava/lang/Object;)Lkotlin/reflect/KClass;", "checkElementsNotNull", "", "list", "", "map", "", "copyOf", "", "T", "name", "", "K", "V", "countNonNull", "", "a", "b", "c", "d", "rest", "", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)I", "equals", "", "immutableCopyOf", "immutableCopyOfMapWithStructValues", "immutableCopyOfStruct", "value", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "missingRequiredFields", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "args", "([Ljava/lang/Object;)Ljava/lang/IllegalStateException;", "newMutableList", "newMutableMap", "sanitize", "values", "redactElements", "adapter", "Lcom/squareup/wire/ProtoAdapter;", "-redactElements", "wire-runtime"},
   k = 5,
   mv = {1, 4, 0},
   xs = "com/squareup/wire/internal/Internal"
)
final class Internal__InternalKt {
   private static final String ESCAPED_CHARS = ",[]{}\\";

   public static final <T> List<T> _redactElements/* $FF was: -redactElements*/(List<? extends T> var0, ProtoAdapter<T> var1) {
      Intrinsics.checkNotNullParameter(var0, "$this$redactElements");
      Intrinsics.checkNotNullParameter(var1, "adapter");
      Iterable var2 = (Iterable)var0;
      Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
      Iterator var4 = var2.iterator();

      while(var4.hasNext()) {
         var3.add(var1.redact(var4.next()));
      }

      return (List)var3;
   }

   public static final <K, V> Map<K, V> _redactElements/* $FF was: -redactElements*/(Map<K, ? extends V> var0, ProtoAdapter<V> var1) {
      Intrinsics.checkNotNullParameter(var0, "$this$redactElements");
      Intrinsics.checkNotNullParameter(var1, "adapter");
      Map var2 = (Map)(new LinkedHashMap(MapsKt.mapCapacity(var0.size())));
      Iterator var3 = ((Iterable)var0.entrySet()).iterator();

      while(var3.hasNext()) {
         Map.Entry var4 = (Map.Entry)var3.next();
         var2.put(var4.getKey(), var1.redact(var4.getValue()));
      }

      return var2;
   }

   public static final void checkElementsNotNull(List<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "list");
      int var2 = var0.size();

      for(int var1 = 0; var1 < var2; ++var1) {
         if (var0.get(var1) == null) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Element at index ");
            var3.append(var1);
            var3.append(" is null");
            throw (Throwable)(new NullPointerException(var3.toString()));
         }
      }

   }

   public static final void checkElementsNotNull(Map<?, ?> var0) {
      Intrinsics.checkNotNullParameter(var0, "map");
      Iterator var1 = var0.entrySet().iterator();

      Object var3;
      Object var5;
      do {
         if (!var1.hasNext()) {
            return;
         }

         Map.Entry var2 = (Map.Entry)var1.next();
         var3 = var2.getKey();
         var5 = var2.getValue();
         if (var3 == null) {
            throw (Throwable)(new NullPointerException("map.containsKey(null)"));
         }
      } while(var5 != null);

      StringBuilder var4 = new StringBuilder();
      var4.append("Value for key ");
      var4.append(var3);
      var4.append(" is null");
      throw (Throwable)(new NullPointerException(var4.toString()));
   }

   @Deprecated(
      message = "Please regenerate code using wire-compiler version 3.0.0 or higher.",
      replaceWith = @ReplaceWith(
   expression = "com.squareup.internal.Internal.copyOf(list)",
   imports = {}
)
   )
   public static final <T> List<T> copyOf(String var0, List<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var0, "name");
      Intrinsics.checkNotNull(var1);
      return Internal.copyOf(var1);
   }

   public static final <T> List<T> copyOf(List<? extends T> var0) {
      Intrinsics.checkNotNullParameter(var0, "list");
      if (var0 != CollectionsKt.emptyList() && !(var0 instanceof ImmutableList)) {
         var0 = (List)(new ArrayList((Collection)var0));
      } else {
         var0 = (List)(new MutableOnWriteList(var0));
      }

      return var0;
   }

   @Deprecated(
      message = "Please regenerate code using wire-compiler version 3.0.0 or higher.",
      replaceWith = @ReplaceWith(
   expression = "com.squareup.internal.Internal.copyOf(map)",
   imports = {}
)
   )
   public static final <K, V> Map<K, V> copyOf(String var0, Map<K, ? extends V> var1) {
      Intrinsics.checkNotNullParameter(var0, "name");
      Intrinsics.checkNotNull(var1);
      return Internal.copyOf(var1);
   }

   public static final <K, V> Map<K, V> copyOf(Map<K, ? extends V> var0) {
      Intrinsics.checkNotNullParameter(var0, "map");
      return (Map)(new LinkedHashMap(var0));
   }

   public static final int countNonNull(Object var0, Object var1) {
      byte var3 = 1;
      byte var2;
      if (var0 != null) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      if (var1 == null) {
         var3 = 0;
      }

      return var2 + var3;
   }

   public static final int countNonNull(Object var0, Object var1, Object var2) {
      byte var5 = 1;
      byte var3;
      if (var0 != null) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      byte var4;
      if (var1 != null) {
         var4 = 1;
      } else {
         var4 = 0;
      }

      if (var2 == null) {
         var5 = 0;
      }

      return var3 + var4 + var5;
   }

   public static final int countNonNull(Object var0, Object var1, Object var2, Object var3, Object... var4) {
      Intrinsics.checkNotNullParameter(var4, "rest");
      byte var8 = 0;
      int var6;
      if (var0 != null) {
         var6 = 1;
      } else {
         var6 = 0;
      }

      int var5 = var6;
      if (var1 != null) {
         var5 = var6 + 1;
      }

      var6 = var5;
      if (var2 != null) {
         var6 = var5 + 1;
      }

      var5 = var6;
      if (var3 != null) {
         var5 = var6 + 1;
      }

      int var9 = var4.length;
      int var7 = var5;

      for(var5 = var8; var5 < var9; var7 = var6) {
         var6 = var7;
         if (var4[var5] != null) {
            var6 = var7 + 1;
         }

         ++var5;
      }

      return var7;
   }

   public static final boolean equals(Object var0, Object var1) {
      boolean var2;
      if (var0 == var1 || var0 != null && Intrinsics.areEqual(var0, var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static final KClass<? extends Object> getTypeName$Internal__InternalKt(Object var0) {
      return Reflection.getOrCreateKotlinClass(var0.getClass());
   }

   public static final <T> List<T> immutableCopyOf(String var0, List<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var0, "name");
      Intrinsics.checkNotNullParameter(var1, "list");
      List var2 = var1;
      if (var1 instanceof MutableOnWriteList) {
         var2 = ((MutableOnWriteList)var1).getMutableList$wire_runtime();
      }

      if (var2 != CollectionsKt.emptyList() && !(var2 instanceof ImmutableList)) {
         ImmutableList var3 = new ImmutableList(var2);
         if (var3.contains((Object)null) ^ true) {
            return (List)var3;
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append(var0);
            var4.append(".contains(null)");
            throw (Throwable)(new IllegalArgumentException(var4.toString().toString()));
         }
      } else {
         return var2;
      }
   }

   public static final <K, V> Map<K, V> immutableCopyOf(String var0, Map<K, ? extends V> var1) {
      Intrinsics.checkNotNullParameter(var0, "name");
      Intrinsics.checkNotNullParameter(var1, "map");
      if (var1.isEmpty()) {
         return MapsKt.emptyMap();
      } else {
         LinkedHashMap var4 = new LinkedHashMap(var1);
         Set var2 = var4.keySet();
         Objects.requireNonNull(var2, "null cannot be cast to non-null type kotlin.collections.Collection<K?>");
         StringBuilder var5;
         if (((Collection)var2).contains((Object)null) ^ true) {
            Collection var6 = var4.values();
            Objects.requireNonNull(var6, "null cannot be cast to non-null type kotlin.collections.Collection<V?>");
            if (var6.contains((Object)null) ^ true) {
               Map var3 = Collections.unmodifiableMap((Map)var4);
               Intrinsics.checkNotNullExpressionValue(var3, "Collections.unmodifiableMap(this)");
               return var3;
            } else {
               var5 = new StringBuilder();
               var5.append(var0);
               var5.append(".containsValue(null)");
               throw (Throwable)(new IllegalArgumentException(var5.toString().toString()));
            }
         } else {
            var5 = new StringBuilder();
            var5.append(var0);
            var5.append(".containsKey(null)");
            throw (Throwable)(new IllegalArgumentException(var5.toString().toString()));
         }
      }
   }

   public static final <K, V> Map<K, V> immutableCopyOfMapWithStructValues(String var0, Map<K, ? extends V> var1) {
      Intrinsics.checkNotNullParameter(var0, "name");
      Intrinsics.checkNotNullParameter(var1, "map");
      Map var3 = (Map)(new LinkedHashMap());
      Iterator var7 = var1.entrySet().iterator();

      while(var7.hasNext()) {
         Map.Entry var5 = (Map.Entry)var7.next();
         Object var4 = var5.getKey();
         Object var9 = var5.getValue();
         boolean var2;
         if (var4 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            StringBuilder var8 = new StringBuilder();
            var8.append(var0);
            var8.append(".containsKey(null)");
            throw (Throwable)(new IllegalArgumentException(var8.toString().toString()));
         }

         var3.put(var4, Internal.immutableCopyOfStruct(var0, var9));
      }

      Map var6 = Collections.unmodifiableMap(var3);
      Intrinsics.checkNotNullExpressionValue(var6, "Collections.unmodifiableMap(this)");
      Objects.requireNonNull(var6, "null cannot be cast to non-null type kotlin.collections.Map<K, V>");
      return var6;
   }

   public static final <T> T immutableCopyOfStruct(String var0, T var1) {
      Intrinsics.checkNotNullParameter(var0, "name");
      if (var1 != null && !(var1 instanceof Boolean) && !(var1 instanceof Double) && !(var1 instanceof String)) {
         Iterator var3;
         if (var1 instanceof List) {
            List var2 = (List)(new ArrayList());
            var3 = ((List)var1).iterator();

            while(var3.hasNext()) {
               var1 = var3.next();
               ((Collection)var2).add(Internal.immutableCopyOfStruct(var0, var1));
            }

            List var5 = Collections.unmodifiableList(var2);
            Intrinsics.checkNotNullExpressionValue(var5, "Collections.unmodifiableList(this)");
            var1 = (Object)var5;
         } else {
            if (!(var1 instanceof Map)) {
               StringBuilder var8 = new StringBuilder();
               var8.append("struct value ");
               var8.append(var0);
               var8.append(" must be a JSON type ");
               var8.append("(null, Boolean, Double, String, List, or Map) but was ");
               var8.append(getTypeName$Internal__InternalKt(var1));
               var8.append(": ");
               var8.append(var1);
               throw (Throwable)(new IllegalArgumentException(var8.toString()));
            }

            Map var7 = (Map)(new LinkedHashMap());
            var3 = ((Map)var1).entrySet().iterator();

            while(var3.hasNext()) {
               Map.Entry var4 = (Map.Entry)var3.next();
               var1 = var4.getKey();
               Object var9 = var4.getValue();
               var7.put(Internal.immutableCopyOfStruct(var0, var1), Internal.immutableCopyOfStruct(var0, var9));
            }

            Map var6 = Collections.unmodifiableMap(var7);
            Intrinsics.checkNotNullExpressionValue(var6, "Collections.unmodifiableMap(this)");
            var1 = (Object)var6;
         }
      }

      return var1;
   }

   public static final IllegalStateException missingRequiredFields(Object... var0) {
      String var6;
      StringBuilder var7;
      label34: {
         Intrinsics.checkNotNullParameter(var0, "args");
         var7 = new StringBuilder();
         IntProgression var5 = RangesKt.step((IntProgression)RangesKt.until(0, var0.length), 2);
         int var1 = var5.getFirst();
         int var3 = var5.getLast();
         int var4 = var5.getStep();
         String var9 = "";
         if (var4 >= 0) {
            var6 = var9;
            if (var1 > var3) {
               break label34;
            }

            var6 = var9;
         } else {
            var6 = var9;
            if (var1 < var3) {
               break label34;
            }

            var6 = var9;
         }

         while(true) {
            var9 = var6;
            if (var0[var1] == null) {
               boolean var2;
               if (((CharSequence)var7).length() > 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               var9 = var6;
               if (var2) {
                  var9 = "s";
               }

               var7.append("\n  ");
               var7.append(var0[var1 + 1]);
            }

            var6 = var9;
            if (var1 == var3) {
               break;
            }

            var1 += var4;
            var6 = var9;
         }
      }

      String var8 = var7.toString();
      Intrinsics.checkNotNullExpressionValue(var8, "StringBuilder().apply(builderAction).toString()");
      StringBuilder var10 = new StringBuilder();
      var10.append("Required field");
      var10.append(var6);
      var10.append(" not set:");
      var10.append(var8);
      throw (Throwable)(new IllegalStateException(var10.toString()));
   }

   public static final <T> List<T> newMutableList() {
      return (List)(new MutableOnWriteList(CollectionsKt.emptyList()));
   }

   public static final <K, V> Map<K, V> newMutableMap() {
      return (Map)(new LinkedHashMap());
   }

   public static final String sanitize(String var0) {
      Intrinsics.checkNotNullParameter(var0, "value");
      StringBuilder var3 = new StringBuilder(var0.length());
      CharSequence var4 = (CharSequence)var0;

      for(int var2 = 0; var2 < var4.length(); ++var2) {
         char var1 = var4.charAt(var2);
         if (StringsKt.contains$default((CharSequence)",[]{}\\", var1, false, 2, (Object)null)) {
            var3.append('\\');
         }

         var3.append(var1);
      }

      var0 = var3.toString();
      Intrinsics.checkNotNullExpressionValue(var0, "StringBuilder(capacity).…builderAction).toString()");
      return var0;
   }

   public static final String sanitize(List<String> var0) {
      Intrinsics.checkNotNullParameter(var0, "values");
      Iterable var1 = (Iterable)var0;
      Collection var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10)));
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         var2.add(Internal.sanitize((String)var3.next()));
      }

      return CollectionsKt.joinToString$default((Iterable)((List)var2), (CharSequence)null, (CharSequence)"[", (CharSequence)"]", 0, (CharSequence)null, (Function1)null, 57, (Object)null);
   }
}
