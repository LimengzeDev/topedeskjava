package org.eclipse.paho.client.mqttv3.internal;

import java.io.EOFException;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;
import java.util.Vector;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.MqttClientPersistence;
import org.eclipse.paho.client.mqttv3.MqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttPersistable;
import org.eclipse.paho.client.mqttv3.MqttPersistenceException;
import org.eclipse.paho.client.mqttv3.MqttPingSender;
import org.eclipse.paho.client.mqttv3.MqttToken;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttAck;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPingReq;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPubAck;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPubComp;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPubRec;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPubRel;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPublish;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class ClientState {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.ClientState";
   private static final int MAX_MSG_ID = 65535;
   private static final int MIN_MSG_ID = 1;
   private static final String PERSISTENCE_CONFIRMED_PREFIX = "sc-";
   private static final String PERSISTENCE_RECEIVED_PREFIX = "r-";
   private static final String PERSISTENCE_SENT_BUFFERED_PREFIX = "sb-";
   private static final String PERSISTENCE_SENT_PREFIX = "s-";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", ClientState.class.getName());
   private int actualInFlight = 0;
   private CommsCallback callback = null;
   private boolean cleanSession;
   private ClientComms clientComms = null;
   private boolean connected = false;
   private int inFlightPubRels = 0;
   private Hashtable inUseMsgIds;
   private Hashtable inboundQoS2 = null;
   private long keepAlive;
   private long lastInboundActivity = 0L;
   private long lastOutboundActivity = 0L;
   private long lastPing = 0L;
   private int maxInflight = 0;
   private int nextMsgId = 0;
   private Hashtable outboundQoS0 = null;
   private Hashtable outboundQoS1 = null;
   private Hashtable outboundQoS2 = null;
   private volatile Vector pendingFlows;
   private volatile Vector pendingMessages;
   private MqttClientPersistence persistence;
   private MqttWireMessage pingCommand;
   private int pingOutstanding = 0;
   private Object pingOutstandingLock = new Object();
   private MqttPingSender pingSender = null;
   private Object queueLock = new Object();
   private Object quiesceLock = new Object();
   private boolean quiescing = false;
   private CommsTokenStore tokenStore;

   protected ClientState(MqttClientPersistence var1, CommsTokenStore var2, CommsCallback var3, ClientComms var4, MqttPingSender var5) throws MqttException {
      Logger var6 = log;
      var6.setResourceName(var4.getClient().getClientId());
      var6.finer(CLASS_NAME, "<Init>", "");
      this.inUseMsgIds = new Hashtable();
      this.pendingFlows = new Vector();
      this.outboundQoS2 = new Hashtable();
      this.outboundQoS1 = new Hashtable();
      this.outboundQoS0 = new Hashtable();
      this.inboundQoS2 = new Hashtable();
      this.pingCommand = new MqttPingReq();
      this.inFlightPubRels = 0;
      this.actualInFlight = 0;
      this.persistence = var1;
      this.callback = var3;
      this.tokenStore = var2;
      this.clientComms = var4;
      this.pingSender = var5;
      this.restoreState();
   }

   private void decrementInFlight() {
      Object var2 = this.queueLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            int var1 = this.actualInFlight - 1;
            this.actualInFlight = var1;
            Logger var3 = log;
            String var5 = CLASS_NAME;
            Integer var4 = new Integer(var1);
            var3.fine(var5, "decrementInFlight", "646", new Object[]{var4});
            if (!this.checkQuiesceLock()) {
               this.queueLock.notifyAll();
            }
         } catch (Throwable var17) {
            var10000 = var17;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var18 = var10000;

         try {
            throw var18;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            continue;
         }
      }
   }

   private int getNextMessageId() throws MqttException {
      synchronized(this){}

      Throwable var10000;
      label456: {
         int var3;
         boolean var10001;
         try {
            var3 = this.nextMsgId;
         } catch (Throwable var62) {
            var10000 = var62;
            var10001 = false;
            break label456;
         }

         int var1 = 0;

         while(true) {
            int var2;
            try {
               var2 = this.nextMsgId + 1;
               this.nextMsgId = var2;
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break;
            }

            if (var2 > 65535) {
               try {
                  this.nextMsgId = 1;
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break;
               }
            }

            int var4;
            try {
               var4 = this.nextMsgId;
            } catch (Throwable var61) {
               var10000 = var61;
               var10001 = false;
               break;
            }

            var2 = var1;
            if (var4 == var3) {
               var2 = var1 + 1;
               if (var2 == 2) {
                  try {
                     throw ExceptionHelper.createMqttException(32001);
                  } catch (Throwable var56) {
                     var10000 = var56;
                     var10001 = false;
                     break;
                  }
               }
            }

            Integer var5;
            Hashtable var6;
            try {
               var6 = this.inUseMsgIds;
               var5 = new Integer(var4);
            } catch (Throwable var60) {
               var10000 = var60;
               var10001 = false;
               break;
            }

            var1 = var2;

            try {
               if (!var6.containsKey(var5)) {
                  var5 = new Integer(this.nextMsgId);
                  this.inUseMsgIds.put(var5, var5);
                  var1 = this.nextMsgId;
                  return var1;
               }
            } catch (Throwable var59) {
               var10000 = var59;
               var10001 = false;
               break;
            }
         }
      }

      Throwable var63 = var10000;
      throw var63;
   }

   private String getReceivedPersistenceKey(int var1) {
      StringBuilder var2 = new StringBuilder("r-");
      var2.append(var1);
      return var2.toString();
   }

   private String getReceivedPersistenceKey(MqttWireMessage var1) {
      StringBuilder var2 = new StringBuilder("r-");
      var2.append(var1.getMessageId());
      return var2.toString();
   }

   private String getSendBufferedPersistenceKey(MqttWireMessage var1) {
      StringBuilder var2 = new StringBuilder("sb-");
      var2.append(var1.getMessageId());
      return var2.toString();
   }

   private String getSendConfirmPersistenceKey(MqttWireMessage var1) {
      StringBuilder var2 = new StringBuilder("sc-");
      var2.append(var1.getMessageId());
      return var2.toString();
   }

   private String getSendPersistenceKey(MqttWireMessage var1) {
      StringBuilder var2 = new StringBuilder("s-");
      var2.append(var1.getMessageId());
      return var2.toString();
   }

   private void insertInOrder(Vector var1, MqttWireMessage var2) {
      int var4 = var2.getMessageId();

      for(int var3 = 0; var3 < var1.size(); ++var3) {
         if (((MqttWireMessage)var1.elementAt(var3)).getMessageId() > var4) {
            var1.insertElementAt(var2, var3);
            return;
         }
      }

      var1.addElement(var2);
   }

   private Vector reOrder(Vector var1) {
      Vector var9 = new Vector();
      if (var1.size() == 0) {
         return var9;
      } else {
         byte var7 = 0;
         int var2 = 0;
         int var6 = 0;
         int var5 = 0;

         int var3;
         int var4;
         for(var3 = 0; var2 < var1.size(); var5 = var4) {
            int var8 = ((MqttWireMessage)var1.elementAt(var2)).getMessageId();
            var6 = var8 - var6;
            var4 = var5;
            if (var6 > var5) {
               var3 = var2;
               var4 = var6;
            }

            ++var2;
            var6 = var8;
         }

         if ('\uffff' - var6 + ((MqttWireMessage)var1.elementAt(0)).getMessageId() > var5) {
            var2 = 0;
         } else {
            var2 = var3;
         }

         for(var3 = var2; var3 < var1.size(); ++var3) {
            var9.addElement(var1.elementAt(var3));
         }

         for(var3 = var7; var3 < var2; ++var3) {
            var9.addElement(var1.elementAt(var3));
         }

         return var9;
      }
   }

   private void releaseMessageId(int var1) {
      synchronized(this){}

      try {
         Hashtable var2 = this.inUseMsgIds;
         Integer var3 = new Integer(var1);
         var2.remove(var3);
      } finally {
         ;
      }

   }

   private void restoreInflightMessages() {
      this.pendingMessages = new Vector(this.maxInflight);
      this.pendingFlows = new Vector();
      Enumeration var1 = this.outboundQoS2.keys();

      Object var2;
      while(var1.hasMoreElements()) {
         var2 = var1.nextElement();
         MqttWireMessage var3 = (MqttWireMessage)this.outboundQoS2.get(var2);
         if (var3 instanceof MqttPublish) {
            log.fine(CLASS_NAME, "restoreInflightMessages", "610", new Object[]{var2});
            var3.setDuplicate(true);
            this.insertInOrder(this.pendingMessages, (MqttPublish)var3);
         } else if (var3 instanceof MqttPubRel) {
            log.fine(CLASS_NAME, "restoreInflightMessages", "611", new Object[]{var2});
            this.insertInOrder(this.pendingFlows, (MqttPubRel)var3);
         }
      }

      Enumeration var6 = this.outboundQoS1.keys();

      while(var6.hasMoreElements()) {
         Object var4 = var6.nextElement();
         MqttPublish var5 = (MqttPublish)this.outboundQoS1.get(var4);
         var5.setDuplicate(true);
         log.fine(CLASS_NAME, "restoreInflightMessages", "612", new Object[]{var4});
         this.insertInOrder(this.pendingMessages, var5);
      }

      var1 = this.outboundQoS0.keys();

      while(var1.hasMoreElements()) {
         var2 = var1.nextElement();
         MqttPublish var7 = (MqttPublish)this.outboundQoS0.get(var2);
         log.fine(CLASS_NAME, "restoreInflightMessages", "512", new Object[]{var2});
         this.insertInOrder(this.pendingMessages, var7);
      }

      this.pendingFlows = this.reOrder(this.pendingFlows);
      this.pendingMessages = this.reOrder(this.pendingMessages);
   }

   private MqttWireMessage restoreMessage(String var1, MqttPersistable var2) throws MqttException {
      MqttWireMessage var4;
      try {
         var4 = MqttWireMessage.createWireMessage(var2);
      } catch (MqttException var3) {
         log.fine(CLASS_NAME, "restoreMessage", "602", new Object[]{var1}, var3);
         if (!(var3.getCause() instanceof EOFException)) {
            throw var3;
         }

         if (var1 != null) {
            this.persistence.remove(var1);
         }

         var4 = null;
      }

      log.fine(CLASS_NAME, "restoreMessage", "601", new Object[]{var1, var4});
      return var4;
   }

   public MqttToken checkForActivity(IMqttActionListener var1) throws MqttException {
      Logger var11 = log;
      String var12 = CLASS_NAME;
      var11.fine(var12, "checkForActivity", "616", new Object[0]);
      Object var9 = this.quiesceLock;
      synchronized(var9){}

      Throwable var10000;
      boolean var10001;
      Throwable var288;
      label2308: {
         try {
            if (this.quiescing) {
               return null;
            }
         } catch (Throwable var287) {
            var10000 = var287;
            var10001 = false;
            break label2308;
         }

         try {
            ;
         } catch (Throwable var286) {
            var10000 = var286;
            var10001 = false;
            break label2308;
         }

         this.getKeepAlive();
         MqttToken var289;
         if (this.connected && this.keepAlive > 0L) {
            long var3 = System.currentTimeMillis();
            Object var10 = this.pingOutstandingLock;
            synchronized(var10){}

            label2318: {
               int var2;
               try {
                  var2 = this.pingOutstanding;
               } catch (Throwable var285) {
                  var10000 = var285;
                  var10001 = false;
                  break label2318;
               }

               long var5;
               long var7;
               Long var13;
               Long var14;
               Long var15;
               Long var290;
               Long var291;
               if (var2 > 0) {
                  try {
                     var5 = this.lastInboundActivity;
                     var7 = this.keepAlive;
                  } catch (Throwable var284) {
                     var10000 = var284;
                     var10001 = false;
                     break label2318;
                  }

                  if (var3 - var5 >= (long)100 + var7) {
                     try {
                        var290 = new Long(var7);
                        var291 = new Long(this.lastOutboundActivity);
                        var14 = new Long(this.lastInboundActivity);
                        var13 = new Long(var3);
                        var15 = new Long(this.lastPing);
                        var11.severe(var12, "checkForActivity", "619", new Object[]{var290, var291, var14, var13, var15});
                        throw ExceptionHelper.createMqttException(32000);
                     } catch (Throwable var274) {
                        var10000 = var274;
                        var10001 = false;
                        break label2318;
                     }
                  }
               }

               if (var2 == 0) {
                  try {
                     var5 = this.lastOutboundActivity;
                     var7 = this.keepAlive;
                  } catch (Throwable var283) {
                     var10000 = var283;
                     var10001 = false;
                     break label2318;
                  }

                  if (var3 - var5 >= 2L * var7) {
                     try {
                        var14 = new Long(var7);
                        var13 = new Long(this.lastOutboundActivity);
                        var290 = new Long(this.lastInboundActivity);
                        var15 = new Long(var3);
                        var291 = new Long(this.lastPing);
                        var11.severe(var12, "checkForActivity", "642", new Object[]{var14, var13, var290, var15, var291});
                        throw ExceptionHelper.createMqttException(32002);
                     } catch (Throwable var275) {
                        var10000 = var275;
                        var10001 = false;
                        break label2318;
                     }
                  }
               }

               label2306: {
                  label2307: {
                     if (var2 == 0) {
                        try {
                           if (var3 - this.lastInboundActivity >= this.keepAlive - (long)100) {
                              break label2307;
                           }
                        } catch (Throwable var282) {
                           var10000 = var282;
                           var10001 = false;
                           break label2318;
                        }
                     }

                     try {
                        if (var3 - this.lastOutboundActivity >= this.keepAlive - (long)100) {
                           break label2307;
                        }
                     } catch (Throwable var281) {
                        var10000 = var281;
                        var10001 = false;
                        break label2318;
                     }

                     try {
                        var11.fine(var12, "checkForActivity", "634", (Object[])null);
                        var3 = Math.max(1L, this.getKeepAlive() - (var3 - this.lastOutboundActivity));
                     } catch (Throwable var277) {
                        var10000 = var277;
                        var10001 = false;
                        break label2318;
                     }

                     var289 = null;
                     break label2306;
                  }

                  MqttToken var292;
                  try {
                     var291 = new Long(this.keepAlive);
                     var14 = new Long(this.lastOutboundActivity);
                     var13 = new Long(this.lastInboundActivity);
                     var11.fine(var12, "checkForActivity", "620", new Object[]{var291, var14, var13});
                     var292 = new MqttToken(this.clientComms.getClient().getClientId());
                  } catch (Throwable var280) {
                     var10000 = var280;
                     var10001 = false;
                     break label2318;
                  }

                  if (var1 != null) {
                     try {
                        var292.setActionCallback(var1);
                     } catch (Throwable var279) {
                        var10000 = var279;
                        var10001 = false;
                        break label2318;
                     }
                  }

                  try {
                     this.tokenStore.saveToken(var292, this.pingCommand);
                     this.pendingFlows.insertElementAt(this.pingCommand, 0);
                     var3 = this.getKeepAlive();
                     this.notifyQueueLock();
                  } catch (Throwable var278) {
                     var10000 = var278;
                     var10001 = false;
                     break label2318;
                  }

                  var289 = var292;
               }

               try {
                  ;
               } catch (Throwable var276) {
                  var10000 = var276;
                  var10001 = false;
                  break label2318;
               }

               var11.fine(var12, "checkForActivity", "624", new Object[]{new Long(var3)});
               this.pingSender.schedule(var3);
               return var289;
            }

            while(true) {
               var288 = var10000;

               try {
                  throw var288;
               } catch (Throwable var272) {
                  var10000 = var272;
                  var10001 = false;
                  continue;
               }
            }
         } else {
            var289 = null;
            return var289;
         }
      }

      while(true) {
         var288 = var10000;

         try {
            throw var288;
         } catch (Throwable var273) {
            var10000 = var273;
            var10001 = false;
            continue;
         }
      }
   }

   protected boolean checkQuiesceLock() {
      // $FF: Couldn't be decompiled
   }

   protected void clearState() throws MqttException {
      log.fine(CLASS_NAME, "clearState", ">");
      this.persistence.clear();
      this.inUseMsgIds.clear();
      this.pendingMessages.clear();
      this.pendingFlows.clear();
      this.outboundQoS2.clear();
      this.outboundQoS1.clear();
      this.outboundQoS0.clear();
      this.inboundQoS2.clear();
      this.tokenStore.clear();
   }

   protected void close() {
      this.inUseMsgIds.clear();
      if (this.pendingMessages != null) {
         this.pendingMessages.clear();
      }

      this.pendingFlows.clear();
      this.outboundQoS2.clear();
      this.outboundQoS1.clear();
      this.outboundQoS0.clear();
      this.inboundQoS2.clear();
      this.tokenStore.clear();
      this.inUseMsgIds = null;
      this.pendingMessages = null;
      this.pendingFlows = null;
      this.outboundQoS2 = null;
      this.outboundQoS1 = null;
      this.outboundQoS0 = null;
      this.inboundQoS2 = null;
      this.tokenStore = null;
      this.callback = null;
      this.clientComms = null;
      this.persistence = null;
      this.pingCommand = null;
   }

   public void connected() {
      log.fine(CLASS_NAME, "connected", "631");
      this.connected = true;
      this.pingSender.start();
   }

   protected void deliveryComplete(int var1) throws MqttPersistenceException {
      log.fine(CLASS_NAME, "deliveryComplete", "641", new Object[]{new Integer(var1)});
      this.persistence.remove(this.getReceivedPersistenceKey(var1));
      this.inboundQoS2.remove(new Integer(var1));
   }

   protected void deliveryComplete(MqttPublish var1) throws MqttPersistenceException {
      log.fine(CLASS_NAME, "deliveryComplete", "641", new Object[]{new Integer(var1.getMessageId())});
      this.persistence.remove(this.getReceivedPersistenceKey(var1));
      this.inboundQoS2.remove(new Integer(var1.getMessageId()));
   }

   public void disconnected(MqttException param1) {
      // $FF: Couldn't be decompiled
   }

   protected MqttWireMessage get() throws MqttException {
      // $FF: Couldn't be decompiled
   }

   public int getActualInFlight() {
      return this.actualInFlight;
   }

   protected boolean getCleanSession() {
      return this.cleanSession;
   }

   public Properties getDebug() {
      Properties var1 = new Properties();
      var1.put("In use msgids", this.inUseMsgIds);
      var1.put("pendingMessages", this.pendingMessages);
      var1.put("pendingFlows", this.pendingFlows);
      var1.put("maxInflight", new Integer(this.maxInflight));
      var1.put("nextMsgID", new Integer(this.nextMsgId));
      var1.put("actualInFlight", new Integer(this.actualInFlight));
      var1.put("inFlightPubRels", new Integer(this.inFlightPubRels));
      var1.put("quiescing", this.quiescing);
      var1.put("pingoutstanding", new Integer(this.pingOutstanding));
      var1.put("lastOutboundActivity", new Long(this.lastOutboundActivity));
      var1.put("lastInboundActivity", new Long(this.lastInboundActivity));
      var1.put("outboundQoS2", this.outboundQoS2);
      var1.put("outboundQoS1", this.outboundQoS1);
      var1.put("outboundQoS0", this.outboundQoS0);
      var1.put("inboundQoS2", this.inboundQoS2);
      var1.put("tokens", this.tokenStore);
      return var1;
   }

   protected long getKeepAlive() {
      return this.keepAlive;
   }

   public int getMaxInFlight() {
      return this.maxInflight;
   }

   protected void notifyComplete(MqttToken var1) throws MqttException {
      MqttWireMessage var3 = var1.internalTok.getWireMessage();
      if (var3 != null && var3 instanceof MqttAck) {
         Logger var2 = log;
         String var4 = CLASS_NAME;
         var2.fine(var4, "notifyComplete", "629", new Object[]{new Integer(var3.getMessageId()), var1, var3});
         MqttAck var5 = (MqttAck)var3;
         if (var5 instanceof MqttPubAck) {
            this.persistence.remove(this.getSendPersistenceKey(var3));
            this.persistence.remove(this.getSendBufferedPersistenceKey(var3));
            this.outboundQoS1.remove(new Integer(var5.getMessageId()));
            this.decrementInFlight();
            this.releaseMessageId(var3.getMessageId());
            this.tokenStore.removeToken(var3);
            var2.fine(var4, "notifyComplete", "650", new Object[]{new Integer(var5.getMessageId())});
         } else if (var5 instanceof MqttPubComp) {
            this.persistence.remove(this.getSendPersistenceKey(var3));
            this.persistence.remove(this.getSendConfirmPersistenceKey(var3));
            this.persistence.remove(this.getSendBufferedPersistenceKey(var3));
            this.outboundQoS2.remove(new Integer(var5.getMessageId()));
            --this.inFlightPubRels;
            this.decrementInFlight();
            this.releaseMessageId(var3.getMessageId());
            this.tokenStore.removeToken(var3);
            var2.fine(var4, "notifyComplete", "645", new Object[]{new Integer(var5.getMessageId()), new Integer(this.inFlightPubRels)});
         }

         this.checkQuiesceLock();
      }

   }

   public void notifyQueueLock() {
      // $FF: Couldn't be decompiled
   }

   protected void notifyReceivedAck(MqttAck param1) throws MqttException {
      // $FF: Couldn't be decompiled
   }

   public void notifyReceivedBytes(int var1) {
      if (var1 > 0) {
         this.lastInboundActivity = System.currentTimeMillis();
      }

      log.fine(CLASS_NAME, "notifyReceivedBytes", "630", new Object[]{new Integer(var1)});
   }

   protected void notifyReceivedMsg(MqttWireMessage var1) throws MqttException {
      this.lastInboundActivity = System.currentTimeMillis();
      log.fine(CLASS_NAME, "notifyReceivedMsg", "651", new Object[]{new Integer(var1.getMessageId()), var1});
      if (!this.quiescing) {
         MqttPublish var3;
         CommsCallback var4;
         if (var1 instanceof MqttPublish) {
            var3 = (MqttPublish)var1;
            int var2 = var3.getMessage().getQos();
            if (var2 != 0 && var2 != 1) {
               if (var2 == 2) {
                  this.persistence.put(this.getReceivedPersistenceKey(var1), var3);
                  this.inboundQoS2.put(new Integer(var3.getMessageId()), var3);
                  this.send(new MqttPubRec(var3), (MqttToken)null);
               }
            } else {
               var4 = this.callback;
               if (var4 != null) {
                  var4.messageArrived(var3);
               }
            }
         } else if (var1 instanceof MqttPubRel) {
            var3 = (MqttPublish)this.inboundQoS2.get(new Integer(var1.getMessageId()));
            if (var3 != null) {
               var4 = this.callback;
               if (var4 != null) {
                  var4.messageArrived(var3);
               }
            } else {
               this.send(new MqttPubComp(var1.getMessageId()), (MqttToken)null);
            }
         }
      }

   }

   protected void notifyResult(MqttWireMessage var1, MqttToken var2, MqttException var3) {
      var2.internalTok.markComplete(var1, var3);
      var2.internalTok.notifyComplete();
      if (var1 != null && var1 instanceof MqttAck && !(var1 instanceof MqttPubRec)) {
         log.fine(CLASS_NAME, "notifyResult", "648", new Object[]{var2.internalTok.getKey(), var1, var3});
         this.callback.asyncOperationComplete(var2);
      }

      if (var1 == null) {
         log.fine(CLASS_NAME, "notifyResult", "649", new Object[]{var2.internalTok.getKey(), var3});
         this.callback.asyncOperationComplete(var2);
      }

   }

   protected void notifySent(MqttWireMessage param1) {
      // $FF: Couldn't be decompiled
   }

   public void notifySentBytes(int var1) {
      if (var1 > 0) {
         this.lastOutboundActivity = System.currentTimeMillis();
      }

      log.fine(CLASS_NAME, "notifySentBytes", "643", new Object[]{new Integer(var1)});
   }

   public void persistBufferedMessage(MqttWireMessage param1) {
      // $FF: Couldn't be decompiled
   }

   public void quiesce(long param1) {
      // $FF: Couldn't be decompiled
   }

   public Vector resolveOldTokens(MqttException var1) {
      log.fine(CLASS_NAME, "resolveOldTokens", "632", new Object[]{var1});
      MqttException var2 = var1;
      if (var1 == null) {
         var2 = new MqttException(32102);
      }

      Vector var3 = this.tokenStore.getOutstandingTokens();
      Enumeration var4 = var3.elements();

      while(var4.hasMoreElements()) {
         MqttToken var17 = (MqttToken)var4.nextElement();
         synchronized(var17){}

         label216: {
            Throwable var10000;
            boolean var10001;
            label206: {
               try {
                  if (!var17.isComplete() && !var17.internalTok.isCompletePending() && var17.getException() == null) {
                     var17.internalTok.setException(var2);
                  }
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label206;
               }

               label203:
               try {
                  break label216;
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label203;
               }
            }

            while(true) {
               Throwable var18 = var10000;

               try {
                  throw var18;
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  continue;
               }
            }
         }

         if (!(var17 instanceof MqttDeliveryToken)) {
            this.tokenStore.removeToken(var17.internalTok.getKey());
         }
      }

      return var3;
   }

   protected void restoreState() throws MqttException {
      Enumeration var3 = this.persistence.keys();
      int var1 = this.nextMsgId;
      Vector var4 = new Vector();
      log.fine(CLASS_NAME, "restoreState", "600");

      String var2;
      while(var3.hasMoreElements()) {
         var2 = (String)var3.nextElement();
         MqttWireMessage var5 = this.restoreMessage(var2, this.persistence.get(var2));
         if (var5 != null) {
            if (var2.startsWith("r-")) {
               log.fine(CLASS_NAME, "restoreState", "604", new Object[]{var2, var5});
               this.inboundQoS2.put(new Integer(var5.getMessageId()), var5);
            } else if (var2.startsWith("s-")) {
               MqttPublish var7 = (MqttPublish)var5;
               var1 = Math.max(var7.getMessageId(), var1);
               if (this.persistence.containsKey(this.getSendConfirmPersistenceKey(var7))) {
                  MqttPubRel var6 = (MqttPubRel)this.restoreMessage(var2, this.persistence.get(this.getSendConfirmPersistenceKey(var7)));
                  if (var6 != null) {
                     log.fine(CLASS_NAME, "restoreState", "605", new Object[]{var2, var5});
                     this.outboundQoS2.put(new Integer(var6.getMessageId()), var6);
                  } else {
                     log.fine(CLASS_NAME, "restoreState", "606", new Object[]{var2, var5});
                  }
               } else {
                  var7.setDuplicate(true);
                  if (var7.getMessage().getQos() == 2) {
                     log.fine(CLASS_NAME, "restoreState", "607", new Object[]{var2, var5});
                     this.outboundQoS2.put(new Integer(var7.getMessageId()), var7);
                  } else {
                     log.fine(CLASS_NAME, "restoreState", "608", new Object[]{var2, var5});
                     this.outboundQoS1.put(new Integer(var7.getMessageId()), var7);
                  }
               }

               this.tokenStore.restoreToken(var7).internalTok.setClient(this.clientComms.getClient());
               this.inUseMsgIds.put(new Integer(var7.getMessageId()), new Integer(var7.getMessageId()));
            } else if (var2.startsWith("sb-")) {
               MqttPublish var9 = (MqttPublish)var5;
               var1 = Math.max(var9.getMessageId(), var1);
               if (var9.getMessage().getQos() == 2) {
                  log.fine(CLASS_NAME, "restoreState", "607", new Object[]{var2, var5});
                  this.outboundQoS2.put(new Integer(var9.getMessageId()), var9);
               } else if (var9.getMessage().getQos() == 1) {
                  log.fine(CLASS_NAME, "restoreState", "608", new Object[]{var2, var5});
                  this.outboundQoS1.put(new Integer(var9.getMessageId()), var9);
               } else {
                  log.fine(CLASS_NAME, "restoreState", "511", new Object[]{var2, var5});
                  this.outboundQoS0.put(new Integer(var9.getMessageId()), var9);
                  this.persistence.remove(var2);
               }

               this.tokenStore.restoreToken(var9).internalTok.setClient(this.clientComms.getClient());
               this.inUseMsgIds.put(new Integer(var9.getMessageId()), new Integer(var9.getMessageId()));
            } else if (var2.startsWith("sc-")) {
               MqttPubRel var8 = (MqttPubRel)var5;
               if (!this.persistence.containsKey(this.getSendPersistenceKey(var8))) {
                  var4.addElement(var2);
               }
            }
         }
      }

      var3 = var4.elements();

      while(var3.hasMoreElements()) {
         var2 = (String)var3.nextElement();
         log.fine(CLASS_NAME, "restoreState", "609", new Object[]{var2});
         this.persistence.remove(var2);
      }

      this.nextMsgId = var1;
   }

   public void send(MqttWireMessage param1, MqttToken param2) throws MqttException {
      // $FF: Couldn't be decompiled
   }

   protected void setCleanSession(boolean var1) {
      this.cleanSession = var1;
   }

   public void setKeepAliveInterval(long var1) {
      this.keepAlive = var1;
   }

   protected void setKeepAliveSecs(long var1) {
      this.keepAlive = var1 * 1000L;
   }

   protected void setMaxInflight(int var1) {
      this.maxInflight = var1;
      this.pendingMessages = new Vector(this.maxInflight);
   }

   public void unPersistBufferedMessage(MqttWireMessage var1) {
      try {
         log.fine(CLASS_NAME, "unPersistBufferedMessage", "517", new Object[]{var1.getKey()});
         this.persistence.remove(this.getSendBufferedPersistenceKey(var1));
      } catch (MqttPersistenceException var3) {
         log.fine(CLASS_NAME, "unPersistBufferedMessage", "518", new Object[]{var1.getKey()});
      }

   }

   protected void undo(MqttPublish var1) throws MqttPersistenceException {
      Object var2 = this.queueLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label296: {
         label289: {
            Integer var4;
            Hashtable var38;
            try {
               Logger var6 = log;
               String var3 = CLASS_NAME;
               var4 = new Integer(var1.getMessageId());
               Integer var5 = new Integer(var1.getMessage().getQos());
               var6.fine(var3, "undo", "618", new Object[]{var4, var5});
               if (var1.getMessage().getQos() == 1) {
                  var38 = this.outboundQoS1;
                  var4 = new Integer(var1.getMessageId());
                  var38.remove(var4);
                  break label289;
               }
            } catch (Throwable var36) {
               var10000 = var36;
               var10001 = false;
               break label296;
            }

            try {
               var38 = this.outboundQoS2;
               var4 = new Integer(var1.getMessageId());
               var38.remove(var4);
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break label296;
            }
         }

         try {
            this.pendingMessages.removeElement(var1);
            this.persistence.remove(this.getSendPersistenceKey(var1));
            this.tokenStore.removeToken((MqttWireMessage)var1);
            if (var1.getMessage().getQos() > 0) {
               this.releaseMessageId(var1.getMessageId());
               var1.setMessageId(0);
            }
         } catch (Throwable var34) {
            var10000 = var34;
            var10001 = false;
            break label296;
         }

         label277:
         try {
            this.checkQuiesceLock();
            return;
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label277;
         }
      }

      while(true) {
         Throwable var37 = var10000;

         try {
            throw var37;
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            continue;
         }
      }
   }
}
