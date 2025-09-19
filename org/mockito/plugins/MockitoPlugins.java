package org.mockito.plugins;

public interface MockitoPlugins {
   <T> T getDefaultPlugin(Class<T> var1);

   MockMaker getInlineMockMaker();
}
