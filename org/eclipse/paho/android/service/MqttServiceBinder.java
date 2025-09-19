package org.eclipse.paho.android.service;

import android.os.Binder;

class MqttServiceBinder extends Binder {
   private String activityToken;
   private MqttService mqttService;

   MqttServiceBinder(MqttService var1) {
      this.mqttService = var1;
   }

   public String getActivityToken() {
      return this.activityToken;
   }

   public MqttService getService() {
      return this.mqttService;
   }

   void setActivityToken(String var1) {
      this.activityToken = var1;
   }
}
