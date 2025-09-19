package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.builtins.BuiltInsProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import kotlin.text.StringsKt;

public final class BuiltInSerializerProtocol extends SerializerExtensionProtocol {
   public static final BuiltInSerializerProtocol INSTANCE = new BuiltInSerializerProtocol();

   private BuiltInSerializerProtocol() {
      ExtensionRegistryLite var12 = ExtensionRegistryLite.newInstance();
      BuiltInsProtoBuf.registerAllExtensions(var12);
      Intrinsics.checkNotNullExpressionValue(var12, "newInstance().apply(Buil…f::registerAllExtensions)");
      GeneratedMessageLite.GeneratedExtension var6 = BuiltInsProtoBuf.packageFqName;
      Intrinsics.checkNotNullExpressionValue(var6, "packageFqName");
      GeneratedMessageLite.GeneratedExtension var2 = BuiltInsProtoBuf.constructorAnnotation;
      Intrinsics.checkNotNullExpressionValue(var2, "constructorAnnotation");
      GeneratedMessageLite.GeneratedExtension var3 = BuiltInsProtoBuf.classAnnotation;
      Intrinsics.checkNotNullExpressionValue(var3, "classAnnotation");
      GeneratedMessageLite.GeneratedExtension var5 = BuiltInsProtoBuf.functionAnnotation;
      Intrinsics.checkNotNullExpressionValue(var5, "functionAnnotation");
      GeneratedMessageLite.GeneratedExtension var7 = BuiltInsProtoBuf.propertyAnnotation;
      Intrinsics.checkNotNullExpressionValue(var7, "propertyAnnotation");
      GeneratedMessageLite.GeneratedExtension var11 = BuiltInsProtoBuf.propertyGetterAnnotation;
      Intrinsics.checkNotNullExpressionValue(var11, "propertyGetterAnnotation");
      GeneratedMessageLite.GeneratedExtension var10 = BuiltInsProtoBuf.propertySetterAnnotation;
      Intrinsics.checkNotNullExpressionValue(var10, "propertySetterAnnotation");
      GeneratedMessageLite.GeneratedExtension var13 = BuiltInsProtoBuf.enumEntryAnnotation;
      Intrinsics.checkNotNullExpressionValue(var13, "enumEntryAnnotation");
      GeneratedMessageLite.GeneratedExtension var4 = BuiltInsProtoBuf.compileTimeValue;
      Intrinsics.checkNotNullExpressionValue(var4, "compileTimeValue");
      GeneratedMessageLite.GeneratedExtension var1 = BuiltInsProtoBuf.parameterAnnotation;
      Intrinsics.checkNotNullExpressionValue(var1, "parameterAnnotation");
      GeneratedMessageLite.GeneratedExtension var9 = BuiltInsProtoBuf.typeAnnotation;
      Intrinsics.checkNotNullExpressionValue(var9, "typeAnnotation");
      GeneratedMessageLite.GeneratedExtension var8 = BuiltInsProtoBuf.typeParameterAnnotation;
      Intrinsics.checkNotNullExpressionValue(var8, "typeParameterAnnotation");
      super(var12, var6, var2, var3, var5, var7, var11, var10, var13, var4, var1, var9, var8);
   }

   private final String shortName(FqName var1) {
      String var2;
      if (var1.isRoot()) {
         var2 = "default-package";
      } else {
         var2 = var1.shortName().asString();
         Intrinsics.checkNotNullExpressionValue(var2, "fqName.shortName().asString()");
      }

      return var2;
   }

   public final String getBuiltInsFileName(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      StringBuilder var2 = new StringBuilder();
      var2.append(this.shortName(var1));
      var2.append(".kotlin_builtins");
      return var2.toString();
   }

   public final String getBuiltInsFilePath(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      StringBuilder var3 = new StringBuilder();
      String var2 = var1.asString();
      Intrinsics.checkNotNullExpressionValue(var2, "fqName.asString()");
      var3.append(StringsKt.replace$default(var2, '.', '/', false, 4, (Object)null));
      var3.append('/');
      var3.append(this.getBuiltInsFileName(var1));
      return var3.toString();
   }
}
