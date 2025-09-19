package net.bytebuddy.implementation.attribute;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.method.ParameterList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface MethodAttributeAppender {
   void apply(MethodVisitor var1, MethodDescription var2, AnnotationValueFilter var3);

   @HashCodeAndEqualsPlugin.Enhance
   public static class Compound implements MethodAttributeAppender {
      private final List<MethodAttributeAppender> methodAttributeAppenders;

      public Compound(List<? extends MethodAttributeAppender> var1) {
         this.methodAttributeAppenders = new ArrayList();
         Iterator var3 = var1.iterator();

         while(var3.hasNext()) {
            MethodAttributeAppender var2 = (MethodAttributeAppender)var3.next();
            if (var2 instanceof Compound) {
               this.methodAttributeAppenders.addAll(((Compound)var2).methodAttributeAppenders);
            } else if (!(var2 instanceof NoOp)) {
               this.methodAttributeAppenders.add(var2);
            }
         }

      }

      public Compound(MethodAttributeAppender... var1) {
         this(Arrays.asList(var1));
      }

      public void apply(MethodVisitor var1, MethodDescription var2, AnnotationValueFilter var3) {
         Iterator var4 = this.methodAttributeAppenders.iterator();

         while(var4.hasNext()) {
            ((MethodAttributeAppender)var4.next()).apply(var1, var2, var3);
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
            return this.methodAttributeAppenders.equals(((Compound)var1).methodAttributeAppenders);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.methodAttributeAppenders.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Explicit implements MethodAttributeAppender, Factory {
      private final List<? extends AnnotationDescription> annotations;
      private final Target target;

      public Explicit(int var1, List<? extends AnnotationDescription> var2) {
         this(new Target.OnMethodParameter(var1), var2);
      }

      public Explicit(List<? extends AnnotationDescription> var1) {
         this(MethodAttributeAppender.Explicit.Target.OnMethod.INSTANCE, var1);
      }

      protected Explicit(Target var1, List<? extends AnnotationDescription> var2) {
         this.target = var1;
         this.annotations = var2;
      }

      public static Factory of(MethodDescription var0) {
         return new Factory.Compound(new Factory[]{ofMethodAnnotations(var0), ofParameterAnnotations(var0)});
      }

      public static Factory ofMethodAnnotations(MethodDescription var0) {
         return new Explicit(var0.getDeclaredAnnotations());
      }

      public static Factory ofParameterAnnotations(MethodDescription var0) {
         ParameterList var1 = var0.getParameters();
         ArrayList var3 = new ArrayList(var1.size());
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            ParameterDescription var4 = (ParameterDescription)var2.next();
            var3.add(new Explicit(var4.getIndex(), var4.getDeclaredAnnotations()));
         }

         return new Factory.Compound(var3);
      }

      public void apply(MethodVisitor var1, MethodDescription var2, AnnotationValueFilter var3) {
         Object var4 = new AnnotationAppender.Default(this.target.make(var1, var2));

         for(Iterator var5 = this.annotations.iterator(); var5.hasNext(); var4 = ((AnnotationAppender)var4).append((AnnotationDescription)var5.next(), var3)) {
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
            Target var2 = this.target;
            Explicit var3 = (Explicit)var1;
            if (!var2.equals(var3.target)) {
               return false;
            } else {
               return this.annotations.equals(var3.annotations);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.annotations.hashCode();
      }

      public MethodAttributeAppender make(TypeDescription var1) {
         return this;
      }

      protected interface Target {
         AnnotationAppender.Target make(MethodVisitor var1, MethodDescription var2);

         public static enum OnMethod implements Target {
            private static final OnMethod[] $VALUES;
            INSTANCE;

            static {
               OnMethod var0 = new OnMethod("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new OnMethod[]{var0};
            }

            public AnnotationAppender.Target make(MethodVisitor var1, MethodDescription var2) {
               return new AnnotationAppender.Target.OnMethod(var1);
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class OnMethodParameter implements Target {
            private final int parameterIndex;

            protected OnMethodParameter(int var1) {
               this.parameterIndex = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.parameterIndex == ((OnMethodParameter)var1).parameterIndex;
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.parameterIndex;
            }

            public AnnotationAppender.Target make(MethodVisitor var1, MethodDescription var2) {
               if (this.parameterIndex < var2.getParameters().size()) {
                  return new AnnotationAppender.Target.OnMethodParameter(var1, this.parameterIndex);
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Method ");
                  var3.append(var2);
                  var3.append(" has less then ");
                  var3.append(this.parameterIndex);
                  var3.append(" parameters");
                  throw new IllegalArgumentException(var3.toString());
               }
            }
         }
      }
   }

   public interface Factory {
      MethodAttributeAppender make(TypeDescription var1);

      @HashCodeAndEqualsPlugin.Enhance
      public static class Compound implements Factory {
         private final List<Factory> factories;

         public Compound(List<? extends Factory> var1) {
            this.factories = new ArrayList();
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
               Factory var3 = (Factory)var2.next();
               if (var3 instanceof Compound) {
                  this.factories.addAll(((Compound)var3).factories);
               } else if (!(var3 instanceof NoOp)) {
                  this.factories.add(var3);
               }
            }

         }

         public Compound(Factory... var1) {
            this(Arrays.asList(var1));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.factories.equals(((Compound)var1).factories);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.factories.hashCode();
         }

         public MethodAttributeAppender make(TypeDescription var1) {
            ArrayList var3 = new ArrayList(this.factories.size());
            Iterator var2 = this.factories.iterator();

            while(var2.hasNext()) {
               var3.add(((Factory)var2.next()).make(var1));
            }

            return new Compound(var3);
         }
      }
   }

   public static enum ForInstrumentedMethod implements MethodAttributeAppender, Factory {
      private static final ForInstrumentedMethod[] $VALUES;
      EXCLUDING_RECEIVER,
      INCLUDING_RECEIVER;

      static {
         ForInstrumentedMethod var0 = new ForInstrumentedMethod("EXCLUDING_RECEIVER", 0) {
            protected AnnotationAppender appendReceiver(AnnotationAppender var1, AnnotationValueFilter var2, MethodDescription var3) {
               return var1;
            }
         };
         EXCLUDING_RECEIVER = var0;
         ForInstrumentedMethod var1 = new ForInstrumentedMethod("INCLUDING_RECEIVER", 1) {
            protected AnnotationAppender appendReceiver(AnnotationAppender var1, AnnotationValueFilter var2, MethodDescription var3) {
               TypeDescription.Generic var4 = var3.getReceiverType();
               if (var4 != null) {
                  var1 = (AnnotationAppender)var4.accept(AnnotationAppender.ForTypeAnnotations.ofReceiverType(var1, var2));
               }

               return var1;
            }
         };
         INCLUDING_RECEIVER = var1;
         $VALUES = new ForInstrumentedMethod[]{var0, var1};
      }

      private ForInstrumentedMethod() {
      }

      // $FF: synthetic method
      ForInstrumentedMethod(Object var3) {
         this();
      }

      protected abstract AnnotationAppender appendReceiver(AnnotationAppender var1, AnnotationValueFilter var2, MethodDescription var3);

      public void apply(MethodVisitor var1, MethodDescription var2, AnnotationValueFilter var3) {
         AnnotationAppender.Default var5 = new AnnotationAppender.Default(new AnnotationAppender.Target.OnMethod(var1));
         AnnotationAppender var6 = (AnnotationAppender)var2.getReturnType().accept(AnnotationAppender.ForTypeAnnotations.ofMethodReturnType(var5, var3));
         TypeList.Generic var11 = var2.getTypeVariables();
         int var4 = 0;
         AnnotationAppender var12 = AnnotationAppender.ForTypeAnnotations.ofTypeVariable(var6, var3, false, var11);

         for(Iterator var13 = ((AnnotationList)var2.getDeclaredAnnotations().filter(ElementMatchers.not(ElementMatchers.annotationType((ElementMatcher)ElementMatchers.nameStartsWith("jdk.internal."))))).iterator(); var13.hasNext(); var12 = var12.append((AnnotationDescription)var13.next(), var3)) {
         }

         Iterator var7 = var2.getParameters().iterator();

         while(var7.hasNext()) {
            ParameterDescription var8 = (ParameterDescription)var7.next();
            AnnotationAppender.Default var14 = new AnnotationAppender.Default(new AnnotationAppender.Target.OnMethodParameter(var1, var8.getIndex()));
            var6 = (AnnotationAppender)var8.getType().accept(AnnotationAppender.ForTypeAnnotations.ofMethodParameterType(var14, var3, var8.getIndex()));

            for(Iterator var15 = var8.getDeclaredAnnotations().iterator(); var15.hasNext(); var6 = var6.append((AnnotationDescription)var15.next(), var3)) {
            }
         }

         AnnotationAppender var9 = this.appendReceiver(var12, var3, var2);

         for(Iterator var10 = var2.getExceptionTypes().iterator(); var10.hasNext(); ++var4) {
            var9 = (AnnotationAppender)((TypeDescription.Generic)var10.next()).accept(AnnotationAppender.ForTypeAnnotations.ofExceptionType(var9, var3, var4));
         }

      }

      public MethodAttributeAppender make(TypeDescription var1) {
         return this;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForReceiverType implements MethodAttributeAppender, Factory {
      private final TypeDescription.Generic receiverType;

      public ForReceiverType(TypeDescription.Generic var1) {
         this.receiverType = var1;
      }

      public void apply(MethodVisitor var1, MethodDescription var2, AnnotationValueFilter var3) {
         this.receiverType.accept(AnnotationAppender.ForTypeAnnotations.ofReceiverType(new AnnotationAppender.Default(new AnnotationAppender.Target.OnMethod(var1)), var3));
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.receiverType.equals(((ForReceiverType)var1).receiverType);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.receiverType.hashCode();
      }

      public MethodAttributeAppender make(TypeDescription var1) {
         return this;
      }
   }

   public static enum NoOp implements MethodAttributeAppender, Factory {
      private static final NoOp[] $VALUES;
      INSTANCE;

      static {
         NoOp var0 = new NoOp("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new NoOp[]{var0};
      }

      public void apply(MethodVisitor var1, MethodDescription var2, AnnotationValueFilter var3) {
      }

      public MethodAttributeAppender make(TypeDescription var1) {
         return this;
      }
   }
}
