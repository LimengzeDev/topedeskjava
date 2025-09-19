package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Comparator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.AnnotationArgumentsRenderingPolicy;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererModifier;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRendererOptions;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class MemberComparator implements Comparator<DeclarationDescriptor> {
   static final boolean $assertionsDisabled = false;
   public static final MemberComparator INSTANCE = new MemberComparator();
   private static final DescriptorRenderer RENDERER;

   static {
      RENDERER = DescriptorRenderer.Companion.withOptions(new Function1<DescriptorRendererOptions, Unit>() {
         public Unit invoke(DescriptorRendererOptions var1) {
            var1.setWithDefinedIn(false);
            var1.setVerbose(true);
            var1.setAnnotationArgumentsRenderingPolicy(AnnotationArgumentsRenderingPolicy.UNLESS_EMPTY);
            var1.setModifiers(DescriptorRendererModifier.ALL);
            return Unit.INSTANCE;
         }
      });
   }

   private MemberComparator() {
   }

   public int compare(DeclarationDescriptor var1, DeclarationDescriptor var2) {
      Integer var7 = MemberComparator.NameAndTypeMemberComparator.compareInternal(var1, var2);
      if (var7 != null) {
         return var7;
      } else {
         int var3;
         DescriptorRenderer var17;
         if (var1 instanceof TypeAliasDescriptor && var2 instanceof TypeAliasDescriptor) {
            TypeAliasDescriptor var20 = (TypeAliasDescriptor)var1;
            TypeAliasDescriptor var22 = (TypeAliasDescriptor)var2;
            var17 = RENDERER;
            var3 = var17.renderType(var20.getUnderlyingType()).compareTo(var17.renderType(var22.getUnderlyingType()));
            if (var3 != 0) {
               return var3;
            }
         } else if (var1 instanceof CallableDescriptor && var2 instanceof CallableDescriptor) {
            CallableDescriptor var18 = (CallableDescriptor)var1;
            CallableDescriptor var15 = (CallableDescriptor)var2;
            ReceiverParameterDescriptor var11 = var18.getExtensionReceiverParameter();
            ReceiverParameterDescriptor var10 = var15.getExtensionReceiverParameter();
            if (var11 != null) {
               DescriptorRenderer var9 = RENDERER;
               var3 = var9.renderType(var11.getType()).compareTo(var9.renderType(var10.getType()));
               if (var3 != 0) {
                  return var3;
               }
            }

            List var21 = var18.getValueParameters();
            List var24 = var15.getValueParameters();

            int var4;
            DescriptorRenderer var23;
            for(var3 = 0; var3 < Math.min(var21.size(), var24.size()); ++var3) {
               var23 = RENDERER;
               var4 = var23.renderType(((ValueParameterDescriptor)var21.get(var3)).getType()).compareTo(var23.renderType(((ValueParameterDescriptor)var24.get(var3)).getType()));
               if (var4 != 0) {
                  return var4;
               }
            }

            var3 = var21.size() - var24.size();
            if (var3 != 0) {
               return var3;
            }

            var24 = var18.getTypeParameters();
            var21 = var15.getTypeParameters();

            for(var3 = 0; var3 < Math.min(var24.size(), var21.size()); ++var3) {
               List var12 = ((TypeParameterDescriptor)var24.get(var3)).getUpperBounds();
               List var13 = ((TypeParameterDescriptor)var21.get(var3)).getUpperBounds();
               var4 = var12.size() - var13.size();
               if (var4 != 0) {
                  return var4;
               }

               for(var4 = 0; var4 < var12.size(); ++var4) {
                  var23 = RENDERER;
                  int var5 = var23.renderType((KotlinType)var12.get(var4)).compareTo(var23.renderType((KotlinType)var13.get(var4)));
                  if (var5 != 0) {
                     return var5;
                  }
               }
            }

            var3 = var24.size() - var21.size();
            if (var3 != 0) {
               return var3;
            }

            if (var18 instanceof CallableMemberDescriptor && var15 instanceof CallableMemberDescriptor) {
               CallableMemberDescriptor.Kind var19 = ((CallableMemberDescriptor)var18).getKind();
               CallableMemberDescriptor.Kind var16 = ((CallableMemberDescriptor)var15).getKind();
               var3 = var19.ordinal() - var16.ordinal();
               if (var3 != 0) {
                  return var3;
               }
            }
         } else {
            boolean var6 = var1 instanceof ClassDescriptor;
            var3 = 1;
            if (!var6 || !(var2 instanceof ClassDescriptor)) {
               throw new AssertionError(String.format("Unsupported pair of descriptors:\n'%s' Class: %s\n%s' Class: %s", var1, var1.getClass(), var2, var2.getClass()));
            }

            ClassDescriptor var14 = (ClassDescriptor)var1;
            ClassDescriptor var8 = (ClassDescriptor)var2;
            if (var14.getKind().ordinal() != var8.getKind().ordinal()) {
               return var14.getKind().ordinal() - var8.getKind().ordinal();
            }

            if (var14.isCompanionObject() != var8.isCompanionObject()) {
               if (!var14.isCompanionObject()) {
                  var3 = -1;
               }

               return var3;
            }
         }

         var17 = RENDERER;
         var3 = var17.render(var1).compareTo(var17.render(var2));
         return var3 != 0 ? var3 : DescriptorUtils.getContainingModule(var1).getName().compareTo(DescriptorUtils.getContainingModule(var2).getName());
      }
   }

   public static class NameAndTypeMemberComparator implements Comparator<DeclarationDescriptor> {
      public static final NameAndTypeMemberComparator INSTANCE = new NameAndTypeMemberComparator();

      private NameAndTypeMemberComparator() {
      }

      private static Integer compareInternal(DeclarationDescriptor var0, DeclarationDescriptor var1) {
         int var2 = getDeclarationPriority(var1) - getDeclarationPriority(var0);
         if (var2 != 0) {
            return var2;
         } else if (DescriptorUtils.isEnumEntry(var0) && DescriptorUtils.isEnumEntry(var1)) {
            return 0;
         } else {
            var2 = var0.getName().compareTo(var1.getName());
            return var2 != 0 ? var2 : null;
         }
      }

      private static int getDeclarationPriority(DeclarationDescriptor var0) {
         if (DescriptorUtils.isEnumEntry(var0)) {
            return 8;
         } else if (var0 instanceof ConstructorDescriptor) {
            return 7;
         } else if (var0 instanceof PropertyDescriptor) {
            return ((PropertyDescriptor)var0).getExtensionReceiverParameter() == null ? 6 : 5;
         } else if (var0 instanceof FunctionDescriptor) {
            return ((FunctionDescriptor)var0).getExtensionReceiverParameter() == null ? 4 : 3;
         } else if (var0 instanceof ClassDescriptor) {
            return 2;
         } else {
            return var0 instanceof TypeAliasDescriptor ? 1 : 0;
         }
      }

      public int compare(DeclarationDescriptor var1, DeclarationDescriptor var2) {
         Integer var4 = compareInternal(var1, var2);
         int var3;
         if (var4 != null) {
            var3 = var4;
         } else {
            var3 = 0;
         }

         return var3;
      }
   }
}
