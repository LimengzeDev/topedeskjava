package net.bytebuddy.jar.asm;

class Frame {
   static final int APPEND_FRAME = 252;
   private static final int ARRAY_OF = 67108864;
   private static final int BOOLEAN = 4194313;
   private static final int BYTE = 4194314;
   private static final int CHAR = 4194315;
   static final int CHOP_FRAME = 248;
   private static final int CONSTANT_KIND = 4194304;
   private static final int DIM_MASK = -67108864;
   private static final int DIM_SHIFT = 26;
   private static final int DIM_SIZE = 6;
   private static final int DOUBLE = 4194307;
   private static final int ELEMENT_OF = -67108864;
   private static final int FLAGS_SHIFT = 20;
   private static final int FLAGS_SIZE = 2;
   private static final int FLOAT = 4194306;
   static final int FULL_FRAME = 255;
   private static final int INTEGER = 4194305;
   private static final int ITEM_ASM_BOOLEAN = 9;
   private static final int ITEM_ASM_BYTE = 10;
   private static final int ITEM_ASM_CHAR = 11;
   private static final int ITEM_ASM_SHORT = 12;
   static final int ITEM_DOUBLE = 3;
   static final int ITEM_FLOAT = 2;
   static final int ITEM_INTEGER = 1;
   static final int ITEM_LONG = 4;
   static final int ITEM_NULL = 5;
   static final int ITEM_OBJECT = 7;
   static final int ITEM_TOP = 0;
   static final int ITEM_UNINITIALIZED = 8;
   static final int ITEM_UNINITIALIZED_THIS = 6;
   private static final int KIND_MASK = 62914560;
   private static final int KIND_SHIFT = 22;
   private static final int KIND_SIZE = 4;
   private static final int LOCAL_KIND = 16777216;
   private static final int LONG = 4194308;
   private static final int NULL = 4194309;
   private static final int REFERENCE_KIND = 8388608;
   static final int RESERVED = 128;
   static final int SAME_FRAME = 0;
   static final int SAME_FRAME_EXTENDED = 251;
   static final int SAME_LOCALS_1_STACK_ITEM_FRAME = 64;
   static final int SAME_LOCALS_1_STACK_ITEM_FRAME_EXTENDED = 247;
   private static final int SHORT = 4194316;
   private static final int STACK_KIND = 20971520;
   private static final int TOP = 4194304;
   private static final int TOP_IF_LONG_OR_DOUBLE_FLAG = 1048576;
   private static final int UNINITIALIZED_KIND = 12582912;
   private static final int UNINITIALIZED_THIS = 4194310;
   private static final int VALUE_MASK = 1048575;
   private static final int VALUE_SIZE = 20;
   private int initializationCount;
   private int[] initializations;
   private int[] inputLocals;
   private int[] inputStack;
   private int[] outputLocals;
   private int[] outputStack;
   private short outputStackStart;
   private short outputStackTop;
   Label owner;

   Frame(Label var1) {
      this.owner = var1;
   }

   private void addInitializedType(int var1) {
      if (this.initializations == null) {
         this.initializations = new int[2];
      }

      int var2 = this.initializations.length;
      int var3 = this.initializationCount;
      int[] var4;
      if (var3 >= var2) {
         var4 = new int[Math.max(var3 + 1, var2 * 2)];
         System.arraycopy(this.initializations, 0, var4, 0, var2);
         this.initializations = var4;
      }

      var4 = this.initializations;
      var2 = this.initializationCount++;
      var4[var2] = var1;
   }

   static int getAbstractTypeFromApiFormat(SymbolTable var0, Object var1) {
      if (var1 instanceof Integer) {
         return 4194304 | (Integer)var1;
      } else {
         return var1 instanceof String ? getAbstractTypeFromDescriptor(var0, Type.getObjectType((String)var1).getDescriptor(), 0) : var0.addUninitializedType("", ((Label)var1).bytecodeOffset) | 12582912;
      }
   }

   private static int getAbstractTypeFromDescriptor(SymbolTable var0, String var1, int var2) {
      int var4 = var1.charAt(var2);
      int var3 = 4194306;
      if (var4 != 70) {
         if (var4 == 76) {
            return var0.addType(var1.substring(var2 + 1, var1.length() - 1)) | 8388608;
         } else {
            if (var4 != 83) {
               if (var4 == 86) {
                  return 0;
               }

               if (var4 != 73) {
                  if (var4 == 74) {
                     return 4194308;
                  }

                  if (var4 != 90) {
                     StringBuilder var6;
                     if (var4 == 91) {
                        for(var4 = var2 + 1; var1.charAt(var4) == '['; ++var4) {
                        }

                        char var5 = var1.charAt(var4);
                        if (var5 != 'F') {
                           if (var5 != 'L') {
                              if (var5 != 'S') {
                                 if (var5 != 'Z') {
                                    if (var5 != 'I') {
                                       if (var5 != 'J') {
                                          switch (var5) {
                                             case 'B':
                                                var3 = 4194314;
                                                break;
                                             case 'C':
                                                var3 = 4194315;
                                                break;
                                             case 'D':
                                                var3 = 4194307;
                                                break;
                                             default:
                                                var6 = new StringBuilder();
                                                var6.append("Invalid descriptor fragment: ");
                                                var6.append(var1.substring(var4));
                                                throw new IllegalArgumentException(var6.toString());
                                          }
                                       } else {
                                          var3 = 4194308;
                                       }
                                    } else {
                                       var3 = 4194305;
                                    }
                                 } else {
                                    var3 = 4194313;
                                 }
                              } else {
                                 var3 = 4194316;
                              }
                           } else {
                              var3 = var0.addType(var1.substring(var4 + 1, var1.length() - 1)) | 8388608;
                           }
                        }

                        return var4 - var2 << 26 | var3;
                     }

                     switch (var4) {
                        case 66:
                        case 67:
                           break;
                        case 68:
                           return 4194307;
                        default:
                           var6 = new StringBuilder();
                           var6.append("Invalid descriptor: ");
                           var6.append(var1.substring(var2));
                           throw new IllegalArgumentException(var6.toString());
                     }
                  }
               }
            }

            return 4194305;
         }
      } else {
         return 4194306;
      }
   }

   static int getAbstractTypeFromInternalName(SymbolTable var0, String var1) {
      return var0.addType(var1) | 8388608;
   }

   private int getConcreteOutputType(int var1, int var2) {
      int var5 = -67108864 & var1;
      int var4 = 62914560 & var1;
      int var3 = 4194304;
      if (var4 == 16777216) {
         var2 = var5 + this.inputLocals[var1 & 1048575];
         if ((var1 & 1048576) != 0) {
            var1 = var3;
            if (var2 == 4194308) {
               return var1;
            }

            if (var2 == 4194307) {
               var1 = var3;
               return var1;
            }
         }

         var1 = var2;
         return var1;
      } else if (var4 != 20971520) {
         return var1;
      } else {
         var2 = var5 + this.inputStack[var2 - (1048575 & var1)];
         if ((var1 & 1048576) != 0) {
            var1 = var3;
            if (var2 == 4194308) {
               return var1;
            }

            if (var2 == 4194307) {
               var1 = var3;
               return var1;
            }
         }

         var1 = var2;
         return var1;
      }
   }

   private int getInitializedType(SymbolTable var1, int var2) {
      if (var2 == 4194310 || (-4194304 & var2) == 12582912) {
         for(int var3 = 0; var3 < this.initializationCount; ++var3) {
            int var4;
            label30: {
               int var5 = this.initializations[var3];
               int var7 = 62914560 & var5;
               int var6 = var5 & 1048575;
               if (var7 == 16777216) {
                  var4 = this.inputLocals[var6];
               } else {
                  var4 = var5;
                  if (var7 != 20971520) {
                     break label30;
                  }

                  int[] var8 = this.inputStack;
                  var4 = var8[var8.length - var6];
               }

               var4 += -67108864 & var5;
            }

            if (var2 == var4) {
               if (var2 == 4194310) {
                  var2 = var1.addType(var1.getClassName());
               } else {
                  var2 = var1.addType(var1.getType(var2 & 1048575).value);
               }

               return var2 | 8388608;
            }
         }
      }

      return var2;
   }

   private int getLocal(int var1) {
      int[] var4 = this.outputLocals;
      if (var4 != null && var1 < var4.length) {
         int var3 = var4[var1];
         int var2 = var3;
         if (var3 == 0) {
            var2 = var1 | 16777216;
            var4[var1] = var2;
         }

         return var2;
      } else {
         return var1 | 16777216;
      }
   }

   private static boolean merge(SymbolTable var0, int var1, int[] var2, int var3) {
      int var7 = var2[var3];
      if (var7 == var1) {
         return false;
      } else {
         int var4 = var1;
         if ((67108863 & var1) == 4194309) {
            if (var7 == 4194309) {
               return false;
            }

            var4 = 4194309;
         }

         if (var7 == 0) {
            var2[var3] = var4;
            return true;
         } else {
            int var5 = var7 & -67108864;
            var1 = 4194304;
            if (var5 == 0 && (var7 & 62914560) != 8388608) {
               if (var7 == 4194309) {
                  var1 = var4;
                  if ((var4 & -67108864) == 0) {
                     if ((var4 & 62914560) == 8388608) {
                        var1 = var4;
                     } else {
                        var1 = 4194304;
                     }
                  }
               }
            } else {
               label79: {
                  if (var4 == 4194309) {
                     return false;
                  }

                  if ((var4 & -4194304) == (-4194304 & var7)) {
                     if ((var7 & 62914560) == 8388608) {
                        var1 = var4 & -67108864 | 8388608 | var0.addMergedType(var4 & 1048575, 1048575 & var7);
                        break label79;
                     }

                     var1 = (var4 & -67108864) - 67108864 | 8388608;
                     var4 = var0.addType("java/lang/Object");
                  } else {
                     int var6 = var4 & -67108864;
                     if (var6 == 0 && (var4 & 62914560) != 8388608) {
                        break label79;
                     }

                     var1 = var6;
                     if (var6 != 0) {
                        var1 = var6;
                        if ((var4 & 62914560) != 8388608) {
                           var1 = var6 - 67108864;
                        }
                     }

                     var4 = var5;
                     if (var5 != 0) {
                        var4 = var5;
                        if ((var7 & 62914560) != 8388608) {
                           var4 = var5 - 67108864;
                        }
                     }

                     var1 = Math.min(var1, var4) | 8388608;
                     var4 = var0.addType("java/lang/Object");
                  }

                  var1 |= var4;
               }
            }

            if (var1 != var7) {
               var2[var3] = var1;
               return true;
            } else {
               return false;
            }
         }
      }
   }

   private int pop() {
      short var2 = this.outputStackTop;
      short var1;
      if (var2 > 0) {
         int[] var3 = this.outputStack;
         var1 = (short)(var2 - 1);
         this.outputStackTop = var1;
         return var3[var1];
      } else {
         var1 = (short)(this.outputStackStart - 1);
         this.outputStackStart = var1;
         return 20971520 | -var1;
      }
   }

   private void pop(int var1) {
      short var2 = this.outputStackTop;
      if (var2 >= var1) {
         this.outputStackTop = (short)(var2 - var1);
      } else {
         this.outputStackStart = (short)(this.outputStackStart - (var1 - var2));
         this.outputStackTop = 0;
      }

   }

   private void pop(String var1) {
      char var2 = var1.charAt(0);
      if (var2 == '(') {
         this.pop((Type.getArgumentsAndReturnSizes(var1) >> 2) - 1);
      } else if (var2 != 'J' && var2 != 'D') {
         this.pop(1);
      } else {
         this.pop(2);
      }

   }

   private void push(int var1) {
      if (this.outputStack == null) {
         this.outputStack = new int[10];
      }

      int var4 = this.outputStack.length;
      short var3 = this.outputStackTop;
      int[] var5;
      if (var3 >= var4) {
         var5 = new int[Math.max(var3 + 1, var4 * 2)];
         System.arraycopy(this.outputStack, 0, var5, 0, var4);
         this.outputStack = var5;
      }

      var5 = this.outputStack;
      var3 = this.outputStackTop;
      short var2 = (short)(var3 + 1);
      this.outputStackTop = var2;
      var5[var3] = var1;
      var2 += this.outputStackStart;
      if (var2 > this.owner.outputStackMax) {
         this.owner.outputStackMax = var2;
      }

   }

   private void push(SymbolTable var1, String var2) {
      int var3 = 0;
      if (var2.charAt(0) == '(') {
         var3 = Type.getReturnTypeOffset(var2);
      }

      var3 = getAbstractTypeFromDescriptor(var1, var2, var3);
      if (var3 != 0) {
         this.push(var3);
         if (var3 == 4194308 || var3 == 4194307) {
            this.push(4194304);
         }
      }

   }

   static void putAbstractType(SymbolTable var0, int var1, ByteVector var2) {
      int var3 = (-67108864 & var1) >> 26;
      if (var3 == 0) {
         var3 = var1 & 1048575;
         var1 &= 62914560;
         if (var1 != 4194304) {
            if (var1 != 8388608) {
               if (var1 != 12582912) {
                  throw new AssertionError();
               }

               var2.putByte(8).putShort((int)var0.getType(var3).data);
            } else {
               var2.putByte(7).putShort(var0.addConstantClass(var0.getType(var3).value).index);
            }
         } else {
            var2.putByte(var3);
         }
      } else {
         StringBuilder var4;
         for(var4 = new StringBuilder(); var3 > 0; --var3) {
            var4.append('[');
         }

         if ((var1 & 62914560) == 8388608) {
            var4.append('L');
            var4.append(var0.getType(var1 & 1048575).value);
            var4.append(';');
         } else {
            var1 &= 1048575;
            if (var1 != 1) {
               if (var1 != 2) {
                  if (var1 != 3) {
                     if (var1 != 4) {
                        switch (var1) {
                           case 9:
                              var4.append('Z');
                              break;
                           case 10:
                              var4.append('B');
                              break;
                           case 11:
                              var4.append('C');
                              break;
                           case 12:
                              var4.append('S');
                              break;
                           default:
                              throw new AssertionError();
                        }
                     } else {
                        var4.append('J');
                     }
                  } else {
                     var4.append('D');
                  }
               } else {
                  var4.append('F');
               }
            } else {
               var4.append('I');
            }
         }

         var2.putByte(7).putShort(var0.addConstantClass(var4.toString()).index);
      }

   }

   private void setLocal(int var1, int var2) {
      if (this.outputLocals == null) {
         this.outputLocals = new int[10];
      }

      int var3 = this.outputLocals.length;
      if (var1 >= var3) {
         int[] var4 = new int[Math.max(var1 + 1, var3 * 2)];
         System.arraycopy(this.outputLocals, 0, var4, 0, var3);
         this.outputLocals = var4;
      }

      this.outputLocals[var1] = var2;
   }

   final void accept(MethodWriter var1) {
      int[] var11 = this.inputLocals;
      byte var9 = 0;
      int var3 = 0;
      int var2 = 0;

      while(true) {
         int var4 = 0;

         while(true) {
            int var5 = var11.length;
            int var6 = 2;
            int var7;
            byte var13;
            if (var3 >= var5) {
               int[] var10 = this.inputStack;
               var4 = 0;

               for(var3 = 0; var4 < var10.length; ++var3) {
                  var5 = var10[var4];
                  if (var5 != 4194308 && var5 != 4194307) {
                     var13 = 1;
                  } else {
                     var13 = 2;
                  }

                  var4 += var13;
               }

               var4 = var1.visitFrameStart(this.owner.bytecodeOffset, var2, var3);
               int var8 = 0;

               while(true) {
                  var5 = var9;
                  var6 = var4;
                  var7 = var3;
                  if (var2 <= 0) {
                     while(var7 > 0) {
                        var3 = var10[var5];
                        byte var12;
                        if (var3 != 4194308 && var3 != 4194307) {
                           var12 = 1;
                        } else {
                           var12 = 2;
                        }

                        var5 += var12;
                        var1.visitAbstractType(var6, var3);
                        ++var6;
                        --var7;
                     }

                     var1.visitFrameEnd();
                     return;
                  }

                  var6 = var11[var8];
                  if (var6 != 4194308 && var6 != 4194307) {
                     var13 = 1;
                  } else {
                     var13 = 2;
                  }

                  var8 += var13;
                  var1.visitAbstractType(var4, var6);
                  --var2;
                  ++var4;
               }
            }

            var7 = var11[var3];
            var13 = (byte)var6;
            if (var7 != 4194308) {
               if (var7 == 4194307) {
                  var13 = (byte)var6;
               } else {
                  var13 = 1;
               }
            }

            var3 += var13;
            if (var7 != 4194304) {
               var2 += var4 + 1;
               break;
            }

            ++var4;
         }
      }
   }

   final void copyFrom(Frame var1) {
      this.inputLocals = var1.inputLocals;
      this.inputStack = var1.inputStack;
      this.outputStackStart = 0;
      this.outputLocals = var1.outputLocals;
      this.outputStack = var1.outputStack;
      this.outputStackTop = var1.outputStackTop;
      this.initializationCount = var1.initializationCount;
      this.initializations = var1.initializations;
   }

   void execute(int var1, int var2, Symbol var3, SymbolTable var4) {
      label386: {
         label387: {
            label186:
            switch (var1) {
               case 0:
                  return;
               case 1:
                  this.push(4194309);
                  return;
               case 9:
               case 10:
                  break;
               case 11:
               case 12:
               case 13:
                  break label387;
               case 14:
               case 15:
                  break label386;
               case 18:
                  var1 = var3.tag;
                  switch (var1) {
                     case 3:
                        this.push(4194305);
                        return;
                     case 4:
                        this.push(4194306);
                        return;
                     case 5:
                        this.push(4194308);
                        this.push(4194304);
                        return;
                     case 6:
                        this.push(4194307);
                        this.push(4194304);
                        return;
                     case 7:
                        this.push(var4.addType("java/lang/Class") | 8388608);
                        return;
                     case 8:
                        this.push(var4.addType("java/lang/String") | 8388608);
                        return;
                     default:
                        switch (var1) {
                           case 15:
                              this.push(var4.addType("java/lang/invoke/MethodHandle") | 8388608);
                              return;
                           case 16:
                              this.push(var4.addType("java/lang/invoke/MethodType") | 8388608);
                              return;
                           case 17:
                              this.push(var4, var3.value);
                              return;
                           default:
                              throw new AssertionError();
                        }
                  }
               default:
                  switch (var1) {
                     case 21:
                        break;
                     case 22:
                        break label186;
                     case 23:
                        break label387;
                     case 24:
                        break label386;
                     case 25:
                        this.push(this.getLocal(var2));
                        return;
                     default:
                        label389: {
                           label390: {
                              int var5;
                              label161:
                              switch (var1) {
                                 case 47:
                                    break;
                                 case 48:
                                    break label390;
                                 case 49:
                                    break label389;
                                 case 50:
                                    this.pop(1);
                                    var1 = this.pop();
                                    if (var1 != 4194309) {
                                       var1 -= 67108864;
                                    }

                                    this.push(var1);
                                    return;
                                 case 54:
                                 case 56:
                                 case 58:
                                    this.setLocal(var2, this.pop());
                                    if (var2 > 0) {
                                       --var2;
                                       var5 = this.getLocal(var2);
                                       if (var5 != 4194308 && var5 != 4194307) {
                                          var1 = var5 & 62914560;
                                          if (var1 == 16777216 || var1 == 20971520) {
                                             this.setLocal(var2, var5 | 1048576);
                                             return;
                                          }
                                       } else {
                                          this.setLocal(var2, 4194304);
                                       }

                                       return;
                                    }

                                    return;
                                 case 55:
                                 case 57:
                                    this.pop(1);
                                    this.setLocal(var2, this.pop());
                                    this.setLocal(var2 + 1, 4194304);
                                    if (var2 > 0) {
                                       --var2;
                                       var5 = this.getLocal(var2);
                                       if (var5 != 4194308 && var5 != 4194307) {
                                          var1 = var5 & 62914560;
                                          if (var1 == 16777216 || var1 == 20971520) {
                                             this.setLocal(var2, var5 | 1048576);
                                             return;
                                          }
                                       } else {
                                          this.setLocal(var2, 4194304);
                                       }

                                       return;
                                    }

                                    return;
                                 default:
                                    switch (var1) {
                                       case 79:
                                       case 81:
                                       case 83:
                                       case 84:
                                       case 85:
                                       case 86:
                                          this.pop(3);
                                          return;
                                       case 80:
                                       case 82:
                                          this.pop(4);
                                          return;
                                       case 88:
                                       case 159:
                                       case 160:
                                       case 161:
                                       case 162:
                                       case 163:
                                       case 164:
                                       case 165:
                                       case 166:
                                       case 173:
                                       case 175:
                                          this.pop(2);
                                          return;
                                       case 89:
                                          var1 = this.pop();
                                          this.push(var1);
                                          this.push(var1);
                                          return;
                                       case 90:
                                          var2 = this.pop();
                                          var1 = this.pop();
                                          this.push(var2);
                                          this.push(var1);
                                          this.push(var2);
                                          return;
                                       case 91:
                                          var1 = this.pop();
                                          var5 = this.pop();
                                          var2 = this.pop();
                                          this.push(var1);
                                          this.push(var2);
                                          this.push(var5);
                                          this.push(var1);
                                          return;
                                       case 92:
                                          var1 = this.pop();
                                          var2 = this.pop();
                                          this.push(var2);
                                          this.push(var1);
                                          this.push(var2);
                                          this.push(var1);
                                          return;
                                       case 93:
                                          var5 = this.pop();
                                          var1 = this.pop();
                                          var2 = this.pop();
                                          this.push(var1);
                                          this.push(var5);
                                          this.push(var2);
                                          this.push(var1);
                                          this.push(var5);
                                          return;
                                       case 94:
                                          var5 = this.pop();
                                          var1 = this.pop();
                                          var2 = this.pop();
                                          int var6 = this.pop();
                                          this.push(var1);
                                          this.push(var5);
                                          this.push(var6);
                                          this.push(var2);
                                          this.push(var1);
                                          this.push(var5);
                                          return;
                                       case 95:
                                          var1 = this.pop();
                                          var2 = this.pop();
                                          this.push(var1);
                                          this.push(var2);
                                          return;
                                       case 96:
                                       case 100:
                                       case 104:
                                       case 108:
                                       case 112:
                                       case 120:
                                       case 122:
                                       case 124:
                                       case 126:
                                       case 128:
                                       case 130:
                                       case 136:
                                       case 142:
                                       case 149:
                                       case 150:
                                          break;
                                       case 97:
                                       case 101:
                                       case 105:
                                       case 109:
                                       case 113:
                                       case 127:
                                       case 129:
                                       case 131:
                                          this.pop(4);
                                          this.push(4194308);
                                          this.push(4194304);
                                          return;
                                       case 98:
                                       case 102:
                                       case 106:
                                       case 110:
                                       case 114:
                                       case 137:
                                       case 144:
                                          break label390;
                                       case 99:
                                       case 103:
                                       case 107:
                                       case 111:
                                       case 115:
                                          this.pop(4);
                                          this.push(4194307);
                                          this.push(4194304);
                                          return;
                                       case 116:
                                       case 117:
                                       case 118:
                                       case 119:
                                       case 145:
                                       case 146:
                                       case 147:
                                       case 167:
                                       case 177:
                                          return;
                                       case 121:
                                       case 123:
                                       case 125:
                                          this.pop(3);
                                          this.push(4194308);
                                          this.push(4194304);
                                          return;
                                       case 132:
                                          this.setLocal(var2, 4194305);
                                          return;
                                       case 133:
                                       case 140:
                                          this.pop(1);
                                          this.push(4194308);
                                          this.push(4194304);
                                          return;
                                       case 134:
                                          this.pop(1);
                                          this.push(4194306);
                                          return;
                                       case 135:
                                       case 141:
                                          this.pop(1);
                                          this.push(4194307);
                                          this.push(4194304);
                                          return;
                                       case 138:
                                          break label389;
                                       case 139:
                                       case 190:
                                       case 193:
                                          this.pop(1);
                                          this.push(4194305);
                                          return;
                                       case 143:
                                          break label161;
                                       case 148:
                                       case 151:
                                       case 152:
                                          this.pop(4);
                                          this.push(4194305);
                                          return;
                                       case 168:
                                       case 169:
                                          throw new IllegalArgumentException("JSR/RET are not supported with computeFrames option");
                                       case 178:
                                          this.push(var4, var3.value);
                                          return;
                                       case 179:
                                          this.pop(var3.value);
                                          return;
                                       case 180:
                                          this.pop(1);
                                          this.push(var4, var3.value);
                                          return;
                                       case 181:
                                          this.pop(var3.value);
                                          this.pop();
                                          return;
                                       case 182:
                                       case 183:
                                       case 184:
                                       case 185:
                                          this.pop(var3.value);
                                          if (var1 != 184) {
                                             var2 = this.pop();
                                             if (var1 == 183 && var3.name.charAt(0) == '<') {
                                                this.addInitializedType(var2);
                                             }
                                          }

                                          this.push(var4, var3.value);
                                          return;
                                       case 186:
                                          this.pop(var3.value);
                                          this.push(var4, var3.value);
                                          return;
                                       case 187:
                                          this.push(12582912 | var4.addUninitializedType(var3.value, var2));
                                          return;
                                       case 188:
                                          this.pop();
                                          switch (var2) {
                                             case 4:
                                                this.push(71303177);
                                                return;
                                             case 5:
                                                this.push(71303179);
                                                return;
                                             case 6:
                                                this.push(71303170);
                                                return;
                                             case 7:
                                                this.push(71303171);
                                                return;
                                             case 8:
                                                this.push(71303178);
                                                return;
                                             case 9:
                                                this.push(71303180);
                                                return;
                                             case 10:
                                                this.push(71303169);
                                                return;
                                             case 11:
                                                this.push(71303172);
                                                return;
                                             default:
                                                throw new IllegalArgumentException();
                                          }
                                       case 189:
                                          String var7 = var3.value;
                                          this.pop();
                                          if (var7.charAt(0) == '[') {
                                             StringBuilder var9 = new StringBuilder();
                                             var9.append('[');
                                             var9.append(var7);
                                             this.push(var4, var9.toString());
                                          } else {
                                             this.push(var4.addType(var7) | 75497472);
                                          }

                                          return;
                                       case 192:
                                          String var8 = var3.value;
                                          this.pop();
                                          if (var8.charAt(0) == '[') {
                                             this.push(var4, var8);
                                          } else {
                                             this.push(var4.addType(var8) | 8388608);
                                          }

                                          return;
                                       default:
                                          switch (var1) {
                                             case 197:
                                                this.pop(var2);
                                                this.push(var4, var3.value);
                                                return;
                                             case 198:
                                             case 199:
                                                break;
                                             default:
                                                throw new IllegalArgumentException();
                                          }
                                       case 87:
                                       case 153:
                                       case 154:
                                       case 155:
                                       case 156:
                                       case 157:
                                       case 158:
                                       case 170:
                                       case 171:
                                       case 172:
                                       case 174:
                                       case 176:
                                       case 191:
                                       case 194:
                                       case 195:
                                          this.pop(1);
                                          return;
                                    }
                                 case 46:
                                 case 51:
                                 case 52:
                                 case 53:
                                    this.pop(2);
                                    this.push(4194305);
                                    return;
                              }

                              this.pop(2);
                              this.push(4194308);
                              this.push(4194304);
                              return;
                           }

                           this.pop(2);
                           this.push(4194306);
                           return;
                        }

                        this.pop(2);
                        this.push(4194307);
                        this.push(4194304);
                        return;
                  }
               case 2:
               case 3:
               case 4:
               case 5:
               case 6:
               case 7:
               case 8:
               case 16:
               case 17:
                  this.push(4194305);
                  return;
            }

            this.push(4194308);
            this.push(4194304);
            return;
         }

         this.push(4194306);
         return;
      }

      this.push(4194307);
      this.push(4194304);
   }

   final int getInputStackSize() {
      return this.inputStack.length;
   }

   final boolean merge(SymbolTable var1, Frame var2, int var3) {
      int var9 = this.inputLocals.length;
      int var8 = this.inputStack.length;
      int[] var13 = var2.inputLocals;
      byte var7 = 0;
      boolean var12 = true;
      boolean var11 = true;
      boolean var10;
      if (var13 == null) {
         var2.inputLocals = new int[var9];
         var10 = true;
      } else {
         var10 = false;
      }

      int var4;
      int var5;
      int var6;
      for(var5 = 0; var5 < var9; ++var5) {
         var13 = this.outputLocals;
         if (var13 != null && var5 < var13.length) {
            var4 = var13[var5];
            if (var4 == 0) {
               var4 = this.inputLocals[var5];
            } else {
               var4 = this.getConcreteOutputType(var4, var8);
            }
         } else {
            var4 = this.inputLocals[var5];
         }

         var6 = var4;
         if (this.initializations != null) {
            var6 = this.getInitializedType(var1, var4);
         }

         var10 |= merge(var1, var6, var2.inputLocals, var5);
      }

      if (var3 <= 0) {
         var6 = this.inputStack.length + this.outputStackStart;
         if (var2.inputStack == null) {
            var2.inputStack = new int[this.outputStackTop + var6];
            var10 = var12;
         }

         var3 = 0;

         while(true) {
            var4 = var7;
            var11 = var10;
            if (var3 >= var6) {
               while(var4 < this.outputStackTop) {
                  var5 = this.getConcreteOutputType(this.outputStack[var4], var8);
                  var3 = var5;
                  if (this.initializations != null) {
                     var3 = this.getInitializedType(var1, var5);
                  }

                  var11 |= merge(var1, var3, var2.inputStack, var6 + var4);
                  ++var4;
               }

               return var11;
            }

            var5 = this.inputStack[var3];
            var4 = var5;
            if (this.initializations != null) {
               var4 = this.getInitializedType(var1, var5);
            }

            var10 |= merge(var1, var4, var2.inputStack, var3);
            ++var3;
         }
      } else {
         for(var4 = 0; var4 < var9; ++var4) {
            var10 |= merge(var1, this.inputLocals[var4], var2.inputLocals, var4);
         }

         if (var2.inputStack == null) {
            var2.inputStack = new int[1];
            var10 = var11;
         }

         return merge(var1, var3, var2.inputStack, 0) | var10;
      }
   }

   final void setInputFrameFromApiFormat(SymbolTable var1, int var2, Object[] var3, int var4, Object[] var5) {
      int var7 = 0;
      int var6 = 0;

      while(true) {
         int var8 = var6;
         if (var7 >= var2) {
            while(true) {
               int[] var10 = this.inputLocals;
               if (var8 >= var10.length) {
                  var2 = 0;

                  for(var6 = 0; var2 < var4; var6 = var7) {
                     label42: {
                        if (var5[var2] != Opcodes.LONG) {
                           var7 = var6;
                           if (var5[var2] != Opcodes.DOUBLE) {
                              break label42;
                           }
                        }

                        var7 = var6 + 1;
                     }

                     ++var2;
                  }

                  this.inputStack = new int[var6 + var4];
                  var6 = 0;

                  for(var2 = 0; var6 < var4; ++var6) {
                     var10 = this.inputStack;
                     var7 = var2 + 1;
                     var10[var2] = getAbstractTypeFromApiFormat(var1, var5[var6]);
                     if (var5[var6] != Opcodes.LONG && var5[var6] != Opcodes.DOUBLE) {
                        var2 = var7;
                     } else {
                        this.inputStack[var7] = 4194304;
                        var2 = var7 + 1;
                     }
                  }

                  this.outputStackTop = 0;
                  this.initializationCount = 0;
                  return;
               }

               var10[var8] = 4194304;
               ++var8;
            }
         }

         int[] var9 = this.inputLocals;
         var8 = var6 + 1;
         var9[var6] = getAbstractTypeFromApiFormat(var1, var3[var7]);
         if (var3[var7] != Opcodes.LONG && var3[var7] != Opcodes.DOUBLE) {
            var6 = var8;
         } else {
            this.inputLocals[var8] = 4194304;
            var6 = var8 + 1;
         }

         ++var7;
      }
   }

   final void setInputFrameFromDescriptor(SymbolTable var1, int var2, String var3, int var4) {
      int[] var9 = new int[var4];
      this.inputLocals = var9;
      this.inputStack = new int[0];
      int var5 = 1;
      if ((var2 & 8) == 0) {
         if ((var2 & 262144) == 0) {
            var9[0] = 8388608 | var1.addType(var1.getClassName());
            var2 = var5;
         } else {
            var9[0] = 4194310;
            var2 = var5;
         }
      } else {
         var2 = 0;
      }

      Type[] var11 = Type.getArgumentTypes(var3);
      int var7 = var11.length;
      var5 = 0;

      while(true) {
         int var6 = var2;
         if (var5 >= var7) {
            while(var6 < var4) {
               this.inputLocals[var6] = 4194304;
               ++var6;
            }

            return;
         }

         int var8 = getAbstractTypeFromDescriptor(var1, var11[var5].getDescriptor(), 0);
         int[] var10 = this.inputLocals;
         var6 = var2 + 1;
         var10[var2] = var8;
         if (var8 != 4194308 && var8 != 4194307) {
            var2 = var6;
         } else {
            var2 = var6 + 1;
            var10[var6] = 4194304;
         }

         ++var5;
      }
   }
}
