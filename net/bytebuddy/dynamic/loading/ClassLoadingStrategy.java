package net.bytebuddy.dynamic.loading;

import java.io.File;
import java.lang.instrument.Instrumentation;
import java.security.ProtectionDomain;
import java.util.Map;
import java.util.concurrent.Callable;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface ClassLoadingStrategy<T extends ClassLoader> {
   @AlwaysNull
   ClassLoader BOOTSTRAP_LOADER;
   @AlwaysNull
   ProtectionDomain NO_PROTECTION_DOMAIN;

   Map<TypeDescription, Class<?>> load(@MaybeNull T var1, Map<TypeDescription, byte[]> var2);

   public interface Configurable<S extends ClassLoader> extends ClassLoadingStrategy<S> {
      Configurable<S> allowExistingTypes();

      Configurable<S> opened();

      Configurable<S> with(ProtectionDomain var1);

      Configurable<S> with(PackageDefinitionStrategy var1);
   }

   public static enum Default implements Configurable<ClassLoader> {
      private static final Default[] $VALUES;
      CHILD_FIRST,
      CHILD_FIRST_PERSISTENT;

      private static final boolean DEFAULT_FORBID_EXISTING = true;
      INJECTION,
      WRAPPER,
      WRAPPER_PERSISTENT;

      private final Configurable<ClassLoader> dispatcher;

      static {
         Default var0 = new Default("WRAPPER", 0, new WrappingDispatcher(ByteArrayClassLoader.PersistenceHandler.LATENT, false));
         WRAPPER = var0;
         Default var3 = new Default("WRAPPER_PERSISTENT", 1, new WrappingDispatcher(ByteArrayClassLoader.PersistenceHandler.MANIFEST, false));
         WRAPPER_PERSISTENT = var3;
         Default var1 = new Default("CHILD_FIRST", 2, new WrappingDispatcher(ByteArrayClassLoader.PersistenceHandler.LATENT, true));
         CHILD_FIRST = var1;
         Default var4 = new Default("CHILD_FIRST_PERSISTENT", 3, new WrappingDispatcher(ByteArrayClassLoader.PersistenceHandler.MANIFEST, true));
         CHILD_FIRST_PERSISTENT = var4;
         Default var2 = new Default("INJECTION", 4, new InjectionDispatcher());
         INJECTION = var2;
         $VALUES = new Default[]{var0, var3, var1, var4, var2};
      }

      private Default(Configurable var3) {
         this.dispatcher = var3;
      }

      public Configurable<ClassLoader> allowExistingTypes() {
         return this.dispatcher.allowExistingTypes();
      }

      public Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader var1, Map<TypeDescription, byte[]> var2) {
         return this.dispatcher.load(var1, var2);
      }

      public Configurable<ClassLoader> opened() {
         return this.dispatcher.opened();
      }

      public Configurable<ClassLoader> with(ProtectionDomain var1) {
         return this.dispatcher.with(var1);
      }

      public Configurable<ClassLoader> with(PackageDefinitionStrategy var1) {
         return this.dispatcher.with(var1);
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class InjectionDispatcher implements Configurable<ClassLoader> {
         private final boolean forbidExisting;
         private final PackageDefinitionStrategy packageDefinitionStrategy;
         @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
         @MaybeNull
         private final ProtectionDomain protectionDomain;

         protected InjectionDispatcher() {
            this(NO_PROTECTION_DOMAIN, PackageDefinitionStrategy.NoOp.INSTANCE, true);
         }

         private InjectionDispatcher(@MaybeNull ProtectionDomain var1, PackageDefinitionStrategy var2, boolean var3) {
            this.protectionDomain = var1;
            this.packageDefinitionStrategy = var2;
            this.forbidExisting = var3;
         }

         public Configurable<ClassLoader> allowExistingTypes() {
            return new InjectionDispatcher(this.protectionDomain, this.packageDefinitionStrategy, false);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.forbidExisting;
               InjectionDispatcher var4 = (InjectionDispatcher)var1;
               if (var2 != var4.forbidExisting) {
                  return false;
               } else {
                  ProtectionDomain var5 = this.protectionDomain;
                  ProtectionDomain var3 = var4.protectionDomain;
                  if (var3 != null) {
                     if (var5 != null) {
                        if (!var5.equals(var3)) {
                           return false;
                        }

                        return this.packageDefinitionStrategy.equals(var4.packageDefinitionStrategy);
                     }
                  } else if (var5 == null) {
                     return this.packageDefinitionStrategy.equals(var4.packageDefinitionStrategy);
                  }

                  return false;
               }
            }
         }

         public int hashCode() {
            int var2 = this.getClass().hashCode() * 31;
            ProtectionDomain var3 = this.protectionDomain;
            int var1 = var2;
            if (var3 != null) {
               var1 = var2 + var3.hashCode();
            }

            return (var1 * 31 + this.packageDefinitionStrategy.hashCode()) * 31 + this.forbidExisting;
         }

         public Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader var1, Map<TypeDescription, byte[]> var2) {
            if (var1 != null) {
               return (new ClassInjector.UsingReflection(var1, this.protectionDomain, this.packageDefinitionStrategy, this.forbidExisting)).inject(var2);
            } else {
               throw new IllegalArgumentException("Cannot inject classes into the bootstrap class loader");
            }
         }

         public Configurable<ClassLoader> opened() {
            return this;
         }

         public Configurable<ClassLoader> with(ProtectionDomain var1) {
            return new InjectionDispatcher(var1, this.packageDefinitionStrategy, this.forbidExisting);
         }

         public Configurable<ClassLoader> with(PackageDefinitionStrategy var1) {
            return new InjectionDispatcher(this.protectionDomain, var1, this.forbidExisting);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class WrappingDispatcher implements Configurable<ClassLoader> {
         private static final boolean CHILD_FIRST = true;
         private static final boolean PARENT_FIRST = false;
         private final boolean childFirst;
         private final boolean forbidExisting;
         private final PackageDefinitionStrategy packageDefinitionStrategy;
         private final ByteArrayClassLoader.PersistenceHandler persistenceHandler;
         @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
         @MaybeNull
         private final ProtectionDomain protectionDomain;
         private final boolean sealed;

         private WrappingDispatcher(@MaybeNull ProtectionDomain var1, PackageDefinitionStrategy var2, ByteArrayClassLoader.PersistenceHandler var3, boolean var4, boolean var5, boolean var6) {
            this.protectionDomain = var1;
            this.packageDefinitionStrategy = var2;
            this.persistenceHandler = var3;
            this.childFirst = var4;
            this.forbidExisting = var5;
            this.sealed = var6;
         }

         protected WrappingDispatcher(ByteArrayClassLoader.PersistenceHandler var1, boolean var2) {
            this(NO_PROTECTION_DOMAIN, PackageDefinitionStrategy.Trivial.INSTANCE, var1, var2, true, true);
         }

         public Configurable<ClassLoader> allowExistingTypes() {
            return new WrappingDispatcher(this.protectionDomain, this.packageDefinitionStrategy, this.persistenceHandler, this.childFirst, false, this.sealed);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.childFirst;
               WrappingDispatcher var5 = (WrappingDispatcher)var1;
               if (var2 != var5.childFirst) {
                  return false;
               } else if (this.forbidExisting != var5.forbidExisting) {
                  return false;
               } else if (this.sealed != var5.sealed) {
                  return false;
               } else if (!this.persistenceHandler.equals(var5.persistenceHandler)) {
                  return false;
               } else {
                  ProtectionDomain var4 = this.protectionDomain;
                  ProtectionDomain var3 = var5.protectionDomain;
                  if (var3 != null) {
                     if (var4 == null) {
                        return false;
                     }

                     if (!var4.equals(var3)) {
                        return false;
                     }
                  } else if (var4 != null) {
                     return false;
                  }

                  if (!this.packageDefinitionStrategy.equals(var5.packageDefinitionStrategy)) {
                     return false;
                  } else {
                     return true;
                  }
               }
            }
         }

         public int hashCode() {
            int var2 = this.getClass().hashCode() * 31;
            ProtectionDomain var3 = this.protectionDomain;
            int var1 = var2;
            if (var3 != null) {
               var1 = var2 + var3.hashCode();
            }

            return ((((var1 * 31 + this.persistenceHandler.hashCode()) * 31 + this.packageDefinitionStrategy.hashCode()) * 31 + this.childFirst) * 31 + this.forbidExisting) * 31 + this.sealed;
         }

         public Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader var1, Map<TypeDescription, byte[]> var2) {
            Map var3;
            if (this.childFirst) {
               var3 = ByteArrayClassLoader.ChildFirst.load(var1, var2, this.protectionDomain, this.persistenceHandler, this.packageDefinitionStrategy, this.forbidExisting, this.sealed);
            } else {
               var3 = ByteArrayClassLoader.load(var1, var2, this.protectionDomain, this.persistenceHandler, this.packageDefinitionStrategy, this.forbidExisting, this.sealed);
            }

            return var3;
         }

         public Configurable<ClassLoader> opened() {
            return new WrappingDispatcher(this.protectionDomain, this.packageDefinitionStrategy, this.persistenceHandler, this.childFirst, this.forbidExisting, false);
         }

         public Configurable<ClassLoader> with(ProtectionDomain var1) {
            return new WrappingDispatcher(var1, this.packageDefinitionStrategy, this.persistenceHandler, this.childFirst, this.forbidExisting, this.sealed);
         }

         public Configurable<ClassLoader> with(PackageDefinitionStrategy var1) {
            return new WrappingDispatcher(this.protectionDomain, var1, this.persistenceHandler, this.childFirst, this.forbidExisting, this.sealed);
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForBootstrapInjection implements ClassLoadingStrategy<ClassLoader> {
      private final File folder;
      private final Instrumentation instrumentation;

      public ForBootstrapInjection(Instrumentation var1, File var2) {
         this.instrumentation = var1;
         this.folder = var2;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            Instrumentation var2 = this.instrumentation;
            ForBootstrapInjection var3 = (ForBootstrapInjection)var1;
            if (!var2.equals(var3.instrumentation)) {
               return false;
            } else {
               return this.folder.equals(var3.folder);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.instrumentation.hashCode()) * 31 + this.folder.hashCode();
      }

      public Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader var1, Map<TypeDescription, byte[]> var2) {
         Object var3;
         if (var1 == null) {
            var3 = ClassInjector.UsingInstrumentation.of(this.folder, ClassInjector.UsingInstrumentation.Target.BOOTSTRAP, this.instrumentation);
         } else {
            var3 = new ClassInjector.UsingReflection(var1);
         }

         return ((ClassInjector)var3).inject(var2);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForJnaInjection implements ClassLoadingStrategy<ClassLoader> {
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final ProtectionDomain protectionDomain;

      public ForJnaInjection() {
         this(NO_PROTECTION_DOMAIN);
      }

      public ForJnaInjection(@MaybeNull ProtectionDomain var1) {
         this.protectionDomain = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            ProtectionDomain var2 = this.protectionDomain;
            ProtectionDomain var3 = ((ForJnaInjection)var1).protectionDomain;
            if (var3 != null) {
               if (var2 == null) {
                  return false;
               }

               if (!var2.equals(var3)) {
                  return false;
               }
            } else if (var2 != null) {
               return false;
            }

            return true;
         }
      }

      public int hashCode() {
         int var2 = this.getClass().hashCode() * 31;
         ProtectionDomain var3 = this.protectionDomain;
         int var1 = var2;
         if (var3 != null) {
            var1 = var2 + var3.hashCode();
         }

         return var1;
      }

      public Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader var1, Map<TypeDescription, byte[]> var2) {
         return (new ClassInjector.UsingUnsafe(var1, this.protectionDomain)).inject(var2);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForUnsafeInjection implements ClassLoadingStrategy<ClassLoader> {
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final ProtectionDomain protectionDomain;

      public ForUnsafeInjection() {
         this(NO_PROTECTION_DOMAIN);
      }

      public ForUnsafeInjection(@MaybeNull ProtectionDomain var1) {
         this.protectionDomain = var1;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            ProtectionDomain var2 = this.protectionDomain;
            ProtectionDomain var3 = ((ForUnsafeInjection)var1).protectionDomain;
            if (var3 != null) {
               if (var2 == null) {
                  return false;
               }

               if (!var2.equals(var3)) {
                  return false;
               }
            } else if (var2 != null) {
               return false;
            }

            return true;
         }
      }

      public int hashCode() {
         int var2 = this.getClass().hashCode() * 31;
         ProtectionDomain var3 = this.protectionDomain;
         int var1 = var2;
         if (var3 != null) {
            var1 = var2 + var3.hashCode();
         }

         return var1;
      }

      public Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader var1, Map<TypeDescription, byte[]> var2) {
         return (new ClassInjector.UsingUnsafe(var1, this.protectionDomain)).inject(var2);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class UsingLookup implements ClassLoadingStrategy<ClassLoader> {
      private final ClassInjector classInjector;

      protected UsingLookup(ClassInjector var1) {
         this.classInjector = var1;
      }

      public static ClassLoadingStrategy<ClassLoader> of(Object var0) {
         return new UsingLookup(ClassInjector.UsingLookup.of(var0));
      }

      public static ClassLoadingStrategy<ClassLoader> withFallback(Callable<?> var0) {
         return withFallback(var0, false);
      }

      public static ClassLoadingStrategy<ClassLoader> withFallback(Callable<?> var0, boolean var1) {
         if (ClassInjector.UsingLookup.isAvailable()) {
            try {
               ClassLoadingStrategy var3 = of(var0.call());
               return var3;
            } catch (Exception var2) {
               throw new IllegalStateException(var2);
            }
         } else if (ClassInjector.UsingUnsafe.isAvailable()) {
            return new ForUnsafeInjection();
         } else if (var1) {
            return ClassLoadingStrategy.Default.WRAPPER;
         } else {
            throw new IllegalStateException("Neither lookup or unsafe class injection is available");
         }
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.classInjector.equals(((UsingLookup)var1).classInjector);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.classInjector.hashCode();
      }

      public Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader var1, Map<TypeDescription, byte[]> var2) {
         return this.classInjector.inject(var2);
      }
   }
}
