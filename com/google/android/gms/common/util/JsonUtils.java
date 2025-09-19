package com.google.android.gms.common.util;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class JsonUtils {
   private static final Pattern zzhd = Pattern.compile("\\\\.");
   private static final Pattern zzhe = Pattern.compile("[\\\\\"/\b\f\n\r\t]");

   private JsonUtils() {
   }

   public static boolean areJsonValuesEquivalent(Object var0, Object var1) {
      if (var0 == null && var1 == null) {
         return true;
      } else if (var0 != null && var1 != null) {
         boolean var3;
         if (var0 instanceof JSONObject && var1 instanceof JSONObject) {
            JSONObject var9 = (JSONObject)var0;
            JSONObject var5 = (JSONObject)var1;
            if (var9.length() != var5.length()) {
               return false;
            } else {
               Iterator var11 = var9.keys();

               while(var11.hasNext()) {
                  String var4 = (String)var11.next();
                  if (!var5.has(var4)) {
                     return false;
                  }

                  try {
                     var3 = areJsonValuesEquivalent(var9.get(var4), var5.get(var4));
                  } catch (JSONException var7) {
                     return false;
                  }

                  if (!var3) {
                     return false;
                  }
               }

               return true;
            }
         } else if (var0 instanceof JSONArray && var1 instanceof JSONArray) {
            JSONArray var8 = (JSONArray)var0;
            JSONArray var10 = (JSONArray)var1;
            if (var8.length() != var10.length()) {
               return false;
            } else {
               for(int var2 = 0; var2 < var8.length(); ++var2) {
                  try {
                     var3 = areJsonValuesEquivalent(var8.get(var2), var10.get(var2));
                  } catch (JSONException var6) {
                     return false;
                  }

                  if (!var3) {
                     return false;
                  }
               }

               return true;
            }
         } else {
            return var0.equals(var1);
         }
      } else {
         return false;
      }
   }

   public static String escapeString(String var0) {
      String var2 = var0;
      if (!TextUtils.isEmpty(var0)) {
         Matcher var4 = zzhe.matcher(var0);
         StringBuffer var5 = null;

         while(var4.find()) {
            StringBuffer var3 = var5;
            if (var5 == null) {
               var3 = new StringBuffer();
            }

            char var1 = var4.group().charAt(0);
            if (var1 != '\f') {
               if (var1 != '\r') {
                  if (var1 != '"') {
                     if (var1 != '/') {
                        if (var1 != '\\') {
                           switch (var1) {
                              case '\b':
                                 var4.appendReplacement(var3, "\\\\b");
                                 var5 = var3;
                                 break;
                              case '\t':
                                 var4.appendReplacement(var3, "\\\\t");
                                 var5 = var3;
                                 break;
                              case '\n':
                                 var4.appendReplacement(var3, "\\\\n");
                                 var5 = var3;
                                 break;
                              default:
                                 var5 = var3;
                           }
                        } else {
                           var4.appendReplacement(var3, "\\\\\\\\");
                           var5 = var3;
                        }
                     } else {
                        var4.appendReplacement(var3, "\\\\/");
                        var5 = var3;
                     }
                  } else {
                     var4.appendReplacement(var3, "\\\\\\\"");
                     var5 = var3;
                  }
               } else {
                  var4.appendReplacement(var3, "\\\\r");
                  var5 = var3;
               }
            } else {
               var4.appendReplacement(var3, "\\\\f");
               var5 = var3;
            }
         }

         if (var5 == null) {
            return var0;
         }

         var4.appendTail(var5);
         var2 = var5.toString();
      }

      return var2;
   }

   public static String unescapeString(String var0) {
      String var2 = var0;
      if (!TextUtils.isEmpty(var0)) {
         String var4 = zzd.unescape(var0);
         Matcher var3 = zzhd.matcher(var4);
         StringBuffer var5 = null;

         while(var3.find()) {
            StringBuffer var6 = var5;
            if (var5 == null) {
               var6 = new StringBuffer();
            }

            char var1 = var3.group().charAt(1);
            if (var1 != '"') {
               if (var1 != '/') {
                  if (var1 != '\\') {
                     if (var1 != 'b') {
                        if (var1 != 'f') {
                           if (var1 != 'n') {
                              if (var1 != 'r') {
                                 if (var1 != 't') {
                                    throw new IllegalStateException("Found an escaped character that should never be.");
                                 }

                                 var3.appendReplacement(var6, "\t");
                                 var5 = var6;
                              } else {
                                 var3.appendReplacement(var6, "\r");
                                 var5 = var6;
                              }
                           } else {
                              var3.appendReplacement(var6, "\n");
                              var5 = var6;
                           }
                        } else {
                           var3.appendReplacement(var6, "\f");
                           var5 = var6;
                        }
                     } else {
                        var3.appendReplacement(var6, "\b");
                        var5 = var6;
                     }
                  } else {
                     var3.appendReplacement(var6, "\\\\");
                     var5 = var6;
                  }
               } else {
                  var3.appendReplacement(var6, "/");
                  var5 = var6;
               }
            } else {
               var3.appendReplacement(var6, "\"");
               var5 = var6;
            }
         }

         if (var5 == null) {
            return var4;
         }

         var3.appendTail(var5);
         var2 = var5.toString();
      }

      return var2;
   }
}
