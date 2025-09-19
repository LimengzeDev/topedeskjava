package net.bytebuddy.jar.asm;

public abstract class ClassVisitor {
   protected final int api;
   protected ClassVisitor cv;

   protected ClassVisitor(int var1) {
      this(var1, (ClassVisitor)null);
   }

   protected ClassVisitor(int var1, ClassVisitor var2) {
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
         this.cv = var2;
      }
   }

   public ClassVisitor getDelegate() {
      return this.cv;
   }

   public void visit(int var1, int var2, String var3, String var4, String var5, String[] var6) {
      if (this.api < 524288 && (65536 & var2) != 0) {
         throw new UnsupportedOperationException("Records requires ASM8");
      } else {
         ClassVisitor var7 = this.cv;
         if (var7 != null) {
            var7.visit(var1, var2, var3, var4, var5, var6);
         }

      }
   }

   public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
      ClassVisitor var3 = this.cv;
      return var3 != null ? var3.visitAnnotation(var1, var2) : null;
   }

   public void visitAttribute(Attribute var1) {
      ClassVisitor var2 = this.cv;
      if (var2 != null) {
         var2.visitAttribute(var1);
      }

   }

   public void visitEnd() {
      ClassVisitor var1 = this.cv;
      if (var1 != null) {
         var1.visitEnd();
      }

   }

   public FieldVisitor visitField(int var1, String var2, String var3, String var4, Object var5) {
      ClassVisitor var6 = this.cv;
      return var6 != null ? var6.visitField(var1, var2, var3, var4, var5) : null;
   }

   public void visitInnerClass(String var1, String var2, String var3, int var4) {
      ClassVisitor var5 = this.cv;
      if (var5 != null) {
         var5.visitInnerClass(var1, var2, var3, var4);
      }

   }

   public MethodVisitor visitMethod(int var1, String var2, String var3, String var4, String[] var5) {
      ClassVisitor var6 = this.cv;
      return var6 != null ? var6.visitMethod(var1, var2, var3, var4, var5) : null;
   }

   public ModuleVisitor visitModule(String var1, int var2, String var3) {
      if (this.api >= 393216) {
         ClassVisitor var4 = this.cv;
         return var4 != null ? var4.visitModule(var1, var2, var3) : null;
      } else {
         throw new UnsupportedOperationException("Module requires ASM6");
      }
   }

   public void visitNestHost(String var1) {
      if (this.api >= 458752) {
         ClassVisitor var2 = this.cv;
         if (var2 != null) {
            var2.visitNestHost(var1);
         }

      } else {
         throw new UnsupportedOperationException("NestHost requires ASM7");
      }
   }

   public void visitNestMember(String var1) {
      if (this.api >= 458752) {
         ClassVisitor var2 = this.cv;
         if (var2 != null) {
            var2.visitNestMember(var1);
         }

      } else {
         throw new UnsupportedOperationException("NestMember requires ASM7");
      }
   }

   public void visitOuterClass(String var1, String var2, String var3) {
      ClassVisitor var4 = this.cv;
      if (var4 != null) {
         var4.visitOuterClass(var1, var2, var3);
      }

   }

   public void visitPermittedSubclass(String var1) {
      if (this.api >= 589824) {
         ClassVisitor var2 = this.cv;
         if (var2 != null) {
            var2.visitPermittedSubclass(var1);
         }

      } else {
         throw new UnsupportedOperationException("PermittedSubclasses requires ASM9");
      }
   }

   public RecordComponentVisitor visitRecordComponent(String var1, String var2, String var3) {
      if (this.api >= 524288) {
         ClassVisitor var4 = this.cv;
         return var4 != null ? var4.visitRecordComponent(var1, var2, var3) : null;
      } else {
         throw new UnsupportedOperationException("Record requires ASM8");
      }
   }

   public void visitSource(String var1, String var2) {
      ClassVisitor var3 = this.cv;
      if (var3 != null) {
         var3.visitSource(var1, var2);
      }

   }

   public AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      if (this.api >= 327680) {
         ClassVisitor var5 = this.cv;
         return var5 != null ? var5.visitTypeAnnotation(var1, var2, var3, var4) : null;
      } else {
         throw new UnsupportedOperationException("TypeAnnotation requires ASM5");
      }
   }
}
