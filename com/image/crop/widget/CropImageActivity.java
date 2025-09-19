package com.image.crop.widget;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.opengl.GLES10;
import android.os.Bundle;
import android.os.Handler;
import android.os.Build.VERSION;
import android.view.View;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.view.R.id;
import com.tpln.view.R.layout;
import com.tpln.view.R.string;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.CountDownLatch;

public class CropImageActivity extends MonitoredActivity {
   private static final int SIZE_DEFAULT = 2048;
   private static final int SIZE_LIMIT = 4096;
   private int aspectX;
   private int aspectY;
   private HighlightView cropView;
   private int exifRotation;
   private final Handler handler = new Handler();
   private CropImageView imageView;
   private boolean isSaving;
   private int maxX;
   private int maxY;
   private RotateBitmap rotateBitmap;
   private int sampleSize;
   private boolean saveAsPng;
   private Uri saveUri;
   private Uri sourceUri;

   private int calculateBitmapSampleSize(Uri var1) throws IOException {
      BitmapFactory.Options var6 = new BitmapFactory.Options();
      int var2 = 1;
      var6.inJustDecodeBounds = true;
      Object var4 = null;
      boolean var11 = false;

      InputStream var5;
      try {
         var11 = true;
         var5 = this.getContentResolver().openInputStream(var1);
         var11 = false;
      } finally {
         if (var11) {
            CropUtil.closeSilently((Closeable)var4);
         }
      }

      try {
         BitmapFactory.decodeStream(var5, (Rect)null, var6);
      } finally {
         ;
      }

      CropUtil.closeSilently(var5);

      for(int var3 = this.getMaxImageSize(); var6.outHeight / var2 > var3 || var6.outWidth / var2 > var3; var2 <<= 1) {
      }

      return var2;
   }

   private void clearImageView() {
      this.imageView.clear();
      RotateBitmap var1 = this.rotateBitmap;
      if (var1 != null) {
         var1.recycle();
      }

      System.gc();
   }

   private Bitmap decodeRegionCrop(Rect param1, int param2, int param3) {
      // $FF: Couldn't be decompiled
   }

   private int getMaxImageSize() {
      int var1 = this.getMaxTextureSize();
      return var1 == 0 ? 2048 : Math.min(var1, 4096);
   }

   private int getMaxTextureSize() {
      int[] var1 = new int[1];
      GLES10.glGetIntegerv(3379, var1, 0);
      return var1[0];
   }

   private void loadInput() {
      // $FF: Couldn't be decompiled
   }

   private void onSaveClicked() {
      HighlightView var8 = this.cropView;
      if (var8 != null && !this.isSaving) {
         this.isSaving = true;
         Rect var10 = var8.getScaledCropRect((float)this.sampleSize);
         int var7 = var10.width();
         int var6 = var10.height();
         int var5 = this.maxX;
         int var2 = var7;
         int var3 = var6;
         if (var5 > 0) {
            int var4 = this.maxY;
            var2 = var7;
            var3 = var6;
            if (var4 > 0) {
               label43: {
                  if (var7 <= var5) {
                     var2 = var7;
                     var3 = var6;
                     if (var6 <= var4) {
                        break label43;
                     }
                  }

                  float var1 = (float)var7 / (float)var6;
                  if ((float)var5 / (float)var4 > var1) {
                     var2 = (int)((float)var4 * var1 + 0.5F);
                     var3 = var4;
                  } else {
                     var3 = (int)((float)var5 / var1 + 0.5F);
                     var2 = var5;
                  }
               }
            }
         }

         Bitmap var11;
         try {
            var11 = this.decodeRegionCrop(var10, var2, var3);
         } catch (IllegalArgumentException var9) {
            this.setResultException(var9);
            this.finish();
            return;
         }

         if (var11 != null) {
            this.imageView.setImageRotateBitmapResetBase(new RotateBitmap(var11, this.exifRotation), true);
            this.imageView.center();
            this.imageView.highlightViews.clear();
         }

         this.saveImage(var11);
      }
   }

   private void saveImage(Bitmap var1) {
      if (var1 != null) {
         CropUtil.startBackgroundJob(this, (String)null, this.getResources().getString(string.crop__saving), new Runnable(this, var1) {
            final CropImageActivity this$0;
            final Bitmap val$b;

            {
               this.this$0 = var1;
               this.val$b = var2;
            }

            public void run() {
               this.this$0.saveOutput(this.val$b);
            }
         }, this.handler);
      } else {
         this.finish();
      }

   }

   private void saveOutput(Bitmap param1) {
      // $FF: Couldn't be decompiled
   }

   private void setResultException(Throwable var1) {
      this.setResult(404, (new Intent()).putExtra("error", var1));
   }

   private void setResultUri(Uri var1) {
      this.setResult(-1, (new Intent()).putExtra("output", var1));
   }

   private void setupViews() {
      this.setContentView(layout.crop__activity_crop);
      CropImageView var1 = (CropImageView)this.findViewById(id.crop_image);
      this.imageView = var1;
      var1.context = this;
      this.imageView.setRecycler(new ImageViewTouchBase.Recycler(this) {
         final CropImageActivity this$0;

         {
            this.this$0 = var1;
         }

         public void recycle(Bitmap var1) {
            var1.recycle();
            System.gc();
         }
      });
      this.findViewById(id.btn_cancel).setOnClickListener(new View.OnClickListener(this) {
         final CropImageActivity this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.setResult(0);
            this.this$0.finish();
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         }
      });
      this.findViewById(id.btn_done).setOnClickListener(new View.OnClickListener(this) {
         final CropImageActivity this$0;

         {
            this.this$0 = var1;
         }

         public void onClick(View var1) {
            this.this$0.onSaveClicked();
            SensorsDataAutoTrackHelper.trackViewOnClick(var1);
         }
      });
   }

   private void setupWindowFlags() {
      this.requestWindowFeature(1);
      if (VERSION.SDK_INT >= 19) {
         this.getWindow().clearFlags(67108864);
      }

   }

   private void startCrop() {
      if (!this.isFinishing()) {
         this.imageView.setImageRotateBitmapResetBase(this.rotateBitmap, true);
         CropUtil.startBackgroundJob(this, (String)null, this.getResources().getString(string.crop__wait), new Runnable(this) {
            final CropImageActivity this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               CountDownLatch var1 = new CountDownLatch(1);
               this.this$0.handler.post(new Runnable(this, var1) {
                  final <undefinedtype> this$1;
                  final CountDownLatch val$latch;

                  {
                     this.this$1 = var1;
                     this.val$latch = var2;
                  }

                  public void run() {
                     if (this.this$1.this$0.imageView.getScale() == 1.0F) {
                        this.this$1.this$0.imageView.center();
                     }

                     this.val$latch.countDown();
                  }
               });

               try {
                  var1.await();
               } catch (InterruptedException var2) {
                  throw new RuntimeException(var2);
               }

               (this.this$0.new Cropper(this.this$0)).crop();
            }
         }, this.handler);
      }
   }

   public boolean isSaving() {
      return this.isSaving;
   }

   public void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.setupWindowFlags();
      this.setupViews();
      this.loadInput();
      if (this.rotateBitmap == null) {
         this.finish();
      } else {
         this.startCrop();
      }
   }

   protected void onDestroy() {
      super.onDestroy();
      RotateBitmap var1 = this.rotateBitmap;
      if (var1 != null) {
         var1.recycle();
      }

   }

   public boolean onSearchRequested() {
      return false;
   }

   private class Cropper {
      final CropImageActivity this$0;

      private Cropper(CropImageActivity var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      Cropper(CropImageActivity var1, Object var2) {
         this(var1);
      }

      private void makeDefault() {
         if (this.this$0.rotateBitmap != null) {
            HighlightView var11 = new HighlightView(this.this$0.imageView);
            int var5 = this.this$0.rotateBitmap.getWidth();
            int var4 = this.this$0.rotateBitmap.getHeight();
            boolean var7 = false;
            Rect var9 = new Rect(0, 0, var5, var4);
            int var2 = Math.min(var5, var4) * 4 / 5;
            int var1;
            int var3;
            if (this.this$0.aspectX != 0 && this.this$0.aspectY != 0) {
               if (this.this$0.aspectX > this.this$0.aspectY) {
                  var1 = this.this$0.aspectY * var2 / this.this$0.aspectX;
               } else {
                  var3 = this.this$0.aspectX * var2 / this.this$0.aspectY;
                  var1 = var2;
                  var2 = var3;
               }
            } else {
               var1 = var2;
            }

            var3 = (var5 - var2) / 2;
            var4 = (var4 - var1) / 2;
            RectF var10 = new RectF((float)var3, (float)var4, (float)(var3 + var2), (float)(var4 + var1));
            Matrix var8 = this.this$0.imageView.getUnrotatedMatrix();
            boolean var6 = var7;
            if (this.this$0.aspectX != 0) {
               var6 = var7;
               if (this.this$0.aspectY != 0) {
                  var6 = true;
               }
            }

            var11.setup(var8, var9, var10, var6);
            this.this$0.imageView.add(var11);
         }
      }

      public void crop() {
         this.this$0.handler.post(new Runnable(this) {
            final Cropper this$1;

            {
               this.this$1 = var1;
            }

            public void run() {
               this.this$1.makeDefault();
               this.this$1.this$0.imageView.invalidate();
               if (this.this$1.this$0.imageView.highlightViews.size() == 1) {
                  this.this$1.this$0.cropView = (HighlightView)this.this$1.this$0.imageView.highlightViews.get(0);
                  this.this$1.this$0.cropView.setFocus(true);
               }

            }
         });
      }
   }
}
