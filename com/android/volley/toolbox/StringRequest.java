package com.android.volley.toolbox;

import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import java.io.UnsupportedEncodingException;

public class StringRequest extends Request<String> {
   private Response.Listener<String> mListener;
   private final Object mLock;

   public StringRequest(int var1, String var2, Response.Listener<String> var3, Response.ErrorListener var4) {
      super(var1, var2, var4);
      this.mLock = new Object();
      this.mListener = var3;
   }

   public StringRequest(String var1, Response.Listener<String> var2, Response.ErrorListener var3) {
      this(0, var1, var2, var3);
   }

   public void cancel() {
      // $FF: Couldn't be decompiled
   }

   protected void deliverResponse(String param1) {
      // $FF: Couldn't be decompiled
   }

   protected Response<String> parseNetworkResponse(NetworkResponse var1) {
      String var2;
      try {
         var2 = new String(var1.data, HttpHeaderParser.parseCharset(var1.headers));
      } catch (UnsupportedEncodingException var3) {
         var2 = new String(var1.data);
      }

      return Response.success(var2, HttpHeaderParser.parseCacheHeaders(var1));
   }
}
