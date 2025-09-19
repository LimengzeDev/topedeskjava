package net.bytebuddy.implementation.bytecode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface ByteCodeAppender {
   Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3);

   @HashCodeAndEqualsPlugin.Enhance
   public static class Compound implements ByteCodeAppender {
      private final List<ByteCodeAppender> byteCodeAppenders;

      public Compound(List<? extends ByteCodeAppender> var1) {
         this.byteCodeAppenders = new ArrayList();
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            ByteCodeAppender var3 = (ByteCodeAppender)var2.next();
            if (var3 instanceof Compound) {
               this.byteCodeAppenders.addAll(((Compound)var3).byteCodeAppenders);
            } else {
               this.byteCodeAppenders.add(var3);
            }
         }

      }

      public Compound(ByteCodeAppender... var1) {
         this(Arrays.asList(var1));
      }

      public Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         Size var4 = new Size(0, var3.getStackSize());

         for(Iterator var5 = this.byteCodeAppenders.iterator(); var5.hasNext(); var4 = var4.merge(((ByteCodeAppender)var5.next()).apply(var1, var2, var3))) {
         }

         return var4;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.byteCodeAppenders.equals(((Compound)var1).byteCodeAppenders);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.byteCodeAppenders.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Simple implements ByteCodeAppender {
      private final StackManipulation stackManipulation;

      public Simple(List<? extends StackManipulation> var1) {
         this.stackManipulation = new StackManipulation.Compound(var1);
      }

      public Simple(StackManipulation... var1) {
         this(Arrays.asList(var1));
      }

      public Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         return new Size(this.stackManipulation.apply(var1, var2).getMaximalSize(), var3.getStackSize());
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.stackManipulation.equals(((Simple)var1).stackManipulation);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.stackManipulation.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Size {
      public static final Size ZERO = new Size(0, 0);
      private final int localVariableSize;
      private final int operandStackSize;

      public Size(int var1, int var2) {
         this.operandStackSize = var1;
         this.localVariableSize = var2;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            int var2 = this.operandStackSize;
            Size var3 = (Size)var1;
            if (var2 != var3.operandStackSize) {
               return false;
            } else {
               return this.localVariableSize == var3.localVariableSize;
            }
         }
      }

      public int getLocalVariableSize() {
         return this.localVariableSize;
      }

      public int getOperandStackSize() {
         return this.operandStackSize;
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.operandStackSize) * 31 + this.localVariableSize;
      }

      public Size merge(Size var1) {
         return new Size(Math.max(this.operandStackSize, var1.operandStackSize), Math.max(this.localVariableSize, var1.localVariableSize));
      }
   }
}
