package net.bytebuddy.asm;

import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.OpenedClassReader;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum TypeConstantAdjustment implements AsmVisitorWrapper {
   private static final TypeConstantAdjustment[] $VALUES;
   INSTANCE;

   static {
      TypeConstantAdjustment var0 = new TypeConstantAdjustment("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new TypeConstantAdjustment[]{var0};
   }

   public int mergeReader(int var1) {
      return var1;
   }

   public int mergeWriter(int var1) {
      return var1;
   }

   public ClassVisitor wrap(TypeDescription var1, ClassVisitor var2, Implementation.Context var3, TypePool var4, FieldList<FieldDescription.InDefinedShape> var5, MethodList<?> var6, int var7, int var8) {
      return new TypeConstantDissolvingClassVisitor(var2);
   }

   protected static class TypeConstantDissolvingClassVisitor extends ClassVisitor {
      private boolean supportsTypeConstants;

      protected TypeConstantDissolvingClassVisitor(ClassVisitor var1) {
         super(OpenedClassReader.ASM_API, var1);
      }

      public void visit(int var1, int var2, String var3, @MaybeNull String var4, @MaybeNull String var5, @MaybeNull String[] var6) {
         this.supportsTypeConstants = ClassFileVersion.ofMinorMajor(var1).isAtLeast(ClassFileVersion.JAVA_V5);
         super.visit(var1, var2, var3, var4, var5, var6);
      }

      @MaybeNull
      public MethodVisitor visitMethod(int var1, String var2, String var3, @MaybeNull String var4, @MaybeNull String[] var5) {
         MethodVisitor var7 = super.visitMethod(var1, var2, var3, var4, var5);
         Object var6 = var7;
         if (!this.supportsTypeConstants) {
            if (var7 == null) {
               var6 = var7;
            } else {
               var6 = new TypeConstantDissolvingMethodVisitor(var7);
            }
         }

         return (MethodVisitor)var6;
      }

      protected static class TypeConstantDissolvingMethodVisitor extends MethodVisitor {
         private static final String DESCRIPTOR = "(Ljava/lang/String;)Ljava/lang/Class;";
         private static final String FOR_NAME = "forName";
         private static final String JAVA_LANG_CLASS = "java/lang/Class";

         protected TypeConstantDissolvingMethodVisitor(MethodVisitor var1) {
            super(OpenedClassReader.ASM_API, var1);
         }

         public void visitLdcInsn(Object var1) {
            if (var1 instanceof Type) {
               Type var3 = (Type)var1;
               int var2 = var3.getSort();
               if (var2 == 9 || var2 == 10) {
                  super.visitLdcInsn(var3.getInternalName().replace('/', '.'));
                  super.visitMethodInsn(184, "java/lang/Class", "forName", "(Ljava/lang/String;)Ljava/lang/Class;", false);
                  return;
               }
            }

            super.visitLdcInsn(var1);
         }
      }
   }
}
