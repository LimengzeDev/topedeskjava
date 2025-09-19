package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference;
import kotlin.jvm.internal.RepeatableContainer;
import kotlin.reflect.KCallable;
import kotlin.reflect.KType;
import kotlin.reflect.KVisibility;
import kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectAnnotationSource;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectJavaClassFinderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotation;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinarySourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.NullValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedArrayValue;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000Ê\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\u001al\u0010\u0011\u001a\u0002H\u0012\"\b\b\u0000\u0010\u0013*\u00020\u0014\"\b\b\u0001\u0010\u0012*\u00020\u00062\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u0017\u001a\u0002H\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u001d\u0010\u001e\u001a\u0019\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u0002H\u0013\u0012\u0004\u0012\u0002H\u00120\u001f¢\u0006\u0002\b!H\u0000¢\u0006\u0002\u0010\"\u001a.\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00162\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020*H\u0002\u001a(\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00162\u0006\u0010$\u001a\u00020%2\u0006\u0010+\u001a\u00020,2\b\b\u0002\u0010)\u001a\u00020*H\u0002\u001a%\u0010-\u001a\u0002H.\"\u0004\b\u0000\u0010.2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002H.00H\u0080\bø\u0001\u0000¢\u0006\u0002\u00101\u001a\u0016\u00102\u001a\u0004\u0018\u00010\u000e*\u0002032\u0006\u0010$\u001a\u00020%H\u0002\u001a\u0014\u00104\u001a\b\u0012\u0002\b\u0003\u0018\u000105*\u0004\u0018\u00010\u000eH\u0000\u001a\u0010\u00106\u001a\u0004\u0018\u000107*\u0004\u0018\u00010\u000eH\u0000\u001a\u0014\u00108\u001a\b\u0012\u0002\b\u0003\u0018\u000109*\u0004\u0018\u00010\u000eH\u0000\u001a\u0012\u0010:\u001a\b\u0012\u0004\u0012\u00020<0;*\u00020=H\u0000\u001a\u0014\u0010>\u001a\u0006\u0012\u0002\b\u00030\u0016*\u0006\u0012\u0002\b\u00030\u0016H\u0000\u001a\u000e\u0010?\u001a\u0004\u0018\u00010<*\u00020@H\u0002\u001a\u0012\u0010A\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0016*\u00020BH\u0000\u001a\u000e\u0010C\u001a\u0004\u0018\u00010D*\u00020EH\u0000\u001a\u001a\u0010F\u001a\u0004\u0018\u00010\u000e*\u0006\u0012\u0002\b\u00030G2\u0006\u0010$\u001a\u00020%H\u0002\u001a\u0018\u0010H\u001a\b\u0012\u0004\u0012\u00020<0;*\b\u0012\u0004\u0012\u00020<0;H\u0002\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\"\u0018\u0010\t\u001a\u00020\n*\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006I"},
   d2 = {"JVM_STATIC", "Lkotlin/reflect/jvm/internal/impl/name/FqName;", "getJVM_STATIC", "()Lorg/jetbrains/kotlin/name/FqName;", "instanceReceiverParameter", "Lkotlin/reflect/jvm/internal/impl/descriptors/ReceiverParameterDescriptor;", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableDescriptor;", "getInstanceReceiverParameter", "(Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;)Lorg/jetbrains/kotlin/descriptors/ReceiverParameterDescriptor;", "isInlineClassType", "", "Lkotlin/reflect/KType;", "(Lkotlin/reflect/KType;)Z", "defaultPrimitiveValue", "", "type", "Ljava/lang/reflect/Type;", "deserializeToDescriptor", "D", "M", "Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;", "moduleAnchor", "Ljava/lang/Class;", "proto", "nameResolver", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;", "typeTable", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;", "metadataVersion", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;", "createDescriptor", "Lkotlin/Function2;", "Lkotlin/reflect/jvm/internal/impl/serialization/deserialization/MemberDeserializer;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/Class;Lorg/jetbrains/kotlin/protobuf/MessageLite;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;Lorg/jetbrains/kotlin/metadata/deserialization/BinaryVersion;Lkotlin/jvm/functions/Function2;)Lorg/jetbrains/kotlin/descriptors/CallableDescriptor;", "loadClass", "classLoader", "Ljava/lang/ClassLoader;", "packageName", "", "className", "arrayDimensions", "", "kotlinClassId", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "reflectionCall", "R", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "arrayToRuntimeValue", "Lkotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;", "asKCallableImpl", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "asKFunctionImpl", "Lkotlin/reflect/jvm/internal/KFunctionImpl;", "asKPropertyImpl", "Lkotlin/reflect/jvm/internal/KPropertyImpl;", "computeAnnotations", "", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/Annotated;", "createArrayType", "toAnnotationInstance", "Lkotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptor;", "toJavaClass", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "toKVisibility", "Lkotlin/reflect/KVisibility;", "Lkotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibility;", "toRuntimeValue", "Lkotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;", "unwrapRepeatableAnnotations", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class UtilKt {
   private static final FqName JVM_STATIC = new FqName("kotlin.jvm.JvmStatic");

   private static final Object arrayToRuntimeValue(ArrayValue var0, ClassLoader var1) {
      DeserializedArrayValue var14;
      if (var0 instanceof DeserializedArrayValue) {
         var14 = (DeserializedArrayValue)var0;
      } else {
         var14 = null;
      }

      if (var14 != null) {
         KotlinType var31 = var14.getType();
         if (var31 != null) {
            Iterable var16 = (Iterable)var0.getValue();
            Collection var15 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var16, 10)));
            Iterator var35 = var16.iterator();

            while(var35.hasNext()) {
               var15.add(toRuntimeValue((ConstantValue)var35.next(), var1));
            }

            List var32 = (List)var15;
            PrimitiveType var36 = KotlinBuiltIns.getPrimitiveArrayElementType(var31);
            int var2;
            if (var36 == null) {
               var2 = -1;
            } else {
               var2 = UtilKt.WhenMappings.$EnumSwitchMapping$0[var36.ordinal()];
            }

            int var3 = 0;
            byte var7 = 0;
            byte var12 = 0;
            byte var5 = 0;
            byte var8 = 0;
            byte var6 = 0;
            byte var10 = 0;
            int var4 = 0;
            byte var11 = 0;
            byte var9 = 0;
            byte var13 = 0;
            Object var17;
            switch (var2) {
               case -1:
                  StringBuilder var30;
                  if (KotlinBuiltIns.isArray(var31)) {
                     KotlinType var38 = ((TypeProjection)CollectionsKt.single(var31.getArguments())).getType();
                     Intrinsics.checkNotNullExpressionValue(var38, "type.arguments.single().type");
                     ClassifierDescriptor var33 = var38.getConstructor().getDeclarationDescriptor();
                     ClassDescriptor var34;
                     if (var33 instanceof ClassDescriptor) {
                        var34 = (ClassDescriptor)var33;
                     } else {
                        var34 = null;
                     }

                     if (var34 == null) {
                        var30 = new StringBuilder();
                        var30.append("Not a class type: ");
                        var30.append(var38);
                        throw new IllegalStateException(var30.toString().toString());
                     }

                     if (KotlinBuiltIns.isString(var38)) {
                        var3 = ((List)var0.getValue()).size();
                        String[] var29 = new String[var3];
                        var2 = var4;

                        while(true) {
                           var17 = var29;
                           if (var2 >= var3) {
                              return var17;
                           }

                           var17 = var32.get(var2);
                           Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type kotlin.String");
                           var29[var2] = (String)var17;
                           ++var2;
                        }
                     }

                     if (KotlinBuiltIns.isKClass(var34)) {
                        var3 = ((List)var0.getValue()).size();
                        Class[] var28 = new Class[var3];
                        var2 = var11;

                        while(true) {
                           var17 = var28;
                           if (var2 >= var3) {
                              return var17;
                           }

                           var17 = var32.get(var2);
                           Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type java.lang.Class<*>");
                           var28[var2] = (Class)var17;
                           ++var2;
                        }
                     }

                     ClassId var37 = DescriptorUtilsKt.getClassId((ClassifierDescriptor)var34);
                     if (var37 != null) {
                        Class var26 = loadClass$default(var1, var37, 0, 4, (Object)null);
                        if (var26 != null) {
                           var17 = Array.newInstance(var26, ((List)var0.getValue()).size());
                           Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                           Object[] var27 = (Object[])var17;
                           var3 = var32.size();
                           var2 = var9;

                           while(true) {
                              var17 = var27;
                              if (var2 >= var3) {
                                 return var17;
                              }

                              var27[var2] = var32.get(var2);
                              ++var2;
                           }
                        }
                     }

                     return null;
                  }

                  var30 = new StringBuilder();
                  var30.append("Not an array type: ");
                  var30.append(var31);
                  throw new IllegalStateException(var30.toString().toString());
               case 0:
               default:
                  throw new NoWhenBranchMatchedException();
               case 1:
                  var3 = ((List)var0.getValue()).size();
                  boolean[] var25 = new boolean[var3];
                  var2 = var10;

                  while(true) {
                     var17 = var25;
                     if (var2 >= var3) {
                        return var17;
                     }

                     var17 = var32.get(var2);
                     Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type kotlin.Boolean");
                     var25[var2] = (Boolean)var17;
                     ++var2;
                  }
               case 2:
                  var3 = ((List)var0.getValue()).size();
                  char[] var24 = new char[var3];
                  var2 = var6;

                  while(true) {
                     var17 = var24;
                     if (var2 >= var3) {
                        return var17;
                     }

                     var17 = var32.get(var2);
                     Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type kotlin.Char");
                     var24[var2] = (Character)var17;
                     ++var2;
                  }
               case 3:
                  var3 = ((List)var0.getValue()).size();
                  byte[] var23 = new byte[var3];
                  var2 = var8;

                  while(true) {
                     var17 = var23;
                     if (var2 >= var3) {
                        return var17;
                     }

                     var17 = var32.get(var2);
                     Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type kotlin.Byte");
                     var23[var2] = (Byte)var17;
                     ++var2;
                  }
               case 4:
                  var3 = ((List)var0.getValue()).size();
                  short[] var22 = new short[var3];
                  var2 = var5;

                  while(true) {
                     var17 = var22;
                     if (var2 >= var3) {
                        return var17;
                     }

                     var17 = var32.get(var2);
                     Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type kotlin.Short");
                     var22[var2] = (Short)var17;
                     ++var2;
                  }
               case 5:
                  var3 = ((List)var0.getValue()).size();
                  int[] var21 = new int[var3];
                  var2 = var12;

                  while(true) {
                     var17 = var21;
                     if (var2 >= var3) {
                        return var17;
                     }

                     var17 = var32.get(var2);
                     Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type kotlin.Int");
                     var21[var2] = (Integer)var17;
                     ++var2;
                  }
               case 6:
                  var3 = ((List)var0.getValue()).size();
                  float[] var20 = new float[var3];
                  var2 = var7;

                  while(true) {
                     var17 = var20;
                     if (var2 >= var3) {
                        return var17;
                     }

                     var17 = var32.get(var2);
                     Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type kotlin.Float");
                     var20[var2] = (Float)var17;
                     ++var2;
                  }
               case 7:
                  var4 = ((List)var0.getValue()).size();
                  long[] var19 = new long[var4];
                  var2 = var3;

                  while(true) {
                     var17 = var19;
                     if (var2 >= var4) {
                        return var17;
                     }

                     var17 = var32.get(var2);
                     Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type kotlin.Long");
                     var19[var2] = (Long)var17;
                     ++var2;
                  }
               case 8:
                  var3 = ((List)var0.getValue()).size();
                  double[] var18 = new double[var3];
                  var2 = var13;

                  while(true) {
                     var17 = var18;
                     if (var2 >= var3) {
                        return var17;
                     }

                     var17 = var32.get(var2);
                     Intrinsics.checkNotNull(var17, "null cannot be cast to non-null type kotlin.Double");
                     var18[var2] = (Double)var17;
                     ++var2;
                  }
            }
         }
      }

      return null;
   }

   public static final KCallableImpl<?> asKCallableImpl(Object var0) {
      KCallableImpl var1;
      if (var0 instanceof KCallableImpl) {
         var1 = (KCallableImpl)var0;
      } else {
         var1 = null;
      }

      KCallableImpl var2 = var1;
      if (var1 == null) {
         KFunctionImpl var3 = asKFunctionImpl(var0);
         if (var3 != null) {
            var2 = (KCallableImpl)var3;
         } else {
            var2 = (KCallableImpl)asKPropertyImpl(var0);
         }
      }

      return var2;
   }

   public static final KFunctionImpl asKFunctionImpl(Object var0) {
      boolean var1 = var0 instanceof KFunctionImpl;
      Object var3 = null;
      KFunctionImpl var2;
      if (var1) {
         var2 = (KFunctionImpl)var0;
      } else {
         var2 = null;
      }

      KFunctionImpl var5;
      if (var2 == null) {
         FunctionReference var4;
         if (var0 instanceof FunctionReference) {
            var4 = (FunctionReference)var0;
         } else {
            var4 = null;
         }

         KCallable var6;
         if (var4 != null) {
            var6 = var4.compute();
         } else {
            var6 = null;
         }

         var5 = (KFunctionImpl)var3;
         if (var6 instanceof KFunctionImpl) {
            var5 = (KFunctionImpl)var6;
         }
      } else {
         var5 = var2;
      }

      return var5;
   }

   public static final KPropertyImpl<?> asKPropertyImpl(Object var0) {
      boolean var1 = var0 instanceof KPropertyImpl;
      Object var3 = null;
      KPropertyImpl var2;
      if (var1) {
         var2 = (KPropertyImpl)var0;
      } else {
         var2 = null;
      }

      KPropertyImpl var5;
      if (var2 == null) {
         PropertyReference var4;
         if (var0 instanceof PropertyReference) {
            var4 = (PropertyReference)var0;
         } else {
            var4 = null;
         }

         KCallable var6;
         if (var4 != null) {
            var6 = var4.compute();
         } else {
            var6 = null;
         }

         var5 = (KPropertyImpl)var3;
         if (var6 instanceof KPropertyImpl) {
            var5 = (KPropertyImpl)var6;
         }
      } else {
         var5 = var2;
      }

      return var5;
   }

   public static final List<Annotation> computeAnnotations(Annotated var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Iterable var6 = (Iterable)var0.getAnnotations();
      Collection var3 = (Collection)(new ArrayList());
      Iterator var4 = var6.iterator();

      while(var4.hasNext()) {
         AnnotationDescriptor var5 = (AnnotationDescriptor)var4.next();
         SourceElement var2 = var5.getSource();
         boolean var1 = var2 instanceof ReflectAnnotationSource;
         Annotation var7 = null;
         if (var1) {
            var7 = ((ReflectAnnotationSource)var2).getAnnotation();
         } else if (var2 instanceof RuntimeSourceElementFactory.RuntimeSourceElement) {
            ReflectJavaElement var8 = ((RuntimeSourceElementFactory.RuntimeSourceElement)var2).getJavaElement();
            ReflectJavaAnnotation var9;
            if (var8 instanceof ReflectJavaAnnotation) {
               var9 = (ReflectJavaAnnotation)var8;
            } else {
               var9 = null;
            }

            if (var9 != null) {
               var7 = var9.getAnnotation();
            }
         } else {
            var7 = toAnnotationInstance(var5);
         }

         if (var7 != null) {
            var3.add(var7);
         }
      }

      return unwrapRepeatableAnnotations((List)var3);
   }

   public static final Class<?> createArrayType(Class<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return Array.newInstance(var0, 0).getClass();
   }

   public static final Object defaultPrimitiveValue(Type var0) {
      Intrinsics.checkNotNullParameter(var0, "type");
      Object var2;
      if (var0 instanceof Class && ((Class)var0).isPrimitive()) {
         if (Intrinsics.areEqual(var0, Boolean.TYPE)) {
            var2 = false;
         } else if (Intrinsics.areEqual(var0, Character.TYPE)) {
            var2 = '\u0000';
         } else if (Intrinsics.areEqual(var0, Byte.TYPE)) {
            var2 = 0;
         } else if (Intrinsics.areEqual(var0, Short.TYPE)) {
            var2 = Short.valueOf((short)0);
         } else if (Intrinsics.areEqual(var0, Integer.TYPE)) {
            var2 = 0;
         } else if (Intrinsics.areEqual(var0, Float.TYPE)) {
            var2 = 0.0F;
         } else if (Intrinsics.areEqual(var0, Long.TYPE)) {
            var2 = 0L;
         } else {
            if (!Intrinsics.areEqual(var0, Double.TYPE)) {
               if (Intrinsics.areEqual(var0, Void.TYPE)) {
                  throw new IllegalStateException("Parameter with void type is illegal");
               }

               StringBuilder var1 = new StringBuilder();
               var1.append("Unknown primitive: ");
               var1.append(var0);
               throw new UnsupportedOperationException(var1.toString());
            }

            var2 = 0.0;
         }
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final <M extends MessageLite, D extends CallableDescriptor> D deserializeToDescriptor(Class<?> var0, M var1, NameResolver var2, TypeTable var3, BinaryVersion var4, Function2<? super MemberDeserializer, ? super M, ? extends D> var5) {
      Intrinsics.checkNotNullParameter(var0, "moduleAnchor");
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      Intrinsics.checkNotNullParameter(var3, "typeTable");
      Intrinsics.checkNotNullParameter(var4, "metadataVersion");
      Intrinsics.checkNotNullParameter(var5, "createDescriptor");
      RuntimeModuleData var6 = ModuleByClassLoaderKt.getOrCreateModule(var0);
      List var9;
      if (var1 instanceof ProtoBuf.Function) {
         var9 = ((ProtoBuf.Function)var1).getTypeParameterList();
      } else {
         if (!(var1 instanceof ProtoBuf.Property)) {
            StringBuilder var10 = new StringBuilder();
            var10.append("Unsupported message: ");
            var10.append(var1);
            throw new IllegalStateException(var10.toString().toString());
         }

         var9 = ((ProtoBuf.Property)var1).getTypeParameterList();
      }

      DeserializationComponents var7 = var6.getDeserialization();
      DeclarationDescriptor var8 = (DeclarationDescriptor)var6.getModule();
      VersionRequirementTable var11 = VersionRequirementTable.Companion.getEMPTY();
      Intrinsics.checkNotNullExpressionValue(var9, "typeParameters");
      return (CallableDescriptor)var5.invoke(new MemberDeserializer(new DeserializationContext(var7, var2, var8, var3, var11, var4, (DeserializedContainerSource)null, (TypeDeserializer)null, var9)), var1);
   }

   public static final ReceiverParameterDescriptor getInstanceReceiverParameter(CallableDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ReceiverParameterDescriptor var2;
      if (var0.getDispatchReceiverParameter() != null) {
         DeclarationDescriptor var1 = var0.getContainingDeclaration();
         Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
         var2 = ((ClassDescriptor)var1).getThisAsReceiverParameter();
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final FqName getJVM_STATIC() {
      return JVM_STATIC;
   }

   public static final boolean isInlineClassType(KType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      KTypeImpl var2;
      if (var0 instanceof KTypeImpl) {
         var2 = (KTypeImpl)var0;
      } else {
         var2 = null;
      }

      boolean var1 = true;
      if (var2 != null) {
         KotlinType var3 = var2.getType();
         if (var3 != null && InlineClassesUtilsKt.isInlineClassType(var3)) {
            return var1;
         }
      }

      var1 = false;
      return var1;
   }

   private static final Class<?> loadClass(ClassLoader var0, String var1, String var2, int var3) {
      if (Intrinsics.areEqual(var1, "kotlin")) {
         switch (var2) {
            case "BooleanArray":
               return boolean[].class;
            case "ShortArray":
               return short[].class;
            case "CharArray":
               return char[].class;
            case "ByteArray":
               return byte[].class;
            case "DoubleArray":
               return double[].class;
            case "Array":
               return Object[].class;
            case "IntArray":
               return int[].class;
            case "FloatArray":
               return float[].class;
            case "LongArray":
               return long[].class;
         }
      }

      StringBuilder var4 = new StringBuilder();
      var4.append(var1);
      var4.append('.');
      var4.append(StringsKt.replace$default(var2, '.', '$', false, 4, (Object)null));
      var2 = var4.toString();
      var1 = var2;
      if (var3 > 0) {
         StringBuilder var5 = new StringBuilder();
         var5.append(StringsKt.repeat((CharSequence)"[", var3));
         var5.append('L');
         var5.append(var2);
         var5.append(';');
         var1 = var5.toString();
      }

      return ReflectJavaClassFinderKt.tryLoadClass(var0, var1);
   }

   private static final Class<?> loadClass(ClassLoader var0, ClassId var1, int var2) {
      JavaToKotlinClassMap var4 = JavaToKotlinClassMap.INSTANCE;
      FqNameUnsafe var3 = var1.asSingleFqName().toUnsafe();
      Intrinsics.checkNotNullExpressionValue(var3, "kotlinClassId.asSingleFqName().toUnsafe()");
      ClassId var6 = var4.mapKotlinToJava(var3);
      if (var6 != null) {
         var1 = var6;
      }

      String var7 = var1.getPackageFqName().asString();
      Intrinsics.checkNotNullExpressionValue(var7, "javaClassId.packageFqName.asString()");
      String var5 = var1.getRelativeClassName().asString();
      Intrinsics.checkNotNullExpressionValue(var5, "javaClassId.relativeClassName.asString()");
      return loadClass(var0, var7, var5, var2);
   }

   // $FF: synthetic method
   static Class loadClass$default(ClassLoader var0, ClassId var1, int var2, int var3, Object var4) {
      if ((var3 & 4) != 0) {
         var2 = 0;
      }

      return loadClass(var0, var1, var2);
   }

   private static final Annotation toAnnotationInstance(AnnotationDescriptor var0) {
      ClassDescriptor var1 = DescriptorUtilsKt.getAnnotationClass(var0);
      Class var9;
      if (var1 != null) {
         var9 = toJavaClass(var1);
      } else {
         var9 = null;
      }

      if (!(var9 instanceof Class)) {
         var9 = null;
      }

      if (var9 == null) {
         return null;
      } else {
         Iterable var6 = (Iterable)var0.getAllValueArguments().entrySet();
         Collection var2 = (Collection)(new ArrayList());
         Iterator var3 = var6.iterator();

         while(var3.hasNext()) {
            Map.Entry var4 = (Map.Entry)var3.next();
            Name var7 = (Name)var4.getKey();
            ConstantValue var10 = (ConstantValue)var4.getValue();
            ClassLoader var5 = var9.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(var5, "annotationClass.classLoader");
            Object var11 = toRuntimeValue(var10, var5);
            Pair var8;
            if (var11 != null) {
               var8 = TuplesKt.to(var7.asString(), var11);
            } else {
               var8 = null;
            }

            if (var8 != null) {
               var2.add(var8);
            }
         }

         return (Annotation)AnnotationConstructorCallerKt.createAnnotationInstance$default(var9, MapsKt.toMap((Iterable)((List)var2)), (List)null, 4, (Object)null);
      }
   }

   public static final Class<?> toJavaClass(ClassDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      SourceElement var1 = var0.getSource();
      Intrinsics.checkNotNullExpressionValue(var1, "source");
      Class var3;
      if (var1 instanceof KotlinJvmBinarySourceElement) {
         KotlinJvmBinaryClass var2 = ((KotlinJvmBinarySourceElement)var1).getBinaryClass();
         Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
         var3 = ((ReflectKotlinClass)var2).getKlass();
      } else if (var1 instanceof RuntimeSourceElementFactory.RuntimeSourceElement) {
         ReflectJavaElement var4 = ((RuntimeSourceElementFactory.RuntimeSourceElement)var1).getJavaElement();
         Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
         var3 = ((ReflectJavaClass)var4).getElement();
      } else {
         ClassId var5 = DescriptorUtilsKt.getClassId((ClassifierDescriptor)var0);
         if (var5 == null) {
            return null;
         }

         var3 = loadClass(ReflectClassUtilKt.getSafeClassLoader(var0.getClass()), var5, 0);
      }

      return var3;
   }

   public static final KVisibility toKVisibility(DescriptorVisibility var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      KVisibility var2;
      if (Intrinsics.areEqual(var0, DescriptorVisibilities.PUBLIC)) {
         var2 = KVisibility.PUBLIC;
      } else if (Intrinsics.areEqual(var0, DescriptorVisibilities.PROTECTED)) {
         var2 = KVisibility.PROTECTED;
      } else if (Intrinsics.areEqual(var0, DescriptorVisibilities.INTERNAL)) {
         var2 = KVisibility.INTERNAL;
      } else {
         boolean var1;
         if (Intrinsics.areEqual(var0, DescriptorVisibilities.PRIVATE)) {
            var1 = true;
         } else {
            var1 = Intrinsics.areEqual(var0, DescriptorVisibilities.PRIVATE_TO_THIS);
         }

         if (var1) {
            var2 = KVisibility.PRIVATE;
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   private static final Object toRuntimeValue(ConstantValue<?> var0, ClassLoader var1) {
      boolean var2 = var0 instanceof AnnotationValue;
      Object var3 = null;
      Object var5;
      if (var2) {
         var5 = toAnnotationInstance((AnnotationDescriptor)((AnnotationValue)var0).getValue());
      } else if (var0 instanceof ArrayValue) {
         var5 = arrayToRuntimeValue((ArrayValue)var0, var1);
      } else if (var0 instanceof EnumValue) {
         Pair var4 = (Pair)((EnumValue)var0).getValue();
         ClassId var6 = (ClassId)var4.component1();
         Name var12 = (Name)var4.component2();
         Class var7 = loadClass$default(var1, var6, 0, 4, (Object)null);
         var5 = var3;
         if (var7 != null) {
            var5 = Util.getEnumConstantByName(var7, var12.asString());
         }
      } else if (var0 instanceof KClassValue) {
         KClassValue.Value var9 = (KClassValue.Value)((KClassValue)var0).getValue();
         if (var9 instanceof KClassValue.Value.NormalClass) {
            KClassValue.Value.NormalClass var10 = (KClassValue.Value.NormalClass)var9;
            var5 = loadClass(var1, var10.getClassId(), var10.getArrayDimensions());
         } else {
            if (!(var9 instanceof KClassValue.Value.LocalClass)) {
               throw new NoWhenBranchMatchedException();
            }

            ClassifierDescriptor var11 = ((KClassValue.Value.LocalClass)var9).getType().getConstructor().getDeclarationDescriptor();
            ClassDescriptor var8;
            if (var11 instanceof ClassDescriptor) {
               var8 = (ClassDescriptor)var11;
            } else {
               var8 = null;
            }

            var5 = var3;
            if (var8 != null) {
               var5 = toJavaClass(var8);
            }
         }
      } else {
         if (var0 instanceof ErrorValue) {
            var2 = true;
         } else {
            var2 = var0 instanceof NullValue;
         }

         if (var2) {
            var5 = var3;
         } else {
            var5 = var0.getValue();
         }
      }

      return var5;
   }

   private static final List<Annotation> unwrapRepeatableAnnotations(List<? extends Annotation> var0) {
      boolean var1;
      Iterable var3;
      label52: {
         var3 = (Iterable)var0;
         if (!(var3 instanceof Collection) || !((Collection)var3).isEmpty()) {
            Iterator var2 = var3.iterator();

            while(var2.hasNext()) {
               if (Intrinsics.areEqual(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass((Annotation)var2.next())).getSimpleName(), "Container")) {
                  var1 = true;
                  break label52;
               }
            }
         }

         var1 = false;
      }

      if (var1) {
         Collection var7 = (Collection)(new ArrayList());

         for(Iterator var8 = var3.iterator(); var8.hasNext(); CollectionsKt.addAll(var7, (Iterable)var0)) {
            Annotation var5 = (Annotation)var8.next();
            Class var4 = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(var5));
            if (Intrinsics.areEqual(var4.getSimpleName(), "Container") && var4.getAnnotation(RepeatableContainer.class) != null) {
               Object var6 = var4.getDeclaredMethod("value").invoke(var5);
               Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
               var0 = ArraysKt.asList((Annotation[])var6);
            } else {
               var0 = CollectionsKt.listOf(var5);
            }
         }

         var0 = (List)var7;
      }

      return var0;
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[PrimitiveType.values().length];
         var0[PrimitiveType.BOOLEAN.ordinal()] = 1;
         var0[PrimitiveType.CHAR.ordinal()] = 2;
         var0[PrimitiveType.BYTE.ordinal()] = 3;
         var0[PrimitiveType.SHORT.ordinal()] = 4;
         var0[PrimitiveType.INT.ordinal()] = 5;
         var0[PrimitiveType.FLOAT.ordinal()] = 6;
         var0[PrimitiveType.LONG.ordinal()] = 7;
         var0[PrimitiveType.DOUBLE.ordinal()] = 8;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
