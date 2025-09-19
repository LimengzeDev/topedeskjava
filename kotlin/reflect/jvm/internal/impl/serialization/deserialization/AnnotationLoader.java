package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

public interface AnnotationLoader<A> {
   List<A> loadCallableAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3);

   List<A> loadClassAnnotations(ProtoContainer.Class var1);

   List<A> loadEnumEntryAnnotations(ProtoContainer var1, ProtoBuf.EnumEntry var2);

   List<A> loadExtensionReceiverParameterAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3);

   List<A> loadPropertyBackingFieldAnnotations(ProtoContainer var1, ProtoBuf.Property var2);

   List<A> loadPropertyDelegateFieldAnnotations(ProtoContainer var1, ProtoBuf.Property var2);

   List<A> loadTypeAnnotations(ProtoBuf.Type var1, NameResolver var2);

   List<A> loadTypeParameterAnnotations(ProtoBuf.TypeParameter var1, NameResolver var2);

   List<A> loadValueParameterAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3, int var4, ProtoBuf.ValueParameter var5);
}
