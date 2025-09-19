package org.eclipse.paho.android.service;

import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttAsyncClient;
import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttSecurityException;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;

class MqttTokenAndroid implements IMqttToken {
   private MqttAndroidClient client;
   private IMqttToken delegate;
   private volatile boolean isComplete;
   private volatile MqttException lastException;
   private IMqttActionListener listener;
   private MqttException pendingException;
   private String[] topics;
   private Object userContext;
   private Object waitObject;

   MqttTokenAndroid(MqttAndroidClient var1, Object var2, IMqttActionListener var3) {
      this(var1, var2, var3, (String[])null);
   }

   MqttTokenAndroid(MqttAndroidClient var1, Object var2, IMqttActionListener var3, String[] var4) {
      this.waitObject = new Object();
      this.client = var1;
      this.userContext = var2;
      this.listener = var3;
      this.topics = var4;
   }

   public IMqttActionListener getActionCallback() {
      return this.listener;
   }

   public IMqttAsyncClient getClient() {
      return this.client;
   }

   public MqttException getException() {
      return this.lastException;
   }

   public int[] getGrantedQos() {
      return this.delegate.getGrantedQos();
   }

   public int getMessageId() {
      IMqttToken var2 = this.delegate;
      int var1;
      if (var2 != null) {
         var1 = var2.getMessageId();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public MqttWireMessage getResponse() {
      return this.delegate.getResponse();
   }

   public boolean getSessionPresent() {
      return this.delegate.getSessionPresent();
   }

   public String[] getTopics() {
      return this.topics;
   }

   public Object getUserContext() {
      return this.userContext;
   }

   public boolean isComplete() {
      return this.isComplete;
   }

   void notifyComplete() {
      Object var1 = this.waitObject;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label176: {
         IMqttActionListener var2;
         try {
            this.isComplete = true;
            this.waitObject.notifyAll();
            var2 = this.listener;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label176;
         }

         if (var2 != null) {
            try {
               var2.onSuccess(this);
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label176;
            }
         }

         label165:
         try {
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label165;
         }
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   void notifyFailure(Throwable var1) {
      Object var2 = this.waitObject;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label488: {
         label481: {
            try {
               this.isComplete = true;
               if (var1 instanceof MqttException) {
                  this.pendingException = (MqttException)var1;
                  break label481;
               }
            } catch (Throwable var59) {
               var10000 = var59;
               var10001 = false;
               break label488;
            }

            try {
               MqttException var3 = new MqttException(var1);
               this.pendingException = var3;
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label488;
            }
         }

         try {
            this.waitObject.notifyAll();
            if (var1 instanceof MqttException) {
               this.lastException = (MqttException)var1;
            }
         } catch (Throwable var57) {
            var10000 = var57;
            var10001 = false;
            break label488;
         }

         IMqttActionListener var60;
         try {
            var60 = this.listener;
         } catch (Throwable var56) {
            var10000 = var56;
            var10001 = false;
            break label488;
         }

         if (var60 != null) {
            try {
               var60.onFailure(this, var1);
            } catch (Throwable var55) {
               var10000 = var55;
               var10001 = false;
               break label488;
            }
         }

         label462:
         try {
            return;
         } catch (Throwable var54) {
            var10000 = var54;
            var10001 = false;
            break label462;
         }
      }

      while(true) {
         var1 = var10000;

         try {
            throw var1;
         } catch (Throwable var53) {
            var10000 = var53;
            var10001 = false;
            continue;
         }
      }
   }

   public void setActionCallback(IMqttActionListener var1) {
      this.listener = var1;
   }

   void setComplete(boolean var1) {
      this.isComplete = var1;
   }

   void setDelegate(IMqttToken var1) {
      this.delegate = var1;
   }

   void setException(MqttException var1) {
      this.lastException = var1;
   }

   public void setUserContext(Object var1) {
      this.userContext = var1;
   }

   public void waitForCompletion() throws MqttException, MqttSecurityException {
      Object var1 = this.waitObject;
      synchronized(var1){}

      label157: {
         Throwable var10000;
         boolean var10001;
         label158: {
            try {
               try {
                  this.waitObject.wait();
               } catch (InterruptedException var17) {
               }
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               break label158;
            }

            label146:
            try {
               break label157;
            } catch (Throwable var16) {
               var10000 = var16;
               var10001 = false;
               break label146;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               continue;
            }
         }
      }

      MqttException var19 = this.pendingException;
      if (var19 != null) {
         throw var19;
      }
   }

   public void waitForCompletion(long var1) throws MqttException, MqttSecurityException {
      Object var3 = this.waitObject;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label380: {
         try {
            try {
               this.waitObject.wait(var1);
            } catch (InterruptedException var52) {
            }
         } catch (Throwable var53) {
            var10000 = var53;
            var10001 = false;
            break label380;
         }

         MqttException var4;
         label368: {
            try {
               if (this.isComplete) {
                  var4 = this.pendingException;
                  break label368;
               }
            } catch (Throwable var51) {
               var10000 = var51;
               var10001 = false;
               break label380;
            }

            try {
               var4 = new MqttException(32000);
               throw var4;
            } catch (Throwable var50) {
               var10000 = var50;
               var10001 = false;
               break label380;
            }
         }

         if (var4 == null) {
            label356:
            try {
               return;
            } catch (Throwable var48) {
               var10000 = var48;
               var10001 = false;
               break label356;
            }
         } else {
            label358:
            try {
               throw var4;
            } catch (Throwable var49) {
               var10000 = var49;
               var10001 = false;
               break label358;
            }
         }
      }

      while(true) {
         Throwable var54 = var10000;

         try {
            throw var54;
         } catch (Throwable var47) {
            var10000 = var47;
            var10001 = false;
            continue;
         }
      }
   }
}
