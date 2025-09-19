package net.bytebuddy.jar.asm;

public abstract class FieldVisitor {
   protected final int api;
   protected FieldVisitor fv;

   protected FieldVisitor(int var1) {
      this(var1, (FieldVisitor)null);
   }

   protected FieldVisitor(int var1, FieldVisitor var2) {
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
         this.fv = var2;
      }
   }

   public FieldVisitor getDelegate() {
      return this.fv;
   }

   public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
      FieldVisitor var3 = this.fv;
      return var3 != null ? var3.visitAnnotation(var1, var2) : null;
   }

   public void visitAttribute(Attribute var1) {
      FieldVisitor var2 = this.fv;
      if (var2 != null) {
         var2.visitAttribute(var1);
      }

   }

   public void visitEnd() {
      FieldVisitor var1 = this.fv;
      if (var1 != null) {
         var1.visitEnd();
      }

   }

   public AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      if (this.api >= 327680) {
         FieldVisitor var5 = this.fv;
         return var5 != null ? var5.visitTypeAnnotation(var1, var2, var3, var4) : null;
      } else {
         throw new UnsupportedOperationException("This feature requires ASM5");
      }
   }
}
