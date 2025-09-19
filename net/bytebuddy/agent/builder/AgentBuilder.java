package net.bytebuddy.agent.builder;

import java.io.File;
import java.io.PrintStream;
import java.lang.instrument.ClassDefinition;
import java.lang.instrument.ClassFileTransformer;
import java.lang.instrument.IllegalClassFormatException;
import java.lang.instrument.Instrumentation;
import java.lang.instrument.UnmodifiableClassException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.asm.Advice;
import net.bytebuddy.asm.AsmVisitorWrapper;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.EntryPoint;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.build.Plugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.PackageDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.NexusAccessor;
import net.bytebuddy.dynamic.TypeResolutionStrategy;
import net.bytebuddy.dynamic.VisibilityBridgeStrategy;
import net.bytebuddy.dynamic.loading.ClassInjector;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.dynamic.loading.ClassReloadingStrategy;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.dynamic.scaffold.inline.MethodNameTransformer;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.LoadedTypeInitializer;
import net.bytebuddy.implementation.MethodCall;
import net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.implementation.bytecode.constant.TextConstant;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.ConstantDynamic;
import net.bytebuddy.jar.asm.Handle;
import net.bytebuddy.jar.asm.Label;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.jar.asm.Opcodes;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.matcher.LatentMatcher;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.JavaModule;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.dispatcher.JavaDispatcher;
import net.bytebuddy.utility.nullability.AlwaysNull;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface AgentBuilder {
   AgentBuilder assureReadEdgeFromAndTo(Instrumentation var1, Collection<? extends JavaModule> var2);

   AgentBuilder assureReadEdgeFromAndTo(Instrumentation var1, Class<?>... var2);

   AgentBuilder assureReadEdgeFromAndTo(Instrumentation var1, JavaModule... var2);

   AgentBuilder assureReadEdgeTo(Instrumentation var1, Collection<? extends JavaModule> var2);

   AgentBuilder assureReadEdgeTo(Instrumentation var1, Class<?>... var2);

   AgentBuilder assureReadEdgeTo(Instrumentation var1, JavaModule... var2);

   AgentBuilder disableClassFormatChanges();

   AgentBuilder disableNativeMethodPrefix();

   AgentBuilder enableNativeMethodPrefix(String var1);

   Ignored ignore(RawMatcher var1);

   Ignored ignore(ElementMatcher<? super TypeDescription> var1);

   Ignored ignore(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2);

   Ignored ignore(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3);

   ResettableClassFileTransformer installOn(Instrumentation var1);

   ResettableClassFileTransformer installOnByteBuddyAgent();

   ClassFileTransformer makeRaw();

   ResettableClassFileTransformer patchOn(Instrumentation var1, ResettableClassFileTransformer var2);

   ResettableClassFileTransformer patchOn(Instrumentation var1, ResettableClassFileTransformer var2, PatchMode var3);

   ResettableClassFileTransformer patchOnByteBuddyAgent(ResettableClassFileTransformer var1);

   ResettableClassFileTransformer patchOnByteBuddyAgent(ResettableClassFileTransformer var1, PatchMode var2);

   Identified.Narrowable type(RawMatcher var1);

   Identified.Narrowable type(ElementMatcher<? super TypeDescription> var1);

   Identified.Narrowable type(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2);

   Identified.Narrowable type(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3);

   AgentBuilder warmUp(Collection<Class<?>> var1);

   AgentBuilder warmUp(Class<?>... var1);

   RedefinitionListenable.WithoutBatchStrategy with(RedefinitionStrategy var1);

   AgentBuilder with(ByteBuddy var1);

   AgentBuilder with(CircularityLock var1);

   AgentBuilder with(ClassFileBufferStrategy var1);

   AgentBuilder with(DescriptionStrategy var1);

   AgentBuilder with(FallbackStrategy var1);

   AgentBuilder with(InitializationStrategy var1);

   AgentBuilder with(InjectionStrategy var1);

   AgentBuilder with(InstallationListener var1);

   AgentBuilder with(LambdaInstrumentationStrategy var1);

   AgentBuilder with(Listener var1);

   AgentBuilder with(LocationStrategy var1);

   AgentBuilder with(PoolStrategy var1);

   AgentBuilder with(TransformerDecorator var1);

   AgentBuilder with(TypeStrategy var1);

   AgentBuilder with(ClassFileLocator var1);

   public interface CircularityLock {
      boolean acquire();

      void release();

      public static class Default implements CircularityLock {
         private final ConcurrentMap<Thread, Boolean> threads = new ConcurrentHashMap();

         public boolean acquire() {
            ConcurrentMap var2 = this.threads;
            Thread var3 = Thread.currentThread();
            boolean var1 = true;
            if (var2.putIfAbsent(var3, true) != null) {
               var1 = false;
            }

            return var1;
         }

         protected boolean isLocked() {
            return this.threads.containsKey(Thread.currentThread());
         }

         public void release() {
            this.threads.remove(Thread.currentThread());
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Global implements CircularityLock {
         private final Lock lock;
         private final long time;
         private final TimeUnit timeUnit;

         public Global() {
            this(0L, TimeUnit.MILLISECONDS);
         }

         public Global(long var1, TimeUnit var3) {
            this.lock = new ReentrantLock();
            this.time = var1;
            this.timeUnit = var3;
         }

         public boolean acquire() {
            boolean var10001;
            long var2;
            try {
               var2 = this.time;
            } catch (InterruptedException var8) {
               var10001 = false;
               return false;
            }

            boolean var1;
            if (var2 == 0L) {
               try {
                  var1 = this.lock.tryLock();
               } catch (InterruptedException var7) {
                  var10001 = false;
                  return false;
               }
            } else {
               try {
                  var1 = this.lock.tryLock(var2, this.timeUnit);
               } catch (InterruptedException var6) {
                  var10001 = false;
                  return false;
               }
            }

            try {
               return var1;
            } catch (InterruptedException var5) {
               var10001 = false;
               return false;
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
               long var2 = this.time;
               Global var4 = (Global)var1;
               if (var2 != var4.time) {
                  return false;
               } else if (!this.timeUnit.equals(var4.timeUnit)) {
                  return false;
               } else {
                  return this.lock.equals(var4.lock);
               }
            }
         }

         public int hashCode() {
            int var1 = this.getClass().hashCode();
            int var2 = this.lock.hashCode();
            long var3 = this.time;
            return ((var1 * 31 + var2) * 31 + (int)(var3 ^ var3 >>> 32)) * 31 + this.timeUnit.hashCode();
         }

         public void release() {
            this.lock.unlock();
         }
      }

      public static enum Inactive implements CircularityLock {
         private static final Inactive[] $VALUES;
         INSTANCE;

         static {
            Inactive var0 = new Inactive("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Inactive[]{var0};
         }

         public boolean acquire() {
            return true;
         }

         public void release() {
         }
      }
   }

   public interface ClassFileBufferStrategy {
      ClassFileLocator resolve(String var1, byte[] var2, @MaybeNull ClassLoader var3, @MaybeNull JavaModule var4, ProtectionDomain var5);

      TypePool typePool(PoolStrategy var1, ClassFileLocator var2, @MaybeNull ClassLoader var3, String var4);

      public static enum Default implements ClassFileBufferStrategy {
         private static final Default[] $VALUES;
         DISCARDING,
         RETAINING;

         static {
            Default var1 = new Default("RETAINING", 0) {
               public ClassFileLocator resolve(String var1, byte[] var2, @MaybeNull ClassLoader var3, @MaybeNull JavaModule var4, ProtectionDomain var5) {
                  return ClassFileLocator.Simple.of(var1, var2);
               }

               public TypePool typePool(PoolStrategy var1, ClassFileLocator var2, @MaybeNull ClassLoader var3, String var4) {
                  return var1.typePool(var2, var3, var4);
               }
            };
            RETAINING = var1;
            Default var0 = new Default("DISCARDING", 1) {
               public ClassFileLocator resolve(String var1, byte[] var2, @MaybeNull ClassLoader var3, @MaybeNull JavaModule var4, ProtectionDomain var5) {
                  return ClassFileLocator.NoOp.INSTANCE;
               }

               public TypePool typePool(PoolStrategy var1, ClassFileLocator var2, @MaybeNull ClassLoader var3, String var4) {
                  return var1.typePool(var2, var3);
               }
            };
            DISCARDING = var0;
            $VALUES = new Default[]{var1, var0};
         }

         private Default() {
         }

         // $FF: synthetic method
         Default(Object var3) {
            this();
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Default implements AgentBuilder {
      private static final boolean ACCESS_CONTROLLER;
      private static final CircularityLock DEFAULT_LOCK;
      private static final Dispatcher DISPATCHER;
      private static final String INSTALLER_GETTER = "getInstrumentation";
      private static final String INSTALLER_TYPE = "net.bytebuddy.agent.Installer";
      @AlwaysNull
      private static final Class<?> NOT_PREVIOUSLY_DEFINED;
      @AlwaysNull
      private static final byte[] NO_TRANSFORMATION;
      protected final ByteBuddy byteBuddy;
      protected final CircularityLock circularityLock;
      protected final ClassFileBufferStrategy classFileBufferStrategy;
      protected final ClassFileLocator classFileLocator;
      protected final DescriptionStrategy descriptionStrategy;
      protected final FallbackStrategy fallbackStrategy;
      protected final RawMatcher ignoreMatcher;
      protected final InitializationStrategy initializationStrategy;
      protected final InjectionStrategy injectionStrategy;
      protected final InstallationListener installationListener;
      protected final LambdaInstrumentationStrategy lambdaInstrumentationStrategy;
      protected final Listener listener;
      protected final LocationStrategy locationStrategy;
      protected final NativeMethodStrategy nativeMethodStrategy;
      protected final PoolStrategy poolStrategy;
      protected final RedefinitionStrategy.BatchAllocator redefinitionBatchAllocator;
      protected final RedefinitionStrategy.DiscoveryStrategy redefinitionDiscoveryStrategy;
      protected final RedefinitionStrategy.Listener redefinitionListener;
      protected final RedefinitionStrategy.ResubmissionStrategy redefinitionResubmissionStrategy;
      protected final RedefinitionStrategy redefinitionStrategy;
      protected final List<Transformation> transformations;
      protected final TransformerDecorator transformerDecorator;
      protected final TypeStrategy typeStrategy;
      protected final WarmupStrategy warmupStrategy;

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

         NO_TRANSFORMATION = null;
         NOT_PREVIOUSLY_DEFINED = null;
         DISPATCHER = (Dispatcher)doPrivileged(JavaDispatcher.of(Dispatcher.class));
         DEFAULT_LOCK = new CircularityLock.Default();
      }

      public Default() {
         this(new ByteBuddy());
      }

      public Default(ByteBuddy var1) {
         this(var1, AgentBuilder.Listener.NoOp.INSTANCE, DEFAULT_LOCK, AgentBuilder.PoolStrategy.Default.FAST, AgentBuilder.TypeStrategy.Default.REBASE, AgentBuilder.LocationStrategy.ForClassLoader.STRONG, ClassFileLocator.NoOp.INSTANCE, AgentBuilder.Default.NativeMethodStrategy.Disabled.INSTANCE, AgentBuilder.Default.WarmupStrategy.NoOp.INSTANCE, AgentBuilder.TransformerDecorator.NoOp.INSTANCE, new InitializationStrategy.SelfInjection.Split(), AgentBuilder.RedefinitionStrategy.DISABLED, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy.SinglePass.INSTANCE, AgentBuilder.RedefinitionStrategy.BatchAllocator.ForTotal.INSTANCE, AgentBuilder.RedefinitionStrategy.Listener.NoOp.INSTANCE, AgentBuilder.RedefinitionStrategy.ResubmissionStrategy.Disabled.INSTANCE, AgentBuilder.InjectionStrategy.UsingReflection.INSTANCE, AgentBuilder.LambdaInstrumentationStrategy.DISABLED, AgentBuilder.DescriptionStrategy.Default.HYBRID, AgentBuilder.FallbackStrategy.ByThrowableType.ofOptionalTypes(), AgentBuilder.ClassFileBufferStrategy.Default.RETAINING, AgentBuilder.InstallationListener.NoOp.INSTANCE, new RawMatcher.Disjunction(new RawMatcher[]{new RawMatcher.ForElementMatchers(ElementMatchers.any(), ElementMatchers.isBootstrapClassLoader().or(ElementMatchers.isExtensionClassLoader())), new RawMatcher.ForElementMatchers(ElementMatchers.nameStartsWith("net.bytebuddy.").and(ElementMatchers.not(ElementMatchers.nameStartsWith("net.bytebuddy.renamed."))).or(ElementMatchers.nameStartsWith("sun.reflect.").or(ElementMatchers.nameStartsWith("jdk.internal.reflect."))).or(ElementMatchers.isSynthetic()))}), Collections.emptyList());
      }

      protected Default(ByteBuddy var1, Listener var2, CircularityLock var3, PoolStrategy var4, TypeStrategy var5, LocationStrategy var6, ClassFileLocator var7, NativeMethodStrategy var8, WarmupStrategy var9, TransformerDecorator var10, InitializationStrategy var11, RedefinitionStrategy var12, RedefinitionStrategy.DiscoveryStrategy var13, RedefinitionStrategy.BatchAllocator var14, RedefinitionStrategy.Listener var15, RedefinitionStrategy.ResubmissionStrategy var16, InjectionStrategy var17, LambdaInstrumentationStrategy var18, DescriptionStrategy var19, FallbackStrategy var20, ClassFileBufferStrategy var21, InstallationListener var22, RawMatcher var23, List<Transformation> var24) {
         this.byteBuddy = var1;
         this.listener = var2;
         this.circularityLock = var3;
         this.poolStrategy = var4;
         this.typeStrategy = var5;
         this.locationStrategy = var6;
         this.classFileLocator = var7;
         this.nativeMethodStrategy = var8;
         this.warmupStrategy = var9;
         this.transformerDecorator = var10;
         this.initializationStrategy = var11;
         this.redefinitionStrategy = var12;
         this.redefinitionDiscoveryStrategy = var13;
         this.redefinitionBatchAllocator = var14;
         this.redefinitionListener = var15;
         this.redefinitionResubmissionStrategy = var16;
         this.injectionStrategy = var17;
         this.lambdaInstrumentationStrategy = var18;
         this.descriptionStrategy = var19;
         this.fallbackStrategy = var20;
         this.classFileBufferStrategy = var21;
         this.installationListener = var22;
         this.ignoreMatcher = var23;
         this.transformations = var24;
      }

      private ResettableClassFileTransformer doInstall(Instrumentation var1, RawMatcher var2, PatchMode.Handler var3) {
         if (this.circularityLock.acquire()) {
            ResettableClassFileTransformer var92;
            label638: {
               Throwable var88;
               label637: {
                  Throwable var10000;
                  label636: {
                     boolean var10001;
                     RedefinitionStrategy.ResubmissionStrategy.Installation var93;
                     label635: {
                        label642: {
                           Listener var7;
                           try {
                              RedefinitionStrategy.ResubmissionStrategy var9 = this.redefinitionResubmissionStrategy;
                              PoolStrategy var6 = this.poolStrategy;
                              LocationStrategy var5 = this.locationStrategy;
                              DescriptionStrategy var10 = this.descriptionStrategy;
                              FallbackStrategy var8 = this.fallbackStrategy;
                              var7 = this.listener;
                              InstallationListener var12 = this.installationListener;
                              CircularityLock var11 = this.circularityLock;
                              Transformation.SimpleMatcher var4 = new Transformation.SimpleMatcher(this.ignoreMatcher, this.transformations);
                              var93 = var9.apply(var1, var6, var5, var10, var8, var7, var12, var11, var4, this.redefinitionStrategy, this.redefinitionBatchAllocator, this.redefinitionListener);
                              var92 = this.transformerDecorator.decorate(this.makeRaw(var93.getListener(), var93.getInstallationListener(), var93.getResubmissionEnforcer()));
                              var93.getInstallationListener().onBeforeInstall(var1, var92);
                           } catch (Throwable var87) {
                              var10000 = var87;
                              var10001 = false;
                              break label642;
                           }

                           label630: {
                              CircularityLock var13;
                              PoolStrategy var14;
                              LocationStrategy var15;
                              DescriptionStrategy var91;
                              RedefinitionStrategy var94;
                              RedefinitionStrategy.BatchAllocator var95;
                              LambdaInstrumentationStrategy var96;
                              RedefinitionStrategy.DiscoveryStrategy var97;
                              FallbackStrategy var98;
                              RedefinitionStrategy.Listener var99;
                              label629: {
                                 label628: {
                                    label627: {
                                       try {
                                          this.warmupStrategy.apply(var92, this.locationStrategy, this.redefinitionStrategy, this.circularityLock, var93.getInstallationListener());
                                          var3.onBeforeRegistration(var1);
                                          if (this.redefinitionStrategy.isRetransforming()) {
                                             DISPATCHER.addTransformer(var1, var92, true);
                                             break label627;
                                          }
                                       } catch (Throwable var86) {
                                          var10000 = var86;
                                          var10001 = false;
                                          break label628;
                                       }

                                       try {
                                          var1.addTransformer(var92);
                                       } catch (Throwable var85) {
                                          var10000 = var85;
                                          var10001 = false;
                                          break label628;
                                       }
                                    }

                                    label619:
                                    try {
                                       var3.onAfterRegistration(var1);
                                       this.nativeMethodStrategy.apply(var1, var92);
                                       this.lambdaInstrumentationStrategy.apply(this.byteBuddy, var1, var92);
                                       var94 = this.redefinitionStrategy;
                                       var14 = this.poolStrategy;
                                       var15 = this.locationStrategy;
                                       var91 = this.descriptionStrategy;
                                       var98 = this.fallbackStrategy;
                                       var97 = this.redefinitionDiscoveryStrategy;
                                       var96 = this.lambdaInstrumentationStrategy;
                                       var7 = var93.getListener();
                                       var99 = this.redefinitionListener;
                                       var95 = this.redefinitionBatchAllocator;
                                       var13 = this.circularityLock;
                                       break label629;
                                    } catch (Throwable var84) {
                                       var10000 = var84;
                                       var10001 = false;
                                       break label619;
                                    }
                                 }

                                 var2 = var10000;
                                 break label630;
                              }

                              label615:
                              try {
                                 var94.apply(var1, var14, var15, var91, var98, var97, var96, var7, var99, (RawMatcher)var2, var95, var13);
                                 break label635;
                              } finally {
                                 break label615;
                              }
                           }

                           Throwable var90;
                           try {
                              var90 = var93.getInstallationListener().onError(var1, var92, (Throwable)var2);
                           } catch (Throwable var82) {
                              var10000 = var82;
                              var10001 = false;
                              break label636;
                           }

                           if (var90 == null) {
                              break label635;
                           }

                           label604:
                           try {
                              var1.removeTransformer(var92);
                              IllegalStateException var89 = new IllegalStateException("Could not install class file transformer", var90);
                              throw var89;
                           } catch (Throwable var80) {
                              var10000 = var80;
                              var10001 = false;
                              break label604;
                           }
                        }

                        var88 = var10000;
                        break label637;
                     }

                     label606:
                     try {
                        var93.getInstallationListener().onInstall(var1, var92);
                        break label638;
                     } catch (Throwable var81) {
                        var10000 = var81;
                        var10001 = false;
                        break label606;
                     }
                  }

                  var88 = var10000;
               }

               this.circularityLock.release();
               throw var88;
            }

            this.circularityLock.release();
            return var92;
         } else {
            throw new IllegalStateException("Could not acquire the circularity lock upon installation.");
         }
      }

      @AccessControllerPlugin.Enhance
      private static <T> T doPrivileged(PrivilegedAction<T> var0) {
         return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
      }

      private ResettableClassFileTransformer makeRaw(Listener var1, InstallationListener var2, RedefinitionStrategy.ResubmissionEnforcer var3) {
         return AgentBuilder.Default.ExecutingTransformer.FACTORY.make(this.byteBuddy, var1, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.initializationStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, var2, this.ignoreMatcher, var3, this.transformations, this.circularityLock);
      }

      public static AgentBuilder of(List<? extends Plugin> var0) {
         return of((EntryPoint)EntryPoint.Default.REBASE, (List)var0);
      }

      public static AgentBuilder of(ClassFileVersion var0, List<? extends Plugin> var1) {
         return of(EntryPoint.Default.REBASE, var0, (List)var1);
      }

      public static AgentBuilder of(ClassFileVersion var0, Plugin... var1) {
         return of(var0, Arrays.asList(var1));
      }

      public static AgentBuilder of(EntryPoint var0, List<? extends Plugin> var1) {
         return of(var0, ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5), var1);
      }

      public static AgentBuilder of(EntryPoint var0, ClassFileVersion var1, List<? extends Plugin> var2) {
         Object var3 = (new Default(var0.byteBuddy(var1))).with((TypeStrategy)(new TypeStrategy.ForBuildEntryPoint(var0)));

         Plugin var5;
         for(Iterator var4 = var2.iterator(); var4.hasNext(); var3 = ((AgentBuilder)var3).type((ElementMatcher)var5).transform(new Transformer.ForBuildPlugin(var5))) {
            var5 = (Plugin)var4.next();
         }

         return (AgentBuilder)var3;
      }

      public static AgentBuilder of(EntryPoint var0, ClassFileVersion var1, Plugin... var2) {
         return of(var0, var1, Arrays.asList(var2));
      }

      public static AgentBuilder of(EntryPoint var0, Plugin... var1) {
         return of(var0, Arrays.asList(var1));
      }

      public static AgentBuilder of(Plugin... var0) {
         return of(Arrays.asList(var0));
      }

      private static Instrumentation resolveByteBuddyAgentInstrumentation() {
         RuntimeException var13;
         label36: {
            Exception var10000;
            label38: {
               JavaModule var0;
               Class var2;
               JavaModule var3;
               boolean var10001;
               try {
                  var2 = ClassLoader.getSystemClassLoader().loadClass("net.bytebuddy.agent.Installer");
                  var3 = JavaModule.ofType(AgentBuilder.class);
                  var0 = JavaModule.ofType(var2);
               } catch (RuntimeException var8) {
                  var13 = var8;
                  var10001 = false;
                  break label36;
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label38;
               }

               if (var3 != null) {
                  try {
                     if (!var3.canRead(var0)) {
                        Class var1 = Class.forName("java.lang.Module");
                        var1.getMethod("addReads", var1).invoke(var3.unwrap(), var0.unwrap());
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

      public AgentBuilder assureReadEdgeFromAndTo(Instrumentation var1, Collection<? extends JavaModule> var2) {
         return this.with((Listener)(new Listener.ModuleReadEdgeCompleting(var1, true, new HashSet(var2))));
      }

      public AgentBuilder assureReadEdgeFromAndTo(Instrumentation var1, Class<?>... var2) {
         Object var3;
         if (JavaModule.isSupported()) {
            var3 = this.with(AgentBuilder.Listener.ModuleReadEdgeCompleting.of(var1, true, var2));
         } else {
            var3 = this;
         }

         return (AgentBuilder)var3;
      }

      public AgentBuilder assureReadEdgeFromAndTo(Instrumentation var1, JavaModule... var2) {
         return this.assureReadEdgeFromAndTo(var1, (Collection)Arrays.asList(var2));
      }

      public AgentBuilder assureReadEdgeTo(Instrumentation var1, Collection<? extends JavaModule> var2) {
         return this.with((Listener)(new Listener.ModuleReadEdgeCompleting(var1, false, new HashSet(var2))));
      }

      public AgentBuilder assureReadEdgeTo(Instrumentation var1, Class<?>... var2) {
         Object var3;
         if (JavaModule.isSupported()) {
            var3 = this.with(AgentBuilder.Listener.ModuleReadEdgeCompleting.of(var1, false, var2));
         } else {
            var3 = this;
         }

         return (AgentBuilder)var3;
      }

      public AgentBuilder assureReadEdgeTo(Instrumentation var1, JavaModule... var2) {
         return this.assureReadEdgeTo(var1, (Collection)Arrays.asList(var2));
      }

      public AgentBuilder disableClassFormatChanges() {
         ByteBuddy var5 = this.byteBuddy.with(Implementation.Context.Disabled.Factory.INSTANCE);
         Listener var3 = this.listener;
         CircularityLock var4 = this.circularityLock;
         PoolStrategy var2 = this.poolStrategy;
         TypeStrategy.Default var1;
         if (this.typeStrategy == AgentBuilder.TypeStrategy.Default.DECORATE) {
            var1 = AgentBuilder.TypeStrategy.Default.DECORATE;
         } else {
            var1 = AgentBuilder.TypeStrategy.Default.REDEFINE_FROZEN;
         }

         return new Default(var5, var3, var4, var2, var1, this.locationStrategy, this.classFileLocator, AgentBuilder.Default.NativeMethodStrategy.Disabled.INSTANCE, this.warmupStrategy, this.transformerDecorator, AgentBuilder.InitializationStrategy.NoOp.INSTANCE, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder disableNativeMethodPrefix() {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, AgentBuilder.Default.NativeMethodStrategy.Disabled.INSTANCE, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder enableNativeMethodPrefix(String var1) {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, AgentBuilder.Default.NativeMethodStrategy.ForPrefix.of(var1), this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            RedefinitionStrategy var2 = this.redefinitionStrategy;
            Default var3 = (Default)var1;
            if (!var2.equals(var3.redefinitionStrategy)) {
               return false;
            } else if (!this.lambdaInstrumentationStrategy.equals(var3.lambdaInstrumentationStrategy)) {
               return false;
            } else if (!this.byteBuddy.equals(var3.byteBuddy)) {
               return false;
            } else if (!this.listener.equals(var3.listener)) {
               return false;
            } else if (!this.circularityLock.equals(var3.circularityLock)) {
               return false;
            } else if (!this.poolStrategy.equals(var3.poolStrategy)) {
               return false;
            } else if (!this.typeStrategy.equals(var3.typeStrategy)) {
               return false;
            } else if (!this.locationStrategy.equals(var3.locationStrategy)) {
               return false;
            } else if (!this.classFileLocator.equals(var3.classFileLocator)) {
               return false;
            } else if (!this.nativeMethodStrategy.equals(var3.nativeMethodStrategy)) {
               return false;
            } else if (!this.warmupStrategy.equals(var3.warmupStrategy)) {
               return false;
            } else if (!this.transformerDecorator.equals(var3.transformerDecorator)) {
               return false;
            } else if (!this.initializationStrategy.equals(var3.initializationStrategy)) {
               return false;
            } else if (!this.redefinitionDiscoveryStrategy.equals(var3.redefinitionDiscoveryStrategy)) {
               return false;
            } else if (!this.redefinitionBatchAllocator.equals(var3.redefinitionBatchAllocator)) {
               return false;
            } else if (!this.redefinitionListener.equals(var3.redefinitionListener)) {
               return false;
            } else if (!this.redefinitionResubmissionStrategy.equals(var3.redefinitionResubmissionStrategy)) {
               return false;
            } else if (!this.injectionStrategy.equals(var3.injectionStrategy)) {
               return false;
            } else if (!this.descriptionStrategy.equals(var3.descriptionStrategy)) {
               return false;
            } else if (!this.fallbackStrategy.equals(var3.fallbackStrategy)) {
               return false;
            } else if (!this.classFileBufferStrategy.equals(var3.classFileBufferStrategy)) {
               return false;
            } else if (!this.installationListener.equals(var3.installationListener)) {
               return false;
            } else if (!this.ignoreMatcher.equals(var3.ignoreMatcher)) {
               return false;
            } else {
               return this.transformations.equals(var3.transformations);
            }
         }
      }

      public int hashCode() {
         return (((((((((((((((((((((((this.getClass().hashCode() * 31 + this.byteBuddy.hashCode()) * 31 + this.listener.hashCode()) * 31 + this.circularityLock.hashCode()) * 31 + this.poolStrategy.hashCode()) * 31 + this.typeStrategy.hashCode()) * 31 + this.locationStrategy.hashCode()) * 31 + this.classFileLocator.hashCode()) * 31 + this.nativeMethodStrategy.hashCode()) * 31 + this.warmupStrategy.hashCode()) * 31 + this.transformerDecorator.hashCode()) * 31 + this.initializationStrategy.hashCode()) * 31 + this.redefinitionStrategy.hashCode()) * 31 + this.redefinitionDiscoveryStrategy.hashCode()) * 31 + this.redefinitionBatchAllocator.hashCode()) * 31 + this.redefinitionListener.hashCode()) * 31 + this.redefinitionResubmissionStrategy.hashCode()) * 31 + this.injectionStrategy.hashCode()) * 31 + this.lambdaInstrumentationStrategy.hashCode()) * 31 + this.descriptionStrategy.hashCode()) * 31 + this.fallbackStrategy.hashCode()) * 31 + this.classFileBufferStrategy.hashCode()) * 31 + this.installationListener.hashCode()) * 31 + this.ignoreMatcher.hashCode()) * 31 + this.transformations.hashCode();
      }

      public Ignored ignore(RawMatcher var1) {
         return new Ignoring(this, var1);
      }

      public Ignored ignore(ElementMatcher<? super TypeDescription> var1) {
         return this.ignore(var1, ElementMatchers.any());
      }

      public Ignored ignore(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2) {
         return this.ignore(var1, var2, ElementMatchers.any());
      }

      public Ignored ignore(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3) {
         return this.ignore((RawMatcher)(new RawMatcher.ForElementMatchers(var1, var2, ElementMatchers.not(ElementMatchers.supportsModules()).or(var3))));
      }

      public ResettableClassFileTransformer installOn(Instrumentation var1) {
         return this.doInstall(var1, new Transformation.SimpleMatcher(this.ignoreMatcher, this.transformations), AgentBuilder.PatchMode.Handler.NoOp.INSTANCE);
      }

      public ResettableClassFileTransformer installOnByteBuddyAgent() {
         return this.installOn(resolveByteBuddyAgentInstrumentation());
      }

      public ResettableClassFileTransformer makeRaw() {
         return this.makeRaw(this.listener, AgentBuilder.InstallationListener.NoOp.INSTANCE, AgentBuilder.RedefinitionStrategy.ResubmissionEnforcer.Disabled.INSTANCE);
      }

      public ResettableClassFileTransformer patchOn(Instrumentation var1, ResettableClassFileTransformer var2) {
         return this.patchOn(var1, var2, AgentBuilder.PatchMode.OVERLAP);
      }

      public ResettableClassFileTransformer patchOn(Instrumentation var1, ResettableClassFileTransformer var2, PatchMode var3) {
         return this.doInstall(var1, new Transformation.DifferentialMatcher(this.ignoreMatcher, this.transformations, var2), var3.toHandler(var2));
      }

      public ResettableClassFileTransformer patchOnByteBuddyAgent(ResettableClassFileTransformer var1) {
         return this.patchOnByteBuddyAgent(var1, AgentBuilder.PatchMode.OVERLAP);
      }

      public ResettableClassFileTransformer patchOnByteBuddyAgent(ResettableClassFileTransformer var1, PatchMode var2) {
         return this.patchOn(resolveByteBuddyAgentInstrumentation(), var1, var2);
      }

      public Identified.Narrowable type(RawMatcher var1) {
         return new Transforming(this, var1, Collections.emptyList(), false);
      }

      public Identified.Narrowable type(ElementMatcher<? super TypeDescription> var1) {
         return this.type(var1, ElementMatchers.any());
      }

      public Identified.Narrowable type(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2) {
         return this.type(var1, var2, ElementMatchers.any());
      }

      public Identified.Narrowable type(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3) {
         return this.type((RawMatcher)(new RawMatcher.ForElementMatchers(var1, var2, ElementMatchers.not(ElementMatchers.supportsModules()).or(var3))));
      }

      public AgentBuilder warmUp(Collection<Class<?>> var1) {
         if (var1.isEmpty()) {
            return this;
         } else {
            Iterator var3 = var1.iterator();

            Class var2;
            do {
               if (!var3.hasNext()) {
                  return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy.with(var1), this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
               }

               var2 = (Class)var3.next();
            } while(!var2.isPrimitive() && !var2.isArray());

            StringBuilder var4 = new StringBuilder();
            var4.append("Cannot warm up primitive or array type: ");
            var4.append(var2);
            throw new IllegalArgumentException(var4.toString());
         }
      }

      public AgentBuilder warmUp(Class<?>... var1) {
         return this.warmUp((Collection)Arrays.asList(var1));
      }

      public RedefinitionListenable.WithoutBatchStrategy with(RedefinitionStrategy var1) {
         return new Redefining(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, var1, AgentBuilder.RedefinitionStrategy.DiscoveryStrategy.SinglePass.INSTANCE, AgentBuilder.RedefinitionStrategy.BatchAllocator.ForTotal.INSTANCE, AgentBuilder.RedefinitionStrategy.Listener.NoOp.INSTANCE, AgentBuilder.RedefinitionStrategy.ResubmissionStrategy.Disabled.INSTANCE, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(ByteBuddy var1) {
         return new Default(var1, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(CircularityLock var1) {
         return new Default(this.byteBuddy, this.listener, var1, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(ClassFileBufferStrategy var1) {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, var1, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(DescriptionStrategy var1) {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, var1, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(FallbackStrategy var1) {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, var1, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(InitializationStrategy var1) {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, var1, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(InjectionStrategy var1) {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, var1, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(InstallationListener var1) {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, new InstallationListener.Compound(new InstallationListener[]{this.installationListener, var1}), this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(LambdaInstrumentationStrategy var1) {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, var1, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(Listener var1) {
         return new Default(this.byteBuddy, new Listener.Compound(new Listener[]{this.listener, var1}), this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(LocationStrategy var1) {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, var1, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(PoolStrategy var1) {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, var1, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(TransformerDecorator var1) {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, new TransformerDecorator.Compound(new TransformerDecorator[]{this.transformerDecorator, var1}), this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(TypeStrategy var1) {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, var1, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      public AgentBuilder with(ClassFileLocator var1) {
         return new Default(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, new ClassFileLocator.Compound(new ClassFileLocator[]{this.classFileLocator, var1}), this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
      }

      protected abstract static class Delegator implements AgentBuilder {
         public AgentBuilder assureReadEdgeFromAndTo(Instrumentation var1, Collection<? extends JavaModule> var2) {
            return this.materialize().assureReadEdgeFromAndTo(var1, var2);
         }

         public AgentBuilder assureReadEdgeFromAndTo(Instrumentation var1, Class<?>... var2) {
            return this.materialize().assureReadEdgeFromAndTo(var1, var2);
         }

         public AgentBuilder assureReadEdgeFromAndTo(Instrumentation var1, JavaModule... var2) {
            return this.materialize().assureReadEdgeFromAndTo(var1, var2);
         }

         public AgentBuilder assureReadEdgeTo(Instrumentation var1, Collection<? extends JavaModule> var2) {
            return this.materialize().assureReadEdgeTo(var1, var2);
         }

         public AgentBuilder assureReadEdgeTo(Instrumentation var1, Class<?>... var2) {
            return this.materialize().assureReadEdgeTo(var1, var2);
         }

         public AgentBuilder assureReadEdgeTo(Instrumentation var1, JavaModule... var2) {
            return this.materialize().assureReadEdgeTo(var1, var2);
         }

         public AgentBuilder disableClassFormatChanges() {
            return this.materialize().disableClassFormatChanges();
         }

         public AgentBuilder disableNativeMethodPrefix() {
            return this.materialize().disableNativeMethodPrefix();
         }

         public AgentBuilder enableNativeMethodPrefix(String var1) {
            return this.materialize().enableNativeMethodPrefix(var1);
         }

         public Ignored ignore(RawMatcher var1) {
            return this.materialize().ignore(var1);
         }

         public Ignored ignore(ElementMatcher<? super TypeDescription> var1) {
            return this.materialize().ignore(var1);
         }

         public Ignored ignore(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2) {
            return this.materialize().ignore(var1, var2);
         }

         public Ignored ignore(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3) {
            return this.materialize().ignore(var1, var2, var3);
         }

         public ResettableClassFileTransformer installOn(Instrumentation var1) {
            return this.materialize().installOn(var1);
         }

         public ResettableClassFileTransformer installOnByteBuddyAgent() {
            return this.materialize().installOnByteBuddyAgent();
         }

         public ClassFileTransformer makeRaw() {
            return this.materialize().makeRaw();
         }

         protected abstract AgentBuilder materialize();

         public ResettableClassFileTransformer patchOn(Instrumentation var1, ResettableClassFileTransformer var2) {
            return this.materialize().patchOn(var1, var2);
         }

         public ResettableClassFileTransformer patchOn(Instrumentation var1, ResettableClassFileTransformer var2, PatchMode var3) {
            return this.materialize().patchOn(var1, var2, var3);
         }

         public ResettableClassFileTransformer patchOnByteBuddyAgent(ResettableClassFileTransformer var1) {
            return this.materialize().patchOnByteBuddyAgent(var1);
         }

         public ResettableClassFileTransformer patchOnByteBuddyAgent(ResettableClassFileTransformer var1, PatchMode var2) {
            return this.materialize().patchOnByteBuddyAgent(var1, var2);
         }

         public Identified.Narrowable type(RawMatcher var1) {
            return this.materialize().type(var1);
         }

         public Identified.Narrowable type(ElementMatcher<? super TypeDescription> var1) {
            return this.materialize().type(var1);
         }

         public Identified.Narrowable type(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2) {
            return this.materialize().type(var1, var2);
         }

         public Identified.Narrowable type(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3) {
            return this.materialize().type(var1, var2, var3);
         }

         public AgentBuilder warmUp(Collection<Class<?>> var1) {
            return this.materialize().warmUp(var1);
         }

         public AgentBuilder warmUp(Class<?>... var1) {
            return this.materialize().warmUp(var1);
         }

         public RedefinitionListenable.WithoutBatchStrategy with(RedefinitionStrategy var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(ByteBuddy var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(CircularityLock var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(ClassFileBufferStrategy var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(DescriptionStrategy var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(FallbackStrategy var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(InitializationStrategy var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(InjectionStrategy var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(InstallationListener var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(LambdaInstrumentationStrategy var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(Listener var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(LocationStrategy var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(PoolStrategy var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(TransformerDecorator var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(TypeStrategy var1) {
            return this.materialize().with(var1);
         }

         public AgentBuilder with(ClassFileLocator var1) {
            return this.materialize().with(var1);
         }

         protected abstract static class Matchable<S extends Matchable<S>> extends Delegator implements Matchable<S> {
            public S and(ElementMatcher<? super TypeDescription> var1) {
               return this.and(var1, ElementMatchers.any());
            }

            public S and(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2) {
               return this.and(var1, var2, ElementMatchers.any());
            }

            public S and(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3) {
               return this.and(new RawMatcher.ForElementMatchers(var1, var2, var3));
            }

            public S or(ElementMatcher<? super TypeDescription> var1) {
               return this.or(var1, ElementMatchers.any());
            }

            public S or(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2) {
               return this.or(var1, var2, ElementMatchers.any());
            }

            public S or(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3) {
               return this.or(new RawMatcher.ForElementMatchers(var1, var2, var3));
            }
         }
      }

      @JavaDispatcher.Proxied("java.lang.instrument.Instrumentation")
      protected interface Dispatcher {
         @JavaDispatcher.Proxied("addTransformer")
         void addTransformer(Instrumentation var1, ClassFileTransformer var2, boolean var3);

         @JavaDispatcher.Defaults
         @JavaDispatcher.Proxied("isNativeMethodPrefixSupported")
         boolean isNativeMethodPrefixSupported(Instrumentation var1);

         @JavaDispatcher.Proxied("setNativeMethodPrefix")
         void setNativeMethodPrefix(Instrumentation var1, ClassFileTransformer var2, String var3);
      }

      protected static class ExecutingTransformer extends ResettableClassFileTransformer.AbstractBase {
         private static final boolean ACCESS_CONTROLLER;
         protected static final Factory FACTORY;
         @MaybeNull
         private final Object accessControlContext;
         private final ByteBuddy byteBuddy;
         private final CircularityLock circularityLock;
         private final ClassFileBufferStrategy classFileBufferStrategy;
         private final ClassFileLocator classFileLocator;
         private final DescriptionStrategy descriptionStrategy;
         private final FallbackStrategy fallbackStrategy;
         private final RawMatcher ignoreMatcher;
         private final InitializationStrategy initializationStrategy;
         private final InjectionStrategy injectionStrategy;
         private final InstallationListener installationListener;
         private final LambdaInstrumentationStrategy lambdaInstrumentationStrategy;
         private final Listener listener;
         private final LocationStrategy locationStrategy;
         private final NativeMethodStrategy nativeMethodStrategy;
         private final PoolStrategy poolStrategy;
         private final RedefinitionStrategy.ResubmissionEnforcer resubmissionEnforcer;
         private final List<Transformation> transformations;
         private final TypeStrategy typeStrategy;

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

            FACTORY = (Factory)AgentBuilder.Default.doPrivileged(AgentBuilder.Default.ExecutingTransformer.Factory.CreationAction.INSTANCE);
         }

         public ExecutingTransformer(ByteBuddy var1, Listener var2, PoolStrategy var3, TypeStrategy var4, LocationStrategy var5, ClassFileLocator var6, NativeMethodStrategy var7, InitializationStrategy var8, InjectionStrategy var9, LambdaInstrumentationStrategy var10, DescriptionStrategy var11, FallbackStrategy var12, ClassFileBufferStrategy var13, InstallationListener var14, RawMatcher var15, RedefinitionStrategy.ResubmissionEnforcer var16, List<Transformation> var17, CircularityLock var18) {
            this.byteBuddy = var1;
            this.typeStrategy = var4;
            this.poolStrategy = var3;
            this.locationStrategy = var5;
            this.classFileLocator = var6;
            this.listener = var2;
            this.nativeMethodStrategy = var7;
            this.initializationStrategy = var8;
            this.injectionStrategy = var9;
            this.lambdaInstrumentationStrategy = var10;
            this.descriptionStrategy = var11;
            this.fallbackStrategy = var12;
            this.classFileBufferStrategy = var13;
            this.installationListener = var14;
            this.ignoreMatcher = var15;
            this.resubmissionEnforcer = var16;
            this.transformations = var17;
            this.circularityLock = var18;
            this.accessControlContext = getContext();
         }

         @AccessControllerPlugin.Enhance
         private static <T> T doPrivileged(PrivilegedAction<T> var0, @MaybeNull Object var1) {
            return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0, (AccessControlContext)var1) : var0.run();
         }

         @MaybeNull
         private byte[] doTransform(@MaybeNull JavaModule var1, @MaybeNull ClassLoader var2, String var3, @MaybeNull Class<?> var4, boolean var5, ProtectionDomain var6, TypePool var7, ClassFileLocator var8) {
            TypeDescription var9 = this.descriptionStrategy.apply(var3, var4, var7, this.circularityLock, var2, var1);
            ArrayList var10 = new ArrayList();
            if (!this.ignoreMatcher.matches(var9, var2, var1, var4, var6)) {
               Iterator var11 = this.transformations.iterator();

               while(var11.hasNext()) {
                  Transformation var12 = (Transformation)var11.next();
                  if (var12.getMatcher().matches(var9, var2, var1, var4, var6)) {
                     var10.addAll(var12.getTransformers());
                     if (var12.isTerminal()) {
                        break;
                     }
                  }
               }
            }

            if (var10.isEmpty()) {
               this.listener.onIgnored(var9, var2, var1, var5);
               return AgentBuilder.Default.Transformation.NONE;
            } else {
               DynamicType.Builder var13 = this.typeStrategy.builder(var9, this.byteBuddy, var8, this.nativeMethodStrategy.resolve(), var2, var1, var6);
               InitializationStrategy.Dispatcher var14 = this.initializationStrategy.dispatcher();

               for(Iterator var16 = var10.iterator(); var16.hasNext(); var13 = ((Transformer)var16.next()).transform(var13, var9, var2, var1, var6)) {
               }

               DynamicType.Unloaded var15 = var14.apply(var13).make(TypeResolutionStrategy.Disabled.INSTANCE, var7);
               var14.register(var15, var2, var6, this.injectionStrategy);
               this.listener.onTransformation(var9, var2, var1, var5, var15);
               return var15.getBytes();
            }
         }

         @AccessControllerPlugin.Enhance
         @MaybeNull
         private static Object getContext() {
            return ACCESS_CONTROLLER ? AccessController.getContext() : null;
         }

         @MaybeNull
         private byte[] transform(@MaybeNull JavaModule var1, @MaybeNull ClassLoader var2, @MaybeNull String var3, @MaybeNull Class<?> var4, ProtectionDomain var5, byte[] var6) {
            if (var3 != null && this.lambdaInstrumentationStrategy.isInstrumented(var4)) {
               var3 = var3.replace('/', '.');

               boolean var7;
               Throwable var10000;
               boolean var10001;
               byte[] var121;
               Listener var123;
               try {
                  if (this.resubmissionEnforcer.isEnforced(var3, var2, var1, var4)) {
                     var121 = AgentBuilder.Default.NO_TRANSFORMATION;
                     return var121;
                  }
               } catch (Throwable var119) {
                  label1530: {
                     label1531: {
                        try {
                           var123 = this.listener;
                        } catch (Throwable var113) {
                           var10000 = var113;
                           var10001 = false;
                           break label1531;
                        }

                        if (var4 != null) {
                           var7 = true;
                        } else {
                           var7 = false;
                        }

                        label1484:
                        try {
                           var123.onDiscovery(var3, var2, var1, var7);
                           break label1530;
                        } catch (Throwable var112) {
                           var10000 = var112;
                           var10001 = false;
                           break label1484;
                        }
                     }

                     Throwable var8 = var10000;
                     var123 = this.listener;
                     if (var4 != null) {
                        var7 = true;
                     } else {
                        var7 = false;
                     }

                     var123.onError(var3, var2, var1, var7, var119);
                     throw var8;
                  }

                  var123 = this.listener;
                  if (var4 != null) {
                     var7 = true;
                  } else {
                     var7 = false;
                  }

                  var123.onError(var3, var2, var1, var7, var119);
                  StringBuilder var120 = new StringBuilder();
                  var120.append("Failed transformation of ");
                  var120.append(var3);
                  throw new IllegalStateException(var120.toString(), var119);
               }

               byte[] var130;
               label1532: {
                  label1533: {
                     Listener var126;
                     try {
                        var126 = this.listener;
                     } catch (Throwable var118) {
                        var10000 = var118;
                        var10001 = false;
                        break label1533;
                     }

                     if (var4 != null) {
                        var7 = true;
                     } else {
                        var7 = false;
                     }

                     TypePool var125;
                     ClassFileLocator.Compound var127;
                     try {
                        var126.onDiscovery(var3, var2, var1, var7);
                        var127 = new ClassFileLocator.Compound(new ClassFileLocator[]{this.classFileBufferStrategy.resolve(var3, var6, var2, var1, var5), this.classFileLocator, this.locationStrategy.classFileLocator(var2, var1)});
                        var125 = this.classFileBufferStrategy.typePool(this.poolStrategy, var127, var2, var3);
                     } catch (Throwable var117) {
                        var10000 = var117;
                        var10001 = false;
                        break label1533;
                     }

                     if (var4 != null) {
                        var7 = true;
                     } else {
                        var7 = false;
                     }

                     try {
                        var130 = this.doTransform(var1, var2, var3, var4, var7, var5, var125, var127);
                        break label1532;
                     } catch (Throwable var116) {
                        label1538: {
                           Throwable var9 = var116;
                           if (var4 != null) {
                              label1537: {
                                 try {
                                    if (!this.descriptionStrategy.isLoadedFirst() || !this.fallbackStrategy.isFallback(var4, var9)) {
                                       break label1537;
                                    }

                                    var121 = this.doTransform(var1, var2, var3, AgentBuilder.Default.NOT_PREVIOUSLY_DEFINED, true, var5, var125, var127);
                                 } catch (Throwable var115) {
                                    var10000 = var115;
                                    var10001 = false;
                                    break label1538;
                                 }

                                 var123 = this.listener;
                                 if (var4 != null) {
                                    var7 = true;
                                 } else {
                                    var7 = false;
                                 }

                                 var123.onComplete(var3, var2, var1, var7);
                                 return var121;
                              }
                           }

                           label1494:
                           try {
                              throw var9;
                           } catch (Throwable var114) {
                              var10000 = var114;
                              var10001 = false;
                              break label1494;
                           }
                        }
                     }
                  }

                  Throwable var122 = var10000;

                  label1536: {
                     try {
                        var123 = this.listener;
                     } catch (Throwable var111) {
                        var10000 = var111;
                        var10001 = false;
                        break label1536;
                     }

                     if (var4 != null) {
                        var7 = true;
                     } else {
                        var7 = false;
                     }

                     label1475:
                     try {
                        var123.onError(var3, var2, var1, var7, var122);
                        StringBuilder var129 = new StringBuilder();
                        var129.append("Failed transformation of ");
                        var129.append(var3);
                        IllegalStateException var128 = new IllegalStateException(var129.toString(), var122);
                        throw var128;
                     } catch (Throwable var110) {
                        var10000 = var110;
                        var10001 = false;
                        break label1475;
                     }
                  }

                  var122 = var10000;
                  var123 = this.listener;
                  if (var4 != null) {
                     var7 = true;
                  } else {
                     var7 = false;
                  }

                  var123.onComplete(var3, var2, var1, var7);
                  throw var122;
               }

               Listener var124 = this.listener;
               if (var4 != null) {
                  var7 = true;
               } else {
                  var7 = false;
               }

               var124.onComplete(var3, var2, var1, var7);
               return var130;
            } else {
               return AgentBuilder.Default.NO_TRANSFORMATION;
            }
         }

         public Iterator<Transformer> iterator(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5) {
            Object var6;
            if (this.ignoreMatcher.matches(var1, var2, var3, var4, var5)) {
               var6 = Collections.emptySet().iterator();
            } else {
               var6 = new Transformation.TransformerIterator(var1, var2, var3, var4, var5, this.transformations);
            }

            return (Iterator)var6;
         }

         public boolean reset(Instrumentation var1, ResettableClassFileTransformer var2, RedefinitionStrategy var3, RedefinitionStrategy.DiscoveryStrategy var4, RedefinitionStrategy.BatchAllocator var5, RedefinitionStrategy.Listener var6) {
            synchronized(this){}

            try {
               if (var1.removeTransformer(var2)) {
                  PoolStrategy var13 = this.poolStrategy;
                  LocationStrategy var12 = this.locationStrategy;
                  DescriptionStrategy var8 = this.descriptionStrategy;
                  FallbackStrategy var11 = this.fallbackStrategy;
                  LambdaInstrumentationStrategy var9 = this.lambdaInstrumentationStrategy;
                  Listener.NoOp var10 = AgentBuilder.Listener.NoOp.INSTANCE;
                  Transformation.SimpleMatcher var7 = new Transformation.SimpleMatcher(this.ignoreMatcher, this.transformations);
                  var3.apply(var1, var13, var12, var8, var11, var4, var9, var10, var6, var7, var5, AgentBuilder.CircularityLock.Inactive.INSTANCE);
                  this.installationListener.onReset(var1, var2);
                  return true;
               }
            } finally {
               ;
            }

            return false;
         }

         @MaybeNull
         public byte[] transform(@MaybeNull ClassLoader var1, @MaybeNull String var2, @MaybeNull Class<?> var3, ProtectionDomain var4, byte[] var5) {
            if (this.circularityLock.acquire()) {
               byte[] var9;
               try {
                  LegacyVmDispatcher var6 = new LegacyVmDispatcher(this, var1, var2, var3, var4, var5);
                  var9 = (byte[])doPrivileged(var6, this.accessControlContext);
               } finally {
                  this.circularityLock.release();
               }

               return var9;
            } else {
               return AgentBuilder.Default.NO_TRANSFORMATION;
            }
         }

         @MaybeNull
         protected byte[] transform(Object var1, @MaybeNull ClassLoader var2, @MaybeNull String var3, @MaybeNull Class<?> var4, ProtectionDomain var5, byte[] var6) {
            if (this.circularityLock.acquire()) {
               byte[] var10;
               try {
                  Java9CapableVmDispatcher var7 = new Java9CapableVmDispatcher(this, var1, var2, var3, var4, var5, var6);
                  var10 = (byte[])doPrivileged(var7, this.accessControlContext);
               } finally {
                  this.circularityLock.release();
               }

               return var10;
            } else {
               return AgentBuilder.Default.NO_TRANSFORMATION;
            }
         }

         protected interface Factory {
            ResettableClassFileTransformer make(ByteBuddy var1, Listener var2, PoolStrategy var3, TypeStrategy var4, LocationStrategy var5, ClassFileLocator var6, NativeMethodStrategy var7, InitializationStrategy var8, InjectionStrategy var9, LambdaInstrumentationStrategy var10, DescriptionStrategy var11, FallbackStrategy var12, ClassFileBufferStrategy var13, InstallationListener var14, RawMatcher var15, RedefinitionStrategy.ResubmissionEnforcer var16, List<Transformation> var17, CircularityLock var18);

            public static enum CreationAction implements PrivilegedAction<Factory> {
               private static final CreationAction[] $VALUES;
               INSTANCE;

               static {
                  CreationAction var0 = new CreationAction("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new CreationAction[]{var0};
               }

               public Factory run() {
                  try {
                     ByteBuddy var1 = new ByteBuddy();
                     DynamicType.Builder var4 = var1.with(TypeValidation.DISABLED).subclass(ExecutingTransformer.class);
                     StringBuilder var2 = new StringBuilder();
                     var2.append(ExecutingTransformer.class.getName());
                     var2.append("$ByteBuddy$ModuleSupport");
                     ForJava9CapableVm var5 = new ForJava9CapableVm(var4.name(var2.toString()).method(ElementMatchers.named("transform").and(ElementMatchers.takesArgument(0, (Class)JavaType.MODULE.load()))).intercept(MethodCall.invoke(ExecutingTransformer.class.getDeclaredMethod("transform", Object.class, ClassLoader.class, String.class, Class.class, ProtectionDomain.class, byte[].class)).onSuper().withAllArguments()).make().load(ExecutingTransformer.class.getClassLoader(), ClassLoadingStrategy.Default.WRAPPER_PERSISTENT.with(ExecutingTransformer.class.getProtectionDomain())).getLoaded().getDeclaredConstructor(ByteBuddy.class, Listener.class, PoolStrategy.class, TypeStrategy.class, LocationStrategy.class, ClassFileLocator.class, NativeMethodStrategy.class, InitializationStrategy.class, InjectionStrategy.class, LambdaInstrumentationStrategy.class, DescriptionStrategy.class, FallbackStrategy.class, ClassFileBufferStrategy.class, InstallationListener.class, RawMatcher.class, RedefinitionStrategy.ResubmissionEnforcer.class, List.class, CircularityLock.class));
                     return var5;
                  } catch (Exception var3) {
                     return AgentBuilder.Default.ExecutingTransformer.Factory.ForLegacyVm.INSTANCE;
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForJava9CapableVm implements Factory {
               private final Constructor<? extends ResettableClassFileTransformer> executingTransformer;

               protected ForJava9CapableVm(Constructor<? extends ResettableClassFileTransformer> var1) {
                  this.executingTransformer = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.executingTransformer.equals(((ForJava9CapableVm)var1).executingTransformer);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.executingTransformer.hashCode();
               }

               public ResettableClassFileTransformer make(ByteBuddy var1, Listener var2, PoolStrategy var3, TypeStrategy var4, LocationStrategy var5, ClassFileLocator var6, NativeMethodStrategy var7, InitializationStrategy var8, InjectionStrategy var9, LambdaInstrumentationStrategy var10, DescriptionStrategy var11, FallbackStrategy var12, ClassFileBufferStrategy var13, InstallationListener var14, RawMatcher var15, RedefinitionStrategy.ResubmissionEnforcer var16, List<Transformation> var17, CircularityLock var18) {
                  StringBuilder var24;
                  try {
                     ResettableClassFileTransformer var23 = (ResettableClassFileTransformer)this.executingTransformer.newInstance(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18);
                     return var23;
                  } catch (IllegalAccessException var19) {
                     StringBuilder var22 = new StringBuilder();
                     var22.append("Cannot access ");
                     var22.append(this.executingTransformer);
                     throw new IllegalStateException(var22.toString(), var19);
                  } catch (InstantiationException var20) {
                     var24 = new StringBuilder();
                     var24.append("Cannot instantiate ");
                     var24.append(this.executingTransformer.getDeclaringClass());
                     throw new IllegalStateException(var24.toString(), var20);
                  } catch (InvocationTargetException var21) {
                     var24 = new StringBuilder();
                     var24.append("Cannot invoke ");
                     var24.append(this.executingTransformer);
                     throw new IllegalStateException(var24.toString(), var21.getTargetException());
                  }
               }
            }

            public static enum ForLegacyVm implements Factory {
               private static final ForLegacyVm[] $VALUES;
               INSTANCE;

               static {
                  ForLegacyVm var0 = new ForLegacyVm("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new ForLegacyVm[]{var0};
               }

               public ResettableClassFileTransformer make(ByteBuddy var1, Listener var2, PoolStrategy var3, TypeStrategy var4, LocationStrategy var5, ClassFileLocator var6, NativeMethodStrategy var7, InitializationStrategy var8, InjectionStrategy var9, LambdaInstrumentationStrategy var10, DescriptionStrategy var11, FallbackStrategy var12, ClassFileBufferStrategy var13, InstallationListener var14, RawMatcher var15, RedefinitionStrategy.ResubmissionEnforcer var16, List<Transformation> var17, CircularityLock var18) {
                  return new ExecutingTransformer(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18);
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance(
            includeSyntheticFields = true
         )
         protected class Java9CapableVmDispatcher implements PrivilegedAction<byte[]> {
            private final byte[] binaryRepresentation;
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            @MaybeNull
            private final Class<?> classBeingRedefined;
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            @MaybeNull
            private final ClassLoader classLoader;
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            @MaybeNull
            private final String internalTypeName;
            private final ProtectionDomain protectionDomain;
            private final Object rawModule;
            final ExecutingTransformer this$0;

            protected Java9CapableVmDispatcher(ExecutingTransformer var1, @MaybeNull Object var2, @MaybeNull ClassLoader var3, @MaybeNull String var4, Class var5, ProtectionDomain var6, byte[] var7) {
               this.this$0 = var1;
               this.rawModule = var2;
               this.classLoader = var3;
               this.internalTypeName = var4;
               this.classBeingRedefined = var5;
               this.protectionDomain = var6;
               this.binaryRepresentation = var7;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Java9CapableVmDispatcher var4;
                  label71: {
                     String var2 = this.internalTypeName;
                     var4 = (Java9CapableVmDispatcher)var1;
                     String var3 = var4.internalTypeName;
                     if (var3 != null) {
                        if (var2 != null) {
                           if (!var2.equals(var3)) {
                              return false;
                           }
                           break label71;
                        }
                     } else if (var2 == null) {
                        break label71;
                     }

                     return false;
                  }

                  if (!this.rawModule.equals(var4.rawModule)) {
                     return false;
                  } else {
                     ClassLoader var5 = this.classLoader;
                     ClassLoader var7 = var4.classLoader;
                     if (var7 != null) {
                        if (var5 == null) {
                           return false;
                        }

                        if (!var5.equals(var7)) {
                           return false;
                        }
                     } else if (var5 != null) {
                        return false;
                     }

                     Class var6 = this.classBeingRedefined;
                     Class var8 = var4.classBeingRedefined;
                     if (var8 != null) {
                        if (var6 == null) {
                           return false;
                        }

                        if (!var6.equals(var8)) {
                           return false;
                        }
                     } else if (var6 != null) {
                        return false;
                     }

                     if (!this.protectionDomain.equals(var4.protectionDomain)) {
                        return false;
                     } else if (!Arrays.equals(this.binaryRepresentation, var4.binaryRepresentation)) {
                        return false;
                     } else if (!this.this$0.equals(var4.this$0)) {
                        return false;
                     } else {
                        return true;
                     }
                  }
               }
            }

            public int hashCode() {
               int var2 = (this.getClass().hashCode() * 31 + this.rawModule.hashCode()) * 31;
               ClassLoader var3 = this.classLoader;
               int var1 = var2;
               if (var3 != null) {
                  var1 = var2 + var3.hashCode();
               }

               var2 = var1 * 31;
               String var4 = this.internalTypeName;
               var1 = var2;
               if (var4 != null) {
                  var1 = var2 + var4.hashCode();
               }

               var2 = var1 * 31;
               Class var5 = this.classBeingRedefined;
               var1 = var2;
               if (var5 != null) {
                  var1 = var2 + var5.hashCode();
               }

               return ((var1 * 31 + this.protectionDomain.hashCode()) * 31 + Arrays.hashCode(this.binaryRepresentation)) * 31 + this.this$0.hashCode();
            }

            @MaybeNull
            public byte[] run() {
               return this.this$0.transform(JavaModule.of(this.rawModule), this.classLoader, this.internalTypeName, this.classBeingRedefined, this.protectionDomain, this.binaryRepresentation);
            }
         }

         @HashCodeAndEqualsPlugin.Enhance(
            includeSyntheticFields = true
         )
         protected class LegacyVmDispatcher implements PrivilegedAction<byte[]> {
            private final byte[] binaryRepresentation;
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            @MaybeNull
            private final Class<?> classBeingRedefined;
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            @MaybeNull
            private final ClassLoader classLoader;
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
            @MaybeNull
            private final String internalTypeName;
            private final ProtectionDomain protectionDomain;
            final ExecutingTransformer this$0;

            protected LegacyVmDispatcher(@MaybeNull ExecutingTransformer var1, @MaybeNull ClassLoader var2, @MaybeNull String var3, Class var4, ProtectionDomain var5, byte[] var6) {
               this.this$0 = var1;
               this.classLoader = var2;
               this.internalTypeName = var3;
               this.classBeingRedefined = var4;
               this.protectionDomain = var5;
               this.binaryRepresentation = var6;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  String var2 = this.internalTypeName;
                  LegacyVmDispatcher var4 = (LegacyVmDispatcher)var1;
                  String var3 = var4.internalTypeName;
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

                  ClassLoader var5 = this.classLoader;
                  ClassLoader var7 = var4.classLoader;
                  if (var7 != null) {
                     if (var5 == null) {
                        return false;
                     }

                     if (!var5.equals(var7)) {
                        return false;
                     }
                  } else if (var5 != null) {
                     return false;
                  }

                  Class var6 = this.classBeingRedefined;
                  Class var8 = var4.classBeingRedefined;
                  if (var8 != null) {
                     if (var6 == null) {
                        return false;
                     }

                     if (!var6.equals(var8)) {
                        return false;
                     }
                  } else if (var6 != null) {
                     return false;
                  }

                  if (!this.protectionDomain.equals(var4.protectionDomain)) {
                     return false;
                  } else if (!Arrays.equals(this.binaryRepresentation, var4.binaryRepresentation)) {
                     return false;
                  } else if (!this.this$0.equals(var4.this$0)) {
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
               String var4 = this.internalTypeName;
               var1 = var2;
               if (var4 != null) {
                  var1 = var2 + var4.hashCode();
               }

               var2 = var1 * 31;
               Class var5 = this.classBeingRedefined;
               var1 = var2;
               if (var5 != null) {
                  var1 = var2 + var5.hashCode();
               }

               return ((var1 * 31 + this.protectionDomain.hashCode()) * 31 + Arrays.hashCode(this.binaryRepresentation)) * 31 + this.this$0.hashCode();
            }

            @MaybeNull
            public byte[] run() {
               return this.this$0.transform(JavaModule.UNSUPPORTED, this.classLoader, this.internalTypeName, this.classBeingRedefined, this.protectionDomain, this.binaryRepresentation);
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance(
         includeSyntheticFields = true
      )
      protected class Ignoring extends Delegator.Matchable<Ignored> implements Ignored {
         private final RawMatcher rawMatcher;
         final Default this$0;

         protected Ignoring(Default var1, RawMatcher var2) {
            this.this$0 = var1;
            this.rawMatcher = var2;
         }

         public Ignored and(RawMatcher var1) {
            return this.this$0.new Ignoring(this.this$0, new RawMatcher.Conjunction(new RawMatcher[]{this.rawMatcher, var1}));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               RawMatcher var2 = this.rawMatcher;
               Ignoring var3 = (Ignoring)var1;
               if (!var2.equals(var3.rawMatcher)) {
                  return false;
               } else {
                  return this.this$0.equals(var3.this$0);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.rawMatcher.hashCode()) * 31 + this.this$0.hashCode();
         }

         protected AgentBuilder materialize() {
            return new Default(this.this$0.byteBuddy, this.this$0.listener, this.this$0.circularityLock, this.this$0.poolStrategy, this.this$0.typeStrategy, this.this$0.locationStrategy, this.this$0.classFileLocator, this.this$0.nativeMethodStrategy, this.this$0.warmupStrategy, this.this$0.transformerDecorator, this.this$0.initializationStrategy, this.this$0.redefinitionStrategy, this.this$0.redefinitionDiscoveryStrategy, this.this$0.redefinitionBatchAllocator, this.this$0.redefinitionListener, this.this$0.redefinitionResubmissionStrategy, this.this$0.injectionStrategy, this.this$0.lambdaInstrumentationStrategy, this.this$0.descriptionStrategy, this.this$0.fallbackStrategy, this.this$0.classFileBufferStrategy, this.this$0.installationListener, this.rawMatcher, this.this$0.transformations);
         }

         public Ignored or(RawMatcher var1) {
            return this.this$0.new Ignoring(this.this$0, new RawMatcher.Disjunction(new RawMatcher[]{this.rawMatcher, var1}));
         }
      }

      protected interface NativeMethodStrategy {
         void apply(Instrumentation var1, ClassFileTransformer var2);

         MethodNameTransformer resolve();

         public static enum Disabled implements NativeMethodStrategy {
            private static final Disabled[] $VALUES;
            INSTANCE;

            static {
               Disabled var0 = new Disabled("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Disabled[]{var0};
            }

            public void apply(Instrumentation var1, ClassFileTransformer var2) {
            }

            public MethodNameTransformer resolve() {
               return MethodNameTransformer.Suffixing.withRandomSuffix();
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForPrefix implements NativeMethodStrategy {
            private final String prefix;

            protected ForPrefix(String var1) {
               this.prefix = var1;
            }

            protected static NativeMethodStrategy of(String var0) {
               if (var0.length() != 0) {
                  return new ForPrefix(var0);
               } else {
                  throw new IllegalArgumentException("A method name prefix must not be the empty string");
               }
            }

            public void apply(Instrumentation var1, ClassFileTransformer var2) {
               if (AgentBuilder.Default.DISPATCHER.isNativeMethodPrefixSupported(var1)) {
                  AgentBuilder.Default.DISPATCHER.setNativeMethodPrefix(var1, var2, this.prefix);
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("A prefix for native methods is not supported: ");
                  var3.append(var1);
                  throw new IllegalArgumentException(var3.toString());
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
                  return this.prefix.equals(((ForPrefix)var1).prefix);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.prefix.hashCode();
            }

            public MethodNameTransformer resolve() {
               return new MethodNameTransformer.Prefixing(this.prefix);
            }
         }
      }

      protected static class Redefining extends Default implements RedefinitionListenable.WithoutBatchStrategy {
         protected Redefining(ByteBuddy var1, Listener var2, CircularityLock var3, PoolStrategy var4, TypeStrategy var5, LocationStrategy var6, ClassFileLocator var7, NativeMethodStrategy var8, WarmupStrategy var9, TransformerDecorator var10, InitializationStrategy var11, RedefinitionStrategy var12, RedefinitionStrategy.DiscoveryStrategy var13, RedefinitionStrategy.BatchAllocator var14, RedefinitionStrategy.Listener var15, RedefinitionStrategy.ResubmissionStrategy var16, InjectionStrategy var17, LambdaInstrumentationStrategy var18, DescriptionStrategy var19, FallbackStrategy var20, ClassFileBufferStrategy var21, InstallationListener var22, RawMatcher var23, List<Transformation> var24) {
            super(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22, var23, var24);
         }

         public RedefinitionListenable redefineOnly(Class<?>... var1) {
            return this.with((RedefinitionStrategy.DiscoveryStrategy)(new RedefinitionStrategy.DiscoveryStrategy.Explicit(var1)));
         }

         public RedefinitionListenable.WithImplicitDiscoveryStrategy with(RedefinitionStrategy.BatchAllocator var1) {
            if (this.redefinitionStrategy.isEnabled()) {
               return new Redefining(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, var1, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
            } else {
               throw new IllegalStateException("Cannot set redefinition batch allocator when redefinition is disabled");
            }
         }

         public RedefinitionListenable with(RedefinitionStrategy.DiscoveryStrategy var1) {
            if (this.redefinitionStrategy.isEnabled()) {
               return new Redefining(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, var1, this.redefinitionBatchAllocator, this.redefinitionListener, this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
            } else {
               throw new IllegalStateException("Cannot set redefinition discovery strategy when redefinition is disabled");
            }
         }

         public RedefinitionListenable with(RedefinitionStrategy.Listener var1) {
            if (this.redefinitionStrategy.isEnabled()) {
               return new Redefining(this.byteBuddy, this.listener, this.circularityLock, this.poolStrategy, this.typeStrategy, this.locationStrategy, this.classFileLocator, this.nativeMethodStrategy, this.warmupStrategy, this.transformerDecorator, this.initializationStrategy, this.redefinitionStrategy, this.redefinitionDiscoveryStrategy, this.redefinitionBatchAllocator, new RedefinitionStrategy.Listener.Compound(new RedefinitionStrategy.Listener[]{this.redefinitionListener, var1}), this.redefinitionResubmissionStrategy, this.injectionStrategy, this.lambdaInstrumentationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.classFileBufferStrategy, this.installationListener, this.ignoreMatcher, this.transformations);
            } else {
               throw new IllegalStateException("Cannot set redefinition listener when redefinition is disabled");
            }
         }

         public RedefinitionListenable.WithoutResubmissionSpecification withResubmission(RedefinitionStrategy.ResubmissionScheduler var1) {
            if (this.redefinitionStrategy.isEnabled()) {
               return new WithResubmission(this, var1, AgentBuilder.RedefinitionListenable.ResubmissionOnErrorMatcher.Trivial.NON_MATCHING, AgentBuilder.RedefinitionListenable.ResubmissionImmediateMatcher.Trivial.NON_MATCHING);
            } else {
               throw new IllegalStateException("Cannot enable resubmission when redefinition is disabled");
            }
         }

         protected class WithResubmission extends Delegator implements RedefinitionListenable.WithResubmissionSpecification {
            private final RedefinitionListenable.ResubmissionImmediateMatcher resubmissionImmediateMatcher;
            private final RedefinitionListenable.ResubmissionOnErrorMatcher resubmissionOnErrorMatcher;
            private final RedefinitionStrategy.ResubmissionScheduler resubmissionScheduler;
            final Redefining this$0;

            protected WithResubmission(Redefining var1, RedefinitionStrategy.ResubmissionScheduler var2, RedefinitionListenable.ResubmissionOnErrorMatcher var3, RedefinitionListenable.ResubmissionImmediateMatcher var4) {
               this.this$0 = var1;
               this.resubmissionScheduler = var2;
               this.resubmissionOnErrorMatcher = var3;
               this.resubmissionImmediateMatcher = var4;
            }

            protected AgentBuilder materialize() {
               return new Default(this.this$0.byteBuddy, this.this$0.listener, this.this$0.circularityLock, this.this$0.poolStrategy, this.this$0.typeStrategy, this.this$0.locationStrategy, this.this$0.classFileLocator, this.this$0.nativeMethodStrategy, this.this$0.warmupStrategy, this.this$0.transformerDecorator, this.this$0.initializationStrategy, this.this$0.redefinitionStrategy, this.this$0.redefinitionDiscoveryStrategy, this.this$0.redefinitionBatchAllocator, this.this$0.redefinitionListener, new RedefinitionStrategy.ResubmissionStrategy.Enabled(this.resubmissionScheduler, this.resubmissionOnErrorMatcher, this.resubmissionImmediateMatcher), this.this$0.injectionStrategy, this.this$0.lambdaInstrumentationStrategy, this.this$0.descriptionStrategy, this.this$0.fallbackStrategy, this.this$0.classFileBufferStrategy, this.this$0.installationListener, this.this$0.ignoreMatcher, this.this$0.transformations);
            }

            public RedefinitionListenable.WithResubmissionSpecification resubmitImmediate() {
               return this.resubmitImmediate((ElementMatcher)ElementMatchers.any());
            }

            public RedefinitionListenable.WithResubmissionSpecification resubmitImmediate(RedefinitionListenable.ResubmissionImmediateMatcher var1) {
               return this.this$0.new WithResubmission(this.this$0, this.resubmissionScheduler, this.resubmissionOnErrorMatcher, new RedefinitionListenable.ResubmissionImmediateMatcher.Disjunction(new RedefinitionListenable.ResubmissionImmediateMatcher[]{this.resubmissionImmediateMatcher, var1}));
            }

            public RedefinitionListenable.WithResubmissionSpecification resubmitImmediate(ElementMatcher<String> var1) {
               return this.resubmitImmediate(var1, ElementMatchers.any());
            }

            public RedefinitionListenable.WithResubmissionSpecification resubmitImmediate(ElementMatcher<String> var1, ElementMatcher<? super ClassLoader> var2) {
               return this.resubmitImmediate(var1, var2, ElementMatchers.any());
            }

            public RedefinitionListenable.WithResubmissionSpecification resubmitImmediate(ElementMatcher<String> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3) {
               return this.resubmitImmediate((RedefinitionListenable.ResubmissionImmediateMatcher)(new RedefinitionListenable.ResubmissionImmediateMatcher.ForElementMatchers(var1, var2, var3)));
            }

            public RedefinitionListenable.WithResubmissionSpecification resubmitOnError() {
               return this.resubmitOnError((ElementMatcher)ElementMatchers.any());
            }

            public RedefinitionListenable.WithResubmissionSpecification resubmitOnError(RedefinitionListenable.ResubmissionOnErrorMatcher var1) {
               return this.this$0.new WithResubmission(this.this$0, this.resubmissionScheduler, new RedefinitionListenable.ResubmissionOnErrorMatcher.Disjunction(new RedefinitionListenable.ResubmissionOnErrorMatcher[]{this.resubmissionOnErrorMatcher, var1}), this.resubmissionImmediateMatcher);
            }

            public RedefinitionListenable.WithResubmissionSpecification resubmitOnError(ElementMatcher<? super Throwable> var1) {
               return this.resubmitOnError(var1, ElementMatchers.any());
            }

            public RedefinitionListenable.WithResubmissionSpecification resubmitOnError(ElementMatcher<? super Throwable> var1, ElementMatcher<String> var2) {
               return this.resubmitOnError(var1, var2, ElementMatchers.any());
            }

            public RedefinitionListenable.WithResubmissionSpecification resubmitOnError(ElementMatcher<? super Throwable> var1, ElementMatcher<String> var2, ElementMatcher<? super ClassLoader> var3) {
               return this.resubmitOnError(var1, var2, var3, ElementMatchers.any());
            }

            public RedefinitionListenable.WithResubmissionSpecification resubmitOnError(ElementMatcher<? super Throwable> var1, ElementMatcher<String> var2, ElementMatcher<? super ClassLoader> var3, ElementMatcher<? super JavaModule> var4) {
               return this.resubmitOnError((RedefinitionListenable.ResubmissionOnErrorMatcher)(new RedefinitionListenable.ResubmissionOnErrorMatcher.ForElementMatchers(var1, var2, var3, var4)));
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Transformation {
         @AlwaysNull
         private static final byte[] NONE;
         private final RawMatcher matcher;
         private final boolean terminal;
         private final List<Transformer> transformers;

         protected Transformation(RawMatcher var1, List<Transformer> var2, boolean var3) {
            this.matcher = var1;
            this.transformers = var2;
            this.terminal = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.terminal;
               Transformation var3 = (Transformation)var1;
               if (var2 != var3.terminal) {
                  return false;
               } else if (!this.matcher.equals(var3.matcher)) {
                  return false;
               } else {
                  return this.transformers.equals(var3.transformers);
               }
            }
         }

         protected RawMatcher getMatcher() {
            return this.matcher;
         }

         protected List<Transformer> getTransformers() {
            return this.transformers;
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.transformers.hashCode()) * 31 + this.terminal;
         }

         protected boolean isTerminal() {
            return this.terminal;
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class DifferentialMatcher implements RawMatcher {
            private final ResettableClassFileTransformer classFileTransformer;
            private final RawMatcher ignoreMatcher;
            private final List<Transformation> transformations;

            protected DifferentialMatcher(RawMatcher var1, List<Transformation> var2, ResettableClassFileTransformer var3) {
               this.ignoreMatcher = var1;
               this.transformations = var2;
               this.classFileTransformer = var3;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  RawMatcher var2 = this.ignoreMatcher;
                  DifferentialMatcher var3 = (DifferentialMatcher)var1;
                  if (!var2.equals(var3.ignoreMatcher)) {
                     return false;
                  } else if (!this.transformations.equals(var3.transformations)) {
                     return false;
                  } else {
                     return this.classFileTransformer.equals(var3.classFileTransformer);
                  }
               }
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.ignoreMatcher.hashCode()) * 31 + this.transformations.hashCode()) * 31 + this.classFileTransformer.hashCode();
            }

            public boolean matches(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5) {
               Iterator var6 = this.classFileTransformer.iterator(var1, var2, var3, var4, var5);
               if (this.ignoreMatcher.matches(var1, var2, var3, var4, var5)) {
                  return var6.hasNext();
               } else {
                  Iterator var7 = this.transformations.iterator();

                  while(true) {
                     Transformation var8;
                     do {
                        if (!var7.hasNext()) {
                           return var6.hasNext();
                        }

                        var8 = (Transformation)var7.next();
                     } while(!var8.getMatcher().matches(var1, var2, var3, var4, var5));

                     Iterator var10 = var8.getTransformers().iterator();

                     while(var10.hasNext()) {
                        Transformer var9 = (Transformer)var10.next();
                        if (!var6.hasNext() || !((Transformer)var6.next()).equals(var9)) {
                           return true;
                        }
                     }
                  }
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class SimpleMatcher implements RawMatcher {
            private final RawMatcher ignoreMatcher;
            private final List<Transformation> transformations;

            protected SimpleMatcher(RawMatcher var1, List<Transformation> var2) {
               this.ignoreMatcher = var1;
               this.transformations = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  RawMatcher var2 = this.ignoreMatcher;
                  SimpleMatcher var3 = (SimpleMatcher)var1;
                  if (!var2.equals(var3.ignoreMatcher)) {
                     return false;
                  } else {
                     return this.transformations.equals(var3.transformations);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.ignoreMatcher.hashCode()) * 31 + this.transformations.hashCode();
            }

            public boolean matches(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5) {
               if (this.ignoreMatcher.matches(var1, var2, var3, var4, var5)) {
                  return false;
               } else {
                  Iterator var6 = this.transformations.iterator();

                  do {
                     if (!var6.hasNext()) {
                        return false;
                     }
                  } while(!((Transformation)var6.next()).getMatcher().matches(var1, var2, var3, var4, var5));

                  return true;
               }
            }
         }

         protected static class TransformerIterator implements Iterator<Transformer> {
            @MaybeNull
            private final Class<?> classBeingRedefined;
            @MaybeNull
            private final ClassLoader classLoader;
            @MaybeNull
            private final JavaModule module;
            private final ProtectionDomain protectionDomain;
            private final Iterator<Transformation> transformations;
            private Iterator<Transformer> transformers;
            private final TypeDescription typeDescription;

            protected TransformerIterator(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5, List<Transformation> var6) {
               this.typeDescription = var1;
               this.classLoader = var2;
               this.module = var3;
               this.classBeingRedefined = var4;
               this.protectionDomain = var5;
               this.transformations = var6.iterator();
               this.transformers = Collections.emptySet().iterator();

               while(!this.transformers.hasNext() && this.transformations.hasNext()) {
                  Transformation var7 = (Transformation)this.transformations.next();
                  if (var7.getMatcher().matches(var1, var2, var3, var4, var5)) {
                     this.transformers = var7.getTransformers().iterator();
                  }
               }

            }

            public boolean hasNext() {
               return this.transformers.hasNext();
            }

            public Transformer next() {
               boolean var4 = false;

               Transformer var2;
               try {
                  var4 = true;
                  var2 = (Transformer)this.transformers.next();
                  var4 = false;
               } finally {
                  if (var4) {
                     while(!this.transformers.hasNext() && this.transformations.hasNext()) {
                        Transformation var6 = (Transformation)this.transformations.next();
                        if (var6.getMatcher().matches(this.typeDescription, this.classLoader, this.module, this.classBeingRedefined, this.protectionDomain)) {
                           this.transformers = var6.getTransformers().iterator();
                        }
                     }

                  }
               }

               while(!this.transformers.hasNext() && this.transformations.hasNext()) {
                  Transformation var1 = (Transformation)this.transformations.next();
                  if (var1.getMatcher().matches(this.typeDescription, this.classLoader, this.module, this.classBeingRedefined, this.protectionDomain)) {
                     this.transformers = var1.getTransformers().iterator();
                  }
               }

               return var2;
            }

            public void remove() {
               throw new UnsupportedOperationException("remove");
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance(
         includeSyntheticFields = true
      )
      protected class Transforming extends Delegator.Matchable<Identified.Narrowable> implements Identified.Extendable, Identified.Narrowable {
         private final RawMatcher rawMatcher;
         private final boolean terminal;
         final Default this$0;
         private final List<Transformer> transformers;

         protected Transforming(Default var1, RawMatcher var2, List var3, boolean var4) {
            this.this$0 = var1;
            this.rawMatcher = var2;
            this.transformers = var3;
            this.terminal = var4;
         }

         public Identified.Narrowable and(RawMatcher var1) {
            return this.this$0.new Transforming(this.this$0, new RawMatcher.Conjunction(new RawMatcher[]{this.rawMatcher, var1}), this.transformers, this.terminal);
         }

         public AgentBuilder asTerminalTransformation() {
            return this.this$0.new Transforming(this.this$0, this.rawMatcher, this.transformers, true);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.terminal;
               Transforming var3 = (Transforming)var1;
               if (var2 != var3.terminal) {
                  return false;
               } else if (!this.rawMatcher.equals(var3.rawMatcher)) {
                  return false;
               } else if (!this.transformers.equals(var3.transformers)) {
                  return false;
               } else {
                  return this.this$0.equals(var3.this$0);
               }
            }
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.rawMatcher.hashCode()) * 31 + this.transformers.hashCode()) * 31 + this.terminal) * 31 + this.this$0.hashCode();
         }

         protected AgentBuilder materialize() {
            return new Default(this.this$0.byteBuddy, this.this$0.listener, this.this$0.circularityLock, this.this$0.poolStrategy, this.this$0.typeStrategy, this.this$0.locationStrategy, this.this$0.classFileLocator, this.this$0.nativeMethodStrategy, this.this$0.warmupStrategy, this.this$0.transformerDecorator, this.this$0.initializationStrategy, this.this$0.redefinitionStrategy, this.this$0.redefinitionDiscoveryStrategy, this.this$0.redefinitionBatchAllocator, this.this$0.redefinitionListener, this.this$0.redefinitionResubmissionStrategy, this.this$0.injectionStrategy, this.this$0.lambdaInstrumentationStrategy, this.this$0.descriptionStrategy, this.this$0.fallbackStrategy, this.this$0.classFileBufferStrategy, this.this$0.installationListener, this.this$0.ignoreMatcher, CompoundList.of((List)this.this$0.transformations, (Object)(new Transformation(this.rawMatcher, this.transformers, this.terminal))));
         }

         public Identified.Narrowable or(RawMatcher var1) {
            return this.this$0.new Transforming(this.this$0, new RawMatcher.Disjunction(new RawMatcher[]{this.rawMatcher, var1}), this.transformers, this.terminal);
         }

         public Identified.Extendable transform(Transformer var1) {
            return this.this$0.new Transforming(this.this$0, this.rawMatcher, CompoundList.of((List)this.transformers, (Object)var1), this.terminal);
         }
      }

      protected interface WarmupStrategy {
         void apply(ResettableClassFileTransformer var1, LocationStrategy var2, RedefinitionStrategy var3, CircularityLock var4, InstallationListener var5);

         WarmupStrategy with(Collection<Class<?>> var1);

         @HashCodeAndEqualsPlugin.Enhance
         public static class Enabled implements WarmupStrategy {
            private static final Dispatcher DISPATCHER = (Dispatcher)AgentBuilder.Default.doPrivileged(JavaDispatcher.of(Dispatcher.class));
            private final Set<Class<?>> types;

            protected Enabled(Set<Class<?>> var1) {
               this.types = var1;
            }

            public void apply(ResettableClassFileTransformer param1, LocationStrategy param2, RedefinitionStrategy param3, CircularityLock param4, InstallationListener param5) {
               // $FF: Couldn't be decompiled
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.types.equals(((Enabled)var1).types);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.types.hashCode();
            }

            public WarmupStrategy with(Collection<Class<?>> var1) {
               LinkedHashSet var2 = new LinkedHashSet(this.types);
               var2.addAll(var1);
               return new Enabled(var2);
            }

            @JavaDispatcher.Proxied("java.lang.instrument.ClassFileTransformer")
            protected interface Dispatcher {
               @JavaDispatcher.Proxied("transform")
               @MaybeNull
               byte[] transform(ClassFileTransformer var1, @JavaDispatcher.Proxied("java.lang.Module") @MaybeNull Object var2, @MaybeNull ClassLoader var3, String var4, @MaybeNull Class<?> var5, ProtectionDomain var6, byte[] var7) throws IllegalClassFormatException;
            }
         }

         public static enum NoOp implements WarmupStrategy {
            private static final NoOp[] $VALUES;
            INSTANCE;

            static {
               NoOp var0 = new NoOp("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new NoOp[]{var0};
            }

            public void apply(ResettableClassFileTransformer var1, LocationStrategy var2, RedefinitionStrategy var3, CircularityLock var4, InstallationListener var5) {
            }

            public WarmupStrategy with(Collection<Class<?>> var1) {
               return new Enabled(new LinkedHashSet(var1));
            }
         }
      }
   }

   public interface DescriptionStrategy {
      TypeDescription apply(String var1, @MaybeNull Class<?> var2, TypePool var3, CircularityLock var4, @MaybeNull ClassLoader var5, @MaybeNull JavaModule var6);

      boolean isLoadedFirst();

      public static enum Default implements DescriptionStrategy {
         private static final Default[] $VALUES;
         HYBRID,
         POOL_FIRST,
         POOL_ONLY;

         private final boolean loadedFirst;

         static {
            Default var2 = new Default("HYBRID", 0, true) {
               public TypeDescription apply(String var1, @MaybeNull Class<?> var2, TypePool var3, CircularityLock var4, @MaybeNull ClassLoader var5, @MaybeNull JavaModule var6) {
                  TypeDescription var7;
                  if (var2 == null) {
                     var7 = var3.describe(var1).resolve();
                  } else {
                     var7 = TypeDescription.ForLoadedType.of(var2);
                  }

                  return var7;
               }
            };
            HYBRID = var2;
            Default var0 = new Default("POOL_ONLY", 1, false) {
               public TypeDescription apply(String var1, @MaybeNull Class<?> var2, TypePool var3, CircularityLock var4, @MaybeNull ClassLoader var5, @MaybeNull JavaModule var6) {
                  return var3.describe(var1).resolve();
               }
            };
            POOL_ONLY = var0;
            Default var1 = new Default("POOL_FIRST", 2, false) {
               public TypeDescription apply(String var1, @MaybeNull Class<?> var2, TypePool var3, CircularityLock var4, @MaybeNull ClassLoader var5, @MaybeNull JavaModule var6) {
                  TypePool.Resolution var7 = var3.describe(var1);
                  TypeDescription var8;
                  if (!var7.isResolved() && var2 != null) {
                     var8 = TypeDescription.ForLoadedType.of(var2);
                  } else {
                     var8 = var7.resolve();
                  }

                  return var8;
               }
            };
            POOL_FIRST = var1;
            $VALUES = new Default[]{var2, var0, var1};
         }

         private Default(boolean var3) {
            this.loadedFirst = var3;
         }

         // $FF: synthetic method
         Default(boolean var3, Object var4) {
            this(var3);
         }

         public boolean isLoadedFirst() {
            return this.loadedFirst;
         }

         public DescriptionStrategy withSuperTypeLoading() {
            return new SuperTypeLoading(this);
         }

         public DescriptionStrategy withSuperTypeLoading(ExecutorService var1) {
            return new SuperTypeLoading.Asynchronous(this, var1);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class SuperTypeLoading implements DescriptionStrategy {
         private final DescriptionStrategy delegate;

         public SuperTypeLoading(DescriptionStrategy var1) {
            this.delegate = var1;
         }

         public TypeDescription apply(String var1, @MaybeNull Class<?> var2, TypePool var3, CircularityLock var4, @MaybeNull ClassLoader var5, @MaybeNull JavaModule var6) {
            Object var7 = this.delegate.apply(var1, var2, var3, var4, var5, var6);
            if (!(var7 instanceof TypeDescription.ForLoadedType)) {
               var7 = new TypeDescription.SuperTypeLoading((TypeDescription)var7, var5, new UnlockingClassLoadingDelegate(var4));
            }

            return (TypeDescription)var7;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.delegate.equals(((SuperTypeLoading)var1).delegate);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.delegate.hashCode();
         }

         public boolean isLoadedFirst() {
            return this.delegate.isLoadedFirst();
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Asynchronous implements DescriptionStrategy {
            private final DescriptionStrategy delegate;
            private final ExecutorService executorService;

            public Asynchronous(DescriptionStrategy var1, ExecutorService var2) {
               this.delegate = var1;
               this.executorService = var2;
            }

            public TypeDescription apply(String var1, @MaybeNull Class<?> var2, TypePool var3, CircularityLock var4, @MaybeNull ClassLoader var5, @MaybeNull JavaModule var6) {
               Object var7 = this.delegate.apply(var1, var2, var3, var4, var5, var6);
               if (!(var7 instanceof TypeDescription.ForLoadedType)) {
                  var7 = new TypeDescription.SuperTypeLoading((TypeDescription)var7, var5, new ThreadSwitchingClassLoadingDelegate(this.executorService));
               }

               return (TypeDescription)var7;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  DescriptionStrategy var2 = this.delegate;
                  Asynchronous var3 = (Asynchronous)var1;
                  if (!var2.equals(var3.delegate)) {
                     return false;
                  } else {
                     return this.executorService.equals(var3.executorService);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.delegate.hashCode()) * 31 + this.executorService.hashCode();
            }

            public boolean isLoadedFirst() {
               return this.delegate.isLoadedFirst();
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class ThreadSwitchingClassLoadingDelegate implements TypeDescription.SuperTypeLoading.ClassLoadingDelegate {
               private final ExecutorService executorService;

               protected ThreadSwitchingClassLoadingDelegate(ExecutorService var1) {
                  this.executorService = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.executorService.equals(((ThreadSwitchingClassLoadingDelegate)var1).executorService);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.executorService.hashCode();
               }

               public Class<?> load(String var1, @MaybeNull ClassLoader var2) {
                  boolean var3;
                  if (var2 != null && Thread.holdsLock(var2)) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  AtomicBoolean var5 = new AtomicBoolean(var3);
                  ExecutorService var6 = this.executorService;
                  Object var4;
                  if (var3) {
                     var4 = new NotifyingClassLoadingAction(var1, var2, var5);
                  } else {
                     var4 = new SimpleClassLoadingAction(var1, var2);
                  }

                  Future var14 = var6.submit((Callable)var4);

                  ExecutionException var17;
                  label41: {
                     Exception var10000;
                     while(true) {
                        boolean var10001;
                        if (var3) {
                           try {
                              if (var5.get()) {
                                 var2.wait();
                                 continue;
                              }
                           } catch (ExecutionException var9) {
                              var17 = var9;
                              var10001 = false;
                              break label41;
                           } catch (Exception var10) {
                              var10000 = var10;
                              var10001 = false;
                              break;
                           }
                        }

                        try {
                           Class var13 = (Class)var14.get();
                           return var13;
                        } catch (ExecutionException var7) {
                           var17 = var7;
                           var10001 = false;
                           break label41;
                        } catch (Exception var8) {
                           var10000 = var8;
                           var10001 = false;
                           break;
                        }
                     }

                     Exception var15 = var10000;
                     StringBuilder var11 = new StringBuilder();
                     var11.append("Could not load ");
                     var11.append(var1);
                     var11.append(" asynchronously");
                     throw new IllegalStateException(var11.toString(), var15);
                  }

                  ExecutionException var12 = var17;
                  StringBuilder var16 = new StringBuilder();
                  var16.append("Could not load ");
                  var16.append(var1);
                  var16.append(" asynchronously");
                  throw new IllegalStateException(var16.toString(), var12.getCause());
               }

               @HashCodeAndEqualsPlugin.Enhance
               protected static class NotifyingClassLoadingAction implements Callable<Class<?>> {
                  private final ClassLoader classLoader;
                  private final String name;
                  private final AtomicBoolean signal;

                  protected NotifyingClassLoadingAction(String var1, ClassLoader var2, AtomicBoolean var3) {
                     this.name = var1;
                     this.classLoader = var2;
                     this.signal = var3;
                  }

                  public Class<?> call() throws ClassNotFoundException {
                     ClassLoader var1 = this.classLoader;
                     synchronized(var1){}

                     Class var2;
                     try {
                        var2 = Class.forName(this.name, false, this.classLoader);
                     } finally {
                        try {
                           this.signal.set(false);
                           this.classLoader.notifyAll();
                        } catch (Throwable var20) {
                           Throwable var10000 = var20;
                           boolean var10001 = false;

                           while(true) {
                              Throwable var22 = var10000;

                              try {
                                 throw var22;
                              } catch (Throwable var19) {
                                 var10000 = var19;
                                 var10001 = false;
                                 continue;
                              }
                           }
                        }
                     }

                     return var2;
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
                        NotifyingClassLoadingAction var3 = (NotifyingClassLoadingAction)var1;
                        if (!var2.equals(var3.name)) {
                           return false;
                        } else if (!this.classLoader.equals(var3.classLoader)) {
                           return false;
                        } else {
                           return this.signal.equals(var3.signal);
                        }
                     }
                  }

                  public int hashCode() {
                     return ((this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.classLoader.hashCode()) * 31 + this.signal.hashCode();
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance
               protected static class SimpleClassLoadingAction implements Callable<Class<?>> {
                  @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                  @MaybeNull
                  private final ClassLoader classLoader;
                  private final String name;

                  protected SimpleClassLoadingAction(String var1, @MaybeNull ClassLoader var2) {
                     this.name = var1;
                     this.classLoader = var2;
                  }

                  public Class<?> call() throws ClassNotFoundException {
                     return Class.forName(this.name, false, this.classLoader);
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        String var3 = this.name;
                        SimpleClassLoadingAction var2 = (SimpleClassLoadingAction)var1;
                        if (!var3.equals(var2.name)) {
                           return false;
                        } else {
                           ClassLoader var4 = this.classLoader;
                           ClassLoader var5 = var2.classLoader;
                           if (var5 != null) {
                              if (var4 == null) {
                                 return false;
                              }

                              if (!var4.equals(var5)) {
                                 return false;
                              }
                           } else if (var4 != null) {
                              return false;
                           }

                           return true;
                        }
                     }
                  }

                  public int hashCode() {
                     int var2 = (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31;
                     ClassLoader var3 = this.classLoader;
                     int var1 = var2;
                     if (var3 != null) {
                        var1 = var2 + var3.hashCode();
                     }

                     return var1;
                  }
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class UnlockingClassLoadingDelegate implements TypeDescription.SuperTypeLoading.ClassLoadingDelegate {
            private final CircularityLock circularityLock;

            protected UnlockingClassLoadingDelegate(CircularityLock var1) {
               this.circularityLock = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.circularityLock.equals(((UnlockingClassLoadingDelegate)var1).circularityLock);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.circularityLock.hashCode();
            }

            public Class<?> load(String var1, @MaybeNull ClassLoader var2) throws ClassNotFoundException {
               this.circularityLock.release();

               Class var5;
               try {
                  var5 = Class.forName(var1, false, var2);
               } finally {
                  this.circularityLock.acquire();
               }

               return var5;
            }
         }
      }
   }

   public interface FallbackStrategy {
      boolean isFallback(Class<?> var1, Throwable var2);

      @HashCodeAndEqualsPlugin.Enhance
      public static class ByThrowableType implements FallbackStrategy {
         private final Set<? extends Class<? extends Throwable>> types;

         public ByThrowableType(Set<? extends Class<? extends Throwable>> var1) {
            this.types = var1;
         }

         public ByThrowableType(Class<? extends Throwable>... var1) {
            this((Set)(new HashSet(Arrays.asList(var1))));
         }

         public static FallbackStrategy ofOptionalTypes() {
            return new ByThrowableType(new Class[]{LinkageError.class, TypeNotPresentException.class});
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.types.equals(((ByThrowableType)var1).types);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.types.hashCode();
         }

         public boolean isFallback(Class<?> var1, Throwable var2) {
            Iterator var3 = this.types.iterator();

            do {
               if (!var3.hasNext()) {
                  return false;
               }
            } while(!((Class)var3.next()).isInstance(var2));

            return true;
         }
      }

      public static enum Simple implements FallbackStrategy {
         private static final Simple[] $VALUES;
         DISABLED,
         ENABLED;

         private final boolean enabled;

         static {
            Simple var1 = new Simple("ENABLED", 0, true);
            ENABLED = var1;
            Simple var0 = new Simple("DISABLED", 1, false);
            DISABLED = var0;
            $VALUES = new Simple[]{var1, var0};
         }

         private Simple(boolean var3) {
            this.enabled = var3;
         }

         public boolean isFallback(Class<?> var1, Throwable var2) {
            return this.enabled;
         }
      }
   }

   public interface Identified {
      Extendable transform(Transformer var1);

      public interface Extendable extends AgentBuilder, Identified {
         AgentBuilder asTerminalTransformation();
      }

      public interface Narrowable extends Matchable<Narrowable>, Identified {
      }
   }

   public interface Ignored extends Matchable<Ignored>, AgentBuilder {
   }

   public interface InitializationStrategy {
      Dispatcher dispatcher();

      public interface Dispatcher {
         DynamicType.Builder<?> apply(DynamicType.Builder<?> var1);

         void register(DynamicType var1, @MaybeNull ClassLoader var2, @MaybeNull ProtectionDomain var3, InjectionStrategy var4);
      }

      public static enum Minimal implements InitializationStrategy, Dispatcher {
         private static final Minimal[] $VALUES;
         INSTANCE;

         static {
            Minimal var0 = new Minimal("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Minimal[]{var0};
         }

         public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1) {
            return var1;
         }

         public Dispatcher dispatcher() {
            return this;
         }

         public void register(DynamicType var1, @MaybeNull ClassLoader var2, @MaybeNull ProtectionDomain var3, InjectionStrategy var4) {
            Map var6 = var1.getAuxiliaryTypes();
            LinkedHashMap var5 = new LinkedHashMap(var6);
            Iterator var7 = var6.keySet().iterator();

            while(var7.hasNext()) {
               TypeDescription var12 = (TypeDescription)var7.next();
               if (!var12.getDeclaredAnnotations().isAnnotationPresent(AuxiliaryType.SignatureRelevant.class)) {
                  var5.remove(var12);
               }
            }

            if (!var5.isEmpty()) {
               ClassInjector var9 = var4.resolve(var2, var3);
               Map var8 = var1.getLoadedTypeInitializers();
               Iterator var11 = var9.inject(var5).entrySet().iterator();

               while(var11.hasNext()) {
                  Map.Entry var10 = (Map.Entry)var11.next();
                  ((LoadedTypeInitializer)var8.get(var10.getKey())).onLoad((Class)var10.getValue());
               }
            }

         }
      }

      public static enum NoOp implements InitializationStrategy, Dispatcher {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1) {
            return var1;
         }

         public Dispatcher dispatcher() {
            return this;
         }

         public void register(DynamicType var1, @MaybeNull ClassLoader var2, @MaybeNull ProtectionDomain var3, InjectionStrategy var4) {
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public abstract static class SelfInjection implements InitializationStrategy {
         protected final NexusAccessor nexusAccessor;

         protected SelfInjection(NexusAccessor var1) {
            this.nexusAccessor = var1;
         }

         public Dispatcher dispatcher() {
            return this.dispatcher((new Random()).nextInt());
         }

         protected abstract Dispatcher dispatcher(int var1);

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.nexusAccessor.equals(((SelfInjection)var1).nexusAccessor);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.nexusAccessor.hashCode();
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected abstract static class Dispatcher implements Dispatcher {
            protected final int identification;
            protected final NexusAccessor nexusAccessor;

            protected Dispatcher(NexusAccessor var1, int var2) {
               this.nexusAccessor = var1;
               this.identification = var2;
            }

            public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1) {
               return var1.initializer((ByteCodeAppender)(new NexusAccessor.InitializationAppender(this.identification)));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.identification;
                  Dispatcher var3 = (Dispatcher)var1;
                  if (var2 != var3.identification) {
                     return false;
                  } else {
                     return this.nexusAccessor.equals(var3.nexusAccessor);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.nexusAccessor.hashCode()) * 31 + this.identification;
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class InjectingInitializer implements LoadedTypeInitializer {
               private final ClassInjector classInjector;
               private final TypeDescription instrumentedType;
               private final Map<TypeDescription, LoadedTypeInitializer> loadedTypeInitializers;
               private final Map<TypeDescription, byte[]> rawAuxiliaryTypes;

               protected InjectingInitializer(TypeDescription var1, Map<TypeDescription, byte[]> var2, Map<TypeDescription, LoadedTypeInitializer> var3, ClassInjector var4) {
                  this.instrumentedType = var1;
                  this.rawAuxiliaryTypes = var2;
                  this.loadedTypeInitializers = var3;
                  this.classInjector = var4;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     TypeDescription var2 = this.instrumentedType;
                     InjectingInitializer var3 = (InjectingInitializer)var1;
                     if (!var2.equals(var3.instrumentedType)) {
                        return false;
                     } else if (!this.rawAuxiliaryTypes.equals(var3.rawAuxiliaryTypes)) {
                        return false;
                     } else if (!this.loadedTypeInitializers.equals(var3.loadedTypeInitializers)) {
                        return false;
                     } else {
                        return this.classInjector.equals(var3.classInjector);
                     }
                  }
               }

               public int hashCode() {
                  return (((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.rawAuxiliaryTypes.hashCode()) * 31 + this.loadedTypeInitializers.hashCode()) * 31 + this.classInjector.hashCode();
               }

               public boolean isAlive() {
                  return true;
               }

               public void onLoad(Class<?> var1) {
                  Iterator var3 = this.classInjector.inject(this.rawAuxiliaryTypes).entrySet().iterator();

                  while(var3.hasNext()) {
                     Map.Entry var2 = (Map.Entry)var3.next();
                     ((LoadedTypeInitializer)this.loadedTypeInitializers.get(var2.getKey())).onLoad((Class)var2.getValue());
                  }

                  ((LoadedTypeInitializer)this.loadedTypeInitializers.get(this.instrumentedType)).onLoad(var1);
               }
            }
         }

         public static class Eager extends SelfInjection {
            public Eager() {
               this(new NexusAccessor());
            }

            public Eager(NexusAccessor var1) {
               super(var1);
            }

            protected Dispatcher dispatcher(int var1) {
               return new Dispatcher(this.nexusAccessor, var1);
            }

            protected static class Dispatcher extends Dispatcher {
               protected Dispatcher(NexusAccessor var1, int var2) {
                  super(var1, var2);
               }

               public void register(DynamicType var1, @MaybeNull ClassLoader var2, @MaybeNull ProtectionDomain var3, InjectionStrategy var4) {
                  Map var6 = var1.getAuxiliaryTypes();
                  Map var5 = var1.getLoadedTypeInitializers();
                  if (!var6.isEmpty()) {
                     Iterator var7 = var4.resolve(var2, var3).inject(var6).entrySet().iterator();

                     while(var7.hasNext()) {
                        Map.Entry var9 = (Map.Entry)var7.next();
                        ((LoadedTypeInitializer)var5.get(var9.getKey())).onLoad((Class)var9.getValue());
                     }
                  }

                  LoadedTypeInitializer var8 = (LoadedTypeInitializer)var5.get(var1.getTypeDescription());
                  this.nexusAccessor.register(var1.getTypeDescription().getName(), var2, this.identification, var8);
               }
            }
         }

         public static class Lazy extends SelfInjection {
            public Lazy() {
               this(new NexusAccessor());
            }

            public Lazy(NexusAccessor var1) {
               super(var1);
            }

            protected Dispatcher dispatcher(int var1) {
               return new Dispatcher(this.nexusAccessor, var1);
            }

            protected static class Dispatcher extends Dispatcher {
               protected Dispatcher(NexusAccessor var1, int var2) {
                  super(var1, var2);
               }

               public void register(DynamicType var1, @MaybeNull ClassLoader var2, @MaybeNull ProtectionDomain var3, InjectionStrategy var4) {
                  Map var5 = var1.getAuxiliaryTypes();
                  Object var6;
                  if (var5.isEmpty()) {
                     var6 = (LoadedTypeInitializer)var1.getLoadedTypeInitializers().get(var1.getTypeDescription());
                  } else {
                     var6 = new Dispatcher.InjectingInitializer(var1.getTypeDescription(), var5, var1.getLoadedTypeInitializers(), var4.resolve(var2, var3));
                  }

                  this.nexusAccessor.register(var1.getTypeDescription().getName(), var2, this.identification, (LoadedTypeInitializer)var6);
               }
            }
         }

         public static class Split extends SelfInjection {
            public Split() {
               this(new NexusAccessor());
            }

            public Split(NexusAccessor var1) {
               super(var1);
            }

            protected Dispatcher dispatcher(int var1) {
               return new Dispatcher(this.nexusAccessor, var1);
            }

            protected static class Dispatcher extends Dispatcher {
               protected Dispatcher(NexusAccessor var1, int var2) {
                  super(var1, var2);
               }

               public void register(DynamicType var1, @MaybeNull ClassLoader var2, @MaybeNull ProtectionDomain var3, InjectionStrategy var4) {
                  Map var8 = var1.getAuxiliaryTypes();
                  Object var13;
                  if (!var8.isEmpty()) {
                     TypeDescription var6 = var1.getTypeDescription();
                     ClassInjector var7 = var4.resolve(var2, var3);
                     LinkedHashMap var5 = new LinkedHashMap(var8);
                     LinkedHashMap var11 = new LinkedHashMap(var8);

                     Iterator var9;
                     LinkedHashMap var10;
                     TypeDescription var14;
                     for(var9 = var8.keySet().iterator(); var9.hasNext(); var10.remove(var14)) {
                        var14 = (TypeDescription)var9.next();
                        if (var14.getDeclaredAnnotations().isAnnotationPresent(AuxiliaryType.SignatureRelevant.class)) {
                           var10 = var11;
                        } else {
                           var10 = var5;
                        }
                     }

                     Map var12 = var1.getLoadedTypeInitializers();
                     if (!var5.isEmpty()) {
                        var9 = var7.inject(var5).entrySet().iterator();

                        while(var9.hasNext()) {
                           Map.Entry var15 = (Map.Entry)var9.next();
                           ((LoadedTypeInitializer)var12.get(var15.getKey())).onLoad((Class)var15.getValue());
                        }
                     }

                     HashMap var16 = new HashMap(var12);
                     var12.keySet().removeAll(var5.keySet());
                     if (var16.size() > 1) {
                        var13 = new Dispatcher.InjectingInitializer(var6, var11, var16, var7);
                     } else {
                        var13 = (LoadedTypeInitializer)var16.get(var6);
                     }
                  } else {
                     var13 = (LoadedTypeInitializer)var1.getLoadedTypeInitializers().get(var1.getTypeDescription());
                  }

                  this.nexusAccessor.register(var1.getTypeDescription().getName(), var2, this.identification, (LoadedTypeInitializer)var13);
               }
            }
         }
      }
   }

   public interface InjectionStrategy {
      ClassInjector resolve(@MaybeNull ClassLoader var1, @MaybeNull ProtectionDomain var2);

      public static enum Disabled implements InjectionStrategy {
         private static final Disabled[] $VALUES;
         INSTANCE;

         static {
            Disabled var0 = new Disabled("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Disabled[]{var0};
         }

         public ClassInjector resolve(@MaybeNull ClassLoader var1, @MaybeNull ProtectionDomain var2) {
            throw new IllegalStateException("Class injection is disabled");
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class UsingInstrumentation implements InjectionStrategy {
         private final File folder;
         private final Instrumentation instrumentation;

         public UsingInstrumentation(Instrumentation var1, File var2) {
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
               UsingInstrumentation var3 = (UsingInstrumentation)var1;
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

         public ClassInjector resolve(@MaybeNull ClassLoader var1, @MaybeNull ProtectionDomain var2) {
            ClassInjector var3;
            if (var1 == null) {
               var3 = ClassInjector.UsingInstrumentation.of(this.folder, ClassInjector.UsingInstrumentation.Target.BOOTSTRAP, this.instrumentation);
            } else {
               var3 = AgentBuilder.InjectionStrategy.UsingReflection.INSTANCE.resolve(var1, var2);
            }

            return var3;
         }
      }

      public static enum UsingJna implements InjectionStrategy {
         private static final UsingJna[] $VALUES;
         INSTANCE;

         static {
            UsingJna var0 = new UsingJna("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new UsingJna[]{var0};
         }

         public ClassInjector resolve(@MaybeNull ClassLoader var1, @MaybeNull ProtectionDomain var2) {
            if (ClassInjector.UsingJna.isAvailable()) {
               return new ClassInjector.UsingJna(var1, var2);
            } else {
               throw new IllegalStateException("JNA-based injection is not available on the current VM");
            }
         }
      }

      public static enum UsingReflection implements InjectionStrategy {
         private static final UsingReflection[] $VALUES;
         INSTANCE;

         static {
            UsingReflection var0 = new UsingReflection("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new UsingReflection[]{var0};
         }

         public ClassInjector resolve(@MaybeNull ClassLoader var1, @MaybeNull ProtectionDomain var2) {
            if (var1 != null) {
               if (ClassInjector.UsingReflection.isAvailable()) {
                  return new ClassInjector.UsingReflection(var1, var2);
               } else {
                  throw new IllegalStateException("Reflection-based injection is not available on the current VM");
               }
            } else {
               throw new IllegalStateException("Cannot inject auxiliary class into bootstrap loader using reflection");
            }
         }
      }

      public static enum UsingUnsafe implements InjectionStrategy {
         private static final UsingUnsafe[] $VALUES;
         INSTANCE;

         static {
            UsingUnsafe var0 = new UsingUnsafe("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new UsingUnsafe[]{var0};
         }

         public ClassInjector resolve(@MaybeNull ClassLoader var1, @MaybeNull ProtectionDomain var2) {
            if (ClassInjector.UsingUnsafe.isAvailable()) {
               return new ClassInjector.UsingUnsafe(var1, var2);
            } else {
               throw new IllegalStateException("Unsafe-based injection is not available on the current VM");
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class OfFactory implements InjectionStrategy {
            private final ClassInjector.UsingUnsafe.Factory factory;

            public OfFactory(ClassInjector.UsingUnsafe.Factory var1) {
               this.factory = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.factory.equals(((OfFactory)var1).factory);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.factory.hashCode();
            }

            public ClassInjector resolve(@MaybeNull ClassLoader var1, @MaybeNull ProtectionDomain var2) {
               return this.factory.make(var1, var2);
            }
         }
      }
   }

   public interface InstallationListener {
      @AlwaysNull
      Throwable SUPPRESS_ERROR;

      void onAfterWarmUp(Map<Class<?>, byte[]> var1, ResettableClassFileTransformer var2, boolean var3);

      void onBeforeInstall(Instrumentation var1, ResettableClassFileTransformer var2);

      void onBeforeWarmUp(Set<Class<?>> var1, ResettableClassFileTransformer var2);

      @MaybeNull
      Throwable onError(Instrumentation var1, ResettableClassFileTransformer var2, Throwable var3);

      void onInstall(Instrumentation var1, ResettableClassFileTransformer var2);

      void onReset(Instrumentation var1, ResettableClassFileTransformer var2);

      void onWarmUpError(Class<?> var1, ResettableClassFileTransformer var2, Throwable var3);

      public abstract static class Adapter implements InstallationListener {
         public void onAfterWarmUp(Map<Class<?>, byte[]> var1, ResettableClassFileTransformer var2, boolean var3) {
         }

         public void onBeforeInstall(Instrumentation var1, ResettableClassFileTransformer var2) {
         }

         public void onBeforeWarmUp(Set<Class<?>> var1, ResettableClassFileTransformer var2) {
         }

         public Throwable onError(Instrumentation var1, ResettableClassFileTransformer var2, Throwable var3) {
            return var3;
         }

         public void onInstall(Instrumentation var1, ResettableClassFileTransformer var2) {
         }

         public void onReset(Instrumentation var1, ResettableClassFileTransformer var2) {
         }

         public void onWarmUpError(Class<?> var1, ResettableClassFileTransformer var2, Throwable var3) {
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Compound implements InstallationListener {
         private final List<InstallationListener> installationListeners;

         public Compound(List<? extends InstallationListener> var1) {
            this.installationListeners = new ArrayList();
            Iterator var3 = var1.iterator();

            while(var3.hasNext()) {
               InstallationListener var2 = (InstallationListener)var3.next();
               if (var2 instanceof Compound) {
                  this.installationListeners.addAll(((Compound)var2).installationListeners);
               } else if (!(var2 instanceof NoOp)) {
                  this.installationListeners.add(var2);
               }
            }

         }

         public Compound(InstallationListener... var1) {
            this(Arrays.asList(var1));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.installationListeners.equals(((Compound)var1).installationListeners);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.installationListeners.hashCode();
         }

         public void onAfterWarmUp(Map<Class<?>, byte[]> var1, ResettableClassFileTransformer var2, boolean var3) {
            Iterator var4 = this.installationListeners.iterator();

            while(var4.hasNext()) {
               ((InstallationListener)var4.next()).onAfterWarmUp(var1, var2, var3);
            }

         }

         public void onBeforeInstall(Instrumentation var1, ResettableClassFileTransformer var2) {
            Iterator var3 = this.installationListeners.iterator();

            while(var3.hasNext()) {
               ((InstallationListener)var3.next()).onBeforeInstall(var1, var2);
            }

         }

         public void onBeforeWarmUp(Set<Class<?>> var1, ResettableClassFileTransformer var2) {
            Iterator var3 = this.installationListeners.iterator();

            while(var3.hasNext()) {
               ((InstallationListener)var3.next()).onBeforeWarmUp(var1, var2);
            }

         }

         @MaybeNull
         public Throwable onError(Instrumentation var1, ResettableClassFileTransformer var2, Throwable var3) {
            InstallationListener var5;
            for(Iterator var4 = this.installationListeners.iterator(); var4.hasNext(); var3 = var5.onError(var1, var2, var3)) {
               var5 = (InstallationListener)var4.next();
               if (var3 == SUPPRESS_ERROR) {
                  return SUPPRESS_ERROR;
               }
            }

            return var3;
         }

         public void onInstall(Instrumentation var1, ResettableClassFileTransformer var2) {
            Iterator var3 = this.installationListeners.iterator();

            while(var3.hasNext()) {
               ((InstallationListener)var3.next()).onInstall(var1, var2);
            }

         }

         public void onReset(Instrumentation var1, ResettableClassFileTransformer var2) {
            Iterator var3 = this.installationListeners.iterator();

            while(var3.hasNext()) {
               ((InstallationListener)var3.next()).onReset(var1, var2);
            }

         }

         public void onWarmUpError(Class<?> var1, ResettableClassFileTransformer var2, Throwable var3) {
            Iterator var4 = this.installationListeners.iterator();

            while(var4.hasNext()) {
               ((InstallationListener)var4.next()).onWarmUpError(var1, var2, var3);
            }

         }
      }

      public static enum ErrorSuppressing implements InstallationListener {
         private static final ErrorSuppressing[] $VALUES;
         INSTANCE;

         static {
            ErrorSuppressing var0 = new ErrorSuppressing("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ErrorSuppressing[]{var0};
         }

         public void onAfterWarmUp(Map<Class<?>, byte[]> var1, ResettableClassFileTransformer var2, boolean var3) {
         }

         public void onBeforeInstall(Instrumentation var1, ResettableClassFileTransformer var2) {
         }

         public void onBeforeWarmUp(Set<Class<?>> var1, ResettableClassFileTransformer var2) {
         }

         @MaybeNull
         public Throwable onError(Instrumentation var1, ResettableClassFileTransformer var2, Throwable var3) {
            return SUPPRESS_ERROR;
         }

         public void onInstall(Instrumentation var1, ResettableClassFileTransformer var2) {
         }

         public void onReset(Instrumentation var1, ResettableClassFileTransformer var2) {
         }

         public void onWarmUpError(Class<?> var1, ResettableClassFileTransformer var2, Throwable var3) {
         }
      }

      public static enum NoOp implements InstallationListener {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public void onAfterWarmUp(Map<Class<?>, byte[]> var1, ResettableClassFileTransformer var2, boolean var3) {
         }

         public void onBeforeInstall(Instrumentation var1, ResettableClassFileTransformer var2) {
         }

         public void onBeforeWarmUp(Set<Class<?>> var1, ResettableClassFileTransformer var2) {
         }

         public Throwable onError(Instrumentation var1, ResettableClassFileTransformer var2, Throwable var3) {
            return var3;
         }

         public void onInstall(Instrumentation var1, ResettableClassFileTransformer var2) {
         }

         public void onReset(Instrumentation var1, ResettableClassFileTransformer var2) {
         }

         public void onWarmUpError(Class<?> var1, ResettableClassFileTransformer var2, Throwable var3) {
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class StreamWriting implements InstallationListener {
         protected static final String PREFIX = "[Byte Buddy]";
         private final PrintStream printStream;

         public StreamWriting(PrintStream var1) {
            this.printStream = var1;
         }

         public static InstallationListener toSystemError() {
            return new StreamWriting(System.err);
         }

         public static InstallationListener toSystemOut() {
            return new StreamWriting(System.out);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.printStream.equals(((StreamWriting)var1).printStream);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.printStream.hashCode();
         }

         public void onAfterWarmUp(Map<Class<?>, byte[]> var1, ResettableClassFileTransformer var2, boolean var3) {
            PrintStream var5 = this.printStream;
            String var4;
            if (var3) {
               var4 = "transformed";
            } else {
               var4 = "not transformed";
            }

            var5.printf("[Byte Buddy] AFTER_WARMUP %s %s on %s%n", var4, var2, var1.keySet());
         }

         public void onBeforeInstall(Instrumentation var1, ResettableClassFileTransformer var2) {
            this.printStream.printf("[Byte Buddy] BEFORE_INSTALL %s on %s%n", var2, var1);
         }

         public void onBeforeWarmUp(Set<Class<?>> var1, ResettableClassFileTransformer var2) {
            this.printStream.printf("[Byte Buddy] BEFORE_WARMUP %s on %s%n", var2, var1);
         }

         public Throwable onError(Instrumentation param1, ResettableClassFileTransformer param2, Throwable param3) {
            // $FF: Couldn't be decompiled
         }

         public void onInstall(Instrumentation var1, ResettableClassFileTransformer var2) {
            this.printStream.printf("[Byte Buddy] INSTALL %s on %s%n", var2, var1);
         }

         public void onReset(Instrumentation var1, ResettableClassFileTransformer var2) {
            this.printStream.printf("[Byte Buddy] RESET %s on %s%n", var2, var1);
         }

         public void onWarmUpError(Class<?> param1, ResettableClassFileTransformer param2, Throwable param3) {
            // $FF: Couldn't be decompiled
         }
      }
   }

   public static enum LambdaInstrumentationStrategy {
      private static final LambdaInstrumentationStrategy[] $VALUES;
      DISABLED,
      ENABLED;

      static {
         LambdaInstrumentationStrategy var1 = new LambdaInstrumentationStrategy("ENABLED", 0) {
            protected void apply(ByteBuddy var1, Instrumentation var2, ClassFileTransformer var3) {
               if (LambdaFactory.register(var3, new LambdaInstanceFactory(var1))) {
                  Class var5;
                  try {
                     var5 = Class.forName("java.lang.invoke.LambdaMetafactory");
                  } catch (ClassNotFoundException var4) {
                     return;
                  }

                  var1.with(Implementation.Context.Disabled.Factory.INSTANCE).redefine(var5).method(ElementMatchers.isPublic().and(ElementMatchers.named("metafactory"))).intercept(new Implementation.Simple(new ByteCodeAppender[]{AgentBuilder.LambdaInstrumentationStrategy.LambdaMetafactoryFactory.REGULAR})).method(ElementMatchers.isPublic().and(ElementMatchers.named("altMetafactory"))).intercept(new Implementation.Simple(new ByteCodeAppender[]{AgentBuilder.LambdaInstrumentationStrategy.LambdaMetafactoryFactory.ALTERNATIVE})).make().load(var5.getClassLoader(), ClassReloadingStrategy.of(var2));
               }

            }

            protected boolean isInstrumented(@MaybeNull Class<?> var1) {
               return true;
            }
         };
         ENABLED = var1;
         LambdaInstrumentationStrategy var0 = new LambdaInstrumentationStrategy("DISABLED", 1) {
            protected void apply(ByteBuddy var1, Instrumentation var2, ClassFileTransformer var3) {
            }

            protected boolean isInstrumented(@MaybeNull Class<?> var1) {
               boolean var2;
               if (var1 != null && var1.getName().contains("/")) {
                  var2 = false;
               } else {
                  var2 = true;
               }

               return var2;
            }
         };
         DISABLED = var0;
         $VALUES = new LambdaInstrumentationStrategy[]{var1, var0};
      }

      private LambdaInstrumentationStrategy() {
      }

      // $FF: synthetic method
      LambdaInstrumentationStrategy(Object var3) {
         this();
      }

      public static LambdaInstrumentationStrategy of(boolean var0) {
         LambdaInstrumentationStrategy var1;
         if (var0) {
            var1 = ENABLED;
         } else {
            var1 = DISABLED;
         }

         return var1;
      }

      public static void release(ClassFileTransformer var0, Instrumentation var1) {
         if (LambdaFactory.release(var0)) {
            try {
               ClassReloadingStrategy.of(var1).reset(Class.forName("java.lang.invoke.LambdaMetafactory"));
            } catch (Exception var2) {
               throw new IllegalStateException("Could not release lambda transformer", var2);
            }
         }

      }

      protected abstract void apply(ByteBuddy var1, Instrumentation var2, ClassFileTransformer var3);

      public boolean isEnabled() {
         boolean var1;
         if (this == ENABLED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      protected abstract boolean isInstrumented(@MaybeNull Class<?> var1);

      @HashCodeAndEqualsPlugin.Enhance
      protected static class LambdaInstanceFactory {
         private static final String FIELD_PREFIX = "arg$";
         private static final String LAMBDA_FACTORY = "get$Lambda";
         private static final AtomicInteger LAMBDA_NAME_COUNTER = new AtomicInteger();
         private static final String LAMBDA_TYPE_INFIX = "$$Lambda$ByteBuddy$";
         @AlwaysNull
         private static final Class<?> NOT_PREVIOUSLY_DEFINED;
         private final ByteBuddy byteBuddy;

         protected LambdaInstanceFactory(ByteBuddy var1) {
            this.byteBuddy = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.byteBuddy.equals(((LambdaInstanceFactory)var1).byteBuddy);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.byteBuddy.hashCode();
         }

         public byte[] make(Object param1, String param2, Object param3, Object param4, Object param5, Object param6, boolean param7, List<Class<?>> param8, List<?> param9, Collection<? extends ClassFileTransformer> param10) {
            // $FF: Couldn't be decompiled
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class BridgeMethodImplementation implements Implementation {
            private final JavaConstant.MethodType lambdaMethod;
            private final String lambdaMethodName;

            protected BridgeMethodImplementation(String var1, JavaConstant.MethodType var2) {
               this.lambdaMethodName = var1;
               this.lambdaMethod = var2;
            }

            public ByteCodeAppender appender(Implementation.Target var1) {
               return new Appender(var1.invokeSuper(new MethodDescription.SignatureToken(this.lambdaMethodName, this.lambdaMethod.getReturnType(), this.lambdaMethod.getParameterTypes())));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  String var2 = this.lambdaMethodName;
                  BridgeMethodImplementation var3 = (BridgeMethodImplementation)var1;
                  if (!var2.equals(var3.lambdaMethodName)) {
                     return false;
                  } else {
                     return this.lambdaMethod.equals(var3.lambdaMethod);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.lambdaMethodName.hashCode()) * 31 + this.lambdaMethod.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class Appender implements ByteCodeAppender {
               private final Implementation.SpecialMethodInvocation bridgeTargetInvocation;

               protected Appender(Implementation.SpecialMethodInvocation var1) {
                  this.bridgeTargetInvocation = var1;
               }

               public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
                  StackManipulation var6 = MethodVariableAccess.allArgumentsOf(var3).asBridgeOf(this.bridgeTargetInvocation.getMethodDescription()).prependThisReference();
                  Implementation.SpecialMethodInvocation var5 = this.bridgeTargetInvocation;
                  Object var4;
                  if (var5.getMethodDescription().getReturnType().asErasure().isAssignableTo(var3.getReturnType().asErasure())) {
                     var4 = StackManipulation.Trivial.INSTANCE;
                  } else {
                     var4 = TypeCasting.to(var3.getReturnType());
                  }

                  return (new ByteCodeAppender.Compound(new ByteCodeAppender[]{new ByteCodeAppender.Simple(new StackManipulation[]{var6, var5, (StackManipulation)var4, MethodReturn.of(var3.getReturnType())})})).apply(var1, var2, var3);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.bridgeTargetInvocation.equals(((Appender)var1).bridgeTargetInvocation);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.bridgeTargetInvocation.hashCode();
               }
            }
         }

         protected static enum ConstructorImplementation implements Implementation {
            private static final ConstructorImplementation[] $VALUES;
            INSTANCE;

            private final transient MethodDescription.InDefinedShape objectConstructor = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isConstructor())).getOnly();

            static {
               ConstructorImplementation var0 = new ConstructorImplementation("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ConstructorImplementation[]{var0};
            }

            public ByteCodeAppender appender(Implementation.Target var1) {
               return new Appender(var1.getInstrumentedType().getDeclaredFields());
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class Appender implements ByteCodeAppender {
               private final List<FieldDescription.InDefinedShape> declaredFields;

               protected Appender(List<FieldDescription.InDefinedShape> var1) {
                  this.declaredFields = var1;
               }

               public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
                  ArrayList var6 = new ArrayList(this.declaredFields.size() * 3);
                  Iterator var4 = var3.getParameters().iterator();

                  while(var4.hasNext()) {
                     ParameterDescription var5 = (ParameterDescription)var4.next();
                     var6.add(MethodVariableAccess.loadThis());
                     var6.add(MethodVariableAccess.load(var5));
                     var6.add(FieldAccess.forField((FieldDescription.InDefinedShape)this.declaredFields.get(var5.getIndex())).write());
                  }

                  return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), MethodInvocation.invoke(AgentBuilder.LambdaInstrumentationStrategy.LambdaInstanceFactory.ConstructorImplementation.INSTANCE.objectConstructor), new StackManipulation.Compound(var6), MethodReturn.VOID})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.declaredFields.equals(((Appender)var1).declaredFields);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.declaredFields.hashCode();
               }
            }
         }

         protected static enum FactoryImplementation implements Implementation {
            private static final FactoryImplementation[] $VALUES;
            INSTANCE;

            static {
               FactoryImplementation var0 = new FactoryImplementation("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new FactoryImplementation[]{var0};
            }

            public ByteCodeAppender appender(Implementation.Target var1) {
               return new Appender(var1.getInstrumentedType());
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class Appender implements ByteCodeAppender {
               private final TypeDescription instrumentedType;

               protected Appender(TypeDescription var1) {
                  this.instrumentedType = var1;
               }

               public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
                  return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(this.instrumentedType), Duplication.SINGLE, MethodVariableAccess.allArgumentsOf(var3), MethodInvocation.invoke((MethodDescription.InDefinedShape)((MethodList)this.instrumentedType.getDeclaredMethods().filter(ElementMatchers.isConstructor())).getOnly()), MethodReturn.REFERENCE})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.instrumentedType.equals(((Appender)var1).instrumentedType);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class LambdaMethodImplementation implements Implementation {
            private final JavaConstant.MethodType specializedLambdaMethod;
            private final JavaConstant.MethodHandle targetMethod;
            private final TypeDescription targetType;

            protected LambdaMethodImplementation(TypeDescription var1, JavaConstant.MethodHandle var2, JavaConstant.MethodType var3) {
               this.targetType = var1;
               this.targetMethod = var2;
               this.specializedLambdaMethod = var3;
            }

            public ByteCodeAppender appender(Implementation.Target var1) {
               return AgentBuilder.LambdaInstrumentationStrategy.LambdaInstanceFactory.LambdaMethodImplementation.Appender.of((MethodDescription)((MethodList)this.targetMethod.getOwnerType().getDeclaredMethods().filter(ElementMatchers.hasMethodName(this.targetMethod.getName()).and(ElementMatchers.returns(this.targetMethod.getReturnType())).and(ElementMatchers.takesArguments((Iterable)this.targetMethod.getParameterTypes())))).getOnly(), this.specializedLambdaMethod, var1.getInstrumentedType().getDeclaredFields(), this.targetMethod.getHandleType(), this.targetType);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  TypeDescription var2 = this.targetType;
                  LambdaMethodImplementation var3 = (LambdaMethodImplementation)var1;
                  if (!var2.equals(var3.targetType)) {
                     return false;
                  } else if (!this.targetMethod.equals(var3.targetMethod)) {
                     return false;
                  } else {
                     return this.specializedLambdaMethod.equals(var3.specializedLambdaMethod);
                  }
               }
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.targetMethod.hashCode()) * 31 + this.specializedLambdaMethod.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class Appender implements ByteCodeAppender {
               private static final Dispatcher LOOKUP_DATA_DISPATCHER = dispatcher();
               private final List<FieldDescription.InDefinedShape> declaredFields;
               private final Dispatcher dispatcher;
               private final JavaConstant.MethodType specializedLambdaMethod;
               private final MethodDescription targetMethod;

               protected Appender(MethodDescription var1, JavaConstant.MethodType var2, List<FieldDescription.InDefinedShape> var3, Dispatcher var4) {
                  this.targetMethod = var1;
                  this.specializedLambdaMethod = var2;
                  this.declaredFields = var3;
                  this.dispatcher = var4;
               }

               private static Dispatcher dispatcher() {
                  try {
                     Class var0 = Class.forName("java.lang.invoke.MethodHandles$Lookup", false, (ClassLoader)null);
                     var0.getMethod("classData", var0, String.class, Class.class);
                     MethodDescription.ForLoadedMethod var2 = new MethodDescription.ForLoadedMethod(Class.forName("java.lang.invoke.MethodHandle", false, (ClassLoader)null).getMethod("invokeExact", Object[].class));
                     Dispatcher.UsingMethodHandle var3 = new Dispatcher.UsingMethodHandle(var2);
                     return var3;
                  } catch (Exception var1) {
                     return AgentBuilder.LambdaInstrumentationStrategy.LambdaInstanceFactory.LambdaMethodImplementation.Appender.Dispatcher.UsingDirectInvocation.INSTANCE;
                  }
               }

               protected static ByteCodeAppender of(MethodDescription var0, JavaConstant.MethodType var1, List<FieldDescription.InDefinedShape> var2, JavaConstant.MethodHandle.HandleType var3, TypeDescription var4) {
                  Object var5;
                  if (var3 != JavaConstant.MethodHandle.HandleType.INVOKE_SPECIAL && var0.getDeclaringType().asErasure().isVisibleTo(var4)) {
                     var5 = AgentBuilder.LambdaInstrumentationStrategy.LambdaInstanceFactory.LambdaMethodImplementation.Appender.Dispatcher.UsingDirectInvocation.INSTANCE;
                  } else {
                     var5 = LOOKUP_DATA_DISPATCHER;
                  }

                  return new Appender(var0, var1, var2, (Dispatcher)var5);
               }

               public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
                  ArrayList var5 = new ArrayList(this.declaredFields.size() * 2 + 1);
                  Iterator var6 = this.declaredFields.iterator();

                  while(var6.hasNext()) {
                     FieldDescription.InDefinedShape var4 = (FieldDescription.InDefinedShape)var6.next();
                     var5.add(MethodVariableAccess.loadThis());
                     var5.add(FieldAccess.forField(var4).read());
                  }

                  ArrayList var8 = new ArrayList(var3.getParameters().size() * 2);
                  Iterator var11 = var3.getParameters().iterator();

                  while(var11.hasNext()) {
                     ParameterDescription var14 = (ParameterDescription)var11.next();
                     var8.add(MethodVariableAccess.load(var14));
                     var8.add(Assigner.DEFAULT.assign(var14.getType(), ((TypeDescription)this.specializedLambdaMethod.getParameterTypes().get(var14.getIndex())).asGenericType(), Assigner.Typing.DYNAMIC));
                  }

                  Object var12;
                  if (this.targetMethod.isConstructor()) {
                     var12 = new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(this.targetMethod.getDeclaringType().asErasure()), Duplication.SINGLE});
                  } else {
                     var12 = StackManipulation.Trivial.INSTANCE;
                  }

                  StackManipulation var15 = this.dispatcher.initialize();
                  StackManipulation.Compound var7 = new StackManipulation.Compound(var5);
                  StackManipulation.Compound var9 = new StackManipulation.Compound(var8);
                  StackManipulation var10 = this.dispatcher.invoke(this.targetMethod);
                  Assigner var16 = Assigner.DEFAULT;
                  TypeDescription.Generic var13;
                  if (this.targetMethod.isConstructor()) {
                     var13 = this.targetMethod.getDeclaringType().asGenericType();
                  } else {
                     var13 = this.targetMethod.getReturnType();
                  }

                  return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var12, var15, var7, var9, var10, var16.assign(var13, this.specializedLambdaMethod.getReturnType().asGenericType(), Assigner.Typing.DYNAMIC), MethodReturn.of(this.specializedLambdaMethod.getReturnType())})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     MethodDescription var2 = this.targetMethod;
                     Appender var3 = (Appender)var1;
                     if (!var2.equals(var3.targetMethod)) {
                        return false;
                     } else if (!this.specializedLambdaMethod.equals(var3.specializedLambdaMethod)) {
                        return false;
                     } else if (!this.declaredFields.equals(var3.declaredFields)) {
                        return false;
                     } else {
                        return this.dispatcher.equals(var3.dispatcher);
                     }
                  }
               }

               public int hashCode() {
                  return (((this.getClass().hashCode() * 31 + this.targetMethod.hashCode()) * 31 + this.specializedLambdaMethod.hashCode()) * 31 + this.declaredFields.hashCode()) * 31 + this.dispatcher.hashCode();
               }

               protected interface Dispatcher {
                  StackManipulation initialize();

                  StackManipulation invoke(MethodDescription var1);

                  public static enum UsingDirectInvocation implements Dispatcher {
                     private static final UsingDirectInvocation[] $VALUES;
                     INSTANCE;

                     static {
                        UsingDirectInvocation var0 = new UsingDirectInvocation("INSTANCE", 0);
                        INSTANCE = var0;
                        $VALUES = new UsingDirectInvocation[]{var0};
                     }

                     public StackManipulation initialize() {
                        return StackManipulation.Trivial.INSTANCE;
                     }

                     public StackManipulation invoke(MethodDescription var1) {
                        return MethodInvocation.invoke(var1);
                     }
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  public static class UsingMethodHandle extends StackManipulation.AbstractBase implements Dispatcher {
                     private final MethodDescription.InDefinedShape invokeExact;

                     protected UsingMethodHandle(MethodDescription.InDefinedShape var1) {
                        this.invokeExact = var1;
                     }

                     public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
                        var1.visitLdcInsn(new ConstantDynamic("_", "Ljava/lang/invoke/MethodHandle;", new Handle(6, "java/lang/invoke/MethodHandles", "classData", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", false), new Object[0]));
                        return new StackManipulation.Size(1, 1);
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           return this.invokeExact.equals(((UsingMethodHandle)var1).invokeExact);
                        }
                     }

                     public int hashCode() {
                        return this.getClass().hashCode() * 31 + this.invokeExact.hashCode();
                     }

                     public StackManipulation initialize() {
                        return this;
                     }

                     public StackManipulation invoke(MethodDescription var1) {
                        return MethodInvocation.invoke(this.invokeExact);
                     }
                  }
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class SerializationImplementation implements Implementation {
            private final JavaConstant.MethodType lambdaMethod;
            private final String lambdaMethodName;
            private final TypeDescription lambdaType;
            private final JavaConstant.MethodType specializedMethod;
            private final JavaConstant.MethodHandle targetMethod;
            private final TypeDescription targetType;

            protected SerializationImplementation(TypeDescription var1, TypeDescription var2, String var3, JavaConstant.MethodType var4, JavaConstant.MethodHandle var5, JavaConstant.MethodType var6) {
               this.targetType = var1;
               this.lambdaType = var2;
               this.lambdaMethodName = var3;
               this.lambdaMethod = var4;
               this.targetMethod = var5;
               this.specializedMethod = var6;
            }

            public ByteCodeAppender appender(Implementation.Target var1) {
               TypeDescription var3;
               try {
                  var3 = TypeDescription.ForLoadedType.of(Class.forName("java.lang.invoke.SerializedLambda"));
               } catch (ClassNotFoundException var5) {
                  throw new IllegalStateException("Cannot find class for lambda serialization", var5);
               }

               ArrayList var2 = new ArrayList(var1.getInstrumentedType().getDeclaredFields().size());
               Iterator var6 = var1.getInstrumentedType().getDeclaredFields().iterator();

               while(var6.hasNext()) {
                  FieldDescription.InDefinedShape var4 = (FieldDescription.InDefinedShape)var6.next();
                  var2.add(new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), FieldAccess.forField(var4).read(), Assigner.DEFAULT.assign(var4.getType(), TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), Assigner.Typing.STATIC)}));
               }

               return new ByteCodeAppender.Simple(new StackManipulation[]{new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(var3), Duplication.SINGLE, ClassConstant.of(this.targetType), new TextConstant(this.lambdaType.getInternalName()), new TextConstant(this.lambdaMethodName), new TextConstant(this.lambdaMethod.getDescriptor()), IntegerConstant.forValue(this.targetMethod.getHandleType().getIdentifier()), new TextConstant(this.targetMethod.getOwnerType().getInternalName()), new TextConstant(this.targetMethod.getName()), new TextConstant(this.targetMethod.getDescriptor()), new TextConstant(this.specializedMethod.getDescriptor()), ArrayFactory.forType(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)).withValues(var2), MethodInvocation.invoke((MethodDescription.InDefinedShape)((MethodList)var3.getDeclaredMethods().filter(ElementMatchers.isConstructor())).getOnly()), MethodReturn.REFERENCE})});
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  String var2 = this.lambdaMethodName;
                  SerializationImplementation var3 = (SerializationImplementation)var1;
                  if (!var2.equals(var3.lambdaMethodName)) {
                     return false;
                  } else if (!this.targetType.equals(var3.targetType)) {
                     return false;
                  } else if (!this.lambdaType.equals(var3.lambdaType)) {
                     return false;
                  } else if (!this.lambdaMethod.equals(var3.lambdaMethod)) {
                     return false;
                  } else if (!this.targetMethod.equals(var3.targetMethod)) {
                     return false;
                  } else {
                     return this.specializedMethod.equals(var3.specializedMethod);
                  }
               }
            }

            public int hashCode() {
               return (((((this.getClass().hashCode() * 31 + this.targetType.hashCode()) * 31 + this.lambdaType.hashCode()) * 31 + this.lambdaMethodName.hashCode()) * 31 + this.lambdaMethod.hashCode()) * 31 + this.targetMethod.hashCode()) * 31 + this.specializedMethod.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }
         }
      }

      protected static enum LambdaMetafactoryFactory implements ByteCodeAppender {
         private static final LambdaMetafactoryFactory[] $VALUES;
         ALTERNATIVE;

         private static final Loader LOADER;
         REGULAR;

         private final int localVariableLength;
         private final int stackSize;

         static {
            LambdaMetafactoryFactory var0 = new LambdaMetafactoryFactory("REGULAR", 0, 6, 11) {
               protected void onDispatch(MethodVisitor var1) {
                  var1.visitInsn(3);
                  var1.visitVarInsn(54, 6);
                  var1.visitMethodInsn(184, "java/util/Collections", "emptyList", "()Ljava/util/List;", false);
                  var1.visitVarInsn(58, 7);
                  var1.visitMethodInsn(184, "java/util/Collections", "emptyList", "()Ljava/util/List;", false);
                  var1.visitVarInsn(58, 8);
                  var1.visitFrame(1, 3, new Object[]{Opcodes.INTEGER, "java/util/List", "java/util/List"}, 0, (Object[])null);
               }
            };
            REGULAR = var0;
            LambdaMetafactoryFactory var1 = new LambdaMetafactoryFactory("ALTERNATIVE", 1, 6, 16) {
               protected void onDispatch(MethodVisitor var1) {
                  var1.visitVarInsn(25, 3);
                  var1.visitInsn(6);
                  var1.visitInsn(50);
                  var1.visitTypeInsn(192, "java/lang/Integer");
                  var1.visitMethodInsn(182, "java/lang/Integer", "intValue", "()I", false);
                  var1.visitVarInsn(54, 4);
                  var1.visitInsn(7);
                  var1.visitVarInsn(54, 5);
                  var1.visitVarInsn(21, 4);
                  var1.visitInsn(5);
                  var1.visitInsn(126);
                  Label var2 = new Label();
                  var1.visitJumpInsn(153, var2);
                  var1.visitVarInsn(25, 3);
                  var1.visitVarInsn(21, 5);
                  var1.visitIincInsn(5, 1);
                  var1.visitInsn(50);
                  var1.visitTypeInsn(192, "java/lang/Integer");
                  var1.visitMethodInsn(182, "java/lang/Integer", "intValue", "()I", false);
                  var1.visitVarInsn(54, 7);
                  var1.visitVarInsn(21, 7);
                  var1.visitTypeInsn(189, "java/lang/Class");
                  var1.visitVarInsn(58, 6);
                  var1.visitVarInsn(25, 3);
                  var1.visitVarInsn(21, 5);
                  var1.visitVarInsn(25, 6);
                  var1.visitInsn(3);
                  var1.visitVarInsn(21, 7);
                  var1.visitMethodInsn(184, "java/lang/System", "arraycopy", "(Ljava/lang/Object;ILjava/lang/Object;II)V", false);
                  var1.visitVarInsn(21, 5);
                  var1.visitVarInsn(21, 7);
                  var1.visitInsn(96);
                  var1.visitVarInsn(54, 5);
                  Label var3 = new Label();
                  var1.visitJumpInsn(167, var3);
                  var1.visitLabel(var2);
                  var1.visitFrame(1, 2, new Object[]{Opcodes.INTEGER, Opcodes.INTEGER}, 0, (Object[])null);
                  var1.visitInsn(3);
                  var1.visitTypeInsn(189, "java/lang/Class");
                  var1.visitVarInsn(58, 6);
                  var1.visitLabel(var3);
                  var1.visitFrame(1, 1, new Object[]{"[Ljava/lang/Class;"}, 0, (Object[])null);
                  var1.visitVarInsn(21, 4);
                  var1.visitInsn(5);
                  var1.visitInsn(126);
                  var2 = new Label();
                  var1.visitJumpInsn(153, var2);
                  var1.visitVarInsn(25, 3);
                  var1.visitVarInsn(21, 5);
                  var1.visitIincInsn(5, 1);
                  var1.visitInsn(50);
                  var1.visitTypeInsn(192, "java/lang/Integer");
                  var1.visitMethodInsn(182, "java/lang/Integer", "intValue", "()I", false);
                  var1.visitVarInsn(54, 8);
                  var1.visitVarInsn(21, 8);
                  var1.visitTypeInsn(189, "java/lang/invoke/MethodType");
                  var1.visitVarInsn(58, 7);
                  var1.visitVarInsn(25, 3);
                  var1.visitVarInsn(21, 5);
                  var1.visitVarInsn(25, 7);
                  var1.visitInsn(3);
                  var1.visitVarInsn(21, 8);
                  var1.visitMethodInsn(184, "java/lang/System", "arraycopy", "(Ljava/lang/Object;ILjava/lang/Object;II)V", false);
                  var3 = new Label();
                  var1.visitJumpInsn(167, var3);
                  var1.visitLabel(var2);
                  var1.visitFrame(3, 0, (Object[])null, 0, (Object[])null);
                  var1.visitInsn(3);
                  var1.visitTypeInsn(189, "java/lang/invoke/MethodType");
                  var1.visitVarInsn(58, 7);
                  var1.visitLabel(var3);
                  var1.visitFrame(1, 1, new Object[]{"[Ljava/lang/invoke/MethodType;"}, 0, (Object[])null);
                  var1.visitVarInsn(25, 3);
                  var1.visitInsn(3);
                  var1.visitInsn(50);
                  var1.visitTypeInsn(192, "java/lang/invoke/MethodType");
                  var1.visitVarInsn(58, 8);
                  var1.visitVarInsn(25, 3);
                  var1.visitInsn(4);
                  var1.visitInsn(50);
                  var1.visitTypeInsn(192, "java/lang/invoke/MethodHandle");
                  var1.visitVarInsn(58, 9);
                  var1.visitVarInsn(25, 3);
                  var1.visitInsn(5);
                  var1.visitInsn(50);
                  var1.visitTypeInsn(192, "java/lang/invoke/MethodType");
                  var1.visitVarInsn(58, 10);
                  var1.visitVarInsn(21, 4);
                  var1.visitInsn(4);
                  var1.visitInsn(126);
                  var2 = new Label();
                  var1.visitJumpInsn(153, var2);
                  var1.visitInsn(4);
                  var3 = new Label();
                  var1.visitJumpInsn(167, var3);
                  var1.visitLabel(var2);
                  var1.visitFrame(1, 3, new Object[]{"java/lang/invoke/MethodType", "java/lang/invoke/MethodHandle", "java/lang/invoke/MethodType"}, 0, (Object[])null);
                  var1.visitInsn(3);
                  var1.visitLabel(var3);
                  var1.visitFrame(4, 0, (Object[])null, 1, new Object[]{Opcodes.INTEGER});
                  var1.visitVarInsn(54, 11);
                  var1.visitVarInsn(25, 6);
                  var1.visitMethodInsn(184, "java/util/Arrays", "asList", "([Ljava/lang/Object;)Ljava/util/List;", false);
                  var1.visitVarInsn(58, 12);
                  var1.visitVarInsn(25, 7);
                  var1.visitMethodInsn(184, "java/util/Arrays", "asList", "([Ljava/lang/Object;)Ljava/util/List;", false);
                  var1.visitVarInsn(58, 13);
                  var1.visitVarInsn(25, 8);
                  var1.visitVarInsn(58, 3);
                  var1.visitVarInsn(25, 9);
                  var1.visitVarInsn(58, 4);
                  var1.visitVarInsn(25, 10);
                  var1.visitVarInsn(58, 5);
                  var1.visitVarInsn(21, 11);
                  var1.visitVarInsn(54, 6);
                  var1.visitVarInsn(25, 12);
                  var1.visitVarInsn(58, 7);
                  var1.visitVarInsn(25, 13);
                  var1.visitVarInsn(58, 8);
                  var1.visitFrame(0, 9, new Object[]{"java/lang/invoke/MethodHandles$Lookup", "java/lang/String", "java/lang/invoke/MethodType", "java/lang/invoke/MethodType", "java/lang/invoke/MethodHandle", "java/lang/invoke/MethodType", Opcodes.INTEGER, "java/util/List", "java/util/List"}, 0, (Object[])null);
               }
            };
            ALTERNATIVE = var1;
            $VALUES = new LambdaMetafactoryFactory[]{var0, var1};
            LOADER = resolve();
         }

         private LambdaMetafactoryFactory(int var3, int var4) {
            this.stackSize = var3;
            this.localVariableLength = var4;
         }

         // $FF: synthetic method
         LambdaMetafactoryFactory(int var3, int var4, Object var5) {
            this(var3, var4);
         }

         private static Loader resolve() {
            Class var2 = byte[].class;

            try {
               Class var7 = Class.forName("java.lang.invoke.MethodHandles$Lookup", false, (ClassLoader)null);
               var7.getMethod("defineHiddenClass", var2, Boolean.TYPE, Class.forName("[Ljava.lang.invoke.MethodHandles$Lookup$ClassOption;", false, (ClassLoader)null));
               var7.getMethod("defineHiddenClassWithClassData", var2, Object.class, Boolean.TYPE, Class.forName("[Ljava.lang.invoke.MethodHandles$Lookup$ClassOption;", false, (ClassLoader)null));
               Loader.UsingMethodHandleLookup var8 = AgentBuilder.LambdaInstrumentationStrategy.LambdaMetafactoryFactory.Loader.UsingMethodHandleLookup.INSTANCE;
               return var8;
            } catch (Exception var6) {
               Loader.UsingUnsafe[] var3 = AgentBuilder.LambdaInstrumentationStrategy.LambdaMetafactoryFactory.Loader.UsingUnsafe.values();
               int var1 = var3.length;
               int var0 = 0;

               while(var0 < var1) {
                  Loader.UsingUnsafe var4 = var3[var0];

                  try {
                     Class.forName(var4.getType().replace('/', '.'), false, (ClassLoader)null).getMethod("defineAnonymousClass", Class.class, var2, Object[].class);
                     return var4;
                  } catch (Exception var5) {
                     ++var0;
                  }
               }

               return AgentBuilder.LambdaInstrumentationStrategy.LambdaMetafactoryFactory.Loader.Unavailable.INSTANCE;
            }
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            this.onDispatch(var1);
            var1.visitMethodInsn(184, "java/lang/ClassLoader", "getSystemClassLoader", "()Ljava/lang/ClassLoader;", false);
            var1.visitLdcInsn("net.bytebuddy.agent.builder.LambdaFactory");
            var1.visitMethodInsn(182, "java/lang/ClassLoader", "loadClass", "(Ljava/lang/String;)Ljava/lang/Class;", false);
            var1.visitLdcInsn("make");
            var1.visitIntInsn(16, 9);
            var1.visitTypeInsn(189, "java/lang/Class");
            var1.visitInsn(89);
            var1.visitInsn(3);
            var1.visitLdcInsn(Type.getType("Ljava/lang/Object;"));
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitInsn(4);
            var1.visitLdcInsn(Type.getType("Ljava/lang/String;"));
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitInsn(5);
            var1.visitLdcInsn(Type.getType("Ljava/lang/Object;"));
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitInsn(6);
            var1.visitLdcInsn(Type.getType("Ljava/lang/Object;"));
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitInsn(7);
            var1.visitLdcInsn(Type.getType("Ljava/lang/Object;"));
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitInsn(8);
            var1.visitLdcInsn(Type.getType("Ljava/lang/Object;"));
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitIntInsn(16, 6);
            var1.visitFieldInsn(178, "java/lang/Boolean", "TYPE", "Ljava/lang/Class;");
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitIntInsn(16, 7);
            var1.visitLdcInsn(Type.getType("Ljava/util/List;"));
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitIntInsn(16, 8);
            var1.visitLdcInsn(Type.getType("Ljava/util/List;"));
            var1.visitInsn(83);
            var1.visitMethodInsn(182, "java/lang/Class", "getDeclaredMethod", "(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;", false);
            var1.visitInsn(1);
            var1.visitIntInsn(16, 9);
            var1.visitTypeInsn(189, "java/lang/Object");
            var1.visitInsn(89);
            var1.visitInsn(3);
            var1.visitVarInsn(25, 0);
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitInsn(4);
            var1.visitVarInsn(25, 1);
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitInsn(5);
            var1.visitVarInsn(25, 2);
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitInsn(6);
            var1.visitVarInsn(25, 3);
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitInsn(7);
            var1.visitVarInsn(25, 4);
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitInsn(8);
            var1.visitVarInsn(25, 5);
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitIntInsn(16, 6);
            var1.visitVarInsn(21, 6);
            var1.visitMethodInsn(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;", false);
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitIntInsn(16, 7);
            var1.visitVarInsn(25, 7);
            var1.visitInsn(83);
            var1.visitInsn(89);
            var1.visitIntInsn(16, 8);
            var1.visitVarInsn(25, 8);
            var1.visitInsn(83);
            var1.visitMethodInsn(182, "java/lang/reflect/Method", "invoke", "(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;", false);
            var1.visitTypeInsn(192, "[B");
            var1.visitVarInsn(58, 9);
            Loader var6 = LOADER;
            var6.apply(var1);
            var1.visitVarInsn(25, 2);
            var1.visitMethodInsn(182, "java/lang/invoke/MethodType", "parameterCount", "()I", false);
            Label var5 = new Label();
            var1.visitJumpInsn(154, var5);
            var1.visitTypeInsn(187, "java/lang/invoke/ConstantCallSite");
            var1.visitInsn(89);
            var1.visitVarInsn(25, 2);
            var1.visitMethodInsn(182, "java/lang/invoke/MethodType", "returnType", "()Ljava/lang/Class;", false);
            var1.visitVarInsn(25, 10);
            var1.visitMethodInsn(182, "java/lang/Class", "getDeclaredConstructors", "()[Ljava/lang/reflect/Constructor;", false);
            var1.visitInsn(3);
            var1.visitInsn(50);
            var1.visitInsn(3);
            var1.visitTypeInsn(189, "java/lang/Object");
            var1.visitMethodInsn(182, "java/lang/reflect/Constructor", "newInstance", "([Ljava/lang/Object;)Ljava/lang/Object;", false);
            var1.visitMethodInsn(184, "java/lang/invoke/MethodHandles", "constant", "(Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;", false);
            var1.visitMethodInsn(183, "java/lang/invoke/ConstantCallSite", "<init>", "(Ljava/lang/invoke/MethodHandle;)V", false);
            Label var4 = new Label();
            var1.visitJumpInsn(167, var4);
            var1.visitLabel(var5);
            var1.visitFrame(0, 11, new Object[]{"java/lang/invoke/MethodHandles$Lookup", "java/lang/String", "java/lang/invoke/MethodType", "java/lang/invoke/MethodType", "java/lang/invoke/MethodHandle", "java/lang/invoke/MethodType", Opcodes.INTEGER, "java/util/List", "java/util/List", "[B", "java/lang/Class"}, 0, new Object[0]);
            var1.visitTypeInsn(187, "java/lang/invoke/ConstantCallSite");
            var1.visitInsn(89);
            var1.visitFieldInsn(178, "java/lang/invoke/MethodHandles$Lookup", "IMPL_LOOKUP", "Ljava/lang/invoke/MethodHandles$Lookup;");
            var1.visitVarInsn(25, 10);
            var1.visitLdcInsn("get$Lambda");
            var1.visitVarInsn(25, 2);
            var1.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "findStatic", "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/MethodHandle;", false);
            var1.visitMethodInsn(183, "java/lang/invoke/ConstantCallSite", "<init>", "(Ljava/lang/invoke/MethodHandle;)V", false);
            var1.visitLabel(var4);
            var1.visitFrame(4, 0, (Object[])null, 1, new Object[]{"java/lang/invoke/CallSite"});
            var1.visitInsn(176);
            return new ByteCodeAppender.Size(Math.max(this.stackSize, var6.getStackSize()), Math.max(this.localVariableLength, var6.getLocalVariableLength()));
         }

         protected abstract void onDispatch(MethodVisitor var1);

         protected interface Loader {
            void apply(MethodVisitor var1);

            int getLocalVariableLength();

            int getStackSize();

            public static enum Unavailable implements Loader {
               private static final Unavailable[] $VALUES;
               INSTANCE;

               static {
                  Unavailable var0 = new Unavailable("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new Unavailable[]{var0};
               }

               public void apply(MethodVisitor var1) {
                  throw new IllegalStateException("No lambda expression loading strategy available on current VM");
               }

               public int getLocalVariableLength() {
                  throw new IllegalStateException("No lambda expression loading strategy available on current VM");
               }

               public int getStackSize() {
                  throw new IllegalStateException("No lambda expression loading strategy available on current VM");
               }
            }

            public static enum UsingMethodHandleLookup implements Loader {
               private static final UsingMethodHandleLookup[] $VALUES;
               INSTANCE;

               static {
                  UsingMethodHandleLookup var0 = new UsingMethodHandleLookup("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new UsingMethodHandleLookup[]{var0};
               }

               public void apply(MethodVisitor var1) {
                  var1.visitVarInsn(25, 0);
                  var1.visitVarInsn(25, 4);
                  var1.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "revealDirect", "(Ljava/lang/invoke/MethodHandle;)Ljava/lang/invoke/MethodHandleInfo;", false);
                  var1.visitVarInsn(58, 10);
                  var1.visitVarInsn(25, 10);
                  var1.visitMethodInsn(185, "java/lang/invoke/MethodHandleInfo", "getModifiers", "()I", true);
                  var1.visitMethodInsn(184, "java/lang/reflect/Modifier", "isProtected", "(I)Z", false);
                  Label var2 = new Label();
                  var1.visitJumpInsn(153, var2);
                  var1.visitVarInsn(25, 0);
                  var1.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "lookupClass", "()Ljava/lang/Class;", false);
                  var1.visitVarInsn(25, 10);
                  var1.visitMethodInsn(185, "java/lang/invoke/MethodHandleInfo", "getDeclaringClass", "()Ljava/lang/Class;", true);
                  var1.visitMethodInsn(184, "sun/invoke/util/VerifyAccess", "isSamePackage", "(Ljava/lang/Class;Ljava/lang/Class;)Z", false);
                  Label var3 = new Label();
                  var1.visitJumpInsn(153, var3);
                  var1.visitLabel(var2);
                  var1.visitFrame(0, 11, new Object[]{"java/lang/invoke/MethodHandles$Lookup", "java/lang/String", "java/lang/invoke/MethodType", "java/lang/invoke/MethodType", "java/lang/invoke/MethodHandle", "java/lang/invoke/MethodType", Opcodes.INTEGER, "java/util/List", "java/util/List", "[B", "java/lang/invoke/MethodHandleInfo"}, 0, new Object[0]);
                  var1.visitVarInsn(25, 10);
                  var1.visitMethodInsn(185, "java/lang/invoke/MethodHandleInfo", "getReferenceKind", "()I", true);
                  var1.visitIntInsn(16, 7);
                  var2 = new Label();
                  var1.visitJumpInsn(160, var2);
                  var1.visitLabel(var3);
                  var1.visitFrame(3, 0, (Object[])null, 0, (Object[])null);
                  var1.visitInsn(4);
                  var3 = new Label();
                  var1.visitJumpInsn(167, var3);
                  var1.visitLabel(var2);
                  var1.visitFrame(3, 0, (Object[])null, 0, (Object[])null);
                  var1.visitInsn(3);
                  var1.visitLabel(var3);
                  var1.visitFrame(4, 0, (Object[])null, 1, new Object[]{Opcodes.INTEGER});
                  var1.visitVarInsn(54, 11);
                  var1.visitVarInsn(21, 11);
                  var3 = new Label();
                  var1.visitJumpInsn(153, var3);
                  var1.visitVarInsn(25, 0);
                  var1.visitVarInsn(25, 9);
                  var1.visitVarInsn(25, 10);
                  var1.visitInsn(4);
                  var1.visitInsn(5);
                  var1.visitTypeInsn(189, "java/lang/invoke/MethodHandles$Lookup$ClassOption");
                  var1.visitInsn(89);
                  var1.visitInsn(3);
                  var1.visitFieldInsn(178, "java/lang/invoke/MethodHandles$Lookup$ClassOption", "NESTMATE", "Ljava/lang/invoke/MethodHandles$Lookup$ClassOption;");
                  var1.visitInsn(83);
                  var1.visitInsn(89);
                  var1.visitInsn(4);
                  var1.visitFieldInsn(178, "java/lang/invoke/MethodHandles$Lookup$ClassOption", "STRONG", "Ljava/lang/invoke/MethodHandles$Lookup$ClassOption;");
                  var1.visitInsn(83);
                  var1.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "defineHiddenClassWithClassData", "([BLjava/lang/Object;Z[Ljava/lang/invoke/MethodHandles$Lookup$ClassOption;)Ljava/lang/invoke/MethodHandles$Lookup;", false);
                  var1.visitVarInsn(58, 12);
                  var1.visitLabel(new Label());
                  var2 = new Label();
                  var1.visitJumpInsn(167, var2);
                  var1.visitLabel(var3);
                  var1.visitFrame(1, 1, new Object[]{Opcodes.INTEGER}, 0, (Object[])null);
                  var1.visitVarInsn(25, 0);
                  var1.visitVarInsn(25, 9);
                  var1.visitInsn(4);
                  var1.visitInsn(5);
                  var1.visitTypeInsn(189, "java/lang/invoke/MethodHandles$Lookup$ClassOption");
                  var1.visitInsn(89);
                  var1.visitInsn(3);
                  var1.visitFieldInsn(178, "java/lang/invoke/MethodHandles$Lookup$ClassOption", "NESTMATE", "Ljava/lang/invoke/MethodHandles$Lookup$ClassOption;");
                  var1.visitInsn(83);
                  var1.visitInsn(89);
                  var1.visitInsn(4);
                  var1.visitFieldInsn(178, "java/lang/invoke/MethodHandles$Lookup$ClassOption", "STRONG", "Ljava/lang/invoke/MethodHandles$Lookup$ClassOption;");
                  var1.visitInsn(83);
                  var1.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "defineHiddenClass", "([BZ[Ljava/lang/invoke/MethodHandles$Lookup$ClassOption;)Ljava/lang/invoke/MethodHandles$Lookup;", false);
                  var1.visitVarInsn(58, 12);
                  var1.visitLabel(var2);
                  var1.visitFrame(1, 1, new Object[]{"java/lang/invoke/MethodHandles$Lookup"}, 0, (Object[])null);
                  var1.visitVarInsn(25, 12);
                  var1.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "lookupClass", "()Ljava/lang/Class;", false);
                  var1.visitVarInsn(58, 10);
                  var1.visitFrame(0, 10, new Object[]{"java/lang/invoke/MethodHandles$Lookup", "java/lang/String", "java/lang/invoke/MethodType", "java/lang/invoke/MethodType", "java/lang/invoke/MethodHandle", "java/lang/invoke/MethodType", Opcodes.INTEGER, "java/util/List", "java/util/List", "java/lang/Class"}, 0, (Object[])null);
               }

               public int getLocalVariableLength() {
                  return 15;
               }

               public int getStackSize() {
                  return 8;
               }
            }

            public static enum UsingUnsafe implements Loader {
               private static final UsingUnsafe[] $VALUES;
               JDK_INTERNAL_MISC_UNSAFE,
               SUN_MISC_UNSAFE;

               private final String type;

               static {
                  UsingUnsafe var0 = new UsingUnsafe("JDK_INTERNAL_MISC_UNSAFE", 0, "jdk/internal/misc/Unsafe");
                  JDK_INTERNAL_MISC_UNSAFE = var0;
                  UsingUnsafe var1 = new UsingUnsafe("SUN_MISC_UNSAFE", 1, "sun/misc/Unsafe");
                  SUN_MISC_UNSAFE = var1;
                  $VALUES = new UsingUnsafe[]{var0, var1};
               }

               private UsingUnsafe(String var3) {
                  this.type = var3;
               }

               public void apply(MethodVisitor var1) {
                  String var3 = this.type;
                  StringBuilder var2 = new StringBuilder();
                  var2.append("()L");
                  var2.append(this.type);
                  var2.append(";");
                  var1.visitMethodInsn(184, var3, "getUnsafe", var2.toString(), false);
                  var1.visitVarInsn(58, 11);
                  var1.visitVarInsn(25, 11);
                  var1.visitVarInsn(25, 0);
                  var1.visitMethodInsn(182, "java/lang/invoke/MethodHandles$Lookup", "lookupClass", "()Ljava/lang/Class;", false);
                  var1.visitVarInsn(25, 9);
                  var1.visitInsn(1);
                  var1.visitMethodInsn(182, this.type, "defineAnonymousClass", "(Ljava/lang/Class;[B[Ljava/lang/Object;)Ljava/lang/Class;", false);
                  var1.visitVarInsn(58, 10);
                  var1.visitVarInsn(25, 11);
                  var1.visitVarInsn(25, 10);
                  var1.visitMethodInsn(182, this.type, "ensureClassInitialized", "(Ljava/lang/Class;)V", false);
               }

               public int getLocalVariableLength() {
                  return 13;
               }

               public int getStackSize() {
                  return 4;
               }

               protected String getType() {
                  return this.type;
               }
            }
         }
      }
   }

   public interface Listener {
      boolean LOADED = true;

      void onComplete(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4);

      void onDiscovery(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4);

      void onError(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, Throwable var5);

      void onIgnored(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4);

      void onTransformation(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, DynamicType var5);

      public abstract static class Adapter implements Listener {
         public void onComplete(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
         }

         public void onDiscovery(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
         }

         public void onError(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, Throwable var5) {
         }

         public void onIgnored(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
         }

         public void onTransformation(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, DynamicType var5) {
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Compound implements Listener {
         private final List<Listener> listeners;

         public Compound(List<? extends Listener> var1) {
            this.listeners = new ArrayList();
            Iterator var3 = var1.iterator();

            while(var3.hasNext()) {
               Listener var2 = (Listener)var3.next();
               if (var2 instanceof Compound) {
                  this.listeners.addAll(((Compound)var2).listeners);
               } else if (!(var2 instanceof NoOp)) {
                  this.listeners.add(var2);
               }
            }

         }

         public Compound(Listener... var1) {
            this(Arrays.asList(var1));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.listeners.equals(((Compound)var1).listeners);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.listeners.hashCode();
         }

         public void onComplete(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
            Iterator var5 = this.listeners.iterator();

            while(var5.hasNext()) {
               ((Listener)var5.next()).onComplete(var1, var2, var3, var4);
            }

         }

         public void onDiscovery(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
            Iterator var5 = this.listeners.iterator();

            while(var5.hasNext()) {
               ((Listener)var5.next()).onDiscovery(var1, var2, var3, var4);
            }

         }

         public void onError(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, Throwable var5) {
            Iterator var6 = this.listeners.iterator();

            while(var6.hasNext()) {
               ((Listener)var6.next()).onError(var1, var2, var3, var4, var5);
            }

         }

         public void onIgnored(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
            Iterator var5 = this.listeners.iterator();

            while(var5.hasNext()) {
               ((Listener)var5.next()).onIgnored(var1, var2, var3, var4);
            }

         }

         public void onTransformation(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, DynamicType var5) {
            Iterator var6 = this.listeners.iterator();

            while(var6.hasNext()) {
               ((Listener)var6.next()).onTransformation(var1, var2, var3, var4, var5);
            }

         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Filtering implements Listener {
         private final Listener delegate;
         private final ElementMatcher<? super String> matcher;

         public Filtering(ElementMatcher<? super String> var1, Listener var2) {
            this.matcher = var1;
            this.delegate = var2;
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

         public void onComplete(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
            if (this.matcher.matches(var1)) {
               this.delegate.onComplete(var1, var2, var3, var4);
            }

         }

         public void onDiscovery(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
            if (this.matcher.matches(var1)) {
               this.delegate.onDiscovery(var1, var2, var3, var4);
            }

         }

         public void onError(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, Throwable var5) {
            if (this.matcher.matches(var1)) {
               this.delegate.onError(var1, var2, var3, var4, var5);
            }

         }

         public void onIgnored(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
            if (this.matcher.matches(var1.getName())) {
               this.delegate.onIgnored(var1, var2, var3, var4);
            }

         }

         public void onTransformation(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, DynamicType var5) {
            if (this.matcher.matches(var1.getName())) {
               this.delegate.onTransformation(var1, var2, var3, var4, var5);
            }

         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ModuleReadEdgeCompleting extends Adapter {
         private final boolean addTargetEdge;
         private final Instrumentation instrumentation;
         private final Set<? extends JavaModule> modules;

         public ModuleReadEdgeCompleting(Instrumentation var1, boolean var2, Set<? extends JavaModule> var3) {
            this.instrumentation = var1;
            this.addTargetEdge = var2;
            this.modules = var3;
         }

         public static Listener of(Instrumentation var0, boolean var1, Class<?>... var2) {
            HashSet var5 = new HashSet();
            int var4 = var2.length;

            for(int var3 = 0; var3 < var4; ++var3) {
               var5.add(JavaModule.ofType(var2[var3]));
            }

            Object var6;
            if (var5.isEmpty()) {
               var6 = AgentBuilder.Listener.NoOp.INSTANCE;
            } else {
               var6 = new ModuleReadEdgeCompleting(var0, var1, var5);
            }

            return (Listener)var6;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.addTargetEdge;
               ModuleReadEdgeCompleting var3 = (ModuleReadEdgeCompleting)var1;
               if (var2 != var3.addTargetEdge) {
                  return false;
               } else if (!this.instrumentation.equals(var3.instrumentation)) {
                  return false;
               } else {
                  return this.modules.equals(var3.modules);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.instrumentation.hashCode()) * 31 + this.addTargetEdge) * 31 + this.modules.hashCode();
         }

         public void onTransformation(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, DynamicType var5) {
            if (var3 != JavaModule.UNSUPPORTED && var3.isNamed()) {
               Iterator var8 = this.modules.iterator();

               while(var8.hasNext()) {
                  JavaModule var6 = (JavaModule)var8.next();
                  if (!var3.canRead(var6) || this.addTargetEdge && !var3.isOpened(var1.getPackage(), var6)) {
                     PackageDescription var10 = var1.getPackage();
                     Instrumentation var7 = this.instrumentation;
                     Set var12 = Collections.singleton(var6);
                     Map var9 = Collections.emptyMap();
                     Map var11;
                     if (this.addTargetEdge && var10 != null && !var10.isDefault()) {
                        var11 = Collections.singletonMap(var10.getName(), Collections.singleton(var6));
                     } else {
                        var11 = Collections.emptyMap();
                     }

                     ClassInjector.UsingInstrumentation.redefineModule(var7, var3, var12, var9, var11, Collections.emptySet(), Collections.emptyMap());
                  }

                  if (this.addTargetEdge && !var6.canRead(var3)) {
                     ClassInjector.UsingInstrumentation.redefineModule(this.instrumentation, var6, Collections.singleton(var3), Collections.emptyMap(), Collections.emptyMap(), Collections.emptySet(), Collections.emptyMap());
                  }
               }
            }

         }
      }

      public static enum NoOp implements Listener {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public void onComplete(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
         }

         public void onDiscovery(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
         }

         public void onError(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, Throwable var5) {
         }

         public void onIgnored(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
         }

         public void onTransformation(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, DynamicType var5) {
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class StreamWriting implements Listener {
         protected static final String PREFIX = "[Byte Buddy]";
         private final PrintStream printStream;

         public StreamWriting(PrintStream var1) {
            this.printStream = var1;
         }

         public static StreamWriting toSystemError() {
            return new StreamWriting(System.err);
         }

         public static StreamWriting toSystemOut() {
            return new StreamWriting(System.out);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.printStream.equals(((StreamWriting)var1).printStream);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.printStream.hashCode();
         }

         public void onComplete(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
            this.printStream.printf("[Byte Buddy] COMPLETE %s [%s, %s, %s, loaded=%b]%n", var1, var2, var3, Thread.currentThread(), var4);
         }

         public void onDiscovery(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
            this.printStream.printf("[Byte Buddy] DISCOVERY %s [%s, %s, %s, loaded=%b]%n", var1, var2, var3, Thread.currentThread(), var4);
         }

         public void onError(String param1, @MaybeNull ClassLoader param2, @MaybeNull JavaModule param3, boolean param4, Throwable param5) {
            // $FF: Couldn't be decompiled
         }

         public void onIgnored(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4) {
            this.printStream.printf("[Byte Buddy] IGNORE %s [%s, %s, %s, loaded=%b]%n", var1.getName(), var2, var3, Thread.currentThread(), var4);
         }

         public void onTransformation(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, DynamicType var5) {
            this.printStream.printf("[Byte Buddy] TRANSFORM %s [%s, %s, %s, loaded=%b]%n", var1.getName(), var2, var3, Thread.currentThread(), var4);
         }

         public Listener withErrorsOnly() {
            return new WithErrorsOnly(this);
         }

         public Listener withTransformationsOnly() {
            return new WithTransformationsOnly(this);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class WithErrorsOnly extends Adapter {
         private final Listener delegate;

         public WithErrorsOnly(Listener var1) {
            this.delegate = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.delegate.equals(((WithErrorsOnly)var1).delegate);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.delegate.hashCode();
         }

         public void onError(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, Throwable var5) {
            this.delegate.onError(var1, var2, var3, var4, var5);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class WithTransformationsOnly extends Adapter {
         private final Listener delegate;

         public WithTransformationsOnly(Listener var1) {
            this.delegate = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.delegate.equals(((WithTransformationsOnly)var1).delegate);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.delegate.hashCode();
         }

         public void onError(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, Throwable var5) {
            this.delegate.onError(var1, var2, var3, var4, var5);
         }

         public void onTransformation(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, DynamicType var5) {
            this.delegate.onTransformation(var1, var2, var3, var4, var5);
         }
      }
   }

   public interface LocationStrategy {
      ClassFileLocator classFileLocator(@MaybeNull ClassLoader var1, @MaybeNull JavaModule var2);

      @HashCodeAndEqualsPlugin.Enhance
      public static class Compound implements LocationStrategy {
         private final List<LocationStrategy> locationStrategies;

         public Compound(List<? extends LocationStrategy> var1) {
            this.locationStrategies = new ArrayList();
            Iterator var3 = var1.iterator();

            while(var3.hasNext()) {
               LocationStrategy var2 = (LocationStrategy)var3.next();
               if (var2 instanceof Compound) {
                  this.locationStrategies.addAll(((Compound)var2).locationStrategies);
               } else if (!(var2 instanceof NoOp)) {
                  this.locationStrategies.add(var2);
               }
            }

         }

         public Compound(LocationStrategy... var1) {
            this(Arrays.asList(var1));
         }

         public ClassFileLocator classFileLocator(@MaybeNull ClassLoader var1, @MaybeNull JavaModule var2) {
            ArrayList var4 = new ArrayList(this.locationStrategies.size());
            Iterator var3 = this.locationStrategies.iterator();

            while(var3.hasNext()) {
               var4.add(((LocationStrategy)var3.next()).classFileLocator(var1, var2));
            }

            return new ClassFileLocator.Compound(var4);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.locationStrategies.equals(((Compound)var1).locationStrategies);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.locationStrategies.hashCode();
         }
      }

      public static enum ForClassLoader implements LocationStrategy {
         private static final ForClassLoader[] $VALUES;
         STRONG,
         WEAK;

         static {
            ForClassLoader var0 = new ForClassLoader("STRONG", 0) {
               public ClassFileLocator classFileLocator(@MaybeNull ClassLoader var1, @MaybeNull JavaModule var2) {
                  return ClassFileLocator.ForClassLoader.of(var1);
               }
            };
            STRONG = var0;
            ForClassLoader var1 = new ForClassLoader("WEAK", 1) {
               public ClassFileLocator classFileLocator(@MaybeNull ClassLoader var1, @MaybeNull JavaModule var2) {
                  return ClassFileLocator.ForClassLoader.WeaklyReferenced.of(var1);
               }
            };
            WEAK = var1;
            $VALUES = new ForClassLoader[]{var0, var1};
         }

         private ForClassLoader() {
         }

         // $FF: synthetic method
         ForClassLoader(Object var3) {
            this();
         }

         public LocationStrategy withFallbackTo(Collection<? extends ClassFileLocator> var1) {
            ArrayList var2 = new ArrayList(var1.size());
            Iterator var3 = var1.iterator();

            while(var3.hasNext()) {
               var2.add(new Simple((ClassFileLocator)var3.next()));
            }

            return this.withFallbackTo((List)var2);
         }

         public LocationStrategy withFallbackTo(List<? extends LocationStrategy> var1) {
            ArrayList var2 = new ArrayList(var1.size() + 1);
            var2.add(this);
            var2.addAll(var1);
            return new Compound(var2);
         }

         public LocationStrategy withFallbackTo(LocationStrategy... var1) {
            return this.withFallbackTo(Arrays.asList(var1));
         }

         public LocationStrategy withFallbackTo(ClassFileLocator... var1) {
            return this.withFallbackTo((Collection)Arrays.asList(var1));
         }
      }

      public static enum NoOp implements LocationStrategy {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public ClassFileLocator classFileLocator(@MaybeNull ClassLoader var1, @MaybeNull JavaModule var2) {
            return ClassFileLocator.NoOp.INSTANCE;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Simple implements LocationStrategy {
         private final ClassFileLocator classFileLocator;

         public Simple(ClassFileLocator var1) {
            this.classFileLocator = var1;
         }

         public ClassFileLocator classFileLocator(@MaybeNull ClassLoader var1, @MaybeNull JavaModule var2) {
            return this.classFileLocator;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.classFileLocator.equals(((Simple)var1).classFileLocator);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.classFileLocator.hashCode();
         }
      }
   }

   public interface Matchable<T extends Matchable<T>> {
      T and(RawMatcher var1);

      T and(ElementMatcher<? super TypeDescription> var1);

      T and(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2);

      T and(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3);

      T or(RawMatcher var1);

      T or(ElementMatcher<? super TypeDescription> var1);

      T or(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2);

      T or(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3);
   }

   public static enum PatchMode {
      private static final PatchMode[] $VALUES;
      GAP,
      OVERLAP;

      static {
         PatchMode var0 = new PatchMode("GAP", 0) {
            protected Handler toHandler(ResettableClassFileTransformer var1) {
               return new Handler.ForPatchWithGap(var1);
            }
         };
         GAP = var0;
         PatchMode var1 = new PatchMode("OVERLAP", 1) {
            protected Handler toHandler(ResettableClassFileTransformer var1) {
               return new Handler.ForPatchWithOverlap(var1);
            }
         };
         OVERLAP = var1;
         $VALUES = new PatchMode[]{var0, var1};
      }

      private PatchMode() {
      }

      // $FF: synthetic method
      PatchMode(Object var3) {
         this();
      }

      protected abstract Handler toHandler(ResettableClassFileTransformer var1);

      protected interface Handler {
         void onAfterRegistration(Instrumentation var1);

         void onBeforeRegistration(Instrumentation var1);

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForPatchWithGap implements Handler {
            private final ResettableClassFileTransformer classFileTransformer;

            protected ForPatchWithGap(ResettableClassFileTransformer var1) {
               this.classFileTransformer = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.classFileTransformer.equals(((ForPatchWithGap)var1).classFileTransformer);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.classFileTransformer.hashCode();
            }

            public void onAfterRegistration(Instrumentation var1) {
            }

            public void onBeforeRegistration(Instrumentation var1) {
               if (!this.classFileTransformer.reset(var1, AgentBuilder.RedefinitionStrategy.DISABLED)) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Failed to deregister patched class file transformer: ");
                  var2.append(this.classFileTransformer);
                  throw new IllegalArgumentException(var2.toString());
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForPatchWithOverlap implements Handler {
            private final ResettableClassFileTransformer classFileTransformer;

            protected ForPatchWithOverlap(ResettableClassFileTransformer var1) {
               this.classFileTransformer = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.classFileTransformer.equals(((ForPatchWithOverlap)var1).classFileTransformer);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.classFileTransformer.hashCode();
            }

            public void onAfterRegistration(Instrumentation var1) {
               if (!this.classFileTransformer.reset(var1, AgentBuilder.RedefinitionStrategy.DISABLED)) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Failed to deregister patched class file transformer: ");
                  var2.append(this.classFileTransformer);
                  throw new IllegalArgumentException(var2.toString());
               }
            }

            public void onBeforeRegistration(Instrumentation var1) {
            }
         }

         public static enum NoOp implements Handler {
            private static final NoOp[] $VALUES;
            INSTANCE;

            static {
               NoOp var0 = new NoOp("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new NoOp[]{var0};
            }

            public void onAfterRegistration(Instrumentation var1) {
            }

            public void onBeforeRegistration(Instrumentation var1) {
            }
         }
      }
   }

   public interface PoolStrategy {
      TypePool typePool(ClassFileLocator var1, @MaybeNull ClassLoader var2);

      TypePool typePool(ClassFileLocator var1, @MaybeNull ClassLoader var2, String var3);

      public static enum ClassLoading implements PoolStrategy {
         private static final ClassLoading[] $VALUES;
         EXTENDED,
         FAST;

         private final TypePool.Default.ReaderMode readerMode;

         static {
            ClassLoading var0 = new ClassLoading("EXTENDED", 0, TypePool.Default.ReaderMode.EXTENDED);
            EXTENDED = var0;
            ClassLoading var1 = new ClassLoading("FAST", 1, TypePool.Default.ReaderMode.FAST);
            FAST = var1;
            $VALUES = new ClassLoading[]{var0, var1};
         }

         private ClassLoading(TypePool.Default.ReaderMode var3) {
            this.readerMode = var3;
         }

         public TypePool typePool(ClassFileLocator var1, @MaybeNull ClassLoader var2) {
            return TypePool.ClassLoading.of(var2, new TypePool.Default.WithLazyResolution(TypePool.CacheProvider.Simple.withObjectType(), var1, this.readerMode));
         }

         public TypePool typePool(ClassFileLocator var1, @MaybeNull ClassLoader var2, String var3) {
            return this.typePool(var1, var2);
         }
      }

      public static enum Default implements PoolStrategy {
         private static final Default[] $VALUES;
         EXTENDED,
         FAST;

         private final TypePool.Default.ReaderMode readerMode;

         static {
            Default var1 = new Default("EXTENDED", 0, TypePool.Default.ReaderMode.EXTENDED);
            EXTENDED = var1;
            Default var0 = new Default("FAST", 1, TypePool.Default.ReaderMode.FAST);
            FAST = var0;
            $VALUES = new Default[]{var1, var0};
         }

         private Default(TypePool.Default.ReaderMode var3) {
            this.readerMode = var3;
         }

         public TypePool typePool(ClassFileLocator var1, @MaybeNull ClassLoader var2) {
            return new TypePool.Default.WithLazyResolution(TypePool.CacheProvider.Simple.withObjectType(), var1, this.readerMode);
         }

         public TypePool typePool(ClassFileLocator var1, @MaybeNull ClassLoader var2, String var3) {
            return this.typePool(var1, var2);
         }
      }

      public static enum Eager implements PoolStrategy {
         private static final Eager[] $VALUES;
         EXTENDED,
         FAST;

         private final TypePool.Default.ReaderMode readerMode;

         static {
            Eager var0 = new Eager("EXTENDED", 0, TypePool.Default.ReaderMode.EXTENDED);
            EXTENDED = var0;
            Eager var1 = new Eager("FAST", 1, TypePool.Default.ReaderMode.FAST);
            FAST = var1;
            $VALUES = new Eager[]{var0, var1};
         }

         private Eager(TypePool.Default.ReaderMode var3) {
            this.readerMode = var3;
         }

         public TypePool typePool(ClassFileLocator var1, @MaybeNull ClassLoader var2) {
            return new TypePool.Default(TypePool.CacheProvider.Simple.withObjectType(), var1, this.readerMode);
         }

         public TypePool typePool(ClassFileLocator var1, @MaybeNull ClassLoader var2, String var3) {
            return this.typePool(var1, var2);
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public abstract static class WithTypePoolCache implements PoolStrategy {
         protected final TypePool.Default.ReaderMode readerMode;

         protected WithTypePoolCache(TypePool.Default.ReaderMode var1) {
            this.readerMode = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.readerMode.equals(((WithTypePoolCache)var1).readerMode);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.readerMode.hashCode();
         }

         protected abstract TypePool.CacheProvider locate(@MaybeNull ClassLoader var1);

         public TypePool typePool(ClassFileLocator var1, @MaybeNull ClassLoader var2) {
            return new TypePool.Default.WithLazyResolution(this.locate(var2), var1, this.readerMode);
         }

         public TypePool typePool(ClassFileLocator var1, @MaybeNull ClassLoader var2, String var3) {
            return new TypePool.Default.WithLazyResolution(new TypePool.CacheProvider.Discriminating(ElementMatchers.is((Object)var3), new TypePool.CacheProvider.Simple(), this.locate(var2)), var1, this.readerMode);
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Simple extends WithTypePoolCache {
            private final ConcurrentMap<? super ClassLoader, TypePool.CacheProvider> cacheProviders;

            public Simple(ConcurrentMap<? super ClassLoader, TypePool.CacheProvider> var1) {
               this(TypePool.Default.ReaderMode.FAST, var1);
            }

            public Simple(TypePool.Default.ReaderMode var1, ConcurrentMap<? super ClassLoader, TypePool.CacheProvider> var2) {
               super(var1);
               this.cacheProviders = var2;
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
                  return this.cacheProviders.equals(((Simple)var1).cacheProviders);
               }
            }

            protected ClassLoader getBootstrapMarkerLoader() {
               return ClassLoader.getSystemClassLoader();
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.cacheProviders.hashCode();
            }

            protected TypePool.CacheProvider locate(@MaybeNull ClassLoader var1) {
               ClassLoader var2 = var1;
               if (var1 == null) {
                  var2 = this.getBootstrapMarkerLoader();
               }

               TypePool.CacheProvider var4 = (TypePool.CacheProvider)this.cacheProviders.get(var2);

               while(var4 == null) {
                  var4 = TypePool.CacheProvider.Simple.withObjectType();
                  TypePool.CacheProvider var3 = (TypePool.CacheProvider)this.cacheProviders.putIfAbsent(var2, var4);
                  if (var3 != null) {
                     var4 = var3;
                  }
               }

               return var4;
            }
         }
      }
   }

   public interface RawMatcher {
      boolean matches(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5);

      @HashCodeAndEqualsPlugin.Enhance
      public static class Conjunction implements RawMatcher {
         private final List<RawMatcher> matchers;

         protected Conjunction(List<? extends RawMatcher> var1) {
            this.matchers = new ArrayList(var1.size());
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
               RawMatcher var3 = (RawMatcher)var2.next();
               if (var3 instanceof Conjunction) {
                  this.matchers.addAll(((Conjunction)var3).matchers);
               } else if (var3 != AgentBuilder.RawMatcher.Trivial.MATCHING) {
                  this.matchers.add(var3);
               }
            }

         }

         protected Conjunction(RawMatcher... var1) {
            this(Arrays.asList(var1));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.matchers.equals(((Conjunction)var1).matchers);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.matchers.hashCode();
         }

         public boolean matches(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5) {
            Iterator var6 = this.matchers.iterator();

            do {
               if (!var6.hasNext()) {
                  return true;
               }
            } while(((RawMatcher)var6.next()).matches(var1, var2, var3, var4, var5));

            return false;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Disjunction implements RawMatcher {
         private final List<RawMatcher> matchers;

         protected Disjunction(List<? extends RawMatcher> var1) {
            this.matchers = new ArrayList(var1.size());
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
               RawMatcher var3 = (RawMatcher)var2.next();
               if (var3 instanceof Disjunction) {
                  this.matchers.addAll(((Disjunction)var3).matchers);
               } else if (var3 != AgentBuilder.RawMatcher.Trivial.NON_MATCHING) {
                  this.matchers.add(var3);
               }
            }

         }

         protected Disjunction(RawMatcher... var1) {
            this(Arrays.asList(var1));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.matchers.equals(((Disjunction)var1).matchers);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.matchers.hashCode();
         }

         public boolean matches(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5) {
            Iterator var6 = this.matchers.iterator();

            do {
               if (!var6.hasNext()) {
                  return false;
               }
            } while(!((RawMatcher)var6.next()).matches(var1, var2, var3, var4, var5));

            return true;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForElementMatchers implements RawMatcher {
         private final ElementMatcher<? super ClassLoader> classLoaderMatcher;
         private final ElementMatcher<? super JavaModule> moduleMatcher;
         private final ElementMatcher<? super TypeDescription> typeMatcher;

         public ForElementMatchers(ElementMatcher<? super TypeDescription> var1) {
            this(var1, ElementMatchers.any());
         }

         public ForElementMatchers(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2) {
            this(var1, var2, ElementMatchers.any());
         }

         public ForElementMatchers(ElementMatcher<? super TypeDescription> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3) {
            this.typeMatcher = var1;
            this.classLoaderMatcher = var2;
            this.moduleMatcher = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               ElementMatcher var2 = this.typeMatcher;
               ForElementMatchers var3 = (ForElementMatchers)var1;
               if (!var2.equals(var3.typeMatcher)) {
                  return false;
               } else if (!this.classLoaderMatcher.equals(var3.classLoaderMatcher)) {
                  return false;
               } else {
                  return this.moduleMatcher.equals(var3.moduleMatcher);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.typeMatcher.hashCode()) * 31 + this.classLoaderMatcher.hashCode()) * 31 + this.moduleMatcher.hashCode();
         }

         public boolean matches(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5) {
            boolean var6;
            if (this.moduleMatcher.matches(var3) && this.classLoaderMatcher.matches(var2) && this.typeMatcher.matches(var1)) {
               var6 = true;
            } else {
               var6 = false;
            }

            return var6;
         }
      }

      public static enum ForLoadState implements RawMatcher {
         private static final ForLoadState[] $VALUES;
         LOADED,
         UNLOADED;

         private final boolean unloaded;

         static {
            ForLoadState var0 = new ForLoadState("LOADED", 0, false);
            LOADED = var0;
            ForLoadState var1 = new ForLoadState("UNLOADED", 1, true);
            UNLOADED = var1;
            $VALUES = new ForLoadState[]{var0, var1};
         }

         private ForLoadState(boolean var3) {
            this.unloaded = var3;
         }

         public boolean matches(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5) {
            boolean var7 = true;
            boolean var6;
            if (var4 == null) {
               var6 = true;
            } else {
               var6 = false;
            }

            if (var6 == this.unloaded) {
               var6 = var7;
            } else {
               var6 = false;
            }

            return var6;
         }
      }

      public static enum ForResolvableTypes implements RawMatcher {
         private static final ForResolvableTypes[] $VALUES;
         INSTANCE;

         static {
            ForResolvableTypes var0 = new ForResolvableTypes("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForResolvableTypes[]{var0};
         }

         public RawMatcher inverted() {
            return new Inversion(this);
         }

         public boolean matches(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5) {
            boolean var6 = true;
            if (var4 != null) {
               Class var9;
               try {
                  var9 = Class.forName(var4.getName(), true, var2);
               } finally {
                  ;
               }

               if (var9 != var4) {
                  var6 = false;
               }

               return var6;
            } else {
               return true;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Inversion implements RawMatcher {
         private final RawMatcher matcher;

         public Inversion(RawMatcher var1) {
            this.matcher = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.matcher.equals(((Inversion)var1).matcher);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.matcher.hashCode();
         }

         public boolean matches(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5) {
            return this.matcher.matches(var1, var2, var3, var4, var5) ^ true;
         }
      }

      public static enum Trivial implements RawMatcher {
         private static final Trivial[] $VALUES;
         MATCHING,
         NON_MATCHING;

         private final boolean matches;

         static {
            Trivial var0 = new Trivial("MATCHING", 0, true);
            MATCHING = var0;
            Trivial var1 = new Trivial("NON_MATCHING", 1, false);
            NON_MATCHING = var1;
            $VALUES = new Trivial[]{var0, var1};
         }

         private Trivial(boolean var3) {
            this.matches = var3;
         }

         public boolean matches(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4, ProtectionDomain var5) {
            return this.matches;
         }
      }
   }

   public interface RedefinitionListenable extends AgentBuilder {
      RedefinitionListenable with(RedefinitionStrategy.Listener var1);

      WithoutResubmissionSpecification withResubmission(RedefinitionStrategy.ResubmissionScheduler var1);

      public interface ResubmissionImmediateMatcher {
         boolean matches(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3);

         @HashCodeAndEqualsPlugin.Enhance
         public static class Conjunction implements ResubmissionImmediateMatcher {
            private final List<ResubmissionImmediateMatcher> matchers;

            public Conjunction(List<? extends ResubmissionImmediateMatcher> var1) {
               this.matchers = new ArrayList(var1.size());
               Iterator var3 = var1.iterator();

               while(var3.hasNext()) {
                  ResubmissionImmediateMatcher var2 = (ResubmissionImmediateMatcher)var3.next();
                  if (var2 instanceof Conjunction) {
                     this.matchers.addAll(((Conjunction)var2).matchers);
                  } else if (var2 != AgentBuilder.RedefinitionListenable.ResubmissionImmediateMatcher.Trivial.NON_MATCHING) {
                     this.matchers.add(var2);
                  }
               }

            }

            public Conjunction(ResubmissionImmediateMatcher... var1) {
               this(Arrays.asList(var1));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.matchers.equals(((Conjunction)var1).matchers);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.matchers.hashCode();
            }

            public boolean matches(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3) {
               Iterator var4 = this.matchers.iterator();

               do {
                  if (!var4.hasNext()) {
                     return true;
                  }
               } while(((ResubmissionImmediateMatcher)var4.next()).matches(var1, var2, var3));

               return false;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Disjunction implements ResubmissionImmediateMatcher {
            private final List<ResubmissionImmediateMatcher> matchers;

            public Disjunction(List<? extends ResubmissionImmediateMatcher> var1) {
               this.matchers = new ArrayList(var1.size());
               Iterator var3 = var1.iterator();

               while(var3.hasNext()) {
                  ResubmissionImmediateMatcher var2 = (ResubmissionImmediateMatcher)var3.next();
                  if (var2 instanceof Disjunction) {
                     this.matchers.addAll(((Disjunction)var2).matchers);
                  } else if (var2 != AgentBuilder.RedefinitionListenable.ResubmissionImmediateMatcher.Trivial.NON_MATCHING) {
                     this.matchers.add(var2);
                  }
               }

            }

            public Disjunction(ResubmissionImmediateMatcher... var1) {
               this(Arrays.asList(var1));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.matchers.equals(((Disjunction)var1).matchers);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.matchers.hashCode();
            }

            public boolean matches(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3) {
               Iterator var4 = this.matchers.iterator();

               do {
                  if (!var4.hasNext()) {
                     return false;
                  }
               } while(!((ResubmissionImmediateMatcher)var4.next()).matches(var1, var2, var3));

               return true;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForElementMatchers implements ResubmissionImmediateMatcher {
            private final ElementMatcher<? super ClassLoader> classLoaderMatcher;
            private final ElementMatcher<? super JavaModule> moduleMatcher;
            private final ElementMatcher<String> typeNameMatcher;

            public ForElementMatchers(ElementMatcher<String> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3) {
               this.typeNameMatcher = var1;
               this.classLoaderMatcher = var2;
               this.moduleMatcher = var3;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  ElementMatcher var2 = this.typeNameMatcher;
                  ForElementMatchers var3 = (ForElementMatchers)var1;
                  if (!var2.equals(var3.typeNameMatcher)) {
                     return false;
                  } else if (!this.classLoaderMatcher.equals(var3.classLoaderMatcher)) {
                     return false;
                  } else {
                     return this.moduleMatcher.equals(var3.moduleMatcher);
                  }
               }
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.typeNameMatcher.hashCode()) * 31 + this.classLoaderMatcher.hashCode()) * 31 + this.moduleMatcher.hashCode();
            }

            public boolean matches(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3) {
               boolean var4;
               if (this.typeNameMatcher.matches(var1) && this.classLoaderMatcher.matches(var2) && this.moduleMatcher.matches(var3)) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               return var4;
            }
         }

         public static enum Trivial implements ResubmissionImmediateMatcher {
            private static final Trivial[] $VALUES;
            MATCHING,
            NON_MATCHING;

            private final boolean matching;

            static {
               Trivial var0 = new Trivial("MATCHING", 0, true);
               MATCHING = var0;
               Trivial var1 = new Trivial("NON_MATCHING", 1, false);
               NON_MATCHING = var1;
               $VALUES = new Trivial[]{var0, var1};
            }

            private Trivial(boolean var3) {
               this.matching = var3;
            }

            public boolean matches(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3) {
               return this.matching;
            }
         }
      }

      public interface ResubmissionOnErrorMatcher {
         boolean matches(Throwable var1, String var2, @MaybeNull ClassLoader var3, @MaybeNull JavaModule var4);

         @HashCodeAndEqualsPlugin.Enhance
         public static class Conjunction implements ResubmissionOnErrorMatcher {
            private final List<ResubmissionOnErrorMatcher> matchers;

            public Conjunction(List<? extends ResubmissionOnErrorMatcher> var1) {
               this.matchers = new ArrayList(var1.size());
               Iterator var2 = var1.iterator();

               while(var2.hasNext()) {
                  ResubmissionOnErrorMatcher var3 = (ResubmissionOnErrorMatcher)var2.next();
                  if (var3 instanceof Conjunction) {
                     this.matchers.addAll(((Conjunction)var3).matchers);
                  } else if (var3 != AgentBuilder.RedefinitionListenable.ResubmissionOnErrorMatcher.Trivial.MATCHING) {
                     this.matchers.add(var3);
                  }
               }

            }

            public Conjunction(ResubmissionOnErrorMatcher... var1) {
               this(Arrays.asList(var1));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.matchers.equals(((Conjunction)var1).matchers);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.matchers.hashCode();
            }

            public boolean matches(Throwable var1, String var2, @MaybeNull ClassLoader var3, @MaybeNull JavaModule var4) {
               Iterator var5 = this.matchers.iterator();

               do {
                  if (!var5.hasNext()) {
                     return true;
                  }
               } while(((ResubmissionOnErrorMatcher)var5.next()).matches(var1, var2, var3, var4));

               return false;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Disjunction implements ResubmissionOnErrorMatcher {
            private final List<ResubmissionOnErrorMatcher> matchers;

            public Disjunction(List<? extends ResubmissionOnErrorMatcher> var1) {
               this.matchers = new ArrayList(var1.size());
               Iterator var2 = var1.iterator();

               while(var2.hasNext()) {
                  ResubmissionOnErrorMatcher var3 = (ResubmissionOnErrorMatcher)var2.next();
                  if (var3 instanceof Disjunction) {
                     this.matchers.addAll(((Disjunction)var3).matchers);
                  } else if (var3 != AgentBuilder.RedefinitionListenable.ResubmissionOnErrorMatcher.Trivial.NON_MATCHING) {
                     this.matchers.add(var3);
                  }
               }

            }

            public Disjunction(ResubmissionOnErrorMatcher... var1) {
               this(Arrays.asList(var1));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.matchers.equals(((Disjunction)var1).matchers);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.matchers.hashCode();
            }

            public boolean matches(Throwable var1, String var2, @MaybeNull ClassLoader var3, @MaybeNull JavaModule var4) {
               Iterator var5 = this.matchers.iterator();

               do {
                  if (!var5.hasNext()) {
                     return false;
                  }
               } while(!((ResubmissionOnErrorMatcher)var5.next()).matches(var1, var2, var3, var4));

               return true;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForElementMatchers implements ResubmissionOnErrorMatcher {
            private final ElementMatcher<? super ClassLoader> classLoaderMatcher;
            private final ElementMatcher<? super Throwable> exceptionMatcher;
            private final ElementMatcher<? super JavaModule> moduleMatcher;
            private final ElementMatcher<String> typeNameMatcher;

            public ForElementMatchers(ElementMatcher<? super Throwable> var1, ElementMatcher<String> var2, ElementMatcher<? super ClassLoader> var3, ElementMatcher<? super JavaModule> var4) {
               this.exceptionMatcher = var1;
               this.typeNameMatcher = var2;
               this.classLoaderMatcher = var3;
               this.moduleMatcher = var4;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  ElementMatcher var2 = this.exceptionMatcher;
                  ForElementMatchers var3 = (ForElementMatchers)var1;
                  if (!var2.equals(var3.exceptionMatcher)) {
                     return false;
                  } else if (!this.typeNameMatcher.equals(var3.typeNameMatcher)) {
                     return false;
                  } else if (!this.classLoaderMatcher.equals(var3.classLoaderMatcher)) {
                     return false;
                  } else {
                     return this.moduleMatcher.equals(var3.moduleMatcher);
                  }
               }
            }

            public int hashCode() {
               return (((this.getClass().hashCode() * 31 + this.exceptionMatcher.hashCode()) * 31 + this.typeNameMatcher.hashCode()) * 31 + this.classLoaderMatcher.hashCode()) * 31 + this.moduleMatcher.hashCode();
            }

            public boolean matches(Throwable var1, String var2, @MaybeNull ClassLoader var3, @MaybeNull JavaModule var4) {
               boolean var5;
               if (this.exceptionMatcher.matches(var1) && this.typeNameMatcher.matches(var2) && this.classLoaderMatcher.matches(var3) && this.moduleMatcher.matches(var4)) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               return var5;
            }
         }

         public static enum Trivial implements ResubmissionOnErrorMatcher {
            private static final Trivial[] $VALUES;
            MATCHING,
            NON_MATCHING;

            private final boolean matching;

            static {
               Trivial var1 = new Trivial("MATCHING", 0, true);
               MATCHING = var1;
               Trivial var0 = new Trivial("NON_MATCHING", 1, false);
               NON_MATCHING = var0;
               $VALUES = new Trivial[]{var1, var0};
            }

            private Trivial(boolean var3) {
               this.matching = var3;
            }

            public boolean matches(Throwable var1, String var2, @MaybeNull ClassLoader var3, @MaybeNull JavaModule var4) {
               return this.matching;
            }
         }
      }

      public interface WithImplicitDiscoveryStrategy extends RedefinitionListenable {
         RedefinitionListenable redefineOnly(Class<?>... var1);

         RedefinitionListenable with(RedefinitionStrategy.DiscoveryStrategy var1);
      }

      public interface WithResubmissionSpecification extends WithoutResubmissionSpecification, AgentBuilder {
      }

      public interface WithoutBatchStrategy extends WithImplicitDiscoveryStrategy {
         WithImplicitDiscoveryStrategy with(RedefinitionStrategy.BatchAllocator var1);
      }

      public interface WithoutResubmissionSpecification {
         WithResubmissionSpecification resubmitImmediate();

         WithResubmissionSpecification resubmitImmediate(ResubmissionImmediateMatcher var1);

         WithResubmissionSpecification resubmitImmediate(ElementMatcher<String> var1);

         WithResubmissionSpecification resubmitImmediate(ElementMatcher<String> var1, ElementMatcher<? super ClassLoader> var2);

         WithResubmissionSpecification resubmitImmediate(ElementMatcher<String> var1, ElementMatcher<? super ClassLoader> var2, ElementMatcher<? super JavaModule> var3);

         WithResubmissionSpecification resubmitOnError();

         WithResubmissionSpecification resubmitOnError(ResubmissionOnErrorMatcher var1);

         WithResubmissionSpecification resubmitOnError(ElementMatcher<? super Throwable> var1);

         WithResubmissionSpecification resubmitOnError(ElementMatcher<? super Throwable> var1, ElementMatcher<String> var2);

         WithResubmissionSpecification resubmitOnError(ElementMatcher<? super Throwable> var1, ElementMatcher<String> var2, ElementMatcher<? super ClassLoader> var3);

         WithResubmissionSpecification resubmitOnError(ElementMatcher<? super Throwable> var1, ElementMatcher<String> var2, ElementMatcher<? super ClassLoader> var3, ElementMatcher<? super JavaModule> var4);
      }
   }

   public static enum RedefinitionStrategy {
      private static final RedefinitionStrategy[] $VALUES;
      DISABLED;

      protected static final Dispatcher DISPATCHER;
      REDEFINITION,
      RETRANSFORMATION;

      private final boolean enabled;
      private final boolean retransforming;

      static {
         RedefinitionStrategy var1 = new RedefinitionStrategy("DISABLED", 0, false, false) {
            public void apply(Instrumentation var1, PoolStrategy var2, LocationStrategy var3, DescriptionStrategy var4, FallbackStrategy var5, DiscoveryStrategy var6, LambdaInstrumentationStrategy var7, Listener var8, Listener var9, RawMatcher var10, BatchAllocator var11, CircularityLock var12) {
            }

            protected void check(Instrumentation var1) {
               throw new IllegalStateException("Cannot apply redefinition on disabled strategy");
            }

            protected Collector make(PoolStrategy var1, LocationStrategy var2, DescriptionStrategy var3, FallbackStrategy var4, Listener var5, RawMatcher var6, CircularityLock var7) {
               throw new IllegalStateException("A disabled redefinition strategy cannot create a collector");
            }
         };
         DISABLED = var1;
         RedefinitionStrategy var2 = new RedefinitionStrategy("REDEFINITION", 1, true, false) {
            protected void check(Instrumentation var1) {
               if (!var1.isRedefineClassesSupported()) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Cannot apply redefinition on ");
                  var2.append(var1);
                  throw new IllegalStateException(var2.toString());
               }
            }

            protected Collector make(PoolStrategy var1, LocationStrategy var2, DescriptionStrategy var3, FallbackStrategy var4, Listener var5, RawMatcher var6, CircularityLock var7) {
               return new Collector.ForRedefinition(var6, var1, var2, var3, var5, var4, var7);
            }
         };
         REDEFINITION = var2;
         RedefinitionStrategy var0 = new RedefinitionStrategy("RETRANSFORMATION", 2, true, true) {
            protected void check(Instrumentation var1) {
               if (!DISPATCHER.isRetransformClassesSupported(var1)) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Cannot apply retransformation on ");
                  var2.append(var1);
                  throw new IllegalStateException(var2.toString());
               }
            }

            protected Collector make(PoolStrategy var1, LocationStrategy var2, DescriptionStrategy var3, FallbackStrategy var4, Listener var5, RawMatcher var6, CircularityLock var7) {
               return new Collector.ForRetransformation(var6, var1, var2, var3, var5, var4, var7);
            }
         };
         RETRANSFORMATION = var0;
         $VALUES = new RedefinitionStrategy[]{var1, var2, var0};
         DISPATCHER = (Dispatcher)AgentBuilder.Default.doPrivileged(JavaDispatcher.of(Dispatcher.class));
      }

      private RedefinitionStrategy(boolean var3, boolean var4) {
         this.enabled = var3;
         this.retransforming = var4;
      }

      // $FF: synthetic method
      RedefinitionStrategy(boolean var3, boolean var4, Object var5) {
         this(var3, var4);
      }

      protected void apply(Instrumentation var1, PoolStrategy var2, LocationStrategy var3, DescriptionStrategy var4, FallbackStrategy var5, DiscoveryStrategy var6, LambdaInstrumentationStrategy var7, Listener var8, Listener var9, RawMatcher var10, BatchAllocator var11, CircularityLock var12) {
         this.check(var1);
         Iterator var15 = var6.resolve(var1).iterator();

         Collector var18;
         label51:
         for(int var13 = 0; var15.hasNext(); var13 = var18.apply(var1, var11, var9, var13)) {
            Iterable var16 = (Iterable)var15.next();
            var18 = this.make(var2, var3, var4, var5, var8, var10, var12);
            Iterator var17 = var16.iterator();

            while(true) {
               Class var19;
               do {
                  do {
                     do {
                        do {
                           if (!var17.hasNext()) {
                              continue label51;
                           }

                           var19 = (Class)var17.next();
                        } while(var19 == null);
                     } while(var19.isArray());
                  } while(var19.isPrimitive());
               } while(!var7.isInstrumented(var19));

               boolean var14;
               if (!DISPATCHER.isModifiableClass(var1, var19) && !ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isAtMost(ClassFileVersion.JAVA_V5)) {
                  var14 = false;
               } else {
                  var14 = true;
               }

               var18.consider(var19, var14);
            }
         }

      }

      protected abstract void check(Instrumentation var1);

      protected boolean isEnabled() {
         return this.enabled;
      }

      protected boolean isRetransforming() {
         return this.retransforming;
      }

      protected abstract Collector make(PoolStrategy var1, LocationStrategy var2, DescriptionStrategy var3, FallbackStrategy var4, Listener var5, RawMatcher var6, CircularityLock var7);

      public interface BatchAllocator {
         int FIRST_BATCH = 0;

         Iterable<? extends List<Class<?>>> batch(List<Class<?>> var1);

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForFixedSize implements BatchAllocator {
            private final int size;

            protected ForFixedSize(int var1) {
               this.size = var1;
            }

            public static BatchAllocator ofSize(int var0) {
               if (var0 > 0) {
                  return new ForFixedSize(var0);
               } else if (var0 == 0) {
                  return AgentBuilder.RedefinitionStrategy.BatchAllocator.ForTotal.INSTANCE;
               } else {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("Cannot define a batch with a negative size: ");
                  var1.append(var0);
                  throw new IllegalArgumentException(var1.toString());
               }
            }

            public Iterable<? extends List<Class<?>>> batch(List<Class<?>> var1) {
               ArrayList var3 = new ArrayList();

               for(int var2 = 0; var2 < var1.size(); var2 += this.size) {
                  var3.add(new ArrayList(var1.subList(var2, Math.min(var1.size(), this.size + var2))));
               }

               return var3;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.size == ((ForFixedSize)var1).size;
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.size;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForMatchedGrouping implements BatchAllocator {
            private final Collection<? extends ElementMatcher<? super TypeDescription>> matchers;

            public ForMatchedGrouping(Collection<? extends ElementMatcher<? super TypeDescription>> var1) {
               this.matchers = var1;
            }

            public ForMatchedGrouping(ElementMatcher<? super TypeDescription>... var1) {
               this((Collection)(new LinkedHashSet(Arrays.asList(var1))));
            }

            public Iterable<? extends List<Class<?>>> batch(List<Class<?>> var1) {
               LinkedHashMap var3 = new LinkedHashMap();
               ArrayList var2 = new ArrayList();
               Iterator var4 = this.matchers.iterator();

               while(var4.hasNext()) {
                  var3.put((ElementMatcher)var4.next(), new ArrayList());
               }

               Iterator var6 = var1.iterator();

               while(true) {
                  label36:
                  while(var6.hasNext()) {
                     Class var5 = (Class)var6.next();
                     var4 = this.matchers.iterator();

                     while(var4.hasNext()) {
                        ElementMatcher var7 = (ElementMatcher)var4.next();
                        if (var7.matches(TypeDescription.ForLoadedType.of(var5))) {
                           ((List)var3.get(var7)).add(var5);
                           continue label36;
                        }
                     }

                     var2.add(var5);
                  }

                  ArrayList var8 = new ArrayList(this.matchers.size() + 1);
                  Iterator var9 = var3.values().iterator();

                  while(var9.hasNext()) {
                     List var10 = (List)var9.next();
                     if (!var10.isEmpty()) {
                        var8.add(var10);
                     }
                  }

                  if (!var2.isEmpty()) {
                     var8.add(var2);
                  }

                  return var8;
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
                  return this.matchers.equals(((ForMatchedGrouping)var1).matchers);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.matchers.hashCode();
            }

            public BatchAllocator withMaximum(int var1) {
               return AgentBuilder.RedefinitionStrategy.BatchAllocator.Slicing.withMaximum(var1, this);
            }

            public BatchAllocator withMinimum(int var1) {
               return AgentBuilder.RedefinitionStrategy.BatchAllocator.Slicing.withMinimum(var1, this);
            }

            public BatchAllocator withinRange(int var1, int var2) {
               return AgentBuilder.RedefinitionStrategy.BatchAllocator.Slicing.withinRange(var1, var2, this);
            }
         }

         public static enum ForTotal implements BatchAllocator {
            private static final ForTotal[] $VALUES;
            INSTANCE;

            static {
               ForTotal var0 = new ForTotal("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ForTotal[]{var0};
            }

            public Iterable<? extends List<Class<?>>> batch(List<Class<?>> var1) {
               Set var2;
               if (var1.isEmpty()) {
                  var2 = Collections.emptySet();
               } else {
                  var2 = Collections.singleton(var1);
               }

               return var2;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Partitioning implements BatchAllocator {
            private final int parts;

            protected Partitioning(int var1) {
               this.parts = var1;
            }

            public static BatchAllocator of(int var0) {
               if (var0 >= 1) {
                  return new Partitioning(var0);
               } else {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("A batch size must be positive: ");
                  var1.append(var0);
                  throw new IllegalArgumentException(var1.toString());
               }
            }

            public Iterable<? extends List<Class<?>>> batch(List<Class<?>> var1) {
               if (var1.isEmpty()) {
                  return Collections.emptyList();
               } else {
                  ArrayList var6 = new ArrayList();
                  int var5 = var1.size() / this.parts;
                  int var3 = var1.size() % this.parts;

                  int var4;
                  for(int var2 = var3; var2 < var1.size(); var2 = var4) {
                     var4 = var2 + var5;
                     var6.add(new ArrayList(var1.subList(var2, var4)));
                  }

                  if (var6.isEmpty()) {
                     return Collections.singletonList(var1);
                  } else {
                     ((List)var6.get(0)).addAll(0, var1.subList(0, var3));
                     return var6;
                  }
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
                  return this.parts == ((Partitioning)var1).parts;
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.parts;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Slicing implements BatchAllocator {
            private final BatchAllocator batchAllocator;
            private final int maximum;
            private final int minimum;

            protected Slicing(int var1, int var2, BatchAllocator var3) {
               this.minimum = var1;
               this.maximum = var2;
               this.batchAllocator = var3;
            }

            public static BatchAllocator withMaximum(int var0, BatchAllocator var1) {
               return withinRange(1, var0, var1);
            }

            public static BatchAllocator withMinimum(int var0, BatchAllocator var1) {
               return withinRange(var0, Integer.MAX_VALUE, var1);
            }

            public static BatchAllocator withinRange(int var0, int var1, BatchAllocator var2) {
               StringBuilder var3;
               if (var0 > 0) {
                  if (var0 <= var1) {
                     return new Slicing(var0, var1, var2);
                  } else {
                     var3 = new StringBuilder();
                     var3.append("Minimum must not be bigger than maximum: ");
                     var3.append(var0);
                     var3.append(" >");
                     var3.append(var1);
                     throw new IllegalArgumentException(var3.toString());
                  }
               } else {
                  var3 = new StringBuilder();
                  var3.append("Minimum must be a positive number: ");
                  var3.append(var0);
                  throw new IllegalArgumentException(var3.toString());
               }
            }

            public Iterable<? extends List<Class<?>>> batch(List<Class<?>> var1) {
               return new SlicingIterable(this.minimum, this.maximum, this.batchAllocator.batch(var1));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.minimum;
                  Slicing var3 = (Slicing)var1;
                  if (var2 != var3.minimum) {
                     return false;
                  } else if (this.maximum != var3.maximum) {
                     return false;
                  } else {
                     return this.batchAllocator.equals(var3.batchAllocator);
                  }
               }
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.minimum) * 31 + this.maximum) * 31 + this.batchAllocator.hashCode();
            }

            protected static class SlicingIterable implements Iterable<List<Class<?>>> {
               private final Iterable<? extends List<Class<?>>> iterable;
               private final int maximum;
               private final int minimum;

               protected SlicingIterable(int var1, int var2, Iterable<? extends List<Class<?>>> var3) {
                  this.minimum = var1;
                  this.maximum = var2;
                  this.iterable = var3;
               }

               public Iterator<List<Class<?>>> iterator() {
                  return new SlicingIterator(this.minimum, this.maximum, this.iterable.iterator());
               }

               protected static class SlicingIterator implements Iterator<List<Class<?>>> {
                  private List<Class<?>> buffer;
                  private final Iterator<? extends List<Class<?>>> iterator;
                  private final int maximum;
                  private final int minimum;

                  protected SlicingIterator(int var1, int var2, Iterator<? extends List<Class<?>>> var3) {
                     this.minimum = var1;
                     this.maximum = var2;
                     this.iterator = var3;
                     this.buffer = new ArrayList();
                  }

                  public boolean hasNext() {
                     boolean var1;
                     if (this.buffer.isEmpty() && !this.iterator.hasNext()) {
                        var1 = false;
                     } else {
                        var1 = true;
                     }

                     return var1;
                  }

                  public List<Class<?>> next() {
                     if (this.buffer.isEmpty()) {
                        this.buffer = (List)this.iterator.next();
                     }

                     while(this.buffer.size() < this.minimum && this.iterator.hasNext()) {
                        this.buffer.addAll((Collection)this.iterator.next());
                     }

                     int var1 = this.buffer.size();
                     int var2 = this.maximum;
                     List var3;
                     if (var1 > var2) {
                        boolean var9 = false;

                        List var4;
                        try {
                           var9 = true;
                           var4 = this.buffer.subList(0, var2);
                           var9 = false;
                        } finally {
                           if (var9) {
                              var4 = this.buffer;
                              this.buffer = new ArrayList(var4.subList(this.maximum, var4.size()));
                           }
                        }

                        var3 = this.buffer;
                        this.buffer = new ArrayList(var3.subList(this.maximum, var3.size()));
                        return var4;
                     } else {
                        try {
                           var3 = this.buffer;
                        } finally {
                           this.buffer = new ArrayList();
                        }

                        return var3;
                     }
                  }

                  public void remove() {
                     throw new UnsupportedOperationException("remove");
                  }
               }
            }
         }
      }

      protected abstract static class Collector {
         protected final CircularityLock circularityLock;
         private final DescriptionStrategy descriptionStrategy;
         private final FallbackStrategy fallbackStrategy;
         protected final Listener listener;
         protected final LocationStrategy locationStrategy;
         private final RawMatcher matcher;
         private final PoolStrategy poolStrategy;
         protected final List<Class<?>> types;

         protected Collector(RawMatcher var1, PoolStrategy var2, LocationStrategy var3, DescriptionStrategy var4, Listener var5, FallbackStrategy var6, CircularityLock var7) {
            this.matcher = var1;
            this.poolStrategy = var2;
            this.locationStrategy = var3;
            this.descriptionStrategy = var4;
            this.listener = var5;
            this.fallbackStrategy = var6;
            this.circularityLock = var7;
            this.types = new ArrayList();
         }

         private void doConsider(RawMatcher var1, Listener var2, TypeDescription var3, Class<?> var4, @MaybeNull Class<?> var5, @MaybeNull JavaModule var6, boolean var7) {
            if (var7 && var1.matches(var3, var4.getClassLoader(), var6, var5, var4.getProtectionDomain())) {
               this.types.add(var4);
            } else {
               boolean var8 = true;
               boolean var9 = true;

               boolean var10001;
               String var121;
               ClassLoader var124;
               label1211: {
                  label1219: {
                     ClassLoader var125;
                     String var126;
                     label1220: {
                        ClassLoader var10;
                        Throwable var10000;
                        label1221: {
                           try {
                              var121 = TypeDescription.ForLoadedType.getName(var4);
                              var10 = var4.getClassLoader();
                           } catch (Throwable var120) {
                              var10000 = var120;
                              var10001 = false;
                              break label1221;
                           }

                           if (var5 != null) {
                              var7 = true;
                           } else {
                              var7 = false;
                           }

                           ClassLoader var122;
                           try {
                              var2.onDiscovery(var121, var10, var6, var7);
                              var122 = var4.getClassLoader();
                           } catch (Throwable var119) {
                              var10000 = var119;
                              var10001 = false;
                              break label1221;
                           }

                           if (var5 != null) {
                              var7 = true;
                           } else {
                              var7 = false;
                           }

                           label1200:
                           try {
                              var2.onIgnored(var3, var122, var6, var7);
                              break label1220;
                           } catch (Throwable var118) {
                              var10000 = var118;
                              var10001 = false;
                              break label1200;
                           }
                        }

                        Throwable var123 = var10000;

                        label1222: {
                           label1223: {
                              try {
                                 var121 = TypeDescription.ForLoadedType.getName(var4);
                                 var10 = var4.getClassLoader();
                              } catch (Throwable var117) {
                                 var10000 = var117;
                                 var10001 = false;
                                 break label1223;
                              }

                              if (var5 != null) {
                                 var7 = true;
                              } else {
                                 var7 = false;
                              }

                              label1190:
                              try {
                                 var2.onError(var121, var10, var6, var7, var123);
                                 break label1222;
                              } catch (Throwable var116) {
                                 var10000 = var116;
                                 var10001 = false;
                                 break label1190;
                              }
                           }

                           var123 = var10000;

                           try {
                              var121 = TypeDescription.ForLoadedType.getName(var4);
                              var125 = var4.getClassLoader();
                           } catch (Throwable var112) {
                              var10001 = false;
                              return;
                           }

                           if (var5 != null) {
                              var7 = var8;
                           } else {
                              var7 = false;
                           }

                           try {
                              var2.onComplete(var121, var125, var6, var7);
                              throw var123;
                           } catch (Throwable var111) {
                              var10001 = false;
                              return;
                           }
                        }

                        try {
                           var126 = TypeDescription.ForLoadedType.getName(var4);
                           var125 = var4.getClassLoader();
                        } catch (Throwable var114) {
                           var10001 = false;
                           return;
                        }

                        var121 = var126;
                        var124 = var125;
                        if (var5 != null) {
                           var7 = var9;
                           var121 = var126;
                           var124 = var125;
                           break label1211;
                        }
                        break label1219;
                     }

                     try {
                        var126 = TypeDescription.ForLoadedType.getName(var4);
                        var125 = var4.getClassLoader();
                     } catch (Throwable var115) {
                        var10001 = false;
                        return;
                     }

                     var121 = var126;
                     var124 = var125;
                     if (var5 != null) {
                        var7 = var9;
                        var121 = var126;
                        var124 = var125;
                        break label1211;
                     }
                  }

                  var7 = false;
               }

               try {
                  var2.onComplete(var121, var124, var6, var7);
               } catch (Throwable var113) {
                  var10001 = false;
                  return;
               }
            }

         }

         protected int apply(Instrumentation var1, BatchAllocator var2, Listener var3, int var4) {
            HashMap var5 = new HashMap();

            for(PrependableIterator var10 = new PrependableIterator(var2.batch(this.types)); var10.hasNext(); ++var4) {
               List var7 = var10.next();
               var3.onBatch(var4, var7, this.types);

               try {
                  this.doApply(var1, var7);
               } catch (Throwable var9) {
                  var10.prepend(var3.onError(var4, var7, var9, this.types));
                  var5.put(var7, var9);
                  continue;
               }
            }

            var3.onComplete(var4, this.types, var5);
            return var4;
         }

         protected void consider(Class<?> var1, boolean var2) {
            JavaModule var3 = JavaModule.ofType(var1);

            Throwable var10000;
            boolean var10001;
            Throwable var5;
            label778: {
               TypePool var4;
               try {
                  var4 = this.poolStrategy.typePool(this.locationStrategy.classFileLocator(var1.getClassLoader(), var3), var1.getClassLoader());
               } catch (Throwable var112) {
                  var10000 = var112;
                  var10001 = false;
                  break label778;
               }

               try {
                  this.doConsider(this.matcher, this.listener, this.descriptionStrategy.apply(TypeDescription.ForLoadedType.getName(var1), var1, var4, this.circularityLock, var1.getClassLoader(), var3), var1, var1, var3, var2);
                  return;
               } catch (Throwable var111) {
                  label784: {
                     var5 = var111;

                     try {
                        if (this.descriptionStrategy.isLoadedFirst() && this.fallbackStrategy.isFallback(var1, var5)) {
                           this.doConsider(this.matcher, this.listener, var4.describe(TypeDescription.ForLoadedType.getName(var1)).resolve(), var1, (Class)null, var3, true);
                           return;
                        }
                     } catch (Throwable var110) {
                        var10000 = var110;
                        var10001 = false;
                        break label784;
                     }

                     label769:
                     try {
                        throw var5;
                     } catch (Throwable var109) {
                        var10000 = var109;
                        var10001 = false;
                        break label769;
                     }
                  }
               }
            }

            var5 = var10000;

            try {
               this.listener.onDiscovery(TypeDescription.ForLoadedType.getName(var1), var1.getClassLoader(), var3, true);
            } finally {
               try {
                  this.listener.onError(TypeDescription.ForLoadedType.getName(var1), var1.getClassLoader(), var3, true, var5);
               } finally {
                  try {
                     this.listener.onComplete(TypeDescription.ForLoadedType.getName(var1), var1.getClassLoader(), var3, true);
                  } catch (Throwable var106) {
                     var10001 = false;
                     return;
                  }
               }
            }

         }

         protected abstract void doApply(Instrumentation var1, List<Class<?>> var2) throws UnmodifiableClassException, ClassNotFoundException;

         protected static class ForRedefinition extends Collector {
            protected ForRedefinition(RawMatcher var1, PoolStrategy var2, LocationStrategy var3, DescriptionStrategy var4, Listener var5, FallbackStrategy var6, CircularityLock var7) {
               super(var1, var2, var3, var4, var5, var6, var7);
            }

            protected void doApply(Instrumentation var1, List<Class<?>> var2) throws UnmodifiableClassException, ClassNotFoundException {
               ArrayList var3 = new ArrayList(var2.size());
               Iterator var101 = var2.iterator();

               while(var101.hasNext()) {
                  Class var4 = (Class)var101.next();

                  try {
                     ClassDefinition var102 = new ClassDefinition(var4, this.locationStrategy.classFileLocator(var4.getClassLoader(), JavaModule.ofType(var4)).locate(TypeDescription.ForLoadedType.getName(var4)).resolve());
                     var3.add(var102);
                  } catch (Throwable var100) {
                     Throwable var7 = var100;

                     boolean var10001;
                     JavaModule var5;
                     try {
                        var5 = JavaModule.ofType(var4);
                     } catch (Throwable var99) {
                        var10001 = false;
                        continue;
                     }

                     try {
                        this.listener.onDiscovery(TypeDescription.ForLoadedType.getName(var4), var4.getClassLoader(), var5, true);
                        continue;
                     } finally {
                        try {
                           this.listener.onError(TypeDescription.ForLoadedType.getName(var4), var4.getClassLoader(), var5, true, var7);
                        } finally {
                           try {
                              this.listener.onComplete(TypeDescription.ForLoadedType.getName(var4), var4.getClassLoader(), var5, true);
                           } catch (Throwable var96) {
                              var10001 = false;
                              continue;
                           }
                        }
                     }
                  }
               }

               if (!var3.isEmpty()) {
                  this.circularityLock.release();

                  try {
                     var1.redefineClasses((ClassDefinition[])var3.toArray(new ClassDefinition[0]));
                  } finally {
                     this.circularityLock.acquire();
                  }
               }

            }
         }

         protected static class ForRetransformation extends Collector {
            protected ForRetransformation(RawMatcher var1, PoolStrategy var2, LocationStrategy var3, DescriptionStrategy var4, Listener var5, FallbackStrategy var6, CircularityLock var7) {
               super(var1, var2, var3, var4, var5, var6, var7);
            }

            protected void doApply(Instrumentation var1, List<Class<?>> var2) throws UnmodifiableClassException {
               if (!var2.isEmpty()) {
                  this.circularityLock.release();

                  try {
                     AgentBuilder.RedefinitionStrategy.DISPATCHER.retransformClasses(var1, (Class[])var2.toArray(new Class[0]));
                  } finally {
                     this.circularityLock.acquire();
                  }
               }

            }
         }

         protected static class PrependableIterator implements Iterator<List<Class<?>>> {
            private final List<Iterator<? extends List<Class<?>>>> backlog;
            private Iterator<? extends List<Class<?>>> current;

            protected PrependableIterator(Iterable<? extends List<Class<?>>> var1) {
               this.current = var1.iterator();
               this.backlog = new ArrayList();
            }

            public boolean hasNext() {
               return this.current.hasNext();
            }

            public List<Class<?>> next() {
               List var2;
               try {
                  var2 = (List)this.current.next();
               } finally {
                  while(!this.current.hasNext() && !this.backlog.isEmpty()) {
                     List var1 = this.backlog;
                     this.current = (Iterator)var1.remove(var1.size() - 1);
                  }

               }

               return var2;
            }

            public void prepend(Iterable<? extends List<Class<?>>> var1) {
               Iterator var2 = var1.iterator();
               if (var2.hasNext()) {
                  if (this.current.hasNext()) {
                     this.backlog.add(this.current);
                  }

                  this.current = var2;
               }

            }

            public void remove() {
               throw new UnsupportedOperationException("remove");
            }
         }
      }

      public interface DiscoveryStrategy {
         Iterable<Iterable<Class<?>>> resolve(Instrumentation var1);

         @HashCodeAndEqualsPlugin.Enhance
         public static class Explicit implements DiscoveryStrategy {
            private final Set<Class<?>> types;

            public Explicit(Set<Class<?>> var1) {
               this.types = var1;
            }

            public Explicit(Class<?>... var1) {
               this((Set)(new LinkedHashSet(Arrays.asList(var1))));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.types.equals(((Explicit)var1).types);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.types.hashCode();
            }

            public Iterable<Iterable<Class<?>>> resolve(Instrumentation var1) {
               return Collections.singleton(this.types);
            }
         }

         public static enum Reiterating implements DiscoveryStrategy {
            private static final Reiterating[] $VALUES;
            INSTANCE;

            static {
               Reiterating var0 = new Reiterating("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Reiterating[]{var0};
            }

            public Iterable<Iterable<Class<?>>> resolve(Instrumentation var1) {
               return new ReiteratingIterable(var1);
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class ReiteratingIterable implements Iterable<Iterable<Class<?>>> {
               private final Instrumentation instrumentation;

               protected ReiteratingIterable(Instrumentation var1) {
                  this.instrumentation = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.instrumentation.equals(((ReiteratingIterable)var1).instrumentation);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.instrumentation.hashCode();
               }

               public Iterator<Iterable<Class<?>>> iterator() {
                  return new ReiteratingIterator(this.instrumentation);
               }
            }

            protected static class ReiteratingIterator implements Iterator<Iterable<Class<?>>> {
               private final Instrumentation instrumentation;
               private final Set<Class<?>> processed;
               @MaybeNull
               private List<Class<?>> types;

               protected ReiteratingIterator(Instrumentation var1) {
                  this.instrumentation = var1;
                  this.processed = new HashSet();
               }

               public boolean hasNext() {
                  if (this.types == null) {
                     this.types = new ArrayList();
                     Class[] var3 = this.instrumentation.getAllLoadedClasses();
                     int var2 = var3.length;

                     for(int var1 = 0; var1 < var2; ++var1) {
                        Class var4 = var3[var1];
                        if (var4 != null && this.processed.add(var4)) {
                           this.types.add(var4);
                        }
                     }
                  }

                  return this.types.isEmpty() ^ true;
               }

               public Iterable<Class<?>> next() {
                  if (this.hasNext()) {
                     List var1;
                     try {
                        var1 = this.types;
                     } finally {
                        this.types = null;
                     }

                     return var1;
                  } else {
                     throw new NoSuchElementException();
                  }
               }

               public void remove() {
                  throw new UnsupportedOperationException("remove");
               }
            }

            static enum WithSortOrderAssumption implements DiscoveryStrategy {
               private static final WithSortOrderAssumption[] $VALUES;
               INSTANCE;

               static {
                  WithSortOrderAssumption var0 = new WithSortOrderAssumption("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new WithSortOrderAssumption[]{var0};
               }

               public Iterable<Iterable<Class<?>>> resolve(Instrumentation var1) {
                  return new OrderedReiteratingIterable(var1);
               }

               @HashCodeAndEqualsPlugin.Enhance
               protected static class OrderedReiteratingIterable implements Iterable<Iterable<Class<?>>> {
                  private final Instrumentation instrumentation;

                  protected OrderedReiteratingIterable(Instrumentation var1) {
                     this.instrumentation = var1;
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        return this.instrumentation.equals(((OrderedReiteratingIterable)var1).instrumentation);
                     }
                  }

                  public int hashCode() {
                     return this.getClass().hashCode() * 31 + this.instrumentation.hashCode();
                  }

                  public Iterator<Iterable<Class<?>>> iterator() {
                     return new OrderedReiteratingIterator(this.instrumentation);
                  }
               }

               protected static class OrderedReiteratingIterator implements Iterator<Iterable<Class<?>>> {
                  private int index;
                  private final Instrumentation instrumentation;
                  @MaybeNull
                  private List<Class<?>> types;

                  protected OrderedReiteratingIterator(Instrumentation var1) {
                     this.instrumentation = var1;
                     this.index = 0;
                  }

                  public boolean hasNext() {
                     if (this.types == null) {
                        Class[] var1 = this.instrumentation.getAllLoadedClasses();
                        this.types = new ArrayList(Arrays.asList(var1).subList(this.index, var1.length));
                        this.index = var1.length;
                     }

                     return this.types.isEmpty() ^ true;
                  }

                  public Iterable<Class<?>> next() {
                     if (this.hasNext()) {
                        List var1;
                        try {
                           var1 = this.types;
                        } finally {
                           this.types = null;
                        }

                        return var1;
                     } else {
                        throw new NoSuchElementException();
                     }
                  }

                  public void remove() {
                     throw new UnsupportedOperationException("remove");
                  }
               }
            }
         }

         public static enum SinglePass implements DiscoveryStrategy {
            private static final SinglePass[] $VALUES;
            INSTANCE;

            static {
               SinglePass var0 = new SinglePass("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new SinglePass[]{var0};
            }

            public Iterable<Iterable<Class<?>>> resolve(Instrumentation var1) {
               return Collections.singleton(Arrays.asList(var1.getAllLoadedClasses()));
            }
         }
      }

      @JavaDispatcher.Proxied("java.lang.instrument.Instrumentation")
      protected interface Dispatcher {
         @JavaDispatcher.Proxied("isModifiableClass")
         boolean isModifiableClass(Instrumentation var1, Class<?> var2);

         @JavaDispatcher.Defaults
         @JavaDispatcher.Proxied("isRetransformClassesSupported")
         boolean isRetransformClassesSupported(Instrumentation var1);

         @JavaDispatcher.Proxied("retransformClasses")
         void retransformClasses(Instrumentation var1, Class<?>[] var2) throws UnmodifiableClassException;
      }

      public interface Listener {
         void onBatch(int var1, List<Class<?>> var2, List<Class<?>> var3);

         void onComplete(int var1, List<Class<?>> var2, Map<List<Class<?>>, Throwable> var3);

         Iterable<? extends List<Class<?>>> onError(int var1, List<Class<?>> var2, Throwable var3, List<Class<?>> var4);

         @HashCodeAndEqualsPlugin.Enhance
         public abstract static class Adapter implements Listener {
            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else {
                  return this.getClass() == var1.getClass();
               }
            }

            public int hashCode() {
               return this.getClass().hashCode();
            }

            public void onBatch(int var1, List<Class<?>> var2, List<Class<?>> var3) {
            }

            public void onComplete(int var1, List<Class<?>> var2, Map<List<Class<?>>, Throwable> var3) {
            }

            public Iterable<? extends List<Class<?>>> onError(int var1, List<Class<?>> var2, Throwable var3, List<Class<?>> var4) {
               return Collections.emptyList();
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class BatchReallocator extends Adapter {
            private final BatchAllocator batchAllocator;

            public BatchReallocator(BatchAllocator var1) {
               this.batchAllocator = var1;
            }

            public static Listener splitting() {
               return new BatchReallocator(new BatchAllocator.Partitioning(2));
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
                  return this.batchAllocator.equals(((BatchReallocator)var1).batchAllocator);
               }
            }

            public int hashCode() {
               return super.hashCode() * 31 + this.batchAllocator.hashCode();
            }

            public Iterable<? extends List<Class<?>>> onError(int var1, List<Class<?>> var2, Throwable var3, List<Class<?>> var4) {
               Object var5;
               if (var2.size() < 2) {
                  var5 = Collections.emptyList();
               } else {
                  var5 = this.batchAllocator.batch(var2);
               }

               return (Iterable)var5;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Compound implements Listener {
            private final List<Listener> listeners;

            public Compound(List<? extends Listener> var1) {
               this.listeners = new ArrayList();
               Iterator var2 = var1.iterator();

               while(var2.hasNext()) {
                  Listener var3 = (Listener)var2.next();
                  if (var3 instanceof Compound) {
                     this.listeners.addAll(((Compound)var3).listeners);
                  } else if (!(var3 instanceof NoOp)) {
                     this.listeners.add(var3);
                  }
               }

            }

            public Compound(Listener... var1) {
               this(Arrays.asList(var1));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.listeners.equals(((Compound)var1).listeners);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.listeners.hashCode();
            }

            public void onBatch(int var1, List<Class<?>> var2, List<Class<?>> var3) {
               Iterator var4 = this.listeners.iterator();

               while(var4.hasNext()) {
                  ((Listener)var4.next()).onBatch(var1, var2, var3);
               }

            }

            public void onComplete(int var1, List<Class<?>> var2, Map<List<Class<?>>, Throwable> var3) {
               Iterator var4 = this.listeners.iterator();

               while(var4.hasNext()) {
                  ((Listener)var4.next()).onComplete(var1, var2, var3);
               }

            }

            public Iterable<? extends List<Class<?>>> onError(int var1, List<Class<?>> var2, Throwable var3, List<Class<?>> var4) {
               ArrayList var6 = new ArrayList();
               Iterator var5 = this.listeners.iterator();

               while(var5.hasNext()) {
                  var6.add(((Listener)var5.next()).onError(var1, var2, var3, var4));
               }

               return new CompoundIterable(var6);
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class CompoundIterable implements Iterable<List<Class<?>>> {
               private final List<Iterable<? extends List<Class<?>>>> iterables;

               protected CompoundIterable(List<Iterable<? extends List<Class<?>>>> var1) {
                  this.iterables = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.iterables.equals(((CompoundIterable)var1).iterables);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.iterables.hashCode();
               }

               public Iterator<List<Class<?>>> iterator() {
                  return new CompoundIterator(new ArrayList(this.iterables));
               }

               protected static class CompoundIterator implements Iterator<List<Class<?>>> {
                  private final List<Iterable<? extends List<Class<?>>>> backlog;
                  @MaybeNull
                  private Iterator<? extends List<Class<?>>> current;

                  protected CompoundIterator(List<Iterable<? extends List<Class<?>>>> var1) {
                     this.backlog = var1;
                     this.forward();
                  }

                  private void forward() {
                     while(true) {
                        Iterator var1 = this.current;
                        if (var1 != null && var1.hasNext() || this.backlog.isEmpty()) {
                           return;
                        }

                        this.current = ((Iterable)this.backlog.remove(0)).iterator();
                     }
                  }

                  public boolean hasNext() {
                     Iterator var2 = this.current;
                     boolean var1;
                     if (var2 != null && var2.hasNext()) {
                        var1 = true;
                     } else {
                        var1 = false;
                     }

                     return var1;
                  }

                  public List<Class<?>> next() {
                     Throwable var10000;
                     label91: {
                        Iterator var1;
                        boolean var10001;
                        try {
                           var1 = this.current;
                        } catch (Throwable var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label91;
                        }

                        if (var1 != null) {
                           label85: {
                              List var14;
                              try {
                                 var14 = (List)var1.next();
                              } catch (Throwable var11) {
                                 var10000 = var11;
                                 var10001 = false;
                                 break label85;
                              }

                              this.forward();
                              return var14;
                           }
                        } else {
                           label87:
                           try {
                              NoSuchElementException var16 = new NoSuchElementException();
                              throw var16;
                           } catch (Throwable var12) {
                              var10000 = var12;
                              var10001 = false;
                              break label87;
                           }
                        }
                     }

                     Throwable var15 = var10000;
                     this.forward();
                     throw var15;
                  }

                  public void remove() {
                     throw new UnsupportedOperationException("remove");
                  }
               }
            }
         }

         public static enum ErrorEscalating implements Listener {
            private static final ErrorEscalating[] $VALUES;
            FAIL_FAST,
            FAIL_LAST;

            static {
               ErrorEscalating var0 = new ErrorEscalating("FAIL_FAST", 0) {
                  public void onComplete(int var1, List<Class<?>> var2, Map<List<Class<?>>, Throwable> var3) {
                  }

                  public Iterable<? extends List<Class<?>>> onError(int var1, List<Class<?>> var2, Throwable var3, List<Class<?>> var4) {
                     StringBuilder var5 = new StringBuilder();
                     var5.append("Could not transform any of ");
                     var5.append(var2);
                     throw new IllegalStateException(var5.toString(), var3);
                  }
               };
               FAIL_FAST = var0;
               ErrorEscalating var1 = new ErrorEscalating("FAIL_LAST", 1) {
                  public void onComplete(int var1, List<Class<?>> var2, Map<List<Class<?>>, Throwable> var3) {
                     if (!var3.isEmpty()) {
                        StringBuilder var4 = new StringBuilder();
                        var4.append("Could not transform any of ");
                        var4.append(var3);
                        throw new IllegalStateException(var4.toString());
                     }
                  }

                  public Iterable<? extends List<Class<?>>> onError(int var1, List<Class<?>> var2, Throwable var3, List<Class<?>> var4) {
                     return Collections.emptyList();
                  }
               };
               FAIL_LAST = var1;
               $VALUES = new ErrorEscalating[]{var0, var1};
            }

            private ErrorEscalating() {
            }

            // $FF: synthetic method
            ErrorEscalating(Object var3) {
               this();
            }

            public void onBatch(int var1, List<Class<?>> var2, List<Class<?>> var3) {
            }
         }

         public static enum NoOp implements Listener {
            private static final NoOp[] $VALUES;
            INSTANCE;

            static {
               NoOp var0 = new NoOp("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new NoOp[]{var0};
            }

            public void onBatch(int var1, List<Class<?>> var2, List<Class<?>> var3) {
            }

            public void onComplete(int var1, List<Class<?>> var2, Map<List<Class<?>>, Throwable> var3) {
            }

            public Iterable<? extends List<Class<?>>> onError(int var1, List<Class<?>> var2, Throwable var3, List<Class<?>> var4) {
               return Collections.emptyList();
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Pausing extends Adapter {
            private final long value;

            protected Pausing(long var1) {
               this.value = var1;
            }

            public static Listener of(long var0, TimeUnit var2) {
               long var5;
               int var3 = (var5 = var0 - 0L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
               if (var3 > 0) {
                  return new Pausing(var2.toMillis(var0));
               } else if (var3 == 0) {
                  return AgentBuilder.RedefinitionStrategy.Listener.NoOp.INSTANCE;
               } else {
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Cannot sleep for a non-positive amount of time: ");
                  var4.append(var0);
                  throw new IllegalArgumentException(var4.toString());
               }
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
                  return this.value == ((Pausing)var1).value;
               }
            }

            public int hashCode() {
               int var1 = super.hashCode();
               long var2 = this.value;
               return var1 * 31 + (int)(var2 ^ var2 >>> 32);
            }

            public void onBatch(int var1, List<Class<?>> var2, List<Class<?>> var3) {
               if (var1 > 0) {
                  try {
                     Thread.sleep(this.value);
                  } catch (InterruptedException var4) {
                     Thread.currentThread().interrupt();
                     throw new IllegalStateException(var4);
                  }
               }

            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class StreamWriting implements Listener {
            private final PrintStream printStream;

            public StreamWriting(PrintStream var1) {
               this.printStream = var1;
            }

            public static Listener toSystemError() {
               return new StreamWriting(System.err);
            }

            public static Listener toSystemOut() {
               return new StreamWriting(System.out);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.printStream.equals(((StreamWriting)var1).printStream);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.printStream.hashCode();
            }

            public void onBatch(int var1, List<Class<?>> var2, List<Class<?>> var3) {
               this.printStream.printf("[Byte Buddy] REDEFINE BATCH #%d [%d of %d type(s)]%n", var1, var2.size(), var3.size());
            }

            public void onComplete(int var1, List<Class<?>> var2, Map<List<Class<?>>, Throwable> var3) {
               this.printStream.printf("[Byte Buddy] REDEFINE COMPLETE %d batch(es) containing %d types [%d failed batch(es)]%n", var1, var2.size(), var3.size());
            }

            public Iterable<? extends List<Class<?>>> onError(int param1, List<Class<?>> param2, Throwable param3, List<Class<?>> param4) {
               // $FF: Couldn't be decompiled
            }
         }

         public static enum Yielding implements Listener {
            private static final Yielding[] $VALUES;
            INSTANCE;

            static {
               Yielding var0 = new Yielding("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Yielding[]{var0};
            }

            public void onBatch(int var1, List<Class<?>> var2, List<Class<?>> var3) {
               if (var1 > 0) {
                  Thread.yield();
               }

            }

            public void onComplete(int var1, List<Class<?>> var2, Map<List<Class<?>>, Throwable> var3) {
            }

            public Iterable<? extends List<Class<?>>> onError(int var1, List<Class<?>> var2, Throwable var3, List<Class<?>> var4) {
               return Collections.emptyList();
            }
         }
      }

      protected interface ResubmissionEnforcer {
         boolean isEnforced(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4);

         public static enum Disabled implements ResubmissionEnforcer {
            private static final Disabled[] $VALUES;
            INSTANCE;

            static {
               Disabled var0 = new Disabled("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Disabled[]{var0};
            }

            public boolean isEnforced(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4) {
               return false;
            }
         }
      }

      public interface ResubmissionScheduler {
         boolean isAlive();

         Cancelable schedule(Runnable var1);

         @HashCodeAndEqualsPlugin.Enhance
         public static class AtFixedRate implements ResubmissionScheduler {
            private final ScheduledExecutorService scheduledExecutorService;
            private final long time;
            private final TimeUnit timeUnit;

            public AtFixedRate(ScheduledExecutorService var1, long var2, TimeUnit var4) {
               this.scheduledExecutorService = var1;
               this.time = var2;
               this.timeUnit = var4;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  long var2 = this.time;
                  AtFixedRate var4 = (AtFixedRate)var1;
                  if (var2 != var4.time) {
                     return false;
                  } else if (!this.timeUnit.equals(var4.timeUnit)) {
                     return false;
                  } else {
                     return this.scheduledExecutorService.equals(var4.scheduledExecutorService);
                  }
               }
            }

            public int hashCode() {
               int var2 = this.getClass().hashCode();
               int var1 = this.scheduledExecutorService.hashCode();
               long var3 = this.time;
               return ((var2 * 31 + var1) * 31 + (int)(var3 ^ var3 >>> 32)) * 31 + this.timeUnit.hashCode();
            }

            public boolean isAlive() {
               return this.scheduledExecutorService.isShutdown() ^ true;
            }

            public Cancelable schedule(Runnable var1) {
               ScheduledExecutorService var4 = this.scheduledExecutorService;
               long var2 = this.time;
               return new Cancelable.ForFuture(var4.scheduleAtFixedRate(var1, var2, var2, this.timeUnit));
            }
         }

         public interface Cancelable {
            void cancel();

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForFuture implements Cancelable {
               private final Future<?> future;

               public ForFuture(Future<?> var1) {
                  this.future = var1;
               }

               public void cancel() {
                  this.future.cancel(true);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.future.equals(((ForFuture)var1).future);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.future.hashCode();
               }
            }

            public static enum NoOp implements Cancelable {
               private static final NoOp[] $VALUES;
               INSTANCE;

               static {
                  NoOp var0 = new NoOp("INSTANCE", 0);
                  INSTANCE = var0;
                  $VALUES = new NoOp[]{var0};
               }

               public void cancel() {
               }
            }
         }

         public static enum NoOp implements ResubmissionScheduler {
            private static final NoOp[] $VALUES;
            INSTANCE;

            static {
               NoOp var0 = new NoOp("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new NoOp[]{var0};
            }

            public boolean isAlive() {
               return false;
            }

            public Cancelable schedule(Runnable var1) {
               return AgentBuilder.RedefinitionStrategy.ResubmissionScheduler.Cancelable.NoOp.INSTANCE;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class WithFixedDelay implements ResubmissionScheduler {
            private final ScheduledExecutorService scheduledExecutorService;
            private final long time;
            private final TimeUnit timeUnit;

            public WithFixedDelay(ScheduledExecutorService var1, long var2, TimeUnit var4) {
               this.scheduledExecutorService = var1;
               this.time = var2;
               this.timeUnit = var4;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  long var2 = this.time;
                  WithFixedDelay var4 = (WithFixedDelay)var1;
                  if (var2 != var4.time) {
                     return false;
                  } else if (!this.timeUnit.equals(var4.timeUnit)) {
                     return false;
                  } else {
                     return this.scheduledExecutorService.equals(var4.scheduledExecutorService);
                  }
               }
            }

            public int hashCode() {
               int var1 = this.getClass().hashCode();
               int var2 = this.scheduledExecutorService.hashCode();
               long var3 = this.time;
               return ((var1 * 31 + var2) * 31 + (int)(var3 ^ var3 >>> 32)) * 31 + this.timeUnit.hashCode();
            }

            public boolean isAlive() {
               return this.scheduledExecutorService.isShutdown() ^ true;
            }

            public Cancelable schedule(Runnable var1) {
               ScheduledExecutorService var4 = this.scheduledExecutorService;
               long var2 = this.time;
               return new Cancelable.ForFuture(var4.scheduleWithFixedDelay(var1, var2, var2, this.timeUnit));
            }
         }
      }

      protected interface ResubmissionStrategy {
         Installation apply(Instrumentation var1, PoolStrategy var2, LocationStrategy var3, DescriptionStrategy var4, FallbackStrategy var5, Listener var6, InstallationListener var7, CircularityLock var8, RawMatcher var9, RedefinitionStrategy var10, BatchAllocator var11, Listener var12);

         public static enum Disabled implements ResubmissionStrategy {
            private static final Disabled[] $VALUES;
            INSTANCE;

            static {
               Disabled var0 = new Disabled("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Disabled[]{var0};
            }

            public Installation apply(Instrumentation var1, PoolStrategy var2, LocationStrategy var3, DescriptionStrategy var4, FallbackStrategy var5, Listener var6, InstallationListener var7, CircularityLock var8, RawMatcher var9, RedefinitionStrategy var10, BatchAllocator var11, Listener var12) {
               return new Installation(var6, var7, AgentBuilder.RedefinitionStrategy.ResubmissionEnforcer.Disabled.INSTANCE);
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Enabled implements ResubmissionStrategy {
            private final RedefinitionListenable.ResubmissionImmediateMatcher resubmissionImmediateMatcher;
            private final RedefinitionListenable.ResubmissionOnErrorMatcher resubmissionOnErrorMatcher;
            private final ResubmissionScheduler resubmissionScheduler;

            protected Enabled(ResubmissionScheduler var1, RedefinitionListenable.ResubmissionOnErrorMatcher var2, RedefinitionListenable.ResubmissionImmediateMatcher var3) {
               this.resubmissionScheduler = var1;
               this.resubmissionOnErrorMatcher = var2;
               this.resubmissionImmediateMatcher = var3;
            }

            public Installation apply(Instrumentation var1, PoolStrategy var2, LocationStrategy var3, DescriptionStrategy var4, FallbackStrategy var5, Listener var6, InstallationListener var7, CircularityLock var8, RawMatcher var9, RedefinitionStrategy var10, BatchAllocator var11, Listener var12) {
               if (this.resubmissionScheduler.isAlive()) {
                  ConcurrentHashMap var13 = new ConcurrentHashMap();
                  Resubmitter var14 = new Resubmitter(this.resubmissionOnErrorMatcher, this.resubmissionImmediateMatcher, var13);
                  return new Installation(new Listener.Compound(new Listener[]{var14, var6}), new InstallationListener.Compound(new InstallationListener[]{new ResubmissionInstallationListener(var1, this.resubmissionScheduler, var2, var3, var4, var5, var6, var8, var9, var10, var11, var12, var13), var7}), var14);
               } else {
                  StringBuilder var15 = new StringBuilder();
                  var15.append("Resubmission scheduler ");
                  var15.append(this.resubmissionScheduler);
                  var15.append(" is not alive");
                  throw new IllegalStateException(var15.toString());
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
                  ResubmissionScheduler var2 = this.resubmissionScheduler;
                  Enabled var3 = (Enabled)var1;
                  if (!var2.equals(var3.resubmissionScheduler)) {
                     return false;
                  } else if (!this.resubmissionOnErrorMatcher.equals(var3.resubmissionOnErrorMatcher)) {
                     return false;
                  } else {
                     return this.resubmissionImmediateMatcher.equals(var3.resubmissionImmediateMatcher);
                  }
               }
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.resubmissionScheduler.hashCode()) * 31 + this.resubmissionOnErrorMatcher.hashCode()) * 31 + this.resubmissionImmediateMatcher.hashCode();
            }

            protected static class LookupKey {
               @MaybeNull
               private final ClassLoader classLoader;
               private final int hashCode;

               protected LookupKey(@MaybeNull ClassLoader var1) {
                  this.classLoader = var1;
                  this.hashCode = System.identityHashCode(var1);
               }

               public boolean equals(@MaybeNull Object var1) {
                  boolean var2 = true;
                  boolean var3 = true;
                  if (this == var1) {
                     return true;
                  } else if (var1 instanceof LookupKey) {
                     if (this.classLoader == ((LookupKey)var1).classLoader) {
                        var2 = var3;
                     } else {
                        var2 = false;
                     }

                     return var2;
                  } else if (!(var1 instanceof StorageKey)) {
                     return false;
                  } else {
                     StorageKey var4 = (StorageKey)var1;
                     if (this.hashCode != var4.hashCode || this.classLoader != var4.get()) {
                        var2 = false;
                     }

                     return var2;
                  }
               }

               public int hashCode() {
                  return this.hashCode;
               }
            }

            protected static class ResubmissionInstallationListener extends InstallationListener.Adapter implements Runnable {
               @MaybeNull
               private volatile ResubmissionScheduler.Cancelable cancelable;
               private final CircularityLock circularityLock;
               private final DescriptionStrategy descriptionStrategy;
               private final FallbackStrategy fallbackStrategy;
               private final Instrumentation instrumentation;
               private final Listener listener;
               private final LocationStrategy locationStrategy;
               private final RawMatcher matcher;
               private final PoolStrategy poolStrategy;
               private final BatchAllocator redefinitionBatchAllocator;
               private final Listener redefinitionBatchListener;
               private final RedefinitionStrategy redefinitionStrategy;
               private final ResubmissionScheduler resubmissionScheduler;
               private final ConcurrentMap<StorageKey, Set<String>> types;

               protected ResubmissionInstallationListener(Instrumentation var1, ResubmissionScheduler var2, PoolStrategy var3, LocationStrategy var4, DescriptionStrategy var5, FallbackStrategy var6, Listener var7, CircularityLock var8, RawMatcher var9, RedefinitionStrategy var10, BatchAllocator var11, Listener var12, ConcurrentMap<StorageKey, Set<String>> var13) {
                  this.instrumentation = var1;
                  this.resubmissionScheduler = var2;
                  this.poolStrategy = var3;
                  this.locationStrategy = var4;
                  this.descriptionStrategy = var5;
                  this.fallbackStrategy = var6;
                  this.listener = var7;
                  this.circularityLock = var8;
                  this.matcher = var9;
                  this.redefinitionStrategy = var10;
                  this.redefinitionBatchAllocator = var11;
                  this.redefinitionBatchListener = var12;
                  this.types = var13;
               }

               public void onInstall(Instrumentation var1, ResettableClassFileTransformer var2) {
                  this.cancelable = this.resubmissionScheduler.schedule(this);
               }

               public void onReset(Instrumentation var1, ResettableClassFileTransformer var2) {
                  ResubmissionScheduler.Cancelable var3 = this.cancelable;
                  if (var3 != null) {
                     var3.cancel();
                  }

               }

               public void run() {
                  boolean var2 = this.circularityLock.acquire();

                  Throwable var10000;
                  label1579: {
                     Iterator var3;
                     Collector var5;
                     boolean var10001;
                     try {
                        var5 = this.redefinitionStrategy.make(this.poolStrategy, this.locationStrategy, this.descriptionStrategy, this.fallbackStrategy, this.listener, this.matcher, this.circularityLock);
                        var3 = this.types.entrySet().iterator();
                     } catch (Throwable var134) {
                        var10000 = var134;
                        var10001 = false;
                        break label1579;
                     }

                     while(true) {
                        boolean var1;
                        try {
                           if (!var3.hasNext()) {
                              break;
                           }

                           var1 = Thread.interrupted();
                        } catch (Throwable var139) {
                           var10000 = var139;
                           var10001 = false;
                           break label1579;
                        }

                        if (var1) {
                           if (var2) {
                              this.circularityLock.release();
                           }

                           return;
                        }

                        ClassLoader var4;
                        Map.Entry var6;
                        try {
                           var6 = (Map.Entry)var3.next();
                           var4 = (ClassLoader)((StorageKey)var6.getKey()).get();
                        } catch (Throwable var133) {
                           var10000 = var133;
                           var10001 = false;
                           break label1579;
                        }

                        if (var4 == null) {
                           label1586: {
                              label1560:
                              try {
                                 if (!((StorageKey)var6.getKey()).isBootstrapLoader()) {
                                    break label1560;
                                 }
                                 break label1586;
                              } catch (Throwable var138) {
                                 var10000 = var138;
                                 var10001 = false;
                                 break label1579;
                              }

                              try {
                                 var3.remove();
                                 continue;
                              } catch (Throwable var132) {
                                 var10000 = var132;
                                 var10001 = false;
                                 break label1579;
                              }
                           }
                        }

                        Iterator var141;
                        try {
                           var141 = ((Set)var6.getValue()).iterator();
                        } catch (Throwable var131) {
                           var10000 = var131;
                           var10001 = false;
                           break label1579;
                        }

                        while(true) {
                           try {
                              if (!var141.hasNext()) {
                                 break;
                              }

                              var1 = Thread.interrupted();
                           } catch (Throwable var135) {
                              var10000 = var135;
                              var10001 = false;
                              break label1579;
                           }

                           if (var1) {
                              if (var2) {
                                 this.circularityLock.release();
                              }

                              return;
                           }

                           label1548: {
                              Class var7;
                              label1547: {
                                 label1546: {
                                    try {
                                       var7 = Class.forName((String)var141.next(), false, var4);
                                       if (!var7.isArray() && !var7.isPrimitive() && (AgentBuilder.RedefinitionStrategy.DISPATCHER.isModifiableClass(this.instrumentation, var7) || ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5).isAtMost(ClassFileVersion.JAVA_V5))) {
                                          break label1546;
                                       }
                                    } catch (Throwable var137) {
                                       var10001 = false;
                                       break label1548;
                                    }

                                    var1 = false;
                                    break label1547;
                                 }

                                 var1 = true;
                              }

                              label1534:
                              try {
                                 var5.consider(var7, var1);
                              } catch (Throwable var136) {
                                 var10001 = false;
                                 break label1534;
                              }
                           }

                           try {
                              var141.remove();
                           } catch (Throwable var130) {
                              var10000 = var130;
                              var10001 = false;
                              break label1579;
                           }
                        }
                     }

                     try {
                        var5.apply(this.instrumentation, this.redefinitionBatchAllocator, this.redefinitionBatchListener, 0);
                     } catch (Throwable var129) {
                        var10000 = var129;
                        var10001 = false;
                        break label1579;
                     }

                     if (var2) {
                        this.circularityLock.release();
                     }

                     return;
                  }

                  Throwable var140 = var10000;
                  if (var2) {
                     this.circularityLock.release();
                  }

                  throw var140;
               }
            }

            protected static class Resubmitter extends Listener.Adapter implements ResubmissionEnforcer {
               private final RedefinitionListenable.ResubmissionImmediateMatcher resubmissionImmediateMatcher;
               private final RedefinitionListenable.ResubmissionOnErrorMatcher resubmissionOnErrorMatcher;
               private final ConcurrentMap<StorageKey, Set<String>> types;

               protected Resubmitter(RedefinitionListenable.ResubmissionOnErrorMatcher var1, RedefinitionListenable.ResubmissionImmediateMatcher var2, ConcurrentMap<StorageKey, Set<String>> var3) {
                  this.resubmissionOnErrorMatcher = var1;
                  this.resubmissionImmediateMatcher = var2;
                  this.types = var3;
               }

               public boolean isEnforced(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, @MaybeNull Class<?> var4) {
                  if (var4 == null && this.resubmissionImmediateMatcher.matches(var1, var2, var3)) {
                     Set var7 = (Set)this.types.get(new LookupKey(var2));
                     Object var6 = var7;
                     if (var7 == null) {
                        var6 = new ConcurrentHashSet();
                        Set var5 = (Set)this.types.putIfAbsent(new StorageKey(var2), var6);
                        if (var5 != null) {
                           var6 = var5;
                        }
                     }

                     ((Set)var6).add(var1);
                     return true;
                  } else {
                     return false;
                  }
               }

               public void onError(String var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, boolean var4, Throwable var5) {
                  if (!var4 && this.resubmissionOnErrorMatcher.matches(var5, var1, var2, var3)) {
                     Set var6 = (Set)this.types.get(new LookupKey(var2));
                     Object var8 = var6;
                     if (var6 == null) {
                        var8 = new ConcurrentHashSet();
                        Set var7 = (Set)this.types.putIfAbsent(new StorageKey(var2), var8);
                        if (var7 != null) {
                           var8 = var7;
                        }
                     }

                     ((Set)var8).add(var1);
                  }

               }

               protected static class ConcurrentHashSet<T> extends AbstractSet<T> {
                  private final ConcurrentMap<T, Boolean> delegate = new ConcurrentHashMap();

                  public boolean add(T var1) {
                     boolean var2;
                     if (this.delegate.put(var1, Boolean.TRUE) == null) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     return var2;
                  }

                  public Iterator<T> iterator() {
                     return this.delegate.keySet().iterator();
                  }

                  public boolean remove(Object var1) {
                     boolean var2;
                     if (this.delegate.remove(var1) != null) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     return var2;
                  }

                  public int size() {
                     return this.delegate.size();
                  }
               }
            }

            protected static class StorageKey extends WeakReference<ClassLoader> {
               private final int hashCode;

               protected StorageKey(@MaybeNull ClassLoader var1) {
                  super(var1);
                  this.hashCode = System.identityHashCode(var1);
               }

               public boolean equals(@MaybeNull Object var1) {
                  boolean var3 = true;
                  boolean var2 = true;
                  if (this == var1) {
                     return true;
                  } else if (var1 instanceof LookupKey) {
                     LookupKey var5 = (LookupKey)var1;
                     if (this.hashCode != var5.hashCode || this.get() != var5.classLoader) {
                        var2 = false;
                     }

                     return var2;
                  } else if (!(var1 instanceof StorageKey)) {
                     return false;
                  } else {
                     StorageKey var4 = (StorageKey)var1;
                     if (this.hashCode == var4.hashCode && this.get() == var4.get()) {
                        var2 = var3;
                     } else {
                        var2 = false;
                     }

                     return var2;
                  }
               }

               public int hashCode() {
                  return this.hashCode;
               }

               protected boolean isBootstrapLoader() {
                  boolean var1;
                  if (this.hashCode == 0) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  return var1;
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Installation {
            private final InstallationListener installationListener;
            private final Listener listener;
            private final ResubmissionEnforcer resubmissionEnforcer;

            protected Installation(Listener var1, InstallationListener var2, ResubmissionEnforcer var3) {
               this.listener = var1;
               this.installationListener = var2;
               this.resubmissionEnforcer = var3;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Listener var2 = this.listener;
                  Installation var3 = (Installation)var1;
                  if (!var2.equals(var3.listener)) {
                     return false;
                  } else if (!this.installationListener.equals(var3.installationListener)) {
                     return false;
                  } else {
                     return this.resubmissionEnforcer.equals(var3.resubmissionEnforcer);
                  }
               }
            }

            protected InstallationListener getInstallationListener() {
               return this.installationListener;
            }

            protected Listener getListener() {
               return this.listener;
            }

            protected ResubmissionEnforcer getResubmissionEnforcer() {
               return this.resubmissionEnforcer;
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.listener.hashCode()) * 31 + this.installationListener.hashCode()) * 31 + this.resubmissionEnforcer.hashCode();
            }
         }
      }
   }

   public interface Transformer {
      DynamicType.Builder<?> transform(DynamicType.Builder<?> var1, TypeDescription var2, @MaybeNull ClassLoader var3, @MaybeNull JavaModule var4, ProtectionDomain var5);

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForAdvice implements Transformer {
         private final Advice.WithCustomMapping advice;
         private final Assigner assigner;
         private final ClassFileLocator classFileLocator;
         private final List<Entry> entries;
         private final Advice.ExceptionHandler exceptionHandler;
         private final LocationStrategy locationStrategy;
         private final PoolStrategy poolStrategy;

         public ForAdvice() {
            this(Advice.withCustomMapping());
         }

         public ForAdvice(Advice.WithCustomMapping var1) {
            this(var1, Advice.ExceptionHandler.Default.SUPPRESSING, Assigner.DEFAULT, ClassFileLocator.NoOp.INSTANCE, AgentBuilder.PoolStrategy.Default.FAST, AgentBuilder.LocationStrategy.ForClassLoader.STRONG, Collections.emptyList());
         }

         protected ForAdvice(Advice.WithCustomMapping var1, Advice.ExceptionHandler var2, Assigner var3, ClassFileLocator var4, PoolStrategy var5, LocationStrategy var6, List<Entry> var7) {
            this.advice = var1;
            this.exceptionHandler = var2;
            this.assigner = var3;
            this.classFileLocator = var4;
            this.poolStrategy = var5;
            this.locationStrategy = var6;
            this.entries = var7;
         }

         public ForAdvice advice(ElementMatcher<? super MethodDescription> var1, String var2) {
            return this.advice((LatentMatcher)(new LatentMatcher.Resolved(var1)), var2);
         }

         public ForAdvice advice(ElementMatcher<? super MethodDescription> var1, String var2, String var3) {
            return this.advice((LatentMatcher)(new LatentMatcher.Resolved(var1)), var2, var3);
         }

         public ForAdvice advice(LatentMatcher<? super MethodDescription> var1, String var2) {
            return this.make(this.advice, this.exceptionHandler, this.assigner, this.classFileLocator, this.poolStrategy, this.locationStrategy, CompoundList.of((List)this.entries, (Object)(new Entry.ForUnifiedAdvice(var1, var2))));
         }

         public ForAdvice advice(LatentMatcher<? super MethodDescription> var1, String var2, String var3) {
            return this.make(this.advice, this.exceptionHandler, this.assigner, this.classFileLocator, this.poolStrategy, this.locationStrategy, CompoundList.of((List)this.entries, (Object)(new Entry.ForSplitAdvice(var1, var2, var3))));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               Advice.WithCustomMapping var2 = this.advice;
               ForAdvice var3 = (ForAdvice)var1;
               if (!var2.equals(var3.advice)) {
                  return false;
               } else if (!this.exceptionHandler.equals(var3.exceptionHandler)) {
                  return false;
               } else if (!this.assigner.equals(var3.assigner)) {
                  return false;
               } else if (!this.classFileLocator.equals(var3.classFileLocator)) {
                  return false;
               } else if (!this.poolStrategy.equals(var3.poolStrategy)) {
                  return false;
               } else if (!this.locationStrategy.equals(var3.locationStrategy)) {
                  return false;
               } else {
                  return this.entries.equals(var3.entries);
               }
            }
         }

         public int hashCode() {
            return ((((((this.getClass().hashCode() * 31 + this.advice.hashCode()) * 31 + this.exceptionHandler.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.classFileLocator.hashCode()) * 31 + this.poolStrategy.hashCode()) * 31 + this.locationStrategy.hashCode()) * 31 + this.entries.hashCode();
         }

         public ForAdvice include(List<? extends ClassFileLocator> var1) {
            return this.make(this.advice, this.exceptionHandler, this.assigner, new ClassFileLocator.Compound(CompoundList.of((Object)this.classFileLocator, (List)var1)), this.poolStrategy, this.locationStrategy, this.entries);
         }

         public ForAdvice include(ClassLoader... var1) {
            LinkedHashSet var4 = new LinkedHashSet();
            int var3 = var1.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               var4.add(ClassFileLocator.ForClassLoader.of(var1[var2]));
            }

            return this.include((List)(new ArrayList(var4)));
         }

         public ForAdvice include(ClassFileLocator... var1) {
            return this.include(Arrays.asList(var1));
         }

         protected ForAdvice make(Advice.WithCustomMapping var1, Advice.ExceptionHandler var2, Assigner var3, ClassFileLocator var4, PoolStrategy var5, LocationStrategy var6, List<Entry> var7) {
            return new ForAdvice(var1, var2, var3, var4, var5, var6, var7);
         }

         public DynamicType.Builder<?> transform(DynamicType.Builder<?> var1, TypeDescription var2, @MaybeNull ClassLoader var3, @MaybeNull JavaModule var4, ProtectionDomain var5) {
            ClassFileLocator.Compound var8 = new ClassFileLocator.Compound(new ClassFileLocator[]{this.classFileLocator, this.locationStrategy.classFileLocator(var3, var4)});
            TypePool var9 = this.poolStrategy.typePool(var8, var3);
            AsmVisitorWrapper.ForDeclaredMethods var6 = new AsmVisitorWrapper.ForDeclaredMethods();

            Entry var10;
            for(Iterator var7 = this.entries.iterator(); var7.hasNext(); var6 = var6.invokable(var10.getMatcher().resolve(var2), this.wrap(var2, var3, var4, var5, var10.resolve(this.advice, var9, var8).withAssigner(this.assigner).withExceptionHandler(this.exceptionHandler)))) {
               var10 = (Entry)var7.next();
            }

            return var1.visit(var6);
         }

         public ForAdvice with(LocationStrategy var1) {
            return this.make(this.advice, this.exceptionHandler, this.assigner, this.classFileLocator, this.poolStrategy, var1, this.entries);
         }

         public ForAdvice with(PoolStrategy var1) {
            return this.make(this.advice, this.exceptionHandler, this.assigner, this.classFileLocator, var1, this.locationStrategy, this.entries);
         }

         public ForAdvice with(Assigner var1) {
            return this.make(this.advice, this.exceptionHandler, var1, this.classFileLocator, this.poolStrategy, this.locationStrategy, this.entries);
         }

         public ForAdvice withExceptionHandler(Advice.ExceptionHandler var1) {
            return this.make(this.advice, var1, this.assigner, this.classFileLocator, this.poolStrategy, this.locationStrategy, this.entries);
         }

         protected AsmVisitorWrapper.ForDeclaredMethods.MethodVisitorWrapper wrap(TypeDescription var1, @MaybeNull ClassLoader var2, @MaybeNull JavaModule var3, ProtectionDomain var4, Advice var5) {
            return var5;
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected abstract static class Entry {
            private final LatentMatcher<? super MethodDescription> matcher;

            protected Entry(LatentMatcher<? super MethodDescription> var1) {
               this.matcher = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.matcher.equals(((Entry)var1).matcher);
               }
            }

            protected LatentMatcher<? super MethodDescription> getMatcher() {
               return this.matcher;
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.matcher.hashCode();
            }

            protected abstract Advice resolve(Advice.WithCustomMapping var1, TypePool var2, ClassFileLocator var3);

            @HashCodeAndEqualsPlugin.Enhance
            protected static class ForSplitAdvice extends Entry {
               private final String enter;
               private final String exit;

               protected ForSplitAdvice(LatentMatcher<? super MethodDescription> var1, String var2, String var3) {
                  super(var1);
                  this.enter = var2;
                  this.exit = var3;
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
                     String var2 = this.enter;
                     ForSplitAdvice var3 = (ForSplitAdvice)var1;
                     if (!var2.equals(var3.enter)) {
                        return false;
                     } else {
                        return this.exit.equals(var3.exit);
                     }
                  }
               }

               public int hashCode() {
                  return (super.hashCode() * 31 + this.enter.hashCode()) * 31 + this.exit.hashCode();
               }

               protected Advice resolve(Advice.WithCustomMapping var1, TypePool var2, ClassFileLocator var3) {
                  return var1.to(var2.describe(this.enter).resolve(), var2.describe(this.exit).resolve(), var3);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class ForUnifiedAdvice extends Entry {
               protected final String name;

               protected ForUnifiedAdvice(LatentMatcher<? super MethodDescription> var1, String var2) {
                  super(var1);
                  this.name = var2;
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
                     return this.name.equals(((ForUnifiedAdvice)var1).name);
                  }
               }

               public int hashCode() {
                  return super.hashCode() * 31 + this.name.hashCode();
               }

               protected Advice resolve(Advice.WithCustomMapping var1, TypePool var2, ClassFileLocator var3) {
                  return var1.to(var2.describe(this.name).resolve(), var3);
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForBuildPlugin implements Transformer {
         private final Plugin plugin;

         public ForBuildPlugin(Plugin var1) {
            this.plugin = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.plugin.equals(((ForBuildPlugin)var1).plugin);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.plugin.hashCode();
         }

         public DynamicType.Builder<?> transform(DynamicType.Builder<?> var1, TypeDescription var2, @MaybeNull ClassLoader var3, @MaybeNull JavaModule var4, ProtectionDomain var5) {
            return this.plugin.apply(var1, var2, ClassFileLocator.ForClassLoader.of(var3));
         }
      }
   }

   public interface TransformerDecorator {
      ResettableClassFileTransformer decorate(ResettableClassFileTransformer var1);

      @HashCodeAndEqualsPlugin.Enhance
      public static class Compound implements TransformerDecorator {
         private final List<TransformerDecorator> transformerDecorators;

         public Compound(List<? extends TransformerDecorator> var1) {
            this.transformerDecorators = new ArrayList();
            Iterator var2 = var1.iterator();

            while(var2.hasNext()) {
               TransformerDecorator var3 = (TransformerDecorator)var2.next();
               if (var3 instanceof Compound) {
                  this.transformerDecorators.addAll(((Compound)var3).transformerDecorators);
               } else if (!(var3 instanceof NoOp)) {
                  this.transformerDecorators.add(var3);
               }
            }

         }

         public Compound(TransformerDecorator... var1) {
            this(Arrays.asList(var1));
         }

         public ResettableClassFileTransformer decorate(ResettableClassFileTransformer var1) {
            for(Iterator var2 = this.transformerDecorators.iterator(); var2.hasNext(); var1 = ((TransformerDecorator)var2.next()).decorate(var1)) {
            }

            return var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.transformerDecorators.equals(((Compound)var1).transformerDecorators);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.transformerDecorators.hashCode();
         }
      }

      public static enum NoOp implements TransformerDecorator {
         private static final NoOp[] $VALUES;
         INSTANCE;

         static {
            NoOp var0 = new NoOp("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new NoOp[]{var0};
         }

         public ResettableClassFileTransformer decorate(ResettableClassFileTransformer var1) {
            return var1;
         }
      }
   }

   public interface TypeStrategy {
      DynamicType.Builder<?> builder(TypeDescription var1, ByteBuddy var2, ClassFileLocator var3, MethodNameTransformer var4, @MaybeNull ClassLoader var5, @MaybeNull JavaModule var6, @MaybeNull ProtectionDomain var7);

      public static enum Default implements TypeStrategy {
         private static final Default[] $VALUES;
         DECORATE,
         REBASE,
         REDEFINE,
         REDEFINE_FROZEN;

         static {
            Default var2 = new Default("REBASE", 0) {
               public DynamicType.Builder<?> builder(TypeDescription var1, ByteBuddy var2, ClassFileLocator var3, MethodNameTransformer var4, @MaybeNull ClassLoader var5, @MaybeNull JavaModule var6, @MaybeNull ProtectionDomain var7) {
                  return var2.rebase(var1, var3, var4);
               }
            };
            REBASE = var2;
            Default var0 = new Default("REDEFINE", 1) {
               public DynamicType.Builder<?> builder(TypeDescription var1, ByteBuddy var2, ClassFileLocator var3, MethodNameTransformer var4, @MaybeNull ClassLoader var5, @MaybeNull JavaModule var6, @MaybeNull ProtectionDomain var7) {
                  return var2.redefine(var1, var3);
               }
            };
            REDEFINE = var0;
            Default var3 = new Default("REDEFINE_FROZEN", 2) {
               public DynamicType.Builder<?> builder(TypeDescription var1, ByteBuddy var2, ClassFileLocator var3, MethodNameTransformer var4, @MaybeNull ClassLoader var5, @MaybeNull JavaModule var6, @MaybeNull ProtectionDomain var7) {
                  return var2.with(InstrumentedType.Factory.Default.FROZEN).with(VisibilityBridgeStrategy.Default.NEVER).redefine(var1, var3).ignoreAlso((LatentMatcher)LatentMatcher.ForSelfDeclaredMethod.NOT_DECLARED);
               }
            };
            REDEFINE_FROZEN = var3;
            Default var1 = new Default("DECORATE", 3) {
               public DynamicType.Builder<?> builder(TypeDescription var1, ByteBuddy var2, ClassFileLocator var3, MethodNameTransformer var4, @MaybeNull ClassLoader var5, @MaybeNull JavaModule var6, @MaybeNull ProtectionDomain var7) {
                  return var2.decorate(var1, var3);
               }
            };
            DECORATE = var1;
            $VALUES = new Default[]{var2, var0, var3, var1};
         }

         private Default() {
         }

         // $FF: synthetic method
         Default(Object var3) {
            this();
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForBuildEntryPoint implements TypeStrategy {
         private final EntryPoint entryPoint;

         public ForBuildEntryPoint(EntryPoint var1) {
            this.entryPoint = var1;
         }

         public DynamicType.Builder<?> builder(TypeDescription var1, ByteBuddy var2, ClassFileLocator var3, MethodNameTransformer var4, @MaybeNull ClassLoader var5, @MaybeNull JavaModule var6, @MaybeNull ProtectionDomain var7) {
            return this.entryPoint.transform(var1, var2, var3, var4);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.entryPoint.equals(((ForBuildEntryPoint)var1).entryPoint);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.entryPoint.hashCode();
         }
      }
   }
}
