package org.mockito.internal.configuration.plugins;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.mockito.plugins.PluginSwitch;

class PluginLoader {
   private final PluginInitializer initializer;
   private final DefaultMockitoPlugins plugins;

   PluginLoader(DefaultMockitoPlugins var1, PluginInitializer var2) {
      this.plugins = var1;
      this.initializer = var2;
   }

   PluginLoader(PluginSwitch var1) {
      this(new DefaultMockitoPlugins(), new PluginInitializer(var1, Collections.emptySet()));
   }

   PluginLoader(PluginSwitch var1, String... var2) {
      this(new DefaultMockitoPlugins(), new PluginInitializer(var1, new HashSet(Arrays.asList(var2))));
   }

   <T> T loadPlugin(Class<T> var1) {
      return this.loadPlugin(var1, (Class)null);
   }

   <PreferredT, AlternateType> Object loadPlugin(Class<PreferredT> var1, Class<AlternateType> var2) {
      Throwable var10000;
      label125: {
         boolean var10001;
         Object var3;
         try {
            var3 = this.initializer.loadImpl(var1);
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label125;
         }

         if (var3 != null) {
            return var3;
         }

         if (var2 != null) {
            try {
               var3 = this.initializer.loadImpl(var2);
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label125;
            }

            if (var3 != null) {
               return var3;
            }
         }

         label114:
         try {
            var3 = this.plugins.getDefaultPlugin(var1);
            return var3;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label114;
         }
      }

      Throwable var4 = var10000;
      ClassLoader var18 = var1.getClassLoader();
      InvocationHandler var17 = new InvocationHandler(this, var1, var2, var4) {
         final PluginLoader this$0;
         final Class val$alternatePluginType;
         final Class val$preferredPluginType;
         final Throwable val$t;

         {
            this.this$0 = var1;
            this.val$preferredPluginType = var2;
            this.val$alternatePluginType = var3;
            this.val$t = var4;
         }

         public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
            Class var5 = this.val$preferredPluginType;
            Class var4 = this.val$alternatePluginType;
            StringBuilder var6 = new StringBuilder();
            var6.append("Could not initialize plugin: ");
            var6.append(var5);
            var6.append(" (alternate: ");
            var6.append(var4);
            var6.append(")");
            throw new IllegalStateException(var6.toString(), this.val$t);
         }
      };
      return Proxy.newProxyInstance(var18, new Class[]{var1}, var17);
   }

   <T> List<T> loadPlugins(Class<T> var1) {
      try {
         List var6 = this.initializer.loadImpls(var1);
         return var6;
      } catch (Throwable var5) {
         ClassLoader var2 = var1.getClassLoader();
         InvocationHandler var3 = new InvocationHandler(this, var1, var5) {
            final PluginLoader this$0;
            final Class val$pluginType;
            final Throwable val$t;

            {
               this.this$0 = var1;
               this.val$pluginType = var2;
               this.val$t = var3;
            }

            public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
               Class var4 = this.val$pluginType;
               StringBuilder var5 = new StringBuilder();
               var5.append("Could not initialize plugin: ");
               var5.append(var4);
               throw new IllegalStateException(var5.toString(), this.val$t);
            }
         };
         return Collections.singletonList(Proxy.newProxyInstance(var2, new Class[]{var1}, var3));
      }
   }
}
