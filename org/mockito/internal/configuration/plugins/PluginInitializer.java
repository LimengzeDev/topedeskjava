package org.mockito.internal.configuration.plugins;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.mockito.internal.util.collections.Iterables;
import org.mockito.plugins.PluginSwitch;

class PluginInitializer {
   private final Set<String> alias;
   private final PluginSwitch pluginSwitch;

   PluginInitializer(PluginSwitch var1, Set<String> var2) {
      this.pluginSwitch = var1;
      this.alias = var2;
   }

   public <T> T loadImpl(Class<T> var1) {
      ClassLoader var3 = Thread.currentThread().getContextClassLoader();
      ClassLoader var2 = var3;
      if (var3 == null) {
         var2 = ClassLoader.getSystemClassLoader();
      }

      String var4;
      Enumeration var5;
      StringBuilder var11;
      try {
         var4 = var1.getName();
         var11 = new StringBuilder();
         var11.append("mockito-extensions/");
         var11.append(var4);
         var5 = var2.getResources(var11.toString());
      } catch (IOException var6) {
         var11 = new StringBuilder();
         var11.append("Failed to load ");
         var11.append(var1);
         throw new IllegalStateException(var11.toString(), var6);
      }

      Exception var10000;
      label46: {
         boolean var10001;
         try {
            PluginFinder var13 = new PluginFinder(this.pluginSwitch);
            var4 = var13.findPluginClass(Iterables.toIterable(var5));
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label46;
         }

         if (var4 == null) {
            return null;
         }

         String var14 = var4;

         try {
            if (this.alias.contains(var4)) {
               var14 = DefaultMockitoPlugins.getDefaultPluginClass(var4);
            }
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label46;
         }

         try {
            Object var12 = var1.cast(var2.loadClass(var14).getDeclaredConstructor().newInstance());
            return var12;
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      Exception var10 = var10000;
      var11 = new StringBuilder();
      var11.append("Failed to load ");
      var11.append(var1);
      var11.append(" implementation declared in ");
      var11.append(var5);
      throw new IllegalStateException(var11.toString(), var10);
   }

   public <T> List<T> loadImpls(Class<T> var1) {
      ClassLoader var3 = Thread.currentThread().getContextClassLoader();
      ClassLoader var2 = var3;
      if (var3 == null) {
         var2 = ClassLoader.getSystemClassLoader();
      }

      Enumeration var5;
      String var14;
      try {
         var14 = var1.getName();
         StringBuilder var4 = new StringBuilder();
         var4.append("mockito-extensions/");
         var4.append(var14);
         var5 = var2.getResources(var4.toString());
      } catch (IOException var8) {
         StringBuilder var13 = new StringBuilder();
         var13.append("Failed to load ");
         var13.append(var1);
         throw new IllegalStateException(var13.toString(), var8);
      }

      Exception var10000;
      label48: {
         ArrayList var6;
         Iterator var7;
         boolean var10001;
         try {
            PluginFinder var16 = new PluginFinder(this.pluginSwitch);
            List var17 = var16.findPluginClasses(Iterables.toIterable(var5));
            var6 = new ArrayList();
            var7 = var17.iterator();
         } catch (Exception var12) {
            var10000 = var12;
            var10001 = false;
            break label48;
         }

         while(true) {
            String var18;
            try {
               if (!var7.hasNext()) {
                  return var6;
               }

               var18 = (String)var7.next();
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break;
            }

            var14 = var18;

            try {
               if (this.alias.contains(var18)) {
                  var14 = DefaultMockitoPlugins.getDefaultPluginClass(var18);
               }
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break;
            }

            try {
               var6.add(var1.cast(var2.loadClass(var14).getDeclaredConstructor().newInstance()));
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break;
            }
         }
      }

      Exception var15 = var10000;
      StringBuilder var19 = new StringBuilder();
      var19.append("Failed to load ");
      var19.append(var1);
      var19.append(" implementation declared in ");
      var19.append(var5);
      throw new IllegalStateException(var19.toString(), var15);
   }
}
