package net.bytebuddy.jar.asm;

final class FieldWriter extends FieldVisitor {
   private final int accessFlags;
   private int constantValueIndex;
   private final int descriptorIndex;
   private Attribute firstAttribute;
   private AnnotationWriter lastRuntimeInvisibleAnnotation;
   private AnnotationWriter lastRuntimeInvisibleTypeAnnotation;
   private AnnotationWriter lastRuntimeVisibleAnnotation;
   private AnnotationWriter lastRuntimeVisibleTypeAnnotation;
   private final int nameIndex;
   private int signatureIndex;
   private final SymbolTable symbolTable;

   FieldWriter(SymbolTable var1, int var2, String var3, String var4, String var5, Object var6) {
      super(589824);
      this.symbolTable = var1;
      this.accessFlags = var2;
      this.nameIndex = var1.addConstantUtf8(var3);
      this.descriptorIndex = var1.addConstantUtf8(var4);
      if (var5 != null) {
         this.signatureIndex = var1.addConstantUtf8(var5);
      }

      if (var6 != null) {
         this.constantValueIndex = var1.addConstant(var6).index;
      }

   }

   final void collectAttributePrototypes(Attribute.Set var1) {
      var1.addAttributes(this.firstAttribute);
   }

   int computeFieldInfoSize() {
      int var1;
      if (this.constantValueIndex != 0) {
         this.symbolTable.addConstantUtf8("ConstantValue");
         var1 = 16;
      } else {
         var1 = 8;
      }

      int var2 = var1 + Attribute.computeAttributesSize(this.symbolTable, this.accessFlags, this.signatureIndex) + AnnotationWriter.computeAnnotationsSize(this.lastRuntimeVisibleAnnotation, this.lastRuntimeInvisibleAnnotation, this.lastRuntimeVisibleTypeAnnotation, this.lastRuntimeInvisibleTypeAnnotation);
      Attribute var3 = this.firstAttribute;
      var1 = var2;
      if (var3 != null) {
         var1 = var2 + var3.computeAttributesSize(this.symbolTable);
      }

      return var1;
   }

   void putFieldInfo(ByteVector var1) {
      int var2 = this.symbolTable.getMajorVersion();
      int var3 = 0;
      boolean var4;
      if (var2 < 49) {
         var4 = true;
      } else {
         var4 = false;
      }

      short var7;
      if (var4) {
         var7 = 4096;
      } else {
         var7 = 0;
      }

      var1.putShort(~var7 & this.accessFlags).putShort(this.nameIndex).putShort(this.descriptorIndex);
      if (this.constantValueIndex != 0) {
         var3 = 1;
      }

      int var5 = this.accessFlags;
      var2 = var3;
      if ((var5 & 4096) != 0) {
         var2 = var3;
         if (var4) {
            var2 = var3 + 1;
         }
      }

      var3 = var2;
      if (this.signatureIndex != 0) {
         var3 = var2 + 1;
      }

      var2 = var3;
      if ((131072 & var5) != 0) {
         var2 = var3 + 1;
      }

      var3 = var2;
      if (this.lastRuntimeVisibleAnnotation != null) {
         var3 = var2 + 1;
      }

      int var8 = var3;
      if (this.lastRuntimeInvisibleAnnotation != null) {
         var8 = var3 + 1;
      }

      var2 = var8;
      if (this.lastRuntimeVisibleTypeAnnotation != null) {
         var2 = var8 + 1;
      }

      var3 = var2;
      if (this.lastRuntimeInvisibleTypeAnnotation != null) {
         var3 = var2 + 1;
      }

      Attribute var6 = this.firstAttribute;
      var2 = var3;
      if (var6 != null) {
         var2 = var3 + var6.getAttributeCount();
      }

      var1.putShort(var2);
      if (this.constantValueIndex != 0) {
         var1.putShort(this.symbolTable.addConstantUtf8("ConstantValue")).putInt(2).putShort(this.constantValueIndex);
      }

      Attribute.putAttributes(this.symbolTable, this.accessFlags, this.signatureIndex, var1);
      AnnotationWriter.putAnnotations(this.symbolTable, this.lastRuntimeVisibleAnnotation, this.lastRuntimeInvisibleAnnotation, this.lastRuntimeVisibleTypeAnnotation, this.lastRuntimeInvisibleTypeAnnotation, var1);
      var6 = this.firstAttribute;
      if (var6 != null) {
         var6.putAttributes(this.symbolTable, var1);
      }

   }

   public AnnotationVisitor visitAnnotation(String var1, boolean var2) {
      AnnotationWriter var3;
      if (var2) {
         var3 = AnnotationWriter.create(this.symbolTable, var1, this.lastRuntimeVisibleAnnotation);
         this.lastRuntimeVisibleAnnotation = var3;
         return var3;
      } else {
         var3 = AnnotationWriter.create(this.symbolTable, var1, this.lastRuntimeInvisibleAnnotation);
         this.lastRuntimeInvisibleAnnotation = var3;
         return var3;
      }
   }

   public void visitAttribute(Attribute var1) {
      var1.nextAttribute = this.firstAttribute;
      this.firstAttribute = var1;
   }

   public void visitEnd() {
   }

   public AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      AnnotationWriter var5;
      if (var4) {
         var5 = AnnotationWriter.create(this.symbolTable, var1, var2, var3, this.lastRuntimeVisibleTypeAnnotation);
         this.lastRuntimeVisibleTypeAnnotation = var5;
         return var5;
      } else {
         var5 = AnnotationWriter.create(this.symbolTable, var1, var2, var3, this.lastRuntimeInvisibleTypeAnnotation);
         this.lastRuntimeInvisibleTypeAnnotation = var5;
         return var5;
      }
   }
}
