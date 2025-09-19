package kotlin.reflect.jvm;

import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.reflect.jvm.internal.EmptyContainerForLocal;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.KFunctionImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

@Metadata(
   d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007¨\u0006\u0004"},
   d2 = {"reflect", "Lkotlin/reflect/KFunction;", "R", "Lkotlin/Function;", "kotlin-reflection"},
   k = 2,
   mv = {1, 7, 1},
   xi = 48
)
public final class ReflectLambdaKt {
   public static final <R> KFunction<R> reflect(Function<? extends R> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Metadata var4 = (Metadata)var0.getClass().getAnnotation(Metadata.class);
      if (var4 == null) {
         return null;
      } else {
         String[] var3 = var4.d1();
         int var1 = var3.length;
         boolean var2 = true;
         boolean var9;
         if (var1 == 0) {
            var9 = true;
         } else {
            var9 = false;
         }

         if (var9) {
            var3 = null;
         }

         if (var3 == null) {
            return null;
         } else {
            Pair var5 = JvmProtoBufUtil.readFunctionDataFrom(var3, var4.d2());
            JvmNameResolver var10 = (JvmNameResolver)var5.component1();
            ProtoBuf.Function var13 = (ProtoBuf.Function)var5.component2();
            int[] var6 = var4.mv();
            if ((var4.xi() & 8) == 0) {
               var2 = false;
            }

            JvmMetadataVersion var11 = new JvmMetadataVersion(var6, var2);
            Class var15 = var0.getClass();
            MessageLite var7 = (MessageLite)var13;
            NameResolver var12 = (NameResolver)var10;
            ProtoBuf.TypeTable var14 = var13.getTypeTable();
            Intrinsics.checkNotNullExpressionValue(var14, "proto.typeTable");
            SimpleFunctionDescriptor var8 = (SimpleFunctionDescriptor)UtilKt.deserializeToDescriptor(var15, var7, var12, new TypeTable(var14), (BinaryVersion)var11, (Function2)null.INSTANCE);
            return (KFunction)(new KFunctionImpl((KDeclarationContainerImpl)EmptyContainerForLocal.INSTANCE, (FunctionDescriptor)var8));
         }
      }
   }
}
