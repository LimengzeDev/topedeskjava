package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.CloneableClassScope;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaConstructor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaField;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedCallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;

@Metadata(
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0012\u0010\u000e\u001a\u00020\u00042\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0014H\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u0006\u0012\u0002\b\u00030\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u001c"},
   d2 = {"Lkotlin/reflect/jvm/internal/RuntimeTypeMapper;", "", "()V", "JAVA_LANG_VOID", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "primitiveType", "Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;", "Ljava/lang/Class;", "getPrimitiveType", "(Ljava/lang/Class;)Lorg/jetbrains/kotlin/builtins/PrimitiveType;", "isKnownBuiltInFunction", "", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "mapJvmClassToKotlinClassId", "klass", "mapJvmFunctionSignature", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "mapName", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "mapPropertySignature", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "possiblyOverriddenProperty", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "mapSignature", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature;", "possiblySubstitutedFunction", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class RuntimeTypeMapper {
   public static final RuntimeTypeMapper INSTANCE = new RuntimeTypeMapper();
   private static final ClassId JAVA_LANG_VOID;

   static {
      ClassId var0 = ClassId.topLevel(new FqName("java.lang.Void"));
      Intrinsics.checkNotNullExpressionValue(var0, "topLevel(FqName(\"java.lang.Void\"))");
      JAVA_LANG_VOID = var0;
   }

   private RuntimeTypeMapper() {
   }

   private final PrimitiveType getPrimitiveType(Class<?> var1) {
      PrimitiveType var2;
      if (var1.isPrimitive()) {
         var2 = JvmPrimitiveType.get(var1.getSimpleName()).getPrimitiveType();
      } else {
         var2 = null;
      }

      return var2;
   }

   private final boolean isKnownBuiltInFunction(FunctionDescriptor var1) {
      if (!DescriptorFactory.isEnumValueOfMethod(var1) && !DescriptorFactory.isEnumValuesMethod(var1)) {
         return Intrinsics.areEqual(var1.getName(), CloneableClassScope.Companion.getCLONE_NAME()) && var1.getValueParameters().isEmpty();
      } else {
         return true;
      }
   }

   private final JvmFunctionSignature.KotlinFunction mapJvmFunctionSignature(FunctionDescriptor var1) {
      return new JvmFunctionSignature.KotlinFunction(new JvmMemberSignature.Method(this.mapName((CallableMemberDescriptor)var1), MethodSignatureMappingKt.computeJvmDescriptor$default(var1, false, false, 1, (Object)null)));
   }

   private final String mapName(CallableMemberDescriptor var1) {
      String var3 = SpecialBuiltinMembers.getJvmMethodNameIfSpecial(var1);
      String var2 = var3;
      if (var3 == null) {
         String var4;
         if (var1 instanceof PropertyGetterDescriptor) {
            var4 = DescriptorUtilsKt.getPropertyIfAccessor(var1).getName().asString();
            Intrinsics.checkNotNullExpressionValue(var4, "descriptor.propertyIfAccessor.name.asString()");
            var2 = JvmAbi.getterName(var4);
         } else if (var1 instanceof PropertySetterDescriptor) {
            var4 = DescriptorUtilsKt.getPropertyIfAccessor(var1).getName().asString();
            Intrinsics.checkNotNullExpressionValue(var4, "descriptor.propertyIfAccessor.name.asString()");
            var2 = JvmAbi.setterName(var4);
         } else {
            var2 = var1.getName().asString();
            Intrinsics.checkNotNullExpressionValue(var2, "descriptor.name.asString()");
         }
      }

      return var2;
   }

   public final ClassId mapJvmClassToKotlinClassId(Class<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "klass");
      ClassId var4;
      if (var1.isArray()) {
         var1 = var1.getComponentType();
         Intrinsics.checkNotNullExpressionValue(var1, "klass.componentType");
         PrimitiveType var5 = this.getPrimitiveType(var1);
         if (var5 != null) {
            return new ClassId(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, var5.getArrayTypeName());
         } else {
            var4 = ClassId.topLevel(StandardNames.FqNames.array.toSafe());
            Intrinsics.checkNotNullExpressionValue(var4, "topLevel(StandardNames.FqNames.array.toSafe())");
            return var4;
         }
      } else if (Intrinsics.areEqual(var1, Void.TYPE)) {
         return JAVA_LANG_VOID;
      } else {
         PrimitiveType var2 = this.getPrimitiveType(var1);
         if (var2 != null) {
            return new ClassId(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, var2.getTypeName());
         } else {
            var4 = ReflectClassUtilKt.getClassId(var1);
            if (!var4.isLocal()) {
               JavaToKotlinClassMap var3 = JavaToKotlinClassMap.INSTANCE;
               FqName var6 = var4.asSingleFqName();
               Intrinsics.checkNotNullExpressionValue(var6, "classId.asSingleFqName()");
               ClassId var7 = var3.mapJavaToKotlin(var6);
               if (var7 != null) {
                  return var7;
               }
            }

            return var4;
         }
      }
   }

   public final JvmPropertySignature mapPropertySignature(PropertyDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "possiblyOverriddenProperty");
      PropertyDescriptor var4 = ((PropertyDescriptor)DescriptorUtils.unwrapFakeOverride((CallableMemberDescriptor)var1)).getOriginal();
      Intrinsics.checkNotNullExpressionValue(var4, "unwrapFakeOverride(possi…rriddenProperty).original");
      boolean var2 = var4 instanceof DeserializedPropertyDescriptor;
      JvmFunctionSignature.KotlinFunction var8 = null;
      Method var3 = null;
      if (var2) {
         DeserializedPropertyDescriptor var5 = (DeserializedPropertyDescriptor)var4;
         ProtoBuf.Property var11 = var5.getProto();
         GeneratedMessageLite.ExtendableMessage var7 = (GeneratedMessageLite.ExtendableMessage)var11;
         GeneratedMessageLite.GeneratedExtension var6 = JvmProtoBuf.propertySignature;
         Intrinsics.checkNotNullExpressionValue(var6, "propertySignature");
         JvmProtoBuf.JvmPropertySignature var20 = (JvmProtoBuf.JvmPropertySignature)ProtoBufUtilKt.getExtensionOrNull(var7, var6);
         if (var20 != null) {
            return (JvmPropertySignature)(new JvmPropertySignature.KotlinProperty(var4, var11, var20, var5.getNameResolver(), var5.getTypeTable()));
         }
      } else if (var4 instanceof JavaPropertyDescriptor) {
         SourceElement var9 = ((JavaPropertyDescriptor)var4).getSource();
         JavaSourceElement var10;
         if (var9 instanceof JavaSourceElement) {
            var10 = (JavaSourceElement)var9;
         } else {
            var10 = null;
         }

         JavaElement var13;
         if (var10 != null) {
            var13 = var10.getJavaElement();
         } else {
            var13 = null;
         }

         JvmPropertySignature var16;
         if (var13 instanceof ReflectJavaField) {
            var16 = (JvmPropertySignature)(new JvmPropertySignature.JavaField(((ReflectJavaField)var13).getMember()));
         } else {
            if (!(var13 instanceof ReflectJavaMethod)) {
               StringBuilder var17 = new StringBuilder();
               var17.append("Incorrect resolution sequence for Java field ");
               var17.append(var4);
               var17.append(" (source = ");
               var17.append(var13);
               var17.append(')');
               throw new KotlinReflectionInternalError(var17.toString());
            }

            Method var19 = ((ReflectJavaMethod)var13).getMember();
            PropertySetterDescriptor var18 = var4.getSetter();
            if (var18 != null) {
               var9 = var18.getSource();
            } else {
               var9 = null;
            }

            if (var9 instanceof JavaSourceElement) {
               var10 = (JavaSourceElement)var9;
            } else {
               var10 = null;
            }

            if (var10 != null) {
               var13 = var10.getJavaElement();
            } else {
               var13 = null;
            }

            ReflectJavaMethod var21;
            if (var13 instanceof ReflectJavaMethod) {
               var21 = (ReflectJavaMethod)var13;
            } else {
               var21 = null;
            }

            if (var21 != null) {
               var3 = var21.getMember();
            }

            var16 = (JvmPropertySignature)(new JvmPropertySignature.JavaMethodProperty(var19, var3));
         }

         return var16;
      }

      PropertyGetterDescriptor var12 = var4.getGetter();
      Intrinsics.checkNotNull(var12);
      JvmFunctionSignature.KotlinFunction var14 = this.mapJvmFunctionSignature((FunctionDescriptor)var12);
      PropertySetterDescriptor var15 = var4.getSetter();
      if (var15 != null) {
         var8 = this.mapJvmFunctionSignature((FunctionDescriptor)var15);
      }

      return (JvmPropertySignature)(new JvmPropertySignature.MappedKotlinProperty(var14, var8));
   }

   public final JvmFunctionSignature mapSignature(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "possiblySubstitutedFunction");
      FunctionDescriptor var4 = ((FunctionDescriptor)DescriptorUtils.unwrapFakeOverride((CallableMemberDescriptor)var1)).getOriginal();
      Intrinsics.checkNotNullExpressionValue(var4, "unwrapFakeOverride(possi…titutedFunction).original");
      JvmFunctionSignature var9;
      if (var4 instanceof DeserializedCallableMemberDescriptor) {
         DeserializedCallableMemberDescriptor var5 = (DeserializedCallableMemberDescriptor)var4;
         MessageLite var6 = var5.getProto();
         JvmMemberSignature.Method var16;
         if (var6 instanceof ProtoBuf.Function) {
            var16 = JvmProtoBufUtil.INSTANCE.getJvmMethodSignature((ProtoBuf.Function)var6, var5.getNameResolver(), var5.getTypeTable());
            if (var16 != null) {
               return (JvmFunctionSignature)(new JvmFunctionSignature.KotlinFunction(var16));
            }
         }

         if (var6 instanceof ProtoBuf.Constructor) {
            var16 = JvmProtoBufUtil.INSTANCE.getJvmConstructorSignature((ProtoBuf.Constructor)var6, var5.getNameResolver(), var5.getTypeTable());
            if (var16 != null) {
               DeclarationDescriptor var18 = var1.getContainingDeclaration();
               Intrinsics.checkNotNullExpressionValue(var18, "possiblySubstitutedFunction.containingDeclaration");
               if (InlineClassesUtilsKt.isInlineClass(var18)) {
                  var9 = (JvmFunctionSignature)(new JvmFunctionSignature.KotlinFunction(var16));
               } else {
                  var9 = (JvmFunctionSignature)(new JvmFunctionSignature.KotlinConstructor(var16));
               }

               return var9;
            }
         }

         return (JvmFunctionSignature)this.mapJvmFunctionSignature(var4);
      } else {
         boolean var2 = var4 instanceof JavaMethodDescriptor;
         JavaElement var7 = null;
         ReflectJavaMethod var3 = null;
         StringBuilder var8;
         if (var2) {
            SourceElement var11 = ((JavaMethodDescriptor)var4).getSource();
            JavaSourceElement var13;
            if (var11 instanceof JavaSourceElement) {
               var13 = (JavaSourceElement)var11;
            } else {
               var13 = null;
            }

            if (var13 != null) {
               var7 = var13.getJavaElement();
            } else {
               var7 = null;
            }

            if (var7 instanceof ReflectJavaMethod) {
               var3 = (ReflectJavaMethod)var7;
            }

            if (var3 != null) {
               Method var17 = var3.getMember();
               if (var17 != null) {
                  return (JvmFunctionSignature)(new JvmFunctionSignature.JavaMethod(var17));
               }
            }

            var8 = new StringBuilder();
            var8.append("Incorrect resolution sequence for Java method ");
            var8.append(var4);
            throw new KotlinReflectionInternalError(var8.toString());
         } else if (var4 instanceof JavaClassConstructorDescriptor) {
            SourceElement var10 = ((JavaClassConstructorDescriptor)var4).getSource();
            JavaSourceElement var12;
            if (var10 instanceof JavaSourceElement) {
               var12 = (JavaSourceElement)var10;
            } else {
               var12 = null;
            }

            if (var12 != null) {
               var7 = var12.getJavaElement();
            }

            if (var7 instanceof ReflectJavaConstructor) {
               var9 = (JvmFunctionSignature)(new JvmFunctionSignature.JavaConstructor(((ReflectJavaConstructor)var7).getMember()));
               return var9;
            } else {
               if (var7 instanceof ReflectJavaClass) {
                  ReflectJavaClass var14 = (ReflectJavaClass)var7;
                  if (var14.isAnnotationType()) {
                     var9 = (JvmFunctionSignature)(new JvmFunctionSignature.FakeJavaAnnotationConstructor(var14.getElement()));
                     return var9;
                  }
               }

               StringBuilder var15 = new StringBuilder();
               var15.append("Incorrect resolution sequence for Java constructor ");
               var15.append(var4);
               var15.append(" (");
               var15.append(var7);
               var15.append(')');
               throw new KotlinReflectionInternalError(var15.toString());
            }
         } else if (this.isKnownBuiltInFunction(var4)) {
            return (JvmFunctionSignature)this.mapJvmFunctionSignature(var4);
         } else {
            var8 = new StringBuilder();
            var8.append("Unknown origin of ");
            var8.append(var4);
            var8.append(" (");
            var8.append(var4.getClass());
            var8.append(')');
            throw new KotlinReflectionInternalError(var8.toString());
         }
      }
   }
}
