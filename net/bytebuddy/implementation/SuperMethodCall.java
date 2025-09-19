package net.bytebuddy.implementation;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Removal;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum SuperMethodCall implements Implementation.Composable {
   private static final SuperMethodCall[] $VALUES;
   INSTANCE;

   static {
      SuperMethodCall var0 = new SuperMethodCall("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new SuperMethodCall[]{var0};
   }

   public Implementation.Composable andThen(Implementation.Composable var1) {
      return new Implementation.Compound.Composable(SuperMethodCall.WithoutReturn.INSTANCE, var1);
   }

   public Implementation andThen(Implementation var1) {
      return new Implementation.Compound(new Implementation[]{SuperMethodCall.WithoutReturn.INSTANCE, var1});
   }

   public ByteCodeAppender appender(Implementation.Target var1) {
      return new Appender(var1, SuperMethodCall.Appender.TerminationHandler.RETURNING);
   }

   public InstrumentedType prepare(InstrumentedType var1) {
      return var1;
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class Appender implements ByteCodeAppender {
      private final Implementation.Target implementationTarget;
      private final TerminationHandler terminationHandler;

      protected Appender(Implementation.Target var1, TerminationHandler var2) {
         this.implementationTarget = var1;
         this.terminationHandler = var2;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         Implementation.SpecialMethodInvocation var4 = this.implementationTarget.invokeDominant(var3.asSignatureToken()).withCheckedCompatibilityTo(var3.asTypeToken());
         if (var4.isValid()) {
            return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.allArgumentsOf(var3).prependThisReference(), var4, this.terminationHandler.of(var3)})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append("Cannot call super (or default) method for ");
            var5.append(var3);
            throw new IllegalStateException(var5.toString());
         }
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            TerminationHandler var2 = this.terminationHandler;
            Appender var3 = (Appender)var1;
            if (!var2.equals(var3.terminationHandler)) {
               return false;
            } else {
               return this.implementationTarget.equals(var3.implementationTarget);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.implementationTarget.hashCode()) * 31 + this.terminationHandler.hashCode();
      }

      protected static enum TerminationHandler {
         private static final TerminationHandler[] $VALUES;
         DROPPING,
         RETURNING;

         static {
            TerminationHandler var1 = new TerminationHandler("RETURNING", 0) {
               protected StackManipulation of(MethodDescription var1) {
                  return MethodReturn.of(var1.getReturnType());
               }
            };
            RETURNING = var1;
            TerminationHandler var0 = new TerminationHandler("DROPPING", 1) {
               protected StackManipulation of(MethodDescription var1) {
                  return Removal.of(var1.getReturnType());
               }
            };
            DROPPING = var0;
            $VALUES = new TerminationHandler[]{var1, var0};
         }

         private TerminationHandler() {
         }

         // $FF: synthetic method
         TerminationHandler(Object var3) {
            this();
         }

         protected abstract StackManipulation of(MethodDescription var1);
      }
   }

   protected static enum WithoutReturn implements Implementation {
      private static final WithoutReturn[] $VALUES;
      INSTANCE;

      static {
         WithoutReturn var0 = new WithoutReturn("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new WithoutReturn[]{var0};
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new Appender(var1, SuperMethodCall.Appender.TerminationHandler.DROPPING);
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1;
      }
   }
}
