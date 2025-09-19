package com.tpln.upload.s3.auth;

import com.tpln.core.utils.L;
import com.tpln.upload.s3.util.BinaryUtils;
import java.net.URL;
import java.util.Date;
import java.util.Map;

public class AWS4SignerForAuthorizationHeader extends AWS4SignerBase {
   public AWS4SignerForAuthorizationHeader(URL var1, String var2, String var3, String var4) {
      super(var1, var2, var3, var4);
   }

   public String computeSignature(Map<String, String> var1, Map<String, String> var2, String var3, String var4, String var5) {
      Date var9 = new Date();
      String var8 = this.dateTimeFormat.format(var9);
      var1.put("x-amz-date", var8);
      String var10 = this.endpointUrl.getHost();
      int var6 = this.endpointUrl.getPort();
      if (var6 > -1) {
         StringBuilder var7 = new StringBuilder();
         var7.append(":");
         var7.append(Integer.toString(var6));
         var10.concat(var7.toString());
      }

      var1.put("Host", var10);
      String var18 = getCanonicalizeHeaderNames(var1);
      String var11 = getCanonicalizedHeaderString(var1);
      String var13 = getCanonicalizedQueryString(var2);
      var3 = getCanonicalRequest(this.endpointUrl, this.httpMethod, var13, var18, var11, var3);
      L.d("--------- Canonical request --------");
      L.d(var3);
      L.d("------------------------------------");
      var13 = this.dateStampFormat.format(var9);
      StringBuilder var12 = new StringBuilder();
      var12.append(var13);
      var12.append("/");
      var12.append(this.regionName);
      var12.append("/");
      var12.append(this.serviceName);
      var12.append("/");
      var12.append("aws4_request");
      var11 = var12.toString();
      var3 = getStringToSign("AWS4", "HMAC-SHA256", var8, var11, var3);
      L.d("--------- String to sign -----------");
      L.d(var3);
      L.d("------------------------------------");
      StringBuilder var19 = new StringBuilder();
      var19.append("AWS4");
      var19.append(var5);
      byte[] var14 = sign(var13, var19.toString().getBytes(), "HmacSHA256");
      var14 = sign(this.regionName, var14, "HmacSHA256");
      var14 = sign(var3, sign("aws4_request", sign(this.serviceName, var14, "HmacSHA256"), "HmacSHA256"), "HmacSHA256");
      StringBuilder var15 = new StringBuilder();
      var15.append("Credential=");
      var15.append(var4);
      var15.append("/");
      var15.append(var11);
      var11 = var15.toString();
      var15 = new StringBuilder();
      var15.append("SignedHeaders=");
      var15.append(var18);
      var3 = var15.toString();
      StringBuilder var17 = new StringBuilder();
      var17.append("Signature=");
      var17.append(BinaryUtils.toHex(var14));
      var4 = var17.toString();
      StringBuilder var16 = new StringBuilder();
      var16.append("AWS4-HMAC-SHA256 ");
      var16.append(var11);
      var16.append(", ");
      var16.append(var3);
      var16.append(", ");
      var16.append(var4);
      return var16.toString();
   }
}
