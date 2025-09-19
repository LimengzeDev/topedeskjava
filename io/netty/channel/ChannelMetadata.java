package io.netty.channel;

public final class ChannelMetadata {
   private final int defaultMaxMessagesPerRead;
   private final boolean hasDisconnect;

   public ChannelMetadata(boolean var1) {
      this(var1, 1);
   }

   public ChannelMetadata(boolean var1, int var2) {
      if (var2 > 0) {
         this.hasDisconnect = var1;
         this.defaultMaxMessagesPerRead = var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("defaultMaxMessagesPerRead: ");
         var3.append(var2);
         var3.append(" (expected > 0)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public int defaultMaxMessagesPerRead() {
      return this.defaultMaxMessagesPerRead;
   }

   public boolean hasDisconnect() {
      return this.hasDisconnect;
   }
}
