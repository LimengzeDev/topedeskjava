package com.tpln.clauncher.notification;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"},
   d2 = {"Lcom/tpln/clauncher/notification/MqttConfigInstance;", "", "()V", "MQTT_CLIENT_ID_PREFIX", "", "MQTT_MAIN_TOPIC", "MQTT_REPLY_TOPIC_PREFIX", "MQTT_SERVER_URL_QA", "MQTT_SERVER_URL_RELEASE", "MQTT_WILL_TOPIC", "getMqttClientId", "studentId", "getMqttReplyTopic", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class MqttConfigInstance {
   public static final MqttConfigInstance INSTANCE = new MqttConfigInstance();
   private static final String MQTT_CLIENT_ID_PREFIX = "GID_CHINESE_WEEKLY@@@";
   public static final String MQTT_MAIN_TOPIC = "MESSAGE_CENTER_MAIN_TOPIC";
   private static final String MQTT_REPLY_TOPIC_PREFIX = "MESSAGE_CENTER_REPLAY_TOPIC/weeklystu";
   public static final String MQTT_SERVER_URL_QA = "tcp://qa-emqx.tope365.com:1883";
   public static final String MQTT_SERVER_URL_RELEASE = "tcp://prod-emqx.tope365.com:1883";
   public static final String MQTT_WILL_TOPIC = "MESSAGE_CENTER_WILL_TOPIC";

   private MqttConfigInstance() {
   }

   public final String getMqttClientId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "studentId");
      StringBuilder var2 = new StringBuilder();
      var2.append("GID_CHINESE_WEEKLY@@@");
      var2.append(var1);
      return var2.toString();
   }

   public final String getMqttReplyTopic(String var1) {
      Intrinsics.checkNotNullParameter(var1, "studentId");
      StringBuilder var2 = new StringBuilder();
      var2.append("MESSAGE_CENTER_REPLAY_TOPIC/weeklystu");
      var2.append(var1);
      return var2.toString();
   }
}
