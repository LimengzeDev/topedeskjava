package io.netty.handler.codec.spdy;

import io.netty.util.internal.StringUtil;

public class DefaultSpdyWindowUpdateFrame implements SpdyWindowUpdateFrame {
   private int deltaWindowSize;
   private int streamId;

   public DefaultSpdyWindowUpdateFrame(int var1, int var2) {
      this.setStreamId(var1);
      this.setDeltaWindowSize(var2);
   }

   public int deltaWindowSize() {
      return this.deltaWindowSize;
   }

   public SpdyWindowUpdateFrame setDeltaWindowSize(int var1) {
      if (var1 > 0) {
         this.deltaWindowSize = var1;
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Delta-Window-Size must be positive: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public SpdyWindowUpdateFrame setStreamId(int var1) {
      if (var1 >= 0) {
         this.streamId = var1;
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Stream-ID cannot be negative: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public int streamId() {
      return this.streamId;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append(StringUtil.NEWLINE);
      var1.append("--> Stream-ID = ");
      var1.append(this.streamId());
      var1.append(StringUtil.NEWLINE);
      var1.append("--> Delta-Window-Size = ");
      var1.append(this.deltaWindowSize());
      return var1.toString();
   }
}
