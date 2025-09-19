package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public class DescriptorUtils {
   static final boolean $assertionsDisabled = false;
   public static final FqName JVM_NAME = new FqName("kotlin.jvm.JvmName");

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      switch (var0) {
         case 4:
         case 7:
         case 9:
         case 10:
         case 12:
         case 22:
         case 40:
         case 42:
         case 43:
         case 47:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
         case 60:
         case 62:
         case 69:
         case 73:
         case 80:
         case 81:
         case 83:
         case 86:
         case 91:
         case 93:
            var2 = "@NotNull method %s.%s must not return null";
            break;
         default:
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      switch (var0) {
         case 4:
         case 7:
         case 9:
         case 10:
         case 12:
         case 22:
         case 40:
         case 42:
         case 43:
         case 47:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
         case 60:
         case 62:
         case 69:
         case 73:
         case 80:
         case 81:
         case 83:
         case 86:
         case 91:
         case 93:
            var1 = 2;
            break;
         default:
            var1 = 3;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 2:
         case 3:
         case 5:
         case 6:
         case 8:
         case 11:
         case 13:
         case 14:
         case 15:
         case 21:
         case 23:
         case 24:
         case 34:
         case 35:
         case 36:
         case 57:
         case 58:
         case 59:
         case 61:
         case 79:
         case 92:
         case 94:
            var3[0] = "descriptor";
            break;
         case 4:
         case 7:
         case 9:
         case 10:
         case 12:
         case 22:
         case 40:
         case 42:
         case 43:
         case 47:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
         case 60:
         case 62:
         case 69:
         case 73:
         case 80:
         case 81:
         case 83:
         case 86:
         case 91:
         case 93:
            var3[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
            break;
         case 16:
            var3[0] = "first";
            break;
         case 17:
            var3[0] = "second";
            break;
         case 18:
         case 19:
            var3[0] = "aClass";
            break;
         case 20:
            var3[0] = "kotlinType";
            break;
         case 25:
            var3[0] = "declarationDescriptor";
            break;
         case 26:
         case 28:
            var3[0] = "subClass";
            break;
         case 27:
         case 29:
         case 33:
            var3[0] = "superClass";
            break;
         case 30:
         case 32:
         case 45:
         case 64:
            var3[0] = "type";
            break;
         case 31:
            var3[0] = "other";
            break;
         case 37:
            var3[0] = "classKind";
            break;
         case 38:
         case 39:
         case 41:
         case 44:
         case 48:
         case 54:
         case 65:
         case 66:
         case 67:
         case 74:
         case 75:
            var3[0] = "classDescriptor";
            break;
         case 46:
            var3[0] = "typeConstructor";
            break;
         case 55:
            var3[0] = "innerClassName";
            break;
         case 56:
            var3[0] = "location";
            break;
         case 63:
            var3[0] = "variable";
            break;
         case 68:
            var3[0] = "f";
            break;
         case 70:
            var3[0] = "current";
            break;
         case 71:
            var3[0] = "result";
            break;
         case 72:
            var3[0] = "memberDescriptor";
            break;
         case 76:
         case 77:
         case 78:
            var3[0] = "annotated";
            break;
         case 82:
         case 84:
         case 87:
         case 89:
            var3[0] = "scope";
            break;
         case 85:
         case 88:
         case 90:
            var3[0] = "name";
            break;
         default:
            var3[0] = "containingDeclaration";
      }

      switch (var0) {
         case 4:
            var3[1] = "getFqNameSafe";
            break;
         case 7:
            var3[1] = "getFqNameUnsafe";
            break;
         case 9:
         case 10:
            var3[1] = "getFqNameFromTopLevelClass";
            break;
         case 12:
            var3[1] = "getClassIdForNonLocalClass";
            break;
         case 22:
            var3[1] = "getContainingModule";
            break;
         case 40:
            var3[1] = "getSuperclassDescriptors";
            break;
         case 42:
         case 43:
            var3[1] = "getSuperClassType";
            break;
         case 47:
            var3[1] = "getClassDescriptorForTypeConstructor";
            break;
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
            var3[1] = "getDefaultConstructorVisibility";
            break;
         case 60:
            var3[1] = "unwrapFakeOverride";
            break;
         case 62:
            var3[1] = "unwrapFakeOverrideToAnyDeclaration";
            break;
         case 69:
            var3[1] = "getAllOverriddenDescriptors";
            break;
         case 73:
            var3[1] = "getAllOverriddenDeclarations";
            break;
         case 80:
         case 81:
            var3[1] = "getContainingSourceFile";
            break;
         case 83:
            var3[1] = "getAllDescriptors";
            break;
         case 86:
            var3[1] = "getFunctionByName";
            break;
         case 91:
            var3[1] = "getPropertyByName";
            break;
         case 93:
            var3[1] = "getDirectMember";
            break;
         default:
            var3[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
      }

      switch (var0) {
         case 1:
            var3[2] = "isLocal";
            break;
         case 2:
            var3[2] = "getFqName";
            break;
         case 3:
            var3[2] = "getFqNameSafe";
         case 4:
         case 7:
         case 9:
         case 10:
         case 12:
         case 22:
         case 40:
         case 42:
         case 43:
         case 47:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
         case 60:
         case 62:
         case 69:
         case 73:
         case 80:
         case 81:
         case 83:
         case 86:
         case 91:
         case 93:
            break;
         case 5:
            var3[2] = "getFqNameSafeIfPossible";
            break;
         case 6:
            var3[2] = "getFqNameUnsafe";
            break;
         case 8:
            var3[2] = "getFqNameFromTopLevelClass";
            break;
         case 11:
            var3[2] = "getClassIdForNonLocalClass";
            break;
         case 13:
            var3[2] = "isExtension";
            break;
         case 14:
            var3[2] = "isOverride";
            break;
         case 15:
            var3[2] = "isStaticDeclaration";
            break;
         case 16:
         case 17:
            var3[2] = "areInSameModule";
            break;
         case 18:
         case 19:
            var3[2] = "getParentOfType";
            break;
         case 20:
         case 23:
            var3[2] = "getContainingModuleOrNull";
            break;
         case 21:
            var3[2] = "getContainingModule";
            break;
         case 24:
            var3[2] = "getContainingClass";
            break;
         case 25:
            var3[2] = "isAncestor";
            break;
         case 26:
         case 27:
            var3[2] = "isDirectSubclass";
            break;
         case 28:
         case 29:
            var3[2] = "isSubclass";
            break;
         case 30:
         case 31:
            var3[2] = "isSameClass";
            break;
         case 32:
         case 33:
            var3[2] = "isSubtypeOfClass";
            break;
         case 34:
            var3[2] = "isAnonymousObject";
            break;
         case 35:
            var3[2] = "isAnonymousFunction";
            break;
         case 36:
            var3[2] = "isEnumEntry";
            break;
         case 37:
            var3[2] = "isKindOf";
            break;
         case 38:
            var3[2] = "hasAbstractMembers";
            break;
         case 39:
            var3[2] = "getSuperclassDescriptors";
            break;
         case 41:
            var3[2] = "getSuperClassType";
            break;
         case 44:
            var3[2] = "getSuperClassDescriptor";
            break;
         case 45:
            var3[2] = "getClassDescriptorForType";
            break;
         case 46:
            var3[2] = "getClassDescriptorForTypeConstructor";
            break;
         case 48:
            var3[2] = "getDefaultConstructorVisibility";
            break;
         case 54:
         case 55:
         case 56:
            var3[2] = "getInnerClassByName";
            break;
         case 57:
            var3[2] = "isStaticNestedClass";
            break;
         case 58:
            var3[2] = "isTopLevelOrInnerClass";
            break;
         case 59:
            var3[2] = "unwrapFakeOverride";
            break;
         case 61:
            var3[2] = "unwrapFakeOverrideToAnyDeclaration";
            break;
         case 63:
         case 64:
            var3[2] = "shouldRecordInitializerForProperty";
            break;
         case 65:
            var3[2] = "classCanHaveAbstractFakeOverride";
            break;
         case 66:
            var3[2] = "classCanHaveAbstractDeclaration";
            break;
         case 67:
            var3[2] = "classCanHaveOpenMembers";
            break;
         case 68:
            var3[2] = "getAllOverriddenDescriptors";
            break;
         case 70:
         case 71:
            var3[2] = "collectAllOverriddenDescriptors";
            break;
         case 72:
            var3[2] = "getAllOverriddenDeclarations";
            break;
         case 74:
            var3[2] = "isSingletonOrAnonymousObject";
            break;
         case 75:
            var3[2] = "canHaveDeclaredConstructors";
            break;
         case 76:
            var3[2] = "getJvmName";
            break;
         case 77:
            var3[2] = "findJvmNameAnnotation";
            break;
         case 78:
            var3[2] = "hasJvmNameAnnotation";
            break;
         case 79:
            var3[2] = "getContainingSourceFile";
            break;
         case 82:
            var3[2] = "getAllDescriptors";
            break;
         case 84:
         case 85:
            var3[2] = "getFunctionByName";
            break;
         case 87:
         case 88:
            var3[2] = "getFunctionByNameOrNull";
            break;
         case 89:
         case 90:
            var3[2] = "getPropertyByName";
            break;
         case 92:
            var3[2] = "getDirectMember";
            break;
         case 94:
            var3[2] = "isMethodOfAny";
            break;
         default:
            var3[2] = "getDispatchReceiverParameterIfNeeded";
      }

      var2 = String.format(var2, var3);
      Object var4;
      switch (var0) {
         case 4:
         case 7:
         case 9:
         case 10:
         case 12:
         case 22:
         case 40:
         case 42:
         case 43:
         case 47:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
         case 60:
         case 62:
         case 69:
         case 73:
         case 80:
         case 81:
         case 83:
         case 86:
         case 91:
         case 93:
            var4 = new IllegalStateException(var2);
            break;
         default:
            var4 = new IllegalArgumentException(var2);
      }

      throw var4;
   }

   private DescriptorUtils() {
   }

   public static boolean areInSameModule(DeclarationDescriptor var0, DeclarationDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(16);
      }

      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      return getContainingModule(var0).equals(getContainingModule(var1));
   }

   private static <D extends CallableDescriptor> void collectAllOverriddenDescriptors(D var0, Set<D> var1) {
      if (var0 == null) {
         $$$reportNull$$$0(70);
      }

      if (var1 == null) {
         $$$reportNull$$$0(71);
      }

      if (!var1.contains(var0)) {
         Iterator var2 = var0.getOriginal().getOverriddenDescriptors().iterator();

         while(var2.hasNext()) {
            var0 = ((CallableDescriptor)var2.next()).getOriginal();
            collectAllOverriddenDescriptors(var0, var1);
            var1.add(var0);
         }

      }
   }

   public static <D extends CallableDescriptor> Set<D> getAllOverriddenDescriptors(D var0) {
      if (var0 == null) {
         $$$reportNull$$$0(68);
      }

      LinkedHashSet var1 = new LinkedHashSet();
      collectAllOverriddenDescriptors(var0.getOriginal(), var1);
      return var1;
   }

   public static ClassDescriptor getClassDescriptorForType(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(45);
      }

      return getClassDescriptorForTypeConstructor(var0.getConstructor());
   }

   public static ClassDescriptor getClassDescriptorForTypeConstructor(TypeConstructor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(46);
      }

      ClassDescriptor var1 = (ClassDescriptor)var0.getDeclarationDescriptor();
      if (var1 == null) {
         $$$reportNull$$$0(47);
      }

      return var1;
   }

   public static ModuleDescriptor getContainingModule(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(21);
      }

      ModuleDescriptor var1 = getContainingModuleOrNull(var0);
      if (var1 == null) {
         $$$reportNull$$$0(22);
      }

      return var1;
   }

   public static ModuleDescriptor getContainingModuleOrNull(DeclarationDescriptor var0) {
      DeclarationDescriptor var1 = var0;
      if (var0 == null) {
         $$$reportNull$$$0(23);
         var1 = var0;
      }

      while(var1 != null) {
         if (var1 instanceof ModuleDescriptor) {
            return (ModuleDescriptor)var1;
         }

         if (var1 instanceof PackageViewDescriptor) {
            return ((PackageViewDescriptor)var1).getModule();
         }

         var1 = var1.getContainingDeclaration();
      }

      return null;
   }

   public static ModuleDescriptor getContainingModuleOrNull(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(20);
      }

      ClassifierDescriptor var1 = var0.getConstructor().getDeclarationDescriptor();
      return var1 == null ? null : getContainingModuleOrNull((DeclarationDescriptor)var1);
   }

   public static SourceFile getContainingSourceFile(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(79);
      }

      Object var1 = var0;
      if (var0 instanceof PropertySetterDescriptor) {
         var1 = ((PropertySetterDescriptor)var0).getCorrespondingProperty();
      }

      SourceFile var2;
      if (var1 instanceof DeclarationDescriptorWithSource) {
         var2 = ((DeclarationDescriptorWithSource)var1).getSource().getContainingFile();
         if (var2 == null) {
            $$$reportNull$$$0(80);
         }

         return var2;
      } else {
         var2 = SourceFile.NO_SOURCE_FILE;
         if (var2 == null) {
            $$$reportNull$$$0(81);
         }

         return var2;
      }
   }

   public static DescriptorVisibility getDefaultConstructorVisibility(ClassDescriptor var0, boolean var1) {
      if (var0 == null) {
         $$$reportNull$$$0(48);
      }

      ClassKind var2 = var0.getKind();
      DescriptorVisibility var3;
      if (var2 != ClassKind.ENUM_CLASS && !var2.isSingleton()) {
         if (isSealedClass(var0)) {
            if (var1) {
               var3 = DescriptorVisibilities.PROTECTED;
               if (var3 == null) {
                  $$$reportNull$$$0(50);
               }

               return var3;
            } else {
               var3 = DescriptorVisibilities.PRIVATE;
               if (var3 == null) {
                  $$$reportNull$$$0(51);
               }

               return var3;
            }
         } else if (isAnonymousObject(var0)) {
            var3 = DescriptorVisibilities.DEFAULT_VISIBILITY;
            if (var3 == null) {
               $$$reportNull$$$0(52);
            }

            return var3;
         } else {
            var3 = DescriptorVisibilities.PUBLIC;
            if (var3 == null) {
               $$$reportNull$$$0(53);
            }

            return var3;
         }
      } else {
         var3 = DescriptorVisibilities.PRIVATE;
         if (var3 == null) {
            $$$reportNull$$$0(49);
         }

         return var3;
      }
   }

   public static ReceiverParameterDescriptor getDispatchReceiverParameterIfNeeded(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      return var0 instanceof ClassDescriptor ? ((ClassDescriptor)var0).getThisAsReceiverParameter() : null;
   }

   public static FqNameUnsafe getFqName(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      FqName var1 = getFqNameSafeIfPossible(var0);
      FqNameUnsafe var2;
      if (var1 != null) {
         var2 = var1.toUnsafe();
      } else {
         var2 = getFqNameUnsafe(var0);
      }

      return var2;
   }

   public static FqName getFqNameSafe(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      FqName var1 = getFqNameSafeIfPossible(var0);
      FqName var2;
      if (var1 != null) {
         var2 = var1;
      } else {
         var2 = getFqNameUnsafe(var0).toSafe();
      }

      if (var2 == null) {
         $$$reportNull$$$0(4);
      }

      return var2;
   }

   private static FqName getFqNameSafeIfPossible(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(5);
      }

      if (!(var0 instanceof ModuleDescriptor) && !ErrorUtils.isError(var0)) {
         if (var0 instanceof PackageViewDescriptor) {
            return ((PackageViewDescriptor)var0).getFqName();
         } else {
            return var0 instanceof PackageFragmentDescriptor ? ((PackageFragmentDescriptor)var0).getFqName() : null;
         }
      } else {
         return FqName.ROOT;
      }
   }

   private static FqNameUnsafe getFqNameUnsafe(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(6);
      }

      FqNameUnsafe var1 = getFqName(var0.getContainingDeclaration()).child(var0.getName());
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   public static <D extends DeclarationDescriptor> D getParentOfType(DeclarationDescriptor var0, Class<D> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      return getParentOfType(var0, var1, true);
   }

   public static <D extends DeclarationDescriptor> D getParentOfType(DeclarationDescriptor var0, Class<D> var1, boolean var2) {
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      if (var0 == null) {
         return null;
      } else {
         DeclarationDescriptor var3 = var0;
         if (var2) {
            var3 = var0.getContainingDeclaration();
         }

         while(var3 != null) {
            if (var1.isInstance(var3)) {
               return var3;
            }

            var3 = var3.getContainingDeclaration();
         }

         return null;
      }
   }

   public static ClassDescriptor getSuperClassDescriptor(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(44);
      }

      Iterator var2 = var0.getTypeConstructor().getSupertypes().iterator();

      ClassDescriptor var1;
      do {
         if (!var2.hasNext()) {
            return null;
         }

         var1 = getClassDescriptorForType((KotlinType)var2.next());
      } while(var1.getKind() == ClassKind.INTERFACE);

      return var1;
   }

   public static boolean isAnnotationClass(DeclarationDescriptor var0) {
      return isKindOf(var0, ClassKind.ANNOTATION_CLASS);
   }

   public static boolean isAnonymousObject(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(34);
      }

      boolean var1;
      if (isClass(var0) && var0.getName().equals(SpecialNames.NO_NAME_PROVIDED)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isClass(DeclarationDescriptor var0) {
      return isKindOf(var0, ClassKind.CLASS);
   }

   public static boolean isClassOrEnumClass(DeclarationDescriptor var0) {
      boolean var1;
      if (!isClass(var0) && !isEnumClass(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isCompanionObject(DeclarationDescriptor var0) {
      boolean var1;
      if (isKindOf(var0, ClassKind.OBJECT) && ((ClassDescriptor)var0).isCompanionObject()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isDescriptorWithLocalVisibility(DeclarationDescriptor var0) {
      boolean var1;
      if (var0 instanceof DeclarationDescriptorWithVisibility && ((DeclarationDescriptorWithVisibility)var0).getVisibility() == DescriptorVisibilities.LOCAL) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isDirectSubclass(ClassDescriptor var0, ClassDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(26);
      }

      if (var1 == null) {
         $$$reportNull$$$0(27);
      }

      Iterator var2 = var0.getTypeConstructor().getSupertypes().iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(!isSameClass((KotlinType)var2.next(), var1.getOriginal()));

      return true;
   }

   public static boolean isEnumClass(DeclarationDescriptor var0) {
      return isKindOf(var0, ClassKind.ENUM_CLASS);
   }

   public static boolean isEnumEntry(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(36);
      }

      return isKindOf(var0, ClassKind.ENUM_ENTRY);
   }

   public static boolean isInterface(DeclarationDescriptor var0) {
      return isKindOf(var0, ClassKind.INTERFACE);
   }

   private static boolean isKindOf(DeclarationDescriptor var0, ClassKind var1) {
      if (var1 == null) {
         $$$reportNull$$$0(37);
      }

      boolean var2;
      if (var0 instanceof ClassDescriptor && ((ClassDescriptor)var0).getKind() == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean isLocal(DeclarationDescriptor var0) {
      DeclarationDescriptor var1 = var0;
      if (var0 == null) {
         $$$reportNull$$$0(1);
         var1 = var0;
      }

      while(var1 != null) {
         if (isAnonymousObject(var1) || isDescriptorWithLocalVisibility(var1)) {
            return true;
         }

         var1 = var1.getContainingDeclaration();
      }

      return false;
   }

   private static boolean isSameClass(KotlinType var0, DeclarationDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(30);
      }

      if (var1 == null) {
         $$$reportNull$$$0(31);
      }

      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      if (var2 != null) {
         DeclarationDescriptor var3 = var2.getOriginal();
         if (var3 instanceof ClassifierDescriptor && var1 instanceof ClassifierDescriptor && ((ClassifierDescriptor)var1).getTypeConstructor().equals(((ClassifierDescriptor)var3).getTypeConstructor())) {
            return true;
         }
      }

      return false;
   }

   public static boolean isSealedClass(DeclarationDescriptor var0) {
      boolean var1;
      if ((isKindOf(var0, ClassKind.CLASS) || isKindOf(var0, ClassKind.INTERFACE)) && ((ClassDescriptor)var0).getModality() == Modality.SEALED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isSubclass(ClassDescriptor var0, ClassDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(28);
      }

      if (var1 == null) {
         $$$reportNull$$$0(29);
      }

      return isSubtypeOfClass(var0.getDefaultType(), var1.getOriginal());
   }

   public static boolean isSubtypeOfClass(KotlinType var0, DeclarationDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(32);
      }

      if (var1 == null) {
         $$$reportNull$$$0(33);
      }

      if (isSameClass(var0, var1)) {
         return true;
      } else {
         Iterator var2 = var0.getConstructor().getSupertypes().iterator();

         do {
            if (!var2.hasNext()) {
               return false;
            }
         } while(!isSubtypeOfClass((KotlinType)var2.next(), var1));

         return true;
      }
   }

   public static boolean isTopLevelDeclaration(DeclarationDescriptor var0) {
      boolean var1;
      if (var0 != null && var0.getContainingDeclaration() instanceof PackageFragmentDescriptor) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean shouldRecordInitializerForProperty(VariableDescriptor var0, KotlinType var1) {
      if (var0 == null) {
         $$$reportNull$$$0(63);
      }

      if (var1 == null) {
         $$$reportNull$$$0(64);
      }

      boolean var4 = var0.isVar();
      boolean var3 = false;
      boolean var2 = var3;
      if (!var4) {
         if (KotlinTypeKt.isError(var1)) {
            var2 = var3;
         } else {
            if (TypeUtils.acceptsNullable(var1)) {
               return true;
            }

            KotlinBuiltIns var5 = DescriptorUtilsKt.getBuiltIns(var0);
            if (!KotlinBuiltIns.isPrimitiveType(var1) && !KotlinTypeChecker.DEFAULT.equalTypes(var5.getStringType(), var1) && !KotlinTypeChecker.DEFAULT.equalTypes(var5.getNumber().getDefaultType(), var1) && !KotlinTypeChecker.DEFAULT.equalTypes(var5.getAnyType(), var1)) {
               UnsignedTypes var6 = UnsignedTypes.INSTANCE;
               var2 = var3;
               if (!UnsignedTypes.isUnsignedType(var1)) {
                  return var2;
               }
            }

            var2 = true;
         }
      }

      return var2;
   }

   public static <D extends CallableMemberDescriptor> D unwrapFakeOverride(D var0) {
      CallableMemberDescriptor var1 = var0;
      if (var0 == null) {
         $$$reportNull$$$0(59);
         var1 = var0;
      }

      while(var1.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
         Collection var2 = var1.getOverriddenDescriptors();
         if (var2.isEmpty()) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Fake override should have at least one overridden descriptor: ");
            var3.append(var1);
            throw new IllegalStateException(var3.toString());
         }

         var1 = (CallableMemberDescriptor)var2.iterator().next();
      }

      if (var1 == null) {
         $$$reportNull$$$0(60);
      }

      return var1;
   }

   public static <D extends DeclarationDescriptorWithVisibility> D unwrapFakeOverrideToAnyDeclaration(D var0) {
      if (var0 == null) {
         $$$reportNull$$$0(61);
      }

      if (var0 instanceof CallableMemberDescriptor) {
         return unwrapFakeOverride((CallableMemberDescriptor)var0);
      } else {
         if (var0 == null) {
            $$$reportNull$$$0(62);
         }

         return var0;
      }
   }
}
