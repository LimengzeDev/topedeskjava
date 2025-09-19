package net.bytebuddy.jar.asm;

public class ClassWriter extends ClassVisitor {
   public static final int COMPUTE_FRAMES = 2;
   public static final int COMPUTE_MAXS = 1;
   private int accessFlags;
   private int compute;
   private ByteVector debugExtension;
   private int enclosingClassIndex;
   private int enclosingMethodIndex;
   private Attribute firstAttribute;
   private FieldWriter firstField;
   private MethodWriter firstMethod;
   private RecordComponentWriter firstRecordComponent;
   private final int flags;
   private ByteVector innerClasses;
   private int interfaceCount;
   private int[] interfaces;
   private FieldWriter lastField;
   private MethodWriter lastMethod;
   private RecordComponentWriter lastRecordComponent;
   private AnnotationWriter lastRuntimeInvisibleAnnotation;
   private AnnotationWriter lastRuntimeInvisibleTypeAnnotation;
   private AnnotationWriter lastRuntimeVisibleAnnotation;
   private AnnotationWriter lastRuntimeVisibleTypeAnnotation;
   private ModuleWriter moduleWriter;
   private int nestHostClassIndex;
   private ByteVector nestMemberClasses;
   private int numberOfInnerClasses;
   private int numberOfNestMemberClasses;
   private int numberOfPermittedSubclasses;
   private ByteVector permittedSubclasses;
   private int signatureIndex;
   private int sourceFileIndex;
   private int superClass;
   private final SymbolTable symbolTable;
   private int thisClass;
   private int version;

   public ClassWriter(int var1) {
      this((ClassReader)null, var1);
   }

   public ClassWriter(ClassReader var1, int var2) {
      super(589824);
      this.flags = var2;
      SymbolTable var3;
      if (var1 == null) {
         var3 = new SymbolTable(this);
      } else {
         var3 = new SymbolTable(this, var1);
      }

      this.symbolTable = var3;
      if ((var2 & 2) != 0) {
         this.compute = 4;
      } else if ((var2 & 1) != 0) {
         this.compute = 1;
      } else {
         this.compute = 0;
      }

   }

   private Attribute[] getAttributePrototypes() {
      Attribute.Set var2 = new Attribute.Set();
      var2.addAttributes(this.firstAttribute);

      for(FieldWriter var1 = this.firstField; var1 != null; var1 = (FieldWriter)var1.fv) {
         var1.collectAttributePrototypes(var2);
      }

      for(MethodWriter var3 = this.firstMethod; var3 != null; var3 = (MethodWriter)var3.mv) {
         var3.collectAttributePrototypes(var2);
      }

      for(RecordComponentWriter var4 = this.firstRecordComponent; var4 != null; var4 = (RecordComponentWriter)var4.delegate) {
         var4.collectAttributePrototypes(var2);
      }

      return var2.toArray();
   }

   private byte[] replaceAsmInstructions(byte[] var1, boolean var2) {
      Attribute[] var5 = this.getAttributePrototypes();
      this.firstField = null;
      this.lastField = null;
      this.firstMethod = null;
      this.lastMethod = null;
      this.lastRuntimeVisibleAnnotation = null;
      this.lastRuntimeInvisibleAnnotation = null;
      this.lastRuntimeVisibleTypeAnnotation = null;
      this.lastRuntimeInvisibleTypeAnnotation = null;
      this.moduleWriter = null;
      byte var4 = 0;
      this.nestHostClassIndex = 0;
      this.numberOfNestMemberClasses = 0;
      this.nestMemberClasses = null;
      this.numberOfPermittedSubclasses = 0;
      this.permittedSubclasses = null;
      this.firstRecordComponent = null;
      this.lastRecordComponent = null;
      this.firstAttribute = null;
      byte var3;
      if (var2) {
         var3 = 3;
      } else {
         var3 = 0;
      }

      this.compute = var3;
      ClassReader var6 = new ClassReader(var1, 0, false);
      var3 = var4;
      if (var2) {
         var3 = 8;
      }

      var6.accept(this, var5, var3 | 256);
      return this.toByteArray();
   }

   protected ClassLoader getClassLoader() {
      return this.getClass().getClassLoader();
   }

   protected String getCommonSuperClass(String var1, String var2) {
      ClassLoader var4 = this.getClassLoader();

      Class var3;
      try {
         var3 = Class.forName(var1.replace('/', '.'), false, var4);
      } catch (ClassNotFoundException var6) {
         throw new TypeNotPresentException(var1, var6);
      }

      Class var9;
      try {
         var9 = Class.forName(var2.replace('/', '.'), false, var4);
      } catch (ClassNotFoundException var5) {
         throw new TypeNotPresentException(var2, var5);
      }

      if (var3.isAssignableFrom(var9)) {
         return var1;
      } else if (var9.isAssignableFrom(var3)) {
         return var2;
      } else {
         if (!var3.isInterface()) {
            Class var7 = var3;
            if (!var9.isInterface()) {
               Class var8;
               do {
                  var8 = var7.getSuperclass();
                  var7 = var8;
               } while(!var8.isAssignableFrom(var9));

               return var8.getName().replace('.', '/');
            }
         }

         return "java/lang/Object";
      }
   }

   public boolean hasFlags(int var1) {
      boolean var2;
      if ((this.flags & var1) == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public int newClass(String var1) {
      return this.symbolTable.addConstantClass(var1).index;
   }

   public int newConst(Object var1) {
      return this.symbolTable.addConstant(var1).index;
   }

   public int newConstantDynamic(String var1, String var2, Handle var3, Object... var4) {
      return this.symbolTable.addConstantDynamic(var1, var2, var3, var4).index;
   }

   public int newField(String var1, String var2, String var3) {
      return this.symbolTable.addConstantFieldref(var1, var2, var3).index;
   }

   @Deprecated
   public int newHandle(int var1, String var2, String var3, String var4) {
      boolean var5;
      if (var1 == 9) {
         var5 = true;
      } else {
         var5 = false;
      }

      return this.newHandle(var1, var2, var3, var4, var5);
   }

   public int newHandle(int var1, String var2, String var3, String var4, boolean var5) {
      return this.symbolTable.addConstantMethodHandle(var1, var2, var3, var4, var5).index;
   }

   public int newInvokeDynamic(String var1, String var2, Handle var3, Object... var4) {
      return this.symbolTable.addConstantInvokeDynamic(var1, var2, var3, var4).index;
   }

   public int newMethod(String var1, String var2, String var3, boolean var4) {
      return this.symbolTable.addConstantMethodref(var1, var2, var3, var4).index;
   }

   public int newMethodType(String var1) {
      return this.symbolTable.addConstantMethodType(var1).index;
   }

   public int newModule(String var1) {
      return this.symbolTable.addConstantModule(var1).index;
   }

   public int newNameType(String var1, String var2) {
      return this.symbolTable.addConstantNameAndType(var1, var2);
   }

   public int newPackage(String var1) {
      return this.symbolTable.addConstantPackage(var1).index;
   }

   public int newUTF8(String var1) {
      return this.symbolTable.addConstantUtf8(var1);
   }

   public byte[] toByteArray() {
      int var3 = this.interfaceCount * 2 + 24;
      FieldWriter var10 = this.firstField;

      int var7;
      for(var7 = 0; var10 != null; var10 = (FieldWriter)var10.fv) {
         ++var7;
         var3 += var10.computeFieldInfoSize();
      }

      MethodWriter var13 = this.firstMethod;

      int var8;
      for(var8 = 0; var13 != null; var13 = (MethodWriter)var13.mv) {
         ++var8;
         var3 += var13.computeMethodInfoSize();
      }

      ByteVector var15 = this.innerClasses;
      int var4;
      if (var15 != null) {
         var3 += var15.length + 8;
         this.symbolTable.addConstantUtf8("InnerClasses");
         var4 = 1;
      } else {
         var4 = 0;
      }

      int var2 = var3;
      int var1 = var4;
      if (this.enclosingClassIndex != 0) {
         var1 = var4 + 1;
         var2 = var3 + 10;
         this.symbolTable.addConstantUtf8("EnclosingMethod");
      }

      var3 = var2;
      var4 = var1;
      if ((this.accessFlags & 4096) != 0) {
         var3 = var2;
         var4 = var1;
         if ((this.version & '\uffff') < 49) {
            var4 = var1 + 1;
            var3 = var2 + 6;
            this.symbolTable.addConstantUtf8("Synthetic");
         }
      }

      var1 = var3;
      var2 = var4;
      if (this.signatureIndex != 0) {
         var2 = var4 + 1;
         var1 = var3 + 8;
         this.symbolTable.addConstantUtf8("Signature");
      }

      int var5 = var1;
      var3 = var2;
      if (this.sourceFileIndex != 0) {
         var3 = var2 + 1;
         var5 = var1 + 8;
         this.symbolTable.addConstantUtf8("SourceFile");
      }

      var15 = this.debugExtension;
      var1 = var5;
      var4 = var3;
      if (var15 != null) {
         var4 = var3 + 1;
         var1 = var5 + var15.length + 6;
         this.symbolTable.addConstantUtf8("SourceDebugExtension");
      }

      var2 = var1;
      var3 = var4;
      if ((this.accessFlags & 131072) != 0) {
         var3 = var4 + 1;
         var2 = var1 + 6;
         this.symbolTable.addConstantUtf8("Deprecated");
      }

      AnnotationWriter var16 = this.lastRuntimeVisibleAnnotation;
      var4 = var2;
      var5 = var3;
      if (var16 != null) {
         var5 = var3 + 1;
         var4 = var2 + var16.computeAnnotationsSize("RuntimeVisibleAnnotations");
      }

      var16 = this.lastRuntimeInvisibleAnnotation;
      int var6 = var4;
      var1 = var5;
      if (var16 != null) {
         var1 = var5 + 1;
         var6 = var4 + var16.computeAnnotationsSize("RuntimeInvisibleAnnotations");
      }

      var16 = this.lastRuntimeVisibleTypeAnnotation;
      var3 = var6;
      var2 = var1;
      if (var16 != null) {
         var2 = var1 + 1;
         var3 = var6 + var16.computeAnnotationsSize("RuntimeVisibleTypeAnnotations");
      }

      var16 = this.lastRuntimeInvisibleTypeAnnotation;
      var4 = var3;
      var1 = var2;
      if (var16 != null) {
         var1 = var2 + 1;
         var4 = var3 + var16.computeAnnotationsSize("RuntimeInvisibleTypeAnnotations");
      }

      var2 = var4;
      var5 = var1;
      if (this.symbolTable.computeBootstrapMethodsSize() > 0) {
         var5 = var1 + 1;
         var2 = var4 + this.symbolTable.computeBootstrapMethodsSize();
      }

      ModuleWriter var17 = this.moduleWriter;
      var3 = var2;
      var1 = var5;
      if (var17 != null) {
         var1 = var5 + var17.getAttributeCount();
         var3 = var2 + this.moduleWriter.computeAttributesSize();
      }

      var5 = var3;
      var2 = var1;
      if (this.nestHostClassIndex != 0) {
         var2 = var1 + 1;
         var5 = var3 + 8;
         this.symbolTable.addConstantUtf8("NestHost");
      }

      var15 = this.nestMemberClasses;
      var3 = var5;
      var4 = var2;
      if (var15 != null) {
         var4 = var2 + 1;
         var3 = var5 + var15.length + 8;
         this.symbolTable.addConstantUtf8("NestMembers");
      }

      var15 = this.permittedSubclasses;
      var2 = var3;
      var1 = var4;
      if (var15 != null) {
         var1 = var4 + 1;
         var2 = var3 + var15.length + 8;
         this.symbolTable.addConstantUtf8("PermittedSubclasses");
      }

      RecordComponentWriter var18;
      if ((this.accessFlags & 65536) == 0 && this.firstRecordComponent == null) {
         var3 = 0;
         var4 = 0;
      } else {
         var18 = this.firstRecordComponent;
         var3 = 0;

         for(var4 = 0; var18 != null; var18 = (RecordComponentWriter)var18.delegate) {
            ++var4;
            var3 += var18.computeRecordComponentInfoSize();
         }

         ++var1;
         var2 += var3 + 8;
         this.symbolTable.addConstantUtf8("Record");
      }

      Attribute var19 = this.firstAttribute;
      var6 = var2;
      var5 = var1;
      if (var19 != null) {
         var5 = var19.getAttributeCount();
         var6 = var2 + this.firstAttribute.computeAttributesSize(this.symbolTable);
         var5 += var1;
      }

      var2 = this.symbolTable.getConstantPoolLength();
      var1 = this.symbolTable.getConstantPoolCount();
      if (var1 > 65535) {
         throw new ClassTooLargeException(this.symbolTable.getClassName(), var1);
      } else {
         ByteVector var11 = new ByteVector(var6 + var2);
         var11.putInt(-889275714).putInt(this.version);
         this.symbolTable.putConstantPool(var11);
         short var12;
         if ((this.version & '\uffff') < 49) {
            var12 = 4096;
         } else {
            var12 = 0;
         }

         var11.putShort(~var12 & this.accessFlags).putShort(this.thisClass).putShort(this.superClass);
         var11.putShort(this.interfaceCount);

         for(var1 = 0; var1 < this.interfaceCount; ++var1) {
            var11.putShort(this.interfaces[var1]);
         }

         var11.putShort(var7);

         for(var10 = this.firstField; var10 != null; var10 = (FieldWriter)var10.fv) {
            var10.putFieldInfo(var11);
         }

         var11.putShort(var8);
         var13 = this.firstMethod;
         boolean var9 = false;

         boolean var14;
         for(var14 = false; var13 != null; var13 = (MethodWriter)var13.mv) {
            var9 |= var13.hasFrames();
            var14 |= var13.hasAsmInstructions();
            var13.putMethodInfo(var11);
         }

         var11.putShort(var5);
         if (this.innerClasses != null) {
            var11.putShort(this.symbolTable.addConstantUtf8("InnerClasses")).putInt(this.innerClasses.length + 2).putShort(this.numberOfInnerClasses).putByteArray(this.innerClasses.data, 0, this.innerClasses.length);
         }

         if (this.enclosingClassIndex != 0) {
            var11.putShort(this.symbolTable.addConstantUtf8("EnclosingMethod")).putInt(4).putShort(this.enclosingClassIndex).putShort(this.enclosingMethodIndex);
         }

         if ((this.accessFlags & 4096) != 0 && (this.version & '\uffff') < 49) {
            var11.putShort(this.symbolTable.addConstantUtf8("Synthetic")).putInt(0);
         }

         if (this.signatureIndex != 0) {
            var11.putShort(this.symbolTable.addConstantUtf8("Signature")).putInt(2).putShort(this.signatureIndex);
         }

         if (this.sourceFileIndex != 0) {
            var11.putShort(this.symbolTable.addConstantUtf8("SourceFile")).putInt(2).putShort(this.sourceFileIndex);
         }

         var15 = this.debugExtension;
         if (var15 != null) {
            var2 = var15.length;
            var11.putShort(this.symbolTable.addConstantUtf8("SourceDebugExtension")).putInt(var2).putByteArray(this.debugExtension.data, 0, var2);
         }

         if ((this.accessFlags & 131072) != 0) {
            var11.putShort(this.symbolTable.addConstantUtf8("Deprecated")).putInt(0);
         }

         AnnotationWriter.putAnnotations(this.symbolTable, this.lastRuntimeVisibleAnnotation, this.lastRuntimeInvisibleAnnotation, this.lastRuntimeVisibleTypeAnnotation, this.lastRuntimeInvisibleTypeAnnotation, var11);
         this.symbolTable.putBootstrapMethods(var11);
         var17 = this.moduleWriter;
         if (var17 != null) {
            var17.putAttributes(var11);
         }

         if (this.nestHostClassIndex != 0) {
            var11.putShort(this.symbolTable.addConstantUtf8("NestHost")).putInt(2).putShort(this.nestHostClassIndex);
         }

         if (this.nestMemberClasses != null) {
            var11.putShort(this.symbolTable.addConstantUtf8("NestMembers")).putInt(this.nestMemberClasses.length + 2).putShort(this.numberOfNestMemberClasses).putByteArray(this.nestMemberClasses.data, 0, this.nestMemberClasses.length);
         }

         if (this.permittedSubclasses != null) {
            var11.putShort(this.symbolTable.addConstantUtf8("PermittedSubclasses")).putInt(this.permittedSubclasses.length + 2).putShort(this.numberOfPermittedSubclasses).putByteArray(this.permittedSubclasses.data, 0, this.permittedSubclasses.length);
         }

         if ((this.accessFlags & 65536) != 0 || this.firstRecordComponent != null) {
            var11.putShort(this.symbolTable.addConstantUtf8("Record")).putInt(var3 + 2).putShort(var4);

            for(var18 = this.firstRecordComponent; var18 != null; var18 = (RecordComponentWriter)var18.delegate) {
               var18.putRecordComponentInfo(var11);
            }
         }

         var19 = this.firstAttribute;
         if (var19 != null) {
            var19.putAttributes(this.symbolTable, var11);
         }

         return var14 ? this.replaceAsmInstructions(var11.data, var9) : var11.data;
      }
   }

   public final void visit(int var1, int var2, String var3, String var4, String var5, String[] var6) {
      this.version = var1;
      this.accessFlags = var2;
      SymbolTable var8 = this.symbolTable;
      int var7 = var1 & '\uffff';
      this.thisClass = var8.setMajorVersionAndClassName(var7, var3);
      if (var4 != null) {
         this.signatureIndex = this.symbolTable.addConstantUtf8(var4);
      }

      byte var9 = 0;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = this.symbolTable.addConstantClass(var5).index;
      }

      this.superClass = var1;
      if (var6 != null && var6.length > 0) {
         var1 = var6.length;
         this.interfaceCount = var1;
         this.interfaces = new int[var1];

         for(var1 = var9; var1 < this.interfaceCount; ++var1) {
            this.interfaces[var1] = this.symbolTable.addConstantClass(var6[var1]).index;
         }
      }

      if (this.compute == 1 && var7 >= 51) {
         this.compute = 2;
      }

   }

   public final AnnotationVisitor visitAnnotation(String var1, boolean var2) {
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

   public final void visitAttribute(Attribute var1) {
      var1.nextAttribute = this.firstAttribute;
      this.firstAttribute = var1;
   }

   public final void visitEnd() {
   }

   public final FieldVisitor visitField(int var1, String var2, String var3, String var4, Object var5) {
      FieldWriter var6 = new FieldWriter(this.symbolTable, var1, var2, var3, var4, var5);
      if (this.firstField == null) {
         this.firstField = var6;
      } else {
         this.lastField.fv = var6;
      }

      this.lastField = var6;
      return var6;
   }

   public final void visitInnerClass(String var1, String var2, String var3, int var4) {
      if (this.innerClasses == null) {
         this.innerClasses = new ByteVector();
      }

      Symbol var8 = this.symbolTable.addConstantClass(var1);
      if (var8.info == 0) {
         ++this.numberOfInnerClasses;
         this.innerClasses.putShort(var8.index);
         ByteVector var7 = this.innerClasses;
         byte var6 = 0;
         int var5;
         if (var2 == null) {
            var5 = 0;
         } else {
            var5 = this.symbolTable.addConstantClass(var2).index;
         }

         var7.putShort(var5);
         ByteVector var9 = this.innerClasses;
         if (var3 == null) {
            var5 = var6;
         } else {
            var5 = this.symbolTable.addConstantUtf8(var3);
         }

         var9.putShort(var5);
         this.innerClasses.putShort(var4);
         var8.info = this.numberOfInnerClasses;
      }

   }

   public final MethodVisitor visitMethod(int var1, String var2, String var3, String var4, String[] var5) {
      MethodWriter var6 = new MethodWriter(this.symbolTable, var1, var2, var3, var4, var5, this.compute);
      if (this.firstMethod == null) {
         this.firstMethod = var6;
      } else {
         this.lastMethod.mv = var6;
      }

      this.lastMethod = var6;
      return var6;
   }

   public final ModuleVisitor visitModule(String var1, int var2, String var3) {
      SymbolTable var6 = this.symbolTable;
      int var5 = var6.addConstantModule(var1).index;
      int var4;
      if (var3 == null) {
         var4 = 0;
      } else {
         var4 = this.symbolTable.addConstantUtf8(var3);
      }

      ModuleWriter var7 = new ModuleWriter(var6, var5, var2, var4);
      this.moduleWriter = var7;
      return var7;
   }

   public final void visitNestHost(String var1) {
      this.nestHostClassIndex = this.symbolTable.addConstantClass(var1).index;
   }

   public final void visitNestMember(String var1) {
      if (this.nestMemberClasses == null) {
         this.nestMemberClasses = new ByteVector();
      }

      ++this.numberOfNestMemberClasses;
      this.nestMemberClasses.putShort(this.symbolTable.addConstantClass(var1).index);
   }

   public final void visitOuterClass(String var1, String var2, String var3) {
      this.enclosingClassIndex = this.symbolTable.addConstantClass(var1).index;
      if (var2 != null && var3 != null) {
         this.enclosingMethodIndex = this.symbolTable.addConstantNameAndType(var2, var3);
      }

   }

   public final void visitPermittedSubclass(String var1) {
      if (this.permittedSubclasses == null) {
         this.permittedSubclasses = new ByteVector();
      }

      ++this.numberOfPermittedSubclasses;
      this.permittedSubclasses.putShort(this.symbolTable.addConstantClass(var1).index);
   }

   public final RecordComponentVisitor visitRecordComponent(String var1, String var2, String var3) {
      RecordComponentWriter var4 = new RecordComponentWriter(this.symbolTable, var1, var2, var3);
      if (this.firstRecordComponent == null) {
         this.firstRecordComponent = var4;
      } else {
         this.lastRecordComponent.delegate = var4;
      }

      this.lastRecordComponent = var4;
      return var4;
   }

   public final void visitSource(String var1, String var2) {
      if (var1 != null) {
         this.sourceFileIndex = this.symbolTable.addConstantUtf8(var1);
      }

      if (var2 != null) {
         this.debugExtension = (new ByteVector()).encodeUtf8(var2, 0, Integer.MAX_VALUE);
      }

   }

   public final AnnotationVisitor visitTypeAnnotation(int var1, TypePath var2, String var3, boolean var4) {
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
