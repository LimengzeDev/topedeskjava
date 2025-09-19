package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;

public final class JavaFlexibleTypeDeserializer implements FlexibleTypeDeserializer {
   public static final JavaFlexibleTypeDeserializer INSTANCE = new JavaFlexibleTypeDeserializer();

   private JavaFlexibleTypeDeserializer() {
   }

   public KotlinType create(ProtoBuf.Type var1, String var2, SimpleType var3, SimpleType var4) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "flexibleId");
      Intrinsics.checkNotNullParameter(var3, "lowerBound");
      Intrinsics.checkNotNullParameter(var4, "upperBound");
      if (!Intrinsics.areEqual(var2, "kotlin.jvm.PlatformType")) {
         return (KotlinType)ErrorUtils.createErrorType(ErrorTypeKind.ERROR_FLEXIBLE_TYPE, var2, var3.toString(), var4.toString());
      } else {
         return var1.hasExtension(JvmProtoBuf.isRaw) ? (KotlinType)(new RawTypeImpl(var3, var4)) : (KotlinType)KotlinTypeFactory.flexibleType(var3, var4);
      }
   }
}
