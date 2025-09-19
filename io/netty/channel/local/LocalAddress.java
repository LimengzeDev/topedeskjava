package io.netty.channel.local;

import io.netty.channel.Channel;
import java.net.SocketAddress;
import java.util.Objects;

public final class LocalAddress extends SocketAddress implements Comparable<LocalAddress> {
   public static final LocalAddress ANY = new LocalAddress("ANY");
   private static final long serialVersionUID = 4644331421130916435L;
   private final String id;
   private final String strVal;

   LocalAddress(Channel var1) {
      StringBuilder var2 = new StringBuilder(16);
      var2.append("local:E");
      var2.append(Long.toHexString((long)var1.hashCode() & 4294967295L | 4294967296L));
      var2.setCharAt(7, ':');
      this.id = var2.substring(6);
      this.strVal = var2.toString();
   }

   public LocalAddress(String var1) {
      Objects.requireNonNull(var1, "id");
      String var2 = var1.trim().toLowerCase();
      if (!var2.isEmpty()) {
         this.id = var2;
         StringBuilder var3 = new StringBuilder();
         var3.append("local:");
         var3.append(var2);
         this.strVal = var3.toString();
      } else {
         throw new IllegalArgumentException("empty id");
      }
   }

   public int compareTo(LocalAddress var1) {
      return this.id.compareTo(var1.id);
   }

   public boolean equals(Object var1) {
      return !(var1 instanceof LocalAddress) ? false : this.id.equals(((LocalAddress)var1).id);
   }

   public int hashCode() {
      return this.id.hashCode();
   }

   public String id() {
      return this.id;
   }

   public String toString() {
      return this.strVal;
   }
}
