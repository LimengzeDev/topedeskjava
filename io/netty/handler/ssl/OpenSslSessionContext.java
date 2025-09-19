package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSL;
import io.netty.internal.tcnative.SSLContext;
import io.netty.internal.tcnative.SessionTicketKey;
import io.netty.util.internal.ObjectUtil;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSessionContext;

public abstract class OpenSslSessionContext implements SSLSessionContext {
   private static final Enumeration<byte[]> EMPTY = new EmptyEnumeration();
   final ReferenceCountedOpenSslContext context;
   private final OpenSslSessionStats stats;

   OpenSslSessionContext(ReferenceCountedOpenSslContext var1) {
      this.context = var1;
      this.stats = new OpenSslSessionStats(var1);
   }

   public Enumeration<byte[]> getIds() {
      return EMPTY;
   }

   public SSLSession getSession(byte[] var1) {
      Objects.requireNonNull(var1, "bytes");
      return null;
   }

   public abstract boolean isSessionCacheEnabled();

   public abstract void setSessionCacheEnabled(boolean var1);

   @Deprecated
   public void setTicketKeys(byte[] var1) {
      if (var1.length % 48 != 0) {
         throw new IllegalArgumentException("keys.length % 48 != 0");
      } else {
         int var4 = var1.length / 48;
         SessionTicketKey[] var5 = new SessionTicketKey[var4];
         int var2 = 0;

         for(int var3 = 0; var2 < var4; ++var2) {
            byte[] var7 = Arrays.copyOfRange(var1, var3, 16);
            var3 += 16;
            byte[] var6 = Arrays.copyOfRange(var1, var3, 16);
            var2 += 16;
            byte[] var8 = Arrays.copyOfRange(var1, var3, 16);
            var3 += 16;
            var5[var2] = new SessionTicketKey(var7, var6, var8);
         }

         Lock var11 = this.context.ctxLock.writeLock();
         var11.lock();

         try {
            SSLContext.clearOptions(this.context.ctx, SSL.SSL_OP_NO_TICKET);
            SSLContext.setSessionTicketKeys(this.context.ctx, var5);
         } finally {
            var11.unlock();
         }

      }
   }

   public void setTicketKeys(OpenSslSessionTicketKey... var1) {
      ObjectUtil.checkNotNull(var1, "keys");
      int var3 = var1.length;
      SessionTicketKey[] var4 = new SessionTicketKey[var3];

      for(int var2 = 0; var2 < var3; ++var2) {
         var4[var2] = var1[var2].key;
      }

      Lock var7 = this.context.ctxLock.writeLock();
      var7.lock();

      try {
         SSLContext.clearOptions(this.context.ctx, SSL.SSL_OP_NO_TICKET);
         SSLContext.setSessionTicketKeys(this.context.ctx, var4);
      } finally {
         var7.unlock();
      }

   }

   public OpenSslSessionStats stats() {
      return this.stats;
   }

   private static final class EmptyEnumeration implements Enumeration<byte[]> {
      private EmptyEnumeration() {
      }

      // $FF: synthetic method
      EmptyEnumeration(Object var1) {
         this();
      }

      public boolean hasMoreElements() {
         return false;
      }

      public byte[] nextElement() {
         throw new NoSuchElementException();
      }
   }
}
