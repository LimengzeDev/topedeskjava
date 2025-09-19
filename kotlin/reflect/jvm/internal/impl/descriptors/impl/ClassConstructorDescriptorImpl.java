package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

public class ClassConstructorDescriptorImpl extends FunctionDescriptorImpl implements ClassConstructorDescriptor {
   static final boolean $assertionsDisabled = false;
   protected final boolean isPrimary;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      label82: {
         if (var0 != 21 && var0 != 27) {
            switch (var0) {
               case 15:
               case 16:
               case 17:
               case 18:
               case 19:
                  break;
               default:
                  var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                  break label82;
            }
         }

         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      label74: {
         if (var0 != 21 && var0 != 27) {
            switch (var0) {
               case 15:
               case 16:
               case 17:
               case 18:
               case 19:
                  break;
               default:
                  var1 = 3;
                  break label74;
            }
         }

         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 5:
         case 8:
         case 25:
            var3[0] = "annotations";
            break;
         case 2:
         case 24:
            var3[0] = "kind";
            break;
         case 3:
         case 6:
         case 9:
         case 26:
            var3[0] = "source";
            break;
         case 4:
         case 7:
         default:
            var3[0] = "containingDeclaration";
            break;
         case 10:
         case 13:
            var3[0] = "unsubstitutedValueParameters";
            break;
         case 11:
         case 14:
            var3[0] = "visibility";
            break;
         case 12:
            var3[0] = "typeParameterDescriptors";
            break;
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 21:
         case 27:
            var3[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
            break;
         case 20:
            var3[0] = "originalSubstitutor";
            break;
         case 22:
            var3[0] = "overriddenDescriptors";
            break;
         case 23:
            var3[0] = "newOwner";
      }

      if (var0 != 21) {
         if (var0 != 27) {
            switch (var0) {
               case 15:
               case 16:
                  var3[1] = "calculateContextReceiverParameters";
                  break;
               case 17:
                  var3[1] = "getContainingDeclaration";
                  break;
               case 18:
                  var3[1] = "getConstructedClass";
                  break;
               case 19:
                  var3[1] = "getOriginal";
                  break;
               default:
                  var3[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
            }
         } else {
            var3[1] = "copy";
         }
      } else {
         var3[1] = "getOverriddenDescriptors";
      }

      switch (var0) {
         case 4:
         case 5:
         case 6:
            var3[2] = "create";
            break;
         case 7:
         case 8:
         case 9:
            var3[2] = "createSynthesized";
            break;
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
            var3[2] = "initialize";
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 21:
         case 27:
            break;
         case 20:
            var3[2] = "substitute";
            break;
         case 22:
            var3[2] = "setOverriddenDescriptors";
            break;
         case 23:
         case 24:
         case 25:
         case 26:
            var3[2] = "createSubstitutedCopy";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 21 && var0 != 27) {
         switch (var0) {
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
               break;
            default:
               var4 = new IllegalArgumentException(var2);
               throw var4;
         }
      }

      var4 = new IllegalStateException(var2);
      throw var4;
   }

   protected ClassConstructorDescriptorImpl(ClassDescriptor var1, ConstructorDescriptor var2, Annotations var3, boolean var4, CallableMemberDescriptor.Kind var5, SourceElement var6) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var3 == null) {
         $$$reportNull$$$0(1);
      }

      if (var5 == null) {
         $$$reportNull$$$0(2);
      }

      if (var6 == null) {
         $$$reportNull$$$0(3);
      }

      super(var1, var2, var3, SpecialNames.INIT, var5, var6);
      this.isPrimary = var4;
   }

   private List<ReceiverParameterDescriptor> calculateContextReceiverParameters() {
      ClassDescriptor var1 = this.getContainingDeclaration();
      List var2;
      if (!var1.getContextReceivers().isEmpty()) {
         var2 = var1.getContextReceivers();
         if (var2 == null) {
            $$$reportNull$$$0(15);
         }

         return var2;
      } else {
         var2 = Collections.emptyList();
         if (var2 == null) {
            $$$reportNull$$$0(16);
         }

         return var2;
      }
   }

   public static ClassConstructorDescriptorImpl create(ClassDescriptor var0, Annotations var1, boolean var2, SourceElement var3) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      if (var3 == null) {
         $$$reportNull$$$0(6);
      }

      return new ClassConstructorDescriptorImpl(var0, (ConstructorDescriptor)null, var1, var2, CallableMemberDescriptor.Kind.DECLARATION, var3);
   }

   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return var1.visitConstructorDescriptor(this, var2);
   }

   public ReceiverParameterDescriptor calculateDispatchReceiverParameter() {
      ClassDescriptor var1 = this.getContainingDeclaration();
      if (var1.isInner()) {
         DeclarationDescriptor var2 = var1.getContainingDeclaration();
         if (var2 instanceof ClassDescriptor) {
            return ((ClassDescriptor)var2).getThisAsReceiverParameter();
         }
      }

      return null;
   }

   public ClassConstructorDescriptor copy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5) {
      ClassConstructorDescriptor var6 = (ClassConstructorDescriptor)super.copy(var1, var2, var3, var4, var5);
      if (var6 == null) {
         $$$reportNull$$$0(27);
      }

      return var6;
   }

   protected ClassConstructorDescriptorImpl createSubstitutedCopy(DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6) {
      if (var1 == null) {
         $$$reportNull$$$0(23);
      }

      if (var3 == null) {
         $$$reportNull$$$0(24);
      }

      if (var5 == null) {
         $$$reportNull$$$0(25);
      }

      if (var6 == null) {
         $$$reportNull$$$0(26);
      }

      if (var3 != CallableMemberDescriptor.Kind.DECLARATION && var3 != CallableMemberDescriptor.Kind.SYNTHESIZED) {
         StringBuilder var7 = new StringBuilder();
         var7.append("Attempt at creating a constructor that is not a declaration: \ncopy from: ");
         var7.append(this);
         var7.append("\n");
         var7.append("newOwner: ");
         var7.append(var1);
         var7.append("\n");
         var7.append("kind: ");
         var7.append(var3);
         throw new IllegalStateException(var7.toString());
      } else {
         return new ClassConstructorDescriptorImpl((ClassDescriptor)var1, this, var5, this.isPrimary, CallableMemberDescriptor.Kind.DECLARATION, var6);
      }
   }

   public ClassDescriptor getConstructedClass() {
      ClassDescriptor var1 = this.getContainingDeclaration();
      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      return var1;
   }

   public ClassDescriptor getContainingDeclaration() {
      ClassDescriptor var1 = (ClassDescriptor)super.getContainingDeclaration();
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      return var1;
   }

   public ClassConstructorDescriptor getOriginal() {
      ClassConstructorDescriptor var1 = (ClassConstructorDescriptor)super.getOriginal();
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      return var1;
   }

   public Collection<? extends FunctionDescriptor> getOverriddenDescriptors() {
      Set var1 = Collections.emptySet();
      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      return var1;
   }

   public ClassConstructorDescriptorImpl initialize(List<ValueParameterDescriptor> var1, DescriptorVisibility var2) {
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      if (var2 == null) {
         $$$reportNull$$$0(14);
      }

      this.initialize(var1, var2, this.getContainingDeclaration().getDeclaredTypeParameters());
      return this;
   }

   public ClassConstructorDescriptorImpl initialize(List<ValueParameterDescriptor> var1, DescriptorVisibility var2, List<TypeParameterDescriptor> var3) {
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      if (var2 == null) {
         $$$reportNull$$$0(11);
      }

      if (var3 == null) {
         $$$reportNull$$$0(12);
      }

      super.initialize((ReceiverParameterDescriptor)null, this.calculateDispatchReceiverParameter(), this.calculateContextReceiverParameters(), var3, var1, (KotlinType)null, Modality.FINAL, var2);
      return this;
   }

   public boolean isPrimary() {
      return this.isPrimary;
   }

   public void setOverriddenDescriptors(Collection<? extends CallableMemberDescriptor> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(22);
      }

   }

   public ClassConstructorDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(20);
      }

      return (ClassConstructorDescriptor)super.substitute(var1);
   }
}
