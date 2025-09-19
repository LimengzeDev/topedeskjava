package net.bytebuddy.jar.asm;

public abstract class ModuleVisitor {
   protected final int api;
   protected ModuleVisitor mv;

   protected ModuleVisitor(int var1) {
      this(var1, (ModuleVisitor)null);
   }

   protected ModuleVisitor(int var1, ModuleVisitor var2) {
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

   public ModuleVisitor getDelegate() {
      return this.mv;
   }

   public void visitEnd() {
      ModuleVisitor var1 = this.mv;
      if (var1 != null) {
         var1.visitEnd();
      }

   }

   public void visitExport(String var1, int var2, String... var3) {
      ModuleVisitor var4 = this.mv;
      if (var4 != null) {
         var4.visitExport(var1, var2, var3);
      }

   }

   public void visitMainClass(String var1) {
      ModuleVisitor var2 = this.mv;
      if (var2 != null) {
         var2.visitMainClass(var1);
      }

   }

   public void visitOpen(String var1, int var2, String... var3) {
      ModuleVisitor var4 = this.mv;
      if (var4 != null) {
         var4.visitOpen(var1, var2, var3);
      }

   }

   public void visitPackage(String var1) {
      ModuleVisitor var2 = this.mv;
      if (var2 != null) {
         var2.visitPackage(var1);
      }

   }

   public void visitProvide(String var1, String... var2) {
      ModuleVisitor var3 = this.mv;
      if (var3 != null) {
         var3.visitProvide(var1, var2);
      }

   }

   public void visitRequire(String var1, int var2, String var3) {
      ModuleVisitor var4 = this.mv;
      if (var4 != null) {
         var4.visitRequire(var1, var2, var3);
      }

   }

   public void visitUse(String var1) {
      ModuleVisitor var2 = this.mv;
      if (var2 != null) {
         var2.visitUse(var1);
      }

   }
}
