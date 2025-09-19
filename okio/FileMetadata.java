package okio;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KClasses;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\u0010\u000fJu\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0018\b\u0002\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\u0002\u0010\u001cJ'\u0010\u001d\u001a\u0004\u0018\u0001H\u001e\"\b\b\u0000\u0010\u001e*\u00020\u00012\u000e\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u001e0\u000e¢\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\"H\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R!\u0010\f\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\u0004\u0012\u00020\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0015R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006#"},
   d2 = {"Lokio/FileMetadata;", "", "isRegularFile", "", "isDirectory", "symlinkTarget", "Lokio/Path;", "size", "", "createdAtMillis", "lastModifiedAtMillis", "lastAccessedAtMillis", "extras", "", "Lkotlin/reflect/KClass;", "(ZZLokio/Path;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Map;)V", "getCreatedAtMillis", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getExtras", "()Ljava/util/Map;", "()Z", "getLastAccessedAtMillis", "getLastModifiedAtMillis", "getSize", "getSymlinkTarget", "()Lokio/Path;", "copy", "(ZZLokio/Path;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/util/Map;)Lokio/FileMetadata;", "extra", "T", "type", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "toString", "", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class FileMetadata {
   private final Long createdAtMillis;
   private final Map<KClass<?>, Object> extras;
   private final boolean isDirectory;
   private final boolean isRegularFile;
   private final Long lastAccessedAtMillis;
   private final Long lastModifiedAtMillis;
   private final Long size;
   private final Path symlinkTarget;

   public FileMetadata() {
      this(false, false, (Path)null, (Long)null, (Long)null, (Long)null, (Long)null, (Map)null, 255, (DefaultConstructorMarker)null);
   }

   public FileMetadata(boolean var1, boolean var2, Path var3, Long var4, Long var5, Long var6, Long var7, Map<KClass<?>, ? extends Object> var8) {
      Intrinsics.checkNotNullParameter(var8, "extras");
      super();
      this.isRegularFile = var1;
      this.isDirectory = var2;
      this.symlinkTarget = var3;
      this.size = var4;
      this.createdAtMillis = var5;
      this.lastModifiedAtMillis = var6;
      this.lastAccessedAtMillis = var7;
      this.extras = MapsKt.toMap(var8);
   }

   // $FF: synthetic method
   public FileMetadata(boolean var1, boolean var2, Path var3, Long var4, Long var5, Long var6, Long var7, Map var8, int var9, DefaultConstructorMarker var10) {
      boolean var11 = false;
      if ((var9 & 1) != 0) {
         var1 = false;
      }

      if ((var9 & 2) != 0) {
         var2 = var11;
      }

      var10 = null;
      if ((var9 & 4) != 0) {
         var3 = null;
      }

      if ((var9 & 8) != 0) {
         var4 = null;
      }

      if ((var9 & 16) != 0) {
         var5 = null;
      }

      if ((var9 & 32) != 0) {
         var6 = null;
      }

      if ((var9 & 64) != 0) {
         var7 = var10;
      }

      if ((var9 & 128) != 0) {
         var8 = MapsKt.emptyMap();
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   // $FF: synthetic method
   public static FileMetadata copy$default(FileMetadata var0, boolean var1, boolean var2, Path var3, Long var4, Long var5, Long var6, Long var7, Map var8, int var9, Object var10) {
      if ((var9 & 1) != 0) {
         var1 = var0.isRegularFile;
      }

      if ((var9 & 2) != 0) {
         var2 = var0.isDirectory;
      }

      if ((var9 & 4) != 0) {
         var3 = var0.symlinkTarget;
      }

      if ((var9 & 8) != 0) {
         var4 = var0.size;
      }

      if ((var9 & 16) != 0) {
         var5 = var0.createdAtMillis;
      }

      if ((var9 & 32) != 0) {
         var6 = var0.lastModifiedAtMillis;
      }

      if ((var9 & 64) != 0) {
         var7 = var0.lastAccessedAtMillis;
      }

      if ((var9 & 128) != 0) {
         var8 = var0.extras;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public final FileMetadata copy(boolean var1, boolean var2, Path var3, Long var4, Long var5, Long var6, Long var7, Map<KClass<?>, ? extends Object> var8) {
      Intrinsics.checkNotNullParameter(var8, "extras");
      return new FileMetadata(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public final <T> T extra(KClass<? extends T> var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      Object var2 = this.extras.get(var1);
      return var2 == null ? null : KClasses.cast(var1, var2);
   }

   public final Long getCreatedAtMillis() {
      return this.createdAtMillis;
   }

   public final Map<KClass<?>, Object> getExtras() {
      return this.extras;
   }

   public final Long getLastAccessedAtMillis() {
      return this.lastAccessedAtMillis;
   }

   public final Long getLastModifiedAtMillis() {
      return this.lastModifiedAtMillis;
   }

   public final Long getSize() {
      return this.size;
   }

   public final Path getSymlinkTarget() {
      return this.symlinkTarget;
   }

   public final boolean isDirectory() {
      return this.isDirectory;
   }

   public final boolean isRegularFile() {
      return this.isRegularFile;
   }

   public String toString() {
      List var1 = (List)(new ArrayList());
      if (this.isRegularFile) {
         ((Collection)var1).add("isRegularFile");
      }

      if (this.isDirectory) {
         ((Collection)var1).add("isDirectory");
      }

      Long var2 = this.size;
      if (var2 != null) {
         ((Collection)var1).add(Intrinsics.stringPlus("byteCount=", var2));
      }

      var2 = this.createdAtMillis;
      if (var2 != null) {
         ((Collection)var1).add(Intrinsics.stringPlus("createdAt=", var2));
      }

      var2 = this.lastModifiedAtMillis;
      if (var2 != null) {
         ((Collection)var1).add(Intrinsics.stringPlus("lastModifiedAt=", var2));
      }

      var2 = this.lastAccessedAtMillis;
      if (var2 != null) {
         ((Collection)var1).add(Intrinsics.stringPlus("lastAccessedAt=", var2));
      }

      if (this.extras.isEmpty() ^ true) {
         ((Collection)var1).add(Intrinsics.stringPlus("extras=", this.extras));
      }

      return CollectionsKt.joinToString$default((Iterable)var1, (CharSequence)", ", (CharSequence)"FileMetadata(", (CharSequence)")", 0, (CharSequence)null, (Function1)null, 56, (Object)null);
   }
}
