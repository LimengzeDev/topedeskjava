package kotlin.reflect.jvm.internal.impl.serialization;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

public class SerializerExtensionProtocol {
   private final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, List<ProtoBuf.Annotation>> classAnnotation;
   private final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, ProtoBuf.Annotation.Argument.Value> compileTimeValue;
   private final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Constructor, List<ProtoBuf.Annotation>> constructorAnnotation;
   private final GeneratedMessageLite.GeneratedExtension<ProtoBuf.EnumEntry, List<ProtoBuf.Annotation>> enumEntryAnnotation;
   private final ExtensionRegistryLite extensionRegistry;
   private final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, List<ProtoBuf.Annotation>> functionAnnotation;
   private final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, Integer> packageFqName;
   private final GeneratedMessageLite.GeneratedExtension<ProtoBuf.ValueParameter, List<ProtoBuf.Annotation>> parameterAnnotation;
   private final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> propertyAnnotation;
   private final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> propertyGetterAnnotation;
   private final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> propertySetterAnnotation;
   private final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Type, List<ProtoBuf.Annotation>> typeAnnotation;
   private final GeneratedMessageLite.GeneratedExtension<ProtoBuf.TypeParameter, List<ProtoBuf.Annotation>> typeParameterAnnotation;

   public SerializerExtensionProtocol(ExtensionRegistryLite var1, GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, Integer> var2, GeneratedMessageLite.GeneratedExtension<ProtoBuf.Constructor, List<ProtoBuf.Annotation>> var3, GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, List<ProtoBuf.Annotation>> var4, GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, List<ProtoBuf.Annotation>> var5, GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> var6, GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> var7, GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> var8, GeneratedMessageLite.GeneratedExtension<ProtoBuf.EnumEntry, List<ProtoBuf.Annotation>> var9, GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, ProtoBuf.Annotation.Argument.Value> var10, GeneratedMessageLite.GeneratedExtension<ProtoBuf.ValueParameter, List<ProtoBuf.Annotation>> var11, GeneratedMessageLite.GeneratedExtension<ProtoBuf.Type, List<ProtoBuf.Annotation>> var12, GeneratedMessageLite.GeneratedExtension<ProtoBuf.TypeParameter, List<ProtoBuf.Annotation>> var13) {
      Intrinsics.checkNotNullParameter(var1, "extensionRegistry");
      Intrinsics.checkNotNullParameter(var2, "packageFqName");
      Intrinsics.checkNotNullParameter(var3, "constructorAnnotation");
      Intrinsics.checkNotNullParameter(var4, "classAnnotation");
      Intrinsics.checkNotNullParameter(var5, "functionAnnotation");
      Intrinsics.checkNotNullParameter(var6, "propertyAnnotation");
      Intrinsics.checkNotNullParameter(var7, "propertyGetterAnnotation");
      Intrinsics.checkNotNullParameter(var8, "propertySetterAnnotation");
      Intrinsics.checkNotNullParameter(var9, "enumEntryAnnotation");
      Intrinsics.checkNotNullParameter(var10, "compileTimeValue");
      Intrinsics.checkNotNullParameter(var11, "parameterAnnotation");
      Intrinsics.checkNotNullParameter(var12, "typeAnnotation");
      Intrinsics.checkNotNullParameter(var13, "typeParameterAnnotation");
      super();
      this.extensionRegistry = var1;
      this.packageFqName = var2;
      this.constructorAnnotation = var3;
      this.classAnnotation = var4;
      this.functionAnnotation = var5;
      this.propertyAnnotation = var6;
      this.propertyGetterAnnotation = var7;
      this.propertySetterAnnotation = var8;
      this.enumEntryAnnotation = var9;
      this.compileTimeValue = var10;
      this.parameterAnnotation = var11;
      this.typeAnnotation = var12;
      this.typeParameterAnnotation = var13;
   }

   public final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, List<ProtoBuf.Annotation>> getClassAnnotation() {
      return this.classAnnotation;
   }

   public final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, ProtoBuf.Annotation.Argument.Value> getCompileTimeValue() {
      return this.compileTimeValue;
   }

   public final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Constructor, List<ProtoBuf.Annotation>> getConstructorAnnotation() {
      return this.constructorAnnotation;
   }

   public final GeneratedMessageLite.GeneratedExtension<ProtoBuf.EnumEntry, List<ProtoBuf.Annotation>> getEnumEntryAnnotation() {
      return this.enumEntryAnnotation;
   }

   public final ExtensionRegistryLite getExtensionRegistry() {
      return this.extensionRegistry;
   }

   public final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, List<ProtoBuf.Annotation>> getFunctionAnnotation() {
      return this.functionAnnotation;
   }

   public final GeneratedMessageLite.GeneratedExtension<ProtoBuf.ValueParameter, List<ProtoBuf.Annotation>> getParameterAnnotation() {
      return this.parameterAnnotation;
   }

   public final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> getPropertyAnnotation() {
      return this.propertyAnnotation;
   }

   public final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> getPropertyGetterAnnotation() {
      return this.propertyGetterAnnotation;
   }

   public final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, List<ProtoBuf.Annotation>> getPropertySetterAnnotation() {
      return this.propertySetterAnnotation;
   }

   public final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Type, List<ProtoBuf.Annotation>> getTypeAnnotation() {
      return this.typeAnnotation;
   }

   public final GeneratedMessageLite.GeneratedExtension<ProtoBuf.TypeParameter, List<ProtoBuf.Annotation>> getTypeParameterAnnotation() {
      return this.typeParameterAnnotation;
   }
}
