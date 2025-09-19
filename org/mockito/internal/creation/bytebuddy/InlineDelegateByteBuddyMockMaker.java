package org.mockito.internal.creation.bytebuddy;

import java.lang.instrument.Instrumentation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import org.mockito.MockedConstruction;
import org.mockito.creation.instance.InstantiationException;
import org.mockito.creation.instance.Instantiator;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.exceptions.base.MockitoInitializationException;
import org.mockito.exceptions.misusing.MockitoConfigurationException;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.creation.instance.ConstructorInstantiator;
import org.mockito.internal.util.Platform;
import org.mockito.internal.util.StringUtil;
import org.mockito.internal.util.concurrent.DetachedThreadLocal;
import org.mockito.internal.util.concurrent.WeakConcurrentMap;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;
import org.mockito.plugins.InlineMockMaker;
import org.mockito.plugins.MemberAccessor;
import org.mockito.plugins.MockMaker;

class InlineDelegateByteBuddyMockMaker implements ClassCreatingMockMaker, InlineMockMaker, Instantiator {
   private static final Throwable INITIALIZATION_ERROR;
   private static final Instrumentation INSTRUMENTATION;
   private final BytecodeGenerator bytecodeGenerator;
   private final ThreadLocal<Object> currentSpied;
   private final DetachedThreadLocal<Map<Class<?>, BiConsumer<Object, MockedConstruction.Context>>> mockedConstruction;
   private final DetachedThreadLocal<Map<Class<?>, MockMethodInterceptor>> mockedStatics;
   private final ThreadLocal<Boolean> mockitoConstruction;
   private final WeakConcurrentMap<Object, MockMethodInterceptor> mocks;

   static {
      // $FF: Couldn't be decompiled
   }

   InlineDelegateByteBuddyMockMaker() {
      WeakConcurrentMap var1 = new WeakConcurrentMap(false);
      this.mocks = var1;
      DetachedThreadLocal var2 = new DetachedThreadLocal(DetachedThreadLocal.Cleaner.MANUAL);
      this.mockedStatics = var2;
      this.mockedConstruction = new DetachedThreadLocal(DetachedThreadLocal.Cleaner.MANUAL);
      this.mockitoConstruction = ThreadLocal.withInitial(InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda1.INSTANCE);
      this.currentSpied = new ThreadLocal();
      Throwable var3 = INITIALIZATION_ERROR;
      if (var3 == null) {
         ThreadLocal var5 = new ThreadLocal();
         ThreadLocal var4 = ThreadLocal.withInitial(InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda2.INSTANCE);
         InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda0 var19 = new InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda0(this, var4, var5, StackWalkerChecker.orFallback());
         InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda3 var20 = new InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda3(this, var4, var5);
         this.bytecodeGenerator = new TypeCachingBytecodeGenerator(new InlineBytecodeGenerator(INSTRUMENTATION, var1, var2, var19, var20), true);
      } else {
         String var18;
         if (!System.getProperty("java.specification.vendor", "").toLowerCase().contains("android")) {
            label194: {
               boolean var10001;
               label214: {
                  try {
                     if (var3 instanceof NoClassDefFoundError && var3.getMessage() != null && var3.getMessage().startsWith("net/bytebuddy/agent/")) {
                        break label214;
                     }
                  } catch (Throwable var17) {
                     var10001 = false;
                     break label194;
                  }

                  label215: {
                     try {
                        if (Class.forName("javax.tools.ToolProvider").getMethod("getSystemJavaCompiler").invoke((Object)null) == null) {
                           break label215;
                        }
                     } catch (Throwable var16) {
                        var10001 = false;
                        break label194;
                     }

                     var18 = "It appears as if your JDK does not supply a working agent attachment mechanism.";
                     throw new MockitoInitializationException(StringUtil.join("Could not initialize inline Byte Buddy mock maker.", "", var18, Platform.describe()), INITIALIZATION_ERROR);
                  }

                  var18 = "It appears as if you are running on a JRE. Either install a JDK or add JNA to the class path.";
                  throw new MockitoInitializationException(StringUtil.join("Could not initialize inline Byte Buddy mock maker.", "", var18, Platform.describe()), INITIALIZATION_ERROR);
               }

               label176:
               try {
                  var18 = StringUtil.join("It seems like you are running Mockito with an incomplete or inconsistent class path. Byte Buddy Agent could not be loaded.", "", "Byte Buddy Agent is available on Maven Central as 'net.bytebuddy:byte-buddy-agent' with the module name 'net.bytebuddy.agent'.", "Normally, your IDE or build tool (such as Maven or Gradle) should take care of your class path completion but ");
                  throw new MockitoInitializationException(StringUtil.join("Could not initialize inline Byte Buddy mock maker.", "", var18, Platform.describe()), INITIALIZATION_ERROR);
               } catch (Throwable var15) {
                  var10001 = false;
                  break label176;
               }
            }

            var18 = "It appears as if you are running an incomplete JVM installation that might not support all tooling APIs";
         } else {
            var18 = "It appears as if you are trying to run this mock maker on Android which does not support the instrumentation API.";
         }

         throw new MockitoInitializationException(StringUtil.join("Could not initialize inline Byte Buddy mock maker.", "", var18, Platform.describe()), INITIALIZATION_ERROR);
      }
   }

   private <T> T doCreateMock(MockCreationSettings<T> var1, MockHandler var2, boolean var3) {
      Class var5 = this.createMockType(var1);

      InstantiationException var10000;
      label66: {
         Object var15;
         boolean var10001;
         label61: {
            label67: {
               ConstructorInstantiator var4;
               label59: {
                  label58: {
                     try {
                        if (!var1.isUsingConstructor()) {
                           break label67;
                        }

                        var4 = new ConstructorInstantiator;
                        if (var1.getOuterClassInstance() != null) {
                           break label58;
                        }
                     } catch (InstantiationException var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label66;
                     }

                     var3 = false;
                     break label59;
                  }

                  var3 = true;
               }

               try {
                  var4.<init>(var3, var1.getConstructorArgs());
                  var15 = var4.newInstance(var5);
                  break label61;
               } catch (InstantiationException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label66;
               }
            }

            try {
               var15 = this.newInstance(var5);
            } catch (InstantiationException var11) {
               if (var3) {
                  return null;
               }

               try {
                  var15 = Plugins.getInstantiatorProvider().getInstantiator(var1).newInstance(var5);
               } catch (InstantiationException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label66;
               }
            }
         }

         try {
            MockMethodInterceptor var6 = new MockMethodInterceptor(var2, var1);
            this.mocks.put(var15, var6);
            if (var15 instanceof MockAccess) {
               ((MockAccess)var15).setMockitoInterceptor(var6);
            }
         } catch (InstantiationException var8) {
            var10000 = var8;
            var10001 = false;
            break label66;
         }

         try {
            this.mocks.expungeStaleEntries();
            return var15;
         } catch (InstantiationException var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      InstantiationException var13 = var10000;
      String var14 = var5.getSimpleName();
      StringBuilder var16 = new StringBuilder();
      var16.append("Unable to create mock instance of type '");
      var16.append(var14);
      var16.append("'");
      throw new MockitoException(var16.toString(), var13);
   }

   // $FF: synthetic method
   static Boolean lambda$new$0() {
      return false;
   }

   // $FF: synthetic method
   static Boolean lambda$new$1() {
      return false;
   }

   private Object makeStandardArgument(Class<?> var1) {
      if (var1 == Boolean.TYPE) {
         return false;
      } else if (var1 == Byte.TYPE) {
         return 0;
      } else if (var1 == Short.TYPE) {
         return Short.valueOf((short)0);
      } else if (var1 == Character.TYPE) {
         return '\u0000';
      } else if (var1 == Integer.TYPE) {
         return 0;
      } else if (var1 == Long.TYPE) {
         return 0L;
      } else if (var1 == Float.TYPE) {
         return 0.0F;
      } else {
         return var1 == Double.TYPE ? 0.0 : null;
      }
   }

   private <T> RuntimeException prettifyFailure(MockCreationSettings<T> var1, Exception var2) {
      StringBuilder var3;
      if (!var1.getTypeToMock().isArray()) {
         StringBuilder var7;
         String var8;
         Class var9;
         if (!Modifier.isFinal(var1.getTypeToMock().getModifiers())) {
            if (Modifier.isPrivate(var1.getTypeToMock().getModifiers())) {
               var9 = var1.getTypeToMock();
               var7 = new StringBuilder();
               var7.append("Mockito cannot mock this class: ");
               var7.append(var9);
               var7.append(".");
               throw new MockitoException(StringUtil.join(var7.toString(), "Most likely it is a private class that is not visible by Mockito", "", "You are seeing this disclaimer because Mockito is configured to create inlined mocks.", "You can learn about inline mocks and their limitations under item #39 of the Mockito class javadoc.", ""), var2);
            } else {
               var9 = var1.getTypeToMock();
               var7 = new StringBuilder();
               var7.append("Mockito cannot mock this class: ");
               var7.append(var9);
               var7.append(".");
               String var4 = var7.toString();
               String var5 = Platform.warnForVM("IBM J9 VM", "Early IBM virtual machine are known to have issues with Mockito, please upgrade to an up-to-date version.\n", "Hotspot", "");
               var8 = Platform.describe();
               var3 = new StringBuilder();
               var3.append("Underlying exception : ");
               var3.append(var2);
               throw new MockitoException(StringUtil.join(var4, "", "If you're not sure why you're getting this error, please open an issue on GitHub.", "", var5, var8, "", "You are seeing this disclaimer because Mockito is configured to create inlined mocks.", "You can learn about inline mocks and their limitations under item #39 of the Mockito class javadoc.", "", var3.toString()), var2);
            }
         } else {
            var9 = var1.getTypeToMock();
            var7 = new StringBuilder();
            var7.append("Mockito cannot mock this class: ");
            var7.append(var9);
            var7.append(".");
            var8 = var7.toString();
            var3 = new StringBuilder();
            var3.append("Underlying exception : ");
            var3.append(var2);
            throw new MockitoException(StringUtil.join(var8, "Can not mock final classes with the following settings :", " - explicit serialization (e.g. withSettings().serializable())", " - extra interfaces (e.g. withSettings().extraInterfaces(...))", "", "You are seeing this disclaimer because Mockito is configured to create inlined mocks.", "You can learn about inline mocks and their limitations under item #39 of the Mockito class javadoc.", "", var3.toString()), var2);
         }
      } else {
         Class var6 = var1.getTypeToMock();
         var3 = new StringBuilder();
         var3.append("Arrays cannot be mocked: ");
         var3.append(var6);
         var3.append(".");
         throw new MockitoException(StringUtil.join(var3.toString(), ""), var2);
      }
   }

   public void clearAllCaches() {
      this.clearAllMocks();
      this.bytecodeGenerator.clearAllCaches();
   }

   public void clearAllMocks() {
      this.mockedStatics.getBackingMap().clear();
      this.mocks.clear();
   }

   public void clearMock(Object var1) {
      if (var1 instanceof Class) {
         Iterator var2 = this.mockedStatics.getBackingMap().target.values().iterator();

         while(var2.hasNext()) {
            ((Map)var2.next()).remove(var1);
         }
      } else {
         this.mocks.remove(var1);
      }

   }

   public <T> MockMaker.ConstructionMockControl<T> createConstructionMock(Class<T> var1, Function<MockedConstruction.Context, MockCreationSettings<T>> var2, Function<MockedConstruction.Context, MockHandler<T>> var3, MockedConstruction.MockInitializer<T> var4) {
      if (var1 != Object.class) {
         if (!var1.isPrimitive() && !Modifier.isAbstract(var1.getModifiers())) {
            this.bytecodeGenerator.mockClassConstruction(var1);
            Map var6 = (Map)this.mockedConstruction.get();
            Object var5 = var6;
            if (var6 == null) {
               var5 = new WeakHashMap();
               this.mockedConstruction.set(var5);
            }

            this.mockedConstruction.getBackingMap().expungeStaleEntries();
            return new InlineConstructionMockControl(this, var1, var2, var3, var4, (Map)var5, (InlineDelegateByteBuddyMockMaker$InlineConstructionMockControl-IA)null);
         } else {
            String var8 = var1.getName();
            StringBuilder var7 = new StringBuilder();
            var7.append("It is not possible to construct primitive types or abstract types: ");
            var7.append(var8);
            throw new MockitoException(var7.toString());
         }
      } else {
         throw new MockitoException("It is not possible to mock construction of the Object class to avoid inference with default object constructor chains");
      }
   }

   public <T> T createMock(MockCreationSettings<T> var1, MockHandler var2) {
      return this.doCreateMock(var1, var2, false);
   }

   public <T> Class<? extends T> createMockType(MockCreationSettings<T> var1) {
      try {
         Class var2 = this.bytecodeGenerator.mockClass(MockFeatures.withMockFeatures(var1.getTypeToMock(), var1.getExtraInterfaces(), var1.getSerializableMode(), var1.isStripAnnotations(), var1.getDefaultAnswer()));
         return var2;
      } catch (Exception var3) {
         throw this.prettifyFailure(var1, var3);
      }
   }

   public <T> Optional<T> createSpy(MockCreationSettings<T> var1, MockHandler var2, T var3) {
      if (var3 != null) {
         this.currentSpied.set(var3);

         Optional var6;
         try {
            var6 = Optional.ofNullable(this.doCreateMock(var1, var2, true));
         } finally {
            this.currentSpied.remove();
         }

         return var6;
      } else {
         throw new MockitoConfigurationException("Spy instance must not be null");
      }
   }

   public <T> MockMaker.StaticMockControl<T> createStaticMock(Class<T> var1, MockCreationSettings<T> var2, MockHandler var3) {
      if (var1 != ConcurrentHashMap.class) {
         if (var1 != Thread.class && var1 != System.class && var1 != Arrays.class && !ClassLoader.class.isAssignableFrom(var1)) {
            this.bytecodeGenerator.mockClassStatic(var1);
            Map var5 = (Map)this.mockedStatics.get();
            Object var4 = var5;
            if (var5 == null) {
               var4 = new WeakHashMap();
               this.mockedStatics.set(var4);
            }

            this.mockedStatics.getBackingMap().expungeStaleEntries();
            return new InlineStaticMockControl(var1, (Map)var4, var2, var3, (InlineDelegateByteBuddyMockMaker$InlineStaticMockControl-IA)null);
         } else {
            String var6 = var1.getName();
            StringBuilder var7 = new StringBuilder();
            var7.append("It is not possible to mock static methods of ");
            var7.append(var6);
            var7.append(" to avoid interfering with class loading what leads to infinite loops");
            throw new MockitoException(var7.toString());
         }
      } else {
         throw new MockitoException("It is not possible to mock static methods of ConcurrentHashMap to avoid infinitive loops within Mockito's implementation of static mock handling");
      }
   }

   public MockHandler getHandler(Object var1) {
      MockMethodInterceptor var3;
      if (var1 instanceof Class) {
         Map var2 = (Map)this.mockedStatics.get();
         if (var2 != null) {
            var3 = (MockMethodInterceptor)var2.get(var1);
         } else {
            var3 = null;
         }
      } else {
         var3 = (MockMethodInterceptor)this.mocks.get(var1);
      }

      return var3 == null ? null : var3.handler;
   }

   public MockMaker.TypeMockability isTypeMockable(Class<?> var1) {
      return new MockMaker.TypeMockability(this, var1) {
         final InlineDelegateByteBuddyMockMaker this$0;
         final Class val$type;

         {
            this.this$0 = var1;
            this.val$type = var2;
         }

         public boolean mockable() {
            boolean var1;
            if (InlineDelegateByteBuddyMockMaker.INSTRUMENTATION.isModifiableClass(this.val$type) && !InlineBytecodeGenerator.EXCLUDES.contains(this.val$type)) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public String nonMockableReason() {
            if (this.mockable()) {
               return "";
            } else if (this.val$type.isPrimitive()) {
               return "primitive type";
            } else {
               return InlineBytecodeGenerator.EXCLUDES.contains(this.val$type) ? "Cannot mock wrapper types, String.class or Class.class" : "VM does not support modification of given type";
            }
         }
      };
   }

   // $FF: synthetic method
   public boolean lambda$new$2$org_mockito_internal_creation_bytebuddy_InlineDelegateByteBuddyMockMaker/* $FF was: lambda$new$2$org-mockito-internal-creation-bytebuddy-InlineDelegateByteBuddyMockMaker*/(ThreadLocal var1, ThreadLocal var2, Predicate var3, Class var4) {
      if ((Boolean)var1.get()) {
         return false;
      } else if (!(Boolean)this.mockitoConstruction.get() && var2.get() == null) {
         Map var5 = (Map)this.mockedConstruction.get();
         if (var5 != null && var5.containsKey(var4)) {
            if (var3.test(var4)) {
               return false;
            } else {
               var2.set(var4);
               return true;
            }
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   // $FF: synthetic method
   public Object lambda$new$3$org_mockito_internal_creation_bytebuddy_InlineDelegateByteBuddyMockMaker/* $FF was: lambda$new$3$org-mockito-internal-creation-bytebuddy-InlineDelegateByteBuddyMockMaker*/(ThreadLocal var1, ThreadLocal var2, Class var3, Object var4, Object[] var5, String[] var6) {
      boolean var7 = (Boolean)this.mockitoConstruction.get();
      Boolean var10 = true;
      Boolean var9 = false;
      Object var8 = null;
      Throwable var10000;
      boolean var10001;
      Throwable var54;
      if (var7) {
         Object var56 = this.currentSpied.get();
         if (var56 == null) {
            return null;
         } else if (var3.isInstance(var56)) {
            return var56;
         } else {
            var1.set(var10);

            label524: {
               String var60;
               MockitoException var61;
               try {
                  var61 = new MockitoException;
                  String var58 = var3.getName();
                  String var62 = var4.getClass().getName();
                  StringBuilder var59 = new StringBuilder();
                  var59.append("Unexpected spy for ");
                  var59.append(var58);
                  var59.append(" on instance of ");
                  var59.append(var62);
                  var60 = var59.toString();
               } catch (Throwable var49) {
                  var10000 = var49;
                  var10001 = false;
                  break label524;
               }

               var54 = (Throwable)var8;

               try {
                  if (var4 instanceof Throwable) {
                     var54 = (Throwable)var4;
                  }
               } catch (Throwable var48) {
                  var10000 = var48;
                  var10001 = false;
                  break label524;
               }

               label489:
               try {
                  var61.<init>(var60, var54);
                  throw var61;
               } catch (Throwable var47) {
                  var10000 = var47;
                  var10001 = false;
                  break label489;
               }
            }

            var54 = var10000;
            var1.set(var9);
            throw var54;
         }
      } else if (var2.get() != var3) {
         return null;
      } else {
         var2.remove();
         var1.set(var10);

         label516: {
            label525: {
               Map var53;
               try {
                  var53 = (Map)this.mockedConstruction.get();
               } catch (Throwable var52) {
                  var10000 = var52;
                  var10001 = false;
                  break label525;
               }

               if (var53 == null) {
                  break label516;
               }

               BiConsumer var57;
               try {
                  var57 = (BiConsumer)var53.get(var3);
               } catch (Throwable var51) {
                  var10000 = var51;
                  var10001 = false;
                  break label525;
               }

               if (var57 == null) {
                  break label516;
               }

               label507:
               try {
                  InlineConstructionMockContext var55 = new InlineConstructionMockContext(var5, var4.getClass(), var6, (InlineDelegateByteBuddyMockMaker$InlineConstructionMockContext-IA)null);
                  var57.accept(var4, var55);
                  break label516;
               } catch (Throwable var50) {
                  var10000 = var50;
                  var10001 = false;
                  break label507;
               }
            }

            var54 = var10000;
            var1.set(var9);
            throw var54;
         }

         var1.set(var9);
         return null;
      }
   }

   // $FF: synthetic method
   public Object lambda$newInstance$4$org_mockito_internal_creation_bytebuddy_InlineDelegateByteBuddyMockMaker/* $FF was: lambda$newInstance$4$org-mockito-internal-creation-bytebuddy-InlineDelegateByteBuddyMockMaker*/(MemberAccessor.ConstructionDispatcher var1) throws java.lang.InstantiationException, InvocationTargetException, IllegalAccessException {
      this.mockitoConstruction.set(true);

      Object var4;
      try {
         var4 = var1.newInstance();
      } finally {
         this.mockitoConstruction.set(false);
      }

      return var4;
   }

   public <T> T newInstance(Class<T> var1) throws InstantiationException {
      Constructor[] var7 = var1.getDeclaredConstructors();
      StringBuilder var10;
      if (var7.length == 0) {
         String var12 = var1.getName();
         var10 = new StringBuilder();
         var10.append(var12);
         var10.append(" does not define a constructor");
         throw new InstantiationException(var10.toString());
      } else {
         int var3 = 0;
         Constructor var6 = var7[0];
         int var4 = var7.length;
         int var2 = 0;

         Constructor var5;
         while(true) {
            var5 = var6;
            if (var2 >= var4) {
               break;
            }

            var5 = var7[var2];
            if (Modifier.isPublic(var5.getModifiers())) {
               break;
            }

            ++var2;
         }

         Class[] var15 = var5.getParameterTypes();
         Object[] var13 = new Object[var15.length];
         var4 = var15.length;

         for(var2 = 0; var3 < var4; ++var2) {
            var13[var2] = this.makeStandardArgument(var15[var3]);
            ++var3;
         }

         MemberAccessor var8 = Plugins.getMemberAccessor();

         try {
            InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda4 var16 = new InlineDelegateByteBuddyMockMaker$$ExternalSyntheticLambda4(this);
            Object var11 = var8.newInstance(var5, var16, var13);
            return var11;
         } catch (Exception var9) {
            String var14 = var1.getName();
            var10 = new StringBuilder();
            var10.append("Could not instantiate ");
            var10.append(var14);
            throw new InstantiationException(var10.toString(), var9);
         }
      }
   }

   public void resetMock(Object var1, MockHandler var2, MockCreationSettings var3) {
      MockMethodInterceptor var6 = new MockMethodInterceptor(var2, var3);
      StringBuilder var5;
      if (var1 instanceof Class) {
         Map var4 = (Map)this.mockedStatics.get();
         if (var4 == null || !var4.containsKey(var1)) {
            var5 = new StringBuilder();
            var5.append("Cannot reset ");
            var5.append(var1);
            var5.append(" which is not currently registered as a static mock");
            throw new MockitoException(var5.toString());
         }

         var4.put((Class)var1, var6);
      } else {
         if (!this.mocks.containsKey(var1)) {
            var5 = new StringBuilder();
            var5.append("Cannot reset ");
            var5.append(var1);
            var5.append(" which is not currently registered as a mock");
            throw new MockitoException(var5.toString());
         }

         this.mocks.put(var1, var6);
         if (var1 instanceof MockAccess) {
            ((MockAccess)var1).setMockitoInterceptor(var6);
         }

         this.mocks.expungeStaleEntries();
      }

   }

   private static class InlineConstructionMockContext implements MockedConstruction.Context {
      private static final Map<String, Class<?>> PRIMITIVES;
      private final Object[] arguments;
      private int count;
      private final String[] parameterTypeNames;
      private final Class<?> type;

      static {
         HashMap var0 = new HashMap();
         PRIMITIVES = var0;
         var0.put(Boolean.TYPE.getName(), Boolean.TYPE);
         var0.put(Byte.TYPE.getName(), Byte.TYPE);
         var0.put(Short.TYPE.getName(), Short.TYPE);
         var0.put(Character.TYPE.getName(), Character.TYPE);
         var0.put(Integer.TYPE.getName(), Integer.TYPE);
         var0.put(Long.TYPE.getName(), Long.TYPE);
         var0.put(Float.TYPE.getName(), Float.TYPE);
         var0.put(Double.TYPE.getName(), Double.TYPE);
      }

      private InlineConstructionMockContext(Object[] var1, Class<?> var2, String[] var3) {
         this.arguments = var1;
         this.type = var2;
         this.parameterTypeNames = var3;
      }

      // $FF: synthetic method
      InlineConstructionMockContext(Object[] var1, Class var2, String[] var3, InlineDelegateByteBuddyMockMaker$InlineConstructionMockContext-IA var4) {
         this(var1, var2, var3);
      }

      public List<?> arguments() {
         return Collections.unmodifiableList(Arrays.asList(this.arguments));
      }

      public Constructor<?> constructor() {
         String[] var6 = this.parameterTypeNames;
         Class[] var4 = new Class[var6.length];
         int var3 = var6.length;
         int var2 = 0;

         for(int var1 = 0; var2 < var3; ++var2) {
            String var5 = var6[var2];
            Map var7 = PRIMITIVES;
            if (var7.containsKey(var5)) {
               var4[var1] = (Class)var7.get(var5);
               ++var1;
            } else {
               try {
                  var4[var1] = Class.forName(var5, false, this.type.getClassLoader());
               } catch (ClassNotFoundException var9) {
                  StringBuilder var11 = new StringBuilder();
                  var11.append("Could not find parameter of type ");
                  var11.append(var5);
                  throw new MockitoException(var11.toString(), var9);
               }

               ++var1;
            }
         }

         try {
            Constructor var10 = this.type.getDeclaredConstructor(var4);
            return var10;
         } catch (NoSuchMethodException var8) {
            throw new MockitoException(StringUtil.join("Could not resolve constructor of type", "", this.type.getName(), "", "with arguments of types", Arrays.toString(var4)), var8);
         }
      }

      public int getCount() {
         int var1 = this.count;
         if (var1 != 0) {
            return var1;
         } else {
            throw new MockitoConfigurationException("mocked construction context is not initialized");
         }
      }
   }

   private class InlineConstructionMockControl<T> implements MockMaker.ConstructionMockControl<T> {
      private final List<Object> all;
      private int count;
      private final Function<MockedConstruction.Context, MockHandler<T>> handlerFactory;
      private final Map<Class<?>, BiConsumer<Object, MockedConstruction.Context>> interceptors;
      private final MockedConstruction.MockInitializer<T> mockInitializer;
      private final Function<MockedConstruction.Context, MockCreationSettings<T>> settingsFactory;
      final InlineDelegateByteBuddyMockMaker this$0;
      private final Class<T> type;

      private InlineConstructionMockControl(InlineDelegateByteBuddyMockMaker var1, Class var2, Function var3, Function var4, MockedConstruction.MockInitializer var5, Map var6) {
         this.this$0 = var1;
         this.all = new ArrayList();
         this.type = var2;
         this.settingsFactory = var3;
         this.handlerFactory = var4;
         this.mockInitializer = var5;
         this.interceptors = var6;
      }

      // $FF: synthetic method
      InlineConstructionMockControl(InlineDelegateByteBuddyMockMaker var1, Class var2, Function var3, Function var4, MockedConstruction.MockInitializer var5, Map var6, InlineDelegateByteBuddyMockMaker$InlineConstructionMockControl-IA var7) {
         this(var1, var2, var3, var4, var5, var6);
      }

      public void disable() {
         if (this.interceptors.remove(this.type) != null) {
            this.all.clear();
         } else {
            String var2 = this.type.getName();
            StringBuilder var1 = new StringBuilder();
            var1.append("Could not deregister ");
            var1.append(var2);
            var1.append(" as a static mock since it is not currently registered");
            String var4 = var1.toString();
            var2 = this.type.getSimpleName();
            StringBuilder var3 = new StringBuilder();
            var3.append("To register a static mock, use Mockito.mockStatic(");
            var3.append(var2);
            var3.append(".class)");
            throw new MockitoException(StringUtil.join(var4, "", var3.toString()));
         }
      }

      public void enable() {
         if (this.interceptors.putIfAbsent(this.type, new InlineDelegateByteBuddyMockMaker$InlineConstructionMockControl$$ExternalSyntheticLambda0(this)) != null) {
            String var1 = this.type.getName();
            StringBuilder var2 = new StringBuilder();
            var2.append("For ");
            var2.append(var1);
            var2.append(", static mocking is already registered in the current thread");
            throw new MockitoException(StringUtil.join(var2.toString(), "", "To create a new mock, the existing static mock registration must be deregistered"));
         }
      }

      public List<T> getMocks() {
         return this.all;
      }

      public Class<T> getType() {
         return this.type;
      }

      // $FF: synthetic method
      public void lambda$enable$0$org_mockito_internal_creation_bytebuddy_InlineDelegateByteBuddyMockMaker$InlineConstructionMockControl/* $FF was: lambda$enable$0$org-mockito-internal-creation-bytebuddy-InlineDelegateByteBuddyMockMaker$InlineConstructionMockControl*/(Object var1, MockedConstruction.Context var2) {
         InlineConstructionMockContext var4 = (InlineConstructionMockContext)var2;
         int var3 = this.count + 1;
         this.count = var3;
         var4.count = var3;
         MockMethodInterceptor var7 = new MockMethodInterceptor((MockHandler)this.handlerFactory.apply(var2), (MockCreationSettings)this.settingsFactory.apply(var2));
         this.this$0.mocks.put(var1, var7);

         try {
            this.mockInitializer.prepare(var1, var2);
         } catch (Throwable var6) {
            this.this$0.mocks.remove(var1);
            throw new MockitoException("Could not initialize mocked construction", var6);
         }

         this.all.add(var1);
      }
   }

   private static class InlineStaticMockControl<T> implements MockMaker.StaticMockControl<T> {
      private final MockHandler handler;
      private final Map<Class<?>, MockMethodInterceptor> interceptors;
      private final MockCreationSettings<T> settings;
      private final Class<T> type;

      private InlineStaticMockControl(Class<T> var1, Map<Class<?>, MockMethodInterceptor> var2, MockCreationSettings<T> var3, MockHandler var4) {
         this.type = var1;
         this.interceptors = var2;
         this.settings = var3;
         this.handler = var4;
      }

      // $FF: synthetic method
      InlineStaticMockControl(Class var1, Map var2, MockCreationSettings var3, MockHandler var4, InlineDelegateByteBuddyMockMaker$InlineStaticMockControl-IA var5) {
         this(var1, var2, var3, var4);
      }

      public void disable() {
         if (this.interceptors.remove(this.type) == null) {
            String var1 = this.type.getName();
            StringBuilder var2 = new StringBuilder();
            var2.append("Could not deregister ");
            var2.append(var1);
            var2.append(" as a static mock since it is not currently registered");
            String var4 = var2.toString();
            var1 = this.type.getSimpleName();
            StringBuilder var3 = new StringBuilder();
            var3.append("To register a static mock, use Mockito.mockStatic(");
            var3.append(var1);
            var3.append(".class)");
            throw new MockitoException(StringUtil.join(var4, "", var3.toString()));
         }
      }

      public void enable() {
         if (this.interceptors.putIfAbsent(this.type, new MockMethodInterceptor(this.handler, this.settings)) != null) {
            String var2 = this.type.getName();
            StringBuilder var1 = new StringBuilder();
            var1.append("For ");
            var1.append(var2);
            var1.append(", static mocking is already registered in the current thread");
            throw new MockitoException(StringUtil.join(var1.toString(), "", "To create a new mock, the existing static mock registration must be deregistered"));
         }
      }

      public Class<T> getType() {
         return this.type;
      }
   }
}
