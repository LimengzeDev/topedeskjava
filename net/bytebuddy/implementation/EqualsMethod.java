package net.bytebuddy.implementation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.implementation.bytecode.assign.InstanceCheck;
import net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.Label;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class EqualsMethod implements Implementation {
   private static final MethodDescription.InDefinedShape EQUALS = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isEquals())).getOnly();
   private final Comparator<? super FieldDescription.InDefinedShape> comparator;
   private final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> ignored;
   private final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> nonNullable;
   private final SuperClassCheck superClassCheck;
   private final TypeCompatibilityCheck typeCompatibilityCheck;

   protected EqualsMethod(SuperClassCheck var1) {
      this(var1, EqualsMethod.TypeCompatibilityCheck.EXACT, ElementMatchers.none(), ElementMatchers.none(), EqualsMethod.NaturalOrderComparator.INSTANCE);
   }

   private EqualsMethod(SuperClassCheck var1, TypeCompatibilityCheck var2, ElementMatcher.Junction<? super FieldDescription.InDefinedShape> var3, ElementMatcher.Junction<? super FieldDescription.InDefinedShape> var4, Comparator<? super FieldDescription.InDefinedShape> var5) {
      this.superClassCheck = var1;
      this.typeCompatibilityCheck = var2;
      this.ignored = var3;
      this.nonNullable = var4;
      this.comparator = var5;
   }

   public static EqualsMethod isolated() {
      return new EqualsMethod(EqualsMethod.SuperClassCheck.DISABLED);
   }

   public static EqualsMethod requiringSuperClassEquality() {
      return new EqualsMethod(EqualsMethod.SuperClassCheck.ENABLED);
   }

   public ByteCodeAppender appender(Implementation.Target var1) {
      if (!var1.getInstrumentedType().isInterface()) {
         ArrayList var3 = new ArrayList(var1.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.not(ElementMatchers.isStatic().or(this.ignored))));
         Collections.sort(var3, this.comparator);
         return new Appender(var1.getInstrumentedType(), new StackManipulation.Compound(new StackManipulation[]{this.superClassCheck.resolve(var1.getInstrumentedType()), MethodVariableAccess.loadThis(), MethodVariableAccess.REFERENCE.loadFrom(1), EqualsMethod.ConditionalReturn.onIdentity().returningTrue(), this.typeCompatibilityCheck.resolve(var1.getInstrumentedType())}), var3, this.nonNullable);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot implement meaningful equals method for ");
         var2.append(var1.getInstrumentedType());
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
         SuperClassCheck var2 = this.superClassCheck;
         EqualsMethod var3 = (EqualsMethod)var1;
         if (!var2.equals(var3.superClassCheck)) {
            return false;
         } else if (!this.typeCompatibilityCheck.equals(var3.typeCompatibilityCheck)) {
            return false;
         } else if (!this.ignored.equals(var3.ignored)) {
            return false;
         } else if (!this.nonNullable.equals(var3.nonNullable)) {
            return false;
         } else {
            return this.comparator.equals(var3.comparator);
         }
      }
   }

   public int hashCode() {
      return ((((this.getClass().hashCode() * 31 + this.superClassCheck.hashCode()) * 31 + this.typeCompatibilityCheck.hashCode()) * 31 + this.ignored.hashCode()) * 31 + this.nonNullable.hashCode()) * 31 + this.comparator.hashCode();
   }

   public InstrumentedType prepare(InstrumentedType var1) {
      return var1;
   }

   public EqualsMethod withEnumerationTypedFieldsFirst() {
      return this.withFieldOrder(EqualsMethod.TypePropertyComparator.FOR_ENUMERATION_TYPES);
   }

   public EqualsMethod withFieldOrder(Comparator<? super FieldDescription.InDefinedShape> var1) {
      return new EqualsMethod(this.superClassCheck, this.typeCompatibilityCheck, this.ignored, this.nonNullable, new CompoundComparator(new Comparator[]{this.comparator, var1}));
   }

   public EqualsMethod withIgnoredFields(ElementMatcher<? super FieldDescription.InDefinedShape> var1) {
      return new EqualsMethod(this.superClassCheck, this.typeCompatibilityCheck, this.ignored.or(var1), this.nonNullable, this.comparator);
   }

   public EqualsMethod withNonNullableFields(ElementMatcher<? super FieldDescription.InDefinedShape> var1) {
      return new EqualsMethod(this.superClassCheck, this.typeCompatibilityCheck, this.ignored, this.nonNullable.or(var1), this.comparator);
   }

   public EqualsMethod withPrimitiveTypedFieldsFirst() {
      return this.withFieldOrder(EqualsMethod.TypePropertyComparator.FOR_PRIMITIVE_TYPES);
   }

   public EqualsMethod withPrimitiveWrapperTypedFieldsFirst() {
      return this.withFieldOrder(EqualsMethod.TypePropertyComparator.FOR_PRIMITIVE_WRAPPER_TYPES);
   }

   public EqualsMethod withStringTypedFieldsFirst() {
      return this.withFieldOrder(EqualsMethod.TypePropertyComparator.FOR_STRING_TYPES);
   }

   public Implementation withSubclassEquality() {
      return new EqualsMethod(this.superClassCheck, EqualsMethod.TypeCompatibilityCheck.SUBCLASS, this.ignored, this.nonNullable, this.comparator);
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class Appender implements ByteCodeAppender {
      private final StackManipulation baseline;
      private final List<FieldDescription.InDefinedShape> fieldDescriptions;
      private final TypeDescription instrumentedType;
      private final ElementMatcher<? super FieldDescription.InDefinedShape> nonNullable;

      protected Appender(TypeDescription var1, StackManipulation var2, List<FieldDescription.InDefinedShape> var3, ElementMatcher<? super FieldDescription.InDefinedShape> var4) {
         this.instrumentedType = var1;
         this.baseline = var2;
         this.fieldDescriptions = var3;
         this.nonNullable = var4;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         StringBuilder var9;
         if (var3.isStatic()) {
            var9 = new StringBuilder();
            var9.append("Hash code method must not be static: ");
            var9.append(var3);
            throw new IllegalStateException(var9.toString());
         } else if (var3.getParameters().size() == 1 && !((ParameterDescription)var3.getParameters().getOnly()).getType().isPrimitive()) {
            if (!var3.getReturnType().represents(Boolean.TYPE)) {
               var9 = new StringBuilder();
               var9.append("Hash code method does not return primitive boolean: ");
               var9.append(var3);
               throw new IllegalStateException(var9.toString());
            } else {
               ArrayList var7 = new ArrayList(this.fieldDescriptions.size() * 8 + 3);
               var7.add(this.baseline);
               int var4 = 0;

               Object var5;
               for(Iterator var6 = this.fieldDescriptions.iterator(); var6.hasNext(); var4 = Math.max(var4, ((NullValueGuard)var5).getRequiredVariablePadding())) {
                  FieldDescription.InDefinedShape var8 = (FieldDescription.InDefinedShape)var6.next();
                  var7.add(MethodVariableAccess.loadThis());
                  var7.add(FieldAccess.forField(var8).read());
                  var7.add(MethodVariableAccess.REFERENCE.loadFrom(1));
                  var7.add(TypeCasting.to(this.instrumentedType));
                  var7.add(FieldAccess.forField(var8).read());
                  if (!var8.getType().isPrimitive() && !var8.getType().isArray() && !this.nonNullable.matches(var8)) {
                     var5 = new NullValueGuard.UsingJump(var3);
                  } else {
                     var5 = EqualsMethod.NullValueGuard.NoOp.INSTANCE;
                  }

                  var7.add(((NullValueGuard)var5).before());
                  var7.add(EqualsMethod.ValueComparator.of(var8.getType()));
                  var7.add(((NullValueGuard)var5).after());
               }

               var7.add(IntegerConstant.forValue(true));
               var7.add(MethodReturn.INTEGER);
               return new ByteCodeAppender.Size((new StackManipulation.Compound(var7)).apply(var1, var2).getMaximalSize(), var3.getStackSize() + var4);
            }
         } else {
            throw new IllegalStateException();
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
            Appender var3 = (Appender)var1;
            if (!var2.equals(var3.instrumentedType)) {
               return false;
            } else if (!this.baseline.equals(var3.baseline)) {
               return false;
            } else if (!this.fieldDescriptions.equals(var3.fieldDescriptions)) {
               return false;
            } else {
               return this.nonNullable.equals(var3.nonNullable);
            }
         }
      }

      public int hashCode() {
         return (((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.baseline.hashCode()) * 31 + this.fieldDescriptions.hashCode()) * 31 + this.nonNullable.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class CompoundComparator implements Comparator<FieldDescription.InDefinedShape> {
      private final List<Comparator<? super FieldDescription.InDefinedShape>> comparators;

      protected CompoundComparator(List<? extends Comparator<? super FieldDescription.InDefinedShape>> var1) {
         this.comparators = new ArrayList();
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            Comparator var3 = (Comparator)var2.next();
            if (var3 instanceof CompoundComparator) {
               this.comparators.addAll(((CompoundComparator)var3).comparators);
            } else if (!(var3 instanceof NaturalOrderComparator)) {
               this.comparators.add(var3);
            }
         }

      }

      protected CompoundComparator(Comparator<? super FieldDescription.InDefinedShape>... var1) {
         this(Arrays.asList(var1));
      }

      public int compare(FieldDescription.InDefinedShape var1, FieldDescription.InDefinedShape var2) {
         Iterator var4 = this.comparators.iterator();

         int var3;
         do {
            if (!var4.hasNext()) {
               return 0;
            }

            var3 = ((Comparator)var4.next()).compare(var1, var2);
         } while(var3 == 0);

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
            return this.comparators.equals(((CompoundComparator)var1).comparators);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.comparators.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ConditionalReturn extends StackManipulation.AbstractBase {
      private static final Object[] EMPTY = new Object[0];
      private final int jumpCondition;
      private final int value;

      protected ConditionalReturn(int var1) {
         this(var1, 3);
      }

      private ConditionalReturn(int var1, int var2) {
         this.jumpCondition = var1;
         this.value = var2;
      }

      protected static ConditionalReturn onIdentity() {
         return new ConditionalReturn(166);
      }

      protected static ConditionalReturn onNonEqualInteger() {
         return new ConditionalReturn(159);
      }

      protected static ConditionalReturn onNonIdentity() {
         return new ConditionalReturn(165);
      }

      protected static ConditionalReturn onNonZeroInteger() {
         return new ConditionalReturn(153);
      }

      protected static ConditionalReturn onNullValue() {
         return new ConditionalReturn(199);
      }

      protected static ConditionalReturn onZeroInteger() {
         return new ConditionalReturn(154);
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         Label var3 = new Label();
         var1.visitJumpInsn(this.jumpCondition, var3);
         var1.visitInsn(this.value);
         var1.visitInsn(172);
         var1.visitLabel(var3);
         var2.getFrameGeneration().same(var1, Arrays.asList(var2.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class)));
         return new StackManipulation.Size(-1, 1);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            int var2 = this.jumpCondition;
            ConditionalReturn var3 = (ConditionalReturn)var1;
            if (var2 != var3.jumpCondition) {
               return false;
            } else {
               return this.value == var3.value;
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.jumpCondition) * 31 + this.value;
      }

      protected StackManipulation returningTrue() {
         return new ConditionalReturn(this.jumpCondition, 4);
      }
   }

   protected static enum NaturalOrderComparator implements Comparator<FieldDescription.InDefinedShape> {
      private static final NaturalOrderComparator[] $VALUES;
      INSTANCE;

      static {
         NaturalOrderComparator var0 = new NaturalOrderComparator("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new NaturalOrderComparator[]{var0};
      }

      public int compare(FieldDescription.InDefinedShape var1, FieldDescription.InDefinedShape var2) {
         return 0;
      }
   }

   protected interface NullValueGuard {
      StackManipulation after();

      StackManipulation before();

      int getRequiredVariablePadding();

      public static enum NoOp implements NullValueGuard {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public StackManipulation after() {
            return StackManipulation.Trivial.INSTANCE;
         }

         public StackManipulation before() {
            return StackManipulation.Trivial.INSTANCE;
         }

         public int getRequiredVariablePadding() {
            return StackSize.ZERO.getSize();
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class UsingJump implements NullValueGuard {
         private final Label endOfBlock;
         private final Label firstValueNull;
         private final MethodDescription instrumentedMethod;
         private final Label secondValueNull;

         protected UsingJump(MethodDescription var1) {
            this.instrumentedMethod = var1;
            this.firstValueNull = new Label();
            this.secondValueNull = new Label();
            this.endOfBlock = new Label();
         }

         public StackManipulation after() {
            return new AfterInstruction(this);
         }

         public StackManipulation before() {
            return new BeforeInstruction(this);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               MethodDescription var2 = this.instrumentedMethod;
               UsingJump var3 = (UsingJump)var1;
               if (!var2.equals(var3.instrumentedMethod)) {
                  return false;
               } else if (!this.firstValueNull.equals(var3.firstValueNull)) {
                  return false;
               } else if (!this.secondValueNull.equals(var3.secondValueNull)) {
                  return false;
               } else {
                  return this.endOfBlock.equals(var3.endOfBlock);
               }
            }
         }

         public int getRequiredVariablePadding() {
            return 2;
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.instrumentedMethod.hashCode()) * 31 + this.firstValueNull.hashCode()) * 31 + this.secondValueNull.hashCode()) * 31 + this.endOfBlock.hashCode();
         }

         @HashCodeAndEqualsPlugin.Enhance(
            includeSyntheticFields = true
         )
         protected class AfterInstruction extends StackManipulation.AbstractBase {
            final UsingJump this$0;

            protected AfterInstruction(UsingJump var1) {
               this.this$0 = var1;
            }

            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitJumpInsn(167, this.this$0.endOfBlock);
               var1.visitLabel(this.this$0.secondValueNull);
               var2.getFrameGeneration().same1(var1, TypeDescription.ForLoadedType.of(Object.class), Arrays.asList(var2.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class)));
               var1.visitJumpInsn(198, this.this$0.endOfBlock);
               var1.visitLabel(this.this$0.firstValueNull);
               var2.getFrameGeneration().same(var1, Arrays.asList(var2.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class)));
               var1.visitInsn(3);
               var1.visitInsn(172);
               var1.visitLabel(this.this$0.endOfBlock);
               var2.getFrameGeneration().same(var1, Arrays.asList(var2.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class)));
               return StackManipulation.Size.ZERO;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.this$0.equals(((AfterInstruction)var1).this$0);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.this$0.hashCode();
            }
         }

         @HashCodeAndEqualsPlugin.Enhance(
            includeSyntheticFields = true
         )
         protected class BeforeInstruction extends StackManipulation.AbstractBase {
            final UsingJump this$0;

            protected BeforeInstruction(UsingJump var1) {
               this.this$0 = var1;
            }

            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitVarInsn(58, this.this$0.instrumentedMethod.getStackSize());
               var1.visitVarInsn(58, this.this$0.instrumentedMethod.getStackSize() + 1);
               var1.visitVarInsn(25, this.this$0.instrumentedMethod.getStackSize() + 1);
               var1.visitVarInsn(25, this.this$0.instrumentedMethod.getStackSize());
               var1.visitJumpInsn(198, this.this$0.secondValueNull);
               var1.visitJumpInsn(198, this.this$0.firstValueNull);
               var1.visitVarInsn(25, this.this$0.instrumentedMethod.getStackSize() + 1);
               var1.visitVarInsn(25, this.this$0.instrumentedMethod.getStackSize());
               return StackManipulation.Size.ZERO;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.this$0.equals(((BeforeInstruction)var1).this$0);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.this$0.hashCode();
            }
         }
      }
   }

   protected static enum SuperClassCheck {
      private static final SuperClassCheck[] $VALUES;
      DISABLED,
      ENABLED;

      static {
         SuperClassCheck var1 = new SuperClassCheck("DISABLED", 0) {
            protected StackManipulation resolve(TypeDescription var1) {
               return StackManipulation.Trivial.INSTANCE;
            }
         };
         DISABLED = var1;
         SuperClassCheck var0 = new SuperClassCheck("ENABLED", 1) {
            protected StackManipulation resolve(TypeDescription var1) {
               TypeDescription.Generic var2 = var1.getSuperClass();
               if (var2 != null) {
                  return new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), MethodVariableAccess.REFERENCE.loadFrom(1), MethodInvocation.invoke(EqualsMethod.EQUALS).special(var2.asErasure()), EqualsMethod.ConditionalReturn.onZeroInteger()});
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append(var1);
                  var3.append(" does not declare a super class");
                  throw new IllegalStateException(var3.toString());
               }
            }
         };
         ENABLED = var0;
         $VALUES = new SuperClassCheck[]{var1, var0};
      }

      private SuperClassCheck() {
      }

      // $FF: synthetic method
      SuperClassCheck(Object var3) {
         this();
      }

      protected abstract StackManipulation resolve(TypeDescription var1);
   }

   protected static enum TypeCompatibilityCheck {
      private static final TypeCompatibilityCheck[] $VALUES;
      EXACT;

      protected static final MethodDescription.InDefinedShape GET_CLASS;
      SUBCLASS;

      static {
         TypeCompatibilityCheck var0 = new TypeCompatibilityCheck("EXACT", 0) {
            public StackManipulation resolve(TypeDescription var1) {
               return new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.REFERENCE.loadFrom(1), EqualsMethod.ConditionalReturn.onNullValue(), MethodVariableAccess.REFERENCE.loadFrom(0), MethodInvocation.invoke(GET_CLASS), MethodVariableAccess.REFERENCE.loadFrom(1), MethodInvocation.invoke(GET_CLASS), EqualsMethod.ConditionalReturn.onNonIdentity()});
            }
         };
         EXACT = var0;
         TypeCompatibilityCheck var1 = new TypeCompatibilityCheck("SUBCLASS", 1) {
            protected StackManipulation resolve(TypeDescription var1) {
               return new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.REFERENCE.loadFrom(1), InstanceCheck.of(var1), EqualsMethod.ConditionalReturn.onZeroInteger()});
            }
         };
         SUBCLASS = var1;
         $VALUES = new TypeCompatibilityCheck[]{var0, var1};
         GET_CLASS = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.named("getClass"))).getOnly();
      }

      private TypeCompatibilityCheck() {
      }

      // $FF: synthetic method
      TypeCompatibilityCheck(Object var3) {
         this();
      }

      protected abstract StackManipulation resolve(TypeDescription var1);
   }

   protected static enum TypePropertyComparator implements Comparator<FieldDescription.InDefinedShape> {
      private static final TypePropertyComparator[] $VALUES;
      FOR_ENUMERATION_TYPES,
      FOR_PRIMITIVE_TYPES,
      FOR_PRIMITIVE_WRAPPER_TYPES,
      FOR_STRING_TYPES;

      static {
         TypePropertyComparator var1 = new TypePropertyComparator("FOR_PRIMITIVE_TYPES", 0) {
            protected boolean resolve(TypeDefinition var1) {
               return var1.isPrimitive();
            }
         };
         FOR_PRIMITIVE_TYPES = var1;
         TypePropertyComparator var0 = new TypePropertyComparator("FOR_ENUMERATION_TYPES", 1) {
            protected boolean resolve(TypeDefinition var1) {
               return var1.isEnum();
            }
         };
         FOR_ENUMERATION_TYPES = var0;
         TypePropertyComparator var3 = new TypePropertyComparator("FOR_STRING_TYPES", 2) {
            protected boolean resolve(TypeDefinition var1) {
               return var1.represents(String.class);
            }
         };
         FOR_STRING_TYPES = var3;
         TypePropertyComparator var2 = new TypePropertyComparator("FOR_PRIMITIVE_WRAPPER_TYPES", 3) {
            protected boolean resolve(TypeDefinition var1) {
               return var1.asErasure().isPrimitiveWrapper();
            }
         };
         FOR_PRIMITIVE_WRAPPER_TYPES = var2;
         $VALUES = new TypePropertyComparator[]{var1, var0, var3, var2};
      }

      private TypePropertyComparator() {
      }

      // $FF: synthetic method
      TypePropertyComparator(Object var3) {
         this();
      }

      public int compare(FieldDescription.InDefinedShape var1, FieldDescription.InDefinedShape var2) {
         if (this.resolve(var1.getType()) && !this.resolve(var2.getType())) {
            return -1;
         } else {
            return !this.resolve(var1.getType()) && this.resolve(var2.getType()) ? 1 : 0;
         }
      }

      protected abstract boolean resolve(TypeDefinition var1);
   }

   protected static enum ValueComparator implements StackManipulation {
      private static final ValueComparator[] $VALUES;
      BOOLEAN_ARRAY,
      BYTE_ARRAY,
      CHARACTER_ARRAY,
      DOUBLE,
      DOUBLE_ARRAY,
      FLOAT,
      FLOAT_ARRAY,
      INTEGER_ARRAY,
      LONG,
      LONG_ARRAY,
      NESTED_ARRAY,
      REFERENCE_ARRAY,
      SHORT_ARRAY;

      static {
         ValueComparator var1 = new ValueComparator("LONG", 0) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitInsn(148);
               return new StackManipulation.Size(-2, 0);
            }
         };
         LONG = var1;
         ValueComparator var0 = new ValueComparator("FLOAT", 1) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/lang/Float", "compare", "(FF)I", false);
               return new StackManipulation.Size(-1, 0);
            }
         };
         FLOAT = var0;
         ValueComparator var2 = new ValueComparator("DOUBLE", 2) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/lang/Double", "compare", "(DD)I", false);
               return new StackManipulation.Size(-2, 0);
            }
         };
         DOUBLE = var2;
         ValueComparator var6 = new ValueComparator("BOOLEAN_ARRAY", 3) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "equals", "([Z[Z)Z", false);
               return new StackManipulation.Size(-1, 0);
            }
         };
         BOOLEAN_ARRAY = var6;
         ValueComparator var9 = new ValueComparator("BYTE_ARRAY", 4) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "equals", "([B[B)Z", false);
               return new StackManipulation.Size(-1, 0);
            }
         };
         BYTE_ARRAY = var9;
         ValueComparator var8 = new ValueComparator("SHORT_ARRAY", 5) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "equals", "([S[S)Z", false);
               return new StackManipulation.Size(-1, 0);
            }
         };
         SHORT_ARRAY = var8;
         ValueComparator var11 = new ValueComparator("CHARACTER_ARRAY", 6) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "equals", "([C[C)Z", false);
               return new StackManipulation.Size(-1, 0);
            }
         };
         CHARACTER_ARRAY = var11;
         ValueComparator var4 = new ValueComparator("INTEGER_ARRAY", 7) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "equals", "([I[I)Z", false);
               return new StackManipulation.Size(-1, 0);
            }
         };
         INTEGER_ARRAY = var4;
         ValueComparator var10 = new ValueComparator("LONG_ARRAY", 8) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "equals", "([J[J)Z", false);
               return new StackManipulation.Size(-1, 0);
            }
         };
         LONG_ARRAY = var10;
         ValueComparator var5 = new ValueComparator("FLOAT_ARRAY", 9) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "equals", "([F[F)Z", false);
               return new StackManipulation.Size(-1, 0);
            }
         };
         FLOAT_ARRAY = var5;
         ValueComparator var7 = new ValueComparator("DOUBLE_ARRAY", 10) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "equals", "([D[D)Z", false);
               return new StackManipulation.Size(-1, 0);
            }
         };
         DOUBLE_ARRAY = var7;
         ValueComparator var12 = new ValueComparator("REFERENCE_ARRAY", 11) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "equals", "([Ljava/lang/Object;[Ljava/lang/Object;)Z", false);
               return new StackManipulation.Size(-1, 0);
            }
         };
         REFERENCE_ARRAY = var12;
         ValueComparator var3 = new ValueComparator("NESTED_ARRAY", 12) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "deepEquals", "([Ljava/lang/Object;[Ljava/lang/Object;)Z", false);
               return new StackManipulation.Size(-1, 0);
            }
         };
         NESTED_ARRAY = var3;
         $VALUES = new ValueComparator[]{var1, var0, var2, var6, var9, var8, var11, var4, var10, var5, var7, var12, var3};
      }

      private ValueComparator() {
      }

      // $FF: synthetic method
      ValueComparator(Object var3) {
         this();
      }

      public static StackManipulation of(TypeDefinition var0) {
         if (!var0.represents(Boolean.TYPE) && !var0.represents(Byte.TYPE) && !var0.represents(Short.TYPE) && !var0.represents(Character.TYPE) && !var0.represents(Integer.TYPE)) {
            if (var0.represents(Long.TYPE)) {
               return new StackManipulation.Compound(new StackManipulation[]{LONG, EqualsMethod.ConditionalReturn.onNonZeroInteger()});
            } else if (var0.represents(Float.TYPE)) {
               return new StackManipulation.Compound(new StackManipulation[]{FLOAT, EqualsMethod.ConditionalReturn.onNonZeroInteger()});
            } else if (var0.represents(Double.TYPE)) {
               return new StackManipulation.Compound(new StackManipulation[]{DOUBLE, EqualsMethod.ConditionalReturn.onNonZeroInteger()});
            } else if (var0.represents(boolean[].class)) {
               return new StackManipulation.Compound(new StackManipulation[]{BOOLEAN_ARRAY, EqualsMethod.ConditionalReturn.onZeroInteger()});
            } else if (var0.represents(byte[].class)) {
               return new StackManipulation.Compound(new StackManipulation[]{BYTE_ARRAY, EqualsMethod.ConditionalReturn.onZeroInteger()});
            } else if (var0.represents(short[].class)) {
               return new StackManipulation.Compound(new StackManipulation[]{SHORT_ARRAY, EqualsMethod.ConditionalReturn.onZeroInteger()});
            } else if (var0.represents(char[].class)) {
               return new StackManipulation.Compound(new StackManipulation[]{CHARACTER_ARRAY, EqualsMethod.ConditionalReturn.onZeroInteger()});
            } else if (var0.represents(int[].class)) {
               return new StackManipulation.Compound(new StackManipulation[]{INTEGER_ARRAY, EqualsMethod.ConditionalReturn.onZeroInteger()});
            } else if (var0.represents(long[].class)) {
               return new StackManipulation.Compound(new StackManipulation[]{LONG_ARRAY, EqualsMethod.ConditionalReturn.onZeroInteger()});
            } else if (var0.represents(float[].class)) {
               return new StackManipulation.Compound(new StackManipulation[]{FLOAT_ARRAY, EqualsMethod.ConditionalReturn.onZeroInteger()});
            } else if (var0.represents(double[].class)) {
               return new StackManipulation.Compound(new StackManipulation[]{DOUBLE_ARRAY, EqualsMethod.ConditionalReturn.onZeroInteger()});
            } else if (var0.isArray()) {
               ValueComparator var1;
               if (var0.getComponentType().isArray()) {
                  var1 = NESTED_ARRAY;
               } else {
                  var1 = REFERENCE_ARRAY;
               }

               return new StackManipulation.Compound(new StackManipulation[]{var1, EqualsMethod.ConditionalReturn.onZeroInteger()});
            } else {
               return new StackManipulation.Compound(new StackManipulation[]{MethodInvocation.invoke(EqualsMethod.EQUALS).virtual(var0.asErasure()), EqualsMethod.ConditionalReturn.onZeroInteger()});
            }
         } else {
            return EqualsMethod.ConditionalReturn.onNonEqualInteger();
         }
      }

      public boolean isValid() {
         return true;
      }
   }
}
