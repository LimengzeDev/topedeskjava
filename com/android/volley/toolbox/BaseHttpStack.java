package com.android.volley.toolbox;

import com.android.volley.AuthFailureError;
import com.android.volley.Header;
import com.android.volley.Request;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.ProtocolVersion;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.message.BasicHeader;
import org.apache.http.message.BasicHttpResponse;
import org.apache.http.message.BasicStatusLine;

public abstract class BaseHttpStack implements HttpStack {
   public abstract HttpResponse executeRequest(Request<?> var1, Map<String, String> var2) throws IOException, AuthFailureError;

   @Deprecated
   public final org.apache.http.HttpResponse performRequest(Request<?> var1, Map<String, String> var2) throws IOException, AuthFailureError {
      HttpResponse var6 = this.executeRequest(var1, var2);
      BasicHttpResponse var7 = new BasicHttpResponse(new BasicStatusLine(new ProtocolVersion("HTTP", 1, 1), var6.getStatusCode(), ""));
      ArrayList var3 = new ArrayList();
      Iterator var4 = var6.getHeaders().iterator();

      while(var4.hasNext()) {
         Header var5 = (Header)var4.next();
         var3.add(new BasicHeader(var5.getName(), var5.getValue()));
      }

      var7.setHeaders((org.apache.http.Header[])var3.toArray(new org.apache.http.Header[0]));
      InputStream var9 = var6.getContent();
      if (var9 != null) {
         BasicHttpEntity var8 = new BasicHttpEntity();
         var8.setContent(var9);
         var8.setContentLength((long)var6.getContentLength());
         var7.setEntity(var8);
      }

      return var7;
   }
}
