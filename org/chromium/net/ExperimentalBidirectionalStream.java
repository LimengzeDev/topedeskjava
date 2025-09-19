package org.chromium.net;

public abstract class ExperimentalBidirectionalStream extends BidirectionalStream {
   public abstract static class Builder extends BidirectionalStream.Builder {
      public abstract Builder addHeader(String var1, String var2);

      public Builder addRequestAnnotation(Object var1) {
         return this;
      }

      public abstract ExperimentalBidirectionalStream build();

      public abstract Builder delayRequestHeadersUntilFirstFlush(boolean var1);

      public abstract Builder setHttpMethod(String var1);

      public abstract Builder setPriority(int var1);

      public Builder setTrafficStatsTag(int var1) {
         return this;
      }

      public Builder setTrafficStatsUid(int var1) {
         return this;
      }
   }
}
