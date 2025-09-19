package org.mockito.internal.configuration.plugins;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.mockito.plugins.AnnotationEngine;
import org.mockito.plugins.DoNotMockEnforcer;
import org.mockito.plugins.InstantiatorProvider2;
import org.mockito.plugins.MemberAccessor;
import org.mockito.plugins.MockMaker;
import org.mockito.plugins.MockitoLogger;
import org.mockito.plugins.MockitoPlugins;
import org.mockito.plugins.PluginSwitch;
import org.mockito.plugins.StackTraceCleanerProvider;

public class DefaultMockitoPlugins implements MockitoPlugins {
   private static final Map<String, String> DEFAULT_PLUGINS;
   static final String INLINE_ALIAS = "mock-maker-inline";
   public static final Set<String> MEMBER_ACCESSOR_ALIASES;
   public static final Set<String> MOCK_MAKER_ALIASES;
   static final String MODULE_ALIAS = "member-accessor-module";
   static final String PROXY_ALIAS = "mock-maker-proxy";
   static final String REFLECTION_ALIAS = "member-accessor-reflection";
   static final String SUBCLASS_ALIAS = "mock-maker-subclass";

   static {
      HashMap var0 = new HashMap();
      DEFAULT_PLUGINS = var0;
      HashSet var1 = new HashSet();
      MOCK_MAKER_ALIASES = var1;
      HashSet var2 = new HashSet();
      MEMBER_ACCESSOR_ALIASES = var2;
      var0.put(PluginSwitch.class.getName(), DefaultPluginSwitch.class.getName());
      var0.put(MockMaker.class.getName(), "org.mockito.internal.creation.bytebuddy.InlineByteBuddyMockMaker");
      var0.put(StackTraceCleanerProvider.class.getName(), "org.mockito.internal.exceptions.stacktrace.DefaultStackTraceCleanerProvider");
      var0.put(InstantiatorProvider2.class.getName(), "org.mockito.internal.creation.instance.DefaultInstantiatorProvider");
      var0.put(AnnotationEngine.class.getName(), "org.mockito.internal.configuration.InjectingAnnotationEngine");
      var0.put("mock-maker-inline", "org.mockito.internal.creation.bytebuddy.InlineByteBuddyMockMaker");
      var0.put("mock-maker-proxy", "org.mockito.internal.creation.proxy.ProxyMockMaker");
      var0.put("mock-maker-subclass", "org.mockito.internal.creation.bytebuddy.ByteBuddyMockMaker");
      var0.put(MockitoLogger.class.getName(), "org.mockito.internal.util.ConsoleMockitoLogger");
      var0.put(MemberAccessor.class.getName(), "org.mockito.internal.util.reflection.ModuleMemberAccessor");
      var0.put("member-accessor-module", "org.mockito.internal.util.reflection.ModuleMemberAccessor");
      var0.put("member-accessor-reflection", "org.mockito.internal.util.reflection.ReflectionMemberAccessor");
      var0.put(DoNotMockEnforcer.class.getName(), "org.mockito.internal.configuration.DefaultDoNotMockEnforcer");
      var1.add("mock-maker-inline");
      var1.add("mock-maker-proxy");
      var1.add("mock-maker-subclass");
      var2.add("member-accessor-module");
      var2.add("member-accessor-reflection");
   }

   private <T> T create(Class<T> var1, String var2) {
      if (var2 != null) {
         try {
            Object var7 = var1.cast(Class.forName(var2).getDeclaredConstructor().newInstance());
            return var7;
         } catch (Exception var4) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Internal problem occurred, please report it. Mockito is unable to load the default implementation of class that is a part of Mockito distribution. Failed to load ");
            var6.append(var1);
            throw new IllegalStateException(var6.toString(), var4);
         }
      } else {
         var2 = var1.getName();
         StringBuilder var5 = new StringBuilder();
         var5.append("No default implementation for requested Mockito plugin type: ");
         var5.append(var2);
         var5.append("\nIs this a valid Mockito plugin type? If yes, please report this problem to Mockito team.\nOtherwise, please check if you are passing valid plugin type.\nExamples of valid plugin types: MockMaker, StackTraceCleanerProvider.");
         throw new IllegalStateException(var5.toString());
      }
   }

   public static String getDefaultPluginClass(String var0) {
      return (String)DEFAULT_PLUGINS.get(var0);
   }

   public <T> T getDefaultPlugin(Class<T> var1) {
      return this.create(var1, (String)DEFAULT_PLUGINS.get(var1.getName()));
   }

   public MockMaker getInlineMockMaker() {
      return (MockMaker)this.create(MockMaker.class, (String)DEFAULT_PLUGINS.get("mock-maker-inline"));
   }
}
