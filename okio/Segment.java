package okio;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u0004\u0018\u00010\u0000J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000J\u0006\u0010\u0013\u001a\u00020\u0000J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0006J\u0006\u0010\u0016\u001a\u00020\u0000J\u0016\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lokio/Segment;", "", "()V", "data", "", "pos", "", "limit", "shared", "", "owner", "([BIIZZ)V", "next", "prev", "compact", "", "pop", "push", "segment", "sharedCopy", "split", "byteCount", "unsharedCopy", "writeTo", "sink", "Companion", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class Segment {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final int SHARE_MINIMUM = 1024;
   public static final int SIZE = 8192;
   public final byte[] data;
   public int limit;
   public Segment next;
   public boolean owner;
   public int pos;
   public Segment prev;
   public boolean shared;

   public Segment() {
      this.data = new byte[8192];
      this.owner = true;
      this.shared = false;
   }

   public Segment(byte[] var1, int var2, int var3, boolean var4, boolean var5) {
      Intrinsics.checkNotNullParameter(var1, "data");
      super();
      this.data = var1;
      this.pos = var2;
      this.limit = var3;
      this.shared = var4;
      this.owner = var5;
   }

   public final void compact() {
      Segment var5 = this.prev;
      byte var2 = 0;
      boolean var1;
      if (var5 != this) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         Intrinsics.checkNotNull(var5);
         if (var5.owner) {
            int var3 = this.limit - this.pos;
            var5 = this.prev;
            Intrinsics.checkNotNull(var5);
            int var4 = var5.limit;
            var5 = this.prev;
            Intrinsics.checkNotNull(var5);
            int var6;
            if (var5.shared) {
               var6 = var2;
            } else {
               var5 = this.prev;
               Intrinsics.checkNotNull(var5);
               var6 = var5.pos;
            }

            if (var3 <= 8192 - var4 + var6) {
               var5 = this.prev;
               Intrinsics.checkNotNull(var5);
               this.writeTo(var5, var3);
               this.pop();
               SegmentPool.recycle(this);
            }
         }
      } else {
         throw (Throwable)(new IllegalStateException("cannot compact".toString()));
      }
   }

   public final Segment pop() {
      Segment var1 = this.next;
      if (var1 == this) {
         var1 = null;
      }

      Segment var2 = this.prev;
      Intrinsics.checkNotNull(var2);
      var2.next = this.next;
      var2 = this.next;
      Intrinsics.checkNotNull(var2);
      var2.prev = this.prev;
      this.next = null;
      this.prev = null;
      return var1;
   }

   public final Segment push(Segment var1) {
      Intrinsics.checkNotNullParameter(var1, "segment");
      var1.prev = this;
      var1.next = this.next;
      Segment var2 = this.next;
      Intrinsics.checkNotNull(var2);
      var2.prev = var1;
      this.next = var1;
      return var1;
   }

   public final Segment sharedCopy() {
      this.shared = true;
      return new Segment(this.data, this.pos, this.limit, true, false);
   }

   public final Segment split(int var1) {
      boolean var2;
      if (var1 > 0 && var1 <= this.limit - this.pos) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         Segment var3;
         if (var1 >= 1024) {
            var3 = this.sharedCopy();
         } else {
            var3 = SegmentPool.take();
            byte[] var5 = this.data;
            byte[] var4 = var3.data;
            int var6 = this.pos;
            ArraysKt.copyInto$default(var5, var4, 0, var6, var6 + var1, 2, (Object)null);
         }

         var3.limit = var3.pos + var1;
         this.pos += var1;
         Segment var7 = this.prev;
         Intrinsics.checkNotNull(var7);
         var7.push(var3);
         return var3;
      } else {
         throw (Throwable)(new IllegalArgumentException("byteCount out of range".toString()));
      }
   }

   public final Segment unsharedCopy() {
      byte[] var1 = this.data;
      var1 = Arrays.copyOf(var1, var1.length);
      Intrinsics.checkNotNullExpressionValue(var1, "java.util.Arrays.copyOf(this, size)");
      return new Segment(var1, this.pos, this.limit, false, true);
   }

   public final void writeTo(Segment var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      if (var1.owner) {
         int var3 = var1.limit;
         int var4;
         byte[] var5;
         if (var3 + var2 > 8192) {
            if (var1.shared) {
               throw new IllegalArgumentException();
            }

            var4 = var1.pos;
            if (var3 + var2 - var4 > 8192) {
               throw new IllegalArgumentException();
            }

            var5 = var1.data;
            ArraysKt.copyInto$default(var5, var5, 0, var4, var3, 2, (Object)null);
            var1.limit -= var1.pos;
            var1.pos = 0;
         }

         byte[] var6 = this.data;
         var5 = var1.data;
         var4 = var1.limit;
         var3 = this.pos;
         ArraysKt.copyInto(var6, var5, var4, var3, var3 + var2);
         var1.limit += var2;
         this.pos += var2;
      } else {
         throw (Throwable)(new IllegalStateException("only owner can write".toString()));
      }
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"},
      d2 = {"Lokio/Segment$Companion;", "", "()V", "SHARE_MINIMUM", "", "SIZE", "okio"},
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
