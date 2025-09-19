package com.android.volley.toolbox;

import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Response;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

public class JsonObjectRequest extends JsonRequest<JSONObject> {
   public JsonObjectRequest(int var1, String var2, JSONObject var3, Response.Listener<JSONObject> var4, Response.ErrorListener var5) {
      String var6;
      if (var3 != null) {
         var6 = var3.toString();
      } else {
         var6 = null;
      }

      super(var1, var2, var6, var4, var5);
   }

   public JsonObjectRequest(String var1, Response.Listener<JSONObject> var2, Response.ErrorListener var3) {
      super(0, var1, (String)null, var2, var3);
   }

   @Deprecated
   public JsonObjectRequest(String var1, JSONObject var2, Response.Listener<JSONObject> var3, Response.ErrorListener var4) {
      byte var5;
      if (var2 == null) {
         var5 = 0;
      } else {
         var5 = 1;
      }

      String var6;
      if (var2 != null) {
         var6 = var2.toString();
      } else {
         var6 = null;
      }

      super(var5, var1, var6, var3, var4);
   }

   protected Response<JSONObject> parseNetworkResponse(NetworkResponse var1) {
      try {
         String var2 = new String(var1.data, HttpHeaderParser.parseCharset(var1.headers, "utf-8"));
         JSONObject var3 = new JSONObject(var2);
         Response var6 = Response.success(var3, HttpHeaderParser.parseCacheHeaders(var1));
         return var6;
      } catch (UnsupportedEncodingException var4) {
         return Response.error(new ParseError(var4));
      } catch (JSONException var5) {
         return Response.error(new ParseError(var5));
      }
   }
}
