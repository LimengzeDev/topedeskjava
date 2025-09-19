package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.BooleanValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.CharValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.DoubleValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.FloatValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.LongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ShortValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.StringValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UIntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ULongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UShortValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public final class AnnotationDeserializer {
   private final ModuleDescriptor module;
   private final NotFoundClasses notFoundClasses;

   public AnnotationDeserializer(ModuleDescriptor var1, NotFoundClasses var2) {
      Intrinsics.checkNotNullParameter(var1, "module");
      Intrinsics.checkNotNullParameter(var2, "notFoundClasses");
      super();
      this.module = var1;
      this.notFoundClasses = var2;
   }

   private final boolean doesValueConformToExpectedType(ConstantValue<?> var1, KotlinType var2, ProtoBuf.Annotation.Argument.Value var3) {
      ProtoBuf.Annotation.Argument.Value.Type var6 = var3.getType();
      int var4;
      if (var6 == null) {
         var4 = -1;
      } else {
         var4 = AnnotationDeserializer.WhenMappings.$EnumSwitchMapping$0[var6.ordinal()];
      }

      boolean var5 = false;
      if (var4 != 10) {
         if (var4 != 13) {
            var5 = Intrinsics.areEqual(var1.getType(this.module), var2);
            return var5;
         }

         boolean var13;
         if (var1 instanceof ArrayValue && ((List)((ArrayValue)var1).getValue()).size() == var3.getArrayElementList().size()) {
            var13 = true;
         } else {
            var13 = false;
         }

         if (!var13) {
            StringBuilder var12 = new StringBuilder();
            var12.append("Deserialized ArrayValue should have the same number of elements as the original array value: ");
            var12.append(var1);
            throw new IllegalStateException(var12.toString().toString());
         }

         var2 = this.getBuiltIns().getArrayElementType(var2);
         Intrinsics.checkNotNullExpressionValue(var2, "builtIns.getArrayElementType(expectedType)");
         ArrayValue var9 = (ArrayValue)var1;
         Iterable var14 = (Iterable)CollectionsKt.getIndices((Collection)var9.getValue());
         if (!(var14 instanceof Collection) || !((Collection)var14).isEmpty()) {
            Iterator var8 = var14.iterator();

            while(var8.hasNext()) {
               var4 = ((IntIterator)var8).nextInt();
               ConstantValue var15 = (ConstantValue)((List)var9.getValue()).get(var4);
               ProtoBuf.Annotation.Argument.Value var7 = var3.getArrayElement(var4);
               Intrinsics.checkNotNullExpressionValue(var7, "value.getArrayElement(i)");
               if (!this.doesValueConformToExpectedType(var15, var2, var7)) {
                  return var5;
               }
            }
         }
      } else {
         ClassifierDescriptor var10 = var2.getConstructor().getDeclarationDescriptor();
         ClassDescriptor var11;
         if (var10 instanceof ClassDescriptor) {
            var11 = (ClassDescriptor)var10;
         } else {
            var11 = null;
         }

         if (var11 != null && !KotlinBuiltIns.isKClass(var11)) {
            return var5;
         }
      }

      var5 = true;
      return var5;
   }

   private final KotlinBuiltIns getBuiltIns() {
      return this.module.getBuiltIns();
   }

   private final Pair<Name, ConstantValue<?>> resolveArgument(ProtoBuf.Annotation.Argument var1, Map<Name, ? extends ValueParameterDescriptor> var2, NameResolver var3) {
      ValueParameterDescriptor var4 = (ValueParameterDescriptor)var2.get(NameResolverUtilKt.getName(var3, var1.getNameId()));
      if (var4 == null) {
         return null;
      } else {
         Name var6 = NameResolverUtilKt.getName(var3, var1.getNameId());
         KotlinType var7 = var4.getType();
         Intrinsics.checkNotNullExpressionValue(var7, "parameter.type");
         ProtoBuf.Annotation.Argument.Value var5 = var1.getValue();
         Intrinsics.checkNotNullExpressionValue(var5, "proto.value");
         return new Pair(var6, this.resolveValueAndCheckExpectedType(var7, var5, var3));
      }
   }

   private final ClassDescriptor resolveClass(ClassId var1) {
      return FindClassInModuleKt.findNonGenericClassAcrossDependencies(this.module, var1, this.notFoundClasses);
   }

   private final ConstantValue<?> resolveValueAndCheckExpectedType(KotlinType var1, ProtoBuf.Annotation.Argument.Value var2, NameResolver var3) {
      ConstantValue var5 = this.resolveValue(var1, var2, var3);
      if (!this.doesValueConformToExpectedType(var5, var1, var2)) {
         var5 = null;
      }

      ConstantValue var4 = var5;
      if (var5 == null) {
         ErrorValue.Companion var6 = ErrorValue.Companion;
         StringBuilder var7 = new StringBuilder();
         var7.append("Unexpected argument value: actual type ");
         var7.append(var2.getType());
         var7.append(" != expected type ");
         var7.append(var1);
         var4 = (ConstantValue)var6.create(var7.toString());
      }

      return var4;
   }

   public final AnnotationDescriptor deserializeAnnotation(ProtoBuf.Annotation var1, NameResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      ClassDescriptor var5 = this.resolveClass(NameResolverUtilKt.getClassId(var2, var1.getId()));
      Map var4 = MapsKt.emptyMap();
      Map var3 = var4;
      if (var1.getArgumentCount() != 0) {
         DeclarationDescriptor var6 = (DeclarationDescriptor)var5;
         var3 = var4;
         if (!ErrorUtils.isError(var6)) {
            var3 = var4;
            if (DescriptorUtils.isAnnotationClass(var6)) {
               Collection var9 = var5.getConstructors();
               Intrinsics.checkNotNullExpressionValue(var9, "annotationClass.constructors");
               ClassConstructorDescriptor var14 = (ClassConstructorDescriptor)CollectionsKt.singleOrNull((Iterable)var9);
               var3 = var4;
               if (var14 != null) {
                  List var11 = var14.getValueParameters();
                  Intrinsics.checkNotNullExpressionValue(var11, "constructor.valueParameters");
                  Iterable var10 = (Iterable)var11;
                  var3 = (Map)(new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(var10, 10)), 16)));
                  Iterator var15 = var10.iterator();

                  while(var15.hasNext()) {
                     Object var12 = var15.next();
                     var3.put(((ValueParameterDescriptor)var12).getName(), var12);
                  }

                  List var7 = var1.getArgumentList();
                  Intrinsics.checkNotNullExpressionValue(var7, "proto.argumentList");
                  var10 = (Iterable)var7;
                  Collection var8 = (Collection)(new ArrayList());
                  Iterator var13 = var10.iterator();

                  while(var13.hasNext()) {
                     ProtoBuf.Annotation.Argument var16 = (ProtoBuf.Annotation.Argument)var13.next();
                     Intrinsics.checkNotNullExpressionValue(var16, "it");
                     Pair var17 = this.resolveArgument(var16, var3, var2);
                     if (var17 != null) {
                        var8.add(var17);
                     }
                  }

                  var3 = MapsKt.toMap((Iterable)((List)var8));
               }
            }
         }
      }

      return (AnnotationDescriptor)(new AnnotationDescriptorImpl((KotlinType)var5.getDefaultType(), var3, SourceElement.NO_SOURCE));
   }

   public final ConstantValue<?> resolveValue(KotlinType var1, ProtoBuf.Annotation.Argument.Value var2, NameResolver var3) {
      Intrinsics.checkNotNullParameter(var1, "expectedType");
      Intrinsics.checkNotNullParameter(var2, "value");
      Intrinsics.checkNotNullParameter(var3, "nameResolver");
      Boolean var10 = Flags.IS_UNSIGNED.get(var2.getFlags());
      Intrinsics.checkNotNullExpressionValue(var10, "IS_UNSIGNED.get(value.flags)");
      boolean var7 = var10;
      ProtoBuf.Annotation.Argument.Value.Type var19 = var2.getType();
      int var6;
      if (var19 == null) {
         var6 = -1;
      } else {
         var6 = AnnotationDeserializer.WhenMappings.$EnumSwitchMapping$0[var19.ordinal()];
      }

      ConstantValue var13;
      Object var18;
      switch (var6) {
         case 1:
            byte var4 = (byte)((int)var2.getIntValue());
            if (var7) {
               var18 = new UByteValue(var4);
            } else {
               var18 = new ByteValue(var4);
            }

            var13 = (ConstantValue)var18;
            break;
         case 2:
            var13 = (ConstantValue)(new CharValue((char)((int)var2.getIntValue())));
            break;
         case 3:
            short var5 = (short)((int)var2.getIntValue());
            if (var7) {
               var18 = new UShortValue(var5);
            } else {
               var18 = new ShortValue(var5);
            }

            var13 = (ConstantValue)var18;
            break;
         case 4:
            var6 = (int)var2.getIntValue();
            if (var7) {
               var18 = new UIntValue(var6);
            } else {
               var18 = new IntValue(var6);
            }

            var13 = (ConstantValue)var18;
            break;
         case 5:
            long var8 = var2.getIntValue();
            if (var7) {
               var18 = new ULongValue(var8);
            } else {
               var18 = new LongValue(var8);
            }

            var13 = (ConstantValue)var18;
            break;
         case 6:
            var13 = (ConstantValue)(new FloatValue(var2.getFloatValue()));
            break;
         case 7:
            var13 = (ConstantValue)(new DoubleValue(var2.getDoubleValue()));
            break;
         case 8:
            if (var2.getIntValue() != 0L) {
               var7 = true;
            } else {
               var7 = false;
            }

            var13 = (ConstantValue)(new BooleanValue(var7));
            break;
         case 9:
            var13 = (ConstantValue)(new StringValue(var3.getString(var2.getStringValue())));
            break;
         case 10:
            var13 = (ConstantValue)(new KClassValue(NameResolverUtilKt.getClassId(var3, var2.getClassId()), var2.getArrayDimensionCount()));
            break;
         case 11:
            var13 = (ConstantValue)(new EnumValue(NameResolverUtilKt.getClassId(var3, var2.getClassId()), NameResolverUtilKt.getName(var3, var2.getEnumValueId())));
            break;
         case 12:
            ProtoBuf.Annotation var14 = var2.getAnnotation();
            Intrinsics.checkNotNullExpressionValue(var14, "value.annotation");
            var13 = (ConstantValue)(new AnnotationValue(this.deserializeAnnotation(var14, var3)));
            break;
         case 13:
            List var15 = var2.getArrayElementList();
            Intrinsics.checkNotNullExpressionValue(var15, "value.arrayElementList");
            Iterable var20 = (Iterable)var15;
            Collection var16 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var20, 10)));
            Iterator var21 = var20.iterator();

            while(var21.hasNext()) {
               ProtoBuf.Annotation.Argument.Value var11 = (ProtoBuf.Annotation.Argument.Value)var21.next();
               SimpleType var12 = this.getBuiltIns().getAnyType();
               Intrinsics.checkNotNullExpressionValue(var12, "builtIns.anyType");
               KotlinType var22 = (KotlinType)var12;
               Intrinsics.checkNotNullExpressionValue(var11, "it");
               var16.add(this.resolveValue(var22, var11, var3));
            }

            var13 = (ConstantValue)(new DeserializedArrayValue((List)var16, var1));
            break;
         default:
            StringBuilder var17 = new StringBuilder();
            var17.append("Unsupported annotation argument type: ");
            var17.append(var2.getType());
            var17.append(" (expected ");
            var17.append(var1);
            var17.append(')');
            throw new IllegalStateException(var17.toString().toString());
      }

      return var13;
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[ProtoBuf.Annotation.Argument.Value.Type.values().length];
         var0[ProtoBuf.Annotation.Argument.Value.Type.BYTE.ordinal()] = 1;
         var0[ProtoBuf.Annotation.Argument.Value.Type.CHAR.ordinal()] = 2;
         var0[ProtoBuf.Annotation.Argument.Value.Type.SHORT.ordinal()] = 3;
         var0[ProtoBuf.Annotation.Argument.Value.Type.INT.ordinal()] = 4;
         var0[ProtoBuf.Annotation.Argument.Value.Type.LONG.ordinal()] = 5;
         var0[ProtoBuf.Annotation.Argument.Value.Type.FLOAT.ordinal()] = 6;
         var0[ProtoBuf.Annotation.Argument.Value.Type.DOUBLE.ordinal()] = 7;
         var0[ProtoBuf.Annotation.Argument.Value.Type.BOOLEAN.ordinal()] = 8;
         var0[ProtoBuf.Annotation.Argument.Value.Type.STRING.ordinal()] = 9;
         var0[ProtoBuf.Annotation.Argument.Value.Type.CLASS.ordinal()] = 10;
         var0[ProtoBuf.Annotation.Argument.Value.Type.ENUM.ordinal()] = 11;
         var0[ProtoBuf.Annotation.Argument.Value.Type.ANNOTATION.ordinal()] = 12;
         var0[ProtoBuf.Annotation.Argument.Value.Type.ARRAY.ordinal()] = 13;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
