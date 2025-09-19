package okio;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.internal._PathKt;

@Metadata(
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001.B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0011\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0000H\u0096\u0002J\u0016\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\rH\u0087\u0002¢\u0006\u0002\b\"J\u0016\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0003H\u0087\u0002¢\u0006\u0002\b\"J\u0016\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0002\b\"J\u0013\u0010#\u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010$H\u0096\u0002J\b\u0010%\u001a\u00020\u001eH\u0016J\u0006\u0010&\u001a\u00020\u0000J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0000J\u0018\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\r2\b\b\u0002\u0010(\u001a\u00020\bJ\u0018\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\bJ\u0018\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u00002\b\b\u0002\u0010(\u001a\u00020\bJ\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u00020,H\u0007J\b\u0010-\u001a\u00020\rH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0011\u0010\n\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00008G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00008F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00158F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b8G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001c¨\u0006/"},
   d2 = {"Lokio/Path;", "", "bytes", "Lokio/ByteString;", "(Lokio/ByteString;)V", "getBytes$okio", "()Lokio/ByteString;", "isAbsolute", "", "()Z", "isRelative", "isRoot", "name", "", "()Ljava/lang/String;", "nameBytes", "parent", "()Lokio/Path;", "root", "getRoot", "segments", "", "getSegments", "()Ljava/util/List;", "segmentsBytes", "getSegmentsBytes", "volumeLetter", "", "()Ljava/lang/Character;", "compareTo", "", "other", "div", "child", "resolve", "equals", "", "hashCode", "normalized", "relativeTo", "normalize", "toFile", "Ljava/io/File;", "toNioPath", "Ljava/nio/file/Path;", "toString", "Companion", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class Path implements Comparable<Path> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String DIRECTORY_SEPARATOR;
   private final ByteString bytes;

   static {
      String var0 = File.separator;
      Intrinsics.checkNotNullExpressionValue(var0, "separator");
      DIRECTORY_SEPARATOR = var0;
   }

   public Path(ByteString var1) {
      Intrinsics.checkNotNullParameter(var1, "bytes");
      super();
      this.bytes = var1;
   }

   @JvmStatic
   public static final Path get(File var0) {
      return Companion.get(var0);
   }

   @JvmStatic
   public static final Path get(File var0, boolean var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final Path get(String var0) {
      return Companion.get(var0);
   }

   @JvmStatic
   public static final Path get(String var0, boolean var1) {
      return Companion.get(var0, var1);
   }

   @JvmStatic
   public static final Path get(java.nio.file.Path var0) {
      return Companion.get(var0);
   }

   @JvmStatic
   public static final Path get(java.nio.file.Path var0, boolean var1) {
      return Companion.get(var0, var1);
   }

   // $FF: synthetic method
   public static Path resolve$default(Path var0, String var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      return var0.resolve(var1, var2);
   }

   // $FF: synthetic method
   public static Path resolve$default(Path var0, ByteString var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      return var0.resolve(var1, var2);
   }

   // $FF: synthetic method
   public static Path resolve$default(Path var0, Path var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      return var0.resolve(var1, var2);
   }

   public int compareTo(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "other");
      return this.getBytes$okio().compareTo(var1.getBytes$okio());
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof Path && Intrinsics.areEqual(((Path)var1).getBytes$okio(), this.getBytes$okio())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final ByteString getBytes$okio() {
      return this.bytes;
   }

   public final Path getRoot() {
      int var1 = _PathKt.access$rootLength(this);
      Path var2;
      if (var1 == -1) {
         var2 = null;
      } else {
         var2 = new Path(this.getBytes$okio().substring(0, var1));
      }

      return var2;
   }

   public final List<String> getSegments() {
      List var6 = (List)(new ArrayList());
      int var2 = _PathKt.access$rootLength(this);
      int var1;
      if (var2 == -1) {
         var1 = 0;
      } else {
         var1 = var2;
         if (var2 < this.getBytes$okio().size()) {
            var1 = var2;
            if (this.getBytes$okio().getByte(var2) == (byte)92) {
               var1 = var2 + 1;
            }
         }
      }

      int var5 = this.getBytes$okio().size();
      var2 = var1;
      if (var1 < var5) {
         var2 = var1;
         int var4 = var1;

         while(true) {
            int var3;
            label40: {
               var3 = var4 + 1;
               if (this.getBytes$okio().getByte(var4) != (byte)47) {
                  var1 = var2;
                  if (this.getBytes$okio().getByte(var4) != (byte)92) {
                     break label40;
                  }
               }

               ((Collection)var6).add(this.getBytes$okio().substring(var2, var4));
               var1 = var3;
            }

            if (var3 >= var5) {
               var2 = var1;
               break;
            }

            var4 = var3;
            var2 = var1;
         }
      }

      if (var2 < this.getBytes$okio().size()) {
         ((Collection)var6).add(this.getBytes$okio().substring(var2, this.getBytes$okio().size()));
      }

      Iterable var7 = (Iterable)var6;
      Collection var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));
      Iterator var9 = var7.iterator();

      while(var9.hasNext()) {
         var8.add(((ByteString)var9.next()).utf8());
      }

      return (List)var8;
   }

   public final List<ByteString> getSegmentsBytes() {
      List var6 = (List)(new ArrayList());
      int var2 = _PathKt.access$rootLength(this);
      int var1;
      if (var2 == -1) {
         var1 = 0;
      } else {
         var1 = var2;
         if (var2 < this.getBytes$okio().size()) {
            var1 = var2;
            if (this.getBytes$okio().getByte(var2) == (byte)92) {
               var1 = var2 + 1;
            }
         }
      }

      int var5 = this.getBytes$okio().size();
      var2 = var1;
      if (var1 < var5) {
         int var3 = var1;
         int var4 = var1;

         while(true) {
            label31: {
               var2 = var4 + 1;
               if (this.getBytes$okio().getByte(var4) != (byte)47) {
                  var1 = var3;
                  if (this.getBytes$okio().getByte(var4) != (byte)92) {
                     break label31;
                  }
               }

               ((Collection)var6).add(this.getBytes$okio().substring(var3, var4));
               var1 = var2;
            }

            if (var2 >= var5) {
               var2 = var1;
               break;
            }

            var4 = var2;
            var3 = var1;
         }
      }

      if (var2 < this.getBytes$okio().size()) {
         ((Collection)var6).add(this.getBytes$okio().substring(var2, this.getBytes$okio().size()));
      }

      return var6;
   }

   public int hashCode() {
      return this.getBytes$okio().hashCode();
   }

   public final boolean isAbsolute() {
      boolean var1;
      if (_PathKt.access$rootLength(this) != -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isRelative() {
      boolean var1;
      if (_PathKt.access$rootLength(this) == -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isRoot() {
      boolean var1;
      if (_PathKt.access$rootLength(this) == this.getBytes$okio().size()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final String name() {
      return this.nameBytes().utf8();
   }

   public final ByteString nameBytes() {
      int var1 = _PathKt.access$getIndexOfLastSlash(this);
      ByteString var2;
      if (var1 != -1) {
         var2 = ByteString.substring$default(this.getBytes$okio(), var1 + 1, 0, 2, (Object)null);
      } else if (this.volumeLetter() != null && this.getBytes$okio().size() == 2) {
         var2 = ByteString.EMPTY;
      } else {
         var2 = this.getBytes$okio();
      }

      return var2;
   }

   public final Path normalized() {
      return Companion.get(this.toString(), true);
   }

   public final Path parent() {
      boolean var2 = Intrinsics.areEqual(this.getBytes$okio(), _PathKt.access$getDOT$p());
      Object var4 = null;
      Path var3 = (Path)var4;
      if (!var2) {
         var3 = (Path)var4;
         if (!Intrinsics.areEqual(this.getBytes$okio(), _PathKt.access$getSLASH$p())) {
            var3 = (Path)var4;
            if (!Intrinsics.areEqual(this.getBytes$okio(), _PathKt.access$getBACKSLASH$p())) {
               if (_PathKt.access$lastSegmentIsDotDot(this)) {
                  var3 = (Path)var4;
               } else {
                  int var1 = _PathKt.access$getIndexOfLastSlash(this);
                  if (var1 == 2 && this.volumeLetter() != null) {
                     if (this.getBytes$okio().size() == 3) {
                        var3 = (Path)var4;
                     } else {
                        var3 = new Path(ByteString.substring$default(this.getBytes$okio(), 0, 3, 1, (Object)null));
                     }
                  } else if (var1 == 1 && this.getBytes$okio().startsWith(_PathKt.access$getBACKSLASH$p())) {
                     var3 = (Path)var4;
                  } else if (var1 == -1 && this.volumeLetter() != null) {
                     if (this.getBytes$okio().size() == 2) {
                        var3 = (Path)var4;
                     } else {
                        var3 = new Path(ByteString.substring$default(this.getBytes$okio(), 0, 2, 1, (Object)null));
                     }
                  } else if (var1 == -1) {
                     var3 = new Path(_PathKt.access$getDOT$p());
                  } else if (var1 == 0) {
                     var3 = new Path(ByteString.substring$default(this.getBytes$okio(), 0, 1, 1, (Object)null));
                  } else {
                     var3 = new Path(ByteString.substring$default(this.getBytes$okio(), 0, var1, 1, (Object)null));
                  }
               }
            }
         }
      }

      return var3;
   }

   public final Path relativeTo(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "other");
      StringBuilder var12;
      if (!Intrinsics.areEqual(this.getRoot(), var1.getRoot())) {
         var12 = new StringBuilder();
         var12.append("Paths of different roots cannot be relative to each other: ");
         var12.append(this);
         var12.append(" and ");
         var12.append(var1);
         throw (Throwable)(new IllegalArgumentException(var12.toString().toString()));
      } else {
         List var9 = this.getSegmentsBytes();
         List var8 = var1.getSegmentsBytes();
         int var3 = Math.min(var9.size(), var8.size());

         int var2;
         for(var2 = 0; var2 < var3 && Intrinsics.areEqual(var9.get(var2), var8.get(var2)); ++var2) {
         }

         if (var2 == var3 && this.getBytes$okio().size() == var1.getBytes$okio().size()) {
            var1 = Path.Companion.get$default(Companion, (String)".", false, 1, (Object)null);
         } else {
            boolean var11;
            if (var8.subList(var2, var8.size()).indexOf(_PathKt.access$getDOT_DOT$p()) == -1) {
               var11 = true;
            } else {
               var11 = false;
            }

            if (!var11) {
               var12 = new StringBuilder();
               var12.append("Impossible relative path to resolve: ");
               var12.append(this);
               var12.append(" and ");
               var12.append(var1);
               throw (Throwable)(new IllegalArgumentException(var12.toString().toString()));
            }

            Buffer var7 = new Buffer();
            ByteString var6 = _PathKt.access$getSlash(var1);
            ByteString var10 = var6;
            if (var6 == null) {
               var6 = _PathKt.access$getSlash(this);
               var10 = var6;
               if (var6 == null) {
                  var10 = _PathKt.access$toSlash(DIRECTORY_SEPARATOR);
               }
            }

            int var5 = var8.size();
            int var4;
            if (var2 < var5) {
               var3 = var2;

               do {
                  var4 = var3 + 1;
                  var7.write(_PathKt.access$getDOT_DOT$p());
                  var7.write(var10);
                  var3 = var4;
               } while(var4 < var5);
            }

            var4 = var9.size();
            if (var2 < var4) {
               while(true) {
                  var3 = var2 + 1;
                  var7.write((ByteString)var9.get(var2));
                  var7.write(var10);
                  if (var3 >= var4) {
                     break;
                  }

                  var2 = var3;
               }
            }

            var1 = _PathKt.toPath(var7, false);
         }

         return var1;
      }
   }

   public final Path resolve(String var1) {
      Intrinsics.checkNotNullParameter(var1, "child");
      return _PathKt.commonResolve(this, _PathKt.toPath((new Buffer()).writeUtf8(var1), false), false);
   }

   public final Path resolve(String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "child");
      return _PathKt.commonResolve(this, _PathKt.toPath((new Buffer()).writeUtf8(var1), false), var2);
   }

   public final Path resolve(ByteString var1) {
      Intrinsics.checkNotNullParameter(var1, "child");
      return _PathKt.commonResolve(this, _PathKt.toPath((new Buffer()).write(var1), false), false);
   }

   public final Path resolve(ByteString var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "child");
      return _PathKt.commonResolve(this, _PathKt.toPath((new Buffer()).write(var1), false), var2);
   }

   public final Path resolve(Path var1) {
      Intrinsics.checkNotNullParameter(var1, "child");
      return _PathKt.commonResolve(this, var1, false);
   }

   public final Path resolve(Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "child");
      return _PathKt.commonResolve(this, var1, var2);
   }

   public final File toFile() {
      return new File(this.toString());
   }

   public final java.nio.file.Path toNioPath() {
      java.nio.file.Path var1 = Paths.get(this.toString());
      Intrinsics.checkNotNullExpressionValue(var1, "get(toString())");
      return var1;
   }

   public String toString() {
      return this.getBytes$okio().utf8();
   }

   public final Character volumeLetter() {
      ByteString var6 = this.getBytes$okio();
      ByteString var5 = _PathKt.access$getSLASH$p();
      boolean var3 = false;
      Character var4 = null;
      if (ByteString.indexOf$default(var6, (ByteString)var5, 0, 2, (Object)null) == -1 && this.getBytes$okio().size() >= 2 && this.getBytes$okio().getByte(1) == (byte)58) {
         char var1 = (char)this.getBytes$okio().getByte(0);
         boolean var2;
         if ('a' <= var1 && var1 <= 'z') {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            var2 = var3;
            if ('A' <= var1) {
               var2 = var3;
               if (var1 <= 'Z') {
                  var2 = true;
               }
            }

            if (!var2) {
               return var4;
            }
         }

         var4 = var1;
      }

      return var4;
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001b\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\nJ\u001b\u0010\u0005\u001a\u00020\u0006*\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\nJ\u001b\u0010\f\u001a\u00020\u0006*\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\nR\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lokio/Path$Companion;", "", "()V", "DIRECTORY_SEPARATOR", "", "toOkioPath", "Lokio/Path;", "Ljava/io/File;", "normalize", "", "get", "Ljava/nio/file/Path;", "toPath", "okio"},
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

      // $FF: synthetic method
      public static Path get$default(Companion var0, File var1, boolean var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var2 = false;
         }

         return var0.get(var1, var2);
      }

      // $FF: synthetic method
      public static Path get$default(Companion var0, String var1, boolean var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var2 = false;
         }

         return var0.get(var1, var2);
      }

      // $FF: synthetic method
      public static Path get$default(Companion var0, java.nio.file.Path var1, boolean var2, int var3, Object var4) {
         if ((var3 & 1) != 0) {
            var2 = false;
         }

         return var0.get(var1, var2);
      }

      @JvmStatic
      public final Path get(File var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         return get$default(this, (File)var1, false, 1, (Object)null);
      }

      @JvmStatic
      public final Path get(File var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         String var3 = var1.toString();
         Intrinsics.checkNotNullExpressionValue(var3, "toString()");
         return this.get(var3, var2);
      }

      @JvmStatic
      public final Path get(String var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         return get$default(this, (String)var1, false, 1, (Object)null);
      }

      @JvmStatic
      public final Path get(String var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         return _PathKt.commonToPath(var1, var2);
      }

      @JvmStatic
      public final Path get(java.nio.file.Path var1) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         return get$default(this, (java.nio.file.Path)var1, false, 1, (Object)null);
      }

      @JvmStatic
      public final Path get(java.nio.file.Path var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         return this.get(var1.toString(), var2);
      }
   }
}
