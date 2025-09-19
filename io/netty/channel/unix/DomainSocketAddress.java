package io.netty.channel.unix;

import java.io.File;
import java.net.SocketAddress;
import java.util.Objects;

public final class DomainSocketAddress extends SocketAddress {
   private static final long serialVersionUID = -6934618000832236893L;
   private final String socketPath;

   public DomainSocketAddress(File var1) {
      this(var1.getPath());
   }

   public DomainSocketAddress(String var1) {
      Objects.requireNonNull(var1, "socketPath");
      this.socketPath = var1;
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return !(var1 instanceof DomainSocketAddress) ? false : ((DomainSocketAddress)var1).socketPath.equals(this.socketPath);
      }
   }

   public int hashCode() {
      return this.socketPath.hashCode();
   }

   public String path() {
      return this.socketPath;
   }

   public String toString() {
      return this.path();
   }
}
