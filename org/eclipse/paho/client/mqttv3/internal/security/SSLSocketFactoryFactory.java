package org.eclipse.paho.client.mqttv3.internal.security;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.Properties;
import java.util.Vector;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import org.eclipse.paho.client.mqttv3.MqttSecurityException;
import org.eclipse.paho.client.mqttv3.logging.Logger;

public class SSLSocketFactoryFactory {
   public static final String CIPHERSUITES = "com.ibm.ssl.enabledCipherSuites";
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory";
   public static final String CLIENTAUTH = "com.ibm.ssl.clientAuthentication";
   public static final String DEFAULT_PROTOCOL = "TLS";
   public static final String JSSEPROVIDER = "com.ibm.ssl.contextProvider";
   public static final String KEYSTORE = "com.ibm.ssl.keyStore";
   public static final String KEYSTOREMGR = "com.ibm.ssl.keyManager";
   public static final String KEYSTOREPROVIDER = "com.ibm.ssl.keyStoreProvider";
   public static final String KEYSTOREPWD = "com.ibm.ssl.keyStorePassword";
   public static final String KEYSTORETYPE = "com.ibm.ssl.keyStoreType";
   public static final String SSLPROTOCOL = "com.ibm.ssl.protocol";
   public static final String SYSKEYMGRALGO = "ssl.KeyManagerFactory.algorithm";
   public static final String SYSKEYSTORE = "javax.net.ssl.keyStore";
   public static final String SYSKEYSTOREPWD = "javax.net.ssl.keyStorePassword";
   public static final String SYSKEYSTORETYPE = "javax.net.ssl.keyStoreType";
   public static final String SYSTRUSTMGRALGO = "ssl.TrustManagerFactory.algorithm";
   public static final String SYSTRUSTSTORE = "javax.net.ssl.trustStore";
   public static final String SYSTRUSTSTOREPWD = "javax.net.ssl.trustStorePassword";
   public static final String SYSTRUSTSTORETYPE = "javax.net.ssl.trustStoreType";
   public static final String TRUSTSTORE = "com.ibm.ssl.trustStore";
   public static final String TRUSTSTOREMGR = "com.ibm.ssl.trustManager";
   public static final String TRUSTSTOREPROVIDER = "com.ibm.ssl.trustStoreProvider";
   public static final String TRUSTSTOREPWD = "com.ibm.ssl.trustStorePassword";
   public static final String TRUSTSTORETYPE = "com.ibm.ssl.trustStoreType";
   private static final byte[] key = new byte[]{-99, -89, -39, -128, 5, -72, -119, -100};
   private static final String[] propertyKeys = new String[]{"com.ibm.ssl.protocol", "com.ibm.ssl.contextProvider", "com.ibm.ssl.keyStore", "com.ibm.ssl.keyStorePassword", "com.ibm.ssl.keyStoreType", "com.ibm.ssl.keyStoreProvider", "com.ibm.ssl.keyManager", "com.ibm.ssl.trustStore", "com.ibm.ssl.trustStorePassword", "com.ibm.ssl.trustStoreType", "com.ibm.ssl.trustStoreProvider", "com.ibm.ssl.trustManager", "com.ibm.ssl.enabledCipherSuites", "com.ibm.ssl.clientAuthentication"};
   private static final String xorTag = "{xor}";
   private Hashtable configs;
   private Properties defaultProperties;
   private Logger logger;

   public SSLSocketFactoryFactory() {
      this.logger = null;
      this.configs = new Hashtable();
   }

   public SSLSocketFactoryFactory(Logger var1) {
      this();
      this.logger = var1;
   }

   private void checkPropertyKeys(Properties var1) throws IllegalArgumentException {
      Iterator var2 = var1.keySet().iterator();

      while(var2.hasNext()) {
         String var3 = (String)var2.next();
         if (!this.keyValid(var3)) {
            StringBuilder var4 = new StringBuilder(String.valueOf(var3));
            var4.append(" is not a valid IBM SSL property key.");
            throw new IllegalArgumentException(var4.toString());
         }
      }

   }

   private void convertPassword(Properties var1) {
      String var2 = var1.getProperty("com.ibm.ssl.keyStorePassword");
      if (var2 != null && !var2.startsWith("{xor}")) {
         var1.put("com.ibm.ssl.keyStorePassword", obfuscate(var2.toCharArray()));
      }

      var2 = var1.getProperty("com.ibm.ssl.trustStorePassword");
      if (var2 != null && !var2.startsWith("{xor}")) {
         var1.put("com.ibm.ssl.trustStorePassword", obfuscate(var2.toCharArray()));
      }

   }

   public static char[] deObfuscate(String var0) {
      if (var0 == null) {
         return null;
      } else {
         byte[] var3;
         try {
            var3 = SimpleBase64Encoder.decode(var0.substring(5));
         } catch (Exception var4) {
            return null;
         }

         for(int var1 = 0; var1 < var3.length; ++var1) {
            byte var2 = var3[var1];
            byte[] var5 = key;
            var3[var1] = (byte)((var2 ^ var5[var1 % var5.length]) & 255);
         }

         return toChar(var3);
      }
   }

   private String getProperty(String var1, String var2, String var3) {
      var1 = this.getPropertyFromConfig(var1, var2);
      if (var1 != null) {
         return var1;
      } else {
         if (var3 != null) {
            var1 = System.getProperty(var3);
         }

         return var1;
      }
   }

   private String getPropertyFromConfig(String var1, String var2) {
      Object var4 = null;
      Properties var3;
      if (var1 != null) {
         var3 = (Properties)this.configs.get(var1);
      } else {
         var3 = null;
      }

      var1 = (String)var4;
      if (var3 != null) {
         String var5 = var3.getProperty(var2);
         var1 = var5;
         if (var5 != null) {
            return var5;
         }
      }

      var3 = this.defaultProperties;
      if (var3 != null) {
         var2 = var3.getProperty(var2);
         var1 = var2;
         if (var2 != null) {
         }
      }

      return var1;
   }

   private SSLContext getSSLContext(String param1) throws MqttSecurityException {
      // $FF: Couldn't be decompiled
   }

   public static boolean isSupportedOnJVM() throws LinkageError, ExceptionInInitializerError {
      try {
         Class.forName("javax.net.ssl.SSLServerSocketFactory");
         return true;
      } catch (ClassNotFoundException var1) {
         return false;
      }
   }

   private boolean keyValid(String var1) {
      int var2 = 0;

      while(true) {
         String[] var3 = propertyKeys;
         if (var2 >= var3.length || var3[var2].equals(var1)) {
            return var2 < var3.length;
         }

         ++var2;
      }
   }

   public static String obfuscate(char[] var0) {
      if (var0 == null) {
         return null;
      } else {
         byte[] var4 = toByte(var0);

         for(int var1 = 0; var1 < var4.length; ++var1) {
            byte var2 = var4[var1];
            byte[] var3 = key;
            var4[var1] = (byte)((var2 ^ var3[var1 % var3.length]) & 255);
         }

         StringBuilder var5 = new StringBuilder("{xor}");
         var5.append(new String(SimpleBase64Encoder.encode(var4)));
         return var5.toString();
      }
   }

   public static String packCipherSuites(String[] var0) {
      String var3;
      if (var0 != null) {
         StringBuffer var2 = new StringBuffer();

         for(int var1 = 0; var1 < var0.length; ++var1) {
            var2.append(var0[var1]);
            if (var1 < var0.length - 1) {
               var2.append(',');
            }
         }

         var3 = var2.toString();
      } else {
         var3 = null;
      }

      return var3;
   }

   public static byte[] toByte(char[] var0) {
      if (var0 == null) {
         return null;
      } else {
         byte[] var4 = new byte[var0.length * 2];
         int var2 = 0;

         for(int var1 = 0; var2 < var0.length; ++var2) {
            int var3 = var1 + 1;
            var4[var1] = (byte)(var0[var2] & 255);
            var1 = var3 + 1;
            var4[var3] = (byte)(var0[var2] >> 8 & 255);
         }

         return var4;
      }
   }

   public static char[] toChar(byte[] var0) {
      if (var0 == null) {
         return null;
      } else {
         char[] var4 = new char[var0.length / 2];
         int var1 = 0;

         int var3;
         for(int var2 = 0; var1 < var0.length; var1 = var3 + 1) {
            var3 = var1 + 1;
            var4[var2] = (char)((var0[var1] & 255) + ((var0[var3] & 255) << 8));
            ++var2;
         }

         return var4;
      }
   }

   public static String[] unpackCipherSuites(String var0) {
      if (var0 == null) {
         return null;
      } else {
         Vector var3 = new Vector();
         int var1 = var0.indexOf(44);

         int var2;
         for(var2 = 0; var1 > -1; var1 = var0.indexOf(44, var2)) {
            var3.add(var0.substring(var2, var1));
            var2 = var1 + 1;
         }

         var3.add(var0.substring(var2));
         String[] var4 = new String[var3.size()];
         var3.toArray(var4);
         return var4;
      }
   }

   public SSLSocketFactory createSocketFactory(String var1) throws MqttSecurityException {
      SSLContext var3 = this.getSSLContext(var1);
      Logger var4 = this.logger;
      if (var4 != null) {
         String var2;
         if (var1 != null) {
            var2 = var1;
         } else {
            var2 = "null (broker defaults)";
         }

         if (this.getEnabledCipherSuites(var1) != null) {
            var1 = this.getProperty(var1, "com.ibm.ssl.enabledCipherSuites", (String)null);
         } else {
            var1 = "null (using platform-enabled cipher suites)";
         }

         var4.fine("org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory", "createSocketFactory", "12020", new Object[]{var2, var1});
      }

      return var3.getSocketFactory();
   }

   public boolean getClientAuthentication(String var1) {
      var1 = this.getProperty(var1, "com.ibm.ssl.clientAuthentication", (String)null);
      boolean var2;
      if (var1 != null) {
         var2 = Boolean.valueOf(var1);
      } else {
         var2 = false;
      }

      return var2;
   }

   public Properties getConfiguration(String var1) {
      Object var2;
      if (var1 == null) {
         var2 = this.defaultProperties;
      } else {
         var2 = this.configs.get(var1);
      }

      return (Properties)var2;
   }

   public String[] getEnabledCipherSuites(String var1) {
      return unpackCipherSuites(this.getProperty(var1, "com.ibm.ssl.enabledCipherSuites", (String)null));
   }

   public String getJSSEProvider(String var1) {
      return this.getProperty(var1, "com.ibm.ssl.contextProvider", (String)null);
   }

   public String getKeyManager(String var1) {
      return this.getProperty(var1, "com.ibm.ssl.keyManager", "ssl.KeyManagerFactory.algorithm");
   }

   public String getKeyStore(String var1) {
      var1 = this.getPropertyFromConfig(var1, "com.ibm.ssl.keyStore");
      return var1 != null ? var1 : System.getProperty("javax.net.ssl.keyStore");
   }

   public char[] getKeyStorePassword(String var1) {
      var1 = this.getProperty(var1, "com.ibm.ssl.keyStorePassword", "javax.net.ssl.keyStorePassword");
      char[] var2;
      if (var1 != null) {
         if (var1.startsWith("{xor}")) {
            var2 = deObfuscate(var1);
         } else {
            var2 = var1.toCharArray();
         }
      } else {
         var2 = null;
      }

      return var2;
   }

   public String getKeyStoreProvider(String var1) {
      return this.getProperty(var1, "com.ibm.ssl.keyStoreProvider", (String)null);
   }

   public String getKeyStoreType(String var1) {
      return this.getProperty(var1, "com.ibm.ssl.keyStoreType", "javax.net.ssl.keyStoreType");
   }

   public String getSSLProtocol(String var1) {
      return this.getProperty(var1, "com.ibm.ssl.protocol", (String)null);
   }

   public String getTrustManager(String var1) {
      return this.getProperty(var1, "com.ibm.ssl.trustManager", "ssl.TrustManagerFactory.algorithm");
   }

   public String getTrustStore(String var1) {
      return this.getProperty(var1, "com.ibm.ssl.trustStore", "javax.net.ssl.trustStore");
   }

   public char[] getTrustStorePassword(String var1) {
      var1 = this.getProperty(var1, "com.ibm.ssl.trustStorePassword", "javax.net.ssl.trustStorePassword");
      char[] var2;
      if (var1 != null) {
         if (var1.startsWith("{xor}")) {
            var2 = deObfuscate(var1);
         } else {
            var2 = var1.toCharArray();
         }
      } else {
         var2 = null;
      }

      return var2;
   }

   public String getTrustStoreProvider(String var1) {
      return this.getProperty(var1, "com.ibm.ssl.trustStoreProvider", (String)null);
   }

   public String getTrustStoreType(String var1) {
      return this.getProperty(var1, "com.ibm.ssl.trustStoreType", (String)null);
   }

   public void initialize(Properties var1, String var2) throws IllegalArgumentException {
      this.checkPropertyKeys(var1);
      Properties var3 = new Properties();
      var3.putAll(var1);
      this.convertPassword(var3);
      if (var2 != null) {
         this.configs.put(var2, var3);
      } else {
         this.defaultProperties = var3;
      }

   }

   public void merge(Properties var1, String var2) throws IllegalArgumentException {
      this.checkPropertyKeys(var1);
      Properties var3 = this.defaultProperties;
      if (var2 != null) {
         var3 = (Properties)this.configs.get(var2);
      }

      Properties var4 = var3;
      if (var3 == null) {
         var4 = new Properties();
      }

      this.convertPassword(var1);
      var4.putAll(var1);
      if (var2 != null) {
         this.configs.put(var2, var4);
      } else {
         this.defaultProperties = var4;
      }

   }

   public boolean remove(String var1) {
      boolean var2 = true;
      if (var1 != null) {
         if (this.configs.remove(var1) != null) {
            return var2;
         }
      } else if (this.defaultProperties != null) {
         this.defaultProperties = null;
         return var2;
      }

      var2 = false;
      return var2;
   }
}
