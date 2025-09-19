package net.bytebuddy.implementation.bytecode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface StackManipulation {
   Size apply(MethodVisitor var1, Implementation.Context var2);

   boolean isValid();

   public abstract static class AbstractBase implements StackManipulation {
      public boolean isValid() {
         return true;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Compound implements StackManipulation {
      private final List<StackManipulation> stackManipulations;

      public Compound(List<? extends StackManipulation> var1) {
         this.stackManipulations = new ArrayList();
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            StackManipulation var3 = (StackManipulation)var2.next();
            if (var3 instanceof Compound) {
               this.stackManipulations.addAll(((Compound)var3).stackManipulations);
            } else if (!(var3 instanceof Trivial)) {
               this.stackManipulations.add(var3);
            }
         }

      }

      public Compound(StackManipulation... var1) {
         this(Arrays.asList(var1));
      }

      public Size apply(MethodVisitor var1, Implementation.Context var2) {
         Size var3 = StackManipulation.Size.ZERO;

         for(Iterator var4 = this.stackManipulations.iterator(); var4.hasNext(); var3 = var3.aggregate(((StackManipulation)var4.next()).apply(var1, var2))) {
         }

         return var3;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.stackManipulations.equals(((Compound)var1).stackManipulations);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.stackManipulations.hashCode();
      }

      public boolean isValid() {
         Iterator var1 = this.stackManipulations.iterator();

         do {
            if (!var1.hasNext()) {
               return true;
            }
         } while(((StackManipulation)var1.next()).isValid());

         return false;
      }
   }

   public static enum Illegal implements StackManipulation {
      private static final Illegal[] $VALUES;
      INSTANCE;

      static {
         Illegal var0 = new Illegal("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Illegal[]{var0};
      }

      public Size apply(MethodVisitor var1, Implementation.Context var2) {
         throw new IllegalStateException("An illegal stack manipulation must not be applied");
      }

      public boolean isValid() {
         return false;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Simple extends AbstractBase {
      private final Dispatcher dispatcher;

      public Simple(Dispatcher var1) {
         this.dispatcher = var1;
      }

      public Size apply(MethodVisitor var1, Implementation.Context var2) {
         return this.dispatcher.apply(var1, var2);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.dispatcher.equals(((Simple)var1).dispatcher);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.dispatcher.hashCode();
      }

      public interface Dispatcher {
         Size apply(MethodVisitor var1, Implementation.Context var2);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Size {
      public static final Size ZERO = new Size(0, 0);
      private final int maximalSize;
      private final int sizeImpact;

      public Size(int var1, int var2) {
         this.sizeImpact = var1;
         this.maximalSize = var2;
      }

      private Size aggregate(int var1, int var2) {
         int var3 = this.sizeImpact;
         return new Size(var1 + var3, Math.max(this.maximalSize, var3 + var2));
      }

      public Size aggregate(Size var1) {
         return this.aggregate(var1.sizeImpact, var1.maximalSize);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            int var2 = this.sizeImpact;
            Size var3 = (Size)var1;
            if (var2 != var3.sizeImpact) {
               return false;
            } else {
               return this.maximalSize == var3.maximalSize;
            }
         }
      }

      public int getMaximalSize() {
         return this.maximalSize;
      }

      public int getSizeImpact() {
         return this.sizeImpact;
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.sizeImpact) * 31 + this.maximalSize;
      }
   }

   public static enum Trivial implements StackManipulation {
      private static final Trivial[] $VALUES;
      INSTANCE;

      static {
         Trivial var0 = new Trivial("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Trivial[]{var0};
      }

      public Size apply(MethodVisitor var1, Implementation.Context var2) {
         return StackSize.ZERO.toIncreasingSize();
      }

      public boolean isValid() {
         return true;
      }
   }
}
