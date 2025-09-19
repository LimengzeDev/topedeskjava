package org.mockito.internal.session;

import org.mockito.plugins.MockitoLogger;
import org.mockito.session.MockitoSessionLogger;

public class MockitoSessionLoggerAdapter implements MockitoSessionLogger {
   private final MockitoLogger logger;

   public MockitoSessionLoggerAdapter(MockitoLogger var1) {
      this.logger = var1;
   }

   public void log(String var1) {
      this.logger.log(var1);
   }
}
