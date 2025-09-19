package org.eclipse.paho.client.mqttv3;

import java.util.Enumeration;

public interface MqttClientPersistence {
   void clear() throws MqttPersistenceException;

   void close() throws MqttPersistenceException;

   boolean containsKey(String var1) throws MqttPersistenceException;

   MqttPersistable get(String var1) throws MqttPersistenceException;

   Enumeration keys() throws MqttPersistenceException;

   void open(String var1, String var2) throws MqttPersistenceException;

   void put(String var1, MqttPersistable var2) throws MqttPersistenceException;

   void remove(String var1) throws MqttPersistenceException;
}
