package io.netty.handler.codec.stomp;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.CharsetUtil;
import java.util.Objects;

public class DefaultStompFrame extends DefaultStompHeadersSubframe implements StompFrame {
   private final ByteBuf content;

   public DefaultStompFrame(StompCommand var1) {
      this(var1, Unpooled.buffer(0));
   }

   public DefaultStompFrame(StompCommand var1, ByteBuf var2) {
      this(var1, var2, (DefaultStompHeaders)null);
   }

   DefaultStompFrame(StompCommand var1, ByteBuf var2, DefaultStompHeaders var3) {
      super(var1, var3);
      Objects.requireNonNull(var2, "content");
      this.content = var2;
   }

   public ByteBuf content() {
      return this.content;
   }

   public StompFrame copy() {
      return this.replace(this.content.copy());
   }

   public StompFrame duplicate() {
      return this.replace(this.content.duplicate());
   }

   public int refCnt() {
      return this.content.refCnt();
   }

   public boolean release() {
      return this.content.release();
   }

   public boolean release(int var1) {
      return this.content.release(var1);
   }

   public StompFrame replace(ByteBuf var1) {
      return new DefaultStompFrame(this.command, var1, this.headers.copy());
   }

   public StompFrame retain() {
      this.content.retain();
      return this;
   }

   public StompFrame retain(int var1) {
      this.content.retain(var1);
      return this;
   }

   public StompFrame retainedDuplicate() {
      return this.replace(this.content.retainedDuplicate());
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DefaultStompFrame{command=");
      var1.append(this.command);
      var1.append(", headers=");
      var1.append(this.headers);
      var1.append(", content=");
      var1.append(this.content.toString(CharsetUtil.UTF_8));
      var1.append('}');
      return var1.toString();
   }

   public StompFrame touch() {
      this.content.touch();
      return this;
   }

   public StompFrame touch(Object var1) {
      this.content.touch(var1);
      return this;
   }
}
