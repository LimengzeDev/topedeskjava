package net.bytebuddy.jar.asm;

public abstract class AnnotationVisitor {
   protected final int api;
   protected AnnotationVisitor av;

   protected AnnotationVisitor(int var1) {
      this(var1, (AnnotationVisitor)null);
   }

   protected AnnotationVisitor(int var1, AnnotationVisitor var2) {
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
         this.av = var2;
      }
   }

   public AnnotationVisitor getDelegate() {
      return this.av;
   }

   public void visit(String var1, Object var2) {
      AnnotationVisitor var3 = this.av;
      if (var3 != null) {
         var3.visit(var1, var2);
      }

   }

   public AnnotationVisitor visitAnnotation(String var1, String var2) {
      AnnotationVisitor var3 = this.av;
      return var3 != null ? var3.visitAnnotation(var1, var2) : null;
   }

   public AnnotationVisitor visitArray(String var1) {
      AnnotationVisitor var2 = this.av;
      return var2 != null ? var2.visitArray(var1) : null;
   }

   public void visitEnd() {
      AnnotationVisitor var1 = this.av;
      if (var1 != null) {
         var1.visitEnd();
      }

   }

   public void visitEnum(String var1, String var2, String var3) {
      AnnotationVisitor var4 = this.av;
      if (var4 != null) {
         var4.visitEnum(var1, var2, var3);
      }

   }
}
