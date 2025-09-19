package io.netty.util;

public class IllegalReferenceCountException extends IllegalStateException {
   private static final long serialVersionUID = -2507492394288153468L;

   public IllegalReferenceCountException() {
   }

   public IllegalReferenceCountException(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("refCnt: ");
      var2.append(var1);
      this(var2.toString());
   }

   public IllegalReferenceCountException(int var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("refCnt: ");
      var3.append(var1);
      var3.append(", ");
      StringBuilder var4 = new StringBuilder;
      if (var2 > 0) {
         var4.<init>();
         var4.append("increment: ");
      } else {
         var4.<init>();
         var4.append("decrement: ");
         var2 = -var2;
      }

      var4.append(var2);
      var3.append(var4.toString());
      this(var3.toString());
   }

   public IllegalReferenceCountException(String var1) {
      super(var1);
   }

   public IllegalReferenceCountException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public IllegalReferenceCountException(Throwable var1) {
      super(var1);
   }
}
