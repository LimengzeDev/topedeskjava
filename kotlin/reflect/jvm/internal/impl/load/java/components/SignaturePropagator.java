package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface SignaturePropagator {
   SignaturePropagator DO_NOTHING = new SignaturePropagator() {
      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         Object[] var1 = new Object[3];
         switch (var0) {
            case 1:
               var1[0] = "owner";
               break;
            case 2:
               var1[0] = "returnType";
               break;
            case 3:
               var1[0] = "valueParameters";
               break;
            case 4:
               var1[0] = "typeParameters";
               break;
            case 5:
               var1[0] = "descriptor";
               break;
            case 6:
               var1[0] = "signatureErrors";
               break;
            default:
               var1[0] = "method";
         }

         var1[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
         if (var0 != 5 && var0 != 6) {
            var1[2] = "resolvePropagatedSignature";
         } else {
            var1[2] = "reportSignatureErrors";
         }

         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
      }

      public void reportSignatureErrors(CallableMemberDescriptor var1, List<String> var2) {
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         if (var2 == null) {
            $$$reportNull$$$0(6);
         }

         throw new UnsupportedOperationException("Should not be called");
      }

      public PropagatedSignature resolvePropagatedSignature(JavaMethod var1, ClassDescriptor var2, KotlinType var3, KotlinType var4, List<ValueParameterDescriptor> var5, List<TypeParameterDescriptor> var6) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         if (var3 == null) {
            $$$reportNull$$$0(2);
         }

         if (var5 == null) {
            $$$reportNull$$$0(3);
         }

         if (var6 == null) {
            $$$reportNull$$$0(4);
         }

         return new PropagatedSignature(var3, var4, var5, var6, Collections.emptyList(), false);
      }
   };

   void reportSignatureErrors(CallableMemberDescriptor var1, List<String> var2);

   PropagatedSignature resolvePropagatedSignature(JavaMethod var1, ClassDescriptor var2, KotlinType var3, KotlinType var4, List<ValueParameterDescriptor> var5, List<TypeParameterDescriptor> var6);

   public static class PropagatedSignature {
      private final boolean hasStableParameterNames;
      private final KotlinType receiverType;
      private final KotlinType returnType;
      private final List<String> signatureErrors;
      private final List<TypeParameterDescriptor> typeParameters;
      private final List<ValueParameterDescriptor> valueParameters;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         String var2;
         if (var0 != 4 && var0 != 5 && var0 != 6 && var0 != 7) {
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
         } else {
            var2 = "@NotNull method %s.%s must not return null";
         }

         byte var1;
         if (var0 != 4 && var0 != 5 && var0 != 6 && var0 != 7) {
            var1 = 3;
         } else {
            var1 = 2;
         }

         Object[] var3 = new Object[var1];
         switch (var0) {
            case 1:
               var3[0] = "valueParameters";
               break;
            case 2:
               var3[0] = "typeParameters";
               break;
            case 3:
               var3[0] = "signatureErrors";
               break;
            case 4:
            case 5:
            case 6:
            case 7:
               var3[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
               break;
            default:
               var3[0] = "returnType";
         }

         if (var0 != 4) {
            if (var0 != 5) {
               if (var0 != 6) {
                  if (var0 != 7) {
                     var3[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                  } else {
                     var3[1] = "getErrors";
                  }
               } else {
                  var3[1] = "getTypeParameters";
               }
            } else {
               var3[1] = "getValueParameters";
            }
         } else {
            var3[1] = "getReturnType";
         }

         if (var0 != 4 && var0 != 5 && var0 != 6 && var0 != 7) {
            var3[2] = "<init>";
         }

         var2 = String.format(var2, var3);
         Object var4;
         if (var0 != 4 && var0 != 5 && var0 != 6 && var0 != 7) {
            var4 = new IllegalArgumentException(var2);
         } else {
            var4 = new IllegalStateException(var2);
         }

         throw var4;
      }

      public PropagatedSignature(KotlinType var1, KotlinType var2, List<ValueParameterDescriptor> var3, List<TypeParameterDescriptor> var4, List<String> var5, boolean var6) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var3 == null) {
            $$$reportNull$$$0(1);
         }

         if (var4 == null) {
            $$$reportNull$$$0(2);
         }

         if (var5 == null) {
            $$$reportNull$$$0(3);
         }

         super();
         this.returnType = var1;
         this.receiverType = var2;
         this.valueParameters = var3;
         this.typeParameters = var4;
         this.signatureErrors = var5;
         this.hasStableParameterNames = var6;
      }

      public List<String> getErrors() {
         List var1 = this.signatureErrors;
         if (var1 == null) {
            $$$reportNull$$$0(7);
         }

         return var1;
      }

      public KotlinType getReceiverType() {
         return this.receiverType;
      }

      public KotlinType getReturnType() {
         KotlinType var1 = this.returnType;
         if (var1 == null) {
            $$$reportNull$$$0(4);
         }

         return var1;
      }

      public List<TypeParameterDescriptor> getTypeParameters() {
         List var1 = this.typeParameters;
         if (var1 == null) {
            $$$reportNull$$$0(6);
         }

         return var1;
      }

      public List<ValueParameterDescriptor> getValueParameters() {
         List var1 = this.valueParameters;
         if (var1 == null) {
            $$$reportNull$$$0(5);
         }

         return var1;
      }

      public boolean hasStableParameterNames() {
         return this.hasStableParameterNames;
      }
   }
}
