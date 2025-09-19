package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSL;
import io.netty.internal.tcnative.SSLContext;
import java.util.concurrent.locks.Lock;

public final class OpenSslServerSessionContext extends OpenSslSessionContext {
   OpenSslServerSessionContext(ReferenceCountedOpenSslContext var1) {
      super(var1);
   }

   public int getSessionCacheSize() {
      Lock var4 = this.context.ctxLock.readLock();
      var4.lock();
      boolean var7 = false;

      long var2;
      try {
         var7 = true;
         var2 = SSLContext.getSessionCacheSize(this.context.ctx);
         var7 = false;
      } finally {
         if (var7) {
            var4.unlock();
         }
      }

      int var1 = (int)var2;
      var4.unlock();
      return var1;
   }

   public int getSessionTimeout() {
      Lock var4 = this.context.ctxLock.readLock();
      var4.lock();
      boolean var7 = false;

      long var2;
      try {
         var7 = true;
         var2 = SSLContext.getSessionCacheTimeout(this.context.ctx);
         var7 = false;
      } finally {
         if (var7) {
            var4.unlock();
         }
      }

      int var1 = (int)var2;
      var4.unlock();
      return var1;
   }

   public boolean isSessionCacheEnabled() {
      Lock var7 = this.context.ctxLock.readLock();
      var7.lock();
      boolean var9 = false;

      long var2;
      long var4;
      try {
         var9 = true;
         var2 = SSLContext.getSessionCacheMode(this.context.ctx);
         var4 = SSL.SSL_SESS_CACHE_SERVER;
         var9 = false;
      } finally {
         if (var9) {
            var7.unlock();
         }
      }

      boolean var1;
      if (var2 == var4) {
         var1 = true;
      } else {
         var1 = false;
      }

      var7.unlock();
      return var1;
   }

   public void setSessionCacheEnabled(boolean var1) {
      long var2;
      if (var1) {
         var2 = SSL.SSL_SESS_CACHE_SERVER;
      } else {
         var2 = SSL.SSL_SESS_CACHE_OFF;
      }

      Lock var4 = this.context.ctxLock.writeLock();
      var4.lock();

      try {
         SSLContext.setSessionCacheMode(this.context.ctx, var2);
      } finally {
         var4.unlock();
      }

   }

   public void setSessionCacheSize(int var1) {
      if (var1 >= 0) {
         Lock var2 = this.context.ctxLock.writeLock();
         var2.lock();

         try {
            SSLContext.setSessionCacheSize(this.context.ctx, (long)var1);
         } finally {
            var2.unlock();
         }

      } else {
         throw new IllegalArgumentException();
      }
   }

   public boolean setSessionIdContext(byte[] var1) {
      Lock var3 = this.context.ctxLock.writeLock();
      var3.lock();

      boolean var2;
      try {
         var2 = SSLContext.setSessionIdContext(this.context.ctx, var1);
      } finally {
         var3.unlock();
      }

      return var2;
   }

   public void setSessionTimeout(int var1) {
      if (var1 >= 0) {
         Lock var3 = this.context.ctxLock.writeLock();
         var3.lock();

         try {
            SSLContext.setSessionCacheTimeout(this.context.ctx, (long)var1);
         } finally {
            var3.unlock();
         }

      } else {
         throw new IllegalArgumentException();
      }
   }
}
