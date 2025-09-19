package com.tpln.upload.s3.auth;

import com.tpln.core.utils.L;
import com.tpln.upload.s3.util.BinaryUtils;
import java.net.URL;
import java.util.Date;
import java.util.Map;

public class AWS4SignerForChunkedUpload extends AWS4SignerBase {
   private static final String CHUNK_SIGNATURE_HEADER = ";chunk-signature=";
   private static final String CHUNK_STRING_TO_SIGN_PREFIX = "AWS4-HMAC-SHA256-PAYLOAD";
   private static final String CLRF = "\r\n";
   private static final byte[] FINAL_CHUNK = new byte[0];
   private static final int SIGNATURE_LENGTH = 64;
   public static final String STREAMING_BODY_SHA256 = "STREAMING-AWS4-HMAC-SHA256-PAYLOAD";
   private String dateTimeStamp;
   private String lastComputedSignature;
   private String scope;
   private byte[] signingKey;

   public AWS4SignerForChunkedUpload(URL var1, String var2, String var3, String var4) {
      super(var1, var2, var3, var4);
   }

   private static long calculateChunkHeaderLength(long var0) {
      return (long)(Long.toHexString(var0).length() + 17 + 64 + 2) + var0 + (long)2;
   }

   public static long calculateChunkedContentLength(long var0, long var2) {
      if (var0 > 0L) {
         long var4 = var0 / var2;
         var0 %= var2;
         var2 = calculateChunkHeaderLength(var2);
         if (var0 > 0L) {
            var0 = calculateChunkHeaderLength(var0);
         } else {
            var0 = 0L;
         }

         return var4 * var2 + var0 + calculateChunkHeaderLength(0L);
      } else {
         throw new IllegalArgumentException("Nonnegative content length expected.");
      }
   }

   public String computeSignature(Map<String, String> var1, Map<String, String> var2, String var3, String var4, String var5) {
      Date var8 = new Date();
      String var7 = this.dateTimeFormat.format(var8);
      this.dateTimeStamp = var7;
      var1.put("x-amz-date", var7);
      String var9 = this.endpointUrl.getHost();
      int var6 = this.endpointUrl.getPort();
      if (var6 > -1) {
         StringBuilder var16 = new StringBuilder();
         var16.append(":");
         var16.append(Integer.toString(var6));
         var9.concat(var16.toString());
      }

      var1.put("Host", var9);
      var7 = getCanonicalizeHeaderNames(var1);
      String var10 = getCanonicalizedHeaderString(var1);
      String var12 = getCanonicalizedQueryString(var2);
      var12 = getCanonicalRequest(this.endpointUrl, this.httpMethod, var12, var7, var10, var3);
      L.d("--------- Canonical request --------");
      L.d(var12);
      L.d("------------------------------------");
      var10 = this.dateStampFormat.format(var8);
      StringBuilder var14 = new StringBuilder();
      var14.append(var10);
      var14.append("/");
      var14.append(this.regionName);
      var14.append("/");
      var14.append(this.serviceName);
      var14.append("/");
      var14.append("aws4_request");
      var3 = var14.toString();
      this.scope = var3;
      var12 = getStringToSign("AWS4", "HMAC-SHA256", this.dateTimeStamp, var3, var12);
      L.d("--------- String to sign -----------");
      L.d(var12);
      L.d("------------------------------------");
      var14 = new StringBuilder();
      var14.append("AWS4");
      var14.append(var5);
      byte[] var11 = sign(var10, var14.toString().getBytes(), "HmacSHA256");
      var11 = sign(this.regionName, var11, "HmacSHA256");
      var11 = sign("aws4_request", sign(this.serviceName, var11, "HmacSHA256"), "HmacSHA256");
      this.signingKey = var11;
      this.lastComputedSignature = BinaryUtils.toHex(sign(var12, var11, "HmacSHA256"));
      StringBuilder var13 = new StringBuilder();
      var13.append("Credential=");
      var13.append(var4);
      var13.append("/");
      var13.append(this.scope);
      var10 = var13.toString();
      StringBuilder var15 = new StringBuilder();
      var15.append("SignedHeaders=");
      var15.append(var7);
      var12 = var15.toString();
      var14 = new StringBuilder();
      var14.append("Signature=");
      var14.append(this.lastComputedSignature);
      var4 = var14.toString();
      var14 = new StringBuilder();
      var14.append("AWS4-HMAC-SHA256 ");
      var14.append(var10);
      var14.append(", ");
      var14.append(var12);
      var14.append(", ");
      var14.append(var4);
      return var14.toString();
   }

   public byte[] constructSignedChunk(int var1, byte[] var2) {
      byte[] var3;
      if (var1 == 0) {
         var3 = FINAL_CHUNK;
      } else {
         var3 = var2;
         if (var1 < var2.length) {
            var3 = new byte[var1];
            System.arraycopy(var2, 0, var3, 0, var1);
         }
      }

      StringBuilder var7 = new StringBuilder();
      var7.append(Integer.toHexString(var3.length));
      StringBuilder var4 = new StringBuilder();
      var4.append("AWS4-HMAC-SHA256-PAYLOAD\n");
      var4.append(this.dateTimeStamp);
      var4.append("\n");
      var4.append(this.scope);
      var4.append("\n");
      var4.append(this.lastComputedSignature);
      var4.append("\n");
      var4.append(BinaryUtils.toHex(AWS4SignerBase.hash("")));
      var4.append("\n");
      var4.append(BinaryUtils.toHex(AWS4SignerBase.hash(var3)));
      String var5 = BinaryUtils.toHex(AWS4SignerBase.sign(var4.toString(), this.signingKey, "HmacSHA256"));
      this.lastComputedSignature = var5;
      var4 = new StringBuilder();
      var4.append("");
      var4.append(";chunk-signature=");
      var4.append(var5);
      var7.append(var4.toString());
      var7.append("\r\n");

      try {
         byte[] var9 = var7.toString().getBytes("UTF-8");
         var2 = "\r\n".getBytes("UTF-8");
         byte[] var10 = new byte[var9.length + var3.length + var2.length];
         System.arraycopy(var9, 0, var10, 0, var9.length);
         System.arraycopy(var3, 0, var10, var9.length, var3.length);
         System.arraycopy(var2, 0, var10, var9.length + var3.length, var2.length);
         return var10;
      } catch (Exception var6) {
         StringBuilder var8 = new StringBuilder();
         var8.append("Unable to sign the chunked data. ");
         var8.append(var6.getMessage());
         throw new RuntimeException(var8.toString(), var6);
      }
   }
}
