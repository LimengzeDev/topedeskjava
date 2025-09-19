package com.bumptech.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.ErrorRequestCoordinator;
import com.bumptech.glide.request.FutureTarget;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.RequestFutureTarget;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.SingleRequest;
import com.bumptech.glide.request.ThumbnailRequestCoordinator;
import com.bumptech.glide.request.target.PreloadTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.target.ViewTarget;
import com.bumptech.glide.signature.AndroidResourceSignature;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

public class RequestBuilder<TranscodeType> extends BaseRequestOptions<RequestBuilder<TranscodeType>> implements Cloneable, ModelTypes<RequestBuilder<TranscodeType>> {
   protected static final RequestOptions DOWNLOAD_ONLY_OPTIONS;
   private final Context context;
   private RequestBuilder<TranscodeType> errorBuilder;
   private final Glide glide;
   private final GlideContext glideContext;
   private boolean isDefaultTransitionOptionsSet;
   private boolean isModelSet;
   private boolean isThumbnailBuilt;
   private Object model;
   private List<RequestListener<TranscodeType>> requestListeners;
   private final RequestManager requestManager;
   private Float thumbSizeMultiplier;
   private RequestBuilder<TranscodeType> thumbnailBuilder;
   private final Class<TranscodeType> transcodeClass;
   private TransitionOptions<?, ? super TranscodeType> transitionOptions;

   static {
      DOWNLOAD_ONLY_OPTIONS = (RequestOptions)((RequestOptions)((RequestOptions)(new RequestOptions()).diskCacheStrategy(DiskCacheStrategy.DATA)).priority(Priority.LOW)).skipMemoryCache(true);
   }

   protected RequestBuilder(Glide var1, RequestManager var2, Class<TranscodeType> var3, Context var4) {
      this.isDefaultTransitionOptionsSet = true;
      this.glide = var1;
      this.requestManager = var2;
      this.transcodeClass = var3;
      this.context = var4;
      this.transitionOptions = var2.getDefaultTransitionOptions(var3);
      this.glideContext = var1.getGlideContext();
      this.initRequestListeners(var2.getDefaultRequestListeners());
      this.apply(var2.getDefaultRequestOptions());
   }

   protected RequestBuilder(Class<TranscodeType> var1, RequestBuilder<?> var2) {
      this(var2.glide, var2.requestManager, var1, var2.context);
      this.model = var2.model;
      this.isModelSet = var2.isModelSet;
      this.apply(var2);
   }

   private RequestBuilder<TranscodeType> applyResourceThemeAndSignature(RequestBuilder<TranscodeType> var1) {
      return (RequestBuilder)((RequestBuilder)var1.theme(this.context.getTheme())).signature(AndroidResourceSignature.obtain(this.context));
   }

   private Request buildRequest(Target<TranscodeType> var1, RequestListener<TranscodeType> var2, BaseRequestOptions<?> var3, Executor var4) {
      return this.buildRequestRecursive(new Object(), var1, var2, (RequestCoordinator)null, this.transitionOptions, var3.getPriority(), var3.getOverrideWidth(), var3.getOverrideHeight(), var3, var4);
   }

   private Request buildRequestRecursive(Object var1, Target<TranscodeType> var2, RequestListener<TranscodeType> var3, RequestCoordinator var4, TransitionOptions<?, ? super TranscodeType> var5, Priority var6, int var7, int var8, BaseRequestOptions<?> var9, Executor var10) {
      Object var15;
      Object var17;
      if (this.errorBuilder != null) {
         var15 = new ErrorRequestCoordinator(var1, var4);
         var17 = var15;
      } else {
         Object var16 = null;
         var15 = var4;
         var17 = var16;
      }

      Request var18 = this.buildThumbnailRequestRecursive(var1, var2, var3, (RequestCoordinator)var15, var5, var6, var7, var8, var9, var10);
      if (var17 == null) {
         return var18;
      } else {
         int var14 = this.errorBuilder.getOverrideWidth();
         int var13 = this.errorBuilder.getOverrideHeight();
         int var12 = var14;
         int var11 = var13;
         if (Util.isValidDimensions(var7, var8)) {
            var12 = var14;
            var11 = var13;
            if (!this.errorBuilder.isValidOverride()) {
               var12 = var9.getOverrideWidth();
               var11 = var9.getOverrideHeight();
            }
         }

         RequestBuilder var19 = this.errorBuilder;
         ((ErrorRequestCoordinator)var17).setRequests(var18, var19.buildRequestRecursive(var1, var2, var3, (RequestCoordinator)var17, var19.transitionOptions, var19.getPriority(), var12, var11, this.errorBuilder, var10));
         return (Request)var17;
      }
   }

   private Request buildThumbnailRequestRecursive(Object var1, Target<TranscodeType> var2, RequestListener<TranscodeType> var3, RequestCoordinator var4, TransitionOptions<?, ? super TranscodeType> var5, Priority var6, int var7, int var8, BaseRequestOptions<?> var9, Executor var10) {
      RequestBuilder var16 = this.thumbnailBuilder;
      ThumbnailRequestCoordinator var18;
      if (var16 != null) {
         if (!this.isThumbnailBuilt) {
            TransitionOptions var15 = var16.transitionOptions;
            if (var16.isDefaultTransitionOptionsSet) {
               var15 = var5;
            }

            Priority var21;
            if (var16.isPrioritySet()) {
               var21 = this.thumbnailBuilder.getPriority();
            } else {
               var21 = this.getThumbnailPriority(var6);
            }

            int var13 = this.thumbnailBuilder.getOverrideWidth();
            int var14 = this.thumbnailBuilder.getOverrideHeight();
            int var12 = var13;
            int var11 = var14;
            if (Util.isValidDimensions(var7, var8)) {
               var12 = var13;
               var11 = var14;
               if (!this.thumbnailBuilder.isValidOverride()) {
                  var12 = var9.getOverrideWidth();
                  var11 = var9.getOverrideHeight();
               }
            }

            var18 = new ThumbnailRequestCoordinator(var1, var4);
            Request var19 = this.obtainRequest(var1, var2, var3, var9, var18, var5, var6, var7, var8, var10);
            this.isThumbnailBuilt = true;
            RequestBuilder var20 = this.thumbnailBuilder;
            Request var17 = var20.buildRequestRecursive(var1, var2, var3, var18, var15, var21, var12, var11, var20, var10);
            this.isThumbnailBuilt = false;
            var18.setRequests(var19, var17);
            return var18;
         } else {
            throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
         }
      } else if (this.thumbSizeMultiplier != null) {
         var18 = new ThumbnailRequestCoordinator(var1, var4);
         var18.setRequests(this.obtainRequest(var1, var2, var3, var9, var18, var5, var6, var7, var8, var10), this.obtainRequest(var1, var2, var3, var9.clone().sizeMultiplier(this.thumbSizeMultiplier), var18, var5, this.getThumbnailPriority(var6), var7, var8, var10));
         return var18;
      } else {
         return this.obtainRequest(var1, var2, var3, var9, var4, var5, var6, var7, var8, var10);
      }
   }

   private RequestBuilder<TranscodeType> cloneWithNullErrorAndThumbnail() {
      RequestBuilder var1 = this.clone();
      RequestBuilder var2 = (RequestBuilder)null;
      return var1.error((RequestBuilder)null).thumbnail((RequestBuilder)null);
   }

   private Priority getThumbnailPriority(Priority var1) {
      int var2 = null.$SwitchMap$com$bumptech$glide$Priority[var1.ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3 && var2 != 4) {
               StringBuilder var3 = new StringBuilder();
               var3.append("unknown priority: ");
               var3.append(this.getPriority());
               throw new IllegalArgumentException(var3.toString());
            } else {
               return Priority.IMMEDIATE;
            }
         } else {
            return Priority.HIGH;
         }
      } else {
         return Priority.NORMAL;
      }
   }

   private void initRequestListeners(List<RequestListener<Object>> var1) {
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         this.addListener((RequestListener)var2.next());
      }

   }

   private <Y extends Target<TranscodeType>> Y into(Y var1, RequestListener<TranscodeType> var2, BaseRequestOptions<?> var3, Executor var4) {
      Preconditions.checkNotNull(var1);
      if (this.isModelSet) {
         Request var5 = this.buildRequest(var1, var2, var3, var4);
         Request var6 = var1.getRequest();
         if (var5.isEquivalentTo(var6) && !this.isSkipMemoryCacheWithCompletePreviousRequest(var3, var6)) {
            if (!((Request)Preconditions.checkNotNull(var6)).isRunning()) {
               var6.begin();
            }

            return var1;
         } else {
            this.requestManager.clear(var1);
            var1.setRequest(var5);
            this.requestManager.track(var1, var5);
            return var1;
         }
      } else {
         throw new IllegalArgumentException("You must call #load() before calling #into()");
      }
   }

   private boolean isSkipMemoryCacheWithCompletePreviousRequest(BaseRequestOptions<?> var1, Request var2) {
      boolean var3;
      if (!var1.isMemoryCacheable() && var2.isComplete()) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private RequestBuilder<TranscodeType> loadGeneric(Object var1) {
      if (this.isAutoCloneEnabled()) {
         return this.clone().loadGeneric(var1);
      } else {
         this.model = var1;
         this.isModelSet = true;
         return (RequestBuilder)this.selfOrThrowIfLocked();
      }
   }

   private RequestBuilder<TranscodeType> maybeApplyOptionsResourceUri(Uri var1, RequestBuilder<TranscodeType> var2) {
      return var1 != null && "android.resource".equals(var1.getScheme()) ? this.applyResourceThemeAndSignature(var2) : var2;
   }

   private Request obtainRequest(Object var1, Target<TranscodeType> var2, RequestListener<TranscodeType> var3, BaseRequestOptions<?> var4, RequestCoordinator var5, TransitionOptions<?, ? super TranscodeType> var6, Priority var7, int var8, int var9, Executor var10) {
      Context var12 = this.context;
      GlideContext var11 = this.glideContext;
      return SingleRequest.obtain(var12, var11, var1, this.model, this.transcodeClass, var4, var8, var9, var7, var2, var3, this.requestListeners, var5, var11.getEngine(), var6.getTransitionFactory(), var10);
   }

   public RequestBuilder<TranscodeType> addListener(RequestListener<TranscodeType> var1) {
      if (this.isAutoCloneEnabled()) {
         return this.clone().addListener(var1);
      } else {
         if (var1 != null) {
            if (this.requestListeners == null) {
               this.requestListeners = new ArrayList();
            }

            this.requestListeners.add(var1);
         }

         return (RequestBuilder)this.selfOrThrowIfLocked();
      }
   }

   public RequestBuilder<TranscodeType> apply(BaseRequestOptions<?> var1) {
      Preconditions.checkNotNull(var1);
      return (RequestBuilder)super.apply(var1);
   }

   public RequestBuilder<TranscodeType> clone() {
      RequestBuilder var1 = (RequestBuilder)super.clone();
      var1.transitionOptions = var1.transitionOptions.clone();
      if (var1.requestListeners != null) {
         var1.requestListeners = new ArrayList(var1.requestListeners);
      }

      RequestBuilder var2 = var1.thumbnailBuilder;
      if (var2 != null) {
         var1.thumbnailBuilder = var2.clone();
      }

      var2 = var1.errorBuilder;
      if (var2 != null) {
         var1.errorBuilder = var2.clone();
      }

      return var1;
   }

   @Deprecated
   public FutureTarget<File> downloadOnly(int var1, int var2) {
      return this.getDownloadOnlyRequest().submit(var1, var2);
   }

   @Deprecated
   public <Y extends Target<File>> Y downloadOnly(Y var1) {
      return this.getDownloadOnlyRequest().into(var1);
   }

   public boolean equals(Object var1) {
      boolean var4 = var1 instanceof RequestBuilder;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         RequestBuilder var5 = (RequestBuilder)var1;
         var2 = var3;
         if (super.equals(var5)) {
            var2 = var3;
            if (Objects.equals(this.transcodeClass, var5.transcodeClass)) {
               var2 = var3;
               if (this.transitionOptions.equals(var5.transitionOptions)) {
                  var2 = var3;
                  if (Objects.equals(this.model, var5.model)) {
                     var2 = var3;
                     if (Objects.equals(this.requestListeners, var5.requestListeners)) {
                        var2 = var3;
                        if (Objects.equals(this.thumbnailBuilder, var5.thumbnailBuilder)) {
                           var2 = var3;
                           if (Objects.equals(this.errorBuilder, var5.errorBuilder)) {
                              var2 = var3;
                              if (Objects.equals(this.thumbSizeMultiplier, var5.thumbSizeMultiplier)) {
                                 var2 = var3;
                                 if (this.isDefaultTransitionOptionsSet == var5.isDefaultTransitionOptionsSet) {
                                    var2 = var3;
                                    if (this.isModelSet == var5.isModelSet) {
                                       var2 = true;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   public RequestBuilder<TranscodeType> error(RequestBuilder<TranscodeType> var1) {
      if (this.isAutoCloneEnabled()) {
         return this.clone().error(var1);
      } else {
         this.errorBuilder = var1;
         return (RequestBuilder)this.selfOrThrowIfLocked();
      }
   }

   public RequestBuilder<TranscodeType> error(Object var1) {
      if (var1 == null) {
         RequestBuilder var2 = (RequestBuilder)null;
         return this.error((RequestBuilder)null);
      } else {
         return this.error(this.cloneWithNullErrorAndThumbnail().load(var1));
      }
   }

   protected RequestBuilder<File> getDownloadOnlyRequest() {
      return (new RequestBuilder(File.class, this)).apply(DOWNLOAD_ONLY_OPTIONS);
   }

   Object getModel() {
      return this.model;
   }

   RequestManager getRequestManager() {
      return this.requestManager;
   }

   public int hashCode() {
      int var1 = super.hashCode();
      var1 = Util.hashCode(this.transcodeClass, var1);
      var1 = Util.hashCode(this.transitionOptions, var1);
      var1 = Util.hashCode(this.model, var1);
      var1 = Util.hashCode(this.requestListeners, var1);
      var1 = Util.hashCode(this.thumbnailBuilder, var1);
      var1 = Util.hashCode(this.errorBuilder, var1);
      var1 = Util.hashCode(this.thumbSizeMultiplier, var1);
      var1 = Util.hashCode(this.isDefaultTransitionOptionsSet, var1);
      return Util.hashCode(this.isModelSet, var1);
   }

   @Deprecated
   public FutureTarget<TranscodeType> into(int var1, int var2) {
      return this.submit(var1, var2);
   }

   public <Y extends Target<TranscodeType>> Y into(Y var1) {
      return this.into(var1, (RequestListener)null, Executors.mainThreadExecutor());
   }

   <Y extends Target<TranscodeType>> Y into(Y var1, RequestListener<TranscodeType> var2, Executor var3) {
      return this.into(var1, var2, this, var3);
   }

   public ViewTarget<ImageView, TranscodeType> into(ImageView var1) {
      Util.assertMainThread();
      Preconditions.checkNotNull(var1);
      Object var2;
      if (!this.isTransformationSet() && this.isTransformationAllowed() && var1.getScaleType() != null) {
         switch (null.$SwitchMap$android$widget$ImageView$ScaleType[var1.getScaleType().ordinal()]) {
            case 1:
               var2 = this.clone().optionalCenterCrop();
               return (ViewTarget)this.into(this.glideContext.buildImageViewTarget(var1, this.transcodeClass), (RequestListener)null, (BaseRequestOptions)var2, Executors.mainThreadExecutor());
            case 2:
               var2 = this.clone().optionalCenterInside();
               return (ViewTarget)this.into(this.glideContext.buildImageViewTarget(var1, this.transcodeClass), (RequestListener)null, (BaseRequestOptions)var2, Executors.mainThreadExecutor());
            case 3:
            case 4:
            case 5:
               var2 = this.clone().optionalFitCenter();
               return (ViewTarget)this.into(this.glideContext.buildImageViewTarget(var1, this.transcodeClass), (RequestListener)null, (BaseRequestOptions)var2, Executors.mainThreadExecutor());
            case 6:
               var2 = this.clone().optionalCenterInside();
               return (ViewTarget)this.into(this.glideContext.buildImageViewTarget(var1, this.transcodeClass), (RequestListener)null, (BaseRequestOptions)var2, Executors.mainThreadExecutor());
         }
      }

      var2 = this;
      return (ViewTarget)this.into(this.glideContext.buildImageViewTarget(var1, this.transcodeClass), (RequestListener)null, (BaseRequestOptions)var2, Executors.mainThreadExecutor());
   }

   public RequestBuilder<TranscodeType> listener(RequestListener<TranscodeType> var1) {
      if (this.isAutoCloneEnabled()) {
         return this.clone().listener(var1);
      } else {
         this.requestListeners = null;
         return this.addListener(var1);
      }
   }

   public RequestBuilder<TranscodeType> load(Bitmap var1) {
      return this.loadGeneric(var1).apply(RequestOptions.diskCacheStrategyOf(DiskCacheStrategy.NONE));
   }

   public RequestBuilder<TranscodeType> load(Drawable var1) {
      return this.loadGeneric(var1).apply(RequestOptions.diskCacheStrategyOf(DiskCacheStrategy.NONE));
   }

   public RequestBuilder<TranscodeType> load(Uri var1) {
      return this.maybeApplyOptionsResourceUri(var1, this.loadGeneric(var1));
   }

   public RequestBuilder<TranscodeType> load(File var1) {
      return this.loadGeneric(var1);
   }

   public RequestBuilder<TranscodeType> load(Integer var1) {
      return this.applyResourceThemeAndSignature(this.loadGeneric(var1));
   }

   public RequestBuilder<TranscodeType> load(Object var1) {
      return this.loadGeneric(var1);
   }

   public RequestBuilder<TranscodeType> load(String var1) {
      return this.loadGeneric(var1);
   }

   @Deprecated
   public RequestBuilder<TranscodeType> load(URL var1) {
      return this.loadGeneric(var1);
   }

   public RequestBuilder<TranscodeType> load(byte[] var1) {
      RequestBuilder var2 = this.loadGeneric(var1);
      RequestBuilder var3 = var2;
      if (!var2.isDiskCacheStrategySet()) {
         var3 = var2.apply(RequestOptions.diskCacheStrategyOf(DiskCacheStrategy.NONE));
      }

      var2 = var3;
      if (!var3.isSkipMemoryCacheSet()) {
         var2 = var3.apply(RequestOptions.skipMemoryCacheOf(true));
      }

      return var2;
   }

   public Target<TranscodeType> preload() {
      return this.preload(Integer.MIN_VALUE, Integer.MIN_VALUE);
   }

   public Target<TranscodeType> preload(int var1, int var2) {
      return this.into((Target)PreloadTarget.obtain(this.requestManager, var1, var2));
   }

   public FutureTarget<TranscodeType> submit() {
      return this.submit(Integer.MIN_VALUE, Integer.MIN_VALUE);
   }

   public FutureTarget<TranscodeType> submit(int var1, int var2) {
      RequestFutureTarget var3 = new RequestFutureTarget(var1, var2);
      return (FutureTarget)this.into(var3, var3, Executors.directExecutor());
   }

   @Deprecated
   public RequestBuilder<TranscodeType> thumbnail(float var1) {
      if (this.isAutoCloneEnabled()) {
         return this.clone().thumbnail(var1);
      } else if (!(var1 < 0.0F) && !(var1 > 1.0F)) {
         this.thumbSizeMultiplier = var1;
         return (RequestBuilder)this.selfOrThrowIfLocked();
      } else {
         throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
      }
   }

   public RequestBuilder<TranscodeType> thumbnail(RequestBuilder<TranscodeType> var1) {
      if (this.isAutoCloneEnabled()) {
         return this.clone().thumbnail(var1);
      } else {
         this.thumbnailBuilder = var1;
         return (RequestBuilder)this.selfOrThrowIfLocked();
      }
   }

   public RequestBuilder<TranscodeType> thumbnail(List<RequestBuilder<TranscodeType>> var1) {
      RequestBuilder var3 = null;
      if (var1 != null && !var1.isEmpty()) {
         for(int var2 = var1.size() - 1; var2 >= 0; --var2) {
            RequestBuilder var4 = (RequestBuilder)var1.get(var2);
            if (var4 != null) {
               if (var3 == null) {
                  var3 = var4;
               } else {
                  var3 = var4.thumbnail(var3);
               }
            }
         }

         return this.thumbnail(var3);
      } else {
         RequestBuilder var5 = (RequestBuilder)null;
         return this.thumbnail((RequestBuilder)null);
      }
   }

   public RequestBuilder<TranscodeType> thumbnail(RequestBuilder<TranscodeType>... var1) {
      if (var1 != null && var1.length != 0) {
         return this.thumbnail(Arrays.asList(var1));
      } else {
         RequestBuilder var2 = (RequestBuilder)null;
         return this.thumbnail((RequestBuilder)null);
      }
   }

   public RequestBuilder<TranscodeType> transition(TransitionOptions<?, ? super TranscodeType> var1) {
      if (this.isAutoCloneEnabled()) {
         return this.clone().transition(var1);
      } else {
         this.transitionOptions = (TransitionOptions)Preconditions.checkNotNull(var1);
         this.isDefaultTransitionOptionsSet = false;
         return (RequestBuilder)this.selfOrThrowIfLocked();
      }
   }
}
