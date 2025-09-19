package org.eclipse.paho.android.service;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Iterator;
import java.util.UUID;
import org.eclipse.paho.client.mqttv3.MqttMessage;

class DatabaseMessageStore implements MessageStore {
   private static final String ARRIVED_MESSAGE_TABLE_NAME = "MqttArrivedMessageTable";
   private static final String MTIMESTAMP = "mtimestamp";
   private static final String TAG = "DatabaseMessageStore";
   private SQLiteDatabase db = null;
   private MQTTDatabaseHelper mqttDb = null;
   private MqttTraceHandler traceHandler = null;

   public DatabaseMessageStore(MqttService var1, Context var2) {
      this.traceHandler = var1;
      this.mqttDb = new MQTTDatabaseHelper(this.traceHandler, var2);
      this.traceHandler.traceDebug("DatabaseMessageStore", "DatabaseMessageStore<init> complete");
   }

   private int getArrivedRowCount(String var1) {
      int var2 = 0;
      Cursor var3 = this.db.query("MqttArrivedMessageTable", new String[]{"messageId"}, "clientHandle=?", new String[]{var1}, (String)null, (String)null, (String)null);
      if (var3.moveToFirst()) {
         var2 = var3.getInt(0);
      }

      var3.close();
      return var2;
   }

   public void clearArrivedMessages(String var1) {
      this.db = this.mqttDb.getWritableDatabase();
      int var2;
      if (var1 == null) {
         this.traceHandler.traceDebug("DatabaseMessageStore", "clearArrivedMessages: clearing the table");
         var2 = this.db.delete("MqttArrivedMessageTable", (String)null, (String[])null);
      } else {
         MqttTraceHandler var4 = this.traceHandler;
         StringBuilder var3 = new StringBuilder();
         var3.append("clearArrivedMessages: clearing the table of ");
         var3.append(var1);
         var3.append(" messages");
         var4.traceDebug("DatabaseMessageStore", var3.toString());
         var2 = this.db.delete("MqttArrivedMessageTable", "clientHandle=?", new String[]{var1});
      }

      MqttTraceHandler var6 = this.traceHandler;
      StringBuilder var5 = new StringBuilder();
      var5.append("clearArrivedMessages: rows affected = ");
      var5.append(var2);
      var6.traceDebug("DatabaseMessageStore", var5.toString());
   }

   public void close() {
      SQLiteDatabase var1 = this.db;
      if (var1 != null) {
         var1.close();
      }

   }

   public boolean discardArrived(String var1, String var2) {
      this.db = this.mqttDb.getWritableDatabase();
      MqttTraceHandler var4 = this.traceHandler;
      StringBuilder var5 = new StringBuilder();
      var5.append("discardArrived{");
      var5.append(var1);
      var5.append("}, {");
      var5.append(var2);
      var5.append("}");
      var4.traceDebug("DatabaseMessageStore", var5.toString());

      int var3;
      try {
         var3 = this.db.delete("MqttArrivedMessageTable", "messageId=? AND clientHandle=?", new String[]{var2, var1});
      } catch (SQLException var6) {
         this.traceHandler.traceException("DatabaseMessageStore", "discardArrived", var6);
         throw var6;
      }

      MqttTraceHandler var7;
      if (var3 != 1) {
         var7 = this.traceHandler;
         StringBuilder var9 = new StringBuilder();
         var9.append("discardArrived - Error deleting message {");
         var9.append(var2);
         var9.append("} from database: Rows affected = ");
         var9.append(var3);
         var7.traceError("DatabaseMessageStore", var9.toString());
         return false;
      } else {
         var3 = this.getArrivedRowCount(var1);
         var7 = this.traceHandler;
         StringBuilder var8 = new StringBuilder();
         var8.append("discardArrived - Message deleted successfully. - messages in db for this clientHandle ");
         var8.append(var3);
         var7.traceDebug("DatabaseMessageStore", var8.toString());
         return true;
      }
   }

   public Iterator<MessageStore.StoredMessage> getAllArrivedMessages(String var1) {
      return new Iterator<MessageStore.StoredMessage>(this, var1) {
         private Cursor c;
         private boolean hasNext;
         private final String[] selectionArgs;
         final DatabaseMessageStore this$0;
         final String val$clientHandle;

         {
            this.this$0 = var1;
            this.val$clientHandle = var2;
            String[] var3 = new String[]{var2};
            this.selectionArgs = var3;
            var1.db = var1.mqttDb.getWritableDatabase();
            if (var2 == null) {
               this.c = var1.db.query("MqttArrivedMessageTable", (String[])null, (String)null, (String[])null, (String)null, (String)null, "mtimestamp ASC");
            } else {
               this.c = var1.db.query("MqttArrivedMessageTable", (String[])null, "clientHandle=?", var3, (String)null, (String)null, "mtimestamp ASC");
            }

            this.hasNext = this.c.moveToFirst();
         }

         protected void finalize() throws Throwable {
            this.c.close();
            super.finalize();
         }

         public boolean hasNext() {
            if (!this.hasNext) {
               this.c.close();
            }

            return this.hasNext;
         }

         public MessageStore.StoredMessage next() {
            Cursor var4 = this.c;
            String var9 = var4.getString(var4.getColumnIndex("messageId"));
            Cursor var5 = this.c;
            String var10 = var5.getString(var5.getColumnIndex("clientHandle"));
            Cursor var6 = this.c;
            String var11 = var6.getString(var6.getColumnIndex("destinationName"));
            Cursor var7 = this.c;
            byte[] var12 = var7.getBlob(var7.getColumnIndex("payload"));
            Cursor var8 = this.c;
            int var1 = var8.getInt(var8.getColumnIndex("qos"));
            var8 = this.c;
            boolean var2 = Boolean.parseBoolean(var8.getString(var8.getColumnIndex("retained")));
            var8 = this.c;
            boolean var3 = Boolean.parseBoolean(var8.getString(var8.getColumnIndex("duplicate")));
            MqttMessageHack var13 = this.this$0.new MqttMessageHack(this.this$0, var12);
            var13.setQos(var1);
            var13.setRetained(var2);
            var13.setDuplicate(var3);
            this.hasNext = this.c.moveToNext();
            return this.this$0.new DbStoredData(this.this$0, var9, var10, var11, var13);
         }

         public void remove() {
            throw new UnsupportedOperationException();
         }
      };
   }

   public String storeArrived(String var1, String var2, MqttMessage var3) {
      this.db = this.mqttDb.getWritableDatabase();
      MqttTraceHandler var8 = this.traceHandler;
      StringBuilder var7 = new StringBuilder();
      var7.append("storeArrived{");
      var7.append(var1);
      var7.append("}, {");
      var7.append(var3.toString());
      var7.append("}");
      var8.traceDebug("DatabaseMessageStore", var7.toString());
      byte[] var13 = var3.getPayload();
      int var4 = var3.getQos();
      boolean var6 = var3.isRetained();
      boolean var5 = var3.isDuplicate();
      ContentValues var14 = new ContentValues();
      String var12 = UUID.randomUUID().toString();
      var14.put("messageId", var12);
      var14.put("clientHandle", var1);
      var14.put("destinationName", var2);
      var14.put("payload", var13);
      var14.put("qos", var4);
      var14.put("retained", var6);
      var14.put("duplicate", var5);
      var14.put("mtimestamp", System.currentTimeMillis());

      try {
         this.db.insertOrThrow("MqttArrivedMessageTable", (String)null, var14);
      } catch (SQLException var9) {
         this.traceHandler.traceException("DatabaseMessageStore", "onUpgrade", var9);
         throw var9;
      }

      var4 = this.getArrivedRowCount(var1);
      MqttTraceHandler var11 = this.traceHandler;
      StringBuilder var10 = new StringBuilder();
      var10.append("storeArrived: inserted message with id of {");
      var10.append(var12);
      var10.append("} - Number of messages in database for this clientHandle = ");
      var10.append(var4);
      var11.traceDebug("DatabaseMessageStore", var10.toString());
      return var12;
   }

   private class DbStoredData implements MessageStore.StoredMessage {
      private String clientHandle;
      private MqttMessage message;
      private String messageId;
      final DatabaseMessageStore this$0;
      private String topic;

      DbStoredData(DatabaseMessageStore var1, String var2, String var3, String var4, MqttMessage var5) {
         this.this$0 = var1;
         this.messageId = var2;
         this.topic = var4;
         this.message = var5;
      }

      public String getClientHandle() {
         return this.clientHandle;
      }

      public MqttMessage getMessage() {
         return this.message;
      }

      public String getMessageId() {
         return this.messageId;
      }

      public String getTopic() {
         return this.topic;
      }
   }

   private static class MQTTDatabaseHelper extends SQLiteOpenHelper {
      private static final String DATABASE_NAME = "mqttAndroidService.db";
      private static final int DATABASE_VERSION = 1;
      private static final String TAG = "MQTTDatabaseHelper";
      private MqttTraceHandler traceHandler = null;

      public MQTTDatabaseHelper(MqttTraceHandler var1, Context var2) {
         super(var2, "mqttAndroidService.db", (SQLiteDatabase.CursorFactory)null, 1);
         this.traceHandler = var1;
      }

      public void onCreate(SQLiteDatabase var1) {
         MqttTraceHandler var3 = this.traceHandler;
         StringBuilder var2 = new StringBuilder();
         var2.append("onCreate {");
         var2.append("CREATE TABLE MqttArrivedMessageTable(messageId TEXT PRIMARY KEY, clientHandle TEXT, destinationName TEXT, payload BLOB, qos INTEGER, retained TEXT, duplicate TEXT, mtimestamp INTEGER);");
         var2.append("}");
         var3.traceDebug("MQTTDatabaseHelper", var2.toString());

         try {
            var1.execSQL("CREATE TABLE MqttArrivedMessageTable(messageId TEXT PRIMARY KEY, clientHandle TEXT, destinationName TEXT, payload BLOB, qos INTEGER, retained TEXT, duplicate TEXT, mtimestamp INTEGER);");
            this.traceHandler.traceDebug("MQTTDatabaseHelper", "created the table");
         } catch (SQLException var4) {
            this.traceHandler.traceException("MQTTDatabaseHelper", "onCreate", var4);
            throw var4;
         }
      }

      public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
         this.traceHandler.traceDebug("MQTTDatabaseHelper", "onUpgrade");

         try {
            var1.execSQL("DROP TABLE IF EXISTS MqttArrivedMessageTable");
         } catch (SQLException var4) {
            this.traceHandler.traceException("MQTTDatabaseHelper", "onUpgrade", var4);
            throw var4;
         }

         this.onCreate(var1);
         this.traceHandler.traceDebug("MQTTDatabaseHelper", "onUpgrade complete");
      }
   }

   private class MqttMessageHack extends MqttMessage {
      final DatabaseMessageStore this$0;

      public MqttMessageHack(DatabaseMessageStore var1, byte[] var2) {
         super(var2);
         this.this$0 = var1;
      }

      protected void setDuplicate(boolean var1) {
         super.setDuplicate(var1);
      }
   }
}
