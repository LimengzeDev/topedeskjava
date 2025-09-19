package io.netty.channel.unix;

import io.netty.util.internal.EmptyArrays;

public final class PeerCredentials {
   private final int[] gids;
   private final int pid;
   private final int uid;

   PeerCredentials(int var1, int var2, int... var3) {
      this.pid = var1;
      this.uid = var2;
      int[] var4 = var3;
      if (var3 == null) {
         var4 = EmptyArrays.EMPTY_INTS;
      }

      this.gids = var4;
   }

   public int[] gids() {
      return (int[])this.gids.clone();
   }

   public int pid() {
      return this.pid;
   }

   public String toString() {
      StringBuilder var3 = new StringBuilder(128);
      var3.append("UserCredentials[pid=");
      var3.append(this.pid);
      var3.append("; uid=");
      var3.append(this.uid);
      var3.append("; gids=[");
      int[] var2 = this.gids;
      if (var2.length > 0) {
         var3.append(var2[0]);

         for(int var1 = 1; var1 < this.gids.length; ++var1) {
            var3.append(", ");
            var3.append(this.gids[var1]);
         }
      }

      var3.append(']');
      return var3.toString();
   }

   public int uid() {
      return this.uid;
   }
}
