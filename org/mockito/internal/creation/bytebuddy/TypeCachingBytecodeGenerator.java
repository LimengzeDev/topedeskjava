package org.mockito.internal.creation.bytebuddy;

import java.lang.ref.ReferenceQueue;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import net.bytebuddy.TypeCache;
import net.bytebuddy.TypeCache.Sort;
import org.mockito.mock.SerializableMode;

class TypeCachingBytecodeGenerator extends ReferenceQueue<ClassLoader> implements BytecodeGenerator {
   private static final Object BOOTSTRAP_LOCK = new Object();
   private final BytecodeGenerator bytecodeGenerator;
   private final ReadWriteLock lock = new ReentrantReadWriteLock();
   private final TypeCache<MockitoMockKey> typeCache;

   public TypeCachingBytecodeGenerator(BytecodeGenerator var1, boolean var2) {
      this.bytecodeGenerator = var1;
      TypeCache.Sort var3;
      if (var2) {
         var3 = Sort.WEAK;
      } else {
         var3 = Sort.SOFT;
      }

      this.typeCache = new TypeCache.WithInlineExpunction(var3);
   }

   public void clearAllCaches() {
      this.lock.writeLock().lock();

      try {
         this.typeCache.clear();
         this.bytecodeGenerator.clearAllCaches();
      } finally {
         this.lock.writeLock().unlock();
      }

   }

   // $FF: synthetic method
   public Class lambda$mockClass$0$org_mockito_internal_creation_bytebuddy_TypeCachingBytecodeGenerator/* $FF was: lambda$mockClass$0$org-mockito-internal-creation-bytebuddy-TypeCachingBytecodeGenerator*/(MockFeatures var1) throws Exception {
      return this.bytecodeGenerator.mockClass(var1);
   }

   public <T> Class<T> mockClass(MockFeatures<T> var1) {
      this.lock.readLock().lock();

      Class var11;
      try {
         ClassLoader var2 = var1.mockedType.getClassLoader();
         TypeCache var5 = this.typeCache;
         MockitoMockKey var3 = new MockitoMockKey(var1.mockedType, var1.interfaces, var1.serializableMode, var1.stripAnnotations, (TypeCachingBytecodeGenerator$MockitoMockKey-IA)null);
         TypeCachingBytecodeGenerator$$ExternalSyntheticLambda0 var4 = new TypeCachingBytecodeGenerator$$ExternalSyntheticLambda0(this, var1);
         var11 = var5.findOrInsert(var2, var3, var4, BOOTSTRAP_LOCK);
      } catch (IllegalArgumentException var8) {
         Throwable var10 = var8.getCause();
         if (var10 instanceof RuntimeException) {
            throw (RuntimeException)var10;
         }

         throw var8;
      } finally {
         this.lock.readLock().unlock();
      }

      return var11;
   }

   public void mockClassConstruction(Class<?> var1) {
      this.bytecodeGenerator.mockClassConstruction(var1);
   }

   public void mockClassStatic(Class<?> var1) {
      this.bytecodeGenerator.mockClassStatic(var1);
   }

   private static class MockitoMockKey extends TypeCache.SimpleKey {
      private final SerializableMode serializableMode;
      private final boolean stripAnnotations;

      private MockitoMockKey(Class<?> var1, Set<Class<?>> var2, SerializableMode var3, boolean var4) {
         super(var1, var2);
         this.serializableMode = var3;
         this.stripAnnotations = var4;
      }

      // $FF: synthetic method
      MockitoMockKey(Class var1, Set var2, SerializableMode var3, boolean var4, TypeCachingBytecodeGenerator$MockitoMockKey-IA var5) {
         this(var1, var2, var3, var4);
      }

      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            if (!super.equals(var1)) {
               return false;
            } else {
               MockitoMockKey var3 = (MockitoMockKey)var1;
               if (this.stripAnnotations != var3.stripAnnotations || !this.serializableMode.equals(var3.serializableMode)) {
                  var2 = false;
               }

               return var2;
            }
         } else {
            return false;
         }
      }

      public int hashCode() {
         return (super.hashCode() * 31 + this.stripAnnotations) * 31 + this.serializableMode.hashCode();
      }
   }
}
