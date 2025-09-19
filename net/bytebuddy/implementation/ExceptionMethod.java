package net.bytebuddy.implementation;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.Throw;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.constant.TextConstant;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class ExceptionMethod implements Implementation, ByteCodeAppender {
   private final ConstructionDelegate constructionDelegate;

   public ExceptionMethod(ConstructionDelegate var1) {
      this.constructionDelegate = var1;
   }

   public static Implementation throwing(Class<? extends Throwable> var0) {
      return throwing(TypeDescription.ForLoadedType.of(var0));
   }

   public static Implementation throwing(Class<? extends Throwable> var0, String var1) {
      return throwing(TypeDescription.ForLoadedType.of(var0), var1);
   }

   public static Implementation throwing(TypeDescription var0) {
      if (var0.isAssignableTo(Throwable.class)) {
         return new ExceptionMethod(new ConstructionDelegate.ForDefaultConstructor(var0));
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append(var0);
         var1.append(" does not extend throwable");
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public static Implementation throwing(TypeDescription var0, String var1) {
      if (var0.isAssignableTo(Throwable.class)) {
         return new ExceptionMethod(new ConstructionDelegate.ForStringConstructor(var0, var1));
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(var0);
         var2.append(" does not extend throwable");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public ByteCodeAppender appender(Implementation.Target var1) {
      return this;
   }

   public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
      return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{this.constructionDelegate.make(), Throw.INSTANCE})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.constructionDelegate.equals(((ExceptionMethod)var1).constructionDelegate);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.constructionDelegate.hashCode();
   }

   public InstrumentedType prepare(InstrumentedType var1) {
      return var1;
   }

   public interface ConstructionDelegate {
      StackManipulation make();

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForDefaultConstructor implements ConstructionDelegate {
         private final MethodDescription targetConstructor;
         private final TypeDescription throwableType;

         public ForDefaultConstructor(TypeDescription var1) {
            this.throwableType = var1;
            this.targetConstructor = (MethodDescription)((MethodList)var1.getDeclaredMethods().filter(ElementMatchers.isConstructor().and(ElementMatchers.takesArguments(0)))).getOnly();
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               TypeDescription var2 = this.throwableType;
               ForDefaultConstructor var3 = (ForDefaultConstructor)var1;
               if (!var2.equals(var3.throwableType)) {
                  return false;
               } else {
                  return this.targetConstructor.equals(var3.targetConstructor);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.throwableType.hashCode()) * 31 + this.targetConstructor.hashCode();
         }

         public StackManipulation make() {
            return new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(this.throwableType), Duplication.SINGLE, MethodInvocation.invoke(this.targetConstructor)});
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForStringConstructor implements ConstructionDelegate {
         private final String message;
         private final MethodDescription targetConstructor;
         private final TypeDescription throwableType;

         public ForStringConstructor(TypeDescription var1, String var2) {
            this.throwableType = var1;
            this.targetConstructor = (MethodDescription)((MethodList)var1.getDeclaredMethods().filter(ElementMatchers.isConstructor().and(ElementMatchers.takesArguments(String.class)))).getOnly();
            this.message = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               String var2 = this.message;
               ForStringConstructor var3 = (ForStringConstructor)var1;
               if (!var2.equals(var3.message)) {
                  return false;
               } else if (!this.throwableType.equals(var3.throwableType)) {
                  return false;
               } else {
                  return this.targetConstructor.equals(var3.targetConstructor);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.throwableType.hashCode()) * 31 + this.targetConstructor.hashCode()) * 31 + this.message.hashCode();
         }

         public StackManipulation make() {
            return new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(this.throwableType), Duplication.SINGLE, new TextConstant(this.message), MethodInvocation.invoke(this.targetConstructor)});
         }
      }
   }
}
