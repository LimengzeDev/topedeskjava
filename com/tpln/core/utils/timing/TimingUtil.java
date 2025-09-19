package com.tpln.core.utils.timing;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0013"},
   d2 = {"Lcom/tpln/core/utils/timing/TimingUtil;", "", "()V", "atomicLong", "Ljava/util/concurrent/atomic/AtomicLong;", "mCancelled", "", "mHandler", "Landroid/os/Handler;", "msgType", "", "cancel", "", "getDuration", "", "looper", "plus", "reset", "start", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class TimingUtil {
   private final AtomicLong atomicLong = new AtomicLong(0L);
   private volatile boolean mCancelled;
   private final Handler mHandler = (Handler)(new Handler(this, Looper.getMainLooper()) {
      final TimingUtil this$0;

      {
         this.this$0 = var1;
      }

      public void handleMessage(Message var1) {
         Intrinsics.checkNotNullParameter(var1, "msg");
         TimingUtil var10 = this.this$0;
         synchronized(var10){}

         Throwable var10000;
         label78: {
            boolean var10001;
            boolean var2;
            try {
               var2 = var10.mCancelled;
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label78;
            }

            if (var2) {
               return;
            }

            try {
               var10.looper();
               Unit var11 = Unit.INSTANCE;
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label78;
            }

            return;
         }

         Throwable var3 = var10000;
         throw var3;
      }
   });
   private final int msgType = 1;

   // $FF: synthetic method
   public static void $r8$lambda$g5_rd4LWu4lXR_f6wTjxbGmXGec/* $FF was: $r8$lambda$g5-rd4LWu4lXR_f6wTjxbGmXGec*/(TimingUtil var0) {
      looper$lambda-0(var0);
   }

   private final void looper() {
      this.plus();
      long var5 = SystemClock.uptimeMillis();
      long var1 = (long)1000;
      long var3 = var5 / var1;
      this.mHandler.postAtTime(new TimingUtil$$ExternalSyntheticLambda0(this), var5 + (var1 - var3));
   }

   private static final void looper$lambda_0/* $FF was: looper$lambda-0*/(TimingUtil var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      var0.looper();
   }

   private final void plus() {
      AtomicLong var1 = this.atomicLong;
      var1.set(var1.get() + 1L);
      StringBuilder var2 = new StringBuilder();
      var2.append("时间+1 = ");
      var2.append(this.atomicLong.get());
      String var3 = var2.toString();
      System.out.println(var3);
   }

   public final void cancel() {
      synchronized(this){}

      try {
         this.mCancelled = true;
         this.mHandler.removeMessages(this.msgType);
      } finally {
         ;
      }

   }

   public long getDuration() {
      return this.atomicLong.get();
   }

   public void reset() {
      synchronized(this){}

      try {
         this.mCancelled = false;
         this.atomicLong.set(0L);
      } finally {
         ;
      }

   }

   public void start() {
      synchronized(this){}

      try {
         this.mCancelled = false;
         Handler var1 = this.mHandler;
         var1.sendMessage(var1.obtainMessage(this.msgType));
      } finally {
         ;
      }

   }
}
