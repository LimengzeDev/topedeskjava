package net.bytebuddy.implementation.bytecode.member;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum FieldAccess {
   private static final FieldAccess[] $VALUES;
   INSTANCE,
   STATIC;

   private final int getterOpcode;
   private final int putterOpcode;
   private final int targetSizeChange;

   static {
      FieldAccess var1 = new FieldAccess("STATIC", 0, 179, 178, StackSize.ZERO);
      STATIC = var1;
      FieldAccess var0 = new FieldAccess("INSTANCE", 1, 181, 180, StackSize.SINGLE);
      INSTANCE = var0;
      $VALUES = new FieldAccess[]{var1, var0};
   }

   private FieldAccess(int var3, int var4, StackSize var5) {
      this.putterOpcode = var3;
      this.getterOpcode = var4;
      this.targetSizeChange = var5.getSize();
   }

   public static StackManipulation forEnumeration(EnumerationDescription var0) {
      FieldList var2 = (FieldList)var0.getEnumerationType().getDeclaredFields().filter(ElementMatchers.named(var0.getValue()));
      Object var3;
      if (var2.size() == 1 && ((FieldDescription.InDefinedShape)var2.getOnly()).isStatic() && ((FieldDescription.InDefinedShape)var2.getOnly()).isPublic() && ((FieldDescription.InDefinedShape)var2.getOnly()).isEnum()) {
         FieldAccess var1 = STATIC;
         var3 = (var1.new AccessDispatcher(var1, (FieldDescription.InDefinedShape)var2.getOnly())).read();
      } else {
         var3 = StackManipulation.Illegal.INSTANCE;
      }

      return (StackManipulation)var3;
   }

   public static Defined forField(FieldDescription.InDefinedShape var0) {
      FieldAccess var1;
      AccessDispatcher var2;
      if (var0.isStatic()) {
         var1 = STATIC;
         var2 = var1.new AccessDispatcher(var1, var0);
      } else {
         var1 = INSTANCE;
         var2 = var1.new AccessDispatcher(var1, var0);
      }

      return var2;
   }

   public static Defined forField(FieldDescription var0) {
      FieldDescription.InDefinedShape var1 = (FieldDescription.InDefinedShape)var0.asDefined();
      Defined var2;
      if (var0.getType().asErasure().equals(var1.getType().asErasure())) {
         var2 = forField(var1);
      } else {
         var2 = FieldAccess.OfGenericField.of(var0, forField(var1));
      }

      return var2;
   }

   @HashCodeAndEqualsPlugin.Enhance(
      includeSyntheticFields = true
   )
   protected class AccessDispatcher implements Defined {
      private final FieldDescription.InDefinedShape fieldDescription;
      final FieldAccess this$0;

      protected AccessDispatcher(FieldAccess var1, FieldDescription.InDefinedShape var2) {
         this.this$0 = var1;
         this.fieldDescription = var2;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            FieldAccess var2 = this.this$0;
            AccessDispatcher var3 = (AccessDispatcher)var1;
            if (!var2.equals(var3.this$0)) {
               return false;
            } else {
               return this.fieldDescription.equals(var3.fieldDescription);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.this$0.hashCode();
      }

      public StackManipulation read() {
         return new FieldGetInstruction(this);
      }

      public StackManipulation write() {
         return new FieldPutInstruction(this);
      }

      private abstract class AbstractFieldInstruction extends StackManipulation.AbstractBase {
         final AccessDispatcher this$1;

         private AbstractFieldInstruction(AccessDispatcher var1) {
            this.this$1 = var1;
         }

         // $FF: synthetic method
         AbstractFieldInstruction(AccessDispatcher var1, Object var2) {
            this(var1);
         }

         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            var1.visitFieldInsn(this.getOpcode(), this.this$1.fieldDescription.getDeclaringType().getInternalName(), this.this$1.fieldDescription.getInternalName(), this.this$1.fieldDescription.getDescriptor());
            return this.resolveSize(this.this$1.fieldDescription.getType().getStackSize());
         }

         protected abstract int getOpcode();

         protected abstract StackManipulation.Size resolveSize(StackSize var1);
      }

      @HashCodeAndEqualsPlugin.Enhance(
         includeSyntheticFields = true
      )
      protected class FieldGetInstruction extends AbstractFieldInstruction {
         final AccessDispatcher this$1;

         protected FieldGetInstruction(AccessDispatcher var1) {
            super(var1, null);
            this.this$1 = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.this$1.equals(((FieldGetInstruction)var1).this$1);
            }
         }

         protected int getOpcode() {
            return this.this$1.this$0.getterOpcode;
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.this$1.hashCode();
         }

         protected StackManipulation.Size resolveSize(StackSize var1) {
            int var2 = var1.getSize() - this.this$1.this$0.targetSizeChange;
            return new StackManipulation.Size(var2, var2);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance(
         includeSyntheticFields = true
      )
      protected class FieldPutInstruction extends AbstractFieldInstruction {
         final AccessDispatcher this$1;

         protected FieldPutInstruction(AccessDispatcher var1) {
            super(var1, null);
            this.this$1 = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.this$1.equals(((FieldPutInstruction)var1).this$1);
            }
         }

         protected int getOpcode() {
            return this.this$1.this$0.putterOpcode;
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.this$1.hashCode();
         }

         protected StackManipulation.Size resolveSize(StackSize var1) {
            return new StackManipulation.Size((var1.getSize() + this.this$1.this$0.targetSizeChange) * -1, 0);
         }
      }
   }

   public interface Defined {
      StackManipulation read();

      StackManipulation write();
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class OfGenericField implements Defined {
      private final Defined defined;
      private final TypeDefinition targetType;

      protected OfGenericField(TypeDefinition var1, Defined var2) {
         this.targetType = var1;
         this.defined = var2;
      }

      protected static Defined of(FieldDescription var0, Defined var1) {
         return new OfGenericField(var0.getType(), var1);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            TypeDefinition var2 = this.targetType;
            OfGenericField var3 = (OfGenericField)var1;
            if (!var2.equals(var3.targetType)) {
               return false;
            } else {
               return this.defined.equals(var3.defined);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.defined.hashCode();
      }

      public StackManipulation read() {
         return new StackManipulation.Compound(new StackManipulation[]{this.defined.read(), TypeCasting.to(this.targetType)});
      }

      public StackManipulation write() {
         return this.defined.write();
      }
   }
}
