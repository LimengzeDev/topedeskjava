package org.eclipse.paho.client.mqttv3.internal;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import org.eclipse.paho.client.mqttv3.MqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttToken;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPublish;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class CommsTokenStore {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.CommsTokenStore";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", CommsTokenStore.class.getName());
   private MqttException closedResponse = null;
   private String logContext;
   private Hashtable tokens;

   public CommsTokenStore(String var1) {
      Logger var2 = log;
      var2.setResourceName(var1);
      this.tokens = new Hashtable();
      this.logContext = var1;
      var2.fine(CLASS_NAME, "<Init>", "308");
   }

   public void clear() {
      // $FF: Couldn't be decompiled
   }

   public int count() {
      // $FF: Couldn't be decompiled
   }

   public MqttDeliveryToken[] getOutstandingDelTokens() {
      Hashtable var1 = this.tokens;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label314: {
         Enumeration var2;
         Vector var4;
         try {
            log.fine(CLASS_NAME, "getOutstandingDelTokens", "311");
            var4 = new Vector();
            var2 = this.tokens.elements();
         } catch (Throwable var34) {
            var10000 = var34;
            var10001 = false;
            break label314;
         }

         while(true) {
            try {
               if (!var2.hasMoreElements()) {
                  MqttDeliveryToken[] var36 = (MqttDeliveryToken[])var4.toArray(new MqttDeliveryToken[var4.size()]);
                  return var36;
               }
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break;
            }

            MqttToken var3;
            try {
               var3 = (MqttToken)var2.nextElement();
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break;
            }

            if (var3 != null) {
               try {
                  if (var3 instanceof MqttDeliveryToken && !var3.internalTok.isNotified()) {
                     var4.addElement(var3);
                  }
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break;
               }
            }
         }
      }

      while(true) {
         Throwable var35 = var10000;

         try {
            throw var35;
         } catch (Throwable var30) {
            var10000 = var30;
            var10001 = false;
            continue;
         }
      }
   }

   public Vector getOutstandingTokens() {
      Hashtable var1 = this.tokens;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label273: {
         Enumeration var2;
         Vector var3;
         try {
            log.fine(CLASS_NAME, "getOutstandingTokens", "312");
            var3 = new Vector();
            var2 = this.tokens.elements();
         } catch (Throwable var34) {
            var10000 = var34;
            var10001 = false;
            break label273;
         }

         while(true) {
            try {
               if (!var2.hasMoreElements()) {
                  return var3;
               }
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break;
            }

            MqttToken var4;
            try {
               var4 = (MqttToken)var2.nextElement();
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break;
            }

            if (var4 != null) {
               try {
                  var3.addElement(var4);
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break;
               }
            }
         }
      }

      while(true) {
         Throwable var35 = var10000;

         try {
            throw var35;
         } catch (Throwable var30) {
            var10000 = var30;
            var10001 = false;
            continue;
         }
      }
   }

   public MqttToken getToken(String var1) {
      return (MqttToken)this.tokens.get(var1);
   }

   public MqttToken getToken(MqttWireMessage var1) {
      String var2 = var1.getKey();
      return (MqttToken)this.tokens.get(var2);
   }

   public void open() {
      // $FF: Couldn't be decompiled
   }

   protected void quiesce(MqttException param1) {
      // $FF: Couldn't be decompiled
   }

   public MqttToken removeToken(String var1) {
      log.fine(CLASS_NAME, "removeToken", "306", new Object[]{var1});
      return var1 != null ? (MqttToken)this.tokens.remove(var1) : null;
   }

   public MqttToken removeToken(MqttWireMessage var1) {
      return var1 != null ? this.removeToken(var1.getKey()) : null;
   }

   protected MqttDeliveryToken restoreToken(MqttPublish var1) {
      Hashtable var3 = this.tokens;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label204: {
         MqttDeliveryToken var25;
         label208: {
            String var4;
            MqttDeliveryToken var27;
            label202: {
               try {
                  Integer var2 = new Integer(var1.getMessageId());
                  var4 = var2.toString();
                  if (!this.tokens.containsKey(var4)) {
                     break label202;
                  }

                  var27 = (MqttDeliveryToken)this.tokens.get(var4);
                  log.fine(CLASS_NAME, "restoreToken", "302", new Object[]{var4, var1, var27});
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label204;
               }

               var25 = var27;
               break label208;
            }

            try {
               var27 = new MqttDeliveryToken(this.logContext);
               var27.internalTok.setKey(var4);
               this.tokens.put(var4, var27);
               log.fine(CLASS_NAME, "restoreToken", "303", new Object[]{var4, var1, var27});
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label204;
            }

            var25 = var27;
         }

         label193:
         try {
            return var25;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label193;
         }
      }

      while(true) {
         Throwable var26 = var10000;

         try {
            throw var26;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   protected void saveToken(MqttToken param1, String param2) {
      // $FF: Couldn't be decompiled
   }

   protected void saveToken(MqttToken var1, MqttWireMessage var2) throws MqttException {
      Hashtable var3 = this.tokens;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label163: {
         MqttException var4;
         try {
            var4 = this.closedResponse;
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label163;
         }

         if (var4 == null) {
            label157:
            try {
               String var26 = var2.getKey();
               log.fine(CLASS_NAME, "saveToken", "300", new Object[]{var26, var2});
               this.saveToken(var1, var26);
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label157;
            }
         } else {
            label159:
            try {
               throw var4;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label159;
            }
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   public String toString() {
      String var2 = System.getProperty("line.separator", "\n");
      StringBuffer var5 = new StringBuffer();
      Hashtable var1 = this.tokens;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label192: {
         Enumeration var4;
         try {
            var4 = this.tokens.elements();
         } catch (Throwable var26) {
            var10000 = var26;
            var10001 = false;
            break label192;
         }

         while(true) {
            try {
               if (!var4.hasMoreElements()) {
                  var2 = var5.toString();
                  return var2;
               }
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break;
            }

            try {
               MqttToken var6 = (MqttToken)var4.nextElement();
               StringBuilder var3 = new StringBuilder("{");
               var3.append(var6.internalTok);
               var3.append("}");
               var3.append(var2);
               var5.append(var3.toString());
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var27 = var10000;

         try {
            throw var27;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            continue;
         }
      }
   }
}
