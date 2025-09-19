package io.netty.handler.codec;

import io.netty.util.Signal;
import java.util.Objects;

public class DecoderResult {
   protected static final Signal SIGNAL_SUCCESS;
   protected static final Signal SIGNAL_UNFINISHED;
   public static final DecoderResult SUCCESS;
   public static final DecoderResult UNFINISHED;
   private final Throwable cause;

   static {
      Class var1 = DecoderResult.class;
      Signal var0 = Signal.valueOf(var1, "UNFINISHED");
      SIGNAL_UNFINISHED = var0;
      Signal var2 = Signal.valueOf(var1, "SUCCESS");
      SIGNAL_SUCCESS = var2;
      UNFINISHED = new DecoderResult(var0);
      SUCCESS = new DecoderResult(var2);
   }

   protected DecoderResult(Throwable var1) {
      Objects.requireNonNull(var1, "cause");
      this.cause = var1;
   }

   public static DecoderResult failure(Throwable var0) {
      Objects.requireNonNull(var0, "cause");
      return new DecoderResult(var0);
   }

   public Throwable cause() {
      return this.isFailure() ? this.cause : null;
   }

   public boolean isFailure() {
      Throwable var2 = this.cause;
      boolean var1;
      if (var2 != SIGNAL_SUCCESS && var2 != SIGNAL_UNFINISHED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isFinished() {
      boolean var1;
      if (this.cause != SIGNAL_UNFINISHED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isSuccess() {
      boolean var1;
      if (this.cause == SIGNAL_SUCCESS) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String toString() {
      if (this.isFinished()) {
         if (this.isSuccess()) {
            return "success";
         } else {
            String var1 = this.cause().toString();
            StringBuilder var2 = new StringBuilder(var1.length() + 17);
            var2.append("failure(");
            var2.append(var1);
            var2.append(')');
            return var2.toString();
         }
      } else {
         return "unfinished";
      }
   }
}
