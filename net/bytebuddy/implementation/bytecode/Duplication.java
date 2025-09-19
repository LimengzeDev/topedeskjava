package net.bytebuddy.implementation.bytecode;

import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum Duplication implements StackManipulation {
   private static final Duplication[] $VALUES;
   DOUBLE,
   SINGLE,
   ZERO;

   private final int opcode;
   protected final StackManipulation.Size size;

   static {
      Duplication var0 = new Duplication("ZERO", 0, StackSize.ZERO, 0) {
         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            return this.size;
         }

         public StackManipulation flipOver(TypeDefinition var1) {
            throw new IllegalStateException("Cannot flip zero value");
         }
      };
      ZERO = var0;
      Duplication var2 = new Duplication("SINGLE", 1, StackSize.SINGLE, 89) {
         public StackManipulation flipOver(TypeDefinition var1) {
            int var2 = null.$SwitchMap$net$bytebuddy$implementation$bytecode$StackSize[var1.getStackSize().ordinal()];
            if (var2 != 1) {
               if (var2 == 2) {
                  return Duplication.WithFlip.SINGLE_DOUBLE;
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Cannot flip: ");
                  var3.append(var1);
                  throw new IllegalArgumentException(var3.toString());
               }
            } else {
               return Duplication.WithFlip.SINGLE_SINGLE;
            }
         }
      };
      SINGLE = var2;
      Duplication var1 = new Duplication("DOUBLE", 2, StackSize.DOUBLE, 92) {
         public StackManipulation flipOver(TypeDefinition var1) {
            int var2 = null.$SwitchMap$net$bytebuddy$implementation$bytecode$StackSize[var1.getStackSize().ordinal()];
            if (var2 != 1) {
               if (var2 == 2) {
                  return Duplication.WithFlip.DOUBLE_DOUBLE;
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Cannot flip: ");
                  var3.append(var1);
                  throw new IllegalArgumentException(var3.toString());
               }
            } else {
               return Duplication.WithFlip.DOUBLE_SINGLE;
            }
         }
      };
      DOUBLE = var1;
      $VALUES = new Duplication[]{var0, var2, var1};
   }

   private Duplication(StackSize var3, int var4) {
      this.size = var3.toIncreasingSize();
      this.opcode = var4;
   }

   // $FF: synthetic method
   Duplication(StackSize var3, int var4, Object var5) {
      this(var3, var4);
   }

   public static Duplication of(TypeDefinition var0) {
      int var1 = null.$SwitchMap$net$bytebuddy$implementation$bytecode$StackSize[var0.getStackSize().ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 == 3) {
               return ZERO;
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append("Unexpected type: ");
               var2.append(var0);
               throw new AssertionError(var2.toString());
            }
         } else {
            return DOUBLE;
         }
      } else {
         return SINGLE;
      }
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitInsn(this.opcode);
      return this.size;
   }

   public abstract StackManipulation flipOver(TypeDefinition var1);

   public boolean isValid() {
      return true;
   }

   protected static enum WithFlip implements StackManipulation {
      private static final WithFlip[] $VALUES;
      DOUBLE_DOUBLE,
      DOUBLE_SINGLE,
      SINGLE_DOUBLE,
      SINGLE_SINGLE;

      private final int opcode;
      private final StackSize stackSize;

      static {
         WithFlip var2 = new WithFlip("SINGLE_SINGLE", 0, 90, StackSize.SINGLE);
         SINGLE_SINGLE = var2;
         WithFlip var3 = new WithFlip("SINGLE_DOUBLE", 1, 91, StackSize.SINGLE);
         SINGLE_DOUBLE = var3;
         WithFlip var0 = new WithFlip("DOUBLE_SINGLE", 2, 93, StackSize.DOUBLE);
         DOUBLE_SINGLE = var0;
         WithFlip var1 = new WithFlip("DOUBLE_DOUBLE", 3, 94, StackSize.DOUBLE);
         DOUBLE_DOUBLE = var1;
         $VALUES = new WithFlip[]{var2, var3, var0, var1};
      }

      private WithFlip(int var3, StackSize var4) {
         this.opcode = var3;
         this.stackSize = var4;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitInsn(this.opcode);
         return this.stackSize.toIncreasingSize();
      }

      public boolean isValid() {
         return true;
      }
   }
}
