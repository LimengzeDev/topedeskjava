package net.bytebuddy.implementation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.implementation.bytecode.Addition;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Multiplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.implementation.bytecode.constant.ClassConstant;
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
public class HashCodeMethod implements Implementation {
   private static final int DEFAULT_MULTIPLIER = 31;
   private static final int DEFAULT_OFFSET = 17;
   private static final MethodDescription.InDefinedShape GET_CLASS = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.named("getClass").and(ElementMatchers.takesArguments(0)))).getOnly();
   private static final MethodDescription.InDefinedShape HASH_CODE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isHashCode())).getOnly();
   private final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> ignored;
   private final int multiplier;
   private final ElementMatcher.Junction<? super FieldDescription.InDefinedShape> nonNullable;
   private final OffsetProvider offsetProvider;

   protected HashCodeMethod(OffsetProvider var1) {
      this(var1, 31, ElementMatchers.none(), ElementMatchers.none());
   }

   private HashCodeMethod(OffsetProvider var1, int var2, ElementMatcher.Junction<? super FieldDescription.InDefinedShape> var3, ElementMatcher.Junction<? super FieldDescription.InDefinedShape> var4) {
      this.offsetProvider = var1;
      this.multiplier = var2;
      this.ignored = var3;
      this.nonNullable = var4;
   }

   public static HashCodeMethod usingDefaultOffset() {
      return usingOffset(17);
   }

   public static HashCodeMethod usingOffset(int var0) {
      return new HashCodeMethod(new OffsetProvider.ForFixedValue(var0));
   }

   public static HashCodeMethod usingSuperClassOffset() {
      return new HashCodeMethod(HashCodeMethod.OffsetProvider.ForSuperMethodCall.INSTANCE);
   }

   public static HashCodeMethod usingTypeHashOffset(boolean var0) {
      Object var1;
      if (var0) {
         var1 = HashCodeMethod.OffsetProvider.ForDynamicTypeHash.INSTANCE;
      } else {
         var1 = HashCodeMethod.OffsetProvider.ForStaticTypeHash.INSTANCE;
      }

      return new HashCodeMethod((OffsetProvider)var1);
   }

   public ByteCodeAppender appender(Implementation.Target var1) {
      if (!var1.getInstrumentedType().isInterface()) {
         return new Appender(this.offsetProvider.resolve(var1.getInstrumentedType()), this.multiplier, var1.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.not(ElementMatchers.isStatic().or(this.ignored))), this.nonNullable);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Cannot implement meaningful hash code method for ");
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
         int var2 = this.multiplier;
         HashCodeMethod var3 = (HashCodeMethod)var1;
         if (var2 != var3.multiplier) {
            return false;
         } else if (!this.offsetProvider.equals(var3.offsetProvider)) {
            return false;
         } else if (!this.ignored.equals(var3.ignored)) {
            return false;
         } else {
            return this.nonNullable.equals(var3.nonNullable);
         }
      }
   }

   public int hashCode() {
      return (((this.getClass().hashCode() * 31 + this.offsetProvider.hashCode()) * 31 + this.multiplier) * 31 + this.ignored.hashCode()) * 31 + this.nonNullable.hashCode();
   }

   public InstrumentedType prepare(InstrumentedType var1) {
      return var1;
   }

   public HashCodeMethod withIgnoredFields(ElementMatcher<? super FieldDescription.InDefinedShape> var1) {
      return new HashCodeMethod(this.offsetProvider, this.multiplier, this.ignored.or(var1), this.nonNullable);
   }

   public Implementation withMultiplier(int var1) {
      if (var1 != 0) {
         return new HashCodeMethod(this.offsetProvider, var1, this.ignored, this.nonNullable);
      } else {
         throw new IllegalArgumentException("Hash code multiplier must not be zero");
      }
   }

   public HashCodeMethod withNonNullableFields(ElementMatcher<? super FieldDescription.InDefinedShape> var1) {
      return new HashCodeMethod(this.offsetProvider, this.multiplier, this.ignored, this.nonNullable.or(var1));
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class Appender implements ByteCodeAppender {
      private final List<FieldDescription.InDefinedShape> fieldDescriptions;
      private final StackManipulation initialValue;
      private final int multiplier;
      private final ElementMatcher<? super FieldDescription.InDefinedShape> nonNullable;

      protected Appender(StackManipulation var1, int var2, List<FieldDescription.InDefinedShape> var3, ElementMatcher<? super FieldDescription.InDefinedShape> var4) {
         this.initialValue = var1;
         this.multiplier = var2;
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
         } else if (!var3.getReturnType().represents(Integer.TYPE)) {
            var9 = new StringBuilder();
            var9.append("Hash code method does not return primitive integer: ");
            var9.append(var3);
            throw new IllegalStateException(var9.toString());
         } else {
            ArrayList var6 = new ArrayList(this.fieldDescriptions.size() * 8 + 2);
            var6.add(this.initialValue);
            int var4 = 0;

            Object var5;
            for(Iterator var8 = this.fieldDescriptions.iterator(); var8.hasNext(); var4 = Math.max(var4, ((NullValueGuard)var5).getRequiredVariablePadding())) {
               FieldDescription.InDefinedShape var7 = (FieldDescription.InDefinedShape)var8.next();
               var6.add(IntegerConstant.forValue(this.multiplier));
               var6.add(Multiplication.INTEGER);
               var6.add(MethodVariableAccess.loadThis());
               var6.add(FieldAccess.forField(var7).read());
               if (!var7.getType().isPrimitive() && !var7.getType().isArray() && !this.nonNullable.matches(var7)) {
                  var5 = new NullValueGuard.UsingJump(var3);
               } else {
                  var5 = HashCodeMethod.NullValueGuard.NoOp.INSTANCE;
               }

               var6.add(((NullValueGuard)var5).before());
               var6.add(HashCodeMethod.ValueTransformer.of(var7.getType()));
               var6.add(Addition.INTEGER);
               var6.add(((NullValueGuard)var5).after());
            }

            var6.add(MethodReturn.INTEGER);
            return new ByteCodeAppender.Size((new StackManipulation.Compound(var6)).apply(var1, var2).getMaximalSize(), var3.getStackSize() + var4);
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
            int var2 = this.multiplier;
            Appender var3 = (Appender)var1;
            if (var2 != var3.multiplier) {
               return false;
            } else if (!this.initialValue.equals(var3.initialValue)) {
               return false;
            } else if (!this.fieldDescriptions.equals(var3.fieldDescriptions)) {
               return false;
            } else {
               return this.nonNullable.equals(var3.nonNullable);
            }
         }
      }

      public int hashCode() {
         return (((this.getClass().hashCode() * 31 + this.initialValue.hashCode()) * 31 + this.multiplier) * 31 + this.fieldDescriptions.hashCode()) * 31 + this.nonNullable.hashCode();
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
         private final MethodDescription instrumentedMethod;
         private final Label label;

         protected UsingJump(MethodDescription var1) {
            this.instrumentedMethod = var1;
            this.label = new Label();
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
               } else {
                  return this.label.equals(var3.label);
               }
            }
         }

         public int getRequiredVariablePadding() {
            return 1;
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.instrumentedMethod.hashCode()) * 31 + this.label.hashCode();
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
               var1.visitLabel(this.this$0.label);
               var2.getFrameGeneration().same1(var1, TypeDescription.ForLoadedType.of(Integer.TYPE), Arrays.asList(var2.getInstrumentedType(), TypeDescription.ForLoadedType.of(Object.class)));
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
               var1.visitVarInsn(25, this.this$0.instrumentedMethod.getStackSize());
               var1.visitJumpInsn(198, this.this$0.label);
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

   protected interface OffsetProvider {
      StackManipulation resolve(TypeDescription var1);

      public static enum ForDynamicTypeHash implements OffsetProvider {
         private static final ForDynamicTypeHash[] $VALUES;
         INSTANCE;

         static {
            ForDynamicTypeHash var0 = new ForDynamicTypeHash("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForDynamicTypeHash[]{var0};
         }

         public StackManipulation resolve(TypeDescription var1) {
            return new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), MethodInvocation.invoke(HashCodeMethod.GET_CLASS).virtual(var1), MethodInvocation.invoke(HashCodeMethod.HASH_CODE).virtual(TypeDescription.ForLoadedType.of(Class.class))});
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForFixedValue implements OffsetProvider {
         private final int value;

         protected ForFixedValue(int var1) {
            this.value = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.value == ((ForFixedValue)var1).value;
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.value;
         }

         public StackManipulation resolve(TypeDescription var1) {
            return IntegerConstant.forValue(this.value);
         }
      }

      public static enum ForStaticTypeHash implements OffsetProvider {
         private static final ForStaticTypeHash[] $VALUES;
         INSTANCE;

         static {
            ForStaticTypeHash var0 = new ForStaticTypeHash("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForStaticTypeHash[]{var0};
         }

         public StackManipulation resolve(TypeDescription var1) {
            return new StackManipulation.Compound(new StackManipulation[]{ClassConstant.of(var1), MethodInvocation.invoke(HashCodeMethod.HASH_CODE).virtual(TypeDescription.ForLoadedType.of(Class.class))});
         }
      }

      public static enum ForSuperMethodCall implements OffsetProvider {
         private static final ForSuperMethodCall[] $VALUES;
         INSTANCE;

         static {
            ForSuperMethodCall var0 = new ForSuperMethodCall("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForSuperMethodCall[]{var0};
         }

         public StackManipulation resolve(TypeDescription var1) {
            TypeDescription.Generic var2 = var1.getSuperClass();
            if (var2 != null) {
               return new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), MethodInvocation.invoke(HashCodeMethod.HASH_CODE).special(var2.asErasure())});
            } else {
               StringBuilder var3 = new StringBuilder();
               var3.append(var1);
               var3.append(" does not declare a super class");
               throw new IllegalStateException(var3.toString());
            }
         }
      }
   }

   protected static enum ValueTransformer implements StackManipulation {
      private static final ValueTransformer[] $VALUES;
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
         ValueTransformer var12 = new ValueTransformer("LONG", 0) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitInsn(92);
               var1.visitIntInsn(16, 32);
               var1.visitInsn(125);
               var1.visitInsn(131);
               var1.visitInsn(136);
               return new StackManipulation.Size(-1, 3);
            }
         };
         LONG = var12;
         ValueTransformer var0 = new ValueTransformer("FLOAT", 1) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/lang/Float", "floatToIntBits", "(F)I", false);
               return StackManipulation.Size.ZERO;
            }
         };
         FLOAT = var0;
         ValueTransformer var7 = new ValueTransformer("DOUBLE", 2) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/lang/Double", "doubleToLongBits", "(D)J", false);
               var1.visitInsn(92);
               var1.visitIntInsn(16, 32);
               var1.visitInsn(125);
               var1.visitInsn(131);
               var1.visitInsn(136);
               return new StackManipulation.Size(-1, 3);
            }
         };
         DOUBLE = var7;
         ValueTransformer var2 = new ValueTransformer("BOOLEAN_ARRAY", 3) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([Z)I", false);
               return StackManipulation.Size.ZERO;
            }
         };
         BOOLEAN_ARRAY = var2;
         ValueTransformer var10 = new ValueTransformer("BYTE_ARRAY", 4) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([B)I", false);
               return StackManipulation.Size.ZERO;
            }
         };
         BYTE_ARRAY = var10;
         ValueTransformer var8 = new ValueTransformer("SHORT_ARRAY", 5) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([S)I", false);
               return StackManipulation.Size.ZERO;
            }
         };
         SHORT_ARRAY = var8;
         ValueTransformer var5 = new ValueTransformer("CHARACTER_ARRAY", 6) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([C)I", false);
               return StackManipulation.Size.ZERO;
            }
         };
         CHARACTER_ARRAY = var5;
         ValueTransformer var11 = new ValueTransformer("INTEGER_ARRAY", 7) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([I)I", false);
               return StackManipulation.Size.ZERO;
            }
         };
         INTEGER_ARRAY = var11;
         ValueTransformer var6 = new ValueTransformer("LONG_ARRAY", 8) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([J)I", false);
               return StackManipulation.Size.ZERO;
            }
         };
         LONG_ARRAY = var6;
         ValueTransformer var9 = new ValueTransformer("FLOAT_ARRAY", 9) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([F)I", false);
               return StackManipulation.Size.ZERO;
            }
         };
         FLOAT_ARRAY = var9;
         ValueTransformer var3 = new ValueTransformer("DOUBLE_ARRAY", 10) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([D)I", false);
               return StackManipulation.Size.ZERO;
            }
         };
         DOUBLE_ARRAY = var3;
         ValueTransformer var1 = new ValueTransformer("REFERENCE_ARRAY", 11) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "hashCode", "([Ljava/lang/Object;)I", false);
               return StackManipulation.Size.ZERO;
            }
         };
         REFERENCE_ARRAY = var1;
         ValueTransformer var4 = new ValueTransformer("NESTED_ARRAY", 12) {
            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               var1.visitMethodInsn(184, "java/util/Arrays", "deepHashCode", "([Ljava/lang/Object;)I", false);
               return StackManipulation.Size.ZERO;
            }
         };
         NESTED_ARRAY = var4;
         $VALUES = new ValueTransformer[]{var12, var0, var7, var2, var10, var8, var5, var11, var6, var9, var3, var1, var4};
      }

      private ValueTransformer() {
      }

      // $FF: synthetic method
      ValueTransformer(Object var3) {
         this();
      }

      public static StackManipulation of(TypeDefinition var0) {
         if (!var0.represents(Boolean.TYPE) && !var0.represents(Byte.TYPE) && !var0.represents(Short.TYPE) && !var0.represents(Character.TYPE) && !var0.represents(Integer.TYPE)) {
            if (var0.represents(Long.TYPE)) {
               return LONG;
            } else if (var0.represents(Float.TYPE)) {
               return FLOAT;
            } else if (var0.represents(Double.TYPE)) {
               return DOUBLE;
            } else if (var0.represents(boolean[].class)) {
               return BOOLEAN_ARRAY;
            } else if (var0.represents(byte[].class)) {
               return BYTE_ARRAY;
            } else if (var0.represents(short[].class)) {
               return SHORT_ARRAY;
            } else if (var0.represents(char[].class)) {
               return CHARACTER_ARRAY;
            } else if (var0.represents(int[].class)) {
               return INTEGER_ARRAY;
            } else if (var0.represents(long[].class)) {
               return LONG_ARRAY;
            } else if (var0.represents(float[].class)) {
               return FLOAT_ARRAY;
            } else if (var0.represents(double[].class)) {
               return DOUBLE_ARRAY;
            } else if (var0.isArray()) {
               ValueTransformer var1;
               if (var0.getComponentType().isArray()) {
                  var1 = NESTED_ARRAY;
               } else {
                  var1 = REFERENCE_ARRAY;
               }

               return var1;
            } else {
               return MethodInvocation.invoke(HashCodeMethod.HASH_CODE).virtual(var0.asErasure());
            }
         } else {
            return StackManipulation.Trivial.INSTANCE;
         }
      }

      public boolean isValid() {
         return true;
      }
   }
}
