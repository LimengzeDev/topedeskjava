package com.sensorsdata.analytics.android.sdk.visual;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.visual.model.SnapInfo;
import com.sensorsdata.analytics.android.sdk.visual.snap.EditProtocol;
import com.sensorsdata.analytics.android.sdk.visual.snap.EditState;
import com.sensorsdata.analytics.android.sdk.visual.snap.ResourceReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import org.json.JSONObject;

public abstract class AbstractViewCrawler implements VTrack {
   private static final int MESSAGE_SEND_STATE_FOR_EDITING = 1;
   private static final String TAG = "SA.AbstractViewCrawler";
   public static final String TYPE_HEAT_MAP = "heat_map";
   public static final String TYPE_VISUAL = "visual";
   private final Activity mActivity;
   private String mAppVersion;
   private final EditState mEditState;
   private String mFeatureCode;
   private final LifecycleCallbacks mLifecycleCallbacks;
   private JSONObject mMessageObject;
   private final ViewCrawlerHandler mMessageThreadHandler;
   private String mPostUrl;
   private boolean mServiceRunning = false;
   private String mType;

   AbstractViewCrawler(Activity var1, String var2, String var3, String var4, String var5) {
      this.mActivity = var1;
      this.mFeatureCode = var3;
      EditState var9 = new EditState();
      this.mEditState = var9;
      this.mType = var5;
      var9.add(var1);
      this.mLifecycleCallbacks = new LifecycleCallbacks(this);

      try {
         this.mPostUrl = URLDecoder.decode(var4, "UTF-8");
         JSONObject var10 = new JSONObject("{\"type\":\"snapshot_request\",\"payload\":{\"config\":{\"classes\":[{\"name\":\"android.view.View\",\"properties\":[{\"name\":\"importantForAccessibility\",\"get\":{\"selector\":\"isImportantForAccessibility\",\"parameters\":[],\"result\":{\"type\":\"java.lang.Boolean\"}}},{\"name\":\"clickable\",\"get\":{\"selector\":\"isClickable\",\"parameters\":[],\"result\":{\"type\":\"java.lang.Boolean\"}}}]},{\"name\":\"android.widget.TextView\",\"properties\":[{\"name\":\"importantForAccessibility\",\"get\":{\"selector\":\"isImportantForAccessibility\",\"parameters\":[],\"result\":{\"type\":\"java.lang.Boolean\"}}},{\"name\":\"clickable\",\"get\":{\"selector\":\"isClickable\",\"parameters\":[],\"result\":{\"type\":\"java.lang.Boolean\"}}}]},{\"name\":\"android.widget.ImageView\",\"properties\":[{\"name\":\"importantForAccessibility\",\"get\":{\"selector\":\"isImportantForAccessibility\",\"parameters\":[],\"result\":{\"type\":\"java.lang.Boolean\"}}},{\"name\":\"clickable\",\"get\":{\"selector\":\"isClickable\",\"parameters\":[],\"result\":{\"type\":\"java.lang.Boolean\"}}}]}]}}}");
         this.mMessageObject = var10;
      } catch (Exception var7) {
         SALog.printStackTrace(var7);
         this.mMessageObject = null;
      }

      ((Application)this.mActivity.getApplicationContext()).registerActivityLifecycleCallbacks(this.mLifecycleCallbacks);

      try {
         this.mAppVersion = var1.getPackageManager().getPackageInfo(var1.getPackageName(), 0).versionName;
      } catch (Exception var6) {
         this.mAppVersion = "";
      }

      HandlerThread var8 = new HandlerThread(VisualizedAutoTrackViewCrawler.class.getCanonicalName(), 10);
      var8.start();
      this.mMessageThreadHandler = new ViewCrawlerHandler(this, this.mActivity, var8.getLooper(), var2);
   }

   // $FF: synthetic method
   static String access$400(AbstractViewCrawler var0) {
      return var0.mFeatureCode;
   }

   // $FF: synthetic method
   static String access$500(AbstractViewCrawler var0) {
      return var0.mAppVersion;
   }

   // $FF: synthetic method
   static String access$600(AbstractViewCrawler var0) {
      return var0.mType;
   }

   // $FF: synthetic method
   static String access$700(AbstractViewCrawler var0) {
      return var0.mPostUrl;
   }

   // $FF: synthetic method
   static ViewCrawlerHandler access$800(AbstractViewCrawler var0) {
      return var0.mMessageThreadHandler;
   }

   public boolean isServiceRunning() {
      return this.mServiceRunning;
   }

   public void startUpdates() {
      try {
         if (!TextUtils.isEmpty(this.mFeatureCode) && !TextUtils.isEmpty(this.mPostUrl)) {
            ((Application)this.mActivity.getApplicationContext()).registerActivityLifecycleCallbacks(this.mLifecycleCallbacks);
            this.mMessageThreadHandler.start();
            ViewCrawlerHandler var1 = this.mMessageThreadHandler;
            var1.sendMessage(var1.obtainMessage(1));
            this.mServiceRunning = true;
         }
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
      }

   }

   public void stopUpdates(boolean var1) {
      Exception var10000;
      label21: {
         boolean var10001;
         if (var1) {
            try {
               this.mFeatureCode = null;
               this.mPostUrl = null;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label21;
            }
         }

         try {
            this.mMessageThreadHandler.removeMessages(1);
            ((Application)this.mActivity.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.mLifecycleCallbacks);
            this.mServiceRunning = false;
            return;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      Exception var2 = var10000;
      SALog.printStackTrace(var2);
   }

   private class LifecycleCallbacks implements Application.ActivityLifecycleCallbacks {
      final AbstractViewCrawler this$0;

      private LifecycleCallbacks(AbstractViewCrawler var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      LifecycleCallbacks(AbstractViewCrawler var1, Object var2) {
         this(var1);
      }

      public void onActivityCreated(Activity var1, Bundle var2) {
      }

      public void onActivityDestroyed(Activity var1) {
      }

      public void onActivityPaused(Activity var1) {
         this.this$0.mEditState.remove(var1);
      }

      public void onActivityResumed(Activity var1) {
         this.this$0.mEditState.add(var1);
      }

      public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
      }

      public void onActivityStarted(Activity var1) {
      }

      public void onActivityStopped(Activity var1) {
      }
   }

   private class ViewCrawlerHandler extends Handler {
      private StringBuilder mLastImageHash;
      private final EditProtocol mProtocol;
      private ViewSnapshot mSnapshot;
      private boolean mUseGzip;
      final AbstractViewCrawler this$0;

      private ViewCrawlerHandler(AbstractViewCrawler var1, Context var2, Looper var3, String var4) {
         super(var3);
         this.this$0 = var1;
         this.mSnapshot = null;
         this.mProtocol = new EditProtocol(new ResourceReader.Ids(var4, var2));
         this.mLastImageHash = new StringBuilder();
         this.mUseGzip = true;
      }

      // $FF: synthetic method
      ViewCrawlerHandler(AbstractViewCrawler var1, Context var2, Looper var3, String var4, Object var5) {
         this(var1, var2, var3, var4);
      }

      private void onSnapFinished(SnapInfo var1) {
         if (var1 != null && !var1.isWebView) {
            WebNodesManager.getInstance().clear();
         }

      }

      private void postSnapshot(ByteArrayOutputStream param1) {
         // $FF: Couldn't be decompiled
      }

      private void sendSnapshot(JSONObject param1) {
         // $FF: Couldn't be decompiled
      }

      private byte[] slurp(InputStream var1) throws IOException {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();
         byte[] var4 = new byte[8192];

         while(true) {
            int var2 = var1.read(var4, 0, 8192);
            if (var2 == -1) {
               var3.flush();
               return var3.toByteArray();
            }

            var3.write(var4, 0, var2);
         }
      }

      public void handleMessage(Message var1) {
         if (var1.what == 1) {
            this.sendSnapshot(this.this$0.mMessageObject);
         }

      }

      public void start() {
      }
   }
}
