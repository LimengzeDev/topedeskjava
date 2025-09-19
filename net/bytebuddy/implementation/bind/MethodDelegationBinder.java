package net.bytebuddy.implementation.bind;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bind.annotation.BindingPriority;
import net.bytebuddy.implementation.bytecode.Removal;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface MethodDelegationBinder {
   Record compile(MethodDescription var1);

   public interface AmbiguityResolver {
      AmbiguityResolver DEFAULT = new Compound(new AmbiguityResolver[]{BindingPriority.Resolver.INSTANCE, DeclaringTypeResolver.INSTANCE, ArgumentTypeResolver.INSTANCE, MethodNameEqualityResolver.INSTANCE, ParameterLengthResolver.INSTANCE});

      Resolution resolve(MethodDescription var1, MethodBinding var2, MethodBinding var3);

      @HashCodeAndEqualsPlugin.Enhance
      public static class Compound implements AmbiguityResolver {
         private final List<AmbiguityResolver> ambiguityResolvers;

         public Compound(List<? extends AmbiguityResolver> var1) {
            this.ambiguityResolvers = new ArrayList();
            Iterator var3 = var1.iterator();

            while(var3.hasNext()) {
               AmbiguityResolver var2 = (AmbiguityResolver)var3.next();
               if (var2 instanceof Compound) {
                  this.ambiguityResolvers.addAll(((Compound)var2).ambiguityResolvers);
               } else if (!(var2 instanceof NoOp)) {
                  this.ambiguityResolvers.add(var2);
               }
            }

         }

         public Compound(AmbiguityResolver... var1) {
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
               return this.ambiguityResolvers.equals(((Compound)var1).ambiguityResolvers);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.ambiguityResolvers.hashCode();
         }

         public Resolution resolve(MethodDescription var1, MethodBinding var2, MethodBinding var3) {
            Resolution var4 = MethodDelegationBinder.AmbiguityResolver.Resolution.UNKNOWN;

            for(Iterator var5 = this.ambiguityResolvers.iterator(); var4.isUnresolved() && var5.hasNext(); var4 = ((AmbiguityResolver)var5.next()).resolve(var1, var2, var3)) {
            }

            return var4;
         }
      }

      public static enum Directional implements AmbiguityResolver {
         private static final Directional[] $VALUES;
         LEFT,
         RIGHT;

         private final boolean left;

         static {
            Directional var0 = new Directional("LEFT", 0, true);
            LEFT = var0;
            Directional var1 = new Directional("RIGHT", 1, false);
            RIGHT = var1;
            $VALUES = new Directional[]{var0, var1};
         }

         private Directional(boolean var3) {
            this.left = var3;
         }

         public Resolution resolve(MethodDescription var1, MethodBinding var2, MethodBinding var3) {
            Resolution var4;
            if (this.left) {
               var4 = MethodDelegationBinder.AmbiguityResolver.Resolution.LEFT;
            } else {
               var4 = MethodDelegationBinder.AmbiguityResolver.Resolution.RIGHT;
            }

            return var4;
         }
      }

      public static enum NoOp implements AmbiguityResolver {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public Resolution resolve(MethodDescription var1, MethodBinding var2, MethodBinding var3) {
            return MethodDelegationBinder.AmbiguityResolver.Resolution.UNKNOWN;
         }
      }

      public static enum Resolution {
         private static final Resolution[] $VALUES;
         AMBIGUOUS,
         LEFT,
         RIGHT,
         UNKNOWN;

         private final boolean unresolved;

         static {
            Resolution var3 = new Resolution("UNKNOWN", 0, true);
            UNKNOWN = var3;
            Resolution var1 = new Resolution("LEFT", 1, false);
            LEFT = var1;
            Resolution var0 = new Resolution("RIGHT", 2, false);
            RIGHT = var0;
            Resolution var2 = new Resolution("AMBIGUOUS", 3, true);
            AMBIGUOUS = var2;
            $VALUES = new Resolution[]{var3, var1, var0, var2};
         }

         private Resolution(boolean var3) {
            this.unresolved = var3;
         }

         public boolean isUnresolved() {
            return this.unresolved;
         }

         public Resolution merge(Resolution var1) {
            int var2 = null.$SwitchMap$net$bytebuddy$implementation$bind$MethodDelegationBinder$AmbiguityResolver$Resolution[this.ordinal()];
            if (var2 != 1 && var2 != 2) {
               if (var2 != 3) {
                  if (var2 == 4) {
                     return var1;
                  } else {
                     throw new AssertionError();
                  }
               } else {
                  return AMBIGUOUS;
               }
            } else {
               if (var1 != UNKNOWN && var1 != this) {
                  var1 = AMBIGUOUS;
               } else {
                  var1 = this;
               }

               return var1;
            }
         }
      }
   }

   public interface BindingResolver {
      MethodBinding resolve(AmbiguityResolver var1, MethodDescription var2, List<MethodBinding> var3);

      public static enum Default implements BindingResolver {
         private static final Default[] $VALUES;
         INSTANCE;

         private static final int LEFT = 0;
         private static final int ONLY = 0;
         private static final int RIGHT = 1;

         static {
            Default var0 = new Default("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Default[]{var0};
         }

         private MethodBinding doResolve(AmbiguityResolver var1, MethodDescription var2, List<MethodBinding> var3) {
            int var4 = var3.size();
            if (var4 != 1) {
               MethodBinding var5;
               StringBuilder var7;
               MethodBinding var8;
               if (var4 != 2) {
                  MethodBinding var6 = (MethodBinding)var3.get(0);
                  var5 = (MethodBinding)var3.get(1);
                  var4 = null.$SwitchMap$net$bytebuddy$implementation$bind$MethodDelegationBinder$AmbiguityResolver$Resolution[var1.resolve(var2, var6, var5).ordinal()];
                  if (var4 != 1) {
                     if (var4 != 2) {
                        if (var4 != 3 && var4 != 4) {
                           var7 = new StringBuilder();
                           var7.append("Unexpected amount of targets: ");
                           var7.append(var3.size());
                           throw new IllegalStateException(var7.toString());
                        } else {
                           var3.remove(1);
                           var3.remove(0);
                           var8 = this.doResolve(var1, var2, var3);
                           var4 = null.$SwitchMap$net$bytebuddy$implementation$bind$MethodDelegationBinder$AmbiguityResolver$Resolution[var1.resolve(var2, var6, var8).merge(var1.resolve(var2, var5, var8)).ordinal()];
                           if (var4 != 1) {
                              if (var4 == 2) {
                                 return var8;
                              }

                              if (var4 != 3 && var4 != 4) {
                                 throw new AssertionError();
                              }
                           }

                           var7 = new StringBuilder();
                           var7.append("Cannot resolve ambiguous delegation of ");
                           var7.append(var2);
                           var7.append(" to ");
                           var7.append(var6.getTarget());
                           var7.append(" or ");
                           var7.append(var5.getTarget());
                           throw new IllegalArgumentException(var7.toString());
                        }
                     } else {
                        var3.remove(0);
                        return this.doResolve(var1, var2, var3);
                     }
                  } else {
                     var3.remove(1);
                     return this.doResolve(var1, var2, var3);
                  }
               } else {
                  var5 = (MethodBinding)var3.get(0);
                  var8 = (MethodBinding)var3.get(1);
                  var4 = null.$SwitchMap$net$bytebuddy$implementation$bind$MethodDelegationBinder$AmbiguityResolver$Resolution[var1.resolve(var2, var5, var8).ordinal()];
                  if (var4 != 1) {
                     if (var4 != 2) {
                        if (var4 != 3 && var4 != 4) {
                           throw new AssertionError();
                        } else {
                           var7 = new StringBuilder();
                           var7.append("Cannot resolve ambiguous delegation of ");
                           var7.append(var2);
                           var7.append(" to ");
                           var7.append(var5.getTarget());
                           var7.append(" or ");
                           var7.append(var8.getTarget());
                           throw new IllegalArgumentException(var7.toString());
                        }
                     } else {
                        return var8;
                     }
                  } else {
                     return var5;
                  }
               }
            } else {
               return (MethodBinding)var3.get(0);
            }
         }

         public MethodBinding resolve(AmbiguityResolver var1, MethodDescription var2, List<MethodBinding> var3) {
            return this.doResolve(var1, var2, new ArrayList(var3));
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class StreamWriting implements BindingResolver {
         private final BindingResolver delegate;
         private final PrintStream printStream;

         public StreamWriting(BindingResolver var1, PrintStream var2) {
            this.delegate = var1;
            this.printStream = var2;
         }

         public static BindingResolver toSystemError() {
            return toSystemError(MethodDelegationBinder.BindingResolver.Default.INSTANCE);
         }

         public static BindingResolver toSystemError(BindingResolver var0) {
            return new StreamWriting(var0, System.err);
         }

         public static BindingResolver toSystemOut() {
            return toSystemOut(MethodDelegationBinder.BindingResolver.Default.INSTANCE);
         }

         public static BindingResolver toSystemOut(BindingResolver var0) {
            return new StreamWriting(var0, System.out);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               BindingResolver var2 = this.delegate;
               StreamWriting var3 = (StreamWriting)var1;
               if (!var2.equals(var3.delegate)) {
                  return false;
               } else {
                  return this.printStream.equals(var3.printStream);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.printStream.hashCode();
         }

         public MethodBinding resolve(AmbiguityResolver var1, MethodDescription var2, List<MethodBinding> var3) {
            MethodBinding var5 = this.delegate.resolve(var1, var2, var3);
            PrintStream var4 = this.printStream;
            StringBuilder var6 = new StringBuilder();
            var6.append("Binding ");
            var6.append(var2);
            var6.append(" as delegation to ");
            var6.append(var5.getTarget());
            var4.println(var6.toString());
            return var5;
         }
      }

      public static enum Unique implements BindingResolver {
         private static final Unique[] $VALUES;
         INSTANCE;

         private static final int ONLY = 0;

         static {
            Unique var0 = new Unique("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Unique[]{var0};
         }

         public MethodBinding resolve(AmbiguityResolver var1, MethodDescription var2, List<MethodBinding> var3) {
            if (var3.size() == 1) {
               return (MethodBinding)var3.get(0);
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append(var2);
               var4.append(" allowed for more than one binding: ");
               var4.append(var3);
               throw new IllegalStateException(var4.toString());
            }
         }
      }
   }

   public interface MethodBinding extends StackManipulation {
      MethodDescription getTarget();

      @MaybeNull
      Integer getTargetParameterIndex(Object var1);

      public static class Builder {
         private final MethodDescription candidate;
         private final MethodInvoker methodInvoker;
         private int nextParameterIndex;
         private final List<StackManipulation> parameterStackManipulations;
         private final LinkedHashMap<Object, Integer> registeredTargetIndices;

         public Builder(MethodInvoker var1, MethodDescription var2) {
            this.methodInvoker = var1;
            this.candidate = var2;
            this.parameterStackManipulations = new ArrayList(var2.getParameters().size());
            this.registeredTargetIndices = new LinkedHashMap();
            this.nextParameterIndex = 0;
         }

         public boolean append(ParameterBinding<?> var1) {
            this.parameterStackManipulations.add(var1);
            LinkedHashMap var4 = this.registeredTargetIndices;
            Object var5 = var1.getIdentificationToken();
            int var2 = this.nextParameterIndex++;
            boolean var3;
            if (var4.put(var5, var2) == null) {
               var3 = true;
            } else {
               var3 = false;
            }

            return var3;
         }

         public MethodBinding build(StackManipulation var1) {
            if (this.candidate.getParameters().size() == this.nextParameterIndex) {
               MethodDescription var2 = this.candidate;
               return new Build(var2, this.registeredTargetIndices, this.methodInvoker.invoke(var2), this.parameterStackManipulations, var1);
            } else {
               throw new IllegalStateException("The number of parameters bound does not equal the target's number of parameters");
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Build implements MethodBinding {
            private final StackManipulation methodInvocation;
            private final List<StackManipulation> parameterStackManipulations;
            private final Map<?, Integer> registeredTargetIndices;
            private final MethodDescription target;
            private final StackManipulation terminatingStackManipulation;

            protected Build(MethodDescription var1, Map<?, Integer> var2, StackManipulation var3, List<StackManipulation> var4, StackManipulation var5) {
               this.target = var1;
               this.registeredTargetIndices = new HashMap(var2);
               this.methodInvocation = var3;
               this.parameterStackManipulations = new ArrayList(var4);
               this.terminatingStackManipulation = var5;
            }

            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               return (new StackManipulation.Compound(CompoundList.of(this.parameterStackManipulations, Arrays.asList(this.methodInvocation, this.terminatingStackManipulation)))).apply(var1, var2);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  MethodDescription var2 = this.target;
                  Build var3 = (Build)var1;
                  if (!var2.equals(var3.target)) {
                     return false;
                  } else if (!this.registeredTargetIndices.equals(var3.registeredTargetIndices)) {
                     return false;
                  } else if (!this.methodInvocation.equals(var3.methodInvocation)) {
                     return false;
                  } else if (!this.parameterStackManipulations.equals(var3.parameterStackManipulations)) {
                     return false;
                  } else {
                     return this.terminatingStackManipulation.equals(var3.terminatingStackManipulation);
                  }
               }
            }

            public MethodDescription getTarget() {
               return this.target;
            }

            @MaybeNull
            public Integer getTargetParameterIndex(Object var1) {
               return (Integer)this.registeredTargetIndices.get(var1);
            }

            public int hashCode() {
               return ((((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.registeredTargetIndices.hashCode()) * 31 + this.methodInvocation.hashCode()) * 31 + this.parameterStackManipulations.hashCode()) * 31 + this.terminatingStackManipulation.hashCode();
            }

            public boolean isValid() {
               boolean var1;
               if (this.methodInvocation.isValid() && this.terminatingStackManipulation.isValid()) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               for(Iterator var2 = this.parameterStackManipulations.iterator(); var1 && var2.hasNext(); var1 = ((StackManipulation)var2.next()).isValid()) {
               }

               return var1;
            }
         }
      }

      public static enum Illegal implements MethodBinding {
         private static final Illegal[] $VALUES;
         INSTANCE;

         static {
            Illegal var0 = new Illegal("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Illegal[]{var0};
         }

         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            throw new IllegalStateException("Cannot delegate to an unbound method");
         }

         public MethodDescription getTarget() {
            throw new IllegalStateException("Method is not bound");
         }

         public Integer getTargetParameterIndex(Object var1) {
            throw new IllegalStateException("Method is not bound");
         }

         public boolean isValid() {
            return false;
         }
      }
   }

   public interface MethodInvoker {
      StackManipulation invoke(MethodDescription var1);

      public static enum Simple implements MethodInvoker {
         private static final Simple[] $VALUES;
         INSTANCE;

         static {
            Simple var0 = new Simple("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Simple[]{var0};
         }

         public StackManipulation invoke(MethodDescription var1) {
            return MethodInvocation.invoke(var1);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Virtual implements MethodInvoker {
         private final TypeDescription typeDescription;

         public Virtual(TypeDescription var1) {
            this.typeDescription = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.typeDescription.equals(((Virtual)var1).typeDescription);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
         }

         public StackManipulation invoke(MethodDescription var1) {
            return MethodInvocation.invoke(var1).virtual(this.typeDescription);
         }
      }
   }

   public interface ParameterBinding<T> extends StackManipulation {
      T getIdentificationToken();

      @HashCodeAndEqualsPlugin.Enhance
      public static class Anonymous implements ParameterBinding<Object> {
         @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
         private final Object anonymousToken;
         private final StackManipulation delegate;

         public Anonymous(StackManipulation var1) {
            this.delegate = var1;
            this.anonymousToken = new Object();
         }

         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            return this.delegate.apply(var1, var2);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.delegate.equals(((Anonymous)var1).delegate);
            }
         }

         public Object getIdentificationToken() {
            return this.anonymousToken;
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.delegate.hashCode();
         }

         public boolean isValid() {
            return this.delegate.isValid();
         }
      }

      public static enum Illegal implements ParameterBinding<Void> {
         private static final Illegal[] $VALUES;
         INSTANCE;

         static {
            Illegal var0 = new Illegal("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Illegal[]{var0};
         }

         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            throw new IllegalStateException("An illegal parameter binding must not be applied");
         }

         public Void getIdentificationToken() {
            throw new IllegalStateException("An illegal binding does not define an identification token");
         }

         public boolean isValid() {
            return false;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Unique<T> implements ParameterBinding<T> {
         private final StackManipulation delegate;
         private final T identificationToken;

         public Unique(StackManipulation var1, T var2) {
            this.delegate = var1;
            this.identificationToken = var2;
         }

         public static <S> Unique<S> of(StackManipulation var0, S var1) {
            return new Unique(var0, var1);
         }

         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            return this.delegate.apply(var1, var2);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               Object var2 = this.identificationToken;
               Unique var3 = (Unique)var1;
               if (!var2.equals(var3.identificationToken)) {
                  return false;
               } else {
                  return this.delegate.equals(var3.delegate);
               }
            }
         }

         public T getIdentificationToken() {
            return this.identificationToken;
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.identificationToken.hashCode()) * 31 + this.delegate.hashCode();
         }

         public boolean isValid() {
            return this.delegate.isValid();
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Processor implements Record {
      private final AmbiguityResolver ambiguityResolver;
      private final BindingResolver bindingResolver;
      private final List<? extends Record> records;

      public Processor(List<? extends Record> var1, AmbiguityResolver var2, BindingResolver var3) {
         this.records = var1;
         this.ambiguityResolver = var2;
         this.bindingResolver = var3;
      }

      public MethodBinding bind(Implementation.Target var1, MethodDescription var2, TerminationHandler var3, MethodInvoker var4, Assigner var5) {
         ArrayList var7 = new ArrayList();
         Iterator var6 = this.records.iterator();

         while(var6.hasNext()) {
            MethodBinding var8 = ((Record)var6.next()).bind(var1, var2, var3, var4, var5);
            if (var8.isValid()) {
               var7.add(var8);
            }
         }

         if (!var7.isEmpty()) {
            return this.bindingResolver.resolve(this.ambiguityResolver, var2, var7);
         } else {
            StringBuilder var9 = new StringBuilder();
            var9.append("None of ");
            var9.append(this.records);
            var9.append(" allows for delegation from ");
            var9.append(var2);
            throw new IllegalArgumentException(var9.toString());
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
            List var2 = this.records;
            Processor var3 = (Processor)var1;
            if (!var2.equals(var3.records)) {
               return false;
            } else if (!this.ambiguityResolver.equals(var3.ambiguityResolver)) {
               return false;
            } else {
               return this.bindingResolver.equals(var3.bindingResolver);
            }
         }
      }

      public int hashCode() {
         return ((this.getClass().hashCode() * 31 + this.records.hashCode()) * 31 + this.ambiguityResolver.hashCode()) * 31 + this.bindingResolver.hashCode();
      }
   }

   public interface Record {
      MethodBinding bind(Implementation.Target var1, MethodDescription var2, TerminationHandler var3, MethodInvoker var4, Assigner var5);

      public static enum Illegal implements Record {
         private static final Illegal[] $VALUES;
         INSTANCE;

         static {
            Illegal var0 = new Illegal("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Illegal[]{var0};
         }

         public MethodBinding bind(Implementation.Target var1, MethodDescription var2, TerminationHandler var3, MethodInvoker var4, Assigner var5) {
            return MethodDelegationBinder.MethodBinding.Illegal.INSTANCE;
         }
      }
   }

   public interface TerminationHandler {
      StackManipulation resolve(Assigner var1, Assigner.Typing var2, MethodDescription var3, MethodDescription var4);

      public static enum Default implements TerminationHandler {
         private static final Default[] $VALUES;
         DROPPING,
         RETURNING;

         static {
            Default var0 = new Default("RETURNING", 0) {
               public StackManipulation resolve(Assigner var1, Assigner.Typing var2, MethodDescription var3, MethodDescription var4) {
                  TypeDescription.Generic var5;
                  if (var4.isConstructor()) {
                     var5 = var4.getDeclaringType().asGenericType();
                  } else {
                     var5 = var4.getReturnType();
                  }

                  return new StackManipulation.Compound(new StackManipulation[]{var1.assign(var5, var3.getReturnType(), var2), MethodReturn.of(var3.getReturnType())});
               }
            };
            RETURNING = var0;
            Default var1 = new Default("DROPPING", 1) {
               public StackManipulation resolve(Assigner var1, Assigner.Typing var2, MethodDescription var3, MethodDescription var4) {
                  Object var5;
                  if (var4.isConstructor()) {
                     var5 = var4.getDeclaringType();
                  } else {
                     var5 = var4.getReturnType();
                  }

                  return Removal.of((TypeDefinition)var5);
               }
            };
            DROPPING = var1;
            $VALUES = new Default[]{var0, var1};
         }

         private Default() {
         }

         // $FF: synthetic method
         Default(Object var3) {
            this();
         }
      }
   }
}
