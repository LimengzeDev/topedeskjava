package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.common.utils.CaseInsensitiveHashMap;
import com.alibaba.sdk.android.oss.model.OSSResult;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.zip.CheckedInputStream;
import okhttp3.Headers;
import okhttp3.Response;

public abstract class AbstractResponseParser<T extends OSSResult> implements ResponseParser {
   private CaseInsensitiveHashMap<String, String> parseResponseHeader(Response var1) {
      CaseInsensitiveHashMap var3 = new CaseInsensitiveHashMap();
      Headers var4 = var1.headers();

      for(int var2 = 0; var2 < var4.size(); ++var2) {
         var3.put(var4.name(var2), var4.value(var2));
      }

      return var3;
   }

   public static void safeCloseResponse(ResponseMessage var0) {
      try {
         var0.close();
      } catch (Exception var1) {
      }

   }

   public boolean needCloseResponse() {
      return true;
   }

   public T parse(ResponseMessage param1) throws IOException {
      // $FF: Couldn't be decompiled
   }

   abstract T parseData(ResponseMessage var1, T var2) throws Exception;

   public <Result extends OSSResult> void setCRC(Result var1, ResponseMessage var2) {
      InputStream var3 = var2.getRequest().getContent();
      if (var3 != null && var3 instanceof CheckedInputStream) {
         var1.setClientCRC(((CheckedInputStream)var3).getChecksum().getValue());
      }

      String var4 = (String)var2.getHeaders().get("x-oss-hash-crc64ecma");
      if (var4 != null) {
         var1.setServerCRC((new BigInteger(var4)).longValue());
      }

   }
}
