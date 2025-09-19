package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.DefaultByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.util.internal.StringUtil;

public final class DefaultHttp2GoAwayFrame extends DefaultByteBufHolder implements Http2GoAwayFrame {
   private final long errorCode;
   private int extraStreamIds;
   private final int lastStreamId;

   DefaultHttp2GoAwayFrame(int var1, long var2, ByteBuf var4) {
      super(var4);
      this.errorCode = var2;
      this.lastStreamId = var1;
   }

   public DefaultHttp2GoAwayFrame(long var1) {
      this(var1, Unpooled.EMPTY_BUFFER);
   }

   public DefaultHttp2GoAwayFrame(long var1, ByteBuf var3) {
      this(-1, var1, var3);
   }

   public DefaultHttp2GoAwayFrame(Http2Error var1) {
      this(var1.code());
   }

   public DefaultHttp2GoAwayFrame(Http2Error var1, ByteBuf var2) {
      this(var1.code(), var2);
   }

   public Http2GoAwayFrame copy() {
      return new DefaultHttp2GoAwayFrame(this.lastStreamId, this.errorCode, this.content().copy());
   }

   public Http2GoAwayFrame duplicate() {
      return (Http2GoAwayFrame)super.duplicate();
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof DefaultHttp2GoAwayFrame;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         DefaultHttp2GoAwayFrame var4 = (DefaultHttp2GoAwayFrame)var1;
         var2 = var3;
         if (this.errorCode == var4.errorCode) {
            var2 = var3;
            if (this.extraStreamIds == var4.extraStreamIds) {
               var2 = var3;
               if (super.equals(var4)) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public long errorCode() {
      return this.errorCode;
   }

   public int extraStreamIds() {
      return this.extraStreamIds;
   }

   public int hashCode() {
      int var1 = super.hashCode();
      long var2 = this.errorCode;
      return (var1 * 31 + (int)(var2 ^ var2 >>> 32)) * 31 + this.extraStreamIds;
   }

   public int lastStreamId() {
      return this.lastStreamId;
   }

   public String name() {
      return "GOAWAY";
   }

   public Http2GoAwayFrame replace(ByteBuf var1) {
      return (new DefaultHttp2GoAwayFrame(this.errorCode, var1)).setExtraStreamIds(this.extraStreamIds);
   }

   public Http2GoAwayFrame retain() {
      super.retain();
      return this;
   }

   public Http2GoAwayFrame retain(int var1) {
      super.retain(var1);
      return this;
   }

   public Http2GoAwayFrame retainedDuplicate() {
      return (Http2GoAwayFrame)super.retainedDuplicate();
   }

   public Http2GoAwayFrame setExtraStreamIds(int var1) {
      if (var1 >= 0) {
         this.extraStreamIds = var1;
         return this;
      } else {
         throw new IllegalArgumentException("extraStreamIds must be non-negative");
      }
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(errorCode=");
      var1.append(this.errorCode);
      var1.append(", content=");
      var1.append(this.content());
      var1.append(", extraStreamIds=");
      var1.append(this.extraStreamIds);
      var1.append(", lastStreamId=");
      var1.append(this.lastStreamId);
      var1.append(')');
      return var1.toString();
   }

   public Http2GoAwayFrame touch() {
      super.touch();
      return this;
   }

   public Http2GoAwayFrame touch(Object var1) {
      super.touch(var1);
      return this;
   }
}
