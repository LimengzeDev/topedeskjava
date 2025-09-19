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
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001aB\u0017\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0017\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\u0017\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fB\u001f\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0002\b\u0013J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u0011\u0010\u0010\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"},
   d2 = {"Lokio/HashingSink;", "Lokio/ForwardingSink;", "Lokio/Sink;", "sink", "digest", "Ljava/security/MessageDigest;", "(Lokio/Sink;Ljava/security/MessageDigest;)V", "algorithm", "", "(Lokio/Sink;Ljava/lang/String;)V", "mac", "Ljavax/crypto/Mac;", "(Lokio/Sink;Ljavax/crypto/Mac;)V", "key", "Lokio/ByteString;", "(Lokio/Sink;Lokio/ByteString;Ljava/lang/String;)V", "hash", "()Lokio/ByteString;", "messageDigest", "-deprecated_hash", "write", "", "source", "Lokio/Buffer;", "byteCount", "", "Companion", "okio"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class HashingSink extends ForwardingSink implements Sink {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final Mac mac;
   private final MessageDigest messageDigest;

   public HashingSink(Sink var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      Intrinsics.checkNotNullParameter(var2, "algorithm");
      MessageDigest var3 = MessageDigest.getInstance(var2);
      Intrinsics.checkNotNullExpressionValue(var3, "getInstance(algorithm)");
      this(var1, var3);
   }

   public HashingSink(Sink var1, MessageDigest var2) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      Intrinsics.checkNotNullParameter(var2, "digest");
      super(var1);
      this.messageDigest = var2;
      this.mac = null;
   }

   public HashingSink(Sink var1, Mac var2) {
      Intrinsics.checkNotNullParameter(var1, "sink");
      Intrinsics.checkNotNullParameter(var2, "mac");
      super(var1);
      this.mac = var2;
      this.messageDigest = null;
   }

   public HashingSink(Sink var1, ByteString var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "sink");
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
   public static final HashingSink hmacSha1(Sink var0, ByteString var1) {
      return Companion.hmacSha1(var0, var1);
   }

   @JvmStatic
   public static final HashingSink hmacSha256(Sink var0, ByteString var1) {
      return Companion.hmacSha256(var0, var1);
   }

   @JvmStatic
   public static final HashingSink hmacSha512(Sink var0, ByteString var1) {
      return Companion.hmacSha512(var0, var1);
   }

   @JvmStatic
   public static final HashingSink md5(Sink var0) {
      return Companion.md5(var0);
   }

   @JvmStatic
   public static final HashingSink sha1(Sink var0) {
      return Companion.sha1(var0);
   }

   @JvmStatic
   public static final HashingSink sha256(Sink var0) {
      return Companion.sha256(var0);
   }

   @JvmStatic
   public static final HashingSink sha512(Sink var0) {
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

   public void write(Buffer var1, long var2) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "source");
      _UtilKt.checkOffsetAndCount(var1.size(), 0L, var2);
      Segment var7 = var1.head;
      Intrinsics.checkNotNull(var7);
      long var5 = 0L;

      while(var5 < var2) {
         int var4 = (int)Math.min(var2 - var5, (long)(var7.limit - var7.pos));
         MessageDigest var8 = this.messageDigest;
         if (var8 != null) {
            var8.update(var7.data, var7.pos, var4);
         } else {
            Mac var9 = this.mac;
            Intrinsics.checkNotNull(var9);
            var9.update(var7.data, var7.pos, var4);
         }

         var5 += (long)var4;
         var7 = var7.next;
         Intrinsics.checkNotNull(var7);
      }

      super.write(var1, var2);
   }

   @Metadata(
      d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u000f"},
      d2 = {"Lokio/HashingSink$Companion;", "", "()V", "hmacSha1", "Lokio/HashingSink;", "sink", "Lokio/Sink;", "key", "Lokio/ByteString;", "hmacSha256", "hmacSha512", "md5", "sha1", "sha256", "sha512", "okio"},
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
      public final HashingSink hmacSha1(Sink var1, ByteString var2) {
         Intrinsics.checkNotNullParameter(var1, "sink");
         Intrinsics.checkNotNullParameter(var2, "key");
         return new HashingSink(var1, var2, "HmacSHA1");
      }

      @JvmStatic
      public final HashingSink hmacSha256(Sink var1, ByteString var2) {
         Intrinsics.checkNotNullParameter(var1, "sink");
         Intrinsics.checkNotNullParameter(var2, "key");
         return new HashingSink(var1, var2, "HmacSHA256");
      }

      @JvmStatic
      public final HashingSink hmacSha512(Sink var1, ByteString var2) {
         Intrinsics.checkNotNullParameter(var1, "sink");
         Intrinsics.checkNotNullParameter(var2, "key");
         return new HashingSink(var1, var2, "HmacSHA512");
      }

      @JvmStatic
      public final HashingSink md5(Sink var1) {
         Intrinsics.checkNotNullParameter(var1, "sink");
         return new HashingSink(var1, "MD5");
      }

      @JvmStatic
      public final HashingSink sha1(Sink var1) {
         Intrinsics.checkNotNullParameter(var1, "sink");
         return new HashingSink(var1, "SHA-1");
      }

      @JvmStatic
      public final HashingSink sha256(Sink var1) {
         Intrinsics.checkNotNullParameter(var1, "sink");
         return new HashingSink(var1, "SHA-256");
      }

      @JvmStatic
      public final HashingSink sha512(Sink var1) {
         Intrinsics.checkNotNullParameter(var1, "sink");
         return new HashingSink(var1, "SHA-512");
      }
   }
}
