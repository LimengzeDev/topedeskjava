package io.netty.handler.codec.http2;

import io.netty.channel.ChannelId;

final class Http2StreamChannelId implements ChannelId {
   private static final long serialVersionUID = -6642338822166867585L;
   private final int id;
   private final ChannelId parentId;

   Http2StreamChannelId(ChannelId var1, int var2) {
      this.parentId = var1;
      this.id = var2;
   }

   public String asLongText() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.parentId.asLongText());
      var1.append('/');
      var1.append(this.id);
      return var1.toString();
   }

   public String asShortText() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.parentId.asShortText());
      var1.append('/');
      var1.append(this.id);
      return var1.toString();
   }

   public int compareTo(ChannelId var1) {
      if (var1 instanceof Http2StreamChannelId) {
         Http2StreamChannelId var4 = (Http2StreamChannelId)var1;
         int var3 = this.parentId.compareTo(var4.parentId);
         int var2 = var3;
         if (var3 == 0) {
            var2 = this.id - var4.id;
         }

         return var2;
      } else {
         return this.parentId.compareTo(var1);
      }
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof Http2StreamChannelId;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Http2StreamChannelId var4 = (Http2StreamChannelId)var1;
         var2 = var3;
         if (this.id == var4.id) {
            var2 = var3;
            if (this.parentId.equals(var4.parentId)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public int hashCode() {
      return this.id * 31 + this.parentId.hashCode();
   }

   public String toString() {
      return this.asShortText();
   }
}
