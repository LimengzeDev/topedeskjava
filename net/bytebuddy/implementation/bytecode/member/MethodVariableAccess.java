package net.bytebuddy.implementation.bytecode.member;

import java.util.ArrayList;
import java.util.Iterator;
import net.bytebuddy.build.CachedReturnPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum MethodVariableAccess {
   private static final MethodVariableAccess[] $VALUES;
   DOUBLE,
   FLOAT,
   INTEGER,
   LONG,
   REFERENCE;

   private static StackManipulation loadThis;
   private final int loadOpcode;
   private final StackSize size;
   private final int storeOpcode;

   static {
      MethodVariableAccess var0 = new MethodVariableAccess("INTEGER", 0, 21, 54, StackSize.SINGLE);
      INTEGER = var0;
      MethodVariableAccess var2 = new MethodVariableAccess("LONG", 1, 22, 55, StackSize.DOUBLE);
      LONG = var2;
      MethodVariableAccess var1 = new MethodVariableAccess("FLOAT", 2, 23, 56, StackSize.SINGLE);
      FLOAT = var1;
      MethodVariableAccess var3 = new MethodVariableAccess("DOUBLE", 3, 24, 57, StackSize.DOUBLE);
      DOUBLE = var3;
      MethodVariableAccess var4 = new MethodVariableAccess("REFERENCE", 4, 25, 58, StackSize.SINGLE);
      REFERENCE = var4;
      $VALUES = new MethodVariableAccess[]{var0, var2, var1, var3, var4};
   }

   private MethodVariableAccess(int var3, int var4, StackSize var5) {
      this.loadOpcode = var3;
      this.size = var5;
      this.storeOpcode = var4;
   }

   public static MethodLoading allArgumentsOf(MethodDescription var0) {
      return new MethodLoading(var0, MethodVariableAccess.MethodLoading.TypeCastingHandler.NoOp.INSTANCE);
   }

   public static StackManipulation increment(ParameterDescription var0, int var1) {
      return of(var0.getType()).increment(var0.getOffset(), var1);
   }

   public static StackManipulation load(ParameterDescription var0) {
      return of(var0.getType()).loadFrom(var0.getOffset());
   }

   @CachedReturnPlugin.Enhance("loadThis")
   public static StackManipulation loadThis() {
      StackManipulation var0;
      if (loadThis != null) {
         var0 = null;
      } else {
         var0 = REFERENCE.loadFrom(0);
      }

      if (var0 == null) {
         var0 = loadThis;
         StackManipulation var1 = (StackManipulation)var0;
      } else {
         loadThis = var0;
      }

      return var0;
   }

   public static MethodVariableAccess of(TypeDefinition var0) {
      if (var0.isPrimitive()) {
         if (var0.represents(Long.TYPE)) {
            return LONG;
         } else if (var0.represents(Double.TYPE)) {
            return DOUBLE;
         } else if (var0.represents(Float.TYPE)) {
            return FLOAT;
         } else if (!var0.represents(Void.TYPE)) {
            return INTEGER;
         } else {
            throw new IllegalArgumentException("Variable type cannot be void");
         }
      } else {
         return REFERENCE;
      }
   }

   public static StackManipulation store(ParameterDescription var0) {
      return of(var0.getType()).storeAt(var0.getOffset());
   }

   public StackManipulation increment(int var1, int var2) {
      if (this == INTEGER) {
         return new OffsetIncrementing(var1, var2);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot increment type: ");
         var3.append(this);
         throw new IllegalStateException(var3.toString());
      }
   }

   public StackManipulation loadFrom(int var1) {
      return new OffsetLoading(this, var1);
   }

   public StackManipulation storeAt(int var1) {
      return new OffsetWriting(this, var1);
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class MethodLoading extends StackManipulation.AbstractBase {
      private final MethodDescription methodDescription;
      private final TypeCastingHandler typeCastingHandler;

      protected MethodLoading(MethodDescription var1, TypeCastingHandler var2) {
         this.methodDescription = var1;
         this.typeCastingHandler = var2;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         ArrayList var5 = new ArrayList();
         Iterator var3 = this.methodDescription.getParameters().iterator();

         while(var3.hasNext()) {
            ParameterDescription var6 = (ParameterDescription)var3.next();
            TypeDescription var4 = var6.getType().asErasure();
            var5.add(MethodVariableAccess.of(var4).loadFrom(var6.getOffset()));
            var5.add(this.typeCastingHandler.ofIndex(var4, var6.getIndex()));
         }

         return (new StackManipulation.Compound(var5)).apply(var1, var2);
      }

      public MethodLoading asBridgeOf(MethodDescription var1) {
         return new MethodLoading(this.methodDescription, new TypeCastingHandler.ForBridgeTarget(var1));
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
            MethodLoading var3 = (MethodLoading)var1;
            if (!var2.equals(var3.methodDescription)) {
               return false;
            } else {
               return this.typeCastingHandler.equals(var3.typeCastingHandler);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.typeCastingHandler.hashCode();
      }

      public StackManipulation prependThisReference() {
         Object var1;
         if (this.methodDescription.isStatic()) {
            var1 = this;
         } else {
            var1 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), this});
         }

         return (StackManipulation)var1;
      }

      protected interface TypeCastingHandler {
         StackManipulation ofIndex(TypeDescription var1, int var2);

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForBridgeTarget implements TypeCastingHandler {
            private final MethodDescription bridgeTarget;

            public ForBridgeTarget(MethodDescription var1) {
               this.bridgeTarget = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.bridgeTarget.equals(((ForBridgeTarget)var1).bridgeTarget);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.bridgeTarget.hashCode();
            }

            public StackManipulation ofIndex(TypeDescription var1, int var2) {
               TypeDescription var3 = ((ParameterDescription)this.bridgeTarget.getParameters().get(var2)).getType().asErasure();
               Object var4;
               if (var1.equals(var3)) {
                  var4 = StackManipulation.Trivial.INSTANCE;
               } else {
                  var4 = TypeCasting.to(var3);
               }

               return (StackManipulation)var4;
            }
         }

         public static enum NoOp implements TypeCastingHandler {
            private static final NoOp[] $VALUES;
            INSTANCE;

            static {
               NoOp var0 = new NoOp("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new NoOp[]{var0};
            }

            public StackManipulation ofIndex(TypeDescription var1, int var2) {
               return StackManipulation.Trivial.INSTANCE;
            }
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class OffsetIncrementing extends StackManipulation.AbstractBase {
      private final int offset;
      private final int value;

      protected OffsetIncrementing(int var1, int var2) {
         this.offset = var1;
         this.value = var2;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitIincInsn(this.offset, this.value);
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
            int var2 = this.offset;
            OffsetIncrementing var3 = (OffsetIncrementing)var1;
            if (var2 != var3.offset) {
               return false;
            } else {
               return this.value == var3.value;
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.offset) * 31 + this.value;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance(
      includeSyntheticFields = true
   )
   protected class OffsetLoading extends StackManipulation.AbstractBase {
      private final int offset;
      final MethodVariableAccess this$0;

      protected OffsetLoading(MethodVariableAccess var1, int var2) {
         this.this$0 = var1;
         this.offset = var2;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitVarInsn(this.this$0.loadOpcode, this.offset);
         return this.this$0.size.toIncreasingSize();
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            int var2 = this.offset;
            OffsetLoading var3 = (OffsetLoading)var1;
            if (var2 != var3.offset) {
               return false;
            } else {
               return this.this$0.equals(var3.this$0);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.offset) * 31 + this.this$0.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance(
      includeSyntheticFields = true
   )
   protected class OffsetWriting extends StackManipulation.AbstractBase {
      private final int offset;
      final MethodVariableAccess this$0;

      protected OffsetWriting(MethodVariableAccess var1, int var2) {
         this.this$0 = var1;
         this.offset = var2;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitVarInsn(this.this$0.storeOpcode, this.offset);
         return this.this$0.size.toDecreasingSize();
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            int var2 = this.offset;
            OffsetWriting var3 = (OffsetWriting)var1;
            if (var2 != var3.offset) {
               return false;
            } else {
               return this.this$0.equals(var3.this$0);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.offset) * 31 + this.this$0.hashCode();
      }
   }
}
