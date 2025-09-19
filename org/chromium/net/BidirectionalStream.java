package org.chromium.net;

import java.nio.ByteBuffer;

public abstract class BidirectionalStream {
   public abstract void cancel();

   public abstract void flush();

   public abstract boolean isDone();

   public abstract void read(ByteBuffer var1);

   public abstract void start();

   public abstract void write(ByteBuffer var1, boolean var2);

   public abstract static class Builder {
      public static final int STREAM_PRIORITY_HIGHEST = 4;
      public static final int STREAM_PRIORITY_IDLE = 0;
      public static final int STREAM_PRIORITY_LOW = 2;
      public static final int STREAM_PRIORITY_LOWEST = 1;
      public static final int STREAM_PRIORITY_MEDIUM = 3;

      public abstract Builder addHeader(String var1, String var2);

      public abstract BidirectionalStream build();

      public abstract Builder delayRequestHeadersUntilFirstFlush(boolean var1);

      public abstract Builder setHttpMethod(String var1);

      public abstract Builder setPriority(int var1);
   }

   public abstract static class Callback {
      public void onCanceled(BidirectionalStream var1, UrlResponseInfo var2) {
      }

      public abstract void onFailed(BidirectionalStream var1, UrlResponseInfo var2, CronetException var3);

      public abstract void onReadCompleted(BidirectionalStream var1, UrlResponseInfo var2, ByteBuffer var3, boolean var4);

      public abstract void onResponseHeadersReceived(BidirectionalStream var1, UrlResponseInfo var2);

      public void onResponseTrailersReceived(BidirectionalStream var1, UrlResponseInfo var2, UrlResponseInfo.HeaderBlock var3) {
      }

      public abstract void onStreamReady(BidirectionalStream var1);

      public abstract void onSucceeded(BidirectionalStream var1, UrlResponseInfo var2);

      public abstract void onWriteCompleted(BidirectionalStream var1, UrlResponseInfo var2, ByteBuffer var3, boolean var4);
   }
}
