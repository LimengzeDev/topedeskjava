package org.eclipse.paho.client.mqttv3;

import org.eclipse.paho.client.mqttv3.internal.Token;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;

public class MqttToken implements IMqttToken {
   public Token internalTok = null;

   public MqttToken() {
   }

   public MqttToken(String var1) {
      this.internalTok = new Token(var1);
   }

   public IMqttActionListener getActionCallback() {
      return this.internalTok.getActionCallback();
   }

   public IMqttAsyncClient getClient() {
      return this.internalTok.getClient();
   }

   public MqttException getException() {
      return this.internalTok.getException();
   }

   public int[] getGrantedQos() {
      return this.internalTok.getGrantedQos();
   }

   public int getMessageId() {
      return this.internalTok.getMessageID();
   }

   public MqttWireMessage getResponse() {
      return this.internalTok.getResponse();
   }

   public boolean getSessionPresent() {
      return this.internalTok.getSessionPresent();
   }

   public String[] getTopics() {
      return this.internalTok.getTopics();
   }

   public Object getUserContext() {
      return this.internalTok.getUserContext();
   }

   public boolean isComplete() {
      return this.internalTok.isComplete();
   }

   public void setActionCallback(IMqttActionListener var1) {
      this.internalTok.setActionCallback(var1);
   }

   public void setUserContext(Object var1) {
      this.internalTok.setUserContext(var1);
   }

   public void waitForCompletion() throws MqttException {
      this.internalTok.waitForCompletion(-1L);
   }

   public void waitForCompletion(long var1) throws MqttException {
      this.internalTok.waitForCompletion(var1);
   }
}
