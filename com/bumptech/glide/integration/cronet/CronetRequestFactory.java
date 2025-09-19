package com.bumptech.glide.integration.cronet;

import java.util.Map;
import org.chromium.net.UrlRequest;

public interface CronetRequestFactory {
   UrlRequest.Builder newRequest(String var1, int var2, Map<String, String> var3, UrlRequest.Callback var4);
}
