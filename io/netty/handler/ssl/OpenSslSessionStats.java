package io.netty.handler.ssl;

import io.netty.internal.tcnative.SSLContext;
import java.util.concurrent.locks.Lock;

public final class OpenSslSessionStats {
   private final ReferenceCountedOpenSslContext context;

   OpenSslSessionStats(ReferenceCountedOpenSslContext var1) {
      this.context = var1;
   }

   public long accept() {
      Lock var3 = this.context.ctxLock.readLock();
      var3.lock();

      long var1;
      try {
         var1 = SSLContext.sessionAccept(this.context.ctx);
      } finally {
         var3.unlock();
      }

      return var1;
   }

   public long acceptGood() {
      Lock var4 = this.context.ctxLock.readLock();
      var4.lock();

      long var1;
      try {
         var1 = SSLContext.sessionAcceptGood(this.context.ctx);
      } finally {
         var4.unlock();
      }

      return var1;
   }

   public long acceptRenegotiate() {
      Lock var3 = this.context.ctxLock.readLock();
      var3.lock();

      long var1;
      try {
         var1 = SSLContext.sessionAcceptRenegotiate(this.context.ctx);
      } finally {
         var3.unlock();
      }

      return var1;
   }

   public long cacheFull() {
      Lock var4 = this.context.ctxLock.readLock();
      var4.lock();

      long var1;
      try {
         var1 = SSLContext.sessionCacheFull(this.context.ctx);
      } finally {
         var4.unlock();
      }

      return var1;
   }

   public long cbHits() {
      Lock var3 = this.context.ctxLock.readLock();
      var3.lock();

      long var1;
      try {
         var1 = SSLContext.sessionCbHits(this.context.ctx);
      } finally {
         var3.unlock();
      }

      return var1;
   }

   public long connect() {
      Lock var4 = this.context.ctxLock.readLock();
      var4.lock();

      long var1;
      try {
         var1 = SSLContext.sessionConnect(this.context.ctx);
      } finally {
         var4.unlock();
      }

      return var1;
   }

   public long connectGood() {
      Lock var4 = this.context.ctxLock.readLock();
      var4.lock();

      long var1;
      try {
         var1 = SSLContext.sessionConnectGood(this.context.ctx);
      } finally {
         var4.unlock();
      }

      return var1;
   }

   public long connectRenegotiate() {
      Lock var3 = this.context.ctxLock.readLock();
      var3.lock();

      long var1;
      try {
         var1 = SSLContext.sessionConnectRenegotiate(this.context.ctx);
      } finally {
         var3.unlock();
      }

      return var1;
   }

   public long hits() {
      Lock var3 = this.context.ctxLock.readLock();
      var3.lock();

      long var1;
      try {
         var1 = SSLContext.sessionHits(this.context.ctx);
      } finally {
         var3.unlock();
      }

      return var1;
   }

   public long misses() {
      Lock var4 = this.context.ctxLock.readLock();
      var4.lock();

      long var1;
      try {
         var1 = SSLContext.sessionMisses(this.context.ctx);
      } finally {
         var4.unlock();
      }

      return var1;
   }

   public long number() {
      Lock var3 = this.context.ctxLock.readLock();
      var3.lock();

      long var1;
      try {
         var1 = SSLContext.sessionNumber(this.context.ctx);
      } finally {
         var3.unlock();
      }

      return var1;
   }

   public long ticketKeyFail() {
      Lock var3 = this.context.ctxLock.readLock();
      var3.lock();

      long var1;
      try {
         var1 = SSLContext.sessionTicketKeyFail(this.context.ctx);
      } finally {
         var3.unlock();
      }

      return var1;
   }

   public long ticketKeyNew() {
      Lock var4 = this.context.ctxLock.readLock();
      var4.lock();

      long var1;
      try {
         var1 = SSLContext.sessionTicketKeyNew(this.context.ctx);
      } finally {
         var4.unlock();
      }

      return var1;
   }

   public long ticketKeyRenew() {
      Lock var4 = this.context.ctxLock.readLock();
      var4.lock();

      long var1;
      try {
         var1 = SSLContext.sessionTicketKeyRenew(this.context.ctx);
      } finally {
         var4.unlock();
      }

      return var1;
   }

   public long ticketKeyResume() {
      Lock var3 = this.context.ctxLock.readLock();
      var3.lock();

      long var1;
      try {
         var1 = SSLContext.sessionTicketKeyResume(this.context.ctx);
      } finally {
         var3.unlock();
      }

      return var1;
   }

   public long timeouts() {
      Lock var3 = this.context.ctxLock.readLock();
      var3.lock();

      long var1;
      try {
         var1 = SSLContext.sessionTimeouts(this.context.ctx);
      } finally {
         var3.unlock();
      }

      return var1;
   }
}
