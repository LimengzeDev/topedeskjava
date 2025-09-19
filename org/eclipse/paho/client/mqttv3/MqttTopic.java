package org.eclipse.paho.client.mqttv3;

import java.io.UnsupportedEncodingException;
import org.eclipse.paho.client.mqttv3.internal.ClientComms;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPublish;
import org.eclipse.paho.client.mqttv3.util.Strings;

public class MqttTopic {
   private static final int MAX_TOPIC_LEN = 65535;
   private static final int MIN_TOPIC_LEN = 1;
   public static final String MULTI_LEVEL_WILDCARD = "#";
   public static final String MULTI_LEVEL_WILDCARD_PATTERN = "/#";
   private static final char NUL = '\u0000';
   public static final String SINGLE_LEVEL_WILDCARD = "+";
   public static final String TOPIC_LEVEL_SEPARATOR = "/";
   public static final String TOPIC_WILDCARDS = "#+";
   private ClientComms comms;
   private String name;

   public MqttTopic(String var1, ClientComms var2) {
      this.comms = var2;
      this.name = var1;
   }

   private MqttPublish createPublish(MqttMessage var1) {
      return new MqttPublish(this.getName(), var1);
   }

   public static boolean isMatched(String var0, String var1) throws IllegalArgumentException {
      int var6 = var1.length();
      int var5 = var0.length();
      validate(var0, true);
      validate(var1, false);
      if (var0.equals(var1)) {
         return true;
      } else {
         int var4 = 0;

         int var2;
         for(var2 = 0; var4 < var5 && var2 < var6 && (var1.charAt(var2) != '/' || var0.charAt(var4) == '/') && (var0.charAt(var4) == '+' || var0.charAt(var4) == '#' || var0.charAt(var4) == var1.charAt(var2)); ++var2) {
            if (var0.charAt(var4) == '+') {
               int var3 = var2;

               while(true) {
                  int var7 = var3 + 1;
                  var2 = var3;
                  if (var7 >= var6) {
                     break;
                  }

                  if (var1.charAt(var7) == '/') {
                     var2 = var3;
                     break;
                  }

                  ++var3;
               }
            } else if (var0.charAt(var4) == '#') {
               var2 = var6 - 1;
            }

            ++var4;
         }

         return var2 == var6 && var4 == var5;
      }
   }

   public static void validate(String var0, boolean var1) throws IllegalArgumentException {
      int var2;
      try {
         var2 = var0.getBytes("UTF-8").length;
      } catch (UnsupportedEncodingException var4) {
         throw new IllegalStateException(var4.getMessage());
      }

      if (var2 >= 1 && var2 <= 65535) {
         if (var1) {
            if (!Strings.equalsAny(var0, new String[]{"#", "+"})) {
               if (Strings.countMatches(var0, "#") > 1 || var0.contains("#") && !var0.endsWith("/#")) {
                  StringBuilder var3 = new StringBuilder("Invalid usage of multi-level wildcard in topic string: ");
                  var3.append(var0);
                  throw new IllegalArgumentException(var3.toString());
               } else {
                  validateSingleLevelWildcard(var0);
               }
            }
         } else if (Strings.containsAny(var0, (CharSequence)"#+")) {
            throw new IllegalArgumentException("The topic name MUST NOT contain any wildcard characters (#+)");
         }
      } else {
         throw new IllegalArgumentException(String.format("Invalid topic length, should be in range[%d, %d]!", new Integer(1), new Integer(65535)));
      }
   }

   private static void validateSingleLevelWildcard(String var0) {
      char var5 = "+".charAt(0);
      char var7 = "/".charAt(0);
      char[] var8 = var0.toCharArray();
      int var6 = var8.length;

      int var4;
      for(int var1 = 0; var1 < var6; var1 = var4) {
         int var2 = var1 - 1;
         char var9;
         if (var2 >= 0) {
            var9 = var8[var2];
         } else {
            var9 = 0;
         }

         var4 = var1 + 1;
         char var3;
         if (var4 < var6) {
            var3 = var8[var4];
         } else {
            var3 = 0;
         }

         if (var8[var1] == var5 && (var9 != var7 && var9 != 0 || var3 != var7 && var3 != 0)) {
            throw new IllegalArgumentException(String.format("Invalid usage of single-level wildcard in topic string '%s'!", var0));
         }
      }

   }

   public String getName() {
      return this.name;
   }

   public MqttDeliveryToken publish(MqttMessage var1) throws MqttException, MqttPersistenceException {
      MqttDeliveryToken var2 = new MqttDeliveryToken(this.comms.getClient().getClientId());
      var2.setMessage(var1);
      this.comms.sendNoWait(this.createPublish(var1), var2);
      var2.internalTok.waitUntilSent();
      return var2;
   }

   public MqttDeliveryToken publish(byte[] var1, int var2, boolean var3) throws MqttException, MqttPersistenceException {
      MqttMessage var4 = new MqttMessage(var1);
      var4.setQos(var2);
      var4.setRetained(var3);
      return this.publish(var4);
   }

   public String toString() {
      return this.getName();
   }
}
