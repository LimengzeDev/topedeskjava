package net.bytebuddy.dynamic.loading;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.GraalImageCode;
import net.bytebuddy.utility.JavaModule;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public class ByteArrayClassLoader extends InjectionClassLoader {
   private static final boolean ACCESS_CONTROLLER;
   private static final int FROM_BEGINNING = 0;
   @AlwaysNull
   private static final URL NO_URL;
   private static final PackageLookupStrategy PACKAGE_LOOKUP_STRATEGY;
   protected static final SynchronizationStrategy.Initializable SYNCHRONIZATION_STRATEGY;
   public static final String URL_SCHEMA = "bytebuddy";
   @MaybeNull
   protected final Object accessControlContext;
   protected final ClassFilePostProcessor classFilePostProcessor;
   protected final PackageDefinitionStrategy packageDefinitionStrategy;
   protected final PersistenceHandler persistenceHandler;
   @MaybeNull
   protected final ProtectionDomain protectionDomain;
   protected final ConcurrentMap<String, byte[]> typeDefinitions;

   static {
      boolean var0 = false;

      label16: {
         try {
            Class.forName("java.security.AccessController", false, (ClassLoader)null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
            break label16;
         } catch (ClassNotFoundException var2) {
         } catch (SecurityException var3) {
            var0 = true;
         }

         ACCESS_CONTROLLER = var0;
      }

      NO_URL = null;
      PACKAGE_LOOKUP_STRATEGY = (PackageLookupStrategy)doPrivileged(ByteArrayClassLoader.PackageLookupStrategy.CreationAction.INSTANCE);
      SYNCHRONIZATION_STRATEGY = (SynchronizationStrategy.Initializable)doPrivileged(ByteArrayClassLoader.SynchronizationStrategy.CreationAction.INSTANCE);
      doRegisterAsParallelCapable();
   }

   public ByteArrayClassLoader(@MaybeNull ClassLoader var1, Map<String, byte[]> var2) {
      this(var1, true, var2);
   }

   public ByteArrayClassLoader(@MaybeNull ClassLoader var1, Map<String, byte[]> var2, @MaybeNull ProtectionDomain var3, PersistenceHandler var4, PackageDefinitionStrategy var5) {
      this(var1, true, var2, var3, var4, var5);
   }

   public ByteArrayClassLoader(@MaybeNull ClassLoader var1, Map<String, byte[]> var2, @MaybeNull ProtectionDomain var3, PersistenceHandler var4, PackageDefinitionStrategy var5, ClassFilePostProcessor var6) {
      this(var1, true, var2, var3, var4, var5, var6);
   }

   public ByteArrayClassLoader(@MaybeNull ClassLoader var1, Map<String, byte[]> var2, PersistenceHandler var3) {
      this(var1, true, var2, var3);
   }

   public ByteArrayClassLoader(@MaybeNull ClassLoader var1, boolean var2, Map<String, byte[]> var3) {
      this(var1, var2, var3, ByteArrayClassLoader.PersistenceHandler.LATENT);
   }

   public ByteArrayClassLoader(@MaybeNull ClassLoader var1, boolean var2, Map<String, byte[]> var3, @MaybeNull ProtectionDomain var4, PersistenceHandler var5, PackageDefinitionStrategy var6) {
      this(var1, var2, var3, var4, var5, var6, ClassFilePostProcessor.NoOp.INSTANCE);
   }

   public ByteArrayClassLoader(@MaybeNull ClassLoader var1, boolean var2, Map<String, byte[]> var3, @MaybeNull ProtectionDomain var4, PersistenceHandler var5, PackageDefinitionStrategy var6, ClassFilePostProcessor var7) {
      super(var1, var2);
      this.typeDefinitions = new ConcurrentHashMap(var3);
      this.protectionDomain = var4;
      this.persistenceHandler = var5;
      this.packageDefinitionStrategy = var6;
      this.classFilePostProcessor = var7;
      this.accessControlContext = getContext();
   }

   public ByteArrayClassLoader(@MaybeNull ClassLoader var1, boolean var2, Map<String, byte[]> var3, PersistenceHandler var4) {
      this(var1, var2, var3, ClassLoadingStrategy.NO_PROTECTION_DOMAIN, var4, PackageDefinitionStrategy.Trivial.INSTANCE);
   }

   @MaybeNull
   private Package doGetPackage(String var1) {
      return this.getPackage(var1);
   }

   @AccessControllerPlugin.Enhance
   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
   }

   @AccessControllerPlugin.Enhance
   private static <T> T doPrivileged(PrivilegedAction<T> var0, @MaybeNull Object var1) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0, (AccessControlContext)var1) : var0.run();
   }

   private static void doRegisterAsParallelCapable() {
      try {
         Method var0 = ClassLoader.class.getDeclaredMethod("registerAsParallelCapable");
         var0.setAccessible(true);
         var0.invoke((Object)null);
      } finally {
         return;
      }

   }

   @AccessControllerPlugin.Enhance
   @MaybeNull
   private static Object getContext() {
      return ACCESS_CONTROLLER ? AccessController.getContext() : null;
   }

   public static Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader var0, Map<TypeDescription, byte[]> var1) {
      return load(var0, var1, ClassLoadingStrategy.NO_PROTECTION_DOMAIN, ByteArrayClassLoader.PersistenceHandler.LATENT, PackageDefinitionStrategy.Trivial.INSTANCE, false, true);
   }

   public static Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader var0, Map<TypeDescription, byte[]> var1, @MaybeNull ProtectionDomain var2, PersistenceHandler var3, PackageDefinitionStrategy var4, boolean var5, boolean var6) {
      HashMap var9 = new HashMap();
      Iterator var8 = var1.entrySet().iterator();

      while(var8.hasNext()) {
         Map.Entry var7 = (Map.Entry)var8.next();
         var9.put(((TypeDescription)var7.getKey()).getName(), var7.getValue());
      }

      ByteArrayClassLoader var17 = new ByteArrayClassLoader(var0, var6, var9, var2, var3, var4, ClassFilePostProcessor.NoOp.INSTANCE);
      LinkedHashMap var20 = new LinkedHashMap();
      Iterator var22 = var1.keySet().iterator();

      while(true) {
         if (var22.hasNext()) {
            TypeDescription var14 = (TypeDescription)var22.next();

            ClassNotFoundException var10000;
            label47: {
               Class var15;
               boolean var10001;
               label63: {
                  try {
                     var15 = Class.forName(var14.getName(), false, var17);
                     if (GraalImageCode.getCurrent().isNativeImageExecution()) {
                        break label63;
                     }
                  } catch (ClassNotFoundException var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label47;
                  }

                  if (var5) {
                     label64: {
                        try {
                           if (var15.getClassLoader() == var17) {
                              break label64;
                           }
                        } catch (ClassNotFoundException var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label47;
                        }

                        try {
                           StringBuilder var18 = new StringBuilder();
                           var18.append("Class already loaded: ");
                           var18.append(var15);
                           IllegalStateException var21 = new IllegalStateException(var18.toString());
                           throw var21;
                        } catch (ClassNotFoundException var10) {
                           var10000 = var10;
                           var10001 = false;
                           break label47;
                        }
                     }
                  }
               }

               try {
                  var20.put(var14, var15);
                  continue;
               } catch (ClassNotFoundException var11) {
                  var10000 = var11;
                  var10001 = false;
               }
            }

            ClassNotFoundException var19 = var10000;
            StringBuilder var16 = new StringBuilder();
            var16.append("Cannot load class ");
            var16.append(var14);
            throw new IllegalStateException(var16.toString(), var19);
         }

         return var20;
      }
   }

   private static Object methodHandle() throws Exception {
      return Class.forName("java.lang.invoke.MethodHandles").getMethod("lookup").invoke((Object)null);
   }

   protected Map<String, Class<?>> doDefineClasses(Map<String, byte[]> param1) throws ClassNotFoundException {
      // $FF: Couldn't be decompiled
   }

   protected Class<?> findClass(String var1) throws ClassNotFoundException {
      byte[] var2 = this.persistenceHandler.lookup(var1, this.typeDefinitions);
      if (var2 != null) {
         return (Class)doPrivileged(new ClassDefinitionAction(this, var1, this.classFilePostProcessor.transform(this, var1, this.protectionDomain, var2)), this.accessControlContext);
      } else {
         throw new ClassNotFoundException(var1);
      }
   }

   @MaybeNull
   protected URL findResource(String var1) {
      return this.persistenceHandler.url(var1, this.typeDefinitions);
   }

   protected Enumeration<URL> findResources(String var1) {
      URL var2 = this.persistenceHandler.url(var1, this.typeDefinitions);
      Object var3;
      if (var2 == null) {
         var3 = ByteArrayClassLoader.EmptyEnumeration.INSTANCE;
      } else {
         var3 = new SingletonEnumeration(var2);
      }

      return (Enumeration)var3;
   }

   public static class ChildFirst extends ByteArrayClassLoader {
      private static final String CLASS_FILE_SUFFIX = ".class";

      static {
         doRegisterAsParallelCapable();
      }

      public ChildFirst(@MaybeNull ClassLoader var1, Map<String, byte[]> var2) {
         super(var1, var2);
      }

      public ChildFirst(@MaybeNull ClassLoader var1, Map<String, byte[]> var2, @MaybeNull ProtectionDomain var3, PersistenceHandler var4, PackageDefinitionStrategy var5) {
         super(var1, var2, var3, var4, var5);
      }

      public ChildFirst(@MaybeNull ClassLoader var1, Map<String, byte[]> var2, @MaybeNull ProtectionDomain var3, PersistenceHandler var4, PackageDefinitionStrategy var5, ClassFilePostProcessor var6) {
         super(var1, var2, var3, var4, var5, var6);
      }

      public ChildFirst(@MaybeNull ClassLoader var1, Map<String, byte[]> var2, PersistenceHandler var3) {
         super(var1, var2, var3);
      }

      public ChildFirst(@MaybeNull ClassLoader var1, boolean var2, Map<String, byte[]> var3) {
         super(var1, var2, var3);
      }

      public ChildFirst(@MaybeNull ClassLoader var1, boolean var2, Map<String, byte[]> var3, @MaybeNull ProtectionDomain var4, PersistenceHandler var5, PackageDefinitionStrategy var6) {
         super(var1, var2, var3, var4, var5, var6);
      }

      public ChildFirst(@MaybeNull ClassLoader var1, boolean var2, Map<String, byte[]> var3, @MaybeNull ProtectionDomain var4, PersistenceHandler var5, PackageDefinitionStrategy var6, ClassFilePostProcessor var7) {
         super(var1, var2, var3, var4, var5, var6, var7);
      }

      public ChildFirst(@MaybeNull ClassLoader var1, boolean var2, Map<String, byte[]> var3, PersistenceHandler var4) {
         super(var1, var2, var3, var4);
      }

      private static void doRegisterAsParallelCapable() {
         try {
            Method var0 = ClassLoader.class.getDeclaredMethod("registerAsParallelCapable");
            var0.setAccessible(true);
            var0.invoke((Object)null);
         } finally {
            return;
         }

      }

      private boolean isShadowed(String var1) {
         boolean var2 = this.persistenceHandler.isManifest();
         boolean var3 = false;
         if (!var2 && var1.endsWith(".class")) {
            synchronized(this){}

            Throwable var10000;
            boolean var10001;
            label344: {
               try {
                  var1 = var1.replace('/', '.').substring(0, var1.length() - 6);
                  if (this.typeDefinitions.containsKey(var1)) {
                     return true;
                  }
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label344;
               }

               Class var34;
               try {
                  var34 = this.findLoadedClass(var1);
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label344;
               }

               var2 = var3;
               if (var34 != null) {
                  label345: {
                     var2 = var3;

                     try {
                        if (var34.getClassLoader() != this) {
                           break label345;
                        }
                     } catch (Throwable var31) {
                        var10000 = var31;
                        var10001 = false;
                        break label344;
                     }

                     var2 = true;
                  }
               }

               label320:
               try {
                  return var2;
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label320;
               }
            }

            while(true) {
               Throwable var35 = var10000;

               try {
                  throw var35;
               } catch (Throwable var29) {
                  var10000 = var29;
                  var10001 = false;
                  continue;
               }
            }
         } else {
            return false;
         }
      }

      public static Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader var0, Map<TypeDescription, byte[]> var1) {
         return load(var0, var1, ClassLoadingStrategy.NO_PROTECTION_DOMAIN, ByteArrayClassLoader.PersistenceHandler.LATENT, PackageDefinitionStrategy.Trivial.INSTANCE, false, true);
      }

      public static Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader var0, Map<TypeDescription, byte[]> var1, @MaybeNull ProtectionDomain var2, PersistenceHandler var3, PackageDefinitionStrategy var4, boolean var5, boolean var6) {
         HashMap var7 = new HashMap();
         Iterator var8 = var1.entrySet().iterator();

         while(var8.hasNext()) {
            Map.Entry var9 = (Map.Entry)var8.next();
            var7.put(((TypeDescription)var9.getKey()).getName(), var9.getValue());
         }

         ChildFirst var17 = new ChildFirst(var0, var6, var7, var2, var3, var4, ClassFilePostProcessor.NoOp.INSTANCE);
         LinkedHashMap var19 = new LinkedHashMap();
         Iterator var21 = var1.keySet().iterator();

         while(true) {
            if (var21.hasNext()) {
               TypeDescription var14 = (TypeDescription)var21.next();

               ClassNotFoundException var10000;
               StringBuilder var18;
               label47: {
                  Class var15;
                  boolean var10001;
                  label63: {
                     try {
                        var15 = Class.forName(var14.getName(), false, var17);
                        if (GraalImageCode.getCurrent().isNativeImageExecution()) {
                           break label63;
                        }
                     } catch (ClassNotFoundException var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label47;
                     }

                     if (var5) {
                        label64: {
                           try {
                              if (var15.getClassLoader() == var17) {
                                 break label64;
                              }
                           } catch (ClassNotFoundException var13) {
                              var10000 = var13;
                              var10001 = false;
                              break label47;
                           }

                           try {
                              var18 = new StringBuilder();
                              var18.append("Class already loaded: ");
                              var18.append(var15);
                              IllegalStateException var20 = new IllegalStateException(var18.toString());
                              throw var20;
                           } catch (ClassNotFoundException var10) {
                              var10000 = var10;
                              var10001 = false;
                              break label47;
                           }
                        }
                     }
                  }

                  try {
                     var19.put(var14, var15);
                     continue;
                  } catch (ClassNotFoundException var11) {
                     var10000 = var11;
                     var10001 = false;
                  }
               }

               ClassNotFoundException var16 = var10000;
               var18 = new StringBuilder();
               var18.append("Cannot load class ");
               var18.append(var14);
               throw new IllegalStateException(var18.toString(), var16);
            }

            return var19;
         }
      }

      public URL getResource(String var1) {
         URL var3 = this.persistenceHandler.url(var1, this.typeDefinitions);
         URL var2 = var3;
         if (var3 == null) {
            if (this.isShadowed(var1)) {
               var2 = var3;
            } else {
               var2 = super.getResource(var1);
            }
         }

         return var2;
      }

      public Enumeration<URL> getResources(String var1) throws IOException {
         URL var2 = this.persistenceHandler.url(var1, this.typeDefinitions);
         Object var3;
         if (var2 == null) {
            var3 = super.getResources(var1);
         } else {
            var3 = new PrependingEnumeration(var2, super.getResources(var1));
         }

         return (Enumeration)var3;
      }

      protected Class<?> loadClass(String param1, boolean param2) throws ClassNotFoundException {
         // $FF: Couldn't be decompiled
      }

      protected static class PrependingEnumeration implements Enumeration<URL> {
         private final Enumeration<URL> enumeration;
         @MaybeNull
         private URL nextElement;

         protected PrependingEnumeration(URL var1, Enumeration<URL> var2) {
            this.nextElement = var1;
            this.enumeration = var2;
         }

         public boolean hasMoreElements() {
            boolean var1;
            if (this.nextElement != null && this.enumeration.hasMoreElements()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public URL nextElement() {
            if (this.nextElement != null && this.enumeration.hasMoreElements()) {
               URL var1;
               try {
                  var1 = this.nextElement;
               } finally {
                  this.nextElement = (URL)this.enumeration.nextElement();
               }

               return var1;
            } else {
               throw new NoSuchElementException();
            }
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance(
      includeSyntheticFields = true
   )
   protected class ClassDefinitionAction implements PrivilegedAction<Class<?>> {
      private final byte[] binaryRepresentation;
      private final String name;
      final ByteArrayClassLoader this$0;

      protected ClassDefinitionAction(ByteArrayClassLoader var1, String var2, byte[] var3) {
         this.this$0 = var1;
         this.name = var2;
         this.binaryRepresentation = var3;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            String var2 = this.name;
            ClassDefinitionAction var3 = (ClassDefinitionAction)var1;
            if (!var2.equals(var3.name)) {
               return false;
            } else if (!Arrays.equals(this.binaryRepresentation, var3.binaryRepresentation)) {
               return false;
            } else {
               return this.this$0.equals(var3.this$0);
            }
         }
      }

      public int hashCode() {
         return ((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + Arrays.hashCode(this.binaryRepresentation)) * 31 + this.this$0.hashCode();
      }

      public Class<?> run() {
         int var1 = this.name.lastIndexOf(46);
         String var2;
         if (var1 != -1) {
            var2 = this.name.substring(0, var1);
            PackageDefinitionStrategy.Definition var4 = this.this$0.packageDefinitionStrategy.define(this.this$0, var2, this.name);
            if (var4.isDefined()) {
               Package var3 = ByteArrayClassLoader.PACKAGE_LOOKUP_STRATEGY.apply(this.this$0, var2);
               if (var3 == null) {
                  this.this$0.definePackage(var2, var4.getSpecificationTitle(), var4.getSpecificationVersion(), var4.getSpecificationVendor(), var4.getImplementationTitle(), var4.getImplementationVersion(), var4.getImplementationVendor(), var4.getSealBase());
               } else if (!var4.isCompatibleTo(var3)) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("Sealing violation for package ");
                  var6.append(var2);
                  throw new SecurityException(var6.toString());
               }
            }
         }

         ByteArrayClassLoader var5 = this.this$0;
         var2 = this.name;
         byte[] var7 = this.binaryRepresentation;
         return var5.defineClass(var2, var7, 0, var7.length, var5.protectionDomain);
      }
   }

   protected static enum EmptyEnumeration implements Enumeration<URL> {
      private static final EmptyEnumeration[] $VALUES;
      INSTANCE;

      static {
         EmptyEnumeration var0 = new EmptyEnumeration("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new EmptyEnumeration[]{var0};
      }

      public boolean hasMoreElements() {
         return false;
      }

      public URL nextElement() {
         throw new NoSuchElementException();
      }
   }

   protected interface PackageLookupStrategy {
      @MaybeNull
      Package apply(ByteArrayClassLoader var1, String var2);

      public static enum CreationAction implements PrivilegedAction<PackageLookupStrategy> {
         private static final CreationAction[] $VALUES;
         INSTANCE;

         static {
            CreationAction var0 = new CreationAction("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new CreationAction[]{var0};
         }

         public PackageLookupStrategy run() {
            if (JavaModule.isSupported()) {
               try {
                  ForJava9CapableVm var1 = new ForJava9CapableVm(ClassLoader.class.getMethod("getDefinedPackage", String.class));
                  return var1;
               } catch (Exception var2) {
                  return ByteArrayClassLoader.PackageLookupStrategy.ForLegacyVm.INSTANCE;
               }
            } else {
               return ByteArrayClassLoader.PackageLookupStrategy.ForLegacyVm.INSTANCE;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForJava9CapableVm implements PackageLookupStrategy {
         private final Method getDefinedPackage;

         protected ForJava9CapableVm(Method var1) {
            this.getDefinedPackage = var1;
         }

         @MaybeNull
         public Package apply(ByteArrayClassLoader var1, String var2) {
            try {
               Package var5 = (Package)this.getDefinedPackage.invoke(var1, var2);
               return var5;
            } catch (IllegalAccessException var3) {
               throw new IllegalStateException(var3);
            } catch (InvocationTargetException var4) {
               throw new IllegalStateException(var4.getTargetException());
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
               return this.getDefinedPackage.equals(((ForJava9CapableVm)var1).getDefinedPackage);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.getDefinedPackage.hashCode();
         }
      }

      public static enum ForLegacyVm implements PackageLookupStrategy {
         private static final ForLegacyVm[] $VALUES;
         INSTANCE;

         static {
            ForLegacyVm var0 = new ForLegacyVm("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForLegacyVm[]{var0};
         }

         @MaybeNull
         public Package apply(ByteArrayClassLoader var1, String var2) {
            return var1.doGetPackage(var2);
         }
      }
   }

   public static enum PersistenceHandler {
      private static final PersistenceHandler[] $VALUES;
      private static final String CLASS_FILE_SUFFIX = ".class";
      LATENT,
      MANIFEST;

      private final boolean manifest;

      static {
         PersistenceHandler var1 = new PersistenceHandler("MANIFEST", 0, true) {
            protected byte[] lookup(String var1, ConcurrentMap<String, byte[]> var2) {
               return (byte[])var2.get(var1);
            }

            protected void release(String var1, ConcurrentMap<String, byte[]> var2) {
            }

            protected URL url(String var1, ConcurrentMap<String, byte[]> var2) {
               if (!var1.endsWith(".class")) {
                  return ByteArrayClassLoader.NO_URL;
               } else {
                  String var3 = var1;
                  if (var1.startsWith("/")) {
                     var3 = var1.substring(1);
                  }

                  byte[] var4 = (byte[])var2.get(var3.replace('/', '.').substring(0, var3.length() - 6));
                  URL var5;
                  if (var4 == null) {
                     var5 = ByteArrayClassLoader.NO_URL;
                  } else {
                     var5 = (URL)ByteArrayClassLoader.doPrivileged(new UrlDefinitionAction(var3, var4));
                  }

                  return var5;
               }
            }
         };
         MANIFEST = var1;
         PersistenceHandler var0 = new PersistenceHandler("LATENT", 1, false) {
            protected byte[] lookup(String var1, ConcurrentMap<String, byte[]> var2) {
               return (byte[])var2.remove(var1);
            }

            protected void release(String var1, ConcurrentMap<String, byte[]> var2) {
               var2.remove(var1);
            }

            protected URL url(String var1, ConcurrentMap<String, byte[]> var2) {
               return ByteArrayClassLoader.NO_URL;
            }
         };
         LATENT = var0;
         $VALUES = new PersistenceHandler[]{var1, var0};
      }

      private PersistenceHandler(boolean var3) {
         this.manifest = var3;
      }

      // $FF: synthetic method
      PersistenceHandler(boolean var3, Object var4) {
         this(var3);
      }

      public boolean isManifest() {
         return this.manifest;
      }

      @MaybeNull
      protected abstract byte[] lookup(String var1, ConcurrentMap<String, byte[]> var2);

      protected abstract void release(String var1, ConcurrentMap<String, byte[]> var2);

      @MaybeNull
      protected abstract URL url(String var1, ConcurrentMap<String, byte[]> var2);

      @HashCodeAndEqualsPlugin.Enhance
      protected static class UrlDefinitionAction implements PrivilegedAction<URL> {
         private static final boolean ACCESS_CONTROLLER;
         private static final Dispatcher DISPATCHER;
         private static final String ENCODING = "UTF-8";
         private static final String NO_FILE = "";
         private static final int NO_PORT = -1;
         private final byte[] binaryRepresentation;
         private final String typeName;

         static {
            boolean var0 = false;

            label16: {
               try {
                  Class.forName("java.security.AccessController", false, (ClassLoader)null);
                  ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
                  break label16;
               } catch (ClassNotFoundException var2) {
               } catch (SecurityException var3) {
                  var0 = true;
               }

               ACCESS_CONTROLLER = var0;
            }

            DISPATCHER = (Dispatcher)doPrivileged(JavaDispatcher.of(Dispatcher.class));
         }

         protected UrlDefinitionAction(String var1, byte[] var2) {
            this.typeName = var1;
            this.binaryRepresentation = var2;
         }

         @AccessControllerPlugin.Enhance
         private static <T> T doPrivileged(PrivilegedAction<T> var0) {
            return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               String var2 = this.typeName;
               UrlDefinitionAction var3 = (UrlDefinitionAction)var1;
               if (!var2.equals(var3.typeName)) {
                  return false;
               } else {
                  return Arrays.equals(this.binaryRepresentation, var3.binaryRepresentation);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.typeName.hashCode()) * 31 + Arrays.hashCode(this.binaryRepresentation);
         }

         public URL run() {
            // $FF: Couldn't be decompiled
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class ByteArrayUrlStreamHandler extends URLStreamHandler {
            private final byte[] binaryRepresentation;

            protected ByteArrayUrlStreamHandler(byte[] var1) {
               this.binaryRepresentation = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return Arrays.equals(this.binaryRepresentation, ((ByteArrayUrlStreamHandler)var1).binaryRepresentation);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + Arrays.hashCode(this.binaryRepresentation);
            }

            protected URLConnection openConnection(URL var1) {
               return new ByteArrayUrlConnection(var1, new ByteArrayInputStream(this.binaryRepresentation));
            }

            protected static class ByteArrayUrlConnection extends URLConnection {
               private final InputStream inputStream;

               protected ByteArrayUrlConnection(URL var1, InputStream var2) {
                  super(var1);
                  this.inputStream = var2;
               }

               public void connect() {
                  this.connected = true;
               }

               public InputStream getInputStream() {
                  this.connect();
                  return this.inputStream;
               }
            }
         }

         @JavaDispatcher.Proxied("java.net.URL")
         protected interface Dispatcher {
            @JavaDispatcher.IsConstructor
            @JavaDispatcher.Proxied("make")
            URL make(String var1, String var2, int var3, String var4, URLStreamHandler var5) throws MalformedURLException;

            @JavaDispatcher.Defaults
            @JavaDispatcher.IsStatic
            @JavaDispatcher.Proxied("of")
            @MaybeNull
            URL of(URI var1, URLStreamHandler var2) throws MalformedURLException;
         }
      }
   }

   protected static class SingletonEnumeration implements Enumeration<URL> {
      @MaybeNull
      private URL element;

      protected SingletonEnumeration(URL var1) {
         this.element = var1;
      }

      public boolean hasMoreElements() {
         boolean var1;
         if (this.element != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public URL nextElement() {
         URL var1 = this.element;
         if (var1 != null) {
            this.element = null;
            return var1;
         } else {
            throw new NoSuchElementException();
         }
      }
   }

   protected interface SynchronizationStrategy {
      Object getClassLoadingLock(ByteArrayClassLoader var1, String var2);

      public static enum CreationAction implements PrivilegedAction<Initializable> {
         private static final CreationAction[] $VALUES;
         INSTANCE;

         static {
            CreationAction var0 = new CreationAction("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new CreationAction[]{var0};
         }

         public Initializable run() {
            try {
               Class var2 = Class.forName("java.lang.invoke.MethodType");
               Class var8 = Class.forName("java.lang.invoke.MethodHandle");
               ForJava8CapableVm var9 = new ForJava8CapableVm(Class.forName("java.lang.invoke.MethodHandles$Lookup").getMethod("findVirtual", Class.class, String.class, var2).invoke(ByteArrayClassLoader.methodHandle(), ClassLoader.class, "getClassLoadingLock", var2.getMethod("methodType", Class.class, Class[].class).invoke((Object)null, Object.class, new Class[]{String.class})), var8.getMethod("bindTo", Object.class), var8.getMethod("invokeWithArguments", Object[].class));
               return var9;
            } catch (Exception var6) {
               Object var1;
               boolean var10001;
               label35: {
                  try {
                     if (ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isAtLeast(ClassFileVersion.JAVA_V9) && ByteArrayClassLoader.class.getClassLoader() == null) {
                        var1 = ByteArrayClassLoader.SynchronizationStrategy.ForLegacyVm.INSTANCE;
                        break label35;
                     }
                  } catch (Exception var5) {
                     var10001 = false;
                     return ByteArrayClassLoader.SynchronizationStrategy.ForLegacyVm.INSTANCE;
                  }

                  try {
                     var1 = new ForJava7CapableVm(ClassLoader.class.getDeclaredMethod("getClassLoadingLock", String.class));
                  } catch (Exception var4) {
                     var10001 = false;
                     return ByteArrayClassLoader.SynchronizationStrategy.ForLegacyVm.INSTANCE;
                  }
               }

               try {
                  Initializable var7 = (Initializable)var1;
                  return var7;
               } catch (Exception var3) {
                  var10001 = false;
                  return ByteArrayClassLoader.SynchronizationStrategy.ForLegacyVm.INSTANCE;
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForJava7CapableVm implements SynchronizationStrategy, Initializable {
         private final Method method;

         protected ForJava7CapableVm(Method var1) {
            this.method = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.method.equals(((ForJava7CapableVm)var1).method);
            }
         }

         public Object getClassLoadingLock(ByteArrayClassLoader var1, String var2) {
            try {
               Object var5 = this.method.invoke(var1, var2);
               return var5;
            } catch (IllegalAccessException var3) {
               throw new IllegalStateException(var3);
            } catch (InvocationTargetException var4) {
               throw new IllegalStateException(var4.getTargetException());
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.method.hashCode();
         }

         public SynchronizationStrategy initialize() {
            try {
               this.method.setAccessible(true);
               return this;
            } catch (Exception var2) {
               return ByteArrayClassLoader.SynchronizationStrategy.ForLegacyVm.INSTANCE;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForJava8CapableVm implements SynchronizationStrategy, Initializable {
         private final Method bindTo;
         private final Method invokeWithArguments;
         private final Object methodHandle;

         protected ForJava8CapableVm(Object var1, Method var2, Method var3) {
            this.methodHandle = var1;
            this.bindTo = var2;
            this.invokeWithArguments = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               Object var2 = this.methodHandle;
               ForJava8CapableVm var3 = (ForJava8CapableVm)var1;
               if (!var2.equals(var3.methodHandle)) {
                  return false;
               } else if (!this.bindTo.equals(var3.bindTo)) {
                  return false;
               } else {
                  return this.invokeWithArguments.equals(var3.invokeWithArguments);
               }
            }
         }

         public Object getClassLoadingLock(ByteArrayClassLoader var1, String var2) {
            try {
               Object var5 = this.invokeWithArguments.invoke(this.bindTo.invoke(this.methodHandle, var1), (Object)new Object[]{var2});
               return var5;
            } catch (IllegalAccessException var3) {
               throw new IllegalStateException(var3);
            } catch (InvocationTargetException var4) {
               throw new IllegalStateException(var4.getTargetException());
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.methodHandle.hashCode()) * 31 + this.bindTo.hashCode()) * 31 + this.invokeWithArguments.hashCode();
         }

         public SynchronizationStrategy initialize() {
            return this;
         }
      }

      public static enum ForLegacyVm implements SynchronizationStrategy, Initializable {
         private static final ForLegacyVm[] $VALUES;
         INSTANCE;

         static {
            ForLegacyVm var0 = new ForLegacyVm("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForLegacyVm[]{var0};
         }

         public Object getClassLoadingLock(ByteArrayClassLoader var1, String var2) {
            return var1;
         }

         public SynchronizationStrategy initialize() {
            return this;
         }
      }

      public interface Initializable {
         SynchronizationStrategy initialize();
      }
   }
}
