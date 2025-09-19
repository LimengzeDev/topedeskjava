package okio.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Path;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0010\b\u0000\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t¢\u0006\u0002\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u001eR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u000f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001a¨\u0006$"},
   d2 = {"Lokio/internal/ZipEntry;", "", "canonicalPath", "Lokio/Path;", "isDirectory", "", "comment", "", "crc", "", "compressedSize", "size", "compressionMethod", "", "lastModifiedAtMillis", "offset", "(Lokio/Path;ZLjava/lang/String;JJJILjava/lang/Long;J)V", "getCanonicalPath", "()Lokio/Path;", "children", "", "getChildren", "()Ljava/util/List;", "getComment", "()Ljava/lang/String;", "getCompressedSize", "()J", "getCompressionMethod", "()I", "getCrc", "()Z", "getLastModifiedAtMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getOffset", "getSize", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class ZipEntry {
   private final Path canonicalPath;
   private final List<Path> children;
   private final String comment;
   private final long compressedSize;
   private final int compressionMethod;
   private final long crc;
   private final boolean isDirectory;
   private final Long lastModifiedAtMillis;
   private final long offset;
   private final long size;

   public ZipEntry(Path var1, boolean var2, String var3, long var4, long var6, long var8, int var10, Long var11, long var12) {
      Intrinsics.checkNotNullParameter(var1, "canonicalPath");
      Intrinsics.checkNotNullParameter(var3, "comment");
      super();
      this.canonicalPath = var1;
      this.isDirectory = var2;
      this.comment = var3;
      this.crc = var4;
      this.compressedSize = var6;
      this.size = var8;
      this.compressionMethod = var10;
      this.lastModifiedAtMillis = var11;
      this.offset = var12;
      this.children = (List)(new ArrayList());
   }

   // $FF: synthetic method
   public ZipEntry(Path var1, boolean var2, String var3, long var4, long var6, long var8, int var10, Long var11, long var12, int var14, DefaultConstructorMarker var15) {
      if ((var14 & 2) != 0) {
         var2 = false;
      }

      if ((var14 & 4) != 0) {
         var3 = "";
      }

      long var16 = -1L;
      if ((var14 & 8) != 0) {
         var4 = -1L;
      }

      if ((var14 & 16) != 0) {
         var6 = -1L;
      }

      if ((var14 & 32) != 0) {
         var8 = -1L;
      }

      if ((var14 & 64) != 0) {
         var10 = -1;
      }

      if ((var14 & 128) != 0) {
         var11 = null;
      }

      if ((var14 & 256) != 0) {
         var12 = var16;
      }

      this(var1, var2, var3, var4, var6, var8, var10, var11, var12);
   }

   public final Path getCanonicalPath() {
      return this.canonicalPath;
   }

   public final List<Path> getChildren() {
      return this.children;
   }

   public final String getComment() {
      return this.comment;
   }

   public final long getCompressedSize() {
      return this.compressedSize;
   }

   public final int getCompressionMethod() {
      return this.compressionMethod;
   }

   public final long getCrc() {
      return this.crc;
   }

   public final Long getLastModifiedAtMillis() {
      return this.lastModifiedAtMillis;
   }

   public final long getOffset() {
      return this.offset;
   }

   public final long getSize() {
      return this.size;
   }

   public final boolean isDirectory() {
      return this.isDirectory;
   }
}
