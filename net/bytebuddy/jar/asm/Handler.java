package net.bytebuddy.jar.asm;

final class Handler {
   final int catchType;
   final String catchTypeDescriptor;
   final Label endPc;
   final Label handlerPc;
   Handler nextHandler;
   final Label startPc;

   Handler(Handler var1, Label var2, Label var3) {
      this(var2, var3, var1.handlerPc, var1.catchType, var1.catchTypeDescriptor);
      this.nextHandler = var1.nextHandler;
   }

   Handler(Label var1, Label var2, Label var3, int var4, String var5) {
      this.startPc = var1;
      this.endPc = var2;
      this.handlerPc = var3;
      this.catchType = var4;
      this.catchTypeDescriptor = var5;
   }

   static int getExceptionTableLength(Handler var0) {
      int var1;
      for(var1 = 0; var0 != null; var0 = var0.nextHandler) {
         ++var1;
      }

      return var1;
   }

   static int getExceptionTableSize(Handler var0) {
      return getExceptionTableLength(var0) * 8 + 2;
   }

   static void putExceptionTable(Handler var0, ByteVector var1) {
      var1.putShort(getExceptionTableLength(var0));

      while(var0 != null) {
         var1.putShort(var0.startPc.bytecodeOffset).putShort(var0.endPc.bytecodeOffset).putShort(var0.handlerPc.bytecodeOffset).putShort(var0.catchType);
         var0 = var0.nextHandler;
      }

   }

   static Handler removeRange(Handler var0, Label var1, Label var2) {
      if (var0 == null) {
         return null;
      } else {
         var0.nextHandler = removeRange(var0.nextHandler, var1, var2);
         int var5 = var0.startPc.bytecodeOffset;
         int var6 = var0.endPc.bytecodeOffset;
         int var4 = var1.bytecodeOffset;
         int var3;
         if (var2 == null) {
            var3 = Integer.MAX_VALUE;
         } else {
            var3 = var2.bytecodeOffset;
         }

         if (var4 < var6 && var3 > var5) {
            if (var4 <= var5) {
               return var3 >= var6 ? var0.nextHandler : new Handler(var0, var2, var0.endPc);
            } else if (var3 >= var6) {
               return new Handler(var0, var0.startPc, var1);
            } else {
               var0.nextHandler = new Handler(var0, var2, var0.endPc);
               return new Handler(var0, var0.startPc, var1);
            }
         } else {
            return var0;
         }
      }
   }
}
