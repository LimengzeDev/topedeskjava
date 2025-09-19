package org.mockito.internal.session;

import org.mockito.plugins.MockitoLogger;
import org.mockito.session.MockitoSessionLogger;

class MockitoLoggerAdapter implements MockitoLogger {
   private final MockitoSessionLogger logger;

   MockitoLoggerAdapter(MockitoSessionLogger var1) {
      this.logger = var1;
   }

   public void log(Object var1) {
      this.logger.log(String.valueOf(var1));
   }
}
