package net.bytebuddy.jar.asm;

final class AnnotationWriter extends AnnotationVisitor {
   private final ByteVector annotation;
   private AnnotationWriter nextAnnotation;
   private int numElementValuePairs;
   private final int numElementValuePairsOffset;
   private final AnnotationWriter previousAnnotation;
   private final SymbolTable symbolTable;
   private final boolean useNamedValues;

   AnnotationWriter(SymbolTable var1, boolean var2, ByteVector var3, AnnotationWriter var4) {
      super(589824);
      this.symbolTable = var1;
      this.useNamedValues = var2;
      this.annotation = var3;
      int var5;
      if (var3.length == 0) {
         var5 = -1;
      } else {
         var5 = var3.length - 2;
      }

      this.numElementValuePairsOffset = var5;
      this.previousAnnotation = var4;
      if (var4 != null) {
         var4.nextAnnotation = this;
      }

   }

   static int computeAnnotationsSize(AnnotationWriter var0, AnnotationWriter var1, AnnotationWriter var2, AnnotationWriter var3) {
      int var5 = 0;
      if (var0 != null) {
         var5 = 0 + var0.computeAnnotationsSize("RuntimeVisibleAnnotations");
      }

      int var4 = var5;
      if (var1 != null) {
         var4 = var5 + var1.computeAnnotationsSize("RuntimeInvisibleAnnotations");
      }

      var5 = var4;
      if (var2 != null) {
         var5 = var4 + var2.computeAnnotationsSize("RuntimeVisibleTypeAnnotations");
      }

      var4 = var5;
      if (var3 != null) {
         var4 = var5 + var3.computeAnnotationsSize("RuntimeInvisibleTypeAnnotations");
      }

      return var4;
   }

   static int computeParameterAnnotationsSize(String var0, AnnotationWriter[] var1, int var2) {
      int var4 = var2 * 2 + 7;

      for(int var3 = 0; var3 < var2; ++var3) {
         AnnotationWriter var6 = var1[var3];
         int var5;
         if (var6 == null) {
            var5 = 0;
         } else {
            var5 = var6.computeAnnotationsSize(var0) - 8;
         }

         var4 += var5;
      }

      return var4;
   }

   static AnnotationWriter create(SymbolTable var0, int var1, TypePath var2, String var3, AnnotationWriter var4) {
      ByteVector var5 = new ByteVector();
      TypeReference.putTarget(var1, var5);
      TypePath.put(var2, var5);
      var5.putShort(var0.addConstantUtf8(var3)).putShort(0);
      return new AnnotationWriter(var0, true, var5, var4);
   }

   static AnnotationWriter create(SymbolTable var0, String var1, AnnotationWriter var2) {
      ByteVector var3 = new ByteVector();
      var3.putShort(var0.addConstantUtf8(var1)).putShort(0);
      return new AnnotationWriter(var0, true, var3, var2);
   }

   static void putAnnotations(SymbolTable var0, AnnotationWriter var1, AnnotationWriter var2, AnnotationWriter var3, AnnotationWriter var4, ByteVector var5) {
      if (var1 != null) {
         var1.putAnnotations(var0.addConstantUtf8("RuntimeVisibleAnnotations"), var5);
      }

      if (var2 != null) {
         var2.putAnnotations(var0.addConstantUtf8("RuntimeInvisibleAnnotations"), var5);
      }

      if (var3 != null) {
         var3.putAnnotations(var0.addConstantUtf8("RuntimeVisibleTypeAnnotations"), var5);
      }

      if (var4 != null) {
         var4.putAnnotations(var0.addConstantUtf8("RuntimeInvisibleTypeAnnotations"), var5);
      }

   }

   static void putParameterAnnotations(int var0, AnnotationWriter[] var1, int var2, ByteVector var3) {
      int var5 = var2 * 2 + 1;

      int var4;
      AnnotationWriter var7;
      for(var4 = 0; var4 < var2; ++var4) {
         var7 = var1[var4];
         int var6;
         if (var7 == null) {
            var6 = 0;
         } else {
            var6 = var7.computeAnnotationsSize((String)null) - 8;
         }

         var5 += var6;
      }

      var3.putShort(var0);
      var3.putInt(var5);
      var3.putByte(var2);

      for(var0 = 0; var0 < var2; ++var0) {
         var7 = var1[var0];
         AnnotationWriter var8 = null;

         AnnotationWriter var9;
         for(var4 = 0; var7 != null; var7 = var9) {
            var7.visitEnd();
            ++var4;
            var9 = var7.previousAnnotation;
            var8 = var7;
         }

         var3.putShort(var4);

         while(var8 != null) {
            var3.putByteArray(var8.annotation.data, 0, var8.annotation.length);
            var8 = var8.nextAnnotation;
         }
      }

   }

   int computeAnnotationsSize(String var1) {
      if (var1 != null) {
         this.symbolTable.addConstantUtf8(var1);
      }

      int var2 = 8;

      for(AnnotationWriter var3 = this; var3 != null; var3 = var3.previousAnnotation) {
         var2 += var3.annotation.length;
      }

      return var2;
   }

   void putAnnotations(int var1, ByteVector var2) {
      int var4 = 2;
      int var3 = 0;
      AnnotationWriter var6 = null;

      AnnotationWriter var7;
      for(AnnotationWriter var5 = this; var5 != null; var5 = var7) {
         var5.visitEnd();
         var4 += var5.annotation.length;
         ++var3;
         var7 = var5.previousAnnotation;
         var6 = var5;
      }

      var2.putShort(var1);
      var2.putInt(var4);
      var2.putShort(var3);

      while(var6 != null) {
         var2.putByteArray(var6.annotation.data, 0, var6.annotation.length);
         var6 = var6.nextAnnotation;
      }

   }

   public void visit(String var1, Object var2) {
      ++this.numElementValuePairs;
      if (this.useNamedValues) {
         this.annotation.putShort(this.symbolTable.addConstantUtf8(var1));
      }

      if (var2 instanceof String) {
         this.annotation.put12(115, this.symbolTable.addConstantUtf8((String)var2));
      } else if (var2 instanceof Byte) {
         this.annotation.put12(66, this.symbolTable.addConstantInteger((Byte)var2).index);
      } else {
         int var6;
         if (var2 instanceof Boolean) {
            var6 = (Boolean)var2;
            this.annotation.put12(90, this.symbolTable.addConstantInteger(var6).index);
         } else if (var2 instanceof Character) {
            this.annotation.put12(67, this.symbolTable.addConstantInteger((Character)var2).index);
         } else if (var2 instanceof Short) {
            this.annotation.put12(83, this.symbolTable.addConstantInteger((Short)var2).index);
         } else if (var2 instanceof Type) {
            this.annotation.put12(99, this.symbolTable.addConstantUtf8(((Type)var2).getDescriptor()));
         } else {
            boolean var16 = var2 instanceof byte[];
            int var7 = 0;
            int var8 = 0;
            var6 = 0;
            byte var13 = 0;
            byte var12 = 0;
            byte var11 = 0;
            byte var10 = 0;
            byte var9 = 0;
            short var27;
            if (var16) {
               byte[] var17 = (byte[])var2;
               this.annotation.put12(91, var17.length);
               var7 = var17.length;

               for(var6 = var9; var6 < var7; ++var6) {
                  var27 = var17[var6];
                  this.annotation.put12(66, this.symbolTable.addConstantInteger(var27).index);
               }
            } else if (var2 instanceof boolean[]) {
               boolean[] var18 = (boolean[])var2;
               this.annotation.put12(91, var18.length);
               var8 = var18.length;

               for(var6 = var7; var6 < var8; ++var6) {
                  byte var26 = var18[var6];
                  this.annotation.put12(90, this.symbolTable.addConstantInteger(var26).index);
               }
            } else if (var2 instanceof short[]) {
               short[] var19 = (short[])var2;
               this.annotation.put12(91, var19.length);
               var7 = var19.length;

               for(var6 = var8; var6 < var7; ++var6) {
                  var27 = var19[var6];
                  this.annotation.put12(83, this.symbolTable.addConstantInteger(var27).index);
               }
            } else if (var2 instanceof char[]) {
               char[] var20 = (char[])var2;
               this.annotation.put12(91, var20.length);

               for(var7 = var20.length; var6 < var7; ++var6) {
                  char var28 = var20[var6];
                  this.annotation.put12(67, this.symbolTable.addConstantInteger(var28).index);
               }
            } else if (var2 instanceof int[]) {
               int[] var21 = (int[])var2;
               this.annotation.put12(91, var21.length);
               var7 = var21.length;

               for(var6 = var13; var6 < var7; ++var6) {
                  var8 = var21[var6];
                  this.annotation.put12(73, this.symbolTable.addConstantInteger(var8).index);
               }
            } else if (var2 instanceof long[]) {
               long[] var22 = (long[])var2;
               this.annotation.put12(91, var22.length);
               var7 = var22.length;

               for(var6 = var12; var6 < var7; ++var6) {
                  long var14 = var22[var6];
                  this.annotation.put12(74, this.symbolTable.addConstantLong(var14).index);
               }
            } else if (var2 instanceof float[]) {
               float[] var23 = (float[])var2;
               this.annotation.put12(91, var23.length);
               var7 = var23.length;

               for(var6 = var11; var6 < var7; ++var6) {
                  float var5 = var23[var6];
                  this.annotation.put12(70, this.symbolTable.addConstantFloat(var5).index);
               }
            } else if (var2 instanceof double[]) {
               double[] var24 = (double[])var2;
               this.annotation.put12(91, var24.length);
               var7 = var24.length;

               for(var6 = var10; var6 < var7; ++var6) {
                  double var3 = var24[var6];
                  this.annotation.put12(68, this.symbolTable.addConstantDouble(var3).index);
               }
            } else {
               Symbol var25 = this.symbolTable.addConstant(var2);
               this.annotation.put12(".s.IFJDCS".charAt(var25.tag), var25.index);
            }
         }
      }

   }

   public AnnotationVisitor visitAnnotation(String var1, String var2) {
      ++this.numElementValuePairs;
      if (this.useNamedValues) {
         this.annotation.putShort(this.symbolTable.addConstantUtf8(var1));
      }

      this.annotation.put12(64, this.symbolTable.addConstantUtf8(var2)).putShort(0);
      return new AnnotationWriter(this.symbolTable, true, this.annotation, (AnnotationWriter)null);
   }

   public AnnotationVisitor visitArray(String var1) {
      ++this.numElementValuePairs;
      if (this.useNamedValues) {
         this.annotation.putShort(this.symbolTable.addConstantUtf8(var1));
      }

      this.annotation.put12(91, 0);
      return new AnnotationWriter(this.symbolTable, false, this.annotation, (AnnotationWriter)null);
   }

   public void visitEnd() {
      if (this.numElementValuePairsOffset != -1) {
         byte[] var3 = this.annotation.data;
         int var1 = this.numElementValuePairsOffset;
         int var2 = this.numElementValuePairs;
         var3[var1] = (byte)(var2 >>> 8);
         var3[var1 + 1] = (byte)var2;
      }

   }

   public void visitEnum(String var1, String var2, String var3) {
      ++this.numElementValuePairs;
      if (this.useNamedValues) {
         this.annotation.putShort(this.symbolTable.addConstantUtf8(var1));
      }

      this.annotation.put12(101, this.symbolTable.addConstantUtf8(var2)).putShort(this.symbolTable.addConstantUtf8(var3));
   }
}
