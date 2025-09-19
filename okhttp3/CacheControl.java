package okhttp3;

import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u0000 !2\u00020\u0001:\u0002 !Bq\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010\u0012J\r\u0010\u000f\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0015J\r\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\b\u0016J\r\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0002\b\u0017J\r\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0002\b\u0018J\r\u0010\n\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0019J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u001aJ\r\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u001bJ\r\u0010\u000e\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u001cJ\r\u0010\r\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u001dJ\r\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0002\b\u001eJ\b\u0010\u001f\u001a\u00020\u0011H\u0016R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u000f\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0013R\u0013\u0010\u0005\u001a\u00020\u00068\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0014R\u0013\u0010\u000b\u001a\u00020\u00068\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0014R\u0013\u0010\f\u001a\u00020\u00068\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0014R\u0013\u0010\n\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0013R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0013R\u0013\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0013R\u0013\u0010\u000e\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0013R\u0013\u0010\r\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0013R\u0013\u0010\u0007\u001a\u00020\u00068\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0014¨\u0006\""},
   d2 = {"Lokhttp3/CacheControl;", "", "noCache", "", "noStore", "maxAgeSeconds", "", "sMaxAgeSeconds", "isPrivate", "isPublic", "mustRevalidate", "maxStaleSeconds", "minFreshSeconds", "onlyIfCached", "noTransform", "immutable", "headerValue", "", "(ZZIIZZZIIZZZLjava/lang/String;)V", "()Z", "()I", "-deprecated_immutable", "-deprecated_maxAgeSeconds", "-deprecated_maxStaleSeconds", "-deprecated_minFreshSeconds", "-deprecated_mustRevalidate", "-deprecated_noCache", "-deprecated_noStore", "-deprecated_noTransform", "-deprecated_onlyIfCached", "-deprecated_sMaxAgeSeconds", "toString", "Builder", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CacheControl {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final CacheControl FORCE_CACHE;
   public static final CacheControl FORCE_NETWORK = (new Builder()).noCache().build();
   private String headerValue;
   private final boolean immutable;
   private final boolean isPrivate;
   private final boolean isPublic;
   private final int maxAgeSeconds;
   private final int maxStaleSeconds;
   private final int minFreshSeconds;
   private final boolean mustRevalidate;
   private final boolean noCache;
   private final boolean noStore;
   private final boolean noTransform;
   private final boolean onlyIfCached;
   private final int sMaxAgeSeconds;

   static {
      FORCE_CACHE = (new Builder()).onlyIfCached().maxStale(Integer.MAX_VALUE, TimeUnit.SECONDS).build();
   }

   private CacheControl(boolean var1, boolean var2, int var3, int var4, boolean var5, boolean var6, boolean var7, int var8, int var9, boolean var10, boolean var11, boolean var12, String var13) {
      this.noCache = var1;
      this.noStore = var2;
      this.maxAgeSeconds = var3;
      this.sMaxAgeSeconds = var4;
      this.isPrivate = var5;
      this.isPublic = var6;
      this.mustRevalidate = var7;
      this.maxStaleSeconds = var8;
      this.minFreshSeconds = var9;
      this.onlyIfCached = var10;
      this.noTransform = var11;
      this.immutable = var12;
      this.headerValue = var13;
   }

   // $FF: synthetic method
   public CacheControl(boolean var1, boolean var2, int var3, int var4, boolean var5, boolean var6, boolean var7, int var8, int var9, boolean var10, boolean var11, boolean var12, String var13, DefaultConstructorMarker var14) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   @JvmStatic
   public static final CacheControl parse(Headers var0) {
      return Companion.parse(var0);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "immutable",
   imports = {}
)
   )
   public final boolean _deprecated_immutable/* $FF was: -deprecated_immutable*/() {
      return this.immutable;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "maxAgeSeconds",
   imports = {}
)
   )
   public final int _deprecated_maxAgeSeconds/* $FF was: -deprecated_maxAgeSeconds*/() {
      return this.maxAgeSeconds;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "maxStaleSeconds",
   imports = {}
)
   )
   public final int _deprecated_maxStaleSeconds/* $FF was: -deprecated_maxStaleSeconds*/() {
      return this.maxStaleSeconds;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "minFreshSeconds",
   imports = {}
)
   )
   public final int _deprecated_minFreshSeconds/* $FF was: -deprecated_minFreshSeconds*/() {
      return this.minFreshSeconds;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "mustRevalidate",
   imports = {}
)
   )
   public final boolean _deprecated_mustRevalidate/* $FF was: -deprecated_mustRevalidate*/() {
      return this.mustRevalidate;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "noCache",
   imports = {}
)
   )
   public final boolean _deprecated_noCache/* $FF was: -deprecated_noCache*/() {
      return this.noCache;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "noStore",
   imports = {}
)
   )
   public final boolean _deprecated_noStore/* $FF was: -deprecated_noStore*/() {
      return this.noStore;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "noTransform",
   imports = {}
)
   )
   public final boolean _deprecated_noTransform/* $FF was: -deprecated_noTransform*/() {
      return this.noTransform;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "onlyIfCached",
   imports = {}
)
   )
   public final boolean _deprecated_onlyIfCached/* $FF was: -deprecated_onlyIfCached*/() {
      return this.onlyIfCached;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "sMaxAgeSeconds",
   imports = {}
)
   )
   public final int _deprecated_sMaxAgeSeconds/* $FF was: -deprecated_sMaxAgeSeconds*/() {
      return this.sMaxAgeSeconds;
   }

   public final boolean immutable() {
      return this.immutable;
   }

   public final boolean isPrivate() {
      return this.isPrivate;
   }

   public final boolean isPublic() {
      return this.isPublic;
   }

   public final int maxAgeSeconds() {
      return this.maxAgeSeconds;
   }

   public final int maxStaleSeconds() {
      return this.maxStaleSeconds;
   }

   public final int minFreshSeconds() {
      return this.minFreshSeconds;
   }

   public final boolean mustRevalidate() {
      return this.mustRevalidate;
   }

   public final boolean noCache() {
      return this.noCache;
   }

   public final boolean noStore() {
      return this.noStore;
   }

   public final boolean noTransform() {
      return this.noTransform;
   }

   public final boolean onlyIfCached() {
      return this.onlyIfCached;
   }

   public final int sMaxAgeSeconds() {
      return this.sMaxAgeSeconds;
   }

   public String toString() {
      String var3 = this.headerValue;
      String var2 = var3;
      if (var3 == null) {
         StringBuilder var4 = new StringBuilder();
         if (this.noCache()) {
            var4.append("no-cache, ");
         }

         if (this.noStore()) {
            var4.append("no-store, ");
         }

         if (this.maxAgeSeconds() != -1) {
            var4.append("max-age=");
            var4.append(this.maxAgeSeconds());
            var4.append(", ");
         }

         if (this.sMaxAgeSeconds() != -1) {
            var4.append("s-maxage=");
            var4.append(this.sMaxAgeSeconds());
            var4.append(", ");
         }

         if (this.isPrivate()) {
            var4.append("private, ");
         }

         if (this.isPublic()) {
            var4.append("public, ");
         }

         if (this.mustRevalidate()) {
            var4.append("must-revalidate, ");
         }

         if (this.maxStaleSeconds() != -1) {
            var4.append("max-stale=");
            var4.append(this.maxStaleSeconds());
            var4.append(", ");
         }

         if (this.minFreshSeconds() != -1) {
            var4.append("min-fresh=");
            var4.append(this.minFreshSeconds());
            var4.append(", ");
         }

         if (this.onlyIfCached()) {
            var4.append("only-if-cached, ");
         }

         if (this.noTransform()) {
            var4.append("no-transform, ");
         }

         if (this.immutable()) {
            var4.append("immutable, ");
         }

         boolean var1;
         if (((CharSequence)var4).length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            return "";
         }

         var4.delete(var4.length() - 2, var4.length());
         var2 = var4.toString();
         Intrinsics.checkNotNullExpressionValue(var2, "StringBuilder().apply(builderAction).toString()");
         this.headerValue = var2;
      }

      return var2;
   }

   @Metadata(
      d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u0003\u001a\u00020\u0000J\u0016\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\t\u001a\u00020\u0000J\u0006\u0010\n\u001a\u00020\u0000J\u0006\u0010\u000b\u001a\u00020\u0000J\u0006\u0010\f\u001a\u00020\u0000J\f\u0010\u0014\u001a\u00020\u0006*\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"},
      d2 = {"Lokhttp3/CacheControl$Builder;", "", "()V", "immutable", "", "maxAgeSeconds", "", "maxStaleSeconds", "minFreshSeconds", "noCache", "noStore", "noTransform", "onlyIfCached", "build", "Lokhttp3/CacheControl;", "maxAge", "timeUnit", "Ljava/util/concurrent/TimeUnit;", "maxStale", "minFresh", "clampToInt", "", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Builder {
      private boolean immutable;
      private int maxAgeSeconds = -1;
      private int maxStaleSeconds = -1;
      private int minFreshSeconds = -1;
      private boolean noCache;
      private boolean noStore;
      private boolean noTransform;
      private boolean onlyIfCached;

      private final int clampToInt(long var1) {
         int var3;
         if (var1 > 2147483647L) {
            var3 = Integer.MAX_VALUE;
         } else {
            var3 = (int)var1;
         }

         return var3;
      }

      public final CacheControl build() {
         return new CacheControl(this.noCache, this.noStore, this.maxAgeSeconds, -1, false, false, false, this.maxStaleSeconds, this.minFreshSeconds, this.onlyIfCached, this.noTransform, this.immutable, (String)null, (DefaultConstructorMarker)null);
      }

      public final Builder immutable() {
         Builder var1 = (Builder)this;
         this.immutable = true;
         return this;
      }

      public final Builder maxAge(int var1, TimeUnit var2) {
         Intrinsics.checkNotNullParameter(var2, "timeUnit");
         Builder var4 = (Builder)this;
         boolean var3;
         if (var1 >= 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            this.maxAgeSeconds = this.clampToInt(var2.toSeconds((long)var1));
            return this;
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("maxAge < 0: ", var1).toString());
         }
      }

      public final Builder maxStale(int var1, TimeUnit var2) {
         Intrinsics.checkNotNullParameter(var2, "timeUnit");
         Builder var4 = (Builder)this;
         boolean var3;
         if (var1 >= 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            this.maxStaleSeconds = this.clampToInt(var2.toSeconds((long)var1));
            return this;
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("maxStale < 0: ", var1).toString());
         }
      }

      public final Builder minFresh(int var1, TimeUnit var2) {
         Intrinsics.checkNotNullParameter(var2, "timeUnit");
         Builder var4 = (Builder)this;
         boolean var3;
         if (var1 >= 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            this.minFreshSeconds = this.clampToInt(var2.toSeconds((long)var1));
            return this;
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("minFresh < 0: ", var1).toString());
         }
      }

      public final Builder noCache() {
         Builder var1 = (Builder)this;
         this.noCache = true;
         return this;
      }

      public final Builder noStore() {
         Builder var1 = (Builder)this;
         this.noStore = true;
         return this;
      }

      public final Builder noTransform() {
         Builder var1 = (Builder)this;
         this.noTransform = true;
         return this;
      }

      public final Builder onlyIfCached() {
         Builder var1 = (Builder)this;
         this.onlyIfCached = true;
         return this;
      }
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u001e\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\nH\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
      d2 = {"Lokhttp3/CacheControl$Companion;", "", "()V", "FORCE_CACHE", "Lokhttp3/CacheControl;", "FORCE_NETWORK", "parse", "headers", "Lokhttp3/Headers;", "indexOfElement", "", "", "characters", "startIndex", "okhttp"},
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

      private final int indexOfElement(String var1, String var2, int var3) {
         for(int var4 = var1.length(); var3 < var4; ++var3) {
            if (StringsKt.contains$default((CharSequence)var2, var1.charAt(var3), false, 2, (Object)null)) {
               return var3;
            }
         }

         return var1.length();
      }

      // $FF: synthetic method
      static int indexOfElement$default(Companion var0, String var1, String var2, int var3, int var4, Object var5) {
         if ((var4 & 2) != 0) {
            var3 = 0;
         }

         return var0.indexOfElement(var1, var2, var3);
      }

      @JvmStatic
      public final CacheControl parse(Headers var1) {
         Intrinsics.checkNotNullParameter(var1, "headers");
         int var14 = var1.size();
         boolean var23 = true;
         int var8 = 0;
         boolean var3 = true;
         String var33 = null;
         boolean var22 = false;
         boolean var21 = false;
         int var7 = -1;
         int var6 = -1;
         boolean var20 = false;
         boolean var19 = false;
         boolean var18 = false;
         int var5 = -1;
         int var4 = -1;
         boolean var17 = false;
         boolean var16 = false;

         boolean var15;
         boolean var24;
         for(var15 = false; var8 < var14; var15 = var24) {
            int var9;
            int var10;
            int var11;
            int var12;
            boolean var13;
            boolean var25;
            boolean var26;
            boolean var27;
            boolean var28;
            boolean var29;
            boolean var30;
            boolean var31;
            boolean var32;
            String var34;
            label103: {
               String var35;
               String var36;
               label96: {
                  var36 = var1.name(var8);
                  var35 = var1.value(var8);
                  if (StringsKt.equals(var36, "Cache-Control", var23)) {
                     if (var33 == null) {
                        var33 = var35;
                        break label96;
                     }
                  } else {
                     var31 = var23;
                     var13 = var3;
                     var34 = var33;
                     var32 = var22;
                     var25 = var21;
                     var11 = var7;
                     var12 = var6;
                     var30 = var20;
                     var27 = var19;
                     var28 = var18;
                     var10 = var5;
                     var9 = var4;
                     var29 = var17;
                     var26 = var16;
                     var24 = var15;
                     if (!StringsKt.equals(var36, "Pragma", var23)) {
                        break label103;
                     }
                  }

                  var3 = false;
               }

               int var2 = 0;

               label91:
               while(true) {
                  while(true) {
                     var31 = var23;
                     var13 = var3;
                     var34 = var33;
                     var32 = var22;
                     var25 = var21;
                     var11 = var7;
                     var12 = var6;
                     var30 = var20;
                     var27 = var19;
                     var28 = var18;
                     var10 = var5;
                     var9 = var4;
                     var29 = var17;
                     var26 = var16;
                     var24 = var15;
                     if (var2 >= var35.length()) {
                        break label91;
                     }

                     var9 = this.indexOfElement(var35, "=,;", var2);
                     var34 = var35.substring(var2, var9);
                     Intrinsics.checkNotNullExpressionValue(var34, "this as java.lang.String…ing(startIndex, endIndex)");
                     var36 = StringsKt.trim((CharSequence)var34).toString();
                     if (var9 != var35.length() && var35.charAt(var9) != ',' && var35.charAt(var9) != ';') {
                        var9 = Util.indexOfNonWhitespace(var35, var9 + 1);
                        if (var9 < var35.length() && var35.charAt(var9) == '"') {
                           ++var9;
                           var2 = StringsKt.indexOf$default((CharSequence)var35, '"', var9, false, 4, (Object)null);
                           var34 = var35.substring(var9, var2);
                           Intrinsics.checkNotNullExpressionValue(var34, "this as java.lang.String…ing(startIndex, endIndex)");
                           ++var2;
                        } else {
                           var2 = this.indexOfElement(var35, ",;", var9);
                           var34 = var35.substring(var9, var2);
                           Intrinsics.checkNotNullExpressionValue(var34, "this as java.lang.String…ing(startIndex, endIndex)");
                           var34 = StringsKt.trim((CharSequence)var34).toString();
                        }
                     } else {
                        var2 = var9 + 1;
                        var34 = null;
                     }

                     var23 = true;
                     if (StringsKt.equals("no-cache", var36, true)) {
                        var22 = true;
                     } else if (StringsKt.equals("no-store", var36, true)) {
                        var21 = true;
                     } else {
                        if (StringsKt.equals("max-age", var36, true)) {
                           var10 = Util.toNonNegativeInt(var34, -1);
                           var12 = var4;
                           var11 = var5;
                           var9 = var6;
                        } else if (StringsKt.equals("s-maxage", var36, true)) {
                           var9 = Util.toNonNegativeInt(var34, -1);
                           var10 = var7;
                           var11 = var5;
                           var12 = var4;
                        } else {
                           if (StringsKt.equals("private", var36, true)) {
                              var20 = true;
                              continue;
                           }

                           if (StringsKt.equals("public", var36, true)) {
                              var19 = true;
                              continue;
                           }

                           if (StringsKt.equals("must-revalidate", var36, true)) {
                              var18 = true;
                              continue;
                           }

                           if (StringsKt.equals("max-stale", var36, true)) {
                              var11 = Util.toNonNegativeInt(var34, Integer.MAX_VALUE);
                              var10 = var7;
                              var9 = var6;
                              var12 = var4;
                           } else if (StringsKt.equals("min-fresh", var36, true)) {
                              var12 = Util.toNonNegativeInt(var34, -1);
                              var10 = var7;
                              var9 = var6;
                              var11 = var5;
                           } else {
                              if (StringsKt.equals("only-if-cached", var36, true)) {
                                 var17 = true;
                                 continue;
                              }

                              if (StringsKt.equals("no-transform", var36, true)) {
                                 var16 = true;
                                 continue;
                              }

                              var10 = var7;
                              var9 = var6;
                              var11 = var5;
                              var12 = var4;
                              if (StringsKt.equals("immutable", var36, true)) {
                                 var15 = true;
                                 continue;
                              }
                           }
                        }

                        var7 = var10;
                        var6 = var9;
                        var5 = var11;
                        var4 = var12;
                     }
                  }
               }
            }

            ++var8;
            var23 = var31;
            var3 = var13;
            var33 = var34;
            var22 = var32;
            var21 = var25;
            var7 = var11;
            var6 = var12;
            var20 = var30;
            var19 = var27;
            var18 = var28;
            var5 = var10;
            var4 = var9;
            var17 = var29;
            var16 = var26;
         }

         if (!var3) {
            var33 = null;
         }

         return new CacheControl(var22, var21, var7, var6, var20, var19, var18, var5, var4, var17, var16, var15, var33, (DefaultConstructorMarker)null);
      }
   }
}
