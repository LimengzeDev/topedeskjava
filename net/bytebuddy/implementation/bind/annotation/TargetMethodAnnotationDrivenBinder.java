package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.scaffold.FieldLocator;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import net.bytebuddy.utility.ConstantValue;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class TargetMethodAnnotationDrivenBinder implements MethodDelegationBinder {
   private final DelegationProcessor delegationProcessor;

   protected TargetMethodAnnotationDrivenBinder(DelegationProcessor var1) {
      this.delegationProcessor = var1;
   }

   public static MethodDelegationBinder of(List<? extends ParameterBinder<?>> var0) {
      return new TargetMethodAnnotationDrivenBinder(TargetMethodAnnotationDrivenBinder.DelegationProcessor.of(var0));
   }

   public MethodDelegationBinder.Record compile(MethodDescription var1) {
      if (IgnoreForBinding.Verifier.check(var1)) {
         return MethodDelegationBinder.Record.Illegal.INSTANCE;
      } else {
         ArrayList var3 = new ArrayList(var1.getParameters().size());
         Iterator var2 = var1.getParameters().iterator();

         while(var2.hasNext()) {
            ParameterDescription var4 = (ParameterDescription)var2.next();
            var3.add(this.delegationProcessor.prepare(var4));
         }

         return new Record(var1, var3, RuntimeType.Verifier.check(var1));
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
         return this.delegationProcessor.equals(((TargetMethodAnnotationDrivenBinder)var1).delegationProcessor);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.delegationProcessor.hashCode();
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class DelegationProcessor {
      private final Map<? extends TypeDescription, ? extends ParameterBinder<?>> parameterBinders;

      protected DelegationProcessor(Map<? extends TypeDescription, ? extends ParameterBinder<?>> var1) {
         this.parameterBinders = var1;
      }

      protected static DelegationProcessor of(List<? extends ParameterBinder<?>> var0) {
         HashMap var1 = new HashMap();
         Iterator var2 = var0.iterator();

         ParameterBinder var3;
         do {
            if (!var2.hasNext()) {
               return new DelegationProcessor(var1);
            }

            var3 = (ParameterBinder)var2.next();
         } while(var1.put(TypeDescription.ForLoadedType.of(var3.getHandledType()), var3) == null);

         StringBuilder var4 = new StringBuilder();
         var4.append("Attempt to bind two handlers to ");
         var4.append(var3.getHandledType());
         throw new IllegalArgumentException(var4.toString());
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.parameterBinders.equals(((DelegationProcessor)var1).parameterBinders);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.parameterBinders.hashCode();
      }

      protected Handler prepare(ParameterDescription var1) {
         Assigner.Typing var3 = RuntimeType.Verifier.check(var1);
         Object var2 = new Handler.Unbound(var1, var3);
         Iterator var4 = var1.getDeclaredAnnotations().iterator();

         while(var4.hasNext()) {
            AnnotationDescription var6 = (AnnotationDescription)var4.next();
            ParameterBinder var5 = (ParameterBinder)this.parameterBinders.get(var6.getAnnotationType());
            if (var5 != null && ((Handler)var2).isBound()) {
               throw new IllegalStateException("Ambiguous binding for parameter annotated with two handled annotation types");
            }

            if (var5 != null) {
               var2 = TargetMethodAnnotationDrivenBinder.DelegationProcessor.Handler.Bound.of(var1, var5, var6, var3);
            }
         }

         return (Handler)var2;
      }

      protected interface Handler {
         MethodDelegationBinder.ParameterBinding<?> bind(MethodDescription var1, Implementation.Target var2, Assigner var3);

         boolean isBound();

         @HashCodeAndEqualsPlugin.Enhance
         public static class Bound<T extends Annotation> implements Handler {
            private final AnnotationDescription.Loadable<T> annotation;
            private final ParameterBinder<T> parameterBinder;
            private final ParameterDescription target;
            private final Assigner.Typing typing;

            protected Bound(ParameterDescription var1, ParameterBinder<T> var2, AnnotationDescription.Loadable<T> var3, Assigner.Typing var4) {
               this.target = var1;
               this.parameterBinder = var2;
               this.annotation = var3;
               this.typing = var4;
            }

            protected static Handler of(ParameterDescription var0, ParameterBinder<?> var1, AnnotationDescription var2, Assigner.Typing var3) {
               return new Bound(var0, var1, var2.prepare(var1.getHandledType()), var3);
            }

            public MethodDelegationBinder.ParameterBinding<?> bind(MethodDescription var1, Implementation.Target var2, Assigner var3) {
               return this.parameterBinder.bind(this.annotation, var1, this.target, var2, var3, this.typing);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Assigner.Typing var2 = this.typing;
                  Bound var3 = (Bound)var1;
                  if (!var2.equals(var3.typing)) {
                     return false;
                  } else if (!this.target.equals(var3.target)) {
                     return false;
                  } else if (!this.parameterBinder.equals(var3.parameterBinder)) {
                     return false;
                  } else {
                     return this.annotation.equals(var3.annotation);
                  }
               }
            }

            public int hashCode() {
               return (((this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.parameterBinder.hashCode()) * 31 + this.annotation.hashCode()) * 31 + this.typing.hashCode();
            }

            public boolean isBound() {
               return true;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Unbound implements Handler {
            private final ParameterDescription target;
            private final Assigner.Typing typing;

            protected Unbound(ParameterDescription var1, Assigner.Typing var2) {
               this.target = var1;
               this.typing = var2;
            }

            public MethodDelegationBinder.ParameterBinding<?> bind(MethodDescription var1, Implementation.Target var2, Assigner var3) {
               return Argument.Binder.INSTANCE.bind(AnnotationDescription.ForLoadedAnnotation.of(new DefaultArgument(this.target.getIndex())), var1, this.target, var2, var3, this.typing);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Assigner.Typing var2 = this.typing;
                  Unbound var3 = (Unbound)var1;
                  if (!var2.equals(var3.typing)) {
                     return false;
                  } else {
                     return this.target.equals(var3.target);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.typing.hashCode();
            }

            public boolean isBound() {
               return false;
            }

            protected static class DefaultArgument implements Argument {
               private static final String BINDING_MECHANIC = "bindingMechanic";
               private static final String VALUE = "value";
               private final int parameterIndex;

               protected DefaultArgument(int var1) {
                  this.parameterIndex = var1;
               }

               public Class<Argument> annotationType() {
                  return Argument.class;
               }

               public Argument.BindingMechanic bindingMechanic() {
                  return Argument.BindingMechanic.UNIQUE;
               }

               public boolean equals(@MaybeNull Object var1) {
                  boolean var2;
                  if (this == var1 || var1 instanceof Argument && this.parameterIndex == ((Argument)var1).value()) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  return var2;
               }

               public int hashCode() {
                  return (Argument.BindingMechanic.UNIQUE.hashCode() ^ 1957906263) + (this.parameterIndex ^ 1335633679);
               }

               public String toString() {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("@");
                  var1.append(Argument.class.getName());
                  var1.append("(bindingMechanic=");
                  var1.append(Argument.BindingMechanic.UNIQUE);
                  var1.append(", value=");
                  var1.append(this.parameterIndex);
                  var1.append(")");
                  return var1.toString();
               }

               public int value() {
                  return this.parameterIndex;
               }
            }
         }
      }
   }

   public interface ParameterBinder<T extends Annotation> {
      List<ParameterBinder<?>> DEFAULTS = Collections.unmodifiableList(Arrays.asList(Argument.Binder.INSTANCE, AllArguments.Binder.INSTANCE, Origin.Binder.INSTANCE, This.Binder.INSTANCE, Super.Binder.INSTANCE, net.bytebuddy.implementation.bind.annotation.Default.Binder.INSTANCE, SuperCall.Binder.INSTANCE, SuperCallHandle.Binder.INSTANCE, DefaultCall.Binder.INSTANCE, DefaultCallHandle.Binder.INSTANCE, SuperMethod.Binder.INSTANCE, SuperMethodHandle.Binder.INSTANCE, DefaultMethod.Binder.INSTANCE, DefaultMethodHandle.Binder.INSTANCE, FieldValue.Binder.INSTANCE, FieldGetterHandle.Binder.INSTANCE, FieldSetterHandle.Binder.INSTANCE, StubValue.Binder.INSTANCE, Empty.Binder.INSTANCE));

      MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<T> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6);

      Class<T> getHandledType();

      public abstract static class ForFieldBinding<S extends Annotation> implements ParameterBinder<S> {
         protected static final String BEAN_PROPERTY = "";

         public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<S> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
            if (!this.declaringType(var1).represents(Void.TYPE)) {
               if (this.declaringType(var1).isPrimitive() || this.declaringType(var1).isArray()) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("A primitive type or array type cannot declare a field: ");
                  var8.append(var2);
                  throw new IllegalStateException(var8.toString());
               }

               if (!var4.getInstrumentedType().isAssignableTo(this.declaringType(var1))) {
                  return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
               }
            }

            Object var9;
            if (this.declaringType(var1).represents(Void.TYPE)) {
               var9 = new FieldLocator.ForClassHierarchy(var4.getInstrumentedType());
            } else {
               var9 = new FieldLocator.ForExactType(this.declaringType(var1), var4.getInstrumentedType());
            }

            FieldLocator.Resolution var10;
            if (this.fieldName(var1).equals("")) {
               var10 = FieldLocator.Resolution.Simple.ofBeanAccessor((FieldLocator)var9, var2);
            } else {
               var10 = ((FieldLocator)var9).locate(this.fieldName(var1));
            }

            Object var7;
            if (!var10.isResolved() || var2.isStatic() && !var10.getField().isStatic()) {
               var7 = MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
            } else {
               var7 = this.bind(var10.getField(), var1, var2, var3, var4, var5);
            }

            return (MethodDelegationBinder.ParameterBinding)var7;
         }

         protected abstract MethodDelegationBinder.ParameterBinding<?> bind(FieldDescription var1, AnnotationDescription.Loadable<S> var2, MethodDescription var3, ParameterDescription var4, Implementation.Target var5, Assigner var6);

         protected abstract TypeDescription declaringType(AnnotationDescription.Loadable<S> var1);

         protected abstract String fieldName(AnnotationDescription.Loadable<S> var1);
      }

      public abstract static class ForFixedValue<S extends Annotation> implements ParameterBinder<S> {
         @MaybeNull
         protected abstract Object bind(AnnotationDescription.Loadable<S> var1, MethodDescription var2, ParameterDescription var3);

         public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<S> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
            Object var7 = this.bind(var1, var2, var3);
            if (var7 == null) {
               return new MethodDelegationBinder.ParameterBinding.Anonymous(DefaultValue.of(var3.getType()));
            } else {
               ConstantValue var8 = ConstantValue.Simple.wrap(var7);
               return new MethodDelegationBinder.ParameterBinding.Anonymous(new StackManipulation.Compound(new StackManipulation[]{var8.toStackManipulation(), var5.assign(var8.getTypeDescription().asGenericType(), var3.getType(), var6)}));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class OfConstant<U extends Annotation> extends ForFixedValue<U> {
            private final Class<U> type;
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            @MaybeNull
            private final Object value;

            protected OfConstant(Class<U> var1, @MaybeNull Object var2) {
               this.type = var1;
               this.value = var2;
            }

            public static <V extends Annotation> ParameterBinder<V> of(Class<V> var0, @MaybeNull Object var1) {
               return new OfConstant(var0, var1);
            }

            @MaybeNull
            protected Object bind(AnnotationDescription.Loadable<U> var1, MethodDescription var2, ParameterDescription var3) {
               return this.value;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Class var2 = this.type;
                  OfConstant var3 = (OfConstant)var1;
                  if (!var2.equals(var3.type)) {
                     return false;
                  } else {
                     Object var4 = this.value;
                     var1 = var3.value;
                     if (var1 != null) {
                        if (var4 == null) {
                           return false;
                        }

                        if (!var4.equals(var1)) {
                           return false;
                        }
                     } else if (var4 != null) {
                        return false;
                     }

                     return true;
                  }
               }
            }

            public Class<U> getHandledType() {
               return this.type;
            }

            public int hashCode() {
               int var2 = (this.getClass().hashCode() * 31 + this.type.hashCode()) * 31;
               Object var3 = this.value;
               int var1 = var2;
               if (var3 != null) {
                  var1 = var2 + var3.hashCode();
               }

               return var1;
            }
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class Record implements MethodDelegationBinder.Record {
      private final MethodDescription candidate;
      private final List<DelegationProcessor.Handler> handlers;
      private final Assigner.Typing typing;

      protected Record(MethodDescription var1, List<DelegationProcessor.Handler> var2, Assigner.Typing var3) {
         this.candidate = var1;
         this.handlers = var2;
         this.typing = var3;
      }

      public MethodDelegationBinder.MethodBinding bind(Implementation.Target var1, MethodDescription var2, MethodDelegationBinder.TerminationHandler var3, MethodDelegationBinder.MethodInvoker var4, Assigner var5) {
         if (!this.candidate.isAccessibleTo(var1.getInstrumentedType())) {
            return MethodDelegationBinder.MethodBinding.Illegal.INSTANCE;
         } else {
            StackManipulation var8 = var3.resolve(var5, this.typing, var2, this.candidate);
            if (!var8.isValid()) {
               return MethodDelegationBinder.MethodBinding.Illegal.INSTANCE;
            } else {
               MethodDelegationBinder.MethodBinding.Builder var9 = new MethodDelegationBinder.MethodBinding.Builder(var4, this.candidate);
               Iterator var7 = this.handlers.iterator();

               MethodDelegationBinder.ParameterBinding var6;
               do {
                  if (!var7.hasNext()) {
                     return var9.build(var8);
                  }

                  var6 = ((DelegationProcessor.Handler)var7.next()).bind(var2, var1, var5);
               } while(var6.isValid() && var9.append(var6));

               return MethodDelegationBinder.MethodBinding.Illegal.INSTANCE;
            }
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
            Assigner.Typing var2 = this.typing;
            Record var3 = (Record)var1;
            if (!var2.equals(var3.typing)) {
               return false;
            } else if (!this.candidate.equals(var3.candidate)) {
               return false;
            } else {
               return this.handlers.equals(var3.handlers);
            }
         }
      }

      public int hashCode() {
         return ((this.getClass().hashCode() * 31 + this.candidate.hashCode()) * 31 + this.handlers.hashCode()) * 31 + this.typing.hashCode();
      }

      public String toString() {
         return this.candidate.toString();
      }
   }
}
