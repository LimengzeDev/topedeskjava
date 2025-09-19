package com.sensorsdata.analytics.android.sdk.visual;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Base64OutputStream;
import android.util.DisplayMetrics;
import android.util.JsonWriter;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.AppStateManager;
import com.sensorsdata.analytics.android.sdk.R;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.util.AopUtil;
import com.sensorsdata.analytics.android.sdk.util.ReflectUtil;
import com.sensorsdata.analytics.android.sdk.util.ViewUtil;
import com.sensorsdata.analytics.android.sdk.util.WindowHelper;
import com.sensorsdata.analytics.android.sdk.visual.model.SnapInfo;
import com.sensorsdata.analytics.android.sdk.visual.model.ViewNode;
import com.sensorsdata.analytics.android.sdk.visual.model.WebNode;
import com.sensorsdata.analytics.android.sdk.visual.model.WebNodeInfo;
import com.sensorsdata.analytics.android.sdk.visual.snap.PropertyDescription;
import com.sensorsdata.analytics.android.sdk.visual.snap.ResourceIds;
import com.sensorsdata.analytics.android.sdk.visual.snap.SoftWareCanvas;
import com.sensorsdata.analytics.android.sdk.visual.snap.UIThreadSet;
import com.sensorsdata.analytics.android.sdk.visual.util.Dispatcher;
import com.sensorsdata.analytics.android.sdk.visual.util.VisualUtil;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class ViewSnapshot {
   private static final int JS_NOT_INTEGRATED_ALERT_TIME_OUT = 5000;
   private static final int MAX_CLASS_NAME_CACHE_SIZE = 255;
   private static final String TAG = "SA.Snapshot";
   private AlertRunnable mAlertRunnable;
   private final ClassNameCache mClassnameCache;
   private final Handler mMainThreadHandler;
   private final List<PropertyDescription> mProperties;
   private final ResourceIds mResourceIds;
   private final RootViewFinder mRootViewFinder;
   private SnapInfo mSnapInfo = new SnapInfo();

   public ViewSnapshot(List<PropertyDescription> var1, ResourceIds var2) {
      this.mProperties = var1;
      this.mResourceIds = var2;
      this.mMainThreadHandler = new Handler(Looper.getMainLooper());
      this.mRootViewFinder = new RootViewFinder();
      this.mClassnameCache = new ClassNameCache(255);
   }

   private void addProperties(JsonWriter var1, View var2) throws IOException {
      Class var6 = var2.getClass();
      Iterator var7 = this.mProperties.iterator();

      while(true) {
         while(true) {
            PropertyDescription var5;
            Object var8;
            do {
               do {
                  do {
                     if (!var7.hasNext()) {
                        return;
                     }

                     var5 = (PropertyDescription)var7.next();
                  } while(!var5.targetClass.isAssignableFrom(var6));
               } while(var5.accessor == null);

               var8 = var5.accessor.applyMethod(var2);
            } while(var8 == null);

            if (var8 instanceof Number) {
               var1.name(var5.name).value((Number)var8);
            } else if (var8 instanceof Boolean) {
               boolean var4 = (Boolean)var8;
               boolean var3 = var4;
               if (TextUtils.equals("clickable", var5.name)) {
                  if (VisualUtil.isSupportClick(var2)) {
                     var3 = true;
                  } else {
                     var3 = var4;
                     if (VisualUtil.isForbiddenClick(var2)) {
                        var3 = false;
                     }
                  }
               }

               var1.name(var5.name).value(var3);
            } else if (var8 instanceof ColorStateList) {
               var1.name(var5.name).value(((ColorStateList)var8).getDefaultColor());
            } else if (!(var8 instanceof Drawable)) {
               var1.name(var5.name).value(var8.toString());
            } else {
               Drawable var9 = (Drawable)var8;
               Rect var12 = var9.getBounds();
               var1.name(var5.name);
               var1.beginObject();
               var1.name("classes");
               var1.beginArray();

               for(Class var10 = var9.getClass(); var10 != Object.class; var10 = var10.getSuperclass()) {
                  var1.value(var10.getCanonicalName());
               }

               var1.endArray();
               var1.name("dimensions");
               var1.beginObject();
               var1.name("left").value((long)var12.left);
               var1.name("right").value((long)var12.right);
               var1.name("top").value((long)var12.top);
               var1.name("bottom").value((long)var12.bottom);
               var1.endObject();
               if (var9 instanceof ColorDrawable) {
                  ColorDrawable var11 = (ColorDrawable)var9;
                  var1.name("color").value((long)var11.getColor());
               }

               var1.endObject();
            }
         }
      }
   }

   private String getResName(View var1) {
      int var2 = var1.getId();
      return -1 == var2 ? null : this.mResourceIds.nameForId(var2);
   }

   private void getVisibleRect(View var1, Rect var2, boolean var3) {
      if (var3) {
         var1.getGlobalVisibleRect(var2);
      } else {
         int[] var4 = new int[2];
         var1.getLocationOnScreen(var4);
         var1.getLocalVisibleRect(var2);
         var2.offset(var4[0], var4[1]);
      }
   }

   private boolean isSnapShotUpdated(String var1, StringBuilder var2) {
      boolean var3;
      if (TextUtils.equals(var1, var2) && !WebNodesManager.getInstance().hasH5AlertInfo()) {
         var3 = false;
      } else {
         var3 = true;
      }

      if (var2 != null) {
         var2.delete(0, var2.length()).append(var1);
      }

      return var3;
   }

   private void mergeWebViewNodes(JsonWriter var1, WebNode var2, View var3, float var4) {
      IOException var10000;
      label160: {
         JsonWriter var10;
         boolean var10001;
         try {
            var1.beginObject();
            var1.name("hashCode").value(var2.getId());
            var10 = var1.name("index");
         } catch (IOException var27) {
            var10000 = var27;
            var10001 = false;
            break label160;
         }

         long var8 = 0L;

         try {
            var10.value(0L);
            if (!TextUtils.isEmpty(var2.get$element_selector())) {
               var1.name("element_selector").value(var2.get$element_selector());
            }
         } catch (IOException var26) {
            var10000 = var26;
            var10001 = false;
            break label160;
         }

         try {
            if (!TextUtils.isEmpty(var2.get$element_content())) {
               var1.name("element_content").value(var2.get$element_content());
            }
         } catch (IOException var25) {
            var10000 = var25;
            var10001 = false;
            break label160;
         }

         float var6;
         try {
            var10 = var1.name("element_level");
            SnapInfo var11 = this.mSnapInfo;
            int var7 = var11.elementLevel + 1;
            var11.elementLevel = var7;
            var10.value((long)var7);
            var1.name("h5_title").value(var2.get$title());
            var6 = var2.getScale();
         } catch (IOException var24) {
            var10000 = var24;
            var10001 = false;
            break label160;
         }

         float var5 = var4;
         if (var4 == 0.0F) {
            var5 = var6;
         }

         label139: {
            try {
               if (var3.getScrollX() == 0) {
                  var4 = var2.getLeft();
                  break label139;
               }
            } catch (IOException var23) {
               var10000 = var23;
               var10001 = false;
               break label160;
            }

            try {
               var4 = var2.getLeft() + var2.getScrollX();
            } catch (IOException var22) {
               var10000 = var22;
               var10001 = false;
               break label160;
            }
         }

         label129: {
            try {
               if (var3.getScrollY() == 0) {
                  var6 = var2.getTop();
                  break label129;
               }
            } catch (IOException var21) {
               var10000 = var21;
               var10001 = false;
               break label160;
            }

            try {
               var6 = var2.getTop() + var2.getScrollY();
            } catch (IOException var20) {
               var10000 = var20;
               var10001 = false;
               break label160;
            }
         }

         label118: {
            try {
               var1.name("left").value((long)((int)(var4 * var5)));
               var1.name("top").value((long)((int)(var6 * var5)));
               var1.name("width").value((long)((int)(var2.getWidth() * var5)));
               var1.name("height").value((long)((int)(var2.getHeight() * var5)));
               var1.name("scrollX").value(0L);
               var1.name("scrollY").value(0L);
               var10 = var1.name("visibility");
               if (var2.isVisibility()) {
                  break label118;
               }
            } catch (IOException var19) {
               var10000 = var19;
               var10001 = false;
               break label160;
            }

            var8 = 8L;
         }

         Class var31;
         try {
            var10.value(var8);
            var1.name("url").value(var2.get$url());
            var1.name("clickable").value(true);
            var1.name("importantForAccessibility").value(true);
            var1.name("is_h5").value(true);
            var1.name("classes");
            var1.beginArray();
            var1.value(var2.getTagName());
            var31 = var3.getClass();
         } catch (IOException var18) {
            var10000 = var18;
            var10001 = false;
            break label160;
         }

         Class var32;
         do {
            try {
               var1.value(var31.getCanonicalName());
               var32 = var31.getSuperclass();
            } catch (IOException var17) {
               var10000 = var17;
               var10001 = false;
               break label160;
            }

            if (var32 == Object.class) {
               break;
            }

            var31 = var32;
         } while(var32 != null);

         List var29;
         try {
            var1.endArray();
            var29 = var2.getSubelements();
         } catch (IOException var16) {
            var10000 = var16;
            var10001 = false;
            break label160;
         }

         if (var29 != null) {
            label159: {
               Iterator var30;
               try {
                  if (var29.size() <= 0) {
                     break label159;
                  }

                  var1.name("subviews");
                  var1.beginArray();
                  var30 = var29.iterator();
               } catch (IOException var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label160;
               }

               while(true) {
                  try {
                     if (!var30.hasNext()) {
                        break;
                     }

                     var1.value((String)var30.next());
                  } catch (IOException var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label160;
                  }
               }

               try {
                  var1.endArray();
               } catch (IOException var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label160;
               }
            }
         }

         try {
            var1.endObject();
            return;
         } catch (IOException var12) {
            var10000 = var12;
            var10001 = false;
         }
      }

      IOException var28 = var10000;
      SALog.printStackTrace(var28);
   }

   private void reset() {
      this.mSnapInfo = new SnapInfo();
      ViewUtil.clear();
   }

   private void snapshotView(JsonWriter var1, View var2, int var3) throws IOException {
      boolean var8 = ViewUtil.isViewSelfVisible(var2);
      byte var6 = 0;
      int var7;
      ViewGroup var31;
      if (var8) {
         ArrayList var10 = null;
         ArrayList var9 = var10;
         if (ViewUtil.instanceOfWebView(var2)) {
            this.mSnapInfo.isWebView = true;
            CountDownLatch var15 = new CountDownLatch(1);

            try {
               Runnable var11 = new Runnable(this, var2, var15) {
                  final ViewSnapshot this$0;
                  final CountDownLatch val$latch;
                  final View val$view;

                  {
                     this.this$0 = var1;
                     this.val$view = var2;
                     this.val$latch = var3;
                  }

                  public void run() {
                     String var2 = (String)ReflectUtil.callMethod(this.val$view, "getUrl");
                     if (!TextUtils.isEmpty(var2)) {
                        this.this$0.mSnapInfo.webViewUrl = var2;
                        Float var1 = (Float)ReflectUtil.callMethod(this.val$view, "getScale");
                        if (var1 != null) {
                           this.this$0.mSnapInfo.webViewScale = var1;
                        }

                        this.val$latch.countDown();
                        if (WebNodesManager.getInstance().getWebNodes(var2) == null) {
                           SensorsDataAutoTrackHelper.loadUrl(this.val$view, "javascript:window.sensorsdata_app_call_js('visualized')");
                        }
                     } else {
                        this.val$latch.countDown();
                     }

                  }
               };
               var2.post(var11);
            } catch (Exception var14) {
               SALog.printStackTrace(var14);
            }

            try {
               var15.await(500L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException var13) {
               SALog.printStackTrace(var13);
            }

            StringBuilder var16 = new StringBuilder();
            var16.append("WebView url: ");
            var16.append(this.mSnapInfo.webViewUrl);
            SALog.i("SA.Snapshot", var16.toString());
            var9 = var10;
            if (!TextUtils.isEmpty(this.mSnapInfo.webViewUrl)) {
               WebNodeInfo var20 = WebNodesManager.getInstance().getWebNodes(this.mSnapInfo.webViewUrl);
               if (var20 != null) {
                  if (var20.getStatus() == WebNodeInfo.Status.SUCCESS) {
                     List var21 = var20.getWebNodes();
                     var9 = var10;
                     if (var21 != null) {
                        var9 = var10;
                        if (var21.size() > 0) {
                           var10 = new ArrayList();
                           Iterator var23 = var21.iterator();

                           while(true) {
                              var9 = var10;
                              if (!var23.hasNext()) {
                                 break;
                              }

                              WebNode var26 = (WebNode)var23.next();
                              this.mergeWebViewNodes(var1, var26, var2, this.mSnapInfo.webViewScale);
                              var10.add(var26.getId());
                           }
                        }
                     }
                  } else {
                     var9 = var10;
                     if (var20.getStatus() == WebNodeInfo.Status.FAILURE) {
                        this.mSnapInfo.alertInfos = var20.getAlertInfos();
                        var9 = var10;
                     }
                  }
               } else {
                  if (this.mAlertRunnable == null) {
                     this.mAlertRunnable = new AlertRunnable(this.mSnapInfo.webViewUrl);
                  }

                  Dispatcher.getInstance().postDelayed(this.mAlertRunnable, 5000L);
                  var9 = var10;
               }
            }
         }

         var1.beginObject();
         var1.name("hashCode").value((long)var2.hashCode());
         var1.name("id").value((long)var2.getId());
         var1.name("index").value((long)VisualUtil.getChildIndex(var2.getParent(), var2));
         JsonWriter var17 = var1.name("element_level");
         SnapInfo var24 = this.mSnapInfo;
         var7 = var24.elementLevel + 1;
         var24.elementLevel = var7;
         var17.value((long)var7);
         var1.name("element_selector").value(ViewUtil.getElementSelector(var2));
         JSONObject var27 = VisualUtil.getScreenNameAndTitle(var2, this.mSnapInfo);
         String var18;
         if (var27 != null) {
            var18 = var27.optString("$screen_name");
            String var29 = var27.optString("$title");
            if (!TextUtils.isEmpty(var18)) {
               var1.name("screen_name").value(var18);
            }

            if (!TextUtils.isEmpty(var29)) {
               var1.name("title").value(var29);
            }
         }

         ViewNode var19 = ViewUtil.getViewNode(var2, var3);
         if (var19 != null) {
            if (!TextUtils.isEmpty(var19.getViewPath())) {
               var1.name("element_path").value(var19.getViewPath());
            }

            if (!TextUtils.isEmpty(var19.getViewPosition())) {
               var1.name("element_position").value(var19.getViewPosition());
            }

            if (!TextUtils.isEmpty(var19.getViewContent()) && VisualUtil.isSupportElementContent(var2)) {
               var1.name("element_content").value(var19.getViewContent());
            }
         }

         var1.name("sa_id_name").value(this.getResName(var2));

         try {
            var18 = (String)var2.getTag(R.id.sensors_analytics_tag_view_id);
            if (!TextUtils.isEmpty(var18)) {
               var1.name("sa_id_name").value(var18);
            }
         } catch (Exception var12) {
            SALog.printStackTrace(var12);
         }

         if (!WindowHelper.isMainWindow(var2.getRootView())) {
            if (WindowHelper.isDecorView(var2.getClass())) {
               DisplayMetrics var28 = var2.getContext().getResources().getDisplayMetrics();
               var7 = var28.widthPixels;
               var3 = var28.heightPixels;
               var1.name("top").value((long)var2.getTop());
               var1.name("left").value((long)var2.getLeft());
               var1.name("width").value((long)var7);
               var1.name("height").value((long)var3);
            } else {
               ViewParent var22 = var2.getParent();
               if (var22 != null && WindowHelper.isDecorView(var22.getClass())) {
                  Rect var25 = new Rect();
                  this.getVisibleRect(var2, var25, false);
                  var1.name("top").value((long)var25.top);
                  var1.name("left").value((long)var25.left);
                  var1.name("width").value((long)var25.width());
                  var1.name("height").value((long)var25.height());
               } else {
                  var1.name("top").value((long)var2.getTop());
                  var1.name("left").value((long)var2.getLeft());
                  var1.name("width").value((long)var2.getWidth());
                  var1.name("height").value((long)var2.getHeight());
               }
            }
         } else {
            var1.name("top").value((long)var2.getTop());
            var1.name("left").value((long)var2.getLeft());
            var1.name("width").value((long)var2.getWidth());
            var1.name("height").value((long)var2.getHeight());
         }

         var7 = var2.getScrollX();
         var3 = var7;
         if (var2 instanceof TextView) {
            var3 = var7;
            if (((TextView)var2).getMaxLines() == 1) {
               var3 = 0;
            }
         }

         var1.name("scrollX").value((long)var3);
         var1.name("scrollY").value((long)var2.getScrollY());
         var1.name("visibility").value((long)VisualUtil.getVisibility(var2));
         var3 = VERSION.SDK_INT;
         float var4 = 0.0F;
         float var5;
         if (var3 >= 11) {
            var4 = var2.getTranslationX();
            var5 = var2.getTranslationY();
         } else {
            var5 = 0.0F;
         }

         var1.name("translationX").value((double)var4);
         var1.name("translationY").value((double)var5);
         var1.name("classes");
         var1.beginArray();
         Class var30 = var2.getClass();

         Class var32;
         do {
            var1.value((String)this.mClassnameCache.get(var30));
            var32 = var30.getSuperclass();
            if (var32 == Object.class) {
               break;
            }

            var30 = var32;
         } while(var32 != null);

         var1.endArray();
         this.addProperties(var1, var2);
         ViewGroup.LayoutParams var34 = var2.getLayoutParams();
         if (var34 instanceof RelativeLayout.LayoutParams) {
            int[] var35 = ((RelativeLayout.LayoutParams)var34).getRules();
            var1.name("layoutRules");
            var1.beginArray();
            var7 = var35.length;

            for(var3 = 0; var3 < var7; ++var3) {
               var1.value((long)var35[var3]);
            }

            var1.endArray();
         }

         var1.name("subviews");
         var1.beginArray();
         if (var9 != null && var9.size() > 0) {
            Iterator var33 = var9.iterator();

            while(var33.hasNext()) {
               var1.value((String)var33.next());
            }
         } else if (var2 instanceof ViewGroup) {
            var31 = (ViewGroup)var2;
            var7 = var31.getChildCount();

            for(var3 = 0; var3 < var7; ++var3) {
               View var36 = var31.getChildAt(var3);
               if (var36 != null) {
                  var1.value((long)var36.hashCode());
               }
            }
         }

         var1.endArray();
         var1.endObject();
      }

      if (var2 instanceof ViewGroup) {
         var31 = (ViewGroup)var2;
         var7 = var31.getChildCount();

         for(var3 = var6; var3 < var7; ++var3) {
            var2 = var31.getChildAt(var3);
            if (var2 != null) {
               this.snapshotView(var1, var2, var3);
            }
         }
      }

   }

   private void snapshotViewHierarchy(JsonWriter var1, View var2) throws IOException {
      this.reset();
      var1.beginArray();
      this.snapshotView(var1, var2, 0);
      var1.endArray();
   }

   public SnapInfo snapshots(UIThreadSet<Activity> param1, OutputStream param2, StringBuilder param3) throws IOException {
      // $FF: Couldn't be decompiled
   }

   public static class AlertRunnable implements Runnable {
      private String url;

      AlertRunnable(String var1) {
         this.url = var1;
      }

      public void run() {
         if (WebNodesManager.getInstance().getWebNodes(this.url) == null) {
            SALog.i("SA.Snapshot", "H5 页面未集成 Web JS SDK");
            WebNodesManager.getInstance().handlerFailure(this.url, "{\"callType\":\"app_alert\",\"data\":[{\"title\":\"当前页面无法进行可视化全埋点\",\"message\":\"此页面未集成 Web JS SDK 或者 Web JS SDK 版本过低，请集成最新版 Web JS SDK\",\"link_text\":\"配置文档\",\"link_url\":\"https://manual.sensorsdata.cn/sa/latest/tech_sdk_client_web_use-7545346.html\"}]}");
         }

      }
   }

   private static class CachedBitmap {
      private Bitmap mCached = null;
      private String mImageHash = "";
      private final Paint mPaint = new Paint(2);

      public CachedBitmap() {
      }

      // $FF: synthetic method
      static String access$000(CachedBitmap var0) {
         return var0.getImageHash();
      }

      private String getImageHash() {
         return this.mImageHash;
      }

      private String toHex(byte[] var1) {
         String var3 = "";

         for(int var2 = 0; var2 < var1.length; ++var2) {
            StringBuilder var4 = new StringBuilder();
            var4.append(var3);
            var4.append("0123456789ABCDEF".charAt(var1[var2] >> 4 & 15));
            String var6 = var4.toString();
            StringBuilder var5 = new StringBuilder();
            var5.append(var6);
            var5.append("0123456789ABCDEF".charAt(var1[var2] & 15));
            var3 = var5.toString();
         }

         return var3;
      }

      public void recreate(int param1, int param2, int param3, Bitmap param4) {
         // $FF: Couldn't be decompiled
      }

      public void writeBitmapJSON(Bitmap.CompressFormat var1, int var2, OutputStream var3) throws IOException {
         synchronized(this){}

         Throwable var10000;
         label220: {
            boolean var10001;
            Bitmap var24;
            try {
               var24 = this.mCached;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label220;
            }

            label222: {
               if (var24 != null) {
                  try {
                     if (var24.getWidth() != 0 && this.mCached.getHeight() != 0) {
                        break label222;
                     }
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label220;
                  }
               }

               try {
                  var3.write("null".getBytes());
                  return;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label220;
               }
            }

            label198:
            try {
               var3.write(34);
               Base64OutputStream var26 = new Base64OutputStream(var3, 2);
               this.mCached.compress(CompressFormat.PNG, 100, var26);
               var26.flush();
               var3.write(34);
               return;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label198;
            }
         }

         Throwable var25 = var10000;
         throw var25;
      }
   }

   private static class ClassNameCache extends LruCache<Class<?>, String> {
      public ClassNameCache(int var1) {
         super(var1);
      }

      protected String create(Class<?> var1) {
         return var1.getCanonicalName();
      }
   }

   private static class RootViewFinder implements Callable<List<RootViewInfo>> {
      private final CachedBitmap mCachedBitmap = new CachedBitmap();
      private final int mClientDensity = 160;
      private final List<RootViewInfo> mRootViews = new ArrayList();

      public RootViewFinder() {
      }

      private void scaleBitmap(RootViewInfo var1, Bitmap var2) {
         float var3 = 1.0F;
         float var4 = var3;
         if (var2 != null) {
            int var5 = var2.getDensity();
            if (var5 != 0) {
               var3 = 160.0F / (float)var5;
            }

            var5 = var2.getWidth();
            int var7 = var2.getHeight();
            int var8 = (int)((double)((float)var2.getWidth() * var3) + 0.5);
            int var6 = (int)((double)((float)var2.getHeight() * var3) + 0.5);
            var4 = var3;
            if (var5 > 0) {
               var4 = var3;
               if (var7 > 0) {
                  var4 = var3;
                  if (var8 > 0) {
                     var4 = var3;
                     if (var6 > 0) {
                        this.mCachedBitmap.recreate(var8, var6, 160, var2);
                        var4 = var3;
                     }
                  }
               }
            }
         }

         var1.scale = var4;
         var1.screenshot = this.mCachedBitmap;
      }

      public List<RootViewInfo> call() throws Exception {
         this.mRootViews.clear();
         Activity var3 = AppStateManager.getInstance().getForegroundActivity();
         if (var3 != null) {
            JSONObject var4 = AopUtil.buildTitleAndScreenName(var3);
            VisualUtil.mergeRnScreenNameAndTitle(var4);
            String var5 = var4.optString("$screen_name");
            String var6 = var4.optString("$title");
            RootViewInfo var7 = new RootViewInfo(var5, var6, var3.getWindow().getDecorView().getRootView());
            View[] var8 = WindowHelper.getSortedWindowViews();
            var4 = null;
            Bitmap var9 = var4;
            if (var8 != null) {
               var9 = var4;
               if (var8.length > 0) {
                  Bitmap var11 = this.mergeViewLayers(var8, var7);
                  int var2 = var8.length;
                  int var1 = 0;

                  while(true) {
                     var9 = var11;
                     if (var1 >= var2) {
                        break;
                     }

                     View var10 = var8[var1];
                     if (var10.getWindowVisibility() == 0 && var10.getVisibility() == 0 && var10.getWidth() != 0 && var10.getHeight() != 0 && !TextUtils.equals(WindowHelper.getWindowPrefix(var10), WindowHelper.getMainWindowPrefix())) {
                        RootViewInfo var12 = new RootViewInfo(var5, var6, var10.getRootView());
                        this.scaleBitmap(var12, var11);
                        this.mRootViews.add(var12);
                     }

                     ++var1;
                  }
               }
            }

            if (this.mRootViews.size() == 0) {
               this.scaleBitmap(var7, var9);
               this.mRootViews.add(var7);
            }
         }

         return this.mRootViews;
      }

      Bitmap mergeViewLayers(View[] var1, RootViewInfo var2) {
         int var3 = var2.rootView.getWidth();
         int var4 = var2.rootView.getHeight();
         if (var3 != 0 && var4 != 0) {
            Bitmap var9 = Bitmap.createBitmap(var3, var4, Config.ARGB_8888);
            SoftWareCanvas var10 = new SoftWareCanvas(var9);
            int[] var6 = new int[2];
            boolean var5;
            if (ViewUtil.getMainWindowCount(var1) > 1) {
               var5 = true;
            } else {
               var5 = false;
            }

            WindowHelper.init();
            ViewUtil.invalidateLayerTypeView(var1);
            var4 = var1.length;

            for(var3 = 0; var3 < var4; ++var3) {
               View var7 = var1[var3];
               if (var7.getVisibility() == 0 && var7.getWidth() != 0 && var7.getHeight() != 0 && ViewUtil.isWindowNeedTraverse(var7, WindowHelper.getWindowPrefix(var7), var5)) {
                  var10.save();
                  if (!WindowHelper.isMainWindow(var7)) {
                     var7.getLocationOnScreen(var6);
                     var10.translate((float)var6[0], (float)var6[1]);
                     if (WindowHelper.isDialogOrPopupWindow(var7)) {
                        Paint var8 = new Paint();
                        var8.setColor(-1610612736);
                        var10.drawRect(-((float)var6[0]), -((float)var6[1]), (float)var10.getWidth(), (float)var10.getHeight(), var8);
                     }
                  }

                  var7.draw(var10);
                  var10.restore();
                  var10.destroy();
               }
            }

            return var9;
         } else {
            return null;
         }
      }
   }

   private static class RootViewInfo {
      final String activityTitle;
      final View rootView;
      float scale;
      final String screenName;
      CachedBitmap screenshot;

      RootViewInfo(String var1, String var2, View var3) {
         this.screenName = var1;
         this.activityTitle = var2;
         this.rootView = var3;
         this.screenshot = null;
         this.scale = 1.0F;
      }
   }
}
