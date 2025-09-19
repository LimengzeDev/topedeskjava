package io.netty.handler.ssl.util;

import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.PlatformDependent;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.Provider;
import java.util.Objects;
import javax.net.ssl.ManagerFactoryParameters;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.TrustManagerFactorySpi;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509TrustManager;

public abstract class SimpleTrustManagerFactory extends TrustManagerFactory {
   private static final FastThreadLocal<SimpleTrustManagerFactorySpi> CURRENT_SPI = new FastThreadLocal<SimpleTrustManagerFactorySpi>() {
      protected SimpleTrustManagerFactorySpi initialValue() {
         return new SimpleTrustManagerFactorySpi();
      }
   };
   private static final Provider PROVIDER = new Provider("", 0.0, "") {
      private static final long serialVersionUID = -2680540247105807895L;
   };

   protected SimpleTrustManagerFactory() {
      this("");
   }

   protected SimpleTrustManagerFactory(String var1) {
      FastThreadLocal var2 = CURRENT_SPI;
      super((TrustManagerFactorySpi)var2.get(), PROVIDER, var1);
      ((SimpleTrustManagerFactorySpi)var2.get()).init(this);
      var2.remove();
      Objects.requireNonNull(var1, "name");
   }

   protected abstract TrustManager[] engineGetTrustManagers();

   protected abstract void engineInit(KeyStore var1) throws Exception;

   protected abstract void engineInit(ManagerFactoryParameters var1) throws Exception;

   static final class SimpleTrustManagerFactorySpi extends TrustManagerFactorySpi {
      private SimpleTrustManagerFactory parent;
      private volatile TrustManager[] trustManagers;

      protected TrustManager[] engineGetTrustManagers() {
         TrustManager[] var3 = this.trustManagers;
         TrustManager[] var2 = var3;
         if (var3 == null) {
            var2 = this.parent.engineGetTrustManagers();
            if (PlatformDependent.javaVersion() >= 7) {
               for(int var1 = 0; var1 < var2.length; ++var1) {
                  TrustManager var4 = var2[var1];
                  if (var4 instanceof X509TrustManager && !(var4 instanceof X509ExtendedTrustManager)) {
                     var2[var1] = new X509TrustManagerWrapper((X509TrustManager)var4);
                  }
               }
            }

            this.trustManagers = var2;
         }

         return (TrustManager[])var2.clone();
      }

      protected void engineInit(KeyStore var1) throws KeyStoreException {
         try {
            this.parent.engineInit(var1);
         } catch (KeyStoreException var2) {
            throw var2;
         } catch (Exception var3) {
            throw new KeyStoreException(var3);
         }
      }

      protected void engineInit(ManagerFactoryParameters var1) throws InvalidAlgorithmParameterException {
         try {
            this.parent.engineInit(var1);
         } catch (InvalidAlgorithmParameterException var2) {
            throw var2;
         } catch (Exception var3) {
            throw new InvalidAlgorithmParameterException(var3);
         }
      }

      void init(SimpleTrustManagerFactory var1) {
         this.parent = var1;
      }
   }
}
