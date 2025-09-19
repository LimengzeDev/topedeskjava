package net.bytebuddy.implementation.bytecode.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum ArrayAccess {
   private static final ArrayAccess[] $VALUES;
   BYTE,
   CHARACTER,
   DOUBLE,
   FLOAT,
   INTEGER,
   LONG,
   REFERENCE,
   SHORT;

   private final int loadOpcode;
   private final StackSize stackSize;
   private final int storeOpcode;

   static {
      ArrayAccess var6 = new ArrayAccess("BYTE", 0, 51, 84, StackSize.SINGLE);
      BYTE = var6;
      ArrayAccess var1 = new ArrayAccess("SHORT", 1, 53, 86, StackSize.SINGLE);
      SHORT = var1;
      ArrayAccess var7 = new ArrayAccess("CHARACTER", 2, 52, 85, StackSize.SINGLE);
      CHARACTER = var7;
      ArrayAccess var0 = new ArrayAccess("INTEGER", 3, 46, 79, StackSize.SINGLE);
      INTEGER = var0;
      ArrayAccess var5 = new ArrayAccess("LONG", 4, 47, 80, StackSize.DOUBLE);
      LONG = var5;
      ArrayAccess var3 = new ArrayAccess("FLOAT", 5, 48, 81, StackSize.SINGLE);
      FLOAT = var3;
      ArrayAccess var2 = new ArrayAccess("DOUBLE", 6, 49, 82, StackSize.DOUBLE);
      DOUBLE = var2;
      ArrayAccess var4 = new ArrayAccess("REFERENCE", 7, 50, 83, StackSize.SINGLE);
      REFERENCE = var4;
      $VALUES = new ArrayAccess[]{var6, var1, var7, var0, var5, var3, var2, var4};
   }

   private ArrayAccess(int var3, int var4, StackSize var5) {
      this.loadOpcode = var3;
      this.storeOpcode = var4;
      this.stackSize = var5;
   }

   public static ArrayAccess of(TypeDefinition var0) {
      if (!var0.isPrimitive()) {
         return REFERENCE;
      } else if (!var0.represents(Boolean.TYPE) && !var0.represents(Byte.TYPE)) {
         if (var0.represents(Short.TYPE)) {
            return SHORT;
         } else if (var0.represents(Character.TYPE)) {
            return CHARACTER;
         } else if (var0.represents(Integer.TYPE)) {
            return INTEGER;
         } else if (var0.represents(Long.TYPE)) {
            return LONG;
         } else if (var0.represents(Float.TYPE)) {
            return FLOAT;
         } else if (var0.represents(Double.TYPE)) {
            return DOUBLE;
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("Not a legal array type: ");
            var1.append(var0);
            throw new IllegalArgumentException(var1.toString());
         }
      } else {
         return BYTE;
      }
   }

   public StackManipulation forEach(List<? extends StackManipulation> var1) {
      ArrayList var3 = new ArrayList(var1.size());
      Iterator var5 = var1.iterator();

      for(int var2 = 0; var5.hasNext(); ++var2) {
         StackManipulation var4 = (StackManipulation)var5.next();
         var3.add(new StackManipulation.Compound(new StackManipulation[]{Duplication.SINGLE, IntegerConstant.forValue(var2), new Loader(this), var4}));
      }

      return new StackManipulation.Compound(var3);
   }

   public StackManipulation load() {
      return new Loader(this);
   }

   public StackManipulation store() {
      return new Putter(this);
   }

   @HashCodeAndEqualsPlugin.Enhance(
      includeSyntheticFields = true
   )
   protected class Loader extends StackManipulation.AbstractBase {
      final ArrayAccess this$0;

      protected Loader(ArrayAccess var1) {
         this.this$0 = var1;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitInsn(this.this$0.loadOpcode);
         return this.this$0.stackSize.toIncreasingSize().aggregate(new StackManipulation.Size(-2, 0));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.this$0.equals(((Loader)var1).this$0);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.this$0.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance(
      includeSyntheticFields = true
   )
   protected class Putter extends StackManipulation.AbstractBase {
      final ArrayAccess this$0;

      protected Putter(ArrayAccess var1) {
         this.this$0 = var1;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitInsn(this.this$0.storeOpcode);
         return this.this$0.stackSize.toDecreasingSize().aggregate(new StackManipulation.Size(-2, 0));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.this$0.equals(((Putter)var1).this$0);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.this$0.hashCode();
      }
   }
}
