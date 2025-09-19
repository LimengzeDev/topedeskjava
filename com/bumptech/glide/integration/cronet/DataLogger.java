package com.bumptech.glide.integration.cronet;

import org.chromium.net.UrlResponseInfo;

public interface DataLogger {
   void logNetworkData(UrlResponseInfo var1, long var2, long var4, long var6);
}
