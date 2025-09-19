package io.netty.handler.codec.serialization;

import io.netty.util.internal.PlatformDependent;
import java.util.HashMap;

public final class ClassResolvers {
   private ClassResolvers() {
   }

   public static ClassResolver cacheDisabled(ClassLoader var0) {
      return new ClassLoaderClassResolver(defaultClassLoader(var0));
   }

   static ClassLoader defaultClassLoader(ClassLoader var0) {
      if (var0 != null) {
         return var0;
      } else {
         var0 = PlatformDependent.getContextClassLoader();
         return var0 != null ? var0 : PlatformDependent.getClassLoader(ClassResolvers.class);
      }
   }

   public static ClassResolver softCachingConcurrentResolver(ClassLoader var0) {
      return new CachingClassResolver(new ClassLoaderClassResolver(defaultClassLoader(var0)), new SoftReferenceMap(PlatformDependent.newConcurrentHashMap()));
   }

   public static ClassResolver softCachingResolver(ClassLoader var0) {
      return new CachingClassResolver(new ClassLoaderClassResolver(defaultClassLoader(var0)), new SoftReferenceMap(new HashMap()));
   }

   public static ClassResolver weakCachingConcurrentResolver(ClassLoader var0) {
      return new CachingClassResolver(new ClassLoaderClassResolver(defaultClassLoader(var0)), new WeakReferenceMap(PlatformDependent.newConcurrentHashMap()));
   }

   public static ClassResolver weakCachingResolver(ClassLoader var0) {
      return new CachingClassResolver(new ClassLoaderClassResolver(defaultClassLoader(var0)), new WeakReferenceMap(new HashMap()));
   }
}
