package net.bytebuddy.implementation;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.ConstantValue;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public abstract class FixedValue implements Implementation {
   protected final Assigner assigner;
   protected final Assigner.Typing typing;

   protected FixedValue(Assigner var1, Assigner.Typing var2) {
      this.assigner = var1;
      this.typing = var2;
   }

   public static AssignerConfigurable argument(int var0) {
      if (var0 >= 0) {
         return new ForArgument(var0);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Argument index cannot be negative: ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public static Implementation nullValue() {
      return FixedValue.ForNullValue.INSTANCE;
   }

   public static AssignerConfigurable originType() {
      return new ForOriginType();
   }

   public static AssignerConfigurable reference(Object var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("value$");
      var1.append(RandomString.hashOf(var0));
      return reference(var0, var1.toString());
   }

   public static AssignerConfigurable reference(Object var0, String var1) {
      return new ForValue(var0, var1);
   }

   public static AssignerConfigurable self() {
      return new ForThisValue();
   }

   public static AssignerConfigurable value(Object var0) {
      ConstantValue var1 = ConstantValue.Simple.wrapOrNull(var0);
      if (var1 == null) {
         var0 = reference(var0);
      } else {
         var0 = new ForConstantValue(var1.toStackManipulation(), var1.getTypeDescription());
      }

      return (AssignerConfigurable)var0;
   }

   public static AssignerConfigurable value(TypeDescription var0) {
      return new ForConstantValue(ClassConstant.of(var0), TypeDescription.ForLoadedType.of(Class.class));
   }

   public static AssignerConfigurable value(ConstantValue var0) {
      return new ForConstantValue(var0.toStackManipulation(), var0.getTypeDescription());
   }

   public static AssignerConfigurable value(JavaConstant var0) {
      return value((ConstantValue)var0);
   }

   protected ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3, TypeDescription.Generic var4, StackManipulation var5) {
      StackManipulation var6 = this.assigner.assign(var4, var3.getReturnType(), this.typing);
      if (var6.isValid()) {
         return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{var5, var6, MethodReturn.of(var3.getReturnType())})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append("Cannot return value of type ");
         var7.append(var4);
         var7.append(" for ");
         var7.append(var3);
         throw new IllegalArgumentException(var7.toString());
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
         FixedValue var3 = (FixedValue)var1;
         if (!var2.equals(var3.typing)) {
            return false;
         } else {
            return this.assigner.equals(var3.assigner);
         }
      }
   }

   public int hashCode() {
      return (this.getClass().hashCode() * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
   }

   public interface AssignerConfigurable extends Implementation {
      Implementation withAssigner(Assigner var1, Assigner.Typing var2);
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ForArgument extends FixedValue implements AssignerConfigurable, ByteCodeAppender {
      private final int index;

      protected ForArgument(int var1) {
         this(Assigner.DEFAULT, Assigner.Typing.STATIC, var1);
      }

      private ForArgument(Assigner var1, Assigner.Typing var2, int var3) {
         super(var1, var2);
         this.index = var3;
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return this;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         StringBuilder var6;
         if (var3.getParameters().size() > this.index) {
            ParameterDescription var4 = (ParameterDescription)var3.getParameters().get(this.index);
            StackManipulation.Compound var5 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.load(var4), this.assigner.assign(var4.getType(), var3.getReturnType(), this.typing), MethodReturn.of(var3.getReturnType())});
            if (var5.isValid()) {
               return new ByteCodeAppender.Size(var5.apply(var1, var2).getMaximalSize(), var3.getStackSize());
            } else {
               var6 = new StringBuilder();
               var6.append("Cannot assign ");
               var6.append(var3.getReturnType());
               var6.append(" to ");
               var6.append(var4);
               throw new IllegalStateException(var6.toString());
            }
         } else {
            var6 = new StringBuilder();
            var6.append(var3);
            var6.append(" does not define a parameter with index ");
            var6.append(this.index);
            throw new IllegalStateException(var6.toString());
         }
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
            return this.index == ((ForArgument)var1).index;
         }
      }

      public int hashCode() {
         return super.hashCode() * 31 + this.index;
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1;
      }

      public Implementation withAssigner(Assigner var1, Assigner.Typing var2) {
         return new ForArgument(var1, var2, this.index);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ForConstantValue extends FixedValue implements AssignerConfigurable, ByteCodeAppender {
      private final TypeDescription loadedType;
      private final StackManipulation valueLoadInstruction;

      protected ForConstantValue(StackManipulation var1, Class<?> var2) {
         this(var1, TypeDescription.ForLoadedType.of(var2));
      }

      protected ForConstantValue(StackManipulation var1, TypeDescription var2) {
         this(Assigner.DEFAULT, Assigner.Typing.STATIC, var1, var2);
      }

      private ForConstantValue(Assigner var1, Assigner.Typing var2, StackManipulation var3, TypeDescription var4) {
         super(var1, var2);
         this.valueLoadInstruction = var3;
         this.loadedType = var4;
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return this;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         return this.apply(var1, var2, var3, this.loadedType.asGenericType(), this.valueLoadInstruction);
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
            StackManipulation var2 = this.valueLoadInstruction;
            ForConstantValue var3 = (ForConstantValue)var1;
            if (!var2.equals(var3.valueLoadInstruction)) {
               return false;
            } else {
               return this.loadedType.equals(var3.loadedType);
            }
         }
      }

      public int hashCode() {
         return (super.hashCode() * 31 + this.valueLoadInstruction.hashCode()) * 31 + this.loadedType.hashCode();
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1;
      }

      public Implementation withAssigner(Assigner var1, Assigner.Typing var2) {
         return new ForConstantValue(var1, var2, this.valueLoadInstruction, this.loadedType);
      }
   }

   protected static enum ForNullValue implements Implementation, ByteCodeAppender {
      private static final ForNullValue[] $VALUES;
      INSTANCE;

      static {
         ForNullValue var0 = new ForNullValue("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new ForNullValue[]{var0};
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return this;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         if (!var3.getReturnType().isPrimitive()) {
            return (new ByteCodeAppender.Simple(new StackManipulation[]{NullConstant.INSTANCE, MethodReturn.REFERENCE})).apply(var1, var2, var3);
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Cannot return null from ");
            var4.append(var3);
            throw new IllegalStateException(var4.toString());
         }
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1;
      }
   }

   protected static class ForOriginType extends FixedValue implements AssignerConfigurable {
      protected ForOriginType() {
         this(Assigner.DEFAULT, Assigner.Typing.STATIC);
      }

      private ForOriginType(Assigner var1, Assigner.Typing var2) {
         super(var1, var2);
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new Appender(this, var1.getOriginType().asErasure());
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1;
      }

      public Implementation withAssigner(Assigner var1, Assigner.Typing var2) {
         return new ForOriginType(var1, var2);
      }

      @HashCodeAndEqualsPlugin.Enhance(
         includeSyntheticFields = true
      )
      protected class Appender implements ByteCodeAppender {
         private final TypeDescription originType;
         final ForOriginType this$0;

         protected Appender(ForOriginType var1, TypeDescription var2) {
            this.this$0 = var1;
            this.originType = var2;
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            return this.this$0.apply(var1, var2, var3, TypeDescription.ForLoadedType.of(Class.class).asGenericType(), ClassConstant.of(this.originType));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               TypeDescription var2 = this.originType;
               Appender var3 = (Appender)var1;
               if (!var2.equals(var3.originType)) {
                  return false;
               } else {
                  return this.this$0.equals(var3.this$0);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.originType.hashCode()) * 31 + this.this$0.hashCode();
         }
      }
   }

   protected static class ForThisValue extends FixedValue implements AssignerConfigurable {
      protected ForThisValue() {
         super(Assigner.DEFAULT, Assigner.Typing.STATIC);
      }

      private ForThisValue(Assigner var1, Assigner.Typing var2) {
         super(var1, var2);
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new Appender(var1.getInstrumentedType());
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1;
      }

      public Implementation withAssigner(Assigner var1, Assigner.Typing var2) {
         return new ForThisValue(var1, var2);
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Appender implements ByteCodeAppender {
         private final TypeDescription instrumentedType;

         protected Appender(TypeDescription var1) {
            this.instrumentedType = var1;
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            if (!var3.isStatic() && this.instrumentedType.isAssignableTo(var3.getReturnType().asErasure())) {
               return (new ByteCodeAppender.Simple(new StackManipulation[]{MethodVariableAccess.loadThis(), MethodReturn.REFERENCE})).apply(var1, var2, var3);
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("Cannot return 'this' from ");
               var4.append(var3);
               throw new IllegalStateException(var4.toString());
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
               return this.instrumentedType.equals(((Appender)var1).instrumentedType);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ForValue extends FixedValue implements AssignerConfigurable {
      private static final String PREFIX = "value";
      private final String name;
      private final Object value;

      protected ForValue(Object var1, String var2) {
         this(Assigner.DEFAULT, Assigner.Typing.STATIC, var1, var2);
      }

      private ForValue(Assigner var1, Assigner.Typing var2, Object var3, String var4) {
         super(var1, var2);
         this.name = var4;
         this.value = var3;
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new StaticFieldByteCodeAppender(this, var1.getInstrumentedType());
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
            ForValue var3 = (ForValue)var1;
            if (!var2.equals(var3.name)) {
               return false;
            } else {
               return this.value.equals(var3.value);
            }
         }
      }

      public int hashCode() {
         return (super.hashCode() * 31 + this.name.hashCode()) * 31 + this.value.hashCode();
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1.withAuxiliaryField(new FieldDescription.Token(this.name, 4169, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(this.value.getClass())), this.value);
      }

      public Implementation withAssigner(Assigner var1, Assigner.Typing var2) {
         return new ForValue(var1, var2, this.value, this.name);
      }

      @HashCodeAndEqualsPlugin.Enhance
      private class StaticFieldByteCodeAppender implements ByteCodeAppender {
         private final StackManipulation fieldGetAccess;
         final ForValue this$0;

         private StaticFieldByteCodeAppender(ForValue var1, TypeDescription var2) {
            this.this$0 = var1;
            this.fieldGetAccess = FieldAccess.forField((FieldDescription.InDefinedShape)((FieldList)var2.getDeclaredFields().filter(ElementMatchers.named(var1.name))).getOnly()).read();
         }

         // $FF: synthetic method
         StaticFieldByteCodeAppender(ForValue var1, TypeDescription var2, Object var3) {
            this(var1, var2);
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            ForValue var4 = this.this$0;
            return var4.apply(var1, var2, var3, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(var4.value.getClass()), this.fieldGetAccess);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.fieldGetAccess.equals(((StaticFieldByteCodeAppender)var1).fieldGetAccess);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.fieldGetAccess.hashCode();
         }
      }
   }
}
