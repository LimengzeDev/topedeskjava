package com.sensorsdata.analytics.android.sdk.visual.snap;

import android.R;
import android.content.Context;
import android.util.SparseArray;
import com.sensorsdata.analytics.android.sdk.SALog;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public abstract class ResourceReader implements ResourceIds {
   private static final String TAG = "SA.ResourceReader";
   private final Context mContext;
   private final Map<String, Integer> mIdNameToId;
   private final SparseArray<String> mIdToIdName;

   protected ResourceReader(Context var1) {
      this.mContext = var1;
      this.mIdNameToId = new HashMap();
      this.mIdToIdName = new SparseArray();
   }

   private static void readClassIds(Class<?> var0, String var1, Map<String, Integer> var2) {
      IllegalAccessException var10000;
      label51: {
         int var4;
         Field[] var7;
         boolean var10001;
         try {
            var7 = var0.getFields();
            var4 = var7.length;
         } catch (IllegalAccessException var12) {
            var10000 = var12;
            var10001 = false;
            break label51;
         }

         int var3 = 0;

         while(true) {
            if (var3 >= var4) {
               return;
            }

            Field var8 = var7[var3];

            label53: {
               int var5;
               String var6;
               try {
                  if (!Modifier.isStatic(var8.getModifiers()) || var8.getType() != Integer.TYPE) {
                     break label53;
                  }

                  var6 = var8.getName();
                  var5 = var8.getInt((Object)null);
               } catch (IllegalAccessException var11) {
                  var10000 = var11;
                  var10001 = false;
                  break;
               }

               if (var1 != null) {
                  try {
                     StringBuilder var15 = new StringBuilder();
                     var15.append(var1);
                     var15.append(":");
                     var15.append(var6);
                     var6 = var15.toString();
                  } catch (IllegalAccessException var10) {
                     var10000 = var10;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  var2.put(var6, var5);
               } catch (IllegalAccessException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break;
               }
            }

            ++var3;
         }
      }

      IllegalAccessException var13 = var10000;
      StringBuilder var14 = new StringBuilder();
      var14.append("Can't read built-in id names from ");
      var14.append(var0.getName());
      SALog.i("SA.ResourceReader", var14.toString(), var13);
   }

   protected abstract String getLocalClassName(Context var1);

   protected abstract Class<?> getSystemClass();

   public int idFromName(String var1) {
      return (Integer)this.mIdNameToId.get(var1);
   }

   protected void initialize() {
      this.mIdNameToId.clear();
      this.mIdToIdName.clear();
      readClassIds(this.getSystemClass(), "android", this.mIdNameToId);
      String var1 = this.getLocalClassName(this.mContext);

      try {
         readClassIds(Class.forName(var1), (String)null, this.mIdNameToId);
      } catch (ClassNotFoundException var3) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Can't load names for Android view ids from '");
         var2.append(var1);
         var2.append("', ids by name will not be available in the events editor.");
         SALog.i("SA.ResourceReader", var2.toString());
         SALog.i("SA.ResourceReader", "You may be missing a Resources class for your package due to your proguard configuration, or you may be using an applicationId in your build that isn't the same as the package declared in your AndroidManifest.xml file.\nIf you're using proguard, you can fix this issue by adding the following to your proguard configuration:\n\n-keep class **.R$* {\n    <fields>;\n}\n\nIf you're not using proguard, or if your proguard configuration already contains the directive above, you can add the following to your AndroidManifest.xml file to explicitly point the SensorsData library to the appropriate library for your resources class:\n\n<meta-data android:name=\"com.sensorsdata.analytics.android.ResourcePackageName\" android:value=\"YOUR_PACKAGE_NAME\" />\n\nwhere YOUR_PACKAGE_NAME is the same string you use for the \"package\" attribute in your <manifest> tag.");
      }

      Iterator var5 = this.mIdNameToId.entrySet().iterator();

      while(var5.hasNext()) {
         Map.Entry var4 = (Map.Entry)var5.next();
         this.mIdToIdName.put((Integer)var4.getValue(), var4.getKey());
      }

   }

   public boolean knownIdName(String var1) {
      return this.mIdNameToId.containsKey(var1);
   }

   public String nameForId(int var1) {
      return (String)this.mIdToIdName.get(var1);
   }

   public static class Drawables extends ResourceReader {
      private final String mResourcePackageName;

      protected Drawables(String var1, Context var2) {
         super(var2);
         this.mResourcePackageName = var1;
         this.initialize();
      }

      protected String getLocalClassName(Context var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.mResourcePackageName);
         var2.append(".R$drawable");
         return var2.toString();
      }

      protected Class<?> getSystemClass() {
         return R.drawable.class;
      }
   }

   public static class Ids extends ResourceReader {
      private final String mResourcePackageName;

      public Ids(String var1, Context var2) {
         super(var2);
         this.mResourcePackageName = var1;
         this.initialize();
      }

      protected String getLocalClassName(Context var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.mResourcePackageName);
         var2.append(".R$id");
         return var2.toString();
      }

      protected Class<?> getSystemClass() {
         return R.id.class;
      }
   }
}
