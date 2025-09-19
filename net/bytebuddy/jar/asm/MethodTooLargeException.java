package net.bytebuddy.jar.asm;

public final class MethodTooLargeException extends IndexOutOfBoundsException {
   private static final long serialVersionUID = 6807380416709738314L;
   private final String className;
   private final int codeSize;
   private final String descriptor;
   private final String methodName;

   public MethodTooLargeException(String var1, String var2, String var3, int var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append("Method too large: ");
      var5.append(var1);
      var5.append(".");
      var5.append(var2);
      var5.append(" ");
      var5.append(var3);
      super(var5.toString());
      this.className = var1;
      this.methodName = var2;
      this.descriptor = var3;
      this.codeSize = var4;
   }

   public String getClassName() {
      return this.className;
   }

   public int getCodeSize() {
      return this.codeSize;
   }

   public String getDescriptor() {
      return this.descriptor;
   }

   public String getMethodName() {
      return this.methodName;
   }
}
