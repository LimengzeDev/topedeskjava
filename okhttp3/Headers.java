package okhttp3;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;

@Metadata(
   d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 '2\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0002&'B\u0015\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0086\u0002J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u0003J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u0003H\u0007J\b\u0010\u0017\u001a\u00020\tH\u0016J\u001b\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0019H\u0096\u0002J\u000e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\tJ\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eJ\r\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\u001fJ\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\"0!J\b\u0010#\u001a\u00020\u0003H\u0016J\u000e\u0010$\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\tJ\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\"2\u0006\u0010\u0012\u001a\u00020\u0003R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006("},
   d2 = {"Lokhttp3/Headers;", "", "Lkotlin/Pair;", "", "namesAndValues", "", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "size", "", "()I", "byteCount", "", "equals", "", "other", "", "get", "name", "getDate", "Ljava/util/Date;", "getInstant", "Ljava/time/Instant;", "hashCode", "iterator", "", "index", "names", "", "newBuilder", "Lokhttp3/Headers$Builder;", "-deprecated_size", "toMultimap", "", "", "toString", "value", "values", "Builder", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Headers implements Iterable<Pair<? extends String, ? extends String>>, KMappedMarker {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final String[] namesAndValues;

   private Headers(String[] var1) {
      this.namesAndValues = var1;
   }

   // $FF: synthetic method
   public Headers(String[] var1, DefaultConstructorMarker var2) {
      this(var1);
   }

   @JvmStatic
   public static final Headers of(Map<String, String> var0) {
      return Companion.of(var0);
   }

   @JvmStatic
   public static final Headers of(String... var0) {
      return Companion.of(var0);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "size",
   imports = {}
)
   )
   public final int _deprecated_size/* $FF was: -deprecated_size*/() {
      return this.size();
   }

   public final long byteCount() {
      String[] var5 = this.namesAndValues;
      long var3 = (long)(var5.length * 2);
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3 += (long)this.namesAndValues[var1].length();
      }

      return var3;
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof Headers && Arrays.equals(this.namesAndValues, ((Headers)var1).namesAndValues)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final String get(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return Companion.get(this.namesAndValues, var1);
   }

   public final Date getDate(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      var1 = this.get(var1);
      Date var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = DatesKt.toHttpDateOrNull(var1);
      }

      return var2;
   }

   public final Instant getInstant(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Date var2 = this.getDate(var1);
      Instant var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.toInstant();
      }

      return var3;
   }

   public int hashCode() {
      return Arrays.hashCode(this.namesAndValues);
   }

   public Iterator<Pair<String, String>> iterator() {
      int var2 = this.size();
      Pair[] var3 = new Pair[var2];

      for(int var1 = 0; var1 < var2; ++var1) {
         var3[var1] = TuplesKt.to(this.name(var1), this.value(var1));
      }

      return ArrayIteratorKt.iterator(var3);
   }

   public final String name(int var1) {
      return this.namesAndValues[var1 * 2];
   }

   public final Set<String> names() {
      TreeSet var3 = new TreeSet(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
      int var2 = this.size();

      for(int var1 = 0; var1 < var2; ++var1) {
         var3.add(this.name(var1));
      }

      Set var4 = Collections.unmodifiableSet((Set)var3);
      Intrinsics.checkNotNullExpressionValue(var4, "unmodifiableSet(result)");
      return var4;
   }

   public final Builder newBuilder() {
      Builder var1 = new Builder();
      CollectionsKt.addAll((Collection)var1.getNamesAndValues$okhttp(), this.namesAndValues);
      return var1;
   }

   public final int size() {
      return this.namesAndValues.length / 2;
   }

   public final Map<String, List<String>> toMultimap() {
      TreeMap var5 = new TreeMap(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
      int var2 = this.size();

      for(int var1 = 0; var1 < var2; ++var1) {
         String var4 = this.name(var1);
         Locale var3 = Locale.US;
         Intrinsics.checkNotNullExpressionValue(var3, "US");
         String var6 = var4.toLowerCase(var3);
         Intrinsics.checkNotNullExpressionValue(var6, "this as java.lang.String).toLowerCase(locale)");
         List var8 = (List)var5.get(var6);
         List var7 = var8;
         if (var8 == null) {
            var7 = (List)(new ArrayList(2));
            ((Map)var5).put(var6, var7);
         }

         var7.add(this.value(var1));
      }

      return (Map)var5;
   }

   public String toString() {
      StringBuilder var4 = new StringBuilder();
      int var2 = this.size();

      String var3;
      for(int var1 = 0; var1 < var2; ++var1) {
         String var5 = this.name(var1);
         var3 = this.value(var1);
         var4.append(var5);
         var4.append(": ");
         if (Util.isSensitiveHeader(var5)) {
            var3 = "██";
         }

         var4.append(var3);
         var4.append("\n");
      }

      var3 = var4.toString();
      Intrinsics.checkNotNullExpressionValue(var3, "StringBuilder().apply(builderAction).toString()");
      return var3;
   }

   public final String value(int var1) {
      return this.namesAndValues[var1 * 2 + 1];
   }

   public final List<String> values(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      int var3 = this.size();
      List var4 = null;

      List var5;
      for(int var2 = 0; var2 < var3; var4 = var5) {
         var5 = var4;
         if (StringsKt.equals(var1, this.name(var2), true)) {
            var5 = var4;
            if (var4 == null) {
               var5 = (List)(new ArrayList(2));
            }

            var5.add(this.value(var2));
         }

         ++var2;
      }

      List var6;
      if (var4 != null) {
         var6 = Collections.unmodifiableList(var4);
         Intrinsics.checkNotNullExpressionValue(var6, "{\n      Collections.unmodifiableList(result)\n    }");
      } else {
         var6 = CollectionsKt.emptyList();
      }

      return var6;
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0016\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\rJ\u0016\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0012J\u001d\u0010\u0011\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0012J\u0016\u0010\u0013\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\u0010J\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0086\u0002J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u0019\u0010\u0017\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0087\u0002J\u0019\u0010\u0017\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\rH\u0086\u0002J\u0019\u0010\u0017\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0086\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"},
      d2 = {"Lokhttp3/Headers$Builder;", "", "()V", "namesAndValues", "", "", "getNamesAndValues$okhttp", "()Ljava/util/List;", "add", "line", "name", "value", "Ljava/time/Instant;", "Ljava/util/Date;", "addAll", "headers", "Lokhttp3/Headers;", "addLenient", "addLenient$okhttp", "addUnsafeNonAscii", "build", "get", "removeAll", "set", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Builder {
      private final List<String> namesAndValues = (List)(new ArrayList(20));

      public final Builder add(String var1) {
         Intrinsics.checkNotNullParameter(var1, "line");
         Builder var4 = (Builder)this;
         int var3 = StringsKt.indexOf$default((CharSequence)var1, ':', 0, false, 6, (Object)null);
         boolean var2;
         if (var3 != -1) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            String var5 = var1.substring(0, var3);
            Intrinsics.checkNotNullExpressionValue(var5, "this as java.lang.String…ing(startIndex, endIndex)");
            var5 = StringsKt.trim((CharSequence)var5).toString();
            var1 = var1.substring(var3 + 1);
            Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).substring(startIndex)");
            this.add(var5, var1);
            return this;
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("Unexpected header: ", var1).toString());
         }
      }

      public final Builder add(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "value");
         Builder var3 = (Builder)this;
         Headers.Companion.checkName(var1);
         Headers.Companion.checkValue(var2, var1);
         this.addLenient$okhttp(var1, var2);
         return this;
      }

      public final Builder add(String var1, Instant var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "value");
         Builder var3 = (Builder)this;
         this.add(var1, new Date(var2.toEpochMilli()));
         return this;
      }

      public final Builder add(String var1, Date var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "value");
         Builder var3 = (Builder)this;
         this.add(var1, DatesKt.toHttpDateString(var2));
         return this;
      }

      public final Builder addAll(Headers var1) {
         Intrinsics.checkNotNullParameter(var1, "headers");
         Builder var4 = (Builder)this;
         int var3 = var1.size();

         for(int var2 = 0; var2 < var3; ++var2) {
            this.addLenient$okhttp(var1.name(var2), var1.value(var2));
         }

         return this;
      }

      public final Builder addLenient$okhttp(String var1) {
         Intrinsics.checkNotNullParameter(var1, "line");
         Builder var3 = (Builder)this;
         int var2 = StringsKt.indexOf$default((CharSequence)var1, ':', 1, false, 4, (Object)null);
         if (var2 != -1) {
            String var4 = var1.substring(0, var2);
            Intrinsics.checkNotNullExpressionValue(var4, "this as java.lang.String…ing(startIndex, endIndex)");
            var1 = var1.substring(var2 + 1);
            Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).substring(startIndex)");
            this.addLenient$okhttp(var4, var1);
         } else if (var1.charAt(0) == ':') {
            var1 = var1.substring(1);
            Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).substring(startIndex)");
            this.addLenient$okhttp("", var1);
         } else {
            this.addLenient$okhttp("", var1);
         }

         return this;
      }

      public final Builder addLenient$okhttp(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "value");
         Builder var3 = (Builder)this;
         this.getNamesAndValues$okhttp().add(var1);
         this.getNamesAndValues$okhttp().add(StringsKt.trim((CharSequence)var2).toString());
         return this;
      }

      public final Builder addUnsafeNonAscii(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "value");
         Builder var3 = (Builder)this;
         Headers.Companion.checkName(var1);
         this.addLenient$okhttp(var1, var2);
         return this;
      }

      public final Headers build() {
         Object[] var1 = ((Collection)this.namesAndValues).toArray(new String[0]);
         Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return new Headers((String[])var1, (DefaultConstructorMarker)null);
      }

      public final String get(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         int var2 = this.namesAndValues.size() - 2;
         int var3 = ProgressionUtilKt.getProgressionLastElement(var2, 0, -2);
         if (var3 <= var2) {
            while(true) {
               if (StringsKt.equals(var1, (String)this.namesAndValues.get(var2), true)) {
                  return (String)this.namesAndValues.get(var2 + 1);
               }

               if (var2 == var3) {
                  break;
               }

               var2 -= 2;
            }
         }

         return null;
      }

      public final List<String> getNamesAndValues$okhttp() {
         return this.namesAndValues;
      }

      public final Builder removeAll(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Builder var4 = (Builder)this;

         int var3;
         for(int var2 = 0; var2 < this.getNamesAndValues$okhttp().size(); var2 = var3 + 2) {
            var3 = var2;
            if (StringsKt.equals(var1, (String)this.getNamesAndValues$okhttp().get(var2), true)) {
               this.getNamesAndValues$okhttp().remove(var2);
               this.getNamesAndValues$okhttp().remove(var2);
               var3 = var2 - 2;
            }
         }

         return this;
      }

      public final Builder set(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "value");
         Builder var3 = (Builder)this;
         Headers.Companion.checkName(var1);
         Headers.Companion.checkValue(var2, var1);
         this.removeAll(var1);
         this.addLenient$okhttp(var1, var2);
         return this;
      }

      public final Builder set(String var1, Instant var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "value");
         Builder var3 = (Builder)this;
         return this.set(var1, new Date(var2.toEpochMilli()));
      }

      public final Builder set(String var1, Date var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "value");
         Builder var3 = (Builder)this;
         this.set(var1, DatesKt.toHttpDateString(var2));
         return this;
      }
   }

   @Metadata(
      d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J%\u0010\t\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\fJ#\u0010\r\u001a\u00020\u000e2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000b\"\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000b\"\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0010J!\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0013H\u0007¢\u0006\u0002\b\u0011J\u001d\u0010\u0014\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0013H\u0007¢\u0006\u0002\b\u000f¨\u0006\u0015"},
      d2 = {"Lokhttp3/Headers$Companion;", "", "()V", "checkName", "", "name", "", "checkValue", "value", "get", "namesAndValues", "", "([Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "headersOf", "Lokhttp3/Headers;", "of", "([Ljava/lang/String;)Lokhttp3/Headers;", "-deprecated_of", "headers", "", "toHeaders", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final void checkName(String var1) {
         boolean var2;
         if (((CharSequence)var1).length() > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            throw new IllegalArgumentException("name is empty".toString());
         } else {
            int var4 = var1.length();

            for(int var6 = 0; var6 < var4; ++var6) {
               char var5 = var1.charAt(var6);
               boolean var3;
               if ('!' <= var5 && var5 < 127) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (!var3) {
                  throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(var5), var6, var1).toString());
               }
            }

         }
      }

      private final void checkValue(String var1, String var2) {
         int var5 = var1.length();

         for(int var3 = 0; var3 < var5; ++var3) {
            boolean var4;
            char var6;
            label35: {
               var6 = var1.charAt(var3);
               if (var6 != '\t') {
                  if (' ' <= var6 && var6 < 127) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  if (!var4) {
                     var4 = false;
                     break label35;
                  }
               }

               var4 = true;
            }

            if (!var4) {
               String var7 = Util.format("Unexpected char %#04x at %d in %s value", Integer.valueOf(var6), var3, var2);
               if (Util.isSensitiveHeader(var2)) {
                  var1 = "";
               } else {
                  var1 = Intrinsics.stringPlus(": ", var1);
               }

               throw new IllegalArgumentException(Intrinsics.stringPlus(var7, var1).toString());
            }
         }

      }

      private final String get(String[] var1, String var2) {
         int var3 = var1.length - 2;
         int var4 = ProgressionUtilKt.getProgressionLastElement(var3, 0, -2);
         if (var4 <= var3) {
            while(true) {
               if (StringsKt.equals(var2, var1[var3], true)) {
                  return var1[var3 + 1];
               }

               if (var3 == var4) {
                  break;
               }

               var3 -= 2;
            }
         }

         return null;
      }

      @Deprecated(
         level = DeprecationLevel.ERROR,
         message = "function moved to extension",
         replaceWith = @ReplaceWith(
   expression = "headers.toHeaders()",
   imports = {}
)
      )
      public final Headers _deprecated_of/* $FF was: -deprecated_of*/(Map<String, String> var1) {
         Intrinsics.checkNotNullParameter(var1, "headers");
         return this.of(var1);
      }

      @Deprecated(
         level = DeprecationLevel.ERROR,
         message = "function name changed",
         replaceWith = @ReplaceWith(
   expression = "headersOf(*namesAndValues)",
   imports = {}
)
      )
      public final Headers _deprecated_of/* $FF was: -deprecated_of*/(String... var1) {
         Intrinsics.checkNotNullParameter(var1, "namesAndValues");
         return this.of((String[])Arrays.copyOf(var1, var1.length));
      }

      @JvmStatic
      public final Headers of(Map<String, String> var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         String[] var3 = new String[var1.size() * 2];
         Iterator var6 = var1.entrySet().iterator();

         for(int var2 = 0; var6.hasNext(); var2 += 2) {
            Map.Entry var4 = (Map.Entry)var6.next();
            String var5 = (String)var4.getKey();
            String var7 = (String)var4.getValue();
            var5 = StringsKt.trim((CharSequence)var5).toString();
            var7 = StringsKt.trim((CharSequence)var7).toString();
            this.checkName(var5);
            this.checkValue(var7, var5);
            var3[var2] = var5;
            var3[var2 + 1] = var7;
         }

         return new Headers(var3, (DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final Headers of(String... var1) {
         Intrinsics.checkNotNullParameter(var1, "namesAndValues");
         int var2 = var1.length;
         byte var4 = 0;
         boolean var9;
         if (var2 % 2 == 0) {
            var9 = true;
         } else {
            var9 = false;
         }

         if (!var9) {
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
         } else {
            String[] var6 = (String[])var1.clone();
            int var5 = var6.length;

            for(var2 = 0; var2 < var5; ++var2) {
               boolean var3;
               if (var6[var2] != null) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (!var3) {
                  throw new IllegalArgumentException("Headers cannot be null".toString());
               }

               var6[var2] = StringsKt.trim((CharSequence)var6[var2]).toString();
            }

            int var10 = ProgressionUtilKt.getProgressionLastElement(0, var6.length - 1, 2);
            if (var10 >= 0) {
               var2 = var4;

               while(true) {
                  String var8 = var6[var2];
                  String var7 = var6[var2 + 1];
                  this.checkName(var8);
                  this.checkValue(var7, var8);
                  if (var2 == var10) {
                     break;
                  }

                  var2 += 2;
               }
            }

            return new Headers(var6, (DefaultConstructorMarker)null);
         }
      }
   }
}
