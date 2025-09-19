package io.netty.handler.codec;

public class UnsupportedMessageTypeException extends CodecException {
   private static final long serialVersionUID = 2799598826487038726L;

   public UnsupportedMessageTypeException() {
   }

   public UnsupportedMessageTypeException(Object var1, Class<?>... var2) {
      String var3;
      if (var1 == null) {
         var3 = "null";
      } else {
         var3 = var1.getClass().getName();
      }

      super(message(var3, var2));
   }

   public UnsupportedMessageTypeException(String var1) {
      super(var1);
   }

   public UnsupportedMessageTypeException(String var1, Throwable var2) {
      super(var1, var2);
   }

   public UnsupportedMessageTypeException(Throwable var1) {
      super(var1);
   }

   private static String message(String var0, Class<?>... var1) {
      StringBuilder var4 = new StringBuilder(var0);
      if (var1 != null && var1.length > 0) {
         var4.append(" (expected: ");
         var4.append(var1[0].getName());

         for(int var2 = 1; var2 < var1.length; ++var2) {
            Class var3 = var1[var2];
            if (var3 == null) {
               break;
            }

            var4.append(", ");
            var4.append(var3.getName());
         }

         var4.append(')');
      }

      return var4.toString();
   }
}
