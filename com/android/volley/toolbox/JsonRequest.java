package com.android.volley.toolbox;

import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyLog;
import java.io.UnsupportedEncodingException;

public abstract class JsonRequest<T> extends Request<T> {
   protected static final String PROTOCOL_CHARSET = "utf-8";
   private static final String PROTOCOL_CONTENT_TYPE = String.format("application/json; charset=%s", "utf-8");
   private Response.Listener<T> mListener;
   private final Object mLock;
   private final String mRequestBody;

   public JsonRequest(int var1, String var2, String var3, Response.Listener<T> var4, Response.ErrorListener var5) {
      super(var1, var2, var5);
      this.mLock = new Object();
      this.mListener = var4;
      this.mRequestBody = var3;
   }

   @Deprecated
   public JsonRequest(String var1, String var2, Response.Listener<T> var3, Response.ErrorListener var4) {
      this(-1, var1, var2, var3, var4);
   }

   public void cancel() {
      // $FF: Couldn't be decompiled
   }

   protected void deliverResponse(T param1) {
      // $FF: Couldn't be decompiled
   }

   public byte[] getBody() {
      byte[] var1 = null;

      label28: {
         boolean var10001;
         String var2;
         try {
            var2 = this.mRequestBody;
         } catch (UnsupportedEncodingException var4) {
            var10001 = false;
            break label28;
         }

         if (var2 == null) {
            return var1;
         }

         try {
            var1 = var2.getBytes("utf-8");
            return var1;
         } catch (UnsupportedEncodingException var3) {
            var10001 = false;
         }
      }

      VolleyLog.wtf("Unsupported Encoding while trying to get the bytes of %s using %s", this.mRequestBody, "utf-8");
      return null;
   }

   public String getBodyContentType() {
      return PROTOCOL_CONTENT_TYPE;
   }

   @Deprecated
   public byte[] getPostBody() {
      return this.getBody();
   }

   @Deprecated
   public String getPostBodyContentType() {
      return this.getBodyContentType();
   }

   protected abstract Response<T> parseNetworkResponse(NetworkResponse var1);
}
