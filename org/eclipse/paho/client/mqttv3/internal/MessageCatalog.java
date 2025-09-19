package org.eclipse.paho.client.mqttv3.internal;

public abstract class MessageCatalog {
   private static MessageCatalog INSTANCE;

   public static final String getMessage(int var0) {
      if (INSTANCE == null) {
         if (ExceptionHelper.isClassAvailable("java.util.ResourceBundle")) {
            try {
               INSTANCE = (MessageCatalog)Class.forName("org.eclipse.paho.client.mqttv3.internal.ResourceBundleCatalog").newInstance();
            } catch (Exception var3) {
               return "";
            }
         } else if (ExceptionHelper.isClassAvailable("org.eclipse.paho.client.mqttv3.internal.MIDPCatalog")) {
            try {
               INSTANCE = (MessageCatalog)Class.forName("org.eclipse.paho.client.mqttv3.internal.MIDPCatalog").newInstance();
            } catch (Exception var2) {
               return "";
            }
         }
      }

      return INSTANCE.getLocalizedMessage(var0);
   }

   protected abstract String getLocalizedMessage(int var1);
}
