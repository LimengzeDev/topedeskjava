package org.eclipse.paho.client.mqttv3.internal.websocket;

import java.util.prefs.AbstractPreferences;
import java.util.prefs.BackingStoreException;

public class Base64 {
   private static final Base64Encoder encoder;
   private static final Base64 instance;

   static {
      Base64 var0 = new Base64();
      instance = var0;
      encoder = var0.new Base64Encoder(var0);
   }

   public static String encode(String var0) {
      Base64Encoder var1 = encoder;
      var1.putByteArray("akey", var0.getBytes());
      return var1.getBase64String();
   }

   public static String encodeBytes(byte[] var0) {
      Base64Encoder var1 = encoder;
      var1.putByteArray("aKey", var0);
      return var1.getBase64String();
   }

   public class Base64Encoder extends AbstractPreferences {
      private String base64String;
      final Base64 this$0;

      public Base64Encoder(Base64 var1) {
         super((AbstractPreferences)null, "");
         this.this$0 = var1;
         this.base64String = null;
      }

      protected AbstractPreferences childSpi(String var1) {
         return null;
      }

      protected String[] childrenNamesSpi() throws BackingStoreException {
         return null;
      }

      protected void flushSpi() throws BackingStoreException {
      }

      public String getBase64String() {
         return this.base64String;
      }

      protected String getSpi(String var1) {
         return null;
      }

      protected String[] keysSpi() throws BackingStoreException {
         return null;
      }

      protected void putSpi(String var1, String var2) {
         this.base64String = var2;
      }

      protected void removeNodeSpi() throws BackingStoreException {
      }

      protected void removeSpi(String var1) {
      }

      protected void syncSpi() throws BackingStoreException {
      }
   }
}
