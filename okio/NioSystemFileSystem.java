package okio;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u0010H\u0002¢\u0006\u0002\u0010\u0011¨\u0006\u0012"},
   d2 = {"Lokio/NioSystemFileSystem;", "Lokio/JvmSystemFileSystem;", "()V", "atomicMove", "", "source", "Lokio/Path;", "target", "createSymlink", "metadataOrNull", "Lokio/FileMetadata;", "path", "toString", "", "zeroToNull", "", "Ljava/nio/file/attribute/FileTime;", "(Ljava/nio/file/attribute/FileTime;)Ljava/lang/Long;", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class NioSystemFileSystem extends JvmSystemFileSystem {
   private final Long zeroToNull(FileTime var1) {
      Long var3 = var1.toMillis();
      boolean var2;
      if (((Number)var3).longValue() != 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (!var2) {
         var3 = null;
      }

      return var3;
   }

   public void atomicMove(Path var1, Path var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "target");

      try {
         Files.move(var1.toNioPath(), var2.toNioPath(), (CopyOption)StandardCopyOption.ATOMIC_MOVE, (CopyOption)StandardCopyOption.REPLACE_EXISTING);
      } catch (NoSuchFileException var3) {
         throw new FileNotFoundException(var3.getMessage());
      } catch (UnsupportedOperationException var4) {
         throw new IOException("atomic move not supported");
      }
   }

   public void createSymlink(Path var1, Path var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "target");
      Files.createSymbolicLink(var1.toNioPath(), var2.toNioPath());
   }

   public FileMetadata metadataOrNull(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "path");
      java.nio.file.Path var11 = var1.toNioPath();
      Long var8 = null;

      BasicFileAttributes var9;
      try {
         var9 = Files.readAttributes(var11, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);
      } catch (FileSystemException | NoSuchFileException var10) {
         return null;
      }

      if (var9.isSymbolicLink()) {
         var11 = Files.readSymbolicLink(var11);
      } else {
         var11 = (java.nio.file.Path)null;
         var11 = null;
      }

      boolean var3 = var9.isRegularFile();
      boolean var2 = var9.isDirectory();
      if (var11 == null) {
         var1 = null;
      } else {
         var1 = Path.Companion.get$default(Path.Companion, (java.nio.file.Path)var11, false, 1, (Object)null);
      }

      long var4 = var9.size();
      FileTime var6 = var9.creationTime();
      Long var12;
      if (var6 == null) {
         var12 = null;
      } else {
         var12 = this.zeroToNull(var6);
      }

      FileTime var7 = var9.lastModifiedTime();
      Long var13;
      if (var7 == null) {
         var13 = null;
      } else {
         var13 = this.zeroToNull(var7);
      }

      FileTime var14 = var9.lastAccessTime();
      if (var14 != null) {
         var8 = this.zeroToNull(var14);
      }

      return new FileMetadata(var3, var2, var1, var4, var12, var13, var8, (Map)null, 128, (DefaultConstructorMarker)null);
   }

   public String toString() {
      return "NioSystemFileSystem";
   }
}
