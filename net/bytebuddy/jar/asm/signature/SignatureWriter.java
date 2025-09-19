package net.bytebuddy.jar.asm.signature;

public class SignatureWriter extends SignatureVisitor {
   private int argumentStack;
   private boolean hasFormals;
   private boolean hasParameters;
   private final StringBuilder stringBuilder;

   public SignatureWriter() {
      this(new StringBuilder());
   }

   private SignatureWriter(StringBuilder var1) {
      super(589824);
      this.argumentStack = 1;
      this.stringBuilder = var1;
   }

   private void endArguments() {
      if ((this.argumentStack & 1) == 1) {
         this.stringBuilder.append('>');
      }

      this.argumentStack >>>= 1;
   }

   private void endFormals() {
      if (this.hasFormals) {
         this.hasFormals = false;
         this.stringBuilder.append('>');
      }

   }

   public String toString() {
      return this.stringBuilder.toString();
   }

   public SignatureVisitor visitArrayType() {
      this.stringBuilder.append('[');
      return this;
   }

   public void visitBaseType(char var1) {
      this.stringBuilder.append(var1);
   }

   public SignatureVisitor visitClassBound() {
      return this;
   }

   public void visitClassType(String var1) {
      this.stringBuilder.append('L');
      this.stringBuilder.append(var1);
      this.argumentStack <<= 1;
   }

   public void visitEnd() {
      this.endArguments();
      this.stringBuilder.append(';');
   }

   public SignatureVisitor visitExceptionType() {
      this.stringBuilder.append('^');
      return this;
   }

   public void visitFormalTypeParameter(String var1) {
      if (!this.hasFormals) {
         this.hasFormals = true;
         this.stringBuilder.append('<');
      }

      this.stringBuilder.append(var1);
      this.stringBuilder.append(':');
   }

   public void visitInnerClassType(String var1) {
      this.endArguments();
      this.stringBuilder.append('.');
      this.stringBuilder.append(var1);
      this.argumentStack <<= 1;
   }

   public SignatureVisitor visitInterface() {
      return this;
   }

   public SignatureVisitor visitInterfaceBound() {
      this.stringBuilder.append(':');
      return this;
   }

   public SignatureVisitor visitParameterType() {
      this.endFormals();
      if (!this.hasParameters) {
         this.hasParameters = true;
         this.stringBuilder.append('(');
      }

      return this;
   }

   public SignatureVisitor visitReturnType() {
      this.endFormals();
      if (!this.hasParameters) {
         this.stringBuilder.append('(');
      }

      this.stringBuilder.append(')');
      return this;
   }

   public SignatureVisitor visitSuperclass() {
      this.endFormals();
      return this;
   }

   public SignatureVisitor visitTypeArgument(char var1) {
      int var2 = this.argumentStack;
      if ((var2 & 1) == 0) {
         this.argumentStack = var2 | 1;
         this.stringBuilder.append('<');
      }

      if (var1 != '=') {
         this.stringBuilder.append(var1);
      }

      SignatureWriter var3;
      if ((this.argumentStack & Integer.MIN_VALUE) == 0) {
         var3 = this;
      } else {
         var3 = new SignatureWriter(this.stringBuilder);
      }

      return var3;
   }

   public void visitTypeArgument() {
      int var1 = this.argumentStack;
      if ((var1 & 1) == 0) {
         this.argumentStack = var1 | 1;
         this.stringBuilder.append('<');
      }

      this.stringBuilder.append('*');
   }

   public void visitTypeVariable(String var1) {
      this.stringBuilder.append('T');
      this.stringBuilder.append(var1);
      this.stringBuilder.append(';');
   }
}
