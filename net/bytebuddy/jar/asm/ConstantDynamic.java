package net.bytebuddy.jar.asm;

import java.util.Arrays;

public final class ConstantDynamic {
   private final Handle bootstrapMethod;
   private final Object[] bootstrapMethodArguments;
   private final String descriptor;
   private final String name;

   public ConstantDynamic(String var1, String var2, Handle var3, Object... var4) {
      this.name = var1;
      this.descriptor = var2;
      this.bootstrapMethod = var3;
      this.bootstrapMethodArguments = var4;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ConstantDynamic)) {
         return false;
      } else {
         ConstantDynamic var3 = (ConstantDynamic)var1;
         if (!this.name.equals(var3.name) || !this.descriptor.equals(var3.descriptor) || !this.bootstrapMethod.equals(var3.bootstrapMethod) || !Arrays.equals(this.bootstrapMethodArguments, var3.bootstrapMethodArguments)) {
            var2 = false;
         }

         return var2;
      }
   }

   public Handle getBootstrapMethod() {
      return this.bootstrapMethod;
   }

   public Object getBootstrapMethodArgument(int var1) {
      return this.bootstrapMethodArguments[var1];
   }

   public int getBootstrapMethodArgumentCount() {
      return this.bootstrapMethodArguments.length;
   }

   Object[] getBootstrapMethodArgumentsUnsafe() {
      return this.bootstrapMethodArguments;
   }

   public String getDescriptor() {
      return this.descriptor;
   }

   public String getName() {
      return this.name;
   }

   public int getSize() {
      char var1 = this.descriptor.charAt(0);
      byte var2;
      if (var1 != 'J' && var1 != 'D') {
         var2 = 1;
      } else {
         var2 = 2;
      }

      return var2;
   }

   public int hashCode() {
      return this.name.hashCode() ^ Integer.rotateLeft(this.descriptor.hashCode(), 8) ^ Integer.rotateLeft(this.bootstrapMethod.hashCode(), 16) ^ Integer.rotateLeft(Arrays.hashCode(this.bootstrapMethodArguments), 24);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.name);
      var1.append(" : ");
      var1.append(this.descriptor);
      var1.append(' ');
      var1.append(this.bootstrapMethod);
      var1.append(' ');
      var1.append(Arrays.toString(this.bootstrapMethodArguments));
      return var1.toString();
   }
}
