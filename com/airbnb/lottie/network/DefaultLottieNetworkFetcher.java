package com.airbnb.lottie.network;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class DefaultLottieNetworkFetcher implements LottieNetworkFetcher {
   public LottieFetchResult fetchSync(String var1) throws IOException {
      HttpURLConnection var2 = (HttpURLConnection)(new URL(var1)).openConnection();
      var2.setRequestMethod("GET");
      var2.connect();
      return new DefaultLottieFetchResult(var2);
   }
}
