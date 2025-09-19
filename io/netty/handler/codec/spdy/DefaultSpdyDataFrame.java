package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.StringUtil;
import java.util.Objects;

public class DefaultSpdyDataFrame extends DefaultSpdyStreamFrame implements SpdyDataFrame {
   private final ByteBuf data;

   public DefaultSpdyDataFrame(int var1) {
      this(var1, Unpooled.buffer(0));
   }

   public DefaultSpdyDataFrame(int var1, ByteBuf var2) {
      super(var1);
      Objects.requireNonNull(var2, "data");
      this.data = validate(var2);
   }

   private static ByteBuf validate(ByteBuf var0) {
      if (var0.readableBytes() <= 16777215) {
         return var0;
      } else {
         throw new IllegalArgumentException("data payload cannot exceed 16777215 bytes");
      }
   }

   public ByteBuf content() {
      if (this.data.refCnt() > 0) {
         return this.data;
      } else {
         throw new IllegalReferenceCountException(this.data.refCnt());
      }
   }

   public SpdyDataFrame copy() {
      return this.replace(this.content().copy());
   }

   public SpdyDataFrame duplicate() {
      return this.replace(this.content().duplicate());
   }

   public int refCnt() {
      return this.data.refCnt();
   }

   public boolean release() {
      return this.data.release();
   }

   public boolean release(int var1) {
      return this.data.release(var1);
   }

   public SpdyDataFrame replace(ByteBuf var1) {
      DefaultSpdyDataFrame var2 = new DefaultSpdyDataFrame(this.streamId(), var1);
      var2.setLast(this.isLast());
      return var2;
   }

   public SpdyDataFrame retain() {
      this.data.retain();
      return this;
   }

   public SpdyDataFrame retain(int var1) {
      this.data.retain(var1);
      return this;
   }

   public SpdyDataFrame retainedDuplicate() {
      return this.replace(this.content().retainedDuplicate());
   }

   public SpdyDataFrame setLast(boolean var1) {
      super.setLast(var1);
      return this;
   }

   public SpdyDataFrame setStreamId(int var1) {
      super.setStreamId(var1);
      return this;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(last: ");
      var1.append(this.isLast());
      var1.append(')');
      var1.append(StringUtil.NEWLINE);
      var1.append("--> Stream-ID = ");
      var1.append(this.streamId());
      var1.append(StringUtil.NEWLINE);
      var1.append("--> Size = ");
      if (this.refCnt() == 0) {
         var1.append("(freed)");
      } else {
         var1.append(this.content().readableBytes());
      }

      return var1.toString();
   }

   public SpdyDataFrame touch() {
      this.data.touch();
      return this;
   }

   public SpdyDataFrame touch(Object var1) {
      this.data.touch(var1);
      return this;
   }
}
