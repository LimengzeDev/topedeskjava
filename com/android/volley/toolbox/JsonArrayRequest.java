package com.android.volley.toolbox;

import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Response;
import java.io.UnsupportedEncodingException;
import org.json.JSONArray;
import org.json.JSONException;

public class JsonArrayRequest extends JsonRequest<JSONArray> {
   public JsonArrayRequest(int var1, String var2, JSONArray var3, Response.Listener<JSONArray> var4, Response.ErrorListener var5) {
      String var6;
      if (var3 != null) {
         var6 = var3.toString();
      } else {
         var6 = null;
      }

      super(var1, var2, var6, var4, var5);
   }

   public JsonArrayRequest(String var1, Response.Listener<JSONArray> var2, Response.ErrorListener var3) {
      super(0, var1, (String)null, var2, var3);
   }

   protected Response<JSONArray> parseNetworkResponse(NetworkResponse var1) {
      try {
         String var2 = new String(var1.data, HttpHeaderParser.parseCharset(var1.headers, "utf-8"));
         JSONArray var3 = new JSONArray(var2);
         Response var6 = Response.success(var3, HttpHeaderParser.parseCacheHeaders(var1));
         return var6;
      } catch (UnsupportedEncodingException var4) {
         return Response.error(new ParseError(var4));
      } catch (JSONException var5) {
         return Response.error(new ParseError(var5));
      }
   }
}
