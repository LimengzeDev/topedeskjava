package com.tpln.webview;

import java.net.HttpURLConnection;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

// $FF: synthetic class
public final class WebDnsUtil$$ExternalSyntheticLambda0 implements HostnameVerifier {
   public final HttpURLConnection f$0;

   // $FF: synthetic method
   public WebDnsUtil$$ExternalSyntheticLambda0(HttpURLConnection var1) {
      this.f$0 = var1;
   }

   public final boolean verify(String var1, SSLSession var2) {
      return WebDnsUtil.$r8$lambda$KdEHQ17zkkVPL6nRVJINplDaj-E(this.f$0, var1, var2);
   }
}
