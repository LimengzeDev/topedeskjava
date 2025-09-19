package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.HashMap;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DelegatedDescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.java.JavaVisibilities;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;

public class JavaDescriptorVisibilities {
   public static final DescriptorVisibility PACKAGE_VISIBILITY;
   public static final DescriptorVisibility PROTECTED_AND_PACKAGE;
   public static final DescriptorVisibility PROTECTED_STATIC_VISIBILITY;
   private static final Map<Visibility, DescriptorVisibility> visibilitiesMapping;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      if (var0 != 5 && var0 != 6) {
         var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      } else {
         var2 = "@NotNull method %s.%s must not return null";
      }

      byte var1;
      if (var0 != 5 && var0 != 6) {
         var1 = 3;
      } else {
         var1 = 2;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
            var3[0] = "from";
            break;
         case 2:
            var3[0] = "first";
            break;
         case 3:
            var3[0] = "second";
            break;
         case 4:
            var3[0] = "visibility";
            break;
         case 5:
         case 6:
            var3[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
            break;
         default:
            var3[0] = "what";
      }

      if (var0 != 5 && var0 != 6) {
         var3[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
      } else {
         var3[1] = "toDescriptorVisibility";
      }

      if (var0 != 2 && var0 != 3) {
         if (var0 != 4) {
            if (var0 != 5 && var0 != 6) {
               var3[2] = "isVisibleForProtectedAndPackage";
            }
         } else {
            var3[2] = "toDescriptorVisibility";
         }
      } else {
         var3[2] = "areInSamePackage";
      }

      var2 = String.format(var2, var3);
      Object var4;
      if (var0 != 5 && var0 != 6) {
         var4 = new IllegalArgumentException(var2);
      } else {
         var4 = new IllegalStateException(var2);
      }

      throw var4;
   }

   static {
      DelegatedDescriptorVisibility var0 = new DelegatedDescriptorVisibility(JavaVisibilities.PackageVisibility.INSTANCE) {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               var1[0] = "what";
            } else {
               var1[0] = "from";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
            var1[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3, boolean var4) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            return JavaDescriptorVisibilities.areInSamePackage(var2, var3);
         }
      };
      PACKAGE_VISIBILITY = var0;
      DelegatedDescriptorVisibility var2 = new DelegatedDescriptorVisibility(JavaVisibilities.ProtectedStaticVisibility.INSTANCE) {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               var1[0] = "what";
            } else {
               var1[0] = "from";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$2";
            var1[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3, boolean var4) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            return JavaDescriptorVisibilities.isVisibleForProtectedAndPackage(var1, var2, var3);
         }
      };
      PROTECTED_STATIC_VISIBILITY = var2;
      DelegatedDescriptorVisibility var1 = new DelegatedDescriptorVisibility(JavaVisibilities.ProtectedAndPackage.INSTANCE) {
         // $FF: synthetic method
         private static void $$$reportNull$$$0(int var0) {
            Object[] var1 = new Object[3];
            if (var0 != 1) {
               var1[0] = "what";
            } else {
               var1[0] = "from";
            }

            var1[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$3";
            var1[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
         }

         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3, boolean var4) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            return JavaDescriptorVisibilities.isVisibleForProtectedAndPackage(var1, var2, var3);
         }
      };
      PROTECTED_AND_PACKAGE = var1;
      visibilitiesMapping = new HashMap();
      recordVisibilityMapping(var0);
      recordVisibilityMapping(var2);
      recordVisibilityMapping(var1);
   }

   private static boolean areInSamePackage(DeclarationDescriptor var0, DeclarationDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      boolean var3 = false;
      PackageFragmentDescriptor var4 = (PackageFragmentDescriptor)DescriptorUtils.getParentOfType(var0, PackageFragmentDescriptor.class, false);
      PackageFragmentDescriptor var5 = (PackageFragmentDescriptor)DescriptorUtils.getParentOfType(var1, PackageFragmentDescriptor.class, false);
      boolean var2 = var3;
      if (var5 != null) {
         var2 = var3;
         if (var4 != null) {
            var2 = var3;
            if (var4.getFqName().equals(var5.getFqName())) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   private static boolean isVisibleForProtectedAndPackage(ReceiverValue var0, DeclarationDescriptorWithVisibility var1, DeclarationDescriptor var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      return areInSamePackage(DescriptorUtils.unwrapFakeOverrideToAnyDeclaration(var1), var2) ? true : DescriptorVisibilities.PROTECTED.isVisible(var0, var1, var2, false);
   }

   private static void recordVisibilityMapping(DescriptorVisibility var0) {
      visibilitiesMapping.put(var0.getDelegate(), var0);
   }

   public static DescriptorVisibility toDescriptorVisibility(Visibility var0) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      DescriptorVisibility var1 = (DescriptorVisibility)visibilitiesMapping.get(var0);
      if (var1 == null) {
         DescriptorVisibility var2 = DescriptorVisibilities.toDescriptorVisibility(var0);
         if (var2 == null) {
            $$$reportNull$$$0(5);
         }

         return var2;
      } else {
         if (var1 == null) {
            $$$reportNull$$$0(6);
         }

         return var1;
      }
   }
}
