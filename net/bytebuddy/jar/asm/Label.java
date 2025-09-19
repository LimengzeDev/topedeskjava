package net.bytebuddy.jar.asm;

public class Label {
   static final Label EMPTY_LIST = new Label();
   static final int FLAG_DEBUG_ONLY = 1;
   static final int FLAG_JUMP_TARGET = 2;
   static final int FLAG_LINE_NUMBER = 128;
   static final int FLAG_REACHABLE = 8;
   static final int FLAG_RESOLVED = 4;
   static final int FLAG_SUBROUTINE_CALLER = 16;
   static final int FLAG_SUBROUTINE_END = 64;
   static final int FLAG_SUBROUTINE_START = 32;
   static final int FORWARD_REFERENCES_CAPACITY_INCREMENT = 6;
   static final int FORWARD_REFERENCE_HANDLE_MASK = 268435455;
   static final int FORWARD_REFERENCE_TYPE_MASK = -268435456;
   static final int FORWARD_REFERENCE_TYPE_SHORT = 268435456;
   static final int FORWARD_REFERENCE_TYPE_WIDE = 536870912;
   static final int LINE_NUMBERS_CAPACITY_INCREMENT = 4;
   int bytecodeOffset;
   short flags;
   private int[] forwardReferences;
   Frame frame;
   public Object info;
   short inputStackSize;
   private short lineNumber;
   Label nextBasicBlock;
   Label nextListElement;
   private int[] otherLineNumbers;
   Edge outgoingEdges;
   short outputStackMax;
   short outputStackSize;
   short subroutineId;

   private void addForwardReference(int var1, int var2, int var3) {
      if (this.forwardReferences == null) {
         this.forwardReferences = new int[6];
      }

      int[] var5 = this.forwardReferences;
      int var4 = var5[0];
      if (var4 + 2 >= var5.length) {
         int[] var6 = new int[var5.length + 6];
         System.arraycopy(var5, 0, var6, 0, var5.length);
         this.forwardReferences = var6;
      }

      var5 = this.forwardReferences;
      ++var4;
      var5[var4] = var1;
      var1 = var4 + 1;
      var5[var1] = var2 | var3;
      var5[0] = var1;
   }

   private Label pushSuccessors(Label var1) {
      Label var4;
      for(Edge var3 = this.outgoingEdges; var3 != null; var1 = var4) {
         boolean var2;
         if ((this.flags & 16) != 0 && var3 == this.outgoingEdges.nextEdge) {
            var2 = true;
         } else {
            var2 = false;
         }

         var4 = var1;
         if (!var2) {
            var4 = var1;
            if (var3.successor.nextListElement == null) {
               var3.successor.nextListElement = var1;
               var4 = var3.successor;
            }
         }

         var3 = var3.nextEdge;
      }

      return var1;
   }

   final void accept(MethodVisitor var1, boolean var2) {
      var1.visitLabel(this);
      if (var2 && (this.flags & 128) != 0) {
         var1.visitLineNumber(this.lineNumber & '\uffff', this);
         if (this.otherLineNumbers != null) {
            int var3 = 1;

            while(true) {
               int[] var4 = this.otherLineNumbers;
               if (var3 > var4[0]) {
                  break;
               }

               var1.visitLineNumber(var4[var3], this);
               ++var3;
            }
         }
      }

   }

   final void addLineNumber(int var1) {
      int var2 = this.flags;
      if ((var2 & 128) == 0) {
         this.flags = (short)(var2 | 128);
         this.lineNumber = (short)var1;
      } else {
         if (this.otherLineNumbers == null) {
            this.otherLineNumbers = new int[4];
         }

         int[] var4 = this.otherLineNumbers;
         var2 = var4[0] + 1;
         var4[0] = var2;
         if (var2 >= var4.length) {
            int[] var3 = new int[var4.length + 4];
            System.arraycopy(var4, 0, var3, 0, var4.length);
            this.otherLineNumbers = var3;
         }

         this.otherLineNumbers[var2] = var1;
      }

   }

   final void addSubroutineRetSuccessors(Label var1) {
      Label var3 = EMPTY_LIST;
      this.nextListElement = var3;
      Label var2 = this;

      while(true) {
         Label var4 = var3;
         if (var2 == EMPTY_LIST) {
            while(var4 != EMPTY_LIST) {
               var1 = var4.nextListElement;
               var4.nextListElement = null;
               var4 = var1;
            }

            return;
         }

         var4 = var2.nextListElement;
         var2.nextListElement = var3;
         if ((var2.flags & 64) != 0 && var2.subroutineId != var1.subroutineId) {
            var2.outgoingEdges = new Edge(var2.outputStackSize, var1.outgoingEdges.successor, var2.outgoingEdges);
         }

         var4 = var2.pushSuccessors(var4);
         var3 = var2;
         var2 = var4;
      }
   }

   final Label getCanonicalInstance() {
      Frame var1 = this.frame;
      Label var2;
      if (var1 == null) {
         var2 = this;
      } else {
         var2 = var1.owner;
      }

      return var2;
   }

   public int getOffset() {
      if ((this.flags & 4) != 0) {
         return this.bytecodeOffset;
      } else {
         throw new IllegalStateException("Label offset position has not been resolved yet");
      }
   }

   final void markSubroutine(short var1) {
      this.nextListElement = EMPTY_LIST;
      Label var2 = this;

      while(var2 != EMPTY_LIST) {
         Label var3 = var2.nextListElement;
         var2.nextListElement = null;
         if (var2.subroutineId == 0) {
            var2.subroutineId = var1;
            var2 = var2.pushSuccessors(var3);
         } else {
            var2 = var3;
         }
      }

   }

   final void put(ByteVector var1, int var2, boolean var3) {
      if ((this.flags & 4) == 0) {
         if (var3) {
            this.addForwardReference(var2, 536870912, var1.length);
            var1.putInt(-1);
         } else {
            this.addForwardReference(var2, 268435456, var1.length);
            var1.putShort(-1);
         }
      } else if (var3) {
         var1.putInt(this.bytecodeOffset - var2);
      } else {
         var1.putShort(this.bytecodeOffset - var2);
      }

   }

   final boolean resolve(byte[] var1, int var2) {
      this.flags = (short)(this.flags | 4);
      this.bytecodeOffset = var2;
      int[] var9 = this.forwardReferences;
      boolean var8 = false;
      if (var9 == null) {
         return false;
      } else {
         for(int var3 = var9[0]; var3 > 0; var3 -= 2) {
            var9 = this.forwardReferences;
            int var6 = var9[var3 - 1];
            int var7 = var9[var3];
            int var4 = var2 - var6;
            int var5 = 268435455 & var7;
            if ((var7 & -268435456) != 268435456) {
               var6 = var5 + 1;
               var1[var5] = (byte)(var4 >>> 24);
               var5 = var6 + 1;
               var1[var6] = (byte)(var4 >>> 16);
               var1[var5] = (byte)(var4 >>> 8);
               var1[var5 + 1] = (byte)var4;
            } else {
               if (var4 < -32768 || var4 > 32767) {
                  var7 = var1[var6] & 255;
                  if (var7 < 198) {
                     var1[var6] = (byte)(var7 + 49);
                  } else {
                     var1[var6] = (byte)(var7 + 20);
                  }

                  var8 = true;
               }

               var1[var5] = (byte)(var4 >>> 8);
               var1[var5 + 1] = (byte)var4;
            }
         }

         return var8;
      }
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("L");
      var1.append(System.identityHashCode(this));
      return var1.toString();
   }
}
