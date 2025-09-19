package com.sensorsdata.analytics.android.sdk.encrypt;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.util.Base64Coder;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Security;
import java.security.interfaces.ECPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

public class SensorsDataEncrypt {
   private static final int KEY_VERSION_DEFAULT = 0;
   private static final String SP_SECRET_KEY = "secret_key";
   private static final String TAG = "SensorsDataEncrypt";
   private byte[] aesKeyValue;
   private Context mContext;
   private String mEkey;
   private IPersistentSecretKey mPersistentSecretKey;
   private SecreteKey mSecreteKey;

   static {
      try {
         Security.addProvider((Provider)Class.forName("org.spongycastle.jce.provider.BouncyCastleProvider").newInstance());
      } catch (Exception var1) {
         SALog.printStackTrace(var1);
      }

   }

   public SensorsDataEncrypt(Context var1, IPersistentSecretKey var2) {
      this.mPersistentSecretKey = var2;
      this.mContext = var1;
   }

   private String aesEncrypt(byte[] var1, String var2) {
      try {
         Random var4 = new Random();
         byte[] var3 = new byte[16];
         var4.nextBytes(var3);
         byte[] var10 = this.gzipEventData(var2);
         SecretKeySpec var11 = new SecretKeySpec(var1, "AES");
         Cipher var7 = Cipher.getInstance("AES/CBC/PKCS5Padding");
         IvParameterSpec var5 = new IvParameterSpec(var3);
         var7.init(1, var11, var5);
         var10 = var7.doFinal(var10);
         ByteBuffer var8 = ByteBuffer.allocate(16 + var10.length);
         var8.put(var3);
         var8.put(var10);
         String var9 = new String(Base64Coder.encode(var8.array()));
         return var9;
      } catch (Exception var6) {
         SALog.printStackTrace(var6);
         return null;
      }
   }

   private void generateAESKey(SecreteKey var1) throws NoSuchAlgorithmException {
      if (TextUtils.isEmpty(this.mEkey) || this.aesKeyValue == null) {
         KeyGenerator var2 = KeyGenerator.getInstance("AES");
         var2.init(128);
         this.aesKeyValue = var2.generateKey().getEncoded();
         this.mEkey = this.publicKeyEncrypt(this.parsePublicKey(var1.key), this.parseType(var1.key), this.aesKeyValue);
      }

   }

   private byte[] gzipEventData(String param1) {
      // $FF: Couldn't be decompiled
   }

   public static boolean isECEncrypt() {
      try {
         Class.forName("org.spongycastle.jce.provider.BouncyCastleProvider");
         return true;
      } catch (Exception var1) {
         SALog.printStackTrace(var1);
         return false;
      }
   }

   private boolean isSecretKeyNull(SecreteKey var1) {
      boolean var2;
      if (var1 != null && !TextUtils.isEmpty(var1.key) && var1.version != 0) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private SecreteKey loadSecretKey() throws JSONException {
      return this.mPersistentSecretKey != null ? this.readAppKey() : this.readLocalKey();
   }

   private String parsePublicKey(String param1) {
      // $FF: Couldn't be decompiled
   }

   private String parseType(String param1) {
      // $FF: Couldn't be decompiled
   }

   private String publicKeyEncrypt(String var1, String var2, byte[] var3) {
      if (TextUtils.isEmpty(var1)) {
         SALog.i("SensorsDataEncrypt", "PublicKey is null.");
         return null;
      } else {
         Exception var10000;
         label72: {
            byte[] var15;
            Cipher var16;
            boolean var10001;
            label64: {
               X509EncodedKeySpec var7;
               try {
                  var15 = Base64Coder.decode(var1);
                  var7 = new X509EncodedKeySpec(var15);
                  if ("EC".equals(var2)) {
                     ECPublicKey var18 = (ECPublicKey)KeyFactory.getInstance("EC", "SC").generatePublic(var7);
                     var16 = Cipher.getInstance("ECIES", "SC");
                     var16.init(1, var18);
                     break label64;
                  }
               } catch (Exception var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label72;
               }

               try {
                  PublicKey var17 = KeyFactory.getInstance("RSA").generatePublic(var7);
                  var16 = Cipher.getInstance("RSA/None/PKCS1Padding");
                  var16.init(1, var17);
               } catch (Exception var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label72;
               }
            }

            int var5;
            ByteArrayOutputStream var21;
            try {
               var5 = var3.length;
               var21 = new ByteArrayOutputStream();
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label72;
            }

            int var4 = 0;

            while(true) {
               int var6 = var5 - var4;
               if (var6 <= 0) {
                  try {
                     var15 = var21.toByteArray();
                     var21.close();
                     var1 = new String(Base64Coder.encode(var15));
                     return var1;
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break;
                  }
               }

               byte[] var20;
               if (var6 > 245) {
                  try {
                     var20 = var16.doFinal(var3, var4, 245);
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                     break;
                  }
               } else {
                  try {
                     var20 = var16.doFinal(var3, var4, var6);
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  var21.write(var20, 0, var20.length);
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break;
               }

               var4 += 245;
            }
         }

         Exception var19 = var10000;
         SALog.printStackTrace(var19);
         return null;
      }
   }

   private SecreteKey readAppKey() {
      SecreteKey var3 = this.mPersistentSecretKey.loadSecretKey();
      int var1;
      String var2;
      if (var3 != null) {
         var2 = var3.key;
         var1 = var3.version;
      } else {
         var2 = null;
         var1 = 0;
      }

      StringBuilder var4 = new StringBuilder();
      var4.append("readAppKey [key = ");
      var4.append(var2);
      var4.append(" ,v = ");
      var4.append(var1);
      var4.append("]");
      SALog.i("SensorsDataEncrypt", var4.toString());
      return new SecreteKey(var2, var1);
   }

   private SecreteKey readLocalKey() throws JSONException {
      String var3 = SensorsDataUtils.getSharedPreferences(this.mContext).getString("secret_key", "");
      boolean var2 = TextUtils.isEmpty(var3);
      int var1 = 0;
      if (!var2) {
         JSONObject var4 = new JSONObject(var3);
         var3 = var4.optString("key", "");
         var1 = var4.optInt("version", 0);
      } else {
         var3 = null;
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("readLocalKey [key = ");
      var5.append(var3);
      var5.append(" ,v = ");
      var5.append(var1);
      var5.append("]");
      SALog.i("SensorsDataEncrypt", var5.toString());
      return new SecreteKey(var3, var1);
   }

   private void saveLocalSecretKey(String var1) {
      SharedPreferences.Editor var2 = SensorsDataUtils.getSharedPreferences(this.mContext).edit();
      var2.putString("secret_key", var1);
      var2.apply();
   }

   public String checkPublicSecretKey(String param1, String param2) {
      // $FF: Couldn't be decompiled
   }

   public JSONObject encryptTrackData(JSONObject var1) {
      try {
         if (this.isSecretKeyNull(this.mSecreteKey)) {
            SecreteKey var2 = this.loadSecretKey();
            this.mSecreteKey = var2;
            if (this.isSecretKeyNull(var2)) {
               return var1;
            }
         }

         this.generateAESKey(this.mSecreteKey);
         if (TextUtils.isEmpty(this.mEkey)) {
            return var1;
         } else {
            String var3 = this.aesEncrypt(this.aesKeyValue, var1.toString());
            JSONObject var5 = new JSONObject();
            var5.put("ekey", this.mEkey);
            var5.put("pkv", this.mSecreteKey.version);
            var5.put("payloads", var3);
            return var5;
         }
      } catch (Exception var4) {
         SALog.printStackTrace(var4);
         return var1;
      }
   }

   public boolean isPublicSecretKeyNull() {
      try {
         boolean var1 = TextUtils.isEmpty(this.loadSecretKey().key);
         return var1;
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
         return true;
      }
   }

   public void saveSecretKey(String var1, int var2) {
      Exception var10000;
      label27: {
         boolean var10001;
         SecreteKey var3;
         IPersistentSecretKey var8;
         try {
            var3 = new SecreteKey(var1, var2);
            StringBuilder var4 = new StringBuilder();
            var4.append("[saveSecretKey] publicKey = ");
            var4.append(var1);
            var4.append(" ,v = ");
            var4.append(var2);
            SALog.i("SensorsDataEncrypt", var4.toString());
            var8 = this.mPersistentSecretKey;
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label27;
         }

         if (var8 != null) {
            try {
               var8.saveSecretKey(var3);
               this.saveLocalSecretKey("");
               return;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
            }
         } else {
            try {
               this.saveLocalSecretKey(var3.toString());
               return;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
            }
         }
      }

      Exception var9 = var10000;
      SALog.printStackTrace(var9);
   }
}
