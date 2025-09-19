package net.bytebuddy.implementation;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.scaffold.FieldLocator;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.ConstantValue;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public abstract class FieldAccessor implements Implementation {
   protected final Assigner assigner;
   protected final FieldLocation fieldLocation;
   protected final Assigner.Typing typing;

   protected FieldAccessor(FieldLocation var1, Assigner var2, Assigner.Typing var3) {
      this.fieldLocation = var1;
      this.assigner = var2;
      this.typing = var3;
   }

   public static AssignerConfigurable of(Field var0) {
      return of((FieldDescription)(new FieldDescription.ForLoadedField(var0)));
   }

   public static AssignerConfigurable of(FieldDescription var0) {
      return new ForImplicitProperty(new FieldLocation.Absolute(var0));
   }

   public static OwnerTypeLocatable of(FieldNameExtractor var0) {
      return new ForImplicitProperty(new FieldLocation.Relative(var0));
   }

   public static OwnerTypeLocatable ofBeanProperty() {
      return of((FieldNameExtractor)FieldAccessor.FieldNameExtractor.ForBeanProperty.INSTANCE);
   }

   public static OwnerTypeLocatable ofField(String var0) {
      return of((FieldNameExtractor)(new FieldNameExtractor.ForFixedValue(var0)));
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
         FieldAccessor var3 = (FieldAccessor)var1;
         if (!var2.equals(var3.typing)) {
            return false;
         } else if (!this.fieldLocation.equals(var3.fieldLocation)) {
            return false;
         } else {
            return this.assigner.equals(var3.assigner);
         }
      }
   }

   public int hashCode() {
      return ((this.getClass().hashCode() * 31 + this.fieldLocation.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
   }

   public interface AssignerConfigurable extends PropertyConfigurable {
      PropertyConfigurable withAssigner(Assigner var1, Assigner.Typing var2);
   }

   protected interface FieldLocation {
      Prepared prepare(TypeDescription var1);

      FieldLocation with(FieldLocator.Factory var1);

      @HashCodeAndEqualsPlugin.Enhance
      public static class Absolute implements FieldLocation, Prepared {
         private final FieldDescription fieldDescription;

         protected Absolute(FieldDescription var1) {
            this.fieldDescription = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.fieldDescription.equals(((Absolute)var1).fieldDescription);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
         }

         public Prepared prepare(TypeDescription var1) {
            StringBuilder var2;
            if (!this.fieldDescription.isStatic() && !var1.isAssignableTo(this.fieldDescription.getDeclaringType().asErasure())) {
               var2 = new StringBuilder();
               var2.append(this.fieldDescription);
               var2.append(" is not declared by ");
               var2.append(var1);
               throw new IllegalStateException(var2.toString());
            } else if (this.fieldDescription.isAccessibleTo(var1)) {
               return this;
            } else {
               var2 = new StringBuilder();
               var2.append("Cannot access ");
               var2.append(this.fieldDescription);
               var2.append(" from ");
               var2.append(var1);
               throw new IllegalStateException(var2.toString());
            }
         }

         public FieldDescription resolve(MethodDescription var1) {
            return this.fieldDescription;
         }

         public FieldLocation with(FieldLocator.Factory var1) {
            throw new IllegalStateException("Cannot specify a field locator factory for an absolute field location");
         }
      }

      public interface Prepared {
         FieldDescription resolve(MethodDescription var1);
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Relative implements FieldLocation {
         private final FieldLocator.Factory fieldLocatorFactory;
         private final FieldNameExtractor fieldNameExtractor;

         protected Relative(FieldNameExtractor var1) {
            this(var1, FieldLocator.ForClassHierarchy.Factory.INSTANCE);
         }

         private Relative(FieldNameExtractor var1, FieldLocator.Factory var2) {
            this.fieldNameExtractor = var1;
            this.fieldLocatorFactory = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               FieldNameExtractor var2 = this.fieldNameExtractor;
               Relative var3 = (Relative)var1;
               if (!var2.equals(var3.fieldNameExtractor)) {
                  return false;
               } else {
                  return this.fieldLocatorFactory.equals(var3.fieldLocatorFactory);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.fieldNameExtractor.hashCode()) * 31 + this.fieldLocatorFactory.hashCode();
         }

         public Prepared prepare(TypeDescription var1) {
            return new Prepared(this.fieldNameExtractor, this.fieldLocatorFactory.make(var1));
         }

         public FieldLocation with(FieldLocator.Factory var1) {
            return new Relative(this.fieldNameExtractor, var1);
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Prepared implements Prepared {
            private final FieldLocator fieldLocator;
            private final FieldNameExtractor fieldNameExtractor;

            protected Prepared(FieldNameExtractor var1, FieldLocator var2) {
               this.fieldNameExtractor = var1;
               this.fieldLocator = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  FieldNameExtractor var2 = this.fieldNameExtractor;
                  Prepared var3 = (Prepared)var1;
                  if (!var2.equals(var3.fieldNameExtractor)) {
                     return false;
                  } else {
                     return this.fieldLocator.equals(var3.fieldLocator);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.fieldNameExtractor.hashCode()) * 31 + this.fieldLocator.hashCode();
            }

            public FieldDescription resolve(MethodDescription var1) {
               FieldLocator.Resolution var2 = this.fieldLocator.locate(this.fieldNameExtractor.resolve(var1));
               if (var2.isResolved()) {
                  return var2.getField();
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Cannot resolve field for ");
                  var3.append(var1);
                  var3.append(" using ");
                  var3.append(this.fieldLocator);
                  throw new IllegalStateException(var3.toString());
               }
            }
         }
      }
   }

   public interface FieldNameExtractor {
      String resolve(MethodDescription var1);

      public static enum ForBeanProperty implements FieldNameExtractor {
         private static final ForBeanProperty[] $VALUES;
         INSTANCE;

         static {
            ForBeanProperty var0 = new ForBeanProperty("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForBeanProperty[]{var0};
         }

         public String resolve(MethodDescription var1) {
            String var3 = var1.getInternalName();
            byte var2;
            StringBuilder var5;
            if (!var3.startsWith("get") && !var3.startsWith("set")) {
               if (!var3.startsWith("is")) {
                  var5 = new StringBuilder();
                  var5.append(var1);
                  var5.append(" does not follow Java bean naming conventions");
                  throw new IllegalArgumentException(var5.toString());
               }

               var2 = 2;
            } else {
               var2 = 3;
            }

            var3 = var3.substring(var2);
            if (var3.length() != 0) {
               StringBuilder var4 = new StringBuilder();
               var4.append(Character.toLowerCase(var3.charAt(0)));
               var4.append(var3.substring(1));
               return var4.toString();
            } else {
               var5 = new StringBuilder();
               var5.append(var1);
               var5.append(" does not specify a bean name");
               throw new IllegalArgumentException(var5.toString());
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForFixedValue implements FieldNameExtractor {
         private final String name;

         protected ForFixedValue(String var1) {
            this.name = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.name.equals(((ForFixedValue)var1).name);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.name.hashCode();
         }

         public String resolve(MethodDescription var1) {
            return this.name;
         }
      }
   }

   protected static class ForImplicitProperty extends FieldAccessor implements OwnerTypeLocatable {
      protected ForImplicitProperty(FieldLocation var1) {
         this(var1, Assigner.DEFAULT, Assigner.Typing.STATIC);
      }

      private ForImplicitProperty(FieldLocation var1, Assigner var2, Assigner.Typing var3) {
         super(var1, var2, var3);
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new Appender(this, this.fieldLocation.prepare(var1.getInstrumentedType()));
      }

      public AssignerConfigurable in(Class<?> var1) {
         return this.in(TypeDescription.ForLoadedType.of(var1));
      }

      public AssignerConfigurable in(TypeDescription var1) {
         return this.in((FieldLocator.Factory)(new FieldLocator.ForExactType.Factory(var1)));
      }

      public AssignerConfigurable in(FieldLocator.Factory var1) {
         return new ForImplicitProperty(this.fieldLocation.with(var1), this.assigner, this.typing);
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1;
      }

      public Implementation.Composable setsArgumentAt(int var1) {
         if (var1 >= 0) {
            return new ForSetter.OfParameterValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.RETURNING, var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("A parameter index cannot be negative: ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      public Implementation.Composable setsDefaultValue() {
         return new ForSetter.OfDefaultValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.RETURNING);
      }

      public Implementation.Composable setsFieldValueOf(String var1) {
         return this.setsFieldValueOf((FieldNameExtractor)(new FieldNameExtractor.ForFixedValue(var1)));
      }

      public Implementation.Composable setsFieldValueOf(Field var1) {
         return this.setsFieldValueOf((FieldDescription)(new FieldDescription.ForLoadedField(var1)));
      }

      public Implementation.Composable setsFieldValueOf(FieldDescription var1) {
         return new ForSetter.OfFieldValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.RETURNING, new FieldLocation.Absolute(var1));
      }

      public Implementation.Composable setsFieldValueOf(FieldNameExtractor var1) {
         return new ForSetter.OfFieldValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.RETURNING, new FieldLocation.Relative(var1));
      }

      public Implementation.Composable setsReference(Object var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("fixedFieldValue$");
         var2.append(RandomString.hashOf(var1));
         return this.setsReference(var1, var2.toString());
      }

      public Implementation.Composable setsReference(Object var1, String var2) {
         return new ForSetter.OfReferenceValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.RETURNING, var1, var2);
      }

      public Implementation.Composable setsValue(@MaybeNull Object var1) {
         if (var1 == null) {
            return this.setsDefaultValue();
         } else {
            ConstantValue var2 = ConstantValue.Simple.wrapOrNull(var1);
            Implementation.Composable var3;
            if (var2 == null) {
               var3 = this.setsReference(var1);
            } else {
               var3 = this.setsValue(var2.toStackManipulation(), var2.getTypeDescription().asGenericType());
            }

            return var3;
         }
      }

      public Implementation.Composable setsValue(TypeDescription var1) {
         return this.setsValue(ClassConstant.of(var1), (Type)Class.class);
      }

      public Implementation.Composable setsValue(StackManipulation var1, Type var2) {
         return this.setsValue(var1, TypeDefinition.Sort.describe(var2));
      }

      public Implementation.Composable setsValue(StackManipulation var1, TypeDescription.Generic var2) {
         return new ForSetter.OfConstantValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.RETURNING, var2, var1);
      }

      public Implementation.Composable setsValue(ConstantValue var1) {
         return this.setsValue(var1.toStackManipulation(), var1.getTypeDescription().asGenericType());
      }

      public Implementation.Composable setsValue(JavaConstant var1) {
         return this.setsValue((ConstantValue)var1);
      }

      public PropertyConfigurable withAssigner(Assigner var1, Assigner.Typing var2) {
         return new ForImplicitProperty(this.fieldLocation, var1, var2);
      }

      @HashCodeAndEqualsPlugin.Enhance(
         includeSyntheticFields = true
      )
      protected class Appender implements ByteCodeAppender {
         private final FieldLocation.Prepared fieldLocation;
         final ForImplicitProperty this$0;

         protected Appender(ForImplicitProperty var1, FieldLocation.Prepared var2) {
            this.this$0 = var1;
            this.fieldLocation = var2;
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            StringBuilder var6;
            if (!var3.isMethod()) {
               var6 = new StringBuilder();
               var6.append(var3);
               var6.append(" does not describe a field getter or setter");
               throw new IllegalArgumentException(var6.toString());
            } else {
               FieldDescription var5 = this.fieldLocation.resolve(var3);
               if (!var5.isStatic() && var3.isStatic()) {
                  var6 = new StringBuilder();
                  var6.append("Cannot set instance field ");
                  var6.append(var5);
                  var6.append(" from ");
                  var6.append(var3);
                  throw new IllegalStateException(var6.toString());
               } else {
                  Object var4;
                  if (var5.isStatic()) {
                     var4 = StackManipulation.Trivial.INSTANCE;
                  } else {
                     var4 = MethodVariableAccess.loadThis();
                  }

                  StackManipulation.Compound var7;
                  if (!var3.getReturnType().represents(Void.TYPE)) {
                     var7 = new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var4, FieldAccess.forField(var5).read(), this.this$0.assigner.assign(var5.getType(), var3.getReturnType(), this.this$0.typing), MethodReturn.of(var3.getReturnType())});
                  } else {
                     if (!var3.getReturnType().represents(Void.TYPE) || var3.getParameters().size() != 1) {
                        var6 = new StringBuilder();
                        var6.append("Method ");
                        var6.append(var3);
                        var6.append(" is no bean accessor");
                        throw new IllegalArgumentException(var6.toString());
                     }

                     if (var5.isFinal() && var3.isMethod()) {
                        var6 = new StringBuilder();
                        var6.append("Cannot set final field ");
                        var6.append(var5);
                        var6.append(" from ");
                        var6.append(var3);
                        throw new IllegalStateException(var6.toString());
                     }

                     var7 = new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var4, MethodVariableAccess.load((ParameterDescription)var3.getParameters().get(0)), this.this$0.assigner.assign(((ParameterDescription)var3.getParameters().get(0)).getType(), var5.getType(), this.this$0.typing), FieldAccess.forField(var5).write(), MethodReturn.VOID});
                  }

                  if (var7.isValid()) {
                     return new ByteCodeAppender.Size(var7.apply(var1, var2).getMaximalSize(), var3.getStackSize());
                  } else {
                     var6 = new StringBuilder();
                     var6.append("Cannot set or get value of ");
                     var6.append(var3);
                     var6.append(" using ");
                     var6.append(var5);
                     throw new IllegalStateException(var6.toString());
                  }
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
               FieldLocation.Prepared var2 = this.fieldLocation;
               Appender var3 = (Appender)var1;
               if (!var2.equals(var3.fieldLocation)) {
                  return false;
               } else {
                  return this.this$0.equals(var3.this$0);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.fieldLocation.hashCode()) * 31 + this.this$0.hashCode();
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected abstract static class ForSetter<T> extends FieldAccessor implements Implementation.Composable {
      private final TerminationHandler terminationHandler;

      protected ForSetter(FieldLocation var1, Assigner var2, Assigner.Typing var3, TerminationHandler var4) {
         super(var1, var2, var3);
         this.terminationHandler = var4;
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new Appender(this, var1.getInstrumentedType(), this.initialize(var1.getInstrumentedType()), this.fieldLocation.prepare(var1.getInstrumentedType()));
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
            return this.terminationHandler.equals(((ForSetter)var1).terminationHandler);
         }
      }

      public int hashCode() {
         return super.hashCode() * 31 + this.terminationHandler.hashCode();
      }

      @MaybeNull
      protected abstract T initialize(TypeDescription var1);

      protected abstract StackManipulation resolve(@MaybeNull T var1, FieldDescription var2, TypeDescription var3, MethodDescription var4);

      @HashCodeAndEqualsPlugin.Enhance(
         includeSyntheticFields = true
      )
      protected class Appender implements ByteCodeAppender {
         private final FieldLocation.Prepared fieldLocation;
         @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
         @MaybeNull
         private final T initialized;
         private final TypeDescription instrumentedType;
         final ForSetter this$0;

         protected Appender(ForSetter var1, @MaybeNull TypeDescription var2, Object var3, FieldLocation.Prepared var4) {
            this.this$0 = var1;
            this.instrumentedType = var2;
            this.initialized = var3;
            this.fieldLocation = var4;
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            FieldDescription var5 = this.fieldLocation.resolve(var3);
            StringBuilder var7;
            if (!var5.isStatic() && var3.isStatic()) {
               var7 = new StringBuilder();
               var7.append("Cannot set instance field ");
               var7.append(var5);
               var7.append(" from ");
               var7.append(var3);
               throw new IllegalStateException(var7.toString());
            } else if (var5.isFinal() && var3.isMethod()) {
               var7 = new StringBuilder();
               var7.append("Cannot set final field ");
               var7.append(var5);
               var7.append(" from ");
               var7.append(var3);
               throw new IllegalStateException(var7.toString());
            } else {
               StackManipulation var6 = this.this$0.resolve(this.initialized, var5, this.instrumentedType, var3);
               if (var6.isValid()) {
                  Object var4;
                  if (var3.isStatic()) {
                     var4 = StackManipulation.Trivial.INSTANCE;
                  } else {
                     var4 = MethodVariableAccess.loadThis();
                  }

                  return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var4, var6, FieldAccess.forField(var5).write(), this.this$0.terminationHandler.resolve(var3)})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
               } else {
                  var7 = new StringBuilder();
                  var7.append("Set value cannot be assigned to ");
                  var7.append(var5);
                  throw new IllegalStateException(var7.toString());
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
               TypeDescription var2 = this.instrumentedType;
               Appender var4 = (Appender)var1;
               if (!var2.equals(var4.instrumentedType)) {
                  return false;
               } else {
                  label35: {
                     Object var3 = this.initialized;
                     Object var5 = var4.initialized;
                     if (var5 != null) {
                        if (var3 != null) {
                           if (!var3.equals(var5)) {
                              return false;
                           }
                           break label35;
                        }
                     } else if (var3 == null) {
                        break label35;
                     }

                     return false;
                  }

                  if (!this.fieldLocation.equals(var4.fieldLocation)) {
                     return false;
                  } else {
                     return this.this$0.equals(var4.this$0);
                  }
               }
            }
         }

         public int hashCode() {
            int var2 = (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31;
            Object var3 = this.initialized;
            int var1 = var2;
            if (var3 != null) {
               var1 = var2 + var3.hashCode();
            }

            return (var1 * 31 + this.fieldLocation.hashCode()) * 31 + this.this$0.hashCode();
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class OfConstantValue extends ForSetter<Void> {
         private final StackManipulation stackManipulation;
         private final TypeDescription.Generic typeDescription;

         protected OfConstantValue(FieldLocation var1, Assigner var2, Assigner.Typing var3, TerminationHandler var4, TypeDescription.Generic var5, StackManipulation var6) {
            super(var1, var2, var3, var4);
            this.typeDescription = var5;
            this.stackManipulation = var6;
         }

         public Implementation.Composable andThen(Implementation.Composable var1) {
            return new Implementation.Compound.Composable(new OfConstantValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.NON_OPERATIONAL, this.typeDescription, this.stackManipulation), var1);
         }

         public Implementation andThen(Implementation var1) {
            return new Implementation.Compound(new Implementation[]{new OfConstantValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.NON_OPERATIONAL, this.typeDescription, this.stackManipulation), var1});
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
               TypeDescription.Generic var2 = this.typeDescription;
               OfConstantValue var3 = (OfConstantValue)var1;
               if (!var2.equals(var3.typeDescription)) {
                  return false;
               } else {
                  return this.stackManipulation.equals(var3.stackManipulation);
               }
            }
         }

         public int hashCode() {
            return (super.hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.stackManipulation.hashCode();
         }

         @AlwaysNull
         protected Void initialize(TypeDescription var1) {
            return null;
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }

         protected StackManipulation resolve(@MaybeNull Void var1, FieldDescription var2, TypeDescription var3, MethodDescription var4) {
            return new StackManipulation.Compound(new StackManipulation[]{this.stackManipulation, this.assigner.assign(this.typeDescription, var2.getType(), this.typing)});
         }
      }

      protected static class OfDefaultValue extends ForSetter<Void> {
         protected OfDefaultValue(FieldLocation var1, Assigner var2, Assigner.Typing var3, TerminationHandler var4) {
            super(var1, var2, var3, var4);
         }

         public Implementation.Composable andThen(Implementation.Composable var1) {
            return new Implementation.Compound.Composable(new OfDefaultValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.NON_OPERATIONAL), var1);
         }

         public Implementation andThen(Implementation var1) {
            return new Implementation.Compound(new Implementation[]{new OfDefaultValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.NON_OPERATIONAL), var1});
         }

         @AlwaysNull
         protected Void initialize(TypeDescription var1) {
            return null;
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }

         protected StackManipulation resolve(@MaybeNull Void var1, FieldDescription var2, TypeDescription var3, MethodDescription var4) {
            return DefaultValue.of(var2.getType());
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class OfFieldValue extends ForSetter<FieldLocation.Prepared> {
         private final FieldLocation target;

         protected OfFieldValue(FieldLocation var1, Assigner var2, Assigner.Typing var3, TerminationHandler var4, FieldLocation var5) {
            super(var1, var2, var3, var4);
            this.target = var5;
         }

         public Implementation.Composable andThen(Implementation.Composable var1) {
            return new Implementation.Compound.Composable(new OfFieldValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.NON_OPERATIONAL, this.target), var1);
         }

         public Implementation andThen(Implementation var1) {
            return new Implementation.Compound(new Implementation[]{new OfFieldValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.NON_OPERATIONAL, this.target), var1});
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
               return this.target.equals(((OfFieldValue)var1).target);
            }
         }

         public int hashCode() {
            return super.hashCode() * 31 + this.target.hashCode();
         }

         protected FieldLocation.Prepared initialize(TypeDescription var1) {
            return this.target.prepare(var1);
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }

         protected StackManipulation resolve(@MaybeNull FieldLocation.Prepared var1, FieldDescription var2, TypeDescription var3, MethodDescription var4) {
            FieldDescription var7 = var1.resolve(var4);
            if (!var7.isStatic() && var4.isStatic()) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Cannot set instance field ");
               var6.append(var2);
               var6.append(" from ");
               var6.append(var4);
               throw new IllegalStateException(var6.toString());
            } else {
               Object var5;
               if (var7.isStatic()) {
                  var5 = StackManipulation.Trivial.INSTANCE;
               } else {
                  var5 = MethodVariableAccess.loadThis();
               }

               return new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var5, FieldAccess.forField(var7).read(), this.assigner.assign(var7.getType(), var2.getType(), this.typing)});
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class OfParameterValue extends ForSetter<Void> {
         private final int index;

         protected OfParameterValue(FieldLocation var1, Assigner var2, Assigner.Typing var3, TerminationHandler var4, int var5) {
            super(var1, var2, var3, var4);
            this.index = var5;
         }

         public Implementation.Composable andThen(Implementation.Composable var1) {
            return new Implementation.Compound.Composable(new OfParameterValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.NON_OPERATIONAL, this.index), var1);
         }

         public Implementation andThen(Implementation var1) {
            return new Implementation.Compound(new Implementation[]{new OfParameterValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.NON_OPERATIONAL, this.index), var1});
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
               return this.index == ((OfParameterValue)var1).index;
            }
         }

         public int hashCode() {
            return super.hashCode() * 31 + this.index;
         }

         @AlwaysNull
         protected Void initialize(TypeDescription var1) {
            return null;
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }

         protected StackManipulation resolve(@MaybeNull Void var1, FieldDescription var2, TypeDescription var3, MethodDescription var4) {
            if (var4.getParameters().size() > this.index) {
               return new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.load((ParameterDescription)var4.getParameters().get(this.index)), this.assigner.assign(((ParameterDescription)var4.getParameters().get(this.index)).getType(), var2.getType(), this.typing)});
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append(var4);
               var5.append(" does not define a parameter with index ");
               var5.append(this.index);
               throw new IllegalStateException(var5.toString());
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class OfReferenceValue extends ForSetter<FieldDescription.InDefinedShape> {
         protected static final String PREFIX = "fixedFieldValue";
         private final String name;
         private final Object value;

         protected OfReferenceValue(FieldLocation var1, Assigner var2, Assigner.Typing var3, TerminationHandler var4, Object var5, String var6) {
            super(var1, var2, var3, var4);
            this.value = var5;
            this.name = var6;
         }

         public Implementation.Composable andThen(Implementation.Composable var1) {
            return new Implementation.Compound.Composable(new OfReferenceValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.NON_OPERATIONAL, this.value, this.name), var1);
         }

         public Implementation andThen(Implementation var1) {
            return new Implementation.Compound(new Implementation[]{new OfReferenceValue(this.fieldLocation, this.assigner, this.typing, FieldAccessor.ForSetter.TerminationHandler.NON_OPERATIONAL, this.value, this.name), var1});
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
               String var2 = this.name;
               OfReferenceValue var3 = (OfReferenceValue)var1;
               if (!var2.equals(var3.name)) {
                  return false;
               } else {
                  return this.value.equals(var3.value);
               }
            }
         }

         public int hashCode() {
            return (super.hashCode() * 31 + this.value.hashCode()) * 31 + this.name.hashCode();
         }

         protected FieldDescription.InDefinedShape initialize(TypeDescription var1) {
            return (FieldDescription.InDefinedShape)((FieldList)var1.getDeclaredFields().filter(ElementMatchers.named(this.name))).getOnly();
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1.withAuxiliaryField(new FieldDescription.Token(this.name, 4105, TypeDescription.ForLoadedType.of(this.value.getClass()).asGenericType()), this.value);
         }

         protected StackManipulation resolve(@MaybeNull FieldDescription.InDefinedShape var1, FieldDescription var2, TypeDescription var3, MethodDescription var4) {
            if (var2.isFinal() && var4.isMethod()) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Cannot set final field ");
               var5.append(var2);
               var5.append(" from ");
               var5.append(var4);
               throw new IllegalArgumentException(var5.toString());
            } else {
               return new StackManipulation.Compound(new StackManipulation[]{FieldAccess.forField(var1).read(), this.assigner.assign(TypeDescription.ForLoadedType.of(this.value.getClass()).asGenericType(), var2.getType(), this.typing)});
            }
         }
      }

      protected static enum TerminationHandler {
         private static final TerminationHandler[] $VALUES;
         NON_OPERATIONAL,
         RETURNING;

         static {
            TerminationHandler var1 = new TerminationHandler("RETURNING", 0) {
               protected StackManipulation resolve(MethodDescription var1) {
                  if (var1.getReturnType().represents(Void.TYPE)) {
                     return MethodReturn.VOID;
                  } else {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("Cannot implement setter with return value for ");
                     var2.append(var1);
                     throw new IllegalStateException(var2.toString());
                  }
               }
            };
            RETURNING = var1;
            TerminationHandler var0 = new TerminationHandler("NON_OPERATIONAL", 1) {
               protected StackManipulation resolve(MethodDescription var1) {
                  return StackManipulation.Trivial.INSTANCE;
               }
            };
            NON_OPERATIONAL = var0;
            $VALUES = new TerminationHandler[]{var1, var0};
         }

         private TerminationHandler() {
         }

         // $FF: synthetic method
         TerminationHandler(Object var3) {
            this();
         }

         protected abstract StackManipulation resolve(MethodDescription var1);
      }
   }

   public interface OwnerTypeLocatable extends AssignerConfigurable {
      AssignerConfigurable in(Class<?> var1);

      AssignerConfigurable in(TypeDescription var1);

      AssignerConfigurable in(FieldLocator.Factory var1);
   }

   public interface PropertyConfigurable extends Implementation {
      Implementation.Composable setsArgumentAt(int var1);

      Implementation.Composable setsDefaultValue();

      Implementation.Composable setsFieldValueOf(String var1);

      Implementation.Composable setsFieldValueOf(Field var1);

      Implementation.Composable setsFieldValueOf(FieldDescription var1);

      Implementation.Composable setsFieldValueOf(FieldNameExtractor var1);

      Implementation.Composable setsReference(Object var1);

      Implementation.Composable setsReference(Object var1, String var2);

      Implementation.Composable setsValue(Object var1);

      Implementation.Composable setsValue(TypeDescription var1);

      Implementation.Composable setsValue(StackManipulation var1, Type var2);

      Implementation.Composable setsValue(StackManipulation var1, TypeDescription.Generic var2);

      Implementation.Composable setsValue(ConstantValue var1);

      Implementation.Composable setsValue(JavaConstant var1);
   }
}
