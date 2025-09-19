package com.bumptech.glide.load.data.dns;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class DnsHttpUrlConnectionFactory implements HttpUrlConnectionFactory {
   public HttpURLConnection build(URL var1, String var2) throws IOException {
      return new DnsHttpURLConnection(var1, var2);
   }
}
