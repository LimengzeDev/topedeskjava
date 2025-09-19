package com.airbnb.lottie;

public class Lottie {
   private Lottie() {
   }

   public static void initialize(LottieConfig var0) {
      L.setFetcher(var0.networkFetcher);
      L.setCacheProvider(var0.cacheProvider);
      L.setTraceEnabled(var0.enableSystraceMarkers);
   }
}
