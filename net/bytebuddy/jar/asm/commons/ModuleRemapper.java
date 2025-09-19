package net.bytebuddy.jar.asm.commons;

import net.bytebuddy.jar.asm.ModuleVisitor;

public class ModuleRemapper extends ModuleVisitor {
   protected final Remapper remapper;

   protected ModuleRemapper(int var1, ModuleVisitor var2, Remapper var3) {
      super(var1, var2);
      this.remapper = var3;
   }

   public ModuleRemapper(ModuleVisitor var1, Remapper var2) {
      this(589824, var1, var2);
   }

   public void visitExport(String var1, int var2, String... var3) {
      String[] var5;
      if (var3 != null) {
         String[] var6 = new String[var3.length];
         int var4 = 0;

         while(true) {
            var5 = var6;
            if (var4 >= var3.length) {
               break;
            }

            var6[var4] = this.remapper.mapModuleName(var3[var4]);
            ++var4;
         }
      } else {
         var5 = null;
      }

      super.visitExport(this.remapper.mapPackageName(var1), var2, var5);
   }

   public void visitMainClass(String var1) {
      super.visitMainClass(this.remapper.mapType(var1));
   }

   public void visitOpen(String var1, int var2, String... var3) {
      String[] var5;
      if (var3 != null) {
         String[] var6 = new String[var3.length];
         int var4 = 0;

         while(true) {
            var5 = var6;
            if (var4 >= var3.length) {
               break;
            }

            var6[var4] = this.remapper.mapModuleName(var3[var4]);
            ++var4;
         }
      } else {
         var5 = null;
      }

      super.visitOpen(this.remapper.mapPackageName(var1), var2, var5);
   }

   public void visitPackage(String var1) {
      super.visitPackage(this.remapper.mapPackageName(var1));
   }

   public void visitProvide(String var1, String... var2) {
      String[] var4 = new String[var2.length];

      for(int var3 = 0; var3 < var2.length; ++var3) {
         var4[var3] = this.remapper.mapType(var2[var3]);
      }

      super.visitProvide(this.remapper.mapType(var1), var4);
   }

   public void visitRequire(String var1, int var2, String var3) {
      super.visitRequire(this.remapper.mapModuleName(var1), var2, var3);
   }

   public void visitUse(String var1) {
      super.visitUse(this.remapper.mapType(var1));
   }
}
