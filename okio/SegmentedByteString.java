package okio;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import okio.internal._SegmentedByteStringKt;

@Metadata(
   d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u001d\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J(\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\u0015\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0010H\u0010¢\u0006\u0002\b\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0002J\r\u0010 \u001a\u00020\u0015H\u0010¢\u0006\u0002\b!J\b\u0010\"\u001a\u00020\u0015H\u0016J\b\u0010#\u001a\u00020\u0010H\u0016J\u001d\u0010$\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u0001H\u0010¢\u0006\u0002\b&J\u0018\u0010'\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0015H\u0016J\r\u0010)\u001a\u00020\u0004H\u0010¢\u0006\u0002\b*J\u0015\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0015H\u0010¢\u0006\u0002\b.J\u0018\u0010/\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010(\u001a\u00020\u0015H\u0016J(\u00100\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J(\u00100\u001a\u00020\u001d2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u00101\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0016J\u0010\u00102\u001a\u00020\u00102\u0006\u00103\u001a\u000204H\u0016J\u0018\u00105\u001a\u00020\u00012\u0006\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020\u0015H\u0016J\b\u00108\u001a\u00020\u0001H\u0016J\b\u00109\u001a\u00020\u0001H\u0016J\b\u0010:\u001a\u00020\u0004H\u0016J\b\u0010;\u001a\u00020\u0001H\u0002J\b\u0010<\u001a\u00020\u0010H\u0016J\u0010\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020?H\u0016J%\u0010=\u001a\u00020\u00132\u0006\u0010@\u001a\u00020A2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0010¢\u0006\u0002\bBJ\b\u0010C\u001a\u00020DH\u0002R\u0014\u0010\u0005\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006E"},
   d2 = {"Lokio/SegmentedByteString;", "Lokio/ByteString;", "segments", "", "", "directory", "", "([[B[I)V", "getDirectory$okio", "()[I", "getSegments$okio", "()[[B", "[[B", "asByteBuffer", "Ljava/nio/ByteBuffer;", "base64", "", "base64Url", "copyInto", "", "offset", "", "target", "targetOffset", "byteCount", "digest", "algorithm", "digest$okio", "equals", "", "other", "", "getSize", "getSize$okio", "hashCode", "hex", "hmac", "key", "hmac$okio", "indexOf", "fromIndex", "internalArray", "internalArray$okio", "internalGet", "", "pos", "internalGet$okio", "lastIndexOf", "rangeEquals", "otherOffset", "string", "charset", "Ljava/nio/charset/Charset;", "substring", "beginIndex", "endIndex", "toAsciiLowercase", "toAsciiUppercase", "toByteArray", "toByteString", "toString", "write", "out", "Ljava/io/OutputStream;", "buffer", "Lokio/Buffer;", "write$okio", "writeReplace", "Ljava/lang/Object;", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class SegmentedByteString extends ByteString {
   private final transient int[] directory;
   private final transient byte[][] segments;

   public SegmentedByteString(byte[][] var1, int[] var2) {
      Intrinsics.checkNotNullParameter(var1, "segments");
      Intrinsics.checkNotNullParameter(var2, "directory");
      super(ByteString.EMPTY.getData$okio());
      this.segments = var1;
      this.directory = var2;
   }

   private final ByteString toByteString() {
      return new ByteString(this.toByteArray());
   }

   private final Object writeReplace() {
      return (Object)this.toByteString();
   }

   public ByteBuffer asByteBuffer() {
      ByteBuffer var1 = ByteBuffer.wrap(this.toByteArray()).asReadOnlyBuffer();
      Intrinsics.checkNotNullExpressionValue(var1, "wrap(toByteArray()).asReadOnlyBuffer()");
      return var1;
   }

   public String base64() {
      return this.toByteString().base64();
   }

   public String base64Url() {
      return this.toByteString().base64Url();
   }

   public void copyInto(int var1, byte[] var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var2, "target");
      long var13 = (long)this.size();
      long var9 = (long)var1;
      long var11 = (long)var4;
      _UtilKt.checkOffsetAndCount(var13, var9, var11);
      _UtilKt.checkOffsetAndCount((long)var2.length, (long)var3, var11);
      int var6 = var4 + var1;

      for(var4 = _SegmentedByteStringKt.segment(this, var1); var1 < var6; ++var4) {
         int var5;
         if (var4 == 0) {
            var5 = 0;
         } else {
            var5 = this.getDirectory$okio()[var4 - 1];
         }

         int var7 = this.getDirectory$okio()[var4];
         int var8 = this.getDirectory$okio()[((Object[])this.getSegments$okio()).length + var4];
         var7 = Math.min(var6, var7 - var5 + var5) - var1;
         var5 = var8 + (var1 - var5);
         ArraysKt.copyInto(this.getSegments$okio()[var4], var2, var3, var5, var5 + var7);
         var3 += var7;
         var1 += var7;
      }

   }

   public ByteString digest$okio(String var1) {
      Intrinsics.checkNotNullParameter(var1, "algorithm");
      MessageDigest var7 = MessageDigest.getInstance(var1);
      int var5 = ((Object[])this.getSegments$okio()).length;
      int var2 = 0;

      int var4;
      for(int var3 = 0; var2 < var5; var3 = var4) {
         int var6 = this.getDirectory$okio()[var5 + var2];
         var4 = this.getDirectory$okio()[var2];
         var7.update(this.getSegments$okio()[var2], var6, var4 - var3);
         ++var2;
      }

      byte[] var8 = var7.digest();
      Intrinsics.checkNotNullExpressionValue(var8, "digestBytes");
      return new ByteString(var8);
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 != this) {
         if (var1 instanceof ByteString) {
            ByteString var3 = (ByteString)var1;
            if (var3.size() == this.size() && this.rangeEquals(0, (ByteString)var3, 0, this.size())) {
               return var2;
            }
         }

         var2 = false;
      }

      return var2;
   }

   public final int[] getDirectory$okio() {
      return this.directory;
   }

   public final byte[][] getSegments$okio() {
      return this.segments;
   }

   public int getSize$okio() {
      return this.getDirectory$okio()[((Object[])this.getSegments$okio()).length - 1];
   }

   public int hashCode() {
      int var1 = this.getHashCode$okio();
      if (var1 == 0) {
         int var7 = ((Object[])this.getSegments$okio()).length;
         int var4 = 0;
         var1 = 1;

         int var5;
         for(int var3 = 0; var4 < var7; var3 = var5) {
            int var6 = this.getDirectory$okio()[var7 + var4];
            var5 = this.getDirectory$okio()[var4];
            byte[] var8 = this.getSegments$okio()[var4];

            for(int var2 = var6; var2 < var5 - var3 + var6; ++var2) {
               var1 = var1 * 31 + var8[var2];
            }

            ++var4;
         }

         this.setHashCode$okio(var1);
      }

      return var1;
   }

   public String hex() {
      return this.toByteString().hex();
   }

   public ByteString hmac$okio(String var1, ByteString var2) {
      Intrinsics.checkNotNullParameter(var1, "algorithm");
      Intrinsics.checkNotNullParameter(var2, "key");

      InvalidKeyException var10000;
      label38: {
         int var6;
         Mac var9;
         boolean var10001;
         try {
            var9 = Mac.getInstance(var1);
            SecretKeySpec var8 = new SecretKeySpec(var2.toByteArray(), var1);
            var9.init((Key)var8);
            var6 = ((Object[])this.getSegments$okio()).length;
         } catch (InvalidKeyException var12) {
            var10000 = var12;
            var10001 = false;
            break label38;
         }

         int var4 = 0;

         int var5;
         for(int var3 = 0; var4 < var6; var3 = var5) {
            try {
               int var7 = this.getDirectory$okio()[var6 + var4];
               var5 = this.getDirectory$okio()[var4];
               var9.update(this.getSegments$okio()[var4], var7, var5 - var3);
            } catch (InvalidKeyException var11) {
               var10000 = var11;
               var10001 = false;
               break label38;
            }

            ++var4;
         }

         try {
            byte[] var14 = var9.doFinal();
            Intrinsics.checkNotNullExpressionValue(var14, "mac.doFinal()");
            ByteString var15 = new ByteString(var14);
            return var15;
         } catch (InvalidKeyException var10) {
            var10000 = var10;
            var10001 = false;
         }
      }

      InvalidKeyException var13 = var10000;
      throw new IllegalArgumentException((Throwable)var13);
   }

   public int indexOf(byte[] var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "other");
      return this.toByteString().indexOf(var1, var2);
   }

   public byte[] internalArray$okio() {
      return this.toByteArray();
   }

   public byte internalGet$okio(int var1) {
      _UtilKt.checkOffsetAndCount((long)this.getDirectory$okio()[((Object[])this.getSegments$okio()).length - 1], (long)var1, 1L);
      int var3 = _SegmentedByteStringKt.segment(this, var1);
      int var2;
      if (var3 == 0) {
         var2 = 0;
      } else {
         var2 = this.getDirectory$okio()[var3 - 1];
      }

      int var4 = this.getDirectory$okio()[((Object[])this.getSegments$okio()).length + var3];
      return this.getSegments$okio()[var3][var1 - var2 + var4];
   }

   public int lastIndexOf(byte[] var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "other");
      return this.toByteString().lastIndexOf(var1, var2);
   }

   public boolean rangeEquals(int var1, ByteString var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var2, "other");
      boolean var10 = false;
      boolean var9 = var10;
      if (var1 >= 0) {
         if (var1 > this.size() - var4) {
            var9 = var10;
         } else {
            int var6 = var4 + var1;
            int var5 = _SegmentedByteStringKt.segment(this, var1);
            var4 = var3;
            var3 = var1;

            for(var1 = var5; var3 < var6; ++var1) {
               if (var1 == 0) {
                  var5 = 0;
               } else {
                  var5 = this.getDirectory$okio()[var1 - 1];
               }

               int var8 = this.getDirectory$okio()[var1];
               int var7 = this.getDirectory$okio()[((Object[])this.getSegments$okio()).length + var1];
               var8 = Math.min(var6, var8 - var5 + var5) - var3;
               if (!var2.rangeEquals(var4, this.getSegments$okio()[var1], var7 + (var3 - var5), var8)) {
                  var9 = var10;
                  return var9;
               }

               var4 += var8;
               var3 += var8;
            }

            var9 = true;
         }
      }

      return var9;
   }

   public boolean rangeEquals(int var1, byte[] var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var2, "other");
      boolean var10 = false;
      boolean var9 = var10;
      if (var1 >= 0) {
         var9 = var10;
         if (var1 <= this.size() - var4) {
            var9 = var10;
            if (var3 >= 0) {
               if (var3 > var2.length - var4) {
                  var9 = var10;
               } else {
                  int var6 = var4 + var1;
                  int var5 = _SegmentedByteStringKt.segment(this, var1);
                  var4 = var1;

                  for(var1 = var5; var4 < var6; ++var1) {
                     if (var1 == 0) {
                        var5 = 0;
                     } else {
                        var5 = this.getDirectory$okio()[var1 - 1];
                     }

                     int var7 = this.getDirectory$okio()[var1];
                     int var8 = this.getDirectory$okio()[((Object[])this.getSegments$okio()).length + var1];
                     var7 = Math.min(var6, var7 - var5 + var5) - var4;
                     if (!_UtilKt.arrayRangeEquals(this.getSegments$okio()[var1], var8 + (var4 - var5), var2, var3, var7)) {
                        var9 = var10;
                        return var9;
                     }

                     var3 += var7;
                     var4 += var7;
                  }

                  var9 = true;
               }
            }
         }
      }

      return var9;
   }

   public String string(Charset var1) {
      Intrinsics.checkNotNullParameter(var1, "charset");
      return this.toByteString().string(var1);
   }

   public ByteString substring(int var1, int var2) {
      ByteString var8 = (ByteString)this;
      int var3 = _UtilKt.resolveDefaultParameter(var8, var2);
      byte var4 = 0;
      boolean var11;
      if (var1 >= 0) {
         var11 = true;
      } else {
         var11 = false;
      }

      StringBuilder var12;
      if (var11) {
         if (var3 <= this.size()) {
            var11 = true;
         } else {
            var11 = false;
         }

         if (var11) {
            int var6 = var3 - var1;
            if (var6 >= 0) {
               var11 = true;
            } else {
               var11 = false;
            }

            if (!var11) {
               var12 = new StringBuilder();
               var12.append("endIndex=");
               var12.append(var3);
               var12.append(" < beginIndex=");
               var12.append(var1);
               throw (Throwable)(new IllegalArgumentException(var12.toString().toString()));
            } else {
               if (var1 != 0 || var3 != this.size()) {
                  if (var1 == var3) {
                     var8 = ByteString.EMPTY;
                  } else {
                     int var5 = _SegmentedByteStringKt.segment(this, var1);
                     int var7 = _SegmentedByteStringKt.segment(this, var3 - 1);
                     byte[][] var9 = (byte[][])ArraysKt.copyOfRange((Object[])this.getSegments$okio(), var5, var7 + 1);
                     Object[] var10 = (Object[])var9;
                     int[] var13 = new int[var10.length * 2];
                     if (var5 <= var7) {
                        var3 = var5;
                        var2 = 0;

                        while(true) {
                           var13[var2] = Math.min(this.getDirectory$okio()[var3] - var1, var6);
                           var13[var2 + var10.length] = this.getDirectory$okio()[((Object[])this.getSegments$okio()).length + var3];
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
                        var2 = this.getDirectory$okio()[var5 - 1];
                     }

                     var3 = var10.length;
                     var13[var3] += var1 - var2;
                     var8 = (ByteString)(new SegmentedByteString(var9, var13));
                  }
               }

               return var8;
            }
         } else {
            var12 = new StringBuilder();
            var12.append("endIndex=");
            var12.append(var3);
            var12.append(" > length(");
            var12.append(this.size());
            var12.append(')');
            throw (Throwable)(new IllegalArgumentException(var12.toString().toString()));
         }
      } else {
         var12 = new StringBuilder();
         var12.append("beginIndex=");
         var12.append(var1);
         var12.append(" < 0");
         throw (Throwable)(new IllegalArgumentException(var12.toString().toString()));
      }
   }

   public ByteString toAsciiLowercase() {
      return this.toByteString().toAsciiLowercase();
   }

   public ByteString toAsciiUppercase() {
      return this.toByteString().toAsciiUppercase();
   }

   public byte[] toByteArray() {
      byte[] var7 = new byte[this.size()];
      int var5 = ((Object[])this.getSegments$okio()).length;
      int var1 = 0;
      int var3 = 0;

      int var4;
      for(int var2 = 0; var1 < var5; var3 = var4) {
         int var6 = this.getDirectory$okio()[var5 + var1];
         var4 = this.getDirectory$okio()[var1];
         byte[] var8 = this.getSegments$okio()[var1];
         var3 = var4 - var3;
         ArraysKt.copyInto(var8, var7, var2, var6, var6 + var3);
         var2 += var3;
         ++var1;
      }

      return var7;
   }

   public String toString() {
      return this.toByteString().toString();
   }

   public void write(OutputStream var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "out");
      int var5 = ((Object[])this.getSegments$okio()).length;
      int var2 = 0;

      int var4;
      for(int var3 = 0; var2 < var5; var3 = var4) {
         int var6 = this.getDirectory$okio()[var5 + var2];
         var4 = this.getDirectory$okio()[var2];
         var1.write(this.getSegments$okio()[var2], var6, var4 - var3);
         ++var2;
      }

   }

   public void write$okio(Buffer var1, int var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "buffer");
      int var6 = var2 + var3;

      for(int var4 = _SegmentedByteStringKt.segment(this, var2); var2 < var6; ++var4) {
         int var5;
         if (var4 == 0) {
            var5 = 0;
         } else {
            var5 = this.getDirectory$okio()[var4 - 1];
         }

         int var8 = this.getDirectory$okio()[var4];
         int var7 = this.getDirectory$okio()[((Object[])this.getSegments$okio()).length + var4];
         var8 = Math.min(var6, var8 - var5 + var5) - var2;
         var5 = var7 + (var2 - var5);
         Segment var9 = new Segment(this.getSegments$okio()[var4], var5, var5 + var8, true, false);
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

         var2 += var8;
      }

      var1.setSize$okio(var1.size() + (long)var3);
   }
}
