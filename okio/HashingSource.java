package okio;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\u0017\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0017\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\u0017\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fB\u001f\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0002\b\u0013J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0015H\u0016R\u0011\u0010\u0010\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lokio/HashingSource;", "Lokio/ForwardingSource;", "Lokio/Source;", "source", "digest", "Ljava/security/MessageDigest;", "(Lokio/Source;Ljava/security/MessageDigest;)V", "algorithm", "", "(Lokio/Source;Ljava/lang/String;)V", "mac", "Ljavax/crypto/Mac;", "(Lokio/Source;Ljavax/crypto/Mac;)V", "key", "Lokio/ByteString;", "(Lokio/Source;Lokio/ByteString;Ljava/lang/String;)V", "hash", "()Lokio/ByteString;", "messageDigest", "-deprecated_hash", "read", "", "sink", "Lokio/Buffer;", "byteCount", "Companion", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class HashingSource extends ForwardingSource implements Source {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final Mac mac;
   private final MessageDigest messageDigest;

   public HashingSource(Source var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "algorithm");
      MessageDigest var3 = MessageDigest.getInstance(var2);
      Intrinsics.checkNotNullExpressionValue(var3, "getInstance(algorithm)");
      this(var1, var3);
   }

   public HashingSource(Source var1, MessageDigest var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "digest");
      super(var1);
      this.messageDigest = var2;
      this.mac = null;
   }

   public HashingSource(Source var1, Mac var2) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "mac");
      super(var1);
      this.mac = var2;
      this.messageDigest = null;
   }

   public HashingSource(Source var1, ByteString var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "source");
      Intrinsics.checkNotNullParameter(var2, "key");
      Intrinsics.checkNotNullParameter(var3, "algorithm");

      Mac var4;
      try {
         var4 = Mac.getInstance(var3);
         SecretKeySpec var5 = new SecretKeySpec(var2.toByteArray(), var3);
         var4.init((Key)var5);
         Unit var7 = Unit.INSTANCE;
      } catch (InvalidKeyException var6) {
         throw new IllegalArgumentException((Throwable)var6);
      }

      Intrinsics.checkNotNullExpressionValue(var4, "try {\n      Mac.getInsta…rgumentException(e)\n    }");
      this(var1, var4);
   }

   @JvmStatic
   public static final HashingSource hmacSha1(Source var0, ByteString var1) {
      return Companion.hmacSha1(var0, var1);
   }

   @JvmStatic
   public static final HashingSource hmacSha256(Source var0, ByteString var1) {
      return Companion.hmacSha256(var0, var1);
   }

   @JvmStatic
   public static final HashingSource hmacSha512(Source var0, ByteString var1) {
      return Companion.hmacSha512(var0, var1);
   }

   @JvmStatic
   public static final HashingSource md5(Source var0) {
      return Companion.md5(var0);
   }

   @JvmStatic
   public static final HashingSource sha1(Source var0) {
      return Companion.sha1(var0);
   }

   @JvmStatic
   public static final HashingSource sha256(Source var0) {
      return Companion.sha256(var0);
   }

   @JvmStatic
   public static final HashingSource sha512(Source var0) {
      return Companion.sha512(var0);
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to val",
      replaceWith = @ReplaceWith(
   expression = "hash",
   imports = {}
)
   )
   public final ByteString _deprecated_hash/* $FF was: -deprecated_hash*/() {
      return this.hash();
   }

   public final ByteString hash() {
      MessageDigest var1 = this.messageDigest;
      byte[] var2;
      if (var1 != null) {
         var2 = var1.digest();
      } else {
         Mac var3 = this.mac;
         Intrinsics.checkNotNull(var3);
         var2 = var3.doFinal();
      }

      Intrinsics.checkNotNullExpressionValue(var2, "result");
      return new ByteString(var2);
   }

   public long read(Buffer var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "sink");
      long var11 = super.read(var1, var2);
      if (var11 != -1L) {
         long var9 = var1.size() - var11;
         var2 = var1.size();
         Segment var13 = var1.head;
         Intrinsics.checkNotNull(var13);

         while(true) {
            long var5 = var9;
            long var7 = var2;
            Segment var14 = var13;
            if (var2 <= var9) {
               while(var7 < var1.size()) {
                  int var4 = (int)((long)var14.pos + var5 - var7);
                  MessageDigest var15 = this.messageDigest;
                  if (var15 != null) {
                     var15.update(var14.data, var4, var14.limit - var4);
                  } else {
                     Mac var16 = this.mac;
                     Intrinsics.checkNotNull(var16);
                     var16.update(var14.data, var4, var14.limit - var4);
                  }

                  var7 += (long)(var14.limit - var14.pos);
                  var14 = var14.next;
                  Intrinsics.checkNotNull(var14);
                  var5 = var7;
               }
               break;
            }

            var13 = var13.prev;
            Intrinsics.checkNotNull(var13);
            var2 -= (long)(var13.limit - var13.pos);
         }
      }

      return var11;
   }

   @Metadata(
      d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u000f"},
      d2 = {"Lokio/HashingSource$Companion;", "", "()V", "hmacSha1", "Lokio/HashingSource;", "source", "Lokio/Source;", "key", "Lokio/ByteString;", "hmacSha256", "hmacSha512", "md5", "sha1", "sha256", "sha512", "okio"},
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

      @JvmStatic
      public final HashingSource hmacSha1(Source var1, ByteString var2) {
         Intrinsics.checkNotNullParameter(var1, "source");
         Intrinsics.checkNotNullParameter(var2, "key");
         return new HashingSource(var1, var2, "HmacSHA1");
      }

      @JvmStatic
      public final HashingSource hmacSha256(Source var1, ByteString var2) {
         Intrinsics.checkNotNullParameter(var1, "source");
         Intrinsics.checkNotNullParameter(var2, "key");
         return new HashingSource(var1, var2, "HmacSHA256");
      }

      @JvmStatic
      public final HashingSource hmacSha512(Source var1, ByteString var2) {
         Intrinsics.checkNotNullParameter(var1, "source");
         Intrinsics.checkNotNullParameter(var2, "key");
         return new HashingSource(var1, var2, "HmacSHA512");
      }

      @JvmStatic
      public final HashingSource md5(Source var1) {
         Intrinsics.checkNotNullParameter(var1, "source");
         return new HashingSource(var1, "MD5");
      }

      @JvmStatic
      public final HashingSource sha1(Source var1) {
         Intrinsics.checkNotNullParameter(var1, "source");
         return new HashingSource(var1, "SHA-1");
      }

      @JvmStatic
      public final HashingSource sha256(Source var1) {
         Intrinsics.checkNotNullParameter(var1, "source");
         return new HashingSource(var1, "SHA-256");
      }

      @JvmStatic
      public final HashingSource sha512(Source var1) {
         Intrinsics.checkNotNullParameter(var1, "source");
         return new HashingSource(var1, "SHA-512");
      }
   }
}
