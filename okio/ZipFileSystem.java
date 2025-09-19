package okio;

import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.zip.Inflater;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.internal.FixedLengthSource;
import okio.internal.ZipEntry;
import okio.internal.ZipKt;

@Metadata(
   d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001'B5\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0016J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0016J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u000fH\u0016J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0016J\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u001d2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J \u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u000fH\u0002J\u0018\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020\u0003H\u0016J\u0012\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010\u0015\u001a\u00020\u0003H\u0016J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\r\u001a\u00020\u0003H\u0016J \u0010$\u001a\u00020#2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010%\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u0003H\u0016R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("},
   d2 = {"Lokio/ZipFileSystem;", "Lokio/FileSystem;", "zipPath", "Lokio/Path;", "fileSystem", "entries", "", "Lokio/internal/ZipEntry;", "comment", "", "(Lokio/Path;Lokio/FileSystem;Ljava/util/Map;Ljava/lang/String;)V", "appendingSink", "Lokio/Sink;", "file", "mustExist", "", "atomicMove", "", "source", "target", "canonicalize", "path", "canonicalizeInternal", "createDirectory", "dir", "mustCreate", "createSymlink", "delete", "list", "", "throwOnFailure", "listOrNull", "metadataOrNull", "Lokio/FileMetadata;", "openReadOnly", "Lokio/FileHandle;", "openReadWrite", "sink", "Lokio/Source;", "Companion", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class ZipFileSystem extends FileSystem {
   private static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   @Deprecated
   private static final Path ROOT;
   private final String comment;
   private final Map<Path, ZipEntry> entries;
   private final FileSystem fileSystem;
   private final Path zipPath;

   static {
      ROOT = Path.Companion.get$default(Path.Companion, (String)"/", false, 1, (Object)null);
   }

   public ZipFileSystem(Path var1, FileSystem var2, Map<Path, ZipEntry> var3, String var4) {
      Intrinsics.checkNotNullParameter(var1, "zipPath");
      Intrinsics.checkNotNullParameter(var2, "fileSystem");
      Intrinsics.checkNotNullParameter(var3, "entries");
      super();
      this.zipPath = var1;
      this.fileSystem = var2;
      this.entries = var3;
      this.comment = var4;
   }

   private final Path canonicalizeInternal(Path var1) {
      return ROOT.resolve(var1, true);
   }

   private final List<Path> list(Path var1, boolean var2) {
      Path var3 = this.canonicalizeInternal(var1);
      ZipEntry var4 = (ZipEntry)this.entries.get(var3);
      if (var4 == null) {
         if (!var2) {
            return null;
         } else {
            throw new IOException(Intrinsics.stringPlus("not a directory: ", var1));
         }
      } else {
         return CollectionsKt.toList((Iterable)var4.getChildren());
      }
   }

   public Sink appendingSink(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      throw new IOException("zip file systems are read-only");
   }

   public void atomicMove(Path var1, Path var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "target");
      throw new IOException("zip file systems are read-only");
   }

   public Path canonicalize(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "path");
      return this.canonicalizeInternal(var1);
   }

   public void createDirectory(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      throw new IOException("zip file systems are read-only");
   }

   public void createSymlink(Path var1, Path var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "target");
      throw new IOException("zip file systems are read-only");
   }

   public void delete(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "path");
      throw new IOException("zip file systems are read-only");
   }

   public List<Path> list(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      List var2 = this.list(var1, true);
      Intrinsics.checkNotNull(var2);
      return var2;
   }

   public List<Path> listOrNull(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      return this.list(var1, false);
   }

   public FileMetadata metadataOrNull(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "path");
      var1 = this.canonicalizeInternal(var1);
      ZipEntry var5 = (ZipEntry)this.entries.get(var1);
      Object var4 = null;
      if (var5 == null) {
         return null;
      } else {
         boolean var3 = var5.isDirectory();
         boolean var2 = var5.isDirectory();
         Long var14;
         if (var5.isDirectory()) {
            var14 = null;
         } else {
            var14 = var5.getSize();
         }

         FileMetadata var6 = new FileMetadata(var3 ^ true, var2, (Path)null, var14, (Long)null, var5.getLastModifiedAtMillis(), (Long)null, (Map)null, 128, (DefaultConstructorMarker)null);
         if (var5.getOffset() == -1L) {
            return var6;
         } else {
            Closeable var7 = (Closeable)this.fileSystem.openReadOnly(this.zipPath);

            BufferedSource var16;
            try {
               var16 = Okio.buffer(((FileHandle)var7).source(var5.getOffset()));
            } finally {
               ;
            }

            Throwable var15 = (Throwable)var4;
            if (var7 != null) {
               label124:
               try {
                  var7.close();
               } catch (Throwable var13) {
                  if (var4 == null) {
                     var15 = var13;
                  } else {
                     ExceptionsKt.addSuppressed((Throwable)var4, var13);
                  }
                  break label124;
               }
            }

            if (var15 == null) {
               Intrinsics.checkNotNull(var16);
               return ZipKt.readLocalHeader(var16, var6);
            } else {
               throw var15;
            }
         }
      }
   }

   public FileHandle openReadOnly(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "file");
      throw new UnsupportedOperationException("not implemented yet!");
   }

   public FileHandle openReadWrite(Path var1, boolean var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "file");
      throw new IOException("zip entries are not writable");
   }

   public Sink sink(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      throw new IOException("zip file systems are read-only");
   }

   public Source source(Path var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "path");
      Path var2 = this.canonicalizeInternal(var1);
      ZipEntry var4 = (ZipEntry)this.entries.get(var2);
      if (var4 != null) {
         Closeable var3 = (Closeable)this.fileSystem.openReadOnly(this.zipPath);
         Throwable var11 = null;

         BufferedSource var12;
         try {
            var12 = Okio.buffer(((FileHandle)var3).source(var4.getOffset()));
         } finally {
            ;
         }

         if (var3 != null) {
            label110:
            try {
               var3.close();
            } catch (Throwable var10) {
               if (var11 == null) {
                  var11 = var10;
               } else {
                  ExceptionsKt.addSuppressed(var11, var10);
               }
               break label110;
            }
         }

         if (var11 == null) {
            Intrinsics.checkNotNull(var12);
            ZipKt.skipLocalHeader(var12);
            Source var13;
            if (var4.getCompressionMethod() == 0) {
               var13 = (Source)(new FixedLengthSource((Source)var12, var4.getSize(), true));
            } else {
               var13 = (Source)(new FixedLengthSource((Source)(new InflaterSource((Source)(new FixedLengthSource((Source)var12, var4.getCompressedSize(), true)), new Inflater(true))), var4.getSize(), false));
            }

            return var13;
         } else {
            throw var11;
         }
      } else {
         throw new FileNotFoundException(Intrinsics.stringPlus("no such file: ", var1));
      }
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"},
      d2 = {"Lokio/ZipFileSystem$Companion;", "", "()V", "ROOT", "Lokio/Path;", "getROOT", "()Lokio/Path;", "okio"},
      k = 1,
      mv = {1, 5, 1},
      xi = 48
   )
   private static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final Path getROOT() {
         return ZipFileSystem.ROOT;
      }
   }
}
