package net.bytebuddy.jar.asm;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public final class Type {
   public static final int ARRAY = 9;
   public static final int BOOLEAN = 1;
   public static final Type BOOLEAN_TYPE = new Type(1, "VZCBSIFJD", 1, 2);
   public static final int BYTE = 3;
   public static final Type BYTE_TYPE = new Type(3, "VZCBSIFJD", 3, 4);
   public static final int CHAR = 2;
   public static final Type CHAR_TYPE = new Type(2, "VZCBSIFJD", 2, 3);
   public static final int DOUBLE = 8;
   public static final Type DOUBLE_TYPE = new Type(8, "VZCBSIFJD", 8, 9);
   public static final int FLOAT = 6;
   public static final Type FLOAT_TYPE = new Type(6, "VZCBSIFJD", 6, 7);
   public static final int INT = 5;
   private static final int INTERNAL = 12;
   public static final Type INT_TYPE = new Type(5, "VZCBSIFJD", 5, 6);
   public static final int LONG = 7;
   public static final Type LONG_TYPE = new Type(7, "VZCBSIFJD", 7, 8);
   public static final int METHOD = 11;
   public static final int OBJECT = 10;
   private static final String PRIMITIVE_DESCRIPTORS = "VZCBSIFJD";
   public static final int SHORT = 4;
   public static final Type SHORT_TYPE = new Type(4, "VZCBSIFJD", 4, 5);
   public static final int VOID = 0;
   public static final Type VOID_TYPE = new Type(0, "VZCBSIFJD", 0, 1);
   private final int sort;
   private final int valueBegin;
   private final String valueBuffer;
   private final int valueEnd;

   private Type(int var1, String var2, int var3, int var4) {
      this.sort = var1;
      this.valueBuffer = var2;
      this.valueBegin = var3;
      this.valueEnd = var4;
   }

   private static void appendDescriptor(Class<?> var0, StringBuilder var1) {
      while(var0.isArray()) {
         var1.append('[');
         var0 = var0.getComponentType();
      }

      if (var0.isPrimitive()) {
         char var2;
         if (var0 == Integer.TYPE) {
            var2 = 'I';
         } else if (var0 == Void.TYPE) {
            var2 = 'V';
         } else if (var0 == Boolean.TYPE) {
            var2 = 'Z';
         } else if (var0 == Byte.TYPE) {
            var2 = 'B';
         } else if (var0 == Character.TYPE) {
            var2 = 'C';
         } else if (var0 == Short.TYPE) {
            var2 = 'S';
         } else if (var0 == Double.TYPE) {
            var2 = 'D';
         } else if (var0 == Float.TYPE) {
            var2 = 'F';
         } else {
            if (var0 != Long.TYPE) {
               throw new AssertionError();
            }

            var2 = 'J';
         }

         var1.append(var2);
      } else {
         var1.append('L');
         var1.append(getInternalName(var0));
         var1.append(';');
      }

   }

   private void appendDescriptor(StringBuilder var1) {
      int var2 = this.sort;
      if (var2 == 10) {
         var1.append(this.valueBuffer, this.valueBegin - 1, this.valueEnd + 1);
      } else if (var2 == 12) {
         var1.append('L');
         var1.append(this.valueBuffer, this.valueBegin, this.valueEnd);
         var1.append(';');
      } else {
         var1.append(this.valueBuffer, this.valueBegin, this.valueEnd);
      }

   }

   public static Type[] getArgumentTypes(String var0) {
      int var3 = 0;
      int var1 = 1;

      int var2;
      int var4;
      for(var2 = 0; var0.charAt(var1) != ')'; ++var2) {
         while(var0.charAt(var1) == '[') {
            ++var1;
         }

         var4 = var1 + 1;
         if (var0.charAt(var1) == 'L') {
            var1 = Math.max(var4, var0.indexOf(59, var4) + 1);
         } else {
            var1 = var4;
         }
      }

      Type[] var6 = new Type[var2];

      for(var1 = 1; var0.charAt(var1) != ')'; var1 = var2) {
         for(var4 = var1; var0.charAt(var4) == '['; ++var4) {
         }

         int var5 = var4 + 1;
         var2 = var5;
         if (var0.charAt(var4) == 'L') {
            var2 = Math.max(var5, var0.indexOf(59, var5) + 1);
         }

         var6[var3] = getTypeInternal(var0, var1, var2);
         ++var3;
      }

      return var6;
   }

   public static Type[] getArgumentTypes(Method var0) {
      Class[] var2 = var0.getParameterTypes();
      Type[] var3 = new Type[var2.length];

      for(int var1 = var2.length - 1; var1 >= 0; --var1) {
         var3[var1] = getType(var2[var1]);
      }

      return var3;
   }

   public static int getArgumentsAndReturnSizes(String var0) {
      byte var5 = 1;
      int var4 = var0.charAt(1);
      int var1 = 1;

      int var2;
      for(var2 = 1; var4 != 41; var4 = var0.charAt(var1)) {
         if (var4 != 74) {
            int var3 = var1;
            if (var4 != 68) {
               while(var0.charAt(var3) == '[') {
                  ++var3;
               }

               var4 = var3 + 1;
               var1 = var4;
               if (var0.charAt(var3) == 'L') {
                  var1 = Math.max(var4, var0.indexOf(59, var4) + 1);
               }

               ++var2;
               continue;
            }
         }

         ++var1;
         var2 += 2;
      }

      char var7 = var0.charAt(var1 + 1);
      if (var7 == 'V') {
         return var2 << 2;
      } else {
         byte var6;
         if (var7 != 'J') {
            var6 = var5;
            if (var7 != 'D') {
               return var2 << 2 | var6;
            }
         }

         var6 = 2;
         return var2 << 2 | var6;
      }
   }

   public static String getConstructorDescriptor(Constructor<?> var0) {
      StringBuilder var3 = new StringBuilder();
      var3.append('(');
      Class[] var4 = var0.getParameterTypes();
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         appendDescriptor(var4[var1], var3);
      }

      var3.append(")V");
      return var3.toString();
   }

   public static String getDescriptor(Class<?> var0) {
      StringBuilder var1 = new StringBuilder();
      appendDescriptor(var0, var1);
      return var1.toString();
   }

   public static String getInternalName(Class<?> var0) {
      return var0.getName().replace('.', '/');
   }

   public static String getMethodDescriptor(Method var0) {
      StringBuilder var4 = new StringBuilder();
      var4.append('(');
      Class[] var3 = var0.getParameterTypes();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         appendDescriptor(var3[var1], var4);
      }

      var4.append(')');
      appendDescriptor(var0.getReturnType(), var4);
      return var4.toString();
   }

   public static String getMethodDescriptor(Type var0, Type... var1) {
      StringBuilder var4 = new StringBuilder();
      var4.append('(');
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var1[var2].appendDescriptor(var4);
      }

      var4.append(')');
      var0.appendDescriptor(var4);
      return var4.toString();
   }

   public static Type getMethodType(String var0) {
      return new Type(11, var0, 0, var0.length());
   }

   public static Type getMethodType(Type var0, Type... var1) {
      return getType(getMethodDescriptor(var0, var1));
   }

   public static Type getObjectType(String var0) {
      byte var1;
      if (var0.charAt(0) == '[') {
         var1 = 9;
      } else {
         var1 = 12;
      }

      return new Type(var1, var0, 0, var0.length());
   }

   public static Type getReturnType(String var0) {
      return getTypeInternal(var0, getReturnTypeOffset(var0), var0.length());
   }

   public static Type getReturnType(Method var0) {
      return getType(var0.getReturnType());
   }

   static int getReturnTypeOffset(String var0) {
      int var1 = 1;

      while(var0.charAt(var1) != ')') {
         while(var0.charAt(var1) == '[') {
            ++var1;
         }

         int var2 = var1 + 1;
         if (var0.charAt(var1) == 'L') {
            var1 = Math.max(var2, var0.indexOf(59, var2) + 1);
         } else {
            var1 = var2;
         }
      }

      return var1 + 1;
   }

   public static Type getType(Class<?> var0) {
      if (var0.isPrimitive()) {
         if (var0 == Integer.TYPE) {
            return INT_TYPE;
         } else if (var0 == Void.TYPE) {
            return VOID_TYPE;
         } else if (var0 == Boolean.TYPE) {
            return BOOLEAN_TYPE;
         } else if (var0 == Byte.TYPE) {
            return BYTE_TYPE;
         } else if (var0 == Character.TYPE) {
            return CHAR_TYPE;
         } else if (var0 == Short.TYPE) {
            return SHORT_TYPE;
         } else if (var0 == Double.TYPE) {
            return DOUBLE_TYPE;
         } else if (var0 == Float.TYPE) {
            return FLOAT_TYPE;
         } else if (var0 == Long.TYPE) {
            return LONG_TYPE;
         } else {
            throw new AssertionError();
         }
      } else {
         return getType(getDescriptor(var0));
      }
   }

   public static Type getType(String var0) {
      return getTypeInternal(var0, 0, var0.length());
   }

   public static Type getType(Constructor<?> var0) {
      return getType(getConstructorDescriptor(var0));
   }

   public static Type getType(Method var0) {
      return getType(getMethodDescriptor(var0));
   }

   private static Type getTypeInternal(String var0, int var1, int var2) {
      char var3 = var0.charAt(var1);
      if (var3 != '(') {
         if (var3 != 'F') {
            if (var3 != 'L') {
               if (var3 != 'S') {
                  if (var3 != 'V') {
                     if (var3 != 'I') {
                        if (var3 != 'J') {
                           if (var3 != 'Z') {
                              if (var3 != '[') {
                                 switch (var3) {
                                    case 'B':
                                       return BYTE_TYPE;
                                    case 'C':
                                       return CHAR_TYPE;
                                    case 'D':
                                       return DOUBLE_TYPE;
                                    default:
                                       StringBuilder var4 = new StringBuilder();
                                       var4.append("Invalid descriptor: ");
                                       var4.append(var0);
                                       throw new IllegalArgumentException(var4.toString());
                                 }
                              } else {
                                 return new Type(9, var0, var1, var2);
                              }
                           } else {
                              return BOOLEAN_TYPE;
                           }
                        } else {
                           return LONG_TYPE;
                        }
                     } else {
                        return INT_TYPE;
                     }
                  } else {
                     return VOID_TYPE;
                  }
               } else {
                  return SHORT_TYPE;
               }
            } else {
               return new Type(10, var0, var1 + 1, var2 - 1);
            }
         } else {
            return FLOAT_TYPE;
         }
      } else {
         return new Type(11, var0, var1, var2);
      }
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Type)) {
         return false;
      } else {
         Type var7 = (Type)var1;
         int var4 = this.sort;
         int var3 = 10;
         int var2 = var4;
         if (var4 == 12) {
            var2 = 10;
         }

         var4 = var7.sort;
         if (var4 != 12) {
            var3 = var4;
         }

         if (var2 != var3) {
            return false;
         } else {
            var4 = this.valueBegin;
            int var6 = this.valueEnd;
            int var5 = var7.valueBegin;
            var2 = var4;
            var3 = var5;
            if (var6 - var4 != var7.valueEnd - var5) {
               return false;
            } else {
               while(var2 < var6) {
                  if (this.valueBuffer.charAt(var2) != var7.valueBuffer.charAt(var3)) {
                     return false;
                  }

                  ++var2;
                  ++var3;
               }

               return true;
            }
         }
      }
   }

   public Type[] getArgumentTypes() {
      return getArgumentTypes(this.getDescriptor());
   }

   public int getArgumentsAndReturnSizes() {
      return getArgumentsAndReturnSizes(this.getDescriptor());
   }

   public String getClassName() {
      switch (this.sort) {
         case 0:
            return "void";
         case 1:
            return "boolean";
         case 2:
            return "char";
         case 3:
            return "byte";
         case 4:
            return "short";
         case 5:
            return "int";
         case 6:
            return "float";
         case 7:
            return "long";
         case 8:
            return "double";
         case 9:
            StringBuilder var2 = new StringBuilder(this.getElementType().getClassName());

            for(int var1 = this.getDimensions(); var1 > 0; --var1) {
               var2.append("[]");
            }

            return var2.toString();
         case 10:
         case 12:
            return this.valueBuffer.substring(this.valueBegin, this.valueEnd).replace('/', '.');
         case 11:
         default:
            throw new AssertionError();
      }
   }

   public String getDescriptor() {
      int var1 = this.sort;
      if (var1 == 10) {
         return this.valueBuffer.substring(this.valueBegin - 1, this.valueEnd + 1);
      } else if (var1 == 12) {
         StringBuilder var2 = new StringBuilder();
         var2.append('L');
         var2.append(this.valueBuffer.substring(this.valueBegin, this.valueEnd));
         var2.append(';');
         return var2.toString();
      } else {
         return this.valueBuffer.substring(this.valueBegin, this.valueEnd);
      }
   }

   public int getDimensions() {
      int var1;
      for(var1 = 1; this.valueBuffer.charAt(this.valueBegin + var1) == '['; ++var1) {
      }

      return var1;
   }

   public Type getElementType() {
      int var1 = this.getDimensions();
      return getTypeInternal(this.valueBuffer, this.valueBegin + var1, this.valueEnd);
   }

   public String getInternalName() {
      return this.valueBuffer.substring(this.valueBegin, this.valueEnd);
   }

   public int getOpcode(int var1) {
      int var2;
      if (var1 != 46 && var1 != 79) {
         var2 = var1;
         switch (this.sort) {
            case 0:
               if (var1 == 172) {
                  return 177;
               }

               throw new UnsupportedOperationException();
            case 6:
               var2 = var1 + 2;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
               return var2;
            case 7:
               return var1 + 1;
            case 8:
               return var1 + 3;
            case 9:
            case 10:
            case 12:
               if (var1 != 21 && var1 != 54 && var1 != 172) {
                  throw new UnsupportedOperationException();
               }

               return var1 + 4;
            case 11:
               throw new UnsupportedOperationException();
            default:
               throw new AssertionError();
         }
      } else {
         var2 = var1;
         switch (this.sort) {
            case 0:
            case 11:
               throw new UnsupportedOperationException();
            case 1:
            case 3:
               return var1 + 5;
            case 2:
               return var1 + 6;
            case 4:
               return var1 + 7;
            case 6:
               var2 = var1 + 2;
            case 5:
               return var2;
            case 7:
               return var1 + 1;
            case 8:
               return var1 + 3;
            case 9:
            case 10:
            case 12:
               return var1 + 4;
            default:
               throw new AssertionError();
         }
      }
   }

   public Type getReturnType() {
      return getReturnType(this.getDescriptor());
   }

   public int getSize() {
      switch (this.sort) {
         case 0:
            return 0;
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 9:
         case 10:
         case 12:
            return 1;
         case 7:
         case 8:
            return 2;
         case 11:
         default:
            throw new AssertionError();
      }
   }

   public int getSort() {
      int var2 = this.sort;
      int var1 = var2;
      if (var2 == 12) {
         var1 = 10;
      }

      return var1;
   }

   public int hashCode() {
      int var3 = this.sort;
      int var1;
      if (var3 == 12) {
         var1 = 10;
      } else {
         var1 = var3;
      }

      var1 *= 13;
      int var2 = var1;
      if (var3 >= 9) {
         var3 = this.valueBegin;
         int var4 = this.valueEnd;

         while(true) {
            var2 = var1;
            if (var3 >= var4) {
               break;
            }

            var1 = (var1 + this.valueBuffer.charAt(var3)) * 17;
            ++var3;
         }
      }

      return var2;
   }

   public String toString() {
      return this.getDescriptor();
   }
}
