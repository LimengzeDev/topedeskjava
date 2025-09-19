package io.netty.handler.codec.stomp;

import io.netty.buffer.ByteBuf;

public class DefaultLastStompContentSubframe extends DefaultStompContentSubframe implements LastStompContentSubframe {
   public DefaultLastStompContentSubframe(ByteBuf var1) {
      super(var1);
   }

   public LastStompContentSubframe copy() {
      return (LastStompContentSubframe)super.copy();
   }

   public LastStompContentSubframe duplicate() {
      return (LastStompContentSubframe)super.duplicate();
   }

   public LastStompContentSubframe replace(ByteBuf var1) {
      return new DefaultLastStompContentSubframe(var1);
   }

   public DefaultLastStompContentSubframe retain() {
      super.retain();
      return this;
   }

   public LastStompContentSubframe retain(int var1) {
      super.retain(var1);
      return this;
   }

   public LastStompContentSubframe retainedDuplicate() {
      return (LastStompContentSubframe)super.retainedDuplicate();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DefaultLastStompContent{decoderResult=");
      var1.append(this.decoderResult());
      var1.append('}');
      return var1.toString();
   }

   public LastStompContentSubframe touch() {
      super.touch();
      return this;
   }

   public LastStompContentSubframe touch(Object var1) {
      super.touch(var1);
      return this;
   }
}
