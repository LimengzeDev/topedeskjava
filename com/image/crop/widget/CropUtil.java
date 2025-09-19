package com.image.crop.widget;

import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Handler;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;

class CropUtil {
   private static final String SCHEME_CONTENT = "content";
   private static final String SCHEME_FILE = "file";

   public static void closeSilently(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } finally {
            return;
         }

      }
   }

   public static boolean copyExifRotation(File var0, File var1) {
      if (var0 != null && var1 != null) {
         try {
            ExifInterface var2 = new ExifInterface(var0.getAbsolutePath());
            ExifInterface var4 = new ExifInterface(var1.getAbsolutePath());
            var4.setAttribute("Orientation", var2.getAttribute("Orientation"));
            var4.saveAttributes();
            return true;
         } catch (IOException var3) {
            Log.e("Error copying Exif data", var3);
         }
      }

      return false;
   }

   public static int getExifRotation(File var0) {
      if (var0 == null) {
         return 0;
      } else {
         int var1;
         try {
            ExifInterface var2 = new ExifInterface(var0.getAbsolutePath());
            var1 = var2.getAttributeInt("Orientation", 0);
         } catch (IOException var3) {
            Log.e("Error getting Exif data", var3);
            return 0;
         }

         if (var1 != 3) {
            if (var1 != 6) {
               return var1 != 8 ? 0 : 270;
            } else {
               return 90;
            }
         } else {
            return 180;
         }
      }
   }

   public static File getFromMediaUri(Context param0, ContentResolver param1, Uri param2) {
      // $FF: Couldn't be decompiled
   }

   private static File getFromMediaUriPfd(Context param0, ContentResolver param1, Uri param2) {
      // $FF: Couldn't be decompiled
   }

   private static String getTempFilename(Context var0) throws IOException {
      return File.createTempFile("image", "tmp", var0.getCacheDir()).getAbsolutePath();
   }

   public static void startBackgroundJob(MonitoredActivity var0, String var1, String var2, Runnable var3, Handler var4) {
      (new Thread(new BackgroundJob(var0, var3, ProgressDialog.show(var0, var1, var2, true, false), var4))).start();
   }

   private static class BackgroundJob extends MonitoredActivity.LifeCycleAdapter implements Runnable {
      private final MonitoredActivity activity;
      private final Runnable cleanupRunner = new Runnable(this) {
         final BackgroundJob this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.activity.removeLifeCycleListener(this.this$0);
            if (this.this$0.dialog.getWindow() != null) {
               this.this$0.dialog.dismiss();
            }

         }
      };
      private final ProgressDialog dialog;
      private final Handler handler;
      private final Runnable job;

      public BackgroundJob(MonitoredActivity var1, Runnable var2, ProgressDialog var3, Handler var4) {
         this.activity = var1;
         this.dialog = var3;
         this.job = var2;
         var1.addLifeCycleListener(this);
         this.handler = var4;
      }

      public void onActivityDestroyed(MonitoredActivity var1) {
         this.cleanupRunner.run();
         this.handler.removeCallbacks(this.cleanupRunner);
      }

      public void onActivityStarted(MonitoredActivity var1) {
         this.dialog.show();
      }

      public void onActivityStopped(MonitoredActivity var1) {
         this.dialog.hide();
      }

      public void run() {
         try {
            this.job.run();
         } finally {
            this.handler.post(this.cleanupRunner);
         }

      }
   }
}
