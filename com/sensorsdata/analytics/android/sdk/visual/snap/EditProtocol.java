package com.sensorsdata.analytics.android.sdk.visual.snap;

import com.sensorsdata.analytics.android.sdk.visual.ViewSnapshot;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class EditProtocol {
   private static final Class<?>[] NO_PARAMS = new Class[0];
   private static final String TAG = "SA.EProtocol";
   private final ResourceIds mResourceIds;

   public EditProtocol(ResourceIds var1) {
      this.mResourceIds = var1;
   }

   private PropertyDescription readPropertyDescription(Class<?> var1, JSONObject var2) throws BadInstructionsException {
      NoSuchMethodException var27;
      label60: {
         JSONException var26;
         label59: {
            ClassNotFoundException var10000;
            label62: {
               boolean var3;
               String var6;
               boolean var10001;
               try {
                  var6 = var2.getString("name");
                  var3 = var2.has("get");
               } catch (NoSuchMethodException var18) {
                  var27 = var18;
                  var10001 = false;
                  break label60;
               } catch (JSONException var19) {
                  var26 = var19;
                  var10001 = false;
                  break label59;
               } catch (ClassNotFoundException var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label62;
               }

               String var5 = null;
               Caller var25;
               if (var3) {
                  try {
                     JSONObject var4 = var2.getJSONObject("get");
                     String var7 = var4.getString("selector");
                     Class var8 = Class.forName(var4.getJSONObject("result").getString("type"));
                     var25 = new Caller(var1, var7, NO_PARAMS, var8);
                  } catch (NoSuchMethodException var15) {
                     var27 = var15;
                     var10001 = false;
                     break label60;
                  } catch (JSONException var16) {
                     var26 = var16;
                     var10001 = false;
                     break label59;
                  } catch (ClassNotFoundException var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label62;
                  }
               } else {
                  var25 = null;
               }

               try {
                  if (var2.has("set")) {
                     var5 = var2.getJSONObject("set").getString("selector");
                  }
               } catch (NoSuchMethodException var12) {
                  var27 = var12;
                  var10001 = false;
                  break label60;
               } catch (JSONException var13) {
                  var26 = var13;
                  var10001 = false;
                  break label59;
               } catch (ClassNotFoundException var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label62;
               }

               try {
                  PropertyDescription var24 = new PropertyDescription(var6, var1, var25, var5);
                  return var24;
               } catch (NoSuchMethodException var9) {
                  var27 = var9;
                  var10001 = false;
                  break label60;
               } catch (JSONException var10) {
                  var26 = var10;
                  var10001 = false;
                  break label59;
               } catch (ClassNotFoundException var11) {
                  var10000 = var11;
                  var10001 = false;
               }
            }

            ClassNotFoundException var21 = var10000;
            throw new BadInstructionsException("Can't read property JSON, relevant arg/return class not found", var21);
         }

         JSONException var22 = var26;
         throw new BadInstructionsException("Can't read property JSON", var22);
      }

      NoSuchMethodException var23 = var27;
      throw new BadInstructionsException("Can't create property reader", var23);
   }

   public ViewSnapshot readSnapshotConfig(JSONObject var1) throws BadInstructionsException {
      ArrayList var4 = new ArrayList();

      JSONException var20;
      label59: {
         ClassNotFoundException var10000;
         label63: {
            JSONArray var5;
            boolean var10001;
            try {
               var5 = var1.getJSONObject("config").getJSONArray("classes");
            } catch (JSONException var13) {
               var20 = var13;
               var10001 = false;
               break label59;
            } catch (ClassNotFoundException var14) {
               var10000 = var14;
               var10001 = false;
               break label63;
            }

            int var2 = 0;

            while(true) {
               Class var15;
               JSONArray var19;
               try {
                  if (var2 >= var5.length()) {
                     break;
                  }

                  JSONObject var6 = var5.getJSONObject(var2);
                  var15 = Class.forName(var6.getString("name"));
                  var19 = var6.getJSONArray("properties");
               } catch (JSONException var9) {
                  var20 = var9;
                  var10001 = false;
                  break label59;
               } catch (ClassNotFoundException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label63;
               }

               int var3 = 0;

               while(true) {
                  try {
                     if (var3 >= var19.length()) {
                        break;
                     }

                     var4.add(this.readPropertyDescription(var15, var19.getJSONObject(var3)));
                  } catch (JSONException var11) {
                     var20 = var11;
                     var10001 = false;
                     break label59;
                  } catch (ClassNotFoundException var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label63;
                  }

                  ++var3;
               }

               ++var2;
            }

            try {
               ViewSnapshot var18 = new ViewSnapshot(var4, this.mResourceIds);
               return var18;
            } catch (JSONException var7) {
               var20 = var7;
               var10001 = false;
               break label59;
            } catch (ClassNotFoundException var8) {
               var10000 = var8;
               var10001 = false;
            }
         }

         ClassNotFoundException var16 = var10000;
         throw new BadInstructionsException("Can't resolve types for snapshot configuration", var16);
      }

      JSONException var17 = var20;
      throw new BadInstructionsException("Can't read snapshot configuration", var17);
   }

   public static class BadInstructionsException extends Exception {
      private static final long serialVersionUID = -4062004792184145311L;

      public BadInstructionsException(String var1) {
         super(var1);
      }

      public BadInstructionsException(String var1, Throwable var2) {
         super(var1, var2);
      }
   }
}
