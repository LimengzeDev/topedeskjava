package io.netty.util.concurrent;

import java.util.Objects;
import java.util.concurrent.Executor;

public final class ImmediateExecutor implements Executor {
   public static final ImmediateExecutor INSTANCE = new ImmediateExecutor();

   private ImmediateExecutor() {
   }

   public void execute(Runnable var1) {
      Objects.requireNonNull(var1, "command");
      var1.run();
   }
}
