package net.bytebuddy.dynamic.loading;

import java.io.File;
import java.io.IOException;
import java.lang.instrument.ClassDefinition;
import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.Instrumentation;
import java.lang.instrument.UnmodifiableClassException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.bytebuddy.agent.builder.AgentBuilder;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.utility.JavaModule;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class ClassReloadingStrategy implements ClassLoadingStrategy<ClassLoader> {
   private static final boolean ACCESS_CONTROLLER;
   protected static final Dispatcher DISPATCHER;
   private final BootstrapInjection bootstrapInjection;
   private final Instrumentation instrumentation;
   private final Map<String, Class<?>> preregisteredTypes;
   private final Strategy strategy;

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

   public ClassReloadingStrategy(Instrumentation var1, Strategy var2) {
      this(var1, var2, ClassReloadingStrategy.BootstrapInjection.Disabled.INSTANCE, Collections.emptyMap());
   }

   protected ClassReloadingStrategy(Instrumentation var1, Strategy var2, BootstrapInjection var3, Map<String, Class<?>> var4) {
      this.instrumentation = var1;
      this.strategy = var2.validate(var1);
      this.bootstrapInjection = var3;
      this.preregisteredTypes = var4;
   }

   @AccessControllerPlugin.Enhance
   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
   }

   public static ClassReloadingStrategy fromInstalledAgent() {
      return of(resolveByteBuddyAgentInstrumentation());
   }

   public static ClassReloadingStrategy fromInstalledAgent(Strategy var0) {
      return new ClassReloadingStrategy(resolveByteBuddyAgentInstrumentation(), var0);
   }

   public static ClassReloadingStrategy of(Instrumentation var0) {
      if (DISPATCHER.isRetransformClassesSupported(var0)) {
         return new ClassReloadingStrategy(var0, ClassReloadingStrategy.Strategy.RETRANSFORMATION);
      } else if (var0.isRedefineClassesSupported()) {
         return new ClassReloadingStrategy(var0, ClassReloadingStrategy.Strategy.REDEFINITION);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Instrumentation does not support reloading of classes: ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   private static Instrumentation resolveByteBuddyAgentInstrumentation() {
      RuntimeException var13;
      label36: {
         Exception var10000;
         label38: {
            JavaModule var0;
            JavaModule var2;
            Class var3;
            boolean var10001;
            try {
               var3 = ClassLoader.getSystemClassLoader().loadClass("net.bytebuddy.agent.Installer");
               var2 = JavaModule.ofType(AgentBuilder.class);
               var0 = JavaModule.ofType(var3);
            } catch (RuntimeException var8) {
               var13 = var8;
               var10001 = false;
               break label36;
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label38;
            }

            if (var2 != null) {
               try {
                  if (!var2.canRead(var0)) {
                     Class var1 = Class.forName("java.lang.Module");
                     var1.getMethod("addReads", var1).invoke(var2.unwrap(), var0.unwrap());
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
               Instrumentation var12 = (Instrumentation)var3.getMethod("getInstrumentation").invoke((Object)null);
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

   public ClassReloadingStrategy enableBootstrapInjection(File var1) {
      return new ClassReloadingStrategy(this.instrumentation, this.strategy, new BootstrapInjection.Enabled(var1), this.preregisteredTypes);
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         Strategy var2 = this.strategy;
         ClassReloadingStrategy var3 = (ClassReloadingStrategy)var1;
         if (!var2.equals(var3.strategy)) {
            return false;
         } else if (!this.instrumentation.equals(var3.instrumentation)) {
            return false;
         } else if (!this.bootstrapInjection.equals(var3.bootstrapInjection)) {
            return false;
         } else {
            return this.preregisteredTypes.equals(var3.preregisteredTypes);
         }
      }
   }

   public int hashCode() {
      return (((this.getClass().hashCode() * 31 + this.instrumentation.hashCode()) * 31 + this.strategy.hashCode()) * 31 + this.bootstrapInjection.hashCode()) * 31 + this.preregisteredTypes.hashCode();
   }

   public Map<TypeDescription, Class<?>> load(@MaybeNull ClassLoader var1, Map<TypeDescription, byte[]> var2) {
      HashMap var7 = new HashMap(this.preregisteredTypes);
      Class[] var5 = this.instrumentation.getInitiatedClasses(var1);
      int var4 = var5.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         Class var6 = var5[var3];
         var7.put(TypeDescription.ForLoadedType.getName(var6), var6);
      }

      ConcurrentHashMap var8 = new ConcurrentHashMap();
      HashMap var26 = new HashMap();
      LinkedHashMap var25 = new LinkedHashMap();
      Iterator var9 = var2.entrySet().iterator();

      while(var9.hasNext()) {
         Map.Entry var22 = (Map.Entry)var9.next();
         Class var10 = (Class)var7.get(((TypeDescription)var22.getKey()).getName());
         if (var10 != null) {
            var8.put(var10, new ClassDefinition(var10, (byte[])var22.getValue()));
            var26.put(var22.getKey(), var10);
         } else {
            var25.put(var22.getKey(), var22.getValue());
         }
      }

      ClassNotFoundException var27;
      label57: {
         UnmodifiableClassException var10000;
         label56: {
            boolean var10001;
            label72: {
               try {
                  this.strategy.apply(this.instrumentation, var8);
                  if (var25.isEmpty()) {
                     break label72;
                  }
               } catch (ClassNotFoundException var19) {
                  var27 = var19;
                  var10001 = false;
                  break label57;
               } catch (UnmodifiableClassException var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label56;
               }

               Object var21;
               if (var1 == null) {
                  try {
                     var21 = this.bootstrapInjection.make(this.instrumentation);
                  } catch (ClassNotFoundException var17) {
                     var27 = var17;
                     var10001 = false;
                     break label57;
                  } catch (UnmodifiableClassException var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label56;
                  }
               } else {
                  try {
                     var21 = new ClassInjector.UsingReflection(var1);
                  } catch (ClassNotFoundException var15) {
                     var27 = var15;
                     var10001 = false;
                     break label57;
                  } catch (UnmodifiableClassException var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label56;
                  }
               }

               try {
                  var26.putAll(((ClassInjector)var21).inject(var25));
               } catch (ClassNotFoundException var13) {
                  var27 = var13;
                  var10001 = false;
                  break label57;
               } catch (UnmodifiableClassException var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label56;
               }
            }

            try {
               return var26;
            } catch (UnmodifiableClassException var11) {
               var10000 = var11;
               var10001 = false;
            } catch (ClassNotFoundException var12) {
               var27 = var12;
               var10001 = false;
               break label57;
            }
         }

         UnmodifiableClassException var24 = var10000;
         throw new IllegalStateException("Cannot redefine specified class", var24);
      }

      ClassNotFoundException var23 = var27;
      throw new IllegalArgumentException("Could not locate classes for redefinition", var23);
   }

   public ClassReloadingStrategy preregistered(Class<?>... var1) {
      HashMap var5 = new HashMap(this.preregisteredTypes);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Class var4 = var1[var2];
         var5.put(TypeDescription.ForLoadedType.getName(var4), var4);
      }

      return new ClassReloadingStrategy(this.instrumentation, this.strategy, this.bootstrapInjection, var5);
   }

   public ClassReloadingStrategy reset(ClassFileLocator var1, Class<?>... var2) throws IOException {
      if (var2.length > 0) {
         StringBuilder var6;
         try {
            this.strategy.reset(this.instrumentation, var1, Arrays.asList(var2));
         } catch (ClassNotFoundException var4) {
            var6 = new StringBuilder();
            var6.append("Cannot locate types ");
            var6.append(Arrays.toString(var2));
            throw new IllegalArgumentException(var6.toString(), var4);
         } catch (UnmodifiableClassException var5) {
            var6 = new StringBuilder();
            var6.append("Cannot reset types ");
            var6.append(Arrays.toString(var2));
            throw new IllegalStateException(var6.toString(), var5);
         }
      }

      return this;
   }

   public ClassReloadingStrategy reset(Class<?>... var1) throws IOException {
      ClassReloadingStrategy var2;
      if (var1.length == 0) {
         var2 = this;
      } else {
         var2 = this.reset(ClassFileLocator.ForClassLoader.of(var1[0].getClassLoader()), var1);
      }

      return var2;
   }

   protected interface BootstrapInjection {
      ClassInjector make(Instrumentation var1);

      public static enum Disabled implements BootstrapInjection {
         private static final Disabled[] $VALUES;
         INSTANCE;

         static {
            Disabled var0 = new Disabled("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Disabled[]{var0};
         }

         public ClassInjector make(Instrumentation var1) {
            throw new IllegalStateException("Bootstrap injection is not enabled");
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Enabled implements BootstrapInjection {
         private final File folder;

         protected Enabled(File var1) {
            this.folder = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.folder.equals(((Enabled)var1).folder);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.folder.hashCode();
         }

         public ClassInjector make(Instrumentation var1) {
            return ClassInjector.UsingInstrumentation.of(this.folder, ClassInjector.UsingInstrumentation.Target.BOOTSTRAP, var1);
         }
      }
   }

   @JavaDispatcher.Proxied("java.lang.instrument.Instrumentation")
   protected interface Dispatcher {
      @JavaDispatcher.Proxied("addTransformer")
      void addTransformer(Instrumentation var1, ClassFileTransformer var2, boolean var3);

      @JavaDispatcher.Proxied("isModifiableClass")
      boolean isModifiableClass(Instrumentation var1, Class<?> var2);

      @JavaDispatcher.Proxied("isRetransformClassesSupported")
      boolean isRetransformClassesSupported(Instrumentation var1);

      @JavaDispatcher.Proxied("retransformClasses")
      void retransformClasses(Instrumentation var1, Class<?>[] var2) throws UnmodifiableClassException;
   }

   public static enum Strategy {
      private static final Strategy[] $VALUES;
      @AlwaysNull
      private static final byte[] NO_REDEFINITION;
      private static final boolean REDEFINE_CLASSES = true;
      REDEFINITION,
      RETRANSFORMATION;

      private final boolean redefinition;

      static {
         Strategy var1 = new Strategy("REDEFINITION", 0, true) {
            protected void apply(Instrumentation var1, Map<Class<?>, ClassDefinition> var2) throws UnmodifiableClassException, ClassNotFoundException {
               var1.redefineClasses((ClassDefinition[])var2.values().toArray(new ClassDefinition[0]));
            }

            public void reset(Instrumentation var1, ClassFileLocator var2, List<Class<?>> var3) throws IOException, UnmodifiableClassException, ClassNotFoundException {
               HashMap var4 = new HashMap(var3.size());
               Iterator var5 = var3.iterator();

               while(var5.hasNext()) {
                  Class var6 = (Class)var5.next();
                  var4.put(var6, new ClassDefinition(var6, var2.locate(TypeDescription.ForLoadedType.getName(var6)).resolve()));
               }

               this.apply(var1, var4);
            }

            protected Strategy validate(Instrumentation var1) {
               if (var1.isRedefineClassesSupported()) {
                  return this;
               } else {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Does not support redefinition: ");
                  var2.append(var1);
                  throw new IllegalArgumentException(var2.toString());
               }
            }
         };
         REDEFINITION = var1;
         Strategy var0 = new Strategy("RETRANSFORMATION", 1, false) {
            protected void apply(Instrumentation var1, Map<Class<?>, ClassDefinition> var2) throws UnmodifiableClassException {
               ClassRedefinitionTransformer var3 = new ClassRedefinitionTransformer(var2);
               synchronized(this){}

               label234: {
                  Throwable var10000;
                  boolean var10001;
                  label229: {
                     try {
                        ClassReloadingStrategy.DISPATCHER.addTransformer(var1, var3, true);
                     } catch (Throwable var31) {
                        var10000 = var31;
                        var10001 = false;
                        break label229;
                     }

                     try {
                        ClassReloadingStrategy.DISPATCHER.retransformClasses(var1, (Class[])var2.keySet().toArray(new Class[0]));
                        break label234;
                     } finally {
                        label223:
                        try {
                           var1.removeTransformer(var3);
                        } catch (Throwable var29) {
                           var10000 = var29;
                           var10001 = false;
                           break label223;
                        }
                     }
                  }

                  while(true) {
                     Throwable var32 = var10000;

                     try {
                        throw var32;
                     } catch (Throwable var28) {
                        var10000 = var28;
                        var10001 = false;
                        continue;
                     }
                  }
               }

               var3.assertTransformation();
            }

            public void reset(Instrumentation var1, ClassFileLocator var2, List<Class<?>> var3) throws UnmodifiableClassException, ClassNotFoundException {
               Iterator var4 = var3.iterator();

               Class var8;
               do {
                  if (!var4.hasNext()) {
                     ClassReloadingStrategy.DISPATCHER.addTransformer(var1, ClassReloadingStrategy.Strategy.ClassResettingTransformer.INSTANCE, true);

                     try {
                        ClassReloadingStrategy.DISPATCHER.retransformClasses(var1, (Class[])var3.toArray(new Class[0]));
                     } finally {
                        var1.removeTransformer(ClassReloadingStrategy.Strategy.ClassResettingTransformer.INSTANCE);
                     }

                     return;
                  }

                  var8 = (Class)var4.next();
               } while(ClassReloadingStrategy.DISPATCHER.isModifiableClass(var1, var8));

               StringBuilder var7 = new StringBuilder();
               var7.append("Cannot modify type: ");
               var7.append(var8);
               throw new IllegalArgumentException(var7.toString());
            }

            protected Strategy validate(Instrumentation var1) {
               if (ClassReloadingStrategy.DISPATCHER.isRetransformClassesSupported(var1)) {
                  return this;
               } else {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Does not support retransformation: ");
                  var2.append(var1);
                  throw new IllegalArgumentException(var2.toString());
               }
            }
         };
         RETRANSFORMATION = var0;
         $VALUES = new Strategy[]{var1, var0};
         NO_REDEFINITION = null;
      }

      private Strategy(boolean var3) {
         this.redefinition = var3;
      }

      // $FF: synthetic method
      Strategy(boolean var3, Object var4) {
         this(var3);
      }

      protected abstract void apply(Instrumentation var1, Map<Class<?>, ClassDefinition> var2) throws UnmodifiableClassException, ClassNotFoundException;

      public boolean isRedefinition() {
         return this.redefinition;
      }

      public abstract void reset(Instrumentation var1, ClassFileLocator var2, List<Class<?>> var3) throws IOException, UnmodifiableClassException, ClassNotFoundException;

      protected abstract Strategy validate(Instrumentation var1);

      protected static class ClassRedefinitionTransformer implements ClassFileTransformer {
         private final Map<Class<?>, ClassDefinition> redefinedClasses;

         protected ClassRedefinitionTransformer(Map<Class<?>, ClassDefinition> var1) {
            this.redefinedClasses = var1;
         }

         public void assertTransformation() {
            if (!this.redefinedClasses.isEmpty()) {
               StringBuilder var1 = new StringBuilder();
               var1.append("Could not transform: ");
               var1.append(this.redefinedClasses.keySet());
               throw new IllegalStateException(var1.toString());
            }
         }

         @MaybeNull
         public byte[] transform(@MaybeNull ClassLoader var1, @MaybeNull String var2, @MaybeNull Class<?> var3, ProtectionDomain var4, byte[] var5) {
            if (var2 == null) {
               return ClassReloadingStrategy.Strategy.NO_REDEFINITION;
            } else {
               ClassDefinition var6 = (ClassDefinition)this.redefinedClasses.remove(var3);
               byte[] var7;
               if (var6 == null) {
                  var7 = ClassReloadingStrategy.Strategy.NO_REDEFINITION;
               } else {
                  var7 = var6.getDefinitionClassFile();
               }

               return var7;
            }
         }
      }

      protected static enum ClassResettingTransformer implements ClassFileTransformer {
         private static final ClassResettingTransformer[] $VALUES;
         INSTANCE;

         static {
            ClassResettingTransformer var0 = new ClassResettingTransformer("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ClassResettingTransformer[]{var0};
         }

         @MaybeNull
         public byte[] transform(@MaybeNull ClassLoader var1, @MaybeNull String var2, @MaybeNull Class<?> var3, ProtectionDomain var4, byte[] var5) {
            return ClassReloadingStrategy.Strategy.NO_REDEFINITION;
         }
      }
   }
}
