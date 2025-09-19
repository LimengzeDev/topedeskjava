package com.tpln.upload.s3.auth;

import com.tpln.core.utils.L;
import com.tpln.upload.s3.util.BinaryUtils;
import java.net.URL;
import java.util.Date;
import java.util.Map;

public class AWS4SignerForQueryParameterAuth extends AWS4SignerBase {
   public AWS4SignerForQueryParameterAuth(URL var1, String var2, String var3, String var4) {
      super(var1, var2, var3, var4);
   }

   public String computeSignature(Map<String, String> var1, Map<String, String> var2, String var3, String var4, String var5) {
      Date var10 = new Date();
      String var7 = this.dateTimeFormat.format(var10);
      String var9 = this.endpointUrl.getHost();
      int var6 = this.endpointUrl.getPort();
      if (var6 > -1) {
         StringBuilder var8 = new StringBuilder();
         var8.append(":");
         var8.append(Integer.toString(var6));
         var9.concat(var8.toString());
      }

      var1.put("Host", var9);
      String var18 = getCanonicalizeHeaderNames(var1);
      var9 = getCanonicalizedHeaderString(var1);
      String var12 = this.dateStampFormat.format(var10);
      StringBuilder var19 = new StringBuilder();
      var19.append(var12);
      var19.append("/");
      var19.append(this.regionName);
      var19.append("/");
      var19.append(this.serviceName);
      var19.append("/");
      var19.append("aws4_request");
      String var20 = var19.toString();
      var2.put("X-Amz-Algorithm", "AWS4-HMAC-SHA256");
      StringBuilder var11 = new StringBuilder();
      var11.append(var4);
      var11.append("/");
      var11.append(var20);
      var2.put("X-Amz-Credential", var11.toString());
      var2.put("X-Amz-Date", var7);
      var2.put("X-Amz-SignedHeaders", var18);
      var4 = getCanonicalizedQueryString(var2);
      var3 = getCanonicalRequest(this.endpointUrl, this.httpMethod, var4, var18, var9, var3);
      L.d("--------- Canonical request --------");
      L.d(var3);
      L.d("------------------------------------");
      var3 = getStringToSign("AWS4", "HMAC-SHA256", var7, var20, var3);
      L.d("--------- String to sign -----------");
      L.d(var3);
      L.d("------------------------------------");
      StringBuilder var17 = new StringBuilder();
      var17.append("AWS4");
      var17.append(var5);
      byte[] var13 = sign(var12, var17.toString().getBytes(), "HmacSHA256");
      var13 = sign(this.regionName, var13, "HmacSHA256");
      byte[] var16 = sign(var3, sign("aws4_request", sign(this.serviceName, var13, "HmacSHA256"), "HmacSHA256"), "HmacSHA256");
      StringBuilder var14 = new StringBuilder();
      var17 = new StringBuilder();
      var17.append("X-Amz-Algorithm=");
      var17.append((String)var2.get("X-Amz-Algorithm"));
      var14.append(var17.toString());
      var17 = new StringBuilder();
      var17.append("&X-Amz-Credential=");
      var17.append((String)var2.get("X-Amz-Credential"));
      var14.append(var17.toString());
      var17 = new StringBuilder();
      var17.append("&X-Amz-Date=");
      var17.append((String)var2.get("X-Amz-Date"));
      var14.append(var17.toString());
      var17 = new StringBuilder();
      var17.append("&X-Amz-Expires=");
      var17.append((String)var2.get("X-Amz-Expires"));
      var14.append(var17.toString());
      var17 = new StringBuilder();
      var17.append("&X-Amz-SignedHeaders=");
      var17.append((String)var2.get("X-Amz-SignedHeaders"));
      var14.append(var17.toString());
      StringBuilder var15 = new StringBuilder();
      var15.append("&X-Amz-Signature=");
      var15.append(BinaryUtils.toHex(var16));
      var14.append(var15.toString());
      return var14.toString();
   }
}
