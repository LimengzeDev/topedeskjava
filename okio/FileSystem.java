package okio;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import okio.internal.ResourceFileSystem;
import okio.internal._FileSystemKt;

@Metadata(
   d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 42\u00020\u0001:\u00014B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH&J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H&J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H&J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u000e\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0006J\u0018\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0006J\u001a\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\bH&J\u0018\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H&J\u000e\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0006J\u001a\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH&J\u000e\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0006J\u001a\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0016J\u000e\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0006J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u001a2\u0006\u0010\u0011\u001a\u00020\u0006H&J\u0018\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u001a2\u0006\u0010\u0011\u001a\u00020\u0006H&J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d2\u0006\u0010\u0011\u001a\u00020\u0006J \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u001d2\u0006\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\bH\u0016J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010\u000e\u001a\u00020\u0006J\u0012\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u000e\u001a\u00020\u0006H&J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u0006H&J\u000e\u0010$\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u0006J$\u0010$\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\bH&J:\u0010%\u001a\u0002H&\"\u0004\b\u0000\u0010&2\u0006\u0010\u0005\u001a\u00020\u00062\u0017\u0010'\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u0002H&0(¢\u0006\u0002\b*H\u0087\bø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u000e\u0010-\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u001a\u0010-\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\bH&J\u0010\u0010\u000b\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020\u0006H&JD\u0010/\u001a\u0002H&\"\u0004\b\u0000\u0010&2\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\b2\u0017\u00100\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u0002H&0(¢\u0006\u0002\b*H\u0087\bø\u0001\u0000¢\u0006\u0004\b2\u00103\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00065"},
   d2 = {"Lokio/FileSystem;", "", "()V", "appendingSink", "Lokio/Sink;", "file", "Lokio/Path;", "mustExist", "", "atomicMove", "", "source", "target", "canonicalize", "path", "copy", "createDirectories", "dir", "mustCreate", "createDirectory", "createSymlink", "delete", "deleteRecursively", "fileOrDirectory", "exists", "list", "", "listOrNull", "listRecursively", "Lkotlin/sequences/Sequence;", "followSymlinks", "metadata", "Lokio/FileMetadata;", "metadataOrNull", "openReadOnly", "Lokio/FileHandle;", "openReadWrite", "read", "T", "readerAction", "Lkotlin/Function1;", "Lokio/BufferedSource;", "Lkotlin/ExtensionFunctionType;", "-read", "(Lokio/Path;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "sink", "Lokio/Source;", "write", "writerAction", "Lokio/BufferedSink;", "-write", "(Lokio/Path;ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Companion", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public abstract class FileSystem {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final FileSystem RESOURCES;
   public static final FileSystem SYSTEM;
   public static final Path SYSTEM_TEMPORARY_DIRECTORY;

   // $FF: synthetic method
   public static Object _write$default/* $FF was: -write$default*/(FileSystem var0, Path var1, boolean var2, Function1 var3, int var4, Object var5) throws IOException {
      if (var5 != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: write");
      } else {
         if ((var4 & 2) != 0) {
            var2 = false;
         }

         Intrinsics.checkNotNullParameter(var1, "file");
         Intrinsics.checkNotNullParameter(var3, "writerAction");
         Closeable var14 = (Closeable)Okio.buffer(var0.sink(var1, var2));
         Throwable var12 = null;

         Object var13;
         try {
            var13 = var3.invoke((BufferedSink)var14);
         } finally {
            ;
         }

         if (var14 != null) {
            label106:
            try {
               var14.close();
            } catch (Throwable var11) {
               if (var12 == null) {
                  var12 = var11;
               } else {
                  ExceptionsKt.addSuppressed(var12, var11);
               }
               break label106;
            }
         }

         if (var12 == null) {
            Intrinsics.checkNotNull(var13);
            return var13;
         } else {
            throw var12;
         }
      }
   }

   static {
      JvmSystemFileSystem var0;
      try {
         Class.forName("java.nio.file.Files");
         NioSystemFileSystem var3 = new NioSystemFileSystem();
         var0 = (JvmSystemFileSystem)var3;
      } catch (ClassNotFoundException var2) {
         var0 = new JvmSystemFileSystem();
      }

      SYSTEM = (FileSystem)var0;
      Path.Companion var4 = Path.Companion;
      String var1 = System.getProperty("java.io.tmpdir");
      Intrinsics.checkNotNullExpressionValue(var1, "getProperty(\"java.io.tmpdir\")");
      SYSTEM_TEMPORARY_DIRECTORY = Path.Companion.get$default(var4, (String)var1, false, 1, (Object)null);
      ClassLoader var5 = ResourceFileSystem.class.getClassLoader();
      Intrinsics.checkNotNullExpressionValue(var5, "ResourceFileSystem::class.java.classLoader");
      RESOURCES = (FileSystem)(new ResourceFileSystem(var5, false));
   }

   // $FF: synthetic method
   public static Sink appendingSink$default(FileSystem var0, Path var1, boolean var2, int var3, Object var4) throws IOException {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         return var0.appendingSink(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: appendingSink");
      }
   }

   // $FF: synthetic method
   public static void createDirectories$default(FileSystem var0, Path var1, boolean var2, int var3, Object var4) throws IOException {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         var0.createDirectories(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectories");
      }
   }

   // $FF: synthetic method
   public static void createDirectory$default(FileSystem var0, Path var1, boolean var2, int var3, Object var4) throws IOException {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         var0.createDirectory(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createDirectory");
      }
   }

   // $FF: synthetic method
   public static void delete$default(FileSystem var0, Path var1, boolean var2, int var3, Object var4) throws IOException {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         var0.delete(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: delete");
      }
   }

   // $FF: synthetic method
   public static void deleteRecursively$default(FileSystem var0, Path var1, boolean var2, int var3, Object var4) throws IOException {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         var0.deleteRecursively(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteRecursively");
      }
   }

   // $FF: synthetic method
   public static Sequence listRecursively$default(FileSystem var0, Path var1, boolean var2, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         return var0.listRecursively(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: listRecursively");
      }
   }

   // $FF: synthetic method
   public static FileHandle openReadWrite$default(FileSystem var0, Path var1, boolean var2, boolean var3, int var4, Object var5) throws IOException {
      if (var5 == null) {
         if ((var4 & 2) != 0) {
            var2 = false;
         }

         if ((var4 & 4) != 0) {
            var3 = false;
         }

         return var0.openReadWrite(var1, var2, var3);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openReadWrite");
      }
   }

   // $FF: synthetic method
   public static Sink sink$default(FileSystem var0, Path var1, boolean var2, int var3, Object var4) throws IOException {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = false;
         }

         return var0.sink(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
      }
   }

   public final <T> T _read/* $FF was: -read*/(Path var1, Function1<? super BufferedSource, ? extends T> var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "file");
      Intrinsics.checkNotNullParameter(var2, "readerAction");
      Closeable var3 = (Closeable)Okio.buffer(this.source(var1));
      Throwable var10 = null;

      Object var11;
      try {
         var11 = var2.invoke((BufferedSource)var3);
      } finally {
         ;
      }

      if (var3 != null) {
         label85:
         try {
            var3.close();
         } catch (Throwable var9) {
            if (var10 == null) {
               var10 = var9;
            } else {
               ExceptionsKt.addSuppressed(var10, var9);
            }
            break label85;
         }
      }

      if (var10 == null) {
         Intrinsics.checkNotNull(var11);
         return var11;
      } else {
         throw var10;
      }
   }

   public final <T> T _write/* $FF was: -write*/(Path var1, boolean var2, Function1<? super BufferedSink, ? extends T> var3) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "file");
      Intrinsics.checkNotNullParameter(var3, "writerAction");
      Closeable var4 = (Closeable)Okio.buffer(this.sink(var1, var2));
      Throwable var11 = null;

      Object var12;
      try {
         var12 = var3.invoke((BufferedSink)var4);
      } finally {
         ;
      }

      if (var4 != null) {
         label85:
         try {
            var4.close();
         } catch (Throwable var10) {
            if (var11 == null) {
               var11 = var10;
            } else {
               ExceptionsKt.addSuppressed(var11, var10);
            }
            break label85;
         }
      }

      if (var11 == null) {
         Intrinsics.checkNotNull(var12);
         return var12;
      } else {
         throw var11;
      }
   }

   public final Sink appendingSink(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "file");
      return this.appendingSink(var1, false);
   }

   public abstract Sink appendingSink(Path var1, boolean var2) throws IOException;

   public abstract void atomicMove(Path var1, Path var2) throws IOException;

   public abstract Path canonicalize(Path var1) throws IOException;

   public void copy(Path var1, Path var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "target");
      _FileSystemKt.commonCopy(this, var1, var2);
   }

   public final void createDirectories(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "dir");
      this.createDirectories(var1, false);
   }

   public final void createDirectories(Path var1, boolean var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "dir");
      _FileSystemKt.commonCreateDirectories(this, var1, var2);
   }

   public final void createDirectory(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "dir");
      this.createDirectory(var1, false);
   }

   public abstract void createDirectory(Path var1, boolean var2) throws IOException;

   public abstract void createSymlink(Path var1, Path var2) throws IOException;

   public final void delete(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "path");
      this.delete(var1, false);
   }

   public abstract void delete(Path var1, boolean var2) throws IOException;

   public final void deleteRecursively(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "fileOrDirectory");
      this.deleteRecursively(var1, false);
   }

   public void deleteRecursively(Path var1, boolean var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "fileOrDirectory");
      _FileSystemKt.commonDeleteRecursively(this, var1, var2);
   }

   public final boolean exists(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "path");
      return _FileSystemKt.commonExists(this, var1);
   }

   public abstract List<Path> list(Path var1) throws IOException;

   public abstract List<Path> listOrNull(Path var1);

   public final Sequence<Path> listRecursively(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      return this.listRecursively(var1, false);
   }

   public Sequence<Path> listRecursively(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      return _FileSystemKt.commonListRecursively(this, var1, var2);
   }

   public final FileMetadata metadata(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "path");
      return _FileSystemKt.commonMetadata(this, var1);
   }

   public abstract FileMetadata metadataOrNull(Path var1) throws IOException;

   public abstract FileHandle openReadOnly(Path var1) throws IOException;

   public final FileHandle openReadWrite(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "file");
      return this.openReadWrite(var1, false, false);
   }

   public abstract FileHandle openReadWrite(Path var1, boolean var2, boolean var3) throws IOException;

   public final Sink sink(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "file");
      return this.sink(var1, false);
   }

   public abstract Sink sink(Path var1, boolean var2) throws IOException;

   public abstract Source source(Path var1) throws IOException;

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\b"},
      d2 = {"Lokio/FileSystem$Companion;", "", "()V", "RESOURCES", "Lokio/FileSystem;", "SYSTEM", "SYSTEM_TEMPORARY_DIRECTORY", "Lokio/Path;", "okio"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
