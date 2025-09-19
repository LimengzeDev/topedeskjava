package okio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u0018\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00152\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J \u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u0018\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u0006H\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J \u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\f\u0010!\u001a\u00020\n*\u00020\u0006H\u0002J\f\u0010\"\u001a\u00020\n*\u00020\u0006H\u0002¨\u0006#"},
   d2 = {"Lokio/JvmSystemFileSystem;", "Lokio/FileSystem;", "()V", "appendingSink", "Lokio/Sink;", "file", "Lokio/Path;", "mustExist", "", "atomicMove", "", "source", "target", "canonicalize", "path", "createDirectory", "dir", "mustCreate", "createSymlink", "delete", "list", "", "throwOnFailure", "listOrNull", "metadataOrNull", "Lokio/FileMetadata;", "openReadOnly", "Lokio/FileHandle;", "openReadWrite", "sink", "Lokio/Source;", "toString", "", "requireCreate", "requireExist", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public class JvmSystemFileSystem extends FileSystem {
   private final List<Path> list(Path var1, boolean var2) {
      File var6 = var1.toFile();
      String[] var5 = var6.list();
      if (var5 == null) {
         if (var2) {
            if (!var6.exists()) {
               throw new FileNotFoundException(Intrinsics.stringPlus("no such file: ", var1));
            } else {
               throw new IOException(Intrinsics.stringPlus("failed to list ", var1));
            }
         } else {
            return null;
         }
      } else {
         Collection var9 = (Collection)((List)(new ArrayList()));
         int var4 = var5.length;

         for(int var3 = 0; var3 < var4; ++var3) {
            String var7 = var5[var3];
            Intrinsics.checkNotNullExpressionValue(var7, "it");
            var9.add(var1.resolve(var7));
         }

         List var8 = (List)var9;
         CollectionsKt.sort(var8);
         return var8;
      }
   }

   private final void requireCreate(Path var1) {
      if (this.exists(var1)) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append(" already exists.");
         throw new IOException(var2.toString());
      }
   }

   private final void requireExist(Path var1) {
      if (!this.exists(var1)) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append(" doesn't exist.");
         throw new IOException(var2.toString());
      }
   }

   public Sink appendingSink(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      if (var2) {
         this.requireExist(var1);
      }

      return Okio.sink(var1.toFile(), true);
   }

   public void atomicMove(Path var1, Path var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "target");
      if (!var1.toFile().renameTo(var2.toFile())) {
         StringBuilder var3 = new StringBuilder();
         var3.append("failed to move ");
         var3.append(var1);
         var3.append(" to ");
         var3.append(var2);
         throw new IOException(var3.toString());
      }
   }

   public Path canonicalize(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "path");
      File var2 = var1.toFile().getCanonicalFile();
      if (var2.exists()) {
         Path.Companion var3 = Path.Companion;
         Intrinsics.checkNotNullExpressionValue(var2, "canonicalFile");
         return Path.Companion.get$default(var3, (File)var2, false, 1, (Object)null);
      } else {
         throw new FileNotFoundException("no such file");
      }
   }

   public void createDirectory(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "dir");
      if (!var1.toFile().mkdir()) {
         FileMetadata var4 = this.metadataOrNull(var1);
         boolean var3 = false;
         if (var4 != null && var4.isDirectory()) {
            var3 = true;
         }

         if (var3) {
            if (var2) {
               StringBuilder var5 = new StringBuilder();
               var5.append(var1);
               var5.append(" already exist.");
               throw new IOException(var5.toString());
            }
         } else {
            throw new IOException(Intrinsics.stringPlus("failed to create directory: ", var1));
         }
      }
   }

   public void createSymlink(Path var1, Path var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "target");
      throw new IOException("unsupported");
   }

   public void delete(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "path");
      File var3 = var1.toFile();
      if (!var3.delete()) {
         if (var3.exists()) {
            throw new IOException(Intrinsics.stringPlus("failed to delete ", var1));
         }

         if (var2) {
            throw new FileNotFoundException(Intrinsics.stringPlus("no such file: ", var1));
         }
      }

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
      File var8 = var1.toFile();
      boolean var2 = var8.isFile();
      boolean var3 = var8.isDirectory();
      long var6 = var8.lastModified();
      long var4 = var8.length();
      return !var2 && !var3 && var6 == 0L && var4 == 0L && !var8.exists() ? null : new FileMetadata(var2, var3, (Path)null, var4, (Long)null, var6, (Long)null, (Map)null, 128, (DefaultConstructorMarker)null);
   }

   public FileHandle openReadOnly(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "file");
      return (FileHandle)(new JvmFileHandle(false, new RandomAccessFile(var1.toFile(), "r")));
   }

   public FileHandle openReadWrite(Path var1, boolean var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "file");
      boolean var4;
      if (var2 && var3) {
         var4 = false;
      } else {
         var4 = true;
      }

      if (var4) {
         if (var2) {
            this.requireCreate(var1);
         }

         if (var3) {
            this.requireExist(var1);
         }

         return (FileHandle)(new JvmFileHandle(true, new RandomAccessFile(var1.toFile(), "rw")));
      } else {
         throw (Throwable)(new IllegalArgumentException("Cannot require mustCreate and mustExist at the same time.".toString()));
      }
   }

   public Sink sink(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "file");
      if (var2) {
         this.requireCreate(var1);
      }

      return Okio.sink$default(var1.toFile(), false, 1, (Object)null);
   }

   public Source source(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "file");
      return Okio.source(var1.toFile());
   }

   public String toString() {
      return "JvmSystemFileSystem";
   }
}
