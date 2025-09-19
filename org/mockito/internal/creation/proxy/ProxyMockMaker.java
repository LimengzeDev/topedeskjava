package org.mockito.internal.creation.proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.Iterator;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import org.mockito.MockedConstruction;
import org.mockito.exceptions.base.MockitoException;
import org.mockito.internal.debugging.LocationFactory;
import org.mockito.internal.invocation.DefaultInvocationFactory;
import org.mockito.internal.invocation.RealMethod;
import org.mockito.internal.util.Platform;
import org.mockito.internal.util.StringUtil;
import org.mockito.invocation.MockHandler;
import org.mockito.mock.MockCreationSettings;
import org.mockito.plugins.MockMaker;
import org.mockito.plugins.MockMaker$-CC;

public class ProxyMockMaker implements MockMaker {
   private static final Object[] EMPTY = new Object[0];
   private final ProxyRealMethod proxyRealMethod = ProxyRealMethod$-CC.make();

   private static ClassLoader resolveCommonClassLoader(ClassLoader var0, Class<?> var1) {
      if (var0 == null) {
         return var1.getClassLoader();
      } else {
         ClassLoader var3 = var1.getClassLoader();
         if (var3 != null) {
            ClassLoader var2 = var3;
            if (var0 != var3) {
               while(var2 != null) {
                  if (var2 == var0) {
                     return var1.getClassLoader();
                  }

                  var2 = var2.getParent();
               }

               for(var2 = var0; var2 != null; var2 = var2.getParent()) {
                  if (var2 == var1.getClassLoader()) {
                     return var0;
                  }
               }

               return new CommonClassLoader(var0, var1.getClassLoader(), (ProxyMockMaker$CommonClassLoader-IA)null);
            }
         }

         return var0;
      }
   }

   // $FF: synthetic method
   public void clearAllCaches() {
      MockMaker$-CC.$default$clearAllCaches(this);
   }

   // $FF: synthetic method
   public MockMaker.ConstructionMockControl createConstructionMock(Class var1, Function var2, Function var3, MockedConstruction.MockInitializer var4) {
      return MockMaker$-CC.$default$createConstructionMock(this, var1, var2, var3, var4);
   }

   public <T> T createMock(MockCreationSettings<T> var1, MockHandler var2) {
      Class var5 = var1.getTypeToMock();
      int var3 = 0;
      byte var4;
      if (var5 == Object.class) {
         var4 = 1;
      } else {
         var4 = 0;
      }

      Class[] var6 = new Class[var1.getExtraInterfaces().size() + (var4 ^ 1)];
      if (var4 == 0) {
         var6[0] = var1.getTypeToMock();
         var3 = 1;
      }

      ClassLoader var9 = var1.getTypeToMock().getClassLoader();

      for(Iterator var7 = var1.getExtraInterfaces().iterator(); var7.hasNext(); ++var3) {
         Class var8 = (Class)var7.next();
         var6[var3] = var8;
         var9 = resolveCommonClassLoader(var9, var8);
      }

      return Proxy.newProxyInstance(resolveCommonClassLoader(var9, ProxyMockMaker.class), var6, new MockInvocationHandler(this, var2, var1, (ProxyMockMaker$MockInvocationHandler-IA)null));
   }

   // $FF: synthetic method
   public Optional createSpy(MockCreationSettings var1, MockHandler var2, Object var3) {
      return MockMaker$-CC.$default$createSpy(this, var1, var2, var3);
   }

   // $FF: synthetic method
   public MockMaker.StaticMockControl createStaticMock(Class var1, MockCreationSettings var2, MockHandler var3) {
      return MockMaker$-CC.$default$createStaticMock(this, var1, var2, var3);
   }

   public MockHandler getHandler(Object var1) {
      if (!Proxy.isProxyClass(var1.getClass())) {
         return null;
      } else {
         InvocationHandler var2 = Proxy.getInvocationHandler(var1);
         return !(var2 instanceof MockInvocationHandler) ? null : (MockHandler)((MockInvocationHandler)var2).handler.get();
      }
   }

   public MockMaker.TypeMockability isTypeMockable(Class<?> var1) {
      return new MockMaker.TypeMockability(this, var1) {
         final ProxyMockMaker this$0;
         final Class val$type;

         {
            this.this$0 = var1;
            this.val$type = var2;
         }

         public boolean mockable() {
            boolean var1;
            if (!this.val$type.isInterface() && this.val$type != Object.class) {
               var1 = false;
            } else {
               var1 = true;
            }

            return var1;
         }

         public String nonMockableReason() {
            String var1;
            if (this.mockable()) {
               var1 = "";
            } else {
               var1 = "non-interface";
            }

            return var1;
         }
      };
   }

   public void resetMock(Object var1, MockHandler var2, MockCreationSettings var3) {
      ((MockInvocationHandler)Proxy.getInvocationHandler(var1)).handler.set(var2);
   }

   private static class CommonClassLoader extends ClassLoader {
      private final ClassLoader left;
      private final ClassLoader right;

      private CommonClassLoader(ClassLoader var1, ClassLoader var2) {
         super((ClassLoader)null);
         this.left = var1;
         this.right = var2;
      }

      // $FF: synthetic method
      CommonClassLoader(ClassLoader var1, ClassLoader var2, ProxyMockMaker$CommonClassLoader-IA var3) {
         this(var1, var2);
      }

      public Class<?> loadClass(String var1) throws ClassNotFoundException {
         try {
            Class var2 = this.left.loadClass(var1);
            return var2;
         } catch (ClassNotFoundException var3) {
            return this.right.loadClass(var1);
         }
      }
   }

   private class MockInvocationHandler implements InvocationHandler {
      private final AtomicReference<MockHandler<?>> handler;
      private final MockCreationSettings<?> settings;
      final ProxyMockMaker this$0;

      private MockInvocationHandler(ProxyMockMaker var1, MockHandler var2, MockCreationSettings var3) {
         this.this$0 = var1;
         this.handler = new AtomicReference(var2);
         this.settings = var3;
      }

      // $FF: synthetic method
      MockInvocationHandler(ProxyMockMaker var1, MockHandler var2, MockCreationSettings var3, ProxyMockMaker$MockInvocationHandler-IA var4) {
         this(var1, var2, var3);
      }

      public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
         Object[] var7 = var3;
         if (var3 == null) {
            var7 = ProxyMockMaker.EMPTY;
         }

         if (var2.getDeclaringClass() == Object.class) {
            String var9 = var2.getName();
            var9.hashCode();
            byte var4 = -1;
            int var5 = var9.hashCode();
            boolean var6 = true;
            switch (var5) {
               case -1776922004:
                  if (var9.equals("toString")) {
                     var4 = 0;
                  }
                  break;
               case -1295482945:
                  if (var9.equals("equals")) {
                     var4 = 1;
                  }
                  break;
               case 147696667:
                  if (var9.equals("hashCode")) {
                     var4 = 2;
                  }
            }

            switch (var4) {
               case 0:
                  break;
               case 1:
                  if (var1 != var7[0]) {
                     var6 = false;
                  }

                  return var6;
               case 2:
                  return System.identityHashCode(var1);
               default:
                  StringBuilder var8 = new StringBuilder();
                  var8.append("The method ");
                  var8.append(var2);
                  var8.append(" was not expected to be declared. Either your JVM build offers non-official API or the current functionality is not supported");
                  throw new MockitoException(StringUtil.join("Unexpected overridable method of Object class found", "", var8.toString(), Platform.describe()));
            }
         }

         Object var10;
         if (Modifier.isAbstract(var2.getModifiers())) {
            var10 = RealMethod.IsIllegal.INSTANCE;
         } else {
            var10 = this.this$0.proxyRealMethod.resolve(var1, var2, var7);
         }

         return ((MockHandler)this.handler.get()).handle(DefaultInvocationFactory.createInvocation(var1, var2, var7, (RealMethod)var10, this.settings, LocationFactory.create()));
      }
   }
}
