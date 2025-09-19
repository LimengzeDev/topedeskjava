package org.chromium.net;

import java.util.Collection;
import java.util.Date;
import java.util.concurrent.Executor;

public abstract class RequestFinishedInfo {
   public static final int CANCELED = 2;
   public static final int FAILED = 1;
   public static final int SUCCEEDED = 0;

   public abstract Collection<Object> getAnnotations();

   public abstract CronetException getException();

   public abstract int getFinishedReason();

   public abstract Metrics getMetrics();

   public abstract UrlResponseInfo getResponseInfo();

   public abstract String getUrl();

   public abstract static class Listener {
      private final Executor mExecutor;

      public Listener(Executor var1) {
         if (var1 != null) {
            this.mExecutor = var1;
         } else {
            throw new IllegalStateException("Executor must not be null");
         }
      }

      public Executor getExecutor() {
         return this.mExecutor;
      }

      public abstract void onRequestFinished(RequestFinishedInfo var1);
   }

   public abstract static class Metrics {
      public abstract Date getConnectEnd();

      public abstract Date getConnectStart();

      public abstract Date getDnsEnd();

      public abstract Date getDnsStart();

      public abstract Date getPushEnd();

      public abstract Date getPushStart();

      public abstract Long getReceivedByteCount();

      public abstract Date getRequestEnd();

      public abstract Date getRequestStart();

      public abstract Date getResponseStart();

      public abstract Date getSendingEnd();

      public abstract Date getSendingStart();

      public abstract Long getSentByteCount();

      public abstract boolean getSocketReused();

      public abstract Date getSslEnd();

      public abstract Date getSslStart();

      public abstract Long getTotalTimeMs();

      public abstract Long getTtfbMs();
   }
}
