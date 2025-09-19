package io.netty.handler.ssl;

import io.netty.internal.tcnative.CertificateRequestedCallback;
import io.netty.internal.tcnative.SSL;
import java.net.Socket;
import java.security.Principal;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import javax.net.ssl.SSLException;
import javax.net.ssl.X509KeyManager;
import javax.security.auth.x500.X500Principal;

class OpenSslKeyMaterialManager {
   private static final Map<String, String> KEY_TYPES;
   static final String KEY_TYPE_DH_RSA = "DH_RSA";
   static final String KEY_TYPE_EC = "EC";
   static final String KEY_TYPE_EC_EC = "EC_EC";
   static final String KEY_TYPE_EC_RSA = "EC_RSA";
   static final String KEY_TYPE_RSA = "RSA";
   private final X509KeyManager keyManager;
   private final String password;

   static {
      HashMap var0 = new HashMap();
      KEY_TYPES = var0;
      var0.put("RSA", "RSA");
      var0.put("DHE_RSA", "RSA");
      var0.put("ECDHE_RSA", "RSA");
      var0.put("ECDHE_ECDSA", "EC");
      var0.put("ECDH_RSA", "EC_RSA");
      var0.put("ECDH_ECDSA", "EC_EC");
      var0.put("DH_RSA", "DH_RSA");
   }

   OpenSslKeyMaterialManager(X509KeyManager var1, String var2) {
      this.keyManager = var1;
      this.password = var2;
   }

   private void setKeyMaterial(long param1, String param3) throws SSLException {
      // $FF: Couldn't be decompiled
   }

   protected String chooseClientAlias(ReferenceCountedOpenSslEngine var1, String[] var2, X500Principal[] var3) {
      return this.keyManager.chooseClientAlias(var2, var3, (Socket)null);
   }

   protected String chooseServerAlias(ReferenceCountedOpenSslEngine var1, String var2) {
      return this.keyManager.chooseServerAlias(var2, (Principal[])null, (Socket)null);
   }

   CertificateRequestedCallback.KeyMaterial keyMaterial(ReferenceCountedOpenSslEngine param1, String[] param2, X500Principal[] param3) throws SSLException {
      // $FF: Couldn't be decompiled
   }

   void setKeyMaterial(ReferenceCountedOpenSslEngine var1) throws SSLException {
      long var4 = var1.sslPointer();
      String[] var7 = SSL.authenticationMethods(var4);
      HashSet var6 = new HashSet(var7.length);
      int var3 = var7.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         String var8 = var7[var2];
         var8 = (String)KEY_TYPES.get(var8);
         if (var8 != null) {
            var8 = this.chooseServerAlias(var1, var8);
            if (var8 != null && var6.add(var8)) {
               this.setKeyMaterial(var4, var8);
            }
         }
      }

   }
}
