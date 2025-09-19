package com.alibaba.sdk.android.httpdns;

import android.text.TextUtils;
import com.alibaba.sdk.android.httpdns.exception.InitException;
import com.alibaba.sdk.android.httpdns.ranking.IPRankingBean;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

public class InitConfig {
   public static final String NOT_SET = null;
   private static final Map<String, InitConfig> configs = new ConcurrentHashMap();
   private final String mBizTags;
   private final CacheTtlChanger mCacheTtlChanger;
   private final DegradationFilter mDegradationFilter;
   private final boolean mEnableCacheIp;
   private final boolean mEnableCrashDefend;
   private final boolean mEnableDegradationLocalDns;
   private final boolean mEnableExpiredIp;
   private final boolean mEnableHttps;
   private final boolean mEnableObservable;
   private final long mExpiredThresholdMillis;
   private final List<String> mHostListWithFixedIp;
   private final List<IPRankingBean> mIPRankingList;
   private final NotUseHttpDnsFilter mNotUseHttpDnsFilter;
   private final String mRegion;
   private final boolean mResolveAfterNetworkChange;
   private final Map<String, String> mSdnsGlobalParams;
   private final int mTimeout;

   private InitConfig(Builder var1) {
      this.mEnableExpiredIp = var1.enableExpiredIp;
      this.mEnableCacheIp = var1.enableCacheIp;
      this.mExpiredThresholdMillis = var1.expiredThresholdMillis;
      this.mTimeout = var1.timeout;
      this.mEnableHttps = var1.enableHttps;
      this.mIPRankingList = var1.ipRankingList;
      this.mRegion = var1.region;
      this.mCacheTtlChanger = var1.cacheTtlChanger;
      this.mHostListWithFixedIp = var1.hostListWithFixedIp;
      this.mResolveAfterNetworkChange = var1.resolveAfterNetworkChange;
      this.mDegradationFilter = var1.degradationFilter;
      this.mNotUseHttpDnsFilter = var1.notUseHttpDnsFilter;
      this.mEnableCrashDefend = var1.enableCrashDefend;
      this.mSdnsGlobalParams = var1.sdnsGlobalParams;
      this.mEnableDegradationLocalDns = var1.enableDegradationLocalDns;
      this.mEnableObservable = var1.enableObservable;
      this.mBizTags = var1.bizTags;
   }

   // $FF: synthetic method
   InitConfig(Builder var1, Object var2) {
      this(var1);
   }

   static void addConfig(String var0, InitConfig var1) {
      configs.put(var0, var1);
   }

   public static InitConfig getInitConfig(String var0) {
      return (InitConfig)configs.get(var0);
   }

   public static void removeConfig(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         configs.remove(var0);
      } else {
         configs.clear();
      }

   }

   public String getBizTags() {
      return this.mBizTags;
   }

   public CacheTtlChanger getCacheTtlChanger() {
      return this.mCacheTtlChanger;
   }

   @Deprecated
   public DegradationFilter getDegradationFilter() {
      return this.mDegradationFilter;
   }

   public long getExpiredThresholdMillis() {
      return this.mExpiredThresholdMillis;
   }

   public List<String> getHostListWithFixedIp() {
      return this.mHostListWithFixedIp;
   }

   public List<IPRankingBean> getIPRankingList() {
      return this.mIPRankingList;
   }

   public NotUseHttpDnsFilter getNotUseHttpDnsFilter() {
      return this.mNotUseHttpDnsFilter;
   }

   public String getRegion() {
      return this.mRegion;
   }

   public Map<String, String> getSdnsGlobalParams() {
      return this.mSdnsGlobalParams;
   }

   public int getTimeout() {
      return this.mTimeout;
   }

   public boolean isEnableCacheIp() {
      return this.mEnableCacheIp;
   }

   public boolean isEnableCrashDefend() {
      return this.mEnableCrashDefend;
   }

   public boolean isEnableDegradationLocalDns() {
      return this.mEnableDegradationLocalDns;
   }

   public boolean isEnableExpiredIp() {
      return this.mEnableExpiredIp;
   }

   public boolean isEnableHttps() {
      return this.mEnableHttps;
   }

   public boolean isEnableObservable() {
      return this.mEnableObservable;
   }

   public boolean isResolveAfterNetworkChange() {
      return this.mResolveAfterNetworkChange;
   }

   public static class Builder {
      private String bizTags;
      private CacheTtlChanger cacheTtlChanger;
      private DegradationFilter degradationFilter;
      private boolean enableCacheIp = false;
      private boolean enableCrashDefend;
      private boolean enableDegradationLocalDns = false;
      private boolean enableExpiredIp = true;
      private boolean enableHttps = false;
      private boolean enableObservable;
      private long expiredThresholdMillis = 0L;
      private List<String> hostListWithFixedIp;
      private List<IPRankingBean> ipRankingList = null;
      private NotUseHttpDnsFilter notUseHttpDnsFilter;
      private String region;
      private boolean resolveAfterNetworkChange;
      private Map<String, String> sdnsGlobalParams;
      private int timeout = 2000;

      public Builder() {
         this.region = InitConfig.NOT_SET;
         this.cacheTtlChanger = null;
         this.hostListWithFixedIp = null;
         this.resolveAfterNetworkChange = true;
         this.degradationFilter = null;
         this.notUseHttpDnsFilter = null;
         this.enableCrashDefend = false;
         this.enableObservable = true;
         this.sdnsGlobalParams = null;
         this.bizTags = null;
      }

      public InitConfig build() {
         return new InitConfig(this);
      }

      public InitConfig buildFor(String var1) {
         InitConfig var2 = new InitConfig(this);
         InitConfig.addConfig(var1, var2);
         return var2;
      }

      public Builder configCacheTtlChanger(CacheTtlChanger var1) {
         this.cacheTtlChanger = var1;
         return this;
      }

      public Builder configHostWithFixedIp(List<String> var1) {
         this.hostListWithFixedIp = var1;
         return this;
      }

      public Builder enableCrashDefend(boolean var1) {
         this.enableCrashDefend = var1;
         return this;
      }

      public Builder enableObservable(boolean var1) {
         this.enableObservable = var1;
         return this;
      }

      public Builder setBizTags(List<String> var1) {
         if (var1 == null) {
            return this;
         } else if (var1.size() <= 5) {
            Pattern var3 = Pattern.compile("[^a-zA-Z0-9-]");
            StringBuilder var5 = new StringBuilder();

            int var2;
            for(var2 = 0; var2 != var1.size(); ++var2) {
               String var4 = (String)var1.get(var2);
               if (!TextUtils.isEmpty(var4)) {
                  if (var3.matcher(var4).find()) {
                     throw new InitException("tag can only contain a-z and A-Z and 0-9 and -");
                  }

                  if (var5.indexOf(var4) == -1) {
                     var5.append(var4);
                     if (var2 != var1.size() - 1) {
                        var5.append(",");
                     }
                  }
               }
            }

            var2 = var5.lastIndexOf(",");
            if (var2 == var5.length() - 1) {
               var5.deleteCharAt(var2);
            }

            if (var5.length() <= 64) {
               this.bizTags = var5.toString();
               return this;
            } else {
               throw new InitException("The length of all tags cannot be greater than 64");
            }
         } else {
            throw new InitException("The number of tags cannot be greater than 5");
         }
      }

      @Deprecated
      public Builder setDegradationFilter(DegradationFilter var1) {
         this.degradationFilter = var1;
         return this;
      }

      public Builder setEnableCacheIp(boolean var1) {
         this.enableCacheIp = var1;
         return this;
      }

      public Builder setEnableCacheIp(boolean var1, long var2) {
         this.enableCacheIp = var1;
         if (var2 >= 0L && var2 <= 31449600000L) {
            this.expiredThresholdMillis = var2;
         }

         return this;
      }

      public Builder setEnableDegradationLocalDns(boolean var1) {
         this.enableDegradationLocalDns = var1;
         return this;
      }

      public Builder setEnableExpiredIp(boolean var1) {
         this.enableExpiredIp = var1;
         return this;
      }

      public Builder setEnableHttps(boolean var1) {
         this.enableHttps = var1;
         return this;
      }

      public Builder setIPRankingList(List<IPRankingBean> var1) {
         this.ipRankingList = var1;
         return this;
      }

      public Builder setNotUseHttpDnsFilter(NotUseHttpDnsFilter var1) {
         this.notUseHttpDnsFilter = var1;
         return this;
      }

      public Builder setPreResolveAfterNetworkChanged(boolean var1) {
         this.resolveAfterNetworkChange = var1;
         return this;
      }

      public Builder setRegion(Region var1) {
         if (var1 != null) {
            this.region = var1.getRegion();
         }

         return this;
      }

      @Deprecated
      public Builder setRegion(String var1) {
         this.region = var1;
         return this;
      }

      public Builder setSdnsGlobalParams(Map<String, String> var1) {
         this.sdnsGlobalParams = var1;
         return this;
      }

      @Deprecated
      public Builder setTimeout(int var1) {
         this.timeout = var1;
         return this;
      }

      public Builder setTimeoutMillis(int var1) {
         this.timeout = var1;
         return this;
      }
   }
}
