package io.netty.handler.codec.mqtt;

import io.netty.util.CharsetUtil;
import io.netty.util.internal.StringUtil;

public final class MqttConnectPayload {
   private final String clientIdentifier;
   private final byte[] password;
   private final String userName;
   private final byte[] willMessage;
   private final String willTopic;

   @Deprecated
   public MqttConnectPayload(String var1, String var2, String var3, String var4, String var5) {
      this(var1, var2, var3.getBytes(CharsetUtil.UTF_8), var4, var5.getBytes(CharsetUtil.UTF_8));
   }

   public MqttConnectPayload(String var1, String var2, byte[] var3, String var4, byte[] var5) {
      this.clientIdentifier = var1;
      this.willTopic = var2;
      this.willMessage = var3;
      this.userName = var4;
      this.password = var5;
   }

   public String clientIdentifier() {
      return this.clientIdentifier;
   }

   @Deprecated
   public String password() {
      byte[] var1 = this.password;
      String var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = new String(var1, CharsetUtil.UTF_8);
      }

      return var2;
   }

   public byte[] passwordInBytes() {
      return this.password;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var1.append('[');
      var1.append("clientIdentifier=");
      var1.append(this.clientIdentifier);
      var1.append(", willTopic=");
      var1.append(this.willTopic);
      var1.append(", willMessage=");
      var1.append(this.willMessage);
      var1.append(", userName=");
      var1.append(this.userName);
      var1.append(", password=");
      var1.append(this.password);
      var1.append(']');
      return var1.toString();
   }

   public String userName() {
      return this.userName;
   }

   @Deprecated
   public String willMessage() {
      byte[] var1 = this.willMessage;
      String var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = new String(var1, CharsetUtil.UTF_8);
      }

      return var2;
   }

   public byte[] willMessageInBytes() {
      return this.willMessage;
   }

   public String willTopic() {
      return this.willTopic;
   }
}
