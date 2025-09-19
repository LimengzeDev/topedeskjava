package net.bytebuddy.implementation.bytecode;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import net.bytebuddy.description.type.TypeDefinition;

public enum StackSize {
   private static final StackSize[] $VALUES;
   DOUBLE,
   SINGLE,
   ZERO;

   private final int size;

   static {
      StackSize var2 = new StackSize("ZERO", 0, 0);
      ZERO = var2;
      StackSize var1 = new StackSize("SINGLE", 1, 1);
      SINGLE = var1;
      StackSize var0 = new StackSize("DOUBLE", 2, 2);
      DOUBLE = var0;
      $VALUES = new StackSize[]{var2, var1, var0};
   }

   private StackSize(int var3) {
      this.size = var3;
   }

   public static int of(Collection<? extends TypeDefinition> var0) {
      Iterator var2 = var0.iterator();

      int var1;
      for(var1 = 0; var2.hasNext(); var1 += ((TypeDefinition)var2.next()).getStackSize().getSize()) {
      }

      return var1;
   }

   public static int of(TypeDefinition... var0) {
      return of((Collection)Arrays.asList(var0));
   }

   public static StackSize of(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 == 2) {
               return DOUBLE;
            } else {
               StringBuilder var1 = new StringBuilder();
               var1.append("Unexpected stack size value: ");
               var1.append(var0);
               throw new IllegalArgumentException(var1.toString());
            }
         } else {
            return SINGLE;
         }
      } else {
         return ZERO;
      }
   }

   public static StackSize of(Class<?> var0) {
      if (var0 == Void.TYPE) {
         return ZERO;
      } else {
         return var0 != Double.TYPE && var0 != Long.TYPE ? SINGLE : DOUBLE;
      }
   }

   public int getSize() {
      return this.size;
   }

   public StackSize maximum(StackSize var1) {
      int var2 = null.$SwitchMap$net$bytebuddy$implementation$bytecode$StackSize[this.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 == 3) {
               return var1;
            } else {
               throw new AssertionError();
            }
         } else {
            var2 = null.$SwitchMap$net$bytebuddy$implementation$bytecode$StackSize[var1.ordinal()];
            if (var2 != 1) {
               if (var2 != 2 && var2 != 3) {
                  throw new AssertionError();
               } else {
                  return this;
               }
            } else {
               return var1;
            }
         }
      } else {
         return this;
      }
   }

   public StackManipulation.Size toDecreasingSize() {
      return new StackManipulation.Size(this.getSize() * -1, 0);
   }

   public StackManipulation.Size toIncreasingSize() {
      return new StackManipulation.Size(this.getSize(), this.getSize());
   }
}
