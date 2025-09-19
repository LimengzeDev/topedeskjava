package net.bytebuddy.utility.visitor;

import net.bytebuddy.jar.asm.Handle;
import net.bytebuddy.jar.asm.Label;
import net.bytebuddy.jar.asm.MethodVisitor;

public abstract class ExceptionTableSensitiveMethodVisitor extends MethodVisitor {
   private boolean trigger = true;

   protected ExceptionTableSensitiveMethodVisitor(int var1, MethodVisitor var2) {
      super(var1, var2);
   }

   private void considerEndOfExceptionTable() {
      if (this.trigger) {
         this.trigger = false;
         this.onAfterExceptionTable();
      }

   }

   protected abstract void onAfterExceptionTable();

   protected void onVisitFieldInsn(int var1, String var2, String var3, String var4) {
      super.visitFieldInsn(var1, var2, var3, var4);
   }

   protected void onVisitFrame(int var1, int var2, Object[] var3, int var4, Object[] var5) {
      super.visitFrame(var1, var2, var3, var4, var5);
   }

   protected void onVisitIincInsn(int var1, int var2) {
      super.visitIincInsn(var1, var2);
   }

   protected void onVisitInsn(int var1) {
      super.visitInsn(var1);
   }

   protected void onVisitIntInsn(int var1, int var2) {
      super.visitIntInsn(var1, var2);
   }

   protected void onVisitInvokeDynamicInsn(String var1, String var2, Handle var3, Object... var4) {
      super.visitInvokeDynamicInsn(var1, var2, var3, var4);
   }

   protected void onVisitJumpInsn(int var1, Label var2) {
      super.visitJumpInsn(var1, var2);
   }

   protected void onVisitLabel(Label var1) {
      super.visitLabel(var1);
   }

   protected void onVisitLdcInsn(Object var1) {
      super.visitLdcInsn(var1);
   }

   protected void onVisitLookupSwitchInsn(Label var1, int[] var2, Label[] var3) {
      super.visitLookupSwitchInsn(var1, var2, var3);
   }

   @Deprecated
   protected void onVisitMethodInsn(int var1, String var2, String var3, String var4) {
      super.visitMethodInsn(var1, var2, var3, var4);
   }

   protected void onVisitMethodInsn(int var1, String var2, String var3, String var4, boolean var5) {
      super.visitMethodInsn(var1, var2, var3, var4, var5);
   }

   protected void onVisitMultiANewArrayInsn(String var1, int var2) {
      super.visitMultiANewArrayInsn(var1, var2);
   }

   protected void onVisitTableSwitchInsn(int var1, int var2, Label var3, Label... var4) {
      super.visitTableSwitchInsn(var1, var2, var3, var4);
   }

   protected void onVisitTypeInsn(int var1, String var2) {
      super.visitTypeInsn(var1, var2);
   }

   protected void onVisitVarInsn(int var1, int var2) {
      super.visitVarInsn(var1, var2);
   }

   public final void visitFieldInsn(int var1, String var2, String var3, String var4) {
      this.considerEndOfExceptionTable();
      this.onVisitFieldInsn(var1, var2, var3, var4);
   }

   public final void visitFrame(int var1, int var2, Object[] var3, int var4, Object[] var5) {
      this.considerEndOfExceptionTable();
      this.onVisitFrame(var1, var2, var3, var4, var5);
   }

   public final void visitIincInsn(int var1, int var2) {
      this.considerEndOfExceptionTable();
      this.onVisitIincInsn(var1, var2);
   }

   public final void visitInsn(int var1) {
      this.considerEndOfExceptionTable();
      this.onVisitInsn(var1);
   }

   public final void visitIntInsn(int var1, int var2) {
      this.considerEndOfExceptionTable();
      this.onVisitIntInsn(var1, var2);
   }

   public final void visitInvokeDynamicInsn(String var1, String var2, Handle var3, Object... var4) {
      this.considerEndOfExceptionTable();
      this.onVisitInvokeDynamicInsn(var1, var2, var3, var4);
   }

   public final void visitJumpInsn(int var1, Label var2) {
      this.considerEndOfExceptionTable();
      this.onVisitJumpInsn(var1, var2);
   }

   public final void visitLabel(Label var1) {
      this.considerEndOfExceptionTable();
      this.onVisitLabel(var1);
   }

   public final void visitLdcInsn(Object var1) {
      this.considerEndOfExceptionTable();
      this.onVisitLdcInsn(var1);
   }

   public final void visitLookupSwitchInsn(Label var1, int[] var2, Label[] var3) {
      this.considerEndOfExceptionTable();
      this.onVisitLookupSwitchInsn(var1, var2, var3);
   }

   public final void visitMethodInsn(int var1, String var2, String var3, String var4) {
      this.considerEndOfExceptionTable();
      this.onVisitMethodInsn(var1, var2, var3, var4);
   }

   public final void visitMethodInsn(int var1, String var2, String var3, String var4, boolean var5) {
      this.considerEndOfExceptionTable();
      this.onVisitMethodInsn(var1, var2, var3, var4, var5);
   }

   public final void visitMultiANewArrayInsn(String var1, int var2) {
      this.considerEndOfExceptionTable();
      this.onVisitMultiANewArrayInsn(var1, var2);
   }

   public final void visitTableSwitchInsn(int var1, int var2, Label var3, Label... var4) {
      this.considerEndOfExceptionTable();
      this.onVisitTableSwitchInsn(var1, var2, var3, var4);
   }

   public final void visitTypeInsn(int var1, String var2) {
      this.considerEndOfExceptionTable();
      this.onVisitTypeInsn(var1, var2);
   }

   public final void visitVarInsn(int var1, int var2) {
      this.considerEndOfExceptionTable();
      this.onVisitVarInsn(var1, var2);
   }
}
