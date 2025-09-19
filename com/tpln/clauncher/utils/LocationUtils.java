package com.tpln.clauncher.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.location.Address;
import android.location.Criteria;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.storage.TPS;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MdmUtils;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u0000 \u00032\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0006"},
   d2 = {"Lcom/tpln/clauncher/utils/LocationUtils;", "", "()V", "Companion", "MyLocationListener", "OnLocationChangeListener", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class LocationUtils {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static OnLocationChangeListener mListener;
   private static LocationManager mLocationManager;
   private static final Lazy<MyLocationListener> myLocationListener$delegate;

   static {
      myLocationListener$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   private LocationUtils() {
   }

   @Metadata(
      d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0014J&\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\bJ\u0006\u0010$\u001a\u00020\u001dR\u0014\u0010\u0003\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006%"},
      d2 = {"Lcom/tpln/clauncher/utils/LocationUtils$Companion;", "", "()V", "criteria", "Landroid/location/Criteria;", "getCriteria", "()Landroid/location/Criteria;", "mListener", "Lcom/tpln/clauncher/utils/LocationUtils$OnLocationChangeListener;", "mLocationManager", "Landroid/location/LocationManager;", "myLocationListener", "Lcom/tpln/clauncher/utils/LocationUtils$MyLocationListener;", "getMyLocationListener", "()Lcom/tpln/clauncher/utils/LocationUtils$MyLocationListener;", "myLocationListener$delegate", "Lkotlin/Lazy;", "getAddress", "Landroid/location/Address;", "context", "Landroid/content/Context;", "latitude", "", "longitude", "isGpsEnabled", "", "isLocationEnabled", "isNetLocationEnabled", "openGpsSettings", "", "register", "Landroid/app/Activity;", "minTime", "", "minDistance", "listener", "unregister", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final Criteria getCriteria() {
         Criteria var1 = new Criteria();
         var1.setAccuracy(1);
         var1.setSpeedRequired(false);
         var1.setCostAllowed(false);
         var1.setBearingRequired(false);
         var1.setAltitudeRequired(false);
         var1.setPowerRequirement(1);
         return var1;
      }

      private final MyLocationListener getMyLocationListener() {
         return (MyLocationListener)LocationUtils.myLocationListener$delegate.getValue();
      }

      public final Address getAddress(Context var1, double var2, double var4) {
         Object var6 = null;

         IOException var10000;
         label49: {
            List var13;
            boolean var10001;
            try {
               Geocoder var7 = new Geocoder(var1, Locale.getDefault());
               var13 = var7.getFromLocation(var2, var4, 1);
            } catch (IOException var9) {
               var10000 = var9;
               var10001 = false;
               break label49;
            }

            Address var11 = (Address)var6;
            if (var13 == null) {
               return var11;
            }

            try {
               if (var13.size() > 0) {
                  var11 = (Address)var13.get(0);
                  return var11;
               }
            } catch (IOException var10) {
               var10000 = var10;
               var10001 = false;
               break label49;
            }

            try {
               var11 = (Address)null;
            } catch (IOException var8) {
               var10000 = var8;
               var10001 = false;
               break label49;
            }

            var11 = (Address)var6;
            return var11;
         }

         IOException var12 = var10000;
         var12.printStackTrace();
         return null;
      }

      public final boolean isGpsEnabled(Context var1) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Object var2 = var1.getSystemService("location");
         Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type android.location.LocationManager");
         return ((LocationManager)var2).isProviderEnabled("gps");
      }

      public final boolean isLocationEnabled(Context var1) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Object var3 = var1.getSystemService("location");
         Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type android.location.LocationManager");
         LocationManager var4 = (LocationManager)var3;
         boolean var2;
         if (var4.isProviderEnabled("network") && var4.isProviderEnabled("gps")) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public final boolean isNetLocationEnabled(Context var1) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Object var2 = var1.getSystemService("location");
         Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type android.location.LocationManager");
         return ((LocationManager)var2).isProviderEnabled("network");
      }

      public final void openGpsSettings(Context var1) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Intent var2 = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
         var2.setFlags(268435456);
         var1.startActivity(var2);
      }

      public final boolean register(Activity var1, long var2, long var4, OnLocationChangeListener var6) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Intrinsics.checkNotNullParameter(var6, "listener");
         XXPermissions.with((Context)var1).permission(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}).request((OnPermissionCallback)(new OnPermissionCallback(var1, var6, var2, var4) {
            final Activity $context;
            final OnLocationChangeListener $listener;
            final long $minDistance;
            final long $minTime;

            {
               this.$context = var1;
               this.$listener = var2;
               this.$minTime = var3;
               this.$minDistance = var5;
            }

            public void onDenied(List<String> var1, boolean var2) {
               Intrinsics.checkNotNullParameter(var1, "permissions");
               if (var2) {
                  UIExtsKt.globalToast$default("被永久拒绝授权，请手动授予定位权限", 0, 2, (Object)null);
                  XXPermissions.startPermissionActivity(this.$context, var1);
               } else {
                  UIExtsKt.globalToast$default("获取定位权限失败", 0, 2, (Object)null);
               }

            }

            public void onGranted(List<String> var1, boolean var2) {
               Intrinsics.checkNotNullParameter(var1, "permissions");
               TPS var7 = TPS.INSTANCE;
               Boolean var10 = true;
               var2 = (Boolean)var7.get("isSetLocationPermission", var10);
               Boolean var12 = false;
               if (var2) {
                  TPS.INSTANCE.set("isSetLocationPermission", var12);
                  MdmUtils.Companion.getINSTANCE().setGpsEnable();
               }

               Companion var8 = LocationUtils.Companion;
               Object var14 = this.$context.getSystemService("location");
               Intrinsics.checkNotNull(var14, "null cannot be cast to non-null type android.location.LocationManager");
               LocationUtils.mLocationManager = (LocationManager)var14;
               var8 = LocationUtils.Companion;
               LocationUtils.mListener = this.$listener;
               if (!LocationUtils.Companion.isLocationEnabled((Context)this.$context)) {
                  if ((Boolean)TPS.INSTANCE.get("isSetLocationPermission", var10)) {
                     TPS.INSTANCE.set("isSetLocationPermission", var12);
                     MdmUtils.Companion.getINSTANCE().setGpsEnable();
                  }

               } else {
                  LocationManager var9 = LocationUtils.mLocationManager;
                  if (var9 != null) {
                     OnLocationChangeListener var15 = this.$listener;
                     long var3 = this.$minTime;
                     long var5 = this.$minDistance;
                     String var11 = var9.getBestProvider(LocationUtils.Companion.getCriteria(), true);
                     if (var11 != null) {
                        Location var13 = var9.getLastKnownLocation(var11);
                        if (var13 != null) {
                           var15.getLastKnownLocation(var13);
                        }

                        var9.requestLocationUpdates(var11, var3, (float)var5, (LocationListener)LocationUtils.Companion.getMyLocationListener());
                     }
                  }

               }
            }
         }));
         return true;
      }

      public final void unregister() {
         LocationManager var1 = LocationUtils.mLocationManager;
         if (var1 != null) {
            var1.removeUpdates((LocationListener)LocationUtils.Companion.getMyLocationListener());
            Companion var2 = LocationUtils.Companion;
            LocationUtils.mLocationManager = null;
         }

      }
   }

   @Metadata(
      d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0010"},
      d2 = {"Lcom/tpln/clauncher/utils/LocationUtils$MyLocationListener;", "Landroid/location/LocationListener;", "()V", "onLocationChanged", "", "location", "Landroid/location/Location;", "onProviderDisabled", "provider", "", "onProviderEnabled", "onStatusChanged", "status", "", "extras", "Landroid/os/Bundle;", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   private static final class MyLocationListener implements LocationListener {
      public MyLocationListener() {
      }

      public void onLocationChanged(Location var1) {
         Intrinsics.checkNotNullParameter(var1, "location");
         if (LocationUtils.mListener != null) {
            OnLocationChangeListener var2 = LocationUtils.mListener;
            Intrinsics.checkNotNull(var2);
            var2.onLocationChanged(var1);
         }

      }

      public void onProviderDisabled(String var1) {
         Intrinsics.checkNotNullParameter(var1, "provider");
      }

      public void onProviderEnabled(String var1) {
         Intrinsics.checkNotNullParameter(var1, "provider");
      }

      public void onStatusChanged(String var1, int var2, Bundle var3) {
         Intrinsics.checkNotNullParameter(var1, "provider");
         Intrinsics.checkNotNullParameter(var3, "extras");
         if (LocationUtils.mListener != null) {
            OnLocationChangeListener var4 = LocationUtils.mListener;
            Intrinsics.checkNotNull(var4);
            var4.onStatusChanged(var1, var2, var3);
         }

         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 == 2) {
                  L.e("当前GPS状态为可见状态");
               }
            } else {
               L.e("当前GPS状态为暂停服务状态");
            }
         } else {
            L.e("当前GPS状态为服务区外状态");
         }

      }
   }

   @Metadata(
      d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J$\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&¨\u0006\u000e"},
      d2 = {"Lcom/tpln/clauncher/utils/LocationUtils$OnLocationChangeListener;", "", "getLastKnownLocation", "", "location", "Landroid/location/Location;", "onLocationChanged", "onStatusChanged", "provider", "", "status", "", "extras", "Landroid/os/Bundle;", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public interface OnLocationChangeListener {
      void getLastKnownLocation(Location var1);

      void onLocationChanged(Location var1);

      void onStatusChanged(String var1, int var2, Bundle var3);
   }
}
