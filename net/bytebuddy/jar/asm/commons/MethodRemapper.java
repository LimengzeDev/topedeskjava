package net.bytebuddy.jar.asm.commons;

import net.bytebuddy.jar.asm.AnnotationVisitor;
import net.bytebuddy.jar.asm.Handle;
import net.bytebuddy.jar.asm.Label;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.TypePath;

public class MethodRemapper extends MethodVisitor {
   protected final Remapper remapper;

   protected MethodRemapper(int var1, MethodVisitor var2, Remapper var3) {
      super(var1, var2);
      this.remapper = var3;
   }

   public MethodRemapper(MethodVisitor var1, Remapper var2) {
      this(589824, var1, var2);
   }

   private Object[] remapFrameTypes(int var1, Object[] var2) {
      if (var2 == null) {
         return var2;
      } else {
         Object[] var4 = null;

         Object[] var5;
         for(int var3 = 0; var3 < var1; var4 = var5) {
            var5 = var4;
            if (var2[var3] instanceof String) {
               var5 = var4;
               if (var4 == null) {
                  var5 = new Object[var1];
                  System.arraycopy(var2, 0, var5, 0, var1);
               }

               var5[var3] = this.remapper.mapType((String)var2[var3]);
            }

            ++var3;
         }

         if (var4 != null) {
            var2 = var4;
         }

         return var2;
      }
   }

   protected AnnotationVisitor createAnnotationRemapper(String var1, AnnotationVisitor var2) {
      return (new AnnotationRemapper(this.api, var1, var2, this.remapper)).orDeprecatedValue(this.createAnnotationRemapper(var2));
   }

   @Deprecated
   protected AnnotationVisitor createAnnotationRemapper(AnnotationVisitor var1) {
      return new AnnotationRemapper(this.api, (String)null, var1, this.remapper);
   }

   public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
      AnnotationVisitor var3 = super.visitAnnotation(this.remapper.mapDesc(var1), var2);
      AnnotationVisitor var4;
      if (var3 == null) {
         var4 = var3;
      } else {
         var4 = this.createAnnotationRemapper(var1, var3);
      }

      return var4;
   }

   public AnnotationVisitor visitAnnotationDefault() {
      AnnotationVisitor var1 = super.visitAnnotationDefault();
      if (var1 != null) {
         var1 = this.createAnnotationRemapper((String)null, var1);
      }

      return var1;
   }

   public void visitFieldInsn(int var1, String var2, String var3, String var4) {
      super.visitFieldInsn(var1, this.remapper.mapType(var2), this.remapper.mapFieldName(var2, var3, var4), this.remapper.mapDesc(var4));
   }

   public void visitFrame(int var1, int var2, Object[] var3, int var4, Object[] var5) {
      super.visitFrame(var1, var2, this.remapFrameTypes(var2, var3), var4, this.remapFrameTypes(var4, var5));
   }

   public AnnotationVisitor visitInsnAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      AnnotationVisitor var5 = super.visitInsnAnnotation(var1, var2, this.remapper.mapDesc(var3), var4);
      if (var5 != null) {
         var5 = this.createAnnotationRemapper(var3, var5);
      }

      return var5;
   }

   public void visitInvokeDynamicInsn(String var1, String var2, Handle var3, Object... var4) {
      Object[] var6 = new Object[var4.length];

      for(int var5 = 0; var5 < var4.length; ++var5) {
         var6[var5] = this.remapper.mapValue(var4[var5]);
      }

      super.visitInvokeDynamicInsn(this.remapper.mapInvokeDynamicMethodName(var1, var2), this.remapper.mapMethodDesc(var2), (Handle)this.remapper.mapValue(var3), var6);
   }

   public void visitLdcInsn(Object var1) {
      super.visitLdcInsn(this.remapper.mapValue(var1));
   }

   public void visitLocalVariable(String var1, String var2, String var3, Label var4, Label var5, int var6) {
      super.visitLocalVariable(var1, this.remapper.mapDesc(var2), this.remapper.mapSignature(var3, true), var4, var5, var6);
   }

   public AnnotationVisitor visitLocalVariableAnnotation(int var1, TypePath var2, Label[] var3, Label[] var4, int[] var5, String var6, boolean var7) {
      AnnotationVisitor var8 = super.visitLocalVariableAnnotation(var1, var2, var3, var4, var5, this.remapper.mapDesc(var6), var7);
      if (var8 != null) {
         var8 = this.createAnnotationRemapper(var6, var8);
      }

      return var8;
   }

   public void visitMethodInsn(int var1, String var2, String var3, String var4, boolean var5) {
      if (this.api < 327680 && (var1 & 256) == 0) {
         super.visitMethodInsn(var1, var2, var3, var4, var5);
      } else {
         super.visitMethodInsn(var1, this.remapper.mapType(var2), this.remapper.mapMethodName(var2, var3, var4), this.remapper.mapMethodDesc(var4), var5);
      }
   }

   public void visitMultiANewArrayInsn(String var1, int var2) {
      super.visitMultiANewArrayInsn(this.remapper.mapDesc(var1), var2);
   }

   public AnnotationVisitor visitParameterAnnotation(int var1, String var2, boolean var3) {
      AnnotationVisitor var4 = super.visitParameterAnnotation(var1, this.remapper.mapDesc(var2), var3);
      AnnotationVisitor var5;
      if (var4 == null) {
         var5 = var4;
      } else {
         var5 = this.createAnnotationRemapper(var2, var4);
      }

      return var5;
   }

   public AnnotationVisitor visitTryCatchAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      AnnotationVisitor var5 = super.visitTryCatchAnnotation(var1, var2, this.remapper.mapDesc(var3), var4);
      if (var5 != null) {
         var5 = this.createAnnotationRemapper(var3, var5);
      }

      return var5;
   }

   public void visitTryCatchBlock(Label var1, Label var2, Label var3, String var4) {
      if (var4 == null) {
         var4 = null;
      } else {
         var4 = this.remapper.mapType(var4);
      }

      super.visitTryCatchBlock(var1, var2, var3, var4);
   }

   public AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      AnnotationVisitor var5 = super.visitTypeAnnotation(var1, var2, this.remapper.mapDesc(var3), var4);
      if (var5 != null) {
         var5 = this.createAnnotationRemapper(var3, var5);
      }

      return var5;
   }

   public void visitTypeInsn(int var1, String var2) {
      super.visitTypeInsn(var1, this.remapper.mapType(var2));
   }
}
