package net.bytebuddy.dynamic;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.lang.instrument.UnmodifiableClassException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.jar.JarFile;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.bytebuddy.agent.builder.AgentBuilder;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.JavaModule;
import net.bytebuddy.utility.StreamDrainer;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface ClassFileLocator extends Closeable {
   String CLASS_FILE_EXTENSION = ".class";

   Resolution locate(String var1) throws IOException;

   @HashCodeAndEqualsPlugin.Enhance
   public static class Compound implements ClassFileLocator, Closeable {
      private final List<ClassFileLocator> classFileLocators;

      public Compound(List<? extends ClassFileLocator> var1) {
         this.classFileLocators = new ArrayList();
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            ClassFileLocator var3 = (ClassFileLocator)var2.next();
            if (var3 instanceof Compound) {
               this.classFileLocators.addAll(((Compound)var3).classFileLocators);
            } else if (!(var3 instanceof NoOp)) {
               this.classFileLocators.add(var3);
            }
         }

      }

      public Compound(ClassFileLocator... var1) {
         this(Arrays.asList(var1));
      }

      public void close() throws IOException {
         Iterator var1 = this.classFileLocators.iterator();

         while(var1.hasNext()) {
            ((ClassFileLocator)var1.next()).close();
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
            return this.classFileLocators.equals(((Compound)var1).classFileLocators);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.classFileLocators.hashCode();
      }

      public Resolution locate(String var1) throws IOException {
         Iterator var3 = this.classFileLocators.iterator();

         Resolution var2;
         do {
            if (!var3.hasNext()) {
               return new Resolution.Illegal(var1);
            }

            var2 = ((ClassFileLocator)var3.next()).locate(var1);
         } while(!var2.isResolved());

         return var2;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Filtering implements ClassFileLocator {
      private final ClassFileLocator delegate;
      private final ElementMatcher<? super String> matcher;

      public Filtering(ElementMatcher<? super String> var1, ClassFileLocator var2) {
         this.matcher = var1;
         this.delegate = var2;
      }

      public void close() throws IOException {
         this.delegate.close();
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            ElementMatcher var2 = this.matcher;
            Filtering var3 = (Filtering)var1;
            if (!var2.equals(var3.matcher)) {
               return false;
            } else {
               return this.delegate.equals(var3.delegate);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.delegate.hashCode();
      }

      public Resolution locate(String var1) throws IOException {
         Object var2;
         if (this.matcher.matches(var1)) {
            var2 = this.delegate.locate(var1);
         } else {
            var2 = new Resolution.Illegal(var1);
         }

         return (Resolution)var2;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForClassLoader implements ClassFileLocator {
      private static final boolean ACCESS_CONTROLLER;
      private static final ClassLoader BOOT_LOADER_PROXY;
      private final ClassLoader classLoader;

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

         BOOT_LOADER_PROXY = (ClassLoader)doPrivileged(ClassFileLocator.ForClassLoader.BootLoaderProxyCreationAction.INSTANCE);
      }

      protected ForClassLoader(ClassLoader var1) {
         this.classLoader = var1;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      protected static Resolution locate(ClassLoader var0, String var1) throws IOException {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1.replace('.', '/'));
         var2.append(".class");
         InputStream var5 = var0.getResourceAsStream(var2.toString());
         if (var5 != null) {
            Resolution.Explicit var6;
            try {
               var6 = new Resolution.Explicit(StreamDrainer.DEFAULT.drain(var5));
            } finally {
               var5.close();
            }

            return var6;
         } else {
            return new Resolution.Illegal(var1);
         }
      }

      public static ClassFileLocator of(@MaybeNull ClassLoader var0) {
         ClassLoader var1 = var0;
         if (var0 == null) {
            var1 = BOOT_LOADER_PROXY;
         }

         return new ForClassLoader(var1);
      }

      public static ClassFileLocator ofBootLoader() {
         return new ForClassLoader(BOOT_LOADER_PROXY);
      }

      public static ClassFileLocator ofPlatformLoader() {
         return of(ClassLoader.getSystemClassLoader().getParent());
      }

      public static ClassFileLocator ofSystemLoader() {
         return new ForClassLoader(ClassLoader.getSystemClassLoader());
      }

      public static Map<Class<?>, byte[]> read(Collection<? extends Class<?>> var0) {
         HashMap var1 = new HashMap();
         Iterator var2 = var0.iterator();

         while(var2.hasNext()) {
            Class var3 = (Class)var2.next();
            var1.put(var3, read(var3));
         }

         return var1;
      }

      public static Map<Class<?>, byte[]> read(Class<?>... var0) {
         return read((Collection)Arrays.asList(var0));
      }

      public static byte[] read(Class<?> var0) {
         IOException var10000;
         label27: {
            boolean var10001;
            ClassLoader var2;
            try {
               var2 = var0.getClassLoader();
            } catch (IOException var5) {
               var10000 = var5;
               var10001 = false;
               break label27;
            }

            ClassLoader var1 = var2;
            if (var2 == null) {
               try {
                  var1 = BOOT_LOADER_PROXY;
               } catch (IOException var4) {
                  var10000 = var4;
                  var10001 = false;
                  break label27;
               }
            }

            try {
               byte[] var8 = locate(var1, TypeDescription.ForLoadedType.getName(var0)).resolve();
               return var8;
            } catch (IOException var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         IOException var7 = var10000;
         StringBuilder var6 = new StringBuilder();
         var6.append("Cannot read class file for ");
         var6.append(var0);
         throw new IllegalStateException(var6.toString(), var7);
      }

      public static Map<String, byte[]> readToNames(Collection<? extends Class<?>> var0) {
         HashMap var1 = new HashMap();
         Iterator var3 = var0.iterator();

         while(var3.hasNext()) {
            Class var2 = (Class)var3.next();
            var1.put(var2.getName(), read(var2));
         }

         return var1;
      }

      public static Map<String, byte[]> readToNames(Class<?>... var0) {
         return readToNames((Collection)Arrays.asList(var0));
      }

      public void close() {
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.classLoader.equals(((ForClassLoader)var1).classLoader);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.classLoader.hashCode();
      }

      public Resolution locate(String var1) throws IOException {
         return locate(this.classLoader, var1);
      }

      protected static enum BootLoaderProxyCreationAction implements PrivilegedAction<ClassLoader> {
         private static final BootLoaderProxyCreationAction[] $VALUES;
         INSTANCE;

         static {
            BootLoaderProxyCreationAction var0 = new BootLoaderProxyCreationAction("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new BootLoaderProxyCreationAction[]{var0};
         }

         public ClassLoader run() {
            ClassLoader var1 = ClassLoadingStrategy.BOOTSTRAP_LOADER;
            return new URLClassLoader(new URL[0], var1);
         }
      }

      public static class WeaklyReferenced extends WeakReference<ClassLoader> implements ClassFileLocator {
         private final int hashCode;

         protected WeaklyReferenced(ClassLoader var1) {
            super(var1);
            this.hashCode = System.identityHashCode(var1);
         }

         public static ClassFileLocator of(@MaybeNull ClassLoader var0) {
            Object var1;
            if (var0 != null && var0 != ClassLoader.getSystemClassLoader() && var0 != ClassLoader.getSystemClassLoader().getParent()) {
               var1 = new WeaklyReferenced(var0);
            } else {
               var1 = ClassFileLocator.ForClassLoader.of(var0);
            }

            return (ClassFileLocator)var1;
         }

         public void close() {
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (var1 != null && this.getClass() == var1.getClass()) {
               ClassLoader var3 = (ClassLoader)((WeaklyReferenced)var1).get();
               if (var3 == null || this.get() != var3) {
                  var2 = false;
               }

               return var2;
            } else {
               return false;
            }
         }

         public int hashCode() {
            return this.hashCode;
         }

         public Resolution locate(String var1) throws IOException {
            ClassLoader var2 = (ClassLoader)this.get();
            Object var3;
            if (var2 == null) {
               var3 = new Resolution.Illegal(var1);
            } else {
               var3 = ClassFileLocator.ForClassLoader.locate(var2, var1);
            }

            return (Resolution)var3;
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForFolder implements ClassFileLocator {
      private final File folder;

      public ForFolder(File var1) {
         this.folder = var1;
      }

      public void close() {
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.folder.equals(((ForFolder)var1).folder);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.folder.hashCode();
      }

      public Resolution locate(String var1) throws IOException {
         File var3 = this.folder;
         StringBuilder var2 = new StringBuilder();
         var2.append(var1.replace('.', File.separatorChar));
         var2.append(".class");
         File var7 = new File(var3, var2.toString());
         if (var7.exists()) {
            FileInputStream var6 = new FileInputStream(var7);

            Resolution.Explicit var8;
            try {
               var8 = new Resolution.Explicit(StreamDrainer.DEFAULT.drain(var6));
            } finally {
               var6.close();
            }

            return var8;
         } else {
            return new Resolution.Illegal(var1);
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForInstrumentation implements ClassFileLocator {
      private static final boolean ACCESS_CONTROLLER;
      private static final Dispatcher DISPATCHER;
      private final ClassLoadingDelegate classLoadingDelegate;
      private final Instrumentation instrumentation;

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

      public ForInstrumentation(Instrumentation var1, @MaybeNull ClassLoader var2) {
         this(var1, ClassFileLocator.ForInstrumentation.ClassLoadingDelegate.Default.of(var2));
      }

      public ForInstrumentation(Instrumentation var1, ClassLoadingDelegate var2) {
         if (DISPATCHER.isRetransformClassesSupported(var1)) {
            this.instrumentation = var1;
            this.classLoadingDelegate = var2;
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append(var1);
            var3.append(" does not support retransformation");
            throw new IllegalArgumentException(var3.toString());
         }
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static ClassFileLocator fromInstalledAgent(@MaybeNull ClassLoader var0) {
         return new ForInstrumentation(resolveByteBuddyAgentInstrumentation(), var0);
      }

      public static ClassFileLocator of(Instrumentation var0, Class<?> var1) {
         return new ForInstrumentation(var0, ClassFileLocator.ForInstrumentation.ClassLoadingDelegate.Explicit.of(var1));
      }

      private static Instrumentation resolveByteBuddyAgentInstrumentation() {
         RuntimeException var13;
         label36: {
            Exception var10000;
            label38: {
               JavaModule var0;
               JavaModule var1;
               Class var2;
               boolean var10001;
               try {
                  var2 = ClassLoader.getSystemClassLoader().loadClass("net.bytebuddy.agent.Installer");
                  var0 = JavaModule.ofType(AgentBuilder.class);
                  var1 = JavaModule.ofType(var2);
               } catch (RuntimeException var8) {
                  var13 = var8;
                  var10001 = false;
                  break label36;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label38;
               }

               if (var0 != null) {
                  try {
                     if (!var0.canRead(var1)) {
                        Class var3 = Class.forName("java.lang.Module");
                        var3.getMethod("addReads", var3).invoke(var0.unwrap(), var1.unwrap());
                     }
                  } catch (RuntimeException var6) {
                     var13 = var6;
                     var10001 = false;
                     break label36;
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label38;
                  }
               }

               try {
                  Instrumentation var12 = (Instrumentation)var2.getMethod("getInstrumentation").invoke((Object)null);
                  return var12;
               } catch (RuntimeException var4) {
                  var13 = var4;
                  var10001 = false;
                  break label36;
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
               }
            }

            Exception var10 = var10000;
            throw new IllegalStateException("The Byte Buddy agent is not installed or not accessible", var10);
         }

         RuntimeException var11 = var13;
         throw var11;
      }

      public void close() {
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
            ForInstrumentation var3 = (ForInstrumentation)var1;
            if (!var2.equals(var3.instrumentation)) {
               return false;
            } else {
               return this.classLoadingDelegate.equals(var3.classLoadingDelegate);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.instrumentation.hashCode()) * 31 + this.classLoadingDelegate.hashCode();
      }

      public Resolution locate(String var1) {
         RuntimeException var10000;
         label207: {
            Dispatcher var2;
            ExtractionClassFileTransformer var3;
            boolean var10001;
            try {
               var3 = new ExtractionClassFileTransformer(this.classLoadingDelegate.getClassLoader(), var1);
               var2 = DISPATCHER;
               var2.addTransformer(this.instrumentation, var3, true);
            } catch (RuntimeException var38) {
               var10000 = var38;
               var10001 = false;
               break label207;
            } catch (Exception var39) {
               var10001 = false;
               return new Resolution.Illegal(var1);
            }

            Object var42;
            label200: {
               Throwable var44;
               label191: {
                  byte[] var41;
                  try {
                     var2.retransformClasses(this.instrumentation, new Class[]{this.classLoadingDelegate.locate(var1)});
                     var41 = var3.getBinaryRepresentation();
                  } catch (Throwable var37) {
                     var44 = var37;
                     var10001 = false;
                     break label191;
                  }

                  if (var41 == null) {
                     label185:
                     try {
                        var42 = new Resolution.Illegal(var1);
                     } catch (Throwable var35) {
                        var44 = var35;
                        var10001 = false;
                        break label185;
                     }
                  } else {
                     label187:
                     try {
                        var42 = new Resolution.Explicit(var41);
                     } catch (Throwable var36) {
                        var44 = var36;
                        var10001 = false;
                        break label187;
                     }
                  }
                  break label200;
               }

               Throwable var43 = var44;

               try {
                  this.instrumentation.removeTransformer(var3);
                  throw var43;
               } catch (RuntimeException var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label207;
               } catch (Exception var32) {
                  var10001 = false;
                  return new Resolution.Illegal(var1);
               }
            }

            try {
               this.instrumentation.removeTransformer(var3);
               return (Resolution)var42;
            } catch (RuntimeException var33) {
               var10000 = var33;
               var10001 = false;
            } catch (Exception var34) {
               var10001 = false;
               return new Resolution.Illegal(var1);
            }
         }

         RuntimeException var40 = var10000;
         throw var40;
      }

      public interface ClassLoadingDelegate {
         @MaybeNull
         ClassLoader getClassLoader();

         Class<?> locate(String var1) throws ClassNotFoundException;

         @HashCodeAndEqualsPlugin.Enhance
         public static class Default implements ClassLoadingDelegate {
            private static final ClassLoader BOOT_LOADER_PROXY;
            protected final ClassLoader classLoader;

            static {
               BOOT_LOADER_PROXY = (ClassLoader)ClassFileLocator.ForInstrumentation.doPrivileged(ClassFileLocator.ForInstrumentation.ClassLoadingDelegate.Default.BootLoaderProxyCreationAction.INSTANCE);
            }

            protected Default(ClassLoader var1) {
               this.classLoader = var1;
            }

            public static ClassLoadingDelegate of(@MaybeNull ClassLoader var0) {
               Object var2;
               if (ClassFileLocator.ForInstrumentation.ClassLoadingDelegate.ForDelegatingClassLoader.isDelegating(var0)) {
                  var2 = new ForDelegatingClassLoader(var0);
               } else {
                  ClassLoader var1 = var0;
                  if (var0 == null) {
                     var1 = BOOT_LOADER_PROXY;
                  }

                  var2 = new Default(var1);
               }

               return (ClassLoadingDelegate)var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.classLoader.equals(((Default)var1).classLoader);
               }
            }

            @MaybeNull
            public ClassLoader getClassLoader() {
               ClassLoader var2 = this.classLoader;
               ClassLoader var1 = var2;
               if (var2 == BOOT_LOADER_PROXY) {
                  var1 = ClassLoadingStrategy.BOOTSTRAP_LOADER;
               }

               return var1;
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.classLoader.hashCode();
            }

            public Class<?> locate(String var1) throws ClassNotFoundException {
               return this.classLoader.loadClass(var1);
            }

            protected static enum BootLoaderProxyCreationAction implements PrivilegedAction<ClassLoader> {
               private static final BootLoaderProxyCreationAction[] $VALUES;
               INSTANCE;

               static {
                  BootLoaderProxyCreationAction var0 = new BootLoaderProxyCreationAction("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new BootLoaderProxyCreationAction[]{var0};
               }

               public ClassLoader run() {
                  ClassLoader var1 = ClassLoadingStrategy.BOOTSTRAP_LOADER;
                  return new URLClassLoader(new URL[0], var1);
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Explicit implements ClassLoadingDelegate {
            private final ClassLoadingDelegate fallbackDelegate;
            private final Map<String, Class<?>> types;

            public Explicit(@MaybeNull ClassLoader var1, Collection<? extends Class<?>> var2) {
               this(ClassFileLocator.ForInstrumentation.ClassLoadingDelegate.Default.of(var1), var2);
            }

            public Explicit(ClassLoadingDelegate var1, Collection<? extends Class<?>> var2) {
               this.fallbackDelegate = var1;
               this.types = new HashMap();
               Iterator var4 = var2.iterator();

               while(var4.hasNext()) {
                  Class var3 = (Class)var4.next();
                  this.types.put(TypeDescription.ForLoadedType.getName(var3), var3);
               }

            }

            public static ClassLoadingDelegate of(Class<?> var0) {
               return new Explicit(var0.getClassLoader(), Collections.singleton(var0));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  ClassLoadingDelegate var2 = this.fallbackDelegate;
                  Explicit var3 = (Explicit)var1;
                  if (!var2.equals(var3.fallbackDelegate)) {
                     return false;
                  } else {
                     return this.types.equals(var3.types);
                  }
               }
            }

            @MaybeNull
            public ClassLoader getClassLoader() {
               return this.fallbackDelegate.getClassLoader();
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.fallbackDelegate.hashCode()) * 31 + this.types.hashCode();
            }

            public Class<?> locate(String var1) throws ClassNotFoundException {
               Class var3 = (Class)this.types.get(var1);
               Class var2 = var3;
               if (var3 == null) {
                  var2 = this.fallbackDelegate.locate(var1);
               }

               return var2;
            }
         }

         public static class ForDelegatingClassLoader extends Default {
            private static final boolean ACCESS_CONTROLLER;
            private static final String DELEGATING_CLASS_LOADER_NAME = "sun.reflect.DelegatingClassLoader";
            private static final Dispatcher.Initializable DISPATCHER;
            private static final int ONLY = 0;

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

               DISPATCHER = (Dispatcher.Initializable)doPrivileged(ClassFileLocator.ForInstrumentation.ClassLoadingDelegate.ForDelegatingClassLoader.Dispatcher.CreationAction.INSTANCE);
            }

            protected ForDelegatingClassLoader(ClassLoader var1) {
               super(var1);
            }

            @AccessControllerPlugin.Enhance
            private static <T> T doPrivileged(PrivilegedAction<T> var0) {
               return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
            }

            protected static boolean isDelegating(@MaybeNull ClassLoader var0) {
               boolean var1;
               if (var0 != null && var0.getClass().getName().equals("sun.reflect.DelegatingClassLoader")) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public Class<?> locate(String var1) throws ClassNotFoundException {
               Vector var2;
               try {
                  var2 = DISPATCHER.initialize().extract(this.classLoader);
               } catch (RuntimeException var3) {
                  return super.locate(var1);
               }

               if (var2.size() != 1) {
                  return super.locate(var1);
               } else {
                  Class var5 = (Class)var2.get(0);
                  Class var4;
                  if (TypeDescription.ForLoadedType.getName(var5).equals(var1)) {
                     var4 = var5;
                  } else {
                     var4 = super.locate(var1);
                  }

                  return var4;
               }
            }

            protected interface Dispatcher {
               Vector<Class<?>> extract(ClassLoader var1);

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
                        Resolved var1 = new Resolved(ClassLoader.class.getDeclaredField("classes"));
                        return var1;
                     } catch (Exception var2) {
                        return new Unresolved(var2.getMessage());
                     }
                  }
               }

               public interface Initializable {
                  Dispatcher initialize();
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class Resolved implements Dispatcher, Initializable, PrivilegedAction<Dispatcher> {
                  private static final boolean ACCESS_CONTROLLER;
                  private final Field field;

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

                  }

                  public Resolved(Field var1) {
                     this.field = var1;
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
                        return this.field.equals(((Resolved)var1).field);
                     }
                  }

                  public Vector<Class<?>> extract(ClassLoader var1) {
                     try {
                        Vector var3 = (Vector)this.field.get(var1);
                        return var3;
                     } catch (IllegalAccessException var2) {
                        throw new IllegalStateException("Cannot access field", var2);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.field.hashCode();
                  }

                  public Dispatcher initialize() {
                     return (Dispatcher)doPrivileged(this);
                  }

                  public Dispatcher run() {
                     this.field.setAccessible(true);
                     return this;
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               public static class Unresolved implements Initializable {
                  private final String message;

                  public Unresolved(String var1) {
                     this.message = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.message.equals(((Unresolved)var1).message);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.message.hashCode();
                  }

                  public Dispatcher initialize() {
                     StringBuilder var1 = new StringBuilder();
                     var1.append("Could not locate classes vector: ");
                     var1.append(this.message);
                     throw new UnsupportedOperationException(var1.toString());
                  }
               }
            }
         }
      }

      @JavaDispatcher.Proxied("java.lang.instrument.Instrumentation")
      protected interface Dispatcher {
         @JavaDispatcher.Proxied("addTransformer")
         void addTransformer(Instrumentation var1, ClassFileTransformer var2, boolean var3);

         @JavaDispatcher.Proxied("isRetransformClassesSupported")
         boolean isRetransformClassesSupported(Instrumentation var1);

         @JavaDispatcher.Proxied("retransformClasses")
         void retransformClasses(Instrumentation var1, Class<?>[] var2) throws UnmodifiableClassException;
      }

      protected static class ExtractionClassFileTransformer implements ClassFileTransformer {
         @AlwaysNull
         private static final byte[] DO_NOT_TRANSFORM;
         @MaybeNull
         private volatile byte[] binaryRepresentation;
         @MaybeNull
         private final ClassLoader classLoader;
         private final String typeName;

         protected ExtractionClassFileTransformer(@MaybeNull ClassLoader var1, String var2) {
            this.classLoader = var1;
            this.typeName = var2;
         }

         @MaybeNull
         protected byte[] getBinaryRepresentation() {
            return this.binaryRepresentation;
         }

         @MaybeNull
         public byte[] transform(@MaybeNull ClassLoader var1, @MaybeNull String var2, @MaybeNull Class<?> var3, ProtectionDomain var4, byte[] var5) {
            if (var2 != null && ElementMatchers.isChildOf(this.classLoader).matches(var1) && this.typeName.equals(var2.replace('/', '.'))) {
               this.binaryRepresentation = (byte[])var5.clone();
            }

            return DO_NOT_TRANSFORM;
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForJarFile implements ClassFileLocator {
      private static final List<String> RUNTIME_LOCATIONS = Arrays.asList("lib/rt.jar", "../lib/rt.jar", "../Classes/classes.jar");
      private final JarFile jarFile;

      public ForJarFile(JarFile var1) {
         this.jarFile = var1;
      }

      public static ClassFileLocator of(File var0) throws IOException {
         return new ForJarFile(new JarFile(var0));
      }

      public static ClassFileLocator ofClassPath() throws IOException {
         return ofClassPath(System.getProperty("java.class.path"));
      }

      public static ClassFileLocator ofClassPath(String var0) throws IOException {
         ArrayList var3 = new ArrayList();
         String[] var4 = Pattern.compile(System.getProperty("path.separator"), 16).split(var0);
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            File var5 = new File(var4[var1]);
            if (var5.isDirectory()) {
               var3.add(new ForFolder(var5));
            } else if (var5.isFile()) {
               var3.add(of(var5));
            }
         }

         return new Compound(var3);
      }

      public static ClassFileLocator ofRuntimeJar() throws IOException {
         String var1 = System.getProperty("java.home").replace('\\', '/');
         Iterator var2 = RUNTIME_LOCATIONS.iterator();

         File var0;
         do {
            if (!var2.hasNext()) {
               var0 = null;
               break;
            }

            var0 = new File(var1, (String)var2.next());
         } while(!var0.isFile());

         if (var0 != null) {
            return of(var0);
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Runtime jar does not exist in ");
            var3.append(var1);
            var3.append(" for any of ");
            var3.append(RUNTIME_LOCATIONS);
            throw new IllegalStateException(var3.toString());
         }
      }

      public void close() throws IOException {
         this.jarFile.close();
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.jarFile.equals(((ForJarFile)var1).jarFile);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.jarFile.hashCode();
      }

      public Resolution locate(String var1) throws IOException {
         JarFile var2 = this.jarFile;
         StringBuilder var3 = new StringBuilder();
         var3.append(var1.replace('.', '/'));
         var3.append(".class");
         ZipEntry var7 = var2.getEntry(var3.toString());
         if (var7 == null) {
            return new Resolution.Illegal(var1);
         } else {
            InputStream var6 = this.jarFile.getInputStream(var7);

            Resolution.Explicit var8;
            try {
               var8 = new Resolution.Explicit(StreamDrainer.DEFAULT.drain(var6));
            } finally {
               var6.close();
            }

            return var8;
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForModule implements ClassFileLocator {
      private static final Object[] NO_ARGUMENT = new Object[0];
      private final JavaModule module;

      protected ForModule(JavaModule var1) {
         this.module = var1;
      }

      protected static Resolution locate(JavaModule var0, String var1) throws IOException {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1.replace('.', '/'));
         var2.append(".class");
         InputStream var5 = var0.getResourceAsStream(var2.toString());
         if (var5 != null) {
            Resolution.Explicit var6;
            try {
               var6 = new Resolution.Explicit(StreamDrainer.DEFAULT.drain(var5));
            } finally {
               var5.close();
            }

            return var6;
         } else {
            return new Resolution.Illegal(var1);
         }
      }

      public static ClassFileLocator of(JavaModule var0) {
         Object var1;
         if (var0.isNamed()) {
            var1 = new ForModule(var0);
         } else {
            var1 = ClassFileLocator.ForClassLoader.of(var0.getClassLoader());
         }

         return (ClassFileLocator)var1;
      }

      public static ClassFileLocator ofBootLayer() {
         // $FF: Couldn't be decompiled
      }

      public void close() {
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.module.equals(((ForModule)var1).module);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.module.hashCode();
      }

      public Resolution locate(String var1) throws IOException {
         return locate(this.module, var1);
      }

      public static class WeaklyReferenced extends WeakReference<Object> implements ClassFileLocator {
         private final int hashCode;

         protected WeaklyReferenced(Object var1) {
            super(var1);
            this.hashCode = System.identityHashCode(var1);
         }

         public static ClassFileLocator of(JavaModule var0) {
            if (!var0.isNamed()) {
               return ClassFileLocator.ForClassLoader.WeaklyReferenced.of(var0.getClassLoader());
            } else {
               Object var1;
               if (var0.getClassLoader() != null && var0.getClassLoader() != ClassLoader.getSystemClassLoader() && var0.getClassLoader() != ClassLoader.getSystemClassLoader().getParent()) {
                  var1 = new WeaklyReferenced(var0.unwrap());
               } else {
                  var1 = new ForModule(var0);
               }

               return (ClassFileLocator)var1;
            }
         }

         public void close() {
         }

         public boolean equals(@MaybeNull Object var1) {
            boolean var2 = true;
            if (this == var1) {
               return true;
            } else if (var1 != null && this.getClass() == var1.getClass()) {
               var1 = ((WeaklyReferenced)var1).get();
               if (var1 == null || this.get() != var1) {
                  var2 = false;
               }

               return var2;
            } else {
               return false;
            }
         }

         public int hashCode() {
            return this.hashCode;
         }

         public Resolution locate(String var1) throws IOException {
            Object var2 = this.get();
            Object var3;
            if (var2 == null) {
               var3 = new Resolution.Illegal(var1);
            } else {
               var3 = ClassFileLocator.ForModule.locate(JavaModule.of(var2), var1);
            }

            return (Resolution)var3;
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForModuleFile implements ClassFileLocator {
      private static final List<String> BOOT_LOCATIONS = Arrays.asList("jmods", "../jmods", "modules");
      private static final String JMOD_FILE_EXTENSION = ".jmod";
      private final ZipFile zipFile;

      public ForModuleFile(ZipFile var1) {
         this.zipFile = var1;
      }

      public static ClassFileLocator of(File var0) throws IOException {
         return new ForModuleFile(new ZipFile(var0));
      }

      public static ClassFileLocator ofBootPath() throws IOException {
         String var1 = System.getProperty("java.home").replace('\\', '/');
         Iterator var2 = BOOT_LOCATIONS.iterator();

         File var0;
         do {
            if (!var2.hasNext()) {
               var0 = null;
               break;
            }

            var0 = new File(var1, (String)var2.next());
         } while(!var0.isDirectory());

         if (var0 != null) {
            return ofBootPath(var0);
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append("Boot modules do not exist in ");
            var3.append(var1);
            var3.append(" for any of ");
            var3.append(BOOT_LOCATIONS);
            throw new IllegalStateException(var3.toString());
         }
      }

      public static ClassFileLocator ofBootPath(File var0) throws IOException {
         File[] var5 = var0.listFiles();
         if (var5 == null) {
            return ClassFileLocator.NoOp.INSTANCE;
         } else {
            ArrayList var3 = new ArrayList(var5.length);
            int var2 = var5.length;

            for(int var1 = 0; var1 < var2; ++var1) {
               File var4 = var5[var1];
               if (var4.isFile()) {
                  var3.add(of(var4));
               } else if (var4.isDirectory()) {
                  var3.add(new ForFolder(var4));
               }
            }

            return new Compound(var3);
         }
      }

      public static ClassFileLocator ofModulePath() throws IOException {
         String var0 = System.getProperty("jdk.module.path");
         Object var1;
         if (var0 == null) {
            var1 = ClassFileLocator.NoOp.INSTANCE;
         } else {
            var1 = ofModulePath(var0);
         }

         return (ClassFileLocator)var1;
      }

      public static ClassFileLocator ofModulePath(String var0) throws IOException {
         return ofModulePath(var0, System.getProperty("user.dir"));
      }

      public static ClassFileLocator ofModulePath(String var0, String var1) throws IOException {
         ArrayList var6 = new ArrayList();
         String[] var7 = Pattern.compile(System.getProperty("path.separator"), 16).split(var0);
         int var4 = var7.length;

         for(int var2 = 0; var2 < var4; ++var2) {
            File var9 = new File(var1, var7[var2]);
            ClassFileLocator var10;
            if (var9.isDirectory()) {
               File[] var8 = var9.listFiles();
               if (var8 != null) {
                  int var5 = var8.length;

                  for(int var3 = 0; var3 < var5; ++var3) {
                     var9 = var8[var3];
                     if (var9.isDirectory()) {
                        var6.add(new ForFolder(var9));
                     } else if (var9.isFile()) {
                        if (var9.getName().endsWith(".jmod")) {
                           var10 = of(var9);
                        } else {
                           var10 = ClassFileLocator.ForJarFile.of(var9);
                        }

                        var6.add(var10);
                     }
                  }
               }
            } else if (var9.isFile()) {
               if (var9.getName().endsWith(".jmod")) {
                  var10 = of(var9);
               } else {
                  var10 = ClassFileLocator.ForJarFile.of(var9);
               }

               var6.add(var10);
            }
         }

         return new Compound(var6);
      }

      public void close() throws IOException {
         this.zipFile.close();
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.zipFile.equals(((ForModuleFile)var1).zipFile);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.zipFile.hashCode();
      }

      public Resolution locate(String var1) throws IOException {
         ZipFile var2 = this.zipFile;
         StringBuilder var3 = new StringBuilder();
         var3.append("classes/");
         var3.append(var1.replace('.', '/'));
         var3.append(".class");
         ZipEntry var7 = var2.getEntry(var3.toString());
         if (var7 == null) {
            return new Resolution.Illegal(var1);
         } else {
            InputStream var6 = this.zipFile.getInputStream(var7);

            Resolution.Explicit var8;
            try {
               var8 = new Resolution.Explicit(StreamDrainer.DEFAULT.drain(var6));
            } finally {
               var6.close();
            }

            return var8;
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForUrl implements ClassFileLocator {
      private static final boolean ACCESS_CONTROLLER;
      private final ClassLoader classLoader;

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

      }

      public ForUrl(Collection<? extends URL> var1) {
         this((URL[])var1.toArray(new URL[0]));
      }

      public ForUrl(URL... var1) {
         this.classLoader = (ClassLoader)doPrivileged(new ClassLoaderCreationAction(var1));
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public void close() throws IOException {
         ClassLoader var1 = this.classLoader;
         if (var1 instanceof Closeable) {
            ((Closeable)var1).close();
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
            return this.classLoader.equals(((ForUrl)var1).classLoader);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.classLoader.hashCode();
      }

      public Resolution locate(String var1) throws IOException {
         return ClassFileLocator.ForClassLoader.locate(this.classLoader, var1);
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class ClassLoaderCreationAction implements PrivilegedAction<ClassLoader> {
         private final URL[] url;

         protected ClassLoaderCreationAction(URL[] var1) {
            this.url = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return Arrays.equals(this.url, ((ClassLoaderCreationAction)var1).url);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + Arrays.hashCode(this.url);
         }

         public ClassLoader run() {
            return new URLClassLoader(this.url, ClassLoadingStrategy.BOOTSTRAP_LOADER);
         }
      }
   }

   public static enum NoOp implements ClassFileLocator {
      private static final NoOp[] $VALUES;
      INSTANCE;

      static {
         NoOp var0 = new NoOp("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new NoOp[]{var0};
      }

      public void close() {
      }

      public Resolution locate(String var1) {
         return new Resolution.Illegal(var1);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class PackageDiscriminating implements ClassFileLocator {
      private final Map<String, ClassFileLocator> classFileLocators;

      public PackageDiscriminating(Map<String, ClassFileLocator> var1) {
         this.classFileLocators = var1;
      }

      public void close() throws IOException {
         Iterator var1 = this.classFileLocators.values().iterator();

         while(var1.hasNext()) {
            ((ClassFileLocator)var1.next()).close();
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
            return this.classFileLocators.equals(((PackageDiscriminating)var1).classFileLocators);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.classFileLocators.hashCode();
      }

      public Resolution locate(String var1) throws IOException {
         int var2 = var1.lastIndexOf(46);
         Map var4 = this.classFileLocators;
         String var3;
         if (var2 == -1) {
            var3 = "";
         } else {
            var3 = var1.substring(0, var2);
         }

         ClassFileLocator var6 = (ClassFileLocator)var4.get(var3);
         Object var5;
         if (var6 == null) {
            var5 = new Resolution.Illegal(var1);
         } else {
            var5 = var6.locate(var1);
         }

         return (Resolution)var5;
      }
   }

   public interface Resolution {
      boolean isResolved();

      byte[] resolve();

      @HashCodeAndEqualsPlugin.Enhance
      public static class Explicit implements Resolution {
         private final byte[] binaryRepresentation;

         public Explicit(byte[] var1) {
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
               return Arrays.equals(this.binaryRepresentation, ((Explicit)var1).binaryRepresentation);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + Arrays.hashCode(this.binaryRepresentation);
         }

         public boolean isResolved() {
            return true;
         }

         public byte[] resolve() {
            return this.binaryRepresentation;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Illegal implements Resolution {
         private final String typeName;

         public Illegal(String var1) {
            this.typeName = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.typeName.equals(((Illegal)var1).typeName);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.typeName.hashCode();
         }

         public boolean isResolved() {
            return false;
         }

         public byte[] resolve() {
            StringBuilder var1 = new StringBuilder();
            var1.append("Could not locate class file for ");
            var1.append(this.typeName);
            throw new IllegalStateException(var1.toString());
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Simple implements ClassFileLocator {
      private final Map<String, byte[]> classFiles;

      public Simple(Map<String, byte[]> var1) {
         this.classFiles = var1;
      }

      public static ClassFileLocator of(String var0, byte[] var1) {
         return new Simple(Collections.singletonMap(var0, var1));
      }

      public static ClassFileLocator of(Map<TypeDescription, byte[]> var0) {
         HashMap var1 = new HashMap();
         Iterator var3 = var0.entrySet().iterator();

         while(var3.hasNext()) {
            Map.Entry var2 = (Map.Entry)var3.next();
            var1.put(((TypeDescription)var2.getKey()).getName(), var2.getValue());
         }

         return new Simple(var1);
      }

      public static ClassFileLocator of(DynamicType var0) {
         return of(var0.getAllTypes());
      }

      public static ClassFileLocator ofResources(Map<String, byte[]> var0) {
         HashMap var1 = new HashMap();
         Iterator var2 = var0.entrySet().iterator();

         while(var2.hasNext()) {
            Map.Entry var3 = (Map.Entry)var2.next();
            if (((String)var3.getKey()).endsWith(".class")) {
               var1.put(((String)var3.getKey()).substring(0, ((String)var3.getKey()).length() - 6).replace('/', '.'), var3.getValue());
            }
         }

         return new Simple(var1);
      }

      public void close() {
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.classFiles.equals(((Simple)var1).classFiles);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.classFiles.hashCode();
      }

      public Resolution locate(String var1) {
         byte[] var2 = (byte[])this.classFiles.get(var1);
         Object var3;
         if (var2 == null) {
            var3 = new Resolution.Illegal(var1);
         } else {
            var3 = new Resolution.Explicit(var2);
         }

         return (Resolution)var3;
      }
   }
}
