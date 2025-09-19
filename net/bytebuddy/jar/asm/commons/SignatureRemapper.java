package net.bytebuddy.jar.asm.commons;

import java.util.ArrayList;
import net.bytebuddy.jar.asm.signature.SignatureVisitor;

public class SignatureRemapper extends SignatureVisitor {
   private ArrayList<String> classNames;
   private final Remapper remapper;
   private final SignatureVisitor signatureVisitor;

   protected SignatureRemapper(int var1, SignatureVisitor var2, Remapper var3) {
      super(var1);
      this.classNames = new ArrayList();
      this.signatureVisitor = var2;
      this.remapper = var3;
   }

   public SignatureRemapper(SignatureVisitor var1, Remapper var2) {
      this(589824, var1, var2);
   }

   public SignatureVisitor visitArrayType() {
      this.signatureVisitor.visitArrayType();
      return this;
   }

   public void visitBaseType(char var1) {
      this.signatureVisitor.visitBaseType(var1);
   }

   public SignatureVisitor visitClassBound() {
      this.signatureVisitor.visitClassBound();
      return this;
   }

   public void visitClassType(String var1) {
      this.classNames.add(var1);
      this.signatureVisitor.visitClassType(this.remapper.mapType(var1));
   }

   public void visitEnd() {
      this.signatureVisitor.visitEnd();
      ArrayList var1 = this.classNames;
      var1.remove(var1.size() - 1);
   }

   public SignatureVisitor visitExceptionType() {
      this.signatureVisitor.visitExceptionType();
      return this;
   }

   public void visitFormalTypeParameter(String var1) {
      this.signatureVisitor.visitFormalTypeParameter(var1);
   }

   public void visitInnerClassType(String var1) {
      ArrayList var3 = this.classNames;
      String var5 = (String)var3.remove(var3.size() - 1);
      StringBuilder var4 = new StringBuilder();
      var4.append(var5);
      var4.append('$');
      var4.append(var1);
      var1 = var4.toString();
      this.classNames.add(var1);
      var4 = new StringBuilder();
      var4.append(this.remapper.mapType(var5));
      var4.append('$');
      var5 = var4.toString();
      var1 = this.remapper.mapType(var1);
      int var2;
      if (var1.startsWith(var5)) {
         var2 = var5.length();
      } else {
         var2 = var1.lastIndexOf(36) + 1;
      }

      this.signatureVisitor.visitInnerClassType(var1.substring(var2));
   }

   public SignatureVisitor visitInterface() {
      this.signatureVisitor.visitInterface();
      return this;
   }

   public SignatureVisitor visitInterfaceBound() {
      this.signatureVisitor.visitInterfaceBound();
      return this;
   }

   public SignatureVisitor visitParameterType() {
      this.signatureVisitor.visitParameterType();
      return this;
   }

   public SignatureVisitor visitReturnType() {
      this.signatureVisitor.visitReturnType();
      return this;
   }

   public SignatureVisitor visitSuperclass() {
      this.signatureVisitor.visitSuperclass();
      return this;
   }

   public SignatureVisitor visitTypeArgument(char var1) {
      this.signatureVisitor.visitTypeArgument(var1);
      return this;
   }

   public void visitTypeArgument() {
      this.signatureVisitor.visitTypeArgument();
   }

   public void visitTypeVariable(String var1) {
      this.signatureVisitor.visitTypeVariable(var1);
   }
}
