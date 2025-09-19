package com.google.android.gms.common.images;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.os.ResultReceiver;
import android.os.SystemClock;
import android.util.Log;
import android.widget.ImageView;
import androidx.collection.LruCache;
import com.google.android.gms.common.internal.Asserts;
import com.google.android.gms.internal.base.zak;
import com.google.android.gms.internal.base.zap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class ImageManager {
   private static final Object zamh = new Object();
   private static HashSet<Uri> zami = new HashSet();
   private static ImageManager zamj;
   private final Context mContext;
   private final Handler mHandler;
   private final ExecutorService zamk;
   private final zaa zaml;
   private final zak zamm;
   private final Map<com.google.android.gms.common.images.zaa, ImageReceiver> zamn;
   private final Map<Uri, ImageReceiver> zamo;
   private final Map<Uri, Long> zamp;

   private ImageManager(Context var1, boolean var2) {
      this.mContext = var1.getApplicationContext();
      this.mHandler = new zap(Looper.getMainLooper());
      this.zamk = Executors.newFixedThreadPool(4);
      this.zaml = null;
      this.zamm = new zak();
      this.zamn = new HashMap();
      this.zamo = new HashMap();
      this.zamp = new HashMap();
   }

   public static ImageManager create(Context var0) {
      if (zamj == null) {
         zamj = new ImageManager(var0, false);
      }

      return zamj;
   }

   private final Bitmap zaa(com.google.android.gms.common.images.zab var1) {
      zaa var2 = this.zaml;
      return var2 == null ? null : (Bitmap)var2.get(var1);
   }

   private final void zaa(com.google.android.gms.common.images.zaa var1) {
      Asserts.checkMainThread("ImageManager.loadImage() must be called in the main thread");
      (new zac(this, var1)).run();
   }

   // $FF: synthetic method
   static zaa zah(ImageManager var0) {
      return var0.zaml;
   }

   public final void loadImage(ImageView var1, int var2) {
      this.zaa((com.google.android.gms.common.images.zaa)(new com.google.android.gms.common.images.zac(var1, var2)));
   }

   public final void loadImage(ImageView var1, Uri var2) {
      this.zaa((com.google.android.gms.common.images.zaa)(new com.google.android.gms.common.images.zac(var1, var2)));
   }

   public final void loadImage(ImageView var1, Uri var2, int var3) {
      com.google.android.gms.common.images.zac var4 = new com.google.android.gms.common.images.zac(var1, var2);
      var4.zamx = var3;
      this.zaa((com.google.android.gms.common.images.zaa)var4);
   }

   public final void loadImage(OnImageLoadedListener var1, Uri var2) {
      this.zaa((com.google.android.gms.common.images.zaa)(new com.google.android.gms.common.images.zad(var1, var2)));
   }

   public final void loadImage(OnImageLoadedListener var1, Uri var2, int var3) {
      com.google.android.gms.common.images.zad var4 = new com.google.android.gms.common.images.zad(var1, var2);
      var4.zamx = var3;
      this.zaa((com.google.android.gms.common.images.zaa)var4);
   }

   private final class ImageReceiver extends ResultReceiver {
      private final Uri mUri;
      private final ArrayList<com.google.android.gms.common.images.zaa> zamq;
      private final ImageManager zamr;

      ImageReceiver(ImageManager var1, Uri var2) {
         super(new zap(Looper.getMainLooper()));
         this.zamr = var1;
         this.mUri = var2;
         this.zamq = new ArrayList();
      }

      // $FF: synthetic method
      static ArrayList zaa(ImageReceiver var0) {
         return var0.zamq;
      }

      public final void onReceiveResult(int var1, Bundle var2) {
         ParcelFileDescriptor var3 = (ParcelFileDescriptor)var2.getParcelable("com.google.android.gms.extra.fileDescriptor");
         this.zamr.zamk.execute(this.zamr.new zab(this.zamr, this.mUri, var3));
      }

      public final void zab(com.google.android.gms.common.images.zaa var1) {
         Asserts.checkMainThread("ImageReceiver.addImageRequest() must be called in the main thread");
         this.zamq.add(var1);
      }

      public final void zac(com.google.android.gms.common.images.zaa var1) {
         Asserts.checkMainThread("ImageReceiver.removeImageRequest() must be called in the main thread");
         this.zamq.remove(var1);
      }

      public final void zace() {
         Intent var1 = new Intent("com.google.android.gms.common.images.LOAD_IMAGE");
         var1.putExtra("com.google.android.gms.extras.uri", this.mUri);
         var1.putExtra("com.google.android.gms.extras.resultReceiver", this);
         var1.putExtra("com.google.android.gms.extras.priority", 3);
         this.zamr.mContext.sendBroadcast(var1);
      }
   }

   public interface OnImageLoadedListener {
      void onImageLoaded(Uri var1, Drawable var2, boolean var3);
   }

   private static final class zaa extends LruCache<com.google.android.gms.common.images.zab, Bitmap> {
      // $FF: synthetic method
      protected final void entryRemoved(boolean var1, Object var2, Object var3, Object var4) {
         super.entryRemoved(var1, (com.google.android.gms.common.images.zab)var2, (Bitmap)var3, (Bitmap)var4);
      }

      // $FF: synthetic method
      protected final int sizeOf(Object var1, Object var2) {
         Bitmap var3 = (Bitmap)var2;
         return var3.getHeight() * var3.getRowBytes();
      }
   }

   private final class zab implements Runnable {
      private final Uri mUri;
      private final ImageManager zamr;
      private final ParcelFileDescriptor zams;

      public zab(ImageManager var1, Uri var2, ParcelFileDescriptor var3) {
         this.zamr = var1;
         this.mUri = var2;
         this.zams = var3;
      }

      public final void run() {
         Asserts.checkNotMainThread("LoadBitmapFromDiskRunnable can't be executed in the main thread");
         ParcelFileDescriptor var3 = this.zams;
         boolean var1 = false;
         Bitmap var2 = null;
         if (var3 != null) {
            label26: {
               Bitmap var9;
               try {
                  var9 = BitmapFactory.decodeFileDescriptor(var3.getFileDescriptor());
               } catch (OutOfMemoryError var8) {
                  String var4 = String.valueOf(this.mUri);
                  StringBuilder var5 = new StringBuilder(String.valueOf(var4).length() + 34);
                  var5.append("OOM while loading bitmap for uri: ");
                  var5.append(var4);
                  Log.e("ImageManager", var5.toString(), var8);
                  var1 = true;
                  break label26;
               }

               var2 = var9;
            }

            try {
               this.zams.close();
            } catch (IOException var7) {
               Log.e("ImageManager", "closed failed", var7);
            }
         } else {
            var2 = null;
            var1 = false;
         }

         CountDownLatch var11 = new CountDownLatch(1);
         this.zamr.mHandler.post(this.zamr.new zad(this.zamr, this.mUri, var2, var1, var11));

         try {
            var11.await();
         } catch (InterruptedException var6) {
            String var10 = String.valueOf(this.mUri);
            StringBuilder var12 = new StringBuilder(String.valueOf(var10).length() + 32);
            var12.append("Latch interrupted while posting ");
            var12.append(var10);
            Log.w("ImageManager", var12.toString());
         }
      }
   }

   private final class zac implements Runnable {
      private final ImageManager zamr;
      private final com.google.android.gms.common.images.zaa zamt;

      public zac(ImageManager var1, com.google.android.gms.common.images.zaa var2) {
         this.zamr = var1;
         this.zamt = var2;
      }

      public final void run() {
         Asserts.checkMainThread("LoadImageRunnable must be executed on the main thread");
         ImageReceiver var1 = (ImageReceiver)this.zamr.zamn.get(this.zamt);
         if (var1 != null) {
            this.zamr.zamn.remove(this.zamt);
            var1.zac(this.zamt);
         }

         com.google.android.gms.common.images.zab var3 = this.zamt.zamv;
         if (var3.uri == null) {
            this.zamt.zaa(this.zamr.mContext, this.zamr.zamm, true);
         } else {
            Bitmap var16 = this.zamr.zaa(var3);
            if (var16 != null) {
               this.zamt.zaa(this.zamr.mContext, var16, true);
            } else {
               Long var17 = (Long)this.zamr.zamp.get(var3.uri);
               if (var17 != null) {
                  if (SystemClock.elapsedRealtime() - var17 < 3600000L) {
                     this.zamt.zaa(this.zamr.mContext, this.zamr.zamm, true);
                     return;
                  }

                  this.zamr.zamp.remove(var3.uri);
               }

               this.zamt.zaa(this.zamr.mContext, this.zamr.zamm);
               ImageReceiver var2 = (ImageReceiver)this.zamr.zamo.get(var3.uri);
               var1 = var2;
               if (var2 == null) {
                  var1 = this.zamr.new ImageReceiver(this.zamr, var3.uri);
                  this.zamr.zamo.put(var3.uri, var1);
               }

               var1.zab(this.zamt);
               if (!(this.zamt instanceof com.google.android.gms.common.images.zad)) {
                  this.zamr.zamn.put(this.zamt, var1);
               }

               Object var18 = ImageManager.zamh;
               synchronized(var18){}

               Throwable var10000;
               boolean var10001;
               label225: {
                  try {
                     if (!ImageManager.zami.contains(var3.uri)) {
                        ImageManager.zami.add(var3.uri);
                        var1.zace();
                     }
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label225;
                  }

                  label222:
                  try {
                     return;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label222;
                  }
               }

               while(true) {
                  Throwable var19 = var10000;

                  try {
                     throw var19;
                  } catch (Throwable var13) {
                     var10000 = var13;
                     var10001 = false;
                     continue;
                  }
               }
            }
         }
      }
   }

   private final class zad implements Runnable {
      private final Bitmap mBitmap;
      private final Uri mUri;
      private final CountDownLatch zadr;
      private final ImageManager zamr;
      private boolean zamu;

      public zad(ImageManager var1, Uri var2, Bitmap var3, boolean var4, CountDownLatch var5) {
         this.zamr = var1;
         this.mUri = var2;
         this.mBitmap = var3;
         this.zamu = var4;
         this.zadr = var5;
      }

      public final void run() {
         // $FF: Couldn't be decompiled
      }
   }
}
