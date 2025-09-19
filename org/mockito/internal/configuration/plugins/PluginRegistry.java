package org.mockito.internal.configuration.plugins;

import java.util.List;
import org.mockito.plugins.AnnotationEngine;
import org.mockito.plugins.DoNotMockEnforcer;
import org.mockito.plugins.InstantiatorProvider2;
import org.mockito.plugins.MemberAccessor;
import org.mockito.plugins.MockMaker;
import org.mockito.plugins.MockResolver;
import org.mockito.plugins.MockitoLogger;
import org.mockito.plugins.PluginSwitch;
import org.mockito.plugins.StackTraceCleanerProvider;

class PluginRegistry {
   private final AnnotationEngine annotationEngine;
   private final DoNotMockEnforcer doNotMockEnforcer;
   private final InstantiatorProvider2 instantiatorProvider;
   private final MemberAccessor memberAccessor;
   private final MockMaker mockMaker;
   private final List<MockResolver> mockResolvers;
   private final MockitoLogger mockitoLogger;
   private final PluginSwitch pluginSwitch;
   private final StackTraceCleanerProvider stackTraceCleanerProvider;

   PluginRegistry() {
      PluginSwitch var1 = (PluginSwitch)(new PluginLoader(new DefaultPluginSwitch())).loadPlugin(PluginSwitch.class);
      this.pluginSwitch = var1;
      this.mockMaker = (MockMaker)(new PluginLoader(var1, (String[])DefaultMockitoPlugins.MOCK_MAKER_ALIASES.toArray(new String[0]))).loadPlugin(MockMaker.class);
      this.memberAccessor = (MemberAccessor)(new PluginLoader(var1, (String[])DefaultMockitoPlugins.MEMBER_ACCESSOR_ALIASES.toArray(new String[0]))).loadPlugin(MemberAccessor.class);
      this.stackTraceCleanerProvider = (StackTraceCleanerProvider)(new PluginLoader(var1)).loadPlugin(StackTraceCleanerProvider.class);
      this.annotationEngine = (AnnotationEngine)(new PluginLoader(var1)).loadPlugin(AnnotationEngine.class);
      this.mockitoLogger = (MockitoLogger)(new PluginLoader(var1)).loadPlugin(MockitoLogger.class);
      this.mockResolvers = (new PluginLoader(var1)).loadPlugins(MockResolver.class);
      this.doNotMockEnforcer = (DoNotMockEnforcer)(new PluginLoader(var1)).loadPlugin(DoNotMockEnforcer.class);
      this.instantiatorProvider = (InstantiatorProvider2)(new PluginLoader(var1)).loadPlugin(InstantiatorProvider2.class);
   }

   AnnotationEngine getAnnotationEngine() {
      return this.annotationEngine;
   }

   DoNotMockEnforcer getDoNotMockEnforcer() {
      return this.doNotMockEnforcer;
   }

   InstantiatorProvider2 getInstantiatorProvider() {
      return this.instantiatorProvider;
   }

   MemberAccessor getMemberAccessor() {
      return this.memberAccessor;
   }

   MockMaker getMockMaker() {
      return this.mockMaker;
   }

   List<MockResolver> getMockResolvers() {
      return this.mockResolvers;
   }

   MockitoLogger getMockitoLogger() {
      return this.mockitoLogger;
   }

   StackTraceCleanerProvider getStackTraceCleanerProvider() {
      return this.stackTraceCleanerProvider;
   }
}
