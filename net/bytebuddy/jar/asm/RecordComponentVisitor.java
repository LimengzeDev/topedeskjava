package net.bytebuddy.jar.asm;

public abstract class RecordComponentVisitor {
   protected final int api;
   protected RecordComponentVisitor delegate;

   protected RecordComponentVisitor(int var1) {
      this(var1, (RecordComponentVisitor)null);
   }

   protected RecordComponentVisitor(int var1, RecordComponentVisitor var2) {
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
         this.delegate = var2;
      }
   }

   public RecordComponentVisitor getDelegate() {
      return this.delegate;
   }

   public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
      RecordComponentVisitor var3 = this.delegate;
      return var3 != null ? var3.visitAnnotation(var1, var2) : null;
   }

   public void visitAttribute(Attribute var1) {
      RecordComponentVisitor var2 = this.delegate;
      if (var2 != null) {
         var2.visitAttribute(var1);
      }

   }

   public void visitEnd() {
      RecordComponentVisitor var1 = this.delegate;
      if (var1 != null) {
         var1.visitEnd();
      }

   }

   public AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      RecordComponentVisitor var5 = this.delegate;
      return var5 != null ? var5.visitTypeAnnotation(var1, var2, var3, var4) : null;
   }
}
