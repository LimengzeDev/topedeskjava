package okio;

import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.file.OpenOption;
import java.security.MessageDigest;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(
   d1 = {"okio/Okio__JvmOkioKt", "okio/Okio__OkioKt"},
   k = 4,
   mv = {1, 5, 1},
   xi = 48
)
public final class Okio {
   public static final Sink appendingSink(File var0) throws FileNotFoundException {
      return Okio__JvmOkioKt.appendingSink(var0);
   }

   public static final FileSystem asResourceFileSystem(ClassLoader var0) {
      return Okio__JvmOkioKt.asResourceFileSystem(var0);
   }

   public static final Sink blackhole() {
      return Okio__OkioKt.blackhole();
   }

   public static final BufferedSink buffer(Sink var0) {
      return Okio__OkioKt.buffer(var0);
   }

   public static final BufferedSource buffer(Source var0) {
      return Okio__OkioKt.buffer(var0);
   }

   public static final CipherSink cipherSink(Sink var0, Cipher var1) {
      return Okio__JvmOkioKt.cipherSink(var0, var1);
   }

   public static final CipherSource cipherSource(Source var0, Cipher var1) {
      return Okio__JvmOkioKt.cipherSource(var0, var1);
   }

   public static final HashingSink hashingSink(Sink var0, MessageDigest var1) {
      return Okio__JvmOkioKt.hashingSink(var0, var1);
   }

   public static final HashingSink hashingSink(Sink var0, Mac var1) {
      return Okio__JvmOkioKt.hashingSink(var0, var1);
   }

   public static final HashingSource hashingSource(Source var0, MessageDigest var1) {
      return Okio__JvmOkioKt.hashingSource(var0, var1);
   }

   public static final HashingSource hashingSource(Source var0, Mac var1) {
      return Okio__JvmOkioKt.hashingSource(var0, var1);
   }

   public static final boolean isAndroidGetsocknameError(AssertionError var0) {
      return Okio__JvmOkioKt.isAndroidGetsocknameError(var0);
   }

   public static final FileSystem openZip(FileSystem var0, Path var1) throws IOException {
      return Okio__JvmOkioKt.openZip(var0, var1);
   }

   public static final Sink sink(File var0) throws FileNotFoundException {
      return Okio__JvmOkioKt.sink(var0);
   }

   public static final Sink sink(File var0, boolean var1) throws FileNotFoundException {
      return Okio__JvmOkioKt.sink(var0, var1);
   }

   public static final Sink sink(OutputStream var0) {
      return Okio__JvmOkioKt.sink(var0);
   }

   public static final Sink sink(Socket var0) throws IOException {
      return Okio__JvmOkioKt.sink(var0);
   }

   public static final Sink sink(java.nio.file.Path var0, OpenOption... var1) throws IOException {
      return Okio__JvmOkioKt.sink(var0, var1);
   }

   // $FF: synthetic method
   public static Sink sink$default(File var0, boolean var1, int var2, Object var3) throws FileNotFoundException {
      return Okio__JvmOkioKt.sink$default(var0, var1, var2, var3);
   }

   public static final Source source(File var0) throws FileNotFoundException {
      return Okio__JvmOkioKt.source(var0);
   }

   public static final Source source(InputStream var0) {
      return Okio__JvmOkioKt.source(var0);
   }

   public static final Source source(Socket var0) throws IOException {
      return Okio__JvmOkioKt.source(var0);
   }

   public static final Source source(java.nio.file.Path var0, OpenOption... var1) throws IOException {
      return Okio__JvmOkioKt.source(var0, var1);
   }

   public static final <T extends Closeable, R> R use(T var0, Function1<? super T, ? extends R> var1) {
      return Okio__OkioKt.use(var0, var1);
   }
}
