package io.netty.handler.codec.haproxy;

import io.netty.buffer.ByteBuf;
import java.util.Collections;
import java.util.List;

public final class HAProxySSLTLV extends HAProxyTLV {
   private final byte clientBitField;
   private final List<HAProxyTLV> tlvs;
   private final int verify;

   HAProxySSLTLV(int var1, byte var2, List<HAProxyTLV> var3, ByteBuf var4) {
      super(HAProxyTLV.Type.PP2_TYPE_SSL, (byte)32, var4);
      this.verify = var1;
      this.tlvs = Collections.unmodifiableList(var3);
      this.clientBitField = var2;
   }

   public List<HAProxyTLV> encapsulatedTLVs() {
      return this.tlvs;
   }

   public boolean isPP2ClientCertConn() {
      boolean var1;
      if ((this.clientBitField & 2) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isPP2ClientCertSess() {
      boolean var1;
      if ((this.clientBitField & 4) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isPP2ClientSSL() {
      byte var1 = this.clientBitField;
      boolean var2 = true;
      if ((var1 & 1) == 0) {
         var2 = false;
      }

      return var2;
   }

   public int verify() {
      return this.verify;
   }
}
