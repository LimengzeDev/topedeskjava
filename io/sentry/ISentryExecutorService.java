package io.sentry;

import java.util.concurrent.Future;

public interface ISentryExecutorService {
   void close(long var1);

   Future<?> schedule(Runnable var1, long var2);

   Future<?> submit(Runnable var1);
}
