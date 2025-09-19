package okhttp3;

import com.tope.db.tables.ApplicationEntity..ExternalSyntheticBackport0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 &2\u00020\u0001:\u0002%&BO\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0002\u0010\u000eJ\r\u0010\u0007\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0012J\u0013\u0010\u0013\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\r\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\b\u0015J\b\u0010\u0016\u001a\u00020\u0017H\u0017J\r\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0002\b\u0018J\r\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001cJ\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u001dJ\r\u0010\b\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u001eJ\r\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0002\b\u001fJ\r\u0010\t\u001a\u00020\nH\u0007¢\u0006\u0002\b J\b\u0010!\u001a\u00020\u0003H\u0016J\u0015\u0010!\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020\nH\u0000¢\u0006\u0002\b#J\r\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\b$R\u0013\u0010\u0007\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u000fR\u0013\u0010\u0005\u001a\u00020\u00068\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0013\u0010\r\u001a\u00020\n8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0011R\u0013\u0010\u000b\u001a\u00020\n8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0011R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0013\u0010\b\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000fR\u0013\u0010\f\u001a\u00020\n8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0011R\u0013\u0010\t\u001a\u00020\n8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0011R\u0013\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000f¨\u0006'"},
   d2 = {"Lokhttp3/Cookie;", "", "name", "", "value", "expiresAt", "", "domain", "path", "secure", "", "httpOnly", "persistent", "hostOnly", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;ZZZZ)V", "()Ljava/lang/String;", "()J", "()Z", "-deprecated_domain", "equals", "other", "-deprecated_expiresAt", "hashCode", "", "-deprecated_hostOnly", "-deprecated_httpOnly", "matches", "url", "Lokhttp3/HttpUrl;", "-deprecated_name", "-deprecated_path", "-deprecated_persistent", "-deprecated_secure", "toString", "forObsoleteRfc2965", "toString$okhttp", "-deprecated_value", "Builder", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class Cookie {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Pattern DAY_OF_MONTH_PATTERN = Pattern.compile("(\\d{1,2})[^\\d]*");
   private static final Pattern MONTH_PATTERN = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
   private static final Pattern TIME_PATTERN = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
   private static final Pattern YEAR_PATTERN = Pattern.compile("(\\d{2,4})[^\\d]*");
   private final String domain;
   private final long expiresAt;
   private final boolean hostOnly;
   private final boolean httpOnly;
   private final String name;
   private final String path;
   private final boolean persistent;
   private final boolean secure;
   private final String value;

   private Cookie(String var1, String var2, long var3, String var5, String var6, boolean var7, boolean var8, boolean var9, boolean var10) {
      this.name = var1;
      this.value = var2;
      this.expiresAt = var3;
      this.domain = var5;
      this.path = var6;
      this.secure = var7;
      this.httpOnly = var8;
      this.persistent = var9;
      this.hostOnly = var10;
   }

   // $FF: synthetic method
   public Cookie(String var1, String var2, long var3, String var5, String var6, boolean var7, boolean var8, boolean var9, boolean var10, DefaultConstructorMarker var11) {
      this(var1, var2, var3, var5, var6, var7, var8, var9, var10);
   }

   @JvmStatic
   public static final Cookie parse(HttpUrl var0, String var1) {
      return Companion.parse(var0, var1);
   }

   @JvmStatic
   public static final List<Cookie> parseAll(HttpUrl var0, Headers var1) {
      return Companion.parseAll(var0, var1);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "domain",
   imports = {}
)
   )
   public final String _deprecated_domain/* $FF was: -deprecated_domain*/() {
      return this.domain;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "expiresAt",
   imports = {}
)
   )
   public final long _deprecated_expiresAt/* $FF was: -deprecated_expiresAt*/() {
      return this.expiresAt;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "hostOnly",
   imports = {}
)
   )
   public final boolean _deprecated_hostOnly/* $FF was: -deprecated_hostOnly*/() {
      return this.hostOnly;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "httpOnly",
   imports = {}
)
   )
   public final boolean _deprecated_httpOnly/* $FF was: -deprecated_httpOnly*/() {
      return this.httpOnly;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "name",
   imports = {}
)
   )
   public final String _deprecated_name/* $FF was: -deprecated_name*/() {
      return this.name;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "path",
   imports = {}
)
   )
   public final String _deprecated_path/* $FF was: -deprecated_path*/() {
      return this.path;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "persistent",
   imports = {}
)
   )
   public final boolean _deprecated_persistent/* $FF was: -deprecated_persistent*/() {
      return this.persistent;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "secure",
   imports = {}
)
   )
   public final boolean _deprecated_secure/* $FF was: -deprecated_secure*/() {
      return this.secure;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "value",
   imports = {}
)
   )
   public final String _deprecated_value/* $FF was: -deprecated_value*/() {
      return this.value;
   }

   public final String domain() {
      return this.domain;
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof Cookie) {
         Cookie var3 = (Cookie)var1;
         if (Intrinsics.areEqual(var3.name, this.name) && Intrinsics.areEqual(var3.value, this.value) && var3.expiresAt == this.expiresAt && Intrinsics.areEqual(var3.domain, this.domain) && Intrinsics.areEqual(var3.path, this.path) && var3.secure == this.secure && var3.httpOnly == this.httpOnly && var3.persistent == this.persistent && var3.hostOnly == this.hostOnly) {
            var2 = true;
            return var2;
         }
      }

      var2 = false;
      return var2;
   }

   public final long expiresAt() {
      return this.expiresAt;
   }

   public int hashCode() {
      return ((((((((527 + this.name.hashCode()) * 31 + this.value.hashCode()) * 31 + ExternalSyntheticBackport0.m(this.expiresAt)) * 31 + this.domain.hashCode()) * 31 + this.path.hashCode()) * 31 + com.tpln.crossprocess.EyeProtectionProviderImplOld..ExternalSyntheticBackport0.m(this.secure)) * 31 + com.tpln.crossprocess.EyeProtectionProviderImplOld..ExternalSyntheticBackport0.m(this.httpOnly)) * 31 + com.tpln.crossprocess.EyeProtectionProviderImplOld..ExternalSyntheticBackport0.m(this.persistent)) * 31 + com.tpln.crossprocess.EyeProtectionProviderImplOld..ExternalSyntheticBackport0.m(this.hostOnly);
   }

   public final boolean hostOnly() {
      return this.hostOnly;
   }

   public final boolean httpOnly() {
      return this.httpOnly;
   }

   public final boolean matches(HttpUrl var1) {
      Intrinsics.checkNotNullParameter(var1, "url");
      boolean var2;
      if (this.hostOnly) {
         var2 = Intrinsics.areEqual(var1.host(), this.domain);
      } else {
         var2 = Companion.domainMatch(var1.host(), this.domain);
      }

      boolean var3 = false;
      if (!var2) {
         return false;
      } else if (!Companion.pathMatch(var1, this.path)) {
         return false;
      } else {
         if (this.secure) {
            var2 = var3;
            if (!var1.isHttps()) {
               return var2;
            }
         }

         var2 = true;
         return var2;
      }
   }

   public final String name() {
      return this.name;
   }

   public final String path() {
      return this.path;
   }

   public final boolean persistent() {
      return this.persistent;
   }

   public final boolean secure() {
      return this.secure;
   }

   public String toString() {
      return this.toString$okhttp(false);
   }

   public final String toString$okhttp(boolean var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.name());
      var2.append('=');
      var2.append(this.value());
      if (this.persistent()) {
         if (this.expiresAt() == Long.MIN_VALUE) {
            var2.append("; max-age=0");
         } else {
            var2.append("; expires=");
            var2.append(DatesKt.toHttpDateString(new Date(this.expiresAt())));
         }
      }

      if (!this.hostOnly()) {
         var2.append("; domain=");
         if (var1) {
            var2.append(".");
         }

         var2.append(this.domain());
      }

      var2.append("; path=");
      var2.append(this.path());
      if (this.secure()) {
         var2.append("; secure");
      }

      if (this.httpOnly()) {
         var2.append("; httponly");
      }

      String var3 = var2.toString();
      Intrinsics.checkNotNullExpressionValue(var3, "toString()");
      return var3;
   }

   public final String value() {
      return this.value;
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0018\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\u0000J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0004J\u0006\u0010\r\u001a\u00020\u0000J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"},
      d2 = {"Lokhttp3/Cookie$Builder;", "", "()V", "domain", "", "expiresAt", "", "hostOnly", "", "httpOnly", "name", "path", "persistent", "secure", "value", "build", "Lokhttp3/Cookie;", "hostOnlyDomain", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Builder {
      private String domain;
      private long expiresAt = 253402300799999L;
      private boolean hostOnly;
      private boolean httpOnly;
      private String name;
      private String path = "/";
      private boolean persistent;
      private boolean secure;
      private String value;

      private final Builder domain(String var1, boolean var2) {
         Builder var3 = (Builder)this;
         String var4 = HostnamesKt.toCanonicalHost(var1);
         if (var4 != null) {
            this.domain = var4;
            this.hostOnly = var2;
            return this;
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("unexpected domain: ", var1));
         }
      }

      public final Cookie build() {
         String var3 = this.name;
         Objects.requireNonNull(var3, "builder.name == null");
         String var5 = this.value;
         Objects.requireNonNull(var5, "builder.value == null");
         long var1 = this.expiresAt;
         String var4 = this.domain;
         Objects.requireNonNull(var4, "builder.domain == null");
         return new Cookie(var3, var5, var1, var4, this.path, this.secure, this.httpOnly, this.persistent, this.hostOnly, (DefaultConstructorMarker)null);
      }

      public final Builder domain(String var1) {
         Intrinsics.checkNotNullParameter(var1, "domain");
         return this.domain(var1, false);
      }

      public final Builder expiresAt(long var1) {
         Builder var5 = (Builder)this;
         long var3 = var1;
         if (var1 <= 0L) {
            var3 = Long.MIN_VALUE;
         }

         var1 = var3;
         if (var3 > 253402300799999L) {
            var1 = 253402300799999L;
         }

         this.expiresAt = var1;
         this.persistent = true;
         return this;
      }

      public final Builder hostOnlyDomain(String var1) {
         Intrinsics.checkNotNullParameter(var1, "domain");
         return this.domain(var1, true);
      }

      public final Builder httpOnly() {
         Builder var1 = (Builder)this;
         this.httpOnly = true;
         return this;
      }

      public final Builder name(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Builder var2 = (Builder)this;
         if (Intrinsics.areEqual(StringsKt.trim((CharSequence)var1).toString(), var1)) {
            this.name = var1;
            return this;
         } else {
            throw new IllegalArgumentException("name is not trimmed".toString());
         }
      }

      public final Builder path(String var1) {
         Intrinsics.checkNotNullParameter(var1, "path");
         Builder var2 = (Builder)this;
         if (StringsKt.startsWith$default(var1, "/", false, 2, (Object)null)) {
            this.path = var1;
            return this;
         } else {
            throw new IllegalArgumentException("path must start with '/'".toString());
         }
      }

      public final Builder secure() {
         Builder var1 = (Builder)this;
         this.secure = true;
         return this;
      }

      public final Builder value(String var1) {
         Intrinsics.checkNotNullParameter(var1, "value");
         Builder var2 = (Builder)this;
         if (Intrinsics.areEqual(StringsKt.trim((CharSequence)var1).toString(), var1)) {
            this.value = var1;
            return this;
         } else {
            throw new IllegalArgumentException("value is not trimmed".toString());
         }
      }
   }

   @Metadata(
      d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\fH\u0002J'\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fH\u0000¢\u0006\u0002\b\u001bJ\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\fH\u0007J\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0002J \u0010\"\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0002J\u0010\u0010#\u001a\u00020\u00172\u0006\u0010!\u001a\u00020\fH\u0002J\u0018\u0010$\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\fH\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"},
      d2 = {"Lokhttp3/Cookie$Companion;", "", "()V", "DAY_OF_MONTH_PATTERN", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "MONTH_PATTERN", "TIME_PATTERN", "YEAR_PATTERN", "dateCharacterOffset", "", "input", "", "pos", "limit", "invert", "", "domainMatch", "urlHost", "domain", "parse", "Lokhttp3/Cookie;", "currentTimeMillis", "", "url", "Lokhttp3/HttpUrl;", "setCookie", "parse$okhttp", "parseAll", "", "headers", "Lokhttp3/Headers;", "parseDomain", "s", "parseExpires", "parseMaxAge", "pathMatch", "path", "okhttp"},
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

      private final int dateCharacterOffset(String var1, int var2, int var3, boolean var4) {
         while(var2 < var3) {
            boolean var5;
            label62: {
               char var7 = var1.charAt(var2);
               boolean var6 = false;
               if ((var7 >= ' ' || var7 == '\t') && var7 < 127) {
                  if (var7 <= '9' && '0' <= var7) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  if (!var5) {
                     if (var7 <= 'z' && 'a' <= var7) {
                        var5 = true;
                     } else {
                        var5 = false;
                     }

                     if (!var5) {
                        if (var7 <= 'Z' && 'A' <= var7) {
                           var5 = true;
                        } else {
                           var5 = false;
                        }

                        if (!var5) {
                           var5 = var6;
                           if (var7 != ':') {
                              break label62;
                           }
                        }
                     }
                  }
               }

               var5 = true;
            }

            if (var5 == (var4 ^ true)) {
               return var2;
            }

            ++var2;
         }

         return var3;
      }

      private final boolean domainMatch(String var1, String var2) {
         boolean var4 = Intrinsics.areEqual(var1, var2);
         boolean var3 = true;
         if (var4) {
            return true;
         } else {
            if (!StringsKt.endsWith$default(var1, var2, false, 2, (Object)null) || var1.charAt(var1.length() - var2.length() - 1) != '.' || Util.canParseAsIpAddress(var1)) {
               var3 = false;
            }

            return var3;
         }
      }

      private final String parseDomain(String var1) {
         if (StringsKt.endsWith$default(var1, ".", false, 2, (Object)null) ^ true) {
            var1 = HostnamesKt.toCanonicalHost(StringsKt.removePrefix(var1, (CharSequence)"."));
            if (var1 != null) {
               return var1;
            } else {
               throw new IllegalArgumentException();
            }
         } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
         }
      }

      private final long parseExpires(String var1, int var2, int var3) {
         int var15 = this.dateCharacterOffset(var1, var2, var3, false);
         Matcher var17 = Cookie.TIME_PATTERN.matcher((CharSequence)var1);
         var2 = -1;
         int var8 = -1;
         int var7 = -1;
         int var5 = -1;
         int var6 = -1;

         int var4;
         int var14;
         for(var4 = -1; var15 < var3; var4 = var14) {
            int var16 = this.dateCharacterOffset(var1, var15 + 1, var3, true);
            var17.region(var15, var16);
            int var9;
            int var10;
            int var11;
            int var12;
            int var13;
            String var18;
            if (var8 == -1 && var17.usePattern(Cookie.TIME_PATTERN).matches()) {
               var18 = var17.group(1);
               Intrinsics.checkNotNullExpressionValue(var18, "matcher.group(1)");
               var10 = Integer.parseInt(var18);
               var18 = var17.group(2);
               Intrinsics.checkNotNullExpressionValue(var18, "matcher.group(2)");
               var13 = Integer.parseInt(var18);
               var18 = var17.group(3);
               Intrinsics.checkNotNullExpressionValue(var18, "matcher.group(3)");
               var14 = Integer.parseInt(var18);
               var9 = var2;
               var11 = var7;
               var12 = var5;
            } else if (var7 == -1 && var17.usePattern(Cookie.DAY_OF_MONTH_PATTERN).matches()) {
               var18 = var17.group(1);
               Intrinsics.checkNotNullExpressionValue(var18, "matcher.group(1)");
               var11 = Integer.parseInt(var18);
               var9 = var2;
               var10 = var8;
               var12 = var5;
               var13 = var6;
               var14 = var4;
            } else if (var5 == -1 && var17.usePattern(Cookie.MONTH_PATTERN).matches()) {
               String var19 = var17.group(1);
               Intrinsics.checkNotNullExpressionValue(var19, "matcher.group(1)");
               Locale var23 = Locale.US;
               Intrinsics.checkNotNullExpressionValue(var23, "US");
               var18 = var19.toLowerCase(var23);
               Intrinsics.checkNotNullExpressionValue(var18, "this as java.lang.String).toLowerCase(locale)");
               var19 = Cookie.MONTH_PATTERN.pattern();
               Intrinsics.checkNotNullExpressionValue(var19, "MONTH_PATTERN.pattern()");
               var12 = StringsKt.indexOf$default((CharSequence)var19, var18, 0, false, 6, (Object)null) / 4;
               var9 = var2;
               var10 = var8;
               var11 = var7;
               var13 = var6;
               var14 = var4;
            } else {
               var9 = var2;
               var10 = var8;
               var11 = var7;
               var12 = var5;
               var13 = var6;
               var14 = var4;
               if (var2 == -1) {
                  var9 = var2;
                  var10 = var8;
                  var11 = var7;
                  var12 = var5;
                  var13 = var6;
                  var14 = var4;
                  if (var17.usePattern(Cookie.YEAR_PATTERN).matches()) {
                     var18 = var17.group(1);
                     Intrinsics.checkNotNullExpressionValue(var18, "matcher.group(1)");
                     var9 = Integer.parseInt(var18);
                     var14 = var4;
                     var13 = var6;
                     var12 = var5;
                     var11 = var7;
                     var10 = var8;
                  }
               }
            }

            var15 = this.dateCharacterOffset(var1, var16 + 1, var3, false);
            var2 = var9;
            var8 = var10;
            var7 = var11;
            var5 = var12;
            var6 = var13;
         }

         boolean var22;
         if (70 <= var2 && var2 < 100) {
            var22 = true;
         } else {
            var22 = false;
         }

         var3 = var2;
         if (var22) {
            var3 = var2 + 1900;
         }

         if (var3 >= 0 && var3 < 70) {
            var22 = true;
         } else {
            var22 = false;
         }

         var2 = var3;
         if (var22) {
            var2 = var3 + 2000;
         }

         boolean var21;
         if (var2 >= 1601) {
            var21 = true;
         } else {
            var21 = false;
         }

         if (var21) {
            if (var5 != -1) {
               var21 = true;
            } else {
               var21 = false;
            }

            if (!var21) {
               throw new IllegalArgumentException("Failed requirement.".toString());
            } else {
               if (1 <= var7 && var7 < 32) {
                  var21 = true;
               } else {
                  var21 = false;
               }

               if (!var21) {
                  throw new IllegalArgumentException("Failed requirement.".toString());
               } else {
                  if (var8 >= 0 && var8 < 24) {
                     var21 = true;
                  } else {
                     var21 = false;
                  }

                  if (!var21) {
                     throw new IllegalArgumentException("Failed requirement.".toString());
                  } else {
                     if (var6 >= 0 && var6 < 60) {
                        var21 = true;
                     } else {
                        var21 = false;
                     }

                     if (!var21) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                     } else {
                        if (var4 >= 0 && var4 < 60) {
                           var21 = true;
                        } else {
                           var21 = false;
                        }

                        if (var21) {
                           GregorianCalendar var20 = new GregorianCalendar(Util.UTC);
                           var20.setLenient(false);
                           var20.set(1, var2);
                           var20.set(2, var5 - 1);
                           var20.set(5, var7);
                           var20.set(11, var8);
                           var20.set(12, var6);
                           var20.set(13, var4);
                           var20.set(14, 0);
                           return var20.getTimeInMillis();
                        } else {
                           throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                     }
                  }
               }
            }
         } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
         }
      }

      private final long parseMaxAge(String var1) {
         long var2 = Long.MIN_VALUE;

         long var4;
         try {
            var4 = Long.parseLong(var1);
         } catch (NumberFormatException var8) {
            CharSequence var6 = (CharSequence)var1;
            if ((new Regex("-?\\d+")).matches(var6)) {
               if (!StringsKt.startsWith$default(var1, "-", false, 2, (Object)null)) {
                  var2 = Long.MAX_VALUE;
               }

               return var2;
            }

            throw var8;
         }

         if (var4 > 0L) {
            var2 = var4;
         }

         return var2;
      }

      private final boolean pathMatch(HttpUrl var1, String var2) {
         String var3 = var1.encodedPath();
         if (Intrinsics.areEqual(var3, var2)) {
            return true;
         } else {
            if (StringsKt.startsWith$default(var3, var2, false, 2, (Object)null)) {
               if (StringsKt.endsWith$default(var2, "/", false, 2, (Object)null)) {
                  return true;
               }

               if (var3.charAt(var2.length()) == '/') {
                  return true;
               }
            }

            return false;
         }
      }

      @JvmStatic
      public final Cookie parse(HttpUrl var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "url");
         Intrinsics.checkNotNullParameter(var2, "setCookie");
         return this.parse$okhttp(System.currentTimeMillis(), var1, var2);
      }

      public final Cookie parse$okhttp(long var1, HttpUrl var3, String var4) {
         Intrinsics.checkNotNullParameter(var3, "url");
         Intrinsics.checkNotNullParameter(var4, "setCookie");
         int var6 = Util.delimiterOffset$default(var4, ';', 0, 0, 6, (Object)null);
         int var7 = Util.delimiterOffset$default(var4, '=', 0, var6, 2, (Object)null);
         if (var7 == var6) {
            return null;
         } else {
            String var28 = Util.trimSubstring$default(var4, 0, var7, 1, (Object)null);
            boolean var5;
            if (((CharSequence)var28).length() == 0) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (!var5 && Util.indexOfControlOrNonAscii(var28) == -1) {
               String var29 = Util.trimSubstring(var4, var7 + 1, var6);
               if (Util.indexOfControlOrNonAscii(var29) != -1) {
                  return null;
               } else {
                  int var35 = var6 + 1;
                  var6 = var4.length();
                  String var25 = null;
                  String var24 = null;
                  long var18 = -1L;
                  boolean var11 = false;
                  boolean var12 = false;
                  boolean var10 = false;
                  boolean var9 = true;

                  long var16;
                  long var20;
                  long var22;
                  String var26;
                  for(var16 = 253402300799999L; var35 < var6; var16 = var22) {
                     var7 = Util.delimiterOffset(var4, ';', var35, var6);
                     int var8 = Util.delimiterOffset(var4, '=', var35, var7);
                     String var30 = Util.trimSubstring(var4, var35, var8);
                     if (var8 < var7) {
                        var26 = Util.trimSubstring(var4, var8 + 1, var7);
                     } else {
                        var26 = "";
                     }

                     boolean var13;
                     boolean var14;
                     boolean var15;
                     String var27;
                     label119: {
                        label118: {
                           boolean var10001;
                           if (StringsKt.equals(var30, "expires", true)) {
                              try {
                                 var20 = this.parseExpires(var26, 0, var26.length());
                              } catch (IllegalArgumentException var33) {
                                 var10001 = false;
                                 break label118;
                              }

                              var16 = var20;
                           } else {
                              if (!StringsKt.equals(var30, "max-age", true)) {
                                 if (!StringsKt.equals(var30, "domain", true)) {
                                    if (StringsKt.equals(var30, "path", true)) {
                                       var27 = var26;
                                       var26 = var25;
                                       var20 = var18;
                                       var13 = var11;
                                       var14 = var10;
                                       var15 = var9;
                                       var22 = var16;
                                    } else if (StringsKt.equals(var30, "secure", true)) {
                                       var13 = true;
                                       var26 = var25;
                                       var20 = var18;
                                       var14 = var10;
                                       var15 = var9;
                                       var27 = var24;
                                       var22 = var16;
                                    } else {
                                       var26 = var25;
                                       var20 = var18;
                                       var13 = var11;
                                       var14 = var10;
                                       var15 = var9;
                                       var27 = var24;
                                       var22 = var16;
                                       if (StringsKt.equals(var30, "httponly", true)) {
                                          var12 = true;
                                          var22 = var16;
                                          var27 = var24;
                                          var15 = var9;
                                          var14 = var10;
                                          var13 = var11;
                                          var20 = var18;
                                          var26 = var25;
                                       }
                                    }
                                    break label119;
                                 }

                                 try {
                                    var26 = this.parseDomain(var26);
                                 } catch (IllegalArgumentException var31) {
                                    var10001 = false;
                                    break label118;
                                 }

                                 var15 = false;
                                 var20 = var18;
                                 var13 = var11;
                                 var14 = var10;
                                 var27 = var24;
                                 var22 = var16;
                                 break label119;
                              }

                              try {
                                 var20 = this.parseMaxAge(var26);
                              } catch (NumberFormatException var32) {
                                 var10001 = false;
                                 break label118;
                              }

                              var18 = var20;
                           }

                           var14 = true;
                           var26 = var25;
                           var20 = var18;
                           var13 = var11;
                           var15 = var9;
                           var27 = var24;
                           var22 = var16;
                           break label119;
                        }

                        var26 = var25;
                        var20 = var18;
                        var13 = var11;
                        var14 = var10;
                        var15 = var9;
                        var27 = var24;
                        var22 = var16;
                     }

                     var35 = var7 + 1;
                     var25 = var26;
                     var18 = var20;
                     var11 = var13;
                     var10 = var14;
                     var9 = var15;
                     var24 = var27;
                  }

                  var20 = Long.MIN_VALUE;
                  if (var18 == Long.MIN_VALUE) {
                     var1 = var20;
                  } else if (var18 != -1L) {
                     label136: {
                        if (var18 <= 9223372036854775L) {
                           var16 = var18 * (long)1000;
                        } else {
                           var16 = Long.MAX_VALUE;
                        }

                        var16 += var1;
                        if (var16 >= var1) {
                           var1 = var16;
                           if (var16 <= 253402300799999L) {
                              break label136;
                           }
                        }

                        var1 = 253402300799999L;
                     }
                  } else {
                     var1 = var16;
                  }

                  var26 = var3.host();
                  if (var25 == null) {
                     var4 = var26;
                  } else {
                     if (!this.domainMatch(var26, var25)) {
                        return null;
                     }

                     var4 = var25;
                  }

                  if (var26.length() != var4.length() && PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(var4) == null) {
                     return null;
                  } else {
                     var25 = "/";
                     String var34;
                     if (var24 != null && StringsKt.startsWith$default(var24, "/", false, 2, (Object)null)) {
                        var34 = var24;
                     } else {
                        var24 = var3.encodedPath();
                        var35 = StringsKt.lastIndexOf$default((CharSequence)var24, '/', 0, false, 6, (Object)null);
                        var34 = var25;
                        if (var35 != 0) {
                           var34 = var24.substring(0, var35);
                           Intrinsics.checkNotNullExpressionValue(var34, "this as java.lang.String…ing(startIndex, endIndex)");
                        }
                     }

                     return new Cookie(var28, var29, var1, var4, var34, var11, var12, var10, var9, (DefaultConstructorMarker)null);
                  }
               }
            } else {
               return null;
            }
         }
      }

      @JvmStatic
      public final List<Cookie> parseAll(HttpUrl var1, Headers var2) {
         Intrinsics.checkNotNullParameter(var1, "url");
         Intrinsics.checkNotNullParameter(var2, "headers");
         List var6 = var2.values("Set-Cookie");
         int var4 = var6.size();
         List var9 = null;

         for(int var3 = 0; var3 < var4; ++var3) {
            Cookie var7 = this.parse(var1, (String)var6.get(var3));
            if (var7 != null) {
               List var5 = var9;
               if (var9 == null) {
                  var5 = (List)(new ArrayList());
               }

               var5.add(var7);
               var9 = var5;
            }
         }

         List var8;
         if (var9 != null) {
            var8 = Collections.unmodifiableList(var9);
            Intrinsics.checkNotNullExpressionValue(var8, "{\n        Collections.un…ableList(cookies)\n      }");
         } else {
            var8 = CollectionsKt.emptyList();
         }

         return var8;
      }
   }
}
