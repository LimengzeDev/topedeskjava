package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractLazyTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class DeserializedTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor {
   private final DeserializedAnnotations annotations;
   private final DeserializationContext c;
   private final ProtoBuf.TypeParameter proto;

   public DeserializedTypeParameterDescriptor(DeserializationContext var1, ProtoBuf.TypeParameter var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "c");
      Intrinsics.checkNotNullParameter(var2, "proto");
      StorageManager var8 = var1.getStorageManager();
      DeclarationDescriptor var6 = var1.getContainingDeclaration();
      Annotations var4 = Annotations.Companion.getEMPTY();
      Name var5 = NameResolverUtilKt.getName(var1.getNameResolver(), var2.getName());
      ProtoEnumFlags var7 = ProtoEnumFlags.INSTANCE;
      ProtoBuf.TypeParameter.Variance var9 = var2.getVariance();
      Intrinsics.checkNotNullExpressionValue(var9, "proto.variance");
      super(var8, var6, var4, var5, var7.variance(var9), var2.getReified(), var3, SourceElement.NO_SOURCE, (SupertypeLoopChecker)SupertypeLoopChecker.EMPTY.INSTANCE);
      this.c = var1;
      this.proto = var2;
      this.annotations = new DeserializedAnnotations(var1.getStorageManager(), (Function0)(new Function0<List<? extends AnnotationDescriptor>>(this) {
         final DeserializedTypeParameterDescriptor this$0;

         {
            this.this$0 = var1;
         }

         public final List<AnnotationDescriptor> invoke() {
            return CollectionsKt.toList((Iterable)this.this$0.c.getComponents().getAnnotationAndConstantLoader().loadTypeParameterAnnotations(this.this$0.getProto(), this.this$0.c.getNameResolver()));
         }
      }));
   }

   public DeserializedAnnotations getAnnotations() {
      return this.annotations;
   }

   public final ProtoBuf.TypeParameter getProto() {
      return this.proto;
   }

   protected Void reportSupertypeLoopError(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      StringBuilder var2 = new StringBuilder();
      var2.append("There should be no cycles for deserialized type parameters, but found for: ");
      var2.append(this);
      throw new IllegalStateException(var2.toString());
   }

   protected List<KotlinType> resolveUpperBounds() {
      List var1 = ProtoTypeTableUtilKt.upperBounds(this.proto, this.c.getTypeTable());
      if (var1.isEmpty()) {
         return CollectionsKt.listOf(DescriptorUtilsKt.getBuiltIns((DeclarationDescriptor)this).getDefaultBound());
      } else {
         Iterable var3 = (Iterable)var1;
         TypeDeserializer var2 = this.c.getTypeDeserializer();
         Collection var4 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
         Iterator var5 = var3.iterator();

         while(var5.hasNext()) {
            var4.add(var2.type((ProtoBuf.Type)var5.next()));
         }

         return (List)var4;
      }
   }
}
