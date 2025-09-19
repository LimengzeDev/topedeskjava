package com.android.volley.toolbox;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.conn.ConnectTimeoutException;

class AdaptedHttpStack extends BaseHttpStack {
   private final HttpStack mHttpStack;

   AdaptedHttpStack(HttpStack var1) {
      this.mHttpStack = var1;
   }

   public HttpResponse executeRequest(Request<?> var1, Map<String, String> var2) throws IOException, AuthFailureError {
      org.apache.http.HttpResponse var8;
      try {
         var8 = this.mHttpStack.performRequest(var1, var2);
      } catch (ConnectTimeoutException var10) {
         throw new SocketTimeoutException(var10.getMessage());
      }

      int var5 = var8.getStatusLine().getStatusCode();
      Header[] var9 = var8.getAllHeaders();
      ArrayList var13 = new ArrayList(var9.length);
      int var4 = var9.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         Header var11 = var9[var3];
         var13.add(new com.android.volley.Header(var11.getName(), var11.getValue()));
      }

      if (var8.getEntity() == null) {
         return new HttpResponse(var5, var13);
      } else {
         long var6 = var8.getEntity().getContentLength();
         if ((long)((int)var6) == var6) {
            return new HttpResponse(var5, var13, (int)var8.getEntity().getContentLength(), var8.getEntity().getContent());
         } else {
            StringBuilder var12 = new StringBuilder();
            var12.append("Response too large: ");
            var12.append(var6);
            throw new IOException(var12.toString());
         }
      }
   }
}
