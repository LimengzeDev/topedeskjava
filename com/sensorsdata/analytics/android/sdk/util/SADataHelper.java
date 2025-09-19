package com.sensorsdata.analytics.android.sdk.util;

import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.exceptions.InvalidDataException;
import java.util.Date;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class SADataHelper {
   private static final Pattern KEY_PATTERN = Pattern.compile("^((?!^distinct_id$|^original_id$|^time$|^properties$|^id$|^first_id$|^second_id$|^users$|^events$|^event$|^user_id$|^date$|^datetime$)[a-zA-Z_$][a-zA-Z\\d_$]{0,99})$", 2);
   private static final String TAG = "SA.SADataHelper";

   public static JSONObject appendLibMethodAutoTrack(JSONObject var0) {
      JSONObject var1 = var0;
      if (var0 == null) {
         var1 = new JSONObject();
      }

      try {
         var1.put("$lib_method", "autoTrack");
      } catch (JSONException var2) {
         SALog.printStackTrace(var2);
      }

      return var1;
   }

   public static void assertKey(String var0) throws InvalidDataException {
      if (var0 != null && var0.length() >= 1) {
         if (!KEY_PATTERN.matcher(var0).matches()) {
            StringBuilder var1 = new StringBuilder();
            var1.append("The key '");
            var1.append(var0);
            var1.append("' is invalid.");
            throw new InvalidDataException(var1.toString());
         }
      } else {
         throw new InvalidDataException("The key is empty.");
      }
   }

   public static void assertPropertyTypes(JSONObject var0) throws InvalidDataException {
      if (var0 != null) {
         Iterator var4 = var0.keys();

         while(true) {
            if (var4.hasNext()) {
               String var2 = (String)var4.next();
               assertKey(var2);

               StringBuilder var13;
               label106: {
                  boolean var10001;
                  Object var3;
                  try {
                     var3 = var0.get(var2);
                     if (var3 == JSONObject.NULL) {
                        var4.remove();
                        continue;
                     }
                  } catch (JSONException var12) {
                     var10001 = false;
                     break label106;
                  }

                  boolean var1;
                  try {
                     var1 = var3 instanceof CharSequence;
                  } catch (JSONException var11) {
                     var10001 = false;
                     break label106;
                  }

                  if (!var1) {
                     label107: {
                        label77:
                        try {
                           if (!(var3 instanceof Number) && !(var3 instanceof JSONArray) && !(var3 instanceof Boolean) && !(var3 instanceof Date)) {
                              break label77;
                           }
                           break label107;
                        } catch (JSONException var10) {
                           var10001 = false;
                           break label106;
                        }

                        try {
                           var13 = new StringBuilder();
                           var13.append("The property value must be an instance of CharSequence/Number/Boolean/JSONArray/Date. [key='");
                           var13.append(var2);
                           var13.append("', value='");
                           var13.append(var3.toString());
                           var13.append("', class='");
                           var13.append(var3.getClass().getCanonicalName());
                           var13.append("']");
                           InvalidDataException var14 = new InvalidDataException(var13.toString());
                           throw var14;
                        } catch (JSONException var6) {
                           var10001 = false;
                           break label106;
                        }
                     }
                  }

                  try {
                     var1 = "app_crashed_reason".equals(var2);
                  } catch (JSONException var9) {
                     var10001 = false;
                     break label106;
                  }

                  StringBuilder var5;
                  if (var1) {
                     try {
                        if (var3 instanceof String && ((String)var3).length() > 16382) {
                           var5 = new StringBuilder();
                           var5.append(((String)var3).substring(0, 16382));
                           var5.append("$");
                           var0.put(var2, var5.toString());
                           var5 = new StringBuilder();
                           var5.append("The property value is too long. [key='");
                           var5.append(var2);
                           var5.append("', value='");
                           var5.append(var3.toString());
                           var5.append("']");
                           SALog.d("SA.SADataHelper", var5.toString());
                        }
                        continue;
                     } catch (JSONException var7) {
                        var10001 = false;
                     }
                  } else {
                     try {
                        if (var3 instanceof String && ((String)var3).length() > 8191) {
                           var5 = new StringBuilder();
                           var5.append(((String)var3).substring(0, 8191));
                           var5.append("$");
                           var0.put(var2, var5.toString());
                           var5 = new StringBuilder();
                           var5.append("The property value is too long. [key='");
                           var5.append(var2);
                           var5.append("', value='");
                           var5.append(var3.toString());
                           var5.append("']");
                           SALog.d("SA.SADataHelper", var5.toString());
                        }
                        continue;
                     } catch (JSONException var8) {
                        var10001 = false;
                     }
                  }
               }

               var13 = new StringBuilder();
               var13.append("Unexpected property key. [key='");
               var13.append(var2);
               var13.append("']");
               throw new InvalidDataException(var13.toString());
            }

            return;
         }
      }
   }

   public static void assertValue(String var0) throws InvalidDataException {
      if (!TextUtils.isEmpty(var0)) {
         if (var0.length() > 255) {
            StringBuilder var1 = new StringBuilder();
            var1.append("The ");
            var1.append(var0);
            var1.append(" is too long, max length is 255.");
            throw new InvalidDataException(var1.toString());
         }
      } else {
         throw new InvalidDataException("The value is empty.");
      }
   }
}
