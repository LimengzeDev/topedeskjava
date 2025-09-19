package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmPackagePartSource;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.NameUtils;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0005\u0006\u0007\bB\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&\u0082\u0001\u0004\t\n\u000b\f¨\u0006\r"},
   d2 = {"Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "", "()V", "asString", "", "JavaField", "JavaMethodProperty", "KotlinProperty", "MappedKotlinProperty", "Lkotlin/reflect/jvm/internal/JvmPropertySignature$JavaField;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature$JavaMethodProperty;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature$MappedKotlinProperty;", "kotlin-reflection"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public abstract class JvmPropertySignature {
   private JvmPropertySignature() {
   }

   // $FF: synthetic method
   public JvmPropertySignature(DefaultConstructorMarker var1) {
      this();
   }

   public abstract String asString();

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"},
      d2 = {"Lkotlin/reflect/jvm/internal/JvmPropertySignature$JavaField;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "field", "Ljava/lang/reflect/Field;", "(Ljava/lang/reflect/Field;)V", "getField", "()Ljava/lang/reflect/Field;", "asString", "", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class JavaField extends JvmPropertySignature {
      private final Field field;

      public JavaField(Field var1) {
         Intrinsics.checkNotNullParameter(var1, "field");
         super((DefaultConstructorMarker)null);
         this.field = var1;
      }

      public String asString() {
         StringBuilder var1 = new StringBuilder();
         String var2 = this.field.getName();
         Intrinsics.checkNotNullExpressionValue(var2, "field.name");
         var1.append(JvmAbi.getterName(var2));
         var1.append("()");
         Class var3 = this.field.getType();
         Intrinsics.checkNotNullExpressionValue(var3, "field.type");
         var1.append(ReflectClassUtilKt.getDesc(var3));
         return var1.toString();
      }

      public final Field getField() {
         return this.field;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u000b"},
      d2 = {"Lkotlin/reflect/jvm/internal/JvmPropertySignature$JavaMethodProperty;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "getterMethod", "Ljava/lang/reflect/Method;", "setterMethod", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "getGetterMethod", "()Ljava/lang/reflect/Method;", "getSetterMethod", "asString", "", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class JavaMethodProperty extends JvmPropertySignature {
      private final Method getterMethod;
      private final Method setterMethod;

      public JavaMethodProperty(Method var1, Method var2) {
         Intrinsics.checkNotNullParameter(var1, "getterMethod");
         super((DefaultConstructorMarker)null);
         this.getterMethod = var1;
         this.setterMethod = var2;
      }

      public String asString() {
         return RuntimeTypeMapperKt.access$getSignature(this.getterMethod);
      }

      public final Method getGetterMethod() {
         return this.getterMethod;
      }

      public final Method getSetterMethod() {
         return this.setterMethod;
      }
   }

   @Metadata(
      d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\u0019\u001a\u00020\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"},
      d2 = {"Lkotlin/reflect/jvm/internal/JvmPropertySignature$KotlinProperty;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "descriptor", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "proto", "Lkotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;", "signature", "Lkotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmPropertySignature;", "nameResolver", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;", "typeTable", "Lkotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;", "(Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;Lorg/jetbrains/kotlin/metadata/jvm/JvmProtoBuf$JvmPropertySignature;Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;)V", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", "getNameResolver", "()Lorg/jetbrains/kotlin/metadata/deserialization/NameResolver;", "getProto", "()Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;", "getSignature", "()Lorg/jetbrains/kotlin/metadata/jvm/JvmProtoBuf$JvmPropertySignature;", "string", "", "getTypeTable", "()Lorg/jetbrains/kotlin/metadata/deserialization/TypeTable;", "asString", "getManglingSuffix", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class KotlinProperty extends JvmPropertySignature {
      private final PropertyDescriptor descriptor;
      private final NameResolver nameResolver;
      private final ProtoBuf.Property proto;
      private final JvmProtoBuf.JvmPropertySignature signature;
      private final String string;
      private final TypeTable typeTable;

      public KotlinProperty(PropertyDescriptor var1, ProtoBuf.Property var2, JvmProtoBuf.JvmPropertySignature var3, NameResolver var4, TypeTable var5) {
         Intrinsics.checkNotNullParameter(var1, "descriptor");
         Intrinsics.checkNotNullParameter(var2, "proto");
         Intrinsics.checkNotNullParameter(var3, "signature");
         Intrinsics.checkNotNullParameter(var4, "nameResolver");
         Intrinsics.checkNotNullParameter(var5, "typeTable");
         super((DefaultConstructorMarker)null);
         this.descriptor = var1;
         this.proto = var2;
         this.signature = var3;
         this.nameResolver = var4;
         this.typeTable = var5;
         String var7;
         if (var3.hasGetter()) {
            StringBuilder var6 = new StringBuilder();
            var6.append(var4.getString(var3.getGetter().getName()));
            var6.append(var4.getString(var3.getGetter().getDesc()));
            var7 = var6.toString();
         } else {
            JvmMemberSignature.Field var8 = JvmProtoBufUtil.getJvmFieldSignature$default(JvmProtoBufUtil.INSTANCE, var2, var4, var5, false, 8, (Object)null);
            if (var8 == null) {
               StringBuilder var10 = new StringBuilder();
               var10.append("No field signature for property: ");
               var10.append(var1);
               throw new KotlinReflectionInternalError(var10.toString());
            }

            var7 = var8.component1();
            String var9 = var8.component2();
            StringBuilder var11 = new StringBuilder();
            var11.append(JvmAbi.getterName(var7));
            var11.append(this.getManglingSuffix());
            var11.append("()");
            var11.append(var9);
            var7 = var11.toString();
         }

         this.string = var7;
      }

      private final String getManglingSuffix() {
         DeclarationDescriptor var1 = this.descriptor.getContainingDeclaration();
         Intrinsics.checkNotNullExpressionValue(var1, "descriptor.containingDeclaration");
         StringBuilder var2;
         if (Intrinsics.areEqual(this.descriptor.getVisibility(), DescriptorVisibilities.INTERNAL) && var1 instanceof DeserializedClassDescriptor) {
            String var10;
            label24: {
               GeneratedMessageLite.ExtendableMessage var6 = (GeneratedMessageLite.ExtendableMessage)((DeserializedClassDescriptor)var1).getClassProto();
               GeneratedMessageLite.GeneratedExtension var7 = JvmProtoBuf.classModuleName;
               Intrinsics.checkNotNullExpressionValue(var7, "classModuleName");
               Integer var8 = (Integer)ProtoBufUtilKt.getExtensionOrNull(var6, var7);
               if (var8 != null) {
                  String var9 = this.nameResolver.getString(((Number)var8).intValue());
                  var10 = var9;
                  if (var9 != null) {
                     break label24;
                  }
               }

               var10 = "main";
            }

            var2 = new StringBuilder();
            var2.append('$');
            var2.append(NameUtils.sanitizeAsJavaIdentifier(var10));
            return var2.toString();
         } else {
            if (Intrinsics.areEqual(this.descriptor.getVisibility(), DescriptorVisibilities.PRIVATE) && var1 instanceof PackageFragmentDescriptor) {
               PropertyDescriptor var3 = this.descriptor;
               Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.descriptors.DeserializedPropertyDescriptor");
               DeserializedContainerSource var4 = ((DeserializedPropertyDescriptor)var3).getContainerSource();
               if (var4 instanceof JvmPackagePartSource) {
                  JvmPackagePartSource var5 = (JvmPackagePartSource)var4;
                  if (var5.getFacadeClassName() != null) {
                     var2 = new StringBuilder();
                     var2.append('$');
                     var2.append(var5.getSimpleName().asString());
                     return var2.toString();
                  }
               }
            }

            return "";
         }
      }

      public String asString() {
         return this.string;
      }

      public final PropertyDescriptor getDescriptor() {
         return this.descriptor;
      }

      public final NameResolver getNameResolver() {
         return this.nameResolver;
      }

      public final ProtoBuf.Property getProto() {
         return this.proto;
      }

      public final JvmProtoBuf.JvmPropertySignature getSignature() {
         return this.signature;
      }

      public final TypeTable getTypeTable() {
         return this.typeTable;
      }
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\b\u0010\t\u001a\u00020\nH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u000b"},
      d2 = {"Lkotlin/reflect/jvm/internal/JvmPropertySignature$MappedKotlinProperty;", "Lkotlin/reflect/jvm/internal/JvmPropertySignature;", "getterSignature", "Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "setterSignature", "(Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;)V", "getGetterSignature", "()Lkotlin/reflect/jvm/internal/JvmFunctionSignature$KotlinFunction;", "getSetterSignature", "asString", "", "kotlin-reflection"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class MappedKotlinProperty extends JvmPropertySignature {
      private final JvmFunctionSignature.KotlinFunction getterSignature;
      private final JvmFunctionSignature.KotlinFunction setterSignature;

      public MappedKotlinProperty(JvmFunctionSignature.KotlinFunction var1, JvmFunctionSignature.KotlinFunction var2) {
         Intrinsics.checkNotNullParameter(var1, "getterSignature");
         super((DefaultConstructorMarker)null);
         this.getterSignature = var1;
         this.setterSignature = var2;
      }

      public String asString() {
         return this.getterSignature.asString();
      }

      public final JvmFunctionSignature.KotlinFunction getGetterSignature() {
         return this.getterSignature;
      }

      public final JvmFunctionSignature.KotlinFunction getSetterSignature() {
         return this.setterSignature;
      }
   }
}
