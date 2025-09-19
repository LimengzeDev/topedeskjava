package io.netty.channel.sctp;

import com.sun.nio.sctp.MessageInfo;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.DefaultByteBufHolder;
import java.util.Objects;

public final class SctpMessage extends DefaultByteBufHolder {
   private final MessageInfo msgInfo;
   private final int protocolIdentifier;
   private final int streamIdentifier;
   private final boolean unordered;

   public SctpMessage(int var1, int var2, ByteBuf var3) {
      this(var1, var2, false, var3);
   }

   public SctpMessage(int var1, int var2, boolean var3, ByteBuf var4) {
      super(var4);
      this.protocolIdentifier = var1;
      this.streamIdentifier = var2;
      this.unordered = var3;
      this.msgInfo = null;
   }

   public SctpMessage(MessageInfo var1, ByteBuf var2) {
      super(var2);
      Objects.requireNonNull(var1, "msgInfo");
      this.msgInfo = var1;
      this.streamIdentifier = var1.streamNumber();
      this.protocolIdentifier = var1.payloadProtocolID();
      this.unordered = var1.isUnordered();
   }

   public SctpMessage copy() {
      return (SctpMessage)super.copy();
   }

   public SctpMessage duplicate() {
      return (SctpMessage)super.duplicate();
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         SctpMessage var2 = (SctpMessage)var1;
         if (this.protocolIdentifier != var2.protocolIdentifier) {
            return false;
         } else if (this.streamIdentifier != var2.streamIdentifier) {
            return false;
         } else {
            return this.unordered != var2.unordered ? false : this.content().equals(var2.content());
         }
      } else {
         return false;
      }
   }

   public int hashCode() {
      int var2 = this.streamIdentifier;
      int var3 = this.protocolIdentifier;
      short var1;
      if (this.unordered) {
         var1 = 1231;
      } else {
         var1 = 1237;
      }

      return ((var2 * 31 + var3) * 31 + var1) * 31 + this.content().hashCode();
   }

   public boolean isComplete() {
      MessageInfo var1 = this.msgInfo;
      return var1 != null ? var1.isComplete() : true;
   }

   public boolean isUnordered() {
      return this.unordered;
   }

   public MessageInfo messageInfo() {
      return this.msgInfo;
   }

   public int protocolIdentifier() {
      return this.protocolIdentifier;
   }

   public SctpMessage replace(ByteBuf var1) {
      MessageInfo var2 = this.msgInfo;
      return var2 == null ? new SctpMessage(this.protocolIdentifier, this.streamIdentifier, this.unordered, var1) : new SctpMessage(var2, var1);
   }

   public SctpMessage retain() {
      super.retain();
      return this;
   }

   public SctpMessage retain(int var1) {
      super.retain(var1);
      return this;
   }

   public SctpMessage retainedDuplicate() {
      return (SctpMessage)super.retainedDuplicate();
   }

   public int streamIdentifier() {
      return this.streamIdentifier;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SctpFrame{streamIdentifier=");
      var1.append(this.streamIdentifier);
      var1.append(", protocolIdentifier=");
      var1.append(this.protocolIdentifier);
      var1.append(", unordered=");
      var1.append(this.unordered);
      var1.append(", data=");
      var1.append(this.contentToString());
      var1.append('}');
      return var1.toString();
   }

   public SctpMessage touch() {
      super.touch();
      return this;
   }

   public SctpMessage touch(Object var1) {
      super.touch(var1);
      return this;
   }
}
