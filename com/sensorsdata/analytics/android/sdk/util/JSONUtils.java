package com.sensorsdata.analytics.android.sdk.util;

import com.sensorsdata.analytics.android.sdk.SALog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class JSONUtils {
   private static void addIndentBlank(StringBuilder var0, int var1) {
      for(int var2 = 0; var2 < var1; ++var2) {
         try {
            var0.append('\t');
         } catch (Exception var3) {
            SALog.printStackTrace(var3);
            break;
         }
      }

   }

   public static String formatJson(String var0) {
      if (var0 != null) {
         Exception var10000;
         label140: {
            boolean var10001;
            try {
               if ("".equals(var0)) {
                  return "";
               }
            } catch (Exception var22) {
               var10000 = var22;
               var10001 = false;
               break label140;
            }

            StringBuilder var8;
            try {
               var8 = new StringBuilder();
            } catch (Exception var21) {
               var10000 = var21;
               var10001 = false;
               break label140;
            }

            int var6 = 0;
            char var7 = 0;
            boolean var2 = false;
            int var3 = 0;

            while(true) {
               char var1;
               try {
                  if (var6 >= var0.length()) {
                     break;
                  }

                  var1 = var0.charAt(var6);
               } catch (Exception var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label140;
               }

               int var4;
               boolean var5;
               if (var1 != '"') {
                  if (var1 != ',') {
                     label142: {
                        label143: {
                           if (var1 != '{') {
                              if (var1 == '}') {
                                 break label143;
                              }

                              var5 = var2;
                              var4 = var3;
                              switch (var1) {
                                 case '[':
                                    break;
                                 case '\\':
                                    break label142;
                                 case ']':
                                    break label143;
                                 default:
                                    try {
                                       var8.append(var1);
                                    } catch (Exception var19) {
                                       var10000 = var19;
                                       var10001 = false;
                                       break label140;
                                    }

                                    var5 = var2;
                                    var4 = var3;
                                    break label142;
                              }
                           }

                           try {
                              var8.append(var1);
                           } catch (Exception var15) {
                              var10000 = var15;
                              var10001 = false;
                              break label140;
                           }

                           var5 = var2;
                           var4 = var3;
                           if (!var2) {
                              try {
                                 var8.append('\n');
                              } catch (Exception var14) {
                                 var10000 = var14;
                                 var10001 = false;
                                 break label140;
                              }

                              var4 = var3 + 1;

                              try {
                                 addIndentBlank(var8, var4);
                              } catch (Exception var13) {
                                 var10000 = var13;
                                 var10001 = false;
                                 break label140;
                              }

                              var5 = var2;
                           }
                           break label142;
                        }

                        var4 = var3;
                        if (!var2) {
                           try {
                              var8.append('\n');
                           } catch (Exception var18) {
                              var10000 = var18;
                              var10001 = false;
                              break label140;
                           }

                           var4 = var3 - 1;

                           try {
                              addIndentBlank(var8, var4);
                           } catch (Exception var17) {
                              var10000 = var17;
                              var10001 = false;
                              break label140;
                           }
                        }

                        try {
                           var8.append(var1);
                        } catch (Exception var16) {
                           var10000 = var16;
                           var10001 = false;
                           break label140;
                        }

                        var5 = var2;
                     }
                  } else {
                     try {
                        var8.append(var1);
                     } catch (Exception var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label140;
                     }

                     var5 = var2;
                     var4 = var3;
                     if (var7 != '\\') {
                        var5 = var2;
                        var4 = var3;
                        if (!var2) {
                           try {
                              var8.append('\n');
                              addIndentBlank(var8, var3);
                           } catch (Exception var11) {
                              var10000 = var11;
                              var10001 = false;
                              break label140;
                           }

                           var5 = var2;
                           var4 = var3;
                        }
                     }
                  }
               } else {
                  var5 = var2;
                  if (var7 != '\\') {
                     var5 = var2 ^ true;
                  }

                  try {
                     var8.append(var1);
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label140;
                  }

                  var4 = var3;
               }

               ++var6;
               var7 = var1;
               var2 = var5;
               var3 = var4;
            }

            try {
               var0 = var8.toString();
               return var0;
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
            }
         }

         Exception var23 = var10000;
         SALog.printStackTrace(var23);
      }

      return "";
   }

   public static Map<String, String> json2Map(JSONObject var0) {
      if (var0 != null && var0.length() > 0) {
         HashMap var2 = new HashMap();
         Iterator var1 = var0.keys();

         while(var1.hasNext()) {
            String var3 = (String)var1.next();
            var2.put(var3, var0.optString(var3));
         }

         return var2;
      } else {
         return null;
      }
   }

   public static JSONObject makeNewObject(JSONObject var0) {
      JSONException var10000;
      boolean var10001;
      if (var0 != null) {
         label32: {
            JSONObject var1;
            try {
               var1 = new JSONObject(var0.toString());
            } catch (JSONException var2) {
               var10000 = var2;
               var10001 = false;
               break label32;
            }

            var0 = var1;
            return var0;
         }
      } else {
         try {
            var0 = new JSONObject();
            return var0;
         } catch (JSONException var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      JSONException var4 = var10000;
      SALog.printStackTrace(var4);
      var0 = new JSONObject();
      return var0;
   }

   public static void mergeDistinctProperty(JSONObject param0, JSONObject param1) {
      // $FF: Couldn't be decompiled
   }

   public static String optionalStringKey(JSONObject var0, String var1) throws JSONException {
      return var0.has(var1) && !var0.isNull(var1) ? var0.getString(var1) : null;
   }
}
