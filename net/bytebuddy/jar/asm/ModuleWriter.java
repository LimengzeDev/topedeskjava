package net.bytebuddy.jar.asm;

final class ModuleWriter extends ModuleVisitor {
   private final ByteVector exports;
   private int exportsCount;
   private int mainClassIndex;
   private final int moduleFlags;
   private final int moduleNameIndex;
   private final int moduleVersionIndex;
   private final ByteVector opens;
   private int opensCount;
   private int packageCount;
   private final ByteVector packageIndex;
   private final ByteVector provides;
   private int providesCount;
   private final ByteVector requires;
   private int requiresCount;
   private final SymbolTable symbolTable;
   private int usesCount;
   private final ByteVector usesIndex;

   ModuleWriter(SymbolTable var1, int var2, int var3, int var4) {
      super(589824);
      this.symbolTable = var1;
      this.moduleNameIndex = var2;
      this.moduleFlags = var3;
      this.moduleVersionIndex = var4;
      this.requires = new ByteVector();
      this.exports = new ByteVector();
      this.opens = new ByteVector();
      this.usesIndex = new ByteVector();
      this.provides = new ByteVector();
      this.packageIndex = new ByteVector();
   }

   int computeAttributesSize() {
      this.symbolTable.addConstantUtf8("Module");
      int var2 = this.requires.length + 22 + this.exports.length + this.opens.length + this.usesIndex.length + this.provides.length;
      int var1 = var2;
      if (this.packageCount > 0) {
         this.symbolTable.addConstantUtf8("ModulePackages");
         var1 = var2 + this.packageIndex.length + 8;
      }

      var2 = var1;
      if (this.mainClassIndex > 0) {
         this.symbolTable.addConstantUtf8("ModuleMainClass");
         var2 = var1 + 8;
      }

      return var2;
   }

   int getAttributeCount() {
      int var1 = this.packageCount;
      byte var2 = 0;
      byte var3;
      if (var1 > 0) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      if (this.mainClassIndex > 0) {
         var2 = 1;
      }

      return var3 + 1 + var2;
   }

   void putAttributes(ByteVector var1) {
      int var2 = this.requires.length;
      int var6 = this.exports.length;
      int var3 = this.opens.length;
      int var4 = this.usesIndex.length;
      int var5 = this.provides.length;
      var1.putShort(this.symbolTable.addConstantUtf8("Module")).putInt(var2 + 16 + var6 + var3 + var4 + var5).putShort(this.moduleNameIndex).putShort(this.moduleFlags).putShort(this.moduleVersionIndex).putShort(this.requiresCount).putByteArray(this.requires.data, 0, this.requires.length).putShort(this.exportsCount).putByteArray(this.exports.data, 0, this.exports.length).putShort(this.opensCount).putByteArray(this.opens.data, 0, this.opens.length).putShort(this.usesCount).putByteArray(this.usesIndex.data, 0, this.usesIndex.length).putShort(this.providesCount).putByteArray(this.provides.data, 0, this.provides.length);
      if (this.packageCount > 0) {
         var1.putShort(this.symbolTable.addConstantUtf8("ModulePackages")).putInt(this.packageIndex.length + 2).putShort(this.packageCount).putByteArray(this.packageIndex.data, 0, this.packageIndex.length);
      }

      if (this.mainClassIndex > 0) {
         var1.putShort(this.symbolTable.addConstantUtf8("ModuleMainClass")).putInt(2).putShort(this.mainClassIndex);
      }

   }

   public void visitEnd() {
   }

   public void visitExport(String var1, int var2, String... var3) {
      this.exports.putShort(this.symbolTable.addConstantPackage(var1).index).putShort(var2);
      var2 = 0;
      if (var3 == null) {
         this.exports.putShort(0);
      } else {
         this.exports.putShort(var3.length);

         for(int var4 = var3.length; var2 < var4; ++var2) {
            var1 = var3[var2];
            this.exports.putShort(this.symbolTable.addConstantModule(var1).index);
         }
      }

      ++this.exportsCount;
   }

   public void visitMainClass(String var1) {
      this.mainClassIndex = this.symbolTable.addConstantClass(var1).index;
   }

   public void visitOpen(String var1, int var2, String... var3) {
      this.opens.putShort(this.symbolTable.addConstantPackage(var1).index).putShort(var2);
      var2 = 0;
      if (var3 == null) {
         this.opens.putShort(0);
      } else {
         this.opens.putShort(var3.length);

         for(int var4 = var3.length; var2 < var4; ++var2) {
            var1 = var3[var2];
            this.opens.putShort(this.symbolTable.addConstantModule(var1).index);
         }
      }

      ++this.opensCount;
   }

   public void visitPackage(String var1) {
      this.packageIndex.putShort(this.symbolTable.addConstantPackage(var1).index);
      ++this.packageCount;
   }

   public void visitProvide(String var1, String... var2) {
      this.provides.putShort(this.symbolTable.addConstantClass(var1).index);
      this.provides.putShort(var2.length);
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         var1 = var2[var3];
         this.provides.putShort(this.symbolTable.addConstantClass(var1).index);
      }

      ++this.providesCount;
   }

   public void visitRequire(String var1, int var2, String var3) {
      ByteVector var4 = this.requires.putShort(this.symbolTable.addConstantModule(var1).index).putShort(var2);
      if (var3 == null) {
         var2 = 0;
      } else {
         var2 = this.symbolTable.addConstantUtf8(var3);
      }

      var4.putShort(var2);
      ++this.requiresCount;
   }

   public void visitUse(String var1) {
      this.usesIndex.putShort(this.symbolTable.addConstantClass(var1).index);
      ++this.usesCount;
   }
}
