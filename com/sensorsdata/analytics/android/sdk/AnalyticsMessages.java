package com.sensorsdata.analytics.android.sdk;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.sensorsdata.analytics.android.sdk.data.DbAdapter;
import com.sensorsdata.analytics.android.sdk.exceptions.ConnectErrorException;
import com.sensorsdata.analytics.android.sdk.exceptions.InvalidDataException;
import com.sensorsdata.analytics.android.sdk.exceptions.ResponseErrorException;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

class AnalyticsMessages {
   private static final int DELETE_ALL = 4;
   private static final int FLUSH_QUEUE = 3;
   private static final Map<Context, AnalyticsMessages> S_INSTANCES = new HashMap();
   private static final String TAG = "SA.AnalyticsMessages";
   private final Context mContext;
   private final DbAdapter mDbAdapter;
   private SensorsDataAPI mSensorsDataAPI;
   private final Worker mWorker;

   private AnalyticsMessages(Context var1, SensorsDataAPI var2) {
      this.mContext = var1;
      this.mDbAdapter = DbAdapter.getInstance();
      this.mWorker = new Worker(this);
      this.mSensorsDataAPI = var2;
   }

   // $FF: synthetic method
   static void access$000(AnalyticsMessages var0) {
      var0.sendData();
   }

   // $FF: synthetic method
   static DbAdapter access$100(AnalyticsMessages var0) {
      return var0.mDbAdapter;
   }

   private void closeStream(BufferedOutputStream var1, OutputStream var2, InputStream var3, HttpURLConnection var4) {
      if (var1 != null) {
         try {
            var1.close();
         } catch (Exception var8) {
            SALog.i("SA.AnalyticsMessages", var8.getMessage());
         }
      }

      if (var2 != null) {
         try {
            var2.close();
         } catch (Exception var7) {
            SALog.i("SA.AnalyticsMessages", var7.getMessage());
         }
      }

      if (var3 != null) {
         try {
            var3.close();
         } catch (Exception var6) {
            SALog.i("SA.AnalyticsMessages", var6.getMessage());
         }
      }

      if (var4 != null) {
         try {
            var4.disconnect();
         } catch (Exception var5) {
            SALog.i("SA.AnalyticsMessages", var5.getMessage());
         }
      }

   }

   private String encodeData(String param1) throws InvalidDataException {
      // $FF: Couldn't be decompiled
   }

   public static AnalyticsMessages getInstance(Context var0, SensorsDataAPI var1) {
      Map var2 = S_INSTANCES;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label195: {
         AnalyticsMessages var24;
         label189: {
            Context var3;
            try {
               var3 = var0.getApplicationContext();
               if (!var2.containsKey(var3)) {
                  var24 = new AnalyticsMessages(var3, var1);
                  var2.put(var3, var24);
                  break label189;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label195;
            }

            try {
               var24 = (AnalyticsMessages)var2.get(var3);
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label195;
            }
         }

         label180:
         try {
            return var24;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label180;
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   private boolean isDeleteEventsByCode(int var1) {
      boolean var2;
      if (var1 == 404 || var1 == 403 || var1 >= 500 && var1 < 600) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private void sendData() {
      // $FF: Couldn't be decompiled
   }

   private void sendHttpRequest(String param1, String param2, String param3, String param4, boolean param5) throws ConnectErrorException, ResponseErrorException {
      // $FF: Couldn't be decompiled
   }

   private static byte[] slurp(InputStream var0) throws IOException {
      ByteArrayOutputStream var2 = new ByteArrayOutputStream();
      byte[] var3 = new byte[8192];

      while(true) {
         int var1 = var0.read(var3, 0, 8192);
         if (var1 == -1) {
            var2.flush();
            return var2.toByteArray();
         }

         var2.write(var3, 0, var1);
      }
   }

   void deleteAll() {
      Message var1 = Message.obtain();
      var1.what = 4;
      this.mWorker.runMessage(var1);
   }

   void enqueueEventMessage(String param1, JSONObject param2) {
      // $FF: Couldn't be decompiled
   }

   void flush() {
      Message var1 = Message.obtain();
      var1.what = 3;
      this.mWorker.runMessage(var1);
   }

   void flush(long var1) {
      Message var3 = Message.obtain();
      var3.what = 3;
      this.mWorker.runMessageOnce(var3, var1);
   }

   private class Worker {
      private Handler mHandler;
      private final Object mHandlerLock;
      final AnalyticsMessages this$0;

      Worker(AnalyticsMessages var1) {
         this.this$0 = var1;
         this.mHandlerLock = new Object();
         HandlerThread var2 = new HandlerThread("com.sensorsdata.analytics.android.sdk.AnalyticsMessages.Worker", 1);
         var2.start();
         this.mHandler = new AnalyticsMessageHandler(this, var2.getLooper());
      }

      void runMessage(Message var1) {
         Object var2 = this.mHandlerLock;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label241: {
            Handler var3;
            try {
               var3 = this.mHandler;
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label241;
            }

            if (var3 == null) {
               try {
                  StringBuilder var35 = new StringBuilder();
                  var35.append("Dead worker dropping a message: ");
                  var35.append(var1.what);
                  SALog.i("SA.AnalyticsMessages", var35.toString());
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label241;
               }
            } else {
               try {
                  var3.sendMessage(var1);
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label241;
               }
            }

            label228:
            try {
               return;
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label228;
            }
         }

         while(true) {
            Throwable var34 = var10000;

            try {
               throw var34;
            } catch (Throwable var29) {
               var10000 = var29;
               var10001 = false;
               continue;
            }
         }
      }

      void runMessageOnce(Message var1, long var2) {
         Object var4 = this.mHandlerLock;
         synchronized(var4){}

         Throwable var10000;
         boolean var10001;
         label253: {
            Handler var5;
            try {
               var5 = this.mHandler;
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break label253;
            }

            if (var5 == null) {
               try {
                  StringBuilder var37 = new StringBuilder();
                  var37.append("Dead worker dropping a message: ");
                  var37.append(var1.what);
                  SALog.i("SA.AnalyticsMessages", var37.toString());
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label253;
               }
            } else {
               try {
                  if (!var5.hasMessages(var1.what)) {
                     this.mHandler.sendMessageDelayed(var1, var2);
                  }
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label253;
               }
            }

            label240:
            try {
               return;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label240;
            }
         }

         while(true) {
            Throwable var36 = var10000;

            try {
               throw var36;
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               continue;
            }
         }
      }

      private class AnalyticsMessageHandler extends Handler {
         final Worker this$1;

         AnalyticsMessageHandler(Worker var1, Looper var2) {
            super(var2);
            this.this$1 = var1;
         }

         public void handleMessage(Message param1) {
            // $FF: Couldn't be decompiled
         }
      }
   }
}
