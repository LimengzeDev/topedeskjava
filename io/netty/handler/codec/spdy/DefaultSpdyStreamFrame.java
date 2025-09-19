package io.netty.handler.codec.spdy;

public abstract class DefaultSpdyStreamFrame implements SpdyStreamFrame {
   private boolean last;
   private int streamId;

   protected DefaultSpdyStreamFrame(int var1) {
      this.setStreamId(var1);
   }

   public boolean isLast() {
      return this.last;
   }

   public SpdyStreamFrame setLast(boolean var1) {
      this.last = var1;
      return this;
   }

   public SpdyStreamFrame setStreamId(int var1) {
      if (var1 > 0) {
         this.streamId = var1;
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Stream-ID must be positive: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public int streamId() {
      return this.streamId;
   }
}
