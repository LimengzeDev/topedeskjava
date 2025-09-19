package io.netty.channel;

import io.netty.util.ReferenceCountUtil;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.StringUtil;
import java.net.SocketAddress;
import java.util.Objects;

public class DefaultAddressedEnvelope<M, A extends SocketAddress> implements AddressedEnvelope<M, A> {
   private final M message;
   private final A recipient;
   private final A sender;

   public DefaultAddressedEnvelope(M var1, A var2) {
      this(var1, var2, (SocketAddress)null);
   }

   public DefaultAddressedEnvelope(M var1, A var2, A var3) {
      Objects.requireNonNull(var1, "message");
      if (var2 == null) {
         Objects.requireNonNull(var3, "recipient and sender");
      }

      this.message = var1;
      this.sender = var3;
      this.recipient = var2;
   }

   public M content() {
      return this.message;
   }

   public A recipient() {
      return this.recipient;
   }

   public int refCnt() {
      Object var1 = this.message;
      return var1 instanceof ReferenceCounted ? ((ReferenceCounted)var1).refCnt() : 1;
   }

   public boolean release() {
      return ReferenceCountUtil.release(this.message);
   }

   public boolean release(int var1) {
      return ReferenceCountUtil.release(this.message, var1);
   }

   public AddressedEnvelope<M, A> retain() {
      ReferenceCountUtil.retain(this.message);
      return this;
   }

   public AddressedEnvelope<M, A> retain(int var1) {
      ReferenceCountUtil.retain(this.message, var1);
      return this;
   }

   public A sender() {
      return this.sender;
   }

   public String toString() {
      StringBuilder var1;
      if (this.sender != null) {
         var1 = new StringBuilder();
         var1.append(StringUtil.simpleClassName((Object)this));
         var1.append('(');
         var1.append(this.sender);
         var1.append(" => ");
         var1.append(this.recipient);
         var1.append(", ");
         var1.append(this.message);
         var1.append(')');
         return var1.toString();
      } else {
         var1 = new StringBuilder();
         var1.append(StringUtil.simpleClassName((Object)this));
         var1.append("(=> ");
         var1.append(this.recipient);
         var1.append(", ");
         var1.append(this.message);
         var1.append(')');
         return var1.toString();
      }
   }

   public AddressedEnvelope<M, A> touch() {
      ReferenceCountUtil.touch(this.message);
      return this;
   }

   public AddressedEnvelope<M, A> touch(Object var1) {
      ReferenceCountUtil.touch(this.message, var1);
      return this;
   }
}
