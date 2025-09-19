package io.netty.handler.ssl;

public final class SniCompletionEvent extends SslCompletionEvent {
   private final String hostname;

   SniCompletionEvent(String var1) {
      this.hostname = var1;
   }

   SniCompletionEvent(String var1, Throwable var2) {
      super(var2);
      this.hostname = var1;
   }

   SniCompletionEvent(Throwable var1) {
      this((String)null, var1);
   }

   public String hostname() {
      return this.hostname;
   }

   public String toString() {
      Throwable var1 = this.cause();
      String var4;
      if (var1 == null) {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.getClass().getSimpleName());
         var3.append("(SUCCESS='");
         var3.append(this.hostname);
         var3.append("'\")");
         var4 = var3.toString();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.getClass().getSimpleName());
         var2.append('(');
         var2.append(var1);
         var2.append(')');
         var4 = var2.toString();
      }

      return var4;
   }
}
