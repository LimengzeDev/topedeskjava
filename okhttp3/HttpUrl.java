package okhttp3;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okio.Buffer;

@Metadata(
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 J2\u00020\u0001:\u0002IJBa\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b!J\r\u0010\u0011\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\"J\r\u0010\u0012\u001a\u00020\u0003H\u0007¢\u0006\u0002\b#J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0007¢\u0006\u0002\b$J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b%J\r\u0010\u0016\u001a\u00020\u0003H\u0007¢\u0006\u0002\b&J\u0013\u0010'\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u000f\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b)J\b\u0010*\u001a\u00020\bH\u0016J\r\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0002\b+J\u0006\u0010,\u001a\u00020-J\u0010\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\u0003J\r\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0002\b/J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0007¢\u0006\u0002\b0J\r\u0010\u001a\u001a\u00020\bH\u0007¢\u0006\u0002\b1J\r\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\b2J\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b3J\u0010\u00104\u001a\u0004\u0018\u00010\u00032\u0006\u00105\u001a\u00020\u0003J\u000e\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\bJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u0007¢\u0006\u0002\b8J\u0010\u00109\u001a\u0004\u0018\u00010\u00032\u0006\u00107\u001a\u00020\bJ\u0016\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n2\u0006\u00105\u001a\u00020\u0003J\r\u0010 \u001a\u00020\bH\u0007¢\u0006\u0002\b;J\u0006\u0010<\u001a\u00020\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u00002\u0006\u0010.\u001a\u00020\u0003J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b>J\b\u0010?\u001a\u00020\u0003H\u0016J\r\u0010@\u001a\u00020AH\u0007¢\u0006\u0002\bBJ\r\u0010C\u001a\u00020DH\u0007¢\u0006\u0002\b\rJ\b\u0010E\u001a\u0004\u0018\u00010\u0003J\r\u0010B\u001a\u00020AH\u0007¢\u0006\u0002\bFJ\r\u0010\r\u001a\u00020DH\u0007¢\u0006\u0002\bGJ\r\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\bHR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\n8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0016\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010R\u0015\u0010\f\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0010R\u0013\u0010\u0006\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0019R\u0013\u0010\u0005\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014R\u0011\u0010\u001a\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010R\u0018\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001fR\u0011\u0010 \u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b \u0010\u001bR\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u000e\u0010\r\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010¨\u0006K"},
   d2 = {"Lokhttp3/HttpUrl;", "", "scheme", "", "username", "password", "host", "port", "", "pathSegments", "", "queryNamesAndValues", "fragment", "url", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "encodedFragment", "()Ljava/lang/String;", "encodedPassword", "encodedPath", "encodedPathSegments", "()Ljava/util/List;", "encodedQuery", "encodedUsername", "isHttps", "", "()Z", "pathSize", "()I", "query", "queryParameterNames", "", "()Ljava/util/Set;", "querySize", "-deprecated_encodedFragment", "-deprecated_encodedPassword", "-deprecated_encodedPath", "-deprecated_encodedPathSegments", "-deprecated_encodedQuery", "-deprecated_encodedUsername", "equals", "other", "-deprecated_fragment", "hashCode", "-deprecated_host", "newBuilder", "Lokhttp3/HttpUrl$Builder;", "link", "-deprecated_password", "-deprecated_pathSegments", "-deprecated_pathSize", "-deprecated_port", "-deprecated_query", "queryParameter", "name", "queryParameterName", "index", "-deprecated_queryParameterNames", "queryParameterValue", "queryParameterValues", "-deprecated_querySize", "redact", "resolve", "-deprecated_scheme", "toString", "toUri", "Ljava/net/URI;", "uri", "toUrl", "Ljava/net/URL;", "topPrivateDomain", "-deprecated_uri", "-deprecated_url", "-deprecated_username", "Builder", "Companion", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HttpUrl {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String FORM_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#&!$(),~";
   public static final String FRAGMENT_ENCODE_SET = "";
   public static final String FRAGMENT_ENCODE_SET_URI = " \"#<>\\^`{|}";
   private static final char[] HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
   public static final String PASSWORD_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
   public static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";
   public static final String PATH_SEGMENT_ENCODE_SET_URI = "[]";
   public static final String QUERY_COMPONENT_ENCODE_SET = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";
   public static final String QUERY_COMPONENT_ENCODE_SET_URI = "\\^`{|}";
   public static final String QUERY_COMPONENT_REENCODE_SET = " \"'<>#&=";
   public static final String QUERY_ENCODE_SET = " \"'<>#";
   public static final String USERNAME_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
   private final String fragment;
   private final String host;
   private final boolean isHttps;
   private final String password;
   private final List<String> pathSegments;
   private final int port;
   private final List<String> queryNamesAndValues;
   private final String scheme;
   private final String url;
   private final String username;

   public HttpUrl(String var1, String var2, String var3, String var4, int var5, List<String> var6, List<String> var7, String var8, String var9) {
      Intrinsics.checkNotNullParameter(var1, "scheme");
      Intrinsics.checkNotNullParameter(var2, "username");
      Intrinsics.checkNotNullParameter(var3, "password");
      Intrinsics.checkNotNullParameter(var4, "host");
      Intrinsics.checkNotNullParameter(var6, "pathSegments");
      Intrinsics.checkNotNullParameter(var9, "url");
      super();
      this.scheme = var1;
      this.username = var2;
      this.password = var3;
      this.host = var4;
      this.port = var5;
      this.pathSegments = var6;
      this.queryNamesAndValues = var7;
      this.fragment = var8;
      this.url = var9;
      this.isHttps = Intrinsics.areEqual(var1, "https");
   }

   @JvmStatic
   public static final int defaultPort(String var0) {
      return Companion.defaultPort(var0);
   }

   @JvmStatic
   public static final HttpUrl get(String var0) {
      return Companion.get(var0);
   }

   @JvmStatic
   public static final HttpUrl get(URI var0) {
      return Companion.get(var0);
   }

   @JvmStatic
   public static final HttpUrl get(URL var0) {
      return Companion.get(var0);
   }

   @JvmStatic
   public static final HttpUrl parse(String var0) {
      return Companion.parse(var0);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "encodedFragment",
   imports = {}
)
   )
   public final String _deprecated_encodedFragment/* $FF was: -deprecated_encodedFragment*/() {
      return this.encodedFragment();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "encodedPassword",
   imports = {}
)
   )
   public final String _deprecated_encodedPassword/* $FF was: -deprecated_encodedPassword*/() {
      return this.encodedPassword();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "encodedPath",
   imports = {}
)
   )
   public final String _deprecated_encodedPath/* $FF was: -deprecated_encodedPath*/() {
      return this.encodedPath();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "encodedPathSegments",
   imports = {}
)
   )
   public final List<String> _deprecated_encodedPathSegments/* $FF was: -deprecated_encodedPathSegments*/() {
      return this.encodedPathSegments();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "encodedQuery",
   imports = {}
)
   )
   public final String _deprecated_encodedQuery/* $FF was: -deprecated_encodedQuery*/() {
      return this.encodedQuery();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "encodedUsername",
   imports = {}
)
   )
   public final String _deprecated_encodedUsername/* $FF was: -deprecated_encodedUsername*/() {
      return this.encodedUsername();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "fragment",
   imports = {}
)
   )
   public final String _deprecated_fragment/* $FF was: -deprecated_fragment*/() {
      return this.fragment;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "host",
   imports = {}
)
   )
   public final String _deprecated_host/* $FF was: -deprecated_host*/() {
      return this.host;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "password",
   imports = {}
)
   )
   public final String _deprecated_password/* $FF was: -deprecated_password*/() {
      return this.password;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "pathSegments",
   imports = {}
)
   )
   public final List<String> _deprecated_pathSegments/* $FF was: -deprecated_pathSegments*/() {
      return this.pathSegments;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "pathSize",
   imports = {}
)
   )
   public final int _deprecated_pathSize/* $FF was: -deprecated_pathSize*/() {
      return this.pathSize();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "port",
   imports = {}
)
   )
   public final int _deprecated_port/* $FF was: -deprecated_port*/() {
      return this.port;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "query",
   imports = {}
)
   )
   public final String _deprecated_query/* $FF was: -deprecated_query*/() {
      return this.query();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "queryParameterNames",
   imports = {}
)
   )
   public final Set<String> _deprecated_queryParameterNames/* $FF was: -deprecated_queryParameterNames*/() {
      return this.queryParameterNames();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "querySize",
   imports = {}
)
   )
   public final int _deprecated_querySize/* $FF was: -deprecated_querySize*/() {
      return this.querySize();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "scheme",
   imports = {}
)
   )
   public final String _deprecated_scheme/* $FF was: -deprecated_scheme*/() {
      return this.scheme;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to toUri()",
      replaceWith = @ReplaceWith(
   expression = "toUri()",
   imports = {}
)
   )
   public final URI _deprecated_uri/* $FF was: -deprecated_uri*/() {
      return this.uri();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to toUrl()",
      replaceWith = @ReplaceWith(
   expression = "toUrl()",
   imports = {}
)
   )
   public final URL _deprecated_url/* $FF was: -deprecated_url*/() {
      return this.url();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "username",
   imports = {}
)
   )
   public final String _deprecated_username/* $FF was: -deprecated_username*/() {
      return this.username;
   }

   public final String encodedFragment() {
      if (this.fragment == null) {
         return null;
      } else {
         int var1 = StringsKt.indexOf$default((CharSequence)this.url, '#', 0, false, 6, (Object)null);
         String var2 = this.url.substring(var1 + 1);
         Intrinsics.checkNotNullExpressionValue(var2, "this as java.lang.String).substring(startIndex)");
         return var2;
      }
   }

   public final String encodedPassword() {
      boolean var1;
      if (((CharSequence)this.password).length() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         return "";
      } else {
         int var4 = StringsKt.indexOf$default((CharSequence)this.url, ':', this.scheme.length() + 3, false, 4, (Object)null);
         int var2 = StringsKt.indexOf$default((CharSequence)this.url, '@', 0, false, 6, (Object)null);
         String var3 = this.url.substring(var4 + 1, var2);
         Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String…ing(startIndex, endIndex)");
         return var3;
      }
   }

   public final String encodedPath() {
      int var2 = StringsKt.indexOf$default((CharSequence)this.url, '/', this.scheme.length() + 3, false, 4, (Object)null);
      String var3 = this.url;
      int var1 = Util.delimiterOffset(var3, "?#", var2, var3.length());
      var3 = this.url.substring(var2, var1);
      Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String…ing(startIndex, endIndex)");
      return var3;
   }

   public final List<String> encodedPathSegments() {
      int var1 = StringsKt.indexOf$default((CharSequence)this.url, '/', this.scheme.length() + 3, false, 4, (Object)null);
      String var4 = this.url;
      int var2 = Util.delimiterOffset(var4, "?#", var1, var4.length());
      List var5 = (List)(new ArrayList());

      while(var1 < var2) {
         int var3 = var1 + 1;
         var1 = Util.delimiterOffset(this.url, '/', var3, var2);
         var4 = this.url.substring(var3, var1);
         Intrinsics.checkNotNullExpressionValue(var4, "this as java.lang.String…ing(startIndex, endIndex)");
         var5.add(var4);
      }

      return var5;
   }

   public final String encodedQuery() {
      if (this.queryNamesAndValues == null) {
         return null;
      } else {
         int var1 = StringsKt.indexOf$default((CharSequence)this.url, '?', 0, false, 6, (Object)null) + 1;
         String var3 = this.url;
         int var2 = Util.delimiterOffset(var3, '#', var1, var3.length());
         var3 = this.url.substring(var1, var2);
         Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String…ing(startIndex, endIndex)");
         return var3;
      }
   }

   public final String encodedUsername() {
      boolean var1;
      if (((CharSequence)this.username).length() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         return "";
      } else {
         int var2 = this.scheme.length() + 3;
         String var3 = this.url;
         int var4 = Util.delimiterOffset(var3, ":@", var2, var3.length());
         var3 = this.url.substring(var2, var4);
         Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String…ing(startIndex, endIndex)");
         return var3;
      }
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof HttpUrl && Intrinsics.areEqual(((HttpUrl)var1).url, this.url)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final String fragment() {
      return this.fragment;
   }

   public int hashCode() {
      return this.url.hashCode();
   }

   public final String host() {
      return this.host;
   }

   public final boolean isHttps() {
      return this.isHttps;
   }

   public final Builder newBuilder() {
      Builder var2 = new Builder();
      var2.setScheme$okhttp(this.scheme);
      var2.setEncodedUsername$okhttp(this.encodedUsername());
      var2.setEncodedPassword$okhttp(this.encodedPassword());
      var2.setHost$okhttp(this.host);
      int var1;
      if (this.port != Companion.defaultPort(this.scheme)) {
         var1 = this.port;
      } else {
         var1 = -1;
      }

      var2.setPort$okhttp(var1);
      var2.getEncodedPathSegments$okhttp().clear();
      var2.getEncodedPathSegments$okhttp().addAll((Collection)this.encodedPathSegments());
      var2.encodedQuery(this.encodedQuery());
      var2.setEncodedFragment$okhttp(this.encodedFragment());
      return var2;
   }

   public final Builder newBuilder(String var1) {
      Intrinsics.checkNotNullParameter(var1, "link");

      Builder var2;
      Builder var4;
      try {
         var2 = new Builder();
         var4 = var2.parse$okhttp(this, var1);
      } catch (IllegalArgumentException var3) {
         var4 = null;
         var2 = (Builder)null;
      }

      return var4;
   }

   public final String password() {
      return this.password;
   }

   public final List<String> pathSegments() {
      return this.pathSegments;
   }

   public final int pathSize() {
      return this.pathSegments.size();
   }

   public final int port() {
      return this.port;
   }

   public final String query() {
      if (this.queryNamesAndValues == null) {
         return null;
      } else {
         StringBuilder var1 = new StringBuilder();
         Companion.toQueryString$okhttp(this.queryNamesAndValues, var1);
         return var1.toString();
      }
   }

   public final String queryParameter(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      List var6 = this.queryNamesAndValues;
      if (var6 == null) {
         return null;
      } else {
         int var2;
         int var3;
         int var4;
         int var5;
         label36: {
            IntProgression var7 = RangesKt.step((IntProgression)RangesKt.until(0, var6.size()), 2);
            var3 = var7.getFirst();
            var4 = var7.getLast();
            var5 = var7.getStep();
            if (var5 > 0) {
               var2 = var3;
               if (var3 <= var4) {
                  break label36;
               }
            }

            if (var5 >= 0 || var4 > var3) {
               return null;
            }
         }

         for(var2 = var3; !Intrinsics.areEqual(var1, this.queryNamesAndValues.get(var2)); var2 += var5) {
            if (var2 == var4) {
               return null;
            }
         }

         return (String)this.queryNamesAndValues.get(var2 + 1);
      }
   }

   public final String queryParameterName(int var1) {
      List var2 = this.queryNamesAndValues;
      if (var2 != null) {
         Object var3 = var2.get(var1 * 2);
         Intrinsics.checkNotNull(var3);
         return (String)var3;
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public final Set<String> queryParameterNames() {
      if (this.queryNamesAndValues == null) {
         return SetsKt.emptySet();
      } else {
         LinkedHashSet var5;
         label28: {
            int var1;
            int var3;
            int var4;
            label32: {
               var5 = new LinkedHashSet();
               IntProgression var6 = RangesKt.step((IntProgression)RangesKt.until(0, this.queryNamesAndValues.size()), 2);
               int var2 = var6.getFirst();
               var3 = var6.getLast();
               var4 = var6.getStep();
               if (var4 > 0) {
                  var1 = var2;
                  if (var2 <= var3) {
                     break label32;
                  }
               }

               if (var4 >= 0 || var3 > var2) {
                  break label28;
               }

               var1 = var2;
            }

            while(true) {
               Object var8 = this.queryNamesAndValues.get(var1);
               Intrinsics.checkNotNull(var8);
               var5.add(var8);
               if (var1 == var3) {
                  break;
               }

               var1 += var4;
            }
         }

         Set var7 = Collections.unmodifiableSet((Set)var5);
         Intrinsics.checkNotNullExpressionValue(var7, "unmodifiableSet(result)");
         return var7;
      }
   }

   public final String queryParameterValue(int var1) {
      List var2 = this.queryNamesAndValues;
      if (var2 != null) {
         return (String)var2.get(var1 * 2 + 1);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public final List<String> queryParameterValues(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      if (this.queryNamesAndValues == null) {
         return CollectionsKt.emptyList();
      } else {
         List var6;
         label32: {
            int var2;
            int var4;
            int var5;
            label36: {
               var6 = (List)(new ArrayList());
               IntProgression var7 = RangesKt.step((IntProgression)RangesKt.until(0, this.queryNamesAndValues.size()), 2);
               int var3 = var7.getFirst();
               var4 = var7.getLast();
               var5 = var7.getStep();
               if (var5 > 0) {
                  var2 = var3;
                  if (var3 <= var4) {
                     break label36;
                  }
               }

               if (var5 >= 0 || var4 > var3) {
                  break label32;
               }

               var2 = var3;
            }

            while(true) {
               if (Intrinsics.areEqual(var1, this.queryNamesAndValues.get(var2))) {
                  var6.add(this.queryNamesAndValues.get(var2 + 1));
               }

               if (var2 == var4) {
                  break;
               }

               var2 += var5;
            }
         }

         List var8 = Collections.unmodifiableList(var6);
         Intrinsics.checkNotNullExpressionValue(var8, "unmodifiableList(result)");
         return var8;
      }
   }

   public final int querySize() {
      List var2 = this.queryNamesAndValues;
      int var1;
      if (var2 != null) {
         var1 = var2.size() / 2;
      } else {
         var1 = 0;
      }

      return var1;
   }

   public final String redact() {
      Builder var1 = this.newBuilder("/...");
      Intrinsics.checkNotNull(var1);
      return var1.username("").password("").build().toString();
   }

   public final HttpUrl resolve(String var1) {
      Intrinsics.checkNotNullParameter(var1, "link");
      Builder var2 = this.newBuilder(var1);
      HttpUrl var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.build();
      }

      return var3;
   }

   public final String scheme() {
      return this.scheme;
   }

   public String toString() {
      return this.url;
   }

   public final String topPrivateDomain() {
      String var1;
      if (Util.canParseAsIpAddress(this.host)) {
         var1 = null;
         String var2 = (String)null;
      } else {
         var1 = PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(this.host);
      }

      return var1;
   }

   public final URI uri() {
      String var3 = this.newBuilder().reencodeForUri$okhttp().toString();

      URI var6;
      try {
         var6 = new URI(var3);
      } catch (URISyntaxException var5) {
         try {
            CharSequence var1 = (CharSequence)var3;
            Regex var7 = new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
            var6 = URI.create(var7.replace(var1, ""));
         } catch (Exception var4) {
            throw new RuntimeException((Throwable)var5);
         }

         Intrinsics.checkNotNullExpressionValue(var6, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
      }

      return var6;
   }

   public final URL url() {
      try {
         URL var1 = new URL(this.url);
         return var1;
      } catch (MalformedURLException var2) {
         throw new RuntimeException((Throwable)var2);
      }
   }

   public final String username() {
      return this.username;
   }

   @Metadata(
      d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0017\u0018\u0000 V2\u00020\u0001:\u0001VB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004J\u0018\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0004J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0004J\u000e\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0004J\u0018\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020.H\u0002J\u0018\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00042\b\u00101\u001a\u0004\u0018\u00010\u0004J\u0006\u00102\u001a\u000203J\b\u00104\u001a\u00020\u001bH\u0002J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004J\u000e\u00105\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0004J\u0010\u00106\u001a\u00020\u00002\b\u00106\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0004J\u0010\u00107\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0004J\u0010\u00108\u001a\u00020.2\u0006\u00109\u001a\u00020\u0004H\u0002J\u0010\u0010:\u001a\u00020.2\u0006\u00109\u001a\u00020\u0004H\u0002J\u001f\u0010;\u001a\u00020\u00002\b\u0010<\u001a\u0004\u0018\u0001032\u0006\u00109\u001a\u00020\u0004H\u0000¢\u0006\u0002\b=J\u000e\u0010>\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0004J\b\u0010?\u001a\u00020@H\u0002J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001bJ0\u0010A\u001a\u00020@2\u0006\u00109\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020.2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u0010E\u001a\u00020\u00002\b\u0010E\u001a\u0004\u0018\u00010\u0004J\r\u0010F\u001a\u00020\u0000H\u0000¢\u0006\u0002\bGJ\u0010\u0010H\u001a\u00020@2\u0006\u0010I\u001a\u00020\u0004H\u0002J\u000e\u0010J\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0004J\u000e\u0010K\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u0004J\u000e\u0010L\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u001bJ \u0010N\u001a\u00020@2\u0006\u00109\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u001bH\u0002J\u000e\u0010 \u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0004J\u0016\u0010P\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u0004J\u0018\u0010Q\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0004J\u0016\u0010R\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u0004J\u0018\u0010S\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00042\b\u00101\u001a\u0004\u0018\u00010\u0004J\b\u0010T\u001a\u00020\u0004H\u0016J\u000e\u0010U\u001a\u00020\u00002\u0006\u0010U\u001a\u00020\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\rX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\rX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\bR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR\u001a\u0010\u001a\u001a\u00020\u001bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\b¨\u0006W"},
      d2 = {"Lokhttp3/HttpUrl$Builder;", "", "()V", "encodedFragment", "", "getEncodedFragment$okhttp", "()Ljava/lang/String;", "setEncodedFragment$okhttp", "(Ljava/lang/String;)V", "encodedPassword", "getEncodedPassword$okhttp", "setEncodedPassword$okhttp", "encodedPathSegments", "", "getEncodedPathSegments$okhttp", "()Ljava/util/List;", "encodedQueryNamesAndValues", "getEncodedQueryNamesAndValues$okhttp", "setEncodedQueryNamesAndValues$okhttp", "(Ljava/util/List;)V", "encodedUsername", "getEncodedUsername$okhttp", "setEncodedUsername$okhttp", "host", "getHost$okhttp", "setHost$okhttp", "port", "", "getPort$okhttp", "()I", "setPort$okhttp", "(I)V", "scheme", "getScheme$okhttp", "setScheme$okhttp", "addEncodedPathSegment", "encodedPathSegment", "addEncodedPathSegments", "addEncodedQueryParameter", "encodedName", "encodedValue", "addPathSegment", "pathSegment", "addPathSegments", "pathSegments", "alreadyEncoded", "", "addQueryParameter", "name", "value", "build", "Lokhttp3/HttpUrl;", "effectivePort", "encodedPath", "encodedQuery", "fragment", "isDot", "input", "isDotDot", "parse", "base", "parse$okhttp", "password", "pop", "", "push", "pos", "limit", "addTrailingSlash", "query", "reencodeForUri", "reencodeForUri$okhttp", "removeAllCanonicalQueryParameters", "canonicalName", "removeAllEncodedQueryParameters", "removeAllQueryParameters", "removePathSegment", "index", "resolvePath", "startPos", "setEncodedPathSegment", "setEncodedQueryParameter", "setPathSegment", "setQueryParameter", "toString", "username", "Companion", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Builder {
      public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
      public static final String INVALID_HOST = "Invalid URL host";
      private String encodedFragment;
      private String encodedPassword = "";
      private final List<String> encodedPathSegments;
      private List<String> encodedQueryNamesAndValues;
      private String encodedUsername = "";
      private String host;
      private int port = -1;
      private String scheme;

      public Builder() {
         List var1 = (List)(new ArrayList());
         this.encodedPathSegments = var1;
         var1.add("");
      }

      private final Builder addPathSegments(String var1, boolean var2) {
         Builder var6 = (Builder)this;
         int var3 = 0;

         int var4;
         do {
            var4 = Util.delimiterOffset(var1, "/\\", var3, var1.length());
            boolean var5;
            if (var4 < var1.length()) {
               var5 = true;
            } else {
               var5 = false;
            }

            this.push(var1, var3, var4, var5, var2);
            ++var4;
            var3 = var4;
         } while(var4 <= var1.length());

         return this;
      }

      private final int effectivePort() {
         int var1 = this.port;
         if (var1 == -1) {
            Companion var3 = HttpUrl.Companion;
            String var2 = this.scheme;
            Intrinsics.checkNotNull(var2);
            var1 = var3.defaultPort(var2);
         }

         return var1;
      }

      private final boolean isDot(String var1) {
         boolean var4 = Intrinsics.areEqual(var1, ".");
         boolean var3 = true;
         boolean var2 = var3;
         if (!var4) {
            if (StringsKt.equals(var1, "%2e", true)) {
               var2 = var3;
            } else {
               var2 = false;
            }
         }

         return var2;
      }

      private final boolean isDotDot(String var1) {
         boolean var4 = Intrinsics.areEqual(var1, "..");
         boolean var3 = true;
         boolean var2 = var3;
         if (!var4) {
            var2 = var3;
            if (!StringsKt.equals(var1, "%2e.", true)) {
               var2 = var3;
               if (!StringsKt.equals(var1, ".%2e", true)) {
                  if (StringsKt.equals(var1, "%2e%2e", true)) {
                     var2 = var3;
                  } else {
                     var2 = false;
                  }
               }
            }
         }

         return var2;
      }

      private final void pop() {
         List var2 = this.encodedPathSegments;
         boolean var1;
         if (((CharSequence)((String)var2.remove(var2.size() - 1))).length() == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1 && ((Collection)this.encodedPathSegments).isEmpty() ^ true) {
            var2 = this.encodedPathSegments;
            var2.set(var2.size() - 1, "");
         } else {
            this.encodedPathSegments.add("");
         }

      }

      private final void push(String var1, int var2, int var3, boolean var4, boolean var5) {
         var1 = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, var2, var3, " \"<>^`{}|/\\?#", var5, false, false, false, (Charset)null, 240, (Object)null);
         if (!this.isDot(var1)) {
            if (this.isDotDot(var1)) {
               this.pop();
            } else {
               List var6 = this.encodedPathSegments;
               boolean var7;
               if (((CharSequence)var6.get(var6.size() - 1)).length() == 0) {
                  var7 = true;
               } else {
                  var7 = false;
               }

               if (var7) {
                  var6 = this.encodedPathSegments;
                  var6.set(var6.size() - 1, var1);
               } else {
                  this.encodedPathSegments.add(var1);
               }

               if (var4) {
                  this.encodedPathSegments.add("");
               }

            }
         }
      }

      private final void removeAllCanonicalQueryParameters(String var1) {
         List var4 = this.encodedQueryNamesAndValues;
         Intrinsics.checkNotNull(var4);
         int var2 = var4.size() - 2;
         int var3 = ProgressionUtilKt.getProgressionLastElement(var2, 0, -2);
         if (var3 <= var2) {
            while(true) {
               var4 = this.encodedQueryNamesAndValues;
               Intrinsics.checkNotNull(var4);
               if (Intrinsics.areEqual(var1, var4.get(var2))) {
                  var4 = this.encodedQueryNamesAndValues;
                  Intrinsics.checkNotNull(var4);
                  var4.remove(var2 + 1);
                  var4 = this.encodedQueryNamesAndValues;
                  Intrinsics.checkNotNull(var4);
                  var4.remove(var2);
                  var4 = this.encodedQueryNamesAndValues;
                  Intrinsics.checkNotNull(var4);
                  if (var4.isEmpty()) {
                     this.encodedQueryNamesAndValues = null;
                     return;
                  }
               }

               if (var2 == var3) {
                  break;
               }

               var2 -= 2;
            }
         }

      }

      private final void resolvePath(String var1, int var2, int var3) {
         if (var2 != var3) {
            int var4 = var1.charAt(var2);
            if (var4 != 47 && var4 != 92) {
               List var6 = this.encodedPathSegments;
               var6.set(var6.size() - 1, "");
            } else {
               this.encodedPathSegments.clear();
               this.encodedPathSegments.add("");
               ++var2;
            }

            while(var2 < var3) {
               var4 = Util.delimiterOffset(var1, "/\\", var2, var3);
               boolean var5;
               if (var4 < var3) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               this.push(var1, var2, var4, var5, true);
               var2 = var4;
               if (var5) {
                  var2 = var4 + 1;
               }
            }

         }
      }

      public final Builder addEncodedPathSegment(String var1) {
         Intrinsics.checkNotNullParameter(var1, "encodedPathSegment");
         Builder var2 = (Builder)this;
         this.push(var1, 0, var1.length(), false, true);
         return this;
      }

      public final Builder addEncodedPathSegments(String var1) {
         Intrinsics.checkNotNullParameter(var1, "encodedPathSegments");
         return this.addPathSegments(var1, true);
      }

      public final Builder addEncodedQueryParameter(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "encodedName");
         Builder var3 = (Builder)this;
         if (this.getEncodedQueryNamesAndValues$okhttp() == null) {
            this.setEncodedQueryNamesAndValues$okhttp((List)(new ArrayList()));
         }

         List var4 = this.getEncodedQueryNamesAndValues$okhttp();
         Intrinsics.checkNotNull(var4);
         var4.add(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, 0, 0, " \"'<>#&=", true, false, true, false, (Charset)null, 211, (Object)null));
         var4 = this.getEncodedQueryNamesAndValues$okhttp();
         Intrinsics.checkNotNull(var4);
         if (var2 == null) {
            var1 = null;
         } else {
            var1 = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var2, 0, 0, " \"'<>#&=", true, false, true, false, (Charset)null, 211, (Object)null);
         }

         var4.add(var1);
         return this;
      }

      public final Builder addPathSegment(String var1) {
         Intrinsics.checkNotNullParameter(var1, "pathSegment");
         Builder var2 = (Builder)this;
         this.push(var1, 0, var1.length(), false, false);
         return this;
      }

      public final Builder addPathSegments(String var1) {
         Intrinsics.checkNotNullParameter(var1, "pathSegments");
         return this.addPathSegments(var1, false);
      }

      public final Builder addQueryParameter(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Builder var3 = (Builder)this;
         if (this.getEncodedQueryNamesAndValues$okhttp() == null) {
            this.setEncodedQueryNamesAndValues$okhttp((List)(new ArrayList()));
         }

         List var4 = this.getEncodedQueryNamesAndValues$okhttp();
         Intrinsics.checkNotNull(var4);
         var4.add(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, (Charset)null, 219, (Object)null));
         var4 = this.getEncodedQueryNamesAndValues$okhttp();
         Intrinsics.checkNotNull(var4);
         if (var2 == null) {
            var1 = null;
         } else {
            var1 = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var2, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, (Charset)null, 219, (Object)null);
         }

         var4.add(var1);
         return this;
      }

      public final HttpUrl build() {
         String var7 = this.scheme;
         if (var7 == null) {
            throw new IllegalStateException("scheme == null");
         } else {
            String var4 = HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, this.encodedUsername, 0, 0, false, 7, (Object)null);
            String var6 = HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, this.encodedPassword, 0, 0, false, 7, (Object)null);
            String var5 = this.host;
            if (var5 == null) {
               throw new IllegalStateException("host == null");
            } else {
               int var1 = this.effectivePort();
               Iterable var3 = (Iterable)this.encodedPathSegments;
               Collection var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
               Iterator var8 = var3.iterator();

               String var13;
               while(var8.hasNext()) {
                  var13 = (String)var8.next();
                  var2.add(HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, var13, 0, 0, false, 7, (Object)null));
               }

               List var15 = (List)var2;
               List var11 = this.encodedQueryNamesAndValues;
               var13 = null;
               if (var11 == null) {
                  var11 = null;
               } else {
                  Iterable var12 = (Iterable)var11;
                  Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var12, 10)));

                  String var14;
                  for(Iterator var10 = var12.iterator(); var10.hasNext(); var9.add(var14)) {
                     var14 = (String)var10.next();
                     if (var14 == null) {
                        var14 = null;
                     } else {
                        var14 = HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, var14, 0, 0, true, 3, (Object)null);
                     }
                  }

                  var11 = (List)var9;
               }

               String var16 = this.encodedFragment;
               if (var16 != null) {
                  var13 = HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, var16, 0, 0, false, 7, (Object)null);
               }

               return new HttpUrl(var7, var4, var6, var5, var1, var15, var11, var13, this.toString());
            }
         }
      }

      public final Builder encodedFragment(String var1) {
         Builder var2 = (Builder)this;
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, 0, 0, "", true, false, false, true, (Charset)null, 179, (Object)null);
         }

         this.setEncodedFragment$okhttp(var1);
         return this;
      }

      public final Builder encodedPassword(String var1) {
         Intrinsics.checkNotNullParameter(var1, "encodedPassword");
         Builder var2 = (Builder)this;
         this.setEncodedPassword$okhttp(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, (Charset)null, 243, (Object)null));
         return this;
      }

      public final Builder encodedPath(String var1) {
         Intrinsics.checkNotNullParameter(var1, "encodedPath");
         Builder var2 = (Builder)this;
         if (StringsKt.startsWith$default(var1, "/", false, 2, (Object)null)) {
            this.resolvePath(var1, 0, var1.length());
            return this;
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("unexpected encodedPath: ", var1).toString());
         }
      }

      public final Builder encodedQuery(String var1) {
         Builder var2 = (Builder)this;
         var2 = null;
         List var3;
         if (var1 == null) {
            var3 = var2;
         } else {
            var1 = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, 0, 0, " \"'<>#", true, false, true, false, (Charset)null, 211, (Object)null);
            if (var1 == null) {
               var3 = var2;
            } else {
               var3 = HttpUrl.Companion.toQueryNamesAndValues$okhttp(var1);
            }
         }

         this.setEncodedQueryNamesAndValues$okhttp(var3);
         return this;
      }

      public final Builder encodedUsername(String var1) {
         Intrinsics.checkNotNullParameter(var1, "encodedUsername");
         Builder var2 = (Builder)this;
         this.setEncodedUsername$okhttp(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, (Charset)null, 243, (Object)null));
         return this;
      }

      public final Builder fragment(String var1) {
         Builder var2 = (Builder)this;
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, 0, 0, "", false, false, false, true, (Charset)null, 187, (Object)null);
         }

         this.setEncodedFragment$okhttp(var1);
         return this;
      }

      public final String getEncodedFragment$okhttp() {
         return this.encodedFragment;
      }

      public final String getEncodedPassword$okhttp() {
         return this.encodedPassword;
      }

      public final List<String> getEncodedPathSegments$okhttp() {
         return this.encodedPathSegments;
      }

      public final List<String> getEncodedQueryNamesAndValues$okhttp() {
         return this.encodedQueryNamesAndValues;
      }

      public final String getEncodedUsername$okhttp() {
         return this.encodedUsername;
      }

      public final String getHost$okhttp() {
         return this.host;
      }

      public final int getPort$okhttp() {
         return this.port;
      }

      public final String getScheme$okhttp() {
         return this.scheme;
      }

      public final Builder host(String var1) {
         Intrinsics.checkNotNullParameter(var1, "host");
         Builder var2 = (Builder)this;
         String var3 = HostnamesKt.toCanonicalHost(HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, var1, 0, 0, false, 7, (Object)null));
         if (var3 != null) {
            this.setHost$okhttp(var3);
            return this;
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("unexpected host: ", var1));
         }
      }

      public final Builder parse$okhttp(HttpUrl var1, String var2) {
         String var9 = var2;
         Intrinsics.checkNotNullParameter(var2, "input");
         int var3 = Util.indexOfFirstNonAsciiWhitespace$default(var2, 0, 0, 3, (Object)null);
         int var5 = Util.indexOfLastNonAsciiWhitespace$default(var2, var3, 0, 2, (Object)null);
         Companion var11 = Companion;
         int var4 = var11.schemeDelimiterOffset(var2, var3, var5);
         String var10 = "this as java.lang.String…ing(startIndex, endIndex)";
         String var13;
         if (var4 != -1) {
            if (StringsKt.startsWith(var2, "https:", var3, true)) {
               this.scheme = "https";
               var3 += 6;
            } else {
               if (!StringsKt.startsWith(var2, "http:", var3, true)) {
                  StringBuilder var12 = new StringBuilder();
                  var12.append("Expected URL scheme 'http' or 'https' but was '");
                  var2 = var2.substring(0, var4);
                  Intrinsics.checkNotNullExpressionValue(var2, "this as java.lang.String…ing(startIndex, endIndex)");
                  var12.append(var2);
                  var12.append('\'');
                  throw new IllegalArgumentException(var12.toString());
               }

               this.scheme = "http";
               var3 += 5;
            }
         } else {
            if (var1 == null) {
               var13 = var2;
               if (var2.length() > 6) {
                  var13 = Intrinsics.stringPlus(StringsKt.take(var2, 6), "...");
               }

               throw new IllegalArgumentException(Intrinsics.stringPlus("Expected URL scheme 'http' or 'https' but no scheme was found for ", var13));
            }

            this.scheme = var1.scheme();
         }

         var4 = var11.slashCount(var2, var3, var5);
         if (var4 < 2 && var1 != null && Intrinsics.areEqual(var1.scheme(), this.scheme)) {
            this.encodedUsername = var1.encodedUsername();
            this.encodedPassword = var1.encodedPassword();
            this.host = var1.host();
            this.port = var1.port();
            this.encodedPathSegments.clear();
            this.encodedPathSegments.addAll((Collection)var1.encodedPathSegments());
            if (var3 == var5 || var2.charAt(var3) == '#') {
               this.encodedQuery(var1.encodedQuery());
            }

            var4 = var3;
            var3 = var5;
         } else {
            int var7 = var3 + var4;
            boolean var15 = false;
            boolean var6 = false;
            var3 = var5;
            var13 = var10;
            var5 = var7;

            while(true) {
               int var8 = Util.delimiterOffset(var9, "@/\\?#", var5, var3);
               if (var8 != var3) {
                  var7 = var9.charAt(var8);
               } else {
                  var7 = -1;
               }

               String var18;
               if (var7 == -1 || var7 == 35 || var7 == 47 || var7 == 92 || var7 == 63) {
                  Companion var19 = Companion;
                  int var16 = var19.portColonOffset(var9, var5, var8);
                  var7 = var16 + 1;
                  StringBuilder var14;
                  if (var7 < var8) {
                     this.host = HostnamesKt.toCanonicalHost(HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, var2, var5, var16, false, 4, (Object)null));
                     var4 = var19.parsePort(var9, var7, var8);
                     this.port = var4;
                     if (var4 != -1) {
                        var15 = true;
                     } else {
                        var15 = false;
                     }

                     if (!var15) {
                        var14 = new StringBuilder();
                        var14.append("Invalid URL port: \"");
                        var9 = var9.substring(var7, var8);
                        Intrinsics.checkNotNullExpressionValue(var9, var13);
                        var14.append(var9);
                        var14.append('"');
                        throw new IllegalArgumentException(var14.toString().toString());
                     }
                  } else {
                     this.host = HostnamesKt.toCanonicalHost(HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, var2, var5, var16, false, 4, (Object)null));
                     Companion var20 = HttpUrl.Companion;
                     var18 = this.scheme;
                     Intrinsics.checkNotNull(var18);
                     this.port = var20.defaultPort(var18);
                  }

                  if (this.host != null) {
                     var15 = true;
                  } else {
                     var15 = false;
                  }

                  if (!var15) {
                     var14 = new StringBuilder();
                     var14.append("Invalid URL host: \"");
                     var9 = var9.substring(var5, var16);
                     Intrinsics.checkNotNullExpressionValue(var9, var13);
                     var14.append(var9);
                     var14.append('"');
                     throw new IllegalArgumentException(var14.toString().toString());
                  }

                  var4 = var8;
                  break;
               }

               if (var7 == 64) {
                  StringBuilder var17;
                  if (!var15) {
                     var7 = Util.delimiterOffset(var9, ':', var5, var8);
                     var18 = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var2, var5, var7, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, (Charset)null, 240, (Object)null);
                     var10 = var18;
                     if (var6) {
                        var17 = new StringBuilder();
                        var17.append(this.encodedUsername);
                        var17.append("%40");
                        var17.append(var18);
                        var10 = var17.toString();
                     }

                     this.encodedUsername = var10;
                     if (var7 != var8) {
                        this.encodedPassword = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var2, var7 + 1, var8, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, (Charset)null, 240, (Object)null);
                        var15 = true;
                     }

                     var6 = true;
                  } else {
                     var17 = new StringBuilder();
                     var17.append(this.encodedPassword);
                     var17.append("%40");
                     var17.append(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var2, var5, var8, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, (Charset)null, 240, (Object)null));
                     this.encodedPassword = var17.toString();
                  }

                  var5 = var8 + 1;
               }
            }
         }

         var5 = Util.delimiterOffset(var9, "?#", var4, var3);
         this.resolvePath(var9, var4, var5);
         var4 = var5;
         if (var5 < var3) {
            var4 = var5;
            if (var9.charAt(var5) == '?') {
               var4 = Util.delimiterOffset(var9, '#', var5, var3);
               this.encodedQueryNamesAndValues = HttpUrl.Companion.toQueryNamesAndValues$okhttp(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var2, var5 + 1, var4, " \"'<>#", true, false, true, false, (Charset)null, 208, (Object)null));
            }
         }

         if (var4 < var3 && var9.charAt(var4) == '#') {
            this.encodedFragment = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var2, var4 + 1, var3, "", true, false, false, true, (Charset)null, 176, (Object)null);
         }

         return this;
      }

      public final Builder password(String var1) {
         Intrinsics.checkNotNullParameter(var1, "password");
         Builder var2 = (Builder)this;
         this.setEncodedPassword$okhttp(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, (Charset)null, 251, (Object)null));
         return this;
      }

      public final Builder port(int var1) {
         Builder var4 = (Builder)this;
         boolean var3 = false;
         boolean var2 = var3;
         if (1 <= var1) {
            var2 = var3;
            if (var1 < 65536) {
               var2 = true;
            }
         }

         if (var2) {
            this.setPort$okhttp(var1);
            return this;
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("unexpected port: ", var1).toString());
         }
      }

      public final Builder query(String var1) {
         Builder var2 = (Builder)this;
         var2 = null;
         List var3;
         if (var1 == null) {
            var3 = var2;
         } else {
            var1 = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, 0, 0, " \"'<>#", false, false, true, false, (Charset)null, 219, (Object)null);
            if (var1 == null) {
               var3 = var2;
            } else {
               var3 = HttpUrl.Companion.toQueryNamesAndValues$okhttp(var1);
            }
         }

         this.setEncodedQueryNamesAndValues$okhttp(var3);
         return this;
      }

      public final Builder reencodeForUri$okhttp() {
         Builder var4 = (Builder)this;
         String var7 = this.getHost$okhttp();
         Object var5 = null;
         if (var7 == null) {
            var7 = null;
         } else {
            CharSequence var8 = (CharSequence)var7;
            var7 = (new Regex("[\"<>^`{|}]")).replace(var8, "");
         }

         this.setHost$okhttp(var7);
         int var3 = this.getEncodedPathSegments$okhttp().size();
         byte var2 = 0;

         int var1;
         for(var1 = 0; var1 < var3; ++var1) {
            this.getEncodedPathSegments$okhttp().set(var1, HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, (String)this.getEncodedPathSegments$okhttp().get(var1), 0, 0, "[]", true, true, false, false, (Charset)null, 227, (Object)null));
         }

         List var6 = this.getEncodedQueryNamesAndValues$okhttp();
         if (var6 != null) {
            var3 = var6.size();

            for(var1 = var2; var1 < var3; ++var1) {
               var7 = (String)var6.get(var1);
               if (var7 == null) {
                  var7 = null;
               } else {
                  var7 = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var7, 0, 0, "\\^`{|}", true, true, true, false, (Charset)null, 195, (Object)null);
               }

               var6.set(var1, var7);
            }
         }

         var7 = this.getEncodedFragment$okhttp();
         if (var7 == null) {
            var7 = (String)var5;
         } else {
            var7 = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var7, 0, 0, " \"#<>\\^`{|}", true, true, false, true, (Charset)null, 163, (Object)null);
         }

         this.setEncodedFragment$okhttp(var7);
         return this;
      }

      public final Builder removeAllEncodedQueryParameters(String var1) {
         Intrinsics.checkNotNullParameter(var1, "encodedName");
         Builder var2 = (Builder)this;
         if (this.getEncodedQueryNamesAndValues$okhttp() == null) {
            return this;
         } else {
            this.removeAllCanonicalQueryParameters(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, 0, 0, " \"'<>#&=", true, false, true, false, (Charset)null, 211, (Object)null));
            return this;
         }
      }

      public final Builder removeAllQueryParameters(String var1) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Builder var2 = (Builder)this;
         if (this.getEncodedQueryNamesAndValues$okhttp() == null) {
            return this;
         } else {
            this.removeAllCanonicalQueryParameters(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, (Charset)null, 219, (Object)null));
            return this;
         }
      }

      public final Builder removePathSegment(int var1) {
         Builder var2 = (Builder)this;
         this.getEncodedPathSegments$okhttp().remove(var1);
         if (this.getEncodedPathSegments$okhttp().isEmpty()) {
            this.getEncodedPathSegments$okhttp().add("");
         }

         return this;
      }

      public final Builder scheme(String var1) {
         Intrinsics.checkNotNullParameter(var1, "scheme");
         Builder var2 = (Builder)this;
         if (StringsKt.equals(var1, "http", true)) {
            this.setScheme$okhttp("http");
         } else {
            if (!StringsKt.equals(var1, "https", true)) {
               throw new IllegalArgumentException(Intrinsics.stringPlus("unexpected scheme: ", var1));
            }

            this.setScheme$okhttp("https");
         }

         return this;
      }

      public final void setEncodedFragment$okhttp(String var1) {
         this.encodedFragment = var1;
      }

      public final void setEncodedPassword$okhttp(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.encodedPassword = var1;
      }

      public final Builder setEncodedPathSegment(int var1, String var2) {
         Intrinsics.checkNotNullParameter(var2, "encodedPathSegment");
         Builder var3 = (Builder)this;
         String var5 = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var2, 0, 0, " \"<>^`{}|/\\?#", true, false, false, false, (Charset)null, 243, (Object)null);
         this.getEncodedPathSegments$okhttp().set(var1, var5);
         boolean var4;
         if (!this.isDot(var5) && !this.isDotDot(var5)) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            return this;
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("unexpected path segment: ", var2).toString());
         }
      }

      public final void setEncodedQueryNamesAndValues$okhttp(List<String> var1) {
         this.encodedQueryNamesAndValues = var1;
      }

      public final Builder setEncodedQueryParameter(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "encodedName");
         Builder var3 = (Builder)this;
         this.removeAllEncodedQueryParameters(var1);
         this.addEncodedQueryParameter(var1, var2);
         return this;
      }

      public final void setEncodedUsername$okhttp(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.encodedUsername = var1;
      }

      public final void setHost$okhttp(String var1) {
         this.host = var1;
      }

      public final Builder setPathSegment(int var1, String var2) {
         Intrinsics.checkNotNullParameter(var2, "pathSegment");
         Builder var4 = (Builder)this;
         String var5 = HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var2, 0, 0, " \"<>^`{}|/\\?#", false, false, false, false, (Charset)null, 251, (Object)null);
         boolean var3;
         if (!this.isDot(var5) && !this.isDotDot(var5)) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            this.getEncodedPathSegments$okhttp().set(var1, var5);
            return this;
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("unexpected path segment: ", var2).toString());
         }
      }

      public final void setPort$okhttp(int var1) {
         this.port = var1;
      }

      public final Builder setQueryParameter(String var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Builder var3 = (Builder)this;
         this.removeAllQueryParameters(var1);
         this.addQueryParameter(var1, var2);
         return this;
      }

      public final void setScheme$okhttp(String var1) {
         this.scheme = var1;
      }

      public String toString() {
         StringBuilder var3 = new StringBuilder();
         if (this.getScheme$okhttp() != null) {
            var3.append(this.getScheme$okhttp());
            var3.append("://");
         } else {
            var3.append("//");
         }

         int var1 = ((CharSequence)this.getEncodedUsername$okhttp()).length();
         boolean var2 = true;
         boolean var6;
         if (var1 > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         label67: {
            if (!var6) {
               if (((CharSequence)this.getEncodedPassword$okhttp()).length() > 0) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               if (!var6) {
                  break label67;
               }
            }

            var3.append(this.getEncodedUsername$okhttp());
            if (((CharSequence)this.getEncodedPassword$okhttp()).length() > 0) {
               var6 = var2;
            } else {
               var6 = false;
            }

            if (var6) {
               var3.append(':');
               var3.append(this.getEncodedPassword$okhttp());
            }

            var3.append('@');
         }

         if (this.getHost$okhttp() != null) {
            String var4 = this.getHost$okhttp();
            Intrinsics.checkNotNull(var4);
            if (StringsKt.contains$default((CharSequence)var4, ':', false, 2, (Object)null)) {
               var3.append('[');
               var3.append(this.getHost$okhttp());
               var3.append(']');
            } else {
               var3.append(this.getHost$okhttp());
            }
         }

         if (this.getPort$okhttp() != -1 || this.getScheme$okhttp() != null) {
            label69: {
               var1 = this.effectivePort();
               if (this.getScheme$okhttp() != null) {
                  Companion var8 = HttpUrl.Companion;
                  String var5 = this.getScheme$okhttp();
                  Intrinsics.checkNotNull(var5);
                  if (var1 == var8.defaultPort(var5)) {
                     break label69;
                  }
               }

               var3.append(':');
               var3.append(var1);
            }
         }

         HttpUrl.Companion.toPathString$okhttp(this.getEncodedPathSegments$okhttp(), var3);
         if (this.getEncodedQueryNamesAndValues$okhttp() != null) {
            var3.append('?');
            Companion var10 = HttpUrl.Companion;
            List var9 = this.getEncodedQueryNamesAndValues$okhttp();
            Intrinsics.checkNotNull(var9);
            var10.toQueryString$okhttp(var9, var3);
         }

         if (this.getEncodedFragment$okhttp() != null) {
            var3.append('#');
            var3.append(this.getEncodedFragment$okhttp());
         }

         String var7 = var3.toString();
         Intrinsics.checkNotNullExpressionValue(var7, "StringBuilder().apply(builderAction).toString()");
         return var7;
      }

      public final Builder username(String var1) {
         Intrinsics.checkNotNullParameter(var1, "username");
         Builder var2 = (Builder)this;
         this.setEncodedUsername$okhttp(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, (Charset)null, 251, (Object)null));
         return this;
      }

      @Metadata(
         d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J \u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J \u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u001c\u0010\f\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006\r"},
         d2 = {"Lokhttp3/HttpUrl$Builder$Companion;", "", "()V", "INVALID_HOST", "", "parsePort", "", "input", "pos", "limit", "portColonOffset", "schemeDelimiterOffset", "slashCount", "okhttp"},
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

         private final int parsePort(String var1, int var2, int var3) {
            byte var4 = -1;

            int var5;
            try {
               var5 = Integer.parseInt(HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, var1, var2, var3, "", false, false, false, false, (Charset)null, 248, (Object)null));
            } catch (NumberFormatException var6) {
               var3 = var4;
               return var3;
            }

            boolean var8 = false;
            boolean var7 = var8;
            if (1 <= var5) {
               var7 = var8;
               if (var5 < 65536) {
                  var7 = true;
               }
            }

            var3 = var4;
            if (var7) {
               var3 = var5;
            }

            return var3;
         }

         private final int portColonOffset(String var1, int var2, int var3) {
            int var4;
            label25:
            for(; var2 < var3; var2 = var4 + 1) {
               char var5 = var1.charAt(var2);
               if (var5 == '[') {
                  var4 = var2;

                  do {
                     var2 = var4 + 1;
                     var4 = var2;
                     if (var2 >= var3) {
                        continue label25;
                     }

                     var4 = var2;
                  } while(var1.charAt(var2) != ']');

                  var4 = var2;
               } else {
                  var4 = var2;
                  if (var5 == ':') {
                     return var2;
                  }
               }
            }

            return var3;
         }

         private final int schemeDelimiterOffset(String var1, int var2, int var3) {
            byte var5 = -1;
            if (var3 - var2 < 2) {
               return -1;
            } else {
               char var6 = var1.charAt(var2);
               int var4;
               if (Intrinsics.compare(var6, 97) < 0 || Intrinsics.compare(var6, 122) > 0) {
                  var4 = var5;
                  if (Intrinsics.compare(var6, 65) < 0) {
                     return var4;
                  }

                  if (Intrinsics.compare(var6, 90) > 0) {
                     var4 = var5;
                     return var4;
                  }
               }

               ++var2;

               while(true) {
                  var4 = var5;
                  if (var2 >= var3) {
                     break;
                  }

                  char var7 = var1.charAt(var2);
                  boolean var9 = false;
                  boolean var8;
                  if ('a' <= var7 && var7 < '{') {
                     var8 = true;
                  } else {
                     var8 = false;
                  }

                  if (var8 || 'A' <= var7 && var7 < '[') {
                     var8 = true;
                  } else {
                     var8 = false;
                  }

                  if (!var8 && ('0' > var7 || var7 >= ':')) {
                     var8 = false;
                  } else {
                     var8 = true;
                  }

                  if (!var8 && var7 != '+') {
                     var8 = false;
                  } else {
                     var8 = true;
                  }

                  if (!var8 && var7 != '-') {
                     var8 = false;
                  } else {
                     var8 = true;
                  }

                  label92: {
                     if (!var8) {
                        var8 = var9;
                        if (var7 != '.') {
                           break label92;
                        }
                     }

                     var8 = true;
                  }

                  if (!var8) {
                     var4 = var5;
                     if (var7 == ':') {
                        var4 = var2;
                     }
                     break;
                  }

                  ++var2;
               }

               return var4;
            }
         }

         private final int slashCount(String var1, int var2, int var3) {
            int var4;
            for(var4 = 0; var2 < var3; ++var2) {
               char var5 = var1.charAt(var2);
               if (var5 != '\\' && var5 != '/') {
                  break;
               }

               ++var4;
            }

            return var4;
         }
      }
   }

   @Metadata(
      d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0004H\u0007J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007¢\u0006\u0002\b\u0018J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0007¢\u0006\u0002\b\u0018J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0002\b\u0018J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0002\b\u001cJa\u0010\u001d\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\"2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'H\u0000¢\u0006\u0002\b(J\u001c\u0010)\u001a\u00020\"*\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0012H\u0002J/\u0010*\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u00122\b\b\u0002\u0010$\u001a\u00020\"H\u0000¢\u0006\u0002\b+J\u0011\u0010,\u001a\u00020\u0015*\u00020\u0004H\u0007¢\u0006\u0002\b\u0014J\u0013\u0010-\u001a\u0004\u0018\u00010\u0015*\u00020\u0017H\u0007¢\u0006\u0002\b\u0014J\u0013\u0010-\u001a\u0004\u0018\u00010\u0015*\u00020\u001aH\u0007¢\u0006\u0002\b\u0014J\u0013\u0010-\u001a\u0004\u0018\u00010\u0015*\u00020\u0004H\u0007¢\u0006\u0002\b\u001bJ#\u0010.\u001a\u00020/*\b\u0012\u0004\u0012\u00020\u0004002\n\u00101\u001a\u000602j\u0002`3H\u0000¢\u0006\u0002\b4J\u0019\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000406*\u00020\u0004H\u0000¢\u0006\u0002\b7J%\u00108\u001a\u00020/*\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004002\n\u00101\u001a\u000602j\u0002`3H\u0000¢\u0006\u0002\b9JV\u0010:\u001a\u00020/*\u00020;2\u0006\u0010<\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J,\u0010=\u001a\u00020/*\u00020;2\u0006\u0010>\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\"H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000¨\u0006?"},
      d2 = {"Lokhttp3/HttpUrl$Companion;", "", "()V", "FORM_ENCODE_SET", "", "FRAGMENT_ENCODE_SET", "FRAGMENT_ENCODE_SET_URI", "HEX_DIGITS", "", "PASSWORD_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET_URI", "QUERY_COMPONENT_ENCODE_SET", "QUERY_COMPONENT_ENCODE_SET_URI", "QUERY_COMPONENT_REENCODE_SET", "QUERY_ENCODE_SET", "USERNAME_ENCODE_SET", "defaultPort", "", "scheme", "get", "Lokhttp3/HttpUrl;", "uri", "Ljava/net/URI;", "-deprecated_get", "url", "Ljava/net/URL;", "parse", "-deprecated_parse", "canonicalize", "pos", "limit", "encodeSet", "alreadyEncoded", "", "strict", "plusIsSpace", "unicodeAllowed", "charset", "Ljava/nio/charset/Charset;", "canonicalize$okhttp", "isPercentEncoded", "percentDecode", "percentDecode$okhttp", "toHttpUrl", "toHttpUrlOrNull", "toPathString", "", "", "out", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "toPathString$okhttp", "toQueryNamesAndValues", "", "toQueryNamesAndValues$okhttp", "toQueryString", "toQueryString$okhttp", "writeCanonicalized", "Lokio/Buffer;", "input", "writePercentDecoded", "encoded", "okhttp"},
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

      // $FF: synthetic method
      public static String canonicalize$okhttp$default(Companion var0, String var1, int var2, int var3, String var4, boolean var5, boolean var6, boolean var7, boolean var8, Charset var9, int var10, Object var11) {
         if ((var10 & 1) != 0) {
            var2 = 0;
         }

         if ((var10 & 2) != 0) {
            var3 = var1.length();
         }

         if ((var10 & 8) != 0) {
            var5 = false;
         }

         if ((var10 & 16) != 0) {
            var6 = false;
         }

         if ((var10 & 32) != 0) {
            var7 = false;
         }

         if ((var10 & 64) != 0) {
            var8 = false;
         }

         if ((var10 & 128) != 0) {
            var9 = null;
         }

         return var0.canonicalize$okhttp(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }

      private final boolean isPercentEncoded(String var1, int var2, int var3) {
         int var4 = var2 + 2;
         boolean var5 = true;
         if (var4 >= var3 || var1.charAt(var2) != '%' || Util.parseHexDigit(var1.charAt(var2 + 1)) == -1 || Util.parseHexDigit(var1.charAt(var4)) == -1) {
            var5 = false;
         }

         return var5;
      }

      // $FF: synthetic method
      public static String percentDecode$okhttp$default(Companion var0, String var1, int var2, int var3, boolean var4, int var5, Object var6) {
         if ((var5 & 1) != 0) {
            var2 = 0;
         }

         if ((var5 & 2) != 0) {
            var3 = var1.length();
         }

         if ((var5 & 4) != 0) {
            var4 = false;
         }

         return var0.percentDecode$okhttp(var1, var2, var3, var4);
      }

      private final void writeCanonicalized(Buffer var1, String var2, int var3, int var4, String var5, boolean var6, boolean var7, boolean var8, boolean var9, Charset var10) {
         int var12;
         for(Buffer var13 = null; var3 < var4; var3 += Character.charCount(var12)) {
            var12 = var2.codePointAt(var3);
            if (!var6 || var12 != 9 && var12 != 10 && var12 != 12 && var12 != 13) {
               if (var12 == 43 && var8) {
                  String var15;
                  if (var6) {
                     var15 = "+";
                  } else {
                     var15 = "%2B";
                  }

                  var1.writeUtf8(var15);
               } else if (var12 < 32 || var12 == 127 || var12 >= 128 && !var9 || StringsKt.contains$default((CharSequence)var5, (char)var12, false, 2, (Object)null) || var12 == 37 && (!var6 || var7 && !this.isPercentEncoded(var2, var3, var4))) {
                  Buffer var14 = var13;
                  if (var13 == null) {
                     var14 = new Buffer();
                  }

                  if (var10 != null && !Intrinsics.areEqual(var10, StandardCharsets.UTF_8)) {
                     var14.writeString(var2, var3, Character.charCount(var12) + var3, var10);
                  } else {
                     var14.writeUtf8CodePoint(var12);
                  }

                  while(true) {
                     var13 = var14;
                     if (var14.exhausted()) {
                        break;
                     }

                     int var11 = var14.readByte() & 255;
                     var1.writeByte(37);
                     var1.writeByte(HttpUrl.HEX_DIGITS[var11 >> 4 & 15]);
                     var1.writeByte(HttpUrl.HEX_DIGITS[var11 & 15]);
                  }
               } else {
                  var1.writeUtf8CodePoint(var12);
               }
            }
         }

      }

      private final void writePercentDecoded(Buffer var1, String var2, int var3, int var4, boolean var5) {
         while(var3 < var4) {
            int var8;
            label23: {
               var8 = var2.codePointAt(var3);
               if (var8 == 37) {
                  int var7 = var3 + 2;
                  if (var7 < var4) {
                     int var6 = Util.parseHexDigit(var2.charAt(var3 + 1));
                     int var9 = Util.parseHexDigit(var2.charAt(var7));
                     if (var6 != -1 && var9 != -1) {
                        var1.writeByte((var6 << 4) + var9);
                        var3 = Character.charCount(var8) + var7;
                        continue;
                     }
                     break label23;
                  }
               }

               if (var8 == 43 && var5) {
                  var1.writeByte(32);
                  ++var3;
                  continue;
               }
            }

            var1.writeUtf8CodePoint(var8);
            var3 += Character.charCount(var8);
         }

      }

      @Deprecated(
         level = DeprecationLevel.ERROR,
         message = "moved to extension function",
         replaceWith = @ReplaceWith(
   expression = "url.toHttpUrl()",
   imports = {"okhttp3.HttpUrl.Companion.toHttpUrl"}
)
      )
      public final HttpUrl _deprecated_get/* $FF was: -deprecated_get*/(String var1) {
         Intrinsics.checkNotNullParameter(var1, "url");
         return this.get(var1);
      }

      @Deprecated(
         level = DeprecationLevel.ERROR,
         message = "moved to extension function",
         replaceWith = @ReplaceWith(
   expression = "uri.toHttpUrlOrNull()",
   imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}
)
      )
      public final HttpUrl _deprecated_get/* $FF was: -deprecated_get*/(URI var1) {
         Intrinsics.checkNotNullParameter(var1, "uri");
         return this.get(var1);
      }

      @Deprecated(
         level = DeprecationLevel.ERROR,
         message = "moved to extension function",
         replaceWith = @ReplaceWith(
   expression = "url.toHttpUrlOrNull()",
   imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}
)
      )
      public final HttpUrl _deprecated_get/* $FF was: -deprecated_get*/(URL var1) {
         Intrinsics.checkNotNullParameter(var1, "url");
         return this.get(var1);
      }

      @Deprecated(
         level = DeprecationLevel.ERROR,
         message = "moved to extension function",
         replaceWith = @ReplaceWith(
   expression = "url.toHttpUrlOrNull()",
   imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}
)
      )
      public final HttpUrl _deprecated_parse/* $FF was: -deprecated_parse*/(String var1) {
         Intrinsics.checkNotNullParameter(var1, "url");
         return this.parse(var1);
      }

      public final String canonicalize$okhttp(String var1, int var2, int var3, String var4, boolean var5, boolean var6, boolean var7, boolean var8, Charset var9) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var4, "encodeSet");

         int var11;
         for(int var10 = var2; var10 < var3; var10 += Character.charCount(var11)) {
            var11 = var1.codePointAt(var10);
            if (var11 < 32 || var11 == 127 || var11 >= 128 && !var8 || StringsKt.contains$default((CharSequence)var4, (char)var11, false, 2, (Object)null) || var11 == 37 && (!var5 || var6 && !this.isPercentEncoded(var1, var10, var3)) || var11 == 43 && var7) {
               Buffer var12 = new Buffer();
               var12.writeUtf8(var1, var2, var10);
               this.writeCanonicalized(var12, var1, var10, var3, var4, var5, var6, var7, var8, var9);
               return var12.readUtf8();
            }
         }

         var1 = var1.substring(var2, var3);
         Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String…ing(startIndex, endIndex)");
         return var1;
      }

      @JvmStatic
      public final int defaultPort(String var1) {
         Intrinsics.checkNotNullParameter(var1, "scheme");
         short var2;
         if (Intrinsics.areEqual(var1, "http")) {
            var2 = 80;
         } else if (Intrinsics.areEqual(var1, "https")) {
            var2 = 443;
         } else {
            var2 = -1;
         }

         return var2;
      }

      @JvmStatic
      public final HttpUrl get(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         return (new Builder()).parse$okhttp((HttpUrl)null, var1).build();
      }

      @JvmStatic
      public final HttpUrl get(URI var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         String var2 = var1.toString();
         Intrinsics.checkNotNullExpressionValue(var2, "toString()");
         return this.parse(var2);
      }

      @JvmStatic
      public final HttpUrl get(URL var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         String var2 = var1.toString();
         Intrinsics.checkNotNullExpressionValue(var2, "toString()");
         return this.parse(var2);
      }

      @JvmStatic
      public final HttpUrl parse(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");

         HttpUrl var4;
         try {
            var4 = this.get(var1);
         } catch (IllegalArgumentException var3) {
            var4 = null;
            HttpUrl var2 = (HttpUrl)null;
         }

         return var4;
      }

      public final String percentDecode$okhttp(String var1, int var2, int var3, boolean var4) {
         Intrinsics.checkNotNullParameter(var1, "<this>");

         for(int var5 = var2; var5 < var3; ++var5) {
            char var6 = var1.charAt(var5);
            if (var6 == '%' || var6 == '+' && var4) {
               Buffer var7 = new Buffer();
               var7.writeUtf8(var1, var2, var5);
               this.writePercentDecoded(var7, var1, var5, var3, var4);
               return var7.readUtf8();
            }
         }

         var1 = var1.substring(var2, var3);
         Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String…ing(startIndex, endIndex)");
         return var1;
      }

      public final void toPathString$okhttp(List<String> var1, StringBuilder var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "out");
         int var4 = var1.size();

         for(int var3 = 0; var3 < var4; ++var3) {
            var2.append('/');
            var2.append((String)var1.get(var3));
         }

      }

      public final List<String> toQueryNamesAndValues$okhttp(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         List var5 = (List)(new ArrayList());

         int var3;
         for(int var2 = 0; var2 <= var1.length(); var2 = var3 + 1) {
            CharSequence var6 = (CharSequence)var1;
            int var4 = StringsKt.indexOf$default(var6, '&', var2, false, 4, (Object)null);
            var3 = var4;
            if (var4 == -1) {
               var3 = var1.length();
            }

            var4 = StringsKt.indexOf$default(var6, '=', var2, false, 4, (Object)null);
            String var7;
            if (var4 != -1 && var4 <= var3) {
               var7 = var1.substring(var2, var4);
               Intrinsics.checkNotNullExpressionValue(var7, "this as java.lang.String…ing(startIndex, endIndex)");
               var5.add(var7);
               var7 = var1.substring(var4 + 1, var3);
               Intrinsics.checkNotNullExpressionValue(var7, "this as java.lang.String…ing(startIndex, endIndex)");
               var5.add(var7);
            } else {
               var7 = var1.substring(var2, var3);
               Intrinsics.checkNotNullExpressionValue(var7, "this as java.lang.String…ing(startIndex, endIndex)");
               var5.add(var7);
               var5.add((Object)null);
            }
         }

         return var5;
      }

      public final void toQueryString$okhttp(List<String> var1, StringBuilder var2) {
         int var3;
         int var5;
         int var6;
         label37: {
            Intrinsics.checkNotNullParameter(var1, "<this>");
            Intrinsics.checkNotNullParameter(var2, "out");
            IntProgression var7 = RangesKt.step((IntProgression)RangesKt.until(0, var1.size()), 2);
            int var4 = var7.getFirst();
            var5 = var7.getLast();
            var6 = var7.getStep();
            if (var6 > 0) {
               var3 = var4;
               if (var4 <= var5) {
                  break label37;
               }
            }

            if (var6 >= 0 || var5 > var4) {
               return;
            }

            var3 = var4;
         }

         while(true) {
            String var9 = (String)var1.get(var3);
            String var8 = (String)var1.get(var3 + 1);
            if (var3 > 0) {
               var2.append('&');
            }

            var2.append(var9);
            if (var8 != null) {
               var2.append('=');
               var2.append(var8);
            }

            if (var3 == var5) {
               return;
            }

            var3 += var6;
         }
      }
   }
}
