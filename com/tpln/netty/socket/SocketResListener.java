package com.tpln.netty.socket;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\b&\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u0012\u001a\u00020\u0007J\u0006\u0010\u0013\u001a\u00020\u0003J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H&R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u000e\u0010\u0011\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"},
   d2 = {"Lcom/tpln/netty/socket/SocketResListener;", "", "url", "", "tag", "", "once", "", "(Ljava/lang/String;JZ)V", "mAddTime", "getMAddTime", "()J", "setMAddTime", "(J)V", "mOnce", "mTag", "getMTag", "mUrl", "getOnce", "getUrl", "onResponse", "", "code", "", "data", "", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class SocketResListener {
   private long mAddTime;
   private final boolean mOnce;
   private final long mTag;
   private final String mUrl;

   public SocketResListener(String var1, long var2, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "url");
      super();
      this.mUrl = var1;
      this.mOnce = var4;
      this.mTag = var2;
   }

   // $FF: synthetic method
   public SocketResListener(String var1, long var2, boolean var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 4) != 0) {
         var4 = true;
      }

      this(var1, var2, var4);
   }

   public final long getMAddTime() {
      return this.mAddTime;
   }

   public final long getMTag() {
      return this.mTag;
   }

   public final boolean getOnce() {
      return this.mOnce;
   }

   public final String getUrl() {
      return this.mUrl;
   }

   public abstract void onResponse(int var1, byte[] var2);

   public final void setMAddTime(long var1) {
      this.mAddTime = var1;
   }
}
