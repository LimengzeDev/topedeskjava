package net.bytebuddy.jar.asm;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class ClassReader {
   static final int EXPAND_ASM_INSNS = 256;
   public static final int EXPAND_FRAMES = 8;
   private static final int INPUT_STREAM_DATA_CHUNK_SIZE = 4096;
   private static final int MAX_BUFFER_SIZE = 1048576;
   public static final int SKIP_CODE = 1;
   public static final int SKIP_DEBUG = 2;
   public static final int SKIP_FRAMES = 4;
   @Deprecated
   public final byte[] b;
   private final int[] bootstrapMethodOffsets;
   final byte[] classFileBuffer;
   private final ConstantDynamic[] constantDynamicValues;
   private final String[] constantUtf8Values;
   private final int[] cpInfoOffsets;
   public final int header;
   private final int maxStringLength;

   public ClassReader(InputStream var1) throws IOException {
      this(readStream(var1, false));
   }

   public ClassReader(String var1) throws IOException {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1.replace('.', '/'));
      var2.append(".class");
      this(readStream(ClassLoader.getSystemResourceAsStream(var2.toString()), true));
   }

   public ClassReader(byte[] var1) {
      this(var1, 0, var1.length);
   }

   public ClassReader(byte[] var1, int var2, int var3) {
      this(var1, var2, true);
   }

   ClassReader(byte[] var1, int var2, boolean var3) {
      this.classFileBuffer = var1;
      this.b = var1;
      if (var3) {
         int var4 = var2 + 6;
         if (this.readShort(var4) > 65) {
            StringBuilder var17 = new StringBuilder();
            var17.append("Unsupported class file major version ");
            var17.append(this.readShort(var4));
            throw new IllegalArgumentException(var17.toString());
         }
      }

      int var12 = this.readUnsignedShort(var2 + 8);
      this.cpInfoOffsets = new int[var12];
      this.constantUtf8Values = new String[var12];
      int var9 = var2 + 10;
      int var5 = 0;
      boolean var18 = false;
      boolean var6 = false;

      int var8;
      for(var2 = 1; var2 < var12; var9 += var8) {
         int[] var14 = this.cpInfoOffsets;
         int var10 = var2 + 1;
         int var11 = var9 + 1;
         var14[var2] = var11;
         byte var13 = var1[var9];
         var2 = 3;
         int var7 = var5;
         var8 = var10;
         switch (var13) {
            case 1:
               var11 = 3 + this.readUnsignedShort(var11);
               var7 = var5;
               var2 = var11;
               var8 = var10;
               if (var11 > var5) {
                  var7 = var11;
                  var8 = var10;
                  var2 = var11;
               }
               break;
            case 2:
            case 13:
            case 14:
            default:
               throw new IllegalArgumentException();
            case 5:
            case 6:
               var2 = 9;
               var8 = var10 + 1;
               var7 = var5;
            case 7:
            case 8:
            case 16:
            case 19:
            case 20:
               break;
            case 15:
               var2 = 4;
               var7 = var5;
               var8 = var10;
               break;
            case 17:
               var18 = true;
            case 18:
               var6 = true;
            case 3:
            case 4:
            case 9:
            case 10:
            case 11:
            case 12:
               var2 = var10;
               var8 = 5;
               continue;
         }

         var5 = var8;
         var8 = var2;
         var2 = var5;
         var5 = var7;
      }

      this.maxStringLength = var5;
      this.header = var9;
      Object var19 = null;
      ConstantDynamic[] var15;
      if (var18) {
         var15 = new ConstantDynamic[var12];
      } else {
         var15 = null;
      }

      this.constantDynamicValues = var15;
      int[] var16 = (int[])var19;
      if (var6) {
         var16 = this.readBootstrapMethodsAttribute(var5);
      }

      this.bootstrapMethodOffsets = var16;
   }

   private static int computeBufferSize(InputStream var0) throws IOException {
      int var1 = var0.available();
      return var1 < 256 ? 4096 : Math.min(var1, 1048576);
   }

   private void computeImplicitFrame(Context var1) {
      String var7 = var1.currentMethodDescriptor;
      Object[] var8 = var1.currentFrameLocalTypes;
      int var3 = var1.currentMethodAccessFlags;
      int var2 = 0;
      if ((var3 & 8) == 0) {
         if ("<init>".equals(var1.currentMethodName)) {
            var8[0] = Opcodes.UNINITIALIZED_THIS;
         } else {
            var8[0] = this.readClass(this.header + 2, var1.charBuffer);
         }

         var2 = 1;
      }

      var3 = 1;

      while(true) {
         int var5 = var3 + 1;
         char var6 = var7.charAt(var3);
         if (var6 != 'F') {
            label77: {
               if (var6 == 'L') {
                  for(var3 = var5; var7.charAt(var3) != ';'; ++var3) {
                  }

                  var8[var2] = var7.substring(var5, var3);
                  ++var2;
                  ++var3;
                  continue;
               }

               if (var6 != 'S' && var6 != 'I') {
                  if (var6 == 'J') {
                     var3 = var2 + 1;
                     var8[var2] = Opcodes.LONG;
                     var2 = var3;
                     break label77;
                  }

                  if (var6 != 'Z') {
                     int var4 = var5;
                     if (var6 == '[') {
                        while(var7.charAt(var4) == '[') {
                           ++var4;
                        }

                        var5 = var4;
                        if (var7.charAt(var4) == 'L') {
                           while(true) {
                              ++var4;
                              var5 = var4;
                              if (var7.charAt(var4) != ';') {
                                 continue;
                              }
                           }
                        }

                        var4 = var5 + 1;
                        var8[var2] = var7.substring(var3, var4);
                        var3 = var4;
                        ++var2;
                        continue;
                     }

                     switch (var6) {
                        case 'B':
                        case 'C':
                           break;
                        case 'D':
                           var3 = var2 + 1;
                           var8[var2] = Opcodes.DOUBLE;
                           var2 = var3;
                           break label77;
                        default:
                           var1.currentFrameLocalCount = var2;
                           return;
                     }
                  }
               }

               var3 = var2 + 1;
               var8[var2] = Opcodes.INTEGER;
               var2 = var3;
            }
         } else {
            var3 = var2 + 1;
            var8[var2] = Opcodes.FLOAT;
            var2 = var3;
         }

         var3 = var5;
      }
   }

   private void createDebugLabel(int var1, Label[] var2) {
      if (var2[var1] == null) {
         Label var3 = this.readLabel(var1, var2);
         var3.flags = (short)(var3.flags | 1);
      }

   }

   private Label createLabel(int var1, Label[] var2) {
      Label var3 = this.readLabel(var1, var2);
      var3.flags = (short)(var3.flags & -2);
      return var3;
   }

   private int getTypeAnnotationBytecodeOffset(int[] var1, int var2) {
      return var1 != null && var2 < var1.length && this.readByte(var1[var2]) >= 67 ? this.readUnsignedShort(var1[var2] + 1) : -1;
   }

   private Attribute readAttribute(Attribute[] var1, String var2, int var3, int var4, char[] var5, int var6, Label[] var7) {
      int var9 = var1.length;

      for(int var8 = 0; var8 < var9; ++var8) {
         Attribute var10 = var1[var8];
         if (var10.type.equals(var2)) {
            return var10.read(this, var3, var4, var5, var6, var7);
         }
      }

      return (new Attribute(var2)).read(this, var3, var4, (char[])null, -1, (Label[])null);
   }

   private int[] readBootstrapMethodsAttribute(int var1) {
      char[] var5 = new char[var1];
      int var2 = this.getFirstAttributeOffset();

      for(var1 = this.readUnsignedShort(var2 - 2); var1 > 0; --var1) {
         String var4 = this.readUTF8(var2, var5);
         int var3 = this.readInt(var2 + 2);
         var2 += 6;
         if ("BootstrapMethods".equals(var4)) {
            var3 = this.readUnsignedShort(var2);
            int[] var6 = new int[var3];
            var2 += 2;

            for(var1 = 0; var1 < var3; ++var1) {
               var6[var1] = var2;
               var2 += this.readUnsignedShort(var2 + 2) * 2 + 4;
            }

            return var6;
         }

         var2 += var3;
      }

      throw new IllegalArgumentException();
   }

   private void readCode(MethodVisitor var1, Context var2, int var3) {
      byte[] var34 = this.classFileBuffer;
      char[] var33 = var2.charBuffer;
      int var17 = this.readUnsignedShort(var3);
      int var14 = this.readUnsignedShort(var3 + 2);
      int var9 = this.readInt(var3 + 4);
      int var16 = var3 + 8;
      if (var9 > this.classFileBuffer.length - var16) {
         throw new IllegalArgumentException();
      } else {
         int var7 = var16 + var9;
         Label[] var30 = new Label[var9 + 1];
         var2.currentMethodLabels = var30;
         int var4 = var16;

         int var5;
         int var6;
         int var8;
         label508:
         while(var4 < var7) {
            var8 = var4 - var16;
            switch (var34[var4] & 255) {
               case 0:
               case 1:
               case 2:
               case 3:
               case 4:
               case 5:
               case 6:
               case 7:
               case 8:
               case 9:
               case 10:
               case 11:
               case 12:
               case 13:
               case 14:
               case 15:
               case 26:
               case 27:
               case 28:
               case 29:
               case 30:
               case 31:
               case 32:
               case 33:
               case 34:
               case 35:
               case 36:
               case 37:
               case 38:
               case 39:
               case 40:
               case 41:
               case 42:
               case 43:
               case 44:
               case 45:
               case 46:
               case 47:
               case 48:
               case 49:
               case 50:
               case 51:
               case 52:
               case 53:
               case 59:
               case 60:
               case 61:
               case 62:
               case 63:
               case 64:
               case 65:
               case 66:
               case 67:
               case 68:
               case 69:
               case 70:
               case 71:
               case 72:
               case 73:
               case 74:
               case 75:
               case 76:
               case 77:
               case 78:
               case 79:
               case 80:
               case 81:
               case 82:
               case 83:
               case 84:
               case 85:
               case 86:
               case 87:
               case 88:
               case 89:
               case 90:
               case 91:
               case 92:
               case 93:
               case 94:
               case 95:
               case 96:
               case 97:
               case 98:
               case 99:
               case 100:
               case 101:
               case 102:
               case 103:
               case 104:
               case 105:
               case 106:
               case 107:
               case 108:
               case 109:
               case 110:
               case 111:
               case 112:
               case 113:
               case 114:
               case 115:
               case 116:
               case 117:
               case 118:
               case 119:
               case 120:
               case 121:
               case 122:
               case 123:
               case 124:
               case 125:
               case 126:
               case 127:
               case 128:
               case 129:
               case 130:
               case 131:
               case 133:
               case 134:
               case 135:
               case 136:
               case 137:
               case 138:
               case 139:
               case 140:
               case 141:
               case 142:
               case 143:
               case 144:
               case 145:
               case 146:
               case 147:
               case 148:
               case 149:
               case 150:
               case 151:
               case 152:
               case 172:
               case 173:
               case 174:
               case 175:
               case 176:
               case 177:
               case 190:
               case 191:
               case 194:
               case 195:
                  ++var4;
                  continue;
               case 16:
               case 18:
               case 21:
               case 22:
               case 23:
               case 24:
               case 25:
               case 54:
               case 55:
               case 56:
               case 57:
               case 58:
               case 169:
               case 188:
                  var4 += 2;
                  continue;
               case 17:
               case 19:
               case 20:
               case 132:
               case 178:
               case 179:
               case 180:
               case 181:
               case 182:
               case 183:
               case 184:
               case 187:
               case 189:
               case 192:
               case 193:
                  break;
               case 153:
               case 154:
               case 155:
               case 156:
               case 157:
               case 158:
               case 159:
               case 160:
               case 161:
               case 162:
               case 163:
               case 164:
               case 165:
               case 166:
               case 167:
               case 168:
               case 198:
               case 199:
                  this.createLabel(var8 + this.readShort(var4 + 1), var30);
                  break;
               case 170:
                  var4 += 4 - (var8 & 3);
                  this.createLabel(this.readInt(var4) + var8, var30);
                  var6 = this.readInt(var4 + 8) - this.readInt(var4 + 4) + 1;
                  var5 = var4 + 12;

                  while(true) {
                     var4 = var5;
                     if (var6 <= 0) {
                        continue label508;
                     }

                     this.createLabel(this.readInt(var5) + var8, var30);
                     var5 += 4;
                     --var6;
                  }
               case 171:
                  var4 += 4 - (var8 & 3);
                  this.createLabel(this.readInt(var4) + var8, var30);
                  var6 = this.readInt(var4 + 4);
                  var5 = var4 + 8;

                  while(true) {
                     var4 = var5;
                     if (var6 <= 0) {
                        continue label508;
                     }

                     this.createLabel(this.readInt(var5 + 4) + var8, var30);
                     var5 += 8;
                     --var6;
                  }
               case 196:
                  var5 = var34[var4 + 1] & 255;
                  if (var5 == 132) {
                     var4 += 6;
                     continue;
                  }

                  if (var5 != 169) {
                     switch (var5) {
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                           break;
                        default:
                           switch (var5) {
                              case 54:
                              case 55:
                              case 56:
                              case 57:
                              case 58:
                                 break;
                              default:
                                 throw new IllegalArgumentException();
                           }
                     }
                  }
               case 197:
                  var4 += 4;
                  continue;
               case 200:
               case 201:
               case 220:
                  this.createLabel(var8 + this.readInt(var4 + 1), var30);
               case 185:
               case 186:
                  var4 += 5;
                  continue;
               case 202:
               case 203:
               case 204:
               case 205:
               case 206:
               case 207:
               case 208:
               case 209:
               case 210:
               case 211:
               case 212:
               case 213:
               case 214:
               case 215:
               case 216:
               case 217:
               case 218:
               case 219:
                  this.createLabel(var8 + this.readUnsignedShort(var4 + 1), var30);
                  break;
               default:
                  throw new IllegalArgumentException();
            }

            var4 += 3;
         }

         var6 = this.readUnsignedShort(var4);
         var5 = var4 + 2;

         String var27;
         for(var4 = var7; var6 > 0; --var6) {
            Label var29 = this.createLabel(this.readUnsignedShort(var5), var30);
            Label var31 = this.createLabel(this.readUnsignedShort(var5 + 2), var30);
            Label var28 = this.createLabel(this.readUnsignedShort(var5 + 4), var30);
            var27 = this.readUTF8(this.cpInfoOffsets[this.readUnsignedShort(var5 + 6)], var33);
            var5 += 8;
            var1.visitTryCatchBlock(var29, var31, var28, var27);
         }

         int var10 = this.readUnsignedShort(var5);
         int var11 = var5 + 2;
         int[] var46 = null;
         boolean var24 = true;
         int var12 = 0;
         int[] var47 = null;
         var5 = 0;
         Attribute var50 = null;
         var6 = 0;
         var7 = 0;
         var8 = var4;

         int var13;
         int var15;
         int var18;
         int[] var32;
         String var54;
         for(var4 = var12; var10 > 0; --var10) {
            label478: {
               int[] var55;
               label477: {
                  var54 = this.readUTF8(var11, var33);
                  var15 = this.readInt(var11 + 2);
                  var11 += 6;
                  if ("LocalVariableTable".equals(var54)) {
                     var55 = var46;
                     if ((var2.parsingOptions & 2) == 0) {
                        var6 = this.readUnsignedShort(var11);

                        for(var12 = var11 + 2; var6 > 0; --var6) {
                           var13 = this.readUnsignedShort(var12);
                           this.createDebugLabel(var13, var30);
                           this.createDebugLabel(var13 + this.readUnsignedShort(var12 + 2), var30);
                           var12 += 10;
                        }

                        var6 = var11;
                        break label478;
                     }
                  } else {
                     if ("LocalVariableTypeTable".equals(var54)) {
                        var7 = var11;
                        break label478;
                     }

                     if (!"LineNumberTable".equals(var54)) {
                        if ("RuntimeVisibleTypeAnnotations".equals(var54)) {
                           var46 = this.readTypeAnnotations(var1, var2, var11, true);
                           break label478;
                        }

                        if ("RuntimeInvisibleTypeAnnotations".equals(var54)) {
                           var55 = this.readTypeAnnotations(var1, var2, var11, false);
                           var32 = var46;
                        } else if ("StackMapTable".equals(var54)) {
                           var55 = var47;
                           var32 = var46;
                           if ((var2.parsingOptions & 4) == 0) {
                              var4 = var11 + 2;
                              var5 = var11 + var15;
                              var55 = var47;
                              var32 = var46;
                           }
                        } else {
                           if (!"StackMap".equals(var54)) {
                              Attribute var61 = this.readAttribute(var2.attributePrototypes, var54, var11, var15, var33, var3, var30);
                              var61.nextAttribute = var50;
                              var50 = var61;
                              break label478;
                           }

                           var55 = var47;
                           var32 = var46;
                           if ((var2.parsingOptions & 4) == 0) {
                              var4 = var11 + 2;
                              var5 = var11 + var15;
                              var24 = false;
                              break label478;
                           }
                        }
                        break label477;
                     }

                     var55 = var46;
                     if ((var2.parsingOptions & 2) == 0) {
                        var12 = this.readUnsignedShort(var11);
                        var13 = var11 + 2;

                        while(true) {
                           var55 = var46;
                           if (var12 <= 0) {
                              break;
                           }

                           int var19 = this.readUnsignedShort(var13);
                           var18 = this.readUnsignedShort(var13 + 2);
                           var13 += 4;
                           this.createDebugLabel(var19, var30);
                           var30[var19].addLineNumber(var18);
                           --var12;
                        }
                     }
                  }

                  var32 = var55;
                  var55 = var47;
               }

               var46 = var32;
               var47 = var55;
            }

            var11 += var15;
         }

         Label[] var48 = var30;
         var3 = var9;
         boolean var25;
         if ((var2.parsingOptions & 8) != 0) {
            var25 = true;
         } else {
            var25 = false;
         }

         if (var4 != 0) {
            var2.currentFrameOffset = -1;
            var2.currentFrameType = 0;
            var2.currentFrameLocalCount = 0;
            var2.currentFrameLocalCountDelta = 0;
            var2.currentFrameLocalTypes = new Object[var14];
            var2.currentFrameStackCount = 0;
            var2.currentFrameStackTypes = new Object[var17];
            if (var25) {
               this.computeImplicitFrame(var2);
            }

            for(var9 = var4; var9 < var5 - 2; ++var9) {
               if (var34[var9] == 8) {
                  var10 = this.readUnsignedShort(var9 + 1);
                  if (var10 >= 0 && var10 < var3 && (var34[var16 + var10] & 255) == 187) {
                     this.createLabel(var10, var48);
                  }
               }
            }

            var18 = var3;
         } else {
            var18 = var9;
         }

         if (var25 && (var2.parsingOptions & 256) != 0) {
            var1.visitFrame(-1, var14, (Object[])null, 0, (Object[])null);
         }

         int var20 = var5;
         var5 = this.getTypeAnnotationBytecodeOffset(var46, 0);
         var11 = this.getTypeAnnotationBytecodeOffset(var47, 0);
         byte var45;
         if ((var2.parsingOptions & 256) == 0) {
            var45 = 33;
         } else {
            var45 = 0;
         }

         var3 = var16;
         boolean var41 = false;
         byte var42 = 0;
         var10 = 0;
         Label[] var63 = var48;
         var13 = var8;
         var8 = var42;
         char[] var49 = var33;
         int[] var52 = var46;

         String var56;
         String var64;
         while(var3 < var13) {
            int var21 = var3 - var16;
            this.readBytecodeInstructionOffset(var21);
            Label var58 = var63[var21];
            boolean var26;
            if (var58 != null) {
               if ((var2.parsingOptions & 2) == 0) {
                  var26 = true;
               } else {
                  var26 = false;
               }

               var58.accept(var1, var26);
            }

            var9 = var13;
            var13 = var4;
            var14 = var3;
            var3 = var21;
            boolean var40 = var41;

            while(var13 != 0 && (var2.currentFrameOffset == var3 || var2.currentFrameOffset == -1)) {
               if (var2.currentFrameOffset != -1) {
                  if (var24 && !var25) {
                     var1.visitFrame(var2.currentFrameType, var2.currentFrameLocalCountDelta, var2.currentFrameLocalTypes, var2.currentFrameStackCount, var2.currentFrameStackTypes);
                  } else {
                     var1.visitFrame(-1, var2.currentFrameLocalCount, var2.currentFrameLocalTypes, var2.currentFrameStackCount, var2.currentFrameStackTypes);
                  }

                  var40 = false;
               }

               if (var13 < var20) {
                  var13 = this.readStackMapFrame(var13, var24, var25, var2);
               } else {
                  var13 = 0;
               }
            }

            var21 = var3;
            if (var40) {
               if ((var2.parsingOptions & 8) != 0) {
                  var1.visitFrame(256, 0, (Object[])null, 0, (Object[])null);
               }

               var40 = false;
            }

            boolean var39;
            label434: {
               label552: {
                  boolean var43;
                  label553: {
                     label424: {
                        label423: {
                           int var22 = var34[var14] & 255;
                           String var62;
                           switch (var22) {
                              case 0:
                              case 1:
                              case 2:
                              case 3:
                              case 4:
                              case 5:
                              case 6:
                              case 7:
                              case 8:
                              case 9:
                              case 10:
                              case 11:
                              case 12:
                              case 13:
                              case 14:
                              case 15:
                              case 46:
                              case 47:
                              case 48:
                              case 49:
                              case 50:
                              case 51:
                              case 52:
                              case 53:
                              case 79:
                              case 80:
                              case 81:
                              case 82:
                              case 83:
                              case 84:
                              case 85:
                              case 86:
                              case 87:
                              case 88:
                              case 89:
                              case 90:
                              case 91:
                              case 92:
                              case 93:
                              case 94:
                              case 95:
                              case 96:
                              case 97:
                              case 98:
                              case 99:
                              case 100:
                              case 101:
                              case 102:
                              case 103:
                              case 104:
                              case 105:
                              case 106:
                              case 107:
                              case 108:
                              case 109:
                              case 110:
                              case 111:
                              case 112:
                              case 113:
                              case 114:
                              case 115:
                              case 116:
                              case 117:
                              case 118:
                              case 119:
                              case 120:
                              case 121:
                              case 122:
                              case 123:
                              case 124:
                              case 125:
                              case 126:
                              case 127:
                              case 128:
                              case 129:
                              case 130:
                              case 131:
                              case 133:
                              case 134:
                              case 135:
                              case 136:
                              case 137:
                              case 138:
                              case 139:
                              case 140:
                              case 141:
                              case 142:
                              case 143:
                              case 144:
                              case 145:
                              case 146:
                              case 147:
                              case 148:
                              case 149:
                              case 150:
                              case 151:
                              case 152:
                              case 172:
                              case 173:
                              case 174:
                              case 175:
                              case 176:
                              case 177:
                              case 190:
                              case 191:
                              case 194:
                              case 195:
                                 var1.visitInsn(var22);
                                 break;
                              case 16:
                              case 188:
                                 var1.visitIntInsn(var22, var34[var14 + 1]);
                                 break label423;
                              case 17:
                                 var1.visitIntInsn(var22, this.readShort(var14 + 1));
                                 break label424;
                              case 18:
                                 var1.visitLdcInsn(this.readConst(var34[var14 + 1] & 255, var49));
                                 break label423;
                              case 19:
                              case 20:
                                 var1.visitLdcInsn(this.readConst(this.readUnsignedShort(var14 + 1), var49));
                                 break label424;
                              case 21:
                              case 22:
                              case 23:
                              case 24:
                              case 25:
                              case 54:
                              case 55:
                              case 56:
                              case 57:
                              case 58:
                              case 169:
                                 var1.visitVarInsn(var22, var34[var14 + 1] & 255);
                                 break label423;
                              case 26:
                              case 27:
                              case 28:
                              case 29:
                              case 30:
                              case 31:
                              case 32:
                              case 33:
                              case 34:
                              case 35:
                              case 36:
                              case 37:
                              case 38:
                              case 39:
                              case 40:
                              case 41:
                              case 42:
                              case 43:
                              case 44:
                              case 45:
                                 var3 = var22 - 26;
                                 var1.visitVarInsn((var3 >> 2) + 21, var3 & 3);
                                 break;
                              case 59:
                              case 60:
                              case 61:
                              case 62:
                              case 63:
                              case 64:
                              case 65:
                              case 66:
                              case 67:
                              case 68:
                              case 69:
                              case 70:
                              case 71:
                              case 72:
                              case 73:
                              case 74:
                              case 75:
                              case 76:
                              case 77:
                              case 78:
                                 var3 = var22 - 59;
                                 var1.visitVarInsn((var3 >> 2) + 54, var3 & 3);
                                 break;
                              case 132:
                                 var1.visitIincInsn(var34[var14 + 1] & 255, var34[var14 + 2]);
                                 break label424;
                              case 153:
                              case 154:
                              case 155:
                              case 156:
                              case 157:
                              case 158:
                              case 159:
                              case 160:
                              case 161:
                              case 162:
                              case 163:
                              case 164:
                              case 165:
                              case 166:
                              case 167:
                              case 168:
                              case 198:
                              case 199:
                                 var1.visitJumpInsn(var22, var63[var3 + this.readShort(var14 + 1)]);
                                 break label424;
                              case 170:
                                 var3 = var14 + (4 - (var3 & 3));
                                 var58 = var63[var21 + this.readInt(var3)];
                                 var15 = this.readInt(var3 + 4);
                                 var22 = this.readInt(var3 + 8);
                                 var3 += 12;
                                 int var23 = var22 - var15 + 1;
                                 Label[] var59 = new Label[var23];

                                 for(var14 = 0; var14 < var23; ++var14) {
                                    var59[var14] = var63[this.readInt(var3) + var21];
                                    var3 += 4;
                                 }

                                 var1.visitTableSwitchInsn(var15, var22, var58, var59);
                                 break label552;
                              case 171:
                                 var3 = var14 + (4 - (var3 & 3));
                                 Label var57 = var63[var21 + this.readInt(var3)];
                                 var15 = this.readInt(var3 + 4);
                                 var3 += 8;
                                 int[] var65 = new int[var15];
                                 Label[] var66 = new Label[var15];

                                 for(var14 = 0; var14 < var15; ++var14) {
                                    var65[var14] = this.readInt(var3);
                                    var66[var14] = var63[this.readInt(var3 + 4) + var21];
                                    var3 += 8;
                                 }

                                 var1.visitLookupSwitchInsn(var57, var65, var66);
                                 break label552;
                              case 178:
                              case 179:
                              case 180:
                              case 181:
                              case 182:
                              case 183:
                              case 184:
                              case 185:
                                 var3 = this.cpInfoOffsets[this.readUnsignedShort(var14 + 1)];
                                 var15 = this.cpInfoOffsets[this.readUnsignedShort(var3 + 2)];
                                 var62 = this.readClass(var3, var49);
                                 var56 = this.readUTF8(var15, var49);
                                 var64 = this.readUTF8(var15 + 2, var49);
                                 if (var22 < 182) {
                                    var1.visitFieldInsn(var22, var62, var56, var64);
                                 } else {
                                    if (var34[var3 - 1] == 11) {
                                       var26 = true;
                                    } else {
                                       var26 = false;
                                    }

                                    var1.visitMethodInsn(var22, var62, var56, var64, var26);
                                 }

                                 if (var22 == 185) {
                                    var3 = var14 + 5;
                                    break label552;
                                 }
                                 break label424;
                              case 186:
                                 var15 = this.cpInfoOffsets[this.readUnsignedShort(var14 + 1)];
                                 var3 = this.cpInfoOffsets[this.readUnsignedShort(var15 + 2)];
                                 var62 = this.readUTF8(var3, var49);
                                 var56 = this.readUTF8(var3 + 2, var49);
                                 var15 = this.bootstrapMethodOffsets[this.readUnsignedShort(var15)];
                                 Handle var35 = (Handle)this.readConst(this.readUnsignedShort(var15), var49);
                                 var3 = this.readUnsignedShort(var15 + 2);
                                 Object[] var36 = new Object[var3];
                                 var22 = var15 + 4;

                                 for(var15 = 0; var15 < var3; ++var15) {
                                    var36[var15] = this.readConst(this.readUnsignedShort(var22), var49);
                                    var22 += 2;
                                 }

                                 var1.visitInvokeDynamicInsn(var62, var56, var35, var36);
                                 var3 = var14 + 5;
                                 break label552;
                              case 187:
                              case 189:
                              case 192:
                              case 193:
                                 var1.visitTypeInsn(var22, this.readClass(var14 + 1, var49));
                                 var3 = var14 + 3;
                                 break label552;
                              case 196:
                                 var3 = var34[var14 + 1] & 255;
                                 if (var3 == 132) {
                                    var1.visitIincInsn(this.readUnsignedShort(var14 + 2), this.readShort(var14 + 4));
                                    var3 = var14 + 6;
                                 } else {
                                    var1.visitVarInsn(var3, this.readUnsignedShort(var14 + 2));
                                    var3 = var14 + 4;
                                 }
                                 break label552;
                              case 197:
                                 var1.visitMultiANewArrayInsn(this.readClass(var14 + 1, var49), var34[var14 + 3] & 255);
                                 var3 = var14 + 4;
                                 break label552;
                              case 200:
                              case 201:
                                 var1.visitJumpInsn(var22 - var45, var63[var3 + this.readInt(var14 + 1)]);
                                 var15 = var14 + 5;
                                 var43 = var40;
                                 break label553;
                              case 202:
                              case 203:
                              case 204:
                              case 205:
                              case 206:
                              case 207:
                              case 208:
                              case 209:
                              case 210:
                              case 211:
                              case 212:
                              case 213:
                              case 214:
                              case 215:
                              case 216:
                              case 217:
                              case 218:
                              case 219:
                                 if (var22 < 218) {
                                    var3 = var22 - 49;
                                 } else {
                                    var3 = var22 - 20;
                                 }

                                 var58 = var63[this.readUnsignedShort(var14 + 1) + var21];
                                 boolean var38;
                                 if (var3 != 167 && var3 != 168) {
                                    if (var3 < 167) {
                                       var3 = (var3 + 1 ^ 1) - 1;
                                    } else {
                                       var3 ^= 1;
                                    }

                                    var1.visitJumpInsn(var3, this.createLabel(var21 + 3, var63));
                                    var1.visitJumpInsn(200, var58);
                                    var38 = true;
                                 } else {
                                    var1.visitJumpInsn(var3 + 33, var58);
                                    var38 = var40;
                                 }

                                 var15 = var14 + 3;
                                 var43 = var38;
                                 break label553;
                              case 220:
                                 var1.visitJumpInsn(200, var63[this.readInt(var14 + 1) + var3]);
                                 var15 = var14 + 5;
                                 var43 = true;
                                 break label553;
                              default:
                                 throw new AssertionError();
                           }

                           var3 = var14 + 1;
                           break label552;
                        }

                        var3 = var14 + 2;
                        break label552;
                     }

                     var3 = var14 + 3;
                     break label552;
                  }

                  var4 = var8;
                  var3 = var5;
                  var8 = var15;
                  var39 = var43;
                  break label434;
               }

               var14 = var8;
               var39 = var40;
               var8 = var3;
               var4 = var14;
               var3 = var5;
            }

            while(true) {
               char[] var67 = var49;
               if (var52 == null || var4 >= var52.length || var3 > var21) {
                  var14 = var11;
                  var11 = var10;

                  for(var10 = var14; var47 != null && var11 < var47.length && var10 <= var21; var10 = this.getTypeAnnotationBytecodeOffset(var47, var11)) {
                     if (var10 == var21) {
                        var10 = this.readTypeAnnotationTarget(var2, var47[var11]);
                        var27 = this.readUTF8(var10, var67);
                        this.readElementValues(var1.visitInsnAnnotation(var2.currentTypeAnnotationTarget, var2.currentTypeAnnotationTargetPath, var27, false), var10 + 2, true, var67);
                     }

                     ++var11;
                  }

                  var21 = var3;
                  var14 = var11;
                  var15 = var4;
                  var4 = var13;
                  var13 = var9;
                  var3 = var8;
                  var41 = var39;
                  var49 = var67;
                  var5 = var21;
                  var11 = var10;
                  var8 = var15;
                  var10 = var14;
                  break;
               }

               if (var3 == var21) {
                  var3 = this.readTypeAnnotationTarget(var2, var52[var4]);
                  var56 = this.readUTF8(var3, var49);
                  this.readElementValues(var1.visitInsnAnnotation(var2.currentTypeAnnotationTarget, var2.currentTypeAnnotationTargetPath, var56, true), var3 + 2, true, var49);
               }

               ++var4;
               var3 = this.getTypeAnnotationBytecodeOffset(var52, var4);
            }
         }

         if (var63[var18] != null) {
            var1.visitLabel(var63[var18]);
         }

         if (var6 != 0 && (var2.parsingOptions & 2) == 0) {
            if (var7 != 0) {
               var4 = this.readUnsignedShort(var7) * 3;
               var32 = new int[var4];

               for(var3 = var7 + 2; var4 > 0; var3 += 10) {
                  --var4;
                  var32[var4] = var3 + 6;
                  --var4;
                  var32[var4] = this.readUnsignedShort(var3 + 8);
                  --var4;
                  var32[var4] = this.readUnsignedShort(var3);
               }
            } else {
               var32 = null;
            }

            var4 = this.readUnsignedShort(var6);

            for(var3 = var6 + 2; var4 > 0; var3 += 10) {
               String var60;
               label315: {
                  var8 = this.readUnsignedShort(var3);
                  var6 = this.readUnsignedShort(var3 + 2);
                  var60 = this.readUTF8(var3 + 4, var49);
                  var64 = this.readUTF8(var3 + 6, var49);
                  var7 = this.readUnsignedShort(var3 + 8);
                  if (var32 != null) {
                     for(var5 = 0; var5 < var32.length; var5 += 3) {
                        if (var32[var5] == var8 && var32[var5 + 1] == var7) {
                           var56 = this.readUTF8(var32[var5 + 2], var49);
                           break label315;
                        }
                     }
                  }

                  var56 = null;
               }

               var1.visitLocalVariable(var60, var64, var56, var63[var8], var63[var8 + var6], var7);
               --var4;
            }
         }

         if (var52 != null) {
            var3 = var52.length;

            for(var4 = 0; var4 < var3; ++var4) {
               var6 = var52[var4];
               var5 = this.readByte(var6);
               if (var5 == 64 || var5 == 65) {
                  var5 = this.readTypeAnnotationTarget(var2, var6);
                  var54 = this.readUTF8(var5, var49);
                  this.readElementValues(var1.visitLocalVariableAnnotation(var2.currentTypeAnnotationTarget, var2.currentTypeAnnotationTargetPath, var2.currentLocalVariableAnnotationRangeStarts, var2.currentLocalVariableAnnotationRangeEnds, var2.currentLocalVariableAnnotationRangeIndices, var54, true), var5 + 2, true, var49);
               }
            }
         }

         if (var47 != null) {
            var4 = var47.length;

            for(var3 = 0; var3 < var4; ++var3) {
               var5 = var47[var3];
               var6 = this.readByte(var5);
               if (var6 == 64 || var6 == 65) {
                  var5 = this.readTypeAnnotationTarget(var2, var5);
                  String var53 = this.readUTF8(var5, var49);
                  this.readElementValues(var1.visitLocalVariableAnnotation(var2.currentTypeAnnotationTarget, var2.currentTypeAnnotationTargetPath, var2.currentLocalVariableAnnotationRangeStarts, var2.currentLocalVariableAnnotationRangeEnds, var2.currentLocalVariableAnnotationRangeIndices, var53, false), var5 + 2, true, var49);
               }
            }
         }

         Attribute var51;
         for(Attribute var37 = var50; var37 != null; var37 = var51) {
            var51 = var37.nextAttribute;
            var37.nextAttribute = null;
            var1.visitAttribute(var37);
         }

         var1.visitMaxs(var17, var14);
      }
   }

   private ConstantDynamic readConstantDynamic(int var1, char[] var2) {
      ConstantDynamic var6 = this.constantDynamicValues[var1];
      if (var6 != null) {
         return var6;
      } else {
         int[] var11 = this.cpInfoOffsets;
         int var4 = var11[var1];
         int var3 = var11[this.readUnsignedShort(var4 + 2)];
         String var7 = this.readUTF8(var3, var2);
         String var8 = this.readUTF8(var3 + 2, var2);
         var3 = this.bootstrapMethodOffsets[this.readUnsignedShort(var4)];
         Handle var12 = (Handle)this.readConst(this.readUnsignedShort(var3), var2);
         int var5 = this.readUnsignedShort(var3 + 2);
         Object[] var9 = new Object[var5];
         var4 = var3 + 4;

         for(var3 = 0; var3 < var5; ++var3) {
            var9[var3] = this.readConst(this.readUnsignedShort(var4), var2);
            var4 += 2;
         }

         ConstantDynamic[] var10 = this.constantDynamicValues;
         var6 = new ConstantDynamic(var7, var8, var12, var9);
         var10[var1] = var6;
         return var6;
      }
   }

   private int readElementValue(AnnotationVisitor var1, int var2, String var3, char[] var4) {
      int var5 = 0;
      byte var10 = 0;
      byte var6 = 0;
      byte var8 = 0;
      byte var11 = 0;
      byte var7 = 0;
      byte var9 = 0;
      if (var1 == null) {
         var5 = this.classFileBuffer[var2] & 255;
         if (var5 != 64) {
            if (var5 != 91) {
               return var5 != 101 ? var2 + 3 : var2 + 5;
            } else {
               return this.readElementValues((AnnotationVisitor)null, var2 + 1, false, var4);
            }
         } else {
            return this.readElementValues((AnnotationVisitor)null, var2 + 3, true, var4);
         }
      } else {
         byte[] var15 = this.classFileBuffer;
         int var13 = var2 + 1;
         var2 = var15[var2] & 255;
         if (var2 == 64) {
            var2 = this.readElementValues(var1.visitAnnotation(var3, this.readUTF8(var13, var4)), var13 + 2, true, var4);
         } else {
            label175: {
               if (var2 != 70) {
                  if (var2 == 83) {
                     var1.visit(var3, (short)this.readInt(this.cpInfoOffsets[this.readUnsignedShort(var13)]));
                     break label175;
                  }

                  if (var2 == 99) {
                     var1.visit(var3, Type.getType(this.readUTF8(var13, var4)));
                     break label175;
                  }

                  if (var2 == 101) {
                     var1.visitEnum(var3, this.readUTF8(var13, var4), this.readUTF8(var13 + 2, var4));
                     var2 = var13 + 4;
                     return var2;
                  }

                  if (var2 == 115) {
                     var1.visit(var3, this.readUTF8(var13, var4));
                     break label175;
                  }

                  if (var2 != 73 && var2 != 74) {
                     if (var2 == 90) {
                        Boolean var23;
                        if (this.readInt(this.cpInfoOffsets[this.readUnsignedShort(var13)]) == 0) {
                           var23 = Boolean.FALSE;
                        } else {
                           var23 = Boolean.TRUE;
                        }

                        var1.visit(var3, var23);
                        break label175;
                     }

                     if (var2 == 91) {
                        int var12 = this.readUnsignedShort(var13);
                        var2 = var13 + 2;
                        if (var12 == 0) {
                           return this.readElementValues(var1.visitArray(var3), var2 - 2, false, var4);
                        }

                        var13 = this.classFileBuffer[var2] & 255;
                        if (var13 != 70) {
                           if (var13 != 83) {
                              if (var13 != 90) {
                                 if (var13 != 73) {
                                    if (var13 != 74) {
                                       switch (var13) {
                                          case 66:
                                             byte[] var17 = new byte[var12];

                                             for(var5 = var10; var5 < var12; ++var5) {
                                                var17[var5] = (byte)this.readInt(this.cpInfoOffsets[this.readUnsignedShort(var2 + 1)]);
                                                var2 += 3;
                                             }

                                             var1.visit(var3, var17);
                                             return var2;
                                          case 67:
                                             for(var4 = new char[var12]; var5 < var12; ++var5) {
                                                var4[var5] = (char)this.readInt(this.cpInfoOffsets[this.readUnsignedShort(var2 + 1)]);
                                                var2 += 3;
                                             }

                                             var1.visit(var3, var4);
                                             return var2;
                                          case 68:
                                             double[] var16 = new double[var12];

                                             for(var5 = var9; var5 < var12; ++var5) {
                                                var16[var5] = Double.longBitsToDouble(this.readLong(this.cpInfoOffsets[this.readUnsignedShort(var2 + 1)]));
                                                var2 += 3;
                                             }

                                             var1.visit(var3, var16);
                                             return var2;
                                          default:
                                             var2 = this.readElementValues(var1.visitArray(var3), var2 - 2, false, var4);
                                       }
                                    } else {
                                       long[] var18 = new long[var12];

                                       for(var5 = var6; var5 < var12; ++var5) {
                                          var18[var5] = this.readLong(this.cpInfoOffsets[this.readUnsignedShort(var2 + 1)]);
                                          var2 += 3;
                                       }

                                       var1.visit(var3, var18);
                                    }

                                    return var2;
                                 } else {
                                    int[] var19 = new int[var12];

                                    for(var5 = var8; var5 < var12; ++var5) {
                                       var19[var5] = this.readInt(this.cpInfoOffsets[this.readUnsignedShort(var2 + 1)]);
                                       var2 += 3;
                                    }

                                    var1.visit(var3, var19);
                                    return var2;
                                 }
                              } else {
                                 boolean[] var20 = new boolean[var12];

                                 for(var5 = 0; var5 < var12; ++var5) {
                                    boolean var14;
                                    if (this.readInt(this.cpInfoOffsets[this.readUnsignedShort(var2 + 1)]) != 0) {
                                       var14 = true;
                                    } else {
                                       var14 = false;
                                    }

                                    var20[var5] = var14;
                                    var2 += 3;
                                 }

                                 var1.visit(var3, var20);
                                 return var2;
                              }
                           } else {
                              short[] var21 = new short[var12];

                              for(var5 = var11; var5 < var12; ++var5) {
                                 var21[var5] = (short)this.readInt(this.cpInfoOffsets[this.readUnsignedShort(var2 + 1)]);
                                 var2 += 3;
                              }

                              var1.visit(var3, var21);
                              return var2;
                           }
                        } else {
                           float[] var22 = new float[var12];

                           for(var5 = var7; var5 < var12; ++var5) {
                              var22[var5] = Float.intBitsToFloat(this.readInt(this.cpInfoOffsets[this.readUnsignedShort(var2 + 1)]));
                              var2 += 3;
                           }

                           var1.visit(var3, var22);
                           return var2;
                        }
                     }

                     switch (var2) {
                        case 66:
                           var1.visit(var3, (byte)this.readInt(this.cpInfoOffsets[this.readUnsignedShort(var13)]));
                           break label175;
                        case 67:
                           var1.visit(var3, (char)this.readInt(this.cpInfoOffsets[this.readUnsignedShort(var13)]));
                           break label175;
                        case 68:
                           break;
                        default:
                           throw new IllegalArgumentException();
                     }
                  }
               }

               var1.visit(var3, this.readConst(this.readUnsignedShort(var13), var4));
            }

            var2 = var13 + 2;
         }

         return var2;
      }
   }

   private int readElementValues(AnnotationVisitor var1, int var2, boolean var3, char[] var4) {
      int var6 = this.readUnsignedShort(var2);
      int var7 = var2 + 2;
      int var5 = var6;
      var2 = var7;
      if (var3) {
         var2 = var7;
         var5 = var6;

         while(true) {
            var6 = var2;
            if (var5 <= 0) {
               break;
            }

            var2 = this.readElementValue(var1, var2 + 2, this.readUTF8(var2, var4), var4);
            --var5;
         }
      } else {
         while(true) {
            var6 = var2;
            if (var5 <= 0) {
               break;
            }

            var2 = this.readElementValue(var1, var2, (String)null, var4);
            --var5;
         }
      }

      if (var1 != null) {
         var1.visitEnd();
      }

      return var6;
   }

   private int readField(ClassVisitor var1, Context var2, int var3) {
      char[] var16 = var2.charBuffer;
      int var8 = this.readUnsignedShort(var3);
      String var18 = this.readUTF8(var3 + 2, var16);
      String var17 = this.readUTF8(var3 + 4, var16);
      var3 += 6;
      int var9 = this.readUnsignedShort(var3);
      var3 += 2;
      Attribute var13 = null;
      String var14 = null;
      Object var12 = var14;
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;

      int var7;
      for(var7 = 0; var9 > 0; --var9) {
         String var15 = this.readUTF8(var3, var16);
         int var10 = this.readInt(var3 + 2);
         var3 += 6;
         if ("ConstantValue".equals(var15)) {
            int var11 = this.readUnsignedShort(var3);
            if (var11 == 0) {
               var12 = null;
            } else {
               var12 = this.readConst(var11, var16);
            }
         } else if ("Signature".equals(var15)) {
            var14 = this.readUTF8(var3, var16);
         } else if ("Deprecated".equals(var15)) {
            var8 |= 131072;
         } else if ("Synthetic".equals(var15)) {
            var8 |= 4096;
         } else if ("RuntimeVisibleAnnotations".equals(var15)) {
            var7 = var3;
         } else if ("RuntimeVisibleTypeAnnotations".equals(var15)) {
            var5 = var3;
         } else if ("RuntimeInvisibleAnnotations".equals(var15)) {
            var6 = var3;
         } else if ("RuntimeInvisibleTypeAnnotations".equals(var15)) {
            var4 = var3;
         } else {
            Attribute var23 = this.readAttribute(var2.attributePrototypes, var15, var3, var10, var16, -1, (Label[])null);
            var23.nextAttribute = var13;
            var13 = var23;
         }

         var3 += var10;
      }

      FieldVisitor var22 = var1.visitField(var8, var18, var17, var14, var12);
      if (var22 == null) {
         return var3;
      } else {
         if (var7 != 0) {
            var9 = this.readUnsignedShort(var7);
            var8 = var7 + 2;

            for(var7 = var9; var7 > 0; --var7) {
               var8 = this.readElementValues(var22.visitAnnotation(this.readUTF8(var8, var16), true), var8 + 2, true, var16);
            }
         }

         if (var6 != 0) {
            var8 = this.readUnsignedShort(var6);
            var7 = var6 + 2;

            for(var6 = var8; var6 > 0; --var6) {
               var7 = this.readElementValues(var22.visitAnnotation(this.readUTF8(var7, var16), false), var7 + 2, true, var16);
            }
         }

         String var19;
         if (var5 != 0) {
            var7 = this.readUnsignedShort(var5);
            var6 = var5 + 2;

            for(var5 = var7; var5 > 0; --var5) {
               var6 = this.readTypeAnnotationTarget(var2, var6);
               var19 = this.readUTF8(var6, var16);
               var6 = this.readElementValues(var22.visitTypeAnnotation(var2.currentTypeAnnotationTarget, var2.currentTypeAnnotationTargetPath, var19, true), var6 + 2, true, var16);
            }
         }

         Attribute var20 = var13;
         if (var4 != 0) {
            var6 = this.readUnsignedShort(var4);
            var5 = var4 + 2;
            var4 = var6;

            while(true) {
               var20 = var13;
               if (var4 <= 0) {
                  break;
               }

               var5 = this.readTypeAnnotationTarget(var2, var5);
               var19 = this.readUTF8(var5, var16);
               var5 = this.readElementValues(var22.visitTypeAnnotation(var2.currentTypeAnnotationTarget, var2.currentTypeAnnotationTargetPath, var19, false), var5 + 2, true, var16);
               --var4;
            }
         }

         while(true) {
            Attribute var21 = var20;
            if (var20 == null) {
               var22.visitEnd();
               return var3;
            }

            var20 = var20.nextAttribute;
            var21.nextAttribute = null;
            var22.visitAttribute(var21);
         }
      }
   }

   private int readMethod(ClassVisitor var1, Context var2, int var3) {
      char[] var26 = var2.charBuffer;
      var2.currentMethodAccessFlags = this.readUnsignedShort(var3);
      var2.currentMethodName = this.readUTF8(var3 + 2, var26);
      int var18 = var3 + 4;
      var2.currentMethodDescriptor = this.readUTF8(var18, var26);
      int var4 = var3 + 6;
      int var15 = this.readUnsignedShort(var4);
      int var7 = var4 + 2;
      int var6 = 0;
      int var5 = 0;
      var4 = 0;
      int var9 = 0;
      int var10 = 0;
      int var8 = 0;
      Attribute var23 = null;
      boolean var21 = false;
      int var16 = 0;
      String[] var24 = null;
      int var14 = 0;
      int var13 = 0;
      int var12 = 0;

      int var11;
      String var25;
      for(var11 = 0; var15 > 0; --var15) {
         var25 = this.readUTF8(var7, var26);
         int var19 = this.readInt(var7 + 2);
         var7 += 6;
         if ("Code".equals(var25)) {
            if ((var2.parsingOptions & 1) == 0) {
               var11 = var7;
            }
         } else if ("Exceptions".equals(var25)) {
            int var20 = this.readUnsignedShort(var7);
            var24 = new String[var20];
            int var17 = var7 + 2;

            for(var16 = 0; var16 < var20; ++var16) {
               var24[var16] = this.readClass(var17, var26);
               var17 += 2;
            }

            var16 = var7;
         } else if ("Signature".equals(var25)) {
            var8 = this.readUnsignedShort(var7);
         } else if (!"Deprecated".equals(var25)) {
            if ("RuntimeVisibleAnnotations".equals(var25)) {
               var4 = var7;
            } else if ("RuntimeVisibleTypeAnnotations".equals(var25)) {
               var6 = var7;
            } else if ("AnnotationDefault".equals(var25)) {
               var9 = var7;
            } else if ("Synthetic".equals(var25)) {
               var2.currentMethodAccessFlags |= 4096;
               var21 = true;
            } else if ("RuntimeInvisibleAnnotations".equals(var25)) {
               var5 = var7;
            } else if ("RuntimeInvisibleTypeAnnotations".equals(var25)) {
               var14 = var7;
            } else if ("RuntimeVisibleParameterAnnotations".equals(var25)) {
               var13 = var7;
            } else if ("RuntimeInvisibleParameterAnnotations".equals(var25)) {
               var12 = var7;
            } else if ("MethodParameters".equals(var25)) {
               var10 = var7;
            } else {
               Attribute var34 = this.readAttribute(var2.attributePrototypes, var25, var7, var19, var26, -1, (Label[])null);
               var34.nextAttribute = var23;
               var23 = var34;
            }
         } else {
            var2.currentMethodAccessFlags |= 131072;
         }

         var7 += var19;
      }

      var15 = var2.currentMethodAccessFlags;
      String var28 = var2.currentMethodName;
      String var27 = var2.currentMethodDescriptor;
      if (var8 == 0) {
         var25 = null;
      } else {
         var25 = this.readUtf(var8, var26);
      }

      MethodVisitor var33 = var1.visitMethod(var15, var28, var27, var25, var24);
      if (var33 == null) {
         return var7;
      } else {
         if (var33 instanceof MethodWriter) {
            MethodWriter var29 = (MethodWriter)var33;
            boolean var22;
            if ((var2.currentMethodAccessFlags & 131072) != 0) {
               var22 = true;
            } else {
               var22 = false;
            }

            if (var29.canCopyMethodAttributes(this, var21, var22, this.readUnsignedShort(var18), var8, var16)) {
               var29.setMethodAttributesSource(var3, var7 - var3);
               return var7;
            }
         }

         if (var10 != 0 && (var2.parsingOptions & 2) == 0) {
            var3 = this.readByte(var10);

            for(var8 = var10 + 1; var3 > 0; --var3) {
               var33.visitParameter(this.readUTF8(var8, var26), this.readUnsignedShort(var8 + 2));
               var8 += 4;
            }
         }

         if (var9 != 0) {
            AnnotationVisitor var30 = var33.visitAnnotationDefault();
            this.readElementValue(var30, var9, (String)null, var26);
            if (var30 != null) {
               var30.visitEnd();
            }
         }

         if (var4 != 0) {
            var3 = this.readUnsignedShort(var4);

            for(var4 += 2; var3 > 0; --var3) {
               var4 = this.readElementValues(var33.visitAnnotation(this.readUTF8(var4, var26), true), var4 + 2, true, var26);
            }
         }

         if (var5 != 0) {
            var3 = this.readUnsignedShort(var5);

            for(var4 = var5 + 2; var3 > 0; --var3) {
               var4 = this.readElementValues(var33.visitAnnotation(this.readUTF8(var4, var26), false), var4 + 2, true, var26);
            }
         }

         String var31;
         if (var6 != 0) {
            var3 = this.readUnsignedShort(var6);

            for(var4 = var6 + 2; var3 > 0; --var3) {
               var4 = this.readTypeAnnotationTarget(var2, var4);
               var31 = this.readUTF8(var4, var26);
               var4 = this.readElementValues(var33.visitTypeAnnotation(var2.currentTypeAnnotationTarget, var2.currentTypeAnnotationTargetPath, var31, true), var4 + 2, true, var26);
            }
         }

         if (var14 != 0) {
            var3 = this.readUnsignedShort(var14);

            for(var4 = var14 + 2; var3 > 0; --var3) {
               var4 = this.readTypeAnnotationTarget(var2, var4);
               var31 = this.readUTF8(var4, var26);
               var4 = this.readElementValues(var33.visitTypeAnnotation(var2.currentTypeAnnotationTarget, var2.currentTypeAnnotationTargetPath, var31, false), var4 + 2, true, var26);
            }
         }

         if (var13 != 0) {
            this.readParameterAnnotations(var33, var2, var13, true);
         }

         Attribute var32 = var23;
         if (var12 != 0) {
            this.readParameterAnnotations(var33, var2, var12, false);
            var32 = var23;
         }

         while(var32 != null) {
            var23 = var32.nextAttribute;
            var32.nextAttribute = null;
            var33.visitAttribute(var32);
            var32 = var23;
         }

         if (var11 != 0) {
            var33.visitCode();
            this.readCode(var33, var2, var11);
         }

         var33.visitEnd();
         return var7;
      }
   }

   private void readModuleAttributes(ClassVisitor var1, Context var2, int var3, int var4, String var5) {
      char[] var10 = var2.charBuffer;
      String var11 = this.readModule(var3, var10);
      int var7 = this.readUnsignedShort(var3 + 2);
      String var14 = this.readUTF8(var3 + 4, var10);
      int var6 = var3 + 6;
      ModuleVisitor var16 = var1.visitModule(var11, var7, var14);
      if (var16 != null) {
         if (var5 != null) {
            var16.visitMainClass(var5);
         }

         if (var4 != 0) {
            var3 = this.readUnsignedShort(var4);

            for(var4 += 2; var3 > 0; --var3) {
               var16.visitPackage(this.readPackage(var4, var10));
               var4 += 2;
            }
         }

         var3 = this.readUnsignedShort(var6);

         for(var4 = var6 + 2; var3 > 0; --var3) {
            var14 = this.readModule(var4, var10);
            var6 = this.readUnsignedShort(var4 + 2);
            String var12 = this.readUTF8(var4 + 4, var10);
            var4 += 6;
            var16.visitRequire(var14, var6, var12);
         }

         var6 = this.readUnsignedShort(var4);
         var3 = var4 + 2;

         while(true) {
            String[] var13 = null;
            var7 = 0;
            int var8;
            int var9;
            String[] var15;
            if (var6 <= 0) {
               var6 = this.readUnsignedShort(var3);

               for(var3 += 2; var6 > 0; --var6) {
                  var5 = this.readPackage(var3, var10);
                  var8 = this.readUnsignedShort(var3 + 2);
                  var9 = this.readUnsignedShort(var3 + 4);
                  var3 += 6;
                  if (var9 != 0) {
                     var15 = new String[var9];
                     var7 = 0;
                     var4 = var3;

                     while(true) {
                        var13 = var15;
                        var3 = var4;
                        if (var7 >= var9) {
                           break;
                        }

                        var15[var7] = this.readModule(var4, var10);
                        var4 += 2;
                        ++var7;
                     }
                  } else {
                     var13 = null;
                  }

                  var16.visitOpen(var5, var8, var13);
               }

               var4 = this.readUnsignedShort(var3);
               var6 = var3 + 2;
               var3 = var4;

               for(var4 = var6; var3 > 0; --var3) {
                  var16.visitUse(this.readClass(var4, var10));
                  var4 += 2;
               }

               var6 = this.readUnsignedShort(var4);
               var3 = var4 + 2;

               for(var4 = var6; var4 > 0; --var4) {
                  var14 = this.readClass(var3, var10);
                  var7 = this.readUnsignedShort(var3 + 2);
                  var3 += 4;
                  var13 = new String[var7];

                  for(var6 = 0; var6 < var7; ++var6) {
                     var13[var6] = this.readClass(var3, var10);
                     var3 += 2;
                  }

                  var16.visitProvide(var14, var13);
               }

               var16.visitEnd();
               return;
            }

            var5 = this.readPackage(var3, var10);
            var8 = this.readUnsignedShort(var3 + 2);
            var9 = this.readUnsignedShort(var3 + 4);
            var4 = var3 + 6;
            var3 = var4;
            if (var9 != 0) {
               var15 = new String[var9];

               while(true) {
                  var13 = var15;
                  var3 = var4;
                  if (var7 >= var9) {
                     break;
                  }

                  var15[var7] = this.readModule(var4, var10);
                  var4 += 2;
                  ++var7;
               }
            }

            var16.visitExport(var5, var8, var13);
            --var6;
         }
      }
   }

   private void readParameterAnnotations(MethodVisitor var1, Context var2, int var3, boolean var4) {
      byte[] var8 = this.classFileBuffer;
      int var5 = var3 + 1;
      int var7 = var8[var3] & 255;
      var1.visitAnnotableParameterCount(var7, var4);
      char[] var9 = var2.charBuffer;
      int var6 = 0;
      var3 = var5;

      for(var5 = var6; var5 < var7; ++var5) {
         var6 = this.readUnsignedShort(var3);

         for(var3 += 2; var6 > 0; --var6) {
            var3 = this.readElementValues(var1.visitParameterAnnotation(var5, this.readUTF8(var3, var9), var4), var3 + 2, true, var9);
         }
      }

   }

   private int readRecordComponent(ClassVisitor var1, Context var2, int var3) {
      char[] var13 = var2.charBuffer;
      String var15 = this.readUTF8(var3, var13);
      String var14 = this.readUTF8(var3 + 2, var13);
      var3 += 4;
      int var8 = this.readUnsignedShort(var3);
      var3 += 2;
      int var4 = 0;
      Attribute var10 = null;
      int var5 = 0;
      int var6 = 0;
      int var7 = 0;

      int var9;
      String var11;
      for(var11 = null; var8 > 0; --var8) {
         String var12 = this.readUTF8(var3, var13);
         var9 = this.readInt(var3 + 2);
         var3 += 6;
         if ("Signature".equals(var12)) {
            var11 = this.readUTF8(var3, var13);
         } else if ("RuntimeVisibleAnnotations".equals(var12)) {
            var7 = var3;
         } else if ("RuntimeVisibleTypeAnnotations".equals(var12)) {
            var5 = var3;
         } else if ("RuntimeInvisibleAnnotations".equals(var12)) {
            var6 = var3;
         } else if ("RuntimeInvisibleTypeAnnotations".equals(var12)) {
            var4 = var3;
         } else {
            Attribute var20 = this.readAttribute(var2.attributePrototypes, var12, var3, var9, var13, -1, (Label[])null);
            var20.nextAttribute = var10;
            var10 = var20;
         }

         var3 += var9;
      }

      RecordComponentVisitor var19 = var1.visitRecordComponent(var15, var14, var11);
      if (var19 == null) {
         return var3;
      } else {
         if (var7 != 0) {
            var9 = this.readUnsignedShort(var7);
            var8 = var7 + 2;

            for(var7 = var9; var7 > 0; --var7) {
               var8 = this.readElementValues(var19.visitAnnotation(this.readUTF8(var8, var13), true), var8 + 2, true, var13);
            }
         }

         if (var6 != 0) {
            var8 = this.readUnsignedShort(var6);
            var7 = var6 + 2;

            for(var6 = var8; var6 > 0; --var6) {
               var7 = this.readElementValues(var19.visitAnnotation(this.readUTF8(var7, var13), false), var7 + 2, true, var13);
            }
         }

         String var16;
         if (var5 != 0) {
            var7 = this.readUnsignedShort(var5);
            var6 = var5 + 2;

            for(var5 = var7; var5 > 0; --var5) {
               var6 = this.readTypeAnnotationTarget(var2, var6);
               var16 = this.readUTF8(var6, var13);
               var6 = this.readElementValues(var19.visitTypeAnnotation(var2.currentTypeAnnotationTarget, var2.currentTypeAnnotationTargetPath, var16, true), var6 + 2, true, var13);
            }
         }

         if (var4 != 0) {
            var6 = this.readUnsignedShort(var4);
            var5 = var4 + 2;

            for(var4 = var6; var4 > 0; --var4) {
               var5 = this.readTypeAnnotationTarget(var2, var5);
               var16 = this.readUTF8(var5, var13);
               var5 = this.readElementValues(var19.visitTypeAnnotation(var2.currentTypeAnnotationTarget, var2.currentTypeAnnotationTargetPath, var16, false), var5 + 2, true, var13);
            }
         }

         Attribute var18;
         for(Attribute var17 = var10; var17 != null; var17 = var18) {
            var18 = var17.nextAttribute;
            var17.nextAttribute = null;
            var19.visitAttribute(var17);
         }

         var19.visitEnd();
         return var3;
      }
   }

   private int readStackMapFrame(int var1, boolean var2, boolean var3, Context var4) {
      char[] var11 = var4.charBuffer;
      Label[] var10 = var4.currentMethodLabels;
      int var5;
      if (var2) {
         byte[] var12 = this.classFileBuffer;
         var5 = var1 + 1;
         var1 = var12[var1] & 255;
      } else {
         var4.currentFrameOffset = -1;
         var5 = var1;
         var1 = 255;
      }

      int var7 = 0;
      var4.currentFrameLocalCountDelta = 0;
      if (var1 < 64) {
         var4.currentFrameType = 3;
         var4.currentFrameStackCount = 0;
      } else if (var1 < 128) {
         var1 -= 64;
         var5 = this.readVerificationTypeInfo(var5, var4.currentFrameStackTypes, 0, var11, var10);
         var4.currentFrameType = 4;
         var4.currentFrameStackCount = 1;
      } else {
         if (var1 < 247) {
            throw new IllegalArgumentException();
         }

         int var8 = this.readUnsignedShort(var5);
         int var6 = var5 + 2;
         if (var1 == 247) {
            var1 = this.readVerificationTypeInfo(var6, var4.currentFrameStackTypes, 0, var11, var10);
            var4.currentFrameType = 4;
            var4.currentFrameStackCount = 1;
         } else if (var1 >= 248 && var1 < 251) {
            var4.currentFrameType = 2;
            var4.currentFrameLocalCountDelta = 251 - var1;
            var4.currentFrameLocalCount -= var4.currentFrameLocalCountDelta;
            var4.currentFrameStackCount = 0;
            var1 = var6;
         } else if (var1 == 251) {
            var4.currentFrameType = 3;
            var4.currentFrameStackCount = 0;
            var1 = var6;
         } else {
            int var9;
            if (var1 < 255) {
               if (var3) {
                  var5 = var4.currentFrameLocalCount;
               } else {
                  var5 = 0;
               }

               var9 = var1 - 251;
               var7 = var9;

               for(var1 = var6; var7 > 0; ++var5) {
                  var1 = this.readVerificationTypeInfo(var1, var4.currentFrameLocalTypes, var5, var11, var10);
                  --var7;
               }

               var4.currentFrameType = 1;
               var4.currentFrameLocalCountDelta = var9;
               var4.currentFrameLocalCount += var4.currentFrameLocalCountDelta;
               var4.currentFrameStackCount = 0;
            } else {
               var9 = this.readUnsignedShort(var6);
               var5 = var6 + 2;
               var4.currentFrameType = 0;
               var4.currentFrameLocalCountDelta = var9;
               var4.currentFrameLocalCount = var9;

               for(var1 = 0; var1 < var9; ++var1) {
                  var5 = this.readVerificationTypeInfo(var5, var4.currentFrameLocalTypes, var1, var11, var10);
               }

               var9 = this.readUnsignedShort(var5);
               var5 += 2;
               var4.currentFrameStackCount = var9;
               var6 = var7;

               while(true) {
                  var1 = var5;
                  if (var6 >= var9) {
                     break;
                  }

                  var5 = this.readVerificationTypeInfo(var5, var4.currentFrameStackTypes, var6, var11, var10);
                  ++var6;
               }
            }
         }

         var5 = var1;
         var1 = var8;
      }

      var4.currentFrameOffset += var1 + 1;
      this.createLabel(var4.currentFrameOffset, var10);
      return var5;
   }

   private static byte[] readStream(InputStream var0, boolean var1) throws IOException {
      if (var0 != null) {
         int var3 = computeBufferSize(var0);

         Throwable var10000;
         label1041: {
            ByteArrayOutputStream var5;
            boolean var10001;
            try {
               var5 = new ByteArrayOutputStream();
            } catch (Throwable var116) {
               var10000 = var116;
               var10001 = false;
               break label1041;
            }

            label1042: {
               byte[] var6;
               try {
                  var6 = new byte[var3];
               } catch (Throwable var115) {
                  var10000 = var115;
                  var10001 = false;
                  break label1042;
               }

               int var2 = 0;

               while(true) {
                  int var4;
                  try {
                     var4 = var0.read(var6, 0, var3);
                  } catch (Throwable var113) {
                     var10000 = var113;
                     var10001 = false;
                     break;
                  }

                  if (var4 == -1) {
                     try {
                        var5.flush();
                     } catch (Throwable var112) {
                        var10000 = var112;
                        var10001 = false;
                        break;
                     }

                     if (var2 == 1) {
                        try {
                           var5.close();
                        } catch (Throwable var109) {
                           var10000 = var109;
                           var10001 = false;
                           break label1041;
                        }

                        if (var1) {
                           var0.close();
                        }

                        return var6;
                     }

                     try {
                        var6 = var5.toByteArray();
                     } catch (Throwable var111) {
                        var10000 = var111;
                        var10001 = false;
                        break;
                     }

                     try {
                        var5.close();
                     } catch (Throwable var110) {
                        var10000 = var110;
                        var10001 = false;
                        break label1041;
                     }

                     if (var1) {
                        var0.close();
                     }

                     return var6;
                  }

                  try {
                     var5.write(var6, 0, var4);
                  } catch (Throwable var114) {
                     var10000 = var114;
                     var10001 = false;
                     break;
                  }

                  ++var2;
               }
            }

            Throwable var118 = var10000;

            label999:
            try {
               var5.close();
            } finally {
               break label999;
            }

            label1003:
            try {
               throw var118;
            } catch (Throwable var108) {
               var10000 = var108;
               var10001 = false;
               break label1003;
            }
         }

         Throwable var117 = var10000;
         if (var1) {
            var0.close();
         }

         throw var117;
      } else {
         throw new IOException("Class not found");
      }
   }

   private String readStringish(int var1, char[] var2) {
      return this.readUTF8(this.cpInfoOffsets[this.readUnsignedShort(var1)], var2);
   }

   private int readTypeAnnotationTarget(Context var1, int var2) {
      int var3;
      label52: {
         int var4;
         label51: {
            var3 = this.readInt(var2);
            var4 = var3 >>> 24;
            if (var4 != 0 && var4 != 1) {
               switch (var4) {
                  case 19:
                  case 20:
                  case 21:
                     var4 = var3 & -16777216;
                     var3 = var2 + 1;
                     var2 = var4;
                     break label52;
                  case 22:
                     break;
                  default:
                     switch (var4) {
                        case 64:
                        case 65:
                           int var6 = var3 & -16777216;
                           int var7 = this.readUnsignedShort(var2 + 1);
                           var4 = var2 + 3;
                           var1.currentLocalVariableAnnotationRangeStarts = new Label[var7];
                           var1.currentLocalVariableAnnotationRangeEnds = new Label[var7];
                           var1.currentLocalVariableAnnotationRangeIndices = new int[var7];
                           int var5 = 0;

                           while(true) {
                              var2 = var6;
                              var3 = var4;
                              if (var5 >= var7) {
                                 break label52;
                              }

                              var3 = this.readUnsignedShort(var4);
                              var2 = this.readUnsignedShort(var4 + 2);
                              int var8 = this.readUnsignedShort(var4 + 4);
                              var4 += 6;
                              var1.currentLocalVariableAnnotationRangeStarts[var5] = this.createLabel(var3, var1.currentMethodLabels);
                              var1.currentLocalVariableAnnotationRangeEnds[var5] = this.createLabel(var3 + var2, var1.currentMethodLabels);
                              var1.currentLocalVariableAnnotationRangeIndices[var5] = var8;
                              ++var5;
                           }
                        case 66:
                           break;
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                           var3 &= -16777216;
                           break label51;
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                           var3 &= -16776961;
                           var4 = var2 + 4;
                           var2 = var3;
                           var3 = var4;
                           break label52;
                        default:
                           throw new IllegalArgumentException();
                     }
                  case 16:
                  case 17:
                  case 18:
                  case 23:
                     var3 &= -256;
                     break label51;
               }
            }

            var4 = var3 & -65536;
            var3 = var2 + 2;
            var2 = var4;
            break label52;
         }

         var4 = var2 + 3;
         var2 = var3;
         var3 = var4;
      }

      var1.currentTypeAnnotationTarget = var2;
      var2 = this.readByte(var3);
      TypePath var9;
      if (var2 == 0) {
         var9 = null;
      } else {
         var9 = new TypePath(this.classFileBuffer, var3);
      }

      var1.currentTypeAnnotationTargetPath = var9;
      return var3 + 1 + var2 * 2;
   }

   private int[] readTypeAnnotations(MethodVisitor var1, Context var2, int var3, boolean var4) {
      char[] var14 = var2.charBuffer;
      int var8 = this.readUnsignedShort(var3);
      int[] var13 = new int[var8];
      var3 += 2;

      for(int var6 = 0; var6 < var8; ++var6) {
         int var5;
         int var9;
         int var10;
         label44: {
            var13[var6] = var3;
            var9 = this.readInt(var3);
            var10 = var9 >>> 24;
            if (var10 != 23) {
               switch (var10) {
                  case 16:
                  case 17:
                  case 18:
                     break;
                  default:
                     switch (var10) {
                        case 64:
                        case 65:
                           int var7 = this.readUnsignedShort(var3 + 1);
                           var3 += 3;

                           while(true) {
                              var5 = var3;
                              if (var7 <= 0) {
                                 break label44;
                              }

                              int var11 = this.readUnsignedShort(var3);
                              var5 = this.readUnsignedShort(var3 + 2);
                              var3 += 6;
                              this.createLabel(var11, var2.currentMethodLabels);
                              this.createLabel(var11 + var5, var2.currentMethodLabels);
                              --var7;
                           }
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                           break;
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                           var5 = var3 + 4;
                           break label44;
                        default:
                           throw new IllegalArgumentException();
                     }
               }
            }

            var5 = var3 + 3;
         }

         var3 = this.readByte(var5);
         TypePath var12 = null;
         if (var10 == 66) {
            if (var3 != 0) {
               var12 = new TypePath(this.classFileBuffer, var5);
            }

            var3 = var5 + var3 * 2 + 1;
            var3 = this.readElementValues(var1.visitTryCatchAnnotation(var9 & -256, var12, this.readUTF8(var3, var14), var4), var3 + 2, true, var14);
         } else {
            var3 = this.readElementValues((AnnotationVisitor)null, var5 + var3 * 2 + 3, true, var14);
         }
      }

      return var13;
   }

   private String readUtf(int var1, int var2, char[] var3) {
      byte[] var10 = this.classFileBuffer;
      int var5 = 0;
      int var4 = var1;

      while(true) {
         while(var4 < var2 + var1) {
            int var6 = var4 + 1;
            byte var7 = var10[var4];
            if ((var7 & 128) == 0) {
               var4 = var5 + 1;
               var3[var5] = (char)(var7 & 127);
               var5 = var6;
            } else {
               if ((var7 & 224) == 192) {
                  var3[var5] = (char)(((var7 & 31) << 6) + (var10[var6] & 63));
                  ++var5;
                  var4 = var6 + 1;
                  continue;
               }

               var4 = var5 + 1;
               int var8 = var6 + 1;
               byte var9 = var10[var6];
               var6 = var8 + 1;
               var3[var5] = (char)(((var7 & 15) << 12) + ((var9 & 63) << 6) + (var10[var8] & 63));
               var5 = var6;
            }

            var6 = var5;
            var5 = var4;
            var4 = var6;
         }

         return new String(var3, 0, var5);
      }
   }

   private int readVerificationTypeInfo(int var1, Object[] var2, int var3, char[] var4, Label[] var5) {
      byte[] var7 = this.classFileBuffer;
      int var6 = var1 + 1;
      switch (var7[var1] & 255) {
         case 0:
            var2[var3] = Opcodes.TOP;
            var1 = var6;
            return var1;
         case 1:
            var2[var3] = Opcodes.INTEGER;
            var1 = var6;
            return var1;
         case 2:
            var2[var3] = Opcodes.FLOAT;
            var1 = var6;
            return var1;
         case 3:
            var2[var3] = Opcodes.DOUBLE;
            var1 = var6;
            return var1;
         case 4:
            var2[var3] = Opcodes.LONG;
            var1 = var6;
            return var1;
         case 5:
            var2[var3] = Opcodes.NULL;
            var1 = var6;
            return var1;
         case 6:
            var2[var3] = Opcodes.UNINITIALIZED_THIS;
            var1 = var6;
            return var1;
         case 7:
            var2[var3] = this.readClass(var6, var4);
            break;
         case 8:
            var2[var3] = this.createLabel(this.readUnsignedShort(var6), var5);
            break;
         default:
            throw new IllegalArgumentException();
      }

      var1 = var6 + 2;
      return var1;
   }

   public void accept(ClassVisitor var1, int var2) {
      this.accept(var1, new Attribute[0], var2);
   }

   public void accept(ClassVisitor var1, Attribute[] var2, int var3) {
      Context var28 = new Context();
      var28.attributePrototypes = var2;
      var28.parsingOptions = var3;
      var28.charBuffer = new char[this.maxStringLength];
      char[] var29 = var28.charBuffer;
      int var4 = this.header;
      int var6 = this.readUnsignedShort(var4);
      String var31 = this.readClass(var4 + 2, var29);
      String var30 = this.readClass(var4 + 4, var29);
      int var7 = this.readUnsignedShort(var4 + 6);
      String[] var26 = new String[var7];
      var4 += 8;

      int var5;
      for(var5 = 0; var5 < var7; ++var5) {
         var26[var5] = this.readClass(var4, var29);
         var4 += 2;
      }

      int var19 = this.getFirstAttributeOffset();
      int var18 = this.readUnsignedShort(var19 - 2);
      var5 = var6;
      String var22 = null;
      String var23 = null;
      int var16 = 0;
      String var21 = null;
      int var15 = 0;
      String var20 = null;
      String var24 = null;
      int var14 = 0;
      int var13 = 0;
      int var12 = 0;
      int var11 = 0;
      int var10 = 0;
      int var9 = 0;
      Attribute var25 = null;
      int var8 = 0;
      var7 = 0;
      var6 = 0;
      int var17 = var4;

      for(var4 = var19; var18 > 0; --var18) {
         String var27 = this.readUTF8(var4, var29);
         var19 = this.readInt(var4 + 2);
         var4 += 6;
         if ("SourceFile".equals(var27)) {
            var23 = this.readUTF8(var4, var29);
         } else if ("InnerClasses".equals(var27)) {
            var7 = var4;
         } else if ("EnclosingMethod".equals(var27)) {
            var14 = var4;
         } else if ("NestHost".equals(var27)) {
            var24 = this.readClass(var4, var29);
         } else if ("NestMembers".equals(var27)) {
            var9 = var4;
         } else if ("PermittedSubclasses".equals(var27)) {
            var8 = var4;
         } else if ("Signature".equals(var27)) {
            var21 = this.readUTF8(var4, var29);
         } else if ("RuntimeVisibleAnnotations".equals(var27)) {
            var13 = var4;
         } else if ("RuntimeVisibleTypeAnnotations".equals(var27)) {
            var11 = var4;
         } else if ("Deprecated".equals(var27)) {
            var5 |= 131072;
         } else if ("Synthetic".equals(var27)) {
            var5 |= 4096;
         } else if ("SourceDebugExtension".equals(var27)) {
            if (var19 > this.classFileBuffer.length - var4) {
               throw new IllegalArgumentException();
            }

            var22 = this.readUtf(var4, var19, new char[var19]);
         } else if ("RuntimeInvisibleAnnotations".equals(var27)) {
            var12 = var4;
         } else if ("RuntimeInvisibleTypeAnnotations".equals(var27)) {
            var10 = var4;
         } else if ("Record".equals(var27)) {
            var5 |= 65536;
            var6 = var4;
         } else if ("Module".equals(var27)) {
            var16 = var4;
         } else if ("ModuleMainClass".equals(var27)) {
            var20 = this.readClass(var4, var29);
         } else if ("ModulePackages".equals(var27)) {
            var15 = var4;
         } else if (!"BootstrapMethods".equals(var27)) {
            Attribute var35 = this.readAttribute(var2, var27, var4, var19, var29, -1, (Label[])null);
            var35.nextAttribute = var25;
            var25 = var35;
         }

         var4 += var19;
      }

      var1.visit(this.readInt(this.cpInfoOffsets[1] - 7), var5, var31, var21, var30, var26);
      if ((var3 & 2) == 0 && (var23 != null || var22 != null)) {
         var1.visitSource(var23, var22);
      }

      if (var16 != 0) {
         this.readModuleAttributes(var1, var28, var16, var15, var20);
      }

      if (var24 != null) {
         var1.visitNestHost(var24);
      }

      String var32;
      if (var14 != 0) {
         var21 = this.readClass(var14, var29);
         var3 = this.readUnsignedShort(var14 + 2);
         if (var3 == 0) {
            var32 = null;
         } else {
            var32 = this.readUTF8(this.cpInfoOffsets[var3], var29);
         }

         if (var3 == 0) {
            var20 = null;
         } else {
            var20 = this.readUTF8(this.cpInfoOffsets[var3] + 2, var29);
         }

         var1.visitOuterClass(var21, var32, var20);
      }

      if (var13 != 0) {
         var4 = this.readUnsignedShort(var13);

         for(var3 = var13 + 2; var4 > 0; --var4) {
            var3 = this.readElementValues(var1.visitAnnotation(this.readUTF8(var3, var29), true), var3 + 2, true, var29);
         }
      }

      if (var12 != 0) {
         var3 = this.readUnsignedShort(var12);

         for(var4 = var12 + 2; var3 > 0; --var3) {
            var4 = this.readElementValues(var1.visitAnnotation(this.readUTF8(var4, var29), false), var4 + 2, true, var29);
         }
      }

      if (var11 != 0) {
         var3 = this.readUnsignedShort(var11);

         for(var4 = var11 + 2; var3 > 0; --var3) {
            var4 = this.readTypeAnnotationTarget(var28, var4);
            var32 = this.readUTF8(var4, var29);
            var4 = this.readElementValues(var1.visitTypeAnnotation(var28.currentTypeAnnotationTarget, var28.currentTypeAnnotationTargetPath, var32, true), var4 + 2, true, var29);
         }
      }

      Attribute var33 = var25;
      if (var10 != 0) {
         var3 = this.readUnsignedShort(var10);
         var4 = var10 + 2;

         while(true) {
            var33 = var25;
            if (var3 <= 0) {
               break;
            }

            var4 = this.readTypeAnnotationTarget(var28, var4);
            var32 = this.readUTF8(var4, var29);
            var4 = this.readElementValues(var1.visitTypeAnnotation(var28.currentTypeAnnotationTarget, var28.currentTypeAnnotationTargetPath, var32, false), var4 + 2, true, var29);
            --var3;
         }
      }

      while(var33 != null) {
         Attribute var34 = var33.nextAttribute;
         var33.nextAttribute = null;
         var1.visitAttribute(var33);
         var33 = var34;
      }

      if (var9 != 0) {
         var3 = this.readUnsignedShort(var9);

         for(var4 = var9 + 2; var3 > 0; --var3) {
            var1.visitNestMember(this.readClass(var4, var29));
            var4 += 2;
         }
      }

      if (var8 != 0) {
         var3 = this.readUnsignedShort(var8);

         for(var4 = var8 + 2; var3 > 0; --var3) {
            var1.visitPermittedSubclass(this.readClass(var4, var29));
            var4 += 2;
         }
      }

      if (var7 != 0) {
         var3 = this.readUnsignedShort(var7);

         for(var4 = var7 + 2; var3 > 0; --var3) {
            var1.visitInnerClass(this.readClass(var4, var29), this.readClass(var4 + 2, var29), this.readUTF8(var4 + 4, var29), this.readUnsignedShort(var4 + 6));
            var4 += 8;
         }
      }

      if (var6 != 0) {
         var4 = this.readUnsignedShort(var6);

         for(var3 = var6 + 2; var4 > 0; --var4) {
            var3 = this.readRecordComponent(var1, var28, var3);
         }
      }

      var4 = this.readUnsignedShort(var17);

      for(var3 = var17 + 2; var4 > 0; --var4) {
         var3 = this.readField(var1, var28, var3);
      }

      var5 = this.readUnsignedShort(var3);
      var4 = var3 + 2;

      for(var3 = var5; var3 > 0; --var3) {
         var4 = this.readMethod(var1, var28, var4);
      }

      var1.visitEnd();
   }

   public int getAccess() {
      return this.readUnsignedShort(this.header);
   }

   public String getClassName() {
      return this.readClass(this.header + 2, new char[this.maxStringLength]);
   }

   final int getFirstAttributeOffset() {
      int var1 = this.header;
      var1 = var1 + 8 + this.readUnsignedShort(var1 + 6) * 2;
      int var2 = this.readUnsignedShort(var1);

      int var3;
      for(var1 += 2; var2 > 0; --var2) {
         var3 = this.readUnsignedShort(var1 + 6);

         for(var1 += 8; var3 > 0; --var3) {
            var1 += this.readInt(var1 + 2) + 6;
         }
      }

      var2 = this.readUnsignedShort(var1);

      for(var1 += 2; var2 > 0; --var2) {
         var3 = this.readUnsignedShort(var1 + 6);

         for(var1 += 8; var3 > 0; --var3) {
            var1 += this.readInt(var1 + 2) + 6;
         }
      }

      return var1 + 2;
   }

   public String[] getInterfaces() {
      int var2 = this.header + 6;
      int var3 = this.readUnsignedShort(var2);
      String[] var4 = new String[var3];
      if (var3 > 0) {
         char[] var5 = new char[this.maxStringLength];

         for(int var1 = 0; var1 < var3; ++var1) {
            var2 += 2;
            var4[var1] = this.readClass(var2, var5);
         }
      }

      return var4;
   }

   public int getItem(int var1) {
      return this.cpInfoOffsets[var1];
   }

   public int getItemCount() {
      return this.cpInfoOffsets.length;
   }

   public int getMaxStringLength() {
      return this.maxStringLength;
   }

   public String getSuperName() {
      return this.readClass(this.header + 4, new char[this.maxStringLength]);
   }

   public int readByte(int var1) {
      return this.classFileBuffer[var1] & 255;
   }

   protected void readBytecodeInstructionOffset(int var1) {
   }

   public String readClass(int var1, char[] var2) {
      return this.readStringish(var1, var2);
   }

   public Object readConst(int var1, char[] var2) {
      int var3 = this.cpInfoOffsets[var1];
      int var4 = this.classFileBuffer[var3 - 1];
      switch (var4) {
         case 3:
            return this.readInt(var3);
         case 4:
            return Float.intBitsToFloat(this.readInt(var3));
         case 5:
            return this.readLong(var3);
         case 6:
            return Double.longBitsToDouble(this.readLong(var3));
         case 7:
            return Type.getObjectType(this.readUTF8(var3, var2));
         case 8:
            return this.readUTF8(var3, var2);
         default:
            switch (var4) {
               case 15:
                  var1 = this.readByte(var3);
                  var3 = this.cpInfoOffsets[this.readUnsignedShort(var3 + 1)];
                  var4 = this.cpInfoOffsets[this.readUnsignedShort(var3 + 2)];
                  String var7 = this.readClass(var3, var2);
                  String var6 = this.readUTF8(var4, var2);
                  String var8 = this.readUTF8(var4 + 2, var2);
                  boolean var5;
                  if (this.classFileBuffer[var3 - 1] == 11) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  return new Handle(var1, var7, var6, var8, var5);
               case 16:
                  return Type.getMethodType(this.readUTF8(var3, var2));
               case 17:
                  return this.readConstantDynamic(var1, var2);
               default:
                  throw new IllegalArgumentException();
            }
      }
   }

   public int readInt(int var1) {
      byte[] var5 = this.classFileBuffer;
      byte var2 = var5[var1];
      byte var3 = var5[var1 + 1];
      byte var4 = var5[var1 + 2];
      return var5[var1 + 3] & 255 | (var2 & 255) << 24 | (var3 & 255) << 16 | (var4 & 255) << 8;
   }

   protected Label readLabel(int var1, Label[] var2) {
      if (var2[var1] == null) {
         var2[var1] = new Label();
      }

      return var2[var1];
   }

   public long readLong(int var1) {
      return (long)this.readInt(var1) << 32 | (long)this.readInt(var1 + 4) & 4294967295L;
   }

   public String readModule(int var1, char[] var2) {
      return this.readStringish(var1, var2);
   }

   public String readPackage(int var1, char[] var2) {
      return this.readStringish(var1, var2);
   }

   public short readShort(int var1) {
      byte[] var3 = this.classFileBuffer;
      byte var2 = var3[var1];
      return (short)(var3[var1 + 1] & 255 | (var2 & 255) << 8);
   }

   public String readUTF8(int var1, char[] var2) {
      int var3 = this.readUnsignedShort(var1);
      return var1 != 0 && var3 != 0 ? this.readUtf(var3, var2) : null;
   }

   public int readUnsignedShort(int var1) {
      byte[] var3 = this.classFileBuffer;
      byte var2 = var3[var1];
      return var3[var1 + 1] & 255 | (var2 & 255) << 8;
   }

   final String readUtf(int var1, char[] var2) {
      String[] var4 = this.constantUtf8Values;
      String var5 = var4[var1];
      if (var5 != null) {
         return var5;
      } else {
         int var3 = this.cpInfoOffsets[var1];
         String var6 = this.readUtf(var3 + 2, this.readUnsignedShort(var3), var2);
         var4[var1] = var6;
         return var6;
      }
   }
}
