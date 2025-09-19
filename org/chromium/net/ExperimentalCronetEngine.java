package org.chromium.net;

import android.content.Context;
import java.io.IOException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;
import java.util.Set;
import java.util.concurrent.Executor;

public abstract class ExperimentalCronetEngine extends CronetEngine {
   public static final int CONNECTION_METRIC_UNKNOWN = -1;
   public static final int EFFECTIVE_CONNECTION_TYPE_2G = 3;
   public static final int EFFECTIVE_CONNECTION_TYPE_3G = 4;
   public static final int EFFECTIVE_CONNECTION_TYPE_4G = 5;
   public static final int EFFECTIVE_CONNECTION_TYPE_OFFLINE = 1;
   public static final int EFFECTIVE_CONNECTION_TYPE_SLOW_2G = 2;
   public static final int EFFECTIVE_CONNECTION_TYPE_UNKNOWN = 0;

   public void addRequestFinishedListener(RequestFinishedInfo.Listener var1) {
   }

   public void addRttListener(NetworkQualityRttListener var1) {
   }

   public void addThroughputListener(NetworkQualityThroughputListener var1) {
   }

   public void configureNetworkQualityEstimatorForTesting(boolean var1, boolean var2, boolean var3) {
   }

   public int getDownstreamThroughputKbps() {
      return -1;
   }

   public int getEffectiveConnectionType() {
      return 0;
   }

   public int getHttpRttMs() {
      return -1;
   }

   public int getTransportRttMs() {
      return -1;
   }

   public abstract ExperimentalBidirectionalStream.Builder newBidirectionalStreamBuilder(String var1, BidirectionalStream.Callback var2, Executor var3);

   public abstract ExperimentalUrlRequest.Builder newUrlRequestBuilder(String var1, UrlRequest.Callback var2, Executor var3);

   public URLConnection openConnection(URL var1, Proxy var2) throws IOException {
      return var1.openConnection(var2);
   }

   public void removeRequestFinishedListener(RequestFinishedInfo.Listener var1) {
   }

   public void removeRttListener(NetworkQualityRttListener var1) {
   }

   public void removeThroughputListener(NetworkQualityThroughputListener var1) {
   }

   public void startNetLogToDisk(String var1, boolean var2, int var3) {
   }

   public static class Builder extends CronetEngine.Builder {
      public Builder(Context var1) {
         super(var1);
      }

      public Builder(ICronetEngineBuilder var1) {
         super(var1);
      }

      public Builder addPublicKeyPins(String var1, Set<byte[]> var2, boolean var3, Date var4) {
         super.addPublicKeyPins(var1, var2, var3, var4);
         return this;
      }

      public Builder addQuicHint(String var1, int var2, int var3) {
         super.addQuicHint(var1, var2, var3);
         return this;
      }

      public ExperimentalCronetEngine build() {
         return this.mBuilderDelegate.build();
      }

      public Builder enableHttp2(boolean var1) {
         super.enableHttp2(var1);
         return this;
      }

      public Builder enableHttpCache(int var1, long var2) {
         super.enableHttpCache(var1, var2);
         return this;
      }

      public Builder enableNetworkQualityEstimator(boolean var1) {
         this.mBuilderDelegate.enableNetworkQualityEstimator(var1);
         return this;
      }

      public Builder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean var1) {
         super.enablePublicKeyPinningBypassForLocalTrustAnchors(var1);
         return this;
      }

      public Builder enableQuic(boolean var1) {
         super.enableQuic(var1);
         return this;
      }

      public Builder enableSdch(boolean var1) {
         return this;
      }

      public ICronetEngineBuilder getBuilderDelegate() {
         return this.mBuilderDelegate;
      }

      public Builder setExperimentalOptions(String var1) {
         this.mBuilderDelegate.setExperimentalOptions(var1);
         return this;
      }

      public Builder setLibraryLoader(CronetEngine.LibraryLoader var1) {
         super.setLibraryLoader(var1);
         return this;
      }

      public Builder setStoragePath(String var1) {
         super.setStoragePath(var1);
         return this;
      }

      public Builder setThreadPriority(int var1) {
         this.mBuilderDelegate.setThreadPriority(var1);
         return this;
      }

      public Builder setUserAgent(String var1) {
         super.setUserAgent(var1);
         return this;
      }
   }
}
