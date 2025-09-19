package org.mockito.internal.util;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import org.mockito.MockedConstruction;
import org.mockito.Mockito;
import org.mockito.exceptions.misusing.NotAMockException;
import org.mockito.internal.configuration.plugins.DefaultMockitoPlugins;
import org.mockito.internal.configuration.plugins.Plugins;
import org.mockito.internal.creation.settings.CreationSettings;
import org.mockito.internal.handler.MockHandlerFactory;
import org.mockito.internal.stubbing.InvocationContainerImpl;
import org.mockito.internal.util.reflection.LenientCopyTool;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;
import org.mockito.mock.MockName;
import org.mockito.plugins.MockMaker;
import org.mockito.plugins.MockResolver;

public class MockUtil {
   static final boolean $assertionsDisabled = false;
   private static final MockMaker defaultMockMaker;
   private static final Map<Class<? extends MockMaker>, MockMaker> mockMakers;

   static {
      MockMaker var0 = Plugins.getMockMaker();
      defaultMockMaker = var0;
      mockMakers = new ConcurrentHashMap(Collections.singletonMap(var0.getClass(), var0));
   }

   private MockUtil() {
   }

   public static boolean areSameMocks(Object var0, Object var1) {
      boolean var2;
      if (var0 != var1 && resolve(var0) != resolve(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public static void clearAllCaches() {
      Iterator var0 = mockMakers.values().iterator();

      while(var0.hasNext()) {
         ((MockMaker)var0.next()).clearAllCaches();
      }

   }

   public static <T> MockMaker.ConstructionMockControl<T> createConstructionMock(Class<T> var0, Function<MockedConstruction.Context, MockCreationSettings<T>> var1, MockedConstruction.MockInitializer<T> var2) {
      MockUtil$$ExternalSyntheticLambda0 var3 = new MockUtil$$ExternalSyntheticLambda0(var1);
      return defaultMockMaker.createConstructionMock(var0, var1, var3, var2);
   }

   public static <T> T createMock(MockCreationSettings<T> var0) {
      MockMaker var1 = getMockMaker(var0.getMockMaker());
      MockHandler var2 = MockHandlerFactory.createMockHandler(var0);
      Object var3 = var0.getSpiedInstance();
      Object var4;
      if (var3 != null) {
         var4 = var1.createSpy(var0, var2, var3).orElseGet(new MockUtil$$ExternalSyntheticLambda2(var1, var0, var2, var3));
      } else {
         var4 = var1.createMock(var0, var2);
      }

      return var4;
   }

   public static <T> MockMaker.StaticMockControl<T> createStaticMock(Class<T> var0, MockCreationSettings<T> var1) {
      return getMockMaker(var1.getMockMaker()).createStaticMock(var0, var1, MockHandlerFactory.createMockHandler(var1));
   }

   public static InvocationContainerImpl getInvocationContainer(Object var0) {
      return (InvocationContainerImpl)getMockHandler(var0).getInvocationContainer();
   }

   public static MockHandler<?> getMockHandler(Object var0) {
      MockHandler var1 = getMockHandlerOrNull(var0);
      if (var1 != null) {
         return var1;
      } else {
         Class var3 = var0.getClass();
         StringBuilder var2 = new StringBuilder();
         var2.append("Argument should be a mock, but is: ");
         var2.append(var3);
         throw new NotAMockException(var2.toString());
      }
   }

   private static MockHandler<?> getMockHandlerOrNull(Object var0) {
      if (var0 != null) {
         var0 = resolve(var0);
         Iterator var1 = mockMakers.values().iterator();

         MockHandler var2;
         do {
            if (!var1.hasNext()) {
               return null;
            }

            var2 = ((MockMaker)var1.next()).getHandler(var0);
         } while(var2 == null);

         return var2;
      } else {
         throw new NotAMockException("Argument should be a mock, but is null!");
      }
   }

   private static MockMaker getMockMaker(String var0) {
      if (var0 == null) {
         return defaultMockMaker;
      } else {
         String var1;
         if (DefaultMockitoPlugins.MOCK_MAKER_ALIASES.contains(var0)) {
            var1 = DefaultMockitoPlugins.getDefaultPluginClass(var0);
         } else {
            var1 = var0;
         }

         ClassLoader var3 = Thread.currentThread().getContextClassLoader();
         ClassLoader var2 = var3;
         if (var3 == null) {
            var2 = ClassLoader.getSystemClassLoader();
         }

         Class var5;
         try {
            var5 = var2.loadClass(var1).asSubclass(MockMaker.class);
         } catch (Exception var4) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Failed to load MockMaker: ");
            var6.append(var0);
            throw new IllegalStateException(var6.toString(), var4);
         }

         return (MockMaker)mockMakers.computeIfAbsent(var5, MockUtil$$ExternalSyntheticLambda1.INSTANCE);
      }
   }

   public static MockName getMockName(Object var0) {
      return getMockHandler(var0).getMockSettings().getMockName();
   }

   public static MockCreationSettings getMockSettings(Object var0) {
      return getMockHandler(var0).getMockSettings();
   }

   public static boolean isMock(Object var0) {
      boolean var1 = false;
      if (var0 == null) {
         return false;
      } else {
         if (getMockHandlerOrNull(var0) != null) {
            var1 = true;
         }

         return var1;
      }
   }

   public static boolean isSpy(Object var0) {
      boolean var1;
      if (isMock(var0) && getMockSettings(var0).getDefaultAnswer() == Mockito.CALLS_REAL_METHODS) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   // $FF: synthetic method
   static MockHandler lambda$createConstructionMock$2(Function var0, MockedConstruction.Context var1) {
      return MockHandlerFactory.createMockHandler((MockCreationSettings)var0.apply(var1));
   }

   // $FF: synthetic method
   static Object lambda$createMock$1(MockMaker var0, MockCreationSettings var1, MockHandler var2, Object var3) {
      Object var4 = var0.createMock(var1, var2);
      (new LenientCopyTool()).copyToMock(var3, var4);
      return var4;
   }

   // $FF: synthetic method
   static MockMaker lambda$getMockMaker$0(Class var0) {
      try {
         MockMaker var1 = (MockMaker)var0.getDeclaredConstructor().newInstance();
         return var1;
      } catch (Exception var3) {
         String var2 = var0.getName();
         StringBuilder var4 = new StringBuilder();
         var4.append("Failed to construct MockMaker: ");
         var4.append(var2);
         throw new IllegalStateException(var4.toString(), var3);
      }
   }

   public static void maybeRedefineMockName(Object var0, String var1) {
      MockName var2 = getMockName(var0);
      MockCreationSettings var3 = getMockHandler(var0).getMockSettings();
      if (var2.isDefault() && var3 instanceof CreationSettings) {
         ((CreationSettings)var3).setMockName(new MockNameImpl(var1));
      }

   }

   public static void resetMock(Object var0) {
      MockCreationSettings var1 = getMockHandler(var0).getMockSettings();
      MockHandler var2 = MockHandlerFactory.createMockHandler(var1);
      var0 = resolve(var0);
      getMockMaker(var1.getMockMaker()).resetMock(var0, var2, var1);
   }

   private static Object resolve(Object var0) {
      if (var0 instanceof Class) {
         return var0;
      } else {
         for(Iterator var1 = Plugins.getMockResolvers().iterator(); var1.hasNext(); var0 = ((MockResolver)var1.next()).resolve(var0)) {
         }

         return var0;
      }
   }

   public static MockMaker.TypeMockability typeMockabilityOf(Class<?> var0, String var1) {
      return getMockMaker(var1).isTypeMockable(var0);
   }
}
