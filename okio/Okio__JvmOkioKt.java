package okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.internal.ResourceFileSystem;
import okio.internal.ZipKt;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000\u0088\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\b\u001a\u00020\t*\u00020\n\u001a\n\u0010\u000b\u001a\u00020\f*\u00020\r\u001a\u0012\u0010\u000e\u001a\u00020\u000f*\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u0012\u0010\u0012\u001a\u00020\u0013*\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u0012\u0010\u0015\u001a\u00020\u0016*\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018\u001a\u0012\u0010\u0015\u001a\u00020\u0016*\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a\u001a\u0012\u0010\u001b\u001a\u00020\u001c*\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018\u001a\u0012\u0010\u001b\u001a\u00020\u001c*\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a\u001a\u0012\u0010\u001d\u001a\u00020\f*\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001f\u001a\u0016\u0010 \u001a\u00020\t*\u00020\n2\b\b\u0002\u0010!\u001a\u00020\u0004H\u0007\u001a\n\u0010 \u001a\u00020\t*\u00020\"\u001a\n\u0010 \u001a\u00020\t*\u00020#\u001a%\u0010 \u001a\u00020\t*\u00020$2\u0012\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020'0&\"\u00020'H\u0007¢\u0006\u0002\u0010(\u001a\n\u0010)\u001a\u00020\u0014*\u00020\n\u001a\n\u0010)\u001a\u00020\u0014*\u00020*\u001a\n\u0010)\u001a\u00020\u0014*\u00020#\u001a%\u0010)\u001a\u00020\u0014*\u00020$2\u0012\u0010%\u001a\n\u0012\u0006\b\u0001\u0012\u00020'0&\"\u00020'H\u0007¢\u0006\u0002\u0010+\"\u0016\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001c\u0010\u0003\u001a\u00020\u0004*\u00060\u0005j\u0002`\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0007¨\u0006,"},
   d2 = {"logger", "Ljava/util/logging/Logger;", "kotlin.jvm.PlatformType", "isAndroidGetsocknameError", "", "Ljava/lang/AssertionError;", "Lkotlin/AssertionError;", "(Ljava/lang/AssertionError;)Z", "appendingSink", "Lokio/Sink;", "Ljava/io/File;", "asResourceFileSystem", "Lokio/FileSystem;", "Ljava/lang/ClassLoader;", "cipherSink", "Lokio/CipherSink;", "cipher", "Ljavax/crypto/Cipher;", "cipherSource", "Lokio/CipherSource;", "Lokio/Source;", "hashingSink", "Lokio/HashingSink;", "digest", "Ljava/security/MessageDigest;", "mac", "Ljavax/crypto/Mac;", "hashingSource", "Lokio/HashingSource;", "openZip", "zipPath", "Lokio/Path;", "sink", "append", "Ljava/io/OutputStream;", "Ljava/net/Socket;", "Ljava/nio/file/Path;", "options", "", "Ljava/nio/file/OpenOption;", "(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Lokio/Sink;", "source", "Ljava/io/InputStream;", "(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Lokio/Source;", "okio"},
   k = 5,
   mv = {1, 5, 1},
   xi = 48,
   xs = "okio/Okio"
)
final class Okio__JvmOkioKt {
   private static final Logger logger = Logger.getLogger("okio.Okio");

   // $FF: synthetic method
   public static final Logger access$getLogger$p() {
      return logger;
   }

   public static final Sink appendingSink(File var0) throws FileNotFoundException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return Okio.sink((OutputStream)(new FileOutputStream(var0, true)));
   }

   public static final FileSystem asResourceFileSystem(ClassLoader var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (FileSystem)(new ResourceFileSystem(var0, true));
   }

   public static final CipherSink cipherSink(Sink var0, Cipher var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "cipher");
      return new CipherSink(Okio.buffer(var0), var1);
   }

   public static final CipherSource cipherSource(Source var0, Cipher var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "cipher");
      return new CipherSource(Okio.buffer(var0), var1);
   }

   public static final HashingSink hashingSink(Sink var0, MessageDigest var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "digest");
      return new HashingSink(var0, var1);
   }

   public static final HashingSink hashingSink(Sink var0, Mac var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "mac");
      return new HashingSink(var0, var1);
   }

   public static final HashingSource hashingSource(Source var0, MessageDigest var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "digest");
      return new HashingSource(var0, var1);
   }

   public static final HashingSource hashingSource(Source var0, Mac var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "mac");
      return new HashingSource(var0, var1);
   }

   public static final boolean isAndroidGetsocknameError(AssertionError var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Throwable var4 = var0.getCause();
      boolean var3 = false;
      boolean var2 = var3;
      if (var4 != null) {
         String var5 = var0.getMessage();
         boolean var1;
         if (var5 == null) {
            var1 = false;
         } else {
            var1 = StringsKt.contains$default((CharSequence)var5, (CharSequence)"getsockname failed", false, 2, (Object)null);
         }

         var2 = var3;
         if (var1) {
            var2 = true;
         }
      }

      return var2;
   }

   public static final FileSystem openZip(FileSystem var0, Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "zipPath");
      return (FileSystem)ZipKt.openZip$default(var1, var0, (Function1)null, 4, (Object)null);
   }

   public static final Sink sink(File var0) throws FileNotFoundException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return Okio.sink$default(var0, false, 1, (Object)null);
   }

   public static final Sink sink(File var0, boolean var1) throws FileNotFoundException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return Okio.sink((OutputStream)(new FileOutputStream(var0, var1)));
   }

   public static final Sink sink(OutputStream var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (Sink)(new OutputStreamSink(var0, new Timeout()));
   }

   public static final Sink sink(Socket var0) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      SocketAsyncTimeout var1 = new SocketAsyncTimeout(var0);
      OutputStream var2 = var0.getOutputStream();
      Intrinsics.checkNotNullExpressionValue(var2, "getOutputStream()");
      return var1.sink((Sink)(new OutputStreamSink(var2, (Timeout)var1)));
   }

   public static final Sink sink(java.nio.file.Path var0, OpenOption... var1) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "options");
      OutputStream var2 = Files.newOutputStream(var0, (OpenOption[])Arrays.copyOf(var1, var1.length));
      Intrinsics.checkNotNullExpressionValue(var2, "newOutputStream(this, *options)");
      return Okio.sink(var2);
   }

   // $FF: synthetic method
   public static Sink sink$default(File var0, boolean var1, int var2, Object var3) throws FileNotFoundException {
      if ((var2 & 1) != 0) {
         var1 = false;
      }

      return Okio.sink(var0, var1);
   }

   public static final Source source(File var0) throws FileNotFoundException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (Source)(new InputStreamSource((InputStream)(new FileInputStream(var0)), Timeout.NONE));
   }

   public static final Source source(InputStream var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return (Source)(new InputStreamSource(var0, new Timeout()));
   }

   public static final Source source(Socket var0) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      SocketAsyncTimeout var1 = new SocketAsyncTimeout(var0);
      InputStream var2 = var0.getInputStream();
      Intrinsics.checkNotNullExpressionValue(var2, "getInputStream()");
      return var1.source((Source)(new InputStreamSource(var2, (Timeout)var1)));
   }

   public static final Source source(java.nio.file.Path var0, OpenOption... var1) throws IOException {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "options");
      InputStream var2 = Files.newInputStream(var0, (OpenOption[])Arrays.copyOf(var1, var1.length));
      Intrinsics.checkNotNullExpressionValue(var2, "newInputStream(this, *options)");
      return Okio.source(var2);
   }
}
