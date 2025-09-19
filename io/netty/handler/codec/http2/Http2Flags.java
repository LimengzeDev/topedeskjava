package io.netty.handler.codec.http2;

public final class Http2Flags {
   public static final short ACK = 1;
   public static final short END_HEADERS = 4;
   public static final short END_STREAM = 1;
   public static final short PADDED = 8;
   public static final short PRIORITY = 32;
   private short value;

   public Http2Flags() {
   }

   public Http2Flags(short var1) {
      this.value = var1;
   }

   public Http2Flags ack(boolean var1) {
      return this.setFlag(var1, (short)1);
   }

   public boolean ack() {
      return this.isFlagSet((short)1);
   }

   public Http2Flags endOfHeaders(boolean var1) {
      return this.setFlag(var1, (short)4);
   }

   public boolean endOfHeaders() {
      return this.isFlagSet((short)4);
   }

   public Http2Flags endOfStream(boolean var1) {
      return this.setFlag(var1, (short)1);
   }

   public boolean endOfStream() {
      return this.isFlagSet((short)1);
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         if (this.value != ((Http2Flags)var1).value) {
            var2 = false;
         }

         return var2;
      }
   }

   public int getNumPriorityBytes() {
      byte var1;
      if (this.priorityPresent()) {
         var1 = 5;
      } else {
         var1 = 0;
      }

      return var1;
   }

   public int getPaddingPresenceFieldLength() {
      return this.paddingPresent();
   }

   public int hashCode() {
      return 31 + this.value;
   }

   public boolean isFlagSet(short var1) {
      boolean var2;
      if ((var1 & this.value) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public Http2Flags paddingPresent(boolean var1) {
      return this.setFlag(var1, (short)8);
   }

   public boolean paddingPresent() {
      return this.isFlagSet((short)8);
   }

   public Http2Flags priorityPresent(boolean var1) {
      return this.setFlag(var1, (short)32);
   }

   public boolean priorityPresent() {
      return this.isFlagSet((short)32);
   }

   public Http2Flags setFlag(boolean var1, short var2) {
      if (var1) {
         this.value |= var2;
      } else {
         this.value = (short)(this.value & ~var2);
      }

      return this;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("value = ");
      var1.append(this.value);
      var1.append(" (");
      if (this.ack()) {
         var1.append("ACK,");
      }

      if (this.endOfHeaders()) {
         var1.append("END_OF_HEADERS,");
      }

      if (this.endOfStream()) {
         var1.append("END_OF_STREAM,");
      }

      if (this.priorityPresent()) {
         var1.append("PRIORITY_PRESENT,");
      }

      if (this.paddingPresent()) {
         var1.append("PADDING_PRESENT,");
      }

      var1.append(')');
      return var1.toString();
   }

   public short value() {
      return this.value;
   }
}
