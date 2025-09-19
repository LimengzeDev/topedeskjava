package net.bytebuddy.dynamic.loading;

import com.sun.jna.FunctionMapper;
import com.sun.jna.JNIEnv;
import com.sun.jna.LastErrorException;
import com.sun.jna.Library;
import com.sun.jna.Native;
import com.sun.jna.NativeLibrary;
import com.sun.jna.Platform;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.instrument.Instrumentation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ReflectPermission;
import java.lang.reflect.Type;
import java.net.URL;
import java.security.AccessController;
import java.security.Permission;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import java.util.jar.JarOutputStream;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.asm.MemberRemoval;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.type.PackageDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import net.bytebuddy.implementation.FixedValue;
import net.bytebuddy.implementation.MethodCall;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.GraalImageCode;
import net.bytebuddy.utility.JavaModule;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.nullability.UnknownNull;
import net.bytebuddy.utility.privilege.GetMethodAction;

public interface ClassInjector {
   boolean ALLOW_EXISTING_TYPES = false;
   Permission SUPPRESS_ACCESS_CHECKS = new ReflectPermission("suppressAccessChecks");

   Map<TypeDescription, Class<?>> inject(Map<? extends TypeDescription, byte[]> var1);

   Map<String, Class<?>> injectRaw(Map<? extends String, byte[]> var1);

   boolean isAlive();

   public abstract static class AbstractBase implements ClassInjector {
      public Map<TypeDescription, Class<?>> inject(Map<? extends TypeDescription, byte[]> var1) {
         LinkedHashMap var3 = new LinkedHashMap();
         Iterator var4 = var1.entrySet().iterator();

         while(var4.hasNext()) {
            Map.Entry var2 = (Map.Entry)var4.next();
            var3.put(((TypeDescription)var2.getKey()).getName(), var2.getValue());
         }

         Map var6 = this.injectRaw(var3);
         var3 = new LinkedHashMap();
         var4 = var1.keySet().iterator();

         while(var4.hasNext()) {
            TypeDescription var5 = (TypeDescription)var4.next();
            var3.put(var5, var6.get(var5.getName()));
         }

         return var3;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class UsingInstrumentation extends AbstractBase {
      private static final boolean ACCESS_CONTROLLER;
      private static final String CLASS_FILE_EXTENSION = ".class";
      private static final Dispatcher DISPATCHER;
      private static final String JAR = "jar";
      private final File folder;
      private final Instrumentation instrumentation;
      private final RandomString randomString;
      private final Target target;

      static {
         boolean var0 = false;

         label16: {
            try {
               Class.forName("java.security.AccessController", false, (ClassLoader)null);
               ACCESS_CONTROLLER = Boolean.parseBoolean(java.lang.System.getProperty("net.bytebuddy.securitymanager", "true"));
               break label16;
            } catch (ClassNotFoundException var2) {
            } catch (SecurityException var3) {
               var0 = true;
            }

            ACCESS_CONTROLLER = var0;
         }

         DISPATCHER = (Dispatcher)doPrivileged(JavaDispatcher.of(Dispatcher.class));
      }

      protected UsingInstrumentation(File var1, Target var2, Instrumentation var3, RandomString var4) {
         this.folder = var1;
         this.target = var2;
         this.instrumentation = var3;
         this.randomString = var4;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static boolean isAvailable() {
         return ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isAtLeast(ClassFileVersion.JAVA_V6);
      }

      public static ClassInjector of(File var0, Target var1, Instrumentation var2) {
         return new UsingInstrumentation(var0, var1, var2, new RandomString());
      }

      public static void redefineModule(Instrumentation var0, JavaModule var1, Set<JavaModule> var2, Map<String, Set<JavaModule>> var3, Map<String, Set<JavaModule>> var4, Set<Class<?>> var5, Map<Class<?>, List<Class<?>>> var6) {
         if (!DISPATCHER.isModifiableModule(var0, var1.unwrap())) {
            StringBuilder var11 = new StringBuilder();
            var11.append("Cannot modify module: ");
            var11.append(var1);
            throw new IllegalArgumentException(var11.toString());
         } else {
            HashSet var7 = new HashSet();
            Iterator var12 = var2.iterator();

            while(var12.hasNext()) {
               var7.add(((JavaModule)var12.next()).unwrap());
            }

            HashMap var13 = new HashMap();
            Iterator var9 = var3.entrySet().iterator();

            while(var9.hasNext()) {
               Map.Entry var8 = (Map.Entry)var9.next();
               HashSet var10 = new HashSet();
               Iterator var14 = ((Set)var8.getValue()).iterator();

               while(var14.hasNext()) {
                  var10.add(((JavaModule)var14.next()).unwrap());
               }

               var13.put(var8.getKey(), var10);
            }

            HashMap var15 = new HashMap();
            var9 = var4.entrySet().iterator();

            while(var9.hasNext()) {
               Map.Entry var18 = (Map.Entry)var9.next();
               HashSet var17 = new HashSet();
               Iterator var16 = ((Set)var18.getValue()).iterator();

               while(var16.hasNext()) {
                  var17.add(((JavaModule)var16.next()).unwrap());
               }

               var15.put(var18.getKey(), var17);
            }

            DISPATCHER.redefineModule(var0, var1.unwrap(), var7, var13, var15, var5, var6);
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
            Target var2 = this.target;
            UsingInstrumentation var3 = (UsingInstrumentation)var1;
            if (!var2.equals(var3.target)) {
               return false;
            } else if (!this.instrumentation.equals(var3.instrumentation)) {
               return false;
            } else if (!this.folder.equals(var3.folder)) {
               return false;
            } else {
               return this.randomString.equals(var3.randomString);
            }
         }
      }

      public int hashCode() {
         return (((this.getClass().hashCode() * 31 + this.instrumentation.hashCode()) * 31 + this.target.hashCode()) * 31 + this.folder.hashCode()) * 31 + this.randomString.hashCode();
      }

      public Map<String, Class<?>> injectRaw(Map<? extends String, byte[]> var1) {
         File var3 = this.folder;
         StringBuilder var4 = new StringBuilder();
         var4.append("jar");
         var4.append(this.randomString.nextString());
         var4.append(".");
         var4.append("jar");
         var3 = new File(var3, var4.toString());

         IOException var203;
         label1176: {
            ClassNotFoundException var10000;
            label1175: {
               boolean var2;
               boolean var10001;
               try {
                  var2 = var3.createNewFile();
               } catch (IOException var191) {
                  var203 = var191;
                  var10001 = false;
                  break label1176;
               } catch (ClassNotFoundException var192) {
                  var10000 = var192;
                  var10001 = false;
                  break label1175;
               }

               if (var2) {
                  label1169: {
                     HashMap var200;
                     label1180: {
                        Throwable var193;
                        Throwable var204;
                        label1181: {
                           JarOutputStream var198;
                           try {
                              FileOutputStream var5 = new FileOutputStream(var3);
                              var198 = new JarOutputStream(var5);
                           } catch (Throwable var188) {
                              var204 = var188;
                              var10001 = false;
                              break label1181;
                           }

                           Iterator var202;
                           label1182: {
                              label1162: {
                                 try {
                                    var202 = var1.entrySet().iterator();
                                 } catch (Throwable var187) {
                                    var204 = var187;
                                    var10001 = false;
                                    break label1162;
                                 }

                                 while(true) {
                                    try {
                                       if (!var202.hasNext()) {
                                          break label1182;
                                       }

                                       Map.Entry var6 = (Map.Entry)var202.next();
                                       StringBuilder var7 = new StringBuilder();
                                       var7.append(((String)var6.getKey()).replace('.', '/'));
                                       var7.append(".class");
                                       JarEntry var8 = new JarEntry(var7.toString());
                                       var198.putNextEntry(var8);
                                       var198.write((byte[])var6.getValue());
                                    } catch (Throwable var186) {
                                       var204 = var186;
                                       var10001 = false;
                                       break;
                                    }
                                 }
                              }

                              var193 = var204;

                              try {
                                 var198.close();
                                 throw var193;
                              } catch (Throwable var176) {
                                 var204 = var176;
                                 var10001 = false;
                                 break label1181;
                              }
                           }

                           JarFile var199;
                           try {
                              var198.close();
                              var199 = new JarFile(var3, false);
                           } catch (Throwable var185) {
                              var204 = var185;
                              var10001 = false;
                              break label1181;
                           }

                           try {
                              this.target.inject(this.instrumentation, var199);
                           } finally {
                              try {
                                 var199.close();
                              } catch (Throwable var175) {
                                 var204 = var175;
                                 var10001 = false;
                                 break label1181;
                              }
                           }

                           var200 = new HashMap();
                           var202 = var1.keySet().iterator();

                           while(true) {
                              try {
                                 if (!var202.hasNext()) {
                                    break label1180;
                                 }

                                 String var194 = (String)var202.next();
                                 var200.put(var194, Class.forName(var194, false, this.target.getClassLoader()));
                              } catch (Throwable var183) {
                                 var204 = var183;
                                 var10001 = false;
                                 break;
                              }
                           }
                        }

                        var193 = var204;

                        try {
                           if (!var3.delete()) {
                              var3.deleteOnExit();
                           }
                        } catch (IOException var179) {
                           var203 = var179;
                           var10001 = false;
                           break label1176;
                        } catch (ClassNotFoundException var180) {
                           var10000 = var180;
                           var10001 = false;
                           break label1169;
                        }

                        try {
                           throw var193;
                        } catch (IOException var177) {
                           var203 = var177;
                           var10001 = false;
                           break label1176;
                        } catch (ClassNotFoundException var178) {
                           var10000 = var178;
                           var10001 = false;
                           break label1169;
                        }
                     }

                     try {
                        if (!var3.delete()) {
                           var3.deleteOnExit();
                        }

                        return var200;
                     } catch (IOException var181) {
                        var203 = var181;
                        var10001 = false;
                        break label1176;
                     } catch (ClassNotFoundException var182) {
                        var10000 = var182;
                        var10001 = false;
                     }
                  }
               } else {
                  try {
                     StringBuilder var197 = new StringBuilder();
                     var197.append("Cannot create file ");
                     var197.append(var3);
                     IllegalStateException var201 = new IllegalStateException(var197.toString());
                     throw var201;
                  } catch (IOException var189) {
                     var203 = var189;
                     var10001 = false;
                     break label1176;
                  } catch (ClassNotFoundException var190) {
                     var10000 = var190;
                     var10001 = false;
                  }
               }
            }

            ClassNotFoundException var195 = var10000;
            throw new IllegalStateException("Cannot load injected class", var195);
         }

         IOException var196 = var203;
         throw new IllegalStateException("Cannot write jar file to disk", var196);
      }

      public boolean isAlive() {
         return isAvailable();
      }

      @JavaDispatcher.Proxied("java.lang.instrument.Instrumentation")
      protected interface Dispatcher {
         @JavaDispatcher.Proxied("appendToBootstrapClassLoaderSearch")
         void appendToBootstrapClassLoaderSearch(Instrumentation var1, JarFile var2);

         @JavaDispatcher.Proxied("appendToSystemClassLoaderSearch")
         void appendToSystemClassLoaderSearch(Instrumentation var1, JarFile var2);

         @JavaDispatcher.Proxied("isModifiableModule")
         boolean isModifiableModule(Instrumentation var1, @JavaDispatcher.Proxied("java.lang.Module") Object var2);

         @JavaDispatcher.Proxied("redefineModule")
         void redefineModule(Instrumentation var1, @JavaDispatcher.Proxied("java.lang.Module") Object var2, Set<?> var3, Map<String, Set<?>> var4, Map<String, Set<?>> var5, Set<Class<?>> var6, Map<Class<?>, List<Class<?>>> var7);
      }

      public static enum Target {
         private static final Target[] $VALUES;
         BOOTSTRAP,
         SYSTEM;

         @MaybeNull
         private final ClassLoader classLoader;

         static {
            Target var0 = new Target("BOOTSTRAP", 0, (ClassLoader)null) {
               protected void inject(Instrumentation var1, JarFile var2) {
                  ClassInjector.UsingInstrumentation.DISPATCHER.appendToBootstrapClassLoaderSearch(var1, var2);
               }
            };
            BOOTSTRAP = var0;
            Target var1 = new Target("SYSTEM", 1, ClassLoader.getSystemClassLoader()) {
               protected void inject(Instrumentation var1, JarFile var2) {
                  ClassInjector.UsingInstrumentation.DISPATCHER.appendToSystemClassLoaderSearch(var1, var2);
               }
            };
            SYSTEM = var1;
            $VALUES = new Target[]{var0, var1};
         }

         private Target(@MaybeNull ClassLoader var3) {
            this.classLoader = var3;
         }

         // $FF: synthetic method
         Target(ClassLoader var3, Object var4) {
            this(var3);
         }

         @MaybeNull
         protected ClassLoader getClassLoader() {
            return this.classLoader;
         }

         protected abstract void inject(Instrumentation var1, JarFile var2);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class UsingJna extends AbstractBase {
      private static final boolean ACCESS_CONTROLLER;
      private static final Object BOOTSTRAP_LOADER_LOCK;
      private static final Dispatcher DISPATCHER;
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final ClassLoader classLoader;
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final ProtectionDomain protectionDomain;

      static {
         boolean var0 = false;

         label16: {
            try {
               Class.forName("java.security.AccessController", false, (ClassLoader)null);
               ACCESS_CONTROLLER = Boolean.parseBoolean(java.lang.System.getProperty("net.bytebuddy.securitymanager", "true"));
               break label16;
            } catch (ClassNotFoundException var2) {
            } catch (SecurityException var3) {
               var0 = true;
            }

            ACCESS_CONTROLLER = var0;
         }

         DISPATCHER = (Dispatcher)doPrivileged(ClassInjector.UsingJna.Dispatcher.CreationAction.INSTANCE);
         BOOTSTRAP_LOADER_LOCK = new Object();
      }

      public UsingJna(@MaybeNull ClassLoader var1) {
         this(var1, ClassLoadingStrategy.NO_PROTECTION_DOMAIN);
      }

      public UsingJna(@MaybeNull ClassLoader var1, @MaybeNull ProtectionDomain var2) {
         this.classLoader = var1;
         this.protectionDomain = var2;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static boolean isAvailable() {
         return DISPATCHER.isAvailable();
      }

      public static ClassInjector ofBootLoader() {
         return new UsingJna(ClassLoadingStrategy.BOOTSTRAP_LOADER);
      }

      public static ClassInjector ofPlatformLoader() {
         return new UsingJna(ClassLoader.getSystemClassLoader().getParent());
      }

      public static ClassInjector ofSystemLoader() {
         return new UsingJna(ClassLoader.getSystemClassLoader());
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            UsingJna var4;
            label40: {
               ClassLoader var2 = this.classLoader;
               var4 = (UsingJna)var1;
               ClassLoader var3 = var4.classLoader;
               if (var3 != null) {
                  if (var2 != null) {
                     if (!var2.equals(var3)) {
                        return false;
                     }
                     break label40;
                  }
               } else if (var2 == null) {
                  break label40;
               }

               return false;
            }

            ProtectionDomain var6 = this.protectionDomain;
            ProtectionDomain var5 = var4.protectionDomain;
            if (var5 != null) {
               if (var6 == null) {
                  return false;
               }

               if (!var6.equals(var5)) {
                  return false;
               }
            } else if (var6 != null) {
               return false;
            }

            return true;
         }
      }

      public int hashCode() {
         int var2 = this.getClass().hashCode() * 31;
         ClassLoader var3 = this.classLoader;
         int var1 = var2;
         if (var3 != null) {
            var1 = var2 + var3.hashCode();
         }

         var2 = var1 * 31;
         ProtectionDomain var4 = this.protectionDomain;
         var1 = var2;
         if (var4 != null) {
            var1 = var2 + var4.hashCode();
         }

         return var1;
      }

      public Map<String, Class<?>> injectRaw(Map<? extends String, byte[]> param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean isAlive() {
         return DISPATCHER.isAvailable();
      }

      protected interface Dispatcher {
         Class<?> defineClass(@MaybeNull ClassLoader var1, String var2, byte[] var3, @MaybeNull ProtectionDomain var4);

         boolean isAvailable();

         public static enum CreationAction implements PrivilegedAction<Dispatcher> {
            private static final CreationAction[] $VALUES;
            INSTANCE;

            static {
               CreationAction var0 = new CreationAction("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new CreationAction[]{var0};
            }

            public Dispatcher run() {
               if (java.lang.System.getProperty("java.vm.name", "").toUpperCase(Locale.US).contains("J9")) {
                  return new Unavailable("J9 does not support JNA-based class definition");
               } else {
                  try {
                     HashMap var1 = new HashMap();
                     var1.put("allow-objects", Boolean.TRUE);
                     if (Platform.isWindows() && !Platform.is64Bit()) {
                        var1.put("function-mapper", ClassInjector.UsingJna.Dispatcher.Windows32BitFunctionMapper.INSTANCE);
                     }

                     Enabled var4 = new Enabled((Jvm)Native.loadLibrary("jvm", Jvm.class, var1));
                     return var4;
                  } catch (Throwable var3) {
                     return new Unavailable(var3.getMessage());
                  }
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Enabled implements Dispatcher {
            private final Jvm jvm;

            protected Enabled(Jvm var1) {
               this.jvm = var1;
            }

            public Class<?> defineClass(@MaybeNull ClassLoader var1, String var2, byte[] var3, @MaybeNull ProtectionDomain var4) {
               return this.jvm.JVM_DefineClass(JNIEnv.CURRENT, var2.replace('.', '/'), var1, var3, var3.length, var4);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.jvm.equals(((Enabled)var1).jvm);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.jvm.hashCode();
            }

            public boolean isAvailable() {
               return true;
            }
         }

         public interface Jvm extends Library {
            Class<?> JVM_DefineClass(JNIEnv var1, String var2, @MaybeNull ClassLoader var3, byte[] var4, int var5, @MaybeNull ProtectionDomain var6) throws LastErrorException;
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Unavailable implements Dispatcher {
            private final String error;

            protected Unavailable(String var1) {
               this.error = var1;
            }

            public Class<?> defineClass(@MaybeNull ClassLoader var1, String var2, byte[] var3, @MaybeNull ProtectionDomain var4) {
               StringBuilder var5 = new StringBuilder();
               var5.append("JNA is not available and JNA-based injection cannot be used: ");
               var5.append(this.error);
               throw new UnsupportedOperationException(var5.toString());
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.error.equals(((Unavailable)var1).error);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.error.hashCode();
            }

            public boolean isAvailable() {
               return false;
            }
         }

         public static enum Windows32BitFunctionMapper implements FunctionMapper {
            private static final Windows32BitFunctionMapper[] $VALUES;
            INSTANCE;

            static {
               Windows32BitFunctionMapper var0 = new Windows32BitFunctionMapper("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Windows32BitFunctionMapper[]{var0};
            }

            public String getFunctionName(NativeLibrary var1, Method var2) {
               return var2.getName().equals("JVM_DefineClass") ? "_JVM_DefineClass@24" : var2.getName();
            }
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class UsingLookup extends AbstractBase {
      private static final boolean ACCESS_CONTROLLER;
      private static final MethodHandles METHOD_HANDLES;
      private static final MethodHandles.Lookup METHOD_HANDLES_LOOKUP;
      private static final int PACKAGE_LOOKUP = 8;
      private final Object lookup;

      static {
         boolean var0 = false;

         label16: {
            try {
               Class.forName("java.security.AccessController", false, (ClassLoader)null);
               ACCESS_CONTROLLER = Boolean.parseBoolean(java.lang.System.getProperty("net.bytebuddy.securitymanager", "true"));
               break label16;
            } catch (ClassNotFoundException var2) {
            } catch (SecurityException var3) {
               var0 = true;
            }

            ACCESS_CONTROLLER = var0;
         }

         METHOD_HANDLES = (MethodHandles)doPrivileged(JavaDispatcher.of(MethodHandles.class));
         METHOD_HANDLES_LOOKUP = (MethodHandles.Lookup)doPrivileged(JavaDispatcher.of(MethodHandles.Lookup.class));
      }

      protected UsingLookup(Object var1) {
         this.lookup = var1;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static boolean isAvailable() {
         return JavaType.MODULE.isAvailable();
      }

      public static UsingLookup of(Object var0) {
         if (isAvailable()) {
            StringBuilder var1;
            if (JavaType.METHOD_HANDLES_LOOKUP.isInstance(var0)) {
               if ((METHOD_HANDLES_LOOKUP.lookupModes(var0) & 8) != 0) {
                  return new UsingLookup(var0);
               } else {
                  var1 = new StringBuilder();
                  var1.append("Lookup does not imply package-access: ");
                  var1.append(var0);
                  throw new IllegalArgumentException(var1.toString());
               }
            } else {
               var1 = new StringBuilder();
               var1.append("Not a method handle lookup: ");
               var1.append(var0);
               throw new IllegalArgumentException(var1.toString());
            }
         } else {
            throw new IllegalStateException("The current VM does not support class definition via method handle lookups");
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
            return this.lookup.equals(((UsingLookup)var1).lookup);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.lookup.hashCode();
      }

      public UsingLookup in(Class<?> var1) {
         try {
            UsingLookup var5 = new UsingLookup(METHOD_HANDLES.privateLookupIn(var1, this.lookup));
            return var5;
         } catch (IllegalAccessException var4) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Cannot access ");
            var2.append(var1.getName());
            var2.append(" from ");
            var2.append(this.lookup);
            throw new IllegalStateException(var2.toString(), var4);
         }
      }

      public Map<String, Class<?>> injectRaw(Map<? extends String, byte[]> var1) {
         PackageDescription var4 = TypeDescription.ForLoadedType.of(this.lookupType()).getPackage();
         if (var4 != null) {
            HashMap var3 = new HashMap();
            Iterator var6 = var1.entrySet().iterator();

            while(var6.hasNext()) {
               Map.Entry var5 = (Map.Entry)var6.next();
               int var2 = ((String)var5.getKey()).lastIndexOf(46);
               String var7 = var4.getName();
               String var9;
               if (var2 == -1) {
                  var9 = "";
               } else {
                  var9 = ((String)var5.getKey()).substring(0, var2);
               }

               if (!var7.equals(var9)) {
                  StringBuilder var10 = new StringBuilder();
                  var10.append((String)var5.getKey());
                  var10.append(" must be defined in the same package as ");
                  var10.append(this.lookup);
                  throw new IllegalArgumentException(var10.toString());
               }

               try {
                  var3.put(var5.getKey(), METHOD_HANDLES_LOOKUP.defineClass(this.lookup, (byte[])var5.getValue()));
               } catch (Exception var8) {
                  throw new IllegalStateException(var8);
               }
            }

            return var3;
         } else {
            throw new IllegalArgumentException("Cannot inject array or primitive type");
         }
      }

      public boolean isAlive() {
         return isAvailable();
      }

      public Class<?> lookupType() {
         return METHOD_HANDLES_LOOKUP.lookupClass(this.lookup);
      }

      @JavaDispatcher.Proxied("java.lang.invoke.MethodHandles")
      protected interface MethodHandles {
         @JavaDispatcher.IsStatic
         @JavaDispatcher.Proxied("privateLookupIn")
         Object privateLookupIn(Class<?> var1, @JavaDispatcher.Proxied("java.lang.invoke.MethodHandles$Lookup") Object var2) throws IllegalAccessException;

         @JavaDispatcher.Proxied("java.lang.invoke.MethodHandles$Lookup")
         public interface Lookup {
            @JavaDispatcher.Proxied("defineClass")
            Class<?> defineClass(Object var1, byte[] var2) throws IllegalAccessException;

            @JavaDispatcher.Proxied("lookupClass")
            Class<?> lookupClass(Object var1);

            @JavaDispatcher.Proxied("lookupModes")
            int lookupModes(Object var1);
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class UsingReflection extends AbstractBase {
      private static final boolean ACCESS_CONTROLLER;
      private static final Method CHECK_PERMISSION;
      private static final Dispatcher.Initializable DISPATCHER;
      private static final System SYSTEM;
      private final ClassLoader classLoader;
      private final boolean forbidExisting;
      private final PackageDefinitionStrategy packageDefinitionStrategy;
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final ProtectionDomain protectionDomain;

      static {
         try {
            Class.forName("java.security.AccessController", false, (ClassLoader)null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(java.lang.System.getProperty("net.bytebuddy.securitymanager", "true"));
         } catch (ClassNotFoundException var1) {
            ACCESS_CONTROLLER = false;
         } catch (SecurityException var2) {
            ACCESS_CONTROLLER = true;
         }

         DISPATCHER = (Dispatcher.Initializable)doPrivileged(ClassInjector.UsingReflection.Dispatcher.CreationAction.INSTANCE);
         SYSTEM = (System)doPrivileged(JavaDispatcher.of(System.class));
         CHECK_PERMISSION = (Method)doPrivileged(new GetMethodAction("java.lang.SecurityManager", "checkPermission", new Class[]{Permission.class}));
      }

      public UsingReflection(ClassLoader var1) {
         this(var1, ClassLoadingStrategy.NO_PROTECTION_DOMAIN);
      }

      public UsingReflection(ClassLoader var1, @MaybeNull ProtectionDomain var2) {
         this(var1, var2, PackageDefinitionStrategy.Trivial.INSTANCE, false);
      }

      public UsingReflection(ClassLoader var1, @MaybeNull ProtectionDomain var2, PackageDefinitionStrategy var3, boolean var4) {
         if (var1 != null) {
            this.classLoader = var1;
            this.protectionDomain = var2;
            this.packageDefinitionStrategy = var3;
            this.forbidExisting = var4;
         } else {
            throw new IllegalArgumentException("Cannot inject classes into the bootstrap class loader");
         }
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static boolean isAvailable() {
         return DISPATCHER.isAvailable();
      }

      public static ClassInjector ofSystemClassLoader() {
         return new UsingReflection(ClassLoader.getSystemClassLoader());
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
            UsingReflection var4 = (UsingReflection)var1;
            if (var2 != var4.forbidExisting) {
               return false;
            } else if (!this.classLoader.equals(var4.classLoader)) {
               return false;
            } else {
               ProtectionDomain var3 = this.protectionDomain;
               ProtectionDomain var5 = var4.protectionDomain;
               if (var5 != null) {
                  if (var3 == null) {
                     return false;
                  }

                  if (!var3.equals(var5)) {
                     return false;
                  }
               } else if (var3 != null) {
                  return false;
               }

               if (!this.packageDefinitionStrategy.equals(var4.packageDefinitionStrategy)) {
                  return false;
               } else {
                  return true;
               }
            }
         }
      }

      public int hashCode() {
         int var2 = (this.getClass().hashCode() * 31 + this.classLoader.hashCode()) * 31;
         ProtectionDomain var3 = this.protectionDomain;
         int var1 = var2;
         if (var3 != null) {
            var1 = var2 + var3.hashCode();
         }

         return (var1 * 31 + this.packageDefinitionStrategy.hashCode()) * 31 + this.forbidExisting;
      }

      public Map<String, Class<?>> injectRaw(Map<? extends String, byte[]> param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean isAlive() {
         return isAvailable();
      }

      protected interface Dispatcher {
         @AlwaysNull
         Class<?> UNDEFINED;

         Class<?> defineClass(ClassLoader var1, String var2, byte[] var3, @MaybeNull ProtectionDomain var4);

         Package definePackage(ClassLoader var1, String var2, @MaybeNull String var3, @MaybeNull String var4, @MaybeNull String var5, @MaybeNull String var6, @MaybeNull String var7, @MaybeNull String var8, @MaybeNull URL var9);

         @MaybeNull
         Class<?> findClass(ClassLoader var1, String var2);

         Object getClassLoadingLock(ClassLoader var1, String var2);

         @MaybeNull
         Package getDefinedPackage(ClassLoader var1, String var2);

         @MaybeNull
         Package getPackage(ClassLoader var1, String var2);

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
                  Initializable var1;
                  if (JavaModule.isSupported()) {
                     if (ClassInjector.UsingUnsafe.isAvailable()) {
                        var1 = ClassInjector.UsingReflection.Dispatcher.UsingUnsafeInjection.make();
                     } else {
                        var1 = ClassInjector.UsingReflection.Dispatcher.UsingUnsafeOverride.make();
                     }

                     return var1;
                  } else {
                     var1 = ClassInjector.UsingReflection.Dispatcher.Direct.make();
                     return var1;
                  }
               } catch (InvocationTargetException var2) {
                  return new Initializable.Unavailable(var2.getTargetException().getMessage());
               } catch (Exception var3) {
                  return new Initializable.Unavailable(var3.getMessage());
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public abstract static class Direct implements Dispatcher, Initializable {
            protected final Method defineClass;
            protected final Method definePackage;
            protected final Method findLoadedClass;
            @UnknownNull
            protected final Method getDefinedPackage;
            protected final Method getPackage;

            protected Direct(Method var1, Method var2, @MaybeNull Method var3, Method var4, Method var5) {
               this.findLoadedClass = var1;
               this.defineClass = var2;
               this.getDefinedPackage = var3;
               this.getPackage = var4;
               this.definePackage = var5;
            }

            protected static Initializable make() throws Exception {
               boolean var0 = JavaModule.isSupported();
               Method var2 = null;
               Method var1 = var2;
               if (var0) {
                  try {
                     var1 = ClassLoader.class.getMethod("getDefinedPackage", String.class);
                  } catch (NoSuchMethodException var8) {
                     var1 = var2;
                  }
               }

               Method var3 = ClassLoader.class.getDeclaredMethod("getPackage", String.class);
               var3.setAccessible(true);
               Method var5 = ClassLoader.class.getDeclaredMethod("findLoadedClass", String.class);
               var5.setAccessible(true);
               var2 = ClassLoader.class.getDeclaredMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE, ProtectionDomain.class);
               var2.setAccessible(true);
               Method var4 = ClassLoader.class.getDeclaredMethod("definePackage", String.class, String.class, String.class, String.class, String.class, String.class, String.class, URL.class);
               var4.setAccessible(true);

               try {
                  Method var6 = ClassLoader.class.getDeclaredMethod("getClassLoadingLock", String.class);
                  var6.setAccessible(true);
                  ForJava7CapableVm var9 = new ForJava7CapableVm(var5, var2, var1, var3, var4, var6);
                  return var9;
               } catch (NoSuchMethodException var7) {
                  return new ForLegacyVm(var5, var2, var1, var3, var4);
               }
            }

            public Class<?> defineClass(ClassLoader var1, String var2, byte[] var3, @MaybeNull ProtectionDomain var4) {
               try {
                  Class var7 = (Class)this.defineClass.invoke(var1, var2, var3, 0, var3.length, var4);
                  return var7;
               } catch (IllegalAccessException var5) {
                  throw new IllegalStateException(var5);
               } catch (InvocationTargetException var6) {
                  throw new IllegalStateException(var6.getTargetException());
               }
            }

            public Package definePackage(ClassLoader var1, String var2, @MaybeNull String var3, @MaybeNull String var4, @MaybeNull String var5, @MaybeNull String var6, @MaybeNull String var7, @MaybeNull String var8, @MaybeNull URL var9) {
               try {
                  Package var12 = (Package)this.definePackage.invoke(var1, var2, var3, var4, var5, var6, var7, var8, var9);
                  return var12;
               } catch (IllegalAccessException var10) {
                  throw new IllegalStateException(var10);
               } catch (InvocationTargetException var11) {
                  throw new IllegalStateException(var11.getTargetException());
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
                  Method var2 = this.findLoadedClass;
                  Direct var3 = (Direct)var1;
                  if (!var2.equals(var3.findLoadedClass)) {
                     return false;
                  } else if (!this.defineClass.equals(var3.defineClass)) {
                     return false;
                  } else if (!this.getDefinedPackage.equals(var3.getDefinedPackage)) {
                     return false;
                  } else if (!this.getPackage.equals(var3.getPackage)) {
                     return false;
                  } else {
                     return this.definePackage.equals(var3.definePackage);
                  }
               }
            }

            public Class<?> findClass(ClassLoader var1, String var2) {
               try {
                  Class var5 = (Class)this.findLoadedClass.invoke(var1, var2);
                  return var5;
               } catch (IllegalAccessException var3) {
                  throw new IllegalStateException(var3);
               } catch (InvocationTargetException var4) {
                  throw new IllegalStateException(var4.getTargetException());
               }
            }

            @MaybeNull
            public Package getDefinedPackage(ClassLoader var1, String var2) {
               Method var3 = this.getDefinedPackage;
               if (var3 == null) {
                  return this.getPackage(var1, var2);
               } else {
                  try {
                     Package var6 = (Package)var3.invoke(var1, var2);
                     return var6;
                  } catch (IllegalAccessException var4) {
                     throw new IllegalStateException(var4);
                  } catch (InvocationTargetException var5) {
                     throw new IllegalStateException(var5.getTargetException());
                  }
               }
            }

            public Package getPackage(ClassLoader var1, String var2) {
               try {
                  Package var5 = (Package)this.getPackage.invoke(var1, var2);
                  return var5;
               } catch (IllegalAccessException var3) {
                  throw new IllegalStateException(var3);
               } catch (InvocationTargetException var4) {
                  throw new IllegalStateException(var4.getTargetException());
               }
            }

            public int hashCode() {
               return ((((this.getClass().hashCode() * 31 + this.findLoadedClass.hashCode()) * 31 + this.defineClass.hashCode()) * 31 + this.getDefinedPackage.hashCode()) * 31 + this.getPackage.hashCode()) * 31 + this.definePackage.hashCode();
            }

            public Dispatcher initialize() {
               Object var1 = ClassInjector.UsingReflection.SYSTEM.getSecurityManager();
               if (var1 != null) {
                  try {
                     ClassInjector.UsingReflection.CHECK_PERMISSION.invoke(var1, ClassInjector.SUPPRESS_ACCESS_CHECKS);
                  } catch (InvocationTargetException var2) {
                     return new Unavailable(var2.getTargetException().getMessage());
                  } catch (Exception var3) {
                     return new Unavailable(var3.getMessage());
                  }
               }

               return this;
            }

            public boolean isAvailable() {
               return true;
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class ForJava7CapableVm extends Direct {
               private final Method getClassLoadingLock;

               protected ForJava7CapableVm(Method var1, Method var2, @MaybeNull Method var3, Method var4, Method var5, Method var6) {
                  super(var1, var2, var3, var4, var5);
                  this.getClassLoadingLock = var6;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (!super.equals(var1)) {
                     return false;
                  } else if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.getClassLoadingLock.equals(((ForJava7CapableVm)var1).getClassLoadingLock);
                  }
               }

               public Object getClassLoadingLock(ClassLoader var1, String var2) {
                  try {
                     Object var5 = this.getClassLoadingLock.invoke(var1, var2);
                     return var5;
                  } catch (IllegalAccessException var3) {
                     throw new IllegalStateException(var3);
                  } catch (InvocationTargetException var4) {
                     throw new IllegalStateException(var4.getTargetException());
                  }
               }

               public int hashCode() {
                  return super.hashCode() * 31 + this.getClassLoadingLock.hashCode();
               }
            }

            protected static class ForLegacyVm extends Direct {
               protected ForLegacyVm(Method var1, Method var2, @MaybeNull Method var3, Method var4, Method var5) {
                  super(var1, var2, var3, var4, var5);
               }

               public Object getClassLoadingLock(ClassLoader var1, String var2) {
                  return var1;
               }
            }
         }

         public interface Initializable {
            Dispatcher initialize();

            boolean isAvailable();

            @HashCodeAndEqualsPlugin.Enhance
            public static class Unavailable implements Dispatcher, Initializable {
               private final String message;

               protected Unavailable(String var1) {
                  this.message = var1;
               }

               public Class<?> defineClass(ClassLoader var1, String var2, byte[] var3, @MaybeNull ProtectionDomain var4) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Cannot define class using reflection: ");
                  var5.append(this.message);
                  throw new UnsupportedOperationException(var5.toString());
               }

               public Package definePackage(ClassLoader var1, String var2, @MaybeNull String var3, @MaybeNull String var4, @MaybeNull String var5, @MaybeNull String var6, @MaybeNull String var7, @MaybeNull String var8, @MaybeNull URL var9) {
                  StringBuilder var10 = new StringBuilder();
                  var10.append("Cannot define package using injection: ");
                  var10.append(this.message);
                  throw new UnsupportedOperationException(var10.toString());
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.message.equals(((Unavailable)var1).message);
                  }
               }

               public Class<?> findClass(ClassLoader var1, String var2) {
                  try {
                     Class var4 = var1.loadClass(var2);
                     return var4;
                  } catch (ClassNotFoundException var3) {
                     return UNDEFINED;
                  }
               }

               public Object getClassLoadingLock(ClassLoader var1, String var2) {
                  return var1;
               }

               public Package getDefinedPackage(ClassLoader var1, String var2) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Cannot get defined package using reflection: ");
                  var3.append(this.message);
                  throw new UnsupportedOperationException(var3.toString());
               }

               public Package getPackage(ClassLoader var1, String var2) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Cannot get package using reflection: ");
                  var3.append(this.message);
                  throw new UnsupportedOperationException(var3.toString());
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.message.hashCode();
               }

               public Dispatcher initialize() {
                  return this;
               }

               public boolean isAvailable() {
                  return false;
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Unavailable implements Dispatcher {
            private final String message;

            protected Unavailable(String var1) {
               this.message = var1;
            }

            public Class<?> defineClass(ClassLoader var1, String var2, byte[] var3, @MaybeNull ProtectionDomain var4) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Cannot define class using reflection: ");
               var5.append(this.message);
               throw new UnsupportedOperationException(var5.toString());
            }

            public Package definePackage(ClassLoader var1, String var2, @MaybeNull String var3, @MaybeNull String var4, @MaybeNull String var5, @MaybeNull String var6, @MaybeNull String var7, @MaybeNull String var8, @MaybeNull URL var9) {
               StringBuilder var10 = new StringBuilder();
               var10.append("Cannot define package using injection: ");
               var10.append(this.message);
               throw new UnsupportedOperationException(var10.toString());
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.message.equals(((Unavailable)var1).message);
               }
            }

            public Class<?> findClass(ClassLoader var1, String var2) {
               try {
                  Class var4 = var1.loadClass(var2);
                  return var4;
               } catch (ClassNotFoundException var3) {
                  return UNDEFINED;
               }
            }

            public Object getClassLoadingLock(ClassLoader var1, String var2) {
               return var1;
            }

            public Package getDefinedPackage(ClassLoader var1, String var2) {
               StringBuilder var3 = new StringBuilder();
               var3.append("Cannot get defined package using reflection: ");
               var3.append(this.message);
               throw new UnsupportedOperationException(var3.toString());
            }

            public Package getPackage(ClassLoader var1, String var2) {
               StringBuilder var3 = new StringBuilder();
               var3.append("Cannot get package using reflection: ");
               var3.append(this.message);
               throw new UnsupportedOperationException(var3.toString());
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.message.hashCode();
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class UsingUnsafeInjection implements Dispatcher, Initializable {
            private final Object accessor;
            private final Method defineClass;
            private final Method definePackage;
            private final Method findLoadedClass;
            private final Method getClassLoadingLock;
            @UnknownNull
            private final Method getDefinedPackage;
            private final Method getPackage;

            protected UsingUnsafeInjection(Object var1, Method var2, Method var3, @MaybeNull Method var4, Method var5, Method var6, Method var7) {
               this.accessor = var1;
               this.findLoadedClass = var2;
               this.defineClass = var3;
               this.getDefinedPackage = var4;
               this.getPackage = var5;
               this.definePackage = var6;
               this.getClassLoadingLock = var7;
            }

            protected static Initializable make() throws Exception {
               Class var3 = byte[].class;
               if (Boolean.parseBoolean(java.lang.System.getProperty("net.bytebuddy.safe", Boolean.toString(GraalImageCode.getCurrent().isDefined())))) {
                  return new Initializable.Unavailable("Use of Unsafe was disabled by system property");
               } else {
                  Class var4;
                  Object var5;
                  Method var8;
                  label36: {
                     var4 = Class.forName("sun.misc.Unsafe");
                     Field var0 = var4.getDeclaredField("theUnsafe");
                     var0.setAccessible(true);
                     var5 = var0.get((Object)null);
                     if (JavaModule.isSupported()) {
                        try {
                           var8 = ClassLoader.class.getDeclaredMethod("getDefinedPackage", String.class);
                           break label36;
                        } catch (NoSuchMethodException var7) {
                        }
                     }

                     var8 = null;
                  }

                  DynamicType.Builder var2 = (new ByteBuddy()).with(TypeValidation.DISABLED).subclass(Object.class, ConstructorStrategy.Default.NO_CONSTRUCTORS);
                  StringBuilder var1 = new StringBuilder();
                  var1.append(ClassLoader.class.getName());
                  var1.append("$ByteBuddyAccessor$V1");
                  DynamicType.Builder.MethodDefinition.ReceiverTypeDefinition var10 = var2.name(var1.toString()).defineMethod("findLoadedClass", (Type)Class.class, (ModifierContributor.ForMethod[])(Visibility.PUBLIC)).withParameters(ClassLoader.class, String.class).intercept(MethodCall.invoke(ClassLoader.class.getDeclaredMethod("findLoadedClass", String.class)).onArgument(0).withArgument(1)).defineMethod("defineClass", Class.class, new ModifierContributor.ForMethod[]{Visibility.PUBLIC}).withParameters(ClassLoader.class, String.class, var3, Integer.TYPE, Integer.TYPE, ProtectionDomain.class).intercept(MethodCall.invoke(ClassLoader.class.getDeclaredMethod("defineClass", String.class, var3, Integer.TYPE, Integer.TYPE, ProtectionDomain.class)).onArgument(0).withArgument(1, 2, 3, 4, 5)).defineMethod("getPackage", Package.class, new ModifierContributor.ForMethod[]{Visibility.PUBLIC}).withParameters(ClassLoader.class, String.class).intercept(MethodCall.invoke(ClassLoader.class.getDeclaredMethod("getPackage", String.class)).onArgument(0).withArgument(1)).defineMethod("definePackage", Package.class, new ModifierContributor.ForMethod[]{Visibility.PUBLIC}).withParameters(ClassLoader.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, URL.class).intercept(MethodCall.invoke(ClassLoader.class.getDeclaredMethod("definePackage", String.class, String.class, String.class, String.class, String.class, String.class, String.class, URL.class)).onArgument(0).withArgument(1, 2, 3, 4, 5, 6, 7, 8));
                  DynamicType.Builder.MethodDefinition.ReceiverTypeDefinition var9 = var10;
                  if (var8 != null) {
                     var9 = var10.defineMethod("getDefinedPackage", (Type)Package.class, (ModifierContributor.ForMethod[])(Visibility.PUBLIC)).withParameters(ClassLoader.class, String.class).intercept(MethodCall.invoke(var8).onArgument(0).withArgument(1));
                  }

                  label28: {
                     try {
                        var10 = var9.defineMethod("getClassLoadingLock", (Type)Object.class, (ModifierContributor.ForMethod[])(Visibility.PUBLIC)).withParameters(ClassLoader.class, String.class).intercept(MethodCall.invoke(ClassLoader.class.getDeclaredMethod("getClassLoadingLock", String.class)).onArgument(0).withArgument(1));
                     } catch (NoSuchMethodException var6) {
                        var9 = var9.defineMethod("getClassLoadingLock", (Type)Object.class, (ModifierContributor.ForMethod[])(Visibility.PUBLIC)).withParameters(ClassLoader.class, String.class).intercept(FixedValue.argument(0));
                        break label28;
                     }

                     var9 = var10;
                  }

                  Class var13 = var9.make().load(ClassLoadingStrategy.BOOTSTRAP_LOADER, new ClassLoadingStrategy.ForUnsafeInjection()).getLoaded();
                  Object var14 = var4.getMethod("allocateInstance", Class.class).invoke(var5, var13);
                  Method var11 = var13.getMethod("findLoadedClass", ClassLoader.class, String.class);
                  Method var12 = var13.getMethod("defineClass", ClassLoader.class, String.class, var3, Integer.TYPE, Integer.TYPE, ProtectionDomain.class);
                  if (var8 != null) {
                     var8 = var13.getMethod("getDefinedPackage", ClassLoader.class, String.class);
                  } else {
                     var8 = null;
                  }

                  return new UsingUnsafeInjection(var14, var11, var12, var8, var13.getMethod("getPackage", ClassLoader.class, String.class), var13.getMethod("definePackage", ClassLoader.class, String.class, String.class, String.class, String.class, String.class, String.class, String.class, URL.class), var13.getMethod("getClassLoadingLock", ClassLoader.class, String.class));
               }
            }

            public Class<?> defineClass(ClassLoader var1, String var2, byte[] var3, @MaybeNull ProtectionDomain var4) {
               try {
                  Class var7 = (Class)this.defineClass.invoke(this.accessor, var1, var2, var3, 0, var3.length, var4);
                  return var7;
               } catch (IllegalAccessException var5) {
                  throw new IllegalStateException(var5);
               } catch (InvocationTargetException var6) {
                  throw new IllegalStateException(var6.getTargetException());
               }
            }

            public Package definePackage(ClassLoader var1, String var2, @MaybeNull String var3, @MaybeNull String var4, @MaybeNull String var5, @MaybeNull String var6, @MaybeNull String var7, @MaybeNull String var8, @MaybeNull URL var9) {
               try {
                  Package var12 = (Package)this.definePackage.invoke(this.accessor, var1, var2, var3, var4, var5, var6, var7, var8, var9);
                  return var12;
               } catch (IllegalAccessException var10) {
                  throw new IllegalStateException(var10);
               } catch (InvocationTargetException var11) {
                  throw new IllegalStateException(var11.getTargetException());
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
                  Object var2 = this.accessor;
                  UsingUnsafeInjection var3 = (UsingUnsafeInjection)var1;
                  if (!var2.equals(var3.accessor)) {
                     return false;
                  } else if (!this.findLoadedClass.equals(var3.findLoadedClass)) {
                     return false;
                  } else if (!this.defineClass.equals(var3.defineClass)) {
                     return false;
                  } else if (!this.getDefinedPackage.equals(var3.getDefinedPackage)) {
                     return false;
                  } else if (!this.getPackage.equals(var3.getPackage)) {
                     return false;
                  } else if (!this.definePackage.equals(var3.definePackage)) {
                     return false;
                  } else {
                     return this.getClassLoadingLock.equals(var3.getClassLoadingLock);
                  }
               }
            }

            public Class<?> findClass(ClassLoader var1, String var2) {
               try {
                  Class var5 = (Class)this.findLoadedClass.invoke(this.accessor, var1, var2);
                  return var5;
               } catch (IllegalAccessException var3) {
                  throw new IllegalStateException(var3);
               } catch (InvocationTargetException var4) {
                  throw new IllegalStateException(var4.getTargetException());
               }
            }

            public Object getClassLoadingLock(ClassLoader var1, String var2) {
               try {
                  Object var5 = this.getClassLoadingLock.invoke(this.accessor, var1, var2);
                  return var5;
               } catch (IllegalAccessException var3) {
                  throw new IllegalStateException(var3);
               } catch (InvocationTargetException var4) {
                  throw new IllegalStateException(var4.getTargetException());
               }
            }

            @MaybeNull
            public Package getDefinedPackage(ClassLoader var1, String var2) {
               Method var3 = this.getDefinedPackage;
               if (var3 == null) {
                  return this.getPackage(var1, var2);
               } else {
                  try {
                     Package var6 = (Package)var3.invoke(this.accessor, var1, var2);
                     return var6;
                  } catch (IllegalAccessException var4) {
                     throw new IllegalStateException(var4);
                  } catch (InvocationTargetException var5) {
                     throw new IllegalStateException(var5.getTargetException());
                  }
               }
            }

            public Package getPackage(ClassLoader var1, String var2) {
               try {
                  Package var5 = (Package)this.getPackage.invoke(this.accessor, var1, var2);
                  return var5;
               } catch (IllegalAccessException var3) {
                  throw new IllegalStateException(var3);
               } catch (InvocationTargetException var4) {
                  throw new IllegalStateException(var4.getTargetException());
               }
            }

            public int hashCode() {
               return ((((((this.getClass().hashCode() * 31 + this.accessor.hashCode()) * 31 + this.findLoadedClass.hashCode()) * 31 + this.defineClass.hashCode()) * 31 + this.getDefinedPackage.hashCode()) * 31 + this.getPackage.hashCode()) * 31 + this.definePackage.hashCode()) * 31 + this.getClassLoadingLock.hashCode();
            }

            public Dispatcher initialize() {
               Object var1 = ClassInjector.UsingReflection.SYSTEM.getSecurityManager();
               if (var1 != null) {
                  try {
                     ClassInjector.UsingReflection.CHECK_PERMISSION.invoke(var1, ClassInjector.SUPPRESS_ACCESS_CHECKS);
                  } catch (InvocationTargetException var2) {
                     return new Unavailable(var2.getTargetException().getMessage());
                  } catch (Exception var3) {
                     return new Unavailable(var3.getMessage());
                  }
               }

               return this;
            }

            public boolean isAvailable() {
               return true;
            }
         }

         public abstract static class UsingUnsafeOverride implements Dispatcher, Initializable {
            protected final Method defineClass;
            protected final Method definePackage;
            protected final Method findLoadedClass;
            @MaybeNull
            protected final Method getDefinedPackage;
            protected final Method getPackage;

            protected UsingUnsafeOverride(Method var1, Method var2, @MaybeNull Method var3, Method var4, Method var5) {
               this.findLoadedClass = var1;
               this.defineClass = var2;
               this.getDefinedPackage = var3;
               this.getPackage = var4;
               this.definePackage = var5;
            }

            protected static Initializable make() throws Exception {
               if (Boolean.parseBoolean(java.lang.System.getProperty("net.bytebuddy.safe", Boolean.toString(GraalImageCode.getCurrent().isDefined())))) {
                  return new Initializable.Unavailable("Use of Unsafe was disabled by system property");
               } else {
                  Class var5 = Class.forName("sun.misc.Unsafe");
                  Field var2 = var5.getDeclaredField("theUnsafe");
                  var2.setAccessible(true);
                  Method var3 = null;
                  Object var4 = var2.get((Object)null);

                  try {
                     var2 = AccessibleObject.class.getDeclaredField("override");
                  } catch (NoSuchFieldException var12) {
                     DynamicType.Builder var6 = (new ByteBuddy()).redefine(AccessibleObject.class);
                     StringBuilder var13 = new StringBuilder();
                     var13.append("net.bytebuddy.mirror.");
                     var13.append("AccessibleObject");
                     var2 = var6.name(var13.toString()).noNestMate().visit((new MemberRemoval()).stripInvokables(ElementMatchers.any())).make().load(AccessibleObject.class.getClassLoader(), ClassLoadingStrategy.Default.WRAPPER.with(AccessibleObject.class.getProtectionDomain())).getLoaded().getDeclaredField("override");
                  }

                  long var0 = (Long)var5.getMethod("objectFieldOffset", Field.class).invoke(var4, var2);
                  Method var16 = var5.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE);
                  Method var14 = var3;
                  if (JavaModule.isSupported()) {
                     try {
                        var14 = ClassLoader.class.getMethod("getDefinedPackage", String.class);
                     } catch (NoSuchMethodException var11) {
                        var14 = var3;
                     }
                  }

                  Method var8 = ClassLoader.class.getDeclaredMethod("getPackage", String.class);
                  var16.invoke(var4, var8, var0, true);
                  Method var7 = ClassLoader.class.getDeclaredMethod("findLoadedClass", String.class);
                  Method var17 = ClassLoader.class.getDeclaredMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE, ProtectionDomain.class);
                  var3 = ClassLoader.class.getDeclaredMethod("definePackage", String.class, String.class, String.class, String.class, String.class, String.class, String.class, URL.class);
                  var16.invoke(var4, var17, var0, true);
                  var16.invoke(var4, var7, var0, true);
                  var16.invoke(var4, var3, var0, true);

                  try {
                     Method var9 = ClassLoader.class.getDeclaredMethod("getClassLoadingLock", String.class);
                     var16.invoke(var4, var9, var0, true);
                     ForJava7CapableVm var15 = new ForJava7CapableVm(var7, var17, var14, var8, var3, var9);
                     return var15;
                  } catch (NoSuchMethodException var10) {
                     return new ForLegacyVm(var7, var17, var14, var8, var3);
                  }
               }
            }

            public Class<?> defineClass(ClassLoader var1, String var2, byte[] var3, @MaybeNull ProtectionDomain var4) {
               try {
                  Class var7 = (Class)this.defineClass.invoke(var1, var2, var3, 0, var3.length, var4);
                  return var7;
               } catch (IllegalAccessException var5) {
                  throw new IllegalStateException(var5);
               } catch (InvocationTargetException var6) {
                  throw new IllegalStateException(var6.getTargetException());
               }
            }

            public Package definePackage(ClassLoader var1, String var2, @MaybeNull String var3, @MaybeNull String var4, @MaybeNull String var5, @MaybeNull String var6, @MaybeNull String var7, @MaybeNull String var8, @MaybeNull URL var9) {
               try {
                  Package var12 = (Package)this.definePackage.invoke(var1, var2, var3, var4, var5, var6, var7, var8, var9);
                  return var12;
               } catch (IllegalAccessException var10) {
                  throw new IllegalStateException(var10);
               } catch (InvocationTargetException var11) {
                  throw new IllegalStateException(var11.getTargetException());
               }
            }

            public Class<?> findClass(ClassLoader var1, String var2) {
               try {
                  Class var5 = (Class)this.findLoadedClass.invoke(var1, var2);
                  return var5;
               } catch (IllegalAccessException var3) {
                  throw new IllegalStateException(var3);
               } catch (InvocationTargetException var4) {
                  throw new IllegalStateException(var4.getTargetException());
               }
            }

            @MaybeNull
            public Package getDefinedPackage(ClassLoader var1, String var2) {
               Method var3 = this.getDefinedPackage;
               if (var3 == null) {
                  return this.getPackage(var1, var2);
               } else {
                  try {
                     Package var6 = (Package)var3.invoke(var1, var2);
                     return var6;
                  } catch (IllegalAccessException var4) {
                     throw new IllegalStateException(var4);
                  } catch (InvocationTargetException var5) {
                     throw new IllegalStateException(var5.getTargetException());
                  }
               }
            }

            public Package getPackage(ClassLoader var1, String var2) {
               try {
                  Package var5 = (Package)this.getPackage.invoke(var1, var2);
                  return var5;
               } catch (IllegalAccessException var3) {
                  throw new IllegalStateException(var3);
               } catch (InvocationTargetException var4) {
                  throw new IllegalStateException(var4.getTargetException());
               }
            }

            public Dispatcher initialize() {
               Object var1 = ClassInjector.UsingReflection.SYSTEM.getSecurityManager();
               if (var1 != null) {
                  try {
                     ClassInjector.UsingReflection.CHECK_PERMISSION.invoke(var1, ClassInjector.SUPPRESS_ACCESS_CHECKS);
                  } catch (InvocationTargetException var2) {
                     return new Unavailable(var2.getTargetException().getMessage());
                  } catch (Exception var3) {
                     return new Unavailable(var3.getMessage());
                  }
               }

               return this;
            }

            public boolean isAvailable() {
               return true;
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class ForJava7CapableVm extends UsingUnsafeOverride {
               private final Method getClassLoadingLock;

               protected ForJava7CapableVm(Method var1, Method var2, @MaybeNull Method var3, Method var4, Method var5, Method var6) {
                  super(var1, var2, var3, var4, var5);
                  this.getClassLoadingLock = var6;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.getClassLoadingLock.equals(((ForJava7CapableVm)var1).getClassLoadingLock);
                  }
               }

               public Object getClassLoadingLock(ClassLoader var1, String var2) {
                  try {
                     Object var5 = this.getClassLoadingLock.invoke(var1, var2);
                     return var5;
                  } catch (IllegalAccessException var3) {
                     throw new IllegalStateException(var3);
                  } catch (InvocationTargetException var4) {
                     throw new IllegalStateException(var4.getTargetException());
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.getClassLoadingLock.hashCode();
               }
            }

            protected static class ForLegacyVm extends UsingUnsafeOverride {
               protected ForLegacyVm(Method var1, Method var2, @MaybeNull Method var3, Method var4, Method var5) {
                  super(var1, var2, var3, var4, var5);
               }

               public Object getClassLoadingLock(ClassLoader var1, String var2) {
                  return var1;
               }
            }
         }
      }

      @JavaDispatcher.Proxied("java.lang.System")
      protected interface System {
         @JavaDispatcher.Defaults
         @JavaDispatcher.IsStatic
         @JavaDispatcher.Proxied("getSecurityManager")
         @MaybeNull
         Object getSecurityManager();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class UsingUnsafe extends AbstractBase {
      private static final boolean ACCESS_CONTROLLER;
      private static final Object BOOTSTRAP_LOADER_LOCK;
      private static final Method CHECK_PERMISSION;
      private static final Dispatcher.Initializable DISPATCHER;
      public static final String SAFE_PROPERTY = "net.bytebuddy.safe";
      private static final System SYSTEM;
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final ClassLoader classLoader;
      private final Dispatcher.Initializable dispatcher;
      @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
      @MaybeNull
      private final ProtectionDomain protectionDomain;

      static {
         try {
            Class.forName("java.security.AccessController", false, (ClassLoader)null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(java.lang.System.getProperty("net.bytebuddy.securitymanager", "true"));
         } catch (ClassNotFoundException var1) {
            ACCESS_CONTROLLER = false;
         } catch (SecurityException var2) {
            ACCESS_CONTROLLER = true;
         }

         DISPATCHER = (Dispatcher.Initializable)doPrivileged(ClassInjector.UsingUnsafe.Dispatcher.CreationAction.INSTANCE);
         SYSTEM = (System)doPrivileged(JavaDispatcher.of(System.class));
         CHECK_PERMISSION = (Method)doPrivileged(new GetMethodAction("java.lang.SecurityManager", "checkPermission", new Class[]{Permission.class}));
         BOOTSTRAP_LOADER_LOCK = new Object();
      }

      public UsingUnsafe(@MaybeNull ClassLoader var1) {
         this(var1, ClassLoadingStrategy.NO_PROTECTION_DOMAIN);
      }

      public UsingUnsafe(@MaybeNull ClassLoader var1, @MaybeNull ProtectionDomain var2) {
         this(var1, var2, DISPATCHER);
      }

      protected UsingUnsafe(@MaybeNull ClassLoader var1, @MaybeNull ProtectionDomain var2, Dispatcher.Initializable var3) {
         this.classLoader = var1;
         this.protectionDomain = var2;
         this.dispatcher = var3;
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      public static boolean isAvailable() {
         return DISPATCHER.isAvailable();
      }

      public static ClassInjector ofBootLoader() {
         return new UsingUnsafe(ClassLoadingStrategy.BOOTSTRAP_LOADER);
      }

      public static ClassInjector ofPlatformLoader() {
         return new UsingUnsafe(ClassLoader.getSystemClassLoader().getParent());
      }

      public static ClassInjector ofSystemLoader() {
         return new UsingUnsafe(ClassLoader.getSystemClassLoader());
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            UsingUnsafe var4;
            label44: {
               ClassLoader var2 = this.classLoader;
               var4 = (UsingUnsafe)var1;
               ClassLoader var3 = var4.classLoader;
               if (var3 != null) {
                  if (var2 != null) {
                     if (!var2.equals(var3)) {
                        return false;
                     }
                     break label44;
                  }
               } else if (var2 == null) {
                  break label44;
               }

               return false;
            }

            ProtectionDomain var6 = this.protectionDomain;
            ProtectionDomain var5 = var4.protectionDomain;
            if (var5 != null) {
               if (var6 == null) {
                  return false;
               }

               if (!var6.equals(var5)) {
                  return false;
               }
            } else if (var6 != null) {
               return false;
            }

            if (!this.dispatcher.equals(var4.dispatcher)) {
               return false;
            } else {
               return true;
            }
         }
      }

      public int hashCode() {
         int var2 = this.getClass().hashCode() * 31;
         ClassLoader var3 = this.classLoader;
         int var1 = var2;
         if (var3 != null) {
            var1 = var2 + var3.hashCode();
         }

         var2 = var1 * 31;
         ProtectionDomain var4 = this.protectionDomain;
         var1 = var2;
         if (var4 != null) {
            var1 = var2 + var4.hashCode();
         }

         return var1 * 31 + this.dispatcher.hashCode();
      }

      public Map<String, Class<?>> injectRaw(Map<? extends String, byte[]> param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean isAlive() {
         return this.dispatcher.isAvailable();
      }

      protected interface Dispatcher {
         Class<?> defineClass(@MaybeNull ClassLoader var1, String var2, byte[] var3, @MaybeNull ProtectionDomain var4);

         public static enum CreationAction implements PrivilegedAction<Initializable> {
            private static final CreationAction[] $VALUES;
            INSTANCE;

            static {
               CreationAction var0 = new CreationAction("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new CreationAction[]{var0};
            }

            public Initializable run() {
               Class var5 = byte[].class;
               if (Boolean.parseBoolean(java.lang.System.getProperty("net.bytebuddy.safe", Boolean.toString(GraalImageCode.getCurrent().isDefined())))) {
                  return new Unavailable("Use of Unsafe was disabled by system property");
               } else {
                  Exception var10000;
                  label54: {
                     Field var3;
                     Object var4;
                     Class var7;
                     boolean var10001;
                     try {
                        var7 = Class.forName("sun.misc.Unsafe");
                        var3 = var7.getDeclaredField("theUnsafe");
                        var3.setAccessible(true);
                        var4 = var3.get((Object)null);
                     } catch (Exception var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label54;
                     }

                     Method var21;
                     Enabled var22;
                     try {
                        var21 = var7.getMethod("defineClass", String.class, var5, Integer.TYPE, Integer.TYPE, ClassLoader.class, ProtectionDomain.class);
                        var21.setAccessible(true);
                        var22 = new Enabled(var4, var21);
                        return var22;
                     } catch (Exception var14) {
                        Exception var6 = var14;

                        label60: {
                           label45: {
                              try {
                                 try {
                                    var3 = AccessibleObject.class.getDeclaredField("override");
                                    break label45;
                                 } catch (NoSuchFieldException var12) {
                                 }
                              } catch (Exception var13) {
                                 var10001 = false;
                                 break label60;
                              }

                              try {
                                 ByteBuddy var16 = new ByteBuddy();
                                 DynamicType.Builder var8 = var16.redefine(AccessibleObject.class);
                                 StringBuilder var17 = new StringBuilder();
                                 var17.append("net.bytebuddy.mirror.");
                                 var17.append("AccessibleObject");
                                 var8 = var8.name(var17.toString()).noNestMate();
                                 MemberRemoval var18 = new MemberRemoval();
                                 var3 = var8.visit(var18.stripInvokables(ElementMatchers.any())).make().load(AccessibleObject.class.getClassLoader(), ClassLoadingStrategy.Default.WRAPPER.with(AccessibleObject.class.getProtectionDomain())).getLoaded().getDeclaredField("override");
                              } catch (Exception var11) {
                                 var10001 = false;
                                 break label60;
                              }
                           }

                           try {
                              long var1 = (Long)var7.getMethod("objectFieldOffset", Field.class).invoke(var4, var3);
                              var21 = var7.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE);
                              Class var24 = Class.forName("jdk.internal.misc.Unsafe");
                              Field var23 = var24.getDeclaredField("theUnsafe");
                              var21.invoke(var4, var23, var1, true);
                              Method var20 = var24.getMethod("defineClass", String.class, var5, Integer.TYPE, Integer.TYPE, ClassLoader.class, ProtectionDomain.class);
                              var21.invoke(var4, var20, var1, true);
                              var22 = new Enabled(var23.get((Object)null), var20);
                              return var22;
                           } catch (Exception var10) {
                              var10001 = false;
                           }
                        }

                        try {
                           throw var6;
                        } catch (Exception var9) {
                           var10000 = var9;
                           var10001 = false;
                        }
                     }
                  }

                  Exception var19 = var10000;
                  return new Unavailable(var19.getMessage());
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Enabled implements Dispatcher, Initializable {
            private final Method defineClass;
            private final Object unsafe;

            protected Enabled(Object var1, Method var2) {
               this.unsafe = var1;
               this.defineClass = var2;
            }

            public Class<?> defineClass(@MaybeNull ClassLoader var1, String var2, byte[] var3, @MaybeNull ProtectionDomain var4) {
               try {
                  Class var7 = (Class)this.defineClass.invoke(this.unsafe, var2, var3, 0, var3.length, var1, var4);
                  return var7;
               } catch (IllegalAccessException var5) {
                  throw new IllegalStateException(var5);
               } catch (InvocationTargetException var6) {
                  throw new IllegalStateException(var6.getTargetException());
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
                  Object var2 = this.unsafe;
                  Enabled var3 = (Enabled)var1;
                  if (!var2.equals(var3.unsafe)) {
                     return false;
                  } else {
                     return this.defineClass.equals(var3.defineClass);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.unsafe.hashCode()) * 31 + this.defineClass.hashCode();
            }

            public Dispatcher initialize() {
               Object var1 = ClassInjector.UsingUnsafe.SYSTEM.getSecurityManager();
               if (var1 != null) {
                  try {
                     ClassInjector.UsingUnsafe.CHECK_PERMISSION.invoke(var1, ClassInjector.SUPPRESS_ACCESS_CHECKS);
                  } catch (InvocationTargetException var2) {
                     return new Unavailable(var2.getTargetException().getMessage());
                  } catch (Exception var3) {
                     return new Unavailable(var3.getMessage());
                  }
               }

               return this;
            }

            public boolean isAvailable() {
               return true;
            }
         }

         public interface Initializable {
            Dispatcher initialize();

            boolean isAvailable();
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Unavailable implements Dispatcher, Initializable {
            private final String message;

            protected Unavailable(String var1) {
               this.message = var1;
            }

            public Class<?> defineClass(@MaybeNull ClassLoader var1, String var2, byte[] var3, @MaybeNull ProtectionDomain var4) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Could not access Unsafe class: ");
               var5.append(this.message);
               throw new UnsupportedOperationException(var5.toString());
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.message.equals(((Unavailable)var1).message);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.message.hashCode();
            }

            public Dispatcher initialize() {
               StringBuilder var1 = new StringBuilder();
               var1.append("Could not access Unsafe class: ");
               var1.append(this.message);
               throw new UnsupportedOperationException(var1.toString());
            }

            public boolean isAvailable() {
               return false;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Factory {
         private final Dispatcher.Initializable dispatcher;

         public Factory() {
            this((AccessResolver)ClassInjector.UsingUnsafe.Factory.AccessResolver.Default.INSTANCE);
         }

         protected Factory(Dispatcher.Initializable var1) {
            this.dispatcher = var1;
         }

         public Factory(AccessResolver var1) {
            Object var5;
            if (ClassInjector.UsingUnsafe.DISPATCHER.isAvailable()) {
               var5 = ClassInjector.UsingUnsafe.DISPATCHER;
            } else {
               try {
                  Class var3 = Class.forName("jdk.internal.misc.Unsafe");
                  Field var2 = var3.getDeclaredField("theUnsafe");
                  var1.apply(var2);
                  Object var6 = var2.get((Object)null);
                  Method var7 = var3.getMethod("defineClass", String.class, byte[].class, Integer.TYPE, Integer.TYPE, ClassLoader.class, ProtectionDomain.class);
                  var1.apply(var7);
                  var5 = new Dispatcher.Enabled(var6, var7);
               } catch (Exception var4) {
                  var5 = new Dispatcher.Unavailable(var4.getMessage());
               }
            }

            this.dispatcher = (Dispatcher.Initializable)var5;
         }

         public static Factory resolve(Instrumentation var0) {
            return resolve(var0, false);
         }

         public static Factory resolve(Instrumentation var0, boolean var1) {
            if (!ClassInjector.UsingUnsafe.isAvailable() && JavaModule.isSupported()) {
               Exception var10000;
               label31: {
                  PackageDescription.ForLoadedPackage var2;
                  JavaModule var11;
                  boolean var10001;
                  try {
                     Class var3 = Class.forName("jdk.internal.misc.Unsafe");
                     var2 = new PackageDescription.ForLoadedPackage(var3.getPackage());
                     var11 = JavaModule.ofType(var3);
                     if (var11.isOpened(var2, JavaModule.ofType(UsingUnsafe.class))) {
                        return new Factory();
                     }
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label31;
                  }

                  JavaModule var4;
                  if (var1) {
                     try {
                        var4 = JavaModule.ofType(AccessResolver.Default.class);
                        ClassInjector.UsingInstrumentation.redefineModule(var0, var11, Collections.singleton(var4), Collections.emptyMap(), Collections.singletonMap(var2.getName(), Collections.singleton(var4)), Collections.emptySet(), Collections.emptyMap());
                        return new Factory();
                     } catch (Exception var6) {
                        var10000 = var6;
                        var10001 = false;
                     }
                  } else {
                     try {
                        ByteBuddy var12 = new ByteBuddy();
                        Class var5 = var12.subclass(AccessResolver.class).method(ElementMatchers.named("apply")).intercept(MethodCall.invoke(AccessibleObject.class.getMethod("setAccessible", Boolean.TYPE)).onArgument(0).with(true)).make().load(AccessResolver.class.getClassLoader(), ClassLoadingStrategy.Default.WRAPPER.with(AccessResolver.class.getProtectionDomain())).getLoaded();
                        var4 = JavaModule.ofType(var5);
                        ClassInjector.UsingInstrumentation.redefineModule(var0, var11, Collections.singleton(var4), Collections.emptyMap(), Collections.singletonMap(var2.getName(), Collections.singleton(var4)), Collections.emptySet(), Collections.emptyMap());
                        Factory var10 = new Factory((AccessResolver)var5.getConstructor().newInstance());
                        return var10;
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                     }
                  }
               }

               Exception var9 = var10000;
               return new Factory(new Dispatcher.Unavailable(var9.getMessage()));
            } else {
               return new Factory();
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
               return this.dispatcher.equals(((Factory)var1).dispatcher);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.dispatcher.hashCode();
         }

         public boolean isAvailable() {
            return this.dispatcher.isAvailable();
         }

         public ClassInjector make(@MaybeNull ClassLoader var1) {
            return this.make(var1, ClassLoadingStrategy.NO_PROTECTION_DOMAIN);
         }

         public ClassInjector make(@MaybeNull ClassLoader var1, @MaybeNull ProtectionDomain var2) {
            return new UsingUnsafe(var1, var2, this.dispatcher);
         }

         public interface AccessResolver {
            void apply(AccessibleObject var1);

            public static enum Default implements AccessResolver {
               private static final Default[] $VALUES;
               INSTANCE;

               static {
                  Default var0 = new Default("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new Default[]{var0};
               }

               public void apply(AccessibleObject var1) {
                  var1.setAccessible(true);
               }
            }
         }
      }

      @JavaDispatcher.Proxied("java.lang.System")
      protected interface System {
         @JavaDispatcher.Defaults
         @JavaDispatcher.IsStatic
         @JavaDispatcher.Proxied("getSecurityManager")
         @MaybeNull
         Object getSecurityManager();
      }
   }
}
