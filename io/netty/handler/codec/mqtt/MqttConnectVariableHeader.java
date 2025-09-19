package io.netty.handler.codec.mqtt;

import io.netty.util.internal.StringUtil;

public final class MqttConnectVariableHeader {
   private final boolean hasPassword;
   private final boolean hasUserName;
   private final boolean isCleanSession;
   private final boolean isWillFlag;
   private final boolean isWillRetain;
   private final int keepAliveTimeSeconds;
   private final String name;
   private final int version;
   private final int willQos;

   public MqttConnectVariableHeader(String var1, int var2, boolean var3, boolean var4, boolean var5, int var6, boolean var7, boolean var8, int var9) {
      this.name = var1;
      this.version = var2;
      this.hasUserName = var3;
      this.hasPassword = var4;
      this.isWillRetain = var5;
      this.willQos = var6;
      this.isWillFlag = var7;
      this.isCleanSession = var8;
      this.keepAliveTimeSeconds = var9;
   }

   public boolean hasPassword() {
      return this.hasPassword;
   }

   public boolean hasUserName() {
      return this.hasUserName;
   }

   public boolean isCleanSession() {
      return this.isCleanSession;
   }

   public boolean isWillFlag() {
      return this.isWillFlag;
   }

   public boolean isWillRetain() {
      return this.isWillRetain;
   }

   public int keepAliveTimeSeconds() {
      return this.keepAliveTimeSeconds;
   }

   public String name() {
      return this.name;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var1.append('[');
      var1.append("name=");
      var1.append(this.name);
      var1.append(", version=");
      var1.append(this.version);
      var1.append(", hasUserName=");
      var1.append(this.hasUserName);
      var1.append(", hasPassword=");
      var1.append(this.hasPassword);
      var1.append(", isWillRetain=");
      var1.append(this.isWillRetain);
      var1.append(", isWillFlag=");
      var1.append(this.isWillFlag);
      var1.append(", isCleanSession=");
      var1.append(this.isCleanSession);
      var1.append(", keepAliveTimeSeconds=");
      var1.append(this.keepAliveTimeSeconds);
      var1.append(']');
      return var1.toString();
   }

   public int version() {
      return this.version;
   }

   public int willQos() {
      return this.willQos;
   }
}
