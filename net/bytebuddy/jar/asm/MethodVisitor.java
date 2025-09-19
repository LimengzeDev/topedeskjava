package net.bytebuddy.jar.asm;

public abstract class MethodVisitor {
   private static final String REQUIRES_ASM5 = "This feature requires ASM5";
   protected final int api;
   protected MethodVisitor mv;

   protected MethodVisitor(int var1) {
      this(var1, (MethodVisitor)null);
   }

   protected MethodVisitor(int var1, MethodVisitor var2) {
      if (var1 != 589824 && var1 != 524288 && var1 != 458752 && var1 != 393216 && var1 != 327680 && var1 != 262144 && var1 != 17432576) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Unsupported api ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
      } else {
         if (var1 == 17432576) {
            Constants.checkAsmExperimental(this);
         }

         this.api = var1;
         this.mv = var2;
      }
   }

   public MethodVisitor getDelegate() {
      return this.mv;
   }

   public void visitAnnotableParameterCount(int var1, boolean var2) {
      MethodVisitor var3 = this.mv;
      if (var3 != null) {
         var3.visitAnnotableParameterCount(var1, var2);
      }

   }

   public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
      MethodVisitor var3 = this.mv;
      return var3 != null ? var3.visitAnnotation(var1, var2) : null;
   }

   public AnnotationVisitor visitAnnotationDefault() {
      MethodVisitor var1 = this.mv;
      return var1 != null ? var1.visitAnnotationDefault() : null;
   }

   public void visitAttribute(Attribute var1) {
      MethodVisitor var2 = this.mv;
      if (var2 != null) {
         var2.visitAttribute(var1);
      }

   }

   public void visitCode() {
      MethodVisitor var1 = this.mv;
      if (var1 != null) {
         var1.visitCode();
      }

   }

   public void visitEnd() {
      MethodVisitor var1 = this.mv;
      if (var1 != null) {
         var1.visitEnd();
      }

   }

   public void visitFieldInsn(int var1, String var2, String var3, String var4) {
      MethodVisitor var5 = this.mv;
      if (var5 != null) {
         var5.visitFieldInsn(var1, var2, var3, var4);
      }

   }

   public void visitFrame(int var1, int var2, Object[] var3, int var4, Object[] var5) {
      MethodVisitor var6 = this.mv;
      if (var6 != null) {
         var6.visitFrame(var1, var2, var3, var4, var5);
      }

   }

   public void visitIincInsn(int var1, int var2) {
      MethodVisitor var3 = this.mv;
      if (var3 != null) {
         var3.visitIincInsn(var1, var2);
      }

   }

   public void visitInsn(int var1) {
      MethodVisitor var2 = this.mv;
      if (var2 != null) {
         var2.visitInsn(var1);
      }

   }

   public AnnotationVisitor visitInsnAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      if (this.api >= 327680) {
         MethodVisitor var5 = this.mv;
         return var5 != null ? var5.visitInsnAnnotation(var1, var2, var3, var4) : null;
      } else {
         throw new UnsupportedOperationException("This feature requires ASM5");
      }
   }

   public void visitIntInsn(int var1, int var2) {
      MethodVisitor var3 = this.mv;
      if (var3 != null) {
         var3.visitIntInsn(var1, var2);
      }

   }

   public void visitInvokeDynamicInsn(String var1, String var2, Handle var3, Object... var4) {
      if (this.api >= 327680) {
         MethodVisitor var5 = this.mv;
         if (var5 != null) {
            var5.visitInvokeDynamicInsn(var1, var2, var3, var4);
         }

      } else {
         throw new UnsupportedOperationException("This feature requires ASM5");
      }
   }

   public void visitJumpInsn(int var1, Label var2) {
      MethodVisitor var3 = this.mv;
      if (var3 != null) {
         var3.visitJumpInsn(var1, var2);
      }

   }

   public void visitLabel(Label var1) {
      MethodVisitor var2 = this.mv;
      if (var2 != null) {
         var2.visitLabel(var1);
      }

   }

   public void visitLdcInsn(Object var1) {
      if (this.api < 327680 && (var1 instanceof Handle || var1 instanceof Type && ((Type)var1).getSort() == 11)) {
         throw new UnsupportedOperationException("This feature requires ASM5");
      } else if (this.api < 458752 && var1 instanceof ConstantDynamic) {
         throw new UnsupportedOperationException("This feature requires ASM7");
      } else {
         MethodVisitor var2 = this.mv;
         if (var2 != null) {
            var2.visitLdcInsn(var1);
         }

      }
   }

   public void visitLineNumber(int var1, Label var2) {
      MethodVisitor var3 = this.mv;
      if (var3 != null) {
         var3.visitLineNumber(var1, var2);
      }

   }

   public void visitLocalVariable(String var1, String var2, String var3, Label var4, Label var5, int var6) {
      MethodVisitor var7 = this.mv;
      if (var7 != null) {
         var7.visitLocalVariable(var1, var2, var3, var4, var5, var6);
      }

   }

   public AnnotationVisitor visitLocalVariableAnnotation(int var1, TypePath var2, Label[] var3, Label[] var4, int[] var5, String var6, boolean var7) {
      if (this.api >= 327680) {
         MethodVisitor var8 = this.mv;
         return var8 != null ? var8.visitLocalVariableAnnotation(var1, var2, var3, var4, var5, var6, var7) : null;
      } else {
         throw new UnsupportedOperationException("This feature requires ASM5");
      }
   }

   public void visitLookupSwitchInsn(Label var1, int[] var2, Label[] var3) {
      MethodVisitor var4 = this.mv;
      if (var4 != null) {
         var4.visitLookupSwitchInsn(var1, var2, var3);
      }

   }

   public void visitMaxs(int var1, int var2) {
      MethodVisitor var3 = this.mv;
      if (var3 != null) {
         var3.visitMaxs(var1, var2);
      }

   }

   @Deprecated
   public void visitMethodInsn(int var1, String var2, String var3, String var4) {
      short var5;
      if (this.api < 327680) {
         var5 = 256;
      } else {
         var5 = 0;
      }

      boolean var6;
      if (var1 == 185) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.visitMethodInsn(var1 | var5, var2, var3, var4, var6);
   }

   public void visitMethodInsn(int var1, String var2, String var3, String var4, boolean var5) {
      if (this.api < 327680 && (var1 & 256) == 0) {
         boolean var6;
         if (var1 == 185) {
            var6 = true;
         } else {
            var6 = false;
         }

         if (var5 == var6) {
            this.visitMethodInsn(var1, var2, var3, var4);
         } else {
            throw new UnsupportedOperationException("INVOKESPECIAL/STATIC on interfaces requires ASM5");
         }
      } else {
         MethodVisitor var7 = this.mv;
         if (var7 != null) {
            var7.visitMethodInsn(var1 & -257, var2, var3, var4, var5);
         }

      }
   }

   public void visitMultiANewArrayInsn(String var1, int var2) {
      MethodVisitor var3 = this.mv;
      if (var3 != null) {
         var3.visitMultiANewArrayInsn(var1, var2);
      }

   }

   public void visitParameter(String var1, int var2) {
      if (this.api >= 327680) {
         MethodVisitor var3 = this.mv;
         if (var3 != null) {
            var3.visitParameter(var1, var2);
         }

      } else {
         throw new UnsupportedOperationException("This feature requires ASM5");
      }
   }

   public AnnotationVisitor visitParameterAnnotation(int var1, String var2, boolean var3) {
      MethodVisitor var4 = this.mv;
      return var4 != null ? var4.visitParameterAnnotation(var1, var2, var3) : null;
   }

   public void visitTableSwitchInsn(int var1, int var2, Label var3, Label... var4) {
      MethodVisitor var5 = this.mv;
      if (var5 != null) {
         var5.visitTableSwitchInsn(var1, var2, var3, var4);
      }

   }

   public AnnotationVisitor visitTryCatchAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      if (this.api >= 327680) {
         MethodVisitor var5 = this.mv;
         return var5 != null ? var5.visitTryCatchAnnotation(var1, var2, var3, var4) : null;
      } else {
         throw new UnsupportedOperationException("This feature requires ASM5");
      }
   }

   public void visitTryCatchBlock(Label var1, Label var2, Label var3, String var4) {
      MethodVisitor var5 = this.mv;
      if (var5 != null) {
         var5.visitTryCatchBlock(var1, var2, var3, var4);
      }

   }

   public AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      if (this.api >= 327680) {
         MethodVisitor var5 = this.mv;
         return var5 != null ? var5.visitTypeAnnotation(var1, var2, var3, var4) : null;
      } else {
         throw new UnsupportedOperationException("This feature requires ASM5");
      }
   }

   public void visitTypeInsn(int var1, String var2) {
      MethodVisitor var3 = this.mv;
      if (var3 != null) {
         var3.visitTypeInsn(var1, var2);
      }

   }

   public void visitVarInsn(int var1, int var2) {
      MethodVisitor var3 = this.mv;
      if (var3 != null) {
         var3.visitVarInsn(var1, var2);
      }

   }
}
