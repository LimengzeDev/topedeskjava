package net.bytebuddy.implementation.bytecode.collection;

import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class ArrayFactory implements CollectionFactory {
   private final ArrayCreator arrayCreator;
   private final TypeDescription.Generic componentType;
   @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
   private final StackManipulation.Size sizeDecrease;

   protected ArrayFactory(TypeDescription.Generic var1, ArrayCreator var2) {
      this.componentType = var1;
      this.arrayCreator = var2;
      this.sizeDecrease = StackSize.DOUBLE.toDecreasingSize().aggregate(var1.getStackSize().toDecreasingSize());
   }

   public static ArrayFactory forType(TypeDescription.Generic var0) {
      return new ArrayFactory(var0, makeArrayCreatorFor(var0));
   }

   private static ArrayCreator makeArrayCreatorFor(TypeDefinition var0) {
      if (!var0.isPrimitive()) {
         return new ArrayCreator.ForReferenceType(var0.asErasure());
      } else if (var0.represents(Boolean.TYPE)) {
         return ArrayFactory.ArrayCreator.ForPrimitiveType.BOOLEAN;
      } else if (var0.represents(Byte.TYPE)) {
         return ArrayFactory.ArrayCreator.ForPrimitiveType.BYTE;
      } else if (var0.represents(Short.TYPE)) {
         return ArrayFactory.ArrayCreator.ForPrimitiveType.SHORT;
      } else if (var0.represents(Character.TYPE)) {
         return ArrayFactory.ArrayCreator.ForPrimitiveType.CHARACTER;
      } else if (var0.represents(Integer.TYPE)) {
         return ArrayFactory.ArrayCreator.ForPrimitiveType.INTEGER;
      } else if (var0.represents(Long.TYPE)) {
         return ArrayFactory.ArrayCreator.ForPrimitiveType.LONG;
      } else if (var0.represents(Float.TYPE)) {
         return ArrayFactory.ArrayCreator.ForPrimitiveType.FLOAT;
      } else if (var0.represents(Double.TYPE)) {
         return ArrayFactory.ArrayCreator.ForPrimitiveType.DOUBLE;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot create array of type ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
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
         TypeDescription.Generic var2 = this.componentType;
         ArrayFactory var3 = (ArrayFactory)var1;
         if (!var2.equals(var3.componentType)) {
            return false;
         } else {
            return this.arrayCreator.equals(var3.arrayCreator);
         }
      }
   }

   public TypeDescription.Generic getComponentType() {
      return this.componentType;
   }

   public int hashCode() {
      return (this.getClass().hashCode() * 31 + this.componentType.hashCode()) * 31 + this.arrayCreator.hashCode();
   }

   public StackManipulation withValues(List<? extends StackManipulation> var1) {
      return new ArrayStackManipulation(this, var1);
   }

   protected interface ArrayCreator extends StackManipulation {
      StackManipulation.Size ARRAY_CREATION_SIZE_CHANGE = StackSize.ZERO.toDecreasingSize();

      int getStorageOpcode();

      public static enum ForPrimitiveType implements ArrayCreator {
         private static final ForPrimitiveType[] $VALUES;
         BOOLEAN,
         BYTE,
         CHARACTER,
         DOUBLE,
         FLOAT,
         INTEGER,
         LONG,
         SHORT;

         private final int creationOpcode;
         private final int storageOpcode;

         static {
            ForPrimitiveType var4 = new ForPrimitiveType("BOOLEAN", 0, 4, 84);
            BOOLEAN = var4;
            ForPrimitiveType var7 = new ForPrimitiveType("BYTE", 1, 8, 84);
            BYTE = var7;
            ForPrimitiveType var1 = new ForPrimitiveType("SHORT", 2, 9, 86);
            SHORT = var1;
            ForPrimitiveType var5 = new ForPrimitiveType("CHARACTER", 3, 5, 85);
            CHARACTER = var5;
            ForPrimitiveType var3 = new ForPrimitiveType("INTEGER", 4, 10, 79);
            INTEGER = var3;
            ForPrimitiveType var2 = new ForPrimitiveType("LONG", 5, 11, 80);
            LONG = var2;
            ForPrimitiveType var6 = new ForPrimitiveType("FLOAT", 6, 6, 81);
            FLOAT = var6;
            ForPrimitiveType var0 = new ForPrimitiveType("DOUBLE", 7, 7, 82);
            DOUBLE = var0;
            $VALUES = new ForPrimitiveType[]{var4, var7, var1, var5, var3, var2, var6, var0};
         }

         private ForPrimitiveType(int var3, int var4) {
            this.creationOpcode = var3;
            this.storageOpcode = var4;
         }

         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            var1.visitIntInsn(188, this.creationOpcode);
            return ARRAY_CREATION_SIZE_CHANGE;
         }

         public int getStorageOpcode() {
            return this.storageOpcode;
         }

         public boolean isValid() {
            return true;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForReferenceType extends StackManipulation.AbstractBase implements ArrayCreator {
         private final String internalTypeName;

         protected ForReferenceType(TypeDescription var1) {
            this.internalTypeName = var1.getInternalName();
         }

         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            var1.visitTypeInsn(189, this.internalTypeName);
            return ARRAY_CREATION_SIZE_CHANGE;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.internalTypeName.equals(((ForReferenceType)var1).internalTypeName);
            }
         }

         public int getStorageOpcode() {
            return 83;
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.internalTypeName.hashCode();
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance(
      includeSyntheticFields = true
   )
   protected class ArrayStackManipulation implements StackManipulation {
      private final List<? extends StackManipulation> stackManipulations;
      final ArrayFactory this$0;

      protected ArrayStackManipulation(ArrayFactory var1, List var2) {
         this.this$0 = var1;
         this.stackManipulations = var2;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         StackManipulation.Size var4 = IntegerConstant.forValue(this.stackManipulations.size()).apply(var1, var2).aggregate(this.this$0.arrayCreator.apply(var1, var2));
         Iterator var5 = this.stackManipulations.iterator();

         for(int var3 = 0; var5.hasNext(); ++var3) {
            StackManipulation var6 = (StackManipulation)var5.next();
            var1.visitInsn(89);
            var4 = var4.aggregate(StackSize.SINGLE.toIncreasingSize()).aggregate(IntegerConstant.forValue(var3).apply(var1, var2)).aggregate(var6.apply(var1, var2));
            var1.visitInsn(this.this$0.arrayCreator.getStorageOpcode());
            var4 = var4.aggregate(this.this$0.sizeDecrease);
         }

         return var4;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            List var2 = this.stackManipulations;
            ArrayStackManipulation var3 = (ArrayStackManipulation)var1;
            if (!var2.equals(var3.stackManipulations)) {
               return false;
            } else {
               return this.this$0.equals(var3.this$0);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.stackManipulations.hashCode()) * 31 + this.this$0.hashCode();
      }

      public boolean isValid() {
         Iterator var1 = this.stackManipulations.iterator();

         do {
            if (!var1.hasNext()) {
               return this.this$0.arrayCreator.isValid();
            }
         } while(((StackManipulation)var1.next()).isValid());

         return false;
      }
   }
}
