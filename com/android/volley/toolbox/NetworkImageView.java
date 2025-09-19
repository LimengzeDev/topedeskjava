package com.android.volley.toolbox;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.android.volley.VolleyError;

public class NetworkImageView extends ImageView {
   private Bitmap mDefaultImageBitmap;
   private Drawable mDefaultImageDrawable;
   private int mDefaultImageId;
   private Bitmap mErrorImageBitmap;
   private Drawable mErrorImageDrawable;
   private int mErrorImageId;
   private ImageLoader.ImageContainer mImageContainer;
   private ImageLoader mImageLoader;
   private String mUrl;

   public NetworkImageView(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public NetworkImageView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public NetworkImageView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   private void setDefaultImageOrNull() {
      int var1 = this.mDefaultImageId;
      if (var1 != 0) {
         this.setImageResource(var1);
      } else {
         Drawable var2 = this.mDefaultImageDrawable;
         if (var2 != null) {
            this.setImageDrawable(var2);
         } else {
            Bitmap var3 = this.mDefaultImageBitmap;
            if (var3 != null) {
               this.setImageBitmap(var3);
            } else {
               this.setImageBitmap((Bitmap)null);
            }
         }
      }

   }

   protected void drawableStateChanged() {
      super.drawableStateChanged();
      this.invalidate();
   }

   void loadImageIfNecessary(boolean var1) {
      boolean var2;
      boolean var3;
      boolean var4;
      int var5;
      int var6;
      ImageView.ScaleType var8;
      label62: {
         var6 = this.getWidth();
         var5 = this.getHeight();
         var8 = this.getScaleType();
         ViewGroup.LayoutParams var9 = this.getLayoutParams();
         var4 = true;
         if (var9 != null) {
            if (this.getLayoutParams().width == -2) {
               var2 = true;
            } else {
               var2 = false;
            }

            var3 = var2;
            if (this.getLayoutParams().height == -2) {
               boolean var7 = true;
               var3 = var2;
               var2 = var7;
               break label62;
            }
         } else {
            var3 = false;
         }

         var2 = false;
      }

      if (!var3 || !var2) {
         var4 = false;
      }

      if (var6 != 0 || var5 != 0 || var4) {
         if (TextUtils.isEmpty(this.mUrl)) {
            ImageLoader.ImageContainer var12 = this.mImageContainer;
            if (var12 != null) {
               var12.cancelRequest();
               this.mImageContainer = null;
            }

            this.setDefaultImageOrNull();
         } else {
            ImageLoader.ImageContainer var13 = this.mImageContainer;
            if (var13 != null && var13.getRequestUrl() != null) {
               if (this.mImageContainer.getRequestUrl().equals(this.mUrl)) {
                  return;
               }

               this.mImageContainer.cancelRequest();
               this.setDefaultImageOrNull();
            }

            int var11 = var6;
            if (var3) {
               var11 = 0;
            }

            int var10;
            if (var2) {
               var10 = 0;
            } else {
               var10 = var5;
            }

            this.mImageContainer = this.mImageLoader.get(this.mUrl, new ImageLoader.ImageListener(this, var1) {
               final NetworkImageView this$0;
               final boolean val$isInLayoutPass;

               {
                  this.this$0 = var1;
                  this.val$isInLayoutPass = var2;
               }

               public void onErrorResponse(VolleyError var1) {
                  NetworkImageView var2;
                  if (this.this$0.mErrorImageId != 0) {
                     var2 = this.this$0;
                     var2.setImageResource(var2.mErrorImageId);
                  } else if (this.this$0.mErrorImageDrawable != null) {
                     var2 = this.this$0;
                     var2.setImageDrawable(var2.mErrorImageDrawable);
                  } else if (this.this$0.mErrorImageBitmap != null) {
                     var2 = this.this$0;
                     var2.setImageBitmap(var2.mErrorImageBitmap);
                  }

               }

               public void onResponse(ImageLoader.ImageContainer var1, boolean var2) {
                  if (var2 && this.val$isInLayoutPass) {
                     this.this$0.post(new Runnable(this, var1) {
                        final <undefinedtype> this$1;
                        final ImageLoader.ImageContainer val$response;

                        {
                           this.this$1 = var1;
                           this.val$response = var2;
                        }

                        public void run() {
                           this.this$1.onResponse(this.val$response, false);
                        }
                     });
                  } else {
                     if (var1.getBitmap() != null) {
                        this.this$0.setImageBitmap(var1.getBitmap());
                     } else {
                        NetworkImageView var3;
                        if (this.this$0.mDefaultImageId != 0) {
                           var3 = this.this$0;
                           var3.setImageResource(var3.mDefaultImageId);
                        } else if (this.this$0.mDefaultImageDrawable != null) {
                           var3 = this.this$0;
                           var3.setImageDrawable(var3.mDefaultImageDrawable);
                        } else if (this.this$0.mDefaultImageBitmap != null) {
                           var3 = this.this$0;
                           var3.setImageBitmap(var3.mDefaultImageBitmap);
                        }
                     }

                  }
               }
            }, var11, var10, var8);
         }
      }
   }

   protected void onDetachedFromWindow() {
      ImageLoader.ImageContainer var1 = this.mImageContainer;
      if (var1 != null) {
         var1.cancelRequest();
         this.setImageBitmap((Bitmap)null);
         this.mImageContainer = null;
      }

      super.onDetachedFromWindow();
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      this.loadImageIfNecessary(true);
   }

   public void setDefaultImageBitmap(Bitmap var1) {
      this.mDefaultImageId = 0;
      this.mDefaultImageDrawable = null;
      this.mDefaultImageBitmap = var1;
   }

   public void setDefaultImageDrawable(Drawable var1) {
      this.mDefaultImageId = 0;
      this.mDefaultImageBitmap = null;
      this.mDefaultImageDrawable = var1;
   }

   public void setDefaultImageResId(int var1) {
      this.mDefaultImageBitmap = null;
      this.mDefaultImageDrawable = null;
      this.mDefaultImageId = var1;
   }

   public void setErrorImageBitmap(Bitmap var1) {
      this.mErrorImageId = 0;
      this.mErrorImageDrawable = null;
      this.mErrorImageBitmap = var1;
   }

   public void setErrorImageDrawable(Drawable var1) {
      this.mErrorImageId = 0;
      this.mErrorImageBitmap = null;
      this.mErrorImageDrawable = var1;
   }

   public void setErrorImageResId(int var1) {
      this.mErrorImageBitmap = null;
      this.mErrorImageDrawable = null;
      this.mErrorImageId = var1;
   }

   public void setImageUrl(String var1, ImageLoader var2) {
      Threads.throwIfNotOnMainThread();
      this.mUrl = var1;
      this.mImageLoader = var2;
      this.loadImageIfNecessary(false);
   }
}
