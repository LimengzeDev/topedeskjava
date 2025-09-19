package net.bytebuddy.implementation;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.scaffold.FieldLocator;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bind.annotation.TargetMethodAnnotationDrivenBinder;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class MethodDelegation implements Implementation.Composable {
   private final MethodDelegationBinder.AmbiguityResolver ambiguityResolver;
   private final Assigner assigner;
   private final MethodDelegationBinder.BindingResolver bindingResolver;
   private final ImplementationDelegate implementationDelegate;
   private final List<TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders;
   private final MethodDelegationBinder.TerminationHandler terminationHandler;

   protected MethodDelegation(ImplementationDelegate var1, List<TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> var2, MethodDelegationBinder.AmbiguityResolver var3, MethodDelegationBinder.BindingResolver var4) {
      this(var1, var2, var3, MethodDelegationBinder.TerminationHandler.Default.RETURNING, var4, Assigner.DEFAULT);
   }

   private MethodDelegation(ImplementationDelegate var1, List<TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> var2, MethodDelegationBinder.AmbiguityResolver var3, MethodDelegationBinder.TerminationHandler var4, MethodDelegationBinder.BindingResolver var5, Assigner var6) {
      this.implementationDelegate = var1;
      this.parameterBinders = var2;
      this.terminationHandler = var4;
      this.ambiguityResolver = var3;
      this.bindingResolver = var5;
      this.assigner = var6;
   }

   public static MethodDelegation to(Class<?> var0) {
      return withDefaultConfiguration().to(var0);
   }

   public static MethodDelegation to(Object var0) {
      return withDefaultConfiguration().to(var0);
   }

   public static MethodDelegation to(Object var0, String var1) {
      return withDefaultConfiguration().to(var0, var1);
   }

   public static MethodDelegation to(Object var0, String var1, MethodGraph.Compiler var2) {
      return withDefaultConfiguration().to(var0, var1, var2);
   }

   public static MethodDelegation to(Object var0, Type var1) {
      return withDefaultConfiguration().to(var0, var1);
   }

   public static MethodDelegation to(Object var0, Type var1, String var2) {
      return withDefaultConfiguration().to(var0, var1, var2);
   }

   public static MethodDelegation to(Object var0, Type var1, String var2, MethodGraph.Compiler var3) {
      return withDefaultConfiguration().to(var0, var1, var2, var3);
   }

   public static MethodDelegation to(Object var0, Type var1, MethodGraph.Compiler var2) {
      return withDefaultConfiguration().to(var0, var1, var2);
   }

   public static MethodDelegation to(Object var0, TypeDefinition var1) {
      return withDefaultConfiguration().to(var0, var1);
   }

   public static MethodDelegation to(Object var0, TypeDefinition var1, String var2) {
      return withDefaultConfiguration().to(var0, var1, var2);
   }

   public static MethodDelegation to(Object var0, TypeDefinition var1, String var2, MethodGraph.Compiler var3) {
      return withDefaultConfiguration().to(var0, var1, var2, var3);
   }

   public static MethodDelegation to(Object var0, TypeDefinition var1, MethodGraph.Compiler var2) {
      return withDefaultConfiguration().to(var0, var1, var2);
   }

   public static MethodDelegation to(Object var0, MethodGraph.Compiler var1) {
      return withDefaultConfiguration().to(var0, var1);
   }

   public static MethodDelegation to(TypeDescription var0) {
      return withDefaultConfiguration().to(var0);
   }

   public static MethodDelegation toConstructor(Class<?> var0) {
      return withDefaultConfiguration().toConstructor(var0);
   }

   public static MethodDelegation toConstructor(TypeDescription var0) {
      return withDefaultConfiguration().toConstructor(var0);
   }

   public static MethodDelegation toField(String var0) {
      return withDefaultConfiguration().toField(var0);
   }

   public static MethodDelegation toField(String var0, FieldLocator.Factory var1) {
      return withDefaultConfiguration().toField(var0, var1);
   }

   public static MethodDelegation toField(String var0, FieldLocator.Factory var1, MethodGraph.Compiler var2) {
      return withDefaultConfiguration().toField(var0, var1, var2);
   }

   public static MethodDelegation toField(String var0, MethodGraph.Compiler var1) {
      return withDefaultConfiguration().toField(var0, var1);
   }

   public static MethodDelegation toMethodReturnOf(String var0) {
      return withDefaultConfiguration().toMethodReturnOf(var0);
   }

   public static MethodDelegation toMethodReturnOf(String var0, MethodGraph.Compiler var1) {
      return withDefaultConfiguration().toMethodReturnOf(var0, var1);
   }

   public static WithCustomProperties withDefaultConfiguration() {
      return new WithCustomProperties(MethodDelegationBinder.AmbiguityResolver.DEFAULT, TargetMethodAnnotationDrivenBinder.ParameterBinder.DEFAULTS);
   }

   public static WithCustomProperties withEmptyConfiguration() {
      return new WithCustomProperties(MethodDelegationBinder.AmbiguityResolver.NoOp.INSTANCE, Collections.emptyList());
   }

   public Implementation.Composable andThen(Implementation.Composable var1) {
      return new Implementation.Compound.Composable(new MethodDelegation(this.implementationDelegate, this.parameterBinders, this.ambiguityResolver, MethodDelegationBinder.TerminationHandler.Default.DROPPING, this.bindingResolver, this.assigner), var1);
   }

   public Implementation andThen(Implementation var1) {
      return new Implementation.Compound(new Implementation[]{new MethodDelegation(this.implementationDelegate, this.parameterBinders, this.ambiguityResolver, MethodDelegationBinder.TerminationHandler.Default.DROPPING, this.bindingResolver, this.assigner), var1});
   }

   public ByteCodeAppender appender(Implementation.Target var1) {
      ImplementationDelegate.Compiled var2 = this.implementationDelegate.compile(var1.getInstrumentedType());
      return new Appender(var1, new MethodDelegationBinder.Processor(var2.getRecords(), this.ambiguityResolver, this.bindingResolver), this.terminationHandler, this.assigner, var2);
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         ImplementationDelegate var2 = this.implementationDelegate;
         MethodDelegation var3 = (MethodDelegation)var1;
         if (!var2.equals(var3.implementationDelegate)) {
            return false;
         } else if (!this.parameterBinders.equals(var3.parameterBinders)) {
            return false;
         } else if (!this.ambiguityResolver.equals(var3.ambiguityResolver)) {
            return false;
         } else if (!this.terminationHandler.equals(var3.terminationHandler)) {
            return false;
         } else if (!this.bindingResolver.equals(var3.bindingResolver)) {
            return false;
         } else {
            return this.assigner.equals(var3.assigner);
         }
      }
   }

   public int hashCode() {
      return (((((this.getClass().hashCode() * 31 + this.implementationDelegate.hashCode()) * 31 + this.parameterBinders.hashCode()) * 31 + this.ambiguityResolver.hashCode()) * 31 + this.terminationHandler.hashCode()) * 31 + this.bindingResolver.hashCode()) * 31 + this.assigner.hashCode();
   }

   public InstrumentedType prepare(InstrumentedType var1) {
      return this.implementationDelegate.prepare(var1);
   }

   public Implementation.Composable withAssigner(Assigner var1) {
      return new MethodDelegation(this.implementationDelegate, this.parameterBinders, this.ambiguityResolver, this.terminationHandler, this.bindingResolver, var1);
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class Appender implements ByteCodeAppender {
      private final Assigner assigner;
      private final ImplementationDelegate.Compiled compiled;
      private final Implementation.Target implementationTarget;
      private final MethodDelegationBinder.Record processor;
      private final MethodDelegationBinder.TerminationHandler terminationHandler;

      protected Appender(Implementation.Target var1, MethodDelegationBinder.Record var2, MethodDelegationBinder.TerminationHandler var3, Assigner var4, ImplementationDelegate.Compiled var5) {
         this.implementationTarget = var1;
         this.processor = var2;
         this.terminationHandler = var3;
         this.assigner = var4;
         this.compiled = var5;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{this.compiled.prepare(var3), this.processor.bind(this.implementationTarget, var3, this.terminationHandler, this.compiled.invoke(), this.assigner)})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            Implementation.Target var2 = this.implementationTarget;
            Appender var3 = (Appender)var1;
            if (!var2.equals(var3.implementationTarget)) {
               return false;
            } else if (!this.processor.equals(var3.processor)) {
               return false;
            } else if (!this.terminationHandler.equals(var3.terminationHandler)) {
               return false;
            } else if (!this.assigner.equals(var3.assigner)) {
               return false;
            } else {
               return this.compiled.equals(var3.compiled);
            }
         }
      }

      public int hashCode() {
         return ((((this.getClass().hashCode() * 31 + this.implementationTarget.hashCode()) * 31 + this.processor.hashCode()) * 31 + this.terminationHandler.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.compiled.hashCode();
      }
   }

   protected interface ImplementationDelegate extends InstrumentedType.Prepareable {
      String FIELD_NAME_PREFIX = "delegate";

      Compiled compile(TypeDescription var1);

      public interface Compiled {
         List<MethodDelegationBinder.Record> getRecords();

         MethodDelegationBinder.MethodInvoker invoke();

         StackManipulation prepare(MethodDescription var1);

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForConstruction implements Compiled {
            private final List<MethodDelegationBinder.Record> records;
            private final TypeDescription typeDescription;

            protected ForConstruction(TypeDescription var1, List<MethodDelegationBinder.Record> var2) {
               this.typeDescription = var1;
               this.records = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  TypeDescription var2 = this.typeDescription;
                  ForConstruction var3 = (ForConstruction)var1;
                  if (!var2.equals(var3.typeDescription)) {
                     return false;
                  } else {
                     return this.records.equals(var3.records);
                  }
               }
            }

            public List<MethodDelegationBinder.Record> getRecords() {
               return this.records;
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.records.hashCode();
            }

            public MethodDelegationBinder.MethodInvoker invoke() {
               return MethodDelegationBinder.MethodInvoker.Simple.INSTANCE;
            }

            public StackManipulation prepare(MethodDescription var1) {
               return new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(this.typeDescription), Duplication.SINGLE});
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForField implements Compiled {
            private final FieldDescription fieldDescription;
            private final List<MethodDelegationBinder.Record> records;

            protected ForField(FieldDescription var1, List<MethodDelegationBinder.Record> var2) {
               this.fieldDescription = var1;
               this.records = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  FieldDescription var2 = this.fieldDescription;
                  ForField var3 = (ForField)var1;
                  if (!var2.equals(var3.fieldDescription)) {
                     return false;
                  } else {
                     return this.records.equals(var3.records);
                  }
               }
            }

            public List<MethodDelegationBinder.Record> getRecords() {
               return this.records;
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.records.hashCode();
            }

            public MethodDelegationBinder.MethodInvoker invoke() {
               return new MethodDelegationBinder.MethodInvoker.Virtual(this.fieldDescription.getType().asErasure());
            }

            public StackManipulation prepare(MethodDescription var1) {
               if (var1.isStatic() && !this.fieldDescription.isStatic()) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Cannot read ");
                  var2.append(this.fieldDescription);
                  var2.append(" from ");
                  var2.append(var1);
                  throw new IllegalStateException(var2.toString());
               } else {
                  Object var3;
                  if (this.fieldDescription.isStatic()) {
                     var3 = StackManipulation.Trivial.INSTANCE;
                  } else {
                     var3 = MethodVariableAccess.loadThis();
                  }

                  return new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var3, FieldAccess.forField(this.fieldDescription).read()});
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForMethodReturn implements Compiled {
            private final MethodDescription methodDescription;
            private final List<MethodDelegationBinder.Record> records;

            protected ForMethodReturn(MethodDescription var1, List<MethodDelegationBinder.Record> var2) {
               this.methodDescription = var1;
               this.records = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  MethodDescription var2 = this.methodDescription;
                  ForMethodReturn var3 = (ForMethodReturn)var1;
                  if (!var2.equals(var3.methodDescription)) {
                     return false;
                  } else {
                     return this.records.equals(var3.records);
                  }
               }
            }

            public List<MethodDelegationBinder.Record> getRecords() {
               return this.records;
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.records.hashCode();
            }

            public MethodDelegationBinder.MethodInvoker invoke() {
               return new MethodDelegationBinder.MethodInvoker.Virtual(this.methodDescription.getReturnType().asErasure());
            }

            public StackManipulation prepare(MethodDescription var1) {
               if (var1.isStatic() && !this.methodDescription.isStatic()) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Cannot invoke ");
                  var2.append(this.methodDescription);
                  var2.append(" from ");
                  var2.append(var1);
                  throw new IllegalStateException(var2.toString());
               } else {
                  Object var3;
                  if (this.methodDescription.isStatic()) {
                     var3 = StackManipulation.Trivial.INSTANCE;
                  } else {
                     var3 = MethodVariableAccess.loadThis();
                  }

                  return new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var3, MethodInvocation.invoke(this.methodDescription)});
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForStaticCall implements Compiled {
            private final List<MethodDelegationBinder.Record> records;

            protected ForStaticCall(List<MethodDelegationBinder.Record> var1) {
               this.records = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.records.equals(((ForStaticCall)var1).records);
               }
            }

            public List<MethodDelegationBinder.Record> getRecords() {
               return this.records;
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.records.hashCode();
            }

            public MethodDelegationBinder.MethodInvoker invoke() {
               return MethodDelegationBinder.MethodInvoker.Simple.INSTANCE;
            }

            public StackManipulation prepare(MethodDescription var1) {
               return StackManipulation.Trivial.INSTANCE;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForConstruction implements ImplementationDelegate {
         private final List<MethodDelegationBinder.Record> records;
         private final TypeDescription typeDescription;

         protected ForConstruction(TypeDescription var1, List<MethodDelegationBinder.Record> var2) {
            this.typeDescription = var1;
            this.records = var2;
         }

         protected static ImplementationDelegate of(TypeDescription var0, MethodList<?> var1, MethodDelegationBinder var2) {
            ArrayList var3 = new ArrayList(var1.size());
            Iterator var4 = var1.iterator();

            while(var4.hasNext()) {
               var3.add(var2.compile((MethodDescription)var4.next()));
            }

            return new ForConstruction(var0, var3);
         }

         public Compiled compile(TypeDescription var1) {
            return new Compiled.ForConstruction(this.typeDescription, this.records);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               TypeDescription var2 = this.typeDescription;
               ForConstruction var3 = (ForConstruction)var1;
               if (!var2.equals(var3.typeDescription)) {
                  return false;
               } else {
                  return this.records.equals(var3.records);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.records.hashCode();
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public abstract static class ForField implements ImplementationDelegate {
         protected final String fieldName;
         protected final ElementMatcher<? super MethodDescription> matcher;
         protected final MethodGraph.Compiler methodGraphCompiler;
         protected final List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders;

         protected ForField(String var1, MethodGraph.Compiler var2, List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> var3, ElementMatcher<? super MethodDescription> var4) {
            this.fieldName = var1;
            this.methodGraphCompiler = var2;
            this.parameterBinders = var3;
            this.matcher = var4;
         }

         public Compiled compile(TypeDescription var1) {
            FieldDescription var2 = this.resolve(var1);
            if (!var2.getType().asErasure().isVisibleTo(var1)) {
               StringBuilder var6 = new StringBuilder();
               var6.append(var2);
               var6.append(" is not visible to ");
               var6.append(var1);
               throw new IllegalStateException(var6.toString());
            } else {
               MethodList var4 = (MethodList)this.methodGraphCompiler.compile((TypeDefinition)var2.getType(), var1).listNodes().asMethodList().filter(this.matcher);
               ArrayList var3 = new ArrayList(var4.size());
               MethodDelegationBinder var5 = TargetMethodAnnotationDrivenBinder.of(this.parameterBinders);
               Iterator var7 = var4.iterator();

               while(var7.hasNext()) {
                  var3.add(var5.compile((MethodDescription)var7.next()));
               }

               return new Compiled.ForField(var2, var3);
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
               String var2 = this.fieldName;
               ForField var3 = (ForField)var1;
               if (!var2.equals(var3.fieldName)) {
                  return false;
               } else if (!this.methodGraphCompiler.equals(var3.methodGraphCompiler)) {
                  return false;
               } else if (!this.parameterBinders.equals(var3.parameterBinders)) {
                  return false;
               } else {
                  return this.matcher.equals(var3.matcher);
               }
            }
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.fieldName.hashCode()) * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.parameterBinders.hashCode()) * 31 + this.matcher.hashCode();
         }

         protected abstract FieldDescription resolve(TypeDescription var1);

         @HashCodeAndEqualsPlugin.Enhance
         protected static class WithInstance extends ForField {
            private final TypeDescription.Generic fieldType;
            private final Object target;

            protected WithInstance(String var1, MethodGraph.Compiler var2, List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> var3, ElementMatcher<? super MethodDescription> var4, Object var5, TypeDescription.Generic var6) {
               super(var1, var2, var3, var4);
               this.target = var5;
               this.fieldType = var6;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Object var2 = this.target;
                  WithInstance var3 = (WithInstance)var1;
                  if (!var2.equals(var3.target)) {
                     return false;
                  } else {
                     return this.fieldType.equals(var3.fieldType);
                  }
               }
            }

            public int hashCode() {
               return (super.hashCode() * 31 + this.target.hashCode()) * 31 + this.fieldType.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1.withAuxiliaryField(new FieldDescription.Token(this.fieldName, 4169, this.fieldType), this.target);
            }

            protected FieldDescription resolve(TypeDescription var1) {
               if (this.fieldType.asErasure().isVisibleTo(var1)) {
                  return (FieldDescription)((FieldList)var1.getDeclaredFields().filter(ElementMatchers.named(this.fieldName).and(ElementMatchers.fieldType(this.fieldType.asErasure())))).getOnly();
               } else {
                  StringBuilder var2 = new StringBuilder();
                  var2.append(this.fieldType);
                  var2.append(" is not visible to ");
                  var2.append(var1);
                  throw new IllegalStateException(var2.toString());
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class WithLookup extends ForField {
            private final FieldLocator.Factory fieldLocatorFactory;

            protected WithLookup(String var1, MethodGraph.Compiler var2, List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> var3, ElementMatcher<? super MethodDescription> var4, FieldLocator.Factory var5) {
               super(var1, var2, var3, var4);
               this.fieldLocatorFactory = var5;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (!super.equals(var1)) {
                  return false;
               } else if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.fieldLocatorFactory.equals(((WithLookup)var1).fieldLocatorFactory);
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.fieldLocatorFactory.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            protected FieldDescription resolve(TypeDescription var1) {
               FieldLocator.Resolution var2 = this.fieldLocatorFactory.make(var1).locate(this.fieldName);
               if (var2.isResolved()) {
                  return var2.getField();
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Could not locate ");
                  var3.append(this.fieldName);
                  var3.append(" on ");
                  var3.append(var1);
                  throw new IllegalStateException(var3.toString());
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForMethodReturn implements ImplementationDelegate {
         private final ElementMatcher<? super MethodDescription> matcher;
         private final MethodGraph.Compiler methodGraphCompiler;
         private final String name;
         private final List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders;

         protected ForMethodReturn(String var1, MethodGraph.Compiler var2, List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> var3, ElementMatcher<? super MethodDescription> var4) {
            this.name = var1;
            this.methodGraphCompiler = var2;
            this.parameterBinders = var3;
            this.matcher = var4;
         }

         public Compiled compile(TypeDescription var1) {
            MethodList var2 = (MethodList)(new MethodList.Explicit(CompoundList.of((List)var1.getDeclaredMethods().filter(ElementMatchers.isStatic().or(ElementMatchers.isPrivate())), (List)this.methodGraphCompiler.compile((TypeDefinition)var1).listNodes().asMethodList()))).filter(ElementMatchers.named(this.name).and(ElementMatchers.takesArguments(0)).and(ElementMatchers.not(ElementMatchers.returns((ElementMatcher)ElementMatchers.isPrimitive().or(ElementMatchers.isArray())))));
            StringBuilder var6;
            if (var2.size() != 1) {
               var6 = new StringBuilder();
               var6.append(var1);
               var6.append(" does not define method without arguments with name ");
               var6.append(this.name);
               var6.append(": ");
               var6.append(var2);
               throw new IllegalStateException(var6.toString());
            } else if (!((MethodDescription)var2.getOnly()).getReturnType().asErasure().isVisibleTo(var1)) {
               var6 = new StringBuilder();
               var6.append(var2.getOnly());
               var6.append(" is not visible to ");
               var6.append(var1);
               throw new IllegalStateException(var6.toString());
            } else {
               MethodList var4 = (MethodList)this.methodGraphCompiler.compile((TypeDefinition)((MethodDescription)var2.getOnly()).getReturnType(), var1).listNodes().asMethodList().filter(this.matcher);
               ArrayList var5 = new ArrayList(var4.size());
               MethodDelegationBinder var3 = TargetMethodAnnotationDrivenBinder.of(this.parameterBinders);
               Iterator var7 = var4.iterator();

               while(var7.hasNext()) {
                  var5.add(var3.compile((MethodDescription)var7.next()));
               }

               return new Compiled.ForMethodReturn((MethodDescription)var2.get(0), var5);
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
               String var2 = this.name;
               ForMethodReturn var3 = (ForMethodReturn)var1;
               if (!var2.equals(var3.name)) {
                  return false;
               } else if (!this.methodGraphCompiler.equals(var3.methodGraphCompiler)) {
                  return false;
               } else if (!this.parameterBinders.equals(var3.parameterBinders)) {
                  return false;
               } else {
                  return this.matcher.equals(var3.matcher);
               }
            }
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.parameterBinders.hashCode()) * 31 + this.matcher.hashCode();
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForStaticMethod implements ImplementationDelegate {
         private final List<MethodDelegationBinder.Record> records;

         protected ForStaticMethod(List<MethodDelegationBinder.Record> var1) {
            this.records = var1;
         }

         protected static ImplementationDelegate of(MethodList<?> var0, MethodDelegationBinder var1) {
            ArrayList var2 = new ArrayList(var0.size());
            Iterator var3 = var0.iterator();

            while(var3.hasNext()) {
               var2.add(var1.compile((MethodDescription)var3.next()));
            }

            return new ForStaticMethod(var2);
         }

         public Compiled compile(TypeDescription var1) {
            return new Compiled.ForStaticCall(this.records);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.records.equals(((ForStaticMethod)var1).records);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.records.hashCode();
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class WithCustomProperties {
      private final MethodDelegationBinder.AmbiguityResolver ambiguityResolver;
      private final MethodDelegationBinder.BindingResolver bindingResolver;
      private final ElementMatcher<? super MethodDescription> matcher;
      private final List<TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> parameterBinders;

      protected WithCustomProperties(MethodDelegationBinder.AmbiguityResolver var1, List<TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> var2) {
         this(var1, var2, MethodDelegationBinder.BindingResolver.Default.INSTANCE, ElementMatchers.any());
      }

      private WithCustomProperties(MethodDelegationBinder.AmbiguityResolver var1, List<TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> var2, MethodDelegationBinder.BindingResolver var3, ElementMatcher<? super MethodDescription> var4) {
         this.ambiguityResolver = var1;
         this.parameterBinders = var2;
         this.bindingResolver = var3;
         this.matcher = var4;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            MethodDelegationBinder.AmbiguityResolver var2 = this.ambiguityResolver;
            WithCustomProperties var3 = (WithCustomProperties)var1;
            if (!var2.equals(var3.ambiguityResolver)) {
               return false;
            } else if (!this.parameterBinders.equals(var3.parameterBinders)) {
               return false;
            } else if (!this.bindingResolver.equals(var3.bindingResolver)) {
               return false;
            } else {
               return this.matcher.equals(var3.matcher);
            }
         }
      }

      public WithCustomProperties filter(ElementMatcher<? super MethodDescription> var1) {
         return new WithCustomProperties(this.ambiguityResolver, this.parameterBinders, this.bindingResolver, new ElementMatcher.Junction.Conjunction(new ElementMatcher[]{this.matcher, var1}));
      }

      public int hashCode() {
         return (((this.getClass().hashCode() * 31 + this.ambiguityResolver.hashCode()) * 31 + this.parameterBinders.hashCode()) * 31 + this.bindingResolver.hashCode()) * 31 + this.matcher.hashCode();
      }

      public MethodDelegation to(Class<?> var1) {
         return this.to(TypeDescription.ForLoadedType.of(var1));
      }

      public MethodDelegation to(Object var1) {
         return this.to(var1, MethodGraph.Compiler.DEFAULT);
      }

      public MethodDelegation to(Object var1, String var2) {
         return this.to(var1, var2, MethodGraph.Compiler.DEFAULT);
      }

      public MethodDelegation to(Object var1, String var2, MethodGraph.Compiler var3) {
         return this.to(var1, (Type)var1.getClass(), var2, var3);
      }

      public MethodDelegation to(Object var1, Type var2) {
         return this.to(var1, var2, MethodGraph.Compiler.DEFAULT);
      }

      public MethodDelegation to(Object var1, Type var2, String var3) {
         return this.to(var1, var2, var3, MethodGraph.Compiler.DEFAULT);
      }

      public MethodDelegation to(Object var1, Type var2, String var3, MethodGraph.Compiler var4) {
         return this.to(var1, (TypeDefinition)TypeDefinition.Sort.describe(var2), var3, var4);
      }

      public MethodDelegation to(Object var1, Type var2, MethodGraph.Compiler var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append("delegate$");
         var4.append(RandomString.hashOf(var1));
         return this.to(var1, var2, var4.toString(), var3);
      }

      public MethodDelegation to(Object var1, TypeDefinition var2) {
         return this.to(var1, var2, MethodGraph.Compiler.DEFAULT);
      }

      public MethodDelegation to(Object var1, TypeDefinition var2, String var3) {
         return this.to(var1, var2, var3, MethodGraph.Compiler.DEFAULT);
      }

      public MethodDelegation to(Object var1, TypeDefinition var2, String var3, MethodGraph.Compiler var4) {
         if (var2.asErasure().isInstance(var1)) {
            return new MethodDelegation(new ImplementationDelegate.ForField.WithInstance(var3, var4, this.parameterBinders, this.matcher, var1, var2.asGenericType()), this.parameterBinders, this.ambiguityResolver, this.bindingResolver);
         } else {
            StringBuilder var5 = new StringBuilder();
            var5.append(var1);
            var5.append(" is not an instance of ");
            var5.append(var2);
            throw new IllegalArgumentException(var5.toString());
         }
      }

      public MethodDelegation to(Object var1, TypeDefinition var2, MethodGraph.Compiler var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append("delegate$");
         var4.append(RandomString.hashOf(var1));
         return this.to(var1, var2, var4.toString(), var3);
      }

      public MethodDelegation to(Object var1, MethodGraph.Compiler var2) {
         return this.to(var1, (Type)var1.getClass(), (MethodGraph.Compiler)var2);
      }

      public MethodDelegation to(TypeDescription var1) {
         StringBuilder var2;
         if (!var1.isArray()) {
            if (!var1.isPrimitive()) {
               return new MethodDelegation(MethodDelegation.ImplementationDelegate.ForStaticMethod.of((MethodList)var1.getDeclaredMethods().filter(ElementMatchers.isStatic().and(this.matcher)), TargetMethodAnnotationDrivenBinder.of(this.parameterBinders)), this.parameterBinders, this.ambiguityResolver, this.bindingResolver);
            } else {
               var2 = new StringBuilder();
               var2.append("Cannot delegate to primitive ");
               var2.append(var1);
               throw new IllegalArgumentException(var2.toString());
            }
         } else {
            var2 = new StringBuilder();
            var2.append("Cannot delegate to array ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      public MethodDelegation toConstructor(Class<?> var1) {
         return this.toConstructor(TypeDescription.ForLoadedType.of(var1));
      }

      public MethodDelegation toConstructor(TypeDescription var1) {
         return new MethodDelegation(MethodDelegation.ImplementationDelegate.ForConstruction.of(var1, (MethodList)var1.getDeclaredMethods().filter(ElementMatchers.isConstructor().and(this.matcher)), TargetMethodAnnotationDrivenBinder.of(this.parameterBinders)), this.parameterBinders, this.ambiguityResolver, this.bindingResolver);
      }

      public MethodDelegation toField(String var1) {
         return this.toField(var1, (FieldLocator.Factory)FieldLocator.ForClassHierarchy.Factory.INSTANCE);
      }

      public MethodDelegation toField(String var1, FieldLocator.Factory var2) {
         return this.toField(var1, var2, MethodGraph.Compiler.DEFAULT);
      }

      public MethodDelegation toField(String var1, FieldLocator.Factory var2, MethodGraph.Compiler var3) {
         return new MethodDelegation(new ImplementationDelegate.ForField.WithLookup(var1, var3, this.parameterBinders, this.matcher, var2), this.parameterBinders, this.ambiguityResolver, this.bindingResolver);
      }

      public MethodDelegation toField(String var1, MethodGraph.Compiler var2) {
         return this.toField(var1, FieldLocator.ForClassHierarchy.Factory.INSTANCE, var2);
      }

      public MethodDelegation toMethodReturnOf(String var1) {
         return this.toMethodReturnOf(var1, MethodGraph.Compiler.DEFAULT);
      }

      public MethodDelegation toMethodReturnOf(String var1, MethodGraph.Compiler var2) {
         return new MethodDelegation(new ImplementationDelegate.ForMethodReturn(var1, var2, this.parameterBinders, this.matcher), this.parameterBinders, this.ambiguityResolver, this.bindingResolver);
      }

      public WithCustomProperties withBinders(List<? extends TargetMethodAnnotationDrivenBinder.ParameterBinder<?>> var1) {
         return new WithCustomProperties(this.ambiguityResolver, CompoundList.of(this.parameterBinders, var1), this.bindingResolver, this.matcher);
      }

      public WithCustomProperties withBinders(TargetMethodAnnotationDrivenBinder.ParameterBinder<?>... var1) {
         return this.withBinders(Arrays.asList(var1));
      }

      public WithCustomProperties withBindingResolver(MethodDelegationBinder.BindingResolver var1) {
         return new WithCustomProperties(this.ambiguityResolver, this.parameterBinders, var1, this.matcher);
      }

      public WithCustomProperties withResolvers(List<? extends MethodDelegationBinder.AmbiguityResolver> var1) {
         return new WithCustomProperties(new MethodDelegationBinder.AmbiguityResolver.Compound(CompoundList.of((Object)this.ambiguityResolver, (List)var1)), this.parameterBinders, this.bindingResolver, this.matcher);
      }

      public WithCustomProperties withResolvers(MethodDelegationBinder.AmbiguityResolver... var1) {
         return this.withResolvers(Arrays.asList(var1));
      }
   }
}
