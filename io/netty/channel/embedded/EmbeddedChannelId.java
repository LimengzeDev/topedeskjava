package io.netty.channel.embedded;

import io.netty.channel.ChannelId;

final class EmbeddedChannelId implements ChannelId {
   static final ChannelId INSTANCE = new EmbeddedChannelId();
   private static final long serialVersionUID = -251711922203466130L;

   private EmbeddedChannelId() {
   }

   public String asLongText() {
      return this.toString();
   }

   public String asShortText() {
      return this.toString();
   }

   public int compareTo(ChannelId var1) {
      return var1 instanceof EmbeddedChannelId ? 0 : this.asLongText().compareTo(var1.asLongText());
   }

   public boolean equals(Object var1) {
      return var1 instanceof EmbeddedChannelId;
   }

   public int hashCode() {
      return 0;
   }

   public String toString() {
      return "embedded";
   }
}
