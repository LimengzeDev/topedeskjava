package com.bumptech.glide.request;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.drawable.DrawableDecoderCompat;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.request.transition.TransitionFactory;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.GlideTrace;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

public final class SingleRequest<R> implements Request, SizeReadyCallback, ResourceCallback {
   private static final String GLIDE_TAG = "Glide";
   private static final boolean IS_VERBOSE_LOGGABLE = Log.isLoggable("GlideRequest", 2);
   private static final String TAG = "GlideRequest";
   private final TransitionFactory<? super R> animationFactory;
   private final Executor callbackExecutor;
   private final Context context;
   private int cookie;
   private volatile Engine engine;
   private Drawable errorDrawable;
   private Drawable fallbackDrawable;
   private final GlideContext glideContext;
   private int height;
   private boolean isCallingCallbacks;
   private Engine.LoadStatus loadStatus;
   private final Object model;
   private final int overrideHeight;
   private final int overrideWidth;
   private Drawable placeholderDrawable;
   private final Priority priority;
   private final RequestCoordinator requestCoordinator;
   private final List<RequestListener<R>> requestListeners;
   private final Object requestLock;
   private final BaseRequestOptions<?> requestOptions;
   private RuntimeException requestOrigin;
   private Resource<R> resource;
   private long startTime;
   private final StateVerifier stateVerifier;
   private Status status;
   private final String tag;
   private final Target<R> target;
   private final RequestListener<R> targetListener;
   private final Class<R> transcodeClass;
   private int width;

   private SingleRequest(Context var1, GlideContext var2, Object var3, Object var4, Class<R> var5, BaseRequestOptions<?> var6, int var7, int var8, Priority var9, Target<R> var10, RequestListener<R> var11, List<RequestListener<R>> var12, RequestCoordinator var13, Engine var14, TransitionFactory<? super R> var15, Executor var16) {
      String var17;
      if (IS_VERBOSE_LOGGABLE) {
         var17 = String.valueOf(super.hashCode());
      } else {
         var17 = null;
      }

      this.tag = var17;
      this.stateVerifier = StateVerifier.newInstance();
      this.requestLock = var3;
      this.context = var1;
      this.glideContext = var2;
      this.model = var4;
      this.transcodeClass = var5;
      this.requestOptions = var6;
      this.overrideWidth = var7;
      this.overrideHeight = var8;
      this.priority = var9;
      this.target = var10;
      this.targetListener = var11;
      this.requestListeners = var12;
      this.requestCoordinator = var13;
      this.engine = var14;
      this.animationFactory = var15;
      this.callbackExecutor = var16;
      this.status = SingleRequest.Status.PENDING;
      if (this.requestOrigin == null && var2.getExperiments().isEnabled(GlideBuilder.LogRequestOrigins.class)) {
         this.requestOrigin = new RuntimeException("Glide request origin trace");
      }

   }

   private void assertNotCallingCallbacks() {
      if (this.isCallingCallbacks) {
         throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
      }
   }

   private boolean canNotifyCleared() {
      RequestCoordinator var2 = this.requestCoordinator;
      boolean var1;
      if (var2 != null && !var2.canNotifyCleared(this)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean canNotifyStatusChanged() {
      RequestCoordinator var2 = this.requestCoordinator;
      boolean var1;
      if (var2 != null && !var2.canNotifyStatusChanged(this)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean canSetResource() {
      RequestCoordinator var2 = this.requestCoordinator;
      boolean var1;
      if (var2 != null && !var2.canSetImage(this)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void cancel() {
      this.assertNotCallingCallbacks();
      this.stateVerifier.throwIfRecycled();
      this.target.removeCallback(this);
      Engine.LoadStatus var1 = this.loadStatus;
      if (var1 != null) {
         var1.cancel();
         this.loadStatus = null;
      }

   }

   private void experimentalNotifyRequestStarted(Object var1) {
      List var2 = this.requestListeners;
      if (var2 != null) {
         Iterator var4 = var2.iterator();

         while(var4.hasNext()) {
            RequestListener var3 = (RequestListener)var4.next();
            if (var3 instanceof ExperimentalRequestListener) {
               ((ExperimentalRequestListener)var3).onRequestStarted(var1);
            }
         }

      }
   }

   private Drawable getErrorDrawable() {
      if (this.errorDrawable == null) {
         Drawable var1 = this.requestOptions.getErrorPlaceholder();
         this.errorDrawable = var1;
         if (var1 == null && this.requestOptions.getErrorId() > 0) {
            this.errorDrawable = this.loadDrawable(this.requestOptions.getErrorId());
         }
      }

      return this.errorDrawable;
   }

   private Drawable getFallbackDrawable() {
      if (this.fallbackDrawable == null) {
         Drawable var1 = this.requestOptions.getFallbackDrawable();
         this.fallbackDrawable = var1;
         if (var1 == null && this.requestOptions.getFallbackId() > 0) {
            this.fallbackDrawable = this.loadDrawable(this.requestOptions.getFallbackId());
         }
      }

      return this.fallbackDrawable;
   }

   private Drawable getPlaceholderDrawable() {
      if (this.placeholderDrawable == null) {
         Drawable var1 = this.requestOptions.getPlaceholderDrawable();
         this.placeholderDrawable = var1;
         if (var1 == null && this.requestOptions.getPlaceholderId() > 0) {
            this.placeholderDrawable = this.loadDrawable(this.requestOptions.getPlaceholderId());
         }
      }

      return this.placeholderDrawable;
   }

   private boolean isFirstReadyResource() {
      RequestCoordinator var2 = this.requestCoordinator;
      boolean var1;
      if (var2 != null && var2.getRoot().isAnyResourceSet()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private Drawable loadDrawable(int var1) {
      Resources.Theme var2;
      if (this.requestOptions.getTheme() != null) {
         var2 = this.requestOptions.getTheme();
      } else {
         var2 = this.context.getTheme();
      }

      return DrawableDecoderCompat.getDrawable(this.context, var1, var2);
   }

   private void logV(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append(" this: ");
      var2.append(this.tag);
      Log.v("GlideRequest", var2.toString());
   }

   private static int maybeApplySizeMultiplier(int var0, float var1) {
      if (var0 != Integer.MIN_VALUE) {
         var0 = Math.round(var1 * (float)var0);
      }

      return var0;
   }

   private void notifyRequestCoordinatorLoadFailed() {
      RequestCoordinator var1 = this.requestCoordinator;
      if (var1 != null) {
         var1.onRequestFailed(this);
      }

   }

   private void notifyRequestCoordinatorLoadSucceeded() {
      RequestCoordinator var1 = this.requestCoordinator;
      if (var1 != null) {
         var1.onRequestSuccess(this);
      }

   }

   public static <R> SingleRequest<R> obtain(Context var0, GlideContext var1, Object var2, Object var3, Class<R> var4, BaseRequestOptions<?> var5, int var6, int var7, Priority var8, Target<R> var9, RequestListener<R> var10, List<RequestListener<R>> var11, RequestCoordinator var12, Engine var13, TransitionFactory<? super R> var14, Executor var15) {
      return new SingleRequest(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15);
   }

   private void onLoadFailed(GlideException var1, int var2) {
      this.stateVerifier.throwIfRecycled();
      Object var5 = this.requestLock;
      synchronized(var5){}

      Throwable var10000;
      boolean var10001;
      Throwable var217;
      label1769: {
         int var3;
         try {
            var1.setOrigin(this.requestOrigin);
            var3 = this.glideContext.getLogLevel();
         } catch (Throwable var216) {
            var10000 = var216;
            var10001 = false;
            break label1769;
         }

         if (var3 <= var2) {
            try {
               StringBuilder var6 = new StringBuilder();
               var6.append("Load failed for [");
               var6.append(this.model);
               var6.append("] with dimensions [");
               var6.append(this.width);
               var6.append("x");
               var6.append(this.height);
               var6.append("]");
               Log.w("Glide", var6.toString(), var1);
            } catch (Throwable var215) {
               var10000 = var215;
               var10001 = false;
               break label1769;
            }

            if (var3 <= 4) {
               try {
                  var1.logRootCauses("Glide");
               } catch (Throwable var214) {
                  var10000 = var214;
                  var10001 = false;
                  break label1769;
               }
            }
         }

         try {
            this.loadStatus = null;
            this.status = SingleRequest.Status.FAILED;
            this.notifyRequestCoordinatorLoadFailed();
         } catch (Throwable var213) {
            var10000 = var213;
            var10001 = false;
            break label1769;
         }

         boolean var4 = true;

         try {
            this.isCallingCallbacks = true;
         } catch (Throwable var212) {
            var10000 = var212;
            var10001 = false;
            break label1769;
         }

         label1770: {
            label1771: {
               List var220;
               try {
                  var220 = this.requestListeners;
               } catch (Throwable var211) {
                  var10000 = var211;
                  var10001 = false;
                  break label1771;
               }

               boolean var218;
               boolean var219;
               if (var220 != null) {
                  Iterator var221;
                  try {
                     var221 = var220.iterator();
                  } catch (Throwable var209) {
                     var10000 = var209;
                     var10001 = false;
                     break label1771;
                  }

                  var218 = false;

                  while(true) {
                     var219 = var218;

                     try {
                        if (!var221.hasNext()) {
                           break;
                        }

                        var218 |= ((RequestListener)var221.next()).onLoadFailed(var1, this.model, this.target, this.isFirstReadyResource());
                     } catch (Throwable var210) {
                        var10000 = var210;
                        var10001 = false;
                        break label1771;
                     }
                  }
               } else {
                  var219 = false;
               }

               RequestListener var222;
               try {
                  var222 = this.targetListener;
               } catch (Throwable var208) {
                  var10000 = var208;
                  var10001 = false;
                  break label1771;
               }

               label1727: {
                  label1726: {
                     if (var222 != null) {
                        try {
                           if (var222.onLoadFailed(var1, this.model, this.target, this.isFirstReadyResource())) {
                              break label1726;
                           }
                        } catch (Throwable var207) {
                           var10000 = var207;
                           var10001 = false;
                           break label1771;
                        }
                     }

                     var218 = false;
                     break label1727;
                  }

                  var218 = var4;
               }

               if (var219 | var218) {
                  break label1770;
               }

               label1718:
               try {
                  this.setErrorPlaceholder();
                  break label1770;
               } catch (Throwable var206) {
                  var10000 = var206;
                  var10001 = false;
                  break label1718;
               }
            }

            var217 = var10000;

            try {
               this.isCallingCallbacks = false;
               throw var217;
            } catch (Throwable var204) {
               var10000 = var204;
               var10001 = false;
               break label1769;
            }
         }

         label1713:
         try {
            this.isCallingCallbacks = false;
            GlideTrace.endSectionAsync("GlideRequest", this.cookie);
            return;
         } catch (Throwable var205) {
            var10000 = var205;
            var10001 = false;
            break label1713;
         }
      }

      while(true) {
         var217 = var10000;

         try {
            throw var217;
         } catch (Throwable var203) {
            var10000 = var203;
            var10001 = false;
            continue;
         }
      }
   }

   private void onResourceReady(Resource<R> var1, R var2, DataSource var3, boolean var4) {
      boolean var8 = this.isFirstReadyResource();
      this.status = SingleRequest.Status.COMPLETE;
      this.resource = var1;
      if (this.glideContext.getLogLevel() <= 3) {
         StringBuilder var52 = new StringBuilder();
         var52.append("Finished loading ");
         var52.append(var2.getClass().getSimpleName());
         var52.append(" from ");
         var52.append(var3);
         var52.append(" for ");
         var52.append(this.model);
         var52.append(" with size [");
         var52.append(this.width);
         var52.append("x");
         var52.append(this.height);
         var52.append("] in ");
         var52.append(LogTime.getElapsedMillis(this.startTime));
         var52.append(" ms");
         Log.d("Glide", var52.toString());
      }

      this.notifyRequestCoordinatorLoadSucceeded();
      boolean var7 = true;
      this.isCallingCallbacks = true;

      label499: {
         Throwable var10000;
         label505: {
            boolean var10001;
            List var53;
            try {
               var53 = this.requestListeners;
            } catch (Throwable var51) {
               var10000 = var51;
               var10001 = false;
               break label505;
            }

            boolean var5;
            boolean var6;
            if (var53 != null) {
               Iterator var54;
               try {
                  var54 = var53.iterator();
               } catch (Throwable var49) {
                  var10000 = var49;
                  var10001 = false;
                  break label505;
               }

               var5 = false;

               while(true) {
                  var6 = var5;

                  try {
                     if (!var54.hasNext()) {
                        break;
                     }

                     RequestListener var9 = (RequestListener)var54.next();
                     var5 |= var9.onResourceReady(var2, this.model, this.target, var3, var8);
                     if (var9 instanceof ExperimentalRequestListener) {
                        var5 |= ((ExperimentalRequestListener)var9).onResourceReady(var2, this.model, this.target, var3, var8, var4);
                     }
                  } catch (Throwable var50) {
                     var10000 = var50;
                     var10001 = false;
                     break label505;
                  }
               }
            } else {
               var6 = false;
            }

            RequestListener var55;
            try {
               var55 = this.targetListener;
            } catch (Throwable var48) {
               var10000 = var48;
               var10001 = false;
               break label505;
            }

            label479: {
               label478: {
                  if (var55 != null) {
                     try {
                        if (var55.onResourceReady(var2, this.model, this.target, var3, var8)) {
                           break label478;
                        }
                     } catch (Throwable var47) {
                        var10000 = var47;
                        var10001 = false;
                        break label505;
                     }
                  }

                  var5 = false;
                  break label479;
               }

               var5 = var7;
            }

            if (var6 | var5) {
               break label499;
            }

            label470:
            try {
               Transition var57 = this.animationFactory.build(var3, var8);
               this.target.onResourceReady(var2, var57);
               break label499;
            } catch (Throwable var46) {
               var10000 = var46;
               var10001 = false;
               break label470;
            }
         }

         Throwable var56 = var10000;
         this.isCallingCallbacks = false;
         throw var56;
      }

      this.isCallingCallbacks = false;
      GlideTrace.endSectionAsync("GlideRequest", this.cookie);
   }

   private void setErrorPlaceholder() {
      if (this.canNotifyStatusChanged()) {
         Drawable var2 = null;
         if (this.model == null) {
            var2 = this.getFallbackDrawable();
         }

         Drawable var1 = var2;
         if (var2 == null) {
            var1 = this.getErrorDrawable();
         }

         var2 = var1;
         if (var1 == null) {
            var2 = this.getPlaceholderDrawable();
         }

         this.target.onLoadFailed(var2);
      }
   }

   public void begin() {
      Object var2 = this.requestLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label1467: {
         label1469: {
            try {
               this.assertNotCallingCallbacks();
               this.stateVerifier.throwIfRecycled();
               this.startTime = LogTime.getLogTime();
               if (this.model == null) {
                  if (Util.isValidDimensions(this.overrideWidth, this.overrideHeight)) {
                     this.width = this.overrideWidth;
                     this.height = this.overrideHeight;
                  }
                  break label1469;
               }
            } catch (Throwable var159) {
               var10000 = var159;
               var10001 = false;
               break label1467;
            }

            label1454: {
               try {
                  if (this.status != SingleRequest.Status.RUNNING) {
                     if (this.status == SingleRequest.Status.COMPLETE) {
                        this.onResourceReady(this.resource, DataSource.MEMORY_CACHE, false);
                        return;
                     }
                     break label1454;
                  }
               } catch (Throwable var158) {
                  var10000 = var158;
                  var10001 = false;
                  break label1467;
               }

               try {
                  IllegalArgumentException var3 = new IllegalArgumentException("Cannot restart a running request");
                  throw var3;
               } catch (Throwable var157) {
                  var10000 = var157;
                  var10001 = false;
                  break label1467;
               }
            }

            label1443: {
               try {
                  this.experimentalNotifyRequestStarted(this.model);
                  this.cookie = GlideTrace.beginSectionAsync("GlideRequest");
                  this.status = SingleRequest.Status.WAITING_FOR_SIZE;
                  if (Util.isValidDimensions(this.overrideWidth, this.overrideHeight)) {
                     this.onSizeReady(this.overrideWidth, this.overrideHeight);
                     break label1443;
                  }
               } catch (Throwable var156) {
                  var10000 = var156;
                  var10001 = false;
                  break label1467;
               }

               try {
                  this.target.getSize(this);
               } catch (Throwable var155) {
                  var10000 = var155;
                  var10001 = false;
                  break label1467;
               }
            }

            label1433: {
               try {
                  if (this.status != SingleRequest.Status.RUNNING && this.status != SingleRequest.Status.WAITING_FOR_SIZE) {
                     break label1433;
                  }
               } catch (Throwable var154) {
                  var10000 = var154;
                  var10001 = false;
                  break label1467;
               }

               try {
                  if (this.canNotifyStatusChanged()) {
                     this.target.onLoadStarted(this.getPlaceholderDrawable());
                  }
               } catch (Throwable var153) {
                  var10000 = var153;
                  var10001 = false;
                  break label1467;
               }
            }

            try {
               if (IS_VERBOSE_LOGGABLE) {
                  StringBuilder var160 = new StringBuilder();
                  var160.append("finished run method in ");
                  var160.append(LogTime.getElapsedMillis(this.startTime));
                  this.logV(var160.toString());
               }
            } catch (Throwable var152) {
               var10000 = var152;
               var10001 = false;
               break label1467;
            }

            try {
               return;
            } catch (Throwable var151) {
               var10000 = var151;
               var10001 = false;
               break label1467;
            }
         }

         byte var1;
         label1418: {
            label1417: {
               try {
                  if (this.getFallbackDrawable() == null) {
                     break label1417;
                  }
               } catch (Throwable var150) {
                  var10000 = var150;
                  var10001 = false;
                  break label1467;
               }

               var1 = 3;
               break label1418;
            }

            var1 = 5;
         }

         label1411:
         try {
            GlideException var162 = new GlideException("Received null model");
            this.onLoadFailed(var162, var1);
            return;
         } catch (Throwable var149) {
            var10000 = var149;
            var10001 = false;
            break label1411;
         }
      }

      while(true) {
         Throwable var161 = var10000;

         try {
            throw var161;
         } catch (Throwable var148) {
            var10000 = var148;
            var10001 = false;
            continue;
         }
      }
   }

   public void clear() {
      Object var2 = this.requestLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label435: {
         try {
            this.assertNotCallingCallbacks();
            this.stateVerifier.throwIfRecycled();
            if (this.status == SingleRequest.Status.CLEARED) {
               return;
            }
         } catch (Throwable var44) {
            var10000 = var44;
            var10001 = false;
            break label435;
         }

         Resource var1;
         try {
            this.cancel();
            var1 = this.resource;
         } catch (Throwable var43) {
            var10000 = var43;
            var10001 = false;
            break label435;
         }

         if (var1 != null) {
            try {
               this.resource = null;
            } catch (Throwable var42) {
               var10000 = var42;
               var10001 = false;
               break label435;
            }
         } else {
            var1 = null;
         }

         try {
            if (this.canNotifyCleared()) {
               this.target.onLoadCleared(this.getPlaceholderDrawable());
            }
         } catch (Throwable var41) {
            var10000 = var41;
            var10001 = false;
            break label435;
         }

         try {
            GlideTrace.endSectionAsync("GlideRequest", this.cookie);
            this.status = SingleRequest.Status.CLEARED;
         } catch (Throwable var40) {
            var10000 = var40;
            var10001 = false;
            break label435;
         }

         if (var1 != null) {
            this.engine.release(var1);
         }

         return;
      }

      while(true) {
         Throwable var45 = var10000;

         try {
            throw var45;
         } catch (Throwable var39) {
            var10000 = var39;
            var10001 = false;
            continue;
         }
      }
   }

   public Object getLock() {
      this.stateVerifier.throwIfRecycled();
      return this.requestLock;
   }

   public boolean isAnyResourceSet() {
      Object var2 = this.requestLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (this.status == SingleRequest.Status.COMPLETE) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var3 = var10000;

         try {
            throw var3;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isCleared() {
      Object var2 = this.requestLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (this.status == SingleRequest.Status.CLEARED) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var3 = var10000;

         try {
            throw var3;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isComplete() {
      Object var3 = this.requestLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (this.status == SingleRequest.Status.COMPLETE) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isEquivalentTo(Request var1) {
      if (!(var1 instanceof SingleRequest)) {
         return false;
      } else {
         Object var13 = this.requestLock;
         synchronized(var13){}

         int var2;
         int var4;
         int var5;
         Priority var9;
         Object var10;
         Class var11;
         BaseRequestOptions var12;
         Throwable var10000;
         boolean var10001;
         label888: {
            label889: {
               List var14;
               try {
                  var5 = this.overrideWidth;
                  var4 = this.overrideHeight;
                  var10 = this.model;
                  var11 = this.transcodeClass;
                  var12 = this.requestOptions;
                  var9 = this.priority;
                  var14 = this.requestListeners;
               } catch (Throwable var89) {
                  var10000 = var89;
                  var10001 = false;
                  break label889;
               }

               if (var14 != null) {
                  try {
                     var2 = var14.size();
                  } catch (Throwable var88) {
                     var10000 = var88;
                     var10001 = false;
                     break label889;
                  }
               } else {
                  var2 = 0;
               }

               label873:
               try {
                  break label888;
               } catch (Throwable var87) {
                  var10000 = var87;
                  var10001 = false;
                  break label873;
               }
            }

            while(true) {
               Throwable var90 = var10000;

               try {
                  throw var90;
               } catch (Throwable var83) {
                  var10000 = var83;
                  var10001 = false;
                  continue;
               }
            }
         }

         SingleRequest var17 = (SingleRequest)var1;
         Object var91 = var17.requestLock;
         synchronized(var91){}

         int var3;
         int var6;
         int var7;
         Object var15;
         BaseRequestOptions var16;
         Priority var93;
         Class var94;
         label890: {
            label891: {
               List var95;
               try {
                  var6 = var17.overrideWidth;
                  var7 = var17.overrideHeight;
                  var15 = var17.model;
                  var94 = var17.transcodeClass;
                  var16 = var17.requestOptions;
                  var93 = var17.priority;
                  var95 = var17.requestListeners;
               } catch (Throwable var86) {
                  var10000 = var86;
                  var10001 = false;
                  break label891;
               }

               if (var95 != null) {
                  try {
                     var3 = var95.size();
                  } catch (Throwable var85) {
                     var10000 = var85;
                     var10001 = false;
                     break label891;
                  }
               } else {
                  var3 = 0;
               }

               label859:
               try {
                  break label890;
               } catch (Throwable var84) {
                  var10000 = var84;
                  var10001 = false;
                  break label859;
               }
            }

            while(true) {
               Throwable var92 = var10000;

               try {
                  throw var92;
               } catch (Throwable var82) {
                  var10000 = var82;
                  var10001 = false;
                  continue;
               }
            }
         }

         boolean var8;
         if (var5 == var6 && var4 == var7 && Util.bothModelsNullEquivalentOrEquals(var10, var15) && var11.equals(var94) && Util.bothBaseRequestOptionsNullEquivalentOrEquals(var12, var16) && var9 == var93 && var2 == var3) {
            var8 = true;
         } else {
            var8 = false;
         }

         return var8;
      }
   }

   public boolean isRunning() {
      Object var2 = this.requestLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label151: {
         boolean var1;
         label150: {
            label149: {
               try {
                  if (this.status != SingleRequest.Status.RUNNING && this.status != SingleRequest.Status.WAITING_FOR_SIZE) {
                     break label149;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label151;
               }

               var1 = true;
               break label150;
            }

            var1 = false;
         }

         label140:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label140;
         }
      }

      while(true) {
         Throwable var3 = var10000;

         try {
            throw var3;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public void onLoadFailed(GlideException var1) {
      this.onLoadFailed(var1, 5);
   }

   public void onResourceReady(Resource<?> param1, DataSource param2, boolean param3) {
      // $FF: Couldn't be decompiled
   }

   public void onSizeReady(int param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   public void pause() {
      Object var1 = this.requestLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (this.isRunning()) {
               this.clear();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public String toString() {
      // $FF: Couldn't be decompiled
   }

   private static enum Status {
      private static final Status[] $VALUES;
      CLEARED,
      COMPLETE,
      FAILED,
      PENDING,
      RUNNING,
      WAITING_FOR_SIZE;

      static {
         Status var3 = new Status("PENDING", 0);
         PENDING = var3;
         Status var2 = new Status("RUNNING", 1);
         RUNNING = var2;
         Status var5 = new Status("WAITING_FOR_SIZE", 2);
         WAITING_FOR_SIZE = var5;
         Status var4 = new Status("COMPLETE", 3);
         COMPLETE = var4;
         Status var0 = new Status("FAILED", 4);
         FAILED = var0;
         Status var1 = new Status("CLEARED", 5);
         CLEARED = var1;
         $VALUES = new Status[]{var3, var2, var5, var4, var0, var1};
      }
   }
}
