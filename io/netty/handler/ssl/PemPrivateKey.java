package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.CharsetUtil;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectUtil;
import java.security.PrivateKey;

public final class PemPrivateKey extends AbstractReferenceCounted implements PrivateKey, PemEncoded {
   private static final byte[] BEGIN_PRIVATE_KEY;
   private static final byte[] END_PRIVATE_KEY;
   private static final String PKCS8_FORMAT = "PKCS#8";
   private static final long serialVersionUID = 7978017465645018936L;
   private final ByteBuf content;

   static {
      BEGIN_PRIVATE_KEY = "-----BEGIN PRIVATE KEY-----\n".getBytes(CharsetUtil.US_ASCII);
      END_PRIVATE_KEY = "\n-----END PRIVATE KEY-----\n".getBytes(CharsetUtil.US_ASCII);
   }

   private PemPrivateKey(ByteBuf var1) {
      this.content = (ByteBuf)ObjectUtil.checkNotNull(var1, "content");
   }

   static PemEncoded toPEM(ByteBufAllocator var0, boolean var1, PrivateKey var2) {
      if (var2 instanceof PemEncoded) {
         return ((PemEncoded)var2).retain();
      } else {
         ByteBuf var83 = Unpooled.wrappedBuffer(var2.getEncoded());

         PemValue var84;
         label561: {
            Throwable var10000;
            Throwable var82;
            label567: {
               ByteBuf var5;
               boolean var10001;
               try {
                  var5 = SslUtils.toBase64(var0, var83);
               } catch (Throwable var80) {
                  var10000 = var80;
                  var10001 = false;
                  break label567;
               }

               label568: {
                  label569: {
                     int var3;
                     byte[] var6;
                     byte[] var7;
                     try {
                        var7 = BEGIN_PRIVATE_KEY;
                        var3 = var7.length;
                        int var4 = var5.readableBytes();
                        var6 = END_PRIVATE_KEY;
                        var3 = var3 + var4 + var6.length;
                     } catch (Throwable var79) {
                        var10000 = var79;
                        var10001 = false;
                        break label569;
                     }

                     ByteBuf var81;
                     if (var1) {
                        try {
                           var81 = var0.directBuffer(var3);
                        } catch (Throwable var78) {
                           var10000 = var78;
                           var10001 = false;
                           break label569;
                        }
                     } else {
                        try {
                           var81 = var0.buffer(var3);
                        } catch (Throwable var77) {
                           var10000 = var77;
                           var10001 = false;
                           break label569;
                        }
                     }

                     boolean var40 = false;

                     try {
                        var40 = true;
                        var81.writeBytes(var7);
                        var81.writeBytes(var5);
                        var81.writeBytes(var6);
                        var84 = new PemValue(var81, true);
                        var40 = false;
                        break label568;
                     } finally {
                        if (var40) {
                           label539:
                           try {
                              SslUtils.zerooutAndRelease(var81);
                           } catch (Throwable var74) {
                              var10000 = var74;
                              var10001 = false;
                              break label539;
                           }
                        }
                     }
                  }

                  var82 = var10000;

                  try {
                     SslUtils.zerooutAndRelease(var5);
                     throw var82;
                  } catch (Throwable var73) {
                     var10000 = var73;
                     var10001 = false;
                     break label567;
                  }
               }

               label542:
               try {
                  SslUtils.zerooutAndRelease(var5);
                  break label561;
               } catch (Throwable var75) {
                  var10000 = var75;
                  var10001 = false;
                  break label542;
               }
            }

            var82 = var10000;
            SslUtils.zerooutAndRelease(var83);
            throw var82;
         }

         SslUtils.zerooutAndRelease(var83);
         return var84;
      }
   }

   public static PemPrivateKey valueOf(ByteBuf var0) {
      return new PemPrivateKey(var0);
   }

   public static PemPrivateKey valueOf(byte[] var0) {
      return valueOf(Unpooled.wrappedBuffer(var0));
   }

   public ByteBuf content() {
      int var1 = this.refCnt();
      if (var1 > 0) {
         return this.content;
      } else {
         throw new IllegalReferenceCountException(var1);
      }
   }

   public PemPrivateKey copy() {
      return this.replace(this.content.copy());
   }

   protected void deallocate() {
      SslUtils.zerooutAndRelease(this.content);
   }

   public void destroy() {
      this.release(this.refCnt());
   }

   public PemPrivateKey duplicate() {
      return this.replace(this.content.duplicate());
   }

   public String getAlgorithm() {
      throw new UnsupportedOperationException();
   }

   public byte[] getEncoded() {
      throw new UnsupportedOperationException();
   }

   public String getFormat() {
      return "PKCS#8";
   }

   public boolean isDestroyed() {
      boolean var1;
      if (this.refCnt() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isSensitive() {
      return true;
   }

   public PemPrivateKey replace(ByteBuf var1) {
      return new PemPrivateKey(var1);
   }

   public PemPrivateKey retain() {
      return (PemPrivateKey)super.retain();
   }

   public PemPrivateKey retain(int var1) {
      return (PemPrivateKey)super.retain(var1);
   }

   public PemPrivateKey retainedDuplicate() {
      return this.replace(this.content.retainedDuplicate());
   }

   public PemPrivateKey touch() {
      this.content.touch();
      return this;
   }

   public PemPrivateKey touch(Object var1) {
      this.content.touch(var1);
      return this;
   }
}
