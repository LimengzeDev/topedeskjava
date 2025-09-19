package kotlin.reflect.jvm.internal.impl.resolve.sam;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNullableValues;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class SamConversionResolverImpl implements SamConversionResolver {
   private final CacheWithNullableValues<ClassDescriptor, SimpleType> functionTypesForSamInterfaces;
   private final Iterable<Object> samWithReceiverResolvers;

   public SamConversionResolverImpl(StorageManager var1, Iterable<? extends Object> var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "samWithReceiverResolvers");
      super();
      this.samWithReceiverResolvers = var2;
      this.functionTypesForSamInterfaces = var1.createCacheWithNullableValues();
   }
}
