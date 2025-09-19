package org.mockito.internal.util;

import org.mockito.plugins.MockitoLogger;

public class ConsoleMockitoLogger implements MockitoLogger {
   public void log(Object var1) {
      System.out.println(var1);
   }
}
