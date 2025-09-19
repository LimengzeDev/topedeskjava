package com.bumptech.glide.request.target;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.R;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class CustomViewTarget<T extends View, Z> implements Target<Z> {
   private static final String TAG = "CustomViewTarget";
   private static final int VIEW_TAG_ID;
   private View.OnAttachStateChangeListener attachStateListener;
   private boolean isAttachStateListenerAdded;
   private boolean isClearedByUs;
   private final SizeDeterminer sizeDeterminer;
   protected final T view;

   static {
      VIEW_TAG_ID = R.id.glide_custom_view_target_tag;
   }

   public CustomViewTarget(T var1) {
      this.view = (View)Preconditions.checkNotNull(var1);
      this.sizeDeterminer = new SizeDeterminer(var1);
   }

   private Object getTag() {
      return this.view.getTag(VIEW_TAG_ID);
   }

   private void maybeAddAttachStateListener() {
      View.OnAttachStateChangeListener var1 = this.attachStateListener;
      if (var1 != null && !this.isAttachStateListenerAdded) {
         this.view.addOnAttachStateChangeListener(var1);
         this.isAttachStateListenerAdded = true;
      }

   }

   private void maybeRemoveAttachStateListener() {
      View.OnAttachStateChangeListener var1 = this.attachStateListener;
      if (var1 != null && this.isAttachStateListenerAdded) {
         this.view.removeOnAttachStateChangeListener(var1);
         this.isAttachStateListenerAdded = false;
      }

   }

   private void setTag(Object var1) {
      this.view.setTag(VIEW_TAG_ID, var1);
   }

   public final CustomViewTarget<T, Z> clearOnDetach() {
      if (this.attachStateListener != null) {
         return this;
      } else {
         this.attachStateListener = new View.OnAttachStateChangeListener(this) {
            final CustomViewTarget this$0;

            {
               this.this$0 = var1;
            }

            public void onViewAttachedToWindow(View var1) {
               this.this$0.resumeMyRequest();
            }

            public void onViewDetachedFromWindow(View var1) {
               this.this$0.pauseMyRequest();
            }
         };
         this.maybeAddAttachStateListener();
         return this;
      }
   }

   public final Request getRequest() {
      Object var1 = this.getTag();
      if (var1 != null) {
         if (var1 instanceof Request) {
            return (Request)var1;
         } else {
            throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
         }
      } else {
         return null;
      }
   }

   public final void getSize(SizeReadyCallback var1) {
      this.sizeDeterminer.getSize(var1);
   }

   public final T getView() {
      return this.view;
   }

   public void onDestroy() {
   }

   public final void onLoadCleared(Drawable var1) {
      this.sizeDeterminer.clearCallbacksAndListener();
      this.onResourceCleared(var1);
      if (!this.isClearedByUs) {
         this.maybeRemoveAttachStateListener();
      }

   }

   public final void onLoadStarted(Drawable var1) {
      this.maybeAddAttachStateListener();
      this.onResourceLoading(var1);
   }

   protected abstract void onResourceCleared(Drawable var1);

   protected void onResourceLoading(Drawable var1) {
   }

   public void onStart() {
   }

   public void onStop() {
   }

   final void pauseMyRequest() {
      Request var1 = this.getRequest();
      if (var1 != null) {
         this.isClearedByUs = true;
         var1.clear();
         this.isClearedByUs = false;
      }

   }

   public final void removeCallback(SizeReadyCallback var1) {
      this.sizeDeterminer.removeCallback(var1);
   }

   final void resumeMyRequest() {
      Request var1 = this.getRequest();
      if (var1 != null && var1.isCleared()) {
         var1.begin();
      }

   }

   public final void setRequest(Request var1) {
      this.setTag(var1);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Target for: ");
      var1.append(this.view);
      return var1.toString();
   }

   @Deprecated
   public final CustomViewTarget<T, Z> useTagId(int var1) {
      return this;
   }

   public final CustomViewTarget<T, Z> waitForLayout() {
      this.sizeDeterminer.waitForLayout = true;
      return this;
   }

   static final class SizeDeterminer {
      private static final int PENDING_SIZE = 0;
      static Integer maxDisplayLength;
      private final List<SizeReadyCallback> cbs = new ArrayList();
      private SizeDeterminerLayoutListener layoutListener;
      private final View view;
      boolean waitForLayout;

      SizeDeterminer(View var1) {
         this.view = var1;
      }

      private static int getMaxDisplayLength(Context var0) {
         if (maxDisplayLength == null) {
            Display var1 = ((WindowManager)Preconditions.checkNotNull((WindowManager)var0.getSystemService("window"))).getDefaultDisplay();
            Point var2 = new Point();
            var1.getSize(var2);
            maxDisplayLength = Math.max(var2.x, var2.y);
         }

         return maxDisplayLength;
      }

      private int getTargetDimen(int var1, int var2, int var3) {
         int var4 = var2 - var3;
         if (var4 > 0) {
            return var4;
         } else if (this.waitForLayout && this.view.isLayoutRequested()) {
            return 0;
         } else {
            var1 -= var3;
            if (var1 > 0) {
               return var1;
            } else if (!this.view.isLayoutRequested() && var2 == -2) {
               if (Log.isLoggable("CustomViewTarget", 4)) {
                  Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
               }

               return getMaxDisplayLength(this.view.getContext());
            } else {
               return 0;
            }
         }
      }

      private int getTargetHeight() {
         int var2 = this.view.getPaddingTop();
         int var3 = this.view.getPaddingBottom();
         ViewGroup.LayoutParams var4 = this.view.getLayoutParams();
         int var1;
         if (var4 != null) {
            var1 = var4.height;
         } else {
            var1 = 0;
         }

         return this.getTargetDimen(this.view.getHeight(), var1, var2 + var3);
      }

      private int getTargetWidth() {
         int var3 = this.view.getPaddingLeft();
         int var2 = this.view.getPaddingRight();
         ViewGroup.LayoutParams var4 = this.view.getLayoutParams();
         int var1;
         if (var4 != null) {
            var1 = var4.width;
         } else {
            var1 = 0;
         }

         return this.getTargetDimen(this.view.getWidth(), var1, var3 + var2);
      }

      private boolean isDimensionValid(int var1) {
         boolean var2;
         if (var1 <= 0 && var1 != Integer.MIN_VALUE) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      private boolean isViewStateAndSizeValid(int var1, int var2) {
         boolean var3;
         if (this.isDimensionValid(var1) && this.isDimensionValid(var2)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      private void notifyCbs(int var1, int var2) {
         Iterator var3 = (new ArrayList(this.cbs)).iterator();

         while(var3.hasNext()) {
            ((SizeReadyCallback)var3.next()).onSizeReady(var1, var2);
         }

      }

      void checkCurrentDimens() {
         if (!this.cbs.isEmpty()) {
            int var1 = this.getTargetWidth();
            int var2 = this.getTargetHeight();
            if (this.isViewStateAndSizeValid(var1, var2)) {
               this.notifyCbs(var1, var2);
               this.clearCallbacksAndListener();
            }
         }
      }

      void clearCallbacksAndListener() {
         ViewTreeObserver var1 = this.view.getViewTreeObserver();
         if (var1.isAlive()) {
            var1.removeOnPreDrawListener(this.layoutListener);
         }

         this.layoutListener = null;
         this.cbs.clear();
      }

      void getSize(SizeReadyCallback var1) {
         int var2 = this.getTargetWidth();
         int var3 = this.getTargetHeight();
         if (this.isViewStateAndSizeValid(var2, var3)) {
            var1.onSizeReady(var2, var3);
         } else {
            if (!this.cbs.contains(var1)) {
               this.cbs.add(var1);
            }

            if (this.layoutListener == null) {
               ViewTreeObserver var4 = this.view.getViewTreeObserver();
               SizeDeterminerLayoutListener var5 = new SizeDeterminerLayoutListener(this);
               this.layoutListener = var5;
               var4.addOnPreDrawListener(var5);
            }

         }
      }

      void removeCallback(SizeReadyCallback var1) {
         this.cbs.remove(var1);
      }

      private static final class SizeDeterminerLayoutListener implements ViewTreeObserver.OnPreDrawListener {
         private final WeakReference<SizeDeterminer> sizeDeterminerRef;

         SizeDeterminerLayoutListener(SizeDeterminer var1) {
            this.sizeDeterminerRef = new WeakReference(var1);
         }

         public boolean onPreDraw() {
            if (Log.isLoggable("CustomViewTarget", 2)) {
               StringBuilder var1 = new StringBuilder();
               var1.append("OnGlobalLayoutListener called attachStateListener=");
               var1.append(this);
               Log.v("CustomViewTarget", var1.toString());
            }

            SizeDeterminer var2 = (SizeDeterminer)this.sizeDeterminerRef.get();
            if (var2 != null) {
               var2.checkCurrentDimens();
            }

            return true;
         }
      }
   }
}
