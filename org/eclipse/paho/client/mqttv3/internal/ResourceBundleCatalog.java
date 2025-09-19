package org.eclipse.paho.client.mqttv3.internal;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class ResourceBundleCatalog extends MessageCatalog {
   private ResourceBundle bundle = ResourceBundle.getBundle("org.eclipse.paho.client.mqttv3.internal.nls.messages");

   protected String getLocalizedMessage(int var1) {
      try {
         String var2 = this.bundle.getString(Integer.toString(var1));
         return var2;
      } catch (MissingResourceException var3) {
         return "MqttException";
      }
   }
}
