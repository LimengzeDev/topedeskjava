package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

public final class UnsignedTypes {
   public static final UnsignedTypes INSTANCE = new UnsignedTypes();
   private static final HashMap<ClassId, ClassId> arrayClassIdToUnsignedClassId;
   private static final Set<Name> arrayClassesShortNames;
   private static final Set<Name> unsignedArrayTypeNames;
   private static final HashMap<UnsignedArrayType, Name> unsignedArrayTypeToArrayCall;
   private static final HashMap<ClassId, ClassId> unsignedClassIdToArrayClassId;
   private static final Set<Name> unsignedTypeNames;

   static {
      UnsignedType[] var3 = UnsignedType.values();
      Collection var4 = (Collection)(new ArrayList(var3.length));
      int var2 = var3.length;
      byte var1 = 0;

      int var0;
      for(var0 = 0; var0 < var2; ++var0) {
         var4.add(var3[var0].getTypeName());
      }

      unsignedTypeNames = CollectionsKt.toSet((Iterable)((List)var4));
      UnsignedArrayType[] var5 = UnsignedArrayType.values();
      var4 = (Collection)(new ArrayList(var5.length));
      var2 = var5.length;

      for(var0 = 0; var0 < var2; ++var0) {
         var4.add(var5[var0].getTypeName());
      }

      unsignedArrayTypeNames = CollectionsKt.toSet((Iterable)((List)var4));
      arrayClassIdToUnsignedClassId = new HashMap();
      unsignedClassIdToArrayClassId = new HashMap();
      unsignedArrayTypeToArrayCall = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(UnsignedArrayType.UBYTEARRAY, Name.identifier("ubyteArrayOf")), TuplesKt.to(UnsignedArrayType.USHORTARRAY, Name.identifier("ushortArrayOf")), TuplesKt.to(UnsignedArrayType.UINTARRAY, Name.identifier("uintArrayOf")), TuplesKt.to(UnsignedArrayType.ULONGARRAY, Name.identifier("ulongArrayOf"))});
      UnsignedType[] var7 = UnsignedType.values();
      Collection var6 = (Collection)((Set)(new LinkedHashSet()));
      var2 = var7.length;

      for(var0 = 0; var0 < var2; ++var0) {
         var6.add(var7[var0].getArrayClassId().getShortClassName());
      }

      arrayClassesShortNames = (Set)var6;
      var3 = UnsignedType.values();
      var2 = var3.length;

      for(var0 = var1; var0 < var2; ++var0) {
         UnsignedType var8 = var3[var0];
         ((Map)arrayClassIdToUnsignedClassId).put(var8.getArrayClassId(), var8.getClassId());
         ((Map)unsignedClassIdToArrayClassId).put(var8.getClassId(), var8.getArrayClassId());
      }

   }

   private UnsignedTypes() {
   }

   @JvmStatic
   public static final boolean isUnsignedType(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "type");
      if (TypeUtils.noExpectedType(var0)) {
         return false;
      } else {
         ClassifierDescriptor var1 = var0.getConstructor().getDeclarationDescriptor();
         return var1 == null ? false : INSTANCE.isUnsignedClass((DeclarationDescriptor)var1);
      }
   }

   public final ClassId getUnsignedClassIdByArrayClassId(ClassId var1) {
      Intrinsics.checkNotNullParameter(var1, "arrayClassId");
      return (ClassId)arrayClassIdToUnsignedClassId.get(var1);
   }

   public final boolean isShortNameOfUnsignedArray(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      return arrayClassesShortNames.contains(var1);
   }

   public final boolean isUnsignedClass(DeclarationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      DeclarationDescriptor var3 = var1.getContainingDeclaration();
      boolean var2;
      if (var3 instanceof PackageFragmentDescriptor && Intrinsics.areEqual(((PackageFragmentDescriptor)var3).getFqName(), StandardNames.BUILT_INS_PACKAGE_FQ_NAME) && unsignedTypeNames.contains(var1.getName())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
