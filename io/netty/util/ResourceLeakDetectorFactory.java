package io.netty.util;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.reflect.Constructor;
import java.security.AccessController;
import java.security.PrivilegedAction;

public abstract class ResourceLeakDetectorFactory {
   private static volatile ResourceLeakDetectorFactory factoryInstance = new DefaultResourceLeakDetectorFactory();
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(ResourceLeakDetectorFactory.class);

   public static ResourceLeakDetectorFactory instance() {
      return factoryInstance;
   }

   public static void setResourceLeakDetectorFactory(ResourceLeakDetectorFactory var0) {
      factoryInstance = (ResourceLeakDetectorFactory)ObjectUtil.checkNotNull(var0, "factory");
   }

   public final <T> ResourceLeakDetector<T> newResourceLeakDetector(Class<T> var1) {
      return this.newResourceLeakDetector(var1, 128);
   }

   public <T> ResourceLeakDetector<T> newResourceLeakDetector(Class<T> var1, int var2) {
      return this.newResourceLeakDetector(var1, 128, Long.MAX_VALUE);
   }

   @Deprecated
   public abstract <T> ResourceLeakDetector<T> newResourceLeakDetector(Class<T> var1, int var2, long var3);

   private static final class DefaultResourceLeakDetectorFactory extends ResourceLeakDetectorFactory {
      private final Constructor<?> customClassConstructor;
      private final Constructor<?> obsoleteCustomClassConstructor;

      DefaultResourceLeakDetectorFactory() {
         String var1;
         label34:
         try {
            PrivilegedAction var4 = new PrivilegedAction<String>(this) {
               final DefaultResourceLeakDetectorFactory this$0;

               {
                  this.this$0 = var1;
               }

               public String run() {
                  return SystemPropertyUtil.get("io.netty.customResourceLeakDetector");
               }
            };
            var1 = (String)AccessController.doPrivileged(var4);
         } catch (Throwable var3) {
            ResourceLeakDetectorFactory.logger.error("Could not access System property: io.netty.customResourceLeakDetector", var3);
            var1 = null;
            break label34;
         }

         if (var1 == null) {
            this.customClassConstructor = null;
            this.obsoleteCustomClassConstructor = null;
         } else {
            this.obsoleteCustomClassConstructor = obsoleteCustomClassConstructor(var1);
            this.customClassConstructor = customClassConstructor(var1);
         }

      }

      private static Constructor<?> customClassConstructor(String var0) {
         try {
            Class var1 = Class.forName(var0, true, PlatformDependent.getSystemClassLoader());
            if (ResourceLeakDetector.class.isAssignableFrom(var1)) {
               return var1.getConstructor(Class.class, Integer.TYPE);
            }

            ResourceLeakDetectorFactory.logger.error("Class {} does not inherit from ResourceLeakDetector.", (Object)var0);
         } catch (Throwable var3) {
            ResourceLeakDetectorFactory.logger.error("Could not load custom resource leak detector class provided: {}", var0, var3);
            return null;
         }

         return null;
      }

      private static Constructor<?> obsoleteCustomClassConstructor(String var0) {
         try {
            Class var1 = Class.forName(var0, true, PlatformDependent.getSystemClassLoader());
            if (ResourceLeakDetector.class.isAssignableFrom(var1)) {
               return var1.getConstructor(Class.class, Integer.TYPE, Long.TYPE);
            }

            ResourceLeakDetectorFactory.logger.error("Class {} does not inherit from ResourceLeakDetector.", (Object)var0);
         } catch (Throwable var3) {
            ResourceLeakDetectorFactory.logger.error("Could not load custom resource leak detector class provided: {}", var0, var3);
            return null;
         }

         return null;
      }

      public <T> ResourceLeakDetector<T> newResourceLeakDetector(Class<T> var1, int var2) {
         Constructor var3 = this.customClassConstructor;
         if (var3 != null) {
            label23:
            try {
               ResourceLeakDetector var7 = (ResourceLeakDetector)var3.newInstance(var1, var2);
               ResourceLeakDetectorFactory.logger.debug("Loaded custom ResourceLeakDetector: {}", (Object)this.customClassConstructor.getDeclaringClass().getName());
               return var7;
            } catch (Throwable var5) {
               ResourceLeakDetectorFactory.logger.error("Could not load custom resource leak detector provided: {} with the given resource: {}", this.customClassConstructor.getDeclaringClass().getName(), var1, var5);
               break label23;
            }
         }

         ResourceLeakDetector var6 = new ResourceLeakDetector(var1, var2);
         ResourceLeakDetectorFactory.logger.debug("Loaded default ResourceLeakDetector: {}", (Object)var6);
         return var6;
      }

      public <T> ResourceLeakDetector<T> newResourceLeakDetector(Class<T> var1, int var2, long var3) {
         Constructor var5 = this.obsoleteCustomClassConstructor;
         if (var5 != null) {
            label23:
            try {
               ResourceLeakDetector var8 = (ResourceLeakDetector)var5.newInstance(var1, var2, var3);
               ResourceLeakDetectorFactory.logger.debug("Loaded custom ResourceLeakDetector: {}", (Object)this.obsoleteCustomClassConstructor.getDeclaringClass().getName());
               return var8;
            } catch (Throwable var7) {
               ResourceLeakDetectorFactory.logger.error("Could not load custom resource leak detector provided: {} with the given resource: {}", this.obsoleteCustomClassConstructor.getDeclaringClass().getName(), var1, var7);
               break label23;
            }
         }

         ResourceLeakDetector var9 = new ResourceLeakDetector(var1, var2, var3);
         ResourceLeakDetectorFactory.logger.debug("Loaded default ResourceLeakDetector: {}", (Object)var9);
         return var9;
      }
   }
}
