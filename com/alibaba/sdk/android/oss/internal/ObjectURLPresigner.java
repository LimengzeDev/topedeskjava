package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.common.HttpMethod;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSCustomSignerCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSFederationCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSFederationToken;
import com.alibaba.sdk.android.oss.common.auth.OSSPlainTextAKSKCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.HttpUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.GeneratePresignedUrlRequest;
import java.net.URI;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class ObjectURLPresigner {
   private ClientConfiguration conf;
   private OSSCredentialProvider credentialProvider;
   private URI endpoint;

   public ObjectURLPresigner(URI var1, OSSCredentialProvider var2, ClientConfiguration var3) {
      this.endpoint = var1;
      this.credentialProvider = var2;
      this.conf = var3;
   }

   public String presignConstrainedURL(GeneratePresignedUrlRequest var1) throws ClientException {
      String var6 = var1.getBucketName();
      String var3 = var1.getKey();
      String var4 = String.valueOf(DateUtil.getFixedSkewedTimeMillis() / 1000L + var1.getExpiration());
      HttpMethod var2;
      if (var1.getMethod() != null) {
         var2 = var1.getMethod();
      } else {
         var2 = HttpMethod.GET;
      }

      RequestMessage var5 = new RequestMessage();
      var5.setEndpoint(this.endpoint);
      var5.setMethod(var2);
      var5.setBucketName(var6);
      var5.setObjectKey(var3);
      var5.getHeaders().put("Date", var4);
      if (var1.getContentType() != null && !var1.getContentType().trim().equals("")) {
         var5.getHeaders().put("Content-Type", var1.getContentType());
      }

      if (var1.getContentMD5() != null && !var1.getContentMD5().trim().equals("")) {
         var5.getHeaders().put("Content-MD5", var1.getContentMD5());
      }

      if (var1.getQueryParameter() != null && var1.getQueryParameter().size() > 0) {
         Iterator var11 = var1.getQueryParameter().entrySet().iterator();

         while(var11.hasNext()) {
            Map.Entry var7 = (Map.Entry)var11.next();
            var5.getParameters().put(var7.getKey(), var7.getValue());
         }
      }

      if (var1.getProcess() != null && !var1.getProcess().trim().equals("")) {
         var5.getParameters().put("x-oss-process", var1.getProcess());
      }

      OSSFederationToken var9 = null;
      OSSCredentialProvider var12 = this.credentialProvider;
      if (var12 instanceof OSSFederationCredentialProvider) {
         var9 = ((OSSFederationCredentialProvider)var12).getValidFederationToken();
         var5.getParameters().put("security-token", var9.getSecurityToken());
         if (var9 == null) {
            throw new ClientException("Can not get a federation token!");
         }
      } else if (var12 instanceof OSSStsTokenCredentialProvider) {
         var9 = ((OSSStsTokenCredentialProvider)var12).getFederationToken();
         var5.getParameters().put("security-token", var9.getSecurityToken());
      }

      String var13 = OSSUtils.buildCanonicalString(var5);
      OSSCredentialProvider var17 = this.credentialProvider;
      String var10;
      if (!(var17 instanceof OSSFederationCredentialProvider) && !(var17 instanceof OSSStsTokenCredentialProvider)) {
         if (var17 instanceof OSSPlainTextAKSKCredentialProvider) {
            var10 = OSSUtils.sign(((OSSPlainTextAKSKCredentialProvider)var17).getAccessKeyId(), ((OSSPlainTextAKSKCredentialProvider)this.credentialProvider).getAccessKeySecret(), var13);
         } else {
            if (!(var17 instanceof OSSCustomSignerCredentialProvider)) {
               throw new ClientException("Unknown credentialProvider!");
            }

            var10 = ((OSSCustomSignerCredentialProvider)var17).signContent(var13);
         }
      } else {
         var10 = OSSUtils.sign(var9.getTempAK(), var9.getTempSK(), var13);
      }

      String var8;
      String var18;
      label54: {
         var18 = var10.split(":")[0].substring(4);
         var8 = var10.split(":")[1];
         var13 = this.endpoint.getHost();
         if (OSSUtils.isCname(var13)) {
            var10 = var13;
            if (!OSSUtils.isInCustomCnameExcludeList(var13, this.conf.getCustomCnameExcludeList())) {
               break label54;
            }
         }

         StringBuilder var14 = new StringBuilder();
         var14.append(var6);
         var14.append(".");
         var14.append(var13);
         var10 = var14.toString();
      }

      LinkedHashMap var15 = new LinkedHashMap();
      var15.put("Expires", var4);
      var15.put("OSSAccessKeyId", var18);
      var15.put("Signature", var8);
      var15.putAll(var5.getParameters());
      var13 = HttpUtil.paramToQueryString(var15, "utf-8");
      StringBuilder var16 = new StringBuilder();
      var16.append(this.endpoint.getScheme());
      var16.append("://");
      var16.append(var10);
      var16.append("/");
      var16.append(HttpUtil.urlEncode(var3, "utf-8"));
      var16.append("?");
      var16.append(var13);
      return var16.toString();
   }

   public String presignConstrainedURL(String var1, String var2, long var3) throws ClientException {
      GeneratePresignedUrlRequest var5 = new GeneratePresignedUrlRequest(var1, var2);
      var5.setExpiration(var3);
      return this.presignConstrainedURL(var5);
   }

   public String presignPublicURL(String var1, String var2) {
      String var3;
      label11: {
         String var4 = this.endpoint.getHost();
         if (OSSUtils.isCname(var4)) {
            var3 = var4;
            if (!OSSUtils.isInCustomCnameExcludeList(var4, this.conf.getCustomCnameExcludeList())) {
               break label11;
            }
         }

         StringBuilder var6 = new StringBuilder();
         var6.append(var1);
         var6.append(".");
         var6.append(var4);
         var3 = var6.toString();
      }

      StringBuilder var5 = new StringBuilder();
      var5.append(this.endpoint.getScheme());
      var5.append("://");
      var5.append(var3);
      var5.append("/");
      var5.append(HttpUtil.urlEncode(var2, "utf-8"));
      return var5.toString();
   }
}
