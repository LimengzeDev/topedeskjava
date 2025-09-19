package com.sensorsdata.analytics.android.sdk.visual;

import android.text.TextUtils;
import android.util.LruCache;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.visual.model.WebNode;
import com.sensorsdata.analytics.android.sdk.visual.model.WebNodeInfo;
import com.sensorsdata.analytics.android.sdk.visual.util.Dispatcher;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class WebNodesManager {
   private static final String CALL_TYPE_PAGE_INFO = "page_info";
   private static final String CALL_TYPE_VISUALIZED_TRACK = "visualized_track";
   private static final int LRU_CACHE_MAX_SIZE = 10;
   private static final String TAG = "SA.Visual.WebNodesManager";
   private static volatile WebNodesManager mSingleton;
   private static LruCache<String, WebNodeInfo> sPageInfoCache;
   private static LruCache<String, WebNodeInfo> sWebNodesCache;
   private boolean mHasH5AlertInfo;
   private String mLastWebNodeMsg = null;
   private String mWebViewUrl;

   private WebNodesManager() {
   }

   public static WebNodesManager getInstance() {
      if (mSingleton == null) {
         Class var0 = WebNodesManager.class;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (mSingleton == null) {
                  WebNodesManager var1 = new WebNodesManager();
                  mSingleton = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return mSingleton;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      } else {
         return mSingleton;
      }
   }

   private void modifyWebNodes(List<WebNode> var1, Map<String, WebNode> var2) {
      if (var1 != null && var1.size() != 0) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label507: {
            Iterator var3;
            try {
               var3 = var1.iterator();
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label507;
            }

            label506:
            while(true) {
               Iterator var5;
               WebNode var48;
               label504: {
                  try {
                     if (var3.hasNext()) {
                        var48 = (WebNode)var3.next();
                        var5 = var2.entrySet().iterator();
                        break label504;
                     }
                  } catch (Throwable var47) {
                     var10000 = var47;
                     var10001 = false;
                     break;
                  }

                  try {
                     return;
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break;
                  }
               }

               while(true) {
                  while(true) {
                     Map.Entry var4;
                     do {
                        do {
                           try {
                              if (!var5.hasNext()) {
                                 continue label506;
                              }

                              var4 = (Map.Entry)var5.next();
                           } catch (Throwable var45) {
                              var10000 = var45;
                              var10001 = false;
                              break label506;
                           }
                        } while(var48 == null);
                     } while(var4 == null);

                     try {
                        if (TextUtils.equals(var48.getId(), (CharSequence)var4.getKey())) {
                           var48.setTop(var48.getTop() - var48.getScrollY() - ((WebNode)var4.getValue()).getTop());
                           var48.setLeft(var48.getLeft() - var48.getScrollX() - ((WebNode)var4.getValue()).getLeft());
                        }
                     } catch (Throwable var46) {
                        var10000 = var46;
                        var10001 = false;
                        break label506;
                     }
                  }
               }
            }
         }

         while(true) {
            Throwable var49 = var10000;

            try {
               throw var49;
            } catch (Throwable var42) {
               var10000 = var42;
               var10001 = false;
               continue;
            }
         }
      }
   }

   private List<WebNodeInfo.AlertInfo> parseAlertResult(String var1) {
      boolean var3 = TextUtils.isEmpty(var1);
      JSONObject var5 = null;
      Exception var4 = null;
      Object var6 = null;
      if (var3) {
         return null;
      } else {
         ArrayList var16;
         label97: {
            JSONException var17;
            label83: {
               Exception var10000;
               boolean var10001;
               JSONArray var19;
               JSONException var20;
               label75: {
                  label74: {
                     label84: {
                        try {
                           JSONObject var7 = new JSONObject(var1);
                           var19 = var7.getJSONArray("data");
                        } catch (JSONException var14) {
                           var20 = var14;
                           var10001 = false;
                           break label84;
                        } catch (Exception var15) {
                           var10000 = var15;
                           var10001 = false;
                           break label74;
                        }

                        var16 = var4;
                        if (var19 == null) {
                           return var16;
                        }

                        var16 = var4;

                        try {
                           if (var19.length() <= 0) {
                              return var16;
                           }

                           var16 = new ArrayList();
                           break label75;
                        } catch (JSONException var12) {
                           var20 = var12;
                           var10001 = false;
                        } catch (Exception var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label74;
                        }
                     }

                     var17 = var20;
                     var16 = var5;
                     break label83;
                  }

                  var4 = var10000;
                  var16 = (ArrayList)var6;
                  break label97;
               }

               int var2 = 0;

               while(true) {
                  label61: {
                     label60: {
                        label85: {
                           try {
                              if (var2 >= var19.length()) {
                                 return var16;
                              }

                              var5 = var19.getJSONObject(var2);
                           } catch (JSONException var10) {
                              var20 = var10;
                              var10001 = false;
                              break label60;
                           } catch (Exception var11) {
                              var10000 = var11;
                              var10001 = false;
                              break label85;
                           }

                           if (var5 == null) {
                              break label61;
                           }

                           try {
                              WebNodeInfo.AlertInfo var18 = new WebNodeInfo.AlertInfo(var5.optString("title"), var5.optString("message"), var5.optString("link_text"), var5.optString("link_url"));
                              var16.add(var18);
                              break label61;
                           } catch (JSONException var8) {
                              var20 = var8;
                              var10001 = false;
                              break label60;
                           } catch (Exception var9) {
                              var10000 = var9;
                              var10001 = false;
                           }
                        }

                        var4 = var10000;
                        break label97;
                     }

                     var17 = var20;
                     break;
                  }

                  ++var2;
               }
            }

            SALog.printStackTrace(var17);
            return var16;
         }

         SALog.printStackTrace(var4);
         return var16;
      }
   }

   private WebNodeInfo parsePageInfo(String var1) {
      if (TextUtils.isEmpty(var1)) {
         return null;
      } else {
         try {
            JSONObject var2 = new JSONObject(var1);
            JSONObject var4 = var2.getJSONObject("data");
            WebNodeInfo var5 = WebNodeInfo.createPageInfo(var4.optString("$title"), var4.optString("$url"));
            return var5;
         } catch (JSONException var3) {
            var3.printStackTrace();
            return null;
         }
      }
   }

   private List<WebNode> parseResult(String var1) {
      if (TextUtils.isEmpty(var1)) {
         return null;
      } else {
         ArrayList var4 = new ArrayList();
         HashMap var5 = new HashMap();

         JSONException var31;
         label132: {
            Exception var10000;
            label117: {
               boolean var10001;
               JSONArray var26;
               try {
                  JSONObject var6 = new JSONObject(var1);
                  var26 = var6.getJSONArray("data");
               } catch (JSONException var24) {
                  var31 = var24;
                  var10001 = false;
                  break label132;
               } catch (Exception var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label117;
               }

               if (var26 != null) {
                  label118: {
                     try {
                        if (var26.length() <= 0) {
                           break label118;
                        }
                     } catch (JSONException var22) {
                        var31 = var22;
                        var10001 = false;
                        break label132;
                     } catch (Exception var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label117;
                     }

                     int var2 = 0;

                     while(true) {
                        JSONArray var8;
                        WebNode var29;
                        ArrayList var30;
                        try {
                           if (var2 >= var26.length()) {
                              break;
                           }

                           JSONObject var7 = var26.getJSONObject(var2);
                           var29 = new WebNode();
                           var29.setId(var7.optString("id"));
                           var29.set$element_content(var7.optString("$element_content"));
                           var29.set$element_selector(var7.optString("$element_selector"));
                           var29.setTagName(var7.optString("tagName"));
                           var29.setTop((float)var7.optDouble("top"));
                           var29.setLeft((float)var7.optDouble("left"));
                           var29.setScrollX((float)var7.optDouble("scrollX"));
                           var29.setScrollY((float)var7.optDouble("scrollY"));
                           var29.setWidth((float)var7.optDouble("width"));
                           var29.setHeight((float)var7.optDouble("height"));
                           var29.setScale((float)var7.optDouble("scale"));
                           var29.setVisibility(var7.optBoolean("visibility"));
                           var29.set$url(var7.optString("$url"));
                           var29.setzIndex(var7.optInt("zIndex"));
                           var29.set$title(var7.optString("$title"));
                           var8 = var7.getJSONArray("subelements");
                           var30 = new ArrayList();
                        } catch (JSONException var14) {
                           var31 = var14;
                           var10001 = false;
                           break label132;
                        } catch (Exception var15) {
                           var10000 = var15;
                           var10001 = false;
                           break label117;
                        }

                        if (var8 != null) {
                           label123: {
                              try {
                                 if (var8.length() <= 0) {
                                    break label123;
                                 }
                              } catch (JSONException var16) {
                                 var31 = var16;
                                 var10001 = false;
                                 break label132;
                              } catch (Exception var17) {
                                 var10000 = var17;
                                 var10001 = false;
                                 break label117;
                              }

                              int var3 = 0;

                              while(true) {
                                 try {
                                    if (var3 >= var8.length()) {
                                       break;
                                    }

                                    String var9 = var8.optString(var3);
                                    if (!TextUtils.isEmpty(var9)) {
                                       var30.add(var9);
                                       if (!var5.containsKey(var9)) {
                                          var5.put(var9, var29);
                                       }
                                    }
                                 } catch (JSONException var18) {
                                    var31 = var18;
                                    var10001 = false;
                                    break label132;
                                 } catch (Exception var19) {
                                    var10000 = var19;
                                    var10001 = false;
                                    break label117;
                                 }

                                 ++var3;
                              }
                           }
                        }

                        try {
                           if (var30.size() > 0) {
                              var29.setSubelements(var30);
                           }
                        } catch (JSONException var20) {
                           var31 = var20;
                           var10001 = false;
                           break label132;
                        } catch (Exception var21) {
                           var10000 = var21;
                           var10001 = false;
                           break label117;
                        }

                        try {
                           var4.add(var29);
                        } catch (JSONException var12) {
                           var31 = var12;
                           var10001 = false;
                           break label132;
                        } catch (Exception var13) {
                           var10000 = var13;
                           var10001 = false;
                           break label117;
                        }

                        ++var2;
                     }
                  }
               }

               try {
                  if (!var5.isEmpty()) {
                     this.modifyWebNodes(var4, var5);
                  }

                  return var4;
               } catch (JSONException var10) {
                  var31 = var10;
                  var10001 = false;
                  break label132;
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
               }
            }

            Exception var27 = var10000;
            SALog.printStackTrace(var27);
            return var4;
         }

         JSONException var28 = var31;
         SALog.printStackTrace(var28);
         return var4;
      }
   }

   public void clear() {
      this.mHasH5AlertInfo = false;
      this.mLastWebNodeMsg = null;
   }

   String getLastWebNodeMsg() {
      return this.mLastWebNodeMsg;
   }

   WebNodeInfo getWebNodes(String var1) {
      if (!VisualizedAutoTrackService.getInstance().isServiceRunning() && !HeatMapService.getInstance().isServiceRunning()) {
         return null;
      } else {
         if (sWebNodesCache == null) {
            sWebNodesCache = new LruCache(10);
         }

         return (WebNodeInfo)sWebNodesCache.get(var1);
      }
   }

   WebNodeInfo getWebPageInfo(String var1) {
      if (!VisualizedAutoTrackService.getInstance().isServiceRunning() && !HeatMapService.getInstance().isServiceRunning()) {
         return null;
      } else {
         if (sPageInfoCache == null) {
            sPageInfoCache = new LruCache(10);
         }

         return (WebNodeInfo)sPageInfoCache.get(var1);
      }
   }

   void handlerFailure(String var1, String var2) {
      Dispatcher.getInstance().removeCallbacksAndMessages();
      if (VisualizedAutoTrackService.getInstance().isServiceRunning() || HeatMapService.getInstance().isServiceRunning()) {
         if (!TextUtils.isEmpty(var2)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("handlerFailure url ");
            var3.append(var1);
            var3.append(",msg: ");
            var3.append(var2);
            SALog.i("SA.Visual.WebNodesManager", var3.toString());
            this.mHasH5AlertInfo = true;
            this.mLastWebNodeMsg = var2;
            List var4 = this.parseAlertResult(var2);
            if (var4 != null && var4.size() > 0) {
               if (sWebNodesCache == null) {
                  sWebNodesCache = new LruCache(10);
               }

               sWebNodesCache.put(var1, WebNodeInfo.createWebAlertInfo(var4));
            }

         }
      }
   }

   void handlerMessage(String var1) {
      Dispatcher.getInstance().removeCallbacksAndMessages();
      if (VisualizedAutoTrackService.getInstance().isServiceRunning() || HeatMapService.getInstance().isServiceRunning()) {
         if (!TextUtils.isEmpty(var1)) {
            StringBuilder var4 = new StringBuilder();
            var4.append("handlerMessage: ");
            var4.append(var1);
            SALog.i("SA.Visual.WebNodesManager", var4.toString());
            this.mLastWebNodeMsg = var1;
            byte var2 = 0;
            this.mHasH5AlertInfo = false;

            JSONException var31;
            label158: {
               Exception var10000;
               label135: {
                  int var3;
                  boolean var10001;
                  String var28;
                  try {
                     JSONObject var27 = new JSONObject(var1);
                     var28 = var27.optString("callType");
                     var3 = var28.hashCode();
                  } catch (JSONException var21) {
                     var31 = var21;
                     var10001 = false;
                     break label158;
                  } catch (Exception var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label135;
                  }

                  label122: {
                     label121: {
                        if (var3 != 817885468) {
                           if (var3 == 883555422) {
                              try {
                                 if (var28.equals("page_info")) {
                                    break label121;
                                 }
                              } catch (JSONException var19) {
                                 var31 = var19;
                                 var10001 = false;
                                 break label158;
                              } catch (Exception var20) {
                                 var10000 = var20;
                                 var10001 = false;
                                 break label135;
                              }
                           }
                        } else {
                           try {
                              if (var28.equals("visualized_track")) {
                                 break label122;
                              }
                           } catch (JSONException var17) {
                              var31 = var17;
                              var10001 = false;
                              break label158;
                           } catch (Exception var18) {
                              var10000 = var18;
                              var10001 = false;
                              break label135;
                           }
                        }

                        var2 = -1;
                        break label122;
                     }

                     var2 = 1;
                  }

                  if (var2 != 0) {
                     label136: {
                        if (var2 != 1) {
                           return;
                        }

                        WebNodeInfo var23;
                        try {
                           var23 = this.parsePageInfo(var1);
                        } catch (JSONException var9) {
                           var31 = var9;
                           var10001 = false;
                           break label158;
                        } catch (Exception var10) {
                           var10000 = var10;
                           var10001 = false;
                           break label136;
                        }

                        if (var23 == null) {
                           return;
                        }

                        try {
                           this.mWebViewUrl = var23.getUrl();
                           if (sPageInfoCache == null) {
                              LruCache var29 = new LruCache(10);
                              sPageInfoCache = var29;
                           }
                        } catch (JSONException var7) {
                           var31 = var7;
                           var10001 = false;
                           break label158;
                        } catch (Exception var8) {
                           var10000 = var8;
                           var10001 = false;
                           break label136;
                        }

                        try {
                           sPageInfoCache.put(var23.getUrl(), var23);
                           return;
                        } catch (JSONException var5) {
                           var31 = var5;
                           var10001 = false;
                           break label158;
                        } catch (Exception var6) {
                           var10000 = var6;
                           var10001 = false;
                        }
                     }
                  } else {
                     label137: {
                        List var30;
                        try {
                           var30 = this.parseResult(var1);
                        } catch (JSONException var15) {
                           var31 = var15;
                           var10001 = false;
                           break label158;
                        } catch (Exception var16) {
                           var10000 = var16;
                           var10001 = false;
                           break label137;
                        }

                        if (var30 == null) {
                           return;
                        }

                        try {
                           if (var30.size() <= 0) {
                              return;
                           }

                           if (sWebNodesCache == null) {
                              LruCache var24 = new LruCache(10);
                              sWebNodesCache = var24;
                           }
                        } catch (JSONException var13) {
                           var31 = var13;
                           var10001 = false;
                           break label158;
                        } catch (Exception var14) {
                           var10000 = var14;
                           var10001 = false;
                           break label137;
                        }

                        try {
                           if (!TextUtils.isEmpty(this.mWebViewUrl)) {
                              sWebNodesCache.put(this.mWebViewUrl, WebNodeInfo.createWebNodesInfo(var30));
                           }

                           return;
                        } catch (JSONException var11) {
                           var31 = var11;
                           var10001 = false;
                           break label158;
                        } catch (Exception var12) {
                           var10000 = var12;
                           var10001 = false;
                        }
                     }
                  }
               }

               Exception var25 = var10000;
               SALog.printStackTrace(var25);
               return;
            }

            JSONException var26 = var31;
            SALog.printStackTrace(var26);
         }
      }
   }

   boolean hasH5AlertInfo() {
      return this.mHasH5AlertInfo;
   }
}
