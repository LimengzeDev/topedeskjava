package io.netty.handler.codec.spdy;

import java.util.Objects;

public class SpdyStreamStatus implements Comparable<SpdyStreamStatus> {
   public static final SpdyStreamStatus CANCEL = new SpdyStreamStatus(5, "CANCEL");
   public static final SpdyStreamStatus FLOW_CONTROL_ERROR = new SpdyStreamStatus(7, "FLOW_CONTROL_ERROR");
   public static final SpdyStreamStatus FRAME_TOO_LARGE = new SpdyStreamStatus(11, "FRAME_TOO_LARGE");
   public static final SpdyStreamStatus INTERNAL_ERROR = new SpdyStreamStatus(6, "INTERNAL_ERROR");
   public static final SpdyStreamStatus INVALID_CREDENTIALS = new SpdyStreamStatus(10, "INVALID_CREDENTIALS");
   public static final SpdyStreamStatus INVALID_STREAM = new SpdyStreamStatus(2, "INVALID_STREAM");
   public static final SpdyStreamStatus PROTOCOL_ERROR = new SpdyStreamStatus(1, "PROTOCOL_ERROR");
   public static final SpdyStreamStatus REFUSED_STREAM = new SpdyStreamStatus(3, "REFUSED_STREAM");
   public static final SpdyStreamStatus STREAM_ALREADY_CLOSED = new SpdyStreamStatus(9, "STREAM_ALREADY_CLOSED");
   public static final SpdyStreamStatus STREAM_IN_USE = new SpdyStreamStatus(8, "STREAM_IN_USE");
   public static final SpdyStreamStatus UNSUPPORTED_VERSION = new SpdyStreamStatus(4, "UNSUPPORTED_VERSION");
   private final int code;
   private final String statusPhrase;

   public SpdyStreamStatus(int var1, String var2) {
      if (var1 != 0) {
         Objects.requireNonNull(var2, "statusPhrase");
         this.code = var1;
         this.statusPhrase = var2;
      } else {
         throw new IllegalArgumentException("0 is not a valid status code for a RST_STREAM");
      }
   }

   public static SpdyStreamStatus valueOf(int var0) {
      if (var0 != 0) {
         switch (var0) {
            case 1:
               return PROTOCOL_ERROR;
            case 2:
               return INVALID_STREAM;
            case 3:
               return REFUSED_STREAM;
            case 4:
               return UNSUPPORTED_VERSION;
            case 5:
               return CANCEL;
            case 6:
               return INTERNAL_ERROR;
            case 7:
               return FLOW_CONTROL_ERROR;
            case 8:
               return STREAM_IN_USE;
            case 9:
               return STREAM_ALREADY_CLOSED;
            case 10:
               return INVALID_CREDENTIALS;
            case 11:
               return FRAME_TOO_LARGE;
            default:
               StringBuilder var1 = new StringBuilder();
               var1.append("UNKNOWN (");
               var1.append(var0);
               var1.append(')');
               return new SpdyStreamStatus(var0, var1.toString());
         }
      } else {
         throw new IllegalArgumentException("0 is not a valid status code for a RST_STREAM");
      }
   }

   public int code() {
      return this.code;
   }

   public int compareTo(SpdyStreamStatus var1) {
      return this.code() - var1.code();
   }

   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof SpdyStreamStatus;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         if (this.code() == ((SpdyStreamStatus)var1).code()) {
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
