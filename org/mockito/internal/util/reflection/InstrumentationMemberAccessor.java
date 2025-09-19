package org.mockito.internal.util.reflection;

import java.lang.instrument.Instrumentation;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.agent.ByteBuddyAgent;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.implementation.MethodCall;
import net.bytebuddy.matcher.ElementMatchers;
import org.mockito.exceptions.base.MockitoInitializationException;
import org.mockito.internal.util.StringUtil;
import org.mockito.plugins.MemberAccessor;

class InstrumentationMemberAccessor implements MemberAccessor {
   private static final Dispatcher DISPATCHER;
   private static final Throwable INITIALIZATION_ERROR;
   private static final Instrumentation INSTRUMENTATION;
   private static final Map<Class<?>, Class<?>> WRAPPERS;
   private final MethodHandle getModule;
   private final MethodHandle isOpen;
   private final MethodHandle privateLookupIn;
   private final MethodHandle redefineModule;

   static {
      HashMap var0 = new HashMap();
      WRAPPERS = var0;
      var0.put(Boolean.TYPE, Boolean.class);
      var0.put(Byte.TYPE, Byte.class);
      var0.put(Short.TYPE, Short.class);
      var0.put(Character.TYPE, Character.class);
      var0.put(Integer.TYPE, Integer.class);
      var0.put(Long.TYPE, Long.class);
      var0.put(Float.TYPE, Float.class);
      var0.put(Double.TYPE, Double.class);
      Object var1 = null;

      Instrumentation var2;
      Dispatcher var7;
      try {
         var2 = ByteBuddyAgent.install();
         ByteBuddy var6 = new ByteBuddy();
         var7 = (Dispatcher)var6.subclass(Dispatcher.class).method(ElementMatchers.named("getLookup")).intercept(MethodCall.invoke(MethodHandles.class.getMethod("lookup"))).method(ElementMatchers.named("getModule")).intercept(MethodCall.invoke(Class.class.getMethod("getModule")).onMethodCall(MethodCall.invoke(Object.class.getMethod("getClass")))).method(ElementMatchers.named("setAccessible")).intercept(MethodCall.invoke(AccessibleObject.class.getMethod("setAccessible", Boolean.TYPE)).onArgument(0).withArgument(1)).method(ElementMatchers.named("invokeWithArguments")).intercept(MethodCall.invoke(MethodHandle.class.getMethod("invokeWithArguments", Object[].class)).onArgument(0).withArgument(1)).make().load(InstrumentationMemberAccessor.class.getClassLoader(), ClassLoadingStrategy.Default.WRAPPER).getLoaded().getConstructor().newInstance();
      } finally {
         ;
      }

      Object var3 = null;
      INSTRUMENTATION = var2;
      DISPATCHER = var7;
      INITIALIZATION_ERROR = (Throwable)var3;
   }

   InstrumentationMemberAccessor() {
      Throwable var1 = INITIALIZATION_ERROR;
      if (var1 == null) {
         try {
            Class var4 = Class.forName("java.lang.Module");
            this.getModule = MethodHandles.publicLookup().findVirtual(Class.class, "getModule", MethodType.methodType(var4));
            this.isOpen = MethodHandles.publicLookup().findVirtual(var4, "isOpen", MethodType.methodType(Boolean.TYPE, String.class));
            this.redefineModule = MethodHandles.publicLookup().findVirtual(Instrumentation.class, "redefineModule", MethodType.methodType(Void.TYPE, var4, Set.class, Map.class, Map.class, Set.class, Map.class));
            this.privateLookupIn = MethodHandles.publicLookup().findStatic(MethodHandles.class, "privateLookupIn", MethodType.methodType(MethodHandles.Lookup.class, Class.class, MethodHandles.Lookup.class));
         } catch (Throwable var3) {
            throw new MockitoInitializationException("Could not resolve instrumentation invoker", var3);
         }
      } else {
         throw new MockitoInitializationException(StringUtil.join("Could not initialize the Mockito instrumentation member accessor", "", "This is unexpected on JVMs from Java 9 or later - possibly, the instrumentation API could not be resolved"), var1);
      }
   }

   private static void assureArguments(AccessibleObject var0, Object var1, Class<?> var2, Object[] var3, Class<?>[] var4) {
      StringBuilder var9;
      if (var1 != null && !var2.isAssignableFrom(var1.getClass())) {
         var9 = new StringBuilder();
         var9.append("Cannot access ");
         var9.append(var0);
         var9.append(" on ");
         var9.append(var1);
         throw new IllegalArgumentException(var9.toString());
      } else {
         int var5 = 0;
         Object[] var7 = var3;
         if (var3 == null) {
            var7 = new Object[0];
         }

         if (var4.length == var7.length) {
            for(; var5 < var7.length; ++var5) {
               if (var7[var5] == null) {
                  if (var4[var5].isPrimitive()) {
                     String var10 = var4[var5].getTypeName();
                     var9 = new StringBuilder();
                     var9.append("Cannot assign null to primitive type ");
                     var9.append(var10);
                     var9.append(" for ");
                     var9.append(var5);
                     var9.append(" parameter of ");
                     var9.append(var0);
                     throw new IllegalArgumentException(var9.toString());
                  }
               } else {
                  var2 = (Class)WRAPPERS.getOrDefault(var4[var5], var4[var5]);
                  if (!var2.isAssignableFrom(var7[var5].getClass())) {
                     Class var11 = var7[var5].getClass();
                     StringBuilder var12 = new StringBuilder();
                     var12.append("Cannot assign value of type ");
                     var12.append(var11);
                     var12.append(" to ");
                     var12.append(var2);
                     var12.append(" for ");
                     var12.append(var5);
                     var12.append(" parameter of ");
                     var12.append(var0);
                     throw new IllegalArgumentException(var12.toString());
                  }
               }
            }

         } else {
            int var6 = var4.length;
            var5 = var7.length;
            StringBuilder var8 = new StringBuilder();
            var8.append("Incorrect number of arguments for ");
            var8.append(var0);
            var8.append(": expected ");
            var8.append(var6);
            var8.append(" but recevied ");
            var8.append(var5);
            throw new IllegalArgumentException(var8.toString());
         }
      }
   }

   private void assureOpen(Object var1, String var2) throws Throwable {
      Dispatcher var3 = DISPATCHER;
      if (!(Boolean)var3.invokeWithArguments(this.isOpen, var1, var2)) {
         var3.invokeWithArguments(this.redefineModule.bindTo(INSTRUMENTATION), var1, Collections.emptySet(), Collections.emptyMap(), Collections.singletonMap(var2, Collections.singleton(var3.getModule())), Collections.emptySet(), Collections.emptyMap());
      }

   }

   // $FF: synthetic method
   static Object lambda$newInstance$0(MethodHandle var0, Object[] var1, AtomicBoolean var2) throws InstantiationException, InvocationTargetException, IllegalAccessException {
      try {
         Object var5 = DISPATCHER.invokeWithArguments(var0.asFixedArity(), var1);
         return var5;
      } catch (Throwable var4) {
         var2.set(true);
         return var4;
      }
   }

   public Object get(Field var1, Object var2) {
      Object var3;
      if (Modifier.isStatic(var1.getModifiers())) {
         var3 = null;
      } else {
         var3 = var2;
      }

      assureArguments(var1, var3, var1.getDeclaringClass(), new Object[0], new Class[0]);

      Throwable var10000;
      label145: {
         MethodHandle var4;
         Dispatcher var5;
         boolean var10001;
         try {
            var5 = DISPATCHER;
            this.assureOpen(var5.invokeWithArguments(this.getModule.bindTo(var1.getDeclaringClass())), var1.getDeclaringClass().getPackage().getName());
            var4 = ((MethodHandles.Lookup)var5.invokeWithArguments(this.privateLookupIn, var1.getDeclaringClass(), var5.getLookup())).unreflectGetter(var1);
         } catch (Throwable var17) {
            var10000 = var17;
            var10001 = false;
            break label145;
         }

         MethodHandle var18 = var4;

         try {
            if (!Modifier.isStatic(var1.getModifiers())) {
               var18 = var4.bindTo(var2);
            }
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label145;
         }

         label134:
         try {
            var3 = var5.invokeWithArguments(var18);
            return var3;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label134;
         }
      }

      Throwable var20 = var10000;
      StringBuilder var19 = new StringBuilder();
      var19.append("Could not read ");
      var19.append(var1);
      var19.append(" on ");
      var19.append(var2);
      throw new IllegalStateException(var19.toString(), var20);
   }

   public Object invoke(Method param1, Object param2, Object... param3) throws InvocationTargetException {
      // $FF: Couldn't be decompiled
   }

   public Object newInstance(Constructor<?> var1, MemberAccessor.OnConstruction var2, Object... var3) throws InstantiationException, InvocationTargetException {
      if (!Modifier.isAbstract(var1.getDeclaringClass().getModifiers())) {
         assureArguments(var1, (Object)null, (Class)null, var3, var1.getParameterTypes());

         InvocationTargetException var12;
         try {
            try {
               Dispatcher var16 = DISPATCHER;
               this.assureOpen(var16.invokeWithArguments(this.getModule.bindTo(var1.getDeclaringClass())), var1.getDeclaringClass().getPackage().getName());
               MethodHandle var5 = ((MethodHandles.Lookup)var16.invokeWithArguments(this.privateLookupIn, var1.getDeclaringClass(), var16.getLookup())).unreflectConstructor(var1);
               AtomicBoolean var17 = new AtomicBoolean();
               InstrumentationMemberAccessor$$ExternalSyntheticLambda0 var6 = new InstrumentationMemberAccessor$$ExternalSyntheticLambda0(var5, var3, var17);
               Object var14 = var2.invoke(var6);
               if (!var17.get()) {
                  return var14;
               }

               InvocationTargetException var18 = new InvocationTargetException((Throwable)var14);
               throw var18;
            } catch (InvocationTargetException var9) {
               var12 = var9;
            }
         } catch (Throwable var10) {
            String var15 = Arrays.toString(var3);
            StringBuilder var4 = new StringBuilder();
            var4.append("Could not construct ");
            var4.append(var1);
            var4.append(" with arguments ");
            var4.append(var15);
            throw new IllegalStateException(var4.toString(), var10);
         }

         throw var12;
      } else {
         String var13 = var1.getDeclaringClass().getTypeName();
         StringBuilder var11 = new StringBuilder();
         var11.append("Cannot instantiate abstract ");
         var11.append(var13);
         throw new InstantiationException(var11.toString());
      }
   }

   public Object newInstance(Constructor<?> var1, Object... var2) throws InstantiationException, InvocationTargetException {
      return this.newInstance(var1, InstrumentationMemberAccessor$$ExternalSyntheticLambda1.INSTANCE, var2);
   }

   public void set(Field var1, Object var2, Object var3) throws IllegalAccessException {
      Object var6;
      if (Modifier.isStatic(var1.getModifiers())) {
         var6 = null;
      } else {
         var6 = var2;
      }

      Class var7 = var1.getDeclaringClass();
      boolean var4 = true;
      Class var8 = var1.getType();
      assureArguments(var1, var6, var7, new Object[]{var3}, new Class[]{var8});

      StringBuilder var101;
      label877: {
         Throwable var10000;
         label883: {
            boolean var5;
            Dispatcher var104;
            boolean var10001;
            try {
               var104 = DISPATCHER;
               this.assureOpen(var104.invokeWithArguments(this.getModule.bindTo(var1.getDeclaringClass())), var1.getDeclaringClass().getPackage().getName());
               var5 = Modifier.isFinal(var1.getModifiers());
            } catch (Throwable var99) {
               var10000 = var99;
               var10001 = false;
               break label883;
            }

            if (var5) {
               boolean var81 = false;

               try {
                  var81 = true;
                  var104.setAccessible(var1, true);
                  var81 = false;
               } finally {
                  if (var81) {
                     try {
                        var101 = new StringBuilder();
                        var101.append("Could not make final field ");
                        var101.append(var1);
                        var101.append(" accessible");
                        var3 = new IllegalAccessException(var101.toString());
                        throw var3;
                     } finally {
                        break label877;
                     }
                  }
               }

            } else {
               var4 = false;
            }

            label885: {
               label886: {
                  MethodHandle var102;
                  try {
                     var102 = ((MethodHandles.Lookup)var104.invokeWithArguments(this.privateLookupIn, var1.getDeclaringClass(), var104.getLookup())).unreflectSetter(var1);
                  } catch (Throwable var98) {
                     var10000 = var98;
                     var10001 = false;
                     break label886;
                  }

                  MethodHandle var103 = var102;

                  try {
                     if (!Modifier.isStatic(var1.getModifiers())) {
                        var103 = var102.bindTo(var2);
                     }
                  } catch (Throwable var97) {
                     var10000 = var97;
                     var10001 = false;
                     break label886;
                  }

                  label863:
                  try {
                     var104.invokeWithArguments(var103, var3);
                     break label885;
                  } catch (Throwable var96) {
                     var10000 = var96;
                     var10001 = false;
                     break label863;
                  }
               }

               Throwable var100 = var10000;
               if (var4) {
                  try {
                     DISPATCHER.setAccessible(var1, false);
                  } catch (Throwable var95) {
                     var10000 = var95;
                     var10001 = false;
                     break label883;
                  }
               }

               try {
                  throw var100;
               } catch (Throwable var91) {
                  var10000 = var91;
                  var10001 = false;
                  break label883;
               }
            }

            if (!var4) {
               return;
            }

            label850:
            try {
               var104.setAccessible(var1, false);
               return;
            } catch (Throwable var93) {
               var10000 = var93;
               var10001 = false;
               break label850;
            }
         }

         var3 = var10000;
         var4 = false;
      }

      if (var4) {
         throw (IllegalAccessException)var3;
      } else {
         var101 = new StringBuilder();
         var101.append("Could not read ");
         var101.append(var1);
         var101.append(" on ");
         var101.append(var2);
         throw new IllegalStateException(var101.toString(), (Throwable)var3);
      }
   }

   public interface Dispatcher {
      MethodHandles.Lookup getLookup();

      Object getModule();

      Object invokeWithArguments(MethodHandle var1, Object... var2) throws Throwable;

      void setAccessible(AccessibleObject var1, boolean var2);
   }
}
