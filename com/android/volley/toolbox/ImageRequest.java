package com.android.volley.toolbox;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.ParseError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyLog;

public class ImageRequest extends Request<Bitmap> {
   public static final float DEFAULT_IMAGE_BACKOFF_MULT = 2.0F;
   public static final int DEFAULT_IMAGE_MAX_RETRIES = 2;
   public static final int DEFAULT_IMAGE_TIMEOUT_MS = 1000;
   private static final Object sDecodeLock = new Object();
   private final Bitmap.Config mDecodeConfig;
   private Response.Listener<Bitmap> mListener;
   private final Object mLock;
   private final int mMaxHeight;
   private final int mMaxWidth;
   private final ImageView.ScaleType mScaleType;

   @Deprecated
   public ImageRequest(String var1, Response.Listener<Bitmap> var2, int var3, int var4, Bitmap.Config var5, Response.ErrorListener var6) {
      this(var1, var2, var3, var4, ScaleType.CENTER_INSIDE, var5, var6);
   }

   public ImageRequest(String var1, Response.Listener<Bitmap> var2, int var3, int var4, ImageView.ScaleType var5, Bitmap.Config var6, Response.ErrorListener var7) {
      super(0, var1, var7);
      this.mLock = new Object();
      this.setRetryPolicy(new DefaultRetryPolicy(1000, 2, 2.0F));
      this.mListener = var2;
      this.mDecodeConfig = var6;
      this.mMaxWidth = var3;
      this.mMaxHeight = var4;
      this.mScaleType = var5;
   }

   private Response<Bitmap> doParse(NetworkResponse var1) {
      byte[] var6 = var1.data;
      BitmapFactory.Options var7 = new BitmapFactory.Options();
      Bitmap var8;
      if (this.mMaxWidth == 0 && this.mMaxHeight == 0) {
         var7.inPreferredConfig = this.mDecodeConfig;
         var8 = BitmapFactory.decodeByteArray(var6, 0, var6.length, var7);
      } else {
         var7.inJustDecodeBounds = true;
         BitmapFactory.decodeByteArray(var6, 0, var6.length, var7);
         int var2 = var7.outWidth;
         int var4 = var7.outHeight;
         int var5 = getResizedDimension(this.mMaxWidth, this.mMaxHeight, var2, var4, this.mScaleType);
         int var3 = getResizedDimension(this.mMaxHeight, this.mMaxWidth, var4, var2, this.mScaleType);
         var7.inJustDecodeBounds = false;
         var7.inSampleSize = findBestSampleSize(var2, var4, var5, var3);
         Bitmap var9 = BitmapFactory.decodeByteArray(var6, 0, var6.length, var7);
         var8 = var9;
         if (var9 != null) {
            if (var9.getWidth() <= var5) {
               var8 = var9;
               if (var9.getHeight() <= var3) {
                  return var8 == null ? Response.error(new ParseError(var1)) : Response.success(var8, HttpHeaderParser.parseCacheHeaders(var1));
               }
            }

            var8 = Bitmap.createScaledBitmap(var9, var5, var3, true);
            var9.recycle();
         }
      }

      return var8 == null ? Response.error(new ParseError(var1)) : Response.success(var8, HttpHeaderParser.parseCacheHeaders(var1));
   }

   static int findBestSampleSize(int var0, int var1, int var2, int var3) {
      double var4 = Math.min((double)var0 / (double)var2, (double)var1 / (double)var3);
      float var6 = 1.0F;

      while(true) {
         float var7 = 2.0F * var6;
         if (!((double)var7 <= var4)) {
            return (int)var6;
         }

         var6 = var7;
      }
   }

   private static int getResizedDimension(int var0, int var1, int var2, int var3, ImageView.ScaleType var4) {
      if (var0 == 0 && var1 == 0) {
         return var2;
      } else if (var4 == ScaleType.FIT_XY) {
         return var0 == 0 ? var2 : var0;
      } else {
         double var5;
         if (var0 == 0) {
            var5 = (double)var1 / (double)var3;
            return (int)((double)var2 * var5);
         } else if (var1 == 0) {
            return var0;
         } else {
            var5 = (double)var3 / (double)var2;
            double var7;
            double var9;
            if (var4 == ScaleType.CENTER_CROP) {
               var9 = (double)var0;
               var7 = (double)var1;
               if (var9 * var5 < var7) {
                  var0 = (int)(var7 / var5);
               }

               return var0;
            } else {
               var7 = (double)var0;
               var9 = (double)var1;
               if (var7 * var5 > var9) {
                  var0 = (int)(var9 / var5);
               }

               return var0;
            }
         }
      }
   }

   public void cancel() {
      // $FF: Couldn't be decompiled
   }

   protected void deliverResponse(Bitmap param1) {
      // $FF: Couldn't be decompiled
   }

   public Request.Priority getPriority() {
      return Request.Priority.LOW;
   }

   protected Response<Bitmap> parseNetworkResponse(NetworkResponse var1) {
      Object var2 = sDecodeLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label180: {
         Response var32;
         label179: {
            OutOfMemoryError var3;
            try {
               try {
                  var32 = this.doParse(var1);
                  break label179;
               } catch (OutOfMemoryError var27) {
                  var3 = var27;
               }
            } catch (Throwable var28) {
               var10000 = var28;
               var10001 = false;
               break label180;
            }

            try {
               VolleyLog.e("Caught OOM for %d byte image, url=%s", var1.data.length, this.getUrl());
               ParseError var29 = new ParseError(var3);
               Response var30 = Response.error(var29);
               return var30;
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break label180;
            }
         }

         label173:
         try {
            return var32;
         } catch (Throwable var26) {
            var10000 = var26;
            var10001 = false;
            break label173;
         }
      }

      while(true) {
         Throwable var31 = var10000;

         try {
            throw var31;
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            continue;
         }
      }
   }
}
