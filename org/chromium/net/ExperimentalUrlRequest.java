package org.chromium.net;

import java.util.concurrent.Executor;

public abstract class ExperimentalUrlRequest extends UrlRequest {
   public abstract static class Builder extends UrlRequest.Builder {
      public abstract Builder addHeader(String var1, String var2);

      public Builder addRequestAnnotation(Object var1) {
         return this;
      }

      public abstract Builder allowDirectExecutor();

      public abstract ExperimentalUrlRequest build();

      public abstract Builder disableCache();

      public Builder disableConnectionMigration() {
         return this;
      }

      public abstract Builder setHttpMethod(String var1);

      public abstract Builder setPriority(int var1);

      public Builder setRequestFinishedListener(RequestFinishedInfo.Listener var1) {
         return this;
      }

      public Builder setTrafficStatsTag(int var1) {
         return this;
      }

      public Builder setTrafficStatsUid(int var1) {
         return this;
      }

      public abstract Builder setUploadDataProvider(UploadDataProvider var1, Executor var2);
   }
}
