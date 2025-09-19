package com.bumptech.glide.integration.volley;

import com.android.volley.Request;
import com.bumptech.glide.load.data.DataFetcher;
import java.io.InputStream;
import java.util.Map;

public interface VolleyRequestFactory {
   Request<byte[]> create(String var1, DataFetcher.DataCallback<? super InputStream> var2, Request.Priority var3, Map<String, String> var4);
}
