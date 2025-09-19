package org.eclipse.paho.client.mqttv3.persist;

import java.util.Enumeration;
import java.util.Hashtable;
import org.eclipse.paho.client.mqttv3.MqttClientPersistence;
import org.eclipse.paho.client.mqttv3.MqttPersistable;
import org.eclipse.paho.client.mqttv3.MqttPersistenceException;

public class MemoryPersistence implements MqttClientPersistence {
   private Hashtable data;

   public void clear() throws MqttPersistenceException {
      this.data.clear();
   }

   public void close() throws MqttPersistenceException {
      this.data.clear();
   }

   public boolean containsKey(String var1) throws MqttPersistenceException {
      return this.data.containsKey(var1);
   }

   public MqttPersistable get(String var1) throws MqttPersistenceException {
      return (MqttPersistable)this.data.get(var1);
   }

   public Enumeration keys() throws MqttPersistenceException {
      return this.data.keys();
   }

   public void open(String var1, String var2) throws MqttPersistenceException {
      this.data = new Hashtable();
   }

   public void put(String var1, MqttPersistable var2) throws MqttPersistenceException {
      this.data.put(var1, var2);
   }

   public void remove(String var1) throws MqttPersistenceException {
      this.data.remove(var1);
   }
}
