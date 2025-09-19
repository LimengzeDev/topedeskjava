package net.bytebuddy.jar.asm;

final class RecordComponentWriter extends RecordComponentVisitor {
   private final int descriptorIndex;
   private Attribute firstAttribute;
   private AnnotationWriter lastRuntimeInvisibleAnnotation;
   private AnnotationWriter lastRuntimeInvisibleTypeAnnotation;
   private AnnotationWriter lastRuntimeVisibleAnnotation;
   private AnnotationWriter lastRuntimeVisibleTypeAnnotation;
   private final int nameIndex;
   private int signatureIndex;
   private final SymbolTable symbolTable;

   RecordComponentWriter(SymbolTable var1, String var2, String var3, String var4) {
      super(589824);
      this.symbolTable = var1;
      this.nameIndex = var1.addConstantUtf8(var2);
      this.descriptorIndex = var1.addConstantUtf8(var3);
      if (var4 != null) {
         this.signatureIndex = var1.addConstantUtf8(var4);
      }

   }

   final void collectAttributePrototypes(Attribute.Set var1) {
      var1.addAttributes(this.firstAttribute);
   }

   int computeRecordComponentInfoSize() {
      int var2 = Attribute.computeAttributesSize(this.symbolTable, 0, this.signatureIndex) + 6 + AnnotationWriter.computeAnnotationsSize(this.lastRuntimeVisibleAnnotation, this.lastRuntimeInvisibleAnnotation, this.lastRuntimeVisibleTypeAnnotation, this.lastRuntimeInvisibleTypeAnnotation);
      Attribute var3 = this.firstAttribute;
      int var1 = var2;
      if (var3 != null) {
         var1 = var2 + var3.computeAttributesSize(this.symbolTable);
      }

      return var1;
   }

   void putRecordComponentInfo(ByteVector var1) {
      var1.putShort(this.nameIndex).putShort(this.descriptorIndex);
      int var3;
      if (this.signatureIndex != 0) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      int var2 = var3;
      if (this.lastRuntimeVisibleAnnotation != null) {
         var2 = var3 + 1;
      }

      int var4 = var2;
      if (this.lastRuntimeInvisibleAnnotation != null) {
         var4 = var2 + 1;
      }

      var3 = var4;
      if (this.lastRuntimeVisibleTypeAnnotation != null) {
         var3 = var4 + 1;
      }

      var2 = var3;
      if (this.lastRuntimeInvisibleTypeAnnotation != null) {
         var2 = var3 + 1;
      }

      Attribute var5 = this.firstAttribute;
      var3 = var2;
      if (var5 != null) {
         var3 = var2 + var5.getAttributeCount();
      }

      var1.putShort(var3);
      Attribute.putAttributes(this.symbolTable, 0, this.signatureIndex, var1);
      AnnotationWriter.putAnnotations(this.symbolTable, this.lastRuntimeVisibleAnnotation, this.lastRuntimeInvisibleAnnotation, this.lastRuntimeVisibleTypeAnnotation, this.lastRuntimeInvisibleTypeAnnotation, var1);
      var5 = this.firstAttribute;
      if (var5 != null) {
         var5.putAttributes(this.symbolTable, var1);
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
