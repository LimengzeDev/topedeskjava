package com.tpln.view.widget;

import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.view.View;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;

public class GlideRoundUtils {
   public static void setCorners(View var0, Drawable var1, float var2, float var3, float var4, float var5) {
      if (var2 == 0.0F && var3 == 0.0F && var4 == 0.0F && var5 == 0.0F) {
         if (var0.getMeasuredWidth() == 0 && var0.getMeasuredHeight() == 0) {
            var0.addOnLayoutChangeListener(new View.OnLayoutChangeListener(var0, var1) {
               final Drawable val$resourceId;
               final View val$view;

               {
                  this.val$view = var1;
                  this.val$resourceId = var2;
               }

               public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
                  ((RequestBuilder)Glide.with(this.val$view).load(this.val$resourceId).override(this.val$view.getMeasuredWidth(), this.val$view.getMeasuredHeight())).into(new CustomTarget<Drawable>(this) {
                     final <undefinedtype> this$0;

                     {
                        this.this$0 = var1;
                     }

                     public void onLoadCleared(Drawable var1) {
                     }

                     public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                        if (VERSION.SDK_INT <= 16) {
                           this.this$0.val$view.setBackgroundDrawable(var1);
                        } else {
                           this.this$0.val$view.setBackground(var1);
                        }

                     }
                  });
               }
            });
         } else {
            ((RequestBuilder)Glide.with(var0).load(var1).override(var0.getMeasuredWidth(), var0.getMeasuredHeight())).into(new CustomTarget<Drawable>(var0) {
               final View val$view;

               {
                  this.val$view = var1;
               }

               public void onLoadCleared(Drawable var1) {
               }

               public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                  if (VERSION.SDK_INT <= 16) {
                     this.val$view.setBackgroundDrawable(var1);
                  } else {
                     this.val$view.setBackground(var1);
                  }

               }
            });
         }
      } else if (var0.getMeasuredWidth() == 0 && var0.getMeasuredHeight() == 0) {
         var0.addOnLayoutChangeListener(new View.OnLayoutChangeListener(var0, var2, var3, var4, var5, var1) {
            final float val$leftBottom_corner;
            final float val$leftTop_corner;
            final Drawable val$resourceId;
            final float val$rightBottom_corner;
            final float val$rightTop_corner;
            final View val$view;

            {
               this.val$view = var1;
               this.val$leftTop_corner = var2;
               this.val$leftBottom_corner = var3;
               this.val$rightTop_corner = var4;
               this.val$rightBottom_corner = var5;
               this.val$resourceId = var6;
            }

            public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
               GlideRoundTransform var10 = new GlideRoundTransform(this.val$view.getContext(), this.val$leftTop_corner, this.val$leftBottom_corner, this.val$rightTop_corner, this.val$rightBottom_corner);
               ((RequestBuilder)((RequestBuilder)Glide.with(this.val$view).load(this.val$resourceId).transform(var10)).override(this.val$view.getMeasuredWidth(), this.val$view.getMeasuredHeight())).into(new CustomTarget<Drawable>(this) {
                  final <undefinedtype> this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void onLoadCleared(Drawable var1) {
                  }

                  public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                     if (VERSION.SDK_INT <= 16) {
                        this.this$0.val$view.setBackgroundDrawable(var1);
                     } else {
                        this.this$0.val$view.setBackground(var1);
                     }

                  }
               });
            }
         });
      } else {
         GlideRoundTransform var6 = new GlideRoundTransform(var0.getContext(), var2, var3, var4, var5);
         ((RequestBuilder)((RequestBuilder)Glide.with(var0).load(var1).transform(var6)).override(var0.getMeasuredWidth(), var0.getMeasuredHeight())).into(new CustomTarget<Drawable>(var0) {
            final View val$view;

            {
               this.val$view = var1;
            }

            public void onLoadCleared(Drawable var1) {
            }

            public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
               if (VERSION.SDK_INT <= 16) {
                  this.val$view.setBackgroundDrawable(var1);
               } else {
                  this.val$view.setBackground(var1);
               }

            }
         });
      }

   }

   public static void setRoundCorner(View var0, Drawable var1, float var2) {
      if (var2 == 0.0F) {
         if (var0.getMeasuredWidth() == 0 && var0.getMeasuredHeight() == 0) {
            var0.addOnLayoutChangeListener(new View.OnLayoutChangeListener(var0, var1) {
               final Drawable val$resourceId;
               final View val$view;

               {
                  this.val$view = var1;
                  this.val$resourceId = var2;
               }

               public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
                  ((RequestBuilder)((RequestBuilder)Glide.with(this.val$view).asDrawable().load(this.val$resourceId).transform(new CenterCrop())).override(this.val$view.getMeasuredWidth(), this.val$view.getMeasuredHeight())).into(new CustomTarget<Drawable>(this) {
                     final <undefinedtype> this$0;

                     {
                        this.this$0 = var1;
                     }

                     public void onLoadCleared(Drawable var1) {
                     }

                     public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                        if (VERSION.SDK_INT <= 16) {
                           this.this$0.val$view.setBackgroundDrawable(var1);
                        } else {
                           this.this$0.val$view.setBackground(var1);
                        }

                     }
                  });
               }
            });
         } else {
            ((RequestBuilder)((RequestBuilder)Glide.with(var0).asDrawable().load(var1).transform(new CenterCrop())).override(var0.getMeasuredWidth(), var0.getMeasuredHeight())).into(new CustomTarget<Drawable>(var0) {
               final View val$view;

               {
                  this.val$view = var1;
               }

               public void onLoadCleared(Drawable var1) {
               }

               public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                  if (VERSION.SDK_INT <= 16) {
                     this.val$view.setBackgroundDrawable(var1);
                  } else {
                     this.val$view.setBackground(var1);
                  }

               }
            });
         }
      } else if (var0.getMeasuredWidth() == 0 && var0.getMeasuredHeight() == 0) {
         var0.addOnLayoutChangeListener(new View.OnLayoutChangeListener(var0, var1, var2) {
            final float val$cornerDipValue;
            final Drawable val$resourceId;
            final View val$view;

            {
               this.val$view = var1;
               this.val$resourceId = var2;
               this.val$cornerDipValue = var3;
            }

            public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
               ((RequestBuilder)((RequestBuilder)Glide.with(this.val$view).load(this.val$resourceId).transform(new Transformation[]{new CenterCrop(), new RoundedCorners((int)this.val$cornerDipValue)})).override(this.val$view.getMeasuredWidth(), this.val$view.getMeasuredHeight())).into(new CustomTarget<Drawable>(this) {
                  final <undefinedtype> this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void onLoadCleared(Drawable var1) {
                  }

                  public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
                     if (VERSION.SDK_INT <= 16) {
                        this.this$0.val$view.setBackgroundDrawable(var1);
                     } else {
                        this.this$0.val$view.setBackground(var1);
                     }

                  }
               });
            }
         });
      } else {
         ((RequestBuilder)((RequestBuilder)Glide.with(var0).load(var1).transform(new Transformation[]{new CenterCrop(), new RoundedCorners((int)var2)})).override(var0.getMeasuredWidth(), var0.getMeasuredHeight())).into(new CustomTarget<Drawable>(var0) {
            final View val$view;

            {
               this.val$view = var1;
            }

            public void onLoadCleared(Drawable var1) {
            }

            public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
               if (VERSION.SDK_INT <= 16) {
                  this.val$view.setBackgroundDrawable(var1);
               } else {
                  this.val$view.setBackground(var1);
               }

            }
         });
      }

   }
}
