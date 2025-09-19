package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;

public final class JvmProtoBufUtil {
   private static final ExtensionRegistryLite EXTENSION_REGISTRY;
   public static final JvmProtoBufUtil INSTANCE = new JvmProtoBufUtil();

   static {
      ExtensionRegistryLite var0 = ExtensionRegistryLite.newInstance();
      JvmProtoBuf.registerAllExtensions(var0);
      Intrinsics.checkNotNullExpressionValue(var0, "newInstance().apply(JvmP…f::registerAllExtensions)");
      EXTENSION_REGISTRY = var0;
   }

   private JvmProtoBufUtil() {
   }

   // $FF: synthetic method
   public static JvmMemberSignature.Field getJvmFieldSignature$default(JvmProtoBufUtil var0, ProtoBuf.Property var1, NameResolver var2, TypeTable var3, boolean var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = true;
      }

      return var0.getJvmFieldSignature(var1, var2, var3, var4);
   }

   @JvmStatic
   public static final boolean isMovedFromInterfaceCompanion(ProtoBuf.Property var0) {
      Intrinsics.checkNotNullParameter(var0, "proto");
      Flags.BooleanFlagField var1 = JvmFlags.INSTANCE.getIS_MOVED_FROM_INTERFACE_COMPANION();
      Object var2 = var0.getExtension(JvmProtoBuf.flags);
      Intrinsics.checkNotNullExpressionValue(var2, "proto.getExtension(JvmProtoBuf.flags)");
      Boolean var3 = var1.get(((Number)var2).intValue());
      Intrinsics.checkNotNullExpressionValue(var3, "JvmFlags.IS_MOVED_FROM_I…nsion(JvmProtoBuf.flags))");
      return var3;
   }

   private final String mapTypeDefault(ProtoBuf.Type var1, NameResolver var2) {
      String var3;
      if (var1.hasClassName()) {
         var3 = ClassMapperLite.mapClass(var2.getQualifiedClassName(var1.getClassName()));
      } else {
         var3 = null;
      }

      return var3;
   }

   @JvmStatic
   public static final Pair<JvmNameResolver, ProtoBuf.Class> readClassDataFrom(byte[] var0, String[] var1) {
      Intrinsics.checkNotNullParameter(var0, "bytes");
      Intrinsics.checkNotNullParameter(var1, "strings");
      ByteArrayInputStream var2 = new ByteArrayInputStream(var0);
      JvmProtoBufUtil var3 = INSTANCE;
      InputStream var4 = (InputStream)var2;
      return new Pair(var3.readNameResolver(var4, var1), ProtoBuf.Class.parseFrom(var4, EXTENSION_REGISTRY));
   }

   @JvmStatic
   public static final Pair<JvmNameResolver, ProtoBuf.Class> readClassDataFrom(String[] var0, String[] var1) {
      Intrinsics.checkNotNullParameter(var0, "data");
      Intrinsics.checkNotNullParameter(var1, "strings");
      byte[] var2 = BitEncoding.decodeBytes(var0);
      Intrinsics.checkNotNullExpressionValue(var2, "decodeBytes(data)");
      return readClassDataFrom(var2, var1);
   }

   @JvmStatic
   public static final Pair<JvmNameResolver, ProtoBuf.Function> readFunctionDataFrom(String[] var0, String[] var1) {
      Intrinsics.checkNotNullParameter(var0, "data");
      Intrinsics.checkNotNullParameter(var1, "strings");
      ByteArrayInputStream var2 = new ByteArrayInputStream(BitEncoding.decodeBytes(var0));
      JvmProtoBufUtil var3 = INSTANCE;
      InputStream var4 = (InputStream)var2;
      return new Pair(var3.readNameResolver(var4, var1), ProtoBuf.Function.parseFrom(var4, EXTENSION_REGISTRY));
   }

   private final JvmNameResolver readNameResolver(InputStream var1, String[] var2) {
      JvmProtoBuf.StringTableTypes var3 = JvmProtoBuf.StringTableTypes.parseDelimitedFrom(var1, EXTENSION_REGISTRY);
      Intrinsics.checkNotNullExpressionValue(var3, "parseDelimitedFrom(this, EXTENSION_REGISTRY)");
      return new JvmNameResolver(var3, var2);
   }

   @JvmStatic
   public static final Pair<JvmNameResolver, ProtoBuf.Package> readPackageDataFrom(byte[] var0, String[] var1) {
      Intrinsics.checkNotNullParameter(var0, "bytes");
      Intrinsics.checkNotNullParameter(var1, "strings");
      ByteArrayInputStream var2 = new ByteArrayInputStream(var0);
      JvmProtoBufUtil var3 = INSTANCE;
      InputStream var4 = (InputStream)var2;
      return new Pair(var3.readNameResolver(var4, var1), ProtoBuf.Package.parseFrom(var4, EXTENSION_REGISTRY));
   }

   @JvmStatic
   public static final Pair<JvmNameResolver, ProtoBuf.Package> readPackageDataFrom(String[] var0, String[] var1) {
      Intrinsics.checkNotNullParameter(var0, "data");
      Intrinsics.checkNotNullParameter(var1, "strings");
      byte[] var2 = BitEncoding.decodeBytes(var0);
      Intrinsics.checkNotNullExpressionValue(var2, "decodeBytes(data)");
      return readPackageDataFrom(var2, var1);
   }

   public final ExtensionRegistryLite getEXTENSION_REGISTRY() {
      return EXTENSION_REGISTRY;
   }

   public final JvmMemberSignature.Method getJvmConstructorSignature(ProtoBuf.Constructor var1, NameResolver var2, TypeTable var3) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      Intrinsics.checkNotNullParameter(var3, "typeTable");
      GeneratedMessageLite.ExtendableMessage var4 = (GeneratedMessageLite.ExtendableMessage)var1;
      GeneratedMessageLite.GeneratedExtension var5 = JvmProtoBuf.constructorSignature;
      Intrinsics.checkNotNullExpressionValue(var5, "constructorSignature");
      JvmProtoBuf.JvmMethodSignature var12 = (JvmProtoBuf.JvmMethodSignature)ProtoBufUtilKt.getExtensionOrNull(var4, var5);
      String var11;
      if (var12 != null && var12.hasName()) {
         var11 = var2.getString(var12.getName());
      } else {
         var11 = "<init>";
      }

      String var10;
      if (var12 != null && var12.hasDesc()) {
         var10 = var2.getString(var12.getDesc());
      } else {
         List var8 = var1.getValueParameterList();
         Intrinsics.checkNotNullExpressionValue(var8, "proto.valueParameterList");
         Iterable var13 = (Iterable)var8;
         Collection var9 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var13, 10)));
         Iterator var14 = var13.iterator();

         while(var14.hasNext()) {
            ProtoBuf.ValueParameter var7 = (ProtoBuf.ValueParameter)var14.next();
            JvmProtoBufUtil var6 = INSTANCE;
            Intrinsics.checkNotNullExpressionValue(var7, "it");
            String var15 = var6.mapTypeDefault(ProtoTypeTableUtilKt.type(var7, var3), var2);
            if (var15 == null) {
               return null;
            }

            var9.add(var15);
         }

         var10 = CollectionsKt.joinToString$default((Iterable)((List)var9), (CharSequence)"", (CharSequence)"(", (CharSequence)")V", 0, (CharSequence)null, (Function1)null, 56, (Object)null);
      }

      return new JvmMemberSignature.Method(var11, var10);
   }

   public final JvmMemberSignature.Field getJvmFieldSignature(ProtoBuf.Property var1, NameResolver var2, TypeTable var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      Intrinsics.checkNotNullParameter(var3, "typeTable");
      GeneratedMessageLite.ExtendableMessage var6 = (GeneratedMessageLite.ExtendableMessage)var1;
      GeneratedMessageLite.GeneratedExtension var7 = JvmProtoBuf.propertySignature;
      Intrinsics.checkNotNullExpressionValue(var7, "propertySignature");
      JvmProtoBuf.JvmPropertySignature var10 = (JvmProtoBuf.JvmPropertySignature)ProtoBufUtilKt.getExtensionOrNull(var6, var7);
      if (var10 == null) {
         return null;
      } else {
         JvmProtoBuf.JvmFieldSignature var11;
         if (var10.hasField()) {
            var11 = var10.getField();
         } else {
            var11 = null;
         }

         if (var11 == null && var4) {
            return null;
         } else {
            int var5;
            if (var11 != null && var11.hasName()) {
               var5 = var11.getName();
            } else {
               var5 = var1.getName();
            }

            String var8;
            if (var11 != null && var11.hasDesc()) {
               var8 = var2.getString(var11.getDesc());
            } else {
               String var9 = this.mapTypeDefault(ProtoTypeTableUtilKt.returnType(var1, var3), var2);
               var8 = var9;
               if (var9 == null) {
                  return null;
               }
            }

            return new JvmMemberSignature.Field(var2.getString(var5), var8);
         }
      }
   }

   public final JvmMemberSignature.Method getJvmMethodSignature(ProtoBuf.Function var1, NameResolver var2, TypeTable var3) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      Intrinsics.checkNotNullParameter(var3, "typeTable");
      GeneratedMessageLite.ExtendableMessage var6 = (GeneratedMessageLite.ExtendableMessage)var1;
      GeneratedMessageLite.GeneratedExtension var5 = JvmProtoBuf.methodSignature;
      Intrinsics.checkNotNullExpressionValue(var5, "methodSignature");
      JvmProtoBuf.JvmMethodSignature var11 = (JvmProtoBuf.JvmMethodSignature)ProtoBufUtilKt.getExtensionOrNull(var6, var5);
      int var4;
      if (var11 != null && var11.hasName()) {
         var4 = var11.getName();
      } else {
         var4 = var1.getName();
      }

      String var9;
      if (var11 != null && var11.hasDesc()) {
         var9 = var2.getString(var11.getDesc());
      } else {
         Collection var12 = (Collection)CollectionsKt.listOfNotNull(ProtoTypeTableUtilKt.receiverType(var1, var3));
         List var13 = var1.getValueParameterList();
         Intrinsics.checkNotNullExpressionValue(var13, "proto.valueParameterList");
         Iterable var7 = (Iterable)var13;
         Collection var15 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));
         Iterator var8 = var7.iterator();

         while(var8.hasNext()) {
            ProtoBuf.ValueParameter var18 = (ProtoBuf.ValueParameter)var8.next();
            Intrinsics.checkNotNullExpressionValue(var18, "it");
            var15.add(ProtoTypeTableUtilKt.type(var18, var3));
         }

         Iterable var16 = (Iterable)CollectionsKt.plus(var12, (Iterable)((List)var15));
         var12 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var16, 10)));
         Iterator var17 = var16.iterator();

         while(var17.hasNext()) {
            ProtoBuf.Type var19 = (ProtoBuf.Type)var17.next();
            String var20 = INSTANCE.mapTypeDefault(var19, var2);
            if (var20 == null) {
               return null;
            }

            var12.add(var20);
         }

         List var14 = (List)var12;
         var9 = this.mapTypeDefault(ProtoTypeTableUtilKt.returnType(var1, var3), var2);
         if (var9 == null) {
            return null;
         }

         StringBuilder var10 = new StringBuilder();
         var10.append(CollectionsKt.joinToString$default((Iterable)var14, (CharSequence)"", (CharSequence)"(", (CharSequence)")", 0, (CharSequence)null, (Function1)null, 56, (Object)null));
         var10.append(var9);
         var9 = var10.toString();
      }

      return new JvmMemberSignature.Method(var2.getString(var4), var9);
   }
}
