package com.alibaba.sdk.android.oss.common.auth;

import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.BinaryUtil;
import java.io.UnsupportedEncodingException;
import javax.crypto.Mac;

public class HmacSHA1Signature {
   private static final String ALGORITHM = "HmacSHA1";
   private static final String DEFAULT_ENCODING = "UTF-8";
   private static final Object LOCK = new Object();
   private static final String VERSION = "1";
   private static Mac macInstance;

   private byte[] sign(byte[] param1, byte[] param2) {
      // $FF: Couldn't be decompiled
   }

   public String computeSignature(String var1, String var2) {
      OSSLog.logDebug(this.getAlgorithm(), false);
      OSSLog.logDebug(this.getVersion(), false);

      try {
         OSSLog.logDebug("sign start");
         byte[] var4 = this.sign(var1.getBytes("UTF-8"), var2.getBytes("UTF-8"));
         OSSLog.logDebug("base64 start");
         var1 = BinaryUtil.toBase64String(var4);
         return var1;
      } catch (UnsupportedEncodingException var3) {
         throw new RuntimeException("Unsupported algorithm: UTF-8");
      }
   }

   public String getAlgorithm() {
      return "HmacSHA1";
   }

   public String getVersion() {
      return "1";
   }
}
