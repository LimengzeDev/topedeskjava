package net.bytebuddy.jar.asm;

final class MethodWriter extends MethodVisitor {
   static final int COMPUTE_ALL_FRAMES = 4;
   static final int COMPUTE_INSERTED_FRAMES = 3;
   static final int COMPUTE_MAX_STACK_AND_LOCAL = 1;
   static final int COMPUTE_MAX_STACK_AND_LOCAL_FROM_FRAMES = 2;
   static final int COMPUTE_NOTHING = 0;
   private static final int NA = 0;
   private static final int[] STACK_SIZE_DELTA = new int[]{0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 1, 1, 1, 2, 2, 1, 1, 1, 0, 0, 1, 2, 1, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, -1, 0, -1, -1, -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -3, -4, -3, -4, -3, -3, -3, -3, -1, -2, 1, 1, 1, 2, 2, 2, 0, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -2, -1, -2, -1, -2, 0, 1, 0, 1, -1, -1, 0, 0, 1, 1, -1, 0, -1, 0, 0, 0, -3, -1, -1, -3, -3, -1, -1, -1, -1, -1, -1, -2, -2, -2, -2, -2, -2, -2, -2, 0, 1, 0, -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, -1, -1, 0, 0};
   private final int accessFlags;
   private final ByteVector code = new ByteVector();
   private final int compute;
   private Label currentBasicBlock;
   private int[] currentFrame;
   private int currentLocals;
   private ByteVector defaultValue;
   private final String descriptor;
   private final int descriptorIndex;
   private final int[] exceptionIndexTable;
   private Attribute firstAttribute;
   private Label firstBasicBlock;
   private Attribute firstCodeAttribute;
   private Handler firstHandler;
   private boolean hasAsmInstructions;
   private boolean hasSubroutines;
   private int invisibleAnnotableParameterCount;
   private Label lastBasicBlock;
   private int lastBytecodeOffset;
   private AnnotationWriter lastCodeRuntimeInvisibleTypeAnnotation;
   private AnnotationWriter lastCodeRuntimeVisibleTypeAnnotation;
   private Handler lastHandler;
   private AnnotationWriter lastRuntimeInvisibleAnnotation;
   private AnnotationWriter[] lastRuntimeInvisibleParameterAnnotations;
   private AnnotationWriter lastRuntimeInvisibleTypeAnnotation;
   private AnnotationWriter lastRuntimeVisibleAnnotation;
   private AnnotationWriter[] lastRuntimeVisibleParameterAnnotations;
   private AnnotationWriter lastRuntimeVisibleTypeAnnotation;
   private ByteVector lineNumberTable;
   private int lineNumberTableLength;
   private ByteVector localVariableTable;
   private int localVariableTableLength;
   private ByteVector localVariableTypeTable;
   private int localVariableTypeTableLength;
   private int maxLocals;
   private int maxRelativeStackSize;
   private int maxStack;
   private final String name;
   private final int nameIndex;
   private final int numberOfExceptions;
   private ByteVector parameters;
   private int parametersCount;
   private int[] previousFrame;
   private int previousFrameOffset;
   private int relativeStackSize;
   private final int signatureIndex;
   private int sourceLength;
   private int sourceOffset;
   private ByteVector stackMapTableEntries;
   private int stackMapTableNumberOfEntries;
   private final SymbolTable symbolTable;
   private int visibleAnnotableParameterCount;

   MethodWriter(SymbolTable var1, int var2, String var3, String var4, String var5, String[] var6, int var7) {
      super(589824);
      this.symbolTable = var1;
      int var8;
      if ("<init>".equals(var3)) {
         var8 = 262144 | var2;
      } else {
         var8 = var2;
      }

      this.accessFlags = var8;
      this.nameIndex = var1.addConstantUtf8(var3);
      this.name = var3;
      this.descriptorIndex = var1.addConstantUtf8(var4);
      this.descriptor = var4;
      byte var9 = 0;
      if (var5 == null) {
         var8 = 0;
      } else {
         var8 = var1.addConstantUtf8(var5);
      }

      this.signatureIndex = var8;
      if (var6 != null && var6.length > 0) {
         var8 = var6.length;
         this.numberOfExceptions = var8;
         this.exceptionIndexTable = new int[var8];

         for(var8 = var9; var8 < this.numberOfExceptions; ++var8) {
            this.exceptionIndexTable[var8] = var1.addConstantClass(var6[var8]).index;
         }
      } else {
         this.numberOfExceptions = 0;
         this.exceptionIndexTable = null;
      }

      this.compute = var7;
      if (var7 != 0) {
         var8 = Type.getArgumentsAndReturnSizes(var4) >> 2;
         var7 = var8;
         if ((var2 & 8) != 0) {
            var7 = var8 - 1;
         }

         this.maxLocals = var7;
         this.currentLocals = var7;
         Label var10 = new Label();
         this.firstBasicBlock = var10;
         this.visitLabel(var10);
      }

   }

   private void addSuccessorToCurrentBasicBlock(int var1, Label var2) {
      Label var3 = this.currentBasicBlock;
      var3.outgoingEdges = new Edge(var1, var2, var3.outgoingEdges);
   }

   private void computeAllFrames() {
      Handler var5 = this.firstHandler;

      while(true) {
         String var6 = "java/lang/Throwable";
         int var1;
         Label var8;
         Label var12;
         if (var5 == null) {
            Frame var10 = this.firstBasicBlock.frame;
            var10.setInputFrameFromDescriptor(this.symbolTable, this.accessFlags, this.descriptor, this.maxLocals);
            var10.accept(this);
            var12 = this.firstBasicBlock;
            var12.nextListElement = Label.EMPTY_LIST;

            int var2;
            int var3;
            Label var11;
            for(var1 = 0; var12 != Label.EMPTY_LIST; var1 = var2) {
               var11 = var12.nextListElement;
               var12.nextListElement = null;
               var12.flags = (short)(var12.flags | 8);
               var3 = var12.frame.getInputStackSize() + var12.outputStackMax;
               var2 = var1;
               if (var3 > var1) {
                  var2 = var3;
               }

               for(Edge var13 = var12.outgoingEdges; var13 != null; var11 = var8) {
                  Label var9 = var13.successor.getCanonicalInstance();
                  var8 = var11;
                  if (var12.frame.merge(this.symbolTable, var9.frame, var13.info)) {
                     var8 = var11;
                     if (var9.nextListElement == null) {
                        var9.nextListElement = var11;
                        var8 = var9;
                     }
                  }

                  var13 = var13.nextEdge;
               }

               var12 = var11;
            }

            for(var11 = this.firstBasicBlock; var11 != null; var1 = var2) {
               if ((var11.flags & 10) == 10) {
                  var11.frame.accept(this);
               }

               var2 = var1;
               if ((var11.flags & 8) == 0) {
                  var12 = var11.nextBasicBlock;
                  var3 = var11.bytecodeOffset;
                  if (var12 == null) {
                     var2 = this.code.length;
                  } else {
                     var2 = var12.bytecodeOffset;
                  }

                  int var4 = var2 - 1;
                  var2 = var1;
                  if (var4 >= var3) {
                     for(var2 = var3; var2 < var4; ++var2) {
                        this.code.data[var2] = 0;
                     }

                     this.code.data[var4] = -65;
                     var2 = this.visitFrameStart(var3, 0, 1);
                     this.currentFrame[var2] = Frame.getAbstractTypeFromInternalName(this.symbolTable, "java/lang/Throwable");
                     this.visitFrameEnd();
                     this.firstHandler = Handler.removeRange(this.firstHandler, var11, var12);
                     var2 = Math.max(var1, 1);
                  }
               }

               var11 = var11.nextBasicBlock;
            }

            this.maxStack = var1;
            return;
         }

         if (var5.catchTypeDescriptor != null) {
            var6 = var5.catchTypeDescriptor;
         }

         var1 = Frame.getAbstractTypeFromInternalName(this.symbolTable, var6);
         var8 = var5.handlerPc.getCanonicalInstance();
         var8.flags = (short)(var8.flags | 2);
         var12 = var5.startPc.getCanonicalInstance();

         for(Label var7 = var5.endPc.getCanonicalInstance(); var12 != var7; var12 = var12.nextBasicBlock) {
            var12.outgoingEdges = new Edge(var1, var8, var12.outgoingEdges);
         }

         var5 = var5.nextHandler;
      }
   }

   private void computeMaxStackAndLocal() {
      Label var7;
      Label var8;
      Label var9;
      for(Handler var6 = this.firstHandler; var6 != null; var6 = var6.nextHandler) {
         var9 = var6.handlerPc;
         var7 = var6.startPc;

         for(var8 = var6.endPc; var7 != var8; var7 = var7.nextBasicBlock) {
            if ((var7.flags & 16) == 0) {
               var7.outgoingEdges = new Edge(Integer.MAX_VALUE, var9, var7.outgoingEdges);
            } else {
               var7.outgoingEdges.nextEdge.nextEdge = new Edge(Integer.MAX_VALUE, var9, var7.outgoingEdges.nextEdge.nextEdge);
            }
         }
      }

      int var2;
      int var3;
      int var4;
      Label var10;
      if (this.hasSubroutines) {
         this.firstBasicBlock.markSubroutine((short)1);
         var2 = 1;

         for(var3 = 1; var2 <= var3; var2 = (short)(var2 + 1)) {
            for(var10 = this.firstBasicBlock; var10 != null; var3 = var4) {
               var4 = var3;
               if ((var10.flags & 16) != 0) {
                  var4 = var3;
                  if (var10.subroutineId == var2) {
                     var7 = var10.outgoingEdges.nextEdge.successor;
                     var4 = var3;
                     if (var7.subroutineId == 0) {
                        short var1 = (short)(var3 + 1);
                        var7.markSubroutine(var1);
                        var4 = var1;
                     }
                  }
               }

               var10 = var10.nextBasicBlock;
            }
         }

         for(var10 = this.firstBasicBlock; var10 != null; var10 = var10.nextBasicBlock) {
            if ((var10.flags & 16) != 0) {
               var10.outgoingEdges.nextEdge.successor.addSubroutineRetSuccessors(var10);
            }
         }
      }

      var8 = this.firstBasicBlock;
      var8.nextListElement = Label.EMPTY_LIST;
      var3 = this.maxStack;

      while(var8 != Label.EMPTY_LIST) {
         var7 = var8.nextListElement;
         short var5 = var8.inputStackSize;
         var4 = var8.outputStackMax + var5;
         var2 = var3;
         if (var4 > var3) {
            var2 = var4;
         }

         Edge var13 = var8.outgoingEdges;
         Edge var11 = var13;
         if ((var8.flags & 16) != 0) {
            var11 = var13.nextEdge;
         }

         var8 = var7;
         Edge var12 = var11;
         var10 = var8;

         while(true) {
            var8 = var10;
            var3 = var2;
            if (var12 == null) {
               break;
            }

            var9 = var12.successor;
            var8 = var10;
            if (var9.nextListElement == null) {
               if (var12.info == Integer.MAX_VALUE) {
                  var3 = 1;
               } else {
                  var3 = var12.info + var5;
               }

               var9.inputStackSize = (short)var3;
               var9.nextListElement = var10;
               var8 = var9;
            }

            var12 = var12.nextEdge;
            var10 = var8;
         }
      }

      this.maxStack = var3;
   }

   private void endCurrentBasicBlockWithNoSuccessor() {
      int var1 = this.compute;
      if (var1 == 4) {
         Label var2 = new Label();
         var2.frame = new Frame(var2);
         var2.resolve(this.code.data, this.code.length);
         this.lastBasicBlock.nextBasicBlock = var2;
         this.lastBasicBlock = var2;
         this.currentBasicBlock = null;
      } else if (var1 == 1) {
         this.currentBasicBlock.outputStackMax = (short)this.maxRelativeStackSize;
         this.currentBasicBlock = null;
      }

   }

   private void putAbstractTypes(int var1, int var2) {
      while(var1 < var2) {
         Frame.putAbstractType(this.symbolTable, this.currentFrame[var1], this.stackMapTableEntries);
         ++var1;
      }

   }

   private void putFrame() {
      int[] var10 = this.currentFrame;
      int var7 = var10[1];
      int var6 = var10[2];
      int var1 = this.symbolTable.getMajorVersion();
      int var3 = 0;
      if (var1 < 50) {
         this.stackMapTableEntries.putShort(this.currentFrame[0]).putShort(var7);
         var1 = var7 + 3;
         this.putAbstractTypes(3, var1);
         this.stackMapTableEntries.putShort(var6);
         this.putAbstractTypes(var1, var6 + var1);
      } else {
         int var2;
         if (this.stackMapTableNumberOfEntries == 0) {
            var2 = this.currentFrame[0];
         } else {
            var2 = this.currentFrame[0] - this.previousFrame[0] - 1;
         }

         int var8;
         int var9;
         short var11;
         label72: {
            var9 = this.previousFrame[1];
            var8 = var7 - var9;
            if (var6 == 0) {
               switch (var8) {
                  case -3:
                  case -2:
                  case -1:
                     var11 = 248;
                     break label72;
                  case 0:
                     if (var2 < 64) {
                        var11 = 0;
                     } else {
                        var11 = 251;
                     }
                     break label72;
                  case 1:
                  case 2:
                  case 3:
                     var11 = 252;
                     break label72;
               }
            } else if (var8 == 0 && var6 == 1) {
               if (var2 < 63) {
                  var11 = 64;
               } else {
                  var11 = 247;
               }
               break label72;
            }

            var11 = 255;
         }

         short var4 = var11;
         if (var11 != 255) {
            int var5 = 3;

            while(true) {
               var4 = var11;
               if (var3 >= var9) {
                  break;
               }

               var4 = var11;
               if (var3 >= var7) {
                  break;
               }

               if (this.currentFrame[var5] != this.previousFrame[var5]) {
                  var4 = 255;
                  break;
               }

               ++var5;
               ++var3;
            }
         }

         if (var4 != 0) {
            if (var4 != 64) {
               if (var4 != 247) {
                  if (var4 != 248) {
                     if (var4 != 251) {
                        if (var4 != 252) {
                           this.stackMapTableEntries.putByte(255).putShort(var2).putShort(var7);
                           var1 = var7 + 3;
                           this.putAbstractTypes(3, var1);
                           this.stackMapTableEntries.putShort(var6);
                           this.putAbstractTypes(var1, var6 + var1);
                        } else {
                           this.stackMapTableEntries.putByte(var8 + 251).putShort(var2);
                           this.putAbstractTypes(var9 + 3, var7 + 3);
                        }
                     } else {
                        this.stackMapTableEntries.putByte(251).putShort(var2);
                     }
                  } else {
                     this.stackMapTableEntries.putByte(var8 + 251).putShort(var2);
                  }
               } else {
                  this.stackMapTableEntries.putByte(247).putShort(var2);
                  this.putAbstractTypes(var7 + 3, var7 + 4);
               }
            } else {
               this.stackMapTableEntries.putByte(var2 + 64);
               this.putAbstractTypes(var7 + 3, var7 + 4);
            }
         } else {
            this.stackMapTableEntries.putByte(var2);
         }

      }
   }

   private void putFrameType(Object var1) {
      if (var1 instanceof Integer) {
         this.stackMapTableEntries.putByte((Integer)var1);
      } else if (var1 instanceof String) {
         this.stackMapTableEntries.putByte(7).putShort(this.symbolTable.addConstantClass((String)var1).index);
      } else {
         this.stackMapTableEntries.putByte(8).putShort(((Label)var1).bytecodeOffset);
      }

   }

   private void visitSwitchInsn(Label var1, Label[] var2) {
      Label var5 = this.currentBasicBlock;
      if (var5 != null) {
         int var4 = this.compute;
         int var3 = 0;
         if (var4 == 4) {
            var5.frame.execute(171, 0, (Symbol)null, (SymbolTable)null);
            this.addSuccessorToCurrentBasicBlock(0, var1);
            var1 = var1.getCanonicalInstance();
            var1.flags = (short)(var1.flags | 2);
            var4 = var2.length;

            for(var3 = 0; var3 < var4; ++var3) {
               var1 = var2[var3];
               this.addSuccessorToCurrentBasicBlock(0, var1);
               var1 = var1.getCanonicalInstance();
               var1.flags = (short)(var1.flags | 2);
            }
         } else if (var4 == 1) {
            var4 = this.relativeStackSize - 1;
            this.relativeStackSize = var4;
            this.addSuccessorToCurrentBasicBlock(var4, var1);

            for(var4 = var2.length; var3 < var4; ++var3) {
               var1 = var2[var3];
               this.addSuccessorToCurrentBasicBlock(this.relativeStackSize, var1);
            }
         }

         this.endCurrentBasicBlockWithNoSuccessor();
      }

   }

   boolean canCopyMethodAttributes(ClassReader var1, boolean var2, boolean var3, int var4, int var5, int var6) {
      if (var1 == this.symbolTable.getSource() && var4 == this.descriptorIndex && var5 == this.signatureIndex) {
         boolean var7;
         if ((this.accessFlags & 131072) != 0) {
            var7 = true;
         } else {
            var7 = false;
         }

         if (var3 == var7) {
            if (this.symbolTable.getMajorVersion() < 49 && (this.accessFlags & 4096) != 0) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var2 != var3) {
               return false;
            }

            if (var6 == 0) {
               if (this.numberOfExceptions != 0) {
                  return false;
               }
            } else if (var1.readUnsignedShort(var6) == this.numberOfExceptions) {
               var4 = var6 + 2;

               for(var5 = 0; var5 < this.numberOfExceptions; ++var5) {
                  if (var1.readUnsignedShort(var4) != this.exceptionIndexTable[var5]) {
                     return false;
                  }

                  var4 += 2;
               }
            }

            return true;
         }
      }

      return false;
   }

   final void collectAttributePrototypes(Attribute.Set var1) {
      var1.addAttributes(this.firstAttribute);
      var1.addAttributes(this.firstCodeAttribute);
   }

   int computeMethodInfoSize() {
      if (this.sourceOffset != 0) {
         return this.sourceLength + 6;
      } else {
         int var1;
         int var2;
         Attribute var8;
         if (this.code.length > 0) {
            if (this.code.length > 65535) {
               throw new MethodTooLargeException(this.symbolTable.getClassName(), this.name, this.descriptor, this.code.length);
            }

            this.symbolTable.addConstantUtf8("Code");
            var2 = this.code.length + 16 + Handler.getExceptionTableSize(this.firstHandler) + 8;
            var1 = var2;
            if (this.stackMapTableEntries != null) {
               boolean var6;
               if (this.symbolTable.getMajorVersion() >= 50) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               SymbolTable var5 = this.symbolTable;
               String var4;
               if (var6) {
                  var4 = "StackMapTable";
               } else {
                  var4 = "StackMap";
               }

               var5.addConstantUtf8(var4);
               var1 = var2 + this.stackMapTableEntries.length + 8;
            }

            var2 = var1;
            if (this.lineNumberTable != null) {
               this.symbolTable.addConstantUtf8("LineNumberTable");
               var2 = var1 + this.lineNumberTable.length + 8;
            }

            var1 = var2;
            if (this.localVariableTable != null) {
               this.symbolTable.addConstantUtf8("LocalVariableTable");
               var1 = var2 + this.localVariableTable.length + 8;
            }

            var2 = var1;
            if (this.localVariableTypeTable != null) {
               this.symbolTable.addConstantUtf8("LocalVariableTypeTable");
               var2 = var1 + this.localVariableTypeTable.length + 8;
            }

            AnnotationWriter var7 = this.lastCodeRuntimeVisibleTypeAnnotation;
            var1 = var2;
            if (var7 != null) {
               var1 = var2 + var7.computeAnnotationsSize("RuntimeVisibleTypeAnnotations");
            }

            var7 = this.lastCodeRuntimeInvisibleTypeAnnotation;
            var2 = var1;
            if (var7 != null) {
               var2 = var1 + var7.computeAnnotationsSize("RuntimeInvisibleTypeAnnotations");
            }

            var8 = this.firstCodeAttribute;
            var1 = var2;
            if (var8 != null) {
               var1 = var2 + var8.computeAttributesSize(this.symbolTable, this.code.data, this.code.length, this.maxStack, this.maxLocals);
            }
         } else {
            var1 = 8;
         }

         var2 = var1;
         if (this.numberOfExceptions > 0) {
            this.symbolTable.addConstantUtf8("Exceptions");
            var2 = var1 + this.numberOfExceptions * 2 + 8;
         }

         var2 = var2 + Attribute.computeAttributesSize(this.symbolTable, this.accessFlags, this.signatureIndex) + AnnotationWriter.computeAnnotationsSize(this.lastRuntimeVisibleAnnotation, this.lastRuntimeInvisibleAnnotation, this.lastRuntimeVisibleTypeAnnotation, this.lastRuntimeInvisibleTypeAnnotation);
         AnnotationWriter[] var9 = this.lastRuntimeVisibleParameterAnnotations;
         var1 = var2;
         int var3;
         if (var9 != null) {
            var3 = this.visibleAnnotableParameterCount;
            var1 = var3;
            if (var3 == 0) {
               var1 = var9.length;
            }

            var1 = var2 + AnnotationWriter.computeParameterAnnotationsSize("RuntimeVisibleParameterAnnotations", var9, var1);
         }

         var9 = this.lastRuntimeInvisibleParameterAnnotations;
         var2 = var1;
         if (var9 != null) {
            var3 = this.invisibleAnnotableParameterCount;
            var2 = var3;
            if (var3 == 0) {
               var2 = var9.length;
            }

            var2 = var1 + AnnotationWriter.computeParameterAnnotationsSize("RuntimeInvisibleParameterAnnotations", var9, var2);
         }

         var3 = var2;
         if (this.defaultValue != null) {
            this.symbolTable.addConstantUtf8("AnnotationDefault");
            var3 = var2 + this.defaultValue.length + 6;
         }

         var1 = var3;
         if (this.parameters != null) {
            this.symbolTable.addConstantUtf8("MethodParameters");
            var1 = var3 + this.parameters.length + 7;
         }

         var8 = this.firstAttribute;
         var2 = var1;
         if (var8 != null) {
            var2 = var1 + var8.computeAttributesSize(this.symbolTable);
         }

         return var2;
      }
   }

   boolean hasAsmInstructions() {
      return this.hasAsmInstructions;
   }

   boolean hasFrames() {
      boolean var1;
      if (this.stackMapTableNumberOfEntries > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   void putMethodInfo(ByteVector var1) {
      boolean var4;
      if (this.symbolTable.getMajorVersion() < 49) {
         var4 = true;
      } else {
         var4 = false;
      }

      int var2;
      if (var4) {
         var2 = 4096;
      } else {
         var2 = 0;
      }

      var1.putShort(~var2 & this.accessFlags).putShort(this.nameIndex).putShort(this.descriptorIndex);
      if (this.sourceOffset != 0) {
         var1.putByteArray(this.symbolTable.getSource().classFileBuffer, this.sourceOffset, this.sourceLength);
      } else {
         byte var8;
         if (this.code.length > 0) {
            var8 = 1;
         } else {
            var8 = 0;
         }

         int var3 = var8;
         if (this.numberOfExceptions > 0) {
            var3 = var8 + 1;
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

         var2 = var3;
         if (this.lastRuntimeInvisibleAnnotation != null) {
            var2 = var3 + 1;
         }

         int var9 = var2;
         if (this.lastRuntimeVisibleParameterAnnotations != null) {
            var9 = var2 + 1;
         }

         var3 = var9;
         if (this.lastRuntimeInvisibleParameterAnnotations != null) {
            var3 = var9 + 1;
         }

         var2 = var3;
         if (this.lastRuntimeVisibleTypeAnnotation != null) {
            var2 = var3 + 1;
         }

         var3 = var2;
         if (this.lastRuntimeInvisibleTypeAnnotation != null) {
            var3 = var2 + 1;
         }

         var9 = var3;
         if (this.defaultValue != null) {
            var9 = var3 + 1;
         }

         var2 = var9;
         if (this.parameters != null) {
            var2 = var9 + 1;
         }

         Attribute var6 = this.firstAttribute;
         var3 = var2;
         if (var6 != null) {
            var3 = var2 + var6.getAttributeCount();
         }

         var1.putShort(var3);
         if (this.code.length > 0) {
            var5 = this.code.length + 10 + Handler.getExceptionTableSize(this.firstHandler);
            ByteVector var10 = this.stackMapTableEntries;
            byte var13;
            if (var10 != null) {
               var5 += var10.length + 8;
               var13 = 1;
            } else {
               var13 = 0;
            }

            var10 = this.lineNumberTable;
            var9 = var5;
            var2 = var13;
            if (var10 != null) {
               var9 = var5 + var10.length + 8;
               var2 = var13 + 1;
            }

            var10 = this.localVariableTable;
            var5 = var9;
            var3 = var2;
            if (var10 != null) {
               var5 = var9 + var10.length + 8;
               var3 = var2 + 1;
            }

            var10 = this.localVariableTypeTable;
            var9 = var5;
            var2 = var3;
            if (var10 != null) {
               var9 = var5 + var10.length + 8;
               var2 = var3 + 1;
            }

            AnnotationWriter var11 = this.lastCodeRuntimeVisibleTypeAnnotation;
            var5 = var9;
            var3 = var2;
            if (var11 != null) {
               var5 = var9 + var11.computeAnnotationsSize("RuntimeVisibleTypeAnnotations");
               var3 = var2 + 1;
            }

            var11 = this.lastCodeRuntimeInvisibleTypeAnnotation;
            var9 = var5;
            var2 = var3;
            if (var11 != null) {
               var9 = var5 + var11.computeAnnotationsSize("RuntimeInvisibleTypeAnnotations");
               var2 = var3 + 1;
            }

            var6 = this.firstCodeAttribute;
            var5 = var9;
            var3 = var2;
            if (var6 != null) {
               var5 = var9 + var6.computeAttributesSize(this.symbolTable, this.code.data, this.code.length, this.maxStack, this.maxLocals);
               var3 = var2 + this.firstCodeAttribute.getAttributeCount();
            }

            var1.putShort(this.symbolTable.addConstantUtf8("Code")).putInt(var5).putShort(this.maxStack).putShort(this.maxLocals).putInt(this.code.length).putByteArray(this.code.data, 0, this.code.length);
            Handler.putExceptionTable(this.firstHandler, var1);
            var1.putShort(var3);
            if (this.stackMapTableEntries != null) {
               boolean var16;
               if (this.symbolTable.getMajorVersion() >= 50) {
                  var16 = true;
               } else {
                  var16 = false;
               }

               SymbolTable var7 = this.symbolTable;
               String var12;
               if (var16) {
                  var12 = "StackMapTable";
               } else {
                  var12 = "StackMap";
               }

               var1.putShort(var7.addConstantUtf8(var12)).putInt(this.stackMapTableEntries.length + 2).putShort(this.stackMapTableNumberOfEntries).putByteArray(this.stackMapTableEntries.data, 0, this.stackMapTableEntries.length);
            }

            if (this.lineNumberTable != null) {
               var1.putShort(this.symbolTable.addConstantUtf8("LineNumberTable")).putInt(this.lineNumberTable.length + 2).putShort(this.lineNumberTableLength).putByteArray(this.lineNumberTable.data, 0, this.lineNumberTable.length);
            }

            if (this.localVariableTable != null) {
               var1.putShort(this.symbolTable.addConstantUtf8("LocalVariableTable")).putInt(this.localVariableTable.length + 2).putShort(this.localVariableTableLength).putByteArray(this.localVariableTable.data, 0, this.localVariableTable.length);
            }

            if (this.localVariableTypeTable != null) {
               var1.putShort(this.symbolTable.addConstantUtf8("LocalVariableTypeTable")).putInt(this.localVariableTypeTable.length + 2).putShort(this.localVariableTypeTableLength).putByteArray(this.localVariableTypeTable.data, 0, this.localVariableTypeTable.length);
            }

            var11 = this.lastCodeRuntimeVisibleTypeAnnotation;
            if (var11 != null) {
               var11.putAnnotations(this.symbolTable.addConstantUtf8("RuntimeVisibleTypeAnnotations"), var1);
            }

            var11 = this.lastCodeRuntimeInvisibleTypeAnnotation;
            if (var11 != null) {
               var11.putAnnotations(this.symbolTable.addConstantUtf8("RuntimeInvisibleTypeAnnotations"), var1);
            }

            var6 = this.firstCodeAttribute;
            if (var6 != null) {
               var6.putAttributes(this.symbolTable, this.code.data, this.code.length, this.maxStack, this.maxLocals, var1);
            }
         }

         if (this.numberOfExceptions > 0) {
            var1.putShort(this.symbolTable.addConstantUtf8("Exceptions")).putInt(this.numberOfExceptions * 2 + 2).putShort(this.numberOfExceptions);
            int[] var14 = this.exceptionIndexTable;
            var3 = var14.length;

            for(var2 = 0; var2 < var3; ++var2) {
               var1.putShort(var14[var2]);
            }
         }

         Attribute.putAttributes(this.symbolTable, this.accessFlags, this.signatureIndex, var1);
         AnnotationWriter.putAnnotations(this.symbolTable, this.lastRuntimeVisibleAnnotation, this.lastRuntimeInvisibleAnnotation, this.lastRuntimeVisibleTypeAnnotation, this.lastRuntimeInvisibleTypeAnnotation, var1);
         AnnotationWriter[] var15;
         if (this.lastRuntimeVisibleParameterAnnotations != null) {
            var9 = this.symbolTable.addConstantUtf8("RuntimeVisibleParameterAnnotations");
            var15 = this.lastRuntimeVisibleParameterAnnotations;
            var3 = this.visibleAnnotableParameterCount;
            var2 = var3;
            if (var3 == 0) {
               var2 = var15.length;
            }

            AnnotationWriter.putParameterAnnotations(var9, var15, var2, var1);
         }

         if (this.lastRuntimeInvisibleParameterAnnotations != null) {
            var9 = this.symbolTable.addConstantUtf8("RuntimeInvisibleParameterAnnotations");
            var15 = this.lastRuntimeInvisibleParameterAnnotations;
            var3 = this.invisibleAnnotableParameterCount;
            var2 = var3;
            if (var3 == 0) {
               var2 = var15.length;
            }

            AnnotationWriter.putParameterAnnotations(var9, var15, var2, var1);
         }

         if (this.defaultValue != null) {
            var1.putShort(this.symbolTable.addConstantUtf8("AnnotationDefault")).putInt(this.defaultValue.length).putByteArray(this.defaultValue.data, 0, this.defaultValue.length);
         }

         if (this.parameters != null) {
            var1.putShort(this.symbolTable.addConstantUtf8("MethodParameters")).putInt(this.parameters.length + 1).putByte(this.parametersCount).putByteArray(this.parameters.data, 0, this.parameters.length);
         }

         var6 = this.firstAttribute;
         if (var6 != null) {
            var6.putAttributes(this.symbolTable, var1);
         }

      }
   }

   void setMethodAttributesSource(int var1, int var2) {
      this.sourceOffset = var1 + 6;
      this.sourceLength = var2 - 6;
   }

   void visitAbstractType(int var1, int var2) {
      this.currentFrame[var1] = var2;
   }

   public void visitAnnotableParameterCount(int var1, boolean var2) {
      if (var2) {
         this.visibleAnnotableParameterCount = var1;
      } else {
         this.invisibleAnnotableParameterCount = var1;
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

   public AnnotationVisitor visitAnnotationDefault() {
      ByteVector var1 = new ByteVector();
      this.defaultValue = var1;
      return new AnnotationWriter(this.symbolTable, false, var1, (AnnotationWriter)null);
   }

   public void visitAttribute(Attribute var1) {
      if (var1.isCodeAttribute()) {
         var1.nextAttribute = this.firstCodeAttribute;
         this.firstCodeAttribute = var1;
      } else {
         var1.nextAttribute = this.firstAttribute;
         this.firstAttribute = var1;
      }

   }

   public void visitCode() {
   }

   public void visitEnd() {
   }

   public void visitFieldInsn(int var1, String var2, String var3, String var4) {
      this.lastBytecodeOffset = this.code.length;
      Symbol var10 = this.symbolTable.addConstantFieldref(var2, var3, var4);
      this.code.put12(var1, var10.index);
      Label var12 = this.currentBasicBlock;
      if (var12 != null) {
         int var6 = this.compute;
         int var5 = 0;
         if (var6 != 4 && var6 != 3) {
            label51: {
               char var8 = var4.charAt(0);
               int var7 = 1;
               byte var13 = -2;
               byte var9;
               byte var11;
               switch (var1) {
                  case 178:
                     label44: {
                        var5 = this.relativeStackSize;
                        if (var8 != 'D') {
                           var9 = (byte)var7;
                           if (var8 != 'J') {
                              break label44;
                           }
                        }

                        var9 = 2;
                     }

                     var1 = var5 + var9;
                     break label51;
                  case 179:
                     var7 = this.relativeStackSize;
                     var5 = var7;
                     var11 = var13;
                     if (var8 != 'D') {
                        if (var8 == 'J') {
                           var5 = var7;
                           var11 = var13;
                        } else {
                           var11 = -1;
                           var5 = var7;
                        }
                     }
                     break;
                  case 180:
                     label39: {
                        var6 = this.relativeStackSize;
                        if (var8 != 'D') {
                           var9 = (byte)var5;
                           if (var8 != 'J') {
                              break label39;
                           }
                        }

                        var9 = 1;
                     }

                     var1 = var6 + var9;
                     break label51;
                  default:
                     label49: {
                        var7 = this.relativeStackSize;
                        if (var8 != 'D') {
                           var5 = var7;
                           var11 = var13;
                           if (var8 != 'J') {
                              break label49;
                           }
                        }

                        var11 = -3;
                        var5 = var7;
                     }
               }

               var1 = var5 + var11;
            }

            if (var1 > this.maxRelativeStackSize) {
               this.maxRelativeStackSize = var1;
            }

            this.relativeStackSize = var1;
         } else {
            var12.frame.execute(var1, 0, var10, this.symbolTable);
         }
      }

   }

   public void visitFrame(int var1, int var2, Object[] var3, int var4, Object[] var5) {
      int var6 = this.compute;
      if (var6 != 4) {
         byte var7 = 0;
         if (var6 == 3) {
            if (this.currentBasicBlock.frame == null) {
               Label var10 = this.currentBasicBlock;
               var10.frame = new CurrentFrame(var10);
               this.currentBasicBlock.frame.setInputFrameFromDescriptor(this.symbolTable, this.accessFlags, this.descriptor, var2);
               this.currentBasicBlock.frame.accept(this);
            } else {
               if (var1 == -1) {
                  this.currentBasicBlock.frame.setInputFrameFromApiFormat(this.symbolTable, var2, var3, var4, var5);
               }

               this.currentBasicBlock.frame.accept(this);
            }
         } else if (var1 == -1) {
            if (this.previousFrame == null) {
               var1 = Type.getArgumentsAndReturnSizes(this.descriptor);
               Frame var9 = new Frame(new Label());
               var9.setInputFrameFromDescriptor(this.symbolTable, this.accessFlags, this.descriptor, var1 >> 2);
               var9.accept(this);
            }

            this.currentLocals = var2;
            var1 = this.visitFrameStart(this.code.length, var2, var4);

            for(var6 = 0; var6 < var2; ++var1) {
               this.currentFrame[var1] = Frame.getAbstractTypeFromApiFormat(this.symbolTable, var3[var6]);
               ++var6;
            }

            for(var2 = 0; var2 < var4; ++var1) {
               this.currentFrame[var1] = Frame.getAbstractTypeFromApiFormat(this.symbolTable, var5[var2]);
               ++var2;
            }

            this.visitFrameEnd();
         } else {
            if (this.symbolTable.getMajorVersion() < 50) {
               throw new IllegalArgumentException("Class versions V1_5 or less must use F_NEW frames.");
            }

            if (this.stackMapTableEntries == null) {
               this.stackMapTableEntries = new ByteVector();
               var6 = this.code.length;
            } else {
               int var8 = this.code.length - this.previousFrameOffset - 1;
               var6 = var8;
               if (var8 < 0) {
                  if (var1 == 3) {
                     return;
                  }

                  throw new IllegalStateException();
               }
            }

            if (var1 != 0) {
               if (var1 != 1) {
                  if (var1 != 2) {
                     if (var1 != 3) {
                        if (var1 != 4) {
                           throw new IllegalArgumentException();
                        }

                        if (var6 < 64) {
                           this.stackMapTableEntries.putByte(var6 + 64);
                        } else {
                           this.stackMapTableEntries.putByte(247).putShort(var6);
                        }

                        this.putFrameType(var5[0]);
                     } else if (var6 < 64) {
                        this.stackMapTableEntries.putByte(var6);
                     } else {
                        this.stackMapTableEntries.putByte(251).putShort(var6);
                     }
                  } else {
                     this.currentLocals -= var2;
                     this.stackMapTableEntries.putByte(251 - var2).putShort(var6);
                  }
               } else {
                  this.currentLocals += var2;
                  this.stackMapTableEntries.putByte(var2 + 251).putShort(var6);

                  for(var1 = 0; var1 < var2; ++var1) {
                     this.putFrameType(var3[var1]);
                  }
               }
            } else {
               this.currentLocals = var2;
               this.stackMapTableEntries.putByte(255).putShort(var6).putShort(var2);

               for(var1 = 0; var1 < var2; ++var1) {
                  this.putFrameType(var3[var1]);
               }

               this.stackMapTableEntries.putShort(var4);

               for(var1 = 0; var1 < var4; ++var1) {
                  this.putFrameType(var5[var1]);
               }
            }

            this.previousFrameOffset = this.code.length;
            ++this.stackMapTableNumberOfEntries;
         }

         if (this.compute == 2) {
            this.relativeStackSize = var4;

            for(var1 = var7; var1 < var4; ++var1) {
               if (var5[var1] == Opcodes.LONG || var5[var1] == Opcodes.DOUBLE) {
                  ++this.relativeStackSize;
               }
            }

            var1 = this.relativeStackSize;
            if (var1 > this.maxRelativeStackSize) {
               this.maxRelativeStackSize = var1;
            }
         }

         this.maxStack = Math.max(this.maxStack, var4);
         this.maxLocals = Math.max(this.maxLocals, this.currentLocals);
      }
   }

   void visitFrameEnd() {
      if (this.previousFrame != null) {
         if (this.stackMapTableEntries == null) {
            this.stackMapTableEntries = new ByteVector();
         }

         this.putFrame();
         ++this.stackMapTableNumberOfEntries;
      }

      this.previousFrame = this.currentFrame;
      this.currentFrame = null;
   }

   int visitFrameStart(int var1, int var2, int var3) {
      int var4 = var2 + 3 + var3;
      int[] var5 = this.currentFrame;
      if (var5 == null || var5.length < var4) {
         this.currentFrame = new int[var4];
      }

      var5 = this.currentFrame;
      var5[0] = var1;
      var5[1] = var2;
      var5[2] = var3;
      return 3;
   }

   public void visitIincInsn(int var1, int var2) {
      this.lastBytecodeOffset = this.code.length;
      if (var1 <= 255 && var2 <= 127 && var2 >= -128) {
         this.code.putByte(132).put11(var1, var2);
      } else {
         this.code.putByte(196).put12(132, var1).putShort(var2);
      }

      Label var3 = this.currentBasicBlock;
      if (var3 != null) {
         var2 = this.compute;
         if (var2 == 4 || var2 == 3) {
            var3.frame.execute(132, var1, (Symbol)null, (SymbolTable)null);
         }
      }

      if (this.compute != 0) {
         ++var1;
         if (var1 > this.maxLocals) {
            this.maxLocals = var1;
         }
      }

   }

   public void visitInsn(int var1) {
      this.lastBytecodeOffset = this.code.length;
      this.code.putByte(var1);
      Label var3 = this.currentBasicBlock;
      if (var3 != null) {
         int var2 = this.compute;
         if (var2 != 4 && var2 != 3) {
            var2 = this.relativeStackSize + STACK_SIZE_DELTA[var1];
            if (var2 > this.maxRelativeStackSize) {
               this.maxRelativeStackSize = var2;
            }

            this.relativeStackSize = var2;
         } else {
            var3.frame.execute(var1, 0, (Symbol)null, (SymbolTable)null);
         }

         if (var1 >= 172 && var1 <= 177 || var1 == 191) {
            this.endCurrentBasicBlockWithNoSuccessor();
         }
      }

   }

   public AnnotationVisitor visitInsnAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      AnnotationWriter var5;
      if (var4) {
         var5 = AnnotationWriter.create(this.symbolTable, var1 & -16776961 | this.lastBytecodeOffset << 8, var2, var3, this.lastCodeRuntimeVisibleTypeAnnotation);
         this.lastCodeRuntimeVisibleTypeAnnotation = var5;
         return var5;
      } else {
         var5 = AnnotationWriter.create(this.symbolTable, var1 & -16776961 | this.lastBytecodeOffset << 8, var2, var3, this.lastCodeRuntimeInvisibleTypeAnnotation);
         this.lastCodeRuntimeInvisibleTypeAnnotation = var5;
         return var5;
      }
   }

   public void visitIntInsn(int var1, int var2) {
      this.lastBytecodeOffset = this.code.length;
      if (var1 == 17) {
         this.code.put12(var1, var2);
      } else {
         this.code.put11(var1, var2);
      }

      Label var4 = this.currentBasicBlock;
      if (var4 != null) {
         int var3 = this.compute;
         if (var3 != 4 && var3 != 3) {
            if (var1 != 188) {
               var1 = this.relativeStackSize + 1;
               if (var1 > this.maxRelativeStackSize) {
                  this.maxRelativeStackSize = var1;
               }

               this.relativeStackSize = var1;
            }
         } else {
            var4.frame.execute(var1, var2, (Symbol)null, (SymbolTable)null);
         }
      }

   }

   public void visitInvokeDynamicInsn(String var1, String var2, Handle var3, Object... var4) {
      this.lastBytecodeOffset = this.code.length;
      Symbol var7 = this.symbolTable.addConstantInvokeDynamic(var1, var2, var3, var4);
      this.code.put12(186, var7.index);
      this.code.putShort(0);
      Label var6 = this.currentBasicBlock;
      if (var6 != null) {
         int var5 = this.compute;
         if (var5 != 4 && var5 != 3) {
            var5 = var7.getArgumentsAndReturnSizes();
            var5 = this.relativeStackSize + (var5 & 3) - (var5 >> 2) + 1;
            if (var5 > this.maxRelativeStackSize) {
               this.maxRelativeStackSize = var5;
            }

            this.relativeStackSize = var5;
         } else {
            var6.frame.execute(186, 0, var7, this.symbolTable);
         }
      }

   }

   public void visitJumpInsn(int var1, Label var2) {
      this.lastBytecodeOffset = this.code.length;
      int var3;
      if (var1 >= 200) {
         var3 = var1 - 33;
      } else {
         var3 = var1;
      }

      ByteVector var5;
      boolean var7;
      if ((var2.flags & 4) != 0 && var2.bytecodeOffset - this.code.length < -32768) {
         label67: {
            if (var3 == 167) {
               this.code.putByte(200);
            } else {
               if (var3 != 168) {
                  var5 = this.code;
                  if (var3 >= 198) {
                     var1 = var3 ^ 1;
                  } else {
                     var1 = (var3 + 1 ^ 1) - 1;
                  }

                  var5.putByte(var1);
                  this.code.putShort(8);
                  this.code.putByte(220);
                  this.hasAsmInstructions = true;
                  var7 = true;
                  break label67;
               }

               this.code.putByte(201);
            }

            var7 = false;
         }

         var5 = this.code;
         var2.put(var5, var5.length - 1, true);
      } else {
         if (var3 != var1) {
            this.code.putByte(var1);
            var5 = this.code;
            var2.put(var5, var5.length - 1, true);
         } else {
            this.code.putByte(var3);
            var5 = this.code;
            var2.put(var5, var5.length - 1, false);
         }

         var7 = false;
      }

      Label var6 = this.currentBasicBlock;
      if (var6 != null) {
         int var4 = this.compute;
         var5 = null;
         if (var4 == 4) {
            var6.frame.execute(var3, 0, (Symbol)null, (SymbolTable)null);
            var6 = var2.getCanonicalInstance();
            var6.flags = (short)(var6.flags | 2);
            this.addSuccessorToCurrentBasicBlock(0, var2);
            var2 = var5;
            if (var3 != 167) {
               var2 = new Label();
            }
         } else if (var4 == 3) {
            var6.frame.execute(var3, 0, (Symbol)null, (SymbolTable)null);
            var2 = var5;
         } else if (var4 == 2) {
            this.relativeStackSize += STACK_SIZE_DELTA[var3];
            var2 = var5;
         } else if (var3 == 168) {
            if ((var2.flags & 32) == 0) {
               var2.flags = (short)(var2.flags | 32);
               this.hasSubroutines = true;
            }

            Label var8 = this.currentBasicBlock;
            var8.flags = (short)(var8.flags | 16);
            this.addSuccessorToCurrentBasicBlock(this.relativeStackSize + 1, var2);
            var2 = new Label();
         } else {
            var4 = this.relativeStackSize + STACK_SIZE_DELTA[var3];
            this.relativeStackSize = var4;
            this.addSuccessorToCurrentBasicBlock(var4, var2);
            var2 = var5;
         }

         if (var2 != null) {
            if (var7) {
               var2.flags = (short)(var2.flags | 2);
            }

            this.visitLabel(var2);
         }

         if (var3 == 167) {
            this.endCurrentBasicBlockWithNoSuccessor();
         }
      }

   }

   public void visitLabel(Label var1) {
      this.hasAsmInstructions |= var1.resolve(this.code.data, this.code.length);
      if ((var1.flags & 1) == 0) {
         int var2 = this.compute;
         Label var3;
         if (var2 == 4) {
            if (this.currentBasicBlock != null) {
               if (var1.bytecodeOffset == this.currentBasicBlock.bytecodeOffset) {
                  var3 = this.currentBasicBlock;
                  var3.flags = (short)(var3.flags | var1.flags & 2);
                  var1.frame = this.currentBasicBlock.frame;
                  return;
               }

               this.addSuccessorToCurrentBasicBlock(0, var1);
            }

            if (this.lastBasicBlock != null) {
               if (var1.bytecodeOffset == this.lastBasicBlock.bytecodeOffset) {
                  var3 = this.lastBasicBlock;
                  var3.flags = (short)(var3.flags | var1.flags & 2);
                  var1.frame = this.lastBasicBlock.frame;
                  this.currentBasicBlock = this.lastBasicBlock;
                  return;
               }

               this.lastBasicBlock.nextBasicBlock = var1;
            }

            this.lastBasicBlock = var1;
            this.currentBasicBlock = var1;
            var1.frame = new Frame(var1);
         } else if (var2 == 3) {
            var3 = this.currentBasicBlock;
            if (var3 == null) {
               this.currentBasicBlock = var1;
            } else {
               var3.frame.owner = var1;
            }
         } else if (var2 == 1) {
            var3 = this.currentBasicBlock;
            if (var3 != null) {
               var3.outputStackMax = (short)this.maxRelativeStackSize;
               this.addSuccessorToCurrentBasicBlock(this.relativeStackSize, var1);
            }

            this.currentBasicBlock = var1;
            this.relativeStackSize = 0;
            this.maxRelativeStackSize = 0;
            var3 = this.lastBasicBlock;
            if (var3 != null) {
               var3.nextBasicBlock = var1;
            }

            this.lastBasicBlock = var1;
         } else if (var2 == 2 && this.currentBasicBlock == null) {
            this.currentBasicBlock = var1;
         }

      }
   }

   public void visitLdcInsn(Object var1) {
      int var2;
      byte var3;
      int var4;
      Symbol var5;
      boolean var8;
      label50: {
         label49: {
            this.lastBytecodeOffset = this.code.length;
            var5 = this.symbolTable.addConstant(var1);
            var4 = var5.index;
            var2 = var5.tag;
            var3 = 1;
            if (var2 != 5 && var5.tag != 6) {
               if (var5.tag != 17) {
                  break label49;
               }

               char var7 = var5.value.charAt(0);
               if (var7 != 'J' && var7 != 'D') {
                  break label49;
               }
            }

            var8 = true;
            break label50;
         }

         var8 = false;
      }

      if (var8) {
         this.code.put12(20, var4);
      } else if (var4 >= 256) {
         this.code.put12(19, var4);
      } else {
         this.code.put11(18, var4);
      }

      Label var6 = this.currentBasicBlock;
      if (var6 != null) {
         var4 = this.compute;
         if (var4 != 4 && var4 != 3) {
            var4 = this.relativeStackSize;
            if (var8) {
               var3 = 2;
            }

            var2 = var4 + var3;
            if (var2 > this.maxRelativeStackSize) {
               this.maxRelativeStackSize = var2;
            }

            this.relativeStackSize = var2;
         } else {
            var6.frame.execute(18, 0, var5, this.symbolTable);
         }
      }

   }

   public void visitLineNumber(int var1, Label var2) {
      if (this.lineNumberTable == null) {
         this.lineNumberTable = new ByteVector();
      }

      ++this.lineNumberTableLength;
      this.lineNumberTable.putShort(var2.bytecodeOffset);
      this.lineNumberTable.putShort(var1);
   }

   public void visitLocalVariable(String var1, String var2, String var3, Label var4, Label var5, int var6) {
      byte var7 = 1;
      if (var3 != null) {
         if (this.localVariableTypeTable == null) {
            this.localVariableTypeTable = new ByteVector();
         }

         ++this.localVariableTypeTableLength;
         this.localVariableTypeTable.putShort(var4.bytecodeOffset).putShort(var5.bytecodeOffset - var4.bytecodeOffset).putShort(this.symbolTable.addConstantUtf8(var1)).putShort(this.symbolTable.addConstantUtf8(var3)).putShort(var6);
      }

      if (this.localVariableTable == null) {
         this.localVariableTable = new ByteVector();
      }

      ++this.localVariableTableLength;
      this.localVariableTable.putShort(var4.bytecodeOffset).putShort(var5.bytecodeOffset - var4.bytecodeOffset).putShort(this.symbolTable.addConstantUtf8(var1)).putShort(this.symbolTable.addConstantUtf8(var2)).putShort(var6);
      if (this.compute != 0) {
         char var8 = var2.charAt(0);
         if (var8 == 'J' || var8 == 'D') {
            var7 = 2;
         }

         var6 += var7;
         if (var6 > this.maxLocals) {
            this.maxLocals = var6;
         }
      }

   }

   public AnnotationVisitor visitLocalVariableAnnotation(int var1, TypePath var2, Label[] var3, Label[] var4, int[] var5, String var6, boolean var7) {
      ByteVector var8 = new ByteVector();
      var8.putByte(var1 >>> 24).putShort(var3.length);

      for(var1 = 0; var1 < var3.length; ++var1) {
         var8.putShort(var3[var1].bytecodeOffset).putShort(var4[var1].bytecodeOffset - var3[var1].bytecodeOffset).putShort(var5[var1]);
      }

      TypePath.put(var2, var8);
      var8.putShort(this.symbolTable.addConstantUtf8(var6)).putShort(0);
      AnnotationWriter var9;
      if (var7) {
         var9 = new AnnotationWriter(this.symbolTable, true, var8, this.lastCodeRuntimeVisibleTypeAnnotation);
         this.lastCodeRuntimeVisibleTypeAnnotation = var9;
         return var9;
      } else {
         var9 = new AnnotationWriter(this.symbolTable, true, var8, this.lastCodeRuntimeInvisibleTypeAnnotation);
         this.lastCodeRuntimeInvisibleTypeAnnotation = var9;
         return var9;
      }
   }

   public void visitLookupSwitchInsn(Label var1, int[] var2, Label[] var3) {
      this.lastBytecodeOffset = this.code.length;
      ByteVector var6 = this.code.putByte(171);
      int var5 = this.code.length;
      int var4 = 0;
      var6.putByteArray((byte[])null, 0, (4 - var5 % 4) % 4);
      var1.put(this.code, this.lastBytecodeOffset, true);
      this.code.putInt(var3.length);

      while(var4 < var3.length) {
         this.code.putInt(var2[var4]);
         var3[var4].put(this.code, this.lastBytecodeOffset, true);
         ++var4;
      }

      this.visitSwitchInsn(var1, var3);
   }

   public void visitMaxs(int var1, int var2) {
      int var3 = this.compute;
      if (var3 == 4) {
         this.computeAllFrames();
      } else if (var3 == 1) {
         this.computeMaxStackAndLocal();
      } else if (var3 == 2) {
         this.maxStack = this.maxRelativeStackSize;
      } else {
         this.maxStack = var1;
         this.maxLocals = var2;
      }

   }

   public void visitMethodInsn(int var1, String var2, String var3, String var4, boolean var5) {
      this.lastBytecodeOffset = this.code.length;
      Symbol var7 = this.symbolTable.addConstantMethodref(var2, var3, var4, var5);
      if (var1 == 185) {
         this.code.put12(185, var7.index).put11(var7.getArgumentsAndReturnSizes() >> 2, 0);
      } else {
         this.code.put12(var1, var7.index);
      }

      Label var8 = this.currentBasicBlock;
      if (var8 != null) {
         int var6 = this.compute;
         if (var6 != 4 && var6 != 3) {
            var6 = var7.getArgumentsAndReturnSizes();
            var6 = (var6 & 3) - (var6 >> 2);
            if (var1 == 184) {
               var1 = this.relativeStackSize + var6 + 1;
            } else {
               var1 = this.relativeStackSize + var6;
            }

            if (var1 > this.maxRelativeStackSize) {
               this.maxRelativeStackSize = var1;
            }

            this.relativeStackSize = var1;
         } else {
            var8.frame.execute(var1, 0, var7, this.symbolTable);
         }
      }

   }

   public void visitMultiANewArrayInsn(String var1, int var2) {
      this.lastBytecodeOffset = this.code.length;
      Symbol var5 = this.symbolTable.addConstantClass(var1);
      this.code.put12(197, var5.index).putByte(var2);
      Label var4 = this.currentBasicBlock;
      if (var4 != null) {
         int var3 = this.compute;
         if (var3 != 4 && var3 != 3) {
            this.relativeStackSize += 1 - var2;
         } else {
            var4.frame.execute(197, var2, var5, this.symbolTable);
         }
      }

   }

   public void visitParameter(String var1, int var2) {
      if (this.parameters == null) {
         this.parameters = new ByteVector();
      }

      ++this.parametersCount;
      ByteVector var4 = this.parameters;
      int var3;
      if (var1 == null) {
         var3 = 0;
      } else {
         var3 = this.symbolTable.addConstantUtf8(var1);
      }

      var4.putShort(var3).putShort(var2);
   }

   public AnnotationVisitor visitParameterAnnotation(int var1, String var2, boolean var3) {
      AnnotationWriter[] var4;
      AnnotationWriter var5;
      if (var3) {
         if (this.lastRuntimeVisibleParameterAnnotations == null) {
            this.lastRuntimeVisibleParameterAnnotations = new AnnotationWriter[Type.getArgumentTypes(this.descriptor).length];
         }

         var4 = this.lastRuntimeVisibleParameterAnnotations;
         var5 = AnnotationWriter.create(this.symbolTable, var2, var4[var1]);
         var4[var1] = var5;
         return var5;
      } else {
         if (this.lastRuntimeInvisibleParameterAnnotations == null) {
            this.lastRuntimeInvisibleParameterAnnotations = new AnnotationWriter[Type.getArgumentTypes(this.descriptor).length];
         }

         var4 = this.lastRuntimeInvisibleParameterAnnotations;
         var5 = AnnotationWriter.create(this.symbolTable, var2, var4[var1]);
         var4[var1] = var5;
         return var5;
      }
   }

   public void visitTableSwitchInsn(int var1, int var2, Label var3, Label... var4) {
      this.lastBytecodeOffset = this.code.length;
      ByteVector var7 = this.code.putByte(170);
      int var6 = this.code.length;
      byte var5 = 0;
      var7.putByteArray((byte[])null, 0, (4 - var6 % 4) % 4);
      var3.put(this.code, this.lastBytecodeOffset, true);
      this.code.putInt(var1).putInt(var2);
      var2 = var4.length;

      for(var1 = var5; var1 < var2; ++var1) {
         var4[var1].put(this.code, this.lastBytecodeOffset, true);
      }

      this.visitSwitchInsn(var3, var4);
   }

   public AnnotationVisitor visitTryCatchAnnotation(int var1, TypePath var2, String var3, boolean var4) {
      AnnotationWriter var5;
      if (var4) {
         var5 = AnnotationWriter.create(this.symbolTable, var1, var2, var3, this.lastCodeRuntimeVisibleTypeAnnotation);
         this.lastCodeRuntimeVisibleTypeAnnotation = var5;
         return var5;
      } else {
         var5 = AnnotationWriter.create(this.symbolTable, var1, var2, var3, this.lastCodeRuntimeInvisibleTypeAnnotation);
         this.lastCodeRuntimeInvisibleTypeAnnotation = var5;
         return var5;
      }
   }

   public void visitTryCatchBlock(Label var1, Label var2, Label var3, String var4) {
      int var5;
      if (var4 != null) {
         var5 = this.symbolTable.addConstantClass(var4).index;
      } else {
         var5 = 0;
      }

      Handler var6 = new Handler(var1, var2, var3, var5, var4);
      if (this.firstHandler == null) {
         this.firstHandler = var6;
      } else {
         this.lastHandler.nextHandler = var6;
      }

      this.lastHandler = var6;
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

   public void visitTypeInsn(int var1, String var2) {
      this.lastBytecodeOffset = this.code.length;
      Symbol var5 = this.symbolTable.addConstantClass(var2);
      this.code.put12(var1, var5.index);
      Label var4 = this.currentBasicBlock;
      if (var4 != null) {
         int var3 = this.compute;
         if (var3 != 4 && var3 != 3) {
            if (var1 == 187) {
               var1 = this.relativeStackSize + 1;
               if (var1 > this.maxRelativeStackSize) {
                  this.maxRelativeStackSize = var1;
               }

               this.relativeStackSize = var1;
            }
         } else {
            var4.frame.execute(var1, this.lastBytecodeOffset, var5, this.symbolTable);
         }
      }

   }

   public void visitVarInsn(int var1, int var2) {
      this.lastBytecodeOffset = this.code.length;
      int var3;
      if (var2 < 4 && var1 != 169) {
         if (var1 < 54) {
            var3 = (var1 - 21 << 2) + 26;
         } else {
            var3 = (var1 - 54 << 2) + 59;
         }

         this.code.putByte(var3 + var2);
      } else if (var2 >= 256) {
         this.code.putByte(196).put12(var1, var2);
      } else {
         this.code.put11(var1, var2);
      }

      Label var4 = this.currentBasicBlock;
      if (var4 != null) {
         var3 = this.compute;
         if (var3 != 4 && var3 != 3) {
            if (var1 == 169) {
               var4.flags = (short)(var4.flags | 64);
               this.currentBasicBlock.outputStackSize = (short)this.relativeStackSize;
               this.endCurrentBasicBlockWithNoSuccessor();
            } else {
               var3 = this.relativeStackSize + STACK_SIZE_DELTA[var1];
               if (var3 > this.maxRelativeStackSize) {
                  this.maxRelativeStackSize = var3;
               }

               this.relativeStackSize = var3;
            }
         } else {
            var4.frame.execute(var1, var2, (Symbol)null, (SymbolTable)null);
         }
      }

      var3 = this.compute;
      if (var3 != 0) {
         if (var1 != 22 && var1 != 24 && var1 != 55 && var1 != 57) {
            ++var2;
         } else {
            var2 += 2;
         }

         if (var2 > this.maxLocals) {
            this.maxLocals = var2;
         }
      }

      if (var1 >= 54 && var3 == 4 && this.firstHandler != null) {
         this.visitLabel(new Label());
      }

   }
}
