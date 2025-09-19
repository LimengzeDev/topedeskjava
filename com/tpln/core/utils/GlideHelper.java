package com.tpln.core.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.tpln.core.R.drawable;
import com.tpln.core.utils.glidetransform.GlideRoundCornersBothSidesTransform;
import com.tpln.core.utils.glidetransform.GlideRoundedCornersTransform;
import com.tpln.core.utils.glidetransform.RoundDirection;
import com.tpln.core.utils.glidetransform.RoundUtilsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ'\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0015J'\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\n2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\nJ\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0018\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\"\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\nJ8\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\n2\u0014\b\u0002\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u001fJ*\u0010 \u001a\u00020\u0010\"\n\b\u0000\u0010!\u0018\u0001*\u00020\u00072\u0006\u0010\u0019\u001a\u0002H!2\u0006\u0010\u001a\u001a\u00020\u001bH\u0086\b¢\u0006\u0002\u0010\"J6\u0010 \u001a\u00020\u0010\"\n\b\u0000\u0010!\u0018\u0001*\u00020\u00072\u0006\u0010\u0019\u001a\u0002H!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\nH\u0086\b¢\u0006\u0002\u0010#JO\u0010 \u001a\u00020\u0010\"\n\b\u0000\u0010!\u0018\u0001*\u00020\u00072\u0006\u0010\u0019\u001a\u0002H!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\n2\u0014\b\u0006\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u001fH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010$J,\u0010%\u001a\u00020\u0010\"\n\b\u0000\u0010!\u0018\u0001*\u00020\u00072\u0006\u0010\u0019\u001a\u0002H!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0086\b¢\u0006\u0002\u0010\"J2\u0010&\u001a\u00020\u0010\"\n\b\u0000\u0010!\u0018\u0001*\u00020\u00072\u0006\u0010\u0019\u001a\u0002H!2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\nH\u0087\b¢\u0006\u0002\u0010#JU\u0010&\u001a\u00020\u0010\"\n\b\u0000\u0010!\u0018\u0001*\u00020\u00072\u0006\u0010\u0019\u001a\u0002H!2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\n2\u0014\b\u0006\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00100\u001fH\u0087\bø\u0001\u0000¢\u0006\u0002\u0010(J2\u0010)\u001a\u00020\u0010\"\n\b\u0000\u0010!\u0018\u0001*\u00020\u00072\u0006\u0010\u0019\u001a\u0002H!2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\nH\u0087\b¢\u0006\u0002\u0010#J&\u0010*\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\nJ0\u0010+\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010'\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010,\u001a\u00020-J2\u0010.\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002002\u0006\u0010\u001d\u001a\u00020\nH\u0007\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00062"},
   d2 = {"Lcom/tpln/core/utils/GlideHelper;", "", "()V", "buildCircleTransformation", "Lcom/bumptech/glide/load/MultiTransformation;", "Landroid/graphics/Bitmap;", "imageView", "Landroid/widget/ImageView;", "buildRoundCornerTransformation", "cornerRadius", "", "isDestroy", "", "mActivity", "Landroid/app/Activity;", "playGifImageView", "", "gifImageView", "drawable", "Landroid/graphics/drawable/Drawable;", "views", "(Landroid/widget/ImageView;Landroid/graphics/drawable/Drawable;Ljava/lang/Integer;)V", "(Landroid/widget/ImageView;ILjava/lang/Integer;)V", "playGifImageViewCircle", "showCircleImageView", "target", "url", "", "showGif", "placeHolderId", "listener", "Lkotlin/Function1;", "showImageView", "T", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "(Landroid/widget/ImageView;Ljava/lang/String;I)V", "(Landroid/widget/ImageView;Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "showImageViewNoCache", "showRadiusImageView", "radius", "(Landroid/widget/ImageView;Ljava/lang/String;IILkotlin/jvm/functions/Function1;)V", "showRadiusImageViewNoCache", "showRightRadiusImageView", "showSpecifyRoundImageView", "direction", "Lcom/tpln/core/utils/glidetransform/RoundDirection;", "showSpecifyRoundImageViewByBothSides", "leftRadius", "", "rightRadius", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class GlideHelper {
   public static final GlideHelper INSTANCE = new GlideHelper();

   private GlideHelper() {
   }

   private final MultiTransformation<Bitmap> buildCircleTransformation(ImageView var1) {
      ImageView.ScaleType var3 = var1.getScaleType();
      int var2;
      if (var3 == null) {
         var2 = -1;
      } else {
         var2 = GlideHelper.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      }

      MultiTransformation var4;
      switch (var2) {
         case 1:
         case 2:
         case 3:
         case 4:
            var4 = new MultiTransformation(new Transformation[]{(Transformation)(new FitCenter()), (Transformation)(new CircleCrop())});
            break;
         case 5:
         case 6:
            var4 = new MultiTransformation(new Transformation[]{(Transformation)(new CenterCrop()), (Transformation)(new CircleCrop())});
            break;
         default:
            var4 = new MultiTransformation(new Transformation[]{(Transformation)(new CenterCrop()), (Transformation)(new CircleCrop())});
      }

      return var4;
   }

   // $FF: synthetic method
   public static void playGifImageView$default(GlideHelper var0, ImageView var1, int var2, Integer var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      var0.playGifImageView(var1, var2, var3);
   }

   // $FF: synthetic method
   public static void playGifImageView$default(GlideHelper var0, ImageView var1, Drawable var2, Integer var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      var0.playGifImageView(var1, var2, var3);
   }

   // $FF: synthetic method
   public static void showGif$default(GlideHelper var0, ImageView var1, String var2, int var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = -1;
      }

      var0.showGif(var1, var2, var3);
   }

   // $FF: synthetic method
   public static void showGif$default(GlideHelper var0, ImageView var1, String var2, int var3, Function1 var4, int var5, Object var6) {
      if ((var5 & 4) != 0) {
         var3 = -1;
      }

      if ((var5 & 8) != 0) {
         var4 = (Function1)null.INSTANCE;
      }

      var0.showGif(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void showImageView$default(GlideHelper var0, ImageView var1, String var2, int var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = -1;
      }

      Intrinsics.checkNotNullParameter(var1, "target");
      if (var2 != null) {
         if (var3 == -1) {
            Glide.with(var1.getContext()).load(var2).into(var1);
         } else {
            ((RequestBuilder)Glide.with(var1.getContext()).load(var2).placeholder(var3)).into(var1);
         }
      }

   }

   // $FF: synthetic method
   public static void showImageView$default(GlideHelper var0, ImageView var1, String var2, int var3, Function1 var4, int var5, Object var6) {
      if ((var5 & 4) != 0) {
         var3 = -1;
      }

      if ((var5 & 8) != 0) {
         var4 = (Function1)null.INSTANCE;
      }

      Intrinsics.checkNotNullParameter(var1, "target");
      Intrinsics.checkNotNullParameter(var4, "listener");
      if (var2 != null) {
         RequestListener var7 = new RequestListener<Drawable>(var4) {
            final Function1<Boolean, Unit> $listener;

            public {
               this.$listener = var1;
            }

            public boolean onLoadFailed(GlideException var1, Object var2, Target<Drawable> var3, boolean var4) {
               Intrinsics.checkNotNullParameter(var3, "target");
               this.$listener.invoke(false);
               return false;
            }

            public boolean onResourceReady(Drawable var1, Object var2, Target<Drawable> var3, DataSource var4, boolean var5) {
               Intrinsics.checkNotNullParameter(var1, "resource");
               Intrinsics.checkNotNullParameter(var2, "model");
               Intrinsics.checkNotNullParameter(var4, "dataSource");
               this.$listener.invoke(true);
               return false;
            }
         };
         if (var3 == -1) {
            Glide.with(var1.getContext()).load(var2).addListener((RequestListener)var7).into(var1);
         } else {
            ((RequestBuilder)Glide.with(var1.getContext()).load(var2).placeholder(var3)).addListener((RequestListener)var7).into(var1);
         }
      }

   }

   // $FF: synthetic method
   public static void showRadiusImageView$default(GlideHelper var0, ImageView var1, String var2, int var3, int var4, Function1 var5, int var6, Object var7) {
      if ((var6 & 8) != 0) {
         var4 = -1;
      }

      if ((var6 & 16) != 0) {
         var5 = (Function1)null.INSTANCE;
      }

      Intrinsics.checkNotNullParameter(var1, "target");
      Intrinsics.checkNotNullParameter(var2, "url");
      Intrinsics.checkNotNullParameter(var5, "listener");
      RequestOptions var9 = new RequestOptions();
      var9.transform((Transformation)var0.buildRoundCornerTransformation(var1, var3));
      RequestListener var8 = new RequestListener<Drawable>(var5) {
         final Function1<Boolean, Unit> $listener;

         public {
            this.$listener = var1;
         }

         public boolean onLoadFailed(GlideException var1, Object var2, Target<Drawable> var3, boolean var4) {
            Intrinsics.checkNotNullParameter(var3, "target");
            this.$listener.invoke(false);
            return false;
         }

         public boolean onResourceReady(Drawable var1, Object var2, Target<Drawable> var3, DataSource var4, boolean var5) {
            Intrinsics.checkNotNullParameter(var1, "resource");
            Intrinsics.checkNotNullParameter(var2, "model");
            Intrinsics.checkNotNullParameter(var4, "dataSource");
            this.$listener.invoke(true);
            return false;
         }
      };
      if (var4 == -1) {
         Glide.with(var1.getContext()).load(var2).apply((BaseRequestOptions)var9).addListener((RequestListener)var8).into(var1);
      } else {
         ((RequestBuilder)Glide.with(var1.getContext()).load(var2).placeholder(var4)).addListener((RequestListener)var8).apply((BaseRequestOptions)var9).into(var1);
      }

   }

   public final MultiTransformation<Bitmap> buildRoundCornerTransformation(ImageView var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "imageView");
      ImageView.ScaleType var4 = var1.getScaleType();
      int var3;
      if (var4 == null) {
         var3 = -1;
      } else {
         var3 = GlideHelper.WhenMappings.$EnumSwitchMapping$0[var4.ordinal()];
      }

      MultiTransformation var5;
      switch (var3) {
         case 1:
         case 2:
         case 3:
         case 4:
            var5 = new MultiTransformation(new Transformation[]{(Transformation)(new FitCenter()), (Transformation)(new RoundedCorners(var2))});
            break;
         case 5:
            var5 = new MultiTransformation(new Transformation[]{(Transformation)(new CenterCrop()), (Transformation)(new RoundedCorners(var2))});
            break;
         case 6:
            var5 = new MultiTransformation(new Transformation[]{(Transformation)(new CenterInside()), (Transformation)(new RoundedCorners(var2))});
            break;
         default:
            var5 = new MultiTransformation(new Transformation[]{(Transformation)(new CenterCrop()), (Transformation)(new RoundedCorners(var2))});
      }

      return var5;
   }

   public final boolean isDestroy(Activity var1) {
      boolean var2;
      if (var1 == null || var1.isFinishing() || VERSION.SDK_INT >= 17 && var1.isDestroyed()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final void playGifImageView(ImageView var1, int var2, Integer var3) {
      Intrinsics.checkNotNullParameter(var1, "gifImageView");
      if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
         L.i("当前是插件");
         BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, var2, var3, (Continuation)null) {
            final int $drawable;
            final ImageView $gifImageView;
            final Integer $views;
            int label;

            {
               this.$gifImageView = var1;
               this.$drawable = var2;
               this.$views = var3;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(this.$gifImageView, this.$drawable, this.$views, var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  CoroutineContext var4 = (CoroutineContext)Dispatchers.getIO();
                  Function2 var6 = (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$gifImageView, this.$drawable, this.$views, (Continuation)null) {
                     final int $drawable;
                     final ImageView $gifImageView;
                     final Integer $views;
                     Object L$0;
                     Object L$1;
                     int label;

                     {
                        this.$gifImageView = var1;
                        this.$drawable = var2;
                        this.$views = var3;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.$gifImageView, this.$drawable, this.$views, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object param1) {
                        // $FF: Couldn't be decompiled
                     }
                  });
                  Continuation var5 = (Continuation)this;
                  this.label = 1;
                  if (BuildersKt.withContext(var4, var6, var5) == var3) {
                     return var3;
                  }
               }

               return Unit.INSTANCE;
            }
         }), 3, (Object)null);
      } else {
         L.i("当前不是插件");
         Glide.with(var1.getContext()).load(var2).into((Target)(new SimpleTarget<Drawable>(var1, var3) {
            final ImageView $gifImageView;
            final Integer $views;

            {
               this.$gifImageView = var1;
               this.$views = var2;
            }

            public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
               Intrinsics.checkNotNullParameter(var1, "resource");
               Context var5 = this.$gifImageView.getContext();
               Activity var6;
               if (var5 instanceof Activity) {
                  var6 = (Activity)var5;
               } else {
                  var6 = null;
               }

               if (var6 != null) {
                  Integer var4 = this.$views;
                  ImageView var3 = this.$gifImageView;
                  if (!GlideHelper.INSTANCE.isDestroy(var6)) {
                     if (var1 instanceof GifDrawable) {
                        if (var4 != null) {
                           ((Number)var4).intValue();
                           ((GifDrawable)var1).setLoopCount(var4);
                        }

                        var3.setImageDrawable(var1);
                        ((GifDrawable)var1).start();
                     } else {
                        var3.setBackground(var1);
                     }
                  }
               } else {
                  Integer var7 = this.$views;
                  ImageView var8 = this.$gifImageView;
                  <undefinedtype> var9 = (<undefinedtype>)this;
                  if (var1 instanceof GifDrawable) {
                     if (var7 != null) {
                        ((Number)var7).intValue();
                        ((GifDrawable)var1).setLoopCount(var7);
                     }

                     var8.setImageDrawable(var1);
                     ((GifDrawable)var1).start();
                  } else {
                     var8.setBackground(var1);
                  }
               }

            }
         }));
      }

   }

   public final void playGifImageView(ImageView var1, Drawable var2, Integer var3) {
      Intrinsics.checkNotNullParameter(var1, "gifImageView");
      Intrinsics.checkNotNullParameter(var2, "drawable");
      Glide.with(var1.getContext()).load(var2).into((Target)(new SimpleTarget<Drawable>(var1, var3) {
         final ImageView $gifImageView;
         final Integer $views;

         {
            this.$gifImageView = var1;
            this.$views = var2;
         }

         public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
            Intrinsics.checkNotNullParameter(var1, "resource");
            Context var5 = this.$gifImageView.getContext();
            Activity var6;
            if (var5 instanceof Activity) {
               var6 = (Activity)var5;
            } else {
               var6 = null;
            }

            ImageView var4;
            if (var6 != null) {
               Integer var3 = this.$views;
               var4 = this.$gifImageView;
               if (!GlideHelper.INSTANCE.isDestroy(var6)) {
                  if (var1 instanceof GifDrawable) {
                     if (var3 != null) {
                        ((Number)var3).intValue();
                        ((GifDrawable)var1).setLoopCount(var3);
                     }

                     var4.setImageDrawable(var1);
                     ((GifDrawable)var1).start();
                  } else {
                     var4.setBackground(var1);
                  }
               }
            } else {
               Integer var8 = this.$views;
               var4 = this.$gifImageView;
               <undefinedtype> var7 = (<undefinedtype>)this;
               if (var1 instanceof GifDrawable) {
                  if (var8 != null) {
                     ((Number)var8).intValue();
                     ((GifDrawable)var1).setLoopCount(var8);
                  }

                  var4.setImageDrawable(var1);
                  ((GifDrawable)var1).start();
               } else {
                  var4.setBackground(var1);
               }
            }

         }
      }));
   }

   public final void playGifImageViewCircle(ImageView var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "gifImageView");
      Glide.with(var1.getContext()).load(var2).into((Target)(new SimpleTarget<Drawable>(var1) {
         final ImageView $gifImageView;

         {
            this.$gifImageView = var1;
         }

         public void onResourceReady(Drawable var1, Transition<? super Drawable> var2) {
            Intrinsics.checkNotNullParameter(var1, "resource");
            Context var4 = this.$gifImageView.getContext();
            Activity var5;
            if (var4 instanceof Activity) {
               var5 = (Activity)var4;
            } else {
               var5 = null;
            }

            if (var5 != null) {
               ImageView var3 = this.$gifImageView;
               if (!GlideHelper.INSTANCE.isDestroy(var5)) {
                  if (var1 instanceof GifDrawable) {
                     GifDrawable var8 = (GifDrawable)var1;
                     var8.setLoopCount(-1);
                     var3.setImageDrawable(var1);
                     var8.start();
                  } else {
                     var3.setBackground(var1);
                  }
               }
            } else {
               ImageView var9 = this.$gifImageView;
               <undefinedtype> var6 = (<undefinedtype>)this;
               if (var1 instanceof GifDrawable) {
                  GifDrawable var7 = (GifDrawable)var1;
                  var7.setLoopCount(-1);
                  var9.setImageDrawable(var1);
                  var7.start();
               } else {
                  var9.setBackground(var1);
               }
            }

         }
      }));
   }

   public final void showCircleImageView(ImageView var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "target");
      if (var2 != null) {
         int var3;
         if (!AppManagerKt.isIEnglish() && !AppManagerKt.isInternationChannel()) {
            var3 = drawable.default_head_portrait;
         } else {
            var3 = drawable.default_head_portrait_english;
         }

         ((RequestBuilder)Glide.with(var1.getContext()).load(var2).placeholder(var3)).apply((BaseRequestOptions)RequestOptions.bitmapTransform((Transformation)INSTANCE.buildCircleTransformation(var1))).into(var1);
      }

   }

   public final void showGif(ImageView var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "gifImageView");
      if (var2 != null) {
         INSTANCE.showGif(var1, var2, -1);
      }

   }

   public final void showGif(ImageView var1, String var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "gifImageView");
      this.showGif(var1, var2, var3, (Function1)null.INSTANCE);
   }

   public final void showGif(ImageView var1, String var2, int var3, Function1<? super Boolean, Unit> var4) {
      Intrinsics.checkNotNullParameter(var1, "gifImageView");
      Intrinsics.checkNotNullParameter(var4, "listener");
      if (var2 != null) {
         RequestListener var5 = new RequestListener<GifDrawable>(var4) {
            final Function1<Boolean, Unit> $listener;

            {
               this.$listener = var1;
            }

            public boolean onLoadFailed(GlideException var1, Object var2, Target<GifDrawable> var3, boolean var4) {
               Intrinsics.checkNotNullParameter(var3, "target");
               this.$listener.invoke(false);
               return false;
            }

            public boolean onResourceReady(GifDrawable var1, Object var2, Target<GifDrawable> var3, DataSource var4, boolean var5) {
               Intrinsics.checkNotNullParameter(var1, "resource");
               Intrinsics.checkNotNullParameter(var2, "model");
               Intrinsics.checkNotNullParameter(var4, "dataSource");
               this.$listener.invoke(true);
               return false;
            }
         };
         if (var3 != -1) {
            ((RequestBuilder)((RequestBuilder)Glide.with(var1.getContext()).asGif().load(var2).placeholder(var3)).addListener((RequestListener)var5).diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)).into(var1);
         } else {
            ((RequestBuilder)Glide.with(var1.getContext()).asGif().load(var2).addListener((RequestListener)var5).diskCacheStrategy(DiskCacheStrategy.AUTOMATIC)).into(var1);
         }
      }

   }

   // $FF: synthetic method
   public final <T extends ImageView> void showImageView(T var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "target");
      Intrinsics.checkNotNullParameter(var2, "url");
      Glide.with(var1.getContext()).load(var2).into(var1);
   }

   // $FF: synthetic method
   public final <T extends ImageView> void showImageView(T var1, String var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "target");
      if (var2 != null) {
         if (var3 == -1) {
            Glide.with(var1.getContext()).load(var2).into(var1);
         } else {
            ((RequestBuilder)Glide.with(var1.getContext()).load(var2).placeholder(var3)).into(var1);
         }
      }

   }

   // $FF: synthetic method
   public final <T extends ImageView> void showImageView(T var1, String var2, int var3, Function1<? super Boolean, Unit> var4) {
      Intrinsics.checkNotNullParameter(var1, "target");
      Intrinsics.checkNotNullParameter(var4, "listener");
      if (var2 != null) {
         RequestListener var5 = new RequestListener<Drawable>(var4) {
            final Function1<Boolean, Unit> $listener;

            public {
               this.$listener = var1;
            }

            public boolean onLoadFailed(GlideException var1, Object var2, Target<Drawable> var3, boolean var4) {
               Intrinsics.checkNotNullParameter(var3, "target");
               this.$listener.invoke(false);
               return false;
            }

            public boolean onResourceReady(Drawable var1, Object var2, Target<Drawable> var3, DataSource var4, boolean var5) {
               Intrinsics.checkNotNullParameter(var1, "resource");
               Intrinsics.checkNotNullParameter(var2, "model");
               Intrinsics.checkNotNullParameter(var4, "dataSource");
               this.$listener.invoke(true);
               return false;
            }
         };
         if (var3 == -1) {
            Glide.with(var1.getContext()).load(var2).addListener((RequestListener)var5).into(var1);
         } else {
            ((RequestBuilder)Glide.with(var1.getContext()).load(var2).placeholder(var3)).addListener((RequestListener)var5).into(var1);
         }
      }

   }

   // $FF: synthetic method
   public final <T extends ImageView> void showImageViewNoCache(T var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "target");
      if (var2 != null) {
         ((RequestBuilder)((RequestBuilder)Glide.with(var1.getContext()).load(var2).skipMemoryCache(true)).diskCacheStrategy(DiskCacheStrategy.NONE)).into(var1);
      }

   }

   // $FF: synthetic method
   public final <T extends ImageView> void showRadiusImageView(T var1, String var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "target");
      Intrinsics.checkNotNullParameter(var2, "url");
      RequestOptions var4 = new RequestOptions();
      var4.transform((Transformation)this.buildRoundCornerTransformation(var1, var3));
      RequestListener var5 = new RequestListener<Drawable>() {
         public boolean onLoadFailed(GlideException var1, Object var2, Target<Drawable> var3, boolean var4) {
            Intrinsics.checkNotNullParameter(var3, "target");
            return false;
         }

         public boolean onResourceReady(Drawable var1, Object var2, Target<Drawable> var3, DataSource var4, boolean var5) {
            Intrinsics.checkNotNullParameter(var1, "resource");
            Intrinsics.checkNotNullParameter(var2, "model");
            Intrinsics.checkNotNullParameter(var4, "dataSource");
            return false;
         }
      };
      Glide.with(var1.getContext()).load(var2).apply((BaseRequestOptions)var4).addListener((RequestListener)var5).into(var1);
   }

   // $FF: synthetic method
   public final <T extends ImageView> void showRadiusImageView(T var1, String var2, int var3, int var4, Function1<? super Boolean, Unit> var5) {
      Intrinsics.checkNotNullParameter(var1, "target");
      Intrinsics.checkNotNullParameter(var2, "url");
      Intrinsics.checkNotNullParameter(var5, "listener");
      RequestOptions var6 = new RequestOptions();
      var6.transform((Transformation)this.buildRoundCornerTransformation(var1, var3));
      RequestListener var7 = new RequestListener<Drawable>(var5) {
         final Function1<Boolean, Unit> $listener;

         public {
            this.$listener = var1;
         }

         public boolean onLoadFailed(GlideException var1, Object var2, Target<Drawable> var3, boolean var4) {
            Intrinsics.checkNotNullParameter(var3, "target");
            this.$listener.invoke(false);
            return false;
         }

         public boolean onResourceReady(Drawable var1, Object var2, Target<Drawable> var3, DataSource var4, boolean var5) {
            Intrinsics.checkNotNullParameter(var1, "resource");
            Intrinsics.checkNotNullParameter(var2, "model");
            Intrinsics.checkNotNullParameter(var4, "dataSource");
            this.$listener.invoke(true);
            return false;
         }
      };
      if (var4 == -1) {
         Glide.with(var1.getContext()).load(var2).apply((BaseRequestOptions)var6).addListener((RequestListener)var7).into(var1);
      } else {
         ((RequestBuilder)Glide.with(var1.getContext()).load(var2).placeholder(var4)).addListener((RequestListener)var7).apply((BaseRequestOptions)var6).into(var1);
      }

   }

   // $FF: synthetic method
   public final <T extends ImageView> void showRadiusImageViewNoCache(T var1, String var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "target");
      Intrinsics.checkNotNullParameter(var2, "url");
      RequestOptions var4 = new RequestOptions();
      var4.transform((Transformation)this.buildRoundCornerTransformation(var1, var3));
      ((RequestBuilder)((RequestBuilder)Glide.with(var1.getContext()).load(var2).skipMemoryCache(true)).diskCacheStrategy(DiskCacheStrategy.NONE)).apply((BaseRequestOptions)var4).into(var1);
   }

   public final void showRightRadiusImageView(ImageView var1, String var2, int var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "target");
      Intrinsics.checkNotNullParameter(var2, "url");
      RequestOptions var5 = new RequestOptions();
      var5.optionalTransform((Transformation)(new GlideRoundedCornersTransform((float)var3, GlideRoundedCornersTransform.CornerType.RIGHT)));
      ((RequestBuilder)Glide.with(var1.getContext()).load(var2).apply((BaseRequestOptions)var5).placeholder(var4)).into(var1);
   }

   public final void showSpecifyRoundImageView(ImageView var1, String var2, int var3, int var4, RoundDirection var5) {
      Intrinsics.checkNotNullParameter(var1, "target");
      Intrinsics.checkNotNullParameter(var5, "direction");
      RequestOptions var6 = new RequestOptions();
      var6.optionalTransform((Transformation)(new GlideRoundedCornersTransform((float)var3, RoundUtilsKt.directionToCornerType(var5))));
      if (var2 != null) {
         ((RequestBuilder)Glide.with(var1.getContext()).load(var2).apply((BaseRequestOptions)var6).placeholder(var4)).into(var1);
      }

   }

   public final void showSpecifyRoundImageViewByBothSides(ImageView var1, String var2, float var3, float var4, int var5) {
      Intrinsics.checkNotNullParameter(var1, "target");
      RequestOptions var6 = new RequestOptions();
      var6.optionalTransform((Transformation)(new GlideRoundCornersBothSidesTransform(var3, var4)));
      if (var2 != null) {
         RequestBuilder var7 = Glide.with(var1.getContext()).load(var2).apply((BaseRequestOptions)var6);
         if (var5 != 0) {
            var7.placeholder(var5);
         }

         var7.into(var1);
      }

   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[ScaleType.values().length];
         var0[ScaleType.FIT_CENTER.ordinal()] = 1;
         var0[ScaleType.FIT_START.ordinal()] = 2;
         var0[ScaleType.FIT_END.ordinal()] = 3;
         var0[ScaleType.FIT_XY.ordinal()] = 4;
         var0[ScaleType.CENTER_CROP.ordinal()] = 5;
         var0[ScaleType.CENTER_INSIDE.ordinal()] = 6;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
