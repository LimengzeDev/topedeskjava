package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class AnnotationAndConstantLoaderImpl implements AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> {
   private final AnnotationDeserializer deserializer;
   private final SerializerExtensionProtocol protocol;

   public AnnotationAndConstantLoaderImpl(ModuleDescriptor var1, NotFoundClasses var2, SerializerExtensionProtocol var3) {
      Intrinsics.checkNotNullParameter(var1, "module");
      Intrinsics.checkNotNullParameter(var2, "notFoundClasses");
      Intrinsics.checkNotNullParameter(var3, "protocol");
      super();
      this.protocol = var3;
      this.deserializer = new AnnotationDeserializer(var1, var2);
   }

   public ConstantValue<?> loadAnnotationDefaultValue(ProtoContainer var1, ProtoBuf.Property var2, KotlinType var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "expectedType");
      return null;
   }

   public List<AnnotationDescriptor> loadCallableAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "kind");
      List var7;
      if (var2 instanceof ProtoBuf.Constructor) {
         var7 = (List)((ProtoBuf.Constructor)var2).getExtension(this.protocol.getConstructorAnnotation());
      } else if (var2 instanceof ProtoBuf.Function) {
         var7 = (List)((ProtoBuf.Function)var2).getExtension(this.protocol.getFunctionAnnotation());
      } else {
         if (!(var2 instanceof ProtoBuf.Property)) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Unknown message: ");
            var6.append(var2);
            throw new IllegalStateException(var6.toString().toString());
         }

         int var4 = AnnotationAndConstantLoaderImpl.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  throw new IllegalStateException("Unsupported callable kind with property proto".toString());
               }

               var7 = (List)((ProtoBuf.Property)var2).getExtension(this.protocol.getPropertySetterAnnotation());
            } else {
               var7 = (List)((ProtoBuf.Property)var2).getExtension(this.protocol.getPropertyGetterAnnotation());
            }
         } else {
            var7 = (List)((ProtoBuf.Property)var2).getExtension(this.protocol.getPropertyAnnotation());
         }
      }

      List var8 = var7;
      if (var7 == null) {
         var8 = CollectionsKt.emptyList();
      }

      Iterable var9 = (Iterable)var8;
      Collection var10 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10)));
      Iterator var11 = var9.iterator();

      while(var11.hasNext()) {
         ProtoBuf.Annotation var5 = (ProtoBuf.Annotation)var11.next();
         var10.add(this.deserializer.deserializeAnnotation(var5, var1.getNameResolver()));
      }

      return (List)var10;
   }

   public List<AnnotationDescriptor> loadClassAnnotations(ProtoContainer.Class var1) {
      Intrinsics.checkNotNullParameter(var1, "container");
      List var3 = (List)var1.getClassProto().getExtension(this.protocol.getClassAnnotation());
      List var2 = var3;
      if (var3 == null) {
         var2 = CollectionsKt.emptyList();
      }

      Iterable var6 = (Iterable)var2;
      Collection var5 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));
      Iterator var4 = var6.iterator();

      while(var4.hasNext()) {
         ProtoBuf.Annotation var7 = (ProtoBuf.Annotation)var4.next();
         var5.add(this.deserializer.deserializeAnnotation(var7, var1.getNameResolver()));
      }

      return (List)var5;
   }

   public List<AnnotationDescriptor> loadEnumEntryAnnotations(ProtoContainer var1, ProtoBuf.EnumEntry var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      List var3 = (List)var2.getExtension(this.protocol.getEnumEntryAnnotation());
      List var5 = var3;
      if (var3 == null) {
         var5 = CollectionsKt.emptyList();
      }

      Iterable var6 = (Iterable)var5;
      Collection var7 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var6, 10)));
      Iterator var8 = var6.iterator();

      while(var8.hasNext()) {
         ProtoBuf.Annotation var4 = (ProtoBuf.Annotation)var8.next();
         var7.add(this.deserializer.deserializeAnnotation(var4, var1.getNameResolver()));
      }

      return (List)var7;
   }

   public List<AnnotationDescriptor> loadExtensionReceiverParameterAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "kind");
      return CollectionsKt.emptyList();
   }

   public List<AnnotationDescriptor> loadPropertyBackingFieldAnnotations(ProtoContainer var1, ProtoBuf.Property var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      return CollectionsKt.emptyList();
   }

   public ConstantValue<?> loadPropertyConstant(ProtoContainer var1, ProtoBuf.Property var2, KotlinType var3) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      Intrinsics.checkNotNullParameter(var3, "expectedType");
      ProtoBuf.Annotation.Argument.Value var4 = (ProtoBuf.Annotation.Argument.Value)ProtoBufUtilKt.getExtensionOrNull((GeneratedMessageLite.ExtendableMessage)var2, this.protocol.getCompileTimeValue());
      return var4 == null ? null : this.deserializer.resolveValue(var3, var4, var1.getNameResolver());
   }

   public List<AnnotationDescriptor> loadPropertyDelegateFieldAnnotations(ProtoContainer var1, ProtoBuf.Property var2) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "proto");
      return CollectionsKt.emptyList();
   }

   public List<AnnotationDescriptor> loadTypeAnnotations(ProtoBuf.Type var1, NameResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      List var3 = (List)var1.getExtension(this.protocol.getTypeAnnotation());
      List var5 = var3;
      if (var3 == null) {
         var5 = CollectionsKt.emptyList();
      }

      Iterable var7 = (Iterable)var5;
      Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));
      Iterator var4 = var7.iterator();

      while(var4.hasNext()) {
         ProtoBuf.Annotation var8 = (ProtoBuf.Annotation)var4.next();
         var6.add(this.deserializer.deserializeAnnotation(var8, var2));
      }

      return (List)var6;
   }

   public List<AnnotationDescriptor> loadTypeParameterAnnotations(ProtoBuf.TypeParameter var1, NameResolver var2) {
      Intrinsics.checkNotNullParameter(var1, "proto");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      List var3 = (List)var1.getExtension(this.protocol.getTypeParameterAnnotation());
      List var5 = var3;
      if (var3 == null) {
         var5 = CollectionsKt.emptyList();
      }

      Iterable var7 = (Iterable)var5;
      Collection var6 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10)));
      Iterator var4 = var7.iterator();

      while(var4.hasNext()) {
         ProtoBuf.Annotation var8 = (ProtoBuf.Annotation)var4.next();
         var6.add(this.deserializer.deserializeAnnotation(var8, var2));
      }

      return (List)var6;
   }

   public List<AnnotationDescriptor> loadValueParameterAnnotations(ProtoContainer var1, MessageLite var2, AnnotatedCallableKind var3, int var4, ProtoBuf.ValueParameter var5) {
      Intrinsics.checkNotNullParameter(var1, "container");
      Intrinsics.checkNotNullParameter(var2, "callableProto");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var5, "proto");
      List var7 = (List)var5.getExtension(this.protocol.getParameterAnnotation());
      List var6 = var7;
      if (var7 == null) {
         var6 = CollectionsKt.emptyList();
      }

      Iterable var9 = (Iterable)var6;
      Collection var8 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10)));
      Iterator var11 = var9.iterator();

      while(var11.hasNext()) {
         ProtoBuf.Annotation var10 = (ProtoBuf.Annotation)var11.next();
         var8.add(this.deserializer.deserializeAnnotation(var10, var1.getNameResolver()));
      }

      return (List)var8;
   }

   // $FF: synthetic class
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[AnnotatedCallableKind.values().length];
         var0[AnnotatedCallableKind.PROPERTY.ordinal()] = 1;
         var0[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 2;
         var0[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
