package okhttp3.internal;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http2.Header;
import okhttp3.internal.io.FileSystem;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;
import okio.Sink;
import okio.Source;

@Metadata(
   d1 = {"\u0000¸\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u001a\u001e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u0017\u001a'\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00112\u0012\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\"0!\"\u00020\"¢\u0006\u0002\u0010#\u001a\u001a\u0010$\u001a\u00020\u001b2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0&H\u0086\bø\u0001\u0000\u001a-\u0010'\u001a\b\u0012\u0004\u0012\u0002H)0(\"\u0004\b\u0000\u0010)2\u0012\u0010*\u001a\n\u0012\u0006\b\u0001\u0012\u0002H)0!\"\u0002H)H\u0007¢\u0006\u0002\u0010+\u001a\u000e\u0010,\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0011\u001a1\u0010-\u001a\u0004\u0018\u0001H)\"\u0004\b\u0000\u0010)2\u0006\u0010.\u001a\u00020\"2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002H)002\u0006\u00101\u001a\u00020\u0011¢\u0006\u0002\u00102\u001a\u0016\u00103\u001a\u0002042\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u00105\u001a\u00020\u000f\u001a\"\u00106\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00112\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001b0&H\u0086\bø\u0001\u0000\u001a%\u00107\u001a\u00020\u001b\"\u0004\b\u0000\u00108*\b\u0012\u0004\u0012\u0002H8092\u0006\u0010:\u001a\u0002H8H\u0000¢\u0006\u0002\u0010;\u001a\u0015\u0010<\u001a\u00020\u0014*\u00020=2\u0006\u0010>\u001a\u00020\u0014H\u0086\u0004\u001a\u0015\u0010<\u001a\u00020\u0017*\u00020\u00142\u0006\u0010>\u001a\u00020\u0017H\u0086\u0004\u001a\u0015\u0010<\u001a\u00020\u0014*\u00020?2\u0006\u0010>\u001a\u00020\u0014H\u0086\u0004\u001a\n\u0010@\u001a\u00020A*\u00020B\u001a\r\u0010C\u001a\u00020\u001b*\u00020\"H\u0080\b\u001a\r\u0010D\u001a\u00020\u001b*\u00020\"H\u0080\b\u001a\n\u0010E\u001a\u00020\u000f*\u00020\u0011\u001a\u0012\u0010F\u001a\u00020\u000f*\u00020G2\u0006\u0010H\u001a\u00020G\u001a\n\u0010I\u001a\u00020\u001b*\u00020J\u001a\n\u0010I\u001a\u00020\u001b*\u00020K\u001a\n\u0010I\u001a\u00020\u001b*\u00020L\u001a#\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00110!*\b\u0012\u0004\u0012\u00020\u00110!2\u0006\u0010N\u001a\u00020\u0011¢\u0006\u0002\u0010O\u001a&\u0010P\u001a\u00020\u0014*\u00020\u00112\u0006\u0010Q\u001a\u00020R2\b\b\u0002\u0010S\u001a\u00020\u00142\b\b\u0002\u0010T\u001a\u00020\u0014\u001a&\u0010P\u001a\u00020\u0014*\u00020\u00112\u0006\u0010U\u001a\u00020\u00112\b\b\u0002\u0010S\u001a\u00020\u00142\b\b\u0002\u0010T\u001a\u00020\u0014\u001a\u001a\u0010V\u001a\u00020\u000f*\u00020W2\u0006\u0010X\u001a\u00020\u00142\u0006\u0010Y\u001a\u00020\u0019\u001a;\u0010Z\u001a\b\u0012\u0004\u0012\u0002H)0(\"\u0004\b\u0000\u0010)*\b\u0012\u0004\u0012\u0002H)0[2\u0017\u0010\\\u001a\u0013\u0012\u0004\u0012\u0002H)\u0012\u0004\u0012\u00020\u000f0]¢\u0006\u0002\b^H\u0086\bø\u0001\u0000\u001a5\u0010_\u001a\u00020\u000f*\b\u0012\u0004\u0012\u00020\u00110!2\u000e\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010!2\u000e\u0010`\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00110a¢\u0006\u0002\u0010b\u001a\n\u0010c\u001a\u00020\u0017*\u00020d\u001a+\u0010e\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00110!2\u0006\u0010N\u001a\u00020\u00112\f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00110a¢\u0006\u0002\u0010f\u001a\n\u0010g\u001a\u00020\u0014*\u00020\u0011\u001a\u001e\u0010h\u001a\u00020\u0014*\u00020\u00112\b\b\u0002\u0010S\u001a\u00020\u00142\b\b\u0002\u0010T\u001a\u00020\u0014\u001a\u001e\u0010i\u001a\u00020\u0014*\u00020\u00112\b\b\u0002\u0010S\u001a\u00020\u00142\b\b\u0002\u0010T\u001a\u00020\u0014\u001a\u0014\u0010j\u001a\u00020\u0014*\u00020\u00112\b\b\u0002\u0010S\u001a\u00020\u0014\u001a9\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00110!*\b\u0012\u0004\u0012\u00020\u00110!2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00110!2\u000e\u0010`\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u00110a¢\u0006\u0002\u0010l\u001a\u0012\u0010m\u001a\u00020\u000f*\u00020n2\u0006\u0010o\u001a\u00020p\u001a\u0012\u0010q\u001a\u00020\u000f*\u00020L2\u0006\u0010r\u001a\u00020s\u001a\r\u0010t\u001a\u00020\u001b*\u00020\"H\u0086\b\u001a\r\u0010u\u001a\u00020\u001b*\u00020\"H\u0086\b\u001a\n\u0010v\u001a\u00020\u0014*\u00020R\u001a\n\u0010w\u001a\u00020\u0011*\u00020L\u001a\u0012\u0010x\u001a\u00020y*\u00020s2\u0006\u0010z\u001a\u00020y\u001a\n\u0010{\u001a\u00020\u0014*\u00020s\u001a\u0012\u0010|\u001a\u00020\u0014*\u00020}2\u0006\u0010~\u001a\u00020=\u001a\u001a\u0010|\u001a\u00020\u000f*\u00020W2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010Y\u001a\u00020\u0019\u001a\u0011\u0010\u007f\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010(*\u00020\u0003\u001a\u0012\u0010\u0081\u0001\u001a\u00020\u0003*\t\u0012\u0005\u0012\u00030\u0080\u00010(\u001a\u000b\u0010\u0082\u0001\u001a\u00020\u0011*\u00020\u0014\u001a\u000b\u0010\u0082\u0001\u001a\u00020\u0011*\u00020\u0017\u001a\u0016\u0010\u0083\u0001\u001a\u00020\u0011*\u00020G2\t\b\u0002\u0010\u0084\u0001\u001a\u00020\u000f\u001a\u001d\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u0002H)0(\"\u0004\b\u0000\u0010)*\b\u0012\u0004\u0012\u0002H)0(\u001a7\u0010\u0086\u0001\u001a\u0011\u0012\u0005\u0012\u0003H\u0088\u0001\u0012\u0005\u0012\u0003H\u0089\u00010\u0087\u0001\"\u0005\b\u0000\u0010\u0088\u0001\"\u0005\b\u0001\u0010\u0089\u0001*\u0011\u0012\u0005\u0012\u0003H\u0088\u0001\u0012\u0005\u0012\u0003H\u0089\u00010\u0087\u0001\u001a\u0014\u0010\u008a\u0001\u001a\u00020\u0017*\u00020\u00112\u0007\u0010\u008b\u0001\u001a\u00020\u0017\u001a\u0016\u0010\u008c\u0001\u001a\u00020\u0014*\u0004\u0018\u00010\u00112\u0007\u0010\u008b\u0001\u001a\u00020\u0014\u001a\u001f\u0010\u008d\u0001\u001a\u00020\u0011*\u00020\u00112\b\b\u0002\u0010S\u001a\u00020\u00142\b\b\u0002\u0010T\u001a\u00020\u0014\u001a\u000e\u0010\u008e\u0001\u001a\u00020\u001b*\u00020\"H\u0086\b\u001a'\u0010\u008f\u0001\u001a\u00030\u0090\u0001*\b0\u0091\u0001j\u0003`\u0092\u00012\u0013\u0010\u0093\u0001\u001a\u000e\u0012\n\u0012\b0\u0091\u0001j\u0003`\u0092\u00010(\u001a\u0015\u0010\u0094\u0001\u001a\u00020\u001b*\u00030\u0095\u00012\u0007\u0010\u0096\u0001\u001a\u00020\u0014\"\u0010\u0010\u0000\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u000e\u001a\u00020\u000f8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0010\u001a\u00020\u00118\u0000X\u0081\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0097\u0001"},
   d2 = {"EMPTY_BYTE_ARRAY", "", "EMPTY_HEADERS", "Lokhttp3/Headers;", "EMPTY_REQUEST", "Lokhttp3/RequestBody;", "EMPTY_RESPONSE", "Lokhttp3/ResponseBody;", "UNICODE_BOMS", "Lokio/Options;", "UTC", "Ljava/util/TimeZone;", "VERIFY_AS_IP_ADDRESS", "Lkotlin/text/Regex;", "assertionsEnabled", "", "okHttpName", "", "userAgent", "checkDuration", "", "name", "duration", "", "unit", "Ljava/util/concurrent/TimeUnit;", "checkOffsetAndCount", "", "arrayLength", "offset", "count", "format", "args", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "ignoreIoExceptions", "block", "Lkotlin/Function0;", "immutableListOf", "", "T", "elements", "([Ljava/lang/Object;)Ljava/util/List;", "isSensitiveHeader", "readFieldOrNull", "instance", "fieldType", "Ljava/lang/Class;", "fieldName", "(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "threadFactory", "Ljava/util/concurrent/ThreadFactory;", "daemon", "threadName", "addIfAbsent", "E", "", "element", "(Ljava/util/List;Ljava/lang/Object;)V", "and", "", "mask", "", "asFactory", "Lokhttp3/EventListener$Factory;", "Lokhttp3/EventListener;", "assertThreadDoesntHoldLock", "assertThreadHoldsLock", "canParseAsIpAddress", "canReuseConnectionFor", "Lokhttp3/HttpUrl;", "other", "closeQuietly", "Ljava/io/Closeable;", "Ljava/net/ServerSocket;", "Ljava/net/Socket;", "concat", "value", "([Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;", "delimiterOffset", "delimiter", "", "startIndex", "endIndex", "delimiters", "discard", "Lokio/Source;", "timeout", "timeUnit", "filterList", "", "predicate", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "hasIntersection", "comparator", "Ljava/util/Comparator;", "([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)Z", "headersContentLength", "Lokhttp3/Response;", "indexOf", "([Ljava/lang/String;Ljava/lang/String;Ljava/util/Comparator;)I", "indexOfControlOrNonAscii", "indexOfFirstNonAsciiWhitespace", "indexOfLastNonAsciiWhitespace", "indexOfNonWhitespace", "intersect", "([Ljava/lang/String;[Ljava/lang/String;Ljava/util/Comparator;)[Ljava/lang/String;", "isCivilized", "Lokhttp3/internal/io/FileSystem;", "file", "Ljava/io/File;", "isHealthy", "source", "Lokio/BufferedSource;", "notify", "notifyAll", "parseHexDigit", "peerName", "readBomAsCharset", "Ljava/nio/charset/Charset;", "default", "readMedium", "skipAll", "Lokio/Buffer;", "b", "toHeaderList", "Lokhttp3/internal/http2/Header;", "toHeaders", "toHexString", "toHostHeader", "includeDefaultPort", "toImmutableList", "toImmutableMap", "", "K", "V", "toLongOrDefault", "defaultValue", "toNonNegativeInt", "trimSubstring", "wait", "withSuppressed", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "suppressed", "writeMedium", "Lokio/BufferedSink;", "medium", "okhttp"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class Util {
   public static final byte[] EMPTY_BYTE_ARRAY;
   public static final Headers EMPTY_HEADERS;
   public static final RequestBody EMPTY_REQUEST;
   public static final ResponseBody EMPTY_RESPONSE;
   private static final Options UNICODE_BOMS;
   public static final TimeZone UTC;
   private static final Regex VERIFY_AS_IP_ADDRESS;
   public static final boolean assertionsEnabled;
   public static final String okHttpName;
   public static final String userAgent = "okhttp/4.10.0";

   // $FF: synthetic method
   public static Thread $r8$lambda$TFmLugqSOE7yNjbs_8gncc5DTI4/* $FF was: $r8$lambda$TFmLugqSOE7yNjbs-8gncc5DTI4*/(String var0, boolean var1, Runnable var2) {
      return threadFactory$lambda-1(var0, var1, var2);
   }

   // $FF: synthetic method
   public static EventListener $r8$lambda$op7DGXdKtbPW5S_UsqHTJ0nOJEU(EventListener var0, Call var1) {
      return asFactory$lambda-8(var0, var1);
   }

   static {
      byte[] var0 = new byte[0];
      EMPTY_BYTE_ARRAY = var0;
      EMPTY_HEADERS = Headers.Companion.of();
      EMPTY_RESPONSE = ResponseBody.Companion.create$default(ResponseBody.Companion, (byte[])var0, (MediaType)null, 1, (Object)null);
      EMPTY_REQUEST = RequestBody.Companion.create$default(RequestBody.Companion, (byte[])var0, (MediaType)null, 0, 0, 7, (Object)null);
      UNICODE_BOMS = Options.Companion.of(ByteString.Companion.decodeHex("efbbbf"), ByteString.Companion.decodeHex("feff"), ByteString.Companion.decodeHex("fffe"), ByteString.Companion.decodeHex("0000ffff"), ByteString.Companion.decodeHex("ffff0000"));
      TimeZone var1 = TimeZone.getTimeZone("GMT");
      Intrinsics.checkNotNull(var1);
      UTC = var1;
      VERIFY_AS_IP_ADDRESS = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
      assertionsEnabled = false;
      String var2 = OkHttpClient.class.getName();
      Intrinsics.checkNotNullExpressionValue(var2, "OkHttpClient::class.java.name");
      okHttpName = StringsKt.removeSuffix(StringsKt.removePrefix(var2, (CharSequence)"okhttp3."), (CharSequence)"Client");
   }

   public static final <E> void addIfAbsent(List<E> var0, E var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!var0.contains(var1)) {
         var0.add(var1);
      }

   }

   public static final int and(byte var0, int var1) {
      return var0 & var1;
   }

   public static final int and(short var0, int var1) {
      return var0 & var1;
   }

   public static final long and(int var0, long var1) {
      return (long)var0 & var1;
   }

   public static final EventListener.Factory asFactory(EventListener var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return new Util$$ExternalSyntheticLambda1(var0);
   }

   private static final EventListener asFactory$lambda_8/* $FF was: asFactory$lambda-8*/(EventListener var0, Call var1) {
      Intrinsics.checkNotNullParameter(var0, "$this_asFactory");
      Intrinsics.checkNotNullParameter(var1, "it");
      return var0;
   }

   public static final void assertThreadDoesntHoldLock(Object var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (assertionsEnabled && Thread.holdsLock(var0)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Thread ");
         var1.append(Thread.currentThread().getName());
         var1.append(" MUST NOT hold lock on ");
         var1.append(var0);
         throw new AssertionError(var1.toString());
      }
   }

   public static final void assertThreadHoldsLock(Object var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (assertionsEnabled && !Thread.holdsLock(var0)) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Thread ");
         var1.append(Thread.currentThread().getName());
         var1.append(" MUST hold lock on ");
         var1.append(var0);
         throw new AssertionError(var1.toString());
      }
   }

   public static final boolean canParseAsIpAddress(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return VERIFY_AS_IP_ADDRESS.matches((CharSequence)var0);
   }

   public static final boolean canReuseConnectionFor(HttpUrl var0, HttpUrl var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "other");
      boolean var2;
      if (Intrinsics.areEqual(var0.host(), var1.host()) && var0.port() == var1.port() && Intrinsics.areEqual(var0.scheme(), var1.scheme())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static final int checkDuration(String var0, long var1, TimeUnit var3) {
      Intrinsics.checkNotNullParameter(var0, "name");
      boolean var5 = true;
      long var7;
      int var6 = (var7 = var1 - 0L) == 0L ? 0 : (var7 < 0L ? -1 : 1);
      boolean var4;
      if (var6 >= 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         if (var3 != null) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            var1 = var3.toMillis(var1);
            if (var1 <= 2147483647L) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var4) {
               var4 = var5;
               if (var1 == 0L) {
                  if (var6 <= 0) {
                     var4 = var5;
                  } else {
                     var4 = false;
                  }
               }

               if (var4) {
                  return (int)var1;
               } else {
                  throw new IllegalArgumentException(Intrinsics.stringPlus(var0, " too small.").toString());
               }
            } else {
               throw new IllegalArgumentException(Intrinsics.stringPlus(var0, " too large.").toString());
            }
         } else {
            throw new IllegalStateException("unit == null".toString());
         }
      } else {
         throw new IllegalStateException(Intrinsics.stringPlus(var0, " < 0").toString());
      }
   }

   public static final void checkOffsetAndCount(long var0, long var2, long var4) {
      if ((var2 | var4) < 0L || var2 > var0 || var0 - var2 < var4) {
         throw new ArrayIndexOutOfBoundsException();
      }
   }

   public static final void closeQuietly(Closeable var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");

      try {
         var0.close();
      } catch (RuntimeException var1) {
         throw var1;
      } catch (Exception var2) {
      }

   }

   public static final void closeQuietly(ServerSocket var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");

      try {
         var0.close();
      } catch (RuntimeException var1) {
         throw var1;
      } catch (Exception var2) {
      }

   }

   public static final void closeQuietly(Socket var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");

      try {
         var0.close();
      } catch (AssertionError var1) {
         throw var1;
      } catch (RuntimeException var2) {
         if (Intrinsics.areEqual(var2.getMessage(), "bio == null")) {
            return;
         }

         throw var2;
      } catch (Exception var3) {
      }

   }

   public static final String[] concat(String[] var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "value");
      Object[] var2 = Arrays.copyOf(var0, var0.length + 1);
      Intrinsics.checkNotNullExpressionValue(var2, "copyOf(this, newSize)");
      var0 = (String[])var2;
      var0[ArraysKt.getLastIndex(var0)] = var1;
      return var0;
   }

   public static final int delimiterOffset(String var0, char var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");

      while(var2 < var3) {
         if (var0.charAt(var2) == var1) {
            return var2;
         }

         ++var2;
      }

      return var3;
   }

   public static final int delimiterOffset(String var0, String var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "delimiters");

      while(var2 < var3) {
         if (StringsKt.contains$default((CharSequence)var1, var0.charAt(var2), false, 2, (Object)null)) {
            return var2;
         }

         ++var2;
      }

      return var3;
   }

   // $FF: synthetic method
   public static int delimiterOffset$default(String var0, char var1, int var2, int var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = 0;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.length();
      }

      return delimiterOffset(var0, var1, var2, var3);
   }

   // $FF: synthetic method
   public static int delimiterOffset$default(String var0, String var1, int var2, int var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = 0;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.length();
      }

      return delimiterOffset(var0, var1, var2, var3);
   }

   public static final boolean discard(Source var0, int var1, TimeUnit var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "timeUnit");

      boolean var3;
      try {
         var3 = skipAll(var0, var1, var2);
      } catch (IOException var4) {
         var3 = false;
      }

      return var3;
   }

   public static final <T> List<T> filterList(Iterable<? extends T> var0, Function1<? super T, Boolean> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "predicate");
      List var2 = CollectionsKt.emptyList();
      Iterator var3 = var0.iterator();

      while(var3.hasNext()) {
         Object var4 = var3.next();
         if ((Boolean)var1.invoke(var4)) {
            List var5 = var2;
            if (var2.isEmpty()) {
               var5 = (List)(new ArrayList());
            }

            TypeIntrinsics.asMutableList(var5).add(var4);
            var2 = var5;
         }
      }

      return var2;
   }

   public static final String format(String var0, Object... var1) {
      Intrinsics.checkNotNullParameter(var0, "format");
      Intrinsics.checkNotNullParameter(var1, "args");
      StringCompanionObject var2 = StringCompanionObject.INSTANCE;
      Locale var3 = Locale.US;
      var1 = Arrays.copyOf(var1, var1.length);
      var0 = String.format(var3, var0, Arrays.copyOf(var1, var1.length));
      Intrinsics.checkNotNullExpressionValue(var0, "format(locale, format, *args)");
      return var0;
   }

   public static final boolean hasIntersection(String[] var0, String[] var1, Comparator<? super String> var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "comparator");
      boolean var3;
      if (var0.length == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3 && var1 != null) {
         if (var1.length == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            int var5 = var0.length;
            int var8 = 0;

            label32:
            while(var8 < var5) {
               String var6 = var0[var8];
               int var4 = var8 + 1;
               Iterator var7 = ArrayIteratorKt.iterator(var1);

               do {
                  var8 = var4;
                  if (!var7.hasNext()) {
                     continue label32;
                  }
               } while(var2.compare(var6, (String)var7.next()) != 0);

               return true;
            }
         }
      }

      return false;
   }

   public static final long headersContentLength(Response var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var3 = var0.headers().get("Content-Length");
      long var1 = -1L;
      if (var3 != null) {
         var1 = toLongOrDefault(var3, -1L);
      }

      return var1;
   }

   public static final void ignoreIoExceptions(Function0<Unit> var0) {
      Intrinsics.checkNotNullParameter(var0, "block");

      try {
         var0.invoke();
      } catch (IOException var1) {
      }

   }

   @SafeVarargs
   public static final <T> List<T> immutableListOf(T... var0) {
      Intrinsics.checkNotNullParameter(var0, "elements");
      var0 = (Object[])var0.clone();
      List var1 = Collections.unmodifiableList(CollectionsKt.listOf(Arrays.copyOf(var0, var0.length)));
      Intrinsics.checkNotNullExpressionValue(var1, "unmodifiableList(listOf(*elements.clone()))");
      return var1;
   }

   public static final int indexOf(String[] var0, String var1, Comparator<String> var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "value");
      Intrinsics.checkNotNullParameter(var2, "comparator");
      int var5 = var0.length;
      int var3 = 0;

      while(true) {
         if (var3 >= var5) {
            var3 = -1;
            break;
         }

         boolean var4;
         if (var2.compare(var0[var3], var1) == 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4) {
            break;
         }

         ++var3;
      }

      return var3;
   }

   public static final int indexOfControlOrNonAscii(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var2 = var0.length();

      for(int var1 = 0; var1 < var2; ++var1) {
         char var3 = var0.charAt(var1);
         if (Intrinsics.compare(var3, 31) <= 0 || Intrinsics.compare(var3, 127) >= 0) {
            return var1;
         }
      }

      return -1;
   }

   public static final int indexOfFirstNonAsciiWhitespace(String var0, int var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");

      while(var1 < var2) {
         char var5 = var0.charAt(var1);
         boolean var4 = false;
         boolean var3;
         if (var5 != '\t' && var5 != '\n') {
            var3 = false;
         } else {
            var3 = true;
         }

         if (!var3 && var5 != '\f') {
            var3 = false;
         } else {
            var3 = true;
         }

         if (!var3 && var5 != '\r') {
            var3 = false;
         } else {
            var3 = true;
         }

         label50: {
            if (!var3) {
               var3 = var4;
               if (var5 != ' ') {
                  break label50;
               }
            }

            var3 = true;
         }

         if (!var3) {
            return var1;
         }

         ++var1;
      }

      return var2;
   }

   // $FF: synthetic method
   public static int indexOfFirstNonAsciiWhitespace$default(String var0, int var1, int var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = 0;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.length();
      }

      return indexOfFirstNonAsciiWhitespace(var0, var1, var2);
   }

   public static final int indexOfLastNonAsciiWhitespace(String var0, int var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      --var2;
      if (var1 <= var2) {
         while(true) {
            char var5 = var0.charAt(var2);
            boolean var4 = false;
            boolean var3;
            if (var5 != '\t' && var5 != '\n') {
               var3 = false;
            } else {
               var3 = true;
            }

            if (!var3 && var5 != '\f') {
               var3 = false;
            } else {
               var3 = true;
            }

            if (!var3 && var5 != '\r') {
               var3 = false;
            } else {
               var3 = true;
            }

            label39: {
               if (!var3) {
                  var3 = var4;
                  if (var5 != ' ') {
                     break label39;
                  }
               }

               var3 = true;
            }

            if (!var3) {
               return var2 + 1;
            }

            if (var2 == var1) {
               break;
            }

            --var2;
         }
      }

      return var1;
   }

   // $FF: synthetic method
   public static int indexOfLastNonAsciiWhitespace$default(String var0, int var1, int var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = 0;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.length();
      }

      return indexOfLastNonAsciiWhitespace(var0, var1, var2);
   }

   public static final int indexOfNonWhitespace(String var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");

      for(int var2 = var0.length(); var1 < var2; ++var1) {
         char var3 = var0.charAt(var1);
         if (var3 != ' ' && var3 != '\t') {
            return var1;
         }
      }

      return var0.length();
   }

   // $FF: synthetic method
   public static int indexOfNonWhitespace$default(String var0, int var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = 0;
      }

      return indexOfNonWhitespace(var0, var1);
   }

   public static final String[] intersect(String[] var0, String[] var1, Comparator<? super String> var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "other");
      Intrinsics.checkNotNullParameter(var2, "comparator");
      List var10 = (List)(new ArrayList());
      int var6 = var0.length;
      int var4 = 0;

      while(true) {
         label19:
         while(var4 < var6) {
            String var8 = var0[var4];
            int var5 = var4 + 1;
            int var7 = var1.length;
            int var3 = 0;

            String var9;
            do {
               var4 = var5;
               if (var3 >= var7) {
                  continue label19;
               }

               var9 = var1[var3];
               ++var3;
            } while(var2.compare(var8, var9) != 0);

            var10.add(var8);
            var4 = var5;
         }

         Object[] var11 = ((Collection)var10).toArray(new String[0]);
         Objects.requireNonNull(var11, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         return (String[])var11;
      }
   }

   public static final boolean isCivilized(FileSystem var0, File var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "file");
      Closeable var2 = (Closeable)var0.sink(var1);

      label78: {
         try {
            Sink var3 = (Sink)var2;

            try {
               var0.delete(var1);
               break label78;
            } catch (IOException var11) {
               Unit var14 = Unit.INSTANCE;
            }
         } catch (Throwable var12) {
            Throwable var13 = var12;

            try {
               throw var13;
            } finally {
               CloseableKt.closeFinally(var2, var12);
            }
         }

         CloseableKt.closeFinally(var2, (Throwable)null);
         var0.delete(var1);
         return false;
      }

      CloseableKt.closeFinally(var2, (Throwable)null);
      return true;
   }

   public static final boolean isHealthy(Socket var0, BufferedSource var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "source");
      boolean var3 = true;

      label95: {
         label82: {
            boolean var10001;
            int var2;
            try {
               var2 = var0.getSoTimeout();
            } catch (SocketTimeoutException var15) {
               var10001 = false;
               return var3;
            } catch (IOException var16) {
               var10001 = false;
               break label82;
            }

            try {
               var0.setSoTimeout(1);
               boolean var4 = var1.exhausted();
               break label95;
            } finally {
               label71:
               try {
                  var0.setSoTimeout(var2);
               } catch (SocketTimeoutException var13) {
                  var10001 = false;
                  return var3;
               } catch (IOException var14) {
                  var10001 = false;
                  break label71;
               }
            }
         }

         var3 = false;
         return var3;
      }

      return var3;
   }

   public static final boolean isSensitiveHeader(String var0) {
      Intrinsics.checkNotNullParameter(var0, "name");
      boolean var2 = true;
      boolean var1 = var2;
      if (!StringsKt.equals(var0, "Authorization", true)) {
         var1 = var2;
         if (!StringsKt.equals(var0, "Cookie", true)) {
            var1 = var2;
            if (!StringsKt.equals(var0, "Proxy-Authorization", true)) {
               if (StringsKt.equals(var0, "Set-Cookie", true)) {
                  var1 = var2;
               } else {
                  var1 = false;
               }
            }
         }
      }

      return var1;
   }

   public static final void notify(Object var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.notify();
   }

   public static final void notifyAll(Object var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.notifyAll();
   }

   public static final int parseHexDigit(char var0) {
      boolean var2 = true;
      boolean var1;
      if (48 <= var0 && var0 < 58) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         var0 -= 48;
      } else {
         byte var3 = 97;
         if (97 <= var0 && var0 < 103) {
            var1 = true;
         } else {
            var1 = false;
         }

         byte var4;
         if (var1) {
            var4 = var3;
         } else {
            var3 = 65;
            if (65 <= var0 && var0 < 71) {
               var1 = var2;
            } else {
               var1 = false;
            }

            if (!var1) {
               var0 = -1;
               return var0;
            }

            var4 = var3;
         }

         var0 = var0 - var4 + 10;
      }

      return var0;
   }

   public static final String peerName(Socket var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      SocketAddress var1 = var0.getRemoteSocketAddress();
      String var2;
      if (var1 instanceof InetSocketAddress) {
         var2 = ((InetSocketAddress)var1).getHostName();
         Intrinsics.checkNotNullExpressionValue(var2, "address.hostName");
      } else {
         var2 = var1.toString();
      }

      return var2;
   }

   public static final Charset readBomAsCharset(BufferedSource var0, Charset var1) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "default");
      int var2 = var0.select(UNICODE_BOMS);
      if (var2 != -1) {
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        throw new AssertionError();
                     }

                     var1 = Charsets.INSTANCE.UTF32_LE();
                  } else {
                     var1 = Charsets.INSTANCE.UTF32_BE();
                  }
               } else {
                  var1 = StandardCharsets.UTF_16LE;
                  Intrinsics.checkNotNullExpressionValue(var1, "UTF_16LE");
               }
            } else {
               var1 = StandardCharsets.UTF_16BE;
               Intrinsics.checkNotNullExpressionValue(var1, "UTF_16BE");
            }
         } else {
            var1 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(var1, "UTF_8");
         }
      }

      return var1;
   }

   public static final <T> T readFieldOrNull(Object var0, Class<T> var1, String var2) {
      Intrinsics.checkNotNullParameter(var0, "instance");
      Intrinsics.checkNotNullParameter(var1, "fieldType");
      Intrinsics.checkNotNullParameter(var2, "fieldName");
      Class var4 = var0.getClass();

      while(true) {
         boolean var3 = Intrinsics.areEqual(var4, Object.class);
         Object var5 = null;
         if (var3) {
            if (!Intrinsics.areEqual(var2, "delegate")) {
               var0 = readFieldOrNull(var0, Object.class, "delegate");
               if (var0 != null) {
                  return readFieldOrNull(var0, var1, var2);
               }
            }

            return null;
         }

         label29: {
            try {
               Field var6 = var4.getDeclaredField(var2);
               var6.setAccessible(true);
               Object var8 = var6.get(var0);
               if (!var1.isInstance(var8)) {
                  break label29;
               }

               var5 = var1.cast(var8);
            } catch (NoSuchFieldException var7) {
               var4 = var4.getSuperclass();
               Intrinsics.checkNotNullExpressionValue(var4, "c.superclass");
               continue;
            }

            var0 = var5;
            break;
         }

         var0 = var5;
         break;
      }

      return var0;
   }

   public static final int readMedium(BufferedSource var0) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var1 = and((byte)var0.readByte(), 255);
      int var2 = and((byte)var0.readByte(), 255);
      return and((byte)var0.readByte(), 255) | var1 << 16 | var2 << 8;
   }

   public static final int skipAll(Buffer var0, byte var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var2 = 0;

      while(!var0.exhausted() && var0.getByte(0L) == var1) {
         ++var2;
         var0.readByte();
      }

      return var2;
   }

   public static final boolean skipAll(Source param0, int param1, TimeUnit param2) throws IOException {
      // $FF: Couldn't be decompiled
   }

   public static final ThreadFactory threadFactory(String var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "name");
      return new Util$$ExternalSyntheticLambda0(var0, var1);
   }

   private static final Thread threadFactory$lambda_1/* $FF was: threadFactory$lambda-1*/(String var0, boolean var1, Runnable var2) {
      Intrinsics.checkNotNullParameter(var0, "$name");
      Thread var3 = new Thread(var2, var0);
      var3.setDaemon(var1);
      return var3;
   }

   public static final void threadName(String var0, Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "name");
      Intrinsics.checkNotNullParameter(var1, "block");
      Thread var3 = Thread.currentThread();
      String var2 = var3.getName();
      var3.setName(var0);

      try {
         var1.invoke();
      } finally {
         InlineMarker.finallyStart(1);
         var3.setName(var2);
         InlineMarker.finallyEnd(1);
      }

   }

   public static final List<Header> toHeaderList(Headers var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var3 = (Iterable)RangesKt.until(0, var0.size());
      Collection var2 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         int var1 = ((IntIterator)var4).nextInt();
         var2.add(new Header(var0.name(var1), var0.value(var1)));
      }

      return (List)var2;
   }

   public static final Headers toHeaders(List<Header> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Headers.Builder var1 = new Headers.Builder();
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         Header var3 = (Header)var2.next();
         ByteString var4 = var3.component1();
         ByteString var5 = var3.component2();
         var1.addLenient$okhttp(var4.utf8(), var5.utf8());
      }

      return var1.build();
   }

   public static final String toHexString(int var0) {
      String var1 = Integer.toHexString(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "toHexString(this)");
      return var1;
   }

   public static final String toHexString(long var0) {
      String var2 = Long.toHexString(var0);
      Intrinsics.checkNotNullExpressionValue(var2, "toHexString(this)");
      return var2;
   }

   public static final String toHostHeader(HttpUrl var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      String var4;
      if (StringsKt.contains$default((CharSequence)var0.host(), (CharSequence)":", false, 2, (Object)null)) {
         StringBuilder var2 = new StringBuilder();
         var2.append('[');
         var2.append(var0.host());
         var2.append(']');
         var4 = var2.toString();
      } else {
         var4 = var0.host();
      }

      String var3;
      if (!var1) {
         var3 = var4;
         if (var0.port() == HttpUrl.Companion.defaultPort(var0.scheme())) {
            return var3;
         }
      }

      StringBuilder var5 = new StringBuilder();
      var5.append(var4);
      var5.append(':');
      var5.append(var0.port());
      var3 = var5.toString();
      return var3;
   }

   // $FF: synthetic method
   public static String toHostHeader$default(HttpUrl var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = false;
      }

      return toHostHeader(var0, var1);
   }

   public static final <T> List<T> toImmutableList(List<? extends T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0 = Collections.unmodifiableList(CollectionsKt.toMutableList((Collection)var0));
      Intrinsics.checkNotNullExpressionValue(var0, "unmodifiableList(toMutableList())");
      return var0;
   }

   public static final <K, V> Map<K, V> toImmutableMap(Map<K, ? extends V> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.isEmpty()) {
         var0 = MapsKt.emptyMap();
      } else {
         var0 = Collections.unmodifiableMap((Map)(new LinkedHashMap(var0)));
         Intrinsics.checkNotNullExpressionValue(var0, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
      }

      return var0;
   }

   public static final long toLongOrDefault(String var0, long var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");

      long var3;
      try {
         var3 = Long.parseLong(var0);
      } catch (NumberFormatException var5) {
         return var1;
      }

      var1 = var3;
      return var1;
   }

   public static final int toNonNegativeInt(String var0, int var1) {
      boolean var10001;
      Long var6;
      if (var0 == null) {
         var6 = null;
      } else {
         try {
            var6 = Long.parseLong(var0);
         } catch (NumberFormatException var5) {
            var10001 = false;
            return var1;
         }
      }

      if (var6 == null) {
         return var1;
      } else {
         long var2;
         try {
            var2 = var6;
         } catch (NumberFormatException var4) {
            var10001 = false;
            return var1;
         }

         if (var2 > 2147483647L) {
            var1 = Integer.MAX_VALUE;
         } else if (var2 < 0L) {
            var1 = 0;
         } else {
            var1 = (int)var2;
         }

         return var1;
      }
   }

   public static final String trimSubstring(String var0, int var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var1 = indexOfFirstNonAsciiWhitespace(var0, var1, var2);
      var0 = var0.substring(var1, indexOfLastNonAsciiWhitespace(var0, var1, var2));
      Intrinsics.checkNotNullExpressionValue(var0, "this as java.lang.String…ing(startIndex, endIndex)");
      return var0;
   }

   // $FF: synthetic method
   public static String trimSubstring$default(String var0, int var1, int var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = 0;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.length();
      }

      return trimSubstring(var0, var1, var2);
   }

   public static final void wait(Object var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.wait();
   }

   public static final Throwable withSuppressed(Exception var0, List<? extends Exception> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "suppressed");
      if (var1.size() > 1) {
         System.out.println(var1);
      }

      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         Exception var2 = (Exception)var3.next();
         ExceptionsKt.addSuppressed((Throwable)var0, (Throwable)var2);
      }

      return (Throwable)var0;
   }

   public static final void writeMedium(BufferedSink var0, int var1) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var0.writeByte(var1 >>> 16 & 255);
      var0.writeByte(var1 >>> 8 & 255);
      var0.writeByte(var1 & 255);
   }
}
