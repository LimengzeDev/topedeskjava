package net.bytebuddy.implementation.bind.annotation;

import java.io.Serializable;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.MethodAccessorFactory;
import net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface Pipe {
   boolean serializableProxy() default false;

   @HashCodeAndEqualsPlugin.Enhance
   public static class Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<Pipe> {
      private static final MethodDescription.InDefinedShape SERIALIZABLE_PROXY = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Pipe.class).getDeclaredMethods().filter(ElementMatchers.named("serializableProxy"))).getOnly();
      private final MethodDescription forwardingMethod;

      protected Binder(MethodDescription var1) {
         this.forwardingMethod = var1;
      }

      public static TargetMethodAnnotationDrivenBinder.ParameterBinder<Pipe> install(Class<?> var0) {
         return install(TypeDescription.ForLoadedType.of(var0));
      }

      public static TargetMethodAnnotationDrivenBinder.ParameterBinder<Pipe> install(TypeDescription var0) {
         return new Binder(onlyMethod(var0));
      }

      private static MethodDescription onlyMethod(TypeDescription var0) {
         StringBuilder var1;
         if (var0.isInterface()) {
            if (var0.getInterfaces().isEmpty()) {
               if (var0.isPublic()) {
                  MethodList var3 = (MethodList)var0.getDeclaredMethods().filter(ElementMatchers.isAbstract());
                  if (var3.size() == 1) {
                     MethodDescription var2 = (MethodDescription)var3.getOnly();
                     if (var2.getReturnType().asErasure().represents(Object.class)) {
                        if (var2.getParameters().size() == 1 && ((ParameterDescription)var2.getParameters().getOnly()).getType().asErasure().represents(Object.class)) {
                           return var2;
                        } else {
                           var1 = new StringBuilder();
                           var1.append(var2);
                           var1.append(" does not take a single Object-typed argument");
                           throw new IllegalArgumentException(var1.toString());
                        }
                     } else {
                        var1 = new StringBuilder();
                        var1.append(var2);
                        var1.append(" does not return an Object-type");
                        throw new IllegalArgumentException(var1.toString());
                     }
                  } else {
                     var1 = new StringBuilder();
                     var1.append(var0);
                     var1.append(" must declare exactly one abstract method");
                     throw new IllegalArgumentException(var1.toString());
                  }
               } else {
                  var1 = new StringBuilder();
                  var1.append(var0);
                  var1.append(" is mot public");
                  throw new IllegalArgumentException(var1.toString());
               }
            } else {
               var1 = new StringBuilder();
               var1.append(var0);
               var1.append(" must not extend other interfaces");
               throw new IllegalArgumentException(var1.toString());
            }
         } else {
            var1 = new StringBuilder();
            var1.append(var0);
            var1.append(" is not an interface");
            throw new IllegalArgumentException(var1.toString());
         }
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<Pipe> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         if (var3.getType().asErasure().equals(this.forwardingMethod.getDeclaringType())) {
            return (MethodDelegationBinder.ParameterBinding)(var2.isStatic() ? MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE : new MethodDelegationBinder.ParameterBinding.Anonymous(new RedirectionProxy(this.forwardingMethod.getDeclaringType().asErasure(), var2, var5, (Boolean)var1.getValue(SERIALIZABLE_PROXY).resolve(Boolean.class))));
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("Illegal use of @Pipe for ");
            var7.append(var3);
            var7.append(" which was installed for ");
            var7.append(this.forwardingMethod.getDeclaringType());
            throw new IllegalStateException(var7.toString());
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
            return this.forwardingMethod.equals(((Binder)var1).forwardingMethod);
         }
      }

      public Class<Pipe> getHandledType() {
         return Pipe.class;
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.forwardingMethod.hashCode();
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class RedirectionProxy extends StackManipulation.AbstractBase implements AuxiliaryType {
         private static final String FIELD_NAME_PREFIX = "argument";
         private final Assigner assigner;
         private final TypeDescription forwardingType;
         private final boolean serializableProxy;
         private final MethodDescription sourceMethod;

         protected RedirectionProxy(TypeDescription var1, MethodDescription var2, Assigner var3, boolean var4) {
            this.forwardingType = var1;
            this.sourceMethod = var2;
            this.assigner = var3;
            this.serializableProxy = var4;
         }

         private static LinkedHashMap<String, TypeDescription> extractFields(MethodDescription var0) {
            TypeList var2 = var0.getParameters().asTypeList().asErasures();
            LinkedHashMap var4 = new LinkedHashMap();
            Iterator var3 = var2.iterator();

            for(int var1 = 0; var3.hasNext(); ++var1) {
               TypeDescription var5 = (TypeDescription)var3.next();
               var4.put(fieldName(var1), var5);
            }

            return var4;
         }

         private static String fieldName(int var0) {
            StringBuilder var1 = new StringBuilder();
            var1.append("argument");
            var1.append(var0);
            return var1.toString();
         }

         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            TypeDescription var3 = var2.register(this);
            return (new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(var3), Duplication.SINGLE, MethodVariableAccess.allArgumentsOf(this.sourceMethod), MethodInvocation.invoke((MethodDescription.InDefinedShape)((MethodList)var3.getDeclaredMethods().filter(ElementMatchers.isConstructor())).getOnly())})).apply(var1, var2);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.serializableProxy;
               RedirectionProxy var3 = (RedirectionProxy)var1;
               if (var2 != var3.serializableProxy) {
                  return false;
               } else if (!this.forwardingType.equals(var3.forwardingType)) {
                  return false;
               } else if (!this.sourceMethod.equals(var3.sourceMethod)) {
                  return false;
               } else {
                  return this.assigner.equals(var3.assigner);
               }
            }
         }

         public String getSuffix() {
            StringBuilder var2 = new StringBuilder();
            var2.append(RandomString.hashOf(this.forwardingType.hashCode()));
            var2.append(RandomString.hashOf(this.sourceMethod.hashCode()));
            String var1;
            if (this.serializableProxy) {
               var1 = "S";
            } else {
               var1 = "0";
            }

            var2.append(var1);
            return var2.toString();
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.forwardingType.hashCode()) * 31 + this.sourceMethod.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.serializableProxy;
         }

         public DynamicType make(String var1, ClassFileVersion var2, MethodAccessorFactory var3) {
            LinkedHashMap var8 = extractFields(this.sourceMethod);
            DynamicType.Builder var5 = (new ByteBuddy(var2)).with(TypeValidation.DISABLED).subclass(this.forwardingType, ConstructorStrategy.Default.NO_CONSTRUCTORS).name(var1).modifiers(DEFAULT_TYPE_MODIFIER);
            Class[] var4;
            if (this.serializableProxy) {
               var4 = new Class[]{Serializable.class};
            } else {
               var4 = new Class[0];
            }

            Object var6 = var5.implement((Type[])var4).method(ElementMatchers.isAbstract().and(ElementMatchers.isDeclaredBy(this.forwardingType))).intercept(new MethodCall(this.sourceMethod, this.assigner)).defineConstructor(new ModifierContributor.ForMethod[0]).withParameters(var8.values()).intercept(Pipe.Binder.RedirectionProxy.ConstructorCall.INSTANCE);

            Map.Entry var9;
            for(Iterator var7 = var8.entrySet().iterator(); var7.hasNext(); var6 = ((DynamicType.Builder)var6).defineField((String)var9.getKey(), (TypeDefinition)var9.getValue(), Visibility.PRIVATE)) {
               var9 = (Map.Entry)var7.next();
            }

            return ((DynamicType.Builder)var6).make();
         }

         protected static enum ConstructorCall implements Implementation {
            private static final ConstructorCall[] $VALUES;
            INSTANCE;

            private final transient MethodDescription.InDefinedShape objectTypeDefaultConstructor = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isConstructor())).getOnly();

            static {
               ConstructorCall var0 = new ConstructorCall("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ConstructorCall[]{var0};
            }

            public ByteCodeAppender appender(Implementation.Target var1) {
               return new Appender(var1.getInstrumentedType());
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            @HashCodeAndEqualsPlugin.Enhance
            private static class Appender implements ByteCodeAppender {
               private final TypeDescription instrumentedType;

               private Appender(TypeDescription var1) {
                  this.instrumentedType = var1;
               }

               // $FF: synthetic method
               Appender(TypeDescription var1, Object var2) {
                  this(var1);
               }

               public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
                  FieldList var6 = this.instrumentedType.getDeclaredFields();
                  StackManipulation[] var5 = new StackManipulation[var6.size()];
                  Iterator var8 = var6.iterator();

                  for(int var4 = 0; var8.hasNext(); ++var4) {
                     FieldDescription var7 = (FieldDescription)var8.next();
                     var5[var4] = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), MethodVariableAccess.load((ParameterDescription)var3.getParameters().get(var4)), FieldAccess.forField(var7).write()});
                  }

                  return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), MethodInvocation.invoke(Pipe.Binder.RedirectionProxy.ConstructorCall.INSTANCE.objectTypeDefaultConstructor), new StackManipulation.Compound(var5), MethodReturn.VOID})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.instrumentedType.equals(((Appender)var1).instrumentedType);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class MethodCall implements Implementation {
            private final Assigner assigner;
            private final MethodDescription redirectedMethod;

            private MethodCall(MethodDescription var1, Assigner var2) {
               this.redirectedMethod = var1;
               this.assigner = var2;
            }

            // $FF: synthetic method
            MethodCall(MethodDescription var1, Assigner var2, Object var3) {
               this(var1, var2);
            }

            public ByteCodeAppender appender(Implementation.Target var1) {
               if (this.redirectedMethod.isAccessibleTo(var1.getInstrumentedType())) {
                  return new Appender(this, var1.getInstrumentedType());
               } else {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Cannot invoke ");
                  var2.append(this.redirectedMethod);
                  var2.append(" from outside of class via @Pipe proxy");
                  throw new IllegalStateException(var2.toString());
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
                  MethodDescription var2 = this.redirectedMethod;
                  MethodCall var3 = (MethodCall)var1;
                  if (!var2.equals(var3.redirectedMethod)) {
                     return false;
                  } else {
                     return this.assigner.equals(var3.assigner);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.redirectedMethod.hashCode()) * 31 + this.assigner.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            private class Appender implements ByteCodeAppender {
               private final TypeDescription instrumentedType;
               final MethodCall this$0;

               private Appender(MethodCall var1, TypeDescription var2) {
                  this.this$0 = var1;
                  this.instrumentedType = var2;
               }

               // $FF: synthetic method
               Appender(MethodCall var1, TypeDescription var2, Object var3) {
                  this(var1, var2);
               }

               public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
                  FieldList var6 = this.instrumentedType.getDeclaredFields();
                  StackManipulation[] var5 = new StackManipulation[var6.size()];
                  Iterator var8 = var6.iterator();

                  for(int var4 = 0; var8.hasNext(); ++var4) {
                     FieldDescription var7 = (FieldDescription)var8.next();
                     var5[var4] = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), FieldAccess.forField(var7).read()});
                  }

                  return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.REFERENCE.loadFrom(1), this.this$0.assigner.assign(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), this.this$0.redirectedMethod.getDeclaringType().asGenericType(), Assigner.Typing.DYNAMIC), new StackManipulation.Compound(var5), MethodInvocation.invoke(this.this$0.redirectedMethod), this.this$0.assigner.assign(this.this$0.redirectedMethod.getReturnType(), var3.getReturnType(), Assigner.Typing.DYNAMIC), MethodReturn.REFERENCE})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     TypeDescription var2 = this.instrumentedType;
                     Appender var3 = (Appender)var1;
                     if (!var2.equals(var3.instrumentedType)) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.this$0.hashCode();
               }
            }
         }
      }
   }
}
