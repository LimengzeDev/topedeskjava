package com.alibaba.sdk.android.oss.common.auth;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.common.utils.IOUtils;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

public class OSSAuthCredentialsProvider extends OSSFederationCredentialProvider {
   private String mAuthServerUrl;
   private AuthDecoder mDecoder;

   public OSSAuthCredentialsProvider(String var1) {
      this.mAuthServerUrl = var1;
   }

   public OSSFederationToken getFederationToken() throws ClientException {
      Exception var10000;
      label35: {
         String var2;
         AuthDecoder var3;
         boolean var10001;
         try {
            URL var1 = new URL(this.mAuthServerUrl);
            HttpURLConnection var9 = (HttpURLConnection)var1.openConnection();
            var9.setConnectTimeout(10000);
            var2 = IOUtils.readStreamAsString(var9.getInputStream(), "utf-8");
            var3 = this.mDecoder;
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label35;
         }

         String var10 = var2;
         if (var3 != null) {
            try {
               var10 = var3.decode(var2);
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label35;
            }
         }

         JSONObject var11;
         try {
            var11 = new JSONObject(var10);
            if (var11.getInt("StatusCode") == 200) {
               return new OSSFederationToken(var11.getString("AccessKeyId"), var11.getString("AccessKeySecret"), var11.getString("SecurityToken"), var11.getString("Expiration"));
            }
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label35;
         }

         try {
            var10 = var11.getString("ErrorCode");
            String var14 = var11.getString("ErrorMessage");
            StringBuilder var4 = new StringBuilder();
            var4.append("ErrorCode: ");
            var4.append(var10);
            var4.append("| ErrorMessage: ");
            var4.append(var14);
            ClientException var13 = new ClientException(var4.toString());
            throw var13;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      Exception var12 = var10000;
      throw new ClientException(var12);
   }

   public void setAuthServerUrl(String var1) {
      this.mAuthServerUrl = var1;
   }

   public void setDecoder(AuthDecoder var1) {
      this.mDecoder = var1;
   }

   public interface AuthDecoder {
      String decode(String var1);
   }
}
