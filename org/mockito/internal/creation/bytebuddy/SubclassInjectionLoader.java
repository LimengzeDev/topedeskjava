package org.mockito.internal.creation.bytebuddy;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.ProtectionDomain;
import net.bytebuddy.dynamic.loading.ClassInjector;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.utility.GraalImageCode;
import org.mockito.codegen.InjectionBase;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.util.Platform;
import org.mockito.internal.util.StringUtil;

class SubclassInjectionLoader implements SubclassLoader {
   private static final String ERROR_MESSAGE = StringUtil.join("The current JVM does not support any class injection mechanism.", "", "Currently, Mockito supports injection via either by method handle lookups or using sun.misc.Unsafe", "Neither seems to be available on your current JVM.");
   private final SubclassLoader loader;

   SubclassInjectionLoader() {
      if (!Boolean.parseBoolean(System.getProperty("org.mockito.internal.noUnsafeInjection", Boolean.toString(GraalImageCode.getCurrent().isDefined()))) && ClassInjector.UsingReflection.isAvailable()) {
         this.loader = new WithReflection((SubclassInjectionLoader$WithReflection-IA)null);
      } else if (GraalImageCode.getCurrent().isDefined()) {
         this.loader = new WithIsolatedLoader((SubclassInjectionLoader$WithIsolatedLoader-IA)null);
      } else {
         if (!ClassInjector.UsingLookup.isAvailable()) {
            throw new MockitoException(StringUtil.join(ERROR_MESSAGE, "", Platform.describe()));
         }

         this.loader = tryLookup();
      }

   }

   private static SubclassLoader tryLookup() {
      try {
         Class var1 = Class.forName("java.lang.invoke.MethodHandles");
         Object var0 = var1.getMethod("lookup").invoke((Object)null);
         Method var4 = var1.getMethod("privateLookupIn", Class.class, Class.forName("java.lang.invoke.MethodHandles$Lookup"));
         WithLookup var3 = new WithLookup(var0, var4.invoke((Object)null, InjectionBase.class, var0), var4);
         return var3;
      } catch (Exception var2) {
         throw new MockitoException(StringUtil.join(ERROR_MESSAGE, "", Platform.describe()), var2);
      }
   }

   public boolean isDisrespectingOpenness() {
      return this.loader.isDisrespectingOpenness();
   }

   public ClassLoadingStrategy<ClassLoader> resolveStrategy(Class<?> var1, ClassLoader var2, boolean var3) {
      return this.loader.resolveStrategy(var1, var2, var3);
   }

   private static class WithIsolatedLoader implements SubclassLoader {
      private WithIsolatedLoader() {
      }

      // $FF: synthetic method
      WithIsolatedLoader(SubclassInjectionLoader$WithIsolatedLoader-IA var1) {
         this();
      }

      public boolean isDisrespectingOpenness() {
         return false;
      }

      public ClassLoadingStrategy<ClassLoader> resolveStrategy(Class<?> var1, ClassLoader var2, boolean var3) {
         return ClassLoadingStrategy.Default.WRAPPER;
      }
   }

   private static class WithLookup implements SubclassLoader {
      private final Object codegenLookup;
      private final Object lookup;
      private final Method privateLookupIn;

      WithLookup(Object var1, Object var2, Method var3) {
         this.lookup = var1;
         this.codegenLookup = var2;
         this.privateLookupIn = var3;
      }

      public boolean isDisrespectingOpenness() {
         return false;
      }

      public ClassLoadingStrategy<ClassLoader> resolveStrategy(Class<?> var1, ClassLoader var2, boolean var3) {
         if (var3) {
            try {
               Object var10;
               try {
                  var10 = this.privateLookupIn.invoke((Object)null, var1, this.lookup);
               } catch (InvocationTargetException var7) {
                  if (var7.getCause() instanceof IllegalAccessException) {
                     return ClassLoadingStrategy.Default.WRAPPER.with(var1.getProtectionDomain());
                  }

                  throw var7.getCause();
               }

               return ClassLoadingStrategy.UsingLookup.of(var10);
            } catch (Throwable var8) {
               StringBuilder var9 = new StringBuilder();
               var9.append("The Java module system prevents Mockito from defining a mock class in the same package as ");
               var9.append(var1);
               throw new MockitoException(StringUtil.join(var9.toString(), "", "To overcome this, you must open and export the mocked type to Mockito.", "Remember that you can also do so programmatically if the mocked class is defined by the same module as your test code", var8));
            }
         } else {
            return (ClassLoadingStrategy)(var2 == InjectionBase.class.getClassLoader() ? ClassLoadingStrategy.UsingLookup.of(this.codegenLookup) : ClassLoadingStrategy.Default.WRAPPER.with(var1.getProtectionDomain()));
         }
      }
   }

   private static class WithReflection implements SubclassLoader {
      private WithReflection() {
      }

      // $FF: synthetic method
      WithReflection(SubclassInjectionLoader$WithReflection-IA var1) {
         this();
      }

      public boolean isDisrespectingOpenness() {
         return true;
      }

      public ClassLoadingStrategy<ClassLoader> resolveStrategy(Class<?> var1, ClassLoader var2, boolean var3) {
         ClassLoadingStrategy.Default var5 = ClassLoadingStrategy.Default.INJECTION;
         ProtectionDomain var4;
         if (var3) {
            var4 = var1.getProtectionDomain();
         } else {
            var4 = InjectionBase.class.getProtectionDomain();
         }

         return var5.with(var4);
      }
   }
}
