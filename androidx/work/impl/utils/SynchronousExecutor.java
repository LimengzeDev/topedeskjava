package androidx.work.impl.utils;

import java.util.concurrent.Executor;

public class SynchronousExecutor implements Executor {
   public void execute(Runnable var1) {
      var1.run();
   }
}
