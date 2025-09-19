package org.eclipse.paho.client.mqttv3.internal;

import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttAsyncClient;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttAck;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttConnack;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttSuback;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

public class Token {
   private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.Token";
   private static final Logger log = LoggerFactory.getLogger("org.eclipse.paho.client.mqttv3.internal.nls.logcat", Token.class.getName());
   private IMqttActionListener callback = null;
   private IMqttAsyncClient client = null;
   private volatile boolean completed = false;
   private MqttException exception = null;
   private String key;
   protected MqttMessage message = null;
   private int messageID = 0;
   private boolean notified = false;
   private boolean pendingComplete = false;
   private MqttWireMessage response = null;
   private Object responseLock = new Object();
   private boolean sent = false;
   private Object sentLock = new Object();
   private String[] topics = null;
   private Object userContext = null;

   public Token(String var1) {
      log.setResourceName(var1);
   }

   public boolean checkResult() throws MqttException {
      if (this.getException() == null) {
         return true;
      } else {
         throw this.getException();
      }
   }

   public IMqttActionListener getActionCallback() {
      return this.callback;
   }

   public IMqttAsyncClient getClient() {
      return this.client;
   }

   public MqttException getException() {
      return this.exception;
   }

   public int[] getGrantedQos() {
      int[] var1 = new int[0];
      MqttWireMessage var2 = this.response;
      if (var2 instanceof MqttSuback) {
         var1 = ((MqttSuback)var2).getGrantedQos();
      }

      return var1;
   }

   public String getKey() {
      return this.key;
   }

   public MqttMessage getMessage() {
      return this.message;
   }

   public int getMessageID() {
      return this.messageID;
   }

   public MqttWireMessage getResponse() {
      return this.response;
   }

   public boolean getSessionPresent() {
      MqttWireMessage var2 = this.response;
      boolean var1;
      if (var2 instanceof MqttConnack) {
         var1 = ((MqttConnack)var2).getSessionPresent();
      } else {
         var1 = false;
      }

      return var1;
   }

   public String[] getTopics() {
      return this.topics;
   }

   public Object getUserContext() {
      return this.userContext;
   }

   public MqttWireMessage getWireMessage() {
      return this.response;
   }

   public boolean isComplete() {
      return this.completed;
   }

   protected boolean isCompletePending() {
      return this.pendingComplete;
   }

   protected boolean isInUse() {
      return this.getClient() != null && !this.isComplete();
   }

   public boolean isNotified() {
      return this.notified;
   }

   protected void markComplete(MqttWireMessage var1, MqttException var2) {
      log.fine(CLASS_NAME, "markComplete", "404", new Object[]{this.getKey(), var1, var2});
      Object var3 = this.responseLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (var1 instanceof MqttAck) {
               this.message = null;
            }
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            this.pendingComplete = true;
            this.response = var1;
            this.exception = var2;
            return;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var16 = var10000;

         try {
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   protected void notifyComplete() {
      // $FF: Couldn't be decompiled
   }

   protected void notifySent() {
      // $FF: Couldn't be decompiled
   }

   public void reset() throws MqttException {
      if (!this.isInUse()) {
         log.fine(CLASS_NAME, "reset", "410", new Object[]{this.getKey()});
         this.client = null;
         this.completed = false;
         this.response = null;
         this.sent = false;
         this.exception = null;
         this.userContext = null;
      } else {
         throw new MqttException(32201);
      }
   }

   public void setActionCallback(IMqttActionListener var1) {
      this.callback = var1;
   }

   protected void setClient(IMqttAsyncClient var1) {
      this.client = var1;
   }

   public void setException(MqttException param1) {
      // $FF: Couldn't be decompiled
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public void setMessage(MqttMessage var1) {
      this.message = var1;
   }

   public void setMessageID(int var1) {
      this.messageID = var1;
   }

   public void setNotified(boolean var1) {
      this.notified = var1;
   }

   public void setTopics(String[] var1) {
      this.topics = var1;
   }

   public void setUserContext(Object var1) {
      this.userContext = var1;
   }

   public String toString() {
      StringBuffer var2 = new StringBuffer();
      var2.append("key=");
      var2.append(this.getKey());
      var2.append(" ,topics=");
      if (this.getTopics() != null) {
         for(int var1 = 0; var1 < this.getTopics().length; ++var1) {
            var2.append(this.getTopics()[var1]);
            var2.append(", ");
         }
      }

      var2.append(" ,usercontext=");
      var2.append(this.getUserContext());
      var2.append(" ,isComplete=");
      var2.append(this.isComplete());
      var2.append(" ,isNotified=");
      var2.append(this.isNotified());
      var2.append(" ,exception=");
      var2.append(this.getException());
      var2.append(" ,actioncallback=");
      var2.append(this.getActionCallback());
      return var2.toString();
   }

   public void waitForCompletion() throws MqttException {
      this.waitForCompletion(-1L);
   }

   public void waitForCompletion(long var1) throws MqttException {
      Logger var3 = log;
      String var4 = CLASS_NAME;
      var3.fine(var4, "waitForCompletion", "407", new Object[]{this.getKey(), new Long(var1), this});
      if (this.waitForResponse(var1) == null && !this.completed) {
         var3.fine(var4, "waitForCompletion", "406", new Object[]{this.getKey(), this});
         MqttException var5 = new MqttException(32000);
         this.exception = var5;
         throw var5;
      } else {
         this.checkResult();
      }
   }

   protected MqttWireMessage waitForResponse() throws MqttException {
      return this.waitForResponse(-1L);
   }

   protected MqttWireMessage waitForResponse(long param1) throws MqttException {
      // $FF: Couldn't be decompiled
   }

   public void waitUntilSent() throws MqttException {
      // $FF: Couldn't be decompiled
   }
}
