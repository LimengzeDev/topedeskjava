package org.chromium.net;

import java.io.IOException;

public abstract class CronetException extends IOException {
   protected CronetException(String var1, Throwable var2) {
      super(var1, var2);
   }
}
