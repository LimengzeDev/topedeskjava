package okio.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import okio.Path;

@Metadata(
   d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\b\u0006\n\u0002\u0010\u0005\n\u0000\u001a\u0015\u0010\u0014\u001a\u00020\r*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0080\b\u001a\u0017\u0010\u0016\u001a\u00020\u0017*\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0018H\u0080\b\u001a\r\u0010\u0019\u001a\u00020\r*\u00020\u000eH\u0080\b\u001a\r\u0010\u001a\u001a\u00020\u0017*\u00020\u000eH\u0080\b\u001a\r\u0010\u001b\u001a\u00020\u0017*\u00020\u000eH\u0080\b\u001a\r\u0010\u001c\u001a\u00020\u0017*\u00020\u000eH\u0080\b\u001a\r\u0010\u001d\u001a\u00020\u001e*\u00020\u000eH\u0080\b\u001a\r\u0010\u001f\u001a\u00020\u0001*\u00020\u000eH\u0080\b\u001a\r\u0010 \u001a\u00020\u000e*\u00020\u000eH\u0080\b\u001a\u000f\u0010!\u001a\u0004\u0018\u00010\u000e*\u00020\u000eH\u0080\b\u001a\u0015\u0010\"\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eH\u0080\b\u001a\u001d\u0010#\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\u0017H\u0080\b\u001a\u001d\u0010#\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010$\u001a\u00020&2\u0006\u0010%\u001a\u00020\u0017H\u0080\b\u001a\u001d\u0010#\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010$\u001a\u00020\u00012\u0006\u0010%\u001a\u00020\u0017H\u0080\b\u001a\u001c\u0010#\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0017H\u0000\u001a\u000f\u0010'\u001a\u0004\u0018\u00010\u000e*\u00020\u000eH\u0080\b\u001a\u0013\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001e0)*\u00020\u000eH\u0080\b\u001a\u0013\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00010)*\u00020\u000eH\u0080\b\u001a\u0012\u0010+\u001a\u00020\u000e*\u00020\u001e2\u0006\u0010%\u001a\u00020\u0017\u001a\r\u0010,\u001a\u00020\u001e*\u00020\u000eH\u0080\b\u001a\u0014\u0010-\u001a\u0004\u0018\u00010.*\u00020\u000eH\u0080\b¢\u0006\u0002\u0010/\u001a\f\u00100\u001a\u00020\u0017*\u00020\u000eH\u0002\u001a\f\u00101\u001a\u00020\r*\u00020\u000eH\u0002\u001a\u0014\u00102\u001a\u00020\u0017*\u00020&2\u0006\u0010\u0011\u001a\u00020\u0001H\u0002\u001a\u0014\u00103\u001a\u00020\u000e*\u00020&2\u0006\u0010%\u001a\u00020\u0017H\u0000\u001a\f\u00104\u001a\u00020\u0001*\u000205H\u0002\u001a\f\u00104\u001a\u00020\u0001*\u00020\u001eH\u0002\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\"\u0016\u0010\u0006\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u0016\u0010\b\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003\"\u0016\u0010\n\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u000b\u0010\u0003\"\u0018\u0010\f\u001a\u00020\r*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u00066"},
   d2 = {"ANY_SLASH", "Lokio/ByteString;", "getANY_SLASH$annotations", "()V", "BACKSLASH", "getBACKSLASH$annotations", "DOT", "getDOT$annotations", "DOT_DOT", "getDOT_DOT$annotations", "SLASH", "getSLASH$annotations", "indexOfLastSlash", "", "Lokio/Path;", "getIndexOfLastSlash", "(Lokio/Path;)I", "slash", "getSlash", "(Lokio/Path;)Lokio/ByteString;", "commonCompareTo", "other", "commonEquals", "", "", "commonHashCode", "commonIsAbsolute", "commonIsRelative", "commonIsRoot", "commonName", "", "commonNameBytes", "commonNormalized", "commonParent", "commonRelativeTo", "commonResolve", "child", "normalize", "Lokio/Buffer;", "commonRoot", "commonSegments", "", "commonSegmentsBytes", "commonToPath", "commonToString", "commonVolumeLetter", "", "(Lokio/Path;)Ljava/lang/Character;", "lastSegmentIsDotDot", "rootLength", "startsWithVolumeLetterAndColon", "toPath", "toSlash", "", "okio"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class _PathKt {
   private static final ByteString ANY_SLASH;
   private static final ByteString BACKSLASH;
   private static final ByteString DOT;
   private static final ByteString DOT_DOT;
   private static final ByteString SLASH;

   static {
      SLASH = ByteString.Companion.encodeUtf8("/");
      BACKSLASH = ByteString.Companion.encodeUtf8("\\");
      ANY_SLASH = ByteString.Companion.encodeUtf8("/\\");
      DOT = ByteString.Companion.encodeUtf8(".");
      DOT_DOT = ByteString.Companion.encodeUtf8("..");
   }

   // $FF: synthetic method
   public static final ByteString access$getBACKSLASH$p() {
      return BACKSLASH;
   }

   // $FF: synthetic method
   public static final ByteString access$getDOT$p() {
      return DOT;
   }

   // $FF: synthetic method
   public static final ByteString access$getDOT_DOT$p() {
      return DOT_DOT;
   }

   // $FF: synthetic method
   public static final int access$getIndexOfLastSlash(Path var0) {
      return getIndexOfLastSlash(var0);
   }

   // $FF: synthetic method
   public static final ByteString access$getSLASH$p() {
      return SLASH;
   }

   // $FF: synthetic method
   public static final ByteString access$getSlash(Path var0) {
      return getSlash(var0);
   }

   // $FF: synthetic method
   public static final boolean access$lastSegmentIsDotDot(Path var0) {
      return lastSegmentIsDotDot(var0);
   }

   // $FF: synthetic method
   public static final int access$rootLength(Path var0) {
      return rootLength(var0);
   }

   // $FF: synthetic method
   public static final ByteString access$toSlash(String var0) {
      return toSlash(var0);
   }

   public static final int commonCompareTo(Path var0, Path var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "other");
      return var0.getBytes$okio().compareTo(var1.getBytes$okio());
   }

   public static final boolean commonEquals(Path var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var2;
      if (var1 instanceof Path && Intrinsics.areEqual(((Path)var1).getBytes$okio(), var0.getBytes$okio())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static final int commonHashCode(Path var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getBytes$okio().hashCode();
   }

   public static final boolean commonIsAbsolute(Path var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (access$rootLength(var0) != -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean commonIsRelative(Path var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (access$rootLength(var0) == -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final boolean commonIsRoot(Path var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var1;
      if (access$rootLength(var0) == var0.getBytes$okio().size()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final String commonName(Path var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.nameBytes().utf8();
   }

   public static final ByteString commonNameBytes(Path var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var1 = access$getIndexOfLastSlash(var0);
      ByteString var2;
      if (var1 != -1) {
         var2 = ByteString.substring$default(var0.getBytes$okio(), var1 + 1, 0, 2, (Object)null);
      } else if (var0.volumeLetter() != null && var0.getBytes$okio().size() == 2) {
         var2 = ByteString.EMPTY;
      } else {
         var2 = var0.getBytes$okio();
      }

      return var2;
   }

   public static final Path commonNormalized(Path var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return Path.Companion.get(var0.toString(), true);
   }

   public static final Path commonParent(Path var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!Intrinsics.areEqual(var0.getBytes$okio(), access$getDOT$p()) && !Intrinsics.areEqual(var0.getBytes$okio(), access$getSLASH$p()) && !Intrinsics.areEqual(var0.getBytes$okio(), access$getBACKSLASH$p()) && !access$lastSegmentIsDotDot(var0)) {
         int var1 = access$getIndexOfLastSlash(var0);
         if (var1 == 2 && var0.volumeLetter() != null) {
            return var0.getBytes$okio().size() == 3 ? null : new Path(ByteString.substring$default(var0.getBytes$okio(), 0, 3, 1, (Object)null));
         } else if (var1 == 1 && var0.getBytes$okio().startsWith(access$getBACKSLASH$p())) {
            return null;
         } else if (var1 == -1 && var0.volumeLetter() != null) {
            return var0.getBytes$okio().size() == 2 ? null : new Path(ByteString.substring$default(var0.getBytes$okio(), 0, 2, 1, (Object)null));
         } else if (var1 == -1) {
            return new Path(access$getDOT$p());
         } else {
            return var1 == 0 ? new Path(ByteString.substring$default(var0.getBytes$okio(), 0, 1, 1, (Object)null)) : new Path(ByteString.substring$default(var0.getBytes$okio(), 0, var1, 1, (Object)null));
         }
      } else {
         return null;
      }
   }

   public static final Path commonRelativeTo(Path var0, Path var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "other");
      StringBuilder var6;
      if (!Intrinsics.areEqual(var0.getRoot(), var1.getRoot())) {
         var6 = new StringBuilder();
         var6.append("Paths of different roots cannot be relative to each other: ");
         var6.append(var0);
         var6.append(" and ");
         var6.append(var1);
         throw (Throwable)(new IllegalArgumentException(var6.toString().toString()));
      } else {
         List var8 = var0.getSegmentsBytes();
         List var9 = var1.getSegmentsBytes();
         int var3 = Math.min(var8.size(), var9.size());

         int var2;
         for(var2 = 0; var2 < var3 && Intrinsics.areEqual(var8.get(var2), var9.get(var2)); ++var2) {
         }

         if (var2 == var3 && var0.getBytes$okio().size() == var1.getBytes$okio().size()) {
            return Path.Companion.get$default(Path.Companion, (String)".", false, 1, (Object)null);
         } else {
            boolean var12;
            if (var9.subList(var2, var9.size()).indexOf(access$getDOT_DOT$p()) == -1) {
               var12 = true;
            } else {
               var12 = false;
            }

            if (var12) {
               Buffer var7 = new Buffer();
               ByteString var13 = access$getSlash(var1);
               ByteString var11 = var13;
               if (var13 == null) {
                  ByteString var10 = access$getSlash(var0);
                  var11 = var10;
                  if (var10 == null) {
                     var11 = access$toSlash(Path.DIRECTORY_SEPARATOR);
                  }
               }

               int var5 = var9.size();
               int var4;
               if (var2 < var5) {
                  var3 = var2;

                  do {
                     var4 = var3 + 1;
                     var7.write(access$getDOT_DOT$p());
                     var7.write(var11);
                     var3 = var4;
                  } while(var4 < var5);
               }

               var4 = var8.size();
               if (var2 < var4) {
                  while(true) {
                     var3 = var2 + 1;
                     var7.write((ByteString)var8.get(var2));
                     var7.write(var11);
                     if (var3 >= var4) {
                        break;
                     }

                     var2 = var3;
                  }
               }

               return toPath(var7, false);
            } else {
               var6 = new StringBuilder();
               var6.append("Impossible relative path to resolve: ");
               var6.append(var0);
               var6.append(" and ");
               var6.append(var1);
               throw (Throwable)(new IllegalArgumentException(var6.toString().toString()));
            }
         }
      }
   }

   public static final Path commonResolve(Path var0, String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "child");
      return commonResolve(var0, toPath((new Buffer()).writeUtf8(var1), false), var2);
   }

   public static final Path commonResolve(Path var0, Buffer var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "child");
      return commonResolve(var0, toPath(var1, false), var2);
   }

   public static final Path commonResolve(Path var0, ByteString var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "child");
      return commonResolve(var0, toPath((new Buffer()).write(var1), false), var2);
   }

   public static final Path commonResolve(Path var0, Path var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "child");
      if (!var1.isAbsolute() && var1.volumeLetter() == null) {
         ByteString var4 = getSlash(var0);
         ByteString var3 = var4;
         if (var4 == null) {
            var4 = getSlash(var1);
            var3 = var4;
            if (var4 == null) {
               var3 = toSlash(Path.DIRECTORY_SEPARATOR);
            }
         }

         Buffer var5 = new Buffer();
         var5.write(var0.getBytes$okio());
         if (var5.size() > 0L) {
            var5.write(var3);
         }

         var5.write(var1.getBytes$okio());
         return toPath(var5, var2);
      } else {
         return var1;
      }
   }

   public static final Path commonRoot(Path var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var1 = access$rootLength(var0);
      if (var1 == -1) {
         var0 = null;
      } else {
         var0 = new Path(var0.getBytes$okio().substring(0, var1));
      }

      return var0;
   }

   public static final List<String> commonSegments(Path var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      List var6 = (List)(new ArrayList());
      int var2 = access$rootLength(var0);
      int var1;
      if (var2 == -1) {
         var1 = 0;
      } else {
         var1 = var2;
         if (var2 < var0.getBytes$okio().size()) {
            var1 = var2;
            if (var0.getBytes$okio().getByte(var2) == (byte)92) {
               var1 = var2 + 1;
            }
         }
      }

      int var5 = var0.getBytes$okio().size();
      var2 = var1;
      if (var1 < var5) {
         int var3 = var1;
         int var4 = var1;

         while(true) {
            label40: {
               var2 = var4 + 1;
               if (var0.getBytes$okio().getByte(var4) != (byte)47) {
                  var1 = var3;
                  if (var0.getBytes$okio().getByte(var4) != (byte)92) {
                     break label40;
                  }
               }

               ((Collection)var6).add(var0.getBytes$okio().substring(var3, var4));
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

      if (var2 < var0.getBytes$okio().size()) {
         ((Collection)var6).add(var0.getBytes$okio().substring(var2, var0.getBytes$okio().size()));
      }

      Iterable var8 = (Iterable)var6;
      Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var8, 10)));
      Iterator var9 = var8.iterator();

      while(var9.hasNext()) {
         var7.add(((ByteString)var9.next()).utf8());
      }

      return (List)var7;
   }

   public static final List<ByteString> commonSegmentsBytes(Path var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      List var6 = (List)(new ArrayList());
      int var2 = access$rootLength(var0);
      int var1;
      if (var2 == -1) {
         var1 = 0;
      } else {
         var1 = var2;
         if (var2 < var0.getBytes$okio().size()) {
            var1 = var2;
            if (var0.getBytes$okio().getByte(var2) == (byte)92) {
               var1 = var2 + 1;
            }
         }
      }

      int var5 = var0.getBytes$okio().size();
      var2 = var1;
      if (var1 < var5) {
         var2 = var1;
         int var4 = var1;

         while(true) {
            int var3;
            label31: {
               var3 = var4 + 1;
               if (var0.getBytes$okio().getByte(var4) != (byte)47) {
                  var1 = var2;
                  if (var0.getBytes$okio().getByte(var4) != (byte)92) {
                     break label31;
                  }
               }

               ((Collection)var6).add(var0.getBytes$okio().substring(var2, var4));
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

      if (var2 < var0.getBytes$okio().size()) {
         ((Collection)var6).add(var0.getBytes$okio().substring(var2, var0.getBytes$okio().size()));
      }

      return var6;
   }

   public static final Path commonToPath(String var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return toPath((new Buffer()).writeUtf8(var0), var1);
   }

   public static final String commonToString(Path var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getBytes$okio().utf8();
   }

   public static final Character commonVolumeLetter(Path var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ByteString var5 = var0.getBytes$okio();
      ByteString var4 = access$getSLASH$p();
      boolean var3 = false;
      if (ByteString.indexOf$default(var5, (ByteString)var4, 0, 2, (Object)null) != -1) {
         return null;
      } else if (var0.getBytes$okio().size() < 2) {
         return null;
      } else if (var0.getBytes$okio().getByte(1) != (byte)58) {
         return null;
      } else {
         char var1 = (char)var0.getBytes$okio().getByte(0);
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
               return null;
            }
         }

         return var1;
      }
   }

   // $FF: synthetic method
   private static void getANY_SLASH$annotations() {
   }

   // $FF: synthetic method
   private static void getBACKSLASH$annotations() {
   }

   // $FF: synthetic method
   private static void getDOT$annotations() {
   }

   // $FF: synthetic method
   private static void getDOT_DOT$annotations() {
   }

   private static final int getIndexOfLastSlash(Path var0) {
      int var1 = ByteString.lastIndexOf$default(var0.getBytes$okio(), (ByteString)SLASH, 0, 2, (Object)null);
      return var1 != -1 ? var1 : ByteString.lastIndexOf$default(var0.getBytes$okio(), (ByteString)BACKSLASH, 0, 2, (Object)null);
   }

   // $FF: synthetic method
   private static void getSLASH$annotations() {
   }

   private static final ByteString getSlash(Path var0) {
      ByteString var2 = var0.getBytes$okio();
      ByteString var1 = SLASH;
      ByteString var3;
      if (ByteString.indexOf$default(var2, (ByteString)var1, 0, 2, (Object)null) != -1) {
         var3 = var1;
      } else {
         var1 = var0.getBytes$okio();
         var3 = BACKSLASH;
         if (ByteString.indexOf$default(var1, (ByteString)var3, 0, 2, (Object)null) == -1) {
            var3 = null;
         }
      }

      return var3;
   }

   private static final boolean lastSegmentIsDotDot(Path var0) {
      if (var0.getBytes$okio().endsWith(DOT_DOT)) {
         if (var0.getBytes$okio().size() == 2) {
            return true;
         }

         if (var0.getBytes$okio().rangeEquals(var0.getBytes$okio().size() - 3, (ByteString)SLASH, 0, 1)) {
            return true;
         }

         if (var0.getBytes$okio().rangeEquals(var0.getBytes$okio().size() - 3, (ByteString)BACKSLASH, 0, 1)) {
            return true;
         }
      }

      return false;
   }

   private static final int rootLength(Path var0) {
      if (var0.getBytes$okio().size() == 0) {
         return -1;
      } else {
         ByteString var4 = var0.getBytes$okio();
         boolean var2 = false;
         if (var4.getByte(0) == (byte)47) {
            return 1;
         } else {
            char var3 = (char)var0.getBytes$okio().getByte(0);
            int var1 = (byte)92;
            if (var3 == var1) {
               if (var0.getBytes$okio().size() > 2 && var0.getBytes$okio().getByte(1) == var1) {
                  int var6 = var0.getBytes$okio().indexOf((ByteString)BACKSLASH, 2);
                  var1 = var6;
                  if (var6 == -1) {
                     var1 = var0.getBytes$okio().size();
                  }

                  return var1;
               } else {
                  return 1;
               }
            } else if (var0.getBytes$okio().size() > 2 && var0.getBytes$okio().getByte(1) == (byte)58 && var0.getBytes$okio().getByte(2) == var1) {
               var3 = (char)var0.getBytes$okio().getByte(0);
               boolean var5;
               if ('a' <= var3 && var3 <= 'z') {
                  var5 = true;
               } else {
                  var5 = false;
               }

               if (!var5) {
                  var5 = var2;
                  if ('A' <= var3) {
                     var5 = var2;
                     if (var3 <= 'Z') {
                        var5 = true;
                     }
                  }

                  if (!var5) {
                     return -1;
                  }
               }

               return 3;
            } else {
               return -1;
            }
         }
      }
   }

   private static final boolean startsWithVolumeLetterAndColon(Buffer var0, ByteString var1) {
      boolean var5 = Intrinsics.areEqual(var1, BACKSLASH);
      boolean var4 = false;
      if (!var5) {
         return false;
      } else if (var0.size() < 2L) {
         return false;
      } else if (var0.getByte(1L) != (byte)58) {
         return false;
      } else {
         char var3 = (char)var0.getByte(0L);
         boolean var2;
         if ('a' <= var3 && var3 <= 'z') {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            if ('A' <= var3 && var3 <= 'Z') {
               var2 = true;
            } else {
               var2 = false;
            }

            if (!var2) {
               return var4;
            }
         }

         var4 = true;
         return var4;
      }
   }

   public static final Path toPath(Buffer var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Buffer var11 = new Buffer();
      byte var5 = 0;
      ByteString var9 = null;
      int var4 = 0;

      while(true) {
         ByteString var10;
         if (!var0.rangeEquals(0L, SLASH)) {
            var10 = BACKSLASH;
            if (!var0.rangeEquals(0L, var10)) {
               boolean var3;
               if (var4 >= 2 && Intrinsics.areEqual(var9, var10)) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               long var7;
               if (var3) {
                  Intrinsics.checkNotNull(var9);
                  var11.write(var9);
                  var11.write(var9);
               } else if (var4 > 0) {
                  Intrinsics.checkNotNull(var9);
                  var11.write(var9);
               } else {
                  var7 = var0.indexOfElement(ANY_SLASH);
                  var10 = var9;
                  if (var9 == null) {
                     if (var7 == -1L) {
                        var10 = toSlash(Path.DIRECTORY_SEPARATOR);
                     } else {
                        var10 = toSlash(var0.getByte(var7));
                     }
                  }

                  var9 = var10;
                  if (startsWithVolumeLetterAndColon(var0, var10)) {
                     if (var7 == 2L) {
                        var11.write(var0, 3L);
                        var9 = var10;
                     } else {
                        var11.write(var0, 2L);
                        var9 = var10;
                     }
                  }
               }

               boolean var15;
               if (var11.size() > 0L) {
                  var15 = true;
               } else {
                  var15 = false;
               }

               List var12 = (List)(new ArrayList());

               while(!var0.exhausted()) {
                  var7 = var0.indexOfElement(ANY_SLASH);
                  if (var7 == -1L) {
                     var10 = var0.readByteString();
                  } else {
                     var10 = var0.readByteString(var7);
                     var0.readByte();
                  }

                  ByteString var13 = DOT_DOT;
                  if (Intrinsics.areEqual(var10, var13)) {
                     if (!var15 || !var12.isEmpty()) {
                        if (var1 && (var15 || !var12.isEmpty() && !Intrinsics.areEqual(CollectionsKt.last(var12), var13))) {
                           if (!var3 || var12.size() != 1) {
                              CollectionsKt.removeLastOrNull(var12);
                           }
                        } else {
                           var12.add(var10);
                        }
                     }
                  } else if (!Intrinsics.areEqual(var10, DOT) && !Intrinsics.areEqual(var10, ByteString.EMPTY)) {
                     var12.add(var10);
                  }
               }

               int var6 = var12.size();
               if (var6 > 0) {
                  int var14 = var5;

                  while(true) {
                     var4 = var14 + 1;
                     if (var14 > 0) {
                        var11.write(var9);
                     }

                     var11.write((ByteString)var12.get(var14));
                     if (var4 >= var6) {
                        break;
                     }

                     var14 = var4;
                  }
               }

               if (var11.size() == 0L) {
                  var11.write(DOT);
               }

               return new Path(var11.readByteString());
            }
         }

         byte var2 = var0.readByte();
         var10 = var9;
         if (var9 == null) {
            var10 = toSlash(var2);
         }

         ++var4;
         var9 = var10;
      }
   }

   private static final ByteString toSlash(byte var0) {
      ByteString var1;
      if (var0 == 47) {
         var1 = SLASH;
      } else {
         if (var0 != 92) {
            throw new IllegalArgumentException(Intrinsics.stringPlus("not a directory separator: ", var0));
         }

         var1 = BACKSLASH;
      }

      return var1;
   }

   private static final ByteString toSlash(String var0) {
      ByteString var1;
      if (Intrinsics.areEqual(var0, "/")) {
         var1 = SLASH;
      } else {
         if (!Intrinsics.areEqual(var0, "\\")) {
            throw new IllegalArgumentException(Intrinsics.stringPlus("not a directory separator: ", var0));
         }

         var1 = BACKSLASH;
      }

      return var1;
   }
}
