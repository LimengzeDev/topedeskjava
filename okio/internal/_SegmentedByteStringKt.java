package okio.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.ByteString;
import okio.Segment;
import okio.SegmentedByteString;
import okio._UtilKt;

@Metadata(
   d1 = {"\u0000T\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a$\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0001H\u0000\u001a-\u0010\u0006\u001a\u00020\u0007*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u0017\u0010\u000e\u001a\u00020\u000f*\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0080\b\u001a\r\u0010\u0012\u001a\u00020\u0001*\u00020\bH\u0080\b\u001a\r\u0010\u0013\u001a\u00020\u0001*\u00020\bH\u0080\b\u001a\u0015\u0010\u0014\u001a\u00020\u0015*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0001H\u0080\b\u001a-\u0010\u0017\u001a\u00020\u000f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a-\u0010\u0017\u001a\u00020\u000f*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u001d\u0010\u001a\u001a\u00020\u0019*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u0001H\u0080\b\u001a\r\u0010\u001d\u001a\u00020\u000b*\u00020\bH\u0080\b\u001a%\u0010\u001e\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a]\u0010!\u001a\u00020\u0007*\u00020\b2K\u0010\"\u001aG\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070#H\u0080\bø\u0001\u0000\u001aj\u0010!\u001a\u00020\u0007*\u00020\b2\u0006\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u001c\u001a\u00020\u00012K\u0010\"\u001aG\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070#H\u0082\b\u001a\u0014\u0010'\u001a\u00020\u0001*\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0001H\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006("},
   d2 = {"binarySearch", "", "", "value", "fromIndex", "toIndex", "commonCopyInto", "", "Lokio/SegmentedByteString;", "offset", "target", "", "targetOffset", "byteCount", "commonEquals", "", "other", "", "commonGetSize", "commonHashCode", "commonInternalGet", "", "pos", "commonRangeEquals", "otherOffset", "Lokio/ByteString;", "commonSubstring", "beginIndex", "endIndex", "commonToByteArray", "commonWrite", "buffer", "Lokio/Buffer;", "forEachSegment", "action", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "data", "segment", "okio"},
   k = 2,
   mv = {1, 5, 1},
   xi = 48
)
public final class _SegmentedByteStringKt {
   public static final int binarySearch(int[] var0, int var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      --var3;

      while(var2 <= var3) {
         int var5 = var2 + var3 >>> 1;
         int var4 = var0[var5];
         if (var4 < var1) {
            var2 = var5 + 1;
         } else {
            if (var4 <= var1) {
               return var5;
            }

            var3 = var5 - 1;
         }
      }

      return -var2 - 1;
   }

   public static final void commonCopyInto(SegmentedByteString var0, int var1, byte[] var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "target");
      long var11 = (long)var0.size();
      long var13 = (long)var1;
      long var9 = (long)var4;
      _UtilKt.checkOffsetAndCount(var11, var13, var9);
      _UtilKt.checkOffsetAndCount((long)var2.length, (long)var3, var9);
      int var6 = var4 + var1;
      int var5 = segment(var0, var1);
      var4 = var1;

      for(var1 = var5; var4 < var6; ++var1) {
         if (var1 == 0) {
            var5 = 0;
         } else {
            var5 = var0.getDirectory$okio()[var1 - 1];
         }

         int var7 = var0.getDirectory$okio()[var1];
         int var8 = var0.getDirectory$okio()[((Object[])var0.getSegments$okio()).length + var1];
         var7 = Math.min(var6, var7 - var5 + var5) - var4;
         var5 = var8 + (var4 - var5);
         ArraysKt.copyInto(var0.getSegments$okio()[var1], var2, var3, var5, var5 + var7);
         var3 += var7;
         var4 += var7;
      }

   }

   public static final boolean commonEquals(SegmentedByteString var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      boolean var2 = true;
      if (var1 != var0) {
         if (var1 instanceof ByteString) {
            ByteString var3 = (ByteString)var1;
            if (var3.size() == var0.size() && var0.rangeEquals(0, (ByteString)var3, 0, var0.size())) {
               return var2;
            }
         }

         var2 = false;
      }

      return var2;
   }

   public static final int commonGetSize(SegmentedByteString var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getDirectory$okio()[((Object[])var0.getSegments$okio()).length - 1];
   }

   public static final int commonHashCode(SegmentedByteString var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var1 = var0.getHashCode$okio();
      if (var1 != 0) {
         return var1;
      } else {
         int var7 = ((Object[])var0.getSegments$okio()).length;
         int var3 = 0;
         int var2 = 0;

         int var4;
         int var5;
         for(var4 = 1; var3 < var7; var2 = var5) {
            int var6 = var0.getDirectory$okio()[var7 + var3];
            var5 = var0.getDirectory$okio()[var3];
            byte[] var8 = var0.getSegments$okio()[var3];

            for(var1 = var6; var1 < var5 - var2 + var6; ++var1) {
               var4 = var4 * 31 + var8[var1];
            }

            ++var3;
         }

         var0.setHashCode$okio(var4);
         return var4;
      }
   }

   public static final byte commonInternalGet(SegmentedByteString var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      _UtilKt.checkOffsetAndCount((long)var0.getDirectory$okio()[((Object[])var0.getSegments$okio()).length - 1], (long)var1, 1L);
      int var3 = segment(var0, var1);
      int var2;
      if (var3 == 0) {
         var2 = 0;
      } else {
         var2 = var0.getDirectory$okio()[var3 - 1];
      }

      int var4 = var0.getDirectory$okio()[((Object[])var0.getSegments$okio()).length + var3];
      return var0.getSegments$okio()[var3][var1 - var2 + var4];
   }

   public static final boolean commonRangeEquals(SegmentedByteString var0, int var1, ByteString var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "other");
      if (var1 >= 0 && var1 <= var0.size() - var4) {
         int var6 = var4 + var1;

         for(var4 = segment(var0, var1); var1 < var6; ++var4) {
            int var5;
            if (var4 == 0) {
               var5 = 0;
            } else {
               var5 = var0.getDirectory$okio()[var4 - 1];
            }

            int var7 = var0.getDirectory$okio()[var4];
            int var8 = var0.getDirectory$okio()[((Object[])var0.getSegments$okio()).length + var4];
            var7 = Math.min(var6, var7 - var5 + var5) - var1;
            if (!var2.rangeEquals(var3, var0.getSegments$okio()[var4], var8 + (var1 - var5), var7)) {
               return false;
            }

            var3 += var7;
            var1 += var7;
         }

         return true;
      } else {
         return false;
      }
   }

   public static final boolean commonRangeEquals(SegmentedByteString var0, int var1, byte[] var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "other");
      if (var1 >= 0 && var1 <= var0.size() - var4 && var3 >= 0 && var3 <= var2.length - var4) {
         int var6 = var4 + var1;
         int var5 = segment(var0, var1);
         var4 = var3;

         for(var3 = var5; var1 < var6; ++var3) {
            if (var3 == 0) {
               var5 = 0;
            } else {
               var5 = var0.getDirectory$okio()[var3 - 1];
            }

            int var7 = var0.getDirectory$okio()[var3];
            int var8 = var0.getDirectory$okio()[((Object[])var0.getSegments$okio()).length + var3];
            var7 = Math.min(var6, var7 - var5 + var5) - var1;
            if (!_UtilKt.arrayRangeEquals(var0.getSegments$okio()[var3], var8 + (var1 - var5), var2, var4, var7)) {
               return false;
            }

            var4 += var7;
            var1 += var7;
         }

         return true;
      } else {
         return false;
      }
   }

   public static final ByteString commonSubstring(SegmentedByteString var0, int var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ByteString var8 = (ByteString)var0;
      int var3 = _UtilKt.resolveDefaultParameter(var8, var2);
      byte var4 = 0;
      boolean var12;
      if (var1 >= 0) {
         var12 = true;
      } else {
         var12 = false;
      }

      StringBuilder var11;
      if (var12) {
         if (var3 <= var0.size()) {
            var12 = true;
         } else {
            var12 = false;
         }

         if (var12) {
            int var6 = var3 - var1;
            if (var6 >= 0) {
               var12 = true;
            } else {
               var12 = false;
            }

            if (!var12) {
               var11 = new StringBuilder();
               var11.append("endIndex=");
               var11.append(var3);
               var11.append(" < beginIndex=");
               var11.append(var1);
               throw (Throwable)(new IllegalArgumentException(var11.toString().toString()));
            } else if (var1 == 0 && var3 == var0.size()) {
               return var8;
            } else if (var1 == var3) {
               return ByteString.EMPTY;
            } else {
               int var5 = segment(var0, var1);
               int var7 = segment(var0, var3 - 1);
               byte[][] var14 = (byte[][])ArraysKt.copyOfRange((Object[])var0.getSegments$okio(), var5, var7 + 1);
               Object[] var10 = (Object[])var14;
               int[] var9 = new int[var10.length * 2];
               if (var5 <= var7) {
                  var3 = var5;
                  var2 = 0;

                  while(true) {
                     var9[var2] = Math.min(var0.getDirectory$okio()[var3] - var1, var6);
                     var9[var2 + var10.length] = var0.getDirectory$okio()[((Object[])var0.getSegments$okio()).length + var3];
                     if (var3 == var7) {
                        break;
                     }

                     ++var3;
                     ++var2;
                  }
               }

               if (var5 == 0) {
                  var2 = var4;
               } else {
                  var2 = var0.getDirectory$okio()[var5 - 1];
               }

               var3 = var10.length;
               var9[var3] += var1 - var2;
               return (ByteString)(new SegmentedByteString(var14, var9));
            }
         } else {
            StringBuilder var13 = new StringBuilder();
            var13.append("endIndex=");
            var13.append(var3);
            var13.append(" > length(");
            var13.append(var0.size());
            var13.append(')');
            throw (Throwable)(new IllegalArgumentException(var13.toString().toString()));
         }
      } else {
         var11 = new StringBuilder();
         var11.append("beginIndex=");
         var11.append(var1);
         var11.append(" < 0");
         throw (Throwable)(new IllegalArgumentException(var11.toString().toString()));
      }
   }

   public static final byte[] commonToByteArray(SegmentedByteString var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      byte[] var7 = new byte[var0.size()];
      int var5 = ((Object[])var0.getSegments$okio()).length;
      int var2 = 0;
      int var3 = 0;

      int var4;
      for(int var1 = 0; var2 < var5; var3 = var4) {
         int var6 = var0.getDirectory$okio()[var5 + var2];
         var4 = var0.getDirectory$okio()[var2];
         byte[] var8 = var0.getSegments$okio()[var2];
         var3 = var4 - var3;
         ArraysKt.copyInto(var8, var7, var1, var6, var6 + var3);
         var1 += var3;
         ++var2;
      }

      return var7;
   }

   public static final void commonWrite(SegmentedByteString var0, Buffer var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "buffer");
      int var6 = var2 + var3;

      for(int var4 = segment(var0, var2); var2 < var6; ++var4) {
         int var5;
         if (var4 == 0) {
            var5 = 0;
         } else {
            var5 = var0.getDirectory$okio()[var4 - 1];
         }

         int var7 = var0.getDirectory$okio()[var4];
         int var8 = var0.getDirectory$okio()[((Object[])var0.getSegments$okio()).length + var4];
         var7 = Math.min(var6, var7 - var5 + var5) - var2;
         var5 = var8 + (var2 - var5);
         Segment var9 = new Segment(var0.getSegments$okio()[var4], var5, var5 + var7, true, false);
         if (var1.head == null) {
            var9.prev = var9;
            var9.next = var9.prev;
            var1.head = var9.next;
         } else {
            Segment var10 = var1.head;
            Intrinsics.checkNotNull(var10);
            var10 = var10.prev;
            Intrinsics.checkNotNull(var10);
            var10.push(var9);
         }

         var2 += var7;
      }

      var1.setSize$okio(var1.size() + (long)var3);
   }

   private static final void forEachSegment(SegmentedByteString var0, int var1, int var2, Function3<? super byte[], ? super Integer, ? super Integer, Unit> var3) {
      int var5 = segment(var0, var1);
      int var4 = var1;

      for(var1 = var5; var4 < var2; ++var1) {
         if (var1 == 0) {
            var5 = 0;
         } else {
            var5 = var0.getDirectory$okio()[var1 - 1];
         }

         int var7 = var0.getDirectory$okio()[var1];
         int var6 = var0.getDirectory$okio()[((Object[])var0.getSegments$okio()).length + var1];
         var7 = Math.min(var2, var7 - var5 + var5) - var4;
         var3.invoke(var0.getSegments$okio()[var1], var6 + (var4 - var5), var7);
         var4 += var7;
      }

   }

   public static final void forEachSegment(SegmentedByteString var0, Function3<? super byte[], ? super Integer, ? super Integer, Unit> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "action");
      int var5 = ((Object[])var0.getSegments$okio()).length;
      int var3 = 0;

      int var4;
      for(int var2 = 0; var3 < var5; var2 = var4) {
         int var6 = var0.getDirectory$okio()[var5 + var3];
         var4 = var0.getDirectory$okio()[var3];
         var1.invoke(var0.getSegments$okio()[var3], var6, var4 - var2);
         ++var3;
      }

   }

   public static final int segment(SegmentedByteString var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      var1 = binarySearch(var0.getDirectory$okio(), var1 + 1, 0, ((Object[])var0.getSegments$okio()).length);
      if (var1 < 0) {
         var1 = ~var1;
      }

      return var1;
   }
}
