package net.bytebuddy.dynamic;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Arrays;
import java.util.Collections;
import net.bytebuddy.build.AccessControllerPlugin;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.loading.ClassInjector;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.LoadedTypeInitializer;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Removal;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.implementation.bytecode.constant.TextConstant;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.JavaModule;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class NexusAccessor {
   private static final boolean ACCESS_CONTROLLER;
   private static final Dispatcher DISPATCHER;
   @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
   @MaybeNull
   private final ReferenceQueue<? super ClassLoader> referenceQueue;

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

      DISPATCHER = (Dispatcher)doPrivileged(NexusAccessor.Dispatcher.CreationAction.INSTANCE);
   }

   public NexusAccessor() {
      this((ReferenceQueue)null);
   }

   public NexusAccessor(@MaybeNull ReferenceQueue<? super ClassLoader> var1) {
      this.referenceQueue = var1;
   }

   public static void clean(Reference<? extends ClassLoader> var0) {
      DISPATCHER.clean(var0);
   }

   @AccessControllerPlugin.Enhance
   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
   }

   public static boolean isAlive() {
      return DISPATCHER.isAlive();
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         ReferenceQueue var2 = this.referenceQueue;
         ReferenceQueue var3 = ((NexusAccessor)var1).referenceQueue;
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
      ReferenceQueue var3 = this.referenceQueue;
      int var1 = var2;
      if (var3 != null) {
         var1 = var2 + var3.hashCode();
      }

      return var1;
   }

   public void register(String var1, @MaybeNull ClassLoader var2, int var3, LoadedTypeInitializer var4) {
      if (var4.isAlive()) {
         DISPATCHER.register(var1, var2, this.referenceQueue, var3, var4);
      }

   }

   protected interface Dispatcher {
      void clean(Reference<? extends ClassLoader> var1);

      boolean isAlive();

      void register(String var1, @MaybeNull ClassLoader var2, @MaybeNull ReferenceQueue<? super ClassLoader> var3, int var4, LoadedTypeInitializer var5);

      @HashCodeAndEqualsPlugin.Enhance
      public static class Available implements Dispatcher {
         private final Method clean;
         private final Method register;

         protected Available(Method var1, Method var2) {
            this.register = var1;
            this.clean = var2;
         }

         public void clean(Reference<? extends ClassLoader> var1) {
            try {
               this.clean.invoke((Object)null, var1);
            } catch (IllegalAccessException var2) {
               throw new IllegalStateException(var2);
            } catch (InvocationTargetException var3) {
               throw new IllegalStateException(var3.getTargetException());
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
               Method var2 = this.register;
               Available var3 = (Available)var1;
               if (!var2.equals(var3.register)) {
                  return false;
               } else {
                  return this.clean.equals(var3.clean);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.register.hashCode()) * 31 + this.clean.hashCode();
         }

         public boolean isAlive() {
            return true;
         }

         public void register(String var1, @MaybeNull ClassLoader var2, @MaybeNull ReferenceQueue<? super ClassLoader> var3, int var4, LoadedTypeInitializer var5) {
            try {
               this.register.invoke((Object)null, var1, var2, var3, var4, var5);
            } catch (IllegalAccessException var6) {
               throw new IllegalStateException(var6);
            } catch (InvocationTargetException var7) {
               throw new IllegalStateException(var7.getTargetException());
            }
         }
      }

      public static enum CreationAction implements PrivilegedAction<Dispatcher> {
         private static final CreationAction[] $VALUES;
         INSTANCE;

         static {
            CreationAction var0 = new CreationAction("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new CreationAction[]{var0};
         }

         public Dispatcher run() {
            if (Boolean.getBoolean("net.bytebuddy.nexus.disabled")) {
               return new Unavailable("Nexus injection was explicitly disabled");
            } else {
               Class var1;
               Available var11;
               try {
                  ClassInjector.UsingReflection var12 = new ClassInjector.UsingReflection(ClassLoader.getSystemClassLoader(), ClassLoadingStrategy.NO_PROTECTION_DOMAIN);
                  var1 = (Class)var12.inject(Collections.singletonMap(TypeDescription.ForLoadedType.of(Nexus.class), ClassFileLocator.ForClassLoader.read(Nexus.class))).get(TypeDescription.ForLoadedType.of(Nexus.class));
                  var11 = new Available(var1.getMethod("register", String.class, ClassLoader.class, ReferenceQueue.class, Integer.TYPE, Object.class), var1.getMethod("clean", Reference.class));
                  return var11;
               } catch (Exception var9) {
                  try {
                     var1 = ClassLoader.getSystemClassLoader().loadClass(Nexus.class.getName());
                  } catch (Exception var5) {
                     return new Unavailable(var9.toString());
                  }

                  Exception var10000;
                  label46: {
                     JavaModule var2;
                     JavaModule var4;
                     boolean var10001;
                     try {
                        var2 = JavaModule.ofType(NexusAccessor.class);
                        var4 = JavaModule.ofType(var1);
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label46;
                     }

                     if (var2 != null) {
                        try {
                           if (!var2.canRead(var4)) {
                              Class var3 = Class.forName("java.lang.Module");
                              var3.getMethod("addReads", var3).invoke(var2.unwrap(), var4.unwrap());
                           }
                        } catch (Exception var7) {
                           var10000 = var7;
                           var10001 = false;
                           break label46;
                        }
                     }

                     try {
                        var11 = new Available(var1.getMethod("register", String.class, ClassLoader.class, ReferenceQueue.class, Integer.TYPE, Object.class), var1.getMethod("clean", Reference.class));
                        return var11;
                     } catch (Exception var6) {
                        var10000 = var6;
                        var10001 = false;
                     }
                  }

                  Exception var10 = var10000;
                  return new Unavailable(var10.toString());
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Unavailable implements Dispatcher {
         private final String message;

         protected Unavailable(String var1) {
            this.message = var1;
         }

         public void clean(Reference<? extends ClassLoader> var1) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Could not initialize Nexus accessor: ");
            var2.append(this.message);
            throw new UnsupportedOperationException(var2.toString());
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

         public boolean isAlive() {
            return false;
         }

         public void register(String var1, @MaybeNull ClassLoader var2, @MaybeNull ReferenceQueue<? super ClassLoader> var3, int var4, LoadedTypeInitializer var5) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Could not initialize Nexus accessor: ");
            var6.append(this.message);
            throw new UnsupportedOperationException(var6.toString());
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class InitializationAppender implements ByteCodeAppender {
      private final int identification;

      public InitializationAppender(int var1) {
         this.identification = var1;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         ByteCodeAppender.Simple var4;
         StackManipulation.Compound var5;
         TextConstant var7;
         TextConstant var9;
         StackManipulation var10;
         MethodInvocation.WithImplicitInvocationTargetType var12;
         StackManipulation.Compound var13;
         ArrayFactory var16;
         StackManipulation var17;
         NoSuchMethodException var20;
         MethodInvocation.WithImplicitInvocationTargetType var22;
         MethodInvocation.WithImplicitInvocationTargetType var23;
         NullConstant var24;
         try {
            var4 = new ByteCodeAppender.Simple;
            var5 = new StackManipulation.Compound;
            MethodDescription.ForLoadedMethod var6 = new MethodDescription.ForLoadedMethod(ClassLoader.class.getMethod("getSystemClassLoader"));
            var22 = MethodInvocation.invoke((MethodDescription.InDefinedShape)var6);
            var7 = new TextConstant(Nexus.class.getName());
            MethodDescription.ForLoadedMethod var8 = new MethodDescription.ForLoadedMethod(ClassLoader.class.getMethod("loadClass", String.class));
            var23 = MethodInvocation.invoke((MethodDescription.InDefinedShape)var8);
            var9 = new TextConstant("initialize");
            var10 = ArrayFactory.forType(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Class.class)).withValues(Arrays.asList(ClassConstant.of(TypeDescription.ForLoadedType.of(Class.class)), ClassConstant.of(TypeDescription.ForLoadedType.of(Integer.TYPE))));
            MethodDescription.ForLoadedMethod var11 = new MethodDescription.ForLoadedMethod(Class.class.getMethod("getMethod", String.class, Class[].class));
            var12 = MethodInvocation.invoke((MethodDescription.InDefinedShape)var11);
            var24 = NullConstant.INSTANCE;
            var16 = ArrayFactory.forType(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class));
            var17 = ClassConstant.of(var3.getDeclaringType().asErasure());
            var13 = new StackManipulation.Compound;
         } catch (NoSuchMethodException var19) {
            var20 = var19;
            throw new IllegalStateException("Cannot locate method", var20);
         }

         try {
            StackManipulation var15 = IntegerConstant.forValue(this.identification);
            MethodDescription.ForLoadedMethod var14 = new MethodDescription.ForLoadedMethod(Integer.class.getMethod("valueOf", Integer.TYPE));
            var13.<init>(var15, MethodInvocation.invoke((MethodDescription.InDefinedShape)var14));
            StackManipulation var26 = var16.withValues(Arrays.asList(var17, var13));
            MethodDescription.ForLoadedMethod var25 = new MethodDescription.ForLoadedMethod(Method.class.getMethod("invoke", Object.class, Object[].class));
            var5.<init>(var22, var7, var23, var9, var10, var12, var24, var26, MethodInvocation.invoke((MethodDescription.InDefinedShape)var25), Removal.SINGLE);
            var4.<init>(var5);
            ByteCodeAppender.Size var21 = var4.apply(var1, var2, var3);
            return var21;
         } catch (NoSuchMethodException var18) {
            var20 = var18;
            throw new IllegalStateException("Cannot locate method", var20);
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
            return this.identification == ((InitializationAppender)var1).identification;
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.identification;
      }
   }
}
