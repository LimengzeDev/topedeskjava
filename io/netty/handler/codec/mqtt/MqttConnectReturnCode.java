package io.netty.handler.codec.mqtt;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public enum MqttConnectReturnCode {
   private static final MqttConnectReturnCode[] $VALUES;
   CONNECTION_ACCEPTED,
   CONNECTION_REFUSED_BAD_USER_NAME_OR_PASSWORD,
   CONNECTION_REFUSED_IDENTIFIER_REJECTED,
   CONNECTION_REFUSED_NOT_AUTHORIZED,
   CONNECTION_REFUSED_SERVER_UNAVAILABLE,
   CONNECTION_REFUSED_UNACCEPTABLE_PROTOCOL_VERSION;

   private static final Map<Byte, MqttConnectReturnCode> VALUE_TO_CODE_MAP;
   private final byte byteValue;

   static {
      int var0 = 0;
      MqttConnectReturnCode var6 = new MqttConnectReturnCode("CONNECTION_ACCEPTED", 0, (byte)0);
      CONNECTION_ACCEPTED = var6;
      MqttConnectReturnCode var7 = new MqttConnectReturnCode("CONNECTION_REFUSED_UNACCEPTABLE_PROTOCOL_VERSION", 1, (byte)1);
      CONNECTION_REFUSED_UNACCEPTABLE_PROTOCOL_VERSION = var7;
      MqttConnectReturnCode var4 = new MqttConnectReturnCode("CONNECTION_REFUSED_IDENTIFIER_REJECTED", 2, (byte)2);
      CONNECTION_REFUSED_IDENTIFIER_REJECTED = var4;
      MqttConnectReturnCode var3 = new MqttConnectReturnCode("CONNECTION_REFUSED_SERVER_UNAVAILABLE", 3, (byte)3);
      CONNECTION_REFUSED_SERVER_UNAVAILABLE = var3;
      MqttConnectReturnCode var5 = new MqttConnectReturnCode("CONNECTION_REFUSED_BAD_USER_NAME_OR_PASSWORD", 4, (byte)4);
      CONNECTION_REFUSED_BAD_USER_NAME_OR_PASSWORD = var5;
      MqttConnectReturnCode var2 = new MqttConnectReturnCode("CONNECTION_REFUSED_NOT_AUTHORIZED", 5, (byte)5);
      CONNECTION_REFUSED_NOT_AUTHORIZED = var2;
      $VALUES = new MqttConnectReturnCode[]{var6, var7, var4, var3, var5, var2};
      HashMap var8 = new HashMap();
      MqttConnectReturnCode[] var9 = values();

      for(int var1 = var9.length; var0 < var1; ++var0) {
         var3 = var9[var0];
         var8.put(var3.byteValue, var3);
      }

      VALUE_TO_CODE_MAP = Collections.unmodifiableMap(var8);
   }

   private MqttConnectReturnCode(byte var3) {
      this.byteValue = var3;
   }

   public static MqttConnectReturnCode valueOf(byte var0) {
      Map var1 = VALUE_TO_CODE_MAP;
      if (var1.containsKey(var0)) {
         return (MqttConnectReturnCode)var1.get(var0);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("unknown connect return code: ");
         var2.append(var0 & 255);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public byte byteValue() {
      return this.byteValue;
   }
}
