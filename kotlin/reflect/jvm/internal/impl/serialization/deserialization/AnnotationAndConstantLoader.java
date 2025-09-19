package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface AnnotationAndConstantLoader<A, C> extends AnnotationLoader<A> {
   C loadAnnotationDefaultValue(ProtoContainer var1, ProtoBuf.Property var2, KotlinType var3);

   C loadPropertyConstant(ProtoContainer var1, ProtoBuf.Property var2, KotlinType var3);
}
