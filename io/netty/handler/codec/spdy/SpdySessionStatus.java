package io.netty.handler.codec.spdy;

import java.util.Objects;

public class SpdySessionStatus implements Comparable<SpdySessionStatus> {
   public static final SpdySessionStatus INTERNAL_ERROR = new SpdySessionStatus(2, "INTERNAL_ERROR");
   public static final SpdySessionStatus OK = new SpdySessionStatus(0, "OK");
   public static final SpdySessionStatus PROTOCOL_ERROR = new SpdySessionStatus(1, "PROTOCOL_ERROR");
   private final int code;
   private final String statusPhrase;

   public SpdySessionStatus(int var1, String var2) {
      Objects.requireNonNull(var2, "statusPhrase");
      this.code = var1;
      this.statusPhrase = var2;
   }

   public static SpdySessionStatus valueOf(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               StringBuilder var1 = new StringBuilder();
               var1.append("UNKNOWN (");
               var1.append(var0);
               var1.append(')');
               return new SpdySessionStatus(var0, var1.toString());
            } else {
               return INTERNAL_ERROR;
            }
         } else {
            return PROTOCOL_ERROR;
         }
      } else {
         return OK;
      }
   }

   public int code() {
      return this.code;
   }

   public int compareTo(SpdySessionStatus var1) {
      return this.code() - var1.code();
   }

   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof SpdySessionStatus;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if (this.code() == ((SpdySessionStatus)var1).code()) {
            var2 = true;
         }

         return var2;
      }
   }

   public int hashCode() {
      return this.code();
   }

   public String statusPhrase() {
      return this.statusPhrase;
   }

   public String toString() {
      return this.statusPhrase();
   }
}
