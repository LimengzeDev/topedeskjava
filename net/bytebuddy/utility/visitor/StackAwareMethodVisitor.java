package net.bytebuddy.utility.visitor;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.jar.asm.Handle;
import net.bytebuddy.jar.asm.Label;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.Opcodes;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.OpenedClassReader;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.privilege.GetSystemPropertyAction;

public class StackAwareMethodVisitor extends MethodVisitor {
   private static final boolean ACCESS_CONTROLLER;
   private static final int[] SIZE_CHANGE;
   public static final boolean UNADJUSTED;
   public static final String UNADJUSTED_PROPERTY = "net.bytebuddy.unadjusted";
   private List<StackSize> current = new ArrayList();
   private int freeIndex;
   private final Map<Label, List<StackSize>> sizes = new HashMap();

   static {
      int var0 = 0;

      try {
         Class.forName("java.security.AccessController", false, (ClassLoader)null);
         ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
      } catch (ClassNotFoundException var4) {
         ACCESS_CONTROLLER = false;
      } catch (SecurityException var5) {
         ACCESS_CONTROLLER = true;
      }

      boolean var1;
      try {
         GetSystemPropertyAction var2 = new GetSystemPropertyAction("net.bytebuddy.unadjusted");
         var1 = Boolean.parseBoolean((String)doPrivileged(var2));
      } catch (Exception var3) {
         var1 = false;
      }

      UNADJUSTED = var1;
      SIZE_CHANGE = new int[202];

      while(true) {
         int[] var6 = SIZE_CHANGE;
         if (var0 >= var6.length) {
            return;
         }

         var6[var0] = "EFFFFFFFFGGFFFGGFFFEEFGFGFEEEEEEEEEEEEEEEEEEEEDEDEDDDDDCDCDEEEEEEEEEEEEEEEEEEEEBABABBBBDCFFFGGGEDCDCDCDCDCDCDCDCDCDCEEEEDDDDDDDCDCDCEFEFDDEEFFDEDEEEBDDBBDDDDDDCCCCCCCCEEEDDDCDCDEEEEEEEEEEFEEEEEEDDEEDDEE".charAt(var0) - 69;
         ++var0;
      }
   }

   protected StackAwareMethodVisitor(MethodVisitor var1, MethodDescription var2) {
      super(OpenedClassReader.ASM_API, var1);
      this.freeIndex = var2.getStackSize();
   }

   private void adjustStack(int var1) {
      this.adjustStack(var1, 0);
   }

   private void adjustStack(int var1, int var2) {
      StringBuilder var5;
      if (var1 > 2) {
         var5 = new StringBuilder();
         var5.append("Cannot push multiple values onto the operand stack: ");
         var5.append(var1);
         throw new IllegalStateException(var5.toString());
      } else {
         List var4;
         if (var1 > 0) {
            int var3;
            for(var3 = this.current.size(); var2 > 0 && var3 > 0; var2 -= ((StackSize)var4.get(var3)).getSize()) {
               var4 = this.current;
               --var3;
            }

            if (var2 < 0) {
               var5 = new StringBuilder();
               var5.append("Unexpected offset underflow: ");
               var5.append(var2);
               throw new IllegalStateException(var5.toString());
            }

            this.current.add(var3, StackSize.of(var1));
         } else {
            if (var2 != 0) {
               var5 = new StringBuilder();
               var5.append("Cannot specify non-zero offset ");
               var5.append(var2);
               var5.append(" for non-incrementing value: ");
               var5.append(var1);
               throw new IllegalStateException(var5.toString());
            }

            while(var1 < 0) {
               if (this.current.isEmpty()) {
                  return;
               }

               var4 = this.current;
               var1 += ((StackSize)var4.remove(var4.size() - 1)).getSize();
            }

            if (var1 == 1) {
               this.current.add(StackSize.SINGLE);
            } else if (var1 != 0) {
               var5 = new StringBuilder();
               var5.append("Unexpected remainder on the operand stack: ");
               var5.append(var1);
               throw new IllegalStateException(var5.toString());
            }
         }

      }
   }

   private void doDrain(List<StackSize> var1) {
      ListIterator var3 = var1.listIterator(var1.size());

      while(var3.hasPrevious()) {
         StackSize var4 = (StackSize)var3.previous();
         int var2 = null.$SwitchMap$net$bytebuddy$implementation$bytecode$StackSize[var4.ordinal()];
         if (var2 != 1) {
            if (var2 != 2) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Unexpected stack size: ");
               var5.append(var4);
               throw new IllegalStateException(var5.toString());
            }

            super.visitInsn(88);
         } else {
            super.visitInsn(87);
         }
      }

   }

   @AccessControllerPlugin.Enhance
   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
   }

   public static MethodVisitor of(MethodVisitor var0, MethodDescription var1) {
      if (!UNADJUSTED) {
         var0 = new StackAwareMethodVisitor((MethodVisitor)var0, var1);
      }

      return (MethodVisitor)var0;
   }

   public int drainStack(int var1, int var2, StackSize var3) {
      if (this.current.isEmpty()) {
         return 0;
      } else {
         List var5 = this.current;
         int var4 = ((StackSize)var5.get(var5.size() - 1)).getSize() - var3.getSize();
         if (this.current.size() == 1 && var4 == 0) {
            return 0;
         } else {
            super.visitVarInsn(var1, this.freeIndex);
            if (var4 == 1) {
               super.visitInsn(87);
            } else if (var4 != 0) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Unexpected remainder on the operand stack: ");
               var6.append(var4);
               throw new IllegalStateException(var6.toString());
            }

            var5 = this.current;
            this.doDrain(var5.subList(0, var5.size() - 1));
            super.visitVarInsn(var2, this.freeIndex);
            return this.freeIndex + var3.getSize();
         }
      }
   }

   public void drainStack() {
      this.doDrain(this.current);
   }

   public void register(Label var1, List<StackSize> var2) {
      this.sizes.put(var1, var2);
   }

   public void visitFieldInsn(int var1, String var2, String var3, String var4) {
      int var5 = Type.getType(var4).getSize();
      switch (var1) {
         case 178:
            this.adjustStack(var5);
            break;
         case 179:
            this.adjustStack(-var5);
            break;
         case 180:
            this.adjustStack(-1);
            this.adjustStack(var5);
            break;
         case 181:
            this.adjustStack(-var5 - 1);
            break;
         default:
            StringBuilder var6 = new StringBuilder();
            var6.append("Unexpected opcode: ");
            var6.append(var1);
            throw new IllegalStateException(var6.toString());
      }

      super.visitFieldInsn(var1, var2, var3, var4);
   }

   public void visitFrame(int var1, int var2, @MaybeNull Object[] var3, int var4, @MaybeNull Object[] var5) {
      int var6 = 0;
      if (var1 != -1 && var1 != 0) {
         if (var1 != 1 && var1 != 2 && var1 != 3) {
            if (var1 != 4) {
               StringBuilder var7 = new StringBuilder();
               var7.append("Unknown frame type: ");
               var7.append(var1);
               throw new IllegalStateException(var7.toString());
            }

            this.current.clear();
            if (var5[0] != Opcodes.LONG && var5[0] != Opcodes.DOUBLE) {
               this.current.add(StackSize.SINGLE);
            } else {
               this.current.add(StackSize.DOUBLE);
            }
         } else {
            this.current.clear();
         }
      } else {
         this.current.clear();

         for(; var6 < var4; ++var6) {
            if (var5[var6] != Opcodes.LONG && var5[var6] != Opcodes.DOUBLE) {
               this.current.add(StackSize.SINGLE);
            } else {
               this.current.add(StackSize.DOUBLE);
            }
         }
      }

      super.visitFrame(var1, var2, var3, var4, var5);
   }

   public void visitInsn(int var1) {
      if (var1 != 47 && var1 != 49) {
         label58: {
            label57: {
               label66: {
                  if (var1 != 133) {
                     label65: {
                        if (var1 == 144) {
                           break label66;
                        }

                        if (var1 == 191) {
                           break label57;
                        }

                        int[] var2;
                        label53: {
                           if (var1 != 90) {
                              if (var1 == 91) {
                                 break label53;
                              }

                              if (var1 != 93) {
                                 if (var1 != 94) {
                                    switch (var1) {
                                       case 135:
                                          break label65;
                                       case 136:
                                       case 137:
                                          break label66;
                                       default:
                                          switch (var1) {
                                             case 140:
                                             case 141:
                                                break label65;
                                             case 142:
                                                break label66;
                                             default:
                                                switch (var1) {
                                                   case 172:
                                                   case 173:
                                                   case 174:
                                                   case 175:
                                                   case 176:
                                                   case 177:
                                                      break label57;
                                                   default:
                                                      this.adjustStack(SIZE_CHANGE[var1]);
                                                      break label58;
                                                }
                                          }
                                    }
                                 }
                                 break label53;
                              }
                           }

                           var2 = SIZE_CHANGE;
                           this.adjustStack(var2[var1], var2[var1] + 1);
                           break label58;
                        }

                        var2 = SIZE_CHANGE;
                        this.adjustStack(var2[var1], var2[var1] + 2);
                        break label58;
                     }
                  }

                  this.adjustStack(-1);
                  this.adjustStack(2);
                  break label58;
               }

               this.adjustStack(-2);
               this.adjustStack(1);
               break label58;
            }

            this.current.clear();
         }
      } else {
         this.adjustStack(-2);
         this.adjustStack(2);
      }

      super.visitInsn(var1);
   }

   public void visitIntInsn(int var1, int var2) {
      this.adjustStack(SIZE_CHANGE[var1]);
      super.visitIntInsn(var1, var2);
   }

   public void visitInvokeDynamicInsn(String var1, String var2, Handle var3, Object... var4) {
      int var5 = Type.getArgumentsAndReturnSizes(var2);
      this.adjustStack(-(var5 >> 2) + 1);
      this.adjustStack(var5 & 3);
      super.visitInvokeDynamicInsn(var1, var2, var3, var4);
   }

   public void visitJumpInsn(int var1, Label var2) {
      this.adjustStack(SIZE_CHANGE[var1]);
      Map var4 = this.sizes;
      List var3;
      if (var1 == 168) {
         var3 = CompoundList.of((List)this.current, (Object)StackSize.SINGLE);
      } else {
         var3 = this.current;
      }

      var4.put(var2, new ArrayList(var3));
      if (var1 == 167) {
         this.current.clear();
      }

      super.visitJumpInsn(var1, var2);
   }

   public void visitLabel(Label var1) {
      List var2 = (List)this.sizes.get(var1);
      if (var2 != null) {
         this.current = new ArrayList(var2);
      }

      super.visitLabel(var1);
   }

   public void visitLdcInsn(Object var1) {
      byte var2;
      if (!(var1 instanceof Long) && !(var1 instanceof Double)) {
         var2 = 1;
      } else {
         var2 = 2;
      }

      this.adjustStack(var2);
      super.visitLdcInsn(var1);
   }

   public void visitLineNumber(int var1, Label var2) {
      super.visitLineNumber(var1, var2);
   }

   public void visitLookupSwitchInsn(Label var1, int[] var2, Label[] var3) {
      this.adjustStack(-1);
      ArrayList var7 = new ArrayList(this.current);
      this.sizes.put(var1, var7);
      int var5 = var3.length;

      for(int var4 = 0; var4 < var5; ++var4) {
         Label var6 = var3[var4];
         this.sizes.put(var6, var7);
      }

      super.visitLookupSwitchInsn(var1, var2, var3);
   }

   public void visitMethodInsn(int var1, String var2, String var3, String var4, boolean var5) {
      int var8 = Type.getArgumentsAndReturnSizes(var4);
      int var7 = -(var8 >> 2);
      byte var6;
      if (var1 == 184) {
         var6 = 1;
      } else {
         var6 = 0;
      }

      this.adjustStack(var7 + var6);
      this.adjustStack(var8 & 3);
      super.visitMethodInsn(var1, var2, var3, var4, var5);
   }

   public void visitMultiANewArrayInsn(String var1, int var2) {
      this.adjustStack(1 - var2);
      super.visitMultiANewArrayInsn(var1, var2);
   }

   public void visitTableSwitchInsn(int var1, int var2, Label var3, Label... var4) {
      this.adjustStack(-1);
      ArrayList var8 = new ArrayList(this.current);
      this.sizes.put(var3, var8);
      int var6 = var4.length;

      for(int var5 = 0; var5 < var6; ++var5) {
         Label var7 = var4[var5];
         this.sizes.put(var7, var8);
      }

      super.visitTableSwitchInsn(var1, var2, var3, var4);
   }

   public void visitTryCatchBlock(Label var1, Label var2, Label var3, @MaybeNull String var4) {
      this.sizes.put(var3, Collections.singletonList(StackSize.SINGLE));
      super.visitTryCatchBlock(var1, var2, var3, var4);
   }

   public void visitTypeInsn(int var1, String var2) {
      this.adjustStack(SIZE_CHANGE[var1]);
      super.visitTypeInsn(var1, var2);
   }

   public void visitVarInsn(int var1, int var2) {
      if (var1 != 169) {
         switch (var1) {
            case 54:
            case 56:
            case 58:
               this.freeIndex = Math.max(this.freeIndex, var2 + 1);
               break;
            case 55:
            case 57:
               this.freeIndex = Math.max(this.freeIndex, var2 + 2);
         }
      } else {
         this.current.clear();
      }

      this.adjustStack(SIZE_CHANGE[var1]);
      super.visitVarInsn(var1, var2);
   }
}
