package io.netty.handler.codec.mqtt;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.CharsetUtil;
import java.util.ArrayList;
import java.util.List;

public final class MqttMessageBuilders {
   private MqttMessageBuilders() {
   }

   public static ConnAckBuilder connAck() {
      return new ConnAckBuilder();
   }

   public static ConnectBuilder connect() {
      return new ConnectBuilder();
   }

   public static PublishBuilder publish() {
      return new PublishBuilder();
   }

   public static SubscribeBuilder subscribe() {
      return new SubscribeBuilder();
   }

   public static UnsubscribeBuilder unsubscribe() {
      return new UnsubscribeBuilder();
   }

   public static final class ConnAckBuilder {
      private MqttConnectReturnCode returnCode;
      private boolean sessionPresent;

      ConnAckBuilder() {
      }

      public MqttConnAckMessage build() {
         return new MqttConnAckMessage(new MqttFixedHeader(MqttMessageType.CONNACK, false, MqttQoS.AT_MOST_ONCE, false, 0), new MqttConnAckVariableHeader(this.returnCode, this.sessionPresent));
      }

      public ConnAckBuilder returnCode(MqttConnectReturnCode var1) {
         this.returnCode = var1;
         return this;
      }

      public ConnAckBuilder sessionPresent(boolean var1) {
         this.sessionPresent = var1;
         return this;
      }
   }

   public static final class ConnectBuilder {
      private boolean cleanSession;
      private String clientId;
      private boolean hasPassword;
      private boolean hasUser;
      private int keepAliveSecs;
      private byte[] password;
      private String username;
      private MqttVersion version;
      private boolean willFlag;
      private byte[] willMessage;
      private MqttQoS willQos;
      private boolean willRetain;
      private String willTopic;

      ConnectBuilder() {
         this.version = MqttVersion.MQTT_3_1_1;
         this.willQos = MqttQoS.AT_MOST_ONCE;
      }

      public MqttConnectMessage build() {
         return new MqttConnectMessage(new MqttFixedHeader(MqttMessageType.CONNECT, false, MqttQoS.AT_MOST_ONCE, false, 0), new MqttConnectVariableHeader(this.version.protocolName(), this.version.protocolLevel(), this.hasUser, this.hasPassword, this.willRetain, this.willQos.value(), this.willFlag, this.cleanSession, this.keepAliveSecs), new MqttConnectPayload(this.clientId, this.willTopic, this.willMessage, this.username, this.password));
      }

      public ConnectBuilder cleanSession(boolean var1) {
         this.cleanSession = var1;
         return this;
      }

      public ConnectBuilder clientId(String var1) {
         this.clientId = var1;
         return this;
      }

      public ConnectBuilder hasPassword(boolean var1) {
         this.hasPassword = var1;
         return this;
      }

      public ConnectBuilder hasUser(boolean var1) {
         this.hasUser = var1;
         return this;
      }

      public ConnectBuilder keepAlive(int var1) {
         this.keepAliveSecs = var1;
         return this;
      }

      @Deprecated
      public ConnectBuilder password(String var1) {
         byte[] var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = var1.getBytes(CharsetUtil.UTF_8);
         }

         this.password(var2);
         return this;
      }

      public ConnectBuilder password(byte[] var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.hasPassword = var2;
         this.password = var1;
         return this;
      }

      public ConnectBuilder protocolVersion(MqttVersion var1) {
         this.version = var1;
         return this;
      }

      public ConnectBuilder username(String var1) {
         boolean var2;
         if (var1 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.hasUser = var2;
         this.username = var1;
         return this;
      }

      public ConnectBuilder willFlag(boolean var1) {
         this.willFlag = var1;
         return this;
      }

      @Deprecated
      public ConnectBuilder willMessage(String var1) {
         byte[] var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = var1.getBytes(CharsetUtil.UTF_8);
         }

         this.willMessage(var2);
         return this;
      }

      public ConnectBuilder willMessage(byte[] var1) {
         this.willMessage = var1;
         return this;
      }

      public ConnectBuilder willQoS(MqttQoS var1) {
         this.willQos = var1;
         return this;
      }

      public ConnectBuilder willRetain(boolean var1) {
         this.willRetain = var1;
         return this;
      }

      public ConnectBuilder willTopic(String var1) {
         this.willTopic = var1;
         return this;
      }
   }

   public static final class PublishBuilder {
      private int messageId;
      private ByteBuf payload;
      private MqttQoS qos;
      private boolean retained;
      private String topic;

      PublishBuilder() {
      }

      public MqttPublishMessage build() {
         return new MqttPublishMessage(new MqttFixedHeader(MqttMessageType.PUBLISH, false, this.qos, this.retained, 0), new MqttPublishVariableHeader(this.topic, this.messageId), Unpooled.buffer().writeBytes(this.payload));
      }

      public PublishBuilder messageId(int var1) {
         this.messageId = var1;
         return this;
      }

      public PublishBuilder payload(ByteBuf var1) {
         this.payload = var1;
         return this;
      }

      public PublishBuilder qos(MqttQoS var1) {
         this.qos = var1;
         return this;
      }

      public PublishBuilder retained(boolean var1) {
         this.retained = var1;
         return this;
      }

      public PublishBuilder topicName(String var1) {
         this.topic = var1;
         return this;
      }
   }

   public static final class SubscribeBuilder {
      private int messageId;
      private List<MqttTopicSubscription> subscriptions;

      SubscribeBuilder() {
      }

      public SubscribeBuilder addSubscription(MqttQoS var1, String var2) {
         if (this.subscriptions == null) {
            this.subscriptions = new ArrayList(5);
         }

         this.subscriptions.add(new MqttTopicSubscription(var2, var1));
         return this;
      }

      public MqttSubscribeMessage build() {
         return new MqttSubscribeMessage(new MqttFixedHeader(MqttMessageType.SUBSCRIBE, false, MqttQoS.AT_LEAST_ONCE, false, 0), MqttMessageIdVariableHeader.from(this.messageId), new MqttSubscribePayload(this.subscriptions));
      }

      public SubscribeBuilder messageId(int var1) {
         this.messageId = var1;
         return this;
      }
   }

   public static final class UnsubscribeBuilder {
      private int messageId;
      private List<String> topicFilters;

      UnsubscribeBuilder() {
      }

      public UnsubscribeBuilder addTopicFilter(String var1) {
         if (this.topicFilters == null) {
            this.topicFilters = new ArrayList(5);
         }

         this.topicFilters.add(var1);
         return this;
      }

      public MqttUnsubscribeMessage build() {
         return new MqttUnsubscribeMessage(new MqttFixedHeader(MqttMessageType.UNSUBSCRIBE, false, MqttQoS.AT_LEAST_ONCE, false, 0), MqttMessageIdVariableHeader.from(this.messageId), new MqttUnsubscribePayload(this.topicFilters));
      }

      public UnsubscribeBuilder messageId(int var1) {
         this.messageId = var1;
         return this;
      }
   }
}
