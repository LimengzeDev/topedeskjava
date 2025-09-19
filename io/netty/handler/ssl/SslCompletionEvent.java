package io.netty.handler.ssl;

import io.netty.util.internal.ObjectUtil;

public abstract class SslCompletionEvent {
   private final Throwable cause;

   SslCompletionEvent() {
      this.cause = null;
   }

   SslCompletionEvent(Throwable var1) {
      this.cause = (Throwable)ObjectUtil.checkNotNull(var1, "cause");
   }

   public final Throwable cause() {
      return this.cause;
   }

   public final boolean isSuccess() {
      boolean var1;
      if (this.cause == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String toString() {
      Throwable var2 = this.cause();
      StringBuilder var1;
      String var3;
      if (var2 == null) {
         var1 = new StringBuilder();
         var1.append(this.getClass().getSimpleName());
         var1.append("(SUCCESS)");
         var3 = var1.toString();
      } else {
         var1 = new StringBuilder();
         var1.append(this.getClass().getSimpleName());
         var1.append('(');
         var1.append(var2);
         var1.append(')');
         var3 = var1.toString();
      }

      return var3;
   }
}
