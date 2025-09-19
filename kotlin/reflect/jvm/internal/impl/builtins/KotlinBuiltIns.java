package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.functions.BuiltInFictitiousFunctionClassFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.platform.TargetPlatform;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public abstract class KotlinBuiltIns {
   static final boolean $assertionsDisabled = false;
   public static final Name BUILTINS_MODULE_NAME = Name.special("<built-ins module>");
   private final MemoizedFunctionToNotNull<Name, ClassDescriptor> builtInClassesByName;
   private final NotNullLazyValue<Collection<PackageViewDescriptor>> builtInPackagesImportedByDefault;
   private ModuleDescriptorImpl builtInsModule;
   private NotNullLazyValue<ModuleDescriptorImpl> postponedBuiltInsModule;
   private final NotNullLazyValue<Primitives> primitives;
   private final StorageManager storageManager;

   // $FF: synthetic method
   private static void $$$reportNull$$$0(int var0) {
      String var2;
      switch (var0) {
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 11:
         case 13:
         case 15:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 68:
         case 69:
         case 70:
         case 74:
         case 81:
         case 84:
         case 86:
         case 87:
            var2 = "@NotNull method %s.%s must not return null";
            break;
         case 9:
         case 10:
         case 12:
         case 14:
         case 16:
         case 17:
         case 46:
         case 53:
         case 67:
         case 71:
         case 72:
         case 73:
         case 75:
         case 76:
         case 77:
         case 78:
         case 79:
         case 80:
         case 82:
         case 83:
         case 85:
         default:
            var2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
      }

      byte var1;
      switch (var0) {
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 11:
         case 13:
         case 15:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 68:
         case 69:
         case 70:
         case 74:
         case 81:
         case 84:
         case 86:
         case 87:
            var1 = 2;
            break;
         case 9:
         case 10:
         case 12:
         case 14:
         case 16:
         case 17:
         case 46:
         case 53:
         case 67:
         case 71:
         case 72:
         case 73:
         case 75:
         case 76:
         case 77:
         case 78:
         case 79:
         case 80:
         case 82:
         case 83:
         case 85:
         default:
            var1 = 3;
      }

      Object[] var3 = new Object[var1];
      switch (var0) {
         case 1:
         case 72:
            var3[0] = "module";
            break;
         case 2:
            var3[0] = "computation";
            break;
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 11:
         case 13:
         case 15:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 68:
         case 69:
         case 70:
         case 74:
         case 81:
         case 84:
         case 86:
         case 87:
            var3[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
            break;
         case 9:
         case 10:
         case 76:
         case 77:
         case 89:
         case 96:
         case 103:
         case 107:
         case 108:
         case 145:
         case 146:
         case 148:
         case 156:
         case 157:
         case 158:
         case 159:
            var3[0] = "descriptor";
            break;
         case 12:
         case 98:
         case 100:
         case 102:
         case 104:
         case 106:
         case 135:
            var3[0] = "fqName";
            break;
         case 14:
            var3[0] = "simpleName";
            break;
         case 16:
         case 17:
         case 53:
         case 88:
         case 90:
         case 91:
         case 92:
         case 93:
         case 94:
         case 95:
         case 97:
         case 99:
         case 105:
         case 109:
         case 110:
         case 111:
         case 113:
         case 114:
         case 115:
         case 116:
         case 117:
         case 118:
         case 119:
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 130:
         case 131:
         case 132:
         case 133:
         case 134:
         case 136:
         case 137:
         case 138:
         case 139:
         case 140:
         case 141:
         case 142:
         case 143:
         case 144:
         case 147:
         case 149:
         case 150:
         case 151:
         case 152:
         case 153:
         case 154:
         case 155:
         case 161:
            var3[0] = "type";
            break;
         case 46:
            var3[0] = "classSimpleName";
            break;
         case 67:
            var3[0] = "arrayType";
            break;
         case 71:
            var3[0] = "notNullArrayType";
            break;
         case 73:
            var3[0] = "primitiveType";
            break;
         case 75:
            var3[0] = "kotlinType";
            break;
         case 78:
         case 82:
            var3[0] = "projectionType";
            break;
         case 79:
         case 83:
         case 85:
            var3[0] = "argument";
            break;
         case 80:
            var3[0] = "annotations";
            break;
         case 101:
            var3[0] = "typeConstructor";
            break;
         case 112:
            var3[0] = "classDescriptor";
            break;
         case 160:
            var3[0] = "declarationDescriptor";
            break;
         default:
            var3[0] = "storageManager";
      }

      switch (var0) {
         case 3:
            var3[1] = "getAdditionalClassPartsProvider";
            break;
         case 4:
            var3[1] = "getPlatformDependentDeclarationFilter";
            break;
         case 5:
            var3[1] = "getClassDescriptorFactories";
            break;
         case 6:
            var3[1] = "getStorageManager";
            break;
         case 7:
            var3[1] = "getBuiltInsModule";
            break;
         case 8:
            var3[1] = "getBuiltInPackagesImportedByDefault";
            break;
         case 9:
         case 10:
         case 12:
         case 14:
         case 16:
         case 17:
         case 46:
         case 53:
         case 67:
         case 71:
         case 72:
         case 73:
         case 75:
         case 76:
         case 77:
         case 78:
         case 79:
         case 80:
         case 82:
         case 83:
         case 85:
         default:
            var3[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
            break;
         case 11:
            var3[1] = "getBuiltInsPackageScope";
            break;
         case 13:
            var3[1] = "getBuiltInClassByFqName";
            break;
         case 15:
            var3[1] = "getBuiltInClassByName";
            break;
         case 18:
            var3[1] = "getSuspendFunction";
            break;
         case 19:
            var3[1] = "getKFunction";
            break;
         case 20:
            var3[1] = "getKSuspendFunction";
            break;
         case 21:
            var3[1] = "getKClass";
            break;
         case 22:
            var3[1] = "getKCallable";
            break;
         case 23:
            var3[1] = "getKProperty";
            break;
         case 24:
            var3[1] = "getKProperty0";
            break;
         case 25:
            var3[1] = "getKProperty1";
            break;
         case 26:
            var3[1] = "getKProperty2";
            break;
         case 27:
            var3[1] = "getKMutableProperty0";
            break;
         case 28:
            var3[1] = "getKMutableProperty1";
            break;
         case 29:
            var3[1] = "getKMutableProperty2";
            break;
         case 30:
            var3[1] = "getIterator";
            break;
         case 31:
            var3[1] = "getIterable";
            break;
         case 32:
            var3[1] = "getMutableIterable";
            break;
         case 33:
            var3[1] = "getMutableIterator";
            break;
         case 34:
            var3[1] = "getCollection";
            break;
         case 35:
            var3[1] = "getMutableCollection";
            break;
         case 36:
            var3[1] = "getList";
            break;
         case 37:
            var3[1] = "getMutableList";
            break;
         case 38:
            var3[1] = "getSet";
            break;
         case 39:
            var3[1] = "getMutableSet";
            break;
         case 40:
            var3[1] = "getMap";
            break;
         case 41:
            var3[1] = "getMutableMap";
            break;
         case 42:
            var3[1] = "getMapEntry";
            break;
         case 43:
            var3[1] = "getMutableMapEntry";
            break;
         case 44:
            var3[1] = "getListIterator";
            break;
         case 45:
            var3[1] = "getMutableListIterator";
            break;
         case 47:
            var3[1] = "getBuiltInTypeByClassName";
            break;
         case 48:
            var3[1] = "getNothingType";
            break;
         case 49:
            var3[1] = "getNullableNothingType";
            break;
         case 50:
            var3[1] = "getAnyType";
            break;
         case 51:
            var3[1] = "getNullableAnyType";
            break;
         case 52:
            var3[1] = "getDefaultBound";
            break;
         case 54:
            var3[1] = "getPrimitiveKotlinType";
            break;
         case 55:
            var3[1] = "getNumberType";
            break;
         case 56:
            var3[1] = "getByteType";
            break;
         case 57:
            var3[1] = "getShortType";
            break;
         case 58:
            var3[1] = "getIntType";
            break;
         case 59:
            var3[1] = "getLongType";
            break;
         case 60:
            var3[1] = "getFloatType";
            break;
         case 61:
            var3[1] = "getDoubleType";
            break;
         case 62:
            var3[1] = "getCharType";
            break;
         case 63:
            var3[1] = "getBooleanType";
            break;
         case 64:
            var3[1] = "getUnitType";
            break;
         case 65:
            var3[1] = "getStringType";
            break;
         case 66:
            var3[1] = "getIterableType";
            break;
         case 68:
         case 69:
         case 70:
            var3[1] = "getArrayElementType";
            break;
         case 74:
            var3[1] = "getPrimitiveArrayKotlinType";
            break;
         case 81:
         case 84:
            var3[1] = "getArrayType";
            break;
         case 86:
            var3[1] = "getEnumType";
            break;
         case 87:
            var3[1] = "getAnnotationType";
      }

      switch (var0) {
         case 1:
            var3[2] = "setBuiltInsModule";
            break;
         case 2:
            var3[2] = "setPostponedBuiltinsModuleComputation";
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 11:
         case 13:
         case 15:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 68:
         case 69:
         case 70:
         case 74:
         case 81:
         case 84:
         case 86:
         case 87:
            break;
         case 9:
            var3[2] = "isBuiltIn";
            break;
         case 10:
            var3[2] = "isUnderKotlinPackage";
            break;
         case 12:
            var3[2] = "getBuiltInClassByFqName";
            break;
         case 14:
            var3[2] = "getBuiltInClassByName";
            break;
         case 16:
            var3[2] = "getPrimitiveClassDescriptor";
            break;
         case 17:
            var3[2] = "getPrimitiveArrayClassDescriptor";
            break;
         case 46:
            var3[2] = "getBuiltInTypeByClassName";
            break;
         case 53:
            var3[2] = "getPrimitiveKotlinType";
            break;
         case 67:
            var3[2] = "getArrayElementType";
            break;
         case 71:
         case 72:
            var3[2] = "getElementTypeForUnsignedArray";
            break;
         case 73:
            var3[2] = "getPrimitiveArrayKotlinType";
            break;
         case 75:
            var3[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
            break;
         case 76:
         case 93:
            var3[2] = "getPrimitiveType";
            break;
         case 77:
            var3[2] = "getPrimitiveArrayType";
            break;
         case 78:
         case 79:
         case 80:
         case 82:
         case 83:
            var3[2] = "getArrayType";
            break;
         case 85:
            var3[2] = "getEnumType";
            break;
         case 88:
            var3[2] = "isArray";
            break;
         case 89:
         case 90:
            var3[2] = "isArrayOrPrimitiveArray";
            break;
         case 91:
            var3[2] = "isPrimitiveArray";
            break;
         case 92:
            var3[2] = "getPrimitiveArrayElementType";
            break;
         case 94:
            var3[2] = "isPrimitiveType";
            break;
         case 95:
            var3[2] = "isPrimitiveTypeOrNullablePrimitiveType";
            break;
         case 96:
            var3[2] = "isPrimitiveClass";
            break;
         case 97:
         case 98:
         case 99:
         case 100:
            var3[2] = "isConstructedFromGivenClass";
            break;
         case 101:
         case 102:
            var3[2] = "isTypeConstructorForGivenClass";
            break;
         case 103:
         case 104:
            var3[2] = "classFqNameEquals";
            break;
         case 105:
         case 106:
            var3[2] = "isNotNullConstructedFromGivenClass";
            break;
         case 107:
            var3[2] = "isSpecialClassWithNoSupertypes";
            break;
         case 108:
         case 109:
            var3[2] = "isAny";
            break;
         case 110:
         case 112:
            var3[2] = "isBoolean";
            break;
         case 111:
            var3[2] = "isBooleanOrNullableBoolean";
            break;
         case 113:
            var3[2] = "isNumber";
            break;
         case 114:
            var3[2] = "isChar";
            break;
         case 115:
            var3[2] = "isCharOrNullableChar";
            break;
         case 116:
            var3[2] = "isInt";
            break;
         case 117:
            var3[2] = "isByte";
            break;
         case 118:
            var3[2] = "isLong";
            break;
         case 119:
            var3[2] = "isLongOrNullableLong";
            break;
         case 120:
            var3[2] = "isShort";
            break;
         case 121:
            var3[2] = "isFloat";
            break;
         case 122:
            var3[2] = "isFloatOrNullableFloat";
            break;
         case 123:
            var3[2] = "isDouble";
            break;
         case 124:
            var3[2] = "isUByte";
            break;
         case 125:
            var3[2] = "isUShort";
            break;
         case 126:
            var3[2] = "isUInt";
            break;
         case 127:
            var3[2] = "isULong";
            break;
         case 128:
            var3[2] = "isUByteArray";
            break;
         case 129:
            var3[2] = "isUShortArray";
            break;
         case 130:
            var3[2] = "isUIntArray";
            break;
         case 131:
            var3[2] = "isULongArray";
            break;
         case 132:
            var3[2] = "isUnsignedArrayType";
            break;
         case 133:
            var3[2] = "isDoubleOrNullableDouble";
            break;
         case 134:
         case 135:
            var3[2] = "isConstructedFromGivenClassAndNotNullable";
            break;
         case 136:
            var3[2] = "isNothing";
            break;
         case 137:
            var3[2] = "isNullableNothing";
            break;
         case 138:
            var3[2] = "isNothingOrNullableNothing";
            break;
         case 139:
            var3[2] = "isAnyOrNullableAny";
            break;
         case 140:
            var3[2] = "isNullableAny";
            break;
         case 141:
            var3[2] = "isDefaultBound";
            break;
         case 142:
            var3[2] = "isUnit";
            break;
         case 143:
            var3[2] = "isUnitOrNullableUnit";
            break;
         case 144:
            var3[2] = "isBooleanOrSubtype";
            break;
         case 145:
            var3[2] = "isMemberOfAny";
            break;
         case 146:
         case 147:
            var3[2] = "isEnum";
            break;
         case 148:
         case 149:
            var3[2] = "isComparable";
            break;
         case 150:
            var3[2] = "isCollectionOrNullableCollection";
            break;
         case 151:
            var3[2] = "isListOrNullableList";
            break;
         case 152:
            var3[2] = "isSetOrNullableSet";
            break;
         case 153:
            var3[2] = "isMapOrNullableMap";
            break;
         case 154:
            var3[2] = "isIterableOrNullableIterable";
            break;
         case 155:
            var3[2] = "isThrowableOrNullableThrowable";
            break;
         case 156:
            var3[2] = "isThrowable";
            break;
         case 157:
            var3[2] = "isKClass";
            break;
         case 158:
            var3[2] = "isNonPrimitiveArray";
            break;
         case 159:
            var3[2] = "isCloneable";
            break;
         case 160:
            var3[2] = "isDeprecated";
            break;
         case 161:
            var3[2] = "isNotNullOrNullableFunctionSupertype";
            break;
         default:
            var3[2] = "<init>";
      }

      var2 = String.format(var2, var3);
      Object var4;
      switch (var0) {
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 11:
         case 13:
         case 15:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 68:
         case 69:
         case 70:
         case 74:
         case 81:
         case 84:
         case 86:
         case 87:
            var4 = new IllegalStateException(var2);
            break;
         case 9:
         case 10:
         case 12:
         case 14:
         case 16:
         case 17:
         case 46:
         case 53:
         case 67:
         case 71:
         case 72:
         case 73:
         case 75:
         case 76:
         case 77:
         case 78:
         case 79:
         case 80:
         case 82:
         case 83:
         case 85:
         default:
            var4 = new IllegalArgumentException(var2);
      }

      throw var4;
   }

   protected KotlinBuiltIns(StorageManager var1) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super();
      this.storageManager = var1;
      this.builtInPackagesImportedByDefault = var1.createLazyValue(new Function0<Collection<PackageViewDescriptor>>(this) {
         final KotlinBuiltIns this$0;

         {
            this.this$0 = var1;
         }

         public Collection<PackageViewDescriptor> invoke() {
            return Arrays.asList(this.this$0.getBuiltInsModule().getPackage(StandardNames.BUILT_INS_PACKAGE_FQ_NAME), this.this$0.getBuiltInsModule().getPackage(StandardNames.COLLECTIONS_PACKAGE_FQ_NAME), this.this$0.getBuiltInsModule().getPackage(StandardNames.RANGES_PACKAGE_FQ_NAME), this.this$0.getBuiltInsModule().getPackage(StandardNames.ANNOTATION_PACKAGE_FQ_NAME));
         }
      });
      this.primitives = var1.createLazyValue(new Function0<Primitives>(this) {
         final KotlinBuiltIns this$0;

         {
            this.this$0 = var1;
         }

         public Primitives invoke() {
            EnumMap var9 = new EnumMap(PrimitiveType.class);
            HashMap var3 = new HashMap();
            HashMap var6 = new HashMap();
            PrimitiveType[] var4 = PrimitiveType.values();
            int var2 = var4.length;

            for(int var1 = 0; var1 < var2; ++var1) {
               PrimitiveType var5 = var4[var1];
               SimpleType var7 = this.this$0.getBuiltInTypeByClassName(var5.getTypeName().asString());
               SimpleType var8 = this.this$0.getBuiltInTypeByClassName(var5.getArrayTypeName().asString());
               var9.put(var5, var8);
               var3.put(var7, var8);
               var6.put(var8, var7);
            }

            return new Primitives(var9, var3, var6);
         }
      });
      this.builtInClassesByName = var1.createMemoizedFunction(new Function1<Name, ClassDescriptor>(this) {
         final KotlinBuiltIns this$0;

         {
            this.this$0 = var1;
         }

         public ClassDescriptor invoke(Name var1) {
            ClassifierDescriptor var3 = this.this$0.getBuiltInsPackageScope().getContributedClassifier(var1, NoLookupLocation.FROM_BUILTINS);
            StringBuilder var2;
            if (var3 != null) {
               if (var3 instanceof ClassDescriptor) {
                  return (ClassDescriptor)var3;
               } else {
                  var2 = new StringBuilder();
                  var2.append("Must be a class descriptor ");
                  var2.append(var1);
                  var2.append(", but was ");
                  var2.append(var3);
                  throw new AssertionError(var2.toString());
               }
            } else {
               var2 = new StringBuilder();
               var2.append("Built-in class ");
               var2.append(StandardNames.BUILT_INS_PACKAGE_FQ_NAME.child(var1));
               var2.append(" is not found");
               throw new AssertionError(var2.toString());
            }
         }
      });
   }

   private static boolean classFqNameEquals(ClassifierDescriptor var0, FqNameUnsafe var1) {
      if (var0 == null) {
         $$$reportNull$$$0(103);
      }

      if (var1 == null) {
         $$$reportNull$$$0(104);
      }

      boolean var2;
      if (var0.getName().equals(var1.shortName()) && var1.equals(DescriptorUtils.getFqName(var0))) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private ClassDescriptor getBuiltInClassByName(String var1) {
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      ClassDescriptor var2 = (ClassDescriptor)this.builtInClassesByName.invoke(Name.identifier(var1));
      if (var2 == null) {
         $$$reportNull$$$0(15);
      }

      return var2;
   }

   private SimpleType getBuiltInTypeByClassName(String var1) {
      if (var1 == null) {
         $$$reportNull$$$0(46);
      }

      SimpleType var2 = this.getBuiltInClassByName(var1).getDefaultType();
      if (var2 == null) {
         $$$reportNull$$$0(47);
      }

      return var2;
   }

   private static KotlinType getElementTypeForUnsignedArray(KotlinType var0, ModuleDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(71);
      }

      if (var1 == null) {
         $$$reportNull$$$0(72);
      }

      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      if (var2 == null) {
         return null;
      } else if (!UnsignedTypes.INSTANCE.isShortNameOfUnsignedArray(var2.getName())) {
         return null;
      } else {
         ClassId var3 = DescriptorUtilsKt.getClassId(var2);
         if (var3 == null) {
            return null;
         } else {
            var3 = UnsignedTypes.INSTANCE.getUnsignedClassIdByArrayClassId(var3);
            if (var3 == null) {
               return null;
            } else {
               ClassDescriptor var4 = FindClassInModuleKt.findClassAcrossModuleDependencies(var1, var3);
               return var4 == null ? null : var4.getDefaultType();
            }
         }
      }
   }

   public static PrimitiveType getPrimitiveArrayElementType(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(92);
      }

      ClassifierDescriptor var1 = var0.getConstructor().getDeclarationDescriptor();
      PrimitiveType var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = getPrimitiveArrayType(var1);
      }

      return var2;
   }

   public static PrimitiveType getPrimitiveArrayType(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(77);
      }

      PrimitiveType var1;
      if (StandardNames.FqNames.primitiveArrayTypeShortNames.contains(var0.getName())) {
         var1 = (PrimitiveType)StandardNames.FqNames.arrayClassFqNameToPrimitiveType.get(DescriptorUtils.getFqName(var0));
      } else {
         var1 = null;
      }

      return var1;
   }

   private ClassDescriptor getPrimitiveClassDescriptor(PrimitiveType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      return this.getBuiltInClassByName(var1.getTypeName().asString());
   }

   public static PrimitiveType getPrimitiveType(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(76);
      }

      PrimitiveType var1;
      if (StandardNames.FqNames.primitiveTypeShortNames.contains(var0.getName())) {
         var1 = (PrimitiveType)StandardNames.FqNames.fqNameToPrimitiveType.get(DescriptorUtils.getFqName(var0));
      } else {
         var1 = null;
      }

      return var1;
   }

   public static boolean isAny(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(108);
      }

      return classFqNameEquals(var0, StandardNames.FqNames.any);
   }

   public static boolean isAnyOrNullableAny(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(139);
      }

      return isConstructedFromGivenClass(var0, StandardNames.FqNames.any);
   }

   public static boolean isArray(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(88);
      }

      return isConstructedFromGivenClass(var0, StandardNames.FqNames.array);
   }

   public static boolean isArrayOrPrimitiveArray(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(89);
      }

      boolean var1;
      if (!classFqNameEquals(var0, StandardNames.FqNames.array) && getPrimitiveArrayType(var0) == null) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isArrayOrPrimitiveArray(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(90);
      }

      boolean var1;
      if (!isArray(var0) && !isPrimitiveArray(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isBuiltIn(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(9);
      }

      boolean var1 = false;
      if (DescriptorUtils.getParentOfType(var0, BuiltInsPackageFragment.class, false) != null) {
         var1 = true;
      }

      return var1;
   }

   private static boolean isConstructedFromGivenClass(KotlinType var0, FqNameUnsafe var1) {
      if (var0 == null) {
         $$$reportNull$$$0(97);
      }

      if (var1 == null) {
         $$$reportNull$$$0(98);
      }

      return isTypeConstructorForGivenClass(var0.getConstructor(), var1);
   }

   private static boolean isConstructedFromGivenClassAndNotNullable(KotlinType var0, FqNameUnsafe var1) {
      if (var0 == null) {
         $$$reportNull$$$0(134);
      }

      if (var1 == null) {
         $$$reportNull$$$0(135);
      }

      boolean var2;
      if (isConstructedFromGivenClass(var0, var1) && !var0.isMarkedNullable()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean isDefaultBound(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(141);
      }

      return isNullableAny(var0);
   }

   public static boolean isDeprecated(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(160);
      }

      boolean var1 = var0.getOriginal().getAnnotations().hasAnnotation(StandardNames.FqNames.deprecated);
      boolean var2 = true;
      if (var1) {
         return true;
      } else if (!(var0 instanceof PropertyDescriptor)) {
         return false;
      } else {
         PropertyDescriptor var4 = (PropertyDescriptor)var0;
         boolean var3 = var4.isVar();
         PropertyGetterDescriptor var5 = var4.getGetter();
         PropertySetterDescriptor var6 = var4.getSetter();
         if (var5 != null && isDeprecated(var5)) {
            var1 = var2;
            if (!var3) {
               return var1;
            }

            if (var6 != null && isDeprecated(var6)) {
               var1 = var2;
               return var1;
            }
         }

         var1 = false;
         return var1;
      }
   }

   public static boolean isKClass(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(157);
      }

      return classFqNameEquals(var0, StandardNames.FqNames.kClass);
   }

   private static boolean isNotNullConstructedFromGivenClass(KotlinType var0, FqNameUnsafe var1) {
      if (var0 == null) {
         $$$reportNull$$$0(105);
      }

      if (var1 == null) {
         $$$reportNull$$$0(106);
      }

      boolean var2;
      if (!var0.isMarkedNullable() && isConstructedFromGivenClass(var0, var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean isNothing(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(136);
      }

      boolean var1;
      if (isNothingOrNullableNothing(var0) && !TypeUtils.isNullableType(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isNothingOrNullableNothing(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(138);
      }

      return isConstructedFromGivenClass(var0, StandardNames.FqNames.nothing);
   }

   public static boolean isNullableAny(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(140);
      }

      boolean var1;
      if (isAnyOrNullableAny(var0) && var0.isMarkedNullable()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isPrimitiveArray(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(91);
      }

      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      boolean var1;
      if (var2 != null && getPrimitiveArrayType(var2) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isPrimitiveClass(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(96);
      }

      boolean var1;
      if (getPrimitiveType(var0) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isPrimitiveType(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(94);
      }

      boolean var1;
      if (!var0.isMarkedNullable() && isPrimitiveTypeOrNullablePrimitiveType(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isPrimitiveTypeOrNullablePrimitiveType(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(95);
      }

      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      boolean var1;
      if (var2 instanceof ClassDescriptor && isPrimitiveClass((ClassDescriptor)var2)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isSpecialClassWithNoSupertypes(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(107);
      }

      boolean var1;
      if (!classFqNameEquals(var0, StandardNames.FqNames.any) && !classFqNameEquals(var0, StandardNames.FqNames.nothing)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isString(KotlinType var0) {
      boolean var1;
      if (var0 != null && isNotNullConstructedFromGivenClass(var0, StandardNames.FqNames.string)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isTypeConstructorForGivenClass(TypeConstructor var0, FqNameUnsafe var1) {
      if (var0 == null) {
         $$$reportNull$$$0(101);
      }

      if (var1 == null) {
         $$$reportNull$$$0(102);
      }

      ClassifierDescriptor var3 = var0.getDeclarationDescriptor();
      boolean var2;
      if (var3 instanceof ClassDescriptor && classFqNameEquals(var3, var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean isUByteArray(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(128);
      }

      return isConstructedFromGivenClassAndNotNullable(var0, StandardNames.FqNames.uByteArrayFqName.toUnsafe());
   }

   public static boolean isUIntArray(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(130);
      }

      return isConstructedFromGivenClassAndNotNullable(var0, StandardNames.FqNames.uIntArrayFqName.toUnsafe());
   }

   public static boolean isULongArray(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(131);
      }

      return isConstructedFromGivenClassAndNotNullable(var0, StandardNames.FqNames.uLongArrayFqName.toUnsafe());
   }

   public static boolean isUShortArray(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(129);
      }

      return isConstructedFromGivenClassAndNotNullable(var0, StandardNames.FqNames.uShortArrayFqName.toUnsafe());
   }

   public static boolean isUnderKotlinPackage(DeclarationDescriptor var0) {
      DeclarationDescriptor var1 = var0;
      if (var0 == null) {
         $$$reportNull$$$0(10);
         var1 = var0;
      }

      while(var1 != null) {
         if (var1 instanceof PackageFragmentDescriptor) {
            return ((PackageFragmentDescriptor)var1).getFqName().startsWith(StandardNames.BUILT_INS_PACKAGE_NAME);
         }

         var1 = var1.getContainingDeclaration();
      }

      return false;
   }

   public static boolean isUnit(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(142);
      }

      return isNotNullConstructedFromGivenClass(var0, StandardNames.FqNames.unit);
   }

   public static boolean isUnsignedArrayType(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(132);
      }

      boolean var1;
      if (!isUByteArray(var0) && !isUShortArray(var0) && !isUIntArray(var0) && !isULongArray(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   protected void createBuiltInsModule(boolean var1) {
      ModuleDescriptorImpl var2 = new ModuleDescriptorImpl(BUILTINS_MODULE_NAME, this.storageManager, this, (TargetPlatform)null);
      this.builtInsModule = var2;
      var2.initialize(BuiltInsLoader.Companion.getInstance().createPackageFragmentProvider(this.storageManager, this.builtInsModule, this.getClassDescriptorFactories(), this.getPlatformDependentDeclarationFilter(), this.getAdditionalClassPartsProvider(), var1));
      var2 = this.builtInsModule;
      var2.setDependencies(var2);
   }

   protected AdditionalClassPartsProvider getAdditionalClassPartsProvider() {
      AdditionalClassPartsProvider.None var1 = AdditionalClassPartsProvider.None.INSTANCE;
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      return var1;
   }

   public ClassDescriptor getAny() {
      return this.getBuiltInClassByName("Any");
   }

   public SimpleType getAnyType() {
      SimpleType var1 = this.getAny().getDefaultType();
      if (var1 == null) {
         $$$reportNull$$$0(50);
      }

      return var1;
   }

   public ClassDescriptor getArray() {
      return this.getBuiltInClassByName("Array");
   }

   public KotlinType getArrayElementType(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(67);
      }

      if (isArray(var1)) {
         if (var1.getArguments().size() == 1) {
            var1 = ((TypeProjection)var1.getArguments().get(0)).getType();
            if (var1 == null) {
               $$$reportNull$$$0(68);
            }

            return var1;
         } else {
            throw new IllegalStateException();
         }
      } else {
         KotlinType var2 = TypeUtils.makeNotNullable(var1);
         KotlinType var3 = (KotlinType)((Primitives)this.primitives.invoke()).kotlinArrayTypeToPrimitiveKotlinType.get(var2);
         if (var3 != null) {
            if (var3 == null) {
               $$$reportNull$$$0(69);
            }

            return var3;
         } else {
            ModuleDescriptor var5 = DescriptorUtils.getContainingModuleOrNull(var2);
            if (var5 != null) {
               var2 = getElementTypeForUnsignedArray(var2, var5);
               if (var2 != null) {
                  if (var2 == null) {
                     $$$reportNull$$$0(70);
                  }

                  return var2;
               }
            }

            StringBuilder var4 = new StringBuilder();
            var4.append("not array: ");
            var4.append(var1);
            throw new IllegalStateException(var4.toString());
         }
      }
   }

   public SimpleType getArrayType(Variance var1, KotlinType var2) {
      if (var1 == null) {
         $$$reportNull$$$0(82);
      }

      if (var2 == null) {
         $$$reportNull$$$0(83);
      }

      SimpleType var3 = this.getArrayType(var1, var2, Annotations.Companion.getEMPTY());
      if (var3 == null) {
         $$$reportNull$$$0(84);
      }

      return var3;
   }

   public SimpleType getArrayType(Variance var1, KotlinType var2, Annotations var3) {
      if (var1 == null) {
         $$$reportNull$$$0(78);
      }

      if (var2 == null) {
         $$$reportNull$$$0(79);
      }

      if (var3 == null) {
         $$$reportNull$$$0(80);
      }

      List var4 = Collections.singletonList(new TypeProjectionImpl(var1, var2));
      SimpleType var5 = KotlinTypeFactory.simpleNotNullType(TypeAttributesKt.toDefaultAttributes(var3), this.getArray(), var4);
      if (var5 == null) {
         $$$reportNull$$$0(81);
      }

      return var5;
   }

   public SimpleType getBooleanType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.BOOLEAN);
      if (var1 == null) {
         $$$reportNull$$$0(63);
      }

      return var1;
   }

   public ClassDescriptor getBuiltInClassByFqName(FqName var1) {
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      ClassDescriptor var2 = DescriptorUtilKt.resolveClassByFqName(this.getBuiltInsModule(), var1, NoLookupLocation.FROM_BUILTINS);
      if (var2 == null) {
         $$$reportNull$$$0(13);
      }

      return var2;
   }

   public ModuleDescriptorImpl getBuiltInsModule() {
      if (this.builtInsModule == null) {
         this.builtInsModule = (ModuleDescriptorImpl)this.postponedBuiltInsModule.invoke();
      }

      ModuleDescriptorImpl var1 = this.builtInsModule;
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   public MemberScope getBuiltInsPackageScope() {
      MemberScope var1 = this.getBuiltInsModule().getPackage(StandardNames.BUILT_INS_PACKAGE_FQ_NAME).getMemberScope();
      if (var1 == null) {
         $$$reportNull$$$0(11);
      }

      return var1;
   }

   public SimpleType getByteType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.BYTE);
      if (var1 == null) {
         $$$reportNull$$$0(56);
      }

      return var1;
   }

   public SimpleType getCharType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.CHAR);
      if (var1 == null) {
         $$$reportNull$$$0(62);
      }

      return var1;
   }

   protected Iterable<ClassDescriptorFactory> getClassDescriptorFactories() {
      List var1 = Collections.singletonList(new BuiltInFictitiousFunctionClassFactory(this.storageManager, this.getBuiltInsModule()));
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public ClassDescriptor getCollection() {
      ClassDescriptor var1 = this.getBuiltInClassByFqName(StandardNames.FqNames.collection);
      if (var1 == null) {
         $$$reportNull$$$0(34);
      }

      return var1;
   }

   public ClassDescriptor getComparable() {
      return this.getBuiltInClassByName("Comparable");
   }

   public SimpleType getDefaultBound() {
      SimpleType var1 = this.getNullableAnyType();
      if (var1 == null) {
         $$$reportNull$$$0(52);
      }

      return var1;
   }

   public SimpleType getDoubleType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.DOUBLE);
      if (var1 == null) {
         $$$reportNull$$$0(61);
      }

      return var1;
   }

   public SimpleType getFloatType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.FLOAT);
      if (var1 == null) {
         $$$reportNull$$$0(60);
      }

      return var1;
   }

   public ClassDescriptor getFunction(int var1) {
      return this.getBuiltInClassByName(StandardNames.getFunctionName(var1));
   }

   public SimpleType getIntType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.INT);
      if (var1 == null) {
         $$$reportNull$$$0(58);
      }

      return var1;
   }

   public ClassDescriptor getKClass() {
      ClassDescriptor var1 = this.getBuiltInClassByFqName(StandardNames.FqNames.kClass.toSafe());
      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      return var1;
   }

   public SimpleType getLongType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.LONG);
      if (var1 == null) {
         $$$reportNull$$$0(59);
      }

      return var1;
   }

   public ClassDescriptor getNothing() {
      return this.getBuiltInClassByName("Nothing");
   }

   public SimpleType getNothingType() {
      SimpleType var1 = this.getNothing().getDefaultType();
      if (var1 == null) {
         $$$reportNull$$$0(48);
      }

      return var1;
   }

   public SimpleType getNullableAnyType() {
      SimpleType var1 = this.getAnyType().makeNullableAsSpecified(true);
      if (var1 == null) {
         $$$reportNull$$$0(51);
      }

      return var1;
   }

   public SimpleType getNullableNothingType() {
      SimpleType var1 = this.getNothingType().makeNullableAsSpecified(true);
      if (var1 == null) {
         $$$reportNull$$$0(49);
      }

      return var1;
   }

   public ClassDescriptor getNumber() {
      return this.getBuiltInClassByName("Number");
   }

   public SimpleType getNumberType() {
      SimpleType var1 = this.getNumber().getDefaultType();
      if (var1 == null) {
         $$$reportNull$$$0(55);
      }

      return var1;
   }

   protected PlatformDependentDeclarationFilter getPlatformDependentDeclarationFilter() {
      PlatformDependentDeclarationFilter.NoPlatformDependent var1 = PlatformDependentDeclarationFilter.NoPlatformDependent.INSTANCE;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public SimpleType getPrimitiveArrayKotlinType(PrimitiveType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(73);
      }

      SimpleType var2 = (SimpleType)((Primitives)this.primitives.invoke()).primitiveTypeToArrayKotlinType.get(var1);
      if (var2 == null) {
         $$$reportNull$$$0(74);
      }

      return var2;
   }

   public SimpleType getPrimitiveKotlinType(PrimitiveType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(53);
      }

      SimpleType var2 = this.getPrimitiveClassDescriptor(var1).getDefaultType();
      if (var2 == null) {
         $$$reportNull$$$0(54);
      }

      return var2;
   }

   public SimpleType getShortType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.SHORT);
      if (var1 == null) {
         $$$reportNull$$$0(57);
      }

      return var1;
   }

   protected StorageManager getStorageManager() {
      StorageManager var1 = this.storageManager;
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   public ClassDescriptor getString() {
      return this.getBuiltInClassByName("String");
   }

   public SimpleType getStringType() {
      SimpleType var1 = this.getString().getDefaultType();
      if (var1 == null) {
         $$$reportNull$$$0(65);
      }

      return var1;
   }

   public ClassDescriptor getSuspendFunction(int var1) {
      ClassDescriptor var2 = this.getBuiltInClassByFqName(StandardNames.COROUTINES_PACKAGE_FQ_NAME.child(Name.identifier(StandardNames.getSuspendFunctionName(var1))));
      if (var2 == null) {
         $$$reportNull$$$0(18);
      }

      return var2;
   }

   public ClassDescriptor getUnit() {
      return this.getBuiltInClassByName("Unit");
   }

   public SimpleType getUnitType() {
      SimpleType var1 = this.getUnit().getDefaultType();
      if (var1 == null) {
         $$$reportNull$$$0(64);
      }

      return var1;
   }

   public void setBuiltInsModule(ModuleDescriptorImpl var1) {
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      this.storageManager.compute(new Function0<Void>(this, var1) {
         final KotlinBuiltIns this$0;
         final ModuleDescriptorImpl val$module;

         {
            this.this$0 = var1;
            this.val$module = var2;
         }

         public Void invoke() {
            if (this.this$0.builtInsModule == null) {
               this.this$0.builtInsModule = this.val$module;
               return null;
            } else {
               StringBuilder var1 = new StringBuilder();
               var1.append("Built-ins module is already set: ");
               var1.append(this.this$0.builtInsModule);
               var1.append(" (attempting to reset to ");
               var1.append(this.val$module);
               var1.append(")");
               throw new AssertionError(var1.toString());
            }
         }
      });
   }

   private static class Primitives {
      public final Map<SimpleType, SimpleType> kotlinArrayTypeToPrimitiveKotlinType;
      public final Map<KotlinType, SimpleType> primitiveKotlinTypeToKotlinArrayType;
      public final Map<PrimitiveType, SimpleType> primitiveTypeToArrayKotlinType;

      // $FF: synthetic method
      private static void $$$reportNull$$$0(int var0) {
         Object[] var1 = new Object[3];
         if (var0 != 1) {
            if (var0 != 2) {
               var1[0] = "primitiveTypeToArrayKotlinType";
            } else {
               var1[0] = "kotlinArrayTypeToPrimitiveKotlinType";
            }
         } else {
            var1[0] = "primitiveKotlinTypeToKotlinArrayType";
         }

         var1[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
         var1[2] = "<init>";
         throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", var1));
      }

      private Primitives(Map<PrimitiveType, SimpleType> var1, Map<KotlinType, SimpleType> var2, Map<SimpleType, SimpleType> var3) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         if (var3 == null) {
            $$$reportNull$$$0(2);
         }

         super();
         this.primitiveTypeToArrayKotlinType = var1;
         this.primitiveKotlinTypeToKotlinArrayType = var2;
         this.kotlinArrayTypeToPrimitiveKotlinType = var3;
      }

      // $FF: synthetic method
      Primitives(Map var1, Map var2, Map var3, Object var4) {
         this(var1, var2, var3);
      }
   }
}
